package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.LruCache;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;

import java.io.File;
import java.io.FileOutputStream;
import java.util.HashSet;
import java.util.Set;

/** 3.10.0: Quick Info icons made from the user's own photos (files/qi_icons/*.png, already cut to a circle). */
final class CustomIcons {
    private CustomIcons() {}

    private static final LruCache<String, Bitmap> CACHE = new LruCache<String, Bitmap>(40);

    static File dir(Context c) {
        File d = new File(c.getFilesDir(), "qi_icons");
        if (!d.exists()) d.mkdirs();
        return d;
    }

    /** Saves a round icon and returns its id ("img:<file>"), or null. */
    static String save(Context c, Bitmap round) {
        try {
            String name = "u" + System.currentTimeMillis() + ".png";
            FileOutputStream o = new FileOutputStream(new File(dir(c), name));
            round.compress(Bitmap.CompressFormat.PNG, 100, o);
            o.close();
            CACHE.put(name, round);
            return "img:" + name;
        } catch (Throwable t) {
            return null;
        }
    }

    static Bitmap load(Context c, String id) {
        if (id == null || !id.startsWith("img:")) return null;
        String name = id.substring(4);
        if (name.contains("/") || name.contains("..")) return null;
        Bitmap b = CACHE.get(name);
        if (b != null) return b;
        try {
            File f = new File(dir(c), name);
            if (!f.exists()) return null;
            b = BitmapFactory.decodeFile(f.getAbsolutePath());
            if (b != null) CACHE.put(name, b);
            return b;
        } catch (Throwable t) {
            return null;
        }
    }

    static View view(Context c, String id, int sizeDp) {
        Bitmap b = load(c, id);
        if (b == null) return null;
        ImageView iv = new ImageView(c);
        iv.setImageBitmap(b);
        iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        iv.setTag("km_badge");
        iv.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(c, sizeDp), Ui.dp(c, sizeDp)));
        return iv;
    }

    /** Removes photos no item uses any more. */
    static void cleanup(Context c) {
        try {
            Set<String> used = new HashSet<String>();
            for (QuickFill.Cat cat : QuickFill.CATS)
                for (QuickFill.Item it : QuickFill.items(c, cat.id))
                    if (it.icon != null && it.icon.startsWith("img:")) used.add(it.icon.substring(4));
            File[] fs = dir(c).listFiles();
            if (fs == null) return;
            long now = System.currentTimeMillis();
            for (File f : fs)
                if (!used.contains(f.getName()) && now - f.lastModified() > 10 * 60_000L) f.delete();
        } catch (Throwable ignored) {
        }
    }
}
