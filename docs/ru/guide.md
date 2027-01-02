# Руководство по Java SDK VediSMM

## Жизненный цикл клиента и авторизация

Создавайте один facade `VediSMM` на время жизни приложения и закрывайте его при завершении. Конфигурация по умолчанию создаёт один переиспользуемый JDK `HttpClient` с запретом redirect и ограниченный daemon executor для `CompletableFuture`. Переданный `HttpClient` обязан использовать `HttpClient.Redirect.NEVER`; переданные клиент и executor остаются собственностью вызывающего кода.

`accessToken(...)` принимает фиксированный токен в памяти, а `tokenProvider(...)` получает актуальный токен непосредственно перед защищённым запросом. SDK не пишет credentials на диск и не показывает их в `toString()`.

Авторизованные запросы передают один credential через `Authorization: Bearer`
и proxy-fallback VediSMM `X-API-Token`; API отдаёт приоритет стандартному
заголовку. Оба заголовка управляются SDK и не должны логироваться.

## Вызовы и отмена async

Для каждой операции доменный сервис имеет синхронный метод и вариант с суффиксом `Async`:

```java
ApiResponse page = sdk.accounts().listAccounts(CallOptions.empty());

CompletableFuture<ApiResponse> pending = sdk.analytics().getAnalyticsSummaryAsync(
        CallOptions.builder().query("from", "2026-07-01").query("to", "2026-07-19").build());
pending.cancel(true); // прерывает задачу SDK и HTTP exchange
```

Path и query значения кодируются SDK. Предварительно кодировать их не нужно.

## Ошибки

Неуспешный HTTP-ответ не возвращается как обычный результат:

- `ApiException` сохраняет status, стабильный code, detail, validation errors, request ID и `Retry-After`;
- `RateLimitException` соответствует HTTP 429;
- `PreconditionFailedException` соответствует HTTP 412;
- `RedirectException`, `TimeoutException`, `CancelledException`, `TransportException` и `DecodeException` различаются.

Тела ошибок и диагностические preview ограничены и очищаются от секретов.

## Идемпотентность и конкурентные изменения

```java
CallOptions command = CallOptions.builder()
        .path("id", 42)
        .idempotencyKey(Idempotency.newKey())
        .ifMatch("\"post-v7\"")
        .jsonBody(Map.of("version", 7))
        .build();
ApiResponse job = sdk.jobs().publishPost(command);
```

При безопасном retry сохраняются тот же ключ и replayable body. Изменяющий запрос без гарантии идемпотентности автоматически не повторяется.

## Cursor-пагинация

`Pager<T>` лениво следует только непрозрачному `next_cursor` из API, обнаруживает циклы cursor и поддерживает `CancellationToken`. Callback загрузки страницы остаётся явным, поэтому приложение самостоятельно выбирает модель ответа.

`trackingLinks().iterate(...)` и три метода `trackingAnalytics().iterate*` используют тот же pager со строками `JsonNode`. Они сохраняют исходный фильтр и call metadata, заменяя только непрозрачный cursor из ответа сервера.

## Tracking links и аналитика

`trackingLinks()` предоставляет `create`, `list`, `iterate`, `get`, `disable` и `archive`. Для создания обязателен `CallOptions.idempotencyKey(...)`, для disable/archive — `CallOptions.ifMatch(...)`. Отсутствующее или некорректное обязательное значение отклоняется до HTTP I/O. Специализированные методы сохраняют остальные immutable-поля `CallOptions`, добавляя только своё body, query или path.

```java
ApiResponse created = sdk.trackingLinks().create(
        new TrackingLinkCreateRequest("https://example.com/article?a=1#part"),
        CallOptions.idempotencyKey("create-link-1"));
String etag = created.etag();
if (etag != null) {
    sdk.trackingLinks().disable(created.data().path("data").path("id").asLong(), CallOptions.ifMatch(etag));
}
```

Destination-строка сериализуется без изменений. SDK не выполняет URL rewriting, сокращение, атрибуцию или валидацию destination. Ссылки неизменяемы, метода update нет.

`trackingAnalytics()` предоставляет `summary`, `timeseries`, `links`, `posts`, `sources` и `geo`. Фильтр — canonical query map с обязательными UTC-датами `from`/`to` и необязательными `link_id`, `post_id`, `network`, `limit`, `cursor`. Ответ остаётся ограниченным по размеру `ApiResponse` с Jackson JSON, поэтому GeoJSON coordinates и nullable aggregates представлены без потерь в серверной форме.

В post create/update передавайте `new PostTrackingRequestOptions(new TrackingSettings(shortenLinks, addSource)).toMap()` как значение `options`. Оба boolean явные; `TrackingSettings.disabled()` возвращает `false`/`false`. SDK не добавляет tracking options в post самостоятельно.

## Streaming медиа

`bodySupplier(...)` открывает новый upload stream для каждой допустимой попытки. `sink(...)` направляет ответ в принадлежащий вызывающему коду `OutputStream`; SDK пишет в него, но не закрывает. JSON-ответы ограничиваются по размеру и преобразуются в Jackson `JsonNode`.

## Publication jobs

`JobWaiter` имеет конечные timeout и poll interval, поддерживает отмену, возвращает успешное terminal-представление и выбрасывает `JobFailedException` для failed/cancelled job. Фоновый poller не создаётся.

## Webhooks

Передавайте в `WebhookVerifier` точные исходные байты запроса, timestamp и подпись `v1=`. Helper проверяет временное окно, HMAC-SHA256, использует constant-time сравнение и может атомарно защититься от replay через `ReplayStore`. `MemoryReplayStore` потокобезопасен в одном процессе; распределённой системе следует передать общее атомарное хранилище.

## Полный API

Все 126 пользовательских операций и scopes перечислены в [справочнике](api-reference.md).


## Проверка расписания, импорт CSV и восстановление публикаций

| Операция | SDK |
| --- | --- |
| Проверка расписания | `sdk.calendar().getCalendarReadiness` |
| Предпросмотр импорта | `sdk.calendar().previewCalendarImport` |
| Запись импорта | `sdk.calendar().commitCalendarImport` |
| Восстановление копии | `sdk.jobs().recoverPostTarget` |

Проверка календаря за ближайшие семь дней показывает конкретные публикации под риском и действие по каждому подключению. Проверяйте состояние и данные восстановления каждой копии в постах с несколькими целями. Успешные и неопределённые отправки исключаются из восстановления.

Для импорта CSV сначала загрузите изображения в медиатеку. Передайте текст CSV и соответствие имён файлов ID загруженных изображений. Проверьте строки предпросмотра и исправьте блокирующие ошибки. Для записи в расписание передайте те же входные данные, `preview_hash` и новый `Idempotency-Key`. Изменившийся предпросмотр требует повторной проверки. Сохраняйте ключ для точного повтора запроса после обрыва связи.

Переподключение выполняется через штатный сценарий авторизации. После восстановления передайте точный `target_id` пропущенной копии. Необязательная версия поста `version` защищает от устаревшего выбора. Для отправки позже укажите будущее `scheduled_at` в формате RFC 3339. Проверяйте статус задания перед тем, как считать копию опубликованной. [Документация REST API](https://vedismm.ru/docs/api).

## Вид фотографий ВКонтакте

Необязательное строковое поле `vk_photo_layout` действует только для обычных записей в сообществах ВКонтакте с 2–10 фотографиями без других медиа. На личных страницах, в историях и других соцсетях действуют собственные правила отображения. По умолчанию для новых записей выбрана карусель (`carousel`). Для сетки укажите `grid`.

Передайте поле рядом с `media_ids` в теле запроса `POST /posts`, `PATCH /posts/{id}`, `POST /posts/constraints` или `POST /plugin-publications/drafts`. Если пропустить поле в PATCH, прежний выбор сохранится. Чтобы вернуться к карусели, передайте `VkPhotoLayout.CAROUSEL`.

Подставьте ID подключения и загруженных фотографий, чтобы проверить ограничения без создания записи.

```java
import java.util.List;
import java.util.Map;
import ru.vedismm.sdk.model.CallOptions;
import ru.vedismm.sdk.model.VkPhotoLayout;

// Inside a method with an initialized SDK
var body = Map.of(
        "account_ids", List.of(42),
        "media_ids", List.of(101, 102),
        "vk_photo_layout", VkPhotoLayout.GRID);
var result = sdk.posts().checkPostConstraints(CallOptions.empty().withJsonBody(body));
```

В ответе API выбранный вид фотографий хранится в `data.options.vk_photo_layout` для записи и в `data.vk_photo_layout` для предварительной проверки плагина. Проверка использует сохранённый выбор.

## История к записи сообщества ВК

Перед созданием черновика передайте `{"account_ids":[42],"content":"Новости","vk_story":true}` в `POST /posts/constraints`. Замените 42 на ID подключения сообщества. Поле `vk_story` верхнего уровня также принимают создание и изменение записи и создание черновика плагина. По умолчанию оно выключено. В PATCH пропуск сохраняет выбор, false отключает историю. Проверьте `options.vk_story` в записи и `vk_story` при предварительной проверке публикации.

После успешной публикации на стене каждого сообщества, в том числе по расписанию, отдельно выходит история со ссылкой на запись. Она использует первое вложение (фото или MP4), без вложений — карточку с началом текста. При ошибке проверьте статус истории отдельно. Повторять публикацию на стене не нужно. Опция недоступна для личных страниц и самостоятельных историй.

Передайте `comments_disabled_for` со значением `["vk","ok"]`, чтобы закрыть комментарии в выбранных сетях. Не добавляйте туда первый комментарий. В карусели ВК задайте по одному кадру на выбранное фото в `vk_photo_crops`, например `[{"media_id":31,"x":0,"y":0,"width":10000,"height":8000}]`. Координаты отсчитываются от левого верхнего угла в десятитысячных долях ширины и высоты исходника. Для сброса любого из списков передайте [] в PATCH.

[Справочник всех 126 методов с параметрами, правами и ответами](https://vedismm.ru/docs/api) включает аналитику записей ВК, мобильную активность, список комментариев, просмотр ветки и ответ.

## Кнопка под фото ВКонтакте

Передайте `"vk_message_button": true` на верхнем уровне запроса проверки или создания черновика. Выберите сообщество с включёнными сообщениями, подключённое через VK ID, и приложите от 1 до 10 фото без видео. Кнопка «Написать сообществу» открывает чат с группой, в которой опубликован пост. В ответе проверьте `options.vk_message_button`, при проверке перед публикацией — `vk_message_button`. В PATCH пропуск поля сохраняет выбор, `false` отключает кнопку. После изменения подтвердите публикацию заново.

## Аудитория

Метод `getAnalyticsAudienceReport` в разделе аналитики вызывает `GET /api/v1/analytics/audience-report?days=30&limit=20&page=1` с правом `analytics:read`. Можно указать `network` и `account_id`. В `data.overview` и `groups` — итоги за сегодня по UTC, в `rows` — аккаунты и последние замеры, в `series` — история за 7, 30 или 90 дней с обеими границами. При `has_more=true` запросите следующую страницу аккаунтов. Не складывайте сводки страниц. `null` означает отсутствие замера. Изменения за 1, 7 и 30 дней учитывают только объекты с замерами на обе даты.

Для пользовательских интеграций выбирайте `/analytics/audience-report`. Маршрут `/mobile/audience` предназначен для сессии мобильного приложения.

<!-- vedismm:begin -->
## Только аналитика одного сообщества ВК

В сессии владельца вызовите `createPersonalToken`. Передайте `vk_account_id` из `listAccounts` и единственное право `analytics:read` в `scopes`. Доступны `getAnalyticsAudienceReport` и `listAnalyticsVkPosts` только для этого подключения. Пропустите `account_id` и `group_id`. Для автопостинга создайте отдельный токен. [Примеры REST](https://vedismm.ru/docs/api#vk-analytics-token)

## Сайт клиента агентства

Попросите владельца включить «Разрешить ChatGPT и API» в разделе «Доступ агентств». В списке клиентов выберите «Токен для сайта». Укажите его как Bearer-токен только на сервере этого сайта. Для каждого клиента используйте отдельную конфигурацию. Проверьте список площадок и начните с черновика. При смене клиента сбросьте сохранённые ID площадок, проектов и постов. После отзыва разрешения остановите очередь и запросите новый токен. Не передавайте ключ в чат или браузер.

## Подключение ВК и доступ к одному сообществу

Для ручного подключения через `startAccountConnection` используйте право `accounts:write`, новый `Idempotency-Key` и тело `{"network":"vk","mode":"manual","credentials":{"access_token":"<ключ сообщества>","community":"club123"}}`. Сервер проверяет владельца ключа и доступ к стене. Без поля `community` сервер определяет адресата по ключу. Для видео используйте VK ID.

Для приложения, которому нужно одно сообщество, создайте отдельный токен ВедиSMM. В `createPersonalToken` передайте `vk_account_id` из `listAccounts`. Это ID подключения ВедиSMM. Пример тела запроса для `createPostDraft` с таким токеном — `{"account_ids":[42],"content":"Черновик"}`. Замените 42 на свой ID. При 403 `community_token_restricted` проверьте адресата и принадлежность файлов этому токену. [Проверка без публикации](https://vedismm.ru/docs/api#vk-community-token)

Лимит кабинета для всех интеграций составляет 120 запросов в минуту и 3000 в час. При HTTP 429 дождитесь срока из `Retry-After`.

## Threads

Если доступно подключение Threads, используйте OAuth. Через `listAccounts` проверьте `token_expires_at` и `recommended_action`. При `reconnect` попросите владельца войти заново. Проверьте результат задания и конкретного адресата. ID контейнера ещё не подтверждает публикацию. Если результат неизвестен, сверьте профиль перед повтором.

## RSS и Atom

Используйте токен владельца. С правом `posts:read` вызовите `POST /api/v1/rss/preview` и покажите примеры, режим, расписание и площадки владельцу. Для изменения передайте ID источника и текущую версию. После подтверждения отправьте те же настройки с одноразовым `preview_token` в течение 15 минут через `POST /api/v1/rss/sources` или `PUT /api/v1/rss/sources/{id}`. Существующие записи пропускаются. Для записи нужны `posts:write`, `posts:publish` и новый Idempotency-Key на каждое действие. Повторяйте тот же запрос с тем же ключом только при сбое связи. Для паузы отправьте JSON с полем `version` в `POST /api/v1/rss/sources/{id}/pause`. При конфликте заново прочитайте настройки и согласуйте изменения.
<!-- vedismm:end -->
