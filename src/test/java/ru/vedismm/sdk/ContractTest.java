package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class ContractTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @Test
    void catalogExactlyMatchesCanonicalUserOperations() throws Exception {
        for (String id : java.util.List.of(
                "getCalendarReadiness", "previewCalendarImport", "commitCalendarImport", "recoverPostTarget")) {
            org.junit.jupiter.api.Assertions.assertTrue(
                    OperationCatalog.operationIds().contains(id), id);
        }
        JsonNode manifest = JSON.readTree(Files.readAllBytes(Path.of("contract/sdk-operations.json")));
        assertEquals("1.16.0", manifest.path("contract_version").asText());
        assertEquals(
                "055b1d0b9f4b8614c582684f49efd04224c3d51b30857bd6077a79980d4724fc",
                manifest.path("contract_sha256").asText());
        assertEquals(118, manifest.path("operation_count").asInt());

        Set<String> expected = new HashSet<>();
        for (JsonNode operation : manifest.path("operations")) {
            String operationId = operation.path("operation_id").asText();
            assertFalse(operation.path("path").asText().startsWith("/admin"));
            assertFalse(operationId.isBlank());
            assertFalse(expected.contains(operationId), "duplicate operation id: " + operationId);
            expected.add(operationId);
        }

        assertEquals(118, expected.size());
        assertEquals(expected, OperationCatalog.operationIds());
    }

    @Test
    void trackingOperationsRetainProtocolDerivedCapabilities() throws Exception {
        JsonNode manifest = JSON.readTree(Files.readAllBytes(Path.of("contract/sdk-operations.json")));
        Map<String, JsonNode> operations = new java.util.HashMap<>();
        manifest.path("operations")
                .forEach(operation ->
                        operations.put(operation.path("operation_id").asText(), operation));

        assertEquals(
                Set.of("tracking:write"),
                values(operations.get("createTrackingLink").path("scopes")));
        assertEquals(
                Set.of("authenticated", "etag_response", "idempotency_key", "service_unavailable"),
                values(operations.get("createTrackingLink").path("capabilities")));
        assertEquals(
                Set.of("authenticated", "etag_response", "optimistic_concurrency", "service_unavailable"),
                values(operations.get("disableTrackingLink").path("capabilities")));
        assertEquals(
                Set.of("authenticated", "cursor_pagination", "service_unavailable"),
                values(operations.get("listTrackingAnalyticsLinks").path("capabilities")));
    }

    private static Set<String> values(JsonNode array) {
        Set<String> result = new HashSet<>();
        array.forEach(value -> result.add(value.asText()));
        return result;
    }
}
