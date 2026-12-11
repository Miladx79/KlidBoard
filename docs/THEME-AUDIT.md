# Theme readability audit (3.6.0)

Every cell is filled by the CI contrast audit (`tools/ci/theme_audit.sh` → `ContrastProbe`), which opens the surface on the API 34 emulator, renders each window with and without its foregrounds and measures the WCAG contrast of every text, hint, icon, radio mark, key label and key icon against the real pixels behind it.

✓ = measured, every text ≥ 4.5:1 and every icon / large text / mark ≥ 3:1 (number = lowest ratio in the cell). ✗ = at least one pair below. — = not measured.

CI run: https://github.com/Miladx79/KlidBoard/actions/runs/48163980827

Surfaces: `main` keyboard + smart bar; `kb_pages` all keyboard pages (fa/en letters, symbols 1-6, numbers, fancy fonts); `preview` key preview; `longpress` long-press popup; `emoji` emoji panel + tabs; `emoji_text` emoji text/kaomoji tab; `clip` clipboard popup; `saved` saved texts popup + search; `tools` «امکانات بیشتر» grid; `tools_style` writing styles; `tools_fantezi` beautifier; `tools_erab` diacritics; `tools_translate` translate + radio lists; `tools_sep` separator; `tools_edit` edit panel; `quick` quick info; `quick_cat` quick info category; `onehand` one-hand rail

| # | theme | main | kb_pages | preview | longpress | emoji | emoji_text | clip | saved | tools | tools_style | tools_fantezi | tools_erab | tools_translate | tools_sep | tools_edit | quick | quick_cat | onehand |
|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|---|
| 1 | سفید (پیشفرض) | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 7.2 | ✓ 7.2 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.2 | ✓ 7.2 | ✓ 7.2 | ✓ 3.8 | ✓ 7.2 | ✓ 6.9 | ✓ 3.7 | ✓ 6.8 | ✓ 15.2 |
| 2 | خاکستری (روشن) | ✓ 17.1 | ✓ 17.1 | ✓ 17.1 | ✓ 17.1 | ✓ 5.4 | ✓ 5.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 9.7 | ✓ 9.7 | ✓ 3.1 | ✓ 9.7 | ✓ 5.6 | ✓ 3.7 | ✓ 6.8 | ✓ 17.1 |
| 3 | مشکی (Klid Board) | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 7.4 | ✓ 7.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 11.4 | ✓ 11.4 | ✓ 3.6 | ✓ 11.4 | ✓ 8.2 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 4 | شیشه ای , متن سفید | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 7.4 | ✓ 7.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 11.4 | ✓ 11.4 | ✓ 3.6 | ✓ 11.4 | ✓ 8.2 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 5 | شیشه ای , متن مشکی | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 8.7 | ✓ 8.7 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.4 | ✓ 9.9 | ✓ 9.9 | ✓ 3.2 | ✓ 9.9 | ✓ 6.9 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 6 | شیشه ای برجسته , متن سفید | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 7.4 | ✓ 7.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 11.4 | ✓ 11.4 | ✓ 3.6 | ✓ 11.4 | ✓ 8.2 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 7 | شیشه ای برجسته , متن مشکی | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 8.7 | ✓ 8.7 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.4 | ✓ 9.9 | ✓ 9.9 | ✓ 3.2 | ✓ 9.9 | ✓ 6.9 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 8 | خاکستری متریال | ✓ 13.2 | ✓ 13.2 | ✓ 13.2 | ✓ 13.2 | ✓ 4.7 | ✓ 4.7 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.2 | ✓ 8.2 | ✓ 8.2 | ✓ 3.0 | ✓ 8.2 | ✓ 4.7 | ✓ 3.7 | ✓ 6.8 | ✓ 13.2 |
| 9 | سفید متریال | ✓ 18.2 | ✓ 18.2 | ✓ 18.2 | ✓ 18.2 | ✓ 8.1 | ✓ 8.1 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.4 | ✓ 8.1 | ✓ 8.1 | ✓ 3.7 | ✓ 8.1 | ✓ 7.7 | ✓ 3.7 | ✓ 6.8 | ✓ 18.2 |
| 10 | اپل آی او اس | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 7.2 | ✓ 7.2 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.2 | ✓ 7.2 | ✓ 7.2 | ✓ 3.8 | ✓ 7.2 | ✓ 6.9 | ✓ 3.7 | ✓ 6.8 | ✓ 15.2 |
| 11 | سامسونگ Nature UX 6 | ✓ 11.3 | ✓ 11.3 | ✓ 11.3 | ✓ 11.3 | ✓ 4.8 | ✓ 4.8 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 4.8 | ✓ 4.8 | ✓ 3.7 | ✓ 4.8 | ✓ 5.7 | ✓ 3.7 | ✓ 4.8 | ✓ 11.3 |
| 12 | سامسونگ Nature UX 4 | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 15.2 | ✓ 5.1 | ✓ 5.1 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 9.1 | ✓ 9.1 | ✓ 3.2 | ✓ 9.1 | ✓ 5.1 | ✓ 3.7 | ✓ 6.8 | ✓ 15.2 |
| 13 | خط باریک متن سفید | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 7.4 | ✓ 7.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 11.4 | ✓ 11.4 | ✓ 3.6 | ✓ 11.4 | ✓ 8.2 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 14 | خط باریک متن مشکی | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 8.7 | ✓ 8.7 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.4 | ✓ 9.9 | ✓ 9.9 | ✓ 3.2 | ✓ 9.9 | ✓ 6.9 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 15 | متریال یو روشن | ✓ 15.3 | ✓ 15.3 | ✓ 15.3 | ✓ 15.3 | ✓ 6.1 | ✓ 6.1 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 6.1 | ✓ 6.1 | ✓ 6.1 | ✓ 3.4 | ✓ 6.1 | ✓ 6.7 | ✓ 3.7 | ✓ 6.1 | ✓ 15.3 |
| 16 | متریال یو تیره | ✓ 14.2 | ✓ 14.2 | ✓ 14.2 | ✓ 14.2 | ✓ 5.4 | ✓ 5.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.5 | ✓ 8.5 | ✓ 8.5 | ✓ 3.1 | ✓ 8.5 | ✓ 6.1 | ✓ 3.7 | ✓ 6.8 | ✓ 14.2 |
| 17 | مشکی مطلق AMOLED | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 21.0 | ✓ 6.9 | ✓ 6.9 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 11.4 | ✓ 11.4 | ✓ 11.4 | ✓ 3.6 | ✓ 11.4 | ✓ 9.3 | ✓ 3.7 | ✓ 6.8 | ✓ 21.0 |
| 18 | آی‌او‌اس جدید | ✓ 14.0 | ✓ 14.0 | ✓ 14.0 | ✓ 14.0 | ✓ 6.6 | ✓ 6.6 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 6.7 | ✓ 6.7 | ✓ 3.9 | ✓ 6.7 | ✓ 6.0 | ✓ 3.7 | ✓ 6.7 | ✓ 14.0 |
| 19 | آبی شب | ✓ 14.5 | ✓ 14.5 | ✓ 14.5 | ✓ 14.5 | ✓ 6.0 | ✓ 6.0 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.0 | ✓ 8.6 | ✓ 8.6 | ✓ 3.1 | ✓ 8.6 | ✓ 5.1 | ✓ 3.7 | ✓ 6.8 | ✓ 14.5 |
| 20 | صورتی ملایم | ✓ 13.6 | ✓ 13.6 | ✓ 13.6 | ✓ 13.6 | ✓ 5.5 | ✓ 5.5 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.6 | ✓ 5.5 | ✓ 5.5 | ✓ 3.5 | ✓ 5.5 | ✓ 4.9 | ✓ 3.7 | ✓ 5.5 | ✓ 13.6 |
| 21 | رنگ والپیپر – تیره (Material You) | ✓ 15.1 | ✓ 15.1 | ✓ 15.1 | ✓ 15.1 | ✓ 5.4 | ✓ 5.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 9.0 | ✓ 9.0 | ✓ 9.0 | ✓ 3.2 | ✓ 9.0 | ✓ 6.5 | ✓ 3.7 | ✓ 6.8 | ✓ 15.1 |
| 22 | رنگ والپیپر – روشن (Material You) | ✓ 15.1 | ✓ 15.1 | ✓ 15.1 | ✓ 15.1 | ✓ 6.0 | ✓ 6.0 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 6.0 | ✓ 6.0 | ✓ 6.0 | ✓ 3.4 | ✓ 6.0 | ✓ 6.3 | ✓ 3.7 | ✓ 6.0 | ✓ 15.1 |
| 23 | گوگل روشن | ✓ 13.8 | ✓ 13.8 | ✓ 13.8 | ✓ 13.8 | ✓ 5.5 | ✓ 5.5 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 5.5 | ✓ 5.5 | ✓ 5.5 | ✓ 3.8 | ✓ 5.5 | ✓ 6.2 | ✓ 3.7 | ✓ 5.5 | ✓ 13.8 |
| 24 | گوگل تیره | ✓ 13.4 | ✓ 13.4 | ✓ 13.4 | ✓ 13.4 | ✓ 5.2 | ✓ 5.2 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.1 | ✓ 8.1 | ✓ 8.1 | ✓ 3.2 | ✓ 8.1 | ✓ 5.8 | ✓ 3.7 | ✓ 6.8 | ✓ 13.4 |
| 25 | فیروزه‌ای | ✓ 13.9 | ✓ 13.9 | ✓ 13.9 | ✓ 13.9 | ✓ 4.7 | ✓ 4.7 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.5 | ✓ 8.5 | ✓ 8.5 | ✓ 3.1 | ✓ 8.5 | ✓ 6.1 | ✓ 3.7 | ✓ 6.8 | ✓ 13.9 |
| 26 | زعفرانی | ✓ 12.6 | ✓ 12.6 | ✓ 12.6 | ✓ 12.6 | ✓ 5.2 | ✓ 5.2 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 5.2 | ✓ 5.2 | ✓ 3.3 | ✓ 5.2 | ✓ 5.0 | ✓ 3.7 | ✓ 5.2 | ✓ 12.6 |
| 27 | لاجوردی | ✓ 14.6 | ✓ 14.6 | ✓ 14.6 | ✓ 14.6 | ✓ 5.0 | ✓ 5.0 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 8.8 | ✓ 8.8 | ✓ 3.2 | ✓ 8.8 | ✓ 5.1 | ✓ 3.7 | ✓ 6.8 | ✓ 14.6 |
| 28 | بنفش شب | ✓ 14.6 | ✓ 14.6 | ✓ 14.6 | ✓ 14.6 | ✓ 5.6 | ✓ 5.6 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.7 | ✓ 8.7 | ✓ 8.7 | ✓ 3.1 | ✓ 8.7 | ✓ 6.3 | ✓ 3.7 | ✓ 6.8 | ✓ 14.6 |
| 29 | نعنایی | ✓ 12.0 | ✓ 12.0 | ✓ 12.0 | ✓ 12.0 | ✓ 5.0 | ✓ 5.0 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 5.0 | ✓ 5.0 | ✓ 5.0 | ✓ 3.4 | ✓ 5.0 | ✓ 5.3 | ✓ 3.7 | ✓ 5.0 | ✓ 12.0 |
| 30 | مرجانی | ✓ 12.8 | ✓ 12.8 | ✓ 12.8 | ✓ 12.8 | ✓ 5.4 | ✓ 5.4 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.7 | ✓ 5.4 | ✓ 5.4 | ✓ 3.5 | ✓ 5.4 | ✓ 5.3 | ✓ 3.7 | ✓ 5.4 | ✓ 12.8 |
| 31 | گرافیت بدون حاشیه | ✓ 13.4 | ✓ 13.4 | ✓ 13.4 | ✓ 13.4 | ✓ 5.3 | ✓ 5.3 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.1 | ✓ 8.1 | ✓ 8.1 | ✓ 3.2 | ✓ 8.1 | ✓ 5.5 | ✓ 3.7 | ✓ 6.8 | ✓ 13.4 |
| 32 | کاغذی بدون حاشیه | ✓ 15.3 | ✓ 15.3 | ✓ 15.3 | ✓ 15.3 | ✓ 6.1 | ✓ 6.1 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.7 | ✓ 6.1 | ✓ 6.1 | ✓ 3.2 | ✓ 6.1 | ✓ 4.9 | ✓ 3.7 | ✓ 6.1 | ✓ 15.3 |
| 33 | شب ایرانی | ✓ 13.8 | ✓ 13.8 | ✓ 13.8 | ✓ 13.8 | ✓ 5.6 | ✓ 5.6 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 8.3 | ✓ 8.3 | ✓ 8.3 | ✓ 3.0 | ✓ 8.3 | ✓ 6.1 | ✓ 3.7 | ✓ 6.8 | ✓ 13.8 |
| 34 | یاسی | ✓ 13.1 | ✓ 13.1 | ✓ 13.1 | ✓ 13.1 | ✓ 5.3 | ✓ 5.3 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 5.3 | ✓ 5.3 | ✓ 3.6 | ✓ 5.3 | ✓ 5.4 | ✓ 3.7 | ✓ 5.3 | ✓ 13.1 |
| 35 | صورتی کیوت | ✓ 7.3 | ✓ 7.3 | ✓ 7.3 | ✓ 7.3 | ✓ 4.8 | ✓ 4.8 | ✓ 7.3 | ✓ 7.2 | ✓ 3.5 | ✓ 4.6 | ✓ 4.8 | ✓ 4.8 | ✓ 3.9 | ✓ 4.8 | ✓ 5.3 | ✓ 3.7 | ✓ 4.8 | ✓ 7.3 |
| 36 | هلویی | ✓ 7.2 | ✓ 7.2 | ✓ 7.2 | ✓ 7.2 | ✓ 4.7 | ✓ 4.7 | ✓ 7.2 | ✓ 7.2 | ✓ 3.5 | ✓ 4.7 | ✓ 4.7 | ✓ 4.7 | ✓ 3.7 | ✓ 4.7 | ✓ 5.2 | ✓ 3.7 | ✓ 4.7 | ✓ 7.2 |
| 37 | پشمک | ✓ 7.9 | ✓ 7.9 | ✓ 7.9 | ✓ 7.9 | ✓ 4.8 | ✓ 4.8 | ✓ 7.9 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 4.8 | ✓ 4.8 | ✓ 3.9 | ✓ 4.8 | ✓ 5.5 | ✓ 3.7 | ✓ 4.8 | ✓ 7.9 |
| 38 | شیر توت‌فرنگی | ✓ 7.8 | ✓ 7.8 | ✓ 7.8 | ✓ 7.8 | ✓ 4.7 | ✓ 4.7 | ✓ 7.8 | ✓ 7.2 | ✓ 3.5 | ✓ 4.7 | ✓ 4.7 | ✓ 4.7 | ✓ 3.5 | ✓ 4.7 | ✓ 5.4 | ✓ 3.7 | ✓ 4.7 | ✓ 7.8 |
| 39 | آبی نوزادی | ✓ 7.4 | ✓ 7.4 | ✓ 7.4 | ✓ 7.4 | ✓ 4.7 | ✓ 4.7 | ✓ 7.4 | ✓ 7.2 | ✓ 3.5 | ✓ 4.7 | ✓ 4.7 | ✓ 4.7 | ✓ 3.7 | ✓ 4.7 | ✓ 5.4 | ✓ 3.7 | ✓ 4.7 | ✓ 7.4 |
| 40 | صورتی شب | ✓ 12.7 | ✓ 12.7 | ✓ 12.7 | ✓ 12.7 | ✓ 5.6 | ✓ 5.6 | ✓ 8.8 | ✓ 7.2 | ✓ 3.5 | ✓ 7.7 | ✓ 7.7 | ✓ 7.7 | ✓ 3.2 | ✓ 7.7 | ✓ 5.6 | ✓ 3.7 | ✓ 6.8 | ✓ 12.7 |
| bgGradient | custom gradient white→black (theme 8) | ✓ 5.0 | ✓ 5.0 | ✓ 5.0 | ✓ 5.0 | ✓ 4.5 | ✓ 4.5 | ✓ 5.0 | ✓ 5.0 | ✓ 3.5 | ✓ 4.5 | ✓ 4.5 | ✓ 4.5 | ✓ 4.5 | ✓ 4.5 | ✓ 5.0 | ✓ 3.7 | ✓ 4.5 | ✓ 5.0 |
| bgPhoto | custom busy photo (AMOLED theme) | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 4.5 | ✓ 4.5 | ✓ 4.6 | ✓ 4.6 | ✓ 3.5 | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 4.6 | ✓ 3.7 | ✓ 4.6 | ✓ 4.6 |
| bgPaleOnDark | custom pale colour on Material You dark | ✓ 8.5 | ✓ 8.5 | ✓ 8.5 | ✓ 8.5 | ✓ 4.8 | ✓ 4.8 | ✓ 8.5 | ✓ 7.2 | ✓ 3.5 | ✓ 4.8 | ✓ 5.5 | ✓ 5.5 | ✓ 3.1 | ✓ 5.5 | ✓ 4.7 | ✓ 3.7 | ✓ 5.5 | ✓ 8.5 |
| bgPhotoLight | custom photo + pastel icon pack (M3 light) | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 | ✓ 3.2 |

## Settings screens, dialogs and sheets (light `_no` and dark `_yes` system mode)

| surface | result |
|---|---|
| act_AboutActivity_no | ✓ 3.6 |
| act_AboutActivity_yes | ✓ 3.1 |
| act_About_no | ✓ 5.8 |
| act_About_yes | ✓ 3.1 |
| act_BarOrderActivity_no | ✓ 3.0 |
| act_BarOrderActivity_yes | ✓ 3.1 |
| act_BgStudio_no | ✓ 3.7 |
| act_BgStudio_yes | ✓ 3.1 |
| act_CrashLogActivity_no | ✓ 7.9 |
| act_CrashLogActivity_yes | ✓ 3.1 |
| act_CustomKeys_no | ✓ 16.2 |
| act_CustomKeys_yes | ✓ 3.1 |
| act_FontPicker_no | ✓ 6.2 |
| act_FontPicker_yes | ✓ 3.1 |
| act_IconPackPicker_no | ✓ 5.8 |
| act_IconPackPicker_yes | ✓ 3.1 |
| act_KeyOptim_no | ✓ 4.6 |
| act_KeyOptim_yes | ✓ 3.1 |
| act_LMain_no | ✓ 5.8 |
| act_LMain_yes | ✓ 3.1 |
| act_Perf_en_yes | ✓ 3.6 |
| act_Perf_no | ✓ 3.2 |
| act_Perf_yes | ✓ 3.1 |
| act_QfOrderActivity_no | ✓ 3.0 |
| act_QfOrderActivity_yes | ✓ 3.1 |
| act_QuickFillActivity_en_yes | ✓ 3.2 |
| act_QuickFillActivity_no | ✓ 3.2 |
| act_QuickFillActivity_yes | ✓ 3.1 |
| act_Quick_no | ✓ 7.9 |
| act_Quick_yes | ✓ 3.1 |
| act_SizeChanger_no | ✓ 4.6 |
| act_SizeChanger_yes | ✓ 3.1 |
| act_ThemePicker_no | ✓ 5.8 |
| act_ThemePicker_yes | ✓ 3.1 |
| act_Vibrator_no | ✓ 5.7 |
| act_Vibrator_yes | ✓ 3.1 |
| act_WordDBDelete_no | ✓ 4.5 |
| act_WordDBDelete_yes | ✓ 3.1 |
| act_page_backup_no | ✓ 3.1 |
| act_page_backup_yes | ✓ 3.1 |
| act_page_bar_no | ✓ 3.1 |
| act_page_bar_yes | ✓ 3.1 |
| act_page_hw_no | ✓ 3.1 |
| act_page_hw_yes | ✓ 3.1 |
| act_page_look_no | ✓ 3.2 |
| act_page_look_yes | ✓ 3.1 |
| act_page_new_no | ✓ 3.1 |
| act_page_new_yes | ✓ 3.1 |
| act_page_typing_no | ✓ 3.1 |
| act_page_typing_yes | ✓ 3.1 |
| act_qf_add_no | ✓ 3.1 |
| act_qf_add_yes | ✓ 3.1 |
| act_qf_cat_no | ✓ 3.1 |
| act_qf_cat_yes | ✓ 3.1 |
| act_sheet_no | ✓ 3.1 |
| act_sheet_yes | ✓ 3.1 |

**848 / 848 cells verified.** Lowest ratio in a ticked cell: 3.01 (8, tools_translate)

## Visual review (by eye, CI screenshots, pixel_6 / API 34)

- **AMOLED (17)** – pure-black keyboard, white legends, smart-bar icons white; «امکانات بیشتر» grid keeps its coloured tiles with white glyphs; edit panel: dark keys, accent «همه» / «انتخاب». Nothing low-contrast seen.
- **Cute pink (35)** – pink keys with wine legends; tools grid on pale-pink cards; translate page: both language lists on one opaque light card, wine labels, pink radio marks.
- **Material You dark (21)** – slate keys, light legends, edit panel readable, accent in light blue.
- **Black Klid / dark themes** – same structure as AMOLED; no dark-on-dark text seen.
- **User backgrounds** – busy photo + pastel chip icon pack (M3 light): every glyph dark on its own pastel chip (the quick-fill glyph drew raw white before the tint fix); pale colour on Material You dark: translate lists on an opaque card.
- **Settings, dark mode** – start screen, custom keys list and icon-pack picker: light text on navy, chip previews readable.
- **Translate page (all themes)** – the two language lists sit on one opaque card; labels 14sp in a near-black (light themes) / near-white (dark themes) ink of the theme's hue, so thin words like «اردو» stay crisp.

