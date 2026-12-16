package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.format.DateUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** «درباره»: app hero, developer card with photo, self-update, changelog, privacy, licence (Mi Cloner style). */
public class AboutActivity extends Activity {
    private SharedPreferences sp;
    private TextView updValue;
    private Updater.Release found;
    private boolean checking;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        build();
    }

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    private void build() {
        LinearLayout col = Ios.page(this, "درباره", true);

        // hero
        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.VERTICAL);
        hero.setGravity(Gravity.CENTER_HORIZONTAL);
        hero.setPadding(dp(16), dp(22), dp(16), dp(20));
        hero.setBackground(Ui.round(Ios.card(this), dp(22)));
        ImageView ic = new ImageView(this);
        int icon = Ui.res(this, "icon", "drawable");
        if (icon != 0) ic.setImageResource(icon);
        hero.addView(ic, new LinearLayout.LayoutParams(dp(88), dp(88)));
        TextView name = Ui.text(this, Lang.en(this) ? "Klid Board" : "کلیدبورد", 26, Ios.accent(this), true);
        name.setPadding(0, dp(8), 0, 0);
        hero.addView(name);
        hero.addView(Ui.text(this, Lang.f("نسخه‌ی %s · %s", Updater.myVersion(this), String.valueOf(Updater.myCode(this))), 13, Ios.fg2(this), false));
        TextView body = Ui.text(this, "کیبورد فارسی با کلی شخصی‌سازی: پوسته، پس‌زمینه، پک آیکون، نوار هوشمند و اطلاعات سریع. بدون تبلیغ و بدون ردیاب. اینترنت فقط برای ترجمه (وقتی خودت بزنی) و بررسی نسخه‌ی تازه از گیت‌هاب استفاده می‌شه.", 13.5f, Ios.fg(this), false);
        body.setGravity(Gravity.CENTER);
        body.setLineSpacing(dp(3), 1f);
        body.setPadding(0, dp(12), 0, 0);
        hero.addView(body);
        LinearLayout.LayoutParams hl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hl.topMargin = dp(8);
        col.addView(hero, hl);

        // developer
        LinearLayout dev = Ios.section(col, "سازنده", null);
        LinearLayout me = new LinearLayout(this);
        me.setGravity(Gravity.CENTER_VERTICAL);
        me.setPadding(dp(16), dp(16), dp(16), dp(16));
        me.addView(avatar(this, 68));
        LinearLayout who = new LinearLayout(this);
        who.setOrientation(LinearLayout.VERTICAL);
        who.setPadding(dp(14), 0, dp(14), 0);
        who.addView(Ui.text(this, "Milad", 21, Ios.fg(this), true));
        who.addView(Ui.text(this, "سازنده‌ی کلیدبورد", 13, Ios.fg2(this), false));
        me.addView(who);
        dev.addView(me);
        link(dev, "km_s_code", Ios.GRAY, "GitHub", "github.com/Miladx79", "https://github.com/Miladx79");
        link(dev, "km_s_android", Ios.GREEN, "کد و نسخه‌ها", "github.com/Miladx79/KlidBoard", "https://github.com/Miladx79/KlidBoard");
        link(dev, "km_s_send", Ios.SKY, "Telegram", "@Miladz", "https://t.me/Miladz");

        // updates
        LinearLayout up = Ios.section(col, "به‌روزرسانی", "حداکثر دو بار در روز از گیت‌هاب نسخه‌ی تازه رو می‌پرسه. هیچ اطلاعاتی از تو یا چیزی که تایپ می‌کنی فرستاده نمی‌شه. فایل دانلودی فقط وقتی نصب می‌شه که امضاش با نسخه‌ی رسمی یکی باشه.");
        Ios.row(up, "km_s_update", Ios.BLUE, "بررسی خودکار", null,
                Ios.toggle(this, sp.getBoolean(Updater.P_AUTO, true), new CompoundButton.OnCheckedChangeListener() {
                    @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                        sp.edit().putBoolean(Updater.P_AUTO, on).apply();
                    }
                }), null);
        updValue = Ios.value(this, statusText());
        Ios.row(up, "km_s_system_update", Ios.TEAL, found != null ? Lang.f("نصب نسخه‌ی %s", found.version) : "همین حالا بررسی کن", null, updValue, new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (found != null) {
                    Updater.show(AboutActivity.this, found);
                    return;
                }
                runCheck();
            }
        });
        String skipped = sp.getString(Updater.P_SKIP, "");
        if (skipped.length() > 0) {
            Ios.row(up, "km_s_restore", Ios.ORANGE, Lang.f("دیگه %s رو رد نکن", String.valueOf(skipped)), null, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().remove(Updater.P_SKIP).remove(Updater.P_LATER).apply();
                    build();
                }
            });
        }
        link(up, "km_s_history", Ios.PURPLE, "همه‌ی نسخه‌ها", "github.com/Miladx79/KlidBoard/releases", Updater.RELEASES_PAGE);

        // privacy + licence
        LinearLayout pr = Ios.section(col, "حریم خصوصی", null);
        note(pr, "km_s_verified_user", Ios.GREEN, "هر چی تایپ می‌کنی روی گوشی خودت می‌مونه. «اطلاعات سریع» با کلید امن اندروید رمزنگاری می‌شه و توی پشتیبان نمی‌ره. فقط دو کار به اینترنت وصل می‌شن: ترجمه وقتی خودت دکمه‌اش رو بزنی، و بررسی نسخه‌ی تازه که می‌تونی خاموشش کنی.");
        LinearLayout li = Ios.section(col, "مجوز", null);
        note(li, "km_s_gavel", Ios.GRAY, "کلیدبورد © ۲۰۲۶ میلاد. آیکون‌ها از Material Symbols (Apache-2.0)، فونت وزیرمتن (SIL OFL 1.1) و ایموجی‌ها از Noto/Telegram با مجوز خودشون.");
    }

    private String statusText() {
        if (checking) return "در حال بررسی…";
        if (found != null) return "آماده‌ست";
        long last = sp.getLong(Updater.P_LAST, 0);
        if (last == 0) return "";
        return DateUtils.getRelativeTimeSpanString(last, System.currentTimeMillis(), DateUtils.MINUTE_IN_MILLIS).toString();
    }

    private void runCheck() {
        if (checking) return;
        checking = true;
        updValue.setText(statusText());
        Updater.check(this, new Updater.Result() {
            @Override public void done(Updater.Release rel, String error) {
                checking = false;
                if (isFinishing()) return;
                found = rel;
                if (rel != null) {
                    Updater.show(AboutActivity.this, rel);
                    build();
                } else if (error != null) updValue.setText(error);
                else updValue.setText("آخرین نسخه رو داری");
            }
        });
    }

    private void link(LinearLayout box, String icon, int color, String title, String sub, final String url) {
        ImageView out = new ImageView(this);
        out.setImageDrawable(Ui.tinted(this, "km_s_open_in_new", Ios.fg2(this)));
        out.setLayoutParams(new LinearLayout.LayoutParams(dp(18), dp(18)));
        Ios.row(box, icon, color, title, sub, out, new View.OnClickListener() {
            @Override public void onClick(View v) {
                Updater.openUrl(AboutActivity.this, url);
            }
        });
    }

    private void note(LinearLayout box, String icon, int color, String text) {
        LinearLayout r = new LinearLayout(this);
        r.setPadding(dp(16), dp(14), dp(16), dp(14));
        r.addView(Ui.squircleIcon(this, icon, color, 30));
        TextView t = Ui.text(this, text, 13.5f, Ios.fg(this), false);
        t.setLineSpacing(dp(3), 1f);
        t.setPadding(dp(12), 0, 0, 0);
        r.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        box.addView(r);
    }

    /** Round photo with a soft accent ring. */
    static View avatar(Context c, int sizeDp) {
        FrameLayout f = new FrameLayout(c);
        int s = Ui.dp(c, sizeDp), ring = Ui.dp(c, 2.5f);
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.OVAL);
        g.setColor(Ui.alpha(Ios.accent(c), 0x55));
        f.setBackground(g);
        f.setPadding(ring, ring, ring, ring);
        ImageView iv = new ImageView(c);
        iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
        int res = Ui.res(c, "km_about_avatar", "drawable");
        if (res != 0) {
            Bitmap bm = BitmapFactory.decodeResource(c.getResources(), res);
            iv.setImageBitmap(bm);
        }
        iv.setClipToOutline(true);
        GradientDrawable o = new GradientDrawable();
        o.setShape(GradientDrawable.OVAL);
        o.setColor(0xFFFFFFFF);
        iv.setBackground(o);
        f.addView(iv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        f.setLayoutParams(new LinearLayout.LayoutParams(s, s));
        return f;
    }
}
