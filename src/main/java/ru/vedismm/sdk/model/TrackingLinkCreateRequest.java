package ru.vedismm.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/** Immutable request for one tracking link. URL validation remains server-owned. */
public record TrackingLinkCreateRequest(
        @JsonProperty("destination_url") String destinationUrl) {
    public TrackingLinkCreateRequest {
        java.util.Objects.requireNonNull(destinationUrl, "destination URL");
    }

    /** Returns the canonical immutable JSON property map. */
    public Map<String, Object> toMap() {
        return Map.of("destination_url", destinationUrl);
    }
}
