package ru.vedismm.sdk.model;

import java.io.OutputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/** Immutable options for one canonical VediSMM operation. */
public final class CallOptions {
    private static final CallOptions EMPTY = builder().build();

    private final Map<String, String> path;
    private final Map<String, List<String>> query;
    private final Map<String, List<String>> headers;
    private final Object jsonBody;
    private final byte[] rawBody;
    private final InputStreamSupplier bodySupplier;
    private final String contentType;
    private final String idempotencyKey;
    private final String ifMatch;
    private final Duration timeout;
    private final OutputStream sink;

    private CallOptions(Builder builder) {
        this.path = Map.copyOf(builder.path);
        this.query = immutableLists(builder.query);
        this.headers = immutableLists(builder.headers);
        this.jsonBody = builder.jsonBody;
        this.rawBody = builder.rawBody == null ? null : Arrays.copyOf(builder.rawBody, builder.rawBody.length);
        this.bodySupplier = builder.bodySupplier;
        this.contentType = builder.contentType;
        this.idempotencyKey = builder.idempotencyKey;
        this.ifMatch = builder.ifMatch;
        this.timeout = builder.timeout;
        this.sink = builder.sink;

        int bodyCount = (jsonBody == null ? 0 : 1) + (rawBody == null ? 0 : 1) + (bodySupplier == null ? 0 : 1);
        if (bodyCount > 1) {
            throw new IllegalArgumentException("JSON, raw, and supplied request bodies are mutually exclusive");
        }
    }

    public static CallOptions empty() {
        return EMPTY;
    }

    public static Builder builder() {
        return new Builder();
    }

    /** Creates options carrying the required idempotency key for one replay-safe request. */
    public static CallOptions idempotencyKey(String value) {
        return builder().idempotencyKey(value).build();
    }

    /** Creates options carrying the strong ETag required by a conditional mutation. */
    public static CallOptions ifMatch(String value) {
        return builder().ifMatch(value).build();
    }

    /** Returns a copy with the supplied path value replacing any value with the same name. */
    public CallOptions withPath(String name, Object value) {
        return new Builder(this).path(name, value).build();
    }

    /** Returns a copy with supplied query values replacing values with the same names. */
    public CallOptions withQuery(Map<String, ?> values) {
        Builder copy = new Builder(this);
        Objects.requireNonNull(values, "query values").forEach(copy::replaceQuery);
        return copy.build();
    }

    /** Returns a copy whose request body is the supplied JSON value. */
    public CallOptions withJsonBody(Object value) {
        return new Builder(this).replaceJsonBody(value).build();
    }

    public Map<String, String> path() {
        return path;
    }

    public Map<String, List<String>> query() {
        return query;
    }

    public Map<String, List<String>> headers() {
        return headers;
    }

    public Object jsonBody() {
        return jsonBody;
    }

    public byte[] rawBody() {
        return rawBody == null ? null : Arrays.copyOf(rawBody, rawBody.length);
    }

    public InputStreamSupplier bodySupplier() {
        return bodySupplier;
    }

    public String contentType() {
        return contentType;
    }

    public String idempotencyKey() {
        return idempotencyKey;
    }

    public String ifMatch() {
        return ifMatch;
    }

    public Duration timeout() {
        return timeout;
    }

    public OutputStream sink() {
        return sink;
    }

    private static Map<String, List<String>> immutableLists(Map<String, List<String>> source) {
        Map<String, List<String>> copy = new LinkedHashMap<>();
        source.forEach((name, values) -> copy.put(name, List.copyOf(values)));
        return Map.copyOf(copy);
    }

    /** Builder for one call. */
    public static final class Builder {
        private final Map<String, String> path = new LinkedHashMap<>();
        private final Map<String, List<String>> query = new LinkedHashMap<>();
        private final Map<String, List<String>> headers = new LinkedHashMap<>();
        private Object jsonBody;
        private byte[] rawBody;
        private InputStreamSupplier bodySupplier;
        private String contentType;
        private String idempotencyKey;
        private String ifMatch;
        private Duration timeout;
        private OutputStream sink;

        private Builder() {}

        private Builder(CallOptions source) {
            path.putAll(source.path);
            source.query.forEach((name, values) -> query.put(name, new ArrayList<>(values)));
            source.headers.forEach((name, values) -> headers.put(name, new ArrayList<>(values)));
            jsonBody = source.jsonBody;
            rawBody = source.rawBody == null ? null : Arrays.copyOf(source.rawBody, source.rawBody.length);
            bodySupplier = source.bodySupplier;
            contentType = source.contentType;
            idempotencyKey = source.idempotencyKey;
            ifMatch = source.ifMatch;
            timeout = source.timeout;
            sink = source.sink;
        }

        public Builder path(String name, Object value) {
            path.put(name, String.valueOf(value));
            return this;
        }

        public Builder query(String name, Object value) {
            query.computeIfAbsent(name, ignored -> new ArrayList<>()).add(String.valueOf(value));
            return this;
        }

        public Builder query(String name, List<?> values) {
            List<String> strings = values.stream().map(String::valueOf).toList();
            query.computeIfAbsent(name, ignored -> new ArrayList<>()).addAll(strings);
            return this;
        }

        public Builder header(String name, String value) {
            headers.computeIfAbsent(name, ignored -> new ArrayList<>()).add(value);
            return this;
        }

        public Builder jsonBody(Object value) {
            this.jsonBody = value;
            return this;
        }

        public Builder rawBody(byte[] value, String mediaType) {
            this.rawBody = Arrays.copyOf(value, value.length);
            this.contentType = mediaType;
            return this;
        }

        public Builder bodySupplier(InputStreamSupplier value, String mediaType) {
            this.bodySupplier = value;
            this.contentType = mediaType;
            return this;
        }

        public Builder idempotencyKey(String value) {
            this.idempotencyKey = value;
            return this;
        }

        public Builder ifMatch(String value) {
            this.ifMatch = value;
            return this;
        }

        public Builder timeout(Duration value) {
            this.timeout = value;
            return this;
        }

        public Builder sink(OutputStream value) {
            this.sink = value;
            return this;
        }

        public CallOptions build() {
            return new CallOptions(this);
        }

        private void replaceQuery(String name, Object value) {
            Objects.requireNonNull(name, "query name");
            Objects.requireNonNull(value, "query value");
            if (value instanceof Iterable<?> values) {
                List<String> strings = new ArrayList<>();
                values.forEach(item -> strings.add(String.valueOf(item)));
                query.put(name, strings);
                return;
            }
            query.put(name, new ArrayList<>(List.of(String.valueOf(value))));
        }

        private Builder replaceJsonBody(Object value) {
            jsonBody = Objects.requireNonNull(value, "JSON body");
            rawBody = null;
            bodySupplier = null;
            contentType = null;
            return this;
        }
    }
}
