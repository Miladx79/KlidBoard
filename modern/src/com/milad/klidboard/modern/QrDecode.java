package com.milad.klidboard.modern;

import android.graphics.Bitmap;

import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.LuminanceSource;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.RGBLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.common.GlobalHistogramBinarizer;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.qrcode.QRCodeReader;

import java.util.EnumMap;
import java.util.Map;

/** 3.17: reads QR codes (ZXing core, Apache 2.0, vendored under modern/src/com/google/zxing – QR only). */
public final class QrDecode {
    private QrDecode() {}

    private static Map<DecodeHintType, Object> hints(boolean hard) {
        Map<DecodeHintType, Object> h = new EnumMap<DecodeHintType, Object>(DecodeHintType.class);
        if (hard) h.put(DecodeHintType.TRY_HARDER, Boolean.TRUE);
        h.put(DecodeHintType.CHARACTER_SET, "UTF-8");
        return h;
    }

    static String decode(LuminanceSource src, boolean hard) {
        QRCodeReader r = new QRCodeReader();
        try {
            Result res = r.decode(new BinaryBitmap(new HybridBinarizer(src)), hints(hard));
            return res.getText();
        } catch (Throwable ignored) {
        }
        r.reset();
        if (hard) {
            try {
                Result res = r.decode(new BinaryBitmap(new GlobalHistogramBinarizer(src)), hints(true));
                return res.getText();
            } catch (Throwable ignored) {
            }
            try {
                // light code on a dark screen (dark mode apps)
                Result res = r.decode(new BinaryBitmap(new HybridBinarizer(src.invert())), hints(true));
                return res.getText();
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    /** A photo or screenshot: tried at a few sizes (big screenshots decode faster and better when scaled down). */
    public static String decode(Bitmap bmp) {
        if (bmp == null) return null;
        int[] targets = {0, 1200, 800, 1800};
        for (int t : targets) {
            Bitmap b = bmp;
            try {
                int m = Math.max(bmp.getWidth(), bmp.getHeight());
                if (t > 0) {
                    if (m <= t && t != 1800) continue;
                    float k = (float) t / m;
                    b = Bitmap.createScaledBitmap(bmp, Math.max(1, Math.round(bmp.getWidth() * k)), Math.max(1, Math.round(bmp.getHeight() * k)), true);
                } else if (m > 2400) continue;
                int w = b.getWidth(), h = b.getHeight();
                int[] px = new int[w * h];
                b.getPixels(px, 0, w, 0, 0, w, h);
                String s = decode(new RGBLuminanceSource(w, h, px), true);
                if (s != null) return s;
            } catch (Throwable ignored) {
            }
        }
        return null;
    }

    /** One camera preview frame (NV21), only the square in the middle. */
    public static String decodeYuv(byte[] data, int w, int h) {
        try {
            int side = (int) (Math.min(w, h) * 0.8f);
            int left = (w - side) / 2, top = (h - side) / 2;
            String s = decode(new PlanarYUVLuminanceSource(data, w, h, left, top, side, side, false), false);
            if (s != null) return s;
            return decode(new PlanarYUVLuminanceSource(data, w, h, 0, 0, w, h, false), false);
        } catch (Throwable t) {
            return null;
        }
    }
}
