# Theming and readability (3.6.0)

## Why things were unreadable
* Every panel decided its own colours: `dark ? 0xFFF1F3FA : 0xFF171A26`, cards `0x1AFFFFFF`, the emoji panel had two
  hard-coded palettes, the edit panel was always white, the one-hand rail guessed from one pixel.
* "Dark" came from different places: the theme's flag (`b.a.b`), the luminance of one pixel of the keyboard
  background, or a fallback of `0xFF1B1C20` when the background was a gradient – so a light gradient got white text.
* Coloured fills (squircle icons, the quick-info «+ افزودن» pill, colourful icon packs) put a white glyph on
  saffron / mint / pastel colours (≈ 2:1).
* The classic tools (fancy text, diacritics, separator, translate) lived in the original toolbox popup. 3.4.x/3.5.x
  repainted that popup after the fact and tried to hide its 3×3 grid with a one-shot layout listener; the popup
  window is recreated when the keyboard is hidden and shown again, the listener was lost, and `ToolBox.e()` (which
  always resets to the grid) brought the old menu back.

## What it is now
Same idea as FlorisBoard's Snygg ("every surface has an explicit foreground") and Material 3 colour roles,
plus HeliBoard's "adjust if the contrast is bad".

* `Palette` – the single source of truth inside the keyboard window. Built from the keyboard background that is
  really on screen (theme colour, theme picture, user colour, gradient or photo; averaged when not flat):
  `surface, surfaceVariant (tiles/cards), surfaceHigh (bars/popups), onSurface, onSurfaceVariant, primary,
  primaryText, onPrimary, primaryContainer, onPrimaryContainer, outline, ripple`. Each theme (1‥40) has an accent.
  Every foreground role is passed through `Contrast` against every surface it is used on.
* `Contrast` – WCAG 2.x relative luminance / ratio, `ensure(fg, bg, min)` moves a colour towards black or white
  (keeping its hue as long as possible) until it reaches `min`; `ensureContainer` darkens/lightens a fill under a
  fixed white glyph. Text 4.5:1, icons / outlines / large text 3:1.
* Panels that take colours only from `Palette`: tools menu and all its pages, quick info, edit panel, emoji panel,
  one-hand rail, translate radio buttons. `Ui.squircleIcon` and `IconPack` chips keep their glyph at ≥ 3:1.
  Chip glyphs are coloured by tint (not a colour filter: `ImageView.clearColorFilter()` reaches every layer of a
  `LayerDrawable`); `ContrastProbe` hides only layers 1+ of a chip, so the glyph is judged against its own chip,
  and `ThemeGuard.repair` tints only those layers.
* `ThemeGuard` – for surfaces drawn by the original smali code: key label colour and monochrome key icons are
  checked against the key drawable rendered over the keyboard background (all extremes of a photo), the key
  preview bubble, the smart bar (a scrim of the average colour is laid over photos/gradients until the bar
  foreground reaches 4.5:1 on its darkest and lightest pixel) and legacy popups (`Lang.popAt` → measured with
  `ContrastProbe`; only failing pairs are changed, so the clipboard/saved-text look stays as it was).
* Settings screens and dialogs – `ThemeGuard.watchScreen` is attached to every activity window
  (`Lang` lifecycle callbacks, `onActivityResumed`) and every dialog (`Lang.dialog`, plus any application
  window that takes the focus from a watched screen – the dialogs the original code builds itself). After layout,
  after the content changes and when scrolling stops (debounced 350 ms, skipped when the visible texts/colours
  did not change) the window is measured with `ContrastProbe` and only failing pairs are recoloured – this is
  what fixes the old smali screens (white-on-white in dark mode, black on the dark custom-keys list).
* The old toolbox popup is gone: `view/d.e()` calls `ToolsPanel.open`, the popup is never inflated, the layout
  `toolbox_panel` and `smartbar/ToolBox` + its listener classes are deleted. The tools are ported 1:1 in `ClassicTools`.

## How it is verified
`ContrastProbe` renders a window twice – as is and with every foreground transparent (text, hints, link colour,
compound drawables, icons, check/radio marks, seek bars; for the canvas-drawn keyboard the label colour and key icons) – and in each
element's bounds compares the two pictures: changed pixels are the foreground, the same pixels in the second
picture are what is really behind it. The glyph core is every pixel that changed by at least 60 % of the
strongest change; text is scored by the upper quartile of the per-pixel ratios of that core (the colour the letters
are drawn in against what is really behind them, without the soft rim of anti-aliasing), icons, check marks and key
icons by the 90th percentile (WCAG 1.4.11 compares the graphic's colour with its neighbour). Colour emoji inside a
text are ignored (only pixels that are a blend of the text colour and the background count), pictures (colour
emoji cells, stickers – more than a quarter of the pixels are neither of the two main colours nor their mix) are
not checked, and anything under the status/navigation bar scrim is clipped.
Elements whose content leaves no trace are re-rendered in magenta: if it then shows, the foreground was the same
colour as its background (a failure); if not, it is covered and not visible anyway.

CI (`.github/workflows/build.yml`): `theme-audit` runs `tools/ci/theme_audit.sh` on the API 34 emulator in
10 shards (themes 1‥40 in 8 shards, user backgrounds, settings screens in light and dark mode), opening every
surface through the debug-only `TestHook` broadcast and writing JSON + JPEG per window. `audit-report`
merges them with `tools/ci/audit_report.py` and fails the run if any pair is below the threshold or a surface is
missing. `docs/THEME-AUDIT.md` is generated from that report (`tools/ci/audit_checklist.py`).

## Panel height (3.6.1)
* Every panel drawn over the keyboard lives in `KbFrame` (the frame that holds the keyboard view as child 0).
  `KbFrame.onMeasure` measures the keyboard view first and gives every other child exactly that height
  (MATCH_PARENT → EXACTLY, wrap_content → AT_MOST, fixed sizes clamped), and the frame itself is never taller.
  Before, the frame was `wrap_content` and a panel's ScrollView / long radio lists made it grow past the keyboard
  and push the app up (quick info with many cards, the translate page). Same idea as Gboard / HeliBoard /
  FlorisBoard, which give clipboard and emoji the measured keyboard height and scroll inside. The height is the
  keyboard view's own every time, so it follows the key-height setting and landscape; the last value is kept for
  the case where the keyboard view is hidden.
* Legacy popups that replace the keyboard (PopUpControl: emoji, clipboard, voice – shown at the top of the input
  window) are set to exactly keys + smart bar in `Lang.popAt` (`KbFrame.fitPopup`) instead of "keyboard + 46sp".
* Long-press on Enter (`view/d.g()`) opens `SavedPanel` (modern, Palette, inside `KbFrame`) instead of the white
  `overlaypop_saved_text` popup. `LegacyStyle` gives the clipboard sheet, the voice page buttons and the
  language-switch circle (swipe on space) the keyboard's look.
* CI: `TestHook` writes `kb_h / bar_h / panel_h / height_ok` into every window JSON; `audit_report.py` fails the run
  when any keyboard panel or keyboard popup is taller than the keyboard (+ the smart bar for popups that cover it)
  plus 4 dp. `tb seed` loads 14 bank cards and 12 saved texts first, so the lists are longer than the keyboard.
  The custom shard also runs every surface once with short keys (`shortkeys`: key height 20 %, optional cell).

## Translate bar (3.6.2)
* The translate page used to be a panel over the keys whose «text box» was a plain TextView – nothing could be typed
  into it, so with an empty app field «ترجمه» found no text and only raised a toast (not shown on some phones).
* `TranslateBar` now takes the smart bar's place above the visible keyboard (Gboard's translate mode): language chips
  «از ▾ ⇄ به ▾» + close, the box + «ترجمه», the result + «جایگذاری». The language lists open as a picker over the keys
  (inside `KbFrame`, so the height rule still holds).
* Key routing: `KlidBoardMain.getCurrentInputConnection()` (smali override) returns `TranslateBar.route(...)` – the
  box's own `BaseInputConnection` while the bar is open, the app's connection otherwise. So every edit path of the
  original keyboard (commit/compose text, DEL / cursor key events, Enter = editor action) lands in the box. The bar's
  own access to the app (selected-text pickup, paste) goes through `TranslateBar.real()`.
* Colours: chips/box/result from `Palette` (box text onSurface on surfaceVariant, messages primaryText, selection
  tint mixed from primary until onSurface keeps 4.6:1).
* CI: `theme_audit.sh` audits `tools_translate` (bar + keyboard, after an empty request) and `tools_translate_pick`;
  `smoke_test.sh` types into the box with real key taps and fails the job if the text does not arrive, if it leaks
  into the app field, or if «ترجمه» does not fire a request.
* Key positions for that test come from the `keys` TestHook dump, which reads the Keyboard through
  `view/d.getKeyboard()`. Never look it up by field name on the KlidBoardView: KlidBoardView declares its own fields
  `c` (boolean), `g`, `k`… that hide view/d's `c` (Keyboard), `g` (key text colour), `k` (preview) — a by-name
  reflection lookup returns the subclass field (this made the first 3.6.2 CI run report "no letter keys").
  The test also fails if any key centre lies above the bar's text box (keys covered by the bar).
