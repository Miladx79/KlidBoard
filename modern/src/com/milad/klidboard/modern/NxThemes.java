package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.21 – the theme gallery of «کلیدبورد نو»: a tab strip of groups at the top (popular, modern, classic, business,
 * girly, cute, pastel, gradient, nature, seasons, Persian, gaming, dark, light, minimal, my own) and a two-column
 * grid of live previews. One tap applies the theme (and, if wanted, the key shape it was designed with).
 */
public class NxThemes extends Activity {
    private SharedPreferences sp;
    private LinearLayout col, grid, tabs;
    private HorizontalScrollView tabScroll;
    private String cat;
    private NxKeyboardView hero;
    static NxThemes sLast; // CI

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sLast = this;
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        cat = getIntent() != null && getIntent().getStringExtra("cat") != null ? getIntent().getStringExtra("cat") : "popular";
        build();
    }

    int dp(float v) {
        return Ui.dp(this, v);
    }

    private void build() {
        col = Ios.page(this, Lang.t("گالری تم‌ها"), true, "km_s_palette", Ios.PINK);
        // the group strip sits above the scrolling grid, so it never scrolls away
        View sv = (View) col.getParent();
        LinearLayout outer = (LinearLayout) sv.getParent();
        tabScroll = new HorizontalScrollView(this);
        tabScroll.setHorizontalScrollBarEnabled(false);
        tabScroll.setTag("nx_tabs");
        tabs = new LinearLayout(this);
        tabs.setPadding(dp(12), dp(4), dp(12), dp(10));
        tabScroll.addView(tabs);
        outer.addView(tabScroll, outer.indexOfChild(sv), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // live preview of the current look
        FrameLayout heroBox = new FrameLayout(this);
        hero = new NxKeyboardView(this);
        hero.setPreviewOnly(true, 40);
        hero.setPage(NxLayout.build(this, "fa", null));
        hero.setSpaceLabel("فارسی");
        heroBox.addView(hero, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        GradientDrawable clip = new GradientDrawable();
        clip.setCornerRadius(dp(20));
        clip.setColor(0xFF000000);
        heroBox.setBackground(clip);
        heroBox.setClipToOutline(true);
        LinearLayout.LayoutParams hl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        hl.setMargins(dp(2), dp(4), dp(2), dp(10));
        col.addView(heroBox, hl);

        LinearLayout opt = Ios.section(col, null, null);
        Ios.row(opt, "km_s_format_paint", Ios.TEAL, Lang.t("شکل دکمه‌ی خود تم هم بیاد"),
                Lang.t("هر تم با یه شکل دکمه طراحی شده؛ خاموشش کنی شکل فعلی‌ت می‌مونه."),
                Ios.toggle(this, sp.getBoolean("nx_theme_style", true), new CompoundButton.OnCheckedChangeListener() {
                    @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                        sp.edit().putBoolean("nx_theme_style", on).apply();
                        fillGrid();
                    }
                }), null);

        grid = new LinearLayout(this);
        grid.setOrientation(LinearLayout.VERTICAL);
        grid.setTag("nx_grid");
        col.addView(grid, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        fillTabs();
        fillGrid();
    }

    private void fillTabs() {
        tabs.removeAllViews();
        int acc = Ios.accent(this);
        View sel = null;
        for (final String[] c : NxLook.CATS) {
            boolean on = c[0].equals(cat);
            int n = c[0].equals("popular") || c[0].equals("mine") ? 0 : NxLook.inCat(this, c[0]).size();
            String label = (Lang.en() ? c[2] : c[1]) + (n > 0 ? "  " + Lang.digits(String.valueOf(n)) : "");
            TextView t = Ui.text(this, label, 14, on ? 0xFFFFFFFF : Ios.fg(this), true);
            t.setPadding(dp(16), dp(9), dp(16), dp(9));
            t.setTag("nx_cat:" + c[0]);
            t.setBackground(Ui.ripple(Ui.round(on ? acc : Ios.card(this), dp(20)), Ui.alpha(acc, 0x33)));
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    cat = c[0];
                    fillTabs();
                    fillGrid();
                    ((ScrollView) col.getParent()).smoothScrollTo(0, 0);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(dp(4), 0, dp(4), 0);
            tabs.addView(t, lp);
            if (on) sel = t;
        }
        if (Ios.rtl(this)) Ios.mirror(tabs);
        final View s = sel;
        if (s != null) tabScroll.post(new Runnable() {
            @Override public void run() {
                tabScroll.smoothScrollTo(Math.max(0, s.getLeft() - (tabScroll.getWidth() - s.getWidth()) / 2), 0);
            }
        });
    }

    private void fillGrid() {
        grid.removeAllViews();
        hero.reload();
        hero.setPreviewOnly(true, 40);
        hero.setPage(NxLayout.build(this, "fa", null));
        List<NxLook.Theme> list = new ArrayList<NxLook.Theme>(NxLook.inCat(this, cat));
        if (cat.equals("popular")) list.add(0, NxLook.theme(this, "auto"));
        String cur = sp.getString("nx_theme", "midnight");
        boolean useStyle = sp.getBoolean("nx_theme_style", true);
        LinearLayout row = null;
        for (int i = 0; i < list.size(); i++) {
            if (i % 2 == 0) {
                row = new LinearLayout(this);
                if (Ios.rtl(this)) row.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);
                grid.addView(row, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            NxLook.Theme t = list.get(i);
            String id = cat.equals("popular") && i == 0 ? "auto" : t.id;
            NxLook.Style st = useStyle && t.style != null && !t.style.isEmpty() ? NxLook.style(t.style) : NxLook.style(this);
            String title = id.equals("auto") ? Lang.t("خودکار (روز/شب)") : t.title();
            row.addView(card(t, st, title, id.equals(cur), id), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        if (row != null && row.getChildCount() == 1) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        if (cat.equals("mine")) {
            LinearLayout g = Ios.section(col == null ? grid : grid, null, null);
            Ios.row(g, "km_s_palette", Ios.PINK, Lang.t("ساختن تم خودم"), Lang.t("رنگ زمینه، دکمه‌ها، حروف و عکس دلخواه از گالری"), null,
                    new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            startActivity(new Intent(NxThemes.this, NxActivity.class).putExtra("scroll", "custom"));
                        }
                    });
        }
    }

    private View card(final NxLook.Theme t, final NxLook.Style s, String title, boolean selected, final String id) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER_HORIZONTAL);
        card.setTag(selected ? "nx_sel" : "nx_theme:" + id);
        card.setContentDescription("nx_theme:" + id);
        card.setPadding(dp(5), dp(5), dp(5), dp(8));
        int acc = Ios.accent(this);
        GradientDrawable bg = new GradientDrawable();
        bg.setCornerRadius(dp(20));
        bg.setColor(selected ? Ui.alpha(acc, 0x1E) : 0x00000000);
        if (selected) bg.setStroke(dp(2), acc);
        card.setBackground(bg);
        FrameLayout box = new FrameLayout(this);
        GradientDrawable clip = new GradientDrawable();
        clip.setCornerRadius(dp(16));
        clip.setColor(0xFF000000);
        box.setBackground(clip);
        box.setClipToOutline(true);
        box.setElevation(dp(2));
        NxKeyboardView v = new NxKeyboardView(this);
        v.setPreviewOnly(true, 26);
        v.setLook(t, s);
        v.setPage(miniPage());
        box.addView(v, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        card.addView(box, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        TextView tv = Ui.text(this, (selected ? "✓ " : "") + title, 13, selected ? acc : Ios.fg(this), true);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(0, dp(7), 0, 0);
        tv.setSingleLine(true);
        tv.setEllipsize(android.text.TextUtils.TruncateAt.END);
        card.addView(tv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        card.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View x) {
                pick(t, id);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(3), dp(3), dp(3), dp(6));
        card.setLayoutParams(lp);
        return card;
    }

    void pick(NxLook.Theme t, String id) {
        SharedPreferences.Editor e = sp.edit().putString("nx_theme", id);
        if (sp.getBoolean("nx_theme_style", true) && t.style != null && !t.style.isEmpty()) e.putString("nx_style", t.style);
        e.apply();
        try {
            if (NxIme.sInst != null) NxIme.sInst.applyLook();
        } catch (Throwable ignored) {
        }
        fillGrid();
    }

    /** A small Persian page for the cards. */
    private NxLayout.Page miniPage() {
        NxLayout.Page p = new NxLayout.Page("mini");
        boolean en = Lang.en();
        p.rtl = !en;
        p.rows.add(NxLayout.row(en ? "q w e r t y u" : "ج ح خ ه ع غ ف"));
        List<NxLayout.Key> r2 = NxLayout.row(en ? "a s d f g h" : "ل ب ی س ش");
        p.rows.add(r2);
        p.centered.add(1);
        List<NxLayout.Key> r3 = new ArrayList<NxLayout.Key>();
        r3.add(NxLayout.sp(en ? "?123" : "؟۱۲۳", NxLayout.SYM, 1.6f));
        r3.add(NxLayout.sp(en ? "English" : "فارسی", NxLayout.SPACE, 3.6f));
        r3.add(NxLayout.sp("↵", NxLayout.ENTER, 1.6f));
        p.rows.add(r3);
        return p;
    }

    @Override protected void onResume() {
        super.onResume();
        if (grid != null && cat.equals("mine")) fillGrid();
    }
}
