package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.ArrayList;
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
        CustomIcons.cleanup(this);
        surface = Ui.color(this, "km_surface", 0xFFFFFFFF);
        onSurface = Ui.color(this, "km_on_surface", 0xFF171A26);
        variant = Ui.color(this, "km_on_surface_variant", 0xFF5B6072);
        primary = Ui.color(this, "km_primary", Ui.LAPIS);
        bg = Ui.color(this, "km_background", 0xFFF6F7FB);
        String cat = getIntent().getStringExtra("cat");
        editMode = getIntent().getBooleanExtra("edit", false);
        if (cat != null) {
            current = QuickFill.cat(cat);
            showCat(current);
        }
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

    private boolean editMode;

    void showCat(final QuickFill.Cat c) {
        // 3.17: the two-step codes category is the full authenticator page
        if (c != null && AuthStore.CAT.equals(c.id)) {
            startActivity(new Intent(this, AuthActivity.class));
            if (getIntent().getStringExtra("cat") != null) finish();
            return;
        }
        if (current != c) editMode = false;
        current = c;
        setTitle(c.label);
        final List<QuickFill.Item> items = QuickFill.items(this, c.id);
        LinearLayout root = Ios.page(this, editMode ? Lang.t("ویرایش و چیدمان") : c.label, true);
        LinearLayout outer = (LinearLayout) root.getParent().getParent();
        LinearLayout bar = (LinearLayout) outer.getChildAt(0);
        // 3.11: edit mode button in the header (reorder, pin, delete)
        if (!items.isEmpty()) {
            TextView eb = Ui.text(this, Lang.t(editMode ? "تمام" : "ویرایش"), 14, editMode ? Contrast.ensureText(0xFFFFFFFF, primary) : primary, true);
            eb.setGravity(Gravity.CENTER);
            eb.setPadding(dp(16), 0, dp(16), 0);
            eb.setTag("qf_edit");
            eb.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, editMode ? "km_s_check" : "km_s_edit", editMode ? Contrast.ensureText(0xFFFFFFFF, primary) : primary), null, null, null);
            eb.setCompoundDrawablePadding(dp(6));
            eb.setBackground(Ui.ripple(Ui.round(editMode ? primary : Ui.alpha(primary, dark ? 0x30 : 0x16), dp(20)), Ui.alpha(primary, 0x33)));
            eb.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    editMode = !editMode;
                    showCat(c);
                }
            });
            bar.addView(eb, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(40)));
        }
        if (!editMode) root.addView(livePreview(c));
        LinearLayout head = new LinearLayout(this);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(4), dp(6), dp(4), dp(14));
        // 3.12: tap the category picture to change it (another symbol, colour, or a photo)
        FrameLayout pic = new FrameLayout(this);
        pic.addView(Ui.shapedIcon(this, c.shape, c.icon, c.color, 48, dark), new FrameLayout.LayoutParams(dp(48), dp(48)));
        ImageView pen = new ImageView(this);
        pen.setImageDrawable(Ui.tinted(this, "km_s_edit", 0xFFFFFFFF));
        pen.setPadding(dp(3), dp(3), dp(3), dp(3));
        pen.setBackground(Ui.oval(primary));
        FrameLayout.LayoutParams pl = new FrameLayout.LayoutParams(dp(20), dp(20));
        pl.gravity = Gravity.BOTTOM | Gravity.END;
        pic.addView(pen, pl);
        pic.setTag("qf_cat_pic");
        pic.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { pickCatPicture(c); }
        });
        head.addView(pic, new LinearLayout.LayoutParams(dp(52), dp(52)));
        TextView ht = Ui.text(this, editMode ? Lang.t("≡ رو نگه دار و بکش تا جابه‌جا بشه. 📌 مورد رو بالای لیست و توی منوی اول کیبورد سنجاق می‌کنه.")
                : Lang.f("هر چندتا %s که بخوای اضافه کن و براش یه اسم بذار.", c.label), 13.5f, variant, false);
        ht.setPadding(dp(12), 0, 0, 0);
        head.addView(ht, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(head);

        if (editMode) {
            editList(root, c, items);
            return;
        }
        for (int i = 0; i < items.size(); i++) {
            final int idx = i;
            final QuickFill.Item it = items.get(i);
            LinearLayout r = new LinearLayout(this);
            r.setGravity(Gravity.CENTER_VERTICAL);
            r.setPadding(dp(14), dp(10), dp(6), dp(10));
            r.setBackground(Ui.ripple(Ui.round(surface, dp(22)), Ui.alpha(primary, 0x33)));
            View ico = Brands.itemIcon(this, c.id, it, 40);
            if (ico == null) ico = Ui.squircleIcon(this, c.icon, c.color, 40);
            LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(dp(40), dp(40));
            ilp.setMargins(0, 0, dp(12), 0);
            r.addView(ico, ilp);
            LinearLayout texts = new LinearLayout(this);
            texts.setOrientation(LinearLayout.VERTICAL);
            TextView tt = Ui.text(this, it.label == null || it.label.length() == 0 ? c.label + " " + (i + 1) : it.label, 15, onSurface, true);
            if (it.pin) {
                tt.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, small("km_s_push_pin_fill", primary), null);
                tt.setCompoundDrawablePadding(dp(5));
            }
            texts.addView(tt);
            TextView pv = Ui.text(this, QuickFill.preview(c, it), 13, variant, false);
            pv.setSingleLine(true);
            pv.setEllipsize(TextUtils.TruncateAt.MIDDLE);
            texts.addView(pv);
            r.addView(texts, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            r.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    edit(c, items, idx);
                }
            });
            r.setOnLongClickListener(new View.OnLongClickListener() {
                @Override public boolean onLongClick(View v) {
                    editMode = true;
                    showCat(c);
                    return true;
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, dp(4), 0, dp(4));
            root.addView(r, lp);
        }

        // 3.11: the add button stays at the bottom of the screen, always in reach
        TextView add = Ui.text(this, Lang.f("+  افزودن %s", c.label), 15.5f, Contrast.ensureText(Ui.color(this, "km_on_primary", 0xFFFFFFFF), primary), true);
        add.setGravity(Gravity.CENTER);
        add.setTag("qf_add");
        add.setBackground(Ui.ripple(Ui.round(primary, dp(28)), 0x44FFFFFF));
        add.setElevation(dp(4));
        add.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                edit(c, items, -1);
            }
        });
        LinearLayout dock = new LinearLayout(this);
        dock.setPadding(dp(16), dp(8), dp(16), dp(14));
        dock.setBackgroundColor(Ios.bg(this));
        dock.addView(add, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        outer.addView(dock, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        if (items.isEmpty() && getIntent().getStringExtra("cat") != null && getIntent().getBooleanExtra("auto", true)) {
            getIntent().putExtra("auto", false);
            edit(c, items, -1);
        }
    }

    /** The three date fields → Gregorian {y, m, d}, or null when empty / impossible. */
    static int[] readDate(EditText[] bd, boolean jalali) {
        try {
            int y = Integer.parseInt(NationalId.digits(bd[0].getText().toString()));
            int m = Integer.parseInt(NationalId.digits(bd[1].getText().toString()));
            int d = Integer.parseInt(NationalId.digits(bd[2].getText().toString()));
            if (m < 1 || m > 12 || d < 1 || d > 31) return null;
            if (jalali) {
                if (y < 100) y += 1300;
                if (y < 1200 || y > 1500) return null;
                return NationalId.toGregorian(y, m, d);
            }
            if (y < 100) y += 1900;
            if (y < 1850 || y > 2150) return null;
            return new int[]{y, m, d};
        } catch (Throwable t) {
            return null;
        }
    }

    private android.graphics.drawable.Drawable small(String icon, int color) {
        android.graphics.drawable.Drawable d = Ui.tinted(this, icon, color);
        if (d != null) d.setBounds(0, 0, dp(16), dp(16));
        return d;
    }

    /** Edit mode: drag to reorder, pin, delete. Saved at once. */
    private void editList(LinearLayout root, final QuickFill.Cat c, final List<QuickFill.Item> items) {
        final DragList dl = new DragList(this);
        dl.setTag("qf_drag");
        final java.util.Map<String, QuickFill.Item> byKey = new java.util.HashMap<String, QuickFill.Item>();
        List<DragList.Item> rows = new ArrayList<DragList.Item>();
        for (int i = 0; i < items.size(); i++) {
            final QuickFill.Item it = items.get(i);
            final String key = String.valueOf(i);
            byKey.put(key, it);
            DragList.Item d = new DragList.Item(key, it.label == null || it.label.length() == 0 ? c.label + " " + (i + 1) : it.label, c.icon, c.color, true, false);
            View ico = Brands.itemIcon(this, c.id, it, 30);
            d.lead = ico;
            d.subtitle = QuickFill.preview(c, it);
            LinearLayout trail = new LinearLayout(this);
            trail.setGravity(Gravity.CENTER_VERTICAL);
            final ImageView pin = new ImageView(this);
            pin.setTag("qf_pin:" + i);
            pin.setScaleType(ImageView.ScaleType.CENTER);
            pin.setImageDrawable(Ui.tinted(this, it.pin ? "km_s_push_pin_fill" : "km_s_push_pin", it.pin ? primary : variant));
            pin.setBackground(Ui.ripple(Ui.round(it.pin ? Ui.alpha(primary, 0x22) : 0, dp(20)), Ui.alpha(primary, 0x33)));
            pin.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    it.pin = !it.pin;
                    QuickFill.pinFirst(items);
                    QuickFill.save(QuickFillActivity.this, c.id, items);
                    showCat(c);
                }
            });
            trail.addView(pin, new LinearLayout.LayoutParams(dp(40), dp(40)));
            ImageView del = new ImageView(this);
            del.setScaleType(ImageView.ScaleType.CENTER);
            del.setImageDrawable(Ui.tinted(this, "km_ic_delete", 0xFFE5484D));
            del.setBackground(Ui.ripple(Ui.round(0, dp(20)), 0x33E5484D));
            del.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Ui.show(new AlertDialog.Builder(QuickFillActivity.this).setMessage(Lang.t("این مورد پاک بشه؟"))
                            .setPositiveButton(Lang.t("پاک کن"), new DialogInterface.OnClickListener() {
                                @Override public void onClick(DialogInterface d, int w) {
                                    items.remove(it);
                                    QuickFill.save(QuickFillActivity.this, c.id, items);
                                    if (items.isEmpty()) editMode = false;
                                    showCat(c);
                                }
                            }).setNegativeButton(Lang.t("نه"), null));
                }
            });
            trail.addView(del, new LinearLayout.LayoutParams(dp(40), dp(40)));
            d.trail = trail;
            rows.add(d);
        }
        dl.setItems(rows);
        dl.setListener(new DragList.Listener() {
            @Override public void onOrder(List<String> keys) {
                List<QuickFill.Item> n = new ArrayList<QuickFill.Item>();
                for (String k : keys) n.add(byKey.get(k));
                QuickFill.pinFirst(n);
                items.clear();
                items.addAll(n);
                QuickFill.save(QuickFillActivity.this, c.id, items);
                showCat(c);
            }

            @Override public void onToggle(String key, boolean on) {
            }
        });
        dl.setBackground(Ui.round(surface, dp(22)));
        dl.setClipToOutline(true);
        root.addView(dl, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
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
        else if ("card".equals(c.id) || "postal".equals(c.id) || "national".equals(c.id)) type = InputType.TYPE_CLASS_NUMBER;
        else if ("address".equals(c.id) || "other".equals(c.id)) type |= InputType.TYPE_TEXT_FLAG_MULTI_LINE;
        else if ("otp".equals(c.id)) type |= InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS;
        final EditText val = field(Lang.t(c.hint), it.value, type);
        box.addView(name);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.topMargin = dp(10);
        box.addView(val, lp);
        // 3.11: national code + birth date (typed in Jalali or Gregorian, kept as Gregorian)
        final EditText[] bd = new EditText[3];
        final boolean[] jal = {true};
        if ("national".equals(c.id)) {
            final TextView chk = Ui.text(this, "", 12.5f, variant, false);
            chk.setPadding(dp(6), dp(4), dp(6), 0);
            chk.setTag("qf_nid_check");
            box.addView(chk);
            android.text.TextWatcher nw = new android.text.TextWatcher() {
                @Override public void beforeTextChanged(CharSequence q, int a, int b, int d) {}
                @Override public void onTextChanged(CharSequence q, int a, int b, int d) {}
                @Override public void afterTextChanged(android.text.Editable e) {
                    String d = NationalId.digits(e.toString());
                    if (d.length() < 10) chk.setText("");
                    else if (NationalId.valid(d)) { chk.setText(Lang.t("✓ کد ملی معتبره")); chk.setTextColor(0xFF2E9E5B); }
                    else { chk.setText(Lang.t("⚠ رقم کنترل کد ملی درست نیست؛ یه بار دیگه چک کن")); chk.setTextColor(0xFFE5484D); }
                }
            };
            val.addTextChangedListener(nw);
            nw.afterTextChanged(val.getText());
            TextView bl = Ui.text(this, Lang.t("تاریخ تولد (اختیاری)"), 13, onSurface, true);
            bl.setCompoundDrawablesRelativeWithIntrinsicBounds(small("km_s_cake", primary), null, null, null);
            bl.setCompoundDrawablePadding(dp(6));
            bl.setPadding(dp(4), dp(14), 0, dp(6));
            box.addView(bl);
            final TextView calBtn = Ui.text(this, "", 13, primary, true);
            final LinearLayout dr = new LinearLayout(this);
            dr.setGravity(Gravity.CENTER_VERTICAL);
            int[] j = null;
            if (it.extra != null && it.extra.length() == 10) {
                try {
                    String[] p = it.extra.split("-");
                    j = Tools.toJalali(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]));
                } catch (Throwable ignored) {
                }
            }
            String[] hints = {"روز", "ماه", "سال"};
            int[] order = {2, 1, 0};
            for (int k = 0; k < 3; k++) {
                int f = order[k];
                bd[f] = field(Lang.t(hints[k]), j == null ? "" : String.valueOf(j[f]), InputType.TYPE_CLASS_NUMBER);
                bd[f].setGravity(Gravity.CENTER);
                bd[f].setTag("qf_bd_" + f);
                LinearLayout.LayoutParams flp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, f == 0 ? 1.4f : 1f);
                flp.setMarginEnd(dp(6));
                dr.addView(bd[f], flp);
            }
            calBtn.setPadding(dp(10), dp(10), dp(10), dp(10));
            calBtn.setBackground(Ui.ripple(Ui.round(Ui.alpha(primary, dark ? 0x30 : 0x16), dp(14)), Ui.alpha(primary, 0x33)));
            calBtn.setText(Lang.t("شمسی"));
            calBtn.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    int[] cur = readDate(bd, jal[0]);
                    jal[0] = !jal[0];
                    calBtn.setText(Lang.t(jal[0] ? "شمسی" : "میلادی"));
                    if (cur != null) {
                        int[] o = jal[0] ? Tools.toJalali(cur[0], cur[1], cur[2]) : cur;
                        for (int f = 0; f < 3; f++) bd[f].setText(String.valueOf(o[f]));
                    }
                }
            });
            dr.addView(calBtn);
            box.addView(dr);
        }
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
                View iv = Brands.itemIcon(QuickFillActivity.this, c.id, probe, 34);
                iconRow.addView(iv != null ? iv : Ui.squircleIcon(QuickFillActivity.this, c.icon, c.color, 34));
                String t = icon[0].startsWith("img:") ? Lang.t("عکس خودت") : b == null ? Lang.t("آیکون: پیش‌فرض") : (icon[0].length() == 0 ? Lang.f("تشخیص خودکار: %s", b.name()) : b.name());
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
                        if (idx >= 0) n.pin = items.get(idx).pin;
                        if ("otp".equals(c.id)) {
                            Totp.Spec sp = Totp.parse(v);
                            if (sp == null) {
                                android.widget.Toast.makeText(QuickFillActivity.this, Lang.t("این کلید درست نیست؛ کلید راه‌اندازی (حروف A تا Z و عدد ۲ تا ۷) یا لینک otpauth:// رو بذار."), android.widget.Toast.LENGTH_LONG).show();
                                return;
                            }
                            if (n.label.length() == 0) n.label = sp.issuer.length() > 0 ? sp.issuer : sp.account;
                        }
                        if ("national".equals(c.id)) {
                            n.value = NationalId.digits(v).length() == 10 ? NationalId.digits(v) : v;
                            int[] g = readDate(bd, jal[0]);
                            n.extra = g == null ? "" : NationalId.iso(g[0], g[1], g[2]);
                        }
                        if (idx >= 0) items.set(idx, n);
                        else items.add(n);
                        QuickFill.save(QuickFillActivity.this, c.id, items);
                        showCat(c);
                    }
                }).setNegativeButton("انصراف", null));
    }

    private Brands.Pick pendingPick;
    static java.lang.ref.WeakReference<View> sPicker;
    private static final int REQ_IMAGE = 81, REQ_CROP = 82;

    /**
     * 3.10.0 icon picker: search box, one tab per kind (apps, mail providers, exchanges, coins, banks, symbols…),
     * a lazy grid, and «from gallery» to cut a round icon out of your own photo.
     */
    static final String[] CAT_GLYPHS = {"km_ic_mail", "km_s_alternate_email", "km_s_inbox", "km_s_contact_mail", "km_s_forward_to_inbox", "km_s_send",
            "km_ic_password", "km_s_key", "km_s_password", "km_s_vpn_key", "km_s_lock", "km_s_fingerprint", "km_s_shield", "km_s_shield_lock",
            "km_ic_card", "km_s_credit_card", "km_s_wallet", "km_s_payments", "km_s_savings", "km_s_attach_money", "km_s_account_balance",
            "km_s_currency_bitcoin", "km_s_token", "km_s_diamond", "km_ic_call", "km_s_smartphone", "km_s_contact_phone",
            "km_ic_home", "km_s_apartment", "km_s_location_on", "km_s_local_post_office", "km_s_markunread_mailbox",
            "km_ic_person", "km_s_face", "km_s_account_circle", "km_s_badge", "km_s_id_card", "km_s_work", "km_s_school",
            "km_s_star", "km_s_favorite", "km_s_pets", "km_s_language", "km_s_link", "km_s_note", "km_s_rocket", "km_s_bolt", "km_s_more_horiz"};
    static final int[] CAT_COLORS = {0xFF2E4AA8, 0xFF2F80ED, 0xFF0EA5E9, 0xFF14A39A, 0xFF00B686, 0xFF7CB342, 0xFFF0A43A, 0xFFFF6D3A,
            0xFFE5484D, 0xFFE5487F, 0xFF7C4DFF, 0xFF9C27B0, 0xFF795548, 0xFF64748B, 0xFF263238};

    /** 3.12: the category's picture – a symbol from a set, its colour, a photo from the gallery, or back to default. */
    void pickCatPicture(final QuickFill.Cat c) {
        final android.content.SharedPreferences sp = android.preference.PreferenceManager.getDefaultSharedPreferences(this);
        final android.app.Dialog d = new android.app.Dialog(this);
        d.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(16), dp(18), dp(16), dp(14));
        box.setBackground(Ui.round(Ios.bg(this), dp(28)));
        box.setTag("qf_cat_picker");
        box.addView(Ui.text(this, Lang.f("تصویر «%s»", c.label), 18, onSurface, true));
        // actions: gallery / default
        LinearLayout acts = new LinearLayout(this);
        acts.setPadding(0, dp(12), 0, dp(6));
        String[][] a = {{"img", "از گالری", "km_s_photo_library"}, {"def", "پیش‌فرض", "km_s_restore"}};
        for (final String[] x : a) {
            TextView t = Ui.text(this, Lang.t(x[1]), 14, Ui.color(this, "km_on_primary_container", 0xFF0E1C57), true);
            t.setGravity(Gravity.CENTER);
            t.setCompoundDrawablesRelativeWithIntrinsicBounds(Ui.tinted(this, x[2], Ui.color(this, "km_on_primary_container", 0xFF0E1C57)), null, null, null);
            t.setCompoundDrawablePadding(dp(6));
            t.setPadding(dp(14), 0, dp(14), 0);
            t.setTag("qf_catpic:" + x[0]);
            t.setBackground(Ui.ripple(Ui.round(Ui.color(this, "km_primary_container", 0xFFDCE2FF), dp(20)), Ui.alpha(primary, 0x33)));
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    d.dismiss();
                    if ("img".equals(x[0])) {
                        pickImage(new Brands.Pick() {
                            @Override public void picked(String id) {
                                sp.edit().putString("km_qcat_icon_" + c.id, id).apply();
                                QuickFill.overrides(QuickFillActivity.this);
                                showCat(c);
                            }
                        });
                    } else {
                        sp.edit().remove("km_qcat_icon_" + c.id).remove("km_qcat_color_" + c.id).apply();
                        QuickFill.overrides(QuickFillActivity.this);
                        showCat(c);
                    }
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(42), 1f);
            lp.setMargins(dp(3), 0, dp(3), 0);
            acts.addView(t, lp);
        }
        box.addView(acts);
        // colours
        TextView ct = Ui.text(this, Lang.t("رنگ"), 14, onSurface, true);
        ct.setPadding(dp(4), dp(8), dp(4), dp(4));
        box.addView(ct);
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        LinearLayout sw = new LinearLayout(this);
        sw.setPadding(0, dp(4), 0, dp(6));
        for (final int col : CAT_COLORS) {
            FrameLayout f = new FrameLayout(this);
            f.setBackground(Ui.oval(col));
            if ((col | 0xFF000000) == (c.color | 0xFF000000)) {
                ImageView ck = new ImageView(this);
                ck.setImageDrawable(Ui.tinted(this, "km_s_check", 0xFFFFFFFF));
                f.addView(ck, Ios.center(dp(20), dp(20)));
            }
            f.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sp.edit().putInt("km_qcat_color_" + c.id, col).apply();
                    QuickFill.overrides(QuickFillActivity.this);
                    d.dismiss();
                    showCat(c);
                    pickCatPicture(c);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(36), dp(36));
            lp.setMargins(dp(4), 0, dp(4), 0);
            sw.addView(f, lp);
        }
        hs.addView(sw);
        box.addView(hs);
        // symbols in the current icon style
        TextView gt = Ui.text(this, Lang.t("نماد"), 14, onSurface, true);
        gt.setPadding(dp(4), dp(8), dp(4), dp(4));
        box.addView(gt);
        android.widget.GridView grid = new android.widget.GridView(this);
        grid.setNumColumns(6);
        grid.setVerticalSpacing(dp(6));
        grid.setSelector(new android.graphics.drawable.ColorDrawable(0));
        grid.setTag("qf_cat_glyphs");
        final String style = Ui.iconStyle(this);
        grid.setAdapter(new android.widget.BaseAdapter() {
            @Override public int getCount() { return CAT_GLYPHS.length; }
            @Override public Object getItem(int i) { return CAT_GLYPHS[i]; }
            @Override public long getItemId(int i) { return i; }
            @Override public View getView(int i, View cv, ViewGroup parent) {
                FrameLayout cell = new FrameLayout(QuickFillActivity.this);
                cell.setPadding(dp(3), dp(3), dp(3), dp(3));
                boolean sel = CAT_GLYPHS[i].equals(c.icon);
                cell.setBackground(Ui.round(sel ? Ui.alpha(primary, 0x33) : 0, dp(14)));
                View ic = Ui.styledIcon(QuickFillActivity.this, style, c.shape, CAT_GLYPHS[i], c.color, 40, dark);
                cell.addView(ic, Ios.center(dp(40), dp(40)));
                cell.setLayoutParams(new android.widget.AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50)));
                return cell;
            }
        });
        grid.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override public void onItemClick(android.widget.AdapterView<?> p, View v, int i, long id) {
                sp.edit().putString("km_qcat_icon_" + c.id, CAT_GLYPHS[i]).apply();
                QuickFill.overrides(QuickFillActivity.this);
                d.dismiss();
                showCat(c);
            }
        });
        box.addView(grid, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(230)));
        d.setContentView(box);
        android.view.Window w = d.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(0));
            w.getDecorView().setPadding(dp(16), 0, dp(16), 0);
            w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        d.show();
        Lang.dialog(d);
        sCatPicker = new java.lang.ref.WeakReference<android.app.Dialog>(d);
    }

    static java.lang.ref.WeakReference<android.app.Dialog> sCatPicker = new java.lang.ref.WeakReference<android.app.Dialog>(null);

    void pickIcon(final QuickFill.Cat c, final String current, final Brands.Pick done) {
        final android.app.Dialog[] dlg = new android.app.Dialog[1];
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(dp(12), dp(4), dp(12), 0);
        sPicker = new java.lang.ref.WeakReference<View>(col);

        LinearLayout actions = new LinearLayout(this);
        String[][] acts = {{"", "خودکار", "km_ic_auto_awesome"}, {"-", "آیکون دسته", c.icon}, {"img", "از گالری", "km_s_image"}};
        for (final String[] a : acts) {
            LinearLayout cell = new LinearLayout(this);
            cell.setOrientation(LinearLayout.VERTICAL);
            cell.setGravity(Gravity.CENTER_HORIZONTAL);
            cell.setPadding(dp(2), dp(6), dp(2), dp(6));
            boolean sel = a[0].equals(current == null ? "" : current) || ("img".equals(a[0]) && current != null && current.startsWith("img:"));
            cell.setBackground(Ui.ripple(Ui.round(sel ? Ui.alpha(primary, 0x33) : Ui.alpha(primary, dark ? 0x1A : 0x0D), dp(16)), Ui.alpha(primary, 0x33)));
            View ic = "img".equals(a[0]) && current != null && current.startsWith("img:") ? CustomIcons.view(this, current, 40) : null;
            if (ic == null) ic = Ui.squircleIcon(this, a[2], "".equals(a[0]) ? Ui.SAFFRON : "-".equals(a[0]) ? c.color : Ui.ROSE, 40);
            cell.addView(ic);
            TextView t = Ui.text(this, Lang.t(a[1]), 12, onSurface, false);
            t.setGravity(Gravity.CENTER);
            cell.addView(t);
            cell.setTag("qf_icon:" + a[0]);
            cell.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (dlg[0] != null) dlg[0].dismiss();
                    if ("img".equals(a[0])) pickImage(done);
                    else done.picked(a[0]);
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            actions.addView(cell, lp);
        }
        col.addView(actions);

        final EditText search = new EditText(this);
        search.setHint(Lang.t("جستجو: مثلاً gmail، بایننس، خانه…"));
        search.setSingleLine(true);
        search.setTextSize(14);
        search.setTextColor(onSurface);
        search.setHintTextColor(variant);
        search.setBackground(Ui.round(Ui.alpha(primary, dark ? 0x22 : 0x10), dp(20)));
        search.setPadding(dp(14), dp(9), dp(14), dp(9));
        search.setTag("qf_icon_search");
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.setMargins(dp(3), dp(8), dp(3), dp(4));
        col.addView(search, slp);

        final String[] kinds = Brands.kindsFor(c.id);
        final String[] kind = {kinds[0]};
        android.widget.HorizontalScrollView hs = new android.widget.HorizontalScrollView(this);
        hs.setHorizontalScrollBarEnabled(false);
        final LinearLayout chips = new LinearLayout(this);
        hs.addView(chips);
        col.addView(hs);

        final java.util.List<Brands.Brand> shown = new java.util.ArrayList<Brands.Brand>();
        final android.widget.GridView grid = new android.widget.GridView(this);
        grid.setNumColumns(4);
        grid.setVerticalSpacing(dp(2));
        grid.setSelector(new android.graphics.drawable.ColorDrawable(0));
        grid.setTag("qf_icon_grid");
        final android.widget.BaseAdapter ad = new android.widget.BaseAdapter() {
            @Override public int getCount() { return shown.size(); }
            @Override public Object getItem(int i) { return shown.get(i); }
            @Override public long getItemId(int i) { return i; }
            @Override public View getView(int i, View cv, ViewGroup parent) {
                Brands.Brand b = shown.get(i);
                LinearLayout cell = new LinearLayout(QuickFillActivity.this);
                cell.setOrientation(LinearLayout.VERTICAL);
                cell.setGravity(Gravity.CENTER_HORIZONTAL);
                cell.setPadding(dp(2), dp(6), dp(2), dp(4));
                boolean sel = b.id().equals(current);
                cell.setBackground(Ui.ripple(Ui.round(sel ? Ui.alpha(primary, 0x33) : 0, dp(14)), Ui.alpha(primary, 0x33)));
                int r = b.res(QuickFillActivity.this);
                cell.addView(r != 0 ? Ui.badge(QuickFillActivity.this, r, 44) : Ui.squircleIcon(QuickFillActivity.this, c.icon, c.color, 44));
                TextView t = Ui.text(QuickFillActivity.this, b.name(), 11, onSurface, false);
                t.setGravity(Gravity.CENTER);
                t.setMaxLines(2);
                t.setEllipsize(TextUtils.TruncateAt.END);
                cell.addView(t, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(30)));
                cell.setTag("qf_icon:" + b.id());
                return cell;
            }
        };
        grid.setAdapter(ad);
        final Runnable[] refresh = new Runnable[1];
        refresh[0] = new Runnable() {
            @Override public void run() {
                String q = search.getText().toString().trim().toLowerCase(java.util.Locale.US).replace('ي', 'ی').replace('ك', 'ک');
                shown.clear();
                java.util.List<String> order = new java.util.ArrayList<String>(java.util.Arrays.asList(kinds));
                if (q.length() > 0) for (String k : new String[]{"app", "mail", "ex", "coin", "bank", "net", "sym"}) if (!order.contains(k)) order.add(k);
                for (String k : order) {
                    if (q.length() == 0 && !k.equals(kind[0])) continue;
                    for (Brands.Brand b : Brands.ofKind(QuickFillActivity.this, k)) {
                        if (!b.suits(c.id) && q.length() == 0) continue;
                        if (q.length() > 0 && !(b.key.contains(q) || b.en.toLowerCase(java.util.Locale.US).contains(q) || b.fa.contains(q))) continue;
                        shown.add(b);
                    }
                }
                chips.removeAllViews();
                for (final String k : kinds) {
                    boolean on = q.length() == 0 && k.equals(kind[0]);
                    TextView ch = Ui.text(QuickFillActivity.this, Lang.t(Brands.kindTitle(k)), 13, on ? 0xFFFFFFFF : onSurface, on);
                    ch.setPadding(dp(14), dp(7), dp(14), dp(7));
                    ch.setBackground(Ui.ripple(Ui.round(on ? primary : Ui.alpha(primary, dark ? 0x22 : 0x12), dp(18)), Ui.alpha(primary, 0x33)));
                    ch.setTag("qf_icon_kind:" + k);
                    ch.setOnClickListener(new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            kind[0] = k;
                            if (search.getText().length() > 0) search.setText("");
                            else refresh[0].run();
                            grid.post(new Runnable() {
                                @Override public void run() {
                                    grid.setSelection(0);
                                }
                            });
                        }
                    });
                    LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    lp.setMargins(dp(3), dp(4), dp(3), dp(6));
                    chips.addView(ch, lp);
                }
                ad.notifyDataSetChanged();
                // 3.16: the grid is as tall as its icons (no empty half-dialog for a short list), at most 52%
                int max = (int) (getResources().getDisplayMetrics().heightPixels * 0.52f);
                int rows = Math.max(1, (shown.size() + 3) / 4);
                int want = Math.min(max, rows * dp(94) + dp(6));
                ViewGroup.LayoutParams glp = grid.getLayoutParams();
                if (glp != null && glp.height != want) {
                    glp.height = want;
                    grid.setLayoutParams(glp);
                }
            }
        };
        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void onTextChanged(CharSequence q, int a, int b, int d) {}
            @Override public void afterTextChanged(android.text.Editable e) { refresh[0].run(); }
        });
        grid.setOnItemClickListener(new android.widget.AdapterView.OnItemClickListener() {
            @Override public void onItemClick(android.widget.AdapterView<?> p, View v, int i, long id) {
                done.picked(shown.get(i).id());
                if (dlg[0] != null) dlg[0].dismiss();
            }
        });
        int h = (int) (getResources().getDisplayMetrics().heightPixels * 0.52f);
        col.addView(grid, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, h));
        refresh[0].run();
        dlg[0] = Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("انتخاب آیکون")).setView(col).setNegativeButton(Lang.t("انصراف"), null));
    }

    /** Gallery → crop circle → "img:…" icon. */
    private void pickImage(Brands.Pick done) {
        pendingPick = done;
        AppLock.keepOpenForPicker();
        try {
            Intent i = new Intent(Intent.ACTION_GET_CONTENT).setType("image/*").addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(i, Lang.t("یه عکس انتخاب کن")), REQ_IMAGE);
        } catch (Throwable t) {
            try {
                startActivityForResult(new Intent(Intent.ACTION_PICK).setType("image/*"), REQ_IMAGE);
            } catch (Throwable ignored) {
            }
        }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == REQ_IMAGE && res == RESULT_OK && data != null && data.getData() != null) {
            AppLock.keepOpenForPicker();
            startActivityForResult(new Intent(this, IconCropActivity.class).setData(data.getData()).addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION), REQ_CROP);
        } else if (req == REQ_CROP && res == RESULT_OK && data != null && pendingPick != null) {
            String id = data.getStringExtra(IconCropActivity.EXTRA_ICON);
            if (id != null) pendingPick.picked(id);
            pendingPick = null;
        }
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
            ic.setImageDrawable(Ui.tinted(this, c.icon.startsWith("img:") ? c.defIcon : c.icon, on ? 0xFFFFFFFF : Contrast.ensureIcon(c.color, chipBg)));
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
