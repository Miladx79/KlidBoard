# Android keyboard feature survey for the Persian keyboard modernization
_Researched 2026-12-08. 14 keyboards surveyed. Sources are listed at the end, numbered [n]._

## 1. Feature matrix
Key: ✓ = documented in a source I opened. Blank = not confirmed, which does **not** mean the keyboard lacks it.
Columns: Gb=Gboard, SK=SwiftKey, Sam=Samsung, Flk=Fleksy, TW=Typewise, Hel=HeliBoard, Flo=FlorisBoard, ASK=AnySoftKeyboard, UK=Unexpected Keyboard, TK=Thumb-Key, Fos=Fossify, OB=OpenBoard, FUTO, FA=Persian keyboards on Bazaar/iOS (any one of them).

| Feature | Gb | SK | Sam | Flk | TW | Hel | Flo | ASK | UK | TK | Fos | OB | FUTO | FA |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| Swipe or hold the space bar to move the cursor | ✓ | | ✓ | ✓ | ✓ | | ✓ | ✓ | ✓ | ✓ | | | | ✓ |
| Swipe on backspace to delete or select words | ✓ | | | ✓ | ✓ | | ✓ | | | ✓ | | | | |
| Clipboard history | ✓ | ✓ | ✓ | | | ✓ | ✓ | | ✓ | ✓ | ✓ | ✓ | | ✓ |
| Clipboard pin / saved clips | ✓ | ✓ | ✓ | | | ✓ | | | | | ✓ | | | |
| Private clipboard (not shared with the system) | | | | | | | | | | ✓ | | | | |
| Text-editing panel (arrows, select, cut/copy/paste) | ✓ | | ✓ | | | ✓ | ✓ | | ✓ | ✓ | | ✗(todo) | | ✓ |
| Undo/redo | | | ✓ (2-finger swipe) | | ✓ (swipe right restores) | ✓ | ✓ | | | ✓ | | | | |
| One-handed mode | ✓ | ✓ | ✓ | | | ✓ | ✓ | | | | | ✓ | | ✓ |
| Floating keyboard | ✓ | ✓ | ✓ | | | | | | | | | | | |
| Split keyboard | | ✓ | ✓ | | | ✓ | | | | | | | | |
| Resizable height | ✓ | ✓ | ✓ | | | | | | ✓ | ✓ | | | | ✓ |
| Incognito / no learning | | ✓ | | | | ✓ | ✓ | ✓ | | | | | | |
| Emoji search / suggestions | | | | | | ✓ | ✓ | | | | | ✗(todo) | | |
| Recent emoji | | | | | | ✓ | ✓ | ✓ | | | | | | |
| Number pad | | ✓ | | | | ✓ | | ✓ | | | | | | |
| Number row toggle | | ✓ | ✓ | | | | | | ✓ | | | | | ✓ |
| Dynamic (Material You) colours | | | | | | ✓ | ✓ | | | ✓ | | ✗(todo) | | |
| Custom background image | ✓ | ✓ | | ✓ | | ✓ | | | | | | | | ✓ |
| Key radius / gaps / opacity | | | ✓ (transparency) | | | | | | ✓ | | | | | ✓ |
| Key-press popup preview | | | ✓ | | | | | | | | ✓ | | | ✓ |
| Haptic strength setting | | | | | ✓ | | | | | ✓ | ✓ (on/off) | | | ✓ |
| Text shortcuts / expansion | | | ✓ | | ✓ | | | ✓ (quick-text) | | | | | | ✓ |
| In-keyboard translate | ✓ | ✓ | ✓ | | | | | | | | | | | ✓ |
| Per-app colour (chameleon) | | | | ✓ | | | | ✓ | | | | | | |
| User-editable layouts | | | | | | ✓ | | | ✓ | ✓ | | | ✓ | |
| Offline voice input | | | | | | | | | | via FUTO | | | ✓ | |
| Backup / restore | | | | | | ✓ | | | | | | | | |

## 2. Top 20 features for a daily Persian/English user
Ranked by value for daily use. Each entry gives what it does, how hard it is on a legacy `KeyboardView` IME (E = easy, M = medium, H = hard), and how to build it.

1. **نیم‌فاصله (ZWNJ) on Shift+Space, plus a dedicated key or a long-press on space.** Persian needs this all day. *E.* In `onKey` for space, check the shift state and commit `"\u200C"`. Also add the character as a popup on the space key.
2. **Space-bar swipe to move the cursor.** *E–M.* Subclass `KeyboardView` and override `onTouchEvent`. When the touch-down lands on the space key and dx is past a threshold, stop passing events to `super` and send `DPAD_LEFT/RIGHT` once per ~10–15 dp of movement. This works in RTL text too. Commit a space only if the finger never moved.
3. **Swipe-left on backspace to delete words.** *M.* Same touch interception as #2. While the finger moves, find the word boundaries with `getTextBeforeCursor()` and preview a selection with `setSelection()`. On release, commit with `deleteSurroundingText`.
4. **Text-editing panel.** Arrows, select word / select all, cut, copy, paste, home/end. *E.* This is just a second `Keyboard` XML. Use `performContextMenuAction(android.R.id.selectAll/cut/copy/paste)`, DPAD key events, and Shift+DPAD for selection.
5. **Undo/redo.** *M.* Send Ctrl+Z and Ctrl+Shift+Z with `sendKeyEvent(... META_CTRL_ON)`. Many EditTexts honour this. As a fallback, keep your own stack of committed and deleted text per field.
6. **Clipboard pinning and a better clipboard panel.** *E.* You already have history, so add a `pinned` flag in storage, a long-press menu (pin / delete), and a time-based expiry for unpinned items only. Gboard and Samsung both work this way.
7. **Incognito mode.** *E.* Turn it on automatically when `EditorInfo.imeOptions` has `IME_FLAG_NO_PERSONALIZED_LEARNING` or the input type is a password, and offer a manual toggle in the smart bar. While on, don't learn words and don't record clipboard or emoji history.
8. **Persian/Latin digit toggle.** *E.* One setting maps 0–9 to ۰–۹ on the number row and number pad. Long-press a digit to get the other form.
9. **Auto-replace ي/ك with ی/ک.** *E.* Map them when the key is committed, and also on paste from the keyboard's own clipboard.
10. **Smart Persian punctuation.** *E.* On the Persian layout, the comma, semicolon and question keys commit ، ؛ ؟, with the Latin forms on long-press. Use « » as the default quotes.
11. **Resizable keyboard height.** *M.* `Keyboard.Key` exposes `height` and `y` as public fields. Scale them after building the `Keyboard`, then call `requestLayout()`. Store one scale for portrait and one for landscape.
12. **One-handed mode.** *M.* Put the `KeyboardView` in a horizontal LinearLayout with a narrow side panel (switch side / exit). Build the `Keyboard` at about 80% width with the constructor that takes width and height, or scale `key.x` and `key.width`.
13. **Recent emoji, kaomoji tab and emoji search (Persian + English keywords).** Recents and kaomoji: *E*. Search: *M*. Recents is an LRU list in prefs, and kaomoji is a static list. For search, bundle an emoji→keywords map for `fa` and `en` and match the text the user types in the smart bar. Unicode CLDR annotations are the usual source, but I did not check its Persian coverage here. HeliBoard does emoji search by loading an emoji dictionary.
14. **Key-press popup preview and haptic strength slider.** *E.* `setPreviewEnabled(true)` is already in `KeyboardView`. For haptics, use `Vibrator.vibrate(VibrationEffect.createOneShot(ms, amplitude))` on API 26+ with a user-set amplitude, or `performHapticFeedback` on older APIs.
15. **Dynamic colours (Material You).** *E–M.* On API 31+, read `android.R.color.system_accent1_*` and `system_neutral1_*` to build a theme at runtime. Recolour the key background drawables and the text paint. Fall back to the existing themes below API 31.
16. **Key style options (borders on/off, corner radius, gaps, opacity).** *M.* `KeyboardView` draws each key with the `keyBackground` drawable. Generate a `GradientDrawable` state list in code with the chosen radius and stroke, and inset it for gaps. Override `onDraw` only if you need per-key styling.
17. **Text shortcuts / expansion.** For example "/adr" expands to your full address. *E–M.* Keep a user map of trigger→text. On space or punctuation, check the word before the cursor and replace it with `deleteSurroundingText` + `commitText`. You can also show the expansion as a suggestion in the smart bar.
18. **Jalali date / time insertion.** *E.* Add a smart-bar button or a short code such as "/date" that inserts today's Solar Hijri date in Persian digits. `android.icu` (API 24+) may handle `fa_IR@calendar=persian`, but that needs checking on a device. A small Gregorian→Jalali function is the safe route.
19. **Auto-ZWNJ fixing.** *M.* After space, rewrite «می X» / «نمی X» → «می‌X» and «X ها» → «X‌ها» using a small rule set plus a dictionary check. Show it as a suggestion first, so you don't silently change words like «میز».
20. **Floating keyboard, or a translate button.** Floating: *H*. Translate: *M*. A floating keyboard needs window and inset work: `onComputeInsets` with `TOUCHABLE_INSETS_REGION`, plus drag handling. A translate button is easier: an input box in the smart bar that calls an online API and commits the result. It needs network access, which conflicts with incognito mode.

Also worth considering:
- Shift on selected text cycles the case. HeliBoard does this. *E.*
- Two-finger swipe for undo, as Samsung does. *M.*
- Swipe from shift or ?123 to a key to type one character and return to the letters layout. *M.*

## 3. Persian-specific niceties
- **ZWNJ on Shift+Space** is part of the Iranian national layout (ISIRI 9147) and Windows "Persian (Standard)" [17][18]. Users already know it, so mirror it.
- **Automatic half-space fixing:** «می شود» → «می‌شود», «کتاب ها» → «کتاب‌ها». It appears in the "Persian Keyboard: کیبورد فارسی" iOS app [15], in Preener on Android [14], and in پاک‌نویس on Bazaar [12].
- **Arabic ي/ك → Persian ی/ک as you type**, so search and sorting work [14][15]. Digits ٤٥٦ are also different code points from ۴۵۶ [19].
- **Persian/Western digit toggle** in one tap [15]. Bazaar's "کیبورد فارسی حرفه‌ای" also advertises Persian digits and a dedicated half-space key [11].
- **Today's date in one tap:** Solar Hijri on the Persian layout, Gregorian on the English one. Also text shortcuts such as /adr [15].
- **Popular Bazaar extras** [10][11][13]:
  - پارس‌کیبورد: key colour, corner radius, height, transparency, clipboard, number row, one-handed mode and cursor control.
  - پگاسوس برد: Persian↔English translator, background from wallpaper or gradient, copy/paste/select buttons, vibration strength and ready-made phrases.
  - هژیرنت "کیبورد فارسی", the largest at ~12M installs: word prediction with an offensive-word filter.
- **Not confirmed:** I could not confirm from an official Google page how Gboard Persian places ZWNJ. Third-party guides only say it is on long-press space or the symbols page [16].

## Sources
1. FlorisBoard README: https://raw.githubusercontent.com/florisboard/florisboard/main/README.md
2. FlorisBoard F-Droid feature list: https://f-droid.org/packages/dev.patrickgold.florisboard
3. FlorisBoard swipe actions: https://deepwiki.com/florisboard/florisboard/8-settings-and-configuration
4. HeliBoard README: https://github.com/HeliBorg/HeliBoard
5. HeliBoard hidden features: https://github.com/HeliBorg/HeliBoard/wiki/9.-Hidden-features
6. AnySoftKeyboard README: https://github.com/AnySoftKeyboard/AnySoftKeyboard
7. Thumb-Key README: https://github.com/dessalines/thumb-key
8. Unexpected Keyboard: https://github.com/Julow/Unexpected-Keyboard and its config file https://github.com/Julow/Unexpected-Keyboard/blob/master/srcs/juloo.keyboard2/Config.java
9. Fossify Keyboard: https://github.com/FossifyOrg/Keyboard
10. پارس‌کیبورد (Bazaar): https://cafebazaar.ir/app/ir.parstheme.keyboard?l=en
11. کیبورد فارسی حرفه‌ای (Bazaar): https://cafebazaar.ir/app/donya.app.pkeyboard
12. پاک‌نویس (Bazaar): https://cafebazaar.ir/app/com.paknevis.ir
13. پگاسوس برد: https://cafebazaar.ir/app/pegasus.board and هژیرنت کیبورد فارسی: https://cafebazaar.ir/app/com.ziipin.softkeyboard.iran
14. Preener: https://preener.ai/fa/persian-keyboard-ai-android
15. Persian Keyboard iOS app: https://apps.apple.com/us/app/persian-keyboard-%DA%A9%DB%8C%D8%A8%D9%88%D8%B1%D8%AF-%D9%81%D8%A7%D8%B1%D8%B3%DB%8C/id6816583097
16. KeysLingo guide: https://keyslingo.com/guides/type-farsi
17. persian-computing.org: https://persian-computing.org/wiki/Keyboard
18. Persian Wikipedia keyboard page: https://fa.wikipedia.org/wiki/ویکی‌پدیا:صفحه‌کلید_فارسی
19. Persian typing tutor (ی/ک and digit code points): https://www.learnpersianonline.com/tools/persian-typing-tutor/
20. OpenBoard README (todo list): https://raw.githubusercontent.com/openboard-team/openboard/master/README.md
21. FUTO Keyboard: https://keyboard.futo.org/
22. Gboard help: https://support.google.com/gboard/answer/2842292 , Gboard blog post: https://blog.google/products/search/gboard-android-gets-new-languages-and-tools/ , clipboard pinning: https://www.howtogeek.com/gboard-has-tons-of-hidden-tricks-you-probably-arent-using
23. SwiftKey toolbar, modes, clipboard and incognito: https://support.microsoft.com/en-us/swiftkey-keyboard/how-do-i-access-toolbar-in-microsoft-swiftkey-keyboard , https://support.microsoft.com/en-us/swiftkey-keyboard/how-does-incognito-mode-work-on-your-microsoft-swiftkey-keyboard , number pad and number row: https://support.microsoft.com/en-US/swiftkey-keyboard/how-to-set-up-microsoft-swiftkey-keyboard
24. Samsung Keyboard: https://www.samsung.com/us/support/answer/ANS10002016/ , undo/redo gesture: https://www.samsung.com/latin_en/support/mobile-devices/how-to-find-the-useful-features-of-the-samsung-keyboard-on-your-galaxy-phone , Galaxy Store listing: https://galaxystore.samsung.com/detail/com.samsung.android.honeyboard
25. Fleksy Play Store listing: https://play.google.com/store/apps/details?hl=en_US&id=com.syntellia.fleksy.keyboard
26. Typewise Play Store listing: https://play.google.com/store/apps/details?hl=en&id=ch.icoaching.wrio , cursor tip: https://www.typewise.app/blog/smartphone-texting-tips-typewise-gifs
