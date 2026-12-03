package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Plugin publications operation group. */
public final class PluginPublicationsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public PluginPublicationsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical createPluginPublicationDraft operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createPluginPublicationDraft")
    public ApiResponse createPluginPublicationDraft(CallOptions options) {
        return call("createPluginPublicationDraft", options);
    }

    /**
     * Calls the canonical createPluginPublicationDraft operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createPluginPublicationDraftAsync(CallOptions options) {
        return callAsync("createPluginPublicationDraft", options);
    }

    /**
     * Calls the canonical preflightPluginPublication operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("preflightPluginPublication")
    public ApiResponse preflightPluginPublication(CallOptions options) {
        return call("preflightPluginPublication", options);
    }

    /**
     * Calls the canonical preflightPluginPublication operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> preflightPluginPublicationAsync(CallOptions options) {
        return callAsync("preflightPluginPublication", options);
    }

    /**
     * Calls the canonical publishPluginPublication operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("publishPluginPublication")
    public ApiResponse publishPluginPublication(CallOptions options) {
        return call("publishPluginPublication", options);
    }

    /**
     * Calls the canonical publishPluginPublication operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> publishPluginPublicationAsync(CallOptions options) {
        return callAsync("publishPluginPublication", options);
    }

    /**
     * Calls the canonical schedulePluginPublication operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("schedulePluginPublication")
    public ApiResponse schedulePluginPublication(CallOptions options) {
        return call("schedulePluginPublication", options);
    }

    /**
     * Calls the canonical schedulePluginPublication operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> schedulePluginPublicationAsync(CallOptions options) {
        return callAsync("schedulePluginPublication", options);
    }
}
