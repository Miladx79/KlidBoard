package com.milad.klidboard.modern;

import com.milad.klidboard.customize.q;

/** Adds modern, open-licensed (SIL OFL) Persian fonts after the original 10. */
public final class ModernFonts {
    private ModernFonts() {}

    private static final String[] NAMES = {"✨ فونت وزیرمتن", "✨ فونت استعداد", "✨ فونت ساحل", "✨ فونت شبنم", "✨ فونت صمیم", "✨ فونت میترا"};
    private static final String[] FILES = {"vazirmatn", "estedad", "sahel", "shabnam", "samim", "mitra"};

    public static void extend(q fr) {
        if (fr == null || fr.a == null || fr.b == null || fr.a.length != fr.b.length) return;
        if (fr.a.length > 10) return; // already extended
        String[] a = new String[fr.a.length + NAMES.length];
        String[] b = new String[fr.b.length + FILES.length];
        System.arraycopy(fr.a, 0, a, 0, fr.a.length);
        System.arraycopy(fr.b, 0, b, 0, fr.b.length);
        System.arraycopy(NAMES, 0, a, fr.a.length, NAMES.length);
        System.arraycopy(FILES, 0, b, fr.b.length, FILES.length);
        fr.a = a;
        fr.b = b;
    }
}
