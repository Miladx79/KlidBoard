# Klid Board: keyboard feature survey, round 2 (2026-12-17)

Research only. Nothing in the repo was changed. This file builds on `docs/RESEARCH-keyboards.md` (2026-12-08) and `docs/RESEARCH-2026-12.md` (2026-12-10). It lists only features that Klid Board **does not already have**.

To check that, I read the brief's list of existing features plus `README.md` and `docs/CHANGELOG.md` up to 3.17.0. Already shipped and therefore excluded:
- themes, skins and key shapes; smart bar; emoji search
- clipboard with pins, filters and expiry; smart paste chip
- voice typing with voice commands; translate; Finglish → Persian
- Quick Info; TOTP / Authenticator; app lock; QR generator
- text shortcuts; saved texts; one-hand mode; manual and automatic incognito
- custom key sounds; vibration strength; bottom-row editor
- Jalali date; calculator button; undo/redo buttons
- ZWNJ on Shift+Space; space-bar cursor; backspace swipe; digit hints on the top row
- fancy text and kashida; kaomoji; backup

**Difficulty** means building it **offline, in Java, on Klid Board's legacy-`KeyboardView` IME**:
- **E** = about a day
- **M** = a few days
- **H** = a week or more, or it needs a model, dictionary or large assets

**Licences (ideas only):** HeliBoard, Unexpected Keyboard, OpenBoard, Fossify and LeanType are GPL-3.0. Thumb-Key is AGPL-3.0. FUTO Keyboard uses the "Source First" licence. **Their code can't be copied into Klid Board. The ideas below are to be reimplemented from scratch.**

Sources are numbered [n] and listed at the end. "Who has it" names the keyboards I saw documented in a source. A keyboard missing from a row may still have the feature.

---

## A. Top 15 picks (ranked by value to a Persian/English daily user ÷ effort)

| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| 1 | **Automatic half-space and Persian normalisation**, plus a one-tap "tidy text" | Persian Keyboard (iOS), Preener, Paknevis keyboard, Ravaan (Windows), Virastar rules | «می شود» → «می‌شود», «کتاب ها» → «کتاب‌ها», «بزرگ ترین» → «بزرگ‌ترین», ي/ك → ی/ک as you type. A "tidy" button applies Virastar-style rules to the whole field: « » quotes, ، ؛, spacing around punctuation, a single «…», «ه ی» → «هٔ». | M | [60][61][62][58][63] |
| 2 | **Wrong-layout fixer** | Ravaan, NeveshtYar (browser) | Detects «hdvhk» (Persian typed on the English layout) → «سلام», and the reverse. Shows a chip; one tap rewrites the last word or the selection. | E | [58][59] |
| 3 | **Flick down on a key for its digit or symbol** | Gboard (2025), iPad keyboard, Unexpected Keyboard | A short downward flick on a letter types its hint symbol, e.g. q→1. Faster than long-press, and makes hiding the number row painless. | M | [1][38] |
| 4 | **Undo autocorrect, and swipe right to restore deleted text** | Typewise, Gboard (backspace after a correction) | Backspace right after an autocorrect, or a "↶ original" chip, restores what was typed and stops relearning it. After a backspace-swipe, swiping right brings the deleted text back. | E | [41][42] |
| 5 | **Inline emoji suggestions, ":" inline emoji search and an offline "Emojify" button** | Gboard, Samsung, Fleksy, Chrooma, HeliBoard 3.6 (":" search), Yandex and ML Kit (Emojify) | Typing «خنده» offers 😂 in the strip. `:قلب` searches inline without opening the panel. Emojify appends matching emoji to keywords in the message, using the bundled CLDR fa/en map. | E | [15][43][44][29][45] |
| 6 | **Screenshots and images in the clipboard, with image paste** | Gboard, SwiftKey, Samsung | A recent screenshot or copied image appears as a clip. Tapping it sends it through `commitContent` to Telegram, WhatsApp and similar apps. | M | [4][22] |
| 7 | **Inline Pinglish chip on the English layout** | Farsi Nevis (iOS), Gboard "Persian, Transliteration", iOS 26 Arabizi | While you type Latin letters, a chip shows the Persian version, e.g. salam → «سلام». Tapping it swaps the word, with no switch to a separate tool. Reuses the existing offline Finglish converter. | M | [64][12][51] |
| 8 | **Per-app memory** for language and layout (optionally theme and mode too) | HeliBoard 3.6, LeanType (per-app profiles) | The keyboard opens in Persian in Telegram, English in Gmail, number pad in a banking app, as last used in that app. | E | [29][57] |
| 9 | **Inline math and unit conversion on "="** | LeanType, Ravaan, Sogou (formula completion) | Typing `1200*1.09=` or `۱۲×۵=` offers the result as a chip. `5km=` offers mi/m. Offline and rule-based. The existing calculator becomes automatic. | E | [57][58][49] |
| 10 | **Number → Persian words, Rial/Toman, and typed date conversion** | Paknevis (number conversion), Ravaan (Jalali expander) | `125000` → chips «صد و بیست و پنج هزار», «۱۲۵٬۰۰۰», «۱۲٫۵ هزار تومان». A typed `1404/09/26` offers the Gregorian date, and the reverse. | E | [62][58] |
| 11 | **Glide (swipe) typing, Persian and English** | Gboard, SwiftKey (Flow through space), Samsung, Yandex, FUTO, Paknevis, Persian Swipe (iOS) | Draw words. Needs a word list with frequencies per language. SwiftKey's "flow through space" chains words without lifting the finger. | H | [21][25][62][66] |
| 12 | **Offline "scan text" (OCR) into the field** | Samsung (Text extractor), Gboard (Scan text), Sogou (photo input) | A camera viewfinder in the keyboard reads a sign or card and pastes the text. Klid already has a camera viewfinder for QR codes. Latin text: ML Kit Text Recognition. Persian: Tesseract `fas`. | M–H | [16][49] |
| 13 | **Floating and split keyboard modes** | Samsung, SwiftKey, FUTO, Baidu, Sogou, Chrooma, HeliBoard | Floating: drag, resize, set transparency, dock back. Split: for landscape, tablets and foldables. | Float H / Split M | [14][28][48] |
| 14 | **Voice clean-up: filler removal plus a personal correction list** | Gboard Rambler, Grammarly, Xiaomi, Sogou, Simeji | After dictation, removes «اِ», «امم», «یعنی…» and repeats, and adds punctuation. A user list fixes words the recogniser keeps getting wrong, e.g. names and brands. Rule-based, on top of the existing voice page. | E–M | [7][8][55][50] |
| 15 | **Text → sticker / BigMoji** | Bobble (PopText, BigMoji), Simeji (stamp conversion), SwiftKey (AI stickers), Hazhirnet (sticker maker) | Renders the typed Persian text, or one emoji, as a styled PNG or WebP sticker with Klid's fonts and colours, and sends it with `commitContent`. Offline. Text-to-sticker is not AI-generated. | M | [46][47][24][65] |

### How to build the top 15 (short notes)
1. **Auto half-space and normalisation.**
   - When space or punctuation is committed, look at the last token with `getTextBeforeCursor(64)`.
   - Rules: `^(ن?می) (\S)` → `$1\u200C$2`. Suffixes `ها|های|هایی|تر|ترین|ام|ات|اش|ای|ایم|اید|اند` after a space → ZWNJ.
   - Guard against false hits with a small allow-list, e.g. «میز», «میخ», «میل», «میوه».
   - Show the change as a suggestion first. Add a setting "fix automatically".
   - The "tidy" button applies the same rules to the whole text: `getExtractedText` → `setComposingRegion` / `commitText`.
2. **Wrong-layout fixer.** Use a static QWERTY↔ISIRI 9147 map. Trigger when a Latin token isn't in the English word list (Klid already has ENABLE) but its mapped form is a known Persian word, or the reverse.
3. **Flick.**
   - In the `KeyboardView` touch handler, use down-swipe dy > threshold within the key bounds, plus a short duration.
   - Commit the key's popup or hint character instead of the base letter.
   - Give the user a sensitivity setting, because flick conflicts with glide typing if glide is added later.
4. **Undo autocorrect.** Store the last `(original, replacement, position)`. If the next key is backspace, restore the original and add it to the "don't correct" list. For restore-after-delete, keep the last deleted string in a buffer.
5. **Inline emoji.** Index the CLDR annotations Klid already ships by keyword and look up the current word. ":" mode turns on when the token starts with `:`.
6. **Image clips.**
   - Android 10+: no screenshot broadcast exists, so poll MediaStore for `RELATIVE_PATH LIKE '%Screenshots%'` when the keyboard opens and show items newer than N minutes.
   - Send with `InputConnectionCompat.commitContent` plus a `FileProvider` URI. That file provider already exists for QR sharing.
   - Honour `EditorInfoCompat.getContentMimeTypes`.
7. **Pinglish chip.** Run the existing offline Finglish converter on the current Latin token after each key. Show the result only when it hits the Persian dictionary.
8. **Per-app memory.** Key prefs by `EditorInfo.packageName` and restore them in `onStartInputView`.
9. **Inline math.** A tiny shunting-yard evaluator that accepts Persian digits and × ÷. Unit tables stay offline. Currency needs network, so treat it as optional.
10. **Number to words.** Port a Persian num2words routine: write it yourself or use one under MIT, checking its licence first. A Jalali↔Gregorian routine already exists in Klid.
11. **Glide.** Use the permissive sources from the 2026-12-10 report: wmkeyboard (MIT), FlorisBoard's `StatisticalGlideTypingClassifier` (Apache-2.0) and AnySoftKeyboard's `GestureTypingDetector` (Apache-2.0). Persian needs a frequency list, e.g. built from a CC-licensed corpus.
12. **OCR.** ML Kit Text Recognition v2 has no Persian, so use Tesseract4Android (Apache-2.0) with `fas.traineddata`, a download of roughly 1–15 MB. Offer it as an optional download.
13. **Float and split.**
    - Float: `onComputeInsets` with `TOUCHABLE_INSETS_REGION`, plus a drag handle that moves the panel.
    - Split: shift `Key.x` values into two halves.
14. **Voice clean-up.** Run a regex filler list on each final result. The correction list is a `Map<String,String>` applied after recognition.
15. **Stickers.** Draw `StaticLayout` text onto a `Bitmap` with the theme's font and colours, then compress it to WebP or PNG and send it through `commitContent`. BigMoji is the same, drawing one emoji at 512 px.

---

## B. Full idea list by theme (top-15 items marked ★)

### B1. Typing and correction
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★3 | Flick down for digit/symbol | Gboard, iPad, Unexpected Keyboard | See A. | M | [1][38] |
| ★4 | Undo autocorrect / restore deleted text | Typewise, Gboard | See A. | E | [41][42] |
| ★11 | Glide typing (fa/en) + flow through space | Gboard, SwiftKey, Samsung, Yandex, FUTO, Paknevis | See A. | H | [21][25][62] |
| 16 | **Next-word prediction that learns** (n-gram, personal) | SwiftKey, FUTO (transformer), Gboard, Baidu (whole-sentence prediction) | Suggests the next word before you type it, learned on the device. Klid has old word suggestions; this upgrades them. | M | [21][25][48] |
| 17 | **Smart Compose / inline completion** (grey ghost text) | Gboard, iOS 17+ | Shows the rest of the word or phrase inline; space or tab accepts it. Uses the composing text with a span colour. | M | [10][52] |
| 18 | **Swipe up = capital, swipe down = lowercase** on a letter | Typewise | Capitalises a single letter without Shift. For English. | E | [41] |
| 19 | **Capitalise suggestions when Shift is pressed** | HeliBoard 3.3 | Shift turns the strip's suggestions into Title or UPPER case. | E | [31] |
| 20 | **Shift on selected text cycles the case** (upper → lower → Title) | HeliBoard, Ravaan | Pressing Shift with text selected cycles its case. | E | [58] |
| 21 | **Contextual Quick Info suggestions** | iOS ("My number is" → your number; "I'm at" → location) | Typing «شمارم»/«ایمیلم»/«آدرسم»/«شبا» offers the matching saved Quick Info item as a chip. Locked categories ask for unlock first. | E | [52] |
| 22 | **Installed-app and contact names in suggestions** | HeliBoard 3.1 (app names), Gboard Rambler (contacts, planned) | Learns proper names you type often. Contacts need the READ_CONTACTS permission, so make it opt-in. | M | [32][8] |
| 23 | **Offensive-word filter** for suggestions, plus a blocklist | Hazhirnet کیبورد فارسی, Chrooma (word blacklist) | Never suggests profanity. The user can block any word. | E | [65][44] |
| 24 | **Domain dictionaries** (medical, legal, programming) | Sogou (doctor and lawyer modes), Baidu (legal) | Downloadable word packs for professionals, with abbreviation expansion. | M | [49] |
| 25 | **Delete everything with one flick** | Simeji (flick backspace left = clear all) | Swipe backspace hard left to clear the field, with undo. | E | [47] |
| 26 | **Two-finger trackpad selection** | iOS, Samsung (keyboard swipe controls) | Long-press space for the trackpad, then touch with a second finger to start selecting. | M | [53][14] |
| 27 | **Fleksy-style whole-keyboard gestures** (optional mode) | Fleksy | Swipe right anywhere = space, swipe left = delete word, swipe down = next suggestion. | M | [43] |
| 28 | **Wrap the selection in brackets or quotes** | HeliBoard 3.7 | With text selected, typing `(` `«` `"` wraps the selection instead of replacing it. | E | [30] |

### B2. Clipboard
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★6 | Screenshots and images as clips | Gboard, SwiftKey, Samsung | See A. | M | [4][22] |
| 29 | **Clipboard search** | FUTO (2025) | A search field over clipboard history. Klid has filters but no full-text search. | E | [26] |
| 30 | **Reorder pinned clips** (drag) | SwiftKey | Puts your most-used pins first. | E | [22] |
| 31 | **Paste keeping formatting** (bold, links) | Gboard beta 18.8 | A second paste option uses `performContextMenuAction(android.R.id.paste)`, so rich text survives. Klid already has "paste as plain text". | E | [3] |
| 32 | **Pinned clips shown last, and unpinned clips survive restart** | HeliBoard 3.6 | Small display options for the clipboard. | E | [29] |
| 33 | **Quick Insert hub** | Gboard (2026 beta) | One sheet with the latest screenshot, latest copy, recent photos, a contact card, voice and writing tools. | M | [9] |
| 34 | **Cross-device clipboard** | SwiftKey (Windows sync), Sogou (Android↔Windows, no login) | **Needs network.** Out of scope for an offline build; listed for completeness. | H | [22][49] |

### B3. Gestures and layout
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★13 | Floating and split modes | Samsung, SwiftKey, FUTO, Baidu, Sogou | See A. | H / M | [14][28][48] |
| 35 | **Swipe space down to hide the keyboard** | HeliBoard 3.3 | A vertical swipe on space collapses the keyboard. | E | [31] |
| 36 | **Key macros** (one key sends a sequence, e.g. Ctrl+A then Ctrl+C) | Unexpected Keyboard | Custom keys and swipe shortcuts that run several actions. Extends Klid's custom keys. | M | [37] |
| 37 | **Eight-direction corner swipes per key** (user-assignable) | Unexpected Keyboard, Thumb-Key | Each key gets up to eight swipe symbols. A power-user layout. | M | [38][39] |
| 38 | **Separate height for folded and unfolded** (plus landscape) | HeliBoard 3.2 | Keeps the keyboard comfortable on foldables. | E | [33] |
| 39 | **Physical keyboard support** (layout map, shortcut bar) | FlorisBoard 0.5 | Typing Persian on a Bluetooth keyboard through Klid. | M | [36] |
| 40 | **Two-finger swipe left = undo** | Samsung | A gesture version of the undo button. | M | [Samsung page in 2026-12-08 report] |

### B4. AI and writing (offline where possible)
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★14 | Voice clean-up plus correction list | Gboard Rambler, Grammarly, Xiaomi, Sogou, Simeji | See A. | E–M | [7][8][55][50] |
| 41 | **Formal ↔ colloquial Persian converter** (محاوره ↔ رسمی) | none found (Persian-specific idea; nearest are Samsung/SwiftKey/Gboard tone tools) | «میخوام برم خونه» ↔ «می‌خواهم به خانه بروم». Rule-based and offline for common verbs and pronouns. | M | [17][23] |
| 42 | **On-device AI writing tools through ML Kit GenAI** (Proofread, Rewrite: Elaborate, Emojify, Shorten, Friendly, Professional, Rephrase; Summarize) | Gboard (on-device), Samsung Writing Assist, Apple Writing Tools | Gemini Nano runs through AICore and works without a network, but only on supported phones such as Pixel and recent Samsung models. **Languages: en, ja, ko, fr, de, it, es. No Persian**, so English text only. | M | [5][68] |
| 43 | **Tone check** ("this sounds harsh") | Grammarly (tone detector), Simeji (warning before sending) | A local word list warns before sending insulting or all-caps text. | E–M | [55][47] |
| 44 | **Saved custom AI modes** with the user's own API key (optional, online) | Typesmith, LeanType, KeyShift | The user saves prompts such as "reply politely in Persian". **Needs network**, so it's an opt-in flavour only. | M | [56][57] |
| 45 | **Bullet / table formatting of selected text** | Samsung One UI 8.5 | Turns lines into "• item" lists or aligned columns. A simple version works offline. | E | [18] |
| 46 | **Smart reply chips from copied text** | Gboard, Bobble, Simeji, Baidu ("high-EQ reply") | Suggests replies to a message you copied. Needs an LLM: use ML Kit on supported devices (English only) or online. | H | [6][46] |

### B5. Privacy and security
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| 47 | **A no-INTERNET build flavour** ("Klid Offline") | FUTO, Typewise Offline | A second APK without the INTERNET permission, so users can verify that nothing leaves the phone. Online translate and Finglish-English are left out. | E (build flavour) | [25][70] |
| 48 | **Sensitive-paste warning** | Simeji's warning feature (closest match) | Warns before pasting a card number, a Sheba number or a 12-word seed phrase into a chat app. Reuses Quick Info's detectors (BIN, Sheba, wallet addresses). | E | [47] |
| 49 | **Inline autofill chips** from password managers (API 30+) | FlorisBoard, HeliBoard (dismiss button) | Shows Bitwarden or Google Password Manager suggestions in the strip. | M | [35][29] |
| 50 | **Privacy dashboard and panic wipe** | none found (idea) | One page shows everything stored (learned words, clips, emoji history, Quick Info count) and clears any of it, or all of it, with app-lock confirmation. | E | — |

### B6. Look and customisation
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| 51 | **Theme from a photo: auto colours plus blur and transparency** | FUTO 0.1.27, Sogou/Baidu (AI skin) | Picking a photo derives key and label colours automatically and adds a blur slider. Klid has photo backgrounds; auto-palette and blur are new. | M | [27][48] |
| 52 | **Day/night schedule** (time-based or low-light theme switch) | FlorisBoard 0.5, Chrooma (night mode) | Switches theme at set times or at sunset. | E | [36][44] |
| 53 | **Per-app colour ("chameleon")** | Chrooma, AnySoftKeyboard, کیبورد آگاه | Tints the keyboard with the current app's primary colour. | M | [44][40][67] |
| 54 | **Frosted / liquid-glass keys** | Baidu (Android 15+) | Translucent blurred key surfaces, using `RenderEffect` on API 31+. | M | [48] |
| 55 | **Import a TTF/OTF key font** | FlorisBoard 0.5 | The user's own font for key labels, alongside Klid's five bundled fonts. | E | [35] |
| 56 | **Animated or video background, GIF** | FlorisBoard 0.5 (GIF backgrounds), Simeji (video) | A moving background, battery-aware. | M | [35][47] |
| 57 | **Typing effects** (hearts or stars from keys) | Simeji (input effects), Bobble | A particle animation on key press. Optional, battery-aware. | M | [47] |
| 58 | **Emoji size slider** | Gboard (2026) | Larger emoji with fewer per row, e.g. five to nine per row. | E | [2] |
| 59 | **Emoji description on long-press** | HeliBoard 3.3 | Shows the CLDR name, e.g. «اشک شادی», on long-press in the emoji panel. | E | [31] |
| 60 | **High-contrast keyboard** (accessibility) | Samsung | A ready-made yellow-on-black or black-on-white skin. | E | [14] |
| 61 | **Share a theme as a QR code or file** | FlorisBoard (theme extensions) | Exports the current skin as JSON. Klid's QR generator can show it, and another phone imports it by scanning. | E | [35] |
| 62 | **Emoji pairs / Emoji Kitchen-style combos** | Gboard, Samsung, Bobble (BigMoji combo), Apple Genmoji | Combines two emoji into one sticker. Needs licensed art, or a simple "overlay two emoji" render; real Kitchen art is Google's. | H | [5][19][46][54] |

### B7. Productivity
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★9 | Inline math and units | LeanType, Ravaan, Sogou | See A. | E | [57][58][49] |
| ★12 | Offline OCR scan | Samsung, Gboard, Sogou | See A. | M–H | [16][49] |
| ★15 | Text → sticker / BigMoji | Bobble, Simeji, SwiftKey | See A. | M | [46][47][24] |
| 63 | **Scratch-pad note in the keyboard** | Baidu (quick notes) | A draft area that survives app switches; you write once and paste anywhere. | E | [48] |
| 64 | **Templates with variables** (`{date}`, `{name}`, `{clip}`) | Simeji (set phrases), Baidu (ready phrases) | Saved texts fill in today's Jalali date, the latest clip and similar values when inserted. | E | [47][48] |
| 65 | **Handwriting input (Persian + English)** | Gboard, Samsung, Baidu, Sogou | Write with a finger or S Pen. **ML Kit Digital Ink supports `fa`** and works offline after a one-time model download. | M | [11][20][69] |
| 66 | **Local typing stats and speed test** | Simeji (speed test), SwiftKey (stats) | Words per minute, words typed and time saved by shortcuts. Kept on the device. | E | [47] |
| 67 | **Automation keys** (broadcast intents for Tasker and similar) | HeliBoard 3.3 | A key fires an Android intent, e.g. toggle Wi-Fi or run a Tasker task. | E | [31] |
| 68 | **Share a contact or location from the keyboard** | Gboard Quick Insert (contacts), iOS ("I'm at") | Sends a vCard, or a map link to the current location. Needs a permission and is opt-in. | M | [9][52] |

### B8. Persian-specific
| # | Feature | Who has it | What it does | Diff. | Sources |
|---|---|---|---|---|---|
| ★1 | Auto half-space, normalisation and "tidy text" | Persian Keyboard (iOS), Preener, Paknevis, Virastar | See A. | M | [60][61][62][63] |
| ★2 | Wrong-layout fixer | Ravaan, NeveshtYar | See A. | E | [58][59] |
| ★7 | Inline Pinglish chip | Farsi Nevis, Gboard translit, iOS Arabizi | See A. | M | [64][12][51] |
| ★10 | Number → words, Rial/Toman and date conversion | Paknevis, Ravaan | See A. | E | [62][58] |
| 69 | **Persian spell checker** (red underline plus a fix strip) | Paknevis keyboard | Flags misspelled words against a Persian word list. Could also register as an Android `SpellCheckerService`. | M | [62] |
| 70 | **Persian phonetic layout** (ش on s, etc.) | Gboard "Persian, Transliteration" (similar), AnySoftKeyboard Pinglish layout | An extra layout for people who don't know ISIRI 9147. | E | [12] |
| 71 | **Dari / Afghan Persian layout and spellings** | Gboard, iOS (Persian (Afghanistan)) | Adds Afghan users. | E | [12] |
| 72 | **Bilingual auto-detect strip** | iOS 26 (Arabic + English multiscript) | On the Persian layout, if the token is a Latin word typed by mistake, offer the English fix (see ★2). On the English layout, offer the Persian equivalent. | M | [51] |
| 73 | **Persian handwriting** | ML Kit `fa` | Same as #65, highlighted because no Bazaar keyboard I checked offers it. | M | [69] |
| 74 | **Persian glide typing** | Paknevis, Persian Swipe (iOS) | The Persian part of ★11. | H | [62][66] |

**Not counted (needs a camera model or the cloud, or isn't worth it):** Gboard sign-to-text, which reads American Sign Language through the camera [71], and generative image or sticker AI (SwiftKey, Simeji, Baidu, Sogou) [24][47][48][49]. Both need the cloud.

---

## C. Notes and caveats
- **Gemini Nano writing tools don't cover Persian.** ML Kit GenAI Rewriting and Proofreading list en, ja, ko, fr, de, it and es only [68]. Any Persian "AI" in an offline Java build has to be rule-based (items ★1, 41, 43) or online and opt-in (item 44).
- **ML Kit's Digital Ink and Text Recognition** are Google SDKs: free, but closed. They pull in Play services or bundled models and add APK size. Tesseract4Android is Apache-2.0 if you want everything open.
- **Virastar** (the JS rule set at [63]) is a good reference for normalisation rules. I did not check its licence, so read the rules and reimplement them rather than copying code until that's checked.
- **Items to verify against the current code before building:**
  - #16: how good the existing word suggestions are.
  - #31: whether "paste" already keeps formatting.
  - #36: whether custom keys can already chain actions.
- **Sources I relied on from the earlier report but did not re-open this time:** LeanType FEATURES.md [57], and Samsung's two-finger undo (#40).

---

## Sources
1. Gboard flick to symbol: https://www.androidpolice.com/gboards-new-flick-gesture-makes-symbol-typing-breeze/
2. Gboard emoji size: https://9to5google.com/2026/08/19/gboard-emoji-size-setting
3. Gboard paste with formatting (beta): https://www.androidauthority.com/google-gboard-clipboard-preserve-paste-formatting-apk-teardown-3737627
4. Gboard screenshots in clipboard: https://www.makeuseof.com/change-these-gboard-settings-android
5. Gboard on-device writing tools and Emoji Kitchen browse: https://blog.google/products/android/new-android-features-september-2025
6. Gboard writing tools / smart reply (Gemini Intelligence): https://support.google.com/gboard/answer/17470061?hl=en
7. Gboard Rambler: https://support.google.com/gboard/answer/17468539?hl=en
8. Rambler correction list and contacts (beta): https://gadgetsnow.indiatimes.com/tech-news/gboard-beta-shows-rambler-learning-your-corrections-and-contact-names/articleshow/135656025.cms
9. Gboard Quick Insert: https://www.androidheadlines.com/2026/08/gboard-tests-a-quick-insert-tool-for-easier-content-sharing-on-android.html
10. Gboard Smart Compose: https://support.google.com/gboard/answer/7068415
11. Gboard handwriting: https://support.google.com/gboard/answer/9108773?hl=en
12. Gboard "Persian, Transliteration": https://support.google.com/gboard/answer/6380730 and https://learnfarsi.app/blog/persian-keyboard-android
13. Gboard advanced voice typing: https://support.google.com/gboard/answer/11197787
14. Samsung Keyboard (Galaxy Store: swipe controls, split, floating, high contrast): https://galaxystore.samsung.com/detail/com.samsung.android.honeyboard
15. Samsung Keyboard settings (emoji and sticker suggestions): https://www.samsung.com/us/support/answer/ANS10002016
16. Samsung text extractor: https://sammyguru.com/samsung-keyboard-guide-everything-you-need-to-know/
17. Samsung Writing Assist (One UI 8): https://news.samsung.com/us/how-to-use-the-latest-samsung-galaxy-ai-features-on-one-ui-8/
18. Writing Assist bullets and table (One UI 8.5): https://samscopes.com/galaxy-ai-writing-assist/
19. Samsung emoji pairs: https://www.samsung.com/us/apps/one-ui/features/4-1-1/
20. Samsung handwriting mode: https://www.samsung.com/us/support/answer/ANS10001592
21. SwiftKey Flow through space and predictions: https://www.makeuseof.com/swiftkey-features-gboard-still-doesnt-have
22. SwiftKey clipboard (reorder, images, Windows sync): https://www.androidpolice.com/i-tried-swiftkey-for-month-made-me-want-to-ditch-gboard
23. SwiftKey Tone: https://support.microsoft.com/en-us/swiftkey-keyboard/how-to-use-tone-in-microsoft-swiftkey-keyboard
24. SwiftKey AI stickers: https://support.microsoft.com/en-us/swiftkey-keyboard/how-to-use-stickers-with-your-microsoft-swiftkey-keyboard
25. FUTO Keyboard: https://keyboard.futo.org/
26. FUTO releases (clipboard search): https://github.com/futo-org/android-keyboard/releases
27. FUTO 0.1.27 (custom theme from image, blur): https://github.com/futo-org/android-keyboard/releases/tag/0.1.27
28. FUTO actions (standard / one-hand / split / float): https://docs.keyboard.futo.tech/actions/supportedactions
29. HeliBoard 3.6-beta1 (inline ":" emoji search, per-app language, clipboard options, dismiss inline suggestions): https://github.com/HeliBorg/HeliBoard/releases/tag/v3.6-beta1
30. HeliBoard 3.7-beta1 (wrap selection in braces): https://github.com/Helium314/HeliBoard/releases
31. HeliBoard 3.3-beta1 (capitalise suggestions, broadcast keys, emoji descriptions, hide on vertical space swipe): https://github.com/HeliBorg/HeliBoard/discussions/1872
32. HeliBoard 3.1-beta1 (app-name suggestions): https://github.com/HeliBorg/HeliBoard/releases/tag/v3.1-beta1
33. HeliBoard 3.2-beta1 (toolbar modes, height scales): https://github.com/HeliBorg/HeliBoard/discussions/1672
34. HeliBoard 3.5 (haptics on swipes): https://github.com/HeliBorg/HeliBoard/releases/tag/v3.5
35. FlorisBoard v0.5 themes (fonts, backgrounds) and 2025 review (inline autofill): https://docs.florisboard.org/themes and https://github.com/florisboard/florisboard/discussions/3175
36. FlorisBoard v0.5.0-beta02 (time-based theme, physical keyboard): https://github.com/florisboard/florisboard/releases/tag/v0.5.0-beta02
37. Unexpected Keyboard key macros: https://github.com/Julow/Unexpected-Keyboard/blob/master/doc/Possible-key-values.md
38. Unexpected Keyboard corner swipes and circle gestures: https://github.com/Julow/Unexpected-Keyboard and https://deepwiki.com/Julow/Unexpected-Keyboard/2.2-input-processing-pipeline
39. Thumb-Key: https://github.com/dessalines/thumb-key/blob/main/README.md
40. AnySoftKeyboard (per-app tint, power saving): https://github.com/AnySoftKeyboard/AnySoftKeyboard
41. Typewise gestures: https://play.google.com/store/apps/details?id=ch.icoaching.wrio and https://www.typewise.app/blog/smartphone-texting-tips-typewise-gifs
42. Typewise autocorrect undo: https://www.typewise.app/blog/inside-the-ai-how-we-build-our-autocorrect-emoji-and-text-prediction-engine
43. Fleksy gestures and emoji suggestions: https://play.google.com/store/apps/details?hl=en_US&id=com.syntellia.fleksy.keyboard
44. Chrooma (emoji suggestions, blacklist, clipboard pins, night mode): https://www.androidpolice.com/2017/01/12/chrooma-keyboard-4-adds-gif-search-colored-navbar-emoji-suggestions-word-blacklist/ and https://alternativeto.net/software/chrooma-keyboard/about/
45. Yandex Keyboard (YandexGPT fix, improve, Emojify): https://yandex.ru/company/news/01-04-07-2024
46. Bobble (PopText, BigMoji, AI reply, summary): https://play.google.com/store/apps/details?hl=en&id=com.touchtalent.bobbleapp and http://www.bobble.ai/en/download-latest-apk
47. Simeji (flick delete-all, warning feature, clipboard 2025, stamp conversion, input effects, speed test): https://simeji.me/blog/details/16111 , https://apps.apple.com/jp/iphone/story/id1526110876?l=en-US , https://simeji.me/guide
48. Baidu IME (liquid glass, floating keyboard, ready phrases, AI skin, quick notes): https://m.app.mi.com/details?id=com.baidu.input
49. Sogou (mobile changelog, cross-device copy, doctor and lawyer modes, formula completion): https://shouji.sogou.com/log.php , https://app.mi.com/details?id=com.sohu.inputmethod.sogou , https://pinyin.sogou.com/changelog.php
50. Xiaomi keyboard (AI chat, translation, voice clean-up): https://news.qq.com/rain/a/20260331A01QKP00 and https://web.vip.miui.com/page/info/mio/mio/detail?postId=52648818
51. iOS 26 Arabizi and Arabic–English multiscript keyboard: https://developer.apple.com/videos/play/wwdc2025/222/
52. iOS predictive text (number, location): https://support.apple.com/guide/iphone/use-predictive-text-iphd4ea90231/ios
53. iOS trackpad selection: https://www.cloudspress.com/how-to-easily-customize-your-iphone-keyboard-settings/
54. iOS 26 Genmoji combine: https://www.macrumors.com/guide/ios-26-apple-intelligence-features/
55. Grammarly speech-to-text clean-up and tone detector: https://support.grammarly.com/hc/en-us/articles/50343460281101-Introducing-speech-to-text-on-Android and https://www.grammarly.com/blog/product/tone-detector-mobile
56. Typesmith custom modes: https://play.google.com/store/apps/details?id=com.focusdot.typesmith
57. LeanType features (from the earlier report): https://github.com/LeanBitLab/LeanType/blob/main/docs/FEATURES.md
58. Ravaan (wrong-layout, smart ZWNJ, inline math, case cycle, Jalali expander): https://github.com/mohsen-niksirat/Ravaan
59. NeveshtYar (wrong-layout fix): https://github.com/FarsioIR/NeveshtYar
60. Persian Keyboard iOS (auto half-space, ي/ك, digits): https://apps.apple.com/us/app/persian-keyboard-%DA%A9%DB%8C%D8%A8%D9%88%D8%B1%D8%AF-%D9%81%D8%A7%D8%B1%D8%B3%DB%8C/id6816583097
61. Preener: https://preener.ai/fa/persian-keyboard-ai-android
62. Paknevis keyboard and features: https://paknevis.ir/downloads/keyboard and https://paknevis.ir/
63. Virastar rules: https://virastar.brothersincode.ir/
64. Farsi Nevis (Pinglish chip): https://farsinevis.com/
65. Hazhirnet کیبورد فارسی (offensive filter, sticker maker): https://cafebazaar.ir/app/com.ziipin.softkeyboard.iran
66. Persian Swipe (iOS): https://neuralint.io/apps/persian-swipe
67. کیبورد آگاه (per-app colour): https://cafebazaar.ir/app/io.separ.neural.inputmethod.indic
68. ML Kit GenAI overview and Rewriting languages: https://developers.google.com/ml-kit/genai and https://developers.google.com/android/reference/com/google/mlkit/genai/rewriting/RewriterOptions.Language
69. ML Kit Digital Ink (Persian `fa` model): https://developers.google.com/android/reference/com/google/mlkit/vision/digitalink/DigitalInkRecognitionModelIdentifier
70. Typewise privacy (offline app): https://www.typewise.app/blog/privacy-typewise-keyboard-secure
71. Gboard sign-to-text: https://www.androidauthority.com/gboard-sign-to-text-expand-3741829
