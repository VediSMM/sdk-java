package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Shared delegation boundary for domain services. */
public abstract class AbstractService {
    private final VediSMMClient client;

    protected AbstractService(VediSMMClient client) {
        this.client = java.util.Objects.requireNonNull(client, "client");
    }

    protected final ApiResponse call(String operationId, CallOptions options) {
        return client.call(operationId, options);
    }

    protected final CompletableFuture<ApiResponse> callAsync(String operationId, CallOptions options) {
        return client.callAsync(operationId, options);
    }
}
