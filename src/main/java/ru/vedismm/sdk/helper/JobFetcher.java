package ru.vedismm.sdk.helper;

import com.fasterxml.jackson.databind.JsonNode;

/** Fetches the current publication-job representation. */
@FunctionalInterface
public interface JobFetcher {
    JsonNode fetch() throws Exception;
}
