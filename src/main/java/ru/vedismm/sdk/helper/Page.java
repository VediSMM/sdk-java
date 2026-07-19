package ru.vedismm.sdk.helper;

import java.util.List;

/** One immutable cursor page. */
public record Page<T>(List<T> data, String nextCursor) {
    public Page {
        data = List.copyOf(data);
        if (nextCursor != null && nextCursor.isBlank()) {
            throw new IllegalArgumentException("next cursor must be null or non-blank");
        }
    }
}
