package com.milad.klidboard.modern;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.Keyboard;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Measures what the user actually sees: renders a view tree twice – as is, and with every foreground
 * (text, hint, icon, radio mark, key label, key icon) made transparent – and compares the two pictures
 * inside each element's bounds. Pixels that change are the foreground, the same pixels in the second
 * picture are whatever is really behind it (flat colour, card, gradient, photo, translucent key…), so
 * the WCAG ratio is measured on real pixels instead of guessed from view properties.
 * Used by the CI audit (TestHook) and by {@link ThemeGuard#repair} for legacy popups.
 */
final class ContrastProbe {
    private ContrastProbe() {}

    static final class Item {
        View view;
        String kind;    // text | hint | icon | mark | key | keyicon
        String label;
        int fg, bg;     // representative colours (opaque) of the core pixels / what is behind them
        double ratio, min;
        int x, y, w, h; // in root coordinates
        boolean pass;
        String note = "";
    }

    // ------------------------------------------------------------------ candidates
    private static final class Cand {
        View v;
        String kind;
        String label;
        Rect r = new Rect();
        double min;
        // saved state
        ColorStateList tc, hc, lc;
        int alpha;
        Drawable[] comp;
        int[] compAlpha;
        Drawable btn;
        int btnAlpha;
        boolean cursor;
    }

    static boolean emojiOnly(CharSequence s) {
        boolean any = false;
        for (int i = 0; i < s.length(); ) {
            int cp = Character.codePointAt(s, i);
            i += Character.charCount(cp);
            if (Character.isWhitespace(cp)) continue;
            boolean emoji = cp >= 0x1F000 || (cp >= 0x2600 && cp <= 0x27BF) || (cp >= 0x2300 && cp <= 0x23FF) || (cp >= 0x2B00 && cp <= 0x2BFF)
                    || cp == 0xFE0F || cp == 0x200D || cp == 0x20E3 || (cp >= 0xE0020 && cp <= 0xE007F) || cp == 0x00A9 || cp == 0x00AE
                    || cp == 0x2122 || (cp >= 0x2190 && cp <= 0x21FF && i < s.length() && s.charAt(i) == 0xFE0F);
            if (!emoji) return false;
            any = true;
        }
        return any;
    }

    private static boolean visibleChain(View v, View root) {
        View p = v;
        while (p != null) {
            if (p.getVisibility() != View.VISIBLE || p.getAlpha() < 0.05f) return false;
            if (p == root) return true;
            p = p.getParent() instanceof View ? (View) p.getParent() : null;
        }
        return true;
    }

    /** Bounds of v in root coordinates, clipped by every ancestor. False when nothing is visible. */
    private static boolean bounds(View v, View root, Rect out) {
        out.set(0, 0, v.getWidth(), v.getHeight());
        View c = v;
        while (c != root) {
            if (!(c.getParent() instanceof View)) return false;
            View p = (View) c.getParent();
            out.offset(c.getLeft() + (int) c.getTranslationX() - p.getScrollX(), c.getTop() + (int) c.getTranslationY() - p.getScrollY());
            if (!out.intersect(0, 0, p.getWidth(), p.getHeight())) return false;
            c = p;
        }
        return out.width() > 1 && out.height() > 1;
    }

    /** Height (px) of the part of t's text box (between its total paddings) that is inside the clipped bounds. */
    private static int visibleText(TextView t, View root, Rect clipped) {
        int top = 0;
        View c = t;
        while (c != root) {
            if (!(c.getParent() instanceof View)) return clipped.height();
            View p = (View) c.getParent();
            top += c.getTop() + (int) c.getTranslationY() - p.getScrollY();
            c = p;
        }
        int textTop = top + t.getTotalPaddingTop();
        int textH = t.getLayout() != null ? Math.min(t.getLayout().getHeight(), t.getHeight() - t.getTotalPaddingTop() - t.getTotalPaddingBottom())
                : t.getHeight() - t.getTotalPaddingTop() - t.getTotalPaddingBottom();
        if (textH <= 0) return clipped.height();
        return Math.max(0, Math.min(clipped.bottom, textTop + textH) - Math.max(clipped.top, textTop));
    }

    static boolean isKeyboardView(View v) {
        Class<?> c = v.getClass();
        while (c != null) {
            if ("com.milad.klidboard.view.d".equals(c.getName())) return true;
            c = c.getSuperclass();
        }
        return false;
    }

    private static void collect(View v, View root, List<Cand> out, float density) {
        if (v.getVisibility() != View.VISIBLE || v.getAlpha() < 0.05f) return;
        if (v instanceof TextView) {
            TextView t = (TextView) v;
            CharSequence s = t.getText();
            boolean hint = false;
            if ((s == null || s.toString().trim().length() == 0) && t.getHint() != null && t.getHint().toString().trim().length() > 0) {
                s = t.getHint();
                hint = true;
            }
            if (s != null && s.toString().trim().length() > 0 && !emojiOnly(s)) {
                Cand c = new Cand();
                c.v = v;
                c.kind = hint ? "hint" : "text";
                c.label = s.toString().replace('\n', ' ');
                if (c.label.length() > 40) c.label = c.label.substring(0, 40);
                float dpSize = t.getTextSize() / density;
                boolean bold = t.getTypeface() != null && t.getTypeface().isBold();
                c.min = (dpSize >= 24 || (bold && dpSize >= 18.5f)) ? Contrast.ICON : Contrast.TEXT;
                if (!t.isEnabled()) c.min = 0;
                // a line scrolled half out of the window is read after scrolling, not where it is cut
                // (3.6.1: judged on the text's own line box, not the view – a tall row cut at the edge of a
                // scrolling list keeps 30px of its view but only the tops of its letters)
                if (bounds(v, root, c.r) && visibleText(t, root, c.r) >= Math.min(v.getHeight(), t.getLineHeight()) * 0.6f) out.add(c);
            }
            if (v instanceof CompoundButton && android.os.Build.VERSION.SDK_INT >= 23 && ((CompoundButton) v).getButtonDrawable() != null) {
                Cand c = new Cand();
                c.v = v;
                c.kind = "mark";
                c.label = "mark:" + (s == null ? "" : s.toString());
                c.min = v.isEnabled() ? Contrast.ICON : 0;
                Drawable b = ((CompoundButton) v).getButtonDrawable();
                Rect br = new Rect(b.getBounds());
                if (bounds(v, root, c.r)) {
                    // restrict to the mark itself
                    Rect whole = new Rect(c.r);
                    int left = whole.left + br.left, top = whole.top + br.top;
                    c.r.set(left, top, left + Math.max(1, br.width()), top + Math.max(1, br.height()));
                    if (c.r.intersect(whole)) out.add(c);
                }
            }
            return;
        }
        if (v instanceof android.widget.AbsSeekBar && android.os.Build.VERSION.SDK_INT >= 21) {
            Cand c = new Cand();
            c.v = v;
            c.kind = "bar";
            c.label = "bar:" + name(v);
            c.min = v.isEnabled() ? Contrast.ICON : 0;
            if (bounds(v, root, c.r)) out.add(c);
            return;
        }
        if (v instanceof ImageView) {
            ImageView iv = (ImageView) v;
            Drawable d = iv.getDrawable();
            if ("km_badge".equals(v.getTag())) return; // brand logo (bank / card / coin): full colour on purpose
            if (d != null && v.getWidth() <= 80 * density && v.getHeight() <= 80 * density && v.getWidth() > 2 && !picture(d)) {
                Cand c = new Cand();
                c.v = v;
                c.kind = "icon";
                c.label = v.getContentDescription() != null ? "icon:" + v.getContentDescription() : "icon:" + name(v);
                c.min = v.isEnabled() ? Contrast.ICON : 0;
                if (bounds(v, root, c.r)) out.add(c);
            }
            return;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) collect(g.getChildAt(i), root, out, density);
        }
    }

    static String name(View v) {
        try {
            if (v.getId() != View.NO_ID) return v.getResources().getResourceEntryName(v.getId());
        } catch (Throwable ignored) {
        }
        Object tag = v.getTag();
        return tag instanceof String ? (String) tag : v.getClass().getSimpleName();
    }

    private static void hide(Cand c) {
        if ("bar".equals(c.kind)) {
            c.alpha = Math.round(c.v.getAlpha() * 1000);
            c.v.setAlpha(0f);
            return;
        }
        View v = c.v;
        if ("text".equals(c.kind) || "hint".equals(c.kind)) {
            TextView t = (TextView) v;
            c.tc = t.getTextColors();
            c.hc = t.getHintTextColors();
            c.lc = t.getLinkTextColors();
            t.setTextColor(0);
            t.setHintTextColor(0);
            t.setLinkTextColor(0);
            Drawable[] cd = t.getCompoundDrawables();
            c.comp = cd;
            c.compAlpha = new int[cd.length];
            for (int i = 0; i < cd.length; i++) if (cd[i] != null) {
                c.compAlpha[i] = android.os.Build.VERSION.SDK_INT >= 19 ? cd[i].getAlpha() : 255;
                cd[i].setAlpha(0);
            }
            if (v instanceof EditText) {
                c.cursor = ((EditText) v).isCursorVisible();
                ((EditText) v).setCursorVisible(false);
            }
        } else if ("mark".equals(c.kind)) {
            Drawable b = ((CompoundButton) v).getButtonDrawable();
            c.btn = b;
            c.btnAlpha = b.getAlpha();
            b.setAlpha(0);
        } else if ("icon".equals(c.kind)) {
            Drawable d = ((ImageView) v).getDrawable();
            if (chipIcon(d)) {
                // colourful icon packs: the glyph is read against its own chip, so only the glyph layers go
                android.graphics.drawable.LayerDrawable ld = (android.graphics.drawable.LayerDrawable) d;
                c.comp = new Drawable[ld.getNumberOfLayers()];
                c.compAlpha = new int[c.comp.length];
                for (int i = 1; i < c.comp.length; i++) {
                    c.comp[i] = ld.getDrawable(i);
                    c.compAlpha[i] = c.comp[i].getAlpha();
                    c.comp[i].setAlpha(0);
                }
                v.invalidate();
                return;
            }
            c.alpha = ((ImageView) v).getImageAlpha();
            ((ImageView) v).setImageAlpha(0);
        }
    }

    /** An icon-pack chip: layer 0 is the chip, the rest is the glyph drawn on it. */
    static boolean chipIcon(Drawable d) {
        return d instanceof android.graphics.drawable.LayerDrawable && ((android.graphics.drawable.LayerDrawable) d).getNumberOfLayers() > 1
                && android.os.Build.VERSION.SDK_INT >= 19;
    }

    private static void restore(Cand c) {
        View v = c.v;
        if ("bar".equals(c.kind)) {
            v.setAlpha(c.alpha / 1000f);
            return;
        }
        if ("text".equals(c.kind) || "hint".equals(c.kind)) {
            TextView t = (TextView) v;
            if (c.tc != null) t.setTextColor(c.tc);
            if (c.hc != null) t.setHintTextColor(c.hc);
            if (c.lc != null) t.setLinkTextColor(c.lc);
            if (c.comp != null) for (int i = 0; i < c.comp.length; i++) if (c.comp[i] != null) c.comp[i].setAlpha(c.compAlpha[i]);
            if (v instanceof EditText) ((EditText) v).setCursorVisible(c.cursor);
        } else if ("mark".equals(c.kind)) {
            c.btn.setAlpha(c.btnAlpha);
        } else if ("icon".equals(c.kind)) {
            if (c.comp != null) {
                for (int i = 1; i < c.comp.length; i++) if (c.comp[i] != null) c.comp[i].setAlpha(c.compAlpha[i]);
                v.invalidate();
                return;
            }
            ((ImageView) v).setImageAlpha(c.alpha);
        }
    }

    static Bitmap render(View root) {
        Bitmap b = Bitmap.createBitmap(Math.max(1, root.getWidth()), Math.max(1, root.getHeight()), Bitmap.Config.ARGB_8888);
        Canvas cv = new Canvas(b);
        cv.drawColor(0xFF000000);
        root.draw(cv);
        return b;
    }

    /** Draws the window behind (when root is transparent) as black – IME windows sit over the app, usually opaque. */
    static List<Item> measure(View root, Bitmap[] keepRendered) {
        List<Item> res = new ArrayList<Item>();
        if (root == null || root.getWidth() <= 0 || root.getHeight() <= 0) return res;
        float density = root.getResources().getDisplayMetrics().density;
        List<Cand> cands = new ArrayList<Cand>();
        collect(root, root, cands, density);
        clipSystemBars(root, cands);
        List<View> keyboards = new ArrayList<View>();
        findKeyboards(root, root, keyboards);
        // a state animation still running (a radio mark just checked, a ripple) would differ between the two
        // renders and be counted as the text's own pixels: settle every drawable first
        try { root.jumpDrawablesToCurrentState(); } catch (Throwable ignored) {}
        Bitmap r1 = render(root);
        // hide every foreground
        for (Cand c : cands) {
            try { hide(c); } catch (Throwable ignored) {}
        }
        List<Object[]> kbState = new ArrayList<Object[]>();
        for (View kb : keyboards) kbState.add(hideKeys(kb));
        Bitmap r0;
        try {
            r0 = render(root);
        } finally {
            for (Cand c : cands) {
                try { restore(c); } catch (Throwable ignored) {}
            }
            for (int i = 0; i < keyboards.size(); i++) restoreKeys(keyboards.get(i), kbState.get(i));
        }
        int w = r1.getWidth(), h = r1.getHeight();
        int[] p1 = new int[w * h], p0 = new int[w * h];
        r1.getPixels(p1, 0, w, 0, 0, w, h);
        r0.getPixels(p0, 0, w, 0, 0, w, h);
        List<Cand> zero = new ArrayList<Cand>();
        for (Cand c : cands) {
            Item it = score(c.v, c.kind, c.label, c.min, c.r, p1, p0, w);
            if (it == null) zero.add(c);
            else res.add(it);
        }
        // Keys of canvas-drawn keyboards
        for (View kb : keyboards) {
            if (!keyboardOnTop(kb)) continue;
            Rect kr = new Rect();
            if (!bounds(kb, root, kr)) continue;
            int[] off = offsets(kb);
            Keyboard k = keyboard(kb);
            if (k == null) continue;
            for (Keyboard.Key key : k.getKeys()) {
                Rect r = new Rect(kr.left + key.x + off[0], kr.top + key.y + off[1], kr.left + key.x + off[0] + key.width, kr.top + key.y + off[1] + key.height);
                if (!r.intersect(kr)) continue;
                boolean icon = key.label == null && key.icon != null;
                String label = key.label != null ? "key:" + key.label : "keyicon:" + (key.codes != null && key.codes.length > 0 ? key.codes[0] : 0);
                if (key.label == null && key.icon == null) continue;
                Item it = score(kb, icon ? "keyicon" : "key", label, icon ? Contrast.ICON : Contrast.TEXT, r, p1, p0, w);
                if (it == null) {
                    it = new Item();
                    it.view = kb; it.kind = icon ? "keyicon" : "key"; it.label = label; it.min = icon ? Contrast.ICON : Contrast.TEXT;
                    it.x = r.left; it.y = r.top; it.w = r.width(); it.h = r.height();
                    it.ratio = 1.0; it.pass = false; it.note = "label invisible";
                    int[] bg = avg(p0, w, r);
                    it.bg = bg[0]; it.fg = bg[0];
                }
                res.add(it);
            }
        }
        // Elements whose content left no trace: either covered by something, or drawn in the background colour.
        if (!zero.isEmpty()) {
            for (Cand c : zero) {
                try { mark(c); } catch (Throwable ignored) {}
            }
            Bitmap r2 = render(root);
            for (Cand c : zero) {
                try { unmark(c); } catch (Throwable ignored) {}
            }
            int[] p2 = new int[w * h];
            r2.getPixels(p2, 0, w, 0, 0, w, h);
            r2.recycle();
            for (Cand c : zero) {
                Item probe = score(c.v, c.kind, c.label, c.min, c.r, p2, p1, w);
                if (probe == null) continue; // covered – the user cannot see it anyway
                Item it = new Item();
                it.view = c.v; it.kind = c.kind; it.label = c.label; it.min = c.min;
                it.x = c.r.left; it.y = c.r.top; it.w = c.r.width(); it.h = c.r.height();
                int[] bg = avg(p1, w, c.r);
                it.bg = bg[0];
                it.fg = c.v instanceof TextView ? ((TextView) c.v).getCurrentTextColor() : bg[0];
                it.ratio = Contrast.ratio(it.fg, it.bg);
                if (it.ratio > 1.2) it.ratio = 1.0;
                it.pass = it.min == 0 || it.ratio >= it.min;
                it.note = "foreground same as background";
                res.add(it);
            }
        }
        if (keepRendered != null) keepRendered[0] = r1;
        else r1.recycle();
        r0.recycle();
        return res;
    }

    private static Item score(View v, String kind, String label, double min, Rect r, int[] p1, int[] p0, int w) {
        int maxD = 0;
        for (int y = r.top; y < r.bottom; y++) {
            int o = y * w;
            for (int x = r.left; x < r.right; x++) {
                int d = diff(p1[o + x], p0[o + x]);
                if (d > maxD) maxD = d;
            }
        }
        if (maxD < 10) return null;
        int thr = Math.max(10, maxD * 6 / 10);
        double[] ratios = new double[Math.min(20000, r.width() * r.height())];
        int n = 0;
        long fr = 0, fg = 0, fb = 0, br = 0, bgc = 0, bb = 0;
        int step = Math.max(1, (int) Math.sqrt((double) r.width() * r.height() / 20000.0));
        // Text mixed with colour emoji: only pixels that are a blend of the text colour and what is behind
        // it belong to the letters (the emoji draws in its own colours and is not what the colour controls).
        int tc = 0;
        boolean blendOnly = false;
        if (v instanceof TextView && ("text".equals(kind) || "hint".equals(kind)) && hasEmoji(label)) {
            TextView t = (TextView) v;
            tc = "hint".equals(kind) ? t.getCurrentHintTextColor() : t.getCurrentTextColor();
            blendOnly = true;
        }
        for (int pass = 0; pass < 2; pass++) {
        n = 0; fr = fg = fb = br = bgc = bb = 0;
        for (int y = r.top; y < r.bottom; y += step) {
            int o = y * w;
            for (int x = r.left; x < r.right; x += step) {
                int a = p1[o + x], b = p0[o + x];
                if (diff(a, b) < thr) continue;
                if (blendOnly && !onBlend(a, b, tc)) continue;
                if (n < ratios.length) ratios[n++] = Contrast.ratio(a | 0xFF000000, b | 0xFF000000);
                fr += (a >> 16) & 255; fg += (a >> 8) & 255; fb += a & 255;
                br += (b >> 16) & 255; bgc += (b >> 8) & 255; bb += b & 255;
            }
        }
        if (n > 0 || !blendOnly) break;
        blendOnly = false;
        }
        if (n == 0) return null;
        Arrays.sort(ratios, 0, n);
        Item it = new Item();
        it.view = v; it.kind = kind; it.label = label; it.min = min;
        it.x = r.left; it.y = r.top; it.w = r.width(); it.h = r.height();
        // Icons / marks / key icons: WCAG 1.4.11 compares the colour of the graphic with what is next to it,
        // so the fully covered pixels count (90th percentile), not the soft edges of a thin stroke.
        boolean graphic = "icon".equals(kind) || "keyicon".equals(kind) || "mark".equals(kind) || "bar".equals(kind);
        // Text: upper quartile of the glyph core, i.e. the colour the letters are really drawn in against what
        // is really behind them (the soft anti-aliased rim of thin letters is left out, as WCAG compares colours).
        it.ratio = graphic ? ratios[Math.min(n - 1, n * 9 / 10)] : ratios[Math.min(n - 1, n * 3 / 4)];
        it.fg = 0xFF000000 | (int) (fr / n) << 16 | (int) (fg / n) << 8 | (int) (fb / n);
        it.bg = 0xFF000000 | (int) (br / n) << 16 | (int) (bgc / n) << 8 | (int) (bb / n);
        it.pass = min == 0 || it.ratio >= min - 0.05;
        if (min == 0) it.note = "disabled";
        return it;
    }

    /** Content under the status / navigation bar scrim is not what the user reads; only the part above/below it counts. */
    private static void clipSystemBars(View root, List<Cand> cands) {
        List<Rect> bars = new ArrayList<Rect>();
        int[] ids = {android.R.id.navigationBarBackground, android.R.id.statusBarBackground};
        for (int id : ids) {
            View b = root.findViewById(id);
            if (b == null || b.getVisibility() != View.VISIBLE || b.getWidth() <= 0 || b.getHeight() <= 0) continue;
            Rect r = new Rect();
            if (bounds(b, root, r)) bars.add(r);
        }
        if (bars.isEmpty()) return;
        java.util.Iterator<Cand> itr = cands.iterator();
        while (itr.hasNext()) {
            Cand c = itr.next();
            if (c.v.getRootView() == c.v) continue;
            boolean drop = false;
            for (Rect b : bars) {
                if (!Rect.intersects(b, c.r)) continue;
                if (b.width() >= b.height()) { // horizontal bar
                    if (b.top <= c.r.top) c.r.top = Math.max(c.r.top, b.bottom); else c.r.bottom = Math.min(c.r.bottom, b.top);
                } else {
                    if (b.left <= c.r.left) c.r.left = Math.max(c.r.left, b.right); else c.r.right = Math.min(c.r.right, b.left);
                }
                if (c.r.width() <= 1 || c.r.height() <= 1) drop = true;
            }
            if (drop) itr.remove();
        }
    }

    /**
     * A picture rather than an icon: a colour emoji, a sticker, a photo thumbnail. More than a quarter of its
     * opaque pixels are neither of its two main colours nor a blend of them (an icon on a coloured chip is two
     * colours and their anti-aliased mix). Pictures carry no foreground colour to check.
     */
    static boolean picture(Drawable d) {
        try {
            int[] px = pixelsOf(d);
            if (px == null) return false;
            java.util.HashMap<Integer, Integer> bins = new java.util.HashMap<Integer, Integer>();
            int opaque = 0;
            for (int p : px) {
                if ((p >>> 24) < 160) continue;
                opaque++;
                int k = ((p >> 20) & 0xF) << 8 | ((p >> 12) & 0xF) << 4 | ((p >> 4) & 0xF);
                Integer c = bins.get(k);
                bins.put(k, c == null ? 1 : c + 1);
            }
            if (opaque < 20) return false;
            int k1 = -1, k2 = -1, n1 = 0, n2 = 0;
            for (java.util.Map.Entry<Integer, Integer> e : bins.entrySet()) {
                int n = e.getValue();
                if (n > n1) { k2 = k1; n2 = n1; k1 = e.getKey(); n1 = n; }
                else if (n > n2) { k2 = e.getKey(); n2 = n; }
            }
            int c1 = binColour(k1), c2 = k2 < 0 ? c1 : binColour(k2);
            int other = 0;
            for (int p : px) {
                if ((p >>> 24) < 160) continue;
                int q = p | 0xFF000000;
                if (diff(q, c1) <= 24 || diff(q, c2) <= 24 || onBlend(q, c1, c2)) continue;
                other++;
            }
            return other * 4 > opaque;
        } catch (Throwable t) {
            return false;
        }
    }

    private static int binColour(int k) {
        return 0xFF000000 | (((k >> 8) & 0xF) * 16 + 8) << 16 | (((k >> 4) & 0xF) * 16 + 8) << 8 | ((k & 0xF) * 16 + 8);
    }

    private static int[] pixelsOf(Drawable d) {
        int w = 48, h = 48;
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas cv = new Canvas(b);
        Rect old = new Rect(d.getBounds());
        d.setBounds(0, 0, w, h);
        d.draw(cv);
        d.setBounds(old);
        int[] px = new int[w * h];
        b.getPixels(px, 0, w, 0, 0, w, h);
        b.recycle();
        return px;
    }

    static boolean hasEmoji(String s) {
        if (s == null) return false;
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            if (cp >= 0x1F000 || (cp >= 0x2600 && cp <= 0x27BF)) return true;
        }
        return false;
    }

    /** True when pixel a lies (within a few levels) on the line from b to the opaque text colour tc. */
    private static boolean onBlend(int a, int b, int tc) {
        int c = over(tc, b);
        double dr = ((c >> 16) & 255) - ((b >> 16) & 255), dg = ((c >> 8) & 255) - ((b >> 8) & 255), db = (c & 255) - (b & 255);
        double len2 = dr * dr + dg * dg + db * db;
        if (len2 < 1) return false;
        double ar = ((a >> 16) & 255) - ((b >> 16) & 255), ag = ((a >> 8) & 255) - ((b >> 8) & 255), ab = (a & 255) - (b & 255);
        double t = (ar * dr + ag * dg + ab * db) / len2;
        if (t < -0.05 || t > 1.15) return false;
        double er = ar - t * dr, eg = ag - t * dg, eb = ab - t * db;
        return er * er + eg * eg + eb * eb <= 24 * 24;
    }

    private static int over(int top, int bottom) {
        return Contrast.over(top, bottom);
    }

    private static int[] avg(int[] p, int w, Rect r) {
        long a = 0, b = 0, c = 0;
        int n = 0;
        for (int y = r.top; y < r.bottom; y++) for (int x = r.left; x < r.right; x++) {
            int q = p[y * w + x];
            a += (q >> 16) & 255; b += (q >> 8) & 255; c += q & 255; n++;
        }
        if (n == 0) return new int[] {0xFF000000};
        return new int[] {0xFF000000 | (int) (a / n) << 16 | (int) (b / n) << 8 | (int) (c / n)};
    }

    private static int diff(int a, int b) {
        int d1 = Math.abs(((a >> 16) & 255) - ((b >> 16) & 255));
        int d2 = Math.abs(((a >> 8) & 255) - ((b >> 8) & 255));
        int d3 = Math.abs((a & 255) - (b & 255));
        return Math.max(d1, Math.max(d2, d3));
    }

    private static void mark(Cand c) {
        if (c.v instanceof TextView && ("text".equals(c.kind) || "hint".equals(c.kind))) {
            TextView t = (TextView) c.v;
            c.tc = t.getTextColors();
            c.hc = t.getHintTextColors();
            t.setTextColor(0xFFFF00FF);
            t.setHintTextColor(0xFFFF00FF);
        } else if (c.v instanceof ImageView) {
            ((ImageView) c.v).setColorFilter(0xFFFF00FF, android.graphics.PorterDuff.Mode.SRC_IN);
        } else if ("mark".equals(c.kind) && android.os.Build.VERSION.SDK_INT >= 21) {
            CompoundButton b = (CompoundButton) c.v;
            c.tc = b.getButtonTintList();
            b.setButtonTintList(ColorStateList.valueOf(0xFFFF00FF));
        } else if ("bar".equals(c.kind) && android.os.Build.VERSION.SDK_INT >= 21) {
            android.widget.AbsSeekBar b = (android.widget.AbsSeekBar) c.v;
            c.tc = b.getProgressTintList();
            c.hc = b.getThumbTintList();
            c.lc = b.getProgressBackgroundTintList();
            ColorStateList m = ColorStateList.valueOf(0xFFFF00FF);
            b.setProgressTintList(m);
            b.setThumbTintList(m);
            b.setProgressBackgroundTintList(m);
        }
    }

    private static void unmark(Cand c) {
        if (c.v instanceof TextView && ("text".equals(c.kind) || "hint".equals(c.kind))) {
            TextView t = (TextView) c.v;
            if (c.tc != null) t.setTextColor(c.tc);
            if (c.hc != null) t.setHintTextColor(c.hc);
        } else if (c.v instanceof ImageView) {
            ((ImageView) c.v).clearColorFilter();
        } else if ("mark".equals(c.kind) && android.os.Build.VERSION.SDK_INT >= 21) {
            ((CompoundButton) c.v).setButtonTintList(c.tc);
        } else if ("bar".equals(c.kind) && android.os.Build.VERSION.SDK_INT >= 21) {
            android.widget.AbsSeekBar b = (android.widget.AbsSeekBar) c.v;
            b.setProgressTintList(c.tc);
            b.setThumbTintList(c.hc);
            b.setProgressBackgroundTintList(c.lc);
        }
    }

    // ------------------------------------------------------------------ canvas-drawn keyboards (view/d and PopupKeyView)
    static void findKeyboards(View v, View root, List<View> out) {
        if (v.getVisibility() != View.VISIBLE) return;
        if (isKeyboardView(v)) {
            out.add(v);
            return;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) findKeyboards(g.getChildAt(i), root, out);
        }
    }

    /** A keyboard covered by a full-size panel (tools menu, quick info, emoji) is not audited. */
    private static boolean keyboardOnTop(View kb) {
        if (!(kb.getParent() instanceof ViewGroup)) return true;
        ViewGroup p = (ViewGroup) kb.getParent();
        boolean after = false;
        for (int i = 0; i < p.getChildCount(); i++) {
            View c = p.getChildAt(i);
            if (c == kb) { after = true; continue; }
            if (after && c.getVisibility() == View.VISIBLE && c.getWidth() >= kb.getWidth() * 0.6f && c.getHeight() >= kb.getHeight() * 0.6f) return false;
        }
        return true;
    }

    static Field field(Class<?> c, String name) {
        while (c != null) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                return f;
            } catch (NoSuchFieldException e) {
                c = c.getSuperclass();
            }
        }
        return null;
    }

    static Object get(Object o, String name) {
        try {
            Field f = field(o.getClass(), name);
            return f == null ? null : f.get(o);
        } catch (Throwable t) {
            return null;
        }
    }

    static void set(Object o, String name, Object v) {
        try {
            Field f = field(o.getClass(), name);
            if (f != null) f.set(o, v);
        } catch (Throwable ignored) {
        }
    }

    static Keyboard keyboard(View kb) {
        Object k = get(kb, "c");
        return k instanceof Keyboard ? (Keyboard) k : null;
    }

    /** Key x/y offsets inside the view (padding fields o / l of view/d). */
    static int[] offsets(View kb) {
        Object o = get(kb, "o"), l = get(kb, "l");
        return new int[] {o instanceof Integer ? (Integer) o : 0, l instanceof Integer ? (Integer) l : 0};
    }

    /** Key text colour field g of view/d. */
    static int keyTextColor(View kb) {
        Object g = get(kb, "g");
        return g instanceof Integer ? (Integer) g : 0;
    }

    static void redraw(View kb) {
        set(kb, "aK", Boolean.TRUE);
        set(kb, "aH", Boolean.TRUE);
        set(kb, "aq", null);
        kb.invalidate();
    }

    private static Object[] hideKeys(View kb) {
        Object g = get(kb, "g");
        Keyboard k = keyboard(kb);
        List<Drawable> icons = new ArrayList<Drawable>();
        List<CharSequence> labels = new ArrayList<CharSequence>();
        if (k != null) for (Keyboard.Key key : k.getKeys()) {
            icons.add(key.icon);
            labels.add(key.label);
            key.icon = null;
        }
        set(kb, "g", 0);
        redraw(kb);
        return new Object[] {g, icons};
    }

    @SuppressWarnings("unchecked")
    private static void restoreKeys(View kb, Object[] st) {
        set(kb, "g", st[0]);
        Keyboard k = keyboard(kb);
        List<Drawable> icons = (List<Drawable>) st[1];
        if (k != null) {
            List<Keyboard.Key> keys = k.getKeys();
            for (int i = 0; i < keys.size() && i < icons.size(); i++) keys.get(i).icon = icons.get(i);
        }
        redraw(kb);
    }

    static float sp(View v, float sp) {
        return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, sp, v.getResources().getDisplayMetrics());
    }
}
