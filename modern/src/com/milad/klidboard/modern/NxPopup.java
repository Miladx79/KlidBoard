package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Persistent popup panel for long-pressing the comma key (multi popup, matching v3.19.0 popup_multi)
 * and the period key (Persian diacritics + punctuation, matching v3.19.0 popup_erab).
 * Stays open after lifting the finger until the user closes it with × or taps outside.
 */
public final class NxPopup extends FrameLayout {
    static final String TAG = "nx_popup";
    public static final int TYPE_MULTI = 1;
    public static final int TYPE_ERAB = 2;

    static void show(final NxIme ims, final FrameLayout frame, int type, boolean fa, NxLook.Theme theme) {
        if (frame == null) return;
        closeIfOpen(frame);
        NxPopup p = new NxPopup(ims, frame, type, fa, theme);
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    static boolean closeIfOpen(FrameLayout frame) {
        if (frame == null) return false;
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return true;
        }
        return false;
    }

    static boolean isOpen(FrameLayout frame) {
        return frame != null && frame.findViewWithTag(TAG) != null;
    }

    private final NxIme ims;
    private final FrameLayout frame;
    private final NxLook.Theme theme;
    private final int bg, fg, fgSub, cellBg, ripple, accentBg, accentFg;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private NxPopup(NxIme ims, FrameLayout frame, int type, boolean fa, NxLook.Theme theme) {
        super(ims);
        this.ims = ims;
        this.frame = frame;
        this.theme = theme;

        setLayoutDirection(LAYOUT_DIRECTION_LTR);
        boolean dark = theme != null && theme.dark;
        int baseBg = theme == null ? 0xFF1A1B1E : NxLook.opaque(theme.key == 0 ? theme.bg : theme.key, theme.bg);
        this.bg = dark ? NxLook.darken(baseBg | 0xFF000000, 0.35f) | 0xFF000000 : 0xFAFFFFFF;
        this.fg = dark ? 0xFFFFFFFF : 0xFF14171F;
        this.fgSub = dark ? 0xFFD0D4DC : 0xFF3E4452;
        this.cellBg = dark ? 0x1AFFFFFF : 0x0F000000;
        this.ripple = dark ? 0x33FFFFFF : 0x22000000;
        this.accentBg = theme != null ? (theme.accent | 0xFF000000) : Ui.LAPIS;
        this.accentFg = theme != null ? (theme.accentText | 0xFF000000) : 0xFFFFFFFF;

        // Tapping anywhere outside the card dismisses the popup cleanly.
        setBackgroundColor(0x33000000);
        setClickable(true);
        setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                dismiss();
            }
        });

        LinearLayout card = new LinearLayout(ims);
        card.setLayoutDirection(LAYOUT_DIRECTION_LTR);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setClickable(true);
        GradientDrawable cardBg = new GradientDrawable();
        cardBg.setColor(bg);
        cardBg.setCornerRadius(dp(16));
        cardBg.setStroke(dp(1), dark ? 0x28FFFFFF : 0x18000000);
        card.setBackground(cardBg);
        card.setPadding(dp(6), dp(6), dp(6), dp(6));
        if (android.os.Build.VERSION.SDK_INT >= 21) card.setElevation(dp(8));

        LinearLayout rows = new LinearLayout(ims);
        rows.setOrientation(LinearLayout.VERTICAL);
        if (type == TYPE_MULTI) {
            buildMulti(rows, fa);
        } else {
            buildErab(rows, fa);
        }

        // Circular × close button (v3.19.0 style: high contrast circle on the side).
        FrameLayout closeWrap = new FrameLayout(ims);
        closeWrap.setPadding(dp(6), dp(4), dp(4), dp(4));
        ImageView closeBtn = new ImageView(ims);
        closeBtn.setTag("nx_popup:close");
        closeBtn.setContentDescription(Lang.t("بستن"));
        GradientDrawable closeBg = new GradientDrawable();
        closeBg.setShape(GradientDrawable.OVAL);
        closeBg.setColor(dark ? 0xFFFFFFFF : 0xFF1F2430);
        closeBtn.setBackground(Ui.ripple(closeBg, dark ? 0x33000000 : 0x33FFFFFF));
        closeBtn.setImageDrawable(Ui.tinted(ims, "km_ic_close", dark ? 0xFF111111 : 0xFFFFFFFF));
        closeBtn.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int cp = dp(6);
        closeBtn.setPadding(cp, cp, cp, cp);
        closeBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                dismiss();
            }
        });
        FrameLayout.LayoutParams clp = new FrameLayout.LayoutParams(dp(30), dp(30));
        clp.gravity = Gravity.CENTER;
        closeWrap.addView(closeBtn, clp);

        if (type == TYPE_ERAB) {
            card.addView(closeWrap, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
            card.addView(rows, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        } else {
            card.addView(rows, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            card.addView(closeWrap, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
        }

        int screenW = getResources().getDisplayMetrics().widthPixels;
        int maxCardW = Math.min(screenW - dp(12), dp(type == TYPE_MULTI ? 350 : 340));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(maxCardW, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.gravity = Gravity.BOTTOM | (type == TYPE_ERAB ? Gravity.RIGHT : Gravity.LEFT);
        lp.leftMargin = dp(6);
        lp.rightMargin = dp(6);
        lp.bottomMargin = dp(NxLook.bottomPadDp(ims) + NxLook.rowDp(ims) + 4);
        addView(card, lp);
    }

    private void dismiss() {
        frame.removeView(this);
    }

    private void buildMulti(LinearLayout rows, boolean fa) {
        // Row 1: < > / \ ( ) 123
        LinearLayout r1 = makeRow();
        String[] s1 = {"<", ">", "/", "\\", "(", ")"};
        for (String s : s1) addTextCell(r1, s, s, false, false);
        addActionCell(r1, "123", null, true, new Runnable() {
            @Override public void run() {
                dismiss();
                ims.onSpecial(NxLayout.NUM_PAD);
            }
        });
        rows.addView(r1);

        // Row 2: ، ؟ ! ` | @ (or English equivalents)
        LinearLayout r2 = makeRow();
        String[] s2 = fa ? new String[]{"،", "؟", "!", "`", "|", "@"} : new String[]{",", "?", "!", "`", "|", "@"};
        for (String s : s2) addTextCell(r2, s, s, false, false);
        rows.addView(r2);

        // Row 3: clipboard, voice, emoji, settings, tatweel (FA) / ; : (EN)
        LinearLayout r3 = makeRow();
        addIconActionCell(r3, "km_nx_clip", "clip", new Runnable() {
            @Override public void run() {
                dismiss();
                ims.onTool("clip");
            }
        });
        addIconActionCell(r3, "km_nx_mic", "voice", new Runnable() {
            @Override public void run() {
                dismiss();
                ims.onTool("voice");
            }
        });
        addIconActionCell(r3, "km_nx_emoji", "emoji", new Runnable() {
            @Override public void run() {
                dismiss();
                ims.onTool("emoji");
            }
        });
        addIconActionCell(r3, "km_nx_gear", "settings", new Runnable() {
            @Override public void run() {
                dismiss();
                ims.menuAction("settings");
            }
        });
        if (fa) {
            addTextCell(r3, "بـ", "\u0640", false, false);
        } else {
            addTextCell(r3, ";", ";", false, false);
            addTextCell(r3, ":", ":", false, false);
        }
        rows.addView(r3);
    }

    private void buildErab(LinearLayout rows, boolean fa) {
        if (fa) {
            // Exact 12 diacritics from v3.19.0 popup_erab.xml + e.smali
            LinearLayout r1 = makeRow();
            String[] d1 = {"\u0656", "\u0670", "\u0654", "\u064C", "\u064D", "\u064B"};
            for (String s : d1) addTextCell(r1, s, s, true, false);
            rows.addView(r1);

            LinearLayout r2 = makeRow();
            String[] d2 = {"\u0653", "\u0652", "\u0651", "\u064F", "\u0650", "\u064E"};
            for (String s : d2) addTextCell(r2, s, s, true, false);
            rows.addView(r2);

            // Punctuation row so nothing from v3.24.4 is lost
            LinearLayout r3 = makeRow();
            String[] p3 = {".", "؟", "!", "…", ":", "-", "_"};
            for (String s : p3) addTextCell(r3, s, s, false, false);
            rows.addView(r3);
        } else {
            LinearLayout r1 = makeRow();
            String[] p1 = {".", "?", "!", "…", ":", "-", "_"};
            for (String s : p1) addTextCell(r1, s, s, false, false);
            rows.addView(r1);

            LinearLayout r2 = makeRow();
            String[] p2 = {"/", ",", ";", "\"", "'", "@"};
            for (String s : p2) addTextCell(r2, s, s, false, false);
            rows.addView(r2);
        }
    }

    private LinearLayout makeRow() {
        LinearLayout r = new LinearLayout(getContext());
        r.setOrientation(LinearLayout.HORIZONTAL);
        r.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42));
        lp.setMargins(0, dp(2), 0, dp(2));
        r.setLayoutParams(lp);
        return r;
    }

    private Drawable cellBgDrawable(boolean accent) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(accent ? accentBg : cellBg);
        g.setCornerRadius(dp(10));
        return Ui.ripple(g, ripple);
    }

    private void addTextCell(LinearLayout row, String label, final String insert, boolean combining, boolean accent) {
        View v;
        if (combining) {
            v = new DiacriticView(getContext(), label, accent ? accentFg : fg);
        } else {
            TextView tv = new TextView(getContext());
            tv.setText(label);
            tv.setTypeface(NxLook.font(getContext()));
            tv.setTextSize(label.length() > 2 ? 13 : 19);
            tv.setTextColor(accent ? accentFg : fg);
            tv.setGravity(Gravity.CENTER);
            tv.setSingleLine(true);
            tv.setIncludeFontPadding(false);
            v = tv;
        }
        v.setBackground(cellBgDrawable(accent));
        v.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View view) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                ims.onText(insert);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        row.addView(v, lp);
    }

    private void addActionCell(LinearLayout row, String label, String tag, boolean accent, final Runnable run) {
        TextView tv = new TextView(getContext());
        tv.setText(label);
        tv.setTypeface(NxLook.font(getContext()), android.graphics.Typeface.BOLD);
        tv.setTextSize(13);
        tv.setTextColor(accent ? accentFg : fg);
        tv.setGravity(Gravity.CENTER);
        tv.setSingleLine(true);
        if (tag != null) tv.setTag("nx_popup:" + tag);
        tv.setBackground(cellBgDrawable(accent));
        tv.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View view) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                run.run();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1.2f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        row.addView(tv, lp);
    }

    private void addIconActionCell(LinearLayout row, String icon, String tag, final Runnable run) {
        ImageView iv = new ImageView(getContext());
        iv.setImageDrawable(Ui.tinted(getContext(), icon, fgSub));
        iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int pad = dp(9);
        iv.setPadding(pad, pad, pad, pad);
        iv.setTag("nx_popup:" + tag);
        iv.setBackground(cellBgDrawable(false));
        iv.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View view) {
                view.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                run.run();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        row.addView(iv, lp);
    }

    /** Renders a combining Persian diacritic cleanly over a subtle dotted circle guide. */
    private static final class DiacriticView extends View {
        private final String mark;
        private final int color;
        private final Paint guide = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);

        DiacriticView(Context c, String mark, int color) {
            super(c);
            this.mark = mark;
            this.color = color;
            float d = c.getResources().getDisplayMetrics().density;
            guide.setStyle(Paint.Style.STROKE);
            guide.setStrokeWidth(1.2f * d);
            guide.setColor(NxLook.argb(0x66, color));
            guide.setPathEffect(new DashPathEffect(new float[]{2f * d, 2.2f * d}, 0));
            text.setTypeface(NxLook.font(c));
            text.setColor(color);
            text.setTextAlign(Paint.Align.CENTER);
            text.setTextSize(22f * d);
        }

        @Override protected void onDraw(Canvas c) {
            float cx = getWidth() / 2f, cy = getHeight() / 2f;
            float rad = Math.min(getWidth(), getHeight()) * 0.24f;
            c.drawCircle(cx, cy, rad, guide);
            c.drawText(mark, cx, cy - (text.descent() + text.ascent()) / 2f, text);
        }
    }
}
