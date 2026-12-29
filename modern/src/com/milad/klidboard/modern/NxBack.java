package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

import java.util.Random;

/**
 * 3.21 – the background of Klid Board's own keyboard: the theme's colour or gradient (or the user's photo) with
 * its decorative pattern (hearts, stars, Persian girih, wood grain, snow …) drawn procedurally – no images in the
 * APK. Rendered once into a bitmap per size, so typing never redraws the pattern.
 */
public final class NxBack extends Drawable {
    private final Context c;
    private final NxLook.Theme t;
    private Bitmap cache;
    private final Paint bp = new Paint(Paint.FILTER_BITMAP_FLAG);

    public NxBack(Context c, NxLook.Theme t) {
        this.c = c.getApplicationContext() == null ? c : c;
        this.t = t;
    }

    @Override public void draw(Canvas cv) {
        Rect r = getBounds();
        if (r.width() <= 0 || r.height() <= 0) return;
        if (cache == null || cache.getWidth() != r.width() || cache.getHeight() != r.height()) {
            try {
                cache = Bitmap.createBitmap(r.width(), r.height(), Bitmap.Config.ARGB_8888);
                render(new Canvas(cache), r.width(), r.height());
            } catch (Throwable oom) {
                cache = null;
                cv.save();
                cv.translate(r.left, r.top);
                render(cv, r.width(), r.height());
                cv.restore();
                return;
            }
        }
        cv.drawBitmap(cache, r.left, r.top, bp);
    }

    private void render(Canvas cv, int w, int h) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        boolean drew = false;
        if (t.photo) {
            Drawable ph = NxLook.photo(c);
            if (ph != null) {
                ph.setBounds(0, 0, w, h);
                ph.draw(cv);
                drew = true;
            }
        }
        if (!drew && t.oldBgRes != 0) {
            // 3.23: an old theme's own picture background
            try {
                Drawable d = c.getResources().getDrawable(t.oldBgRes);
                d.setBounds(0, 0, w, h);
                d.draw(cv);
                drew = true;
            } catch (Throwable ignored) {
            }
        }
        if (!drew) {
            if (t.bg2 != 0) {
                p.setShader(new LinearGradient(0, 0, t.gradH ? w : 0, t.gradH ? 0 : h, t.bg | 0xFF000000, t.bg2 | 0xFF000000, Shader.TileMode.CLAMP));
                cv.drawRect(0, 0, w, h, p);
                p.setShader(null);
            } else cv.drawColor(t.bg | 0xFF000000);
        }
        if (t.pattern != null && !t.pattern.isEmpty()) pattern(cv, w, h, t.pattern, t.patternColor(), Ui.dp(c, 1));
    }

    /** Draws one of the procedural patterns. d = 1dp in px. */
    static void pattern(Canvas cv, int w, int h, String kind, int col, float d) {
        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        p.setColor(col);
        Random rnd = new Random(kind.hashCode() * 31L + w);
        switch (kind) {
            case "dots": {
                float s = 22 * d;
                for (float y = s / 2; y < h; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? s / 2 : s); x < w; x += s) cv.drawCircle(x, y, 2.2f * d, p);
                break;
            }
            case "dotmatrix": {
                float s = 9 * d;
                for (float y = s / 2; y < h; y += s)
                    for (float x = s / 2; x < w; x += s) cv.drawCircle(x, y, 1.05f * d, p);
                break;
            }
            case "bubbles":
                for (int i = 0; i < w * h / (900 * d * d); i++) {
                    float r = (4 + rnd.nextFloat() * 14) * d;
                    p.setStyle(rnd.nextBoolean() ? Paint.Style.FILL : Paint.Style.STROKE);
                    p.setStrokeWidth(1.4f * d);
                    cv.drawCircle(rnd.nextFloat() * w, rnd.nextFloat() * h, r, p);
                }
                break;
            case "confetti": {
                int[] cs = {0xFFFF8FAB, 0xFF7CC6FE, 0xFFFFD166, 0xFF95E1A6, 0xFFC4A1FF};
                int a = col >>> 24;
                for (int i = 0; i < w * h / (520 * d * d); i++) {
                    p.setColor((a << 24) | (cs[i % cs.length] & 0xFFFFFF));
                    cv.save();
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h;
                    cv.rotate(rnd.nextFloat() * 180, x, y);
                    if (i % 3 == 0) cv.drawCircle(x, y, 2.4f * d, p);
                    else cv.drawRoundRect(x - 5 * d, y - 1.6f * d, x + 5 * d, y + 1.6f * d, d, d, p);
                    cv.restore();
                }
                break;
            }
            case "hearts": {
                float s = 34 * d;
                for (float y = s / 2; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? s / 2 : s); x < w + s; x += s) heart(cv, x, y, (5 + ((int) (x + y) % 3)) * d, p);
                break;
            }
            case "stars":
                for (int i = 0; i < w * h / (700 * d * d); i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, r = (1 + rnd.nextFloat() * 2.2f) * d;
                    if (i % 7 == 0) star(cv, x, y, r * 2.6f, p);
                    else cv.drawCircle(x, y, r * 0.7f, p);
                }
                break;
            case "sparkles":
                for (int i = 0; i < w * h / (1500 * d * d); i++)
                    sparkle(cv, rnd.nextFloat() * w, rnd.nextFloat() * h, (3 + rnd.nextFloat() * 6) * d, p);
                break;
            case "snow":
                for (int i = 0; i < w * h / (650 * d * d); i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h;
                    if (i % 6 == 0) flake(cv, x, y, (4 + rnd.nextFloat() * 4) * d, p, d);
                    else cv.drawCircle(x, y, (0.8f + rnd.nextFloat() * 1.8f) * d, p);
                }
                break;
            case "carbon": {
                float s = 6 * d;
                for (float y = 0; y < h; y += s)
                    for (float x = 0; x < w; x += s) {
                        boolean on = ((int) (x / s) + (int) (y / s)) % 2 == 0;
                        if (on) cv.drawRect(x, y, x + s / 2, y + s, p);
                        else cv.drawRect(x, y, x + s, y + s / 2, p);
                    }
                break;
            }
            case "brushed":
                p.setStrokeWidth(0.8f * d);
                for (float y = 0; y < h; y += 2.2f * d) {
                    p.setAlpha((int) ((col >>> 24) * (0.4f + rnd.nextFloat() * 0.6f)));
                    cv.drawLine(0, y, w, y, p);
                }
                break;
            case "wood": {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.2f * d);
                for (float y = -20 * d; y < h + 20 * d; y += (6 + rnd.nextFloat() * 8) * d) {
                    Path path = new Path();
                    path.moveTo(0, y);
                    float amp = (2 + rnd.nextFloat() * 5) * d, ph = rnd.nextFloat() * 6;
                    for (float x = 0; x <= w; x += 8 * d) path.lineTo(x, y + (float) Math.sin(x / (60 * d) + ph) * amp);
                    cv.drawPath(path, p);
                }
                break;
            }
            case "waves": {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.6f * d);
                for (float y = 10 * d; y < h + 10 * d; y += 18 * d) {
                    Path path = new Path();
                    path.moveTo(0, y);
                    for (float x = 0; x <= w; x += 6 * d) path.lineTo(x, y + (float) Math.sin(x / (14 * d) + y) * 4 * d);
                    cv.drawPath(path, p);
                }
                break;
            }
            case "grid": {
                p.setStrokeWidth(d);
                float s = 26 * d;
                for (float x = 0; x < w; x += s) cv.drawLine(x, 0, x, h, p);
                for (float y = 0; y < h; y += s) cv.drawLine(0, y, w, y, p);
                break;
            }
            case "honeycomb": {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.4f * d);
                float r = 14 * d, hw = (float) (Math.sqrt(3) * r);
                for (int row = 0; row * r * 1.5f < h + r; row++)
                    for (float x = (row % 2 == 0 ? 0 : hw / 2); x < w + hw; x += hw) hex(cv, x, row * r * 1.5f, r, p);
                break;
            }
            case "girih": {
                // Persian eight-pointed stars with crosses between them (khatam / kashi tiles)
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.3f * d);
                float s = 40 * d;
                for (float y = 0; y < h + s; y += s)
                    for (float x = 0; x < w + s; x += s) {
                        star8(cv, x, y, s * 0.42f, p);
                        star8(cv, x + s / 2, y + s / 2, s * 0.18f, p);
                    }
                break;
            }
            case "blossoms":
                for (int i = 0; i < w * h / (2200 * d * d); i++)
                    blossom(cv, rnd.nextFloat() * w, rnd.nextFloat() * h, (5 + rnd.nextFloat() * 5) * d, rnd.nextFloat() * 72, p);
                break;
            case "leaves":
                for (int i = 0; i < w * h / (1800 * d * d); i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, s = (6 + rnd.nextFloat() * 7) * d;
                    cv.save();
                    cv.rotate(rnd.nextFloat() * 360, x, y);
                    cv.drawOval(new RectF(x - s, y - s * 0.45f, x + s, y + s * 0.45f), p);
                    cv.restore();
                }
                break;
            case "clouds":
                for (int i = 0; i < w * h / (9000 * d * d) + 2; i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, s = (10 + rnd.nextFloat() * 10) * d;
                    cv.drawCircle(x, y, s, p);
                    cv.drawCircle(x + s * 0.9f, y + s * 0.2f, s * 0.8f, p);
                    cv.drawCircle(x - s * 0.9f, y + s * 0.25f, s * 0.7f, p);
                    cv.drawRoundRect(x - s * 1.5f, y, x + s * 1.6f, y + s * 0.9f, s * 0.45f, s * 0.45f, p);
                }
                break;
            case "paws":
                for (int i = 0; i < w * h / (2600 * d * d); i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, s = (4 + rnd.nextFloat() * 3) * d;
                    cv.save();
                    cv.rotate(rnd.nextFloat() * 60 - 30, x, y);
                    cv.drawOval(new RectF(x - s * 1.3f, y - s * 0.4f, x + s * 1.3f, y + s * 1.6f), p);
                    cv.drawCircle(x - s * 1.6f, y - s * 1.2f, s * 0.55f, p);
                    cv.drawCircle(x - s * 0.55f, y - s * 2f, s * 0.55f, p);
                    cv.drawCircle(x + s * 0.55f, y - s * 2f, s * 0.55f, p);
                    cv.drawCircle(x + s * 1.6f, y - s * 1.2f, s * 0.55f, p);
                    cv.restore();
                }
                break;
            case "stripes": {
                p.setStrokeWidth(6 * d);
                for (float x = -h; x < w; x += 22 * d) cv.drawLine(x, h, x + h, 0, p);
                break;
            }
            // ---- 3.22.1: more patterns
            case "diamonds": {
                float s = 26 * d;
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.3f * d);
                for (float y = 0; y < h + s; y += s)
                    for (float x = 0; x < w + s; x += s) {
                        Path q = new Path();
                        q.moveTo(x, y - s / 2);
                        q.lineTo(x + s / 2, y);
                        q.lineTo(x, y + s / 2);
                        q.lineTo(x - s / 2, y);
                        q.close();
                        cv.drawPath(q, p);
                    }
                break;
            }
            case "argyle": {
                float s = 34 * d;
                for (float y = 0; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? 0 : s / 2); x < w + s; x += s) {
                        Path q = new Path();
                        q.moveTo(x, y - s / 2);
                        q.lineTo(x + s / 4, y);
                        q.lineTo(x, y + s / 2);
                        q.lineTo(x - s / 4, y);
                        q.close();
                        cv.drawPath(q, p);
                    }
                break;
            }
            case "triangles": {
                float s = 24 * d;
                for (float y = 0; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? 0 : s / 2); x < w + s; x += s) {
                        if (rnd.nextInt(3) == 0) continue;
                        Path q = new Path();
                        q.moveTo(x, y);
                        q.lineTo(x + s / 2, y + s * 0.85f);
                        q.lineTo(x - s / 2, y + s * 0.85f);
                        q.close();
                        cv.drawPath(q, p);
                    }
                break;
            }
            case "hexagons": {
                float r = 14 * d, hw = (float) (Math.sqrt(3) * r);
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.3f * d);
                int row = 0;
                for (float y = 0; y < h + r * 2; y += r * 1.5f, row++)
                    for (float x = (row % 2 == 0 ? 0 : hw / 2); x < w + hw; x += hw) {
                        Path q = new Path();
                        for (int i = 0; i < 6; i++) {
                            double a = Math.PI / 6 + i * Math.PI / 3;
                            float px = x + (float) (r * Math.cos(a)), py = y + (float) (r * Math.sin(a));
                            if (i == 0) q.moveTo(px, py);
                            else q.lineTo(px, py);
                        }
                        q.close();
                        cv.drawPath(q, p);
                    }
                break;
            }
            case "chevron": {
                float s = 20 * d;
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(2.4f * d);
                p.setStrokeJoin(Paint.Join.ROUND);
                for (float y = 0; y < h + s; y += s) {
                    Path q = new Path();
                    q.moveTo(0, y);
                    boolean up = true;
                    for (float x = s / 2; x < w + s; x += s / 2) {
                        q.lineTo(x, up ? y - s / 3 : y);
                        up = !up;
                    }
                    cv.drawPath(q, p);
                }
                break;
            }
            case "rings": {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.2f * d);
                float s = 48 * d;
                for (float y = 0; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? 0 : s / 2); x < w + s; x += s)
                        for (float r = 5 * d; r < s * 0.7f; r += 7 * d) cv.drawCircle(x, y, r, p);
                break;
            }
            case "polka": {
                float s = 36 * d;
                for (float y = s / 2; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? s / 2 : s); x < w + s; x += s) cv.drawCircle(x, y, 7 * d, p);
                break;
            }
            case "checker": {
                float s = 18 * d;
                for (float y = 0; y < h; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? 0 : s); x < w; x += s * 2) cv.drawRect(x, y, x + s, y + s, p);
                break;
            }
            case "plaid": {
                int a = col >>> 24;
                Paint q = new Paint(p);
                for (float x = 0; x < w; x += 40 * d) {
                    q.setColor(((a * 2 / 3) << 24) | (col & 0xFFFFFF));
                    cv.drawRect(x, 0, x + 12 * d, h, q);
                    cv.drawRect(x + 18 * d, 0, x + 20 * d, h, p);
                }
                for (float y = 0; y < h; y += 40 * d) {
                    q.setColor(((a * 2 / 3) << 24) | (col & 0xFFFFFF));
                    cv.drawRect(0, y, w, y + 12 * d, q);
                    cv.drawRect(0, y + 18 * d, w, y + 20 * d, p);
                }
                break;
            }
            case "mesh": {
                p.setStrokeWidth(1f * d);
                float s = 16 * d;
                for (float x = -h; x < w; x += s) {
                    cv.drawLine(x, h, x + h, 0, p);
                    cv.drawLine(x, 0, x + h, h, p);
                }
                break;
            }
            case "plus": {
                p.setStrokeWidth(2f * d);
                p.setStrokeCap(Paint.Cap.ROUND);
                float s = 26 * d, k = 4 * d;
                for (float y = s / 2; y < h + s; y += s)
                    for (float x = ((int) (y / s) % 2 == 0 ? s / 2 : s); x < w + s; x += s) {
                        cv.drawLine(x - k, y, x + k, y, p);
                        cv.drawLine(x, y - k, x, y + k, p);
                    }
                break;
            }
            case "terrazzo": {
                int[] cs = {0xFFE76F51, 0xFF2A9D8F, 0xFFE9C46A, 0xFF264653, 0xFFF4A261};
                int a = Math.min(0xFF, (col >>> 24) * 2);
                for (int i = 0; i < w * h / (420 * d * d); i++) {
                    p.setColor((a << 24) | (cs[i % cs.length] & 0xFFFFFF));
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, r = (1.5f + rnd.nextFloat() * 4) * d;
                    Path q = new Path();
                    q.moveTo(x - r, y);
                    q.lineTo(x, y - r * (0.6f + rnd.nextFloat()));
                    q.lineTo(x + r * (0.6f + rnd.nextFloat()), y + r * 0.3f);
                    q.lineTo(x - r * 0.2f, y + r);
                    q.close();
                    cv.drawPath(q, p);
                }
                break;
            }
            case "rain": {
                p.setStrokeWidth(1.4f * d);
                p.setStrokeCap(Paint.Cap.ROUND);
                for (int i = 0; i < w * h / (500 * d * d); i++) {
                    float x = rnd.nextFloat() * w, y = rnd.nextFloat() * h, l = (6 + rnd.nextFloat() * 10) * d;
                    cv.drawLine(x, y, x - l * 0.25f, y + l, p);
                }
                break;
            }
            case "music": glyphs(cv, w, h, "♪♫♩♬", 18, 46, d, p, rnd); break;
            case "moons": glyphs(cv, w, h, "☾✦⋆", 16, 44, d, p, rnd); break;
            case "crowns": glyphs(cv, w, h, "♛♕", 17, 46, d, p, rnd); break;
            case "cards": glyphs(cv, w, h, "♠♣♤♧♡♢", 17, 42, d, p, rnd); break;
            case "flowers": glyphs(cv, w, h, "✿❀❁", 18, 42, d, p, rnd); break;
            case "snowflakes": glyphs(cv, w, h, "❄❅❆", 17, 44, d, p, rnd); break;
            case "suns": glyphs(cv, w, h, "☀☼", 18, 48, d, p, rnd); break;
            case "bolts": glyphs(cv, w, h, "ϟ↯", 18, 44, d, p, rnd); break;
            case "anchors": glyphs(cv, w, h, "⚓", 17, 46, d, p, rnd); break;
            case "chess": glyphs(cv, w, h, "♞♜♝♛♚♟", 18, 44, d, p, rnd); break;
            case "smiles": glyphs(cv, w, h, "ツ☺☻", 18, 44, d, p, rnd); break;
            case "peace": glyphs(cv, w, h, "☮☯", 17, 46, d, p, rnd); break;
            case "coffee": glyphs(cv, w, h, "☕", 18, 46, d, p, rnd); break;
            case "letters": glyphs(cv, w, h, "ابپتثجچحخدذرزژسشصضطظعغفقکگلمنوهی", 17, 34, d, p, rnd); break;
            case "abc": glyphs(cv, w, h, "ABCDEFGHIJKLMNOPQRSTUVWXYZ", 15, 32, d, p, rnd); break;
            case "numbers": glyphs(cv, w, h, "۱۲۳۴۵۶۷۸۹۰", 16, 34, d, p, rnd); break;
            case "binary": glyphs(cv, w, h, "01", 12, 18, d, p, rnd); break;
            case "xo": glyphs(cv, w, h, "XO", 15, 32, d, p, rnd); break;
            case "kisses": glyphs(cv, w, h, "♡❣❥", 17, 40, d, p, rnd); break;
            case "stitch": {
                p.setStyle(Paint.Style.STROKE);
                p.setStrokeWidth(1.4f * d);
                p.setPathEffect(new android.graphics.DashPathEffect(new float[]{6 * d, 4 * d}, 0));
                cv.drawRoundRect(5 * d, 5 * d, w - 5 * d, h - 5 * d, 12 * d, 12 * d, p);
                break;
            }
        }
    }

    /** A loose grid of glyphs (from the label font), each nudged and turned a little. size/step in dp. */
    static void glyphs(Canvas cv, int w, int h, String set, float size, float step, float d, Paint p, Random rnd) {
        p.setTextSize(size * d);
        p.setTextAlign(Paint.Align.CENTER);
        int[] cps = set.codePoints().toArray();
        float s = step * d;
        int i = 0;
        for (float y = s / 2; y < h + s; y += s * 0.86f)
            for (float x = ((int) (y / (s * 0.86f)) % 2 == 0 ? s / 2 : s); x < w + s; x += s, i++) {
                // U+FE0E: text presentation, so ☺ ♦ ⚡ ☕ take the pattern colour instead of turning into colour emoji
                String g = new String(Character.toChars(cps[rnd.nextInt(cps.length)])) + "\uFE0E";
                cv.save();
                float jx = x + (rnd.nextFloat() - 0.5f) * s * 0.3f, jy = y + (rnd.nextFloat() - 0.5f) * s * 0.3f;
                cv.rotate((rnd.nextFloat() - 0.5f) * 40, jx, jy);
                cv.drawText(g, jx, jy + size * d * 0.35f, p);
                cv.restore();
            }
    }

    static void heart(Canvas cv, float x, float y, float s, Paint p) {
        Path h = new Path();
        h.moveTo(x, y + s * 0.9f);
        h.cubicTo(x - s * 1.6f, y - s * 0.2f, x - s * 0.7f, y - s * 1.3f, x, y - s * 0.4f);
        h.cubicTo(x + s * 0.7f, y - s * 1.3f, x + s * 1.6f, y - s * 0.2f, x, y + s * 0.9f);
        cv.drawPath(h, p);
    }

    static void star(Canvas cv, float x, float y, float r, Paint p) {
        Path s = new Path();
        for (int i = 0; i < 10; i++) {
            double a = Math.PI / 2 + i * Math.PI / 5;
            float rr = i % 2 == 0 ? r : r * 0.45f;
            float px = x + (float) Math.cos(a) * rr, py = y - (float) Math.sin(a) * rr;
            if (i == 0) s.moveTo(px, py);
            else s.lineTo(px, py);
        }
        s.close();
        cv.drawPath(s, p);
    }

    static void sparkle(Canvas cv, float x, float y, float r, Paint p) {
        Path s = new Path();
        s.moveTo(x, y - r);
        s.quadTo(x, y, x + r, y);
        s.quadTo(x, y, x, y + r);
        s.quadTo(x, y, x - r, y);
        s.quadTo(x, y, x, y - r);
        cv.drawPath(s, p);
    }

    static void flake(Canvas cv, float x, float y, float r, Paint p, float d) {
        Paint.Style st = p.getStyle();
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(1.1f * d);
        for (int i = 0; i < 6; i++) {
            double a = i * Math.PI / 3;
            float ex = x + (float) Math.cos(a) * r, ey = y + (float) Math.sin(a) * r;
            cv.drawLine(x, y, ex, ey, p);
        }
        p.setStyle(st);
    }

    static void hex(Canvas cv, float x, float y, float r, Paint p) {
        Path h = new Path();
        for (int i = 0; i < 6; i++) {
            double a = Math.PI / 6 + i * Math.PI / 3;
            float px = x + (float) Math.cos(a) * r, py = y + (float) Math.sin(a) * r;
            if (i == 0) h.moveTo(px, py);
            else h.lineTo(px, py);
        }
        h.close();
        cv.drawPath(h, p);
    }

    static void star8(Canvas cv, float x, float y, float r, Paint p) {
        // two overlapping squares = the khatam star
        Path a = new Path();
        a.addRect(x - r * 0.72f, y - r * 0.72f, x + r * 0.72f, y + r * 0.72f, Path.Direction.CW);
        cv.drawPath(a, p);
        cv.save();
        cv.rotate(45, x, y);
        cv.drawPath(a, p);
        cv.restore();
        cv.drawCircle(x, y, r * 0.28f, p);
    }

    static void blossom(Canvas cv, float x, float y, float r, float rot, Paint p) {
        cv.save();
        cv.rotate(rot, x, y);
        for (int i = 0; i < 5; i++) {
            double a = i * Math.PI * 2 / 5;
            cv.drawCircle(x + (float) Math.cos(a) * r * 0.6f, y + (float) Math.sin(a) * r * 0.6f, r * 0.45f, p);
        }
        cv.restore();
    }

    @Override public void setAlpha(int a) {}

    @Override public void setColorFilter(ColorFilter f) {}

    @Override public int getOpacity() {
        return PixelFormat.OPAQUE;
    }
}
