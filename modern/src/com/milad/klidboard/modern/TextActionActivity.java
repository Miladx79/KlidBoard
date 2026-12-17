package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * 3.14: Klid Board in the text-selection menu of every app (Android's PROCESS_TEXT).
 *
 * <p>Select a message in any app → «ترجمه با Klid» shows its translation in a sheet (copy, read aloud, replace
 * when the text is editable), or «فینگلیش به فارسی» turns "salam chetori" into «سلام چطوری». Nothing is sent
 * anywhere until the sheet opens (the user chose it); the translate endpoints are the same as the keyboard's.
 */
public class TextActionActivity extends Activity {
    static final String[][] TARGETS = {{"fa", "فارسی"}, {"en", "انگلیسی"}, {"ar", "عربی"}, {"tr", "ترکی استانبولی"},
            {"de", "آلمانی"}, {"fr", "فرانسوی"}, {"ru", "روسی"}, {"es", "اسپانیایی"}, {"zh-CN", "چینی"}};

    private String text, result, to;
    private boolean readOnly, finglish;
    private TextView out, status;
    private LinearLayout targets;
    private SharedPreferences sp;
    private int primary, onSurface, variant, surface, chipBg;

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Intent in = getIntent();
        CharSequence cs = in == null ? null : in.getCharSequenceExtra(Intent.EXTRA_PROCESS_TEXT);
        if (cs == null && in != null) cs = in.getCharSequenceExtra(Intent.EXTRA_TEXT);
        text = cs == null ? "" : cs.toString().trim();
        readOnly = in == null || in.getBooleanExtra(Intent.EXTRA_PROCESS_TEXT_READONLY, true);
        finglish = getComponentName() != null && getComponentName().getClassName().endsWith("Finglish");
        if (text.length() == 0) {
            finish();
            return;
        }
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        to = sp.getString("km_tr_sel_to", Lang.en() ? "en" : "fa");
        primary = Ui.color(this, "km_primary", Ui.LAPIS);
        onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        chipBg = Ui.alpha(primary, Ui.night(this) ? 0x30 : 0x14);
        Window w = getWindow();
        w.setBackgroundDrawable(new ColorDrawable(0x66000000));
        build();
        run();
    }

    private void build() {
        FrameLayout root = new FrameLayout(this);
        root.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setClickable(true);
        card.setPadding(dp(18), dp(16), dp(18), dp(14));
        card.setBackground(Ui.round(surface, dp(28)));
        card.setTag("ta:card");
        FrameLayout.LayoutParams cl = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cl.gravity = Gravity.BOTTOM;
        cl.setMargins(dp(10), dp(40), dp(10), dp(14));
        root.addView(card, cl);

        // 3.17: header = tile · title · ✕
        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        addRow(head, Ui.squircleIcon(this, finglish ? "km_s_translate" : "km_s_g_translate", primary, 38), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        TextView title = Ui.text(this, Lang.t(finglish ? "فینگلیش به فارسی" : "ترجمه با کلیدبورد"), 17, onSurface, true);
        title.setPadding(dp(12), 0, dp(12), 0);
        title.setGravity((Lang.en() ? Gravity.LEFT : Gravity.RIGHT) | Gravity.CENTER_VERTICAL);
        addRow(head, title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        ImageView x = new ImageView(this);
        x.setImageDrawable(Ui.tinted(this, "km_ic_close", variant));
        x.setScaleType(ImageView.ScaleType.CENTER);
        x.setBackground(Ui.ripple(Ui.oval(chipBg), Ui.alpha(primary, 0x33)));
        x.setTag("ta:close");
        x.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { finish(); }
        });
        addRow(head, x, new LinearLayout.LayoutParams(dp(38), dp(38)));
        card.addView(head);

        // the selected text in its own card, so it's clear what is being translated
        LinearLayout srcCard = new LinearLayout(this);
        srcCard.setOrientation(LinearLayout.VERTICAL);
        srcCard.setPadding(dp(14), dp(10), dp(14), dp(12));
        srcCard.setBackground(Ui.round(Ui.alpha(variant, Ui.night(this) ? 0x30 : 0x12), dp(18)));
        srcCard.setTag("ta:src");
        LinearLayout srcHead = new LinearLayout(this);
        srcHead.setGravity(Gravity.CENTER_VERTICAL);
        TextView srcLabel = Ui.text(this, Lang.t("متن انتخاب‌شده"), 12, variant, true);
        if (Lang.en()) srcLabel.setCompoundDrawables(small("km_s_text_select", variant), null, null, null);
        else {
            srcLabel.setCompoundDrawables(null, null, small("km_s_text_select", variant), null);
            srcLabel.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        }
        srcLabel.setCompoundDrawablePadding(dp(5));
        addRow(srcHead, srcLabel, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        status = Ui.text(this, "", 11.5f, primary, true);
        status.setPadding(dp(10), dp(3), dp(10), dp(3));
        status.setBackground(Ui.round(chipBg, dp(10)));
        status.setVisibility(View.GONE);
        addRow(srcHead, status, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        srcCard.addView(srcHead);
        TextView src = Ui.text(this, text, text.length() <= 40 ? 19 : 15, onSurface, true);
        src.setMaxLines(4);
        src.setEllipsize(TextUtils.TruncateAt.END);
        src.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        src.setPadding(0, dp(6), 0, 0);
        srcCard.addView(src);
        LinearLayout.LayoutParams scl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        scl.topMargin = dp(14);
        card.addView(srcCard, scl);

        if (!finglish) {
            HorizontalScrollView hs = new HorizontalScrollView(this);
            hs.setHorizontalScrollBarEnabled(false);
            targets = new LinearLayout(this);
            hs.addView(targets);
            final HorizontalScrollView fhs = hs;
            hs.post(new Runnable() {
                @Override public void run() {
                    View sel = targets.findViewWithTag("ta:to:" + to);
                    if (sel != null) fhs.scrollTo(Math.max(0, sel.getLeft() - (fhs.getWidth() - sel.getWidth()) / 2), 0);
                }
            });
            card.addView(hs, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
            showTargets();
        }

        ImageView arrow = new ImageView(this);
        arrow.setImageDrawable(Ui.tinted(this, "km_s_arrow_downward", primary));
        arrow.setScaleType(ImageView.ScaleType.CENTER);
        arrow.setBackground(Ui.oval(chipBg));
        LinearLayout.LayoutParams al = new LinearLayout.LayoutParams(dp(30), dp(30));
        al.gravity = Gravity.CENTER_HORIZONTAL;
        al.topMargin = dp(6);
        card.addView(arrow, al);
        ScrollView sv = new ScrollView(this);
        sv.setBackground(Ui.round(chipBg, dp(18)));
        out = Ui.text(this, "", 17, onSurface, false);
        out.setLineSpacing(dp(3), 1f);
        out.setTextIsSelectable(true);
        out.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        out.setPadding(dp(14), dp(12), dp(14), dp(12));
        out.setTag("ta:out");
        sv.addView(out);
        LinearLayout.LayoutParams sl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sl.topMargin = dp(6);
        card.addView(sv, sl);

        LinearLayout acts = new LinearLayout(this);
        acts.setPadding(0, dp(12), 0, 0);
        acts.addView(button("کپی", "km_s_content_copy", "ta:copy", new View.OnClickListener() {
            @Override public void onClick(View v) { copy(); }
        }), btnLp());
        if (!finglish) acts.addView(button("بخوان", "km_s_volume_up", "ta:speak", new View.OnClickListener() {
            @Override public void onClick(View v) { speak(); }
        }), btnLp());
        if (!readOnly) acts.addView(button("جایگزین کن", "km_s_check", "ta:replace", new View.OnClickListener() {
            @Override public void onClick(View v) { replace(); }
        }), btnLp());
        card.addView(acts);
        setContentView(root);
        Lang.apply(root);
    }

    /** The app is not RTL-enabled (layout direction is ignored): Persian rows are filled right to left by hand. */
    private static void addRow(LinearLayout row, View v, LinearLayout.LayoutParams lp) {
        if (Lang.en()) row.addView(v, lp);
        else row.addView(v, 0, lp);
    }

    private android.graphics.drawable.Drawable small(String icon, int color) {
        android.graphics.drawable.Drawable d = Ui.tinted(this, icon, color);
        if (d != null) d.setBounds(0, 0, dp(15), dp(15));
        return d;
    }

    private LinearLayout.LayoutParams btnLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(46), 1f);
        lp.setMargins(dp(3), 0, dp(3), 0);
        return lp;
    }

    private View button(String label, String icon, String tag, View.OnClickListener l) {
        TextView t = Ui.text(this, Lang.t(label), 13.5f, primary, true);
        t.setGravity(Gravity.CENTER);
        t.setSingleLine(true);
        t.setTag(tag);
        t.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, icon, primary), null, null, null);
        t.setCompoundDrawablePadding(dp(4));
        t.setPadding(dp(6), 0, dp(6), 0);
        t.setBackground(Ui.ripple(Ui.round(chipBg, dp(23)), Ui.alpha(primary, 0x33)));
        t.setOnClickListener(l);
        return t;
    }

    private void showTargets() {
        targets.removeAllViews();
        for (final String[] t : TARGETS) {
            boolean on = t[0].equals(to);
            TextView c = Ui.text(this, Lang.t(t[1]), 13, on ? Contrast.ensureText(0xFFFFFFFF, primary) : onSurface, on);
            c.setGravity(Gravity.CENTER);
            c.setPadding(dp(14), 0, dp(14), 0);
            c.setTag("ta:to:" + t[0]);
            c.setBackground(Ui.ripple(Ui.round(on ? primary : chipBg, dp(16)), Ui.alpha(primary, 0x33)));
            c.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    to = t[0];
                    sp.edit().putString("km_tr_sel_to", to).apply();
                    showTargets();
                    run();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(32));
            lp.setMargins(dp(3), dp(4), dp(3), dp(4));
            if (Lang.en()) targets.addView(c, lp);
            else targets.addView(c, 0, lp);
        }
    }

    private void run() {
        result = null;
        out.setText(Lang.t(finglish ? "در حال تبدیل…" : "در حال ترجمه…"));
        status.setText("");
        status.setVisibility(View.GONE);
        final String src = text.length() > 4500 ? text.substring(0, 4500) : text;
        final boolean word = !finglish && src.length() <= 40 && !src.matches("(?s).*\\s.*");
        ClassicTools.Done done = new ClassicTools.Done() {
            @Override public void ok(String tr, String det) {
                if (isFinishing()) return;
                result = tr;
                out.setText(tr);
                if (!finglish && det != null && det.length() > 0) { status.setText(ClassicTools.langName(det)); status.setVisibility(View.VISIBLE); }
                // already in the target language → offer English (or Persian) instead
                if (!finglish && det != null && det.equals(to)) {
                    to = "fa".equals(to) ? "en" : "fa";
                    showTargets();
                    run();
                    return;
                }
                if (word) {
                    final String base = tr;
                    ClassicTools.meanings(src, "auto", to, new ClassicTools.Done() {
                        @Override public void ok(String m, String d) {
                            String only = m.replaceAll("(?m)^[^:\\n]*: ", "").trim();
                            if (!isFinishing() && base.equals(result) && !only.equalsIgnoreCase(base.trim())) out.setText(base + "\n\n" + m);
                        }

                        @Override public void fail(String why) {}
                    });
                }
            }

            @Override public void fail(String why) {
                if (isFinishing()) return;
                out.setText(Lang.t(why));
            }
        };
        if (finglish) Finglish.convert(src, done);
        else ClassicTools.translate(src, "auto", to, done);
    }

    private void copy() {
        if (result == null) return;
        try {
            ((ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("text", result));
            Toast.makeText(this, Lang.t("کپی شد"), Toast.LENGTH_SHORT).show();
        } catch (Throwable ignored) {
        }
        finish();
    }

    private android.speech.tts.TextToSpeech tts;

    private void speak() {
        if (result == null) return;
        final String say = result;
        try {
            if (tts != null) tts.shutdown();
            tts = new android.speech.tts.TextToSpeech(getApplicationContext(), new android.speech.tts.TextToSpeech.OnInitListener() {
                @Override public void onInit(int st) {
                    if (st != android.speech.tts.TextToSpeech.SUCCESS) {
                        Toast.makeText(TextActionActivity.this, Lang.t("موتور تبدیل متن به گفتار روی گوشیت نیست"), Toast.LENGTH_LONG).show();
                        return;
                    }
                    int r = tts.setLanguage(java.util.Locale.forLanguageTag(to));
                    if (r == android.speech.tts.TextToSpeech.LANG_MISSING_DATA || r == android.speech.tts.TextToSpeech.LANG_NOT_SUPPORTED) {
                        // 3.17: no voice for this language on the phone (Persian usually) → Google's online voice
                        if (!OnlineVoice.speak(TextActionActivity.this, say, to))
                            Toast.makeText(TextActionActivity.this, Lang.f("صدای «%s» روی گوشیت نصب نیست (تنظیمات گوشی › تبدیل متن به گفتار)", ClassicTools.langName(to)), Toast.LENGTH_LONG).show();
                        return;
                    }
                    tts.speak(say, android.speech.tts.TextToSpeech.QUEUE_FLUSH, null, "km_sel");
                }
            });
        } catch (Throwable ignored) {
        }
    }

    private void replace() {
        if (result == null) return;
        Intent r = new Intent();
        r.putExtra(Intent.EXTRA_PROCESS_TEXT, result);
        setResult(RESULT_OK, r);
        finish();
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        try {
            if (tts != null) tts.shutdown();
            OnlineVoice.stop();
        } catch (Throwable ignored) {
        }
    }
}
