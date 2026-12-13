package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;

/** 3.11: key font, text size and two-colour keys (replaces the old KeyOptim screen, same settings). */
public class KeysActivity extends Activity {
    private SharedPreferences sp;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        build();
    }

    private void build() {
        LinearLayout col = Ios.page(this, Lang.t("فونت و متن کلیدها"), true);
        LinearLayout g = Ios.section(col, Lang.t("فونت"), null);
        String font = "";
        try {
            com.milad.klidboard.customize.q fr = new com.milad.klidboard.customize.q(this);
            int i = sp.getInt("mkeyfont", 10);
            if (i >= 0 && i < fr.a.length) font = fr.a[i].replace("✨ ", "").replace("فونت ", "");
        } catch (Throwable ignored) {
        }
        Ios.row(g, "km_s_text_fields", Ios.PURPLE, Lang.t("فونت کلیدها"), null, Ios.value(this, font), new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(KeysActivity.this, FontPicker.class));
            }
        });
        Ios.slider(g, "km_s_format_size", Ios.ORANGE, Lang.t("اندازه‌ی حروف"), null, 12, 30, sp.getInt("mkeyfontsize", 18), "", new Ios.IntListener() {
            @Override public void onValue(int v) {
                sp.edit().putInt("mkeyfontsize", v).apply();
            }
        });
        LinearLayout g2 = Ios.section(col, Lang.t("رنگ دوگانه‌ی کلیدها"), Lang.t("کلیدهای عدد و عملیاتی (شیفت، حذف، اینتر) با رنگ جدا."));
        sw(g2, "km_s_pin", Ios.BLUE, "رنگ جدا برای کلیدهای عددی", "mbgcnum");
        sw(g2, "km_s_smart_button", Ios.TEAL, "رنگ جدا برای کلیدهای عملگر", "mbgcaction");
    }

    private void sw(LinearLayout g, String icon, int color, String title, final String key) {
        Switch s = Ios.toggle(this, sp.getBoolean(key, true), new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton c, boolean on) {
                sp.edit().putBoolean(key, on).apply();
            }
        });
        Ios.bindRowToSwitch(Ios.row(g, icon, color, Lang.t(title), null, s, null), s);
    }
}
