package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Theme gallery with a real preview of each keyboard skin. */
public class ThemePicker extends Activity {
    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("پوسته‌ها");
        build();
    }

    private void build() {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        String cur = sp.getString("theme", "8");
        String[] names = getResources().getStringArray(Ui.res(this, "theme", "array"));
        String[] vals = getResources().getStringArray(Ui.res(this, "themeval", "array"));
        int variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);

        LinearLayout root = Ios.page(this, Lang.t("پوسته‌ها"), true);
        TextView intro = Ui.text(this, Lang.t("روی هر پوسته بزن تا روی کیبورد اعمال بشه."), 13.5f, variant, false);
        intro.setPadding(dp(10), dp(4), dp(10), dp(4));
        root.addView(intro);
        // like the reference design: photo background first, then the galleries
        LinearLayout bgc = Ios.section(root, null, null);
        Ios.row(bgc, "km_s_image", Ios.PINK, Lang.t("عکس پس‌زمینه از گالری"), Lang.t("هر عکسی رو پشت کلیدها بذار؛ با همه‌ی پوسته‌ها کار می‌کنه."), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new android.content.Intent(ThemePicker.this, BgStudio.class));
            }
        });

        // 3.11: grouped like a gallery – the new drawn skins first, then modern, cute and the classics
        int[][] groups = {{59, 70}, {41, 58}, {15, 34}, {35, 40}, {1, 14}};
        String[] titles = {"🎨 رنگی و شکل‌های جدید", "✨ پوسته‌های ویژه", "مدرن", "کیوت و پاستلی", "کلاسیک"};
        for (int gi = 0; gi < groups.length; gi++) {
            java.util.List<Integer> idx = new java.util.ArrayList<Integer>();
            for (int i = 0; i < vals.length; i++) {
                int v;
                try {
                    v = Integer.parseInt(vals[i]);
                } catch (Throwable t) {
                    continue;
                }
                if (v >= groups[gi][0] && v <= groups[gi][1]) idx.add(i);
            }
            if (idx.isEmpty()) continue;
            sectionTitle(root, Lang.t(titles[gi]));
            LinearLayout row = null;
            final int cols = gi <= 2 ? 1 : 2; // big single cards for the new, special and modern skins
            for (int n = 0; n < idx.size(); n++) {
                if (n % cols == 0) {
                    row = new LinearLayout(this);
                    root.addView(row);
                }
                int i = idx.get(n);
                row.addView(card(sp, names[i], vals[i], vals[i].equals(cur), cols == 1), cardLp());
            }
            if (cols == 2 && idx.size() % 2 == 1) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        }
    }

    private LinearLayout.LayoutParams cardLp() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(5), dp(5), dp(5), dp(5));
        return lp;
    }

    private void sectionTitle(LinearLayout root, String t) {
        LinearLayout hl = new LinearLayout(this);
        hl.setGravity(Gravity.CENTER_VERTICAL);
        hl.setPadding(dp(8), dp(18), dp(8), dp(6));
        View bar = new View(this);
        GradientDrawable bd = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0xFFB4A6FF, Ios.accent(this)});
        bd.setCornerRadius(dp(2));
        bar.setBackground(bd);
        hl.addView(bar, new LinearLayout.LayoutParams(dp(4), dp(18)));
        TextView h = Ui.text(this, t, 15, Ios.fg(this), true);
        h.setPadding(dp(9), 0, 0, 0);
        hl.addView(h);
        root.addView(hl);
    }

    private View card(final SharedPreferences sp, String name, final String v, boolean sel, boolean big) {
        int surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        int onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        int variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        int primary = Ui.color(this, "km_primary", Ui.LAPIS);
        boolean needs12 = (v.equals("21") || v.equals("22")) && Build.VERSION.SDK_INT < 31;
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(8), dp(8), dp(8), dp(10));
        card.setTag("theme_card_" + v);
        android.graphics.drawable.Drawable cb;
        if (Glass.on(this)) {
            GradientDrawable g = (GradientDrawable) Glass.card(this, dp(22));
            if (sel) g.setStroke(dp(2.5f), primary);
            cb = g;
        } else {
            GradientDrawable g = new GradientDrawable();
            g.setColor(surface);
            g.setCornerRadius(dp(22));
            if (sel) g.setStroke(dp(3), primary);
            cb = g;
        }
        card.setBackground(Ui.ripple(cb, Ui.alpha(primary, 0x33)));

        // name on top, «active» badge beside it
        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(4), 0, dp(2), dp(6));
        String label = name.replace("✨ ", "").replace("🎨 ", "").replace(" (جدید)", "");
        TextView t = Ui.text(this, label, 13.5f, onSurface, true);
        t.setSingleLine(true);
        t.setEllipsize(android.text.TextUtils.TruncateAt.END);
        head.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        if (sel) {
            TextView b = Ui.text(this, Lang.t("فعال ✓"), 11.5f, 0xFFFFFFFF, true);
            b.setPadding(dp(8), dp(2), dp(8), dp(2));
            b.setBackground(Ui.round(primary, dp(10)));
            head.addView(b);
        }
        card.addView(head);

        View mock = mock(this, v);
        if (mock == null) {
            ImageView prev = new ImageView(this);
            int pr = Ui.res(this, "km_tp_" + v, "drawable");
            if (pr != 0) prev.setImageResource(pr);
            prev.setScaleType(ImageView.ScaleType.CENTER_CROP);
            prev.setClipToOutline(true);
            prev.setBackground(Ui.round(0xFF2B2F3A, dp(14)));
            mock = prev;
        }
        card.addView(mock, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(big ? 150 : 112)));
        if (needs12) {
            card.addView(Ui.text(this, Lang.t("نیاز به اندروید ۱۲ به بالا"), 11.5f, variant, false));
            card.setAlpha(0.55f);
        }
        final boolean disabled = needs12;
        card.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View view) {
                if (disabled) return;
                sp.edit().putString("theme", v).apply();
                build();
            }
        });
        return card;
    }

    /** Drawn preview: the theme background and keys, four rows like the real keyboard. */
    static View mock(android.app.Activity a, String v) {
        int th;
        try {
            th = Integer.parseInt(v);
        } catch (Throwable t) {
            return null;
        }
        android.graphics.drawable.Drawable bgD = null;
        int tx;
        Object key, func, enter, space;
        if (Skins.isSkin(th)) {
            Skins.S s = Skins.get(th);
            int bgr = Ui.res(a, "km_sk_" + s.id + "_bg", "drawable");
            if (bgr != 0) bgD = a.getResources().getDrawable(bgr);
            tx = a.getResources().getColor(Ui.res(a, "km_sk_" + s.id + "_text", "color"));
            key = s.key; func = s.func; enter = s.enter; space = s.space;
        } else {
            String n = ModernThemes.stem(th);
            if (n == null) return null;
            int bg = Ui.res(a, "km_" + n + "_bg", "color"), txr = Ui.res(a, "km_" + n + "_text", "color");
            int k = Ui.res(a, "km_" + n + "_key", "drawable"), f = Ui.res(a, "km_" + n + "_func", "drawable");
            if (bg == 0 || k == 0) return null;
            bgD = Ui.round(a.getResources().getColor(bg), Ui.dp(a, 14));
            tx = txr == 0 ? 0xFF222222 : a.getResources().getColor(txr);
            key = k; func = f != 0 ? f : k; enter = func; space = key;
        }
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(Ui.dp(a, 3), Ui.dp(a, 5), Ui.dp(a, 3), Ui.dp(a, 4));
        box.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
        if (bgD != null) box.setBackground(bgD);
        box.setClipToOutline(true);
        box.setOutlineProvider(new android.view.ViewOutlineProvider() {
            @Override public void getOutline(View view, android.graphics.Outline o) {
                o.setRoundRect(0, 0, view.getWidth(), view.getHeight(), Ui.dp(view.getContext(), 14));
            }
        });
        String[][] rows = {{"ض", "ص", "ث", "ق", "ف", "غ", "ع"}, {"ش", "س", "ی", "ب", "ل", "ا", "ت"}, {"⇧", "ظ", "ط", "ز", "ر", "ذ", "⌫"}, {"؟۱۲", "", "⏎"}};
        for (int r = 0; r < 4; r++) {
            LinearLayout row = new LinearLayout(a);
            for (int k = 0; k < rows[r].length; k++) {
                TextView t = new TextView(a);
                boolean fn = (r == 2 && (k == 0 || k == 6)) || (r == 3 && k == 0);
                Object spec = r == 3 && k == 2 ? enter : r == 3 && k == 1 ? space : fn ? func : key;
                if (spec instanceof Skins.K) t.setBackground(Skins.drawable(a, (Skins.K) spec));
                else t.setBackgroundResource((Integer) spec);
                t.setText(rows[r][k]);
                t.setGravity(Gravity.CENTER);
                t.setTextSize(11);
                t.setIncludeFontPadding(false);
                int col = tx;
                if (spec instanceof Skins.K) {
                    Skins.K kk = (Skins.K) spec;
                    int face = Ui.mix(kk.top | 0xFF000000, kk.bottom | 0xFF000000, 50);
                    col = Contrast.ensure(Contrast.ensure(tx, kk.top | 0xFF000000, 4.6), face, 4.6);
                }
                if (fn || spec instanceof Skins.K) {
                    // the function key drawable of a classic theme may be another colour than the letter keys
                    try {
                        android.graphics.drawable.Drawable dd = spec instanceof Skins.K ? Skins.drawable(a, (Skins.K) spec) : a.getResources().getDrawable((Integer) spec);
                        android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(64, 48, android.graphics.Bitmap.Config.ARGB_8888);
                        dd.setBounds(0, 0, 64, 48);
                        dd.draw(new android.graphics.Canvas(bm));
                        int[][] pts = {{32, 24}, {14, 24}, {50, 24}, {32, 14}, {32, 34}, {20, 16}, {44, 32}};
                        for (int[] pt : pts) {
                            int face = bm.getPixel(pt[0], pt[1]);
                            if ((face >>> 24) > 0x60) col = Contrast.ensure(col, face | 0xFF000000, fn ? 7 : 4.6);
                        }
                        bm.recycle();
                    } catch (Throwable ignored) {
                    }
                }
                t.setTextColor(col);
                if (fn) t.setTypeface(android.graphics.Typeface.DEFAULT_BOLD);
                float w = r == 3 ? (k == 1 ? 4.6f : 1.4f) : 1f;
                row.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, w));
            }
            box.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        }
        return box;
    }
}
