package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.17 authenticator accounts. They live in Quick Info's «otp» category (one encrypted store, the same lock,
 * pins, icons and order as every other Quick Info item); each value is a full otpauth:// link, so type,
 * algorithm, digits, period and the HOTP counter travel with it.
 */
public final class AuthStore {
    private AuthStore() {}

    public static final String CAT = "otp";

    public static final class Account {
        public final QuickFill.Item item;
        public final Totp.Spec spec;

        Account(QuickFill.Item item, Totp.Spec spec) {
            this.item = item;
            this.spec = spec;
        }

        /** What the list shows: the user's name, else «Issuer (account)». */
        public String title() {
            if (item.label != null && item.label.trim().length() > 0) return item.label.trim();
            String t = spec.title();
            return t.length() > 0 ? t : Lang.t("حساب بدون نام");
        }

        public String issuer() {
            return spec.issuer;
        }

        public String sub() {
            if (item.label != null && item.label.trim().length() > 0) return spec.title();
            return spec.issuer.length() > 0 && spec.account.length() > 0 ? spec.account : "";
        }
    }

    public static List<Account> list(Context c) {
        List<Account> out = new ArrayList<Account>();
        for (QuickFill.Item it : QuickFill.items(c, CAT)) {
            Totp.Spec s = Totp.parse(it.value);
            if (s != null) out.add(new Account(it, s));
        }
        return out;
    }

    public static int count(Context c) {
        return list(c).size();
    }

    /** Same secret + same account name = the same account (scanning a code twice updates it). */
    private static boolean same(Totp.Spec a, Totp.Spec b) {
        return java.util.Arrays.equals(a.key, b.key) && a.account.equalsIgnoreCase(b.account);
    }

    /** Adds the accounts, skipping exact duplicates; returns how many were new. */
    public static int add(Context c, List<Totp.Spec> specs) {
        List<QuickFill.Item> items = QuickFill.items(c, CAT);
        int added = 0;
        outer:
        for (Totp.Spec s : specs) {
            for (QuickFill.Item it : items) {
                Totp.Spec o = Totp.parse(it.value);
                if (o != null && same(o, s)) {
                    // keep the user's name and icon, refresh the parameters (a re-issued code)
                    it.value = Totp.toUri(s);
                    continue outer;
                }
            }
            QuickFill.Item it = new QuickFill.Item("", Totp.toUri(s), "");
            items.add(it);
            added++;
        }
        QuickFill.save(c, CAT, items);
        return added;
    }

    public static int add(Context c, Totp.Spec s) {
        List<Totp.Spec> l = new ArrayList<Totp.Spec>();
        l.add(s);
        return add(c, l);
    }

    /** Writes one account back (rename, icon, pin, HOTP counter). Matched by its stored value. */
    public static void update(Context c, Account a, String newLabel, Totp.Spec newSpec) {
        List<QuickFill.Item> items = QuickFill.items(c, CAT);
        for (QuickFill.Item it : items) {
            if (it.value.equals(a.item.value)) {
                if (newLabel != null) it.label = newLabel;
                if (newSpec != null) it.value = Totp.toUri(newSpec);
                it.icon = a.item.icon;
                it.pin = a.item.pin;
                break;
            }
        }
        QuickFill.save(c, CAT, items);
    }

    public static void delete(Context c, Account a) {
        List<QuickFill.Item> items = QuickFill.items(c, CAT);
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).value.equals(a.item.value)) {
                items.remove(i);
                break;
            }
        }
        QuickFill.save(c, CAT, items);
    }

    /** New order from the drag list (values in order). */
    public static void reorder(Context c, List<Account> order) {
        List<QuickFill.Item> items = new ArrayList<QuickFill.Item>();
        for (Account a : order) items.add(a.item);
        QuickFill.save(c, CAT, items);
    }

    /** HOTP: next code (Google Authenticator's ↻). Returns the new spec. */
    public static Totp.Spec nextCounter(Context c, Account a) {
        Totp.Spec n = a.spec.copy();
        n.counter++;
        update(c, a, null, n);
        return n;
    }

    // ------------------------------------------------------------------ settings

    static SharedPreferences sp(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c);
    }

    /** Hide codes until tapped (like a privacy screen). */
    public static boolean hideCodes(Context c) {
        return sp(c).getBoolean("km_auth_hide", false);
    }

    /** Show the next code in the last seconds of a period. */
    public static boolean showNext(Context c) {
        return sp(c).getBoolean("km_auth_next", true);
    }

    /** Clear a copied code from the clipboard after 30 s. */
    public static boolean clearClip(Context c) {
        return sp(c).getBoolean("km_auth_clip", true);
    }

    /** Keyboard: type the code and close (on) or only copy (off). */
    public static boolean typeOnTap(Context c) {
        return sp(c).getBoolean("km_auth_type", true);
    }

    public static boolean locked(Context c) {
        return AppLock.qiLocked(c, CAT);
    }

    /** Copies a code as a sensitive clip (hidden from the clipboard preview on Android 13+) and clears it later. */
    public static void copy(final Context c, final String code) {
        try {
            final android.content.ClipboardManager cm = (android.content.ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            android.content.ClipData cd = android.content.ClipData.newPlainText("code", code);
            android.os.PersistableBundle ex = new android.os.PersistableBundle();
            ex.putBoolean("android.content.extra.IS_SENSITIVE", true);
            cd.getDescription().setExtras(ex);
            cm.setPrimaryClip(cd);
            if (clearClip(c)) {
                new android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(new Runnable() {
                    @Override public void run() {
                        try {
                            android.content.ClipData now = cm.getPrimaryClip();
                            if (now != null && now.getItemCount() > 0 && code.equals(String.valueOf(now.getItemAt(0).getText()))) {
                                if (android.os.Build.VERSION.SDK_INT >= 28) cm.clearPrimaryClip();
                                else cm.setPrimaryClip(android.content.ClipData.newPlainText("", ""));
                            }
                        } catch (Throwable ignored) {
                        }
                    }
                }, 30_000L);
            }
        } catch (Throwable ignored) {
        }
    }
}
