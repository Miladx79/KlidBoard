package com.milad.klidboard.a;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;

import com.milad.klidboard.modern.EmojiData;

/**
 * KlidBoard-modern replacement of the original EmojiGrid adapter (com.milad.klidboard.a.g).
 * Same constructor as the original so PopUpControl keeps working, but emoji are drawn with the
 * phone's own (always up-to-date) emoji font instead of 2016 sprite sheets, and long-press opens
 * skin tones.
 *
 * mode 0 = emoji, mode 1 = text smileys ( :-D ), mode 2 = kaomoji faces.
 */
public class g extends BaseAdapter {
    private static final String ACTION = "com.milad.klidboard.emoji";

    private final Context ctx;
    private final n[] items;
    private final boolean noRecents;
    private final int mode;
    private final float density;
    private final SharedPreferences tonePrefs;

    public g(Context context, n[] arr, boolean noRecents, boolean defEmoji, int mode, int category) {
        this.ctx = context;
        this.items = arr == null ? new n[0] : arr;
        this.noRecents = noRecents;
        this.mode = mode;
        this.density = context.getResources().getDisplayMetrics().density;
        this.tonePrefs = context.getSharedPreferences("EmojiTones", 0);
    }

    @Override public int getCount() { return items.length; }
    @Override public Object getItem(int i) { return items[i]; }
    @Override public long getItemId(int i) { return i; }

    private int dp(float v) { return (int) (v * density + 0.5f); }

    private String display(int pos) {
        String e = items[pos].a();
        if (mode == 0 && e != null) {
            String pref = tonePrefs.getString(e, null);
            if (pref != null) return pref;
        }
        return e;
    }

    @Override
    public View getView(final int pos, View convert, ViewGroup parent) {
        TextView tv = (convert instanceof TextView) ? (TextView) convert : new TextView(ctx);
        tv.setGravity(Gravity.CENTER);
        tv.setIncludeFontPadding(false);
        tv.setSingleLine(mode != 2);
        tv.setTextColor(0xFF263238);
        if (mode == 0) {
            tv.setLayoutParams(new AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 27f);
        } else if (mode == 1) {
            tv.setLayoutParams(new AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 22f);
        } else {
            tv.setLayoutParams(new AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18f);
        }
        tv.setText(display(pos));
        tv.setBackgroundResource(selectableBackground());
        tv.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                commit(display(pos), mode == 0 && !noRecents ? items[pos].a() : null);
            }
        });
        if (mode == 0) {
            tv.setOnLongClickListener(new View.OnLongClickListener() {
                @Override public boolean onLongClick(View v) {
                    String[] tones = EmojiData.tones(items[pos].a());
                    if (tones == null) return false;
                    v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                    showTones(v, items[pos].a(), tones);
                    return true;
                }
            });
        } else {
            tv.setOnLongClickListener(null);
            tv.setLongClickable(false);
        }
        return tv;
    }

    private int selectableBackground() {
        TypedValue tv = new TypedValue();
        int attr = Build.VERSION.SDK_INT >= 21 ? android.R.attr.selectableItemBackgroundBorderless : android.R.attr.selectableItemBackground;
        if (ctx.getTheme().resolveAttribute(attr, tv, true)) return tv.resourceId;
        return 0;
    }

    /** Sends the emoji to the keyboard service exactly like the original panel did. */
    private void commit(String text, String recentKey) {
        if (text == null) return;
        Intent i = new Intent(ACTION).putExtra("char", text);
        i.setPackage(ctx.getPackageName());
        ctx.sendBroadcast(i);
        if (recentKey != null) {
            try { new l().a(text); } catch (Throwable ignored) {}
        }
    }

    private void showTones(View anchor, final String base, String[] tones) {
        LinearLayout row = new LinearLayout(ctx);
        row.setOrientation(LinearLayout.HORIZONTAL);
        int pad = dp(6);
        row.setPadding(pad, pad, pad, pad);
        GradientDrawable bg = new GradientDrawable();
        bg.setColor(Color.WHITE);
        bg.setCornerRadius(dp(14));
        bg.setStroke(dp(1), 0x22000000);
        row.setBackground(bg);
        if (Build.VERSION.SDK_INT >= 21) row.setElevation(dp(8));
        final PopupWindow pw = new PopupWindow(row, ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT, true);
        pw.setOutsideTouchable(true);
        pw.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
        for (final String t : tones) {
            TextView tv = new TextView(ctx);
            tv.setText(t);
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 28f);
            tv.setGravity(Gravity.CENTER);
            tv.setLayoutParams(new LinearLayout.LayoutParams(dp(46), dp(50)));
            tv.setBackgroundResource(selectableBackground());
            tv.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    if (t.equals(base)) tonePrefs.edit().remove(base).apply();
                    else tonePrefs.edit().putString(base, t).apply();
                    commit(t, noRecents ? null : base);
                    pw.dismiss();
                    notifyDataSetChanged();
                }
            });
            row.addView(tv);
        }
        row.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
        int xoff = (anchor.getWidth() - row.getMeasuredWidth()) / 2;
        int yoff = -(anchor.getHeight() + row.getMeasuredHeight());
        try {
            pw.showAsDropDown(anchor, xoff, yoff);
        } catch (Throwable t) {
            // window token gone – ignore
        }
    }
}
