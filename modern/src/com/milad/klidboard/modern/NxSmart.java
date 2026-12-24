package com.milad.klidboard.modern;

import android.content.ClipboardManager;
import android.content.Context;

import java.util.Calendar;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 3.24: small offline helpers for the strip – numbers in words, inline maths, the wrong-layout fixer, automatic
 * half-spaces and {date}/{time}/{clip} placeholders in saved texts and shortcuts. All rule-based, nothing leaves the phone.
 */
public final class NxSmart {
    private NxSmart() {
    }

    // ------------------------------------------------------------------ digits

    static String latinDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            if (c >= '۰' && c <= '۹') b.append((char) ('0' + (c - '۰')));
            else if (c >= '٠' && c <= '٩') b.append((char) ('0' + (c - '٠')));
            else if (c == '٫') b.append('.');
            else if (c == '٬') continue;
            else if (c == '×') b.append('*');
            else if (c == '÷') b.append('/');
            else b.append(c);
        }
        return b.toString();
    }

    static String faDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (char c : s.toCharArray()) {
            if (c >= '0' && c <= '9') b.append((char) ('۰' + (c - '0')));
            else if (c == '.') b.append('٫');
            else b.append(c);
        }
        return b.toString();
    }

    static boolean allDigits(String w) {
        if (w.isEmpty()) return false;
        for (char c : w.toCharArray())
            if (!((c >= '0' && c <= '9') || (c >= '۰' && c <= '۹') || (c >= '٠' && c <= '٩'))) return false;
        return true;
    }

    /** 1234567 → 1,234,567 (Persian: ۱٬۲۳۴٬۵۶۷). */
    static String group(String digits, boolean fa) {
        String d = latinDigits(digits);
        StringBuilder b = new StringBuilder();
        int n = 0;
        for (int i = d.length() - 1; i >= 0; i--) {
            b.append(d.charAt(i));
            if (++n % 3 == 0 && i > 0) b.append(fa ? '٬' : ',');
        }
        String r = b.reverse().toString();
        return fa ? faDigits(r) : r;
    }

    private static final String[] ONES = {"", "یک", "دو", "سه", "چهار", "پنج", "شش", "هفت", "هشت", "نه", "ده", "یازده", "دوازده", "سیزده",
            "چهارده", "پانزده", "شانزده", "هفده", "هجده", "نوزده"};
    private static final String[] TENS = {"", "", "بیست", "سی", "چهل", "پنجاه", "شصت", "هفتاد", "هشتاد", "نود"};
    private static final String[] HUNDREDS = {"", "صد", "دویست", "سیصد", "چهارصد", "پانصد", "ششصد", "هفتصد", "هشتصد", "نهصد"};
    private static final String[] SCALES = {"", "هزار", "میلیون", "میلیارد", "تریلیون"};

    private static String three(int n) {
        StringBuilder b = new StringBuilder();
        int h = n / 100, r = n % 100;
        if (h > 0) b.append(HUNDREDS[h]);
        if (r > 0) {
            if (b.length() > 0) b.append(" و ");
            if (r < 20) b.append(ONES[r]);
            else {
                b.append(TENS[r / 10]);
                if (r % 10 > 0) b.append(" و ").append(ONES[r % 10]);
            }
        }
        return b.toString();
    }

    /** 125000 → «صد و بیست و پنج هزار». */
    static String words(long n) {
        if (n == 0) return "صفر";
        if (n < 0) return "منفی " + words(-n);
        StringBuilder b = new StringBuilder();
        int scale = 0;
        while (n > 0 && scale < SCALES.length) {
            int part = (int) (n % 1000);
            if (part > 0) {
                String s = three(part) + (SCALES[scale].isEmpty() ? "" : " " + SCALES[scale]);
                b.insert(0, b.length() > 0 ? s + " و " : s);
            }
            n /= 1000;
            scale++;
        }
        return b.toString().trim();
    }

    // ------------------------------------------------------------------ inline maths: «۱۲×۵=» → ۶۰

    private static final Pattern MATH = Pattern.compile("([0-9۰-۹٠-٩.٫٬,+\\-*/×÷^%() ]*[0-9۰-۹٠-٩)][0-9۰-۹٠-٩.٫٬,+\\-*/×÷^%() ]*)=$");

    /** The result for text ending in an expression and «=», or null. */
    static String math(String before) {
        Matcher m = MATH.matcher(before);
        if (!m.find()) return null;
        String expr = m.group(1).trim();
        if (!expr.matches(".*[+\\-*/×÷^%].*")) return null; // a lone number is not a sum
        boolean fa = expr.matches(".*[۰-۹٠-٩×÷].*");
        try {
            pos = 0;
            src = latinDigits(expr).replace(",", "").replace(" ", "");
            double v = expr();
            if (pos != src.length() || Double.isNaN(v) || Double.isInfinite(v)) return null;
            String r;
            if (Math.abs(v - Math.rint(v)) < 1e-9 && Math.abs(v) < 1e15) r = String.valueOf((long) Math.rint(v));
            else {
                r = String.format(java.util.Locale.US, "%.6f", v).replaceAll("0+$", "").replaceAll("\\.$", "");
            }
            return fa ? faDigits(r) : r;
        } catch (Throwable t) {
            return null;
        }
    }

    private static String src;
    private static int pos;

    private static double expr() {
        double v = term();
        while (pos < src.length()) {
            char c = src.charAt(pos);
            if (c == '+') {
                pos++;
                v += term();
            } else if (c == '-') {
                pos++;
                v -= term();
            } else break;
        }
        return v;
    }

    private static double term() {
        double v = factor();
        while (pos < src.length()) {
            char c = src.charAt(pos);
            if (c == '*') {
                pos++;
                v *= factor();
            } else if (c == '/') {
                pos++;
                v /= factor();
            } else if (c == '%') {
                pos++;
                v = v / 100.0;
            } else break;
        }
        return v;
    }

    private static double factor() {
        double b = unary();
        if (pos < src.length() && src.charAt(pos) == '^') {
            pos++;
            return Math.pow(b, factor());
        }
        return b;
    }

    private static double unary() {
        if (pos < src.length() && src.charAt(pos) == '-') {
            pos++;
            return -unary();
        }
        if (pos < src.length() && src.charAt(pos) == '(') {
            pos++;
            double v = expr();
            if (pos < src.length() && src.charAt(pos) == ')') pos++;
            return v;
        }
        int st = pos;
        while (pos < src.length() && (Character.isDigit(src.charAt(pos)) || src.charAt(pos) == '.')) pos++;
        if (st == pos) throw new IllegalArgumentException();
        return Double.parseDouble(src.substring(st, pos));
    }

    // ------------------------------------------------------------------ wrong layout: «hdvhk» ↔ «سلام»

    private static final String EN = "qwertyuiop[]asdfghjkl;'zxcvbnm,";
    private static final String FA = "ضصثقفغعهخحجچشسیبلاتنمکگظطزرذدپو";

    static String toPersianLayout(String w) {
        StringBuilder b = new StringBuilder();
        for (char c : w.toLowerCase(java.util.Locale.US).toCharArray()) {
            int i = EN.indexOf(c);
            if (i < 0) return null;
            b.append(FA.charAt(i));
        }
        return b.toString();
    }

    static String toEnglishLayout(String w) {
        StringBuilder b = new StringBuilder();
        for (char c : w.toCharArray()) {
            int i = FA.indexOf(c);
            if (i < 0 || EN.charAt(i) == ',' || EN.charAt(i) == ';' || EN.charAt(i) == '\'' || EN.charAt(i) == '[' || EN.charAt(i) == ']') return null;
            b.append(EN.charAt(i));
        }
        return b.toString();
    }

    // ------------------------------------------------------------------ automatic half-space

    private static final Pattern MI = Pattern.compile("(^|[\\s«(\"])(ن?می) ([\\u0621-\\u06CC]{2,}) $");
    private static final Pattern SUFFIX = Pattern.compile("([\\u0621-\\u06CC]{2,}) (ها|های|هایی|هایم|هایت|هایش|هایمان|هایتان|هایشان|ترین|تری) $");
    private static final Pattern SUFFIX_TAR = Pattern.compile("([\\u0621-\\u06CC]{3,}) (تر) $");

    /** For text right after a space: {chars to remove, replacement} or null. «می روم » → «می‌روم ». */
    static String[] halfSpace(String before) {
        Matcher m = MI.matcher(before);
        if (m.find()) {
            String tail = m.group(2) + " " + m.group(3) + " ";
            return new String[]{String.valueOf(tail.length()), m.group(2) + "\u200C" + m.group(3) + " "};
        }
        m = SUFFIX.matcher(before);
        if (m.find()) {
            String tail = m.group(1) + " " + m.group(2) + " ";
            return new String[]{String.valueOf(tail.length()), m.group(1) + "\u200C" + m.group(2) + " "};
        }
        m = SUFFIX_TAR.matcher(before);
        if (m.find()) {
            String tail = m.group(1) + " " + m.group(2) + " ";
            return new String[]{String.valueOf(tail.length()), m.group(1) + "\u200C" + m.group(2) + " "};
        }
        return null;
    }

    // ------------------------------------------------------------------ placeholders in saved texts and shortcuts

    /** {date} (Jalali), {gdate}, {time}, {clip}, {day} → their values. */
    static String vars(Context c, String s) {
        if (s == null || s.indexOf('{') < 0) return s;
        Calendar cal = Calendar.getInstance();
        try {
            if (s.contains("{date}")) s = s.replace("{date}", Tools.todayJalali());
        } catch (Throwable ignored) {
        }
        String g = String.format(java.util.Locale.US, "%04d/%02d/%02d", cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1, cal.get(Calendar.DAY_OF_MONTH));
        s = s.replace("{gdate}", g);
        s = s.replace("{time}", String.format(java.util.Locale.US, "%02d:%02d", cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE)));
        String[] days = {"یکشنبه", "دوشنبه", "سه‌شنبه", "چهارشنبه", "پنجشنبه", "جمعه", "شنبه"};
        s = s.replace("{day}", days[cal.get(Calendar.DAY_OF_WEEK) - 1]);
        if (s.contains("{clip}")) {
            String clip = "";
            try {
                ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0) {
                    CharSequence t = cm.getPrimaryClip().getItemAt(0).coerceToText(c);
                    if (t != null) clip = t.toString();
                }
            } catch (Throwable ignored) {
            }
            s = s.replace("{clip}", clip);
        }
        return s;
    }
}
