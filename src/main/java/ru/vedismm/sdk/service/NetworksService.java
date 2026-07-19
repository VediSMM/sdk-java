package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Networks operation group. */
public final class NetworksService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public NetworksService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical getNetwork operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getNetwork")
    public ApiResponse getNetwork(CallOptions options) {
        return call("getNetwork", options);
    }

    /**
     * Calls the canonical getNetwork operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getNetworkAsync(CallOptions options) {
        return callAsync("getNetwork", options);
    }

    /**
     * Calls the canonical listNetworks operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listNetworks")
    public ApiResponse listNetworks(CallOptions options) {
        return call("listNetworks", options);
    }

    /**
     * Calls the canonical listNetworks operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listNetworksAsync(CallOptions options) {
        return callAsync("listNetworks", options);
    }
}
