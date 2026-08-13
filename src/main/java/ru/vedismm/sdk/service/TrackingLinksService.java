package ru.vedismm.sdk.service;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.error.ConfigurationException;
import ru.vedismm.sdk.error.DecodeException;
import ru.vedismm.sdk.helper.Page;
import ru.vedismm.sdk.helper.Pager;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.model.TrackingLinkCreateRequest;

/** Exposes immutable tracking-link lifecycle operations. */
public final class TrackingLinksService extends AbstractService {
    public TrackingLinksService(VediSMMClient client) {
        super(client);
    }

    /** Creates one link without interpreting or rewriting its destination URL. */
    @ApiOperation("createTrackingLink")
    public ApiResponse create(Map<String, ?> request, CallOptions options) {
        CallOptions effective = requireIdempotencyKey(focusedOptions(options));
        return call("createTrackingLink", effective.withJsonBody(immutableRequest(request)));
    }

    /** Creates one link from the typed immutable request. */
    public ApiResponse create(TrackingLinkCreateRequest request, CallOptions options) {
        return create(java.util.Objects.requireNonNull(request, "request").toMap(), options);
    }

    /** Asynchronously creates one link without interpreting its destination URL. */
    public CompletableFuture<ApiResponse> createAsync(Map<String, ?> request, CallOptions options) {
        CallOptions effective = requireIdempotencyKey(focusedOptions(options));
        return callAsync("createTrackingLink", effective.withJsonBody(immutableRequest(request)));
    }

    /** Returns one server-cursor page of non-archived links. */
    @ApiOperation("listTrackingLinks")
    public ApiResponse list(Map<String, ?> query, CallOptions options) {
        CallOptions effective = focusedOptions(options);
        return call("listTrackingLinks", effective.withQuery(immutableRequest(query)));
    }

    public ApiResponse list(Map<String, ?> query) {
        return list(query, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> listAsync(Map<String, ?> query, CallOptions options) {
        CallOptions effective = focusedOptions(options);
        return callAsync("listTrackingLinks", effective.withQuery(immutableRequest(query)));
    }

    /** Lazily follows the opaque tracking-link cursor. */
    public Pager<JsonNode> iterate(Map<String, ?> query) {
        return iterate(query, CallOptions.empty());
    }

    /** Lazily follows the opaque tracking-link cursor while preserving call metadata. */
    public Pager<JsonNode> iterate(Map<String, ?> query, CallOptions options) {
        Map<String, Object> base = mutableWithoutCursor(query);
        String initialCursor = cursor(query);
        CallOptions effective = focusedOptions(options);
        return new Pager<>(current -> page(list(withCursor(base, current), effective)), initialCursor);
    }

    /** Returns one link, including an archived link owned by the caller. */
    @ApiOperation("getTrackingLink")
    public ApiResponse get(long id, CallOptions options) {
        return call("getTrackingLink", focusedOptions(options).withPath("id", id));
    }

    public ApiResponse get(long id) {
        return get(id, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> getAsync(long id, CallOptions options) {
        return callAsync("getTrackingLink", focusedOptions(options).withPath("id", id));
    }

    /** Permanently disables one tracking link. */
    @ApiOperation("disableTrackingLink")
    public ApiResponse disable(long id, CallOptions options) {
        CallOptions effective = requireIfMatch(focusedOptions(options));
        return call("disableTrackingLink", effective.withPath("id", id));
    }

    public CompletableFuture<ApiResponse> disableAsync(long id, CallOptions options) {
        CallOptions effective = requireIfMatch(focusedOptions(options));
        return callAsync("disableTrackingLink", effective.withPath("id", id));
    }

    /** Archives one link without changing its destination or redirect behavior. */
    @ApiOperation("archiveTrackingLink")
    public ApiResponse archive(long id, CallOptions options) {
        CallOptions effective = requireIfMatch(focusedOptions(options));
        return call("archiveTrackingLink", effective.withPath("id", id));
    }

    public CompletableFuture<ApiResponse> archiveAsync(long id, CallOptions options) {
        CallOptions effective = requireIfMatch(focusedOptions(options));
        return callAsync("archiveTrackingLink", effective.withPath("id", id));
    }

    private static CallOptions options(CallOptions options) {
        return options == null ? CallOptions.empty() : options;
    }

    private static CallOptions focusedOptions(CallOptions options) {
        CallOptions effective = options(options);
        rejectReservedQuery(effective, "from", "to", "link_id", "post_id", "network", "cursor", "limit");
        return effective;
    }

    private static Map<String, Object> immutableRequest(Map<String, ?> values) {
        Map<String, Object> copy = new LinkedHashMap<>();
        java.util.Objects.requireNonNull(values, "request values")
                .forEach((name, value) -> copy.put(
                        java.util.Objects.requireNonNull(name, "request name"),
                        java.util.Objects.requireNonNull(value, "request value")));
        return Map.copyOf(copy);
    }

    private static CallOptions requireIdempotencyKey(CallOptions options) {
        String value = headerValue(options, "Idempotency-Key", options.idempotencyKey());
        if (value == null
                || value.length() < 8
                || value.length() > 200
                || value.chars().anyMatch(character -> character < 33 || character > 126)) {
            throw new ConfigurationException("tracking link creation requires an 8-200 character Idempotency-Key");
        }
        return options;
    }

    private static CallOptions requireIfMatch(CallOptions options) {
        String value = headerValue(options, "If-Match", options.ifMatch());
        if (value == null
                || value.isBlank()
                || value.chars().anyMatch(character -> character < 33 || character == 127)) {
            throw new ConfigurationException("tracking link mutation requires a non-blank If-Match value");
        }
        return options;
    }

    private static String headerValue(CallOptions options, String name, String dedicated) {
        if (dedicated != null && !dedicated.isBlank()) {
            return dedicated;
        }
        List<String> values = new ArrayList<>();
        options.headers().forEach((candidate, candidateValues) -> {
            if (candidate.equalsIgnoreCase(name)) {
                values.addAll(candidateValues);
            }
        });
        return values.size() == 1 ? values.get(0) : null;
    }

    static void rejectReservedQuery(CallOptions options, String... names) {
        for (String name : names) {
            if (options.query().containsKey(name)) {
                throw new ConfigurationException("focused service owns query parameter: " + name);
            }
        }
    }

    private static Map<String, Object> mutableWithoutCursor(Map<String, ?> query) {
        Map<String, Object> result = new LinkedHashMap<>();
        java.util.Objects.requireNonNull(query, "query").forEach((name, value) -> {
            if (!"cursor".equals(name)) {
                result.put(name, value);
            }
        });
        return result;
    }

    private static String cursor(Map<String, ?> query) {
        Object value = query.get("cursor");
        return value == null ? null : String.valueOf(value);
    }

    private static Map<String, Object> withCursor(Map<String, Object> query, String cursor) {
        Map<String, Object> result = new LinkedHashMap<>(query);
        if (cursor != null) {
            result.put("cursor", cursor);
        }
        return result;
    }

    static Page<JsonNode> page(ApiResponse response) {
        JsonNode body = response.data();
        if (body == null || !body.path("data").isArray() || !body.path("meta").isObject()) {
            throw new DecodeException("VediSMM returned an invalid cursor page", response.requestId(), null);
        }
        List<JsonNode> data = new ArrayList<>();
        body.path("data").forEach(data::add);
        JsonNode cursor = body.path("meta").get("next_cursor");
        String next = cursor == null || cursor.isNull() ? null : cursor.asText();
        return new Page<>(data, next);
    }
}
