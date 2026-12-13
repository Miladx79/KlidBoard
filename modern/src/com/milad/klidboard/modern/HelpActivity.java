package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;

/** 3.11: the in-app guide (replaces the old 2015 tutorial screenshots). */
public class HelpActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout col = Ios.page(this, Lang.t("راهنما"), true);
        LinearLayout s = Ios.section(col, Lang.t("شروع"), null);
        row(s, "km_s_keyboard", Ios.BLUE, "فعال کردن کیبورد", "از صفحه‌ی اول برنامه دو مرحله رو بزن: فعال‌سازی و انتخاب Klid Board به‌عنوان کیبورد.");
        row(s, "km_s_settings", Ios.GRAY, "تنظیمات از روی کیبورد", "چرخ‌دنده‌ی بالای منوی ابزار، یا نگه داشتن دکمه‌ی کاما، تنظیمات رو باز می‌کنه.");
        s = Ios.section(col, Lang.t("تایپ"), null);
        row(s, "km_s_space_bar", Ios.TEAL, "نیم‌فاصله", "Shift + فاصله یه نیم‌فاصله می‌زنه.");
        row(s, "km_s_swipe", Ios.PURPLE, "حرکت مکان‌نما", "انگشتت رو روی دکمه‌ی فاصله بکش تا مکان‌نما جابه‌جا بشه.");
        row(s, "km_s_swipe_left", Ios.PINK, "پاک کردن سریع", "از روی دکمه‌ی پاک‌کردن به چپ بکش تا کلمه‌ها با هم پاک بشن.");
        row(s, "km_s_superscript", Ios.ORANGE, "اعراب و علامت‌ها", "دکمه‌ها رو نگه دار تا اعراب، عددها و نشانه‌های اضافه بیان.");
        s = Ios.section(col, Lang.t("نوار هوشمند"), null);
        row(s, "km_s_emoji_emotions", Ios.ORANGE, "شکلک و جستجوی شکلک", "🔍 توی صفحه‌ی شکلک، شکلک رو با اسم فارسی یا انگلیسی پیدا می‌کنه.");
        row(s, "km_s_history", Ios.TEAL, "کلیپ‌بورد", "متن‌های کپی‌شده می‌مونن؛ چند ثانیه بعد از کپی یه دکمه‌ی چسباندن سریع هم میاد.");
        row(s, "km_s_badge", Ios.BLUE, "اطلاعات سریع", "ایمیل، رمز، کارت، شبا، کد ملی و… رو یه بار ذخیره کن، با یه لمس تایپ می‌شن.");
        row(s, "km_s_dashboard_customize", Ios.PURPLE, "چیدمان نوار", "از تنظیمات ← نوار هوشمند دکمه‌ها رو جابه‌جا، خاموش یا روشن کن.");
        s = Ios.section(col, Lang.t("ابزارها"), null);
        row(s, "km_s_translate", Ios.BLUE, "ترجمه", "متن رو بنویس، ترجمه‌ش همون‌جا بالای کیبورد میاد.");
        row(s, "km_s_auto_awesome", Ios.PINK, "متن فانتزی و زیباسازی", "حروف انگلیسی رو به ده‌ها سبک خاص تبدیل کن.");
        row(s, "km_s_calendar_month", Ios.TEAL, "تاریخ", "تاریخ امروز به شمسی، میلادی یا قمری.");
        row(s, "km_s_visibility_off", Ios.GRAY, "حالت ناشناس", "وقتی روشنه هیچ کلمه، شکلک یا کلیپی ذخیره نمی‌شه.");
        s = Ios.section(col, Lang.t("امنیت"), null);
        row(s, "km_s_lock", Ios.PINK, "قفل و امنیت", "پین، رمز، الگو یا اثر انگشت برای کل برنامه یا هر دسته‌ی اطلاعات سریع.");
        row(s, "km_s_backup", Ios.BLUE, "پشتیبان", "از تنظیمات ← پشتیبان، همه‌ی تنظیمات و متن‌ها رو ذخیره یا برگردون.");
    }

    private void row(LinearLayout box, String icon, int color, String title, String sub) {
        Ios.row(box, icon, color, Lang.t(title), Lang.t(sub), null, null);
    }
}
