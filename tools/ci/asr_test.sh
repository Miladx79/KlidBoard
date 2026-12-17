#!/usr/bin/env bash
# 3.19 (asr): emulator test of the offline speech engine – the native library loads, a model is installed (pushed and
# downloaded in the app), Persian test clips are recognised, and the new pages / the voice panel are captured.
set -x
APK="$1"
OUT="${2:-test-output}"
PKG=com.milad.klidboard
mkdir -p "$OUT/shots"
shot() { adb exec-out screencap -p > "$OUT/shots/$1.png" || true; }
tb() { adb shell am broadcast --receiver-foreground -a com.milad.klidboard.TEST -p $PKG --es do "$1" >/dev/null; sleep ${2:-2}; }

adb root >/dev/null 2>&1 && sleep 3 && adb wait-for-device
adb logcat -c
adb install -r -g "$APK" || { echo "INSTALL FAILED"; exit 1; }
for i in $(seq 1 30); do adb shell ime list -a -s | grep -q "$PKG" && break; sleep 2; done
adb shell ime enable $PKG/.KlidBoardMain
adb shell ime set $PKG/.KlidBoardMain
adb shell pm grant $PKG android.permission.RECORD_AUDIO || true
W=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f1)
H=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f2)
px() { python3 -c "print(int($W*$1), int($H*$2))"; }

# the app registers its test hook when it starts
adb shell am start -W -n $PKG/.modern.AsrActivity >/dev/null; sleep 4
shot asr_page_empty
tb asrstate 2

# models: the official Persian model + helpers pushed by hand (fast), then a real in-app download of another one
M=https://raw.githubusercontent.com/dkaraush/tinyasr/fe093cb214523821999dc66caca0a5ba0d87c07e/models
mkdir -p /tmp/asr && cd /tmp/asr
for f in fa.tzf silero_vad.onnx tinylid.bin tinypar.tpar; do curl -sL "$M/$f.gz" | gunzip > $f; ls -la $f; done
cd - >/dev/null
for f in fa.tzf silero_vad.onnx tinylid.bin tinypar.tpar; do adb push /tmp/asr/$f /data/local/tmp/$f >/dev/null; adb shell chmod 644 /data/local/tmp/$f; done
adb shell "run-as $PKG mkdir -p files/asr"
for f in fa.tzf silero_vad.onnx tinylid.bin tinypar.tpar; do adb shell "run-as $PKG cp /data/local/tmp/$f files/asr/$f"; done
adb shell "run-as $PKG ls -la files/asr"
adb push tools/ci/asr/all.raw /data/local/tmp/all.raw >/dev/null; adb push tools/ci/asr/cv7.raw /data/local/tmp/cv7.raw >/dev/null
adb shell chmod 644 /data/local/tmp/all.raw /data/local/tmp/cv7.raw
adb shell am force-stop $PKG
adb shell am start -W -n $PKG/.modern.AsrActivity >/dev/null; sleep 4
tb asrstate 2
shot asr_page_fa

# recognition of the test clips (file pass)
tb "asrfile:/data/local/tmp/cv7.raw" 25
tb "asrfile:/data/local/tmp/all.raw|fa" 40
adb shell am start -W -n $PKG/.modern.TranscribeActivity --es testpath /data/local/tmp/all.raw >/dev/null; sleep 45
shot asr_transcribe
adb shell input keyevent KEYCODE_BACK; sleep 1

# a real download inside the app (Persian + English, 30 MB)
tb "asrdl:en-fa" 5
adb shell am start -W -n $PKG/.modern.AsrActivity >/dev/null; sleep 3; shot asr_page_downloading
for i in $(seq 1 40); do adb logcat -d -s KBTEST:I | grep -q "asrdl en-fa done" && break; sleep 3; done
adb shell am force-stop $PKG; adb shell am start -W -n $PKG/.modern.AsrActivity >/dev/null; sleep 4
shot asr_page_two
tb asrstate 2
# auto-detect between the two models on the clips
tb "asrfile:/data/local/tmp/cv7.raw" 30

# the pages, scrolled, light and dark
for M in light dark; do
  tb uimode:$M 1
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.AsrActivity >/dev/null; sleep 3; shot asr_${M}_1
  for k in 2 3 4 5 6; do adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.2) 300; sleep 1; shot asr_${M}_$k; done
done
tb uimode:light 1
adb shell am start -W -f 0x10008000 -n $PKG/.modern.PrefPage --es page typing >/dev/null; sleep 3; shot asr_typing_page

# the keyboard's voice page (emulator mic = silence) in a text field (force-stop made Android fall back to Gboard)
adb shell ime enable $PKG/.KlidBoardMain; adb shell ime set $PKG/.KlidBoardMain; sleep 2
adb shell settings get secure default_input_method
CPKG=$(adb shell pm resolve-activity --brief -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact | tr -d '\r' | tail -1 | cut -d/ -f1)
[ -n "$CPKG" ] && adb shell am force-stop "$CPKG"
adb shell am start -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact >/dev/null; sleep 4
adb shell input tap $((W/2)) $((H*48/100)); sleep 3
tb "type: salam" 2; shot asr_kb
tb voice 6; shot asr_voice_panel
tb tag:voice:mic 4; tb voicestate 1; shot asr_voice_listening
tb tag:voice:mic 4; tb voicestate 1
tb voicestate 1
sleep 8; tb voicestate 1; shot asr_voice_after
tb "'asrclean:غدد لنفاوی من ورم کردهاند و کتابها رو اِ آوردم, باشه?'" 1
tb voiceclose 1
adb shell input keyevent KEYCODE_HOME; sleep 1

adb logcat -d > "$OUT/logcat_full.txt"
adb logcat -d -s KMASR:* KBTEST:I | grep -E "KMASR|asr|voicestate" > "$OUT/asr.txt" || true
grep -n -A40 "FATAL EXCEPTION\|Process: $PKG" "$OUT/logcat_full.txt" > "$OUT/crashes.txt" || true
grep -n "libkelkasr\|UnsatisfiedLink\|SIGSEGV\|SIGILL\|Fatal signal" "$OUT/logcat_full.txt" >> "$OUT/crashes.txt" || true
echo "==== ASR ===="; cat "$OUT/asr.txt"
echo "==== CRASHES ===="; grep -c "FATAL EXCEPTION\|Fatal signal" "$OUT/logcat_full.txt" || true
exit 0
