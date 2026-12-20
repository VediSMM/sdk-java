<?php

declare(strict_types=1);

$root = dirname(__DIR__);
$manifest = json_decode(
    (string) file_get_contents($root . '/contract/sdk-operations.json'),
    true,
    flags: JSON_THROW_ON_ERROR,
);

$services = [
    'System' => ['system', 'System'],
    'Auth' => ['auth', 'Authentication'],
    'Profile' => ['profile', 'Profile'],
    'Sessions' => ['sessions', 'Sessions'],
    'Agency' => ['agency', 'Agency'],
    'Audit' => ['audit', 'Audit'],
    'Personal tokens' => ['personalTokens', 'Personal tokens'],
    'Preferences' => ['preferences', 'Preferences'],
    'Networks' => ['networks', 'Networks'],
    'Connections' => ['connections', 'Connections'],
    'Accounts' => ['accounts', 'Accounts'],
    'Groups' => ['groups', 'Groups'],
    'Media' => ['media', 'Media'],
    'Posts' => ['posts', 'Posts'],
    'Publication jobs' => ['jobs', 'Publication jobs'],
    'Calendar' => ['calendar', 'Calendar'],
    'Projects' => ['projects', 'Projects'],
    'Plugin publications' => ['pluginPublications', 'Plugin publications'],
    'Analytics' => ['analytics', 'Analytics'],
    'Mobile' => ['mobile', 'Mobile'],
    'Tracking links' => ['trackingLinks', 'Tracking links'],
    'Tracking analytics' => ['trackingAnalytics', 'Tracking analytics'],
    'Webhooks' => ['webhooks', 'Webhooks'],
];
$focusedMethods = [
    'archiveTrackingLink' => ['archive', 'long, CallOptions'],
    'createTrackingLink' => ['create', 'Map<String, ?>, CallOptions'],
    'disableTrackingLink' => ['disable', 'long, CallOptions'],
    'getTrackingLink' => ['get', 'long, CallOptions'],
    'listTrackingLinks' => ['list', 'Map<String, ?>, CallOptions'],
    'getTrackingAnalyticsGeo' => ['geo', 'Map<String, ?>, CallOptions'],
    'getTrackingAnalyticsSummary' => ['summary', 'Map<String, ?>, CallOptions'],
    'getTrackingAnalyticsTimeseries' => ['timeseries', 'Map<String, ?>, CallOptions'],
    'listTrackingAnalyticsLinks' => ['links', 'Map<String, ?>, CallOptions'],
    'listTrackingAnalyticsPosts' => ['posts', 'Map<String, ?>, CallOptions'],
    'listTrackingAnalyticsSources' => ['sources', 'Map<String, ?>, CallOptions'],
];

$grouped = [];
foreach ($services as $tag => $service) {
    $grouped[$tag] = [];
}
foreach ($manifest['operations'] ?? [] as $operation) {
    $grouped[(string) $operation['tag']][] = $operation;
}
if (array_sum(array_map('count', $grouped)) !== 119) {
    throw new RuntimeException('API reference requires exactly 119 operations.');
}

function renderReference(array $services, array $grouped, array $focusedMethods, bool $russian): string
{
    $title = $russian ? '# Справочник Java API' : '# Java API reference';
    $intro = $russian
        ? 'Все 119 пользовательских операций доступны синхронно и асинхронно. В таблицах показан синхронный метод; асинхронный вариант имеет суффикс `Async` и возвращает `CompletableFuture<ApiResponse>`.'
        : 'All 119 user operations are available synchronously and asynchronously. Tables show the synchronous method; the asynchronous variant adds `Async` and returns `CompletableFuture<ApiResponse>`.';
    $result = $title . "\n\n" . $intro . "\n\n";
    foreach ($services as $tag => [$key, $englishTitle]) {
        $heading = $russian ? $tag : $englishTitle;
        $result .= '## ' . $heading . "\n\n";
        $result .= $russian
            ? "| Метод SDK | HTTP | Путь | Scopes |\n| --- | --- | --- | --- |\n"
            : "| SDK method | HTTP | Path | Scopes |\n| --- | --- | --- | --- |\n";
        foreach ($grouped[$tag] as $operation) {
            $scopes = ($operation['scopes'] ?? []) === [] ? '—' : implode(', ', $operation['scopes']);
            $operationId = (string) $operation['operation_id'];
            [$method, $parameters] = $focusedMethods[$operationId] ?? [$operationId, 'CallOptions'];
            $result .= sprintf(
                '| `sdk.%s().%s(%s)` | `%s` | `%s` | %s |' . "\n",
                $key,
                $method,
                $parameters,
                strtoupper((string) $operation['method']),
                $operation['path'],
                $scopes,
            );
        }
        $result .= "\n";
    }
    return rtrim($result) . "\n";
}

$targets = [
    $root . '/docs/en/api-reference.md' => renderReference($services, $grouped, $focusedMethods, false),
    $root . '/docs/ru/api-reference.md' => renderReference($services, $grouped, $focusedMethods, true),
];
foreach ($targets as $path => $contents) {
    $directory = dirname($path);
    if (!is_dir($directory) && !mkdir($directory, 0777, true) && !is_dir($directory)) {
        throw new RuntimeException('Unable to create documentation directory.');
    }
    file_put_contents($path, $contents);
}
