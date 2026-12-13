package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.graphics.drawable.GradientDrawable;
import android.preference.PreferenceManager;

/**
 * 3.11 «Glass» look for the app pages: deep indigo night (or a soft lilac day), gradient icon tiles, glassy cards.
 * Only Activities use it; the keyboard keeps its own theme colours.
 */
public final class Glass {
    private Glass() {}

    public static final String STYLE = "km_ui_style", MODE = "km_ui_mode";

    static SharedPreferences sp(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c.getApplicationContext());
    }

    /** 3.12: one design for every app page (Mi Cloner style); the old classic look is gone. */
    public static boolean on(Context c) {
        return c instanceof Activity;
    }

    /** km_ui_mode: system (default) / light / dark. */
    public static String mode(Context c) {
        try {
            return sp(c).getString(MODE, "system");
        } catch (Throwable t) {
            return "system";
        }
    }

    public static boolean dark(Context c) {
        String m = mode(c);
        if ("dark".equals(m)) return true;
        if ("light".equals(m)) return false;
        try {
            return (c.getApplicationContext().getResources().getConfiguration().uiMode & android.content.res.Configuration.UI_MODE_NIGHT_MASK)
                    == android.content.res.Configuration.UI_MODE_NIGHT_YES;
        } catch (Throwable t) {
            return false;
        }
    }

    public static void setMode(Activity a, String m) {
        sp(a).edit().putString(MODE, m).apply();
        a.recreate();
    }

    public static void toggleMode(Activity a) {
        setMode(a, dark(a) ? "light" : "dark");
    }

    // Material 3 tokens from the lapis seed (#2E4AA8), as in Mi Cloner
    static final int L_BG = 0xFFF7F8FC, L_SURF = 0xFFEEF1F9, L_SURF2 = 0xFFE3E7F2, L_ON = 0xFF15171D, L_ON2 = 0xFF596072,
            L_PRI = 0xFF2E4AA8, L_PC = 0xFFDCE2FF, L_ONPC = 0xFF0E1C57, L_GLOW = 0xFFE1E5F2;
    static final int D_BG = 0xFF111318, D_SURF = 0xFF1C1F27, D_SURF2 = 0xFF272B35, D_ON = 0xFFE5E7EF, D_ON2 = 0xFFA6ACBB,
            D_PRI = 0xFFB5C4FF, D_PC = 0xFF2B3D84, D_ONPC = 0xFFDCE2FF, D_GLOW = 0xFF1F2538;

    /** The colour resources the pages ask for, in the new palette. */
    static Integer color(Context c, String name) {
        boolean d = dark(c);
        if ("km_background".equals(name)) return d ? D_BG : L_BG;
        if ("km_surface".equals(name)) return d ? D_SURF : L_SURF;
        if ("km_surface_variant".equals(name)) return d ? D_SURF2 : L_SURF2;
        if ("km_on_surface".equals(name)) return d ? D_ON : L_ON;
        if ("km_on_surface_variant".equals(name)) return d ? D_ON2 : L_ON2;
        if ("km_primary".equals(name)) return d ? D_PRI : L_PRI;
        if ("km_on_primary".equals(name)) return d ? 0xFF0E1C57 : 0xFFFFFFFF;
        if ("km_primary_container".equals(name)) return d ? D_PC : L_PC;
        if ("km_on_primary_container".equals(name)) return d ? D_ONPC : L_ONPC;
        if ("km_outline".equals(name)) return d ? 0x29FFFFFF : 0x1F000000;
        return null;
    }

    /** Page background: a soft glow at the top fading into the page colour (35%). */
    public static Drawable pageBg(Context c) {
        boolean d = dark(c);
        int glow = d ? D_GLOW : L_GLOW, bg = d ? D_BG : L_BG;
        return new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{glow, Ui.mix(glow, bg, 60), bg, bg});
    }

    /** Card: a flat tonal surface. */
    public static Drawable card(Context c, float radius) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(dark(c) ? D_SURF : L_SURF);
        g.setCornerRadius(radius);
        return g;
    }

    /** Soft icon tile: the colour at 16% over the card, the glyph in the colour itself. */
    public static Drawable tile(Context c, int color, float size) {
        boolean d = dark(c);
        GradientDrawable g = new GradientDrawable();
        g.setColor(Ui.mix(d ? D_SURF : L_SURF, color, d ? 24 : 17));
        g.setCornerRadius(size * 0.34f);
        return g;
    }

    /** The glyph colour on a soft tile (lighter on the night page). */
    public static int glyph(Context c, int color) {
        boolean d = dark(c);
        int tileBg = Ui.mix(d ? D_SURF : L_SURF, color, d ? 24 : 17);
        // 3:1 on its own tile (the vivid colours alone reach only ~2:1 on the 17% tint)
        return Contrast.ensure(d ? Ui.mix(color, 0xFFFFFFFF, 30) : Ui.mix(color, 0xFF000000, 12), tileBg, 3.3);
    }

    /** Kept for old callers. */
    public static Drawable tile(int color, float size) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(size * 0.34f);
        return g;
    }

    public static int vivid(int color) {
        return color;
    }

    /**
     * 3.11: old XML screens (welcome page, backup pages, custom keys…) get the same glass look: page glow, glass
     * cards, readable text. Called when such an activity resumes.
     */
    public static void legacy(Activity a) {
        if (a == null || !on(a)) return;
        String cn = a.getClass().getName();
        if (cn.startsWith("com.milad.klidboard.modern.") || cn.endsWith("customize.Perf") || cn.endsWith("LockActivity")) return;
        View root = a.findViewById(android.R.id.content);
        if (root == null || "km_glass_done".equals(root.getTag())) return;
        root.setTag("km_glass_done");
        boolean d = dark(a);
        try {
            a.getWindow().setBackgroundDrawable(pageBg(a));
            a.getWindow().setStatusBarColor(d ? D_GLOW : L_GLOW);
            a.getWindow().setNavigationBarColor(d ? D_BG : L_BG);
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                View dv = a.getWindow().getDecorView();
                int f = dv.getSystemUiVisibility();
                f = d ? f & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR : f | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                dv.setSystemUiVisibility(f);
            }
            if (a.getActionBar() != null) a.getActionBar().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(d ? D_GLOW : L_GLOW));
        } catch (Throwable ignored) {
        }
        walk(a, root, d, 0);
    }

    private static boolean light(int c) {
        int r = (c >> 16) & 255, g = (c >> 8) & 255, b = c & 255;
        return (r * 299 + g * 587 + b * 114) / 1000 > 150;
    }

    private static void walk(Context c, View v, boolean d, int depth) {
        if (v == null || depth > 30) return;
        if ("km_badge".equals(v.getTag())) return;
        Drawable bg = v.getBackground();
        if (bg instanceof android.graphics.drawable.ColorDrawable) {
            int col = ((android.graphics.drawable.ColorDrawable) bg).getColor();
            if ((col >>> 24) > 0xC0 && light(col) == !d || (col >>> 24) > 0xC0 && depth <= 2) v.setBackground(depth <= 2 ? null : card(c, Ui.dp(c, 18)));
        } else if (bg instanceof GradientDrawable || bg instanceof android.graphics.drawable.ShapeDrawable) {
            // cards of the old layouts (km_card_bg, km_pref_card…) – keep pills and chips, replace big light cards
            if (v instanceof android.view.ViewGroup && v.getHeight() > Ui.dp(c, 90) && !v.isClickable()) v.setBackground(card(c, Ui.dp(c, 24)));
        }
        if (v instanceof android.widget.TextView && !(v instanceof android.widget.Button) && !(v instanceof android.widget.EditText)) {
            android.widget.TextView t = (android.widget.TextView) v;
            View p = (View) t.getParent();
            boolean onPill = p != null && p.isClickable() && p.getBackground() != null || t.getBackground() != null;
            if (!onPill) {
                int col = t.getCurrentTextColor();
                boolean isLight = light(col);
                if (d && !isLight) t.setTextColor(isAccent(col) ? D_PRI : D_ON);
                else if (!d && isLight) t.setTextColor(L_ON);
            }
        }
        if (v instanceof android.view.ViewGroup) {
            android.view.ViewGroup g = (android.view.ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) walk(c, g.getChildAt(i), d, depth + 1);
        }
    }

    private static boolean isAccent(int c) {
        float[] hsv = new float[3];
        android.graphics.Color.colorToHSV(c, hsv);
        return hsv[1] > 0.35f;
    }
}
