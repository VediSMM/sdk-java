package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Personal tokens operation group. */
public final class PersonalTokensService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public PersonalTokensService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical createPersonalToken operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createPersonalToken")
    public ApiResponse createPersonalToken(CallOptions options) {
        return call("createPersonalToken", options);
    }

    /**
     * Calls the canonical createPersonalToken operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createPersonalTokenAsync(CallOptions options) {
        return callAsync("createPersonalToken", options);
    }

    /**
     * Calls the canonical getPersonalToken operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getPersonalToken")
    public ApiResponse getPersonalToken(CallOptions options) {
        return call("getPersonalToken", options);
    }

    /**
     * Calls the canonical getPersonalToken operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getPersonalTokenAsync(CallOptions options) {
        return callAsync("getPersonalToken", options);
    }

    /**
     * Calls the canonical listPersonalTokens operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listPersonalTokens")
    public ApiResponse listPersonalTokens(CallOptions options) {
        return call("listPersonalTokens", options);
    }

    /**
     * Calls the canonical listPersonalTokens operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listPersonalTokensAsync(CallOptions options) {
        return callAsync("listPersonalTokens", options);
    }

    /**
     * Calls the canonical revokePersonalToken operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("revokePersonalToken")
    public ApiResponse revokePersonalToken(CallOptions options) {
        return call("revokePersonalToken", options);
    }

    /**
     * Calls the canonical revokePersonalToken operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> revokePersonalTokenAsync(CallOptions options) {
        return callAsync("revokePersonalToken", options);
    }

    /**
     * Calls the canonical rotatePersonalToken operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("rotatePersonalToken")
    public ApiResponse rotatePersonalToken(CallOptions options) {
        return call("rotatePersonalToken", options);
    }

    /**
     * Calls the canonical rotatePersonalToken operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> rotatePersonalTokenAsync(CallOptions options) {
        return callAsync("rotatePersonalToken", options);
    }

    /**
     * Calls the canonical updatePersonalToken operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updatePersonalToken")
    public ApiResponse updatePersonalToken(CallOptions options) {
        return call("updatePersonalToken", options);
    }

    /**
     * Calls the canonical updatePersonalToken operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updatePersonalTokenAsync(CallOptions options) {
        return callAsync("updatePersonalToken", options);
    }
}
