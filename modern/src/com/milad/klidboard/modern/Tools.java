package com.milad.klidboard.modern;

import android.content.Context;

import android.content.Intent;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.Keyboard;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.inputmethod.InputConnection;
import android.widget.Toast;

import java.util.Calendar;

/** KlidBoard extra typing tools: ZWNJ on Shift+Space, Jalali date, translate via installed app. */
public final class Tools {
    private Tools() {}

    private static final String[] MONTHS = {"فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
            "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"};
    private static final String[] WEEKDAYS = {"یکشنبه", "دوشنبه", "سه‌شنبه", "چهارشنبه", "پنجشنبه", "جمعه", "شنبه"};

    /** Called first from the keyboard's onKey. @return true when handled. */
    private static Integer sMic;

    /** The keyboard's mic key code (Keys_Func_Mic through the key map class «i»; -108 by default). */
    static int micCode(Context c) {
        if (sMic == null) {
            int v = -108;
            try {
                int id = c.getResources().getIdentifier("Keys_Func_Mic", "integer", c.getPackageName());
                Object m = Class.forName("com.milad.klidboard.i").getConstructor(Context.class).newInstance(c);
                Object r = m.getClass().getMethod("a", int.class).invoke(m, id);
                if (r instanceof Integer) v = (Integer) r;
            } catch (Throwable ignored) {
            }
            sMic = v;
        }
        return sMic;
    }

    public static boolean onKey(InputMethodService ims, int code) {
        try {
            // 3.14: the mic key opens the modern voice typing page
            if (code == micCode(ims) && VoicePanel.enabled(ims)) {
                VoicePanel.open(ims);
                return true;
            }
        } catch (Throwable ignored) {
        }
        try {
            if (code == 32 && PreferenceManager.getDefaultSharedPreferences(ims).getBoolean("km_zwnj_shift", true)) {
                View v = Gestures.sView.get();
                Keyboard kb = v == null ? null : Gestures.keyboard(v);
                if (kb != null && kb.isShifted()) {
                    InputConnection ic = ims.getCurrentInputConnection();
                    CharSequence before = ic == null ? null : ic.getTextBeforeCursor(1, 0);
                    if (before != null && before.length() == 1 && isPersian(before.charAt(0))) {
                        ic.commitText("\u200C", 1);
                        try {
                            v.getClass().getMethod("a", boolean.class).invoke(v, false);
                        } catch (Throwable ignored) {
                            kb.setShifted(false);
                            v.invalidate();
                        }
                        return true;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            // 3.11.1: shortcuts never replace text by themselves; after each key a chip offers the phrase
            Shortcuts.scheduleCheck(ims);
        } catch (Throwable ignored) {
        }
        return false;
    }

    static boolean isPersian(char c) {
        return (c >= 0x0600 && c <= 0x06FF) || (c >= 0xFB50 && c <= 0xFDFF) || (c >= 0xFE70 && c <= 0xFEFF);
    }

    static String faDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) b.append(c >= '0' && c <= '9' ? (char) ('۰' + (c - '0')) : c);
        return b.toString();
    }

    /** Gregorian -> Jalali (algorithm by Kazimierz M. Borkowski, as used by jalaali-js). */
    static int[] toJalali(int gy, int gm, int gd) {
        int[] gdm = {0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334};
        int gy2 = gm > 2 ? gy + 1 : gy;
        long days = 355666 + 365L * gy + (gy2 + 3) / 4 - (gy2 + 99) / 100 + (gy2 + 399) / 400 + gd + gdm[gm - 1];
        long jy = -1595 + 33 * (days / 12053);
        days %= 12053;
        jy += 4 * (days / 1461);
        days %= 1461;
        if (days > 365) {
            jy += (days - 1) / 365;
            days = (days - 1) % 365;
        }
        int jm, jd;
        if (days < 186) {
            jm = 1 + (int) (days / 31);
            jd = 1 + (int) (days % 31);
        } else {
            jm = 7 + (int) ((days - 186) / 30);
            jd = 1 + (int) ((days - 186) % 30);
        }
        return new int[]{(int) jy, jm, jd};
    }

    public static String todayJalali() {
        Calendar c = Calendar.getInstance();
        int[] j = toJalali(c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH));
        String wd = WEEKDAYS[c.get(Calendar.DAY_OF_WEEK) - 1];
        return wd + " " + faDigits(String.valueOf(j[2])) + " " + MONTHS[j[1] - 1] + " " + faDigits(String.valueOf(j[0]));
    }

    public static String todayNumeric() {
        Calendar c = Calendar.getInstance();
        int[] j = toJalali(c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH));
        return faDigits(String.format(java.util.Locale.US, "%04d/%02d/%02d", j[0], j[1], j[2]));
    }

    private static final String[] G_MONTHS_FA = {"ژانویه", "فوریه", "مارس", "آوریل", "مه", "ژوئن", "ژوئیه", "اوت",
            "سپتامبر", "اکتبر", "نوامبر", "دسامبر"};
    private static final String[] H_MONTHS = {"محرم", "صفر", "ربیع‌الاول", "ربیع‌الثانی", "جمادی‌الاول", "جمادی‌الثانی",
            "رجب", "شعبان", "رمضان", "شوال", "ذی‌القعده", "ذی‌الحجه"};

    /** Hijri (lunar) date {y, m, d}: ICU Umm al-Qura on Android 7+, else the tabular (civil) calendar. */
    static int[] hijri(Calendar c) {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            try {
                android.icu.util.IslamicCalendar ic = new android.icu.util.IslamicCalendar();
                ic.setCalculationType(android.icu.util.IslamicCalendar.CalculationType.ISLAMIC_UMALQURA);
                ic.setTimeInMillis(c.getTimeInMillis());
                return new int[] {ic.get(android.icu.util.Calendar.YEAR), ic.get(android.icu.util.Calendar.MONTH) + 1,
                        ic.get(android.icu.util.Calendar.DAY_OF_MONTH)};
            } catch (Throwable ignored) {
            }
        }
        // tabular Islamic calendar from the Julian day number
        int y = c.get(Calendar.YEAR), m = c.get(Calendar.MONTH) + 1, d = c.get(Calendar.DAY_OF_MONTH);
        int a = (14 - m) / 12, yy = y + 4800 - a, mm = m + 12 * a - 3;
        long jd = d + (153 * mm + 2) / 5 + 365L * yy + yy / 4 - yy / 100 + yy / 400 - 32045;
        long l = jd - 1948440 + 10632, n = (l - 1) / 10631;
        l = l - 10631 * n + 354;
        long j = ((10985 - l) / 5316) * ((50 * l) / 17719) + (l / 5670) * ((43 * l) / 15238);
        l = l - ((30 - j) / 15) * ((17719 * j) / 50) - (j / 16) * ((15238 * j) / 43) + 29;
        int hm = (int) ((24 * l) / 709), hd = (int) (l - (709 * hm) / 24), hy = (int) (30 * n + j - 30);
        return new int[] {hy, hm, hd};
    }

    /** All the ways «تاریخ امروز» can write today (3.8.1): Jalali, Gregorian, Hijri, long or numeric, and the time. */
    public static String[] dateFormats() {
        Calendar c = Calendar.getInstance();
        int gy = c.get(Calendar.YEAR), gm = c.get(Calendar.MONTH) + 1, gd = c.get(Calendar.DAY_OF_MONTH);
        int[] j = toJalali(gy, gm, gd);
        int[] h = hijri(c);
        String wd = WEEKDAYS[c.get(Calendar.DAY_OF_WEEK) - 1];
        java.util.Locale us = java.util.Locale.US;
        return new String[] {
                todayJalali(),
                faDigits(String.format(us, "%04d/%02d/%02d", j[0], j[1], j[2])),
                String.format(us, "%04d/%02d/%02d", j[0], j[1], j[2]),
                wd + " " + faDigits(String.valueOf(gd)) + " " + G_MONTHS_FA[gm - 1] + " " + faDigits(String.valueOf(gy)),
                String.format(us, "%04d/%02d/%02d", gy, gm, gd),
                new java.text.SimpleDateFormat("EEEE, MMMM d, yyyy", us).format(c.getTime()),
                faDigits(String.valueOf(h[2])) + " " + H_MONTHS[Math.max(0, Math.min(11, h[1] - 1))] + " " + faDigits(String.valueOf(h[0])),
                faDigits(String.format(us, "%04d/%02d/%02d", h[0], h[1], h[2])),
                faDigits(String.format(us, "%02d:%02d", c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE))),
                todayJalali() + "، ساعت " + faDigits(String.format(us, "%02d:%02d", c.get(Calendar.HOUR_OF_DAY), c.get(Calendar.MINUTE))),
        };
    }

    /** android:onClick target for new toolbox items (called from KlidBoardMain.kmTool). */
    public static void onTool(InputMethodService ims, View v) {
        try {
            String tag = v.getTag() == null ? "" : v.getTag().toString();
            InputConnection ic = ims.getCurrentInputConnection();
            if ("date".equals(tag)) {
                if (ic != null) ic.commitText(todayJalali(), 1);
            } else if ("date_num".equals(tag)) {
                if (ic != null) ic.commitText(todayNumeric(), 1);
            } else if ("zwnj".equals(tag)) {
                if (ic != null) ic.commitText("\u200C", 1);
            } else if ("qf_settings".equals(tag) || "settings".equals(tag)) {
                Intent i = new Intent().setClassName(ims, "qf_settings".equals(tag) ? "com.milad.klidboard.modern.QuickFillActivity" : "com.milad.klidboard.customize.Perf");
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ims.startActivity(i);
                ims.requestHideSelf(0);
            } else if ("onehand".equals(tag)) {
                OneHand.toggle(v);
            } else if ("quickfill".equals(tag)) {
                QuickFill.toggle(ims, v);
            } else if (tag.startsWith("x_")) {
                BarActions.run(ims, v, tag.substring(2));
            } else if ("undo".equals(tag)) {
                ctrl(ims, android.view.KeyEvent.KEYCODE_Z, false);
            } else if ("redo".equals(tag)) {
                ctrl(ims, android.view.KeyEvent.KEYCODE_Z, true);
            }
        } catch (Throwable t) {
            Lang.toast(ims, "انجام نشد", Toast.LENGTH_SHORT).show();
        }
    }

    static void ctrl(InputMethodService ims, int code, boolean shift) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        int meta = android.view.KeyEvent.META_CTRL_ON | android.view.KeyEvent.META_CTRL_LEFT_ON;
        if (shift) meta |= android.view.KeyEvent.META_SHIFT_ON | android.view.KeyEvent.META_SHIFT_LEFT_ON;
        long t = android.os.SystemClock.uptimeMillis();
        ic.sendKeyEvent(new android.view.KeyEvent(t, t, android.view.KeyEvent.ACTION_DOWN, code, 0, meta));
        ic.sendKeyEvent(new android.view.KeyEvent(t, t, android.view.KeyEvent.ACTION_UP, code, 0, meta));
    }

    /** Opens the text in an installed translator (Google Translate etc.) – KlidBoard itself has no internet. */
    public static boolean translate(InputMethodService ims, String text) {
        try {
            Intent i = new Intent(Intent.ACTION_PROCESS_TEXT).setType("text/plain")
                    .putExtra(Intent.EXTRA_PROCESS_TEXT, text).putExtra(Intent.EXTRA_PROCESS_TEXT_READONLY, true)
                    .setPackage("com.google.android.apps.translate").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ims.startActivity(i);
            return true;
        } catch (Throwable t) {
            try {
                Intent s = new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text);
                Intent c = Intent.createChooser(s, "ترجمه با…").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ims.startActivity(c);
                return true;
            } catch (Throwable t2) {
                return false;
            }
        }
    }
}
