package ru.vedismm.sdk.error;

/** Reports a finite call deadline being exceeded. */
public final class TimeoutException extends VediSMMException {
    private static final long serialVersionUID = 1L;

    public TimeoutException(String message, Throwable cause) {
        super(message, cause);
    }
}
