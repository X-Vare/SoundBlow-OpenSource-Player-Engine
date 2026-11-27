# SoundBlow Player — исходники для проверки

Отдельный плеер для сайтов и Android-проектов. Для воспроизведения **не требуется** XID, API X-Vare, сервер SoundBlow или сетевой аккаунт. Подключаемые разработчиком аудиофайлы могут быть локальными или предоставляться его проектом. В готовых веб- и Android-виджетах есть нижний колонтитул `Powered by SoundBlow`.

## Содержимое

- `player/` — автономное веб-ядро и Web Component `<soundblow-player>`.
- `android-player/` — самостоятельный Android library-модуль (Kotlin + Media3), исходники библиотеки.
- `tests/` — проверки логики веб-движка.

## Веб

Пример встраивания при раздаче проекта по HTTP(S):

```html
<soundblow-player></soundblow-player>
<script type="module">
  import './player/player.js';
  document.querySelector('soundblow-player').tracks = [
    {src: '/audio/track.mp3', title: 'Название', artist: 'Исполнитель', art: '/covers/track.jpg'}
  ];
</script>
```

Доступ к ядру: `element.engine`. Методы: `setQueue`, `add`, `remove`, `play`, `pause`, `toggle`, `stop`, `next`, `previous`, `seek`, `jumpTo`, `setVolume`, `setSpeed`, `setShuffle`, `setRepeat('off'|'all'|'one')`, `setEqualizer` (10 значений −12…12 дБ), `setCrossfade` (0…12 секунд), `destroy`. События на движке: `change`, `trackchange`, `queuechange`, `error`, `queueend` и события воспроизведения. Для локальных файлов виджет создаёт временные object URL; вызвать `element.destroy()` при окончательном удалении виджета.

Поддержка форматов зависит от браузера. Для Web Audio и эквалайзера аудиофайлы с другого домена должны отдаваться с подходящим CORS; защищённые источники надо подключать собственным разрешённым URL. Движок не извлекает музыку с YouTube/SoundCloud и не включает социальные функции, подписки и облако SoundBlow. Функции кроссфейда и EQ требуют браузерного Web Audio API.

## Android

Откройте `android-player` как отдельный Gradle-проект или подключите этот каталог как Android library module. Для сборки нужны Android SDK 34, JDK 17+, доступ к Google Maven и Maven Central:

```sh
cd android-player
./gradlew assembleDebug
```

В Android-приложении создайте `SoundBlowEngine(context)` и передайте треки в `setQueue(...)`; вызовы делайте на главном потоке. Готовый `SoundBlowPlayerView` подключается через `view.bind(engine)`. По завершении вызовите `engine.release()`. Доступны очередь, Media3 Player, предыдущий/следующий, скорость, перемешивание, повтор, громкость и кроссфейд 0–12 с. Android-эквалайзер подключается отдельно к аудиосессии устройства (`attachEqualizer(audioSessionId)`): количество полос и эффект зависят от устройства, а работа эффекта во время перехода между двумя деками требует проверки на телефоне. Для фонового воспроизведения и системных медиакнопок интегратор должен добавить собственный MediaSessionService.


## Ограничения первой версии

Это отдельные исходники движка и минимальные встраиваемые виджеты, а не полная копия приложения SoundBlow. Поиск в сервисах, импорт плейлистов из SoundBlow, текст песен, аккаунты, облако, медиатека, социальные функции, нормализация громкости и системная интеграция воспроизведения здесь не реализованы. Android-кроссфейд адаптирован из существующего кода SoundBlow и собран, но полноценной проверки звука, Bluetooth, аудиофокуса и работы в фоне на телефоне пока не было. Веб-кроссфейд и эквалайзер требуют дополнительной проверки на разных браузерах и источниках.



## Проверка

`npm test` — тесты веб-движка.

## Лицензия

GNU General Public License v3.0, см. LICENSE. Готовые виджеты содержат колонтитул Powered by SoundBlow.
