package com.milad.klidboard.customize;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import com.milad.klidboard.modern.Ios;
import com.milad.klidboard.modern.Lang;
import com.milad.klidboard.modern.PrefPage;
import com.milad.klidboard.modern.Ui;

/** Settings home: a Mi Cloner–style grid of cards with expressive shaped icons. */
public class Perf extends Activity {
    private int surface, onSurface, variant, bg;
    private boolean dark;

    private int dp(float v) {
        return Ui.dp(this, v);
    }


    private static boolean emu() {
        String f = android.os.Build.FINGERPRINT + " " + android.os.Build.MODEL + " " + android.os.Build.PRODUCT;
        return f.contains("generic") || f.contains("sdk_gphone") || f.contains("emulator") || f.contains("Emulator");
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);


        setTitle("تنظیمات");
        if (getActionBar() != null) getActionBar().hide();
        com.milad.klidboard.modern.Updater.maybeCheckOnLaunch(this);
    }

    @Override
    protected void onResume() {
        super.onResume();
        build();
    }

    private boolean enabled() {
        try {
            InputMethodManager imm = (InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE);
            for (InputMethodInfo i : imm.getEnabledInputMethodList()) if (getPackageName().equals(i.getPackageName())) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    private boolean isDefault() {
        try {
            String id = Settings.Secure.getString(getContentResolver(), Settings.Secure.DEFAULT_INPUT_METHOD);
            return id != null && id.startsWith(getPackageName() + "/");
        } catch (Throwable t) {
            return false;
        }
    }

    /** One category of the home list: key, icon, colour, title, subtitle. */
    private static final String[][] CATS = {
            {"nx:look", "km_s_palette", "PURPLE", "ظاهر و تم", "بیش از ۱۰۰ تم، شکل دکمه‌ها، فونت، تم دلخواه"},
            {"nx:size", "km_s_unfold_more", "SKY", "اندازه‌ها و یک‌دست", "ارتفاع دکمه‌ها و نوار، حروف، گوشه‌ها، فاصله‌ها"},
            {"nx:keys", "km_s_keyboard", "GREEN", "دکمه‌ها و چیدمان", "چیدمان حروف (سامسونگ، گوگل، نوکیا…)، ردیف اعداد، ردیف پایین"},
            {"nx:bar", "km_s_toolbar", "AMBER", "نوار بالا", "دکمه‌ها، ترتیب، روشن و خاموش، رنگ و اندازه"},
            {"nx:typing", "km_s_swipe", "TEAL", "تایپ و حرکات", "پیشنهاد کلمه، دو ضربه‌ای، سوییپ‌ها، زبان پیش‌فرض، مالتی‌تاچ"},
            {"nx:sound", "km_s_volume_up", "ORANGE", "صدا و لرزش", "مدل و بلندی صدای کلید، شدت لرزش"},
            {"nx:features", "km_s_auto_awesome", "TEAL", "امکانات و پنل‌ها", "طرح پنل‌ها (جدید/قدیمی)، منوی ابزار، کلیپ‌بورد، تایپ صوتی"},
            {"quick", "km_s_badge", "SKY", "اطلاعات سریع", "ایمیل، رمز، کارت، کد ملی و کریپتو"},
            {"auth", "km_s_authenticator", "TEAL2", "تایید هویت", "کدهای دومرحله‌ای مثل گوگل اتنتیکیتور، با اسکن QR"},
            {"privacy", "km_s_shield", "BLUE", "قفل و حریم خصوصی", "قفل برنامه، حالت ناشناس، کلیپ‌بورد"},
            {"backup", "km_s_backup", "INDIGO", "پشتیبان‌گیری", "ذخیره و برگردوندن همه‌ی تنظیمات"},
            {"help", "km_s_help", "TEAL2", "راهنما", "ترفندها و امکانات کیبورد"},
            {"about", "km_s_info", "RED", "درباره و به‌روزرسانی", "سازنده، نسخه و به‌روزرسانی"},
    };

    static int catColor(String n) {
        if ("PURPLE".equals(n)) return Ios.PURPLE;
        if ("AMBER".equals(n)) return Ios.AMBER;
        if ("GREEN".equals(n)) return Ios.GREEN;
        if ("SKY".equals(n)) return Ios.SKY;
        if ("TEAL".equals(n)) return 0xFF14B8A6;
        if ("BLUE".equals(n)) return Ios.BLUE;
        if ("ORANGE".equals(n)) return Ios.ORANGE;
        if ("INDIGO".equals(n)) return Ios.INDIGO;
        if ("TEAL2".equals(n)) return 0xFF00897B;
        if ("RED".equals(n)) return Ios.RED;
        return Ios.GRAY;
    }

    private Intent catIntent(String key) {
        String M = "com.milad.klidboard.modern.";
        if (key.startsWith("nx:")) return new Intent(this, com.milad.klidboard.modern.NxActivity.class).putExtra("page", key.substring(3));
        if ("quick".equals(key)) return cls(M + "QuickFillActivity");
        if ("auth".equals(key)) return cls(M + "AuthActivity");
        if ("help".equals(key)) return cls(M + "HelpActivity");
        if ("about".equals(key)) return cls(M + "AboutActivity");
        return PrefPage.open(this, key);
    }

    private void build() {
        variant = Ios.fg2(this);
        LinearLayout root = Ios.page(this, "", false);
        // the big Mi Cloner title
        TextView title = Ui.text(this, Lang.t("تنظیمات"), 38, Ios.fg(this), true);
        title.setTag("km_home_title");
        title.setPadding(dp(8), dp(22), dp(8), dp(18));
        root.addView(title);

        boolean on = enabled(), def = isDefault();
        if (!(on && def)) {
            LinearLayout g = new LinearLayout(this);
            g.setOrientation(LinearLayout.VERTICAL);
            root.addView(g);
            final boolean fOn = on;
            segRow(g, "km_s_keyboard", Ios.RED, on ? "انتخاب کلیدبورد" : "فعال کردن کیبورد",
                    on ? "فعاله ولی کیبورد پیش‌فرض نیست؛ بزن تا انتخابش کنی" : "هنوز فعال نشده؛ بزن تا تو تنظیمات گوشی روشنش کنی", 0, 1, new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            if (!fOn) go(new Intent(Settings.ACTION_INPUT_METHOD_SETTINGS));
                            else {
                                try {
                                    ((InputMethodManager) getSystemService(Context.INPUT_METHOD_SERVICE)).showInputMethodPicker();
                                } catch (Throwable ignored) {
                                }
                            }
                        }
                    });
            View sp = new View(this);
            root.addView(sp, new LinearLayout.LayoutParams(1, dp(14)));
        }

        // search
        final LinearLayout results = new LinearLayout(this);
        results.setOrientation(LinearLayout.VERTICAL);
        final LinearLayout main = new LinearLayout(this);
        main.setOrientation(LinearLayout.VERTICAL);
        LinearLayout sbox = new LinearLayout(this);
        sbox.setGravity(Gravity.CENTER_VERTICAL);
        sbox.setPadding(dp(18), 0, dp(10), 0);
        sbox.setBackground(com.milad.klidboard.modern.Glass.card(this, dp(28)));
        ImageView sic = new ImageView(this);
        sic.setImageDrawable(Ui.tinted(this, "km_s_search", variant));
        sbox.addView(sic, new LinearLayout.LayoutParams(dp(22), dp(22)));
        final android.widget.EditText search = new android.widget.EditText(this);
        search.setTag("km_search");
        search.setHint(Lang.t("جستجو در تنظیمات"));
        search.setSingleLine(true);
        search.setTextSize(15);
        search.setTextColor(Ios.fg(this));
        search.setHintTextColor(variant);
        search.setBackground(null);
        search.setPadding(dp(12), dp(14), dp(8), dp(14));
        sbox.addView(search, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(sbox, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));
        View gap = new View(this);
        root.addView(gap, new LinearLayout.LayoutParams(1, dp(14)));
        root.addView(results);
        root.addView(main);
        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void onTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void afterTextChanged(android.text.Editable e) {
                String q = e.toString().trim();
                results.removeAllViews();
                main.setVisibility(q.length() == 0 ? View.VISIBLE : View.GONE);
                if (q.length() == 0) return;
                java.util.List<Object[]> hits = new java.util.ArrayList<Object[]>();
                for (final Object[] it : index()) {
                    String t = Lang.t((String) it[2]), sub = Lang.t((String) it[3]);
                    String ql = q.toLowerCase();
                    if (t.toLowerCase().contains(ql) || sub.toLowerCase().contains(ql) || ((String) it[2]).contains(q) || ((String) it[3]).contains(q)) hits.add(it);
                }
                if (hits.isEmpty()) {
                    segRow(results, "km_s_info", Ios.GRAY, "چیزی پیدا نشد", null, 0, 1, null);
                    return;
                }
                for (int i = 0; i < hits.size(); i++) {
                    final Object[] it = hits.get(i);
                    segRow(results, (String) it[0], (Integer) it[1], (String) it[2], (String) it[3], i, hits.size(), new View.OnClickListener() {
                        @Override public void onClick(View v) { go((Intent) it[4]); }
                    });
                }
            }
        });

        for (int i = 0; i < CATS.length; i++) {
            final String[] c = CATS[i];
            View r = segRow(main, c[1], catColor(c[2]), c[3], c[4], i, CATS.length, new View.OnClickListener() {
                @Override public void onClick(View v) { go(catIntent(c[0])); }
            });
            r.setTag("km_cat_" + c[0]);
        }

        TextView foot = Ui.text(this, "Klid Board · Milad", 12, variant, false);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, dp(22), 0, 0);
        root.addView(foot);
    }

    /**
     * Mi Cloner (M3 Expressive) segmented list row: one connected group with large outer corners (28dp), tight inner ones
     * (8dp), 3dp apart; a 52dp soft tile; title, two-line subtitle and a chevron; shrinks a little while pressed.
     */
    private View segRow(LinearLayout parent, String icon, int color, String title, String sub, int index, int count, View.OnClickListener click) {
        float outer = dp(28), inner = dp(8);
        float top = index == 0 ? outer : inner, bottom = index == count - 1 ? outer : inner;
        LinearLayout r = new LinearLayout(this);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setMinimumHeight(dp(78));
        r.setPadding(dp(14), dp(12), dp(14), dp(12));
        android.graphics.drawable.GradientDrawable bg = new android.graphics.drawable.GradientDrawable();
        bg.setColor(Ios.card(this));
        bg.setCornerRadii(new float[]{top, top, top, top, bottom, bottom, bottom, bottom});
        r.setBackground(click == null ? bg : Ui.ripple(bg, Ui.alpha(Ios.fg(this), 0x14)));
        r.setClipToOutline(true);
        View tile = Ui.squircleIcon(this, icon, color, 52);
        r.addView(tile);
        LinearLayout tx = new LinearLayout(this);
        tx.setOrientation(LinearLayout.VERTICAL);
        tx.setPadding(dp(16), 0, dp(8), 0);
        tx.addView(Ui.text(this, Lang.t(title), 17, Ios.fg(this), true));
        if (sub != null) {
            TextView st = Ui.text(this, Lang.t(sub), 13, variant, false);
            st.setMaxLines(2);
            st.setEllipsize(android.text.TextUtils.TruncateAt.END);
            st.setPadding(0, dp(3), 0, 0);
            tx.addView(st);
        }
        r.addView(tx, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (click != null) {
            ImageView ch = new ImageView(this);
            ch.setImageDrawable(Ui.tinted(this, "km_s_chevron_left", variant));
            if (Lang.en(this)) ch.setRotation(180);
            r.addView(ch, new LinearLayout.LayoutParams(dp(24), dp(24)));
            r.setOnClickListener(click);
            pressScale(r);
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        if (index > 0) lp.topMargin = dp(3);
        parent.addView(r, lp);
        return r;
    }

    /** The springy 0.97 press of Mi Cloner's rows. */
    static void pressScale(View v) {
        if (android.os.Build.VERSION.SDK_INT < 21) return;
        android.animation.StateListAnimator sla = new android.animation.StateListAnimator();
        android.animation.AnimatorSet down = new android.animation.AnimatorSet();
        down.playTogether(android.animation.ObjectAnimator.ofFloat(v, "scaleX", 0.97f), android.animation.ObjectAnimator.ofFloat(v, "scaleY", 0.97f));
        down.setDuration(110);
        android.animation.AnimatorSet up = new android.animation.AnimatorSet();
        up.playTogether(android.animation.ObjectAnimator.ofFloat(v, "scaleX", 1f), android.animation.ObjectAnimator.ofFloat(v, "scaleY", 1f));
        up.setDuration(260);
        up.setInterpolator(new android.view.animation.OvershootInterpolator(2.2f));
        sla.addState(new int[]{android.R.attr.state_pressed}, down);
        sla.addState(new int[]{}, up);
        v.setStateListAnimator(sla);
    }

    private Intent nx(String page) {
        return new Intent(this, com.milad.klidboard.modern.NxActivity.class).putExtra("page", page);
    }

    /** Search index: icon, colour, title, description, where it opens. */
    private java.util.List<Object[]> index() {
        java.util.List<Object[]> l = new java.util.ArrayList<Object[]>();
        String M = "com.milad.klidboard.modern.";
        // 3.23: every keyboard setting opens its page in the new design
        l.add(new Object[]{"km_s_palette", Ios.PURPLE, "ظاهر و تم", "تم پوسته رنگ گالری چرم چوب نئون کلاسیک قدیمی شکل کلید", nx("look")});
        l.add(new Object[]{"km_s_palette", Ios.PINK, "گالری تم‌ها", "بیش از ۲۰۰ تم، تم‌های قدیمی کلید بورد", new Intent(this, com.milad.klidboard.modern.NxThemes.class)});
        l.add(new Object[]{"km_s_wallpaper", Ios.TEAL, "پس‌زمینه و تم دلخواه", "عکس گالری رنگ گرادیان طرح", nx("custom")});
        l.add(new Object[]{"km_s_text_fields", Ios.PURPLE, "فونت دکمه‌ها", "فونت اندازه‌ی حروف", nx("look")});
        l.add(new Object[]{"km_s_format_size", Ios.ORANGE, "اندازه و فاصله", "ارتفاع کیبورد فاصله کلیدها افقی یک‌دست", nx("size")});
        l.add(new Object[]{"km_s_smart_button", Ios.PINK, "شکل کلیدها", "کلاسیک کپسولی گرد دایره‌ای مربعی مکانیکی براق نئون", nx("look")});
        l.add(new Object[]{"km_s_grid_view", Ios.INDIGO, "چیدمان حروف", "سامسونگ گوگل سونی هواوی اچ‌تی‌سی نوکیا", nx("keys")});
        l.add(new Object[]{"km_s_space_bar", Ios.PURPLE, "ردیف پایین کیبورد", "فاصله تعویض زبان کاما نیم‌فاصله", nx("keys")});
        l.add(new Object[]{"km_s_dark_mode", Ios.INDIGO, "حالت شب برنامه", "تیره روشن سیستم", nx("look")});
        l.add(new Object[]{"km_s_badge", Ios.SKY, "اطلاعات سریع", "ایمیل رمز کارت شبا کد ملی کریپتو", cls(M + "QuickFillActivity")});
        l.add(new Object[]{"km_s_authenticator", 0xFF1A73E8, "تایید هویت", "کد دومرحله‌ای احراز هویت گوگل اتنتیکیتور توکن Authenticator 2FA QR", cls(M + "AuthActivity")});
        l.add(new Object[]{"km_s_lock", Ios.BLUE, "قفل برنامه", "پین رمز الگو اثر انگشت", cls(M + "LockSettings")});
        l.add(new Object[]{"km_s_toolbar", Ios.AMBER, "نوار بالا", "دکمه‌ها ترتیب آیکون پیشنهاد کلمه", nx("bar")});
        l.add(new Object[]{"km_s_dashboard_customize", Ios.AMBER, "منوی ابزارها و پنل‌ها", "طرح جدید قدیمی کاشی رنگی کلیپ‌بورد", nx("features")});
        l.add(new Object[]{"km_s_swipe", Ios.GREEN, "تایپ و سوییپ", "کشیدن دوضربه‌ای حرف بزرگ زبان پیش‌فرض مالتی‌تاچ", nx("typing")});
        l.add(new Object[]{"km_s_bolt", Ios.PINK, "میان‌برهای متنی", "جایگزینی متن کلمه کوتاه جمله", cls(M + "ShortcutsActivity")});
        l.add(new Object[]{"km_s_volume_up", Ios.ORANGE, "صدا و لرزش", "صدای کلید لرزش مدل صدا", nx("sound")});
        l.add(new Object[]{"km_s_auto_awesome", Ios.TEAL, "امکانات کیبورد", "کلیپ‌بورد تایپ صوتی ایموجی تلگرام ناشناس", nx("features")});
        l.add(new Object[]{"km_s_backup", Ios.INDIGO, "پشتیبان‌گیری", "ذخیره برگردوندن", PrefPage.open(this, "backup")});
        l.add(new Object[]{"km_s_help", Ios.TEAL, "راهنما", "ترفندها", cls(M + "HelpActivity")});
        l.add(new Object[]{"km_s_info", Ios.RED, "درباره و به‌روزرسانی", "نسخه سازنده", cls(M + "AboutActivity")});
        l.add(new Object[]{"km_s_translate", Ios.PURPLE, "زبان برنامه", "فارسی English", nx("look")});
        return l;
    }

    private Intent cls(String name) {
        return new Intent().setClassName(this, name);
    }

    private void go(Intent i) {
        try {
            startActivity(i);
        } catch (Throwable ignored) {
        }
    }

    /** فارسی / English. Applies at once: the page is recreated in the new language. */
    private void langDialog() {
        final android.app.Dialog d = new android.app.Dialog(this);
        d.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(8), dp(18), dp(8), dp(12));
        box.setBackground(Ui.round(Ui.color(this, "km_surface", 0xFFFFFFFF), dp(28)));
        TextView title = Ui.text(this, Lang.en(this) ? "App language" : "زبان برنامه / App language", 18, Ui.color(this, "km_on_surface", 0xFF1B1D24), true);
        title.setPadding(dp(16), 0, dp(16), dp(10));
        box.addView(title);
        final String cur = Lang.get(this);
        String[][] opts = {{"fa", "فارسی"}, {"en", "English"}};
        for (final String[] o : opts) {
            boolean on = o[0].equals(cur);
            TextView r = Ui.text(this, (on ? "●  " : "○  ") + o[1], 16, on ? Ui.color(this, "km_primary", Ui.LAPIS) : Ui.color(this, "km_on_surface", 0xFF1B1D24), on);
            r.setPadding(dp(16), dp(14), dp(16), dp(14));
            r.setGravity(Gravity.CENTER_VERTICAL);
            r.setBackground(Ui.ripple(null, 0x22000000));
            r.setTag("lang_" + o[0]);
            r.setTextDirection(View.TEXT_DIRECTION_LTR);
            r.setTextAlignment(View.TEXT_ALIGNMENT_VIEW_START);
            r.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    try { d.dismiss(); } catch (Throwable ignored) {}
                    if (o[0].equals(cur)) return;
                    Lang.set(Perf.this, o[0]);
                    recreate();
                }
            });
            box.addView(Lang.keep(r), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        d.setContentView(box);
        android.view.Window w = d.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            w.getDecorView().setPadding(dp(24), 0, dp(24), 0);
            w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        d.show();
        Lang.dialog(d);
    }

    /** A bottom sheet with a text field so the keyboard can be tried right here. */
    private void testDialog() {
        final android.app.Dialog d = new android.app.Dialog(this);
        d.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(18), dp(20), dp(20));
        box.setBackground(Ui.round(Ui.color(this, "km_surface", 0xFFFFFFFF), dp(28)));
        box.addView(Ui.text(this, "تست کیبورد", 18, Ui.color(this, "km_on_surface", 0xFF1B1D24), true));
        TextView hint = Ui.text(this, "هر چی دوست داری بنویس؛ پوسته، صدا و نوار هوشمند همین‌جا دیده می‌شن.", 13, variant, false);
        hint.setPadding(0, dp(6), 0, dp(12));
        box.addView(hint);
        final android.widget.EditText et = new android.widget.EditText(this);
        et.setHint("سلام داداش…");
        et.setMinLines(3);
        et.setGravity(Gravity.TOP | Gravity.START);
        et.setPadding(dp(14), dp(12), dp(14), dp(12));
        et.setBackground(Ui.round(Ui.alpha(0xFF2E4AA8, 0x14), dp(16)));
        box.addView(et, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        d.setContentView(box);
        android.view.Window w = d.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            w.setGravity(Gravity.TOP);
            w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            w.getDecorView().setPadding(dp(12), dp(48), dp(12), 0);
            w.setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE | android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
        }
        d.show();
        com.milad.klidboard.modern.Lang.dialog(d);
        et.requestFocus();
    }

}
