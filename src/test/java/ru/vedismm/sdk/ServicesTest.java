package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.net.InetSocketAddress;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import ru.vedismm.sdk.error.ConfigurationException;
import ru.vedismm.sdk.helper.Pager;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.model.PostTrackingRequestOptions;
import ru.vedismm.sdk.model.TrackingLinkCreateRequest;
import ru.vedismm.sdk.model.TrackingSettings;
import ru.vedismm.sdk.model.VkPhotoLayout;
import ru.vedismm.sdk.service.ApiOperation;
import ru.vedismm.sdk.service.TrackingLinksService;

final class ServicesTest {
    private static final ObjectMapper JSON = new ObjectMapper();
    private HttpServer server;

    @AfterEach
    void stopServer() {
        if (server != null) {
            server.stop(0);
        }
    }

    @Test
    void vkPhotoLayoutIsOnlySentWhenRequested() throws Exception {
        List<CapturedRequest> requests = new ArrayList<>();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(capture(exchange));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            switch (exchange.getRequestURI().getPath()) {
                case "/posts" -> respond(exchange, 201, "{\"data\":{\"options\":{\"vk_photo_layout\":\"grid\"}}}");
                case "/plugin-publications/42/preflight" ->
                    respond(exchange, 200, "{\"data\":{\"vk_photo_layout\":\"grid\"}}");
                default -> respond(exchange, 200, "{}");
            }
        });
        server.start();

        Map<String, Object> grid = Map.of(
                "media_ids",
                List.of(3, 4),
                "vk_photo_layout",
                VkPhotoLayout.GRID,
                "vk_story",
                true,
                "vk_message_button",
                true);
        try (VediSMM sdk = localSdk()) {
            ApiResponse created = sdk.posts()
                    .createPostDraft(CallOptions.idempotencyKey("create-layout").withJsonBody(grid));
            assertEquals(
                    "grid", created.data().at("/data/options/vk_photo_layout").asText());
            sdk.posts().checkPostConstraints(CallOptions.empty().withJsonBody(grid));
            Map<String, Object> draft = new HashMap<>(grid);
            draft.put("project_id", "00000000-0000-4000-8000-000000000001");
            sdk.pluginPublications()
                    .createPluginPublicationDraft(
                            CallOptions.idempotencyKey("plugin-layout").withJsonBody(draft));
            ApiResponse preflight = sdk.pluginPublications()
                    .preflightPluginPublication(
                            CallOptions.empty().withPath("id", 42).withJsonBody(Map.of("action", "publish")));
            assertEquals("grid", preflight.data().at("/data/vk_photo_layout").asText());
            sdk.posts()
                    .updatePostDraft(CallOptions.ifMatch("\"1\"")
                            .withPath("id", 42)
                            .withJsonBody(Map.of("vk_photo_layout", VkPhotoLayout.CAROUSEL)));
            sdk.posts()
                    .updatePostDraft(
                            CallOptions.ifMatch("\"2\"").withPath("id", 42).withJsonBody(Map.of("content", "updated")));
        }

        assertEquals(6, requests.size());
        for (CapturedRequest request : requests.subList(0, 3)) {
            assertTrue(JSON.readTree(request.body()).path("vk_story").asBoolean());
            assertTrue(JSON.readTree(request.body()).path("vk_message_button").asBoolean());
            assertEquals(
                    "grid",
                    JSON.readTree(request.body()).path("vk_photo_layout").asText());
        }
        assertFalse(JSON.readTree(requests.get(3).body()).has("vk_photo_layout"));
        assertEquals(
                "carousel",
                JSON.readTree(requests.get(4).body()).path("vk_photo_layout").asText());
        assertFalse(JSON.readTree(requests.get(5).body()).has("vk_photo_layout"));
    }

    @Test
    void focusedTrackingServicesSendExactLifecycleAndAnalyticsRequests() throws Exception {
        List<CapturedRequest> requests = new ArrayList<>();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(new CapturedRequest(
                    exchange.getRequestMethod(),
                    exchange.getRequestURI().toASCIIString(),
                    exchange.getRequestHeaders().getFirst("Idempotency-Key"),
                    exchange.getRequestHeaders().getFirst("If-Match"),
                    exchange.getRequestHeaders().getFirst("X-Trace"),
                    new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8)));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            respond(exchange, 200, "{}");
        });
        server.start();

        String destination = "https://example.com/path?a=1#fragment";
        ClientConfig config = ClientConfig.builder()
                .baseUri(URI.create("http://127.0.0.1:" + server.getAddress().getPort()))
                .accessToken("tracking-test-token")
                .maxRetries(0)
                .build();
        try (VediSMM sdk = new VediSMM(config)) {
            sdk.trackingLinks().create(Map.of("destination_url", destination), CallOptions.idempotencyKey("create-1"));
            sdk.trackingLinks().disable(42, CallOptions.ifMatch("\"3\""));
            sdk.trackingAnalytics().geo(Map.of("from", "2026-08-01", "to", "2026-08-13"));
        }

        assertEquals(3, requests.size());
        assertEquals("POST", requests.get(0).method());
        assertEquals("/tracking-links", requests.get(0).target());
        assertEquals("create-1", requests.get(0).idempotencyKey());
        assertEquals(
                destination,
                JSON.readTree(requests.get(0).body()).path("destination_url").asText());
        assertEquals("POST", requests.get(1).method());
        assertEquals("/tracking-links/42/disable", requests.get(1).target());
        assertEquals("\"3\"", requests.get(1).ifMatch());
        assertEquals("GET", requests.get(2).method());
        assertEquals(
                "/tracking-analytics/geo", URI.create(requests.get(2).target()).getPath());
        assertTrue(requests.get(2).target().contains("from=2026-08-01"));
        assertTrue(requests.get(2).target().contains("to=2026-08-13"));
    }

    @Test
    void trackingServicesExposeAllExactRoutesWithoutDestinationUpdate() throws Exception {
        List<CapturedRequest> requests = new ArrayList<>();
        server = trackingServer(requests, null);
        Map<String, Object> page = new LinkedHashMap<>();
        page.put("cursor", "opaque +/=");
        page.put("limit", 5);
        Map<String, Object> filter = new LinkedHashMap<>();
        filter.put("from", "2026-08-01");
        filter.put("to", "2026-08-13");
        filter.put("link_id", 42);
        CallOptions traced = CallOptions.builder().header("X-Trace", "kept").build();

        try (VediSMM sdk = localSdk()) {
            sdk.trackingLinks()
                    .create(
                            new TrackingLinkCreateRequest("https://example.com/raw"),
                            CallOptions.builder()
                                    .header("X-Trace", "kept")
                                    .idempotencyKey("create-2")
                                    .build());
            sdk.trackingLinks().list(page, traced);
            sdk.trackingLinks().get(7, traced);
            sdk.trackingLinks()
                    .disable(
                            7,
                            CallOptions.builder()
                                    .header("X-Trace", "kept")
                                    .ifMatch("\"7\"")
                                    .build());
            sdk.trackingLinks()
                    .archive(
                            7,
                            CallOptions.builder()
                                    .header("X-Trace", "kept")
                                    .ifMatch("\"8\"")
                                    .build());
            sdk.trackingAnalytics().summary(filter, traced);
            sdk.trackingAnalytics().timeseries(filter, traced);
            sdk.trackingAnalytics().links(filter, traced);
            sdk.trackingAnalytics().posts(filter, traced);
            sdk.trackingAnalytics().sources(filter, traced);
            sdk.trackingAnalytics().geo(filter, traced);
        }

        assertEquals(
                List.of(
                        "POST /tracking-links",
                        "GET /tracking-links",
                        "GET /tracking-links/7",
                        "POST /tracking-links/7/disable",
                        "POST /tracking-links/7/archive",
                        "GET /tracking-analytics/summary",
                        "GET /tracking-analytics/timeseries",
                        "GET /tracking-analytics/links",
                        "GET /tracking-analytics/posts",
                        "GET /tracking-analytics/sources",
                        "GET /tracking-analytics/geo"),
                requests.stream()
                        .map(request -> request.method() + " "
                                + URI.create(request.target()).getPath())
                        .toList());
        assertTrue(requests.get(1).target().contains("cursor=opaque%20%2B%2F%3D"));
        assertTrue(requests.get(1).target().contains("limit=5"));
        for (CapturedRequest request : requests.subList(5, 11)) {
            assertTrue(request.target().contains("from=2026-08-01"));
            assertTrue(request.target().contains("to=2026-08-13"));
            assertTrue(request.target().contains("link_id=42"));
        }
        requests.forEach(request -> assertEquals("kept", request.trace()));
        assertTrue(Arrays.stream(TrackingLinksService.class.getMethods())
                .noneMatch(method -> method.getName().equals("update")));
    }

    @Test
    void requiredTrackingHeadersAreRejectedBeforeIo() throws Exception {
        AtomicInteger requests = new AtomicInteger();
        server = trackingServer(new ArrayList<>(), requests);
        try (VediSMM sdk = localSdk()) {
            Map<String, String> body = Map.of("destination_url", "https://example.com");
            assertThrows(ConfigurationException.class, () -> sdk.trackingLinks().create(body, null));
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingLinks().create(body, CallOptions.idempotencyKey("short")));
            assertThrows(ConfigurationException.class, () -> sdk.trackingLinks().disable(7, null));
            assertThrows(ConfigurationException.class, () -> sdk.trackingLinks().archive(7, CallOptions.ifMatch(" ")));
        }
        assertEquals(0, requests.get());
    }

    @Test
    void focusedServicesRejectReservedQueryInjectionBeforeIo() throws Exception {
        AtomicInteger requests = new AtomicInteger();
        server = trackingServer(new ArrayList<>(), requests);
        CallOptions injected = CallOptions.builder().query("cursor", "injected").build();
        try (VediSMM sdk = localSdk()) {
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingLinks()
                            .create(
                                    Map.of("destination_url", "https://example.com"),
                                    CallOptions.builder()
                                            .query("cursor", "injected")
                                            .idempotencyKey("create-4")
                                            .build()));
            assertThrows(ConfigurationException.class, () -> sdk.trackingLinks().list(Map.of(), injected));
            assertThrows(ConfigurationException.class, () -> sdk.trackingLinks().get(7, injected));
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingLinks()
                            .disable(
                                    7,
                                    CallOptions.builder()
                                            .query("cursor", "injected")
                                            .ifMatch("\"7\"")
                                            .build()));
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingLinks()
                            .archive(
                                    7,
                                    CallOptions.builder()
                                            .query("cursor", "injected")
                                            .ifMatch("\"8\"")
                                            .build()));
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingAnalytics()
                            .summary(
                                    Map.of("from", "2026-08-01", "to", "2026-08-13"),
                                    CallOptions.builder()
                                            .query("from", "injected")
                                            .build()));
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingLinks().iterate(Map.of(), injected).next());
            assertThrows(
                    ConfigurationException.class,
                    () -> sdk.trackingAnalytics()
                            .iterateLinks(Map.of("from", "2026-08-01", "to", "2026-08-13"), injected)
                            .next());
        }
        assertEquals(0, requests.get());
    }

    @Test
    void focusedCompositionPreservesUnrelatedImmutableCallOptions() {
        java.io.ByteArrayOutputStream sink = new java.io.ByteArrayOutputStream();
        CallOptions base = CallOptions.builder()
                .path("existing", 1)
                .query("extension", "kept")
                .header("X-Trace", "kept")
                .rawBody(new byte[] {1, 2}, "application/octet-stream")
                .idempotencyKey("create-3")
                .ifMatch("\"9\"")
                .timeout(Duration.ofSeconds(7))
                .sink(sink)
                .build();

        CallOptions merged =
                base.withPath("id", 42).withQuery(Map.of("cursor", "opaque")).withJsonBody(Map.of("ok", true));

        assertEquals(Map.of("existing", "1", "id", "42"), merged.path());
        assertEquals(List.of("kept"), merged.query().get("extension"));
        assertEquals(List.of("opaque"), merged.query().get("cursor"));
        assertEquals(List.of("kept"), merged.headers().get("X-Trace"));
        assertEquals("create-3", merged.idempotencyKey());
        assertEquals("\"9\"", merged.ifMatch());
        assertEquals(Duration.ofSeconds(7), merged.timeout());
        assertEquals(sink, merged.sink());
        assertNull(merged.rawBody());
        assertNull(merged.bodySupplier());
        assertNull(merged.contentType());
        assertEquals(Map.of("existing", "1"), base.path());
        assertEquals(Map.of("extension", List.of("kept")), base.query());
        assertTrue(Arrays.equals(new byte[] {1, 2}, base.rawBody()));
        assertNull(base.jsonBody());
        assertThrows(UnsupportedOperationException.class, () -> merged.path().put("other", "2"));
        assertThrows(
                UnsupportedOperationException.class,
                () -> merged.query().get("cursor").add("changed"));
    }

    @Test
    void focusedPagersPreserveFiltersAndFollowOpaqueServerCursors() throws Exception {
        List<CapturedRequest> requests = new ArrayList<>();
        AtomicInteger pages = new AtomicInteger();
        server = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        server.createContext("/", exchange -> {
            requests.add(capture(exchange));
            String cursor = exchange.getRequestURI().getRawQuery();
            String next = cursor != null && cursor.contains("cursor=") ? "null" : "\"opaque +/=\"";
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            respond(
                    exchange,
                    200,
                    "{\"data\":[{\"page\":" + pages.incrementAndGet()
                            + "}],\"meta\":{\"next_cursor\":" + next + ",\"has_more\":" + !"null".equals(next)
                            + ",\"limit\":1}}");
        });
        server.start();
        Map<String, Object> filter = new LinkedHashMap<>();
        filter.put("from", "2026-08-01");
        filter.put("to", "2026-08-13");
        filter.put("limit", 1);

        try (VediSMM sdk = localSdk()) {
            List<Pager<JsonNode>> pagers = List.of(
                    sdk.trackingLinks().iterate(Map.of("limit", 1)),
                    sdk.trackingAnalytics().iterateLinks(filter),
                    sdk.trackingAnalytics().iteratePosts(filter),
                    sdk.trackingAnalytics().iterateSources(filter));
            for (Pager<JsonNode> pager : pagers) {
                assertEquals(1, pager.next().orElseThrow().path("page").asInt() % 2);
                assertTrue(pager.next().isPresent());
                assertTrue(pager.next().isEmpty());
            }
        }

        assertEquals(8, requests.size());
        for (int index = 0; index < requests.size(); index += 2) {
            assertFalse(requests.get(index).target().contains("cursor="));
            assertTrue(requests.get(index + 1).target().contains("cursor=opaque%20%2B%2F%3D"));
            if (requests.get(index).target().contains("tracking-analytics")) {
                assertTrue(requests.get(index).target().contains("from=2026-08-01"));
                assertTrue(requests.get(index + 1).target().contains("to=2026-08-13"));
            }
        }
    }

    @Test
    void trackingSettingsExposeExplicitImmutablePostShape() {
        TrackingSettings settings = TrackingSettings.disabled();
        Map<String, Object> options = new PostTrackingRequestOptions(settings).toMap();

        assertEquals(Map.of("shorten_links", false, "add_source", false), settings.toMap());
        assertEquals(Map.of("tracking", settings.toMap()), options);
        assertThrows(UnsupportedOperationException.class, () -> settings.toMap().put("shorten_links", true));
        assertThrows(UnsupportedOperationException.class, () -> options.put("other", true));
    }

    @Test
    void domainServicesOwnExactlyAllCanonicalOperations() throws Exception {
        JsonNode manifest = JSON.readTree(Files.readAllBytes(Path.of("contract/sdk-operations.json")));
        Set<String> expected = new HashSet<>();
        manifest.path("operations")
                .forEach(
                        operation -> expected.add(operation.path("operation_id").asText()));

        Map<String, List<String>> ownership = VediSMM.operationOwnership();
        assertEquals(23, ownership.size());
        Set<String> actual = new HashSet<>();
        ownership.forEach((service, operations) -> {
            assertFalse(service.isBlank());
            assertFalse(operations.isEmpty());
            operations.forEach(operation -> assertTrue(actual.add(operation), "duplicate owner: " + operation));
        });
        assertEquals(expected, actual);
    }

    @Test
    void everyCanonicalMethodHasSyncAndCancellationAwareAsyncSurface() {
        Map<String, Class<?>> services = new HashMap<>();
        VediSMM.serviceTypes().forEach((name, type) -> services.put(name, type));
        assertEquals(23, services.size());

        Set<String> annotated = new HashSet<>();
        services.values().forEach(type -> {
            for (Method method : type.getDeclaredMethods()) {
                ApiOperation operation = method.getAnnotation(ApiOperation.class);
                if (operation == null) {
                    continue;
                }
                assertTrue(Modifier.isPublic(method.getModifiers()));
                assertEquals(ApiResponse.class, method.getReturnType());
                assertTrue(annotated.add(operation.value()));
                try {
                    Method async = type.getDeclaredMethod(method.getName() + "Async", method.getParameterTypes());
                    assertEquals(CompletableFuture.class, async.getReturnType());
                } catch (NoSuchMethodException missing) {
                    throw new AssertionError("missing async method for " + operation.value(), missing);
                }
            }
        });
        assertEquals(OperationCatalog.operationIds(), annotated);
    }

    @Test
    void facadeBuildsAllServicesAroundOneClient() {
        try (VediSMM sdk = new VediSMM(ClientConfig.builder().maxRetries(0).build())) {
            assertNotNull(sdk.system());
            assertNotNull(sdk.auth());
            assertNotNull(sdk.profile());
            assertNotNull(sdk.sessions());
            assertNotNull(sdk.audit());
            assertNotNull(sdk.personalTokens());
            assertNotNull(sdk.preferences());
            assertNotNull(sdk.networks());
            assertNotNull(sdk.connections());
            assertNotNull(sdk.accounts());
            assertNotNull(sdk.groups());
            assertNotNull(sdk.media());
            assertNotNull(sdk.posts());
            assertNotNull(sdk.jobs());
            assertNotNull(sdk.calendar());
            assertNotNull(sdk.analytics());
            assertNotNull(sdk.trackingLinks());
            assertNotNull(sdk.trackingAnalytics());
            assertNotNull(sdk.webhooks());
        }
    }

    private static void respond(HttpExchange exchange, int status, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
        exchange.sendResponseHeaders(status, bytes.length);
        exchange.getResponseBody().write(bytes);
        exchange.close();
    }

    private HttpServer trackingServer(List<CapturedRequest> requests, AtomicInteger count) throws IOException {
        HttpServer created = HttpServer.create(new InetSocketAddress("127.0.0.1", 0), 0);
        created.createContext("/", exchange -> {
            if (count != null) {
                count.incrementAndGet();
            }
            requests.add(capture(exchange));
            exchange.getResponseHeaders().add("Content-Type", "application/json");
            respond(exchange, 200, "{}");
        });
        created.start();
        return created;
    }

    private VediSMM localSdk() {
        return new VediSMM(ClientConfig.builder()
                .baseUri(URI.create("http://127.0.0.1:" + server.getAddress().getPort()))
                .accessToken("tracking-test-token")
                .maxRetries(0)
                .build());
    }

    private static CapturedRequest capture(HttpExchange exchange) throws IOException {
        return new CapturedRequest(
                exchange.getRequestMethod(),
                exchange.getRequestURI().toASCIIString(),
                exchange.getRequestHeaders().getFirst("Idempotency-Key"),
                exchange.getRequestHeaders().getFirst("If-Match"),
                exchange.getRequestHeaders().getFirst("X-Trace"),
                new String(exchange.getRequestBody().readAllBytes(), StandardCharsets.UTF_8));
    }

    private record CapturedRequest(
            String method, String target, String idempotencyKey, String ifMatch, String trace, String body) {}
}
