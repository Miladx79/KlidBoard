package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 3.26: Typing Speed Test & Per-Key Error Report (inspired by Samsung Keys Cafe).
 */
public class TypingTestActivity extends Activity {
    private static final String[] FA_SAMPLES = {
            "سلام وقت بخیر امیدوارم امروز روز خوبی داشته باشی و همه کارهایت به خوبی پیش برود",
            "کیبورد فارسی سریع و هوشمند کلیدبورد تمام پردازش‌ها را روی گوشی انجام می‌دهد",
            "لطفا شماره کارت و کد پیگیری را برای هماهنگی بیشتر تا عصر امروز ارسال کنید"
    };
    private static final String[] EN_SAMPLES = {
            "the quick brown fox jumps over the lazy dog while keeping your privacy safe",
            "fast offline typing with smart predictions makes every daily message effortless",
            "practice typing accurately to see which keys cause the most common mistakes"
    };

    private boolean isFa = true;
    private int idx;
    private long startMs;
    private TextView promptTv, statsTv, errTv;
    private EditText inputEd;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private String target() {
        return isFa ? FA_SAMPLES[idx % FA_SAMPLES.length] : EN_SAMPLES[idx % EN_SAMPLES.length];
    }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("تست سرعت و گزارش تایپ"), true, "km_s_speed", Ios.GREEN);

        LinearLayout top = Ios.section(col, Lang.t("زبان و متن آزمایشی"), null);
        LinearLayout row = new LinearLayout(this);
        row.setPadding(dp(14), dp(8), dp(14), dp(8));
        TextView faBtn = Ui.text(this, Lang.t("فارسی"), 13, isFa ? pal.onPrimary : pal.onSurface, true);
        faBtn.setGravity(Gravity.CENTER);
        faBtn.setPadding(dp(10), dp(7), dp(10), dp(7));
        faBtn.setBackground(Ui.ripple(Ui.round(isFa ? pal.primary : pal.surfaceVariant, dp(10)), pal.ripple));
        faBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { isFa = true; startMs = 0; build(); }
        });
        TextView enBtn = Ui.text(this, "English", 13, !isFa ? pal.onPrimary : pal.onSurface, true);
        enBtn.setGravity(Gravity.CENTER);
        enBtn.setPadding(dp(10), dp(7), dp(10), dp(7));
        enBtn.setBackground(Ui.ripple(Ui.round(!isFa ? pal.primary : pal.surfaceVariant, dp(10)), pal.ripple));
        enBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { isFa = false; startMs = 0; build(); }
        });
        TextView nextBtn = Ui.text(this, Lang.t("متن بعدی"), 13, pal.primaryText, true);
        nextBtn.setGravity(Gravity.CENTER);
        nextBtn.setPadding(dp(10), dp(7), dp(10), dp(7));
        nextBtn.setBackground(Ui.ripple(Ui.round(Ui.alpha(pal.primary, 0x20), dp(10)), pal.ripple));
        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { idx++; startMs = 0; build(); }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(3), 0, dp(3), 0);
        row.addView(faBtn, lp);
        row.addView(enBtn, lp);
        row.addView(nextBtn, lp);
        top.addView(row);

        LinearLayout test = Ios.section(col, Lang.t("متن را دقیقاً تایپ کن"), null);
        promptTv = Ui.text(this, target(), 15.5f, pal.onSurface, true);
        promptTv.setPadding(dp(14), dp(12), dp(14), dp(10));
        promptTv.setLineSpacing(dp(4), 1f);
        test.addView(promptTv);

        inputEd = new EditText(this);
        inputEd.setHint(Lang.t("برای شروع تایپ کن…"));
        inputEd.setTextSize(15);
        inputEd.setMinLines(3);
        inputEd.setTextColor(pal.onSurface);
        inputEd.setHintTextColor(pal.onSurfaceVariant);
        inputEd.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        inputEd.setPadding(dp(12), dp(10), dp(12), dp(10));
        LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ilp.setMargins(dp(14), 0, dp(14), dp(12));
        test.addView(inputEd, ilp);

        LinearLayout rep = Ios.section(col, Lang.t("نتیجه و کلیدهای پراشتباه"), null);
        statsTv = Ui.text(this, Lang.t("سرعت: —  |  دقت: —"), 15, pal.primaryText, true);
        statsTv.setGravity(Gravity.CENTER);
        statsTv.setPadding(dp(14), dp(12), dp(14), dp(6));
        rep.addView(statsTv);

        errTv = Ui.text(this, Lang.t("هنوز خطایی ثبت نشده است."), 13, pal.onSurfaceVariant, false);
        errTv.setGravity(Gravity.CENTER);
        errTv.setPadding(dp(14), dp(4), dp(14), dp(14));
        rep.addView(errTv);

        inputEd.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                String typed = s == null ? "" : s.toString();
                if (typed.isEmpty()) { startMs = 0; return; }
                if (startMs == 0) startMs = System.currentTimeMillis();
                updateStats(typed);
            }
        });
    }

    private void updateStats(String typed) {
        String tgt = target();
        int n = Math.min(typed.length(), tgt.length());
        int ok = 0;
        final Map<Character, Integer> misses = new HashMap<Character, Integer>();
        for (int i = 0; i < n; i++) {
            char tc = tgt.charAt(i), uc = typed.charAt(i);
            if (tc == uc) ok++;
            else if (tc != ' ') {
                Integer c = misses.get(tc);
                misses.put(tc, c == null ? 1 : c + 1);
            }
        }
        double mins = Math.max(0.02, (System.currentTimeMillis() - startMs) / 60000.0);
        int wpm = (int) Math.round((ok / 5.0) / mins);
        int acc = n == 0 ? 100 : (int) Math.round(ok * 100.0 / n);
        statsTv.setText(Lang.f("سرعت: %s WPM  |  دقت: %s%%", Lang.digits(String.valueOf(wpm)), Lang.digits(String.valueOf(acc))));
        if (misses.isEmpty()) {
            errTv.setText(Lang.t(typed.length() >= tgt.length() ? "عالی! بدون حتی یک اشتباه تمام کردی 🎉" : "آفرین، تا اینجا بدون اشتباه!"));
        } else {
            List<Map.Entry<Character, Integer>> list = new ArrayList<Map.Entry<Character, Integer>>(misses.entrySet());
            Collections.sort(list, new Comparator<Map.Entry<Character, Integer>>() {
                @Override public int compare(Map.Entry<Character, Integer> a, Map.Entry<Character, Integer> b) {
                    return b.getValue().compareTo(a.getValue());
                }
            });
            StringBuilder sb = new StringBuilder(Lang.t("کلیدهایی که اشتباه زدی: "));
            for (int i = 0; i < list.size() && i < 6; i++) {
                if (i > 0) sb.append(" · ");
                sb.append("«").append(list.get(i).getKey()).append("» (").append(Lang.digits(String.valueOf(list.get(i).getValue()))).append(")");
            }
            errTv.setText(sb.toString());
        }
    }
}
