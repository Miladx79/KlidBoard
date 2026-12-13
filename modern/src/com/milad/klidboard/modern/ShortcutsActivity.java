package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;

import java.util.List;

/** 3.11: manage text shortcuts. */
public class ShortcutsActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    private void build() {
        LinearLayout col = Ios.page(this, Lang.t("میان‌برهای متنی"), true);
        LinearLayout top = Ios.section(col, null, Lang.t("کلمه‌ی کوتاه رو بنویس؛ جمله‌ی کاملش بالای کیبورد پیشنهاد می‌شه و فقط اگه روش بزنی جایگزین می‌شه. فاصله مثل همیشه فقط فاصله‌ست."));
        android.widget.Switch sw = Ios.toggle(this, Shortcuts.on(this), new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton c, boolean on) {
                android.preference.PreferenceManager.getDefaultSharedPreferences(ShortcutsActivity.this).edit().putBoolean(Shortcuts.ON, on).apply();
            }
        });
        View r = Ios.row(top, "km_s_bolt", Ios.ORANGE, Lang.t("میان‌برها روشن باشن"), null, sw, null);
        Ios.bindRowToSwitch(r, sw);
        final List<Shortcuts.Item> items = Shortcuts.load(this);
        LinearLayout g = Ios.section(col, Lang.t("میان‌برها"), null);
        for (int i = 0; i < items.size(); i++) {
            final int idx = i;
            Shortcuts.Item it = items.get(i);
            Ios.row(g, "km_s_text_fields", Ios.PURPLE, it.key, it.text, null, new View.OnClickListener() {
                @Override public void onClick(View v) {
                    edit(items, idx);
                }
            });
        }
        Ios.row(g, "km_s_add", Ios.GREEN, Lang.t("افزودن میان‌بر"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                edit(items, -1);
            }
        });
    }

    private void edit(final List<Shortcuts.Item> items, final int idx) {
        Shortcuts.Item it = idx >= 0 ? items.get(idx) : new Shortcuts.Item("", "");
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(Ui.dp(this, 20), Ui.dp(this, 8), Ui.dp(this, 20), 0);
        final EditText k = new EditText(this);
        k.setHint(Lang.t("میان‌بر (مثلاً مچکر)"));
        k.setText(it.key);
        k.setSingleLine(true);
        final EditText t = new EditText(this);
        t.setHint(Lang.t("متن کامل"));
        t.setText(it.text);
        t.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        box.addView(k);
        box.addView(t);
        AlertDialog.Builder b = new AlertDialog.Builder(this).setTitle(Lang.t(idx >= 0 ? "ویرایش میان‌بر" : "افزودن میان‌بر")).setView(box)
                .setPositiveButton(Lang.t("ذخیره"), new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        Shortcuts.Item n = new Shortcuts.Item(k.getText().toString().trim().replace(" ", ""), t.getText().toString());
                        if (n.key.length() == 0 || n.text.length() == 0) return;
                        if (idx >= 0) items.set(idx, n);
                        else items.add(n);
                        Shortcuts.save(ShortcutsActivity.this, items);
                        build();
                    }
                }).setNegativeButton(Lang.t("انصراف"), null);
        if (idx >= 0) b.setNeutralButton(Lang.t("پاک کن"), new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                items.remove(idx);
                Shortcuts.save(ShortcutsActivity.this, items);
                build();
            }
        });
        Ui.show(b);
    }
}
