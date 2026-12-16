#!/usr/bin/env bash
# Runs inside the Android emulator job. Installs the APK, makes it the active keyboard,
# opens every screen, types with the keyboard, and records crashes + screenshots.
set -x
APK="$1"
OUT="${2:-test-output}"
PKG=com.milad.klidboard
mkdir -p "$OUT/shots"
shot() { adb exec-out screencap -p > "$OUT/shots/$1.png" || true; }

adb root >/dev/null 2>&1 && sleep 3 && adb wait-for-device   # google_apis images are rootable -> can open non-exported screens
adb logcat -c
adb install -r -g "$APK" || { echo "INSTALL FAILED"; exit 1; }
for i in $(seq 1 30); do adb shell ime list -a -s | grep -q "$PKG" && break; sleep 2; done
adb shell ime list -a -s
adb shell ime enable $PKG/.KlidBoardMain
adb shell ime set $PKG/.KlidBoardMain
adb shell settings get secure default_input_method > "$OUT/ime.txt"
cat "$OUT/ime.txt"
W=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f1)
H=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f2)
FX=$((W/2)); FY=$((H*48/100))   # "First name" field of the Contacts editor
# a fresh, unscrolled contact editor every time (a resumed one is scrolled or shows "changes not saved")
CPKG=$(adb shell pm resolve-activity --brief -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact | tr -d '\r' | tail -1 | cut -d/ -f1)
open_editor() {
  [ -n "$CPKG" ] && adb shell am force-stop "$CPKG"
  adb shell am start -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact >/dev/null
}

# Every activity of the app
for A in .activities.LMain .customize.Perf .activities.About .activities.Quick .customize.SizeChanger \
         .customize.BackgroundChanger .customize.CustomKeys .customize.KeyOptim .customize.ThemeRe \
         .customize.Vibrator .cb.EditDialog .dialog.VolumeMove .database.WordDBDelete \
         .backup.BackST .backup.ResST .backup.BackSet .backup.ResSet .MSActivity .voice.VoiceApiDownload .modern.CrashLogActivity .modern.ThemePicker .modern.IconPackPicker .modern.BarOrderActivity .modern.FontPicker .modern.QuickFillActivity .modern.BgStudio .modern.QfOrderActivity .modern.AboutActivity; do
  adb shell am start -W -n $PKG/$A
  sleep 3
  shot "act_${A#.}"
  adb shell input keyevent KEYCODE_BACK
  sleep 1
done

# Keyboard on a real text field (Contacts editor)
open_editor
sleep 4
adb shell input tap $FX $FY
sleep 3
shot kb_open
# tap a grid of points over the bottom 40% of the screen (keyboard area)
for y in 0.64 0.72 0.80 0.88 0.95; do
  for x in 0.05 0.15 0.25 0.35 0.45 0.55 0.65 0.75 0.85 0.95; do
    adb shell input tap $(python3 -c "print(int($W*$x), int($H*$y))")
  done
done
shot kb_after_typing
# long presses on bottom row (emoji / language / settings keys usually live there)
for x in 0.08 0.2 0.5 0.8 0.92; do
  adb shell input swipe $(python3 -c "print(int($W*$x), int($H*0.95), int($W*$x), int($H*0.95))") 900
  sleep 1; shot "kb_long_${x}"
  adb shell input keyevent KEYCODE_BACK; sleep 1
  adb shell input tap $FX $FY; sleep 1
done
for X in look bar typing privacy hw new backup; do
  adb shell am start -W -n $PKG/.modern.PrefPage --es page $X
  sleep 3; shot "act_page_$X"; adb shell input keyevent KEYCODE_BACK
done
# random stress on the keyboard
adb shell monkey -p com.android.contacts -p $PKG --pct-syskeys 0 --pct-appswitch 0 --throttle 60 -s 42 800 || true
shot kb_after_monkey

# ---- Theme gallery (needs the debuggable test build) ----
PREFS=shared_prefs/${PKG}_preferences.xml
for T in 1 2 3 4 5 6 7 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36 37 38 39 40 41 42 43 44 45 46 47 48 49 50 51 52 53 54 55 56 57 58 59 60 61 62 63 64 65 66 67 68 69 70 8; do
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml theme=string:$T sbarenable=boolean:true
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
  adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
  adb shell am force-stop $PKG
  adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
  adb shell input keyevent KEYCODE_BACK; sleep 1
  open_editor
  sleep 4
  adb shell input tap $FX $FY
  sleep 4
  shot "theme_$T"
done
# ---- Layout previews (letter order / bottom row) ----
for T in order:2 order:3 order:4 order:5 order:6 order:1 downrow:4 downrow:2 downrow:5 downrow:3 downrow:1; do
  K=${T%%:*}; V=${T##*:}
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml $K=string:$V
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
  adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
  adb shell am force-stop $PKG
  adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
  adb shell input keyevent KEYCODE_BACK; sleep 1
  open_editor
  sleep 4
  adb shell input tap $FX $FY
  sleep 4
  shot "lo_${K}_$V"
done
# ---- Key shapes (km_key_style) + number hints on the top row when the number row is off ----
tb0() { adb shell am broadcast --receiver-foreground -a com.milad.klidboard.TEST -p $PKG --es do "$1" >/dev/null; sleep ${2:-2}; }
px() { python3 -c "print(int($W*$1), int($H*$2))"; }
focus_first() {
  adb shell uiautomator dump /sdcard/u.xml >/dev/null 2>&1
  XY=$(adb shell cat /sdcard/u.xml | python3 -c "
import sys,re
t=sys.stdin.read()
m=re.search(r'text=\"First name\"[^>]*bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]', t)
print('%d %d'%((int(m.group(1))+int(m.group(3)))//2,(int(m.group(2))+int(m.group(4)))//2) if m else '$FX $FY')")
  adb shell input tap $XY
}
n8_run() {
  TH=$1
  tb0 quick 3; shot "n8_${TH}_quick_pills"; tb0 quick:card 2; shot "n8_${TH}_quick_cat"; tb0 close 2
  tb0 tools 2; tb0 tag:tools_page:1 2; shot "n8_${TH}_tools_p2"
  tb0 tools:incognito 2; shot "n8_${TH}_incognito_on"; tb0 tools:incognito 2; tb0 close 2
  tb0 tools:emoji 3; shot "n8_${TH}_es_open"
  tb0 "es:خنده" 2; shot "n8_${TH}_es_fa"; tb0 "es:heart" 2; shot "n8_${TH}_es_en"; tb0 "es:zzzq" 1; shot "n8_${TH}_es_none"
  tb0 tag:emojisearch_back 2; shot "n8_${TH}_es_closed"
  tb0 tools:date 2; shot "n8_${TH}_date"; tb0 close 2
  tb0 tools:fantezi 2; shot "n8_${TH}_fancy"; tb0 close 2
  tb0 tools:style 2; shot "n8_${TH}_style"; tb0 close 2
  adb shell input text "hello"; sleep 1; tb0 tr:open 4; shot "n8_${TH}_tr_live"; tb0 tr:state 1; tb0 tr:close 2
  for i in 1 2 3 4 5 6; do adb shell input keyevent KEYCODE_DEL; done
  # 3.9.0 menu sweep: open every menu / sub-page, close it, and log what is left over the keys
  for M in tools tools:style tools:fantezi tools:erab tools:translate tools:sep tools:date quick quick:card quick:crypto quick:sheba quick:email emoji clip saved tools:emoji; do
    tb0 "$M" 2; tb0 ovl 1
    case "$M" in quick:card|quick:crypto|quick:sheba|clip|saved|emoji) shot "sw_${TH}_${M//:/_}";; esac
    tb0 close 1; tb0 dismiss 1; tb0 tag:emojisearch_back 1; tb0 ovl 1
    echo "after $M" >> "$OUT/sweep_$TH.txt"
  done
  shot "sw_${TH}_end"
  tb0 tstyle:grid 1
  for ST in circle shape soft outline sunset mono squircle; do tb0 qfstyle:$ST 1; tb0 quick 2; shot "qs_${TH}_$ST"; tb0 close 1; done
  tb0 quick:card 2; shot "qs_${TH}_card_grid"; tb0 close 1
  tb0 tstyle:gboard 1
  tb0 "'clipchip:کد تایید شما ۴۸۲۹۱۳ است. klidboard.app/help یا 09121234567'" 2; shot "n8_${TH}_clipchip"
  tb0 tag:clipchip_close 2; shot "n8_${TH}_clipchip_closed"
}
n8_num() {
  # emoji recents tab opened from the number page
  tb0 kb:3 2; shot n8_numpage
  tb0 emoji 3; shot n8_num_emoji
  adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.62) 300; sleep 1; shot n8_num_emoji_scrolled
  adb shell input tap $(px 0.055 0.547); sleep 2; shot n8_num_emoji_recent_tab
  adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.60) 60; adb shell input tap $(px 0.055 0.547); sleep 2; shot n8_fling_recent_tab
  tb0 esbtn 1; shot n8_emoji_to_search_1s; sleep 1; shot n8_emoji_to_search
  tb0 close 2
  tb0 kb:3 2; tb0 clip 3; shot n8_num_cliplist
  adb shell input keyevent KEYCODE_BACK; sleep 1
  tb0 close 2
}
for T in gboard:1 gboard:8 gboard:21 gboard:23 gboard:24 gboard:16 gboard:35 gboard:40 round:8 round:36 flat:2 flat:22 classic:8; do
  S=${T%%:*}; TH=${T##*:}
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml theme=string:$TH sbarenable=boolean:true km_key_style=string:$S hidenumber=boolean:false km_tools_style=string:gboard
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
  adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
  adb shell am force-stop $PKG
  adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
  adb shell input keyevent KEYCODE_BACK; sleep 1
  open_editor
  sleep 4
  adb shell input tap $FX $FY
  sleep 4
  shot "ks_${S}_$TH"
  tb0 keystyle 1
  if [ "$T" = "gboard:8" ] || [ "$T" = "gboard:1" ]; then
    for P in 0 1 2 3; do tb0 kb:$P 2; shot "ks_${S}_${TH}_kb$P"; tb0 keystyle 1; done
    tb0 tools 3; shot "ks_${S}_${TH}_tools"; tb0 tools:translate 3; shot "ks_${S}_${TH}_tools_tr"; tb0 close 2
  fi
  if [ "$T" = "gboard:8" ] || [ "$T" = "gboard:23" ]; then
    adb logcat -c || true
    tb0 qfseed 1
    n8_run $TH
    [ "$T" = "gboard:23" ] && n8_num
    if [ "$T" = "gboard:23" ]; then
      adb shell am start -W -n $PKG/.modern.QuickFillActivity >/dev/null; sleep 3; shot qfa_grid
      adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.3) 300; sleep 1; shot qfa_grid_scrolled
      adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat card --ez auto false >/dev/null; sleep 3; shot qfa_card
      tb0 qfadd:card 2; shot qfa_card_add; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
      tb0 qfaddv:card:6104337812345678 2; shot qfa_card_add_detect; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
      tb0 qfaddv:card:4111111111111111 2; shot qfa_card_add_visa; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
      tb0 qfpick:card 2; shot qfa_pick_card; adb shell input keyevent KEYCODE_BACK; sleep 1
      adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat crypto --ez auto false >/dev/null; sleep 3; shot qfa_crypto
      tb0 qfpick:crypto 2; shot qfa_pick_crypto; adb shell input keyevent KEYCODE_BACK; sleep 1
      adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat sheba --ez auto false >/dev/null; sleep 3; shot qfa_sheba
      adb shell input keyevent KEYCODE_BACK; sleep 1
    fi
    adb logcat -d -s KBTEST > "$OUT/n8_$TH.txt" 2>&1 || true
    adb logcat -d -s KBGEOM > "$OUT/geom_$TH.txt" 2>&1 || true
  fi
done
px() { python3 -c "print(int($W*$1), int($H*$2))"; }
adb logcat -d -s KBTEST | grep "keystyle\|clipchip\|emojisearch\|emoji tab\|tag " > "$OUT/keystyle.txt" || true
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml theme=string:8 km_key_style=string:classic hidenumber=boolean:true km_tools_style=string:grid
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
adb shell am force-stop $PKG
# ---- Smart bar + emoji panel ----
px() { python3 -c "print(int($W*$1), int($H*$2))"; }
adb shell am force-stop $PKG
  adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
adb shell input keyevent KEYCODE_BACK; sleep 1
open_editor
sleep 4; adb shell input tap $FX $FY; sleep 4
shot bar_0
for yy in 0.53 0.555 0.58; do
  adb shell input tap $(px 0.05 $yy); sleep 3; shot "bar_emoji_$yy"
  adb shell input tap $(px 0.30 0.72); sleep 1; shot "bar_emoji_typed_$yy"
  adb shell input swipe $(px 0.20 0.66) $(px 0.20 0.66) 900; sleep 2; shot "bar_emoji_tones_$yy"
  adb shell input keyevent KEYCODE_BACK; sleep 1
  adb shell input tap $FX $FY; sleep 2
done
# recents tab must jump to the recent emoji
adb shell input tap $(px 0.05 0.555); sleep 3
adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.62) 300; sleep 1
adb shell input tap $(px 0.055 0.547); sleep 2; shot "bar_emoji_recent_tab"
# fill >8 recents, type letters (key previews), reopen and tap recent row 1 / row 2
for xx in 0.06 0.18 0.30 0.42 0.54 0.66 0.78 0.90; do adb shell input tap $(px $xx 0.775); sleep 0.4; done
adb shell input tap $(px 0.06 0.84); sleep 0.4; adb shell input tap $(px 0.18 0.84); sleep 0.4
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $FX $FY; sleep 2
for xx in 0.3 0.4 0.5; do adb shell input tap $(px $xx 0.75); sleep 0.3; done
adb shell input tap $(px 0.05 0.555); sleep 3; shot "rec_open"
adb shell dumpsys window windows > "$OUT/windows_emoji.txt" 2>&1 || true
adb shell uiautomator dump /data/local/tmp/u0.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/u0.xml > "$OUT/rec_u0.xml"
adb shell input tap $(px 0.07 0.661); sleep 1; shot "rec_tap_row1"
adb shell uiautomator dump /data/local/tmp/u1.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/u1.xml > "$OUT/rec_u1.xml"
adb shell input tap $(px 0.07 0.725); sleep 1; shot "rec_tap_row2"
adb shell uiautomator dump /data/local/tmp/u2.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/u2.xml > "$OUT/rec_u2.xml"
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $(px 0.21 0.555); sleep 3; shot bar_tools
adb shell uiautomator dump /data/local/tmp/t0.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/t0.xml > "$OUT/tools_u0.xml"
adb shell input tap $(px 0.10 0.66); sleep 2; shot bar_tools_styles
adb shell input tap $(px 0.50 0.70); sleep 2; shot bar_tools_after_style
for xx in 0.05 0.15 0.25 0.35 0.45; do adb shell input tap $(px $xx 0.72); sleep 0.4; done
sleep 1; shot bar_typed_style
adb shell uiautomator dump /data/local/tmp/t1.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/t1.xml > "$OUT/tools_u1.xml"
adb shell input tap $(px 0.21 0.555); sleep 2
adb shell input tap $(px 0.10 0.66); sleep 2
adb shell input tap $(px 0.17 0.70); sleep 1
adb shell input tap $(px 0.21 0.555); sleep 2
adb shell input tap $(px 0.70 0.80); sleep 2; shot bar_tools_edit
tb0 onehandoff 1
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $FX $FY; sleep 2
adb shell input tap $(px 0.47 0.555); sleep 2; shot bar_quick
adb shell input tap $(px 0.47 0.555); sleep 1
adb shell input keyevent KEYCODE_BACK; sleep 1

# ---- Tools menu across themes (deterministic via debug-only broadcast) ----
tb() { adb shell am broadcast --receiver-foreground -a com.milad.klidboard.TEST -p $PKG --es do "$1" >/dev/null; sleep ${2:-2}; }
for T in 1 8 15 21 35 40; do
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml theme=string:$T sbarenable=boolean:true km_app_lang=string:fa
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
  adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
  adb shell am force-stop $PKG
  adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
  adb shell input keyevent KEYCODE_HOME; sleep 1
  adb shell am force-stop com.google.android.contacts; adb shell am force-stop com.android.contacts
  open_editor
  sleep 5; adb shell input tap $FX $FY; sleep 3
  tb tools; shot "tt_${T}_menu"
  for P in erab sep fantezi translate edit; do tb tools:$P 3; shot "tt_${T}_$P"; done
  tb tools 2; shot "tt_${T}_menu_again"
  tb close 2; shot "tt_${T}_closed"
done

# ---- Translate bar (3.6.2): real key taps must type into the bar's own box, «ترجمه» must fire, «جایگذاری» must write ----
TRF=0; TRLOG="$OUT/translate.txt"; : > "$TRLOG"
trlog() { echo "$*" | tee -a "$TRLOG"; }
trfail() { trlog "FAIL: $*"; TRF=1; }
kblog() { adb logcat -d -s KBTEST:I 2>/dev/null; }
trstate() { tb tr:state 0.8; kblog | grep -o "trstate .*" | tail -1; }
trfield() {  # field of the state line: trfield "$ST" box
  python3 -c "
import sys
s=sys.argv[1]; k=sys.argv[2]
s=s[len('trstate '):] if s.startswith('trstate ') else s
for part in s.split('|'):
    if part.startswith(k+'='): print(part[len(k)+1:]); break" "$1" "$2"
}
appfield() {  # text of the app's text fields (uiautomator)
  adb shell uiautomator dump /data/local/tmp/tr.xml >/dev/null 2>&1
  adb exec-out cat /data/local/tmp/tr.xml 2>/dev/null | python3 -c "
import sys,re,html
s=sys.stdin.read()
print(' || '.join(html.unescape(m) for m in re.findall(r'text=\"([^\"]*)\"[^>]*class=\"android.widget.EditText\"',s)))"
}
tapxy() { adb shell input tap $1 $2 </dev/null; sleep ${3:-0.6}; }
adb shell am force-stop $PKG
adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
adb shell input keyevent KEYCODE_HOME; sleep 1
adb shell am force-stop com.google.android.contacts; adb shell am force-stop com.android.contacts
open_editor
sleep 5; adb shell input tap $FX $FY; sleep 3
tb tr:open 2; shot tr_0_open
ST=$(trstate); trlog "open: $ST"
[ "$(trfield "$ST" status)" = "idle" ] || trfail "translate bar did not open ($ST)"
# «ترجمه» with an empty box -> themed message in the bar (real tap on the button)
POS=$(kblog | grep -o "trpos .*" | tail -1); tb tr:pos 0.8; POS=$(kblog | grep -o "trpos .*" | tail -1); trlog "$POS"
read -r _ _ GX GY _ PX PY _ BX BY _ <<< "$POS"
tapxy $GX $GY 1; shot tr_1_empty
ST=$(trstate); trlog "empty go: $ST"
[ "$(trfield "$ST" status)" = "notext" ] || trfail "empty box: no 'type some text first' message ($ST)"
# keys of the keyboard on screen
# NB: every adb call inside a `while read` loop needs </dev/null, or adb eats the rest of the loop's input
# (the first 3.6.2 fix run tapped only the first letter for that reason)
# (retried: the dump is taken on the IME's main thread and may come before the keyboard is laid out)
for i in 1 2 3; do
  tb keys 1.2
  kblog | grep -o "KBTEST *: keys.*\|key|.*" | awk '/: keys /{n=NR; delete a; c=0} /^key\|/{a[++c]=$0} END{for(i=1;i<=c;i++) print a[i]}' > /tmp/keys.txt
  trlog "$(kblog | grep -o "keys [0-9n].*" | tail -1)"
  [ -s /tmp/keys.txt ] && break
  sleep 1
done
BY=$BY python3 - > /tmp/plan.txt <<'PY'
keys={}
codes={}
for l in open('/tmp/keys.txt',encoding='utf-8'):
    p=l.rstrip('\n').split('|')
    if len(p)<5: continue
    _,code,label,x,y=p[:5]
    keys[label]=(x,y); codes[code]=(x,y)
word=None
for w in ('سلام','hello'):
    if all(ch in keys for ch in w): word=w; break
if word is None:
    for w in ('salam',):
        if all(ch.upper() in keys for ch in w): word=w; keys.update({ch:keys[ch.upper()] for ch in w})
# the keys must sit below the translate bar (not covered by it): every key centre lower than the box
import os
by=int(os.environ.get('BY','0') or 0)
if keys and by and min(int(y) for x,y in keys.values())<=by:
    print('COVERED', min(int(y) for x,y in keys.values()), by)
print('WORD', word or '-')
for ch in (word or ''): print('TAP', *keys[ch])
print('DEL', *(codes.get('-5') or ('-','-')))
print('SPACE', *(codes.get('32') or codes.get('-117') or ('-','-')))  # Klid's space key is code -117
PY
cat /tmp/plan.txt | tee -a "$TRLOG"
WORD=$(awk '$1=="WORD"{print $2}' /tmp/plan.txt)
read -r _ DX DY <<< "$(grep '^DEL' /tmp/plan.txt)"
read -r _ SX SY <<< "$(grep '^SPACE' /tmp/plan.txt)"
grep -q '^COVERED' /tmp/plan.txt && trfail "keyboard keys lie under the translate bar ($(grep '^COVERED' /tmp/plan.txt))"
if [ "$WORD" = "-" ] || [ -z "$WORD" ]; then
  trfail "no letter keys found on the keyboard"
else
  [ "$WORD" = "hello" ] && tb tr:langs:auto:fa 0.3 || tb tr:langs:auto:en 0.3
  grep '^TAP' /tmp/plan.txt | while read -r _ X Y; do adb shell input tap $X $Y </dev/null; sleep 0.5; done
  sleep 1; shot tr_2_typed
  ST=$(trstate); trlog "typed: $ST"
  BOX=$(trfield "$ST" box)
  [ "${BOX,,}" = "${WORD,,}" ] || trfail "typed '$WORD' with key taps, box shows '$BOX'"
  [ "$(trfield "$ST" status)" = "notext" ] && trfail "the 'type some text first' message stayed after typing"
  if [ "$DX" != "-" ]; then
    tapxy $DX $DY 1
    ST=$(trstate); BOX=$(trfield "$ST" box); trlog "after delete: $BOX"
    [ "${BOX,,}" = "${WORD:0:${#WORD}-1}" ] || [ "${BOX,,}" = "$(echo ${WORD:0:${#WORD}-1} | tr A-Z a-z)" ] || trfail "backspace: box shows '$BOX'"
    grep '^TAP' /tmp/plan.txt | tail -1 | while read -r _ X Y; do adb shell input tap $X $Y </dev/null; sleep 0.8; done
  else
    trfail "no delete key found"
  fi
  if [ "$SX" != "-" ]; then
    tapxy $SX $SY 1
    ST=$(trstate); BOX=$(trfield "$ST" box); trlog "after space: '$BOX'"
    [ "${BOX: -1}" = " " ] || trfail "space did not reach the box ('$BOX')"
    [ "$DX" != "-" ] && tapxy $DX $DY 1
  fi
  FIELD=$(appfield); trlog "app field while typing: $FIELD"
  case "$FIELD" in *"$WORD"*) trfail "letters went into the app field too ($FIELD)";; esac
  # «ترجمه» (real tap) -> loading -> result or a Persian error
  tapxy $GX $GY 0.3
  ST=$(trstate); trlog "right after go: $ST"
  for i in $(seq 1 25); do
    ST=$(trstate); S=$(trfield "$ST" status)
    [ "$S" = "ok" ] || [ "$S" = "error" ] && break
    sleep 1
  done
  trlog "translate: $ST"
  adb logcat -d -s KBTR:* >> "$TRLOG" 2>/dev/null
  S=$(trfield "$ST" status); RES=$(trfield "$ST" result)
  shot tr_3_result
  if [ "$S" = "ok" ]; then
    [ -n "$RES" ] || trfail "empty translation"
    trlog "RESULT_OK '$WORD' -> '$RES'"
    tapxy $PX $PY 2; shot tr_4_pasted
    FIELD=$(appfield); trlog "app field after paste: $FIELD"
    case "$FIELD" in *"${RES:0:3}"*) ;; *) trfail "«جایگذاری» did not write '$RES' into the app ($FIELD)";; esac
    ST=$(trstate); trlog "after paste: $ST"
    case "$ST" in *closed*) ;; *) trfail "bar still open after paste";; esac
    # reopening picks up the field's text (selected in the box)
    tb tr:open 2; ST=$(trstate); trlog "reopen: $ST"; shot tr_5_reopen
    [ -n "$(trfield "$ST" box)" ] || trfail "field text was not picked up on reopen"
    tb tr:close 1
  elif [ "$S" = "error" ]; then
    trlog "WARN: request fired but no translation service answered on CI ($RES)"
  else
    trfail "«ترجمه» did not start a request ($ST)"
  fi
fi
tb tr:close 1
trlog "TRANSLATE_FAIL=$TRF"

# ---- English UI (km_app_lang=en) ----
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml km_app_lang=string:en
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
adb shell am force-stop $PKG
adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
mkdir -p "$OUT/en"
for A in .customize.Perf .modern.AboutActivity .modern.QuickFillActivity .modern.ThemePicker .modern.BgStudio .modern.FontPicker .modern.BarOrderActivity .activities.LMain .activities.Quick .customize.SizeChanger .modern.CrashLogActivity; do
  adb shell am start -W -n $PKG/$A
  sleep 3
  shot "act_${A#.}_en"
  adb shell uiautomator dump /data/local/tmp/en.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/en.xml > "$OUT/en/act_${A#.}.xml"
  adb shell input keyevent KEYCODE_BACK
  sleep 1
done
for X in look bar typing privacy hw new backup; do
  adb shell am start -W -n $PKG/.modern.PrefPage --es page $X
  sleep 3; shot "act_page_${X}_en"
  adb shell uiautomator dump /data/local/tmp/en.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/en.xml > "$OUT/en/page_$X.xml"
  adb shell input keyevent KEYCODE_BACK
done
# language row -> picker dialog (3.12: on the Appearance page)
adb shell am start -W -n $PKG/.modern.PrefPage --es page look; sleep 3
adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.1) 300; sleep 1; adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.1) 300; sleep 1
adb shell uiautomator dump /data/local/tmp/en.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/en.xml > /tmp/perf_en.xml
LB=$(python3 -c "
import re;s=open('/tmp/perf_en.xml',encoding='utf-8').read()
m=re.search(r'text=\"App language\"[^>]*bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]',s)
print((int(m.group(1))+int(m.group(3)))//2,(int(m.group(2))+int(m.group(4)))//2) if m else print('')" 2>/dev/null)
if [ -n "$LB" ]; then adb shell input tap $LB; sleep 2; shot act_lang_picker_en; adb shell input keyevent KEYCODE_BACK; sleep 1; fi
adb shell input keyevent KEYCODE_BACK; sleep 1
# keyboard panels in English
open_editor
sleep 4; adb shell input tap $FX $FY; sleep 3
adb shell input tap $(px 0.21 0.555); sleep 3; shot bar_tools_en
adb shell uiautomator dump /data/local/tmp/en.xml >/dev/null 2>&1; adb shell cat /data/local/tmp/en.xml > "$OUT/en/tools.xml"
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $FX $FY; sleep 2
adb shell input tap $(px 0.47 0.555); sleep 2; shot bar_quick_en
adb shell input keyevent KEYCODE_BACK; sleep 1

# ---- README screenshots: English UI + English layout, theme 8, Gboard keys -> shots rd_* ----
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml km_app_lang=string:en theme=string:8 km_key_style=string:gboard hidenumber=boolean:false km_tools_style=string:gboard
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
adb shell am force-stop $PKG
adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
kb_up() {  # open the contact editor until the keyboard is really on screen
  for t in 1 2 3 4; do
    adb shell input keyevent KEYCODE_HOME; sleep 1
    adb shell am force-stop com.google.android.contacts; adb shell am force-stop com.android.contacts
    open_editor; sleep 5; adb shell input tap $FX $FY; sleep 4
    adb shell dumpsys input_method | grep -q "mInputShown=true" && return 0
    adb shell input tap $FX $FY; sleep 3
    adb shell dumpsys input_method | grep -q "mInputShown=true" && return 0
  done
}
kb_up
tb0 kb:1 2; shot rd_keyboard
tb0 emoji 3; shot rd_emoji; tb0 close 2
kb_up; tb0 kb:1 2
tb0 tools 3; shot rd_tools; tb0 close 2
tb0 quick 3; shot rd_quick; tb0 quick:card 3; shot rd_bank_badges; tb0 close 2
tb0 tools:emoji 3; tb0 "es:heart" 2; shot rd_emoji_search; tb0 tag:emojisearch_back 2
adb shell input text "hello"; sleep 1; tb0 tr:open 5; shot rd_translate; tb0 tr:close 2
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat card --ez auto false >/dev/null; sleep 3
tb0 qfaddv:card:6104337812345678 2; shot rd_card_detect; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.ThemePicker >/dev/null; sleep 3; shot rd_themes; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3; shot rd_settings; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.PrefPage --es page look >/dev/null; sleep 3; shot rd_look; adb shell input keyevent KEYCODE_BACK; sleep 1

# ---- App lock (3.10): gate on every screen, wrong tries, wait, keyboard Quick Info per category, pattern, password ----
LK="$OUT/lock.txt"; : > "$LK"
lkstate() { adb logcat -c; tb0 lockstate 1; adb logcat -d -s KBTEST:I | grep -o "lockstate.*" | tail -1 | tee -a "$LK"; }
node_xy() {  # node_xy <attr> <value> -> "x y" centre of the first matching node
  adb shell uiautomator dump /data/local/tmp/lk.xml >/dev/null 2>&1
  adb exec-out cat /data/local/tmp/lk.xml 2>/dev/null | python3 -c "
import sys,re
s=sys.stdin.read(); a,v=sys.argv[1],sys.argv[2]
for m in re.finditer(r'<node [^>]*>',s):
    n=m.group(0)
    if (a+'=\"'+v+'\"') in n:
        b=re.search(r'bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]\"',n)
        if b: print((int(b.group(1))+int(b.group(3)))//2,(int(b.group(2))+int(b.group(4)))//2); break" "$1" "$2"
}
node_box() {
  adb shell uiautomator dump /data/local/tmp/lk.xml >/dev/null 2>&1
  adb exec-out cat /data/local/tmp/lk.xml 2>/dev/null | python3 -c "
import sys,re
s=sys.stdin.read(); v=sys.argv[1]
for m in re.finditer(r'<node [^>]*>',s):
    n=m.group(0)
    if ('content-desc=\"'+v+'\"') in n:
        b=re.search(r'bounds=\"\[(\d+),(\d+)\]\[(\d+),(\d+)\]\"',n)
        if b: print(*b.groups()); break" "$1"
}
pin() {  # pin 1234 -> taps the digits and OK on the lock screen
  for d in $(echo "$1" | grep -o .); do XY=$(node_xy content-desc "$d"); [ -n "$XY" ] && adb shell input tap $XY; sleep 0.3; done
  XY=$(node_xy content-desc ok); [ -n "$XY" ] && adb shell input tap $XY; sleep 2
}
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml km_app_lang=string:fa theme=string:8
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null
adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'mkdir -p shared_prefs; cat > $PREFS'"
adb shell am force-stop $PKG
adb shell ime enable $PKG/.KlidBoardMain >/dev/null; adb shell ime set $PKG/.KlidBoardMain >/dev/null
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3; shot lk_0_perf_before
tb0 lockshots 1; tb0 lockset:pin:1234 1; tb0 lockopt:app:true 1; tb0 lockcat:password:true 1; tb0 lockcat:email:true 1; lkstate
adb shell input keyevent KEYCODE_HOME; sleep 1
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3; shot lk_1_gate; lkstate
pin 9999; shot lk_2_wrong; lkstate
pin 1234; shot lk_3_open; lkstate
adb shell am start -W -n $PKG/.modern.LockSettings >/dev/null; sleep 3; shot lk_4_settings
adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.25) 300; sleep 1; shot lk_5_settings_scrolled
adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.25) 300; sleep 1; shot lk_6_settings_end
adb shell input keyevent KEYCODE_HOME; sleep 2
adb shell am start -W -n $PKG/.modern.QuickFillActivity >/dev/null; sleep 3; shot lk_7_regate_qfa; lkstate
adb shell input keyevent KEYCODE_BACK; sleep 2; shot lk_8_after_back; lkstate
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3
for t in 1 2 3 4 5; do pin 0000; done; shot lk_9_wait; lkstate
sleep 31; shot lk_10_wait_over; pin 1234; lkstate
adb shell input keyevent KEYCODE_HOME; sleep 1
# keyboard: email + password locked, others free
kb_up
tb0 quick 3; shot lk_11_kb_menu
tb0 quick:card 3; shot lk_12_kb_card_free; lkstate
tb0 close 2; tb0 quick 2; tb0 quick:password 4; shot lk_13_kb_ask; lkstate
pin 1234; sleep 2; adb shell dumpsys input_method | grep -q "mInputShown=true" || { adb shell input tap $FX $FY; sleep 2; }; sleep 1; shot lk_14_kb_after_unlock; lkstate
# 3.10.1 bug: unlocking Quick Info on the keyboard must not open the app
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3; shot lk_14c_app_still_locked; lkstate
adb shell input keyevent KEYCODE_BACK; sleep 2; shot lk_14d_app_cancel; lkstate
adb shell input tap $FX $FY; sleep 2; tb0 quick:password 4; pin 1234; sleep 2; adb shell dumpsys input_method | grep -q "mInputShown=true" || { adb shell input tap $FX $FY; sleep 2; }; sleep 1; shot lk_14e_kb_unlocked_again; lkstate
# 3.10.1 bug: hide the keyboard with the unlocked category open, come back -> must ask again
adb shell input keyevent KEYCODE_BACK; sleep 2; shot lk_14a_hidden; lkstate
adb shell input tap $FX $FY; sleep 2; tb0 quick:password 4; shot lk_14b_reopen_asks; lkstate
adb shell input keyevent KEYCODE_BACK; sleep 2
adb shell dumpsys input_method | grep -q "mInputShown=true" || { adb shell input tap $FX $FY; sleep 2; }
tb0 close 2; sleep 1; lkstate
tb0 quick 2; tb0 quick:email 4; shot lk_15_kb_ask_again; lkstate
adb shell input keyevent KEYCODE_BACK; sleep 3; shot lk_16_kb_cancelled; lkstate
tb0 close 1
# whole Quick info locked
tb0 lockopt:qi_all:true 1; adb shell input tap $FX $FY; sleep 2; tb0 quick 4; shot lk_17_kb_all_ask; lkstate
adb shell input keyevent KEYCODE_BACK; sleep 2
tb0 lockopt:qi_all:false 1
# pattern
adb shell input keyevent KEYCODE_HOME; sleep 1
tb0 lockset:pattern:0,1,2,5,8 1
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 3; shot lk_18_pattern
B=$(node_box pattern)
if [ -n "$B" ]; then
  set -- $B; X0=$1; Y0=$2; X1=$3; Y1=$4
  P() { echo $(( X0 + (X1-X0)*(1+2*($1%3))/6 )) $(( Y0 + (Y1-Y0)*(1+2*($1/3))/6 )); }
  adb shell input motionevent DOWN $(P 0); for d in 1 2 5 8; do sleep 0.15; adb shell input motionevent MOVE $(P $d); done; adb shell input motionevent UP $(P 8)
  sleep 3; shot lk_19_pattern_after; lkstate
fi
# password
adb shell input keyevent KEYCODE_HOME; sleep 1
tb0 lockset:password:abcd 1
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 4; shot lk_20_password
adb shell input text abcd; sleep 1; adb shell input keyevent KEYCODE_ENTER; sleep 3; shot lk_21_password_after; lkstate
tb0 lockoff 1; lkstate
adb shell input keyevent KEYCODE_HOME; sleep 1

# ---- Quick Info icons (3.10): mail providers, apps, symbols, search, crop from a photo ----
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 2; tb0 qfseed 1
for C in email password crypto address; do
  adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat $C --ez auto false >/dev/null; sleep 3; shot ic_list_$C
done
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat email --ez auto false >/dev/null; sleep 2
tb0 qfpick:email 3; shot ic_pick_email; tb0 qfkind:app 2; shot ic_pick_email_apps; tb0 qfkind:sym 2; shot ic_pick_email_sym
tb0 "qfsearch:bin" 2; shot ic_pick_search_bin; tb0 "qfsearch:خانه" 2; shot ic_pick_search_home
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat crypto --ez auto false >/dev/null; sleep 2
tb0 qfpick:crypto 3; shot ic_pick_crypto; adb shell input swipe $(px 0.5 0.75) $(px 0.5 0.3) 200; sleep 1; shot ic_pick_crypto_scrolled
tb0 qfkind:ex 2; shot ic_pick_crypto_ex; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat address --ez auto false >/dev/null; sleep 2
tb0 qfpick:address 3; shot ic_pick_address; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat phone --ez auto false >/dev/null; sleep 2
tb0 qfpick:phone 3; shot ic_pick_phone; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 cropdemo 4; shot ic_crop_0
adb shell input swipe $(px 0.5 0.45) $(px 0.35 0.3) 500; sleep 1; shot ic_crop_moved
OK=$(node_xy text "تأیید"); [ -n "$OK" ] && adb shell input tap $OK; sleep 2
adb logcat -c; tb0 iconfiles 1; adb logcat -d -s KBTEST:I | grep -o "iconfiles.*" | tee -a "$LK"
adb shell input keyevent KEYCODE_HOME; sleep 1
kb_up
tb0 quick:email 3; shot ic_kb_email; tb0 quick:password 3; shot ic_kb_password; tb0 quick:crypto 3; shot ic_kb_crypto; tb0 quick:address 3; shot ic_kb_address; tb0 close 1
adb shell input keyevent KEYCODE_HOME; sleep 1

# ---- 3.11: help page, sticky add, edit mode + pins, national ID, operators, extra smart bar buttons ----
V311="$OUT/v311.txt"; adb logcat -c
adb shell am start -W -n $PKG/.modern.HelpActivity >/dev/null; sleep 3; shot v311_help
adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.25) 300; sleep 1; shot v311_help_2
adb shell am start -W -n $PKG/.activities.LMain >/dev/null; sleep 3; shot v311_main_logo
tb0 qfseed 1; tb0 qfnat 1; tb0 qfotp 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat otp --ez auto false >/dev/null; sleep 3; shot v311_otp_list
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat password --ez auto false >/dev/null; sleep 3; shot v311_pw_list
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat email --ez auto false >/dev/null; sleep 3; shot v311_email_pinned
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat email --ez auto false --ez edit true >/dev/null; sleep 3; shot v311_email_edit
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat phone --ez auto false >/dev/null; sleep 3; shot v311_phone_ops
tb0 qfpick:phone 3; shot v311_pick_ops; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat national --ez auto false >/dev/null; sleep 3; shot v311_national
tb0 "qfaddv:national:0013542419" 2; shot v311_national_add; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.QuickFillActivity --es cat password --ez auto false >/dev/null; sleep 2
tb0 qfpick:password 3; tb0 qfkind:app 2; adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.3) 200; sleep 1; shot v311_pick_apps_more; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input keyevent KEYCODE_HOME; sleep 1
tb0 barx:undo,redo,calc,digits,qr,selword,delword,zwnj,translate,hide 1
kb_up
tb0 quick 3; shot v311_kb_pins; tb0 quick:national 3; shot v311_kb_national; tb0 quick:otp 3; shot v311_kb_otp; tb0 close 1; tb0 quick:phone 3; shot v311_kb_phone; tb0 close 1
adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2; shot v311_bar_extra
tb0 "type:۱۲×۳+۵" 1; tb0 barrun:calc 1; tb0 fieldtext 1; shot v311_calc
tb0 barrun:selword 1; sleep 1; shot v311_selword; tb0 barrun:delword 1; tb0 fieldtext 1
tb0 shortcut 1; shot v311_shortcut; tb0 shortcutapply 1; tb0 fieldtext 1
for IP in e u j l d m b h n c; do tb0 "pref:km_icon_pack=$IP" 1; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2; shot v311_ip_$IP; done
# 3.12 icon colours: keyboard colour, one swatch, rainbow on a mono pack
for IC in "r:kb" "r:rainbow" "c:#FFE5487F" "e:#FF14A39A" "j:#FFF0A43A"; do P=${IC%%:*}; C=${IC#*:}; tb0 "pref:km_icon_pack=$P" 1; tb0 "pref:km_icon_color=$C" 1; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2; shot "v312_ic_${P}_$(echo $C | tr -d '#')"; done
tb0 "pref:km_icon_pack=r" 1; tb0 "pref:km_icon_color=auto" 1
# 3.12 fixed-size panels over the keyboard
tb0 tools 2; shot v312_tools_grid; tb0 close 2
tb0 quick 2; shot v312_quick_grid; tb0 close 2
for S in circle minimal outline list compact; do tb0 "pref:km_tools_style=$S" 1; tb0 tools 2; shot v312_ts_${S}_tools; tb0 close 1; tb0 quick 2; shot v312_ts_${S}_quick; tb0 close 1; done
tb0 "pref:km_tools_style=grid" 1
for QS in tonal gradient glass ring duotone neon plain; do tb0 "pref:km_qi_icon_style=$QS" 1; tb0 quick 2; shot v312_qs_$QS; tb0 close 1; done
tb0 "pref:km_qi_icon_style=squircle" 1
# ---- 3.14: voice page, clipboard page, Finglish + translate extras ----
adb shell pm grant $PKG android.permission.RECORD_AUDIO 2>/dev/null || true
tb0 voicecmd 1
tb0 voice 3; shot v314_voice; tb0 voicestate 1
tb0 "voicefinal:سلام_خوبی_علامت_سوال" 1; tb0 "voicefinal:شکلک_خنده" 1; tb0 fieldtext 1; tb0 voicestate 1; shot v314_voice_typed
tb0 "voicefinal:پاک_کن" 1; tb0 fieldtext 1; tb0 voiceclose 1
tb0 clipseed 3; tb0 clip 2; shot v314_clip; tb0 clipstate 1; tb0 clipf:link 1; shot v314_clip_links; tb0 clipf:pin 1; shot v314_clip_pins; tb0 clip 1
tb0 tools 2; shot v314_tools; tb0 close 1
tb0 tools:finglish 2; tb0 "typeu:salam_chetori_mamnoon" 4; shot v314_finglish; tb0 close 1
adb shell am start -W -n $PKG/.modern.TextActionActivity -a android.intent.action.PROCESS_TEXT -t text/plain --es android.intent.extra.PROCESS_TEXT "'Good morning, how are you?'" >/dev/null; sleep 6; shot v314_sel_tr; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.modern.TextActionFinglish -a android.intent.action.PROCESS_TEXT -t text/plain --es android.intent.extra.PROCESS_TEXT "'salam chetori, mamnoon'" >/dev/null; sleep 6; shot v314_sel_fng; adb shell input keyevent KEYCODE_BACK; sleep 1
# ---- 3.15: English words inside Finglish, voice buttons, clipboard filters/edit, old dialogs redrawn ----
tb0 "fngwords:salam_chetori_job_man_meeting_dooset_daram_phone_to_khoobi" 1
adb shell input tap $FX $FY; sleep 2
tb0 tools:finglish 2; tb0 "typeu:salam_chetori_job" 6; shot v315_finglish_job; tb0 close 1
tb0 voice 3; shot v315_voice; tb0 voiceclose 1
tb0 clip 2; shot v315_clip_filters; tb0 cliplong 1; shot v315_clip_actions; tb0 dismiss 1
tb0 legacyclip 2; shot v315_legacy_clip; tb0 dismiss 1
# 3.16: translate open → long-press 0 popup → clipboard → close: the keys must still take touches
tb0 tr:open 2; tb0 popup0 2; shot v316_popup0; tb0 popupflag 1; tb0 legacyclip 2; tb0 popupflag 1; shot v316_legacy_over_tr; tb0 tag:clip:close 1; tb0 tr:close 1
tb0 fieldtext 1; tb0 tapfirst 2; tb0 fieldtext 1; tb0 popupflag 1; shot v316_keys_alive
tb0 popup0 2; tb0 legacyclip 2; tb0 tag:clip:close 1; tb0 tapfirst 2; tb0 fieldtext 1; tb0 popupflag 1
# ---- 3.17: authenticator (Quick Info «احراز هویت», app page, transfer codes, scanner) ----
adb shell pm grant $PKG android.permission.CAMERA 2>/dev/null || true
tb0 lockshots 1; tb0 authclear 1; tb0 quick:otp 2; shot v317_kb_auth_empty; tb0 close 1
tb0 authseed 1; tb0 authcheck 3; tb0 authstate 1
tb0 quick:otp 2; shot v317_kb_auth; tb0 authstate 1; tb0 fieldtext 1; tb0 tag:qi_auth:1 2; tb0 fieldtext 1
tb0 tools:auth 2; shot v317_kb_auth_tool; tb0 close 1
tb0 authopen 4; shot v317_auth_list
adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.3) 300; sleep 1; shot v317_auth_list_2
tb0 authdo:hide 1; shot v317_auth_hidden; tb0 authdo:hide 1
tb0 authdo:key 2; shot v317_auth_key; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 authdo:export 2; shot v317_auth_export; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 authdo:settings 2; shot v317_auth_settings; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 authdo:transfer 2; shot v317_auth_transfer; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 authdo:import 3; shot v317_auth_import; tb0 authstate 1
tb0 authscan 5; shot v317_auth_scan; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 uimode:dark 1; tb0 authopen 4; shot v317_auth_dark; tb0 uimode:light 1
adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -f 0x10008000 -n $PKG/.customize.Perf >/dev/null; sleep 3; shot v317_perf
adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $FX $FY; sleep 2
adb logcat -d -s KBTEST:I | grep -E "authseed|authcheck|authstate|fieldtext|authscan" > "$OUT/v317.txt" || true
# ---- 3.18: clipboard rows / cards + choose-to-delete, saved texts without the keys drawn underneath ----
tb0 clipseed 3; tb0 clip 2; shot v318_clip_rows; tb0 kbvis 1
tb0 tag:clip:layout 2; shot v318_clip_grid; tb0 tag:clip:layout 2
tb0 tag:clip:clear 2; tb0 tag:clip:item 1; shot v318_clip_select; tb0 tag:clip:selall 1; shot v318_clip_selall; tb0 tag:clip:selall 1
tb0 tag:clip:item 1; tb0 clipstate 1; tb0 tag:clip:seldel 2; tb0 clipstate 1; shot v318_clip_deleted; tb0 tag:clip:close 1; tb0 kbvis 1
tb0 saved 3; tb0 kbvis 1; shot v318_saved; adb shell input swipe $(px 0.35 0.9) $(px 0.35 0.72) 200; sleep 1; shot v318_saved_scroll; tb0 tag:saved:close 1; tb0 kbvis 1
tb0 tapfirst 2; tb0 fieldtext 1
adb shell am start -W -n $PKG/.modern.TextActionActivity -a android.intent.action.PROCESS_TEXT -t text/plain --es android.intent.extra.PROCESS_TEXT "delete" >/dev/null; sleep 6; shot v318_sel_word; adb shell input keyevent KEYCODE_BACK; sleep 1
tb0 uimode:dark 1; adb shell am start -W -n $PKG/.modern.TextActionActivity -a android.intent.action.PROCESS_TEXT -t text/plain --es android.intent.extra.PROCESS_TEXT "'Good morning, how are you today?'" >/dev/null; sleep 6; shot v318_sel_dark; adb shell input keyevent KEYCODE_BACK; sleep 1; tb0 uimode:light 1
adb shell input tap $FX $FY; sleep 2
adb logcat -d -s KBTEST:I | grep -E "kbvis|clipstate|tag clip|fieldtext" > "$OUT/v318.txt" || true
tb0 "qrshare:https://github.com/Miladx79/KlidBoard" 5; shot v315_qr_share; adb shell input keyevent KEYCODE_BACK; sleep 2; adb shell input tap $FX $FY; sleep 2
adb shell am start -W -n $PKG/.dialog.VolumeMove >/dev/null; sleep 3; shot v315_volume; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.cb.EditDialog --es text "'Meeting moved to Thursday'" >/dev/null; sleep 4; shot v315_clip_edit; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell am start -W -n $PKG/.cb.EditDialog --ei number 1 >/dev/null; sleep 4; shot v315_clip_edit_n; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input keyevent KEYCODE_BACK; sleep 1
adb shell input tap $FX $FY; sleep 2
tb0 "type: 2026/12/13" 1; tb0 barrun:digits 1; tb0 fieldtext 1
tb0 "type: https://github.com/Miladx79/KlidBoard" 1; tb0 barrun:qr 2; shot v311_qr; tb0 close 1
tb0 emoji 3; shot v312_emoji_tabs; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2
tb0 barx: 1
# ---- 3.11: bottom row editor (widths + order) ----
tb0 brstate 1; shot v311_br_before
tb0 "brset:space=60,enter=160,sym=130;order=enter,sym,lang,left,space,right,dot" 1
adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2; tb0 brstate 1; shot v311_br_after
tb0 kb:1 2; shot v311_br_after_en; tb0 kb:0 1
tb0 "brset:shift=150,del=150" 1; adb shell input keyevent KEYCODE_BACK; sleep 1; adb shell input tap $FX $FY; sleep 2; shot v311_br_row4
adb logcat -d -s KBTEST:I | grep -E "qfnat|qfotp|barrun|fieldtext|shortcut|brstate" > "$V311" || true
adb logcat -d -s KBTEST:I KBQR:W KBTR:W KBCLIP:W | grep -E "fngwords|legacyclip|qrstate|cliplong|KBQR|finglish|popup0|popupflag|tapfirst|fieldtext|KBCLIP" > "$OUT/v315.txt" || true
adb shell input keyevent KEYCODE_HOME; sleep 1
# ---- 3.12: plain white background colour must keep the keys readable ----
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml bg_type_e=int:3 bg_colorcount=int:1 bg_color_var_0=int:-1 bg_change=boolean:true
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null; adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'cat > $PREFS'"; adb shell am force-stop $PKG
adb shell am start -W -n $PKG/.modern.BgStudio >/dev/null; sleep 3; adb shell input tap $(px 0.5 0.14); sleep 3; shot v312_bg_white
adb shell input keyevent KEYCODE_BACK; sleep 1
adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml bg_type_e=int:0 bg_change=boolean:true
adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null; adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'cat > $PREFS'"; adb shell am force-stop $PKG
# ---- 3.12: Mi Cloner style pages, night and day ----
for M in dark light; do
  tb0 uimode:$M 1
  for X in look bar typing privacy new hw; do adb shell am start -W -f 0x10008000 -n $PKG/.modern.PrefPage --es page $X >/dev/null; sleep 3; shot v312_${M}_page_$X; done
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.IconPackPicker >/dev/null; sleep 3; shot v312_${M}_iconpack
  adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.15) 300; sleep 1; shot v312_${M}_iconpack_2
done
for M in dark light; do
  tb0 uimode:$M 1
  adb shell am start -W -f 0x10008000 -n $PKG/.customize.Perf >/dev/null; sleep 3; shot v311_g_${M}_perf
  adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.25) 300; sleep 1; shot v311_g_${M}_perf_2
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.BottomRowActivity >/dev/null; sleep 3; shot v311_g_${M}_bottomrow
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.PrefPage --es page look >/dev/null; sleep 3; shot v311_g_${M}_look
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.ThemePicker >/dev/null; sleep 3; shot v311_g_${M}_themes
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.QuickFillActivity >/dev/null; sleep 3; shot v311_g_${M}_qf
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.LockSettings >/dev/null; sleep 3; shot v311_g_${M}_lock
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.ShortcutsActivity >/dev/null; sleep 3; shot v311_g_${M}_shortcuts
  adb exec-out run-as $PKG cat $PREFS > /tmp/cur.xml 2>/dev/null || true
  python3 tools/ci/setpref.py /tmp/cur.xml /tmp/new.xml man_size=boolean:true man_gap=boolean:true
  adb push /tmp/new.xml /data/local/tmp/kp.xml >/dev/null; adb shell "cat /data/local/tmp/kp.xml | run-as $PKG sh -c 'cat > $PREFS'"; adb shell am force-stop $PKG
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.SizeActivity >/dev/null; sleep 3; shot v311_g_${M}_size
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.KeysActivity >/dev/null; sleep 3; shot v311_g_${M}_keys
  adb shell am start -W -f 0x10008000 -n $PKG/.modern.VibrateActivity >/dev/null; sleep 3; shot v311_g_${M}_vib
  adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.2) 300; sleep 1; adb shell am start -W -f 0x10008000 -n $PKG/.modern.ThemePicker >/dev/null; sleep 2; adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.2) 300; sleep 1; shot v311_g_${M}_themes_2
done
tb0 uimode:dark 1; tb0 brset:reset 1
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 2
adb shell input keyevent KEYCODE_HOME; sleep 1

adb exec-out run-as $PKG cat $PREFS > "$OUT/prefs_after.xml" 2>/dev/null || true
adb exec-out run-as $PKG cat files/last_crash.txt > "$OUT/last_crash.txt" 2>/dev/null || true

adb logcat -d > "$OUT/logcat_full.txt"
grep -n -A40 "FATAL EXCEPTION\|ANR in $PKG\|Process: $PKG" "$OUT/logcat_full.txt" > "$OUT/crashes.txt" || true
adb shell dumpsys package $PKG | grep -i "targetSdk\|versionName" > "$OUT/pkg.txt" || true
echo "==== CRASH SUMMARY ===="
grep -c "FATAL EXCEPTION" "$OUT/logcat_full.txt" || true
grep -A12 "FATAL EXCEPTION" "$OUT/logcat_full.txt" | head -300 || true
echo "==== TRANSLATE ===="; cat "$OUT/translate.txt" 2>/dev/null
# the translate checks (typing into the bar's box, request fired, paste) fail the job
exit ${TRF:-0}
