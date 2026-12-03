package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM Projects operation group. */
public final class ProjectsService extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public ProjectsService(VediSMMClient client) {
        super(client);
    }

    /**
     * Calls the canonical archiveProject operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("archiveProject")
    public ApiResponse archiveProject(CallOptions options) {
        return call("archiveProject", options);
    }

    /**
     * Calls the canonical archiveProject operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> archiveProjectAsync(CallOptions options) {
        return callAsync("archiveProject", options);
    }

    /**
     * Calls the canonical attachProjectAsset operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("attachProjectAsset")
    public ApiResponse attachProjectAsset(CallOptions options) {
        return call("attachProjectAsset", options);
    }

    /**
     * Calls the canonical attachProjectAsset operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> attachProjectAssetAsync(CallOptions options) {
        return callAsync("attachProjectAsset", options);
    }

    /**
     * Calls the canonical createProject operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("createProject")
    public ApiResponse createProject(CallOptions options) {
        return call("createProject", options);
    }

    /**
     * Calls the canonical createProject operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> createProjectAsync(CallOptions options) {
        return callAsync("createProject", options);
    }

    /**
     * Calls the canonical getProject operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("getProject")
    public ApiResponse getProject(CallOptions options) {
        return call("getProject", options);
    }

    /**
     * Calls the canonical getProject operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> getProjectAsync(CallOptions options) {
        return callAsync("getProject", options);
    }

    /**
     * Calls the canonical listProjects operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("listProjects")
    public ApiResponse listProjects(CallOptions options) {
        return call("listProjects", options);
    }

    /**
     * Calls the canonical listProjects operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> listProjectsAsync(CallOptions options) {
        return callAsync("listProjects", options);
    }

    /**
     * Calls the canonical updateProject operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation("updateProject")
    public ApiResponse updateProject(CallOptions options) {
        return call("updateProject", options);
    }

    /**
     * Calls the canonical updateProject operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> updateProjectAsync(CallOptions options) {
        return callAsync("updateProject", options);
    }
}
