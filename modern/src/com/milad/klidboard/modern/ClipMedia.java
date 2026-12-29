package com.milad.klidboard.modern;

import android.content.ClipDescription;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/**
 * 3.26: Recent screenshots & rich-content commit helper (commitContent API 25+).
 * Shared by ClipPanel (recent screenshots), StickerPanel (text stickers / BigMoji / mashup),
 * and GifPanel (local GIF/sticker vault).
 */
public final class ClipMedia {
    private ClipMedia() {}

    public static final class Shot {
        public final Uri uri;
        public final String name;
        public final long dateSec;

        Shot(Uri u, String n, long d) {
            uri = u;
            name = n;
            dateSec = d;
        }
    }

    public static boolean acceptsMime(EditorInfo ei, String mime) {
        if (ei == null || Build.VERSION.SDK_INT < 25) return false;
        String[] mimes = ei.contentMimeTypes;
        if (mimes == null || mimes.length == 0) return false;
        for (String m : mimes) {
            if (m == null) continue;
            if (m.equalsIgnoreCase(mime) || m.equals("*/*")) return true;
            if (m.endsWith("/*")) {
                String p = m.substring(0, m.length() - 1);
                if (mime.toLowerCase(java.util.Locale.US).startsWith(p.toLowerCase(java.util.Locale.US))) return true;
            }
        }
        return false;
    }

    public static boolean acceptsAnyImage(EditorInfo ei) {
        return acceptsMime(ei, "image/png") || acceptsMime(ei, "image/webp")
                || acceptsMime(ei, "image/jpeg") || acceptsMime(ei, "image/gif");
    }

    /** Sends a file inside ShareProvider.dir(ctx) to the active editor via commitContent (API 25+). */
    public static boolean commitFile(Context ctx, InputConnection ic, EditorInfo ei, File file, String mime, String label) {
        if (ctx == null || ic == null || file == null || !file.exists()) return false;
        if (Build.VERSION.SDK_INT < 25) return false;
        try {
            if (ei != null && ei.contentMimeTypes != null && ei.contentMimeTypes.length > 0 && !acceptsMime(ei, mime)) {
                // Allow image/png fallback if target accepts generic image/*
                if (!acceptsAnyImage(ei)) return false;
            }
            Uri uri = ShareProvider.uri(ctx, file);
            ClipDescription desc = new ClipDescription(label == null ? "KlidBoard" : label, new String[]{mime});
            InputContentInfo info = new InputContentInfo(uri, desc, null);
            int flags = InputConnection.INPUT_CONTENT_GRANT_READ_URI_PERMISSION;
            return ic.commitContent(info, flags, null);
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** Copies a content:// image URI to ShareProvider cache so commitContent can grant read access cleanly. */
    public static File stageUri(Context ctx, Uri src, String outName) {
        InputStream in = null;
        FileOutputStream out = null;
        try {
            File dst = new File(ShareProvider.dir(ctx), outName);
            in = ctx.getContentResolver().openInputStream(src);
            if (in == null) return null;
            out = new FileOutputStream(dst);
            byte[] buf = new byte[16384];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            out.flush();
            return dst;
        } catch (Throwable t) {
            return null;
        } finally {
            try { if (in != null) in.close(); } catch (Throwable ignored) {}
            try { if (out != null) out.close(); } catch (Throwable ignored) {}
        }
    }

    /** Returns up to {@code max} recent screenshots (empty safely if permission denied). */
    public static List<Shot> recentScreenshots(Context ctx, int max) {
        List<Shot> out = new ArrayList<Shot>();
        if (ctx == null) return out;
        Cursor cur = null;
        try {
            String[] proj = new String[]{
                    MediaStore.Images.Media._ID,
                    MediaStore.Images.Media.DISPLAY_NAME,
                    MediaStore.Images.Media.DATE_ADDED,
                    MediaStore.Images.Media.DATA
            };
            long cutoffSec = (System.currentTimeMillis() / 1000L) - 7L * 24 * 3600;
            String sel = MediaStore.Images.Media.DATE_ADDED + " >= ?";
            String[] args = new String[]{String.valueOf(cutoffSec)};
            String sort = MediaStore.Images.Media.DATE_ADDED + " DESC";
            cur = ctx.getContentResolver().query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, proj, sel, args, sort);
            if (cur == null) return out;
            int idCol = cur.getColumnIndex(MediaStore.Images.Media._ID);
            int nmCol = cur.getColumnIndex(MediaStore.Images.Media.DISPLAY_NAME);
            int dtCol = cur.getColumnIndex(MediaStore.Images.Media.DATE_ADDED);
            int paCol = cur.getColumnIndex(MediaStore.Images.Media.DATA);
            while (cur.moveToNext() && out.size() < max) {
                String nm = nmCol >= 0 ? cur.getString(nmCol) : "";
                String pa = paCol >= 0 ? cur.getString(paCol) : "";
                String lo = ((nm == null ? "" : nm) + " " + (pa == null ? "" : pa)).toLowerCase(java.util.Locale.US);
                if (!lo.contains("screenshot") && !lo.contains("screen_shot") && !lo.contains("اسکرین")) continue;
                long id = idCol >= 0 ? cur.getLong(idCol) : -1;
                long dt = dtCol >= 0 ? cur.getLong(dtCol) : 0;
                if (id < 0) continue;
                Uri u = Uri.withAppendedPath(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, String.valueOf(id));
                out.add(new Shot(u, nm == null ? "screenshot.png" : nm, dt));
            }
        } catch (Throwable ignored) {
        } finally {
            try { if (cur != null) cur.close(); } catch (Throwable ignored) {}
        }
        return out;
    }

    /** Small thumbnail bitmap for displaying recent screenshots smoothly without OOM. */
    public static Bitmap thumb(Context ctx, Uri uri, int maxPx) {
        InputStream in = null;
        try {
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            in = ctx.getContentResolver().openInputStream(uri);
            if (in == null) return null;
            BitmapFactory.decodeStream(in, null, o);
            in.close();
            int sample = 1;
            int m = Math.max(o.outWidth, o.outHeight);
            while (m / sample > maxPx * 2) sample *= 2;
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = sample;
            in = ctx.getContentResolver().openInputStream(uri);
            return BitmapFactory.decodeStream(in, null, o2);
        } catch (Throwable ignored) {
            return null;
        } finally {
            try { if (in != null) in.close(); } catch (Throwable ignored) {}
        }
    }
}
