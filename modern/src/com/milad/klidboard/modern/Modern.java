package com.milad.klidboard.modern;

import android.app.Application;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.os.PersistableBundle;
import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import java.io.InputStream;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.InputMethodService;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.EditorInfo;
import android.text.InputType;
import android.preference.PreferenceManager;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.lang.ref.WeakReference;

import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Entry points for the KlidBoard modernization layer.
 * Called from patched smali of the original app.
 */
public final class Modern {
    private Modern() {}

    private static boolean sCrashHandlerInstalled;
    private static ClipboardManager.OnPrimaryClipChangedListener sClipListener;

    /** Replaces the old ApplicationLoader logic (native anti-tamper + ACRA + Pushe). */
    /** 3.15: the application context, for helpers outside the keyboard (Finglish word list). */
    static volatile Context sApp;

    public static void onAppCreate(Application app) {
        sApp = app;
        installCrashLogger(app);
        try { Lang.init(app); } catch (Throwable ignored) {}
        try { AppLock.init(app); } catch (Throwable ignored) {}
        try {
            // 3.10.1: Vazirmatn (index 10, see ModernFonts) is the key font on a fresh install
            android.content.SharedPreferences sp = android.preference.PreferenceManager.getDefaultSharedPreferences(app);
            if (!sp.contains("mkeyfont")) sp.edit().putInt("mkeyfont", 10).apply();
        } catch (Throwable ignored) {}
        try { TestHook.register(app); } catch (Throwable ignored) {}
    }

    /** Keeps the last crash in files/last_crash.txt so it can be shown/shared from settings. */
    public static synchronized void installCrashLogger(final Context ctx) {
        if (sCrashHandlerInstalled) return;
        sCrashHandlerInstalled = true;
        final Context app = ctx.getApplicationContext();
        final Thread.UncaughtExceptionHandler prev = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                try {
                    StringWriter sw = new StringWriter();
                    PrintWriter pw = new PrintWriter(sw);
                    pw.println("Klid Board crash " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date()));
                    pw.println("Android " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT + "), " + Build.MANUFACTURER + " " + Build.MODEL);
                    pw.println("Thread: " + t.getName());
                    e.printStackTrace(pw);
                    pw.flush();
                    FileOutputStream fos = new FileOutputStream(new File(app.getFilesDir(), "last_crash.txt"));
                    fos.write(sw.toString().getBytes("UTF-8"));
                    fos.close();
                } catch (Throwable ignored) {
                }
                if (prev != null) prev.uncaughtException(t, e);
            }
        });
    }

    /**
     * Modern, crash-safe clipboard history. Replaces the old CPActionListener body, which crashed on
     * Android 10+ (getText() can be null) and tried to restart itself from the background.
     * Stores into the same "ClipBoard" prefs (cp_1..cp_100) the original UI reads.
     */
    public static synchronized void startClipboardWatcher(Context ctx) {
        if (sClipListener != null) return;
        final Context app = ctx.getApplicationContext();
        final ClipboardManager cm = (ClipboardManager) app.getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm == null) return;
        sClipListener = new ClipboardManager.OnPrimaryClipChangedListener() {
            @Override
            public void onPrimaryClipChanged() {
                try {
                    saveClip(app, cm, true);
                } catch (Throwable ignored) {
                }
            }
        };
        try {
            cm.addPrimaryClipChangedListener(sClipListener);
        } catch (Throwable t) {
            sClipListener = null;
        }
    }

    private static volatile long sClipAt;

    /** 3.22.1: the new keyboard saves whatever is on the clipboard when it opens (copies made while no listener ran). */
    public static void syncClip(Context ctx) {
        try {
            Context app = ctx.getApplicationContext();
            ClipboardManager cm = (ClipboardManager) app.getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip()) return;
            ClipDescription d = cm.getPrimaryClipDescription();
            long ts = d != null && Build.VERSION.SDK_INT >= 26 ? d.getTimestamp() : 0;
            SharedPreferences sp = app.getSharedPreferences("ClipBoard", 0);
            if (ts != 0 && ts == sp.getLong("km_sync_ts", 0)) return; // seen (and maybe deleted by the user) already
            sp.edit().putLong("km_sync_ts", ts).apply();
            saveClip(app, cm, false);
        } catch (Throwable ignored) {
        }
    }

    /** ms since the last copy seen by the clipboard watcher (Long.MAX_VALUE when none). */
    static long clipAge() {
        return sClipAt == 0 ? Long.MAX_VALUE : SystemClock.elapsedRealtime() - sClipAt;
    }

    private static void saveClip(Context app, ClipboardManager cm, boolean fresh) {
        if (fresh) sClipAt = SystemClock.elapsedRealtime();
        if (manualIncognito(app)) return;
        ClipData clip = cm.getPrimaryClip();
        if (clip == null || clip.getItemCount() == 0) return;
        ClipDescription desc = clip.getDescription();
        if (desc != null && Build.VERSION.SDK_INT >= 24) {
            PersistableBundle extras = desc.getExtras();
            // Android 13+: apps mark passwords/OTPs as sensitive – never store them.
            if (extras != null && (extras.getBoolean("android.content.extra.IS_SENSITIVE", false))) return;
        }
        CharSequence cs = clip.getItemAt(0).coerceToText(app);
        if (cs == null) return;
        String text = cs.toString();
        if (text.trim().length() == 0) return;
        // 3.26: per-app clipboard disable profile
        if (AppProfiles.clipDisabledForCurrent()) return;
        // 3.26: private clipboard mode keeps secrets in RAM for 5m and clears system primary clip
        if (PrivateClip.capture(app, cm, text)) return;
        SharedPreferences sp = app.getSharedPreferences("ClipBoard", 0);
        if (text.equals(sp.getString("cp_1", ""))) return;
        String[] old = new String[100];
        for (int i = 1; i <= 100; i++) old[i - 1] = sp.getString("cp_" + i, "");
        SharedPreferences.Editor ed = sp.edit();
        ed.putString("cp_1", text);
        int w = 2;
        for (int i = 0; i < 100 && w <= 100; i++) {
            if (text.equals(old[i])) continue; // drop the duplicate further down
            ed.putString("cp_" + w, old[i]);
            w++;
        }
        while (w <= 100) { ed.putString("cp_" + w, ""); w++; }
        ed.apply();
        ClipPanel.stamp(app, text);
    }

    /**
     * Colors the navigation bar under the keyboard like the keyboard itself (Android 8+),
     * so gesture/3-button navigation blends in instead of showing a black or white strip.
     */
    public static void onKeyboardShown(InputMethodService ims, View kb) {
        TestHook.attach(ims, kb);
        try {
            ClipPanel.closeIfOpen();
            VoicePanel.closeIfOpen();
        } catch (Throwable ignored) {
        }
        try {
            AppLock.onKeyboardShown(ims);
        } catch (Throwable ignored) {
        }
        try {
            startClipboardWatcher(ims);
            try {
                ClipChip.maybeShow(ims);
            } catch (Throwable ignored) {
            }
            try {
                OneHand.apply(sKbFrame == null ? null : sKbFrame.get());
            } catch (Throwable ignored) {
            }
            try {
                FrameLayout bh = sBarHolder.get();
                boolean barOn = PreferenceManager.getDefaultSharedPreferences(ims).getBoolean("sbarenable", true);
                if (bh != null && bh.getChildCount() == 0 && sLastBar != null && barOn) setBar(ims, sLastBar);
                if (bh != null && bh.getChildCount() > 0 && barOn && isSmartBar(bh.getChildAt(0))) bh.setVisibility(View.VISIBLE);
                if (bh != null && bh.getChildCount() > 0) {
                    tintQuickFill(bh.getChildAt(0));
                    BarOrder.apply(bh.getChildAt(0));
                    IconPack.apply(bh.getChildAt(0));
                    ThemeGuard.styleBar(bh.getChildAt(0));
                }
            } catch (Throwable ignored) {
            }
            if (kb != null) {
                final View fkb = kb;
                KeyStyle.apply(kb);
                ThemeGuard.onKeyboard(kb);
                kb.post(new Runnable() {
                    @Override public void run() {
                        ThemeGuard.onKeyboard(fkb);
                        FrameLayout bh2 = sBarHolder.get();
                        if (bh2 != null && bh2.getChildCount() > 0) ThemeGuard.styleBar(bh2.getChildAt(0));
                    }
                });
            }
            if (Build.VERSION.SDK_INT < 26 || kb == null) return;
            Dialog d = ims.getWindow();
            Window w = d == null ? null : d.getWindow();
            if (w == null) return;
            int color = sampleColor(kb);
            if (color == 0) return;
            w.setNavigationBarColor(color | 0xFF000000);
            View decor = w.getDecorView();
            int flags = decor.getSystemUiVisibility();
            boolean light = luminance(color) > 0.6;
            if (light) flags |= View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            else flags &= ~View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR;
            decor.setSystemUiVisibility(flags);
        } catch (Throwable ignored) {
        }
    }

    private static int sampleColor(View kb) {
        Drawable bg = kb.getBackground();
        if (bg instanceof ColorDrawable) return ((ColorDrawable) bg).getColor();
        if (bg instanceof BitmapDrawable) {
            Bitmap b = ((BitmapDrawable) bg).getBitmap();
            if (b != null && b.getWidth() > 0 && b.getHeight() > 0) return b.getPixel(b.getWidth() / 2, b.getHeight() - 1);
        }
        return 0;
    }

    private static double luminance(int c) {
        return (0.299 * Color.red(c) + 0.587 * Color.green(c) + 0.114 * Color.blue(c)) / 255.0;
    }

    /** Copies an image picked with GET_CONTENT / photo picker to files/keyboard_background. Returns its path. */
    public static String importBackground(Activity a, Intent data) {
        Uri uri = data == null ? null : data.getData();
        if (uri == null) return null;
        File out = new File(a.getFilesDir(), "keyboard_background");
        try {
            InputStream in = a.getContentResolver().openInputStream(uri);
            if (in == null) throw new java.io.IOException("no stream");
            FileOutputStream fos = new FileOutputStream(out);
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) > 0) fos.write(buf, 0, n);
            fos.close();
            in.close();
            return out.getAbsolutePath();
        } catch (Throwable t) {
            try { Lang.toast(a, "خواندن عکس ممکن نشد، عکس دیگری انتخاب کنید", Toast.LENGTH_LONG).show(); } catch (Throwable ignored) {}
            return null;
        }
    }

    // ---------------------------------------------------------------- smart bar inside the input view
    private static WeakReference<FrameLayout> sBarHolder = new WeakReference<FrameLayout>(null);

    /** Height of the smart bar above the keyboard (px), 0 when it is hidden. */
    static int barHeight() {
        FrameLayout h = sBarHolder.get();
        return h == null || h.getVisibility() != View.VISIBLE ? 0 : h.getHeight();
    }
    private static WeakReference<View> sPendingBar = new WeakReference<View>(null);
    /** Last smart bar handed to us; re-attached whenever the input view is rebuilt (e.g. after a settings change). */
    private static View sLastBar;

    private static void detach(View v) {
        if (v == null) return;
        ViewParent p = v.getParent();
        if (p instanceof ViewGroup) ((ViewGroup) p).removeView(v);
    }

    /** Returns [smart bar holder] above [keyboard] as one input view. */
    public static View wrapInputView(InputMethodService ims, View keyboard) {
        sIms = new WeakReference<InputMethodService>(ims);
        if (keyboard == null) return null;
        try {
            LinearLayout root = new LinearLayout(ims);
            root.setOrientation(LinearLayout.VERTICAL);
            FrameLayout holder = new FrameLayout(ims);
            holder.setVisibility(View.GONE);
            root.addView(holder, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            detach(keyboard);
            FrameLayout kbFrame = new KbFrame(ims);
            kbFrame.addView(keyboard, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            root.addView(kbFrame, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            sKbFrame = new WeakReference<FrameLayout>(kbFrame);
            sBarHolder = new WeakReference<FrameLayout>(holder);
            View pending = sPendingBar.get();
            if (pending == null && PreferenceManager.getDefaultSharedPreferences(ims).getBoolean("sbarenable", true)) pending = sLastBar;
            if (pending != null) setBar(ims, pending);
            return root;
        } catch (Throwable t) {
            return keyboard;
        }
    }

    private static boolean isSmartBar(View v) {
        return v != null && "com.milad.klidboard.smartbar.c".equals(v.getClass().getName());
    }

    /** 3.6.2: the translate bar takes the smart bar's place while it is open (hidden), and gives it back (shown). */
    static void hideBarForTranslate(boolean hide) {
        FrameLayout holder = sBarHolder.get();
        if (holder == null) return;
        if (hide) holder.setVisibility(View.GONE);
        else if (holder.getChildCount() > 0 && isSmartBar(holder.getChildAt(0))) holder.setVisibility(View.VISIBLE);
    }

    /** Replacement for InputMethodService.setCandidatesView(). */
    public static void setBar(InputMethodService ims, View bar) {
        if (isSmartBar(bar)) sLastBar = bar;
        FrameLayout holder = sBarHolder.get();
        if (holder == null) {
            sPendingBar = new WeakReference<View>(bar);
            return;
        }
        try {
            holder.removeAllViews();
            if (isSmartBar(bar)) {
                detach(bar);
                holder.addView(bar, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                holder.setVisibility(TranslateBar.active() || EmojiSearch.active() || ClipChip.active() ? View.GONE : View.VISIBLE);
                tintQuickFill(bar);
                try {
                    BarOrder.apply(bar);
                    IconPack.apply(bar);
                    ThemeGuard.styleBar(bar);
                } catch (Throwable ignored) {
                }
            } else {
                holder.setVisibility(View.GONE);
            }
        } catch (Throwable ignored) {
        }
    }

    /** Replacement for InputMethodService.setCandidatesViewShown(). Hiding is ignored to avoid the keyboard jumping. */
    /** Keyboard window hidden (hooked from KlidBoardMain.onWindowHidden). */
    public static void onWindowHidden(InputMethodService ims) {
        try {
            AppLock.onWindowHidden(ims);
        } catch (Throwable ignored) {
        }
        try {
            Shortcuts.closeChip();
        } catch (Throwable ignored) {
        }
        try {
            VoicePanel.closeIfOpen();
            ClipPanel.closeIfOpen();
        } catch (Throwable ignored) {
        }
    }

    public static void setBarShown(InputMethodService ims, boolean shown) {
        if (!shown) {
            try {
                AppLock.onInputFinished(ims);
            } catch (Throwable ignored) {
            }
        }
        FrameLayout holder = sBarHolder.get();
        if (holder == null || !shown || TranslateBar.active() || EmojiSearch.active() || ClipChip.active()) return;
        if (holder.getChildCount() > 0 && isSmartBar(holder.getChildAt(0))) holder.setVisibility(View.VISIBLE);
    }

    // ---------------------------------------------------------------- incognito
    private static volatile boolean sIncognito;

    /** Called at the start of every onStartInputView. */
    public static void onStartInput(InputMethodService ims, EditorInfo ei) {
        sIms = new WeakReference<InputMethodService>(ims);
        try {
            InfoPanel.closeIfOpen();
            ToolsPanel.closeIfOpen();
            TranslateBar.close();
            EmojiSearch.close();
            ClipChip.close(false);
        } catch (Throwable ignored) {
        }
        Gestures.setIms(ims);
        boolean inc = false;
        try {
            boolean enabled = PreferenceManager.getDefaultSharedPreferences(ims).getBoolean("km_incognito", true);
            if (enabled && ei != null) {
                int cls = ei.inputType & InputType.TYPE_MASK_CLASS;
                int var = ei.inputType & InputType.TYPE_MASK_VARIATION;
                if (cls == InputType.TYPE_CLASS_TEXT && (var == InputType.TYPE_TEXT_VARIATION_PASSWORD
                        || var == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD || var == InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD)) inc = true;
                if (cls == InputType.TYPE_CLASS_NUMBER && var == InputType.TYPE_NUMBER_VARIATION_PASSWORD) inc = true;
                if ((ei.imeOptions & 0x1000000 /* IME_FLAG_NO_PERSONALIZED_LEARNING */) != 0) inc = true;
            }
        } catch (Throwable ignored) {
        }
        sIncognito = inc;
        manualIncognito(ims);
        final InputMethodService fims = ims;
        new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override public void run() {
                try {
                    AppLock.onKeyboardShown(fims);
                } catch (Throwable ignored) {
                }
            }
        }, 350);
    }

    /**
     * Smart bar emoji button (f.smali): it opens the panel by long-pressing the keyboard's CHMode / -2 key, which the
     * number and phone pads don't have, so the button did nothing there. Returns true when it opened the panel with a
     * stand-in key; false lets the original code use the real key.
     */
    public static boolean emojiFallback(View kbv) {
        return popupFallback(kbv, -2, "Keys_Func_Custom_CHMode", null);
    }

    /** Smart bar clipboard-list button (j.smali): same story, it long-presses the number row's 0 key. */
    /**
     * 3.15: the old clipboard list (long-press 0 / its popup) drew a full-height window over the app – on top of
     * Telegram's send button. With the modern clipboard on, close that popup and open the clipboard page instead.
     * Called from PopUpControl's runnable (smali u.run); true = handled.
     */
    /**
     * 3.16: closes the keyboard's long-press popup the keyboard's own way (view.d.q(): dismiss + clear the "mini
     * keyboard on screen" flag C). Dismissing the PopupWindow directly left C set, and the keyboard then swallowed
     * every touch – keys dead after translate → clipboard → back.
     */
    /**
     * 3.16: one place that closes every panel over/above the keyboard except the one being opened, so two never
     * stack on top of each other (tools, quick info, saved texts, clipboard, voice, translate, emoji search, the
     * emoji panel and a long-press popup). keep: "tools", "info", "saved", "clip", "voice", "tr", "es" or null.
     */
    static void closePanels(String keep) {
        try { if (!"tools".equals(keep)) ToolsPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"info".equals(keep)) InfoPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"saved".equals(keep)) SavedPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"clip".equals(keep)) ClipPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"voice".equals(keep)) VoicePanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"tr".equals(keep)) TranslateBar.close(); } catch (Throwable ignored) {}
        try { if (!"es".equals(keep)) EmojiSearch.close(); } catch (Throwable ignored) {}
        try { if (!"menu".equals(keep)) NxMenu.closeIfOpen(sKbFrame == null ? null : sKbFrame.get()); } catch (Throwable ignored) {}
        try { if (!"edit".equals(keep)) NxEdit.closeIfOpen(sKbFrame == null ? null : sKbFrame.get()); } catch (Throwable ignored) {}
        try { if (!"scratch".equals(keep)) NxScratch.close(); } catch (Throwable ignored) {}
        try { if (!"sticker".equals(keep)) StickerPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"gif".equals(keep)) GifPanel.closeIfOpen(); } catch (Throwable ignored) {}
        try { if (!"e2ee".equals(keep)) E2eePanel.closeIfOpen(); } catch (Throwable ignored) {}
        try {
            android.widget.FrameLayout f = sKbFrame == null ? null : sKbFrame.get();
            if (f != null) {
                View kb = TestHook.findKbView(f);
                if (kb != null && popupFlag(kb)) dismissKbPopup(kb);
                View e = f.getRootView().findViewWithTag("km_emoji_panel");
                if (e != null && e.isShown()) {
                    java.lang.reflect.Method m = null;
                    for (Class<?> c = e.getClass(); c != null && m == null; c = c.getSuperclass()) {
                        try { m = c.getDeclaredMethod("closePanel"); } catch (Throwable ignored) {}
                    }
                    if (m != null) {
                        m.setAccessible(true);
                        m.invoke(e);
                    }
                }
            }
        } catch (Throwable ignored) {
        }
    }

    static void dismissKbPopup(View kb) {
        if (kb == null) return;
        Class<?> c = kb.getClass();
        while (c != null && c != View.class) {
            if (c.getName().endsWith(".view.d")) {
                try {
                    java.lang.reflect.Method q = c.getDeclaredMethod("q");
                    q.setAccessible(true);
                    q.invoke(kb);
                } catch (Throwable t) {
                    android.util.Log.w("KBCLIP", "q: " + t);
                }
                try {
                    java.lang.reflect.Field f = c.getDeclaredField("C");
                    f.setAccessible(true);
                    if (f.getType() == boolean.class) f.setBoolean(kb, false);
                } catch (Throwable t) {
                    android.util.Log.w("KBCLIP", "C: " + t);
                }
                return;
            }
            c = c.getSuperclass();
        }
    }

    /** CI: true while the keyboard thinks a long-press popup is on screen (it ignores touches then). */
    static boolean popupFlag(View kb) {
        Class<?> c = kb == null ? null : kb.getClass();
        while (c != null && c != View.class) {
            if (c.getName().endsWith(".view.d")) {
                try {
                    java.lang.reflect.Field f = c.getDeclaredField("C");
                    f.setAccessible(true);
                    return f.getBoolean(kb);
                } catch (Throwable t) {
                    return false;
                }
            }
            c = c.getSuperclass();
        }
        return false;
    }

    public static boolean legacyClip() {
        try {
            InputMethodService ims = ims();
            if (ims == null || !ClipPanel.enabled(ims)) return false;
            android.widget.FrameLayout f = sKbFrame == null ? null : sKbFrame.get();
            View kb = f == null ? null : TestHook.findKbView(f);
            dismissKbPopup(kb);
            ClipPanel.open(ims);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    public static boolean clipFallback(View kbv) {
        // 3.14: the modern clipboard page
        try {
            InputMethodService ims = ims();
            if (ims != null && ClipPanel.enabled(ims)) {
                ClipPanel.open(ims);
                return true;
            }
        } catch (Throwable ignored) {
        }
        return popupFallback(kbv, Integer.MIN_VALUE, "Keys_Key_0", "Keys_Key_0_fa");
    }

    /**
     * When the current keyboard (number / phone pad, symbols) has none of the keys a smart bar button long-presses,
     * long-press a stand-in key with the same code and popup keyboard (xml/popup_fill → PopUpControl).
     */
    private static boolean popupFallback(View kbv, int rawCode, String intA, String intB) {
        try {
            if (kbv == null) return false;
            android.inputmethodservice.Keyboard kb = (android.inputmethodservice.Keyboard) kbv.getClass().getMethod("getKeyboard").invoke(kbv);
            if (kb == null) return false;
            android.content.res.Resources r = kbv.getResources();
            String pkg = kbv.getContext().getPackageName();
            int a = intA == null ? Integer.MIN_VALUE : r.getInteger(r.getIdentifier(intA, "integer", pkg));
            int b = intB == null ? Integer.MIN_VALUE : r.getInteger(r.getIdentifier(intB, "integer", pkg));
            android.inputmethodservice.Keyboard.Key last = null;
            for (android.inputmethodservice.Keyboard.Key k : kb.getKeys()) {
                if (k.codes != null && k.codes.length > 0) {
                    int c = k.codes[0];
                    if (c != Integer.MIN_VALUE && (c == rawCode || c == a || c == b)) return false;
                }
                if (last == null || k.y >= last.y && k.x <= last.x) last = k;
            }
            android.inputmethodservice.Keyboard.Key k = new android.inputmethodservice.Keyboard.Key(new android.inputmethodservice.Keyboard.Row(kb));
            k.codes = new int[] {rawCode != Integer.MIN_VALUE ? rawCode : a};
            k.popupResId = r.getIdentifier("popup_fill", "xml", pkg);
            if (last != null) {
                k.x = last.x;
                k.y = last.y;
                k.width = last.width;
                k.height = last.height;
            }
            kbv.getClass().getMethod("a", android.inputmethodservice.Keyboard.Key.class).invoke(kbv, k);
            android.util.Log.i("KBTEST", "popup fallback key " + k.codes[0]);
            return true;
        } catch (Throwable t) {
            android.util.Log.e("KlidBoard", "popup fallback", t);
            return false;
        }
    }

    /** false while typing in a password field or a private/incognito browser tab, or with incognito switched on by hand. */
    public static boolean learningAllowed() {
        return !sIncognito && !sManualIncognito;
    }

    private static volatile boolean sManualIncognito;
    private static boolean sManualRead;

    /** «حالت ناشناس» from the tools menu (Gboard's incognito): nothing typed is learned or kept until switched off. */
    static boolean manualIncognito(Context c) {
        if (!sManualRead && c != null) {
            sManualIncognito = PreferenceManager.getDefaultSharedPreferences(c).getBoolean("km_incognito_manual", false);
            sManualRead = true;
        }
        return sManualIncognito;
    }

    static void setManualIncognito(Context c, boolean on) {
        sManualIncognito = on;
        sManualRead = true;
        PreferenceManager.getDefaultSharedPreferences(c).edit().putBoolean("km_incognito_manual", on).apply();
    }

    /** Row layout for the saved-texts list (falls back to the platform one). */
    public static int savedItemLayout(Context c) {
        int id = 0;
        try {
            id = c.getResources().getIdentifier("km_saved_item", "layout", c.getPackageName());
        } catch (Throwable ignored) {
        }
        return id != 0 ? id : android.R.layout.simple_list_item_1;
    }

    static void tintQuickFill(View bar) {
        try {
            View q = bar.findViewWithTag("quickfill");
            if (!(q instanceof android.widget.ImageView)) return;
            // icon-pack chips carry their own glyph colour (a view filter would paint chip and glyph alike)
            if (((android.widget.ImageView) q).getDrawable() instanceof android.graphics.drawable.LayerDrawable) return;
            boolean dark = true;
            try {
                dark = new com.milad.klidboard.b.a(bar.getContext()).b;
            } catch (Throwable ignored) {
            }
            ((android.widget.ImageView) q).setColorFilter(dark ? 0xFFE9ECF5 : 0xFF3A3F4E, android.graphics.PorterDuff.Mode.SRC_IN);
        } catch (Throwable ignored) {
        }
    }

    static WeakReference<FrameLayout> sKbFrame;

    /** 3.20: Klid Board's own keyboard registers its frame and service so every panel opens on it. */
    static void bindNx(InputMethodService ims, FrameLayout frame) {
        sIms = new WeakReference<InputMethodService>(ims);
        sKbFrame = new WeakReference<FrameLayout>(frame);
    }
    private static WeakReference<InputMethodService> sIms = new WeakReference<InputMethodService>(null);

    static InputMethodService ims() {
        return sIms.get();
    }

    /**
     * Smart bar Google button, Gboard style: the selected text, or else what is in the field, is searched
     * on Google; with nothing typed it just opens Google so you can search there.
     */
    public static void googleSearch(InputMethodService ims) {
        try {
            sIms = new WeakReference<InputMethodService>(ims);
            String q = null;
            android.view.inputmethod.InputConnection ic = ims.getCurrentInputConnection();
            if (ic != null) {
                CharSequence sel = ic.getSelectedText(0);
                if (sel != null && sel.toString().trim().length() > 0) q = sel.toString().trim();
                if (q == null) {
                    CharSequence b = ic.getTextBeforeCursor(1000, 0), a = ic.getTextAfterCursor(1000, 0);
                    String all = ((b == null ? "" : b.toString()) + (a == null ? "" : a.toString())).trim();
                    if (all.length() > 0) q = all;
                }
            }
            if (q != null && q.length() > 300) q = q.substring(0, 300);
            String url = q == null ? "https://www.google.com/" : "https://www.google.com/search?q=" + java.net.URLEncoder.encode(q, "UTF-8");
            android.content.Intent i = new android.content.Intent(android.content.Intent.ACTION_VIEW, android.net.Uri.parse(url));
            i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK);
            ims.startActivity(i);
            ims.requestHideSelf(0);
        } catch (Throwable t) {
            Lang.toast(ims, "مرورگری برای جستجو پیدا نشد", android.widget.Toast.LENGTH_SHORT).show();
        }
    }

    static int sampleColorPublic(View v) {
        try {
            return sampleColor(v);
        } catch (Throwable t) {
            return 0;
        }
    }

    static double luminancePublic(int c) {
        return luminance(c);
    }
}
