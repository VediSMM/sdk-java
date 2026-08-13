package ru.vedismm.sdk.model;

import java.util.Map;

/** Canonical post request options containing explicit tracking settings. */
public record PostTrackingRequestOptions(TrackingSettings tracking) {
    public PostTrackingRequestOptions {
        java.util.Objects.requireNonNull(tracking, "tracking settings");
    }

    /** Returns the canonical immutable nested JSON property map. */
    public Map<String, Object> toMap() {
        return Map.of("tracking", tracking.toMap());
    }
}
