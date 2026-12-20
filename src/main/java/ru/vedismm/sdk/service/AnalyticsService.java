package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Analytics operation group. */
public final class AnalyticsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public AnalyticsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical getAnalyticsAudience operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAnalyticsAudience")
    public ApiResponse getAnalyticsAudience(CallOptions options) {
        return call("getAnalyticsAudience", options);
    }

    /**
     * Calls the canonical getAnalyticsAudience operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAnalyticsAudienceAsync(CallOptions options) {
        return callAsync("getAnalyticsAudience", options);
    }

    /**
     * Calls the canonical getAnalyticsAudienceReport operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAnalyticsAudienceReport")
    public ApiResponse getAnalyticsAudienceReport(CallOptions options) {
        return call("getAnalyticsAudienceReport", options);
    }

    /**
     * Calls the canonical getAnalyticsAudienceReport operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAnalyticsAudienceReportAsync(CallOptions options) {
        return callAsync("getAnalyticsAudienceReport", options);
    }

    /**
     * Calls the canonical getAnalyticsNetworks operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAnalyticsNetworks")
    public ApiResponse getAnalyticsNetworks(CallOptions options) {
        return call("getAnalyticsNetworks", options);
    }

    /**
     * Calls the canonical getAnalyticsNetworks operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAnalyticsNetworksAsync(CallOptions options) {
        return callAsync("getAnalyticsNetworks", options);
    }

    /**
     * Calls the canonical getAnalyticsSummary operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAnalyticsSummary")
    public ApiResponse getAnalyticsSummary(CallOptions options) {
        return call("getAnalyticsSummary", options);
    }

    /**
     * Calls the canonical getAnalyticsSummary operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAnalyticsSummaryAsync(CallOptions options) {
        return callAsync("getAnalyticsSummary", options);
    }

    /**
     * Calls the canonical getAnalyticsTimeseries operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getAnalyticsTimeseries")
    public ApiResponse getAnalyticsTimeseries(CallOptions options) {
        return call("getAnalyticsTimeseries", options);
    }

    /**
     * Calls the canonical getAnalyticsTimeseries operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getAnalyticsTimeseriesAsync(CallOptions options) {
        return callAsync("getAnalyticsTimeseries", options);
    }

    /**
     * Calls the canonical listAnalyticsPosts operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listAnalyticsPosts")
    public ApiResponse listAnalyticsPosts(CallOptions options) {
        return call("listAnalyticsPosts", options);
    }

    /**
     * Calls the canonical listAnalyticsPosts operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listAnalyticsPostsAsync(CallOptions options) {
        return callAsync("listAnalyticsPosts", options);
    }

    /**
     * Calls the canonical listAnalyticsVkPosts operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listAnalyticsVkPosts")
    public ApiResponse listAnalyticsVkPosts(CallOptions options) {
        return call("listAnalyticsVkPosts", options);
    }

    /**
     * Calls the canonical listAnalyticsVkPosts operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listAnalyticsVkPostsAsync(CallOptions options) {
        return callAsync("listAnalyticsVkPosts", options);
    }
}
