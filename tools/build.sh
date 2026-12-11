#!/usr/bin/env bash
# Builds a signed KlidBoard APK from app/ (apktool project) + modern/ (new Java code).
# Needs: java 17, ANDROID_JAR, D8 (path to d8 or "java -cp r8.jar com.android.tools.r8.D8"),
#        APKTOOL_JAR, BAKSMALI_JAR, ZIPALIGN, APKSIGNER, KS_PASS.
set -euo pipefail
ROOT=$(cd "$(dirname "$0")/.."; pwd)
OUT="$ROOT/build"
rm -rf "$OUT"; mkdir -p "$OUT"
WORK="$OUT/app"
cp -r "$ROOT/app" "$WORK"

SRC_COUNT=$(find "$ROOT/modern/src" -name '*.java' 2>/dev/null | wc -l)
if [ "$SRC_COUNT" -gt 0 ]; then
  echo "== Compiling $SRC_COUNT modern Java sources"
  mkdir -p "$OUT/stubs" "$OUT/classes"
  STUBS=$(find "$ROOT/modern/stubs" -name '*.java' 2>/dev/null || true)
  if [ -n "$STUBS" ]; then
    javac --release 8 -nowarn -encoding UTF-8 -cp "$ANDROID_JAR" -d "$OUT/stubs" $STUBS
  fi
  javac --release 8 -nowarn -encoding UTF-8 -cp "$ANDROID_JAR:$OUT/stubs" -d "$OUT/classes" $(find "$ROOT/modern/src" -name '*.java')
  mkdir -p "$OUT/dex"
  $D8 --release --min-api 21 --lib "$ANDROID_JAR" --classpath "$OUT/stubs" --output "$OUT/dex" $(find "$OUT/classes" -name '*.class')
  java -jar "$BAKSMALI_JAR" d "$OUT/dex/classes.dex" -o "$WORK/smali_classes2"
fi

echo "== apktool build"
java -jar "$APKTOOL_JAR" b $( [ "${DEBUGGABLE:-0}" = "1" ] && echo --debug ) "$WORK" -o "$OUT/unsigned.apk" 2>&1 | grep -v "^I: " || true
test -f "$OUT/unsigned.apk"
"$ZIPALIGN" -p -f 4 "$OUT/unsigned.apk" "$OUT/aligned.apk"
"$APKSIGNER" sign --ks "$ROOT/signing/klidboard.p12" --ks-type PKCS12 --ks-key-alias klidboard \
  --ks-pass env:KS_PASS --key-pass env:KS_PASS --out "$OUT/KlidBoard.apk" "$OUT/aligned.apk"
"$APKSIGNER" verify --print-certs "$OUT/KlidBoard.apk" | head -3
echo "== Done: $OUT/KlidBoard.apk"
