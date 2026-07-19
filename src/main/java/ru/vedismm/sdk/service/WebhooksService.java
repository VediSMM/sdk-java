package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Webhooks operation group. */
public final class WebhooksService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public WebhooksService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical createWebhook operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createWebhook")
    public ApiResponse createWebhook(CallOptions options) {
        return call("createWebhook", options);
    }

    /**
     * Calls the canonical createWebhook operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createWebhookAsync(CallOptions options) {
        return callAsync("createWebhook", options);
    }

    /**
     * Calls the canonical deleteWebhook operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("deleteWebhook")
    public ApiResponse deleteWebhook(CallOptions options) {
        return call("deleteWebhook", options);
    }

    /**
     * Calls the canonical deleteWebhook operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> deleteWebhookAsync(CallOptions options) {
        return callAsync("deleteWebhook", options);
    }

    /**
     * Calls the canonical getWebhook operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getWebhook")
    public ApiResponse getWebhook(CallOptions options) {
        return call("getWebhook", options);
    }

    /**
     * Calls the canonical getWebhook operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getWebhookAsync(CallOptions options) {
        return callAsync("getWebhook", options);
    }

    /**
     * Calls the canonical getWebhookDelivery operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getWebhookDelivery")
    public ApiResponse getWebhookDelivery(CallOptions options) {
        return call("getWebhookDelivery", options);
    }

    /**
     * Calls the canonical getWebhookDelivery operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getWebhookDeliveryAsync(CallOptions options) {
        return callAsync("getWebhookDelivery", options);
    }

    /**
     * Calls the canonical listWebhookDeliveries operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listWebhookDeliveries")
    public ApiResponse listWebhookDeliveries(CallOptions options) {
        return call("listWebhookDeliveries", options);
    }

    /**
     * Calls the canonical listWebhookDeliveries operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listWebhookDeliveriesAsync(CallOptions options) {
        return callAsync("listWebhookDeliveries", options);
    }

    /**
     * Calls the canonical listWebhooks operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listWebhooks")
    public ApiResponse listWebhooks(CallOptions options) {
        return call("listWebhooks", options);
    }

    /**
     * Calls the canonical listWebhooks operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listWebhooksAsync(CallOptions options) {
        return callAsync("listWebhooks", options);
    }

    /**
     * Calls the canonical retryWebhookDelivery operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("retryWebhookDelivery")
    public ApiResponse retryWebhookDelivery(CallOptions options) {
        return call("retryWebhookDelivery", options);
    }

    /**
     * Calls the canonical retryWebhookDelivery operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> retryWebhookDeliveryAsync(CallOptions options) {
        return callAsync("retryWebhookDelivery", options);
    }

    /**
     * Calls the canonical rotateWebhookSecret operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("rotateWebhookSecret")
    public ApiResponse rotateWebhookSecret(CallOptions options) {
        return call("rotateWebhookSecret", options);
    }

    /**
     * Calls the canonical rotateWebhookSecret operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> rotateWebhookSecretAsync(CallOptions options) {
        return callAsync("rotateWebhookSecret", options);
    }

    /**
     * Calls the canonical testWebhook operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("testWebhook")
    public ApiResponse testWebhook(CallOptions options) {
        return call("testWebhook", options);
    }

    /**
     * Calls the canonical testWebhook operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> testWebhookAsync(CallOptions options) {
        return callAsync("testWebhook", options);
    }

    /**
     * Calls the canonical updateWebhook operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateWebhook")
    public ApiResponse updateWebhook(CallOptions options) {
        return call("updateWebhook", options);
    }

    /**
     * Calls the canonical updateWebhook operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateWebhookAsync(CallOptions options) {
        return callAsync("updateWebhook", options);
    }
}
