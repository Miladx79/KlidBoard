package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Smart bar arrangement: live preview + drag-to-reorder list with on/off switches. */
public class BarOrderActivity extends Activity {
    static final String[] ICONS = {"km_s_mood", "km_s_dashboard_customize", "km_s_translate", "km_s_chevron_left", "km_s_chevron_left", "km_s_select_all",
            "km_s_badge", "km_s_more_horiz", "km_s_content_cut", "km_s_content_copy", "km_s_content_paste", "km_s_assignment", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz", "km_s_more_horiz"};
    static final int[] COLORS = {Ios.ORANGE, Ios.TEAL, Ios.SKY, Ios.PURPLE, Ios.PINK, Ios.INDIGO, Ios.PINK, Ios.GRAY, Ios.RED, Ios.BLUE, Ios.GREEN, Ios.TEAL, Ios.BLUE, Ios.TEAL, Ios.PURPLE, Ios.ORANGE, Ios.PINK, Ios.INDIGO, Ios.SKY, Ios.GREEN, Ios.BLUE, Ios.TEAL, Ios.PURPLE, Ios.ORANGE, Ios.PINK, Ios.INDIGO, Ios.SKY, Ios.GREEN, Ios.BLUE, Ios.TEAL, Ios.PURPLE, Ios.ORANGE, Ios.PINK};

    private SharedPreferences sp;
    private LinearLayout strip;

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

    private boolean visible(String k) {
        int i = BarOrder.index(k);
        return sp.getBoolean(BarOrder.VIS[i], BarOrder.VIS_DEF[i]);
    }

    private String iconFor(String k) {
        if (Ui.res(this, "km_ip_f_" + k, "drawable") != 0) return "km_ip_f_" + k;
        int ix = BarOrder.index(k);
        String n = ix >= 0 && ix < ICONS.length ? ICONS[ix] : "km_s_more_horiz";
        return Ui.res(this, n, "drawable") != 0 ? n : "km_s_more_horiz";
    }

    private void build() {
        LinearLayout col = Ios.page(this, "چیدمان و دکمه‌ها", true);
        strip = new LinearLayout(this);
        strip.setGravity(Gravity.CENTER_VERTICAL);
        strip.setLayoutDirection(View.LAYOUT_DIRECTION_LTR); // the real bar is always laid out left → right
        strip.setPadding(Ui.dp(this, 8), 0, Ui.dp(this, 8), 0);
        strip.setBackground(Ui.round(0xFF22252E, Ui.dp(this, 18)));
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 54));
        slp.topMargin = Ui.dp(this, 8);
        col.addView(strip, slp);
        refreshStrip();

        LinearLayout box = Ios.section(col, "دکمه‌ها", "دکمه‌ی ≡ رو نگه دار و بکش تا جاش عوض بشه. با کلید روشن/خاموش هر دکمه رو نشون بده یا پنهان کن.");
        DragList dl = new DragList(this);
        List<DragList.Item> items = new ArrayList<DragList.Item>();
        for (String k : BarOrder.order(this)) {
            int i = BarOrder.index(k);
            items.add(new DragList.Item(k, BarOrder.NAMES[i], iconFor(k), COLORS[Math.max(0, i) % COLORS.length], visible(k), true));
        }
        dl.setItems(items);
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                BarOrder.save(BarOrderActivity.this, keys);
                refreshStrip();
            }

            @Override public void onToggle(String key, boolean on) {
                sp.edit().putBoolean(BarOrder.VIS[BarOrder.index(key)], on).apply();
                refreshStrip();
            }
        });
        box.addView(dl);

        LinearLayout sz = Ios.section(col, "اندازه‌ی آیکون‌ها", "بکش تا آیکون‌های نوار بزرگ‌تر یا کوچیک‌تر بشن؛ همین بالا زنده می‌بینی.");
        final android.widget.SeekBar sb = new android.widget.SeekBar(this);
        sb.setMax(IconPack.SIZE_MAX - IconPack.SIZE_MIN);
        sb.setProgress(IconPack.size(this) - IconPack.SIZE_MIN);
        sb.setPadding(Ui.dp(this, 20), Ui.dp(this, 18), Ui.dp(this, 20), Ui.dp(this, 18));
        sb.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(android.widget.SeekBar s, int p, boolean u) {
                if (!u) return;
                sp.edit().putInt(IconPack.SIZE, IconPack.SIZE_MIN + p).apply();
                refreshStrip();
            }
            @Override public void onStartTrackingTouch(android.widget.SeekBar s) {}
            @Override public void onStopTrackingTouch(android.widget.SeekBar s) {}
        });
        sz.addView(sb);

        LinearLayout more = Ios.section(col, null, null);
        Ios.row(more, "km_s_brush", Ios.PURPLE, "پک آیکون", null, Ios.value(this, IconPack.NAMES[java.util.Arrays.asList(IconPack.PACKS).indexOf(IconPack.pack(this))]), new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(BarOrderActivity.this, IconPackPicker.class));
            }
        });
        Ios.row(more, "km_s_settings_backup_restore", Ios.GRAY, "برگشت به چیدمان پیش‌فرض", null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                SharedPreferences.Editor e = sp.edit().remove(BarOrder.PREF);
                for (int i = 0; i < BarOrder.VIS.length; i++) e.putBoolean(BarOrder.VIS[i], BarOrder.VIS_DEF[i]);
                e.remove(IconPack.SIZE);
                e.apply();
                build();
            }
        });
    }

    private void refreshStrip() {
        strip.removeAllViews();
        String pack = IconPack.pack(this);
        if ("k".equals(pack)) pack = "r";
        List<String> keys = new ArrayList<String>();
        for (String k : BarOrder.order(this)) if (visible(k)) keys.add(k);
        int icons = keys.contains("guess") ? keys.size() - 1 : keys.size();
        // same rule as the keyboard: icons are 40dp, but squeeze them evenly instead of overlapping
        float avail = getResources().getDisplayMetrics().widthPixels / getResources().getDisplayMetrics().density - 32 - 16 - (keys.contains("guess") ? 70 : 0);
        int cell = Math.max(24, Math.min(40, (int) (avail / Math.max(1, icons))));
        int iconDp = Math.min(IconPack.size(this), cell - 6);
        for (String k : keys) {
            if ("guess".equals(k)) {
                TextView g = Ui.text(this, "سلام   ممنون   خوبی", 12.5f, 0xCCFFFFFF, false);
                g.setSingleLine(true);
                g.setEllipsize(TextUtils.TruncateAt.END);
                g.setGravity(Gravity.CENTER);
                strip.addView(g, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                continue;
            }
            Drawable d = IconPack.icon(this, pack, k, 0xFFE9ECF5, BarOrder.index(k));
            if (d == null) continue;
            ImageView iv = new ImageView(this);
            iv.setImageDrawable(d);
            int pad = Math.max(0, Math.round((cell - iconDp) / 2f * getResources().getDisplayMetrics().density));
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            iv.setPadding(pad, pad, pad, pad);
            strip.addView(iv, new LinearLayout.LayoutParams(Ui.dp(this, cell), Ui.dp(this, cell)));
        }
    }
}
