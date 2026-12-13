package com.milad.klidboard.modern;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

/** 3.11: Iranian national code check and the birth date in every common calendar and style. */
public final class NationalId {
    private NationalId() {}

    static final String[] FA_MONTHS = {"فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور", "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"};
    static final String[] EN_MONTHS = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
    static final String[] GR_FA = {"ژانویه", "فوریه", "مارس", "آوریل", "مه", "ژوئن", "ژوئیه", "اوت", "سپتامبر", "اکتبر", "نوامبر", "دسامبر"};
    static final String[] HIJRI = {"محرم", "صفر", "ربیع‌الاول", "ربیع‌الثانی", "جمادی‌الاول", "جمادی‌الثانی", "رجب", "شعبان", "رمضان", "شوال", "ذی‌القعده", "ذی‌الحجه"};

    /** Digits only (Persian/Arabic digits become ASCII). */
    public static String digits(String s) {
        StringBuilder b = new StringBuilder();
        if (s == null) return "";
        for (char ch : s.toCharArray()) {
            if (ch >= '۰' && ch <= '۹') b.append((char) ('0' + (ch - '۰')));
            else if (ch >= '٠' && ch <= '٩') b.append((char) ('0' + (ch - '٠')));
            else if (ch >= '0' && ch <= '9') b.append(ch);
        }
        return b.toString();
    }

    /** Official check digit test of the 10-digit Iranian national code. */
    public static boolean valid(String code) {
        String d = digits(code);
        if (d.length() != 10) return false;
        boolean same = true;
        for (int i = 1; i < 10; i++) if (d.charAt(i) != d.charAt(0)) same = false;
        if (same) return false;
        int sum = 0;
        for (int i = 0; i < 9; i++) sum += (d.charAt(i) - '0') * (10 - i);
        int r = sum % 11, check = d.charAt(9) - '0';
        return r < 2 ? check == r : check == 11 - r;
    }

    /** Jalali (y, m, d) → Gregorian [y, m, d]. */
    public static int[] toGregorian(int jy, int jm, int jd) {
        jy += 1595;
        int days = -355668 + (365 * jy) + (jy / 33) * 8 + ((jy % 33) + 3) / 4 + jd + (jm < 7 ? (jm - 1) * 31 : ((jm - 7) * 30) + 186);
        int gy = 400 * (days / 146097);
        days %= 146097;
        if (days > 36524) {
            gy += 100 * (--days / 36524);
            days %= 36524;
            if (days >= 365) days++;
        }
        gy += 4 * (days / 1461);
        days %= 1461;
        if (days > 365) {
            gy += (days - 1) / 365;
            days = (days - 1) % 365;
        }
        int gd = days + 1;
        int[] sal = {0, 31, ((gy % 4 == 0 && gy % 100 != 0) || (gy % 400 == 0)) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int gm;
        for (gm = 0; gm < 13 && gd > sal[gm]; gm++) gd -= sal[gm];
        return new int[]{gy, gm, gd};
    }

    static int[] parse(String iso) {
        try {
            String[] p = iso.split("-");
            return new int[]{Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2])};
        } catch (Throwable t) {
            return null;
        }
    }

    static String iso(int y, int m, int d) {
        return String.format(Locale.US, "%04d-%02d-%02d", y, m, d);
    }

    static int[] jalali(String iso) {
        int[] g = parse(iso);
        return g == null ? null : Tools.toJalali(g[0], g[1], g[2]);
    }

    static int[] hijri(String iso) {
        int[] g = parse(iso);
        if (g == null) return null;
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(g[0], g[1] - 1, g[2], 12, 0);
        return Tools.hijri(c);
    }

    static String fa(String s) {
        return Tools.faDigits(s);
    }

    /** Short Jalali form for previews: ۱۳۷۰/۰۱/۱۵ */
    public static String dateJalali(String iso) {
        int[] j = jalali(iso);
        return j == null ? "" : fa(String.format(Locale.US, "%04d/%02d/%02d", j[0], j[1], j[2]));
    }

    /** Every style the keyboard offers for the birth date. */
    public static List<String> formats(String iso) {
        List<String> out = new ArrayList<String>();
        int[] g = parse(iso), j = jalali(iso), h = hijri(iso);
        if (g == null || j == null) return out;
        Locale us = Locale.US;
        out.add(fa(String.format(us, "%04d/%02d/%02d", j[0], j[1], j[2])));
        out.add(String.format(us, "%04d/%02d/%02d", j[0], j[1], j[2]));
        out.add(fa(String.valueOf(j[2])) + " " + FA_MONTHS[j[1] - 1] + " " + fa(String.valueOf(j[0])));
        out.add(String.format(us, "%04d-%02d-%02d", g[0], g[1], g[2]));
        out.add(String.format(us, "%02d/%02d/%04d", g[1], g[2], g[0]));
        out.add(String.format(us, "%02d/%02d/%04d", g[2], g[1], g[0]));
        out.add(g[2] + " " + EN_MONTHS[g[1] - 1] + " " + g[0]);
        out.add(fa(String.valueOf(g[2])) + " " + GR_FA[g[1] - 1] + " " + fa(String.valueOf(g[0])));
        if (h != null) {
            out.add(fa(String.format(us, "%04d/%02d/%02d", h[0], h[1], h[2])) + " ق");
            out.add(fa(String.valueOf(h[2])) + " " + HIJRI[h[1] - 1] + " " + fa(String.valueOf(h[0])));
        }
        return out;
    }

    /** Titles for the format chips (same order as formats). */
    public static String[] formatNames() {
        return new String[]{"شمسی", "شمسی (لاتین)", "شمسی با ماه", "میلادی ISO", "میلادی آمریکایی", "میلادی اروپایی", "میلادی انگلیسی", "میلادی فارسی", "قمری", "قمری با ماه"};
    }

    /** Age in whole years today. */
    public static int age(String iso) {
        int[] g = parse(iso);
        if (g == null) return -1;
        Calendar now = Calendar.getInstance();
        int a = now.get(Calendar.YEAR) - g[0];
        if (now.get(Calendar.MONTH) + 1 < g[1] || (now.get(Calendar.MONTH) + 1 == g[1] && now.get(Calendar.DAY_OF_MONTH) < g[2])) a--;
        return a;
    }
}
