package ru.vedismm.sdk;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Canonical immutable user-operation catalog for VediSMM API contract 1.20.0. */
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
                            List.of("204", "401", "403", "404", "409", "412", "428", "429", "500", "503"),
                            List.of("authenticated", "optimistic_concurrency", "service_unavailable"))),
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
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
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
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "cancelAccountConnection",
                    new Operation(
                            "cancelAccountConnection",
                            "DELETE",
                            "/connection-sessions/{id}",
                            true,
                            List.of("accounts:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "changePassword",
                    new Operation(
                            "changePassword",
                            "PUT",
                            "/me/password",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("204", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "checkCommentAttachmentCapabilities",
                    new Operation(
                            "checkCommentAttachmentCapabilities",
                            "POST",
                            "/accounts/{id}/comment-attachment-capabilities",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "checkPostConstraints",
                    new Operation(
                            "checkPostConstraints",
                            "POST",
                            "/posts/constraints",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "commitCalendarImport",
                    new Operation(
                            "commitCalendarImport",
                            "POST",
                            "/calendar/import/commit",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "confirmAccountConnection",
                    new Operation(
                            "confirmAccountConnection",
                            "POST",
                            "/connection-sessions/{id}/confirm",
                            true,
                            List.of("accounts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "createContentTemplate",
                    new Operation(
                            "createContentTemplate",
                            "POST",
                            "/me/templates",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "createGroup",
                    new Operation(
                            "createGroup",
                            "POST",
                            "/groups",
                            true,
                            List.of("groups:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "createPersonalToken",
                    new Operation(
                            "createPersonalToken",
                            "POST",
                            "/personal-tokens",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "createPluginPublicationDraft",
                    new Operation(
                            "createPluginPublicationDraft",
                            "POST",
                            "/plugin-publications/drafts",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "createPostDraft",
                    new Operation(
                            "createPostDraft",
                            "POST",
                            "/posts",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "createProject",
                    new Operation(
                            "createProject",
                            "POST",
                            "/projects",
                            true,
                            List.of("projects:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "createRssSource",
                    new Operation(
                            "createRssSource",
                            "POST",
                            "/rss/sources",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "createTrackingLink",
                    new Operation(
                            "createTrackingLink",
                            "POST",
                            "/tracking-links",
                            true,
                            List.of("tracking:write"),
                            List.of("application/json"),
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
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
                            List.of("201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "deleteContentTemplate",
                    new Operation(
                            "deleteContentTemplate",
                            "DELETE",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "412", "428", "429", "500", "503"),
                            List.of("authenticated", "optimistic_concurrency", "service_unavailable"))),
            Map.entry(
                    "deleteGroup",
                    new Operation(
                            "deleteGroup",
                            "DELETE",
                            "/groups/{id}",
                            true,
                            List.of("groups:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "412", "428", "429", "500", "503"),
                            List.of("authenticated", "optimistic_concurrency", "service_unavailable"))),
            Map.entry(
                    "deleteMe",
                    new Operation(
                            "deleteMe",
                            "DELETE",
                            "/me",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "deleteMedia",
                    new Operation(
                            "deleteMedia",
                            "DELETE",
                            "/media/{id}",
                            true,
                            List.of("media:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "deletePostDraft",
                    new Operation(
                            "deletePostDraft",
                            "DELETE",
                            "/posts/{id}",
                            true,
                            List.of("posts:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "412", "428", "429", "500", "503"),
                            List.of("authenticated", "optimistic_concurrency", "service_unavailable"))),
            Map.entry(
                    "deletePostEverywhere",
                    new Operation(
                            "deletePostEverywhere",
                            "POST",
                            "/posts/{id}/delete-everywhere",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "deleteRssSource",
                    new Operation(
                            "deleteRssSource",
                            "DELETE",
                            "/rss/sources/{id}",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "deleteWebhook",
                    new Operation(
                            "deleteWebhook",
                            "DELETE",
                            "/webhooks/{webhook_id}",
                            true,
                            List.of("webhooks:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "412", "428", "429", "500", "503"),
                            List.of("authenticated", "optimistic_concurrency", "service_unavailable"))),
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
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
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
                            List.of("200", "401", "403", "404", "409", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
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
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAccountConnection",
                    new Operation(
                            "getAccountConnection",
                            "GET",
                            "/connection-sessions/{id}",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAnalyticsAudience",
                    new Operation(
                            "getAnalyticsAudience",
                            "GET",
                            "/analytics/audience",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAnalyticsAudienceReport",
                    new Operation(
                            "getAnalyticsAudienceReport",
                            "GET",
                            "/analytics/audience-report",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAnalyticsNetworks",
                    new Operation(
                            "getAnalyticsNetworks",
                            "GET",
                            "/analytics/networks",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAnalyticsSummary",
                    new Operation(
                            "getAnalyticsSummary",
                            "GET",
                            "/analytics/summary",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getAnalyticsTimeseries",
                    new Operation(
                            "getAnalyticsTimeseries",
                            "GET",
                            "/analytics/timeseries",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getCalendarReadiness",
                    new Operation(
                            "getCalendarReadiness",
                            "GET",
                            "/calendar/readiness",
                            true,
                            List.of("calendar:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getContentTemplate",
                    new Operation(
                            "getContentTemplate",
                            "GET",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getGroup",
                    new Operation(
                            "getGroup",
                            "GET",
                            "/groups/{id}",
                            true,
                            List.of("groups:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getMe",
                    new Operation(
                            "getMe",
                            "GET",
                            "/me",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getMedia",
                    new Operation(
                            "getMedia",
                            "GET",
                            "/media/{id}",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getMediaContent",
                    new Operation(
                            "getMediaContent",
                            "GET",
                            "/media/{id}/content",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "binary_response", "service_unavailable"))),
            Map.entry(
                    "getMobileActivity",
                    new Operation(
                            "getMobileActivity",
                            "GET",
                            "/mobile/activity",
                            true,
                            List.of("analytics:read", "tracking:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getMobileAudience",
                    new Operation(
                            "getMobileAudience",
                            "GET",
                            "/mobile/audience",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getMobileThread",
                    new Operation(
                            "getMobileThread",
                            "GET",
                            "/mobile/comments/{id}",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getNetwork",
                    new Operation(
                            "getNetwork",
                            "GET",
                            "/networks/{key}",
                            true,
                            List.of("networks:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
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
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getPost",
                    new Operation(
                            "getPost",
                            "GET",
                            "/posts/{id}",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getProject",
                    new Operation(
                            "getProject",
                            "GET",
                            "/projects/{project_id}",
                            true,
                            List.of("projects:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getPublicationJob",
                    new Operation(
                            "getPublicationJob",
                            "GET",
                            "/jobs/{job_id}",
                            true,
                            List.of("jobs:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getRssSource",
                    new Operation(
                            "getRssSource",
                            "GET",
                            "/rss/sources/{id}",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getSession",
                    new Operation(
                            "getSession",
                            "GET",
                            "/sessions/{id}",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "getSignatures",
                    new Operation(
                            "getSignatures",
                            "GET",
                            "/me/signatures",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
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
                            List.of("200", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "401", "403", "404", "429", "500", "503"),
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
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "service_unavailable"))),
            Map.entry(
                    "getWebhookDelivery",
                    new Operation(
                            "getWebhookDelivery",
                            "GET",
                            "/webhooks/{webhook_id}/deliveries/{delivery_id}",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "inviteAgencyClient",
                    new Operation(
                            "inviteAgencyClient",
                            "POST",
                            "/agency/clients",
                            true,
                            List.of("agency:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "service_unavailable"))),
            Map.entry(
                    "listAccounts",
                    new Operation(
                            "listAccounts",
                            "GET",
                            "/accounts",
                            true,
                            List.of("accounts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listAgencyClients",
                    new Operation(
                            "listAgencyClients",
                            "GET",
                            "/agency/clients",
                            true,
                            List.of("agency:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "listAnalyticsPosts",
                    new Operation(
                            "listAnalyticsPosts",
                            "GET",
                            "/analytics/posts",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listAnalyticsVkPosts",
                    new Operation(
                            "listAnalyticsVkPosts",
                            "GET",
                            "/analytics/vk-posts",
                            true,
                            List.of("analytics:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listAuditEvents",
                    new Operation(
                            "listAuditEvents",
                            "GET",
                            "/audit-events",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listCalendarEvents",
                    new Operation(
                            "listCalendarEvents",
                            "GET",
                            "/calendar",
                            true,
                            List.of("calendar:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listContentTemplates",
                    new Operation(
                            "listContentTemplates",
                            "GET",
                            "/me/templates",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listGroups",
                    new Operation(
                            "listGroups",
                            "GET",
                            "/groups",
                            true,
                            List.of("groups:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listMedia",
                    new Operation(
                            "listMedia",
                            "GET",
                            "/media",
                            true,
                            List.of("media:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listMobileComments",
                    new Operation(
                            "listMobileComments",
                            "GET",
                            "/mobile/comments",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listNetworks",
                    new Operation(
                            "listNetworks",
                            "GET",
                            "/networks",
                            true,
                            List.of("networks:read"),
                            List.of(),
                            List.of("200", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "listPersonalTokens",
                    new Operation(
                            "listPersonalTokens",
                            "GET",
                            "/personal-tokens",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "listPosts",
                    new Operation(
                            "listPosts",
                            "GET",
                            "/posts",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listProjects",
                    new Operation(
                            "listProjects",
                            "GET",
                            "/projects",
                            true,
                            List.of("projects:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listPublicationJobs",
                    new Operation(
                            "listPublicationJobs",
                            "GET",
                            "/jobs",
                            true,
                            List.of("jobs:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listRssSources",
                    new Operation(
                            "listRssSources",
                            "GET",
                            "/rss/sources",
                            true,
                            List.of("posts:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "listSessions",
                    new Operation(
                            "listSessions",
                            "GET",
                            "/sessions",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("200", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "listTrackingAnalyticsLinks",
                    new Operation(
                            "listTrackingAnalyticsLinks",
                            "GET",
                            "/tracking-analytics/links",
                            true,
                            List.of("tracking:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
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
                            List.of("200", "400", "401", "403", "404", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
            Map.entry(
                    "listWebhooks",
                    new Operation(
                            "listWebhooks",
                            "GET",
                            "/webhooks",
                            true,
                            List.of("webhooks:read"),
                            List.of(),
                            List.of("200", "400", "401", "403", "422", "429", "500", "503"),
                            List.of("authenticated", "cursor_pagination", "service_unavailable"))),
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
                            List.of("204", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "logoutAll",
                    new Operation(
                            "logoutAll",
                            "POST",
                            "/auth/logout-all",
                            true,
                            List.of("profile:read"),
                            List.of(),
                            List.of("204", "401", "403", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "pauseRssSource",
                    new Operation(
                            "pauseRssSource",
                            "POST",
                            "/rss/sources/{id}/pause",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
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
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "previewCalendarImport",
                    new Operation(
                            "previewCalendarImport",
                            "POST",
                            "/calendar/import/preview",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "previewRssSource",
                    new Operation(
                            "previewRssSource",
                            "POST",
                            "/rss/preview",
                            true,
                            List.of("posts:read"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "publishPluginPublication",
                    new Operation(
                            "publishPluginPublication",
                            "POST",
                            "/plugin-publications/{id}/publish",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of(
                                    "202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "429", "500",
                                    "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "publishPost",
                    new Operation(
                            "publishPost",
                            "POST",
                            "/posts/{id}/publish",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of(
                                    "202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "429", "500",
                                    "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "recoverPostTarget",
                    new Operation(
                            "recoverPostTarget",
                            "POST",
                            "/posts/{id}/recover",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of(
                                    "202", "400", "401", "403", "404", "409", "412", "413", "415", "422", "429", "500",
                                    "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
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
                            List.of(
                                    "200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "429", "500",
                                    "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "replaceSignatures",
                    new Operation(
                            "replaceSignatures",
                            "PUT",
                            "/me/signatures",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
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
                            List.of(
                                    "200", "202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500",
                                    "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "retryPostTargets",
                    new Operation(
                            "retryPostTargets",
                            "POST",
                            "/posts/{id}/retry",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "retryWebhookDelivery",
                    new Operation(
                            "retryWebhookDelivery",
                            "POST",
                            "/webhooks/{webhook_id}/deliveries/{delivery_id}/retry",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "revokeAgencyClient",
                    new Operation(
                            "revokeAgencyClient",
                            "DELETE",
                            "/agency/clients/{id}",
                            true,
                            List.of("agency:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "409", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "revokePersonalToken",
                    new Operation(
                            "revokePersonalToken",
                            "DELETE",
                            "/personal-tokens/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "revokeSession",
                    new Operation(
                            "revokeSession",
                            "DELETE",
                            "/sessions/{id}",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("204", "401", "403", "404", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "rotatePersonalToken",
                    new Operation(
                            "rotatePersonalToken",
                            "POST",
                            "/personal-tokens/{id}/rotate",
                            true,
                            List.of("profile:write"),
                            List.of(),
                            List.of("200", "401", "403", "404", "409", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "rotateWebhookSecret",
                    new Operation(
                            "rotateWebhookSecret",
                            "POST",
                            "/webhooks/{webhook_id}/rotate-secret",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "schedulePluginPublication",
                    new Operation(
                            "schedulePluginPublication",
                            "POST",
                            "/plugin-publications/{id}/schedule",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "429", "500",
                                    "503"),
                            List.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "schedulePost",
                    new Operation(
                            "schedulePost",
                            "POST",
                            "/posts/{id}/schedule",
                            true,
                            List.of("posts:publish"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "startAccountConnection",
                    new Operation(
                            "startAccountConnection",
                            "POST",
                            "/connection-sessions",
                            true,
                            List.of("accounts:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "201", "400", "401", "403", "409", "413", "415", "422", "429", "500", "502",
                                    "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "testWebhook",
                    new Operation(
                            "testWebhook",
                            "POST",
                            "/webhooks/{webhook_id}/test",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of("202", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("async_job", "authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "unschedulePost",
                    new Operation(
                            "unschedulePost",
                            "POST",
                            "/posts/{id}/unschedule",
                            true,
                            List.of("posts:publish"),
                            List.of(),
                            List.of("200", "401", "403", "404", "409", "412", "428", "429", "500", "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "updateContentTemplate",
                    new Operation(
                            "updateContentTemplate",
                            "PATCH",
                            "/me/templates/{id}",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "429", "500",
                                    "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "updateGroup",
                    new Operation(
                            "updateGroup",
                            "PATCH",
                            "/groups/{id}",
                            true,
                            List.of("groups:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "412", "413", "415", "422", "428", "429", "500",
                                    "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "updateMe",
                    new Operation(
                            "updateMe",
                            "PATCH",
                            "/me",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "updatePersonalToken",
                    new Operation(
                            "updatePersonalToken",
                            "PATCH",
                            "/personal-tokens/{id}",
                            true,
                            List.of("profile:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "service_unavailable"))),
            Map.entry(
                    "updatePostDraft",
                    new Operation(
                            "updatePostDraft",
                            "PATCH",
                            "/posts/{id}",
                            true,
                            List.of("posts:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "updateProject",
                    new Operation(
                            "updateProject",
                            "PATCH",
                            "/projects/{project_id}",
                            true,
                            List.of("projects:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
            Map.entry(
                    "updateRssSource",
                    new Operation(
                            "updateRssSource",
                            "PUT",
                            "/rss/sources/{id}",
                            true,
                            List.of("posts:publish", "posts:write"),
                            List.of("application/json"),
                            List.of("200", "400", "401", "403", "404", "409", "413", "415", "422", "429", "500", "503"),
                            List.of("authenticated", "idempotency_key", "service_unavailable"))),
            Map.entry(
                    "updateWebhook",
                    new Operation(
                            "updateWebhook",
                            "PATCH",
                            "/webhooks/{webhook_id}",
                            true,
                            List.of("webhooks:write"),
                            List.of("application/json"),
                            List.of(
                                    "200", "400", "401", "403", "404", "409", "412", "413", "415", "422", "428", "429",
                                    "500", "503"),
                            List.of(
                                    "authenticated",
                                    "etag_response",
                                    "optimistic_concurrency",
                                    "service_unavailable"))),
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
                            List.of("200", "401", "403", "404", "422", "429", "500", "502", "503"),
                            List.of("authenticated", "service_unavailable"))),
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
