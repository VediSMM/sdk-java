package ru.vedismm.sdk.error;

/** Reports a redirect rejected before any credential can reach another origin. */
public final class RedirectException extends VediSMMException {
    private static final long serialVersionUID = 1L;
    private final int statusCode;
    private final String requestId;

    public RedirectException(int statusCode, String requestId) {
        super("VediSMM API redirect rejected (" + statusCode + ")");
        this.statusCode = statusCode;
        this.requestId = requestId;
    }

    public int statusCode() {
        return statusCode;
    }

    public String requestId() {
        return requestId;
    }
}
