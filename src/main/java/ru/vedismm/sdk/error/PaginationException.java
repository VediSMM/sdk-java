package ru.vedismm.sdk.error;

/** Reports an invalid or looping opaque cursor sequence. */
public final class PaginationException extends VediSMMException {
    private static final long serialVersionUID = 1L;

    public PaginationException(String message) {
        super(message);
    }
}
