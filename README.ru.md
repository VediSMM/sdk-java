# Java SDK VediSMM

Нативный клиент Java 17+ для всех 112 операций публичного пользовательского API VediSMM v1. SDK содержит переиспользуемый безопасный HTTP transport, синхронные и `CompletableFuture`-вызовы, типизированные исключения, ленивую cursor-пагинацию, конечное ожидание jobs, streaming, helper идемпотентности и проверку webhook по исходным байтам. Административных методов нет.

[English README](README.md) · [Руководство](docs/ru/guide.md) · [Справочник API](docs/ru/api-reference.md) · [Документация VediSMM API](https://vedismm.ru/docs/api)

## Требования

- Java LTS 17, 21 или 25
- Maven 3.9+; репозиторий содержит wrapper Maven 3.9.16

## Установка из неизменяемого GitHub-тега

До настройки trusted publishing в Maven Central соберите точный тег в локальный Maven-репозиторий:

```bash
git clone --branch v0.6.0 --depth 1 https://github.com/VediSMM/sdk-java.git
cd sdk-java
./mvnw -q -DskipTests install
```

Добавьте нативный пакет:

```xml
<dependency>
  <groupId>ru.vedismm</groupId>
  <artifactId>vedismm-sdk</artifactId>
  <version>0.6.0</version>
</dependency>
```

## Быстрый старт

```java
try (VediSMM sdk = new VediSMM(ClientConfig.builder()
        .accessToken(System.getenv("VEDISMM_ACCESS_TOKEN"))
        .build())) {
    ApiResponse response = sdk.accounts().listAccounts(CallOptions.empty());
    System.out.println(response.data());
}
```

Один экземпляр `VediSMM` следует переиспользовать. Он владеет одним безопасным `HttpClient` и ограниченным async executor. При закрытии освобождаются только ресурсы, созданные самим SDK; переданные пользователем клиент и executor SDK не закрывает.

Facade содержит специализированные сервисы `trackingLinks()` и `trackingAnalytics()`:

```java
ApiResponse created = sdk.trackingLinks().create(
        Map.of("destination_url", "https://example.com/article?a=1#part"),
        CallOptions.idempotencyKey("create-link-1"));
ApiResponse summary = sdk.trackingAnalytics().summary(
        Map.of("from", "2026-08-01", "to", "2026-08-13"));
```

Destination остаётся строкой и передаётся без изменений. Валидация, сокращение, атрибуция и redirect принадлежат серверу. Метода изменения destination намеренно нет: для другого адреса создайте новую tracking link.

## Безопасность по умолчанию

- production URL: `https://vedismm.ru/api/v1`;
- redirect запрещены, Bearer-токен не уходит на другой origin;
- токены хранятся только в памяти и вычищаются из диагностического текста;
- timeout и лимиты ответа конечны;
- retry ограничены идемпотентными и replayable-запросами;
- поддерживаются `Retry-After`, `Idempotency-Key`, `If-Match`, request ID и ETag;
- загрузка и скачивание поддерживают streaming;
- webhook проверяется по точным исходным байтам с constant-time сравнением и опциональной атомарной replay-защитой.

Tracking settings, аналитика, ошибки, отмена, пагинация, медиа, jobs и webhook описаны в [руководстве](docs/ru/guide.md).

## Контракт

- Версия API-контракта: `1.9.0`
- SHA-256 контракта: `a55c63465d4fbaa18432c188ee9d64e99e82217df4e209b05216a00f736afb85`
- Пользовательские операции: `112/112`
- Лицензия: MIT

## Вид фотографий ВКонтакте

Для обычной записи в сообществе ВКонтакте с 2–10 фотографиями без других медиа передайте `vk_photo_layout` на верхнем уровне JSON. Значение `VkPhotoLayout.GRID` задаёт сетку, `VkPhotoLayout.CAROUSEL` — карусель. Для новых записей по умолчанию выбрана карусель. Пропуск поля в PATCH сохраняет прежний выбор. [Как проверить черновик без публикации](docs/ru/guide.md#вид-фотографий-вконтакте).

## Фото в первом комментарии ВКонтакте

Загрузите JPEG или PNG методом загрузки медиа. При создании или редактировании черновика передайте до десяти ID через `first_comment_media_ids` в теле JSON. Поле `media_ids` относится к самой записи. Выберите хотя бы одну цель ВКонтакте с доступом к загрузке фото и при необходимости добавьте текст в `first_comment`. ВКонтакте может обработать фото при загрузке. Другие цели получают текст комментария, если поддерживают его. При редактировании пустой массив удаляет фото комментария, отсутствие поля сохраняет их.

Чтобы сохранить исходные байты и метаданные в медиатеке ВедиSMM, укажите текстовое поле `preserve_original=true` в multipart-запросе.

При сборке тела для `CallOptions.bodySupplier` добавьте текстовую часть `preserve_original`.

## Агентские клиенты

Операции `listAgencyClients`, `inviteAgencyClient` и `revokeAgencyClient` входят в сервис агентства и работают с `agency:read` / `agency:write`. Клиент подтверждает приглашение в веб-кабинете.
