package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.PointF;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * 3.26: 100% offline geometric glide/swipe typing decoder (Persian & English).
 * Uses live NxLayout.Page key coordinates and NxDict frequency-ranked word lists — no native blobs or internet.
 */
public final class NxGlide {
    private NxGlide() {}

    static final int SAMPLES = 20;

    private static final class Scored {
        final String word;
        final double score;

        Scored(String w, double s) {
            word = w;
            score = s;
        }
    }

    /** Returns up to {@code max} candidate words matching the drawn swipe path on {@code page}. */
    public static List<String> decode(Context c, String lang, NxLayout.Page page, List<PointF> rawPath, int max) {
        List<String> out = new ArrayList<String>();
        if (c == null || page == null || rawPath == null || rawPath.size() < 4) return out;
        // Build character -> key center map from the live layout
        Map<Character, PointF> centers = new HashMap<Character, PointF>();
        float minX = Float.MAX_VALUE, maxX = -Float.MAX_VALUE, minY = Float.MAX_VALUE, maxY = -Float.MAX_VALUE;
        float avgKw = 0;
        int kc = 0;
        for (List<NxLayout.Key> row : page.rows) {
            for (NxLayout.Key k : row) {
                if (k.code != 0 || k.text == null || k.text.length() != 1) continue;
                char ch = Character.toLowerCase(k.text.charAt(0));
                if (!Character.isLetter(ch)) continue;
                float cx = k.x + k.kw * 0.5f;
                float cy = k.y + k.kh * 0.5f;
                centers.put(ch, new PointF(cx, cy));
                if (k.x < minX) minX = k.x;
                if (k.x + k.kw > maxX) maxX = k.x + k.kw;
                if (k.y < minY) minY = k.y;
                if (k.y + k.kh > maxY) maxY = k.y + k.kh;
                avgKw += k.kw;
                kc++;
            }
        }
        if (kc == 0 || maxX <= minX || maxY <= minY) return out;
        avgKw /= kc;
        float span = Math.max(maxX - minX, maxY - minY);

        // Resample touch path into SAMPLES equidistant points
        List<PointF> user = resample(rawPath, SAMPLES);
        if (user.isEmpty()) return out;
        PointF uStart = user.get(0);
        PointF uEnd = user.get(user.size() - 1);

        // Pre-compute near start and end key sets (generous radius so sloppy thumbs still hit)
        float endRad = avgKw * 1.45f;
        Set<Character> startKeys = nearKeys(centers, uStart.x, uStart.y, endRad);
        Set<Character> endKeys = nearKeys(centers, uEnd.x, uEnd.y, endRad);
        if (startKeys.isEmpty() || endKeys.isEmpty()) return out;

        // Also compute sequence of keys passed over (for subsequence bonus)
        StringBuilder passed = new StringBuilder();
        char lastCh = 0;
        for (PointF p : user) {
            char nk = nearestKey(centers, p.x, p.y, avgKw * 1.2f);
            if (nk != 0 && nk != lastCh) {
                passed.append(nk);
                lastCh = nk;
            }
        }
        int minLen = Math.max(2, Math.min(3, passed.length() - 1));
        int maxLen = Math.min(20, Math.max(8, passed.length() * 2 + 3));

        // Gather candidates from NxDict (learned + top base words)
        NxDict dict = NxDict.get(c);
        List<NxDict.WordFreq> cands = dict.swipeCandidates(lang, startKeys, endKeys, minLen, maxLen);
        List<Scored> scored = new ArrayList<Scored>();
        float[] px = new float[24];
        float[] py = new float[24];
        float[] rx = new float[SAMPLES];
        float[] ry = new float[SAMPLES];

        for (NxDict.WordFreq wf : cands) {
            String w = wf.word;
            if (ProfanityFilter.isBlocked(c, w)) continue;
            // Build deduplicated letter prototype coordinates
            int pn = 0;
            char prev = 0;
            boolean ok = true;
            for (int i = 0; i < w.length() && pn < px.length; i++) {
                char ch = Character.toLowerCase(w.charAt(i));
                if (ch == '\u200C' || ch == '\'') continue;
                if (ch == prev) continue;
                PointF kp = centers.get(ch);
                if (kp == null) { ok = false; break; }
                px[pn] = kp.x;
                py[pn] = kp.y;
                pn++;
                prev = ch;
            }
            if (!ok || pn < 2) continue;

            // Start & end proximity penalty
            double sd = dist(uStart.x, uStart.y, px[0], py[0]) / span;
            double ed = dist(uEnd.x, uEnd.y, px[pn - 1], py[pn - 1]) / span;
            if (sd > 0.24 || ed > 0.24) continue;

            // Resample candidate prototype to SAMPLES points and compare Euclidean distance
            resampleArrays(px, py, pn, rx, ry, SAMPLES);
            double sumD = 0;
            for (int i = 0; i < SAMPLES; i++) {
                sumD += dist(user.get(i).x, user.get(i).y, rx[i], ry[i]) / span;
            }
            double avgD = sumD / SAMPLES;

            // Subsequence penalty: count word prototype chars roughly aligned along user path
            int idx = 0;
            double miss = 0;
            for (int j = 0; j < pn; j++) {
                boolean found = false;
                for (int k = idx; k < SAMPLES; k++) {
                    if (dist(user.get(k).x, user.get(k).y, px[j], py[j]) <= avgKw * 1.15f) {
                        idx = k;
                        found = true;
                        break;
                    }
                }
                if (!found) miss += 1.0;
            }
            double missFrac = miss / pn;
            double freqBoost = Math.log10(Math.max(10L, wf.freq)) * 0.018;
            double total = avgD + sd * 0.7 + ed * 0.7 + missFrac * 0.22 - freqBoost;
            if (avgD < 0.26 && missFrac < 0.65) {
                scored.add(new Scored(wf.orig, total));
            }
        }
        Collections.sort(scored, new Comparator<Scored>() {
            @Override public int compare(Scored a, Scored b) {
                return Double.compare(a.score, b.score);
            }
        });
        for (Scored s : scored) {
            if (!out.contains(s.word)) out.add(s.word);
            if (out.size() >= max) break;
        }
        return out;
    }

    private static double dist(float x1, float y1, float x2, float y2) {
        double dx = x1 - x2, dy = y1 - y2;
        return Math.sqrt(dx * dx + dy * dy);
    }

    private static Set<Character> nearKeys(Map<Character, PointF> centers, float x, float y, float r) {
        Set<Character> out = new HashSet<Character>();
        double r2 = r * r;
        for (Map.Entry<Character, PointF> e : centers.entrySet()) {
            PointF p = e.getValue();
            double dx = p.x - x, dy = p.y - y;
            if (dx * dx + dy * dy <= r2) out.add(e.getKey());
        }
        return out;
    }

    private static char nearestKey(Map<Character, PointF> centers, float x, float y, float maxR) {
        char best = 0;
        double bestD2 = maxR * maxR;
        for (Map.Entry<Character, PointF> e : centers.entrySet()) {
            PointF p = e.getValue();
            double d2 = (p.x - x) * (p.x - x) + (p.y - y) * (p.y - y);
            if (d2 < bestD2) {
                bestD2 = d2;
                best = e.getKey();
            }
        }
        return best;
    }

    private static List<PointF> resample(List<PointF> pts, int n) {
        List<PointF> out = new ArrayList<PointF>(n);
        if (pts.isEmpty()) return out;
        double total = 0;
        for (int i = 1; i < pts.size(); i++) total += dist(pts.get(i - 1).x, pts.get(i - 1).y, pts.get(i).x, pts.get(i).y);
        if (total < 1e-3) return out;
        double step = total / (n - 1);
        out.add(new PointF(pts.get(0).x, pts.get(0).y));
        double D = 0;
        int i = 1;
        float px = pts.get(0).x, py = pts.get(0).y;
        while (i < pts.size() && out.size() < n) {
            float cx = pts.get(i).x, cy = pts.get(i).y;
            double d = dist(px, py, cx, cy);
            if (D + d >= step && d > 1e-5) {
                double t = (step - D) / d;
                float qx = (float) (px + t * (cx - px));
                float qy = (float) (py + t * (cy - py));
                out.add(new PointF(qx, qy));
                px = qx;
                py = qy;
                D = 0;
            } else {
                D += d;
                px = cx;
                py = cy;
                i++;
            }
        }
        while (out.size() < n) {
            PointF last = pts.get(pts.size() - 1);
            out.add(new PointF(last.x, last.y));
        }
        return out;
    }

    private static void resampleArrays(float[] sx, float[] sy, int sn, float[] dx, float[] dy, int n) {
        double total = 0;
        for (int i = 1; i < sn; i++) total += dist(sx[i - 1], sy[i - 1], sx[i], sy[i]);
        if (total < 1e-3) {
            for (int k = 0; k < n; k++) { dx[k] = sx[0]; dy[k] = sy[0]; }
            return;
        }
        double step = total / (n - 1);
        dx[0] = sx[0];
        dy[0] = sy[0];
        int out = 1;
        double D = 0;
        int i = 1;
        float px = sx[0], py = sy[0];
        while (i < sn && out < n) {
            float cx = sx[i], cy = sy[i];
            double d = dist(px, py, cx, cy);
            if (D + d >= step && d > 1e-5) {
                double t = (step - D) / d;
                float qx = (float) (px + t * (cx - px));
                float qy = (float) (py + t * (cy - py));
                dx[out] = qx;
                dy[out] = qy;
                out++;
                px = qx;
                py = qy;
                D = 0;
            } else {
                D += d;
                px = cx;
                py = cy;
                i++;
            }
        }
        while (out < n) {
            dx[out] = sx[sn - 1];
            dy[out] = sy[sn - 1];
            out++;
        }
    }
}
