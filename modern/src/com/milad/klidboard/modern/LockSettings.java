package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.Toast;

import java.util.Set;

/** «قفل و امنیت»: choose PIN / password / pattern / fingerprint and what is behind the lock. */
public class LockSettings extends Activity {
    private static final int REQ_SETUP = 71;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private String typeName(String t) {
        if (AppLock.PIN.equals(t)) return "پین (عدد)";
        if (AppLock.PASSWORD.equals(t)) return "رمز عبور";
        if (AppLock.PATTERN.equals(t)) return "الگو";
        return "خاموش";
    }

    private void build() {
        final boolean on = AppLock.configured(this);
        LinearLayout root = Ios.page(this, Lang.t("قفل و امنیت"), true);

        LinearLayout g = Ios.section(root, Lang.t("قفل"), on ? null
                : Lang.t("یه قفل انتخاب کن تا بتونی برنامه یا اطلاعات سریع رو پشتش ببری."));
        Ios.row(g, "km_s_lock", Ios.BLUE, Lang.t("نوع قفل"), null, Lang.keep(Ios.value(this, Lang.t(typeName(AppLock.type(this))))), new View.OnClickListener() {
            @Override public void onClick(View v) {
                chooseType();
            }
        });
        if (on) {
            Ios.row(g, "km_s_restore", Ios.TEAL, Lang.t(AppLock.PATTERN.equals(AppLock.type(this)) ? "تغییر الگو" : "تغییر رمز"), null, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    setup(AppLock.type(LockSettings.this));
                }
            });
            if (Bio.available(this) || AppLock.bio(this)) {
                final Switch s = Ios.toggle(this, AppLock.bio(this), null);
                View r = Ios.row(g, "km_s_touch_app", Ios.GREEN, Lang.t("باز کردن با اثر انگشت"), Lang.t("اگه اثر انگشت جدیدی به گوشی اضافه بشه، خودش خاموش می‌شه"), s, null);
                Ios.bindRowToSwitch(r, s);
                s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                    @Override public void onCheckedChanged(CompoundButton b, boolean c) {
                        if (c) enableBio(s);
                        else {
                            AppLock.setBool(LockSettings.this, "bio", false);
                            Bio.deleteKey();
                        }
                    }
                });
            }
        }

        if (on) {
            g = Ios.section(root, Lang.t("چه چیزهایی قفل بشن"), Lang.t("بخش‌هایی که قفل ندارن مثل همیشه کار می‌کنن؛ برای بقیه اول باید قفل رو باز کنی."));
            toggleRow(g, "km_s_keyboard", Ios.ORANGE, "کل برنامه Klid Board", "تنظیمات، پوسته‌ها، پشتیبان‌گیری و همه‌ی صفحه‌ها", "app", AppLock.appLock(this));
            toggleRow(g, "km_s_badge", Ios.SKY, "کل اطلاعات سریع", "منوی اطلاعات سریع روی کیبورد و صفحه‌ی ویرایشش", "qi_all", AppLock.qiAll(this));

            boolean all = AppLock.qiAll(this);
            g = Ios.section(root, Lang.t("قفل جدا برای هر بخش اطلاعات سریع"),
                    all ? Lang.t("الان کل اطلاعات سریع قفله. برای قفل دسته‌به‌دسته، «کل اطلاعات سریع» رو خاموش کن.")
                        : Lang.t("مثلاً رمزها و ایمیل‌ها قفل باشن ولی آدرس و کد پستی آزاد. روی کیبورد کنار بخش‌های قفل یه قفل کوچیک می‌بینی."));
            Set<String> cats = AppLock.qiCats(this);
            for (final QuickFill.Cat c : QuickFill.CATS) {
                final Switch s = Ios.toggle(this, all || cats.contains(c.id), new CompoundButton.OnCheckedChangeListener() {
                    @Override public void onCheckedChanged(CompoundButton b, boolean v) {
                        AppLock.setQiCat(LockSettings.this, c.id, v);
                    }
                });
                s.setEnabled(!all);
                View r = Ios.row(g, iconOf(c), c.color, Lang.t(c.label), null, s, null);
                if (!all) Ios.bindRowToSwitch(r, s);
                else r.setAlpha(0.55f);
            }

            g = Ios.section(root, Lang.t("دوباره قفل بشه"), Lang.t("با خاموش شدن صفحه‌ی گوشی همیشه فوراً قفل می‌شه."));
            Ios.row(g, "km_s_timer", Ios.PURPLE, Lang.t("بعد از باز کردن"), null, Lang.keep(Ios.value(this, Lang.t(timeoutName(AppLock.timeout(this))))), new View.OnClickListener() {
                @Override public void onClick(View v) {
                    chooseTimeout();
                }
            });

            g = Ios.section(root, Lang.t("امنیت"), Lang.t("رمزت هیچ‌جا ذخیره نمی‌شه، فقط اثرش (هش) با نمک تصادفی. بعد از ۵ تلاش اشتباه، قفل ۳۰ ثانیه صبر می‌کنه و هر بار دو برابر می‌شه. صفحه‌های قفل‌شده از اسکرین‌شات و پیش‌نمایش برنامه‌های اخیر پنهان می‌مونن. اگه رمز رو فراموش کنی، فقط می‌شه کل داده‌های Klid Board رو پاک کرد."));
            Ios.row(g, "km_s_delete_forever", Ios.RED, Lang.t("خاموش کردن قفل"), null, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    confirmOff();
                }
            });
        }
    }

    private static String iconOf(QuickFill.Cat c) {
        String m = c.icon.replace("km_ic_", "");
        switch (m) {
            case "mail": return "km_s_mail";
            case "password": return "km_s_pin";
            case "crypto": return "km_s_currency_bitcoin";
            case "card": return "km_s_credit_card";
            case "bank": return "km_s_account_balance";
            case "call": return "km_s_call";
            case "home": return "km_s_home";
            case "postal": return "km_s_markunread_mailbox";
            case "person": return "km_s_person";
            default: return "km_s_more_horiz";
        }
    }

    private void toggleRow(LinearLayout g, String icon, int color, String title, String sub, final String key, boolean value) {
        final Switch s = Ios.toggle(this, value, null);
        View r = Ios.row(g, icon, color, Lang.t(title), Lang.t(sub), s, null);
        Ios.bindRowToSwitch(r, s);
        s.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean v) {
                AppLock.setBool(LockSettings.this, key, v);
                if ("qi_all".equals(key)) build();
            }
        });
    }

    private void chooseType() {
        final String[] ids = AppLock.configured(this)
                ? new String[]{AppLock.PIN, AppLock.PASSWORD, AppLock.PATTERN, AppLock.NONE}
                : new String[]{AppLock.PIN, AppLock.PASSWORD, AppLock.PATTERN};
        String[] names = new String[ids.length];
        for (int i = 0; i < ids.length; i++) names[i] = Lang.t(AppLock.NONE.equals(ids[i]) ? "خاموش کردن قفل" : typeName(ids[i]));
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("نوع قفل")).setItems(names, new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                if (AppLock.NONE.equals(ids[w])) confirmOff();
                else setup(ids[w]);
            }
        }));
    }

    private void setup(String type) {
        try {
            startActivityForResult(new Intent(this, LockActivity.class).putExtra(LockActivity.EXTRA_SETUP, type), REQ_SETUP);
        } catch (Throwable ignored) {
        }
    }

    private void confirmOff() {
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("خاموش کردن قفل"))
                .setMessage(Lang.t("قفل و همه‌ی تنظیماتش پاک می‌شه و برنامه و اطلاعات سریع بدون رمز باز می‌شن."))
                .setNegativeButton(Lang.t("انصراف"), null)
                .setPositiveButton(Lang.t("خاموش کن"), new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        AppLock.disable(LockSettings.this);
                        build();
                    }
                }));
    }

    private String timeoutName(long ms) {
        if (ms <= 0) return "فوراً بعد از خروج";
        if (ms == 30_000L) return "بعد از ۳۰ ثانیه";
        if (ms == 60_000L) return "بعد از ۱ دقیقه";
        return "بعد از ۵ دقیقه";
    }

    private void chooseTimeout() {
        final long[] t = AppLock.TIMEOUTS;
        String[] n = new String[t.length];
        int cur = 0;
        for (int i = 0; i < t.length; i++) {
            n[i] = Lang.t(timeoutName(t[i]));
            if (t[i] == AppLock.timeout(this)) cur = i;
        }
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("دوباره قفل بشه")).setSingleChoiceItems(n, cur, new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                AppLock.setTimeout(LockSettings.this, t[w]);
                AppLock.unlocked(LockSettings.this, false);
                d.dismiss();
                build();
            }
        }));
    }

    private void enableBio(final Switch s) {
        if (!Bio.createKey()) {
            s.setChecked(false);
            Lang.toast(this, Lang.t("اثر انگشت روی این گوشی در دسترس نیست"), Toast.LENGTH_LONG).show();
            return;
        }
        Bio.start(this, new Bio.Result() {
            @Override public void ok() {
                AppLock.setBool(LockSettings.this, "bio", true);
                Lang.toast(LockSettings.this, Lang.t("باز کردن با اثر انگشت روشن شد"), Toast.LENGTH_SHORT).show();
            }

            @Override public void fail(String m, boolean gone) {
                if (Bio_isRetryable(m)) return;
                AppLock.setBool(LockSettings.this, "bio", false);
                Bio.deleteKey();
                s.setOnCheckedChangeListener(null);
                s.setChecked(false);
                build();
            }
        });
    }

    /** Android 6–8 reports each unrecognised touch; keep listening for those. */
    private static boolean Bio_isRetryable(String m) {
        return m != null && m.equals(Lang.t("اثر انگشت شناخته نشد"));
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == REQ_SETUP && res == RESULT_OK) {
            Lang.toast(this, Lang.t("قفل ذخیره شد"), Toast.LENGTH_SHORT).show();
            build();
        }
    }
}
