package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.inputmethodservice.InputMethodService;
import android.net.Uri;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;

/**
 * 3.26: Offline Text → Sticker, BigMoji, and Dual-Emoji Mashup (Emoji Kitchen-style) generator.
 * Renders crisp 512×512 PNG stickers using active KlidBoard theme colors and sends via commitContent (API 25+)
 * with automatic Android share sheet fallback for apps without image keyboard support.
 */
public final class StickerPanel extends LinearLayout {
    static final String TAG = "nx_sticker";

    private final InputMethodService ims;
    private final Palette pal;
    private final NxLook.Theme theme;
    private int styleIdx;
    private ImageView preview;
    private EditText input;

    static void toggle(InputMethodService ims, FrameLayout frame, NxLook.Theme t) {
        if (ims == null || frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) { frame.removeView(old); return; }
        Modern.closePanels("sticker");
        StickerPanel p = new StickerPanel(ims, t);
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(p);
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    int dp(float v) { return Ui.dp(getContext(), v); }

    private StickerPanel(InputMethodService ims, NxLook.Theme t) {
        super(ims);
        this.ims = ims;
        this.theme = t == null ? NxLook.theme(ims) : t;
        this.pal = Palette.ofNx(this.theme);
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface | 0xFF000000);
        setClickable(true);
        setPadding(dp(10), dp(6), dp(10), dp(8));

        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView x = new ImageView(ims);
        x.setImageDrawable(Ui.tinted(ims, "km_ic_close", pal.onSurface));
        x.setPadding(dp(6), dp(6), dp(6), dp(6));
        x.setBackground(pal.clear(ims, 16));
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) { closeIfOpen(); }
        });
        TextView title = Ui.text(ims, Lang.t("استیکرساز · BigMoji · ترکیب ایموجی"), 13.5f, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        head.addView(x, new LayoutParams(dp(34), dp(34)));
        head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        addView(head);

        LinearLayout body = new LinearLayout(ims);
        body.setGravity(Gravity.CENTER_VERTICAL);
        body.setPadding(0, dp(6), 0, dp(6));

        preview = new ImageView(ims);
        preview.setScaleType(ImageView.ScaleType.FIT_CENTER);
        preview.setBackground(Ui.round(pal.surfaceVariant, dp(14)));
        body.addView(preview, new LayoutParams(dp(108), dp(108)));

        LinearLayout right = new LinearLayout(ims);
        right.setOrientation(VERTICAL);
        right.setPadding(dp(10), 0, 0, 0);
        input = new EditText(ims);
        input.setHint(Lang.t("متن یا دو ایموجی (مثلاً ❤️🔥)…"));
        input.setText("سلام!");
        input.setTextSize(14);
        input.setTextColor(pal.onSurface);
        input.setHintTextColor(pal.onSurfaceVariant);
        input.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        input.setPadding(dp(10), dp(7), dp(10), dp(7));
        input.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) { refresh(); }
        });
        right.addView(input, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout styles = new LinearLayout(ims);
        styles.setPadding(0, dp(6), 0, dp(6));
        String[] sNames = {Lang.t("تم"), Lang.t("نئون"), Lang.t("شیشه‌ای"), Lang.t("شفاف")};
        for (int i = 0; i < sNames.length; i++) {
            final int fi = i;
            TextView tv = Ui.text(ims, sNames[i], 11.5f, pal.onSurface, true);
            tv.setPadding(dp(8), dp(5), dp(8), dp(5));
            tv.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(9)), pal.ripple));
            tv.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    styleIdx = fi;
                    refresh();
                }
            });
            LayoutParams slp = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            slp.setMargins(dp(2), 0, dp(2), 0);
            styles.addView(tv, slp);
        }
        right.addView(styles);

        // Quick mashup presets
        LinearLayout quick = new LinearLayout(ims);
        for (final String q : new String[]{"😂🔥", "❤️🌹", "🥺✨", "😎👑"}) {
            TextView qt = Ui.text(ims, q, 14, pal.onSurface, false);
            qt.setGravity(Gravity.CENTER);
            qt.setPadding(dp(4), dp(3), dp(4), dp(3));
            qt.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(8)), pal.ripple));
            qt.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) { input.setText(q); }
            });
            LayoutParams qlp = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            qlp.setMargins(dp(2), 0, dp(2), 0);
            quick.addView(qt, qlp);
        }
        right.addView(quick);

        body.addView(right, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        addView(body, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        TextView send = Ui.text(ims, Lang.t("ارسال استیکر"), 14, pal.onPrimary, true);
        send.setGravity(Gravity.CENTER);
        send.setPadding(dp(14), dp(10), dp(14), dp(10));
        send.setBackground(Ui.ripple(Ui.round(pal.primary, dp(14)), pal.ripple));
        send.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                sendSticker();
            }
        });
        addView(send, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        refresh();
    }

    private void refresh() {
        preview.setImageBitmap(render(getContext(), input.getText().toString(), theme, styleIdx, 256));
    }

    private void sendSticker() {
        try {
            Bitmap bm = render(getContext(), input.getText().toString(), theme, styleIdx, 512);
            File f = new File(ShareProvider.dir(getContext()), "sticker_" + (System.currentTimeMillis() % 100000) + ".png");
            FileOutputStream fos = new FileOutputStream(f);
            bm.compress(Bitmap.CompressFormat.PNG, 95, fos);
            fos.close();
            boolean ok = ClipMedia.commitFile(getContext(), ims.getCurrentInputConnection(), ims.getCurrentInputEditorInfo(), f, "image/png", "KlidBoard Sticker");
            if (ok) {
                closeIfOpen();
                return;
            }
            // Graceful fallback: open share sheet for apps without commitContent image support
            Uri u = ShareProvider.uri(getContext(), f);
            Intent si = new Intent(Intent.ACTION_SEND);
            si.setType("image/png");
            si.putExtra(Intent.EXTRA_STREAM, u);
            si.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_GRANT_READ_URI_PERMISSION);
            getContext().startActivity(Intent.createChooser(si, Lang.t("ارسال استیکر")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            closeIfOpen();
        } catch (Throwable t) {
            Toast.makeText(getContext(), Lang.t("خطا در ساخت استیکر"), Toast.LENGTH_SHORT).show();
        }
    }

    static Bitmap render(Context c, String text, NxLook.Theme t, int style, int size) {
        String s = text == null || text.trim().isEmpty() ? "✨" : text.trim();
        Bitmap bm = Bitmap.createBitmap(size, size, Bitmap.Config.ARGB_8888);
        Canvas cv = new Canvas(bm);
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        RectF r = new RectF(size * 0.06f, size * 0.06f, size * 0.94f, size * 0.94f);
        if (style == 0) {
            int c1 = t.accent | 0xFF000000;
            int c2 = Contrast.mix(c1, t.bg | 0xFF000000, 0.55f);
            p.setShader(new LinearGradient(0, 0, size, size, c1, c2, Shader.TileMode.CLAMP));
            cv.drawRoundRect(r, size * 0.22f, size * 0.22f, p);
        } else if (style == 1) {
            p.setShader(new LinearGradient(0, 0, size, size, 0xFFFF0080, 0xFF7928CA, Shader.TileMode.CLAMP));
            cv.drawRoundRect(r, size * 0.24f, size * 0.24f, p);
        } else if (style == 2) {
            p.setColor(0xDD1F2937);
            cv.drawRoundRect(r, size * 0.22f, size * 0.22f, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(size * 0.025f);
            p.setColor(0x99FFFFFF);
            cv.drawRoundRect(r, size * 0.22f, size * 0.22f, p);
        }
        p.setShader(null);
        p.setStyle(Paint.Style.FILL);

        // BigMoji / Dual-Emoji Mashup detection (short non-letter sequences)
        boolean emojiOnly = s.codePointCount(0, s.length()) <= 3 && !s.matches(".*[A-Za-zا-ی۰-۹0-9].*");
        TextPaint tp = new TextPaint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
        tp.setColor(style == 3 ? (t.text | 0xFF000000) : 0xFFFFFFFF);
        try {
            Typeface tf = NxLook.font(c, t.font);
            if (tf != null) tp.setTypeface(tf);
        } catch (Throwable ignored) {}
        tp.setFakeBoldText(true);
        tp.setShadowLayer(size * 0.025f, 0, size * 0.015f, 0x55000000);

        if (emojiOnly) {
            int cpCount = s.codePointCount(0, s.length());
            if (cpCount == 2) {
                int splitIdx = s.offsetByCodePoints(0, 1);
                String e1 = s.substring(0, splitIdx), e2 = s.substring(splitIdx);
                tp.setTextAlign(Paint.Align.CENTER);
                tp.setTextSize(size * 0.44f);
                cv.drawText(e1, size * 0.36f, size * 0.56f, tp);
                tp.setTextSize(size * 0.36f);
                cv.drawText(e2, size * 0.67f, size * 0.72f, tp);
            } else {
                tp.setTextAlign(Paint.Align.CENTER);
                tp.setTextSize(size * 0.56f);
                cv.drawText(s, size * 0.5f, size * 0.66f, tp);
            }
            return bm;
        }
        float ts = s.length() <= 6 ? size * 0.22f : s.length() <= 14 ? size * 0.15f : size * 0.11f;
        tp.setTextSize(ts);
        int maxW = (int) (size * 0.76f);
        StaticLayout sl = new StaticLayout(s, tp, maxW, Layout.Alignment.ALIGN_CENTER, 1.1f, 0f, false);
        cv.save();
        cv.translate((size - maxW) / 2f, (size - sl.getHeight()) / 2f);
        sl.draw(cv);
        cv.restore();
        return bm;
    }
}
