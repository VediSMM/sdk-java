# VediSMM Java SDK

Native Java 17+ client for all 108 operations of the VediSMM public user API v1. The SDK provides reusable secure HTTP transport, synchronous and `CompletableFuture` calls, typed exceptions, lazy cursor pagination, finite job polling, streaming, idempotency helpers, and raw-byte webhook verification. Administrative endpoints are intentionally absent.

[Русская документация](README.ru.md) · [English guide](docs/en/guide.md) · [API reference](docs/en/api-reference.md) · [VediSMM API docs](https://vedismm.ru/docs/api)

## Requirements

- Java 17, 21, or 25 LTS
- Maven 3.9+ (the checked-in wrapper uses Maven 3.9.16)

## Install from the immutable GitHub tag

Until Maven Central trusted publishing is configured, build the exact immutable source tag into your local Maven repository:

```bash
git clone --branch v0.4.0 --depth 1 https://github.com/VediSMM/sdk-java.git
cd sdk-java
./mvnw -q -DskipTests install
```

Then add the native package:

```xml
<dependency>
  <groupId>ru.vedismm</groupId>
  <artifactId>vedismm-sdk</artifactId>
  <version>0.4.0</version>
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

- API contract: `1.6.0`
- Contract SHA-256: `3417870e24504ebb954be9b4b79d60502cb06a23be85e564def468a4cb91601f`
- User operations: `108/108`
- License: MIT

## Original files in a VK first comment

Upload owned JPEG or PNG files with the media upload operation. Set the text multipart field `preserve_original` to `true` to retain the original bytes and metadata. Pass up to ten media IDs in `first_comment_media_ids` in the JSON body for creating or updating a draft. These files are separate from `media_ids` for the body of the post. Select a VK wall destination and optionally set `first_comment`. For an update, an empty list clears the files and omission preserves them.

Include a text part named `preserve_original` when building the body for `CallOptions.bodySupplier`.
