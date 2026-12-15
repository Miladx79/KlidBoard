package com.milad.klidboard.modern;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.inputmethodservice.Keyboard;

import java.util.HashMap;

/**
 * 3.11 skins (themes 41+): textured and drawn key styles – gold frames, stitched leather and denim, wood,
 * neon, glossy, sci-fi… Background, text colour and fallback keys are resources (tools/themes/gen_skins.py);
 * the keys themselves are drawn here and swapped in by KeyStyle.
 */
public final class Skins {
    private Skins() {}

    /** One key look. Colours are ARGB; 0 = not used. */
    static final class K {
        int top, bottom;            // face gradient
        String tex; int texAlpha;   // texture over the face
        float radius = 7;           // dp
        int stroke; float strokeW = 1.2f; int stroke2; // outer frame, inner frame (inset 3dp)
        int strokeTop;              // gradient end colour of the outer frame (neon)
        int dash;                   // stitched seam (inset 4dp)
        float depth; int depthColor;// 3D bottom edge (dp)
        boolean gloss;              // light reflection on the top half
        int glow;                   // soft halo around the frame
        int ring;                   // dashed circle around the label
        int bottomBar;              // coloured underline
        boolean chamfer;            // cut corners (sci-fi)
        int patch;                  // small leather patch in the middle (space)
        boolean circle;             // 3.16: round key (a circle in the key's cell)
        int neuLight, neuDark;      // 3.16: soft-UI (neumorphism) light and dark shadows
        boolean outlineOnly;        // 3.16: no face, only the frame

        K face(int t, int b) { top = t; bottom = b; return this; }
        K tex(String t, int a) { tex = t; texAlpha = a; return this; }
        K r(float v) { radius = v; return this; }
        K frame(int c, float w) { stroke = c; strokeW = w; return this; }
        K frame2(int c) { stroke2 = c; return this; }
        K neon(int a, int b, float w) { stroke = a; strokeTop = b; strokeW = w; return this; }
        K dash(int c) { dash = c; return this; }
        K depth(float d, int c) { depth = d; depthColor = c; return this; }
        K gloss() { gloss = true; return this; }
        K glow(int c) { glow = c; return this; }
        K ring(int c) { ring = c; return this; }
        K bar(int c) { bottomBar = c; return this; }
        K chamfer() { chamfer = true; return this; }
        K patch(int c) { patch = c; return this; }
        K circle() { circle = true; return this; }
        K neu(int light, int dark) { neuLight = light; neuDark = dark; return this; }
        K outline() { outlineOnly = true; return this; }
        K copy() {
            K k = new K();
            k.top = top; k.bottom = bottom; k.tex = tex; k.texAlpha = texAlpha; k.radius = radius; k.stroke = stroke; k.strokeW = strokeW;
            k.stroke2 = stroke2; k.strokeTop = strokeTop; k.dash = dash; k.depth = depth; k.depthColor = depthColor; k.gloss = gloss;
            k.glow = glow; k.ring = ring; k.bottomBar = bottomBar; k.chamfer = chamfer; k.patch = patch;
            k.circle = circle; k.neuLight = neuLight; k.neuDark = neuDark; k.outlineOnly = outlineOnly;
            return k;
        }
    }

    static final class S {
        final String id; final int no; K key, func, enter, space;
        S(String id, int no, K key) { this.id = id; this.no = no; this.key = key; func = key; enter = key; space = key; }
        S func(K k) { func = k; return this; }
        S enter(K k) { enter = k; return this; }
        S space(K k) { space = k; return this; }
    }

    private static final HashMap<Integer, S> ALL = new HashMap<Integer, S>();

    private static void add(S s) {
        ALL.put(s.no, s);
    }

    static {
        K gold = new K().face(0xFF1D1A14, 0xFF0F0D0A).r(5).frame(0xFFC9A55A, 1.4f).frame2(0x99C9A55A);
        add(new S("goldframe", 41, gold).enter(gold.copy().face(0xFF2A2416, 0xFF15120C)));

        K lea = new K().face(0xFFE4C595, 0xFFC49A66).tex("km_tx_leather_tan", 110).r(8).dash(0xCCF8EAD0).depth(2.2f, 0xFF6B4A2B);
        add(new S("leather", 42, lea).func(lea.copy().face(0xFFCFA772, 0xFFAF8452)));

        K den = new K().face(0xFF4C5568, 0xFF3C4455).tex("km_tx_denim", 90).r(7).dash(0xCCD7B482);
        K tan = new K().face(0xFFE0BC86, 0xFFC0935C).tex("km_tx_leather_tan", 110).r(7).dash(0xCCFFF2DA);
        add(new S("denim", 43, den).enter(tan.copy().face(0xFF6B4A2B, 0xFF4A3020).tex("km_tx_leather_tan", 60)).space(den.copy().patch(0xFFD2AA70)));

        K wd = new K().face(0xFFEBA466, 0xFFC8743C).tex("km_tx_wood_light", 140).r(10).depth(3, 0xFF7A3F1C);
        add(new S("wood", 44, wd).func(wd.copy().face(0xFFD98C4E, 0xFFB5642F)));

        K no = new K().face(0xFF22232A, 0xFF1A1B20).r(6);
        add(new S("neonorange", 45, no).func(no.copy().frame(0xFFF2F2F2, 1.4f)).enter(no.copy().frame(0xFFFF8A1F, 1.6f).glow(0xAAFF7A00)));

        K roy = new K().face(0x0FFFFFFF, 0x05FFFFFF).r(8).ring(0xFFE8C878);
        add(new S("royal", 46, roy).func(new K().face(0x14FFFFFF, 0x08FFFFFF).r(8))
                .enter(new K().face(0x14FFFFFF, 0x08FFFFFF).r(8).ring(0xFFFF9A3C).glow(0xAAFF8A2A)));

        K gw = new K().face(0xCC948A7E, 0xCC7D746A).tex("km_tx_wood_gray", 60).r(6).depth(2, 0xFF4A443E);
        add(new S("graywood", 47, gw).enter(new K().face(0xFF4A433C, 0xFF35302A).tex("km_tx_wood_gray", 40).r(6).depth(2, 0xFF221E1A)));

        K np = new K().face(0xFF231A44, 0xFF1A1336).r(9).neon(0xFF8F5BFF, 0xFF27D7F5, 1.5f);
        add(new S("neonpurple", 48, np).space(new K().face(0xFFFFB347, 0xFFFF5E62).r(9))
                .enter(new K().face(0xFFFF6FB0, 0xFFFF3D8B).r(9)));

        K rb = new K().face(0xFF5D8BF0, 0xFF2F5BD0).r(7).gloss().depth(2, 0xFF1D3C8E);
        add(new S("racing", 49, rb).func(new K().face(0xFFF0484D, 0xFFC92A30).r(7).gloss().depth(2, 0xFF7E161A))
                .space(new K().face(0xFF8C95A3, 0xFF5E6672).r(7).gloss().depth(2, 0xFF3A404A)));

        K gb = new K().face(0xFF5B5E65, 0xFF2C2E33).r(6).gloss().depth(1.5f, 0xFF141518);
        add(new S("glossblack", 50, gb));

        K bg = new K().face(0xCC0E1626, 0xCC0A101C).r(7).frame(0xFF3D7BFF, 1.1f).glow(0x883D7BFF);
        add(new S("blueglow", 51, bg));

        K sf = new K().face(0xFF0F2A30, 0xFF0A1E22).r(4).frame(0xFF2FE0E6, 1.1f).chamfer();
        add(new S("scifi", 52, sf).enter(sf.copy().face(0xFF145058, 0xFF0D3A40).frame(0xFFF6E65A, 1.4f).glow(0x88F6E65A)));

        K bgd = new K().face(0xFF26272B, 0xFF1C1D20).r(6).bar(0xFFF2C230);
        add(new S("blackgold", 53, bgd).enter(bgd.copy().frame(0xFFF2C230, 1.6f).glow(0x66F2C230)));

        K hb = new K().face(0xFF6EB0FF, 0xFF2F72E2).r(8).gloss().depth(2, 0xFF1A4BA8);
        add(new S("hexblue", 54, hb).enter(new K().face(0xFF19B5E8, 0xFF0D86C9).r(8).gloss().depth(2, 0xFF075A8A)));

        K cd = new K().face(0xFFFFB347, 0xFFFF8C1A).r(10).gloss().depth(3, 0xFFC25E00);
        add(new S("candy", 55, cd).func(new K().face(0xFFADA0FF, 0xFF8676F2).r(10).gloss().depth(3, 0xFF5747B8))
                .enter(new K().face(0xFFFF6FA8, 0xFFE8437F).r(10).gloss().depth(3, 0xFFA82457)));

        K mx = new K().face(0xFF1F2823, 0xFF161D19).r(6).frame(0x6633CC77, 1);
        add(new S("matrix", 56, mx).func(mx.copy().frame(0xCC33CC77, 1.2f)).enter(mx.copy().frame(0xFF33DD77, 1.4f).glow(0x8833DD77)));

        K cr = new K().face(0xFFFFFDF7, 0xFFF1ECDF).r(8).depth(3, 0xFFBDB6A6);
        add(new S("cream", 57, cr).func(new K().face(0xFFE9E4D6, 0xFFDAD3C2).r(8).depth(3, 0xFFA9A291))
                .enter(new K().face(0xFFF7A15A, 0xFFEE7F2A).r(8).depth(3, 0xFFB85E17)));

        K ps = new K().face(0xFFFFFFFF, 0xFFF2F6FB).r(9).gloss().depth(2.5f, 0xFF9FB8D6);
        add(new S("pastelsky", 58, ps).func(new K().face(0xFFDCE9F8, 0xFFC5D9F1).r(9).gloss().depth(2.5f, 0xFF8FAACB)));

        // ---- 3.16: colour and shape skins ----
        K nl = new K().face(0xFFE9EDF3, 0xFFE3E8EF).r(12).neu(0xFFFFFFFF, 0x66A3B1C6);
        add(new S("neulight", 59, nl).enter(nl.copy().face(0xFF7C9CFF, 0xFF5B7CF0)));
        K nd = new K().face(0xFF2B2F36, 0xFF262A30).r(12).neu(0x33FFFFFF, 0xCC0F1114);
        add(new S("neudark", 60, nd).enter(nd.copy().face(0xFF14A39A, 0xFF0E857E)));
        K bub = new K().face(0xFFFFD6E7, 0xFFFFB8D5).circle().gloss().depth(2, 0xFFE58AB0);
        add(new S("bubblepink", 61, bub).func(bub.copy().face(0xFFD9CCFF, 0xFFBFAEFF).depth(2, 0xFF9883E6))
                .enter(bub.copy().face(0xFFFF8FB8, 0xFFFF6A9F).depth(2, 0xFFD14B7E)));
        K mp = new K().face(0xFFFFFFFF, 0xFFF5FFFB).r(40).depth(2, 0xFF9ED9C5);
        add(new S("mintpill", 62, mp).func(mp.copy().face(0xFFC8F2E4, 0xFFAEE8D5)).enter(mp.copy().face(0xFF34C79B, 0xFF22A880).depth(2, 0xFF178A68)));
        K ol = new K().r(10).frame(0xCCFFFFFF, 1.3f).outline();
        add(new S("aurora", 63, ol).func(ol.copy().frame(0x99FFFFFF, 1.1f)).enter(new K().face(0xEEFFFFFF, 0xDDFFFFFF).r(10)));
        K sun = new K().face(0x33FFFFFF, 0x1AFFFFFF).r(9).frame(0x55FFFFFF, 1);
        add(new S("sunset", 64, sun).enter(new K().face(0xFFFFE08A, 0xFFFFC94D).r(9)));
        K oc = new K().face(0x26FFFFFF, 0x14FFFFFF).circle().frame(0x66BFF4FF, 1.1f);
        add(new S("ocean", 65, oc).func(oc.copy().face(0x40FFFFFF, 0x26FFFFFF)).enter(new K().face(0xFF3FE0D0, 0xFF1FB8C9).circle()));
        K cf = new K().face(0xFF2A2C30, 0xFF1C1D20).tex("km_tx_carbon", 120).r(5).depth(2, 0xFF0A0B0C).frame(0x33FFFFFF, 0.8f);
        add(new S("carbon", 66, cf).enter(cf.copy().face(0xFFE63946, 0xFFB81F2C).tex(null, 0).depth(2, 0xFF7A0F18).frame(0, 1)));
        K mb = new K().face(0xFFFFFFFF, 0xFFF4F2EF).tex("km_tx_marble", 150).r(8).depth(2, 0xFFCFC8BD);
        add(new S("marble", 67, mb).enter(mb.copy().face(0xFFD4AF6A, 0xFFB98F45).tex(null, 0).depth(2, 0xFF8A6628)));
        K cof = new K().face(0xFFF3E3CE, 0xFFE6CFB0).r(10).depth(2.5f, 0xFFB08A62);
        add(new S("coffee", 68, cof).func(cof.copy().face(0xFFC69C72, 0xFFAD8258).depth(2.5f, 0xFF7A5536))
                .enter(cof.copy().face(0xFF6F4E37, 0xFF5A3D2A).depth(2.5f, 0xFF3A2619)));
        K fo = new K().face(0xFF2F5E44, 0xFF234A35).r(7).bar(0xFFA7D88B);
        add(new S("forest", 69, fo).enter(fo.copy().face(0xFFA7D88B, 0xFF86C26A).bar(0)));
        K lv = new K().face(0xFFF6F0FF, 0xFFEDE3FF).r(40).frame(0x55A58BF0, 1);
        add(new S("lavender", 70, lv).func(lv.copy().face(0xFFE2D4FF, 0xFFD4C1FF)).enter(lv.copy().face(0xFFA58BF0, 0xFF8C6FE6).frame(0, 1)));
    }

    static S get(int theme) {
        return ALL.get(theme);
    }

    public static boolean isSkin(int theme) {
        return ALL.containsKey(theme);
    }

    /** Theme map for b/a (same keys as ModernThemes.map). */
    public static HashMap map(Context ctx, int theme) {
        S s = ALL.get(theme);
        if (s == null || ctx == null) return null;
        Resources r = ctx.getResources();
        String pkg = ctx.getPackageName();
        int bg = r.getIdentifier("km_sk_" + s.id + "_bg", "drawable", pkg);
        int text = r.getIdentifier("km_sk_" + s.id + "_text", "color", pkg);
        int key = r.getIdentifier("km_sk_" + s.id + "_key", "drawable", pkg);
        int func = r.getIdentifier("km_sk_" + s.id + "_func", "drawable", pkg);
        boolean dark = !",cream,pastelsky,neulight,bubblepink,mintpill,marble,coffee,lavender,".contains("," + s.id + ",");
        int preview = r.getIdentifier(dark ? "key_pr_dark" : "key_pr_light", "layout", pkg);
        if (bg == 0 || text == 0 || key == 0 || func == 0) return null;
        HashMap<com.milad.klidboard.b.c, Integer> m = new HashMap<com.milad.klidboard.b.c, Integer>();
        m.put(com.milad.klidboard.b.c.b, bg);
        m.put(com.milad.klidboard.b.c.c, key);
        m.put(com.milad.klidboard.b.c.d, func);
        m.put(com.milad.klidboard.b.c.e, preview);
        m.put(com.milad.klidboard.b.c.f, text);
        m.put(com.milad.klidboard.b.c.a, dark ? 1 : 0);
        return m;
    }

    public static int currentTheme(Context c) {
        try {
            return Integer.parseInt(android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("theme", "8"));
        } catch (Throwable t) {
            return 8;
        }
    }

    // ------------------------------------------------------------------ drawing
    private static final HashMap<String, Bitmap> TEX = new HashMap<String, Bitmap>();

    static Bitmap tex(Context c, String name) {
        if (name == null) return null;
        Bitmap b = TEX.get(name);
        if (b == null) {
            int id = Ui.res(c, name, "drawable");
            if (id == 0) return null;
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inScaled = false;
            b = BitmapFactory.decodeResource(c.getResources(), id, o);
            if (b != null) TEX.put(name, b);
        }
        return b;
    }

    /** Key face for a state list (normal / pressed). */
    static Drawable drawable(Context c, K k) {
        StateListDrawable s = new StateListDrawable();
        s.addState(new int[]{android.R.attr.state_pressed}, new KeyFace(c, k, true));
        s.addState(new int[0], new KeyFace(c, k, false));
        return s;
    }

    static final class KeyFace extends Drawable {
        final K k; final boolean pressed; final float d; final Bitmap tex;
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        final RectF rf = new RectF();
        final Path path = new Path();

        KeyFace(Context c, K k, boolean pressed) {
            this.k = k;
            this.pressed = pressed;
            d = c.getResources().getDisplayMetrics().density;
            tex = tex(c, k.tex);
        }

        @Override public void draw(Canvas c) {
            Rect b = getBounds();
            paint(c, b, k, pressed, d, tex, p, rf, path);
        }

        @Override public void setAlpha(int a) {}
        @Override public void setColorFilter(ColorFilter cf) {}
        @Override public int getOpacity() { return PixelFormat.TRANSLUCENT; }
    }

    static void shape(Path path, RectF r, float rad, boolean chamfer) {
        path.reset();
        if (chamfer) {
            float c = Math.min(rad * 2.2f, Math.min(r.width(), r.height()) / 3);
            path.moveTo(r.left + c, r.top);
            path.lineTo(r.right, r.top);
            path.lineTo(r.right, r.bottom - c);
            path.lineTo(r.right - c, r.bottom);
            path.lineTo(r.left, r.bottom);
            path.lineTo(r.left, r.top + c);
            path.close();
        } else path.addRoundRect(r, rad, rad, Path.Direction.CW);
    }

    static int dim(int c, float f) {
        int a = c >>> 24, r = (int) (((c >> 16) & 255) * f), g = (int) (((c >> 8) & 255) * f), b = (int) ((c & 255) * f);
        return (a << 24) | (Math.min(255, r) << 16) | (Math.min(255, g) << 8) | Math.min(255, b);
    }

    static void paint(Canvas c, Rect b, K k, boolean pressed, float d, Bitmap tex, Paint p, RectF rf, Path path) {
        float ih = 2.5f * d, iv = 3.5f * d;
        float l = b.left + ih, t = b.top + iv, r = b.right - ih, bot = b.bottom - iv;
        if (r - l < 4 || bot - t < 4) return;
        if (k.circle) {
            // a circle centred in the cell (wide keys – space, enter – stay pills)
            float w = r - l, h = bot - t;
            if (w < h * 1.6f) {
                float side = Math.min(w, h), cx = (l + r) / 2, cy = (t + bot) / 2;
                l = cx - side / 2; r = cx + side / 2; t = cy - side / 2; bot = cy + side / 2;
            }
        }
        float rad = k.circle ? Math.min(r - l, bot - t) / 2 : Math.min(k.radius * d, Math.min(r - l, bot - t) / 2);
        float depth = k.depth * d;
        float press = pressed && depth > 0 ? depth * 0.7f : 0;
        p.reset();
        p.setAntiAlias(true);
        // glow
        if (k.glow != 0) {
            rf.set(l, t, r, bot);
            shape(path, rf, rad, k.chamfer);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(3 * d);
            p.setColor(k.glow);
            p.setMaskFilter(new BlurMaskFilter(4 * d, BlurMaskFilter.Blur.NORMAL));
            c.drawPath(path, p);
            p.setMaskFilter(null);
        }
        // 3D edge
        if (depth > 0) {
            rf.set(l, t + depth, r, bot);
            shape(path, rf, rad, k.chamfer);
            p.setStyle(Paint.Style.FILL);
            p.setColor(k.depthColor);
            c.drawPath(path, p);
            bot -= depth;
            t += press;
            bot += press;
        }
        rf.set(l, t, r, bot);
        shape(path, rf, rad, k.chamfer);
        // soft UI: a dark shadow down-right and a light one up-left (pressed: flatter)
        if (k.neuDark != 0 && !pressed) {
            p.setStyle(Paint.Style.FILL);
            p.setMaskFilter(new BlurMaskFilter(3.5f * d, BlurMaskFilter.Blur.NORMAL));
            c.save();
            c.translate(1.8f * d, 2.2f * d);
            p.setColor(k.neuDark);
            c.drawPath(path, p);
            c.restore();
            c.save();
            c.translate(-1.6f * d, -1.8f * d);
            p.setColor(k.neuLight);
            c.drawPath(path, p);
            c.restore();
            p.setMaskFilter(null);
        }
        // face
        p.setStyle(Paint.Style.FILL);
        if (k.outlineOnly) {
            if (pressed) {
                p.setColor(k.stroke != 0 ? (k.stroke & 0x00FFFFFF) | 0x33000000 : 0x22FFFFFF);
                c.drawPath(path, p);
            }
        } else {
        int top = pressed ? dim(k.top, depth > 0 ? 0.94f : 0.82f) : k.top, bt = pressed ? dim(k.bottom, depth > 0 ? 0.94f : 0.82f) : k.bottom;
        if (pressed && (k.top >>> 24) < 0x40) { top = 0x33FFFFFF; bt = 0x22FFFFFF; }
        p.setShader(new LinearGradient(0, t, 0, bot, top, bt, Shader.TileMode.CLAMP));
        c.drawPath(path, p);
        p.setShader(null);
        }
        if (tex != null && k.texAlpha > 0) {
            BitmapShader bs = new BitmapShader(tex, Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            p.setShader(bs);
            p.setAlpha(k.texAlpha);
            c.drawPath(path, p);
            p.setShader(null);
            p.setAlpha(255);
        }
        if (k.gloss) {
            c.save();
            c.clipPath(path);
            p.setShader(new LinearGradient(0, t, 0, t + (bot - t) * 0.55f, 0x55FFFFFF, 0x08FFFFFF, Shader.TileMode.CLAMP));
            rf.set(l, t, r, t + (bot - t) * 0.52f);
            c.drawRoundRect(rf, rad, rad, p);
            p.setShader(null);
            c.restore();
        }
        if (k.patch != 0) {
            float cx = (l + r) / 2, cy = (t + bot) / 2, pw = Math.min((r - l) * 0.18f, 26 * d), ph = (bot - t) * 0.42f;
            rf.set(cx - pw, cy - ph / 2, cx + pw, cy + ph / 2);
            p.setColor(k.patch);
            c.drawRoundRect(rf, 3 * d, 3 * d, p);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(0.9f * d);
            p.setColor(0xCCFFF2DA);
            p.setPathEffect(new DashPathEffect(new float[]{2.5f * d, 2f * d}, 0));
            rf.inset(2.2f * d, 2.2f * d);
            c.drawRoundRect(rf, 2 * d, 2 * d, p);
            p.setPathEffect(null);
            p.setStyle(Paint.Style.FILL);
        }
        rf.set(l, t, r, bot);
        // frames
        if (k.stroke != 0) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(k.strokeW * d);
            if (k.strokeTop != 0) p.setShader(new LinearGradient(l, t, r, bot, k.stroke, k.strokeTop, Shader.TileMode.CLAMP));
            else p.setColor(pressed ? dim(k.stroke, 1.15f) : k.stroke);
            RectF fr = new RectF(rf);
            fr.inset(k.strokeW * d / 2, k.strokeW * d / 2);
            shape(path, fr, rad, k.chamfer);
            c.drawPath(path, p);
            p.setShader(null);
        }
        if (k.stroke2 != 0) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(0.8f * d);
            p.setColor(k.stroke2);
            RectF fr = new RectF(rf);
            fr.inset(3.2f * d, 3.2f * d);
            shape(path, fr, Math.max(1, rad - 3 * d), k.chamfer);
            c.drawPath(path, p);
        }
        if (k.dash != 0) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(1.1f * d);
            p.setColor(k.dash);
            p.setPathEffect(new DashPathEffect(new float[]{3.2f * d, 2.4f * d}, 0));
            RectF fr = new RectF(rf);
            fr.inset(3.6f * d, 3.6f * d);
            c.drawRoundRect(fr, Math.max(1, rad - 3 * d), Math.max(1, rad - 3 * d), p);
            p.setPathEffect(null);
        }
        if (k.ring != 0) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(1.1f * d);
            p.setColor(k.ring);
            p.setPathEffect(new DashPathEffect(new float[]{1.6f * d, 2.2f * d}, 0));
            float rr = Math.min(r - l, bot - t) * 0.40f;
            c.drawCircle((l + r) / 2, (t + bot) / 2, rr, p);
            p.setPathEffect(null);
        }
        if (k.bottomBar != 0) {
            p.setStyle(Paint.Style.FILL);
            p.setColor(k.bottomBar);
            rf.set(l + rad * 0.4f, bot - 2.2f * d, r - rad * 0.4f, bot);
            c.drawRoundRect(rf, d, d, p);
        }
        p.setStyle(Paint.Style.FILL);
    }

    // ------------------------------------------------------------------ hooks
    private static int sTheme = -1;
    private static S sCur;
    private static final Paint KP = new Paint(Paint.ANTI_ALIAS_FLAG);
    private static final RectF KR = new RectF();
    private static final Path KPATH = new Path();
    private static float sD = 3;
    private static Context sCtx;

    /** The letter / function key drawables for the active skin, or null when the theme is not a skin. */
    static Drawable[] keys(Context c) {
        int th = currentTheme(c);
        S s = ALL.get(th);
        sTheme = th;
        sCur = s;
        sCtx = c.getApplicationContext();
        sD = c.getResources().getDisplayMetrics().density;
        if (s == null) return null;
        return new Drawable[]{drawable(c, s.key), drawable(c, s.func)};
    }

    /** Enter and space get their own look; called for every key from KeyStyle.drawKey. */
    static boolean drawSpecial(Canvas c, Drawable d, Keyboard.Key k) {
        S s = sCur;
        if (s == null || k == null || k.codes == null || k.codes.length == 0) return false;
        int code = k.codes[0];
        K spec = code == 10 ? s.enter : (code == 32 || code == -117) ? s.space : null;
        if (spec == null || spec == s.key || spec == s.func) return false;
        paint(c, d.getBounds(), spec, k.pressed, sD, tex(sCtx, spec.tex), KP, KR, KPATH);
        return true;
    }

    static void reset() {
        sCur = null;
    }

    /** 3.11: the smart bar copies the keyboard background as a bitmap; skins use layered backgrounds. */
    public static Bitmap bitmapOf(Drawable d) {
        if (d instanceof android.graphics.drawable.BitmapDrawable) return ((android.graphics.drawable.BitmapDrawable) d).getBitmap();
        int w = d.getIntrinsicWidth() > 0 ? d.getIntrinsicWidth() : 720, h = d.getIntrinsicHeight() > 0 ? d.getIntrinsicHeight() : 480;
        w = Math.min(w, 1440);
        h = Math.min(h, 1440);
        Bitmap b = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(b);
        Rect old = new Rect(d.getBounds());
        d.setBounds(0, 0, w, h);
        d.draw(c);
        d.setBounds(old);
        return b;
    }
}
