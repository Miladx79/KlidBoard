package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;

import org.json.JSONArray;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.List;

import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * 3.26: Server-free E2EE messaging engine (inspired by KryptEY).
 * Uses pure Java EC P-256 ECDH + SHA-256 key derivation + AES-256/GCM/NoPadding (API 21+).
 * Supports raw mode ([KB:...]) and Fairytale decoy mode (zero-width Unicode steganography inside innocent text).
 */
public final class E2eeStore {
    private E2eeStore() {}

    private static final String P = "nx_e2ee";
    private static final char ZW0 = '\u200B'; // zero-width space = bit 0
    private static final char ZW1 = '\u200C'; // ZWNJ = bit 1
    private static final char ZWS = '\u200D'; // ZWJ = sentinel start/end

    public static final class Contact {
        public final String name;
        public final String pubB64;

        public Contact(String n, String p) {
            name = n;
            pubB64 = p;
        }
    }

    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences(P, 0);
    }

    private static void ensureKeys(Context c) throws Exception {
        SharedPreferences s = sp(c);
        if (s.contains("priv") && s.contains("pub")) return;
        KeyPairGenerator kpg = KeyPairGenerator.getInstance("EC");
        kpg.initialize(new ECGenParameterSpec("secp256r1"), new SecureRandom());
        KeyPair kp = kpg.generateKeyPair();
        s.edit()
                .putString("priv", Base64.encodeToString(kp.getPrivate().getEncoded(), Base64.NO_WRAP))
                .putString("pub", Base64.encodeToString(kp.getPublic().getEncoded(), Base64.NO_WRAP))
                .apply();
    }

    public static String myPublicKey(Context c) {
        try {
            ensureKeys(c);
            return sp(c).getString("pub", "");
        } catch (Throwable t) {
            return "";
        }
    }

    public static String fingerprint(String pubB64) {
        try {
            byte[] b = Base64.decode(pubB64, Base64.NO_WRAP);
            byte[] h = MessageDigest.getInstance("SHA-256").digest(b);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                if (i > 0) sb.append(':');
                sb.append(String.format(java.util.Locale.US, "%02X", h[i] & 0xFF));
            }
            return sb.toString();
        } catch (Throwable t) {
            return "—";
        }
    }

    public static List<Contact> contacts(Context c) {
        List<Contact> out = new ArrayList<Contact>();
        try {
            JSONArray a = new JSONArray(sp(c).getString("contacts", "[]"));
            for (int i = 0; i < a.length(); i++) {
                JSONObject o = a.getJSONObject(i);
                out.add(new Contact(o.getString("n"), o.getString("k")));
            }
        } catch (Throwable ignored) {}
        return out;
    }

    public static boolean addContact(Context c, String name, String pubB64) {
        try {
            byte[] kb = Base64.decode(pubB64.trim(), Base64.NO_WRAP);
            KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(kb));
            JSONArray a = new JSONArray(sp(c).getString("contacts", "[]"));
            JSONObject o = new JSONObject();
            o.put("n", name.trim());
            o.put("k", pubB64.trim());
            a.put(o);
            sp(c).edit().putString("contacts", a.toString()).apply();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    public static void removeContact(Context c, int idx) {
        try {
            JSONArray a = new JSONArray(sp(c).getString("contacts", "[]"));
            JSONArray n = new JSONArray();
            for (int i = 0; i < a.length(); i++) if (i != idx) n.put(a.get(i));
            sp(c).edit().putString("contacts", n.toString()).apply();
        } catch (Throwable ignored) {}
    }

    private static SecretKeySpec sharedKey(Context c, String peerPubB64) throws Exception {
        ensureKeys(c);
        KeyFactory kf = KeyFactory.getInstance("EC");
        PrivateKey priv = kf.generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(sp(c).getString("priv", ""), Base64.NO_WRAP)));
        PublicKey pub = kf.generatePublic(new X509EncodedKeySpec(Base64.decode(peerPubB64.trim(), Base64.NO_WRAP)));
        KeyAgreement ka = KeyAgreement.getInstance("ECDH");
        ka.init(priv);
        ka.doPhase(pub, true);
        byte[] secret = ka.generateSecret();
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(secret);
        return new SecretKeySpec(digest, "AES");
    }

    public static String encryptRaw(Context c, String peerPubB64, String plain) throws Exception {
        SecretKeySpec key = sharedKey(c, peerPubB64);
        byte[] iv = new byte[12];
        new SecureRandom().nextBytes(iv);
        Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
        ci.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
        byte[] ct = ci.doFinal(plain.getBytes(StandardCharsets.UTF_8));
        byte[] out = new byte[iv.length + ct.length];
        System.arraycopy(iv, 0, out, 0, iv.length);
        System.arraycopy(ct, 0, out, iv.length, ct.length);
        return "[KB:" + Base64.encodeToString(out, Base64.NO_WRAP) + "]";
    }

    public static String decrypt(Context c, String peerPubB64, String input) throws Exception {
        String raw = extractFromFairytale(input);
        if (raw == null) {
            int s = input.indexOf("[KB:");
            int e = s >= 0 ? input.indexOf(']', s) : -1;
            if (s < 0 || e < 0) throw new IllegalArgumentException("No encrypted payload found");
            raw = input.substring(s + 4, e);
        }
        byte[] blob = Base64.decode(raw.trim(), Base64.NO_WRAP);
        if (blob.length < 13) throw new IllegalArgumentException("Truncated");
        byte[] iv = new byte[12];
        byte[] ct = new byte[blob.length - 12];
        System.arraycopy(blob, 0, iv, 0, 12);
        System.arraycopy(blob, 12, ct, 0, ct.length);
        SecretKeySpec key = sharedKey(c, peerPubB64);
        Cipher ci = Cipher.getInstance("AES/GCM/NoPadding");
        ci.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, iv));
        return new String(ci.doFinal(ct), StandardCharsets.UTF_8);
    }

    /** Hides an encrypted [KB:...] payload inside an innocent decoy sentence using zero-width chars. */
    public static String encodeFairytale(String decoy, String rawToken) {
        String payload = rawToken.startsWith("[KB:") && rawToken.endsWith("]")
                ? rawToken.substring(4, rawToken.length() - 1) : rawToken;
        byte[] bytes = payload.getBytes(StandardCharsets.US_ASCII);
        StringBuilder zw = new StringBuilder();
        zw.append(ZWS);
        for (byte b : bytes) {
            for (int bit = 7; bit >= 0; bit--) {
                zw.append(((b >> bit) & 1) == 1 ? ZW1 : ZW0);
            }
        }
        zw.append(ZWS);
        String d = decoy == null || decoy.trim().isEmpty() ? Lang.t("امروز هوا عالی بود!") : decoy.trim();
        return d + zw.toString();
    }

    private static String extractFromFairytale(String s) {
        if (s == null) return null;
        int a = s.indexOf(ZWS);
        int b = a >= 0 ? s.indexOf(ZWS, a + 1) : -1;
        if (a < 0 || b < 0 || b <= a + 8) return null;
        String bits = s.substring(a + 1, b);
        if (bits.length() % 8 != 0) return null;
        byte[] out = new byte[bits.length() / 8];
        for (int i = 0; i < out.length; i++) {
            int val = 0;
            for (int k = 0; k < 8; k++) {
                char ch = bits.charAt(i * 8 + k);
                if (ch != ZW0 && ch != ZW1) return null;
                val = (val << 1) | (ch == ZW1 ? 1 : 0);
            }
            out[i] = (byte) val;
        }
        return new String(out, StandardCharsets.US_ASCII);
    }
}
