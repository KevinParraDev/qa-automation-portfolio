#!/usr/bin/env bash
# Descarga el APK oficial de Sauce Labs My Demo App (Android) desde los releases de GitHub.
set -euo pipefail

VERSION="2.3.0"
APK="mda-${VERSION}-27.apk"
URL="https://github.com/saucelabs/my-demo-app-android/releases/download/${VERSION}/${APK}"
DIR="$(cd "$(dirname "$0")/.." && pwd)/apps"

mkdir -p "$DIR"
if [ -f "$DIR/$APK" ]; then
  echo "La app ya existe en $DIR/$APK"
  exit 0
fi

echo "Descargando $URL ..."
curl -fL "$URL" -o "$DIR/$APK"
echo "Listo: $DIR/$APK"
