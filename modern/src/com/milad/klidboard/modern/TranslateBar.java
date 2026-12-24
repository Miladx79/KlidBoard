package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.inputmethodservice.InputMethodService;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.text.BreakIterator;

/**
 * «ترجمه‌ی متن» (3.6.2), Gboard-style translate mode.
 *
 * <p>Before 3.6.2 the translate page was a panel drawn over the keys (KbFrame) with a text box that only
 * <i>looked</i> like an input: the keys were hidden under the page and nothing could be typed into it, so with an
 * empty app field «ترجمه» found no text and only showed a toast (which some phones never show) – the button
 * "did nothing".
 *
 * <p>Now the translate bar replaces the smart bar above the <b>visible</b> keyboard and has its own text buffer.
 * While it is open {@code KlidBoardMain.getCurrentInputConnection()} (smali override, see {@link #route}) returns
 * {@link BoxConnection}, so every key the keyboard sends – letters, space, backspace, cursor keys, emoji, the
 * Persian/English switch (a keyboard change, not an edit) – lands in the bar's box and not in the app's field.
 * Enter / the field's action key translates. «جایگذاری» writes the translation into the app (replacing the text the
 * box was filled from, or at the cursor) and closes the bar.
 *
 * <p>All colours come from {@link Palette}.
 */
public final class TranslateBar extends LinearLayout {
    static final String TAG = "km_translate_bar";
    static final String PICKER_TAG = "km_translate_picker";

    private static WeakReference<TranslateBar> sBar = new WeakReference<TranslateBar>(null);
    private static boolean sBypass;

    // ------------------------------------------------------------------ routing (called from smali)

    /**
     * KlidBoardMain.getCurrentInputConnection() = route(this, super.getCurrentInputConnection()).
     * While the bar is open every edit goes to the bar's own box.
     */
    public static InputConnection route(InputMethodService ims, InputConnection real) {
        if (sBypass) return real;
        InputConnection es = EmojiSearch.route();
        if (es != null) return es;
        TranslateBar b = sBar.get();
        if (b == null || b.getParent() == null || !b.isAttachedToWindow()) return real;
        return b.conn;
    }

    /** The app's own input connection, even while the bar is open. */
    static InputConnection real(InputMethodService ims) {
        if (ims == null) return null;
        sBypass = true;
        try {
            return ims.getCurrentInputConnection();
        } finally {
            sBypass = false;
        }
    }

    static boolean active() {
        TranslateBar b = sBar.get();
        return b != null && b.getParent() != null;
    }

    static TranslateBar current() {
        return active() ? sBar.get() : null;
    }

    /** Opens translate mode above the keyboard. The box starts with the app's selected text, else its whole text. */
    static TranslateBar open(InputMethodService ims) {
        if (ims == null) return null;
        close();
        ClipChip.close(false);
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        ViewParent rp = frame == null ? null : frame.getParent();
        if (!(rp instanceof LinearLayout)) return null;
        LinearLayout root = (LinearLayout) rp;
        try {
            ToolsPanel.closeIfOpen();
            InfoPanel.closeIfOpen();
            SavedPanel.closeIfOpen();
            ClipPanel.closeIfOpen();
            VoicePanel.closeIfOpen();
        } catch (Throwable ignored) {
        }
        // a composing word (multi-tap layouts) is finished in the app before keys are taken over
        String prefill = null;
        int source = SRC_NONE;
        InputConnection ic = real(ims);
        if (ic != null) {
            try {
                ic.finishComposingText();
                CharSequence sel = ic.getSelectedText(0);
                if (sel != null && sel.toString().trim().length() > 0) {
                    prefill = sel.toString();
                    source = SRC_SELECTION;
                } else {
                    CharSequence b = ic.getTextBeforeCursor(MAX_CHARS, 0), a = ic.getTextAfterCursor(MAX_CHARS, 0);
                    String all = (b == null ? "" : b.toString()) + (a == null ? "" : a.toString());
                    if (all.trim().length() > 0 && all.length() < MAX_CHARS) {
                        prefill = all;
                        source = SRC_FIELD;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        TranslateBar bar = new TranslateBar(ims, Palette.get(ims));
        bar.setTag(TAG);
        root.addView(bar, root.indexOfChild(frame), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));
        sBar = new WeakReference<TranslateBar>(bar);
        Modern.hideBarForTranslate(true);
        if (prefill != null) {
            bar.source = source;
            bar.prefill = prefill;
            Editable e = bar.box.getEditableText();
            e.replace(0, e.length(), prefill);
            // selected, so the first key replaces it and Delete clears it
            Selection.setSelection(e, 0, e.length());
        }
        return bar;
    }

    static void close() {
        TranslateBar b = sBar.get();
        sBar = new WeakReference<TranslateBar>(null);
        closePicker();
        if (b == null) return;
        b.closed = true;
        try {
            b.conn.finishComposingText();
        } catch (Throwable ignored) {
        }
        ViewParent p = b.getParent();
        if (p instanceof ViewGroup) ((ViewGroup) p).removeView(b);
        Modern.hideBarForTranslate(false);
    }

    // ------------------------------------------------------------------ instance

    static final int MAX_CHARS = 4500;
    static final int SRC_NONE = 0, SRC_SELECTION = 1, SRC_FIELD = 2;
    static final String ST_IDLE = "idle", ST_LOADING = "loading", ST_OK = "ok", ST_ERROR = "error", ST_NOTEXT = "notext";

    private final InputMethodService ims;
    final Palette pal;
    final Box box;
    final BoxConnection conn;
    final TextView result, go, paste, fromChip, toChip, swap;
    final ImageView closeBtn;
    private final SharedPreferences sp;
    String from, to;
    /** The text the box was filled from (SRC_SELECTION / SRC_FIELD), to replace it on «جایگذاری». */
    int source = SRC_NONE;
    String prefill;
    String translated, detected, status = ST_IDLE;
    private int requestId;
    private boolean closed;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private TranslateBar(InputMethodService ims, Palette pal) {
        super(ims);
        this.ims = ims;
        this.pal = pal;
        sp = PreferenceManager.getDefaultSharedPreferences(ims);
        from = sp.getString("km_tr_from", "auto");
        to = sp.getString("km_tr_to", Lang.en() ? "fa" : "en");
        if (!"auto".equals(from) && !"fng".equals(from) && idx(from) < 0) from = "auto";
        if (idx(to) < 0) to = "en";
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(6), dp(4), dp(6), dp(4));
        final boolean fa = !Lang.en();

        // row 1: languages «از ⇄ به» + close
        LinearLayout langs = new LinearLayout(ims);
        langs.setGravity(Gravity.CENTER_VERTICAL);
        closeBtn = new ImageView(ims);
        closeBtn.setScaleType(ImageView.ScaleType.CENTER);
        closeBtn.setBackground(pal.clear(ims, 18));
        closeBtn.setImageDrawable(Ui.tinted(ims, "km_ic_close", pal.onSurface));
        closeBtn.setContentDescription(Lang.t("بستن ترجمه"));
        closeBtn.setTag("tr:close");
        closeBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                close();
            }
        });
        fromChip = chip("", false, 13);
        fromChip.setTag("tr:from");
        toChip = chip("", false, 13);
        toChip.setTag("tr:to");
        swap = chip("⇄", false, 16);
        swap.setTag("tr:swap");
        swap.setContentDescription(Lang.t("جابه‌جا کردن زبان‌ها"));
        fromChip.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                picker(true);
            }
        });
        toChip.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                picker(false);
            }
        });
        swap.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                swap();
            }
        });
        LayoutParams cl = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
        cl.setMargins(dp(3), dp(2), dp(3), dp(2));
        LayoutParams sl = new LayoutParams(dp(44), ViewGroup.LayoutParams.MATCH_PARENT);
        sl.setMargins(dp(2), dp(2), dp(2), dp(2));
        LayoutParams xl = new LayoutParams(dp(40), ViewGroup.LayoutParams.MATCH_PARENT);
        // the app is not RTL-enabled: Persian order (right to left) is laid out by hand
        ImageView clipBtn = new ImageView(ims);
        clipBtn.setScaleType(ImageView.ScaleType.CENTER);
        clipBtn.setBackground(pal.clear(ims, 18));
        clipBtn.setImageDrawable(Ui.tinted(ims, "km_s_content_paste_go", pal.onSurface));
        clipBtn.setContentDescription(Lang.t("ترجمه‌ی متن کپی‌شده"));
        clipBtn.setTag("tr:clip");
        clipBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                fromClipboard();
            }
        });
        if (fa) {
            langs.addView(closeBtn, xl);
            langs.addView(clipBtn, new LayoutParams(xl));
            langs.addView(toChip, cl);
            langs.addView(swap, sl);
            langs.addView(fromChip, new LayoutParams(cl));
        } else {
            langs.addView(fromChip, cl);
            langs.addView(swap, sl);
            langs.addView(toChip, new LayoutParams(cl));
            langs.addView(clipBtn, new LayoutParams(xl));
            langs.addView(closeBtn, xl);
        }
        addView(langs, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));

        // row 2: the box the keys type into + «ترجمه»
        box = new Box(ims);
        box.setTag("tr:box");
        box.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15);
        box.setTextColor(pal.onSurface);
        box.setHint(Lang.t("متن رو اینجا بنویس…"));
        box.setHintTextColor(pal.onSurfaceVariant);
        box.setPadding(dp(10), dp(6), dp(10), dp(6));
        box.setBackground(Ui.round(pal.surfaceVariant, dp(14)));
        box.setTextDirection(fa ? View.TEXT_DIRECTION_FIRST_STRONG_RTL : View.TEXT_DIRECTION_FIRST_STRONG_LTR);
        box.setGravity(Gravity.TOP | Gravity.START);
        box.setText("", TextView.BufferType.EDITABLE);
        box.watch();
        conn = new BoxConnection(box);
        go = chip(Lang.t("ترجمه"), true, 14);
        go.setTag("tr:go");
        go.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                translate();
            }
        });
        addView(row(box, go), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));

        // row 3: translation + «جایگذاری»
        result = Ui.text(ims, Lang.t("ترجمه اینجا نشون داده می‌شه"), 14, pal.onSurfaceVariant, false);
        result.setTag("tr:result");
        result.setPadding(dp(10), dp(6), dp(10), dp(6));
        result.setTextDirection(fa ? View.TEXT_DIRECTION_FIRST_STRONG_RTL : View.TEXT_DIRECTION_FIRST_STRONG_LTR);
        result.setGravity(Gravity.TOP | Gravity.START);
        // «اول متن رو بنویس…» goes away as soon as something is typed into the box
        box.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int cn, int af) {}
            @Override public void onTextChanged(CharSequence s, int st, int bf, int cn) {}
            @Override public void afterTextChanged(Editable s) {
                if (ST_NOTEXT.equals(status) && s.toString().trim().length() > 0) {
                    status = ST_IDLE;
                    result.setTextColor(pal.onSurfaceVariant);
                    result.setText(Lang.t("ترجمه اینجا نشون داده می‌شه"));
                }
                // 3.8.1: live translation as you type (Google Translate style), after a short pause
                removeCallbacks(live);
                if (liveOn(getContext()) && s.toString().trim().length() > 0) postDelayed(live, LIVE_DELAY_MS);
            }
        });
        ScrollView rs = new ScrollView(ims);
        rs.setVerticalFadingEdgeEnabled(false);
        rs.setBackground(Ui.round(pal.surfaceVariant, dp(14)));
        rs.addView(result, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        paste = chip(Lang.t("جایگذاری"), false, 14);
        paste.setTag("tr:paste");
        paste.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                paste();
            }
        });
        // 3.14: read aloud + copy, small icons at the side of the translation (no extra row: the bar stays short)
        FrameLayout resBox = new FrameLayout(ims);
        resBox.addView(rs, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        LinearLayout side = new LinearLayout(ims);
        side.setOrientation(VERTICAL);
        side.setGravity(Gravity.CENTER);
        side.addView(iconAction("km_s_volume_up", "بخوان", "tr:speak", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                speak();
            }
        }), new LayoutParams(dp(28), dp(25)));
        side.addView(iconAction("km_s_content_copy", "کپی", "tr:copy", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                copyResult();
            }
        }), new LayoutParams(dp(28), dp(25)));
        FrameLayout.LayoutParams sdl = new FrameLayout.LayoutParams(dp(30), ViewGroup.LayoutParams.MATCH_PARENT);
        sdl.gravity = fa ? Gravity.LEFT : Gravity.RIGHT;
        resBox.addView(side, sdl);
        if (fa) result.setPadding(dp(32), dp(6), dp(10), dp(6));
        else result.setPadding(dp(10), dp(6), dp(32), dp(6));
        addView(row(resBox, paste), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));

        showLangs();
    }

    private LinearLayout row(View main, View button) {
        LinearLayout r = new LinearLayout(getContext());
        LayoutParams ml = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
        ml.setMargins(dp(3), dp(2), dp(3), dp(2));
        LayoutParams bl = new LayoutParams(dp(92), ViewGroup.LayoutParams.MATCH_PARENT);
        bl.setMargins(dp(3), dp(2), dp(3), dp(2));
        if (Lang.en()) {
            r.addView(main, ml);
            r.addView(button, bl);
        } else {
            r.addView(button, bl);
            r.addView(main, ml);
        }
        return r;
    }

    private static void tap(View v) {
        try {
            v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        } catch (Throwable ignored) {
        }
    }

    /** A chip: card background + onSurface label; {@code on} = accent fill + onPrimary label. */
    private TextView chip(String label, boolean on, float sp) {
        TextView t = Ui.text(getContext(), label, sp, on ? pal.onPrimary : pal.onSurface, on);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(6), 0, dp(6), 0);
        t.setBackground(on ? pal.filled(getContext(), 16) : pal.card(getContext(), 16));
        return t;
    }

    private View iconAction(String icon, String label, String tag, OnClickListener l) {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setImageDrawable(Ui.tinted(getContext(), icon, pal.onSurfaceVariant));
        iv.setBackground(pal.clear(getContext(), 12));
        iv.setContentDescription(Lang.t(label));
        iv.setTag(tag);
        iv.setOnClickListener(l);
        return iv;
    }

    /** 3.14: Finglish → Persian mode (from the tools menu). */
    void useFinglish() {
        from = "fng";
        to = "fa";
        showLangs();
        box.setHint(Lang.t("فینگلیش بنویس، مثلاً salam chetori"));
        if (box.length() > 0) translate();
    }

    /** 3.14: translate the text you copied (a message in another language you want to read). */
    void fromClipboard() {
        try {
            android.content.ClipboardManager cm = (android.content.ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            android.content.ClipData cd = cm == null ? null : cm.getPrimaryClip();
            CharSequence t = cd == null || cd.getItemCount() == 0 ? null : cd.getItemAt(0).coerceToText(getContext());
            if (t == null || t.toString().trim().length() == 0) {
                message("چیزی کپی نشده");
                return;
            }
            translateText(t.toString());
        } catch (Throwable t) {
            message("کلیپ‌بورد خونده نشد");
        }
    }

    /** 3.15: translate a given text (clipboard page «ترجمه», the copied text button). */
    void translateText(String s) {
        try {
            if (s == null || s.trim().length() == 0) return;
            if (s.length() > MAX_CHARS) s = s.substring(0, MAX_CHARS);
            if ("fng".equals(from) && !s.matches("(?s).*[A-Za-z].*")) from = "auto";
            // a message in another language is read in Persian (the user's language)
            if (!"fng".equals(from) && !Lang.en() && ClipChip.foreign(s)) { to = "fa"; if ("fa".equals(from)) from = "auto"; }
            Editable e = box.getEditableText();
            e.replace(0, e.length(), s);
            Selection.setSelection(e, e.length());
            source = SRC_NONE;
            prefill = null;
            showLangs();
            translate();
        } catch (Throwable t) {
            message("ترجمه نشد");
        }
    }

    void copyResult() {
        if (translated == null || translated.length() == 0) {
            message("اول «ترجمه» رو بزن");
            return;
        }
        try {
            android.content.ClipboardManager cm = (android.content.ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            cm.setPrimaryClip(android.content.ClipData.newPlainText("translation", translated));
            android.widget.Toast.makeText(getContext(), Lang.t("ترجمه کپی شد"), android.widget.Toast.LENGTH_SHORT).show();
        } catch (Throwable ignored) {
        }
    }

    private static android.speech.tts.TextToSpeech sTts;
    private static boolean sTtsReady;

    /** 3.14: reads the translation aloud (Android's text-to-speech; no extra permission). */
    void speak() {
        final String t = translated != null && translated.length() > 0 ? translated : box.getText().toString().trim();
        if (t.length() == 0) {
            message("اول متن رو بنویس یا انتخاب کن");
            return;
        }
        final String code = translated != null && translated.length() > 0 ? to : (detected != null ? detected : "auto".equals(from) || "fng".equals(from) ? "fa" : from);
        final Context app = getContext().getApplicationContext();
        Runnable go = new Runnable() {
            @Override public void run() {
                try {
                    java.util.Locale loc = java.util.Locale.forLanguageTag("zh-CN".equals(code) ? "zh-CN" : "iw".equals(code) ? "he" : code);
                    int r = sTts.setLanguage(loc);
                    if (r == android.speech.tts.TextToSpeech.LANG_MISSING_DATA || r == android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED) {
                        if (OnlineVoice.speak(app, t, code)) return;
                        android.widget.Toast.makeText(app, Lang.f("صدای «%s» روی گوشیت نصب نیست (تنظیمات گوشی › تبدیل متن به گفتار)", ClassicTools.langName(code)), android.widget.Toast.LENGTH_LONG).show();
                        return;
                    }
                    sTts.speak(t, android.speech.tts.TextToSpeech.QUEUE_FLUSH, null, "km_tr");
                } catch (Throwable ignored) {
                }
            }
        };
        if (sTts != null && sTtsReady) {
            go.run();
            return;
        }
        final Runnable fgo = go;
        try {
            sTts = new android.speech.tts.TextToSpeech(app, new android.speech.tts.TextToSpeech.OnInitListener() {
                @Override public void onInit(int status) {
                    sTtsReady = status == android.speech.tts.TextToSpeech.SUCCESS;
                    if (sTtsReady) fgo.run();
                    else android.widget.Toast.makeText(app, Lang.t("موتور تبدیل متن به گفتار روی گوشیت نیست"), android.widget.Toast.LENGTH_LONG).show();
                }
            });
        } catch (Throwable ignored) {
        }
    }

    static int idx(String code) {
        for (int i = 0; i < ClassicTools.LANG_CODES.length; i++) if (ClassicTools.LANG_CODES[i].equals(code)) return i;
        return -1;
    }

    private static String name(String code) {
        if ("auto".equals(code)) return Lang.t("تشخیص خودکار");
        if ("fng".equals(code)) return Lang.t("فینگلیش");
        return ClassicTools.langName(code);
    }

    private void showLangs() {
        fromChip.setText(("auto".equals(from) ? Lang.t("خودکار") : name(from)) + " ▾");
        toChip.setText(name(to) + " ▾");
        sp.edit().putString("km_tr_from", from).putString("km_tr_to", to).apply();
    }

    // ------------------------------------------------------------------ actions

    private void message(String s) {
        result.setTextColor(pal.primaryText);
        result.setText(Lang.t(s));
    }

    static final long LIVE_DELAY_MS = 650;
    private boolean liveCall;
    private final Runnable live = new Runnable() {
        @Override public void run() {
            if (closed) return;
            liveCall = true;
            try {
                translate();
            } finally {
                liveCall = false;
            }
        }
    };

    static boolean liveOn(Context c) {
        return android.preference.PreferenceManager.getDefaultSharedPreferences(c).getBoolean("km_tr_live", true);
    }

    void translate() {
        removeCallbacks(live);
        final String text = box.getText().toString().trim();
        if (text.length() == 0) {
            translated = null;
            status = ST_NOTEXT;
            message("اول متن رو بنویس یا انتخاب کن");
            return;
        }
        // a live request may overlap an older one: the newest id wins (older answers are dropped below)
        if (ST_LOADING.equals(status) && !liveCall) return;
        final String fc = from, tc = to;
        final int id = ++requestId;
        boolean hadResult = ST_OK.equals(status) || ST_LOADING.equals(status) && translated != null;
        status = ST_LOADING;
        go.setText(Lang.t("صبر کن…"));
        result.setTextColor(pal.onSurfaceVariant);
        if (!(liveCall && hadResult)) {
            translated = null;
            result.setText(Lang.t("در حال ترجمه…"));
        }
        android.util.Log.i("KBTR", "translate " + fc + "->" + tc + " (" + text.length() + " chars)");
        final boolean word = !"fng".equals(fc) && text.length() <= 40 && !text.matches("(?s).*\\s.*");
        ClassicTools.Done cb = new ClassicTools.Done() {
            @Override public void ok(String tr, String det) {
                if (closed || id != requestId) return;
                go.setText(Lang.t("ترجمه"));
                if (tr == null || tr.trim().length() == 0) {
                    fail("ترجمه‌ای پیدا نشد");
                    return;
                }
                status = ST_OK;
                translated = tr;
                detected = det;
                result.setTextColor(pal.onSurface);
                result.setText(tr);
                android.util.Log.i("KBTR", "ok " + tr.length() + " chars, detected " + det);
                // 3.14: one word → its other meanings, grouped by part of speech (Google's dictionary)
                if (word) {
                    final String base = tr;
                    ClassicTools.meanings(text, fc, tc, new ClassicTools.Done() {
                        @Override public void ok(String m, String d) {
                            if (closed || id != requestId || m == null || m.length() == 0) return;
                            String only = m.replaceAll("(?m)^[^:\\n]*: ", "").trim();
                            if (only.equalsIgnoreCase(base.trim())) return;
                            result.setText(base + "\n\n" + m);
                        }

                        @Override public void fail(String why) {}
                    });
                }
            }

            @Override public void fail(String why) {
                if (closed || id != requestId) return;
                go.setText(Lang.t("ترجمه"));
                status = ST_ERROR;
                translated = null;
                message(why);
                android.util.Log.w("KBTR", "fail " + why);
            }
        };
        String src = text.length() > MAX_CHARS ? text.substring(0, MAX_CHARS) : text;
        if ("fng".equals(fc)) Finglish.convert(src, cb);
        else ClassicTools.translate(src, fc, tc, cb);
    }

    void paste() {
        if (translated == null || translated.length() == 0) {
            if (!ST_LOADING.equals(status)) message(box.length() == 0 ? "اول متن رو بنویس یا انتخاب کن" : "اول «ترجمه» رو بزن");
            return;
        }
        InputConnection ic = real(ims);
        if (ic == null) {
            message("جایی برای نوشتن پیدا نشد");
            return;
        }
        String out = translated;
        boolean unchanged = prefill != null && prefill.equals(box.getText().toString());
        if (source == SRC_FIELD && unchanged) {
            CharSequence b = ic.getTextBeforeCursor(MAX_CHARS * 2, 0), a = ic.getTextAfterCursor(MAX_CHARS * 2, 0);
            int len = (b == null ? 0 : b.length()) + (a == null ? 0 : a.length());
            ic.beginBatchEdit();
            ic.setSelection(0, len);
            ic.commitText(out, 1);
            ic.endBatchEdit();
        } else {
            // a selection in the app (the box was filled from it, or the user selected before opening) is replaced
            ic.commitText(out, 1);
        }
        close();
    }

    void swap() {
        String f = from;
        if ("fng".equals(f)) {
            message("فینگلیش فقط به فارسی تبدیل می‌شه");
            return;
        }
        if ("auto".equals(f)) {
            if (detected != null && idx(detected) >= 0) f = detected;
            else {
                message("اول زبان مبدأ رو انتخاب کن");
                return;
            }
        }
        from = to;
        to = f;
        showLangs();
        if (translated != null && translated.length() > 0) {
            Editable e = box.getEditableText();
            e.replace(0, e.length(), translated);
            Selection.setSelection(e, e.length());
            source = SRC_NONE;
            prefill = null;
            translate();
        }
    }

    // ------------------------------------------------------------------ language picker (over the keys)

    static void closePicker() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null) return;
        View old = frame.findViewWithTag(PICKER_TAG);
        if (old != null) frame.removeView(old);
    }

    void picker(final boolean isFrom) {
        closePicker();
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null) return;
        Context c = getContext();
        LinearLayout p = new LinearLayout(c);
        p.setOrientation(VERTICAL);
        p.setTag(PICKER_TAG);
        p.setBackgroundColor(pal.surface);
        p.setClickable(true);
        p.setPadding(dp(8), dp(2), dp(8), dp(6));
        LinearLayout head = new LinearLayout(c);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView back = new ImageView(c);
        back.setScaleType(ImageView.ScaleType.CENTER);
        back.setBackground(pal.clear(c, 20));
        back.setImageDrawable(Ui.tinted(c, Lang.en() ? "km_ic_close" : "km_ic_back", pal.onSurface));
        back.setTag("trp:back");
        back.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                closePicker();
            }
        });
        TextView title = Ui.text(c, Lang.t(isFrom ? "ترجمه از" : "ترجمه به"), 15, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        head.addView(back, new LayoutParams(dp(40), dp(40)));
        head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        head.addView(new View(c), new LayoutParams(dp(40), dp(40)));
        p.addView(head, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42)));

        final int n = ClassicTools.LANG_CODES.length + (isFrom ? 2 : 0);
        final String cur = isFrom ? from : to;
        ScrollView sv = new ScrollView(c);
        sv.setVerticalFadingEdgeEnabled(false);
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout list = new LinearLayout(c);
        list.setOrientation(VERTICAL);
        sv.addView(list);
        final int cols = 3;
        LinearLayout row = null;
        View sel = null;
        for (int i = 0; i < n; i++) {
            final String code = isFrom ? (i == 0 ? "auto" : i == 1 ? "fng" : ClassicTools.LANG_CODES[i - 2]) : ClassicTools.LANG_CODES[i];
            if (i % cols == 0) {
                row = new LinearLayout(c);
                list.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
            }
            boolean on = code.equals(cur);
            TextView t = chip(name(code), on, 13);
            t.setTag("trp:" + code);
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    if (isFrom && "fng".equals(code)) {
                        from = "fng";
                        to = "fa";
                    } else if (isFrom) {
                        if (code.equals(to) && !"auto".equals(from) && !"fng".equals(from)) to = from;
                        from = code;
                    } else {
                        if ("fng".equals(from) && !"fa".equals(code)) from = "auto";
                        if (code.equals(from)) from = "auto".equals(to) ? "auto" : to;
                        to = code;
                    }
                    showLangs();
                    closePicker();
                }
            });
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            // Persian order: first column on the right
            if (Lang.en()) row.addView(t, lp);
            else row.addView(t, 0, lp);
            if (on) sel = row;
        }
        if (row != null) {
            for (int k = n % cols; k > 0 && k < cols; k++) {
                if (Lang.en()) row.addView(new View(c), new LayoutParams(0, 1, 1f));
                else row.addView(new View(c), 0, new LayoutParams(0, 1, 1f));
            }
        }
        p.addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        final View target = sel;
        final ScrollView fsv = sv;
        if (target != null) {
            sv.post(new Runnable() {
                @Override public void run() {
                    fsv.scrollTo(0, Math.max(0, target.getTop() - (fsv.getHeight() - target.getHeight()) / 2));
                }
            });
        }
    }

    // ------------------------------------------------------------------ CI hook

    String state() {
        return "status=" + status + "|box=" + box.getText() + "|result=" + result.getText() + "|from=" + from + "|to=" + to;
    }

    static String posOf(View v) {
        if (v == null || !v.isShown()) return "- -";
        int[] l = new int[2];
        v.getLocationOnScreen(l);
        return (l[0] + v.getWidth() / 2) + " " + (l[1] + v.getHeight() / 2);
    }

    // ------------------------------------------------------------------ the box

    /** A TextView over an Editable that keys write into; draws its own cursor and selection (no focus needed). */
    final class Box extends TextView {
        private final Paint cursor = new Paint();
        private final Paint hl = new Paint();
        private final Path path = new Path();

        Box(Context c) {
            super(c);
            cursor.setColor(pal.primary);
            cursor.setStrokeWidth(Ui.dp(c, 2));
            // a selection tint in the accent's hue that keeps the box text at 4.5:1
            int h = pal.surfaceVariant;
            for (float f = 0.40f; f > 0.05f; f -= 0.05f) {
                int c2 = Contrast.mix(pal.surfaceVariant, pal.primary, f);
                if (Contrast.ratio(pal.onSurface, c2) >= 4.6) {
                    h = c2;
                    break;
                }
            }
            hl.setColor(h);
            setLongClickable(true);
        }

        void watch() {
            Editable e = getEditableText();
            e.setSpan(new SpanWatcher() {
                @Override public void onSpanAdded(Spannable text, Object what, int start, int end) {}
                @Override public void onSpanRemoved(Spannable text, Object what, int start, int end) {}
                @Override public void onSpanChanged(Spannable text, Object what, int os, int oe, int ns, int ne) {
                    if (what == Selection.SELECTION_END || what == Selection.SELECTION_START) changed();
                }
            }, 0, e.length(), Spanned.SPAN_INCLUSIVE_INCLUSIVE);
            addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int st, int cn, int af) {}
                @Override public void onTextChanged(CharSequence s, int st, int bf, int cn) {}
                @Override public void afterTextChanged(Editable s) {
                    changed();
                }
            });
        }

        void changed() {
            invalidate();
            post(new Runnable() {
                @Override public void run() {
                    reveal();
                }
            });
        }

        /** Keeps the cursor's line in view. */
        void reveal() {
            Layout l = getLayout();
            if (l == null) return;
            int s = Math.max(0, Selection.getSelectionEnd(getText()));
            int line = l.getLineForOffset(Math.min(s, getText().length()));
            int vh = getHeight() - getExtendedPaddingTop() - getExtendedPaddingBottom();
            int top = l.getLineTop(line), bottom = l.getLineBottom(line);
            int y = getScrollY();
            if (bottom - y > vh) y = bottom - vh;
            if (top < y) y = top;
            if (y != getScrollY()) scrollTo(0, Math.max(0, y));
        }

        @Override protected void onDraw(Canvas canvas) {
            Layout l = getLayout();
            CharSequence t = getText();
            int s = Selection.getSelectionStart(t), e = Selection.getSelectionEnd(t);
            if (l != null && s >= 0 && e >= 0 && s != e) {
                canvas.save();
                canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop());
                path.reset();
                l.getSelectionPath(Math.min(s, e), Math.max(s, e), path);
                canvas.drawPath(path, hl);
                canvas.restore();
            }
            super.onDraw(canvas);
            if (l != null && s == e) {
                int off = Math.max(0, Math.min(e < 0 ? t.length() : e, t.length()));
                int line = l.getLineForOffset(off);
                float x = l.getPrimaryHorizontal(off);
                if (t.length() == 0) {
                    // empty: the cursor stands where the hint starts
                    x = getTextDirection() == View.TEXT_DIRECTION_FIRST_STRONG_RTL ? l.getWidth() - Ui.dp(getContext(), 1) : Ui.dp(getContext(), 1);
                }
                x = Math.max(1, Math.min(x, l.getWidth() - 1));
                canvas.save();
                canvas.translate(getCompoundPaddingLeft(), getExtendedPaddingTop());
                canvas.drawLine(x, l.getLineTop(line), x, l.getLineBottom(line), cursor);
                canvas.restore();
            }
        }

        @Override public boolean onTouchEvent(MotionEvent ev) {
            if (ev.getActionMasked() == MotionEvent.ACTION_UP) {
                Editable e = getEditableText();
                int off = getOffsetForPosition(ev.getX(), ev.getY());
                if (off < 0) off = e.length();
                Selection.setSelection(e, Math.min(off, e.length()));
            }
            if (ev.getActionMasked() == MotionEvent.ACTION_DOWN) postDelayed(selectAll, 500);
            if (ev.getActionMasked() == MotionEvent.ACTION_UP || ev.getActionMasked() == MotionEvent.ACTION_CANCEL) {
                if (selectAllFired) {
                    selectAllFired = false;
                    removeCallbacks(selectAll);
                    return true;
                }
                removeCallbacks(selectAll);
            }
            return true;
        }

        private boolean selectAllFired;
        private final Runnable selectAll = new Runnable() {
            @Override public void run() {
                Editable e = getEditableText();
                if (e.length() > 0) {
                    selectAllFired = true;
                    Selection.setSelection(e, 0, e.length());
                    tap(Box.this);
                }
            }
        };
    }

    // ------------------------------------------------------------------ the input connection the keys use

    /** What the keyboard writes into while the bar is open. */
    final class BoxConnection extends BaseInputConnection {
        BoxConnection(Box target) {
            super(target, true);
        }

        @Override public Editable getEditable() {
            return box.getEditableText();
        }

        @Override public boolean commitText(CharSequence text, int newCursorPosition) {
            if (text != null && "\n".equals(text.toString())) {
                translate();
                return true;
            }
            if (text != null && text.toString().indexOf('\n') >= 0) text = text.toString().replace('\n', ' ');
            return super.commitText(text, newCursorPosition);
        }

        @Override public boolean performEditorAction(int actionCode) {
            translate();
            return true;
        }

        @Override public boolean performContextMenuAction(int id) {
            Editable e = getEditable();
            int s = Selection.getSelectionStart(e), en = Selection.getSelectionEnd(e);
            int a = Math.max(0, Math.min(s, en)), b = Math.max(0, Math.max(s, en));
            ClipboardManager cm = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
            try {
                if (id == android.R.id.selectAll) {
                    Selection.setSelection(e, 0, e.length());
                } else if ((id == android.R.id.copy || id == android.R.id.cut) && a < b) {
                    if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("text", e.subSequence(a, b).toString()));
                    if (id == android.R.id.cut) e.delete(a, b);
                } else if (id == android.R.id.paste) {
                    ClipData cd = cm == null ? null : cm.getPrimaryClip();
                    CharSequence t = cd == null || cd.getItemCount() == 0 ? null : cd.getItemAt(0).coerceToText(getContext());
                    if (t != null) commitText(t, 1);
                } else {
                    return false;
                }
            } catch (Throwable ignored) {
                return false;
            }
            return true;
        }

        @Override public boolean sendKeyEvent(KeyEvent event) {
            if (event == null) return false;
            if (event.getAction() != KeyEvent.ACTION_DOWN) return true;
            Editable e = getEditable();
            int s = Selection.getSelectionStart(e), en = Selection.getSelectionEnd(e);
            if (s < 0) s = en = e.length();
            int a = Math.min(s, en), b = Math.max(s, en);
            Layout l = box.getLayout();
            switch (event.getKeyCode()) {
                case KeyEvent.KEYCODE_DEL:
                    if (a < b) e.delete(a, b);
                    else if (a > 0) e.delete(prevBoundary(e, a), a);
                    return true;
                case KeyEvent.KEYCODE_FORWARD_DEL:
                    if (a < b) e.delete(a, b);
                    else if (a < e.length()) e.delete(a, nextBoundary(e, a));
                    return true;
                case KeyEvent.KEYCODE_DPAD_LEFT:
                    Selection.setSelection(e, a != b ? a : l != null ? l.getOffsetToLeftOf(en) : Math.max(0, en - 1));
                    return true;
                case KeyEvent.KEYCODE_DPAD_RIGHT:
                    Selection.setSelection(e, a != b ? b : l != null ? l.getOffsetToRightOf(en) : Math.min(e.length(), en + 1));
                    return true;
                case KeyEvent.KEYCODE_DPAD_UP:
                case KeyEvent.KEYCODE_MOVE_HOME:
                    Selection.setSelection(e, 0);
                    return true;
                case KeyEvent.KEYCODE_DPAD_DOWN:
                case KeyEvent.KEYCODE_MOVE_END:
                    Selection.setSelection(e, e.length());
                    return true;
                case KeyEvent.KEYCODE_ENTER:
                case KeyEvent.KEYCODE_NUMPAD_ENTER:
                    translate();
                    return true;
                case KeyEvent.KEYCODE_TAB:
                    return true;
                default:
                    int ch = event.getUnicodeChar(event.getMetaState());
                    if (ch == 0) ch = event.getUnicodeChar();
                    if (ch > 0 && ch != '\n') {
                        commitText(new String(Character.toChars(ch)), 1);
                        return true;
                    }
                    return false;
            }
        }
    }

    private static int prevBoundary(CharSequence t, int off) {
        try {
            BreakIterator bi = BreakIterator.getCharacterInstance();
            bi.setText(t.toString());
            int p = bi.preceding(off);
            return p == BreakIterator.DONE ? Math.max(0, off - 1) : p;
        } catch (Throwable x) {
            return Math.max(0, off - 1);
        }
    }

    private static int nextBoundary(CharSequence t, int off) {
        try {
            BreakIterator bi = BreakIterator.getCharacterInstance();
            bi.setText(t.toString());
            int p = bi.following(off);
            return p == BreakIterator.DONE ? Math.min(t.length(), off + 1) : p;
        } catch (Throwable x) {
            return Math.min(t.length(), off + 1);
        }
    }
}
