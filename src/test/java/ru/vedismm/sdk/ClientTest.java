package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.http.HttpClient;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import ru.vedismm.sdk.error.ConfigurationException;
import ru.vedismm.sdk.error.DecodeException;
import ru.vedismm.sdk.error.RateLimitException;
import ru.vedismm.sdk.error.RedirectException;
import ru.vedismm.sdk.error.TimeoutException;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

final class ClientTest {
    private HttpServer server;

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void sendsEncodedRequestWithBearerAndReturnsMetadata() throws Exception {
        AtomicReference<String> requestTarget = new AtomicReference<>();
        AtomicReference<String> authorization = new AtomicReference<>();
        AtomicReference<String> fallbackToken = new AtomicReference<>();
        AtomicReference<String> usageClient = new AtomicReference<>();
        server = server(exchange -> {
            requestTarget.set(exchange.getRequestURI().toASCIIString());
            authorization.set(exchange.getRequestHeaders().getFirst("Authorization"));
            fallbackToken.set(exchange.getRequestHeaders().getFirst("X-API-Token"));
            usageClient.set(exchange.getRequestHeaders().getFirst("X-VediSMM-Client"));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            exchange.getResponseHeaders().add("Request-Id", "req_java_1");
            exchange.getResponseHeaders().add("ETag", "\"v7\"");
            respond(exchange, 200, "{\"ok\":true}");
        });

        try (VediSMMClient client =
                clientBuilder().accessToken("secret-java-token").buildClient()) {
            ApiResponse response = client.call(
                    "getAccount",
                    CallOptions.builder()
                            .path("id", "account / 7")
                            .query("filter", "a b+c")
                            .build());

            assertEquals("/accounts/account%20%2F%207?filter=a%20b%2Bc", requestTarget.get());
            assertEquals("Bearer secret-java-token", authorization.get());
            assertEquals("secret-java-token", fallbackToken.get());
            assertEquals("sdk-java", usageClient.get());
            assertTrue(response.data().path("ok").asBoolean());
            assertEquals("req_java_1", response.requestId());
            assertEquals("\"v7\"", response.etag());
            assertFalse(client.toString().contains("secret-java-token"));
        }
    }

    @Test
    void neverFollowsRedirects() throws Exception {
        AtomicInteger redirected = new AtomicInteger();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/accounts/1", exchange -> {
            exchange.getResponseHeaders().add("Location", baseUri() + "/redirected");
            respond(exchange, 302, "redirect");
        });
        server.createContext("/redirected", exchange -> {
            redirected.incrementAndGet();
            respond(exchange, 200, "{}");
        });
        server.start();

        try (VediSMMClient client =
                clientBuilder().accessToken("redirect-secret").buildClient()) {
            RedirectException error = assertThrows(
                    RedirectException.class,
                    () -> client.call(
                            "getAccount", CallOptions.builder().path("id", "1").build()));
            assertEquals(302, error.statusCode());
            assertEquals(0, redirected.get());
            assertFalse(error.toString().contains("redirect-secret"));
        }
    }

    @Test
    void retriesReplayableIdempotentPostWithStableKeyAndBody() throws Exception {
        AtomicInteger attempts = new AtomicInteger();
        AtomicReference<String> firstKey = new AtomicReference<>();
        AtomicReference<String> firstBody = new AtomicReference<>();
        server = server(exchange -> {
            int attempt = attempts.incrementAndGet();
            String key = exchange.getRequestHeaders().getFirst("Idempotency-Key");
            String body = new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            if (attempt == 1) {
                firstKey.set(key);
                firstBody.set(body);
                exchange.getResponseHeaders().add("Retry-After", "1");
                respond(exchange, 503, "{\"code\":\"temporarily_unavailable\"}");
                return;
            }
            assertEquals(firstKey.get(), key);
            assertEquals(firstBody.get(), body);
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            respond(exchange, 202, "{\"id\":\"job_1\"}");
        });
        AtomicReference<Duration> slept = new AtomicReference<>();

        try (VediSMMClient client =
                clientBuilder().maxRetries(1).sleeper(slept::set).buildClient()) {
            ApiResponse response = client.call(
                    "publishPost",
                    CallOptions.builder()
                            .path("id", "7")
                            .idempotencyKey("stable-key-1")
                            .jsonBody(Map.of("version", 4))
                            .build());
            assertEquals(202, response.statusCode());
            assertEquals(2, attempts.get());
            assertEquals(Duration.ofSeconds(1), slept.get());
        }
    }

    @Test
    void doesNotRetryUnsafePostWithoutIdempotencyKey() throws Exception {
        AtomicInteger attempts = new AtomicInteger();
        server = server(exchange -> {
            attempts.incrementAndGet();
            exchange.getResponseHeaders().add("Content-Type", "application/problem+json");
            respond(exchange, 503, "{\"code\":\"temporarily_unavailable\",\"detail\":\"retry later\"}");
        });

        try (VediSMMClient client =
                clientBuilder().maxRetries(2).sleeper(ignored -> {}).buildClient()) {
            assertThrows(
                    ru.vedismm.sdk.error.ApiException.class,
                    () -> client.call(
                            "login",
                            CallOptions.builder()
                                    .jsonBody(Map.of("email", "a@b.test"))
                                    .build()));
            assertEquals(1, attempts.get());
        }
    }

    @Test
    void mapsProblemDetailsToRateLimitException() throws Exception {
        server = server(exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "application/problem+json");
            exchange.getResponseHeaders().add("Retry-After", "7");
            exchange.getResponseHeaders().add("Request-Id", "req_rate_1");
            respond(
                    exchange,
                    429,
                    "{\"code\":\"rate_limited\",\"detail\":\"Slow down\",\"errors\":{\"email\":[\"wait\"]}}");
        });

        try (VediSMMClient client = clientBuilder().maxRetries(0).buildClient()) {
            RateLimitException error =
                    assertThrows(RateLimitException.class, () -> client.call("listAccounts", CallOptions.empty()));
            assertEquals(429, error.statusCode());
            assertEquals("rate_limited", error.code());
            assertEquals("req_rate_1", error.requestId());
            assertEquals(Duration.ofSeconds(7), error.retryAfter());
            assertInstanceOf(ObjectNode.class, error.validationErrors());
        }
    }

    @Test
    void boundsSuccessfulBodies() throws Exception {
        server = server(exchange -> {
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            respond(exchange, 200, "{\"data\":\"0123456789abcdef\"}");
        });

        try (VediSMMClient client = clientBuilder().maxResponseBytes(8).buildClient()) {
            DecodeException error =
                    assertThrows(DecodeException.class, () -> client.call("listAccounts", CallOptions.empty()));
            assertTrue(error.getMessage().contains("limit"));
        }
    }

    @Test
    void classifiesTimeoutAndSupportsAsyncCancellation() throws Exception {
        CountDownLatch entered = new CountDownLatch(1);
        server = server(exchange -> {
            entered.countDown();
            try {
                Thread.sleep(5_000);
                respond(exchange, 200, "{}");
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
            } catch (IOException ignored) {
                // Expected when the client cancels the exchange.
            }
        });

        try (VediSMMClient client =
                clientBuilder().timeout(Duration.ofMillis(50)).maxRetries(0).buildClient()) {
            assertThrows(TimeoutException.class, () -> client.call("listAccounts", CallOptions.empty()));
        }

        try (VediSMMClient client =
                clientBuilder().timeout(Duration.ofSeconds(10)).maxRetries(0).buildClient()) {
            CompletableFuture<ApiResponse> future = client.callAsync("listAccounts", CallOptions.empty());
            assertTrue(entered.await(1, TimeUnit.SECONDS));
            assertTrue(future.cancel(true));
            assertTrue(future.isCancelled());
        }
    }

    @Test
    void redactsTokenProviderFailuresAndRejectsUnsafeConfiguration() throws Exception {
        server = server(exchange -> respond(exchange, 200, "{}"));
        String secret = "provider-secret-java";
        ClientConfig config = clientBuilder()
                .tokenProvider(() -> {
                    throw new IOException("could not load " + secret);
                })
                .build();
        try (VediSMMClient client = new VediSMMClient(config)) {
            RuntimeException error =
                    assertThrows(RuntimeException.class, () -> client.call("listAccounts", CallOptions.empty()));
            assertFalse(error.toString().contains(secret));
        }

        assertThrows(
                ConfigurationException.class,
                () -> ClientConfig.builder()
                        .baseUri(URI.create("http://example.com/api/v1"))
                        .build());
        assertThrows(
                ConfigurationException.class,
                () -> ClientConfig.builder()
                        .httpClient(HttpClient.newBuilder()
                                .followRedirects(HttpClient.Redirect.ALWAYS)
                                .build())
                        .build());
    }

    @Test
    void rejectsReservedHeadersAndMissingPathParameters() throws Exception {
        server = server(exchange -> respond(exchange, 200, "{}"));
        try (VediSMMClient client = clientBuilder().buildClient()) {
            assertThrows(ConfigurationException.class, () -> client.call("getAccount", CallOptions.empty()));
            assertThrows(
                    ConfigurationException.class,
                    () -> client.call(
                            "listAccounts",
                            CallOptions.builder()
                                    .header("Authorization", "Bearer injected")
                                    .build()));
            assertThrows(
                    ConfigurationException.class,
                    () -> client.call(
                            "listAccounts",
                            CallOptions.builder()
                                    .header("X-API-Token", "injected")
                                    .build()));
        }
    }

    private TestClientBuilder clientBuilder() {
        return new TestClientBuilder(baseUri());
    }

    private URI baseUri() {
        if (server == null) {
            return URI.create("http://127.0.0.1:1");
        }
        return URI.create("http://127.0.0.1:" + server.getAddress().getPort());
    }

    private HttpServer server(ExchangeHandler handler) throws IOException {
        HttpServer created = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        created.createContext("/", exchange -> handler.handle(exchange));
        created.start();
        return created;
    }

    private static void respond(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    @FunctionalInterface
    private interface ExchangeHandler {
        void handle(HttpExchange exchange) throws IOException;
    }

    private static final class TestClientBuilder {
        private final ClientConfig.Builder builder;

        private TestClientBuilder(URI baseUri) {
            this.builder = ClientConfig.builder().baseUri(baseUri).maxRetries(0);
        }

        private TestClientBuilder accessToken(String value) {
            builder.accessToken(value);
            return this;
        }

        private TestClientBuilder tokenProvider(TokenProvider value) {
            builder.tokenProvider(value);
            return this;
        }

        private TestClientBuilder maxRetries(int value) {
            builder.maxRetries(value);
            return this;
        }

        private TestClientBuilder maxResponseBytes(int value) {
            builder.maxResponseBytes(value);
            return this;
        }

        private TestClientBuilder timeout(Duration value) {
            builder.timeout(value);
            return this;
        }

        private TestClientBuilder sleeper(Sleeper value) {
            builder.sleeper(value);
            return this;
        }

        private ClientConfig build() {
            return builder.build();
        }

        private VediSMMClient buildClient() {
            return new VediSMMClient(build());
        }
    }
}
