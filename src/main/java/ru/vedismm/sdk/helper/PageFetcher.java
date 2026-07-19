package ru.vedismm.sdk.helper;

/** Fetches one page for the exact opaque cursor received from the API. */
@FunctionalInterface
public interface PageFetcher<T> {
    Page<T> fetch(String cursor);
}
