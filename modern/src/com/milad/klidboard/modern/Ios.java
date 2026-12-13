package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Switch;
import android.widget.TextView;

/** Telegram-iOS style grouped settings building blocks. */
public final class Ios {
    private Ios() {}

    public static final int BLUE = 0xFF2E4AA8, TEAL = 0xFF14A39A, ORANGE = 0xFFF0A43A, PURPLE = 0xFF6E5AD6,
            PINK = 0xFFD9577A, GRAY = 0xFF7C8396, GREEN = 0xFF34A853, RED = 0xFFE5484D, INDIGO = 0xFF4F5BD5, SKY = 0xFF2F9BE0;

    public static int bg(Context c) { return Ui.color(c, "km_background", 0xFFF2F3F7); }
    public static int card(Context c) { return Ui.color(c, "km_surface", 0xFFFFFFFF); }
    public static int fg(Context c) { return Ui.color(c, "km_on_surface", 0xFF171A26); }
    public static int fg2(Context c) { return Ui.color(c, "km_on_surface_variant", 0xFF5B6072); }
    public static int accent(Context c) { return Ui.color(c, "km_primary", BLUE); }

    /** Scaffold: top bar with back + title, scrolling column. Returns the column. */
    public static LinearLayout page(final Activity a, String title, boolean back) {
        try {
            if (a.getActionBar() != null) a.getActionBar().hide();
        } catch (Throwable ignored) {
        }
        int bg = bg(a);
        try {
            Window w = a.getWindow();
            w.setStatusBarColor(bg);
            w.setNavigationBarColor(bg);
            if (Build.VERSION.SDK_INT >= 23 && !Ui.night(a))
                w.getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | (Build.VERSION.SDK_INT >= 26 ? View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR : 0));
        } catch (Throwable ignored) {
        }
        LinearLayout outer = new LinearLayout(a);
        outer.setOrientation(LinearLayout.VERTICAL);
        boolean glass = Glass.on(a);
        if (glass) outer.setBackground(Glass.pageBg(a));
        else outer.setBackgroundColor(bg);
        LinearLayout bar = new LinearLayout(a);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(a, 8), dp(a, 6), dp(a, 8), dp(a, 6));
        if (back) {
            ImageView b = new ImageView(a);
            b.setImageDrawable(Ui.tinted(a, "km_tb_back", fg(a)));
            if (Lang.en(a)) b.setRotation(180); // the icon points right (Persian back)
            b.setPadding(dp(a, 11), dp(a, 11), dp(a, 11), dp(a, 11));
            b.setBackground(Ui.ripple(glass ? Glass.card(a, dp(a, 22)) : Ui.round(card(a), dp(a, 22)), Ui.alpha(accent(a), 0x33)));
            b.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    a.onBackPressed();
                }
            });
            bar.addView(b, new LinearLayout.LayoutParams(dp(a, 44), dp(a, 44)));
        }
        TextView t = Ui.text(a, title, glass ? 20 : 19, fg(a), true);
        t.setPadding(dp(a, 12), 0, dp(a, 12), 0);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        bar.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (glass) {
            // day / night switch for the pages (the sun of the reference design)
            ImageView sun = new ImageView(a);
            sun.setTag("km_ui_mode");
            sun.setImageDrawable(Ui.tinted(a, Glass.dark(a) ? "km_s_light_mode" : "km_s_dark_mode", Glass.dark(a) ? 0xFFFFD27A : 0xFF5A48D8));
            sun.setPadding(dp(a, 11), dp(a, 11), dp(a, 11), dp(a, 11));
            sun.setBackground(Ui.ripple(Glass.card(a, dp(a, 22)), Ui.alpha(accent(a), 0x33)));
            sun.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Glass.toggleMode(a);
                }
            });
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(dp(a, 44), dp(a, 44));
            slp.setMarginEnd(dp(a, 4));
            bar.addView(sun, slp);
        }
        outer.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(a, 60)));
        if (glass && testField(a)) outer.addView(tryField(a));
        ScrollView sv = new ScrollView(a);
        sv.setFillViewport(true);
        LinearLayout col = new LinearLayout(a);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(dp(a, 14), dp(a, 2), dp(a, 14), dp(a, 32));
        sv.addView(col);
        outer.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        a.setContentView(outer);
        return col;
    }

    /** Pages about the keyboard's look and typing get the «try it» field at the top. */
    static boolean testField(Activity a) {
        String n = a.getClass().getSimpleName();
        return !(n.equals("LockSettings") || n.equals("AboutActivity") || n.equals("HelpActivity") || n.equals("CrashLogActivity")
                || n.equals("QuickFillActivity") || n.equals("LockActivity"));
    }

    static View tryField(Activity a) {
        android.widget.EditText e = new android.widget.EditText(a);
        e.setTag("km_try");
        e.setHint(Lang.t("✏️ آزمایش: برای نمایش کیبورد، این قسمت را لمس کنید"));
        e.setTextSize(13.5f);
        e.setTextColor(fg(a));
        e.setHintTextColor(fg2(a));
        e.setSingleLine(false);
        e.setMaxLines(3);
        e.setPadding(dp(a, 16), dp(a, 11), dp(a, 16), dp(a, 11));
        e.setBackground(Glass.card(a, dp(a, 20)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(a, 14), dp(a, 2), dp(a, 14), dp(a, 8));
        e.setLayoutParams(lp);
        return e;
    }

    static int dp(Context c, float v) {
        return Ui.dp(c, v);
    }

    /** A rounded group. header/footer may be null. */
    public static LinearLayout section(LinearLayout col, String header, String footer) {
        Context c = col.getContext();
        boolean glass = Glass.on(c);
        if (header != null && glass) {
            LinearLayout hl = new LinearLayout(c);
            hl.setGravity(Gravity.CENTER_VERTICAL);
            hl.setPadding(dp(c, 8), dp(c, 20), dp(c, 8), dp(c, 9));
            View barv = new View(c);
            GradientDrawable bd = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0xFFB4A6FF, accent(c)});
            bd.setCornerRadius(dp(c, 2));
            barv.setBackground(bd);
            hl.addView(barv, new LinearLayout.LayoutParams(dp(c, 4), dp(c, 18)));
            TextView h = Ui.text(c, header, 15, fg(c), true);
            h.setPadding(dp(c, 9), 0, 0, 0);
            hl.addView(h);
            col.addView(hl);
        } else if (header != null) {
            TextView h = Ui.text(c, header, 13.5f, accent(c), true);
            h.setPadding(dp(c, 16), dp(c, 18), dp(c, 16), dp(c, 7));
            col.addView(h);
        } else {
            View s = new View(c);
            col.addView(s, new LinearLayout.LayoutParams(1, dp(c, 16)));
        }
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);
        if (glass) box.setBackground(Glass.card(c, dp(c, 24)));
        else {
            GradientDrawable g = new GradientDrawable();
            g.setColor(card(c));
            g.setCornerRadius(dp(c, 18));
            box.setBackground(g);
        }
        box.setClipToOutline(true);
        col.addView(box, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        if (footer != null) {
            TextView f = Ui.text(c, footer, 12.5f, fg2(c), false);
            f.setPadding(dp(c, 16), dp(c, 7), dp(c, 16), 0);
            f.setLineSpacing(dp(c, 2), 1f);
            col.addView(f);
        }
        return box;
    }

    /** Adds a row. icon may be null. trailing may be null (then a chevron is shown when click != null). */
    public static LinearLayout row(LinearLayout box, String icon, int color, String title, String sub, View trailing, View.OnClickListener click) {
        Context c = box.getContext();
        boolean glass = Glass.on(c);
        if (box.getChildCount() > 0) {
            View div = new View(c);
            div.setBackgroundColor(Ui.alpha(fg2(c), 0x22));
            LinearLayout.LayoutParams dl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, dp(c, 0.6f)));
            dl.setMarginStart(icon != null ? dp(c, glass ? 70 : 62) : dp(c, 16));
            if (glass) dl.setMarginEnd(dp(c, 16));
            box.addView(div, dl);
        }
        LinearLayout r = new LinearLayout(c);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setMinimumHeight(dp(c, glass ? 64 : 56));
        r.setPadding(dp(c, 14), dp(c, glass ? 11 : 9), dp(c, 14), dp(c, glass ? 11 : 9));
        if (icon != null) {
            View ic = Ui.squircleIcon(c, icon, color, glass ? 40 : 32);
            r.addView(ic);
        }
        LinearLayout tx = new LinearLayout(c);
        tx.setOrientation(LinearLayout.VERTICAL);
        tx.setPadding(icon != null ? dp(c, 14) : dp(c, 2), 0, dp(c, 8), 0);
        TextView t = Ui.text(c, title, glass ? 15 : 15.5f, fg(c), glass);
        tx.addView(t);
        if (sub != null && sub.length() > 0) {
            TextView s = Ui.text(c, sub, 12.5f, fg2(c), false);
            s.setMaxLines(2);
            s.setEllipsize(TextUtils.TruncateAt.END);
            s.setPadding(0, dp(c, 2), 0, 0);
            s.setTag("sub");
            tx.addView(s);
        }
        r.addView(tx, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        // 3.11: a long current value goes under the title (it squeezed the title into three lines before)
        if (trailing instanceof TextView && "km_value".equals(trailing.getTag()) && ((TextView) trailing).getText().length() > 11
                && (sub == null || sub.length() == 0)) {
            TextView v = (TextView) trailing;
            v.setMaxWidth(Integer.MAX_VALUE);
            v.setTextSize(12.5f);
            v.setTextColor(accent(c));
            v.setPadding(0, dp(c, 2), 0, 0);
            tx.addView(v);
            trailing = null;
        }
        if (trailing != null) r.addView(trailing);
        else if (click != null) {
            ImageView ch = new ImageView(c);
            ch.setImageDrawable(Ui.tinted(c, "km_s_chevron_left", Contrast.ensureIcon(Contrast.over(Ui.alpha(fg2(c), 0x99), card(c)), card(c))));
            if (Lang.en(c) || (r.getLayoutDirection() == View.LAYOUT_DIRECTION_LTR && !rtl(c))) ch.setRotation(180);
            r.addView(ch, new LinearLayout.LayoutParams(dp(c, 22), dp(c, 22)));
        }
        if (click != null) {
            r.setBackground(Ui.ripple(null, Ui.alpha(accent(c), 0x22)));
            r.setOnClickListener(click);
        }
        box.addView(r, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return r;
    }

    static boolean rtl(Context c) {
        return c.getResources().getConfiguration().getLayoutDirection() == View.LAYOUT_DIRECTION_RTL;
    }

    /** Value text shown at the end of a row (e.g. the current choice). */
    public static TextView value(Context c, String s) {
        TextView v = Ui.text(c, s, 14, fg2(c), false);
        v.setSingleLine(true);
        v.setEllipsize(TextUtils.TruncateAt.END);
        v.setMaxWidth(dp(c, 150));
        v.setTag("km_value");
        return v;
    }

    public static Switch toggle(Context c, boolean on, CompoundButton.OnCheckedChangeListener l) {
        Switch s = new Switch(c);
        s.setChecked(on);
        if (Build.VERSION.SDK_INT >= 23) {
            int[][] st = {{android.R.attr.state_checked}, {}};
            s.setThumbTintList(new ColorStateList(st, new int[]{0xFFFFFFFF, 0xFFFFFFFF}));
            s.setTrackTintList(new ColorStateList(st, new int[]{Glass.on(c) ? accent(c) : TEAL, Ui.alpha(fg2(c), 0x66)}));
            s.setTrackTintMode(android.graphics.PorterDuff.Mode.SRC);
        }
        s.setOnCheckedChangeListener(l);
        return s;
    }

    /** Makes the whole row toggle the switch. */
    public static void bindRowToSwitch(View row, final Switch s) {
        row.setBackground(Ui.ripple(null, Ui.alpha(accent(row.getContext()), 0x22)));
        row.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                s.toggle();
            }
        });
    }

    public interface IntListener {
        void onValue(int v);
    }

    /** 3.11 slider card row: title, value, round − / + buttons around a bar (like the reference design). */
    public static LinearLayout slider(LinearLayout box, String icon, int color, String title, String sub, final int min, final int max, int value,
                                      final String unit, final IntListener l) {
        final Context c = box.getContext();
        LinearLayout r = row(box, icon, color, title, sub, null, null);
        final TextView val = Ui.text(c, "", 13.5f, accent(c), true);
        r.addView(val);
        LinearLayout bar = new LinearLayout(c);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(c, 14), 0, dp(c, 14), dp(c, 12));
        final android.widget.SeekBar sb = new android.widget.SeekBar(c);
        sb.setMax(max - min);
        sb.setProgress(Math.max(0, Math.min(max - min, value - min)));
        if (Build.VERSION.SDK_INT >= 21) {
            sb.setProgressTintList(ColorStateList.valueOf(accent(c)));
            sb.setThumbTintList(ColorStateList.valueOf(accent(c)));
        }
        final Runnable show = new Runnable() {
            @Override public void run() {
                int v = sb.getProgress() + min;
                val.setText(Lang.en() ? v + unit : Tools.faDigits(String.valueOf(v)) + unit);
            }
        };
        show.run();
        TextView minus = roundBtn(c, "−"), plus = roundBtn(c, "+");
        minus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                sb.setProgress(Math.max(0, sb.getProgress() - 1));
                show.run();
                l.onValue(sb.getProgress() + min);
            }
        });
        plus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                sb.setProgress(Math.min(max - min, sb.getProgress() + 1));
                show.run();
                l.onValue(sb.getProgress() + min);
            }
        });
        sb.setOnSeekBarChangeListener(new android.widget.SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(android.widget.SeekBar s, int p, boolean user) {
                show.run();
                if (user) l.onValue(p + min);
            }
            @Override public void onStartTrackingTouch(android.widget.SeekBar s) {}
            @Override public void onStopTrackingTouch(android.widget.SeekBar s) {}
        });
        bar.addView(minus, new LinearLayout.LayoutParams(dp(c, 36), dp(c, 36)));
        bar.addView(sb, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        bar.addView(plus, new LinearLayout.LayoutParams(dp(c, 36), dp(c, 36)));
        box.addView(bar);
        return bar;
    }

    static TextView roundBtn(Context c, String s) {
        TextView t = Ui.text(c, s, 18, 0xFFFFFFFF, true);
        t.setGravity(Gravity.CENTER);
        t.setIncludeFontPadding(false);
        GradientDrawable g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{0xFFB4A6FF, accent(c)});
        g.setShape(GradientDrawable.OVAL);
        t.setBackground(Ui.ripple(g, 0x44FFFFFF));
        return t;
    }

    public static TextView bold(TextView t) {
        t.setTypeface(Typeface.create(t.getTypeface(), Typeface.BOLD));
        return t;
    }

    public static FrameLayout.LayoutParams center(int w, int h) {
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(w, h);
        lp.gravity = Gravity.CENTER;
        return lp;
    }
}
