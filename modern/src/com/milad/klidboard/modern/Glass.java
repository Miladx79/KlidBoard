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

    /** Glass is on for app pages unless the user picked the classic look. */
    public static boolean on(Context c) {
        if (!(c instanceof Activity)) return false;
        try {
            return !"classic".equals(sp(c).getString(STYLE, "glass"));
        } catch (Throwable t) {
            return false;
        }
    }

    public static boolean dark(Context c) {
        try {
            return !"light".equals(sp(c).getString(MODE, "dark"));
        } catch (Throwable t) {
            return true;
        }
    }

    public static void toggleMode(Activity a) {
        sp(a).edit().putString(MODE, dark(a) ? "light" : "dark").apply();
        a.recreate();
    }

    /** The colour resources the pages ask for, in the Glass palette. */
    static Integer color(Context c, String name) {
        boolean d = dark(c);
        if ("km_background".equals(name)) return d ? 0xFF14132A : 0xFFF3F2FB;
        if ("km_surface".equals(name)) return d ? 0xFF221F42 : 0xFFFFFFFF;
        if ("km_surface_variant".equals(name)) return d ? 0xFF2C2952 : 0xFFEDEBFA;
        if ("km_on_surface".equals(name)) return d ? 0xFFEEEDFB : 0xFF1C1A33;
        if ("km_on_surface_variant".equals(name)) return d ? 0xFFA3A0C8 : 0xFF66638A;
        if ("km_primary".equals(name)) return d ? 0xFF9483FF : 0xFF5A48D8;
        if ("km_on_primary".equals(name)) return 0xFFFFFFFF;
        if ("km_primary_container".equals(name)) return d ? 0xFF3A3170 : 0xFFE4DEFF;
        if ("km_on_primary_container".equals(name)) return d ? 0xFFE4DEFF : 0xFF22185E;
        if ("km_outline".equals(name)) return d ? 0x33FFFFFF : 0x22000000;
        return null;
    }

    /** Page background: a soft vertical glow. */
    public static Drawable pageBg(Context c) {
        boolean d = dark(c);
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                d ? new int[]{0xFF231E4A, 0xFF17153A, 0xFF100F24} : new int[]{0xFFF7F5FF, 0xFFF0EEFB, 0xFFE9E7F8});
        return g;
    }

    /** Card: translucent white over the glow, with a hairline edge. */
    public static Drawable card(Context c, float radius) {
        boolean d = dark(c);
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                d ? new int[]{0xFF2A2650, 0xFF221F44} : new int[]{0xFFFFFFFF, 0xFFFBFAFF});
        g.setCornerRadius(radius);
        g.setStroke(Math.max(1, Ui.dp(c, 0.8f)), d ? 0x1FFFFFFF : 0x14000000);
        return g;
    }

    /** Gradient icon tile (the colour plus a lighter, hue-shifted top corner). */
    public static Drawable tile(int color, float size) {
        float[] hsv = new float[3];
        android.graphics.Color.colorToHSV(color, hsv);
        float[] h2 = {(hsv[0] + 18) % 360, Math.max(0, hsv[1] - 0.12f), Math.min(1, hsv[2] + 0.18f)};
        float[] h3 = {(hsv[0] + 340) % 360, Math.min(1, hsv[1] + 0.05f), Math.max(0, hsv[2] - 0.06f)};
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
                new int[]{android.graphics.Color.HSVToColor(h2), color, android.graphics.Color.HSVToColor(h3)});
        g.setCornerRadius(size * 0.3f);
        return g;
    }

    /** Vivid version of a palette colour for the tiles (the Ios colours are a bit muted for a night page). */
    public static int vivid(int color) {
        float[] hsv = new float[3];
        android.graphics.Color.colorToHSV(color, hsv);
        hsv[1] = Math.min(1f, hsv[1] * 1.08f + 0.06f);
        hsv[2] = Math.min(1f, hsv[2] * 1.1f + 0.04f);
        return android.graphics.Color.HSVToColor(hsv);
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
            a.getWindow().setStatusBarColor(d ? 0xFF231E4A : 0xFFF7F5FF);
            a.getWindow().setNavigationBarColor(d ? 0xFF100F24 : 0xFFE9E7F8);
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                View dv = a.getWindow().getDecorView();
                int f = dv.getSystemUiVisibility();
                f = d ? f & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR : f | View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR;
                dv.setSystemUiVisibility(f);
            }
            if (a.getActionBar() != null) a.getActionBar().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(d ? 0xFF231E4A : 0xFFF7F5FF));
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
                if (d && !isLight) t.setTextColor(isAccent(col) ? 0xFFB4A6FF : 0xFFEEEDFB);
                else if (!d && isLight) t.setTextColor(0xFF1C1A33);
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
