package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.inputmethodservice.InputMethodService;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.List;

/** "My info" menu drawn over the keyboard: category grid → items of that category → tap to type. */
final class InfoPanel extends LinearLayout {
    static final String TAG = "km_info_panel";

    static void toggle(InputMethodService ims) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null || frame.getChildCount() == 0) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            closed(ims);
            return;
        }
        if (AppLock.qiNeedsUnlock(ims, null)) {
            AppLock.askFromKeyboard(ims, null);
            return;
        }
        Modern.closePanels("info");
        InfoPanel p = new InfoPanel(ims, frame, Palette.get(ims));
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    /** Debuggable builds only (TestHook): open the menu, or one category page. */
    static void test(InputMethodService ims, String cat) {
        closeIfOpen();
        toggle(ims);
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View v = frame == null ? null : frame.findViewWithTag(TAG);
        if (cat != null && v instanceof InfoPanel) {
            QuickFill.Cat c = QuickFill.cat(cat);
            if (c != null) ((InfoPanel) v).showCat(c);
        }
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            closed(((InfoPanel) old).ims);
        }
    }

    /** Hides the panel when it shows something behind the lock (keyboard left the field, screen off…). */
    static void closeIfSecret() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old instanceof InfoPanel && ((InfoPanel) old).secret) closeIfOpen();
    }

    private static void closed(InputMethodService ims) {
        AppLock.secureWindow(ims, false);
        AppLock.onPanelClosed(ims);
    }

    private boolean secret;

    /** Small lock shown next to a category that needs unlocking. */
    private android.graphics.drawable.Drawable lockMark(int color) {
        android.graphics.drawable.Drawable d = Ui.tinted(getContext(), "km_s_lock", color);
        if (d != null) d.setBounds(0, 0, dp(13), dp(13));
        return d;
    }

    private final InputMethodService ims;
    private final FrameLayout frame;
    private final Palette pal;
    private final int fg, fg2;
    private final LinearLayout body;
    private final TextView title;
    private final ImageView left, right;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    /** Quick Info icons stay colorful by default (matching v3.19.0 circles) unless the user picks another style. */
    static String qiIconStyle(Context c) {
        return android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("km_qi_icon_style", "circle");
    }

    private InfoPanel(InputMethodService ims, FrameLayout frame, Palette pal) {
        super(ims);
        this.ims = ims;
        this.frame = frame;
        this.pal = pal;
        fg = pal.onSurface;
        fg2 = pal.onSurfaceVariant;
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(8), dp(4), dp(8), dp(8));

        LinearLayout header = new LinearLayout(ims);
        header.setGravity(Gravity.CENTER_VERTICAL);
        right = iconButton("km_ic_close");
        left = iconButton("km_ic_settings");
        title = Ui.text(ims, "", Ui.PANEL_HEADER_TITLE_SP, fg, true);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        title.setEllipsize(TextUtils.TruncateAt.END);
        int bsz = dp(Ui.PANEL_HEADER_BTN_DP);
        header.addView(right, new LayoutParams(bsz, bsz));
        header.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        header.addView(left, new LayoutParams(bsz, bsz));
        addView(header, Ui.stylePanelHeader(header, pal, Ui.nxNewPanel(ims)));

        body = new LinearLayout(ims);
        body.setOrientation(VERTICAL);
        addView(body, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        showGrid();
    }

    private ImageView iconButton(String icon) {
        return Ui.panelIconButton(getContext(), pal, icon, fg);
    }

    private void close() {
        frame.removeView(this);
        closed(ims);
    }

    private void openSettings(String cat) {
        try {
            Intent i = new Intent(getContext(), QuickFillActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            if (cat != null) i.putExtra("cat", cat);
            getContext().startActivity(i);
            close();
            ims.requestHideSelf(0);
        } catch (Throwable ignored) {
        }
    }

    void showGrid() {
        body.removeAllViews();
        if (secret) {
            secret = false;
            AppLock.secureWindow(ims, false);
        }
        title.setText(Lang.t("اطلاعات سریع"));
        right.setImageDrawable(Ui.tinted(getContext(), "km_ic_close", fg));
        right.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                close();
            }
        });
        left.setImageDrawable(Ui.tinted(getContext(), "km_ic_settings", fg));
        left.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                openSettings(null);
            }
        });
        pinnedStrip();
        if (ToolsPanel.gboardMenu(getContext())) {
            pills();
            return;
        }
        java.util.List<QuickFill.Cat> cats = QuickFill.ordered(getContext(), false);
        java.util.List<View> tiles = new java.util.ArrayList<View>();
        String qiStyle = qiIconStyle(getContext());
        for (int i = 0; i < cats.size(); i++) {
            final QuickFill.Cat c = cats.get(i);
            int n = QuickFill.items(getContext(), c.id).size();
            String ms = Ui.menuStyle(getContext());
            View icv = "colorful".equals(ms)
                    ? Ui.styledIcon(getContext(), "squircle", c.shape, c.icon, c.color, 44, pal.dark)
                    : Ui.styledIcon(getContext(), qiStyle, c.shape, c.icon, c.color, 44, pal.dark);
            View tile = Ui.menuTile(getContext(), pal, ms, icv, c.icon.startsWith("km_") ? c.icon : null, c.color, Lang.t(c.label), false, n > 0);
            if (AppLock.qiNeedsUnlock(getContext(), c.id)) {
                TextView l = findLabel(tile);
                if (l != null) {
                    l.setCompoundDrawablesRelative(lockMark(n > 0 ? fg : fg2), null, null, null);
                    l.setCompoundDrawablePadding(dp(3));
                }
            }
            tile.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    showCat(c);
                }
            });
            tiles.add(tile);
        }
        String ms0 = Ui.menuStyle(getContext());
        int cols = Ui.menuCols(ms0);
        int rowDp = Ui.menuRowDp(ms0);
        if (!"list".equals(ms0)) {
            String cp = android.preference.PreferenceManager.getDefaultSharedPreferences(getContext()).getString("nx_info_cols", "auto");
            try {
                if (!"auto".equals(cp)) {
                    int n = Integer.parseInt(cp);
                    if (n >= 3 && n <= 6) {
                        cols = n;
                        rowDp = n <= 4 ? 86 : n == 5 ? 80 : 68;
                    }
                }
            } catch (Throwable ignored) {
            }
        }
        body.addView(Ui.fixedGrid(getContext(), tiles, cols, rowDp), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
    }

    private static TextView findLabel(View v) {
        if (v instanceof TextView) return (TextView) v;
        if (v instanceof ViewGroup) for (int i = ((ViewGroup) v).getChildCount() - 1; i >= 0; i--) {
            TextView t = findLabel(((ViewGroup) v).getChildAt(i));
            if (t != null) return t;
        }
        return null;
    }

    /** 3.11: the birth date in every calendar and style, one tap each. */
    private View dateChips(String iso) {
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(getContext());
        hs.setHorizontalScrollBarEnabled(false);
        hs.setTag("qf_dates");
        LinearLayout strip = new LinearLayout(getContext());
        strip.setPadding(dp(4), dp(2), dp(4), dp(6));
        hs.addView(strip);
        java.util.List<String> f = NationalId.formats(iso);
        String[] names = NationalId.formatNames();
        for (int i = 0; i < f.size(); i++) {
            final String val = f.get(i);
            LinearLayout chip = new LinearLayout(getContext());
            chip.setOrientation(VERTICAL);
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(12), dp(3), dp(12), dp(3));
            chip.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(14)), pal.ripple));
            TextView v = Ui.text(getContext(), val, 13, fg, true);
            v.setSingleLine(true);
            chip.addView(v);
            if (i < names.length) chip.addView(Ui.text(getContext(), Lang.t(names[i]), 10, fg2, false));
            chip.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View x) {
                    x.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    InputConnection ic = ims.getCurrentInputConnection();
                    if (ic != null) ic.commitText(val, 1);
                    close();
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(46));
            lp.setMargins(dp(3), 0, dp(3), 0);
            strip.addView(chip, lp);
        }
        return hs;
    }

    /** 3.11: pinned items of unlocked categories, one tap away on the first page. */
    private void pinnedStrip() {
        java.util.List<Object[]> pins;
        try {
            pins = QuickFill.pinned(getContext());
        } catch (Throwable t) {
            return;
        }
        if (pins.isEmpty()) return;
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(getContext());
        hs.setHorizontalScrollBarEnabled(false);
        hs.setTag("qf_pins");
        LinearLayout strip = new LinearLayout(getContext());
        strip.setGravity(Gravity.CENTER_VERTICAL);
        strip.setPadding(dp(4), 0, dp(4), 0);
        hs.addView(strip);
        for (Object[] p : pins) {
            final QuickFill.Cat c = (QuickFill.Cat) p[0];
            final QuickFill.Item it = (QuickFill.Item) p[1];
            LinearLayout chip = new LinearLayout(getContext());
            chip.setGravity(Gravity.CENTER_VERTICAL);
            chip.setPadding(dp(5), 0, dp(12), 0);
            chip.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(18)), pal.ripple));
            View iv = Brands.itemIcon(getContext(), c.id, it, 26);
            chip.addView(iv != null ? iv : Ui.styledIcon(getContext(), qiIconStyle(getContext()), c.shape, c.icon, c.color, 26, pal.dark), new LayoutParams(dp(26), dp(26)));
            String label = it.label == null || it.label.length() == 0 ? QuickFill.preview(c, it) : it.label;
            TextView t = Ui.text(getContext(), label, 13, fg, true);
            t.setSingleLine(true);
            t.setMaxWidth(dp(150));
            t.setEllipsize(TextUtils.TruncateAt.END);
            t.setPadding(dp(7), 0, 0, 0);
            chip.addView(t);
            chip.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    InputConnection ic = ims.getCurrentInputConnection();
                    String out = "otp".equals(c.id) ? Totp.code(it.value) : it.value;
                    if (ic != null && out != null) ic.commitText(out, 1);
                    close();
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(36));
            lp.setMargins(dp(3), 0, dp(3), 0);
            strip.addView(chip, lp);
        }
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44));
        body.addView(hs, lp);
    }

    /** Gboard look (same switch as the tools menu): two columns of pill buttons, scrolling when there are many. */
    private void pills() {
        java.util.List<QuickFill.Cat> cats = QuickFill.ordered(getContext(), false);
        ScrollView sv = new ScrollView(getContext());
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout list = new LinearLayout(getContext());
        list.setOrientation(VERTICAL);
        sv.addView(list);
        LinearLayout row = null;
        for (int i = 0; i < cats.size(); i++) {
            if (i % 2 == 0) {
                row = new LinearLayout(getContext());
                list.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));
            }
            final QuickFill.Cat c = cats.get(i);
            int n = QuickFill.items(getContext(), c.id).size();
            LinearLayout pill = new LinearLayout(getContext());
            pill.setGravity(Gravity.CENTER_VERTICAL);
            pill.setPadding(dp(14), 0, dp(12), 0);
            pill.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(26)), pal.ripple));
            int col = n > 0 ? fg : fg2;
            int icCol = Contrast.ensure(pal.dark ? Ui.mix(c.color, 0xFFFFFFFF, 30) : c.color, pal.surfaceVariant, Contrast.ICON);
            android.widget.ImageView ic = new android.widget.ImageView(getContext());
            ic.setImageDrawable(Ui.tinted(getContext(), c.icon.startsWith("img:") ? c.defIcon : c.icon, icCol));
            pill.addView(ic, new LayoutParams(dp(22), dp(22)));
            TextView l = Ui.text(getContext(), Lang.t(c.label), 14, col, n > 0);
            l.setSingleLine(true);
            l.setEllipsize(TextUtils.TruncateAt.END);
            l.setPadding(dp(10), 0, dp(4), 0);
            pill.addView(l, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (AppLock.qiNeedsUnlock(getContext(), c.id)) {
                android.widget.ImageView lk = new android.widget.ImageView(getContext());
                lk.setImageDrawable(Ui.tinted(getContext(), "km_s_lock", col));
                lk.setTag("qf_lock:" + c.id);
                LayoutParams llp = new LayoutParams(dp(16), dp(16));
                llp.setMarginEnd(dp(6));
                pill.addView(lk, llp);
            }
            if (n > 0) {
                TextView cnt = Ui.text(getContext(), Lang.en() ? String.valueOf(n) : String.valueOf(n).replace('0','۰').replace('1','۱').replace('2','۲').replace('3','۳').replace('4','۴').replace('5','۵').replace('6','۶').replace('7','۷').replace('8','۸').replace('9','۹'), 12, pal.onPrimaryContainer, true);
                cnt.setGravity(Gravity.CENTER);
                cnt.setPadding(dp(7), 0, dp(7), 0);
                cnt.setMinWidth(dp(22));
                cnt.setBackground(Ui.round(pal.primaryContainer, dp(11)));
                pill.addView(cnt, new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(22)));
            }
            pill.setTag("qf_cat:" + c.id);
            pill.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    showCat(c);
                }
            });
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(5), dp(5), dp(5), dp(5));
            row.addView(pill, lp);
        }
        if (row != null && cats.size() % 2 == 1) row.addView(new View(getContext()), new LayoutParams(0, 1, 1f));
        body.addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    void showCat(final QuickFill.Cat c) {
        if (AppLock.qiNeedsUnlock(getContext(), c.id)) {
            AppLock.askFromKeyboard(ims, c.id);
            return;
        }
        body.removeAllViews();
        secret = AppLock.qiLocked(getContext(), c.id);
        AppLock.secureWindow(ims, secret);
        title.setText(Lang.t(c.label));
        if (AuthStore.CAT.equals(c.id)) {
            showAuth(c);
            return;
        }
        right.setImageDrawable(Ui.tinted(getContext(), "km_ic_back", fg));
        right.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                showGrid();
            }
        });
        left.setImageDrawable(Ui.tinted(getContext(), "km_ic_add", fg));
        left.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                openSettings(c.id);
            }
        });
        List<QuickFill.Item> items = QuickFill.items(getContext(), c.id);
        if (items.isEmpty()) {
            LinearLayout empty = new LinearLayout(getContext());
            empty.setOrientation(VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.addView(Ui.styledIcon(getContext(), qiIconStyle(getContext()), c.shape, c.icon, c.color, 64, pal.dark));
            TextView t = Ui.text(getContext(), Lang.f("هنوز چیزی برای «%s» ذخیره نکردی", c.label), 14, fg2, false);
            t.setGravity(Gravity.CENTER);
            t.setPadding(0, dp(10), 0, dp(10));
            empty.addView(t);
            int addBg = Contrast.ensureContainer(c.color, 0xFFFFFFFF, Contrast.TEXT);
            TextView add = Ui.text(getContext(), Lang.t("+  افزودن"), 14, 0xFFFFFFFF, true);
            add.setGravity(Gravity.CENTER);
            add.setPadding(dp(22), dp(10), dp(22), dp(10));
            add.setBackground(Ui.ripple(Ui.round(addBg, dp(22)), 0x44FFFFFF));
            add.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    openSettings(c.id);
                }
            });
            empty.addView(add);
            body.addView(empty, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            return;
        }
        ScrollView sv = new ScrollView(getContext());
        LinearLayout list = new LinearLayout(getContext());
        list.setOrientation(VERTICAL);
        sv.addView(list);
        for (final QuickFill.Item it : items) {
            LinearLayout row = new LinearLayout(getContext());
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(10), dp(6), dp(12), dp(6));
            boolean gb = ToolsPanel.gboardMenu(getContext());
            row.setBackground(gb ? Ui.ripple(Ui.round(pal.surfaceVariant, dp(29)), pal.ripple) : pal.card(getContext(), 18));
            if (gb) row.setPadding(dp(14), dp(6), dp(18), dp(6));
            View iv = Brands.itemIcon(getContext(), c.id, it, 40);
            row.addView(iv != null ? iv : Ui.styledIcon(getContext(), qiIconStyle(getContext()), c.shape, c.icon, c.color, 40, pal.dark));
            LinearLayout texts = new LinearLayout(getContext());
            texts.setOrientation(VERTICAL);
            texts.setPadding(dp(12), 0, dp(4), 0);
            String label = it.label == null || it.label.length() == 0 ? Lang.t(c.label) : it.label;
            TextView lt = Ui.text(getContext(), label, 14, fg, true);
            if (it.pin) {
                android.graphics.drawable.Drawable pd = Ui.tinted(getContext(), "km_s_push_pin_fill", fg2);
                if (pd != null) pd.setBounds(0, 0, dp(14), dp(14));
                lt.setCompoundDrawablesRelative(null, null, pd, null);
                lt.setCompoundDrawablePadding(dp(4));
            }
            texts.addView(lt);
            String pvs = QuickFill.preview(c, it);
            final TextView pv = Ui.text(getContext(), pvs, "otp".equals(c.id) ? 15 : 12.5f, "otp".equals(c.id) ? fg : fg2, "otp".equals(c.id));
            pv.setSingleLine(true);
            pv.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            texts.addView(pv);
            if ("otp".equals(c.id)) {
                // live code: refresh every second while the panel is open
                pv.setTag("qi_otp");
                pv.postDelayed(new Runnable() {
                    @Override public void run() {
                        if (!pv.isAttachedToWindow()) return;
                        pv.setText(QuickFill.preview(c, it));
                        pv.postDelayed(this, 1000);
                    }
                }, 1000);
            }
            row.addView(texts, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            row.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    InputConnection ic = ims.getCurrentInputConnection();
                    String out = "otp".equals(c.id) ? Totp.code(it.value) : it.value;
                    if (ic != null && out != null) ic.commitText(out, 1);
                    close();
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(58));
            lp.setMargins(dp(2), dp(3), dp(2), dp(3));
            list.addView(row, lp);
            if ("national".equals(c.id) && it.extra != null && it.extra.length() == 10) list.addView(dateChips(it.extra));
        }
        body.addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    // ------------------------------------------------------------------ 3.17 authenticator

    private void openAuth(boolean scan) {
        try {
            Intent i = new Intent(getContext(), AuthActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            if (scan) i.putExtra("scan", true);
            getContext().startActivity(i);
            close();
            ims.requestHideSelf(0);
        } catch (Throwable ignored) {
        }
    }

    /** Live codes with their countdown; tap types the code into the field (or copies it), hold copies. */
    private void showAuth(final QuickFill.Cat c) {
        // codes are secrets on the keyboard too: keep them out of screenshots / screen recording
        secret = true;
        AppLock.secureWindow(ims, true);
        right.setImageDrawable(Ui.tinted(getContext(), "km_ic_back", fg));
        right.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                showGrid();
            }
        });
        left.setImageDrawable(Ui.tinted(getContext(), "km_ic_add", fg));
        left.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                openAuth(false);
            }
        });
        List<AuthStore.Account> all = AuthStore.list(getContext());
        if (all.isEmpty()) {
            LinearLayout empty = new LinearLayout(getContext());
            empty.setOrientation(VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.addView(Ui.styledIcon(getContext(), qiIconStyle(getContext()), c.shape, c.icon, c.color, 60, pal.dark));
            TextView t = Ui.text(getContext(), Lang.t("هنوز حسابی برای کد دومرحله‌ای اضافه نکردی"), 14, fg2, false);
            t.setGravity(Gravity.CENTER);
            t.setPadding(dp(12), dp(10), dp(12), dp(10));
            empty.addView(t);
            LinearLayout btns = new LinearLayout(getContext());
            btns.setGravity(Gravity.CENTER);
            String[][] bs = {{"اسکن کد QR", "1"}, {"افزودن دستی", "0"}};
            for (final String[] b : bs) {
                int addBg = Contrast.ensureContainer(c.color, 0xFFFFFFFF, Contrast.TEXT);
                TextView add = Ui.text(getContext(), Lang.t(b[0]), 14, b[1].equals("1") ? 0xFFFFFFFF : fg, true);
                add.setGravity(Gravity.CENTER);
                add.setPadding(dp(18), dp(10), dp(18), dp(10));
                add.setBackground(Ui.ripple(Ui.round(b[1].equals("1") ? addBg : pal.surfaceVariant, dp(22)), 0x44FFFFFF));
                add.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) {
                        openAuth(b[1].equals("1"));
                    }
                });
                LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                lp.setMargins(dp(5), 0, dp(5), 0);
                btns.addView(add, lp);
            }
            empty.addView(btns);
            body.addView(empty, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            return;
        }
        ScrollView sv = new ScrollView(getContext());
        LinearLayout list = new LinearLayout(getContext());
        list.setOrientation(VERTICAL);
        sv.addView(list);
        final java.util.List<AuthUi.Row> rows = new java.util.ArrayList<AuthUi.Row>();
        boolean gb = ToolsPanel.gboardMenu(getContext());
        int rowBg = gb ? pal.surfaceVariant : Contrast.over(pal.surfaceVariant, pal.surface);
        int accent = Contrast.ensureText(pal.primary, rowBg);
        final int warnC = Contrast.ensureText(0xFFE5484D, rowBg);
        for (final AuthStore.Account a : all) {
            final AuthUi.Row r = new AuthUi.Row(getContext(), a, fg, fg2, accent, warnC, Ui.alpha(fg2, 0x40), true);
            r.setBackground(gb ? Ui.ripple(Ui.round(pal.surfaceVariant, dp(24)), pal.ripple) : pal.card(getContext(), 18));
            r.setTag("qi_auth:" + rows.size());
            r.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    if (r.hide()) {
                        r.reveal();
                        return;
                    }
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    String code = r.current();
                    if (code == null) return;
                    if (AuthStore.typeOnTap(getContext())) {
                        InputConnection ic = ims.getCurrentInputConnection();
                        if (ic != null) ic.commitText(code, 1);
                        close();
                    } else {
                        AuthStore.copy(getContext(), code);
                        Lang.toast(getContext(), "کد کپی شد", android.widget.Toast.LENGTH_SHORT).show();
                    }
                }
            });
            r.setOnLongClickListener(new OnLongClickListener() {
                @Override public boolean onLongClick(View v) {
                    String code = r.current();
                    if (code != null) {
                        AuthStore.copy(getContext(), code);
                        Lang.toast(getContext(), "کد کپی شد", android.widget.Toast.LENGTH_SHORT).show();
                    }
                    return true;
                }
            });
            r.refresh.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    AuthStore.nextCounter(getContext(), a);
                    showCat(c);
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(dp(2), dp(3), dp(2), dp(3));
            list.addView(r, lp);
            rows.add(r);
        }
        body.addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        sv.postDelayed(new Runnable() {
            @Override public void run() {
                if (!sv.isAttachedToWindow()) return;
                long now = System.currentTimeMillis();
                for (AuthUi.Row r : rows) r.tick(now);
                sv.postDelayed(this, 250);
            }
        }, 250);
    }
}
