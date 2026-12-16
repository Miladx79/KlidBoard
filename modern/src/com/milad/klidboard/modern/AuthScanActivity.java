package com.milad.klidboard.modern;

import android.Manifest;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Gravity;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/**
 * 3.17: «اسکن کد QR» – a camera viewfinder like Google Authenticator's, plus «از گالری» for a screenshot.
 * Reads otpauth:// codes and Google Authenticator's transfer codes (keeps scanning until every part of a
 * multi-code transfer is in). Returns EXTRA_CODES (the raw texts) to the caller.
 */
public class AuthScanActivity extends Activity implements SurfaceHolder.Callback, Camera.PreviewCallback {
    public static final String EXTRA_CODES = "codes";
    private static final int REQ_CAM = 41, REQ_IMG = 42;

    private SurfaceView surface;
    private Camera cam;
    private int pw, ph;
    private HandlerThread worker;
    private Handler bg;
    private volatile boolean busy, done;
    private TextView status, torchBtn;
    private boolean torch;
    private final ArrayList<String> codes = new ArrayList<String>();
    private final HashSet<Integer> migParts = new HashSet<Integer>();
    private int migTotal;
    private Viewfinder finder;

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        try {
            if (getActionBar() != null) getActionBar().hide();
        } catch (Throwable ignored) {
        }
        if (AppLock.shield(this)) getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
        getWindow().setStatusBarColor(Color.BLACK);
        getWindow().setNavigationBarColor(Color.BLACK);
        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(Color.BLACK);
        surface = new SurfaceView(this);
        root.addView(surface, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        finder = new Viewfinder(this);
        root.addView(finder, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        // top bar: close · title · torch
        LinearLayout top = new LinearLayout(this);
        top.setGravity(Gravity.CENTER_VERTICAL);
        top.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        top.setPadding(dp(12), dp(14), dp(12), dp(8));
        ImageView close = new ImageView(this);
        close.setImageDrawable(Ui.tinted(this, "km_ic_close", Color.WHITE));
        close.setScaleType(ImageView.ScaleType.CENTER);
        close.setBackground(Ui.ripple(Ui.oval(0x55000000), 0x33FFFFFF));
        close.setTag("auth_scan_close");
        close.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                finishWith();
            }
        });
        top.addView(close, new LinearLayout.LayoutParams(dp(46), dp(46)));
        TextView title = Ui.text(this, Lang.t("اسکن کد QR"), 18, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        top.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        torchBtn = Ui.text(this, "", 1, Color.WHITE, false);
        torchBtn.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, "km_s_flashlight_on", Color.WHITE), null, null, null);
        torchBtn.setGravity(Gravity.CENTER);
        torchBtn.setPadding(dp(11), 0, dp(11), 0);
        torchBtn.setBackground(Ui.ripple(Ui.oval(0x55000000), 0x33FFFFFF));
        torchBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                setTorch(!torch);
            }
        });
        top.addView(torchBtn, new LinearLayout.LayoutParams(dp(46), dp(46)));
        root.addView(top, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.TOP));

        // bottom: hint + status + gallery
        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.VERTICAL);
        bottom.setGravity(Gravity.CENTER_HORIZONTAL);
        bottom.setPadding(dp(24), dp(10), dp(24), dp(34));
        TextView hint = Ui.text(this, Lang.t("کد QR رو داخل کادر بگیر. کدهای «انتقال حساب» گوگل اتنتیکیتور هم خونده می‌شن."), 14, 0xE6FFFFFF, false);
        hint.setGravity(Gravity.CENTER);
        bottom.addView(hint);
        status = Ui.text(this, "", 14, 0xFFFFE08A, true);
        status.setGravity(Gravity.CENTER);
        status.setPadding(0, dp(8), 0, dp(4));
        status.setTag("auth_scan_status");
        bottom.addView(status);
        TextView gal = Ui.text(this, Lang.t("انتخاب عکس از گالری"), 15, Color.WHITE, true);
        gal.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, "km_s_image", Color.WHITE), null, null, null);
        gal.setCompoundDrawablePadding(dp(8));
        gal.setGravity(Gravity.CENTER);
        gal.setPadding(dp(22), dp(12), dp(22), dp(12));
        gal.setBackground(Ui.ripple(Ui.round(0x33FFFFFF, dp(26)), 0x44FFFFFF));
        gal.setTag("auth_scan_gallery");
        gal.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickImage();
            }
        });
        LinearLayout.LayoutParams glp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        glp.topMargin = dp(10);
        bottom.addView(gal, glp);
        root.addView(bottom, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.BOTTOM));
        setContentView(root);
        Lang.apply(root);

        worker = new HandlerThread("qr");
        worker.start();
        bg = new Handler(worker.getLooper());
        surface.getHolder().addCallback(this);
        if (getIntent().getBooleanExtra("gallery", false)) pickImage();
    }

    @Override protected void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT >= 23 && checkSelfPermission(Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            if (!asked) {
                asked = true;
                requestPermissions(new String[]{Manifest.permission.CAMERA}, REQ_CAM);
            } else noCamera();
            return;
        }
        if (surface.getHolder().getSurface().isValid()) openCamera(surface.getHolder());
    }

    private boolean asked;

    @Override public void onRequestPermissionsResult(int req, String[] p, int[] r) {
        if (req != REQ_CAM) return;
        if (r.length > 0 && r[0] == PackageManager.PERMISSION_GRANTED) {
            if (surface.getHolder().getSurface().isValid()) openCamera(surface.getHolder());
        } else noCamera();
    }

    private void noCamera() {
        status.setText(Lang.t("دسترسی دوربین داده نشد؛ می‌تونی عکس کد رو از گالری انتخاب کنی."));
    }

    @Override protected void onPause() {
        super.onPause();
        closeCamera();
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        try {
            worker.quit();
        } catch (Throwable ignored) {
        }
    }

    @Override public void onBackPressed() {
        finishWith();
    }

    // ------------------------------------------------------------------ camera

    @Override public void surfaceCreated(SurfaceHolder h) {
        if (Build.VERSION.SDK_INT < 23 || checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) openCamera(h);
    }

    @Override public void surfaceChanged(SurfaceHolder h, int f, int w, int hh) {}

    @Override public void surfaceDestroyed(SurfaceHolder h) {
        closeCamera();
    }

    private void openCamera(SurfaceHolder h) {
        if (cam != null) return;
        try {
            int id = 0;
            Camera.CameraInfo info = new Camera.CameraInfo();
            for (int i = 0; i < Camera.getNumberOfCameras(); i++) {
                Camera.getCameraInfo(i, info);
                if (info.facing == Camera.CameraInfo.CAMERA_FACING_BACK) {
                    id = i;
                    break;
                }
            }
            Camera.getCameraInfo(id, info);
            cam = Camera.open(id);
            Camera.Parameters p = cam.getParameters();
            Camera.Size best = null;
            for (Camera.Size s : p.getSupportedPreviewSizes()) {
                if (best == null || Math.abs(s.width * s.height - 1280 * 720) < Math.abs(best.width * best.height - 1280 * 720)) best = s;
            }
            if (best != null) p.setPreviewSize(best.width, best.height);
            List<String> fm = p.getSupportedFocusModes();
            if (fm != null && fm.contains(Camera.Parameters.FOCUS_MODE_CONTINUOUS_PICTURE)) p.setFocusMode(Camera.Parameters.FOCUS_MODE_CONTINUOUS_PICTURE);
            else if (fm != null && fm.contains(Camera.Parameters.FOCUS_MODE_AUTO)) p.setFocusMode(Camera.Parameters.FOCUS_MODE_AUTO);
            cam.setParameters(p);
            Camera.Size ps = cam.getParameters().getPreviewSize();
            pw = ps.width;
            ph = ps.height;
            int rot = getWindowManager().getDefaultDisplay().getRotation();
            int deg = rot == Surface.ROTATION_90 ? 90 : rot == Surface.ROTATION_180 ? 180 : rot == Surface.ROTATION_270 ? 270 : 0;
            cam.setDisplayOrientation((info.orientation - deg + 360) % 360);
            cam.setPreviewDisplay(h);
            cam.setPreviewCallback(this);
            cam.startPreview();
            torchBtn.setVisibility(getPackageManager().hasSystemFeature(PackageManager.FEATURE_CAMERA_FLASH) ? View.VISIBLE : View.INVISIBLE);
        } catch (Throwable t) {
            closeCamera();
            status.setText(Lang.t("دوربین باز نشد؛ از گالری انتخاب کن."));
        }
    }

    private void closeCamera() {
        if (cam == null) return;
        try {
            cam.setPreviewCallback(null);
            cam.stopPreview();
            cam.release();
        } catch (Throwable ignored) {
        }
        cam = null;
        torch = false;
    }

    private void setTorch(boolean on) {
        if (cam == null) return;
        try {
            Camera.Parameters p = cam.getParameters();
            p.setFlashMode(on ? Camera.Parameters.FLASH_MODE_TORCH : Camera.Parameters.FLASH_MODE_OFF);
            cam.setParameters(p);
            torch = on;
            torchBtn.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, on ? "km_s_flashlight_off" : "km_s_flashlight_on", Color.WHITE), null, null, null);
        } catch (Throwable ignored) {
        }
    }

    @Override public void onPreviewFrame(final byte[] data, Camera c) {
        if (busy || done || data == null) return;
        busy = true;
        final int w = pw, h = ph;
        bg.post(new Runnable() {
            @Override public void run() {
                final String s = QrDecode.decodeYuv(data, w, h);
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (s != null) found(s);
                        busy = false;
                    }
                });
            }
        });
    }

    // ------------------------------------------------------------------ gallery

    private void pickImage() {
        AppLock.keepOpenForPicker();
        try {
            Intent i = new Intent(Intent.ACTION_GET_CONTENT).setType("image/*").addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(i, Lang.t("عکس کد QR رو انتخاب کن")), REQ_IMG);
        } catch (Throwable t) {
            try {
                startActivityForResult(new Intent(Intent.ACTION_PICK).setType("image/*"), REQ_IMG);
            } catch (Throwable ignored) {
            }
        }
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != REQ_IMG || res != RESULT_OK || data == null || data.getData() == null) return;
        final Uri u = data.getData();
        status.setText(Lang.t("در حال خواندن عکس…"));
        bg.post(new Runnable() {
            @Override public void run() {
                String s = null;
                try {
                    BitmapFactory.Options o = new BitmapFactory.Options();
                    o.inJustDecodeBounds = true;
                    BitmapFactory.decodeStream(getContentResolver().openInputStream(u), null, o);
                    int sample = 1;
                    while (Math.max(o.outWidth, o.outHeight) / sample > 3000) sample *= 2;
                    BitmapFactory.Options o2 = new BitmapFactory.Options();
                    o2.inSampleSize = sample;
                    Bitmap bmp = BitmapFactory.decodeStream(getContentResolver().openInputStream(u), null, o2);
                    s = QrDecode.decode(bmp);
                } catch (Throwable ignored) {
                }
                final String fs = s;
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (fs != null) found(fs);
                        else status.setText(Lang.t("توی این عکس کد QR پیدا نشد."));
                    }
                });
            }
        });
    }

    /** Test hook: decode a file (CI pushes a QR image). */
    void decodeFile(String path) {
        Bitmap b = BitmapFactory.decodeFile(path);
        String s = QrDecode.decode(b);
        android.util.Log.i("KBTEST", "authscan file " + (s != null));
        if (s != null) found(s);
    }

    // ------------------------------------------------------------------ results

    private void found(String s) {
        if (done) return;
        String t = s.trim();
        if (AuthMigration.isMigration(t)) {
            AuthMigration.Batch b = AuthMigration.decode(t);
            if (b == null || b.accounts.isEmpty()) {
                status.setText(Lang.t("این کد انتقال خونده نشد."));
                return;
            }
            if (migParts.contains(b.index)) return;
            migParts.add(b.index);
            migTotal = b.size;
            codes.add(t);
            finder.flash();
            vibrate();
            if (migParts.size() < migTotal) {
                status.setText(Lang.f("کد %s از %s اسکن شد؛ کد بعدی رو نشون بده", fa(migParts.size()), fa(migTotal)));
                return;
            }
            finishWith();
            return;
        }
        if (Totp.parse(t) == null || !t.regionMatches(true, 0, "otpauth://", 0, 10)) {
            status.setText(Lang.t("این کد QR مال احراز هویت دومرحله‌ای نیست."));
            return;
        }
        codes.add(t);
        finder.flash();
        vibrate();
        finishWith();
    }

    private String fa(int n) {
        return Lang.en() ? String.valueOf(n) : Tools.faDigits(String.valueOf(n));
    }

    private void vibrate() {
        try {
            surface.performHapticFeedback(android.view.HapticFeedbackConstants.CONFIRM);
        } catch (Throwable ignored) {
        }
    }

    private void finishWith() {
        done = true;
        if (!codes.isEmpty()) setResult(RESULT_OK, new Intent().putStringArrayListExtra(EXTRA_CODES, codes));
        else setResult(RESULT_CANCELED);
        finish();
    }

    // ------------------------------------------------------------------ viewfinder

    /** Dim outside a rounded square, bright corners, a soft moving scan line. */
    static final class Viewfinder extends View {
        final Paint dim = new Paint(), corner = new Paint(Paint.ANTI_ALIAS_FLAG), line = new Paint(Paint.ANTI_ALIAS_FLAG);
        final RectF box = new RectF();
        final Path hole = new Path();
        float scan;
        int flashAlpha;
        final ValueAnimator anim;

        Viewfinder(android.content.Context c) {
            super(c);
            dim.setColor(0x99000000);
            corner.setStyle(Paint.Style.STROKE);
            corner.setStrokeCap(Paint.Cap.ROUND);
            corner.setStrokeWidth(Ui.dp(c, 4));
            corner.setColor(Color.WHITE);
            anim = ValueAnimator.ofFloat(0f, 1f);
            anim.setDuration(2200);
            anim.setRepeatMode(ValueAnimator.REVERSE);
            anim.setRepeatCount(ValueAnimator.INFINITE);
            anim.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override public void onAnimationUpdate(ValueAnimator a) {
                    scan = (Float) a.getAnimatedValue();
                    if (flashAlpha > 0) flashAlpha = Math.max(0, flashAlpha - 12);
                    invalidate();
                }
            });
        }

        @Override protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            anim.start();
        }

        @Override protected void onDetachedFromWindow() {
            anim.cancel();
            super.onDetachedFromWindow();
        }

        void flash() {
            flashAlpha = 200;
        }

        @Override protected void onDraw(Canvas c) {
            int w = getWidth(), h = getHeight();
            float side = Math.min(w, h) * 0.72f, r = Ui.dp(getContext(), 24);
            box.set((w - side) / 2, (h - side) / 2 - Ui.dp(getContext(), 30), (w + side) / 2, (h + side) / 2 - Ui.dp(getContext(), 30));
            hole.reset();
            hole.setFillType(Path.FillType.EVEN_ODD);
            hole.addRect(0, 0, w, h, Path.Direction.CW);
            hole.addRoundRect(box, r, r, Path.Direction.CW);
            c.drawPath(hole, dim);
            float L = side * 0.16f;
            // corners
            c.drawLine(box.left, box.top + r, box.left, box.top + L, corner);
            c.drawLine(box.left + r, box.top, box.left + L, box.top, corner);
            c.drawArc(new RectF(box.left, box.top, box.left + 2 * r, box.top + 2 * r), 180, 90, false, corner);
            c.drawLine(box.right, box.top + r, box.right, box.top + L, corner);
            c.drawLine(box.right - r, box.top, box.right - L, box.top, corner);
            c.drawArc(new RectF(box.right - 2 * r, box.top, box.right, box.top + 2 * r), 270, 90, false, corner);
            c.drawLine(box.left, box.bottom - r, box.left, box.bottom - L, corner);
            c.drawLine(box.left + r, box.bottom, box.left + L, box.bottom, corner);
            c.drawArc(new RectF(box.left, box.bottom - 2 * r, box.left + 2 * r, box.bottom), 90, 90, false, corner);
            c.drawLine(box.right, box.bottom - r, box.right, box.bottom - L, corner);
            c.drawLine(box.right - r, box.bottom, box.right - L, box.bottom, corner);
            c.drawArc(new RectF(box.right - 2 * r, box.bottom - 2 * r, box.right, box.bottom), 0, 90, false, corner);
            // scan line
            float y = box.top + r + (box.height() - 2 * r) * scan;
            line.setShader(new LinearGradient(box.left, 0, box.right, 0, new int[]{0x0014A39A, 0xFF2EE6D6, 0x0014A39A}, null, Shader.TileMode.CLAMP));
            line.setStrokeWidth(Ui.dp(getContext(), 2.5f));
            c.drawLine(box.left + r, y, box.right - r, y, line);
            if (flashAlpha > 0) {
                Paint f = new Paint(Paint.ANTI_ALIAS_FLAG);
                f.setColor(Color.argb(flashAlpha, 46, 230, 214));
                c.drawRoundRect(box, r, r, f);
            }
        }
    }
}
