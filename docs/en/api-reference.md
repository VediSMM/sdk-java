# Java API reference

All 126 user operations are available synchronously and asynchronously. Tables show the synchronous method; the asynchronous variant adds `Async` and returns `CompletableFuture<ApiResponse>`.

## System

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.system().getOpenApi(CallOptions)` | `GET` | `/openapi.json` | — |
| `sdk.system().ping(CallOptions)` | `GET` | `/ping` | — |

## Authentication

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.auth().forgotPassword(CallOptions)` | `POST` | `/auth/forgot-password` | — |
| `sdk.auth().login(CallOptions)` | `POST` | `/auth/login` | — |
| `sdk.auth().logout(CallOptions)` | `POST` | `/auth/logout` | profile:read |
| `sdk.auth().logoutAll(CallOptions)` | `POST` | `/auth/logout-all` | profile:read |
| `sdk.auth().refresh(CallOptions)` | `POST` | `/auth/refresh` | — |
| `sdk.auth().register(CallOptions)` | `POST` | `/auth/register` | — |
| `sdk.auth().resendVerification(CallOptions)` | `POST` | `/auth/email/resend` | — |
| `sdk.auth().resetPassword(CallOptions)` | `POST` | `/auth/reset-password` | — |
| `sdk.auth().verifyEmail(CallOptions)` | `POST` | `/auth/email/verify` | — |

## Profile

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.profile().changePassword(CallOptions)` | `PUT` | `/me/password` | profile:write |
| `sdk.profile().deleteMe(CallOptions)` | `DELETE` | `/me` | profile:write |
| `sdk.profile().getMe(CallOptions)` | `GET` | `/me` | profile:read |
| `sdk.profile().updateMe(CallOptions)` | `PATCH` | `/me` | profile:write |

## Sessions

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.sessions().getSession(CallOptions)` | `GET` | `/sessions/{id}` | profile:read |
| `sdk.sessions().listSessions(CallOptions)` | `GET` | `/sessions` | profile:read |
| `sdk.sessions().revokeSession(CallOptions)` | `DELETE` | `/sessions/{id}` | profile:write |

## Agency

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.agency().inviteAgencyClient(CallOptions)` | `POST` | `/agency/clients` | agency:write |
| `sdk.agency().listAgencyClients(CallOptions)` | `GET` | `/agency/clients` | agency:read |
| `sdk.agency().revokeAgencyClient(CallOptions)` | `DELETE` | `/agency/clients/{id}` | agency:write |

## Audit

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.audit().listAuditEvents(CallOptions)` | `GET` | `/audit-events` | profile:read |

## Personal tokens

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.personalTokens().createPersonalToken(CallOptions)` | `POST` | `/personal-tokens` | profile:write |
| `sdk.personalTokens().getPersonalToken(CallOptions)` | `GET` | `/personal-tokens/{id}` | profile:read |
| `sdk.personalTokens().listPersonalTokens(CallOptions)` | `GET` | `/personal-tokens` | profile:read |
| `sdk.personalTokens().revokePersonalToken(CallOptions)` | `DELETE` | `/personal-tokens/{id}` | profile:write |
| `sdk.personalTokens().rotatePersonalToken(CallOptions)` | `POST` | `/personal-tokens/{id}/rotate` | profile:write |
| `sdk.personalTokens().updatePersonalToken(CallOptions)` | `PATCH` | `/personal-tokens/{id}` | profile:write |

## Preferences

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.preferences().createContentTemplate(CallOptions)` | `POST` | `/me/templates` | profile:write |
| `sdk.preferences().deleteContentTemplate(CallOptions)` | `DELETE` | `/me/templates/{id}` | profile:write |
| `sdk.preferences().getContentTemplate(CallOptions)` | `GET` | `/me/templates/{id}` | profile:read |
| `sdk.preferences().getSignatures(CallOptions)` | `GET` | `/me/signatures` | profile:read |
| `sdk.preferences().listContentTemplates(CallOptions)` | `GET` | `/me/templates` | profile:read |
| `sdk.preferences().replaceSignatures(CallOptions)` | `PUT` | `/me/signatures` | profile:write |
| `sdk.preferences().updateContentTemplate(CallOptions)` | `PATCH` | `/me/templates/{id}` | profile:write |

## Networks

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.networks().getNetwork(CallOptions)` | `GET` | `/networks/{key}` | networks:read |
| `sdk.networks().listNetworks(CallOptions)` | `GET` | `/networks` | networks:read |

## Connections

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.connections().cancelAccountConnection(CallOptions)` | `DELETE` | `/connection-sessions/{id}` | accounts:write |
| `sdk.connections().confirmAccountConnection(CallOptions)` | `POST` | `/connection-sessions/{id}/confirm` | accounts:write |
| `sdk.connections().getAccountConnection(CallOptions)` | `GET` | `/connection-sessions/{id}` | accounts:read |
| `sdk.connections().startAccountConnection(CallOptions)` | `POST` | `/connection-sessions` | accounts:write |

## Accounts

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.accounts().checkCommentAttachmentCapabilities(CallOptions)` | `POST` | `/accounts/{id}/comment-attachment-capabilities` | accounts:read |
| `sdk.accounts().disconnectAccount(CallOptions)` | `DELETE` | `/accounts/{id}` | accounts:write |
| `sdk.accounts().getAccount(CallOptions)` | `GET` | `/accounts/{id}` | accounts:read |
| `sdk.accounts().listAccounts(CallOptions)` | `GET` | `/accounts` | accounts:read |
| `sdk.accounts().verifyAccount(CallOptions)` | `POST` | `/accounts/{id}/verify` | accounts:write |

## Groups

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.groups().createGroup(CallOptions)` | `POST` | `/groups` | groups:write |
| `sdk.groups().deleteGroup(CallOptions)` | `DELETE` | `/groups/{id}` | groups:write |
| `sdk.groups().getGroup(CallOptions)` | `GET` | `/groups/{id}` | groups:read |
| `sdk.groups().listGroups(CallOptions)` | `GET` | `/groups` | groups:read |
| `sdk.groups().replaceGroupAccounts(CallOptions)` | `PUT` | `/groups/{id}/accounts` | groups:write |
| `sdk.groups().updateGroup(CallOptions)` | `PATCH` | `/groups/{id}` | groups:write |

## Media

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.media().deleteMedia(CallOptions)` | `DELETE` | `/media/{id}` | media:write |
| `sdk.media().getMedia(CallOptions)` | `GET` | `/media/{id}` | media:read |
| `sdk.media().getMediaContent(CallOptions)` | `GET` | `/media/{id}/content` | media:read |
| `sdk.media().getSignedMediaContent(CallOptions)` | `GET` | `/media-content` | — |
| `sdk.media().listMedia(CallOptions)` | `GET` | `/media` | media:read |
| `sdk.media().uploadMedia(CallOptions)` | `POST` | `/media` | media:write |

## Posts

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.posts().checkPostConstraints(CallOptions)` | `POST` | `/posts/constraints` | posts:read |
| `sdk.posts().createPostDraft(CallOptions)` | `POST` | `/posts` | posts:write |
| `sdk.posts().deletePostDraft(CallOptions)` | `DELETE` | `/posts/{id}` | posts:write |
| `sdk.posts().getPost(CallOptions)` | `GET` | `/posts/{id}` | posts:read |
| `sdk.posts().listPosts(CallOptions)` | `GET` | `/posts` | posts:read |
| `sdk.posts().schedulePost(CallOptions)` | `POST` | `/posts/{id}/schedule` | posts:publish |
| `sdk.posts().unschedulePost(CallOptions)` | `POST` | `/posts/{id}/unschedule` | posts:publish |
| `sdk.posts().updatePostDraft(CallOptions)` | `PATCH` | `/posts/{id}` | posts:write |

## Publication jobs

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.jobs().deletePostEverywhere(CallOptions)` | `POST` | `/posts/{id}/delete-everywhere` | posts:publish |
| `sdk.jobs().getPublicationJob(CallOptions)` | `GET` | `/jobs/{job_id}` | jobs:read |
| `sdk.jobs().listPublicationJobs(CallOptions)` | `GET` | `/jobs` | jobs:read |
| `sdk.jobs().publishPost(CallOptions)` | `POST` | `/posts/{id}/publish` | posts:publish |
| `sdk.jobs().recoverPostTarget(CallOptions)` | `POST` | `/posts/{id}/recover` | posts:publish |
| `sdk.jobs().retryPostTargets(CallOptions)` | `POST` | `/posts/{id}/retry` | posts:publish |

## Calendar

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.calendar().commitCalendarImport(CallOptions)` | `POST` | `/calendar/import/commit` | posts:publish, posts:write |
| `sdk.calendar().createRssSource(CallOptions)` | `POST` | `/rss/sources` | posts:publish, posts:write |
| `sdk.calendar().deleteRssSource(CallOptions)` | `DELETE` | `/rss/sources/{id}` | posts:publish, posts:write |
| `sdk.calendar().getCalendarReadiness(CallOptions)` | `GET` | `/calendar/readiness` | calendar:read |
| `sdk.calendar().getRssSource(CallOptions)` | `GET` | `/rss/sources/{id}` | posts:read |
| `sdk.calendar().listCalendarEvents(CallOptions)` | `GET` | `/calendar` | calendar:read |
| `sdk.calendar().listRssSources(CallOptions)` | `GET` | `/rss/sources` | posts:read |
| `sdk.calendar().pauseRssSource(CallOptions)` | `POST` | `/rss/sources/{id}/pause` | posts:publish, posts:write |
| `sdk.calendar().previewCalendarImport(CallOptions)` | `POST` | `/calendar/import/preview` | posts:read |
| `sdk.calendar().previewRssSource(CallOptions)` | `POST` | `/rss/preview` | posts:read |
| `sdk.calendar().updateRssSource(CallOptions)` | `PUT` | `/rss/sources/{id}` | posts:publish, posts:write |

## Projects

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.projects().archiveProject(CallOptions)` | `DELETE` | `/projects/{project_id}` | projects:write |
| `sdk.projects().attachProjectAsset(CallOptions)` | `POST` | `/projects/{project_id}/assets` | media:write, projects:write |
| `sdk.projects().createProject(CallOptions)` | `POST` | `/projects` | projects:write |
| `sdk.projects().getProject(CallOptions)` | `GET` | `/projects/{project_id}` | projects:read |
| `sdk.projects().listProjects(CallOptions)` | `GET` | `/projects` | projects:read |
| `sdk.projects().updateProject(CallOptions)` | `PATCH` | `/projects/{project_id}` | projects:write |

## Plugin publications

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.pluginPublications().createPluginPublicationDraft(CallOptions)` | `POST` | `/plugin-publications/drafts` | posts:write |
| `sdk.pluginPublications().preflightPluginPublication(CallOptions)` | `POST` | `/plugin-publications/{id}/preflight` | posts:read |
| `sdk.pluginPublications().publishPluginPublication(CallOptions)` | `POST` | `/plugin-publications/{id}/publish` | posts:publish |
| `sdk.pluginPublications().schedulePluginPublication(CallOptions)` | `POST` | `/plugin-publications/{id}/schedule` | posts:publish |

## Analytics

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.analytics().getAnalyticsAudience(CallOptions)` | `GET` | `/analytics/audience` | analytics:read |
| `sdk.analytics().getAnalyticsAudienceReport(CallOptions)` | `GET` | `/analytics/audience-report` | analytics:read |
| `sdk.analytics().getAnalyticsNetworks(CallOptions)` | `GET` | `/analytics/networks` | analytics:read |
| `sdk.analytics().getAnalyticsSummary(CallOptions)` | `GET` | `/analytics/summary` | analytics:read |
| `sdk.analytics().getAnalyticsTimeseries(CallOptions)` | `GET` | `/analytics/timeseries` | analytics:read |
| `sdk.analytics().listAnalyticsPosts(CallOptions)` | `GET` | `/analytics/posts` | analytics:read |
| `sdk.analytics().listAnalyticsVkPosts(CallOptions)` | `GET` | `/analytics/vk-posts` | analytics:read |

## Mobile

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.mobile().getMobileActivity(CallOptions)` | `GET` | `/mobile/activity` | analytics:read, tracking:read |
| `sdk.mobile().getMobileAudience(CallOptions)` | `GET` | `/mobile/audience` | analytics:read |
| `sdk.mobile().getMobileThread(CallOptions)` | `GET` | `/mobile/comments/{id}` | posts:read |
| `sdk.mobile().listMobileComments(CallOptions)` | `GET` | `/mobile/comments` | posts:read |
| `sdk.mobile().respondMobileThread(CallOptions)` | `POST` | `/mobile/comments/{id}` | posts:publish, posts:read |

## Tracking links

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.trackingLinks().archive(long, CallOptions)` | `POST` | `/tracking-links/{id}/archive` | tracking:write |
| `sdk.trackingLinks().create(Map<String, ?>, CallOptions)` | `POST` | `/tracking-links` | tracking:write |
| `sdk.trackingLinks().disable(long, CallOptions)` | `POST` | `/tracking-links/{id}/disable` | tracking:write |
| `sdk.trackingLinks().get(long, CallOptions)` | `GET` | `/tracking-links/{id}` | tracking:read |
| `sdk.trackingLinks().list(Map<String, ?>, CallOptions)` | `GET` | `/tracking-links` | tracking:read |

## Tracking analytics

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.trackingAnalytics().geo(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/geo` | tracking:read |
| `sdk.trackingAnalytics().summary(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/summary` | tracking:read |
| `sdk.trackingAnalytics().timeseries(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/timeseries` | tracking:read |
| `sdk.trackingAnalytics().links(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/links` | tracking:read |
| `sdk.trackingAnalytics().posts(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/posts` | tracking:read |
| `sdk.trackingAnalytics().sources(Map<String, ?>, CallOptions)` | `GET` | `/tracking-analytics/sources` | tracking:read |

## Webhooks

| SDK method | HTTP | Path | Scopes |
| --- | --- | --- | --- |
| `sdk.webhooks().createWebhook(CallOptions)` | `POST` | `/webhooks` | webhooks:write |
| `sdk.webhooks().deleteWebhook(CallOptions)` | `DELETE` | `/webhooks/{webhook_id}` | webhooks:write |
| `sdk.webhooks().getWebhook(CallOptions)` | `GET` | `/webhooks/{webhook_id}` | webhooks:read |
| `sdk.webhooks().getWebhookDelivery(CallOptions)` | `GET` | `/webhooks/{webhook_id}/deliveries/{delivery_id}` | webhooks:read |
| `sdk.webhooks().listWebhookDeliveries(CallOptions)` | `GET` | `/webhooks/{webhook_id}/deliveries` | webhooks:read |
| `sdk.webhooks().listWebhooks(CallOptions)` | `GET` | `/webhooks` | webhooks:read |
| `sdk.webhooks().retryWebhookDelivery(CallOptions)` | `POST` | `/webhooks/{webhook_id}/deliveries/{delivery_id}/retry` | webhooks:write |
| `sdk.webhooks().rotateWebhookSecret(CallOptions)` | `POST` | `/webhooks/{webhook_id}/rotate-secret` | webhooks:write |
| `sdk.webhooks().testWebhook(CallOptions)` | `POST` | `/webhooks/{webhook_id}/test` | webhooks:write |
| `sdk.webhooks().updateWebhook(CallOptions)` | `PATCH` | `/webhooks/{webhook_id}` | webhooks:write |
