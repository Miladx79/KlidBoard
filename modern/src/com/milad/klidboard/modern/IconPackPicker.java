package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Pick the smart bar icon pack, each shown on a dark and a light bar. */
public class IconPackPicker extends Activity {
    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        String cur = IconPack.pack(this);
        int surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        int onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        int variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        int primary = Ui.color(this, "km_primary", Ui.LAPIS);
        LinearLayout root = Ios.page(this, "پک آیکون نوار هوشمند", true);
        TextView intro = Ui.text(this, "یه سبک انتخاب کن؛ آیکون‌های نوار هوشمند همون لحظه عوض می‌شن.", 13, variant, false);
        intro.setPadding(Ui.dp(this, 8), Ui.dp(this, 4), Ui.dp(this, 8), Ui.dp(this, 8));
        root.addView(intro);
        String[] sample = {"emoji", "toolboxl", "sellall", "quick", "copy", "paste", "cp"};
        for (int p = 0; p < IconPack.PACKS.length; p++) {
            final String pack = IconPack.PACKS[p];
            boolean sel = pack.equals(cur);
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(14), dp(12), dp(14), dp(14));
            GradientDrawable g = new GradientDrawable();
            g.setColor(surface);
            g.setCornerRadius(dp(26));
            if (sel) g.setStroke(dp(3), primary);
            card.setBackground(Ui.ripple(g, Ui.alpha(primary, 0x33)));
            LinearLayout head = new LinearLayout(this);
            head.setGravity(Gravity.CENTER_VERTICAL);
            head.addView(Ui.text(this, IconPack.NAMES[p], 16, onSurface, true), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (sel) {
                ImageView ck = new ImageView(this);
                ck.setImageDrawable(Ui.tinted(this, "km_ic_check", primary));
                head.addView(ck, new LinearLayout.LayoutParams(dp(24), dp(24)));
            }
            card.addView(head);
            if ("k".equals(pack)) {
                TextView t = Ui.text(this, "آیکون‌های اصلی خود پوسته", 13, variant, false);
                t.setPadding(0, dp(6), 0, 0);
                card.addView(t);
            } else {
                card.addView(strip(pack, sample, true));
                card.addView(strip(pack, sample, false));
            }
            card.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString(IconPack.PREF, pack).apply();
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dp(5), 0, dp(5));
            root.addView(card, lp);
        }
    }

    private View strip(String pack, String[] keys, boolean dark) {
        LinearLayout s = new LinearLayout(this);
        s.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        s.setGravity(Gravity.CENTER);
        s.setBackground(Ui.round(dark ? 0xFF1F2330 : 0xFFEDEFF5, dp(16)));
        for (String k : keys) {
            Drawable d = IconPack.icon(this, pack, k, dark ? 0xFFE9ECF5 : 0xFF3A3F4E, BarOrder.index(k));
            ImageView iv = new ImageView(this);
            iv.setImageDrawable(d);
            iv.setPadding(dp(5), dp(5), dp(5), dp(5));
            s.addView(iv, new LinearLayout.LayoutParams(0, dp(42), 1f));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        lp.topMargin = dp(8);
        s.setLayoutParams(lp);
        return s;
    }
}
