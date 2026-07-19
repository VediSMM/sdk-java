package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Preferences operation group. */
public final class PreferencesService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public PreferencesService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical createContentTemplate operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createContentTemplate")
    public ApiResponse createContentTemplate(CallOptions options) {
        return call("createContentTemplate", options);
    }

    /**
     * Calls the canonical createContentTemplate operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createContentTemplateAsync(CallOptions options) {
        return callAsync("createContentTemplate", options);
    }

    /**
     * Calls the canonical deleteContentTemplate operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteContentTemplate")
    public ApiResponse deleteContentTemplate(CallOptions options) {
        return call("deleteContentTemplate", options);
    }

    /**
     * Calls the canonical deleteContentTemplate operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteContentTemplateAsync(CallOptions options) {
        return callAsync("deleteContentTemplate", options);
    }

    /**
     * Calls the canonical getContentTemplate operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getContentTemplate")
    public ApiResponse getContentTemplate(CallOptions options) {
        return call("getContentTemplate", options);
    }

    /**
     * Calls the canonical getContentTemplate operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getContentTemplateAsync(CallOptions options) {
        return callAsync("getContentTemplate", options);
    }

    /**
     * Calls the canonical getSignatures operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getSignatures")
    public ApiResponse getSignatures(CallOptions options) {
        return call("getSignatures", options);
    }

    /**
     * Calls the canonical getSignatures operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getSignaturesAsync(CallOptions options) {
        return callAsync("getSignatures", options);
    }

    /**
     * Calls the canonical listContentTemplates operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listContentTemplates")
    public ApiResponse listContentTemplates(CallOptions options) {
        return call("listContentTemplates", options);
    }

    /**
     * Calls the canonical listContentTemplates operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listContentTemplatesAsync(CallOptions options) {
        return callAsync("listContentTemplates", options);
    }

    /**
     * Calls the canonical replaceSignatures operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("replaceSignatures")
    public ApiResponse replaceSignatures(CallOptions options) {
        return call("replaceSignatures", options);
    }

    /**
     * Calls the canonical replaceSignatures operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> replaceSignaturesAsync(CallOptions options) {
        return callAsync("replaceSignatures", options);
    }

    /**
     * Calls the canonical updateContentTemplate operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateContentTemplate")
    public ApiResponse updateContentTemplate(CallOptions options) {
        return call("updateContentTemplate", options);
    }

    /**
     * Calls the canonical updateContentTemplate operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateContentTemplateAsync(CallOptions options) {
        return callAsync("updateContentTemplate", options);
    }
}
