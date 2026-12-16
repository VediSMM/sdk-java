<?php

declare(strict_types=1);

$root = dirname(__DIR__);
$manifest = json_decode(
    (string) file_get_contents($root . '/contract/sdk-operations.json'),
    true,
    flags: JSON_THROW_ON_ERROR,
);

$services = [
    'System' => ['system', 'SystemService'],
    'Auth' => ['auth', 'AuthService'],
    'Profile' => ['profile', 'ProfileService'],
    'Sessions' => ['sessions', 'SessionsService'],
    'Agency' => ['agency', 'AgencyService'],
    'Audit' => ['audit', 'AuditService'],
    'Personal tokens' => ['personalTokens', 'PersonalTokensService'],
    'Preferences' => ['preferences', 'PreferencesService'],
    'Networks' => ['networks', 'NetworksService'],
    'Connections' => ['connections', 'ConnectionsService'],
    'Accounts' => ['accounts', 'AccountsService'],
    'Groups' => ['groups', 'GroupsService'],
    'Media' => ['media', 'MediaService'],
    'Posts' => ['posts', 'PostsService'],
    'Publication jobs' => ['jobs', 'JobsService'],
    'Calendar' => ['calendar', 'CalendarService'],
    'Projects' => ['projects', 'ProjectsService'],
    'Plugin publications' => ['pluginPublications', 'PluginPublicationsService'],
    'Analytics' => ['analytics', 'AnalyticsService'],
    'Mobile' => ['mobile', 'MobileService'],
    'Tracking links' => ['trackingLinks', 'TrackingLinksService'],
    'Tracking analytics' => ['trackingAnalytics', 'TrackingAnalyticsService'],
    'Webhooks' => ['webhooks', 'WebhooksService'],
];
$focusedServices = ['Tracking links' => true, 'Tracking analytics' => true];

$grouped = [];
foreach ($services as $tag => $service) {
    $grouped[$tag] = [];
}
foreach ($manifest['operations'] ?? [] as $operation) {
    $tag = $operation['tag'] ?? null;
    if (!is_string($tag) || !array_key_exists($tag, $services)) {
        throw new RuntimeException('Unknown operation tag in canonical manifest.');
    }
    $grouped[$tag][] = (string) $operation['operation_id'];
}

if (array_sum(array_map('count', $grouped)) !== 117) {
    throw new RuntimeException('Service generator requires exactly 117 operations.');
}

function javaString(string $value): string
{
    return json_encode($value, JSON_THROW_ON_ERROR | JSON_UNESCAPED_SLASHES | JSON_UNESCAPED_UNICODE);
}

$serviceDirectory = $root . '/src/main/java/ru/vedismm/sdk/service';
if (!is_dir($serviceDirectory) && !mkdir($serviceDirectory, 0777, true) && !is_dir($serviceDirectory)) {
    throw new RuntimeException('Unable to create service source directory.');
}

foreach ($services as $tag => [$key, $className]) {
    if (isset($focusedServices[$tag])) {
        continue;
    }
    $methods = [];
    foreach ($grouped[$tag] as $operationId) {
        $methods[] = sprintf(
            <<<'JAVA'
    /**
     * Calls the canonical %1$s operation synchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return the successful response and transport metadata
     */
    @ApiOperation(%2$s)
    public ApiResponse %1$s(CallOptions options) {
        return call(%2$s, options);
    }

    /**
     * Calls the canonical %1$s operation asynchronously.
     *
     * @param options encoded path, query, headers, body, and call metadata
     * @return a cancellable future for the successful response
     */
    public CompletableFuture<ApiResponse> %1$sAsync(CallOptions options) {
        return callAsync(%2$s, options);
    }
JAVA,
            $operationId,
            javaString($operationId),
        );
    }
    $source = sprintf(
        <<<'JAVA'
package ru.vedismm.sdk.service;

import java.util.concurrent.CompletableFuture;
import ru.vedismm.sdk.VediSMMClient;
import ru.vedismm.sdk.model.ApiResponse;
import ru.vedismm.sdk.model.CallOptions;

/** Exposes the VediSMM %s operation group. */
public final class %s extends AbstractService {
    /**
     * Creates the service over a reusable client.
     *
     * @param client shared client transport
     */
    public %s(VediSMMClient client) {
        super(client);
    }

%s
}
JAVA,
        $tag,
        $className,
        $className,
        implode("\n\n", $methods),
    );
    file_put_contents($serviceDirectory . '/' . $className . '.java', $source . "\n");
}

$imports = [];
$fields = [];
$constructorAssignments = [];
$getters = [];
$ownershipEntries = [];
$typeEntries = [];
foreach ($services as $tag => [$key, $className]) {
    $imports[] = 'import ru.vedismm.sdk.service.' . $className . ';';
    $fields[] = '    private final ' . $className . ' ' . $key . ';';
    $constructorAssignments[] = '        this.' . $key . ' = new ' . $className . '(client);';
    $getters[] = sprintf(
        <<<'JAVA'
    public %2$s %1$s() {
        return %1$s;
    }
JAVA,
        $key,
        $className,
    );
    $operationStrings = implode(', ', array_map('javaString', $grouped[$tag]));
    $ownershipEntries[] = sprintf('            Map.entry(%s, List.of(%s))', javaString($key), $operationStrings);
    $typeEntries[] = sprintf('            Map.entry(%s, %s.class)', javaString($key), $className);
}

$facade = sprintf(
    <<<'JAVA'
package ru.vedismm.sdk;

import java.util.List;
import java.util.Map;
%s

/** Native domain facade for every VediSMM public user API operation. */
public final class VediSMM implements AutoCloseable {
    private static final Map<String, List<String>> OPERATION_OWNERSHIP = Map.ofEntries(
%s
    );
    private static final Map<String, Class<?>> SERVICE_TYPES = Map.ofEntries(
%s
    );

    private final VediSMMClient client;
%s

    public VediSMM() {
        this(ClientConfig.builder().build());
    }

    public VediSMM(ClientConfig config) {
        this(new VediSMMClient(config));
    }

    public VediSMM(VediSMMClient client) {
        this.client = java.util.Objects.requireNonNull(client, "client");
%s
    }

    public VediSMMClient client() {
        return client;
    }

%s

    public static Map<String, List<String>> operationOwnership() {
        return OPERATION_OWNERSHIP;
    }

    public static Map<String, Class<?>> serviceTypes() {
        return SERVICE_TYPES;
    }

    @Override
    public void close() {
        client.close();
    }

    @Override
    public String toString() {
        return "VediSMM(" + client + ")";
    }
}
JAVA,
    implode("\n", $imports),
    implode(",\n", $ownershipEntries),
    implode(",\n", $typeEntries),
    implode("\n", $fields),
    implode("\n", $constructorAssignments),
    implode("\n\n", $getters),
);

file_put_contents($root . '/src/main/java/ru/vedismm/sdk/VediSMM.java', $facade . "\n");
