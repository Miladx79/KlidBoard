package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Theme gallery with a real preview of each keyboard skin. */
public class ThemePicker extends Activity {
    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("پوسته‌ها");
        build();
    }

    private void build() {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        String cur = sp.getString("theme", "8");
        String[] names = getResources().getStringArray(Ui.res(this, "theme", "array"));
        String[] vals = getResources().getStringArray(Ui.res(this, "themeval", "array"));
        int surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        int onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        int variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        int primary = Ui.color(this, "km_primary", Ui.LAPIS);

        LinearLayout root = Ios.page(this, "پوسته‌ها", true);
        TextView intro = Ui.text(this, "روی هر پوسته بزن تا روی کیبورد اعمال بشه.", 13.5f, variant, false);
        intro.setPadding(dp(10), dp(4), dp(10), dp(10));
        root.addView(intro);

        // newest first: 21..15, then classics
        int[] order = new int[vals.length];
        int k = 0;
        for (int i = vals.length - 1; i >= 14; i--) order[k++] = i;
        for (int i = 0; i < 14 && i < vals.length; i++) order[k++] = i;

        LinearLayout row = null;
        for (int n = 0; n < k; n++) {
            final int i = order[n];
            if (n % 2 == 0) {
                row = new LinearLayout(this);
                root.addView(row);
            }
            final String v = vals[i];
            boolean sel = v.equals(cur);
            boolean needs12 = (v.equals("21") || v.equals("22")) && Build.VERSION.SDK_INT < 31;
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(8), dp(8), dp(8), dp(10));
            GradientDrawable g = new GradientDrawable();
            g.setColor(surface);
            g.setCornerRadius(dp(24));
            if (sel) g.setStroke(dp(3), primary);
            card.setBackground(Ui.ripple(g, Ui.alpha(primary, 0x33)));

            FrameLayout pf = new FrameLayout(this);
            ImageView prev = new ImageView(this);
            int pr = Ui.res(this, "km_tp_" + v, "drawable");
            View mock = pr == 0 ? mock(this, v) : null;
            if (pr != 0) prev.setImageResource(pr);
            prev.setScaleType(ImageView.ScaleType.FIT_XY);
            prev.setAdjustViewBounds(true);
            prev.setClipToOutline(true);
            prev.setBackground(Ui.round(0xFF2B2F3A, dp(16)));
            pf.addView(mock != null ? mock : prev, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, mock != null ? dp(150) : ViewGroup.LayoutParams.WRAP_CONTENT));
            if (sel) {
                ImageView check = new ImageView(this);
                check.setImageDrawable(Ui.tinted(this, "km_ic_check", primary));
                check.setBackground(Ui.round(0xFFFFFFFF, dp(14)));
                FrameLayout.LayoutParams cl = new FrameLayout.LayoutParams(dp(28), dp(28));
                cl.gravity = Gravity.TOP | Gravity.END;
                cl.setMargins(dp(6), dp(6), dp(6), dp(6));
                pf.addView(check, cl);
            }
            card.addView(pf);
            String label = names[i].replace("✨ ", "").replace("🎨 ", "").replace(" (جدید)", "");
            TextView t = Ui.text(this, label, 13.5f, onSurface, true);
            t.setPadding(dp(4), dp(8), dp(4), 0);
            t.setMaxLines(2);
            card.addView(t);
            if (needs12) card.addView(Ui.text(this, "نیاز به اندروید ۱۲ به بالا", 11.5f, variant, false));
            if (needs12) card.setAlpha(0.55f);
            final boolean disabled = needs12;
            card.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View view) {
                    if (disabled) return;
                    sp.edit().putString("theme", v).apply();
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(5), dp(5), dp(5), dp(5));
            row.addView(card, lp);
        }
        if (k % 2 == 1) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
    }

    /** Drawn preview for themes that have no screenshot yet: real key drawables on the theme background. */
    static View mock(android.app.Activity a, String v) {
        String n;
        try {
            n = ModernThemes.stem(Integer.parseInt(v));
        } catch (Throwable t) {
            n = null;
        }
        if (n == null) return null;
        int bg = Ui.res(a, "km_" + n + "_bg", "color"), tx = Ui.res(a, "km_" + n + "_text", "color");
        int key = Ui.res(a, "km_" + n + "_key", "drawable"), func = Ui.res(a, "km_" + n + "_func", "drawable");
        if (bg == 0 || key == 0) return null;
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(Ui.dp(a, 4), Ui.dp(a, 6), Ui.dp(a, 4), Ui.dp(a, 4));
        box.setBackground(Ui.round(a.getResources().getColor(bg), Ui.dp(a, 16)));
        box.setClipToOutline(true);
        String[][] rows = {{"ض", "ص", "ث", "ق", "ف", "غ"}, {"ش", "س", "ی", "ب", "ل", "ا"}, {"⇧", "ظ", "ط", "ز", "ر", "⌫"}};
        for (int r = 0; r < 3; r++) {
            LinearLayout row = new LinearLayout(a);
            for (int k = 0; k < 6; k++) {
                TextView t = new TextView(a);
                boolean fn = r == 2 && (k == 0 || k == 5);
                t.setBackgroundResource(fn && func != 0 ? func : key);
                t.setText(rows[r][k]);
                t.setGravity(Gravity.CENTER);
                t.setTextSize(12);
                t.setIncludeFontPadding(false);
                if (tx != 0) t.setTextColor(a.getResources().getColor(tx));
                row.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
            }
            box.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        }
        return box;
    }
}
