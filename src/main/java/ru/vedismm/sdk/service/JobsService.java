package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Publication jobs operation group. */
public final class JobsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public JobsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical deletePostEverywhere operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deletePostEverywhere")
    public ApiResponse deletePostEverywhere(CallOptions options) {
        return call("deletePostEverywhere", options);
    }

    /**
     * Calls the canonical deletePostEverywhere operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deletePostEverywhereAsync(CallOptions options) {
        return callAsync("deletePostEverywhere", options);
    }

    /**
     * Calls the canonical getPublicationJob operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getPublicationJob")
    public ApiResponse getPublicationJob(CallOptions options) {
        return call("getPublicationJob", options);
    }

    /**
     * Calls the canonical getPublicationJob operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getPublicationJobAsync(CallOptions options) {
        return callAsync("getPublicationJob", options);
    }

    /**
     * Calls the canonical listPublicationJobs operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listPublicationJobs")
    public ApiResponse listPublicationJobs(CallOptions options) {
        return call("listPublicationJobs", options);
    }

    /**
     * Calls the canonical listPublicationJobs operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listPublicationJobsAsync(CallOptions options) {
        return callAsync("listPublicationJobs", options);
    }

    /**
     * Calls the canonical publishPost operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("publishPost")
    public ApiResponse publishPost(CallOptions options) {
        return call("publishPost", options);
    }

    /**
     * Calls the canonical publishPost operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> publishPostAsync(CallOptions options) {
        return callAsync("publishPost", options);
    }

    /**
     * Calls the canonical recoverPostTarget operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("recoverPostTarget")
    public ApiResponse recoverPostTarget(CallOptions options) {
        return call("recoverPostTarget", options);
    }

    /**
     * Calls the canonical recoverPostTarget operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> recoverPostTargetAsync(CallOptions options) {
        return callAsync("recoverPostTarget", options);
    }

    /**
     * Calls the canonical retryPostTargets operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("retryPostTargets")
    public ApiResponse retryPostTargets(CallOptions options) {
        return call("retryPostTargets", options);
    }

    /**
     * Calls the canonical retryPostTargets operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> retryPostTargetsAsync(CallOptions options) {
        return callAsync("retryPostTargets", options);
    }
}
