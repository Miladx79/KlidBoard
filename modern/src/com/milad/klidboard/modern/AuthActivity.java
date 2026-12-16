package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.17 «احراز هویت» – a full authenticator in the app, like Google Authenticator: live codes with a countdown
 * ring, tap to copy, next code, HOTP ↻, add by camera / gallery / setup key, transfer accounts in and out with
 * Google's own QR format, rename, pin, reorder, show one account's QR, delete, privacy options and the lock.
 * Accounts are Quick Info's «otp» items, so the keyboard shows them too.
 */
public class AuthActivity extends Activity {
    static final int REQ_SCAN = 51;

    private LinearLayout col, list;
    private EditText search;
    private final List<AuthUi.Row> rows = new ArrayList<AuthUi.Row>();
    private final Handler h = new Handler(Looper.getMainLooper());
    private int fg, fg2, accent, warn, track;
    private boolean running;
    static java.lang.ref.WeakReference<AuthActivity> sLast = new java.lang.ref.WeakReference<AuthActivity>(null);

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sLast = new java.lang.ref.WeakReference<AuthActivity>(this);
        // codes are secrets: no screenshots, no recents preview
        if (AppLock.shield(this)) getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        if (Build.VERSION.SDK_INT >= 33) setRecentsScreenshotEnabled(false);
        fg = Ios.fg(this);
        fg2 = Ios.fg2(this);
        accent = Ios.accent(this);
        warn = 0xFFE5484D;
        track = Ui.alpha(fg2, 0x33);
        build();
        if (getIntent().getBooleanExtra("scan", false)) scan(false);
        if (getIntent().getBooleanExtra("key", false)) enterKey();
    }

    @Override protected void onResume() {
        super.onResume();
        running = true;
        h.post(ticker);
    }

    @Override protected void onPause() {
        super.onPause();
        running = false;
        h.removeCallbacks(ticker);
    }

    private final Runnable ticker = new Runnable() {
        @Override public void run() {
            if (!running) return;
            long now = System.currentTimeMillis();
            for (AuthUi.Row r : rows) r.tick(now);
            h.postDelayed(this, 250);
        }
    };

    // ------------------------------------------------------------------ page

    void build() {
        col = Ios.page(this, Lang.t("احراز هویت"), true, "km_s_shield_person", Ui.FIROUZEH);
        // header menu (⋮) next to the title
        try {
            LinearLayout outer = (LinearLayout) ((View) col.getParent()).getParent();
            LinearLayout bar = (LinearLayout) outer.getChildAt(0);
            ImageView more = new ImageView(this);
            more.setImageDrawable(Ui.tinted(this, "km_s_more_vert", fg));
            more.setScaleType(ImageView.ScaleType.CENTER);
            more.setBackground(Ui.ripple(Ui.oval(Ios.card(this)), Ui.alpha(accent, 0x33)));
            more.setTag("auth_menu");
            more.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    menu();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(46), dp(46));
            if (Lang.en(this)) {
                lp.leftMargin = dp(8);
                bar.addView(more, lp);
            } else {
                lp.rightMargin = dp(8);
                bar.addView(more, 0, lp);
            }
            // floating «+» like Google Authenticator
            ViewGroup content = findViewById(android.R.id.content);
            content.removeView(outer);
            FrameLayout root = new FrameLayout(this);
            root.addView(outer, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            TextView fab = Ui.text(this, Lang.t("افزودن"), 15.5f, 0xFFFFFFFF, true);
            fab.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, "km_ic_add", 0xFFFFFFFF), null, null, null);
            fab.setCompoundDrawablePadding(dp(6));
            fab.setGravity(Gravity.CENTER);
            fab.setPadding(dp(20), 0, dp(24), 0);
            fab.setBackground(Ui.ripple(Ui.round(accent, dp(20)), 0x44FFFFFF));
            fab.setElevation(dp(6));
            fab.setTag("auth_add");
            fab.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    addSheet();
                }
            });
            FrameLayout.LayoutParams flp = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(58), Gravity.BOTTOM | (Lang.en(this) ? Gravity.RIGHT : Gravity.LEFT));
            flp.setMargins(dp(20), dp(20), dp(20), dp(26));
            root.addView(fab, flp);
            setContentView(root);
        } catch (Throwable ignored) {
        }
        fill();
    }

    void fill() {
        col.removeAllViews();
        rows.clear();
        List<AuthStore.Account> all = AuthStore.list(this);
        // safety strip
        LinearLayout safe = new LinearLayout(this);
        safe.setGravity(Gravity.CENTER_VERTICAL);
        safe.setPadding(dp(14), dp(10), dp(14), dp(10));
        safe.setBackground(Ui.round(Ui.alpha(Ui.FIROUZEH, 0x1F), dp(18)));
        ImageView si = new ImageView(this);
        si.setImageDrawable(Ui.tinted(this, AuthStore.locked(this) ? "km_s_lock" : "km_s_verified_user", Ui.FIROUZEH));
        safe.addView(si, new LinearLayout.LayoutParams(dp(20), dp(20)));
        TextView st = Ui.text(this, AuthStore.locked(this) ? Lang.t("رمزنگاری‌شده و پشت قفل؛ کدها فقط روی همین گوشی ساخته می‌شن.")
                : Lang.t("رمزنگاری‌شده روی همین گوشی. برای امنیت بیشتر قفل بذار."), 12.5f, fg, false);
        st.setPadding(dp(10), 0, dp(4), 0);
        safe.addView(st, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (!AuthStore.locked(this)) {
            TextView lk = Ui.text(this, Lang.t("قفل"), 13, accent, true);
            lk.setPadding(dp(10), dp(4), dp(4), dp(4));
            lk.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    lockSetup();
                }
            });
            safe.addView(lk);
        }
        if (!Lang.en(this)) Ios.mirror(safe);
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.topMargin = dp(4);
        col.addView(safe, slp);

        if (all.isEmpty()) {
            empty();
            return;
        }
        if (all.size() >= 4) {
            search = new EditText(this);
            search.setHint(Lang.t("جستجوی حساب‌ها"));
            search.setSingleLine(true);
            search.setTextSize(15);
            search.setTextColor(fg);
            search.setHintTextColor(fg2);
            search.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, "km_ic_search", fg2), null, null, null);
            search.setCompoundDrawablePadding(dp(10));
            search.setBackground(Ui.round(Ios.card(this), dp(26)));
            search.setPadding(dp(18), dp(13), dp(18), dp(13));
            search.setTag("auth_search");
            search.addTextChangedListener(new TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
                @Override public void onTextChanged(CharSequence s, int a, int b, int c) {}
                @Override public void afterTextChanged(Editable e) {
                    filter(e.toString());
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(12);
            col.addView(search, lp);
        }
        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        col.addView(list);
        for (final AuthStore.Account a : all) {
            final AuthUi.Row r = new AuthUi.Row(this, a, fg, fg2, accent, warn, track, false);
            r.setBackground(Ui.ripple(Glass.card(this, dp(26)), Ui.alpha(accent, 0x22)));
            r.setTag("auth_row:" + a.title());
            r.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (r.hide()) {
                        r.reveal();
                        return;
                    }
                    String c = r.current();
                    if (c == null) return;
                    AuthStore.copy(AuthActivity.this, c);
                    v.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM);
                    Lang.toast(AuthActivity.this, AuthStore.clearClip(AuthActivity.this) ? "کد کپی شد؛ ۳۰ ثانیه دیگه از کلیپ‌بورد پاک می‌شه" : "کد کپی شد", Toast.LENGTH_SHORT).show();
                }
            });
            r.setOnLongClickListener(new View.OnLongClickListener() {
                @Override public boolean onLongClick(View v) {
                    actions(a);
                    return true;
                }
            });
            r.refresh.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    AuthStore.nextCounter(AuthActivity.this, a);
                    fill();
                }
            });
            if (a.item.pin) {
                android.graphics.drawable.Drawable pd = Ui.tinted(this, "km_s_push_pin_fill", fg2);
                if (pd != null) pd.setBounds(0, 0, dp(14), dp(14));
                r.title.setCompoundDrawablesRelative(null, null, pd, null);
                r.title.setCompoundDrawablePadding(dp(4));
            }
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(10);
            list.addView(r, lp);
            rows.add(r);
        }
        TextView tip = Ui.text(this, Lang.t("روی هر حساب بزن تا کدش کپی بشه؛ نگه دار برای ویرایش، سنجاق، کد QR یا حذف. توی کیبورد: اطلاعات سریع ← احراز هویت."), 12.5f, fg2, false);
        tip.setGravity(Gravity.CENTER);
        tip.setPadding(dp(12), dp(16), dp(12), dp(90));
        col.addView(tip);
        if (search != null && search.getText().length() > 0) filter(search.getText().toString());
    }

    private void filter(String q) {
        q = q.trim().toLowerCase();
        for (AuthUi.Row r : rows) {
            String hay = (r.acc.title() + " " + r.acc.sub() + " " + r.acc.spec.issuer + " " + r.acc.spec.account).toLowerCase();
            r.setVisibility(q.length() == 0 || hay.contains(q) ? View.VISIBLE : View.GONE);
        }
    }

    private void empty() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER_HORIZONTAL);
        box.setPadding(dp(12), dp(36), dp(12), dp(12));
        box.addView(Ui.squircleIcon(this, "km_s_shield_person", Ui.FIROUZEH, 92));
        TextView t = Ui.text(this, Lang.t("کدهای دومرحله‌ای‌ت، همیشه دم دست"), 21, fg, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, dp(18), 0, dp(6));
        box.addView(t);
        TextView s = Ui.text(this, Lang.t("حساب‌هات رو با اسکن کد QR یا کلید راه‌اندازی اضافه کن، یا یه‌جا از گوگل اتنتیکیتور منتقلشون کن. بعد از توی کیبورد با یه ضربه واردشون کن."), 14, fg2, false);
        s.setGravity(Gravity.CENTER);
        s.setLineSpacing(dp(3), 1f);
        box.addView(s);
        col.addView(box);
        LinearLayout g = Ios.section(col, null, null);
        Ios.row(g, "km_s_qr_code_scanner", Ui.LAPIS, Lang.t("اسکن کد QR"), Lang.t("با دوربین، از صفحه‌ی سایت یا کامپیوتر"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                scan(false);
            }
        }).setTag("auth_empty_scan");
        Ios.row(g, "km_s_key", Ui.SAFFRON, Lang.t("وارد کردن کلید راه‌اندازی"), Lang.t("کد متنی که سایت به‌جای QR نشون می‌ده"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                enterKey();
            }
        }).setTag("auth_empty_key");
        Ios.row(g, "km_s_sync_alt", Ui.FIROUZEH, Lang.t("انتقال از گوگل اتنتیکیتور"), Lang.t("اونجا: منو ← انتقال حساب‌ها ← خروجی؛ بعد اینجا کد(ها) رو اسکن کن"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                scan(false);
            }
        });
        Ios.row(g, "km_s_image", Ui.ROSE, Lang.t("از عکس یا اسکرین‌شات"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                scan(true);
            }
        });
    }

    // ------------------------------------------------------------------ add

    private void addSheet() {
        final String[] items = {Lang.t("اسکن کد QR"), Lang.t("وارد کردن کلید راه‌اندازی"), Lang.t("از عکس یا اسکرین‌شات"), Lang.t("انتقال از گوگل اتنتیکیتور")};
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("افزودن حساب")).setItems(items, new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                if (w == 0 || w == 3) scan(false);
                else if (w == 1) enterKey();
                else scan(true);
            }
        }));
    }

    void scan(boolean gallery) {
        AppLock.keepOpenForPicker();
        startActivityForResult(new Intent(this, AuthScanActivity.class).putExtra("gallery", gallery), REQ_SCAN);
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != REQ_SCAN || res != RESULT_OK || data == null) return;
        ArrayList<String> codes = data.getStringArrayListExtra(AuthScanActivity.EXTRA_CODES);
        if (codes != null) importCodes(codes);
    }

    /** Scanned texts (otpauth:// or Google transfer codes) → accounts. */
    void importCodes(List<String> codes) {
        List<Totp.Spec> specs = new ArrayList<Totp.Spec>();
        for (String c : codes) {
            if (AuthMigration.isMigration(c)) {
                AuthMigration.Batch b = AuthMigration.decode(c);
                if (b != null) specs.addAll(b.accounts);
            } else {
                Totp.Spec s = Totp.parse(c);
                if (s != null) specs.add(s);
            }
        }
        if (specs.isEmpty()) {
            Lang.toast(this, "حسابی پیدا نشد", Toast.LENGTH_SHORT).show();
            return;
        }
        int added = AuthStore.add(this, specs);
        fill();
        String n = Lang.en() ? String.valueOf(added) : Tools.faDigits(String.valueOf(added));
        Lang.toast(this, added == 0 ? Lang.t("این حساب(ها) از قبل بودن؛ به‌روز شدن") : Lang.f("%s حساب اضافه شد ✓", n), Toast.LENGTH_LONG).show();
    }

    private EditText field(LinearLayout box, String hint, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setSingleLine(true);
        e.setTextSize(15);
        e.setTextColor(fg);
        e.setHintTextColor(fg2);
        e.setInputType(type);
        e.setBackground(Ui.round(Ui.alpha(accent, 0x14), dp(18)));
        e.setPadding(dp(16), dp(12), dp(16), dp(12));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(10);
        box.addView(e, lp);
        return e;
    }

    /** A row of choice pills; returns the selected index holder. */
    private int[] pills(LinearLayout box, String label, final String[] opts, int sel) {
        final int[] cur = {sel};
        TextView l = Ui.text(this, label, 13, fg2, true);
        l.setPadding(dp(4), dp(14), dp(4), dp(4));
        box.addView(l);
        final LinearLayout row = new LinearLayout(this);
        final List<TextView> tv = new ArrayList<TextView>();
        for (int i = 0; i < opts.length; i++) {
            final int fi = i;
            TextView t = Ui.text(this, opts[i], 14, fg, false);
            t.setGravity(Gravity.CENTER);
            t.setPadding(dp(8), dp(9), dp(8), dp(9));
            tv.add(t);
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    cur[0] = fi;
                    paint(tv, cur[0]);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), 0, dp(3), 0);
            row.addView(t, lp);
        }
        paint(tv, sel);
        box.addView(row);
        return cur;
    }

    private void paint(List<TextView> tv, int sel) {
        for (int i = 0; i < tv.size(); i++) {
            boolean on = i == sel;
            tv.get(i).setTextColor(on ? 0xFFFFFFFF : fg);
            tv.get(i).setBackground(Ui.ripple(Ui.round(on ? accent : Ui.alpha(accent, 0x14), dp(16)), Ui.alpha(accent, 0x33)));
        }
    }

    /** «وارد کردن کلید راه‌اندازی»: name, key, time/counter, and the advanced options Google hides. */
    void enterKey() {
        ScrollView sv = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(4), dp(20), dp(8));
        sv.addView(box);
        final EditText name = field(box, Lang.t("نام حساب (مثلاً ایمیل یا نام کاربری)"), InputType.TYPE_CLASS_TEXT);
        final EditText issuer = field(box, Lang.t("سرویس (مثلاً Google، Binance) – اختیاری"), InputType.TYPE_CLASS_TEXT);
        final EditText key = field(box, Lang.t("کلید راه‌اندازی"), InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        key.setTag("auth_key_field");
        name.setTag("auth_name_field");
        final int[] type = pills(box, Lang.t("نوع کلید"), new String[]{Lang.t("بر اساس زمان"), Lang.t("بر اساس شمارنده")}, 0);
        final LinearLayout adv = new LinearLayout(this);
        adv.setOrientation(LinearLayout.VERTICAL);
        adv.setVisibility(View.GONE);
        final TextView more = Ui.text(this, Lang.t("تنظیمات پیشرفته ▾"), 13.5f, accent, true);
        more.setPadding(dp(4), dp(16), dp(4), dp(4));
        more.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                adv.setVisibility(adv.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
            }
        });
        box.addView(more);
        box.addView(adv);
        final int[] algo = pills(adv, Lang.t("الگوریتم"), new String[]{"SHA-1", "SHA-256", "SHA-512"}, 0);
        final int[] digits = pills(adv, Lang.t("تعداد رقم"), new String[]{"6", "7", "8"}, 0);
        final int[] period = pills(adv, Lang.t("مدت هر کد (ثانیه)"), new String[]{"30", "60", "15"}, 0);
        final AlertDialog d = Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("وارد کردن کلید راه‌اندازی")).setView(sv)
                .setPositiveButton(Lang.t("افزودن"), null).setNegativeButton(Lang.t("انصراف"), null));
        d.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                byte[] k = Totp.base32(key.getText().toString());
                if (k == null || k.length < 5) {
                    key.setError(Lang.t("کلید درست نیست: فقط حروف A تا Z و عددهای ۲ تا ۷"));
                    return;
                }
                if (name.getText().toString().trim().length() == 0 && issuer.getText().toString().trim().length() == 0) {
                    name.setError(Lang.t("یه اسم برای حساب بنویس"));
                    return;
                }
                Totp.Spec s = new Totp.Spec();
                s.key = k;
                s.account = name.getText().toString().trim();
                s.issuer = issuer.getText().toString().trim();
                s.type = type[0] == 1 ? "hotp" : "totp";
                s.algo = algo[0] == 1 ? "HmacSHA256" : algo[0] == 2 ? "HmacSHA512" : "HmacSHA1";
                s.digits = 6 + digits[0];
                s.period = period[0] == 1 ? 60 : period[0] == 2 ? 15 : 30;
                AuthStore.add(AuthActivity.this, s);
                d.dismiss();
                fill();
                Lang.toast(AuthActivity.this, "حساب اضافه شد ✓", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ------------------------------------------------------------------ one account

    private void actions(final AuthStore.Account a) {
        final String[] items = {Lang.t("کپی کد"), Lang.t("تغییر نام"), a.item.pin ? Lang.t("برداشتن سنجاق") : Lang.t("سنجاق بالای لیست"),
                Lang.t("نمایش کد QR این حساب"), Lang.t("جابه‌جایی ترتیب"), Lang.t("حذف")};
        Ui.show(new AlertDialog.Builder(this).setTitle(a.title()).setItems(items, new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                if (w == 0) {
                    String c = Totp.code(a.spec, System.currentTimeMillis());
                    if (c != null) {
                        AuthStore.copy(AuthActivity.this, c);
                        Lang.toast(AuthActivity.this, "کد کپی شد", Toast.LENGTH_SHORT).show();
                    }
                } else if (w == 1) rename(a);
                else if (w == 2) {
                    a.item.pin = !a.item.pin;
                    AuthStore.update(AuthActivity.this, a, null, null);
                    fill();
                } else if (w == 3) showQr(java.util.Collections.singletonList(Totp.toUri(a.spec)), a.title(), true);
                else if (w == 4) reorder();
                else delete(a);
            }
        }));
    }

    private void rename(final AuthStore.Account a) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(4), dp(20), dp(4));
        final EditText e = field(box, a.spec.title(), InputType.TYPE_CLASS_TEXT);
        e.setText(a.item.label);
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("تغییر نام")).setView(box)
                .setPositiveButton(Lang.t("ذخیره"), new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        AuthStore.update(AuthActivity.this, a, e.getText().toString().trim(), null);
                        fill();
                    }
                }).setNegativeButton(Lang.t("انصراف"), null));
    }

    private void delete(final AuthStore.Account a) {
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.f("«%s» حذف بشه؟", a.title()))
                .setMessage(Lang.t("حذف این حساب، احراز هویت دومرحله‌ای رو روی خود سایت خاموش نمی‌کنه. قبل از حذف، مطمئن شو راه دیگه‌ای برای ورود داری؛ وگرنه ممکنه دسترسی‌ت به حساب قطع بشه."))
                .setPositiveButton(Lang.t("حذف"), new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        AuthStore.delete(AuthActivity.this, a);
                        fill();
                    }
                }).setNegativeButton(Lang.t("انصراف"), null));
    }

    private void reorder() {
        final List<AuthStore.Account> all = AuthStore.list(this);
        DragList dl = new DragList(this);
        List<DragList.Item> items = new ArrayList<DragList.Item>();
        for (int i = 0; i < all.size(); i++) {
            DragList.Item it = new DragList.Item(String.valueOf(i), all.get(i).title(), "km_s_shield_person", Ui.FIROUZEH, true, false);
            it.lead = AuthUi.avatar(this, all.get(i), 34);
            items.add(it);
        }
        dl.setItems(items);
        final List<String> order = new ArrayList<String>();
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                order.clear();
                order.addAll(keys);
            }

            @Override public void onToggle(String key, boolean on) {}
        });
        ScrollView sv = new ScrollView(this);
        sv.addView(dl);
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("جابه‌جایی ترتیب")).setView(sv)
                .setPositiveButton(Lang.t("ذخیره"), new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        if (order.isEmpty()) return;
                        List<AuthStore.Account> n = new ArrayList<AuthStore.Account>();
                        for (String k : order) n.add(all.get(Integer.parseInt(k)));
                        for (AuthStore.Account a : n) a.item.pin = false;
                        AuthStore.reorder(AuthActivity.this, n);
                        fill();
                    }
                }).setNegativeButton(Lang.t("انصراف"), null));
    }

    // ------------------------------------------------------------------ transfer

    private void menu() {
        final String[] items = {Lang.t("انتقال حساب‌ها"), Lang.t("جابه‌جایی ترتیب"), Lang.t("تنظیمات احراز هویت")};
        Ui.show(new AlertDialog.Builder(this).setItems(items, new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                if (w == 0) transfer();
                else if (w == 1) reorder();
                else settings();
            }
        }));
    }

    void transfer() {
        final String[] items = {Lang.t("صادر کردن حساب‌ها (نمایش کد QR)"), Lang.t("وارد کردن حساب‌ها (اسکن کد QR)")};
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("انتقال حساب‌ها")).setItems(items, new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                if (w == 0) exportPick();
                else scan(false);
            }
        }));
    }

    private void exportPick() {
        final List<AuthStore.Account> all = AuthStore.list(this);
        if (all.isEmpty()) {
            Lang.toast(this, "هنوز حسابی نداری", Toast.LENGTH_SHORT).show();
            return;
        }
        final String[] names = new String[all.size()];
        final boolean[] on = new boolean[all.size()];
        for (int i = 0; i < all.size(); i++) {
            names[i] = all.get(i).title();
            on[i] = true;
        }
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("کدوم حساب‌ها منتقل بشن؟")).setMultiChoiceItems(names, on, new android.content.DialogInterface.OnMultiChoiceClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w, boolean c) {
                on[w] = c;
            }
        }).setPositiveButton(Lang.t("بعدی"), new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                List<Totp.Spec> pick = new ArrayList<Totp.Spec>();
                for (int i = 0; i < all.size(); i++) if (on[i]) pick.add(all.get(i).spec);
                if (pick.isEmpty()) return;
                showQr(AuthMigration.encode(pick), Lang.t("صادر کردن حساب‌ها"), false);
            }
        }).setNegativeButton(Lang.t("انصراف"), null));
    }

    /** Big QR codes, one after another (multi-part transfers), with a warning to keep them private. */
    void showQr(final List<String> texts, String title, boolean single) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER_HORIZONTAL);
        box.setPadding(dp(18), dp(4), dp(18), dp(4));
        final ImageView iv = new ImageView(this);
        iv.setTag("auth_qr");
        iv.setBackground(Ui.round(0xFFFFFFFF, dp(18)));
        iv.setPadding(dp(8), dp(8), dp(8), dp(8));
        int side = Math.min(getResources().getDisplayMetrics().widthPixels - dp(100), dp(320));
        box.addView(iv, new LinearLayout.LayoutParams(side, side));
        final TextView pos = Ui.text(this, "", 14, fg, true);
        pos.setGravity(Gravity.CENTER);
        pos.setPadding(0, dp(10), 0, dp(4));
        box.addView(pos);
        TextView warnT = Ui.text(this, single ? Lang.t("هر کسی این کد رو ببینه می‌تونه کدهای این حساب رو بسازه. فقط با گوشی خودت اسکنش کن.")
                : Lang.t("با «وارد کردن حساب‌ها» توی گوگل اتنتیکیتور یا یه گوشی دیگه اسکنش کن. این کدها کلید حساب‌هاتن؛ به کسی نشون نده و ازشون عکس نگیر."), 12.5f, warn, false);
        warnT.setGravity(Gravity.CENTER);
        warnT.setLineSpacing(dp(2), 1f);
        box.addView(warnT);
        final int[] i = {0};
        final Runnable show = new Runnable() {
            @Override public void run() {
                try {
                    io.nayuki.qrcodegen.QrCode q = io.nayuki.qrcodegen.QrCode.encodeText(texts.get(i[0]), io.nayuki.qrcodegen.QrCode.Ecc.MEDIUM);
                    Bitmap bm = ToolsPanel.qrBitmap(q);
                    iv.setImageBitmap(bm);
                } catch (Throwable t) {
                    iv.setImageDrawable(null);
                }
                String a = String.valueOf(i[0] + 1), b = String.valueOf(texts.size());
                if (!Lang.en()) {
                    a = Tools.faDigits(a);
                    b = Tools.faDigits(b);
                }
                pos.setText(texts.size() > 1 ? Lang.f("کد %s از %s", a, b) : "");
                pos.setVisibility(texts.size() > 1 ? View.VISIBLE : View.GONE);
            }
        };
        show.run();
        AlertDialog.Builder bld = new AlertDialog.Builder(this).setTitle(title).setView(box);
        if (texts.size() > 1) bld.setPositiveButton(Lang.t("کد بعدی"), null).setNeutralButton(Lang.t("قبلی"), null);
        bld.setNegativeButton(Lang.t("بستن"), null);
        final AlertDialog d = Ui.show(bld);
        if (texts.size() > 1) {
            d.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (i[0] < texts.size() - 1) {
                        i[0]++;
                        show.run();
                    } else d.dismiss();
                }
            });
            d.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (i[0] > 0) {
                        i[0]--;
                        show.run();
                    }
                }
            });
        }
    }

    // ------------------------------------------------------------------ settings

    void settings() {
        ScrollView sv = new ScrollView(this);
        LinearLayout col2 = new LinearLayout(this);
        col2.setOrientation(LinearLayout.VERTICAL);
        col2.setPadding(dp(8), 0, dp(8), dp(8));
        sv.addView(col2);
        LinearLayout g = Ios.section(col2, null, null);
        toggle(g, "km_s_visibility_off", Ui.SLATE, Lang.t("پنهان کردن کدها"), Lang.t("کد تا وقتی روش نزنی نشون داده نمی‌شه"), "km_auth_hide", false);
        toggle(g, "km_s_schedule", Ui.LAPIS, Lang.t("نمایش کد بعدی"), Lang.t("ده ثانیه‌ی آخر، کد بعدی هم دیده می‌شه"), "km_auth_next", true);
        toggle(g, "km_s_content_copy", Ui.FIROUZEH, Lang.t("پاک شدن از کلیپ‌بورد"), Lang.t("کد کپی‌شده بعد از ۳۰ ثانیه پاک می‌شه"), "km_auth_clip", true);
        toggle(g, "km_s_keyboard", Ui.VIOLET, Lang.t("توی کیبورد با یه ضربه تایپ بشه"), Lang.t("خاموش باشه، فقط کپی می‌شه"), "km_auth_type", true);
        LinearLayout g2 = Ios.section(col2, null, null);
        Ios.row(g2, "km_s_lock", Ui.ROSE, Lang.t("قفل احراز هویت"), AuthStore.locked(this) ? Lang.t("روشن – با رمز یا اثر انگشت باز می‌شه") : Lang.t("خاموش"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                lockSetup();
            }
        });
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("تنظیمات احراز هویت")).setView(sv).setPositiveButton(Lang.t("بستن"), new android.content.DialogInterface.OnClickListener() {
            @Override public void onClick(android.content.DialogInterface d, int w) {
                fill();
            }
        }));
    }

    private void toggle(LinearLayout g, String icon, int color, String title, String sub, final String key, boolean def) {
        final android.widget.Switch s = Ios.toggle(this, AuthStore.sp(this).getBoolean(key, def), new android.widget.CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(android.widget.CompoundButton b, boolean on) {
                AuthStore.sp(AuthActivity.this).edit().putBoolean(key, on).apply();
            }
        });
        View r = Ios.row(g, icon, color, title, sub, s, null);
        Ios.bindRowToSwitch(r, s);
    }

    /** The lock: set one up in «قفل و امنیت» if there is none, else turn it on for this section. */
    void lockSetup() {
        if (!AppLock.configured(this)) {
            Lang.toast(this, "اول یه قفل بساز؛ بعد «احراز هویت» رو قفل کن", Toast.LENGTH_LONG).show();
            startActivity(new Intent(this, LockSettings.class));
            return;
        }
        boolean on = !AuthStore.locked(this);
        AppLock.setQiCat(this, AuthStore.CAT, on);
        if (on) AppLock.unlocked(this, false);
        Lang.toast(this, on ? "احراز هویت قفل شد 🔒" : "قفل احراز هویت برداشته شد", Toast.LENGTH_SHORT).show();
        fill();
    }
}
