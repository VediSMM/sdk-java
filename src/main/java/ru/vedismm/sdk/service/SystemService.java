package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM System operation group. */
public final class SystemService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public SystemService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical getOpenApi operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getOpenApi")
    public ApiResponse getOpenApi(CallOptions options) {
        return call("getOpenApi", options);
    }

    /**
     * Calls the canonical getOpenApi operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getOpenApiAsync(CallOptions options) {
        return callAsync("getOpenApi", options);
    }

    /**
     * Calls the canonical ping operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("ping")
    public ApiResponse ping(CallOptions options) {
        return call("ping", options);
    }

    /**
     * Calls the canonical ping operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> pingAsync(CallOptions options) {
        return callAsync("ping", options);
    }
}
