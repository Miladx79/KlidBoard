package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Base64;
import android.view.View;
import android.view.WindowManager;

import java.lang.ref.WeakReference;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * App lock: PIN, password or pattern (+ optional fingerprint) for the settings app and for Quick Info.
 *
 * Security notes
 * - The secret is never stored: only a salted PBKDF2 hash, in its own prefs file (km_lock) that the
 *   settings backup does not export or restore. android:allowBackup is off, so adb backup can't pull it.
 * - Wrong tries are counted on disk: from the 5th one the lock refuses input for 30 s, doubling each time
 *   (max 1 h). The wait is measured on the boot clock and starts over after a reboot, so changing the
 *   phone's clock or rebooting does not skip it.
 * - Fingerprint goes through a Keystore key that Android deletes when a new fingerprint is enrolled, so
 *   someone who adds their own finger to the phone can't use it here; the PIN/password is asked instead.
 * - Unlocks live only in memory: they end when the screen turns off, after the chosen time, or (default)
 *   as soon as you leave the app / close the info panel. Killing the app also locks it.
 * - Every screen of the app is checked when it comes to the front, so no shortcut, notification or
 *   system "settings" button can open one around the lock. Forgetting the secret only allows erasing all
 *   of Klid Board's data (which removes the protected info too).
 */
public final class AppLock {
    private AppLock() {}

    static final String PREFS = "km_lock";
    public static final String NONE = "none", PIN = "pin", PASSWORD = "password", PATTERN = "pattern";
    static final int FREE_TRIES = 5;
    static final long BASE_WAIT = 30_000L, MAX_WAIT = 3_600_000L;
    static final long[] TIMEOUTS = {0L, 30_000L, 60_000L, 300_000L};

    private static Context sApp;
    private static long sAppUntil, sQiUntil;
    private static int sStarted;
    private static boolean sPending;
    private static String sPendingCat;
    private static long sPendingAt, sKeepUntil;

    /** The user is choosing a photo for an icon (gallery is another app): don't relock on the way out. */
    /** Debug builds may turn the screenshot shield off for CI screenshots (TestHook "lockshots"); release builds never. */
    static boolean sNoShield;

    static boolean shield(Context c) {
        return !(sNoShield && (c.getApplicationInfo().flags & android.content.pm.ApplicationInfo.FLAG_DEBUGGABLE) != 0);
    }

    static void keepOpenForPicker() {
        sKeepUntil = SystemClock.elapsedRealtime() + 180_000L;
    }
    private static final ArrayList<WeakReference<Activity>> sLive = new ArrayList<WeakReference<Activity>>();

    static SharedPreferences p(Context c) {
        return c.getApplicationContext().getSharedPreferences(PREFS, 0);
    }

    // ------------------------------------------------------------------ setup

    public static String type(Context c) {
        SharedPreferences p = p(c);
        String t = p.getString("type", NONE);
        if (!NONE.equals(t) && p.getString("hash", "").length() == 0) return NONE;
        return t;
    }

    public static boolean configured(Context c) {
        return !NONE.equals(type(c));
    }

    public static boolean appLock(Context c) {
        return configured(c) && p(c).getBoolean("app", false);
    }

    public static boolean qiAll(Context c) {
        return configured(c) && p(c).getBoolean("qi_all", false);
    }

    public static Set<String> qiCats(Context c) {
        return new HashSet<String>(p(c).getStringSet("qi_cats", new HashSet<String>()));
    }

    /** Is this Quick Info category behind the lock (null = the whole menu)? */
    public static boolean qiLocked(Context c, String cat) {
        if (!configured(c)) return false;
        if (qiAll(c)) return true;
        return cat != null && qiCats(c).contains(cat);
    }

    public static boolean qiAny(Context c) {
        return configured(c) && (qiAll(c) || !qiCats(c).isEmpty());
    }

    public static boolean bio(Context c) {
        return configured(c) && p(c).getBoolean("bio", false);
    }

    public static long timeout(Context c) {
        return p(c).getLong("timeout", 0L);
    }

    static void setBool(Context c, String k, boolean v) {
        p(c).edit().putBoolean(k, v).apply();
    }

    static void setQiCat(Context c, String cat, boolean on) {
        Set<String> s = qiCats(c);
        if (on) s.add(cat);
        else s.remove(cat);
        p(c).edit().putStringSet("qi_cats", s).apply();
    }

    static void setTimeout(Context c, long ms) {
        p(c).edit().putLong("timeout", ms).apply();
    }

    /** Saves a new secret (PIN digits, password, or pattern as "0,4,8,…"). */
    static boolean setSecret(Context c, String type, String secret) {
        try {
            byte[] salt = new byte[16];
            new SecureRandom().nextBytes(salt);
            int it = 15000;
            byte[] h = hash(secret, salt, it);
            p(c).edit().putString("type", type).putString("salt", b64(salt)).putString("hash", b64(h)).putInt("iter", it)
                    .putInt("len", PIN.equals(type) ? secret.length() : 0).putInt("fails", 0).putLong("wait_ms", 0).commit();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Turns the lock off completely (the caller has already unlocked). */
    static void disable(Context c) {
        p(c).edit().clear().commit();
        Bio.deleteKey();
        sAppUntil = sQiUntil = 0;
    }

    static int pinLength(Context c) {
        return p(c).getInt("len", 0);
    }

    private static byte[] hash(String s, byte[] salt, int iter) throws Exception {
        PBEKeySpec spec = new PBEKeySpec(s.toCharArray(), salt, iter, 256);
        try {
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1").generateSecret(spec).getEncoded();
        } finally {
            spec.clearPassword();
        }
    }

    private static String b64(byte[] b) {
        return Base64.encodeToString(b, Base64.NO_WRAP);
    }

    // ------------------------------------------------------------------ checking + brute force

    /** ms left before another try is allowed (0 = may try now). */
    static long waitLeft(Context c) {
        SharedPreferences p = p(c);
        long dur = p.getLong("wait_ms", 0);
        if (dur <= 0) return 0;
        long at = p.getLong("wait_at", 0), now = SystemClock.elapsedRealtime();
        if (at > now) { // rebooted since: the wait starts over
            p.edit().putLong("wait_at", now).commit();
            return dur;
        }
        long left = at + dur - now;
        return left > 0 ? left : 0;
    }

    static int fails(Context c) {
        return p(c).getInt("fails", 0);
    }

    /** Checks a try. Returns true when right. Counts wrong tries and starts the wait when needed. */
    static boolean check(Context c, String secret) {
        if (waitLeft(c) > 0) return false;
        SharedPreferences p = p(c);
        boolean ok = false;
        try {
            byte[] salt = Base64.decode(p.getString("salt", ""), Base64.NO_WRAP);
            byte[] want = Base64.decode(p.getString("hash", ""), Base64.NO_WRAP);
            byte[] got = hash(secret, salt, p.getInt("iter", 15000));
            ok = want.length > 0 && MessageDigest.isEqual(want, got);
        } catch (Throwable ignored) {
        }
        if (ok) {
            p.edit().putInt("fails", 0).putLong("wait_ms", 0).commit();
        } else {
            int f = p.getInt("fails", 0) + 1;
            SharedPreferences.Editor e = p.edit().putInt("fails", f)
                    .putInt("missed", p.getInt("missed", 0) + 1).putLong("missed_last", System.currentTimeMillis());
            if (f >= FREE_TRIES) {
                long w = BASE_WAIT << Math.min(f - FREE_TRIES, 7);
                e.putLong("wait_ms", Math.min(w, MAX_WAIT)).putLong("wait_at", SystemClock.elapsedRealtime());
            }
            e.commit();
        }
        return ok;
    }

    /** Wrong tries since the last time the right code was entered (someone else may have tried). */
    static int missed(Context c) {
        return p(c).getInt("missed", 0);
    }

    static long missedLast(Context c) {
        return p(c).getLong("missed_last", 0);
    }

    static void clearMissed(Context c) {
        p(c).edit().putInt("missed", 0).commit();
    }

    /** Fingerprint passed (verified through the Keystore key by Bio). */
    static void bioPassed(Context c) {
        p(c).edit().putInt("fails", 0).putLong("wait_ms", 0).commit();
    }

    // ------------------------------------------------------------------ sessions

    /** Opens only the side that was unlocked: the keyboard's Quick Info never opens the app, and the other way round. */
    static void unlocked(Context c, boolean fromKeyboard) {
        long t = timeout(c), now = SystemClock.elapsedRealtime();
        long until = t <= 0 ? Long.MAX_VALUE : now + t;
        if (fromKeyboard) sQiUntil = until;
        else sAppUntil = until;
    }

    static boolean appOpen() {
        return SystemClock.elapsedRealtime() < sAppUntil;
    }

    static boolean qiOpen() {
        return SystemClock.elapsedRealtime() < sQiUntil;
    }

    static void lockAll() {
        sKeepUntil = 0;
        sAppUntil = 0;
        sQiUntil = 0;
    }

    /** Does the keyboard have to ask before showing this category (null = the whole menu)? */
    public static boolean qiNeedsUnlock(Context c, String cat) {
        return qiLocked(c, cat) && !qiOpen();
    }

    // ------------------------------------------------------------------ keyboard side

    /** Opens the lock screen from the keyboard; the info panel comes back at {@code cat} once unlocked. */
    static void askFromKeyboard(InputMethodService ims, String cat) {
        sPending = true;
        sPendingCat = cat == null ? "*" : cat;
        sPendingAt = SystemClock.elapsedRealtime();
        try {
            Intent i = new Intent(ims, LockActivity.class)
                    .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_EXCLUDE_FROM_RECENTS | Intent.FLAG_ACTIVITY_NO_ANIMATION)
                    .putExtra(LockActivity.EXTRA_FROM, "keyboard");
            ims.startActivity(i);
            InfoPanel.closeIfOpen();
        } catch (Throwable ignored) {
            sPending = false;
        }
    }

    /** Keyboard is back on screen: reopen the info panel where the user was going. */
    static void onKeyboardShown(InputMethodService ims) {
        if (LockActivity.sShowing) return;
        if (!qiOpen()) {
            try {
                InfoPanel.closeIfSecret();
            } catch (Throwable ignored) {
            }
        }
        if (sPendingCat == null) return;
        if (!qiOpen() || SystemClock.elapsedRealtime() - sPendingAt > 120_000L) {
            // the lock screen was closed without unlocking, or it is too late to reopen
            sPendingCat = null;
            sPending = false;
            return;
        }
        String cat = sPendingCat;
        sPendingCat = null;
        sPending = false;
        try {
            InfoPanel.test(ims, "*".equals(cat) ? null : cat);
        } catch (Throwable ignored) {
        }
    }

    /** True while the user is in the middle of unlocking from the keyboard (don't relock under them). */
    private static boolean unlocking() {
        return LockActivity.sShowing || (sPendingCat != null && SystemClock.elapsedRealtime() - sPendingAt < 120_000L && qiOpen());
    }

    /** The keyboard left a field: hide protected info and, by default, lock again. */
    static void onInputFinished(InputMethodService ims) {
        if (LockActivity.sShowing) return;
        try {
            InfoPanel.closeIfSecret();
        } catch (Throwable ignored) {
        }
        if (!unlocking() && sApp != null && timeout(sApp) <= 0) sQiUntil = 0;
    }

    /** The keyboard was hidden (back, home, app switch…): same as leaving the field. */
    public static void onWindowHidden(InputMethodService ims) {
        onInputFinished(ims);
    }

    /** Info panel closed (default mode locks right away). */
    static void onPanelClosed(Context c) {
        if (!unlocking() && timeout(c) <= 0) sQiUntil = 0;
    }

    /** Keeps protected info out of screenshots, screen recording and the recents preview. */
    static void secureWindow(InputMethodService ims, boolean on) {
        try {
            if (on && shield(ims)) ims.getWindow().getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
            else ims.getWindow().getWindow().clearFlags(WindowManager.LayoutParams.FLAG_SECURE);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ app side (every activity)

    static boolean guards(Activity a) {
        if (a instanceof LockActivity) return false;
        // 3.15: small keyboard-side windows (edit a clipboard entry, volume-key cursor, mic permission) are not the app
        String cn = a.getClass().getName();
        if (cn.endsWith(".cb.EditDialog") || cn.endsWith(".dialog.VolumeMove") || cn.endsWith(".VoicePermActivity")) return false;
        if (!configured(a)) return false;
        if (a instanceof LockSettings) return true;
        if (appLock(a)) return true;
        if ((a instanceof AuthActivity || a instanceof AuthScanActivity) && qiLocked(a, AuthStore.CAT)) return true;
        return (a instanceof QuickFillActivity || a instanceof IconCropActivity) && qiAny(a);
    }

    public static void init(Application app) {
        if (sApp != null) return;
        sApp = app.getApplicationContext();
        try {
            IntentFilter f = new IntentFilter(Intent.ACTION_SCREEN_OFF);
            f.addAction(Intent.ACTION_USER_PRESENT);
            app.registerReceiver(new BroadcastReceiver() {
                @Override public void onReceive(Context c, Intent i) {
                    if (Intent.ACTION_SCREEN_OFF.equals(i.getAction())) {
                        lockAll();
                        try {
                            InfoPanel.closeIfSecret();
                        } catch (Throwable ignored) {
                        }
                    }
                }
            }, f);
        } catch (Throwable ignored) {
        }
        app.registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() {
            @Override public void onActivityCreated(Activity a, Bundle b) {
                sLive.add(new WeakReference<Activity>(a));
                try {
                    if (a instanceof LockActivity || a instanceof LockSettings || (a instanceof QuickFillActivity && qiAny(a)))
                        if (shield(a)) a.getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
                    if (Build.VERSION.SDK_INT >= 33 && guards(a)) a.setRecentsScreenshotEnabled(false);
                } catch (Throwable ignored) {
                }
            }

            @Override public void onActivityStarted(Activity a) {
                sStarted++;
            }

            @Override public void onActivityResumed(Activity a) {
                gate(a);
            }

            @Override public void onActivityPaused(Activity a) {
            }

            @Override public void onActivityStopped(Activity a) {
                sStarted = Math.max(0, sStarted - 1);
                if (sStarted == 0 && !a.isChangingConfigurations() && timeout(a) <= 0 && !(a instanceof LockActivity)
                        && SystemClock.elapsedRealtime() > sKeepUntil) sAppUntil = 0;
            }

            @Override public void onActivitySaveInstanceState(Activity a, Bundle b) {
            }

            @Override public void onActivityDestroyed(Activity a) {
                for (int i = sLive.size() - 1; i >= 0; i--) {
                    Activity x = sLive.get(i).get();
                    if (x == null || x == a) sLive.remove(i);
                }
            }
        });
    }

    /** Hides a protected screen and shows the lock over it until it is unlocked. */
    static void gate(Activity a) {
        View d;
        try {
            d = a.getWindow().getDecorView();
        } catch (Throwable t) {
            return;
        }
        if (!guards(a) || appOpen()) {
            if (d.getVisibility() != View.VISIBLE) d.setVisibility(View.VISIBLE);
            return;
        }
        d.setVisibility(View.INVISIBLE);
        if (LockActivity.sShowing) return;
        try {
            Intent i = new Intent(a, LockActivity.class).addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION);
            a.startActivity(i);
            a.overridePendingTransition(0, 0);
        } catch (Throwable ignored) {
        }
    }

    /** Lock screen dismissed without unlocking: close every protected screen behind it. */
    static void closeGuarded() {
        for (WeakReference<Activity> w : new ArrayList<WeakReference<Activity>>(sLive)) {
            Activity a = w.get();
            if (a != null && !(a instanceof LockActivity) && guards(a)) {
                try {
                    a.finish();
                } catch (Throwable ignored) {
                }
            }
        }
    }
}
