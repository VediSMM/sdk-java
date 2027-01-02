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
     * Calls the canonical createRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createRssSource")
    public ApiResponse createRssSource(CallOptions options) {
        return call("createRssSource", options);
    }

    /**
     * Calls the canonical createRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createRssSourceAsync(CallOptions options) {
        return callAsync("createRssSource", options);
    }

    /**
     * Calls the canonical deleteRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteRssSource")
    public ApiResponse deleteRssSource(CallOptions options) {
        return call("deleteRssSource", options);
    }

    /**
     * Calls the canonical deleteRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteRssSourceAsync(CallOptions options) {
        return callAsync("deleteRssSource", options);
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
     * Calls the canonical getRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getRssSource")
    public ApiResponse getRssSource(CallOptions options) {
        return call("getRssSource", options);
    }

    /**
     * Calls the canonical getRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getRssSourceAsync(CallOptions options) {
        return callAsync("getRssSource", options);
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
     * Calls the canonical listRssSources operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listRssSources")
    public ApiResponse listRssSources(CallOptions options) {
        return call("listRssSources", options);
    }

    /**
     * Calls the canonical listRssSources operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listRssSourcesAsync(CallOptions options) {
        return callAsync("listRssSources", options);
    }

    /**
     * Calls the canonical pauseRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("pauseRssSource")
    public ApiResponse pauseRssSource(CallOptions options) {
        return call("pauseRssSource", options);
    }

    /**
     * Calls the canonical pauseRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> pauseRssSourceAsync(CallOptions options) {
        return callAsync("pauseRssSource", options);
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

    /**
     * Calls the canonical previewRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("previewRssSource")
    public ApiResponse previewRssSource(CallOptions options) {
        return call("previewRssSource", options);
    }

    /**
     * Calls the canonical previewRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> previewRssSourceAsync(CallOptions options) {
        return callAsync("previewRssSource", options);
    }

    /**
     * Calls the canonical updateRssSource operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateRssSource")
    public ApiResponse updateRssSource(CallOptions options) {
        return call("updateRssSource", options);
    }

    /**
     * Calls the canonical updateRssSource operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateRssSourceAsync(CallOptions options) {
        return callAsync("updateRssSource", options);
    }
}
