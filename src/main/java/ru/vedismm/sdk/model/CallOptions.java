package ru.vedismm.sdk.model;

import java.io.OutputStream;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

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
    }
}
