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
    public static final String[] DEFAULT = {"emoji", "toolboxl", "google", "ctl", "ctr", "sellall", "quick", "guess", "cut", "copy", "paste", "cp"};
    public static final String[] NAMES = {"شکلک", "جعبه‌ابزار", "جستجوی گوگل", "مکان‌نما به چپ", "مکان‌نما به راست", "انتخاب همه", "اطلاعات سریع", "کلمات پیشنهادی", "برش", "کپی", "چسباندن", "کلیپ‌بورد"};
    public static final String[] VIS = {"sbar_ch_emoji", "sbar_ch_tool", "sbar_ch_google", "sbar_ch_ctl", "sbar_ch_ctr", "sbar_ch_alls", "km_bar_quick", "sbar_ch_guesslay", "sbar_ch_cut", "sbar_ch_copy", "sbar_ch_paste", "sbar_ch_cp"};
    public static final boolean[] VIS_DEF = {true, true, false, false, false, true, true, true, false, true, true, true};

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

    /** Placeholder so apply() never shuffles while another overlay is open. */
    static final class QuickFillStripTag {
        static final String TAG = "km_qf_strip";
    }
}
