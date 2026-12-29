package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.Locale;

/**
 * 3.26: Global Settings Search with Persian + English synonym matching (inspired by SwiftFloris).
 */
public class SettingsSearchActivity extends Activity {
    private static final String[][] INDEX = {
            {"ظاهر و تم", "theme look color dark nothing liquid glass تم پوسته رنگ تاریک ناتینگ شیشه‌ای", "nx:look"},
            {"تم دلخواه", "custom color gradient background pattern عکس پس‌زمینه گرادیان", "nx:custom"},
            {"اندازه‌ها", "size height gap radius split float ارتفاع فاصله اندازه دو‌تکه شناور", "nx:size"},
            {"دکمه‌ها و کلیدها", "keys font label bottom row دکمه کلید فونت ردیف", "nx:keys"},
            {"نوار بالا", "toolbar bar actions strip نوار ابزار بالا", "nx:bar"},
            {"تایپ و هوش مصنوعی", "typing glide swipe autopilot autocorrect bigram سوایپ تایپ تصحیح خودکار پیش‌بینی", "nx:typing"},
            {"صدا و لرزش", "sound vibrate haptic ویبره لرزش صدا", "nx:sound"},
            {"امکانات و پنل‌ها", "features panels ocr sticker gif e2ee otp امکانات استیکر گیف رمزنگاری", "nx:features"},
            {"واژه‌نامه و فیلتر کلمات", "dictionary learned words profanity filter blocklist واژه‌نامه دیکشنری کلمات رکیک", "cls:DictActivity"},
            {"پروفایل هر برنامه", "per app profile telegram termux پروفایل برنامه اپ", "cls:AppProfilesActivity"},
            {"تست سرعت و گزارش تایپ", "typing test speed wpm accuracy error تست سرعت خطا", "cls:TypingTestActivity"},
            {"اشتراک و ورود تم", "share export import theme json klidtheme اشتراک فایل تم", "cls:ThemeShareActivity"},
            {"پشتیبان رمزگذاری‌شده", "backup restore encrypt aes password بکاپ پشتیبان بازیابی رمزنگاری", "cls:CryptoBackupActivity"},
            {"اسکن متن از تصویر (OCR)", "ocr scan text camera image اسکن عکس دوربین متن", "cls:OcrActivity"},
            {"تایید هویت (Authenticator)", "totp 2fa authenticator code احراز تایید هویت", "cls:AuthActivity"},
            {"اطلاعات سریع", "quick fill card bank address اطلاعات سریع کارت بانکی آدرس", "cls:QuickFillActivity"},
            {"میان‌برهای متنی", "shortcut macro expansion میان‌بر ماکرو", "cls:ShortcutsActivity"},
            {"متن‌های آماده", "saved texts snippet متن آماده", "cls:SavedTextsActivity"},
            {"قفل و امنیت", "lock biometric pin privacy قفل امنیت اثر انگشت حریم خصوصی", "cls:LockSettings"},
            {"گفتار به متن آفلاین", "voice asr whisper dictate صدا دیکته گفتار آفلاین", "cls:AsrActivity"}
    };

    private LinearLayout results;
    private String query = "";

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("جستجو در تنظیمات"), true, "km_nx_search", Ios.BLUE);

        LinearLayout box = Ios.section(col, null, null);
        EditText ed = new EditText(this);
        ed.setHint(Lang.t("جستجو (مثلاً: سوایپ، تم، کلیپ‌بورد، بکاپ، OCR)…"));
        ed.setTextSize(14);
        ed.setTextColor(pal.onSurface);
        ed.setHintTextColor(pal.onSurfaceVariant);
        ed.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        ed.setPadding(dp(14), dp(10), dp(14), dp(10));
        ed.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                query = s == null ? "" : s.toString().trim().toLowerCase(Locale.ROOT);
                fill();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(12), dp(10), dp(12), dp(10));
        box.addView(ed, lp);

        results = Ios.section(col, Lang.t("بخش‌ها"), null);
        fill();
    }

    private void fill() {
        Palette pal = Palette.get(this);
        results.removeAllViews();
        int shown = 0;
        for (final String[] it : INDEX) {
            String hay = (it[0] + " " + it[1]).toLowerCase(Locale.ROOT);
            if (!query.isEmpty() && !hay.contains(query)) continue;
            shown++;
            TextView tv = Ui.text(this, Lang.t(it[0]), 14.5f, pal.onSurface, false);
            tv.setGravity(Gravity.CENTER_VERTICAL);
            tv.setPadding(dp(16), dp(13), dp(16), dp(13));
            tv.setBackground(Ui.ripple(null, pal.ripple));
            tv.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    launch(it[2]);
                }
            });
            results.addView(tv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        if (shown == 0) {
            TextView e = Ui.text(this, Lang.t("موردی پیدا نشد"), 13.5f, pal.onSurfaceVariant, false);
            e.setGravity(Gravity.CENTER);
            e.setPadding(dp(16), dp(20), dp(16), dp(20));
            results.addView(e);
        }
    }

    private void launch(String target) {
        try {
            if (target.startsWith("nx:")) {
                startActivity(new Intent(this, NxActivity.class).putExtra("page", target.substring(3)));
            } else if (target.startsWith("cls:")) {
                Class<?> cls = Class.forName("com.milad.klidboard.modern." + target.substring(4));
                startActivity(new Intent(this, cls));
            }
        } catch (Throwable ignored) {}
    }
}
