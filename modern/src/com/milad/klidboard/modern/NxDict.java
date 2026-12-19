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
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 3.20 – word suggestions for Klid Board's own keyboard. Everything stays on the phone: words the user types are
 * learned (with how often), and English also has a built-in word list (assets/en_words.txt, public domain).
 * Suggestions for a prefix: learned words first (most used first), then built-in words (shortest first).
 * Nothing is learned in password fields or incognito.
 */
public final class NxDict {
    private static NxDict sInst;

    public static synchronized NxDict get(Context c) {
        if (sInst == null) sInst = new NxDict(c.getApplicationContext());
        return sInst;
    }

    private final Context app;
    private final Map<String, Map<String, Integer>> learned = new HashMap<String, Map<String, Integer>>();
    /** built-in words per language, sorted (lower-cased), with how common each one is. */
    private final Map<String, String[]> baseW = new HashMap<String, String[]>();
    private final Map<String, String[]> baseOrig = new HashMap<String, String[]>();
    private final Map<String, long[]> baseN = new HashMap<String, long[]>();
    private final Handler io;
    private boolean dirty;

    private NxDict(Context c) {
        app = c;
        HandlerThread t = new HandlerThread("nx-dict");
        t.start();
        io = new Handler(t.getLooper());
        io.post(new Runnable() {
            @Override public void run() {
                loadBase("fa");
                loadBase("en");
                load("fa");
                load("en");
            }
        });
    }

    /** assets/nx_<lang>.tsv: word<TAB>count, most common first (FrequencyWords, CC BY-SA 4.0). */
    private void loadBase(String lang) {
        final List<String[]> l = new ArrayList<String[]>(42000);
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(app.getAssets().open("nx_" + lang + ".tsv"), "UTF-8"));
            String s;
            while ((s = r.readLine()) != null) {
                int t = s.indexOf('\t');
                if (t > 0) l.add(new String[]{s.substring(0, t).toLowerCase(java.util.Locale.ROOT), s.substring(t + 1), s.substring(0, t)});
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
            try {
                n[i] = Long.parseLong(l.get(i)[1]);
            } catch (Throwable ignored) {
            }
        }
        synchronized (baseW) {
            baseW.put(lang, w);
            baseOrig.put(lang, o);
            baseN.put(lang, n);
        }
    }

    private File file(String lang) {
        return new File(app.getFilesDir(), "nx_words_" + lang + ".tsv");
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
                    try {
                        m.put(s.substring(0, t), Integer.parseInt(s.substring(t + 1)));
                    } catch (Throwable ignored) {
                    }
                }
                r.close();
            }
        } catch (Throwable ignored) {
        }
        synchronized (learned) {
            learned.put(lang, m);
        }
    }

    private Map<String, Integer> words(String lang) {
        synchronized (learned) {
            Map<String, Integer> m = learned.get(lang);
            if (m == null) learned.put(lang, m = new HashMap<String, Integer>());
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

    public void clear() {
        synchronized (learned) {
            learned.clear();
        }
        file("fa").delete();
        file("en").delete();
    }

    private final Runnable save = new Runnable() {
        @Override public void run() {
            if (!dirty) return;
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
                } catch (Throwable ignored) {
                }
            }
        }
    };

    /** Up to n completions of prefix (the prefix itself first when it is a known word and the user typed ≥2 letters). */
    public List<String> suggest(String lang, String prefix, int n) {
        List<String> out = new ArrayList<String>();
        if (prefix == null || prefix.isEmpty()) return out;
        final Map<String, Integer> m = words(lang);
        String lower = prefix.toLowerCase(java.util.Locale.ROOT);
        List<String> hits = new ArrayList<String>();
        synchronized (learned) {
            for (String w : m.keySet()) if (w.length() > prefix.length() && w.toLowerCase(java.util.Locale.ROOT).startsWith(lower)) hits.add(w);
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
                int i = java.util.Arrays.binarySearch(list, lower);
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
                    String c = matchCase(prefix, orig[j]);
                    if (!out.contains(c)) out.add(c);
                }
            }
        }
        return out;
    }

    public boolean known(String lang, String word) {
        if (word == null || word.isEmpty()) return false;
        if (words(lang).containsKey(word)) return true;
        String[] list;
        synchronized (baseW) {
            list = baseW.get(lang);
        }
        return list != null && java.util.Arrays.binarySearch(list, word.toLowerCase(java.util.Locale.ROOT)) >= 0;
    }

    private static String matchCase(String typed, String w) {
        if (typed.length() > 1 && typed.equals(typed.toUpperCase(java.util.Locale.ROOT)) && !typed.equals(typed.toLowerCase(java.util.Locale.ROOT)))
            return w.toUpperCase(java.util.Locale.ROOT);
        if (Character.isUpperCase(typed.charAt(0))) return Character.toUpperCase(w.charAt(0)) + w.substring(1);
        return w;
    }
}
