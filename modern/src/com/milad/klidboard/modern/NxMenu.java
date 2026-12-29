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
            {"auth", "km_s_authenticator", "تایید هویت"},
            {"incognito", "km_s_visibility_off", "حالت ناشناس"},
            {"onehand", "km_nx_onehand", "حالت یک‌دست"},
            {"selall", "km_nx_selall", "انتخاب همه"},
            {"copy", "km_nx_copy", "کپی"},
            {"cut", "km_nx_cut", "برش"},
            {"paste", "km_nx_clip", "چسباندن"},
            {"undo", "km_nx_undo", "واگرد"},
            {"redo", "km_s_redo", "از نو"},
            {"paste_plain", "km_s_format_clear", "چسباندن ساده"},
            {"share", "km_s_share", "اشتراک متن"},
            {"numpad", "km_s_dialpad", "کیپد اعداد"},
            {"clear_clip", "km_s_delete_sweep", "پاک کردن کلیپ‌بورد"},
            {"digit_conv", "km_s_pin", "تبدیل ارقام"},
            {"case_cycle", "km_s_match_case", "تغییر حروف بزرگ"},
            {"sticker", "km_s_auto_awesome", "استیکرساز"},
            {"gif", "km_s_gif_box", "گیف آفلاین"},
            {"e2ee", "km_s_lock", "پیام رمزنگاری (E2EE)"},
            {"ocr", "km_s_document_scanner", "اسکن متن (OCR)"},
            {"split", "km_s_vertical_split", "حالت دو‌تکه"},
            {"float", "km_s_picture_in_picture_alt", "حالت شناور"},
            {"resize", "km_s_aspect_ratio", "تغییر اندازه زنده"},
            {"min_bar", "km_s_minimize", "کوچک‌سازی به نوار"},
            {"min_fab", "km_s_bubble_chart", "کوچک‌سازی به دکمه"},
            {"voice_polish", "km_s_auto_fix_high", "اصلاح متن و نیم‌فاصله"},
            {"voice_formal", "km_s_text_fields", "تبدیل به لحن رسمی"},
            {"voice_bullet", "km_s_format_list_bulleted", "تبدیل به فهرست"},
            {"dict", "km_s_menu_book", "واژه‌نامه"},
            {"profiles", "km_s_apps", "پروفایل برنامه‌ها"},
            {"typing_test", "km_s_speed", "تست سرعت تایپ"},
            {"theme_share", "km_s_palette", "اشتراک تم"},
            {"backup", "km_s_lock", "پشتیبان رمزگذاری‌شده"},
            {"search_settings", "km_nx_search", "جستجوی تنظیمات"},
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
        setPadding(dp(8), dp(4), dp(8), dp(8));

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

        // 3.24.4: share the exact same tile & pill styles as Quick Info (InfoPanel)
        String st = Ui.menuStyle(ims);
        java.util.List<String[]> items = ordered(ims, false);
        if ("gboard".equals(st)) {
            ScrollView sv = new ScrollView(ims);
            sv.setVerticalScrollBarEnabled(false);
            LinearLayout list = new LinearLayout(ims);
            list.setOrientation(VERTICAL);
            sv.addView(list);
            LinearLayout row = null;
            for (int i = 0; i < items.size(); i++) {
                if (i % 2 == 0) {
                    row = new LinearLayout(ims);
                    list.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));
                }
                final String[] it = items.get(i);
                LinearLayout pill = new LinearLayout(ims);
                pill.setGravity(Gravity.CENTER_VERTICAL);
                pill.setPadding(dp(14), 0, dp(12), 0);
                pill.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(26)), pal.ripple));
                ImageView ic = new ImageView(ims);
                ic.setImageDrawable(Ui.tinted(ims, it[1], pal.onSurface));
                ic.setScaleType(ImageView.ScaleType.FIT_CENTER);
                pill.addView(ic, new LayoutParams(dp(22), dp(22)));
                TextView l = Ui.text(ims, Lang.t(it[2]), 14, pal.onSurface, true);
                l.setSingleLine(true);
                l.setEllipsize(android.text.TextUtils.TruncateAt.END);
                l.setPadding(dp(10), 0, dp(4), 0);
                pill.addView(l, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                pill.setTag("nx_menu:" + it[0]);
                pill.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) {
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        ViewGroup p = (ViewGroup) getParent();
                        if (p != null) p.removeView(NxMenu.this);
                        ims.menuAction(it[0]);
                    }
                });
                LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
                lp.setMargins(dp(4), dp(4), dp(4), dp(4));
                row.addView(pill, lp);
            }
            if (items.size() % 2 != 0 && row != null) {
                LayoutParams lp = new LayoutParams(0, 1, 1f);
                lp.setMargins(dp(4), 0, dp(4), 0);
                row.addView(new View(ims), lp);
            }
            addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
            return;
        }
        int[] vivid = {Ios.BLUE, Ios.ORANGE, Ios.TEAL, Ios.RED, Ios.PURPLE, Ios.PINK, Ios.INDIGO, Ios.GREEN, Ios.SKY, Ios.AMBER};
        boolean colorful = "colorful".equals(st);
        java.util.List<View> tiles = new java.util.ArrayList<View>();
        for (int i = 0; i < items.size(); i++) {
            final String[] it = items.get(i);
            int color = vivid[i % vivid.length];
            View icv = colorful
                    ? Ui.styledIcon(ims, "squircle", "squircle", it[1], color, 44, pal.dark)
                    : Ui.shapedIcon(ims, "squircle", it[1], color, 44, pal.dark);
            View tile = Ui.menuTile(ims, pal, st, icv, it[1], color, Lang.t(it[2]), false, true);
            tile.setTag("nx_menu:" + it[0]);
            tile.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    ViewGroup p = (ViewGroup) getParent();
                    if (p != null) p.removeView(NxMenu.this);
                    ims.menuAction(it[0]);
                }
            });
            tiles.add(tile);
        }
        int cols = Ui.menuCols(st);
        int rowDp = Ui.menuRowDp(st);
        if (!"list".equals(st)) {
            String cp = NxLook.sp(ims).getString(PREF_COLS, "auto");
            try {
                if (!"auto".equals(cp)) {
                    int n = Integer.parseInt(cp);
                    if (n >= 3 && n <= 6) {
                        cols = n;
                        rowDp = n <= 4 ? 86 : n == 5 ? 80 : 68;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        addView(Ui.fixedGrid(ims, tiles, cols, rowDp), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }
}
