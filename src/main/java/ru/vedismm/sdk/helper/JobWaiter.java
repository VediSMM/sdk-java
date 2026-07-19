package ru.vedismm.sdk.helper;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.Set;
import ru.vedismm.sdk.Sleeper;
import ru.vedismm.sdk.error.CancelledException;
import ru.vedismm.sdk.error.JobFailedException;
import ru.vedismm.sdk.error.TimeoutException;
import ru.vedismm.sdk.error.TransportException;

/** Finite cooperative publication-job polling helper. */
public final class JobWaiter {
    private static final Set<String> FAILURE_STATUSES = Set.of("failed", "cancelled", "canceled");

    private final Duration timeout;
    private final Duration pollInterval;
    private final Clock clock;
    private final Sleeper sleeper;
    private final CancellationToken cancellationToken;

    private JobWaiter(Builder builder) {
        this.timeout = positive(builder.timeout, "timeout");
        this.pollInterval = positive(builder.pollInterval, "poll interval");
        this.clock = java.util.Objects.requireNonNull(builder.clock, "clock");
        this.sleeper = java.util.Objects.requireNonNull(builder.sleeper, "sleeper");
        this.cancellationToken = java.util.Objects.requireNonNull(builder.cancellationToken, "cancellation token");
    }

    public static Builder builder() {
        return new Builder();
    }

    public JsonNode waitFor(JobFetcher fetcher) {
        java.util.Objects.requireNonNull(fetcher, "fetcher");
        Instant deadline = clock.instant().plus(timeout);
        while (true) {
            checkCancellation();
            if (!clock.instant().isBefore(deadline)) {
                throw new TimeoutException("VediSMM publication job polling timed out", null);
            }
            JsonNode job;
            try {
                job = java.util.Objects.requireNonNull(fetcher.fetch(), "fetched job");
            } catch (RuntimeException runtime) {
                throw runtime;
            } catch (Exception failure) {
                throw new TransportException("VediSMM publication job fetcher failed");
            }
            String status = job.path("status").asText();
            if ("succeeded".equals(status)) {
                return job.deepCopy();
            }
            if (FAILURE_STATUSES.contains(status)) {
                throw new JobFailedException(job);
            }
            Duration remaining = Duration.between(clock.instant(), deadline);
            Duration delay = remaining.compareTo(pollInterval) < 0 ? remaining : pollInterval;
            if (delay.isZero() || delay.isNegative()) {
                throw new TimeoutException("VediSMM publication job polling timed out", null);
            }
            try {
                sleeper.sleep(delay);
            } catch (InterruptedException interrupted) {
                Thread.currentThread().interrupt();
                throw new CancelledException("VediSMM publication job polling was cancelled", interrupted);
            }
        }
    }

    private void checkCancellation() {
        if (cancellationToken.isCancelled() || Thread.currentThread().isInterrupted()) {
            throw new CancelledException("VediSMM publication job polling was cancelled", null);
        }
    }

    private static Duration positive(Duration value, String name) {
        if (value == null || value.isZero() || value.isNegative()) {
            throw new IllegalArgumentException(name + " must be positive");
        }
        return value;
    }

    /** Builder for a finite waiter. */
    public static final class Builder {
        private Duration timeout = Duration.ofMinutes(2);
        private Duration pollInterval = Duration.ofSeconds(1);
        private Clock clock = Clock.systemUTC();
        private Sleeper sleeper = duration -> Thread.sleep(duration.toMillis());
        private CancellationToken cancellationToken = CancellationToken.NONE;

        private Builder() {}

        public Builder timeout(Duration value) {
            this.timeout = value;
            return this;
        }

        public Builder pollInterval(Duration value) {
            this.pollInterval = value;
            return this;
        }

        public Builder clock(Clock value) {
            this.clock = value;
            return this;
        }

        public Builder sleeper(Sleeper value) {
            this.sleeper = value;
            return this;
        }

        public Builder cancellationToken(CancellationToken value) {
            this.cancellationToken = value;
            return this;
        }

        public JobWaiter build() {
            return new JobWaiter(this);
        }
    }
}
