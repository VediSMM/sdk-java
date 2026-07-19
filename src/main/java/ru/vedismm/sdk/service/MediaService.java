package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Media operation group. */
public final class MediaService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public MediaService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical deleteMedia operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteMedia")
    public ApiResponse deleteMedia(CallOptions options) {
        return call("deleteMedia", options);
    }

    /**
     * Calls the canonical deleteMedia operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteMediaAsync(CallOptions options) {
        return callAsync("deleteMedia", options);
    }

    /**
     * Calls the canonical getMedia operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMedia")
    public ApiResponse getMedia(CallOptions options) {
        return call("getMedia", options);
    }

    /**
     * Calls the canonical getMedia operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMediaAsync(CallOptions options) {
        return callAsync("getMedia", options);
    }

    /**
     * Calls the canonical getMediaContent operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getMediaContent")
    public ApiResponse getMediaContent(CallOptions options) {
        return call("getMediaContent", options);
    }

    /**
     * Calls the canonical getMediaContent operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getMediaContentAsync(CallOptions options) {
        return callAsync("getMediaContent", options);
    }

    /**
     * Calls the canonical getSignedMediaContent operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getSignedMediaContent")
    public ApiResponse getSignedMediaContent(CallOptions options) {
        return call("getSignedMediaContent", options);
    }

    /**
     * Calls the canonical getSignedMediaContent operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getSignedMediaContentAsync(CallOptions options) {
        return callAsync("getSignedMediaContent", options);
    }

    /**
     * Calls the canonical listMedia operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listMedia")
    public ApiResponse listMedia(CallOptions options) {
        return call("listMedia", options);
    }

    /**
     * Calls the canonical listMedia operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listMediaAsync(CallOptions options) {
        return callAsync("listMedia", options);
    }

    /**
     * Calls the canonical uploadMedia operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("uploadMedia")
    public ApiResponse uploadMedia(CallOptions options) {
        return call("uploadMedia", options);
    }

    /**
     * Calls the canonical uploadMedia operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> uploadMediaAsync(CallOptions options) {
        return callAsync("uploadMedia", options);
    }
}
