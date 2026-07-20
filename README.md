# VediSMM Java SDK

Native Java 17+ client for all 83 operations of the VediSMM public user API v1. The SDK provides reusable secure HTTP transport, synchronous and `CompletableFuture` calls, typed exceptions, lazy cursor pagination, finite job polling, streaming, idempotency helpers, and raw-byte webhook verification. Administrative endpoints are intentionally absent.

[Русская документация](README.ru.md) · [English guide](docs/en/guide.md) · [API reference](docs/en/api-reference.md) · [VediSMM API docs](https://vedismm.ru/docs/api)

## Requirements

- Java 17, 21, or 25 LTS
- Maven 3.9+ (the checked-in wrapper uses Maven 3.9.16)

## Install from the immutable GitHub tag

Until Maven Central trusted publishing is configured, build the exact immutable source tag into your local Maven repository:

```bash
git clone --branch v0.1.1 --depth 1 https://github.com/VediSMM/sdk-java.git
cd sdk-java
./mvnw -q -DskipTests install
```

Then add the native package:

```xml
<dependency>
  <groupId>ru.vedismm</groupId>
  <artifactId>vedismm-sdk</artifactId>
  <version>0.1.1</version>
</dependency>
```

## Quick start

```java
import ru.vedismm.sdk.ClientConfig;
import ru.vedismm.sdk.VediSMM;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

try (VediSMM sdk = new VediSMM(ClientConfig.builder()
        .accessToken(System.getenv("VEDISMM_ACCESS_TOKEN"))
        .build())) {
    ApiResponse response = sdk.accounts().listAccounts(CallOptions.empty());
    System.out.println(response.data());
}
```

One `VediSMM` instance should be reused. It owns one safe `HttpClient` and, by default, one bounded async executor. Closing the facade releases only SDK-owned resources. Caller-injected clients and executors are never disposed by the SDK.

## Safety defaults

- production URL is `https://vedismm.ru/api/v1`;
- redirects are rejected and Bearer credentials never cross origins;
- tokens remain memory-only and are redacted from diagnostic text;
- deadlines and response limits are finite;
- retries are bounded and limited to idempotent/replayable calls;
- `Retry-After`, `Idempotency-Key`, `If-Match`, request IDs, and ETags are preserved;
- downloads and supplied request bodies can stream;
- webhook signatures are checked over exact raw bytes with constant-time comparison and optional atomic replay protection.

See the [guide](docs/en/guide.md) for errors, async cancellation, pagination, media, jobs, and webhook examples.

## Contract

- API contract: `1.0.0`
- Contract SHA-256: `0318da9e05a622860cb2cf154c6bca50e931349b3e7a8df54d76173ad961c521`
- User operations: `83/83`
- License: MIT
