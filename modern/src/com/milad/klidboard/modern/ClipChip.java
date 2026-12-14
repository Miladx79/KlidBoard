package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Smart paste (Gboard's "recently copied" chip, FlorisBoard's clipboard suggestion), 3.8.0.
 *
 * <p>When the keyboard opens within a minute of something being copied, a strip in place of the smart bar offers
 * it: one chip with the copied text and, when found inside it, chips for just the link, e-mail, phone number or
 * code. A tap pastes into the field; × or a minute without use hides it, and the same text is never offered twice.
 * Sensitive clips (passwords, marked by the app) and anything copied in incognito are never offered.
 */
public final class ClipChip extends LinearLayout {
    static final String TAG = "km_clip_chip";
    private static final long WINDOW_MS = 60000;
    private static WeakReference<ClipChip> sBar = new WeakReference<ClipChip>(null);
    private static String sSeen;

    static boolean enabled(Context c) {
        return android.preference.PreferenceManager.getDefaultSharedPreferences(c).getBoolean("km_clip_chip", true);
    }

    static boolean active() {
        ClipChip b = sBar.get();
        return b != null && b.getParent() != null;
    }

    /** Called when the keyboard is shown. */
    static void maybeShow(InputMethodService ims) {
        try {
            if (ims == null || active() || TranslateBar.active() || EmojiSearch.active()) return;
            if (!enabled(ims) || !Modern.learningAllowed()) return;
            ClipboardManager cm = (ClipboardManager) ims.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = cm == null ? null : cm.getPrimaryClip();
            if (clip == null || clip.getItemCount() == 0) return;
            ClipDescription d = clip.getDescription();
            if (d != null && Build.VERSION.SDK_INT >= 24) {
                PersistableBundle x = d.getExtras();
                if (x != null && x.getBoolean("android.content.extra.IS_SENSITIVE", false)) return;
            }
            long age = Modern.clipAge();
            if (d != null && Build.VERSION.SDK_INT >= 26 && d.getTimestamp() > 0) {
                long ts = d.getTimestamp();
                age = Math.min(age, Math.min(Math.abs(System.currentTimeMillis() - ts), Math.abs(SystemClock.elapsedRealtime() - ts)));
            }
            if (age > WINDOW_MS) return;
            CharSequence cs = clip.getItemAt(0).coerceToText(ims);
            String text = cs == null ? "" : cs.toString();
            if (text.trim().length() == 0 || text.equals(sSeen)) return;
            show(ims, text);
        } catch (Throwable ignored) {
        }
    }

    static ClipChip show(InputMethodService ims, String text) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        ViewParent rp = frame == null ? null : frame.getParent();
        if (!(rp instanceof LinearLayout)) return null;
        close(false);
        LinearLayout root = (LinearLayout) rp;
        ClipChip bar = new ClipChip(ims, Palette.get(ims), text);
        bar.setTag(TAG);
        root.addView(bar, root.indexOfChild(frame), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,
                Ui.dp(ims, 46)));
        sBar = new WeakReference<ClipChip>(bar);
        Modern.hideBarForTranslate(true);
        return bar;
    }

    /** @param seen true: never offer this text again. */
    static void close(boolean seen) {
        ClipChip b = sBar.get();
        sBar = new WeakReference<ClipChip>(null);
        if (b == null) return;
        if (seen) sSeen = b.text;
        b.removeCallbacks(b.timeout);
        ViewParent p = b.getParent();
        if (p instanceof ViewGroup) ((ViewGroup) p).removeView(b);
        if (!TranslateBar.active() && !EmojiSearch.active()) Modern.hideBarForTranslate(false);
    }

    /** The pieces worth their own chip: links, e-mails, phone numbers and codes (4–8 digits). */
    static LinkedHashSet<String> parts(String text) {
        LinkedHashSet<String> out = new LinkedHashSet<String>();
        String t = toLatinDigits(text);
        for (Pattern p : new Pattern[] {Patterns.WEB_URL, Patterns.EMAIL_ADDRESS}) {
            Matcher m = p.matcher(t);
            while (m.find() && out.size() < 4) {
                String g = m.group();
                if (g.length() >= 6 && (g.contains(".") || g.contains("@"))) out.add(g);
            }
        }
        Matcher m = Pattern.compile("(?<![\\d+])(\\+?\\d[\\d \\-]{8,15}\\d)(?!\\d)").matcher(t);
        while (m.find() && out.size() < 5) out.add(m.group(1).replaceAll("[ \\-]", ""));
        m = Pattern.compile("(?<!\\d)(\\d{4,8})(?!\\d)").matcher(t);
        while (m.find() && out.size() < 6) {
            String g = m.group(1);
            boolean inside = false;
            for (String o : out) if (o.contains(g)) inside = true;
            if (!inside) out.add(g);
        }
        out.remove(text.trim());
        return out;
    }

    private static String toLatinDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '۰' && c <= '۹') c = (char) ('0' + (c - '۰'));
            else if (c >= '٠' && c <= '٩') c = (char) ('0' + (c - '٠'));
            b.append(c);
        }
        return b.toString();
    }

    // ------------------------------------------------------------------ instance
    private final InputMethodService ims;
    private final Palette pal;
    final String text;
    private final Runnable timeout = new Runnable() {
        @Override public void run() {
            close(true);
        }
    };

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private ClipChip(InputMethodService ims, Palette pal, String text) {
        super(ims);
        this.ims = ims;
        this.pal = pal;
        this.text = text;
        setGravity(Gravity.CENTER_VERTICAL);
        setBackgroundColor(pal.surface);
        setPadding(dp(6), dp(4), dp(4), dp(4));
        setClickable(true);
        HorizontalScrollView hs = new HorizontalScrollView(ims);
        hs.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(ims);
        row.setGravity(Gravity.CENTER_VERTICAL);
        hs.addView(row);
        row.addView(chip(text, true));
        for (String p : parts(text)) row.addView(chip(p, false));
        // 3.14: a message in another language (or Finglish) → translate it right here
        if (foreign(text)) row.addView(translateChip(text));
        addView(hs, new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        ImageView x = new ImageView(ims);
        x.setScaleType(ImageView.ScaleType.CENTER);
        x.setImageDrawable(Ui.tinted(ims, "km_ic_close", Contrast.ensure(pal.onSurface, pal.surface, 4.5)));
        x.setBackground(pal.clear(ims, 18));
        x.setTag("clipchip_close");
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                close(true);
            }
        });
        addView(x, new LayoutParams(dp(38), dp(38)));
        postDelayed(timeout, WINDOW_MS);
        Lang.apply(this);
    }

    /** Mostly letters that are not Persian/Arabic script (and more than one word, or a long word). */
    static boolean foreign(String t) {
        int latin = 0, fa = 0, other = 0;
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if (!Character.isLetter(ch)) continue;
            if (ch >= 0x0600 && ch <= 0x06FF || ch >= 0xFB50 && ch <= 0xFEFF) fa++;
            else if (ch < 0x0250) latin++;
            else other++;
        }
        int letters = latin + fa + other;
        return letters >= 4 && fa * 3 < letters && !t.trim().matches("(?is)(https?://|www\\.)\\S+") && !t.contains("@");
    }

    private View translateChip(final String value) {
        LinearLayout c = new LinearLayout(getContext());
        c.setGravity(Gravity.CENTER_VERTICAL);
        c.setPadding(dp(10), 0, dp(12), 0);
        c.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(17)), pal.ripple));
        ImageView ic = new ImageView(getContext());
        ic.setImageDrawable(Ui.tinted(getContext(), "km_s_translate", pal.onSurface));
        c.addView(ic, new LayoutParams(dp(18), dp(18)));
        TextView t = Ui.text(getContext(), Lang.t("ترجمه"), 13.5f, pal.onSurface, true);
        t.setPadding(dp(6), 0, 0, 0);
        c.addView(t);
        c.setTag("clipchip_translate");
        c.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                close(true);
                TranslateBar tb = TranslateBar.open(ims);
                if (tb != null) {
                    if ("fng".equals(tb.from)) tb.from = "auto";
                    tb.fromClipboard();
                }
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(34));
        lp.setMargins(dp(3), 0, dp(3), 0);
        c.setLayoutParams(lp);
        return c;
    }

    private View chip(final String value, boolean main) {
        LinearLayout c = new LinearLayout(getContext());
        c.setGravity(Gravity.CENTER_VERTICAL);
        c.setPadding(dp(10), 0, dp(12), 0);
        int bg = main ? pal.primaryContainer : pal.surfaceVariant;
        int fg = main ? pal.onPrimaryContainer : pal.onSurface;
        c.setBackground(Ui.ripple(Ui.round(bg, dp(17)), pal.ripple));
        ImageView ic = new ImageView(getContext());
        ic.setImageDrawable(Ui.tinted(getContext(), main ? "km_s_content_paste" : "km_s_content_copy", fg));
        c.addView(ic, new LayoutParams(dp(18), dp(18)));
        String shown = value.replace('\n', ' ').trim();
        if (shown.length() > 28) shown = shown.substring(0, 27) + "…";
        TextView t = Ui.text(getContext(), shown, 13.5f, fg, main);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setPadding(dp(6), 0, 0, 0);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        c.addView(t);
        c.setTag(main ? "clipchip_main" : "clipchip_part");
        c.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic != null) ic.commitText(value, 1);
                android.util.Log.i("KBTEST", "clipchip pasted " + value.length());
                close(true);
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(34));
        lp.setMargins(dp(3), 0, dp(3), 0);
        c.setLayoutParams(lp);
        return c;
    }
}
