package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.inputmethodservice.Keyboard;
import android.preference.PreferenceManager;
import android.view.View;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/**
 * 3.11: the last row of the keyboard (symbols, language, space, period, enter…) and the shift / delete keys,
 * each with its own width, and the last row in the user's order. Works on the loaded Keyboard's key geometry,
 * so every layout (Persian, English, symbols) follows it.
 */
public final class BottomRow {
    private BottomRow() {}

    public static final String[] ROLES = {"sym", "lang", "left", "space", "right", "dot", "enter"};
    public static final String[] NAMES = {"نماد", "تغییر زبان", "دکمه‌ی کنار فاصله (چپ)", "فاصله", "دکمه‌ی کنار فاصله (راست)", "نقطه", "اینتر"};
    public static final String[] ROW4 = {"shift", "del"};
    public static final String[] ROW4_NAMES = {"شیفت / نیم‌فاصله", "حذف"};
    static final String W = "km_br_w_", ORDER = "km_br_order";
    public static final int MIN = 50, MAX = 250, STEP = 10;

    private static final Map<Keyboard.Key, int[]> ORIG = new WeakHashMap<Keyboard.Key, int[]>();
    private static final Map<Keyboard, String> DONE = new WeakHashMap<Keyboard, String>();

    static SharedPreferences sp(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c);
    }

    public static int width(Context c, String role) {
        return Math.max(MIN, Math.min(MAX, sp(c).getInt(W + role, 100)));
    }

    public static void setWidth(Context c, String role, int pct) {
        sp(c).edit().putInt(W + role, Math.max(MIN, Math.min(MAX, pct))).apply();
    }

    public static List<String> order(Context c) {
        List<String> out = new ArrayList<String>();
        String s = sp(c).getString(ORDER, "");
        for (String r : s.split(",")) for (String x : ROLES) if (x.equals(r) && !out.contains(r)) out.add(r);
        for (String r : ROLES) if (!out.contains(r)) out.add(r);
        return out;
    }

    public static void setOrder(Context c, List<String> o) {
        StringBuilder b = new StringBuilder();
        for (String r : o) b.append(b.length() > 0 ? "," : "").append(r);
        sp(c).edit().putString(ORDER, b.toString()).apply();
    }

    public static void reset(Context c) {
        SharedPreferences.Editor e = sp(c).edit().remove(ORDER);
        for (String r : ROLES) e.remove(W + r);
        for (String r : ROW4) e.remove(W + r);
        e.apply();
    }

    static String signature(Context c) {
        StringBuilder b = new StringBuilder(sp(c).getString(ORDER, ""));
        for (String r : ROLES) b.append('|').append(width(c, r));
        for (String r : ROW4) b.append('|').append(width(c, r));
        return b.toString();
    }

    /** Role of a key in the last row, by its code. */
    static String role(Keyboard.Key k) {
        if (k.codes == null || k.codes.length == 0) return null;
        int c = k.codes[0];
        if (c == -115 || c == -2) return "sym";
        if (c == -116) return "lang";
        if (c == -117 || c == 32) return "space";
        if (c == 46 || c == -137 || c == 1776) return "dot";
        if (c == 10) return "enter";
        if (c == -111 || c == -112 || c == 44 || c == 1548) return "side";
        return null;
    }

    /** Applies the widths and order to a freshly loaded (or changed) keyboard. */
    public static void apply(View kbv, Keyboard kb) {
        if (kb == null || kbv == null) return;
        Context c = kbv.getContext();
        String sig = signature(c);
        if (sig.equals(DONE.get(kb))) return;
        List<Keyboard.Key> keys = kb.getKeys();
        if (keys == null || keys.isEmpty()) return;
        for (Keyboard.Key k : keys) if (!ORIG.containsKey(k)) ORIG.put(k, new int[]{k.x, k.width});
        int lastY = -1, delY = -1;
        for (Keyboard.Key k : keys) {
            if (k.y > lastY) lastY = k.y;
            if (k.codes != null && k.codes.length > 0 && k.codes[0] == -5) delY = k.y;
        }
        boolean changed = false;
        // ---- last row
        List<Keyboard.Key> row = new ArrayList<Keyboard.Key>();
        for (Keyboard.Key k : keys) if (k.y == lastY) row.add(k);
        Collections.sort(row, new Comparator<Keyboard.Key>() {
            @Override public int compare(Keyboard.Key a, Keyboard.Key b) {
                return ORIG.get(a)[0] - ORIG.get(b)[0];
            }
        });
        boolean seenSpace = false;
        final Map<Keyboard.Key, String> roles = new WeakHashMap<Keyboard.Key, String>();
        for (Keyboard.Key k : row) {
            String r = role(k);
            if ("space".equals(r)) seenSpace = true;
            if ("side".equals(r)) r = seenSpace ? "right" : "left";
            roles.put(k, r);
        }
        if (row.size() > 1) {
            final List<String> ord = order(c);
            final List<Keyboard.Key> base = new ArrayList<Keyboard.Key>(row);
            // rank: keys with a role follow the user's order; others stay glued after the key before them
            final Map<Keyboard.Key, Integer> rank = new java.util.HashMap<Keyboard.Key, Integer>();
            int prev = -1;
            for (Keyboard.Key k : base) {
                String r = roles.get(k);
                int rk = r != null && ord.indexOf(r) >= 0 ? ord.indexOf(r) * 100 : prev + 1;
                rank.put(k, rk);
                prev = rk;
            }
            Collections.sort(row, new Comparator<Keyboard.Key>() {
                @Override public int compare(Keyboard.Key a, Keyboard.Key b) {
                    int d = rank.get(a) - rank.get(b);
                    return d != 0 ? d : base.indexOf(a) - base.indexOf(b);
                }
            });
            changed |= layout(row, roles, c, base);
        }
        // ---- shift / delete row
        if (delY >= 0) {
            List<Keyboard.Key> r4 = new ArrayList<Keyboard.Key>();
            for (Keyboard.Key k : keys) if (k.y == delY) r4.add(k);
            Collections.sort(r4, new Comparator<Keyboard.Key>() {
                @Override public int compare(Keyboard.Key a, Keyboard.Key b) {
                    return ORIG.get(a)[0] - ORIG.get(b)[0];
                }
            });
            Map<Keyboard.Key, String> rr = new WeakHashMap<Keyboard.Key, String>();
            for (Keyboard.Key k : r4) {
                int code = k.codes == null || k.codes.length == 0 ? 0 : k.codes[0];
                if (code == -5) rr.put(k, "del");
                else if (code == -1 || code == -105 || code == -133 || code == -134 || code == 8204) rr.put(k, "shift");
            }
            if (r4.size() > 2 && !rr.isEmpty()) changed |= layout(r4, rr, c, new ArrayList<Keyboard.Key>(r4));
        }
        DONE.put(kb, sig);
        if (changed) {
            resetGrid(kb);
            try {
                ContrastProbe.redraw(kbv);
            } catch (Throwable ignored) {
                kbv.invalidate();
            }
        }
    }

    /** Lays the keys out left to right in list order, with the scaled widths, filling the row's original span. */
    private static boolean layout(List<Keyboard.Key> row, Map<Keyboard.Key, String> roles, Context c, List<Keyboard.Key> byX) {
        int start = Integer.MAX_VALUE, end = 0, gaps = 0;
        for (Keyboard.Key k : byX) {
            int[] o = ORIG.get(k);
            if (o[1] <= 0) continue;
            start = Math.min(start, o[0]);
            end = Math.max(end, o[0] + o[1]);
        }
        // the original gap between neighbours
        int gap = 0;
        for (int i = 1; i < byX.size(); i++) {
            int[] a = ORIG.get(byX.get(i - 1)), b = ORIG.get(byX.get(i));
            if (a[1] > 0 && b[1] > 0) {
                gap = Math.max(0, b[0] - (a[0] + a[1]));
                break;
            }
        }
        float total = 0;
        float[] want = new float[row.size()];
        int visible = 0;
        for (int i = 0; i < row.size(); i++) {
            Keyboard.Key k = row.get(i);
            int ow = ORIG.get(k)[1];
            String r = roles.get(k);
            want[i] = ow <= 0 ? 0 : ow * (r == null ? 100 : width(c, r)) / 100f;
            total += want[i];
            if (want[i] > 0) visible++;
        }
        if (total <= 0 || visible == 0) return false;
        float avail = (end - start) - gap * (visible - 1);
        float scale = avail / total;
        float x = start;
        boolean changed = false;
        for (int i = 0; i < row.size(); i++) {
            Keyboard.Key k = row.get(i);
            int w = Math.round(want[i] * scale);
            if (want[i] <= 0) w = 0;
            // hidden (zero-width) keys go off screen so their icons never draw over a neighbour
            int nx = w == 0 ? -10000 : Math.round(x);
            if (k.x != nx || k.width != w) changed = true;
            k.x = nx;
            k.width = w;
            if (w > 0) x += want[i] * scale + gap;
        }
        return changed;
    }

    /** The keyboard caches which keys sit near each touch cell; drop it so touches follow the new geometry. */
    private static void resetGrid(Keyboard kb) {
        try {
            java.lang.reflect.Field f = Keyboard.class.getDeclaredField("mGridNeighbors");
            f.setAccessible(true);
            f.set(kb, null);
        } catch (Throwable ignored) {
        }
    }

    static String debug(Keyboard kb) {
        if (kb == null) return "no kb";
        StringBuilder b = new StringBuilder();
        int lastY = -1;
        for (Keyboard.Key k : kb.getKeys()) lastY = Math.max(lastY, k.y);
        for (Keyboard.Key k : kb.getKeys()) if (k.y == lastY) b.append(k.codes[0]).append('@').append(k.x).append('+').append(k.width).append(' ');
        return b.toString();
    }
}
