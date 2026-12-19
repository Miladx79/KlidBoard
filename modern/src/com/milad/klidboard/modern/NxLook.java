package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.preference.PreferenceManager;

/**
 * 3.20 – Klid Board's own keyboard («کلیدبورد نو»): everything about how it looks. A look is a colour theme
 * (what colour the keyboard, keys, labels and the action key are) plus a key style (the shape of a key and how
 * it is drawn) plus a handful of sizes the user can move with sliders. All of it lives in prefs "nx_*".
 */
public final class NxLook {
    // ------------------------------------------------------------------ themes

    public static final class Theme {
        public final String id, fa, en;
        /** bg2 != 0: the keyboard background is a vertical gradient bg → bg2. */
        public final int bg, bg2, key, keyDown, func, funcDown, text, funcText, hint, accent, accentText, stroke, bar, barIcon;
        public final boolean dark;
        public boolean photo;

        Theme(String id, String fa, String en, int bg, int bg2, int key, int func, int text, int funcText, int accent, int accentText, int stroke) {
            this.id = id;
            this.fa = fa;
            this.en = en;
            this.bg = bg;
            this.bg2 = bg2;
            this.key = key;
            this.func = func;
            this.text = text;
            this.funcText = funcText;
            this.accent = accent;
            this.accentText = accentText;
            this.stroke = stroke;
            this.dark = Contrast.isDark(bg | 0xFF000000);
            this.keyDown = press(key, dark);
            this.funcDown = press(func, dark);
            this.hint = Contrast.alpha(text, 0x8C);
            this.bar = bg;
            this.barIcon = Contrast.alpha(text, 0xD8);
        }

        public String title() {
            return Lang.en() ? en : fa;
        }

        static int press(int c, boolean dark) {
            int a = c >>> 24;
            if (a < 0x30) return dark ? 0x40FFFFFF : 0x30000000;
            return Contrast.mix(c | 0xFF000000, dark ? 0xFFFFFFFF : 0xFF000000, dark ? 0.16f : 0.10f) & 0x00FFFFFF | (Math.max(a, 0xC0) << 24);
        }
    }

    public static final Theme[] THEMES;

    static {
        THEMES = new Theme[]{
                // id, fa, en, bg, bg2, key, func, text, funcText, accent, accentText, stroke
                new Theme("midnight", "نیمه‌شب", "Midnight", 0xFF101012, 0, 0xFF2C2C30, 0xFF222225, 0xFFF5F5F7, 0xFFF5F5F7, 0xFF2EA043, 0xFFFFFFFF, 0),
                new Theme("daylight", "روز", "Daylight", 0xFFE4E7EC, 0, 0xFFFFFFFF, 0xFFC9CED6, 0xFF1C1D21, 0xFF1C1D21, 0xFF2E4AA8, 0xFFFFFFFF, 0),
                new Theme("amoled", "مشکی مطلق", "AMOLED", 0xFF000000, 0, 0xFF1A1A1C, 0xFF111113, 0xFFFFFFFF, 0xFFE6E6E6, 0xFFFFFFFF, 0xFF000000, 0),
                new Theme("lapis", "لاجوردی", "Lapis", 0xFF0E1630, 0xFF17244A, 0xFF22325F, 0xFF1A274D, 0xFFEFF3FF, 0xFFDCE3FF, 0xFFF0A43A, 0xFF1A1200, 0),
                new Theme("firouzeh", "فیروزه", "Turquoise", 0xFF06211F, 0xFF0B3330, 0xFF124541, 0xFF0D3835, 0xFFE8FFFC, 0xFFCFF5F0, 0xFF14A39A, 0xFFFFFFFF, 0),
                new Theme("saffron", "زعفرانی", "Saffron", 0xFFFFF4E2, 0xFFFFE8C2, 0xFFFFFFFF, 0xFFFAD9A6, 0xFF3A2400, 0xFF3A2400, 0xFFE07B00, 0xFFFFFFFF, 0),
                new Theme("graphite", "گرافیت", "Graphite", 0xFF2A2D33, 0, 0xFF3D4149, 0xFF33363D, 0xFFF1F2F5, 0xFFD8DBE1, 0xFF8AB4F8, 0xFF0B1A33, 0),
                new Theme("rose", "رز", "Rose", 0xFFFCE8EE, 0xFFF8D3DF, 0xFFFFFFFF, 0xFFF3C2D1, 0xFF3D1020, 0xFF3D1020, 0xFFD6336C, 0xFFFFFFFF, 0),
                new Theme("mint", "نعنا", "Mint", 0xFFE6F5EC, 0, 0xFFFFFFFF, 0xFFC6E6D3, 0xFF0F2E1C, 0xFF0F2E1C, 0xFF1E8E57, 0xFFFFFFFF, 0),
                new Theme("ocean", "اقیانوس", "Ocean", 0xFF0B2545, 0xFF13315C, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFFE3ECFF, 0xFF4CC9F0, 0xFF02202E, 0x33FFFFFF),
                new Theme("sunset", "غروب", "Sunset", 0xFF3A1C71, 0xFFD76D77, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFFFFF, 0xFFFFF1F3, 0xFFFFAF7B, 0xFF3A1200, 0x40FFFFFF),
                new Theme("aurora", "شفق", "Aurora", 0xFF0F2027, 0xFF2C5364, 0x2EFFFFFF, 0x1FFFFFFF, 0xFFFFFFFF, 0xFFE6FBFF, 0xFF6EE7B7, 0xFF00261A, 0x38FFFFFF),
                new Theme("neon", "نئون", "Neon", 0xFF07070C, 0, 0x00000000, 0x00000000, 0xFFE8F7FF, 0xFF7DF9FF, 0xFFFF2E97, 0xFFFFFFFF, 0xFF7DF9FF),
                new Theme("paper", "کاغذی", "Paper", 0xFFF4EFE6, 0, 0xFFFFFCF5, 0xFFE6DCCB, 0xFF2B2418, 0xFF2B2418, 0xFF7A5C2E, 0xFFFFFFFF, 0x1F2B2418),
                new Theme("you", "رنگ گوشی (Material You)", "Material You", 0, 0, 0, 0, 0, 0, 0, 0, 0),
        };
    }

    /** Material You: built from the phone's wallpaper colours (Android 12+), else lapis. */
    static Theme you(Context c) {
        boolean night = (c.getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        if (Build.VERSION.SDK_INT >= 31) {
            try {
                int n1 = sys(c, night ? "system_neutral1_900" : "system_neutral1_50");
                int n2key = sys(c, night ? "system_neutral2_700" : "system_neutral1_10");
                int func = sys(c, night ? "system_accent2_800" : "system_accent2_100");
                int acc = sys(c, night ? "system_accent1_200" : "system_accent1_600");
                int accT = sys(c, night ? "system_accent1_800" : "system_accent1_0");
                int txt = sys(c, night ? "system_neutral1_50" : "system_neutral1_900");
                int ftxt = sys(c, night ? "system_accent2_100" : "system_accent2_800");
                return new Theme("you", "رنگ گوشی (Material You)", "Material You", n1, 0, n2key, func, txt, ftxt, acc, accT, 0);
            } catch (Throwable ignored) {
            }
        }
        return night ? THEMES[3] : new Theme("you", "رنگ گوشی (Material You)", "Material You", 0xFFE8ECF8, 0, 0xFFFFFFFF, 0xFFCFD8F2, 0xFF141B33, 0xFF141B33, 0xFF2E4AA8, 0xFFFFFFFF, 0);
    }

    /** «دلخواه»: the user's own colours, optionally over a photo (files/nx_bg.jpg). */
    static Theme custom(Context c) {
        SharedPreferences p = sp(c);
        int bg = p.getInt("nx_c_bg", 0xFF1E2230), key = p.getInt("nx_c_key", 0xFF343A4F), txt = p.getInt("nx_c_text", 0xFFFFFFFF),
                acc = p.getInt("nx_c_accent", 0xFF14A39A);
        boolean photo = p.getBoolean("nx_c_photo", false) && photoFile(c).exists();
        int alpha = Math.round(255 * p.getInt("nx_c_keyalpha", photo ? 45 : 100) / 100f);
        int keyA = (alpha << 24) | (key & 0xFFFFFF);
        int func = Contrast.mix(key | 0xFF000000, bg | 0xFF000000, 0.35f);
        int funcA = (Math.max(0, alpha - 25) << 24) | (func & 0xFFFFFF);
        Theme t = new Theme("custom", "دلخواه", "Custom", bg, 0, keyA, funcA, txt, txt, acc, Contrast.best(acc | 0xFF000000), 0);
        t.photo = photo;
        return t;
    }

    public static java.io.File photoFile(Context c) {
        return new java.io.File(c.getFilesDir(), "nx_bg.jpg");
    }

    /** The photo background, centre-cropped, with the dimming the user picked. */
    public static android.graphics.drawable.Drawable photo(Context c) {
        try {
            final android.graphics.Bitmap b = android.graphics.BitmapFactory.decodeFile(photoFile(c).getPath());
            if (b == null) return null;
            final int dim = Math.round(255 * sp(c).getInt("nx_c_dim", 25) / 100f);
            return new android.graphics.drawable.Drawable() {
                final android.graphics.Paint pt = new android.graphics.Paint(android.graphics.Paint.FILTER_BITMAP_FLAG);
                final android.graphics.Matrix m = new android.graphics.Matrix();

                @Override public void draw(android.graphics.Canvas cv) {
                    android.graphics.Rect r = getBounds();
                    if (r.width() <= 0 || r.height() <= 0) return;
                    float s = Math.max(r.width() / (float) b.getWidth(), r.height() / (float) b.getHeight());
                    m.reset();
                    m.setScale(s, s);
                    m.postTranslate(r.left + (r.width() - b.getWidth() * s) / 2f, r.top + (r.height() - b.getHeight() * s) / 2f);
                    cv.save();
                    cv.clipRect(r);
                    cv.drawBitmap(b, m, pt);
                    cv.drawColor(dim << 24);
                    cv.restore();
                }

                @Override public void setAlpha(int a) {}

                @Override public void setColorFilter(android.graphics.ColorFilter f) {}

                @Override public int getOpacity() {
                    return android.graphics.PixelFormat.OPAQUE;
                }
            };
        } catch (Throwable t) {
            return null;
        }
    }

    private static int sys(Context c, String name) {
        int id = c.getResources().getIdentifier(name, "color", "android");
        if (id == 0) throw new IllegalStateException(name);
        return c.getResources().getColor(id, null);
    }

    public static Theme theme(Context c) {
        return theme(c, sp(c).getString("nx_theme", "midnight"));
    }

    public static Theme theme(Context c, String id) {
        if ("you".equals(id)) return you(c);
        if ("custom".equals(id)) return custom(c);
        if ("auto".equals(id)) {
            boolean night = (c.getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                    == android.content.res.Configuration.UI_MODE_NIGHT_YES;
            return night ? THEMES[0] : THEMES[1];
        }
        for (Theme t : THEMES) if (t.id.equals(id)) return t;
        return THEMES[0];
    }

    // ------------------------------------------------------------------ key styles

    public static final class Style {
        public final String id, fa, en;
        /** corner radius as a fraction of the key's shorter side (0.5 = pill / circle). */
        public final float round;
        /** 0 fill, 1 outline, 2 no key background (labels only), 3 soft shadow (floating), 4 neumorphic, 5 3D bottom edge, 6 underline. */
        public final int kind;
        /** gap between keys in dp. */
        public final float gap;

        Style(String id, String fa, String en, float round, int kind, float gap) {
            this.id = id;
            this.fa = fa;
            this.en = en;
            this.round = round;
            this.kind = kind;
            this.gap = gap;
        }

        public String title() {
            return Lang.en() ? en : fa;
        }
    }

    public static final Style[] STYLES = {
            new Style("soft", "گرد نرم", "Soft rounded", 0.18f, 0, 3.2f),
            new Style("pill", "قرصی", "Pill", 0.5f, 0, 3.6f),
            new Style("bubble", "حبابی", "Bubble", 0.32f, 3, 4.2f),
            new Style("crisp", "مربعی تیز", "Crisp", 0.07f, 0, 2.4f),
            new Style("island", "جزیره‌ای (سه‌بعدی)", "Island 3D", 0.16f, 5, 3.4f),
            new Style("outline", "خطی", "Outline", 0.2f, 1, 3.4f),
            new Style("neumorph", "نئومورفیک", "Neumorphic", 0.24f, 4, 5f),
            new Style("borderless", "بی‌قاب", "Borderless", 0.2f, 2, 2f),
            new Style("underline", "زیرخط", "Underline", 0f, 6, 3f),
            new Style("glass", "شیشه‌ای", "Glass", 0.22f, 7, 3.6f),
    };

    public static Style style(Context c) {
        return style(sp(c).getString("nx_style", "soft"));
    }

    public static Style style(String id) {
        for (Style s : STYLES) if (s.id.equals(id)) return s;
        return STYLES[0];
    }

    // ------------------------------------------------------------------ sizes & switches

    static SharedPreferences sp(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c);
    }

    /** Key row height in dp (slider 40–64). */
    public static int rowDp(Context c) {
        return sp(c).getInt("nx_row", 52);
    }

    /** Label size factor in percent (80–130). */
    public static int labelPct(Context c) {
        return sp(c).getInt("nx_label", 100);
    }

    /** Corner radius override in percent of the style's own (0–200, 100 = the style's). */
    public static int roundPct(Context c) {
        return sp(c).getInt("nx_round", 100);
    }

    /** Gap override in percent of the style's own (40–200). */
    public static int gapPct(Context c) {
        return sp(c).getInt("nx_gap", 100);
    }

    public static boolean numberRow(Context c) {
        return sp(c).getBoolean("nx_numrow", true);
    }

    public static boolean hints(Context c) {
        return sp(c).getBoolean("nx_hints", true);
    }

    public static boolean preview(Context c) {
        return sp(c).getBoolean("nx_preview", true);
    }

    public static boolean persianDigits(Context c) {
        return sp(c).getBoolean("nx_fadigits", true);
    }

    public static boolean boldLabels(Context c) {
        return sp(c).getBoolean("nx_bold", true);
    }

    public static int longPressMs(Context c) {
        return sp(c).getInt("nx_long", 320);
    }

    public static int bottomPadDp(Context c) {
        return sp(c).getInt("nx_bottom", 6);
    }

    private static Typeface sFont;

    /** Vazirmatn for labels (Persian and Latin both look right in it). */
    public static Typeface font(Context c) {
        if (sFont == null) {
            try {
                sFont = Typeface.createFromAsset(c.getAssets(), "fonts/vazirmatn.ttf");
            } catch (Throwable t) {
                sFont = Typeface.DEFAULT;
            }
        }
        return sFont;
    }

    static int argb(int a, int c) {
        return (a << 24) | (c & 0xFFFFFF);
    }

    static int lighten(int c, float f) {
        return Contrast.mix(c | 0xFF000000, 0xFFFFFFFF, f) & 0xFFFFFF | (c & 0xFF000000);
    }

    static int darken(int c, float f) {
        return Contrast.mix(c | 0xFF000000, 0xFF000000, f) & 0xFFFFFF | (c & 0xFF000000);
    }

    static int opaque(int c, int bg) {
        int a = c >>> 24;
        if (a == 0xFF) return c;
        return Contrast.mix(bg | 0xFF000000, c | 0xFF000000, a / 255f);
    }

    static int gray(int c) {
        int v = (Color.red(c) * 30 + Color.green(c) * 59 + Color.blue(c) * 11) / 100;
        return Color.rgb(v, v, v);
    }
}
