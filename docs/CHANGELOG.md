# Changelog

## 3.26.0
- **Clipboard Pro (`ClipPanel`, `PrivateClip`, `ClipMedia`):** Live search with Regex (`.*`) toggle, **Private Clipboard** RAM-only mode (scrubs system primary clip + 5-minute auto-expiry), inline clip editor with **PDF/terminal text cleanup**, multi-select **Merge**, and **recent screenshots** horizontal strip (`commitContent` API 25+).
- **Offline Glide / Swipe Typing (`NxGlide`):** 100% offline geometric swipe decoder supporting both Persian & English layouts with glowing accent trail ribbon.
- **Bigram Next-Word Prediction & Dictionary Manager (`NxDict`, `DictActivity`, `ProfanityFilter`):** Built-in + learned conversational bigrams for instant next-word predictions, **suggestion transparency** tooltip on long-press, searchable learned-word manager, and toggleable offensive-word filter + custom blocklist.
- **Autopilot & Autocorrect Undo:** Invisible dynamic hit-box widening toward likely next letters (`nx_autopilot`), optional single-edit typo autocorrect with instant **Backspace Undo**, and **contextual Quick Info chips** (typing «شمارم»، «شبام»، «ایمیلم»، «آدرسم»، etc.).
- **Android 11+ Inline Autofill (`NxAutofill`):** Native `InlineSuggestionsRequest` / `InlineSuggestionsResponse` bridge for password managers (Bitwarden, KeePassDX, Google Password Manager) directly inside the top strip.
- **OTP Notification Listener (`OtpStore`, `OtpListener`):** Strictly opt-in RAM-only dynamic password / verification code detector offering one-tap OTP chips on the suggestion bar (3-minute TTL).
- **Layout Modes & Controls (`NxOverlays`, `NxEdit`, `NxKeyboardView`):** **Split keyboard**, **Floating keyboard** (draggable + dock button), **Live drag resize handles**, **Minimize to bar / floating FAB**, **TrackPoint 2D joystick** in the editing pad, and **2D spacebar touchpad** cursor control.
- **Themes, Backup & Sharing (`ThemeShareActivity`, `CryptoBackupActivity`, `NxLook`, `NxBack`):** **Nothing OS Dot-Matrix** themes (`nothing_dark`, `nothing_light`) + procedural `dotmatrix` pattern, shareable **`.klidtheme`** JSON export/import, and **AES-256-GCM (PBKDF2)** encrypted backup/restore.
- **Creative & Privacy Panels (`StickerPanel`, `GifPanel`, `E2eePanel`, `E2eeStore`, `OcrActivity`):** Offline **Text → Sticker**, **BigMoji**, and **Dual-Emoji Mashup** generator (`commitContent`), **offline Local GIF/Sticker vault** with search, server-free **E2EE messaging overlay** (EC P-256 ECDH + AES-256-GCM with **Fairytale zero-width decoy mode**), and **OCR document scanner** bridge with local `tessdata` detection.
- **Productivity & Discovery (`AppProfiles`, `TypingTestActivity`, `SettingsSearchActivity`, `MacroTokens`, `VoicePrompts`):** **Per-app profiles**, **Typing Speed Test & per-key error report**, **Global Settings Search**, dynamic macro tokens (`{uuid}`, `{rand4}`, `{sel}`, `{cursor}`), and offline **Voice/Text post-process actions** (clean fillers, Persian polish, formal tone, bulletize).

## 3.25.0
- **Pro text editing panel (`NxEdit`):** filled every cell of the 3×3 cursor pad with word-by-word jump (`« کلمه` / `کلمه »`), `واگرد` (Undo), and `از نو` (Redo); added long-press shortcuts for document start/end (`ابتدای خط`/`انتهای خط`), plain-text paste (`چسباندن`), and a one-tap **Share (`اشتراک`)** button.
- **New toolbar & menu actions (`NxBar` / `NxMenu`) + Material icons:**
  - `از نو` (Redo — `km_s_redo`)
  - `چسباندن ساده` (Paste without formatting — `km_s_format_clear`)
  - `اشتراک متن` (Share selected text via Android share sheet — `km_s_share`)
  - `کیپد اعداد` (Open the 4-row number pad directly — `km_s_dialpad`)
  - `پاک کردن کلیپ‌بورد` (Wipe system clipboard for privacy — `km_s_delete_sweep`)
  - `تبدیل ارقام` (Toggle selected/current digits between `۰–۹` and `0–9` — `km_s_pin`)
  - `تغییر حروف بزرگ` (Cycle Latin text case — `km_s_match_case`)
- **Smarter offline Persian & Iranian helpers (`NxSmart`):**
  - Expanded unambiguous Persian compound half-spaces (`این‌ها`, `آن‌ها`, `همین‌ها`, `همان‌ها`, `هیچ‌کس`, `هیچ‌کدام`, `هیچ‌چیز`, `به‌طور`, `به‌نظر`, `به‌جای`, `به‌سمت`, `به‌سرعت`, `به‌راحتی`, `به‌دلیل`, `به‌عنوان`, `به‌خصوص`, `ترها`, `ترهایی`).
  - Automatic suggestion-strip chips for **16-digit Iranian bank cards** (formatted `XXXX-XXXX-XXXX-XXXX` + bank badge name), **11-digit mobile numbers** (`09XX XXX XXXX`), **26-char Sheba/IBAN** (`IRXX XXXX …`), and **10-digit National ID validity check** (`✓ کد ملی معتبر`).
- **12 new curated 2026 themes (`NxLook`):**
  - **Liquid Glass dark / light**, **Tokyo Night**, **Catppuccin Mocha**, **Nord Light**, **Gruvbox**, **Shiraz Blossom (`شیراز و بهارنارنج`)**, **Chabahar Coast (`ساحل چابهار`)**, **Espresso Gold (`اسپرسو و طلا`)**, **Aurora Rose (`شفق صورتی`)**, **Jade OLED (`یشم AMOLED`)**, and **Matcha Latte (`ماچا و شیر`)** — with the standouts featured in Popular.

## 3.24.6
- **Redesigned number & phone pads to match v3.19.0's right action column:**
  - Moved `⌫` back to its classic spot on **row 3, right side (directly above `↵`)** with `ABC/اب` and `Sym` above it on rows 1 and 2.
  - **Number pad (`num`):** clean 4×4 grid matching v3.19.0 (`1 2 3 | ABC/اب`, `4 5 6 | Sym`, `7 8 9 | ⌫`, `. 0 - | ↵`) with long-press alternatives on `.`, `0`, and `-`.
  - **Phone pad (`phone`):** clean 4-row grid keeping `+`, `*`, `#`, `␣` in a balanced left column, big digits `1–9` and centered `0` between `-` and `.`, and the classic `ABC/اب` · `Sym` · `⌫` · `↵` column on the right.
- **Balanced single-character symbol/operator sizing:** increased label size slightly on single-character function keys (`+`, `*`, `#`, `-`, `.`, `,`, `،`) so they no longer look tiny next to the digits.

## 3.24.5
- **Restored v3.19.0 persistent popups (`NxPopup`):**
  - Long-pressing the comma key (`,` / `،`) opens a persistent popup panel with `< > / \ ( ) 123`, punctuation, clipboard, voice, emoji, settings, tatweel (`بـ`), and a circular `×` close button — stays open after lifting your finger until dismissed.
  - Long-pressing the period key (`.`) opens a persistent popup panel containing all 12 Persian diacritics from v3.19.0 (`popup_erab.xml`, rendered over dotted circle guides) plus the punctuation row, staying open until closed with `×` or tapping outside.
- **Comfortable key spacing matching v3.19.0:** increased default key gaps across key styles in `NxLook.STYLES` (keeping `tiles` joined), added slightly taller vertical row spacing (`gap * 0.65f`), and bumped outer padding (`padSide = 4dp`, `padTop = 5dp`).
- **Fixed symbol page `2/6` pipe-splitting bug:** removed the stray `chars.contains("|")` split in `NxLayout.row()` that merged `` ` ~ \ `` and `< > { } [ ]` into two giant keys, restoring 10 clean individual keys matching v3.19.0. Added single-pair bracket long-press shortcuts (`()`, `[]`, `{}`, `<>`, `«»`).
- **Quick Info colored icons & Authenticator branding:**
  - Quick Info (`InfoPanel`) now displays colorful category icons by default (`circle` style matching v3.19.0, customizable via `km_qi_icon_style`) and colored icons in Gboard pill mode.
  - Renamed `احراز هویت` to `تایید هویت` in Persian (keeping `Authenticator` in English and retaining `احراز هویت` in search keywords) and added the recognizable Google Authenticator asterisk vector icon (`km_s_authenticator`).
- **Restored digit `3` / `۳` long-press number pad shortcut:** displays the classic `"12"` hint and opens the number pad directly on long-press across Persian, English, and symbol digit rows.
- **Cleaner 4-row number & phone pad:** removed the cramped bottom row (`◀`, `▶`, `(` / `/`) so all keys are larger and closer to v3.19.0 proportions (`1.15 / 1.15 / 1.15 / 0.85`), while keeping `+`, `*`, `#` on the phone pad (`-`, `.`, `,` on number pad) and putting `ABC`/`اب` (hold for Symbols), `0` (hold for other-script zero, `+`, space, brackets), `⌫`, and `↵` on the bottom row.

## 3.24.4
- **Unified «امکانات بیشتر» (`NxMenu`) and «اطلاعات سریع» (`InfoPanel`) menu styles:**
  - `NxMenu` now renders using the exact same `Ui.menuTile()`, `Ui.shapedIcon()`, `Ui.fixedGrid()`, and 2-column Gboard capsule pill layouts as `InfoPanel` (bubble cards in `grid`, `gboard` pills, `circle`, `minimal`, `outline`, `list`, `compact`, and vivid `colorful` icons).
  - Changing «ظاهر منوی ابزارها» now styles both menus identically, and the `colorful` style renders vivid squircle icons in both panels even under the new theme-coloured panel look.

## 3.24.3
- **Reverted symbol pages to v3.19.0's 6 pages:** removed the 8 extra symbol pages (7–14) so symbols cycle cleanly through the original 6 pages (`1/6`–`6/6` / `۱/۶`–`۶/۶`).
- **Fixed keyboard height jumping between letters and symbols:** locked the real keyboard height in `NxKeyboardView` to the letters keyboard height across all pages (`fa`, `en`, `sym`/`fasym`, `t9`, `num`, `phone`), giving 5-row symbol pages the exact same shorter top row (`0.86x`) when the number row is shown and evenly fitting 4/5-row pages without resizing.
- **Cleaner Clipboard panel (`ClipPanel`):**
  - Removed the filter chips row (`همه`, `سنجاق‌شده`, `لینک‌ها`, `عدد و کد`) for a simpler, roomier clipboard view.
  - Redesigned the «انتخاب و حذف» control in the header bar as a compact tinted pill chip with a thin outline and crisp checklist icon (`km_s_checklist`), matching the refined «حذف» action pill in selection mode.
- **Customizable Tools & Quick Info grids:**
  - Added **`MenuOrderActivity`** to drag-reorder, show/hide, and reset items in «امکانات بیشتر» (`NxMenu`), surfaced right beside «چیدمان منوی اطلاعات سریع» (`QfOrderActivity`) under Settings → Panels.
  - Added icons-per-row selectors (`خودکار` / `۳` / `۴` / `۵` / `۶`) for **both** «امکانات بیشتر» (`nx_menu_cols`) and «اطلاعات سریع» (`nx_info_cols`) so both menus can match uniformly.
- **Contextual settings gear buttons:** tapping the header gear icon in «امکانات بیشتر» (`NxMenu` and `ToolsPanel`) now opens **Settings → Panels (`features`)** directly instead of the generic home screen, matching Quick Info (`QuickFillActivity`), Voice (`AsrActivity`), and Saved Texts (`SavedTextsActivity`).

## 3.24.2
- **Unified, compact panel header bar across keyboard panels:**
  - Slightly reduced the rounded pill header bar height (`46dp` → `38dp`, `16sp` → `14.5sp` title, `44dp` → `34dp` icon buttons) via a shared helper in `Ui.java` (`PANEL_HEADER_DP`, `stylePanelHeader`, `panelIconButton`).
  - Added the same compact top pill header bar (`×` · title · `⚙`) to the Tools menu (`NxMenu`), replacing the bottom «برگشت به کیبورد» bar for a cleaner, more consistent look and extra grid space.
  - Unified Clipboard (`ClipPanel`), Quick Info (`InfoPanel`), More Tools (`ToolsPanel`), Voice (`VoicePanel`), and Scratch Pad (`NxScratch`) to use the same single full-width pill header in the new panel style, with consistent close-button placement and no redundant nested bubbles.
- **Classic 10/10/7 Persian layout enhancements (`samsung`):**
  - Clarified the layout label to «سامسونگ / قدیمی کلیدبورد (۱۰/۱۰/۷)» (*Samsung / Old KlidBoard (10/10/7)*).
  - Added all 12 classic corner hints matching the original KlidBoard layout screenshot (`ص→ض`, `ع→غ`, `ه→ة`, `ی→ے`, `ا→آ`, `ت→ـ`, `ط→ظ`, `ز→ژ`, `د→ذ`, `و→ؤ`, `ک→ئ`, `گ→ء`) with matching first long-press order and swipe-up/down support.
  - Added `ت` tatweel (`ـ`) and variants from `popup_te.xml`, and placed `ة`, `ے`, and `ئ` first on `ه`, `ی`, and `ک`.

## 3.24.1
- **Fixed reversed Persian keyboard layouts (root cause):** removed the row-reversal pass in `NxKeyboardView.layoutKeys()` so every Persian layout (`gboard`, `isiri`, `google`, `samsung`, `sony`, `huawei`, `htc`, `phonetic`, `t9`, and `fa_shift`) renders left-to-right matching Gboard, iOS, Samsung, Windows, and the original Klid Board XML layouts. Updated `NxThemes.miniPage()` to match.
- **Expanded keyboard layout options:**
  - Persian: added **Standard PC (ISIRI 9147)** (`isiri`) and **Phonetic (QWERTY)** (`phonetic`), cleaned up Gboard long-press variants, fixed bracket pairing in `fa_shift`, and fixed T9 (removed duplicate digit row, moved `۰`/`0` to Space long-press, replaced Arabic `ي` with `ئ`, displayed full key labels).
  - English: added selectable **English layouts** (`nx_en_layout`) under Keys: **QWERTY**, **AZERTY**, **QWERTZ**, **Dvorak**, **Colemak**, and **Old Nokia (multi-tap T9)**.
  - Live preview in Settings → Keys switches automatically when choosing a Persian or English layout.
- **Key & popup rendering fixes:**
  - Replaced emoji icons on T9 clipboard (`📋`) and comma emoji hint (`😊`) with monochrome themed vector icons (`km_nx_clip`, `km_nx_emoji`).
  - Long-press strips with many alternatives (such as `ا`, `ک`, `ی`, `و`, and ZWNJ harakat) now wrap cleanly into two rows and track both horizontally and vertically instead of overflowing off-screen.
  - Added subtle dotted-circle guides behind combining diacritics (harakat & Arabic marks) on keys, previews, and popups so they are clearly readable without altering inserted text.
  - Fixed blank space-bar labels on symbol pages and number/phone pads (`␣`).
  - Fixed `numRow=false` symbol page 1 dropping the `+ × ÷ = ' % £ € ¥ ^` row; added Persian digit long-presses on `num`/`phone` pads and `)` / `: - %` alternatives.
  - Kept Return/Next icons unmirrored on Persian pages for consistency with Gboard.
  - Standardized the Persian symbols key label to `؟۱۲۳`.
- **Typing & app bug fixes:**
  - Reset Nokia T9 multi-tap state on Space, Backspace, Enter, page changes, and suggestions so tapping the same key after Space no longer deletes the Space.
  - Split `currentWord()` at Persian/Latin script boundaries so bilingual words without a space still get proper suggestions for the trailing script.
  - Fixed 5 duplicate theme IDs in `NxLook` (`saffron_girih`, `night_forest`, `lava_neon`, `ink_paper`, `bubblegum_pop`) and disambiguated `pomegranate` so every theme card applies its own colours.
  - Reset the Select button background in `NxEdit` after copy/cut/paste.
  - Closed the Scratch Pad (`NxScratch`) automatically when opening other panels (especially Translate / Emoji Search) so it cannot hijack their input connection, and closed other panels when opening the Scratch Pad.
  - Guarded `NxBar.setSuggestions()` against a null word list when an emoji suggestion is shown alone.
  - Shortened the auto-detect chip label in `TranslateBar` (`خودکار ▾`) and the long English date format (`EEE, MMM d, yyyy`) so neither truncates.
  - Extended offline half-space helper (`NxSmart`) with `هایمان`/`هایتان`/`هایشان` and conservative `تر` (3+ letter base words).
  - Added automated left-to-right Persian key order verification and new layout screenshots to `tools/ci/nx_test.sh`.

## 3.24.0
- **14 symbol pages** (was 6): money and maths, stars/flowers/chess/cards, brackets and box lines, more arrows, signs and objects, shapes and shades, small letters and digits, and a kaomoji page. Hold n/14 to go back a page.
- **Smart, offline helpers in the strip:** automatic half-space («می روم» → «می‌روم», «کتاب ها» → «کتاب‌ها»); wrong-layout fixer («hdvhk» → «ایران» and back); inline maths («۱۲×۵=» → ۶۰); numbers grouped and in Persian words (۱۲۵۰۰۰ → «۱۲۵٬۰۰۰», «صد و بیست و پنج هزار», toman).
- **Scratch pad** (یادداشت سریع): a note above the keys – the keys type into it, then insert it anywhere. Kept between uses.
- The old keyboard's tools are on the new keyboard's menu and top bar again: writing style, beautify text, diacritics, Finglish, number separator, today's date, QR from text, authenticator, incognito – plus select all, copy, paste and undo for the bar.
- **Typing effects**: sparkles, hearts, stars, snow, flowers, confetti or ripple from each key.
- **Top bar icon styles**: plain, colourful, in bubbles, colourful bubbles.
- Language per app, short flick down for the corner symbol, swipe the space bar down to hide the keyboard, ⇧ on selected text cycles its case, typing ( « " with text selected wraps it, {date} {time} {day} {clip} in saved texts and shortcuts, local typing stats.
- 14 more themes, including two high-contrast ones.

## 3.23.0
- **Old and new side by side – you choose.** Every look of the old keyboard is back as an option next to the new ones:
  - **All 70 old Klid Board themes** (original, Material, cute, leather, denim, wood, neon, gold frame…) in a new "Klid Board originals" tab of the gallery, drawn with their own key pictures and backgrounds.
  - **10 more key shapes**: Klid Board classic, round, square, joined tiles, mechanical keycap, glossy, gradient, neon glow, stitched, big capsule.
  - **Panel look**: new (theme colours, header in one bubble) or classic (the old colourful tiles); tools menu looks: grid, capsule, circle, minimal, outline, list, compact and the old colourful tiles.
- **Every old setting works on the new keyboard** (nothing falls back to old screens any more):
  - Letter layouts: Gboard (new), Google, Samsung, Sony, Huawei, HTC and the old Nokia multi-tap keypad, with each layout's long-press letters.
  - Bottom row modes: 🌐 left / next to enter / with a wider space bar / swipe the space bar to switch language / no 🌐.
  - Typing: double-tap keys and their speed, mixed-case English, back from symbols after space, half-space with ⇧ + space, default language, autocomplete with space, swipe shortcuts (up / down / left / right: period, enter, space, delete, close, language, question mark, numbers), cursor slide and word delete switches, multitouch, nearby-key protection, volume keys move the cursor, @ and .com keys, two-tone keys, smart bar on/off, landscape key height.
  - New pages in the new design: Sound & vibration (sound models, volume, silent mode, strength), Features & panels (panel look, tools menu, clipboard look/layout/auto-clear, voice typing look and commands, Telegram emoji, incognito, saved texts, shortcuts), app night mode and language under Look.
  - Saved texts editor rebuilt in the new design (same 50 texts as before).
- 31 more new themes (mechanical, Game Boy, arcade, neon pink/green, glossy, denim, saddle leather, Klid Board black/white/gray, Termeh, Persepolis, mosaic, music, chess, café, rainy day, moonlight, royal, gradients…) – over 200 themes in all.

## 3.22.1
- Clipboard works on the keyboard: copies made anywhere are saved again (the new keyboard never started the clipboard watcher).
- Readable letters on every theme: on bright gradients with see-through keys (Emerald, Lagoon, Peach sunset, Barbie…) the labels switch to a deep shade of the theme.
- The six symbol pages of the old keyboard are back (shapes, hearts and stars, arrows, maths, Arabic signs) – the n/6 key flips through them, and the symbol pages are as tall as the letters.
- Compact clipboard again; ✕ and the header buttons sit in small bubbles.
- Settings split into pages like before: Look & themes, Custom theme, Sizes & one hand, Keys & pages, Top strip, Typing – reachable from the app's home list.
- Top strip: drag to reorder, switch each button on/off, strip height, icon size and colour, suggestion size.
- 36 more background patterns (diamonds, hexagons, plaid, terrazzo, music notes, moons, crowns, card suits, chess, Persian letters, binary…) – 57 in all – picked from a grid of live previews.
- Bottom row: turn the 🌐 key, the emoji on the comma and the half-space key on/off. Custom theme: side-key and side-label colours.

## 3.22.0
- **One keyboard again: Klid Board.** The keyboard written from scratch (themes gallery, Gboard layout, suggestions, gestures…) now *is* Klid Board, with the same keyboard id as always – updating the app switches you to it in place, nothing extra to turn on. The old keyboard is no longer registered.
- The app opens on Klid Board's own page (look, themes, keys, typing); the rest (saved texts, clipboard, voice, backup, language, lock…) is under "All settings".

## 3.21.0
- **Theme gallery with groups (Klid Board Next):** 103 themes in 15 tabs you switch at the top – Popular, Modern, Classic, Business, Girly, Cute, Pastel, Gradient, Nature, Seasons & occasions, Persian, Gaming & neon, Dark, Light, Minimal – plus "My own". Live previews in a two-column grid; one tap applies.
  - Themes come with drawn background patterns (hearts, stars, sparkles, cherry blossoms, leaves, snow, clouds, cat paws, bubbles, confetti, honeycomb, Persian girih / khatam stars, waves, wood grain, carbon fibre, brushed metal, grid, stripes, leather stitching), their own key shape and their own font (e.g. Koodak for cute themes, Nazanin for Persian ones, Yekan for business).
  - New themes include Khatam, Persian rug, Isfahan tiles, Turquoise dome, Tehran night, Yalda, Nowruz, Sakura, Princess, Barbie, Rose gold, Teddy bear, Bunny, Kitty, Unicorn, Candy, Honey, Typewriter, Walnut wood, Leather, Piano, Retro PC, Corporate, Formal navy, Executive, Brushed steel, Finance, Galaxy, Cyberpunk, Matrix, RGB gaming (rainbow key rims), Synthwave, Toxic, One UI and Pixel looks, Dracula, Nordic and more.
  - Key font picker (15 Persian fonts or the theme's own); custom theme gets a gradient colour and a background pattern.
- **Gboard-style Persian layout:** 11 / 11 / 10 keys (چ moved next to و, no shift row), so every key is wider; hold the comma (or slide up on it) for emoji; hold the half-space key for harakat.

## 3.20.0
- **«کلیدبورد نو» – Klid Board's own keyboard, written from scratch.** A second keyboard in the app (pick it in the phone's keyboard list), with none of the old Klid Board 2 code: its own key drawing, touch handling, layouts and settings (Settings › the big «✨ کلیدبورد نو» card).
  - 10 key styles drawn live: soft rounded, pill, bubble (floating shadow), crisp, island 3D, outline, neumorphic, borderless, underline, glass.
  - 15 colour themes + auto day/night: Midnight, Daylight, AMOLED, Lapis, Turquoise, Saffron, Graphite, Rose, Mint, Ocean, Sunset, Aurora, Neon, Paper, Material You – plus a **custom theme**: your own colours and a **photo background** from the gallery (dimming and key-opacity sliders).
  - Sliders for key height, label size, corner roundness, key spacing and bottom padding; number row, corner symbols, key preview, bold labels, Persian digits, long-press delay.
  - Persian (standard layout + harakat page), English QWERTY with accents, two symbol pages each, number and phone pads; email / web fields get @, / and .com.
  - **Word suggestions** in Persian and English (built-in frequency lists + the words you type, learned on the phone only; never in passwords or incognito), emoji suggestions for the word you type, a paste chip for what you just copied.
  - Gestures: slide on space to move the cursor, slide left from ⌫ to delete whole words, slide up on a key for its corner symbol, long-press strips with slide-to-pick, double-tap ⇧ for caps lock, double space for a period, hold ↵ for saved texts, hold 🌐 / space to switch keyboards.
  - Top strip with voice typing, translate, quick info, clipboard, emoji, tools (choose which buttons); tools page (edit actions, Google search, look, settings); **text editing page** (cursor pad with select, line start/end, copy / cut / paste); **one-handed mode** (left / right, adjustable width).
  - All the app's panels work on it and take its colours.
- **Speech languages like Telegram:** every language tinyasr knows gets its own row (75 languages and variants), with a search box; scripts / dialects (Arabic dialects, Kurdish Sorani/Kurmanji, Serbian Cyrillic/Latin, Uzbek, Chinese, Japanese, Norwegian) are chosen from a small menu. Languages sharing a model download together.
- Key sounds list: picking a sound no longer jumps back to the top of the list.
- Clipboard: bigger cards with larger text.

## 3.19.0
- **Offline speech to text, like Telegram** – Klid Board's own engine (tinyasr, the one Telegram uses) runs on the phone: no internet, nothing leaves the device.
- Voice page: live text while you speak, punctuation and sentence ends from the model, a second full-accuracy pass per sentence, voice commands as before; «خودکار» picks between your downloaded languages (tinylid) and replays the speech in the right one.
- New page «گفتار به متن آفلاین» (Settings › Typing): download / delete languages (4 Persian models: official, Persian + English, Shenava Rizeh 1.6, Lombalo; 37 language groups), add a model from a file, accuracy, cores, low-power, keep-in-memory, silence auto-stop, noise reduction, half-space fixes, Persian punctuation / digits, filler removal, live test.
- The app is now GPL-3.0 (LICENSE), as required by tinyasr.
- «صدا به متن»: share any voice note, recording or video to Klid Board (or pick one) → text with paragraphs, timestamps, copy / share.

## 3.18.0

- **Persian name:** in the Persian UI the app is now called «کلیدبورد» (no more mixed Persian/Latin lines like «ترجمه با Klid Board»); English UI keeps "Klid Board". The text-selection menu items are «ترجمه با کلیدبورد» and «فینگلیش با کلیدبورد».
- **Translate sheet (select text → Translate) redesigned:** header with icon and ✕, the selected text in its own card («متن انتخاب‌شده») with the detected language as a chip, an arrow, then the result card; bigger, easier-to-read text.
- **Read aloud in Persian:** when the phone has no Persian text-to-speech voice, «بخوان» now reads with Google Translate's online voice (translate sheet and the keyboard's translate bar).
- **Clipboard layout setting:** rows (one item per line, vertical scroll – the default) or cards (two columns). Switch from Settings → New features → «چیدمان کلیپ‌بورد», or with the layout button in the clipboard header.
- **Choose what to delete:** «انتخاب و حذف» in the clipboard header turns on check boxes; pick items (or «select all» – pinned ones stay unless you're on the Pinned filter) and delete only those.
- **Smoother saved texts (and every full panel):** the keyboard under an opaque panel is no longer redrawn on every scroll frame, which made the saved-texts list stutter.
- Research: docs/RESEARCH-keyboards-2026-12b.md – 74 feature ideas from other keyboards.

## 3.17.0

- **Authenticator (احراز هویت)** – a full Google Authenticator inside Klid Board, in Quick Info on the keyboard and as its own page in the app (Settings → Authenticator):
  - Live codes with a countdown ring (red in the last 5 seconds), the next code in the last 10 seconds, HOTP counter codes with ↻.
  - Add by **camera QR scan** (viewfinder, torch), **from a photo/screenshot**, or by **setup key** with time/counter type and advanced options (SHA-1/256/512, 6–8 digits, 15/30/60 s).
  - **Transfer accounts** both ways in Google Authenticator's own format (otpauth-migration QR codes, multi-part), so accounts move over from Google Authenticator in one scan and back again; show a single account's QR.
  - Rename, pin, reorder, delete (with a warning), search, brand icons or letter avatars.
  - On the keyboard: Quick info → Authenticator (or Tools → Authenticator): tap an account to **type its code** straight into the field, hold to copy.
  - Security: accounts are encrypted with the Android Keystore, never leave the phone, no screenshots or recents preview of codes, copied codes are marked sensitive and cleared from the clipboard after 30 s, optional "hide codes until tapped", and the Authenticator can sit behind the app lock (PIN / pattern / fingerprint) on the keyboard and in the app.
- QR decoding uses ZXing core (Apache 2.0, QR reader only, vendored; licence in docs/licenses).

## 3.16.0

- **Keys stopped working after translate → clipboard → back – fixed**: opening the clipboard from a long-press popup closed the popup in a way that left the keyboard thinking it was still open, so it ignored every touch. Now the popup is closed the keyboard's own way.
- **Panels never stack anymore**: opening any page over the keyboard (tools, quick info, saved texts, clipboard, voice, translate, emoji search) first closes every other one, including the emoji panel and an open long-press popup.
- **Key sounds work on silent phones**: sounds now play on the media volume, a new switch «صدا حتی وقتی گوشی بی‌صداست» (on by default) keeps them when the phone is on silent or vibrate, and choosing a sound turns key sounds on.
- **12 new skins** in a new «🎨 Colours & shapes» section: soft-UI light and dark (neumorphism), pink bubbles (round keys), mint pills, aurora (outline keys on a gradient), sunset, ocean (round glass keys), carbon fibre, marble, coffee, forest and lavender pills.
- **Icon picker** is only as tall as its icons (no more half-empty sheet with Cancel far below).

## 3.15.0

- **Finglish understands English words**: a real English word inside Finglish is translated instead of spelled out ("salam chetori job" → «سلام چطوری کار»), and a line that is mostly English is translated as a sentence (online; uses the public-domain ENABLE word list).
- **Voice page buttons redrawn**: centred icons with clear one-line labels, «ارسال» as the filled button; the mic glow no longer gets cut off and the chosen language scrolls into view.
- **Clipboard page**: the filters fill the whole row (counts only when there is something), and long-press now offers translate and edit as well as pin, copy and delete.
- **No more clipboard list over the app**: long-pressing 0 opened the old full-height list on top of the app (e.g. over Telegram's send button); it now opens the clipboard page inside the keyboard.
- **Old dialogs redrawn**: the clipboard editor and the "volume keys move the cursor" dialog now use the app's Material 3 look.
- **QR code sending fixed**: the picture is shared through the keyboard's own secure file link, so Telegram and other apps can actually open it.

## 3.14.0

- **New voice typing page** (the mic key): your words appear live in the text field, a mic that pulses with your voice, 8 languages (Persian first), continuous mode, offline recognition on Android 12+, and a one-tap switch to Google voice typing when the phone has no speech service.
- **Voice commands** in Persian and English: «نقطه», «ویرگول», «علامت سوال», «خط بعد», «پاک کن» (last phrase), «همه رو پاک کن», «بفرست», «تمام», and emoji by voice («شکلک خنده» → 😂).
- **New clipboard page** (smart bar clipboard button): cards in two columns, pin items so they stay forever, filters for links and numbers/codes, long-press to pin / copy / delete, «Clear» keeps pinned items, and optional auto-clear after 1 hour, 1 day or 7 days.
- **Finglish → Persian**: type "salam chetori", get «سلام چطوری» (tools menu, or "Finglish" as the translate source; works offline with a simpler converter).
- **Translate everywhere**: select text in any app and choose «ترجمه (Klid)» or «فینگلیش به فارسی (Klid)» from the selection menu — translation in a sheet with copy, read aloud and replace.
- **Translate bar extras**: translate what you copied, read the translation aloud, copy it, and see the other meanings of a single word grouped by part of speech.
- **Copied a message in another language?** The paste chip now offers «ترجمه» right away.
- Help page updated with all of the above; both new pages can be switched back to the classic ones in settings.

## 3.13.0

- **Readable keys on any background**: a light custom colour or photo no longer hides the key labels and icons (the contrast check now measures every layer behind the keys).
- **QR code**: save it to the gallery (Pictures/KlidBoard) or send it straight from the panel.
- **Emoji panel**: thin outline category icons, Telegram style.
- **Seven calm key sounds**: Marimba, Kalimba, Soft bell, Piano, Water drop, Velvet and Soft pop.
- **Five more styles for the Tools and Quick info menus**: circles, minimal, outlined tiles, two-column list and small 6-column tiles.
- **Seven more Quick info icon styles**: Tonal, Gradient, Glass, Ring, Duotone, Neon and Coloured symbol.
- **Your own category pictures**: tap a Quick info category's picture to pick another symbol (48 to choose from), another colour, or a photo from the gallery.
- The text-shortcut suggestion strip is opaque now, and its × is clearly visible.

## 3.12.0

- **New settings, built from scratch in the Mi Cloner style**: a big «Settings» title over a soft glow, one connected list of ten categories (Appearance, Smart bar, Typing & gestures, Quick info, Keyboard tools, Lock & privacy, Sound & vibration, Backup, Help, About) with large soft-tinted icons and a springy press. Every category opens one tidy page of section cards. The app follows the phone's dark mode (or pick Light / Dark under Appearance).
- **Smoother scrolling** in the settings: the pages no longer re-check every view after each scroll.
- **Text shortcuts no longer fire on space.** Type the short word and the full phrase is offered above the keyboard; it is replaced only when you tap it.
- **Icon colours**: pack default, the keyboard's own colour, rainbow, 12 swatches or any colour from the wheel – for every icon pack.
- **Five new smart bar icon styles**: Raised (3D keys), One UI (Samsung), Tonal (Gboard), Glossy and Duotone.
- **Fixed-size panels**: the Quick info and Tools panels keep one tile size however many items there are, and scroll instead of stretching the last tiles.

## 3.11.0 – 2026-12-13
### New
- **18 new drawn skins** in a new "Special skins" section: Gold frame, Stitched leather, Denim (with a leather Enter key and patch on the space bar), Warm wood, Gray wood, Neon orange, Neon purple (sunset space bar), Royal night (dashed rings), Red & blue racing, Glossy black, Blue glow, Sci‑fi (cut corners, hex background), Night gold, Blue hexagons, Candy, Matrix green, Cream 3D and Pastel sky. Every texture (leather, wood, denim, hexagons, stars…) is generated by the project itself, so nothing is copied from other apps.
- **New theme gallery**: grouped into Special, Modern, Cute and Classic, each card shows a full preview (four rows, space bar and Enter) and an "Active ✓" badge.
- **Glass settings**: a dark glass look (or a light one, or the classic look) for every settings page, picked under "App look"; settings search at the top.
- **Bottom row editor**: change the width and order of the symbols, language, space, period and Enter keys, and the width of Shift and Delete.
- **Text shortcuts**: type a short word and a space and it becomes the whole phrase (for example "brb" → "be right back").
- **2‑step codes (TOTP)** in Quick Info, the same codes as Google Authenticator, made on the phone; paste a setup key or an otpauth:// link, then insert the live code from the keyboard. Works with the app lock.
- **National ID** category with birth date; the date can be inserted in Jalali, Gregorian or Hijri, in several styles. National IDs are checked for a valid check digit.
- **Operators and home internet** icons: Irancell, Hamrah-e Aval, RighTel, Samantel, Shatel, Mobinnet, Asiatech, ParsOnline, Aptel and more; mobile numbers show their operator automatically.
- **Quick Info edit mode**: drag to reorder, pin items to the top (pins show first on the keyboard too), delete; the Add button now stays at the bottom of the screen.
- **More smart bar buttons** (off by default, turn them on under Smart bar → Layout): undo, redo, previous/next word, start/end of text, select word, delete word, paste as plain text, calculator (type 12×3+5 and tap), Persian ↔ English digits, ZWNJ, today's date, translate, emoji search, one‑hand mode, incognito, themes, settings, share, hide keyboard, lock Quick Info.
- New pages for key size and spacing, key font and text size, and vibration strength, with − / + buttons.
- New help page and the new logo everywhere inside the app.

### Changed
- Quick Info rows no longer repeat the brand name next to each item.

## 3.10.1 – 2026-12-13
### Fixed
- Quick Info lock: closing the keyboard (back, home, switching apps or chats) now hides locked items and locks again right away; before, an unlocked category could stay open until the keyboard left the text field.
- A lock screen closed without unlocking no longer keeps a half-open session around.
- App lock: unlocking Quick Info from the keyboard no longer unlocks the Klid Board app (each side now asks on its own).

### New
- Real logos instead of letters for Digikala, Snapp, Divar, Torob, Aparat, Filimo, Namava, Bale, Eitaa, Rubika, Soroush, Irancell, Hamrah-e Aval, RighTel, Microsoft, LinkedIn, Xbox, Amazon, ChatGPT, Outlook, Yahoo, Yandex, AOL, Fastmail and every exchange and wallet.
- 35 more exchanges and wallets: BingX, CoinEx, LBank, Bitfinex, Bitstamp, Gemini, Crypto.com, Upbit, Bithumb, Poloniex, BitMart, WhiteBIT, Pionex, Toobit, XT, WEEX, Hyperliquid, Uniswap, PancakeSwap, STON.fi, DeDust, SafePal, Tangem, Atomic, MyTonWallet, TronLink, Aban Tether, OMPFinex, Arzpaya, Tetherland, Pooleno, Bit24, Bitbarg, Sarmayex, Exir.
- Intruder alert: after you unlock, Klid Board tells you if someone entered a wrong code since your last unlock, and when.
- Vazirmatn is the default key font on new installs.

## 3.10.0 – 2026-12-13
### New
- **App lock.** Lock Klid Board with a PIN, a password or a pattern, and unlock with your fingerprint if you like. Choose what is locked: the whole app (every settings screen), all of Quick Info, or only some Quick Info categories (for example passwords and emails, while address and postcode stay free). Locked categories show a small lock on the keyboard and ask before opening.
- Hard to get around: the code is stored only as a salted PBKDF2 hash in a separate file that backups don't include; after 5 wrong tries the lock waits 30 seconds and doubles each time (survives reboots and clock changes); fingerprint unlock is tied to a Keystore key that Android deletes if a new fingerprint is added; every screen is checked when it comes to the front; locked screens are hidden from screenshots and the recent-apps preview; unlocks end when the screen turns off, after the time you choose, or as soon as you leave. A forgotten code can only be reset by erasing all Klid Board data. App backup through adb/Google is off.
- **Hundreds of new Quick Info icons**: every coin of the CC0 crypto icon set plus newer Binance coins (546 in total), exchanges and wallets (Binance, OKX, KuCoin, Bybit, Nobitex, Wallex, Trust Wallet, MetaMask, Tonkeeper…), email providers (Gmail, Outlook/Hotmail, Yahoo, Proton, iCloud, Zoho, Tuta, Yandex…), apps and sites for passwords (Google, Apple, Instagram, Telegram, WhatsApp, X, GitHub, Netflix, Steam, Bale, Eitaa, Digikala, Snapp…), and symbols for every category (home, work, school, parents' home, mobile, landline, mailbox, parcel, person, Wi‑Fi, key…).
- Email addresses show their provider automatically, and names like "Instagram password" or "Binance UID" pick the right logo.
- **Your own photo as an icon**: pick a photo from the gallery, drag the circle onto the part you want, pinch to size it, confirm.
- New icon picker with search and tabs.

## 3.9.0 – 2026-12-11
### New
- **Bank, card and coin badges in Quick Info.** Card numbers and Sheba/IBANs show their bank automatically (37 Iranian banks, detected from the card BIN or the Sheba bank code, including Blu Bank and the banks merged into Sepah). International cards show Visa, Mastercard, Amex, Discover, JCB or Diners; PayPal, Wise, Revolut, Payoneer, Apple Pay, Google Pay and more can be picked by hand.
- **Crypto badges** for 56 Binance majors (BTC, ETH, USDT, BNB, SOL, XRP, TON, TRX, DOGE…), detected from the wallet address (bc1…, 0x…, T…, EQ…) or the item's name ("Tether TRC20", "تتر ترون").
- **Icon picker** in the Quick Info editor with live detection while you type, plus "automatic" and "category icon" options.
- **Quick Info icon styles**: rounded, circle, shapes, pastel, outline, sunset and plain, with a live preview in Quick Info settings.
- README, release notes and repository description are now in English, with fresh screenshots.
- New project home: github.com/Miladx79/KlidBoard, with a new signing key. Back up your settings and uninstall any earlier Klid Board build before installing this one; in-app updates check this repository from now on.

### Fixed
- Full-screen panels opened from the smart bar (clipboard list, saved texts, emoji, voice) now always reach the bottom edge of the keys, so the keyboard's bottom row no longer shows under them on some phones.
- CI now opens and closes every menu and sub-page (tools, styles, beautifier, diacritics, translate, separators, date, Quick Info and its categories, emoji, emoji search, clipboard, saved texts) and checks that nothing is left over the keys.

## 3.8.1 – 2026-12-10
- منوی امکانات: «تنظیمات» (چرخ‌دنده‌ی بالای منو کافیه) و «ویرایش متن» حذف شدن؛ کد ویرایش متن هم کامل پاک شد.
- جستجوی ایموجی: دکمه‌ی 🔍 حالا اول نوار جستجو رو باز می‌کنه بعد صفحه‌ی ایموجی رو می‌بنده؛ دیگه دیر یا اصلاً باز نشدن و رو هم افتادن کیبوردها نداره. صفحه‌ی ایموجی هم کل ارتفاع کیبورد رو پر می‌کنه (ردیف پایین کیبورد زیرش پیدا نیست).
- رفع باگ: دکمه‌ی لیست کپی‌شده‌ها (نوار بالا) روی صفحه‌ی اعداد/علامت‌ها کار نمی‌کرد؛ حالا از همه‌ی صفحه‌ها باز می‌شه.
- تاریخ امروز: صفحه‌ی انتخاب با پیش‌نمایش؛ شمسی (کامل و عددی)، میلادی (فارسی، عددی، انگلیسی)، قمری (کامل و عددی)، ساعت، و تاریخ+ساعت. آخرین انتخاب علامت می‌خوره.
- سبک نوشتن: ۱۱ سبک تازه (Fraktur، Script، دایره و مربع توپر، پرانتزی، بالانویس، Sans، Sans Bold Italic، اسلش‌خورده، دو خط زیر، ف ا ص ل ه). زیباساز متن هم حالا همه‌ی این سبک‌ها رو برای متن انتخاب‌شده داره (۱۰ مدل قدیمی + ۲۸ مدل).
- ترجمه‌ی همزمان: هم‌زمان با تایپ (با مکث کوتاه)، مثل Google Translate، ترجمه می‌شه؛ اینتر/دکمه‌ی ترجمه هم مثل قبل کار می‌کنه.

## 3.8.0 – 2026-12-10
- جستجوی ایموجی (مثل Gboard): دکمه‌ی 🔍 پایین صفحه‌ی ایموجی یا «جستجوی ایموجی» توی منوی امکانات. یه نوار بالای کیبورد باز می‌شه و هر چی تایپ کنی (فارسی یا انگلیسی، مثلاً «خنده»، «قلب»، «گربه»، heart، lol) ایموجی‌های مرتبط رو نشون می‌ده؛ لمس هر کدوم می‌نویسدش و اینتر اولی رو. کلمه‌ها از فهرست رسمی Unicode CLDR (حدود ۱۶۷۰ ایموجی).
- پیشنهاد چسباندن (Smart paste): تا یه دقیقه بعد از کپی، بالای کیبورد یه چیپ با متن کپی‌شده میاد و اگه داخلش لینک، ایمیل، شماره تلفن یا کد تأیید باشه، هر کدوم یه چیپ جدا دارن؛ لمس = چسباندن. رمزها و متن‌های حساس هیچ‌وقت نشون داده نمی‌شن. (تنظیمات › نوار هوشمند)
- حالت ناشناس دستی (مثل Gboard): توی منوی امکانات؛ وقتی روشنه کلمه‌ای یاد گرفته نمی‌شه و ایموجی اخیر و کلیپ‌بورد ذخیره نمی‌شن.
- اطلاعات سریع هم با «ظاهر منوی امکانات = کپسولی مثل Gboard» کپسولی شد (دسته‌ها و ردیف‌های داخلشون، با تعداد هر دسته).
- رفع باگ: دکمه‌ی ایموجی نوار بالا وقتی کیبورد روی صفحه‌ی اعداد/علامت‌ها بود هیچ کاری نمی‌کرد (اون صفحه کلید ایموجی نداره)؛ حالا از همه‌ی صفحه‌ها باز می‌شه.
- رفع باگ: زدن دکمه‌ی «اخیر» (ساعت) درست بعد از کشیدن لیست ایموجی‌ها نادیده گرفته می‌شد؛ حالا اول حرکت لیست متوقف می‌شه بعد می‌پره بالا.
- منوی امکانات: دو ابزار تازه (جستجوی ایموجی، حالت ناشناس).
- تست خودکار: جستجوی فارسی و انگلیسی، چیپ کپی، ناشناس، اطلاعات سریع کپسولی و دکمه‌ی «اخیر» ایموجی از صفحه‌ی اعداد روی شبیه‌ساز.

## 3.7.0 – 2026-12-10
- شکل کلیدها (تنظیمات › ظاهر کیبورد › کلیدها › «شکل کلیدها»): «کلاسیک» (طرح خود پوسته، مثل قبل)، «مثل Gboard» (کلیدهای گوشه‌گرد با فاصله، کلیدهای کاربردی مثل شیفت، پاک کردن، نماد و اینتر روی رنگ تأکیدی پوسته، اینتر کپسولی)، «کاملاً گرد» و «بدون قاب». رنگ‌ها از خود پوسته ساخته می‌شن و کنتراست متن کلیدها همیشه حداقل ۴٫۵ به ۱ می‌مونه؛ روی همه‌ی ۴۰ پوسته کار می‌کنه.
- اعداد روی ردیف بالای حروف: وقتی «ردیف اعداد» خاموشه، مثل Gboard کنار ده کلید اول ردیف بالا عددشون (فارسی یا لاتین، طبق تنظیم «اعداد لاتین») کوچیک نوشته می‌شه و نگه‌داشتن کلید اون عدد رو می‌نویسه. توی فارسی و انگلیسی؛ با سوییچ «اعداد روی ردیف بالای حروف» خاموش می‌شه.
- منوی امکانات بیشتر با ظاهر Gboard (اختیاری، «ظاهر منوی امکانات»): دکمه‌های کپسولی دوستونه با آیکون و فلش، شش‌تا در هر صفحه، با نقطه‌های صفحه و کشیدن به چپ و راست.
- تست خودکار: هر شکل کلید روی چند پوسته‌ی روشن، تیره، Material You و فانتزی، صفحه‌های انگلیسی، نماد و اعداد، و منوی کپسولی عکس گرفته می‌شه.

## 3.6.2 – 2026-12-09
- ترجمه درست شد: قبلاً صفحه‌ی ترجمه روی کلیدها می‌نشست و کادرش فقط شکل کادر متن رو داشت؛ هیچ کلیدی توش تایپ نمی‌شد، پس «ترجمه» متنی پیدا نمی‌کرد و فقط یه پیام کوتاه سیستمی می‌داد که روی بعضی گوشی‌ها اصلاً دیده نمی‌شد (یعنی دکمه «هیچ کاری نمی‌کرد»).
- ترجمه حالا مثل Gboard یه نوار بالای کیبورده و کیبورد زیرش باز می‌مونه: هر چی تایپ کنی (حروف، فاصله، پاک کردن، جابه‌جایی مکان‌نما، ایموجی، عوض کردن فارسی/English) توی کادر خود ترجمه نوشته می‌شه، نه توی کادر برنامه. لمس کادر مکان‌نما رو جابه‌جا می‌کنه و نگه‌داشتنش همه‌ی متن رو انتخاب می‌کنه.
- اگه قبل از باز کردن ترجمه متنی رو انتخاب کرده باشی (یا کادر برنامه متن داشته باشه)، همون متن انتخاب‌شده توی کادر ترجمه میاد؛ با اولین کلید جاش رو متن تازه می‌گیره.
- زبان‌ها حالا دو دکمه‌ی کوچیک «از ▾» و «به ▾» با دکمه‌ی ⇄ برای جابه‌جا کردنشون هستن (با تشخیص خودکار زبان، جابه‌جایی از زبان تشخیص‌داده‌شده استفاده می‌کنه و ترجمه رو برعکس هم انجام می‌ده)؛ لیست زبان‌ها با لمس هر دکمه روی کلیدها باز می‌شه.
- «ترجمه» (یا کلید اینتر) موقع کار «صبر کن…» نشون می‌ده؛ بی‌متن، پیام «اول متن رو بنویس یا انتخاب کن» و بی‌اینترنت یا خرابی سرویس، پیام فارسی روشن داخل خود نوار میاد (دیگه هیچ خطایی بی‌صدا گم نمی‌شه).
- «جایگذاری» ترجمه رو جای متن انتخاب‌شده (یا متن کادر که ترجمه شده) می‌ذاره، یا اگه متن تازه نوشته باشی سر جای مکان‌نما اضافه‌ش می‌کنه، و نوار ترجمه بسته می‌شه.
- سرویس ترجمه مطمئن‌تر شد: اگه سرور اول گوگل جواب نده، خودکار سرور دوم گوگل و بعد MyMemory امتحان می‌شن؛ متن‌های بلند هم جا می‌شن و هر درخواست زمان‌سنج داره.
- تست خودکار: روی شبیه‌ساز با لمس واقعی کلیدها توی کادر ترجمه تایپ می‌شه، پاک کردن و فاصله بررسی می‌شه، مطمئن می‌شه حروف توی کادر برنامه نرفتن، «ترجمه» زده می‌شه و نتیجه و «جایگذاری» سنجیده می‌شن؛ نوار ترجمه و لیست زبان‌هاش هم توی همه‌ی ۴۰ پوسته تست کنتراست می‌شن.

## 3.6.1 – 2026-12-09
- همه‌ی پنل‌های داخل کیبورد (امکانات بیشتر و همه‌ی صفحه‌هاش، ترجمه، زیباساز، اعراب‌گذار، جداکننده، سبک نوشتن، ویرایش متن، اطلاعات سریع، متن‌های ذخیره‌شده) حالا دقیقاً هم‌قد خود کیبوردن و هیچ‌وقت بلندتر نمی‌شن؛ اگه موردها زیاد باشن، داخل پنل اسکرول می‌شن (مثل Gboard). با تغییر ارتفاع کلیدها و حالت افقی هم درست کار می‌کنه.
- اطلاعات سریع: لیست کارت‌های بانکی (و بقیه‌ی دسته‌ها) با هر تعداد مورد دیگه برنامه رو بالا هل نمی‌ده و از بالای صفحه بیرون نمی‌زنه.
- صفحه‌ی ترجمه جمع‌وجورتر شد: دو لیست زبان کنار هم با ردیف‌های کوتاه‌تر، داخل همون ارتفاع کیبورد اسکرول می‌شن و زبان انتخاب‌شده خودکار جلوی چشمه؛ روی کیبورد کوتاه یا افقی، کادر متن و دکمه‌ها کنار لیست‌ها می‌شینن.
- نگه‌داشتن کلید اینتر (متن‌های ذخیره‌شده): منوی سفید قدیمی حذف شد و یه پنل تازه با رنگ پوسته جاش اومد؛ کارت‌های شماره‌دار با عنوان و پیش‌نمایش متن، دکمه‌های ↑ ↓ ← → (با نگه‌داشتن تکرار می‌شن)، ابتدا، انتها، تنظیمات و بستن. لمس هر مورد مثل قبل متنش رو تایپ می‌کنه.
- کلیپ‌بورد هم دیگه ظاهر ثابت سرمه‌ای با دکمه‌های سفید نداره و رنگ پوسته رو می‌گیره؛ دکمه‌های سفید صفحه‌ی تایپ صوتی و دایره‌ی سفید «فارسی/English» موقع کشیدن روی فاصله هم هم‌رنگ طراحی جدید شدن.
- تست خودکار: ارتفاع هر پنل و پنجره‌ی کیبورد توی همه‌ی ۴۰ پوسته (و حالت افقی) اندازه گرفته می‌شه و اگه حتی یکی بلندتر از کیبورد باشه تست رد می‌شه؛ پنل متن‌های ذخیره‌شده و لیست ۱۴ کارت بانکی هم به تست کنتراست اضافه شدن.

## 3.6.0 – 2026-12-08
- منوی ابزار قدیمی (شبکه‌ی ۳×۳ با «اطلاعات من») کامل حذف شد؛ هیچ مسیری دیگه بازش نمی‌کنه و همه‌چیز می‌ره به «امکانات بیشتر».
- زیباساز، اعراب‌گذار، جداکننده و ترجمه حالا صفحه‌های خود «امکانات بیشتر» هستن (همون کارها، با ظاهر جدید)؛ ویرایش متن هم همین‌جاست. ترجمه دیگه کیبورد رو قفل نمی‌کنه و انتخاب زبان‌ها یادش می‌مونه.
- رنگ‌ها یک‌دست شدن: هر پوسته یه پالت نقش‌دار داره (پس‌زمینه، کارت، متن، رنگ اصلی، دکمه…) و همه‌ی منوها، پنل‌ها، ایموجی، اطلاعات سریع و یک‌دستی فقط از همین پالت رنگ می‌گیرن.
- تضمین خوانایی: هر متن حداقل ۴.۵ برابر و هر آیکون حداقل ۳ برابر با پس‌زمینه‌ش کنتراست داره (استاندارد WCAG)، حتی با رنگ دلخواه، گرادیان یا عکس پس‌زمینه (روی عکس یه لایه‌ی محو زیر نوار هوشمند می‌شینه).
- حروف و آیکون کلیدها، حباب پیش‌نمایش کلید، نگه‌داشتن کلید، کلیپ‌بورد و متن‌های ذخیره‌شده اگه کم‌رنگ باشن خودکار پررنگ می‌شن.
- صفحه‌های قدیمی تنظیمات (اندازه‌ی کلید، گزینه‌های کلید، ویبره، کلیدهای دلخواه و…) و پنجره‌های پیام در حالت تیره دیگه متن سفید روی سفید یا سیاه روی تیره ندارن: هر صفحه و پنجره موقع باز شدن (و بعد از اسکرول) اندازه گرفته می‌شه و فقط نوشته‌های ناخوانا رنگشون درست می‌شه.
- آیکون‌های رنگی (تنظیمات، اطلاعات سریع، پک‌های رنگی نوار هوشمند) طوری تنظیم شدن که علامت سفید روی رنگ‌های روشن مثل زعفرانی هم دیده بشه.
- صفحه‌ی ترجمه: هر دو لیست زبان روی یه کارت مات نشستن تا روی گرادیان یا عکس پس‌زمینه هم خوانا باشن؛ نوشته‌ی زبان‌ها کمی درشت‌تر و پررنگ‌تر شد.
- پک آیکون‌های رنگی: علامت «پر کردن سریع» روی تراشه‌ی پاستلی دیگه سفید (ناخوانا) نمی‌شه و هر علامت همیشه با تراشه‌ی خودش سنجیده و درست می‌شه.
- تست خودکار تازه: روی شبیه‌ساز همه‌ی ۴۰ پوسته × همه‌ی بخش‌های کیبورد و صفحه‌های تنظیمات (روشن و تیره) باز می‌شن و کنتراست تک‌تک نوشته‌ها و آیکون‌ها اندازه گرفته می‌شه.

## 3.5.3
- رنگ‌آمیزی پنل متن‌های ذخیره‌شده (۳.۵.۱) برگشت خورد؛ پنل دوباره مثل قبل دیده می‌شه.

## 3.5.2
- دکمه‌ی «جستجو در کپی‌شده‌ها» در نوار هوشمند دوباره مثل ۳.۳.۲ لیست کپی‌شده‌ها رو باز می‌کنه (اشتباهی منوی متن‌های ذخیره‌شده رو باز می‌کرد).

## 3.5.1
- پنل متن‌های ذخیره‌شده/کپی‌شده (دکمه‌ی جستجو در نوار هوشمند) دیگه سفید نیست و رنگ تم کیبورد رو می‌گیره.

## 3.5.0 – 2026-12-08
- منوی ابزار قدیمی دیگه هیچ‌وقت برنمی‌گرده: برگشت و × از اعراب‌گذار، جداکننده، زیباساز و ترجمه همیشه میاد منوی جدید.
- دکمه‌های اعراب‌گذار/زیباساز/ترجمه با رنگ تم کیبورد (دیگه دکمه‌ی سفید با نوشته‌ی سفید نداریم).
- تست خودکار منوی ابزار روی ۶ تم مختلف.
- زبان برنامه: اولین گزینه‌ی صفحه‌ی تنظیمات «زبان برنامه / App language» شد؛ فارسی یا English رو انتخاب کن و همون لحظه همه‌چیز عوض می‌شه.
- در حالت English همه‌ی صفحه‌های تنظیمات، پنجره‌ها، پیام‌های کوتاه، راهنما، درباره و به‌روزرسانی، و منوهای داخل کیبورد (امکانات بیشتر، اطلاعات سریع، ویرایش متن، ابزارهای ترجمه/اعراب/جداکننده/زیباساز، سرتیترهای ایموجی) انگلیسی نشون داده می‌شن و چیدمان صفحه‌ها چپ‌به‌راسته.
- حروف و چیدمان خود کیبورد فارسی دست نمی‌خوره؛ فارسی پیش‌فرض می‌مونه.

## 3.4.1 – 2026-12-08
- ابزارهای جداکننده، ترجمه، اعراب‌گذار و زیباساز حالا رنگ خود کیبورد رو می‌گیرن (دیگه سفید نیستن) و دکمه‌ی برگشت/× برمی‌گرده به منوی جدید «امکانات بیشتر»، نه منوی قدیمی.
- دکمه‌های «ذخیره/انصراف» پنجره‌ی افزودن اطلاعات سریع (و بقیه‌ی پنجره‌ها) دیگه نامرئی نیستن (تم پنجره‌ها کلاً درست شد).
- منوی اطلاعات سریع دیگه تعداد موردها رو کنار اسم نمی‌نویسه.

## 3.4.0 – 2026-12-08
- منوی «امکانات بیشتر» داخل کیبورد بازطراحی شد، هم‌سبک «اطلاعات سریع»: سبک نوشتن، زیباساز، اعراب‌گذار، ترجمه، جداکننده، تاریخ، ویرایش متن، یک‌دستی، اطلاعات سریع، تنظیمات.
- سبک نوشتن زنده: هر چی تایپ کنی بولد، ایتالیک، اسکریپت، گوتیک، دوخطی، مونو، دایره‌ای، مربعی، پهن، اسمال‌کپس، خط‌خورده یا زیرخط نوشته می‌شه؛ برای فارسی «کشیده»، «ن.ق.ط.ه» و خط‌خورده. توی رمز، ایمیل، لینک و عدد خودکار خاموشه.
- صفحه‌ی تازه‌ی «فونت و اندازه‌ی حروف» با پیش‌نمایش زنده روی کیبورد کوچیک؛ فونت میترا هم اضافه شد.
- نمادها: صفحه‌ی ۳ (قلب، ستاره، تیک، طبیعت، موسیقی) و صفحه‌ی ۴ (فلش‌ها، گیومه و براکت‌ها) کامل‌تر شدن.
- پیش‌نمایش زنده‌ی نوار هوشمند حالا دقیقاً مثل خود نوار چپ‌به‌راسته و دکمه‌ها روی هم نمی‌افتن.
- دکمه‌ی گوگل مثل Gboard: متن انتخاب‌شده یا متن کادر رو توی گوگل جستجو می‌کنه؛ اگه چیزی ننوشته باشی صفحه‌ی گوگل رو باز می‌کنه.
- دکمه‌ی کپی‌ها روی صفحه‌ی اعداد هم باز می‌شه.
- ایموجی‌ها سریع‌تر توی کادر می‌شینن (مستقیم، بدون دور زدن از سیستم).

## 3.3.2 – 2026-12-08
- صدای کلیدها: پک‌های جدید (نرم، کلیک، ماشین‌تحریر، حباب، چوبی، مکانیکی) حالا واقعاً پخش می‌شن (فایل‌ها فشرده‌نشده داخل برنامه قرار می‌گیرن).
- تنظیمات: دکمه‌ی «تست کیبورد» هم‌رنگ و هم‌اندازه‌ی «فعال و آماده»، دو دکمه کل عرض کارت رو پر می‌کنن.
- ایموجی: لمس هر خونه مستقیم گرفته می‌شه (ردیف اول «اخیر» دیگه از دست نمی‌ره)؛ نگه‌داشتن برای رنگ پوست مثل قبل.
- «اطلاعات من» همه‌جا شد «اطلاعات سریع».

## 3.3.1 — 2026-12-08
- منوهای تکراری حذف شد: هر گزینه فقط یه جا هست (پک آیکون و اندازه‌ی آیکون‌ها رفتن داخل «نوار هوشمند ← چیدمان و دکمه‌ها»، پوسته و پس‌زمینه فقط تو صفحه‌ی اصلی).
- اندازه‌ی آیکون‌های نوار هوشمند با اسلایدر و پیش‌نمایش زنده (حداقل و حداکثر محدود که از کادر بیرون نزنه)؛ پیش‌فرض کوچیک‌تر شد.
- دکمه‌ی «تست» کنار «فعال و آماده‌ی تایپ» برای امتحان سریع کیبورد.
- استودیوی پس‌زمینه کل کیبورد رو بدون برش نشون می‌ده؛ پیش‌نمایش همه‌ی پوسته‌ها تازه و کامل شد؛ اسم کارت‌ها دیگه به هم نمی‌ریزه.
- «اطلاعات من» شد «اطلاعات سریع»، با پیش‌نمایش زنده‌ی منوی کیبورد که نشون می‌ده هر دسته کجا میاد؛ برچسب «خالی» حذف شد.
- رفع واقعی باگ تب «اخیر» ایموجی (لیست بعد از بازسازی، موقعیت قبلی رو برمی‌گردوند).

## 3.3.0 — 2026-12-08
- تنظیمات کاملاً تازه به سبک تلگرام iOS: گروه‌های گرد، آیکون‌های مربعیِ رنگی، سوییچ‌های فیروزه‌ای، انتخاب گزینه‌ها با برگه‌ی پایین صفحه (با پیش‌نمایش تصویری برای چیدمان حروف و ردیف پایین).
- استودیوی پس‌زمینه: پیش‌نمایش زنده، کارت‌های پوسته/والپیپر/عکس/رنگ، ۱۸ رنگ و ۸ گرادیان آماده، چرخ رنگ با نقطه‌ی کشیدنی و روشنایی، گرادیان تا ۳ رنگ و ۴ جهت. عکس گالری روی اندروید ۱۰+ هم کار می‌کنه.
- چیدمان نوار هوشمند و منوی «اطلاعات من» با لیست کشیدنی (≡) و روشن/خاموش، مثل Nagram.
- پیش‌نمایش کلید شبیه Gboard: حباب گرد بدون فلش، و برای فاصله/پاک‌کن/اینتر نمایش داده نمی‌شه.
- آیکون‌های نوار هوشمند درشت‌تر؛ ۱۰ پک آیکون (۴ پک جدید: مربع رنگی، گرادیان، ملایم، پاستلی).
- ۶ پوسته‌ی کیوت تازه: صورتی کیوت، هلویی، پشمک، شیر توت‌فرنگی، آبی نوزادی، صورتی شب (کلیدهای برجسته‌ی آبنباتی).
- رفع کار نکردن تب «اخیر» ایموجی (حالا همیشه آخرین ایموجی‌ها رو نشون می‌ده).
- ۱۲ پوسته‌ی جدید دیگه (در مجموع ۴۰ تا): گوگل روشن/تیره، فیروزه‌ای، زعفرانی، لاجوردی، بنفش شب، نعنایی، مرجانی، گرافیت و کاغذی بدون حاشیه، شب ایرانی، یاسی.
- صدای کلید: پیش‌فرض خاموش، ۷ مدل صدا (صدای گوشی، نرم، کلیک، ماشین‌تحریر، حباب، چوبی، مکانیکی) با تنظیم بلندی؛ شدت لرزش پیش‌فرض ۱۰.
- رفع کرش دکمه‌ی جستجوی گوگل وقتی کادر خالیه.
- رفع ناپدید شدن نوار هوشمند بعد از تغییر تنظیمات.
- آیکون برنامه جمع‌وجورتر.
- به‌روزرسانی از داخل برنامه (مثل Mi Cloner): بررسی خودکار از گیت‌هاب حداکثر دو بار در روز، دانلود با نوار پیشرفت، نصب فقط با امضای رسمی؛ گزینه‌های «بعداً» و «رد کردن این نسخه».
- صفحه‌ی «درباره» تازه با عکس و اطلاعات سازنده، لینک گیت‌هاب و تلگرام.

## 3.2.0 — 2026-12-08
- **منوی «اطلاعات من»**: دکمه‌ی 👤 روی نوار هوشمند یه منو روی کیبورد باز می‌کنه با دسته‌ها (ایمیل، رمز، کریپتو، کارت، شبا، تلفن، آدرس، کد پستی، نام، سایر). هر دسته چند مورد ذخیره‌شده داره و با یه ضربه تایپ می‌شه. داده‌ها رمزنگاری‌شده با Keystore می‌مونن و از نسخه‌ی قبلی منتقل می‌شن.
- **تنظیمات تازه**: صفحه‌ی اصلی کارتی (به سبک MiCloner) با آیکون‌های شکل‌دار، وضعیت فعال بودن کیبورد، و صفحه‌های جدا برای ظاهر، تایپ، نوار هوشمند، صدا و لرزش، امکانات تازه و پشتیبان‌گیری با آیتم‌های کارتی.
- **انتخاب پوسته با پیش‌نمایش**.
- **پک آیکون نوار هوشمند**: گرد، توپر، خطی، تیز، رنگی و کلاسیک.
- **چیدمان نوار هوشمند**: جابه‌جایی و مخفی‌کردن هر دکمه و جای کلمات پیشنهادی.
- جعبه‌ابزار و پنل ویرایش با کاشی‌های گرد و دکمه‌ی برگشت درست؛ پنل کلیپ‌بورد با پس‌زمینه‌ی تیره‌ی خوانا.
- آیکون جدید برنامه.

## 3.0.0-modern (in progress)
### Stability / modern Android
- Removed the native anti-tamper library `libklidboard.so` (32-bit only). The keyboard view and key handler are now
  created directly in Java (no BeanShell `eval`). → installs and runs on **64-bit-only phones** (Pixel 7+, newer Samsung…).
- Removed the repacker's injected code (SAEEDStarv toast, `com.google.android.ba$bd$` certificate-size kill switch, Glype link).
- Disabled the original permission/package anti-tamper check (it hid the keyboard when permissions changed).
- Removed dead third-party SDKs from the manifest: Pushe, Firebase IID/FCM, Google Play services, Evernote job, ACRA.
  No more background receivers/boot wakeups.
- **No INTERNET permission anymore** – a keyboard that cannot send anything you type anywhere.
- Clipboard history rewritten (crash-safe on Android 10+, skips clips marked sensitive such as passwords on Android 13+,
  no more self-restarting background service).
- Crash logger: last crash is saved to the app's private files for diagnosis.
- minSdk 21 (Android 5.0).
### Emoji (new)
- Complete **Unicode 17.0** emoji set (≈1,900 emoji + 330 skin-tone groups) in the same 5 tabs
  (faces & people · animals & nature · food/activities/objects · travel & places/cars · symbols & flags).
- Emoji are drawn with the phone's own emoji font (always current, sharp at any size) instead of 2016 sprite images;
  emoji the phone can't draw are hidden automatically. –3 MB APK size.
- **Long-press** an emoji to pick a skin tone; the choice is remembered.
- Haptic feedback, ripple touch effect, 8 columns, balanced padding.
### Themes (new)
- 6 new crisp vector themes (sharp on every screen density, unlike the old hdpi 9-patch images):
  Material You light, Material You dark, AMOLED black, modern iOS, Night blue, Soft rose.
  Pick them in Settings → پوسته کیبورد (marked ✨). All 14 original themes are still there.
### Fonts (new)
- 5 modern Persian fonts for the keys (SIL Open Font License): **Vazirmatn**, Estedad, Sahel, Shabnam, Samim
  (Settings → تنظیمات کلید ها فونت و متن). The 10 original fonts remain.
### Smart bar & settings fixes
- **Smart bar fixed**: the key handler used by the smart bar (emoji, copy/paste, clipboard, select-all) was never
  created in the repacked APK (native check returned an invalid script) – it is now created directly.
- The smart bar is now part of the keyboard view itself instead of the legacy "candidates view", which many new
  Android versions/skins draw or touch incorrectly.
- Keyboard background picture: works with the new Android photo picker (no storage permission, no crash).
- Backup/restore rewritten with the system file picker – no storage permission needed, backup survives uninstall,
  and old backups (setting.xml / savedtext.db) can be restored.
- Navigation bar under the keyboard takes the keyboard's colour.
- No storage permissions requested at all anymore.
### New options (Settings → ✨ امکانات نسخه جدید)
- **Auto incognito**: no word learning in password fields and private/incognito browser tabs.
- **Crash report viewer**: shows the last crash with copy/share buttons.

## 3.0.0 – Kelk (کلک)
### New identity
- New name **کلک (Kelk)**, new icon (adaptive), credit to Milad (@Miladx79); old branding removed from all screens.
### Modern look
- Material theme for all screens (light/dark follows the system, Vazirmatn font), new start and about screens, settings with icons.
- Smart bar and toolbox with Material Symbols icons; separator line removed.
- **Telegram-style emoji panel**: Telegram's emoji artwork and order, continuous scroll with category tabs, recents, skin tones,
  text smileys/kaomoji, space and repeat-backspace. Emoji are typed as standard fully-qualified Unicode, so they work in every app.
- 2 new **Material You** keyboard themes that take colours from the wallpaper (Android 12+).
### New features (from a survey of 14 keyboards, see docs/RESEARCH-keyboards.md)
- Shift + Space → نیم‌فاصله (ZWNJ) on the Persian layout.
- Swipe left on backspace deletes word by word.
- Optional: swipe on the space bar moves the cursor.
- Toolbox: insert today's Jalali date, undo.

## 3.1.0 – Klid Board by Milad
- Package id is now **com.milad.klidboard** (installs as a new app); name back to **Klid Board**; credit Milad (@Miladx79).
- Removed leftovers of the previous publisher: Pushe SDK, Firebase/Play-services/Ads code, Evernote job lib, contact email; decompiled reference and original APK no longer in the repo.
- New **Quick info** (👤 in the smart bar): email, password, crypto wallet, card, IBAN, phone, address, 4 custom items – encrypted with Android Keystore, not in settings backup.
- New Gboard-style **text editing panel** (toolbox → ویرایش متن).
- **One-handed mode** (toolbox → حالت یک‌دستی), switch side / exit from the side strip.
- Redesigned saved-texts panel, clipboard list, voice panel buttons; rounded filled buttons across all settings screens.
