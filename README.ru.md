# Java SDK VediSMM

Нативный клиент Java 17+ для всех 83 операций публичного пользовательского API VediSMM v1. SDK содержит переиспользуемый безопасный HTTP transport, синхронные и `CompletableFuture`-вызовы, типизированные исключения, ленивую cursor-пагинацию, конечное ожидание jobs, streaming, helper идемпотентности и проверку webhook по исходным байтам. Административных методов нет.

[English README](README.md) · [Руководство](docs/ru/guide.md) · [Справочник API](docs/ru/api-reference.md) · [Документация VediSMM API](https://vedismm.ru/docs/api)

## Требования

- Java LTS 17, 21 или 25
- Maven 3.9+; репозиторий содержит wrapper Maven 3.9.16

## Установка из неизменяемого GitHub-тега

До настройки trusted publishing в Maven Central соберите точный тег в локальный Maven-репозиторий:

```bash
git clone --branch v0.1.0 --depth 1 https://github.com/VediSMM/sdk-java.git
cd sdk-java
./mvnw -q -DskipTests install
```

Добавьте нативный пакет:

```xml
<dependency>
  <groupId>ru.vedismm</groupId>
  <artifactId>vedismm-sdk</artifactId>
  <version>0.1.0</version>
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

## Безопасность по умолчанию

- production URL: `https://vedismm.ru/api/v1`;
- redirect запрещены, Bearer-токен не уходит на другой origin;
- токены хранятся только в памяти и вычищаются из диагностического текста;
- timeout и лимиты ответа конечны;
- retry ограничены идемпотентными и replayable-запросами;
- поддерживаются `Retry-After`, `Idempotency-Key`, `If-Match`, request ID и ETag;
- загрузка и скачивание поддерживают streaming;
- webhook проверяется по точным исходным байтам с constant-time сравнением и опциональной атомарной replay-защитой.

Подробные примеры ошибок, отмены, пагинации, медиа, jobs и webhook находятся в [руководстве](docs/ru/guide.md).

## Контракт

- Версия API-контракта: `1.0.0`
- SHA-256 контракта: `0318da9e05a622860cb2cf154c6bca50e931349b3e7a8df54d76173ad961c521`
- Пользовательские операции: `83/83`
- Лицензия: MIT
