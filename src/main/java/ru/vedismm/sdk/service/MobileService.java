package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Mobile operation group. */
public final class MobileService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public MobileService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical getMobileActivity operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMobileActivity")
    public ApiResponse getMobileActivity(CallOptions options) {
        return call("getMobileActivity", options);
    }

    /**
     * Calls the canonical getMobileActivity operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMobileActivityAsync(CallOptions options) {
        return callAsync("getMobileActivity", options);
    }

    /**
     * Calls the canonical getMobileAudience operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMobileAudience")
    public ApiResponse getMobileAudience(CallOptions options) {
        return call("getMobileAudience", options);
    }

    /**
     * Calls the canonical getMobileAudience operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMobileAudienceAsync(CallOptions options) {
        return callAsync("getMobileAudience", options);
    }

    /**
     * Calls the canonical getMobileThread operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMobileThread")
    public ApiResponse getMobileThread(CallOptions options) {
        return call("getMobileThread", options);
    }

    /**
     * Calls the canonical getMobileThread operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMobileThreadAsync(CallOptions options) {
        return callAsync("getMobileThread", options);
    }

    /**
     * Calls the canonical listMobileComments operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listMobileComments")
    public ApiResponse listMobileComments(CallOptions options) {
        return call("listMobileComments", options);
    }

    /**
     * Calls the canonical listMobileComments operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listMobileCommentsAsync(CallOptions options) {
        return callAsync("listMobileComments", options);
    }

    /**
     * Calls the canonical respondMobileThread operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("respondMobileThread")
    public ApiResponse respondMobileThread(CallOptions options) {
        return call("respondMobileThread", options);
    }

    /**
     * Calls the canonical respondMobileThread operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> respondMobileThreadAsync(CallOptions options) {
        return callAsync("respondMobileThread", options);
    }
}
