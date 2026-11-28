#!/bin/sh
# Minimal bootstrap for GitHub Actions: download Gradle distribution and run it.
set -eu
VER=8.9
DIST="$HOME/.gradle/dengdong-gradle-$VER"
if [ ! -x "$DIST/bin/gradle" ]; then
  mkdir -p "$DIST"
  TMP="$(mktemp -d)"
  curl -fsSL "https://services.gradle.org/distributions/gradle-$VER-bin.zip" -o "$TMP/g.zip"
  unzip -q "$TMP/g.zip" -d "$TMP"
  rm -rf "$DIST"
  mv "$TMP/gradle-$VER" "$DIST"
  rm -rf "$TMP"
fi
exec "$DIST/bin/gradle" "$@"
