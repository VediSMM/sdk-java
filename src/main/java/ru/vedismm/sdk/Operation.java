package ru.vedismm.sdk;

import java.util.List;

/** One immutable canonical public API operation. */
public record Operation(
        String id,
        String method,
        String path,
        boolean authenticated,
        List<String> scopes,
        List<String> requestContentTypes,
        List<String> responseStatuses,
        List<String> capabilities) {
    public Operation {
        scopes = List.copyOf(scopes);
        requestContentTypes = List.copyOf(requestContentTypes);
        responseStatuses = List.copyOf(responseStatuses);
        capabilities = List.copyOf(capabilities);
    }
}
