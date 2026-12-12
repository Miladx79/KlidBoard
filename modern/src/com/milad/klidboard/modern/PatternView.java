package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;

/** 3×3 unlock pattern. Reports the dots as "0,4,8,…" (row-major) when the finger lifts. */
final class PatternView extends View {
    interface Done {
        void done(String pattern, int dots);
    }

    private final Paint dot = new Paint(Paint.ANTI_ALIAS_FLAG), ring = new Paint(Paint.ANTI_ALIAS_FLAG), line = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final ArrayList<Integer> path = new ArrayList<Integer>();
    private float fx, fy;
    private boolean drawing, error, enabled2 = true, hidden;
    private Done done;
    private int color, errColor;

    PatternView(Context c, int color, int errColor) {
        super(c);
        this.color = color;
        this.errColor = errColor;
        line.setStyle(Paint.Style.STROKE);
        line.setStrokeCap(Paint.Cap.ROUND);
        line.setStrokeJoin(Paint.Join.ROUND);
        line.setStrokeWidth(Ui.dp(c, 5));
        ring.setStyle(Paint.Style.FILL);
        setContentDescription("pattern");
    }

    void setOnDone(Done d) {
        done = d;
    }

    /** Hide the drawn line (so nobody behind you sees the shape). */
    void setHidden(boolean h) {
        hidden = h;
    }

    void setInputEnabled(boolean e) {
        enabled2 = e;
        if (!e) clear();
    }

    void showError() {
        error = true;
        invalidate();
        postDelayed(new Runnable() {
            @Override public void run() {
                clear();
            }
        }, 700);
    }

    void clear() {
        path.clear();
        error = false;
        drawing = false;
        invalidate();
    }

    @Override protected void onMeasure(int w, int h) {
        int s = Math.min(MeasureSpec.getSize(w), MeasureSpec.getSize(h));
        if (MeasureSpec.getMode(h) == MeasureSpec.UNSPECIFIED) s = MeasureSpec.getSize(w);
        setMeasuredDimension(s, s);
    }

    private float cx(int i) {
        return getWidth() * (1 + 2 * (i % 3)) / 6f;
    }

    private float cy(int i) {
        return getHeight() * (1 + 2 * (i / 3)) / 6f;
    }

    private int hit(float x, float y) {
        float r = getWidth() / 9f;
        for (int i = 0; i < 9; i++) {
            float dx = x - cx(i), dy = y - cy(i);
            if (dx * dx + dy * dy < r * r) return i;
        }
        return -1;
    }

    private void add(int i) {
        if (i < 0 || path.contains(i)) return;
        if (!path.isEmpty()) { // passing over a middle dot takes it too, like Android's own lock
            int last = path.get(path.size() - 1);
            int lr = last / 3, lc = last % 3, r = i / 3, c = i % 3;
            if ((lr + r) % 2 == 0 && (lc + c) % 2 == 0) {
                int mid = ((lr + r) / 2) * 3 + (lc + c) / 2;
                if (!path.contains(mid)) path.add(mid);
            }
        }
        path.add(i);
        performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (!enabled2) return true;
        switch (e.getActionMasked()) {
            case MotionEvent.ACTION_DOWN:
                path.clear();
                error = false;
                drawing = true;
                getParent().requestDisallowInterceptTouchEvent(true);
            case MotionEvent.ACTION_MOVE:
                fx = e.getX();
                fy = e.getY();
                add(hit(fx, fy));
                invalidate();
                return true;
            case MotionEvent.ACTION_UP:
                drawing = false;
                invalidate();
                if (!path.isEmpty() && done != null) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < path.size(); i++) {
                        if (i > 0) sb.append(',');
                        sb.append(path.get(i));
                    }
                    done.done(sb.toString(), path.size());
                }
                return true;
            case MotionEvent.ACTION_CANCEL:
                clear();
                return true;
        }
        return true;
    }

    @Override protected void onDraw(Canvas cv) {
        int col = error ? errColor : color;
        float r = getWidth() / 34f;
        if (!hidden || error) {
            line.setColor(Ui.alpha(col, 0xAA));
            for (int i = 1; i < path.size(); i++)
                cv.drawLine(cx(path.get(i - 1)), cy(path.get(i - 1)), cx(path.get(i)), cy(path.get(i)), line);
            if (drawing && !path.isEmpty()) cv.drawLine(cx(path.get(path.size() - 1)), cy(path.get(path.size() - 1)), fx, fy, line);
        }
        for (int i = 0; i < 9; i++) {
            boolean on = path.contains(i) && (!hidden || error);
            if (on) {
                ring.setColor(Ui.alpha(col, 0x33));
                cv.drawCircle(cx(i), cy(i), r * 2.6f, ring);
            }
            dot.setColor(on ? col : Ui.alpha(color, 0x77));
            cv.drawCircle(cx(i), cy(i), on ? r * 1.25f : r, dot);
        }
    }
}
