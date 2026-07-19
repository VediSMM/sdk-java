package ru.vedismm.sdk.model;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.List;
import java.util.Map;

/** One immutable VediSMM response with transport metadata. */
public record ApiResponse(
        int statusCode, Map<String, List<String>> headers, JsonNode data, String requestId, String etag) {
    public ApiResponse {
        headers = headers.entrySet().stream()
                .collect(java.util.stream.Collectors.toUnmodifiableMap(
                        Map.Entry::getKey, entry -> List.copyOf(entry.getValue())));
    }
}
