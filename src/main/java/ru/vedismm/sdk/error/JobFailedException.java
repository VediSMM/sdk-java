package ru.vedismm.sdk.error;

import com.fasterxml.jackson.databind.JsonNode;

/** Reports a terminal failed or cancelled publication job. */
public final class JobFailedException extends VediSMMException {
    private static final long serialVersionUID = 1L;
    private final transient JsonNode job;

    public JobFailedException(JsonNode job) {
        super("VediSMM publication job " + job.path("id").asText("unknown") + " ended with status "
                + job.path("status").asText("unknown"));
        this.job = job.deepCopy();
    }

    public JsonNode job() {
        return job.deepCopy();
    }
}
