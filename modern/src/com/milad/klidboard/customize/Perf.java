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

    private void build() {
        variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        LinearLayout root = Ios.page(this, "تنظیمات", false);
        root.addView(hero());

        LinearLayout g = Ios.section(root, null, null);
        final boolean en = Lang.en(this);
        TextView lv = Lang.keep(Ios.value(this, en ? "English" : "فارسی"));
        Ios.row(g, "km_s_translate", Ios.PURPLE, en ? "App language" : "زبان برنامه / App language", null, lv, new View.OnClickListener() {
            @Override public void onClick(View v) { langDialog(); }
        });

        g = Ios.section(root, null, null);
        row(g, "km_s_palette", Ios.BLUE, "پوسته‌ها", cls("com.milad.klidboard.modern.ThemePicker"));
        row(g, "km_s_wallpaper", Ios.TEAL, "پس‌زمینه", cls("com.milad.klidboard.modern.BgStudio"));
        row(g, "km_s_keyboard", Ios.ORANGE, "ظاهر کیبورد", PrefPage.open(this, "look"));

        g = Ios.section(root, null, null);
        row(g, "km_s_badge", Ios.SKY, "اطلاعات سریع", cls("com.milad.klidboard.modern.QuickFillActivity"));
        row(g, "km_s_lock", Ios.RED, "قفل و امنیت", cls("com.milad.klidboard.modern.LockSettings"));
        row(g, "km_s_toolbar", Ios.INDIGO, "نوار هوشمند", PrefPage.open(this, "bar"));
        row(g, "km_s_swipe", Ios.GREEN, "تایپ و سوییپ", PrefPage.open(this, "typing"));
        row(g, "km_s_volume_up", Ios.RED, "صدا و لرزش", PrefPage.open(this, "hw"));
        row(g, "km_s_auto_awesome", Ios.ORANGE, "امکانات تازه", PrefPage.open(this, "new"));

        g = Ios.section(root, null, null);
        row(g, "km_s_backup", Ios.TEAL, "پشتیبان‌گیری", PrefPage.open(this, "backup"));
        row(g, "km_s_help", Ios.BLUE, "راهنما", cls("com.milad.klidboard.activities.Quick"));
        row(g, "km_s_info", Ios.GRAY, "درباره و به‌روزرسانی", cls("com.milad.klidboard.modern.AboutActivity"));

        TextView foot = Ui.text(this, "Klid Board · Milad", 12, variant, false);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, dp(20), 0, 0);
        root.addView(foot);
    }

    private void row(LinearLayout g, String icon, int color, String title, final Intent i) {
        Ios.row(g, icon, color, title, null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                go(i);
            }
        });
    }

    private Intent cls(String name) {
        return new Intent().setClassName(this, name);
    }

    private Intent page(String xml, String title) {
        return new Intent().setClassName(this, "com.milad.klidboard.modern.PrefPage").putExtra("xml", xml).putExtra("title", title);
    }

    private void go(Intent i) {
        try {
            startActivity(i);
        } catch (Throwable ignored) {
        }
    }

    private static int heroSafe(int c) {
        for (int i = 0; i <= 20; i++) {
            int d = com.milad.klidboard.modern.Contrast.mix(c, 0xFF000000, i / 20f);
            if (com.milad.klidboard.modern.Contrast.ratio(0xFFFFFFFF, com.milad.klidboard.modern.Contrast.over(0x33FFFFFF, d)) >= 4.6) return d;
        }
        return 0xFF000000;
    }

    private View hero() {
        LinearLayout h = new LinearLayout(this);
        h.setOrientation(LinearLayout.VERTICAL);
        h.setPadding(dp(20), dp(20), dp(20), dp(18));
        // white text on the 20% glass pills must reach 4.5:1 over every stop of the gradient
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{heroSafe(0xFF2E4AA8), heroSafe(0xFF1F7FA6), heroSafe(0xFF14A39A)});
        g.setCornerRadius(dp(32));
        h.setBackground(g);
        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        ImageView logo = new ImageView(this);
        logo.setImageDrawable(getApplicationInfo().loadIcon(getPackageManager()));
        top.addView(logo, new LinearLayout.LayoutParams(dp(56), dp(56)));
        LinearLayout t = new LinearLayout(this);
        t.setOrientation(LinearLayout.VERTICAL);
        t.setPadding(dp(14), 0, 0, 0);
        t.addView(Ui.text(this, "Klid Board", 24, 0xFFFFFFFF, true));
        top.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        h.addView(top);

        boolean on = enabled(), def = isDefault();
        TextView status = Ui.text(this, on && def ? "✓  فعال و آماده" : (on ? "فعاله، ولی کیبورد پیش‌فرض نیست — بزن تا انتخابش کنی" : "هنوز فعال نشده — بزن تا فعالش کنی"), 13.5f, 0xFFFFFFFF, true);
        status.setPadding(dp(14), dp(10), dp(14), dp(10));
        status.setBackground(Ui.ripple(Ui.round(0x33FFFFFF, dp(20)), 0x44FFFFFF));
        final boolean fOn = on;
        status.setOnClickListener(new View.OnClickListener() {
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
        LinearLayout chips = new LinearLayout(this);
        chips.setGravity(Gravity.CENTER_VERTICAL);
        status.setGravity(Gravity.CENTER);
        status.setSingleLine(true);
        status.setEllipsize(android.text.TextUtils.TruncateAt.END);
        if (on) {
            // two equal glass pills that fill the card's width
            chips.addView(status, new LinearLayout.LayoutParams(0, dp(44), 1f));
            TextView test = Ui.text(this, "⌨  تست کیبورد", 13.5f, 0xFFFFFFFF, true);
            test.setGravity(Gravity.CENTER);
            test.setSingleLine(true);
            test.setBackground(Ui.ripple(Ui.round(0x33FFFFFF, dp(20)), 0x44FFFFFF));
            test.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { testDialog(); }
            });
            LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(0, dp(44), 1f);
            tl.setMarginStart(dp(10));
            chips.addView(test, tl);
        } else {
            chips.addView(status, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(14);
        h.addView(chips, lp);
        return h;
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
