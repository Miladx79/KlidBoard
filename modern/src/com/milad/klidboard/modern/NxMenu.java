package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * 3.20 – the tools page of Klid Board's own keyboard: a grid of round tiles over the keys (clipboard, emoji,
 * quick info, voice, translate, saved texts, edit actions, Google search, look, settings).
 */
public final class NxMenu extends LinearLayout {
    static final String TAG = "nx_menu";

    static final String[][] ITEMS = {
            {"clip", "km_nx_clip", "کلیپ‌بورد"},
            {"emoji", "km_nx_emoji", "ایموجی"},
            {"info", "km_nx_person", "اطلاعات سریع"},
            {"voice", "km_nx_mic", "تایپ صوتی"},
            {"tr", "km_nx_tr", "ترجمه"},
            {"saved", "km_nx_saved", "متن‌های آماده"},
            {"edit", "km_s_text_select", "ویرایش متن"},
            {"scratch", "km_s_edit_note", "یادداشت سریع"},
            {"style", "km_s_text_fields", "سبک نوشتن"},
            {"fantezi", "km_s_auto_awesome", "زیباساز متن"},
            {"erab", "km_s_superscript", "اعراب‌گذار"},
            {"finglish", "km_s_g_translate", "فینگلیش"},
            {"sep", "km_s_arrow_range", "جداکننده"},
            {"date", "km_s_calendar_month", "تاریخ امروز"},
            {"qr", "km_s_qr_code_2", "کد QR از متن"},
            {"auth", "km_s_shield_person", "احراز هویت"},
            {"incognito", "km_s_visibility_off", "حالت ناشناس"},
            {"onehand", "km_nx_onehand", "حالت یک‌دست"},
            {"selall", "km_nx_selall", "انتخاب همه"},
            {"copy", "km_nx_copy", "کپی"},
            {"cut", "km_nx_cut", "برش"},
            {"paste", "km_nx_clip", "چسباندن"},
            {"undo", "km_nx_undo", "واگرد"},
            {"search", "km_nx_search", "جستجو در گوگل"},
            {"look", "km_nx_palette", "ظاهر کیبورد"},
            {"settings", "km_nx_gear", "تنظیمات"},
    };

    static final String PREF_ORDER = "nx_menu_order";
    static final String PREF_HIDDEN = "nx_menu_hidden";
    static final String PREF_COLS = "nx_menu_cols";

    static boolean isHidden(Context c, String id) {
        String h = NxLook.sp(c).getString(PREF_HIDDEN, "");
        if (h.isEmpty()) return false;
        for (String s : h.split(",")) if (id.equals(s)) return true;
        return false;
    }

    static java.util.List<String[]> ordered(Context c, boolean includeHidden) {
        java.util.List<String[]> out = new java.util.ArrayList<String[]>();
        java.util.Map<String, String[]> byId = new java.util.LinkedHashMap<String, String[]>();
        for (String[] it : ITEMS) byId.put(it[0], it);
        String saved = NxLook.sp(c).getString(PREF_ORDER, "");
        if (!saved.isEmpty()) {
            for (String id : saved.split(",")) {
                String[] it = byId.remove(id);
                if (it != null && (includeHidden || !isHidden(c, id))) out.add(it);
            }
        }
        for (String[] it : byId.values()) {
            if (includeHidden || !isHidden(c, it[0])) out.add(it);
        }
        if (out.isEmpty() && !includeHidden) {
            for (String[] it : ITEMS) if ("settings".equals(it[0])) { out.add(it); break; }
        }
        return out;
    }

    static boolean toggle(NxIme ims, FrameLayout frame) {
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return false;
        }
        Modern.closePanels("menu");
        NxMenu m = new NxMenu(ims);
        m.setTag(TAG);
        frame.addView(m, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(m);
        return true;
    }

    static void closeIfOpen(FrameLayout frame) {
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    private NxMenu(final NxIme ims) {
        super(ims);
        setOrientation(VERTICAL);
        NxLook.Theme t = ims.theme();
        Palette pal = Palette.ofNx(t);
        setBackgroundColor(pal.surface | 0xFF000000);
        setClickable(true);
        setPadding(dp(8), dp(4), dp(8), dp(4));

        LinearLayout header = new LinearLayout(ims);
        header.setGravity(Gravity.CENTER_VERTICAL);
        ImageView close = Ui.panelIconButton(ims, pal, "km_ic_close", pal.onSurface);
        close.setTag("nx_menu:close");
        close.setContentDescription(Lang.t("برگشت به کیبورد"));
        close.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                ViewGroup p = (ViewGroup) getParent();
                if (p != null) p.removeView(NxMenu.this);
            }
        });
        TextView title = Ui.text(ims, Lang.t("امکانات بیشتر"), Ui.PANEL_HEADER_TITLE_SP, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        title.setEllipsize(android.text.TextUtils.TruncateAt.END);
        ImageView gear = Ui.panelIconButton(ims, pal, "km_ic_settings", pal.onSurface);
        gear.setTag("nx_menu:settings");
        gear.setContentDescription(Lang.t("تنظیمات"));
        gear.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                ViewGroup p = (ViewGroup) getParent();
                if (p != null) p.removeView(NxMenu.this);
                ims.openSettingsPage("features");
            }
        });
        int bsz = dp(Ui.PANEL_HEADER_BTN_DP);
        header.addView(close, new LayoutParams(bsz, bsz));
        header.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        header.addView(gear, new LayoutParams(bsz, bsz));
        addView(header, Ui.stylePanelHeader(header, pal, Ui.nxNewPanel(ims)));

        ScrollView sv = new ScrollView(ims);
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout grid = new LinearLayout(ims);
        grid.setOrientation(VERTICAL);
        grid.setPadding(0, dp(2), 0, dp(6));
        sv.addView(grid);
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        // 3.23 / 3.24.3: «ظاهر منوی امکانات» + custom item order & columns per row
        String st = NxLook.sp(ims).getString("km_tools_style", "grid");
        boolean list = st.equals("list"), small = st.equals("small") || st.equals("compact");
        int cols = list ? 2 : small ? 6 : 4;
        if (!list) {
            String cp = NxLook.sp(ims).getString(PREF_COLS, "auto");
            try {
                if (!"auto".equals(cp)) {
                    int n = Integer.parseInt(cp);
                    if (n >= 3 && n <= 6) cols = n;
                }
            } catch (Throwable ignored) {
            }
        }
        boolean dense = !list && cols >= 6;
        boolean med = !list && cols == 5;
        java.util.List<String[]> items = ordered(ims, false);
        int[] vivid = {Ios.BLUE, Ios.ORANGE, Ios.TEAL, Ios.RED, Ios.PURPLE, Ios.PINK, Ios.INDIGO, Ios.GREEN, Ios.SKY, Ios.AMBER};
        LinearLayout row = null;
        for (int i = 0; i < items.size(); i++) {
            if (i % cols == 0) {
                row = new LinearLayout(ims);
                grid.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            final String[] it = items.get(i);
            LinearLayout cell = new LinearLayout(ims);
            cell.setOrientation(list ? HORIZONTAL : VERTICAL);
            cell.setGravity(list ? Gravity.CENTER_VERTICAL : Gravity.CENTER_HORIZONTAL);
            cell.setPadding(list ? dp(8) : 0, dp(dense ? 5 : med ? 6 : 8), list ? dp(8) : 0, dp(dense ? 5 : med ? 6 : 8));
            cell.setTag("nx_menu:" + it[0]);
            ImageView iv = new ImageView(ims);
            int fg = pal.onPrimaryContainer, tile = pal.primaryContainer;
            int size = list ? 40 : dense ? 40 : med ? 46 : 54, w = size, radius = 20;
            android.graphics.drawable.Drawable bg;
            switch (st) {
                case "colorful": { // the old vivid tiles
                    int c = vivid[i % vivid.length];
                    fg = 0xFFFFFFFF;
                    bg = Ui.round(c, dp(dense ? 14 : 18));
                    break;
                }
                case "gboard":
                    w = dense ? 48 : med ? 56 : 66;
                    size = dense ? 36 : med ? 40 : 42;
                    bg = Ui.round(tile, dp(size / 2f));
                    break;
                case "circle":
                    bg = Ui.round(tile, dp(size / 2f));
                    break;
                case "minimal":
                    fg = pal.onSurface;
                    bg = null;
                    break;
                case "outline": {
                    GradientDrawable g = new GradientDrawable();
                    g.setCornerRadius(dp(dense ? 14 : 18));
                    g.setStroke(dp(1.4f), pal.outline);
                    fg = pal.primary;
                    bg = g;
                    break;
                }
                default:
                    bg = Ui.round(tile, dp(dense ? 14 : med ? 16 : list ? 12 : radius));
            }
            iv.setImageDrawable(Ui.tinted(ims, it[1], fg));
            iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int pad = st.equals("minimal") ? dp(dense ? 8 : 10) : dp(dense ? 9 : med ? 11 : list ? 9 : 13);
            iv.setPadding(pad, pad, pad, pad);
            if (bg != null) iv.setBackground(bg);
            cell.addView(iv, new LayoutParams(dp(w), dp(size)));
            TextView tv = Ui.text(ims, Lang.t(it[2]), dense ? 10.5f : med ? 11f : 12f, pal.onSurface, false);
            tv.setGravity(list ? Gravity.START | Gravity.CENTER_VERTICAL : Gravity.CENTER);
            tv.setMaxLines(2);
            tv.setPadding(list ? dp(10) : dp(2), list ? 0 : dp(5), dp(2), 0);
            cell.addView(tv, new LayoutParams(list ? 0 : ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT, list ? 1f : 0f));
            cell.setBackground(Ui.ripple(list ? Ui.round(pal.surfaceVariant, dp(16)) : null, pal.ripple));
            cell.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    ViewGroup p = (ViewGroup) getParent();
                    if (p != null) p.removeView(NxMenu.this);
                    ims.menuAction(it[0]);
                }
            });
            LayoutParams cl = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            if (list) cl.setMargins(dp(3), dp(3), dp(3), dp(3));
            row.addView(cell, cl);
        }
        if (items.size() % cols != 0) for (int k = items.size() % cols; k < cols; k++) row.addView(new View(ims), new LayoutParams(0, 1, 1f));
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }
}
