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
        /** bg2 != 0: the keyboard background is a gradient bg → bg2. */
        public final int bg, bg2, key, keyDown, func, funcDown, text, funcText, hint, accent, accentText, stroke, bar, barIcon;
        public final boolean dark;
        public boolean photo, gradH, rainbow;
        /** 3.21: category, background pattern (see NxBack), label font (assets/fonts/<font>.ttf) and the key style it looks best with. */
        public String cat = "", pattern = "", font = "", style = "";
        /** 3.23: a theme of the old keyboard (its value 1..70): keys and background are its own drawables. */
        public int oldNo;
        public Object oldKey, oldFunc, oldEnter, oldSpace; // Integer drawable id or Skins.K
        public int oldBgRes; // drawable id of a picture background (0: plain bg colour)

        Theme(String id, String fa, String en, int bg, int bg2, int key, int func, int text, int funcText, int accent, int accentText, int stroke) {
            this.id = id;
            this.fa = fa;
            this.en = en;
            this.bg = bg;
            this.bg2 = bg2;
            this.key = key;
            this.func = func;
            // 3.22.1: a label must stay readable on its key wherever the key sits on a gradient (white labels on
            // see-through keys over a bright gradient were unreadable) → pick a deep shade of the theme instead
            this.text = readable(text, key, bg, bg2);
            this.funcText = readable(funcText, func, bg, bg2);
            this.accent = accent;
            this.accentText = accentText;
            this.rainbow = stroke == 1;
            this.stroke = stroke == 1 ? 0 : stroke;
            this.dark = Contrast.isDark(bg2 != 0 ? Contrast.mix(bg | 0xFF000000, bg2 | 0xFF000000, 0.5f) : bg | 0xFF000000);
            this.keyDown = press(key, dark);
            this.funcDown = press(func, dark);
            this.hint = Contrast.alpha(text, 0x8C);
            this.bar = bg;
            int barBase = bg2 != 0 ? Contrast.mix(bg | 0xFF000000, bg2 | 0xFF000000, 0.3f) : bg | 0xFF000000;
            this.barIcon = Contrast.alpha(Contrast.ratio(text | 0xFF000000, barBase) < 3.0 ? Contrast.best(barBase) : text, 0xD8);
        }

        /** {@code fg} if it reads (≥ 3:1) on key-over-bg at both ends of the gradient, else a deep/bright tone that does. */
        static int readable(int fg, int key, int bg, int bg2) {
            fg |= 0xFF000000;
            int k1 = Contrast.over(key, bg | 0xFF000000);
            int k2 = bg2 != 0 ? Contrast.over(key, bg2 | 0xFF000000) : k1;
            if (Math.min(Contrast.ratio(fg, k1), Contrast.ratio(fg, k2)) >= 3.0) return fg;
            boolean light = Contrast.lum(k1) + Contrast.lum(k2) > 0.6; // keys read light on average
            int c;
            if (light) {
                int deep = Contrast.lum(bg | 0xFF000000) < Contrast.lum((bg2 != 0 ? bg2 : bg) | 0xFF000000) ? bg : bg2 != 0 ? bg2 : bg;
                c = Contrast.mix(deep | 0xFF000000, 0xFF000000, 0.62f);
            } else {
                c = 0xFFFFFFFF;
            }
            int lighter = Contrast.lum(k1) > Contrast.lum(k2) ? k1 : k2, darker = lighter == k1 ? k2 : k1;
            c = Contrast.ensure(c, light ? lighter : darker, 4.5);
            if (Math.min(Contrast.ratio(c, k1), Contrast.ratio(c, k2)) < 3.0) c = Contrast.best(Contrast.mix(k1, k2, 0.5f));
            return c;
        }

        public String title() {
            if (oldNo != 0 && Lang.en()) return Lang.t(fa);
            return Lang.en() ? en : fa;
        }

        /** Colour of the background pattern: the accent, faint. */
        int patternColor() {
            boolean soft = cat.equals("cute") || cat.equals("girly") || cat.equals("season") || cat.equals("pastel");
            int base = soft ? accent : text;
            return ((dark ? (soft ? 0x30 : 0x16) : (soft ? 0x38 : 0x1A)) << 24) | (base & 0xFFFFFF);
        }

        static int press(int c, boolean dark) {
            int a = c >>> 24;
            if (a < 0x30) return dark ? 0x40FFFFFF : 0x30000000;
            return Contrast.mix(c | 0xFF000000, dark ? 0xFFFFFFFF : 0xFF000000, dark ? 0.16f : 0.10f) & 0x00FFFFFF | (Math.max(a, 0xC0) << 24);
        }
    }

    /** 3.21: theme groups, in the order of the tabs. */
    public static final String[][] CATS = {
            {"popular", "محبوب", "Popular"}, {"klid", "تم‌های قدیمی کلید بورد", "Klid Board originals"}, {"modern", "مدرن", "Modern"}, {"classic", "کلاسیک", "Classic"}, {"business", "بیزینس", "Business"},
            {"girly", "دخترونه", "Girly"}, {"cute", "عروسکی", "Cute"}, {"pastel", "پاستلی", "Pastel"}, {"gradient", "گرادیان", "Gradient"},
            {"nature", "طبیعت", "Nature"}, {"season", "فصل‌ها و مناسبت‌ها", "Seasons"}, {"iranian", "ایرانی", "Persian"},
            {"gaming", "گیمینگ و نئون", "Gaming & neon"}, {"dark", "تیره", "Dark"}, {"light", "روشن", "Light"}, {"minimal", "مینیمال", "Minimal"},
            {"mine", "دلخواه من", "My own"}};

    static final String[] POPULAR = {"midnight", "nothing_dark", "liquid_dark", "liquid_light", "tokyo_night", "oneui", "pixel_dark", "lapis", "khatam", "shiraz", "sakura", "unicorn", "galaxy", "navy", "wood",
            "cyberpunk", "aurora", "bear", "rosegold", "kashi", "amoled", "ocean", "lavender", "piano", "winter"};

    public static final java.util.List<Theme> THEMES_L = new java.util.ArrayList<Theme>();
    public static final Theme[] THEMES;

    private static void t(String id, String fa, String en, String cat, int bg, int bg2, int key, int func, int text, int accent, int accentText,
                          int stroke, String pattern, String font, String style) {
        int at = accentText != 0 ? accentText : Contrast.best(accent | 0xFF000000);
        Theme th = new Theme(id, fa, en, bg, bg2, key, func, text, text, accent, at, stroke);
        th.cat = cat;
        th.pattern = pattern;
        th.font = font;
        th.style = style;
        THEMES_L.add(th);
    }

    static {
        t("midnight", "نیمه‌شب", "Midnight", "modern", 0xFF101012, 0x00000000, 0xFF2C2C30, 0xFF222225, 0xFFF5F5F7, 0xFF2EA043, 0, 0x00000000, "", "", "soft");
        t("graphite", "گرافیت", "Graphite", "modern", 0xFF2A2D33, 0x00000000, 0xFF3D4149, 0xFF33363D, 0xFFF1F2F5, 0xFF8AB4F8, 0xFF0B1A33, 0x00000000, "", "", "soft");
        t("slate", "تخته‌سنگ", "Slate", "modern", 0xFF1F2933, 0x00000000, 0xFF323F4B, 0xFF27323D, 0xFFFFFFFF, 0xFF3EBD93, 0, 0x00000000, "", "", "soft");
        t("oneui", "وان‌یو‌آی روشن", "One UI light", "modern", 0xFFF2F2F7, 0x00000000, 0xFFFFFFFF, 0xFFDCDDE3, 0xFF1C1C1E, 0xFF3E7BFA, 0, 0x00000000, "", "", "pill");
        t("oneui_dark", "وان‌یو‌آی تیره", "One UI dark", "modern", 0xFF111114, 0x00000000, 0xFF2A2A2E, 0xFF1F1F23, 0xFFFFFFFF, 0xFF4C8DFF, 0, 0x00000000, "", "", "pill");
        t("pixel", "پیکسل روشن", "Pixel light", "modern", 0xFFE9EEF6, 0x00000000, 0xFFFFFFFF, 0xFFC2D3F0, 0xFF1F1F1F, 0xFF0B57D0, 0, 0x00000000, "", "", "soft");
        t("pixel_dark", "پیکسل تیره", "Pixel dark", "modern", 0xFF1B1C1F, 0x00000000, 0xFF303134, 0xFF3D4451, 0xFFE3E3E3, 0xFFA8C7FA, 0xFF062E6F, 0x00000000, "", "", "soft");
        t("smoke", "شیشه‌ی دودی", "Smoked glass", "modern", 0xFF0F172A, 0xFF1E293B, 0x26FFFFFF, 0x18FFFFFF, 0xFFFFFFFF, 0xFF38BDF8, 0xFF04212F, 0x00000000, "", "", "glass");
        t("carbon", "فیبر کربن", "Carbon fibre", "modern", 0xFF141414, 0x00000000, 0xFF262626, 0xFF1C1C1C, 0xFFEDEDED, 0xFFFF5722, 0, 0x00000000, "carbon", "", "soft");
        t("nordic", "نوردیک", "Nordic", "modern", 0xFF2E3440, 0x00000000, 0xFF3B4252, 0xFF434C5E, 0xFFECEFF4, 0xFF88C0D0, 0xFF2E3440, 0x00000000, "", "", "soft");
        t("daylight", "روز", "Daylight", "light", 0xFFE4E7EC, 0x00000000, 0xFFFFFFFF, 0xFFC9CED6, 0xFF1C1D21, 0xFF2E4AA8, 0, 0x00000000, "", "", "soft");
        t("snow", "سفید برفی", "Snow white", "light", 0xFFF7F9FC, 0x00000000, 0xFFFFFFFF, 0xFFE3E8EF, 0xFF111827, 0xFF111827, 0xFFFFFFFF, 0x00000000, "", "", "crisp");
        t("paper", "کاغذی", "Paper", "light", 0xFFF4EFE6, 0x00000000, 0xFFFFFCF5, 0xFFE6DCCB, 0xFF2B2418, 0xFF7A5C2E, 0, 0x1F2B2418, "", "", "soft");
        t("cream", "کرمی", "Cream", "light", 0xFFF6EFE3, 0x00000000, 0xFFFFFBF4, 0xFFE9DCC6, 0xFF3B2F22, 0xFFB07D48, 0, 0x00000000, "", "", "soft");
        t("sky", "آسمانی", "Sky", "light", 0xFFE3F2FD, 0x00000000, 0xFFFFFFFF, 0xFFBBDEFB, 0xFF0D2B45, 0xFF1E88E5, 0, 0x00000000, "", "", "soft");
        t("fog", "مه صبحگاهی", "Morning fog", "light", 0xFFD9DEE3, 0x00000000, 0xFFEEF1F4, 0xFFC8CFD6, 0xFF2C3540, 0xFF5C6B7A, 0, 0x00000000, "", "", "soft");
        t("amoled", "مشکی مطلق", "AMOLED", "dark", 0xFF000000, 0x00000000, 0xFF1A1A1C, 0xFF111113, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF000000, 0x00000000, "", "", "soft");
        t("obsidian", "ابسیدین", "Obsidian", "dark", 0xFF0B0B0F, 0x00000000, 0xFF16161D, 0xFF101016, 0xFFD7D7E0, 0xFF8B5CF6, 0, 0x00000000, "", "", "soft");
        t("coffee", "قهوه", "Coffee", "dark", 0xFF1E1410, 0x00000000, 0xFF33241C, 0xFF2A1D16, 0xFFF3E6D8, 0xFFC08552, 0, 0x00000000, "", "sahel", "soft");
        t("forest_night", "جنگل در شب", "Forest night", "dark", 0xFF0F1A14, 0x00000000, 0xFF1C2B22, 0xFF16231B, 0xFFE3F1E8, 0xFF4ADE80, 0xFF052E16, 0x00000000, "", "", "soft");
        t("dracula", "دراکولا", "Dracula", "dark", 0xFF282A36, 0x00000000, 0xFF383A4A, 0xFF44475A, 0xFFF8F8F2, 0xFFFF79C6, 0xFF3A0A28, 0x00000000, "", "", "soft");
        t("mono_dark", "تک‌رنگ تیره", "Mono dark", "dark", 0xFF000000, 0x00000000, 0xFF000000, 0xFF000000, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF000000, 0x55FFFFFF, "", "", "outline");
        t("typewriter", "ماشین‌تحریر", "Typewriter", "classic", 0xFF2B2A28, 0x00000000, 0xFFEDE6D6, 0xFFCFC6B4, 0xFF2B2A28, 0xFFA0522D, 0, 0x00000000, "", "nazanin", "island");
        t("wood", "چوب گردو", "Walnut wood", "classic", 0xFF5D4037, 0xFF3E2723, 0xFF8D6E63, 0xFF6D4C41, 0xFFFFF3E0, 0xFFFFB74D, 0xFF3A2200, 0x00000000, "wood", "", "island");
        t("leather", "چرم", "Leather", "classic", 0xFF3B2416, 0xFF2A180E, 0xFF5A3A26, 0xFF4A2F1F, 0xFFF5E6D3, 0xFFD4A373, 0xFF2A1606, 0x00000000, "stitch", "", "soft");
        t("retro", "کامپیوتر قدیمی", "Retro PC", "classic", 0xFFC9C3B6, 0x00000000, 0xFFE8E3D8, 0xFF9E978A, 0xFF2D2A26, 0xFFD9534F, 0, 0x00000000, "", "", "island");
        t("piano", "پیانو", "Piano", "classic", 0xFF111111, 0x00000000, 0xFFFFFFFF, 0xFF222222, 0xFF111111, 0xFFC9A227, 0xFF1A1200, 0x00000000, "", "", "crisp");
        t("ivory", "عاج و طلا", "Ivory & gold", "classic", 0xFFF8F4EA, 0x00000000, 0xFFFFFDF7, 0xFFEDE3CC, 0xFF3A3020, 0xFFB8860B, 0, 0x00000000, "", "nazanin", "soft");
        t("vintage", "وینتیج", "Vintage", "classic", 0xFF4A5D4E, 0x00000000, 0xFFE9E1C8, 0xFFCDBF96, 0xFF3A3326, 0xFF9C4A3C, 0, 0x00000000, "", "", "island");
        t("corporate", "شرکتی", "Corporate", "business", 0xFFEEF1F5, 0x00000000, 0xFFFFFFFF, 0xFFD6DCE4, 0xFF1F2A37, 0xFF1F4E79, 0, 0x00000000, "", "yekan", "crisp");
        t("navy", "سرمه‌ای رسمی", "Formal navy", "business", 0xFF0F1E36, 0x00000000, 0xFF1B2D4F, 0xFF152542, 0xFFE8EEF7, 0xFFC9A44C, 0xFF1A1200, 0x00000000, "", "yekan", "crisp");
        t("executive", "مدیریتی", "Executive", "business", 0xFF1A1A1A, 0x00000000, 0xFF2B2B2B, 0xFF222222, 0xFFE6E6E6, 0xFFB08D57, 0xFF1A1200, 0x00000000, "", "yekan", "crisp");
        t("steel", "فولادی", "Brushed steel", "business", 0xFF5B6770, 0xFF3E4850, 0xFF7A8791, 0xFF65717A, 0xFFFFFFFF, 0xFF1E3A5F, 0, 0x00000000, "brushed", "", "crisp");
        t("office", "آفیس", "Office", "business", 0xFFF3F2F1, 0x00000000, 0xFFFFFFFF, 0xFFE1DFDD, 0xFF201F1E, 0xFF2B579A, 0, 0x00000000, "", "yekan", "crisp");
        t("finance", "مالی", "Finance", "business", 0xFF0E2A24, 0x00000000, 0xFF16392F, 0xFF123229, 0xFFE7F5EF, 0xFF2FB380, 0, 0x00000000, "", "yekan", "crisp");
        t("monochrome", "سیاه و سفید", "Black & white", "business", 0xFFFFFFFF, 0x00000000, 0xFFF2F2F2, 0xFFE0E0E0, 0xFF000000, 0xFF000000, 0xFFFFFFFF, 0x00000000, "", "", "outline");
        t("rose", "رز", "Rose", "girly", 0xFFFCE8EE, 0xFFF8D3DF, 0xFFFFFFFF, 0xFFF3C2D1, 0xFF3D1020, 0xFFD6336C, 0, 0x00000000, "", "shabnam", "soft");
        t("blush", "صورتی هلویی", "Blush", "girly", 0xFFFFE4EC, 0x00000000, 0xFFFFFFFF, 0xFFFFC2D4, 0xFF5A1430, 0xFFFF5C8D, 0, 0x00000000, "hearts", "shabnam", "bubble");
        t("lavender", "اسطوخودوس", "Lavender", "girly", 0xFFEFE7FB, 0x00000000, 0xFFFFFFFF, 0xFFDCCBF7, 0xFF3B2A5C, 0xFF9B6BE8, 0, 0x00000000, "sparkles", "shabnam", "pill");
        t("peach", "هلو", "Peach", "girly", 0xFFFFE9DC, 0x00000000, 0xFFFFF7F2, 0xFFFFD2B8, 0xFF5C2E1A, 0xFFFF8A65, 0, 0x00000000, "dots", "shabnam", "bubble");
        t("princess", "پرنسس", "Princess", "girly", 0xFFFCE4F6, 0xFFE9D5FF, 0xFFFFFFFF, 0xFFF5C6EC, 0xFF6B2160, 0xFFD946EF, 0, 0x00000000, "stars", "shabnam", "pill");
        t("sakura", "شکوفه‌ی گیلاس", "Sakura", "girly", 0xFFFFF0F3, 0x00000000, 0xFFFFFFFF, 0xFFFFD6DF, 0xFF7A2E44, 0xFFE0577A, 0, 0x00000000, "blossoms", "shabnam", "bubble");
        t("barbie", "باربی", "Barbie", "girly", 0xFFFF4FA3, 0xFFFF85C0, 0x40FFFFFF, 0x2AFFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFE11D74, 0x00000000, "hearts", "shabnam", "pill");
        t("rosegold", "رزگلد", "Rose gold", "girly", 0xFFF5DDD6, 0xFFE8BFB2, 0xFFFFF5F2, 0xFFF0CFC4, 0xFF5E3A33, 0xFFB76E79, 0, 0x00000000, "sparkles", "shabnam", "soft");
        t("mauve", "ماو شب", "Night mauve", "girly", 0xFF3A2433, 0x00000000, 0xFF54364A, 0xFF472D3F, 0xFFF7E6F0, 0xFFE48ABF, 0xFF3A0C28, 0x00000000, "", "shabnam", "soft");
        t("bunny", "خرگوشی", "Bunny", "cute", 0xFFFFF3F8, 0x00000000, 0xFFFFFFFF, 0xFFFFDDEB, 0xFF7A4A5E, 0xFFFF9EC4, 0xFF5C1236, 0x00000000, "paws", "koodak", "bubble");
        t("bear", "خرس قهوه‌ای", "Teddy bear", "cute", 0xFFF3E3D3, 0x00000000, 0xFFFFF8F0, 0xFFE6CBAF, 0xFF6B4226, 0xFFB9774A, 0, 0x00000000, "paws", "koodak", "bubble");
        t("candy", "آبنبات", "Candy", "cute", 0xFFFFF0F7, 0xFFE6F7FF, 0xFFFFFFFF, 0xFFFFD1E8, 0xFF5B3A70, 0xFF7CC6FE, 0xFF0B2545, 0x00000000, "confetti", "koodak", "pill");
        t("cloud", "ابرهای پنبه‌ای", "Cotton clouds", "cute", 0xFFDDF0FF, 0x00000000, 0xFFFFFFFF, 0xFFC3E2FB, 0xFF35577A, 0xFF7DB9F0, 0xFF0A2540, 0x00000000, "clouds", "koodak", "bubble");
        t("unicorn", "یونیکورن", "Unicorn", "cute", 0xFFFDE2FF, 0xFFD7F2FF, 0xCCFFFFFF, 0x99FFFFFF, 0xFF6A3E8C, 0xFFFF8FD8, 0xFF4A0E36, 0x00000000, "stars", "koodak", "pill");
        t("bubblegum", "آدامس بادکنکی", "Bubblegum", "cute", 0xFFFFC6E3, 0x00000000, 0xFFFFE6F3, 0xFFFF9ECF, 0xFF7A1450, 0xFF8E44AD, 0, 0x00000000, "bubbles", "koodak", "bubble");
        t("mintcandy", "نعنایی شیرین", "Mint candy", "cute", 0xFFD9F7EC, 0x00000000, 0xFFFFFFFF, 0xFFB4EDD8, 0xFF1F5C46, 0xFFFF8FAB, 0xFF5C0F24, 0x00000000, "dots", "koodak", "bubble");
        t("kitty", "گربه‌ی ملوس", "Kitty", "cute", 0xFFFFF6E0, 0x00000000, 0xFFFFFFFF, 0xFFFFE3A3, 0xFF5C4400, 0xFFFF6F91, 0, 0x00000000, "paws", "koodak", "bubble");
        t("honey", "عسل", "Honey", "cute", 0xFFFFE8A3, 0x00000000, 0xFFFFF6D6, 0xFFFFD45C, 0xFF5C3D00, 0xFFF59E0B, 0xFF3A2400, 0x00000000, "honeycomb", "koodak", "bubble");
        t("pastel_blue", "پاستلی آبی", "Pastel blue", "pastel", 0xFFE6EEFF, 0x00000000, 0xFFFFFFFF, 0xFFCCDAFF, 0xFF2A3B66, 0xFF8FA8FF, 0xFF14204A, 0x00000000, "", "", "pill");
        t("pastel_green", "پاستلی سبز", "Pastel green", "pastel", 0xFFE8F7E9, 0x00000000, 0xFFFFFFFF, 0xFFCDEED0, 0xFF234D2A, 0xFF79C98A, 0xFF0F3317, 0x00000000, "", "", "pill");
        t("pastel_yellow", "پاستلی لیمویی", "Pastel lemon", "pastel", 0xFFFFF9DB, 0x00000000, 0xFFFFFFFF, 0xFFFFEFA8, 0xFF5C5000, 0xFFFFC94D, 0xFF3D2E00, 0x00000000, "", "", "pill");
        t("pastel_lilac", "پاستلی یاسی", "Pastel lilac", "pastel", 0xFFF3E8FF, 0x00000000, 0xFFFFFFFF, 0xFFE4CCFF, 0xFF46256B, 0xFFB98AF0, 0xFF2A0E4A, 0x00000000, "", "", "pill");
        t("macaron", "ماکارون", "Macaron", "pastel", 0xFFFFF1E6, 0xFFE6F0FF, 0xFFFFFFFF, 0xFFFFDCC6, 0xFF4A3A55, 0xFFF4A6C9, 0xFF4A1230, 0x00000000, "dots", "", "pill");
        t("mint", "نعنا", "Mint", "pastel", 0xFFE6F5EC, 0x00000000, 0xFFFFFFFF, 0xFFC6E6D3, 0xFF0F2E1C, 0xFF1E8E57, 0, 0x00000000, "", "", "soft");
        t("saffron", "زعفرانی", "Saffron", "pastel", 0xFFFFF4E2, 0xFFFFE8C2, 0xFFFFFFFF, 0xFFFAD9A6, 0xFF3A2400, 0xFFE07B00, 0, 0x00000000, "", "", "soft");
        t("ocean", "اقیانوس", "Ocean", "gradient", 0xFF0B2545, 0xFF13315C, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFF4CC9F0, 0xFF02202E, 0x33FFFFFF, "", "", "glass");
        t("sunset", "غروب", "Sunset", "gradient", 0xFF3A1C71, 0xFFD76D77, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFFFFF, 0xFFFFAF7B, 0xFF3A1200, 0x40FFFFFF, "", "", "glass");
        t("aurora", "شفق", "Aurora", "gradient", 0xFF0F2027, 0xFF2C5364, 0x2EFFFFFF, 0x1FFFFFFF, 0xFFFFFFFF, 0xFF6EE7B7, 0xFF00261A, 0x38FFFFFF, "", "", "glass");
        t("galaxy", "کهکشان", "Galaxy", "gradient", 0xFF0B0F2B, 0xFF3B1E6E, 0x22FFFFFF, 0x16FFFFFF, 0xFFFFFFFF, 0xFFB388FF, 0xFF1E0A40, 0x30FFFFFF, "stars", "", "glass");
        t("peachy", "غروب هلویی", "Peach sunset", "gradient", 0xFFFF9A8B, 0xFFFF6A88, 0x38FFFFFF, 0x26FFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFE0435F, 0x00000000, "", "", "glass");
        t("lagoon", "تالاب", "Lagoon", "gradient", 0xFF00B4DB, 0xFF0083B0, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF006C93, 0x00000000, "", "", "glass");
        t("berry", "توت وحشی", "Wild berry", "gradient", 0xFF8E2DE2, 0xFF4A00E0, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFFFFF, 0xFFFFD166, 0xFF3A2500, 0x00000000, "", "", "glass");
        t("citrus", "مرکبات", "Citrus", "gradient", 0xFFF7971E, 0xFFFFD200, 0x40FFFFFF, 0x2CFFFFFF, 0xFF3A2000, 0xFF3A2000, 0xFFFFD200, 0x00000000, "", "", "glass");
        t("emerald", "زمرد", "Emerald", "gradient", 0xFF11998E, 0xFF38EF7D, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF0B7A5E, 0x00000000, "", "", "glass");
        t("firouzeh", "فیروزه", "Turquoise", "nature", 0xFF06211F, 0xFF0B3330, 0xFF124541, 0xFF0D3835, 0xFFE8FFFC, 0xFF14A39A, 0, 0x00000000, "", "", "soft");
        t("forest", "جنگل", "Forest", "nature", 0xFF1B4332, 0xFF2D6A4F, 0xFF40916C, 0xFF2D6A4F, 0xFFFFFFFF, 0xFFB7E4C7, 0xFF081C15, 0x00000000, "leaves", "", "soft");
        t("desert", "کویر", "Desert", "nature", 0xFFE9C79B, 0xFFD9A46B, 0xFFFFF1DD, 0xFFE8C08E, 0xFF5A3410, 0xFFB5651D, 0, 0x00000000, "waves", "", "soft");
        t("sea", "دریا", "Sea", "nature", 0xFF0077B6, 0xFF023E8A, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFFFFF, 0xFF90E0EF, 0xFF03045E, 0x00000000, "waves", "", "glass");
        t("night_sky", "آسمان شب", "Night sky", "nature", 0xFF0B1026, 0xFF1B2450, 0x24FFFFFF, 0x18FFFFFF, 0xFFFFFFFF, 0xFFFFD166, 0xFF2A1E00, 0x00000000, "stars", "", "glass");
        t("moss", "خزه", "Moss", "nature", 0xFF3A4A2B, 0x00000000, 0xFF55663F, 0xFF465634, 0xFFF1F6E6, 0xFFC5D86D, 0xFF283000, 0x00000000, "", "", "soft");
        t("spring", "بهار", "Spring", "season", 0xFFE8F8E0, 0x00000000, 0xFFFFFFFF, 0xFFCDEBBE, 0xFF2E5021, 0xFF6BBF59, 0, 0x00000000, "blossoms", "", "soft");
        t("summer", "تابستان", "Summer", "season", 0xFFFFF3C4, 0xFFFFD6A5, 0xFFFFFFFF, 0xFFFFE08A, 0xFF5A3A00, 0xFFFF7B00, 0, 0x00000000, "dots", "", "pill");
        t("autumn", "پاییز", "Autumn", "season", 0xFF7F2704, 0xFFB2470E, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFF3E0, 0xFFFFB347, 0xFF4A1A00, 0x00000000, "leaves", "", "glass");
        t("winter", "زمستان", "Winter", "season", 0xFFDDEBF7, 0xFFF5FAFF, 0xFFFFFFFF, 0xFFC9DDF0, 0xFF1C3A57, 0xFF4A90D9, 0, 0x00000000, "snow", "", "soft");
        t("yalda", "شب یلدا", "Yalda night", "season", 0xFF5C0A1A, 0xFF8E1330, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFE8EC, 0xFFFF4D6D, 0xFF3A0010, 0x00000000, "dots", "nazanin", "soft");
        t("nowruz", "نوروز", "Nowruz", "season", 0xFFE8F6E0, 0x00000000, 0xFFFFFFFF, 0xFFCDEBC0, 0xFF22401A, 0xFFE63946, 0, 0x00000000, "blossoms", "nazanin", "soft");
        t("valentine", "ولنتاین", "Valentine", "season", 0xFFB3123F, 0xFFE0315F, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFFFFFFFF, 0xFFB3123F, 0x00000000, "hearts", "shabnam", "pill");
        t("lapis", "لاجوردی", "Lapis", "iranian", 0xFF0E1630, 0xFF17244A, 0xFF22325F, 0xFF1A274D, 0xFFEFF3FF, 0xFFF0A43A, 0xFF1A1200, 0x00000000, "girih", "", "soft");
        t("khatam", "خاتم", "Khatam", "iranian", 0xFF3B2A1A, 0x00000000, 0xFF5C4128, 0xFF4A341F, 0xFFF7E7C6, 0xFFC9A227, 0xFF2A1E00, 0x00000000, "girih", "nazanin", "soft");
        t("rug", "فرش ایرانی", "Persian rug", "iranian", 0xFF7A1F2B, 0xFF5A121D, 0xFF9C3442, 0xFF842A37, 0xFFFFF1D6, 0xFF1F3A68, 0xFFFFFFFF, 0x00000000, "girih", "nazanin", "soft");
        t("kashi", "کاشی اصفهان", "Isfahan tiles", "iranian", 0xFF0F5E7A, 0xFF0A4A61, 0xFF1C7FA3, 0xFF166F8F, 0xFFFFFFFF, 0xFFF2C14E, 0xFF3A2600, 0x00000000, "girih", "nazanin", "soft");
        t("dome", "گنبد فیروزه‌ای", "Turquoise dome", "iranian", 0xFF14A39A, 0xFF0D7A73, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFF0E2A4A, 0xFFFFFFFF, 0x00000000, "girih", "", "glass");
        t("tehran", "شب تهران", "Tehran night", "iranian", 0xFF101828, 0xFF2A1B3D, 0xFF22304A, 0xFF1B2740, 0xFFF0F4FF, 0xFFFF8C42, 0xFF3A1600, 0x00000000, "dots", "", "soft");
        t("anar", "انار", "Pomegranate", "iranian", 0xFF4A0A14, 0x00000000, 0xFF6E1222, 0xFF5C0E1C, 0xFFFFE3E8, 0xFFE8364F, 0, 0x00000000, "", "nazanin", "bubble");
        t("neon", "نئون", "Neon", "gaming", 0xFF07070C, 0x00000000, 0x00000000, 0x00000000, 0xFFE8F7FF, 0xFFFF2E97, 0xFFFFFFFF, 0xFF7DF9FF, "", "", "soft");
        t("cyberpunk", "سایبرپانک", "Cyberpunk", "gaming", 0xFF0D0221, 0x00000000, 0xFF1A0B3A, 0xFF140830, 0xFFFCEE0A, 0xFFFF2A6D, 0xFFFFFFFF, 0xFF05D9E8, "grid", "", "crisp");
        t("matrix", "ماتریکس", "Matrix", "gaming", 0xFF000000, 0x00000000, 0xFF001A00, 0xFF001100, 0xFF00FF41, 0xFF00FF41, 0xFF000000, 0x6600FF41, "", "", "crisp");
        t("rgb", "گیمینگ RGB", "RGB gaming", "gaming", 0xFF0A0A0A, 0x00000000, 0xFF161616, 0xFF111111, 0xFFFFFFFF, 0xFFFF0055, 0xFFFFFFFF, 0x00000001, "", "", "soft");
        t("synthwave", "سینث‌ویو", "Synthwave", "gaming", 0xFF241734, 0xFF2E2157, 0x22FF6AD5, 0x18FF6AD5, 0xFFFFE3F8, 0xFFFF6AD5, 0xFF2A0020, 0x88FF6AD5, "grid", "", "soft");
        t("lava", "گدازه", "Lava", "gaming", 0xFF1A0500, 0xFF4A0E00, 0xFF2A0A02, 0xFF220801, 0xFFFFD2B3, 0xFFFF4500, 0xFFFFFFFF, 0x66FF4500, "", "", "soft");
        t("toxic", "سمی", "Toxic", "gaming", 0xFF0B0F0A, 0x00000000, 0xFF141C12, 0xFF10170E, 0xFFD4FF3B, 0xFFB6FF00, 0xFF142000, 0x55B6FF00, "stripes", "", "crisp");
        t("ink", "جوهر", "Ink", "minimal", 0xFFF5F5F0, 0x00000000, 0x00000000, 0x00000000, 0xFF111111, 0xFF111111, 0xFFFFFFFF, 0x00000000, "", "", "borderless");
        t("sand", "شنی", "Sand", "minimal", 0xFFEDE6DB, 0x00000000, 0xFFF7F2EA, 0xFFE0D6C6, 0xFF4A4036, 0xFF8A7A66, 0, 0x00000000, "", "", "soft");
        t("stone", "سنگ", "Stone", "minimal", 0xFF3C3C3C, 0x00000000, 0xFF4A4A4A, 0xFF424242, 0xFFF0F0F0, 0xFFBDBDBD, 0xFF1A1A1A, 0x00000000, "", "", "crisp");
        t("air", "هوا", "Air", "minimal", 0xFFFFFFFF, 0x00000000, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF222222, 0xFF222222, 0xFFFFFFFF, 0x1F000000, "", "", "outline");
        t("midnight_line", "خط شب", "Night line", "minimal", 0xFF121212, 0x00000000, 0x00000000, 0x00000000, 0xFFE0E0E0, 0xFF2EA043, 0, 0x00000000, "", "", "underline");
        // ---- 3.24: high contrast and more
        t("hc_dark", "کنتراست بالا (تیره)", "High contrast dark", "dark", 0xFF000000, 0x00000000, 0xFF000000, 0xFF000000, 0xFFFFEB3B, 0xFFFFEB3B, 0xFF000000, 0xFFFFEB3B, "", "", "outline");
        t("hc_light", "کنتراست بالا (روشن)", "High contrast light", "light", 0xFFFFFFFF, 0x00000000, 0xFFFFFFFF, 0xFFFFFFFF, 0xFF000000, 0xFF000000, 0xFFFFFFFF, 0xFF000000, "", "", "outline");
        t("pomegranate", "انار شب", "Pomegranate night", "iranian", 0xFF5E0B1A, 0xFF8E1630, 0xFF7A1428, 0xFF651023, 0xFFFFE3E8, 0xFFFF4D6D, 0xFFFFFFFF, 0x00000000, "dots", "nazanin", "bubble");
        t("saffron_girih", "زعفران خاتم", "Saffron girih", "iranian", 0xFFFFF4DC, 0x00000000, 0xFFFFFFFF, 0xFFFFE2A8, 0xFF5A3A00, 0xFFE08A00, 0xFFFFFFFF, 0x00000000, "girih", "nazanin", "soft");
        t("pistachio", "پسته‌ای", "Pistachio", "pastel", 0xFFE6F2D8, 0x00000000, 0xFFF7FBF1, 0xFFD3E8BC, 0xFF2F4A1C, 0xFF7CB342, 0xFFFFFFFF, 0x00000000, "", "", "bubble");
        t("lavender_field", "مزرعه‌ی اسطوخودوس", "Lavender field", "nature", 0xFF6F5BA7, 0xFFB7A6E0, 0x33FFFFFF, 0x22FFFFFF, 0xFFFFFFFF, 0xFFFFD166, 0xFF3A2A00, 0x00000000, "flowers", "", "glass");
        t("cherry", "گیلاس", "Cherry", "girly", 0xFFFFF0F3, 0x00000000, 0xFFFFFFFF, 0xFFFFD0DA, 0xFF7A0F2A, 0xFFD7263D, 0xFFFFFFFF, 0x00000000, "polka", "shabnam", "pill");
        t("night_forest", "جنگل شب", "Night forest", "nature", 0xFF0B1F17, 0xFF143528, 0xFF1C3A2D, 0xFF153024, 0xFFDDF5E6, 0xFF7EE2A8, 0xFF00301A, 0x00000000, "leaves", "", "soft");
        t("ice", "یخی", "Ice", "season", 0xFFE3F4FF, 0xFFC7E6FF, 0x88FFFFFF, 0x66FFFFFF, 0xFF0F3A5C, 0xFF3BA3FF, 0xFFFFFFFF, 0x00000000, "snowflakes", "", "glass");
        t("lava_neon", "گدازه‌ی نئونی", "Lava neon", "gaming", 0xFF1A0500, 0xFF4A0E00, 0xFF2A0B05, 0xFF220803, 0xFFFFE2CC, 0xFFFF5A1F, 0xFFFFFFFF, 0x00000000, "", "", "neon");
        t("ink_paper", "جوهر و کاغذ", "Ink & paper", "minimal", 0xFFF4EFE6, 0x00000000, 0xFFFBF8F2, 0xFFE8E0D2, 0xFF1C1A17, 0xFF1C1A17, 0xFFFBF8F2, 0x00000000, "letters", "nazanin", "underline");
        t("bubblegum_pop", "آدامس گرد", "Bubblegum pop", "cute", 0xFFFFD6EC, 0xFFD6E4FF, 0xFFFFFFFF, 0xFFFFE9F5, 0xFF6A1B4D, 0xFFFF5CAD, 0xFFFFFFFF, 0x00000000, "bubbles", "koodak", "circle");
        t("carbon_red", "کربن قرمز", "Carbon red", "gaming", 0xFF141414, 0x00000000, 0xFF242424, 0xFF1B1B1B, 0xFFF2F2F2, 0xFFE53935, 0xFFFFFFFF, 0x00000000, "carbon", "", "keycap");
        t("sea_glass", "شیشه‌ی دریا", "Sea glass", "modern", 0xFF0E4D5C, 0xFF1F8A8A, 0x30FFFFFF, 0x20FFFFFF, 0xFFFFFFFF, 0xFF9BF6E5, 0xFF00332B, 0x00000000, "waves", "", "gloss");
        // ---- 3.23: more themes
        t("mech_retro", "کیبورد مکانیکی", "Mechanical retro", "classic", 0xFF2F3437, 0x00000000, 0xFFE8E4DA, 0xFFB9B2A3, 0xFF2B2B2B, 0xFFE8743B, 0, 0x00000000, "", "", "keycap");
        t("mech_dark", "مکانیکی تیره", "Mechanical dark", "gaming", 0xFF121417, 0x00000000, 0xFF2A2E35, 0xFF20242A, 0xFFE6E9EF, 0xFF7C5CFF, 0, 0x00000000, "", "", "keycap");
        t("gameboy", "گیم‌بوی", "Game Boy", "gaming", 0xFF8B956D, 0x00000000, 0xFFC4CFA1, 0xFF6B7353, 0xFF1F2B12, 0xFF9C2A4B, 0xFFFFFFFF, 0x00000000, "", "", "keycap");
        t("arcade", "آرکید", "Arcade", "gaming", 0xFF120B2E, 0xFF2A0F4F, 0xFF221447, 0xFF1A0F3A, 0xFFFFFFFF, 0xFF00E5FF, 0xFF001A20, 0x00000000, "grid", "", "neon");
        t("neon_pink", "نئون صورتی", "Neon pink", "gaming", 0xFF0A0610, 0x00000000, 0xFF140C1E, 0xFF100A18, 0xFFFFE6F6, 0xFFFF3EA5, 0xFFFFFFFF, 0x00000000, "", "", "neon");
        t("neon_green", "نئون سبز", "Neon green", "gaming", 0xFF050A07, 0x00000000, 0xFF0C1610, 0xFF09110C, 0xFFE6FFEE, 0xFF39FF88, 0xFF00250F, 0x00000000, "binary", "", "neon");
        t("glossy_black", "مشکی براق", "Glossy black", "modern", 0xFF0B0B0D, 0x00000000, 0xFF2B2D33, 0xFF1F2025, 0xFFFFFFFF, 0xFF4C8DFF, 0, 0x00000000, "", "", "gloss");
        t("glossy_white", "سفید براق", "Glossy white", "light", 0xFFE9ECF1, 0x00000000, 0xFFFFFFFF, 0xFFD5DAE2, 0xFF1A1D23, 0xFF2E4AA8, 0, 0x00000000, "", "", "gloss");
        t("candy_gloss", "آبنباتی براق", "Candy gloss", "cute", 0xFFFFE3EF, 0x00000000, 0xFFFFC2DB, 0xFFD9C8FF, 0xFF5A1036, 0xFFFF5C9A, 0xFFFFFFFF, 0x00000000, "hearts", "koodak", "gloss");
        t("denim", "جین", "Denim", "classic", 0xFF2E3B55, 0xFF24304A, 0xFF4A5A7C, 0xFF3C4A68, 0xFFF1E7D6, 0xFFD7A15A, 0xFF2A1600, 0x00000000, "", "", "stitch");
        t("saddle", "چرم زین", "Saddle leather", "classic", 0xFF4A2C1A, 0xFF3A2213, 0xFFB8834F, 0xFF9C6C3E, 0xFFFFF4E4, 0xFF6B3E1E, 0xFFFFFFFF, 0x00000000, "stitch", "", "stitch");
        t("klid_dark", "کلید بورد مشکی", "Klid Board black", "classic", 0xFF1B1B1D, 0x00000000, 0xFF3A3B40, 0xFF2C2D31, 0xFFFFFFFF, 0xFF3D8BFF, 0, 0x00000000, "", "", "klid");
        t("klid_light", "کلید بورد سفید", "Klid Board white", "classic", 0xFFD7DBE1, 0x00000000, 0xFFFFFFFF, 0xFFBFC5CE, 0xFF15171A, 0xFF3D8BFF, 0, 0x00000000, "", "", "klid");
        t("klid_gray", "کلید بورد خاکستری", "Klid Board gray", "classic", 0xFF5B6068, 0x00000000, 0xFF878D96, 0xFF6E747C, 0xFFFFFFFF, 0xFFFFC14D, 0xFF2A1A00, 0x00000000, "", "", "klid");
        t("bubble_pop", "حباب‌های رنگی", "Bubble pop", "cute", 0xFFE8F4FF, 0x00000000, 0xFFFFFFFF, 0xFFC9E3FF, 0xFF20456E, 0xFFFF7EB6, 0xFF4A0E2A, 0x00000000, "bubbles", "koodak", "circle");
        t("pebbles", "سنگ‌ریزه", "Pebbles", "minimal", 0xFFE7E2DA, 0x00000000, 0xFFF7F4EF, 0xFFD9D2C6, 0xFF3D3830, 0xFF7D6B55, 0, 0x00000000, "terrazzo", "", "circle");
        t("mosaic", "موزاییک", "Mosaic", "iranian", 0xFF1D3557, 0xFF14243D, 0xFF2A4A75, 0xFF223D62, 0xFFF1FAEE, 0xFFE63946, 0, 0x00000000, "hexagons", "nazanin", "tiles");
        t("termeh", "ترمه", "Termeh", "iranian", 0xFF5B0E1E, 0xFF3D0914, 0xFF7E1A2E, 0xFF6A1426, 0xFFFFE8C2, 0xFFD4A63A, 0xFF2A1A00, 0x00000000, "argyle", "nazanin", "stitch");
        t("persepolis", "تخت جمشید", "Persepolis", "iranian", 0xFFD8C3A0, 0xFFC4A97C, 0xFFF1E4CC, 0xFFD9C29B, 0xFF4A3520, 0xFF8C5A2B, 0, 0x00000000, "diamonds", "nazanin", "klid");
        t("music", "موسیقی", "Music", "modern", 0xFF15121F, 0xFF261C3B, 0xFF2A2340, 0xFF211B34, 0xFFF3EEFF, 0xFFB388FF, 0xFF1E0A40, 0x00000000, "music", "", "soft");
        t("chess", "شطرنج", "Chess", "business", 0xFF1E1E1E, 0x00000000, 0xFFEDEDED, 0xFF3A3A3A, 0xFF111111, 0xFFC9A227, 0xFF1A1200, 0x00000000, "checker", "", "crisp");
        t("coffee_shop", "کافه", "Coffee shop", "nature", 0xFF3B2A20, 0xFF2A1D16, 0xFF5A4334, 0xFF4A372B, 0xFFF7EADB, 0xFFD9A066, 0xFF2A1606, 0x00000000, "coffee", "sahel", "soft");
        t("rainy", "روز بارونی", "Rainy day", "season", 0xFF37474F, 0xFF263238, 0xFF4E6570, 0xFF42565F, 0xFFECEFF1, 0xFF80D8FF, 0xFF00303F, 0x00000000, "rain", "", "glass");
        t("moonlight", "مهتاب", "Moonlight", "nature", 0xFF0E1330, 0xFF1C2554, 0x22FFFFFF, 0x16FFFFFF, 0xFFFFFFFF, 0xFFFFE08A, 0xFF2A2000, 0x00000000, "moons", "", "glass");
        t("sunflower", "آفتابگردون", "Sunflower", "season", 0xFFFFF3C2, 0x00000000, 0xFFFFFFFF, 0xFFFFE28A, 0xFF4A3600, 0xFF6B8E23, 0xFFFFFFFF, 0x00000000, "suns", "", "bubble");
        t("royal", "سلطنتی", "Royal", "business", 0xFF1A1033, 0xFF2B1A52, 0xFF2E2050, 0xFF261A44, 0xFFF7E9C6, 0xFFD4AF37, 0xFF2A1E00, 0x00000000, "crowns", "nazanin", "soft");
        t("love_letter", "نامه‌ی عاشقانه", "Love letter", "girly", 0xFFFFF0F2, 0x00000000, 0xFFFFFFFF, 0xFFFFD5DC, 0xFF6B1E2E, 0xFFE0405F, 0, 0x00000000, "kisses", "shabnam", "bubble");
        t("ocean_gradient", "آبی گرادیانی", "Blue gradient", "gradient", 0xFF0F2C5A, 0xFF1B5FA8, 0xFF2A5E9E, 0xFF214E86, 0xFFFFFFFF, 0xFF7FD1FF, 0xFF002338, 0x00000000, "", "", "gradient");
        t("sunset_gradient", "غروب گرادیانی", "Sunset gradient", "gradient", 0xFF3A1C71, 0xFFFFAF7B, 0xFF7A3E86, 0xFF5E2F72, 0xFFFFFFFF, 0xFFFFC38A, 0xFF3A1600, 0x00000000, "", "", "gradient");
        t("mint_gradient", "نعنایی گرادیانی", "Mint gradient", "gradient", 0xFFD6F5EA, 0xFFB4EBDB, 0xFFFFFFFF, 0xFFC4EEE0, 0xFF0F3D2E, 0xFF1EA97C, 0, 0x00000000, "", "", "gradient");
        t("hacker", "هکری", "Hacker", "gaming", 0xFF000000, 0x00000000, 0xFF001200, 0xFF000C00, 0xFF33FF66, 0xFF33FF66, 0xFF000000, 0x00000000, "binary", "", "outline");
        t("tictac", "دوز", "Tic-tac-toe", "cute", 0xFFFFF8E7, 0x00000000, 0xFFFFFFFF, 0xFFFFE7B0, 0xFF4A3A20, 0xFFFF6B6B, 0, 0x00000000, "xo", "koodak", "bubble");
        // ---- 3.25: 2026 curated themes (Liquid Glass, dev classics, Persian heritage, luxury)
        t("liquid_dark", "شیشه مایع تیره", "Liquid Glass dark", "modern", 0xFF0A0F1E, 0xFF1A2540, 0x2EFFFFFF, 0x1AFFFFFF, 0xFFF4F8FF, 0xFF60A5FA, 0xFF08142B, 0x44BAE6FD, "", "", "glass");
        t("liquid_light", "شیشه مایع روشن", "Liquid Glass light", "modern", 0xFFDCE8F8, 0xFFF2F6FC, 0xB8FFFFFF, 0x85FFFFFF, 0xFF132238, 0xFF2563EB, 0xFFFFFFFF, 0x88FFFFFF, "", "", "glass");
        t("tokyo_night", "توکیو نایت", "Tokyo Night", "gaming", 0xFF1A1B26, 0xFF16161E, 0xFF24283B, 0xFF1F2335, 0xFFC0CAF5, 0xFF7AA2F7, 0xFF15161E, 0x00000000, "", "", "soft");
        t("catppuccin", "کاتپوچین موکا", "Catppuccin Mocha", "dark", 0xFF1E1E2E, 0x00000000, 0xFF313244, 0xFF262738, 0xFFCDD6F4, 0xFFCBA6F7, 0xFF11111B, 0x00000000, "", "", "soft");
        t("nord_light", "نورد روشن", "Nord Light", "light", 0xFFECEFF4, 0x00000000, 0xFFFFFFFF, 0xFFD8DEE9, 0xFF2E3440, 0xFF5E81AC, 0xFFFFFFFF, 0x00000000, "", "", "soft");
        t("gruvbox", "گروباکس", "Gruvbox", "classic", 0xFF282828, 0x00000000, 0xFF3C3836, 0xFF32302F, 0xFFEBDBB2, 0xFFD79921, 0xFF1D2021, 0x00000000, "", "", "keycap");
        t("shiraz", "شیراز و بهارنارنج", "Shiraz Blossom", "iranian", 0xFFFFF5EB, 0xFFFDE4D0, 0xFFFFFFFF, 0xFFF9D8BE, 0xFF4A2511, 0xFFC85A32, 0xFFFFFFFF, 0x00000000, "blossoms", "nazanin", "bubble");
        t("chabahar", "ساحل چابهار", "Chabahar Coast", "iranian", 0xFF0B3C49, 0xFF1B6B7A, 0x2BFFFFFF, 0x1DFFFFFF, 0xFFFFFFFF, 0xFFFF8C69, 0xFF2A1008, 0x00000000, "waves", "", "glass");
        t("espresso_gold", "اسپرسو و طلا", "Espresso Gold", "business", 0xFF1B1410, 0x00000000, 0xFF2D221B, 0xFF241B15, 0xFFF5EAD8, 0xFFD4AF37, 0xFF1B1410, 0x00000000, "", "yekan", "island");
        t("aurora_pink", "شفق صورتی", "Aurora Rose", "gradient", 0xFF2B1055, 0xFFD14578, 0x2EFFFFFF, 0x1EFFFFFF, 0xFFFFE0EC, 0xFFFF7EB6, 0xFF2B0A20, 0x33FFFFFF, "sparkles", "", "glass");
        t("jade_oled", "یشم AMOLED", "Jade OLED", "dark", 0xFF000000, 0x00000000, 0xFF061510, 0xFF030D0A, 0xFFD1FAE5, 0xFF10B981, 0xFF001C12, 0x8810B981, "", "", "outline");
        t("cotton_matcha", "ماچا و شیر", "Matcha Latte", "pastel", 0xFFEFF6EE, 0x00000000, 0xFFFFFFFF, 0xFFD9E7D7, 0xFF28362B, 0xFF6B9080, 0xFFFFFFFF, 0x00000000, "", "", "pill");
        // 3.26: Nothing OS inspired dot-matrix minimalist themes (inspired by nth-kbd)
        t("nothing_dark", "ناتینگ تیره (Dot-Matrix)", "Nothing Dark", "modern", 0xFF000000, 0x00000000, 0xFF141414, 0xFF1F1F1F, 0xFFF5F5F5, 0xFFD71921, 0xFFFFFFFF, 0x33FFFFFF, "dotmatrix", "", "flat");
        t("nothing_light", "ناتینگ روشن (Dot-Matrix)", "Nothing Light", "modern", 0xFFF2F2F2, 0x00000000, 0xFFFFFFFF, 0xFFE2E2E2, 0xFF111111, 0xFFD71921, 0xFFFFFFFF, 0x22000000, "dotmatrix", "", "flat");
        Theme you = new Theme("you", "رنگ گوشی (Material You)", "Material You", 0, 0, 0, 0, 0, 0, 0, 0, 0);
        you.cat = "modern";
        THEMES_L.add(10, you);
        THEMES = THEMES_L.toArray(new Theme[0]);
    }

    /** Themes of one tab ("popular": the hand-picked list; "mine": custom). */
    public static java.util.List<Theme> inCat(Context c, String cat) {
        java.util.List<Theme> out = new java.util.ArrayList<Theme>();
        if (cat.equals("popular")) {
            for (String id : POPULAR) out.add(theme(c, id));
            return out;
        }
        if (cat.equals("mine")) {
            out.add(custom(c));
            return out;
        }
        if (cat.equals("klid")) return oldThemes(c);
        for (Theme t : THEMES) if (t.cat.equals(cat)) out.add(t.id.equals("you") ? you(c) : t);
        return out;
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
                Theme y = new Theme("you", "رنگ گوشی (Material You)", "Material You", n1, 0, n2key, func, txt, ftxt, acc, accT, 0);
                y.cat = "modern";
                return y;
            } catch (Throwable ignored) {
            }
        }
        return night ? theme(c, "lapis") : new Theme("you", "رنگ گوشی (Material You)", "Material You", 0xFFE8ECF8, 0, 0xFFFFFFFF, 0xFFCFD8F2, 0xFF141B33, 0xFF141B33, 0xFF2E4AA8, 0xFFFFFFFF, 0);
    }

    // ------------------------------------------------------------------ 3.23: the old keyboard's themes

    /** Themes 1..14 of the original keyboard: number, background (color:/drawable:), key, side key (or null), text colour. */
    static final String[][] ORIGINAL = {
            {"1", "color:keybackios", "btn_key_ios", null, "black"}, {"2", "drawable:bg_galaxy", "btn_key_galaxy", "btn_key_galaxy_dark", "white"},
            {"3", "color:black", "btn_key_default", null, "white"}, {"4", "color:black", "btn_key_flat", null, "white"},
            {"5", "color:white", "btn_key_flat_dark", null, "black"}, {"6", "color:black", "btn_key_kk", null, "white"},
            {"7", "color:white", "btn_key_kk", null, "black"}, {"8", "color:tgray", "btn_key_gray", "btn_key_gray_2", "white"},
            {"9", "color:twhite", "btn_key_white", "btn_key_white_2", "black"}, {"10", "color:keybackios7", "btn_key_ios7", "btn_key_ios7_2", "black"},
            {"11", "color:keybackngalaxy", "btn_key_ngalaxy", "btn_key_ngalaxy_2", "galaxyw_text_color"},
            {"12", "drawable:bg_4galaxy", "btn_key_4galaxy", "btn_key_4galaxy_2", "white"},
            {"13", "color:black", "btn_key_glow", null, "white"}, {"14", "color:white", "btn_key_glow_light", null, "black"}};

    private static final java.util.HashMap<Integer, Theme> OLD_CACHE = new java.util.HashMap<Integer, Theme>();

    /** Every old theme the app still carries, in the order of the old theme page. */
    static java.util.List<Theme> oldThemes(Context c) {
        java.util.List<Theme> out = new java.util.ArrayList<Theme>();
        int[] order = new int[70];
        int n = 0;
        for (int v = 59; v <= 70; v++) order[n++] = v;
        for (int v = 41; v <= 58; v++) order[n++] = v;
        for (int v = 15; v <= 40; v++) order[n++] = v;
        for (int v = 1; v <= 14; v++) order[n++] = v;
        for (int i = 0; i < n; i++) {
            Theme t = old(c, order[i]);
            if (t != null) out.add(t);
        }
        return out;
    }

    static Theme old(Context c, int no) {
        Theme cached = OLD_CACHE.get(no);
        if (cached != null) return cached;
        try {
            android.content.res.Resources r = c.getResources();
            String pkg = c.getPackageName();
            int bg, text, bgRes = 0;
            Object key, func, enter, space;
            if (Skins.isSkin(no)) {
                Skins.S s = Skins.get(no);
                bgRes = r.getIdentifier("km_sk_" + s.id + "_bg", "drawable", pkg);
                text = r.getColor(r.getIdentifier("km_sk_" + s.id + "_text", "color", pkg));
                key = s.key;
                func = s.func;
                enter = s.enter;
                space = s.space;
                bg = bgRes != 0 ? average(r.getDrawable(bgRes)) : 0xFF202020;
            } else if (no >= 15) {
                String n = ModernThemes.stem(no);
                if (n == null) return null;
                int bgc = r.getIdentifier("km_" + n + "_bg", "color", pkg), tx = r.getIdentifier("km_" + n + "_text", "color", pkg);
                int k = r.getIdentifier("km_" + n + "_key", "drawable", pkg), f = r.getIdentifier("km_" + n + "_func", "drawable", pkg);
                if (bgc == 0 || k == 0) return null;
                bg = r.getColor(bgc);
                text = tx == 0 ? Contrast.best(bg) : r.getColor(tx);
                key = k;
                func = f != 0 ? f : k;
                enter = func;
                space = key;
            } else {
                String[] o = null;
                for (String[] e : ORIGINAL) if (Integer.parseInt(e[0]) == no) o = e;
                if (o == null) return null;
                String[] b = o[1].split(":");
                int k = r.getIdentifier(o[2], "drawable", pkg);
                if (k == 0) return null;
                int f = o[3] == null ? 0 : r.getIdentifier(o[3], "drawable", pkg);
                if (b[0].equals("drawable")) {
                    bgRes = r.getIdentifier(b[1], "drawable", pkg);
                    bg = bgRes != 0 ? average(r.getDrawable(bgRes)) : 0xFF000000;
                } else {
                    int id = r.getIdentifier(b[1], "color", pkg);
                    bg = id != 0 ? r.getColor(id) : ("white".equals(b[1]) ? 0xFFFFFFFF : 0xFF000000);
                }
                int tid = r.getIdentifier(o[4], "color", pkg);
                text = tid != 0 ? r.getColor(tid) : ("black".equals(o[4]) ? 0xFF000000 : 0xFFFFFFFF);
                key = k;
                func = f != 0 ? f : k;
                enter = func;
                space = key;
            }
            int keyC = face(c, key, bg), funcC = face(c, func, bg), enterC = face(c, enter, bg);
            int acc = Contrast.ratio(enterC | 0xFF000000, keyC | 0xFF000000) > 1.3 ? enterC : Contrast.ratio(text | 0xFF000000, bg | 0xFF000000) > 3 ? text : Contrast.best(bg | 0xFF000000);
            Theme t = new Theme("old" + no, oldName(c, no), oldName(c, no), bg | 0xFF000000, 0, keyC | 0xFF000000, funcC | 0xFF000000, text, text,
                    acc | 0xFF000000, Contrast.best(enterC | 0xFF000000), 0);
            t.cat = "klid";
            t.oldNo = no;
            t.oldKey = key;
            t.oldFunc = func;
            t.oldEnter = enter;
            t.oldSpace = space;
            t.oldBgRes = bgRes;
            OLD_CACHE.put(no, t);
            return t;
        } catch (Throwable e) {
            return null;
        }
    }

    static String oldName(Context c, int no) {
        try {
            String[] names = c.getResources().getStringArray(Ui.res(c, "theme", "array"));
            String[] vals = c.getResources().getStringArray(Ui.res(c, "themeval", "array"));
            for (int i = 0; i < vals.length && i < names.length; i++)
                if (vals[i].equals(String.valueOf(no))) return names[i].replace("✨ ", "").replace("🎨 ", "").replace(" (جدید)", "").trim();
        } catch (Throwable ignored) {
        }
        return "Klid " + no;
    }

    /** A key drawable of an old theme, as a fresh Drawable. */
    static android.graphics.drawable.Drawable oldDrawable(Context c, Object spec) {
        if (spec instanceof Skins.K) return Skins.drawable(c, (Skins.K) spec);
        if (spec instanceof Integer) return c.getResources().getDrawable((Integer) spec);
        return null;
    }

    /** The colour a key face shows (its centre, over the background). */
    private static int face(Context c, Object spec, int bg) {
        if (spec instanceof Skins.K) {
            Skins.K k = (Skins.K) spec;
            int m = Contrast.mix(k.top | 0xFF000000, k.bottom | 0xFF000000, 0.5f);
            int a = Math.max(k.top >>> 24, k.bottom >>> 24);
            return a < 0x40 && !k.outlineOnly ? Contrast.over((a << 24) | (m & 0xFFFFFF), bg | 0xFF000000) : k.outlineOnly ? bg : m;
        }
        try {
            android.graphics.drawable.Drawable d = oldDrawable(c, spec);
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(64, 48, android.graphics.Bitmap.Config.ARGB_8888);
            android.graphics.Canvas cv = new android.graphics.Canvas(bm);
            cv.drawColor(bg | 0xFF000000);
            d.setBounds(0, 0, 64, 48);
            d.draw(cv);
            int px = bm.getPixel(32, 24);
            bm.recycle();
            return px;
        } catch (Throwable t) {
            return bg;
        }
    }

    private static int average(android.graphics.drawable.Drawable d) {
        try {
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(8, 8, android.graphics.Bitmap.Config.ARGB_8888);
            d.setBounds(0, 0, 8, 8);
            d.draw(new android.graphics.Canvas(bm));
            long r = 0, g = 0, b = 0;
            for (int y = 0; y < 8; y++)
                for (int x = 0; x < 8; x++) {
                    int p = bm.getPixel(x, y);
                    r += (p >> 16) & 0xFF;
                    g += (p >> 8) & 0xFF;
                    b += p & 0xFF;
                }
            bm.recycle();
            return 0xFF000000 | ((int) (r / 64) << 16) | ((int) (g / 64) << 8) | (int) (b / 64);
        } catch (Throwable t) {
            return 0xFF202020;
        }
    }

    /** «دلخواه»: the user's own colours, optionally over a photo (files/nx_bg.jpg). */
    static Theme custom(Context c) {
        SharedPreferences p = sp(c);
        int bg = p.getInt("nx_c_bg", 0xFF1E2230), key = p.getInt("nx_c_key", 0xFF343A4F), txt = p.getInt("nx_c_text", 0xFFFFFFFF),
                acc = p.getInt("nx_c_accent", 0xFF14A39A);
        boolean photo = p.getBoolean("nx_c_photo", false) && photoFile(c).exists();
        int alpha = Math.round(255 * p.getInt("nx_c_keyalpha", photo ? 45 : 100) / 100f);
        int keyA = (alpha << 24) | (key & 0xFFFFFF);
        int func = p.contains("nx_c_func") ? p.getInt("nx_c_func", 0) : Contrast.mix(key | 0xFF000000, bg | 0xFF000000, 0.35f);
        int funcA = (Math.max(0, alpha - 25) << 24) | (func & 0xFFFFFF);
        int bg2 = p.getInt("nx_c_bg2", 0);
        Theme t = new Theme("custom", "دلخواه", "Custom", bg, bg2, keyA, funcA, txt, p.getInt("nx_c_ftext", txt), acc, Contrast.best(acc | 0xFF000000), 0);
        t.photo = photo;
        t.cat = "mine";
        t.pattern = p.getString("nx_c_pattern", "");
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
        if (id != null && id.startsWith("old")) {
            try {
                Theme o = old(c, Integer.parseInt(id.substring(3)));
                if (o != null) return o;
            } catch (Throwable ignored) {
            }
        }
        if ("custom".equals(id)) return custom(c);
        if ("auto".equals(id)) {
            boolean night = (c.getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                    == android.content.res.Configuration.UI_MODE_NIGHT_YES;
            return night ? theme(c, "midnight") : theme(c, "daylight");
        }
        for (Theme t : THEMES) if (t.id.equals(id)) return t;
        return THEMES_L.get(0);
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

        /** {@code fg} if it reads (≥ 3:1) on key-over-bg at both ends of the gradient, else a deep/bright tone that does. */
        static int readable(int fg, int key, int bg, int bg2) {
            fg |= 0xFF000000;
            int k1 = Contrast.over(key, bg | 0xFF000000);
            int k2 = bg2 != 0 ? Contrast.over(key, bg2 | 0xFF000000) : k1;
            if (Math.min(Contrast.ratio(fg, k1), Contrast.ratio(fg, k2)) >= 3.0) return fg;
            boolean light = Contrast.lum(k1) + Contrast.lum(k2) > 0.6; // keys read light on average
            int c;
            if (light) {
                int deep = Contrast.lum(bg | 0xFF000000) < Contrast.lum((bg2 != 0 ? bg2 : bg) | 0xFF000000) ? bg : bg2 != 0 ? bg2 : bg;
                c = Contrast.mix(deep | 0xFF000000, 0xFF000000, 0.62f);
            } else {
                c = 0xFFFFFFFF;
            }
            int lighter = Contrast.lum(k1) > Contrast.lum(k2) ? k1 : k2, darker = lighter == k1 ? k2 : k1;
            c = Contrast.ensure(c, light ? lighter : darker, 4.5);
            if (Math.min(Contrast.ratio(c, k1), Contrast.ratio(c, k2)) < 3.0) c = Contrast.best(Contrast.mix(k1, k2, 0.5f));
            return c;
        }

        public String title() {
            return Lang.en() ? en : fa;
        }
    }

    public static final Style[] STYLES = {
            new Style("soft", "گرد نرم", "Soft rounded", 0.18f, 0, 4.6f),
            new Style("pill", "قرصی", "Pill", 0.5f, 0, 4.8f),
            new Style("bubble", "حبابی", "Bubble", 0.32f, 3, 5.2f),
            new Style("crisp", "مربعی تیز", "Crisp", 0.07f, 0, 3.8f),
            new Style("island", "جزیره‌ای (سه‌بعدی)", "Island 3D", 0.16f, 5, 4.6f),
            new Style("outline", "خطی", "Outline", 0.2f, 1, 4.6f),
            new Style("neumorph", "نئومورفیک", "Neumorphic", 0.24f, 4, 5.6f),
            new Style("borderless", "بی‌قاب", "Borderless", 0.2f, 2, 3.0f),
            new Style("underline", "زیرخط", "Underline", 0f, 6, 4.0f),
            new Style("glass", "شیشه‌ای", "Glass", 0.22f, 7, 4.8f),
            // 3.23: more shapes, among them the old Klid Board key look
            new Style("klid", "کلاسیک کلید بورد", "Klid Board classic", 0.12f, 10, 4.6f),
            new Style("circle", "دایره‌ای", "Round", 0.5f, 8, 4.4f),
            new Style("square", "مربعی", "Square", 0f, 0, 3.8f),
            new Style("tiles", "کاشی چسبیده", "Joined tiles", 0f, 0, 0.8f),
            new Style("keycap", "کیکپ مکانیکی", "Mechanical keycap", 0.16f, 13, 4.4f),
            new Style("gloss", "براق", "Glossy", 0.22f, 14, 4.6f),
            new Style("gradient", "گرادیانی", "Gradient", 0.24f, 11, 4.6f),
            new Style("neon", "نئونی", "Neon glow", 0.24f, 12, 4.8f),
            new Style("stitch", "دوخت‌دار", "Stitched", 0.22f, 15, 4.6f),
            new Style("capsule", "کپسولی بزرگ", "Big capsule", 0.5f, 3, 4.0f),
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
        // 3.23: landscape has its own height («ارتفاع در حالت افقی»), like the old size page
        if (c.getResources().getConfiguration().orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE)
            return sp(c).getInt("nx_row_land", 40);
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

    private static final java.util.Map<String, Typeface> FONTS = new java.util.HashMap<String, Typeface>();

    /** The fonts a user can pick for the keys (assets/fonts). */
    public static final String[][] FONT_LIST = {{"theme", "فونت خود تم", "Theme's font"}, {"vazirmatn", "وزیرمتن", "Vazirmatn"},
            {"estedad", "استعداد", "Estedad"}, {"sahel", "ساحل", "Sahel"}, {"shabnam", "شبنم", "Shabnam"}, {"samim", "صمیم", "Samim"},
            {"yekan", "یکان", "Yekan"}, {"nazanin", "نازنین", "Nazanin"}, {"mitra", "میترا", "Mitra"}, {"koodak", "کودک", "Koodak"},
            {"roya", "رویا", "Roya"}, {"titr", "تیتر", "Titr"}, {"mehr", "مهر", "Mehr"}, {"naskh", "نسخ", "Naskh"}, {"tabssom", "تبسم", "Tabassom"}};

    /** Vazirmatn for labels (Persian and Latin both look right in it). */
    public static Typeface font(Context c) {
        return font(c, "vazirmatn");
    }

    public static Typeface font(Context c, String name) {
        if (name == null || name.isEmpty()) name = "vazirmatn";
        Typeface f = FONTS.get(name);
        if (f == null) {
            try {
                f = Typeface.createFromAsset(c.getAssets(), "fonts/" + name + ".ttf");
            } catch (Throwable t) {
                f = name.equals("vazirmatn") ? Typeface.DEFAULT : font(c, "vazirmatn");
            }
            FONTS.put(name, f);
        }
        return f;
    }

    /** Some fonts draw Persian much smaller than Vazirmatn; this brings them to the same visual size. */
    public static float fontScale(String name) {
        if (name == null) return 1f;
        switch (name) {
            case "koodak": case "roya": case "mehr": return 1.16f;
            case "yekan": return 1.13f;
            case "titr": return 1.1f;
            case "naskh": return 1.06f;
            case "nazanin": return 1.33f;
            case "mitra": return 1.36f;
            case "tabssom": return 1.4f;
            default: return 1f;
        }
    }

    /** Thin fonts get a stroke so they stay readable on coloured keys. */
    public static boolean fontThin(String name) {
        return "nazanin".equals(name) || "mitra".equals(name) || "roya".equals(name) || "tabssom".equals(name);
    }

    public static String keyFontName(Context c, Theme t) {
        String pick = sp(c).getString("nx_font", "theme");
        String n = pick.equals("theme") ? (t == null ? "" : t.font) : pick;
        return n == null || n.isEmpty() ? "vazirmatn" : n;
    }

    /** The font the keys use: the user's choice, else the theme's own. */
    public static Typeface keyFont(Context c, Theme t) {
        String pick = sp(c).getString("nx_font", "theme");
        return font(c, pick.equals("theme") ? (t == null ? "" : t.font) : pick);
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
