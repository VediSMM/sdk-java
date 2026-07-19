package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Posts operation group. */
public final class PostsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public PostsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical checkPostConstraints operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("checkPostConstraints")
    public ApiResponse checkPostConstraints(CallOptions options) {
        return call("checkPostConstraints", options);
    }

    /**
     * Calls the canonical checkPostConstraints operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> checkPostConstraintsAsync(CallOptions options) {
        return callAsync("checkPostConstraints", options);
    }

    /**
     * Calls the canonical createPostDraft operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createPostDraft")
    public ApiResponse createPostDraft(CallOptions options) {
        return call("createPostDraft", options);
    }

    /**
     * Calls the canonical createPostDraft operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createPostDraftAsync(CallOptions options) {
        return callAsync("createPostDraft", options);
    }

    /**
     * Calls the canonical deletePostDraft operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deletePostDraft")
    public ApiResponse deletePostDraft(CallOptions options) {
        return call("deletePostDraft", options);
    }

    /**
     * Calls the canonical deletePostDraft operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deletePostDraftAsync(CallOptions options) {
        return callAsync("deletePostDraft", options);
    }

    /**
     * Calls the canonical getPost operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getPost")
    public ApiResponse getPost(CallOptions options) {
        return call("getPost", options);
    }

    /**
     * Calls the canonical getPost operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getPostAsync(CallOptions options) {
        return callAsync("getPost", options);
    }

    /**
     * Calls the canonical listPosts operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listPosts")
    public ApiResponse listPosts(CallOptions options) {
        return call("listPosts", options);
    }

    /**
     * Calls the canonical listPosts operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listPostsAsync(CallOptions options) {
        return callAsync("listPosts", options);
    }

    /**
     * Calls the canonical schedulePost operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("schedulePost")
    public ApiResponse schedulePost(CallOptions options) {
        return call("schedulePost", options);
    }

    /**
     * Calls the canonical schedulePost operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> schedulePostAsync(CallOptions options) {
        return callAsync("schedulePost", options);
    }

    /**
     * Calls the canonical unschedulePost operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("unschedulePost")
    public ApiResponse unschedulePost(CallOptions options) {
        return call("unschedulePost", options);
    }

    /**
     * Calls the canonical unschedulePost operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> unschedulePostAsync(CallOptions options) {
        return callAsync("unschedulePost", options);
    }

    /**
     * Calls the canonical updatePostDraft operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updatePostDraft")
    public ApiResponse updatePostDraft(CallOptions options) {
        return call("updatePostDraft", options);
    }

    /**
     * Calls the canonical updatePostDraft operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updatePostDraftAsync(CallOptions options) {
        return callAsync("updatePostDraft", options);
    }
}
