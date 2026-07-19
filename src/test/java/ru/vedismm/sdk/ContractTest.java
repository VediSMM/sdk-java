package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import org.junit.jupiter.api.Test;

final class ContractTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @Test
    void catalogExactlyMatchesCanonicalUserOperations() throws Exception {
        JsonNode manifest = JSON.readTree(Files.readAllBytes(Path.of("contract/sdk-operations.json")));
        assertEquals("1.0.0", manifest.path("contract_version").asText());
        assertEquals(
                "0318da9e05a622860cb2cf154c6bca50e931349b3e7a8df54d76173ad961c521",
                manifest.path("contract_sha256").asText());
        assertEquals(83, manifest.path("operation_count").asInt());

        Set<String> expected = new HashSet<>();
        for (JsonNode operation : manifest.path("operations")) {
            String operationId = operation.path("operation_id").asText();
            assertFalse(operation.path("path").asText().startsWith("/admin"));
            assertFalse(operationId.isBlank());
            assertFalse(expected.contains(operationId), "duplicate operation id: " + operationId);
            expected.add(operationId);
        }

        assertEquals(83, expected.size());
        assertEquals(expected, OperationCatalog.operationIds());
    }
}
