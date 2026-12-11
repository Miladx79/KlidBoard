#!/usr/bin/env python3
"""Renders docs/THEME-AUDIT.md from the CI contrast report.

usage: audit_checklist.py matrix.json run_url [visual_review.md] > docs/THEME-AUDIT.md
A cell is ticked only when the CI audit measured that surface for that theme and every text reached
4.5:1 and every icon / large text / radio mark reached 3:1 (WCAG 2.x AA).
"""
import json, sys

NAMES = ['سفید (پیشفرض)', 'خاکستری (روشن)', 'مشکی (Klid Board)', 'شیشه ای , متن سفید', 'شیشه ای , متن مشکی',
         'شیشه ای برجسته , متن سفید', 'شیشه ای برجسته , متن مشکی', 'خاکستری متریال', 'سفید متریال', 'اپل آی او اس',
         'سامسونگ Nature UX 6', 'سامسونگ Nature UX 4', 'خط باریک متن سفید', 'خط باریک متن مشکی', 'متریال یو روشن',
         'متریال یو تیره', 'مشکی مطلق AMOLED', 'آی‌او‌اس جدید', 'آبی شب', 'صورتی ملایم', 'رنگ والپیپر – تیره (Material You)',
         'رنگ والپیپر – روشن (Material You)', 'گوگل روشن', 'گوگل تیره', 'فیروزه‌ای', 'زعفرانی', 'لاجوردی', 'بنفش شب',
         'نعنایی', 'مرجانی', 'گرافیت بدون حاشیه', 'کاغذی بدون حاشیه', 'شب ایرانی', 'یاسی', 'صورتی کیوت', 'هلویی', 'پشمک',
         'شیر توت‌فرنگی', 'آبی نوزادی', 'صورتی شب']
CUSTOM = {"bgGradient": "custom gradient white→black (theme 8)", "bgPhoto": "custom busy photo (AMOLED theme)",
          "bgPaleOnDark": "custom pale colour on Material You dark", "bgPhotoLight": "custom photo + pastel icon pack (M3 light)"}
SURF = [("main", "keyboard + smart bar"), ("kb_pages", "all keyboard pages (fa/en letters, symbols 1-6, numbers, fancy fonts)"),
        ("preview", "key preview"), ("longpress", "long-press popup"), ("emoji", "emoji panel + tabs"),
        ("emoji_text", "emoji text/kaomoji tab"), ("clip", "clipboard popup"), ("saved", "saved texts popup + search"),
        ("tools", "«امکانات بیشتر» grid"), ("tools_style", "writing styles"), ("tools_fantezi", "beautifier"),
        ("tools_erab", "diacritics"), ("tools_translate", "translate + radio lists"), ("tools_sep", "separator"),
        ("tools_edit", "edit panel"), ("quick", "quick info"), ("quick_cat", "quick info category"), ("onehand", "one-hand rail")]


def main():
    m = json.load(open(sys.argv[1]))
    url = sys.argv[2] if len(sys.argv) > 2 else ""
    review = open(sys.argv[3], encoding="utf-8").read() if len(sys.argv) > 3 else ""
    cells = {}
    for k, v in m.items():
        th, s = k.split("|", 1)
        cells[(th, s)] = v
    out = ["# Theme readability audit (3.6.0)", "",
           "Every cell is filled by the CI contrast audit (`tools/ci/theme_audit.sh` → `ContrastProbe`), which opens the surface on the "
           "API 34 emulator, renders each window with and without its foregrounds and measures the WCAG contrast of every text, hint, "
           "icon, radio mark, key label and key icon against the real pixels behind it.",
           "", "✓ = measured, every text ≥ 4.5:1 and every icon / large text / mark ≥ 3:1 (number = lowest ratio in the cell). "
           "✗ = at least one pair below. — = not measured.", ""]
    if url:
        out += ["CI run: " + url, ""]
    out += ["Surfaces: " + "; ".join("`%s` %s" % s for s in SURF), ""]
    head = "| # | theme | " + " | ".join(s for s, _ in SURF) + " |"
    out += [head, "|---|---|" + "---|" * len(SURF)]
    rows = [(str(i + 1), NAMES[i]) for i in range(40)] + [(k, v) for k, v in CUSTOM.items()]
    ticked = total = 0
    worst = None
    for th, name in rows:
        r = []
        for s, _ in SURF:
            total += 1
            c = cells.get((th, s))
            if c is None:
                r.append("—")
            elif c["fail"]:
                r.append("✗")
            else:
                ticked += 1
                r.append("✓ %.1f" % c["min"] if c["min"] is not None else "✓")
                if c["min"] is not None and (worst is None or c["min"] < worst[0]):
                    worst = (c["min"], th, s)
        out.append("| %s | %s | %s |" % (th, name, " | ".join(r)))
    sett = sorted((k[1], v) for k, v in cells.items() if k[0] == "settings")
    if sett:
        out += ["", "## Settings screens, dialogs and sheets (light `_no` and dark `_yes` system mode)", "", "| surface | result |", "|---|---|"]
        for s, v in sett:
            total += 1
            if v["fail"]:
                out.append("| %s | ✗ |" % s)
            else:
                ticked += 1
                out.append("| %s | ✓ %s |" % (s, "%.1f" % v["min"] if v["min"] is not None else ""))
    out += ["", "**%d / %d cells verified.** Lowest ratio in a ticked cell: %s" % (ticked, total, "%.2f (%s, %s)" % worst if worst else "n/a")]
    if review:
        out += ["", review]
    print("\n".join(out))


if __name__ == "__main__":
    main()
