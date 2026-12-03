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
     * Calls the canonical commitCalendarImport operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("commitCalendarImport")
    public ApiResponse commitCalendarImport(CallOptions options) {
        return call("commitCalendarImport", options);
    }

    /**
     * Calls the canonical commitCalendarImport operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> commitCalendarImportAsync(CallOptions options) {
        return callAsync("commitCalendarImport", options);
    }

    /**
     * Calls the canonical getCalendarReadiness operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getCalendarReadiness")
    public ApiResponse getCalendarReadiness(CallOptions options) {
        return call("getCalendarReadiness", options);
    }

    /**
     * Calls the canonical getCalendarReadiness operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getCalendarReadinessAsync(CallOptions options) {
        return callAsync("getCalendarReadiness", options);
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

    /**
     * Calls the canonical previewCalendarImport operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("previewCalendarImport")
    public ApiResponse previewCalendarImport(CallOptions options) {
        return call("previewCalendarImport", options);
    }

    /**
     * Calls the canonical previewCalendarImport operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> previewCalendarImportAsync(CallOptions options) {
        return callAsync("previewCalendarImport", options);
    }
}
