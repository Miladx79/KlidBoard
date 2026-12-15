package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.inputmethodservice.InputMethodService;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.14: «کلیپ‌بورد» – a Gboard-style clipboard page over the keys (the smart bar's clipboard button).
 *
 * <p>Cards in two columns (pinned first), filters (all · pinned · links · numbers & codes), tap to paste,
 * long-press for pin / copy / delete, «پاک کردن» keeps pinned items. Unpinned items can expire on their own
 * (pref km_clip_expire). History lives in the same "ClipBoard" prefs (cp_1..cp_100) the watcher fills; pins in
 * km_pins (JSON) so they survive being pushed out of the 100, copy times in km_times.
 */
public final class ClipPanel extends LinearLayout {
    static final String TAG = "km_clip_panel";
    static final String P = "ClipBoard";

    private final InputMethodService ims;
    private final Palette pal;
    private final LinearLayout list;
    private final LinearLayout filters;
    private String filter = "all";
    private String armed;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    static boolean enabled(Context c) {
        return !"classic".equals(PreferenceManager.getDefaultSharedPreferences(c).getString("km_clip_style", "modern"));
    }

    static ClipPanel open(InputMethodService ims) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (ims == null || frame == null) return null;
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return null;
        }
        ToolsPanel.closeIfOpen();
        InfoPanel.closeIfOpen();
        SavedPanel.closeIfOpen();
        VoicePanel.closeIfOpen();
        ClipPanel p = new ClipPanel(ims, Palette.get(ims));
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(p);
        return p;
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    static ClipPanel current() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View v = frame == null ? null : frame.findViewWithTag(TAG);
        return v instanceof ClipPanel ? (ClipPanel) v : null;
    }

    private ClipPanel(InputMethodService ims, Palette pal) {
        super(ims);
        this.ims = ims;
        this.pal = pal;
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(8), dp(4), dp(8), dp(6));
        expire(ims);

        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView x = icon("km_ic_close", "clip:close");
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                closeIfOpen();
            }
        });
        TextView title = Ui.text(ims, Lang.t("کلیپ‌بورد"), 16, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        TextView clear = Ui.text(ims, Lang.t("پاک کردن"), 13, pal.primaryText, true);
        clear.setTag("clip:clear");
        clear.setGravity(Gravity.CENTER);
        clear.setPadding(dp(12), 0, dp(12), 0);
        clear.setBackground(pal.clear(ims, 16));
        clear.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                if (!"clear".equals(armed)) {
                    armed = "clear";
                    ((TextView) v).setText(Lang.t("مطمئنی؟ دوباره بزن"));
                    return;
                }
                clearUnpinned(getContext());
                armed = null;
                ((TextView) v).setText(Lang.t("پاک کردن"));
                fill();
            }
        });
        if (Lang.en()) {
            head.addView(clear, new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(34)));
            head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            head.addView(x, new LayoutParams(dp(42), dp(42)));
        } else {
            head.addView(x, new LayoutParams(dp(42), dp(42)));
            head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            head.addView(clear, new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(34)));
        }
        addView(head, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)));

        // 3.15: the four filters share the whole row (no empty space beside them)
        filters = new LinearLayout(ims);
        filters.setPadding(0, dp(2), 0, dp(2));
        addView(filters, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));

        ScrollView sv = new ScrollView(ims);
        sv.setVerticalScrollBarEnabled(false);
        list = new LinearLayout(ims);
        list.setOrientation(VERTICAL);
        sv.addView(list, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        fill();
    }

    private ImageView icon(String name, String tag) {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setBackground(pal.clear(getContext(), 21));
        iv.setImageDrawable(Ui.tinted(getContext(), name, pal.onSurface));
        iv.setTag(tag);
        return iv;
    }

    private static void tap(View v) {
        try {
            v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ data
    static List<String> history(Context c) {
        SharedPreferences sp = c.getSharedPreferences(P, 0);
        List<String> out = new ArrayList<String>();
        for (int i = 1; i <= 100; i++) {
            String s = sp.getString("cp_" + i, "");
            if (s.length() > 0 && !out.contains(s)) out.add(s);
        }
        return out;
    }

    static List<String> pins(Context c) {
        List<String> out = new ArrayList<String>();
        try {
            org.json.JSONArray a = new org.json.JSONArray(c.getSharedPreferences(P, 0).getString("km_pins", "[]"));
            for (int i = 0; i < a.length(); i++) out.add(a.getString(i));
        } catch (Throwable ignored) {
        }
        return out;
    }

    static void savePins(Context c, List<String> pins) {
        org.json.JSONArray a = new org.json.JSONArray();
        for (String s : pins) a.put(s);
        c.getSharedPreferences(P, 0).edit().putString("km_pins", a.toString()).apply();
    }

    static long time(Context c, String text) {
        try {
            return new org.json.JSONObject(c.getSharedPreferences(P, 0).getString("km_times", "{}")).optLong(String.valueOf(text.hashCode()), 0);
        } catch (Throwable t) {
            return 0;
        }
    }

    /** Called by the clipboard watcher for every new copy. */
    static void stamp(Context c, String text) {
        try {
            SharedPreferences sp = c.getSharedPreferences(P, 0);
            org.json.JSONObject o = new org.json.JSONObject(sp.getString("km_times", "{}"));
            o.put(String.valueOf(text.hashCode()), System.currentTimeMillis());
            if (o.length() > 150) {
                // keep only the entries still in the history or pinned
                java.util.Set<String> keep = new java.util.HashSet<String>();
                for (String s : history(c)) keep.add(String.valueOf(s.hashCode()));
                for (String s : pins(c)) keep.add(String.valueOf(s.hashCode()));
                org.json.JSONObject n = new org.json.JSONObject();
                java.util.Iterator<String> it = o.keys();
                while (it.hasNext()) {
                    String k = it.next();
                    if (keep.contains(k)) n.put(k, o.get(k));
                }
                o = n;
            }
            sp.edit().putString("km_times", o.toString()).apply();
        } catch (Throwable ignored) {
        }
    }

    static void remove(Context c, String text) {
        SharedPreferences sp = c.getSharedPreferences(P, 0);
        List<String> h = history(c);
        h.remove(text);
        SharedPreferences.Editor e = sp.edit();
        for (int i = 1; i <= 100; i++) e.putString("cp_" + i, i <= h.size() ? h.get(i - 1) : "");
        e.apply();
        List<String> p = pins(c);
        if (p.remove(text)) savePins(c, p);
    }

    /** 3.15: an edited entry takes the old one's place (history and pins). */
    static void replace(Context c, String old, String now) {
        if (now == null || now.trim().length() == 0 || now.equals(old)) return;
        List<String> h = history(c);
        int at = h.indexOf(old);
        if (at >= 0) h.set(at, now);
        else h.add(0, now);
        SharedPreferences.Editor e = c.getSharedPreferences(P, 0).edit();
        for (int i = 1; i <= 100; i++) e.putString("cp_" + i, i <= h.size() ? h.get(i - 1) : "");
        e.apply();
        List<String> p = pins(c);
        int pi = p.indexOf(old);
        if (pi >= 0) {
            p.set(pi, now);
            savePins(c, p);
        }
    }

    static void clearUnpinned(Context c) {
        SharedPreferences.Editor e = c.getSharedPreferences(P, 0).edit();
        for (int i = 1; i <= 100; i++) e.putString("cp_" + i, "");
        e.apply();
    }

    /** Drops unpinned items older than km_clip_expire (never / 1h / 1d / 7d). */
    static void expire(Context c) {
        String v = PreferenceManager.getDefaultSharedPreferences(c).getString("km_clip_expire", "never");
        long max = "1h".equals(v) ? 3600_000L : "1d".equals(v) ? 86_400_000L : "7d".equals(v) ? 7 * 86_400_000L : 0;
        if (max == 0) return;
        long now = System.currentTimeMillis();
        List<String> pins = pins(c);
        boolean changed = false;
        List<String> keep = new ArrayList<String>();
        for (String s : history(c)) {
            long t = time(c, s);
            if (!pins.contains(s) && t > 0 && now - t > max) changed = true;
            else keep.add(s);
        }
        if (!changed) return;
        SharedPreferences.Editor e = c.getSharedPreferences(P, 0).edit();
        for (int i = 1; i <= 100; i++) e.putString("cp_" + i, i <= keep.size() ? keep.get(i - 1) : "");
        e.apply();
    }

    static boolean isLink(String s) {
        return s.matches("(?is)\\s*(https?://|www\\.)\\S+\\s*");
    }

    static boolean isCode(String s) {
        String t = s.trim().replace(" ", "").replace("-", "");
        return t.length() >= 3 && t.length() <= 34 && t.matches("[0-9۰-۹٠-٩+]+");
    }

    // ------------------------------------------------------------------ UI
    void fill() {
        List<String> pins = pins(getContext());
        List<String> all = new ArrayList<String>(pins);
        for (String s : history(getContext())) if (!all.contains(s)) all.add(s);
        int nPins = pins.size(), nLinks = 0, nCodes = 0;
        for (String s : all) {
            if (isLink(s)) nLinks++;
            if (isCode(s)) nCodes++;
        }
        filters.removeAllViews();
        String[][] fs = {{"all", "همه", String.valueOf(all.size())}, {"pin", "سنجاق‌شده", String.valueOf(nPins)},
                {"link", "لینک‌ها", String.valueOf(nLinks)}, {"code", "عدد و کد", String.valueOf(nCodes)}};
        for (final String[] f : fs) {
            boolean on = f[0].equals(filter);
            boolean some = !"0".equals(f[2]);
            TextView t = Ui.text(getContext(), Lang.t(f[1]) + (some ? "  " + Lang.digits(f[2]) : ""), 12.5f, on ? pal.onPrimaryContainer : pal.onSurface, on);
            t.setGravity(Gravity.CENTER);
            t.setSingleLine(true);
            t.setEllipsize(TextUtils.TruncateAt.END);
            t.setPadding(dp(4), 0, dp(4), 0);
            t.setTag("clip:f:" + f[0]);
            t.setBackground(Ui.ripple(Ui.round(on ? pal.primaryContainer : pal.surfaceVariant, dp(15)), pal.ripple));
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    filter = f[0];
                    fill();
                }
            });
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, "pin".equals(f[0]) ? 1.25f : 1f);
            lp.setMargins(dp(3), dp(2), dp(3), dp(2));
            if (Lang.en()) filters.addView(t, lp);
            else filters.addView(t, 0, lp);
        }

        list.removeAllViews();
        List<String> shown = new ArrayList<String>();
        for (String s : all) {
            if ("pin".equals(filter) && !pins.contains(s)) continue;
            if ("link".equals(filter) && !isLink(s)) continue;
            if ("code".equals(filter) && !isCode(s)) continue;
            shown.add(s);
        }
        if (shown.isEmpty()) {
            TextView e = Ui.text(getContext(), Lang.t("all".equals(filter)
                    ? "هنوز چیزی کپی نکردی. هر متنی کپی کنی اینجا میاد؛ با نگه‌داشتن سنجاقش کن تا همیشه بمونه."
                    : "چیزی اینجا نیست"), 13.5f, pal.onSurfaceVariant, false);
            e.setGravity(Gravity.CENTER);
            e.setPadding(dp(20), dp(30), dp(20), dp(20));
            list.addView(e, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            return;
        }
        LinearLayout row = null;
        for (int i = 0; i < shown.size() && i < 80; i++) {
            if (i % 2 == 0) {
                row = new LinearLayout(getContext());
                row.setBaselineAligned(false);
                list.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            View card = card(shown.get(i), pins.contains(shown.get(i)));
            boolean alone = i == shown.size() - 1 && i % 2 == 0;
            LayoutParams lp = new LayoutParams(0, alone ? ViewGroup.LayoutParams.WRAP_CONTENT : ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            if (Lang.en()) row.addView(card, lp);
            else row.addView(card, 0, lp);
        }
        if (shown.size() % 2 == 1 && row != null) {
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            if (Lang.en()) row.addView(new View(getContext()), lp);
            else row.addView(new View(getContext()), 0, lp);
        }
    }

    private View card(final String text, final boolean pinned) {
        final LinearLayout c = new LinearLayout(getContext());
        c.setOrientation(VERTICAL);
        c.setPadding(dp(10), dp(8), dp(10), dp(6));
        c.setTag("clip:item");
        c.setBackground(Ui.ripple(Ui.round(pinned ? pal.primaryContainer : pal.surfaceVariant, dp(16)), pal.ripple));
        int fg = pinned ? pal.onPrimaryContainer : pal.onSurface;
        TextView t = Ui.text(getContext(), text.trim().replace('\n', ' '), 13.5f, fg, false);
        t.setMaxLines(3);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        c.addView(t, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        // footer: pin mark · kind · age
        LinearLayout foot = new LinearLayout(getContext());
        foot.setGravity(Gravity.CENTER_VERTICAL);
        foot.setPadding(0, dp(4), 0, 0);
        int dim = pinned ? Ui.alpha(pal.onPrimaryContainer, 0xB0) : pal.onSurfaceVariant;
        if (pinned) {
            ImageView pi = new ImageView(getContext());
            pi.setImageDrawable(Ui.tinted(getContext(), "km_s_push_pin_fill", dim));
            foot.addView(pi, new LayoutParams(dp(14), dp(14)));
        }
        String kind = isLink(text) ? "لینک" : isCode(text) ? "عدد" : null;
        String age = age(time(getContext(), text));
        String meta = (kind == null ? "" : Lang.t(kind)) + (kind != null && age.length() > 0 ? " · " : "") + age;
        if (meta.length() > 0) {
            TextView m = Ui.text(getContext(), meta, 11, dim, false);
            m.setPadding(dp(4), 0, dp(4), 0);
            foot.addView(m);
        }
        c.addView(foot);
        // actions (long-press)
        final LinearLayout acts = new LinearLayout(getContext());
        acts.setGravity(Gravity.CENTER);
        acts.setVisibility(GONE);
        acts.setPadding(0, dp(6), 0, 0);
        acts.addView(miniAction(pinned ? "km_s_push_pin" : "km_s_push_pin_fill", pinned ? "برداشتن سنجاق" : "سنجاق", "clip:pin", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                List<String> p = pins(getContext());
                if (p.contains(text)) p.remove(text);
                else p.add(0, text);
                savePins(getContext(), p);
                fill();
            }
        }), actLp());
        acts.addView(miniAction("km_s_content_copy", "کپی", "clip:copy", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                try {
                    android.content.ClipboardManager cm = (android.content.ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                    cm.setPrimaryClip(android.content.ClipData.newPlainText("text", text));
                    android.widget.Toast.makeText(getContext(), Lang.t("کپی شد"), android.widget.Toast.LENGTH_SHORT).show();
                } catch (Throwable ignored) {
                }
                acts.setVisibility(GONE);
            }
        }), actLp());
        acts.addView(miniAction("km_s_translate", "ترجمه", "clip:tr", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                closeIfOpen();
                try {
                    TranslateBar b = TranslateBar.open(ims);
                    if (b != null) b.translateText(text);
                } catch (Throwable ignored) {
                }
            }
        }), actLp());
        acts.addView(miniAction("km_s_edit", "ویرایش", "clip:edit", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                try {
                    android.content.Intent i = new android.content.Intent();
                    i.setClassName(getContext(), "com.milad.klidboard.cb.EditDialog");
                    i.putExtra("text", text);
                    i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
                    getContext().startActivity(i);
                } catch (Throwable ignored) {
                }
                closeIfOpen();
            }
        }), actLp());
        acts.addView(miniAction("km_s_delete_forever", "حذف", "clip:del", new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                remove(getContext(), text);
                fill();
            }
        }), actLp());
        c.addView(acts);
        c.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (acts.getVisibility() == VISIBLE) {
                    acts.setVisibility(GONE);
                    return;
                }
                tap(v);
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic != null) {
                    ic.finishComposingText();
                    ic.commitText(text, 1);
                }
                closeIfOpen();
            }
        });
        c.setOnLongClickListener(new OnLongClickListener() {
            @Override public boolean onLongClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                acts.setVisibility(acts.getVisibility() == VISIBLE ? GONE : VISIBLE);
                return true;
            }
        });
        return c;
    }

    private LayoutParams actLp() {
        LayoutParams lp = new LayoutParams(0, dp(30), 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        return lp;
    }

    private View miniAction(String icon, String label, String tag, OnClickListener l) {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setImageDrawable(Ui.tinted(getContext(), icon, pal.onSurface));
        iv.setBackground(Ui.ripple(Ui.round(pal.surface, dp(15)), pal.ripple));
        iv.setContentDescription(Lang.t(label));
        iv.setTag(tag);
        iv.setOnClickListener(l);
        return iv;
    }

    static String age(long t) {
        if (t <= 0) return "";
        long m = (System.currentTimeMillis() - t) / 60000;
        if (m < 1) return Lang.t("همین الان");
        if (m < 60) return Lang.f("%s دقیقه پیش", Lang.digits(String.valueOf(m)));
        long h = m / 60;
        if (h < 24) return Lang.f("%s ساعت پیش", Lang.digits(String.valueOf(h)));
        return Lang.f("%s روز پیش", Lang.digits(String.valueOf(h / 24)));
    }

    String state() {
        return "filter=" + filter + "|items=" + history(getContext()).size() + "|pins=" + pins(getContext()).size();
    }
}
