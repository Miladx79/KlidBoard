package com.milad.klidboard.modern;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Small helpers for the Material 3 look (palette from Mi Cloner: lapis / firouzeh / saffron). */
public final class Ui {
    private Ui() {}

    public static final int LAPIS = 0xFF2E4AA8, FIROUZEH = 0xFF14A39A, SAFFRON = 0xFFF0A43A,
            VIOLET = 0xFF6E5AD6, ROSE = 0xFFD9577A, SLATE = 0xFF5B6072;
    public static final String[] SHAPES = {"km_shape_cookie", "km_shape_clover", "km_shape_soft", "km_shape_arch", "km_shape_wave", "km_shape_circle"};

    public static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    public static boolean night(Context c) {
        if (Glass.on(c)) return Glass.dark(c);
        return (c.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
    }

    public static int res(Context c, String name, String type) {
        return c.getResources().getIdentifier(name, type, c.getPackageName());
    }

    public static int color(Context c, String name, int def) {
        if (Glass.on(c)) {
            Integer g = Glass.color(c, name);
            if (g != null) return g;
        }
        int id = res(c, name, "color");
        try {
            return id != 0 ? c.getResources().getColor(id) : def;
        } catch (Throwable t) {
            return def;
        }
    }

    public static int alpha(int color, int a) {
        return (color & 0x00FFFFFF) | (a << 24);
    }

    public static Drawable round(int color, float radiusPx) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(color);
        g.setCornerRadius(radiusPx);
        return g;
    }

    public static Drawable ripple(Drawable content, int rippleColor) {
        return new RippleDrawable(ColorStateList.valueOf(rippleColor), content, content == null ? new android.graphics.drawable.ColorDrawable(0xFFFFFFFF) : null);
    }

    public static Drawable tinted(Context c, String name, int color) {
        int r = res(c, name, "drawable");
        if (r == 0) return null;
        Drawable d = c.getResources().getDrawable(r).mutate();
        d.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        return d;
    }

    /** An icon sitting on an expressive shape, like the Mi Cloner home grid. */
    /** iOS/Telegram-style squircle tile with a soft vertical gradient and a white glyph. */
    public static View shapedIcon(Context c, String shape, String icon, int color, int sizeDp, boolean darkBg) {
        return styledIcon(c, iconStyle(c), shape, icon, color, sizeDp, darkBg);
    }

    /** 3.9.0: Quick Info icon styles (pref km_qi_icon_style). */
    public static final String[] ICON_STYLES = {"squircle", "circle", "shape", "tonal", "soft", "gradient", "glass", "ring", "duotone", "neon", "outline", "sunset", "plain", "mono"};
    public static final String[] ICON_STYLE_NAMES = {"گوشه‌گرد", "دایره", "شکل‌دار", "تونال", "پاستلی", "گرادیان", "شیشه‌ای", "حلقه", "دوتون", "نئون", "خطی", "غروب", "فقط نماد رنگی", "ساده"};

    public static String iconStyle(Context c) {
        android.content.SharedPreferences sp = android.preference.PreferenceManager.getDefaultSharedPreferences(c);
        // 3.23: inside the keyboard the panels follow the keyboard's theme («طرح جدید») unless the old look is chosen
        if (inNx(c) && !"classic".equals(sp.getString("nx_panel_style", "new"))) return "nx";
        return sp.getString("km_qi_icon_style", "squircle");
    }

    /** True when drawing inside Klid Board's own keyboard. */
    public static boolean inNx(Context c) {
        Context b = c;
        for (int i = 0; i < 4 && b instanceof android.content.ContextWrapper && !(b instanceof NxIme); i++)
            b = ((android.content.ContextWrapper) b).getBaseContext();
        return b instanceof NxIme;
    }

    /** True when inside Klid Board's own keyboard using the unified theme-coloured panel style. */
    public static boolean nxNewPanel(Context c) {
        return inNx(c) && !"classic".equals(android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("nx_panel_style", "new"));
    }

    public static final int PANEL_HEADER_DP = 38;
    public static final int PANEL_HEADER_BTN_DP = 34;
    public static final float PANEL_HEADER_TITLE_SP = 14.5f;

    /** Styles a keyboard panel's top header bar with the compact rounded pill look (38dp tall). */
    public static LinearLayout.LayoutParams stylePanelHeader(LinearLayout header, Palette pal, boolean bubble) {
        Context c = header.getContext();
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, PANEL_HEADER_DP));
        if (bubble) {
            header.setBackground(round(pal.surfaceVariant, dp(c, PANEL_HEADER_DP / 2f)));
            header.setPadding(dp(c, 3), 0, dp(c, 3), 0);
            lp.setMargins(0, dp(c, 1), 0, dp(c, 5));
        } else {
            header.setBackground(null);
            header.setPadding(0, 0, 0, 0);
            lp.setMargins(0, 0, 0, dp(c, 2));
        }
        return lp;
    }

    /** Compact icon button sized to sit inside a PANEL_HEADER_DP header bar. */
    public static ImageView panelIconButton(Context c, Palette pal, String icon, int fg) {
        ImageView iv = new ImageView(c);
        if (icon != null) iv.setImageDrawable(tinted(c, icon, fg));
        iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int pad = dp(c, 7);
        iv.setPadding(pad, pad, pad, pad);
        iv.setBackground(pal.clear(c, PANEL_HEADER_BTN_DP / 2));
        return iv;
    }

    private static String glyph(Context c, String icon) {
        if (icon.startsWith("km_ic_") && res(c, "km_s_" + icon.substring(6), "drawable") != 0) return "km_s_" + icon.substring(6);
        return icon;
    }

    public static View styledIcon(Context c, String style, String shape, String icon, int color, int sizeDp, boolean darkBg) {
        if (icon != null && icon.startsWith("img:")) {
            View v = CustomIcons.view(c, icon, sizeDp);
            if (v != null) return v;
            icon = "km_s_image";
        }
        if ("squircle".equals(style) || style == null) return squircleIcon(c, icon, color, sizeDp);
        if ("nx".equals(style)) {
            Palette pal = Palette.last();
            FrameLayout f = new FrameLayout(c);
            int px = dp(c, sizeDp);
            f.setBackground(round(pal != null ? pal.primaryContainer : 0xFF2A3350, px * 0.32f));
            ImageView ic = new ImageView(c);
            ic.setImageDrawable(tinted(c, glyph(c, icon), pal != null ? pal.onPrimaryContainer : 0xFFFFFFFF));
            int s = dp(c, sizeDp * 0.56f);
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(s, s);
            lp.gravity = Gravity.CENTER;
            f.addView(ic, lp);
            f.setLayoutParams(new LinearLayout.LayoutParams(px, px));
            return f;
        }
        FrameLayout f = new FrameLayout(c);
        int px = dp(c, sizeDp);
        int fg = 0xFFFFFFFF;
        float glyphK = 0.6f;
        if ("circle".equals(style)) {
            int col = glyphSafe(color);
            GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{mix(col, 0xFFFFFFFF, 22), col});
            g.setShape(GradientDrawable.OVAL);
            f.setBackground(g);
            glyphK = 0.54f;
        } else if ("shape".equals(style)) {
            int col = glyphSafe(color);
            int r = shape == null ? 0 : res(c, shape, "drawable");
            if (r != 0) {
                Drawable d = c.getResources().getDrawable(r).mutate();
                d.setColorFilter(col, PorterDuff.Mode.SRC_IN);
                f.setBackground(d);
            } else f.setBackground(squircle(col, px));
            glyphK = 0.5f;
        } else if ("soft".equals(style)) {
            int bg = darkBg ? mix(color, 0xFF000000, 55) : mix(color, 0xFFFFFFFF, 80);
            fg = darkBg ? Contrast.ensureText(mix(color, 0xFFFFFFFF, 35), bg) : Contrast.ensureText(color, bg);
            f.setBackground(round(bg, px * 0.32f));
        } else if ("outline".equals(style)) {
            fg = Contrast.ensureText(darkBg ? mix(color, 0xFFFFFFFF, 30) : color, darkBg ? 0xFF2A2D35 : 0xFFFFFFFF);
            GradientDrawable g = new GradientDrawable();
            g.setCornerRadius(px * 0.32f);
            g.setStroke(Math.max(2, dp(c, 2)), fg);
            f.setBackground(g);
            glyphK = 0.54f;
        } else if ("sunset".equals(style)) {
            float[] hsv = new float[3];
            android.graphics.Color.colorToHSV(color, hsv);
            hsv[0] = (hsv[0] + 40) % 360;
            int b = glyphSafe(android.graphics.Color.HSVToColor(hsv));
            GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{glyphSafe(color), b});
            g.setCornerRadius(px * 0.5f);
            f.setBackground(g);
        } else if ("tonal".equals(style)) {
            int bg = mix(darkBg ? 0xFF262A33 : 0xFFF1F3F8, color, darkBg ? 26 : 18);
            fg = Contrast.ensure(darkBg ? mix(color, 0xFFFFFFFF, 30) : mix(color, 0xFF000000, 10), bg, 3.3);
            f.setBackground(round(bg, px * 0.34f));
            glyphK = 0.56f;
        } else if ("gradient".equals(style)) {
            float[] hsv = new float[3];
            android.graphics.Color.colorToHSV(color, hsv);
            float[] h2 = {(hsv[0] + 330) % 360, Math.min(1, hsv[1] + 0.1f), Math.min(1, hsv[2] + 0.1f)};
            GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.BL_TR, new int[]{glyphSafe(color), glyphSafe(android.graphics.Color.HSVToColor(h2))});
            g.setCornerRadius(px * 0.3f);
            f.setBackground(g);
        } else if ("glass".equals(style)) {
            GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
                    darkBg ? new int[]{0x40FFFFFF, 0x1AFFFFFF} : new int[]{0xFFFFFFFF, 0xFFEFF1F6});
            g.setCornerRadius(px * 0.32f);
            g.setStroke(Math.max(1, dp(c, 1)), darkBg ? 0x40FFFFFF : 0x1F000000);
            f.setBackground(g);
            fg = Contrast.ensure(darkBg ? mix(color, 0xFFFFFFFF, 35) : color, darkBg ? 0xFF3A3D46 : 0xFFF6F7FA, 3.3);
            glyphK = 0.56f;
        } else if ("ring".equals(style)) {
            fg = Contrast.ensure(darkBg ? mix(color, 0xFFFFFFFF, 30) : color, darkBg ? 0xFF2A2D35 : 0xFFFFFFFF, 3.3);
            GradientDrawable g = new GradientDrawable();
            g.setShape(GradientDrawable.OVAL);
            g.setColor(alpha(fg, 0x1A));
            g.setStroke(Math.max(2, dp(c, 2)), fg);
            f.setBackground(g);
            glyphK = 0.5f;
        } else if ("duotone".equals(style)) {
            GradientDrawable disc = new GradientDrawable();
            disc.setShape(GradientDrawable.OVAL);
            disc.setColor(alpha(color, darkBg ? 0x66 : 0x47));
            android.graphics.drawable.InsetDrawable in = new android.graphics.drawable.InsetDrawable(disc, (int) (px * 0.22f), (int) (px * 0.08f), (int) (px * 0.02f), (int) (px * 0.2f));
            f.setBackground(in);
            fg = Contrast.ensure(darkBg ? mix(color, 0xFFFFFFFF, 35) : mix(color, 0xFF000000, 15), darkBg ? 0xFF2A2D35 : 0xFFFFFFFF, 3.3);
            glyphK = 0.62f;
        } else if ("neon".equals(style)) {
            int neon = mix(color, 0xFFFFFFFF, 30);
            GradientDrawable g = new GradientDrawable();
            g.setCornerRadius(px * 0.32f);
            g.setColor(0xFF15171D);
            g.setStroke(Math.max(2, dp(c, 1.6f)), neon);
            f.setBackground(g);
            fg = Contrast.ensure(neon, 0xFF15171D, 4.5);
            glyphK = 0.54f;
        } else if ("plain".equals(style)) {
            fg = Contrast.ensure(darkBg ? mix(color, 0xFFFFFFFF, 30) : color, darkBg ? 0xFF2A2D35 : 0xFFFFFFFF, 3.3);
            glyphK = 0.74f;
        } else { // mono
            fg = darkBg ? 0xFFE8EAF0 : 0xFF3A3D45;
            glyphK = 0.72f;
        }
        ImageView ic = new ImageView(c);
        ic.setImageDrawable(tinted(c, glyph(c, icon), fg));
        int s = dp(c, sizeDp * glyphK);
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(s, s);
        lp.gravity = Gravity.CENTER;
        f.addView(ic, lp);
        f.setLayoutParams(new LinearLayout.LayoutParams(px, px));
        return f;
    }

    /** A ready-made round badge (bank / card network / coin) from res/drawable-nodpi. */
    public static View badge(Context c, int resId, int sizeDp) {
        ImageView iv = new ImageView(c);
        iv.setImageResource(resId);
        iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        iv.setTag("km_badge");
        iv.setLayoutParams(new LinearLayout.LayoutParams(dp(c, sizeDp), dp(c, sizeDp)));
        return iv;
    }

    public static Drawable squircle(int color, float px) {
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{mix(color, 0xFFFFFFFF, 18), color});
        g.setCornerRadius(px * 0.28f);
        return g;
    }

    /** Darkens a squircle colour (keeping its hue) until the white glyph reaches 3:1 over the whole gradient. */
    public static int glyphSafe(int color) {
        color |= 0xFF000000;
        for (int i = 0; i <= 20; i++) {
            int b = Contrast.mix(color, 0xFF000000, i / 20f);
            if (Contrast.ratio(0xFFFFFFFF, mix(b, 0xFFFFFFFF, 18)) >= Contrast.ICON) return b;
        }
        return 0xFF000000;
    }

    public static View squircleIcon(Context c, String icon, int color, int sizeDp) {
        if (icon != null && icon.startsWith("img:")) {
            View v = CustomIcons.view(c, icon, sizeDp);
            if (v != null) return v;
            icon = "km_s_image";
        }
        FrameLayout f = new FrameLayout(c);
        boolean soft = Glass.on(c);
        if (!soft) color = glyphSafe(color);
        if (soft) f.setBackground(Glass.tile(c, color, dp(c, sizeDp)));
        else f.setBackground(squircle(color, dp(c, sizeDp)));
        ImageView ic = new ImageView(c);
        String glyph = icon;
        if (glyph.startsWith("km_ic_") && res(c, "km_s_" + glyph.substring(6), "drawable") != 0) glyph = "km_s_" + glyph.substring(6);
        ic.setImageDrawable(tinted(c, glyph, soft ? Glass.glyph(c, color) : 0xFFFFFFFF));
        int s = dp(c, sizeDp * (soft ? 0.56f : 0.6f));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(s, s);
        lp.gravity = Gravity.CENTER;
        f.addView(ic, lp);
        f.setLayoutParams(new LinearLayout.LayoutParams(dp(c, sizeDp), dp(c, sizeDp)));
        return f;
    }

    /**
     * 3.12: a grid whose tiles keep one size however many there are (an unfinished last row keeps empty cells), and
     * scrolls when the rows don't fit – the panels over the keyboard used to stretch the last tiles across the row.
     */
    public static android.widget.ScrollView fixedGrid(Context c, java.util.List<View> tiles, int cols, int rowDp) {
        android.widget.ScrollView sv = new android.widget.ScrollView(c);
        sv.setVerticalScrollBarEnabled(false);
        sv.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
        LinearLayout grid = new LinearLayout(c);
        grid.setOrientation(LinearLayout.VERTICAL);
        LinearLayout row = null;
        for (int i = 0; i < tiles.size(); i++) {
            if (i % cols == 0) {
                row = new LinearLayout(c);
                grid.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, rowDp)));
            }
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(c, 3), dp(c, 3), dp(c, 3), dp(c, 3));
            row.addView(tiles.get(i), lp);
        }
        if (row != null) for (int k = tiles.size() % cols; k > 0 && k < cols; k++) {
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, 1, 1f);
            lp.setMargins(dp(c, 3), 0, dp(c, 3), 0);
            row.addView(new View(c), lp);
        }
        sv.addView(grid);
        return sv;
    }

    /** km_tools_style: grid (default), gboard, circle, minimal, outline, list, compact. */
    public static String menuStyle(Context c) {
        try {
            return android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("km_tools_style", "grid");
        } catch (Throwable t) {
            return "grid";
        }
    }

    public static int menuCols(String style) {
        return "list".equals(style) ? 2 : "compact".equals(style) ? 6 : 5;
    }

    public static int menuRowDp(String style) {
        return "list".equals(style) ? 54 : "compact".equals(style) ? 66 : 80;
    }

    /**
     * 3.12: one tile of a menu over the keyboard in the chosen style. icon = the coloured icon view already made by
     * the caller (squircle / shaped); glyph/color let the minimal style draw just the symbol.
     */
    public static View menuTile(Context c, Palette pal, String style, View icon, String glyph, int color, String label, boolean on, boolean strong) {
        boolean list = "list".equals(style);
        LinearLayout tile = new LinearLayout(c);
        tile.setOrientation(list ? LinearLayout.HORIZONTAL : LinearLayout.VERTICAL);
        tile.setGravity(list ? Gravity.CENTER_VERTICAL : Gravity.CENTER);
        GradientDrawable g = new GradientDrawable();
        g.setCornerRadius(dp(c, list ? 18 : 20));
        if ("circle".equals(style) || "minimal".equals(style)) g.setColor(on ? pal.primaryContainer : 0);
        else if ("outline".equals(style)) {
            g.setColor(on ? pal.primaryContainer : 0);
            g.setStroke(Math.max(1, dp(c, 1.3f)), on ? pal.primary : Ui.alpha(pal.onSurface, 0x40));
        } else {
            g.setColor(on ? pal.primaryContainer : pal.surfaceVariant);
            if (on) g.setStroke(dp(c, 2), pal.primary);
        }
        tile.setBackground(ripple(g, pal.ripple));
        View ic = icon;
        int size = "compact".equals(style) ? 34 : list ? 34 : "circle".equals(style) ? 46 : 44;
        if ("minimal".equals(style) && glyph != null) {
            ImageView iv = new ImageView(c);
            int tint = Contrast.ensure(pal.dark ? mix(color, 0xFFFFFFFF, 30) : color, pal.surface, Contrast.ICON);
            iv.setImageDrawable(tinted(c, glyph.startsWith("km_ic_") && res(c, "km_s_" + glyph.substring(6), "drawable") != 0 ? "km_s_" + glyph.substring(6) : glyph, tint));
            ic = iv;
            size = 30;
        }
        if (ic.getParent() instanceof ViewGroup) ((ViewGroup) ic.getParent()).removeView(ic);
        if ("circle".equals(style) && glyph != null && !(ic instanceof ImageView)) {
            FrameLayout f = new FrameLayout(c);
            f.setBackground(oval(Ui.glyphSafe(color)));
            ImageView iv = new ImageView(c);
            iv.setImageDrawable(tinted(c, glyph.startsWith("km_ic_") && res(c, "km_s_" + glyph.substring(6), "drawable") != 0 ? "km_s_" + glyph.substring(6) : glyph, 0xFFFFFFFF));
            int s = dp(c, size * 0.52f);
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(s, s);
            lp.gravity = Gravity.CENTER;
            f.addView(iv, lp);
            ic = f;
        }
        LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(dp(c, size), dp(c, size));
        if (list) ilp.setMargins(dp(c, 8), 0, dp(c, 4), 0);
        tile.addView(ic, ilp);
        TextView l = text(c, label, list ? 13 : "compact".equals(style) ? 10.5f : 11.5f, on ? pal.onPrimaryContainer : strong ? pal.onSurface : pal.onSurfaceVariant, on || strong && list);
        l.setSingleLine(true);
        l.setEllipsize(android.text.TextUtils.TruncateAt.END);
        l.setGravity(list ? Gravity.START | Gravity.CENTER_VERTICAL : Gravity.CENTER);
        l.setPadding(dp(c, list ? 6 : 2), list ? 0 : dp(c, 3), dp(c, 2), 0);
        if (list) tile.addView(l, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        else tile.addView(l);
        return tile;
    }

    public static GradientDrawable oval(int color) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.OVAL);
        g.setColor(color);
        return g;
    }

    public static int mix(int a, int b, int pctB) {
        int r = (((a >> 16) & 0xFF) * (100 - pctB) + ((b >> 16) & 0xFF) * pctB) / 100;
        int g = (((a >> 8) & 0xFF) * (100 - pctB) + ((b >> 8) & 0xFF) * pctB) / 100;
        int bl = ((a & 0xFF) * (100 - pctB) + (b & 0xFF) * pctB) / 100;
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    static int lighten(int c) {
        int r = (c >> 16) & 0xFF, g = (c >> 8) & 0xFF, b = c & 0xFF;
        r = r + (255 - r) * 55 / 100;
        g = g + (255 - g) * 55 / 100;
        b = b + (255 - b) * 55 / 100;
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    public static TextView text(Context c, String s, float sp, int color, boolean bold) {
        TextView t = new TextView(c);
        t.setText(s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.create(t.getTypeface(), Typeface.BOLD));
        return t;
    }

    /** Shows a dialog with always-visible, theme-colored buttons and a rounded card background. */
    public static android.app.AlertDialog show(android.app.AlertDialog.Builder b) {
        android.app.AlertDialog d = b.create();
        d.show();
        style(d);
        return d;
    }

    public static void style(android.app.AlertDialog d) {
        try {
            Context c = d.getContext();
            int surface = color(c, "km_surface", 0xFFFFFFFF);
            int primary = color(c, "km_primary", LAPIS);
            int fg2 = color(c, "km_on_surface_variant", 0xFF5B6072);
            if (d.getWindow() != null) d.getWindow().setBackgroundDrawable(round(surface, dp(c, 26)));
            int[] which = {android.app.AlertDialog.BUTTON_POSITIVE, android.app.AlertDialog.BUTTON_NEGATIVE, android.app.AlertDialog.BUTTON_NEUTRAL};
            for (int w : which) {
                android.widget.Button bt = d.getButton(w);
                if (bt == null) continue;
                bt.setTextColor(w == android.app.AlertDialog.BUTTON_POSITIVE ? primary : fg2);
                bt.setTextSize(15);
                bt.setAllCaps(false);
                if (w == android.app.AlertDialog.BUTTON_POSITIVE) bt.setTypeface(bt.getTypeface(), android.graphics.Typeface.BOLD);
                bt.setVisibility(android.view.View.VISIBLE);
            }
        } catch (Throwable ignored) {
        }
        try {
            glassDialog(d);
        } catch (Throwable ignored) {
        }
        Lang.dialog(d);
    }

    static android.app.Activity activityOf(Context c) {
        while (c instanceof android.content.ContextWrapper) {
            if (c instanceof android.app.Activity) return (android.app.Activity) c;
            c = ((android.content.ContextWrapper) c).getBaseContext();
        }
        return null;
    }

    /** 3.11: dialogs follow the glass night look of the page that opened them. */
    static void glassDialog(android.app.AlertDialog d) {
        android.app.Activity a = activityOf(d.getContext());
        if (a == null || !Glass.on(a) || !Glass.dark(a) || d.getWindow() == null) return;
        Context c = d.getContext();
        d.getWindow().setBackgroundDrawable(Glass.card(a, dp(c, 26)));
        tintTree(d.getWindow().getDecorView(), c);
        int[] which = {android.app.AlertDialog.BUTTON_POSITIVE, android.app.AlertDialog.BUTTON_NEGATIVE, android.app.AlertDialog.BUTTON_NEUTRAL};
        for (int w : which) {
            android.widget.Button bt = d.getButton(w);
            if (bt != null) bt.setTextColor(w == android.app.AlertDialog.BUTTON_POSITIVE ? 0xFFB4A6FF : 0xFFA3A0C8);
        }
    }

    private static void tintTree(android.view.View v, Context c) {
        if (v == null || "km_badge".equals(v.getTag())) return;
        if (v instanceof android.widget.EditText) {
            android.widget.EditText e = (android.widget.EditText) v;
            e.setTextColor(0xFFEEEDFB);
            e.setHintTextColor(0x99A3A0C8);
            if (e.getBackground() instanceof android.graphics.drawable.GradientDrawable) e.setBackground(round(0xFF2C2952, dp(c, 16)));
        } else if (v instanceof android.widget.TextView && !(v instanceof android.widget.Button)) {
            android.widget.TextView t = (android.widget.TextView) v;
            int col = t.getCurrentTextColor();
            int r = (col >> 16) & 255, g = (col >> 8) & 255, b = col & 255;
            boolean onOwnBg = t.getBackground() != null && !(t.getBackground() instanceof android.graphics.drawable.RippleDrawable);
            if (!onOwnBg && (r * 299 + g * 587 + b * 114) / 1000 < 140) {
                float[] hsv = new float[3];
                android.graphics.Color.colorToHSV(col, hsv);
                t.setTextColor(hsv[1] > 0.35f ? 0xFFB4A6FF : 0xFFEEEDFB);
            }
        }
        if (v instanceof android.view.ViewGroup) {
            android.view.ViewGroup g = (android.view.ViewGroup) v;
            if (v.getBackground() instanceof android.graphics.drawable.GradientDrawable && !(v instanceof android.widget.ScrollView) && g.getChildCount() > 0 && !v.isClickable())
                v.setBackground(round(0xFF2C2952, dp(c, 16)));
            for (int i = 0; i < g.getChildCount(); i++) tintTree(g.getChildAt(i), c);
        }
    }
}
