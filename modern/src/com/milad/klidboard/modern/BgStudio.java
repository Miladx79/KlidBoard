package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.WallpaperManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Keyboard background studio: live preview, visual type cards, swatches, gradients and a colour wheel. */
public class BgStudio extends Activity {
    private static final int PICK = 41;
    static final int[] SWATCH = {0xFF111318, 0xFF1F2330, 0xFF2E4AA8, 0xFF14A39A, 0xFFF0A43A, 0xFF6E5AD6, 0xFFD9577A, 0xFF2F9BE0,
            0xFF34A853, 0xFFE5484D, 0xFF0E1A3A, 0xFF3B2F2F, 0xFFF6F7FB, 0xFFE8EBF2, 0xFFFFF4E0, 0xFFE8F6EF, 0xFFF1EEFB, 0xFFFFEDE7};
    static final int[][] GRADS = {{0xFF2E4AA8, 0xFF14A39A}, {0xFF6E5AD6, 0xFFD9577A}, {0xFFF0A43A, 0xFFD9577A}, {0xFF0E1A3A, 0xFF2E4AA8},
            {0xFF14A39A, 0xFF34A853}, {0xFF1F2330, 0xFF4F5BD5}, {0xFFFFEDE7, 0xFFF1EEFB}, {0xFF2F9BE0, 0xFF6E5AD6, 0xFFD9577A}};

    private SharedPreferences sp;
    private int type, count, kind, liner, circle;
    private final int[] colors = new int[10];
    private String path;
    private FrameLayout preview;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        type = sp.getInt("bg_type_e", 0);
        count = Math.max(1, sp.getInt("bg_colorcount", 1));
        kind = sp.getInt("bg_color_e", 0);
        liner = sp.getInt("bg_liner_e", 0);
        circle = sp.getInt("bg_circle_e", 1);
        path = sp.getString("bg_path", "");
        for (int i = 0; i < 10; i++) colors[i] = sp.getInt("bg_color_var_" + i, 0xFF000000);
        build();
    }

    private void save() {
        SharedPreferences.Editor e = sp.edit();
        e.putInt("bg_type_e", type).putInt("bg_colorcount", count).putInt("bg_color_e", kind)
                .putInt("bg_liner_e", liner).putInt("bg_circle_e", circle).putString("bg_path", path == null ? "" : path);
        for (int i = 0; i < 10; i++) e.putInt("bg_color_var_" + i, colors[i]);
        e.putBoolean("bg_change", true).apply();
    }

    /** Same rules the keyboard uses to draw its background. */
    private Drawable background() {
        if (type == 0) {
            String t = sp.getString("theme", "8");
            int pr = Ui.res(this, "km_tp_" + t, "drawable");
            return pr != 0 ? getResources().getDrawable(pr) : new ColorDrawable(0xFF2B2F3A);
        }
        if (type == 1) {
            try {
                Drawable d = WallpaperManager.getInstance(this).getDrawable();
                if (d != null) return d;
            } catch (Throwable ignored) {
            }
            return new ColorDrawable(0xFF5B6072);
        }
        if (type == 2) {
            try {
                BitmapFactory.Options o = new BitmapFactory.Options();
                o.inSampleSize = 4;
                Bitmap bm = BitmapFactory.decodeFile(path, o);
                if (bm != null) return new BitmapDrawable(getResources(), bm);
            } catch (Throwable ignored) {
            }
            return new ColorDrawable(0xFF5B6072);
        }
        int[] arr;
        if (count == 1) arr = new int[]{colors[0], colors[0]};
        else if (kind == 1 || kind == 2) {
            arr = new int[count];
            System.arraycopy(colors, 0, arr, 0, count);
        } else {
            arr = new int[count + 1];
            System.arraycopy(colors, 0, arr, 0, count);
            arr[count] = colors[0];
        }
        GradientDrawable g = new GradientDrawable(liner == 0 ? GradientDrawable.Orientation.LEFT_RIGHT : liner == 1 ? GradientDrawable.Orientation.TOP_BOTTOM : GradientDrawable.Orientation.TL_BR, arr);
        if (kind == 2) {
            g.setGradientType(GradientDrawable.RADIAL_GRADIENT);
            g.setGradientRadius(Ui.dp(this, 260));
        }
        return g;
    }

    private void refreshPreview() {
        if (preview == null) return;
        preview.removeAllViews();
        if (type == 0) {
            // whole keyboard, never cropped: the theme screenshot at its own aspect ratio, or a drawn mock
            String t = sp.getString("theme", "8");
            int pr = Ui.res(this, "km_tp_" + t, "drawable");
            if (pr != 0) {
                ImageView iv = new ImageView(this);
                iv.setAdjustViewBounds(true);
                iv.setScaleType(ImageView.ScaleType.FIT_XY);
                iv.setImageResource(pr);
                preview.addView(iv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                return;
            }
            View m = ThemePicker.mock(this, t);
            if (m != null) {
                preview.addView(m, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 180)));
                return;
            }
        }
        ImageView bg = new ImageView(this);
        bg.setScaleType(ImageView.ScaleType.CENTER_CROP);
        bg.setImageDrawable(background());
        preview.addView(bg, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 180)));
        preview.addView(new Keys(this), new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 180)));
    }

    /** Translucent mock keys drawn over the background. */
    static class Keys extends View {
        final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

        Keys(Context c) {
            super(c);
        }

        @Override
        protected void onDraw(Canvas c) {
            float w = getWidth(), h = getHeight(), pad = Ui.dp(getContext(), 4);
            float[][] rows = {{1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1.5f, 1, 1, 1, 1, 1, 1, 1, 1.5f}, {1.5f, 1, 5, 1, 1.5f}};
            float rh = (h - pad) / 4f, unit = (w - pad) / 10f;
            p.setColor(0x48FFFFFF);
            for (int r = 0; r < 4; r++) {
                float x = pad;
                for (float u : rows[r]) {
                    float y = pad + r * rh;
                    c.drawRoundRect(new RectF(x, y, x + u * unit - pad, y + rh - pad), pad * 1.8f, pad * 1.8f, p);
                    x += u * unit;
                }
            }
        }
    }

    private void build() {
        LinearLayout col = Ios.page(this, "پس‌زمینه کیبورد", true);
        preview = new FrameLayout(this);
        preview.setBackground(Ui.round(0xFF2B2F3A, Ui.dp(this, 20)));
        preview.setClipToOutline(true);
        LinearLayout.LayoutParams pl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        pl.topMargin = Ui.dp(this, 6);
        col.addView(preview, pl);
        refreshPreview();

        TextView h = Ui.text(this, "نوع پس‌زمینه", 13.5f, Ios.accent(this), true);
        h.setPadding(Ui.dp(this, 16), Ui.dp(this, 18), Ui.dp(this, 16), Ui.dp(this, 7));
        col.addView(h);
        String[][] types = {{"پوسته", "km_s_palette"}, {"والپیپر", "km_s_wallpaper"}, {"عکس", "km_s_image"}, {"رنگ", "km_s_gradient"}};
        int[] tc = {Ios.BLUE, Ios.TEAL, Ios.ORANGE, Ios.PINK};
        LinearLayout row = new LinearLayout(this);
        row.setPadding(Ui.dp(this, 10), 0, Ui.dp(this, 10), 0);
        for (int i = 0; i < 4; i++) {
            final int t = i;
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setGravity(Gravity.CENTER);
            card.setPadding(Ui.dp(this, 4), Ui.dp(this, 12), Ui.dp(this, 4), Ui.dp(this, 10));
            GradientDrawable g = new GradientDrawable();
            g.setColor(Ios.card(this));
            g.setCornerRadius(Ui.dp(this, 18));
            if (type == i) g.setStroke(Ui.dp(this, 2.5f), Ios.TEAL);
            card.setBackground(Ui.ripple(g, Ui.alpha(Ios.accent(this), 0x33)));
            card.addView(Ui.squircleIcon(this, types[i][1], tc[i], 38));
            TextView l = Ui.text(this, types[i][0], 13, Ios.fg(this), type == i);
            l.setPadding(0, Ui.dp(this, 6), 0, 0);
            l.setGravity(Gravity.CENTER);
            l.setSingleLine(true);
            card.addView(l, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            card.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    if (t == 2 && (path == null || path.length() == 0)) {
                        pickImage();
                        return;
                    }
                    type = t;
                    save();
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(Ui.dp(this, 4), 0, Ui.dp(this, 4), 0);
            row.addView(card, lp);
        }
        col.addView(row);

        if (type == 1) {
            TextView f = Ui.text(this, "کیبورد پس‌زمینه‌ی صفحه‌ی اصلی گوشیت رو پشت کلیدها نشون می‌ده. اگه گوشیت اجازه‌ی خوندن والپیپر رو نداد، از «عکس» استفاده کن.", 12.5f, Ios.fg2(this), false);
            f.setPadding(Ui.dp(this, 16), Ui.dp(this, 14), Ui.dp(this, 16), 0);
            col.addView(f);
        }
        if (type == 2) {
            LinearLayout g = Ios.section(col, null, "عکس داخل خود برنامه کپی می‌شه، پس اگه از گالری پاکش کنی هم می‌مونه.");
            Ios.row(g, "km_s_image", Ios.ORANGE, "انتخاب عکس دیگه", null, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    pickImage();
                }
            });
        }
        if (type == 3) colorSections(col);
    }

    private void colorSections(LinearLayout col) {
        // my colours
        LinearLayout g = Ios.section(col, "رنگ‌های من", "روی هر رنگ بزن تا با چرخ رنگ عوضش کنی. با + تا ۳ رنگ برای گرادیان اضافه کن؛ نگه داشتن یه رنگ حذفش می‌کنه.");
        LinearLayout mine = new LinearLayout(this);
        mine.setGravity(Gravity.CENTER_VERTICAL);
        mine.setPadding(Ui.dp(this, 14), Ui.dp(this, 12), Ui.dp(this, 14), Ui.dp(this, 12));
        for (int i = 0; i < count; i++) {
            final int idx = i;
            View s = swatch(colors[i], 46, true);
            s.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    ColorWheel.pick(BgStudio.this, colors[idx], new ColorWheel.OnColor() {
                        @Override public void onColor(int c) {
                            colors[idx] = c;
                            save();
                            build();
                        }
                    });
                }
            });
            if (count > 1) s.setOnLongClickListener(new View.OnLongClickListener() {
                @Override public boolean onLongClick(View v) {
                    for (int k = idx; k < 9; k++) colors[k] = colors[k + 1];
                    count--;
                    save();
                    build();
                    return true;
                }
            });
            mine.addView(s);
        }
        if (count < 3) {
            ImageView add = new ImageView(this);
            add.setImageDrawable(Ui.tinted(this, "km_s_add", Ios.fg(this)));
            add.setPadding(Ui.dp(this, 11), Ui.dp(this, 11), Ui.dp(this, 11), Ui.dp(this, 11));
            GradientDrawable ag = new GradientDrawable();
            ag.setShape(GradientDrawable.OVAL);
            ag.setStroke(Ui.dp(this, 1.5f), Ui.alpha(Ios.fg2(this), 0x88));
            add.setBackground(ag);
            LinearLayout.LayoutParams al = new LinearLayout.LayoutParams(Ui.dp(this, 46), Ui.dp(this, 46));
            al.setMargins(Ui.dp(this, 6), 0, Ui.dp(this, 6), 0);
            add.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    ColorWheel.pick(BgStudio.this, colors[Math.max(0, count - 1)], new ColorWheel.OnColor() {
                        @Override public void onColor(int c) {
                            colors[count] = c;
                            count++;
                            if (kind == 0) kind = 1;
                            save();
                            build();
                        }
                    });
                }
            });
            mine.addView(add, al);
        }
        g.addView(mine);

        // direction (only for gradients)
        if (count > 1) {
            LinearLayout d = Ios.section(col, "جهت گرادیان", null);
            String[] names = {"افقی", "عمودی", "مورب", "دایره‌ای"};
            for (int i = 0; i < 4; i++) {
                final int k = i;
                boolean sel = (i < 3 && kind != 2 && liner == i) || (i == 3 && kind == 2);
                ImageView ck = new ImageView(this);
                ck.setImageDrawable(sel ? Ui.tinted(this, "km_s_check", Ios.TEAL) : null);
                ck.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(this, 24), Ui.dp(this, 24)));
                Ios.row(d, null, 0, names[i], null, ck, new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        if (k == 3) kind = 2;
                        else {
                            kind = 1;
                            liner = k;
                        }
                        save();
                        build();
                    }
                });
            }
        }

        // presets
        LinearLayout p = Ios.section(col, "رنگ‌های آماده", null);
        grid(p, SWATCH.length, new Cell() {
            @Override public View make(final int i) {
                View s = swatch(SWATCH[i], 40, false);
                s.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        colors[0] = SWATCH[i];
                        count = 1;
                        kind = 0;
                        save();
                        build();
                    }
                });
                return s;
            }
        });
        LinearLayout gr = Ios.section(col, "گرادیان‌های آماده", null);
        grid(gr, GRADS.length, new Cell() {
            @Override public View make(final int i) {
                GradientDrawable gd = new GradientDrawable(GradientDrawable.Orientation.TL_BR, GRADS[i]);
                gd.setShape(GradientDrawable.OVAL);
                View s = new View(BgStudio.this);
                s.setBackground(gd);
                s.setLayoutParams(new LinearLayout.LayoutParams(Ui.dp(BgStudio.this, 40), Ui.dp(BgStudio.this, 40)));
                s.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) {
                        count = GRADS[i].length;
                        System.arraycopy(GRADS[i], 0, colors, 0, count);
                        kind = 1;
                        liner = 2;
                        save();
                        build();
                    }
                });
                return s;
            }
        });
    }

    interface Cell {
        View make(int i);
    }

    private void grid(LinearLayout box, int n, Cell cell) {
        int cols = 6;
        LinearLayout row = null;
        for (int i = 0; i < n; i++) {
            if (i % cols == 0) {
                row = new LinearLayout(this);
                row.setPadding(Ui.dp(this, 8), Ui.dp(this, 6), Ui.dp(this, 8), Ui.dp(this, 6));
                box.addView(row);
            }
            FrameLayout f = new FrameLayout(this);
            View v = cell.make(i);
            f.addView(v, Ios.center(Ui.dp(this, 40), Ui.dp(this, 40)));
            row.addView(f, new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1f));
        }
        if (row != null) for (int k = n % cols; k > 0 && k < cols; k++) row.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
    }

    private View swatch(int color, int sizeDp, boolean margin) {
        View s = new View(this);
        GradientDrawable g = new GradientDrawable();
        g.setShape(GradientDrawable.OVAL);
        g.setColor(color);
        g.setStroke(Ui.dp(this, 1), 0x22000000);
        s.setBackground(g);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(Ui.dp(this, sizeDp), Ui.dp(this, sizeDp));
        if (margin) lp.setMargins(Ui.dp(this, 6), 0, Ui.dp(this, 6), 0);
        s.setLayoutParams(lp);
        return s;
    }

    private void pickImage() {
        try {
            Intent i = new Intent(Intent.ACTION_GET_CONTENT).setType("image/*").addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(i, "انتخاب عکس"), PICK);
        } catch (Throwable ignored) {
        }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != PICK || res != RESULT_OK) return;
        String p = Modern.importBackground(this, data);
        if (p == null) return;
        path = p;
        type = 2;
        save();
        build();
    }
}
