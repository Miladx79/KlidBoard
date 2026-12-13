package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

/** 3.11: last row editor – width of each key, the order of the row, and shift / delete widths. */
public class BottomRowActivity extends Activity {
    private LinearLayout col;

    private int dp(float v) {
        return Ui.dp(this, v);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        col = Ios.page(this, Lang.t("ردیف آخر کیبورد"), true);
        List<String> ord = BottomRow.order(this);

        LinearLayout box = Ios.section(col, Lang.t("شخصی‌سازی ردیف آخر"), Lang.t("+ و − پهنای هر دکمه رو عوض می‌کنه؛ ◀ ▶ جاش رو توی ردیف. بقیه‌ی دکمه‌ها خودشون رو جمع و جور می‌کنن تا ردیف پر بمونه."));
        box.addView(preview(ord));
        for (int i = 0; i < ord.size(); i++) box.addView(line(ord.get(i), name(ord.get(i)), i, ord.size(), true));
        box.addView(resetLink(false));

        LinearLayout box2 = Ios.section(col, Lang.t("کلیدهای شیفت، نیم‌فاصله و حذف"), null);
        for (int i = 0; i < BottomRow.ROW4.length; i++) box2.addView(line(BottomRow.ROW4[i], Lang.t(BottomRow.ROW4_NAMES[i]), i, 0, false));
        box2.addView(resetLink(true));
    }

    private String name(String role) {
        for (int i = 0; i < BottomRow.ROLES.length; i++) if (BottomRow.ROLES[i].equals(role)) return Lang.t(BottomRow.NAMES[i]);
        return role;
    }

    private static String shortName(String role) {
        if ("sym".equals(role)) return "نماد";
        if ("lang".equals(role)) return "🌐";
        if ("left".equals(role) || "right".equals(role)) return "☺";
        if ("space".equals(role)) return "فاصله";
        if ("dot".equals(role)) return ".";
        if ("enter".equals(role)) return "⏎";
        return role;
    }

    /** A little bottom row drawn with the current widths and order. */
    private View preview(List<String> ord) {
        LinearLayout p = new LinearLayout(this);
        p.setTag("br_preview");
        p.setLayoutDirection(View.LAYOUT_DIRECTION_LTR);
        p.setPadding(dp(10), dp(12), dp(10), dp(12));
        int key = Ui.night(this) ? 0xFF3A3668 : 0xFFE7E4F7, fn = Ui.night(this) ? 0xFF4C4590 : 0xFFD3CCF6;
        for (String r : ord) {
            TextView t = Ui.text(this, Lang.t(shortName(r)), 12.5f, Ios.fg(this), true);
            t.setGravity(Gravity.CENTER);
            t.setSingleLine(true);
            t.setBackground(Ui.round("space".equals(r) ? key : fn, dp(9)));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, dp(42), BottomRow.width(this, r) * ("space".equals(r) ? 4f : 1f));
            lp.setMargins(dp(2), 0, dp(2), 0);
            p.addView(t, lp);
        }
        return p;
    }

    private TextView btn(String s, boolean enabled, View.OnClickListener l) {
        TextView t = Ui.text(this, s, 17, enabled ? 0xFFFFFFFF : Ui.alpha(Ios.fg2(this), 0x99), true);
        t.setGravity(Gravity.CENTER);
        int acc = Ios.accent(this);
        t.setBackground(Ui.ripple(Ui.round(enabled ? acc : Ui.alpha(Ios.fg2(this), 0x22), dp(12)), 0x44FFFFFF));
        t.setEnabled(enabled);
        if (enabled) t.setOnClickListener(l);
        return t;
    }

    private View line(final String role, String title, final int index, final int count, boolean movable) {
        LinearLayout r = new LinearLayout(this);
        r.setGravity(Gravity.CENTER_VERTICAL);
        r.setPadding(dp(14), dp(8), dp(12), dp(8));
        r.setTag("br_line_" + role);
        TextView t = Ui.text(this, title, 14, Ios.fg(this), true);
        t.setMaxLines(2);
        r.addView(t, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        final int w = BottomRow.width(this, role);
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(dp(36), dp(36));
        blp.setMarginStart(dp(5));
        if (movable) {
            // ▶ / ◀ move the key one place towards that side (the row is laid out left → right)
            r.addView(btn("▶", index < count - 1, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    move(role, +1);
                }
            }), blp);
            r.addView(btn("◀", index > 0, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    move(role, -1);
                }
            }), blp);
        }
        r.addView(btn("−", w > BottomRow.MIN, new View.OnClickListener() {
            @Override public void onClick(View v) {
                BottomRow.setWidth(BottomRowActivity.this, role, w - BottomRow.STEP);
                build();
            }
        }), blp);
        TextView val = Ui.text(this, Lang.en() ? w + "%" : Tools.faDigits(String.valueOf(w)) + "٪", 13.5f, Ios.fg2(this), false);
        val.setGravity(Gravity.CENTER);
        r.addView(val, new LinearLayout.LayoutParams(dp(48), ViewGroup.LayoutParams.WRAP_CONTENT));
        r.addView(btn("+", w < BottomRow.MAX, new View.OnClickListener() {
            @Override public void onClick(View v) {
                BottomRow.setWidth(BottomRowActivity.this, role, w + BottomRow.STEP);
                build();
            }
        }), new LinearLayout.LayoutParams(dp(36), dp(36)));
        return r;
    }

    private void move(String role, int dir) {
        List<String> o = BottomRow.order(this);
        int i = o.indexOf(role), j = i + dir;
        if (i < 0 || j < 0 || j >= o.size()) return;
        o.set(i, o.get(j));
        o.set(j, role);
        BottomRow.setOrder(this, o);
        build();
    }

    private View resetLink(final boolean row4) {
        TextView t = Ui.text(this, Lang.t("بازگشت به حالت اولیه"), 13.5f, 0xFFE5484D, true);
        t.setGravity(Gravity.CENTER);
        t.setPadding(0, dp(12), 0, dp(14));
        t.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                android.content.SharedPreferences.Editor e = BottomRow.sp(BottomRowActivity.this).edit();
                if (row4) for (String r : BottomRow.ROW4) e.remove("km_br_w_" + r);
                else {
                    e.remove("km_br_order");
                    for (String r : BottomRow.ROLES) e.remove("km_br_w_" + r);
                }
                e.apply();
                build();
            }
        });
        return t;
    }
}
