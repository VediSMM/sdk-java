package ru.vedismm.sdk.error;

/** Reports caller cancellation or thread interruption. */
public final class CancelledException extends VediSMMException {
    private static final long serialVersionUID = 1L;

    public CancelledException(String message, Throwable cause) {
        super(message, cause);
    }
}
