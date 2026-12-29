package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.inputmethodservice.InputMethodService;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.InputType;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;

import java.text.BreakIterator;
import java.util.List;

/**
 * 3.20 – «کلیدبورد نو»: Klid Board's own keyboard, written from scratch (no code from the old Klid Board 2 base).
 * Input view = [suggestion / tools strip] over a {@link KbFrame} holding the {@link NxKeyboardView}; every panel
 * of the app (clipboard, quick info, voice, translate, emoji, saved texts) opens inside that frame. The overlay on
 * top draws key previews and long-press strips.
 */
public class NxIme extends InputMethodService implements NxKeyboardView.Listener, NxBar.Listener {
    /** What kind of field the keyboard is typing into. */
    public static final class Field {
        public boolean number, phone, email, url, password, multiline, noLearn, persian, capSentences;
        public int action = EditorInfo.IME_ACTION_NONE;
    }

    private final Handler h = new Handler(Looper.getMainLooper());
    private SharedPreferences sp;
    private FrameLayout root, frame;
    private LinearLayout col;
    private NxBar bar;
    private NxKeyboardView kb;
    private NxKeyboardView.Overlay overlay;
    private Field field = new Field();
    private String lang = "fa"; // fa | en
    private String kind = "fa";
    private boolean shift, caps;
    private long lastShiftTap;
    private boolean autoSpaced; // a suggestion just added a space after itself
    private int lastSpaceAt = -100;
    private String selBefore = "";
    private int delStart = -1, delEnd = -1;
    private String delBefore;

    @Override public void onCreate() {
        super.onCreate();
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        lang = sp.getString("nx_lang", "fa");
        try {
            Modern.onAppCreate(getApplication());
        } catch (Throwable ignored) {
        }
        NxDict.get(this);
        sInst = this;
        try {
            Modern.startClipboardWatcher(this);
        } catch (Throwable ignored) {
        }
    }

    NxLook.Theme theme() {
        return kb != null ? kb.theme() : NxLook.theme(this);
    }

    @Override public boolean onEvaluateFullscreenMode() {
        return false;
    }

    /** Every edit goes through the translate / emoji-search box while one of those is open. */
    @Override public InputConnection getCurrentInputConnection() {
        // 3.24: while the scratch pad is open the keys type into it
        InputConnection sc = NxScratch.connection();
        if (sc != null) return sc;
        return TranslateBar.route(this, super.getCurrentInputConnection());
    }

    @Override public View onCreateInputView() {
        root = new FrameLayout(this);
        root.setTag("nx_root");
        col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        bar = new NxBar(this);
        bar.setListener(this);
        col.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, Math.max(32, Math.min(56, sp.getInt("nx_bar_h", 44))))));
        frame = new KbFrame(this);
        kb = new NxKeyboardView(this);
        kb.setListener(this);
        frame.addView(kb, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        col.addView(frame, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(col, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        overlay = new NxKeyboardView.Overlay(this);
        root.addView(overlay, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        kb.overlay = overlay;
        Modern.bindNx(this, frame);
        // the tools strip steps aside while the translate / emoji-search bar sits above the keys
        col.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override public void onGlobalLayout() {
                boolean busy = TranslateBar.active() || EmojiSearch.active();
                // 3.23: «نوار هوشمند» can be switched off, like on the old keyboard
                int want = busy || !sp.getBoolean("sbarenable", true) ? View.GONE : View.VISIBLE;
                if (bar.getVisibility() != want) bar.setVisibility(want);
            }
        });
        applyLook();
        return root;
    }

    void applyLook() {
        if (kb == null) return;
        kb.reload();
        NxLook.Theme t = kb.theme();
        kb.setDrawBackground(false);
        bar.setTheme(t);
        try {
            ViewGroup.LayoutParams bl = bar.getLayoutParams();
            int h = Ui.dp(this, Math.max(32, Math.min(56, sp.getInt("nx_bar_h", 44))));
            if (bl != null && bl.height != h) {
                bl.height = h;
                bar.setLayoutParams(bl);
            }
        } catch (Throwable ignored) {
        }
        oneHanded();
        col.setBackground(new NxBack(this, t));
        setPage(kind);
    }

    /** One-handed mode: the keys shrink to the thumb's side; a strip on the other side flips or restores them. */
    private void oneHanded() {
        View oldSide = frame.findViewWithTag("nx_side");
        if (oldSide != null) frame.removeView(oldSide);
        String mode = sp.getString("nx_onehand", "off");
        FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) kb.getLayoutParams();
        if (mode.equals("off")) {
            lp.width = ViewGroup.LayoutParams.MATCH_PARENT;
            lp.gravity = android.view.Gravity.TOP;
            kb.setLayoutParams(lp);
            return;
        }
        final boolean right = mode.equals("right");
        int w = getResources().getDisplayMetrics().widthPixels;
        int kw = Math.round(w * sp.getInt("nx_onehand_pct", 82) / 100f);
        lp.width = kw;
        lp.gravity = (right ? android.view.Gravity.RIGHT : android.view.Gravity.LEFT) | android.view.Gravity.TOP;
        kb.setLayoutParams(lp);
        LinearLayout side = new LinearLayout(this);
        side.setTag("nx_side");
        side.setOrientation(LinearLayout.VERTICAL);
        side.setGravity(android.view.Gravity.CENTER);
        NxLook.Theme t = kb.theme();
        String[][] btns = {{right ? "km_nx_left" : "km_nx_right", "flip"}, {"km_s_unfold_more", "full"}};
        for (final String[] b : btns) {
            android.widget.ImageView iv = new android.widget.ImageView(this);
            iv.setImageDrawable(Ui.tinted(this, b[0], t.barIcon));
            iv.setPadding(Ui.dp(this, 10), Ui.dp(this, 10), Ui.dp(this, 10), Ui.dp(this, 10));
            iv.setTag("nx_side:" + b[1]);
            iv.setBackground(Ui.ripple(Ui.round(NxLook.argb(0x1E, t.text), Ui.dp(this, 16)), NxLook.argb(0x33, t.text)));
            if (b[1].equals("full")) iv.setRotation(90);
            iv.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP);
                    sp.edit().putString("nx_onehand", b[1].equals("full") ? "off" : right ? "left" : "right").apply();
                    applyLook();
                }
            });
            LinearLayout.LayoutParams bl = new LinearLayout.LayoutParams(Ui.dp(this, 46), Ui.dp(this, 46));
            bl.setMargins(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
            side.addView(iv, bl);
        }
        FrameLayout.LayoutParams sl = new FrameLayout.LayoutParams(w - kw, ViewGroup.LayoutParams.MATCH_PARENT,
                (right ? android.view.Gravity.LEFT : android.view.Gravity.RIGHT));
        frame.addView(side, 1, sl);
    }

    private void setPage(String k) {
        NxPopup.closeIfOpen(frame);
        kind = k;
        multiKey = null;
        multiTime = 0;
        if (!k.endsWith("_shift")) {
            shift = false;
            caps = false;
        }
        if (kb == null) return;
        kb.setPage(NxLayout.build(this, k, field));
        kb.setShift(shift, caps);
        kb.setSpaceLabel(k.startsWith("fa") ? "فارسی" : (k.startsWith("en") || k.startsWith("sym")) ? "English" : "");
    }

    // ------------------------------------------------------------------ field

    @Override public void onStartInputView(EditorInfo ei, boolean restarting) {
        super.onStartInputView(ei, restarting);
        Modern.bindNx(this, frame);
        try {
            Modern.onStartInput(this, ei);
        } catch (Throwable ignored) {
        }
        NxMenu.closeIfOpen(frame);
        NxPopup.closeIfOpen(frame);
        field = parse(ei);
        if (kb != null && sp.getBoolean("nx_dirty", false)) {
            sp.edit().putBoolean("nx_dirty", false).apply();
            applyLook();
        }
        shift = false;
        caps = false;
        autoSpaced = false;
        multiKey = null;
        multiTime = 0;
        String page;
        if (field.phone) page = "phone";
        else if (field.number) page = "num";
        else if (field.email || field.url || field.password) page = "en";
        else {
            // «زبان پیش‌فرض»: 1 Persian, 2 English, 3 the last one used
            String ls = sp.getString("langset", "3");
            if ("1".equals(ls)) lang = "fa";
            else if ("2".equals(ls)) lang = "en";
            else if (sp.getBoolean("nx_perapp", true) && ei != null && ei.packageName != null) {
                // 3.24: each app opens in the language last used there
                String l = sp.getString("nx_lang_app_" + ei.packageName, null);
                if ("fa".equals(l) || "en".equals(l)) lang = l;
            }
            page = lang;
        }
        setPage(page);
        if (kb != null) kb.setEnter(enterIcon(field.action));
        autoShift();
        updateSuggestions();
        offerClip();
        try {
            Modern.startClipboardWatcher(this);
            Modern.syncClip(this);
        } catch (Throwable ignored) {
        }
    }

    private long lastClipOffered;

    /** A text copied in the last minute is offered once as a chip in the strip (not in password fields). */
    private void offerClip() {
        if (bar == null || field.password || !sp.getBoolean("nx_clipchip", true)) return;
        try {
            android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip()) return;
            android.content.ClipDescription d = cm.getPrimaryClipDescription();
            long ts = d != null && android.os.Build.VERSION.SDK_INT >= 26 ? d.getTimestamp() : 0;
            if (ts == 0 || ts == lastClipOffered || System.currentTimeMillis() - ts > 60000) return;
            android.content.ClipData cd = cm.getPrimaryClip();
            CharSequence txt = cd == null || cd.getItemCount() == 0 ? null : cd.getItemAt(0).getText();
            if (txt == null || txt.length() == 0) return;
            lastClipOffered = ts;
            bar.showClip(txt.toString());
        } catch (Throwable ignored) {
        }
    }

    @Override public void onFinishInputView(boolean finishing) {
        NxScratch.close();
        flushStats();
        super.onFinishInputView(finishing);
        try {
            Modern.closePanels(null);
            NxMenu.closeIfOpen(frame);
            NxPopup.closeIfOpen(frame);
        } catch (Throwable ignored) {
        }
    }

    static Field parse(EditorInfo ei) {
        Field f = new Field();
        if (ei == null) return f;
        int t = ei.inputType;
        int cls = t & InputType.TYPE_MASK_CLASS, var = t & InputType.TYPE_MASK_VARIATION;
        f.number = cls == InputType.TYPE_CLASS_NUMBER || cls == InputType.TYPE_CLASS_DATETIME;
        f.phone = cls == InputType.TYPE_CLASS_PHONE;
        if (cls == InputType.TYPE_CLASS_TEXT) {
            f.email = var == InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS || var == InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS;
            f.url = var == InputType.TYPE_TEXT_VARIATION_URI;
            f.password = var == InputType.TYPE_TEXT_VARIATION_PASSWORD || var == InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
                    || var == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD;
            f.multiline = (t & InputType.TYPE_TEXT_FLAG_MULTI_LINE) != 0;
            f.capSentences = (t & InputType.TYPE_TEXT_FLAG_CAP_SENTENCES) != 0;
            f.noLearn = f.password || (t & InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS) != 0 && f.email;
        }
        if (cls == InputType.TYPE_CLASS_NUMBER && (t & InputType.TYPE_NUMBER_VARIATION_PASSWORD) != 0) f.password = true;
        f.noLearn |= f.password || (ei.imeOptions & 0x1000000) != 0; // IME_FLAG_NO_PERSONALIZED_LEARNING
        int act = ei.imeOptions & EditorInfo.IME_MASK_ACTION;
        boolean noEnterAction = (ei.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) != 0;
        f.action = noEnterAction || f.multiline && act != EditorInfo.IME_ACTION_SEND ? EditorInfo.IME_ACTION_NONE : act;
        return f;
    }

    static int enterIcon(int action) {
        switch (action) {
            case EditorInfo.IME_ACTION_SEARCH:
                return 1;
            case EditorInfo.IME_ACTION_SEND:
                return 2;
            case EditorInfo.IME_ACTION_NEXT:
                return 3;
            case EditorInfo.IME_ACTION_DONE:
                return 4;
            case EditorInfo.IME_ACTION_GO:
                return 5;
            default:
                return 0;
        }
    }

    private boolean learning() {
        return !field.noLearn && Modern.learningAllowed() && sp.getBoolean("nx_learn", true);
    }

    // ------------------------------------------------------------------ typing

    private String textBefore(int n) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return "";
        CharSequence s = ic.getTextBeforeCursor(n, 0);
        return s == null ? "" : s.toString();
    }

    static boolean wordChar(char c) {
        return Character.isLetterOrDigit(c) || c == '\u200C' || c == '\'' || (c >= 0x064B && c <= 0x0652) || c == 0x0670;
    }

    static int scriptOf(char c) {
        if (c >= 0x0600 && c <= 0x06FF && !(c >= 0x06F0 && c <= 0x06F9) && !(c >= 0x0660 && c <= 0x0669)) return 1; // fa/ar
        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) return 2; // latin
        return 0;
    }

    /** The word right before the cursor (letters, half-spaces, harakat), stopping at a script change. */
    private String currentWord() {
        String b = textBefore(48);
        int i = b.length();
        int script = 0;
        while (i > 0 && wordChar(b.charAt(i - 1))) {
            int s = scriptOf(b.charAt(i - 1));
            if (s != 0) {
                if (script == 0) script = s;
                else if (script != s) break;
            }
            i--;
        }
        return b.substring(i);
    }

    private void learnLastWord() {
        if (!learning()) return;
        String w = currentWord();
        if (w.length() >= 2 && !w.matches(".*\\d.*")) NxDict.get(this).learn(langOf(w), w);
    }

    private static String langOf(String w) {
        if (w != null) {
            for (int i = w.length() - 1; i >= 0; i--) {
                int s = scriptOf(w.charAt(i));
                if (s == 1) return "fa";
                if (s == 2) return "en";
            }
        }
        return "en";
    }

    private static boolean sentencePunct(String s) {
        return s.length() == 1 && ".,!?،؛:;؟)".contains(s);
    }

    @Override public void onText(String s) {
        multiKey = null;
        multiTime = 0;
        if (NxLayout.EMOJI_MARK.equals(s)) {
            onSpecial(NxLayout.EMOJI);
            return;
        }
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        if (autoSpaced && sentencePunct(s)) {
            // "word |" + "." → "word. " (the space a suggestion added moves after the punctuation)
            CharSequence b = ic.getTextBeforeCursor(1, 0);
            if (b != null && b.length() == 1 && b.charAt(0) == ' ') ic.deleteSurroundingText(1, 0);
            ic.commitText(s + (")".equals(s) || ":".equals(s) ? "" : " "), 1);
            autoSpaced = ")".equals(s) || ":".equals(s) ? false : true;
            afterEdit();
            return;
        }
        autoSpaced = false;
        if (sentencePunct(s) || s.equals("\n")) learnLastWord();
        String out = s;
        if (shift && !caps && kind.startsWith("en") && s.length() == 1 && Character.isLetter(s.charAt(0))) out = s.toUpperCase(java.util.Locale.US);
        // «سبک نوشتن» (bold, script… letters) – the old keyboard's writing style
        try {
            out = FancyText.map(this, out);
        } catch (Throwable ignored) {
        }
        // 3.24: typing a bracket or quote with text selected wraps the selection
        if (wrapSelection(ic, out)) {
            afterEdit();
            return;
        }
        ic.commitText(out, 1);
        if (shift && !caps && kind.equals("en_shift") && !sp.getBoolean("mcapsr", false)) {
            shift = false;
            setPage("en");
        } else if (shift && !caps && kind.equals("fa_shift")) {
            shift = false;
            setPage("fa");
        }
        afterEdit();
    }

    /** 3.24: ⇧ with Latin text selected: lower → Title → UPPER → lower, the selection stays. */
    private boolean cycleCase(InputConnection ic) {
        if (ic == null) return false;
        CharSequence sel = ic.getSelectedText(0);
        if (sel == null || sel.length() == 0 || !sel.toString().matches("(?s).*[A-Za-z].*")) return false;
        String t = sel.toString(), lo = t.toLowerCase(java.util.Locale.US), up = t.toUpperCase(java.util.Locale.US);
        String next;
        if (t.equals(lo)) {
            StringBuilder b = new StringBuilder(lo);
            for (int i = 0; i < b.length(); i++)
                if (Character.isLetter(b.charAt(i)) && (i == 0 || !Character.isLetter(b.charAt(i - 1)))) b.setCharAt(i, Character.toUpperCase(b.charAt(i)));
            next = b.toString();
            if (next.equals(t)) next = up;
        } else if (t.equals(up)) next = lo;
        else next = up;
        ExtractedText et = ic.getExtractedText(new ExtractedTextRequest(), 0);
        ic.beginBatchEdit();
        ic.commitText(next, 1);
        if (et != null) {
            int st = et.startOffset + Math.min(et.selectionStart, et.selectionEnd);
            ic.setSelection(st, st + next.length());
        }
        ic.endBatchEdit();
        return true;
    }

    /** «نیم‌فاصله‌ی خودکار»: «می روم » → «می‌روم », «کتاب ها » → «کتاب‌ها ». */
    private void autoHalfSpace(InputConnection ic) {
        if (!sp.getBoolean("nx_autozwnj", true) || field.password || field.email || field.url) return;
        try {
            String[] r = NxSmart.halfSpace(textBefore(48));
            if (r == null) return;
            ic.beginBatchEdit();
            ic.deleteSurroundingText(Integer.parseInt(r[0]), 0);
            ic.commitText(r[1], 1);
            ic.endBatchEdit();
        } catch (Throwable ignored) {
        }
    }

    /** Local typing statistics (Settings › typing): words typed, kept on the phone only. */
    private int pendingWords;

    private void countWord() {
        if (field.password) return;
        String b = textBefore(3);
        if (b.length() >= 2 && wordChar(b.charAt(b.length() - 2))) {
            pendingWords++;
            if (pendingWords >= 5) flushStats();
        }
    }

    void flushStats() {
        if (pendingWords == 0) return;
        SharedPreferences.Editor e = sp.edit().putInt("nx_stat_words", sp.getInt("nx_stat_words", 0) + pendingWords);
        if (sp.getLong("nx_stat_since", 0) == 0) e.putLong("nx_stat_since", System.currentTimeMillis());
        String day = new java.text.SimpleDateFormat("yyyyMMdd", java.util.Locale.US).format(new java.util.Date());
        if (!day.equals(sp.getString("nx_stat_day", ""))) e.putString("nx_stat_day", day).putInt("nx_stat_today", 0);
        e.putInt("nx_stat_today", (day.equals(sp.getString("nx_stat_day", "")) ? sp.getInt("nx_stat_today", 0) : 0) + pendingWords);
        e.apply();
        pendingWords = 0;
    }

    private static final String[][] WRAP = {{"(", ")"}, {"[", "]"}, {"{", "}"}, {"«", "»"}, {"\"", "\""}, {"'", "'"}, {"<", ">"}, {"*", "*"}, {"_", "_"}, {"`", "`"}};

    private boolean wrapSelection(InputConnection ic, String s) {
        if (!sp.getBoolean("nx_wrap", true)) return false;
        String close = null;
        for (String[] w : WRAP) if (w[0].equals(s)) close = w[1];
        if (close == null) return false;
        CharSequence sel = ic.getSelectedText(0);
        if (sel == null || sel.length() == 0) return false;
        ic.commitText(s + sel + close, 1);
        return true;
    }

    /** «تکمیل خودکار با فاصله»: space takes the likeliest completion of the word being typed. */
    private boolean autoComplete(InputConnection ic) {
        if (field.password || field.number || field.phone || field.email || field.url) return false;
        String w = currentWord();
        if (w.length() < 2) return false;
        List<String> s = NxDict.get(this).suggest(langOf(w), w, 3);
        if (s == null || s.isEmpty()) return false;
        String best = s.get(0);
        if (best.equals(w) || !best.startsWith(w)) return false;
        ic.beginBatchEdit();
        ic.deleteSurroundingText(w.length(), 0);
        ic.commitText(best + " ", 1);
        ic.endBatchEdit();
        return true;
    }

    /** Hook for the user's text shortcuts (Shortcuts: «typed word → expansion», checked on space only). */
    private boolean handleShortcuts(String s) {
        return false;
    }

    private void afterEdit() {
        autoShift();
        h.removeCallbacks(suggR);
        h.postDelayed(suggR, 30);
    }

    private final Runnable suggR = new Runnable() {
        @Override public void run() {
            updateSuggestions();
        }
    };

    private void updateSuggestions() {
        if (bar == null) return;
        if (field.password || field.number || field.phone || !sp.getBoolean("nx_suggest", true)) {
            bar.setSuggestions("", null, null);
            return;
        }
        String w = currentWord();
        // 3.24: «۱۲×۵=» → the result as a chip
        if (w.isEmpty() && sp.getBoolean("nx_math", true)) {
            String r = NxSmart.math(textBefore(40));
            if (r != null) {
                List<String> one = new java.util.ArrayList<String>();
                one.add(r);
                bar.setSuggestions("=", one, null);
                return;
            }
        }
        // 3.24 / 3.25: a number → grouped, Iranian card / phone / National ID / Sheba helpers, and words
        if (w.length() == 26 && (w.startsWith("IR") || w.startsWith("ir"))) {
            String sh = NxSmart.formatSheba(w);
            if (sh != null) {
                List<String> out = new java.util.ArrayList<String>();
                out.add(sh);
                try {
                    Brands.Brand sb = Brands.sheba(this, w);
                    String sn = sb == null ? null : (Lang.en() ? sb.en : sb.fa);
                    if (sn != null && !sn.isEmpty()) out.add("✓ " + sn);
                } catch (Throwable ignored) {
                }
                bar.setSuggestions(w, out, null);
                return;
            }
        }
        if (NxSmart.allDigits(w)) {
            List<String> nums = new java.util.ArrayList<String>();
            if (w.length() >= 4 && sp.getBoolean("nx_numwords", true)) {
                boolean faw = w.matches(".*[۰-۹٠-٩].*") || kind.startsWith("fa");
                try {
                    String lat = NxSmart.latinDigits(w);
                    String card = NxSmart.formatCard(w);
                    String phone = NxSmart.formatPhone(w);
                    if (card != null) {
                        nums.add(card);
                        try {
                            Brands.Brand b = Brands.card(this, lat);
                            String bn = b == null ? null : (Lang.en() ? b.en : b.fa);
                            if (bn != null && !bn.isEmpty()) nums.add("✓ " + bn);
                        } catch (Throwable ignored) {
                        }
                    } else if (phone != null) {
                        nums.add(phone);
                        nums.add(NxSmart.group(w, faw));
                    } else if (lat.length() <= 15) {
                        nums.add(NxSmart.group(w, faw));
                        if (lat.length() == 10 && NationalId.valid(lat)) {
                            nums.add("✓ " + Lang.t("کد ملی معتبر"));
                        } else {
                            nums.add(NxSmart.words(Long.parseLong(lat)));
                            if (lat.length() >= 5 && lat.endsWith("0")) nums.add(NxSmart.words(Long.parseLong(lat) / 10) + " تومان");
                        }
                    }
                } catch (Throwable ignored) {
                }
            }
            bar.setSuggestions(nums.isEmpty() ? "" : w, nums.isEmpty() ? null : nums, null);
            return;
        }
        if (w.isEmpty()) {
            bar.setSuggestions("", null, null);
            return;
        }
        List<String> s = NxDict.get(this).suggest(langOf(w), w, 3);
        // 3.24: typed on the wrong layout («hdvhk» → «ایران», «سشمپ» → «sang»)
        if (w.length() >= 3 && sp.getBoolean("nx_layoutfix", true)) {
            try {
                String fix = null;
                if (langOf(w).equals("en")) {
                    String f = NxSmart.toPersianLayout(w);
                    if (f != null && NxDict.get(this).known("fa", f) && !NxDict.get(this).known("en", w.toLowerCase(java.util.Locale.US))) fix = f;
                } else {
                    String f = NxSmart.toEnglishLayout(w);
                    if (f != null && NxDict.get(this).known("en", f) && !NxDict.get(this).known("fa", w)) fix = f;
                }
                if (fix != null) {
                    s = new java.util.ArrayList<String>(s);
                    s.remove(fix);
                    s.add(0, fix);
                    if (s.size() > 3) s = s.subList(0, 3);
                }
            } catch (Throwable ignored) {
            }
        }
        String emoji = null;
        if (sp.getBoolean("nx_emoji_sugg", true) && w.length() >= 2) {
            try {
                List<String> e = EmojiSearch.search(this, w, 1);
                if (e != null && !e.isEmpty()) emoji = e.get(0);
            } catch (Throwable ignored) {
            }
        }
        // the word itself (when it is not suggested) goes first, so a tap keeps exactly what was typed
        if (!s.contains(w) && w.length() >= 2) {
            s.add(0, w);
            if (s.size() > 3) s = s.subList(0, 3);
            // keep the likeliest completion in the middle
            if (s.size() >= 2) {
                String typed = s.remove(0);
                s.add(1, typed);
            }
        }
        bar.setSuggestions(w, s, emoji);
    }

    @Override public void onSuggestion(String word, boolean emoji) {
        multiKey = null;
        multiTime = 0;
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        if (emoji) {
            ic.commitText(word, 1);
            afterEdit();
            return;
        }
        if (word != null && word.startsWith("✓ ")) return;
        String w = currentWord();
        ic.beginBatchEdit();
        if (!w.isEmpty()) ic.deleteSurroundingText(w.length(), 0);
        ic.commitText(word + " ", 1);
        ic.endBatchEdit();
        if (learning()) NxDict.get(this).learn(langOf(word), word);
        autoSpaced = true;
        if (shift && !caps) {
            shift = false;
            if (kind.equals("en_shift")) setPage("en");
        }
        afterEdit();
    }

    private void autoShift() {
        if (kb == null || caps || !kind.startsWith("en")) return;
        boolean want = false;
        if (sp.getBoolean("nx_autocap", true)) {
            InputConnection ic = getCurrentInputConnection();
            EditorInfo ei = getCurrentInputEditorInfo();
            if (ic != null && ei != null && (ei.inputType & InputType.TYPE_MASK_CLASS) == InputType.TYPE_CLASS_TEXT && !field.email && !field.url && !field.password) {
                try {
                    want = ic.getCursorCapsMode(ei.inputType) != 0;
                } catch (Throwable ignored) {
                }
            }
        }
        if (want != shift) {
            shift = want;
            setPage(want ? "en_shift" : "en");
        }
    }

    private void deleteOne(InputConnection ic) {
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) {
            ic.commitText("", 1);
            return;
        }
        String b = textBefore(24);
        if (b.isEmpty()) {
            sendDownUpKeyEvents(KeyEvent.KEYCODE_DEL);
            return;
        }
        // a half-space is its own character for the user (the break iterator glues it to the letter before)
        char last = b.charAt(b.length() - 1);
        if (last == '\u200C' || last == '\u200F' || last == '\u200E') {
            ic.deleteSurroundingText(1, 0);
            return;
        }
        // one whole character: an emoji with skin tone / ZWJ family, a surrogate pair, or one letter
        BreakIterator it = BreakIterator.getCharacterInstance();
        it.setText(b);
        int end = it.last();
        int start = it.previous();
        int n = start == BreakIterator.DONE ? 1 : end - start;
        ic.deleteSurroundingText(Math.max(1, n), 0);
    }

    @Override public void onSpecial(int code) {
        multiKey = null;
        multiTime = 0;
        InputConnection ic = getCurrentInputConnection();
        switch (code) {
            case NxLayout.DEL:
                if (ic == null) return;
                autoSpaced = false;
                deleteOne(ic);
                afterEdit();
                break;
            case NxLayout.SPACE:
                if (ic == null) return;
                if (kind.equals("fa_shift") && sp.getBoolean("km_zwnj_shift", true)) {
                    // «نیم‌فاصله با شیفت + فاصله»
                    ic.commitText("\u200C", 1);
                    setPage("fa");
                    afterEdit();
                    return;
                }
                if (sp.getBoolean("sbarautocomp", false) && autoComplete(ic)) {
                    afterEdit();
                    return;
                }
                if (sp.getBoolean("mssym", true) && (kind.startsWith("sym") || kind.startsWith("fasym"))) {
                    // «برگشت خودکار از صفحه‌ی نمادها»
                    ic.commitText(" ", 1);
                    setPage(lang);
                    autoShift();
                    afterEdit();
                    return;
                }
                learnLastWord();
                if (expandShortcut(ic)) {
                    afterEdit();
                    return;
                }
                if (sp.getBoolean("nx_dblspace", true)) {
                    String b = textBefore(2);
                    long now = SystemClock.uptimeMillis();
                    if (b.length() == 2 && b.charAt(1) == ' ' && wordChar(b.charAt(0)) && now - lastSpaceTime < 600) {
                        ic.deleteSurroundingText(1, 0);
                        ic.commitText(". ", 1);
                        lastSpaceTime = 0;
                        afterEdit();
                        return;
                    }
                    lastSpaceTime = now;
                }
                autoSpaced = false;
                ic.commitText(" ", 1);
                autoHalfSpace(ic);
                countWord();
                afterEdit();
                break;
            case NxLayout.ENTER:
                if (ic == null) return;
                learnLastWord();
                autoSpaced = false;
                if (field.action != EditorInfo.IME_ACTION_NONE && field.action != EditorInfo.IME_ACTION_UNSPECIFIED) {
                    ic.performEditorAction(field.action);
                } else {
                    EditorInfo ei = getCurrentInputEditorInfo();
                    if (ei != null && (ei.inputType & InputType.TYPE_MASK_CLASS) == InputType.TYPE_NULL) sendDownUpKeyEvents(KeyEvent.KEYCODE_ENTER);
                    else ic.commitText("\n", 1);
                }
                afterEdit();
                break;
            case NxLayout.SHIFT: {
                if (cycleCase(ic)) break;
                long now = SystemClock.uptimeMillis();
                if (caps) {
                    caps = false;
                    shift = false;
                } else if (shift && now - lastShiftTap < 380) {
                    caps = true;
                } else shift = !shift;
                lastShiftTap = now;
                String base = kind.startsWith("fa") ? "fa" : "en";
                setPage(shift || caps ? base + "_shift" : base);
                break;
            }
            case NxLayout.SYM:
                shift = caps = false;
                setPage(lang.equals("fa") ? "fasym" : "sym");
                break;
            case NxLayout.MORE_SYM: {
                // next of the six symbol pages (after the last, back to the first)
                String base = kind.startsWith("fa") ? "fasym" : "sym";
                String tail = kind.startsWith(base) ? kind.substring(base.length()) : "";
                int n = 1;
                try {
                    n = tail.isEmpty() ? 1 : Integer.parseInt(tail);
                } catch (Throwable ignored) {
                }
                n = n % NxLayout.SYM_PAGES + 1;
                setPage(n == 1 ? base : base + n);
                break;
            }
            case NxLayout.ABC:
                shift = caps = false;
                setPage(field.email || field.url || field.password ? "en" : lang);
                autoShift();
                break;
            case NxLayout.LANG:
                lang = lang.equals("fa") ? "en" : "fa";
                SharedPreferences.Editor le = sp.edit().putString("nx_lang", lang);
                EditorInfo lei = getCurrentInputEditorInfo();
                if (lei != null && lei.packageName != null) le.putString("nx_lang_app_" + lei.packageName, lang);
                le.apply();
                shift = caps = false;
                autoSpaced = false;
                setPage(lang);
                autoShift();
                updateSuggestions();
                break;
            case NxLayout.ZWNJ:
                if (ic != null) ic.commitText("\u200C", 1);
                afterEdit();
                break;
            case NxLayout.LEFT:
                sendDownUpKeyEvents(KeyEvent.KEYCODE_DPAD_LEFT);
                break;
            case NxLayout.RIGHT:
                sendDownUpKeyEvents(KeyEvent.KEYCODE_DPAD_RIGHT);
                break;
            case NxLayout.EMOJI:
                onTool("emoji");
                break;
            case NxLayout.CLIP:
                onTool("clip");
                break;
            case NxLayout.NUM_PAD:
                setPage(field != null && field.phone ? "phone" : "num");
                break;
        }
    }

    private long lastSpaceTime;

    InputConnection realConnection() {
        return super.getCurrentInputConnection();
    }

    // ------------------------------------------------------------------ 3.23: the old keyboard's typing options

    private String multiKey;
    private int multiIdx;
    private long multiTime;

    @Override public void onMulti(NxLayout.Key k) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        int[] cps = k.multi.codePoints().toArray();
        long now = SystemClock.uptimeMillis();
        if (k.multi.equals(multiKey) && now - multiTime < 900) {
            multiIdx = (multiIdx + 1) % cps.length;
            ic.beginBatchEdit();
            ic.deleteSurroundingText(1, 0);
            ic.commitText(new String(Character.toChars(cps[multiIdx])), 1);
            ic.endBatchEdit();
        } else {
            multiIdx = 0;
            ic.commitText(new String(Character.toChars(cps[0])), 1);
        }
        multiKey = k.multi;
        multiTime = now;
        afterEdit();
    }

    @Override public void onDoubleTap(NxLayout.Key k) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        String alt = k.hint != null ? k.hint : k.more[0];
        if (NxLayout.EMOJI_MARK.equals(alt)) return;
        ic.beginBatchEdit();
        CharSequence b = ic.getTextBeforeCursor(k.text == null ? 1 : k.text.length(), 0);
        if (b != null && k.text != null && b.toString().equals(k.text)) ic.deleteSurroundingText(k.text.length(), 0);
        ic.commitText(alt, 1);
        ic.endBatchEdit();
        afterEdit();
    }

    /** Old «میان‌برهای سوییپ»: 1 nothing, 2 period, 3 enter, 4 space, 5 delete, 6 close, 7 language, 8 question mark, 9 numbers. */
    @Override public boolean onSwipe(int dir) {
        if (dir < 0) {
            requestHideSelf(0);
            return true;
        }
        String key = dir == 0 ? "swipup" : dir == 1 ? "swipdown" : dir == 2 ? "swipleft" : "swipright";
        String v = sp.getString(key, "1");
        InputConnection ic = getCurrentInputConnection();
        switch (v) {
            case "2":
                onText(kind.startsWith("fa") ? "." : ".");
                return true;
            case "3":
                onSpecial(NxLayout.ENTER);
                return true;
            case "4":
                onSpecial(NxLayout.SPACE);
                return true;
            case "5":
                if (ic != null) deleteOne(ic);
                afterEdit();
                return true;
            case "6":
                requestHideSelf(0);
                return true;
            case "7":
                onSpecial(NxLayout.LANG);
                return true;
            case "8":
                onText(kind.startsWith("fa") ? "؟" : "?");
                return true;
            case "9":
                onSpecial(NxLayout.SYM);
                return true;
        }
        return false;
    }

    /** «جابه‌جایی مکان‌نما با دکمه‌ی صدا». */
    @Override public boolean onKeyDown(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN) && isInputViewShown()
                && sp.getBoolean("volumecontrol", false)) {
            boolean rtl = kind.startsWith("fa");
            boolean right = keyCode == KeyEvent.KEYCODE_VOLUME_UP;
            sendDownUpKeyEvents(right != rtl ? KeyEvent.KEYCODE_DPAD_RIGHT : KeyEvent.KEYCODE_DPAD_LEFT);
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override public boolean onKeyUp(int keyCode, KeyEvent event) {
        if ((keyCode == KeyEvent.KEYCODE_VOLUME_UP || keyCode == KeyEvent.KEYCODE_VOLUME_DOWN) && isInputViewShown()
                && sp.getBoolean("volumecontrol", false)) return true;
        return super.onKeyUp(keyCode, event);
    }

    /** The user's text shortcuts (Settings › shortcuts): «word» + space → its expansion. */
    private boolean expandShortcut(InputConnection ic) {
        try {
            String w = currentWord();
            if (w.length() < 2) return false;
            if (!Shortcuts.on(this)) return false;
            Shortcuts.Item it = Shortcuts.match(this, w);
            String exp = it == null ? null : NxSmart.vars(this, it.text);
            if (exp == null) return false;
            ic.beginBatchEdit();
            ic.deleteSurroundingText(w.length(), 0);
            ic.commitText(exp + " ", 1);
            ic.endBatchEdit();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    @Override public void onLongSpecial(int code) {
        switch (code) {
            case NxLayout.LANG:
            case NxLayout.SPACE: {
                InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                if (imm != null) imm.showInputMethodPicker();
                break;
            }
            case NxLayout.ENTER:
                try {
                    SavedPanel.open(kb);
                } catch (Throwable ignored) {
                }
                break;
            case NxLayout.SHIFT:
                caps = true;
                shift = true;
                setPage((kind.startsWith("fa") ? "fa" : "en") + "_shift");
                break;
            case NxLayout.SYM:
                if (kind.equals("num") || kind.equals("phone")) {
                    shift = caps = false;
                    setPage(lang.equals("fa") ? "fasym" : "sym");
                } else {
                    setPage("num");
                }
                break;
            case NxLayout.NUM_PAD:
                setPage(field != null && field.phone ? "phone" : "num");
                break;
            case NxLayout.MORE_SYM: {
                // 3.24: hold n/14 = the page before
                String base = kind.startsWith("fa") ? "fasym" : "sym";
                String tail = kind.startsWith(base) ? kind.substring(base.length()) : "";
                int n = 1;
                try {
                    n = tail.isEmpty() ? 1 : Integer.parseInt(tail);
                } catch (Throwable ignored) {
                }
                n = n <= 1 ? NxLayout.SYM_PAGES : n - 1;
                setPage(n == 1 ? base : base + n);
                break;
            }
            case NxLayout.ZWNJ:
                onTool("emoji");
                break;
        }
    }

    @Override public boolean onPersistPopup(NxLayout.Key k) {
        if (frame == null || k == null || k.popupType == 0) return false;
        NxPopup.show(this, frame, k.popupType, kind.startsWith("fa"), theme());
        return true;
    }

    @Override public void onCursor(int dx) {
        int n = Math.abs(dx);
        // in Persian text the field itself moves the caret the way the finger goes
        int key = dx > 0 ? KeyEvent.KEYCODE_DPAD_RIGHT : KeyEvent.KEYCODE_DPAD_LEFT;
        for (int i = 0; i < n; i++) sendDownUpKeyEvents(key);
    }

    @Override public void onDeleteWords(int words, boolean done) {
        InputConnection ic = getCurrentInputConnection();
        if (ic == null) return;
        ExtractedText et = null;
        try {
            et = ic.getExtractedText(new ExtractedTextRequest(), 0);
        } catch (Throwable ignored) {
        }
        if (delEnd < 0) {
            if (et == null) return;
            delEnd = et.startOffset + Math.max(et.selectionStart, et.selectionEnd);
            delBefore = textBefore(400); // read once: while we select, "before the cursor" moves with the selection
        }
        if (done) {
            if (words > 0 && delStart >= 0) {
                ic.setSelection(delStart, delEnd);
                ic.commitText("", 1);
            } else ic.setSelection(delEnd, delEnd);
            delStart = delEnd = -1;
            delBefore = null;
            afterEdit();
            return;
        }
        if (words <= 0) {
            ic.setSelection(delEnd, delEnd);
            delStart = -1;
            return;
        }
        String b = delBefore == null ? "" : delBefore;
        int i = b.length();
        for (int k = 0; k < words && i > 0; k++) {
            while (i > 0 && !wordChar(b.charAt(i - 1))) i--;
            while (i > 0 && wordChar(b.charAt(i - 1))) i--;
        }
        int absStart = delEnd - (b.length() - i);
        if (absStart < 0) absStart = 0;
        delStart = Math.min(absStart, delEnd);
        ic.setSelection(delStart, delEnd);
    }

    @Override public void onUpdateSelection(int os, int oe, int ns, int ne, int cs, int ce) {
        super.onUpdateSelection(os, oe, ns, ne, cs, ce);
        if (delStart >= 0) return; // our own selection while sliding on backspace
        if (ns != oe + 1 && ns != oe) autoSpaced = false;
        h.removeCallbacks(suggR);
        h.postDelayed(suggR, 40);
        if (ns == ne) h.post(new Runnable() {
            @Override public void run() {
                autoShift();
            }
        });
    }

    // ------------------------------------------------------------------ tools

    @Override public void onTool(String id) {
        if (frame == null) return;
        NxPopup.closeIfOpen(frame);
        Modern.bindNx(this, frame);
        try {
            switch (id) {
                case "voice":
                    VoicePanel.open(this);
                    break;
                case "tr":
                    if (TranslateBar.active()) TranslateBar.close();
                    else TranslateBar.open(this);
                    break;
                case "info":
                    InfoPanel.toggle(this);
                    break;
                case "clip":
                    ClipPanel.open(this);
                    break;
                case "emoji": {
                    View old = frame.findViewWithTag("km_emoji_panel");
                    if (old != null) {
                        frame.removeView(old);
                        break;
                    }
                    Modern.closePanels("emoji");
                    NxMenu.closeIfOpen(frame);
                    ModernEmojiPanel.openInFrame(frame, new Runnable() {
                        @Override public void run() {
                            View e = frame.findViewWithTag("km_emoji_panel");
                            if (e != null) frame.removeView(e);
                        }
                    });
                    break;
                }
                case "menu":
                    NxMenu.toggle(this, frame);
                    break;
                case "edit":
                    NxEdit.toggle(this, frame);
                    break;
                case "saved":
                    SavedPanel.open(kb);
                    break;
                case "search":
                    Modern.googleSearch(this);
                    break;
                case "onehand": {
                    String cur = sp.getString("nx_onehand", "off");
                    sp.edit().putString("nx_onehand", cur.equals("off") ? "right" : "off").apply();
                    applyLook();
                    break;
                }
                case "hide":
                    requestHideSelf(0);
                    break;
                // 3.24: the old keyboard's tools, on the new keyboard too
                case "style":
                case "fantezi":
                case "erab":
                case "sep":
                case "date":
                case "qr":
                case "finglish":
                case "incognito":
                case "auth":
                    NxMenu.closeIfOpen(frame);
                    ToolsPanel.openPage(id);
                    break;
                case "scratch":
                    if (!NxScratch.active()) Modern.closePanels("scratch");
                    NxScratch.toggle(this, col);
                    break;
                case "selall":
                case "copy":
                case "cut":
                case "paste":
                case "undo":
                case "redo":
                case "paste_plain":
                case "share":
                case "numpad":
                case "clear_clip":
                case "digit_conv":
                case "case_cycle":
                    menuAction(id);
                    break;
            }
        } catch (Throwable t) {
            android.util.Log.e("KlidNx", "tool " + id, t);
        }
    }

    void menuAction(String id) {
        InputConnection ic = getCurrentInputConnection();
        switch (id) {
            case "selall":
                if (ic != null) ic.performContextMenuAction(android.R.id.selectAll);
                return;
            case "copy":
                if (ic != null) ic.performContextMenuAction(android.R.id.copy);
                return;
            case "cut":
                if (ic != null) ic.performContextMenuAction(android.R.id.cut);
                return;
            case "paste":
                if (ic != null) ic.performContextMenuAction(android.R.id.paste);
                return;
            case "paste_plain": {
                if (ic == null) return;
                try {
                    android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    if (cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0) {
                        CharSequence txt = cm.getPrimaryClip().getItemAt(0).coerceToText(this);
                        if (txt != null && txt.length() > 0) {
                            ic.commitText(txt.toString(), 1);
                            afterEdit();
                        }
                    }
                } catch (Throwable ignored) {
                }
                return;
            }
            case "clear_clip": {
                try {
                    android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
                    if (cm != null) {
                        if (android.os.Build.VERSION.SDK_INT >= 28) cm.clearPrimaryClip();
                        else cm.setPrimaryClip(android.content.ClipData.newPlainText("", ""));
                        Lang.toast(this, "کلیپ‌بورد پاک شد", android.widget.Toast.LENGTH_SHORT).show();
                    }
                } catch (Throwable ignored) {
                }
                return;
            }
            case "share": {
                if (ic == null) return;
                try {
                    CharSequence sel = ic.getSelectedText(0);
                    String txt = sel != null && sel.length() > 0 ? sel.toString() : null;
                    if (txt == null) {
                        ExtractedText et = ic.getExtractedText(new ExtractedTextRequest(), 0);
                        if (et != null && et.text != null && et.text.length() > 0) txt = et.text.toString();
                    }
                    if (txt != null && !txt.isEmpty()) {
                        Intent sh = new Intent(Intent.ACTION_SEND);
                        sh.setType("text/plain");
                        sh.putExtra(Intent.EXTRA_TEXT, txt);
                        Intent ch = Intent.createChooser(sh, Lang.t("اشتراک متن"));
                        ch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        startActivity(ch);
                        requestHideSelf(0);
                    }
                } catch (Throwable ignored) {
                }
                return;
            }
            case "numpad":
                setPage(field != null && field.phone ? "phone" : "num");
                return;
            case "digit_conv": {
                if (ic == null) return;
                CharSequence sel = ic.getSelectedText(0);
                if (sel != null && sel.length() > 0) {
                    String orig = sel.toString();
                    String conv = NxSmart.toggleDigits(orig);
                    if (!conv.equals(orig)) {
                        ExtractedText et = ic.getExtractedText(new ExtractedTextRequest(), 0);
                        ic.beginBatchEdit();
                        ic.commitText(conv, 1);
                        if (et != null) {
                            int st = et.startOffset + Math.min(et.selectionStart, et.selectionEnd);
                            ic.setSelection(st, st + conv.length());
                        }
                        ic.endBatchEdit();
                        afterEdit();
                    }
                } else {
                    String w = currentWord();
                    String conv = NxSmart.toggleDigits(w);
                    if (!w.isEmpty() && !conv.equals(w)) {
                        ic.beginBatchEdit();
                        ic.deleteSurroundingText(w.length(), 0);
                        ic.commitText(conv, 1);
                        ic.endBatchEdit();
                        afterEdit();
                    }
                }
                return;
            }
            case "case_cycle":
                if (cycleCase(ic)) afterEdit();
                return;
            case "undo":
                if (ic != null) {
                    long t = SystemClock.uptimeMillis();
                    ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_Z, 0, KeyEvent.META_CTRL_ON | KeyEvent.META_CTRL_LEFT_ON));
                    ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, KeyEvent.KEYCODE_Z, 0, KeyEvent.META_CTRL_ON | KeyEvent.META_CTRL_LEFT_ON));
                }
                return;
            case "redo":
                if (ic != null) {
                    long t = SystemClock.uptimeMillis();
                    int meta = KeyEvent.META_CTRL_ON | KeyEvent.META_CTRL_LEFT_ON | KeyEvent.META_SHIFT_ON | KeyEvent.META_SHIFT_LEFT_ON;
                    ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, KeyEvent.KEYCODE_Z, 0, meta));
                    ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, KeyEvent.KEYCODE_Z, 0, meta));
                }
                return;
            case "search":
                Modern.googleSearch(this);
                return;
            case "look":
                open(NxActivity.class, "look");
                return;
            case "settings":
                open(NxActivity.class, null);
                return;
            default:
                onTool(id);
        }
    }

    void openSettingsPage(String page) {
        open(NxActivity.class, page);
    }

    private void open(Class<?> c, String page) {
        try {
            Intent i = new Intent(this, c);
            if (page != null) i.putExtra("page", page);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            requestHideSelf(0);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ test hook

    void test(String what) {
        if (what.equals("keys") && kb != null && kb.page() != null) {
            int[] loc = new int[2];
            kb.getLocationOnScreen(loc);
            StringBuilder b = new StringBuilder();
            for (NxLayout.Key k : kb.page().all()) {
                String id = k.code != 0 ? "#" + k.code : k.text;
                b.append(id).append('@').append(Math.round(loc[0] + k.x + k.kw / 2)).append(',').append(Math.round(loc[1] + k.y + k.kh / 2)).append(' ');
            }
            android.util.Log.i("KBTEST", "nxkeys " + kind + " " + b);
            return;
        }
        if (what.startsWith("page:")) setPage(what.substring(5));
        else if (what.equals("reload")) applyLook();
        else if (what.equals("clear")) {
            InputConnection ic = getCurrentInputConnection();
            if (ic != null) ic.deleteSurroundingText(10000, 10000);
            afterEdit();
        }
        else if (what.startsWith("type:")) {
            for (char ch : what.substring(5).toCharArray()) onText(String.valueOf(ch));
        } else if (what.startsWith("special:")) onSpecial(Integer.parseInt(what.substring(8)));
        else if (what.startsWith("tool:")) onTool(what.substring(5));
        else if (what.startsWith("sugg:")) {
            View v = bar.findViewWithTag("nx_sugg:" + what.substring(5));
            if (v != null) v.performClick();
        }
    }

    String state() {
        String w = currentWord();
        return "kind=" + kind + " lang=" + lang + " shift=" + shift + " caps=" + caps + " word=" + w + " before=" + textBefore(40).replace('\n', '⏎')
                + " sugg=" + (bar != null && bar.showingSuggestions());
    }

    static NxIme sInst;

    @Override public void onWindowShown() {
        super.onWindowShown();
        sInst = this;
        try {
            AppLock.onKeyboardShown(this);
        } catch (Throwable ignored) {
        }
    }

    @Override public void onWindowHidden() {
        super.onWindowHidden();
        try {
            Modern.onWindowHidden(this);
        } catch (Throwable ignored) {
        }
    }
}
