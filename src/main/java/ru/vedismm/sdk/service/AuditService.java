package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Audit operation group. */
public final class AuditService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public AuditService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical listAuditEvents operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listAuditEvents")
    public ApiResponse listAuditEvents(CallOptions options) {
        return call("listAuditEvents", options);
    }

    /**
     * Calls the canonical listAuditEvents operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listAuditEventsAsync(CallOptions options) {
        return callAsync("listAuditEvents", options);
    }
}
