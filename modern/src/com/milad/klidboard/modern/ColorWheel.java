package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ComposeShader;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

/** HSV colour wheel: drag the dot for hue/saturation, slider for brightness. */
public class ColorWheel extends View {
    public interface OnColor {
        void onColor(int color);
    }

    private final Paint wheel = new Paint(Paint.ANTI_ALIAS_FLAG), dot = new Paint(Paint.ANTI_ALIAS_FLAG), ring = new Paint(Paint.ANTI_ALIAS_FLAG), dim = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final float[] hsv = {0, 0, 1};
    private OnColor listener;
    private float cx, cy, r;

    public ColorWheel(Context c) {
        super(c);
        ring.setStyle(Paint.Style.STROKE);
        ring.setColor(0xFFFFFFFF);
        ring.setStrokeWidth(Ui.dp(c, 3));
        ring.setShadowLayer(Ui.dp(c, 3), 0, Ui.dp(c, 1), 0x66000000);
        setLayerType(LAYER_TYPE_SOFTWARE, null);
    }

    public void setColor(int color) {
        Color.colorToHSV(color, hsv);
        invalidate();
    }

    public int getColor() {
        return Color.HSVToColor(hsv);
    }

    public void setValue(float v) {
        hsv[2] = v;
        invalidate();
        if (listener != null) listener.onColor(getColor());
    }

    public float getValue() {
        return hsv[2];
    }

    public void setListener(OnColor l) {
        listener = l;
    }

    @Override
    protected void onMeasure(int w, int h) {
        int s = MeasureSpec.getSize(w);
        setMeasuredDimension(s, Math.min(s, Ui.dp(getContext(), 280)));
    }

    @Override
    protected void onSizeChanged(int w, int h, int ow, int oh) {
        cx = w / 2f;
        cy = h / 2f;
        r = Math.min(w, h) / 2f - Ui.dp(getContext(), 14);
        Shader sweep = new SweepGradient(cx, cy, new int[]{0xFFFF0000, 0xFFFF00FF, 0xFF0000FF, 0xFF00FFFF, 0xFF00FF00, 0xFFFFFF00, 0xFFFF0000}, null);
        Shader radial = new RadialGradient(cx, cy, r, 0xFFFFFFFF, 0x00FFFFFF, Shader.TileMode.CLAMP);
        wheel.setShader(new ComposeShader(sweep, radial, PorterDuff.Mode.SRC_OVER));
    }

    @Override
    protected void onDraw(Canvas c) {
        c.drawCircle(cx, cy, r, wheel);
        dim.setColor(Color.argb((int) ((1 - hsv[2]) * 255), 0, 0, 0));
        c.drawCircle(cx, cy, r, dim);
        double a = Math.toRadians(-hsv[0]);
        float d = hsv[1] * r;
        float x = cx + (float) (Math.cos(a) * d), y = cy + (float) (Math.sin(a) * d);
        dot.setColor(getColor());
        float dr = Ui.dp(getContext(), 13);
        c.drawCircle(x, y, dr, dot);
        c.drawCircle(x, y, dr, ring);
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        getParent().requestDisallowInterceptTouchEvent(true);
        float dx = e.getX() - cx, dy = e.getY() - cy;
        float dist = (float) Math.sqrt(dx * dx + dy * dy);
        float ang = (float) Math.toDegrees(Math.atan2(-dy, dx));
        if (ang < 0) ang += 360;
        hsv[0] = ang;
        hsv[1] = Math.min(1f, dist / r);
        invalidate();
        if (listener != null) listener.onColor(getColor());
        if (e.getAction() == MotionEvent.ACTION_UP) getParent().requestDisallowInterceptTouchEvent(false);
        return true;
    }

    /** Shows the picker in a dialog. */
    public static void pick(Activity a, int initial, final OnColor done) {
        final Context c = a;
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(Ui.dp(c, 18), Ui.dp(c, 16), Ui.dp(c, 18), Ui.dp(c, 6));
        final View swatch = new View(c);
        final TextView hex = Ui.text(c, "", 14, Ios.fg(c), true);
        LinearLayout top = new LinearLayout(c);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.addView(swatch, new LinearLayout.LayoutParams(Ui.dp(c, 40), Ui.dp(c, 40)));
        hex.setPadding(Ui.dp(c, 12), 0, 0, 0);
        top.addView(hex);
        box.addView(top);
        final ColorWheel w = new ColorWheel(c);
        w.setColor(initial);
        LinearLayout.LayoutParams wl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        wl.topMargin = Ui.dp(c, 8);
        box.addView(w, wl);
        TextView bl = Ui.text(c, "روشنایی", 13, Ios.fg2(c), false);
        bl.setPadding(0, Ui.dp(c, 8), 0, 0);
        box.addView(bl);
        final SeekBar sb = new SeekBar(c);
        sb.setMax(100);
        sb.setProgress((int) (w.getValue() * 100));
        box.addView(sb);
        final OnColor upd = new OnColor() {
            @Override public void onColor(int col) {
                GradientDrawable g = new GradientDrawable();
                g.setShape(GradientDrawable.OVAL);
                g.setColor(col);
                g.setStroke(Ui.dp(c, 1), 0x33000000);
                swatch.setBackground(g);
                hex.setText(String.format("#%06X", col & 0xFFFFFF));
            }
        };
        upd.onColor(w.getColor());
        w.setListener(upd);
        sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int p, boolean u) {
                if (u) w.setValue(p / 100f);
            }

            @Override public void onStartTrackingTouch(SeekBar s) {}

            @Override public void onStopTrackingTouch(SeekBar s) {}
        });
        Ui.show(new AlertDialog.Builder(a).setView(box)
                .setPositiveButton("انتخاب", new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int i) {
                        done.onColor(w.getColor());
                    }
                })
                .setNegativeButton("انصراف", null));
    }
}
