package ru.vedismm.sdk.error;

/** Reports a non-timeout network or HTTP transport failure. */
public final class TransportException extends VediSMMException {
    private static final long serialVersionUID = 1L;

    public TransportException(String message) {
        super(message);
    }

    public TransportException(String message, Throwable cause) {
        super(message, cause);
    }
}
