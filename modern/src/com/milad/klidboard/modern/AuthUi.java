package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** 3.17: pieces shared by the authenticator page and its keyboard panel. */
final class AuthUi {
    private AuthUi() {}

    static final int[] AVATAR = {0xFF2E4AA8, 0xFF14A39A, 0xFFF0A43A, 0xFFE5487D, 0xFF7C4DFF, 0xFF2E7DF6, 0xFF34A853, 0xFFE5484D, 0xFF00897B, 0xFF5C6BC0};

    /** Brand badge / user photo, else a coloured circle with the first letter (Google Authenticator style). */
    static View avatar(Context c, AuthStore.Account a, int sizeDp) {
        View v = null;
        try {
            v = Brands.itemIcon(c, AuthStore.CAT, a.item, sizeDp);
        } catch (Throwable ignored) {
        }
        if (v != null) return v;
        String name = a.issuer().length() > 0 ? a.issuer() : a.title();
        String letter = name.length() > 0 ? name.substring(0, name.offsetByCodePoints(0, 1)).toUpperCase() : "?";
        int col = AVATAR[Math.abs(name.toLowerCase().hashCode()) % AVATAR.length];
        TextView t = Ui.text(c, letter, sizeDp * 0.42f, 0xFFFFFFFF, true);
        t.setGravity(Gravity.CENTER);
        t.setIncludeFontPadding(false);
        t.setBackground(Ui.oval(col));
        t.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(c, sizeDp), Ui.dp(c, sizeDp)));
        return t;
    }

    /** «123 456» always with Latin digits, isolated left-to-right so Persian text never flips its halves. */
    static String show(String code) {
        if (code == null) return "— —";
        return "\u2066" + Totp.pretty(code) + "\u2069";
    }

    static String hidden(int digits) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < digits; i++) b.append('•');
        return show(b.toString());
    }

    static Typeface mono() {
        return Typeface.create("sans-serif-medium", Typeface.NORMAL);
    }

    /** Google Authenticator's countdown pie: a ring that empties, red in the last seconds. */
    static final class Ring extends View {
        float frac = 1f;
        int seconds = 30;
        int track, fill, warn, text;
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        final RectF r = new RectF();

        Ring(Context c, int track, int fill, int warn, int text) {
            super(c);
            this.track = track;
            this.fill = fill;
            this.warn = warn;
            this.text = text;
        }

        void set(float f, int s) {
            frac = f;
            seconds = s;
            invalidate();
        }

        @Override protected void onDraw(Canvas c) {
            float d = getResources().getDisplayMetrics().density, sw = 3.2f * d;
            float sz = Math.min(getWidth(), getHeight());
            r.set((getWidth() - sz) / 2 + sw, (getHeight() - sz) / 2 + sw, (getWidth() + sz) / 2 - sw, (getHeight() + sz) / 2 - sw);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(sw);
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setColor(track);
            c.drawOval(r, p);
            boolean low = seconds <= 5;
            p.setColor(low ? warn : fill);
            c.drawArc(r, -90, -360f * frac, false, p);
            p.setStyle(Paint.Style.FILL);
            p.setColor(low ? warn : text);
            p.setTextSize(11.5f * d);
            p.setTypeface(Typeface.DEFAULT_BOLD);
            p.setTextAlign(Paint.Align.CENTER);
            String s = String.valueOf(seconds);
            c.drawText(s, getWidth() / 2f, getHeight() / 2f - (p.descent() + p.ascent()) / 2, p);
        }
    }

    /**
     * One account: avatar · issuer / account · big code (+ next code) · ring or ↻.
     * Colours come from the caller (app page or keyboard palette).
     */
    static final class Row extends LinearLayout {
        final AuthStore.Account acc;
        final TextView code, next, title, sub;
        final Ring ring;
        final ImageView refresh;
        final int fg, fg2, accent, warn;
        boolean revealed;
        long revealUntil;
        final boolean compact;

        Row(Context c, AuthStore.Account a, int fg, int fg2, int accent, int warn, int track, boolean compact) {
            super(c);
            acc = a;
            this.fg = fg;
            this.fg2 = fg2;
            this.accent = accent;
            this.warn = warn;
            this.compact = compact;
            setGravity(Gravity.CENTER_VERTICAL);
            setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
            int dp = Ui.dp(c, 1);
            setPadding(14 * dp, (compact ? 8 : 14) * dp, 14 * dp, (compact ? 8 : 14) * dp);
            boolean fa = !Lang.en(c);

            View av = avatar(c, a, compact ? 38 : 44);
            LinearLayout tx = new LinearLayout(c);
            tx.setOrientation(VERTICAL);
            tx.setPadding(12 * dp, 0, 12 * dp, 0);
            title = Ui.text(c, a.title(), compact ? 13.5f : 14.5f, fg, true);
            title.setSingleLine(true);
            title.setEllipsize(TextUtils.TruncateAt.END);
            sub = Ui.text(c, a.sub(), 12, fg2, false);
            sub.setSingleLine(true);
            sub.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            code = Ui.text(c, "", compact ? 25 : 31, accent, true);
            code.setTypeface(mono());
            code.setLetterSpacing(0.06f);
            code.setSingleLine(true);
            code.setIncludeFontPadding(false);
            code.setTag("auth_code");
            next = Ui.text(c, "", 11.5f, fg2, false);
            next.setVisibility(GONE);
            int g = fa ? Gravity.RIGHT : Gravity.LEFT;
            for (TextView t : new TextView[]{title, sub, code, next}) t.setGravity(g);
            tx.addView(title);
            if (a.sub().length() > 0) tx.addView(sub);
            LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            clp.topMargin = (compact ? 2 : 6) * dp;
            tx.addView(code, clp);
            tx.addView(next);

            FrameLayout side = new FrameLayout(c);
            ring = new Ring(c, track, accent, warn, fg2);
            refresh = new ImageView(c);
            refresh.setImageDrawable(Ui.tinted(c, "km_s_refresh", accent));
            refresh.setScaleType(ImageView.ScaleType.CENTER);
            refresh.setBackground(Ui.ripple(Ui.oval(Ui.alpha(accent, 0x22)), Ui.alpha(accent, 0x44)));
            refresh.setTag("auth_hotp_next");
            side.addView(a.spec.hotp() ? refresh : ring, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            View[] order = fa ? new View[]{side, tx, av} : new View[]{av, tx, side};
            for (View v : order) {
                if (v == tx) addView(tx, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                else if (v == side) addView(side, new LayoutParams((compact ? 34 : 40) * dp, (compact ? 34 : 40) * dp));
                else addView(v);
            }
            tick(System.currentTimeMillis());
        }

        boolean hide() {
            return AuthStore.hideCodes(getContext()) && !(revealed && System.currentTimeMillis() < revealUntil);
        }

        void reveal() {
            revealed = true;
            revealUntil = System.currentTimeMillis() + 15_000L;
            tick(System.currentTimeMillis());
        }

        String current() {
            return Totp.code(acc.spec, System.currentTimeMillis());
        }

        void tick(long now) {
            Totp.Spec s = acc.spec;
            String cur = Totp.code(s, now);
            code.setText(hide() ? hidden(s.digits) : show(cur));
            if (s.hotp()) {
                code.setTextColor(accent);
                next.setVisibility(GONE);
                return;
            }
            int left = Totp.left(s, now);
            ring.set(Totp.fraction(s, now), left);
            code.setTextColor(left <= 5 && !hide() ? warn : accent);
            boolean showNext = !hide() && AuthStore.showNext(getContext()) && left <= 10;
            if (showNext) {
                next.setText(Lang.t("کد بعدی") + "  " + show(Totp.next(s, now)));
                next.setVisibility(VISIBLE);
            } else next.setVisibility(GONE);
        }
    }
}
