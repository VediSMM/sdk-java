<?php

declare(strict_types=1);

$root = dirname(__DIR__);
$manifest = json_decode(
    (string) file_get_contents($root . '/contract/sdk-operations.json'),
    true,
    flags: JSON_THROW_ON_ERROR,
);

if (($manifest['operation_count'] ?? null) !== 112 || !is_array($manifest['operations'] ?? null)) {
    throw new RuntimeException('Canonical SDK manifest must contain exactly 112 operations.');
}

/** @param list<string> $values */
function javaList(array $values): string
{
    if ($values === []) {
        return 'List.of()';
    }

    return 'List.of(' . implode(', ', array_map('javaString', $values)) . ')';
}

function javaString(string $value): string
{
    return json_encode($value, JSON_THROW_ON_ERROR | JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
}

$entries = [];
foreach ($manifest['operations'] as $operation) {
    if (!is_array($operation)) {
        throw new RuntimeException('Operation entries must be JSON objects.');
    }
    $id = (string) ($operation['operation_id'] ?? '');
    $path = (string) ($operation['path'] ?? '');
    if ($id === '' || str_starts_with($path, '/admin')) {
        throw new RuntimeException('Invalid public operation manifest entry.');
    }
    $entries[] = sprintf(
        "            Map.entry(%s, new Operation(%s, %s, %s, %s, %s, %s, %s, %s))",
        javaString($id),
        javaString($id),
        javaString(strtoupper((string) $operation['method'])),
        javaString($path),
        ($operation['authenticated'] ?? false) ? 'true' : 'false',
        javaList(array_values($operation['scopes'] ?? [])),
        javaList(array_values($operation['request_content_types'] ?? [])),
        javaList(array_values($operation['response_statuses'] ?? [])),
        javaList(array_values($operation['capabilities'] ?? [])),
    );
}

$catalog = <<<'JAVA'
package ru.vedismm.sdk;

import java.util.List;
import java.util.Map;
import java.util.Set;

/** Canonical immutable user-operation catalog for VediSMM API contract %s. */
public final class OperationCatalog {
    private static final Map<String, Operation> OPERATIONS = Map.ofEntries(
%s
    );

    private OperationCatalog() {}

    /** Returns the immutable canonical operation identifiers. */
    public static Set<String> operationIds() {
        return OPERATIONS.keySet();
    }

    /** Returns one canonical operation or throws for an unknown identifier. */
    public static Operation require(String operationId) {
        Operation operation = OPERATIONS.get(operationId);
        if (operation == null) {
            throw new IllegalArgumentException("Unknown VediSMM operation: " + operationId);
        }
        return operation;
    }
}
JAVA;

$operation = <<<'JAVA'
package ru.vedismm.sdk;

import java.util.List;

/** One immutable canonical public API operation. */
public record Operation(
        String id,
        String method,
        String path,
        boolean authenticated,
        List<String> scopes,
        List<String> requestContentTypes,
        List<String> responseStatuses,
        List<String> capabilities) {
    public Operation {
        scopes = List.copyOf(scopes);
        requestContentTypes = List.copyOf(requestContentTypes);
        responseStatuses = List.copyOf(responseStatuses);
        capabilities = List.copyOf(capabilities);
    }
}
JAVA;

$source = $root . '/src/main/java/ru/vedismm/sdk';
if (!is_dir($source) && !mkdir($source, 0777, true) && !is_dir($source)) {
    throw new RuntimeException('Unable to create Java source directory.');
}

file_put_contents($source . '/Operation.java', $operation . "\n");
file_put_contents($source . '/OperationCatalog.java', sprintf($catalog, $manifest['contract_version'], implode(",\n", $entries)) . "\n");
