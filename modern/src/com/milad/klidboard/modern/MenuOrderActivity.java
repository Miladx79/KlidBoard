package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

/** Order and show/hide manager for the «امکانات بیشتر» tools menu (NxMenu). */
public class MenuOrderActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        LinearLayout col = Ios.page(this, "چیدمان منوی امکانات", true);
        LinearLayout box = Ios.section(col, "ابزارها", "دکمه‌ی ≡ رو نگه دار و بکش تا ترتیب ابزارها عوض بشه. موارد خاموش توی منوی امکانات نشون داده نمی‌شن.");
        DragList dl = new DragList(this);
        List<DragList.Item> items = new ArrayList<DragList.Item>();
        int[] vivid = {Ios.BLUE, Ios.ORANGE, Ios.TEAL, Ios.RED, Ios.PURPLE, Ios.PINK, Ios.INDIGO, Ios.GREEN, Ios.SKY, Ios.AMBER};
        List<String[]> list = NxMenu.ordered(this, true);
        for (int i = 0; i < list.size(); i++) {
            String[] it = list.get(i);
            items.add(new DragList.Item(it[0], it[2], it[1], vivid[i % vivid.length], !NxMenu.isHidden(this, it[0]), true));
        }
        dl.setItems(items);
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                StringBuilder s = new StringBuilder();
                for (String k : keys) s.append(s.length() > 0 ? "," : "").append(k);
                sp.edit().putString(NxMenu.PREF_ORDER, s.toString()).putBoolean("nx_dirty", true).apply();
            }

            @Override public void onToggle(String key, boolean on) {
                List<String> h = new ArrayList<String>();
                for (String x : sp.getString(NxMenu.PREF_HIDDEN, "").split(",")) {
                    if (x.length() > 0 && !x.equals(key)) h.add(x);
                }
                if (!on) h.add(key);
                StringBuilder s = new StringBuilder();
                for (String k : h) s.append(s.length() > 0 ? "," : "").append(k);
                sp.edit().putString(NxMenu.PREF_HIDDEN, s.toString()).putBoolean("nx_dirty", true).apply();
            }
        });
        box.addView(dl);

        LinearLayout reset = Ios.section(col, null, null);
        Ios.row(reset, "km_s_refresh", Ios.BLUE, Lang.t("بازگشت به ترتیب پیش‌فرض"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().remove(NxMenu.PREF_ORDER).remove(NxMenu.PREF_HIDDEN).putBoolean("nx_dirty", true).apply();
                build();
            }
        });
    }
}
