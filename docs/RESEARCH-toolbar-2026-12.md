# Klid Board: toolbar / smart-bar action research (2026-12-13)

Read-only research to extend Klid Board's smart bar. **Ideas only: no code copied.** GPL/AGPL sources (HeliBoard, OpenBoard, Unexpected Keyboard, Thumb-Key) are for reading only. Apache-2.0 sources (FlorisBoard, AnySoftKeyboard, Simple Keyboard) allow reuse with attribution, but this doc takes nothing beyond action names and behaviour.

Companion docs: `RESEARCH-keyboards.md` (2026-12-08), `RESEARCH-2026-12.md` (2026-12-10, has the "already in Klid Board" list and top-15 features). This file does not repeat those rankings. It covers the toolbar actions themselves.

## Abbreviations used in the table
SAM = Samsung Keyboard (One UI 6/7) · SK = Microsoft SwiftKey · iOS = Apple keyboard · GB = Gboard · HB = HeliBoard · FL = FlorisBoard · ASK = AnySoftKeyboard · UK = Unexpected Keyboard · SKB = Simple Keyboard · OB = OpenBoard · TK = Thumb-Key · FX = Fcitx5-Android · TW = Typewise · FK = Fleksy · GR = Grammarly · TYPA = Typa (تایپا, Iranian, on Bazaar) · IR = other Iranian keyboards on Bazaar (Pegasus Board, Karen keyboard, ParsKeyboard, Ziipin Farsi Keyboard)

Material Symbols names are suggestions. Check each one on https://fonts.google.com/icons before use. Names marked (verify) may not exist in your font version. "custom" means no good Material glyph exists, so draw one.

---

## 1. Deduplicated toolbar actions

### 1a. Text editing and cursor
| Action key | What it does | Keyboards that have it | Icon (Material Symbols) |
|---|---|---|---|
| `UNDO` | Undo the last edit. HB long-press = redo | HB, FL, UK, TK, GB (toolbar/edit panel), SAM (two-finger swipe left), iOS (three-finger swipe left, shake), TW (flick down undoes autocorrect) | `undo` |
| `REDO` | Redo. HB long-press = undo | HB, FL, UK, TK, SAM (two-finger swipe right), iOS (three-finger swipe right) | `redo` |
| `SELECT_ALL` | Select all text. HB long-press = select word. TK swipe-return = select current line | HB, FL, UK, TK, FX, ASK (utility kbd), TYPA, IR (Pegasus) | `select_all` |
| `SELECT_WORD` | Select the word at the cursor | HB, iOS (double-tap) | `text_select_start` |
| `SELECT_LINE` | Select the current line or paragraph | TK (`select current line`), iOS (triple-tap = paragraph) | `short_text` |
| `SELECTION_MODE` | Toggle "shift-select": arrows extend the selection | FX (Select button), TK (slide up on space), ASK (long-press select + arrows), iOS (second finger on space trackpad), GB/SAM edit panel | `highlight_alt` |
| `COPY` | Copy selection. HB long-press = cut | HB, FL, UK, TK, FX, ASK, TYPA, IR, iOS (three-finger pinch) | `content_copy` |
| `CUT` | Cut selection | HB, FL, UK, TK, FX, ASK, TYPA, IR, iOS (double three-finger pinch) | `content_cut` |
| `PASTE` | Paste. HB long-press = open clipboard | HB, FL, UK, TK, FX, ASK, TYPA, IR, iOS (three-finger spread) | `content_paste_go` |
| `PASTE_PLAIN` | Paste without formatting | UK (`pasteAsPlainText`) | `format_clear` |
| `ARROW_LEFT/RIGHT/UP/DOWN` | Move the cursor one step. HB/FL: hold to repeat | HB, FL, UK, FX, ASK, GB/SAM edit panel, TK (Up/Down requested, issue #1838) | `keyboard_arrow_left` / `_right` / `_up` / `_down` |
| `WORD_LEFT/RIGHT` | Jump one word (RTL-aware) | HB, TK (diagonal swipe on space), UK (via `ctrl` macro) | `text_select_move_back_word` / `text_select_move_forward_word` |
| `LINE_START/END` | Home / End of line | HB (`FULL_LEFT/RIGHT`), FX (home/end), UK (`home`/`end`), TK (`CursorToLineStart/End`, proposed) | `first_page` / `last_page` |
| `TEXT_START/END` | Top / bottom of the whole field | HB (`PAGE_START/END`), TK (`Top`/`Bottom`) | `vertical_align_top` / `vertical_align_bottom` |
| `PAGE_UP/DOWN` | Page up/down. HB long-press = text start/end | HB, UK | `keyboard_double_arrow_up` / `_down` |
| `DELETE_FORWARD` | Delete the character to the right | FL (`Delete`), UK (`delete`), TK (`Delete`) | `backspace` mirrored (custom) |
| `DELETE_WORD` / `DELETE_WORD_FORWARD` | Delete a whole word left or right | FL (`BackspaceWord`, `DeleteWord`), UK (`delete_word`, `forward_delete_word`), TK, FK/TW (swipe left), GR (backspace slide by word) | `backspace` + badge (custom) |
| `EDIT_PANEL` (D-pad) | Open a full panel with arrows, select, copy and paste | HB (`DPAD`), GB (Text editing), SAM (Text editing), FX (`TextEditingWindow`), FK (Editor extension) | `open_with` |
| `SHARE_TEXT` | Share the selected text through the Android share sheet | FL (`Share`), UK (`shareText`), GB (Share), FX (clipboard entry share) | `share` |

### 1b. Panels and input
| Action key | What it does | Keyboards that have it | Icon |
|---|---|---|---|
| `VOICE` | Voice typing | SAM, SK, GB, HB, FL (`ExternalVoiceInput`), UK, TK (`SwitchIMEVoice`), ASK, FX, TYPA, IR | `mic` |
| `VOICE_CHOOSER` | Pick which voice engine to use | UK (`voice_typing_chooser`), FX ("voice input selectable") | `settings_voice` |
| `CLIPBOARD` | Open clipboard history | SAM, SK, GB, HB, FL, UK, FX, TK (swipe-return on paste), ASK (utility kbd), OB, TYPA | `content_paste` |
| `CLIPBOARD_CLEAR_HISTORY` | Clear history. FL also has "clear full history" | HB, FL | `delete_sweep` |
| `CLEAR_PRIMARY_CLIP` | Wipe the current system clip (privacy) | FL | `content_paste_off` |
| `EMOJI` | Emoji panel | SAM (Expression), SK, GB, HB, FL (`ShowMediaPanel`), UK, TK | `mood` |
| `GIF` | GIF search (Tenor/Giphy) | SAM, SK, GB, FK | `gif_box` |
| `STICKERS` | Stickers, emoji mixes, Bitmoji/AR emoji. SK also has AI stickers | SAM, SK, GB (Emoji Kitchen), FK, IR (Ziipin, Iranian stickers) | `add_reaction` |
| `NUMPAD` | Calculator-style number pad | HB, GB (1234 pad), FK (Numeric keypad) | `dialpad` |
| `HANDWRITING` | Write with a finger or pen | SAM, GB, TK (Sketch mode, on-device), IR (Boloorian Farsi Keyboard) | `draw` |
| `EXTRACT_TEXT` (OCR) | Recognise text from an image/screen and insert it | SAM (Extract text), TYPA (recent screenshots) | `document_scanner` |
| `TRANSLATE` | Type in one language and insert the translation | SAM, SK (Microsoft Translator), GB, TYPA, IR (Ziipin, Pegasus), SAM Writing assist (Chat translation) | `translate` |
| `SEARCH` | Web search from the keyboard (SK Bing, GB Google). SAM searches emoji, GIFs, contacts, gallery, YouTube | SK, GB, SAM, IR (Pegasus Google search) | `search` |
| `WRITING_ASSIST` (AI) | Proofread, rephrase, tone (professional, friendly, casual, polite), shorten, elaborate, emojify, compose | GB (Writing tools), SAM (Writing assist: Composer, Writing style, Spelling & grammar), SK (Tone; Copilot chat later removed per Microsoft FAQ), iOS (Writing Tools), GR, TW | `auto_awesome` |
| `PASSWORDS` / autofill | Insert saved logins, cards, addresses after biometrics | SAM (Samsung Pass), GB (Autofill) | `key` / `password` |
| `SAVED_TEXTS` / quick phrases | Insert prepared snippets | SK (clipboard shortcuts), ASK (Quick-text packs), TYPA (email, number, address…), IR (Pegasus "ready sentences"), SAM/iOS/TW (text shortcuts, not a toolbar button) | `text_snippet` |
| `MEDIA_APPS` | Mini-apps such as Spotify or YouTube share | SAM (Spotify, YouTube), FK (Fleksyapps), IR (Pegasus music control) | `smart_display` / `music_note` |

### 1c. Layout, mode and system
| Action key | What it does | Keyboards that have it | Icon |
|---|---|---|---|
| `SETTINGS` | Open keyboard settings | All | `settings` |
| `ONE_HANDED` | Shrink the keyboard toward one side | SAM, SK, GB, HB, FL (`ToggleCompactLayout`), TK (keyboard position), OB, TYPA, IR (ParsKeyboard) | `back_hand` (verify) or custom |
| `COMPACT_TO_LEFT/RIGHT` | Move the one-hand layout to a side | FL | `align_horizontal_left` / `_right` |
| `FLOATING` | Detached, draggable keyboard | SAM, SK (Float), GB, HB, FL | `picture_in_picture_alt` |
| `SPLIT` | Split layout for landscape or tablets | SAM, SK (Thumb), HB, FL (`SplitLayout`/`MergeLayout`), FX (PR #847) | `vertical_split` |
| `RESIZE` | Drag handles to change height or position | SAM (Keyboard size), SK (Resize), GB (Resize), FL (`ToggleResizeMode`) | `aspect_ratio` |
| `LAYOUT_MODE` | Choose standard, one-hand, split or floating from one menu | SAM (Mode), SK (Modes) | `keyboard_alt` |
| `INCOGNITO` | No learning and no history | SK, HB, ASK, FL (via `TogglePersonalizedLearning`) | `domino_mask` (verify) / `visibility_off` |
| `AUTOCORRECT_TOGGLE` | Turn autocorrect on/off | SK, HB, FL | `spellcheck` |
| `LEARNING_TOGGLE` | Turn personalised learning on/off | FL | `psychology` |
| `THEMES` | Theme picker | SK, GB, FX (status area) | `palette` |
| `NEXT_LANGUAGE` / `LANGUAGE_PICKER` | Switch or choose the layout language | SK (Layout switcher), GB, FL (`SwitchToNext/PrevSubtype`, `ShowSubtypePicker`), UK (`switch_forward/backward`), TK (`SwitchLanguage`) | `language` |
| `IME_PICKER` / `PREV_IME` | System keyboard picker, or jump back to the previous keyboard | FL, UK (`change_method`, `change_method_prev`), TK (`SwitchIME`) | `keyboard` |
| `HIDE_KEYBOARD` | Close the keyboard | FL (`HideImeWindow`), UK (`hide_self`), TK (`HideKeyboard`) | `keyboard_hide` |
| `TOOLBAR_OVERFLOW` / `EDIT_TOOLBAR` | Open the "more" grid; drag items onto the bar | SAM (⋯, max ~7 icons), GB (Shortcuts grid, ~5–6 icons), SK (⋯), FL (`ToggleActionsOverflow`, `ToggleActionsEditor`), TYPA | `more_horiz` / `apps` / `edit` |

### 1d. Persian / Iranian specific (seen in Iranian keyboards and UK)
| Action key | What it does | Keyboards that have it | Icon |
|---|---|---|---|
| `ZWNJ` | Insert نیم‌فاصله (zero-width non-joiner) | TYPA, IR (Pegasus, Karen), UK (`zwnj` key value). Klid already has it on Shift+Space | custom (`space_bar` + dot) |
| `KASHIDA` | Stretch the word: ســـــلام | TYPA, IR (Karen, Comeback). Klid has it in Writing style | custom |
| `JALALI_DATE` | Insert today's date in Shamsi or Gregorian | TYPA. Klid already has it | `calendar_month` |
| `CALCULATOR` | Calculate inside the keyboard and send the result | TYPA | `calculate` |
| `TOTP_2FA` | Google Authenticator-compatible codes, encrypted on the device | TYPA | `shield_lock` |
| `QR_FROM_TEXT` | Make a QR code from text or a link | TYPA | `qr_code_2` |
| `CUSTOM_LINK` | User-defined toolbar buttons that open a link, with the user's own colour and letter | TYPA | `link` |
| `DIGITS_FA_EN` | Persian ↔ Latin digits (number row or conversion) | TYPA | `123` |
| `BIDI_MARKS` | Insert LRM/RLM; mirrored bracket legends | UK (`lrm`, `rlm`, `b(`…) | `format_textdirection_r_to_l` |
| `FLOATING_NOTE` | Floating notepad with a clock | IR (Pegasus) | `sticky_note_2` |
| `COUNTER` (صلوات‌شمار / tally) | Tap counter | IR (Pegasus) | `exposure_plus_1` |

Not added as rows (niche): HB `BACKGROUND_GATHERING` (gesture-data collection toggle), SK Account / Messaging Center, SAM Live message, UK `complete_first/second/third` (keys that accept a suggestion, useful as swipe actions).

### 1e. Design patterns worth copying (behaviour, not code)
- **Bar modes (HB `ToolbarMode`):** `EXPANDABLE` (suggestions, with a toggle to show tools), `TOOLBAR_KEYS` (tools only), `SUGGESTION_STRIP` (suggestions only), `HIDDEN`.
- **Pinned keys (HB):** tools pinned next to the suggestions, so they stay visible while typing.
- **Separate clipboard toolbar (HB):** inside the clipboard panel, by default: clear, ↑ ↓ ← →, undo, cut, copy, paste, select word, close.
- **Long-press secondary action per tool (HB):** for example clipboard→paste, copy→cut, paste→clipboard, undo↔redo, arrows→repeat. The user can remap both the tap and the long-press code.
- **Sticky + dynamic + hidden (FL `QuickActionArrangement`):** one sticky action (default voice) at the edge of the bar, a scrolling list of dynamic actions, and a hidden list. FL's default order: voice | floating, resize, undo, redo, clipboard, settings, media, compact, autocorrect, learning, ↑↓←→, clear primary clip, copy, cut, paste, select all, share, next language, delete, hide.
- **Repeatable actions (FL):** arrows, backspace, delete, undo and redo repeat while held.
- **Context limits (SAM):** some tools are hidden by field type (for example AR emoji in a search box). Klid already does this for incognito in password fields; the same idea fits GIF, stickers and translate.

---

## 2. Top 10 non-toolbar features for Klid Board
Excludes what Klid already has (themes, emoji search, clipboard history, Quick Info, app lock, translate, fancy text, date insert, one-hand, undo/redo, incognito, Jalali date, plus ZWNJ, swipe delete, space-cursor and the edit panel from `RESEARCH-2026-12.md` §0).

| # | Feature | Why for a Persian user | Seen in |
|---|---|---|---|
| 1 | **Text shortcuts / expansion** (type `;adr` → full address, shown as a strip chip) | Fast Persian phrases, greetings and addresses. Fits next to Saved texts | SAM (Smart typing → Text shortcuts), iOS (Text Replacement), TW, ASK (Quick text), UK (macros) |
| 2 | **Clipboard pin + auto-expiry + private clipboard + mask sensitive clips** | Stops OTPs and card numbers lingering. Android clipboards are readable by other apps | GB (unpinned clips expire after ~1 h), OB (configurable retention), TK (private clipboard not shared with the system), FX (`clipboardMaskSensitive`, pin/edit) |
| 3 | **Smart paste / OTP extraction**: latest clip as a chip; pull out codes, links, phone numbers and card numbers | Iranian banking SMS OTPs (رمز پویا) are the daily use case | GB (recent copy in strip), fcitx5-android-enhance fork (verification-code extraction) |
| 4 | **In-keyboard calculator** (Persian digits in and out: ۱۲۵+۷۵=۲۰۰) | Prices, splitting bills in chats | TYPA |
| 5 | **TOTP 2FA codes** encrypted on the device, behind the existing app lock | Pairs naturally with Quick Info + App lock | TYPA |
| 6 | **Finglish → Persian transliteration** (type `salam` → سلام) | Many users type Finglish on Latin layouts | Bazaar "Farsi keyboard – English to Persian" (Roman Farsi on/off) |
| 7 | **Gesture shortcuts on the keys**: two-finger swipe undo/redo, swipe left on keys to delete a word, swipe down to undo autocorrect, long-press return for a newline | Faster editing without opening panels | SAM (two-finger undo/redo), iOS (three-finger), FK/TW (swipe left delete, swipe right space/restore), TW (flick down undo autocorrect), TK (long-press return = newline) |
| 8 | **Extract text (OCR) + recent screenshots** | Copying card numbers or Persian text from images. Persian needs Tesseract `fas`, since ML Kit is Latin-only | SAM (Extract text), TYPA (recent screenshots) |
| 9 | **Floating / split / resize with live handles** | Big phones, tablets, landscape. The smart bar would carry the toggles | SAM, SK, GB, HB, FL |
| 10 | **QR code from text / link** (share as an image) | Quick sharing of links and Wi-Fi, common in Iranian keyboards | TYPA |

Honourable mentions: AI writing tools with the user's own API key (GB/SAM/iOS/GR/TW/SK Tone; opt-in, network); per-app keyboard tint (ASK); power-saving mode (ASK); offline Persian voice engine (fcitx5 FX fork uses sherpa-onnx); handwriting/sketch input (SAM, TK); user-defined link buttons on the bar (TYPA); encrypted backup of snippets, settings and codes (TYPA).

---

## 3. Licences (for ideas-only use)
| Project | Licence | Source |
|---|---|---|
| HeliBoard | GPL-3.0-only (SPDX header in `ToolbarUtils.kt`) | read only |
| OpenBoard | GPL-3.0 (Wikipedia); discontinued, succeeded by HeliBoard | read only |
| FlorisBoard | Apache-2.0 (file headers) | reusable with attribution |
| AnySoftKeyboard | Apache-2.0 (README via lexokeyboard comparison) | reusable with attribution |
| Simple Keyboard | Apache-2.0 (GitHub, F-Droid) | reusable with attribution |
| Unexpected Keyboard | GPL-3.0 (from memory, not re-verified this session) | read only |
| Thumb-Key | AGPL-3.0 (from memory, not re-verified) | read only |
| Fcitx5-Android | LGPL-2.1+ (from memory, not re-verified) | treat as read only |
| Samsung, SwiftKey, Gboard, iOS, Typewise, Fleksy, Grammarly, TYPA | proprietary | behaviour reference only |

## 4. Gaps
- Samsung has no single official "all toolbar buttons" page. The list above merges Galaxy user manuals (A25/A54/S26 FE) and Samsung support pages. Items vary by model, region and One UI version, and AI items (Writing assist) need One UI 6.1+.
- Gboard's toolbar items are from Android Authority, Chrome Unboxed and Google Help (writing tools). Google does not publish one complete list.
- SwiftKey: Microsoft's toolbar page still lists Chat/Tone, but Microsoft's newer Copilot FAQ (per sekin.in and itechguides, 2026) says the Copilot/Compose integrations were removed. Treat AI items in SwiftKey as unstable.
- Not checked: Gboard "scan text" in the toolbar, and Fleksy's current extension list (the 2025 article lists GIF, Numeric keypad, Editor, Launcher, Rainbow Pops, Invisible keyboard).

## Sources
- HeliBoard `ToolbarKey` enum: https://raw.githubusercontent.com/Helium314/HeliBoard/main/app/src/main/java/helium314/keyboard/latin/utils/ToolbarUtils.kt
- FlorisBoard default quick actions: https://raw.githubusercontent.com/florisboard/florisboard/main/app/src/main/kotlin/dev/patrickgold/florisboard/ime/smartbar/quickaction/QuickActionArrangement.kt
- FlorisBoard `ImeActions`: https://raw.githubusercontent.com/florisboard/florisboard/main/app/src/main/kotlin/dev/patrickgold/florisboard/ime/keyboard3/ImeActions.kt
- Unexpected Keyboard key values: https://raw.githubusercontent.com/Julow/Unexpected-Keyboard/master/doc/Possible-key-values.md
- Thumb-Key README: https://github.com/dessalines/thumb-key/blob/main/README.md ; KeyAction list: https://github.com/dessalines/thumb-key/issues/1708 ; https://github.com/dessalines/thumb-key/issues/1838
- Fcitx5-Android UI (text editing, status area): https://deepwiki.com/fcitx5-android/fcitx5-android/4.2-status-and-text-editing-windows ; split PR: https://github.com/fcitx5-android/fcitx5-android/pull/847 ; enhance fork: https://github.com/Heavrnl/fcitx5-android-enhance
- AnySoftKeyboard: https://github.com/AnySoftKeyboard/AnySoftKeyboard ; https://f-droid.org/packages/com.menny.android.anysoftkeyboard/
- Simple Keyboard: https://github.com/rkkr/simple-keyboard
- OpenBoard: https://en.wikipedia.org/wiki/OpenBoard_(keyboard) ; v1.4.5 notes: https://github.com/openboard-team/openboard/releases/tag/v1.4.5
- Samsung toolbar: https://www.samsung.com/us/support/answer/ANS10001592 ; https://www.samsung.com/us/support/answer/ANS10002366/ ; A25 manual: https://kms-assets.tracapis.com/assets/products/product-assets/SAM_A256_EN_UG_OS14_121523_FINAL.PDF ; S26 FE manual: https://www.consumercellular.com/api/assets/custom-content/manuals/Samsung_Galaxy_S26_FE_UG_EN.pdf ; Writing assist: https://www.samsung.com/us/support/answer/ANS10000943 ; two-finger undo, Samsung Pass: https://news.samsung.com/global/how-to-get-the-best-out-of-samsung-keyboard
- SwiftKey toolbar: https://support.microsoft.com/en-us/swiftkey-keyboard/how-do-i-access-toolbar-in-microsoft-swiftkey-keyboard ; Copilot removal: https://sekin.in/how-to-access-bing-search-in-swiftkey-right-now-and-what-happened-to-bing-ai-chat
- Gboard: https://www.androidauthority.com/gboard-features-3533885 ; https://chromeunboxed.com/gboards-extended-toolbar-options-just-received-an-appealing-redesign/ ; writing tools: https://support.google.com/gboard/answer/16515540
- iOS: https://support.apple.com/guide/iphone/select-and-edit-text-iph1a9cae52c/ios ; HIG gestures: https://developer.apple.com/design/human-interface-guidelines/gestures ; Writing Tools: https://developer.apple.com/videos/play/wwdc2024/10168
- Typewise: https://play.google.com/store/apps/details?id=ch.icoaching.wrio ; Fleksy: https://play.google.com/store/apps/details?id=com.syntellia.fleksy.keyboard ; Grammarly: https://support.grammarly.com/hc/en-us/articles/360041391992
- Iranian: Typa https://cafebazaar.ir/app/ir.typa.keyboard ; Pegasus Board https://cafebazaar.ir/app/pegasus.board?l=en ; Karen keyboard https://cafebazaar.ir/app/karenpardazesh.app.keyboard ; ParsKeyboard https://cafebazaar.ir/app/ir.parstheme.keyboard?l=en ; Ziipin Farsi Keyboard https://cafebazaar.ir/app/com.ziipin.softkeyboard.iran?l=en ; Finglish keyboard https://cafebazaar.ir/app/com.keyboardstyle.easypersian.keyboard ; Ilk keyboard https://cafebazaar.ir/app/com.ilkkeyboard.inputmethod
