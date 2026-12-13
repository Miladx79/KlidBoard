package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Pick the smart bar icon pack, each shown on a dark and a light bar. */
public class IconPackPicker extends Activity {
    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(this);
        String cur = IconPack.pack(this);
        int surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        int onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        int variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        int primary = Ui.color(this, "km_primary", Ui.LAPIS);
        LinearLayout root = Ios.page(this, Lang.t("پک و رنگ آیکون‌ها"), true);
        colors(root, sp);
        TextView st = Ui.text(this, Lang.t("سبک آیکون‌ها"), 16, onSurface, true);
        st.setPadding(dp(8), dp(20), dp(8), dp(6));
        root.addView(st);
        String[] sample = {"emoji", "toolboxl", "sellall", "quick", "copy", "paste", "cp"};
        for (int p = 0; p < IconPack.PACKS.length; p++) {
            final String pack = IconPack.PACKS[p];
            boolean sel = pack.equals(cur);
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(14), dp(12), dp(14), dp(14));
            GradientDrawable g = new GradientDrawable();
            g.setColor(Ios.card(this));
            g.setCornerRadius(dp(28));
            if (sel) g.setStroke(dp(2.5f), Ios.accent(this));
            card.setBackground(Ui.ripple(g, Ui.alpha(primary, 0x33)));
            LinearLayout head = new LinearLayout(this);
            head.setGravity(Gravity.CENTER_VERTICAL);
            head.addView(Ui.text(this, IconPack.NAMES[p], 16, onSurface, true), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (sel) {
                ImageView ck = new ImageView(this);
                ck.setImageDrawable(Ui.tinted(this, "km_ic_check", primary));
                head.addView(ck, new LinearLayout.LayoutParams(dp(24), dp(24)));
            }
            card.addView(head);
            if ("k".equals(pack)) {
                TextView t = Ui.text(this, "آیکون‌های اصلی خود پوسته", 13, variant, false);
                t.setPadding(0, dp(6), 0, 0);
                card.addView(t);
            } else {
                card.addView(strip(pack, sample, true));
                card.addView(strip(pack, sample, false));
            }
            card.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString(IconPack.PREF, pack).apply();
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dp(5), 0, dp(5));
            root.addView(card, lp);
        }
    }

    static final String[] COLOR_KEYS = {"auto", "kb", "rainbow", "#FF2E4AA8", "#FF14A39A", "#FFF0A43A", "#FF7C4DFF", "#FFE5487F", "#FFE5484D",
            "#FF00B686", "#FFFF6D3A", "#FF0EA5E9", "#FF64748B", "#FFFFFFFF", "#FF1B1D24"};

    /** 3.12: the colour of the icons – the pack's own, the keyboard's, rainbow, a swatch or any colour from the wheel. */
    private void colors(LinearLayout root, final SharedPreferences sp) {
        LinearLayout card = Ios.section(root, Lang.t("رنگ آیکون‌ها"), null);
        final String cur = IconPack.colorPref(this);
        String[][] named = {{"auto", "پیش‌فرض پک"}, {"kb", "هم‌رنگ کیبورد"}, {"rainbow", "رنگارنگ"}};
        LinearLayout chips = new LinearLayout(this);
        chips.setPadding(dp(14), dp(4), dp(14), dp(6));
        for (final String[] n : named) {
            boolean sel = n[0].equals(cur);
            TextView t = Ui.text(this, Lang.t(n[1]), 12.5f, sel ? Ui.color(this, "km_on_primary_container", 0xFF0E1C57) : Ios.fg(this), sel);
            t.setGravity(Gravity.CENTER);
            t.setSingleLine(true);
            t.setPadding(dp(4), 0, dp(4), 0);
            t.setTag("ipc_" + n[0]);
            t.setBackground(Ui.ripple(Ui.round(sel ? Ui.color(this, "km_primary_container", 0xFFDCE2FF) : Ui.color(this, "km_surface_variant", 0xFFE3E7F2), dp(18)), Ui.alpha(Ios.accent(this), 0x33)));
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString(IconPack.COLOR, n[0]).apply();
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(38), 1f);
            lp.setMargins(dp(3), 0, dp(3), 0);
            chips.addView(t, lp);
        }
        card.addView(chips);
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        LinearLayout sw = new LinearLayout(this);
        sw.setPadding(dp(14), dp(6), dp(14), dp(10));
        sw.setGravity(Gravity.CENTER_VERTICAL);
        for (int i = 3; i < COLOR_KEYS.length; i++) {
            final String k = COLOR_KEYS[i];
            int col = (int) Long.parseLong(k.substring(1), 16);
            sw.addView(swatch(col, k.equalsIgnoreCase(cur), new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putString(IconPack.COLOR, k).apply();
                    build();
                }
            }));
        }
        // any colour from the wheel
        boolean custom = cur.startsWith("#") && !java.util.Arrays.asList(COLOR_KEYS).contains(cur);
        int curCol = 0xFF7C4DFF;
        try {
            if (cur.startsWith("#")) curCol = (int) Long.parseLong(cur.substring(1), 16);
        } catch (Throwable ignored) {
        }
        final int start = curCol;
        View wheel = swatch(custom ? curCol : 0, custom, new View.OnClickListener() {
            @Override public void onClick(View v) {
                ColorWheel.pick(IconPackPicker.this, start, new ColorWheel.OnColor() {
                    @Override public void onColor(int c) {
                        sp.edit().putString(IconPack.COLOR, String.format("#%08X", c | 0xFF000000)).apply();
                        build();
                    }
                });
            }
        });
        wheel.setTag("ipc_wheel");
        sw.addView(wheel);
        hs.addView(sw);
        card.addView(hs);
    }

    private View swatch(int col, boolean sel, View.OnClickListener l) {
        android.widget.FrameLayout f = new android.widget.FrameLayout(this);
        GradientDrawable g;
        if (col == 0) {
            g = new GradientDrawable(GradientDrawable.Orientation.TL_BR, new int[]{0xFFFF5F6D, 0xFFFFC371, 0xFF47E891, 0xFF4FACFE, 0xFFB06AB3});
            g.setShape(GradientDrawable.OVAL);
        } else {
            g = new GradientDrawable();
            g.setShape(GradientDrawable.OVAL);
            g.setColor(col);
            g.setStroke(Math.max(1, dp(1)), Ui.alpha(Ios.fg(this), 0x22));
        }
        f.setBackground(g);
        if (sel) {
            ImageView ck = new ImageView(this);
            ck.setImageDrawable(Ui.tinted(this, "km_ic_check", Contrast.ratio(0xFFFFFFFF, col == 0 ? 0xFF4FACFE : col) >= 2.2 ? 0xFFFFFFFF : 0xFF1B1D24));
            f.addView(ck, Ios.center(dp(22), dp(22)));
        } else if (col == 0) {
            TextView plus = Ui.text(this, "+", 20, 0xFFFFFFFF, true);
            plus.setGravity(Gravity.CENTER);
            f.addView(plus, Ios.center(dp(40), dp(40)));
        }
        f.setOnClickListener(l);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(40), dp(40));
        lp.setMargins(dp(4), 0, dp(4), 0);
        f.setLayoutParams(lp);
        return f;
    }

    private View strip(String pack, String[] keys, boolean dark) {
        LinearLayout s = new LinearLayout(this);
        s.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        s.setGravity(Gravity.CENTER);
        s.setBackground(Ui.round(dark ? 0xFF1F2330 : 0xFFEDEFF5, dp(16)));
        for (String k : keys) {
            Drawable d = IconPack.icon(this, pack, k, dark ? 0xFFE9ECF5 : 0xFF3A3F4E, BarOrder.index(k));
            ImageView iv = new ImageView(this);
            iv.setImageDrawable(d);
            iv.setPadding(dp(5), dp(5), dp(5), dp(5));
            s.addView(iv, new LinearLayout.LayoutParams(0, dp(42), 1f));
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        lp.topMargin = dp(8);
        s.setLayoutParams(lp);
        return s;
    }
}
