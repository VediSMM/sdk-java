package ru.vedismm.sdk.helper;

/** Cooperative cancellation token for finite SDK helpers. */
@FunctionalInterface
public interface CancellationToken {
    CancellationToken NONE = () -> false;

    boolean isCancelled();
}
