# Security policy

## Supported versions

Security fixes are provided for the latest released `0.x` version until the stable `1.0.0` compatibility policy is published.

## Reporting a vulnerability

Do not open a public issue for a suspected vulnerability. Use GitHub private vulnerability reporting in the `VediSMM/sdk-java` Security tab and include the affected version, reproducible impact, and a minimal non-secret test case.

Never include real access tokens, webhook secrets, private media, user data, or production-mutating requests in a report.

## Credential model

The SDK keeps tokens in memory, rejects redirects, bounds diagnostic bodies, and redacts credential-shaped values. Applications remain responsible for secure secret injection, TLS trust, dependency updates, distributed replay storage, and least-privilege API scopes.
