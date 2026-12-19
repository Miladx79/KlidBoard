package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 3.19 (asr): «گفتار به متن آفلاین» – settings in the spirit of Telegram's Transcription page:
 * what it does, the engine switch, languages with Download / progress / delete, accuracy, text tidying, a live test
 * and "a voice file to text".
 */
public class AsrActivity extends Activity implements AsrModels.Listener {
    private SharedPreferences sp;
    private final Map<String, java.util.List<TextView>> pills = new HashMap<String, java.util.List<TextView>>();
    private final Map<String, TextView> subs = new HashMap<String, TextView>();
    private TextView storage, testText, testStatus, testBtn;
    private AsrEngine.Dictation testDict;
    private long testStart;
    private final StringBuilder testBuf = new StringBuilder();
    static AsrActivity sLast; // CI

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        sp = PreferenceManager.getDefaultSharedPreferences(this);
        sLast = this;
        build();
    }

    @Override protected void onResume() {
        super.onResume();
        AsrModels.addListener(this);
    }

    @Override protected void onPause() {
        super.onPause();
        AsrModels.removeListener(this);
        if (testDict != null) testDict.cancel();
        testDict = null;
    }

    void build() {
        pills.clear();
        subs.clear();
        LinearLayout col = Ios.page(this, Lang.t("گفتار به متن"), true, "km_s_mic", Ios.TEAL);

        // what it is
        LinearLayout g = Ios.section(col, null, null);
        info(g, "km_s_mic", Lang.t("تایپ صوتی"), Lang.t("روی میکروفون کیبورد بزن و حرف بزن؛ متن با نقطه‌گذاری همون‌جا تایپ می‌شه."));
        info(g, "km_s_upload", Lang.t("فایل صوتی و ویس به متن"), Lang.t("ویس تلگرام، واتساپ یا هر فایل صوتی رو با «اشتراک‌گذاری» به کلیدبورد بفرست."));
        info(g, "km_s_lock", Lang.t("۱۰۰٪ خصوصی"), Lang.t("همه‌چیز روی خود گوشی انجام می‌شه و صدات جایی فرستاده نمی‌شه. اینترنت فقط برای دانلود مدل لازمه."));

        if (!AsrEngine.available()) {
            LinearLayout w = Ios.section(col, null, null);
            Ios.row(w, "km_s_info", Ios.RED, Lang.t("این گوشی پشتیبانی نمی‌شه"), AsrNative.loadError, null, null);
        }

        // engine
        g = Ios.section(col, null, Lang.t("خاموشش کنی، دکمه‌ی میکروفون دوباره از تایپ صوتی گوگل استفاده می‌کنه."));
        sw(g, "km_s_mic", Ios.TEAL, "تایپ صوتی آفلاین کلیدبورد", null, "km_voice_engine", true, new Runnable() {
            @Override public void run() {}
        });

        // languages
        g = Ios.section(col, Lang.t("زبان‌ها"), Lang.t("هر مدل حدود ۳۰ تا ۴۰ مگه و یه بار دانلود می‌شه. بار اول حدود ۶ مگ هم فایل کمکی (تشخیص سکوت، تشخیص زبان و پاراگراف‌بندی) دانلود می‌شه."));
        final Switch auto = Ios.toggle(this, sp.getBoolean(AsrModels.PREF_AUTO, true), new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean on) {
                sp.edit().putBoolean(AsrModels.PREF_AUTO, on).apply();
            }
        });
        Ios.bindRowToSwitch(Ios.row(g, "km_s_auto_awesome", Ios.PURPLE, Lang.t("تشخیص خودکار زبان"),
                Lang.t("اگه چند زبان دانلود کرده باشی، خودش می‌فهمه به چه زبانی حرف می‌زنی"), auto, null), auto);
        for (AsrModels.Model m : AsrModels.all(this)) if (m.persian || m.custom) modelRow(g, m);
        // 3.20: every other language on its own row, like Telegram; scripts / dialects in a small menu
        g = Ios.section(col, Lang.t("بقیه‌ی زبان‌ها"), Lang.t("زبان‌هایی که یه مدل مشترک دارن با هم دانلود می‌شن."));
        final LinearLayout langBox = g;
        android.widget.EditText search = new android.widget.EditText(this);
        search.setHint(Lang.t("جستجوی زبان…"));
        search.setSingleLine(true);
        search.setTextSize(15);
        search.setTextColor(Ios.fg(this));
        search.setHintTextColor(Ios.fg2(this));
        search.setTag("asr:search");
        search.setGravity(Lang.en() ? Gravity.LEFT | Gravity.CENTER_VERTICAL : Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        search.setBackground(Ui.round(Ui.alpha(Ios.fg(this), 0x10), Ui.dp(this, 14)));
        search.setPadding(Ui.dp(this, 14), Ui.dp(this, 10), Ui.dp(this, 14), Ui.dp(this, 10));
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.setMargins(Ui.dp(this, 12), Ui.dp(this, 8), Ui.dp(this, 12), Ui.dp(this, 6));
        g.addView(search, slp);
        final java.util.List<View> rows = new java.util.ArrayList<View>();
        final java.util.List<String> keys = new java.util.ArrayList<String>();
        for (AsrModels.Language l : AsrModels.LANGUAGES) {
            View r = langRow(g, l);
            rows.add(r);
            keys.add((l.fa + " " + l.en + " " + l.base).toLowerCase(java.util.Locale.US));
        }
        search.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence a, int b, int c, int d) {}
            @Override public void onTextChanged(CharSequence a, int b, int c, int d) {}
            @Override public void afterTextChanged(android.text.Editable e) {
                String q = e.toString().trim().toLowerCase(java.util.Locale.US);
                for (int i = 0; i < rows.size(); i++) rows.get(i).setVisibility(q.isEmpty() || keys.get(i).contains(q) ? View.VISIBLE : View.GONE);
            }
        });
        g = Ios.section(col, null, Lang.t("اگه فایل مدل (.tzf یا .tzf.gz) رو جای دیگه دانلود کردی، از اینجا اضافه‌ش کن."));
        Ios.row(g, "km_s_add", Ios.BLUE, Lang.t("افزودن مدل از فایل"), null, null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*");
                try {
                    AppLock.keepOpenForPicker();
                } catch (Throwable ignored) {
                }
                try {
                    startActivityForResult(i, 41);
                } catch (Throwable t) {
                    Toast.makeText(AsrActivity.this, String.valueOf(t.getMessage()), Toast.LENGTH_SHORT).show();
                }
            }
        });
        storage = Ios.value(this, "");
        Ios.row(g, "km_s_database", Ios.GRAY, Lang.t("حجم مدل‌ها روی گوشی"), null, storage, null);
        updateStorage();

        // try it
        g = Ios.section(col, Lang.t("امتحان کن"), null);
        testBox(g);

        // files
        g = Ios.section(col, Lang.t("فایل صوتی به متن"), null);
        Ios.row(g, "km_s_upload", Ios.ORANGE, Lang.t("انتخاب فایل صوتی یا ویدیو"), Lang.t("ویس، آهنگ، ضبط جلسه یا فیلم"), null, new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(AsrActivity.this, TranscribeActivity.class).putExtra("pick", true));
            }
        });

        // accuracy
        g = Ios.section(col, Lang.t("دقت و سرعت"), Lang.t("«بیشترین دقت» هر جمله رو بعد از تموم شدن یه بار دیگه با دقت کامل می‌خونه؛ روی گوشی‌های جدید فرقی تو سرعت حس نمی‌شه."));
        choice(g, "km_s_bolt", Ios.ORANGE, "دقت", "km_asr_beam", "4",
                new String[]{"1", "2", "4", "8"}, new String[]{"سریع", "متعادل", "بیشترین دقت", "حداکثر (کند)"});
        choice(g, "km_s_smartphone", Ios.BLUE, "تعداد هسته‌ها", "km_asr_threads", "auto",
                new String[]{"auto", "1", "2", "4"}, new String[]{"خودکار", "۱", "۲", "۴"});
        sw(g, "km_s_timelapse", Ios.GREEN, "حالت کم‌مصرف", "برای گوشی‌های قدیمی؛ متن زنده کمتر به‌روز می‌شه", "km_asr_lowcpu", false, null);
        choice(g, "km_s_database", Ios.GRAY, "نگه داشتن مدل در حافظه", "km_asr_keep", "60",
                new String[]{"30", "60", "300", "always"}, new String[]{"۳۰ ثانیه", "۱ دقیقه", "۵ دقیقه", "همیشه"});

        // recording
        g = Ios.section(col, Lang.t("ضبط"), null);
        choice(g, "km_s_timer", Ios.PURPLE, "توقف خودکار بعد از سکوت", "km_asr_silence", "8",
                new String[]{"0", "4", "8", "15", "30"}, new String[]{"هیچ‌وقت", "۴ ثانیه", "۸ ثانیه", "۱۵ ثانیه", "۳۰ ثانیه"});
        sw(g, "km_s_volume_up", Ios.TEAL, "کاهش نویز", "نویز محیط با ابزار خود گوشی کم می‌شه", "km_asr_ns", true, null);

        // text
        g = Ios.section(col, Lang.t("متن"), Lang.t("همه‌ی اصلاح‌ها آفلاین و همون لحظه انجام می‌شه."));
        sw(g, "km_s_space_bar", Ios.BLUE, "اصلاح نیم‌فاصله", "«کردهاند» ← «کرده‌اند»، «کتابها» ← «کتاب‌ها»", "km_asr_zwnj", true, null);
        sw(g, "km_s_text_fields", Ios.INDIGO, "علامت‌های فارسی", "، ؟ ؛ به‌جای , ? ;", "km_asr_fapunct", true, null);
        sw(g, "km_s_counter", Ios.ORANGE, "اعداد فارسی", "۱۲۳ به‌جای 123", "km_asr_fadigits", false, null);
        sw(g, "km_s_auto_awesome", Ios.PINK, "حذف «اِ» و «اوم»", "صداهای مکث از متن حذف می‌شن", "km_asr_fillers", true, null);
        sw(g, "km_s_delete_sweep", Ios.RED, "حذف کلمه‌های تکراری", "«من من می‌خوام» ← «من می‌خوام»", "km_asr_dedupe", false, null);
        sw(g, "km_s_view_agenda", Ios.GREEN, "پاراگراف‌بندی متن‌های طولانی", "برای فایل‌ها؛ متن بلند به پاراگراف تقسیم می‌شه", "km_asr_para", true, null);
        sw(g, "km_s_match_case", Ios.SKY, "دستورهای صوتی", "«نقطه»، «ویرگول»، «خط بعد»، «پاک کن»، «بفرست»، «شکلک خنده»…", "km_voice_commands", true, null);

        // credits
        TextView c = Ui.text(this, Lang.t("موتور گفتار: tinyasr از dkaraush (GPL-3.0) – همون موتوری که تلگرام استفاده می‌کنه. مدل‌های «شنوا» از Reza2kn و «لمبالو» از lombalo (GPL-3.0)."), 12, Ios.fg2(this), false);
        c.setPadding(Ui.dp(this, 18), Ui.dp(this, 18), Ui.dp(this, 18), 0);
        c.setGravity(Lang.en() ? Gravity.LEFT : Gravity.RIGHT);
        col.addView(c);
    }

    private void info(LinearLayout g, String icon, String title, String sub) {
        LinearLayout r = Ios.row(g, icon, Ios.TEAL, title, sub, null, null);
        TextView s = r.findViewWithTag("sub");
        if (s != null) s.setMaxLines(4);
    }

    // ------------------------------------------------------------------ rows
    private void sw(LinearLayout g, String icon, int color, String title, String sub, final String key, final boolean def, final Runnable after) {
        final boolean engine = "km_voice_engine".equals(key);
        boolean on = engine ? "kelk".equals(sp.getString(key, "kelk")) : sp.getBoolean(key, def);
        final Switch s = Ios.toggle(this, on, new CompoundButton.OnCheckedChangeListener() {
            @Override public void onCheckedChanged(CompoundButton b, boolean v) {
                if (engine) sp.edit().putString(key, v ? "kelk" : "system").apply();
                else sp.edit().putBoolean(key, v).apply();
                if (after != null) after.run();
            }
        });
        LinearLayout r = Ios.row(g, icon, color, Lang.t(title), sub == null ? null : Lang.t(sub), s, null);
        r.setTag("asr:" + key);
        Ios.bindRowToSwitch(r, s);
    }

    private void choice(LinearLayout g, String icon, int color, final String title, final String key, final String def, final String[] vals, final String[] labels) {
        String cur = sp.getString(key, def);
        int idx = 0;
        for (int i = 0; i < vals.length; i++) if (vals[i].equals(cur)) idx = i;
        final TextView v = Ios.value(this, Lang.t(labels[idx]));
        final String[] tl = new String[labels.length];
        for (int i = 0; i < labels.length; i++) tl[i] = Lang.t(labels[i]);
        LinearLayout r = Ios.row(g, icon, color, Lang.t(title), null, v, new View.OnClickListener() {
            @Override public void onClick(View x) {
                String c2 = sp.getString(key, def);
                int at = 0;
                for (int i = 0; i < vals.length; i++) if (vals[i].equals(c2)) at = i;
                Ui.show(new AlertDialog.Builder(AsrActivity.this).setTitle(Lang.t(title)).setSingleChoiceItems(tl, at, new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface d, int w) {
                        sp.edit().putString(key, vals[w]).apply();
                        v.setText(tl[w]);
                        d.dismiss();
                    }
                }));
            }
        });
        r.setTag("asr:" + key);
    }

    private void modelRow(LinearLayout g, final AsrModels.Model m) {
        final TextView pill = Ui.text(this, "", 13.5f, 0xFFFFFFFF, true);
        pill.setGravity(Gravity.CENTER);
        pill.setPadding(Ui.dp(this, 16), Ui.dp(this, 7), Ui.dp(this, 16), Ui.dp(this, 7));
        pill.setMinWidth(Ui.dp(this, 84));
        pill.setTag("asr:pill:" + m.id);
        pill.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                tapModel(m);
            }
        });
        String sub = (m.note().isEmpty() ? "" : m.note() + " · ") + AsrModels.mb(m.custom ? AsrModels.modelFile(this, m.id).length() : m.bytes);
        LinearLayout r = Ios.row(g, null, 0, m.title(), sub, pill, new View.OnClickListener() {
            @Override public void onClick(View v) {
                tapModel(m);
            }
        });
        r.setTag("asr:model:" + m.id);
        TextView s = r.findViewWithTag("sub");
        addPill(m.id, pill);
        if (s != null) subs.put(m.id, s);
        paint(m);
    }

    private void addPill(String id, TextView p) {
        java.util.List<TextView> l = pills.get(id);
        if (l == null) pills.put(id, l = new java.util.ArrayList<TextView>());
        l.add(p);
    }

    private View langRow(LinearLayout g, final AsrModels.Language l) {
        final AsrModels.Model m = AsrModels.find(this, l.model);
        final TextView pill = Ui.text(this, "", 13.5f, 0xFFFFFFFF, true);
        pill.setGravity(Gravity.CENTER);
        pill.setPadding(Ui.dp(this, 16), Ui.dp(this, 7), Ui.dp(this, 16), Ui.dp(this, 7));
        pill.setMinWidth(Ui.dp(this, 84));
        pill.setTag("asr:pill:" + l.base);
        pill.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                tapModel(m);
            }
        });
        final boolean hasV = l.variants.length > 0;
        String title = l.title() + (hasV ? "  ⌄" : "");
        final LinearLayout r = Ios.row(g, null, 0, title, langSub(l, m), pill, new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (hasV) pickVariant(v, l, m);
                else tapModel(m);
            }
        });
        r.setTag("asr:lang:" + l.base);
        addPill(m.id, pill);
        paint(m);
        return r;
    }

    private String langSub(AsrModels.Language l, AsrModels.Model m) {
        String s = AsrModels.mb(m.bytes);
        if (l.variants.length > 0) s = AsrModels.variantName(AsrModels.variant(this, l)) + " · " + s;
        return s;
    }

    private void pickVariant(final View row, final AsrModels.Language l, final AsrModels.Model m) {
        android.widget.PopupMenu pm = new android.widget.PopupMenu(this, row, Lang.en() ? Gravity.LEFT : Gravity.RIGHT);
        String cur = AsrModels.variant(this, l);
        for (int i = 0; i < l.variants.length; i++) {
            android.view.MenuItem it = pm.getMenu().add(0, i, i, Lang.en() ? l.variants[i][2] : l.variants[i][1]);
            it.setCheckable(true);
            it.setChecked(l.variants[i][0].equals(cur));
        }
        pm.getMenu().setGroupCheckable(0, true, true);
        pm.setOnMenuItemClickListener(new android.widget.PopupMenu.OnMenuItemClickListener() {
            @Override public boolean onMenuItemClick(android.view.MenuItem it) {
                AsrModels.setVariant(AsrActivity.this, l, l.variants[it.getItemId()][0]);
                TextView s = row.findViewWithTag("sub");
                if (s != null) s.setText(langSub(l, m));
                return true;
            }
        });
        pm.show();
    }

    private void paint(AsrModels.Model m) {
        java.util.List<TextView> ps = pills.get(m.id);
        if (ps == null) return;
        for (TextView p : ps) paintPill(m, p);
    }

    private void paintPill(AsrModels.Model m, TextView p) {
        int accent = Ios.accent(this);
        long[] pr = AsrModels.progress(m.id);
        if (AsrModels.downloading(m.id)) {
            int pct = pr == null || pr[1] <= 0 ? 0 : (int) Math.min(99, pr[0] * 100 / pr[1]);
            p.setText(Lang.digits(pct + "٪"));
            p.setTextColor(accent);
            p.setBackground(Ui.round(Ui.alpha(accent, 0x22), Ui.dp(this, 18)));
        } else if (AsrModels.installed(this, m.id)) {
            AsrModels.Model d = AsrModels.defaultModel(this);
            boolean def = d != null && d.id.equals(m.id);
            p.setText(Lang.t(def ? "✓ پیش‌فرض" : "نصب شده"));
            p.setTextColor(def ? accent : Ios.fg2(this));
            p.setBackground(Ui.round(def ? Ui.alpha(accent, 0x22) : 0x00000000, Ui.dp(this, 18)));
        } else {
            p.setText(Lang.t("دانلود"));
            p.setTextColor(0xFFFFFFFF);
            p.setBackground(Ui.ripple(Ui.round(accent, Ui.dp(this, 18)), 0x33FFFFFF));
        }
    }

    private void tapModel(final AsrModels.Model m) {
        if (AsrModels.downloading(m.id)) {
            Ui.show(new AlertDialog.Builder(this).setMessage(Lang.t("دانلود متوقف بشه؟"))
                    .setPositiveButton(Lang.t("توقف"), new DialogInterface.OnClickListener() {
                        @Override public void onClick(DialogInterface d, int w) {
                            AsrModels.cancel(m.id);
                            paint(m);
                        }
                    }).setNegativeButton(Lang.t("ادامه"), null));
            return;
        }
        if (!AsrModels.installed(this, m.id)) {
            if (!AsrEngine.available()) {
                Toast.makeText(this, Lang.t("این گوشی پشتیبانی نمی‌شه"), Toast.LENGTH_SHORT).show();
                return;
            }
            AsrModels.download(this, m.id);
            paint(m);
            return;
        }
        String[] items = {Lang.t("استفاده به‌عنوان پیش‌فرض"), Lang.t("حذف از گوشی")};
        Ui.show(new AlertDialog.Builder(this).setTitle(m.title()).setItems(items, new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                if (w == 0) sp.edit().putString(AsrModels.PREF_DEFAULT, m.id).apply();
                else AsrModels.delete(AsrActivity.this, m.id);
                for (AsrModels.Model x : AsrModels.all(AsrActivity.this)) paint(x);
                updateStorage();
            }
        }));
    }

    private void updateStorage() {
        if (storage != null) storage.setText(AsrModels.mb(AsrModels.usedBytes(this)));
    }

    @Override public void onProgress(String id, long done, long total, boolean finished, String error) {
        AsrModels.Model m = AsrModels.find(this, id);
        if (m == null) return;
        if (finished && error != null && !"cancel".equals(error)) {
            Toast.makeText(this, Lang.t("دانلود نشد") + ": " + error, Toast.LENGTH_LONG).show();
        } else if (finished && error == null) {
            Toast.makeText(this, m.title() + " " + Lang.t("آماده‌ست"), Toast.LENGTH_SHORT).show();
        }
        for (AsrModels.Model x : AsrModels.all(this)) paint(x);
        TextView s = subs.get(id);
        if (s != null && !finished && total > 0) s.setText(AsrModels.mb(done) + " / " + AsrModels.mb(total));
        else if (s != null && finished) s.setText((m.note().isEmpty() ? "" : m.note() + " · ") + AsrModels.mb(m.bytes));
        updateStorage();
    }

    // ------------------------------------------------------------------ try it
    private void testBox(LinearLayout g) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        int p = Ui.dp(this, 16);
        box.setPadding(p, Ui.dp(this, 4), p, Ui.dp(this, 12));
        testText = Ui.text(this, Lang.t("روی دکمه بزن و یه چیزی بگو…"), 16, Ios.fg(this), false);
        testText.setTag("asr:testtext");
        testText.setMinHeight(Ui.dp(this, 90));
        testText.setPadding(p, p, p, p);
        testText.setTextIsSelectable(true);
        testText.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        testText.setBackground(Ui.round(Ui.alpha(Ios.accent(this), 0x14), Ui.dp(this, 20)));
        box.addView(testText, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        testStatus = Ui.text(this, "", 12.5f, Ios.fg2(this), false);
        testStatus.setPadding(Ui.dp(this, 6), Ui.dp(this, 8), Ui.dp(this, 6), Ui.dp(this, 8));
        testStatus.setGravity(Gravity.CENTER);
        box.addView(testStatus);
        LinearLayout btns = new LinearLayout(this);
        btns.setGravity(Gravity.CENTER);
        testBtn = pillBtn(Lang.t("شروع"), true);
        testBtn.setTag("asr:test");
        testBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                toggleTest();
            }
        });
        TextView copy = pillBtn(Lang.t("کپی"), false);
        copy.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (testBuf.length() == 0) return;
                android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                cm.setPrimaryClip(android.content.ClipData.newPlainText("text", testBuf.toString()));
                Toast.makeText(AsrActivity.this, Lang.t("کپی شد"), Toast.LENGTH_SHORT).show();
            }
        });
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f);
        lp.setMargins(Ui.dp(this, 4), 0, Ui.dp(this, 4), 0);
        btns.addView(testBtn, lp);
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(0, Ui.dp(this, 46), 1f);
        lp2.setMargins(Ui.dp(this, 4), 0, Ui.dp(this, 4), 0);
        btns.addView(copy, lp2);
        box.addView(btns);
        g.addView(box);
    }

    private TextView pillBtn(String s, boolean main) {
        int accent = Ios.accent(this);
        TextView t = Ui.text(this, s, 15, main ? 0xFFFFFFFF : accent, true);
        t.setGravity(Gravity.CENTER);
        t.setBackground(Ui.ripple(Ui.round(main ? accent : Ui.alpha(accent, 0x22), Ui.dp(this, 23)), 0x33FFFFFF));
        return t;
    }

    private void toggleTest() {
        if (testDict != null) {
            testDict.stop();
            testStatus.setText(Lang.t("در حال نوشتن…"));
            return;
        }
        if (Build.VERSION.SDK_INT >= 23 && checkSelfPermission(android.Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{android.Manifest.permission.RECORD_AUDIO}, 42);
            return;
        }
        if (AsrModels.installedModels(this).isEmpty()) {
            testStatus.setText(Lang.t("اول یه مدل زبان دانلود کن"));
            return;
        }
        testBuf.setLength(0);
        testText.setText("");
        testStart = System.currentTimeMillis();
        String l = sp.getString("km_asr_lang", "auto");
        testDict = AsrEngine.get(this).dictate("auto".equals(l) ? null : l, new AsrEngine.Listener() {
            @Override public void onState(String state, String detail) {
                if ("loading".equals(state)) testStatus.setText(Lang.t("در حال آماده‌سازی مدل…"));
                else if ("listening".equals(state)) {
                    testStatus.setText(Lang.t("گوش می‌دم… صحبت کن"));
                    testBtn.setText(Lang.t("توقف"));
                } else testStatus.setText(state + (detail == null ? "" : " " + detail));
            }

            @Override public void onPartial(String text) {
                testText.setText(testBuf.length() == 0 ? text : testBuf + (text.isEmpty() ? "" : " " + text));
            }

            @Override public void onCommit(String text, String lang) {
                if (testBuf.length() > 0) testBuf.append(' ');
                testBuf.append(text);
                testText.setText(testBuf);
            }

            @Override public void onLevel(float level) {}

            @Override public void onLanguage(String lang, boolean sure) {
                testStatus.setText(Lang.t("زبان:") + " " + AsrModels.langName(lang));
            }

            @Override public void onEnd(String reason) {
                testDict = null;
                testBtn.setText(Lang.t("شروع"));
                long sec = (System.currentTimeMillis() - testStart) / 1000;
                testStatus.setText(Lang.digits(Lang.t("تموم شد") + " · " + sec + Lang.t(" ثانیه")));
            }
        });
    }

    @Override public void onRequestPermissionsResult(int code, String[] perms, int[] res) {
        if (code == 42 && res.length > 0 && res[0] == PackageManager.PERMISSION_GRANTED) toggleTest();
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != 41 || res != RESULT_OK || data == null || data.getData() == null) return;
        final android.net.Uri uri = data.getData();
        final String name = displayName(uri);
        Toast.makeText(this, Lang.t("در حال افزودن مدل…"), Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            @Override public void run() {
                final String err = AsrModels.importFrom(AsrActivity.this, uri, name);
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        Toast.makeText(AsrActivity.this, err == null ? Lang.t("مدل اضافه شد") : err, Toast.LENGTH_LONG).show();
                        build();
                    }
                });
            }
        }).start();
    }

    String displayName(android.net.Uri uri) {
        try {
            android.database.Cursor c = getContentResolver().query(uri, new String[]{android.provider.OpenableColumns.DISPLAY_NAME}, null, null, null);
            if (c != null) {
                try {
                    if (c.moveToFirst()) return c.getString(0);
                } finally {
                    c.close();
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }
}
