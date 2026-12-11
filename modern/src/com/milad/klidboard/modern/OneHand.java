package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.PorterDuff;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

/** One-handed mode: squeezes the keys to one side and shows a small side panel (switch side / exit). */
final class OneHand {
    private OneHand() {}

    static final String PREF = "km_one_hand"; // 0 off, 1 right, 2 left
    private static final float SCALE = 0.82f;
    static final String TAG_SIDE = "km_onehand_side";

    static int mode(Context c) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(c).getInt(PREF, 0);
        } catch (Throwable t) {
            return 0;
        }
    }

    static void set(Context c, int m) {
        PreferenceManager.getDefaultSharedPreferences(c).edit().putInt(PREF, m).apply();
    }

    static void toggle(View anyInKeyboard) {
        Context c = anyInKeyboard.getContext();
        set(c, mode(c) == 0 ? 1 : 0);
        apply(Modern.sKbFrame == null ? null : Modern.sKbFrame.get());
    }

    /** frame = FrameLayout that holds the keyboard view as child 0. */
    static void apply(final FrameLayout frame) {
        if (frame == null || frame.getChildCount() == 0) return;
        final View kb = frame.getChildAt(0);
        View old = frame.findViewWithTag(TAG_SIDE);
        if (old != null) frame.removeView(old);
        final Context c = frame.getContext();
        int m = mode(c);
        if (m == 0) {
            kb.setScaleX(1f);
            return;
        }
        int w = c.getResources().getDisplayMetrics().widthPixels;
        kb.setPivotX(m == 1 ? w : 0);
        kb.setPivotY(0);
        kb.setScaleX(SCALE);

        Palette pal = Palette.of(c, kb);
        int fg = pal.onSurface;

        LinearLayout side = new LinearLayout(c);
        side.setTag(TAG_SIDE);
        side.setOrientation(LinearLayout.VERTICAL);
        side.setGravity(Gravity.CENTER);
        side.setBackgroundColor(pal.surface);
        side.addView(icon(c, "km_oh_swap", fg, new View.OnClickListener() {
            @Override public void onClick(View v) {
                set(c, mode(c) == 1 ? 2 : 1);
                apply(frame);
            }
        }), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        side.addView(icon(c, "km_oh_exit", fg, new View.OnClickListener() {
            @Override public void onClick(View v) {
                set(c, 0);
                apply(frame);
            }
        }), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams((int) (w * (1f - SCALE)), ViewGroup.LayoutParams.MATCH_PARENT);
        lp.gravity = m == 1 ? Gravity.LEFT : Gravity.RIGHT;
        frame.addView(side, lp);
    }

    private static View icon(Context c, String name, int color, View.OnClickListener l) {
        ImageView iv = new ImageView(c);
        int r = c.getResources().getIdentifier(name, "drawable", c.getPackageName());
        if (r != 0) iv.setImageResource(r);
        iv.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setOnClickListener(l);
        return iv;
    }
}
