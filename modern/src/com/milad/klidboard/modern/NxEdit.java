package com.milad.klidboard.modern;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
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
import android.widget.TextView;

/**
 * 3.20 – text editing page of Klid Board's own keyboard (like Gboard's): a big cursor pad (arrows that repeat while
 * held, with a «select» switch that extends the selection instead of moving), line start / end, select all,
 * copy, cut, paste, delete.
 */
public final class NxEdit extends LinearLayout {
    static final String TAG = "nx_edit";
    private final NxIme ims;
    private final Palette pal;
    private boolean selecting;
    private TextView selBtn;
    private final Handler h = new Handler(Looper.getMainLooper());

    static void toggle(NxIme ims, FrameLayout frame) {
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return;
        }
        Modern.closePanels("edit");
        NxEdit e = new NxEdit(ims);
        e.setTag(TAG);
        frame.addView(e, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(e);
    }

    static void closeIfOpen(FrameLayout frame) {
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private NxEdit(NxIme ims) {
        super(ims);
        this.ims = ims;
        pal = Palette.ofNx(ims.theme());
        setOrientation(HORIZONTAL);
        setBackgroundColor(pal.surface | 0xFF000000);
        setClickable(true);
        setPadding(dp(8), dp(8), dp(8), dp(8));

        // cursor pad (every cell used: TrackPoint 2D joystick + word jump, arrows, select, undo/redo)
        LinearLayout pad = new LinearLayout(ims);
        pad.setOrientation(VERTICAL);
        pad.addView(trackPointBar(), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(30)));
        pad.addView(rowOf(wordBtn("« کلمه", "wleft", -1), key("km_nx_up", null, "up", KeyEvent.KEYCODE_DPAD_UP, true), wordBtn("کلمه »", "wright", 1)), lp(1f));
        pad.addView(rowOf(key("km_nx_left", null, "left", KeyEvent.KEYCODE_DPAD_LEFT, true), selectKey(), key("km_nx_right", null, "right", KeyEvent.KEYCODE_DPAD_RIGHT, true)), lp(1f));
        pad.addView(rowOf(customAction("km_nx_undo", "واگرد", "undo", new Runnable() {
            @Override public void run() { NxEdit.this.ims.menuAction("undo"); }
        }), key("km_s_arrow_downward", null, "down", KeyEvent.KEYCODE_DPAD_DOWN, true), customAction("km_s_redo", "از نو", "redo", new Runnable() {
            @Override public void run() { NxEdit.this.ims.menuAction("redo"); }
        })), lp(1f));
        addView(pad, new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1.5f));

        // actions (with long-press power shortcuts: doc start/end, paste plain, forward delete)
        LinearLayout acts = new LinearLayout(ims);
        acts.setOrientation(VERTICAL);
        View home = key(null, "ابتدای خط", "home", KeyEvent.KEYCODE_MOVE_HOME, false);
        home.setOnLongClickListener(new OnLongClickListener() {
            @Override public boolean onLongClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                sendCtrl(KeyEvent.KEYCODE_MOVE_HOME);
                return true;
            }
        });
        View end = key(null, "انتهای خط", "end", KeyEvent.KEYCODE_MOVE_END, false);
        end.setOnLongClickListener(new OnLongClickListener() {
            @Override public boolean onLongClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                sendCtrl(KeyEvent.KEYCODE_MOVE_END);
                return true;
            }
        });
        View paste = action("km_nx_clip", "چسباندن", "paste", android.R.id.paste);
        paste.setOnLongClickListener(new OnLongClickListener() {
            @Override public boolean onLongClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                NxEdit.this.ims.menuAction("paste_plain");
                return true;
            }
        });
        View del = key("km_nx_back", "حذف", "del", KeyEvent.KEYCODE_DEL, true);
        acts.addView(rowOf(home, end), lp(1f));
        acts.addView(rowOf(action("km_nx_selall", "انتخاب همه", "selall", android.R.id.selectAll), action("km_nx_copy", "کپی", "copy", android.R.id.copy)), lp(1f));
        acts.addView(rowOf(action("km_nx_cut", "برش", "cut", android.R.id.cut), paste), lp(1f));
        acts.addView(rowOf(del, customAction("km_s_share", "اشتراک", "share", new Runnable() {
            @Override public void run() { NxEdit.this.ims.menuAction("share"); }
        }), back()), lp(1f));
        addView(acts, new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1.5f));
    }

    private View wordBtn(String label, String tag, final int dir) {
        View t = tile(null, label, tag, false);
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                sendCtrl(dir < 0 ? KeyEvent.KEYCODE_DPAD_LEFT : KeyEvent.KEYCODE_DPAD_RIGHT);
            }
        });
        return t;
    }

    private View customAction(String icon, String label, String tag, final Runnable r) {
        View t = tile(icon, label, tag, false);
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                r.run();
            }
        });
        return t;
    }

    private void sendCtrl(int code) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        long t = SystemClock.uptimeMillis();
        int meta = KeyEvent.META_CTRL_ON | KeyEvent.META_CTRL_LEFT_ON
                | (selecting ? KeyEvent.META_SHIFT_ON | KeyEvent.META_SHIFT_LEFT_ON : 0);
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, code, 0, meta));
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, code, 0, meta));
    }

    private LayoutParams lp(float w) {
        return new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, w);
    }

    private LinearLayout rowOf(View... vs) {
        LinearLayout r = new LinearLayout(getContext());
        for (View v : vs) {
            LayoutParams l = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            l.setMargins(dp(3), dp(3), dp(3), dp(3));
            r.addView(v, l);
        }
        return r;
    }

    private View blank() {
        return new View(getContext());
    }

    private View tile(String icon, String label, String tag, boolean accent) {
        LinearLayout t = new LinearLayout(getContext());
        t.setOrientation(VERTICAL);
        t.setGravity(Gravity.CENTER);
        t.setTag("nx_edit:" + tag);
        int bg = accent ? pal.primaryContainer : pal.surfaceVariant, fg = accent ? pal.onPrimaryContainer : pal.onSurface;
        t.setBackground(Ui.ripple(Ui.round(bg, dp(16)), pal.ripple));
        if (icon != null) {
            ImageView iv = new ImageView(getContext());
            iv.setImageDrawable(Ui.tinted(getContext(), icon, fg));
            t.addView(iv, new LayoutParams(dp(24), dp(24)));
        }
        if (label != null) {
            TextView tv = Ui.text(getContext(), Lang.t(label), 12.5f, fg, false);
            tv.setGravity(Gravity.CENTER);
            tv.setSingleLine(true);
            t.addView(tv);
        }
        return t;
    }

    private View key(String icon, String label, String tag, final int code, boolean repeat) {
        final View t = tile(icon, label, tag, icon != null && label == null);
        if (!repeat) {
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    send(code);
                }
            });
            return t;
        }
        t.setOnTouchListener(new OnTouchListener() {
            final Runnable rep = new Runnable() {
                int n;

                @Override public void run() {
                    send(code);
                    n++;
                    h.postDelayed(this, n < 6 ? 90 : 45);
                }
            };

            @Override public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        v.setPressed(true);
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        send(code);
                        h.postDelayed(rep, 380);
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        v.setPressed(false);
                        h.removeCallbacks(rep);
                        return true;
                }
                return true;
            }
        });
        return t;
    }

    private View selectKey() {
        LinearLayout t = (LinearLayout) tile(null, "انتخاب", "select", false);
        selBtn = (TextView) t.getChildAt(0);
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                selecting = !selecting;
                v.setBackground(Ui.ripple(Ui.round(selecting ? pal.primary : pal.surfaceVariant, dp(16)), pal.ripple));
                selBtn.setTextColor(selecting ? pal.onPrimary : pal.onSurface);
            }
        });
        return t;
    }

    private View action(String icon, String label, String tag, final int id) {
        View t = tile(icon, label, tag, false);
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic != null) ic.performContextMenuAction(id);
                if (id != android.R.id.selectAll) {
                    selecting = false;
                    if (selBtn != null) {
                        selBtn.setTextColor(pal.onSurface);
                        View parent = (View) selBtn.getParent();
                        if (parent != null) parent.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(16)), pal.ripple));
                    }
                }
            }
        });
        return t;
    }

    private View back() {
        View t = tile("km_nx_kb", null, "back", false);
        t.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                ViewGroup p = (ViewGroup) getParent();
                if (p != null) p.removeView(NxEdit.this);
            }
        });
        return t;
    }

    private void send(int code) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        long t = SystemClock.uptimeMillis();
        int meta = selecting && code != KeyEvent.KEYCODE_DEL ? KeyEvent.META_SHIFT_ON | KeyEvent.META_SHIFT_LEFT_ON : 0;
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, code, 0, meta));
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, code, 0, meta));
    }

    /** 3.26: IBM/CleverKeys-inspired 2D TrackPoint joystick bar for smooth 4-way cursor navigation. */
    private View trackPointBar() {
        final TextView tp = Ui.text(getContext(), "● " + Lang.t("جوی‌استیک مکان‌نما (بکش)"), 11.5f, pal.onSurfaceVariant, true);
        tp.setGravity(Gravity.CENTER);
        tp.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
        tp.setOnTouchListener(new OnTouchListener() {
            float sx, sy;
            int stepX, stepY;
            @Override public boolean onTouch(View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        sx = e.getX();
                        sy = e.getY();
                        stepX = 0;
                        stepY = 0;
                        tp.setBackground(Ui.round(Ui.alpha(pal.primary, 0x33), dp(10)));
                        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                        return true;
                    case MotionEvent.ACTION_MOVE: {
                        int nx = (int) ((e.getX() - sx) / dp(14));
                        int ny = (int) ((e.getY() - sy) / dp(22));
                        while (stepX < nx) { send(KeyEvent.KEYCODE_DPAD_RIGHT); stepX++; }
                        while (stepX > nx) { send(KeyEvent.KEYCODE_DPAD_LEFT); stepX--; }
                        while (stepY < ny) { send(KeyEvent.KEYCODE_DPAD_DOWN); stepY++; }
                        while (stepY > ny) { send(KeyEvent.KEYCODE_DPAD_UP); stepY--; }
                        return true;
                    }
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        tp.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
                        return true;
                }
                return false;
            }
        });
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(30));
        lp.setMargins(dp(3), dp(2), dp(3), dp(4));
        tp.setLayoutParams(lp);
        return tp;
    }

    @Override protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        h.removeCallbacksAndMessages(null);
    }
}
