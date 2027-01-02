# VediSMM Java SDK guide

## Client lifetime and authentication

Create one `VediSMM` facade per application lifetime and close it during application shutdown. The default configuration creates one reusable redirect-denying JDK `HttpClient` and a bounded daemon executor used by `CompletableFuture` calls. An injected `HttpClient` must use `HttpClient.Redirect.NEVER`; injected clients and executors remain caller-owned.

Use `accessToken(...)` for a fixed in-memory token or `tokenProvider(...)` to resolve a rotated token immediately before an authenticated request. The SDK never writes credentials to disk or includes them in `toString()`.

Authenticated calls send the same in-memory credential through both
`Authorization: Bearer` and VediSMM's `X-API-Token` proxy fallback. The API
gives `Authorization` priority. Both headers are SDK-managed and must never be
logged.

## Calls and async cancellation

Each domain service has one synchronous method and one `Async` variant for every operation:

```java
ApiResponse page = sdk.accounts().listAccounts(CallOptions.empty());

CompletableFuture<ApiResponse> pending = sdk.analytics().getAnalyticsSummaryAsync(
        CallOptions.builder().query("from", "2026-07-01").query("to", "2026-07-19").build());
pending.cancel(true); // interrupts the underlying SDK task and HTTP exchange
```

Path and query values are percent-encoded by the SDK. Do not pre-encode them.

## Errors

Unsuccessful responses never masquerade as normal results:

- `ApiException` preserves status, stable code, detail, validation errors, request ID, and `Retry-After`;
- `RateLimitException` identifies HTTP 429;
- `PreconditionFailedException` identifies HTTP 412;
- `RedirectException`, `TimeoutException`, `CancelledException`, `TransportException`, and `DecodeException` stay distinct.

Error bodies and previews are bounded and redacted.

## Idempotency and optimistic concurrency

```java
CallOptions command = CallOptions.builder()
        .path("id", 42)
        .idempotencyKey(Idempotency.newKey())
        .ifMatch("\"post-v7\"")
        .jsonBody(Map.of("version", 7))
        .build();
ApiResponse job = sdk.jobs().publishPost(command);
```

The same idempotency key and replayable body are retained across safe retries. Mutating calls without an idempotency guarantee are not retried.

## Cursor pagination

`Pager<T>` follows only the opaque `next_cursor` received from the API, loads pages lazily, detects cursor loops, and supports a cooperative `CancellationToken`. The page-fetching callback remains explicit so applications choose their response model.

`trackingLinks().iterate(...)` and the three `trackingAnalytics().iterate*` methods use this same pager with `JsonNode` rows. They preserve the initial filter and call metadata while replacing only the opaque cursor returned by the server.

## Tracking links and analytics

`trackingLinks()` exposes `create`, `list`, `iterate`, `get`, `disable`, and `archive`. Creation requires `CallOptions.idempotencyKey(...)`; disable and archive require `CallOptions.ifMatch(...)`. Missing or malformed required values fail before HTTP I/O. The focused methods preserve unrelated immutable `CallOptions` fields while adding their body, query, or path values.

```java
ApiResponse created = sdk.trackingLinks().create(
        new TrackingLinkCreateRequest("https://example.com/article?a=1#part"),
        CallOptions.idempotencyKey("create-link-1"));
String etag = created.etag();
if (etag != null) {
    sdk.trackingLinks().disable(created.data().path("data").path("id").asLong(), CallOptions.ifMatch(etag));
}
```

Destination strings are serialized unchanged. The SDK performs no URL rewriting, shortening, attribution, or destination validation. Links are immutable and no update method exists.

`trackingAnalytics()` exposes `summary`, `timeseries`, `links`, `posts`, `sources`, and `geo`. Filters are canonical query maps containing required `from`/`to` UTC dates and optional `link_id`, `post_id`, `network`, `limit`, and `cursor` fields. Responses remain `ApiResponse` values with bounded Jackson JSON; GeoJSON coordinates and nullable aggregates are therefore represented exactly as server JSON.

For post create/update bodies, use `new PostTrackingRequestOptions(new TrackingSettings(shortenLinks, addSource)).toMap()` as the `options` value. Both booleans are explicit; `TrackingSettings.disabled()` returns `false`/`false`. The SDK never injects tracking options into a post request.

## Streaming media

Use `bodySupplier(...)` to open one fresh upload stream for each eligible retry. Use `sink(...)` to stream a response into a caller-owned `OutputStream`; the SDK writes but does not close that sink. Successful JSON bodies are otherwise bounded and parsed into Jackson `JsonNode`.

## Publication jobs

`JobWaiter` uses a finite timeout and polling interval. It supports cancellation, returns the final succeeded representation, and throws `JobFailedException` for failed/cancelled jobs. It creates no background poller.

## Webhooks

Pass the exact raw request bytes, timestamp header, and `v1=` signature to `WebhookVerifier`. Verification applies timestamp tolerance, HMAC-SHA256, constant-time comparison, and optional atomic replay claiming through `ReplayStore`. `MemoryReplayStore` is concurrency-safe for a single process; distributed applications should provide a shared atomic store.

## Complete API

See the [API reference](api-reference.md) for all 126 user operations and required scopes.


## Calendar readiness, CSV import, and publishing recovery

| Operation | SDK |
| --- | --- |
| Readiness | `sdk.calendar().getCalendarReadiness` |
| Preview import | `sdk.calendar().previewCalendarImport` |
| Commit import | `sdk.calendar().commitCalendarImport` |
| Recover copy | `sdk.jobs().recoverPostTarget` |

Fetch calendar readiness for the next seven days to see affected posts and the recommended reconnect action for each account. Look at the per-target status and recovery information when a post has multiple destinations. Successful and uncertain targets are excluded from the recovery workflow.

For CSV import, upload image files to private media first and supply a filename-to-media-ID map together with the CSV text. Inspect the preview rows and resolve blocking errors. To schedule the reviewed batch, submit the same input plus `preview_hash` and a fresh `Idempotency-Key`. A changed preview must be reviewed again. Save the key to replay the same submission after a network interruption.

Use the account connection workflow for authorized reconnection. Once repaired, submit the exact skipped `target_id` to the recovery operation. Include the optional post `version` to detect a stale selection. To recover at a later time, provide a future RFC 3339 `scheduled_at`. Check the returned publication job before treating delivery as complete. See the [REST documentation](https://vedismm.ru/docs/api).

## VK photo layout

The optional string `vk_photo_layout` applies only to regular VK community posts containing 2–10 photos and no other media. Personal profiles, stories and other networks keep their own display rules. New posts default to `carousel`. Use `grid` for a grid.

Send the field alongside `media_ids` in the JSON body for `POST /posts`, `PATCH /posts/{id}`, `POST /posts/constraints` or `POST /plugin-publications/drafts`. Omit it on PATCH to keep the previous choice. To switch back explicitly, use `VkPhotoLayout.CAROUSEL`.

Replace the sample account and photo IDs with your own to check constraints without creating a post.

```java
import java.util.List;
import java.util.Map;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.model.VkPhotoLayout;

// Inside a method with an initialized SDK
var body = Map.of(
        "account_ids", List.of(42),
        "media_ids", List.of(101, 102),
        "vk_photo_layout", VkPhotoLayout.GRID);
var result = sdk.posts().checkPostConstraints(CallOptions.empty().withJsonBody(body));
```

In the API response, read `data.options.vk_photo_layout` for a post and `data.vk_photo_layout` for a plugin preflight. The preflight request uses the saved layout.

## Share a VK community post to stories

Send `{"account_ids":[42],"content":"News","vk_story":true}` to `POST /posts/constraints` before creating a draft. Replace 42 with a connected VK community account ID. The same optional top-level boolean works for creating or updating a post and for plugin drafts. It defaults to false. On PATCH, omit it to preserve the choice or send false to clear it. Review `options.vk_story` on a post and `vk_story` in preflight before confirming.

After each successful community wall post, a separate story links to that post. It uses the first photo or MP4 attachment, or a text card if there is no media. This includes scheduled posts. Check the story separately if it fails. Do not republish the wall post. Personal pages and standalone stories are excluded.

Use `comments_disabled_for` with `["vk","ok"]` to close comments on selected networks. Omit the first comment there. For a VK carousel, `vk_photo_crops` takes one rectangle per selected photo, for example `[{"media_id":31,"x":0,"y":0,"width":10000,"height":8000}]`. Coordinates start at the top left, in ten-thousandths of each original dimension. Send [] on PATCH to reset either list.

[All 126 operations, parameters, permissions and responses](https://vedismm.ru/docs/api) include VK post analytics and mobile activity, comments, thread details and replies.

## VK community message button

Send `"vk_message_button": true` at the top level of a constraint check or draft request. Connect a community via VK ID, enable its messages and attach 1–10 photos without video. The button opens the chat of the publishing community. Check `options.vk_message_button` in the post response and `vk_message_button` at preflight. Omit the field on PATCH to keep the choice or send `false` to disable it. Obtain fresh approval after changes.

## Audience report

Use `getAnalyticsAudienceReport` under analytics with `analytics:read`. Example request `GET /api/v1/analytics/audience-report?days=30&limit=20&page=1`. Optionally filter by `network` and `account_id`. Read today's UTC totals from `data.overview` and `groups`, latest account readings from `rows` and 7, 30 or 90 days of history including both boundaries from `series`. While `has_more` is true, increment `page` for more accounts. Never sum page summaries. `null` means unavailable. Changes over 1, 7 and 30 days compare objects measured on both dates.

Use `/analytics/audience-report` for integrations. The `/mobile/audience` endpoint requires a mobile app session.

<!-- vedismm:begin -->
## Read-only analytics for one VK community

Use an owner session with `createPersonalToken`. Pass `vk_account_id` from `listAccounts` and only `analytics:read` in `scopes`. The token permits `getAnalyticsAudienceReport` and `listAnalyticsVkPosts` for that connection only. Omit `account_id` and `group_id`. Use a separate publishing token. [REST examples](https://vedismm.ru/docs/api#vk-analytics-token)

## Agency client sites

Ask the owner to enable ChatGPT and API under agency access. In the agency client list choose Site token. Use it as the server-side Bearer token for this site only. Isolate configuration per client. Check destinations and start with a draft. Reset stored destination, project and post IDs when switching clients. Stop queued retries after revocation and obtain a new token after renewed consent. Never send credentials to chat or browser code.

## Connecting VK and limiting access to one community

For `startAccountConnection` use `accounts:write`, a new `Idempotency-Key` and `{"network":"vk","mode":"manual","credentials":{"access_token":"<community key>","community":"club123"}}`. VediSMM verifies ownership and wall permission. Omit `community` to infer the owner from the key. Use VK ID for video.

To restrict an integration, pass the VediSMM connection ID from `listAccounts` as `vk_account_id` in `createPersonalToken`. With this token send `{"account_ids":[42],"content":"Draft"}` to `createPostDraft`. Replace 42 with your connection ID. For HTTP 403 `community_token_restricted`, check the destination and use only files uploaded with this token. [Verify without publishing](https://vedismm.ru/docs/api#vk-community-token)

All integrations in a workspace share 120 requests per minute and 3000 per hour. On HTTP 429, wait for `Retry-After`.

## Threads

When Threads is available, use OAuth. Read `token_expires_at` and `recommended_action` from `listAccounts`. For `reconnect`, ask the owner to sign in again. Check the job and the individual target for publication confirmation. A container ID alone cannot confirm success. If the outcome is unknown, check the profile before retrying.

## RSS and Atom

Use an owner token with `posts:read` to call `POST /api/v1/rss/preview`. Include the source ID and current version for edits. Show examples, mode, schedule and targets. After approval send the same settings and single-use `preview_token` within 15 minutes to `POST /api/v1/rss/sources` or `PUT /api/v1/rss/sources/{id}`. Existing entries are skipped. Writes require `posts:write`, `posts:publish` and a fresh Idempotency-Key per action. Reuse the key only to retry the same request after transport failure. To pause, send JSON containing `version` to `POST /api/v1/rss/sources/{id}/pause`. On conflict read the source again and confirm changes.
<!-- vedismm:end -->
