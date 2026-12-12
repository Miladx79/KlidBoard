package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.text.InputType;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * The lock screen. Unlock mode (default): asks for the PIN / password / pattern or a fingerprint.
 * Setup mode (EXTRA_SETUP = type): asks for a new secret twice and saves it.
 */
public class LockActivity extends Activity {
    static final String EXTRA_FROM = "from", EXTRA_SETUP = "setup";
    static volatile boolean sShowing;

    private static final int RED = 0xFFE5484D;

    private String type, setup, first;
    private boolean fromKeyboard, done;
    private TextView title, msg;
    private LinearLayout inputBox;
    private final StringBuilder pin = new StringBuilder();
    private LinearLayout dots;
    private PatternView pattern;
    private EditText pass;
    private View pad, bioBtn;
    private CancellationSignal bioCancel;
    private boolean bioAuto = true;
    private final Handler h = new Handler(Looper.getMainLooper());
    private int fg, fg2, acc, bg;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setup = getIntent().getStringExtra(EXTRA_SETUP);
        fromKeyboard = "keyboard".equals(getIntent().getStringExtra(EXTRA_FROM));
        type = setup != null ? setup : AppLock.type(this);
        if (setup == null) {
            if (!AppLock.configured(this)) {
                finish();
                return;
            }
            sShowing = true;
            startMissed = AppLock.missed(this);
        }
        if (AppLock.shield(this)) getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        fg = Ios.fg(this);
        fg2 = Ios.fg2(this);
        acc = Ios.accent(this);
        bg = Ios.bg(this);
        build();
    }

    @Override
    protected void onDestroy() {
        if (setup == null) sShowing = false;
        h.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshWait();
        if (setup == null && bioAuto && AppLock.bio(this) && AppLock.waitLeft(this) == 0) {
            bioAuto = false;
            h.postDelayed(new Runnable() {
                @Override public void run() {
                    startBio();
                }
            }, 250);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (bioCancel != null) {
            bioCancel.cancel();
            bioCancel = null;
        }
        if (setup == null && !done && !fromKeyboard && isFinishing()) AppLock.closeGuarded();
    }

    @Override
    public void onBackPressed() {
        if (setup == null && !fromKeyboard) AppLock.closeGuarded();
        setResult(RESULT_CANCELED);
        finish();
        overridePendingTransition(0, 0);
    }

    // ------------------------------------------------------------------ UI

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    private void build() {
        try {
            if (getActionBar() != null) getActionBar().hide();
            getWindow().setStatusBarColor(bg);
            getWindow().setNavigationBarColor(bg);
            if (Build.VERSION.SDK_INT >= 23 && !Ui.night(this))
                getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | (Build.VERSION.SDK_INT >= 26 ? View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR : 0));
        } catch (Throwable ignored) {
        }
        ScrollView sv = new ScrollView(this);
        sv.setFillViewport(true);
        sv.setBackgroundColor(bg);
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER_HORIZONTAL);
        col.setPadding(dp(24), dp(40), dp(24), dp(24));
        sv.addView(col);

        View icon = Ui.squircleIcon(this, PATTERN.equals(type) ? "km_s_gesture" : PIN.equals(type) ? "km_s_pin" : "km_s_lock", acc, 64);
        col.addView(icon);
        title = Ui.text(this, "", 21, fg, true);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, dp(18), 0, dp(6));
        col.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        msg = Ui.text(this, "", 14, fg2, false);
        msg.setGravity(Gravity.CENTER);
        msg.setMinHeight(dp(40));
        col.addView(msg, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        inputBox = new LinearLayout(this);
        inputBox.setOrientation(LinearLayout.VERTICAL);
        inputBox.setGravity(Gravity.CENTER_HORIZONTAL);
        col.addView(inputBox, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        if (PIN.equals(type)) buildPin();
        else if (PATTERN.equals(type)) buildPattern();
        else buildPassword();

        LinearLayout foot = new LinearLayout(this);
        foot.setGravity(Gravity.CENTER);
        foot.setPadding(0, dp(14), 0, 0);
        if (setup == null && AppLock.bio(this) && Bio.available(this)) {
            TextView fb = link("اثر انگشت");
            fb.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    startBio();
                }
            });
            fb.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, "km_s_touch_app", acc), null, null, null);
            fb.setCompoundDrawablePadding(dp(6));
            bioBtn = fb;
            foot.addView(fb);
        }
        if (setup == null) {
            TextView fg = link("رمز رو فراموش کردی؟");
            fg.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    forgot();
                }
            });
            foot.addView(fg);
        } else {
            TextView cancel = link("انصراف");
            cancel.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    onBackPressed();
                }
            });
            foot.addView(cancel);
        }
        col.addView(foot, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        setContentView(sv);
        prompt(null);
    }

    private TextView link(String s) {
        TextView t = Ui.text(this, Lang.t(s), 14.5f, acc, true);
        t.setPadding(dp(14), dp(10), dp(14), dp(10));
        t.setBackground(Ui.ripple(null, Ui.alpha(acc, 0x22)));
        return t;
    }

    private static final String PIN = AppLock.PIN, PATTERN = AppLock.PATTERN;

    /** Sets the title / hint for the current step. err = red message instead. */
    private void prompt(String err) {
        if (setup != null) {
            if (first == null) title.setText(Lang.t(PATTERN.equals(type) ? "یه الگوی جدید بکش" : PIN.equals(type) ? "یه پین جدید وارد کن" : "یه رمز عبور جدید وارد کن"));
            else title.setText(Lang.t(PATTERN.equals(type) ? "دوباره همون الگو رو بکش" : PIN.equals(type) ? "دوباره همون پین رو وارد کن" : "دوباره همون رمز رو وارد کن"));
        } else {
            title.setText(Lang.t("Klid Board قفله"));
        }
        if (err != null) {
            msg.setTextColor(RED);
            msg.setText(err);
            return;
        }
        msg.setTextColor(fg2);
        if (setup != null) {
            msg.setText(Lang.t(PATTERN.equals(type) ? "دست‌کم ۴ نقطه رو به هم وصل کن" : PIN.equals(type) ? "۴ تا ۱۲ رقم" : "دست‌کم ۴ حرف"));
        } else {
            msg.setText(Lang.t(PATTERN.equals(type) ? "برای باز کردن، الگوت رو بکش" : PIN.equals(type) ? "برای باز کردن، پینت رو وارد کن" : "برای باز کردن، رمزت رو وارد کن"));
        }
    }

    // ---- PIN
    private void buildPin() {
        dots = new LinearLayout(this);
        dots.setGravity(Gravity.CENTER);
        dots.setMinimumHeight(dp(36));
        inputBox.addView(dots, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
        LinearLayout grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        grid.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        String[][] keys = {{"1", "2", "3"}, {"4", "5", "6"}, {"7", "8", "9"}, {"<", "0", "ok"}};
        for (String[] r : keys) {
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER);
            for (final String k : r) {
                View key;
                if ("<".equals(k) || "ok".equals(k)) {
                    ImageView iv = new ImageView(this);
                    iv.setImageDrawable(Ui.tinted(this, "<".equals(k) ? "km_s_backspace" : "km_s_check", "ok".equals(k) ? 0xFFFFFFFF : fg));
                    iv.setScaleType(ImageView.ScaleType.CENTER);
                    iv.setContentDescription("<".equals(k) ? "delete" : "ok");
                    key = iv;
                    key.setBackground(Ui.ripple(Ui.round("ok".equals(k) ? acc : Ios.card(this), dp(36)), Ui.alpha(acc, 0x33)));
                } else {
                    TextView t = Ui.text(this, Lang.en() ? k : String.valueOf((char) ('۰' + (k.charAt(0) - '0'))), 26, fg, false);
                    t.setGravity(Gravity.CENTER);
                    t.setContentDescription(k);
                    key = t;
                    key.setBackground(Ui.ripple(Ui.round(Ios.card(this), dp(36)), Ui.alpha(acc, 0x33)));
                }
                key.setTag("pin_" + k);
                key.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        pinKey(k);
                    }
                });
                if ("<".equals(k)) key.setOnLongClickListener(new View.OnLongClickListener() {
                    @Override public boolean onLongClick(View v) {
                        pin.setLength(0);
                        drawDots();
                        return true;
                    }
                });
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(72), dp(72));
                lp.setMargins(dp(11), dp(7), dp(11), dp(7));
                row.addView(key, lp);
            }
            grid.addView(row);
        }
        pad = grid;
        inputBox.addView(grid);
        drawDots();
    }

    private void drawDots() {
        dots.removeAllViews();
        int n = Math.max(pin.length(), 4);
        for (int i = 0; i < n; i++) {
            View d = new View(this);
            boolean on = i < pin.length();
            d.setBackground(Ui.round(on ? acc : Ui.alpha(fg2, 0x44), dp(7)));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(13), dp(13));
            lp.setMargins(dp(6), 0, dp(6), 0);
            dots.addView(d, lp);
        }
    }

    private void pinKey(String k) {
        if (AppLock.waitLeft(this) > 0) return;
        if ("<".equals(k)) {
            if (pin.length() > 0) pin.setLength(pin.length() - 1);
        } else if ("ok".equals(k)) {
            String s = pin.toString();
            pin.setLength(0);
            if (s.length() > 0) submit(s);
        } else if (pin.length() < 12) {
            pin.append(k);
        }
        drawDots();
    }

    // ---- pattern
    private void buildPattern() {
        pattern = new PatternView(this, acc, RED);
        pattern.setOnDone(new PatternView.Done() {
            @Override public void done(String p, int n) {
                if (AppLock.waitLeft(LockActivity.this) > 0) {
                    pattern.clear();
                    return;
                }
                if (setup != null && first == null && n < 4) {
                    pattern.showError();
                    prompt(Lang.t("دست‌کم ۴ نقطه رو به هم وصل کن"));
                    return;
                }
                submit(p);
            }
        });
        pattern.setTag("pattern");
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(290), dp(290));
        lp.topMargin = dp(10);
        inputBox.addView(pattern, lp);
        pad = pattern;
    }

    // ---- password
    private void buildPassword() {
        pass = new EditText(this);
        pass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        pass.setImeOptions(EditorInfo.IME_ACTION_DONE | 0x1000000 /* no personalized learning */ | EditorInfo.IME_FLAG_NO_EXTRACT_UI);
        pass.setSingleLine(true);
        pass.setGravity(Gravity.CENTER);
        pass.setTextColor(fg);
        pass.setHintTextColor(fg2);
        pass.setHint(Lang.t("رمز عبور"));
        pass.setTextSize(18);
        pass.setLongClickable(false);
        pass.setTag("password");
        pass.setBackground(Ui.round(Ios.card(this), dp(16)));
        pass.setPadding(dp(16), dp(14), dp(16), dp(14));
        pass.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override public boolean onEditorAction(TextView v, int id, KeyEvent e) {
                passDone();
                return true;
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(8), dp(16), dp(8), dp(12));
        inputBox.addView(pass, lp);
        TextView ok = Ui.text(this, Lang.t("تأیید"), 16, 0xFFFFFFFF, true);
        ok.setGravity(Gravity.CENTER);
        ok.setTag("password_ok");
        ok.setBackground(Ui.ripple(Ui.round(acc, dp(24)), 0x33FFFFFF));
        ok.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                passDone();
            }
        });
        inputBox.addView(ok, new LinearLayout.LayoutParams(dp(200), dp(48)));
        pad = pass;
        pass.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE | WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
    }

    private void passDone() {
        if (AppLock.waitLeft(this) > 0) return;
        String s = pass.getText().toString();
        pass.setText("");
        if (s.length() > 0) submit(s);
    }

    // ------------------------------------------------------------------ logic

    private void submit(String s) {
        if (setup != null) {
            if (first == null) {
                if (s.length() < 4 && !PATTERN.equals(type)) {
                    prompt(Lang.t(PIN.equals(type) ? "پین باید دست‌کم ۴ رقم باشه" : "رمز باید دست‌کم ۴ حرف باشه"));
                    shake();
                    return;
                }
                if (PATTERN.equals(type) && s.split(",").length < 4) {
                    prompt(Lang.t("دست‌کم ۴ نقطه رو به هم وصل کن"));
                    pattern.showError();
                    return;
                }
                first = s;
                if (pattern != null) pattern.clear();
                prompt(null);
                return;
            }
            if (!first.equals(s)) {
                first = null;
                if (pattern != null) pattern.showError();
                shake();
                prompt(Lang.t("با بار اول یکی نبود؛ از اول وارد کن"));
                return;
            }
            if (AppLock.setSecret(this, type, s)) {
                AppLock.unlocked(this, fromKeyboard);
                done = true;
                setResult(RESULT_OK);
                finish();
            } else {
                prompt(Lang.t("ذخیره نشد؛ دوباره امتحان کن"));
            }
            return;
        }
        if (AppLock.check(this, s)) {
            success();
            return;
        }
        if (pattern != null) pattern.showError();
        shake();
        int left = AppLock.FREE_TRIES - AppLock.fails(this);
        if (AppLock.waitLeft(this) > 0) refreshWait();
        else if (left > 0 && left <= 3) prompt(Lang.f("اشتباه بود. %s تلاش دیگه تا قفل موقت", num(left)));
        else prompt(Lang.t("اشتباه بود"));
    }

    private int startMissed;

    private String num2(String s) {
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) b.append(ch >= '0' && ch <= '9' ? (char) ('۰' + (ch - '0')) : ch);
        return b.toString();
    }

    private String num(long n) {
        String s = String.valueOf(n);
        if (Lang.en()) return s;
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) b.append(ch >= '0' && ch <= '9' ? (char) ('۰' + (ch - '0')) : ch);
        return b.toString();
    }

    private void success() {
        done = true;
        AppLock.unlocked(this, fromKeyboard);
        int others = startMissed;
        long last = AppLock.missedLast(this);
        AppLock.clearMissed(this);
        if (others > 0) {
            String t = new java.text.SimpleDateFormat("HH:mm", java.util.Locale.US).format(new java.util.Date(last));
            Lang.toast(this, Lang.f("⚠️ از آخرین باز کردن، %s بار رمز اشتباه وارد شده (آخرین بار ساعت %s)", num(others), Lang.en() ? t : num2(t)), android.widget.Toast.LENGTH_LONG).show();
        }
        setResult(RESULT_OK);
        try {
            InputMethodManager imm = (InputMethodManager) getSystemService(INPUT_METHOD_SERVICE);
            if (pass != null) imm.hideSoftInputFromWindow(pass.getWindowToken(), 0);
        } catch (Throwable ignored) {
        }
        finish();
        overridePendingTransition(0, 0);
    }

    private void shake() {
        try {
            inputBox.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
            inputBox.setTranslationX(0);
            inputBox.animate().translationX(-dp(12)).setDuration(55).withEndAction(new Runnable() {
                @Override public void run() {
                    inputBox.animate().translationX(dp(9)).setDuration(55).withEndAction(new Runnable() {
                        @Override public void run() {
                            inputBox.animate().translationX(0).setDuration(55);
                        }
                    });
                }
            });
        } catch (Throwable ignored) {
        }
    }

    /** Shows the "try again in…" countdown and blocks input while it runs. */
    private void refreshWait() {
        if (setup != null) return;
        long left = AppLock.waitLeft(this);
        boolean blocked = left > 0;
        if (pattern != null) pattern.setInputEnabled(!blocked);
        if (pass != null) pass.setEnabled(!blocked);
        if (pad != null) pad.setAlpha(blocked ? 0.4f : 1f);
        h.removeCallbacks(waitTick);
        if (!blocked) {
            if ("wait".equals(msg.getTag())) {
                msg.setTag(null);
                prompt(null);
            }
            return;
        }
        long s = (left + 999) / 1000;
        String t = s >= 60 ? num(s / 60) + ":" + (s % 60 < 10 ? num(0) : "") + num(s % 60) : num(s);
        msg.setTag("wait");
        prompt(Lang.f("تلاش‌های اشتباه زیاد شد. %s دیگه دوباره امتحان کن", t + (s >= 60 ? "" : Lang.en() ? " s" : " ثانیه")));
        h.postDelayed(waitTick, 1000);
    }

    private final Runnable waitTick = new Runnable() {
        @Override public void run() {
            refreshWait();
        }
    };

    private void startBio() {
        if (setup != null || AppLock.waitLeft(this) > 0 || !AppLock.bio(this)) return;
        if (bioCancel != null) return;
        if (Build.VERSION.SDK_INT < 28) prompt(Lang.t("انگشتت رو روی حسگر بذار"));
        bioCancel = Bio.start(this, new Bio.Result() {
            @Override public void ok() {
                bioCancel = null;
                AppLock.bioPassed(LockActivity.this);
                success();
            }

            @Override public void fail(String m, boolean gone) {
                bioCancel = null;
                if (gone && bioBtn != null) bioBtn.setVisibility(View.GONE);
                if (m != null && m.length() > 0) prompt(Lang.t(m));
                else if (Build.VERSION.SDK_INT < 28) prompt(null);
            }
        });
    }

    private void forgot() {
        AlertDialog.Builder b = new AlertDialog.Builder(this)
                .setTitle(Lang.t("فراموشی رمز"))
                .setMessage(Lang.t("برای امنیت، رمز رو نمی‌شه بازیابی کرد. تنها راه، پاک کردن همه‌ی داده‌های Klid Board است: تنظیمات، اطلاعات سریع و متن‌های ذخیره‌شده. بعدش برنامه از اول شروع می‌شه."))
                .setNegativeButton(Lang.t("انصراف"), null)
                .setPositiveButton(Lang.t("پاک کردن همه چیز"), new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        try {
                            ((ActivityManager) getSystemService(ACTIVITY_SERVICE)).clearApplicationUserData();
                        } catch (Throwable ignored) {
                        }
                    }
                });
        Ui.show(b);
    }
}
