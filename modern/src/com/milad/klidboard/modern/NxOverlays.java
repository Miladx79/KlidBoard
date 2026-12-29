package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * 3.26: Clean UI overlays for Live Drag Resize handles, Floating Keyboard handle,
 * Minimize-to-Bar pill, and Minimize-to-FAB circular button.
 */
public final class NxOverlays {
    private NxOverlays() {}

    static final String TAG_RESIZE = "nx_resize_overlay";
    static final String TAG_FLOAT_BAR = "nx_float_bar";
    static final String TAG_MIN = "nx_min_overlay";

    static int dp(Context c, float v) { return Ui.dp(c, v); }

    /** Shows draggable live height-resize handles right above the active keyboard. */
    public static void toggleResize(final NxIme ime, final FrameLayout root, final Runnable onApply) {
        if (root == null) return;
        View old = root.findViewWithTag(TAG_RESIZE);
        if (old != null) { root.removeView(old); return; }

        final SharedPreferences sp = NxLook.sp(ime);
        final Palette pal = Palette.ofNx(ime.theme());
        final LinearLayout ov = new LinearLayout(ime);
        ov.setTag(TAG_RESIZE);
        ov.setOrientation(LinearLayout.VERTICAL);
        ov.setGravity(Gravity.CENTER_HORIZONTAL | Gravity.TOP);
        ov.setBackgroundColor(Ui.alpha(pal.primary, 0x22));
        ov.setPadding(dp(ime, 10), dp(ime, 6), dp(ime, 10), dp(ime, 8));

        final TextView pctTv = Ui.text(ime, Lang.digits(sp.getInt("nx_h_pct", 100) + "%"), 13, pal.onPrimary, true);
        pctTv.setPadding(dp(ime, 12), dp(ime, 4), dp(ime, 12), dp(ime, 4));
        pctTv.setBackground(Ui.round(pal.primary, dp(ime, 12)));

        TextView handle = Ui.text(ime, "▲  " + Lang.t("بکش برای تغییر ارتفاع") + "  ▼", 12, pal.onPrimary, true);
        handle.setGravity(Gravity.CENTER);
        handle.setPadding(dp(ime, 14), dp(ime, 8), dp(ime, 14), dp(ime, 8));
        handle.setBackground(Ui.round(pal.primary, dp(ime, 14)));
        handle.setOnTouchListener(new View.OnTouchListener() {
            float startY;
            int startPct;
            @Override public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        startY = e.getRawY();
                        startPct = sp.getInt("nx_h_pct", 100);
                        return true;
                    case MotionEvent.ACTION_MOVE: {
                        int dy = (int) (startY - e.getRawY());
                        int np = Math.max(70, Math.min(145, startPct + Math.round(dy / dp(ime, 3f))));
                        sp.edit().putInt("nx_h_pct", np).apply();
                        pctTv.setText(Lang.digits(np + "%"));
                        if (onApply != null) onApply.run();
                        return true;
                    }
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        return true;
                }
                return false;
            }
        });

        LinearLayout btns = new LinearLayout(ime);
        btns.setGravity(Gravity.CENTER);
        TextView reset = Ui.text(ime, Lang.t("بازنشانی"), 12, pal.onSurface, true);
        reset.setPadding(dp(ime, 14), dp(ime, 6), dp(ime, 14), dp(ime, 6));
        reset.setBackground(Ui.ripple(Ui.round(pal.surface, dp(ime, 12)), pal.ripple));
        reset.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                sp.edit().putInt("nx_h_pct", 100).apply();
                pctTv.setText(Lang.digits("100%"));
                if (onApply != null) onApply.run();
            }
        });
        TextView done = Ui.text(ime, Lang.t("انجام شد"), 12, pal.onPrimary, true);
        done.setPadding(dp(ime, 16), dp(ime, 6), dp(ime, 16), dp(ime, 6));
        done.setBackground(Ui.ripple(Ui.round(pal.primary, dp(ime, 12)), pal.ripple));
        done.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                root.removeView(ov);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(ime, 6), dp(ime, 6), dp(ime, 6), dp(ime, 0));
        btns.addView(reset, lp);
        btns.addView(done, lp);

        ov.addView(handle, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        ov.addView(pctTv, lp);
        ov.addView(btns);
        root.addView(ov, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
    }

    /** Creates the sleek drag/dock bar at the top of the floating keyboard card. */
    public static LinearLayout floatBar(final NxIme ime, final View col, final Runnable onDock) {
        final SharedPreferences sp = NxLook.sp(ime);
        Palette pal = Palette.ofNx(ime.theme());
        LinearLayout fb = new LinearLayout(ime);
        fb.setTag(TAG_FLOAT_BAR);
        fb.setGravity(Gravity.CENTER_VERTICAL);
        fb.setPadding(dp(ime, 10), dp(ime, 3), dp(ime, 10), dp(ime, 3));
        fb.setBackgroundColor(Ui.alpha(pal.primary, 0x28));

        TextView grip = Ui.text(ime, "⠿  " + Lang.t("کشیدن برای جابه‌جایی"), 11.5f, pal.onSurface, true);
        grip.setGravity(Gravity.CENTER);
        grip.setOnTouchListener(new View.OnTouchListener() {
            float sx, sy, ix, iy;
            @Override public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        sx = e.getRawX();
                        sy = e.getRawY();
                        ix = col.getTranslationX();
                        iy = col.getTranslationY();
                        return true;
                    case MotionEvent.ACTION_MOVE: {
                        float nx = ix + (e.getRawX() - sx);
                        float ny = Math.min(0, iy + (e.getRawY() - sy));
                        col.setTranslationX(nx);
                        col.setTranslationY(ny);
                        return true;
                    }
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        sp.edit().putInt("nx_float_x", Math.round(col.getTranslationX()))
                                .putInt("nx_float_y", Math.round(col.getTranslationY())).apply();
                        return true;
                }
                return false;
            }
        });
        TextView dock = Ui.text(ime, Lang.t("چسباندن"), 11.5f, pal.primaryText, true);
        dock.setPadding(dp(ime, 8), dp(ime, 2), dp(ime, 8), dp(ime, 2));
        dock.setBackground(Ui.ripple(Ui.round(Ui.alpha(pal.primary, 0x22), dp(ime, 8)), pal.ripple));
        dock.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                if (onDock != null) onDock.run();
            }
        });
        fb.addView(grip, new LinearLayout.LayoutParams(0, dp(ime, 26), 1f));
        fb.addView(dock);
        return fb;
    }

    /** Shows minimized strip or floating FAB button over the root frame. */
    public static void showMinimized(final NxIme ime, final FrameLayout root, final View col, boolean fab, final Runnable onRestore) {
        removeMinimized(root);
        col.setVisibility(View.GONE);
        Palette pal = Palette.ofNx(ime.theme());
        if (fab) {
            TextView b = Ui.text(ime, "⌨", 22, pal.onPrimary, true);
            b.setTag(TAG_MIN);
            b.setGravity(Gravity.CENTER);
            b.setBackground(Ui.ripple(Ui.oval(pal.primary), pal.ripple));
            b.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    removeMinimized(root);
                    col.setVisibility(View.VISIBLE);
                    if (onRestore != null) onRestore.run();
                }
            });
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(dp(ime, 52), dp(ime, 52));
            lp.gravity = Gravity.BOTTOM | Gravity.RIGHT;
            lp.setMargins(dp(ime, 16), dp(ime, 8), dp(ime, 16), dp(ime, 12));
            root.addView(b, lp);
        } else {
            LinearLayout strip = new LinearLayout(ime);
            strip.setTag(TAG_MIN);
            strip.setGravity(Gravity.CENTER);
            strip.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(ime, 16)), pal.ripple));
            strip.setPadding(dp(ime, 16), dp(ime, 8), dp(ime, 16), dp(ime, 8));
            strip.addView(Ui.text(ime, "▲  " + Lang.t("باز کردن کیبورد"), 13, pal.onSurface, true));
            strip.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    removeMinimized(root);
                    col.setVisibility(View.VISIBLE);
                    if (onRestore != null) onRestore.run();
                }
            });
            FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.gravity = Gravity.BOTTOM;
            lp.setMargins(dp(ime, 12), dp(ime, 4), dp(ime, 12), dp(ime, 6));
            root.addView(strip, lp);
        }
    }

    public static void removeMinimized(FrameLayout root) {
        if (root == null) return;
        View old = root.findViewWithTag(TAG_MIN);
        if (old != null) root.removeView(old);
    }
}
