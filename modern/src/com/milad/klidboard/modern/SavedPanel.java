package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.inputmethodservice.InputMethodService;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * Saved texts (long-press on Enter). 3.6.1: replaces the original white popup (layout overlaypop_saved_text,
 * smartbar.SavedTextView) with a panel inside the keyboard frame – Palette colours, quick-info style cards,
 * exactly the keyboard's height ({@link KbFrame}) with the list scrolling inside, and the same buttons:
 * cursor ↑ ↓ ← →, start / end, settings (custom keys) and close. Tapping a slot types its text, like before.
 */
public final class SavedPanel extends LinearLayout {
    static final String TAG = "km_saved_panel";
    private static final Handler H = new Handler(Looper.getMainLooper());

    /** view/d.g() (long-press on Enter) lands here. Toggles the panel. */
    public static void open(View kbView) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        InputMethodService ims = Modern.ims();
        if (ims == null || frame == null || frame.getChildCount() == 0) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return;
        }
        ToolsPanel.closeIfOpen();
        InfoPanel.closeIfOpen();
        ClipPanel.closeIfOpen();
        VoicePanel.closeIfOpen();
        SavedPanel p = new SavedPanel(ims, frame, Palette.get(ims));
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(p);
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    private final InputMethodService ims;
    private final FrameLayout frame;
    private final Palette pal;

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private SavedPanel(InputMethodService ims, FrameLayout frame, Palette pal) {
        super(ims);
        this.ims = ims;
        this.frame = frame;
        this.pal = pal;
        setOrientation(HORIZONTAL);
        // same arrangement as before: list, arrows, start/end column
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(6), dp(6), dp(6), dp(6));

        ScrollView sv = new ScrollView(ims);
        sv.setVerticalScrollBarEnabled(true);
        sv.setVerticalFadingEdgeEnabled(false);
        sv.setScrollBarStyle(SCROLLBARS_OUTSIDE_OVERLAY);
        LinearLayout list = new LinearLayout(ims);
        list.setOrientation(VERTICAL);
        sv.addView(list);
        fill(list);
        addView(sv, new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));

        LinearLayout arrows = column();
        arrows.addView(button("km_ep_arrow_upward", null, "up"), cell());
        arrows.addView(button("km_ep_arrow_downward", null, "down"), cell());
        arrows.addView(button("km_ep_arrow_back", null, "left"), cell());
        arrows.addView(button("km_ep_arrow_forward", null, "right"), cell());
        addView(arrows, new LayoutParams(dp(54), ViewGroup.LayoutParams.MATCH_PARENT));
        LinearLayout more = column();
        more.addView(button(null, "ابتدا", "start"), cell());
        more.addView(button(null, "انتها", "end"), cell());
        more.addView(button("km_ic_settings", null, "settings"), cell());
        more.addView(button("km_ic_close", null, "close"), cell());
        addView(more, new LayoutParams(dp(62), ViewGroup.LayoutParams.MATCH_PARENT));
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(getContext());
        l.setOrientation(VERTICAL);
        return l;
    }

    private LayoutParams cell() {
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        lp.setMargins(dp(3), dp(3), dp(3), dp(3));
        return lp;
    }

    // ------------------------------------------------------------------ list
    /** Rows of the original saved-text database (com.milad.klidboard.database.a), {text, title}. */
    static List<String[]> load(Context c) {
        List<String[]> out = new ArrayList<String[]>();
        try {
            Class<?> db = Class.forName("com.milad.klidboard.database.a");
            Object o = db.getConstructor(Context.class).newInstance(c);
            Object list = db.getMethod("a").invoke(o);
            if (list instanceof List) {
                for (Object it : (List<?>) list) {
                    Object text = it.getClass().getField("b").get(it), title = it.getClass().getField("c").get(it);
                    out.add(new String[]{text == null ? "" : text.toString(), title == null ? "" : title.toString()});
                }
            }
            try {
                db.getMethod("close").invoke(o);
            } catch (Throwable ignored) {
            }
        } catch (Throwable t) {
            android.util.Log.w("KlidBoard", "saved texts", t);
        }
        return out;
    }

    private void fill(LinearLayout list) {
        Context c = getContext();
        List<String[]> rows = load(c);
        boolean rtl = !Lang.en();
        int badge = pal.primaryContainer, onBadge = Contrast.ensure(pal.onPrimaryContainer, pal.primaryContainer, Contrast.TEXT);
        for (int i = 0; i < rows.size(); i++) {
            final String text = rows.get(i)[0], title = rows.get(i)[1];
            boolean empty = title.length() == 0;
            LinearLayout row = new LinearLayout(c);
            row.setGravity(Gravity.CENTER_VERTICAL);
            // the app is not RTL-enabled (layout direction is ignored): order and gravity by hand
            row.setPadding(rtl ? dp(12) : dp(8), dp(4), rtl ? dp(8) : dp(12), dp(4));
            row.setBackground(pal.card(c, 16));
            TextView num = Ui.text(c, String.valueOf(i + 1), 13, onBadge, true);
            num.setGravity(Gravity.CENTER);
            num.setBackground(Ui.round(badge, dp(14)));
            if (!rtl) row.addView(num, new LayoutParams(dp(28), dp(28)));
            LinearLayout texts = new LinearLayout(c);
            texts.setOrientation(VERTICAL);
            texts.setPadding(rtl ? dp(4) : dp(10), 0, rtl ? dp(10) : dp(4), 0);
            int g = (rtl ? Gravity.RIGHT : Gravity.LEFT) | Gravity.CENTER_VERTICAL;
            TextView t = Ui.text(c, empty ? Lang.t("خالی") : title, 14, empty ? pal.onSurfaceVariant : pal.onSurface, !empty);
            t.setSingleLine(true);
            t.setEllipsize(TextUtils.TruncateAt.END);
            t.setGravity(g);
            texts.addView(t);
            if (!empty && text.length() > 0 && !text.equals(title)) {
                TextView pv = Ui.text(c, text.replace('\n', ' '), 12, pal.onSurfaceVariant, false);
                pv.setSingleLine(true);
                pv.setEllipsize(TextUtils.TruncateAt.END);
                pv.setGravity(g);
                texts.addView(pv);
            }
            row.addView(texts, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (rtl) row.addView(num, new LayoutParams(dp(28), dp(28)));
            row.setTag("saved:" + i);
            row.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    if (text.length() == 0) {
                        Lang.toast(getContext(), "خالی!", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    type(text);
                }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52));
            lp.setMargins(dp(2), dp(3), dp(2), dp(3));
            list.addView(row, lp);
        }
        if (rows.isEmpty()) {
            TextView t = Ui.text(c, Lang.t("هنوز متنی ذخیره نشده"), 14, pal.onSurfaceVariant, false);
            t.setGravity(Gravity.CENTER);
            t.setPadding(dp(8), dp(24), dp(8), dp(24));
            list.addView(t, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
    }

    // ------------------------------------------------------------------ actions (same calls as the original popup)
    private void call(String name, Class<?>[] types, Object... args) throws Exception {
        Method m = ims.getClass().getMethod(name, types);
        m.invoke(ims, args);
    }

    private void type(String s) {
        try {
            call("c", new Class<?>[]{String.class}, s);
        } catch (Throwable t) {
            InputConnection ic = ims.getCurrentInputConnection();
            if (ic != null) ic.commitText(s, 1);
        }
    }

    private void key(int code) {
        try {
            call("a", new Class<?>[]{int.class}, code);
        } catch (Throwable t) {
            InputConnection ic = ims.getCurrentInputConnection();
            if (ic != null) {
                ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_DOWN, code));
                ic.sendKeyEvent(new KeyEvent(KeyEvent.ACTION_UP, code));
            }
        }
    }

    void act(String a) {
        try {
            if ("up".equals(a)) key(KeyEvent.KEYCODE_DPAD_UP);
            else if ("down".equals(a)) key(KeyEvent.KEYCODE_DPAD_DOWN);
            else if ("left".equals(a)) {
                try { call("d", new Class<?>[0]); } catch (Throwable t) { key(KeyEvent.KEYCODE_DPAD_LEFT); }
            } else if ("right".equals(a)) {
                try { call("c", new Class<?>[0]); } catch (Throwable t) { key(KeyEvent.KEYCODE_DPAD_RIGHT); }
            } else if ("start".equals(a)) key(KeyEvent.KEYCODE_PAGE_UP);
            else if ("end".equals(a)) key(KeyEvent.KEYCODE_PAGE_DOWN);
            else if ("settings".equals(a)) {
                Intent i = new Intent().setClassName(ims, "com.milad.klidboard.customize.CustomKeys")
                        .setAction(Intent.ACTION_MAIN).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                frame.removeView(this);
                ims.startActivity(i);
                ims.requestHideSelf(0);
            } else if ("close".equals(a)) frame.removeView(this);
        } catch (Throwable t) {
            Lang.toast(ims, "انجام نشد", Toast.LENGTH_SHORT).show();
        }
    }

    private View button(String icon, String label, final String action) {
        Context c = getContext();
        FrameLayout b = new FrameLayout(c);
        b.setBackground(pal.card(c, 14));
        b.setTag("saved:" + action);
        if (icon != null) {
            ImageView iv = new ImageView(c);
            int r = Ui.res(c, icon, "drawable");
            if (r != 0) iv.setImageResource(r);
            iv.setColorFilter(pal.onSurface, PorterDuff.Mode.SRC_IN);
            iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(dp(22), dp(22));
            lp.gravity = Gravity.CENTER;
            b.addView(iv, lp);
        } else {
            TextView t = Ui.text(c, Lang.t(label), 13, Contrast.ensure(pal.primaryText, pal.surfaceVariant, Contrast.TEXT), true);
            t.setTypeface(Typeface.DEFAULT_BOLD);
            t.setGravity(Gravity.CENTER);
            t.setSingleLine(true);
            b.addView(t, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        }
        boolean repeat = "up".equals(action) || "down".equals(action) || "left".equals(action) || "right".equals(action);
        if (repeat) {
            b.setOnTouchListener(new OnTouchListener() {
                final Runnable again = new Runnable() {
                    @Override public void run() {
                        act(action);
                        H.postDelayed(this, 60);
                    }
                };
                @Override public boolean onTouch(View v, MotionEvent e) {
                    int m = e.getActionMasked();
                    if (m == MotionEvent.ACTION_DOWN) {
                        v.setPressed(true);
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        act(action);
                        H.postDelayed(again, 400);
                    } else if (m == MotionEvent.ACTION_UP || m == MotionEvent.ACTION_CANCEL) {
                        v.setPressed(false);
                        H.removeCallbacks(again);
                    }
                    return true;
                }
            });
        } else {
            b.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    act(action);
                }
            });
        }
        return b;
    }

    @Override
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        H.removeCallbacksAndMessages(null);
    }
}
