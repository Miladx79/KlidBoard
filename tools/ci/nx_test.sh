#!/usr/bin/env bash
# 3.20: emulator test of «کلیدبورد نو» (NxIme, Klid Board's own keyboard): real taps on keys read from the view,
# Persian / English typing + suggestions, gestures, every page, panels on it, every theme and key style, settings page.
set -x
APK="$1"
OUT="${2:-nx-output}"
PKG=com.milad.klidboard
IME=$PKG/.KlidBoardMain
mkdir -p "$OUT/shots"
shot() { adb exec-out screencap -p > "$OUT/shots/$1.png" || true; }
tb() { adb shell am broadcast --receiver-foreground -a com.milad.klidboard.TEST -p $PKG --es do "$1" >/dev/null; sleep ${2:-1}; }
st() { tb nxstate 1; adb logcat -d -s KBTEST:I | grep "nxstate" | tail -1 | sed 's/.*nxstate //' ; }

adb root >/dev/null 2>&1 && sleep 3 && adb wait-for-device
# no "… isn't responding" dialogs from a slow emulator over our screens
adb shell settings put global hide_error_dialogs 1
adb shell settings put secure anr_show_background 0
sleep 15
adb shell input keyevent KEYCODE_HOME
adb logcat -c
adb install -r -g "$APK" || { echo "INSTALL FAILED"; exit 1; }
for i in $(seq 1 30); do adb shell ime list -a -s | grep -q "KlidBoardMain" && break; sleep 2; done
adb shell ime list -a -s
adb shell ime enable $IME
adb shell ime set $IME
adb shell settings get secure default_input_method
W=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f1)
H=$(adb shell wm size | grep -o '[0-9]*x[0-9]*' | tail -1 | cut -dx -f2)
px() { python3 -c "print(int($W*$1), int($H*$2))"; }

# the app's home (categories like the old settings), then every keyboard settings page
adb shell am start -W -n $PKG/.customize.Perf >/dev/null; sleep 4
shot nx_home
adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.25) 350; sleep 1; shot nx_home_2
adb shell am start -W -n $PKG/.modern.NxActivity >/dev/null; sleep 4
shot nx_page_1
for k in 2 3 4; do adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.25) 350; sleep 1; shot nx_page_$k; done
for pg in custom size keys bar typing sound features; do
  adb shell am start -W -n $PKG/.modern.NxActivity --es page $pg >/dev/null; sleep 3; shot nx_set_$pg
  adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.25) 350; sleep 1; shot nx_set_${pg}_2
  if [ $pg = typing ] || [ $pg = keys ] || [ $pg = features ]; then
    for k in 3 4; do adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.25) 350; sleep 1; shot nx_set_${pg}_$k; done
  fi
  if [ $pg = custom ]; then
    tb nxpat 3; shot nx_patterns_1
    for k in 2 3 4; do adb shell input swipe $(px 0.5 0.8) $(px 0.5 0.3) 350; sleep 1; shot nx_patterns_$k; done
    tb nxpatclose 1
  fi
done
adb shell am start -W -n $PKG/.modern.SavedTextsActivity >/dev/null; sleep 3; shot nx_saved_texts
adb shell input keyevent KEYCODE_BACK; sleep 1

# a plain text field: the contacts editor's name field
open_field() {
  CPKG=$(adb shell pm resolve-activity --brief -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact | tr -d '\r' | tail -1 | cut -d/ -f1)
  [ -n "$CPKG" ] && adb shell am force-stop "$CPKG"
  adb shell am start -a android.intent.action.INSERT -t vnd.android.cursor.dir/contact >/dev/null; sleep 4
  adb shell input tap $((W/2)) $((H*48/100)); sleep 3
}
open_field
shot nx_kb_first
st

# real taps: read every key's centre from the view, then tap them
keys() { tb nx:keys 1; adb logcat -d -s KBTEST:I | grep "nxkeys" | tail -1 | sed 's/.*nxkeys [^ ]* //'; }
tapkey() { # $1 = key id (text or #code)
  local xy
  xy=$(echo "$KEYS" | tr ' ' '\n' | grep -F -m1 "$1@" | sed 's/.*@//' | tr ',' ' ')
  [ -n "$xy" ] && adb shell input tap $xy && sleep 0.25
}
tb nx:page:fa 1
KEYS=$(keys); echo "FA KEYS: $KEYS"
for ch in س ل ا م; do tapkey "$ch"; done
sleep 1; shot nx_fa_typed; st
tapkey "#-4"; for ch in د و س ت; do tapkey "$ch"; done
sleep 1; shot nx_fa_sugg; st
tapkey "#-9"; tapkey "#-2"; tapkey "#-2"; st
# switch to English with the globe key and type
tapkey "#-7"; sleep 1
KEYS=$(keys); echo "EN KEYS: $KEYS"
for ch in h e l l; do tapkey "$ch"; done
sleep 1; shot nx_en_sugg; st
tb nx:sugg:1 1; st
for ch in w o r l d; do tapkey "$ch"; done
tapkey "#-4"; tapkey "#-4"; sleep 1; st
shot nx_en_typed
# gestures with real swipes: space cursor slide, slide-up hint on "a", long-press on "e"
SP=$(echo "$KEYS" | tr ' ' '\n' | grep -F -m1 "#-4@" | sed 's/.*@//' | tr ',' ' ')
set -- $SP; adb shell input swipe $1 $2 $(($1-250)) $2 600; sleep 1; st
A=$(echo "$KEYS" | tr ' ' '\n' | grep -F -m1 "a@" | sed 's/.*@//' | tr ',' ' ')
set -- $A; adb shell input swipe $1 $2 $1 $(($2-160)) 200; sleep 1; st
E=$(echo "$KEYS" | tr ' ' '\n' | grep -F -m1 "e@" | sed 's/.*@//' | tr ',' ' ')
set -- $E; adb shell input swipe $1 $2 $1 $2 900; sleep 1; st
# slide left from backspace to delete words
D=$(echo "$KEYS" | tr ' ' '\n' | grep -F -m1 "#-2@" | sed 's/.*@//' | tr ',' ' ')
set -- $D; adb shell input swipe $1 $2 $(($1-200)) $2 700; sleep 1; st
shot nx_after_gestures

# pages
for p in fa fa_shift en en_shift sym sym2 sym3 sym4 sym5 sym6 fasym fasym2 num phone; do tb nx:page:$p 1; shot nx_pg_$p; done
tb nx:page:fa 1

# clipboard: copies made anywhere must show up in the keyboard's clipboard
tb clipseed 4; tb clipcount 1
adb logcat -d -s KBTEST:I | grep clipcount | tail -1
# panels on the new keyboard
for t in menu clip emoji info voice; do tb nx:tool:$t 3; shot nx_tool_$t; tb nx:tool:$t 1; done
tb nx:tool:tr 3; shot nx_tool_tr; tb nx:tool:tr 1
tb voiceclose 1

# every theme and every key style
for th in emerald lagoon peachy sunset dome midnight daylight lapis khatam rug kashi sakura blush princess barbie bear bunny candy cloud unicorn honey galaxy aurora winter autumn yalda wood leather piano navy steel cyberpunk rgb matrix synthwave neon you; do
  tb "nxlook:$th," 2; shot nx_th_$th
done
tb "nxlook:midnight," 1
for s in soft pill bubble crisp island outline neumorph borderless underline glass; do
  tb "nxlook:,$s" 2; shot nx_st_$s
done
tb "nxlook:daylight,neumorph" 2; shot nx_combo_day_neu
tb "nxlook:lapis,island" 2; shot nx_combo_lapis_island
tb "nxlook:midnight,soft" 1
# 3.23: the new key shapes, the old Klid Board themes and the old layouts / bottom-row modes / panel looks
for s in klid circle square tiles keycap gloss gradient neon stitch capsule; do
  tb "nxlook:,$s" 2; shot nx_st_$s
done
tb "nxlook:midnight,soft" 1
for th in old59 old62 old41 old42 old44 old48 old15 old24 old2 old8 old10 old12; do
  tb "nxlook:$th," 2; shot nx_th_$th
done
for th in mech_retro gameboy arcade candy_gloss denim termeh persepolis rainy; do
  tb "nxlook:$th," 2; shot nx_th_$th
done
tb "nxlook:midnight,soft" 1
# 3.24.1: verify Persian keys are ordered left-to-right (ض < ص < ث ... < ج)
tb nx:page:fa 1
FA_ORDER=$(keys)
echo "FA ORDER: $FA_ORDER"
python3 -c '
import sys, re
s = sys.argv[1]
pts = {m.group(1): int(m.group(2)) for m in re.finditer(r"([^\s@]+)@(\d+),\d+", s)}
row1 = "ض ص ث ق ف غ ع ه خ ح ج".split()
xs = [pts[k] for k in row1 if k in pts]
print("FA row1 X:", list(zip(row1, xs)))
assert len(xs) == len(row1), f"Missing keys: {row1} vs {list(pts.keys())}"
assert xs == sorted(xs), f"ERROR: Persian row1 is NOT left-to-right: {xs}"
' "$FA_ORDER" || exit 1
for l in isiri phonetic samsung google sony huawei htc t9; do
  tb "nxpref:nx_fa_layout=s:$l" 1; tb nx:page:fa 2; shot nx_lay_$l
done
tb "nxpref:nx_fa_layout=s:gboard" 1
for el in azerty qwertz dvorak colemak t9; do
  tb "nxpref:nx_en_layout=s:$el" 1; tb nx:page:en 2; shot nx_enlay_$el
done
tb "nxpref:nx_en_layout=s:qwerty" 1
for m in 2 3 4 5; do
  tb "nxpref:nx_downrow=s:$m" 1; tb nx:page:fa 2; shot nx_down_$m
done
tb "nxpref:nx_downrow=s:1" 1; tb nx:page:fa 1
tb "nxpref:mbgcnum=true" 1; tb "nxpref:mbgcaction=true" 1; tb nx:page:fa 2; shot nx_twotone
tb "nxpref:mbgcnum=false" 1; tb "nxpref:mbgcaction=false" 1
for ms in colorful list circle compact; do
  tb "nxpref:km_tools_style=s:$ms" 1; tb nx:tool:menu 3; shot nx_menu_$ms; tb nx:tool:menu 1
done
tb "nxpref:km_tools_style=s:grid" 1
tb "nxpref:nx_panel_style=s:classic" 1; tb nx:tool:info 3; shot nx_info_classic; tb nx:tool:info 1
tb "nxpref:nx_panel_style=s:new" 1
tb nx:page:fa 1
# 3.24: the new symbol pages, smart chips, scratch pad, bar icon styles, menu with the old tools
for n in 7 8 9 10 11 12 13 14; do tb nx:page:sym$n 1; shot nx_pg_sym$n; done
tb nx:page:fasym14 1; shot nx_pg_fasym14
tb nx:page:fa 1
tb nx:clear 1; tb "nx:type:۱۲×۵=" 2; st; shot nx_smart_math
tb nx:clear 1; tb "nx:type:1250000" 2; st; shot nx_smart_num
tb nx:clear 1; tb nx:page:en 1; tb "nx:type:hdvhk" 2; st; shot nx_smart_layout
tb nx:clear 1; tb nx:page:fa 1; tb "nx:type:می" 1; tb nx:special:-4 1; tb "nx:type:روم" 1; tb nx:special:-4 1; st
tb "nx:type:کتاب" 1; tb nx:special:-4 1; tb "nx:type:ها" 1; tb nx:special:-4 1; st; shot nx_smart_zwnj
tb nx:clear 1
tb nx:tool:scratch 2; tb "nx:type:یادداشت تست" 1; shot nx_scratch; st; tb nx:tool:scratch 1; st
for bs in color bubble colorbubble; do tb "nxpref:nx_bar_style=s:$bs" 1; tb nx:reload 2; shot nx_bar_$bs; done
tb "nxpref:nx_bar_style=s:line" 1; tb nx:reload 1
tb nx:tool:menu 3; shot nx_menu_new; adb shell input swipe $(px 0.5 0.9) $(px 0.5 0.6) 300; sleep 1; shot nx_menu_new_2; tb nx:tool:menu 1
tb nx:tool:fantezi 3; shot nx_tool_fantezi; tb nx:tool:fantezi 1
tb nx:tool:date 3; shot nx_tool_date
adb shell input keyevent KEYCODE_BACK; sleep 1; open_field; tb voiceclose 1
for th in hc_dark hc_light pomegranate saffron lava sea_glass; do tb "nxlook:$th," 2; shot nx_th_$th; done
tb "nxlook:midnight,soft" 1
# number row off + hints off
tb nxpref:nx_numrow=false 2; shot nx_numrow_off
tb nxpref:nx_numrow=true 1

# the old sound list keeps its place (3.20 fix): scroll down, pick a sound, the page must not jump
adb shell input keyevent KEYCODE_HOME; sleep 1
adb shell am start -W -n $PKG/.modern.NxActivity --es page sound >/dev/null; sleep 3
for k in 1 2; do adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.25) 350; sleep 1; done
shot nx_sound_before
adb shell input tap $(px 0.5 0.6); sleep 2
shot nx_sound_after

# speech page: Telegram-style language list
adb shell am start -W -n $PKG/.modern.AsrActivity >/dev/null; sleep 3
for k in 1 2 3; do adb shell input swipe $(px 0.5 0.85) $(px 0.5 0.2) 350; sleep 1; shot nx_asr_$k; done

# 3.21 theme gallery
adb shell input keyevent KEYCODE_BACK; sleep 1
for cat in popular klid girly cute iranian business gaming; do
  tb "nxthemes:$cat" 4; shot nx_gal_$cat
done
adb shell input swipe 160 560 160 200 400; sleep 2; shot nx_gal_gaming_2

adb logcat -d > "$OUT/logcat_full.txt"
adb logcat -d -s KBTEST:I KlidNx:* > "$OUT/nx.txt" || true
grep -n -A40 "FATAL EXCEPTION" "$OUT/logcat_full.txt" > "$OUT/crashes.txt" || true
grep -n "AndroidRuntime\|KlidNx" "$OUT/logcat_full.txt" | head -80 >> "$OUT/crashes.txt" || true
echo "==== NX ===="; grep -E "nxstate|nxkeys|nx " "$OUT/nx.txt" | cut -c1-400
echo "==== CRASHES ===="; grep -c "FATAL EXCEPTION" "$OUT/logcat_full.txt" || true
exit 0

