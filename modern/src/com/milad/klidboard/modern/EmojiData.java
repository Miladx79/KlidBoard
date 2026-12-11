package com.milad.klidboard.modern;

import android.graphics.Paint;
import android.os.Build;

import com.milad.klidboard.a.n;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Modern emoji catalogue (Unicode 17.0), shown with the phone's own emoji font.
 * Emoji the phone's font cannot draw yet are hidden automatically.
 */
public final class EmojiData {
    private EmojiData() {}

    private static final Paint PAINT = new Paint();
    private static HashMap<String, String[]> sTones;

    public static n[] people()  { return build(EmojiTable.PEOPLE()); }
    public static n[] nature()  { return build(EmojiTable.NATURE()); }
    public static n[] objects() { return build(EmojiTable.OBJECTS()); }
    public static n[] places()  { return build(EmojiTable.PLACES()); }
    public static n[] symbols() { return build(EmojiTable.SYMBOLS()); }

    public static boolean canShow(String e) {
        if (e == null || e.length() == 0) return false;
        if (Build.VERSION.SDK_INT < 23) return true;
        try {
            return PAINT.hasGlyph(e);
        } catch (Throwable t) {
            return true;
        }
    }

    private static n[] build(String all) {
        String[] parts = all.split(" ");
        ArrayList<n> out = new ArrayList<n>(parts.length);
        for (String p : parts) {
            if (p.length() == 0) continue;
            if (!canShow(p)) continue;
            out.add(new n(p));
        }
        return out.toArray(new n[0]);
    }

    /** The emoji followed by its skin-tone variants (light to dark), or null. */
    public static synchronized String[] tones(String base) {
        if (sTones == null) {
            HashMap<String, String[]> m = new HashMap<String, String[]>();
            for (String group : EmojiTable.TONES().split(" ")) {
                if (group.length() == 0) continue;
                String[] v = group.split(",");
                if (v.length < 2) continue;
                ArrayList<String> ok = new ArrayList<String>();
                for (int i = 1; i < v.length; i++) if (canShow(v[i])) ok.add(v[i]);
                if (ok.isEmpty()) continue;
                ok.add(0, v[0]);
                String[] all = ok.toArray(new String[0]);
                for (String s : all) m.put(s, all);
            }
            sTones = m;
        }
        return sTones.get(base);
    }
}
