package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.20 – settings of «کلیدبورد نو» (Klid Board's own keyboard): turn it on, pick a key style and a colour theme
 * from live previews, sizes, keys and typing options, and the gestures it understands.
 */
public class NxActivity extends Activity {
    private SharedPreferences sp;
    private NxKeyboardView hero;
    private final List<NxKeyboardView> minis = new ArrayList<NxKeyboardView>();
    private final List<View> styleCards = new ArrayList<View>(), themeCards = new ArrayList<View>();
    private FrameLayout heroBox;
    private String heroKind = "fa";
    static NxActivity sLast; // CI

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        sLast = this;
        build();
    }

    @Override protected void onResume() {
        super.onResume();
        if (sp != null && statusBox != null) fillStatus();
    }

    int dp(float v) {
        return Ui.dp(this, v);
    }

    private LinearLayout statusBox;

    void build() {
        minis.clear();
        styleCards.clear();
        themeCards.clear();
        LinearLayout col = Ios.page(this, Lang.t("کلیدبورد نو"), true, "km_nx_kb", Ios.BLUE);

        // live preview
        LinearLayout g = Ios.section(col, null, null);
        heroBox = new FrameLayout(this);
        heroBox.setTag("nx_hero");
        hero = new NxKeyboardView(this);
        hero.setPreviewOnly(true, 44);
        hero.setPage(NxLayout.build(this, heroKind, null));
        hero.setSpaceLabel(heroKind.equals("fa") ? "فارسی" : "English");
        heroBox.addView(hero, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        GradientDrawable clip = new GradientDrawable();
        clip.setCornerRadius(dp(20));
        clip.setColor(0xFF000000);
        heroBox.setBackground(clip);
        heroBox.setClipToOutline(true);
        LinearLayout.LayoutParams hl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hl.setMargins(dp(8), dp(8), dp(8), dp(4));
        g.addView(heroBox, hl);
        LinearLayout chips = new LinearLayout(this);
        chips.setGravity(Gravity.CENTER);
        chips.setPadding(0, dp(4), 0, dp(8));
        for (final String[] k : new String[][]{{"fa", "فارسی"}, {"en", "English"}, {"fasym", "۱۲۳؟"}, {"sym", "?123"}}) {
            TextView c = chip(k[1], k[0].equals(heroKind));
            c.setTag("nx_heropage:" + k[0]);
            c.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    heroKind = k[0];
                    build();
                }
            });
            LinearLayout.LayoutParams cl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cl.setMargins(dp(4), 0, dp(4), 0);
            chips.addView(c, cl);
        }
        g.addView(chips);

        // turn it on
        statusBox = Ios.section(col, Lang.t("فعال‌سازی"), Lang.t("کلیدبورد نو یه کیبورد کاملاً جدیده که از صفر نوشته شده؛ کنار کیبورد قبلی نصب می‌شه و هر وقت خواستی بینشون جابه‌جا شو (نگه‌داشتن 🌐 یا فاصله)."));
        fillStatus();

        // key style
        g = Ios.section(col, Lang.t("شکل دکمه‌ها"), null);
        HorizontalScrollView hs = new HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setPadding(dp(6), dp(6), dp(6), dp(10));
        hs.addView(row);
        String curStyle = sp.getString("nx_style", "soft");
        for (final NxLook.Style s : NxLook.STYLES) {
            View card = miniCard(NxLook.theme(this), s, s.title(), s.id.equals(curStyle), "nx_style:" + s.id, new Runnable() {
                @Override public void run() {
                    put("nx_style", s.id);
                    build();
                }
            });
            styleCards.add(card);
            row.addView(card);
        }
        g.addView(hs);
        hs.post(scrollToSelected(hs, row));

        // colour theme
        g = Ios.section(col, Lang.t("رنگ و تم"), null);
        hs = new HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        row = new LinearLayout(this);
        row.setPadding(dp(6), dp(6), dp(6), dp(10));
        hs.addView(row);
        String curTheme = sp.getString("nx_theme", "midnight");
        NxLook.Style st = NxLook.style(this);
        List<String> ids = new ArrayList<String>();
        ids.add("auto");
        for (NxLook.Theme t : NxLook.THEMES) ids.add(t.id);
        for (final String id : ids) {
            NxLook.Theme t = NxLook.theme(this, id);
            String title = id.equals("auto") ? Lang.t("خودکار (روز/شب)") : t.title();
            View card = miniCard(t, st, title, id.equals(curTheme), "nx_theme:" + id, new Runnable() {
                @Override public void run() {
                    put("nx_theme", id);
                    build();
                }
            });
            themeCards.add(card);
            row.addView(card);
        }
        g.addView(hs);
        hs.post(scrollToSelected(hs, row));

        // sizes
        g = Ios.section(col, Lang.t("اندازه‌ها"), null);
        slider(g, "km_s_unfold_more", Ios.BLUE, "ارتفاع دکمه‌ها", "nx_row", 40, 66, 52, "");
        slider(g, "km_s_format_size", Ios.PURPLE, "اندازه‌ی حروف", "nx_label", 80, 130, 100, "٪");
        slider(g, "km_s_grid_view", Ios.TEAL, "گردی گوشه‌ها", "nx_round", 0, 200, 100, "٪");
        slider(g, "km_s_space_bar", Ios.ORANGE, "فاصله‌ی بین دکمه‌ها", "nx_gap", 40, 220, 100, "٪");
        slider(g, "km_s_keyboard", Ios.GREEN, "فاصله از پایین صفحه", "nx_bottom", 0, 28, 6, "");

        // keys
        g = Ios.section(col, Lang.t("دکمه‌ها"), null);
        sw(g, "km_s_text_fields", Ios.BLUE, "ردیف اعداد", "بالای حروف، مثل گوشی‌های جدید", "nx_numrow", true);
        sw(g, "km_s_text_select", Ios.PURPLE, "نماد گوشه‌ی دکمه‌ها", "با کشیدن رو به بالا یا نگه‌داشتن تایپ می‌شه", "nx_hints", true);
        sw(g, "km_s_search", Ios.TEAL, "بزرگ‌نمایی دکمه موقع زدن", null, "nx_preview", true);
        sw(g, "km_s_format_size", Ios.ORANGE, "حروف پررنگ", null, "nx_bold", true);
        sw(g, "km_s_language", Ios.GREEN, "اعداد فارسی", "۱۲۳ روی صفحه‌ی فارسی و عددها", "nx_fadigits", true);
        slider(g, "km_s_history", Ios.PINK, "مکث برای نگه‌داشتن", "nx_long", 200, 650, 320, " ms");

        // typing
        g = Ios.section(col, Lang.t("تایپ"), Lang.t("کلمه‌ها فقط روی همین گوشی یاد گرفته می‌شن؛ توی رمزها و حالت ناشناس هیچی یاد گرفته نمی‌شه."));
        sw(g, "km_nx_spark", Ios.BLUE, "پیشنهاد کلمه", "فارسی و انگلیسی، از کلمه‌هایی که بیشتر می‌نویسی", "nx_suggest", true);
        sw(g, "km_s_mood", Ios.ORANGE, "ایموجی پیشنهادی", "«خنده» → 😂", "nx_emoji_sugg", true);
        sw(g, "km_s_history", Ios.PURPLE, "یاد گرفتن کلمه‌های من", null, "nx_learn", true);
        sw(g, "km_s_text_fields", Ios.TEAL, "حرف بزرگ خودکار (انگلیسی)", "اول جمله", "nx_autocap", true);
        sw(g, "km_s_space_bar", Ios.GREEN, "دو بار فاصله = نقطه", null, "nx_dblspace", true);
        sw(g, "km_s_vibration", Ios.PINK, "لرزش", null, "nx_vibrate", true);
        Ios.row(g, "km_s_volume_up", Ios.RED, Lang.t("صدای دکمه‌ها"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent i = new Intent(NxActivity.this, PrefPage.class);
                i.putExtra("page", "hw");
                startActivity(i);
            }
        });
        Ios.row(g, "km_s_delete_forever", Ios.RED, Lang.t("پاک کردن کلمه‌های یادگرفته"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                NxDict.get(NxActivity.this).clear();
                Toast.makeText(NxActivity.this, Lang.t("پاک شد"), Toast.LENGTH_SHORT).show();
            }
        });

        // gestures
        g = Ios.section(col, Lang.t("حرکت‌ها و میان‌برها"), null);
        String[][] tips = {
                {"km_s_space_bar", "کشیدن انگشت روی فاصله", "مکان‌نما رو جابه‌جا می‌کنه"},
                {"km_s_backspace", "کشیدن به چپ از روی ⌫", "کلمه‌ها رو انتخاب و یک‌جا پاک می‌کنه"},
                {"km_s_text_select", "کشیدن رو به بالا روی یه حرف", "نماد گوشه‌ی همون دکمه رو می‌نویسه"},
                {"km_s_keyboard_return", "نگه‌داشتن ↵", "متن‌های آماده"},
                {"km_s_language", "نگه‌داشتن 🌐 یا فاصله", "عوض کردن کیبورد"},
                {"km_s_text_fields", "دو بار زدن ⇧", "قفل حروف بزرگ"},
                {"km_s_grid_view", "دکمه‌ی ابزارها در نوار بالا", "کپی، برش، چسباندن، واگرد، جستجو و…"},
        };
        for (String[] t : tips) Ios.row(g, t[0], Ios.BLUE, Lang.t(t[1]), Lang.t(t[2]), null, null);
    }

    private Runnable scrollToSelected(final HorizontalScrollView hs, final LinearLayout row) {
        return new Runnable() {
            @Override public void run() {
                View sel = row.findViewWithTag("nx_sel");
                if (sel != null) hs.smoothScrollTo(Math.max(0, sel.getLeft() - dp(24)), 0);
            }
        };
    }

    private TextView chip(String s, boolean on) {
        int acc = Ios.accent(this);
        TextView t = Ui.text(this, s, 13.5f, on ? 0xFFFFFFFF : Ios.fg(this), true);
        t.setPadding(dp(14), dp(7), dp(14), dp(7));
        t.setBackground(Ui.ripple(Ui.round(on ? acc : Ui.alpha(Ios.fg(this), 0x12), dp(16)), Ui.alpha(acc, 0x33)));
        return t;
    }

    private View miniCard(NxLook.Theme t, NxLook.Style s, String title, boolean selected, String tag, final Runnable onPick) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER_HORIZONTAL);
        card.setTag(selected ? "nx_sel" : tag);
        card.setContentDescription(tag);
        card.setPadding(dp(5), dp(5), dp(5), dp(6));
        int acc = Ios.accent(this);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(18));
        bg.setColor(selected ? Ui.alpha(acc, 0x1E) : 0x00000000);
        if (selected) bg.setStroke(dp(2), acc);
        card.setBackground(bg);
        FrameLayout box = new FrameLayout(this);
        GradientDrawable clip = new GradientDrawable();
        clip.setCornerRadius(dp(14));
        clip.setColor(0xFF000000);
        box.setBackground(clip);
        box.setClipToOutline(true);
        NxKeyboardView v = new NxKeyboardView(this);
        v.setPreviewOnly(true, 22);
        v.setLook(t, s);
        v.setPage(miniPage());
        box.addView(v, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        minis.add(v);
        card.addView(box, new LinearLayout.LayoutParams(dp(150), ViewGroup.LayoutParams.WRAP_CONTENT));
        TextView tv = Ui.text(this, title, 12.5f, selected ? acc : Ios.fg(this), selected);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(0, dp(6), 0, 0);
        tv.setSingleLine(true);
        card.addView(tv, new LinearLayout.LayoutParams(dp(150), ViewGroup.LayoutParams.WRAP_CONTENT));
        card.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View x) {
                onPick.run();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(4), 0, dp(4), 0);
        card.setLayoutParams(lp);
        return card;
    }

    /** A small three-row page for the style / theme cards. */
    private NxLayout.Page miniPage() {
        NxLayout.Page p = new NxLayout.Page("mini");
        p.rows.add(NxLayout.row("q w e r t y"));
        List<NxLayout.Key> r2 = NxLayout.row("a s d f g");
        p.rows.add(r2);
        p.centered.add(1);
        List<NxLayout.Key> r3 = new ArrayList<NxLayout.Key>();
        r3.add(NxLayout.sp("?123", NxLayout.SYM, 1.5f));
        r3.add(NxLayout.sp(" ", NxLayout.SPACE, 3f));
        r3.add(NxLayout.sp("↵", NxLayout.ENTER, 1.5f));
        p.rows.add(r3);
        return p;
    }

    private void fillStatus() {
        statusBox.removeAllViews();
        boolean enabled = false, current = false;
        try {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            for (InputMethodInfo i : imm.getEnabledInputMethodList()) if (i.getServiceName().endsWith(".NxIme") && i.getPackageName().equals(getPackageName())) enabled = true;
            String cur = Settings.Secure.getString(getContentResolver(), Settings.Secure.DEFAULT_INPUT_METHOD);
            current = cur != null && cur.endsWith(".NxIme");
        } catch (Throwable ignored) {
        }
        Ios.row(statusBox, enabled ? "km_s_check" : "km_s_keyboard", enabled ? Ios.GREEN : Ios.BLUE,
                Lang.t(enabled ? "فعاله ✓" : "۱. روشن کردن کلیدبورد نو"), enabled ? null : Lang.t("توی تنظیمات گوشی «کلیدبورد نو» رو روشن کن"), null,
                new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        try {
                            startActivity(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS));
                        } catch (Throwable ignored) {
                        }
                    }
                }).setTag("nx_enable");
        Ios.row(statusBox, current ? "km_s_check" : "km_s_language", current ? Ios.GREEN : Ios.PURPLE,
                Lang.t(current ? "الان همین کیبورد انتخاب شده ✓" : "۲. انتخاب به‌عنوان کیبورد"), null, null, new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
                        if (imm != null) imm.showInputMethodPicker();
                    }
                }).setTag("nx_pick");
    }

    private void put(String k, String v) {
        sp.edit().putString(k, v).putBoolean("nx_dirty", true).apply();
        live();
    }

    private void live() {
        try {
            if (NxIme.sInst != null) NxIme.sInst.applyLook();
        } catch (Throwable ignored) {
        }
    }

    private void refreshPreviews() {
        if (hero != null) {
            hero.reload();
            hero.setPreviewOnly(true, 44);
            hero.setPage(NxLayout.build(this, heroKind, null));
        }
    }

    private void slider(LinearLayout g, String icon, int color, String title, final String key, int min, int max, int def, String unit) {
        Ios.slider(g, icon, color, Lang.t(title), null, min, max, sp.getInt(key, def), unit, new Ios.IntListener() {
            @Override public void onValue(int v) {
                sp.edit().putInt(key, v).putBoolean("nx_dirty", true).apply();
                refreshPreviews();
                live();
            }
        });
    }

    private void sw(LinearLayout g, String icon, int color, String title, String sub, final String key, boolean def) {
        Switch s = Ios.toggle(this, sp.getBoolean(key, def), new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                sp.edit().putBoolean(key, on).putBoolean("nx_dirty", true).apply();
                refreshPreviews();
                live();
            }
        });
        s.setTag("nx_sw:" + key);
        View r = Ios.row(g, icon, color, Lang.t(title), sub == null ? null : Lang.t(sub), s, null);
        Ios.bindRowToSwitch(r, s);
    }
}
