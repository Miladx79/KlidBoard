package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.WeakHashMap;

/**
 * App language (فارسی / English). Persian is the source language of every UI string; English comes from
 * assets/i18n_en.tsv (Persian TAB English). Activities, dialogs, toasts and the keyboard's own panels are
 * translated on the fly, so old smali screens and new Java screens both follow the setting.
 * Keyboard key labels and layouts are never touched (they are drawn on a canvas, not TextViews).
 */
public final class Lang {
    private Lang() {}

    public static final String KEY = "km_app_lang";
    private static Context sApp;
    private static volatile Boolean sEn;
    private static HashMap<String, String> sDict, sTpl;
    private static final HashMap<String, String> sCache = new HashMap<String, String>();
    private static final WeakHashMap<View, Boolean> sSkip = new WeakHashMap<View, Boolean>();
    private static final WeakHashMap<View, Boolean> sWatched = new WeakHashMap<View, Boolean>();
    private static SharedPreferences.OnSharedPreferenceChangeListener sPrefL;
    private static boolean sInit, sBusy;

    // ------------------------------------------------------------------ setting

    public static synchronized void init(Application app) {
        if (sInit || app == null) return;
        sInit = true;
        sApp = app.getApplicationContext();
        try {
            SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(sApp);
            sEn = "en".equals(sp.getString(KEY, "fa"));
            sPrefL = new SharedPreferences.OnSharedPreferenceChangeListener() {
                @Override public void onSharedPreferenceChanged(SharedPreferences p, String k) {
                    if (KEY.equals(k)) {
                        try {
                            sEn = "en".equals(p.getString(KEY, "fa"));
                        } catch (Throwable ignored) {
                        }
                    }
                }
            };
            sp.registerOnSharedPreferenceChangeListener(sPrefL);
        } catch (Throwable ignored) {
        }
        try {
            app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
                @Override public void onActivityCreated(Activity a, Bundle b) {
                    if (!en()) return;
                    try {
                        a.getWindow().getDecorView().setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
                    } catch (Throwable ignored) {
                    }
                }
                @Override public void onActivityStarted(Activity a) {}
                @Override public void onActivityResumed(final Activity a) {
                    try {
                        // 3.12: the new pages are drawn with checked colours; watching them re-walked the whole tree
                        // after every scroll (the lag while scrolling the settings)
                        String cn = a.getClass().getName();
                        if (!(cn.startsWith("com.milad.klidboard.modern.") || cn.endsWith("customize.Perf")))
                            ThemeGuard.watchScreen(a.getWindow().getDecorView());
                    } catch (Throwable ignored) {
                    }
                    try {
                        // 3.11: glass look for the old XML screens (after the first layout, so sizes are known)
                        a.getWindow().getDecorView().post(new Runnable() {
                            @Override public void run() {
                                Glass.legacy(a);
                            }
                        });
                    } catch (Throwable ignored) {
                    }
                    if (!en()) return;
                    try {
                        CharSequence title = a.getTitle();
                        if (title != null && hasFa(title)) a.setTitle(t(title.toString()));
                        watch(a.getWindow().getDecorView());
                    } catch (Throwable ignored) {
                    }
                }
                @Override public void onActivityPaused(Activity a) {}
                @Override public void onActivityStopped(Activity a) {}
                @Override public void onActivitySaveInstanceState(Activity a, Bundle b) {}
                @Override public void onActivityDestroyed(Activity a) {}
            });
        } catch (Throwable ignored) {
        }
    }

    private static Context ctx(Context c) {
        if (sApp == null && c != null) sApp = c.getApplicationContext();
        return sApp;
    }

    /** True when the UI should be English. */
    public static boolean en() {
        Boolean b = sEn;
        if (b == null) {
            try {
                Context c = sApp;
                if (c == null) return false;
                b = "en".equals(PreferenceManager.getDefaultSharedPreferences(c).getString(KEY, "fa"));
                sEn = b;
            } catch (Throwable t) {
                return false;
            }
        }
        return b;
    }

    public static boolean en(Context c) {
        ctx(c);
        return en();
    }

    public static String get(Context c) {
        return en(c) ? "en" : "fa";
    }

    public static void set(Context c, String lang) {
        ctx(c);
        String v = "en".equals(lang) ? "en" : "fa";
        sEn = "en".equals(v);
        try {
            PreferenceManager.getDefaultSharedPreferences(sApp).edit().putString(KEY, v).commit();
        } catch (Throwable ignored) {
        }
    }

    /** Marks a view (and everything under it) as content that must stay as written (previews, native names). */
    public static <V extends View> V keep(V v) {
        if (v != null) sSkip.put(v, Boolean.TRUE);
        return v;
    }

    // ------------------------------------------------------------------ dictionary

    static boolean hasFa(CharSequence s) {
        if (s == null) return false;
        for (int i = 0, n = s.length(); i < n; i++) {
            char ch = s.charAt(i);
            if ((ch >= 0x0600 && ch <= 0x06FF) || (ch >= 0xFB50 && ch <= 0xFEFF)) return true;
        }
        return false;
    }

    private static boolean isDigit(char c) {
        return (c >= '0' && c <= '9') || (c >= '\u06F0' && c <= '\u06F9') || (c >= '\u0660' && c <= '\u0669');
    }

    private static char latin(char c) {
        if (c >= '\u06F0' && c <= '\u06F9') return (char) ('0' + (c - '\u06F0'));
        if (c >= '\u0660' && c <= '\u0669') return (char) ('0' + (c - '\u0660'));
        if (c == '\u066B') return '.';
        return c;
    }

    /** Same string modulo Arabic/Persian letter variants and whitespace. */
    static String norm(String s) {
        StringBuilder b = new StringBuilder(s.length());
        boolean sp = false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '\u064A' || c == '\u0649') c = '\u06CC';
            else if (c == '\u0643') c = '\u06A9';
            if (Character.isWhitespace(c) || c == '\u00A0') {
                sp = true;
                continue;
            }
            if (sp && b.length() > 0) b.append(' ');
            sp = false;
            b.append(c);
        }
        return b.toString();
    }

    /** Replaces every number with '#'; the numbers (in Latin digits) go to out. */
    private static String numTemplate(String s, ArrayList<String> out) {
        StringBuilder b = new StringBuilder(s.length());
        int i = 0, n = s.length();
        while (i < n) {
            char c = s.charAt(i);
            if (isDigit(c)) {
                StringBuilder num = new StringBuilder();
                while (i < n) {
                    char d = s.charAt(i);
                    if (isDigit(d)) num.append(latin(d));
                    else if ((d == '.' || d == '\u066B' || d == ',' || d == '/') && i + 1 < n && isDigit(s.charAt(i + 1))) num.append(latin(d));
                    else break;
                    i++;
                }
                if (out != null) out.add(num.toString());
                b.append('#');
            } else {
                b.append(c);
                i++;
            }
        }
        return b.toString();
    }

    private static synchronized void load() {
        if (sDict != null) return;
        HashMap<String, String> d = new HashMap<String, String>(1400);
        HashMap<String, String> tp = new HashMap<String, String>(200);
        try {
            InputStream in = sApp.getAssets().open("i18n_en.tsv");
            BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                if (line.length() == 0 || line.charAt(0) == '#') continue;
                int tab = line.indexOf('\t');
                if (tab <= 0) continue;
                String fa = line.substring(0, tab).replace("\\n", "\n");
                String en = line.substring(tab + 1).replace("\\n", "\n");
                String k = norm(fa);
                if (!d.containsKey(k)) d.put(k, en);
                ArrayList<String> nums = new ArrayList<String>();
                String tk = numTemplate(k, nums);
                if (!nums.isEmpty()) {
                    ArrayList<String> en2 = new ArrayList<String>();
                    String tv = numTemplate(en, en2);
                    if (en2.size() == nums.size() && !tp.containsKey(tk)) tp.put(tk, tv);
                }
            }
            r.close();
        } catch (Throwable ignored) {
        }
        sTpl = tp;
        sDict = d;
    }

    private static boolean letter(char c) {
        return Character.isLetterOrDigit(c);
    }

    /** Core lookup: exact, then with decorations (emoji, ✓, punctuation) around it, then numbers as '#'. */
    private static String lookup(String s) {
        String k = norm(s);
        if (k.length() == 0) return null;
        String v = sDict.get(k);
        if (v != null) return v;
        // decorations around the text: "✨ فونت ساحل", "خطا:", "...!"
        int a = 0, z = k.length();
        while (a < z && !letter(k.charAt(a)) && k.charAt(a) != '«' && k.charAt(a) != '(') a++;
        while (z > a && !letter(k.charAt(z - 1)) && k.charAt(z - 1) != '»' && k.charAt(z - 1) != ')') z--;
        if (a > 0 || z < k.length()) {
            String core = k.substring(a, z);
            v = sDict.get(core);
            if (v != null) return k.substring(0, a) + v + latinDigits(k.substring(z));
        }
        // "... (جدید)"
        if (k.endsWith("(جدید)") && k.length() > 6) {
            String base = k.substring(0, k.length() - 6).trim();
            String bt = lookup(base);
            if (bt != null) return bt + " (new)";
        }
        // numbers
        ArrayList<String> nums = new ArrayList<String>();
        String tk = numTemplate(k, nums);
        if (!nums.isEmpty()) {
            String tv = sTpl.get(tk);
            if (tv == null) {
                tv = sDict.get(tk);
                if (tv == null) return null;
            }
            StringBuilder b = new StringBuilder();
            int ni = 0;
            for (int i = 0; i < tv.length(); i++) {
                char c = tv.charAt(i);
                if (c == '#' && ni < nums.size()) b.append(nums.get(ni++));
                else b.append(c);
            }
            return b.toString();
        }
        return null;
    }

    private static String latinDigits(String s) {
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) b.append(latin(s.charAt(i)));
        return b.toString();
    }

    /** Translates a UI string when the app is in English; otherwise returns it unchanged. */
    public static String t(String s) {
        if (s == null || !en() || !hasFa(s)) return s;
        try {
            if (sDict == null) {
                if (sApp == null) return s;
                load();
            }
            synchronized (sCache) {
                String c = sCache.get(s);
                if (c != null) return c;
            }
            String r = lookup(s);
            if (r == null && s.indexOf('\n') >= 0) {
                String[] lines = s.split("\n", -1);
                StringBuilder b = new StringBuilder();
                boolean any = false;
                for (int i = 0; i < lines.length; i++) {
                    if (i > 0) b.append('\n');
                    String l = lines[i];
                    String lt = hasFa(l) ? lookup(l) : null;
                    if (lt != null) any = true;
                    b.append(lt != null ? lt : l);
                }
                if (any) r = b.toString();
            }
            if (r == null) r = s;
            synchronized (sCache) {
                if (sCache.size() > 3000) sCache.clear();
                sCache.put(s, r);
            }
            return r;
        } catch (Throwable t) {
            return s;
        }
    }

    public static String t(Context c, String s) {
        ctx(c);
        return t(s);
    }

    public static CharSequence t(CharSequence s) {
        if (s == null || !en() || !hasFa(s)) return s;
        String r = t(s.toString());
        return r.equals(s.toString()) ? s : r;
    }

    /**
     * A string with dynamic parts. tpl is the Persian template with %s; in English the template comes from the
     * dictionary. String arguments are translated too (e.g. a category name).
     */
    /** Persian digits unless the app language is English. */
    public static String digits(String s) {
        if (en() || s == null) return s;
        StringBuilder b = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            b.append(c >= '0' && c <= '9' ? (char) ('۰' + (c - '0')) : c);
        }
        return b.toString();
    }

    public static String f(String tpl, Object... args) {
        boolean e = en();
        Object[] a = args == null ? new Object[0] : args.clone();
        String use = tpl;
        if (e) {
            try {
                if (sDict == null && sApp != null) load();
                String v = sDict == null ? null : sDict.get(norm(tpl));
                if (v != null) use = v;
                for (int i = 0; i < a.length; i++) {
                    if (a[i] instanceof String) a[i] = t((String) a[i]);
                    else if (a[i] instanceof CharSequence) a[i] = t(a[i].toString());
                }
            } catch (Throwable ignored) {
            }
        }
        try {
            return String.format(Locale.US, use, a);
        } catch (Throwable t) {
            try {
                return String.format(Locale.US, tpl, args);
            } catch (Throwable t2) {
                return tpl;
            }
        }
    }

    public static String[] arr(String[] a) {
        if (a == null || !en()) return a;
        String[] r = new String[a.length];
        for (int i = 0; i < a.length; i++) r[i] = t(a[i]);
        return r;
    }

    // ------------------------------------------------------------------ hooks (also called from patched smali)

    public static Toast toast(Context c, CharSequence s, int dur) {
        ctx(c);
        return Toast.makeText(c, t(s), dur);
    }

    public static void show(Dialog d) {
        d.show();
        dialog(d);
    }

    public static AlertDialog bShow(AlertDialog.Builder b) {
        AlertDialog d = b.show();
        dialog(d);
        return d;
    }

    /** Translates a dialog that is already showing, and keeps translating it while it changes. */
    public static void dialog(Dialog d) {
        try {
            if (d != null && d.getWindow() != null) ThemeGuard.watchScreen(d.getWindow().getDecorView());
        } catch (Throwable ignored) {
        }
        if (d == null || !en()) return;
        try {
            if (d.getWindow() != null) {
                View decor = d.getWindow().getDecorView();
                decor.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
                watch(decor);
            }
        } catch (Throwable ignored) {
        }
    }

    public static void popAt(PopupWindow p, View parent, int gravity, int x, int y) {
        KbFrame.fitPopup(p, x, y);
        try {
            LegacyStyle.apply(p.getContentView());
        } catch (Throwable ignored) {
        }
        try {
            ThemeGuard.repairLater(p.getContentView());
        } catch (Throwable ignored) {
        }
        try {
            if (en()) apply(p.getContentView());
        } catch (Throwable ignored) {
        }
        p.showAtLocation(parent, gravity, x, y);
        KbFrame.stretch(p, x, y);
    }

    /** One pass over a view tree (used for keyboard panels, which also show the user's own text). */
    public static void apply(View root) {
        if (root == null || !en()) return;
        ctx(root.getContext());
        try {
            walk(root, 0);
        } catch (Throwable ignored) {
        }
    }

    /** Translates a window's views now and again after every layout (lists, rebuilt pages, dialogs). */
    public static void watch(final View root) {
        if (root == null || !en()) return;
        apply(root);
        if (sWatched.containsKey(root)) return;
        sWatched.put(root, Boolean.TRUE);
        try {
            root.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
                @Override public void onGlobalLayout() {
                    if (sBusy || !en()) return;
                    sBusy = true;
                    try {
                        walk(root, 0);
                    } catch (Throwable ignored) {
                    } finally {
                        sBusy = false;
                    }
                }
            });
        } catch (Throwable ignored) {
        }
    }

    private static void walk(View v, int depth) {
        if (v == null || depth > 80 || sSkip.containsKey(v)) return;
        if (v instanceof TextView) text((TextView) v);
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0, n = g.getChildCount(); i < n; i++) walk(g.getChildAt(i), depth + 1);
        }
    }

    private static void text(TextView v) {
        CharSequence h = v.getHint();
        if (h != null && hasFa(h)) {
            String r = t(h.toString());
            if (!r.equals(h.toString())) v.setHint(r);
        }
        if (v instanceof EditText) return; // the user's own text
        CharSequence s = v.getText();
        if (s == null || s.length() == 0 || !hasFa(s)) return;
        String r = t(s.toString());
        if (r.equals(s.toString())) return;
        v.setText(r);
        int g = v.getGravity();
        int hg = g & Gravity.HORIZONTAL_GRAVITY_MASK;
        if (hg == Gravity.RIGHT) v.setGravity((g & ~Gravity.HORIZONTAL_GRAVITY_MASK) | Gravity.LEFT);
    }
}
