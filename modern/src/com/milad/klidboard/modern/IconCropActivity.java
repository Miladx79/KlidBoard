package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.InputStream;

/**
 * 3.10.0: make a Quick Info icon from a photo. The photo fills the screen; drag the circle onto the part you
 * want and pinch (or use − / +) to size it, then «تأیید». Returns EXTRA_ICON = "img:<file>".
 */
public class IconCropActivity extends Activity {
    static final String EXTRA_ICON = "icon";
    private CropView crop;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Uri uri = getIntent().getData();
        Bitmap bmp = uri == null ? null : decode(uri);
        if (bmp == null) {
            Lang.toast(this, Lang.t("این عکس باز نشد"), Toast.LENGTH_SHORT).show();
            finish();
            return;
        }
        try {
            if (getActionBar() != null) getActionBar().hide();
            getWindow().setStatusBarColor(0xFF000000);
            getWindow().setNavigationBarColor(0xFF000000);
        } catch (Throwable ignored) {
        }
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF000000);
        TextView hint = Ui.text(this, Lang.t("دایره رو روی قسمتی که می‌خوای بکش؛ با دو انگشت بزرگ و کوچیکش کن"), 14, 0xFFE8EAF0, false);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(dp(16), dp(18), dp(16), dp(10));
        root.addView(hint);
        crop = new CropView(this, bmp);
        crop.setTag("crop_view");
        root.addView(crop, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        LinearLayout bar = new LinearLayout(this);
        bar.setGravity(Gravity.CENTER);
        bar.setPadding(dp(12), dp(10), dp(12), dp(16));
        TextView cancel = button(Lang.t("انصراف"), 0x33FFFFFF);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                setResult(RESULT_CANCELED);
                finish();
            }
        });
        TextView minus = button("−", 0x33FFFFFF);
        minus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                crop.zoom(0.85f);
            }
        });
        TextView plus = button("+", 0x33FFFFFF);
        plus.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                crop.zoom(1.18f);
            }
        });
        TextView ok = button(Lang.t("تأیید"), Ios.TEAL);
        ok.setTag("crop_ok");
        ok.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String id = CustomIcons.save(IconCropActivity.this, crop.result(256));
                if (id == null) {
                    Lang.toast(IconCropActivity.this, Lang.t("ذخیره نشد؛ دوباره امتحان کن"), Toast.LENGTH_SHORT).show();
                    return;
                }
                setResult(RESULT_OK, new Intent().putExtra(EXTRA_ICON, id));
                finish();
            }
        });
        bar.addView(cancel, lp(1f));
        bar.addView(minus, lp(0.55f));
        bar.addView(plus, lp(0.55f));
        bar.addView(ok, lp(1f));
        root.addView(bar);
        setContentView(root);
    }

    private LinearLayout.LayoutParams lp(float w) {
        LinearLayout.LayoutParams l = new LinearLayout.LayoutParams(0, dp(48), w);
        l.setMargins(dp(5), 0, dp(5), 0);
        return l;
    }

    private TextView button(String s, int bg) {
        TextView t = Ui.text(this, s, 16, 0xFFFFFFFF, true);
        t.setGravity(Gravity.CENTER);
        t.setBackground(Ui.ripple(Ui.round(bg, dp(24)), 0x44FFFFFF));
        return t;
    }

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    /** Loads the photo scaled to ≤ 2048 px and turned upright (EXIF). */
    private Bitmap decode(Uri uri) {
        try {
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            InputStream in = getContentResolver().openInputStream(uri);
            BitmapFactory.decodeStream(in, null, o);
            in.close();
            int s = 1;
            while (Math.max(o.outWidth, o.outHeight) / s > 2048) s *= 2;
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = s;
            in = getContentResolver().openInputStream(uri);
            Bitmap b = BitmapFactory.decodeStream(in, null, o2);
            in.close();
            if (b == null) return null;
            int deg = 0;
            if (Build.VERSION.SDK_INT >= 24) {
                try {
                    InputStream e = getContentResolver().openInputStream(uri);
                    android.media.ExifInterface ex = new android.media.ExifInterface(e);
                    int or = ex.getAttributeInt(android.media.ExifInterface.TAG_ORIENTATION, 1);
                    deg = or == 6 ? 90 : or == 3 ? 180 : or == 8 ? 270 : 0;
                    e.close();
                } catch (Throwable ignored) {
                }
            }
            if (deg != 0) {
                Matrix m = new Matrix();
                m.postRotate(deg);
                b = Bitmap.createBitmap(b, 0, 0, b.getWidth(), b.getHeight(), m, true);
            }
            return b;
        } catch (Throwable t) {
            return null;
        }
    }

    /** Shows the photo fitted to the view with a movable, resizable circle. */
    static final class CropView extends View {
        private final Bitmap bmp;
        private final RectF img = new RectF();
        private float cx = -1, cy, r;
        private float lx, ly;
        private final Paint dim = new Paint(), ring = new Paint(Paint.ANTI_ALIAS_FLAG), clear = new Paint(Paint.ANTI_ALIAS_FLAG), pic = new Paint(Paint.FILTER_BITMAP_FLAG);
        private final ScaleGestureDetector sg;

        CropView(Context c, Bitmap b) {
            super(c);
            bmp = b;
            setLayerType(LAYER_TYPE_SOFTWARE, null);
            dim.setColor(0xAA000000);
            ring.setStyle(Paint.Style.STROKE);
            ring.setColor(0xFFFFFFFF);
            ring.setStrokeWidth(Ui.dp(c, 2.5f));
            clear.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            sg = new ScaleGestureDetector(c, new ScaleGestureDetector.SimpleOnScaleGestureListener() {
                @Override public boolean onScale(ScaleGestureDetector d) {
                    zoom(d.getScaleFactor());
                    return true;
                }
            });
            setContentDescription("crop");
        }

        @Override protected void onSizeChanged(int w, int h, int ow, int oh) {
            float s = Math.min(w / (float) bmp.getWidth(), h / (float) bmp.getHeight());
            float iw = bmp.getWidth() * s, ih = bmp.getHeight() * s;
            img.set((w - iw) / 2, (h - ih) / 2, (w + iw) / 2, (h + ih) / 2);
            if (cx < 0) {
                cx = img.centerX();
                cy = img.centerY();
                r = Math.min(img.width(), img.height()) * 0.36f;
            }
            clamp();
        }

        void zoom(float f) {
            r *= f;
            clamp();
            invalidate();
        }

        private void clamp() {
            float max = Math.min(img.width(), img.height()) / 2f, min = Math.min(Ui.dp(getContext(), 28), max);
            r = Math.max(min, Math.min(max, r));
            cx = Math.max(img.left + r, Math.min(img.right - r, cx));
            cy = Math.max(img.top + r, Math.min(img.bottom - r, cy));
        }

        @Override public boolean onTouchEvent(MotionEvent e) {
            sg.onTouchEvent(e);
            switch (e.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    lx = e.getX();
                    ly = e.getY();
                    // tap outside the circle jumps it there
                    float dx = e.getX() - cx, dy = e.getY() - cy;
                    if (dx * dx + dy * dy > r * r) {
                        cx = e.getX();
                        cy = e.getY();
                        clamp();
                        invalidate();
                    }
                    return true;
                case MotionEvent.ACTION_MOVE:
                    if (!sg.isInProgress() && e.getPointerCount() == 1) {
                        cx += e.getX() - lx;
                        cy += e.getY() - ly;
                        clamp();
                        invalidate();
                    }
                    lx = e.getX();
                    ly = e.getY();
                    return true;
                case MotionEvent.ACTION_POINTER_UP:
                    int keep = e.getActionIndex() == 0 ? 1 : 0;
                    lx = e.getX(keep);
                    ly = e.getY(keep);
                    return true;
            }
            return true;
        }

        @Override protected void onDraw(Canvas c) {
            c.drawBitmap(bmp, null, img, pic);
            int sc = c.saveLayer(0, 0, getWidth(), getHeight(), null);
            c.drawRect(img, dim);
            c.drawCircle(cx, cy, r, clear);
            c.restoreToCount(sc);
            c.drawCircle(cx, cy, r, ring);
        }

        /** The circle's content as a round size×size bitmap (transparent corners). */
        Bitmap result(int size) {
            float s = bmp.getWidth() / img.width();
            float sx = (cx - r - img.left) * s, sy = (cy - r - img.top) * s, sd = 2 * r * s;
            Bitmap out = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
            Canvas c = new Canvas(out);
            Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
            Path clip = new Path();
            clip.addCircle(size / 2f, size / 2f, size / 2f, Path.Direction.CW);
            c.drawPath(clip, p);
            p.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            c.drawBitmap(bmp, new android.graphics.Rect((int) sx, (int) sy, (int) (sx + sd), (int) (sy + sd)), new RectF(0, 0, size, size), p);
            return out;
        }
    }
}
