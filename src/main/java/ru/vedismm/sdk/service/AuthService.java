package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Auth operation group. */
public final class AuthService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public AuthService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical forgotPassword operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("forgotPassword")
    public ApiResponse forgotPassword(CallOptions options) {
        return call("forgotPassword", options);
    }

    /**
     * Calls the canonical forgotPassword operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> forgotPasswordAsync(CallOptions options) {
        return callAsync("forgotPassword", options);
    }

    /**
     * Calls the canonical login operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("login")
    public ApiResponse login(CallOptions options) {
        return call("login", options);
    }

    /**
     * Calls the canonical login operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> loginAsync(CallOptions options) {
        return callAsync("login", options);
    }

    /**
     * Calls the canonical logout operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("logout")
    public ApiResponse logout(CallOptions options) {
        return call("logout", options);
    }

    /**
     * Calls the canonical logout operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> logoutAsync(CallOptions options) {
        return callAsync("logout", options);
    }

    /**
     * Calls the canonical logoutAll operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("logoutAll")
    public ApiResponse logoutAll(CallOptions options) {
        return call("logoutAll", options);
    }

    /**
     * Calls the canonical logoutAll operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> logoutAllAsync(CallOptions options) {
        return callAsync("logoutAll", options);
    }

    /**
     * Calls the canonical refresh operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("refresh")
    public ApiResponse refresh(CallOptions options) {
        return call("refresh", options);
    }

    /**
     * Calls the canonical refresh operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> refreshAsync(CallOptions options) {
        return callAsync("refresh", options);
    }

    /**
     * Calls the canonical register operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("register")
    public ApiResponse register(CallOptions options) {
        return call("register", options);
    }

    /**
     * Calls the canonical register operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> registerAsync(CallOptions options) {
        return callAsync("register", options);
    }

    /**
     * Calls the canonical resendVerification operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("resendVerification")
    public ApiResponse resendVerification(CallOptions options) {
        return call("resendVerification", options);
    }

    /**
     * Calls the canonical resendVerification operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> resendVerificationAsync(CallOptions options) {
        return callAsync("resendVerification", options);
    }

    /**
     * Calls the canonical resetPassword operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("resetPassword")
    public ApiResponse resetPassword(CallOptions options) {
        return call("resetPassword", options);
    }

    /**
     * Calls the canonical resetPassword operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> resetPasswordAsync(CallOptions options) {
        return callAsync("resetPassword", options);
    }

    /**
     * Calls the canonical verifyEmail operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("verifyEmail")
    public ApiResponse verifyEmail(CallOptions options) {
        return call("verifyEmail", options);
    }

    /**
     * Calls the canonical verifyEmail operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> verifyEmailAsync(CallOptions options) {
        return callAsync("verifyEmail", options);
    }
}
