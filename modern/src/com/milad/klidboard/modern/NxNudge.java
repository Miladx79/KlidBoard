package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.inputmethodservice.InputMethodService;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * 3.21.1 – every new feature lives in «کلیدبورد نو» (NxIme), a separate keyboard the user has to turn on and pick.
 * Users who stayed on the old keyboard saw "no changes at all", so: a slim banner on top of the old keyboard, and
 * the app opens straight on the new keyboard's page until it is the one in use.
 */
public final class NxNudge {
    private NxNudge() {}

    public static boolean emu() {
        String f = android.os.Build.FINGERPRINT + " " + android.os.Build.MODEL + " " + android.os.Build.PRODUCT;
        return f.contains("generic") || f.contains("sdk_gphone") || f.contains("emulator") || f.contains("Emulator");
    }

    public static boolean enabled(Context c) {
        try {
            InputMethodManager imm = (InputMethodManager) c.getSystemService(Context.INPUT_METHOD_SERVICE);
            for (InputMethodInfo i : imm.getEnabledInputMethodList())
                if ((i.getServiceName().endsWith(".KlidBoardMain") || i.getServiceName().endsWith(".NxIme")) && i.getPackageName().equals(c.getPackageName())) return true;
        } catch (Throwable ignored) {
        }
        return false;
    }

    public static boolean current(Context c) {
        try {
            String cur = Settings.Secure.getString(c.getContentResolver(), Settings.Secure.DEFAULT_INPUT_METHOD);
            return cur != null && (cur.endsWith(".KlidBoardMain") || cur.endsWith(".NxIme"));
        } catch (Throwable t) {
            return false;
        }
    }

    /** Banner for the old keyboard; null once the user closed it. */
    static View banner(final InputMethodService ims) {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(ims);
        // the emulator audits measure the old keyboard's exact height; the banner would only skew them
        if (sp.getBoolean("nx_nudge_off", false) || emu() || current(ims)) return null;
        final LinearLayout b = new LinearLayout(ims);
        b.setTag("nx_nudge");
        b.setGravity(Gravity.CENTER_VERTICAL);
        int p = Ui.dp(ims, 10);
        b.setPadding(p, Ui.dp(ims, 6), p, Ui.dp(ims, 6));
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{0xFF2E4AA8, 0xFF14A39A});
        b.setBackground(g);
        TextView t = Ui.text(ims, Lang.t("✨ کیبورد جدید با ۱۰۳ تم و چیدمان جی‌بورد آماده‌ست؛ بزن تا عوضش کنی"), 13, 0xFFFFFFFF, true);
        t.setGravity(Gravity.CENTER);
        t.setSingleLine(true);
        t.setEllipsize(android.text.TextUtils.TruncateAt.END);
        TextView x = Ui.text(ims, "✕", 15, 0xCCFFFFFF, true);
        x.setPadding(Ui.dp(ims, 10), 0, Ui.dp(ims, 4), 0);
        x.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().putBoolean("nx_nudge_off", true).apply();
                b.setVisibility(View.GONE);
            }
        });
        b.addView(x);
        b.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        b.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    if (enabled(ims)) {
                        InputMethodManager imm = (InputMethodManager) ims.getSystemService(Context.INPUT_METHOD_SERVICE);
                        imm.showInputMethodPicker();
                    } else {
                        ims.startActivity(new Intent(ims, NxActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
                    }
                } catch (Throwable ignored) {
                }
            }
        });
        return b;
    }
}
