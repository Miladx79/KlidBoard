package com.milad.klidboard.modern;

import android.content.Context;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Nagram/Telegram-style list: ≡ handle to drag, icon, title, on/off switch. */
public class DragList extends LinearLayout {
    public interface Listener {
        void onOrder(List<String> keys);
        void onToggle(String key, boolean on);
    }

    public static class Item {
        public final String key, title, icon;
        public final int color;
        public boolean on;
        public final boolean canHide;
        /** 3.11 (optional): own leading icon view, a subtitle, and trailing controls */
        public View lead, trail;
        public String subtitle;

        public Item(String key, String title, String icon, int color, boolean on, boolean canHide) {
            this.key = key;
            this.title = title;
            this.icon = icon;
            this.color = color;
            this.on = on;
            this.canHide = canHide;
        }
    }

    private final List<Item> items = new ArrayList<Item>();
    private final List<View> rows = new ArrayList<View>();
    private Listener listener;
    private int rowH;
    private View dragging;
    private int from, to;
    private float downY;

    public DragList(Context c) {
        super(c);
        setOrientation(VERTICAL);
        rowH = Ui.dp(c, 60);
    }

    public void setListener(Listener l) {
        listener = l;
    }

    public void setItems(List<Item> list) {
        items.clear();
        items.addAll(list);
        rebuild();
    }

    private void rebuild() {
        removeAllViews();
        rows.clear();
        for (int i = 0; i < items.size(); i++) {
            View r = makeRow(items.get(i), i);
            rows.add(r);
            addView(r, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, rowH));
        }
    }

    private View makeRow(final Item it, int index) {
        final Context c = getContext();
        final LinearLayout r = new LinearLayout(c);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setPadding(Ui.dp(c, 6), 0, Ui.dp(c, 14), 0);
        r.setBackgroundColor(Ios.card(c));
        ImageView h = new ImageView(c);
        h.setImageDrawable(Ui.tinted(c, "km_s_drag_handle", Ui.alpha(Ios.fg2(c), 0xAA)));
        h.setScaleType(ImageView.ScaleType.CENTER);
        h.setPadding(Ui.dp(c, 10), Ui.dp(c, 10), Ui.dp(c, 10), Ui.dp(c, 10));
        r.addView(h, new LayoutParams(Ui.dp(c, 44), Ui.dp(c, 48)));
        if (it.lead != null) {
            if (it.lead.getParent() instanceof ViewGroup) ((ViewGroup) it.lead.getParent()).removeView(it.lead);
            r.addView(it.lead, new LayoutParams(Ui.dp(c, 30), Ui.dp(c, 30)));
        } else r.addView(Ui.squircleIcon(c, it.icon, it.color, 30));
        LinearLayout tx = new LinearLayout(c);
        tx.setOrientation(VERTICAL);
        tx.setPadding(Ui.dp(c, 12), 0, Ui.dp(c, 8), 0);
        tx.addView(Ui.text(c, it.title, 15.5f, Ios.fg(c), false));
        final TextView sub = Ui.text(c, it.subtitle != null ? it.subtitle : "پنهان", 12.5f, Ios.fg2(c), false);
        sub.setSingleLine(true);
        sub.setEllipsize(android.text.TextUtils.TruncateAt.MIDDLE);
        sub.setVisibility(it.subtitle != null || !it.on ? VISIBLE : GONE);
        tx.addView(sub);
        r.addView(tx, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (it.canHide) {
            final Switch s = Ios.toggle(c, it.on, new CompoundButton.OnCheckedChangeListener() {
                @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                    it.on = on;
                    sub.setVisibility(on ? GONE : VISIBLE);
                    if (listener != null) listener.onToggle(it.key, on);
                }
            });
            r.addView(s);
            r.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    s.toggle();
                }
            });
        }
        if (it.trail != null) {
            if (it.trail.getParent() instanceof ViewGroup) ((ViewGroup) it.trail.getParent()).removeView(it.trail);
            r.addView(it.trail);
        }
        // bottom divider (inset like Telegram)
        h.setOnTouchListener(new OnTouchListener() {
            @Override public boolean onTouch(View v, MotionEvent e) {
                return drag(r, e);
            }
        });
        r.setOnLongClickListener(new OnLongClickListener() {
            @Override public boolean onLongClick(View v) {
                return false;
            }
        });
        return r;
    }

    private boolean drag(View row, MotionEvent e) {
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                dragging = row;
                from = to = rows.indexOf(row);
                downY = e.getRawY();
                getParent().requestDisallowInterceptTouchEvent(true);
                row.setElevation(Ui.dp(getContext(), 8));
                row.setScaleX(1.02f);
                row.setScaleY(1.02f);
                row.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                return true;
            case MotionEvent.ACTION_MOVE:
                if (dragging == null) return false;
                float dy = e.getRawY() - downY;
                float minDy = -from * rowH, maxDy = (rows.size() - 1 - from) * rowH;
                dy = Math.max(minDy, Math.min(maxDy, dy));
                dragging.setTranslationY(dy);
                int nt = from + Math.round(dy / rowH);
                nt = Math.max(0, Math.min(rows.size() - 1, nt));
                if (nt != to) {
                    to = nt;
                    dragging.performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
                    for (int i = 0; i < rows.size(); i++) {
                        View v = rows.get(i);
                        if (v == dragging) continue;
                        float target = 0;
                        if (from < to && i > from && i <= to) target = -rowH;
                        else if (from > to && i >= to && i < from) target = rowH;
                        v.animate().translationY(target).setDuration(140).start();
                    }
                }
                return true;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_CANCEL:
                if (dragging == null) return false;
                getParent().requestDisallowInterceptTouchEvent(false);
                View d = dragging;
                dragging = null;
                d.setElevation(0);
                d.setScaleX(1f);
                d.setScaleY(1f);
                if (to != from) {
                    Item it = items.remove(from);
                    items.add(to, it);
                    for (View v : rows) {
                        v.animate().cancel();
                        v.setTranslationY(0);
                    }
                    rebuild();
                    if (listener != null) {
                        List<String> keys = new ArrayList<String>();
                        for (Item x : items) keys.add(x.key);
                        listener.onOrder(keys);
                    }
                } else {
                    d.animate().translationY(0).setDuration(120).start();
                }
                return true;
        }
        return false;
    }
}
