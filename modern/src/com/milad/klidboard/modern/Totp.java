package com.milad.klidboard.modern;

import android.net.Uri;

import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * 3.11 two-step codes (RFC 6238, the same as Google Authenticator). The secret is kept like every Quick Info
 * value (encrypted with the Keystore); the code is made on the phone, nothing goes online.
 * The stored value is either a Base32 secret or a whole otpauth:// link.
 */
public final class Totp {
    private Totp() {}

    public static final class Spec {
        public byte[] key;
        public int digits = 6, period = 30;
        public String algo = "HmacSHA1", issuer = "", account = "";
    }

    public static Spec parse(String v) {
        if (v == null) return null;
        v = v.trim();
        Spec s = new Spec();
        String secret = v;
        try {
            if (v.toLowerCase(Locale.US).startsWith("otpauth://")) {
                Uri u = Uri.parse(v);
                secret = u.getQueryParameter("secret");
                String d = u.getQueryParameter("digits"), p = u.getQueryParameter("period"), a = u.getQueryParameter("algorithm");
                if (d != null) s.digits = Math.max(6, Math.min(8, Integer.parseInt(d)));
                if (p != null) s.period = Math.max(10, Math.min(120, Integer.parseInt(p)));
                if (a != null) {
                    String A = a.toUpperCase(Locale.US);
                    if (A.contains("256")) s.algo = "HmacSHA256";
                    else if (A.contains("512")) s.algo = "HmacSHA512";
                }
                String path = u.getPath() == null ? "" : u.getPath().replaceFirst("^/", "");
                int c = path.indexOf(':');
                s.account = c >= 0 ? path.substring(c + 1).trim() : path;
                s.issuer = u.getQueryParameter("issuer") != null ? u.getQueryParameter("issuer") : c >= 0 ? path.substring(0, c) : "";
            }
        } catch (Throwable t) {
            return null;
        }
        s.key = base32(secret);
        return s.key == null || s.key.length < 5 ? null : s;
    }

    public static boolean valid(String v) {
        return parse(v) != null;
    }

    static byte[] base32(String s) {
        if (s == null) return null;
        s = s.replace(" ", "").replace("-", "").replace("=", "").toUpperCase(Locale.US);
        if (s.length() == 0) return null;
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        int buf = 0, bits = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567".indexOf(s.charAt(i));
            if (v < 0) return null;
            buf = (buf << 5) | v;
            bits += 5;
            if (bits >= 8) {
                out.write((buf >> (bits - 8)) & 0xFF);
                bits -= 8;
            }
        }
        return out.toByteArray();
    }

    public static String code(Spec s, long nowMs) {
        try {
            long t = nowMs / 1000L / s.period;
            byte[] msg = new byte[8];
            for (int i = 7; i >= 0; i--) {
                msg[i] = (byte) (t & 0xFF);
                t >>= 8;
            }
            Mac mac = Mac.getInstance(s.algo);
            mac.init(new SecretKeySpec(s.key, s.algo));
            byte[] h = mac.doFinal(msg);
            int o = h[h.length - 1] & 0x0F;
            int bin = ((h[o] & 0x7F) << 24) | ((h[o + 1] & 0xFF) << 16) | ((h[o + 2] & 0xFF) << 8) | (h[o + 3] & 0xFF);
            int mod = 1;
            for (int i = 0; i < s.digits; i++) mod *= 10;
            String c = String.valueOf(bin % mod);
            while (c.length() < s.digits) c = "0" + c;
            return c;
        } catch (Throwable e) {
            return null;
        }
    }

    public static String code(String v) {
        Spec s = parse(v);
        return s == null ? null : code(s, System.currentTimeMillis());
    }

    /** Seconds left for the current code. */
    public static int left(String v) {
        Spec s = parse(v);
        int p = s == null ? 30 : s.period;
        return (int) (p - (System.currentTimeMillis() / 1000L) % p);
    }

    /** «123 456» for reading. */
    public static String pretty(String c) {
        if (c == null) return "";
        int h = c.length() / 2;
        return c.substring(0, h) + " " + c.substring(h);
    }
}
