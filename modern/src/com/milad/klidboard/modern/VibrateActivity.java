package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.widget.LinearLayout;

/** 3.11: vibration strength (replaces the old Vibrator screen, same «vibval» setting). */
public class VibrateActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        LinearLayout col = Ios.page(this, Lang.t("شدت لرزش"), true);
        LinearLayout g = Ios.section(col, null, Lang.t("هر بار که عوض کنی، گوشی یه بار با همون شدت می‌لرزه."));
        Ios.slider(g, "km_s_vibration", Ios.PURPLE, Lang.t("شدت لرزش"), null, 0, 50, sp.getInt("vibval", 10), "", new Ios.IntListener() {
            @Override public void onValue(int v) {
                sp.edit().putInt("vibval", v).apply();
                try {
                    android.os.Vibrator vb = (android.os.Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                    if (v > 0 && vb != null) vb.vibrate(v);
                } catch (Throwable ignored) {
                }
            }
        });
    }
}
