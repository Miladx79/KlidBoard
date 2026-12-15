package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.preference.PreferenceManager;
import android.text.InputType;
import android.util.TypedValue;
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

/**
 * 3.15: the two dialogs left from the original app, redrawn in the Material 3 look of the rest of the app:
 * «ویرایش کلیپ‌بورد» (cb.EditDialog) and «جابجایی مکان‌نما با کلیدهای صدا» (dialog.VolumeMove).
 *
 * <p>Both activities call in here right after super.onCreate (smali) and draw a rounded card on a dimmed,
 * translucent window instead of the old grey-button layouts.
 */
public final class ModernDialogs {
    private ModernDialogs() {}

    // ------------------------------------------------------------------ volume keys move the cursor
    public static void volume(final Activity a) {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(a);
        sp.edit().putBoolean("volumecdialog", true).apply();
        LinearLayout card = card(a, "km_s_volume_up", "جابجایی مکان‌نما با کلیدهای صدا", "dlg:volume");
        card.addView(body(a, "وقتی کیبورد بازه، با کلیدهای کم و زیاد کردن صدا می‌تونی مکان‌نما رو یکی‌یکی جابجا کنی. بعداً هم از تنظیمات › سخت‌افزار عوضش کن."));
        card.addView(note(a, "تا وقتی روشنه و کیبورد بازه، کلیدهای صدا دیگه صدای گوشی رو کم و زیاد نمی‌کنن."));
        LinearLayout row = buttons(a);
        row.addView(button(a, "خاموش باشه", false, "dlg:volume:off", new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().putBoolean("volumecontrol", false).apply();
                a.finish();
            }
        }), btnLp(a));
        row.addView(button(a, "روشن باشه", true, "dlg:volume:on", new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().putBoolean("volumecontrol", true).apply();
                a.finish();
            }
        }), btnLp(a));
        if (!Lang.en()) flip(row);
        card.addView(row);
        show(a, card, false);
    }

    // ------------------------------------------------------------------ clipboard editor
    public static void clipEdit(final Activity a) {
        android.os.Bundle ex = a.getIntent() == null ? null : a.getIntent().getExtras();
        if (ex == null) {
            a.finish();
            return;
        }
        final Context app = a.getApplicationContext();
        final String given = ex.getString("text");
        final int number = ex.getInt("number", -1);
        final String old;
        if (given != null) old = given;
        else if (number > 0) old = app.getSharedPreferences(ClipPanel.P, 0).getString("cp_" + number, "");
        else {
            a.finish();
            return;
        }
        LinearLayout card = card(a, "km_s_edit", "ویرایش متن کپی‌شده", "dlg:clip");
        final EditText e = new EditText(a);
        e.setTag("dlg:clip:text");
        e.setText(old);
        e.setSelection(e.getText().length());
        e.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15.5f);
        e.setTextColor(on(a));
        e.setHintTextColor(on2(a));
        e.setHint(Lang.t("متن رو اینجا بنویس"));
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        e.setSingleLine(false);
        e.setMaxLines(7);
        e.setMinLines(2);
        e.setGravity(Gravity.TOP | Gravity.START);
        e.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        e.setPadding(dp(a, 14), dp(a, 12), dp(a, 14), dp(a, 12));
        GradientDrawable fb = new GradientDrawable();
        fb.setColor(surface2(a));
        fb.setCornerRadius(dp(a, 18));
        fb.setStroke(dp(a, 1.5f), Ui.alpha(primary(a), 0x88));
        e.setBackground(fb);
        LinearLayout.LayoutParams el = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        el.topMargin = dp(a, 14);
        card.addView(e, el);
        LinearLayout row = buttons(a);
        row.addView(button(a, "انصراف", false, "dlg:clip:cancel", new View.OnClickListener() {
            @Override public void onClick(View v) {
                a.finish();
            }
        }), btnLp(a));
        row.addView(button(a, "ذخیره", true, "dlg:clip:save", new View.OnClickListener() {
            @Override public void onClick(View v) {
                String now = e.getText().toString();
                if (given != null) {
                    ClipPanel.replace(app, given, now);
                } else {
                    app.getSharedPreferences(ClipPanel.P, 0).edit().putString("cp_" + number, now).apply();
                    java.util.List<String> p = ClipPanel.pins(app);
                    int at = p.indexOf(old);
                    if (at >= 0 && now.trim().length() > 0) {
                        p.set(at, now);
                        ClipPanel.savePins(app, p);
                    }
                }
                android.widget.Toast.makeText(app, Lang.t("ذخیره شد"), android.widget.Toast.LENGTH_SHORT).show();
                a.finish();
            }
        }), btnLp(a));
        if (!Lang.en()) flip(row);
        card.addView(row);
        show(a, card, true);
        e.requestFocus();
    }

    // ------------------------------------------------------------------ pieces
    static boolean dark(Context c) {
        return Glass.dark(c);
    }

    static int surface(Context c) {
        return dark(c) ? Glass.D_SURF : 0xFFFFFFFF;
    }

    static int surface2(Context c) {
        return dark(c) ? Glass.D_SURF2 : Glass.L_SURF;
    }

    static int on(Context c) {
        return dark(c) ? Glass.D_ON : Glass.L_ON;
    }

    static int on2(Context c) {
        return dark(c) ? Glass.D_ON2 : Glass.L_ON2;
    }

    static int primary(Context c) {
        return dark(c) ? Glass.D_PRI : Glass.L_PRI;
    }

    static int dp(Context c, float v) {
        return Ui.dp(c, v);
    }

    /** The rounded card with a soft icon tile and the title. */
    static LinearLayout card(Activity a, String icon, String title, String tag) {
        LinearLayout card = new LinearLayout(a);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setTag(tag);
        card.setPadding(dp(a, 22), dp(a, 22), dp(a, 22), dp(a, 18));
        card.setBackground(Ui.round(surface(a), dp(a, 28)));
        card.setClickable(true);
        if (android.os.Build.VERSION.SDK_INT >= 21) card.setElevation(dp(a, 8));

        ImageView ic = new ImageView(a);
        ic.setScaleType(ImageView.ScaleType.CENTER);
        int pri = primary(a);
        ic.setBackground(Glass.tile(a, pri, dp(a, 48)));
        ic.setImageDrawable(Ui.tinted(a, icon, Glass.glyph(a, pri)));
        LinearLayout.LayoutParams il = new LinearLayout.LayoutParams(dp(a, 48), dp(a, 48));
        il.gravity = Gravity.CENTER_HORIZONTAL;
        card.addView(ic, il);

        TextView t = Ui.text(a, Lang.t(title), 19, on(a), true);
        t.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tl.topMargin = dp(a, 12);
        card.addView(t, tl);
        return card;
    }

    static TextView body(Activity a, String s) {
        TextView t = Ui.text(a, Lang.t(s), 14.5f, on2(a), false);
        t.setGravity(Gravity.CENTER);
        t.setLineSpacing(dp(a, 3), 1f);
        t.setPadding(0, dp(a, 10), 0, 0);
        return t;
    }

    /** A soft amber note with an info icon (instead of the old red text). */
    static View note(Activity a, String s) {
        int amber = 0xFFF0A43A;
        LinearLayout n = new LinearLayout(a);
        n.setGravity(Gravity.CENTER_VERTICAL);
        n.setPadding(dp(a, 12), dp(a, 10), dp(a, 12), dp(a, 10));
        n.setBackground(Ui.round(Ui.mix(surface(a), amber, dark(a) ? 22 : 16), dp(a, 16)));
        ImageView ic = new ImageView(a);
        int fg = Contrast.ensure(dark(a) ? Ui.mix(amber, 0xFFFFFFFF, 30) : Ui.mix(amber, 0xFF000000, 45), Ui.mix(surface(a), amber, dark(a) ? 22 : 16), 4.5);
        ic.setImageDrawable(Ui.tinted(a, "km_s_info", fg));
        TextView t = Ui.text(a, Lang.t(s), 13, fg, false);
        t.setLineSpacing(dp(a, 2), 1f);
        LinearLayout.LayoutParams tl = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        if (Lang.en()) {
            n.addView(ic, new LinearLayout.LayoutParams(dp(a, 20), dp(a, 20)));
            tl.leftMargin = dp(a, 10);
            n.addView(t, tl);
        } else {
            t.setGravity(Gravity.RIGHT);
            tl.rightMargin = dp(a, 10);
            n.addView(t, tl);
            n.addView(ic, new LinearLayout.LayoutParams(dp(a, 20), dp(a, 20)));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(a, 14);
        n.setLayoutParams(lp);
        return n;
    }

    static LinearLayout buttons(Activity a) {
        LinearLayout row = new LinearLayout(a);
        row.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(a, 18);
        row.setLayoutParams(lp);
        return row;
    }

    static LinearLayout.LayoutParams btnLp(Activity a) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(a, 48), 1f);
        lp.setMargins(dp(a, 5), 0, dp(a, 5), 0);
        return lp;
    }

    /** Filled (primary) or tonal pill button. */
    static TextView button(Activity a, String label, boolean filled, String tag, View.OnClickListener l) {
        int pri = primary(a);
        int bg = filled ? pri : surface2(a);
        int fg = filled ? (dark(a) ? 0xFF0E1C57 : 0xFFFFFFFF) : on(a);
        TextView b = Ui.text(a, Lang.t(label), 15, Contrast.ensure(fg, bg, 4.5), true);
        b.setTag(tag);
        b.setGravity(Gravity.CENTER);
        b.setSingleLine(true);
        b.setBackground(Ui.ripple(Ui.round(bg, dp(a, 24)), filled ? 0x33FFFFFF : 0x22000000));
        b.setOnClickListener(l);
        return b;
    }

    static void flip(LinearLayout row) {
        int n = row.getChildCount();
        for (int i = n - 1; i > 0; i--) {
            View c = row.getChildAt(0);
            row.removeViewAt(0);
            row.addView(c, i);
        }
    }

    /** Dimmed translucent window; tap outside closes; the card sits in the middle (or above the keyboard). */
    static void show(final Activity a, LinearLayout card, boolean typing) {
        try {
            a.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            a.getWindow().setSoftInputMode(typing
                    ? WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE | WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE
                    : WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
            if (android.os.Build.VERSION.SDK_INT >= 21) {
                a.getWindow().addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
                a.getWindow().setStatusBarColor(Color.TRANSPARENT);
            }
        } catch (Throwable ignored) {
        }
        FrameLayout scrim = new FrameLayout(a);
        scrim.setTag("km_glass_done");
        scrim.setBackgroundColor(0x99000000);
        scrim.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                a.finish();
            }
        });
        ScrollView sv = new ScrollView(a);
        sv.setFillViewport(true);
        sv.setVerticalScrollBarEnabled(false);
        FrameLayout inner = new FrameLayout(a);
        inner.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                a.finish();
            }
        });
        int w = Math.min(a.getResources().getDisplayMetrics().widthPixels - dp(a, 40), dp(a, 420));
        FrameLayout.LayoutParams cl = new FrameLayout.LayoutParams(w, ViewGroup.LayoutParams.WRAP_CONTENT);
        cl.gravity = typing ? Gravity.CENTER_HORIZONTAL | Gravity.BOTTOM : Gravity.CENTER;
        cl.setMargins(0, dp(a, 24), 0, dp(a, 16));
        inner.addView(card, cl);
        sv.addView(inner, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        scrim.addView(sv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        a.setContentView(scrim);
        try {
            View content = a.findViewById(android.R.id.content);
            if (content != null) content.setTag("km_glass_done");
        } catch (Throwable ignored) {
        }
        Lang.apply(scrim);
    }
}
