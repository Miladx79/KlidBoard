#!/usr/bin/env python3
"""Summarises ContrastProbe results.

usage: audit_report.py OUT_DIR RAW_DIR [RAW_DIR...]
Each RAW_DIR contains files/audit/<theme>/<surface>__<n>_<window>.json (+ .done markers).
Writes OUT_DIR/audit-summary.md, OUT_DIR/failures.tsv, OUT_DIR/matrix.json and exits 1 when any
element is below WCAG AA (4.5:1 text, 3:1 icons / large text / marks) or an expected surface is missing.
"""
import glob, json, os, sys

KB_SURFACES = ["main", "preview", "longpress", "emoji", "emoji_text", "clip", "saved", "tools", "tools_style",
               "tools_fantezi", "tools_erab", "tools_translate", "tools_translate_pick", "tools_sep", "tools_edit", "quick", "quick_cat", "quick_card",
               "onehand", "kb_pages"]


# every theme and every user-background case must be there (a theme whose keyboard never came up leaves
# no json at all and would otherwise simply not appear)
EXPECTED_THEMES = [str(i) for i in range(1, 41)] + ["bgGradient", "bgPhoto", "bgPaleOnDark", "bgPhotoLight"]


def surface_key(name):
    return "kb_pages" if name.startswith("kb_") or name.startswith("kbpages") else name


def main():
    out = sys.argv[1]
    raws = sys.argv[2:]
    os.makedirs(out, exist_ok=True)
    cells = {}          # (theme, surface) -> {"n": items, "fail": [...], "min": ratio}
    themes, settings_surfaces = set(), set()
    all_min = None
    total_items = 0
    heights = []       # 3.6.1 height rule: windows/panels taller than the keyboard (+4dp)
    height_checked = 0
    for raw in raws:
        for f in sorted(set(glob.glob(os.path.join(raw, "**", "files", "audit", "*", "*.json"), recursive=True))):
            if f.endswith("palette.json"):
                continue
            try:
                d = json.load(open(f, encoding="utf-8"))
            except Exception as e:
                print("bad json", f, e)
                continue
            th, surf = d["theme"], surface_key(d["surface"])
            if surf.startswith("act_"):
                th = "settings"
                settings_surfaces.add(surf)
            else:
                themes.add(th)
            c = cells.setdefault((th, surf), {"n": 0, "fail": [], "min": None, "files": set()})
            c["files"].add(os.path.basename(f))
            if "height_ok" in d:
                height_checked += 1
                if not d["height_ok"]:
                    heights.append((th, surf, d["window"], d.get("panel_h"), d.get("kb_h"), d.get("bar_h")))
            for it in d["items"]:
                total_items += 1
                c["n"] += 1
                r = it["ratio"]
                if it["min"] > 0:
                    margin = r
                    if c["min"] is None or margin < c["min"]:
                        c["min"] = margin
                    if all_min is None or r < all_min[0]:
                        all_min = (r, th, surf, it["label"])
                if not it["pass"]:
                    c["fail"].append(dict(it, window=d["window"], file=os.path.basename(f), theme=th, surface=surf))
    # expected cells
    missing = []
    if os.environ.get("AUDIT_PARTIAL") != "1":
        themes |= set(EXPECTED_THEMES)
    for th in sorted(themes, key=lambda x: int(x) if x.isdigit() else 999):
        if th in ("landscape", "shortkeys"):
            continue  # optional extra passes (other keyboard heights): measured when present, never "missing"
        for s in KB_SURFACES:
            c = cells.get((th, s))
            # the keyboard window itself has to be among the measured windows
            if c is None or not any("InputMethod" in f for f in c["files"]):
                missing.append((th, s))
    fails = [x for c in cells.values() for x in c["fail"]]
    with open(os.path.join(out, "failures.tsv"), "w", encoding="utf-8") as fo:
        fo.write("theme\tsurface\tkind\tlabel\tview\tratio\tmin\tfg\tbg\twindow\tfile\tnote\n")
        for x in sorted(fails, key=lambda x: (x["theme"], x["surface"], x["ratio"])):
            fo.write("\t".join(str(x.get(k, "")) for k in ["theme", "surface", "kind", "label", "view", "ratio", "min", "fg", "bg", "window", "file", "note"]) + "\n")
    # markdown matrix
    lines = ["# Contrast audit", "", "Items measured: %d. Failures: %d. Missing cells: %d." % (total_items, len(fails), len(missing)),
             "Height rule (no panel taller than the keyboard + 4dp): %d windows checked, %d too tall." % (height_checked, len(heights))]
    if all_min:
        lines.append("Lowest measured ratio among checked items: %.2f (theme %s, %s, %s)" % all_min)
    lines += ["", "| theme | " + " | ".join(KB_SURFACES) + " |", "|---|" + "---|" * len(KB_SURFACES)]
    for th in sorted(themes, key=lambda x: int(x) if x.isdigit() else 999):
        row = []
        for s in KB_SURFACES:
            c = cells.get((th, s))
            if c is None:
                row.append("—")
            elif c["fail"]:
                row.append("✗%d" % len(c["fail"]))
            else:
                row.append("✓%s" % ("" if c["min"] is None else "%.1f" % c["min"]))
        lines.append("| %s | %s |" % (th, " | ".join(row)))
    if settings_surfaces:
        lines += ["", "| settings surface | result |", "|---|---|"]
        for s in sorted(settings_surfaces):
            c = cells[("settings", s)]
            lines.append("| %s | %s |" % (s, ("✗%d" % len(c["fail"])) if c["fail"] else ("✓%s" % ("" if c["min"] is None else "%.1f" % c["min"]))))
    if fails:
        lines += ["", "## Failures (first 300)", "", "| theme | surface | kind | label | ratio | min | fg | bg | window |", "|---|---|---|---|---|---|---|---|---|"]
        for x in sorted(fails, key=lambda x: (x["theme"], x["surface"], x["ratio"]))[:300]:
            lines.append("| %s | %s | %s | %s | %.2f | %.1f | %s | %s | %s |" % (x["theme"], x["surface"], x["kind"], x["label"].replace("|", "/"), x["ratio"], x["min"], x["fg"], x["bg"], x["window"]))
    if heights:
        lines += ["", "## Too tall", "", "| theme | surface | window | panel px | keyboard px | bar px |", "|---|---|---|---|---|---|"]
        lines += ["| %s | %s | %s | %s | %s | %s |" % h for h in heights]
    if missing:
        lines += ["", "## Missing", ""] + ["- theme %s: %s" % m for m in missing]
    open(os.path.join(out, "audit-summary.md"), "w", encoding="utf-8").write("\n".join(lines) + "\n")
    json.dump({"%s|%s" % k: {"n": v["n"], "fail": len(v["fail"]), "min": v["min"]} for k, v in cells.items()},
              open(os.path.join(out, "matrix.json"), "w"), indent=1)
    print("\n".join(lines[:8]))
    print("FAILURES", len(fails), "MISSING", len(missing), "TOO_TALL", len(heights), "HEIGHT_CHECKED", height_checked)
    sys.exit(1 if fails or missing or heights or (height_checked == 0 and os.environ.get("AUDIT_PARTIAL") != "1") else 0)


if __name__ == "__main__":
    main()
