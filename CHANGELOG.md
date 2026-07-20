# Changelog

All notable changes follow Semantic Versioning.

## 0.1.1 - 2026-07-20

- Send authenticated credentials through both `Authorization: Bearer` and the API's `X-API-Token` proxy fallback.
- Reserve `X-API-Token` so custom headers cannot replace the SDK-managed credential.

## 0.1.0 - 2026-07-19

- Add a native Java 17+ client for all 83 VediSMM user API v1 operations.
- Add secure sync/async transport, typed errors, bounded retries, streaming, pagination, job, idempotency, and webhook helpers.
- Add English and Russian documentation, examples, reproducible Maven packaging, and LTS CI.
