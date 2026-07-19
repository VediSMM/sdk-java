package ru.vedismm.sdk;

import java.time.Duration;

/** Injectable retry delay boundary. */
@FunctionalInterface
public interface Sleeper {
    void sleep(Duration duration) throws InterruptedException;
}
