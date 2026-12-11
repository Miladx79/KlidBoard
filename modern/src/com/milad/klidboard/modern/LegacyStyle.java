package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;

/**
 * 3.6.1: the panels the original code still builds inside its keyboard popup (PopUpControl: clipboard list and
 * voice input) had a fixed look of their own – a navy clipboard sheet with white buttons, white «guess» buttons
 * on the voice page. They now take the keyboard's {@link Palette} like every other panel: surface sheet,
 * tonal cards for rows and buttons, onSurface text. Called from {@link Lang#popAt} before the popup is shown;
 * list rows (created later by the adapter) are styled after every layout of the list.
 */
public final class LegacyStyle {
    private LegacyStyle() {}

    private static View find(View root, String id) {
        int r = Ui.res(root.getContext(), id, "id");
        return r == 0 ? null : root.findViewById(r);
    }

    static void apply(View root) {
        if (root == null) return;
        Context c = root.getContext();
        View cp = find(root, "cp_lay");
        View voice = find(root, "speach_lay");
        if (cp == null && voice == null) return;
        Palette pal = Palette.get(c);
        if (cp != null) clipboard(c, cp, pal);
        if (voice != null) voice(c, voice);
    }

    // ------------------------------------------------------------------ clipboard
    private static void clipboard(Context c, View cp, Palette pal) {
        GradientDrawable sheet = new GradientDrawable();
        sheet.setColor(pal.surface);
        float r = Ui.dp(c, 18);
        sheet.setCornerRadii(new float[]{r, r, r, r, 0, 0, 0, 0});
        cp.setBackground(sheet);
        for (String b : new String[]{"cpclose", "cpclear", "cpref", "cb_cancel_sel", "cb_all_sel", "cb_delete_sel"}) {
            View v = find(cp, b);
            if (v instanceof TextView) {
                v.setBackground(pal.card(c, 14));
                ((TextView) v).setTextColor(pal.onSurface);
            }
        }
        View lv = find(cp, "cplistView");
        if (lv instanceof ListView) {
            final ListView list = (ListView) lv;
            list.setTag(Ui.res(c, "cplistView", "id"), pal);
            styleRows(list, pal);
            if (list.getTag() == null) {
                list.setTag("km_styled");
                list.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                    @Override public void onGlobalLayout() {
                        Object p = list.getTag(Ui.res(list.getContext(), "cplistView", "id"));
                        if (p instanceof Palette) styleRows(list, (Palette) p);
                    }
                });
            }
        }
    }

    private static void styleRows(ListView list, Palette pal) {
        Context c = list.getContext();
        int key = Ui.res(c, "cp_text", "id");
        for (int i = 0; i < list.getChildCount(); i++) {
            View row = list.getChildAt(i);
            if (row == null || row.getTag(key) == pal) continue;
            row.setTag(key, pal);
            int dx = Ui.dp(c, 6), dy = Ui.dp(c, 3);
            Drawable card = Ui.ripple(Ui.round(pal.surfaceVariant, Ui.dp(c, 16)), pal.ripple);
            row.setBackground(new InsetDrawable(card, dx, dy, dx, dy));
            View t = find(row, "cp_text");
            if (t instanceof TextView) ((TextView) t).setTextColor(pal.onSurface);
            View n = find(row, "cp_number");
            if (n instanceof TextView) ((TextView) n).setTextColor(Contrast.ensure(pal.primaryText, pal.surfaceVariant, Contrast.TEXT));
            for (String ic : new String[]{"cp_edit", "cp_del"}) {
                View v = find(row, ic);
                if (v instanceof ImageView) ((ImageView) v).setColorFilter(pal.onSurfaceVariant, PorterDuff.Mode.SRC_IN);
            }
            View cb = find(row, "chbox");
            if (cb instanceof CheckBox) pal.choice((CheckBox) cb);
        }
    }

    // ------------------------------------------------------------------ language switch indicator (swipe on space)
    /** KlidBoardView.onTouchEvent: the «فارسی / English» circle shown while swiping on space. Was a white disc. */
    public static void showLang(android.widget.PopupWindow p, View parent, int gravity, int x, int y) {
        if (p == null) return;
        if (!p.isShowing()) {
            try {
                View root = p.getContentView();
                Context c = root.getContext();
                Palette pal = Palette.get(c);
                View circle = find(root, "circlelang");
                if (circle instanceof ViewGroup && ((ViewGroup) circle).getChildCount() > 0) {
                    GradientDrawable disc = new GradientDrawable();
                    disc.setShape(GradientDrawable.OVAL);
                    disc.setColor(pal.surfaceHigh);
                    disc.setStroke(Ui.dp(c, 2), pal.primary);
                    ((ViewGroup) circle).getChildAt(0).setBackground(disc);
                }
                for (String id : new String[]{"textView1", "textView2"}) {
                    View t = find(root, id);
                    if (t instanceof TextView) ((TextView) t).setTextColor(pal.onSurface);
                }
                View l = find(root, "ltext");
                if (l instanceof TextView) {
                    l.setBackground(Ui.round(pal.surfaceHigh, Ui.dp(c, 16)));
                    ((TextView) l).setTextColor(pal.onSurface);
                }
            } catch (Throwable ignored) {
            }
        }
        try {
            p.showAtLocation(parent, gravity, x, y);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ voice
    /**
     * The voice page writes its status line in white / red itself, so it keeps a dark sheet; only its white
     * buttons become tonal cards and the bar icons get a matching ink.
     */
    private static void voice(Context c, View voice) {
        voice.setBackgroundColor(0xF2161A28);
        for (String b : new String[]{"guess_1", "guess_2", "guess_3", "guess_4", "guess_5", "respeach"}) {
            View v = find(voice, b);
            if (v instanceof TextView) {
                v.setBackground(Ui.ripple(Ui.round(0x26FFFFFF, Ui.dp(c, 14)), 0x33FFFFFF));
                ((TextView) v).setTextColor(0xFFF1F3FA);
            }
        }
        View tab = find(voice, "speach_tab");
        if (tab != null) tab.setBackgroundColor(0xFF20263A);
        if (tab instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) tab;
            for (int i = 0; i < g.getChildCount(); i++) {
                View v = g.getChildAt(i);
                if (v instanceof ImageView) ((ImageView) v).setColorFilter(0xFFF1F3FA, PorterDuff.Mode.SRC_IN);
                else if (v instanceof TextView) ((TextView) v).setTextColor(0xFFF1F3FA);
            }
        }
    }
}
