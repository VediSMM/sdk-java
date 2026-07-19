package ru.vedismm.sdk;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import org.junit.jupiter.api.Test;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.service.ApiOperation;

final class ServicesTest {
    private static final ObjectMapper JSON = new ObjectMapper();

    @Test
    void domainServicesOwnExactlyAllCanonicalOperations() throws Exception {
        JsonNode manifest = JSON.readTree(Files.readAllBytes(Path.of("contract/sdk-operations.json")));
        Set<String> expected = new HashSet<>();
        manifest.path("operations")
                .forEach(
                        operation -> expected.add(operation.path("operation_id").asText()));

        Map<String, List<String>> ownership = VediSMM.operationOwnership();
        assertEquals(17, ownership.size());
        Set<String> actual = new HashSet<>();
        ownership.forEach((service, operations) -> {
            assertFalse(service.isBlank());
            assertFalse(operations.isEmpty());
            operations.forEach(operation -> assertTrue(actual.add(operation), "duplicate owner: " + operation));
        });
        assertEquals(expected, actual);
    }

    @Test
    void everyCanonicalMethodHasSyncAndCancellationAwareAsyncSurface() {
        Map<String, Class<?>> services = new HashMap<>();
        VediSMM.serviceTypes().forEach((name, type) -> services.put(name, type));
        assertEquals(17, services.size());

        Set<String> annotated = new HashSet<>();
        services.values().forEach(type -> {
            for (Method method : type.getDeclaredMethods()) {
                ApiOperation operation = method.getAnnotation(ApiOperation.class);
                if (operation == null) {
                    continue;
                }
                assertTrue(Modifier.isPublic(method.getModifiers()));
                assertEquals(ApiResponse.class, method.getReturnType());
                assertEquals(List.of(CallOptions.class), List.of(method.getParameterTypes()));
                assertTrue(annotated.add(operation.value()));
                try {
                    Method async = type.getDeclaredMethod(method.getName() + "Async", CallOptions.class);
                    assertEquals(CompletableFuture.class, async.getReturnType());
                } catch (NoSuchMethodException missing) {
                    throw new AssertionError("missing async method for " + operation.value(), missing);
                }
            }
        });
        assertEquals(OperationCatalog.operationIds(), annotated);
    }

    @Test
    void facadeBuildsAllServicesAroundOneClient() {
        try (VediSMM sdk = new VediSMM(ClientConfig.builder().maxRetries(0).build())) {
            assertNotNull(sdk.system());
            assertNotNull(sdk.auth());
            assertNotNull(sdk.profile());
            assertNotNull(sdk.sessions());
            assertNotNull(sdk.audit());
            assertNotNull(sdk.personalTokens());
            assertNotNull(sdk.preferences());
            assertNotNull(sdk.networks());
            assertNotNull(sdk.connections());
            assertNotNull(sdk.accounts());
            assertNotNull(sdk.groups());
            assertNotNull(sdk.media());
            assertNotNull(sdk.posts());
            assertNotNull(sdk.jobs());
            assertNotNull(sdk.calendar());
            assertNotNull(sdk.analytics());
            assertNotNull(sdk.webhooks());
        }
    }
}
