package ru.vedismm.sdk.helper;

import java.util.concurrent.atomic.AtomicBoolean;

/** Thread-safe cancellation source. */
public final class CancellationSource {
    private final AtomicBoolean cancelled = new AtomicBoolean();

    public CancellationToken token() {
        return cancelled::get;
    }

    public void cancel() {
        cancelled.set(true);
    }
}
