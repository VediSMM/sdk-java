package ru.vedismm.sdk.webhook;

import java.time.Clock;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/** Concurrent in-memory replay store for single-process applications and tests. */
public final class MemoryReplayStore implements ReplayStore {
    private final ConcurrentHashMap<String, Instant> claims = new ConcurrentHashMap<>();
    private final Clock clock;

    public MemoryReplayStore() {
        this(Clock.systemUTC());
    }

    public MemoryReplayStore(Clock clock) {
        this.clock = java.util.Objects.requireNonNull(clock, "clock");
    }

    @Override
    public boolean claim(String eventId, Instant expiresAt) {
        if (eventId == null || eventId.isBlank()) {
            throw new IllegalArgumentException("event ID must not be blank");
        }
        java.util.Objects.requireNonNull(expiresAt, "expiry");
        Instant now = clock.instant();
        claims.entrySet().removeIf(entry -> !entry.getValue().isAfter(now));
        AtomicBoolean accepted = new AtomicBoolean();
        claims.compute(eventId, (ignored, existing) -> {
            if (existing == null || !existing.isAfter(now)) {
                accepted.set(true);
                return expiresAt;
            }
            return existing;
        });
        return accepted.get();
    }
}
