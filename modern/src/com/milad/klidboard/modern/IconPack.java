package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

/** Smart-bar icon packs. "k" = classic (theme's own icons), r/f/o/s = Material Symbols styles, c = colourful chips. */
public final class IconPack {
    private IconPack() {}

    public static final String PREF = "km_icon_pack";
    public static final String[] PACKS = {"r", "f", "o", "s", "m", "c", "q", "g", "t", "p", "b", "h", "n", "k"};
    public static final String[] NAMES = {"گرد", "توپر", "خطی", "تیز", "رنگی بی‌قاب", "دایره‌ی رنگی", "مربع رنگی (iOS)", "گرادیان", "ملایم", "پاستلی", "حلقه‌ای", "شیشه‌ای", "نئون", "کلاسیک"};
    static final String[] KEYS = {"emoji", "toolboxl", "google", "ctl", "ctr", "sellall", "cut", "copy", "paste", "cp", "quick", "x_undo", "x_redo", "x_selword", "x_wleft", "x_wright", "x_home", "x_end", "x_delword", "x_pasteplain", "x_calc", "x_digits", "x_qr", "x_zwnj", "x_date", "x_translate", "x_esearch", "x_onehand", "x_incognito", "x_theme", "x_settings", "x_share", "x_hide", "x_lockqi"};
    static final int[] CHIP = {0xFF2E4AA8, 0xFF14A39A, 0xFFF0A43A, 0xFF7A5AE0, 0xFFE0567A, 0xFF2F9BE0, 0xFF34A853};

    public static String pack(Context c) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(c).getString(PREF, "r");
        } catch (Throwable t) {
            return "r";
        }
    }

    static int res(Context c, String name, String type) {
        return c.getResources().getIdentifier(name, type, c.getPackageName());
    }

    /** Drawable for one icon key in a pack, tinted with fg. Null for classic. */
    public static Drawable icon(Context c, String pack, String key, int fg, int index) {
        if ("k".equals(pack)) return null;
        String base = ("r".equals(pack) || "o".equals(pack) || "s".equals(pack)) ? pack : "f";
        int r = res(c, "km_ip_" + base + "_" + key, "drawable");
        if (r == 0) return null;
        Drawable d = c.getResources().getDrawable(r).mutate();
        float dens = c.getResources().getDisplayMetrics().density;
        // 3.11 packs: m = coloured glyph only (Samsung-like), b = coloured ring, h = glass bubble, n = neon glow
        if ("m".equals(pack)) {
            int col = CHIP[index % CHIP.length];
            int bg = fg == 0 ? 0xFF808080 : Contrast.best(fg);
            d.setTintList(android.content.res.ColorStateList.valueOf(Contrast.ensure(Ui.mix(col, bg == 0xFF000000 ? 0xFFFFFFFF : 0xFF000000, 18), bg, Contrast.ICON)));
            d.setTintMode(PorterDuff.Mode.SRC_IN);
            // a one-layer LayerDrawable: the bar painter leaves «chips» alone, so the colours stay
            return new LayerDrawable(new Drawable[]{d});
        }
        if ("b".equals(pack) || "h".equals(pack) || "n".equals(pack)) {
            int col = CHIP[index % CHIP.length];
            int under = fg == 0 ? 0xFF808080 : Contrast.best(fg);
            boolean darkBar = under == 0xFF000000;
            GradientDrawable ring = new GradientDrawable();
            ring.setShape(GradientDrawable.OVAL);
            int glyph;
            if ("b".equals(pack)) {
                int c2 = Contrast.ensure(darkBar ? Ui.mix(col, 0xFFFFFFFF, 30) : col, under, Contrast.ICON);
                ring.setStroke(Math.round(1.6f * dens), c2);
                glyph = c2;
            } else if ("h".equals(pack)) {
                ring.setColor(darkBar ? 0x26FFFFFF : 0x14000000);
                ring.setStroke(Math.max(1, Math.round(0.8f * dens)), darkBar ? 0x40FFFFFF : 0x22000000);
                glyph = fg;
            } else {
                int neon = Ui.mix(col, 0xFFFFFFFF, 35);
                ring.setColor(Ui.alpha(neon, 0x1F));
                ring.setStroke(Math.round(1.4f * dens), Ui.alpha(neon, 0xCC));
                glyph = Contrast.ensure(neon, darkBar ? 0xFF000000 : 0xFFFFFFFF, Contrast.ICON);
            }
            d.setTintList(android.content.res.ColorStateList.valueOf(glyph));
            d.setTintMode(PorterDuff.Mode.SRC_IN);
            int in = (int) (5f * dens);
            return new LayerDrawable(new Drawable[]{ring, new InsetDrawable(d, in)});
        }
        boolean chip = "c".equals(pack) || "q".equals(pack) || "g".equals(pack) || "t".equals(pack) || "p".equals(pack);
        if (chip) {
            // Chip colours are contrast-checked: the glyph always reaches 3:1 on its chip.
            int col = CHIP[index % CHIP.length];
            GradientDrawable bg;
            int glyph = 0xFFFFFFFF;
            if ("g".equals(pack)) {
                int safe = Ui.glyphSafe(Ui.mix(col, 0xFFFFFFFF, 25));
                bg = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{safe, Ui.glyphSafe(Ui.mix(col, 0xFF000000, 15))});
                bg.setShape(GradientDrawable.OVAL);
            } else {
                bg = new GradientDrawable();
                if ("q".equals(pack) || "p".equals(pack)) bg.setCornerRadius(9 * dens);
                else bg.setShape(GradientDrawable.OVAL);
                if ("t".equals(pack)) {
                    int chipBg = Contrast.over(Ui.alpha(col, 0x40), fg == 0 ? 0xFF808080 : Contrast.best(fg));
                    bg.setColor(Ui.alpha(col, 0x40));
                    glyph = Contrast.ensure(Ui.mix(col, 0xFFFFFFFF, 35), chipBg, Contrast.ICON);
                } else if ("p".equals(pack)) {
                    int chipBg = Ui.mix(col, 0xFFFFFFFF, 72);
                    bg.setColor(chipBg);
                    glyph = Contrast.ensure(Ui.mix(col, 0xFF000000, 20), chipBg, Contrast.ICON);
                } else bg.setColor(Ui.glyphSafe(col));
            }
            // Tint, not a colour filter: ImageView.clearColorFilter()/setColorFilter() reach every layer of a
            // LayerDrawable and would wipe a filter here (the glyph then drew in its raw white).
            d.setTintList(android.content.res.ColorStateList.valueOf(glyph));
            d.setTintMode(PorterDuff.Mode.SRC_IN);
            int in = (int) (4.5f * dens);
            return new LayerDrawable(new Drawable[]{bg, new InsetDrawable(d, in)});
        }
        d.setColorFilter(fg, PorterDuff.Mode.SRC_IN);
        return d;
    }

    /** Re-skins the smart bar's buttons. */
    public static void apply(View bar) {
        if (bar == null) return;
        Context c = bar.getContext();
        String pack = pack(c);
        int fg = ThemeGuard.barForeground(bar);
        if ("k".equals(pack)) {
            for (int i = 0; i < KEYS.length; i++) {
                if (!KEYS[i].startsWith("x_")) continue;
                View v = bar.findViewWithTag(KEYS[i]);
                Drawable d = icon(c, "r", KEYS[i], fg, i);
                if (v instanceof ImageView && d != null) ((ImageView) v).setImageDrawable(d);
            }
            applySize(c, bar);
            return;
        }
        for (int i = 0; i < KEYS.length; i++) {
            View v;
            if ("quick".equals(KEYS[i])) v = bar.findViewWithTag("quickfill");
            else if (KEYS[i].startsWith("x_")) v = bar.findViewWithTag(KEYS[i]);
            else {
                int id = res(c, "smartbar_bt_" + KEYS[i], "id");
                v = id == 0 ? null : bar.findViewById(id);
            }
            if (!(v instanceof ImageView)) continue;
            Drawable d = icon(c, pack, KEYS[i], fg, i);
            if (d == null) continue;
            ImageView iv = (ImageView) v;
            iv.clearColorFilter();
            iv.setImageDrawable(d);
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        applySize(c, bar);
    }

    /** Icon size on the smart bar, in dp of the drawn icon (button is 40dp). */
    public static final String SIZE = "km_bar_icon_size";
    public static final int SIZE_MIN = 16, SIZE_MAX = 30, SIZE_DEF = 22;

    public static int size(Context c) {
        int s = android.preference.PreferenceManager.getDefaultSharedPreferences(c).getInt(SIZE, SIZE_DEF);
        return Math.max(SIZE_MIN, Math.min(SIZE_MAX, s));
    }

    static void applySize(Context c, View bar) {
        float d = c.getResources().getDisplayMetrics().density;
        int pad = Math.max(0, Math.round((40 - size(c)) / 2f * d));
        for (int i = 0; i < KEYS.length; i++) {
            View v;
            if ("quick".equals(KEYS[i])) v = bar.findViewWithTag("quickfill");
            else if (KEYS[i].startsWith("x_")) v = bar.findViewWithTag(KEYS[i]);
            else {
                int id = res(c, "smartbar_bt_" + KEYS[i], "id");
                v = id == 0 ? null : bar.findViewById(id);
            }
            if (!(v instanceof ImageView)) continue;
            ((ImageView) v).setScaleType(ImageView.ScaleType.FIT_CENTER);
            // narrow cells (many buttons on the bar): keep the icon close to the chosen size
            int hp = pad;
            ViewGroup.LayoutParams lp = v.getLayoutParams();
            if (lp != null && lp.width > 0) hp = Math.max(Math.round(2 * d), Math.min(pad, (lp.width - Math.round(size(c) * d)) / 2));
            v.setPadding(hp, pad, hp, pad);
        }
    }
}
