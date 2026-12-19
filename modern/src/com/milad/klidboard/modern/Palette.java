package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.FrameLayout;

import java.util.HashMap;

/**
 * Single source of truth for every colour drawn inside the keyboard window (menus, panels, popups,
 * emoji panel, smart bar, one-hand rail) – the same idea as FlorisBoard's Snygg "on" colours or
 * Material 3 colour roles: each surface has an explicit foreground role, and every foreground is
 * passed through {@link Contrast} against the surface it sits on, so it reaches WCAG AA
 * (4.5:1 text, 3:1 icons/outlines) for all 40 themes and for user colours, gradients and photos.
 */
public final class Palette {
    /** Keyboard background (average when it is a gradient / photo). Panels use it as their solid fill. */
    public final int surface;
    /** Tiles, cards, chips and buttons drawn on {@link #surface}. */
    public final int surfaceVariant;
    /** Raised surface for popups / dialogs shown from the keyboard. */
    public final int surfaceHigh;
    public final int onSurface, onSurfaceVariant;
    /** Theme accent, guaranteed 3:1 on surface and surfaceVariant (fills, selected states, icons). */
    public final int primary;
    /** Accent safe for text (4.5:1 on surface and surfaceVariant). */
    public final int primaryText;
    public final int onPrimary;
    public final int primaryContainer, onPrimaryContainer;
    public final int outline;
    public final int ripple;
    public final boolean dark;
    /** True when the keyboard background is a photo/gradient (not one flat colour). */
    public final boolean image;
    public final int theme;

    private static volatile Palette sLast;

    private Palette(int theme, int bg, boolean image, int keyText, int accent) {
        this.theme = theme;
        this.image = image;
        surface = bg | 0xFF000000;
        dark = Contrast.isDark(surface);
        if (dark) {
            surfaceVariant = Contrast.mix(surface, 0xFFFFFFFF, 0.11f);
        } else {
            int w = Contrast.mix(surface, 0xFFFFFFFF, Contrast.lum(surface) > 0.80 ? 0.85f : 0.55f);
            surfaceVariant = Contrast.ratio(w, surface) < 1.04 ? Contrast.mix(surface, 0xFF000000, 0.06f) : w;
        }
        surfaceHigh = dark ? Contrast.mix(surface, 0xFFFFFFFF, 0.07f) : Contrast.mix(surface, 0xFFFFFFFF, 0.6f);
        int on = keyText != 0 ? keyText | 0xFF000000 : Contrast.best(surface);
        onSurface = all(on, 7, surface, surfaceVariant, surfaceHigh);
        onSurfaceVariant = all(Contrast.mix(onSurface, surfaceVariant, 0.28f), Contrast.TEXT, surface, surfaceVariant, surfaceHigh);
        int acc = accent | 0xFF000000;
        primary = all(acc, Contrast.ICON, surface, surfaceVariant, surfaceHigh);
        primaryText = all(acc, Contrast.TEXT, surface, surfaceVariant, surfaceHigh);
        onPrimary = Contrast.ensure(Contrast.best(primary), primary, Contrast.TEXT);
        primaryContainer = Contrast.mix(primary, surface, dark ? 0.62f : 0.78f);
        onPrimaryContainer = Contrast.ensure(dark ? Contrast.mix(primary, 0xFFFFFFFF, 0.6f) : Contrast.mix(primary, 0xFF000000, 0.55f),
                primaryContainer, Contrast.TEXT);
        outline = all(Contrast.mix(onSurface, surface, 0.55f), Contrast.ICON, surface, surfaceVariant, surfaceHigh);
        ripple = Contrast.alpha(onSurface, 0x2E);
    }

    /** Foreground that reaches {@code min} on every background given (falls back to white/black). */
    static int all(int fg, double min, int... bgs) {
        int c = fg;
        for (int pass = 0; pass < 3; pass++) for (int b : bgs) c = Contrast.ensure(c, b, min);
        boolean ok = true;
        for (int b : bgs) ok &= Contrast.ratio(c, b) >= min;
        if (ok) return c;
        double w = 99, k = 99;
        for (int b : bgs) {
            w = Math.min(w, Contrast.ratio(0xFFFFFFFF, b));
            k = Math.min(k, Contrast.ratio(0xFF000000, b));
        }
        return w >= k ? 0xFFFFFFFF : 0xFF000000;
    }

    /** Palette for the keyboard that is on screen now (falls back to the theme's own colours). */
    public static Palette get(Context c) {
        View kb = null;
        try {
            FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            if (f != null && f.getChildCount() > 0) kb = f.getChildAt(0);
        } catch (Throwable ignored) {
        }
        if (kb instanceof NxKeyboardView) return ofNx(((NxKeyboardView) kb).theme());
        return of(c, kb);
    }

    /** 3.20: panels opened on Klid Board's own keyboard take its theme's colours. */
    public static Palette ofNx(NxLook.Theme t) {
        int bg = t.bg2 != 0 ? Contrast.mix(t.bg | 0xFF000000, t.bg2 | 0xFF000000, 0.5f) : t.bg;
        Palette p = new Palette(8, bg, false, t.text, t.accent);
        sLast = p;
        return p;
    }

    public static Palette last() {
        return sLast;
    }

    public static Palette of(Context c, View kb) {
        int theme = 8;
        int keyText = 0;
        boolean themeDark = true;
        Drawable bgd = null;
        try {
            theme = Integer.parseInt(PreferenceManager.getDefaultSharedPreferences(c).getString("theme", "8"));
        } catch (Throwable ignored) {
        }
        try {
            com.milad.klidboard.b.a cfg = new com.milad.klidboard.b.a(c);
            themeDark = cfg.b;
            HashMap m = cfg.a();
            Object t = m.get(com.milad.klidboard.b.c.f);
            if (t instanceof Integer) keyText = c.getResources().getColor((Integer) t);
            if (kb == null || kb.getBackground() == null) {
                Object b = m.get(com.milad.klidboard.b.c.b);
                if (b instanceof Integer) bgd = c.getResources().getDrawable((Integer) b);
            }
        } catch (Throwable ignored) {
        }
        if (kb != null && kb.getBackground() != null) bgd = kb.getBackground();
        int[] st = sample(bgd, kb == null ? 0 : kb.getWidth(), kb == null ? 0 : kb.getHeight());
        int bg = st == null ? (themeDark ? 0xFF1B1C20 : 0xFFF1F3F8) : st[0];
        boolean image = st != null && st[1] > 0;
        Palette p = new Palette(theme, bg, image, keyText, accent(c, theme, Contrast.isDark(bg)));
        sLast = p;
        return p;
    }

    /**
     * Average colour of a drawable and whether it is non-uniform. Returns {avg, nonUniform(0/1), darkest, lightest}.
     */
    /** True when d covers everything under it (sampled on black and on white). */
    static boolean opaque(Drawable d) {
        try {
            if (d instanceof ColorDrawable) return (((ColorDrawable) d).getColor() >>> 24) == 0xFF;
            Bitmap b = Bitmap.createBitmap(16, 16, Bitmap.Config.ARGB_8888);
            Canvas cv = new Canvas(b);
            android.graphics.Rect old = new android.graphics.Rect(d.getBounds());
            d.setBounds(0, 0, 16, 16);
            d.draw(cv);
            d.setBounds(old);
            int p = b.getPixel(8, 8);
            b.recycle();
            return (p >>> 24) == 0xFF;
        } catch (Throwable t) {
            return false;
        }
    }

    static int[] sample(Drawable d, int w, int h) {
        if (d == null) return null;
        try {
            if (d instanceof ColorDrawable) {
                int col = ((ColorDrawable) d).getColor();
                if ((col >>> 24) == 0) return null;
                return new int[] {col | 0xFF000000, 0, col | 0xFF000000, col | 0xFF000000};
            }
            int bw = 48, bh = 24;
            if (w > 0 && h > 0) bh = Math.max(8, Math.min(48, bw * h / Math.max(1, w)));
            Bitmap b = Bitmap.createBitmap(bw, bh, Bitmap.Config.ARGB_8888);
            Canvas cv = new Canvas(b);
            cv.drawColor(0xFF000000);
            android.graphics.Rect old = new android.graphics.Rect(d.getBounds());
            d.setBounds(0, 0, bw, bh);
            d.draw(cv);
            d.setBounds(old);
            long r = 0, g = 0, bl = 0;
            double lo = 2, hi = -1;
            int dk = 0, lt = 0;
            int n = bw * bh;
            int[] px = new int[n];
            b.getPixels(px, 0, bw, 0, 0, bw, bh);
            for (int p : px) {
                r += (p >> 16) & 255;
                g += (p >> 8) & 255;
                bl += p & 255;
                double l = Contrast.lum(p);
                if (l < lo) { lo = l; dk = p; }
                if (l > hi) { hi = l; lt = p; }
            }
            b.recycle();
            int avg = 0xFF000000 | ((int) (r / n) << 16) | ((int) (g / n) << 8) | (int) (bl / n);
            boolean nonUniform = (hi + 0.05) / (lo + 0.05) > 1.6;
            return new int[] {avg, nonUniform ? 1 : 0, dk | 0xFF000000, lt | 0xFF000000};
        } catch (Throwable t) {
            return null;
        }
    }

    /** Theme accents (theme preference values 1..40). */
    static int accent(Context c, int theme, boolean dark) {
        switch (theme) {
            case 15: return 0xFF2E4AA8;      // Material You light
            case 16: return 0xFFB7C4FF;      // Material You dark
            case 17: return 0xFF7FE0D5;      // AMOLED
            case 18: return 0xFF007AFF;      // iOS
            case 19: return 0xFF60A5FA;      // navy
            case 20: return 0xFFC2416A;      // rose
            case 21: return sys(c, "system_accent1_200", 0xFFC4C0FF);
            case 22: return sys(c, "system_accent1_600", 0xFF5B57A8);
            case 23: return 0xFF0B57D0;      // Google light
            case 24: return 0xFFA8C7FA;      // Google dark
            case 25: return 0xFF52DACB;      // firouzeh
            case 26: return 0xFFA05E00;      // saffron
            case 27: return 0xFF9DB1FF;      // lapis
            case 28: return 0xFFC4B5FD;      // violet night
            case 29: return 0xFF0F7A55;      // mint
            case 30: return 0xFFC2462A;      // coral
            case 31: return 0xFF8AB4F8;      // graphite
            case 32: return 0xFF1A73E8;      // paper
            case 33: return 0xFFF0C062;      // Persian night
            case 34: return 0xFF6E5AD6;      // lavender
            case 35: return 0xFFD6336C;      // cute pink
            case 36: return 0xFFC0582C;      // peach
            case 37: return 0xFF7C4DFF;      // candy
            case 38: return 0xFFC2255C;      // strawberry milk
            case 39: return 0xFF2F6FD6;      // baby blue
            case 40: return 0xFFFF8FB8;      // night pink
            default: return dark ? 0xFF9DB1FF : 0xFF2E4AA8;
        }
    }

    private static int sys(Context c, String name, int def) {
        if (android.os.Build.VERSION.SDK_INT < 31) return def;
        try {
            int id = c.getResources().getIdentifier(name, "color", "android");
            return id == 0 ? def : c.getResources().getColor(id);
        } catch (Throwable t) {
            return def;
        }
    }

    // ------------------------------------------------------------------ small helpers for panels
    public android.graphics.drawable.Drawable card(Context c, float radiusDp) {
        return Ui.ripple(Ui.round(surfaceVariant, Ui.dp(c, radiusDp)), ripple);
    }

    public android.graphics.drawable.Drawable clear(Context c, float radiusDp) {
        return Ui.ripple(Ui.round(0x00000000, Ui.dp(c, radiusDp)), ripple);
    }

    /** A filled accent button / selected chip. */
    public android.graphics.drawable.Drawable filled(Context c, float radiusDp) {
        return Ui.ripple(Ui.round(primary, Ui.dp(c, radiusDp)), Contrast.alpha(onPrimary, 0x33));
    }

    /** Radio buttons / check boxes: readable label and visible mark. */
    public void choice(android.widget.CompoundButton b) {
        b.setTextColor(onSurface);
        if (android.os.Build.VERSION.SDK_INT >= 21) {
            b.setButtonTintList(new android.content.res.ColorStateList(
                    new int[][] {{android.R.attr.state_checked}, {}}, new int[] {primary, outline}));
        }
    }
}
