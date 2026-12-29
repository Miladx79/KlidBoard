package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/**
 * 3.26: Settings UI for per-app keyboard profiles (e.g. Telegram, Termux, Banking apps).
 */
public class AppProfilesActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private void build() {
        final Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("پروفایل هر برنامه"), true, "km_s_apps", Ios.PURPLE);

        LinearLayout addSec = Ios.section(col, Lang.t("افزودن یا ویرایش پروفایل"),
                Lang.t("مثال نام بسته: org.telegram.messenger یا com.termux"));
        final EditText pkgEd = new EditText(this);
        pkgEd.setHint("com.example.app");
        pkgEd.setTextSize(13.5f);
        pkgEd.setTextColor(pal.onSurface);
        pkgEd.setHintTextColor(pal.onSurfaceVariant);
        pkgEd.setPadding(dp(12), dp(8), dp(12), dp(8));
        pkgEd.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.setMargins(dp(14), dp(8), dp(14), dp(6));
        addSec.addView(pkgEd, plp);

        final String[] pickedLang = {""};
        final String[] pickedMode = {""};
        final boolean[] incog = {false};
        final boolean[] noClip = {false};

        final LinearLayout langRow = chipRow(addSec, Lang.t("زبان:"), new String[]{"", "fa", "en"},
                new String[]{Lang.t("پیش‌فرض"), Lang.t("فارسی"), "English"}, pickedLang, pal);
        final LinearLayout modeRow = chipRow(addSec, Lang.t("حالت:"), new String[]{"", "normal", "split", "float"},
                new String[]{Lang.t("پیش‌فرض"), Lang.t("عادی"), Lang.t("دو‌تکه"), Lang.t("شناور")}, pickedMode, pal);
        android.widget.Switch incSw = Ios.toggle(this, false, new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean on) { incog[0] = on; }
        });
        Ios.bindRowToSwitch(Ios.row(addSec, "km_s_visibility_off", Ios.INDIGO, Lang.t("همیشه ناشناس در این برنامه"), null, incSw, null), incSw);
        android.widget.Switch ncSw = Ios.toggle(this, false, new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean on) { noClip[0] = on; }
        });
        Ios.bindRowToSwitch(Ios.row(addSec, "km_s_content_paste_off", Ios.RED, Lang.t("ذخیره‌نکردن کلیپ‌بورد در این برنامه"), null, ncSw, null), ncSw);

        TextView save = Ui.text(this, Lang.t("ذخیره پروفایل"), 13.5f, pal.onPrimary, true);
        save.setGravity(Gravity.CENTER);
        save.setPadding(dp(14), dp(10), dp(14), dp(10));
        save.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        save.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String pkg = pkgEd.getText().toString().trim();
                if (pkg.isEmpty() || !pkg.contains(".")) {
                    Toast.makeText(AppProfilesActivity.this, Lang.t("نام بسته معتبر وارد کن (مثل com.termux)"), Toast.LENGTH_SHORT).show();
                    return;
                }
                AppProfiles.Profile p = new AppProfiles.Profile();
                p.pkg = pkg;
                p.lang = pickedLang[0];
                p.mode = pickedMode[0];
                p.incognito = incog[0];
                p.noClip = noClip[0];
                AppProfiles.put(AppProfilesActivity.this, p);
                Toast.makeText(AppProfilesActivity.this, Lang.t("ذخیره شد"), Toast.LENGTH_SHORT).show();
                build();
            }
        });
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.setMargins(dp(14), dp(6), dp(14), dp(12));
        addSec.addView(save, slp);

        LinearLayout listSec = Ios.section(col, Lang.t("پروفایل‌های ثبت‌شده"), null);
        List<AppProfiles.Profile> all = AppProfiles.list(this);
        if (all.isEmpty()) {
            TextView em = Ui.text(this, Lang.t("هنوز پروفایلی اضافه نشده است."), 13, pal.onSurfaceVariant, false);
            em.setGravity(Gravity.CENTER);
            em.setPadding(dp(14), dp(16), dp(14), dp(16));
            listSec.addView(em);
        } else {
            for (final AppProfiles.Profile p : all) {
                LinearLayout row = new LinearLayout(this);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(dp(14), dp(10), dp(14), dp(10));
                LinearLayout info = new LinearLayout(this);
                info.setOrientation(LinearLayout.VERTICAL);
                info.addView(Ui.text(this, p.pkg, 14, pal.onSurface, true));
                String sub = (p.lang.isEmpty() ? "" : p.lang + " · ")
                        + (p.mode.isEmpty() ? "" : p.mode + " · ")
                        + (p.incognito ? Lang.t("ناشناس") + " · " : "")
                        + (p.noClip ? Lang.t("بدون کلیپ‌بورد") : "");
                if (sub.endsWith(" · ")) sub = sub.substring(0, sub.length() - 3);
                info.addView(Ui.text(this, sub.isEmpty() ? Lang.t("پیش‌فرض") : sub, 12, pal.onSurfaceVariant, false));
                row.addView(info, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                TextView del = Ui.text(this, "✕", 15, 0xFFD93025, true);
                del.setPadding(dp(10), dp(4), dp(6), dp(4));
                del.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        AppProfiles.remove(AppProfilesActivity.this, p.pkg);
                        build();
                    }
                });
                row.addView(del);
                listSec.addView(row);
            }
        }
    }

    private LinearLayout chipRow(LinearLayout parent, String label, final String[] vals, final String[] names, final String[] holder, final Palette pal) {
        final LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(14), dp(4), dp(14), dp(4));
        row.addView(Ui.text(this, label, 12.5f, pal.onSurfaceVariant, true));
        final TextView[] btns = new TextView[vals.length];
        for (int i = 0; i < vals.length; i++) {
            final int fi = i;
            TextView tv = Ui.text(this, names[i], 12, pal.onSurface, true);
            tv.setPadding(dp(10), dp(5), dp(10), dp(5));
            tv.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    holder[0] = vals[fi];
                    for (int j = 0; j < btns.length; j++) {
                        boolean a = j == fi;
                        btns[j].setTextColor(a ? pal.onPrimary : pal.onSurface);
                        btns[j].setBackground(Ui.round(a ? pal.primary : pal.surfaceVariant, dp(10)));
                    }
                }
            });
            btns[i] = tv;
            boolean a = i == 0;
            tv.setTextColor(a ? pal.onPrimary : pal.onSurface);
            tv.setBackground(Ui.round(a ? pal.primary : pal.surfaceVariant, dp(10)));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(dp(4), 0, dp(4), 0);
            row.addView(tv, lp);
        }
        parent.addView(row);
        return row;
    }
}
