package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

/**
 * 3.20 – the strip above Klid Board's own keys. Idle it is a row of tools (voice, translate, quick info, clipboard,
 * emoji, menu, hide); while a word is being typed it turns into word suggestions (the likeliest in the middle)
 * with an emoji that fits the word at the end. Tapping the little chevron brings the tools back.
 */
public final class NxBar extends FrameLayout {
    public interface Listener {
        void onTool(String id);

        void onSuggestion(String word, boolean emoji);
    }

    static final String[][] TOOLS = {
            {"voice", "km_nx_mic", "تایپ صوتی"},
            {"tr", "km_nx_tr", "ترجمه"},
            {"info", "km_nx_person", "اطلاعات سریع"},
            {"clip", "km_nx_clip", "کلیپ‌بورد"},
            {"emoji", "km_nx_emoji", "ایموجی"},
            {"edit", "km_s_text_select", "ویرایش متن"},
            {"saved", "km_nx_saved", "متن‌های آماده"},
            {"onehand", "km_nx_onehand", "حالت یک‌دست"},
            {"search", "km_nx_search", "جستجو در گوگل"},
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
            {"selall", "km_nx_selall", "انتخاب همه"},
            {"copy", "km_nx_copy", "کپی"},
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
            {"menu", "km_nx_grid", "ابزارها"},
            {"hide", "km_nx_hide", "بستن کیبورد"},
    };
    static final String DEFAULT_TOOLS = "voice,tr,info,clip,emoji,menu,hide";

    static String[] tool(String id) {
        for (String[] t : TOOLS) if (t[0].equals(id)) return t;
        return null;
    }

    /** 3.22.1: the user's own icon colour for the strip (any theme), else the theme's. */
    int iconColor() {
        int c = NxLook.sp(getContext()).getInt("nx_c_baricon", 0);
        return c != 0 ? c : theme.barIcon;
    }

    float sizePct(String key) {
        return NxLook.sp(getContext()).getInt(key, 100) / 100f;
    }

    static String[] chosen(Context c) {
        return NxLook.sp(c).getString("nx_tools", DEFAULT_TOOLS).split(",");
    }

    private final LinearLayout tools, sugg;
    private NxLook.Theme theme;
    private Listener listener;
    private String word = "";
    private boolean showingSugg;

    public NxBar(Context c) {
        super(c);
        setTag("nx_bar");
        tools = new LinearLayout(c);
        tools.setGravity(Gravity.CENTER_VERTICAL);
        tools.setPadding(dp(4), 0, dp(4), 0);
        sugg = new LinearLayout(c);
        sugg.setGravity(Gravity.CENTER_VERTICAL);
        sugg.setVisibility(GONE);
        addView(tools, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        addView(sugg, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    public void setListener(Listener l) {
        listener = l;
    }

    public void setTheme(NxLook.Theme t) {
        theme = t;
        buildTools();
        setSuggestions(word, null, null);
    }

    private void buildTools() {
        tools.removeAllViews();
        if (theme == null) return;
        java.util.List<String[]> list = new java.util.ArrayList<String[]>();
        for (String id : chosen(getContext())) for (String[] t : TOOLS) if (t[0].equals(id)) list.add(t);
        if (list.isEmpty()) for (String[] t : TOOLS) if (DEFAULT_TOOLS.contains(t[0])) list.add(t);
        // 3.24: «سبک آیکون‌های نوار»: line (theme colour), colourful, in bubbles, colourful bubbles
        String bs = NxLook.sp(getContext()).getString("nx_bar_style", "line");
        int[] vivid = {0xFF4C8DFF, 0xFF14B8A6, 0xFF8E5CFF, 0xFFF59E0B, 0xFFEF4F7A, 0xFF22C55E, 0xFF0EA5E9, 0xFFFF7A45, 0xFFA855F7, 0xFFE5484D};
        int idx = 0;
        for (final String[] t : list) {
            ImageView iv = new ImageView(getContext());
            int vc = vivid[idx++ % vivid.length];
            if (theme != null && !theme.dark) vc = Contrast.mix(vc, 0xFF000000, 0.12f);
            int ic = bs.equals("color") || bs.equals("colorbubble") ? vc : iconColor();
            iv.setImageDrawable(Ui.tinted(getContext(), t[1], ic));
            iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
            int pad = Math.max(dp(3), Math.round(dp(9) - dp(24) * (sizePct("nx_bar_icon") - 1f) / 2f));
            iv.setPadding(pad, pad, pad, pad);
            iv.setContentDescription(Lang.t(t[2]));
            iv.setTag("nx_tool:" + t[0]);
            GradientDrawable press = new GradientDrawable();
            press.setShape(GradientDrawable.OVAL);
            press.setColor(NxLook.argb(0x22, theme.text));
            if (bs.equals("bubble") || bs.equals("colorbubble")) {
                GradientDrawable bub = new GradientDrawable();
                bub.setCornerRadius(dp(20));
                bub.setColor(bs.equals("colorbubble") ? NxLook.argb(0x2E, vc) : NxLook.argb(theme.dark ? 0x22 : 0x14, theme.text));
                android.graphics.drawable.InsetDrawable ins = new android.graphics.drawable.InsetDrawable(bub, dp(2), dp(4), dp(2), dp(4));
                iv.setBackground(Ui.ripple(ins, NxLook.argb(0x33, theme.text)));
                iv.setPadding(pad + dp(2), pad + dp(2), pad + dp(2), pad + dp(2));
            } else iv.setBackground(Ui.ripple(null, NxLook.argb(0x33, theme.text)));
            iv.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    if (listener != null) listener.onTool(t[0]);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            tools.addView(iv, lp);
        }
    }

    /** Shows suggestions for the word being typed (empty word: the tools). */
    public void setSuggestions(String w, List<String> words, String emoji) {
        word = w == null ? "" : w;
        sugg.removeAllViews();
        boolean show = !word.isEmpty() && ((words != null && !words.isEmpty()) || emoji != null);
        showingSugg = show;
        tools.setVisibility(show ? GONE : VISIBLE);
        sugg.setVisibility(show ? VISIBLE : GONE);
        if (!show || theme == null) return;
        // order on screen: 2nd · 1st · 3rd (the likeliest in the middle, where the thumb rests)
        String[] slots = new String[3];
        if (words != null) {
            if (words.size() > 0) slots[1] = words.get(0);
            if (words.size() > 1) slots[0] = words.get(1);
            if (words.size() > 2) slots[2] = words.get(2);
        }
        ImageView back = new ImageView(getContext());
        back.setImageDrawable(Ui.tinted(getContext(), "km_nx_grid", NxLook.argb(0xB0, theme.text)));
        back.setPadding(dp(10), dp(10), dp(10), dp(10));
        back.setTag("nx_sugg:tools");
        back.setBackground(Ui.ripple(null, NxLook.argb(0x33, theme.text)));
        back.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tools.setVisibility(VISIBLE);
                sugg.setVisibility(GONE);
            }
        });
        sugg.addView(back, new LinearLayout.LayoutParams(dp(44), ViewGroup.LayoutParams.MATCH_PARENT));
        for (int i = 0; i < 3; i++) {
            if (i > 0) {
                View d = new View(getContext());
                d.setBackgroundColor(NxLook.argb(0x26, theme.text));
                LinearLayout.LayoutParams dl = new LinearLayout.LayoutParams(dp(1), dp(18));
                sugg.addView(d, dl);
            }
            final String s = slots[i];
            TextView t = new TextView(getContext());
            t.setGravity(Gravity.CENTER);
            t.setSingleLine(true);
            t.setEllipsize(TextUtils.TruncateAt.END);
            t.setTypeface(i == 1 ? android.graphics.Typeface.create(NxLook.font(getContext()), android.graphics.Typeface.BOLD) : NxLook.font(getContext()));
            t.setTextSize((i == 1 ? 16.5f : 15.5f) * sizePct("nx_sugg_size"));
            t.setTextColor(i == 1 ? theme.text : NxLook.argb(0xD0, theme.text));
            t.setText(s == null ? "" : s);
            t.setTag("nx_sugg:" + i);
            if (s != null) {
                t.setBackground(Ui.ripple(null, NxLook.argb(0x33, theme.text)));
                t.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) {
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        if (listener != null) listener.onSuggestion(s, false);
                    }
                });
                t.setOnLongClickListener(new OnLongClickListener() {
                    @Override public boolean onLongClick(View v) {
                        v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                        if (s.startsWith("✓ ") || s.startsWith("OTP ") || s.startsWith("🔑 ")) return false;
                        String lg = NxIme.langOf(s);
                        String why = NxDict.get(getContext()).explain(lg, word, s);
                        android.widget.Toast.makeText(getContext(), s + " — " + why, android.widget.Toast.LENGTH_SHORT).show();
                        return true;
                    }
                });
            }
            sugg.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        }
        if (emoji != null) {
            final String e = emoji;
            TextView t = new TextView(getContext());
            t.setGravity(Gravity.CENTER);
            t.setTextSize(21);
            t.setText(e);
            t.setTag("nx_sugg:emoji");
            t.setBackground(Ui.ripple(null, NxLook.argb(0x33, theme.text)));
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    if (listener != null) listener.onSuggestion(e, true);
                }
            });
            sugg.addView(t, new LinearLayout.LayoutParams(dp(48), ViewGroup.LayoutParams.MATCH_PARENT));
        }
    }

    /** Gboard-style paste chip: a text copied a moment ago, offered once at the start of the strip. */
    public void showClip(final String text) {
        if (theme == null || text == null || text.trim().isEmpty() || showingSugg) return;
        sugg.removeAllViews();
        tools.setVisibility(GONE);
        sugg.setVisibility(VISIBLE);
        showingSugg = true;
        LinearLayout chip = new LinearLayout(getContext());
        chip.setGravity(Gravity.CENTER_VERTICAL);
        chip.setPadding(dp(12), 0, dp(14), 0);
        chip.setTag("nx_clipchip");
        chip.setBackground(Ui.ripple(Ui.round(NxLook.argb(0x26, theme.text), dp(17)), NxLook.argb(0x33, theme.text)));
        ImageView ic = new ImageView(getContext());
        ic.setImageDrawable(Ui.tinted(getContext(), "km_nx_clip", theme.text));
        chip.addView(ic, new LinearLayout.LayoutParams(dp(18), dp(18)));
        TextView t = new TextView(getContext());
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setTypeface(NxLook.font(getContext()));
        t.setTextSize(14.5f);
        t.setTextColor(theme.text);
        t.setText(text.trim().replace('\n', ' '));
        t.setPadding(dp(8), 0, 0, 0);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        chip.addView(t, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        chip.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                if (listener != null) listener.onSuggestion(text, true);
                setSuggestions("", null, null);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(34));
        lp.setMargins(dp(8), 0, dp(8), 0);
        chip.setMinimumWidth(dp(80));
        t.setMaxWidth(getResources().getDisplayMetrics().widthPixels - dp(120));
        sugg.addView(chip, lp);
        View fill = new View(getContext());
        sugg.addView(fill, new LinearLayout.LayoutParams(0, 1, 1f));
        ImageView close = new ImageView(getContext());
        close.setImageDrawable(Ui.tinted(getContext(), "km_nx_grid", NxLook.argb(0xB0, theme.text)));
        close.setPadding(dp(10), dp(10), dp(10), dp(10));
        close.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                setSuggestions("", null, null);
            }
        });
        sugg.addView(close, new LinearLayout.LayoutParams(dp(44), ViewGroup.LayoutParams.MATCH_PARENT));
    }

    /** 3.26: Displays Android 11+ password manager inline suggestions inside the bar. */
    public boolean showAutofill(android.view.inputmethod.InlineSuggestionsResponse resp) {
        if (resp == null || android.os.Build.VERSION.SDK_INT < 30) return false;
        boolean ok = NxAutofill.showResponse(getContext(), resp, sugg, new Runnable() {
            @Override public void run() {
                setSuggestions("", null, null);
            }
        });
        if (ok) {
            tools.setVisibility(GONE);
            sugg.setVisibility(VISIBLE);
            showingSugg = true;
        }
        return ok;
    }

    public boolean showingSuggestions() {
        return showingSugg;
    }
}
