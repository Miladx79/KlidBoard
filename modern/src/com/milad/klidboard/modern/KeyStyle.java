package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.inputmethodservice.Keyboard;
import android.preference.PreferenceManager;
import android.view.View;

import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * Key shapes ("km_key_style") and number hints on the top letter row.
 *
 * Styles replace the two key drawables of the keyboard view (field az = letter keys, aN = function keys) with
 * generated rounded shapes in colours taken from the current theme, so the original drawing code, ThemeGuard
 * (which measures az/aN) and the contrast audit keep working unchanged:
 * <ul>
 * <li>classic – the theme's own pictures (default, nothing changes)</li>
 * <li>gboard – Gboard look: rounded keys with gaps, function keys (shift, delete, ?123, enter…) on the theme's
 *     accent container, Enter as a pill</li>
 * <li>round – fully rounded (pill) keys in the theme's colours</li>
 * <li>flat – no key backgrounds, only function keys keep a soft rounded fill</li>
 * </ul>
 * Number hints (Gboard's q¹ w² …): when the number row is switched off, the first ten keys of the top letter
 * row show their digit in the corner and a long press types it (the digit is the first popup character).
 */
public final class KeyStyle {
    private KeyStyle() {}

    private static final WeakHashMap<View, Drawable[]> ORIG = new WeakHashMap<View, Drawable[]>();
    private static final WeakHashMap<View, Object[]> MINE = new WeakHashMap<View, Object[]>();
    private static WeakReference<View> sKb = new WeakReference<View>(null);
    private static String sStyle = "classic";
    private static int sFunc, sFuncPressed, sHintColor;
    private static final Paint HINT = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final Paint FILL = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final RectF RF = new RectF();
    /** Keys that carry a digit hint -> the digit. */
    private static final Map<Keyboard.Key, String> HINTS = new WeakHashMap<Keyboard.Key, String>();
    /** Original popup characters / popup layout of keys we gave a digit to. */
    private static final Map<Keyboard.Key, Object[]> POPUP = new WeakHashMap<Keyboard.Key, Object[]>();

    public static String style(Context c) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(c).getString("km_key_style", "classic");
        } catch (Throwable t) {
            return "classic";
        }
    }

    /** Called whenever the keyboard is shown (before ThemeGuard measures the keys). */
    public static void apply(View kb) {
        if (kb == null) return;
        try {
            sKb = new WeakReference<View>(kb);
            styleKeys(kb);
        } catch (Throwable ignored) {
        }
        try {
            BottomRow.apply(kb, Gestures.keyboard(kb));
        } catch (Throwable t) {
            sLastError = String.valueOf(t);
        }
        try {
            numberHints(kb);
        } catch (Throwable t) {
            sLastError = String.valueOf(t);
        }
    }

    /**
     * The key label colour: field «g» (int) of view/d. KlidBoardView declares its own boolean «g», which hides it
     * from a lookup by name, so the field is taken by type here.
     */
    static int labelColor(View kb) {
        for (Class<?> c = kb.getClass(); c != null && c != View.class; c = c.getSuperclass()) {
            try {
                java.lang.reflect.Field f = c.getDeclaredField("g");
                if (f.getType() != int.class) continue;
                f.setAccessible(true);
                int v = f.getInt(kb);
                if ((v >>> 24) != 0) return v | 0xFF000000;
            } catch (Throwable ignored) {
            }
        }
        Palette pal = Palette.of(kb.getContext(), kb);
        return pal.onSurface | 0xFF000000;
    }

    /** Called by KlidBoardView after every keyboard change (shift, language, symbols). */
    public static void onKeyboard(View kb) {
        if (kb == null) return;
        try {
            sKb = new WeakReference<View>(kb);
            BottomRow.apply(kb, Gestures.keyboard(kb));
            numberHints(kb);
        } catch (Throwable t) {
            sLastError = String.valueOf(t);
        }
    }

    static String sLastError, sLastScan, sColors;

    // ------------------------------------------------------------------ shapes
    private static void styleKeys(View kb) {
        Context c = kb.getContext();
        String st = style(c);
        Drawable n = (Drawable) ContrastProbe.get(kb, "az");
        Drawable f = (Drawable) ContrastProbe.get(kb, "aN");
        Object[] mine = MINE.get(kb);
        boolean ours = mine != null && n == mine[0];
        if (!ours) ORIG.put(kb, new Drawable[] {n, f});
        Drawable[] orig = ORIG.get(kb);
        if (orig == null) return;
        // 3.11: skins draw their own keys (whatever key style is picked)
        Drawable[] skin = Skins.keys(c);
        if (skin != null) {
            String sig = "skin|" + Skins.currentTheme(c) + "|" + System.identityHashCode(orig[0]);
            sStyle = "skin";
            if (ours && sig.equals(mine[2])) return;
            ContrastProbe.set(kb, "aR", Boolean.TRUE);
            ContrastProbe.set(kb, "az", skin[0]);
            ContrastProbe.set(kb, "aN", skin[1]);
            MINE.put(kb, new Object[] {skin[0], skin[1], sig});
            ContrastProbe.redraw(kb);
            return;
        }
        if ("classic".equals(st) || !("gboard".equals(st) || "round".equals(st) || "flat".equals(st))) {
            sStyle = "classic";
            if (ours) {
                ContrastProbe.set(kb, "aR", PreferenceManager.getDefaultSharedPreferences(c).getBoolean("mbgcaction", true));
                ContrastProbe.set(kb, "az", orig[0]);
                ContrastProbe.set(kb, "aN", orig[1]);
                MINE.remove(kb);
                ContrastProbe.redraw(kb);
            }
            return;
        }
        Palette pal = Palette.of(c, kb);
        int label = labelColor(kb);
        String sig = st + "|" + pal.theme + "|" + pal.surface + "|" + label + "|" + System.identityHashCode(orig[0]);
        sStyle = st;
        if (ours && sig.equals(mine[2])) return;

        int key = sample(orig[0], pal.surface);
        int func = sample(orig[1] != null ? orig[1] : orig[0], pal.surface);
        if ("gboard".equals(st)) {
            double kr = Contrast.ratio(key, pal.surface);
            if (pal.dark) {
                if (kr < 1.2 || kr > 1.9) key = Contrast.mix(pal.surface, pal.onSurface, 0.15f);
            } else if (kr < 1.12) key = pal.surfaceVariant;
            func = Contrast.ensureContainer(pal.primaryContainer, label, Contrast.TEXT);
            if (Contrast.ratio(func, key) < 1.08) func = Contrast.ensureContainer(Contrast.mix(pal.primary, key, pal.dark ? 0.55f : 0.7f), label, Contrast.TEXT);
            // the function keys must keep the rows looking like Gboard: shift/delete/enter on the accent colour
            ContrastProbe.set(kb, "aR", Boolean.TRUE);
        } else {
            if (Contrast.ratio(key, pal.surface) < 1.06 && !"flat".equals(st)) key = pal.surfaceVariant;
            if (Contrast.ratio(func, pal.surface) < 1.06) func = Contrast.mix(pal.surfaceVariant, pal.onSurface, 0.08f);
        }
        key = Contrast.ensureContainer(key, label, Contrast.TEXT);
        func = Contrast.ensureContainer(func, label, Contrast.TEXT);
        float d = c.getResources().getDisplayMetrics().density;
        float r = "round".equals(st) ? 999 : 8 * d;
        int ih = Math.round(2.5f * d), iv = Math.round(4 * d);
        Drawable nk = "flat".equals(st) ? shape(0, Contrast.alpha(label, 0x24), r, ih, iv) : shape(key, Contrast.mix(key, label, 0.16f), r, ih, iv);
        Drawable fk = shape(func, Contrast.mix(func, label, 0.16f), r, ih, iv);
        sFunc = func;
        sColors = String.format("label=%08X key=%08X func=%08X surface=%08X dark=%s", label, key, func, pal.surface, pal.dark);
        sFuncPressed = Contrast.mix(func, label, 0.16f);
        ContrastProbe.set(kb, "az", nk);
        ContrastProbe.set(kb, "aN", fk);
        MINE.put(kb, new Object[] {nk, fk, sig});
        ContrastProbe.redraw(kb);
    }

    private static Drawable shape(int color, int pressed, float r, int ih, int iv) {
        StateListDrawable s = new StateListDrawable();
        s.addState(new int[] {android.R.attr.state_pressed}, new InsetDrawable(round(pressed, r), ih, iv, ih, iv));
        s.addState(new int[0], new InsetDrawable(round(color, r), ih, iv, ih, iv));
        return s;
    }

    private static GradientDrawable round(int color, float r) {
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.RECTANGLE);
        g.setColor(color);
        g.setCornerRadius(r);
        return g;
    }

    /** The colour a key drawable shows in its middle when drawn over the keyboard background. */
    static int sample(Drawable d, int base) {
        if (d == null) return base | 0xFF000000;
        int w = 60, h = 80;
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        c.drawColor(base | 0xFF000000, PorterDuff.Mode.SRC);
        Rect old = new Rect(d.getBounds());
        int[] state = d.getState();
        d.setState(new int[0]);
        d.setBounds(0, 0, w, h);
        d.draw(c);
        d.setState(state);
        d.setBounds(old);
        long rr = 0, gg = 0, bb = 0;
        int n = 0;
        for (int y = h * 3 / 10; y < h * 7 / 10; y++) for (int x = w * 3 / 10; x < w * 7 / 10; x++) {
            int p = b.getPixel(x, y);
            rr += (p >> 16) & 255; gg += (p >> 8) & 255; bb += p & 255; n++;
        }
        b.recycle();
        return 0xFF000000 | (int) (rr / n) << 16 | (int) (gg / n) << 8 | (int) (bb / n);
    }

    /**
     * Draws one key background (called from view/d.b() in place of Drawable.draw; the canvas is already
     * translated to the key). Adds the Enter pill of the Gboard style and the digit hint.
     */
    public static void drawKey(Drawable d, Canvas c, Keyboard.Key k) {
        boolean done = false;
        try {
            if ("skin".equals(sStyle)) done = Skins.drawSpecial(c, d, k);
        } catch (Throwable ignored) {
        }
        try {
            if (!done && "gboard".equals(sStyle) && k != null && k.codes != null && k.codes.length > 0 && k.codes[0] == 10 && sFunc != 0) {
                Rect b = d.getBounds();
                View kb = sKb.get();
                float dn = kb == null ? 3 : kb.getResources().getDisplayMetrics().density;
                float ih = 2.5f * dn, iv = 4 * dn;
                RF.set(b.left + ih, b.top + iv, b.right - ih, b.bottom - iv);
                FILL.setColor(k.pressed ? sFuncPressed : sFunc);
                float rad = RF.height() / 2f;
                c.drawRoundRect(RF, rad, rad, FILL);
                done = true;
            }
        } catch (Throwable ignored) {
        }
        if (!done) d.draw(c);
        try {
            String h = HINTS.isEmpty() || k == null ? null : HINTS.get(k);
            if (h != null) drawHint(c, k, h);
        } catch (Throwable ignored) {
        }
    }

    private static void drawHint(Canvas c, Keyboard.Key k, String h) {
        View kb = sKb.get();
        if (kb == null) return;
        float dn = kb.getResources().getDisplayMetrics().density;
        if (sHintColor == 0) {
            Palette pal = Palette.of(kb.getContext(), kb);
            int label = labelColor(kb);
            int keyBg = sample((Drawable) ContrastProbe.get(kb, "az"), pal.surface);
            sHintColor = Contrast.ensure(Contrast.mix(label, keyBg, 0.25f), keyBg, Contrast.TEXT);
        }
        HINT.setColor(sHintColor);
        HINT.setTextSize(Math.min(11 * dn * kb.getResources().getConfiguration().fontScale, k.height * 0.24f));
        HINT.setTypeface(Typeface.DEFAULT);
        HINT.setTextAlign(Paint.Align.RIGHT);
        float x = k.width - 5.5f * dn;
        float y = 4 * dn - HINT.ascent() + 1.5f * dn;
        c.drawText(h, x, y, HINT);
    }

    // ------------------------------------------------------------------ number hints
    private static final String LATIN = "1234567890", PERSIAN = "۱۲۳۴۵۶۷۸۹۰";

    private static void numberHints(View kb) {
        Keyboard k = Gestures.keyboard(kb);
        if (k == null) k = ContrastProbe.keyboard(kb);
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(kb.getContext());
        boolean rowShown = sp.getBoolean("hidenumber", true);
        boolean want = !rowShown && sp.getBoolean("km_num_hints", true);
        sHintColor = 0;
        // restore keys of every keyboard we touched
        if (!want || k == null) {
            restoreHints(null);
            return;
        }
        List<Keyboard.Key> keys = k.getKeys();
        StringBuilder scan = new StringBuilder("n=" + keys.size() + " ");
        for (int i = 0; i < keys.size() && i < 16; i++) {
            Keyboard.Key q = keys.get(i);
            scan.append('[').append(q.label).append(' ').append(q.x).append(',').append(q.y).append(' ').append(q.height).append(q.icon != null ? " i" : "").append(']');
        }
        sLastScan = scan.toString();
        // top row of letter keys: the smallest y among keys whose label is one letter
        int top = Integer.MAX_VALUE;
        for (Keyboard.Key key : keys) if (isLetter(key)) top = Math.min(top, key.y);
        if (top == Integer.MAX_VALUE) {
            restoreHints(null);
            return;
        }
        java.util.ArrayList<Keyboard.Key> row = new java.util.ArrayList<Keyboard.Key>();
        for (Keyboard.Key key : keys) if (key.y == top && isLetter(key)) row.add(key);
        if (row.size() < 8) { // a digit row or a symbol page: no hints
            restoreHints(null);
            return;
        }
        java.util.Collections.sort(row, new java.util.Comparator<Keyboard.Key>() {
            @Override public int compare(Keyboard.Key a, Keyboard.Key b) {
                return a.x - b.x;
            }
        });
        boolean persian = false;
        for (Keyboard.Key key : row) {
            CharSequence l = key.label;
            if (l != null && l.length() > 0 && l.charAt(0) >= 0x0600 && l.charAt(0) <= 0x06FF) persian = true;
        }
        String digits = persian && !sp.getBoolean("latinnum", false) ? PERSIAN : LATIN;
        java.util.HashSet<Keyboard.Key> now = new java.util.HashSet<Keyboard.Key>();
        int popupRes = Ui.res(kb.getContext(), "popup", "xml");
        for (int i = 0; i < row.size() && i < 10; i++) {
            Keyboard.Key key = row.get(i);
            String dg = String.valueOf(digits.charAt(i));
            now.add(key);
            if (dg.equals(HINTS.get(key))) continue;
            if (!POPUP.containsKey(key)) POPUP.put(key, new Object[] {key.popupCharacters, key.popupResId});
            Object[] o = POPUP.get(key);
            CharSequence pc = (CharSequence) o[0];
            key.popupCharacters = dg + (pc == null ? "" : pc.toString().replace(dg, ""));
            if (key.popupResId == 0) key.popupResId = popupRes;
            HINTS.put(key, dg);
        }
        restoreHints(now);
        ContrastProbe.redraw(kb);
    }

    private static boolean isLetter(Keyboard.Key key) {
        if (key == null || key.label == null || key.label.length() != 1 || key.icon != null) return false;
        char ch = key.label.charAt(0);
        return Character.isLetter(ch);
    }

    private static void restoreHints(java.util.Set<Keyboard.Key> keep) {
        java.util.ArrayList<Keyboard.Key> drop = new java.util.ArrayList<Keyboard.Key>();
        for (Keyboard.Key key : HINTS.keySet()) if (keep == null || !keep.contains(key)) drop.add(key);
        boolean changed = !drop.isEmpty();
        for (Keyboard.Key key : drop) {
            HINTS.remove(key);
            Object[] o = POPUP.remove(key);
            if (o != null) {
                key.popupCharacters = (CharSequence) o[0];
                key.popupResId = (Integer) o[1];
            }
        }
        if (changed) {
            View kb = sKb.get();
            if (kb != null) ContrastProbe.redraw(kb);
        }
    }

    /** For the CI dump: which keys carry hints. */
    static String debug() {
        StringBuilder sb = new StringBuilder("style=").append(sStyle).append(" ").append(sColors).append(" err=").append(sLastError).append(" scan=").append(sLastScan).append(" hints=");
        for (Map.Entry<Keyboard.Key, String> e : new HashMap<Keyboard.Key, String>(HINTS).entrySet())
            sb.append(e.getKey().label).append(e.getValue()).append(',');
        return sb.toString();
    }
}
