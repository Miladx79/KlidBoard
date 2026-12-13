package com.milad.klidboard.modern;

import android.content.Context;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** User-defined order of the smart bar buttons (and of the suggestions area). */
public final class BarOrder {
    private BarOrder() {}

    public static final String PREF = "km_bar_order";
    public static final String[] DEFAULT = {"emoji", "toolboxl", "google", "ctl", "ctr", "sellall", "quick", "guess", "cut", "copy", "paste", "cp", "x_undo", "x_redo", "x_selword", "x_wleft", "x_wright", "x_home", "x_end", "x_delword", "x_pasteplain", "x_calc", "x_digits", "x_qr", "x_zwnj", "x_date", "x_translate", "x_esearch", "x_onehand", "x_incognito", "x_theme", "x_settings", "x_share", "x_hide", "x_lockqi"};
    public static final String[] NAMES = {"شکلک", "جعبه‌ابزار", "جستجوی گوگل", "مکان‌نما به چپ", "مکان‌نما به راست", "انتخاب همه", "اطلاعات سریع", "کلمات پیشنهادی", "برش", "کپی", "چسباندن", "کلیپ‌بورد", "برگرد (Undo)", "دوباره (Redo)", "انتخاب کلمه", "کلمه‌ی قبل", "کلمه‌ی بعد", "اول متن", "آخر متن", "پاک کردن کلمه", "چسباندن بدون قالب", "ماشین‌حساب (حساب کن)", "تبدیل اعداد فارسی/انگلیسی", "کد QR از متن", "نیم‌فاصله", "تاریخ امروز", "ترجمه", "جستجوی شکلک", "حالت یک‌دست", "حالت ناشناس", "تم‌ها", "تنظیمات", "اشتراک‌گذاری متن", "بستن کیبورد", "قفل فوری اطلاعات سریع"};
    public static final String[] VIS = {"sbar_ch_emoji", "sbar_ch_tool", "sbar_ch_google", "sbar_ch_ctl", "sbar_ch_ctr", "sbar_ch_alls", "km_bar_quick", "sbar_ch_guesslay", "sbar_ch_cut", "sbar_ch_copy", "sbar_ch_paste", "sbar_ch_cp", "km_bar_x_undo", "km_bar_x_redo", "km_bar_x_selword", "km_bar_x_wleft", "km_bar_x_wright", "km_bar_x_home", "km_bar_x_end", "km_bar_x_delword", "km_bar_x_pasteplain", "km_bar_x_calc", "km_bar_x_digits", "km_bar_x_qr", "km_bar_x_zwnj", "km_bar_x_date", "km_bar_x_translate", "km_bar_x_esearch", "km_bar_x_onehand", "km_bar_x_incognito", "km_bar_x_theme", "km_bar_x_settings", "km_bar_x_share", "km_bar_x_hide", "km_bar_x_lockqi"};
    public static final boolean[] VIS_DEF = visDefaults();

    /** The first 12 are the classic buttons; every 3.11 «x_» button starts off. */
    private static boolean[] visDefaults() {
        boolean[] classic = {true, true, false, false, false, true, true, true, false, true, true, true};
        boolean[] out = new boolean[DEFAULT.length];
        for (int i = 0; i < out.length; i++) out[i] = i < classic.length && !DEFAULT[i].startsWith("x_") && classic[i];
        return out;
    }

    public static List<String> order(Context c) {
        List<String> out = new ArrayList<String>();
        String s = PreferenceManager.getDefaultSharedPreferences(c).getString(PREF, null);
        if (s != null) for (String k : s.split(",")) if (Arrays.asList(DEFAULT).contains(k) && !out.contains(k)) out.add(k);
        for (String k : DEFAULT) if (!out.contains(k)) out.add(k);
        return out;
    }

    public static void save(Context c, List<String> o) {
        StringBuilder b = new StringBuilder();
        for (String k : o) {
            if (b.length() > 0) b.append(',');
            b.append(k);
        }
        PreferenceManager.getDefaultSharedPreferences(c).edit().putString(PREF, b.toString()).apply();
    }

    public static int index(String key) {
        return Arrays.asList(DEFAULT).indexOf(key);
    }

    static View find(View bar, String key) {
        Context c = bar.getContext();
        if ("quick".equals(key)) return bar.findViewWithTag("quickfill");
        if (key.startsWith("x_")) return bar.findViewWithTag(key);
        String name = "guess".equals(key) ? "smartbar_main_guess_child" : "smartbar_bt_" + key;
        int id = Ui.res(c, name, "id");
        return id == 0 ? null : bar.findViewById(id);
    }

    public static void apply(View bar) {
        if (bar == null) return;
        Context c = bar.getContext();
        View emoji = find(bar, "emoji");
        if (emoji == null || !(emoji.getParent() instanceof ViewGroup)) return;
        ViewGroup row = (ViewGroup) emoji.getParent();
        if (row.findViewWithTag(QuickFillStripTag.TAG) != null) return;
        boolean quickOn = PreferenceManager.getDefaultSharedPreferences(c).getBoolean("km_bar_quick", true);
        View q = find(bar, "quick");
        if (q != null) q.setVisibility(quickOn ? View.VISIBLE : View.GONE);
        // 3.11: extra toolbar buttons (off until turned on in the bar settings)
        android.content.SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(c);
        for (int i = 0; i < DEFAULT.length; i++) {
            if (!DEFAULT[i].startsWith("x_")) continue;
            View x = find(bar, DEFAULT[i]);
            if (x != null) x.setVisibility(sp.getBoolean(VIS[i], VIS_DEF[i]) ? View.VISIBLE : View.GONE);
        }
        fit(row);
        List<String> ord = order(c);
        List<View> views = new ArrayList<View>();
        for (String k : ord) {
            View v = find(bar, k);
            if (v != null && v.getParent() == row) views.add(v);
        }
        boolean same = true;
        int pos = 0;
        for (int i = 0; i < row.getChildCount() && pos < views.size(); i++) {
            View ch = row.getChildAt(i);
            if (!views.contains(ch)) continue;
            if (ch != views.get(pos)) {
                same = false;
                break;
            }
            pos++;
        }
        if (same) return;
        int first = row.getChildCount();
        for (View v : views) first = Math.min(first, row.indexOfChild(v));
        for (View v : views) row.removeView(v);
        for (int i = 0; i < views.size(); i++) row.addView(views.get(i), Math.min(first + i, row.getChildCount()));
    }

    /** Many buttons: shrink them evenly (min 28dp) so the bar never cuts any off and keeps room for words. */
    static void fit(ViewGroup row) {
        try {
            Context c = row.getContext();
            float d = c.getResources().getDisplayMetrics().density;
            int n = 0;
            List<View> icons = new ArrayList<View>();
            for (int i = 0; i < row.getChildCount(); i++) {
                View v = row.getChildAt(i);
                if (v instanceof android.widget.ImageView && v.getVisibility() == View.VISIBLE) icons.add(v);
            }
            n = icons.size();
            if (n == 0) return;
            float avail = c.getResources().getDisplayMetrics().widthPixels / d - 8 - 90;
            int cell = (int) Math.max(28, Math.min(40, avail / n));
            for (View v : icons) {
                ViewGroup.LayoutParams lp = v.getLayoutParams();
                int px = Math.round(cell * d);
                if (lp != null && lp.width != px) {
                    lp.width = px;
                    lp.height = Math.round(40 * d);
                    v.setLayoutParams(lp);
                }
                // keep the icon itself readable (≈20dp) when the cell gets narrow
                int pad = Math.round(Math.max(3, Math.min(9, (cell - 20) / 2f)) * d);
                v.setPadding(pad, Math.round(9 * d), pad, Math.round(9 * d));
            }
        } catch (Throwable ignored) {
        }
    }

    /** Placeholder so apply() never shuffles while another overlay is open. */
    static final class QuickFillStripTag {
        static final String TAG = "km_qf_strip";
    }
}
