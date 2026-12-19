<div align="center">

<img src="docs/brand/klid-icon.png" width="120" alt="Klid Board icon"/>

# Klid Board

**A modern, private, ad-free Persian & English keyboard for Android 5 – 16**

Made by **Milad** ([@Miladx79](https://github.com/Miladx79))

[![Release](https://img.shields.io/github/v/release/Miladx79/KlidBoard?style=flat-square&color=2E4AA8)](../../releases/latest)
![Android](https://img.shields.io/badge/Android-5%20to%2016-14A39A?style=flat-square&logo=android&logoColor=white)
![No ads](https://img.shields.io/badge/ads-none-F0A43A?style=flat-square)
![No tracking](https://img.shields.io/badge/tracking-none-F0A43A?style=flat-square)

</div>

---

<p align="center">
<img src="docs/screenshots/keyboard.png" width="30%"/> <img src="docs/screenshots/emoji.png" width="30%"/> <img src="docs/screenshots/themes.png" width="30%"/>
</p>
<p align="center">
<img src="docs/screenshots/bank-badges.png" width="30%"/> <img src="docs/screenshots/quick-info.png" width="30%"/> <img src="docs/screenshots/tools.png" width="30%"/>
</p>

## ✨ Features

### Look & feel
- **Telegram-style emoji** in the layout you already know, sent as standard Unicode, so they show correctly in every app; emoji search in Persian and English
- Continuous emoji panel with category tabs, recents, skin tones (long-press), text emoticons and kaomoji
- **40 themes with live previews**: Material light/dark, Material You (Android 12+), AMOLED black, iOS and Gboard styles, Persian palettes (turquoise, saffron, lapis) and cute pastel themes
- **Key shapes**: Gboard, rounded, flat or classic keys, with digit hints on the top row
- **Background studio**: theme, colour wheel, gradient, wallpaper or your own photo
- Telegram-iOS-style settings: grouped cards, drag to reorder the smart bar and Quick Info, icon packs
- **Key sounds** with several packs and a volume slider (off by default)
- **Persian fonts**: Vazirmatn, Estedad, Sahel, Shabnam, Samim (all SIL OFL)
- The phone's navigation bar follows the keyboard colour

### Tools
- **Quick Info** 👤: email, passwords, crypto wallets, bank cards, Sheba/IBAN, phone, address and more, typed with one tap, encrypted on the device and kept out of backups
- **Bank, card and coin badges**: the bank is detected from the card number or Sheba (37 Iranian banks), Visa / Mastercard / PayPal and other wallets for international users, and 56 Binance coins detected from the wallet address or its name; or pick the icon yourself
- **Quick Info icon styles**: rounded, circle, shapes, pastel, outline, sunset or plain
- **Live translation** while you type, inside the keyboard (on demand, the only feature that uses the internet)
- **Translate in any app**: select text anywhere and pick «ترجمه (Klid)» from the selection menu; translate what you copied, hear it read aloud, see a word's other meanings
- **Finglish → Persian**: "salam chetori" becomes «سلام چطوری»
- **Voice typing** with live text, 8 languages, continuous and offline modes, and voice commands (punctuation, delete, send, emoji)
- **Clipboard page**: pinned items, link and number filters, auto-clear
- **Today's date** in Solar Hijri, Gregorian or lunar Hijri, long or numeric, with the time
- **Text styles**: 28 writing styles applied while you type and 38 beautifier styles for selected text, including Persian ones
- One-handed mode, smart paste chip for codes / links / numbers you just copied, manual incognito
- ZWNJ with Shift + Space, word-by-word delete by swiping Backspace, cursor movement by swiping Space
- Saved texts and a multi-item clipboard with a fresh design

<p align="center"><img src="docs/screenshots/card-detect.png" width="30%"> <img src="docs/screenshots/translate.png" width="30%"> <img src="docs/screenshots/settings.png" width="30%"></p>
<p align="center"><img src="docs/screenshots/look.png" width="30%"> <img src="docs/screenshots/emoji-search.png" width="30%"></p>
<p align="center"><img src="docs/screenshots/skins.png" width="92%"></p>

### Privacy & security
- **No data leaves the phone**: the internet is used only for translation / Finglish when you ask for it and for the optional update check against GitHub; no analytics, no reports
- **In-app updates** (Settings → About & updates); an update installs only if its signature matches the official build
- No ads, no Pushe, no Firebase, no trackers
- **Automatic incognito** in password fields and private browser tabs, plus a manual switch
- The clipboard never stores passwords or sensitive text
- No storage permission; backups use Android's own file picker

### Stability
- Runs on 64-bit-only phones (the old 32-bit native library was removed)
- Fixes for Android 10 – 14 crashes (clipboard, background picker, backup, smart bar)
- The smart bar lives inside the keyboard, so it works on every skin (One UI, MIUI / HyperOS, …)
- A "last crash report" screen for quick bug reports

Everything you knew is still there: the familiar Persian and English layouts, number row, word suggestions, multi-item clipboard, saved texts, customisable keys, swipe shortcuts, voice typing and custom backgrounds.

## 📥 Install
1. Download the latest APK from [Releases](../../releases)
2. If you have the old keyboard, back up its settings first, then uninstall it (this build is signed with a different key)
3. Install the APK, open **Klid Board** and follow the two activation steps
4. Restore your settings from **Backup & restore**

## 🛠 Build
Built with GitHub Actions and tested on an Android 14 emulator on every push (`.github/workflows/build.yml`): screenshots across themes, a contrast audit and a crash check. Technical notes in [`docs/ANALYSIS.md`](docs/ANALYSIS.md), changes in [`docs/CHANGELOG.md`](docs/CHANGELOG.md).

## 📜 Credits & licences
- Application id: `com.milad.klidboard`
- Emoji artwork from the Telegram for Android emoji pack (GPLv2+)
- Icons: Material Symbols (Apache 2.0)
- Iranian bank logos: [zegond/logos-per-banks](https://github.com/zegond/logos-per-banks) (CC0) and [masihgh/iranian-bank-list](https://github.com/masihgh/iranian-bank-list) (MIT)
- Crypto icons: [spothq/cryptocurrency-icons](https://github.com/spothq/cryptocurrency-icons) (CC0); payment and coin marks: [Simple Icons](https://simpleicons.org) (CC0). All brand names and logos belong to their owners.
- Emoji keywords: Unicode CLDR
- QR codes: [Project Nayuki QR Code generator](https://github.com/nayuki/QR-Code-generator) (MIT, `modern/src/io/nayuki/qrcodegen`)
- Skin textures (leather, wood, denim, hexagons, stars): generated by `tools/themes/gen_skins.py` in this repo
- Fonts: SIL Open Font License (texts in `docs/licenses`)
- Word suggestions: frequency lists from [FrequencyWords](https://github.com/hermitdave/FrequencyWords) by Hermit Dave (content CC BY-SA 4.0).
- Offline speech to text: [tinyasr](https://github.com/dkaraush/tinyasr) by dkaraush and its models (GPL-3.0-or-later); Persian community models [Shenava Rizeh](https://huggingface.co/Reza2kn/Shenava-Rizeh-v1.6) (Reza2kn) and [Lombalo](https://huggingface.co/lombalo/persian-lombalo) (GPL-3.0). Models are downloaded in the app, not shipped in the APK.
- Licence: since 3.19.0 the app is distributed under the GNU GPL v3 (see `LICENSE`), because it includes tinyasr.

---

<div dir="rtl">

**کلید برد** کیبورد فارسی و انگلیسی مدرن، امن و بی‌تبلیغ برای اندروید ۵ تا ۱۶، ساخته‌ی میلاد. آخرین نسخه رو از بخش Releases دانلود کن.

</div>
