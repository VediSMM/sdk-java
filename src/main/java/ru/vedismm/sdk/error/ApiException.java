package ru.vedismm.sdk.error;

import com.fasterxml.jackson.databind.JsonNode;
import java.time.Duration;

/** Represents application/problem+json or another unsuccessful HTTP status. */
public class ApiException extends VediSMMException {
    private static final long serialVersionUID = 1L;
    private final int statusCode;
    private final String code;
    private final String detail;
    private final transient JsonNode validationErrors;
    private final String requestId;
    private final Duration retryAfter;

    public ApiException(
            int statusCode,
            String code,
            String detail,
            JsonNode validationErrors,
            String requestId,
            Duration retryAfter) {
        super("VediSMM API error " + statusCode + " (" + code + "): " + detail);
        this.statusCode = statusCode;
        this.code = code;
        this.detail = detail;
        this.validationErrors = validationErrors;
        this.requestId = requestId;
        this.retryAfter = retryAfter;
    }

    public int statusCode() {
        return statusCode;
    }

    public String code() {
        return code;
    }

    public String detail() {
        return detail;
    }

    public JsonNode validationErrors() {
        return validationErrors;
    }

    public String requestId() {
        return requestId;
    }

    public Duration retryAfter() {
        return retryAfter;
    }
}
