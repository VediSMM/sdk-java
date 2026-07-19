package ru.vedismm.sdk.error;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Duration;

/** Identifies HTTP 429 rate limiting. */
public final class RateLimitException extends ApiException {
    private static final long serialVersionUID = 1L;

    public RateLimitException(
            String code, String detail, JsonNode validationErrors, String requestId, Duration retryAfter) {
        super(429, code, detail, validationErrors, requestId, retryAfter);
    }
}
