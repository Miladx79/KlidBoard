package com.milad.klidboard.modern;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * 3.20 / 3.26 – On-device dictionary, bigram next-word prediction, Autopilot character priors,
 * single-edit typo autocorrect, swipe-typing candidate lookup, and suggestion transparency.
 * Everything stays strictly on the device. Nothing is learned in password fields or incognito.
 */
public final class NxDict {
    private static NxDict sInst;

    public static synchronized NxDict get(Context c) {
        if (sInst == null) sInst = new NxDict(c.getApplicationContext());
        return sInst;
    }

    public static final class WordFreq {
        public final String word;
        public final String orig;
        public final long freq;

        WordFreq(String w, String o, long f) {
            word = w;
            orig = o;
            freq = f;
        }
    }

    private final Context app;
    private final Map<String, Map<String, Integer>> learned = new HashMap<String, Map<String, Integer>>();
    private final Map<String, Map<String, Map<String, Integer>>> bigrams = new HashMap<String, Map<String, Map<String, Integer>>>();
    private final Map<String, Map<String, String[]>> seedBigrams = new HashMap<String, Map<String, String[]>>();
    /** built-in words per language, sorted (lower-cased), with frequency. */
    private final Map<String, String[]> baseW = new HashMap<String, String[]>();
    private final Map<String, String[]> baseOrig = new HashMap<String, String[]>();
    private final Map<String, long[]> baseN = new HashMap<String, long[]>();
    /** Top-frequency subset (first 9000 words) for instant swipe & typo correction. */
    private final Map<String, WordFreq[]> topSwipe = new HashMap<String, WordFreq[]>();
    private final Handler io;
    private volatile boolean dirty;
    private volatile boolean biDirty;

    private NxDict(Context c) {
        app = c;
        initSeedBigrams();
        HandlerThread t = new HandlerThread("nx-dict");
        t.start();
        io = new Handler(t.getLooper());
        io.post(new Runnable() {
            @Override public void run() {
                loadBase("fa");
                loadBase("en");
                load("fa");
                load("en");
                loadBigrams("fa");
                loadBigrams("en");
            }
        });
    }

    private void initSeedBigrams() {
        Map<String, String[]> fa = new HashMap<String, String[]>();
        fa.put("سلام", new String[]{"خوبی", "عزیزم", "دوست"});
        fa.put("خوبی", new String[]{"چخبر", "داداش", "دوست"});
        fa.put("صبح", new String[]{"بخیر", "زود", "شنبه"});
        fa.put("شب", new String[]{"بخیر", "خوش", "جمعه"});
        fa.put("وقت", new String[]{"بخیر", "دارم", "کردم"});
        fa.put("ممنون", new String[]{"از", "عزیزم", "که"});
        fa.put("خیلی", new String[]{"ممنون", "خوب", "زیاد"});
        fa.put("چطور", new String[]{"میشه", "هستی", "این"});
        fa.put("ان", new String[]{"شاءالله", "که", "هم"});
        fa.put("من", new String[]{"الان", "دارم", "میام"});
        fa.put("تو", new String[]{"کجایی", "خوبی", "هم"});
        fa.put("الان", new String[]{"دارم", "میام", "کجایی"});
        fa.put("می", new String[]{"خوام", "شه", "تونم"});
        fa.put("نمی", new String[]{"دونم", "تونم", "شه"});
        fa.put("انجام", new String[]{"میدم", "بدم", "شد"});
        fa.put("فردا", new String[]{"صبح", "میام", "ببینیمت"});
        fa.put("لطف", new String[]{"کن", "کردی", "دارید"});
        fa.put("خواهش", new String[]{"میکنم", "دارم", "کنم"});
        fa.put("چشم", new String[]{"حتما", "الان", "عزیزم"});
        fa.put("باشه", new String[]{"حتما", "ممنون", "الان"});
        fa.put("شماره", new String[]{"کارت", "موبایل", "تماس"});
        fa.put("کد", new String[]{"ملی", "تایید", "پستی"});
        fa.put("مبلغ", new String[]{"تومان", "ریال", "کل"});
        fa.put("دوستت", new String[]{"دارم", "عزیزم", "خیلی"});
        fa.put("عیدت", new String[]{"مبارک", "قشنگ", "خوش"});
        fa.put("تولدت", new String[]{"مبارک", "عزیزم", "خوش"});
        seedBigrams.put("fa", fa);

        Map<String, String[]> en = new HashMap<String, String[]>();
        en.put("i", new String[]{"am", "have", "will"});
        en.put("i'm", new String[]{"going", "not", "so"});
        en.put("how", new String[]{"are", "about", "much"});
        en.put("thank", new String[]{"you", "god", "you!"});
        en.put("thanks", new String[]{"a", "for", "so"});
        en.put("good", new String[]{"morning", "night", "idea"});
        en.put("see", new String[]{"you", "it", "the"});
        en.put("on", new String[]{"my", "the", "your"});
        en.put("let", new String[]{"me", "us", "it"});
        en.put("can", new String[]{"you", "i", "we"});
        en.put("do", new String[]{"you", "not", "it"});
        en.put("what", new String[]{"is", "are", "do"});
        en.put("you", new String[]{"are", "can", "have"});
        en.put("please", new String[]{"send", "let", "check"});
        en.put("sorry", new String[]{"for", "i", "about"});
        en.put("have", new String[]{"a", "been", "to"});
        en.put("will", new String[]{"be", "do", "send"});
        en.put("going", new String[]{"to", "on", "out"});
        en.put("looking", new String[]{"forward", "for", "at"});
        seedBigrams.put("en", en);
    }

    /** assets/nx_<lang>.tsv: word<TAB>count, most common first (FrequencyWords, CC BY-SA 4.0). */
    private void loadBase(String lang) {
        final List<String[]> l = new ArrayList<String[]>(42000);
        final List<WordFreq> top = new ArrayList<WordFreq>(9500);
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(app.getAssets().open("nx_" + lang + ".tsv"), "UTF-8"));
            String s;
            while ((s = r.readLine()) != null) {
                int t = s.indexOf('\t');
                if (t <= 0) continue;
                String orig = s.substring(0, t);
                String lo = orig.toLowerCase(Locale.ROOT);
                String cntS = s.substring(t + 1);
                l.add(new String[]{lo, cntS, orig});
                if (top.size() < 9000 && orig.length() >= 2 && orig.length() <= 18) {
                    long f = 0;
                    try { f = Long.parseLong(cntS); } catch (Throwable ignored) {}
                    top.add(new WordFreq(lo, orig, f));
                }
            }
            r.close();
        } catch (Throwable ignored) {
        }
        Collections.sort(l, new Comparator<String[]>() {
            @Override public int compare(String[] a, String[] b) {
                return a[0].compareTo(b[0]);
            }
        });
        String[] w = new String[l.size()], o = new String[l.size()];
        long[] n = new long[l.size()];
        for (int i = 0; i < l.size(); i++) {
            w[i] = l.get(i)[0];
            o[i] = l.get(i)[2];
            try { n[i] = Long.parseLong(l.get(i)[1]); } catch (Throwable ignored) {}
        }
        synchronized (baseW) {
            baseW.put(lang, w);
            baseOrig.put(lang, o);
            baseN.put(lang, n);
            topSwipe.put(lang, top.toArray(new WordFreq[0]));
        }
    }

    private File file(String lang) {
        return new File(app.getFilesDir(), "nx_words_" + lang + ".tsv");
    }

    private File biFile(String lang) {
        return new File(app.getFilesDir(), "nx_bigrams_" + lang + ".tsv");
    }

    private void load(String lang) {
        Map<String, Integer> m = new HashMap<String, Integer>();
        try {
            File f = file(lang);
            if (f.exists()) {
                BufferedReader r = new BufferedReader(new FileReader(f));
                String s;
                while ((s = r.readLine()) != null) {
                    int t = s.indexOf('\t');
                    if (t <= 0) continue;
                    try { m.put(s.substring(0, t), Integer.parseInt(s.substring(t + 1))); } catch (Throwable ignored) {}
                }
                r.close();
            }
        } catch (Throwable ignored) {
        }
        synchronized (learned) {
            learned.put(lang, m);
        }
    }

    private void loadBigrams(String lang) {
        Map<String, Map<String, Integer>> map = new HashMap<String, Map<String, Integer>>();
        try {
            File f = biFile(lang);
            if (f.exists()) {
                BufferedReader r = new BufferedReader(new FileReader(f));
                String s;
                while ((s = r.readLine()) != null) {
                    String[] p = s.split("\t");
                    if (p.length != 3) continue;
                    try {
                        int c = Integer.parseInt(p[2]);
                        Map<String, Integer> inner = map.get(p[0]);
                        if (inner == null) map.put(p[0], inner = new HashMap<String, Integer>());
                        inner.put(p[1], c);
                    } catch (Throwable ignored) {}
                }
                r.close();
            }
        } catch (Throwable ignored) {
        }
        synchronized (bigrams) {
            bigrams.put(lang, map);
        }
    }

    private Map<String, Integer> words(String lang) {
        synchronized (learned) {
            Map<String, Integer> m = learned.get(lang);
            if (m == null) learned.put(lang, m = new HashMap<String, Integer>());
            return m;
        }
    }

    private Map<String, Map<String, Integer>> biMap(String lang) {
        synchronized (bigrams) {
            Map<String, Map<String, Integer>> m = bigrams.get(lang);
            if (m == null) bigrams.put(lang, m = new HashMap<String, Map<String, Integer>>());
            return m;
        }
    }

    static String clean(String w) {
        if (w == null) return "";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < w.length(); i++) {
            char c = w.charAt(i);
            if (Character.isLetter(c) || c == '\u200C' || c == '\'' || (c >= 0x064B && c <= 0x0652)) b.append(c);
        }
        return b.toString();
    }

    public void learn(String lang, String word) {
        final String w = clean(word);
        if (w.length() < 2 || w.length() > 32) return;
        Map<String, Integer> m = words(lang);
        synchronized (learned) {
            Integer n = m.get(w);
            m.put(w, n == null ? 1 : n + 1);
            dirty = true;
        }
        io.removeCallbacks(save);
        io.postDelayed(save, 4000);
    }

    public void learnBigram(String lang, String prev, String next) {
        String p = clean(prev).toLowerCase(Locale.ROOT);
        String n = clean(next);
        if (p.length() < 1 || n.length() < 2 || p.length() > 32 || n.length() > 32) return;
        Map<String, Map<String, Integer>> bm = biMap(lang);
        synchronized (bigrams) {
            Map<String, Integer> inner = bm.get(p);
            if (inner == null) {
                if (bm.size() > 6000) return;
                bm.put(p, inner = new HashMap<String, Integer>());
            }
            if (inner.size() > 24 && !inner.containsKey(n)) return;
            Integer cur = inner.get(n);
            inner.put(n, cur == null ? 1 : cur + 1);
            biDirty = true;
        }
        io.removeCallbacks(save);
        io.postDelayed(save, 4000);
    }

    public void forget(String lang, String word) {
        synchronized (learned) {
            words(lang).remove(word);
            dirty = true;
        }
        io.removeCallbacks(save);
        io.postDelayed(save, 1000);
    }

    public int count(String lang) {
        return words(lang).size();
    }

    public List<Map.Entry<String, Integer>> allLearned(String lang) {
        List<Map.Entry<String, Integer>> out;
        synchronized (learned) {
            out = new ArrayList<Map.Entry<String, Integer>>(words(lang).entrySet());
        }
        Collections.sort(out, new Comparator<Map.Entry<String, Integer>>() {
            @Override public int compare(Map.Entry<String, Integer> a, Map.Entry<String, Integer> b) {
                return b.getValue().compareTo(a.getValue());
            }
        });
        return out;
    }

    public void clearBigrams() {
        synchronized (bigrams) {
            bigrams.clear();
        }
        biFile("fa").delete();
        biFile("en").delete();
    }

    public void clear() {
        synchronized (learned) {
            learned.clear();
        }
        file("fa").delete();
        file("en").delete();
        clearBigrams();
    }

    private final Runnable save = new Runnable() {
        @Override public void run() {
            if (dirty) {
                dirty = false;
                for (String lang : new String[]{"fa", "en"}) {
                    Map<String, Integer> copy;
                    synchronized (learned) {
                        copy = new HashMap<String, Integer>(words(lang));
                    }
                    try {
                        File f = file(lang), tmp = new File(f.getPath() + ".tmp");
                        Writer w = new OutputStreamWriter(new FileOutputStream(tmp), "UTF-8");
                        for (Map.Entry<String, Integer> e : copy.entrySet()) w.write(e.getKey() + "\t" + e.getValue() + "\n");
                        w.close();
                        tmp.renameTo(f);
                    } catch (Throwable ignored) {}
                }
            }
            if (biDirty) {
                biDirty = false;
                for (String lang : new String[]{"fa", "en"}) {
                    Map<String, Map<String, Integer>> copy = new HashMap<String, Map<String, Integer>>();
                    synchronized (bigrams) {
                        for (Map.Entry<String, Map<String, Integer>> e : biMap(lang).entrySet()) {
                            copy.put(e.getKey(), new HashMap<String, Integer>(e.getValue()));
                        }
                    }
                    try {
                        File f = biFile(lang), tmp = new File(f.getPath() + ".tmp");
                        Writer w = new OutputStreamWriter(new FileOutputStream(tmp), "UTF-8");
                        for (Map.Entry<String, Map<String, Integer>> e : copy.entrySet()) {
                            for (Map.Entry<String, Integer> e2 : e.getValue().entrySet()) {
                                w.write(e.getKey() + "\t" + e2.getKey() + "\t" + e2.getValue() + "\n");
                            }
                        }
                        w.close();
                        tmp.renameTo(f);
                    } catch (Throwable ignored) {}
                }
            }
        }
    };

    /** Up to n next-word predictions following {@code prevWord} (learned bigrams first, then built-in seeds). */
    public List<String> nextWords(String lang, String prevWord, int n) {
        List<String> out = new ArrayList<String>();
        if (prevWord == null || prevWord.trim().isEmpty()) return out;
        String p = clean(prevWord).toLowerCase(Locale.ROOT);
        if (p.isEmpty()) return out;
        final Map<String, Integer> inner;
        synchronized (bigrams) {
            Map<String, Integer> m = biMap(lang).get(p);
            inner = m == null ? null : new HashMap<String, Integer>(m);
        }
        if (inner != null && !inner.isEmpty()) {
            List<String> keys = new ArrayList<String>(inner.keySet());
            Collections.sort(keys, new Comparator<String>() {
                @Override public int compare(String a, String b) {
                    return inner.get(b).compareTo(inner.get(a));
                }
            });
            for (String k : keys) {
                if (out.size() >= n) break;
                if (!ProfanityFilter.isBlocked(app, k)) out.add(k);
            }
        }
        if (out.size() < n) {
            Map<String, String[]> seeds = seedBigrams.get(lang);
            String[] arr = seeds == null ? null : seeds.get(p);
            if (arr != null) {
                for (String k : arr) {
                    if (out.size() >= n) break;
                    if (!out.contains(k) && !ProfanityFilter.isBlocked(app, k)) out.add(k);
                }
            }
        }
        return out;
    }

    /** Autopilot: character probability weights (0..1) for the next letter after {@code prefix}. */
    public Map<Character, Float> nextChars(String lang, String prefix) {
        Map<Character, Float> weights = new HashMap<Character, Float>();
        if (prefix == null || prefix.isEmpty()) return weights;
        String lower = prefix.toLowerCase(Locale.ROOT);
        int plen = lower.length();
        float maxW = 0f;
        // Learned words count heavily
        synchronized (learned) {
            for (Map.Entry<String, Integer> e : words(lang).entrySet()) {
                String k = e.getKey().toLowerCase(Locale.ROOT);
                if (k.length() > plen && k.startsWith(lower)) {
                    char ch = k.charAt(plen);
                    float v = (weights.containsKey(ch) ? weights.get(ch) : 0f) + (e.getValue() * 5000f);
                    weights.put(ch, v);
                    if (v > maxW) maxW = v;
                }
            }
        }
        String[] list;
        long[] cnt;
        synchronized (baseW) {
            list = baseW.get(lang);
            cnt = baseN.get(lang);
        }
        if (list != null) {
            int i = Arrays.binarySearch(list, lower);
            if (i < 0) i = -i - 1;
            for (int j = i; j < list.length && j < i + 300; j++) {
                if (!list[j].startsWith(lower)) break;
                if (list[j].length() > plen) {
                    char ch = list[j].charAt(plen);
                    float v = (weights.containsKey(ch) ? weights.get(ch) : 0f) + cnt[j];
                    weights.put(ch, v);
                    if (v > maxW) maxW = v;
                }
            }
        }
        if (maxW > 0f) {
            for (Map.Entry<Character, Float> e : weights.entrySet()) {
                e.setValue(e.getValue() / maxW);
            }
        }
        return weights;
    }

    /** Up to n completions of prefix (learned words first, then built-in frequency words). */
    public List<String> suggest(String lang, String prefix, int n) {
        List<String> out = new ArrayList<String>();
        if (prefix == null || prefix.isEmpty()) return out;
        final Map<String, Integer> m = words(lang);
        String lower = prefix.toLowerCase(Locale.ROOT);
        List<String> hits = new ArrayList<String>();
        synchronized (learned) {
            for (String w : m.keySet()) {
                if (w.length() > prefix.length() && w.toLowerCase(Locale.ROOT).startsWith(lower) && !ProfanityFilter.isBlocked(app, w)) {
                    hits.add(w);
                }
            }
        }
        Collections.sort(hits, new Comparator<String>() {
            @Override public int compare(String a, String b) {
                Integer x = m.get(a), y = m.get(b);
                int d = (y == null ? 0 : y) - (x == null ? 0 : x);
                return d != 0 ? d : a.length() - b.length();
            }
        });
        for (String w : hits) {
            if (out.size() >= n) break;
            out.add(matchCase(prefix, w));
        }
        if (out.size() < n) {
            String[] list, orig;
            long[] cnt;
            synchronized (baseW) {
                list = baseW.get(lang);
                orig = baseOrig.get(lang);
                cnt = baseN.get(lang);
            }
            if (list != null) {
                int i = Arrays.binarySearch(list, lower);
                if (i < 0) i = -i - 1;
                final List<Integer> idx = new ArrayList<Integer>();
                for (int j = i; j < list.length && idx.size() < 400; j++) {
                    if (!list[j].startsWith(lower)) break;
                    if (list[j].length() > lower.length()) idx.add(j);
                }
                final long[] cc = cnt;
                Collections.sort(idx, new Comparator<Integer>() {
                    @Override public int compare(Integer a, Integer b) {
                        return Long.compare(cc[b], cc[a]);
                    }
                });
                for (int j : idx) {
                    if (out.size() >= n) break;
                    if (ProfanityFilter.isBlocked(app, orig[j])) continue;
                    String c = matchCase(prefix, orig[j]);
                    if (!out.contains(c)) out.add(c);
                }
            }
        }
        return out;
    }

    /** Single-edit / adjacent transposition typo correction (returns null if word is already known or no confident hit). */
    public String correct(String lang, String word) {
        if (word == null || word.length() < 3 || word.length() > 16) return null;
        if (known(lang, word)) return null;
        String lo = word.toLowerCase(Locale.ROOT);
        WordFreq[] top;
        synchronized (baseW) {
            top = topSwipe.get(lang);
        }
        if (top == null) return null;
        String best = null;
        long bestFreq = 0;
        for (WordFreq wf : top) {
            if (Math.abs(wf.word.length() - lo.length()) > 1) continue;
            if (wf.word.charAt(0) != lo.charAt(0) && wf.word.charAt(wf.word.length() - 1) != lo.charAt(lo.length() - 1)) continue;
            if (isEdit1(lo, wf.word) && wf.freq > bestFreq && !ProfanityFilter.isBlocked(app, wf.orig)) {
                bestFreq = wf.freq;
                best = wf.orig;
            }
        }
        return best == null ? null : matchCase(word, best);
    }

    private static boolean isEdit1(String a, String b) {
        int la = a.length(), lb = b.length();
        if (Math.abs(la - lb) > 1) return false;
        if (la == lb) {
            int diff = 0, i1 = -1, i2 = -1;
            for (int i = 0; i < la; i++) {
                if (a.charAt(i) != b.charAt(i)) {
                    diff++;
                    if (diff == 1) i1 = i;
                    else if (diff == 2) i2 = i;
                    else return false;
                }
            }
            if (diff == 1) return true;
            return diff == 2 && i2 == i1 + 1 && a.charAt(i1) == b.charAt(i2) && a.charAt(i2) == b.charAt(i1);
        }
        String s = la < lb ? a : b;
        String l = la < lb ? b : a;
        int i = 0, j = 0;
        boolean skipped = false;
        while (i < s.length() && j < l.length()) {
            if (s.charAt(i) == l.charAt(j)) { i++; j++; }
            else if (!skipped) { skipped = true; j++; }
            else return false;
        }
        return true;
    }

    /** Fast candidate filter for NxGlide geometric swipe typing. */
    public List<WordFreq> swipeCandidates(String lang, Set<Character> startKeys, Set<Character> endKeys, int minLen, int maxLen) {
        List<WordFreq> out = new ArrayList<WordFreq>(300);
        synchronized (learned) {
            for (Map.Entry<String, Integer> e : words(lang).entrySet()) {
                String lo = e.getKey().toLowerCase(Locale.ROOT);
                if (lo.length() < minLen || lo.length() > maxLen) continue;
                if (!startKeys.contains(lo.charAt(0)) || !endKeys.contains(lo.charAt(lo.length() - 1))) continue;
                out.add(new WordFreq(lo, e.getKey(), Math.max(50000L, e.getValue() * 100000L)));
            }
        }
        WordFreq[] top;
        synchronized (baseW) {
            top = topSwipe.get(lang);
        }
        if (top != null) {
            for (WordFreq wf : top) {
                if (wf.word.length() < minLen || wf.word.length() > maxLen) continue;
                if (!startKeys.contains(wf.word.charAt(0)) || !endKeys.contains(wf.word.charAt(wf.word.length() - 1))) continue;
                out.add(wf);
                if (out.size() >= 650) break;
            }
        }
        return out;
    }

    /** Transparency explanation shown on long-press of a suggestion chip (inspired by CleverKeys). */
    public String explain(String lang, String typed, String suggestion) {
        if (suggestion == null || suggestion.isEmpty()) return "";
        Integer lc;
        synchronized (learned) {
            lc = words(lang).get(suggestion);
        }
        if (lc != null) return Lang.f("یادگرفته‌شده (%s بار استفاده)", Lang.digits(String.valueOf(lc)));
        if (typed == null || typed.isEmpty()) return Lang.t("پیش‌بینی کلمه بعدی (Bigram)");
        String[] list;
        long[] cnt;
        synchronized (baseW) {
            list = baseW.get(lang);
            cnt = baseN.get(lang);
        }
        if (list != null) {
            int i = Arrays.binarySearch(list, suggestion.toLowerCase(Locale.ROOT));
            if (i >= 0) return Lang.f("فرهنگ پایه (بسامد: %s)", Lang.digits(String.valueOf(cnt[i])));
        }
        return Lang.t("پیشنهاد هوشمند");
    }

    public boolean known(String lang, String word) {
        if (word == null || word.isEmpty()) return false;
        if (words(lang).containsKey(word)) return true;
        String[] list;
        synchronized (baseW) {
            list = baseW.get(lang);
        }
        return list != null && Arrays.binarySearch(list, word.toLowerCase(Locale.ROOT)) >= 0;
    }

    private static String matchCase(String typed, String w) {
        if (typed.length() > 1 && typed.equals(typed.toUpperCase(Locale.ROOT)) && !typed.equals(typed.toLowerCase(Locale.ROOT)))
            return w.toUpperCase(Locale.ROOT);
        if (Character.isUpperCase(typed.charAt(0))) return Character.toUpperCase(w.charAt(0)) + w.substring(1);
        return w;
    }
}
