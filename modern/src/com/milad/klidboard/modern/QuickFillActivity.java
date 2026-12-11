package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.List;

/** Manage "My info": category grid → items of a category (add / edit / delete). */
public class QuickFillActivity extends Activity {
    private int surface, onSurface, variant, primary, bg;
    private boolean dark;
    private QuickFill.Cat current;

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        dark = Ui.night(this);
        surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        primary = Ui.color(this, "km_primary", Ui.LAPIS);
        bg = Ui.color(this, "km_background", 0xFFF6F7FB);
        String cat = getIntent().getStringExtra("cat");
        if (cat != null) showCat(QuickFill.cat(cat));
        else showGrid();
    }

    @Override
    public void onBackPressed() {
        if (current != null && getIntent().getStringExtra("cat") == null) showGrid();
        else super.onBackPressed();
    }

    private LinearLayout page(ScrollView[] out) {
        ScrollView sv = new ScrollView(this);
        sv.setBackgroundColor(bg);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(14), dp(6), dp(14), dp(28));
        sv.addView(root);
        out[0] = sv;
        return root;
    }

    void showGrid() {
        current = null;
        LinearLayout root = Ios.page(this, "اطلاعات سریع", true);
        root.addView(livePreview(null));
        TextView intro = Ui.text(this, "این همون منوییه که با زدن 👤 روی نوار هوشمند باز می‌شه. هر چی اینجا ذخیره کنی اونجا با یه لمس تایپ می‌شه؛ همه‌چیز رمزنگاری‌شده فقط روی گوشی خودت می‌مونه.", 13, variant, false);
        intro.setLineSpacing(dp(3), 1f);
        intro.setPadding(dp(8), dp(2), dp(8), 0);
        root.addView(intro);
        iconStyles(root);
        LinearLayout g = Ios.section(root, "دسته‌ها", null);
        for (final QuickFill.Cat c : QuickFill.ordered(this, true)) {
            int n = QuickFill.items(this, c.id).size();
            Ios.row(g, c.icon, c.color, c.label, null, n == 0 ? null : Ios.value(this, Lang.f("%s مورد", String.valueOf(n))), new View.OnClickListener() {
                @Override public void onClick(View v) {
                    showCat(c);
                }
            });
        }
        LinearLayout g2 = Ios.section(root, null, null);
        Ios.row(g2, "km_s_drag_handle", Ios.PURPLE, "چیدمان منو روی کیبورد", "جابه‌جا کن، پنهان کن", null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new android.content.Intent(QuickFillActivity.this, QfOrderActivity.class));
            }
        });
    }

    void showCat(final QuickFill.Cat c) {
        current = c;
        setTitle(c.label);
        LinearLayout root = Ios.page(this, c.label, true);
        root.addView(livePreview(c));
        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(4), dp(6), dp(4), dp(14));
        head.addView(Ui.squircleIcon(this, c.icon, c.color, 48));
        TextView ht = Ui.text(this, Lang.f("هر چندتا %s که بخوای اضافه کن و براش یه اسم بذار.", c.label), 13.5f, variant, false);
        ht.setPadding(dp(12), 0, 0, 0);
        head.addView(ht, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(head);

        final List<QuickFill.Item> items = QuickFill.items(this, c.id);
        for (int i = 0; i < items.size(); i++) {
            final int idx = i;
            final QuickFill.Item it = items.get(i);
            LinearLayout r = new LinearLayout(this);
            r.setGravity(Gravity.CENTER_VERTICAL);
            r.setPadding(dp(14), dp(10), dp(6), dp(10));
            r.setBackground(Ui.ripple(Ui.round(surface, dp(22)), Ui.alpha(primary, 0x33)));
            Brands.Brand br = Brands.forItem(this, c.id, it);
            int brRes = br == null ? 0 : br.res(this);
            View ico = brRes != 0 ? Ui.badge(this, brRes, 40) : Ui.squircleIcon(this, c.icon, c.color, 40);
            LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(dp(40), dp(40));
            ilp.setMargins(0, 0, dp(12), 0);
            r.addView(ico, ilp);
            LinearLayout texts = new LinearLayout(this);
            texts.setOrientation(LinearLayout.VERTICAL);
            texts.addView(Ui.text(this, it.label == null || it.label.length() == 0 ? c.label + " " + (i + 1) : it.label, 15, onSurface, true));
            if (br != null) {
                TextView bn = Ui.text(this, br.name(), 12, variant, false);
                texts.addView(bn);
            }
            TextView pv = Ui.text(this, QuickFill.preview(c, it), 13, variant, false);
            pv.setSingleLine(true);
            pv.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            texts.addView(pv);
            r.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            ImageView del = new ImageView(this);
            del.setImageDrawable(Ui.tinted(this, "km_ic_delete", variant));
            del.setScaleType(ImageView.ScaleType.CENTER);
            del.setBackground(Ui.ripple(Ui.round(0, dp(22)), Ui.alpha(primary, 0x33)));
            del.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Ui.show(new AlertDialog.Builder(QuickFillActivity.this).setMessage("این مورد پاک بشه؟")
                            .setPositiveButton("پاک کن", new DialogInterface.OnClickListener() {
                                @Override public void onClick(DialogInterface d, int w) {
                                    items.remove(idx);
                                    QuickFill.save(QuickFillActivity.this, c.id, items);
                                    showCat(c);
                                }
                            }).setNegativeButton("نه", null));
                }
            });
            r.addView(del, new LinearLayout.LayoutParams(dp(44), dp(44)));
            r.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    edit(c, items, idx);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dp(4), 0, dp(4));
            root.addView(r, lp);
        }

        TextView add = Ui.text(this, Lang.f("+  افزودن %s", c.label), 15.5f, Contrast.ensureText(Ui.color(this, "km_on_primary", 0xFFFFFFFF), primary), true);
        add.setGravity(Gravity.CENTER);
        add.setBackground(Ui.ripple(Ui.round(primary, dp(28)), 0x44FFFFFF));
        add.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                edit(c, items, -1);
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        lp.topMargin = dp(14);
        root.addView(add, lp);
        if (items.isEmpty() && getIntent().getStringExtra("cat") != null && getIntent().getBooleanExtra("auto", true)) {
            getIntent().putExtra("auto", false);
            edit(c, items, -1);
        }
    }

    private EditText field(String hint, String value, int type) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setText(value);
        e.setInputType(type);
        e.setTextColor(onSurface);
        e.setHintTextColor(Contrast.ensureText(variant, surface));
        e.setPadding(dp(14), dp(12), dp(14), dp(12));
        e.setBackground(Ui.round(Ui.alpha(primary, dark ? 0x26 : 0x12), dp(14)));
        return e;
    }

    void edit(final QuickFill.Cat c, final List<QuickFill.Item> items, final int idx) {
        QuickFill.Item it = idx >= 0 ? items.get(idx) : new QuickFill.Item("", "");
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        final EditText name = field("اسم (مثلاً «جیمیل کاری»، «تتر ترون»)", it.label, InputType.TYPE_CLASS_TEXT);
        int type = InputType.TYPE_CLASS_TEXT;
        if (c.secret) type |= InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD;
        else if ("email".equals(c.id)) type |= InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS;
        else if ("phone".equals(c.id)) type = InputType.TYPE_CLASS_PHONE;
        else if ("card".equals(c.id) || "postal".equals(c.id)) type = InputType.TYPE_CLASS_NUMBER;
        else if ("address".equals(c.id) || "other".equals(c.id)) type |= InputType.TYPE_TEXT_FLAG_MULTI_LINE;
        final EditText val = field(c.hint, it.value, type);
        box.addView(name);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(10);
        box.addView(val, lp);
        // 3.9.0: icon row – detected bank / network / coin, or pick one by hand
        final String[] icon = {it.icon == null ? "" : it.icon};
        final LinearLayout iconRow = new LinearLayout(this);
        iconRow.setGravity(Gravity.CENTER_VERTICAL);
        iconRow.setPadding(dp(10), dp(8), dp(10), dp(8));
        iconRow.setBackground(Ui.ripple(Ui.round(Ui.alpha(primary, dark ? 0x26 : 0x12), dp(14)), Ui.alpha(primary, 0x33)));
        iconRow.setTag("qf_icon_row");
        final Runnable refreshIcon = new Runnable() {
            @Override public void run() {
                iconRow.removeAllViews();
                QuickFill.Item probe = new QuickFill.Item(name.getText().toString(), val.getText().toString(), icon[0]);
                Brands.Brand b = Brands.forItem(QuickFillActivity.this, c.id, probe);
                int r = b == null ? 0 : b.res(QuickFillActivity.this);
                iconRow.addView(r != 0 ? Ui.badge(QuickFillActivity.this, r, 34) : Ui.squircleIcon(QuickFillActivity.this, c.icon, c.color, 34));
                String t = b == null ? Lang.t("آیکون: پیش‌فرض") : (icon[0].length() == 0 ? Lang.f("تشخیص خودکار: %s", b.name()) : b.name());
                TextView tv = Ui.text(QuickFillActivity.this, t, 13.5f, onSurface, false);
                tv.setPadding(dp(10), 0, dp(6), 0);
                iconRow.addView(tv, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                iconRow.addView(Ui.text(QuickFillActivity.this, Lang.t("تغییر"), 13.5f, primary, true));
            }
        };
        android.text.TextWatcher tw = new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void onTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void afterTextChanged(android.text.Editable e) { refreshIcon.run(); }
        };
        name.addTextChangedListener(tw);
        val.addTextChangedListener(tw);
        iconRow.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                pickIcon(c, icon[0], new Brands.Pick() {
                    @Override public void picked(String id) {
                        icon[0] = id;
                        refreshIcon.run();
                    }
                });
            }
        });
        refreshIcon.run();
        LinearLayout.LayoutParams ilp2 = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        ilp2.topMargin = dp(10);
        box.addView(iconRow, ilp2);
        Ui.show(new AlertDialog.Builder(this).setTitle(idx >= 0 ? "ویرایش" : Lang.f("افزودن %s", c.label)).setView(box)
                .setPositiveButton("ذخیره", new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        String v = val.getText().toString().trim();
                        if (v.length() == 0) return;
                        QuickFill.Item n = new QuickFill.Item(name.getText().toString().trim(), v, icon[0]);
                        if (idx >= 0) items.set(idx, n);
                        else items.add(n);
                        QuickFill.save(QuickFillActivity.this, c.id, items);
                        showCat(c);
                    }
                }).setNegativeButton("انصراف", null));
    }

    /** Grid of badges (banks / networks / coins for this category) plus «automatic» and «category icon». */
    void pickIcon(QuickFill.Cat c, String current, final Brands.Pick done) {
        ScrollView sv = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        list.setPadding(dp(12), dp(6), dp(12), dp(6));
        sv.addView(list);
        final android.app.Dialog[] dlg = new android.app.Dialog[1];
        java.util.List<String[]> cells = new java.util.ArrayList<String[]>();
        cells.add(new String[]{"", Lang.t("خودکار")});
        cells.add(new String[]{"-", Lang.t("آیکون دسته")});
        String[] kinds = Brands.kindsFor(c.id);
        String[] kindTitle = {"bank", "بانک‌ها", "net", "کارت‌ها و کیف‌پول‌ها", "coin", "ارزهای دیجیتال"};
        for (String k : kinds) {
            cells.add(new String[]{"#", ""});
            for (int t = 0; t < kindTitle.length; t += 2) if (kindTitle[t].equals(k)) cells.get(cells.size() - 1)[1] = Lang.t(kindTitle[t + 1]);
            for (Brands.Brand b : Brands.ofKind(this, k)) cells.add(new String[]{b.id(), b.name()});
        }
        LinearLayout row = null;
        int col = 0;
        for (final String[] cell : cells) {
            if ("#".equals(cell[0])) {
                TextView h = Ui.text(this, cell[1], 13, variant, true);
                h.setPadding(dp(6), dp(14), dp(6), dp(4));
                list.addView(h);
                row = null;
                continue;
            }
            if (row == null || col == 4) {
                row = new LinearLayout(this);
                list.addView(row);
                col = 0;
            }
            LinearLayout cellV = new LinearLayout(this);
            cellV.setOrientation(LinearLayout.VERTICAL);
            cellV.setGravity(Gravity.CENTER_HORIZONTAL);
            cellV.setPadding(dp(2), dp(6), dp(2), dp(6));
            boolean sel = cell[0].equals(current == null ? "" : current);
            cellV.setBackground(Ui.ripple(Ui.round(sel ? Ui.alpha(primary, 0x33) : 0, dp(14)), Ui.alpha(primary, 0x33)));
            Brands.Brand b = Brands.byId(this, cell[0]);
            int r = b == null ? 0 : b.res(this);
            if (r != 0) cellV.addView(Ui.badge(this, r, 44));
            else cellV.addView(Ui.squircleIcon(this, "".equals(cell[0]) ? "km_ic_auto_awesome" : c.icon, "".equals(cell[0]) ? Ui.SAFFRON : c.color, 44));
            TextView t = Ui.text(this, cell[1], 11, onSurface, false);
            t.setGravity(Gravity.CENTER);
            t.setMaxLines(2);
            t.setEllipsize(TextUtils.TruncateAt.END);
            cellV.addView(t, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            cellV.setTag("qf_icon:" + cell[0]);
            cellV.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    done.picked(cell[0]);
                    if (dlg[0] != null) dlg[0].dismiss();
                }
            });
            row.addView(cellV, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            col++;
        }
        if (row != null) for (; col < 4; col++) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        dlg[0] = Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("انتخاب آیکون")).setView(sv).setNegativeButton(Lang.t("انصراف"), null));
    }

    /** Row of previews for the Quick Info icon style (pref km_qi_icon_style). */
    private void iconStyles(LinearLayout root) {
        LinearLayout g = Ios.section(root, "سبک آیکون‌ها", "روی کیبورد، منوی 👤 با این سبک نشون داده می‌شه");
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        LinearLayout strip = new LinearLayout(this);
        strip.setPadding(dp(8), dp(10), dp(8), dp(10));
        hs.addView(strip);
        String cur = Ui.iconStyle(this);
        QuickFill.Cat sample = QuickFill.cat("card");
        for (int i = 0; i < Ui.ICON_STYLES.length; i++) {
            final String st = Ui.ICON_STYLES[i];
            LinearLayout cell = new LinearLayout(this);
            cell.setOrientation(LinearLayout.VERTICAL);
            cell.setGravity(Gravity.CENTER_HORIZONTAL);
            cell.setPadding(dp(10), dp(8), dp(10), dp(8));
            boolean sel = st.equals(cur);
            cell.setBackground(Ui.ripple(Ui.round(sel ? Ui.alpha(primary, 0x33) : 0, dp(16)), Ui.alpha(primary, 0x33)));
            LinearLayout pair = new LinearLayout(this);
            pair.addView(Ui.styledIcon(this, st, sample.shape, sample.icon, sample.color, 36, dark));
            View second = Ui.styledIcon(this, st, "km_shape_cookie", "km_ic_crypto", Ui.FIROUZEH, 36, dark);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(dp(36), dp(36));
            slp.leftMargin = dp(6);
            pair.addView(second, slp);
            cell.addView(pair);
            TextView t = Ui.text(this, Lang.t(Ui.ICON_STYLE_NAMES[i]), 12, sel ? primary : onSurface, sel);
            t.setPadding(0, dp(6), 0, 0);
            cell.addView(t);
            cell.setTag("qf_style:" + st);
            cell.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    android.preference.PreferenceManager.getDefaultSharedPreferences(QuickFillActivity.this).edit().putString("km_qi_icon_style", st).apply();
                    showGrid();
                }
            });
            strip.addView(cell);
        }
        g.addView(hs);
    }

    /**
     * Live mock of the keyboard's 👤 menu: the smart bar with the person button lit, then the category
     * chips as they appear over the keys. The category being edited glows so it is clear where it shows up.
     */
    private View livePreview(QuickFill.Cat active) {
        LinearLayout kb = new LinearLayout(this);
        kb.setOrientation(LinearLayout.VERTICAL);
        kb.setPadding(dp(10), dp(8), dp(10), dp(12));
        kb.setBackground(Ui.round(0xFF22252E, dp(22)));

        LinearLayout bar = new LinearLayout(this);
        bar.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        String[] icons = {"km_ip_f_emoji", "km_ip_f_toolboxl", "km_ip_f_quick", "km_ip_f_cp"};
        for (int i = 0; i < icons.length; i++) {
            ImageView iv = new ImageView(this);
            boolean me = i == 2;
            iv.setImageDrawable(Ui.tinted(this, Ui.res(this, icons[i], "drawable") != 0 ? icons[i] : "km_ip_f_quick", me ? Contrast.ensureIcon(Ui.color(this, "km_on_primary", 0xFFFFFFFF), primary) : 0x99FFFFFF));
            iv.setPadding(dp(7), dp(7), dp(7), dp(7));
            if (me) iv.setBackground(Ui.round(primary, dp(15)));
            LinearLayout.LayoutParams l = new LinearLayout.LayoutParams(dp(32), dp(32));
            l.setMargins(dp(3), 0, dp(3), 0);
            bar.addView(iv, l);
        }
        TextView words = Ui.text(this, "سلام   ممنون", 12, 0x80FFFFFF, false);
        words.setGravity(Gravity.CENTER);
        bar.addView(words, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        kb.addView(bar);

        List<QuickFill.Cat> cats = QuickFill.ordered(this, false);
        LinearLayout row = null;
        for (int i = 0; i < cats.size(); i++) {
            if (i % 3 == 0) {
                row = new LinearLayout(this);
                LinearLayout.LayoutParams rl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                rl.topMargin = dp(6);
                kb.addView(row, rl);
            }
            QuickFill.Cat c = cats.get(i);
            boolean on = active != null && active.id.equals(c.id);
            boolean empty = QuickFill.items(this, c.id).isEmpty();
            LinearLayout chip = new LinearLayout(this);
            chip.setGravity(Gravity.CENTER_VERTICAL);
            chip.setPadding(dp(8), dp(7), dp(8), dp(7));
            android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable();
            g.setColor(on ? Ui.alpha(c.color, 0x55) : 0xFF30343F);
            g.setCornerRadius(dp(14));
            if (on) g.setStroke(dp(2), c.color);
            chip.setBackground(g);
            ImageView ic = new ImageView(this);
            int chipBg = on ? Contrast.over(Ui.alpha(c.color, 0x55), 0xFF22252E) : 0xFF30343F;
            ic.setImageDrawable(Ui.tinted(this, c.icon, on ? 0xFFFFFFFF : Contrast.ensureIcon(c.color, chipBg)));
            chip.addView(ic, new LinearLayout.LayoutParams(dp(16), dp(16)));
            TextView t = Ui.text(this, c.label, 11.5f, Contrast.ensureText(on ? 0xFFFFFFFF : (empty ? 0x99FFFFFF : 0xE6FFFFFF), chipBg), on);
            t.setSingleLine(true);
            t.setEllipsize(TextUtils.TruncateAt.END);
            t.setPadding(dp(5), 0, 0, 0);
            chip.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            LinearLayout.LayoutParams cl = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            cl.setMargins(dp(3), 0, dp(3), 0);
            row.addView(chip, cl);
        }
        if (row != null) for (int k = cats.size() % 3; k != 0 && k < 3; k++) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));

        LinearLayout wrap = new LinearLayout(this);
        wrap.setOrientation(LinearLayout.VERTICAL);
        wrap.setPadding(dp(4), dp(6), dp(4), dp(4));
        TextView cap = Ui.text(this, active == null ? "پیش‌نمایش زنده روی کیبورد" : Lang.f("«%s» روی کیبورد اینجاست", active.label), 12.5f, Ios.accent(this), true);
        cap.setPadding(dp(8), 0, dp(8), dp(6));
        wrap.addView(cap);
        wrap.addView(kb);
        return wrap;
    }
}
