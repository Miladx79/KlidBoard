package com.milad.klidboard.modern;

import android.content.Context;
import android.content.res.Resources;

import java.util.HashMap;

/**
 * New themes (values 15..20 of the "theme" preference). Returns null for the original themes so the
 * original ThemeConfig code keeps handling them.
 */
public final class ModernThemes {
    private ModernThemes() {}

    private static final String[] NAMES = {"m3light", "m3dark", "amoled", "ios17", "navy", "rose", "youdark", "youlight", "gbl", "gbd", "firouzeh", "saffron", "lapis", "violet", "mint", "coral", "graphite", "paper", "persian", "lavender", "cutepink", "peach", "candy", "strawberry", "babyblue", "nightpink"};
    private static final boolean[] DARK = {false, true, true, false, true, false, true, false, false, true, true, false, true, true, false, false, true, false, true, false, false, false, false, false, false, true};

    /** Resource stem (km_<stem>_bg …) for a modern theme value, or null. */
    public static String stem(int theme) {
        int idx = theme - 15;
        return idx >= 0 && idx < NAMES.length ? NAMES[idx] : null;
    }

    public static HashMap map(Context ctx, int theme) {
        if (Skins.isSkin(theme)) return Skins.map(ctx, theme);
        int idx = theme - 15;
        if (ctx == null || idx < 0 || idx >= NAMES.length) return null;
        Resources r = ctx.getResources();
        String pkg = ctx.getPackageName();
        String n = NAMES[idx];
        int bg = r.getIdentifier("km_" + n + "_bg", "color", pkg);
        int text = r.getIdentifier("km_" + n + "_text", "color", pkg);
        int key = r.getIdentifier("km_" + n + "_key", "drawable", pkg);
        int func = r.getIdentifier("km_" + n + "_func", "drawable", pkg);
        int preview = r.getIdentifier(DARK[idx] ? "key_pr_dark" : "key_pr_light", "layout", pkg);
        if (bg == 0 || text == 0 || key == 0 || func == 0) return null;
        HashMap<com.milad.klidboard.b.c, Integer> m = new HashMap<com.milad.klidboard.b.c, Integer>();
        m.put(com.milad.klidboard.b.c.b, bg);
        m.put(com.milad.klidboard.b.c.c, key);
        m.put(com.milad.klidboard.b.c.d, func);
        m.put(com.milad.klidboard.b.c.e, preview);
        m.put(com.milad.klidboard.b.c.f, text);
        m.put(com.milad.klidboard.b.c.a, DARK[idx] ? 1 : 0);
        return m;
    }
}
