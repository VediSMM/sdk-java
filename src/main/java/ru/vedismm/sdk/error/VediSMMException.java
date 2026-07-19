package ru.vedismm.sdk.error;

/** Base runtime exception for the VediSMM Java SDK. */
public class VediSMMException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public VediSMMException(String message) {
        super(message);
    }

    public VediSMMException(String message, Throwable cause) {
        super(message, cause);
    }
}
