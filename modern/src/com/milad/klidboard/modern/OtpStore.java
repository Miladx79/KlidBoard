package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.text.TextUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 3.26: In-memory OTP store (Iranian banking dynamic passwords / English verification codes).
 * Codes are never written to disk and expire automatically after 3 minutes.
 */
public final class OtpStore {
    private OtpStore() {}

    static final long TTL_MS = 3 * 60 * 1000L;
    private static volatile String sCode = "";
    private static volatile String sSource = "";
    private static volatile long sAt = 0L;

    private static final Pattern HINT = Pattern.compile(
            "(رمز\\s*پویا|رمز\\s*دوم|رمز\\s*یک\\s*بار\\s*مصرف|کد\\s*ت[أا]یید|کد\\s*ورود|کد\\s*امنیتی|کد\\s*فعال\\s*سازی|\\botp\\b|\\bcode\\b|\\bverification\\b|\\bpasscode\\b|\\b2fa\\b)",
            Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE);
    private static final Pattern DIGITS = Pattern.compile("(?<!\\d)([0-9]{4,8})(?!\\d)");

    public static void ingest(String pkg, String title, String text) {
        String body = (title == null ? "" : title) + "\n" + (text == null ? "" : text);
        if (body.trim().isEmpty()) return;
        String lat = NxSmart.latinDigits(body);
        if (!HINT.matcher(lat).find()) return;
        Matcher m = DIGITS.matcher(lat);
        while (m.find()) {
            String cand = m.group(1);
            // Ignore obvious years like 2025/2026 or 1404/1405 unless accompanied directly
            if (cand.length() == 4 && (cand.startsWith("20") || cand.startsWith("140"))) {
                int start = m.start();
                String prev = lat.substring(Math.max(0, start - 18), start);
                if (!prev.contains("کد") && !prev.contains("رمز") && !prev.toLowerCase(java.util.Locale.US).contains("code") && !prev.toLowerCase(java.util.Locale.US).contains("otp")) {
                    continue;
                }
            }
            sCode = cand;
            sSource = pkg == null ? "" : pkg;
            sAt = System.currentTimeMillis();
            return;
        }
    }

    public static String currentCode() {
        if (sCode.isEmpty()) return null;
        if (System.currentTimeMillis() - sAt > TTL_MS) {
            sCode = "";
            sSource = "";
            sAt = 0;
            return null;
        }
        return sCode;
    }

    public static void clear() {
        sCode = "";
        sSource = "";
        sAt = 0;
    }

    public static boolean hasAccess(Context c) {
        try {
            String flat = Settings.Secure.getString(c.getContentResolver(), "enabled_notification_listeners");
            return !TextUtils.isEmpty(flat) && flat.contains(c.getPackageName());
        } catch (Throwable t) {
            return false;
        }
    }

    public static void openAccessSettings(Context c) {
        try {
            Intent i = new Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS");
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
        } catch (Throwable ignored) {
        }
    }
}
