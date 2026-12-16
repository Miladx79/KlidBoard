package com.milad.klidboard.modern;

import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/**
 * Two-step codes, the same as Google Authenticator: TOTP (RFC 6238, time based) and HOTP (RFC 4226, counter
 * based), SHA-1 / SHA-256 / SHA-512, 6–8 digits, any period. Codes are made on the phone; nothing goes online.
 * 3.17: the authenticator stores every account as a full otpauth:// link (encrypted with the Keystore, like every
 * Quick Info value); a bare Base32 secret from older versions still works.
 * Pure Java (no android.*), so it is tested on the build machine too.
 */
public final class Totp {
    private Totp() {}

    public static final class Spec {
        public byte[] key;
        public int digits = 6, period = 30;
        public String algo = "HmacSHA1", issuer = "", account = "";
        /** "totp" or "hotp" */
        public String type = "totp";
        /** HOTP: the counter of the code shown now */
        public long counter;

        public boolean hotp() {
            return "hotp".equals(type);
        }

        public String algoName() {
            return algo.endsWith("256") ? "SHA256" : algo.endsWith("512") ? "SHA512" : "SHA1";
        }

        /** Issuer and account the way Google Authenticator shows them: «Google (me@gmail.com)». */
        public String title() {
            if (issuer.length() > 0 && account.length() > 0 && !account.equalsIgnoreCase(issuer)) return issuer + " (" + account + ")";
            return issuer.length() > 0 ? issuer : account;
        }

        public Spec copy() {
            Spec s = new Spec();
            s.key = key == null ? null : key.clone();
            s.digits = digits; s.period = period; s.algo = algo; s.issuer = issuer; s.account = account; s.type = type; s.counter = counter;
            return s;
        }
    }

    // ------------------------------------------------------------------ parse / build

    public static Spec parse(String v) {
        if (v == null) return null;
        v = v.trim();
        Spec s = new Spec();
        String secret = v;
        try {
            if (v.regionMatches(true, 0, "otpauth://", 0, 10)) {
                String rest = v.substring(10);
                int sl = rest.indexOf('/');
                if (sl < 0) return null;
                String type = rest.substring(0, sl).toLowerCase(Locale.US);
                if (!type.equals("totp") && !type.equals("hotp")) return null;
                s.type = type;
                rest = rest.substring(sl + 1);
                int q = rest.indexOf('?');
                String label = dec(q >= 0 ? rest.substring(0, q) : rest);
                String query = q >= 0 ? rest.substring(q + 1) : "";
                secret = null;
                String issuerParam = null;
                for (String kv : query.split("&")) {
                    int e = kv.indexOf('=');
                    if (e <= 0) continue;
                    String k = kv.substring(0, e).toLowerCase(Locale.US), val = dec(kv.substring(e + 1));
                    if (k.equals("secret")) secret = val;
                    else if (k.equals("issuer")) issuerParam = val;
                    else if (k.equals("digits")) s.digits = Math.max(6, Math.min(8, Integer.parseInt(val.trim())));
                    else if (k.equals("period")) s.period = Math.max(5, Math.min(300, Integer.parseInt(val.trim())));
                    else if (k.equals("counter")) s.counter = Math.max(0, Long.parseLong(val.trim()));
                    else if (k.equals("algorithm")) {
                        String A = val.toUpperCase(Locale.US);
                        if (A.contains("256")) s.algo = "HmacSHA256";
                        else if (A.contains("512")) s.algo = "HmacSHA512";
                    }
                }
                int c = label.indexOf(':');
                s.account = (c >= 0 ? label.substring(c + 1) : label).trim();
                String li = c >= 0 ? label.substring(0, c).trim() : "";
                s.issuer = issuerParam != null && issuerParam.trim().length() > 0 ? issuerParam.trim() : li;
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

    /** The account as an otpauth:// link (what is stored, and what a QR code of one account holds). */
    public static String toUri(Spec s) {
        StringBuilder b = new StringBuilder("otpauth://").append(s.hotp() ? "hotp" : "totp").append('/');
        String label = s.issuer.length() > 0 ? enc(s.issuer) + ":" + enc(s.account) : enc(s.account);
        b.append(label).append("?secret=").append(base32(s.key));
        if (s.issuer.length() > 0) b.append("&issuer=").append(enc(s.issuer));
        if (!"HmacSHA1".equals(s.algo)) b.append("&algorithm=").append(s.algoName());
        if (s.digits != 6) b.append("&digits=").append(s.digits);
        if (s.hotp()) b.append("&counter=").append(s.counter);
        else if (s.period != 30) b.append("&period=").append(s.period);
        return b.toString();
    }

    private static String dec(String s) {
        try {
            return java.net.URLDecoder.decode(s.replace("+", "%2B"), "UTF-8");
        } catch (Throwable t) {
            return s;
        }
    }

    private static String enc(String s) {
        try {
            return java.net.URLEncoder.encode(s, "UTF-8").replace("+", "%20");
        } catch (Throwable t) {
            return s;
        }
    }

    // ------------------------------------------------------------------ base32

    static final String B32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";

    static byte[] base32(String s) {
        if (s == null) return null;
        s = s.replace(" ", "").replace("-", "").replace("=", "").toUpperCase(Locale.US);
        if (s.length() == 0) return null;
        java.io.ByteArrayOutputStream out = new java.io.ByteArrayOutputStream();
        int buf = 0, bits = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = B32.indexOf(s.charAt(i));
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

    static String base32(byte[] b) {
        StringBuilder sb = new StringBuilder();
        int buf = 0, bits = 0;
        for (byte x : b) {
            buf = (buf << 8) | (x & 0xFF);
            bits += 8;
            while (bits >= 5) {
                sb.append(B32.charAt((buf >> (bits - 5)) & 31));
                bits -= 5;
            }
        }
        if (bits > 0) sb.append(B32.charAt((buf << (5 - bits)) & 31));
        return sb.toString();
    }

    // ------------------------------------------------------------------ codes

    /** HOTP value for one counter (RFC 4226). */
    public static String hotp(byte[] key, String algo, int digits, long counter) {
        try {
            long t = counter;
            byte[] msg = new byte[8];
            for (int i = 7; i >= 0; i--) {
                msg[i] = (byte) (t & 0xFF);
                t >>= 8;
            }
            Mac mac = Mac.getInstance(algo);
            mac.init(new SecretKeySpec(key, algo));
            byte[] h = mac.doFinal(msg);
            int o = h[h.length - 1] & 0x0F;
            int bin = ((h[o] & 0x7F) << 24) | ((h[o + 1] & 0xFF) << 16) | ((h[o + 2] & 0xFF) << 8) | (h[o + 3] & 0xFF);
            int mod = 1;
            for (int i = 0; i < digits; i++) mod *= 10;
            String c = String.valueOf(bin % mod);
            while (c.length() < digits) c = "0" + c;
            return c;
        } catch (Throwable e) {
            return null;
        }
    }

    /** The code to show now: TOTP from the clock, HOTP from the stored counter. */
    public static String code(Spec s, long nowMs) {
        if (s == null) return null;
        return hotp(s.key, s.algo, s.digits, s.hotp() ? s.counter : ((nowMs / 1000L) / s.period));
    }

    /** TOTP only: the code of the next period (Google Authenticator shows it in the last seconds). */
    public static String next(Spec s, long nowMs) {
        if (s == null || s.hotp()) return null;
        return hotp(s.key, s.algo, s.digits, ((nowMs / 1000L) / s.period) + 1);
    }

    public static String code(String v) {
        Spec s = parse(v);
        return s == null ? null : code(s, System.currentTimeMillis());
    }

    /** Seconds left for the current code. */
    public static int left(String v) {
        Spec s = parse(v);
        return left(s, System.currentTimeMillis());
    }

    public static int left(Spec s, long nowMs) {
        int p = s == null ? 30 : s.period;
        return (int) (p - (nowMs / 1000L) % p);
    }

    /** Fraction of the period still left, 1 → 0 (for the countdown ring). */
    public static float fraction(Spec s, long nowMs) {
        int p = s == null ? 30 : s.period;
        long ms = p * 1000L;
        return 1f - (float) (nowMs % ms) / ms;
    }

    /** «123 456» / «1234 5678» for reading. */
    public static String pretty(String c) {
        if (c == null) return "";
        int h = c.length() == 7 ? 3 : c.length() / 2;
        return c.substring(0, h) + " " + c.substring(h);
    }

    /** A new random secret (160 bits, like most sites). */
    static byte[] randomKey() {
        byte[] b = new byte[20];
        new java.security.SecureRandom().nextBytes(b);
        return b;
    }
}
