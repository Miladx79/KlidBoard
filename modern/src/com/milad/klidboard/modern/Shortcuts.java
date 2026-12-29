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

    /** Test helper: expands the word before the cursor when it is a shortcut (no longer bound to space). */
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
        Item it = match(ims, word);
        return it != null && apply(ims, it);
    }

    // ------------------------------------------------------------------ 3.11.1 chip
    private static final android.os.Handler H = new android.os.Handler(android.os.Looper.getMainLooper());
    private static java.lang.ref.WeakReference<android.view.View> sChip = new java.lang.ref.WeakReference<android.view.View>(null);
    private static String sChipKey;
    static final String CHIP_TAG = "km_shortcut_chip";

    private static final Runnable CHECK = new Runnable() {
        @Override public void run() {
            try {
                check(Modern.ims());
            } catch (Throwable ignored) {
            }
        }
    };

    static void scheduleCheck(InputMethodService ims) {
        H.removeCallbacks(CHECK);
        H.postDelayed(CHECK, 90);
    }

    /** The word just before the cursor, or "" when the cursor follows a space or there is a selection. */
    static String lastWord(InputConnection ic) {
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) return "";
        CharSequence b = ic.getTextBeforeCursor(48, 0);
        if (b == null || b.length() == 0) return "";
        String s = b.toString();
        int i = s.length();
        while (i > 0 && !Character.isWhitespace(s.charAt(i - 1))) i--;
        return s.substring(i);
    }

    static Item match(Context c, String word) {
        if (word == null || word.length() == 0) return null;
        for (Item it : load(c)) if (it.key.equals(word)) return it;
        return null;
    }

    static void check(final InputMethodService ims) {
        if (ims == null || !on(ims)) {
            closeChip();
            return;
        }
        InputConnection ic = ims.getCurrentInputConnection();
        final Item it = ic == null ? null : match(ims, lastWord(ic));
        if (it == null) {
            closeChip();
            return;
        }
        if (it.key.equals(sChipKey) && sChip.get() != null && sChip.get().getParent() != null) return;
        if (ClipChip.active() || TranslateBar.active() || EmojiSearch.active()) return;
        showChip(ims, it);
    }

    static void closeChip() {
        android.view.View v = sChip.get();
        sChip = new java.lang.ref.WeakReference<android.view.View>(null);
        sChipKey = null;
        if (v != null && v.getParent() instanceof android.view.ViewGroup) {
            ((android.view.ViewGroup) v.getParent()).removeView(v);
            if (!ClipChip.active() && !TranslateBar.active() && !EmojiSearch.active()) Modern.hideBarForTranslate(false);
        }
    }

    private static void showChip(final InputMethodService ims, final Item it) {
        android.widget.FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        android.view.ViewParent rp = frame == null ? null : frame.getParent();
        if (!(rp instanceof android.widget.LinearLayout)) return;
        closeChip();
        Palette pal = Palette.get(ims);
        android.widget.LinearLayout bar = new android.widget.LinearLayout(ims);
        bar.setTag(CHIP_TAG);
        bar.setGravity(android.view.Gravity.CENTER_VERTICAL);
        bar.setPadding(Ui.dp(ims, 8), 0, Ui.dp(ims, 4), 0);
        // 3.12: an opaque strip in the keyboard's colour (it showed the app behind it, and the × got lost)
        bar.setBackgroundColor(pal.surface);
        android.widget.LinearLayout chip = new android.widget.LinearLayout(ims);
        chip.setGravity(android.view.Gravity.CENTER_VERTICAL);
        chip.setPadding(Ui.dp(ims, 12), 0, Ui.dp(ims, 14), 0);
        chip.setBackground(Ui.ripple(Ui.round(pal.primaryContainer, Ui.dp(ims, 17)), pal.ripple));
        android.widget.ImageView ic = new android.widget.ImageView(ims);
        ic.setImageDrawable(Ui.tinted(ims, "km_s_bolt", pal.onPrimaryContainer));
        chip.addView(ic, new android.widget.LinearLayout.LayoutParams(Ui.dp(ims, 18), Ui.dp(ims, 18)));
        String shown = it.text.replace('\n', ' ');
        if (shown.length() > 34) shown = shown.substring(0, 33) + "…";
        android.widget.TextView t = Ui.text(ims, shown, 14, pal.onPrimaryContainer, true);
        t.setSingleLine(true);
        t.setEllipsize(android.text.TextUtils.TruncateAt.END);
        t.setPadding(Ui.dp(ims, 7), 0, 0, 0);
        t.setTextDirection(android.view.View.TEXT_DIRECTION_FIRST_STRONG);
        chip.addView(t);
        chip.setTag("shortcut_chip");
        chip.setOnClickListener(new android.view.View.OnClickListener() {
            @Override public void onClick(android.view.View v) {
                v.performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP);
                apply(ims, it);
                closeChip();
            }
        });
        android.widget.LinearLayout.LayoutParams clp = new android.widget.LinearLayout.LayoutParams(0, Ui.dp(ims, 34), 1f);
        clp.setMargins(Ui.dp(ims, 2), 0, Ui.dp(ims, 4), 0);
        bar.addView(chip, clp);
        android.widget.ImageView x = new android.widget.ImageView(ims);
        x.setImageDrawable(Ui.tinted(ims, "km_ic_close", Contrast.ensure(pal.onSurface, Contrast.over(pal.surfaceVariant, pal.surface), 4.5)));
        x.setScaleType(android.widget.ImageView.ScaleType.CENTER);
        x.setTag("shortcut_close");
        x.setBackground(Ui.ripple(Ui.oval(pal.surfaceVariant | 0xFF000000), pal.ripple));
        x.setOnClickListener(new android.view.View.OnClickListener() {
            @Override public void onClick(android.view.View v) {
                closeChip();
            }
        });
        android.widget.LinearLayout.LayoutParams xl = new android.widget.LinearLayout.LayoutParams(Ui.dp(ims, 32), Ui.dp(ims, 32));
        xl.setMargins(Ui.dp(ims, 2), 0, Ui.dp(ims, 4), 0);
        bar.addView(x, xl);
        android.widget.LinearLayout root = (android.widget.LinearLayout) rp;
        root.addView(bar, root.indexOfChild(frame), new android.widget.LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(ims, 46)));
        sChip = new java.lang.ref.WeakReference<android.view.View>(bar);
        sChipKey = it.key;
        Modern.hideBarForTranslate(true);
        Lang.apply(bar);
    }

    /** Replaces the shortcut word just before the cursor with its phrase. */
    static boolean apply(InputMethodService ims, Item it) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null || !it.key.equals(lastWord(ic))) return false;
        ic.beginBatchEdit();
        // the keyboard keeps the word being typed as composing text (and in its own buffer): settle both first
        ic.finishComposingText();
        try {
            java.lang.reflect.Field f = ims.getClass().getDeclaredField("C");
            f.setAccessible(true);
            Object sb = f.get(ims);
            if (sb instanceof StringBuilder) ((StringBuilder) sb).setLength(0);
        } catch (Throwable ignored) {
        }
        ic.deleteSurroundingText(it.key.length(), 0);
        MacroTokens.commit(ims, ic, it.text);
        ic.endBatchEdit();
        return true;
    }
}
