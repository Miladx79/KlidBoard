package com.milad.klidboard.modern;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * 3.17: Google Authenticator's «Transfer accounts» QR codes (otpauth-migration://offline?data=…): a base64
 * protobuf MigrationPayload {repeated OtpParameters otp_parameters = 1; int32 version = 2; int32 batch_size = 3;
 * int32 batch_index = 4; int32 batch_id = 5}, OtpParameters {bytes secret = 1; string name = 2; string issuer = 3;
 * Algorithm algorithm = 4 (1 SHA1, 2 SHA256, 3 SHA512, 4 MD5); DigitCount digits = 5 (1 six, 2 eight);
 * OtpType type = 6 (1 HOTP, 2 TOTP); int64 counter = 7}.
 * Import reads it (so accounts move over from Google Authenticator in one scan), export writes it (so they move
 * back, or to any app that reads Google's format). Pure Java, no protobuf library.
 */
public final class AuthMigration {
    private AuthMigration() {}

    public static final String PREFIX = "otpauth-migration://offline?data=";
    /** Google puts about 10 accounts in one code; keeps the QR easy to scan. */
    public static final int PER_CODE = 8;

    public static final class Batch {
        public final List<Totp.Spec> accounts = new ArrayList<Totp.Spec>();
        public int size = 1, index, id;
    }

    public static boolean isMigration(String s) {
        return s != null && s.trim().toLowerCase(java.util.Locale.US).startsWith("otpauth-migration://");
    }

    // ------------------------------------------------------------------ decode

    public static Batch decode(String uri) {
        if (!isMigration(uri)) return null;
        try {
            String u = uri.trim();
            int q = u.indexOf("data=");
            if (q < 0) return null;
            String data = u.substring(q + 5);
            int amp = data.indexOf('&');
            if (amp >= 0) data = data.substring(0, amp);
            data = java.net.URLDecoder.decode(data.replace("+", "%2B"), "UTF-8");
            byte[] buf = b64dec(data);
            if (buf == null) return null;
            Batch b = new Batch();
            int[] p = {0};
            while (p[0] < buf.length) {
                long tag = varint(buf, p);
                int field = (int) (tag >>> 3), wt = (int) (tag & 7);
                if (field == 1 && wt == 2) {
                    int len = (int) varint(buf, p);
                    Totp.Spec s = otp(buf, p[0], p[0] + len);
                    p[0] += len;
                    if (s != null) b.accounts.add(s);
                } else if (wt == 0) {
                    long v = varint(buf, p);
                    if (field == 3) b.size = (int) Math.max(1, v);
                    else if (field == 4) b.index = (int) v;
                    else if (field == 5) b.id = (int) v;
                } else skip(buf, p, wt);
            }
            return b;
        } catch (Throwable t) {
            return null;
        }
    }

    private static Totp.Spec otp(byte[] buf, int from, int to) throws Exception {
        Totp.Spec s = new Totp.Spec();
        int[] p = {from};
        int type = 2;
        while (p[0] < to) {
            long tag = varint(buf, p);
            int field = (int) (tag >>> 3), wt = (int) (tag & 7);
            if (wt == 2) {
                int len = (int) varint(buf, p);
                byte[] v = new byte[len];
                System.arraycopy(buf, p[0], v, 0, len);
                p[0] += len;
                if (field == 1) s.key = v;
                else if (field == 2) s.account = new String(v, "UTF-8");
                else if (field == 3) s.issuer = new String(v, "UTF-8");
            } else if (wt == 0) {
                long v = varint(buf, p);
                if (field == 4) s.algo = v == 2 ? "HmacSHA256" : v == 3 ? "HmacSHA512" : "HmacSHA1";
                else if (field == 5) s.digits = v == 2 ? 8 : 6;
                else if (field == 6) type = (int) v;
                else if (field == 7) s.counter = v;
            } else skip(buf, p, wt);
        }
        s.type = type == 1 ? "hotp" : "totp";
        // Google writes «issuer:name» into name when it came from a label like that
        int c = s.account.indexOf(':');
        if (c > 0) {
            String li = s.account.substring(0, c).trim();
            if (s.issuer.length() == 0) s.issuer = li;
            if (li.equalsIgnoreCase(s.issuer)) s.account = s.account.substring(c + 1).trim();
        }
        return s.key == null || s.key.length == 0 ? null : s;
    }

    private static long varint(byte[] b, int[] p) {
        long r = 0;
        int shift = 0;
        while (true) {
            int x = b[p[0]++] & 0xFF;
            r |= (long) (x & 0x7F) << shift;
            if ((x & 0x80) == 0) return r;
            shift += 7;
            if (shift > 63) throw new IllegalArgumentException("varint");
        }
    }

    private static void skip(byte[] b, int[] p, int wt) {
        if (wt == 0) varint(b, p);
        else if (wt == 1) p[0] += 8;
        else if (wt == 2) {
            int len = (int) varint(b, p);
            p[0] += len;
        } else if (wt == 5) p[0] += 4;
        else throw new IllegalArgumentException("wire type " + wt);
    }

    // ------------------------------------------------------------------ encode

    /** One or more QR texts holding every account (PER_CODE each), numbered like Google's. */
    public static List<String> encode(List<Totp.Spec> all) {
        List<String> out = new ArrayList<String>();
        int n = Math.max(1, (all.size() + PER_CODE - 1) / PER_CODE);
        int id = new java.security.SecureRandom().nextInt(Integer.MAX_VALUE);
        for (int i = 0; i < n; i++) {
            ByteArrayOutputStream o = new ByteArrayOutputStream();
            for (int j = i * PER_CODE; j < Math.min(all.size(), (i + 1) * PER_CODE); j++) {
                byte[] e = otpBytes(all.get(j));
                tag(o, 1, 2);
                vint(o, e.length);
                o.write(e, 0, e.length);
            }
            tag(o, 2, 0); vint(o, 1);
            tag(o, 3, 0); vint(o, n);
            tag(o, 4, 0); vint(o, i);
            tag(o, 5, 0); vint(o, id);
            try {
                out.add(PREFIX + java.net.URLEncoder.encode(b64enc(o.toByteArray()), "UTF-8"));
            } catch (Throwable ignored) {
            }
        }
        return out;
    }

    private static byte[] otpBytes(Totp.Spec s) {
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        bytes(o, 1, s.key);
        try {
            bytes(o, 2, s.account.getBytes("UTF-8"));
            bytes(o, 3, s.issuer.getBytes("UTF-8"));
        } catch (Throwable ignored) {
        }
        tag(o, 4, 0); vint(o, s.algo.endsWith("256") ? 2 : s.algo.endsWith("512") ? 3 : 1);
        tag(o, 5, 0); vint(o, s.digits == 8 ? 2 : 1);
        tag(o, 6, 0); vint(o, s.hotp() ? 1 : 2);
        if (s.hotp()) {
            tag(o, 7, 0);
            vint(o, s.counter);
        }
        return o.toByteArray();
    }

    private static void bytes(ByteArrayOutputStream o, int field, byte[] v) {
        tag(o, field, 2);
        vint(o, v.length);
        o.write(v, 0, v.length);
    }

    private static void tag(ByteArrayOutputStream o, int field, int wt) {
        vint(o, ((long) field << 3) | wt);
    }

    private static void vint(ByteArrayOutputStream o, long v) {
        while ((v & ~0x7FL) != 0) {
            o.write((int) ((v & 0x7F) | 0x80));
            v >>>= 7;
        }
        o.write((int) v);
    }

    // ------------------------------------------------------------------ base64 (java.util.Base64 needs API 26)

    private static final String A = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/";

    static String b64enc(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < b.length; i += 3) {
            int n = (b[i] & 0xFF) << 16 | (i + 1 < b.length ? (b[i + 1] & 0xFF) << 8 : 0) | (i + 2 < b.length ? b[i + 2] & 0xFF : 0);
            sb.append(A.charAt(n >> 18 & 63)).append(A.charAt(n >> 12 & 63));
            sb.append(i + 1 < b.length ? A.charAt(n >> 6 & 63) : '=');
            sb.append(i + 2 < b.length ? A.charAt(n & 63) : '=');
        }
        return sb.toString();
    }

    static byte[] b64dec(String s) {
        s = s.replace('-', '+').replace('_', '/').replaceAll("[\\s=]", "");
        ByteArrayOutputStream o = new ByteArrayOutputStream();
        int buf = 0, bits = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = A.indexOf(s.charAt(i));
            if (v < 0) return null;
            buf = (buf << 6) | v;
            bits += 6;
            if (bits >= 8) {
                o.write((buf >> (bits - 8)) & 0xFF);
                bits -= 8;
            }
        }
        return o.toByteArray();
    }
}
