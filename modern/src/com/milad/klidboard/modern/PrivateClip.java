package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 3.26: RAM-only Private Clipboard mode (inspired by SonderKey).
 * When active, copied text is intercepted, kept only in memory for up to 5 minutes,
 * never written to disk or backups, and cleared from the system primary clip so other apps can't read it.
 */
public final class PrivateClip {
    private PrivateClip() {}

    static final String PREF = "nx_clip_private";
    static final long TTL_MS = 5 * 60 * 1000L;

    public static final class Entry {
        public final String text;
        public final long timeMs;

        Entry(String t, long ms) {
            text = t;
            timeMs = ms;
        }
    }

    private static final List<Entry> ITEMS = new ArrayList<Entry>();

    public static boolean enabled(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c).getBoolean(PREF, false);
    }

    public static synchronized void setEnabled(Context c, boolean on) {
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(c);
        sp.edit().putBoolean(PREF, on).apply();
        if (!on) ITEMS.clear();
    }

    public static synchronized boolean capture(Context c, ClipboardManager cm, String text) {
        if (!enabled(c) || text == null || text.trim().isEmpty()) return false;
        purgeLocked();
        for (Iterator<Entry> it = ITEMS.iterator(); it.hasNext(); ) {
            if (text.equals(it.next().text)) it.remove();
        }
        ITEMS.add(0, new Entry(text, System.currentTimeMillis()));
        while (ITEMS.size() > 30) ITEMS.remove(ITEMS.size() - 1);
        clearSystemClip(cm);
        return true;
    }

    public static synchronized List<Entry> list() {
        purgeLocked();
        return new ArrayList<Entry>(ITEMS);
    }

    public static synchronized void remove(String text) {
        for (Iterator<Entry> it = ITEMS.iterator(); it.hasNext(); ) {
            if (it.next().text.equals(text)) it.remove();
        }
    }

    public static synchronized void clear() {
        ITEMS.clear();
    }

    private static void purgeLocked() {
        long now = System.currentTimeMillis();
        for (Iterator<Entry> it = ITEMS.iterator(); it.hasNext(); ) {
            if (now - it.next().timeMs > TTL_MS) it.remove();
        }
    }

    public static void clearSystemClip(ClipboardManager cm) {
        if (cm == null) return;
        try {
            if (Build.VERSION.SDK_INT >= 28) cm.clearPrimaryClip();
            else cm.setPrimaryClip(ClipData.newPlainText("", ""));
        } catch (Throwable ignored) {
        }
    }

    public static String remainingText(Entry e) {
        long left = Math.max(0, TTL_MS - (System.currentTimeMillis() - e.timeMs));
        long sec = left / 1000;
        long m = sec / 60;
        long s = sec % 60;
        return Lang.digits(m + ":" + (s < 10 ? "0" : "") + s);
    }
}
