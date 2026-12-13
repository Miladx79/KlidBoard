package com.milad.klidboard.modern;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.inputmethodservice.Keyboard;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

/**
 * Keeps the surfaces drawn by the original (smali) code readable: key labels and key icons, the key
 * preview bubble, the smart bar over theme pictures / user photos / gradients, and legacy popups.
 * Everything is measured against the real pixels behind it and only failing pairs are changed.
 */
public final class ThemeGuard {
    private ThemeGuard() {}

    /** Called whenever the keyboard is shown or re-themed. */
    public static void onKeyboard(View kb) {
        try {
            guardKeys(kb);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ keys
    /** Renders d over the keyboard background colours and returns the colour in the label area. */
    private static int[] keyBgs(View kb, Drawable d, int[] bases) {
        int[] out = new int[bases.length];
        if (d == null) {
            System.arraycopy(bases, 0, out, 0, bases.length);
            return out;
        }
        int w = 60, h = 80;
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        android.graphics.Rect old = new android.graphics.Rect(d.getBounds());
        int[] state = d.getState();
        for (int i = 0; i < bases.length; i++) {
            c.drawColor(bases[i], PorterDuff.Mode.SRC);
            d.setState(new int[0]);
            d.setBounds(0, 0, w, h);
            d.draw(c);
            long r = 0, g = 0, bl = 0;
            int n = 0;
            for (int y = h * 3 / 10; y < h * 7 / 10; y++) for (int x = w * 3 / 10; x < w * 7 / 10; x++) {
                int p = b.getPixel(x, y);
                r += (p >> 16) & 255; g += (p >> 8) & 255; bl += p & 255; n++;
            }
            out[i] = 0xFF000000 | (int) (r / n) << 16 | (int) (g / n) << 8 | (int) (bl / n);
        }
        d.setState(state);
        d.setBounds(old);
        b.recycle();
        return out;
    }

    /** The backgrounds of the keyboard view and its parents, drawn outermost first. */
    static Drawable behind(View kb) {
        final java.util.List<Drawable> layers = new java.util.ArrayList<Drawable>();
        View v = kb;
        for (int i = 0; i < 6 && v != null; i++) {
            Drawable d = v.getBackground();
            if (d != null) layers.add(0, d);
            if (d != null && Palette.opaque(d)) break;
            v = v.getParent() instanceof View ? (View) v.getParent() : null;
        }
        if (layers.isEmpty()) return null;
        if (layers.size() == 1) return layers.get(0);
        return new Drawable() {
            @Override public void draw(Canvas c) {
                android.graphics.Rect r = getBounds();
                for (Drawable d : layers) {
                    android.graphics.Rect old = new android.graphics.Rect(d.getBounds());
                    d.setBounds(r);
                    d.draw(c);
                    d.setBounds(old);
                }
            }
            @Override public void setAlpha(int a) {}
            @Override public void setColorFilter(android.graphics.ColorFilter f) {}
            @Override public int getOpacity() { return android.graphics.PixelFormat.TRANSLUCENT; }
        };
    }

    static void guardKeys(View kb) {
        if (kb == null || !ContrastProbe.isKeyboardView(kb)) return;
        Palette pal = Palette.of(kb.getContext(), kb);
        // 3.12: a custom background colour / photo can sit on a parent of the keyboard view (the keyboard's own
        // background is then transparent): measure every layer behind the keys, not the keyboard alone
        int[] st = Palette.sample(behind(kb), kb.getWidth(), kb.getHeight());
        int[] bases = st == null ? new int[] {pal.surface} : st[1] == 0 ? new int[] {st[0]} : new int[] {st[0], st[2], st[3]};
        Drawable normal = (Drawable) ContrastProbe.get(kb, "az");
        Drawable func = (Drawable) ContrastProbe.get(kb, "aN");
        int[] a = keyBgs(kb, normal, bases), b = keyBgs(kb, func, bases);
        int[] all = new int[a.length + b.length];
        System.arraycopy(a, 0, all, 0, a.length);
        System.arraycopy(b, 0, all, a.length, b.length);
        int g = ContrastProbe.keyTextColor(kb);
        int ng = Palette.all(g | 0xFF000000, Contrast.TEXT, all);
        if (ng != (g | 0xFF000000) && (g >>> 24) != 0) {
            ContrastProbe.set(kb, "g", ng);
            ContrastProbe.redraw(kb);
        }
        // key icons (shift, delete, enter, space…): tint the monochrome ones that would be hard to see
        Keyboard k = ContrastProbe.keyboard(kb);
        if (k != null) {
            for (Keyboard.Key key : k.getKeys()) {
                if (key.icon == null) continue;
                int ic = dominant(key.icon);
                if (ic == 0) continue;
                boolean bad = false;
                for (int bg : all) if (Contrast.ratio(ic, bg) < Contrast.ICON) bad = true;
                if (bad && monochrome(key.icon)) {
                    key.icon = key.icon.mutate();
                    key.icon.setColorFilter(Palette.all(ng, Contrast.ICON, all), PorterDuff.Mode.SRC_IN);
                }
            }
            ContrastProbe.redraw(kb);
        }
        // key preview bubble
        Object pv = ContrastProbe.get(kb, "k");
        if (pv instanceof TextView) {
            TextView t = (TextView) pv;
            View box = t.getParent() instanceof View && ((View) t.getParent()).getBackground() != null ? (View) t.getParent() : t;
            int[] ps = Palette.sample(box.getBackground(), 60, 80);
            int pbg = ps == null ? pal.surface : ps[0];
            int cur = t.getCurrentTextColor();
            int fixed = Palette.all(cur, Contrast.TEXT, pbg);
            if (fixed != cur) t.setTextColor(fixed);
        }
    }

    private static int[] pixels(Drawable d) {
        int w = Math.max(8, Math.min(64, d.getIntrinsicWidth() > 0 ? d.getIntrinsicWidth() : 32));
        int h = Math.max(8, Math.min(64, d.getIntrinsicHeight() > 0 ? d.getIntrinsicHeight() : 32));
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        android.graphics.Rect old = new android.graphics.Rect(d.getBounds());
        d.setBounds(0, 0, w, h);
        d.draw(c);
        d.setBounds(old);
        int[] px = new int[w * h];
        b.getPixels(px, 0, w, 0, 0, w, h);
        b.recycle();
        return px;
    }

    /** Average colour of the opaque pixels of an icon, 0 when it has none. */
    static int dominant(Drawable d) {
        try {
            long r = 0, g = 0, bl = 0;
            int n = 0;
            for (int p : pixels(d)) {
                if ((p >>> 24) < 160) continue;
                r += (p >> 16) & 255; g += (p >> 8) & 255; bl += p & 255; n++;
            }
            return n == 0 ? 0 : 0xFF000000 | (int) (r / n) << 16 | (int) (g / n) << 8 | (int) (bl / n);
        } catch (Throwable t) {
            return 0;
        }
    }

    /** True when the icon's opaque pixels are (almost) one colour – safe to tint. */
    static boolean monochrome(Drawable d) {
        try {
            int base = dominant(d);
            for (int p : pixels(d)) {
                if ((p >>> 24) < 160) continue;
                if (Math.abs(Contrast.lum(p) - Contrast.lum(base)) > 0.12) return false;
            }
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    // ------------------------------------------------------------------ smart bar
    private static final int SCRIM_TAG = 0x7f7e0101;

    /** Foreground for the smart bar; adds a scrim over photo / gradient backgrounds when needed. */
    static int barForeground(View bar) {
        Palette pal = Palette.get(bar.getContext());
        Drawable bg = bar.getBackground();
        if (bg instanceof LayerDrawable && bar.getTag(SCRIM_TAG) != null) bg = ((LayerDrawable) bg).getDrawable(0);
        int[] st = Palette.sample(bg, bar.getWidth() > 0 ? bar.getWidth() : 1080, bar.getHeight() > 0 ? bar.getHeight() : 120);
        if (st == null) return Palette.all(pal.onSurface, Contrast.TEXT, pal.surface);
        if (st[1] == 0) return Palette.all(pal.onSurface, Contrast.TEXT, st[0]);
        int[] alphas = {0x00, 0x8C, 0xB3, 0xD0, 0xEB};
        for (int a : alphas) {
            int lo = Contrast.over(Contrast.alpha(st[0], a), st[2]), hi = Contrast.over(Contrast.alpha(st[0], a), st[3]);
            int fg = Palette.all(Contrast.best(st[0]), Contrast.TEXT, lo, hi, Contrast.over(Contrast.alpha(st[0], a), st[0]));
            if (Contrast.ratio(fg, lo) >= Contrast.TEXT && Contrast.ratio(fg, hi) >= Contrast.TEXT) {
                if (a > 0) {
                    LayerDrawable ld = new LayerDrawable(new Drawable[] {bg, new ColorDrawable(Contrast.alpha(st[0], a))});
                    bar.setBackground(ld);
                    bar.setTag(SCRIM_TAG, a);
                } else if (bar.getTag(SCRIM_TAG) != null) {
                    bar.setBackground(bg);
                    bar.setTag(SCRIM_TAG, null);
                }
                return fg;
            }
        }
        return Contrast.best(st[0]);
    }

    /** Suggestions and buttons of the smart bar get one readable foreground. */
    public static void styleBar(View bar) {
        if (bar == null) return;
        try {
            int fg = barForeground(bar);
            paintBar(bar, fg, IconPack.pack(bar.getContext()));
        } catch (Throwable ignored) {
        }
    }

    private static void paintBar(View v, int fg, String pack) {
        if (v.getTag() != null && "km_tools_panel".equals(v.getTag())) return;
        if (v instanceof TextView) {
            if (v.getBackground() == null) ((TextView) v).setTextColor(fg);
            return;
        }
        if (v instanceof ImageView) {
            ImageView iv = (ImageView) v;
            Drawable d = iv.getDrawable();
            if (d == null) return;
            boolean chip = d instanceof LayerDrawable; // colourful icon packs carry their own chip
            if (!chip) iv.setColorFilter(fg, PorterDuff.Mode.SRC_IN);
            return;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) paintBar(g.getChildAt(i), fg, pack);
        }
    }

    // ------------------------------------------------------------------ legacy popups
    /** Measures a legacy popup and fixes only the pairs below WCAG AA. */
    public static void repair(View root) {
        if (root == null || root.getWidth() <= 0) return;
        try {
            // A few rounds: the measured contrast of anti-aliased glyphs is a bit below the nominal colour pair,
            // so a colour that reaches the threshold on paper can still measure short – push it by that gap.
            for (int round = 0; round < 3; round++) {
                List<ContrastProbe.Item> items = ContrastProbe.measure(root, null);
                boolean keys = false, any = false;
                for (ContrastProbe.Item it : items) {
                    if (it.pass) continue;
                    any = true;
                    if ("key".equals(it.kind) || "keyicon".equals(it.kind)) {
                        keys = true;
                        continue;
                    }
                    double gap = 1.0 + 0.04 * (round + 1);
                    if (("text".equals(it.kind) || "hint".equals(it.kind)) && it.view instanceof TextView) {
                        TextView t = (TextView) it.view;
                        boolean hint = "hint".equals(it.kind);
                        int cur = (hint ? t.getCurrentHintTextColor() : t.getCurrentTextColor()) | 0xFF000000;
                        double nominal = Contrast.ratio(cur, it.bg);
                        if (it.ratio > 1.05 && nominal > it.ratio) gap *= nominal / it.ratio;
                        int fixed = Contrast.ensure(cur, it.bg, Math.min(20.0, it.min * gap));
                        if (fixed == cur) fixed = Contrast.ensure(cur, it.bg, Math.min(20.0, Math.max(nominal, it.min) * 1.15));
                        if (hint) t.setHintTextColor(fixed);
                        else t.setTextColor(fixed);
                    } else if ("icon".equals(it.kind) && it.view instanceof ImageView) {
                        int col = Contrast.ensure(it.fg, it.bg, Math.min(20.0, Contrast.ICON * gap));
                        Drawable d = ((ImageView) it.view).getDrawable();
                        if (ContrastProbe.chipIcon(d)) {
                            // tint only the glyph, keep the chip (a whole-view filter would paint the chip too)
                            LayerDrawable ld = (LayerDrawable) d;
                            for (int i = 1; i < ld.getNumberOfLayers(); i++) ld.getDrawable(i).setColorFilter(col, PorterDuff.Mode.SRC_IN);
                            it.view.invalidate();
                        } else {
                            ((ImageView) it.view).setColorFilter(col, PorterDuff.Mode.SRC_IN);
                        }
                    } else if ("bar".equals(it.kind) && it.view instanceof android.widget.AbsSeekBar && android.os.Build.VERSION.SDK_INT >= 21) {
                        android.widget.AbsSeekBar b = (android.widget.AbsSeekBar) it.view;
                        int c = Contrast.ensure(it.fg, it.bg, Math.min(20.0, Contrast.ICON * gap));
                        b.setProgressTintList(android.content.res.ColorStateList.valueOf(c));
                        b.setThumbTintList(android.content.res.ColorStateList.valueOf(c));
                        b.setProgressBackgroundTintList(android.content.res.ColorStateList.valueOf(Contrast.alpha(c, 0x66)));
                    } else if ("mark".equals(it.kind) && it.view instanceof CompoundButton && android.os.Build.VERSION.SDK_INT >= 21) {
                        ((CompoundButton) it.view).setButtonTintList(android.content.res.ColorStateList.valueOf(Contrast.ensure(it.fg, it.bg, Math.min(20.0, Contrast.ICON * gap))));
                    }
                }
                if (keys) {
                    java.util.ArrayList<View> kbs = new java.util.ArrayList<View>();
                    ContrastProbe.findKeyboards(root, root, kbs);
                    for (View kb : kbs) guardKeys(kb);
                }
                if (!any || keys) break;
            }
        } catch (Throwable ignored) {
        }
    }

    /** Popups are measured once they are laid out. */
    public static void repairLater(final View root) {
        if (root == null) return;
        root.post(new Runnable() {
            @Override public void run() {
                repair(root);
            }
        });
    }

    // ------------------------------------------------------------------ settings screens and dialogs
    private static final java.util.Map<View, Boolean> WATCHED = java.util.Collections.synchronizedMap(new java.util.WeakHashMap<View, Boolean>());
    private static final long DELAY = 350;

    /**
     * Keeps a settings screen or dialog readable for as long as it is shown: after it is laid out, after its
     * content changes and after scrolling stops it is measured with {@link ContrastProbe} and only the pairs
     * below WCAG AA are changed (same as legacy popups). The old smali screens hard-code white or black text
     * that ends up on the wrong background in dark mode; this covers every one of them without touching the
     * screens that are already fine.
     */
    public static void watchScreen(final View decor) {
        if (decor == null || WATCHED.containsKey(decor)) return;
        WATCHED.put(decor, Boolean.TRUE);
        final Runnable[] run = new Runnable[1];
        final String[] last = new String[1];
        run[0] = new Runnable() {
            @Override public void run() {
                try {
                    if (decor.getWindowToken() == null || decor.getWidth() <= 0) return;
                    String sig = signature(decor);
                    if (sig.equals(last[0])) return;
                    repair(decor);
                    last[0] = signature(decor);
                } catch (Throwable ignored) {
                }
            }
        };
        final android.view.ViewTreeObserver.OnGlobalLayoutListener gl = new android.view.ViewTreeObserver.OnGlobalLayoutListener() {
            @Override public void onGlobalLayout() {
                decor.removeCallbacks(run[0]);
                decor.postDelayed(run[0], DELAY);
            }
        };
        final android.view.ViewTreeObserver.OnScrollChangedListener sl = new android.view.ViewTreeObserver.OnScrollChangedListener() {
            @Override public void onScrollChanged() {
                decor.removeCallbacks(run[0]);
                decor.postDelayed(run[0], DELAY);
            }
        };
        try {
            decor.getViewTreeObserver().addOnGlobalLayoutListener(gl);
            decor.getViewTreeObserver().addOnScrollChangedListener(sl);
            // A dialog (also one the original code builds itself) takes the focus from the screen under it.
            decor.getViewTreeObserver().addOnWindowFocusChangeListener(new android.view.ViewTreeObserver.OnWindowFocusChangeListener() {
                @Override public void onWindowFocusChanged(boolean hasFocus) {
                    if (hasFocus) return;
                    decor.postDelayed(new Runnable() {
                        @Override public void run() {
                            watchDialogs();
                        }
                    }, 120);
                }
            });
        } catch (Throwable ignored) {
        }
        decor.postDelayed(run[0], DELAY);
    }

    /** What is visible and in which colours – a screen is only re-measured when this changes. */
    static String signature(View root) {
        StringBuilder sb = new StringBuilder();
        sig(root, sb, new android.graphics.Rect());
        return sb.length() + ":" + sb.toString().hashCode();
    }

    private static void sig(View v, StringBuilder sb, android.graphics.Rect r) {
        if (v.getVisibility() != View.VISIBLE) return;
        if (v instanceof TextView) {
            if (!v.getGlobalVisibleRect(r)) return;
            TextView t = (TextView) v;
            sb.append(t.getText()).append('|').append(t.getHint()).append('|').append(t.getCurrentTextColor())
                    .append('|').append(r.top).append(',').append(r.left).append(';');
        } else if (v instanceof ImageView) {
            if (!v.getGlobalVisibleRect(r)) return;
            sb.append('i').append(System.identityHashCode(((ImageView) v).getDrawable())).append(',').append(r.top).append(';');
        } else if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) sig(g.getChildAt(i), sb, r);
        }
    }

    /** Every application-level window of this process that is not watched yet (dialogs). Never the IME window. */
    @SuppressWarnings("unchecked")
    static void watchDialogs() {
        try {
            Class<?> c = Class.forName("android.view.WindowManagerGlobal");
            Object g = c.getMethod("getInstance").invoke(null);
            java.lang.reflect.Field f = c.getDeclaredField("mViews");
            f.setAccessible(true);
            Object list = f.get(g);
            if (!(list instanceof List)) return;
            Object[] roots;
            synchronized (list) {
                roots = ((List<Object>) list).toArray();
            }
            for (Object o : roots) {
                if (!(o instanceof View)) continue;
                View v = (View) o;
                if (WATCHED.containsKey(v)) continue;
                ViewGroup.LayoutParams lp = v.getLayoutParams();
                if (!(lp instanceof android.view.WindowManager.LayoutParams)) continue;
                int type = ((android.view.WindowManager.LayoutParams) lp).type;
                if (type != android.view.WindowManager.LayoutParams.TYPE_APPLICATION) continue;
                watchScreen(v);
            }
        } catch (Throwable ignored) {
        }
    }
}
