package com.milad.klidboard.modern;

import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/**
 * Emoji search (Gboard / FlorisBoard style), 3.8.0.
 *
 * <p>Opened from the 🔍 button of the emoji panel. Like the translate bar it sits above the <b>visible</b> keyboard
 * and takes the keys: while it is open {@link TranslateBar#route} hands the keyboard this bar's own connection, so
 * letters, space and backspace edit the search words, not the app's field. Matches show as a row of emoji; a tap
 * types the emoji into the app (and adds it to the recents). Enter types the first match.
 *
 * <p>Keywords: Unicode CLDR annotations in Persian and English (assets/emoji_kw.tsv, built by
 * tools/emoji/gen_keywords.py), so «خنده», «قلب», «heart» or «lol» all work.
 */
public final class EmojiSearch extends LinearLayout {
    static final String TAG = "km_emoji_search";
    private static WeakReference<EmojiSearch> sBar = new WeakReference<EmojiSearch>(null);

    // ------------------------------------------------------------------ keyword data
    private static final class Entry {
        final String emoji, name, words;
        Entry(String e, String n, String w) {
            emoji = e; name = n; words = w;
        }
    }

    private static List<Entry> sData;

    private static synchronized List<Entry> data(Context c) {
        if (sData != null) return sData;
        ArrayList<Entry> out = new ArrayList<Entry>(1800);
        BufferedReader r = null;
        try {
            r = new BufferedReader(new InputStreamReader(c.getAssets().open("emoji_kw.tsv"), "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                String[] p = line.split("\t", -1);
                if (p.length < 3) continue;
                out.add(new Entry(p[0], norm(p[1]), "|" + norm(p[2]) + "|"));
            }
        } catch (Throwable ignored) {
        } finally {
            try {
                if (r != null) r.close();
            } catch (Throwable ignored) {
            }
        }
        sData = out;
        return out;
    }

    /** Lower case, Arabic ي/ك → Persian, no diacritics / hamza above / ZWNJ, single spaces. */
    static String norm(String s) {
        if (s == null) return "";
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == 'ي' || ch == 'ى') ch = 'ی';
            else if (ch == 'ك') ch = 'ک';
            else if (ch == 'ة') ch = 'ه';
            else if (ch == 'أ' || ch == 'إ') ch = 'ا';
            else if (ch >= 0x064B && ch <= 0x065F || ch == 0x0670 || ch == 0x200C || ch == 0x200F || ch == 0x200E) continue;
            b.append(Character.toLowerCase(ch));
        }
        return b.toString().replaceAll("\\s+", " ").trim();
    }

    /** Best matches first: name starts with the query, a keyword equals it, a keyword starts with it, contains. */
    static List<String> search(Context c, String query, int max) {
        String q = norm(query);
        ArrayList<String> out = new ArrayList<String>();
        if (q.length() == 0) return out;
        List<Entry> d = data(c);
        ArrayList<String>[] tiers = new ArrayList[6];
        for (int i = 0; i < 6; i++) tiers[i] = new ArrayList<String>();
        for (Entry e : d) {
            int t;
            if (e.name.equals(q)) t = 0;
            else if (e.name.startsWith(q + " ") || e.name.endsWith(" " + q)) t = 1;
            else if (e.words.contains("|" + q + "|")) t = 2;
            else if (e.name.startsWith(q)) t = 3;
            else if (e.words.contains("|" + q) || e.name.contains(" " + q) || e.words.contains(" " + q)) t = 4;
            else if (q.length() >= 3 && (e.name.contains(q) || e.words.contains(q))) t = 5;
            else continue;
            tiers[t].add(e.emoji);
        }
        for (ArrayList<String> t : tiers) for (String e : t) {
            if (out.size() >= max) return out;
            out.add(e);
        }
        return out;
    }

    // ------------------------------------------------------------------ routing

    /** The connection the keys use while the search bar is open, else null. */
    static InputConnection route() {
        EmojiSearch b = sBar.get();
        if (b == null || b.getParent() == null || !b.isAttachedToWindow()) return null;
        return b.conn;
    }

    static boolean active() {
        EmojiSearch b = sBar.get();
        return b != null && b.getParent() != null;
    }

    static EmojiSearch open(InputMethodService ims) {
        if (ims == null) return null;
        close();
        ClipChip.close(false);
        TranslateBar.close();
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        ViewParent rp = frame == null ? null : frame.getParent();
        if (!(rp instanceof LinearLayout)) return null;
        try {
            ToolsPanel.closeIfOpen();
            InfoPanel.closeIfOpen();
            SavedPanel.closeIfOpen();
            ClipPanel.closeIfOpen();
            VoicePanel.closeIfOpen();
        } catch (Throwable ignored) {
        }
        LinearLayout root = (LinearLayout) rp;
        EmojiSearch bar = new EmojiSearch(ims, Palette.get(ims));
        bar.setTag(TAG);
        root.addView(bar, root.indexOfChild(frame), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        sBar = new WeakReference<EmojiSearch>(bar);
        Modern.hideBarForTranslate(true);
        return bar;
    }

    static void close() {
        EmojiSearch b = sBar.get();
        sBar = new WeakReference<EmojiSearch>(null);
        if (b == null) return;
        ViewParent p = b.getParent();
        if (p instanceof ViewGroup) ((ViewGroup) p).removeView(b);
        Modern.hideBarForTranslate(false);
    }

    /** TestHook: type a query as if from the keys. */
    static void test(String q) {
        EmojiSearch b = sBar.get();
        if (b == null) return;
        Editable e = b.text;
        e.replace(0, e.length(), q);
        Selection.setSelection(e, e.length());
        android.util.Log.i("KBTEST", "emojisearch '" + q + "' -> " + TextUtils.join(" ", b.results));
    }

    // ------------------------------------------------------------------ instance
    private final InputMethodService ims;
    private final Palette pal;
    private final Editable text = new SpannableStringBuilder();
    private final TextView box;
    private final LinearLayout row;
    private final TextView empty;
    private final List<String> results = new ArrayList<String>();
    final Conn conn;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private EmojiSearch(InputMethodService ims, Palette pal) {
        super(ims);
        this.ims = ims;
        this.pal = pal;
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(6), dp(5), dp(6), dp(2));

        LinearLayout top = new LinearLayout(ims);
        top.setGravity(Gravity.CENTER_VERTICAL);
        ImageView back = new ImageView(ims);
        back.setScaleType(ImageView.ScaleType.CENTER);
        back.setImageDrawable(Ui.tinted(ims, "km_ic_back", pal.onSurface));
        if (Lang.en()) back.setRotation(180);
        back.setBackground(pal.clear(ims, 20));
        back.setTag("emojisearch_back");
        back.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                close();
            }
        });
        top.addView(back, new LayoutParams(dp(40), dp(40)));
        LinearLayout field = new LinearLayout(ims);
        field.setGravity(Gravity.CENTER_VERTICAL);
        field.setBackground(Ui.round(pal.surfaceVariant, dp(20)));
        field.setPadding(dp(12), 0, dp(12), 0);
        ImageView mag = new ImageView(ims);
        mag.setImageDrawable(Ui.tinted(ims, "km_ic_search", pal.onSurfaceVariant));
        field.addView(mag, new LayoutParams(dp(20), dp(20)));
        box = Ui.text(ims, "", 15, pal.onSurface, false);
        box.setSingleLine(true);
        box.setEllipsize(TextUtils.TruncateAt.START);
        box.setPadding(dp(8), 0, dp(4), 0);
        field.addView(box, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        LayoutParams fl = new LayoutParams(0, dp(40), 1f);
        fl.leftMargin = dp(4);
        fl.rightMargin = dp(4);
        top.addView(field, fl);
        addView(top, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)));

        FrameLayout res = new FrameLayout(ims);
        HorizontalScrollView hs = new HorizontalScrollView(ims);
        hs.setHorizontalScrollBarEnabled(false);
        row = new LinearLayout(ims);
        row.setGravity(Gravity.CENTER_VERTICAL);
        hs.addView(row);
        res.addView(hs, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        empty = Ui.text(ims, "", 13.5f, pal.onSurfaceVariant, false);
        empty.setGravity(Gravity.CENTER);
        res.addView(empty, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        addView(res, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50)));

        conn = new Conn(box);
        text.setSpan(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void afterTextChanged(Editable s) {
                update();
            }
        }, 0, 0, android.text.Spanned.SPAN_INCLUSIVE_INCLUSIVE);
        Selection.setSelection(text, 0);
        update();
        Lang.apply(this);
    }

    private void update() {
        String q = text.toString();
        if (q.length() == 0) {
            box.setText(Lang.t("جستجوی ایموجی… (فارسی یا English)"));
            box.setTextColor(pal.onSurfaceVariant);
        } else {
            box.setText(q + "│");
            box.setTextColor(pal.onSurface);
        }
        results.clear();
        if (q.trim().length() > 0) results.addAll(search(getContext(), q, 60));
        else results.addAll(ModernEmojiPanel.recents(getContext()));
        row.removeAllViews();
        for (final String e : results) {
            TextView t = new TextView(getContext());
            t.setText(e);
            t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 27);
            t.setGravity(Gravity.CENTER);
            t.setIncludeFontPadding(false);
            t.setBackground(pal.clear(getContext(), 22));
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    type(e);
                }
            });
            row.addView(t, new LayoutParams(dp(48), dp(48)));
        }
        if (results.isEmpty()) {
            empty.setText(Lang.t(q.trim().length() == 0 ? "یه کلمه بنویس، مثلاً «خنده» یا «قلب»" : "ایموجی‌ای پیدا نشد"));
            empty.setVisibility(VISIBLE);
        } else {
            empty.setVisibility(GONE);
        }
    }

    private void type(String e) {
        InputConnection ic = TranslateBar.real(ims);
        if (ic != null) ic.commitText(ModernEmojiPanel.qualified(e), 1);
        if (Modern.learningAllowed()) ModernEmojiPanel.pushRecent(getContext(), ModernEmojiPanel.norm(e));
    }

    /** What the keyboard writes into while the bar is open. */
    final class Conn extends BaseInputConnection {
        Conn(View target) {
            super(target, true);
        }

        @Override public Editable getEditable() {
            return text;
        }

        @Override public boolean commitText(CharSequence t, int pos) {
            if (t != null && t.toString().indexOf('\n') >= 0) {
                if (!results.isEmpty()) type(results.get(0));
                return true;
            }
            return super.commitText(t, pos);
        }

        @Override public boolean performEditorAction(int actionCode) {
            if (!results.isEmpty()) type(results.get(0));
            return true;
        }

        @Override public boolean sendKeyEvent(KeyEvent event) {
            if (event == null) return false;
            if (event.getAction() != KeyEvent.ACTION_DOWN) return true;
            int n = text.length();
            switch (event.getKeyCode()) {
                case KeyEvent.KEYCODE_DEL:
                    if (n > 0) {
                        int cut = Character.isLowSurrogate(text.charAt(n - 1)) && n > 1 ? n - 2 : n - 1;
                        text.delete(cut, n);
                    }
                    return true;
                case KeyEvent.KEYCODE_ENTER:
                case KeyEvent.KEYCODE_NUMPAD_ENTER:
                    if (!results.isEmpty()) type(results.get(0));
                    return true;
                default:
                    int ch = event.getUnicodeChar(event.getMetaState());
                    if (ch == 0) ch = event.getUnicodeChar();
                    if (ch > 0 && ch != '\n') {
                        commitText(new String(Character.toChars(ch)), 1);
                        return true;
                    }
                    return true;
            }
        }
    }
}
