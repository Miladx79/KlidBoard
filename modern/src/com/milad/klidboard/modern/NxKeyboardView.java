package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 3.20 – the keys of Klid Board's own keyboard, drawn and touched here from scratch: one View, every key painted
 * with the chosen {@link NxLook.Style} and {@link NxLook.Theme}. Touch: tap, long-press alternatives (slide to
 * pick), swipe up on a key types its corner hint, backspace repeat + slide left to select words to delete,
 * slide on the space bar moves the cursor, multi-touch rollover. Key previews and the long-press strip are drawn
 * by {@link Overlay}, a non-touchable layer over the whole input view so they can rise above the top row.
 */
public final class NxKeyboardView extends View {
    public interface Listener {
        void onText(String text);

        void onSpecial(int code);

        /** cursor slide on the space bar: dx in characters (negative = left). */
        void onCursor(int dx);

        /** slide-to-delete from backspace: words selected so far (0 clears), done=true on release. */
        void onDeleteWords(int words, boolean done);

        void onLongSpecial(int code);

        /** 3.23: a Nokia multi-tap key. */
        void onMulti(NxLayout.Key k);

        /** 3.23: the same letter tapped twice quickly («کلیدهای دو ضربه‌ای»): replace it with its second letter. */
        void onDoubleTap(NxLayout.Key k);

        /** 3.23: a swipe over the letters (0 up, 1 down, 2 left, 3 right); true when it did something. */
        boolean onSwipe(int dir);

        /** Long-press opened a persistent popup panel (comma / period). */
        boolean onPersistPopup(NxLayout.Key k);

        /** 3.26: vertical cursor drag on space bar (2D touchpad mode). */
        void onCursorVertical(int dy);

        /** 3.26: offline glide/swipe typing gesture across letter keys. */
        void onGlide(List<android.graphics.PointF> path);
    }

    // 3.26: Autopilot dynamic hit-box priors, split mode, and glide trail
    private java.util.Map<Character, Float> autopilotWeights;
    private boolean splitMode;
    private final List<android.graphics.PointF> glideTrail = new ArrayList<android.graphics.PointF>();
    private final Paint glidePaint = new Paint(Paint.ANTI_ALIAS_FLAG);

    public void setAutopilot(java.util.Map<Character, Float> weights) {
        autopilotWeights = weights;
        if (NxLook.sp(getContext()).getBoolean("nx_autopilot_show", false)) invalidate();
    }

    public void setSplit(boolean split) {
        if (splitMode != split) {
            splitMode = split;
            layoutKeys(getWidth());
            invalidate();
        }
    }

    private final Handler h = new Handler(Looper.getMainLooper());
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
    private final Paint hintP = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
    private final RectF r = new RectF();
    private final Map<String, Drawable> icons = new HashMap<String, Drawable>();

    private NxLayout.Page page;
    private NxLook.Theme theme;
    private NxLook.Style style;
    private Listener listener;
    private boolean preview; // static preview (settings cards): no touch
    private boolean drawBg = true; // false inside the IME: the input view paints the background (gradient / photo)
    private android.graphics.drawable.Drawable previewPhoto;
    private NxBack back;
    private Shader rainbow;
    private int rainbowW;
    private int rowH, padTop, padBottom, padSide;
    private float gap, radiusF;
    private boolean shiftOn, capsOn;
    private int enterIcon; // 0 return, 1 search, 2 send, 3 next, 4 done, 5 go
    private String spaceLabel = "";
    Overlay overlay;

    public NxKeyboardView(Context c) {
        super(c);
        setTag("nx_keys");
        text.setTypeface(NxLook.font(c));
        hintP.setTypeface(NxLook.font(c));
        text.setTextAlign(Paint.Align.CENTER);
        hintP.setTextAlign(Paint.Align.CENTER);
        setHapticFeedbackEnabled(true);
        reload();
    }

    /** Re-reads look and sizes from prefs. */
    public void reload() {
        Context c = getContext();
        theme = NxLook.theme(c);
        style = NxLook.style(c);
        rowH = dp(NxLook.rowDp(c));
        padTop = dp(5);
        padBottom = dp(NxLook.bottomPadDp(c));
        padSide = dp(4);
        gap = dp(style.gap) * NxLook.gapPct(c) / 100f;
        radiusF = Math.min(0.5f, style.round * NxLook.roundPct(c) / 100f);
        text.setFakeBoldText(false);
        icons.clear();
        previewPhoto = null;
        back = null;
        rainbow = null;
        applyFont();
        requestLayout();
        invalidate();
    }

    public void setLook(NxLook.Theme t, NxLook.Style s) {
        theme = t;
        style = s;
        gap = dp(s.gap) * NxLook.gapPct(getContext()) / 100f;
        radiusF = Math.min(0.5f, s.round * NxLook.roundPct(getContext()) / 100f);
        icons.clear();
        previewPhoto = null;
        back = null;
        rainbow = null;
        applyFont();
        invalidate();
    }

    private float fontScale = 1f;

    private void applyFont() {
        String name = NxLook.keyFontName(getContext(), theme);
        android.graphics.Typeface f = NxLook.font(getContext(), name);
        text.setTypeface(NxLook.boldLabels(getContext()) ? android.graphics.Typeface.create(f, android.graphics.Typeface.BOLD) : f);
        text.setFakeBoldText(NxLook.fontThin(name));
        hintP.setTypeface(f);
        fontScale = NxLook.fontScale(name);
    }

    public NxLook.Theme theme() {
        return theme;
    }

    public void setPreviewOnly(boolean p, int rowDp) {
        preview = p;
        rowH = dp(rowDp);
        padBottom = dp(4);
        requestLayout();
    }

    public void setDrawBackground(boolean b) {
        drawBg = b;
        invalidate();
    }

    public void setListener(Listener l) {
        listener = l;
    }

    public void setPage(NxLayout.Page p) {
        page = p;
        cancelAll();
        requestLayout();
        layoutKeys(getWidth());
        invalidate();
    }

    public NxLayout.Page page() {
        return page;
    }

    public void setShift(boolean on, boolean caps) {
        shiftOn = on;
        capsOn = caps;
        invalidate();
    }

    public void setEnter(int icon) {
        enterIcon = icon;
        invalidate();
    }

    public void setSpaceLabel(String s) {
        spaceLabel = s == null ? "" : s;
        invalidate();
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private int targetRowsHeight() {
        boolean numRow = NxLook.numberRow(getContext());
        return numRow ? (Math.round(rowH * 0.86f) + rowH * 4) : (rowH * 4);
    }

    private int rowHeight(int i) {
        if (page == null || page.rows.isEmpty()) return rowH;
        int n = page.rows.size();
        // Keep mini previews compact; for the real keyboard lock every page to the letters height
        if (preview) {
            List<NxLayout.Key> row = page.rows.get(i);
            boolean digits = row.size() == 10 && n >= 5 && i == 0 && !page.id.equals("num") && !page.id.equals("phone");
            return digits ? Math.round(rowH * 0.86f) : rowH;
        }
        int target = targetRowsHeight();
        boolean numRow = NxLook.numberRow(getContext());
        // When the number row is shown, 5-row letter and symbol pages share the exact same top row height (0.86x)
        if (numRow && n == 5 && page.rows.get(0).size() == 10 && !page.id.equals("num") && !page.id.equals("phone")) {
            return i == 0 ? Math.round(rowH * 0.86f) : rowH;
        }
        int base = target / n;
        return i == n - 1 ? target - base * (n - 1) : base;
    }

    @Override protected void onMeasure(int wSpec, int hSpec) {
        int w = MeasureSpec.getSize(wSpec);
        int hh = padTop + padBottom;
        if (preview) {
            if (page != null) for (int i = 0; i < page.rows.size(); i++) hh += rowHeight(i);
            else hh += rowH * 4;
        } else {
            hh += targetRowsHeight();
        }
        setMeasuredDimension(w, hh);
    }

    @Override protected void onSizeChanged(int w, int hh, int ow, int oh) {
        layoutKeys(w);
    }

    private void layoutKeys(int w) {
        if (page == null || w <= 0) return;
        float maxUnits = 0;
        for (int i = 0; i < page.rows.size(); i++) {
            if (page.centered.contains(i)) continue;
            float t = 0;
            for (NxLayout.Key k : page.rows.get(i)) t += k.w;
            if (i < page.rows.size() - 1) maxUnits = Math.max(maxUnits, t);
        }
        float splitGap = splitMode && page.rows.size() >= 4 ? dp(NxLook.sp(getContext()).getInt("nx_split_gap", 54)) : 0f;
        float y = padTop;
        float avail = w - padSide * 2;
        for (int i = 0; i < page.rows.size(); i++) {
            List<NxLayout.Key> row = page.rows.get(i);
            float total = 0;
            for (NxLayout.Key k : row) total += k.w;
            boolean doSplit = splitGap > 0f && row.size() >= 5;
            float rowAvail = doSplit ? Math.max(avail * 0.4f, avail - splitGap) : avail;
            float unit = page.centered.contains(i) && maxUnits > 0 ? rowAvail / maxUnits : rowAvail / total;
            float x0 = padSide + (avail - (unit * total + (doSplit ? splitGap : 0f))) / 2f;
            int rh = rowHeight(i);
            float x = x0;
            int mid = row.size() / 2;
            for (int j = 0; j < row.size(); j++) {
                NxLayout.Key k = row.get(j);
                if (doSplit && j == mid) x += splitGap;
                k.x = x;
                k.y = y;
                k.kw = k.w * unit;
                k.kh = rh;
                x += k.kw;
            }
            y += rh;
        }
    }

    // ------------------------------------------------------------------ drawing

    @Override protected void onDraw(Canvas c) {
        if (theme == null) return;
        if (drawBg) drawBackground(c, getWidth(), getHeight());
        if (page == null) return;
        for (List<NxLayout.Key> row : page.rows) for (NxLayout.Key k : row) drawKey(c, k, isDown(k));
        // 3.26: optional glide typing trail ribbon
        if (glideTrail.size() >= 2) {
            glidePaint.setStyle(Paint.Style.STROKE);
            glidePaint.setStrokeCap(Paint.Cap.ROUND);
            glidePaint.setStrokeJoin(Paint.Join.ROUND);
            int n = glideTrail.size();
            for (int i = 1; i < n; i++) {
                float frac = (float) i / n;
                glidePaint.setColor(NxLook.argb((int) (45 + frac * 195), theme.accent));
                glidePaint.setStrokeWidth(dp(2f + frac * 5.5f));
                android.graphics.PointF a = glideTrail.get(i - 1);
                android.graphics.PointF b = glideTrail.get(i);
                c.drawLine(a.x, a.y, b.x, b.y, glidePaint);
            }
            glidePaint.setStyle(Paint.Style.FILL);
        }
    }

    private void drawBackground(Canvas c, int w, int hh) {
        if (back == null) back = new NxBack(getContext(), theme);
        back.setBounds(0, 0, w, hh);
        back.draw(c);
    }

    private void drawBackgroundOld(Canvas c, int w, int hh) {
        if (theme.photo) {
            if (previewPhoto == null) previewPhoto = NxLook.photo(getContext());
            if (previewPhoto != null) {
                previewPhoto.setBounds(0, 0, w, hh);
                previewPhoto.draw(c);
                return;
            }
        }
        if (theme.bg2 != 0) {
            fill.setShader(new LinearGradient(0, 0, 0, hh, theme.bg | 0xFF000000, theme.bg2 | 0xFF000000, Shader.TileMode.CLAMP));
            c.drawRect(0, 0, w, hh, fill);
            fill.setShader(null);
        } else {
            c.drawColor(theme.bg | 0xFF000000);
        }
    }

    private int keyColor(NxLayout.Key k, boolean down) {
        boolean enter = k.code == NxLayout.ENTER;
        if (enter) return down ? NxLook.Theme.press(theme.accent, theme.dark) | 0xFF000000 : theme.accent;
        if (k.code == NxLayout.SHIFT && (shiftOn || capsOn)) return Contrast.mix(theme.func | 0xFF000000, theme.accent | 0xFF000000, 0.35f);
        android.content.SharedPreferences pr = NxLook.sp(getContext());
        if (k.func && pr.getBoolean("mbgcaction", false)) {
            // «رنگ دوگانه‌ی کلیدها»: the side keys take a tint of the theme's accent
            int c = Contrast.mix(theme.func | 0xFF000000, theme.accent | 0xFF000000, 0.42f) & 0xFFFFFF | (Math.max(theme.func >>> 24, 0x90) << 24);
            return down ? NxLook.Theme.press(c, theme.dark) : c;
        }
        if (k.func || (k.digitRow && pr.getBoolean("mbgcnum", false))) return down ? theme.funcDown : theme.func;
        return down ? theme.keyDown : theme.key;
    }

    private int labelColor(NxLayout.Key k) {
        if (k.code == NxLayout.ENTER) return theme.accentText;
        return k.func ? theme.funcText : theme.text;
    }

    private final java.util.HashMap<Object, Drawable> oldFaces = new java.util.HashMap<Object, Drawable>();
    private final int[] PRESSED = {android.R.attr.state_pressed}, NORMAL = {};

    /** 3.23: a key of an old Klid Board theme, drawn with that theme's own key picture. */
    private boolean drawOldKey(Canvas c, NxLayout.Key k, boolean down) {
        Object spec = k.code == NxLayout.ENTER ? theme.oldEnter : k.code == NxLayout.SPACE ? theme.oldSpace : k.func ? theme.oldFunc : theme.oldKey;
        if (spec == null) return false;
        Drawable d = oldFaces.get(spec);
        if (d == null) {
            d = NxLook.oldDrawable(getContext(), spec);
            if (d == null) return false;
            oldFaces.put(spec, d);
        }
        d.setState(down ? PRESSED : NORMAL);
        d.setBounds(Math.round(r.left), Math.round(r.top), Math.round(r.right), Math.round(r.bottom));
        d.draw(c);
        return true;
    }

    private void drawKey(Canvas c, NxLayout.Key k, boolean down) {
        float hg = gap / 2f;
        float vg = gap * 0.65f;
        r.set(k.x + hg, k.y + vg, k.x + k.kw - hg, k.y + k.kh - vg);
        if (theme.oldNo != 0 && drawOldKey(c, k, down)) {
            drawLabel(c, k, r, labelColor(k), down);
            return;
        }
        float rad = Math.min(r.width(), r.height()) * radiusF;
        int col = keyColor(k, down);
        int kind = style.kind;
        boolean enter = k.code == NxLayout.ENTER;
        switch (kind) {
            case 1: // outline
                fill.setStyle(Paint.Style.FILL);
                fill.setColor(enter ? col : down ? theme.keyDown : NxLook.argb(0x14, theme.text));
                c.drawRoundRect(r, rad, rad, fill);
                if (!enter) {
                    fill.setStyle(Paint.Style.STROKE);
                    fill.setStrokeWidth(dp(1.2f));
                    fill.setColor(theme.stroke != 0 ? theme.stroke : NxLook.argb(0x55, theme.text));
                    c.drawRoundRect(r, rad, rad, fill);
                    fill.setStyle(Paint.Style.FILL);
                }
                break;
            case 2: // borderless: only the action key and pressed keys get a shape
                if (enter || down || (k.code == NxLayout.SHIFT && (shiftOn || capsOn))) {
                    fill.setColor(col);
                    c.drawRoundRect(r, rad, rad, fill);
                }
                break;
            case 3: { // floating bubble with a soft shadow
                fill.setColor(theme.dark ? 0x66000000 : 0x26000000);
                r.offset(0, dp(1.6f));
                c.drawRoundRect(r, rad, rad, fill);
                r.offset(0, -dp(1.6f));
                fill.setColor(theme.dark ? 0x22000000 : 0x10000000);
                RectF s2 = new RectF(r);
                s2.inset(-dp(0.8f), -dp(0.4f));
                s2.offset(0, dp(2.6f));
                c.drawRoundRect(s2, rad, rad, fill);
                fill.setColor(col);
                c.drawRoundRect(r, rad, rad, fill);
                break;
            }
            case 4: { // neumorphic: light from the top-left, shadow to the bottom-right
                int base = NxLook.opaque(theme.bg, theme.bg);
                int face = enter ? col : down ? NxLook.darken(base, 0.06f) : base;
                if (!down) {
                    fill.setColor(theme.dark ? 0x55000000 : 0x33000000);
                    r.offset(dp(2), dp(2));
                    c.drawRoundRect(r, rad, rad, fill);
                    r.offset(-dp(4), -dp(4));
                    fill.setColor(theme.dark ? 0x14FFFFFF : 0xCCFFFFFF);
                    c.drawRoundRect(r, rad, rad, fill);
                    r.offset(dp(2), dp(2));
                }
                fill.setColor(face | 0xFF000000);
                c.drawRoundRect(r, rad, rad, fill);
                break;
            }
            case 5: { // island: a 3D edge under each key that disappears when pressed
                int edge = NxLook.darken(NxLook.opaque(col, theme.bg), theme.dark ? 0.45f : 0.22f);
                if (!down) {
                    fill.setColor(edge);
                    c.drawRoundRect(r, rad, rad, fill);
                    r.bottom -= dp(2.4f);
                } else r.top += dp(1.6f);
                fill.setColor(col);
                c.drawRoundRect(r, rad, rad, fill);
                break;
            }
            case 6: { // underline
                if (enter || down) {
                    fill.setColor(col);
                    c.drawRoundRect(r, rad + dp(6), rad + dp(6), fill);
                } else {
                    fill.setColor(NxLook.argb(k.func ? 0x40 : 0x60, theme.text));
                    float lw = Math.min(r.width() * 0.55f, dp(26));
                    c.drawRoundRect(r.centerX() - lw / 2, r.bottom - dp(5), r.centerX() + lw / 2, r.bottom - dp(3), dp(1), dp(1), fill);
                }
                break;
            }
            case 7: { // glass: frosted key with a bright rim at the top
                fill.setColor(enter ? col : down ? NxLook.argb(theme.dark ? 0x4A : 0xE6, 0xFFFFFF) : NxLook.argb(theme.dark ? (k.func ? 0x1C : 0x2A) : (k.func ? 0x80 : 0xB3), 0xFFFFFF));
                c.drawRoundRect(r, rad, rad, fill);
                if (!enter) {
                    fill.setStyle(Paint.Style.STROKE);
                    fill.setStrokeWidth(dp(1f));
                    fill.setShader(new LinearGradient(0, r.top, 0, r.bottom, theme.dark ? 0x66FFFFFF : 0xFFFFFFFF, theme.dark ? 0x0AFFFFFF : 0x22FFFFFF, Shader.TileMode.CLAMP));
                    c.drawRoundRect(r, rad, rad, fill);
                    fill.setShader(null);
                    fill.setStyle(Paint.Style.FILL);
                }
                break;
            }
            case 8: { // round keys: a circle in the key's cell (wide keys stay a capsule)
                fill.setColor(col);
                if (r.width() <= r.height() * 1.35f) {
                    float cr = Math.min(r.width(), r.height()) / 2f;
                    c.drawCircle(r.centerX(), r.centerY(), cr, fill);
                } else c.drawRoundRect(r, r.height() / 2f, r.height() / 2f, fill);
                break;
            }
            case 10: { // the old Klid Board key: soft top-to-bottom face, a thin frame and a shadow line under it
                int base = enter ? col | 0xFF000000 : NxLook.opaque(col, theme.bg);
                if (!down) {
                    fill.setColor(theme.dark ? 0x66000000 : 0x40000000);
                    r.offset(0, dp(1.3f));
                    c.drawRoundRect(r, rad, rad, fill);
                    r.offset(0, -dp(1.3f));
                }
                fill.setShader(new LinearGradient(0, r.top, 0, r.bottom, Contrast.mix(base, 0xFFFFFFFF, down ? 0.02f : 0.14f), Contrast.mix(base, 0xFF000000, 0.06f), Shader.TileMode.CLAMP));
                c.drawRoundRect(r, rad, rad, fill);
                fill.setShader(null);
                fill.setStyle(Paint.Style.STROKE);
                fill.setStrokeWidth(dp(0.9f));
                fill.setColor(Contrast.mix(base, 0xFF000000, theme.dark ? 0.35f : 0.18f));
                c.drawRoundRect(r, rad, rad, fill);
                fill.setStyle(Paint.Style.FILL);
                break;
            }
            case 11: { // gradient face: key colour into a breath of the accent
                int base = NxLook.opaque(col, theme.bg);
                int to = enter ? Contrast.mix(base, 0xFF000000, 0.15f) : Contrast.mix(base, theme.accent | 0xFF000000, down ? 0.4f : 0.22f);
                fill.setShader(new LinearGradient(r.left, r.top, r.right, r.bottom, base, to, Shader.TileMode.CLAMP));
                c.drawRoundRect(r, rad, rad, fill);
                fill.setShader(null);
                break;
            }
            case 12: { // neon: dark glass with a glowing rim in the accent colour
                int acc = theme.accent | 0xFF000000;
                fill.setColor(enter ? col : down ? NxLook.argb(0x55, acc) : NxLook.argb(theme.dark ? 0x22 : 0x18, acc));
                c.drawRoundRect(r, rad, rad, fill);
                if (!enter) {
                    fill.setStyle(Paint.Style.STROKE);
                    for (int i = 3; i >= 1; i--) {
                        fill.setStrokeWidth(dp(i * 1.6f));
                        fill.setColor(NxLook.argb(i == 1 ? 0xE6 : i == 2 ? 0x40 : 0x1A, acc));
                        c.drawRoundRect(r, rad, rad, fill);
                    }
                    fill.setStyle(Paint.Style.FILL);
                }
                break;
            }
            case 13: { // mechanical keycap: a darker skirt and a lighter, slightly raised top
                int base = NxLook.opaque(col, theme.bg);
                fill.setColor(Contrast.mix(base, 0xFF000000, theme.dark ? 0.38f : 0.2f));
                c.drawRoundRect(r, rad, rad, fill);
                RectF top = new RectF(r);
                top.inset(r.width() * 0.09f, r.height() * 0.08f);
                top.offset(0, down ? 0 : -r.height() * 0.05f);
                fill.setColor(down ? Contrast.mix(base, 0xFF000000, 0.08f) : Contrast.mix(base, 0xFFFFFFFF, theme.dark ? 0.06f : 0.35f));
                c.drawRoundRect(top, rad * 0.8f, rad * 0.8f, fill);
                break;
            }
            case 14: { // glossy: the face with a light reflection over its top half
                fill.setColor(col);
                c.drawRoundRect(r, rad, rad, fill);
                RectF gl = new RectF(r.left + dp(1), r.top + dp(1), r.right - dp(1), r.centerY());
                fill.setShader(new LinearGradient(0, gl.top, 0, gl.bottom, down ? 0x30FFFFFF : 0x66FFFFFF, 0x08FFFFFF, Shader.TileMode.CLAMP));
                c.drawRoundRect(gl, rad, rad, fill);
                fill.setShader(null);
                break;
            }
            case 15: { // stitched: the face with a dashed seam inside, like leather or denim
                fill.setColor(col);
                c.drawRoundRect(r, rad, rad, fill);
                if (!enter) {
                    RectF in = new RectF(r);
                    in.inset(dp(3), dp(3));
                    fill.setStyle(Paint.Style.STROKE);
                    fill.setStrokeWidth(dp(1f));
                    fill.setColor(NxLook.argb(0x90, theme.text));
                    fill.setPathEffect(new android.graphics.DashPathEffect(new float[]{dp(3), dp(2.5f)}, 0));
                    c.drawRoundRect(in, Math.max(0, rad - dp(3)), Math.max(0, rad - dp(3)), fill);
                    fill.setPathEffect(null);
                    fill.setStyle(Paint.Style.FILL);
                }
                break;
            }
            default:
                fill.setColor(col);
                c.drawRoundRect(r, rad, rad, fill);
                if (theme.rainbow && !enter) {
                    // RGB gaming: a rainbow rim that runs across the whole keyboard
                    if (rainbow == null || rainbowW != getWidth()) {
                        rainbowW = getWidth();
                        rainbow = new LinearGradient(0, 0, Math.max(1, getWidth()), getHeight(),
                                new int[]{0xFFFF0055, 0xFFFFAA00, 0xFF00FF88, 0xFF00C8FF, 0xFF8A2BFF, 0xFFFF0055}, null, Shader.TileMode.CLAMP);
                    }
                    fill.setStyle(Paint.Style.STROKE);
                    fill.setStrokeWidth(dp(1.4f));
                    fill.setShader(rainbow);
                    c.drawRoundRect(r, rad, rad, fill);
                    fill.setShader(null);
                    fill.setStyle(Paint.Style.FILL);
                } else if (theme.stroke != 0 && !enter) {
                    fill.setStyle(Paint.Style.STROKE);
                    fill.setStrokeWidth(dp(1f));
                    fill.setColor(theme.stroke);
                    c.drawRoundRect(r, rad, rad, fill);
                    fill.setStyle(Paint.Style.FILL);
                }
        }
        if (kind == 5 && !down) r.bottom += dp(2.4f);
        drawLabel(c, k, r, labelColor(k), down);
    }

    private Drawable icon(String name, int color) {
        String key = name + color;
        Drawable d = icons.get(key);
        if (d == null) {
            d = Ui.tinted(getContext(), name, color);
            if (d != null) {
                d = d.mutate();
                d.setLayoutDirection(LAYOUT_DIRECTION_LTR);
                d.setAutoMirrored(false);
            }
            icons.put(key, d);
        }
        return d;
    }

    private String iconFor(NxLayout.Key k) {
        switch (k.code) {
            case NxLayout.SHIFT:
                return capsOn ? "km_nx_caps2" : shiftOn ? "km_nx_shift_on" : "km_nx_shift";
            case NxLayout.DEL:
                return "km_nx_back";
            case NxLayout.LANG:
                return "km_nx_globe";
            case NxLayout.EMOJI:
                return "km_nx_emoji";
            case NxLayout.LEFT:
                return "km_nx_left";
            case NxLayout.RIGHT:
                return "km_nx_right";
            case NxLayout.CLIP:
                return "km_nx_clip";
            case NxLayout.ENTER:
                return enterIcon == 1 ? "km_nx_search" : enterIcon == 2 ? "km_nx_send" : enterIcon == 3 || enterIcon == 5 ? "km_nx_next" : enterIcon == 4 ? "km_nx_done" : "km_nx_ret";
            default:
                return null;
        }
    }

    static boolean isCombiningMark(String s) {
        if (s == null || s.length() != 1) return false;
        int t = Character.getType(s.charAt(0));
        return t == Character.NON_SPACING_MARK || t == Character.COMBINING_SPACING_MARK || t == Character.ENCLOSING_MARK;
    }

    private void drawDottedCircle(Canvas c, float cx, float cy, float radius, int color) {
        fill.setStyle(Paint.Style.STROKE);
        fill.setStrokeWidth(dp(1.2f));
        fill.setColor(NxLook.argb(0x66, color));
        fill.setPathEffect(new android.graphics.DashPathEffect(new float[]{dp(2f), dp(2.2f)}, 0));
        c.drawCircle(cx, cy, radius, fill);
        fill.setPathEffect(null);
        fill.setStyle(Paint.Style.FILL);
    }

    private void drawLabel(Canvas c, NxLayout.Key k, RectF box, int color, boolean down) {
        String ic = iconFor(k);
        float cx = box.centerX(), cy = box.centerY();
        float pct = NxLook.labelPct(getContext()) / 100f;
        if (ic != null) {
            Drawable d = icon(ic, color);
            if (d != null) {
                int s = Math.round(Math.min(box.height() * 0.46f, dp(24)) * Math.min(pct, 1.15f));
                d.setBounds(Math.round(cx - s / 2f), Math.round(cy - s / 2f), Math.round(cx + s / 2f), Math.round(cy + s / 2f));
                d.draw(c);
            }
            return;
        }
        String label = k.label;
        if (k.code == NxLayout.SPACE) {
            String sl = spaceLabel.isEmpty() ? label : spaceLabel;
            text.setColor(NxLook.argb("␣".equals(sl) ? 0xDD : 0x99, color));
            text.setTextSize(Math.min(box.height() * 0.34f, dp("␣".equals(sl) ? 18 : 13)) * pct);
            c.drawText(ellipsize(sl, box.width() - dp(12)), cx, cy - (text.descent() + text.ascent()) / 2f, text);
            return;
        }
        boolean wordy = label.length() > 2 || (k.func && label.length() > 1) || label.equals("\uFDFC");
        float size;
        if (k.code == NxLayout.ZWNJ) size = Math.min(box.height() * 0.24f, dp(11));
        else if (wordy) size = Math.min(box.height() * 0.30f, dp(15));
        else if (k.func) size = Math.min(box.height() * 0.38f, dp(20));
        else size = Math.min(box.height() * 0.46f, dp(23));
        // never wider than the key: 12 Persian keys on a narrow phone
        size = Math.min(size * pct * fontScale, box.width() * (wordy ? 0.42f : 0.66f) * Math.min(fontScale, 1.2f));
        text.setTextSize(size);
        // 3.24: long labels (kaomoji) shrink to fit before they are cut
        float lw = text.measureText(label), room = box.width() - dp(6);
        if (lw > room && room > 0) text.setTextSize(Math.max(dp(8.5f), size * room / lw));
        text.setColor(color);
        boolean showHint = k.hint != null && NxLook.hints(getContext()) && !preview || (k.hint != null && preview);
        float yy = cy - (text.descent() + text.ascent()) / 2f;
        if (k.code == NxLayout.ZWNJ) {
            text.setColor(NxLook.argb(0xCC, color));
        }
        if (isCombiningMark(label)) {
            drawDottedCircle(c, cx, cy, Math.min(box.width(), box.height()) * 0.22f, color);
        }
        c.drawText(ellipsize(label, box.width() - dp(4)), cx, yy, text);
        if (showHint) {
            if (NxLayout.EMOJI_MARK.equals(k.hint)) {
                Drawable ed = icon("km_nx_emoji", NxLook.argb(0xB0, color));
                if (ed != null) {
                    int es = Math.round(Math.min(Math.min(box.height() * 0.26f, box.width() * 0.34f), dp(13)) * Math.min(pct, 1.15f));
                    int ex = Math.round(box.right - es - dp(3)), ey = Math.round(box.top + dp(3));
                    ed.setBounds(ex, ey, ex + es, ey + es);
                    ed.draw(c);
                }
            } else {
                hintP.setTextSize(Math.min(Math.min(box.height() * 0.21f, box.width() * 0.30f), dp(11)) * pct);
                hintP.setColor(NxLook.argb(0x9A, color));
                float hw = hintP.measureText(k.hint) / 2f + dp(3);
                float hx = box.right - hw;
                c.drawText(k.hint, hx, box.top + dp(2.5f) - hintP.ascent(), hintP);
            }
        }
    }

    private String ellipsize(String s, float max) {
        if (s == null) return "";
        if (text.measureText(s) <= max) return s;
        for (int n = s.length() - 1; n > 0; n--) {
            String t = s.substring(0, n) + "…";
            if (text.measureText(t) <= max) return t;
        }
        return s;
    }

    // ------------------------------------------------------------------ touch

    private final class Ptr {
        int id;
        NxLayout.Key key;
        float x0, y0, x, y;
        long t0;
        boolean longDone, moved, cursorMode, delSlide, popup, langSwipe, hideSwipe, gliding;
        float sx = -1; // 3.23: smoothed x («جلوگیری از تایپ حروف نزدیک»)
        float cy0; // 3.26: vertical cursor reference for 2D spacebar touchpad
        int cursorSteps, cursorStepsY, delWords;
        Runnable longR, repeatR;
    }

    private final List<Ptr> ptrs = new ArrayList<Ptr>();

    private boolean isDown(NxLayout.Key k) {
        for (Ptr p : ptrs) if (p.key == k && !p.cursorMode && !p.gliding) return true;
        return false;
    }

    private NxLayout.Key keyAt(float x, float y) {
        if (page == null) return null;
        boolean auto = NxLook.sp(getContext()).getBoolean("nx_autopilot", true)
                && autopilotWeights != null && !autopilotWeights.isEmpty();
        NxLayout.Key best = null;
        float bd = Float.MAX_VALUE;
        NxLayout.Key exact = null;
        for (List<NxLayout.Key> row : page.rows) for (NxLayout.Key k : row) {
            if (k.contains(x, y)) exact = k;
            float dx = Math.max(Math.max(k.x - x, 0), x - (k.x + k.kw));
            float dy = Math.max(Math.max(k.y - y, 0), y - (k.y + k.kh));
            float d = dx * dx + dy * dy;
            if (auto && k.code == 0 && k.text != null && k.text.length() == 1) {
                char ch = Character.toLowerCase(k.text.charAt(0));
                Float w = autopilotWeights.get(ch);
                if (w != null && w > 0.1f) {
                    // Capped invisible gravity pull toward likely next letter when near its edge
                    float pull = Math.min(k.kw * 0.22f, dp(10) * w);
                    d = Math.max(0f, (float) Math.sqrt(d) - pull);
                    d = d * d;
                }
            }
            if (d < bd) {
                bd = d;
                best = k;
            }
        }
        if (exact != null) {
            // Only let Autopilot override an exact hit when touch is near the border of a letter key
            if (auto && exact.code == 0 && best != null && best != exact && best.code == 0) {
                float cx = exact.x + exact.kw * 0.5f, cy = exact.y + exact.kh * 0.5f;
                if (Math.abs(x - cx) > exact.kw * 0.34f || Math.abs(y - cy) > exact.kh * 0.36f) {
                    return best;
                }
            }
            return exact;
        }
        return bd < dp(30) * dp(30) ? best : null;
    }

    private Ptr ptr(int id) {
        for (Ptr p : ptrs) if (p.id == id) return p;
        return null;
    }

    private void cancelAll() {
        for (Ptr p : ptrs) {
            if (p.longR != null) h.removeCallbacks(p.longR);
            if (p.repeatR != null) h.removeCallbacks(p.repeatR);
        }
        ptrs.clear();
        if (overlay != null) overlay.clear();
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        if (preview || page == null) return false;
        int a = e.getActionMasked();
        int idx = e.getActionIndex();
        switch (a) {
            case MotionEvent.ACTION_DOWN:
            case MotionEvent.ACTION_POINTER_DOWN: {
                // 3.23: «مالتی‌تاچ» off → a second finger is ignored, like the old keyboard
                if (a == MotionEvent.ACTION_POINTER_DOWN && !NxLook.sp(getContext()).getBoolean("nx_multitouch", true)) break;
                // rollover typing: a key still held when the next finger lands is typed now
                for (Ptr p : new ArrayList<Ptr>(ptrs)) {
                    if (!p.popup && !p.cursorMode && !p.delSlide && p.key != null && p.key.code == 0 && !p.longDone) {
                        release(p, false);
                        ptrs.remove(p);
                    }
                }
                down(e.getPointerId(idx), e.getX(idx), e.getY(idx));
                break;
            }
            case MotionEvent.ACTION_MOVE:
                for (int i = 0; i < e.getPointerCount(); i++) {
                    Ptr p = ptr(e.getPointerId(i));
                    if (p != null) move(p, e.getX(i), e.getY(i));
                }
                break;
            case MotionEvent.ACTION_UP:
            case MotionEvent.ACTION_POINTER_UP: {
                Ptr p = ptr(e.getPointerId(idx));
                if (p != null) {
                    move(p, e.getX(idx), e.getY(idx));
                    release(p, true);
                    ptrs.remove(p);
                }
                if (a == MotionEvent.ACTION_UP) cancelAll();
                break;
            }
            case MotionEvent.ACTION_CANCEL:
                for (Ptr p : ptrs) if (p.delSlide && listener != null) listener.onDeleteWords(0, true);
                cancelAll();
                break;
        }
        invalidate();
        return true;
    }

    private void feedback(NxLayout.Key k) {
        Context c = getContext();
        int vib = NxLook.sp(c).getInt("vibval", 10);
        if (NxLook.sp(c).getBoolean("nx_vibrate", true) && vib > 0) {
            try {
                if (vib <= 12) performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP, HapticFeedbackConstants.FLAG_IGNORE_GLOBAL_SETTING);
                else {
                    android.os.Vibrator v = (android.os.Vibrator) c.getSystemService(Context.VIBRATOR_SERVICE);
                    if (v != null) v.vibrate(vib);
                }
            } catch (Throwable ignored) {
            }
        }
        if (KeySound.enabled(NxLook.sp(c))) {
            int fx = k == null ? 5 : k.code == NxLayout.DEL ? 7 : k.code == NxLayout.ENTER ? 8 : k.code == NxLayout.SPACE ? 6 : 5;
            KeySound.play(c, fx);
        }
    }

    private void down(int id, float x, float y) {
        final NxLayout.Key k = keyAt(x, y);
        if (k == null) return;
        final Ptr p = new Ptr();
        p.id = id;
        p.key = k;
        p.x0 = p.x = x;
        p.y0 = p.y = y;
        p.t0 = SystemClock.uptimeMillis();
        ptrs.add(p);
        feedback(k);
        if (overlay != null) overlay.burst(this, k, theme);
        if (overlay != null && NxLook.preview(getContext()) && k.code == 0 && k.text != null && k.text.length() <= 3)
            overlay.showPreview(this, k, theme, style);
        if (k.code == NxLayout.DEL) {
            if (listener != null) listener.onSpecial(NxLayout.DEL);
            p.repeatR = new Runnable() {
                int n;

                @Override public void run() {
                    if (p.delSlide || !ptrs.contains(p)) return;
                    if (listener != null) listener.onSpecial(NxLayout.DEL);
                    n++;
                    h.postDelayed(this, n < 8 ? 70 : n < 20 ? 45 : 25);
                }
            };
            h.postDelayed(p.repeatR, 420);
            return;
        }
        p.longR = new Runnable() {
            @Override public void run() {
                if (!ptrs.contains(p) || p.cursorMode || p.moved && k.code != 0) return;
                p.longDone = true;
                if (k.popupType != 0 && listener != null && listener.onPersistPopup(k)) {
                    performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                    if (overlay != null) overlay.clearPreview();
                    return;
                }
                if (k.longCode != 0 && listener != null) {
                    performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                    listener.onLongSpecial(k.longCode);
                    if (overlay != null) overlay.clearPreview();
                    return;
                }
                if (k.more != null && k.more.length > 0 && overlay != null) {
                    p.popup = true;
                    overlay.showMore(NxKeyboardView.this, k, theme, style, p.x, p.y);
                    performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                } else if (k.code != 0 && listener != null) {
                    performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                    listener.onLongSpecial(k.code);
                    if (overlay != null) overlay.clearPreview();
                }
            }
        };
        h.postDelayed(p.longR, NxLook.longPressMs(getContext()));
    }

    private void move(Ptr p, float x, float y) {
        p.x = x;
        p.y = y;
        p.sx = p.sx < 0 ? x : (x - p.sx) * 0.3f + p.sx;
        float dx = x - p.x0, dy = y - p.y0;
        if (Math.abs(dx) > dp(8) || Math.abs(dy) > dp(8)) p.moved = true;
        if (p.popup && overlay != null) {
            overlay.trackMore(x, y);
            return;
        }
        NxLayout.Key k = p.key;
        if (k.code == NxLayout.SPACE) {
            // 3.23: «تعویض زبان با کشیدن فاصله» (bottom-row mode 5), or the cursor slide (switchable)
            if ("5".equals(NxLayout.downRow(getContext()))) {
                if (Math.abs(dx) > dp(40) && !p.langSwipe) {
                    p.langSwipe = true;
                    if (p.longR != null) h.removeCallbacks(p.longR);
                }
                return;
            }
            // 3.24: a swipe down on the space bar hides the keyboard
            if (!p.cursorMode && dy > dp(46) && dy > Math.abs(dx) * 1.5f && NxLook.sp(getContext()).getBoolean("nx_space_hide", true)) {
                p.hideSwipe = true;
                if (p.longR != null) h.removeCallbacks(p.longR);
                return;
            }
            if (!NxLook.sp(getContext()).getBoolean("km_space_cursor", true)) return;
            if (!p.cursorMode && Math.abs(dx) > dp(18)) {
                p.cursorMode = true;
                if (p.longR != null) h.removeCallbacks(p.longR);
                p.x0 = x;
                p.cy0 = y;
                if (overlay != null) overlay.clearPreview();
            }
            if (p.cursorMode) {
                int steps = (int) ((x - p.x0) / dp(11));
                if (steps != p.cursorSteps && listener != null) {
                    listener.onCursor(steps - p.cursorSteps);
                    p.cursorSteps = steps;
                }
                if (NxLook.sp(getContext()).getBoolean("nx_space_2d", true)) {
                    int stepsY = (int) ((y - p.cy0) / dp(26));
                    if (stepsY != p.cursorStepsY && listener != null) {
                        listener.onCursorVertical(stepsY - p.cursorStepsY);
                        p.cursorStepsY = stepsY;
                    }
                }
            }
            return;
        }
        if (k.code == NxLayout.DEL) {
            if (!NxLook.sp(getContext()).getBoolean("km_swipe_delete", true)) return;
            if (!p.delSlide && dx < -dp(22) && Math.abs(dx) > Math.abs(dy)) {
                p.delSlide = true;
                if (p.repeatR != null) h.removeCallbacks(p.repeatR);
                p.x0 = x;
            }
            if (p.delSlide) {
                int words = Math.max(0, (int) ((p.x0 - x) / dp(34)) + 1);
                if (x > p.x0 + dp(10)) words = 0;
                if (words != p.delWords && listener != null) {
                    p.delWords = words;
                    listener.onDeleteWords(words, false);
                }
            }
            return;
        }
        // 3.26: offline glide/swipe typing across letter keys (only on single-finger letter pages)
        if (k.code == 0 && !p.longDone && ptrs.size() == 1
                && k.text != null && k.text.length() == 1 && Character.isLetter(k.text.charAt(0))
                && page != null && ("fa".equals(page.id) || "en".equals(page.id) || "en_shift".equals(page.id))
                && NxLook.sp(getContext()).getBoolean("nx_glide", true)) {
            if (!p.gliding && Math.hypot(dx, dy) > k.kw * 1.15f && !(dy < -dp(26) && Math.abs(dy) > Math.abs(dx) * 1.5f)) {
                NxLayout.Key cur = keyAt(x, y);
                if (cur != null && cur != k && cur.code == 0 && cur.text != null && cur.text.length() == 1 && Character.isLetter(cur.text.charAt(0))) {
                    p.gliding = true;
                    if (p.longR != null) h.removeCallbacks(p.longR);
                    if (overlay != null) overlay.clearPreview();
                    glideTrail.clear();
                    glideTrail.add(new android.graphics.PointF(p.x0, p.y0));
                }
            }
            if (p.gliding) {
                if (glideTrail.size() < 120) {
                    android.graphics.PointF last = glideTrail.isEmpty() ? null : glideTrail.get(glideTrail.size() - 1);
                    if (last == null || Math.hypot(x - last.x, y - last.y) > dp(4)) {
                        glideTrail.add(new android.graphics.PointF(x, y));
                    }
                }
                return;
            }
        }
        // a letter key: sliding up types its corner hint (Gboard / HeliBoard style), sliding off cancels the long-press
        if (k.code == 0 && !p.longDone && dy < -dp(28) && Math.abs(dy) > Math.abs(dx) * 1.4f) {
            if (p.longR != null) h.removeCallbacks(p.longR);
        } else if (p.moved && !p.longDone && p.longR != null && (Math.abs(dx) > k.kw * 0.6f || Math.abs(dy) > k.kh * 0.7f)) {
            h.removeCallbacks(p.longR);
        }
    }

    private void release(Ptr p, boolean up) {
        if (p.longR != null) h.removeCallbacks(p.longR);
        if (p.repeatR != null) h.removeCallbacks(p.repeatR);
        NxLayout.Key k = p.key;
        if (overlay != null) overlay.clearPreview();
        if (listener == null) return;
        if (p.gliding) {
            List<android.graphics.PointF> copy = new ArrayList<android.graphics.PointF>(glideTrail);
            glideTrail.clear();
            if (up && copy.size() >= 4) listener.onGlide(copy);
            return;
        }
        if (p.popup) {
            String s = overlay != null ? overlay.pickedMore() : null;
            if (overlay != null) overlay.clearMore();
            if (s != null) listener.onText(s);
            return;
        }
        if (p.cursorMode) return;
        if (p.langSwipe) {
            listener.onSpecial(NxLayout.LANG);
            return;
        }
        if (p.hideSwipe) {
            listener.onSwipe(-1);
            return;
        }
        if (p.delSlide) {
            listener.onDeleteWords(p.delWords, true);
            return;
        }
        if (k.code == NxLayout.DEL) return; // typed on touch down
        if (p.longDone) return;
        float dy = p.y - p.y0, dx = p.x - p.x0;
        if (k.code == 0 && up) {
            // 3.23: the old swipe shortcuts over the letters (only when one is set, so normal sliding is untouched)
            int dir = -1;
            if (dy < -k.kh * 2.2f && Math.abs(dy) > Math.abs(dx) * 1.4f) dir = 0;
            else if (dy > k.kh * 1.1f && Math.abs(dy) > Math.abs(dx) * 1.4f) dir = 1;
            else if (Math.abs(dx) > k.kw * 2.2f && Math.abs(dx) > Math.abs(dy) * 1.6f) dir = dx < 0 ? 2 : 3;
            if (dir >= 0 && listener.onSwipe(dir)) {
                lastTapKey = null;
                return;
            }
        }
        if (k.code == 0 && k.multi != null) {
            listener.onMulti(k);
            return;
        }
        if (k.code == 0) {
            long tnow = SystemClock.uptimeMillis();
            android.content.SharedPreferences pr = NxLook.sp(getContext());
            if (page != null && page.rtl && pr.getBoolean("twotap", false) && k == lastTapKey && tnow - lastTapTime < twoTapMs(pr)
                    && (k.hint != null || (k.more != null && k.more.length > 0)) && Math.abs(dx) < k.kw && Math.abs(dy) < k.kh) {
                lastTapKey = null;
                listener.onDoubleTap(k);
                return;
            }
            lastTapKey = k;
            lastTapTime = tnow;
            // 3.24: a short flick down types the corner symbol too (Gboard 2025), unless a swipe-down shortcut is set
            if (up && k.hint != null && dy > dp(26) && dy < k.kh * 1.1f && Math.abs(dy) > Math.abs(dx) * 1.4f && pr.getBoolean("nx_flick_down", true)) {
                listener.onText(k.hint);
                return;
            }
            if (up && k.hint != null && dy < -dp(28) && Math.abs(dy) > Math.abs(dx) * 1.4f) {
                listener.onText(k.hint);
                return;
            }
            // a finger that slid onto a neighbour types the key it was lifted on (fat-finger corrections)
            float ux = pr.getBoolean("nx_smooth", true) && p.sx >= 0 ? p.sx : p.x;
            NxLayout.Key now = up ? keyAt(ux, p.y) : k;
            if (now != null && now != k && now.code == 0 && !p.longDone && Math.abs(dy) < k.kh) k = now;
            if (k.text != null) listener.onText(k.text);
            return;
        }
        listener.onSpecial(k.code);
    }

    private NxLayout.Key lastTapKey;
    private long lastTapTime;

    static int twoTapMs(android.content.SharedPreferences pr) {
        try {
            return Integer.parseInt(pr.getString("time", "300"));
        } catch (Throwable t) {
            return 300;
        }
    }

    @Override protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cancelAll();
    }

    // ------------------------------------------------------------------ overlay (previews + long-press strip)

    /** Drawn over the toolbar and keys; never takes touches. */
    public static final class Overlay extends View {
        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint t = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
        private final RectF rr = new RectF();
        private NxLayout.Key prevKey, moreKey;
        private NxLook.Theme th;
        private float kx, ky; // key position in overlay coordinates
        private final List<String> more = new ArrayList<String>();
        private int sel = -1, sel0, mCols = 1, mRows = 1;
        private float mLeft, mTop, mCell, mH, openX, openY;

        public Overlay(Context c) {
            super(c);
            setWillNotDraw(false);
            t.setTypeface(NxLook.font(c));
            t.setTextAlign(Paint.Align.CENTER);
            setClickable(false);
            setFocusable(false);
        }

        int dp(float v) {
            return Ui.dp(getContext(), v);
        }

        /** Takes no room of its own: the input view's height comes from the strip and the keys only. */
        @Override protected void onMeasure(int w, int hh) {
            setMeasuredDimension(MeasureSpec.getSize(w), MeasureSpec.getMode(hh) == MeasureSpec.EXACTLY ? MeasureSpec.getSize(hh) : 0);
        }

        // ---- 3.24: typing effects («افکت تایپ»): a few particles fly out of the key, drawn here, ~0.5 s
        private final java.util.ArrayList<float[]> parts = new java.util.ArrayList<float[]>(); // x, y, vx, vy, born, size, rot
        private String fx = null;
        private int fxColor;
        private long fxChecked;
        private final Runnable tick = new Runnable() {
            @Override public void run() {
                invalidate();
                if (!parts.isEmpty()) postOnAnimation(this);
            }
        };

        void burst(NxKeyboardView v, NxLayout.Key k, NxLook.Theme th) {
            long now = SystemClock.uptimeMillis();
            if (fx == null || now - fxChecked > 2000) {
                fx = NxLook.sp(getContext()).getString("nx_fx", "none");
                fxChecked = now;
            }
            if ("none".equals(fx) || k == null) return;
            int[] a = new int[2], b = new int[2];
            v.getLocationInWindow(a);
            getLocationInWindow(b);
            float cx = a[0] - b[0] + k.x + k.kw / 2f, cy = a[1] - b[1] + k.y + k.kh / 2f;
            fxColor = th.accent | 0xFF000000;
            java.util.Random r = new java.util.Random();
            int n = "ripple".equals(fx) ? 1 : 5;
            for (int i = 0; i < n; i++) {
                double ang = -Math.PI / 2 + (r.nextDouble() - 0.5) * Math.PI * 1.3;
                float sp = dp(70) + r.nextFloat() * dp(90);
                parts.add(new float[]{cx, cy, (float) (Math.cos(ang) * sp), (float) (Math.sin(ang) * sp), now, dp(7) + r.nextFloat() * dp(6), r.nextFloat() * 360});
            }
            if (parts.size() > 60) parts.subList(0, parts.size() - 60).clear();
            removeCallbacks(tick);
            postOnAnimation(tick);
        }

        private void drawParts(Canvas c) {
            if (parts.isEmpty()) return;
            long now = SystemClock.uptimeMillis();
            for (java.util.Iterator<float[]> it = parts.iterator(); it.hasNext(); ) {
                float[] q = it.next();
                float tt = (now - q[4]) / 520f;
                if (tt >= 1f) {
                    it.remove();
                    continue;
                }
                int alpha = (int) (255 * (1f - tt));
                if ("ripple".equals(fx)) {
                    p.setStyle(Paint.Style.STROKE);
                    p.setStrokeWidth(dp(2));
                    p.setColor(NxLook.argb(alpha * 3 / 4, fxColor));
                    c.drawCircle(q[0], q[1], dp(10) + tt * dp(34), p);
                    p.setStyle(Paint.Style.FILL);
                    continue;
                }
                float x = q[0] + q[2] * tt * 0.55f, y = q[1] + q[3] * tt * 0.55f + dp(40) * tt * tt;
                String glyph = "hearts".equals(fx) ? "♥" : "stars".equals(fx) ? "★" : "snow".equals(fx) ? "❄" : "flowers".equals(fx) ? "✿" : null;
                if (glyph != null) {
                    t.setTextSize(q[5] * 1.9f);
                    t.setColor(NxLook.argb(alpha, fxColor));
                    c.save();
                    c.rotate(q[6] * tt, x, y);
                    c.drawText(glyph, x, y, t);
                    c.restore();
                } else { // sparkle / confetti
                    int col = "confetti".equals(fx) ? CONF[(int) (q[6]) % CONF.length] : fxColor;
                    p.setColor(NxLook.argb(alpha, col));
                    if ("confetti".equals(fx)) {
                        c.save();
                        c.rotate(q[6] + tt * 300, x, y);
                        c.drawRect(x - q[5] / 2, y - q[5] / 4, x + q[5] / 2, y + q[5] / 4, p);
                        c.restore();
                    } else c.drawCircle(x, y, q[5] / 2.6f * (1f - tt * 0.5f), p);
                }
            }
        }

        private static final int[] CONF = {0xFFFF5C8A, 0xFFFFC23D, 0xFF4CD964, 0xFF4C9BFF, 0xFFB46BFF, 0xFF2EE6D6};

        private void pos(NxKeyboardView v, NxLayout.Key k) {
            int[] a = new int[2], b = new int[2];
            v.getLocationInWindow(a);
            getLocationInWindow(b);
            kx = a[0] - b[0] + k.x;
            ky = a[1] - b[1] + k.y;
        }

        void showPreview(NxKeyboardView v, NxLayout.Key k, NxLook.Theme theme, NxLook.Style s) {
            th = theme;
            prevKey = k;
            pos(v, k);
            invalidate();
        }

        void clearPreview() {
            if (prevKey != null) {
                prevKey = null;
                invalidate();
            }
        }

        void showMore(NxKeyboardView v, NxLayout.Key k, NxLook.Theme theme, NxLook.Style s, float fingerX, float fingerY) {
            th = theme;
            prevKey = null;
            moreKey = k;
            pos(v, k);
            more.clear();
            if (k.text != null && k.code == 0) more.add(k.text);
            for (String m : k.more) if (!more.contains(m)) more.add(m);
            if (k.code != 0) {
                more.clear();
                for (String m : k.more) more.add(m);
            }
            mCell = Math.max(k.kw - dp(2), dp(36));
            mH = Math.min(k.kh * 1.05f, dp(52));
            float maxW = Math.max(dp(120), getWidth() - dp(12));
            int maxPerRow = Math.max(4, (int) (maxW / mCell));
            if (more.size() <= maxPerRow) {
                mCols = more.size();
                mRows = 1;
            } else {
                mRows = 2;
                mCols = (more.size() + 1) / 2;
                if (mCols * mCell > maxW) mCell = maxW / mCols;
            }
            float w = mCell * mCols;
            float totalH = mH * mRows;
            mLeft = kx + k.kw / 2f - mCell / 2f;
            if (mLeft + w > getWidth() - dp(4)) mLeft = getWidth() - dp(4) - w;
            if (mLeft < dp(4)) mLeft = dp(4);
            mTop = ky - totalH - dp(6);
            if (mTop < 0) mTop = 0;
            sel = more.size() > 1 && k.code == 0 ? 1 : 0;
            sel0 = sel;
            openX = fingerX;
            openY = fingerY;
            invalidate();
        }

        void trackMore(float fingerX, float fingerY) {
            if (moreKey == null || mCols <= 0) return;
            int col0 = sel0 % mCols;
            int row0 = sel0 / mCols;
            int col = col0 + Math.round((fingerX - openX) / mCell);
            int row = mRows > 1 ? row0 + Math.round((fingerY - openY) / mH) : 0;
            if (col < 0) col = 0;
            if (col >= mCols) col = mCols - 1;
            if (row < 0) row = 0;
            if (row >= mRows) row = mRows - 1;
            int i = row * mCols + col;
            if (i >= more.size()) i = more.size() - 1;
            if (i != sel) {
                sel = i;
                performHapticFeedback(HapticFeedbackConstants.CLOCK_TICK);
                invalidate();
            }
        }

        String pickedMore() {
            return moreKey != null && sel >= 0 && sel < more.size() ? more.get(sel) : null;
        }

        void clearMore() {
            moreKey = null;
            more.clear();
            invalidate();
        }

        void clear() {
            prevKey = null;
            moreKey = null;
            more.clear();
            invalidate();
        }

        private int bubble() {
            return th.dark ? NxLook.lighten(NxLook.opaque(th.key == 0 ? th.bg : th.key, th.bg), 0.10f) | 0xFF000000
                    : 0xFFFFFFFF;
        }

        private void drawGuide(Canvas c, float cx, float cy, float rad, int col) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(dp(1.2f));
            p.setColor(NxLook.argb(0x66, col));
            p.setPathEffect(new android.graphics.DashPathEffect(new float[]{dp(2f), dp(2.2f)}, 0));
            c.drawCircle(cx, cy, rad, p);
            p.setPathEffect(null);
            p.setStyle(Paint.Style.FILL);
        }

        @Override protected void onDraw(Canvas c) {
            drawParts(c);
            if (th == null) return;
            if (prevKey != null) {
                float w = Math.max(prevKey.kw * 1.18f, dp(44)), hh = Math.min(prevKey.kh * 1.25f, dp(64));
                float cx = kx + prevKey.kw / 2f;
                float left = Math.max(dp(2), Math.min(getWidth() - dp(2) - w, cx - w / 2f));
                float top = Math.max(0, ky - hh - dp(4));
                rr.set(left, top, left + w, top + hh);
                p.setColor(0x40000000);
                c.drawRoundRect(rr.left, rr.top + dp(2), rr.right, rr.bottom + dp(2), dp(14), dp(14), p);
                p.setColor(bubble());
                c.drawRoundRect(rr, dp(14), dp(14), p);
                int fg = th.dark ? 0xFFFFFFFF : 0xFF111111;
                if (isCombiningMark(prevKey.label)) drawGuide(c, rr.centerX(), rr.centerY(), Math.min(w, hh) * 0.22f, fg);
                t.setColor(fg);
                t.setTextSize(hh * 0.52f);
                c.drawText(prevKey.label, rr.centerX(), rr.centerY() - (t.descent() + t.ascent()) / 2f, t);
            }
            if (moreKey != null && !more.isEmpty()) {
                float w = mCell * mCols;
                float totalH = mH * mRows;
                rr.set(mLeft - dp(4), mTop - dp(4), mLeft + w + dp(4), mTop + totalH + dp(4));
                p.setColor(0x55000000);
                c.drawRoundRect(rr.left, rr.top + dp(3), rr.right, rr.bottom + dp(3), dp(16), dp(16), p);
                p.setColor(bubble());
                c.drawRoundRect(rr, dp(16), dp(16), p);
                for (int i = 0; i < more.size(); i++) {
                    int col = i % mCols;
                    int row = i / mCols;
                    float l = mLeft + col * mCell;
                    float tp = mTop + row * mH;
                    int fg;
                    if (i == sel) {
                        p.setColor(th.accent | 0xFF000000);
                        c.drawRoundRect(l + dp(2), tp + dp(2), l + mCell - dp(2), tp + mH - dp(2), dp(12), dp(12), p);
                        fg = th.accentText | 0xFF000000;
                    } else fg = th.dark ? 0xFFFFFFFF : 0xFF111111;
                    String s = more.get(i);
                    float cx = l + mCell / 2f, cy = tp + mH / 2f;
                    if (NxLayout.EMOJI_MARK.equals(s)) {
                        Drawable ed = Ui.tinted(getContext(), "km_nx_emoji", fg);
                        if (ed != null) {
                            int es = Math.round(Math.min(mCell, mH) * 0.52f);
                            ed.setBounds(Math.round(cx - es / 2f), Math.round(cy - es / 2f), Math.round(cx + es / 2f), Math.round(cy + es / 2f));
                            ed.draw(c);
                            continue;
                        }
                    }
                    if (isCombiningMark(s)) drawGuide(c, cx, cy, Math.min(mCell, mH) * 0.22f, fg);
                    t.setColor(fg);
                    float sz = s.length() > 3 ? Math.min(mH * 0.30f, dp(14)) : Math.min(mH * 0.46f, dp(22));
                    t.setTextSize(sz);
                    c.drawText(s, cx, cy - (t.descent() + t.ascent()) / 2f, t);
                }
            }
        }
    }
}
