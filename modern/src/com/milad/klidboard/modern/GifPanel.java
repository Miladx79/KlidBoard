package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.inputmethodservice.InputMethodService;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * 3.26: 100% offline Local GIF & Sticker Vault (inspired by CleverKeys' no-internet GIF panel).
 * Scans filesDir/gifs/ (users drop or import .gif/.webp/.png packs), indexes tags/filenames for instant search,
 * and sends items via commitContent (API 25+).
 */
public final class GifPanel extends LinearLayout {
    static final String TAG = "nx_gif";
    private static final String PREF_TAGS = "nx_gif_tags";

    private final InputMethodService ims;
    private final Palette pal;
    private final LinearLayout grid;
    private String query = "";

    public static File dir(Context c) {
        File d = new File(c.getFilesDir(), "gifs");
        if (!d.exists()) d.mkdirs();
        return d;
    }

    static void toggle(InputMethodService ims, FrameLayout frame, NxLook.Theme t) {
        if (ims == null || frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) { frame.removeView(old); return; }
        Modern.closePanels("gif");
        GifPanel p = new GifPanel(ims, t);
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

    private GifPanel(InputMethodService ims, NxLook.Theme t) {
        super(ims);
        this.ims = ims;
        this.pal = Palette.ofNx(t == null ? NxLook.theme(ims) : t);
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface | 0xFF000000);
        setClickable(true);
        setPadding(dp(8), dp(6), dp(8), dp(8));

        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView x = new ImageView(ims);
        x.setImageDrawable(Ui.tinted(ims, "km_ic_close", pal.onSurface));
        x.setPadding(dp(6), dp(6), dp(6), dp(6));
        x.setBackground(pal.clear(ims, 16));
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) { closeIfOpen(); }
        });
        EditText search = new EditText(ims);
        search.setHint(Lang.t("جستجو در گیف و استیکرهای آفلاین…"));
        search.setTextSize(12.5f);
        search.setTextColor(pal.onSurface);
        search.setHintTextColor(pal.onSurfaceVariant);
        search.setSingleLine(true);
        search.setPadding(dp(10), dp(4), dp(10), dp(4));
        search.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                query = s == null ? "" : s.toString().trim().toLowerCase(Locale.ROOT);
                fill();
            }
        });
        head.addView(x, new LayoutParams(dp(34), dp(34)));
        LayoutParams slp = new LayoutParams(0, dp(34), 1f);
        slp.leftMargin = dp(6);
        head.addView(search, slp);
        addView(head);

        ScrollView sv = new ScrollView(ims);
        grid = new LinearLayout(ims);
        grid.setOrientation(VERTICAL);
        sv.addView(grid, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        fill();
    }

    private void fill() {
        grid.removeAllViews();
        File d = dir(getContext());
        File[] files = d.listFiles();
        List<File> hits = new ArrayList<File>();
        JSONObject tags;
        try {
            tags = new JSONObject(NxLook.sp(getContext()).getString(PREF_TAGS, "{}"));
        } catch (Throwable t) {
            tags = new JSONObject();
        }
        if (files != null) {
            for (File f : files) {
                String n = f.getName().toLowerCase(Locale.US);
                if (!n.endsWith(".gif") && !n.endsWith(".webp") && !n.endsWith(".png") && !n.endsWith(".jpg")) continue;
                String hay = (n + " " + tags.optString(f.getName(), "")).toLowerCase(Locale.ROOT);
                if (query.isEmpty() || hay.contains(query)) hits.add(f);
            }
        }
        if (hits.isEmpty()) {
            LinearLayout empty = new LinearLayout(getContext());
            empty.setOrientation(VERTICAL);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(dp(16), dp(22), dp(16), dp(16));
            TextView tv = Ui.text(getContext(), Lang.t("هنوز فایل GIF یا استیکری در پوشه آفلاین قرار نداده‌ای.\nمی‌توانی با استیکرساز همین‌جا استیکر بسازی!"), 12.5f, pal.onSurfaceVariant, false);
            tv.setGravity(Gravity.CENTER);
            TextView mk = Ui.text(getContext(), Lang.t("باز کردن استیکرساز"), 13, pal.onPrimary, true);
            mk.setPadding(dp(16), dp(9), dp(16), dp(9));
            mk.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
            mk.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
                    closeIfOpen();
                    StickerPanel.toggle(ims, frame, NxLook.theme(getContext()));
                }
            });
            empty.addView(tv);
            LayoutParams mlp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            mlp.topMargin = dp(10);
            empty.addView(mk, mlp);
            grid.addView(empty);
            return;
        }
        LinearLayout row = null;
        for (int i = 0; i < hits.size(); i++) {
            final File f = hits.get(i);
            if (i % 4 == 0) {
                row = new LinearLayout(getContext());
                grid.addView(row);
            }
            ImageView iv = new ImageView(getContext());
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
            iv.setClipToOutline(true);
            try {
                Bitmap bm = BitmapFactory.decodeFile(f.getPath());
                if (bm != null) iv.setImageBitmap(bm);
            } catch (Throwable ignored) {}
            iv.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    String n = f.getName().toLowerCase(Locale.US);
                    String mime = n.endsWith(".gif") ? "image/gif" : n.endsWith(".webp") ? "image/webp" : n.endsWith(".jpg") ? "image/jpeg" : "image/png";
                    File staged = new File(ShareProvider.dir(getContext()), "gif_" + f.getName());
                    try {
                        java.io.FileInputStream in = new java.io.FileInputStream(f);
                        java.io.FileOutputStream out = new java.io.FileOutputStream(staged);
                        byte[] buf = new byte[16384];
                        int r;
                        while ((r = in.read(buf)) > 0) out.write(buf, 0, r);
                        in.close();
                        out.close();
                        boolean ok = ClipMedia.commitFile(getContext(), ims.getCurrentInputConnection(), ims.getCurrentInputEditorInfo(), staged, mime, f.getName());
                        if (ok) closeIfOpen();
                        else Toast.makeText(getContext(), Lang.t("این برنامه از GIF/استیکر پشتیبانی نمی‌کند"), Toast.LENGTH_SHORT).show();
                    } catch (Throwable t) {
                        Toast.makeText(getContext(), Lang.t("خطا در ارسال فایل"), Toast.LENGTH_SHORT).show();
                    }
                }
            });
            LayoutParams lp = new LayoutParams(0, dp(68), 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            row.addView(iv, lp);
        }
    }
}
