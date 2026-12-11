package com.milad.klidboard.modern;

/**
 * WCAG 2.x contrast math. Every foreground colour Klid Board puts on screen goes through {@link #ensure}
 * (text) or {@link #ensureIcon} (icons, outlines), so no theme, custom colour, gradient or photo can
 * produce an unreadable pair.
 */
public final class Contrast {
    private Contrast() {}

    /** Body text: WCAG AA. */
    public static final double TEXT = 4.5;
    /** Icons, outlines, large text: WCAG AA for non-text / large text. */
    public static final double ICON = 3.0;

    public static final int NEAR_BLACK = 0xFF15171E, NEAR_WHITE = 0xFFF6F7FB;

    private static double lin(int c8) {
        double c = c8 / 255.0;
        return c <= 0.03928 ? c / 12.92 : Math.pow((c + 0.055) / 1.055, 2.4);
    }

    /** Relative luminance of an opaque colour (alpha ignored). */
    public static double lum(int c) {
        return 0.2126 * lin((c >> 16) & 255) + 0.7152 * lin((c >> 8) & 255) + 0.0722 * lin(c & 255);
    }

    /** {@code top} drawn over {@code bottom} (bottom treated as opaque). */
    public static int over(int top, int bottom) {
        int a = (top >>> 24) & 255;
        if (a == 255) return top;
        if (a == 0) return bottom | 0xFF000000;
        float t = a / 255f;
        int r = (int) (((top >> 16) & 255) * t + ((bottom >> 16) & 255) * (1 - t) + 0.5f);
        int g = (int) (((top >> 8) & 255) * t + ((bottom >> 8) & 255) * (1 - t) + 0.5f);
        int b = (int) ((top & 255) * t + (bottom & 255) * (1 - t) + 0.5f);
        return 0xFF000000 | (r << 16) | (g << 8) | b;
    }

    /** Contrast ratio 1..21 of {@code fg} (may be translucent) drawn on {@code bg}. */
    public static double ratio(int fg, int bg) {
        bg |= 0xFF000000;
        double a = lum(over(fg, bg)), b = lum(bg);
        return (Math.max(a, b) + 0.05) / (Math.min(a, b) + 0.05);
    }

    public static boolean isDark(int bg) {
        // Dark when white text reads better than black text.
        return ratio(0xFFFFFFFF, bg) >= ratio(0xFF000000, bg);
    }

    /** Near-black or near-white, whichever reads better on {@code bg}. */
    public static int best(int bg) {
        boolean white = ratio(0xFFFFFFFF, bg) >= ratio(0xFF000000, bg);
        int near = white ? NEAR_WHITE : NEAR_BLACK;
        if (ratio(near, bg) >= TEXT) return near;
        return white ? 0xFFFFFFFF : 0xFF000000;
    }

    public static int mix(int a, int b, float t) {
        int r = (int) (((a >> 16) & 255) * (1 - t) + ((b >> 16) & 255) * t + 0.5f);
        int g = (int) (((a >> 8) & 255) * (1 - t) + ((b >> 8) & 255) * t + 0.5f);
        int bl = (int) ((a & 255) * (1 - t) + (b & 255) * t + 0.5f);
        return 0xFF000000 | (r << 16) | (g << 8) | bl;
    }

    /**
     * Returns {@code fg} unchanged when it already reaches {@code min} on {@code bg}; otherwise moves it
     * towards black or white (keeping its hue as long as possible) until it does. Falls back to the
     * better of near-black / near-white, which always reaches 4.5:1 on any background with at least one of them.
     */
    public static int ensure(int fg, int bg, double min) {
        bg |= 0xFF000000;
        int solid = over(fg, bg);
        if (ratio(solid, bg) >= min) return fg;
        int target = ratio(0xFFFFFFFF, bg) >= ratio(0xFF000000, bg) ? 0xFFFFFFFF : 0xFF000000;
        for (int i = 1; i <= 20; i++) {
            int c = mix(solid, target, i / 20f);
            if (ratio(c, bg) >= min) return c;
        }
        return target;
    }

    public static int ensureText(int fg, int bg) {
        return ensure(fg, bg, TEXT);
    }

    public static int ensureIcon(int fg, int bg) {
        return ensure(fg, bg, ICON);
    }

    /**
     * Darkens/lightens a container colour (a coloured pill, squircle, accent button) until {@code fg}
     * reaches {@code min} on it, keeping its hue. Used where the label colour is fixed (white glyphs).
     */
    public static int ensureContainer(int container, int fg, double min) {
        container |= 0xFF000000;
        if (ratio(fg, container) >= min) return container;
        int target = lum(over(fg, container)) > 0.5 ? 0xFF000000 : 0xFFFFFFFF;
        for (int i = 1; i <= 20; i++) {
            int c = mix(container, target, i / 20f);
            if (ratio(fg, c) >= min) return c;
        }
        return target;
    }

    public static int alpha(int c, int a) {
        return (c & 0x00FFFFFF) | (a << 24);
    }

    public static String hex(int c) {
        return String.format("#%08X", c);
    }
}
