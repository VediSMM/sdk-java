package ru.vedismm.sdk.webhook;

import java.time.Instant;

/** Atomically claims one webhook event identifier until expiry. */
@FunctionalInterface
public interface ReplayStore {
    boolean claim(String eventId, Instant expiresAt);
}
