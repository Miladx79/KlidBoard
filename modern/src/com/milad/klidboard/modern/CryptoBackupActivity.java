package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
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
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.Map;

import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * 3.26: AES-256-GCM Encrypted Backup & Restore (PBKDF2WithHmacSHA256) — inspired by CleverKeys & wmkeyboard.
 * Pure Java / Android API 21+, zero external crypto dependencies.
 */
public class CryptoBackupActivity extends Activity {
    private static final int PBKDF_ITER = 60000;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private static SecretKeySpec derive(String pass, byte[] salt) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(pass.toCharArray(), salt, PBKDF_ITER, 256);
        byte[] key = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        return new SecretKeySpec(key, "AES");
    }

    public static String encryptBackup(Context c, String pass) throws Exception {
        JSONObject root = new JSONObject();
        root.put("format", "klidbackup");
        root.put("version", 1);
        JSONObject prefs = new JSONObject();
        SharedPreferences sp = NxLook.sp(c);
        for (Map.Entry<String, ?> e : sp.getAll().entrySet()) {
            Object v = e.getValue();
            if (v instanceof Boolean || v instanceof Integer || v instanceof Long || v instanceof String) {
                prefs.put(e.getKey(), v);
            }
        }
        root.put("prefs", prefs);
        byte[] plain = root.toString().getBytes(StandardCharsets.UTF_8);
        if (pass == null || pass.isEmpty()) return root.toString();

        byte[] salt = new byte[16];
        byte[] iv = new byte[12];
        SecureRandom rng = new SecureRandom();
        rng.nextBytes(salt);
        rng.nextBytes(iv);
        Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
        ci.init(Cipher.ENCRYPT_MODE, derive(pass, salt), new GCMParameterSpec(128, iv));
        byte[] enc = ci.doFinal(plain);
        JSONObject wrap = new JSONObject();
        wrap.put("enc", "aes-256-gcm");
        wrap.put("salt", Base64.encodeToString(salt, Base64.NO_WRAP));
        wrap.put("iv", Base64.encodeToString(iv, Base64.NO_WRAP));
        wrap.put("data", Base64.encodeToString(enc, Base64.NO_WRAP));
        return wrap.toString();
    }

    public static boolean restoreBackup(Context c, String raw, String pass) throws Exception {
        JSONObject obj = new JSONObject(raw.trim());
        JSONObject root;
        if (obj.has("enc")) {
            if (pass == null || pass.isEmpty()) throw new IllegalArgumentException("pass required");
            byte[] salt = Base64.decode(obj.getString("salt"), Base64.NO_WRAP);
            byte[] iv = Base64.decode(obj.getString("iv"), Base64.NO_WRAP);
            byte[] enc = Base64.decode(obj.getString("data"), Base64.NO_WRAP);
            Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
            ci.init(Cipher.DECRYPT_MODE, derive(pass, salt), new GCMParameterSpec(128, iv));
            String dec = new String(ci.doFinal(enc), StandardCharsets.UTF_8);
            root = new JSONObject(dec);
        } else {
            root = obj;
        }
        if (!"klidbackup".equals(root.optString("format"))) return false;
        JSONObject prefs = root.optJSONObject("prefs");
        if (prefs == null) return false;
        SharedPreferences.Editor ed = NxLook.sp(c).edit();
        Iterator<String> it = prefs.keys();
        while (it.hasNext()) {
            String k = it.next();
            Object v = prefs.get(k);
            if (v instanceof Boolean) ed.putBoolean(k, (Boolean) v);
            else if (v instanceof Integer) ed.putInt(k, (Integer) v);
            else if (v instanceof Long) ed.putLong(k, (Long) v);
            else if (v instanceof String) ed.putString(k, (String) v);
        }
        ed.putBoolean("nx_dirty", true).apply();
        return true;
    }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("پشتیبان رمزگذاری‌شده"), true, "km_s_lock", Ios.TEAL);

        LinearLayout sec = Ios.section(col, Lang.t("تنظیم رمز پشتیبان (AES-256-GCM)"),
                Lang.t("اگر رمز بگذاری، فایل پشتیبان با رمزنگاری قوی محافظت می‌شود. رمز را فراموش نکن!"));
        final EditText passEd = new EditText(this);
        passEd.setHint(Lang.t("رمز عبور (اختیاری)…"));
        passEd.setTextSize(13.5f);
        passEd.setTextColor(pal.onSurface);
        passEd.setHintTextColor(pal.onSurfaceVariant);
        passEd.setPadding(dp(12), dp(8), dp(12), dp(8));
        passEd.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(dp(14), dp(8), dp(14), dp(8));
        sec.addView(passEd, lp);

        TextView expBtn = Ui.text(this, Lang.t("ساخت و اشتراک فایل پشتیبان"), 13.5f, pal.onPrimary, true);
        expBtn.setGravity(Gravity.CENTER);
        expBtn.setPadding(dp(14), dp(10), dp(14), dp(10));
        expBtn.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        expBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    String data = encryptBackup(CryptoBackupActivity.this, passEd.getText().toString());
                    File f = new File(ShareProvider.dir(CryptoBackupActivity.this), "klidboard_backup.kbbackup.json");
                    FileOutputStream fos = new FileOutputStream(f);
                    fos.write(data.getBytes(StandardCharsets.UTF_8));
                    fos.close();
                    Uri u = ShareProvider.uri(CryptoBackupActivity.this, f);
                    Intent si = new Intent(Intent.ACTION_SEND);
                    si.setType("application/json");
                    si.putExtra(Intent.EXTRA_STREAM, u);
                    si.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                    startActivity(Intent.createChooser(si, Lang.t("ذخیره پشتیبان")));
                } catch (Throwable t) {
                    Toast.makeText(CryptoBackupActivity.this, Lang.t("خطا در ساخت پشتیبان"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        sec.addView(expBtn, lp);

        LinearLayout imp = Ios.section(col, Lang.t("بازیابی پشتیبان"), Lang.t("محتوای فایل پشتیبان را اینجا بچسبان و با همان رمز بازیابی کن."));
        final EditText rawEd = new EditText(this);
        rawEd.setHint("{ ... }");
        rawEd.setMinLines(4);
        rawEd.setTextSize(12);
        rawEd.setTextColor(pal.onSurface);
        rawEd.setHintTextColor(pal.onSurfaceVariant);
        rawEd.setPadding(dp(12), dp(8), dp(12), dp(8));
        rawEd.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        imp.addView(rawEd, lp);

        TextView pasteBtn = Ui.text(this, Lang.t("چسباندن از کلیپ‌بورد"), 12.5f, pal.onSurface, true);
        pasteBtn.setGravity(Gravity.CENTER);
        pasteBtn.setPadding(dp(10), dp(7), dp(10), dp(7));
        pasteBtn.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(10)), pal.ripple));
        pasteBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                ClipboardManager cm = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                if (cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0) {
                    CharSequence t = cm.getPrimaryClip().getItemAt(0).coerceToText(CryptoBackupActivity.this);
                    if (t != null) rawEd.setText(t.toString());
                }
            }
        });
        imp.addView(pasteBtn, lp);

        TextView restBtn = Ui.text(this, Lang.t("بازیابی تنظیمات"), 13.5f, pal.onPrimary, true);
        restBtn.setGravity(Gravity.CENTER);
        restBtn.setPadding(dp(14), dp(10), dp(14), dp(10));
        restBtn.setBackground(Ui.ripple(Ui.round(Ios.TEAL, dp(12)), pal.ripple));
        restBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    boolean ok = restoreBackup(CryptoBackupActivity.this, rawEd.getText().toString(), passEd.getText().toString());
                    Toast.makeText(CryptoBackupActivity.this, Lang.t(ok ? "بازیابی انجام شد!" : "فایل نامعتبر است"), Toast.LENGTH_SHORT).show();
                } catch (Throwable t) {
                    Toast.makeText(CryptoBackupActivity.this, Lang.t("رمز اشتباه است یا فایل خراب شده"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        imp.addView(restBtn, lp);
    }
}
