package com.milad.klidboard.modern;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

/**
 * The frame that holds the keyboard view (child 0) and every panel drawn over it (tools menu and its pages,
 * quick info, saved texts, the one-hand rail…). 3.6.1: the frame is exactly as tall as the keyboard view –
 * every other child is measured with that height, so a panel can never grow past the keyboard and push the
 * app up (a long quick-info list, the translate page's language lists). Panels scroll inside instead, the way
 * Gboard / HeliBoard / FlorisBoard lock their clipboard and emoji panels to the measured keyboard height.
 * The height follows the user's key-height setting and the orientation, because it is the keyboard view's own
 * measured height every time.
 */
public final class KbFrame extends FrameLayout {
    /** Keyboard view height (px) the last time it was measured, and the orientation it was measured in. */
    private static int sKbH, sOrient;

    public KbFrame(Context c) {
        super(c);
    }

    /**
     * 3.17: while an opaque full panel (saved texts, clipboard, quick info, tools…) covers the keys, the keyboard
     * view under it is not drawn – it was redrawn behind the panel on every scroll frame, which made the saved
     * texts list stutter. It keeps its size (INVISIBLE, not GONE), so the panel height does not change.
     */
    @Override public void onViewAdded(View child) {
        super.onViewAdded(child);
        post(cover);
    }

    @Override public void onViewRemoved(View child) {
        super.onViewRemoved(child);
        post(cover);
    }

    private final Runnable cover = new Runnable() {
        @Override public void run() {
            updateCover();
        }
    };

    void updateCover() {
        try {
            int n = getChildCount();
            if (n == 0) return;
            View kb = getChildAt(0);
            boolean covered = false;
            for (int i = 1; i < n && !covered; i++) {
                View c = getChildAt(i);
                if (c.getVisibility() != VISIBLE) continue;
                ViewGroup.LayoutParams lp = c.getLayoutParams();
                if (lp == null || lp.height != ViewGroup.LayoutParams.MATCH_PARENT || lp.width != ViewGroup.LayoutParams.MATCH_PARENT) continue;
                android.graphics.drawable.Drawable bg = c.getBackground();
                if (bg instanceof android.graphics.drawable.ColorDrawable && ((android.graphics.drawable.ColorDrawable) bg).getAlpha() == 255
                        && (((android.graphics.drawable.ColorDrawable) bg).getColor() >>> 24) == 0xFF) covered = true;
            }
            int want = covered ? INVISIBLE : VISIBLE;
            if (kb.getVisibility() != GONE && kb.getVisibility() != want) kb.setVisibility(want);
        } catch (Throwable ignored) {
        }
    }

    /** Height of the keyboard keys area (px) – the height every in-keyboard panel gets. 0 if not known yet. */
    static int keyboardHeight() {
        FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (f != null && f.getChildCount() > 0) {
            int h = f.getChildAt(0).getHeight();
            if (h > 0) return h;
        }
        return sKbH;
    }

    /** Keys + smart bar (px): the whole input area, the height of a panel that also covers the smart bar. */
    static int inputAreaHeight() {
        int kb = keyboardHeight();
        return kb <= 0 ? 0 : kb + Modern.barHeight();
    }

    @Override
    protected void onMeasure(int wSpec, int hSpec) {
        int n = getChildCount();
        View kb = n == 0 ? null : getChildAt(0);
        if (kb == null) {
            super.onMeasure(wSpec, hSpec);
            return;
        }
        int orient = getResources().getConfiguration().orientation;
        int kbH = 0;
        if (kb.getVisibility() != GONE) {
            measureChildWithMargins(kb, wSpec, 0, MeasureSpec.makeMeasureSpec(MeasureSpec.getSize(hSpec), MeasureSpec.getMode(hSpec)), 0);
            LayoutParams lp = (LayoutParams) kb.getLayoutParams();
            kbH = kb.getMeasuredHeight() + lp.topMargin + lp.bottomMargin;
        }
        if (kbH > 0) {
            sKbH = kbH;
            sOrient = orient;
        } else if (orient == sOrient) {
            kbH = sKbH;
        }
        if (kbH <= 0) {
            super.onMeasure(wSpec, hSpec);
            return;
        }
        int padV = getPaddingTop() + getPaddingBottom(), padH = getPaddingLeft() + getPaddingRight();
        int width = MeasureSpec.getMode(wSpec) == MeasureSpec.UNSPECIFIED ? kb.getMeasuredWidth() + padH : MeasureSpec.getSize(wSpec);
        int total = kbH + padV;
        int exactW = MeasureSpec.makeMeasureSpec(width, MeasureSpec.EXACTLY);
        for (int i = 1; i < n; i++) {
            View c = getChildAt(i);
            if (c.getVisibility() == GONE) continue;
            LayoutParams lp = (LayoutParams) c.getLayoutParams();
            int cw = getChildMeasureSpec(exactW, padH + lp.leftMargin + lp.rightMargin, lp.width);
            int avail = Math.max(0, kbH - lp.topMargin - lp.bottomMargin);
            int ch;
            if (lp.height == ViewGroup.LayoutParams.MATCH_PARENT) ch = MeasureSpec.makeMeasureSpec(avail, MeasureSpec.EXACTLY);
            else if (lp.height >= 0) ch = MeasureSpec.makeMeasureSpec(Math.min(lp.height, avail), MeasureSpec.EXACTLY);
            else ch = MeasureSpec.makeMeasureSpec(avail, MeasureSpec.AT_MOST);
            c.measure(cw, ch);
        }
        setMeasuredDimension(width, total);
    }

    /**
     * Legacy popups that replace the keyboard (emoji / clipboard / voice, shown at the top of the input window)
     * are sized by the original code as "keyboard + 46sp". Lock them to the real keys + smart bar height so they
     * are never taller than the keyboard. Small popups (key preview, long-press keys) are left alone.
     */
    static void fitPopup(PopupWindow p, int x, int y) {
        try {
            int kb = keyboardHeight();
            if (kb <= 0 || p == null) return;
            int h = p.getHeight();
            if (h <= kb * 3 / 4) return;
            int area = inputAreaHeight();
            if (x == 0 && y == 0) {
                // full panel at the top of the input window: down to the keyboard's bottom edge (3.9.0: measured
                // in the window, so extra strips above the keys – search / translate / paste chip – never leave
                // the bottom key row peeking out under the panel)
                int bottom = keysBottomInWindow();
                p.setHeight(Math.max(area, bottom));
            } else if (h > area) p.setHeight(area);
        } catch (Throwable ignored) {
        }
    }

    /** Bottom edge of the keys (px) in the input window's coordinates; 0 if unknown. */
    static int keysBottomInWindow() {
        try {
            FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            if (f == null || f.getChildCount() == 0) return 0;
            View kb = f.getChildAt(0);
            if (kb.getHeight() <= 0) return 0;
            int[] loc = new int[2];
            kb.getLocationInWindow(loc);
            return loc[1] + kb.getHeight();
        } catch (Throwable t) {
            return 0;
        }
    }

    /**
     * After a full legacy popup is shown (clipboard list, saved texts, emoji, voice…): make its content fill the
     * whole window so nothing of the keyboard shows under it, and log the geometry for the CI overlap sweep.
     */
    static void stretch(final android.widget.PopupWindow p, int x, int y) {
        if (p == null || x != 0 || y != 0) return;
        final View cv = p.getContentView();
        if (cv == null) return;
        Runnable r = new Runnable() {
            @Override public void run() {
                try {
                    if (!p.isShowing()) return;
                    int win = cv.getRootView().getHeight();
                    if (win <= 0) return;
                    ViewGroup.LayoutParams lp = cv.getLayoutParams();
                    if (lp != null && lp.height != ViewGroup.LayoutParams.MATCH_PARENT && cv.getHeight() < win) {
                        lp.height = ViewGroup.LayoutParams.MATCH_PARENT;
                        cv.setLayoutParams(lp);
                    }
                    if (cv instanceof ViewGroup && ((ViewGroup) cv).getChildCount() == 1) {
                        View in = ((ViewGroup) cv).getChildAt(0);
                        ViewGroup.LayoutParams il = in.getLayoutParams();
                        if (il != null && il.height == ViewGroup.LayoutParams.WRAP_CONTENT) {
                            il.height = ViewGroup.LayoutParams.MATCH_PARENT;
                            in.setLayoutParams(il);
                        }
                    }
                    int[] loc = new int[2];
                    cv.getLocationInWindow(loc);
                    android.util.Log.i("KBGEOM", "popup win=" + win + " content=" + cv.getHeight() + " keysBottom=" + keysBottomInWindow()
                            + " area=" + inputAreaHeight());
                } catch (Throwable ignored) {
                }
            }
        };
        cv.post(r);
        cv.postDelayed(r, 250);
    }

    static boolean landscape(Context c) {
        return c.getResources().getConfiguration().orientation == Configuration.ORIENTATION_LANDSCAPE;
    }
}
