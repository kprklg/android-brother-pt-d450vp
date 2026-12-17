#!/usr/bin/env bash
set -euo pipefail

# Idempotent archiving of a debug APK into dist/ with canonical name and checksums.
REPO_ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
cd "$REPO_ROOT"

APK_SRC="${1:-app/build/outputs/apk/debug/app-debug.apk}"
VERSION="${2:-$(sed -n 's/.*versionName = "\(.*\)"/\1/p' app/build.gradle.kts | head -1)}"

if [ -z "$VERSION" ]; then
  echo "ERROR: Could not determine versionName from app/build.gradle.kts (pass it as second argument)." >&2
  exit 1
fi
if [ ! -f "$APK_SRC" ]; then
  echo "ERROR: APK not found: $APK_SRC" >&2
  exit 1
fi

mkdir -p dist
DEST="dist/BrotherPTD450VP-v${VERSION}-debug.apk"
cp -f "$APK_SRC" "$DEST"
chmod 644 "$DEST"

(
  cd dist
  find . -maxdepth 1 -type f -name 'BrotherPTD450VP-v*-debug.apk' -printf '%f\n' \
    | sort -V \
    | xargs -r sha256sum > SHA256SUMS
)

echo "Archived $APK_SRC -> $DEST"
echo "Updated dist/SHA256SUMS:"
cat dist/SHA256SUMS
