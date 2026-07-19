package ru.vedismm.sdk.error;

/** Reports an invalid or over-limit successful response. */
public final class DecodeException extends VediSMMException {
    private static final long serialVersionUID = 1L;
    private final String requestId;

    public DecodeException(String message, String requestId, Throwable cause) {
        super(message, cause);
        this.requestId = requestId;
    }

    public String requestId() {
        return requestId;
    }
}
