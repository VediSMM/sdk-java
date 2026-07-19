package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Groups operation group. */
public final class GroupsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public GroupsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical createGroup operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createGroup")
    public ApiResponse createGroup(CallOptions options) {
        return call("createGroup", options);
    }

    /**
     * Calls the canonical createGroup operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createGroupAsync(CallOptions options) {
        return callAsync("createGroup", options);
    }

    /**
     * Calls the canonical deleteGroup operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteGroup")
    public ApiResponse deleteGroup(CallOptions options) {
        return call("deleteGroup", options);
    }

    /**
     * Calls the canonical deleteGroup operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteGroupAsync(CallOptions options) {
        return callAsync("deleteGroup", options);
    }

    /**
     * Calls the canonical getGroup operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getGroup")
    public ApiResponse getGroup(CallOptions options) {
        return call("getGroup", options);
    }

    /**
     * Calls the canonical getGroup operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getGroupAsync(CallOptions options) {
        return callAsync("getGroup", options);
    }

    /**
     * Calls the canonical listGroups operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listGroups")
    public ApiResponse listGroups(CallOptions options) {
        return call("listGroups", options);
    }

    /**
     * Calls the canonical listGroups operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listGroupsAsync(CallOptions options) {
        return callAsync("listGroups", options);
    }

    /**
     * Calls the canonical replaceGroupAccounts operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("replaceGroupAccounts")
    public ApiResponse replaceGroupAccounts(CallOptions options) {
        return call("replaceGroupAccounts", options);
    }

    /**
     * Calls the canonical replaceGroupAccounts operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> replaceGroupAccountsAsync(CallOptions options) {
        return callAsync("replaceGroupAccounts", options);
    }

    /**
     * Calls the canonical updateGroup operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateGroup")
    public ApiResponse updateGroup(CallOptions options) {
        return call("updateGroup", options);
    }

    /**
     * Calls the canonical updateGroup operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateGroupAsync(CallOptions options) {
        return callAsync("updateGroup", options);
    }
}
