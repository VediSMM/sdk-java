# VediSMM Java SDK

Native Java 17+ client for all 119 operations of the VediSMM public user API v1. The SDK provides reusable secure HTTP transport, synchronous and `CompletableFuture` calls, typed exceptions, lazy cursor pagination, finite job polling, streaming, idempotency helpers, and raw-byte webhook verification. Administrative endpoints are intentionally absent.

[Русская документация](README.ru.md) · [English guide](docs/en/guide.md) · [API reference](docs/en/api-reference.md) · [VediSMM API docs](https://vedismm.ru/docs/api)

## Requirements

- Java 17, 21, or 25 LTS
- Maven 3.9+ (the checked-in wrapper uses Maven 3.9.16)

## Install from the immutable GitHub tag

Until Maven Central trusted publishing is configured, build the exact immutable source tag into your local Maven repository:

```bash
git clone --branch v0.10.0 --depth 1 https://github.com/VediSMM/sdk-java.git
cd sdk-java
./mvnw -q -DskipTests install
```

Then add the native package:

```xml
<dependency>
  <groupId>ru.vedismm</groupId>
  <artifactId>vedismm-sdk</artifactId>
  <version>0.10.0</version>
</dependency>
```

## Quick start

```java
import ru.vedismm.sdk.ClientConfig;
import ru.vedismm.sdk.VediSMM;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;
import java.util.Map;

try (VediSMM sdk = new VediSMM(ClientConfig.builder()
        .accessToken(System.getenv("VEDISMM_ACCESS_TOKEN"))
        .build())) {
    ApiResponse response = sdk.accounts().listAccounts(CallOptions.empty());
    System.out.println(response.data());
}
```

One `VediSMM` instance should be reused. It owns one safe `HttpClient` and, by default, one bounded async executor. Closing the facade releases only SDK-owned resources. Caller-injected clients and executors are never disposed by the SDK.

The facade includes focused `trackingLinks()` and `trackingAnalytics()` services:

```java
ApiResponse created = sdk.trackingLinks().create(
        Map.of("destination_url", "https://example.com/article?a=1#part"),
        CallOptions.idempotencyKey("create-link-1"));
ApiResponse summary = sdk.trackingAnalytics().summary(
        Map.of("from", "2026-08-01", "to", "2026-08-13"));
```

Destinations stay strings and are sent unchanged. Validation, shortening, attribution, and redirects remain server-owned. There is intentionally no destination-update method; create a new tracking link for a different destination.

## Safety defaults

- production URL is `https://vedismm.ru/api/v1`;
- redirects are rejected and Bearer credentials never cross origins;
- tokens remain memory-only and are redacted from diagnostic text;
- deadlines and response limits are finite;
- retries are bounded and limited to idempotent/replayable calls;
- `Retry-After`, `Idempotency-Key`, `If-Match`, request IDs, and ETags are preserved;
- downloads and supplied request bodies can stream;
- webhook signatures are checked over exact raw bytes with constant-time comparison and optional atomic replay protection.

See the [guide](docs/en/guide.md) for tracking settings, analytics, errors, async cancellation, pagination, media, jobs, and webhook examples.

## Contract

- API contract: `1.19.0`
- Contract SHA-256: `98c34d9eb8cb976622174f35b2f71ce43f891ccc4463d8a86d3676e234847db9`
- User operations: `119/119`
- License: MIT

## VK photo layout

For a regular VK community post with 2–10 photos and no other media, set the top-level `vk_photo_layout` field to `VkPhotoLayout.GRID` for a grid or `VkPhotoLayout.CAROUSEL` for a carousel. New posts default to `carousel`. Omit the field on PATCH to preserve the saved layout. [Check a draft without publishing](docs/en/guide.md#vk-photo-layout).

## Photos in a VK first comment

Upload JPEG or PNG images with the media upload operation. Pass up to ten media IDs in `first_comment_media_ids` in the JSON body for creating or updating a draft. Use `media_ids` for the post body. Select at least one VK wall destination with native photo upload available and optionally set `first_comment`. VK may process photos during upload. Other eligible destinations receive the text comment. For an update, an empty list clears the images and omission preserves them.

To retain original bytes and metadata in VediSMM storage, set the text multipart field `preserve_original` to `true`.

Include a text part named `preserve_original` when building the body for `CallOptions.bodySupplier`.

## Agency clients

The agency service exposes `listAgencyClients`, `inviteAgencyClient` and `revokeAgencyClient` using `agency:read` / `agency:write`. Clients confirm invitations in the web dashboard.

## Share a VK community post to stories

Send `{"account_ids":[42],"content":"News","vk_story":true}` to `POST /posts/constraints` before creating a draft. Replace 42 with a connected VK community account ID. The same optional top-level boolean works for creating or updating a post and for plugin drafts. It defaults to false. On PATCH, omit it to preserve the choice or send false to clear it. Review `options.vk_story` on a post and `vk_story` in preflight before confirming.

After each successful community wall post, a separate story links to that post. It uses the first photo or MP4 attachment, or a text card if there is no media. This includes scheduled posts. Check the story separately if it fails. Do not republish the wall post. Personal pages and standalone stories are excluded.

Use `comments_disabled_for` with `["vk","ok"]` to close comments on selected networks. Omit the first comment there. For a VK carousel, `vk_photo_crops` takes one rectangle per selected photo, for example `[{"media_id":31,"x":0,"y":0,"width":10000,"height":8000}]`. Coordinates start at the top left, in ten-thousandths of each original dimension. Send [] on PATCH to reset either list.

[All 119 operations, parameters, permissions and responses](https://vedismm.ru/docs/api) include VK post analytics and mobile activity, comments, thread details and replies.

## VK community message button

Send `"vk_message_button": true` at the top level of a constraint check or draft request. Connect a community via VK ID, enable its messages and attach 1–10 photos without video. The button opens the chat of the publishing community. Check `options.vk_message_button` in the post response and `vk_message_button` at preflight. Omit the field on PATCH to keep the choice or send `false` to disable it. Obtain fresh approval after changes.

## Request limits

Authenticated requests send `sdk-java` in `X-VediSMM-Client`. API, MCP, SDK and plugin requests share a per-user quota. On HTTP 429, wait for the number of seconds in `Retry-After`. Check usage in the [dashboard](https://vedismm.ru/app/api).

## Audience report

Use `getAnalyticsAudienceReport` under analytics with `analytics:read`. Example request `GET /api/v1/analytics/audience-report?days=30&limit=20&page=1`. Optionally filter by `network` and `account_id`. Read today's UTC totals from `data.overview` and `groups`, latest account readings from `rows` and 7, 30 or 90 days of history including both boundaries from `series`. While `has_more` is true, increment `page` for more accounts. Never sum page summaries. `null` means unavailable. Changes over 1, 7 and 30 days compare objects measured on both dates.

Use `/analytics/audience-report` for integrations. The `/mobile/audience` endpoint requires a mobile app session.
