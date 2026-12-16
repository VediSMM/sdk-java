package ru.vedismm.sdk;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Canonical immutable user-operation catalog for VediSMM API contract 1.12.0. */
public final class OperationCatalog {
    private static final Map<String, Operation> OPERATIONS = Map.ofEntries(
            Map.entry(
                    "archiveProject",
                    new Operation(
                            "archiveProject",
                            "DELETE",
                            "/projects/{project_id}",
                            true,
                            List.of("projects:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "412", "428", "500"),
                            List.of("authenticated", "optimistic_concurrency"))),
            Map.entry(
                    "archiveTrackingLink",
                    new Operation(
                            "archiveTrackingLink",
                            "POST",
                            "/tracking-links/{id}/archive",
                            true,
                            List.of("tracking:write"),
                            List.of(),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500",
                                    "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "attachProjectAsset",
                    new Operation(
                            "attachProjectAsset",
                            "POST",
                            "/projects/{project_id}/assets",
                            true,
                            List.of("media:write", "projects:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "cancelAccountConnection",
                    new Operation(
                            "cancelAccountConnection",
                            "DELETE",
                            "/connection-sessions/{id}",
                            true,
                            List.of("accounts:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "changePassword",
                    new Operation(
                            "changePassword",
                            "PUT",
                            "/me/password",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("204", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "checkCommentAttachmentCapabilities",
                    new Operation(
                            "checkCommentAttachmentCapabilities",
                            "POST",
                            "/accounts/{id}/comment-attachment-capabilities",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "404", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "checkPostConstraints",
                    new Operation(
                            "checkPostConstraints",
                            "POST",
                            "/posts/constraints",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "commitCalendarImport",
                    new Operation(
                            "commitCalendarImport",
                            "POST",
                            "/calendar/import/commit",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "idempotency_key"))),
            Map.entry(
                    "confirmAccountConnection",
                    new Operation(
                            "confirmAccountConnection",
                            "POST",
                            "/connection-sessions/{id}/confirm",
                            true,
                            List.of("accounts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "idempotency_key"))),
            Map.entry(
                    "createContentTemplate",
                    new Operation(
                            "createContentTemplate",
                            "POST",
                            "/me/templates",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "createGroup",
                    new Operation(
                            "createGroup",
                            "POST",
                            "/groups",
                            true,
                            List.of("groups:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "createPersonalToken",
                    new Operation(
                            "createPersonalToken",
                            "POST",
                            "/personal-tokens",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "createPluginPublicationDraft",
                    new Operation(
                            "createPluginPublicationDraft",
                            "POST",
                            "/plugin-publications/drafts",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response", "idempotency_key"))),
            Map.entry(
                    "createPostDraft",
                    new Operation(
                            "createPostDraft",
                            "POST",
                            "/posts",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response", "idempotency_key"))),
            Map.entry(
                    "createProject",
                    new Operation(
                            "createProject",
                            "POST",
                            "/projects",
                            true,
                            List.of("projects:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "createTrackingLink",
                    new Operation(
                            "createTrackingLink",
                            "POST",
                            "/tracking-links",
                            true,
                            List.of("tracking:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500", "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "createWebhook",
                    new Operation(
                            "createWebhook",
                            "POST",
                            "/webhooks",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response", "idempotency_key"))),
            Map.entry(
                    "deleteContentTemplate",
                    new Operation(
                            "deleteContentTemplate",
                            "DELETE",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "412", "428", "500"),
                            List.of("authenticated", "optimistic_concurrency"))),
            Map.entry(
                    "deleteGroup",
                    new Operation(
                            "deleteGroup",
                            "DELETE",
                            "/groups/{id}",
                            true,
                            List.of("groups:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "412", "428", "500"),
                            List.of("authenticated", "optimistic_concurrency"))),
            Map.entry(
                    "deleteMe",
                    new Operation(
                            "deleteMe",
                            "DELETE",
                            "/me",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "409", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "deleteMedia",
                    new Operation(
                            "deleteMedia",
                            "DELETE",
                            "/media/{id}",
                            true,
                            List.of("media:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "deletePostDraft",
                    new Operation(
                            "deletePostDraft",
                            "DELETE",
                            "/posts/{id}",
                            true,
                            List.of("posts:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "412", "428", "500"),
                            List.of("authenticated", "optimistic_concurrency"))),
            Map.entry(
                    "deletePostEverywhere",
                    new Operation(
                            "deletePostEverywhere",
                            "POST",
                            "/posts/{id}/delete-everywhere",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "deleteWebhook",
                    new Operation(
                            "deleteWebhook",
                            "DELETE",
                            "/webhooks/{webhook_id}",
                            true,
                            List.of("webhooks:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "412", "428", "500"),
                            List.of("authenticated", "optimistic_concurrency"))),
            Map.entry(
                    "disableTrackingLink",
                    new Operation(
                            "disableTrackingLink",
                            "POST",
                            "/tracking-links/{id}/disable",
                            true,
                            List.of("tracking:write"),
                            List.of(),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500",
                                    "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "disconnectAccount",
                    new Operation(
                            "disconnectAccount",
                            "DELETE",
                            "/accounts/{id}",
                            true,
                            List.of("accounts:write"),
                            List.of(),
                            List.of("200", "401", "403", "404", "409", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "forgotPassword",
                    new Operation(
                            "forgotPassword",
                            "POST",
                            "/auth/forgot-password",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("202", "400", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "service_unavailable"))),
            Map.entry(
                    "getAccount",
                    new Operation(
                            "getAccount",
                            "GET",
                            "/accounts/{id}",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getAccountConnection",
                    new Operation(
                            "getAccountConnection",
                            "GET",
                            "/connection-sessions/{id}",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getAnalyticsAudience",
                    new Operation(
                            "getAnalyticsAudience",
                            "GET",
                            "/analytics/audience",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getAnalyticsNetworks",
                    new Operation(
                            "getAnalyticsNetworks",
                            "GET",
                            "/analytics/networks",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getAnalyticsSummary",
                    new Operation(
                            "getAnalyticsSummary",
                            "GET",
                            "/analytics/summary",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getAnalyticsTimeseries",
                    new Operation(
                            "getAnalyticsTimeseries",
                            "GET",
                            "/analytics/timeseries",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getCalendarReadiness",
                    new Operation(
                            "getCalendarReadiness",
                            "GET",
                            "/calendar/readiness",
                            true,
                            List.of("calendar:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getContentTemplate",
                    new Operation(
                            "getContentTemplate",
                            "GET",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "getGroup",
                    new Operation(
                            "getGroup",
                            "GET",
                            "/groups/{id}",
                            true,
                            List.of("groups:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "getMe",
                    new Operation(
                            "getMe",
                            "GET",
                            "/me",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getMedia",
                    new Operation(
                            "getMedia",
                            "GET",
                            "/media/{id}",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getMediaContent",
                    new Operation(
                            "getMediaContent",
                            "GET",
                            "/media/{id}/content",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "binary_response"))),
            Map.entry(
                    "getMobileActivity",
                    new Operation(
                            "getMobileActivity",
                            "GET",
                            "/mobile/activity",
                            true,
                            List.of("analytics:read", "tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getMobileThread",
                    new Operation(
                            "getMobileThread",
                            "GET",
                            "/mobile/comments/{id}",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getNetwork",
                    new Operation(
                            "getNetwork",
                            "GET",
                            "/networks/{key}",
                            true,
                            List.of("networks:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getOpenApi",
                    new Operation(
                            "getOpenApi",
                            "GET",
                            "/openapi.json",
                            false,
                            List.of(),
                            List.of(),
                            List.of("200", "500"),
                            List.of())),
            Map.entry(
                    "getPersonalToken",
                    new Operation(
                            "getPersonalToken",
                            "GET",
                            "/personal-tokens/{id}",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getPost",
                    new Operation(
                            "getPost",
                            "GET",
                            "/posts/{id}",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "getProject",
                    new Operation(
                            "getProject",
                            "GET",
                            "/projects/{project_id}",
                            true,
                            List.of("projects:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "getPublicationJob",
                    new Operation(
                            "getPublicationJob",
                            "GET",
                            "/jobs/{job_id}",
                            true,
                            List.of("jobs:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getSession",
                    new Operation(
                            "getSession",
                            "GET",
                            "/sessions/{id}",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getSignatures",
                    new Operation(
                            "getSignatures",
                            "GET",
                            "/me/signatures",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "getSignedMediaContent",
                    new Operation(
                            "getSignedMediaContent",
                            "GET",
                            "/media-content",
                            false,
                            List.of(),
                            List.of(),
                            List.of("200", "404", "422", "500"),
                            List.of("binary_response"))),
            Map.entry(
                    "getTrackingAnalyticsGeo",
                    new Operation(
                            "getTrackingAnalyticsGeo",
                            "GET",
                            "/tracking-analytics/geo",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getTrackingAnalyticsSummary",
                    new Operation(
                            "getTrackingAnalyticsSummary",
                            "GET",
                            "/tracking-analytics/summary",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getTrackingAnalyticsTimeseries",
                    new Operation(
                            "getTrackingAnalyticsTimeseries",
                            "GET",
                            "/tracking-analytics/timeseries",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getTrackingLink",
                    new Operation(
                            "getTrackingLink",
                            "GET",
                            "/tracking-links/{id}",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getWebhook",
                    new Operation(
                            "getWebhook",
                            "GET",
                            "/webhooks/{webhook_id}",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated", "etag_response"))),
            Map.entry(
                    "getWebhookDelivery",
                    new Operation(
                            "getWebhookDelivery",
                            "GET",
                            "/webhooks/{webhook_id}/deliveries/{delivery_id}",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "inviteAgencyClient",
                    new Operation(
                            "inviteAgencyClient",
                            "POST",
                            "/agency/clients",
                            true,
                            List.of("agency:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "409", "413", "415", "422", "429", "500"),
                            List.of("async_job", "authenticated"))),
            Map.entry(
                    "listAccounts",
                    new Operation(
                            "listAccounts",
                            "GET",
                            "/accounts",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listAgencyClients",
                    new Operation(
                            "listAgencyClients",
                            "GET",
                            "/agency/clients",
                            true,
                            List.of("agency:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "listAnalyticsPosts",
                    new Operation(
                            "listAnalyticsPosts",
                            "GET",
                            "/analytics/posts",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listAnalyticsVkPosts",
                    new Operation(
                            "listAnalyticsVkPosts",
                            "GET",
                            "/analytics/vk-posts",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listAuditEvents",
                    new Operation(
                            "listAuditEvents",
                            "GET",
                            "/audit-events",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listCalendarEvents",
                    new Operation(
                            "listCalendarEvents",
                            "GET",
                            "/calendar",
                            true,
                            List.of("calendar:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listContentTemplates",
                    new Operation(
                            "listContentTemplates",
                            "GET",
                            "/me/templates",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listGroups",
                    new Operation(
                            "listGroups",
                            "GET",
                            "/groups",
                            true,
                            List.of("groups:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listMedia",
                    new Operation(
                            "listMedia",
                            "GET",
                            "/media",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listMobileComments",
                    new Operation(
                            "listMobileComments",
                            "GET",
                            "/mobile/comments",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listNetworks",
                    new Operation(
                            "listNetworks",
                            "GET",
                            "/networks",
                            true,
                            List.of("networks:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "listPersonalTokens",
                    new Operation(
                            "listPersonalTokens",
                            "GET",
                            "/personal-tokens",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "listPosts",
                    new Operation(
                            "listPosts",
                            "GET",
                            "/posts",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listProjects",
                    new Operation(
                            "listProjects",
                            "GET",
                            "/projects",
                            true,
                            List.of("projects:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listPublicationJobs",
                    new Operation(
                            "listPublicationJobs",
                            "GET",
                            "/jobs",
                            true,
                            List.of("jobs:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listSessions",
                    new Operation(
                            "listSessions",
                            "GET",
                            "/sessions",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "listTrackingAnalyticsLinks",
                    new Operation(
                            "listTrackingAnalyticsLinks",
                            "GET",
                            "/tracking-analytics/links",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listTrackingAnalyticsPosts",
                    new Operation(
                            "listTrackingAnalyticsPosts",
                            "GET",
                            "/tracking-analytics/posts",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listTrackingAnalyticsSources",
                    new Operation(
                            "listTrackingAnalyticsSources",
                            "GET",
                            "/tracking-analytics/sources",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listTrackingLinks",
                    new Operation(
                            "listTrackingLinks",
                            "GET",
                            "/tracking-links",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listWebhookDeliveries",
                    new Operation(
                            "listWebhookDeliveries",
                            "GET",
                            "/webhooks/{webhook_id}/deliveries",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "404", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "listWebhooks",
                    new Operation(
                            "listWebhooks",
                            "GET",
                            "/webhooks",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "500"),
                            List.of("authenticated", "cursor_pagination"))),
            Map.entry(
                    "login",
                    new Operation(
                            "login",
                            "POST",
                            "/auth/login",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("200", "400", "401", "413", "415", "422", "429", "500", "503"),
                            List.of("service_unavailable"))),
            Map.entry(
                    "logout",
                    new Operation(
                            "logout",
                            "POST",
                            "/auth/logout",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("204", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "logoutAll",
                    new Operation(
                            "logoutAll",
                            "POST",
                            "/auth/logout-all",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("204", "401", "403", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "ping",
                    new Operation(
                            "ping", "GET", "/ping", false, List.of(), List.of(), List.of("200", "500"), List.of())),
            Map.entry(
                    "preflightPluginPublication",
                    new Operation(
                            "preflightPluginPublication",
                            "POST",
                            "/plugin-publications/{id}/preflight",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "previewCalendarImport",
                    new Operation(
                            "previewCalendarImport",
                            "POST",
                            "/calendar/import/preview",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "publishPluginPublication",
                    new Operation(
                            "publishPluginPublication",
                            "POST",
                            "/plugin-publications/{id}/publish",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "publishPost",
                    new Operation(
                            "publishPost",
                            "POST",
                            "/posts/{id}/publish",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "recoverPostTarget",
                    new Operation(
                            "recoverPostTarget",
                            "POST",
                            "/posts/{id}/recover",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "refresh",
                    new Operation(
                            "refresh",
                            "POST",
                            "/auth/refresh",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("200", "400", "401", "413", "415", "422", "429", "500", "503"),
                            List.of("service_unavailable"))),
            Map.entry(
                    "register",
                    new Operation(
                            "register",
                            "POST",
                            "/auth/register",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("202", "400", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "service_unavailable"))),
            Map.entry(
                    "replaceGroupAccounts",
                    new Operation(
                            "replaceGroupAccounts",
                            "PUT",
                            "/groups/{id}/accounts",
                            true,
                            List.of("groups:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "replaceSignatures",
                    new Operation(
                            "replaceSignatures",
                            "PUT",
                            "/me/signatures",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "resendVerification",
                    new Operation(
                            "resendVerification",
                            "POST",
                            "/auth/email/resend",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("202", "400", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "service_unavailable"))),
            Map.entry(
                    "resetPassword",
                    new Operation(
                            "resetPassword",
                            "POST",
                            "/auth/reset-password",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("204", "400", "413", "415", "422", "429", "500", "503"),
                            List.of("service_unavailable"))),
            Map.entry(
                    "respondMobileThread",
                    new Operation(
                            "respondMobileThread",
                            "POST",
                            "/mobile/comments/{id}",
                            true,
                            List.of("posts:publish", "posts:read"),
                            List.of("application/json"),
                            List.of("200", "202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "retryPostTargets",
                    new Operation(
                            "retryPostTargets",
                            "POST",
                            "/posts/{id}/retry",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "retryWebhookDelivery",
                    new Operation(
                            "retryWebhookDelivery",
                            "POST",
                            "/webhooks/{webhook_id}/deliveries/{delivery_id}/retry",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "revokeAgencyClient",
                    new Operation(
                            "revokeAgencyClient",
                            "DELETE",
                            "/agency/clients/{id}",
                            true,
                            List.of("agency:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "revokePersonalToken",
                    new Operation(
                            "revokePersonalToken",
                            "DELETE",
                            "/personal-tokens/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "revokeSession",
                    new Operation(
                            "revokeSession",
                            "DELETE",
                            "/sessions/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "rotatePersonalToken",
                    new Operation(
                            "rotatePersonalToken",
                            "POST",
                            "/personal-tokens/{id}/rotate",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("200", "401", "403", "404", "409", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "rotateWebhookSecret",
                    new Operation(
                            "rotateWebhookSecret",
                            "POST",
                            "/webhooks/{webhook_id}/rotate-secret",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response", "idempotency_key"))),
            Map.entry(
                    "schedulePluginPublication",
                    new Operation(
                            "schedulePluginPublication",
                            "POST",
                            "/plugin-publications/{id}/schedule",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "500"),
                            List.of("authenticated", "etag_response", "idempotency_key"))),
            Map.entry(
                    "schedulePost",
                    new Operation(
                            "schedulePost",
                            "POST",
                            "/posts/{id}/schedule",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "startAccountConnection",
                    new Operation(
                            "startAccountConnection",
                            "POST",
                            "/connection-sessions",
                            true,
                            List.of("accounts:write"),
                            List.of("application/json"),
                            List.of("200", "201", "400", "401", "403", "409", "413", "415", "422", "500", "502"),
                            List.of("authenticated", "idempotency_key"))),
            Map.entry(
                    "testWebhook",
                    new Operation(
                            "testWebhook",
                            "POST",
                            "/webhooks/{webhook_id}/test",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("async_job", "authenticated", "idempotency_key"))),
            Map.entry(
                    "unschedulePost",
                    new Operation(
                            "unschedulePost",
                            "POST",
                            "/posts/{id}/unschedule",
                            true,
                            List.of("posts:publish"),
                            List.of(),
                            List.of("200", "401", "403", "404", "409", "412", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "updateContentTemplate",
                    new Operation(
                            "updateContentTemplate",
                            "PATCH",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "updateGroup",
                    new Operation(
                            "updateGroup",
                            "PATCH",
                            "/groups/{id}",
                            true,
                            List.of("groups:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "updateMe",
                    new Operation(
                            "updateMe",
                            "PATCH",
                            "/me",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "updatePersonalToken",
                    new Operation(
                            "updatePersonalToken",
                            "PATCH",
                            "/personal-tokens/{id}",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "500"),
                            List.of("authenticated"))),
            Map.entry(
                    "updatePostDraft",
                    new Operation(
                            "updatePostDraft",
                            "PATCH",
                            "/posts/{id}",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "updateProject",
                    new Operation(
                            "updateProject",
                            "PATCH",
                            "/projects/{project_id}",
                            true,
                            List.of("projects:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "updateWebhook",
                    new Operation(
                            "updateWebhook",
                            "PATCH",
                            "/webhooks/{webhook_id}",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "500"),
                            List.of("authenticated", "etag_response", "optimistic_concurrency"))),
            Map.entry(
                    "uploadMedia",
                    new Operation(
                            "uploadMedia",
                            "POST",
                            "/media",
                            true,
                            List.of("media:write"),
                            List.of("multipart/form-data"),
                            List.of("201", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "multipart_upload", "service_unavailable"))),
            Map.entry(
                    "verifyAccount",
                    new Operation(
                            "verifyAccount",
                            "POST",
                            "/accounts/{id}/verify",
                            true,
                            List.of("accounts:write"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "500", "502"),
                            List.of("authenticated"))),
            Map.entry(
                    "verifyEmail",
                    new Operation(
                            "verifyEmail",
                            "POST",
                            "/auth/email/verify",
                            false,
                            List.of(),
                            List.of("application/json"),
                            List.of("204", "400", "413", "415", "422", "429", "500", "503"),
                            List.of("service_unavailable"))));

    private OperationCatalog() {}

    /** Returns the immutable canonical operation identifiers. */
    public static Set<String> operationIds() {
        return OPERATIONS.keySet();
    }

    /** Returns one canonical operation or throws for an unknown identifier. */
    public static Operation require(String operationId) {
        Operation operation = OPERATIONS.get(operationId);
        if (operation == null) {
            throw new IllegalArgumentException("Unknown VediSMM operation: " + operationId);
        }
        return operation;
    }
}
