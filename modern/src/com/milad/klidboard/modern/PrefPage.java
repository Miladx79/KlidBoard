package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

/** One settings page, Telegram-iOS style (grouped rounded sections, coloured squircle icons). */
public class PrefPage extends Activity {
    private SharedPreferences sp;
    private String page;

    public static Intent open(Context c, String page) {
        // 3.23: the keyboard's own settings live in the new pages; these old pages only set the old keyboard
        String nx = "look".equals(page) ? "keys" : "bar".equals(page) ? "bar" : "typing".equals(page) ? "typing" : "hw".equals(page) ? "sound" : "new".equals(page) ? "features" : null;
        if (nx != null) return new Intent(c, NxActivity.class).putExtra("page", nx);
        return new Intent(c, PrefPage.class).putExtra("page", page);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        page = getIntent().getStringExtra("page");
        if (page == null) {
            String xml = getIntent().getStringExtra("xml");
            page = xml == null ? "look" : xml.replace("perf_", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        build();
    }

    private Intent cls(String name) {
        return new Intent().setClassName(this, name);
    }

    private void build() {
        if ("look".equals(page)) look();
        else if ("bar".equals(page)) bar();
        else if ("typing".equals(page)) typing();
        else if ("hw".equals(page)) hw();
        else if ("new".equals(page)) news();
        else if ("backup".equals(page)) backup();
        else if ("privacy".equals(page)) privacy();
        else look();
    }

    // ------------------------------------------------------------------ pages (3.12: one page per home category)
    static final String M = "com.milad.klidboard.modern.";

    private void look() {
        LinearLayout col = Ios.page(this, Lang.t("ظاهر"), true, "km_s_palette", Ios.PURPLE);
        LinearLayout g = Ios.section(col, "پوسته و پس‌زمینه", null);
        link(g, "km_s_palette", Ios.PURPLE, "پوسته‌ها", "چرمی، چوبی، جین، نئون، پاستیلی و کلاسیک", cls(M + "ThemePicker"));
        link(g, "km_s_wallpaper", Ios.TEAL, "پس‌زمینه", "عکس از گالری، رنگ یا گرادیان دلخواه", cls(M + "BgStudio"));
        g = Ios.section(col, "کلیدها", null);
        link(g, "km_s_format_size", Ios.ORANGE, "اندازه و فاصله", "ارتفاع کیبورد و فاصله‌ی کلیدها", cls(M + "SizeActivity"));
        link(g, "km_s_text_fields", Ios.PURPLE, "فونت و متن کلیدها", null, cls(M + "KeysActivity"));
        list(g, "km_s_smart_button", Ios.PINK, "شکل کلیدها", "km_key_style", "km_keystyle", "km_keystyleval", "classic", null);
        link(g, "km_s_space_bar", Ios.BLUE, "ردیف آخر کیبورد", "پهنا و جای نماد، زبان، فاصله، نقطه و اینتر", cls(M + "BottomRowActivity"));
        list(g, "km_s_grid_view", Ios.INDIGO, "چیدمان حروف", "order", "ordertype", "ordertypeval", "1", "km_lo_order_");
        list(g, "km_s_space_bar", Ios.SKY, "ردیف پایین و تعویض زبان", "downrow", "downrow", "downrowval", "1", "km_lo_downrow_");
        g = Ios.section(col, "نمایش", null);
        sw(g, "km_s_visibility", Ios.GREEN, "پیش‌نمایش کلید هنگام تایپ", null, "preview", false);
        sw(g, "km_s_pin", Ios.BLUE, "ردیف اعداد", null, "hidenumber", true);
        sw(g, "km_s_superscript", Ios.INDIGO, "اعداد روی ردیف بالای حروف", "وقتی ردیف اعداد خاموشه؛ نگه داشتن کلید عددش رو می‌نویسه", "km_num_hints", true);
        sw(g, "km_s_translate", Ios.TEAL, "اعداد لاتین در فارسی", null, "latinnum", false);
        sw(g, "km_s_superscript", Ios.ORANGE, "نمایش حرف دوم کلیدها", null, "mshows", true);
        sw(g, "km_s_alternate_email", Ios.PURPLE, "کلید @ و .com در ایمیل و آدرس وب", null, "mdomain", true);
        sw(g, "km_s_mood", Ios.PINK, "شکلک‌های پیش‌فرض گوشی", "روی بعضی گوشی‌ها ممکنه نمایش داده نشن", "defEmoji", false);
        g = Ios.section(col, "برنامه", null);
        String m = Glass.mode(this);
        String ml = "dark".equals(m) ? "تیره" : "light".equals(m) ? "روشن" : "مثل گوشی";
        Ios.row(g, "km_s_dark_mode", Ios.INDIGO, Lang.t("حالت شب برنامه"), null, Lang.keep(Ios.value(this, Lang.t(ml))), new View.OnClickListener() {
            @Override public void onClick(View v) {
                final String[] keys = {"system", "light", "dark"};
                String[] names = {Lang.t("مثل گوشی"), Lang.t("روشن"), Lang.t("تیره")};
                int cur = java.util.Arrays.asList(keys).indexOf(Glass.mode(PrefPage.this));
                Ui.show(new android.app.AlertDialog.Builder(PrefPage.this).setTitle(Lang.t("حالت شب برنامه"))
                        .setSingleChoiceItems(names, Math.max(0, cur), new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int w) {
                                d.dismiss();
                                Glass.setMode(PrefPage.this, keys[w]);
                            }
                        }));
            }
        }).setTag("km_row_mode");
        final boolean en = Lang.en(this);
        Ios.row(g, "km_s_translate", Ios.PURPLE, en ? "App language" : "زبان برنامه / App language", null, Lang.keep(Ios.value(this, en ? "English" : "فارسی")), new View.OnClickListener() {
            @Override public void onClick(View v) {
                Ui.show(new android.app.AlertDialog.Builder(PrefPage.this).setTitle("زبان برنامه / App language")
                        .setSingleChoiceItems(new String[]{"فارسی", "English"}, en ? 1 : 0, new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int w) {
                                d.dismiss();
                                String nl = w == 1 ? "en" : "fa";
                                if (!nl.equals(Lang.get(PrefPage.this))) {
                                    Lang.set(PrefPage.this, nl);
                                    recreate();
                                }
                            }
                        }));
            }
        });
    }

    private void bar() {
        LinearLayout col = Ios.page(this, Lang.t("نوار هوشمند"), true, "km_s_toolbar", Ios.AMBER);
        LinearLayout g = Ios.section(col, null, "نوار بالای کیبورد: کلمات پیشنهادی و دکمه‌های سریع.");
        sw(g, "km_s_toolbar", Ios.AMBER, "نوار هوشمند", null, "sbarenable", true);
        sw(g, "km_s_format_paint", Ios.TEAL, "پس‌زمینه‌ی نوار هم‌رنگ کیبورد", null, "sbarkbtheme", true);
        sw(g, "km_s_auto_awesome", Ios.ORANGE, "تکمیل خودکار با فاصله", null, "sbarautocomp", false);
        g = Ios.section(col, "شخصی‌سازی", null);
        link(g, "km_s_drag_handle", Ios.PURPLE, "دکمه‌ها و ترتیب", "کدوم دکمه‌ها باشن و به چه ترتیبی", cls(M + "BarOrderActivity"));
        link(g, "km_s_brush", Ios.PINK, "پک و رنگ آیکون‌ها", IconPack.name(this) + " · " + Lang.t(IconPack.colorName(this)), cls(M + "IconPackPicker"));
        g = Ios.section(col, null, null);
        link(g, "km_s_delete_forever", Ios.RED, "پاک کردن کلمات یادگرفته", null, cls("com.milad.klidboard.database.WordDBDelete"));
    }

    private void typing() {
        LinearLayout col = Ios.page(this, Lang.t("تایپ و حرکات"), true, "km_s_swipe", Ios.GREEN);
        LinearLayout g = Ios.section(col, "تایپ", null);
        sw(g, "km_s_touch_app", Ios.PINK, "کلیدهای دو ضربه‌ای", "دو ضربه = حرف دوم کلید", "twotap", true);
        list(g, "km_s_timer", Ios.GRAY, "سرعت دو ضربه", "time", "time", "timeval", "300", null);
        sw(g, "km_s_match_case", Ios.BLUE, "حرف بزرگ اول کلمه", null, "mcapsing", true);
        sw(g, "km_s_shuffle", Ios.ORANGE, "تایپ مختلط انگلیسی", null, "mcapsr", false);
        sw(g, "km_s_keyboard_return", Ios.TEAL, "برگشت خودکار از صفحه‌ی نمادها", null, "mssym", true);
        sw(g, "km_s_space_bar", Ios.BLUE, "نیم‌فاصله با شیفت + فاصله", null, "km_zwnj_shift", true);
        list(g, "km_s_translate", Ios.SKY, "زبان پیش‌فرض", "langset", "langset", "langsetval", "3", null);
        g = Ios.section(col, "صدا", null);
        link(g, "km_s_mic", Ios.TEAL, "گفتار به متن آفلاین", "تایپ صوتی بدون اینترنت، مثل تلگرام؛ و تبدیل ویس به متن", cls(M + "AsrActivity"));
        g = Ios.section(col, "متن", null);
        link(g, "km_s_bolt", Ios.PINK, "میان‌برهای متنی", "کلمه‌ی کوتاه بنویس، جمله‌ی کامل بالای کیبورد پیشنهاد می‌شه", cls(M + "ShortcutsActivity"));
        link(g, "km_s_keyboard", Ios.INDIGO, "کلیدهای دلخواه", null, cls("com.milad.klidboard.customize.CustomKeys"));
        g = Ios.section(col, "حرکت روی کیبورد", "با کشیدن انگشت روی کیبورد به هر سمت، کاری که انتخاب کردی انجام می‌شه.");
        list(g, "km_s_swipe_up", Ios.BLUE, "کشیدن به بالا", "swipup", "swips", "swipsval", "1", null);
        list(g, "km_s_swipe_down", Ios.TEAL, "کشیدن به پایین", "swipdown", "swips", "swipsval", "1", null);
        list(g, "km_s_swipe_left", Ios.ORANGE, "کشیدن به چپ", "swipleft", "swips", "swipsval", "1", null);
        list(g, "km_s_swipe_right", Ios.PURPLE, "کشیدن به راست", "swipright", "swips", "swipsval", "1", null);
        sw(g, "km_s_backspace", Ios.RED, "حذف کلمه‌ای با کشیدن پاک‌کن", null, "km_swipe_delete", true);
        sw(g, "km_s_arrow_range", Ios.TEAL, "جابه‌جایی مکان‌نما با کشیدن فاصله", null, "km_space_cursor", false);
    }

    private void privacy() {
        LinearLayout col = Ios.page(this, Lang.t("قفل و حریم خصوصی"), true, "km_s_shield", Ios.BLUE);
        LinearLayout g = Ios.section(col, null, null);
        link(g, "km_s_lock", Ios.BLUE, "قفل برنامه و اطلاعات سریع", "پین، رمز، الگو یا اثر انگشت", cls(M + "LockSettings"));
        g = Ios.section(col, "حالت ناشناس", null);
        sw(g, "km_s_visibility_off", Ios.GRAY, "حالت ناشناس خودکار", "تو فیلدهای رمز و تب ناشناس چیزی یاد گرفته نمی‌شه", "km_incognito", true);
        g = Ios.section(col, "کلیپ‌بورد", null);
        sw(g, "km_s_content_paste", Ios.GREEN, "پیشنهاد چسباندن متن کپی‌شده", "تا یه دقیقه بعد از کپی، متن (و لینک، شماره یا کد داخلش) بالای کیبورد میاد", "km_clip_chip", true);
    }

    private void hw() {
        LinearLayout col = Ios.page(this, Lang.t("صدا و لرزش"), true, "km_s_volume_up", Ios.ORANGE);
        LinearLayout g = Ios.section(col, null, null);
        sw(g, "km_s_volume_up", Ios.BLUE, "صدای کلید", null, "sound", false);
        link(g, "km_s_vibration", Ios.PURPLE, "شدت لرزش", null, cls("com.milad.klidboard.modern.VibrateActivity"));
        sw(g, "km_s_volume_up", Ios.TEAL, "صدا حتی وقتی گوشی بی‌صداست", "با صدای رسانه‌ی گوشی پخش می‌شه", KeySound.SILENT, true);
        g = Ios.section(col, "مدل صدا", "روی هر مدل بزن تا بشنوی‌ش؛ صدای کلید خودش روشن می‌شه. اگه چیزی نشنیدی صدای رسانه‌ی گوشی رو زیاد کن.");
        String curPack = KeySound.pack(this);
        final ImageView[] checks = new ImageView[KeySound.PACKS.length];
        for (int i = 0; i < KeySound.PACKS.length; i++) {
            final String pk = KeySound.PACKS[i];
            final int idx = i;
            ImageView ck = new ImageView(this);
            checks[i] = ck;
            ck.setImageDrawable(pk.equals(curPack) ? Ui.tinted(this, "km_s_check", Ios.accent(this)) : null);
            ck.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 24), Ui.dp(this, 24)));
            Ios.row(g, null, 0, KeySound.NAMES[i], null, ck, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    // 3.16: choosing a sound turns key sounds on (it was easy to pick one and hear nothing)
                    sp.edit().putString(KeySound.PREF, pk).putBoolean("sound", true).apply();
                    KeySound.play(PrefPage.this, 5);
                    // 3.20: update the ticks in place – rebuilding the page jumped back to the top of the list
                    for (int k = 0; k < checks.length; k++)
                        checks[k].setImageDrawable(k == idx ? Ui.tinted(PrefPage.this, "km_s_check", Ios.accent(PrefPage.this)) : null);
                    Switch snd = (Switch) getWindow().getDecorView().findViewWithTag("sw:sound");
                    if (snd != null && !snd.isChecked()) snd.setChecked(true);
                }
            });
        }
        g = Ios.section(col, "بلندی صدا", null);
        android.widget.SeekBar sb = new android.widget.SeekBar(this);
        sb.setMax(100);
        sb.setProgress(sp.getInt(KeySound.VOL, 60));
        sb.setPadding(Ui.dp(this, 20), Ui.dp(this, 18), Ui.dp(this, 20), Ui.dp(this, 18));
        sb.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(android.widget.SeekBar s, int p, boolean u) {}
            @Override public void onStartTrackingTouch(android.widget.SeekBar s) {}
            @Override public void onStopTrackingTouch(android.widget.SeekBar s) {
                sp.edit().putInt(KeySound.VOL, s.getProgress()).apply();
                KeySound.play(PrefPage.this, 5);
            }
        });
        g.addView(sb);
        g = Ios.section(col, "حرکت و لمس", null);
        sw(g, "km_s_unfold_more", Ios.TEAL, "جابه‌جایی مکان‌نما با دکمه‌ی صدا", null, "volumecontrol", true);
        sw(g, "km_s_gesture", Ios.ORANGE, "مالتی‌تاچ", null, "multitouch", false);
        sw(g, "km_s_timelapse", Ios.GRAY, "جلوگیری از تایپ حروف نزدیک", null, "movedelay", true);
    }

    private void news() {
        LinearLayout col = Ios.page(this, Lang.t("امکانات کیبورد"), true, "km_s_auto_awesome", 0xFF14B8A6);
        LinearLayout g = Ios.section(col, null, null);
        link(g, "km_s_badge", Ios.SKY, "اطلاعات سریع", "ایمیل، رمز، کارت، کد ملی و کد دومرحله‌ای", cls(M + "QuickFillActivity"));
        list(g, "km_s_dashboard_customize", Ios.TEAL, "ظاهر منوی امکانات", "km_tools_style", "km_toolsstyle", "km_toolsstyleval", "grid", null);
        g = Ios.section(col, "ایموجی", null);
        sw(g, "km_s_mood", Ios.ORANGE, "ایموجی سبک تلگرام", null, "km_tg_emoji", true);
        g = Ios.section(col, null, null);
        link(g, "km_s_bug_report", Ios.PINK, "گزارش آخرین خطا", null, cls(M + "CrashLogActivity"));
    }

    private void backup() {
        LinearLayout col = Ios.page(this, Lang.t("پشتیبان‌گیری"), true, "km_s_backup", Ios.INDIGO);
        LinearLayout g = Ios.section(col, "تنظیمات", null);
        link(g, "km_s_backup", Ios.BLUE, "پشتیبان از تنظیمات", null, cls("com.milad.klidboard.backup.BackSet"));
        link(g, "km_s_settings_backup_restore", Ios.TEAL, "بازیابی تنظیمات", null, cls("com.milad.klidboard.backup.ResSet"));
        g = Ios.section(col, "متن‌های ذخیره‌شده", null);
        link(g, "km_s_backup", Ios.ORANGE, "پشتیبان از متن‌ها", null, cls("com.milad.klidboard.backup.BackST"));
        link(g, "km_s_settings_backup_restore", Ios.PURPLE, "بازیابی متن‌ها", null, cls("com.milad.klidboard.backup.ResST"));
        g = Ios.section(col, null, null);
        link(g, "km_s_delete_forever", Ios.RED, "برگرداندن همه‌ی تنظیمات به حالت اول", null, cls("com.milad.klidboard.backup.ResetAllSet"));
    }

    // ------------------------------------------------------------------ row kinds
    private void link(LinearLayout g, String icon, int color, String title, String sub, final Intent i) {
        Ios.row(g, icon, color, title, sub, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    startActivity(i);
                } catch (Throwable ignored) {
                }
            }
        });
    }

    private void sw(LinearLayout g, String icon, int color, String title, String sub, final String key, boolean def) {
        Switch s = Ios.toggle(this, sp.getBoolean(key, def), new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                sp.edit().putBoolean(key, on).apply();
            }
        });
        s.setTag("sw:" + key);
        View r = Ios.row(g, icon, color, title, sub, s, null);
        Ios.bindRowToSwitch(r, s);
    }

    private String[] arr(String name) {
        int id = Ui.res(this, name, "array");
        return id == 0 ? new String[0] : getResources().getStringArray(id);
    }

    private void list(LinearLayout g, String icon, int color, final String title, final String key, final String entries, final String values, final String def, final String previewPrefix) {
        final String[] e = arr(entries), v = arr(values);
        String cur = sp.getString(key, def);
        String label = "";
        for (int i = 0; i < v.length && i < e.length; i++) if (v[i].equals(cur)) label = e[i];
        label = label.replace("چیدن بر اساس ", "").replace("نمایش کلید تعویض زبان", "کلید زبان");
        Ios.row(g, icon, color, title, null, Ios.value(this, label), new View.OnClickListener() {
            @Override public void onClick(View view) {
                ListSheet.show(PrefPage.this, title, key, e, v, def, previewPrefix, new Runnable() {
                    @Override public void run() {
                        build();
                    }
                });
            }
        });
    }

    /** Bottom sheet chooser. Options with a preview image (prefix + value) are shown as picture cards. */
    public static final class ListSheet {
        public static void show(final Activity a, String title, final String key, String[] e, final String[] v, String def, String previewPrefix, final Runnable done) {
            final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(a);
            final Dialog d = new Dialog(a);
            d.requestWindowFeature(Window.FEATURE_NO_TITLE);
            LinearLayout sheet = new LinearLayout(a);
            sheet.setOrientation(LinearLayout.VERTICAL);
            sheet.setPadding(Ui.dp(a, 16), Ui.dp(a, 10), Ui.dp(a, 16), Ui.dp(a, 22));
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(Ios.bg(a));
            float r = Ui.dp(a, 26);
            bg.setCornerRadii(new float[]{r, r, r, r, 0, 0, 0, 0});
            sheet.setBackground(bg);
            View grab = new View(a);
            grab.setBackground(Ui.round(Ui.alpha(Ios.fg2(a), 0x55), Ui.dp(a, 3)));
            LinearLayout.LayoutParams gl = new LinearLayout.LayoutParams(Ui.dp(a, 40), Ui.dp(a, 5));
            gl.gravity = Gravity.CENTER_HORIZONTAL;
            gl.bottomMargin = Ui.dp(a, 12);
            sheet.addView(grab, gl);
            TextView t = Ios.bold(Ui.text(a, title, 17, Ios.fg(a), false));
            t.setPadding(Ui.dp(a, 6), 0, Ui.dp(a, 6), Ui.dp(a, 10));
            sheet.addView(t);
            String cur = sp.getString(key, def);
            boolean pics = previewPrefix != null && v.length > 0 && Ui.res(a, previewPrefix + v[0], "drawable") != 0;
            LinearLayout list = new LinearLayout(a);
            list.setOrientation(LinearLayout.VERTICAL);
            LinearLayout box = null, row = null;
            if (!pics) {
                box = new LinearLayout(a);
                box.setOrientation(LinearLayout.VERTICAL);
                GradientDrawable cb = new GradientDrawable();
                cb.setColor(Ios.card(a));
                cb.setCornerRadius(Ui.dp(a, 18));
                box.setBackground(cb);
                box.setClipToOutline(true);
                list.addView(box);
            }
            for (int i = 0; i < v.length && i < e.length; i++) {
                final String val = v[i];
                boolean sel = val.equals(cur);
                View.OnClickListener pick = new View.OnClickListener() {
                    @Override public void onClick(View view) {
                        sp.edit().putString(key, val).apply();
                        d.dismiss();
                        if (done != null) done.run();
                    }
                };
                if (pics) {
                    if (i % 2 == 0) {
                        row = new LinearLayout(a);
                        list.addView(row);
                    }
                    LinearLayout card = new LinearLayout(a);
                    card.setOrientation(LinearLayout.VERTICAL);
                    card.setPadding(Ui.dp(a, 6), Ui.dp(a, 6), Ui.dp(a, 6), Ui.dp(a, 8));
                    GradientDrawable cg = new GradientDrawable();
                    cg.setColor(Ios.card(a));
                    cg.setCornerRadius(Ui.dp(a, 18));
                    if (sel) cg.setStroke(Ui.dp(a, 2.5f), Ios.TEAL);
                    card.setBackground(Ui.ripple(cg, Ui.alpha(Ios.accent(a), 0x33)));
                    ImageView iv = new ImageView(a);
                    iv.setImageResource(Ui.res(a, previewPrefix + val, "drawable"));
                    iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    iv.setBackground(Ui.round(0xFF2B2F3A, Ui.dp(a, 12)));
                    iv.setClipToOutline(true);
                    card.addView(iv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(a, 96)));
                    TextView l = Ui.text(a, e[i].replace("چیدن بر اساس ", ""), 12.5f, Ios.fg(a), sel);
                    l.setPadding(Ui.dp(a, 4), Ui.dp(a, 6), Ui.dp(a, 4), 0);
                    l.setMaxLines(2);
                    card.addView(l);
                    card.setOnClickListener(pick);
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
                    lp.setMargins(Ui.dp(a, 4), Ui.dp(a, 4), Ui.dp(a, 4), Ui.dp(a, 4));
                    row.addView(card, lp);
                } else {
                    ImageView ck = new ImageView(a);
                    ck.setImageDrawable(sel ? Ui.tinted(a, "km_s_check", Ios.accent(a)) : null);
                    Ios.row(box, null, 0, e[i], null, ck, pick);
                    ck.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(a, 24), Ui.dp(a, 24)));
                }
            }
            if (pics && v.length % 2 == 1 && row != null) row.addView(new View(a), new LinearLayout.LayoutParams(0, 1, 1f));
            ScrollView sv = new ScrollView(a);
            sv.addView(list);
            sheet.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            d.setContentView(sheet);
            Window w = d.getWindow();
            if (w != null) {
                w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
                w.setGravity(Gravity.BOTTOM);
                w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                WindowManager.LayoutParams lp = w.getAttributes();
                lp.dimAmount = 0.45f;
                w.setAttributes(lp);
                w.addFlags(WindowManager.LayoutParams.FLAG_DIM_BEHIND);
                w.setWindowAnimations(android.R.style.Animation_InputMethod);
            }
            d.show();
            Lang.dialog(d);
        }
    }
}
