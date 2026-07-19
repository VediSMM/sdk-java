package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Sessions operation group. */
public final class SessionsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public SessionsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical getSession operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getSession")
    public ApiResponse getSession(CallOptions options) {
        return call("getSession", options);
    }

    /**
     * Calls the canonical getSession operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getSessionAsync(CallOptions options) {
        return callAsync("getSession", options);
    }

    /**
     * Calls the canonical listSessions operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listSessions")
    public ApiResponse listSessions(CallOptions options) {
        return call("listSessions", options);
    }

    /**
     * Calls the canonical listSessions operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listSessionsAsync(CallOptions options) {
        return callAsync("listSessions", options);
    }

    /**
     * Calls the canonical revokeSession operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("revokeSession")
    public ApiResponse revokeSession(CallOptions options) {
        return call("revokeSession", options);
    }

    /**
     * Calls the canonical revokeSession operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> revokeSessionAsync(CallOptions options) {
        return callAsync("revokeSession", options);
    }
}
