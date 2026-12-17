# Шаг 4. Работа с Git, git-crypt, выгрузкой сессий и релизами

## 1. Шифрование чувствительных данных (`git-crypt`)

Репозиторий `kprklg/android-brother-pt-d450vp` является **публичным**, поэтому все секреты и выгрузки сессий **обязательно** шифруются через `git-crypt` до попадания в коммит.

Правила в `.gitattributes`:
```gitattributes
group_vars/all/secrets.yml filter=git-crypt diff=git-crypt
group_vars/**/secrets.yml filter=git-crypt diff=git-crypt
session/*.json filter=git-crypt diff=git-crypt
session/**/*.json filter=git-crypt diff=git-crypt
*.secret filter=git-crypt diff=git-crypt
*.key filter=git-crypt diff=git-crypt
```

### Где хранится ключ `git-crypt`
Симметричный ключ вынесен **вне репозитория**:
```text
/home/android-brother-pt-d450vp/.keys/android-brother-pt-d450vp.git-crypt.key
```
Права доступа: `0600`, владелец `android-brother-pt-d450vp`.

> **Важно:** сохраните резервную копию этого ключа в надёжном месте (менеджер паролей / зашифрованный носитель). Без ключа невозможно расшифровать `group_vars/all/secrets.yml` и `session/*.json` после клонирования.

### Расшифровка после `git clone`
```bash
git clone https://github.com/kprklg/android-brother-pt-d450vp.git
cd android-brother-pt-d450vp
git-crypt unlock /путь/к/android-brother-pt-d450vp.git-crypt.key
```

### Обязательная проверка перед `git push`
```bash
git-crypt status -e
```
В выводе должны быть отмечены как `encrypted:` файлы `group_vars/all/secrets.yml` и все `session/*.json`. Также `git-crypt status -f` не должен показывать ни одного предупреждения о незашифрованных файлах.

## 2. Выгрузка сессии OpenCode

Перед каждым релизом или завершением этапа выгружаем текущую сессию в `session/<SESSION_ID>.json` через идемпотентный скрипт:

```bash
./scripts/export-session.sh
```

Скрипт проверяет правила `.gitattributes`, экспортирует сессию командой `opencode session export` и проверяет `git-crypt status -e`.

## 3. Выпуск релизов и тегов

Каждый значимый этап фиксируется:
1. Обновлением `CHANGELOG.md`, `TASKS.md` и соответствующего раздела в `docs/`.
2. Выгрузкой сессии в `session/` (зашифровано `git-crypt`).
3. Сборкой и проверкой юнит-тестов: `./scripts/build-and-test.sh`.
4. Архивированием APK: `./scripts/archive-apk.sh` — копирует `app/build/outputs/apk/debug/app-debug.apk` в `dist/BrotherPTD450VP-v<версия>-debug.apk` и пересобирает `dist/SHA256SUMS`; таблицу в `dist/README.md` нужно дополнить новой строкой.
5. Аннотированным тегом `git tag -a vX.Y.Z -m "..."` и публикацией GitHub Release с прикреплённым APK через `gh release create`.

## 4. Архив APK в репозитории (`dist/`)

Все версии APK хранятся в репозитории в папке `dist/`:
- `BrotherPTD450VP-v<версия>-debug.apk` — APK каждого релиза (v0.1.0–v0.3.1 и далее);
- `SHA256SUMS` — контрольные суммы, проверяются командой `cd dist && sha256sum -c SHA256SUMS`;
- `README.md` — таблица версий с датами, размерами, хешами и ссылками на GitHub Releases.

В `.gitignore` правило `*.apk` сохранено для сборочных артефактов, а для архива добавлено исключение `!dist/*.apk`. GitHub Releases остаются официальной точкой публикации, а `dist/` даёт полную историю версий прямо в git. В `dist/README.md` отмечено, что релиз `v0.1.2` был только документационным и APK не содержал, а в старых релизах `v0.1.0`–`v0.1.4` ассет на GitHub назывался `app-debug.apk`.
