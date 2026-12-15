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

    /**
     * Converts line by line (keeps new lines); Latin runs only, everything else is kept as is.
     * 3.15: real English words inside Finglish ("salam chetori job") are translated instead of spelled out
     * («سلام چطوری کار»), and a line that is mostly English is translated as a whole.
     */
    static String online(String text) throws Exception {
        StringBuilder sb = new StringBuilder();
        String[] lines = text.split("\n", -1);
        for (int li = 0; li < lines.length; li++) {
            if (li > 0) sb.append('\n');
            String line = lines[li];
            if (mostlyEnglish(line)) {
                try {
                    String[] r = ClassicTools.gtx(line, "en", "fa");
                    if (r[0] != null && r[0].trim().length() > 0) {
                        sb.append(r[0]);
                        continue;
                    }
                } catch (Throwable t) {
                    android.util.Log.w("KBTR", "finglish en line: " + t);
                }
            }
            java.util.regex.Matcher m = java.util.regex.Pattern.compile("[A-Za-z][A-Za-z' ]*[A-Za-z']|[A-Za-z]").matcher(line);
            int last = 0;
            while (m.find()) {
                sb.append(line, last, m.start());
                sb.append(run(m.group()));
                last = m.end();
            }
            sb.append(line.substring(last));
        }
        return sb.toString();
    }

    /** One Latin run: Finglish words go to the transliterator together, English words are translated one by one. */
    static String run(String latin) throws Exception {
        String[] words = latin.split(" ");
        StringBuilder out = new StringBuilder(), fng = new StringBuilder();
        for (String w : words) {
            if (w.length() == 0) continue;
            if (isEnglish(w)) {
                String tr = null;
                try {
                    tr = ClassicTools.gtx(w.toLowerCase(java.util.Locale.ROOT), "en", "fa")[0];
                } catch (Throwable t) {
                    android.util.Log.w("KBTR", "finglish en word: " + t);
                }
                if (tr != null && tr.trim().length() > 0 && !tr.trim().equalsIgnoreCase(w)) {
                    if (fng.length() > 0) {
                        append(out, request(fng.toString().trim()));
                        fng.setLength(0);
                    }
                    append(out, tr.trim());
                    continue;
                }
            }
            fng.append(w).append(' ');
        }
        if (fng.length() > 0) append(out, request(fng.toString().trim()));
        return out.toString();
    }

    private static void append(StringBuilder sb, String s) {
        if (sb.length() > 0) sb.append(' ');
        sb.append(s);
    }

    /** A line of English (4+ words, at least 70% of them English) is translated as a sentence. */
    static boolean mostlyEnglish(String line) {
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("[A-Za-z']+").matcher(line);
        int all = 0, en = 0;
        while (m.find()) {
            all++;
            String w = m.group().toLowerCase(java.util.Locale.ROOT);
            if (isEnglish(w) || COMMON_SHORT.contains("," + w + ",")) en++;
        }
        return all >= 4 && en * 10 >= all * 7;
    }

    // Short English words worth translating (the long list only holds 4+ letters, where Finglish rarely collides)
    private static final String EN3 = ",job,car,cat,dog,red,big,new,old,day,boy,sun,sea,sky,bed,cup,pen,egg,eye,ear,leg,arm,"
            + "key,box,bag,hat,map,gym,fun,win,run,eat,buy,pay,fly,cry,ask,hot,ice,tea,god,war,law,art,bus,cow,fox,pig,"
            + "toy,joy,lie,sit,wet,dry,fat,sad,shy,lazy,ugly,";
    // Everyday Finglish that also happens to be an English word: always spelled, never translated
    private static final String STOP = ",man,to,too,ma,be,ke,na,ba,in,on,an,un,bad,bar,dar,del,ham,hame,kar,mal,hal,sir,mast,door,"
            + "name,are,ye,do,se,char,sad,hey,jan,baba,mama,dada,bas,deh,rah,sar,tar,tak,tan,gam,kam,pas,par,dast,nam,nan,naan,"
            + "pul,pool,sale,sal,rob,pir,tir,sib,bud,hast,chi,ki,key,age,dige,lab,bam,dam,tab,bash,mah,roo,rang,bale,dad,dare,"
            + "mage,bus,dust,mere,mire,pish,mano,toot,hale,sang,raft,barf,alan,nare,shah,gaz,gol,khar,kos,koon,fan,mod,mode,"
            + "doost,doust,bad,baad,ast,bood,tah,taht,mard,zan,sag,asb,kare,kari,mani,karam,sare,pare,bara,bare,dari,dore,khob,"
            + "hamin,hamun,amme,khale,bache,bachi,yar,yare,jat,joon,jun,june,maman,ali,reza,sara,mina,nima,amir,";
    static final String COMMON_SHORT = ",i,a,the,is,am,are,you,he,she,it,we,they,my,your,of,for,and,or,with,at,from,by,this,that,"
            + "what,how,who,why,can,will,not,no,yes,have,has,had,was,were,me,him,her,us,them,our,its,all,but,so,if,";

    static boolean isEnglish(String word) {
        String w = word.toLowerCase(java.util.Locale.ROOT).replace("'", "");
        if (w.length() < 3 || STOP.contains("," + w + ",")) return false;
        if (w.length() == 3) return EN3.contains("," + w + ",");
        return Words.has(w);
    }

    /** The public-domain ENABLE word list (assets/en_words.txt, 4–14 letters, sorted), binary-searched in place. */
    static final class Words {
        private static java.lang.ref.SoftReference<byte[]> sData = new java.lang.ref.SoftReference<byte[]>(null);
        private static int[] sStarts;

        static synchronized boolean has(String w) {
            try {
                byte[] d = sData.get();
                if (d == null || sStarts == null) {
                    android.content.Context c = Modern.sApp;
                    if (c == null) return false;
                    InputStream in = c.getAssets().open("en_words.txt");
                    ByteArrayOutputStream bo = new ByteArrayOutputStream(1700000);
                    byte[] buf = new byte[65536];
                    int n;
                    while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
                    in.close();
                    d = bo.toByteArray();
                    int cnt = 0;
                    for (byte b : d) if (b == '\n') cnt++;
                    int[] st = new int[cnt];
                    int k = 0, pos = 0;
                    for (int i = 0; i < d.length && k < cnt; i++) {
                        if (d[i] == '\n') {
                            st[k++] = pos;
                            pos = i + 1;
                        }
                    }
                    sStarts = st;
                    sData = new java.lang.ref.SoftReference<byte[]>(d);
                }
                byte[] key = w.getBytes("US-ASCII");
                int lo = 0, hi = sStarts.length - 1;
                while (lo <= hi) {
                    int mid = (lo + hi) >>> 1;
                    int c = cmp(d, sStarts[mid], key);
                    if (c == 0) return true;
                    if (c < 0) lo = mid + 1;
                    else hi = mid - 1;
                }
            } catch (Throwable t) {
                android.util.Log.w("KBTR", "words: " + t);
            }
            return false;
        }

        private static int cmp(byte[] d, int at, byte[] key) {
            int i = 0;
            while (true) {
                int a = at + i < d.length ? d[at + i] : '\n';
                boolean endA = a == '\n', endB = i >= key.length;
                if (endA && endB) return 0;
                if (endA) return -1;
                if (endB) return 1;
                int b = key[i];
                if (a != b) return a - b;
                i++;
            }
        }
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
