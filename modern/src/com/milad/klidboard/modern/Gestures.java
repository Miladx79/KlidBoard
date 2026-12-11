package com.milad.klidboard.modern;

import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.Keyboard;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.view.HapticFeedbackConstants;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputConnection;

import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.List;

/**
 * KlidBoard gestures on the keyboard view (called first thing from KlidBoardView.onTouchEvent):
 *  - swipe left on backspace: delete whole words, one per step
 *  - (optional) swipe on the space bar: move the cursor (replaces language swipe when enabled)
 */
public final class Gestures {
    private Gestures() {}

    private static WeakReference<InputMethodService> sIms = new WeakReference<InputMethodService>(null);
    static WeakReference<View> sView = new WeakReference<View>(null);
    private static Method sGetKeyboard;

    private static final int NONE = 0, DEL_ARMED = 1, DEL_SWIPE = 2, SPACE_ARMED = 3, SPACE_SWIPE = 4;
    private static int sMode = NONE;
    private static float sDownX, sLastStepX;
    private static boolean sForwarding;

    static void setIms(InputMethodService ims) {
        sIms = new WeakReference<InputMethodService>(ims);
    }

    static Keyboard keyboard(View v) {
        try {
            if (sGetKeyboard == null) sGetKeyboard = v.getClass().getMethod("getKeyboard");
            return (Keyboard) sGetKeyboard.invoke(v);
        } catch (Throwable t) {
            return null;
        }
    }

    private static Keyboard.Key keyAt(View v, float x, float y) {
        try {
            if (sGetKeyboard == null) sGetKeyboard = v.getClass().getMethod("getKeyboard");
            Keyboard kb = (Keyboard) sGetKeyboard.invoke(v);
            if (kb == null) return null;
            int kx = (int) x - v.getPaddingLeft();
            int ky = (int) y - v.getPaddingTop();
            List<Keyboard.Key> keys = kb.getKeys();
            for (Keyboard.Key k : keys) if (k.isInside(kx, ky)) return k;
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static float dp(View v, float d) {
        return d * v.getResources().getDisplayMetrics().density;
    }

    /** Sends a cancel to the original touch handling so key repeat / popups stop. */
    private static void cancelOriginal(View v, MotionEvent ev) {
        MotionEvent c = MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), MotionEvent.ACTION_CANCEL, ev.getX(), ev.getY(), 0);
        sForwarding = true;
        try {
            v.onTouchEvent(c);
        } catch (Throwable ignored) {
        } finally {
            sForwarding = false;
            c.recycle();
        }
    }

    /** @return true when the event was consumed by a KlidBoard gesture. */
    public static boolean onTouch(View v, MotionEvent ev) {
        if (sForwarding || ev == null) return false;
        try {
            return handle(v, ev);
        } catch (Throwable t) {
            sMode = NONE;
            return false;
        }
    }

    private static boolean handle(View v, MotionEvent ev) {
        sView = new WeakReference<View>(v);
        int action = ev.getActionMasked();
        if (action == MotionEvent.ACTION_DOWN) {
            sMode = NONE;
            if (ev.getPointerCount() > 1) return false;
            Keyboard.Key k = keyAt(v, ev.getX(), ev.getY());
            if (k == null || k.codes == null || k.codes.length == 0) return false;
            int code = k.codes[0];
            if (code == -5 && pref(v, "km_swipe_delete", true)) {
                sMode = DEL_ARMED;
            } else if ((code == 32 || code == -117) && pref(v, "km_space_cursor", false)) {
                sMode = SPACE_ARMED;
            }
            sDownX = ev.getX();
            sLastStepX = sDownX;
            return false;
        }
        if (sMode == NONE) return false;
        if (ev.getPointerCount() > 1) {
            sMode = NONE;
            return false;
        }
        float x = ev.getX();
        if (action == MotionEvent.ACTION_MOVE) {
            float dx = x - sDownX;
            if (sMode == DEL_ARMED && dx < -dp(v, 28)) {
                sMode = DEL_SWIPE;
                cancelOriginal(v, ev);
                sLastStepX = x;
                deleteWord(v);
                return true;
            }
            if (sMode == SPACE_ARMED && Math.abs(dx) > dp(v, 6)) {
                sMode = SPACE_SWIPE;
                cancelOriginal(v, ev);
                sLastStepX = x;
                return true;
            }
            if (sMode == DEL_SWIPE) {
                if (x < sLastStepX - dp(v, 32)) {
                    sLastStepX = x;
                    deleteWord(v);
                }
                return true;
            }
            if (sMode == SPACE_SWIPE) {
                float step = dp(v, 11);
                while (x - sLastStepX > step) {
                    sLastStepX += step;
                    arrow(v, KeyEvent.KEYCODE_DPAD_RIGHT);
                }
                while (sLastStepX - x > step) {
                    sLastStepX -= step;
                    arrow(v, KeyEvent.KEYCODE_DPAD_LEFT);
                }
                return true;
            }
            return false;
        }
        if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
            boolean consumed = sMode == DEL_SWIPE || sMode == SPACE_SWIPE;
            sMode = NONE;
            if (consumed) {
                // let the original handler reset its own state (it was cancelled, so no key is sent)
                sForwarding = true;
                try {
                    v.onTouchEvent(ev);
                } catch (Throwable ignored) {
                } finally {
                    sForwarding = false;
                }
            }
            return consumed;
        }
        return sMode == DEL_SWIPE || sMode == SPACE_SWIPE;
    }

    private static boolean pref(View v, String key, boolean def) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(v.getContext()).getBoolean(key, def);
        } catch (Throwable t) {
            return def;
        }
    }

    private static void arrow(View v, int code) {
        InputMethodService ims = sIms.get();
        if (ims == null) return;
        ims.sendDownUpKeyEvents(code);
        v.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
    }

    private static void deleteWord(View v) {
        InputMethodService ims = sIms.get();
        if (ims == null) return;
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) {
            ic.commitText("", 1);
        } else {
            CharSequence before = ic.getTextBeforeCursor(64, 0);
            if (before == null || before.length() == 0) return;
            int i = before.length();
            while (i > 0 && Character.isWhitespace(before.charAt(i - 1))) i--;
            while (i > 0 && !Character.isWhitespace(before.charAt(i - 1))) i--;
            int n = before.length() - i;
            if (n <= 0) n = 1;
            ic.deleteSurroundingText(n, 0);
        }
        v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
    }
}
