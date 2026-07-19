package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import ru.vedismm.sdk.error.CancelledException;
import ru.vedismm.sdk.error.JobFailedException;
import ru.vedismm.sdk.error.PaginationException;
import ru.vedismm.sdk.error.TimeoutException;
import ru.vedismm.sdk.helper.CancellationSource;
import ru.vedismm.sdk.helper.Idempotency;
import ru.vedismm.sdk.helper.JobWaiter;
import ru.vedismm.sdk.helper.Page;
import ru.vedismm.sdk.helper.Pager;
import ru.vedismm.sdk.webhook.MemoryReplayStore;
import ru.vedismm.sdk.webhook.WebhookVerification;
import ru.vedismm.sdk.webhook.WebhookVerifier;

final class HelpersTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @Test
    void pagerFollowsOnlyOpaqueCursorAndRejectsLoops() {
        List<String> seen = new ArrayList<>();
        AtomicInteger page = new AtomicInteger();
        Pager<Integer> pager = new Pager<>(cursor -> {
            seen.add(cursor);
            return page.getAndIncrement() == 0 ? new Page<>(List.of(1), "opaque+cursor") : new Page<>(List.of(2), null);
        });

        assertEquals(Optional.of(1), pager.next());
        assertEquals(Optional.of(2), pager.next());
        assertEquals(Optional.empty(), pager.next());
        assertEquals(java.util.Arrays.asList(null, "opaque+cursor"), seen);

        Pager<Integer> loop = new Pager<>(cursor -> new Page<>(List.of(1), "same"), "same");
        assertThrows(PaginationException.class, loop::next);
    }

    @Test
    void jobWaiterHandlesSuccessFailureTimeoutAndCancellation() throws Exception {
        List<JsonNode> jobs = new ArrayList<>();
        jobs.add(JSON.readTree("{\"id\":\"job_1\",\"status\":\"queued\"}"));
        jobs.add(JSON.readTree("{\"id\":\"job_1\",\"status\":\"succeeded\"}"));
        MutableClock clock = new MutableClock(Instant.ofEpochSecond(1_000));
        JobWaiter waiter = JobWaiter.builder()
                .timeout(Duration.ofSeconds(1))
                .pollInterval(Duration.ofMillis(100))
                .clock(clock)
                .sleeper(clock::advance)
                .build();
        assertEquals(
                "succeeded", waiter.waitFor(() -> jobs.remove(0)).path("status").asText());

        assertThrows(
                JobFailedException.class,
                () -> waiter.waitFor(() -> JSON.readTree("{\"id\":\"job_2\",\"status\":\"failed\"}")));

        MutableClock timeoutClock = new MutableClock(Instant.EPOCH);
        JobWaiter timeoutWaiter = JobWaiter.builder()
                .timeout(Duration.ofMillis(10))
                .pollInterval(Duration.ofMillis(10))
                .clock(timeoutClock)
                .sleeper(timeoutClock::advance)
                .build();
        assertThrows(
                TimeoutException.class,
                () -> timeoutWaiter.waitFor(() -> JSON.readTree("{\"id\":\"job_3\",\"status\":\"running\"}")));

        CancellationSource cancellation = new CancellationSource();
        cancellation.cancel();
        assertThrows(
                CancelledException.class,
                () -> JobWaiter.builder()
                        .cancellationToken(cancellation.token())
                        .build()
                        .waitFor(() -> {
                            throw new AssertionError("cancelled waiter called fetcher");
                        }));
    }

    @Test
    void idempotencyKeyIsCryptographicUuidV4() {
        java.util.Set<String> keys = new java.util.HashSet<>();
        for (int index = 0; index < 64; index++) {
            String key = Idempotency.newKey();
            assertTrue(key.matches("[0-9a-f]{8}-[0-9a-f]{4}-4[0-9a-f]{3}-[89ab][0-9a-f]{3}-[0-9a-f]{12}"));
            assertTrue(keys.add(key));
        }
    }

    @Test
    void webhookVerifierUsesRawBytesTimestampAndAtomicReplay() {
        Instant now = Instant.ofEpochSecond(1_784_361_600L);
        MemoryReplayStore replay = new MemoryReplayStore(Clock.fixed(now, ZoneOffset.UTC));
        WebhookVerification verification = new WebhookVerification(
                "whsec_test_vedismm_fixture",
                "1784361600",
                "v1=a2797dd81ea7a742832102bb7f3ec5f95d1d9b5fa9da1098f3a21ac39fab647d",
                "{\"event\":\"post.published\",\"id\":\"evt_fixture_01\"}".getBytes(StandardCharsets.UTF_8),
                Duration.ofMinutes(5),
                now,
                "evt_fixture_01",
                replay);
        assertTrue(WebhookVerifier.verify(verification));
        assertFalse(WebhookVerifier.verify(verification));

        WebhookVerification mutated = verification.withoutReplay(
                "{\"event\":\"post.published\",\"id\":\"evt_fixture_01\"}\n".getBytes(StandardCharsets.UTF_8));
        assertFalse(WebhookVerifier.verify(mutated));
    }

    private static final class MutableClock extends Clock {
        private Instant instant;

        private MutableClock(Instant initial) {
            this.instant = initial;
        }

        private void advance(Duration duration) {
            instant = instant.plus(duration);
        }

        @Override
        public ZoneOffset getZone() {
            return ZoneOffset.UTC;
        }

        @Override
        public Clock withZone(java.time.ZoneId zone) {
            if (!ZoneOffset.UTC.equals(zone)) {
                throw new IllegalArgumentException("test clock is UTC only");
            }
            return this;
        }

        @Override
        public Instant instant() {
            return instant;
        }
    }
}
