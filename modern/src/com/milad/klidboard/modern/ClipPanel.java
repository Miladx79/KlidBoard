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
    private final LinearLayout head;
    private final LinearLayout searchRow;
    private final android.widget.EditText searchBox;
    private final android.widget.TextView regexBtn;
    private final android.widget.TextView privBtn;
    private final android.widget.HorizontalScrollView shotScroll;
    private final LinearLayout shotRow;
    private String query = "";
    private boolean useRegex;
    private boolean showPrivate;
    private String editingText;
    /** 3.17: choose items to delete (the old clipboard could delete a few, not only everything) */
    private boolean selecting;
    private final java.util.LinkedHashSet<String> sel = new java.util.LinkedHashSet<String>();
    private final List<String> shownNow = new ArrayList<String>();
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
        Modern.closePanels("clip");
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
        showPrivate = PrivateClip.enabled(ims);

        head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        addView(head, Ui.stylePanelHeader(head, pal, Ui.nxNewPanel(ims)));
        buildHead();

        // 3.26: compact search + regex + private clipboard toggle strip
        searchRow = new LinearLayout(ims);
        searchRow.setGravity(Gravity.CENTER_VERTICAL);
        searchRow.setPadding(dp(4), dp(2), dp(4), dp(4));
        searchBox = new android.widget.EditText(ims);
        searchBox.setHint(Lang.t("جستجو در کلیپ‌بورد…"));
        searchBox.setTextSize(12.5f);
        searchBox.setTextColor(pal.onSurface);
        searchBox.setHintTextColor(pal.onSurfaceVariant);
        searchBox.setSingleLine(true);
        searchBox.setPadding(dp(10), dp(4), dp(10), dp(4));
        searchBox.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        searchBox.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                query = s == null ? "" : s.toString();
                fill();
            }
        });
        regexBtn = Ui.text(ims, ".*", 12, pal.onSurfaceVariant, true);
        regexBtn.setGravity(Gravity.CENTER);
        regexBtn.setPadding(dp(8), dp(4), dp(8), dp(4));
        regexBtn.setTag("clip:regex");
        regexBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                useRegex = !useRegex;
                styleToggles();
                fill();
            }
        });
        privBtn = Ui.text(ims, Lang.t(showPrivate ? "خصوصی ✓" : "خصوصی"), 11.5f, pal.onSurfaceVariant, true);
        privBtn.setGravity(Gravity.CENTER);
        privBtn.setPadding(dp(8), dp(4), dp(8), dp(4));
        privBtn.setTag("clip:private");
        privBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                boolean next = !PrivateClip.enabled(getContext());
                PrivateClip.setEnabled(getContext(), next);
                showPrivate = next;
                styleToggles();
                android.widget.Toast.makeText(getContext(), Lang.t(next
                        ? "کلیپ‌بورد خصوصی روشن شد (حذف خودکار ۵ دقیقه‌ای)"
                        : "کلیپ‌بورد خصوصی خاموش شد"), android.widget.Toast.LENGTH_SHORT).show();
                fill();
            }
        });
        styleToggles();
        LayoutParams sbLp = new LayoutParams(0, dp(32), 1f);
        sbLp.setMargins(dp(2), 0, dp(2), 0);
        LayoutParams tgLp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(32));
        tgLp.setMargins(dp(2), 0, dp(2), 0);
        searchRow.addView(searchBox, sbLp);
        searchRow.addView(regexBtn, tgLp);
        searchRow.addView(privBtn, tgLp);
        addView(searchRow, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // 3.26: recent screenshots strip (hidden automatically if empty/no permission)
        shotScroll = new android.widget.HorizontalScrollView(ims);
        shotScroll.setHorizontalScrollBarEnabled(false);
        shotRow = new LinearLayout(ims);
        shotRow.setGravity(Gravity.CENTER_VERTICAL);
        shotScroll.addView(shotRow, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        shotScroll.setVisibility(GONE);
        addView(shotScroll, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        loadScreenshots();

        filters = new LinearLayout(ims);

        ScrollView sv = new ScrollView(ims);
        sv.setVerticalScrollBarEnabled(false);
        list = new LinearLayout(ims);
        list.setOrientation(VERTICAL);
        sv.addView(list, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        fill();
    }

    private void styleToggles() {
        regexBtn.setTextColor(useRegex ? pal.onPrimary : pal.onSurfaceVariant);
        regexBtn.setBackground(Ui.ripple(Ui.round(useRegex ? pal.primary : pal.surfaceVariant, dp(10)), pal.ripple));
        boolean p = PrivateClip.enabled(getContext());
        privBtn.setText(Lang.t(p ? "خصوصی ✓" : "خصوصی"));
        privBtn.setTextColor(p ? 0xFFFFFFFF : pal.onSurfaceVariant);
        privBtn.setBackground(Ui.ripple(Ui.round(p ? 0xFFD93025 : pal.surfaceVariant, dp(10)), pal.ripple));
    }

    private void loadScreenshots() {
        if (!NxLook.sp(getContext()).getBoolean("nx_clip_shots", true)) return;
        new Thread(new Runnable() {
            @Override public void run() {
                final List<ClipMedia.Shot> shots = ClipMedia.recentScreenshots(getContext(), 6);
                if (shots.isEmpty()) return;
                final List<android.graphics.Bitmap> bms = new ArrayList<android.graphics.Bitmap>();
                for (ClipMedia.Shot s : shots) bms.add(ClipMedia.thumb(getContext(), s.uri, dp(48)));
                post(new Runnable() {
                    @Override public void run() {
                        shotRow.removeAllViews();
                        int any = 0;
                        for (int i = 0; i < shots.size(); i++) {
                            final ClipMedia.Shot sh = shots.get(i);
                            android.graphics.Bitmap bm = bms.get(i);
                            if (bm == null) continue;
                            any++;
                            ImageView iv = new ImageView(getContext());
                            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            iv.setImageBitmap(bm);
                            iv.setBackground(Ui.round(pal.surfaceVariant, dp(8)));
                            iv.setClipToOutline(true);
                            iv.setContentDescription(sh.name);
                            iv.setOnClickListener(new OnClickListener() {
                                @Override public void onClick(View v) {
                                    tap(v);
                                    java.io.File staged = ClipMedia.stageUri(getContext(), sh.uri, "shot_" + sh.dateSec + ".png");
                                    boolean ok = staged != null && ClipMedia.commitFile(getContext(), ims.getCurrentInputConnection(), ims.getCurrentInputEditorInfo(), staged, "image/png", sh.name);
                                    if (ok) closeIfOpen();
                                    else android.widget.Toast.makeText(getContext(), Lang.t("این برنامه از ارسال تصویر پشتیبانی نمی‌کند"), android.widget.Toast.LENGTH_SHORT).show();
                                }
                            });
                            LayoutParams lp = new LayoutParams(dp(46), dp(46));
                            lp.setMargins(dp(3), dp(2), dp(3), dp(4));
                            shotRow.addView(iv, lp);
                        }
                        shotScroll.setVisibility(any > 0 ? VISIBLE : GONE);
                    }
                });
            }
        }).start();
    }

    static boolean listLayout(Context c) {
        return !"grid".equals(PreferenceManager.getDefaultSharedPreferences(c).getString("km_clip_layout", "list"));
    }

    private void addHead(View v, LayoutParams lp) {
        if (Lang.en() || Ui.nxNewPanel(getContext())) head.addView(v, lp);
        else head.addView(v, 0, lp);
    }

    /** Normal: ✕ · title · layout switch · «انتخاب». Selecting: ✕ cancel · «n انتخاب شد» · all · «حذف». */
    private void buildHead() {
        head.removeAllViews();
        Context c = getContext();
        boolean bubble = Ui.nxNewPanel(c);
        int bsz = dp(bubble ? Ui.PANEL_HEADER_BTN_DP : 36);
        if (!selecting) {
            ImageView x = icon("km_ic_close", "clip:close");
            x.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    closeIfOpen();
                }
            });
            TextView title = Ui.text(c, Lang.t("کلیپ‌بورد"), bubble ? Ui.PANEL_HEADER_TITLE_SP : 16, pal.onSurface, true);
            title.setGravity(Gravity.CENTER);
            title.setSingleLine(true);
            title.setEllipsize(TextUtils.TruncateAt.END);
            final boolean list = listLayout(c);
            ImageView lay = icon(list ? "km_s_grid_view" : "km_s_view_agenda", "clip:layout");
            lay.setContentDescription(Lang.t(list ? "کارتی (دو ستون)" : "سطری (یکی زیر دیگری)"));
            lay.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    PreferenceManager.getDefaultSharedPreferences(getContext()).edit().putString("km_clip_layout", list ? "grid" : "list").apply();
                    buildHead();
                    fill();
                }
            });
            TextView pick = Ui.text(c, Lang.t("انتخاب و حذف"), bubble ? 11.5f : 12.5f, pal.primaryText, true);
            pick.setTag("clip:clear");
            pick.setGravity(Gravity.CENTER);
            pick.setSingleLine(true);
            pick.setPadding(dp(bubble ? 9 : 11), 0, dp(bubble ? 9 : 11), 0);
            android.graphics.drawable.GradientDrawable pickBg = new android.graphics.drawable.GradientDrawable();
            pickBg.setColor(Ui.alpha(pal.primary, pal.dark ? 0x26 : 0x16));
            pickBg.setCornerRadius(dp(13));
            pickBg.setStroke(dp(1), Ui.alpha(pal.primary, 0x55));
            pick.setBackground(Ui.ripple(pickBg, pal.ripple));
            android.graphics.drawable.Drawable pickIc = Ui.tinted(c, "km_s_checklist", pal.primaryText);
            if (pickIc != null) {
                pickIc.setBounds(0, 0, dp(14), dp(14));
                pick.setCompoundDrawablesRelative(null, null, pickIc, null);
                pick.setCompoundDrawablePadding(dp(4));
            }
            pick.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    selecting = true;
                    sel.clear();
                    buildHead();
                    fill();
                }
            });
            if (!bubble) x.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(18)), pal.ripple));
            addHead(x, new LayoutParams(bsz, bsz));
            addHead(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            addHead(pill(lay, pick, bubble), new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, bsz));
            return;
        }
        ImageView x = icon("km_ic_close", "clip:selcancel");
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                selecting = false;
                sel.clear();
                buildHead();
                fill();
            }
        });
        TextView title = Ui.text(c, sel.isEmpty() ? Lang.t("موردها رو انتخاب کن") : Lang.f("%s مورد انتخاب شد", Lang.digits(String.valueOf(sel.size()))), bubble ? 13.5f : 14.5f, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        title.setEllipsize(TextUtils.TruncateAt.END);
        title.setTag("clip:selcount");
        ImageView all = icon("km_s_select_all", "clip:selall");
        all.setContentDescription(Lang.t("انتخاب همه"));
        all.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                tap(v);
                // all shown, or none when everything is already chosen; pinned ones only on the pinned filter
                List<String> pins = pins(getContext());
                List<String> cand = new ArrayList<String>();
                for (String s : shownNow) if ("pin".equals(filter) || !pins.contains(s)) cand.add(s);
                if (sel.containsAll(cand) && !cand.isEmpty()) sel.clear();
                else sel.addAll(cand);
                buildHead();
                fill();
            }
        });
        TextView del = Ui.text(c, Lang.t("حذف"), bubble ? 12f : 13f, sel.isEmpty() ? pal.onSurfaceVariant : 0xFFFFFFFF, true);
        del.setTag("clip:seldel");
        del.setGravity(Gravity.CENTER);
        del.setSingleLine(true);
        del.setPadding(dp(bubble ? 11 : 14), 0, dp(bubble ? 11 : 14), 0);
        int delBg = sel.isEmpty() ? (bubble ? pal.surface : pal.surfaceVariant) : Contrast.ensureContainer(0xFFE5484D, 0xFFFFFFFF, Contrast.TEXT);
        del.setBackground(Ui.ripple(Ui.round(delBg, dp(13)), pal.ripple));
        android.graphics.drawable.Drawable delIc = Ui.tinted(c, "km_s_delete", sel.isEmpty() ? pal.onSurfaceVariant : 0xFFFFFFFF);
        if (delIc != null) {
            delIc.setBounds(0, 0, dp(14), dp(14));
            del.setCompoundDrawablesRelative(delIc, null, null, null);
            del.setCompoundDrawablePadding(dp(4));
        }
        del.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (sel.isEmpty()) return;
                tap(v);
                List<String> pins = pins(getContext());
                boolean pinsChanged = false;
                for (String s : sel) {
                    remove(getContext(), s);
                    if (pins.remove(s)) pinsChanged = true;
                }
                if (pinsChanged) savePins(getContext(), pins);
                int n = sel.size();
                sel.clear();
                selecting = false;
                buildHead();
                fill();
                android.widget.Toast.makeText(getContext(), Lang.f("%s مورد حذف شد", Lang.digits(String.valueOf(n))), android.widget.Toast.LENGTH_SHORT).show();
            }
        });
        ImageView merge = icon("km_s_call_merge", "clip:merge");
        merge.setContentDescription(Lang.t("ادغام انتخاب‌شده‌ها"));
        merge.setAlpha(sel.size() >= 2 ? 1f : 0.4f);
        merge.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (sel.size() < 2) return;
                tap(v);
                StringBuilder sb = new StringBuilder();
                for (String s : sel) {
                    if (sb.length() > 0) sb.append('\n');
                    sb.append(s.trim());
                }
                addClipTop(getContext(), sb.toString());
                sel.clear();
                selecting = false;
                buildHead();
                fill();
                android.widget.Toast.makeText(getContext(), Lang.t("ادغام و در بالای کلیپ‌بورد ذخیره شد"), android.widget.Toast.LENGTH_SHORT).show();
            }
        });
        if (!bubble) x.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(18)), pal.ripple));
        addHead(x, new LayoutParams(bsz, bsz));
        addHead(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        addHead(merge, new LayoutParams(dp(34), bsz));
        addHead(pill(all, del, bubble), new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, bsz));
    }

    /** 3.22.1 / 3.24.3: the header action buttons sit together with clean breathing room. */
    private LinearLayout pill(View icon, View action, boolean flat) {
        LinearLayout p = new LinearLayout(getContext());
        p.setGravity(Gravity.CENTER_VERTICAL);
        p.setPadding(flat ? dp(2) : dp(3), dp(2), flat ? dp(2) : dp(3), dp(2));
        if (!flat) p.setBackground(Ui.round(pal.surfaceVariant, dp(18)));
        p.setTag("clip:pill");
        LayoutParams il = new LayoutParams(dp(flat ? 30 : 32), dp(flat ? 30 : 32));
        LayoutParams al = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(flat ? 26 : 28));
        if (Lang.en()) {
            al.setMargins(dp(4), 0, dp(2), 0);
            p.addView(icon, il);
            p.addView(action, al);
        } else {
            al.setMargins(dp(2), 0, dp(4), 0);
            p.addView(action, al);
            p.addView(icon, il);
        }
        return p;
    }

    private ImageView icon(String name, String tag) {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int pad = dp(6);
        iv.setPadding(pad, pad, pad, pad);
        iv.setBackground(pal.clear(getContext(), 17));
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

    static void addClipTop(Context c, String text) {
        if (text == null || text.trim().isEmpty()) return;
        SharedPreferences sp = c.getSharedPreferences(P, 0);
        String[] old = new String[100];
        for (int i = 1; i <= 100; i++) old[i - 1] = sp.getString("cp_" + i, "");
        SharedPreferences.Editor ed = sp.edit();
        ed.putString("cp_1", text);
        int w = 2;
        for (int i = 0; i < 100 && w <= 100; i++) {
            if (text.equals(old[i])) continue;
            ed.putString("cp_" + w, old[i]);
            w++;
        }
        while (w <= 100) { ed.putString("cp_" + w, ""); w++; }
        ed.apply();
        stamp(c, text);
    }

    /** Cleans copied PDF/terminal text: strips ANSI escapes, joins broken single line-wraps, collapses spaces. */
    static String cleanPdfText(String s) {
        if (s == null) return "";
        String t = s.replaceAll("\u001B\\[[;\\d]*m", "").replace("\r\n", "\n").replace('\r', '\n');
        t = t.replaceAll("(?<!\n)\n(?!\n)", " ");
        t = t.replaceAll("[ \\t]{2,}", " ").trim();
        return t;
    }

    private boolean matchesQuery(String text) {
        if (query == null || query.trim().isEmpty()) return true;
        String q = query.trim();
        if (useRegex) {
            try {
                return java.util.regex.Pattern.compile(q, java.util.regex.Pattern.CASE_INSENSITIVE | java.util.regex.Pattern.UNICODE_CASE | java.util.regex.Pattern.DOTALL).matcher(text).find();
            } catch (Throwable badRegex) {
                return false;
            }
        }
        return text.toLowerCase(java.util.Locale.ROOT).contains(q.toLowerCase(java.util.Locale.ROOT));
    }

    // ------------------------------------------------------------------ UI
    void fill() {
        List<String> pins = pins(getContext());
        List<String> all = new ArrayList<String>(pins);
        for (String s : history(getContext())) if (!all.contains(s)) all.add(s);
        filters.removeAllViews();
        filter = "all";

        list.removeAllViews();
        // 3.26: inline edit view inside the panel
        if (editingText != null) {
            LinearLayout box = new LinearLayout(getContext());
            box.setOrientation(VERTICAL);
            box.setPadding(dp(10), dp(10), dp(10), dp(10));
            box.setBackground(Ui.round(pal.surfaceVariant, dp(14)));
            final android.widget.EditText ed = new android.widget.EditText(getContext());
            ed.setText(editingText);
            ed.setTextSize(13.5f);
            ed.setTextColor(pal.onSurface);
            ed.setBackground(Ui.round(pal.surface, dp(10)));
            ed.setPadding(dp(10), dp(8), dp(10), dp(8));
            ed.setMinLines(3);
            ed.setMaxLines(6);
            box.addView(ed, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            LinearLayout brow = new LinearLayout(getContext());
            brow.setGravity(Gravity.CENTER_VERTICAL);
            brow.setPadding(0, dp(8), 0, 0);
            TextView cleanBtn = Ui.text(getContext(), Lang.t("تمیزکاری PDF"), 12, pal.onSurface, true);
            cleanBtn.setPadding(dp(10), dp(6), dp(10), dp(6));
            cleanBtn.setBackground(Ui.ripple(Ui.round(pal.surface, dp(10)), pal.ripple));
            cleanBtn.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    ed.setText(cleanPdfText(ed.getText().toString()));
                }
            });
            TextView cancelBtn = Ui.text(getContext(), Lang.t("انصراف"), 12, pal.onSurfaceVariant, true);
            cancelBtn.setPadding(dp(10), dp(6), dp(10), dp(6));
            cancelBtn.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    editingText = null;
                    fill();
                }
            });
            final String orig = editingText;
            TextView saveBtn = Ui.text(getContext(), Lang.t("ذخیره"), 12.5f, pal.onPrimary, true);
            saveBtn.setPadding(dp(14), dp(6), dp(14), dp(6));
            saveBtn.setBackground(Ui.ripple(Ui.round(pal.primary, dp(10)), pal.ripple));
            saveBtn.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    String updated = ed.getText().toString();
                    if (!updated.trim().isEmpty()) {
                        List<String> ps = pins(getContext());
                        int pi = ps.indexOf(orig);
                        if (pi >= 0) {
                            ps.set(pi, updated);
                            savePins(getContext(), ps);
                        }
                        remove(getContext(), orig);
                        addClipTop(getContext(), updated);
                    }
                    editingText = null;
                    fill();
                }
            });
            brow.addView(cleanBtn);
            brow.addView(new View(getContext()), new LayoutParams(0, 1, 1f));
            brow.addView(cancelBtn);
            LayoutParams slp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            slp.leftMargin = dp(6);
            brow.addView(saveBtn, slp);
            box.addView(brow, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            list.addView(box, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            return;
        }
        // 3.26: private RAM clipboard entries shown at the very top when present
        List<PrivateClip.Entry> privs = PrivateClip.list();
        if (!privs.isEmpty()) {
            TextView hdr = Ui.text(getContext(), Lang.t("کلیپ‌بورد خصوصی (فقط در حافظه موقت)"), 11.5f, 0xFFD93025, true);
            hdr.setPadding(dp(6), dp(4), dp(6), dp(2));
            list.addView(hdr);
            for (final PrivateClip.Entry pe : privs) {
                if (!matchesQuery(pe.text)) continue;
                LinearLayout pc = new LinearLayout(getContext());
                pc.setOrientation(VERTICAL);
                pc.setPadding(dp(10), dp(7), dp(10), dp(7));
                pc.setBackground(Ui.ripple(Ui.round(Ui.alpha(0xFFD93025, pal.dark ? 0x33 : 0x18), dp(12)), pal.ripple));
                TextView pt = Ui.text(getContext(), pe.text.trim().replace('\n', ' '), 13, pal.onSurface, false);
                pt.setMaxLines(2);
                pt.setEllipsize(TextUtils.TruncateAt.END);
                TextView pm = Ui.text(getContext(), "🔒 " + PrivateClip.remainingText(pe), 11, 0xFFD93025, true);
                pc.addView(pt);
                pc.addView(pm);
                pc.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) {
                        tap(v);
                        InputConnection ic = ims.getCurrentInputConnection();
                        if (ic != null) {
                            ic.finishComposingText();
                            ic.commitText(pe.text, 1);
                        }
                        closeIfOpen();
                    }
                });
                LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.setMargins(dp(3), dp(2), dp(3), dp(2));
                list.addView(pc, lp);
            }
        }

        List<String> shown = new ArrayList<String>();
        for (String s : all) if (matchesQuery(s)) shown.add(s);
        if (shown.isEmpty() && privs.isEmpty()) {
            TextView e = Ui.text(getContext(), Lang.t(query.trim().isEmpty()
                    ? "هنوز چیزی کپی نکردی. هر متنی کپی کنی اینجا میاد؛ با نگه‌داشتن سنجاقش کن تا همیشه بمونه."
                    : "موردی مطابق جستجو پیدا نشد"), 13.5f, pal.onSurfaceVariant, false);
            e.setGravity(Gravity.CENTER);
            e.setPadding(dp(20), dp(30), dp(20), dp(20));
            list.addView(e, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            return;
        }
        shownNow.clear();
        shownNow.addAll(shown);
        boolean rows = listLayout(getContext());
        if (rows) {
            // 3.17: one item per row, scrolling down – like the clipboard people were used to
            for (int i = 0; i < shown.size() && i < 100; i++) {
                View card = card(shown.get(i), pins.contains(shown.get(i)));
                LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.setMargins(dp(3), dp(3), dp(3), dp(3));
                list.addView(card, lp);
            }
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
        // 3.22.1: back to the compact cards of 3.19 (the bigger ones took too much room)
        c.setPadding(dp(10), dp(8), dp(10), dp(6));
        c.setTag("clip:item");
        final boolean chosen = selecting && sel.contains(text);
        c.setBackground(Ui.ripple(Ui.round(chosen ? Ui.mix(pal.surfaceVariant, pal.primary, 28) : pinned ? pal.primaryContainer : pal.surfaceVariant, dp(16)), pal.ripple));
        int fg = chosen ? Contrast.ensureText(pal.onSurface, Ui.mix(pal.surfaceVariant, pal.primary, 28)) : pinned ? pal.onPrimaryContainer : pal.onSurface;
        TextView t = Ui.text(getContext(), text.trim().replace('\n', ' '), 13.5f, fg, false);
        t.setMaxLines(listLayout(getContext()) ? 2 : 3);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        if (selecting) {
            // a check box in front of the text
            LinearLayout line = new LinearLayout(getContext());
            line.setGravity(Gravity.CENTER_VERTICAL);
            ImageView cb = new ImageView(getContext());
            cb.setImageDrawable(Ui.tinted(getContext(), chosen ? "km_s_check_box" : "km_s_check_box_blank", chosen ? Contrast.ensureIcon(pal.primary, pal.surfaceVariant) : pal.onSurfaceVariant));
            cb.setTag("clip:check");
            LayoutParams cl = new LayoutParams(dp(22), dp(22));
            if (Lang.en()) cl.rightMargin = dp(8);
            else cl.leftMargin = dp(8);
            LayoutParams tl = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            if (Lang.en()) {
                line.addView(cb, cl);
                line.addView(t, tl);
            } else {
                line.addView(t, tl);
                line.addView(cb, cl);
            }
            c.addView(line, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        } else c.addView(t, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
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
                editingText = text;
                fill();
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
                if (selecting) {
                    tap(v);
                    if (!sel.remove(text)) sel.add(text);
                    buildHead();
                    fill();
                    return;
                }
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
                if (selecting) return true;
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
