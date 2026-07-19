package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Calendar operation group. */
public final class CalendarService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public CalendarService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical listCalendarEvents operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listCalendarEvents")
    public ApiResponse listCalendarEvents(CallOptions options) {
        return call("listCalendarEvents", options);
    }

    /**
     * Calls the canonical listCalendarEvents operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listCalendarEventsAsync(CallOptions options) {
        return callAsync("listCalendarEvents", options);
    }
}
