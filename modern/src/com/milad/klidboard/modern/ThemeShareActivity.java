package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.StandardCharsets;

/**
 * 3.26: Shareable .klidtheme JSON theme exporter & importer (inspired by FUTO / SonderKey / wmkeyboard).
 */
public class ThemeShareActivity extends Activity {
    private static final String[] KEYS = {
            "nx_theme", "nx_style", "nx_font", "nx_pattern", "nx_c_bg", "nx_c_key", "nx_c_func",
            "nx_c_text", "nx_c_accent", "nx_c_baricon", "nx_h_pct", "nx_gap", "nx_radius"
    };

    private EditText jsonBox;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    public static String exportJson(Context c) {
        SharedPreferences sp = NxLook.sp(c);
        JSONObject o = new JSONObject();
        try {
            o.put("format", "klidtheme");
            o.put("version", 1);
            for (String k : KEYS) {
                Object v = sp.getAll().get(k);
                if (v != null) o.put(k, v);
            }
        } catch (Throwable ignored) {}
        return o.toString();
    }

    public static boolean importJson(Context c, String raw) {
        try {
            JSONObject o = new JSONObject(raw.trim());
            if (!"klidtheme".equals(o.optString("format", "klidtheme"))) return false;
            SharedPreferences.Editor ed = NxLook.sp(c).edit();
            for (String k : KEYS) {
                if (!o.has(k)) continue;
                Object v = o.get(k);
                if (v instanceof Integer) ed.putInt(k, (Integer) v);
                else if (v instanceof Number) ed.putInt(k, ((Number) v).intValue());
                else if (v instanceof Boolean) ed.putBoolean(k, (Boolean) v);
                else ed.putString(k, String.valueOf(v));
            }
            ed.putBoolean("nx_dirty", true).apply();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("اشتراک و ورود تم"), true, "km_s_palette", Ios.PINK);

        LinearLayout ex = Ios.section(col, Lang.t("خروجی تم فعلی (.klidtheme)"), Lang.t("تم، رنگ‌های سفارشی، شکل کلیدها و فونت را به‌صورت فایل یا متن با دیگران به اشتراک بگذار."));
        String cur = exportJson(this);
        TextView preview = Ui.text(this, cur, 11.5f, pal.onSurfaceVariant, false);
        preview.setPadding(dp(12), dp(8), dp(12), dp(8));
        preview.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        plp.setMargins(dp(14), dp(8), dp(14), dp(8));
        ex.addView(preview, plp);

        LinearLayout erow = new LinearLayout(this);
        erow.setPadding(dp(14), 0, dp(14), dp(12));
        TextView copyBtn = Ui.text(this, Lang.t("کپی کد تم"), 13, pal.onSurface, true);
        copyBtn.setGravity(Gravity.CENTER);
        copyBtn.setPadding(dp(12), dp(9), dp(12), dp(9));
        copyBtn.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(12)), pal.ripple));
        copyBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("klidtheme", exportJson(ThemeShareActivity.this)));
                Toast.makeText(ThemeShareActivity.this, Lang.t("کد تم کپی شد"), Toast.LENGTH_SHORT).show();
            }
        });
        TextView shareBtn = Ui.text(this, Lang.t("اشتراک فایل .klidtheme"), 13, pal.onPrimary, true);
        shareBtn.setGravity(Gravity.CENTER);
        shareBtn.setPadding(dp(12), dp(9), dp(12), dp(9));
        shareBtn.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        shareBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    File f = new File(ShareProvider.dir(ThemeShareActivity.this), "theme.klidtheme");
                    FileOutputStream fos = new FileOutputStream(f);
                    fos.write(exportJson(ThemeShareActivity.this).getBytes(StandardCharsets.UTF_8));
                    fos.close();
                    Uri uri = ShareProvider.uri(ThemeShareActivity.this, f);
                    Intent si = new Intent(Intent.ACTION_SEND);
                    si.setType("application/json");
                    si.putExtra(Intent.EXTRA_STREAM, uri);
                    si.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(si, Lang.t("اشتراک تم")));
                } catch (Throwable t) {
                    Toast.makeText(ThemeShareActivity.this, Lang.t("خطا در ساخت فایل تم"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp1.setMargins(dp(3), 0, dp(3), 0);
        erow.addView(copyBtn, lp1);
        erow.addView(shareBtn, lp1);
        ex.addView(erow);

        LinearLayout im = Ios.section(col, Lang.t("ورود تم"), Lang.t("کد JSON یک تم .klidtheme را اینجا بچسبان و اعمال کن."));
        jsonBox = new EditText(this);
        jsonBox.setHint("{\"format\":\"klidtheme\", ...}");
        jsonBox.setTextSize(12);
        jsonBox.setMinLines(4);
        jsonBox.setTextColor(pal.onSurface);
        jsonBox.setHintTextColor(pal.onSurfaceVariant);
        jsonBox.setPadding(dp(12), dp(8), dp(12), dp(8));
        jsonBox.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        im.addView(jsonBox, plp);

        TextView applyBtn = Ui.text(this, Lang.t("اعمال تم"), 13.5f, pal.onPrimary, true);
        applyBtn.setGravity(Gravity.CENTER);
        applyBtn.setPadding(dp(14), dp(10), dp(14), dp(10));
        applyBtn.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        applyBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (importJson(ThemeShareActivity.this, jsonBox.getText().toString())) {
                    Toast.makeText(ThemeShareActivity.this, Lang.t("تم اعمال شد!"), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ThemeShareActivity.this, Lang.t("کد تم نامعتبر است"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        alp.setMargins(dp(14), 0, dp(14), dp(12));
        im.addView(applyBtn, alp);
    }
}
