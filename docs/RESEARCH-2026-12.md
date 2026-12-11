# Klid Board: feature and style gap analysis (2026-12-10)

Read-only research. Nothing in the repo was changed. Inputs read: `README.md`, `docs/CHANGELOG.md` (3.6.2 to 3.0), `docs/RESEARCH-keyboards.md` (2026-12-08 survey), `docs/THEMING.md`, `docs/TODO-next.md`, and the file list of `modern/src/com/milad/klidboard/modern/`.

## 0. What Klid Board already has (so we don't redo it)
- **Look:** 40 themes, including Material You (12+), AMOLED, iOS-like, Gboard-like and the cute themes. Background studio (colour wheel, gradient, wallpaper, photo). 5 OFL Persian fonts. Icon packs. `Palette` + `Contrast` + `ThemeGuard` give WCAG-checked colour roles. Telegram-style emoji panel (recents, skin tone, kaomoji). Key sounds. Vibration.
- **Tools:** smart bar with Material Symbols, reorderable by drag (`BarOrder`). Quick info (encrypted personal snippets). Saved texts. Clipboard history. One-handed mode (`OneHand`). Gboard-style edit panel with undo/redo (`EditPanel`). Translate bar (`TranslateBar`). Fancy text, diacritics, separator, writing style (`ClassicTools`). Jalali date. Google search button. Voice typing. Number row. Custom keys. Swipe shortcuts. ZWNJ on Shift+Space. Backspace swipe to delete words. Space-bar cursor swipe. Auto-incognito in password fields and incognito browser tabs.
- **Not found in code or docs** (grep for pin / floating / split / emoji search): clipboard **pinning and expiry**, **emoji search**, **floating keyboard**, **split keyboard**, **glide typing**, **text expansion**, **inline autofill**, a **manual incognito toggle**, **key-shape options (rounded / rect / borderless)**.

---

## 1. Gboard (2025/2026)

### 1.1 Tools menu and toolbar
The "four squares" menu holds Emoji, GIF, Sticker, Emoji Kitchen, Clipboard, Translate, Text editing, One-handed, Floating, Resize, Theme, Voice, Undo, Scan text, Proofread / Writing tools (AI), Search, Share Gboard and Settings. A pencil icon lets the user customise which shortcuts sit in the top toolbar ([techyorker](https://techyorker.com/got-gboard-12-hidden-shortcuts-for-faster-android-typing/)). In January 2026 the shortcuts page moved to M3 Expressive: rounded pills, two per row, swiped page by page instead of scrolled ([9to5google, 2026-01-07](https://9to5google.com/2026/01/07/gboard-m3-expressive-shortcuts/)).

In the May 2025 redesign the emoji/GIF/sticker/emoticon tabs became rounded-rect buttons in a carousel, "ABC" became a pill, the "All" page was removed and the delete key on that bar was dropped ([9to5google](https://9to5google.com/2025/05/14/gboard-emoji-ui-redesign)).
- **Clipboard:** tap a clip to paste it, hold it to Pin. In-app text says "Unpinned clips will be deleted after 1 hour", and pinned clips are exempt ([Gboard help](https://support.google.com/gboard/answer/10742542?hl=en), [Android community](https://support.google.com/android/thread/435016532/tap-on-a-clip-to-paste-it-in-the-text-box?hl=en)). The suggestion bar offers chips for a recent copy and for parts of it (email, URL, phone, number, address, date).
- **Writing tools (AI):** proofread, rephrase, professional, friendly, emojify, elaborate, shorten, custom prompt ([help](https://support.google.com/gboard/answer/16515540?hl=en)). "Fix it" chip ([help](https://support.google.com/gboard/answer/14164531?hl=en)).
- **Text expansion:** done through the personal dictionary with a shortcut field (Settings › Dictionary › Personal dictionary) ([makeuseof](https://www.makeuseof.com/change-these-gboard-settings-android/)).
- **Settings:** number row, long-press for symbols (hint in the key's top-right corner), key-press popup, key borders, sound and vibration strength, keyboard height, flick-to-symbol (beta, 2025, [Android Authority](https://www.androidauthority.com/gboard-flick-to-symbol-password-number-row-more-apk-teardown-3546727/)).

### 1.2 Key shape (M3 Expressive)
- **History:** rectangles with rounded corners until 2025. Beta in March 2025 tried pill keys on the 4-row layout and circles on the 5-row layout, and users disliked it ([Ars](https://arstechnica.com/google/2025/03/no-one-asked-for-this-google-is-testing-round-keys-in-gboard), [9to5](https://9to5google.com/2025/03/06/gboard-circle-keys/)). Google then added a **Key shape selector: Rounded / Rectangular / No borders** ([Android Police](https://www.androidpolice.com/gboard-flick-symbols-rounded-keys-beta-apk-teardown/), [AA](https://www.androidauthority.com/gboard-rounded-keys-rollout-3549488/)). The Expressive rollout started in Android 16 betas in December 2025 ([AA](https://www.androidauthority.com/gboard-material-3-expressive-rollout-3622810)).
- **Rounded mode:** letter keys are pills (corner = 50% of the shorter side). Space, shift, backspace, ?123 and enter are wider pills. The long-press symbol hint moves from the top-right corner to just above the letter.
- **Rectangular mode (classic):** a small corner radius. My estimate from screenshots is about 6–8 dp. Google does not publish dimensions, so **every dp value below is an estimate to tune on a device**.

### 1.3 Implementation spec for a "Gboard" key style in Klid Board

**Geometry (dp, estimated)**

| Item | Rectangular | Rounded (Expressive) |
|---|---|---|
| Corner radius, letter key | 6 dp (5–8) | height/2 (pill), or a circle when the key is square |
| Corner radius, function keys and space | 6 dp | height/2 (pill) |
| Enter | 6 dp, same width as other function keys | Pill, about 1.5× a letter key, accent filled |
| Horizontal gap between keys | ≈ 6 dp (3 dp inset each side) | ≈ 6 dp |
| Vertical gap between rows | ≈ 8–10 dp (4–5 dp inset) | same |
| Keyboard side padding | ≈ 3–4 dp | same |
| Row pitch (default height) | ≈ 54–56 dp, so key face ≈ 44–46 dp | same |
| Key shadow / bevel | none (flat). Borderless mode has no fill at all | none |
| Key-press preview | bubble about 1.3× key width and about 1.6× key height above the key, radius ≈ 8–12 dp, colour = key colour, label ≈ 1.6× the size | same |
| Long-press hint | ≈ 10–11 sp, top-right corner, onSurfaceVariant | ≈ 10 sp, centred above the letter |
| Label size | letters ≈ 22–24 sp, function text (?123, ABC) ≈ 14 sp, space label ≈ 12 sp at ≈ 50% alpha | same |

HeliBoard's "rounded" style (GPL, reference only) uses `corners radius=500dp` for a pill and an oval action key of 35×35 dp. Files: [btn_keyboard_key_normal_functional_rounded_base_border.xml](https://github.com/HeliBorg/HeliBoard/blob/main/app/src/main/res/drawable/btn_keyboard_key_normal_functional_rounded_base_border.xml), [btn_keyboard_key_action_normal_lxx_base.xml](https://github.com/HeliBorg/HeliBoard/blob/main/app/src/main/res/drawable/btn_keyboard_key_action_normal_lxx_base.xml). FlorisBoard (Apache) uses `rounded-corner(8dp)` for keys, `12dp` for its variant shape and `50%` for chips: [floris_day.json](https://github.com/florisboard/florisboard/blob/main/app/src/main/assets/extensions/org.florisboard.themes/stylesheets/floris_day.json).

**Colour roles (Material You, API 31+). Map them onto the existing `Palette`**

`accent1` = primary, `accent2` = secondary, `accent3` = tertiary, `neutral1` = surface tones. The suffix is the tone: _0 = T100, _10 = T99, _50 = T95, _100 = T90, _200 = T80, _300 = T70, _600 = T40, _700 = T30, _800 = T20, _900 = T10.

| Role | Light | Dark |
|---|---|---|
| Keyboard background (≈ surfaceContainer) | `system_neutral1_50` | `system_neutral1_900` |
| Letter key (≈ surfaceContainerLowest / High) | `system_neutral1_0` (white) | `system_neutral1_800` |
| Letter label | `system_neutral1_900` (HeliBoard uses `accent3_900`) | `system_neutral1_50` |
| Hint label / space label | `accent3_700` / 50% alpha | `neutral1_50` at 50% alpha |
| Function keys: shift, backspace, ?123, emoji, comma/period in Expressive (≈ secondaryContainer) | `system_accent2_100` | `system_accent2_700` (HeliBoard uses `accent2_300`) |
| Function icon / label (onSecondaryContainer) | `system_accent2_900` | `system_accent2_100` |
| Enter / action key (primary-ish container) | `system_accent1_200` | `system_accent1_200` (HeliBoard: `accent1_100`) |
| Enter icon | `system_accent1_900` | `system_accent1_800` |
| Shift when active / caps lock | fill `accent1_200`, glyph `accent1_900` | fill `accent1_200`, glyph `accent1_800` |
| Pressed | key colour darkened about 8% (light) or lightened about 8% (dark). Ripple = onSurface at 12% | same |
| Toolbar / suggestion strip | same as the keyboard background. Icons onSurfaceVariant (`neutral2_700` light / `neutral2_200` dark) | same |
| Gesture trail | `accent1_600` | `accent1_100` |

The light background, key, function, accent and text roles come from HeliBoard's Gboard-mimicking `DynamicColors` ([Colors.kt](https://github.com/HeliBorg/HeliBoard/blob/main/app/src/main/java/helium314/keyboard/latin/common/Colors.kt), lines about 91–120). The dark function-key, icon and "onX" roles are my M3 mapping and need a side-by-side check against Gboard on a device.

**Fallback below API 31 (M3 baseline tokens)**
- Light: bg `#F3EDF7`, key `#FFFFFF`, label `#1D1B20`, hint `#49454F`, function `#E8DEF8` with icon `#1D192B`, enter `#D0BCFF`/`#EADDFF` with icon `#21005D`.
- Dark: bg `#211F26`, key `#36343B`, label `#E6E0E9`, function `#4A4458` with icon `#E8DEF8`, enter `#D0BCFF` with icon `#381E72`.
- Classic "Google grey" Gboard (approximate, taken from screenshots and not verified):
  - Light: bg `#E8EAED`, key `#FFFFFF`, function `#D2D5DA`, enter `#1A73E8` with a white icon.
  - Dark: bg `#202124`, key `#3C4043`, function `#5F6368`, enter `#8AB4F8` with icon `#202124`.

**Font:** Gboard draws labels in Google Sans (now Google Sans Flex). That font is not freely licensed, so use Roboto / Roboto Flex (Apache) for Latin and keep Vazirmatn for Persian.

**Icons (Material Symbols Rounded, weight 400, fill 0; Apache-2.0)**
- **Keys:** `shift` / `keyboard_capslock` (filled when locked), `backspace`, `keyboard_return`, `arrow_forward` / `search` / `send` / `done` (enter by imeAction), `language` (globe), `mic`, `sentiment_satisfied` (emoji), `space_bar`.
- **Toolbar / menu:** `apps` (menu), `content_paste` (clipboard), `push_pin`, `translate`, `text_select_start` / `edit_note` (text editing), `back_hand` (one-handed), `picture_in_picture` (floating), `height` / `open_in_full` (resize), `palette` (theme), `undo`, `document_scanner` (scan text), `gif_box`, `sticky_note_2` (sticker), `settings`, `search`, `keyboard_hide` (collapse), `visibility_off` (incognito).

**Implementation note for the smali KeyboardView**
- Build a `StateListDrawable` per role (normal, function, action, space) in code from `GradientDrawable` with `cornerRadius = shape == ROUNDED ? h/2 : 6dp` and an `InsetDrawable` for the gaps. "No borders" means a transparent fill with a pressed fill only.
- Key roles come from key codes: shift −1, delete −5, mode −2, enter 10, space 32, and so on. `ThemeGuard` already does post-paint checks. Add a `KeyShape` pref (rect / rounded / none) and a "Gboard Expressive" theme that uses the dynamic mapping above.

---

## 2. Open-source keyboards (licence, standout features, files worth porting)

Licence key for a closed / modified APK:
- **Apache-2.0 / MIT / BSD:** port freely. Keep the copyright headers and add the NOTICE text to `docs/licenses` and the About screen.
- **GPL-3.0 / AGPL-3.0:** **do not copy code**. That would require releasing the whole app under the GPL. Read it for the algorithm, then reimplement it yourself.
- **LGPL:** only as a separately linked library.
- **FUTO "Source First":** not open source. Modification is allowed only for non-commercial use, and notices must not be stripped. **Avoid.**

⚠ Existing flag: the README says the emoji design comes from Telegram (GPLv2+). Shipping GPL assets in a closed APK carries the same compliance issue. Worth a separate legal check, or switching the emoji art to an Apache/OFL/CC-BY set such as Noto Emoji (OFL/Apache) or Twemoji (CC-BY 4.0).

Stars and licences below come from the GitHub API on 2026-12-10.

| # | Project | Licence | ★ | Standout | Files worth reading or porting |
|---|---|---|---|---|---|
| 1 | [FlorisBoard](https://github.com/florisboard/florisboard) | **Apache-2.0** ✅ | 8.8k | Snygg theme engine (CSS-like, per-element foreground/background/shape), clipboard manager with pinning and images, emoji search and suggestions, quick-action toolbar with an editor and overflow, incognito, glide typing (open source), floating / one-handed window modes, Persian popup mappings | `ime/clipboard/ClipboardManager.kt`, `ClipboardHistory.kt`, `provider/ClipboardDatabase.kt`; `ime/media/emoji/EmojiSearch.kt`, `EmojiSuggestionProvider.kt`; `assets/ime/media/emoji/en.txt` (CLDR keywords); `ime/smartbar/quickaction/*` (QuickActionsEditorPanel, OverflowPanel); `ime/keyboard/IncognitoMode.kt`; `ime/text/gestures/StatisticalGlideTypingClassifier.kt`, `GlideTypingManager.kt`, `SwipeGesture.kt`; `ime/window/ImeWindowController.kt`, `ImeWindowMode.kt`, `ImeWindowConstraints.kt` (floating/resize); `ime/smartbar/InlineSuggestionsUi.kt` (autofill); **`assets/ime/keyboard/org.florisboard.localization/popupMappings/fa.json`, `fa2.json`, `fa3.json`**; `lib/snygg/*`; themes `extensions/org.florisboard.themes.my/stylesheets/floris_day_my.json` (Material You). All under `app/src/main/kotlin/dev/patrickgold/florisboard/`. Kotlin + Compose, so port the logic into Java Views rather than the UI. |
| 2 | [HeliBoard](https://github.com/HeliBorg/HeliBoard) (moved from Helium314) | GPL-3.0 ⚠ | 6.8k | AOSP-based (same KeyboardView lineage as ours), Gboard-like dynamic colours, rounded key style, clipboard pin, emoji search through a dictionary, split keyboard, number pad, toolbar customiser, floating keyboard, popup-key config | Reference only: `latin/common/Colors.kt` (DynamicColors), `latin/ClipboardHistoryManager.kt`, `keyboard/clipboard/*`, `latin/utils/ToolbarUtils.kt`, `settings/dialogs/ToolbarKeysCustomizer.kt`, `latin/utils/FloatingKeyboardUtils.kt`, `latin/utils/PopupKeysUtils.kt`, `res/drawable/btn_keyboard_key_*rounded*`, `ic_clipboard_pin_rounded.xml`. [Hidden features wiki](https://github.com/HeliBorg/HeliBoard/wiki/9.-Hidden-features) |
| 3 | [LeanType](https://github.com/LeanBitLab/LeanType) (HeliBoard fork) | GPL-3.0 ⚠ | 1.3k | AI proofread/rewrite with the user's own key (Gemini/OpenAI/Ollama), offline Whisper voice, handwriting, camera OCR plus a pill for new screenshots, text expander, inline math (`25*4=`), floating keyboard, per-app profiles, wallpaper blur | Ideas only. [FEATURES.md](https://github.com/LeanBitLab/LeanType/blob/main/docs/FEATURES.md) |
| 4 | [AnySoftKeyboard](https://github.com/AnySoftKeyboard/AnySoftKeyboard) | **Apache-2.0** ✅ | 3.4k | Quick-text keys (text and emoji packs), open-source gesture typing, Java + legacy Views (closest to our stack), versioned vibrators, incognito | `ime/app/src/main/java/com/anysoftkeyboard/gesturetyping/GestureTypingDetector.java`, `ime/AnySoftKeyboardWithGestureTyping.java`, `ime/AnySoftKeyboardWithQuickText.java`, `quicktextkeys/*`, `devicespecific/PressVibratorV26.java` / `V29.java` (haptic amplitude), `ime/AnySoftKeyboardIncognito.java`, `devicespecific/ClipboardV28.java` |
| 5 | [wmkeyboard](https://github.com/wasi-master/wmkeyboard) | **MIT** ✅ | 1.3k | From scratch in Kotlin/Compose. Offline prediction with a trie-lattice beam decoder, glide typing in any language with a word list (no blob), Arabizi/Urdu phonetics (Arabic script!), emoji search, an "89-tool toolbox", undo chip after autocorrect, spacebar trackpad, calculator, scanner | Look at its decoder and glide engine before Floris's. MIT is the easiest licence to port. (I read the README only and did not map its files.) |
| 6 | [Simple Keyboard (rkkr)](https://github.com/rkkr/simple-keyboard) | **Apache-2.0** ✅ | 1.6k | Minimal AOSP fork: themes, key borders, height, space-swipe cursor, delete-swipe | Clean AOSP Java for key height/border prefs |
| 7 | [OpenBoard](https://github.com/openboard-team/openboard) | GPL-3.0 ⚠ | 2.8k | AOSP plus number row, one-handed, clipboard. Unmaintained since May 2024 | none |
| 8 | [Indic Keyboard](https://github.com/smc/Indic-Keyboard) | **Apache-2.0** ✅ | 156 | AOSP LatinIME, 23 languages / 60 layouts, transliteration | AOSP layout XML patterns, `LatinIME` suggestion plumbing |
| 9 | [fcitx5-android](https://github.com/fcitx5-android/fcitx5-android) | LGPL-2.1 | 6.0k | Floating candidate window, clipboard with pin and expiry, toolbar, theme with key radius/gaps/borders, physical keyboard | Reference only, or as a linked library |
| 10 | [Unexpected Keyboard](https://github.com/Julow/Unexpected-Keyboard) | GPL-3.0 ⚠ | 3.4k | Swipe to key corners for symbols, compact, custom layouts, clipboard | Idea: corner-swipe symbols (Gboard's "flick to symbol" is the same idea) |
| 11 | [Thumb-Key](https://github.com/dessalines/thumb-key) | AGPL-3.0 ⛔ | 1.6k | Swipe-to-letter grid, private clipboard, haptic strength | Ideas only |
| 12 | [FUTO Keyboard](https://github.com/futo-org/android-keyboard) | FUTO Source First ⛔ | 3.6k | Offline voice (Whisper), transformer predictions, swipe | Do not reuse |
| 13 | [Fossify Keyboard](https://github.com/FossifyOrg/Keyboard) | GPL-3.0 ⚠ | 714 | Simple keyboard with clipboard pins, key-press popup, vibration toggle | Ideas only |
| 14 | [Transcribro](https://github.com/soupslurpr/Transcribro) | ISC ✅ | 772 | On-device speech recognition **service plus voice IME** (whisper.cpp) | Could be the backend for offline voice: launch it as the voice IME via `switchInputMethod`, or fold in its whisper wrapper |
| 15 | [Sayboard](https://github.com/ElishaAz/Sayboard) | GPL-3.0 | 592 | Vosk offline voice IME (Vosk has a Persian model) | Ideas only |
| 16 | [tt9](https://github.com/sspanak/tt9) | Apache-2.0 | 528 | T9 | n/a |

Data sources that aren't keyboards:
- **Persian emoji keywords:** Unicode CLDR annotations for `fa`, Unicode licence (permissive), 1,975 entries. Example: 😂 → «اشک شادی، خنده، قهقهه، هاها…». URL: https://raw.githubusercontent.com/unicode-org/cldr-json/main/cldr-json/cldr-annotations-full/annotations/fa/annotations.json. Also use `annotationsDerived` for skin tones. English: the same path with `en`, or Floris `en.txt`.
- **Icons:** Material Symbols (Apache-2.0), already in use.

---

## 3. Top 15 features to add, ranked by value ÷ effort
E = easy (≤1 day), M = medium, H = hard. "Port from" names the best permissive source. GPL sources are for reading only.

| Rank | Feature | Value | Effort | Port from / how |
|---|---|---|---|---|
| 1 | **Gboard key style engine**: Key shape (Rounded pill / Rectangular 6 dp / No borders), function keys in secondaryContainer, enter as an accent pill, Material You dynamic mapping, and a "Gboard Expressive" light/dark theme | Very high (the user's main visual goal) | M | Spec in §1.3; own code in `LegacyStyle`/`Palette`. Floris `floris_day_my.json` (Apache) for role structure. HeliBoard Colors.kt for reference only |
| 2 | **Clipboard pin plus 1-hour expiry for unpinned clips**, pinned section on top, hold → Pin / Delete, "clear all unpinned" | Very high | E | Floris `ClipboardHistory.kt` / `ClipboardManager.kt` (Apache). Extend the existing clipboard store with `pinned` and `ts` fields |
| 3 | **Emoji search (Persian + English)**: search field in the emoji panel. Typing goes to the field, as TranslateBar already does | High | M | CLDR fa/en annotations plus Floris `EmojiSearch.kt` (Apache). Reuse the TranslateBar input redirection |
| 4 | **Smart paste chip**: the strip shows the latest copied text and image (≤1 min old), plus a one-tap OTP code, URL, email or phone extracted from it | High | E | Gboard behaviour. Floris `ClipboardManager` primary-clip listener (Apache) |
| 5 | **Text expansion / shortcuts** (e.g. «/آدرس» or «;ml» → full text), matched on space and also shown as a strip suggestion. Fits next to Quick Info and Saved texts | High | E–M | ASK `AnySoftKeyboardWithQuickText.java` (Apache) for the idea; trigger→text map in prefs |
| 6 | **Persian long-press popups and corner hints**: آ/ء/أ/إ on ا, ئ/ي on ی, ك on ک, ۀ on ه, Persian↔Latin digits, ، ؛ ؟ « » on punctuation. Gboard-style hint glyph in the corner, or above the letter in rounded mode | High | E | Floris `popupMappings/fa.json` / `fa2` / `fa3` (Apache), taken directly |
| 7 | **Inline emoji suggestions while typing** (type «خنده» → 😂 chip) | Med–High | E after #3 | Floris `EmojiSuggestionProvider.kt` (Apache) |
| 8 | **Toolbar polish to Gboard parity**: "⋯/apps" menu as a paged pill grid (M3 Expressive), pin any tool to the bar, collapse/hide-toolbar button, a resize tool with a drag handle and live preview (height per orientation) | Med–High | M | Floris `quickaction/QuickActionsEditorPanel.kt`, `QuickActionsOverflowPanel.kt`, `ImeWindowController.kt` (Apache). `BarOrder` already exists |
| 9 | **Manual incognito toggle** in the toolbar with an indicator (eye-off icon on the strip / space bar) | Medium | E | Floris `IncognitoMode.kt`, `IncognitoDisplayMode.kt` (Apache) |
| 10 | **Haptic strength slider** using `VibrationEffect` amplitude and `HapticFeedbackConstants.KEYBOARD_TAP` (API 27+), plus a "use system haptics" option | Medium | E | ASK `PressVibratorV26.java` / `V29.java` (Apache) |
| 11 | **Floating keyboard** (draggable, resizable, docks when dragged to the bottom) | Medium (big phones, tablets) | H | Floris `ime/window/*` (ImeWindowMode, ImeWindowConstraints, ImeInsets) (Apache) for the logic. Needs `onComputeInsets` with `TOUCHABLE_INSETS_REGION` on the legacy view |
| 12 | **Autofill inline suggestions** (password managers / Android Autofill chips in the strip, API 30+) | Medium | M | Floris `InlineSuggestionsUi.kt`, `NlpInlineAutofill.kt` (Apache). `onCreateInlineSuggestionsRequest` |
| 13 | **Split keyboard** for landscape and tablets | Medium | M | Own code: scale `Key.x` into two halves with a gap. HeliBoard's idea only (GPL) |
| 14 | **Glide / swipe typing** (English first, Persian with a word list) | High but costly | H | wmkeyboard (MIT) decoder, or Floris `StatisticalGlideTypingClassifier.kt` (Apache), or ASK `GestureTypingDetector.java` (Apache). Needs a Persian frequency word list |
| 15 | **Offline voice typing / scan text (OCR)**: voice through Transcribro (ISC) or Vosk-fa. OCR through ML Kit Text Recognition (Latin only; no Persian, so use Tesseract `fas` for Persian) | Medium | H | Transcribro (ISC), Tesseract4Android (Apache) + `fas.traineddata` |

Also worth considering:
- Corner-swipe / flick to symbol (Gboard beta 2025, Unexpected Keyboard idea).
- AI writing tools with the user's own API key (LeanType idea, needs network, opt-in).
- GIF/sticker search (needs a network API such as Tenor/Klipy; conflicts with the privacy pitch, so low priority).
- Physical keyboard support.
- Per-app profiles (LeanType).
- Undo chip after autocorrect (wmkeyboard).

---

## 4. obra/superpowers: rules to follow while building
Repo: https://github.com/obra/superpowers (MIT, ~335k★). Skills: brainstorming, writing-plans, executing-plans, subagent-driven-development, dispatching-parallel-agents, test-driven-development, systematic-debugging, verification-before-completion, requesting-code-review, receiving-code-review, using-git-worktrees, finishing-a-development-branch, writing-skills.

1. **Brainstorming:** before any feature, settle the spec. Agree goals, non-goals and prior art (e.g. "Gboard Expressive pills, but keep a rectangular option"), write a short design doc and get the user's OK. When the request already fully specifies the work, skip the questions.
2. **Writing plans:** save to `docs/superpowers/plans/YYYY-MM-DD-<feature>.md`. Header: Goal / Architecture / Tech stack / Spec. Tasks as checkboxes. Each step is one action with a checkable result (write test → watch it fail → implement → pass → commit). Small files with one responsibility. Follow existing patterns (`modern/` Java, `Palette` roles) rather than restructuring.
3. **TDD, the iron law:** no production code without a failing test first. For us that means an emulator/instrumentation test (like the 3.6.x translate and contrast tests) or a JVM unit test, written and seen red before the code. Bug fixes start with a reproducing test.
4. **Systematic debugging, the iron law:** no fix without root cause. Read the logcat/stack trace fully, reproduce consistently, check recent commits (diff smali/Java), add instrumentation at component boundaries (smali ↔ modern Java ↔ IME window). After 2–3 failed fixes, stop and question the architecture.
5. **Verification before completion:** no "done / fixed / works" without fresh evidence. Run the full CI build and the emulator tests, read the output and exit codes, and show screenshots for UI work, in all 40 themes for colour changes. Banned words before evidence: "should", "probably", "seems". Don't trust a sub-agent's "success" without checking.
6. **Subagent-driven development / executing plans:** one task at a time from the plan. Review each result against the spec before moving on. Independent tasks can run in parallel; work on the same file never does.
7. **Code review:** request a review after each major task. When receiving review, verify each comment technically before applying it; no performative agreement.
8. **Git hygiene:** work on a branch or worktree per feature. Finish with tests green, then merge or PR. Never push unverified builds.
9. **YAGNI / DRY:** build only what the spec asks for.

---

## 5. Gaps and caveats
- Gboard dp sizes and the classic grey hex values are estimates from screenshots and press coverage. Google publishes no spec. Calibrate them against a Pixel running Gboard (an overlay screenshot at the same DPI).
- Dark-mode function-key tone (`accent2_700` vs HeliBoard's `accent2_300`) needs a visual check against Gboard.
- wmkeyboard, LeanType and Transcribro were judged from their READMEs only. Their source files were not mapped.
- Licence of the existing Telegram emoji assets (GPLv2+) in a closed APK: flagged, not resolved.
