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
import android.widget.ImageView;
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
        String pg = getIntent() == null ? null : getIntent().getStringExtra("page");
        page = pg == null || pg.isEmpty() ? "look" : pg;
        build();
    }

    @Override protected void onResume() {
        super.onResume();
        if (sp != null && resumed) build();
        resumed = true;
    }

    int dp(float v) {
        return Ui.dp(this, v);
    }

    private LinearLayout statusBox;
    private boolean resumed;
    /** 3.22.1: the settings are split into pages like the old ones (look, custom, size, keys, bar, typing). */
    String page = "look";

    static final String[][] PAGES = {
            {"look", "ظاهر و تم", "km_s_palette"}, {"custom", "تم دلخواه", "km_s_format_color_fill"}, {"size", "اندازه‌ها", "km_s_unfold_more"},
            {"keys", "دکمه‌ها", "km_s_keyboard"}, {"bar", "نوار بالا", "km_s_toolbar"}, {"typing", "تایپ", "km_s_swipe"},
            {"sound", "صدا و لرزش", "km_s_volume_up"}, {"features", "امکانات و پنل‌ها", "km_s_auto_awesome"}};

    boolean on(String... pages) {
        for (String p : pages) if (p.equals(page)) return true;
        return false;
    }

    static String pageTitle(String id) {
        for (String[] p : PAGES) if (p[0].equals(id)) return Lang.t(p[1]);
        return "Klid Board";
    }

    void openPage(String id) {
        startActivity(new Intent(this, NxActivity.class).putExtra("page", id));
    }

    void build() {
        statusBox = null;
        minis.clear();
        styleCards.clear();
        themeCards.clear();
        String icon = "km_nx_kb";
        for (String[] pg : PAGES) if (pg[0].equals(page)) icon = pg[2];
        final LinearLayout col = Ios.page(this, pageTitle(page), true, icon, Ios.BLUE);

        if (on("look") && !NxNudge.current(this)) {
            // not in use yet: the two steps come first, so nobody misses that the new things live in this keyboard
            statusBox = Ios.section(col, Lang.t("روشن کردن کیبورد"), null);
            fillStatus();
        }

        LinearLayout g = null;
        if (on("look", "custom", "size", "keys", "bar")) {
        // live preview
        g = Ios.section(col, null, null);
        heroBox = new FrameLayout(this);
        heroBox.setTag("nx_hero");
        hero = new NxKeyboardView(this);
        hero.setPreviewOnly(true, 44);
        hero.setPage(NxLayout.build(this, heroKind, null));
        hero.setSpaceLabel(heroKind.startsWith("fa") ? "فارسی" : "English");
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
        for (final String[] k : new String[][]{{"fa", "فارسی"}, {"en", "English"}, {"fasym", "؟۱۲۳"}, {"sym", "?123"}}) {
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
        }

        if (on("look")) {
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

        // colour theme: the popular ones here, the full gallery (100+ themes in groups) one tap away
        g = Ios.section(col, Lang.t("رنگ و تم"), null);
        Ios.row(g, "km_s_palette", Ios.PINK, Lang.t("گالری تم‌ها"),
                Lang.t("بیش از ۱۰۰ تم در ۱۵ دسته: مدرن، کلاسیک، بیزینس، دخترونه، عروسکی، ایرانی، گیمینگ و…") + "  ·  " + NxLook.theme(this).title(), null,
                new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        startActivity(new Intent(NxActivity.this, NxThemes.class));
                    }
                }).setTag("nx_gallery");
        hs = new HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        row = new LinearLayout(this);
        row.setPadding(dp(6), dp(6), dp(6), dp(10));
        hs.addView(row);
        String curTheme = sp.getString("nx_theme", "midnight");
        boolean useStyle = sp.getBoolean("nx_theme_style", true);
        List<String> ids = new ArrayList<String>();
        ids.add("auto");
        for (String id : NxLook.POPULAR) ids.add(id);
        if (!ids.contains(curTheme)) ids.add(1, curTheme);
        for (final String id : ids) {
            final NxLook.Theme t = NxLook.theme(this, id);
            String title = id.equals("auto") ? Lang.t("خودکار (روز/شب)") : t.title();
            NxLook.Style st = useStyle && t.style != null && !t.style.isEmpty() && !id.equals("auto") ? NxLook.style(t.style) : NxLook.style(this);
            View card = miniCard(t, st, title, id.equals(curTheme), "nx_theme:" + id, new Runnable() {
                @Override public void run() {
                    SharedPreferences.Editor e = sp.edit().putString("nx_theme", id).putBoolean("nx_dirty", true);
                    if (sp.getBoolean("nx_theme_style", true) && t.style != null && !t.style.isEmpty() && !id.equals("auto")) e.putString("nx_style", t.style);
                    e.apply();
                    live();
                    build();
                }
            });
            themeCards.add(card);
            row.addView(card);
        }
        g.addView(hs);
        hs.post(scrollToSelected(hs, row));
        Ios.row(g, "km_s_format_size", Ios.INDIGO, Lang.t("فونت دکمه‌ها"), fontName(sp.getString("nx_font", "theme")), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickFont();
            }
        }).setTag("nx_font");
        g = Ios.section(col, Lang.t("افکت تایپ"), Lang.t("با هر دکمه چند تا ذره‌ی کوچیک به رنگ تم بالا می‌پرن"));
        choice(g, "km_s_celebration", Ios.ORANGE, "افکت تایپ", "nx_fx", new String[]{"خاموش", "جرقه", "قلب", "ستاره", "برف", "گل", "کاغذ رنگی", "موج"},
                new String[]{"none", "sparkle", "hearts", "stars", "snow", "flowers", "confetti", "ripple"}, "none");
        g = Ios.section(col, Lang.t("بیشتر"), null);
        Ios.row(g, "km_s_format_color_fill", Ios.PURPLE, Lang.t("تم دلخواه"), Lang.t("رنگ هر بخش، گرادیان، طرح و عکس پس‌زمینه"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                openPage("custom");
            }
        }).setTag("nx_go:custom");
        Ios.row(g, "km_s_unfold_more", Ios.BLUE, Lang.t("اندازه‌ها و یک‌دست"), Lang.t("ارتفاع دکمه‌ها، حروف، گوشه‌ها، فاصله‌ها"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                openPage("size");
            }
        }).setTag("nx_go:size");
        Ios.row(g, "km_s_auto_awesome", Ios.TEAL, Lang.t("طرح پنل‌ها و منوها"), Lang.t("جدید یا قدیمی، منوی ابزارها، کلیپ‌بورد"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                openPage("features");
            }
        }).setTag("nx_go:features");
        appSection(col);
        }

        if (on("custom")) {
        // the user's own theme
        g = Ios.section(col, Lang.t("تم دلخواه"), Lang.t("هر رنگی رو عوض کنی، تم «دلخواه» انتخاب می‌شه. با عکس، دکمه‌ها نیمه‌شفاف می‌شن تا عکس دیده بشه."));
        colorRow(g, "رنگ زمینه", "nx_c_bg", 0xFF1E2230);
        colorRow(g, "رنگ دکمه‌ها", "nx_c_key", 0xFF343A4F);
        colorRow(g, "رنگ حروف", "nx_c_text", 0xFFFFFFFF);
        colorRow(g, "رنگ دکمه‌ی اصلی (↵)", "nx_c_accent", 0xFF14A39A);
        colorRow(g, "رنگ دکمه‌های کناری (⇧ ⌫ ۱۲۳)", "nx_c_func", NxLook.custom(this).func | 0xFF000000);
        colorRow(g, "رنگ نوشته‌ی دکمه‌های کناری", "nx_c_ftext", sp.getInt("nx_c_text", 0xFFFFFFFF));
        colorRow(g, "رنگ دوم زمینه (گرادیان)", "nx_c_bg2", sp.getInt("nx_c_bg", 0xFF1E2230));
        Ios.row(g, "km_s_gradient", Ios.PURPLE, Lang.t("طرح روی زمینه"), patternName(sp.getString("nx_c_pattern", "")), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickPattern();
            }
        }).setTag("nx_pattern");
        if ("custom".equals(getIntent() == null ? null : getIntent().getStringExtra("scroll"))) {
            final View target = (View) g.getParent() == null ? g : g;
            col.post(new Runnable() {
                @Override public void run() {
                    View sv = (View) col.getParent();
                    int y = 0;
                    for (View v = target; v != null && v != col; v = (View) v.getParent()) y += v.getTop();
                    if (sv instanceof android.widget.ScrollView) ((android.widget.ScrollView) sv).smoothScrollTo(0, Math.max(0, y - dp(60)));
                }
            });
            getIntent().removeExtra("scroll");
        }
        boolean hasPhoto = sp.getBoolean("nx_c_photo", false) && NxLook.photoFile(this).exists();
        Ios.row(g, "km_s_palette", Ios.PINK, Lang.t(hasPhoto ? "عوض کردن عکس پس‌زمینه" : "عکس پس‌زمینه از گالری"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    AppLock.keepOpenForPicker();
                    Intent i = new Intent(Intent.ACTION_GET_CONTENT);
                    i.setType("image/*");
                    startActivityForResult(i, 41);
                } catch (Throwable ignored) {
                }
            }
        }).setTag("nx_photo");
        if (hasPhoto) {
            Ios.row(g, "km_s_delete_forever", Ios.RED, Lang.t("برداشتن عکس"), null, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    NxLook.photoFile(NxActivity.this).delete();
                    sp.edit().putBoolean("nx_c_photo", false).putBoolean("nx_dirty", true).apply();
                    live();
                    build();
                }
            });
            slider(g, "km_s_dark_mode", Ios.INDIGO, "تیرگی عکس", "nx_c_dim", 0, 80, 25, "٪");
        }
        slider(g, "km_s_format_color_fill", Ios.TEAL, "پررنگی دکمه‌ها", "nx_c_keyalpha", 0, 100, hasPhoto ? 45 : 100, "٪");
        }

        if (on("bar")) barPage(col);
        if (on("sound")) soundPage(col);
        if (on("features")) featuresPage(col);

        if (on("size")) {
        g = Ios.section(col, Lang.t("حالت یک‌دست"), null);
        final String[] ohVals = {"off", "right", "left"};
        final String[] ohNames = {Lang.t("خاموش"), Lang.t("راست"), Lang.t("چپ")};
        String oh = sp.getString("nx_onehand", "off");
        int ohI = oh.equals("right") ? 1 : oh.equals("left") ? 2 : 0;
        Ios.row(g, "km_nx_onehand", Ios.PURPLE, Lang.t("حالت یک‌دست"), null, Ios.value(this, ohNames[ohI]), new View.OnClickListener() {
            @Override public void onClick(View v) {
                Ui.show(new android.app.AlertDialog.Builder(NxActivity.this).setTitle(Lang.t("حالت یک‌دست")).setItems(ohNames, new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        sp.edit().putString("nx_onehand", ohVals[w]).putBoolean("nx_dirty", true).apply();
                        live();
                        build();
                    }
                }));
            }
        });
        slider(g, "km_s_unfold_more", Ios.BLUE, "عرض کیبورد یک‌دست", "nx_onehand_pct", 65, 92, 82, "٪");

        // sizes
        g = Ios.section(col, Lang.t("اندازه‌ها"), null);
        slider(g, "km_s_unfold_more", Ios.BLUE, "ارتفاع دکمه‌ها", "nx_row", 40, 66, 52, "");
        slider(g, "km_s_screen_rotation", Ios.INDIGO, "ارتفاع دکمه‌ها در حالت افقی", "nx_row_land", 28, 60, 40, "");
        slider(g, "km_s_format_size", Ios.PURPLE, "اندازه‌ی حروف", "nx_label", 80, 130, 100, "٪");
        slider(g, "km_s_grid_view", Ios.TEAL, "گردی گوشه‌ها", "nx_round", 0, 200, 100, "٪");
        slider(g, "km_s_space_bar", Ios.ORANGE, "فاصله‌ی بین دکمه‌ها", "nx_gap", 40, 220, 100, "٪");
        slider(g, "km_s_keyboard", Ios.GREEN, "فاصله از پایین صفحه", "nx_bottom", 0, 28, 6, "");
        slider(g, "km_s_toolbar", Ios.AMBER, "ارتفاع نوار بالا", "nx_bar_h", 32, 56, 44, "");
        slider(g, "km_s_format_size", Ios.PINK, "اندازه‌ی پیشنهاد کلمه‌ها", "nx_sugg_size", 80, 130, 100, "٪");
        }

        if (on("keys")) {
        g = Ios.section(col, Lang.t("دکمه‌ها"), null);
        sw(g, "km_s_text_fields", Ios.BLUE, "ردیف اعداد", "بالای حروف، مثل گوشی‌های جدید", "nx_numrow", true);
        sw(g, "km_s_text_select", Ios.PURPLE, "نماد گوشه‌ی دکمه‌ها", "با کشیدن رو به بالا یا نگه‌داشتن تایپ می‌شه", "nx_hints", true);
        sw(g, "km_s_search", Ios.TEAL, "بزرگ‌نمایی دکمه موقع زدن", null, "nx_preview", true);
        sw(g, "km_s_format_size", Ios.ORANGE, "حروف پررنگ", null, "nx_bold", true);
        sw(g, "km_s_language", Ios.GREEN, "اعداد فارسی", "۱۲۳ روی صفحه‌ی فارسی و عددها", "nx_fadigits", true);
        slider(g, "km_s_history", Ios.PINK, "مکث برای نگه‌داشتن", "nx_long", 200, 650, 320, " ms");
        sw(g, "km_s_alternate_email", Ios.INDIGO, "کلید @ و .com در ایمیل و آدرس وب", null, "mdomain", true);
        g = Ios.section(col, Lang.t("چیدمان کیبورد"), Lang.t("چندین چیدمان استاندارد برای فارسی و انگلیسی؛ پیش‌نمایش بالا عوض می‌شه."));
        String[] lNames = new String[NxLayout.FA_LAYOUTS.length], lVals = new String[NxLayout.FA_LAYOUTS.length];
        for (int i = 0; i < lVals.length; i++) {
            lVals[i] = NxLayout.FA_LAYOUTS[i][0];
            lNames[i] = Lang.en() ? NxLayout.FA_LAYOUTS[i][2] : NxLayout.FA_LAYOUTS[i][1];
        }
        choice(g, "km_s_grid_view", Ios.INDIGO, "چیدمان حروف فارسی", "nx_fa_layout", lNames, lVals, "gboard");
        String[] eNames = new String[NxLayout.EN_LAYOUTS.length], eVals = new String[NxLayout.EN_LAYOUTS.length];
        for (int i = 0; i < eVals.length; i++) {
            eVals[i] = NxLayout.EN_LAYOUTS[i][0];
            eNames[i] = Lang.en() ? NxLayout.EN_LAYOUTS[i][2] : NxLayout.EN_LAYOUTS[i][1];
        }
        choice(g, "km_s_keyboard", Ios.SKY, "چیدمان حروف انگلیسی", "nx_en_layout", eNames, eVals, "qwerty");
        g = Ios.section(col, Lang.t("ردیف پایین"), Lang.t("کدوم دکمه‌ها کنار فاصله باشن"));
        choice(g, "km_s_language", Ios.BLUE, "دکمه‌ی 🌐 و تعویض زبان", "nx_downrow",
                new String[]{"🌐 سمت چپ", "🌐 کنار اینتر", "🌐 سمت چپ، فاصله‌ی بزرگ‌تر", "🌐 کنار اینتر، فاصله‌ی بزرگ‌تر", "بدون 🌐؛ تعویض زبان با کشیدن فاصله", "بدون 🌐"},
                new String[]{"1", "2", "3", "4", "5", "0"}, NxLayout.downRow(this));
        sw(g, "km_s_mood", Ios.ORANGE, "ایموجی روی کاما", "نگه‌داشتن یا کشیدن رو به بالا", "nx_comma_emoji", true);
        sw(g, "km_s_space_bar", Ios.PURPLE, "دکمه‌ی نیم‌فاصله", "صفحه‌ی فارسی؛ نگه‌داشتنش اعراب می‌ده", "nx_zwnj_key", true);
        g = Ios.section(col, Lang.t("رنگ دوگانه‌ی دکمه‌ها"), null);
        sw(g, "km_s_pin", Ios.TEAL, "ردیف اعداد هم‌رنگ دکمه‌های کناری", null, "mbgcnum", false);
        sw(g, "km_s_format_paint", Ios.PINK, "دکمه‌های کناری با رنگ تم", "⇧ ⌫ ۱۲۳ 🌐 کمی رنگ دکمه‌ی اصلی رو می‌گیرن", "mbgcaction", false);
        }

        if (on("typing")) {
        // typing
        g = Ios.section(col, Lang.t("تایپ"), Lang.t("کلمه‌ها فقط روی همین گوشی یاد گرفته می‌شن؛ توی رمزها و حالت ناشناس هیچی یاد گرفته نمی‌شه."));
        sw(g, "km_nx_spark", Ios.BLUE, "پیشنهاد کلمه", "فارسی و انگلیسی، از کلمه‌هایی که بیشتر می‌نویسی", "nx_suggest", true);
        sw(g, "km_s_mood", Ios.ORANGE, "ایموجی پیشنهادی", "«خنده» → 😂", "nx_emoji_sugg", true);
        sw(g, "km_s_history", Ios.PURPLE, "یاد گرفتن کلمه‌های من", null, "nx_learn", true);
        sw(g, "km_s_text_fields", Ios.TEAL, "حرف بزرگ خودکار (انگلیسی)", "اول جمله", "nx_autocap", true);
        sw(g, "km_s_space_bar", Ios.GREEN, "دو بار فاصله = نقطه", null, "nx_dblspace", true);
        sw(g, "km_s_vibration", Ios.PINK, "لرزش", null, "nx_vibrate", true);
        Ios.row(g, "km_s_volume_up", Ios.RED, Lang.t("صدا و لرزش"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                openPage("sound");
            }
        }).setTag("nx_go:sound");
        sw(g, "km_s_auto_awesome", Ios.ORANGE, "تکمیل خودکار با فاصله", "فاصله، محتمل‌ترین کلمه رو کامل می‌کنه", "sbarautocomp", false);
        sw(g, "km_s_text_fields", Ios.INDIGO, "تایپ مختلط انگلیسی", "شیفت بعد از هر حرف خاموش نمی‌شه", "mcapsr", false);
        sw(g, "km_s_keyboard_return", Ios.TEAL, "برگشت خودکار از صفحه‌ی نمادها", "بعد از زدن فاصله", "mssym", true);
        sw(g, "km_s_space_bar", Ios.BLUE, "نیم‌فاصله با ⇧ + فاصله", "روی صفحه‌ی اعراب (⇧) فارسی", "km_zwnj_shift", true);
        choice(g, "km_s_language", Ios.SKY, "زبان پیش‌فرض", "langset", new String[]{"فارسی", "English", "آخرین زبانی که استفاده شد"}, new String[]{"1", "2", "3"}, "3");
        sw(g, "km_s_touch_app", Ios.PINK, "کلیدهای دو ضربه‌ای", "دو بار زدن سریع یه حرف = حرف دومش", "twotap", false);
        choice(g, "km_s_timer", Ios.GRAY, "سرعت دو ضربه", "time", new String[]{"۰٫۱ ثانیه", "۰٫۲ ثانیه", "۰٫۳ ثانیه", "۰٫۴ ثانیه", "۰٫۶ ثانیه", "۰٫۸ ثانیه", "۱ ثانیه"},
                new String[]{"100", "200", "300", "400", "600", "800", "1000"}, "300");

        g = Ios.section(col, Lang.t("هوشمند"), Lang.t("همه آفلاین و روی همین گوشی"));
        sw(g, "km_s_space_bar", Ios.TEAL, "نیم‌فاصله‌ی خودکار", "«می روم» ← «می‌روم»، «کتاب ها» ← «کتاب‌ها»", "nx_autozwnj", true);
        sw(g, "km_s_auto_fix_high", Ios.PURPLE, "درست کردن زبان اشتباه", "«hdvhk» ← «ایران» توی پیشنهادها", "nx_layoutfix", true);
        sw(g, "km_s_calculate", Ios.ORANGE, "حساب کردن با =", "«۱۲×۵=» ← ۶۰", "nx_math", true);
        sw(g, "km_s_pin", Ios.BLUE, "عدد به حروف و سه‌رقمی", "۱۲۵۰۰۰ ← «۱۲۵٬۰۰۰» و «صد و بیست و پنج هزار»", "nx_numwords", true);
        sw(g, "km_s_data_object", Ios.INDIGO, "پرانتز و گیومه دور متن انتخاب‌شده", "متن رو انتخاب کن و ( یا « بزن", "nx_wrap", true);
        sw(g, "km_s_language", Ios.GREEN, "زبان جدا برای هر برنامه", "هر برنامه با زبانی که آخرین بار توش نوشتی باز می‌شه", "nx_perapp", true);
        sw(g, "km_s_arrow_downward", Ios.SKY, "کشیدن کوتاه رو به پایین = نماد گوشه", null, "nx_flick_down", true);
        sw(g, "km_s_keyboard_hide", Ios.GRAY, "کشیدن فاصله رو به پایین = بستن کیبورد", null, "nx_space_hide", true);
        int words = sp.getInt("nx_stat_words", 0), today = sp.getInt("nx_stat_today", 0);
        String day = new java.text.SimpleDateFormat("yyyyMMdd", java.util.Locale.US).format(new java.util.Date());
        if (!day.equals(sp.getString("nx_stat_day", ""))) today = 0;
        String st = Lang.t("کل") + ": " + num(words) + "  ·  " + Lang.t("امروز") + ": " + num(today);
        Ios.row(g, "km_s_bar_chart", Ios.PINK, Lang.t("آمار تایپ (کلمه)"), st, null, null).setTag("nx_stats");

        g = Ios.section(col, Lang.t("میان‌برهای سوییپ"), Lang.t("کشیدن انگشت روی حروف (بلندتر از دو دکمه)"));
        String[] swN = {"کاری انجام نشه", "نقطه", "خط بعد (اینتر)", "فاصله", "پاک کردن آخرین حرف", "بستن کیبورد", "تعویض زبان", "علامت سؤال", "رفتن به اعداد"};
        String[] swV = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
        choice(g, "km_s_arrow_upward", Ios.BLUE, "کشیدن به بالا", "swipup", swN, swV, "1");
        choice(g, "km_s_arrow_downward", Ios.TEAL, "کشیدن به پایین", "swipdown", swN, swV, "1");
        choice(g, "km_s_arrow_back", Ios.ORANGE, "کشیدن به چپ", "swipleft", swN, swV, "1");
        choice(g, "km_s_arrow_forward", Ios.PURPLE, "کشیدن به راست", "swipright", swN, swV, "1");

        g = Ios.section(col, Lang.t("لمس"), null);
        sw(g, "km_s_space_bar", Ios.TEAL, "جابه‌جایی مکان‌نما با کشیدن فاصله", null, "km_space_cursor", true);
        sw(g, "km_s_backspace", Ios.RED, "حذف کلمه‌ای با کشیدن ⌫", null, "km_swipe_delete", true);
        sw(g, "km_s_gesture", Ios.ORANGE, "مالتی‌تاچ", "تایپ با دو انگشت هم‌زمان", "nx_multitouch", true);
        sw(g, "km_s_timelapse", Ios.GRAY, "جلوگیری از تایپ حروف نزدیک", "لرزش انگشت روی دکمه‌ی کناری نمی‌ره", "nx_smooth", true);
        sw(g, "km_s_unfold_more", Ios.INDIGO, "جابه‌جایی مکان‌نما با دکمه‌ی صدا", "وقتی کیبورد بازه", "volumecontrol", false);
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
        Ios.row(g, "km_s_text_fields", Ios.TEAL, Lang.t("میان‌برهای متنی"), Lang.t("مثلاً «سع» + فاصله = سلام علیکم"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, ShortcutsActivity.class));
            }
        });
        }
    }

    private static String num(int n) {
        String s = String.format(java.util.Locale.US, "%,d", n);
        return Lang.en() ? s : NxSmart.faDigits(s).replace(',', '٬');
    }

    /** The app's own look: night mode and language (they lived on the old «ظاهر» page). */
    private void appSection(LinearLayout col) {
        LinearLayout g = Ios.section(col, Lang.t("برنامه"), null);
        String m = Glass.mode(this);
        String ml = "dark".equals(m) ? "تیره" : "light".equals(m) ? "روشن" : "مثل گوشی";
        Ios.row(g, "km_s_dark_mode", Ios.INDIGO, Lang.t("حالت شب برنامه"), null, Lang.keep(Ios.value(this, Lang.t(ml))), new View.OnClickListener() {
            @Override public void onClick(View v) {
                final String[] keys = {"system", "light", "dark"};
                String[] names = {Lang.t("مثل گوشی"), Lang.t("روشن"), Lang.t("تیره")};
                int cur = java.util.Arrays.asList(keys).indexOf(Glass.mode(NxActivity.this));
                Ui.show(new android.app.AlertDialog.Builder(NxActivity.this).setTitle(Lang.t("حالت شب برنامه"))
                        .setSingleChoiceItems(names, Math.max(0, cur), new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int w) {
                                d.dismiss();
                                Glass.setMode(NxActivity.this, keys[w]);
                            }
                        }));
            }
        }).setTag("km_row_mode");
        final boolean en = Lang.en(this);
        Ios.row(g, "km_s_translate", Ios.PURPLE, en ? "App language" : "زبان برنامه / App language", null, Lang.keep(Ios.value(this, en ? "English" : "فارسی")), new View.OnClickListener() {
            @Override public void onClick(View v) {
                Ui.show(new android.app.AlertDialog.Builder(NxActivity.this).setTitle("زبان برنامه / App language")
                        .setSingleChoiceItems(new String[]{"فارسی", "English"}, en ? 1 : 0, new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int w) {
                                d.dismiss();
                                String nl = w == 1 ? "en" : "fa";
                                if (!nl.equals(Lang.get(NxActivity.this))) {
                                    Lang.set(NxActivity.this, nl);
                                    recreate();
                                }
                            }
                        }));
            }
        });
    }

    /** 3.23: «صدا و لرزش» in the new design (same settings as before: sound, its model and volume, vibration). */
    private void soundPage(LinearLayout col) {
        LinearLayout g = Ios.section(col, null, null);
        sw(g, "km_s_volume_up", Ios.BLUE, "صدای دکمه‌ها", null, "sound", false);
        sw(g, "km_s_volume_up", Ios.TEAL, "صدا حتی وقتی گوشی بی‌صداست", "با صدای رسانه‌ی گوشی پخش می‌شه", KeySound.SILENT, true);
        Ios.slider(g, "km_s_volume_up", Ios.ORANGE, Lang.t("بلندی صدا"), null, 0, 100, sp.getInt(KeySound.VOL, 60), "٪", new Ios.IntListener() {
            @Override public void onValue(int v) {
                sp.edit().putInt(KeySound.VOL, v).apply();
                KeySound.play(NxActivity.this, 5);
            }
        });
        g = Ios.section(col, Lang.t("مدل صدا"), Lang.t("روی هر مدل بزن تا بشنوی‌ش؛ صدای دکمه‌ها خودش روشن می‌شه."));
        String cur = KeySound.pack(this);
        for (int i = 0; i < KeySound.PACKS.length; i++) {
            final String pk = KeySound.PACKS[i];
            ImageView ck = new ImageView(this);
            ck.setImageDrawable(pk.equals(cur) ? Ui.tinted(this, "km_s_check", Ios.accent(this)) : null);
            ck.setLayoutParams(new LinearLayout.LayoutParams(dp(24), dp(24)));
            Ios.row(g, "km_s_music_note", Ios.PURPLE, Lang.t(KeySound.NAMES[i]), null, ck, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString(KeySound.PREF, pk).putBoolean("sound", true).apply();
                    KeySound.play(NxActivity.this, 5);
                    build();
                }
            }).setTag("nx_sound:" + pk);
        }
        g = Ios.section(col, Lang.t("لرزش"), null);
        sw(g, "km_s_vibration", Ios.PINK, "لرزش", null, "nx_vibrate", true);
        slider(g, "km_s_vibration", Ios.PURPLE, "شدت لرزش", "vibval", 0, 50, 10, "");
    }

    /** 3.23: the old «امکانات» page in the new design – how the panels over the keys look and behave. */
    private void featuresPage(LinearLayout col) {
        LinearLayout g = Ios.section(col, Lang.t("طرح پنل‌ها"), Lang.t("پنل‌های روی کیبورد (اطلاعات سریع، منوها و…) با طرح جدید و رنگ تم، یا طرح قدیمی رنگارنگ."));
        choice(g, "km_s_palette", Ios.PURPLE, "طرح پنل‌ها", "nx_panel_style", new String[]{"جدید (رنگ تم)", "قدیمی (رنگارنگ)"}, new String[]{"new", "classic"}, "new");
        arr(g, "km_s_dashboard_customize", Ios.TEAL, "ظاهر منوی ابزارها", "km_tools_style", "km_toolsstyle", "km_toolsstyleval", "grid", "colorful", "کاشی‌های رنگی قدیمی");
        choice(g, "km_s_grid_view", Ios.BLUE, "تعداد آیکون در سطر (امکانات)", NxMenu.PREF_COLS,
                new String[]{"خودکار", "۳ تا", "۴ تا", "۵ تا", "۶ تا"},
                new String[]{"auto", "3", "4", "5", "6"}, "auto");
        choice(g, "km_s_grid_view", Ios.SKY, "تعداد آیکون در سطر (اطلاعات سریع)", "nx_info_cols",
                new String[]{"خودکار", "۳ تا", "۴ تا", "۵ تا", "۶ تا"},
                new String[]{"auto", "3", "4", "5", "6"}, "auto");
        Ios.row(g, "km_s_drag_handle", Ios.INDIGO, Lang.t("چیدمان منوی امکانات"), Lang.t("ترتیب و مخفی‌کردن ابزارهای منو"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, MenuOrderActivity.class));
            }
        });
        Ios.row(g, "km_s_drag_handle", Ios.GREEN, Lang.t("چیدمان منوی اطلاعات سریع"), Lang.t("ترتیب و مخفی‌کردن دسته‌های اطلاعات سریع"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, QfOrderActivity.class));
            }
        });
        arr(g, "km_s_badge", Ios.SKY, "شکل نماد دسته‌های اطلاعات سریع", "km_qi_icon_style", null, null, "circle", null, null);
        g = Ios.section(col, Lang.t("کلیپ‌بورد"), null);
        arr(g, "km_s_content_paste", Ios.GREEN, "ظاهر کلیپ‌بورد", "km_clip_style", "km_voicestyle", "km_voicestyleval", "modern", null, null);
        arr(g, "km_s_view_list", Ios.BLUE, "چیدمان کلیپ‌بورد", "km_clip_layout", "km_cliplayout", "km_cliplayoutval", "list", null, null);
        arr(g, "km_s_timer", Ios.ORANGE, "پاک شدن خودکار کلیپ‌بورد", "km_clip_expire", "km_clipexpire", "km_clipexpireval", "never", null, null);
        sw(g, "km_s_content_paste", Ios.GREEN, "پیشنهاد چسباندن متن کپی‌شده", "تا یه دقیقه بعد از کپی بالای کیبورد میاد", "nx_clipchip", true);
        g = Ios.section(col, Lang.t("تایپ صوتی و ایموجی"), null);
        arr(g, "km_s_mic", Ios.RED, "ظاهر تایپ صوتی", "km_voice_style", "km_voicestyle", "km_voicestyleval", "modern", null, null);
        sw(g, "km_s_record_voice_over", Ios.PURPLE, "دستورهای صوتی", "«نقطه»، «خط بعد»، «پاک کن»…", "km_voice_commands", true);
        Ios.row(g, "km_s_mic", Ios.TEAL, Lang.t("گفتار به متن آفلاین"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, AsrActivity.class));
            }
        });
        sw(g, "km_s_mood", Ios.ORANGE, "ایموجی سبک تلگرام", null, "km_tg_emoji", true);
        Ios.row(g, "km_nx_saved", Ios.PINK, Lang.t("متن‌های آماده"), Lang.t("۵۰ متنی که با یه دکمه تایپ می‌شن"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, SavedTextsActivity.class));
            }
        }).setTag("nx_go:saved");
        Ios.row(g, "km_s_bolt", Ios.AMBER, Lang.t("میان‌برهای متنی"), Lang.t("مثلاً «سع» + فاصله = سلام علیکم"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, ShortcutsActivity.class));
            }
        });
        g = Ios.section(col, Lang.t("حریم خصوصی"), null);
        sw(g, "km_s_visibility_off", Ios.GRAY, "حالت ناشناس خودکار", "تو فیلدهای رمز و تب ناشناس چیزی یاد گرفته نمی‌شه", "km_incognito", true);
        Ios.row(g, "km_s_badge", Ios.SKY, Lang.t("اطلاعات سریع"), Lang.t("ایمیل، رمز، کارت، کد ملی و کد دومرحله‌ای"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, QuickFillActivity.class));
            }
        });
        Ios.row(g, "km_s_bug_report", Ios.PINK, Lang.t("گزارش آخرین خطا"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(NxActivity.this, CrashLogActivity.class));
            }
        });
        g = Ios.section(col, Lang.t("هوش تایپ و پیش‌بینی (3.26)"), null);
        sw(g, "km_s_swipe", Ios.BLUE, "سوایپ / گلاید تایپ آفلاین", "کشیدن انگشت روی حروف فارسی و انگلیسی بدون اینترنت", "nx_glide", true);
        sw(g, "km_s_auto_awesome", Ios.TEAL, "Autopilot (هدف‌گیری هوشمند کلیدها)", "بزرگ‌کردن نامرئی ناحیه لمس حرف بعدی محتمل", "nx_autopilot", true);
        sw(g, "km_s_menu_book", Ios.INDIGO, "پیش‌بینی کلمه بعدی (Bigram)", "پیشنهاد کلمه بعدی بعد از فاصله با یادگیری محلی", "nx_bigram", true);
        sw(g, "km_s_spellcheck", Ios.ORANGE, "تصحیح خودکار + برگشت با Backspace", "با زدن Backspace بلافاصله کلمه اصلی برمی‌گردد", "nx_autocorrect", false);
        sw(g, "km_s_unfold_more", Ios.SKY, "تاچ‌پد دو‌محوره فاصله", "کشیدن چپ/راست و بالا/پایین روی فاصله برای مکان‌نما", "nx_space_2d", true);
        sw(g, "km_s_lock", Ios.GREEN, "تکمیل خودکار رمزها (Android 11+)", "نمایش رمزهای منیجر پسورد بالای کیبورد", "nx_autofill", true);
        sw(g, "km_s_content_paste", Ios.AMBER, "نمایش اسکرین‌شات‌های اخیر در کلیپ‌بورد", "ارسال سریع آخرین اسکرین‌شات‌ها", "nx_clip_shots", true);
        Ios.row(g, "km_s_menu_book", Ios.INDIGO, Lang.t("واژه‌نامه و فیلتر کلمات"), Lang.t("مدیریت کلمات یادگرفته‌شده، Bigram و فیلتر کلمات رکیک"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, DictActivity.class)); }
        });
        Ios.row(g, "km_s_speed", Ios.GREEN, Lang.t("تست سرعت و گزارش تایپ"), Lang.t("محاسبه WPM، دقت و کلیدهای پراشتباه"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, TypingTestActivity.class)); }
        });
        g = Ios.section(col, Lang.t("حالت‌های چیدمان و ابزارهای حرفه‌ای"), null);
        sw(g, "km_s_vertical_split", Ios.PURPLE, "کیبورد دو‌تکه (Split)", "مناسب تبلت، تاشو و گوشی‌های عریض", "nx_split", false);
        sw(g, "km_s_picture_in_picture_alt", Ios.BLUE, "کیبورد شناور (Floating)", "قابل جابه‌جایی روی صفحه", "nx_float", false);
        Ios.row(g, "km_s_apps", Ios.PURPLE, Lang.t("پروفایل هر برنامه"), Lang.t("زبان، حالت و ناشناس اختصاصی به‌ازای هر اپ"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, AppProfilesActivity.class)); }
        });
        Ios.row(g, "km_s_notifications", Ios.ORANGE, Lang.t("تشخیص خودکار کد تایید (OTP)"), Lang.t("پیشنهاد یک‌تپی رمز پویا از نوتیفیکیشن پیامک (فقط در RAM)"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { OtpStore.openAccessSettings(NxActivity.this); }
        });
        Ios.row(g, "km_s_document_scanner", Ios.RED, Lang.t("اسکن متن از تصویر (OCR)"), Lang.t("آماده‌سازی عکس و تشخیص متن فارسی/انگلیسی"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, OcrActivity.class)); }
        });
        Ios.row(g, "km_s_palette", Ios.PINK, Lang.t("اشتراک و ورود تم (.klidtheme)"), Lang.t("خروجی یا ورود فایل تم با کل تنظیمات ظاهر"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, ThemeShareActivity.class)); }
        });
        Ios.row(g, "km_s_lock", Ios.TEAL, Lang.t("پشتیبان رمزگذاری‌شده (AES-256)"), Lang.t("ذخیره و بازیابی رمزگذاری‌شده تنظیمات"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, CryptoBackupActivity.class)); }
        });
        Ios.row(g, "km_nx_search", Ios.BLUE, Lang.t("جستجو در تنظیمات"), Lang.t("یافتن سریع هر بخش با کلمات فارسی و انگلیسی"), null, new View.OnClickListener() {
            @Override public void onClick(View v) { startActivity(new Intent(NxActivity.this, SettingsSearchActivity.class)); }
        });
    }

    /** A row that picks one value (dialog), showing the current one. */
    private void choice(LinearLayout g, String icon, int color, final String title, final String key, final String[] names, final String[] vals, String def) {
        String cur = sp.getString(key, def);
        int sel = 0;
        for (int i = 0; i < vals.length; i++) if (vals[i].equals(cur)) sel = i;
        final String[] tn = new String[names.length];
        for (int i = 0; i < names.length; i++) tn[i] = Lang.t(names[i]);
        final int fsel = sel;
        Ios.row(g, icon, color, Lang.t(title), null, Ios.value(this, tn[sel]), new View.OnClickListener() {
            @Override public void onClick(View v) {
                Ui.show(new android.app.AlertDialog.Builder(NxActivity.this).setTitle(Lang.t(title)).setSingleChoiceItems(tn, fsel, new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        d.dismiss();
                        sp.edit().putString(key, vals[w]).putBoolean("nx_dirty", true).apply();
                        if ("nx_fa_layout".equals(key)) heroKind = "fa";
                        else if ("nx_en_layout".equals(key)) heroKind = "en";
                        refreshPreviews();
                        live();
                        build();
                    }
                }));
            }
        }).setTag("nx_choice:" + key);
    }

    /** {@link #choice} with names / values from the app's arrays (the old settings' lists); extra = one more option. */
    private void arr(LinearLayout g, String icon, int color, String title, String key, String namesArr, String valsArr, String def, String extraVal, String extraName) {
        String[] names, vals;
        try {
            if (namesArr == null) {
                names = Ui.ICON_STYLE_NAMES;
                vals = Ui.ICON_STYLES;
            } else {
                names = getResources().getStringArray(Ui.res(this, namesArr, "array"));
                vals = getResources().getStringArray(Ui.res(this, valsArr, "array"));
            }
        } catch (Throwable t) {
            return;
        }
        int n = Math.min(names.length, vals.length);
        if (extraVal != null) {
            String[] nn = new String[n + 1], vv = new String[n + 1];
            System.arraycopy(names, 0, nn, 0, n);
            System.arraycopy(vals, 0, vv, 0, n);
            nn[n] = extraName;
            vv[n] = extraVal;
            names = nn;
            vals = vv;
        } else if (names.length != vals.length) {
            names = java.util.Arrays.copyOf(names, n);
            vals = java.util.Arrays.copyOf(vals, n);
        }
        choice(g, icon, color, title, key, names, vals, def);
    }

    /** Top strip: drag to reorder, switch to show/hide each button (like the old smart bar page), plus the clip chip. */
    private void barPage(LinearLayout col) {
        LinearLayout g0 = Ios.section(col, null, null);
        sw(g0, "km_s_toolbar", Ios.AMBER, "نوار بالا (نوار هوشمند)", "پیشنهاد کلمه و دکمه‌های سریع بالای کیبورد", "sbarenable", true);
        LinearLayout g = Ios.section(col, Lang.t("دکمه‌های نوار بالا"), Lang.t("دکمه‌ی ≡ رو نگه دار و بکش تا جاش عوض بشه؛ با کلید هر دکمه رو روشن یا خاموش کن."));
        final DragList dl = new DragList(this);
        dl.setTag("nx_barlist");
        final List<String> chosen = new ArrayList<String>(java.util.Arrays.asList(NxBar.chosen(this)));
        List<String> order = new ArrayList<String>();
        for (String id : chosen) for (String[] t : NxBar.TOOLS) if (t[0].equals(id) && !order.contains(id)) order.add(id);
        for (String[] t : NxBar.TOOLS) if (!order.contains(t[0])) order.add(t[0]);
        final int[] colors = {Ios.RED, Ios.BLUE, Ios.SKY, Ios.TEAL, Ios.ORANGE, Ios.PURPLE, Ios.GREEN, Ios.INDIGO, Ios.PINK, Ios.AMBER, Ios.GRAY};
        List<DragList.Item> items = new ArrayList<DragList.Item>();
        for (int i = 0; i < order.size(); i++) {
            String[] t = NxBar.tool(order.get(i));
            if (t == null) continue;
            items.add(new DragList.Item(t[0], Lang.t(t[2]), t[1], colors[i % colors.length], chosen.contains(t[0]), true));
        }
        dl.setItems(items);
        final List<String> cur = new ArrayList<String>(order);
        final java.util.Set<String> vis = new java.util.HashSet<String>(chosen);
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                cur.clear();
                cur.addAll(keys);
                saveTools(cur, vis);
            }

            @Override public void onToggle(String key, boolean on) {
                if (on) vis.add(key);
                else vis.remove(key);
                saveTools(cur, vis);
            }
        });
        g.addView(dl);
        g = Ios.section(col, Lang.t("نوار"), null);
        choice(g, "km_s_palette", Ios.PINK, "سبک آیکون‌های نوار", "nx_bar_style", new String[]{"ساده (رنگ تم)", "رنگی", "داخل حباب", "رنگی داخل حباب"},
                new String[]{"line", "color", "bubble", "colorbubble"}, "line");
        slider(g, "km_s_toolbar", Ios.AMBER, "ارتفاع نوار بالا", "nx_bar_h", 32, 56, 44, "");
        slider(g, "km_s_format_size", Ios.PURPLE, "اندازه‌ی آیکون‌ها", "nx_bar_icon", 70, 140, 100, "٪");
        slider(g, "km_s_format_size", Ios.PINK, "اندازه‌ی پیشنهاد کلمه‌ها", "nx_sugg_size", 80, 130, 100, "٪");
        colorRow(g, "رنگ آیکون‌های نوار", "nx_c_baricon", NxLook.theme(this).barIcon | 0xFF000000);
        if (sp.getInt("nx_c_baricon", 0) != 0) Ios.row(g, "km_s_history", Ios.GRAY, Lang.t("رنگ آیکون‌ها مثل تم"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().remove("nx_c_baricon").putBoolean("nx_dirty", true).apply();
                live();
                build();
            }
        });
        sw(g, "km_nx_clip", Ios.TEAL, "پیشنهاد چسباندن متن کپی‌شده", "تا یک دقیقه بعد از کپی", "nx_clipchip", true);
    }

    private void saveTools(List<String> order, java.util.Set<String> vis) {
        StringBuilder b = new StringBuilder();
        for (String id : order) if (vis.contains(id)) b.append(b.length() > 0 ? "," : "").append(id);
        sp.edit().putString("nx_tools", b.length() == 0 ? "hide" : b.toString()).putBoolean("nx_dirty", true).apply();
        live();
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
            for (InputMethodInfo i : imm.getEnabledInputMethodList()) if ((i.getServiceName().endsWith(".KlidBoardMain") || i.getServiceName().endsWith(".NxIme")) && i.getPackageName().equals(getPackageName())) enabled = true;
            String cur = Settings.Secure.getString(getContentResolver(), Settings.Secure.DEFAULT_INPUT_METHOD);
            current = cur != null && (cur.endsWith(".KlidBoardMain") || cur.endsWith(".NxIme"));
        } catch (Throwable ignored) {
        }
        Ios.row(statusBox, enabled ? "km_s_check" : "km_s_keyboard", enabled ? Ios.GREEN : Ios.BLUE,
                Lang.t(enabled ? "فعاله ✓" : "۱. روشن کردن Klid Board"), enabled ? null : Lang.t("توی تنظیمات گوشی «Klid Board» رو روشن کن"), null,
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

    private static final int[] SWATCHES = {
            0xFF000000, 0xFF101012, 0xFF1E2230, 0xFF2A2D33, 0xFF3D4149, 0xFF6B7280, 0xFFB0B7C3, 0xFFE4E7EC, 0xFFFFFFFF,
            0xFF0E1630, 0xFF1B2A6B, 0xFF2E4AA8, 0xFF3D5AFE, 0xFF0EA5E9, 0xFF4CC9F0, 0xFF06211F, 0xFF0F766E, 0xFF14A39A,
            0xFF1E8E57, 0xFF6EE7B7, 0xFFC6E6D3, 0xFF3A2400, 0xFF7A5C2E, 0xFFE07B00, 0xFFF0A43A, 0xFFFFE8C2, 0xFFFFF4E2,
            0xFF3D1020, 0xFFD6336C, 0xFFFF2E97, 0xFFF8D3DF, 0xFF3A1C71, 0xFF7C4DFF, 0xFFB39DDB, 0xFFE5484D, 0xFFFF6D3A};

    private void colorRow(LinearLayout g, String title, final String key, final int def) {
        View sw = new View(this);
        GradientDrawable dot = new GradientDrawable();
        dot.setShape(GradientDrawable.OVAL);
        dot.setColor(sp.getInt(key, def));
        dot.setStroke(dp(1), Ui.alpha(Ios.fg(this), 0x40));
        sw.setBackground(dot);
        sw.setLayoutParams(new LinearLayout.LayoutParams(dp(28), dp(28)));
        Ios.row(g, "km_s_palette", Ios.BLUE, Lang.t(title), null, sw, new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickColor(key, sp.getInt(key, def));
            }
        }).setTag("nx_color:" + key);
    }

    private void pickColor(final String key, int cur) {
        final android.app.AlertDialog[] dlg = new android.app.AlertDialog[1];
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(8), dp(16), dp(4));
        LinearLayout row = null;
        for (int i = 0; i < SWATCHES.length; i++) {
            if (i % 6 == 0) {
                row = new LinearLayout(this);
                box.addView(row);
            }
            final int col = SWATCHES[i];
            View v = new View(this);
            GradientDrawable d = new GradientDrawable();
            d.setShape(GradientDrawable.OVAL);
            d.setColor(col);
            d.setStroke(col == cur ? dp(3) : dp(1), col == cur ? Ios.accent(this) : Ui.alpha(Ios.fg(this), 0x40));
            v.setBackground(d);
            v.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View x) {
                    setColor(key, col);
                    if (dlg[0] != null) dlg[0].dismiss();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(38), dp(38));
            lp.setMargins(dp(5), dp(5), dp(5), dp(5));
            row.addView(v, lp);
        }
        final android.widget.EditText hex = new android.widget.EditText(this);
        hex.setHint("#RRGGBB");
        hex.setSingleLine(true);
        hex.setText(String.format("#%06X", cur & 0xFFFFFF));
        box.addView(hex);
        dlg[0] = new android.app.AlertDialog.Builder(this).setView(box).setPositiveButton(Lang.t("تأیید"), new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                try {
                    setColor(key, android.graphics.Color.parseColor(hex.getText().toString().trim()) | 0xFF000000);
                } catch (Throwable ignored) {
                }
            }
        }).setNegativeButton(Lang.t("لغو"), null).create();
        dlg[0].show();
    }

    private void setColor(String key, int col) {
        SharedPreferences.Editor e = sp.edit().putInt(key, col).putBoolean("nx_dirty", true);
        if (!key.equals("nx_c_baricon")) e.putString("nx_theme", "custom"); // the strip colour goes with every theme
        e.apply();
        live();
        build();
    }

    private void pickTools() {
        final String[] ids = new String[NxBar.TOOLS.length];
        final String[] names = new String[NxBar.TOOLS.length];
        final boolean[] on = new boolean[NxBar.TOOLS.length];
        java.util.List<String> cur = java.util.Arrays.asList(NxBar.chosen(this));
        for (int i = 0; i < NxBar.TOOLS.length; i++) {
            ids[i] = NxBar.TOOLS[i][0];
            names[i] = Lang.t(NxBar.TOOLS[i][2]);
            on[i] = cur.contains(ids[i]);
        }
        Ui.show(new android.app.AlertDialog.Builder(this).setTitle(Lang.t("دکمه‌های نوار بالا"))
                .setMultiChoiceItems(names, on, new android.content.DialogInterface.OnMultiChoiceClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w, boolean c) {
                        on[w] = c;
                    }
                }).setPositiveButton(Lang.t("تأیید"), new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        StringBuilder b = new StringBuilder();
                        for (int i = 0; i < ids.length; i++) if (on[i]) b.append(b.length() > 0 ? "," : "").append(ids[i]);
                        sp.edit().putString("nx_tools", b.length() == 0 ? NxBar.DEFAULT_TOOLS : b.toString()).putBoolean("nx_dirty", true).apply();
                        live();
                    }
                }).setNegativeButton(Lang.t("لغو"), null));
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != 41 || res != RESULT_OK || data == null || data.getData() == null) return;
        try {
            android.graphics.BitmapFactory.Options o = new android.graphics.BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            java.io.InputStream in = getContentResolver().openInputStream(data.getData());
            android.graphics.BitmapFactory.decodeStream(in, null, o);
            in.close();
            int sample = 1;
            while (Math.max(o.outWidth, o.outHeight) / sample > 1800) sample *= 2;
            o = new android.graphics.BitmapFactory.Options();
            o.inSampleSize = sample;
            in = getContentResolver().openInputStream(data.getData());
            android.graphics.Bitmap b = android.graphics.BitmapFactory.decodeStream(in, null, o);
            in.close();
            if (b == null) throw new IllegalStateException();
            java.io.FileOutputStream out = new java.io.FileOutputStream(NxLook.photoFile(this));
            b.compress(android.graphics.Bitmap.CompressFormat.JPEG, 90, out);
            out.close();
            sp.edit().putBoolean("nx_c_photo", true).putString("nx_theme", "custom").putBoolean("nx_dirty", true).apply();
            live();
            build();
        } catch (Throwable t) {
            Toast.makeText(this, Lang.t("این عکس باز نشد"), Toast.LENGTH_SHORT).show();
        }
    }

    static final String[][] PATTERNS = {{"", "بدون طرح", "None"}, {"dots", "خال‌خالی", "Dots"}, {"hearts", "قلب", "Hearts"},
            {"stars", "ستاره", "Stars"}, {"sparkles", "برق و درخشش", "Sparkles"}, {"blossoms", "شکوفه", "Blossoms"}, {"leaves", "برگ", "Leaves"},
            {"snow", "برف", "Snow"}, {"clouds", "ابر", "Clouds"}, {"paws", "ردپای گربه", "Paws"}, {"bubbles", "حباب", "Bubbles"},
            {"confetti", "کاغذرنگی", "Confetti"}, {"girih", "گره ایرانی (خاتم)", "Persian girih"}, {"honeycomb", "کندوی عسل", "Honeycomb"},
            {"waves", "موج", "Waves"}, {"wood", "رگه‌ی چوب", "Wood grain"}, {"carbon", "فیبر کربن", "Carbon"}, {"brushed", "فلز براش‌خورده", "Brushed metal"},
            {"grid", "شطرنجی", "Grid"}, {"stripes", "راه‌راه", "Stripes"}, {"stitch", "دوخت چرم", "Stitching"},
            {"diamonds", "لوزی", "Diamonds"}, {"argyle", "آرگایل", "Argyle"}, {"triangles", "مثلث", "Triangles"}, {"hexagons", "شش‌ضلعی", "Hexagons"},
            {"chevron", "زیگزاگ", "Chevron"}, {"rings", "دایره‌های تودرتو", "Rings"}, {"polka", "خال درشت", "Polka dots"}, {"checker", "شطرنج", "Checkerboard"},
            {"plaid", "چهارخونه‌ی اسکاتلندی", "Plaid"}, {"mesh", "توری", "Mesh"}, {"plus", "به‌علاوه", "Plus signs"}, {"terrazzo", "موزاییک ترازو", "Terrazzo"},
            {"rain", "بارون", "Rain"}, {"music", "نت موسیقی", "Music notes"}, {"moons", "ماه و ستاره", "Moons"}, {"crowns", "تاج", "Crowns"},
            {"cards", "خال ورق", "Card suits"}, {"flowers", "گل", "Flowers"}, {"snowflakes", "دونه‌ی برف", "Snowflakes"}, {"suns", "خورشید", "Suns"},
            {"bolts", "صاعقه", "Lightning"}, {"anchors", "لنگر", "Anchors"}, {"chess", "مهره‌ی شطرنج", "Chess pieces"}, {"smiles", "لبخند", "Smileys"},
            {"peace", "صلح و یین‌یانگ", "Peace"}, {"coffee", "فنجون قهوه", "Coffee cups"}, {"kisses", "قلب‌های کوچیک", "Little hearts"},
            {"letters", "حروف فارسی", "Persian letters"}, {"abc", "حروف انگلیسی", "ABC"}, {"numbers", "عددها", "Numbers"}, {"binary", "صفر و یک", "Binary"}, {"xo", "دوز (XO)", "Tic-tac-toe"}};

    private String patternName(String id) {
        for (String[] f : PATTERNS) if (f[0].equals(id)) return Lang.en() ? f[2] : f[1];
        return id;
    }

    /** 3.22.1: the patterns as a grid of live previews on the custom theme's colours (not a plain list). */
    void pickPattern() {
        final String cur = sp.getString("nx_c_pattern", "");
        final android.app.Dialog dlg = new android.app.Dialog(this);
        dlg.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(16), dp(12), dp(12));
        box.setBackground(Ui.round(Ios.card(this), dp(26)));
        TextView title = Ui.text(this, Lang.t("طرح روی زمینه"), 18, Ios.fg(this), true);
        title.setPadding(dp(8), 0, dp(8), dp(10));
        box.addView(title);
        android.widget.ScrollView sv = new android.widget.ScrollView(this);
        LinearLayout grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        sv.addView(grid);
        box.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        NxLook.Theme base = NxLook.custom(this);
        int pw = dp(96), ph = dp(64);
        LinearLayout row = null;
        for (int i = 0; i < PATTERNS.length; i++) {
            final String id = PATTERNS[i][0];
            if (i % 3 == 0) {
                row = new LinearLayout(this);
                grid.addView(row);
            }
            LinearLayout cell = new LinearLayout(this);
            cell.setOrientation(LinearLayout.VERTICAL);
            cell.setGravity(Gravity.CENTER_HORIZONTAL);
            cell.setPadding(dp(4), dp(4), dp(4), dp(6));
            cell.setTag("nx_pat:" + (id.isEmpty() ? "none" : id));
            boolean sel = id.equals(cur);
            cell.setBackground(Ui.ripple(sel ? Ui.round(Ui.alpha(Ios.BLUE, 0x30), dp(16)) : null, Ui.alpha(Ios.fg(this), 0x22)));
            android.widget.ImageView iv = new android.widget.ImageView(this);
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(pw, ph, android.graphics.Bitmap.Config.ARGB_8888);
            android.graphics.Canvas cv = new android.graphics.Canvas(bm);
            android.graphics.Paint bgp = new android.graphics.Paint();
            if (base.bg2 != 0) bgp.setShader(new android.graphics.LinearGradient(0, 0, 0, ph, base.bg | 0xFF000000, base.bg2 | 0xFF000000, android.graphics.Shader.TileMode.CLAMP));
            else bgp.setColor(base.bg | 0xFF000000);
            cv.drawRect(0, 0, pw, ph, bgp);
            if (!id.isEmpty()) {
                base.pattern = id;
                int pc = ((base.dark ? 0x40 : 0x48) << 24) | (base.text & 0xFFFFFF); // a bit stronger than on the keyboard, to see it small
                NxBack.pattern(cv, pw, ph, id, pc, dp(1) * 0.8f);
            }
            iv.setImageBitmap(bm);
            iv.setScaleType(android.widget.ImageView.ScaleType.FIT_XY);
            GradientDrawable clip = new GradientDrawable();
            clip.setCornerRadius(dp(12));
            clip.setColor(0xFF000000);
            if (sel) clip.setStroke(dp(2), Ios.BLUE);
            iv.setBackground(clip);
            iv.setClipToOutline(true);
            if (sel) iv.setPadding(dp(2), dp(2), dp(2), dp(2));
            cell.addView(iv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ph));
            TextView nm = Ui.text(this, (sel ? "✓ " : "") + (Lang.en() ? PATTERNS[i][2] : PATTERNS[i][1]), 12, sel ? Ios.BLUE : Ios.fg(this), sel);
            nm.setGravity(Gravity.CENTER);
            nm.setSingleLine(true);
            nm.setEllipsize(android.text.TextUtils.TruncateAt.END);
            nm.setPadding(0, dp(4), 0, 0);
            cell.addView(nm);
            cell.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString("nx_c_pattern", id).putString("nx_theme", "custom").putBoolean("nx_dirty", true).apply();
                    live();
                    dlg.dismiss();
                    build();
                }
            });
            row.addView(cell, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        while (row != null && row.getChildCount() < 3) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        dlg.setContentView(box);
        android.view.Window w = dlg.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            w.setLayout((int) (getResources().getDisplayMetrics().widthPixels * 0.94f), (int) (getResources().getDisplayMetrics().heightPixels * 0.8f));
        }
        dlg.show();
        sPatternDlg = dlg;
    }

    static android.app.Dialog sPatternDlg; // CI

    private String fontName(String id) {
        for (String[] f : NxLook.FONT_LIST) if (f[0].equals(id)) return Lang.en() ? f[2] : f[1];
        return id;
    }

    private void pickFont() {
        final String[][] fl = NxLook.FONT_LIST;
        String cur = sp.getString("nx_font", "theme");
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(8), dp(4), dp(8), dp(4));
        final android.app.AlertDialog[] dlg = new android.app.AlertDialog[1];
        for (final String[] f : fl) {
            TextView t = Ui.text(this, (f[0].equals(cur) ? "✓  " : "") + (Lang.en() ? f[2] : f[1]) + "   " + (f[0].equals("theme") ? "" : "سلام دنیا Abc"),
                    18, f[0].equals(cur) ? Ios.accent(this) : Ios.fg(this), false);
            if (!f[0].equals("theme")) t.setTypeface(NxLook.font(this, f[0]));
            t.setPadding(dp(14), dp(12), dp(14), dp(12));
            t.setTag("nx_fontpick:" + f[0]);
            t.setBackground(Ui.ripple(Ui.round(0x00000000, dp(12)), Ui.alpha(Ios.accent(this), 0x33)));
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    put("nx_font", f[0]);
                    if (dlg[0] != null) dlg[0].dismiss();
                    build();
                }
            });
            box.addView(t);
        }
        android.widget.ScrollView sv = new android.widget.ScrollView(this);
        sv.addView(box);
        dlg[0] = new android.app.AlertDialog.Builder(this).setTitle(Lang.t("فونت دکمه‌ها")).setView(sv).setNegativeButton(Lang.t("بستن"), null).create();
        dlg[0].show();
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
            hero.setSpaceLabel(heroKind.startsWith("fa") ? "فارسی" : "English");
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
