package com.milad.klidboard.modern;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 3.26: Learned Dictionary & Profanity Filter Manager (inspired by Urik & Hazhirnet).
 * Browse, search, add, forget words, clear bigrams, toggle offensive-word filter, and manage blocked words.
 */
public class DictActivity extends Activity {
    private String lang = "fa";
    private String query = "";
    private LinearLayout listBox;
    private boolean unlocked;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
    }

    int dp(float v) { return Ui.dp(this, v); }

    private void build() {
        Palette pal = Palette.get(this);
        LinearLayout col = Ios.page(this, Lang.t("واژه‌نامه و کلمات یادگرفته‌شده"), true, "km_s_menu_book", Ios.INDIGO);

        // Privacy / filter settings
        LinearLayout fsec = Ios.section(col, Lang.t("فیلتر کلمات نامناسب"), Lang.t("کلمات فیلترشده هیچ‌وقت در نوار پیشنهاد یا پیش‌بینی ظاهر نمی‌شوند."));
        android.widget.Switch pfSw = Ios.toggle(this, ProfanityFilter.enabled(this), new android.widget.CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(android.widget.CompoundButton b, boolean on) {
                NxLook.sp(DictActivity.this).edit().putBoolean(ProfanityFilter.PREF_ON, on).apply();
            }
        });
        Ios.bindRowToSwitch(Ios.row(fsec, "km_s_shield", Ios.TEAL, Lang.t("فیلتر خودکار کلمات رکیک"), null, pfSw, null), pfSw);
        final EditText blockEd = new EditText(this);
        blockEd.setHint(Lang.t("کلمات مسدودشده (با ویرگول جدا کن)…"));
        blockEd.setText(NxLook.sp(this).getString(ProfanityFilter.PREF_BLOCK, ""));
        blockEd.setTextSize(13);
        blockEd.setTextColor(pal.onSurface);
        blockEd.setHintTextColor(pal.onSurfaceVariant);
        blockEd.setPadding(dp(12), dp(8), dp(12), dp(8));
        blockEd.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        LinearLayout.LayoutParams belp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        belp.setMargins(dp(14), dp(8), dp(14), dp(6));
        fsec.addView(blockEd, belp);
        TextView saveBlock = Ui.text(this, Lang.t("ذخیره لیست مسدودها"), 13, pal.onPrimary, true);
        saveBlock.setGravity(Gravity.CENTER);
        saveBlock.setPadding(dp(14), dp(8), dp(14), dp(8));
        saveBlock.setBackground(Ui.ripple(Ui.round(pal.primary, dp(12)), pal.ripple));
        saveBlock.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                ProfanityFilter.setUserBlocked(DictActivity.this, blockEd.getText().toString());
                Toast.makeText(DictActivity.this, Lang.t("ذخیره شد"), Toast.LENGTH_SHORT).show();
            }
        });
        LinearLayout.LayoutParams sblp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sblp.setMargins(dp(14), 0, dp(14), dp(12));
        fsec.addView(saveBlock, sblp);

        // Learned words section
        LinearLayout wsec = Ios.section(col, Lang.t("کلمات یادگرفته‌شده"), Lang.t("روی هر کلمه بزنید تا از حافظه پاک شود."));
        LinearLayout tabs = new LinearLayout(this);
        tabs.setPadding(dp(12), dp(8), dp(12), dp(4));
        for (final String l : new String[]{"fa", "en"}) {
            boolean act = l.equals(lang);
            TextView tv = Ui.text(this, l.equals("fa") ? Lang.t("فارسی") : "English", 13, act ? pal.onPrimary : pal.onSurface, true);
            tv.setGravity(Gravity.CENTER);
            tv.setPadding(dp(14), dp(7), dp(14), dp(7));
            tv.setBackground(Ui.ripple(Ui.round(act ? pal.primary : pal.surfaceVariant, dp(12)), pal.ripple));
            tv.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    lang = l;
                    build();
                }
            });
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            lp.setMargins(dp(3), 0, dp(3), 0);
            tabs.addView(tv, lp);
        }
        wsec.addView(tabs);

        EditText search = new EditText(this);
        search.setHint(Lang.t("جستجو یا افزودن کلمه جدید…"));
        search.setText(query);
        search.setTextSize(13.5f);
        search.setTextColor(pal.onSurface);
        search.setHintTextColor(pal.onSurfaceVariant);
        search.setPadding(dp(12), dp(8), dp(12), dp(8));
        search.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable s) {
                query = s == null ? "" : s.toString();
                fillWords();
            }
        });
        LinearLayout.LayoutParams qlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        qlp.setMargins(dp(14), dp(6), dp(14), dp(6));
        wsec.addView(search, qlp);

        LinearLayout acts = new LinearLayout(this);
        acts.setPadding(dp(14), 0, dp(14), dp(8));
        TextView addBtn = Ui.text(this, Lang.t("+ افزودن کلمه"), 12.5f, pal.primaryText, true);
        addBtn.setPadding(dp(10), dp(6), dp(10), dp(6));
        addBtn.setBackground(Ui.ripple(Ui.round(Ui.alpha(pal.primary, 0x20), dp(10)), pal.ripple));
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String w = query.trim();
                if (w.length() >= 2) {
                    NxDict.get(DictActivity.this).learn(lang, w);
                    Toast.makeText(DictActivity.this, Lang.t("اضافه شد"), Toast.LENGTH_SHORT).show();
                    fillWords();
                }
            }
        });
        TextView clrBi = Ui.text(this, Lang.t("پاک‌کردن پیش‌بینی‌های بعدی"), 12.5f, 0xFFD93025, true);
        clrBi.setPadding(dp(10), dp(6), dp(10), dp(6));
        clrBi.setBackground(Ui.ripple(Ui.round(Ui.alpha(0xFFD93025, 0x18), dp(10)), pal.ripple));
        clrBi.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                NxDict.get(DictActivity.this).clearBigrams();
                Toast.makeText(DictActivity.this, Lang.t("پیش‌بینی‌های یادگرفته‌شده پاک شد"), Toast.LENGTH_SHORT).show();
            }
        });
        acts.addView(addBtn);
        acts.addView(new View(this), new LinearLayout.LayoutParams(0, 1, 1f));
        acts.addView(clrBi);
        wsec.addView(acts);

        listBox = new LinearLayout(this);
        listBox.setOrientation(LinearLayout.VERTICAL);
        wsec.addView(listBox);
        fillWords();
    }

    private void fillWords() {
        Palette pal = Palette.get(this);
        listBox.removeAllViews();
        List<Map.Entry<String, Integer>> items = NxDict.get(this).allLearned(lang);
        String q = query.trim().toLowerCase(Locale.ROOT);
        int shown = 0;
        for (final Map.Entry<String, Integer> e : items) {
            if (!q.isEmpty() && !e.getKey().toLowerCase(Locale.ROOT).contains(q)) continue;
            if (shown++ >= 120) break;
            LinearLayout row = new LinearLayout(this);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(16), dp(10), dp(16), dp(10));
            row.setBackground(Ui.ripple(null, pal.ripple));
            TextView w = Ui.text(this, e.getKey(), 14.5f, pal.onSurface, false);
            TextView cnt = Ui.text(this, Lang.digits(String.valueOf(e.getValue())) + "×", 12, pal.onSurfaceVariant, false);
            TextView del = Ui.text(this, "✕", 14, 0xFFD93025, true);
            del.setPadding(dp(12), dp(2), dp(4), dp(2));
            row.addView(w, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            row.addView(cnt);
            row.addView(del);
            row.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    NxDict.get(DictActivity.this).forget(lang, e.getKey());
                    Toast.makeText(DictActivity.this, Lang.f("«%s» حذف شد", e.getKey()), Toast.LENGTH_SHORT).show();
                    fillWords();
                }
            });
            listBox.addView(row);
        }
        if (shown == 0) {
            TextView empty = Ui.text(this, Lang.t("کلمه‌ای پیدا نشد"), 13, pal.onSurfaceVariant, false);
            empty.setGravity(Gravity.CENTER);
            empty.setPadding(dp(16), dp(18), dp(16), dp(18));
            listBox.addView(empty);
        }
    }
}
