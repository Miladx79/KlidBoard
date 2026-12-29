package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Random;
import java.util.UUID;

/**
 * 3.26: Dynamic macro token expander shared by Shortcuts and Saved Texts.
 * Supports: {date}, {gdate}, {time}, {day}, {clip}, {sel}, {uuid}, {rand4}, {cursor}.
 */
public final class MacroTokens {
    private MacroTokens() {}

    public static String expand(Context c, String raw, String selected) {
        if (raw == null) return "";
        String s = raw;
        if (s.contains("{gdate}")) {
            s = s.replace("{gdate}", new SimpleDateFormat("yyyy/MM/dd", Locale.US).format(new Date()));
        }
        if (s.contains("{date}")) {
            try {
                s = s.replace("{date}", Tools.todayJalali());
            } catch (Throwable t) {
                s = s.replace("{date}", new SimpleDateFormat("yyyy/MM/dd", Locale.US).format(new Date()));
            }
        }
        if (s.contains("{time}")) {
            s = s.replace("{time}", new SimpleDateFormat("HH:mm", Locale.US).format(new Date()));
        }
        if (s.contains("{day}")) {
            s = s.replace("{day}", new SimpleDateFormat("EEEE", Locale.getDefault()).format(new Date()));
        }
        if (s.contains("{clip}")) {
            String clip = "";
            try {
                ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0) {
                    CharSequence t = cm.getPrimaryClip().getItemAt(0).coerceToText(c);
                    if (t != null) clip = t.toString();
                }
            } catch (Throwable ignored) {}
            s = s.replace("{clip}", clip);
        }
        if (s.contains("{sel}")) {
            s = s.replace("{sel}", selected == null ? "" : selected);
        }
        if (s.contains("{uuid}")) {
            s = s.replace("{uuid}", UUID.randomUUID().toString());
        }
        if (s.contains("{rand4}")) {
            s = s.replace("{rand4}", String.format(Locale.US, "%04d", new Random().nextInt(10000)));
        }
        return s;
    }

    /** Commits expanded macro text and moves the caret back to {cursor} if present. */
    public static void commit(Context c, InputConnection ic, String raw) {
        if (ic == null || raw == null) return;
        CharSequence sel = null;
        try { sel = ic.getSelectedText(0); } catch (Throwable ignored) {}
        String expanded = expand(c, raw, sel == null ? "" : sel.toString());
        int curIdx = expanded.indexOf("{cursor}");
        if (curIdx >= 0) {
            String clean = expanded.replace("{cursor}", "");
            int moveLeft = clean.length() - curIdx;
            ic.commitText(clean, 1);
            for (int i = 0; i < moveLeft; i++) {
                ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_DPAD_LEFT));
                ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_UP, KeyEvent.KEYCODE_DPAD_LEFT));
            }
        } else {
            ic.commitText(expanded, 1);
        }
    }
}
