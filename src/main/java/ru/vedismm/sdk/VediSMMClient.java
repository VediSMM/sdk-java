package ru.vedismm.sdk;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.BinaryNode;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.time.Instant;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import ru.vedismm.sdk.error.ApiException;
import ru.vedismm.sdk.error.CancelledException;
import ru.vedismm.sdk.error.ConfigurationException;
import ru.vedismm.sdk.error.DecodeException;
import ru.vedismm.sdk.error.PreconditionFailedException;
import ru.vedismm.sdk.error.RateLimitException;
import ru.vedismm.sdk.error.RedirectException;
import ru.vedismm.sdk.error.TimeoutException;
import ru.vedismm.sdk.error.TransportException;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Thread-safe native client for the complete VediSMM public user API v1. */
public final class VediSMMClient implements AutoCloseable {
    private static final Pattern PATH_PARAMETER = Pattern.compile("\\{([^}]+)}");
    private static final Pattern HEADER_NAME = Pattern.compile("^[!#$%&'*+.^_`|~0-9A-Za-z-]+$");
    private static final Set<String> RESERVED_HEADERS =
            Set.of("authorization", "x-api-token", "host", "content-length");
    private static final Set<Integer> RETRY_STATUSES = Set.of(429, 502, 503, 504);
    private static final ObjectMapper JSON = new ObjectMapper();

    private final ClientConfig config;
    private final AtomicBoolean closed = new AtomicBoolean();

    public VediSMMClient() {
        this(ClientConfig.builder().build());
    }

    public VediSMMClient(ClientConfig config) {
        this.config = java.util.Objects.requireNonNull(config, "config");
    }

    /** Executes one canonical operation synchronously. */
    public ApiResponse call(String operationId, CallOptions options) {
        ensureOpen();
        Operation operation = requireOperation(operationId);
        CallOptions callOptions = options == null ? CallOptions.empty() : options;
        Duration timeout = callOptions.timeout() == null ? config.timeout() : callOptions.timeout();
        if (timeout.isZero() || timeout.isNegative()) {
            throw new ConfigurationException("call timeout must be positive");
        }
        long deadline = deadline(timeout);
        String token = resolveToken(operation);
        List<String> secrets = token == null ? List.of() : List.of(token);
        URI uri = buildUri(operation, callOptions);
        PreparedBody body = prepareBody(callOptions);
        Map<String, List<String>> headers = prepareHeaders(callOptions, token, body.present());
        boolean mayRetry = isRetryableMethod(operation.method()) || nonBlank(callOptions.idempotencyKey());

        for (int attempt = 0; ; attempt++) {
            Duration remaining = remaining(deadline);
            HttpRequest request = buildRequest(operation, uri, callOptions, body, headers, remaining);
            try {
                HttpResponse<InputStream> response =
                        config.httpClient().send(request, HttpResponse.BodyHandlers.ofInputStream());
                int status = response.statusCode();
                if (status >= 300 && status < 400) {
                    closeQuietly(response.body());
                    throw new RedirectException(
                            status, response.headers().firstValue("Request-Id").orElse(null));
                }
                if (RETRY_STATUSES.contains(status) && mayRetry && body.replayable() && attempt < config.maxRetries()) {
                    Duration retryAfter = parseRetryAfter(
                            response.headers().firstValue("Retry-After").orElse(null));
                    drainAndClose(response.body(), config.maxErrorBytes());
                    delay(attempt, retryAfter, deadline);
                    continue;
                }
                return decode(response, callOptions, secrets);
            } catch (HttpTimeoutException timeoutFailure) {
                if (mayRetry && body.replayable() && attempt < config.maxRetries() && hasTime(deadline)) {
                    delay(attempt, Duration.ZERO, deadline);
                    continue;
                }
                throw new TimeoutException("VediSMM request timed out", timeoutFailure);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                throw new CancelledException("VediSMM request was cancelled", interrupted);
            } catch (IOException transportFailure) {
                if (mayRetry && body.replayable() && attempt < config.maxRetries() && hasTime(deadline)) {
                    delay(attempt, Duration.ZERO, deadline);
                    continue;
                }
                throw new TransportException(
                        "VediSMM transport failed: " + redact(transportFailure.getMessage(), secrets),
                        transportFailure);
            }
        }
    }

    /** Executes one canonical operation on the configured cancellation-aware executor. */
    public CompletableFuture<ApiResponse> callAsync(String operationId, CallOptions options) {
        ensureOpen();
        CancellableFuture result = new CancellableFuture();
        try {
            Future<?> task = config.asyncExecutor().submit(() -> {
                try {
                    result.complete(call(operationId, options));
                } catch (Throwable failure) {
                    result.completeExceptionally(failure);
                }
            });
            result.attach(task);
            return result;
        } catch (RejectedExecutionException rejected) {
            throw new ConfigurationException("VediSMM async executor rejected the call", rejected);
        }
    }

    @Override
    public void close() {
        if (closed.compareAndSet(false, true) && config.ownsAsyncExecutor()) {
            config.asyncExecutor().shutdownNow();
        }
    }

    @Override
    public String toString() {
        return "VediSMMClient(baseUri=" + config.baseUri() + ")";
    }

    private ApiResponse decode(HttpResponse<InputStream> response, CallOptions options, List<String> secrets) {
        int status = response.statusCode();
        String requestId = response.headers().firstValue("Request-Id").orElse(null);
        String etag = response.headers().firstValue("ETag").orElse(null);
        Map<String, List<String>> headers = response.headers().map();
        if (status >= 400) {
            return throwApiError(response, requestId, secrets);
        }

        try (InputStream stream = response.body()) {
            if (options.sink() != null) {
                copy(stream, options.sink());
                return new ApiResponse(status, headers, null, requestId, etag);
            }
            byte[] bytes = readBounded(stream, config.maxResponseBytes());
            JsonNode data = decodeSuccessBody(
                    bytes, response.headers().firstValue("Content-Type").orElse(""), requestId);
            return new ApiResponse(status, headers, data, requestId, etag);
        } catch (BodyLimitException tooLarge) {
            throw new DecodeException("VediSMM response exceeded the configured body limit", requestId, tooLarge);
        } catch (IOException ioFailure) {
            throw new TransportException(
                    "VediSMM response stream failed: " + redact(ioFailure.getMessage(), secrets), ioFailure);
        }
    }

    private ApiResponse throwApiError(HttpResponse<InputStream> response, String requestId, List<String> secrets) {
        byte[] bytes;
        boolean exceeded = false;
        try (InputStream stream = response.body()) {
            bytes = readBounded(stream, config.maxErrorBytes());
        } catch (BodyLimitException tooLarge) {
            bytes = tooLarge.prefix();
            exceeded = true;
        } catch (IOException ioFailure) {
            throw new TransportException("VediSMM error response stream failed", ioFailure);
        }

        JsonNode problem = null;
        try {
            if (bytes.length > 0) {
                problem = JSON.readTree(bytes);
            }
        } catch (IOException ignored) {
            // A bounded redacted preview is used below.
        }
        int status = response.statusCode();
        String code = problem == null || problem.path("code").asText().isBlank()
                ? "http_status_" + status
                : problem.path("code").asText();
        String detail;
        if (exceeded) {
            detail = "Error response exceeded the diagnostic limit";
        } else if (problem != null && !problem.path("detail").asText().isBlank()) {
            detail = redact(problem.path("detail").asText(), secrets);
        } else {
            detail = redact(new String(bytes, StandardCharsets.UTF_8), secrets);
            if (detail.isBlank()) {
                detail = "HTTP " + status;
            }
        }
        JsonNode validationErrors = problem == null ? null : problem.get("errors");
        String problemRequestId =
                problem == null ? null : emptyToNull(problem.path("request_id").asText());
        String effectiveRequestId = requestId == null ? problemRequestId : requestId;
        Duration retryAfter =
                parseRetryAfter(response.headers().firstValue("Retry-After").orElse(null));
        if (status == 429) {
            throw new RateLimitException(code, detail, validationErrors, effectiveRequestId, retryAfter);
        }
        if (status == 412) {
            throw new PreconditionFailedException(code, detail, validationErrors, effectiveRequestId, retryAfter);
        }
        throw new ApiException(status, code, detail, validationErrors, effectiveRequestId, retryAfter);
    }

    private static JsonNode decodeSuccessBody(byte[] bytes, String contentType, String requestId) {
        if (bytes.length == 0) {
            return null;
        }
        if (contentType.toLowerCase(Locale.ROOT).contains("json")) {
            try {
                return JSON.readTree(bytes);
            } catch (IOException invalidJson) {
                throw new DecodeException("VediSMM returned invalid JSON", requestId, invalidJson);
            }
        }
        return BinaryNode.valueOf(bytes);
    }

    private HttpRequest buildRequest(
            Operation operation,
            URI uri,
            CallOptions options,
            PreparedBody body,
            Map<String, List<String>> headers,
            Duration remaining) {
        HttpRequest.Builder request = HttpRequest.newBuilder(uri).timeout(remaining);
        headers.forEach((name, values) -> values.forEach(value -> request.header(name, value)));
        request.method(operation.method(), body.publisher());
        return request.build();
    }

    private PreparedBody prepareBody(CallOptions options) {
        if (options.jsonBody() != null) {
            try {
                byte[] bytes = JSON.writeValueAsBytes(options.jsonBody());
                return new PreparedBody(() -> HttpRequest.BodyPublishers.ofByteArray(bytes), true, true);
            } catch (JsonProcessingException invalidJson) {
                throw new ConfigurationException("request body is not JSON serializable", invalidJson);
            }
        }
        byte[] raw = options.rawBody();
        if (raw != null) {
            return new PreparedBody(() -> HttpRequest.BodyPublishers.ofByteArray(raw), true, true);
        }
        if (options.bodySupplier() != null) {
            return new PreparedBody(
                    () -> HttpRequest.BodyPublishers.ofInputStream(() -> {
                        try {
                            return options.bodySupplier().open();
                        } catch (IOException failure) {
                            throw new BodySupplierException(failure);
                        }
                    }),
                    true,
                    true);
        }
        return new PreparedBody(HttpRequest.BodyPublishers::noBody, true, false);
    }

    private Map<String, List<String>> prepareHeaders(CallOptions options, String token, boolean hasBody) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        result.put("Accept", List.of("application/json, application/problem+json"));
        options.headers().forEach((name, values) -> {
            validateHeader(name, values);
            result.put(name, List.copyOf(values));
        });
        if (token != null) {
            result.put("Authorization", List.of("Bearer " + token));
            result.put("X-API-Token", List.of(token));
            if (result.keySet().stream().noneMatch("X-VediSMM-Client"::equalsIgnoreCase)) {
                result.put("X-VediSMM-Client", List.of("sdk-java"));
            }
        }
        if (nonBlank(options.idempotencyKey())) {
            validateHeaderValue("idempotency key", options.idempotencyKey());
            result.put("Idempotency-Key", List.of(options.idempotencyKey()));
        }
        if (nonBlank(options.ifMatch())) {
            validateHeaderValue("If-Match", options.ifMatch());
            result.put("If-Match", List.of(options.ifMatch()));
        }
        if (hasBody) {
            String contentType = nonBlank(options.contentType()) ? options.contentType() : "application/json";
            validateHeaderValue("content type", contentType);
            result.put("Content-Type", List.of(contentType));
        }
        return result;
    }

    private URI buildUri(Operation operation, CallOptions options) {
        String path = operation.path();
        Matcher matcher = PATH_PARAMETER.matcher(path);
        Set<String> consumed = new HashSet<>();
        StringBuffer resolved = new StringBuffer();
        while (matcher.find()) {
            String name = matcher.group(1);
            String value = options.path().get(name);
            if (value == null || value.isBlank()) {
                throw new ConfigurationException("missing path parameter: " + name);
            }
            consumed.add(name);
            matcher.appendReplacement(resolved, Matcher.quoteReplacement(percentEncode(value)));
        }
        matcher.appendTail(resolved);
        if (!consumed.equals(options.path().keySet())) {
            Set<String> extra = new HashSet<>(options.path().keySet());
            extra.removeAll(consumed);
            throw new ConfigurationException("unknown path parameters: " + String.join(", ", extra));
        }

        List<String> query = new ArrayList<>();
        options.query().forEach((name, values) -> {
            if (name.isBlank()) {
                throw new ConfigurationException("query parameter name must not be blank");
            }
            for (String value : values) {
                query.add(percentEncode(name) + "=" + percentEncode(value));
            }
        });
        String uri = config.baseUri() + resolved.toString();
        if (!query.isEmpty()) {
            uri += "?" + String.join("&", query);
        }
        try {
            return new URI(uri);
        } catch (URISyntaxException invalid) {
            throw new ConfigurationException("unable to build request URI", invalid);
        }
    }

    private String resolveToken(Operation operation) {
        if (!operation.authenticated() || config.tokenProvider() == null) {
            return null;
        }
        try {
            String token = config.tokenProvider().resolve();
            ClientConfig.validateToken(token);
            return token;
        } catch (ConfigurationException invalid) {
            throw invalid;
        } catch (Exception failure) {
            throw new TransportException("VediSMM token provider failed");
        }
    }

    private void delay(int attempt, Duration retryAfter, long deadline) {
        Duration delay = retryAfter.isZero() ? backoff(attempt) : min(retryAfter, config.maxRetryDelay());
        Duration remaining = remaining(deadline);
        if (delay.compareTo(remaining) >= 0) {
            throw new TimeoutException("VediSMM retry delay exceeded the call deadline", null);
        }
        try {
            config.sleeper().sleep(delay);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
            throw new CancelledException("VediSMM retry was cancelled", interrupted);
        }
    }

    private Duration backoff(int attempt) {
        long multiplier = 1L << Math.min(attempt, 20);
        long baseMillis;
        try {
            baseMillis = Math.multiplyExact(config.retryBaseDelay().toMillis(), multiplier);
        } catch (ArithmeticException overflow) {
            baseMillis = config.maxRetryDelay().toMillis();
        }
        double jitter = 0.5d + Math.max(0d, Math.min(1d, config.random().getAsDouble()));
        long jittered = Math.max(1L, Math.round(baseMillis * jitter));
        return min(Duration.ofMillis(jittered), config.maxRetryDelay());
    }

    private Duration parseRetryAfter(String value) {
        if (value == null || value.isBlank()) {
            return Duration.ZERO;
        }
        try {
            long seconds = Long.parseLong(value.trim());
            return seconds <= 0 ? Duration.ZERO : Duration.ofSeconds(seconds);
        } catch (NumberFormatException ignored) {
            try {
                Instant at = ZonedDateTime.parse(value.trim(), DateTimeFormatter.RFC_1123_DATE_TIME)
                        .toInstant();
                Duration duration = Duration.between(config.clock().instant(), at);
                return duration.isNegative() ? Duration.ZERO : duration;
            } catch (DateTimeParseException invalidDate) {
                return Duration.ZERO;
            }
        }
    }

    private static byte[] readBounded(InputStream stream, long limit) throws IOException, BodyLimitException {
        ByteArrayOutputStream output = new ByteArrayOutputStream((int) Math.min(limit, 8192));
        byte[] buffer = new byte[8192];
        long total = 0;
        int read;
        while ((read = stream.read(buffer)) != -1) {
            if (total + read > limit) {
                int accepted = (int) Math.max(0, limit - total);
                output.write(buffer, 0, accepted);
                throw new BodyLimitException(output.toByteArray());
            }
            output.write(buffer, 0, read);
            total += read;
        }
        return output.toByteArray();
    }

    private static void copy(InputStream source, OutputStream sink) throws IOException {
        byte[] buffer = new byte[8192];
        int read;
        while ((read = source.read(buffer)) != -1) {
            sink.write(buffer, 0, read);
        }
    }

    private static void drainAndClose(InputStream stream, long limit) {
        try (InputStream input = stream) {
            readBounded(input, limit);
        } catch (IOException | BodyLimitException ignored) {
            // A retry never exposes or persists the discarded body.
        }
    }

    private static void closeQuietly(InputStream stream) {
        try {
            stream.close();
        } catch (IOException ignored) {
            // Closing is best effort on an already rejected response.
        }
    }

    private static void validateHeader(String name, List<String> values) {
        if (name == null
                || !HEADER_NAME.matcher(name).matches()
                || RESERVED_HEADERS.contains(name.toLowerCase(Locale.ROOT))) {
            throw new ConfigurationException("invalid or reserved request header: " + name);
        }
        if (values.isEmpty()) {
            throw new ConfigurationException("request header must contain a value: " + name);
        }
        values.forEach(value -> validateHeaderValue(name, value));
    }

    private static void validateHeaderValue(String name, String value) {
        if (value == null
                || value.isBlank()
                || value.indexOf('\r') >= 0
                || value.indexOf('\n') >= 0
                || value.indexOf('\0') >= 0) {
            throw new ConfigurationException(name + " contains an invalid header value");
        }
    }

    private static String percentEncode(String value) {
        byte[] bytes = value.getBytes(StandardCharsets.UTF_8);
        StringBuilder encoded = new StringBuilder(bytes.length * 3);
        for (byte current : bytes) {
            int unsigned = current & 0xff;
            if ((unsigned >= 'a' && unsigned <= 'z')
                    || (unsigned >= 'A' && unsigned <= 'Z')
                    || (unsigned >= '0' && unsigned <= '9')
                    || unsigned == '-'
                    || unsigned == '.'
                    || unsigned == '_'
                    || unsigned == '~') {
                encoded.append((char) unsigned);
            } else {
                encoded.append('%');
                encoded.append(Character.toUpperCase(Character.forDigit((unsigned >>> 4) & 0xf, 16)));
                encoded.append(Character.toUpperCase(Character.forDigit(unsigned & 0xf, 16)));
            }
        }
        return encoded.toString();
    }

    private static String redact(String value, List<String> secrets) {
        if (value == null || value.isBlank()) {
            return "transport failure";
        }
        String redacted = value;
        for (String secret : secrets) {
            if (secret != null && !secret.isEmpty()) {
                redacted = redacted.replace(secret, "[REDACTED]");
            }
        }
        redacted = redacted.replaceAll("(?i)Bearer\\s+[A-Za-z0-9._~+/-]+", "Bearer [REDACTED]");
        redacted = redacted.replaceAll(
                "(?i)(access[_-]?token|refresh[_-]?token|secret)([=:]\\s*)[^\\s,;]+", "$1$2[REDACTED]");
        return redacted.length() > 1024 ? redacted.substring(0, 1024) + "…" : redacted;
    }

    private static Operation requireOperation(String operationId) {
        try {
            return OperationCatalog.require(operationId);
        } catch (IllegalArgumentException invalid) {
            throw new ConfigurationException(invalid.getMessage(), invalid);
        }
    }

    private static boolean isRetryableMethod(String method) {
        return "GET".equals(method) || "PUT".equals(method) || "DELETE".equals(method);
    }

    private static boolean nonBlank(String value) {
        return value != null && !value.isBlank();
    }

    private static String emptyToNull(String value) {
        return value == null || value.isBlank() ? null : value;
    }

    private static long deadline(Duration timeout) {
        long now = System.nanoTime();
        try {
            return Math.addExact(now, timeout.toNanos());
        } catch (ArithmeticException overflow) {
            return Long.MAX_VALUE;
        }
    }

    private static Duration remaining(long deadline) {
        long nanos = deadline - System.nanoTime();
        if (nanos <= 0) {
            throw new TimeoutException("VediSMM call deadline exceeded", null);
        }
        return Duration.ofNanos(nanos);
    }

    private static boolean hasTime(long deadline) {
        return deadline - System.nanoTime() > 0;
    }

    private static Duration min(Duration first, Duration second) {
        return first.compareTo(second) <= 0 ? first : second;
    }

    private void ensureOpen() {
        if (closed.get()) {
            throw new ConfigurationException("VediSMM client is closed");
        }
    }

    private record PreparedBody(
            java.util.function.Supplier<HttpRequest.BodyPublisher> factory, boolean replayable, boolean present) {
        HttpRequest.BodyPublisher publisher() {
            try {
                return factory.get();
            } catch (BodySupplierException failure) {
                throw new TransportException("VediSMM request body supplier failed", failure.getCause());
            }
        }
    }

    private static final class BodySupplierException extends RuntimeException {
        private static final long serialVersionUID = 1L;

        private BodySupplierException(IOException cause) {
            super(cause);
        }
    }

    private static final class BodyLimitException extends Exception {
        private static final long serialVersionUID = 1L;
        private final byte[] prefix;

        private BodyLimitException(byte[] prefix) {
            super("body limit exceeded");
            this.prefix = prefix;
        }

        private byte[] prefix() {
            return prefix;
        }
    }

    private static final class CancellableFuture extends CompletableFuture<ApiResponse> {
        private Future<?> task;

        private synchronized void attach(Future<?> value) {
            this.task = value;
            if (isCancelled()) {
                value.cancel(true);
            }
        }

        @Override
        public synchronized boolean cancel(boolean mayInterruptIfRunning) {
            boolean cancelled = super.cancel(mayInterruptIfRunning);
            if (task != null) {
                task.cancel(mayInterruptIfRunning);
            }
            return cancelled;
        }
    }
}
