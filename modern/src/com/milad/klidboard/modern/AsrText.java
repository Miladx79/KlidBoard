package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 3.19 (asr): tidies recognised text, offline and instantly – Persian half-spaces (ZWNJ) the model leaves out,
 * Persian punctuation and digits in Persian text, filler sounds («اِ»، «اوم», "uh") and doubled words.
 */
public final class AsrText {
    private AsrText() {}

    static final char ZWNJ = '\u200c';
    private static final Pattern FA = Pattern.compile("[\\u0600-\\u06FF]");
    // «کردهاند» → «کرده‌اند», «حلقهی» → «حلقه‌ی», «خانهها» → «خانه‌ها», «کتابها» → «کتاب‌ها»
    private static final Pattern HE_SUFFIX = Pattern.compile("([\\u0600-\\u06FF]{2,}ه)(اند|ایم|اید|ام|ای|ات|اش|ها|های|هایی|هایم|هایت|هایش|هایمان|هایتان|هایشان)(?=$|[\\s.،؛؟!:])");
    private static final Pattern HA_PLURAL = Pattern.compile("([\\u0600-\\u06FF]{3,}[^\\sه\\u200c])(ها|های|هایی|هایم|هایت|هایش|هایمان|هایتان|هایشان)(?=$|[\\s.،؛؟!:])");
    private static final Pattern MI_PREFIX = Pattern.compile("(^|[\\s«(])(ن?می) (?=[\\u0600-\\u06FF]{2,})");
    private static final Pattern FILLER_FA = Pattern.compile("(^|\\s)(اِ+|اِم+|ام{2,}|اوم+|اووم+|ممم+|ههه?م+|اِه)(?=$|[\\s.،؛؟!:])");
    private static final Pattern FILLER_EN = Pattern.compile("(?i)(^|\\s)(uh+|um+|uhm+|hmm+|erm+|mm+)(?=$|[\\s.,;?!:])[,]?");
    private static final Pattern DOUBLE = Pattern.compile("(?<![\\S])([\\p{L}\\u200c]{2,})(\\s+\\1)+(?![\\S])");

    /** Words that end in ه but take «ها» with no half-space in common writing would still be fine with one. */
    private static final String[] NO_HA_JOIN = {"آن", "این", "تن", "من", "او"};

    static boolean persian(String s) {
        return s != null && FA.matcher(s).find();
    }

    private static SharedPreferences sp(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c);
    }

    /** The full tidy for a finished sentence. */
    public static String clean(Context c, String raw) {
        if (raw == null) return "";
        SharedPreferences sp = sp(c);
        String s = raw.replace('ي', 'ی').replace('ك', 'ک');
        if (sp.getBoolean("km_asr_fillers", true)) {
            s = FILLER_FA.matcher(s).replaceAll("$1");
            s = FILLER_EN.matcher(s).replaceAll("$1");
        }
        if (sp.getBoolean("km_asr_dedupe", false)) s = DOUBLE.matcher(s).replaceAll("$1");
        if (persian(s)) {
            if (sp.getBoolean("km_asr_zwnj", true)) s = zwnj(s);
            if (sp.getBoolean("km_asr_fapunct", true)) s = s.replace(',', '،').replace('?', '؟').replace(';', '؛');
            if (sp.getBoolean("km_asr_fadigits", false)) s = faDigits(s);
        }
        s = s.replaceAll("[ \\t]{2,}", " ").replaceAll(" +([.،,؛;؟?!:])", "$1").trim();
        return s;
    }

    /** The light tidy for live text (it changes many times a second). */
    public static String cleanLive(Context c, String raw) {
        if (raw == null || raw.isEmpty()) return "";
        String s = raw.replace('ي', 'ی').replace('ك', 'ک');
        if (persian(s) && sp(c).getBoolean("km_asr_zwnj", true)) s = zwnj(s);
        return s;
    }

    static String zwnj(String s) {
        s = MI_PREFIX.matcher(s).replaceAll("$1$2" + ZWNJ);
        s = HE_SUFFIX.matcher(s).replaceAll("$1" + ZWNJ + "$2");
        Matcher m = HA_PLURAL.matcher(s);
        StringBuffer b = new StringBuffer();
        while (m.find()) {
            String w = m.group(1);
            boolean skip = false;
            for (String x : NO_HA_JOIN) if (w.endsWith(x) && w.length() == x.length()) skip = true;
            m.appendReplacement(b, Matcher.quoteReplacement(skip ? m.group(0) : w + ZWNJ + m.group(2)));
        }
        m.appendTail(b);
        s = b.toString();
        return s;
    }

    static String faDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            b.append(ch >= '0' && ch <= '9' ? (char) ('۰' + (ch - '0')) : ch);
        }
        return b.toString();
    }
}
