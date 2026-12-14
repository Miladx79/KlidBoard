package com.milad.klidboard.modern;

import android.os.Handler;
import android.os.Looper;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

/**
 * 3.14: «فینگلیش به فارسی» – "salam chetori" → «سلام چطوری».
 *
 * <p>Online it uses Google Input Tools' Persian transliteration (the same engine as Gboard's Persian
 * transliteration keyboard), which knows real words ("mamnoon" → «ممنون»). Without internet a small rule-based
 * transliterator does a readable best effort. Only Latin words are converted; Persian, digits and symbols stay.
 */
public final class Finglish {
    private Finglish() {}

    static void convert(final String text, final ClassicTools.Done done) {
        final Handler main = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override public void run() {
                String out = null;
                boolean online = true;
                try {
                    out = online(text);
                } catch (Throwable t) {
                    online = false;
                    android.util.Log.w("KBTR", "finglish online: " + t);
                }
                if (out == null || out.trim().length() == 0) out = offline(text);
                if (out != null) out = out.replace(", ", "، ").replace(',', '،').replace('?', '؟').replace(';', '؛');
                final String res = out;
                final String det = online ? "fng" : "fng-offline";
                main.post(new Runnable() {
                    @Override public void run() {
                        if (res == null || res.trim().length() == 0) done.fail("تبدیلی پیدا نشد");
                        else done.ok(res, det);
                    }
                });
            }
        }, "km-finglish").start();
    }

    /** Converts line by line (keeps new lines); Latin runs only, everything else is kept as is. */
    static String online(String text) throws Exception {
        StringBuilder sb = new StringBuilder();
        String[] lines = text.split("\n", -1);
        for (int li = 0; li < lines.length; li++) {
            if (li > 0) sb.append('\n');
            String line = lines[li];
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("[A-Za-z][A-Za-z' ]*[A-Za-z']|[A-Za-z]").matcher(line);
            int last = 0;
            while (m.find()) {
                sb.append(line, last, m.start());
                sb.append(request(m.group()));
                last = m.end();
            }
            sb.append(line.substring(last));
        }
        return sb.toString();
    }

    private static String request(String latin) throws Exception {
        String url = "https://inputtools.google.com/request?text=" + URLEncoder.encode(latin.toLowerCase(java.util.Locale.ROOT), "UTF-8")
                + "&itc=fa-t-i0-und&num=1&cp=0&cs=1&ie=utf-8&oe=utf-8&app=klidboard";
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        try {
            c.setConnectTimeout(6000);
            c.setReadTimeout(8000);
            if (c.getResponseCode() != 200) throw new java.io.IOException("HTTP " + c.getResponseCode());
            InputStream in = c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[4096];
            int n;
            while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
            in.close();
            org.json.JSONArray a = new org.json.JSONArray(bo.toString("UTF-8"));
            if (!"SUCCESS".equals(a.optString(0))) throw new java.io.IOException(a.optString(0));
            org.json.JSONArray parts = a.getJSONArray(1);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < parts.length(); i++) {
                org.json.JSONArray p = parts.getJSONArray(i);
                org.json.JSONArray cands = p.optJSONArray(1);
                sb.append(cands != null && cands.length() > 0 ? cands.getString(0) : p.optString(0));
            }
            return sb.toString();
        } finally {
            c.disconnect();
        }
    }

    // ------------------------------------------------------------------ offline rules
    private static final String[][] MULTI = {
            {"kh", "خ"}, {"sh", "ش"}, {"ch", "چ"}, {"gh", "ق"}, {"zh", "ژ"}, {"aa", "آ"}, {"oo", "و"}, {"ou", "و"},
            {"ee", "ی"}, {"ei", "ی"}, {"ey", "ی"}, {"ai", "ای"}};
    private static final String SINGLE_FROM = "bpjdrzsfqklmnvhyctgxw";
    private static final String[] SINGLE_TO = {"ب", "پ", "ج", "د", "ر", "ز", "س", "ف", "ق", "ک", "ل", "م", "ن", "و", "ه", "ی", "ک", "ت", "گ", "کس", "و"};

    static String offline(String text) {
        StringBuilder out = new StringBuilder();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("[A-Za-z']+").matcher(text);
        int last = 0;
        while (m.find()) {
            out.append(text, last, m.start());
            out.append(word(m.group().toLowerCase(java.util.Locale.ROOT).replace("'", "")));
            last = m.end();
        }
        out.append(text.substring(last));
        return out.toString();
    }

    static String word(String w) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < w.length()) {
            boolean first = i == 0, lastCh;
            String two = i + 1 < w.length() ? w.substring(i, i + 2) : null;
            String hit = null;
            if (two != null) for (String[] p : MULTI) if (p[0].equals(two)) { hit = p[1]; break; }
            if (hit != null) {
                if (first && ("آ".equals(hit))) sb.append("آ");
                else if (first && ("و".equals(hit) || "ی".equals(hit) || "ای".equals(hit))) sb.append("ا").append("ای".equals(hit) ? "ی" : hit);
                else sb.append(hit);
                i += 2;
                continue;
            }
            char ch = w.charAt(i);
            lastCh = i == w.length() - 1;
            if (ch == 'a') {
                sb.append(first ? "ا" : lastCh ? "ا" : "ا");
            } else if (ch == 'e') {
                if (first) sb.append("ا");
                else if (lastCh) sb.append("ه");
                // short vowel inside a word: not written
            } else if (ch == 'o') {
                if (first) sb.append("ا");
                else if (lastCh) sb.append("و");
                else sb.append("و");
            } else if (ch == 'u') {
                sb.append(first ? "او" : "و");
            } else if (ch == 'i') {
                sb.append(first ? "ای" : "ی");
            } else {
                int k = SINGLE_FROM.indexOf(ch);
                if (k >= 0) sb.append(SINGLE_TO[k]);
            }
            i++;
        }
        return sb.toString();
    }
}
