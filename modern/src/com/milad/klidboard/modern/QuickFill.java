package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import android.util.Base64;
import android.view.View;

import org.json.JSONArray;
import org.json.JSONObject;

import java.security.KeyStore;
import java.util.ArrayList;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/**
 * "My info": categories (email, password, crypto, card…) each holding several named items.
 * Stored in a separate private prefs file (not in the settings backup), encrypted with an
 * Android Keystore key on Android 6+.
 */
public final class QuickFill {
    private QuickFill() {}

    static final String PREFS = "km_quickfill";

    /** id, label, icon, colour index, shape index, hint for the value, secret */
    public static final class Cat {
        public final String id, label, hint;
        /** 3.12: the user can pick another symbol, colour or a photo for a category (prefs km_qcat_icon_/km_qcat_color_). */
        public String icon;
        public int color;
        public final String defIcon;
        public final int defColor;
        public final String shape;
        public final boolean secret;

        Cat(String id, String label, String icon, int color, String shape, String hint, boolean secret) {
            this.id = id;
            this.label = label;
            this.icon = icon;
            this.color = color;
            this.defIcon = icon;
            this.defColor = color;
            this.shape = shape;
            this.hint = hint;
            this.secret = secret;
        }
    }

    public static final Cat[] CATS = {
            new Cat("email", "ایمیل", "km_ic_mail", Ui.LAPIS, "km_shape_cookie", "name@gmail.com", false),
            new Cat("password", "رمز عبور", "km_ic_password", Ui.SAFFRON, "km_shape_clover", "رمز", true),
            new Cat("crypto", "کریپتو", "km_ic_crypto", Ui.FIROUZEH, "km_shape_soft", "آدرس کیف پول", false),
            new Cat("card", "کارت بانکی", "km_ic_card", Ui.VIOLET, "km_shape_arch", "۱۶ رقم کارت", false),
            new Cat("sheba", "شبا", "km_ic_bank", Ui.LAPIS, "km_shape_wave", "IR…", false),
            new Cat("phone", "موبایل", "km_ic_call", Ui.FIROUZEH, "km_shape_cookie", "09…", false),
            new Cat("address", "آدرس", "km_ic_home", Ui.SAFFRON, "km_shape_soft", "آدرس کامل", false),
            new Cat("postal", "کد پستی", "km_ic_postal", Ui.ROSE, "km_shape_clover", "۱۰ رقم", false),
            new Cat("name", "نام", "km_ic_person", Ui.VIOLET, "km_shape_circle", "نام و نام خانوادگی", false),
            new Cat("national", "کد ملی", "km_s_badge", Ui.ROSE, "km_shape_arch", "۱۰ رقم کد ملی", false),
            new Cat("otp", "کد دومرحله‌ای", "km_s_shield_lock", Ui.FIROUZEH, "km_shape_soft", "کلید راه‌اندازی یا لینک otpauth://", false),
            new Cat("other", "سایر", "km_ic_more", Ui.SLATE, "km_shape_wave", "هر متنی", false),
    };

    /** Categories in the user's order; hidden ones only when includeHidden. */
    /** Applies the user's own symbol / colour / photo for each category. */
    public static void overrides(Context c) {
        try {
            android.content.SharedPreferences sp = android.preference.PreferenceManager.getDefaultSharedPreferences(c);
            for (Cat x : CATS) {
                String ic = sp.getString("km_qcat_icon_" + x.id, "");
                x.icon = ic.length() > 0 ? ic : x.defIcon;
                x.color = sp.getInt("km_qcat_color_" + x.id, x.defColor);
            }
        } catch (Throwable ignored) {
        }
    }

    public static java.util.List<Cat> ordered(Context c, boolean includeHidden) {
        overrides(c);
        android.content.SharedPreferences sp = android.preference.PreferenceManager.getDefaultSharedPreferences(c);
        String o = sp.getString("km_qf_order", "");
        java.util.List<String> hidden = java.util.Arrays.asList(sp.getString("km_qf_hidden", "").split(","));
        java.util.List<Cat> out = new java.util.ArrayList<Cat>();
        for (String id : o.split(",")) for (Cat x : CATS) if (x.id.equals(id) && !out.contains(x)) out.add(x);
        for (Cat x : CATS) if (!out.contains(x)) out.add(x);
        if (!includeHidden) {
            java.util.Iterator<Cat> it = out.iterator();
            while (it.hasNext()) if (hidden.contains(it.next().id)) it.remove();
        }
        return out;
    }

    public static boolean hidden(Context c, String id) {
        String h = android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("km_qf_hidden", "");
        return java.util.Arrays.asList(h.split(",")).contains(id);
    }

    public static Cat cat(String id) {
        for (Cat c : CATS) if (c.id.equals(id)) return c;
        return CATS[CATS.length - 1];
    }

    public static final class Item {
        public String label, value;
        /** 3.9.0: brand badge "bank:melli" / "net:visa" / "coin:btc"; "" = detect from the value, "-" = category icon */
        public String icon = "";
        /** 3.11: pinned items come first, in the app and on the keyboard */
        public boolean pin;
        /** 3.11: extra data; for "national" the birth date as yyyy-mm-dd (Gregorian) */
        public String extra = "";

        public Item(String l, String v) {
            label = l;
            value = v;
        }

        public Item(String l, String v, String i) {
            this(l, v);
            icon = i == null ? "" : i;
        }
    }

    // ------------------------------------------------------------------ crypto storage
    private static final String ALIAS = "klidboard_quickfill";

    private static SecretKey key() throws Exception {
        KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
        ks.load(null);
        if (ks.containsAlias(ALIAS)) return ((KeyStore.SecretKeyEntry) ks.getEntry(ALIAS, null)).getSecretKey();
        KeyGenerator g = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        g.init(new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE).build());
        return g.generateKey();
    }

    static void put(Context c, String k, String v) {
        SharedPreferences p = c.getSharedPreferences(PREFS, 0);
        if (v == null || v.length() == 0) {
            p.edit().remove(k).apply();
            return;
        }
        String stored = "p:" + v;
        if (Build.VERSION.SDK_INT >= 23) {
            try {
                Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
                ci.init(Cipher.ENCRYPT_MODE, key());
                byte[] iv = ci.getIV();
                byte[] enc = ci.doFinal(v.getBytes("UTF-8"));
                stored = "e:" + Base64.encodeToString(iv, Base64.NO_WRAP) + ":" + Base64.encodeToString(enc, Base64.NO_WRAP);
            } catch (Throwable ignored) {
            }
        }
        p.edit().putString(k, stored).apply();
    }

    static String get(Context c, String k) {
        String s = c.getSharedPreferences(PREFS, 0).getString(k, null);
        if (s == null) return "";
        if (s.startsWith("p:")) return s.substring(2);
        if (s.startsWith("e:") && Build.VERSION.SDK_INT >= 23) {
            try {
                String[] parts = s.split(":");
                Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
                ci.init(Cipher.DECRYPT_MODE, key(), new GCMParameterSpec(128, Base64.decode(parts[1], Base64.NO_WRAP)));
                return new String(ci.doFinal(Base64.decode(parts[2], Base64.NO_WRAP)), "UTF-8");
            } catch (Throwable ignored) {
            }
        }
        return "";
    }

    // ------------------------------------------------------------------ items
    public static List<Item> items(Context c, String cat) {
        migrate(c);
        List<Item> out = new ArrayList<Item>();
        try {
            String raw = get(c, "cat_" + cat);
            if (raw.length() == 0) return out;
            JSONArray a = new JSONArray(raw);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                Item it = new Item(o.optString("l"), o.optString("v"), o.optString("i"));
                it.pin = o.optBoolean("p", false);
                it.extra = o.optString("x", "");
                out.add(it);
            }
        } catch (Throwable ignored) {
        }
        pinFirst(out);
        return out;
    }

    /** Stable: pinned items first, each group keeps the user's order. */
    public static void pinFirst(List<Item> list) {
        List<Item> p = new ArrayList<Item>(), r = new ArrayList<Item>();
        for (Item it : list) (it.pin ? p : r).add(it);
        list.clear();
        list.addAll(p);
        list.addAll(r);
    }

    /** Pinned items of every category the keyboard may show without asking for the lock. */
    public static List<Object[]> pinned(Context c) {
        List<Object[]> out = new ArrayList<Object[]>();
        for (Cat cat : ordered(c, false)) {
            if (AppLock.qiNeedsUnlock(c, cat.id)) continue;
            for (Item it : items(c, cat.id)) if (it.pin) out.add(new Object[]{cat, it});
        }
        return out;
    }

    public static void save(Context c, String cat, List<Item> list) {
        try {
            JSONArray a = new JSONArray();
            for (Item it : list) {
                if (it.value == null || it.value.length() == 0) continue;
                JSONObject o = new JSONObject();
                o.put("l", it.label == null ? "" : it.label);
                o.put("v", it.value);
                if (it.icon != null && it.icon.length() > 0) o.put("i", it.icon);
                if (it.pin) o.put("p", true);
                if (it.extra != null && it.extra.length() > 0) o.put("x", it.extra);
                a.put(o);
            }
            put(c, "cat_" + cat, a.length() == 0 ? "" : a.toString());
        } catch (Throwable ignored) {
        }
    }

    /** One-time move from the 3.1 single-field layout. */
    static void migrate(Context c) {
        SharedPreferences p = c.getSharedPreferences(PREFS, 0);
        if (p.getBoolean("v2", false)) return;
        p.edit().putBoolean("v2", true).apply();
        String[][] old = {{"email", "email", ""}, {"email2", "email", ""}, {"password", "password", "رمز ۱"}, {"password2", "password", "رمز ۲"},
                {"crypto", "crypto", ""}, {"crypto2", "crypto", ""}, {"card", "card", ""}, {"sheba", "sheba", ""}, {"phone", "phone", ""},
                {"address", "address", ""}, {"postal", "postal", ""}, {"name", "name", ""}};
        for (String[] o : old) {
            String v = get(c, o[0]);
            if (v.length() == 0) continue;
            List<Item> l = itemsRaw(c, o[1]);
            l.add(new Item(o[2], v));
            save(c, o[1], l);
            put(c, o[0], "");
        }
        for (int i = 1; i <= 4; i++) {
            String v = get(c, "custom" + i);
            if (v.length() == 0) continue;
            List<Item> l = itemsRaw(c, "other");
            l.add(new Item(get(c, "custom" + i + "_label"), v));
            save(c, "other", l);
            put(c, "custom" + i, "");
            put(c, "custom" + i + "_label", "");
        }
    }

    private static List<Item> itemsRaw(Context c, String cat) {
        List<Item> out = new ArrayList<Item>();
        try {
            String raw = get(c, "cat_" + cat);
            if (raw.length() == 0) return out;
            JSONArray a = new JSONArray(raw);
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                Item it = new Item(o.optString("l"), o.optString("v"), o.optString("i"));
                it.pin = o.optBoolean("p", false);
                it.extra = o.optString("x", "");
                out.add(it);
            }
        } catch (Throwable ignored) {
        }
        return out;
    }

    /** What to show for an item without revealing secrets. */
    public static String preview(Cat cat, Item it) {
        String v = it.value;
        if (cat.secret) return "••••••••";
        if ("otp".equals(cat.id)) {
            String code = Totp.code(v);
            String sec = String.valueOf(Totp.left(v));
            if (!Lang.en()) sec = Tools.faDigits(sec);
            // isolate the digits so a right-to-left line never shows «774 491» for 491774
            return code == null ? Lang.t("کلید نامعتبر") : "\u2066" + Totp.pretty(code) + "\u2069  ·  " + Lang.f("%s ثانیه", sec);
        }
        if ("card".equals(cat.id) && v.length() > 4) return "•••• " + v.substring(v.length() - 4);
        if ("sheba".equals(cat.id) && v.length() > 8) return v.substring(0, 4) + "…" + v.substring(v.length() - 4);
        if ("national".equals(cat.id) && it.extra != null && it.extra.length() == 10)
            return v + " · " + NationalId.dateJalali(it.extra);
        if ("crypto".equals(cat.id) && v.length() > 14) return v.substring(0, 6) + "…" + v.substring(v.length() - 6);
        if (v.length() > 34) return v.substring(0, 34) + "…";
        return v;
    }

    /** Smart bar 👤 button: opens the info menu over the keyboard. */
    public static void toggle(final InputMethodService ims, View button) {
        InfoPanel.toggle(ims);
    }
}
