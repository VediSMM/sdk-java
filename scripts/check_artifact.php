<?php

declare(strict_types=1);

if ($argc !== 2) {
    fwrite(STDERR, "Usage: check_artifact.php <jar>\n");
    exit(2);
}
$archive = new ZipArchive();
if ($archive->open($argv[1]) !== true) {
    fwrite(STDERR, "Unable to open JAR artifact\n");
    exit(1);
}
$required = [
    'META-INF/LICENSE',
    'META-INF/MANIFEST.MF',
    'ru/vedismm/sdk/VediSMM.class',
    'ru/vedismm/sdk/VediSMMClient.class',
    'ru/vedismm/sdk/OperationCatalog.class',
    'ru/vedismm/sdk/model/TrackingSettings.class',
    'ru/vedismm/sdk/model/VkPhotoLayout.class',
    'ru/vedismm/sdk/service/TrackingLinksService.class',
    'ru/vedismm/sdk/service/TrackingAnalyticsService.class',
    'ru/vedismm/sdk/webhook/WebhookVerifier.class',
];
foreach ($required as $entry) {
    if ($archive->locateName($entry) === false) {
        fwrite(STDERR, sprintf("Missing artifact entry: %s\n", $entry));
        exit(1);
    }
}
$forbidden = '/(?:^|\/)(?:\.git|\.github|contract|tests?|target)(?:\/|$)/';
for ($index = 0; $index < $archive->numFiles; $index++) {
    $name = (string) $archive->getNameIndex($index);
    if (preg_match($forbidden, $name) === 1) {
        fwrite(STDERR, sprintf("Forbidden artifact entry: %s\n", $name));
        exit(1);
    }
    $contents = $archive->getFromIndex($index);
    if (!is_string($contents)) {
        continue;
    }
    if (preg_match('#/' . '(?:Users|home)' . '/[^/\s]+/#', $contents) === 1
        || str_contains($contents, '-----BEGIN ' . 'PRIVATE KEY-----')) {
        fwrite(STDERR, sprintf("Sensitive artifact content: %s\n", $name));
        exit(1);
    }
}
$count = $archive->numFiles;
$archive->close();
fwrite(STDOUT, sprintf("JAR artifact verified: %d entries.\n", $count));
