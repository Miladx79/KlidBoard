package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

/** 3.14: asks for the microphone for voice typing and waits for the answer (the legacy one finished at once). */
public class VoicePermActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (Build.VERSION.SDK_INT < 23 || checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) == android.content.pm.PackageManager.PERMISSION_GRANTED) {
            finish();
            return;
        }
        requestPermissions(new String[]{android.Manifest.permission.RECORD_AUDIO}, 7);
    }

    @Override public void onRequestPermissionsResult(int code, String[] perms, int[] res) {
        boolean ok = res != null && res.length > 0 && res[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
        try {
            Toast.makeText(this, Lang.t(ok ? "میکروفون آزاد شد؛ دوباره روی میکروفون کیبورد بزن" : "بدون اجازه‌ی میکروفون تایپ صوتی کار نمی‌کنه"), Toast.LENGTH_LONG).show();
        } catch (Throwable ignored) {
        }
        finish();
    }
}
