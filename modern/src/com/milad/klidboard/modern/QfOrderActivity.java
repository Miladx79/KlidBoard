package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.LinearLayout;

import java.util.ArrayList;
import java.util.List;

/** Order / show-hide of the "اطلاعات سریع" categories in the keyboard menu. */
public class QfOrderActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        LinearLayout col = Ios.page(this, "چیدمان منوی اطلاعات سریع", true);
        LinearLayout box = Ios.section(col, "دسته‌ها", "دکمه‌ی ≡ رو نگه دار و بکش تا ترتیب منو روی کیبورد عوض بشه. دسته‌های خاموش توی منو نشون داده نمی‌شن.");
        DragList dl = new DragList(this);
        List<DragList.Item> items = new ArrayList<DragList.Item>();
        for (QuickFill.Cat c : QuickFill.ordered(this, true))
            items.add(new DragList.Item(c.id, c.label, c.icon, c.color, !QuickFill.hidden(this, c.id), true));
        dl.setItems(items);
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                StringBuilder s = new StringBuilder();
                for (String k : keys) s.append(s.length() > 0 ? "," : "").append(k);
                sp.edit().putString("km_qf_order", s.toString()).apply();
            }

            @Override public void onToggle(String key, boolean on) {
                List<String> h = new ArrayList<String>();
                for (String x : sp.getString("km_qf_hidden", "").split(",")) if (x.length() > 0 && !x.equals(key)) h.add(x);
                if (!on) h.add(key);
                StringBuilder s = new StringBuilder();
                for (String k : h) s.append(s.length() > 0 ? "," : "").append(k);
                sp.edit().putString("km_qf_hidden", s.toString()).apply();
            }
        });
        box.addView(dl);
    }
}
