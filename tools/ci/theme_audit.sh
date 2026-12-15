#!/usr/bin/env bash
# Contrast audit on the emulator (debuggable test build only).
#   theme_audit.sh APK OUT SHARD NSHARDS      -> keyboard surfaces for themes T with T % NSHARDS == SHARD
#   theme_audit.sh APK OUT settings           -> settings screens, dialogs and sheets in light and dark mode
# Every surface is opened through the TestHook broadcast, then "audit:<name>" makes the app measure the
# WCAG contrast of every text / icon / key label in every window it owns (ContrastProbe) and write
# files/audit/<theme>/<name>__*.json + .jpg. Results are pulled into OUT/raw.
set -x
APK="$1"; OUT="${2:-audit-output}"; SHARD="${3:-0}"; NSH="${4:-1}"
PKG=com.milad.klidboard
mkdir -p "$OUT/raw" "$OUT/shots"
: > "$OUT/timeouts.txt"
adb root >/dev/null 2>&1 && sleep 3 && adb wait-for-device
adb shell settings put global hidden_api_policy 1
adb shell settings put global hidden_api_policy_p_apps 1
adb shell settings put global hidden_api_policy_pre_p_apps 1
adb install -r -g "$APK" || { echo "INSTALL FAILED"; exit 1; }
for i in $(seq 1 30); do adb shell ime list -a -s | grep -q "$PKG" && break; sleep 2; done
adb shell ime enable $PKG/.KlidBoardMain
adb shell ime set $PKG/.KlidBoardMain
W=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f1)
H=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f2)
FX=$((W/2)); FY=$((H*48/100))
PREFS=shared_prefs/${PKG}_preferences.xml
px() { python3 -c "print(int($W*$1), int($H*$2))"; }
tb() { adb shell am broadcast --receiver-foreground -a com.milad.klidboard.TEST -p $PKG --es do "$1" >/dev/null; sleep ${2:-1.5}; }
LOG="$OUT/logcat_all.txt"
adb logcat -c; adb logcat -v time > "$LOG" 2>/dev/null </dev/null & LOGPID=$!
# the app logs "audit <name> done" (KBTEST) once the files are written; wait until that line appears once more
waitdone() {  # theme name [tries] [count-before]
  for i in $(seq 1 ${3:-40}); do
    [ "$(grep -c "KBTEST.*audit $2 done" "$LOG")" -gt "${4:-0}" ] && return 0
    sleep 0.5
  done
  echo "TIMEOUT theme=$1 surface=$2" >> "$OUT/timeouts.txt"
}
aud() {
  local t0=$(date +%s.%N) n=$(grep -c "KBTEST.*audit $1 done" "$LOG")
  tb "audit:$1" 0.3; waitdone "$T" "$1" 40 "$n"
  echo "$T $1 $(python3 -c "print(round($(date +%s.%N)-$t0,1))")" >> "$OUT/timing.txt"
}
setprefs() {
  # The running keyboard keeps its preferences in memory and writes them back (apply) – so it must not be
  # running while the file is replaced: take it off as input method (no rebind) and stop it first.
  adb shell ime disable $PKG/.KlidBoardMain >/dev/null 2>&1
  adb shell am force-stop $PKG; sleep 0.5
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml "$@"
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
  adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
}
# taps the first text field of the screen (uiautomator), falls back to the middle of the screen
focus_field() {
  adb shell uiautomator dump /data/local/tmp/ui.xml >/dev/null 2>&1
  local P=$(adb exec-out cat /data/local/tmp/ui.xml 2>/dev/null | python3 -c "
import sys,re
s=sys.stdin.read()
m=re.search(r'class=\"android.widget.EditText\"[^>]*?bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]\"',s)
print('%d %d'%((int(m[1])+int(m[3]))//2,(int(m[2])+int(m[4]))//2) if m else '')")
  if [ -n "$P" ]; then adb shell input tap $P; else adb shell input tap $FX $FY; fi
}
shown() { adb shell dumpsys input_method | grep -q "mInputShown=true"; }
open_kb() {
  for TRY in 1 2 3; do
    adb shell am force-stop $PKG
    adb shell ime enable $PKG/.KlidBoardMain >/dev/null; sleep 0.5; adb shell ime set $PKG/.KlidBoardMain >/dev/null; sleep 0.5
    # Gboard right after boot sometimes wins the "ime set" race: take every other keyboard off and make Klid the default
    for M in $(adb shell ime list -s | tr -d '\r' | grep -v "^$PKG/"); do adb shell ime disable "$M" >/dev/null 2>&1; done
    adb shell settings put secure default_input_method $PKG/.KlidBoardMain
    [ $TRY -gt 1 ] && { adb shell ime set $PKG/.KlidBoardMain >/dev/null; sleep 2; }
    adb shell input keyevent KEYCODE_HOME; sleep 1
    adb shell am force-stop com.google.android.contacts; adb shell am force-stop com.android.contacts
    adb shell am start -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact
    sleep 5; focus_field; sleep 3
    shown || { focus_field; sleep 3; }
    # Klid Board has to be the keyboard on screen (right after "ime set" the system sometimes keeps the old one)
    adb shell dumpsys input_method | grep -q "mCurMethodId=$PKG/.KlidBoardMain" && return 0
    echo "open_kb retry $TRY for $T" >> "$OUT/timeouts.txt"
  done
}
shot() { adb shell screencap -p /data/local/tmp/s.png; adb pull /data/local/tmp/s.png "$OUT/shots/t${T}_$1.png" >/dev/null; }
pull() {
  adb exec-out run-as $PKG tar cf - files/audit/$1 2>/dev/null | tar xf - -C "$OUT/raw" 2>/dev/null || true
}

if [ "$SHARD" = "settings" ]; then
  T=8
  setprefs km_app_lang=string:fa
  adb shell am force-stop $PKG
  for MODE in no yes; do
    adb shell cmd uimode night $MODE; sleep 2
    for A in .customize.Perf .modern.ThemePicker .modern.IconPackPicker .modern.BarOrderActivity .modern.FontPicker \
             .modern.QuickFillActivity .modern.BgStudio .modern.QfOrderActivity .modern.AboutActivity .modern.CrashLogActivity \
             .activities.LMain .activities.About .activities.Quick .customize.SizeChanger .customize.CustomKeys .customize.KeyOptim \
             .customize.Vibrator .database.WordDBDelete; do
      adb shell am start -W -n $PKG/$A >/dev/null; sleep 3
      aud "act_${A##*.}_$MODE"
      adb shell screencap -p /data/local/tmp/s.png; adb pull /data/local/tmp/s.png "$OUT/shots/act_${A##*.}_$MODE.png" >/dev/null
      adb shell input keyevent KEYCODE_BACK; sleep 1
    done
    for X in look bar typing hw new backup; do
      adb shell am start -W -n $PKG/.modern.PrefPage --es page $X >/dev/null; sleep 3
      aud "act_page_${X}_$MODE"
      if [ "$X" = "look" ]; then tb sheet 2; aud "act_sheet_$MODE"; adb shell input keyevent KEYCODE_BACK; sleep 1; fi
      adb shell input keyevent KEYCODE_BACK; sleep 1
    done
    adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat email >/dev/null; sleep 3
    aud "act_qf_cat_$MODE"
    tb qfadd:email 2; aud "act_qf_add_$MODE"
    adb shell screencap -p /data/local/tmp/s.png; adb pull /data/local/tmp/s.png "$OUT/shots/act_qf_add_$MODE.png" >/dev/null
    adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
    # English UI, a few screens
    if [ "$MODE" = "yes" ]; then
      setprefs km_app_lang=string:en; adb shell am force-stop $PKG
      for A in .customize.Perf .modern.QuickFillActivity; do
        adb shell am start -W -n $PKG/$A >/dev/null; sleep 3; aud "act_${A##*.}_en_$MODE"; adb shell input keyevent KEYCODE_BACK; sleep 1
      done
      setprefs km_app_lang=string:fa; adb shell am force-stop $PKG
    fi
  done
  adb shell cmd uimode night no
  pull 8
else
  surfaces() {
    open_kb
    adb shell input tap $(px 0.30 0.80); sleep 0.4; adb shell input tap $(px 0.40 0.80); sleep 1.5
    tb seed 1
    aud main
    shot main
    tb preview 1; aud preview; tb dismiss 1
    tb longpress 1.5; aud longpress; tb dismiss 1
    tb emoji 3; aud emoji; tb emojitab:9 1.5; aud emoji_text; tb dismiss 2
    tb clip 2; aud clip; shot clip; tb dismiss 1
    tb saved 2; aud saved; shot saved; tb dismiss 1
    tb tools 1.5; aud tools
    adb shell screencap -p /data/local/tmp/s.png; adb pull /data/local/tmp/s.png "$OUT/shots/t${T}_tools.png" >/dev/null
    for P in style fantezi erab translate sep edit; do
      tb tools:$P 1.2
      if [ $P = translate ]; then
        # 3.6.2 translate bar above the keys (box + message after an empty/real request), then its language picker
        tb tr:go 1.5; aud tools_translate; shot tools_translate
        tb tr:pick:to 1.2; aud tools_translate_pick; shot tools_translate_pick; tb tr:close 0.8
      else
        aud tools_$P
      fi
    done
    adb shell screencap -p /data/local/tmp/s.png; adb pull /data/local/tmp/s.png "$OUT/shots/t${T}_tools_edit.png" >/dev/null
    tb close 1
    tb quick 1.5; aud quick; tb quick:email 1.2; aud quick_cat; tb quick:card 1.2; aud quick_card; shot quick_card; tb dismiss 1
    tb onehand:1 1.5; aud onehand; tb onehand:0 1
    N=$(grep -c "KBTEST.*audit kbpages_end done" "$LOG"); tb auditpages 1; waitdone "$T" kbpages_end 120 "$N"
    pull $T
  }
  if [ "$SHARD" = "custom" ]; then
    # short keys (key height 20% instead of 50%, clean prefs): every panel must still be exactly the keyboard's
    # height, the translate page switches to its side-by-side layout. (Rotating the emulator to landscape did not
    # take effect on the CI image, so the user key-height setting is what changes the keyboard height here.)
    T=shortkeys; setprefs theme=string:8 km_app_lang=string:fa km_audit_tag=string:$T man_size=boolean:true size_p=int:20; surfaces
    setprefs man_size=boolean:false size_p=int:50
    # user backgrounds: gradient light->dark, a busy striped photo, a pale colour on a dark theme
    python3 tools/ci/make_photo.py /tmp/photo.png
    adb push /tmp/photo.png /data/local/tmp/photo.png >/dev/null
    adb shell "cat /data/local/tmp/photo.png | run-as $PKG sh -c 'mkdir -p files; cat > files/keyboard_background'"
    BGP=/data/data/$PKG/files/keyboard_background
    T=bgGradient; setprefs theme=string:8 km_app_lang=string:fa km_audit_tag=string:$T bg_type_e=int:3 bg_colorcount=int:2 bg_color_var_0=int:-1 bg_color_var_1=int:-16777216 bg_color_e=int:0 bg_liner_e=int:1; surfaces
    T=bgPhoto; setprefs theme=string:17 km_audit_tag=string:$T bg_type_e=int:2 bg_path=string:$BGP; surfaces
    T=bgPaleOnDark; setprefs theme=string:16 km_audit_tag=string:$T bg_type_e=int:3 bg_colorcount=int:1 bg_color_var_0=int:-1060 bg_color_e=int:0 bg_liner_e=int:0; surfaces
    T=bgPhotoLight; setprefs theme=string:15 km_audit_tag=string:$T bg_type_e=int:2 bg_path=string:$BGP km_icon_pack=string:p; surfaces
  else
    for T in $(seq 1 40) $(seq 59 70); do
      [ $((T % NSH)) -eq "$SHARD" ] || continue
      setprefs theme=string:$T km_app_lang=string:fa
      surfaces
    done
  fi
fi
kill $LOGPID 2>/dev/null || true
grep -n -A30 "FATAL EXCEPTION" "$LOG" > "$OUT/crashes.txt" || true
adb exec-out run-as $PKG cat files/last_crash.txt > "$OUT/last_crash.txt" 2>/dev/null || true
exit 0
