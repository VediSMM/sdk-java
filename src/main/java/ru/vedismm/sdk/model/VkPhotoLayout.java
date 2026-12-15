package ru.vedismm.sdk.model;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * Display mode for 2–10 photos in a regular VK community post.
 * Set {@code vk_photo_layout} at the top level. Omit it from a patch to keep the saved layout.
 */
public enum VkPhotoLayout {
    /** Default for new posts. */
    @JsonProperty("carousel")
    CAROUSEL,

    /** Display the photos in a grid. */
    @JsonProperty("grid")
    GRID
}
