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

    // 3.12: the vivid Mi Cloner category colours (soft 16% tiles, glyph in the colour)
    public static final int BLUE = 0xFF2F80ED, TEAL = 0xFF0FA8A0, ORANGE = 0xFFFF6D3A, PURPLE = 0xFF7C4DFF,
            PINK = 0xFFE5487F, GRAY = 0xFF64748B, GREEN = 0xFF00B686, RED = 0xFFE5484D, INDIGO = 0xFF3D5AFE, SKY = 0xFF0EA5E9,
            AMBER = 0xFFF5A300, LAPIS = 0xFF2E4AA8;

    public static int bg(Context c) { return Ui.color(c, "km_background", 0xFFF2F3F7); }
    public static int card(Context c) { return Ui.color(c, "km_surface", 0xFFFFFFFF); }
    public static int fg(Context c) { return Ui.color(c, "km_on_surface", 0xFF171A26); }
    public static int fg2(Context c) { return Ui.color(c, "km_on_surface_variant", 0xFF5B6072); }
    public static int accent(Context c) { return Ui.color(c, "km_primary", BLUE); }

    /** Scaffold: Mi Cloner page – round back button, big title, glow background, scrolling column. Returns the column. */
    public static LinearLayout page(final Activity a, String title, boolean back) {
        return page(a, title, back, null, 0);
    }

    /** @param icon optional tinted tile next to the title (category pages). */
    public static LinearLayout page(final Activity a, String title, boolean back, String icon, int iconColor) {
        try {
            if (a.getActionBar() != null) a.getActionBar().hide();
        } catch (Throwable ignored) {
        }
        boolean d = Glass.dark(a);
        try {
            Window w = a.getWindow();
            w.setStatusBarColor(d ? Glass.D_GLOW : Glass.L_GLOW);
            w.setNavigationBarColor(bg(a));
            if (Build.VERSION.SDK_INT >= 23) {
                int f = w.getDecorView().getSystemUiVisibility();
                int light = View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR | (Build.VERSION.SDK_INT >= 26 ? View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR : 0);
                w.getDecorView().setSystemUiVisibility(d ? f & ~light : f | light);
            }
        } catch (Throwable ignored) {
        }
        LinearLayout outer = new LinearLayout(a);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.setBackground(Glass.pageBg(a));
        LinearLayout bar = new LinearLayout(a);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        // Mi Cloner order: back button at the start edge (the right in Persian), then the tile, then the title
        bar.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        final boolean fa = !Lang.en(a);
        bar.setPadding(dp(a, 14), dp(a, 10), dp(a, 14), dp(a, 6));
        View backV = null, tileV = null;
        if (back) {
            ImageView b = new ImageView(a);
            b.setImageDrawable(Ui.tinted(a, "km_tb_back", fg(a)));
            if (!fa) b.setRotation(180); // the icon points right (Persian back)
            b.setPadding(dp(a, 12), dp(a, 12), dp(a, 12), dp(a, 12));
            b.setBackground(Ui.ripple(Ui.oval(card(a)), Ui.alpha(accent(a), 0x33)));
            b.setTag("km_back");
            b.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    a.onBackPressed();
                }
            });
            backV = b;
        }
        if (icon != null) tileV = Ui.squircleIcon(a, icon, iconColor, 44);
        TextView t = Ui.text(a, title, 23, fg(a), true);
        t.setPadding(dp(a, 12), 0, dp(a, 12), 0);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setGravity((fa ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL);
        // Mi Cloner order from the start edge: back, tile, title (in Persian the start edge is the right)
        View[] order = fa ? new View[]{t, tileV, backV} : new View[]{backV, tileV, t};
        for (View v : order) {
            if (v == null) continue;
            if (v == t) bar.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            else {
                int sz = v == backV ? 46 : 44;
                LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(a, sz), dp(a, sz));
                if (v == tileV && backV != null) {
                    if (fa) lp.rightMargin = dp(a, 12);
                    else lp.leftMargin = dp(a, 12);
                }
                bar.addView(v, lp);
            }
        }
        outer.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        if (testField(a)) outer.addView(tryField(a));
        ScrollView sv = new ScrollView(a);
        sv.setFillViewport(true);
        sv.setVerticalScrollBarEnabled(false);
        sv.setOverScrollMode(View.OVER_SCROLL_IF_CONTENT_SCROLLS);
        LinearLayout col = new LinearLayout(a);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(dp(a, 16), dp(a, 4), dp(a, 16), dp(a, 36));
        sv.addView(col);
        outer.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        a.setContentView(outer);
        return col;
    }

    /** Pages about the keyboard's look and typing get the «try it» field at the top. */
    static boolean testField(Activity a) {
        String n = a.getClass().getSimpleName();
        if (n.equals("Perf")) return false;
        if (n.equals("PrefPage")) {
            String pg = a.getIntent() == null ? null : a.getIntent().getStringExtra("page");
            return pg == null || pg.equals("look") || pg.equals("bar") || pg.equals("typing");
        }
        return !(n.equals("LockSettings") || n.equals("AboutActivity") || n.equals("HelpActivity") || n.equals("CrashLogActivity")
                || n.equals("QuickFillActivity") || n.equals("LockActivity") || n.equals("AuthActivity")
                || n.equals("AsrActivity") || n.equals("TranscribeActivity"));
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
        e.setPadding(dp(a, 18), dp(a, 13), dp(a, 18), dp(a, 13));
        e.setBackground(Glass.card(a, dp(a, 24)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(a, 16), dp(a, 4), dp(a, 16), dp(a, 10));
        e.setLayoutParams(lp);
        return e;
    }

    static int dp(Context c, float v) {
        return Ui.dp(c, v);
    }

    /** A Mi Cloner section card (title inside, 28dp corners). header/footer may be null. */
    public static LinearLayout section(LinearLayout col, String header, String footer) {
        Context c = col.getContext();
        View gap = new View(c);
        col.addView(gap, new LinearLayout.LayoutParams(1, dp(c, col.getChildCount() == 0 ? 6 : 14)));
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackground(Glass.card(c, dp(c, 28)));
        box.setPadding(0, dp(c, header != null ? 4 : 6), 0, dp(c, 6));
        box.setClipToOutline(true);
        if (header != null) {
            TextView h = Ui.text(c, header, 16, fg(c), true);
            h.setPadding(dp(c, 20), dp(c, 14), dp(c, 20), dp(c, 6));
            h.setTag("km_section_title");
            box.addView(h);
        }
        col.addView(box, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        if (footer != null) {
            TextView f = Ui.text(c, footer, 12.5f, fg2(c), false);
            f.setPadding(dp(c, 18), dp(c, 8), dp(c, 18), 0);
            f.setLineSpacing(dp(c, 2), 1f);
            col.addView(f);
        }
        return box;
    }

    /** Adds a row. icon may be null. trailing may be null (then a chevron is shown when click != null). */
    public static LinearLayout row(LinearLayout box, String icon, int color, String title, String sub, View trailing, View.OnClickListener click) {
        Context c = box.getContext();
        LinearLayout r = new LinearLayout(c);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        boolean hasSub = sub != null && sub.length() > 0;
        r.setMinimumHeight(dp(c, hasSub ? 72 : 62));
        r.setPadding(dp(c, 16), dp(c, 10), dp(c, 16), dp(c, 10));
        if (icon != null) {
            View ic = Ui.squircleIcon(c, icon, color, 44);
            r.addView(ic);
        }
        LinearLayout tx = new LinearLayout(c);
        tx.setOrientation(LinearLayout.VERTICAL);
        tx.setPadding(icon != null ? dp(c, 14) : dp(c, 4), 0, dp(c, 8), 0);
        TextView t = Ui.text(c, title, 15.5f, fg(c), false);
        tx.addView(t);
        if (sub != null && sub.length() > 0) {
            TextView s = Ui.text(c, sub, 13, fg2(c), false);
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
            ch.setImageDrawable(Ui.tinted(c, "km_s_chevron_left", fg2(c)));
            if (Lang.en(c)) ch.setRotation(180);
            r.addView(ch, new LinearLayout.LayoutParams(dp(c, 22), dp(c, 22)));
        }
        if (click != null) {
            r.setBackground(Ui.ripple(null, Ui.alpha(accent(c), 0x22)));
            r.setOnClickListener(click);
        }
        // 3.12: icon at the right in Persian, like the home list (the pages resolve LTR, so mirror by hand)
        if (!Lang.en(c)) mirror(r);
        box.addView(r, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return r;
    }

    static void mirror(LinearLayout r) {
        int n = r.getChildCount();
        View[] kids = new View[n];
        ViewGroup.LayoutParams[] lps = new ViewGroup.LayoutParams[n];
        for (int i = 0; i < n; i++) {
            kids[i] = r.getChildAt(i);
            lps[i] = kids[i].getLayoutParams();
        }
        r.removeAllViews();
        for (int i = n - 1; i >= 0; i--) r.addView(kids[i], lps[i]);
        for (View k : kids) {
            if (k instanceof LinearLayout && ((LinearLayout) k).getOrientation() == LinearLayout.VERTICAL) {
                LinearLayout tx = (LinearLayout) k;
                tx.setPadding(tx.getPaddingRight(), tx.getPaddingTop(), tx.getPaddingLeft(), tx.getPaddingBottom());
                tx.setGravity(Gravity.RIGHT);
                for (int i = 0; i < tx.getChildCount(); i++) if (tx.getChildAt(i) instanceof TextView) {
                    TextView t = (TextView) tx.getChildAt(i);
                    t.setGravity(Gravity.RIGHT);
                    t.setTextAlignment(View.TEXT_ALIGNMENT_GRAVITY);
                }
            }
        }
    }

    /** Adds a view at the end side of a row (left in Persian). */
    public static void addTrailing(LinearLayout r, View v) {
        if (Lang.en(r.getContext())) r.addView(v);
        else r.addView(v, 0);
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
            s.setThumbTintList(new ColorStateList(st, new int[]{Glass.dark(c) ? 0xFF0E1C57 : 0xFFFFFFFF, Glass.dark(c) ? 0xFF8C92A2 : 0xFFFFFFFF}));
            s.setTrackTintList(new ColorStateList(st, new int[]{accent(c), Glass.dark(c) ? 0xFF3A3F4B : 0xFFC9CEDB}));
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
        addTrailing(r, val);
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
        TextView t2 = t;
        t2.setTextColor(Ui.color(c, "km_on_primary_container", 0xFF0E1C57));
        t2.setBackground(Ui.ripple(Ui.oval(Ui.color(c, "km_primary_container", 0xFFDCE2FF)), Ui.alpha(accent(c), 0x33)));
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
