package ru.vedismm.sdk.service;

import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.helper.Pager;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes privacy-safe tracking analytics operations. */
public final class TrackingAnalyticsService extends AbstractService {
    public TrackingAnalyticsService(VediSMMClient client) {
        super(client);
    }

    @ApiOperation("getTrackingAnalyticsSummary")
    public ApiResponse summary(Map<String, ?> filter, CallOptions options) {
        return request("getTrackingAnalyticsSummary", filter, options);
    }

    public ApiResponse summary(Map<String, ?> filter) {
        return summary(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> summaryAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("getTrackingAnalyticsSummary", filter, options);
    }

    @ApiOperation("getTrackingAnalyticsTimeseries")
    public ApiResponse timeseries(Map<String, ?> filter, CallOptions options) {
        return request("getTrackingAnalyticsTimeseries", filter, options);
    }

    public ApiResponse timeseries(Map<String, ?> filter) {
        return timeseries(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> timeseriesAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("getTrackingAnalyticsTimeseries", filter, options);
    }

    @ApiOperation("listTrackingAnalyticsLinks")
    public ApiResponse links(Map<String, ?> filter, CallOptions options) {
        return request("listTrackingAnalyticsLinks", filter, options);
    }

    public ApiResponse links(Map<String, ?> filter) {
        return links(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> linksAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("listTrackingAnalyticsLinks", filter, options);
    }

    @ApiOperation("listTrackingAnalyticsPosts")
    public ApiResponse posts(Map<String, ?> filter, CallOptions options) {
        return request("listTrackingAnalyticsPosts", filter, options);
    }

    public ApiResponse posts(Map<String, ?> filter) {
        return posts(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> postsAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("listTrackingAnalyticsPosts", filter, options);
    }

    @ApiOperation("listTrackingAnalyticsSources")
    public ApiResponse sources(Map<String, ?> filter, CallOptions options) {
        return request("listTrackingAnalyticsSources", filter, options);
    }

    public ApiResponse sources(Map<String, ?> filter) {
        return sources(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> sourcesAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("listTrackingAnalyticsSources", filter, options);
    }

    /** Returns coarse country and privacy-thresholded city aggregates. */
    @ApiOperation("getTrackingAnalyticsGeo")
    public ApiResponse geo(Map<String, ?> filter, CallOptions options) {
        return request("getTrackingAnalyticsGeo", filter, options);
    }

    public ApiResponse geo(Map<String, ?> filter) {
        return geo(filter, CallOptions.empty());
    }

    public CompletableFuture<ApiResponse> geoAsync(Map<String, ?> filter, CallOptions options) {
        return requestAsync("getTrackingAnalyticsGeo", filter, options);
    }

    public Pager<JsonNode> iterateLinks(Map<String, ?> filter) {
        return iterate("listTrackingAnalyticsLinks", filter, CallOptions.empty());
    }

    public Pager<JsonNode> iterateLinks(Map<String, ?> filter, CallOptions options) {
        return iterate("listTrackingAnalyticsLinks", filter, options);
    }

    public Pager<JsonNode> iteratePosts(Map<String, ?> filter) {
        return iterate("listTrackingAnalyticsPosts", filter, CallOptions.empty());
    }

    public Pager<JsonNode> iteratePosts(Map<String, ?> filter, CallOptions options) {
        return iterate("listTrackingAnalyticsPosts", filter, options);
    }

    public Pager<JsonNode> iterateSources(Map<String, ?> filter) {
        return iterate("listTrackingAnalyticsSources", filter, CallOptions.empty());
    }

    public Pager<JsonNode> iterateSources(Map<String, ?> filter, CallOptions options) {
        return iterate("listTrackingAnalyticsSources", filter, options);
    }

    private ApiResponse request(String operationId, Map<String, ?> filter, CallOptions options) {
        CallOptions effective = options(options);
        rejectFocusedQuery(effective);
        return call(operationId, effective.withQuery(filter));
    }

    private CompletableFuture<ApiResponse> requestAsync(
            String operationId, Map<String, ?> filter, CallOptions options) {
        CallOptions effective = options(options);
        rejectFocusedQuery(effective);
        return callAsync(operationId, effective.withQuery(filter));
    }

    private Pager<JsonNode> iterate(String operationId, Map<String, ?> filter, CallOptions options) {
        Map<String, Object> base = new LinkedHashMap<>();
        java.util.Objects.requireNonNull(filter, "filter").forEach((name, value) -> {
            if (!"cursor".equals(name)) {
                base.put(name, value);
            }
        });
        Object initial = filter.get("cursor");
        String initialCursor = initial == null ? null : String.valueOf(initial);
        CallOptions effective = options(options);
        rejectFocusedQuery(effective);
        return new Pager<>(
                current -> {
                    Map<String, Object> pageFilter = new LinkedHashMap<>(base);
                    if (current != null) {
                        pageFilter.put("cursor", current);
                    }
                    return TrackingLinksService.page(request(operationId, pageFilter, effective));
                },
                initialCursor);
    }

    private static CallOptions options(CallOptions options) {
        return options == null ? CallOptions.empty() : options;
    }

    private static void rejectFocusedQuery(CallOptions options) {
        TrackingLinksService.rejectReservedQuery(
                options, "from", "to", "link_id", "post_id", "network", "cursor", "limit");
    }
}
