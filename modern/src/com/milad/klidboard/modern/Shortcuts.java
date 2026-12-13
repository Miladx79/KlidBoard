package com.milad.klidboard.modern;

import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.preference.PreferenceManager;
import android.view.inputmethod.InputConnection;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.11 text shortcuts (SwiftKey / Samsung / iOS «text replacement»): type a short word and a space, and it
 * becomes the whole phrase – «سلم» → «سلام، وقت بخیر»، «@@» → your email.
 */
public final class Shortcuts {
    private Shortcuts() {}

    static final String PREF = "km_shortcuts", ON = "km_shortcuts_on";

    public static final class Item {
        public String key, text;

        public Item(String k, String t) {
            key = k;
            text = t;
        }
    }

    public static boolean on(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c).getBoolean(ON, true);
    }

    public static List<Item> load(Context c) {
        List<Item> out = new ArrayList<Item>();
        try {
            String raw = PreferenceManager.getDefaultSharedPreferences(c).getString(PREF, null);
            if (raw == null) {
                out.add(new Item("سبخ", "سلام، صبح بخیر 🌞"));
                out.add(new Item("مچکر", "خیلی ممنونم، لطف کردی 🙏"));
                out.add(new Item("brb", "be right back"));
                return out;
            }
            JSONArray a = new JSONArray(raw);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                out.add(new Item(o.optString("k"), o.optString("t")));
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    public static void save(Context c, List<Item> l) {
        try {
            JSONArray a = new JSONArray();
            for (Item it : l) {
                if (it.key == null || it.key.trim().length() == 0 || it.text == null || it.text.length() == 0) continue;
                JSONObject o = new JSONObject();
                o.put("k", it.key.trim());
                o.put("t", it.text);
                a.put(o);
            }
            PreferenceManager.getDefaultSharedPreferences(c).edit().putString(PREF, a.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    /** On space: replace the word just typed when it is a shortcut. @return true when it expanded (space typed too). */
    static boolean expand(InputMethodService ims) {
        if (!on(ims)) return false;
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return false;
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) return false;
        CharSequence b = ic.getTextBeforeCursor(48, 0);
        if (b == null || b.length() == 0) return false;
        String s = b.toString();
        int i = s.length();
        while (i > 0 && !Character.isWhitespace(s.charAt(i - 1))) i--;
        String word = s.substring(i);
        if (word.length() == 0) return false;
        for (Item it : load(ims)) {
            if (it.key.equals(word)) {
                ic.beginBatchEdit();
                ic.deleteSurroundingText(word.length(), 0);
                ic.commitText(it.text + " ", 1);
                ic.endBatchEdit();
                return true;
            }
        }
        return false;
    }
}
