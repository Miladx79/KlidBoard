package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;

import java.util.List;

/**
 * 3.23: «متن‌های آماده» (the old «کلیدهای دلخواه» list) in the new design. Same database as before
 * (savedtext.db through com.milad.klidboard.database.a), so the texts the user wrote years ago are all here.
 */
public class SavedTextsActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        LinearLayout col = Ios.page(this, Lang.t("متن‌های آماده"), true, "km_nx_saved", Ios.PINK);
        LinearLayout g = Ios.section(col, null, Lang.t("هر متن رو با نگه‌داشتن ↵ یا دکمه‌ی متن‌های آماده توی کیبورد بنویس. روی هر ردیف بزن تا عوضش کنی. {date} تاریخ امروز، {time} ساعت، {day} روز هفته و {clip} آخرین کپی رو می‌نویسه."));
        List<String[]> rows = SavedPanel.load(this);
        for (int i = 0; i < rows.size(); i++) {
            final int item = i + 1;
            final String text = rows.get(i)[0], title = rows.get(i)[1];
            String num = Lang.en() ? String.valueOf(item) : fa(item);
            View r = Ios.row(g, "km_nx_saved", text.isEmpty() ? Ios.GRAY : Ios.PINK, num + " · " + (title.isEmpty() ? Lang.t("بدون عنوان") : title),
                    text.isEmpty() ? Lang.t("خالی – بزن تا بنویسی") : (text.length() > 80 ? text.substring(0, 80) + "…" : text), null, new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            edit(item, title, text);
                        }
                    });
            r.setTag("nx_saved:" + item);
        }
    }

    private static String fa(int n) {
        StringBuilder b = new StringBuilder();
        for (char ch : String.valueOf(n).toCharArray()) b.append((char) ('۰' + (ch - '0')));
        return b.toString();
    }

    private void edit(final int item, String title, String text) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int p = Ui.dp(this, 20);
        box.setPadding(p, Ui.dp(this, 8), p, 0);
        final EditText t = new EditText(this);
        t.setHint(Lang.t("عنوان"));
        t.setText(title);
        t.setSingleLine(true);
        final EditText x = new EditText(this);
        x.setHint(Lang.t("متن"));
        x.setText(text);
        x.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        x.setMinLines(3);
        box.addView(t);
        box.addView(x);
        Ui.show(new android.app.AlertDialog.Builder(this).setTitle(Lang.t("متن آماده")).setView(box)
                .setPositiveButton(Lang.t("ذخیره"), new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface d, int w) {
                        save(SavedTextsActivity.this, item, t.getText().toString(), x.getText().toString());
                        build();
                    }
                }).setNegativeButton(Lang.t("انصراف"), null));
    }

    static boolean save(Context c, int item, String title, String text) {
        try {
            Class<?> db = Class.forName("com.milad.klidboard.database.a");
            Object o = db.getConstructor(Context.class).newInstance(c);
            db.getMethod("a", int.class, String.class, String.class).invoke(o, item, title, text);
            try {
                db.getMethod("close").invoke(o);
            } catch (Throwable ignored) {
            }
            return true;
        } catch (Throwable e) {
            android.util.Log.w("KlidBoard", "save text", e);
            return false;
        }
    }
}
