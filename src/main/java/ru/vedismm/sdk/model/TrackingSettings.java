package ru.vedismm.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

/** Server-side per-target tracking behavior for post create and update bodies. */
public record TrackingSettings(
        @JsonProperty("shorten_links") boolean shortenLinks,
        @JsonProperty("add_source") boolean addSource) {
    /** Returns the explicit disabled-by-default settings. */
    public static TrackingSettings disabled() {
        return new TrackingSettings(false, false);
    }

    /** Returns the canonical immutable JSON property map. */
    public Map<String, Object> toMap() {
        return Map.of("shorten_links", shortenLinks, "add_source", addSource);
    }
}
