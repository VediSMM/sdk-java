package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Accounts operation group. */
public final class AccountsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public AccountsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical checkCommentAttachmentCapabilities operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("checkCommentAttachmentCapabilities")
    public ApiResponse checkCommentAttachmentCapabilities(CallOptions options) {
        return call("checkCommentAttachmentCapabilities", options);
    }

    /**
     * Calls the canonical checkCommentAttachmentCapabilities operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> checkCommentAttachmentCapabilitiesAsync(CallOptions options) {
        return callAsync("checkCommentAttachmentCapabilities", options);
    }

    /**
     * Calls the canonical disconnectAccount operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("disconnectAccount")
    public ApiResponse disconnectAccount(CallOptions options) {
        return call("disconnectAccount", options);
    }

    /**
     * Calls the canonical disconnectAccount operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> disconnectAccountAsync(CallOptions options) {
        return callAsync("disconnectAccount", options);
    }

    /**
     * Calls the canonical getAccount operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAccount")
    public ApiResponse getAccount(CallOptions options) {
        return call("getAccount", options);
    }

    /**
     * Calls the canonical getAccount operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAccountAsync(CallOptions options) {
        return callAsync("getAccount", options);
    }

    /**
     * Calls the canonical listAccounts operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listAccounts")
    public ApiResponse listAccounts(CallOptions options) {
        return call("listAccounts", options);
    }

    /**
     * Calls the canonical listAccounts operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listAccountsAsync(CallOptions options) {
        return callAsync("listAccounts", options);
    }

    /**
     * Calls the canonical verifyAccount operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("verifyAccount")
    public ApiResponse verifyAccount(CallOptions options) {
        return call("verifyAccount", options);
    }

    /**
     * Calls the canonical verifyAccount operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> verifyAccountAsync(CallOptions options) {
        return callAsync("verifyAccount", options);
    }
}
