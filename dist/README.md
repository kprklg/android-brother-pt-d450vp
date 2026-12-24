# Архив APK всех версий

В этой папке хранятся APK всех релизов приложения **Brother PT-D450VP** для истории. Официальные релизы и описания изменений — на [странице релизов](https://github.com/kprklg/android-brother-pt-d450vp/releases).

| Релиз | Дата | Файл | Размер, байт | SHA-256 |
|---|---|---|---|---|
| [v0.1.0](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.0) | 2026-11-27 | `BrotherPTD450VP-v0.1.0-debug.apk` | 17 096 860 | `9b63a3c5d3f73f93bcfc999bfda4df13c9870461a9ce9e3aa9999869a706c7ff` |
| [v0.1.1](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.1) | 2026-11-27 | `BrotherPTD450VP-v0.1.1-debug.apk` | 17 096 860 | `6b64978b5286b545e4f01ab8429a66e92d9ab8a7064c987f76e14db16136909c` |
| [v0.1.2](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.2) | 2026-11-27 | — | — | релиз только документации (README), APK не прикладывался |
| [v0.1.3](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.3) | 2026-11-27 | `BrotherPTD450VP-v0.1.3-debug.apk` | 17 096 860 | `6b64978b5286b545e4f01ab8429a66e92d9ab8a7064c987f76e14db16136909c` |
| [v0.1.4](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.4) | 2026-11-27 | `BrotherPTD450VP-v0.1.4-debug.apk` | 17 180 452 | `b82fb54a13c91920f43ed31f3ad1ddcdc01365b7f88d507a04b5df15259b82bc` |
| [v0.1.5](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.1.5) | 2026-11-27 | `BrotherPTD450VP-v0.1.5-debug.apk` | 17 183 982 | `1313f033469d684306df32431e6aacf71582aae903f2be88ec0c6bd23bcb857e` |
| [v0.2.0](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.2.0) | 2026-11-27 | `BrotherPTD450VP-v0.2.0-debug.apk` | 17 084 269 | `d76308d829d455aac665c950ffff1d4f28b84f5dd3cc02a57e573339078b649d` |
| [v0.3.0](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.3.0) | 2026-12-17 | `BrotherPTD450VP-v0.3.0-debug.apk` | 17 100 653 | `7e407c1d00e7a4f12f2dd1903124dfba81b39d1d66c339820be913648af49616` |
| [v0.3.1](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.3.1) | 2026-12-17 | `BrotherPTD450VP-v0.3.1-debug.apk` | 17 100 653 | `83f3516a5556049b08c3f8b9a2cbec86b40201c7d39dfc7701c8652f68df3f98` |
| [v0.3.2](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.3.2) | 2026-12-17 | — | — | релиз только документации (план веб-сервера), APK не прикладывался |
| [v0.3.3](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.3.3) | 2026-12-24 | — | — | релиз только документации (план сервера обновления APK), APK не прикладывался |
| [v0.4.0](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.4.0) | 2026-12-24 | `BrotherPTD450VP-v0.4.0-debug.apk` | 17 100 653 | `aefac66cac4f030fcf75752276d116f073eb9fbf724f388b57c5d9c5e7d59ce5` |
| [v0.4.1](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.4.1) | 2026-12-24 | `BrotherPTD450VP-v0.4.1-debug.apk` | 17 100 649 | `85d4476baf9d4a3a2db53b791c8675b2814029699795dd6b1beb8039aefe0363` |
| [v0.4.2](https://github.com/kprklg/android-brother-pt-d450vp/releases/tag/v0.4.2) | 2026-12-24 | `BrotherPTD450VP-v0.4.2-debug.apk` | 17 100 649 | `81213e90a58afcda0dd6dbdcb43abee05c7a90a19fe53e93ab5bdeb465fcb719` |

## Примечания

- В релизах `v0.1.0`–`v0.1.4` APK на GitHub назывался `app-debug.apk`; в архиве файлы переименованы по единой схеме `BrotherPTD450VP-v<версия>-debug.apk`.
- В `v0.1.0`–`v0.1.5` поле `versionName` приложения оставалось `0.1.0` (`versionCode 1`). Файлы `v0.1.1` и `v0.1.3` побайтно совпадают: в `v0.1.3` добавлен только `AGENTS.md`.
- Проверка контрольных сумм:
  ```bash
  cd dist
  sha256sum -c SHA256SUMS
  ```
- Добавить собранный APK новой версии в архив:
  ```bash
  ./scripts/build-and-test.sh
  ./scripts/archive-apk.sh
  ```
  Скрипт идемпотентно копирует APK в `dist/` и обновляет `dist/SHA256SUMS`; после релиза обновите таблицу в этом файле.
