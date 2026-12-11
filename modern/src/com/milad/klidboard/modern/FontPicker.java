package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.milad.klidboard.customize.q;

/** Key font picker: every font drawn in itself on a mini keyboard, plus a live size slider. */
public class FontPicker extends Activity {
    static final String FONT = "mkeyfont", SIZE = "mkeyfontsize";
    static final int MIN = 12, MAX = 30;

    private SharedPreferences sp;
    private q fonts;
    private LinearLayout preview;
    private final java.util.HashMap<Integer, Typeface> cache = new java.util.HashMap<Integer, Typeface>();

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        fonts = new q(this);
        build();
    }

    private Typeface face(int i) {
        Typeface t = cache.get(i);
        if (t == null) {
            try {
                t = fonts.a(i);
            } catch (Throwable e) {
                t = Typeface.DEFAULT;
            }
            cache.put(i, t);
        }
        return t;
    }

    private String clean(String name) {
        return name.replace("✨ ", "").replace("فونت ", "");
    }

    private void build() {
        int cur = sp.getInt(FONT, 0);
        if (cur < 0 || cur >= fonts.a.length) cur = 0;
        LinearLayout col = Ios.page(this, "فونت کلیدها", true);

        preview = new LinearLayout(this);
        preview.setOrientation(LinearLayout.VERTICAL);
        preview.setPadding(dp(6), dp(8), dp(6), dp(8));
        preview.setBackground(Ui.round(0xFF22252E, dp(22)));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.topMargin = dp(8);
        col.addView(preview, plp);
        drawPreview(cur);

        LinearLayout sz = Ios.section(col, "اندازه‌ی حروف", null);
        final TextView val = Ui.text(this, "", 13, Ios.fg2(this), false);
        val.setGravity(Gravity.CENTER);
        val.setPadding(0, dp(10), 0, 0);
        sz.addView(val);
        SeekBar sb = new SeekBar(this);
        sb.setMax(MAX - MIN);
        int size = Math.max(MIN, Math.min(MAX, sp.getInt(SIZE, 18)));
        sb.setProgress(size - MIN);
        val.setText(Lang.f("اندازه: %s", Lang.en() ? String.valueOf(size) : Tools.faDigits(String.valueOf(size))));
        sb.setPadding(dp(20), dp(12), dp(20), dp(18));
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean u) {
                if (!u) return;
                sp.edit().putInt(SIZE, MIN + p).apply();
                val.setText(Lang.f("اندازه: %s", Lang.en() ? String.valueOf(MIN + p) : Tools.faDigits(String.valueOf(MIN + p))));
                drawPreview(sp.getInt(FONT, 0));
            }
            @Override public void onStartTrackingTouch(SeekBar s) {}
            @Override public void onStopTrackingTouch(SeekBar s) {}
        });
        sz.addView(sb);

        LinearLayout box = Ios.section(col, "فونت‌ها", "روی هر فونت بزن تا روی کلیدها بشینه؛ همون بالا زنده می‌بینی.");
        int primary = Ios.accent(this);
        for (int i = 0; i < fonts.a.length; i++) {
            final int idx = i;
            boolean sel = i == cur;
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(16), dp(10), dp(16), dp(10));
            row.setBackground(Ui.ripple(Ui.round(sel ? Ui.alpha(primary, 0x1A) : 0x00000000, dp(14)), Ui.alpha(primary, 0x33)));
            LinearLayout texts = new LinearLayout(this);
            texts.setOrientation(LinearLayout.VERTICAL);
            TextView name = Ui.text(this, clean(fonts.a[i]) + (i == 0 ? "" : ""), 13, sel ? primary : Ios.fg2(this), sel);
            texts.addView(name);
            TextView sample = Ui.text(this, "سلام، چطوری؟  Hello ۱۲۳", 19, Ios.fg(this), false);
            sample.setTypeface(face(i));
            sample.setSingleLine(true);
            texts.addView(sample);
            row.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (sel) {
                ImageView ck = new ImageView(this);
                ck.setImageDrawable(Ui.tinted(this, "km_ic_check", primary));
                row.addView(ck, new LinearLayout.LayoutParams(dp(24), dp(24)));
            }
            row.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putInt(FONT, idx).apply();
                    build();
                }
            });
            box.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
    }

    private void drawPreview(int font) {
        preview.removeAllViews();
        preview.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        Typeface tf = face(font);
        float size = Math.max(MIN, Math.min(MAX, sp.getInt(SIZE, 18)));
        String[][] rows = {{"ض", "ص", "ث", "ق", "ف", "غ", "ع", "ه", "خ", "ح"}, {"ش", "س", "ی", "ب", "ل", "ا", "ت", "ن", "م", "ک"}, {"ظ", "ط", "ز", "ر", "ذ", "د", "پ", "و", "گ"}};
        for (String[] r : rows) {
            LinearLayout line = new LinearLayout(this);
            line.setGravity(Gravity.CENTER);
            for (int i = r.length - 1; i >= 0; i--) {
                TextView k = new TextView(this);
                k.setText(r[i]);
                k.setTypeface(tf);
                k.setTextSize(size);
                k.setTextColor(0xFFF1F3FA);
                k.setGravity(Gravity.CENTER);
                k.setIncludeFontPadding(false);
                GradientDrawable g = new GradientDrawable();
                g.setColor(0xFF353A47);
                g.setCornerRadius(dp(8));
                k.setBackground(g);
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(44), 1f);
                lp.setMargins(dp(2), dp(3), dp(2), dp(3));
                if (r.length < 10 && (i == r.length - 1 || i == 0)) lp.weight = 1.5f;
                line.addView(k, lp);
            }
            preview.addView(line);
        }
    }
}
