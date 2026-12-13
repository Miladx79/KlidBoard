package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;

/** 3.11: keyboard size and key spacing (replaces the old SizeChanger screen, same settings). */
public class SizeActivity extends Activity {
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        build();
    }

    private void put(String k, int v) {
        sp.edit().putInt(k, v).putBoolean("size_change", true).apply();
    }

    private void build() {
        LinearLayout col = Ios.page(this, Lang.t("اندازه و فاصله کلیدها"), true);
        LinearLayout g = Ios.section(col, Lang.t("ارتفاع کیبورد"), Lang.t("درصدی از ارتفاع صفحه‌ی گوشی."));
        final boolean man = sp.getBoolean("man_size", false);
        Switch s1 = Ios.toggle(this, man, new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton c, boolean on) {
                sp.edit().putBoolean("man_size", on).putBoolean("size_change", true).apply();
                build();
            }
        });
        Ios.bindRowToSwitch(Ios.row(g, "km_s_unfold_more", Ios.ORANGE, Lang.t("تنظیم دستی ارتفاع"), null, s1, null), s1);
        if (man) {
            Ios.slider(g, "km_s_keyboard", Ios.BLUE, Lang.t("حالت عمودی"), null, 20, 80, sp.getInt("size_p", 50), "٪", new Ios.IntListener() {
                @Override public void onValue(int v) { put("size_p", v); }
            });
            Ios.slider(g, "km_s_keyboard_alt", Ios.TEAL, Lang.t("حالت افقی"), null, 20, 80, sp.getInt("size_l", 50), "٪", new Ios.IntListener() {
                @Override public void onValue(int v) { put("size_l", v); }
            });
        }
        LinearLayout g2 = Ios.section(col, Lang.t("فاصله‌ی کلیدها"), null);
        final boolean gap = sp.getBoolean("man_gap", false);
        Switch s2 = Ios.toggle(this, gap, new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton c, boolean on) {
                sp.edit().putBoolean("man_gap", on).putBoolean("size_change", true).apply();
                build();
            }
        });
        Ios.bindRowToSwitch(Ios.row(g2, "km_s_arrow_range", Ios.PURPLE, Lang.t("تنظیم دستی حاشیه و فاصله"), null, s2, null), s2);
        if (gap) {
            Ios.slider(g2, "km_s_unfold_more", Ios.PINK, Lang.t("فاصله‌ی ردیف‌ها"), null, 0, 100, sp.getInt("size_g", 0), " px", new Ios.IntListener() {
                @Override public void onValue(int v) { put("size_g", v); }
            });
            Ios.slider(g2, "km_s_arrow_range", Ios.INDIGO, Lang.t("فاصله‌ی افقی کلیدها"), null, 0, 50, sp.getInt("size_hg", 0), " px", new Ios.IntListener() {
                @Override public void onValue(int v) { put("size_hg", v); }
            });
        }
        LinearLayout g3 = Ios.section(col, Lang.t("ردیف آخر"), null);
        Ios.row(g3, "km_s_space_bar", Ios.PURPLE, Lang.t("پهنا و ترتیب دکمه‌های ردیف آخر"), null, null, new android.view.View.OnClickListener() {
            @Override public void onClick(android.view.View v) {
                startActivity(new android.content.Intent(SizeActivity.this, BottomRowActivity.class));
            }
        });
    }
}
