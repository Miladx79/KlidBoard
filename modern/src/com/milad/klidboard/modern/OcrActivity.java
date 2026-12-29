package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.InputStream;

/**
 * 3.26: Scan Text (OCR) workflow bridge.
 * Checks for local Tesseract tessdata (fas.traineddata / eng.traineddata), lets users pick or snap an image
 * with high-contrast document preview, bridges cleanly to installed text-recognition apps (e.g. Google Lens),
 * and lets the user paste/edit/insert the scanned text straight back into the active input field!
 */
public class OcrActivity extends Activity {
    private static final int REQ_PICK = 91;
    private static final int REQ_CAM = 92;

    private ImageView preview;
    private EditText resultBox;
    private Uri pickedUri;
    private boolean highContrast = true;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("اسکن متن از تصویر (OCR)"), true, "km_s_document_scanner", Ios.ORANGE);

        File tessDir = new File(getFilesDir(), "tessdata");
        boolean hasFa = new File(tessDir, "fas.traineddata").exists();
        boolean hasEn = new File(tessDir, "eng.traineddata").exists();

        LinearLayout status = Ios.section(col, Lang.t("وضعیت موتور OCR"), null);
        String st = (hasFa ? "✓ fas.traineddata  " : "○ fas.traineddata  ")
                + (hasEn ? "✓ eng.traineddata" : "○ eng.traineddata");
        TextView stv = Ui.text(this, st + "\n" + Lang.t("می‌توانی عکس را با کنتراست بالا آماده کنی و به ابزار تشخیص متن گوشی بفرستی یا مدل Tesseract فارسی را در پوشه tessdata قرار دهی."), 12.5f, pal.onSurfaceVariant, false);
        stv.setPadding(dp(14), dp(10), dp(14), dp(10));
        status.addView(stv);

        LinearLayout act = Ios.section(col, Lang.t("انتخاب یا عکاسی"), null);
        LinearLayout row = new LinearLayout(this);
        row.setPadding(dp(14), dp(10), dp(14), dp(10));
        TextView pick = Ui.text(this, Lang.t("انتخاب از گالری"), 13, pal.onPrimary, true);
        pick.setGravity(Gravity.CENTER);
        pick.setPadding(dp(10), dp(10), dp(10), dp(10));
        pick.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        pick.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    Intent i = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                    startActivityForResult(i, REQ_PICK);
                } catch (Throwable t) {
                    Toast.makeText(OcrActivity.this, Lang.t("گالری در دسترس نیست"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        TextView cam = Ui.text(this, Lang.t("دوربین"), 13, pal.onSurface, true);
        cam.setGravity(Gravity.CENTER);
        cam.setPadding(dp(10), dp(10), dp(10), dp(10));
        cam.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(12)), pal.ripple));
        cam.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    startActivityForResult(new Intent(MediaStore.ACTION_IMAGE_CAPTURE), REQ_CAM);
                } catch (Throwable t) {
                    Toast.makeText(OcrActivity.this, Lang.t("دوربین در دسترس نیست"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(3), 0, dp(3), 0);
        row.addView(pick, lp);
        row.addView(cam, lp);
        act.addView(row);

        preview = new ImageView(this);
        preview.setAdjustViewBounds(true);
        preview.setMaxHeight(dp(220));
        preview.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ilp.setMargins(dp(14), 0, dp(14), dp(8));
        act.addView(preview, ilp);

        TextView sendOcr = Ui.text(this, Lang.t("ارسال به اسکنر متن / Lens"), 13, pal.onSurface, true);
        sendOcr.setGravity(Gravity.CENTER);
        sendOcr.setPadding(dp(12), dp(9), dp(12), dp(9));
        sendOcr.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(12)), pal.ripple));
        sendOcr.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (pickedUri == null) {
                    Toast.makeText(OcrActivity.this, Lang.t("اول یک تصویر انتخاب کن"), Toast.LENGTH_SHORT).show();
                    return;
                }
                Intent si = new Intent(Intent.ACTION_SEND);
                si.setType("image/*");
                si.putExtra(Intent.EXTRA_STREAM, pickedUri);
                si.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(Intent.createChooser(si, Lang.t("اسکن متن تصویر")));
            }
        });
        act.addView(sendOcr, ilp);

        LinearLayout res = Ios.section(col, Lang.t("متن استخراج‌شده / درج در فیلد"), null);
        resultBox = new EditText(this);
        resultBox.setHint(Lang.t("متن اسکن‌شده را اینجا بچسبان یا ویرایش کن…"));
        resultBox.setMinLines(3);
        resultBox.setTextSize(13.5f);
        resultBox.setTextColor(pal.onSurface);
        resultBox.setHintTextColor(pal.onSurfaceVariant);
        resultBox.setPadding(dp(12), dp(8), dp(12), dp(8));
        resultBox.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        res.addView(resultBox, ilp);

        TextView ins = Ui.text(this, Lang.t("کپی و بازگشت به کیبورد"), 13.5f, pal.onPrimary, true);
        ins.setGravity(Gravity.CENTER);
        ins.setPadding(dp(14), dp(10), dp(14), dp(10));
        ins.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        ins.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String txt = resultBox.getText().toString();
                if (!txt.isEmpty()) {
                    android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                    if (cm != null) cm.setPrimaryClip(android.content.ClipData.newPlainText("OCR", txt));
                    Toast.makeText(OcrActivity.this, Lang.t("کپی شد؛ در فیلد مورد نظر بچسبان"), Toast.LENGTH_SHORT).show();
                }
                finish();
            }
        });
        res.addView(ins, ilp);
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (res != RESULT_OK || data == null) return;
        try {
            if (req == REQ_PICK && data.getData() != null) {
                pickedUri = data.getData();
                InputStream in = getContentResolver().openInputStream(pickedUri);
                Bitmap bm = BitmapFactory.decodeStream(in);
                if (in != null) in.close();
                if (bm != null) showPreview(bm);
            } else if (req == REQ_CAM && data.getExtras() != null) {
                Bitmap bm = (Bitmap) data.getExtras().get("data");
                if (bm != null) {
                    File f = new File(ShareProvider.dir(this), "ocr_cam.png");
                    java.io.FileOutputStream fos = new java.io.FileOutputStream(f);
                    bm.compress(Bitmap.CompressFormat.PNG, 95, fos);
                    fos.close();
                    pickedUri = ShareProvider.uri(this, f);
                    showPreview(bm);
                }
            }
        } catch (Throwable ignored) {}
    }

    private void showPreview(Bitmap bm) {
        preview.setImageBitmap(bm);
        if (highContrast) {
            ColorMatrix cm = new ColorMatrix();
            cm.setSaturation(0f);
            float c = 1.45f, t = -40f;
            cm.postConcat(new ColorMatrix(new float[]{
                    c, 0, 0, 0, t,
                    0, c, 0, 0, t,
                    0, 0, c, 0, t,
                    0, 0, 0, 1, 0
            }));
            preview.setColorFilter(new ColorMatrixColorFilter(cm));
        }
    }
}
