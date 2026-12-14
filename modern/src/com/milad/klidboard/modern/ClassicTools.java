package com.milad.klidboard.modern;

import android.inputmethodservice.InputMethodService;
import android.os.Handler;
import android.os.Looper;
import android.view.inputmethod.InputConnection;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Random;

/**
 * The text tools of the original Klid Board toolbox (fancy text, diacritics, digit separators, translate),
 * ported 1:1 from its smali (smartbar/ToolBox + listeners t, ae, al, as) so they can live in the new
 * «امکانات بیشتر» menu. The old toolbox popup and its 3x3 grid no longer exist.
 */
final class ClassicTools {
    private ClassicTools() {}

    /** Fancy text styles of the original toolbox, in its button order: {sample, lowercaseFirst, from1, to1, from2, to2, ...}. */
    static final String[][] FANCY = {
            {"🇦 🇧 🇨 ", "1", "a", "🇦 ", "b", "🇧 ", "c", "🇨 ", "d", "🇩 ", "e", "🇪 ", "f", "🇫 ", "g", "🇬 ", "h", "🇭 ", "i", "🇮 ", "j", "🇯 ", "k", "🇰 ", "l", "🇱 ", "m", "🇲 ", "n", "🇳 ", "o", "🇴 ", "p", "🇵 ", "q", "🇶 ", "r", "🇷 ", "s", "🇸 ", "t", "🇹 ", "u", "🇺 ", "v", "🇻 ", "w", "🇼 ", "x", "🇽 ", "y", "🇾 ", "z", "🇿 "},
            {"ݕ ڇ ࢪ ڟ", "0", "ا", "ٵ", "آ", "ٵ", "ب", "ݕ", "پ", "ݐ", "ت", "ٺ", "ث", "ٽ", "ج", "ڄ", "چ", "ڇ", "ح", "ح", "خ", "ڂ", "د", "כ", "ذ", "ڐ", "ر", "ࢪ", "ز", "ز", "ژ", "ڙ", "س", "س", "ش", "ݜ", "ص", "ص", "ض", "ڞ", "ط", "ط", "ظ", "ڟ", "ع", "ع", "غ", "ڠ", "ف", "ڢ", "ق", "ڨ", "ک", "ڪ", "گ", "ڱ", "ل", "ݪ", "م", "ݦ", "ن", "ن", "و", "ۅ", "ه", "ہ", "ی", "ێ"},
            {"ⓐⓑⓒ", "1", "a", "ⓐ", "b", "ⓑ", "c", "ⓒ", "d", "ⓓ", "e", "ⓔ", "f", "ⓕ", "g", "ⓖ", "h", "ⓗ", "i", "ⓘ", "j", "ⓙ", "k", "ⓚ", "l", "ⓛ", "m", "ⓜ", "n", "ⓝ", "o", "ⓞ", "p", "ⓟ", "q", "ⓠ", "r", "ⓡ", "s", "ⓢ", "t", "ⓣ", "u", "ⓤ", "v", "ⓥ", "w", "ⓦ", "x", "ⓧ", "y", "ⓨ", "z", "ⓩ"},
            {"ن.ق.ط.ه.", "0", "ا", "ا.", "آ", "آ.", "ب", "ب.", "پ", "پ.", "ت", "ت.", "ث", "ث.", "ج", "ج.", "چ", "چ.", "ح", "ح.", "خ", "خ.", "د", "د.", "ذ", "ذ.", "ر", "ر.", "ز", "ز.", "ژ", "ژ.", "س", "س.", "ش", "ش.", "ص", "ص.", "ض", "ض.", "ط", "ط.", "ظ", "ظ.", "ع", "ع.", "غ", "غ.", "ف", "ف.", "ق", "ق.", "ک", "ک.", "گ", "گ.", "ل", "ل.", "م", "م.", "ن", "ن.", "و", "و.", "ه", "ه.", "ی", "ی.", "ئ", "ئ.", ". ", " ", " ", "  "},
            {"ɐqɔ", "1", "a", "ɐ", "b", "q", "c", "ɔ", "d", "p", "e", "ə", "f", "ɟ", "g", "ɓ", "h", "ɥ", "i", "ı", "j", "ɾ", "k", "ʞ", "l", "l", "m", "ɯ", "n", "u", "o", "o", "p", "d", "q", "b", "r", "ɹ", "s", "s", "t", "ʇ", "u", "n", "v", "ʌ", "w", "ʍ", "x", "x", "y", "ʎ", "z", "z"},
            {"انـ تـ ها  بـ از", "0", " ", "  ", "ا", "ا ", "آ", "آ ", "ب", "بـ ", "پ", "پـ ", "ت", "تـ ", "ث", "ثـ ", "ج", "جـ ", "چ", "چـ ", "ح", "حـ ", "خ", "خـ ", "د", "د ", "ذ", "ذ ", "ر", "ر ", "ز", "ز ", "ژ", "ژ ", "س", "سـ ", "ش", "شـ ", "ص", "صـ ", "ض", "ضـ ", "ط", "طـ ", "ظ", "ظـ ", "ع", "عـ ", "غ", "غـ ", "ف", "فـ ", "ق", "قـ ", "ک", "کـ ", "گ", "گـ ", "ل", "لـ ", "م", "مـ ", "ن", "نـ ", "و", "و ", "ه", "هـ ", "ی", "یـ ", "ئ", "ئـ "},
            {"𝓪𝓫𝓬𝓭", "1", "a", "𝓪", "b", "𝓫", "c", "𝓬", "d", "𝓭", "e", "𝓮", "f", "𝓯", "g", "𝓰", "h", "𝓱", "i", "𝓲", "j", "𝓳", "k", "𝓴", "l", "𝓵", "m", "𝓶", "n", "𝓷", "o", "𝓸", "p", "𝓹", "q", "𝓺", "r", "𝓻", "s", "𝓼", "t", "𝓽", "u", "𝓾", "v", "𝓿", "w", "𝔀", "x", "𝔁", "y", "𝔂", "z", "𝔃"},
            {"𝖆𝖇𝖈𝖉", "1", "a", "𝖆", "b", "𝖇", "c", "𝖈", "d", "𝖉", "e", "𝖊", "f", "𝖋", "g", "𝖌", "h", "𝖍", "i", "𝖎", "j", "𝖏", "k", "𝖏", "l", "𝖑", "m", "𝖒", "n", "𝖓", "o", "𝖔", "p", "𝖕", "q", "𝖖", "r", "𝖗", "s", "𝖘", "t", "𝖙", "u", "𝖚", "v", "𝖛", "w", "𝖜", "x", "𝖝", "y", "𝖞", "z", "𝖟"},
            {"𝕒𝕓𝕔𝕕", "1", "a", "𝕒", "b", "𝕓", "c", "𝕔", "d", "𝕕", "e", "𝕖", "f", "𝕗", "g", "𝕘", "h", "𝕙", "i", "𝕚", "j", "𝕛", "k", "𝕜", "l", "𝕝", "m", "𝕞", "n", "𝕟", "o", "𝕠", "p", "𝕡", "q", "𝕢", "r", "𝕣", "s", "𝕤", "t", "𝕥", "u", "𝕦", "v", "𝕧", "w", "𝕨", "x", "𝕩", "y", "𝕪", "z", "𝕫"},
            {"ᗩᗷᑕᗪ", "1", "a", "ᗩ", "b", "ᗷ", "c", "ᑕ", "d", "ᗪ", "e", "E", "f", "ᖴ", "g", "G", "h", "ᕼ", "i", "I", "j", "ᒍ", "k", "K", "l", "ᒪ", "m", "ᗰ", "n", "ᑎ", "o", "O", "p", "ᑭ", "q", "ᑫ", "r", "ᖇ", "s", "ᔕ", "t", "T", "u", "ᑌ", "v", "ᐯ", "w", "ᗯ", "x", "᙭", "y", "Y", "z", "ᘔ"},
    };
    static final String[] LANG_CODES = {"en", "fa", "az", "sq", "de", "ur", "hy", "uz", "es", "eo", "et", "sk", "sl", "af", "uk", "am", "id", "it", "ga", "is", "ig", "eu", "my", "be", "bg", "bn", "bs", "pt", "ps", "pa", "tg", "ta", "th", "tr", "te", "jw", "cs", "ny", "zh-CN", "km", "xh", "da", "ru", "ro", "zu", "ja", "sm", "ceb", "sd", "sw", "sv", "st", "su", "so", "si", "sn", "sr", "iw", "ar", "fr", "fy", "fi", "tl", "ky", "kk", "ca", "kn", "ht", "ku", "co", "hr", "ko", "gl", "gd", "gu", "ka", "lo", "la", "lv", "lb", "pl", "lt", "mi", "mg", "ml", "ms", "mt", "hu", "mr", "mn", "mk", "ne", "no", "cy", "vi", "haw", "nl", "hmn", "hi", "ha", "yi", "yo", "el"};
    static final String[] LANG_NAMES = {"انگلیسی", "فارسی", "آذرباﻳﺠﺎﻧﻰ", "آلبانیایی", "آلمانی", "اردو", "ارمنی", "ازبکی", "اسپانیایی", "اسپرانتو", "استونيايی", "اسلواکی", "اسلونیایی", "افریکانس", "اکراينی", "امهری", "اندونزيايی", "ایتالیایی", "ایرلندی", "ايسلندی", "ایگبو", "باسکی", "برمه ای", "بلاروسی", "بلغاری", "بنگالی", "بوسنیایی", "پرتغالی", "پشتو", "پنجابی", "تاجیک", "تاميلی", "تايلندی", "ترکی استانبولی", "تلوگو", "جاوه ای", "چک", "چوایی", "چینی", "خمری", "خوسایی", "دانمارکی", "روسی", "رومانيايی", "زولو", "ژاپنی", "ساموایی", "سبوانو", "سندی", "سواهيلی", "سوئدی", "سوتو", "سودانی", "سومالیایی", "سینهالی", "شونا", "صربی", "عبری", "عربی", "فرانسوی", "فريسی", "فنلاندی", "فیلیپینی", "قرقیزی", "قزاقی", "کاتالان", "کانارا", "کرئول هائیتی", "کردی", "كرسی", "کرواتی", "کره ای", "گالیسی", "گاليک اسکاتلندی", "گجراتی", "گرجی", "لائوسی", "لاتين", "لتونيايی", "لوگزامبورگی", "لهستانی", "ليتوانيايی", "مائوری", "مالاگاسی", "مالایالمی", "مالايی", "مالتی", "مجاری", "مراتی", "مغولی", "مقدونيه ای", "نپالی", "نروژی", "ولزی", "ويتنامی", "هاوایی", "هلندی", "همونگ", "هندی", "هوسا", "یدیشی", "یوروبایی", "يونانی"};

    static final String[] ERAB_LABELS = {"فتحه", "کسره", "ضمه", "ساکن", "تشدید", "ترکیبی رندوم"};
    private static final String[] MARKS = {"\u064E", "\u0650", "\u064F", "\u064B", "\u064D", "\u064C", "\u0651", "\u0652"};
    /** ERAB_LABELS index -> MARKS index (-1 = random). Same marks as the original buttons. */
    private static final int[] ERAB_MARK = {0, 1, 2, 7, 6, -1};

    static final String[] SEP_LABELS = {"ارقام فارسی", "ارقام انگلیسی", "شماره کارت", "شماره شبا", "جداکردن ۳ تایی", "جدا کردن ۲ تایی"};

    static String fancy(int i, String f) {
        String[] s = FANCY[i];
        String r = "1".equals(s[1]) ? f.toLowerCase() : f;
        for (int k = 2; k + 1 < s.length; k += 2) r = r.replace(s[k], s[k + 1]);
        return r;
    }

    private static boolean bare(String ch) {
        String t = ch.replace(" ", "").replace(".", "");
        for (String m : MARKS) t = t.replace(m, "");
        return t.length() == 0;
    }

    static String erab(int i, String f) {
        int mark = ERAB_MARK[i];
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < f.length(); k++) {
            String ch = f.substring(k, k + 1);
            if (bare(ch)) sb.append(ch);
            else sb.append(ch).append(MARKS[mark < 0 ? rnd.nextInt(8) : mark]);
        }
        return sb.toString();
    }

    private static String number(String e, String sep) {
        int dot = e.indexOf(".");
        if (e.indexOf("\\") != -1 && dot > e.indexOf("\\")) dot = e.indexOf("\\");
        String tail = "";
        if (dot != -1) {
            tail = e.substring(dot);
            e = e.substring(0, dot);
        }
        StringBuilder sb = new StringBuilder(e);
        for (int k = e.length() - 3; k > 0; k -= 3) sb.insert(k, sep);
        return sb.append(tail).toString();
    }

    private static String groups(String e, int first, int step) {
        StringBuilder sb = new StringBuilder(e);
        for (int k = e.length() - first; k > 0; k -= step) sb.insert(k, " ");
        return sb.toString();
    }

    static String separate(int i, String e) {
        switch (i) {
            case 0: return number(e, "\u066C");
            case 1: return number(e, ",");
            case 2: return groups(e, 4, 4);
            case 3: return groups(e, 2, 4);
            case 4: return groups(e, 3, 3);
            default: return groups(e, 2, 2);
        }
    }

    /** Selected text, else the whole field. [text, "1" when the whole field was taken]. */
    static String[] source(InputMethodService ims) {
        InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return null;
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) return new String[] {sel.toString(), "0"};
        CharSequence b = ic.getTextBeforeCursor(10000, 0), a = ic.getTextAfterCursor(10000, 0);
        String all = (b == null ? "" : b.toString()) + (a == null ? "" : a.toString());
        return all.length() == 0 ? null : new String[] {all, "1"};
    }

    /** Replaces the selection (or the whole field) with {@code out}, like the original tools. */
    static void replace(final InputMethodService ims, boolean whole, final String out) {
        final InputConnection ic = ims.getCurrentInputConnection();
        if (ic == null) return;
        if (whole) {
            CharSequence b = ic.getTextBeforeCursor(10000, 0), a = ic.getTextAfterCursor(10000, 0);
            int len = (b == null ? 0 : b.length()) + (a == null ? 0 : a.length());
            ic.setSelection(0, len);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override public void run() {
                InputConnection c = ims.getCurrentInputConnection();
                if (c != null) c.commitText(out, 1);
            }
        }, 100);
    }

    interface Done {
        void ok(String translated, String detected);
        void fail(String why);
    }

    /**
     * Translation off the main thread with timeouts (3.6.2). Free endpoints are tried in order until one answers:
     * Google translate_a/single (client=gtx, what the original used), Google translate_a/t (client=dict-chrome-ex,
     * a separate rate limit), MyMemory. The text goes in the POST body, so long texts fit. The result is delivered
     * on the main thread; every failure ends in {@link Done#fail} with a Persian message (never swallowed).
     */
    static void translate(final String text, final String from, final String to, final Done done) {
        final Handler main = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override public void run() {
                String[] r = null;
                boolean offline = false, any = false;
                for (int k = 0; k < 3 && r == null; k++) {
                    try {
                        r = k == 0 ? gtx(text, from, to) : k == 1 ? dict(text, from, to) : myMemory(text, from, to);
                        any = true;
                    } catch (java.net.UnknownHostException | java.net.ConnectException | java.net.SocketTimeoutException e) {
                        offline = true;
                        android.util.Log.w("KBTR", "endpoint " + k + ": " + e);
                    } catch (Throwable e) {
                        any = true;
                        android.util.Log.w("KBTR", "endpoint " + k + ": " + e);
                    }
                    if (r != null && (r[0] == null || r[0].trim().length() == 0)) r = null;
                }
                final String[] res = r;
                final String err = r != null ? null : offline && !any ? "اینترنت وصل نیست یا خیلی کنده، دوباره امتحان کن"
                        : "سرویس ترجمه الان جواب نمی‌ده، کمی بعد دوباره امتحان کن";
                main.post(new Runnable() {
                    @Override public void run() {
                        if (res == null) done.fail(err);
                        else done.ok(res[0], res[1]);
                    }
                });
            }
        }, "km-translate").start();
    }

    private static String post(String url, String body) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        try {
            c.setConnectTimeout(7000);
            c.setReadTimeout(9000);
            c.setRequestProperty("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0 Mobile Safari/537.36");
            if (body != null) {
                c.setDoOutput(true);
                c.setRequestMethod("POST");
                c.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
                java.io.OutputStream os = c.getOutputStream();
                os.write(body.getBytes("UTF-8"));
                os.close();
            }
            int code = c.getResponseCode();
            if (code != 200) throw new java.io.IOException("HTTP " + code);
            InputStream in = c.getInputStream();
            ByteArrayOutputStream bo = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
            in.close();
            return bo.toString("UTF-8");
        } finally {
            c.disconnect();
        }
    }

    /** 3.14: the dictionary part of Google Translate for one word: "noun: a، b، c" lines (empty when none). */
    static void meanings(final String word, final String from, final String to, final Done done) {
        final Handler main = new Handler(Looper.getMainLooper());
        new Thread(new Runnable() {
            @Override public void run() {
                String out = null;
                try {
                    String hl = "fa".equals(to) ? "fa" : "en";
                    String s = post("https://translate.googleapis.com/translate_a/single?client=gtx&sl=" + from + "&tl=" + to + "&hl=" + hl + "&dt=t&dt=bd&ie=UTF-8&oe=UTF-8",
                            "q=" + URLEncoder.encode(word, "UTF-8"));
                    out = parseMeanings(s, "fa".equals(to));
                } catch (Throwable t) {
                    android.util.Log.w("KBTR", "meanings: " + t);
                }
                final String res = out;
                main.post(new Runnable() {
                    @Override public void run() {
                        if (res == null || res.length() == 0) done.fail("");
                        else done.ok(res, null);
                    }
                });
            }
        }, "km-meanings").start();
    }

    static String parseMeanings(String s, boolean rtl) throws org.json.JSONException {
        org.json.JSONArray arr = new org.json.JSONArray(s);
        org.json.JSONArray dict = arr.length() > 1 ? arr.optJSONArray(1) : null;
        if (dict == null) return "";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < dict.length() && i < 5; i++) {
            org.json.JSONArray e = dict.optJSONArray(i);
            if (e == null) continue;
            String pos = e.optString(0, "");
            org.json.JSONArray terms = e.optJSONArray(1);
            if (terms == null || terms.length() == 0) continue;
            if (sb.length() > 0) sb.append('\n');
            if (pos.length() > 0) sb.append(posName(pos)).append(": ");
            for (int k = 0; k < terms.length() && k < 6; k++) {
                if (k > 0) sb.append(rtl ? "، " : ", ");
                sb.append(terms.optString(k));
            }
        }
        return sb.toString();
    }

    static String posName(String pos) {
        String[][] m = {{"noun", "اسم"}, {"verb", "فعل"}, {"adjective", "صفت"}, {"adverb", "قید"}, {"pronoun", "ضمیر"},
                {"preposition", "حرف اضافه"}, {"conjunction", "حرف ربط"}, {"interjection", "صوت"}, {"abbreviation", "مخفف"}, {"phrase", "عبارت"}};
        if (Lang.en()) return pos;
        for (String[] x : m) if (x[0].equalsIgnoreCase(pos)) return x[1];
        return pos;
    }

    /** [[["tr","src",…],…],null,"detected",…] */
    static String[] gtx(String text, String from, String to) throws Exception {
        String s = post("https://translate.googleapis.com/translate_a/single?client=gtx&sl=" + from + "&tl=" + to + "&dt=t&ie=UTF-8&oe=UTF-8",
                "q=" + URLEncoder.encode(text, "UTF-8"));
        return parseGtx(s);
    }

    static String[] parseGtx(String s) throws org.json.JSONException {
        org.json.JSONArray arr = new org.json.JSONArray(s);
        org.json.JSONArray parts = arr.getJSONArray(0);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length(); i++) {
            org.json.JSONArray p = parts.optJSONArray(i);
            if (p != null && !p.isNull(0)) sb.append(p.getString(0));
        }
        return new String[] {sb.toString(), arr.length() > 2 && !arr.isNull(2) ? arr.optString(2, null) : null};
    }

    /** sl=auto: [["tr","detected"]]; a fixed source: ["tr"]. */
    static String[] dict(String text, String from, String to) throws Exception {
        String s = post("https://clients5.google.com/translate_a/t?client=dict-chrome-ex&sl=" + from + "&tl=" + to,
                "q=" + URLEncoder.encode(text, "UTF-8"));
        return parseDict(s);
    }

    static String[] parseDict(String s) throws org.json.JSONException {
        org.json.JSONArray arr = new org.json.JSONArray(s);
        StringBuilder sb = new StringBuilder();
        String det = null;
        for (int i = 0; i < arr.length(); i++) {
            org.json.JSONArray p = arr.optJSONArray(i);
            if (p != null) {
                sb.append(p.optString(0, ""));
                if (det == null && p.length() > 1) det = p.optString(1, null);
            } else {
                sb.append(arr.optString(i, ""));
            }
        }
        return new String[] {sb.toString(), det};
    }

    /** MyMemory (500 characters a request, "Autodetect" source). */
    static String[] myMemory(String text, String from, String to) throws Exception {
        String t = text.length() > 500 ? text.substring(0, 500) : text;
        String pair = ("auto".equals(from) ? "Autodetect" : from) + "|" + to;
        String s = post("https://api.mymemory.translated.net/get?q=" + URLEncoder.encode(t, "UTF-8") + "&langpair=" + URLEncoder.encode(pair, "UTF-8"), null);
        org.json.JSONObject o = new org.json.JSONObject(s);
        if (o.optInt("responseStatus", 200) != 200) throw new java.io.IOException("mymemory " + o.optString("responseDetails"));
        String tr = o.getJSONObject("responseData").optString("translatedText", "");
        if (tr.startsWith("MYMEMORY WARNING") || tr.startsWith("INVALID")) throw new java.io.IOException("mymemory quota");
        return new String[] {tr, null};
    }

    static String langName(String code) {
        if (code == null) return "";
        for (int i = 0; i < LANG_CODES.length; i++) if (LANG_CODES[i].equals(code)) return Lang.t(LANG_NAMES[i]);
        return code;
    }
}
