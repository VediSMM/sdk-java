package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Agency operation group. */
public final class AgencyService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public AgencyService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical inviteAgencyClient operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("inviteAgencyClient")
    public ApiResponse inviteAgencyClient(CallOptions options) {
        return call("inviteAgencyClient", options);
    }

    /**
     * Calls the canonical inviteAgencyClient operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> inviteAgencyClientAsync(CallOptions options) {
        return callAsync("inviteAgencyClient", options);
    }

    /**
     * Calls the canonical listAgencyClients operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listAgencyClients")
    public ApiResponse listAgencyClients(CallOptions options) {
        return call("listAgencyClients", options);
    }

    /**
     * Calls the canonical listAgencyClients operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listAgencyClientsAsync(CallOptions options) {
        return callAsync("listAgencyClients", options);
    }

    /**
     * Calls the canonical revokeAgencyClient operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("revokeAgencyClient")
    public ApiResponse revokeAgencyClient(CallOptions options) {
        return call("revokeAgencyClient", options);
    }

    /**
     * Calls the canonical revokeAgencyClient operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> revokeAgencyClientAsync(CallOptions options) {
        return callAsync("revokeAgencyClient", options);
    }
}
