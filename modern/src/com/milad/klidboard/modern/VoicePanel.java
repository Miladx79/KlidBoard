package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

/**
 * 3.14: «تایپ صوتی» – a voice typing page over the keys, in the spirit of Gboard's voice mode.
 *
 * <ul>
 *   <li>What you say shows live in the app's field (composing text) and is committed when the phrase ends.</li>
 *   <li>A big mic with rings that follow your voice; languages as pills (Persian first).</li>
 *   <li>Voice commands in Persian and English: punctuation («نقطه», «ویرگول», «علامت سوال», «خط بعد»),
 *       «پاک کن» (the last phrase), «همه رو پاک کن», «بفرست», «تمام»; emoji («شکلک خنده» → 😂).</li>
 *   <li>Continuous mode keeps listening after each phrase until you stop it.</li>
 *   <li>On-device (offline) recognition where the phone has it (Android 12+).</li>
 *   <li>No speech service on the phone: a button switches to another voice keyboard (Google voice typing).</li>
 * </ul>
 * The legacy voice popup stays available (pref km_voice_style=classic).
 */
public final class VoicePanel extends LinearLayout {
    static final String TAG = "km_voice_panel";
    static final String[][] LANGS = {
            {"fa-IR", "فارسی"}, {"en-US", "English"}, {"ar-SA", "العربية"}, {"tr-TR", "Türkçe"},
            {"de-DE", "Deutsch"}, {"fr-FR", "Français"}, {"ru-RU", "Русский"}, {"es-ES", "Español"}};

    private final InputMethodService ims;
    private final Palette pal;
    private final SharedPreferences sp;
    private final Rings rings;
    private final TextView status, live, langRowHint;
    private final ImageView mic;
    private final LinearLayout langRow;
    private SpeechRecognizer rec;
    private AsrEngine.Dictation dict;   // 3.19: Klid Board's own offline engine (tinyasr)
    private final boolean kelk;
    private boolean listening, closed, userStopped;
    private String lang;
    private String lastCommitted;
    private int misses;
    String stateText = "idle";

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    // ------------------------------------------------------------------ open / close
    static boolean enabled(Context c) {
        return !"classic".equals(PreferenceManager.getDefaultSharedPreferences(c).getString("km_voice_style", "modern"));
    }

    static VoicePanel open(InputMethodService ims) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (ims == null || frame == null) return null;
        Modern.closePanels(null);
        VoicePanel p = new VoicePanel(ims, Palette.get(ims));
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(p);
        p.post(new Runnable() {
            @Override public void run() {
                VoicePanel q = current();
                if (q != null) q.start();
            }
        });
        return p;
    }

    static VoicePanel current() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View v = frame == null ? null : frame.findViewWithTag(TAG);
        return v instanceof VoicePanel ? (VoicePanel) v : null;
    }

    static void closeIfOpen() {
        VoicePanel p = current();
        if (p != null) p.close();
    }

    void close() {
        closed = true;
        destroyRecognizer();
        finishComposing();
        if (getParent() instanceof ViewGroup) ((ViewGroup) getParent()).removeView(this);
    }

    @Override protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        closed = true;
        destroyRecognizer();
    }

    // ------------------------------------------------------------------ UI
    private VoicePanel(InputMethodService ims, Palette pal) {
        super(ims);
        this.ims = ims;
        this.pal = pal;
        sp = PreferenceManager.getDefaultSharedPreferences(ims);
        kelk = useKelk(ims);
        lang = kelk ? sp.getString("km_asr_lang", "auto") : sp.getString("km_voice_lang", Lang.en() ? "en-US" : "fa-IR");
        if (kelk) AsrEngine.get(ims).preload();
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(8), dp(4), dp(8), dp(6));

        // header: close · title · settings toggles
        boolean bubble = Ui.nxNewPanel(ims);
        int bsz = dp(bubble ? Ui.PANEL_HEADER_BTN_DP : 42);
        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView x = icon("km_ic_close", "voice:close");
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                close();
            }
        });
        TextView title = Ui.text(ims, Lang.t(kelk ? "تایپ صوتی آفلاین" : "تایپ صوتی"), bubble ? Ui.PANEL_HEADER_TITLE_SP : 16, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        title.setEllipsize(TextUtils.TruncateAt.END);
        final TextView cont = kelk ? engineChip() : toggle("پیوسته", "km_voice_continuous", false, "voice:cont");
        final TextView off = kelk ? settingsChip() : toggle("آفلاین", "km_voice_offline", false, "voice:offline");
        if (Lang.en()) {
            head.addView(cont);
            head.addView(off);
            head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            head.addView(x, new LayoutParams(bsz, bsz));
        } else {
            head.addView(x, new LayoutParams(bsz, bsz));
            head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            head.addView(off);
            head.addView(cont);
        }
        if (!kelk && !offlinePossible()) off.setVisibility(GONE);
        addView(head, Ui.stylePanelHeader(head, pal, bubble));

        // languages
        HorizontalScrollView hs = new HorizontalScrollView(ims);
        hs.setHorizontalScrollBarEnabled(false);
        langRow = new LinearLayout(ims);
        langRow.setPadding(dp(2), 0, dp(2), 0);
        hs.addView(langRow);
        addView(hs, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));
        langRowHint = null;
        showLangs();
        final HorizontalScrollView fhs = hs;
        // 3.15: scroll the chosen language into view once the row is laid out (a post ran before layout)
        hs.addOnLayoutChangeListener(new OnLayoutChangeListener() {
            @Override public void onLayoutChange(View v, int l, int t, int r, int b, int ol, int ot, int or, int ob) {
                View sel = langRow.findViewWithTag("voice:lang:" + lang);
                if (sel == null || fhs.getWidth() == 0 || sel.getWidth() == 0) return;
                fhs.removeOnLayoutChangeListener(this);
                final int x = Math.max(0, sel.getLeft() - (fhs.getWidth() - sel.getWidth()) / 2);
                fhs.post(new Runnable() {
                    @Override public void run() {
                        fhs.scrollTo(x, 0);
                    }
                });
            }
        });

        // live text
        live = Ui.text(ims, "", 15, pal.onSurface, false);
        live.setTag("voice:live");
        live.setGravity(Gravity.CENTER);
        live.setMaxLines(2);
        live.setEllipsize(TextUtils.TruncateAt.START);
        live.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        live.setPadding(dp(12), dp(6), dp(12), dp(2));
        addView(live, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // mic with rings
        FrameLayout micBox = new FrameLayout(ims) {
            @Override protected void onSizeChanged(int w, int h, int ow, int oh) {
                super.onSizeChanged(w, h, ow, oh);
                // short screens: the mic shrinks to the room it has, always round
                final int size = Math.max(dp(36), Math.min(dp(72), h - dp(8)));
                post(new Runnable() {
                    @Override public void run() {
                        ViewGroup.LayoutParams lp = mic.getLayoutParams();
                        if (lp.width != size) {
                            lp.width = size;
                            lp.height = size;
                            mic.setLayoutParams(lp);
                        }
                    }
                });
            }
        };
        rings = new Rings(ims, pal.primary);
        micBox.addView(rings, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        mic = new ImageView(ims);
        mic.setTag("voice:mic");
        mic.setScaleType(ImageView.ScaleType.CENTER);
        mic.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                if (listening) {
                    userStopped = true;
                    stopListening();
                } else start();
            }
        });
        FrameLayout.LayoutParams ml = new FrameLayout.LayoutParams(dp(72), dp(72));
        ml.gravity = Gravity.CENTER;
        micBox.addView(mic, ml);
        addView(micBox, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        status = Ui.text(ims, "", 13, pal.onSurfaceVariant, false);
        status.setTag("voice:status");
        status.setGravity(Gravity.CENTER);
        status.setPadding(dp(8), 0, dp(8), dp(4));
        addView(status, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // actions: undo last phrase · keyboard · new line · send
        LinearLayout acts = new LinearLayout(ims);
        acts.setGravity(Gravity.CENTER);
        acts.addView(action("km_s_undo", "حذف جمله", "voice:undo", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                undoLast();
            }
        }), weight());
        acts.addView(action("km_s_keyboard", "کیبورد", "voice:kb", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                close();
            }
        }), weight());
        acts.addView(action("km_s_keyboard_return", "خط بعد", "voice:nl", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                finishComposing();
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic != null) ic.commitText("\n", 1);
            }
        }), weight());
        acts.addView(action("km_s_send", "ارسال", "voice:send", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                send();
            }
        }), weight());
        if (!Lang.en()) {
            // Persian order: first action on the right
            for (int i = acts.getChildCount() - 1; i > 0; i--) {
                View c = acts.getChildAt(0);
                acts.removeViewAt(0);
                acts.addView(c, i);
            }
        }
        addView(acts, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(60)));
        setState(false);
        setStatus("برای شروع روی میکروفون بزن");
    }

    private LayoutParams weight() {
        LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
        lp.setMargins(dp(4), dp(5), dp(4), dp(3));
        return lp;
    }

    private ImageView icon(String name, String tag) {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int pad = dp(6);
        iv.setPadding(pad, pad, pad, pad);
        iv.setBackground(pal.clear(getContext(), 17));
        iv.setImageDrawable(Ui.tinted(getContext(), name, pal.onSurface));
        iv.setTag(tag);
        return iv;
    }

    /** 3.15: clean, centred buttons (icon over a one-line label); «ارسال» is the filled one. */
    private View action(String icon, String label, String tag, OnClickListener l) {
        boolean main = "voice:send".equals(tag);
        int bg = main ? pal.primaryContainer : pal.surfaceVariant;
        int fg = main ? pal.onPrimaryContainer : pal.onSurface;
        LinearLayout b = new LinearLayout(getContext());
        b.setOrientation(VERTICAL);
        b.setGravity(Gravity.CENTER);
        b.setTag(tag);
        b.setPadding(dp(4), dp(4), dp(4), dp(4));
        b.setBackground(Ui.ripple(Ui.round(bg, dp(20)), pal.ripple));
        ImageView ic = new ImageView(getContext());
        ic.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ic.setImageDrawable(Ui.tinted(getContext(), Ui.res(getContext(), icon, "drawable") != 0 ? icon : "km_ic_close", fg));
        LayoutParams il = new LayoutParams(dp(22), dp(22));
        il.gravity = Gravity.CENTER_HORIZONTAL;
        b.addView(ic, il);
        TextView t = Ui.text(getContext(), Lang.t(label), 12, Contrast.ensure(main ? fg : pal.onSurfaceVariant, bg, 4.5), main);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setGravity(Gravity.CENTER);
        t.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        t.setIncludeFontPadding(false);
        LayoutParams tl = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tl.topMargin = dp(4);
        b.addView(t, tl);
        b.setContentDescription(Lang.t(label));
        b.setOnClickListener(l);
        return b;
    }

    private TextView toggle(final String label, final String pref, final boolean def, String tag) {
        final boolean bubble = Ui.nxNewPanel(getContext());
        final TextView t = Ui.text(getContext(), Lang.t(label), bubble ? 12f : 12.5f, pal.onSurface, true);
        t.setTag(tag);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(bubble ? 9 : 11), 0, dp(bubble ? 9 : 11), 0);
        final Runnable paint = new Runnable() {
            @Override public void run() {
                boolean on = sp.getBoolean(pref, def);
                t.setBackground(on ? Ui.ripple(Ui.round(pal.primaryContainer, dp(14)), pal.ripple)
                        : (bubble ? pal.clear(getContext(), 14) : Ui.ripple(Ui.round(pal.surfaceVariant, dp(15)), pal.ripple)));
                t.setTextColor(on ? pal.onPrimaryContainer : pal.onSurfaceVariant);
                t.setCompoundDrawablesRelativeWithIntrinsicBounds(on ? Ui.tinted(getContext(), "km_s_check", pal.onPrimaryContainer) : null, null, null, null);
            }
        };
        paint.run();
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                sp.edit().putBoolean(pref, !sp.getBoolean(pref, def)).apply();
                paint.run();
                if ("km_voice_offline".equals(pref) && listening) {
                    stopListening();
                    destroyRecognizer();
                    start();
                }
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(bubble ? 28 : 30));
        lp.setMargins(dp(2), 0, dp(2), 0);
        t.setLayoutParams(lp);
        return t;
    }

    /** 3.19: the language pills: Google's list, or «خودکار» + the languages of the downloaded offline models. */
    private String[][] langs() {
        if (!kelk) return LANGS;
        java.util.List<String> in = AsrModels.installedLangs(ims);
        if (in.isEmpty()) return new String[][]{{"get", Lang.t("دانلود مدل زبان")}};
        String[][] out = new String[in.size() + 1][];
        out[0] = new String[]{"auto", Lang.t("خودکار")};
        for (int i = 0; i < in.size(); i++) out[i + 1] = new String[]{in.get(i), AsrModels.langName(in.get(i))};
        return out;
    }

    static boolean useKelk(Context c) {
        if (!AsrEngine.available()) return false;
        return "kelk".equals(PreferenceManager.getDefaultSharedPreferences(c).getString("km_voice_engine", "kelk"));
    }

    private TextView engineChip() {
        boolean bubble = Ui.nxNewPanel(getContext());
        TextView t = Ui.text(getContext(), Lang.t("گوگل"), bubble ? 12f : 12.5f, pal.onSurfaceVariant, true);
        t.setTag("voice:engine");
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(bubble ? 9 : 11), 0, dp(bubble ? 9 : 11), 0);
        t.setBackground(bubble ? pal.clear(getContext(), 14) : Ui.ripple(Ui.round(pal.surfaceVariant, dp(15)), pal.ripple));
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                sp.edit().putString("km_voice_engine", "system").apply();
                close();
                open(ims);
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(bubble ? 28 : 30));
        lp.setMargins(dp(2), 0, dp(2), 0);
        t.setLayoutParams(lp);
        return t;
    }

    private TextView settingsChip() {
        boolean bubble = Ui.nxNewPanel(getContext());
        TextView t = Ui.text(getContext(), "", 12.5f, pal.onSurface, true);
        t.setTag("voice:settings");
        t.setGravity(Gravity.CENTER);
        t.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(getContext(), Ui.res(getContext(), "km_s_settings", "drawable") != 0 ? "km_s_settings" : "km_s_tune", pal.onSurface), null, null, null);
        t.setPadding(dp(bubble ? 7 : 9), 0, dp(bubble ? 7 : 9), 0);
        t.setBackground(bubble ? pal.clear(getContext(), 15) : Ui.ripple(Ui.round(pal.surfaceVariant, dp(15)), pal.ripple));
        t.setContentDescription(Lang.t("تنظیمات گفتار به متن"));
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                openSettings();
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(bubble ? 30 : 30));
        lp.setMargins(dp(2), 0, dp(2), 0);
        t.setLayoutParams(lp);
        return t;
    }

    private void openSettings() {
        try {
            close();
            ims.startActivity(new Intent(ims, AsrActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP));
        } catch (Throwable ignored) {
        }
    }

    private void showLangs() {
        langRow.removeAllViews();
        for (final String[] l : langs()) {
            boolean on = l[0].equals(lang);
            TextView t = Ui.text(getContext(), l[1], 13, on ? pal.onPrimaryContainer : pal.onSurface, on);
            t.setGravity(Gravity.CENTER);
            t.setPadding(dp(14), 0, dp(14), 0);
            t.setTag("voice:lang:" + l[0]);
            t.setBackground(Ui.ripple(Ui.round(on ? pal.primaryContainer : pal.surfaceVariant, dp(16)), pal.ripple));
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    if ("get".equals(l[0])) {
                        openSettings();
                        return;
                    }
                    lang = l[0];
                    sp.edit().putString(kelk ? "km_asr_lang" : "km_voice_lang", lang).apply();
                    showLangs();
                    if (listening) {
                        stopListening();
                        destroyRecognizer();
                    }
                    start();
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(32));
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            if (Lang.en()) langRow.addView(t, lp);
            else langRow.addView(t, 0, lp);
        }
    }

    private void setState(boolean on) {
        listening = on;
        stateText = on ? "listening" : "idle";
        int bg = on ? pal.primary : pal.primaryContainer;
        mic.setBackground(Ui.oval(bg));
        mic.setImageDrawable(Ui.tinted(getContext(), on ? "km_s_mic" : "km_s_mic", on ? Contrast.ensureIcon(0xFFFFFFFF, bg) : pal.onPrimaryContainer));
        rings.setActive(on);
    }

    private void setStatus(String s) {
        status.setText(Lang.t(s));
    }

    private static void tap(View v) {
        try {
            v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ recognition
    private boolean offlinePossible() {
        return Build.VERSION.SDK_INT >= 31;
    }

    private boolean hasPermission() {
        return Build.VERSION.SDK_INT < 23 || ims.checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED;
    }

    void start() {
        if (closed) return;
        userStopped = false;
        if (!hasPermission()) {
            setStatus("اجازه‌ی میکروفون لازمه – تو صفحه‌ای که باز شد «اجازه» رو بزن، بعد دوباره میکروفون رو بزن");
            stateText = "permission";
            try {
                Intent i = new Intent(ims, VoicePermActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ims.startActivity(i);
            } catch (Throwable ignored) {
            }
            return;
        }
        if (kelk) {
            startKelk();
            return;
        }
        if (!SpeechRecognizer.isRecognitionAvailable(ims)) {
            noService();
            return;
        }
        try {
            if (rec == null) rec = create();
            Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, lang);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, lang);
            i.putExtra("android.speech.extra.EXTRA_ADDITIONAL_LANGUAGES", new String[]{lang});
            i.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, true);
            i.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1);
            i.putExtra(RecognizerIntent.EXTRA_CALLING_PACKAGE, ims.getPackageName());
            if (sp.getBoolean("km_voice_offline", false)) i.putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true);
            if (Build.VERSION.SDK_INT >= 33) i.putExtra(RecognizerIntent.EXTRA_ENABLE_FORMATTING, RecognizerIntent.FORMATTING_OPTIMIZE_QUALITY);
            rec.startListening(i);
            setState(true);
            setStatus("گوش می‌دم… صحبت کن");
        } catch (Throwable t) {
            setState(false);
            setStatus("تایپ صوتی شروع نشد: " + t.getClass().getSimpleName());
            destroyRecognizer();
        }
    }

    // ------------------------------------------------------------------ 3.19: offline engine
    private void startKelk() {
        if (AsrModels.installedModels(ims).isEmpty() || !AsrModels.supportReady(ims)) {
            stateText = "nomodel";
            setStatus("برای تایپ صوتی آفلاین اول یه مدل زبان دانلود کن (روی دکمه‌ی میکروفون بزن)");
            mic.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    openSettings();
                }
            });
            return;
        }
        if (dict != null && dict.active()) return;
        final String want = "auto".equals(lang) ? null : lang;
        dict = AsrEngine.get(ims).dictate(want, new AsrEngine.Listener() {
            @Override public void onState(String state, String detail) {
                if (closed) return;
                stateText = state;
                if ("loading".equals(state)) setStatus("در حال آماده‌سازی مدل…");
                else if ("listening".equals(state)) {
                    setState(true);
                    setStatus("گوش می‌دم… صحبت کن");
                } else if ("mic".equals(state)) {
                    setState(false);
                    setStatus("میکروفون آزاد نیست (شاید یه برنامه‌ی دیگه داره ضبط می‌کنه)");
                } else if ("nomodel".equals(state)) {
                    setState(false);
                    setStatus("برای تایپ صوتی آفلاین اول یه مدل زبان دانلود کن");
                } else if (state.startsWith("error")) {
                    setState(false);
                    setStatus(Lang.t("مدل باز نشد") + (detail == null || detail.isEmpty() ? "" : ": " + detail));
                }
            }

            @Override public void onPartial(String text) {
                if (closed) return;
                live.setText(text);
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic == null) return;
                if (text.length() == 0) ic.setComposingText("", 1);
                else ic.setComposingText(lead(ic) + text, 1);
            }

            @Override public void onCommit(String text, String lg) {
                if (closed) return;
                live.setText(text);
                boolean stop = handleFinal(text);
                if (stop && dict != null) dict.stop();
            }

            @Override public void onLevel(float level) {
                rings.level(level * 12f - 2f);
            }

            @Override public void onLanguage(String lg, boolean sure) {
                if (closed) return;
                setStatus(Lang.t("گوش می‌دم…") + " " + AsrModels.langName(lg));
            }

            @Override public void onEnd(String reason) {
                if (closed) return;
                dict = null;
                setState(false);
                if ("stop".equals(reason)) setStatus("برای ادامه روی میکروفون بزن");
            }
        });
    }

    private SpeechRecognizer create() {
        if (sp.getBoolean("km_voice_offline", false) && Build.VERSION.SDK_INT >= 31) {
            try {
                boolean ok = Build.VERSION.SDK_INT < 33 || SpeechRecognizer.isOnDeviceRecognitionAvailable(ims);
                if (ok) {
                    SpeechRecognizer r = SpeechRecognizer.createOnDeviceSpeechRecognizer(ims);
                    r.setRecognitionListener(listener);
                    return r;
                }
            } catch (Throwable ignored) {
            }
        }
        SpeechRecognizer r = SpeechRecognizer.createSpeechRecognizer(ims);
        r.setRecognitionListener(listener);
        return r;
    }

    private void stopListening() {
        if (dict != null) {
            dict.stop();
            setStatus("در حال نوشتن…");
            return;
        }
        try {
            if (rec != null) rec.stopListening();
        } catch (Throwable ignored) {
        }
        setState(false);
        setStatus("برای ادامه روی میکروفون بزن");
    }

    private void destroyRecognizer() {
        if (dict != null) {
            dict.cancel();
            dict = null;
        }
        try {
            if (rec != null) {
                rec.cancel();
                rec.destroy();
            }
        } catch (Throwable ignored) {
        }
        rec = null;
        listening = false;
        if (rings != null) rings.setActive(false);
    }

    private final RecognitionListener listener = new RecognitionListener() {
        @Override public void onReadyForSpeech(Bundle params) {
            setStatus("گوش می‌دم… صحبت کن");
        }

        @Override public void onBeginningOfSpeech() {}

        @Override public void onRmsChanged(float rmsdB) {
            rings.level(rmsdB);
        }

        @Override public void onBufferReceived(byte[] buffer) {}

        @Override public void onEndOfSpeech() {
            setStatus("در حال نوشتن…");
        }

        @Override public void onError(int error) {
            if (closed) return;
            setState(false);
            String why;
            switch (error) {
                case SpeechRecognizer.ERROR_NO_MATCH:
                case SpeechRecognizer.ERROR_SPEECH_TIMEOUT:
                    why = "چیزی نشنیدم – دوباره روی میکروفون بزن";
                    misses++;
                    break;
                case SpeechRecognizer.ERROR_NETWORK:
                case SpeechRecognizer.ERROR_NETWORK_TIMEOUT:
                case 11: // ERROR_SERVER_DISCONNECTED
                    why = "اینترنت لازمه (یا «آفلاین» رو روشن کن اگه بسته‌ی زبان رو داری)";
                    break;
                case SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS:
                    why = "اجازه‌ی میکروفون داده نشده";
                    break;
                case SpeechRecognizer.ERROR_RECOGNIZER_BUSY:
                    why = "سرویس صدا مشغوله، یه لحظه بعد دوباره بزن";
                    destroyRecognizer();
                    break;
                case 12: // ERROR_LANGUAGE_NOT_SUPPORTED
                case 13: // ERROR_LANGUAGE_UNAVAILABLE
                    why = "این زبان روی گوشیت پشتیبانی نمی‌شه (برای آفلاین بسته‌ی زبان رو نصب کن)";
                    break;
                default:
                    why = "خطای تایپ صوتی (" + error + ") – دوباره امتحان کن";
            }
            finishComposing();
            setStatus(why);
            stateText = "error:" + error;
            if (sp.getBoolean("km_voice_continuous", false) && !userStopped && misses < 2
                    && (error == SpeechRecognizer.ERROR_NO_MATCH || error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT)) {
                postDelayed(new Runnable() {
                    @Override public void run() {
                        if (!closed && !listening) start();
                    }
                }, 300);
            }
        }

        @Override public void onResults(Bundle results) {
            if (closed) return;
            setState(false);
            misses = 0;
            ArrayList<String> r = results == null ? null : results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
            String text = r == null || r.isEmpty() ? "" : r.get(0);
            boolean stop = handleFinal(text);
            live.setText(text);
            if (!stop && sp.getBoolean("km_voice_continuous", false) && !userStopped) {
                setStatus("گوش می‌دم… صحبت کن");
                postDelayed(new Runnable() {
                    @Override public void run() {
                        if (!closed && !listening) start();
                    }
                }, 250);
            } else {
                setStatus("برای ادامه روی میکروفون بزن");
            }
        }

        @Override public void onPartialResults(Bundle partial) {
            if (closed) return;
            ArrayList<String> r = partial == null ? null : partial.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
            String text = r == null || r.isEmpty() ? "" : r.get(0);
            if (text.length() == 0) return;
            live.setText(text);
            InputConnection ic = ims.getCurrentInputConnection();
            if (ic != null) ic.setComposingText(lead(ic) + text, 1);
        }

        @Override public void onEvent(int eventType, Bundle params) {}
    };

    // ------------------------------------------------------------------ text + commands
    private String pendingLead;

    /** A space before the phrase unless the field is empty or already ends with a space / new line. */
    private String lead(InputConnection ic) {
        if (pendingLead != null) return pendingLead;
        CharSequence before = ic.getTextBeforeCursor(1, 0);
        pendingLead = before == null || before.length() == 0 || Character.isWhitespace(before.charAt(0)) ? "" : " ";
        return pendingLead;
    }

    private void finishComposing() {
        try {
            InputConnection ic = ims.getCurrentInputConnection();
            if (ic != null) ic.finishComposingText();
        } catch (Throwable ignored) {
        }
        pendingLead = null;
    }

    /** Commits a final phrase (after commands). Returns true when it asked to stop. */
    boolean handleFinal(String raw) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return false;
        String text = raw == null ? "" : raw.trim();
        boolean cmds = sp.getBoolean("km_voice_commands", true);
        if (cmds) {
            String n = norm(text);
            if (n.equals("تمام") || n.equals("بسه") || n.equals("توقف") || n.equals("stop") || n.equals("stop listening")) {
                ic.setComposingText("", 1);
                finishComposing();
                userStopped = true;
                return true;
            }
            if (n.equals("پاک کن") || n.equals("حذف کن") || n.equals("delete") || n.equals("delete that") || n.equals("undo")) {
                ic.setComposingText("", 1);
                finishComposing();
                undoLast();
                return false;
            }
            if (n.equals("همه رو پاک کن") || n.equals("همه را پاک کن") || n.equals("پاک کردن همه") || n.equals("clear all")) {
                ic.setComposingText("", 1);
                finishComposing();
                CharSequence b = ic.getTextBeforeCursor(10000, 0), a = ic.getTextAfterCursor(10000, 0);
                ic.beginBatchEdit();
                ic.deleteSurroundingText(b == null ? 0 : b.length(), a == null ? 0 : a.length());
                ic.endBatchEdit();
                lastCommitted = null;
                return false;
            }
            if (n.equals("بفرست") || n.equals("ارسال") || n.equals("ارسال کن") || n.equals("send") || n.equals("send it")) {
                ic.setComposingText("", 1);
                finishComposing();
                send();
                return true;
            }
            text = commands(text);
        }
        if (text.length() == 0) {
            ic.setComposingText("", 1);
            finishComposing();
            return false;
        }
        String l = lead(ic);
        // no space before punctuation that a command produced at the very start
        if (text.length() > 0 && ".،,؟?!:؛\n".indexOf(text.charAt(0)) >= 0) l = "";
        String out = l + text;
        ic.setComposingText(out, 1);
        ic.finishComposingText();
        pendingLead = null;
        lastCommitted = out;
        return false;
    }

    static String norm(String s) {
        return s.trim().toLowerCase(java.util.Locale.ROOT).replace('ي', 'ی').replace('ك', 'ک').replace("\u200c", " ").replaceAll("[.!?؟،,]+$", "").replaceAll("\\s+", " ");
    }

    static final String[][] PUNCT = {
            {"علامت سوال", "؟"}, {"علامت سؤال", "؟"}, {"علامت تعجب", "!"}, {"خط بعد", "\n"}, {"خط جدید", "\n"},
            {"ویرگول", "،"}, {"دو نقطه", ":"}, {"نقطه ویرگول", "؛"},
            {"question mark", "?"}, {"exclamation mark", "!"}, {"exclamation point", "!"}, {"new line", "\n"},
            {"comma", ","}, {"full stop", "."}, {"colon", ":"}};
    static final String[][] EMOJI = {
            {"خنده", "😂"}, {"لبخند", "🙂"}, {"قلب", "❤️"}, {"گریه", "😢"}, {"بوس", "😘"}, {"لایک", "👍"},
            {"گل", "🌹"}, {"عصبانی", "😡"}, {"تعجب", "😮"}, {"چشمک", "😉"}, {"دعا", "🙏"}, {"آتش", "🔥"}, {"خجالت", "😊"},
            {"ناراحت", "😔"}, {"دست", "👋"}, {"تشکر", "🙏"}, {"جشن", "🎉"},
            {"laughing", "😂"}, {"smile", "🙂"}, {"heart", "❤️"}, {"crying", "😢"}, {"kiss", "😘"}, {"thumbs up", "👍"},
            {"fire", "🔥"}, {"rose", "🌹"}, {"angry", "😡"}, {"wink", "😉"}, {"pray", "🙏"}, {"party", "🎉"}};

    /** Spoken punctuation and emoji → symbols. «نقطه» / «period» only when said last (they are also real words). */
    static String commands(String text) {
        String t = " " + text.replace('ي', 'ی').replace('ك', 'ک') + " ";
        for (String[] e : EMOJI) {
            t = replaceWord(t, "شکلک " + e[0], e[1]);
            t = replaceWord(t, "ایموجی " + e[0], e[1]);
            t = replaceWordCi(t, e[0] + " emoji", e[1]);
        }
        for (String[] p : PUNCT) t = p[0].matches("[a-z ]+") ? replaceWordCi(t, p[0], p[1]) : replaceWord(t, p[0], p[1]);
        String s = t.trim();
        String low = s.toLowerCase(java.util.Locale.ROOT);
        if (s.endsWith(" نقطه") || s.equals("نقطه")) s = s.substring(0, s.length() - "نقطه".length()).trim() + ".";
        else if (low.endsWith(" period") || low.equals("period")) s = s.substring(0, s.length() - "period".length()).trim() + ".";
        // tidy spaces around the symbols
        s = s.replaceAll("\\s+([.،,؟?!:؛])", "$1").replaceAll(" *\n *", "\n");
        return s;
    }

    private static String replaceWord(String t, String w, String r) {
        return t.replace(" " + w + " ", " " + r + " ");
    }

    private static String replaceWordCi(String t, String w, String r) {
        return t.replaceAll("(?i)(?<=\\s)" + java.util.regex.Pattern.quote(w) + "(?=\\s)", java.util.regex.Matcher.quoteReplacement(r));
    }

    void undoLast() {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        finishComposing();
        if (lastCommitted == null || lastCommitted.length() == 0) {
            setStatus("جمله‌ای برای پاک کردن نیست");
            return;
        }
        CharSequence before = ic.getTextBeforeCursor(lastCommitted.length(), 0);
        if (before != null && before.toString().equals(lastCommitted)) {
            ic.deleteSurroundingText(lastCommitted.length(), 0);
            setStatus("جمله‌ی آخر پاک شد");
        } else {
            setStatus("جمله‌ی آخر عوض شده، دستی پاکش کن");
        }
        lastCommitted = null;
        live.setText("");
    }

    void send() {
        finishComposing();
        InputConnection ic = ims.getCurrentInputConnection();
        EditorInfo ei = ims.getCurrentInputEditorInfo();
        if (ic == null) return;
        int action = ei == null ? EditorInfo.IME_ACTION_NONE : ei.imeOptions & EditorInfo.IME_MASK_ACTION;
        if (ei != null && (ei.imeOptions & EditorInfo.IME_FLAG_NO_ENTER_ACTION) == 0 && action != EditorInfo.IME_ACTION_NONE && action != EditorInfo.IME_ACTION_UNSPECIFIED) {
            ic.performEditorAction(action);
        } else {
            ic.commitText("\n", 1);
        }
        lastCommitted = null;
    }

    // ------------------------------------------------------------------ no speech service on the phone
    private void noService() {
        setState(false);
        stateText = "noservice";
        final String voiceIme = voiceImeId(ims);
        if (voiceIme != null) {
            setStatus("سرویس تشخیص گفتار پیدا نشد؛ با دکمه‌ی میکروفون به «تایپ صوتی گوگل» می‌ری");
            mic.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    try {
                        if (Build.VERSION.SDK_INT >= 28) ims.switchInputMethod(voiceIme);
                    } catch (Throwable ignored) {
                    }
                }
            });
        } else {
            setStatus("روی گوشیت سرویس تشخیص گفتار نیست؛ برنامه‌ی Google یا «Speech Recognition & Synthesis» رو نصب کن");
        }
    }

    /** Another installed keyboard that offers a voice subtype (Google voice typing), or null. */
    static String voiceImeId(Context c) {
        try {
            android.view.inputmethod.InputMethodManager imm = (android.view.inputmethod.InputMethodManager) c.getSystemService(Context.INPUT_METHOD_SERVICE);
            for (android.view.inputmethod.InputMethodInfo info : imm.getEnabledInputMethodList()) {
                if (info.getPackageName().equals(c.getPackageName())) continue;
                for (int i = 0; i < info.getSubtypeCount(); i++)
                    if ("voice".equals(info.getSubtypeAt(i).getMode())) return info.getId();
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    // ------------------------------------------------------------------ CI hook
    String state() {
        return "state=" + stateText + "|lang=" + lang + "|live=" + live.getText() + "|status=" + status.getText();
    }

    // ------------------------------------------------------------------ the rings
    static final class Rings extends View {
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final int color;
        private float level, shown, phase;
        private boolean active;

        Rings(Context c, int color) {
            super(c);
            this.color = color;
        }

        void setActive(boolean on) {
            active = on;
            if (!on) level = 0;
            invalidate();
        }

        void level(float rmsdB) {
            // rmsdB is about -2 (silence) … 10 (loud)
            level = Math.max(0f, Math.min(1f, (rmsdB + 2f) / 12f));
        }

        @Override protected void onDraw(Canvas c) {
            float cx = getWidth() / 2f, cy = getHeight() / 2f;
            float base = Math.min(Ui.dp(getContext(), 36), Math.min(cx, cy) - Ui.dp(getContext(), 4));
            float room = Math.min(cx, cy) - base;
            shown += (level - shown) * 0.25f;
            phase += 0.035f;
            if (phase > 1f) phase -= 1f;
            p.setStyle(Paint.Style.FILL);
            if (active) {
                for (int i = 0; i < 3; i++) {
                    float k = (phase + i / 3f) % 1f;
                    float r = Math.min(Math.min(cx, cy), base + room * (0.25f + 0.75f * k) * (0.45f + 0.55f * shown));
                    p.setColor((color & 0x00FFFFFF) | ((int) (70 * (1f - k)) << 24));
                    c.drawCircle(cx, cy, r, p);
                }
                p.setColor((color & 0x00FFFFFF) | 0x33000000);
                c.drawCircle(cx, cy, base + room * 0.35f * shown, p);
                postInvalidateOnAnimation();
            } else {
                p.setColor((color & 0x00FFFFFF) | 0x1A000000);
                c.drawCircle(cx, cy, Math.min(Math.min(cx, cy), base + Ui.dp(getContext(), 10)), p);
            }
        }
    }
}
