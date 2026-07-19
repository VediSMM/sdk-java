package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Profile operation group. */
public final class ProfileService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public ProfileService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical changePassword operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("changePassword")
    public ApiResponse changePassword(CallOptions options) {
        return call("changePassword", options);
    }

    /**
     * Calls the canonical changePassword operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> changePasswordAsync(CallOptions options) {
        return callAsync("changePassword", options);
    }

    /**
     * Calls the canonical deleteMe operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteMe")
    public ApiResponse deleteMe(CallOptions options) {
        return call("deleteMe", options);
    }

    /**
     * Calls the canonical deleteMe operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteMeAsync(CallOptions options) {
        return callAsync("deleteMe", options);
    }

    /**
     * Calls the canonical getMe operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMe")
    public ApiResponse getMe(CallOptions options) {
        return call("getMe", options);
    }

    /**
     * Calls the canonical getMe operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMeAsync(CallOptions options) {
        return callAsync("getMe", options);
    }

    /**
     * Calls the canonical updateMe operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateMe")
    public ApiResponse updateMe(CallOptions options) {
        return call("updateMe", options);
    }

    /**
     * Calls the canonical updateMe operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateMeAsync(CallOptions options) {
        return callAsync("updateMe", options);
    }
}
