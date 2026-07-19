package ru.vedismm.sdk.webhook;

import java.time.Duration;
import java.time.Instant;
import java.util.Objects;

/** Exact raw-byte inputs for one webhook signature verification. */
public record WebhookVerification(
        String secret,
        String timestamp,
        String signature,
        byte[] body,
        Duration tolerance,
        Instant now,
        String eventId,
        ReplayStore replayStore) {
    public WebhookVerification {
        body = Objects.requireNonNull(body, "body").clone();
    }

    @Override
    public byte[] body() {
        return body.clone();
    }

    public WebhookVerification withoutReplay(byte[] replacementBody) {
        return new WebhookVerification(secret, timestamp, signature, replacementBody, tolerance, now, null, null);
    }
}
