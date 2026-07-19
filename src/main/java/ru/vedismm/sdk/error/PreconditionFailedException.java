package ru.vedismm.sdk.error;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Duration;

/** Identifies HTTP 412 optimistic-concurrency failure. */
public final class PreconditionFailedException extends ApiException {
    private static final long serialVersionUID = 1L;

    public PreconditionFailedException(
            String code, String detail, JsonNode validationErrors, String requestId, Duration retryAfter) {
        super(412, code, detail, validationErrors, requestId, retryAfter);
    }
}
