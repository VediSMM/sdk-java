package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Connections operation group. */
public final class ConnectionsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public ConnectionsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical cancelAccountConnection operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("cancelAccountConnection")
    public ApiResponse cancelAccountConnection(CallOptions options) {
        return call("cancelAccountConnection", options);
    }

    /**
     * Calls the canonical cancelAccountConnection operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> cancelAccountConnectionAsync(CallOptions options) {
        return callAsync("cancelAccountConnection", options);
    }

    /**
     * Calls the canonical confirmAccountConnection operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("confirmAccountConnection")
    public ApiResponse confirmAccountConnection(CallOptions options) {
        return call("confirmAccountConnection", options);
    }

    /**
     * Calls the canonical confirmAccountConnection operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> confirmAccountConnectionAsync(CallOptions options) {
        return callAsync("confirmAccountConnection", options);
    }

    /**
     * Calls the canonical getAccountConnection operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAccountConnection")
    public ApiResponse getAccountConnection(CallOptions options) {
        return call("getAccountConnection", options);
    }

    /**
     * Calls the canonical getAccountConnection operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAccountConnectionAsync(CallOptions options) {
        return callAsync("getAccountConnection", options);
    }

    /**
     * Calls the canonical startAccountConnection operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("startAccountConnection")
    public ApiResponse startAccountConnection(CallOptions options) {
        return call("startAccountConnection", options);
    }

    /**
     * Calls the canonical startAccountConnection operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> startAccountConnectionAsync(CallOptions options) {
        return callAsync("startAccountConnection", options);
    }
}
