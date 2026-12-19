package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

/**
 * 3.19 (asr): the offline speech models – what can be downloaded, what is on the phone, downloads with resume.
 * Models are tinyasr files (.tzf, int4 Zipformer2, ~35 MB each). The engine also needs three small helper files
 * (Silero VAD, tinylid language ID, tinypar paragraphs, ~6.5 MB together) that come with the first model.
 * Files live in files/asr/. Nothing is in the APK; the internet is used only when the user taps Download.
 */
public final class AsrModels {
    static final String TINYASR = "https://raw.githubusercontent.com/dkaraush/tinyasr/fe093cb214523821999dc66caca0a5ba0d87c07e/models/";
    static final String PREF_DEFAULT = "km_asr_model";      // model id used when auto-detect is off
    static final String PREF_AUTO = "km_asr_auto";           // auto-detect between the installed models
    static final String PREF_CUSTOM = "km_asr_custom";       // imported models: id|title|langs;...

    /** One downloadable model. */
    public static final class Model {
        public final String id, fa, en, langs, url, noteFa, noteEn;
        public final long bytes;
        public final boolean gz, persian, custom;

        Model(String id, String fa, String en, String langs, String url, long bytes, boolean gz, boolean persian, String noteFa, String noteEn, boolean custom) {
            this.id = id;
            this.fa = fa;
            this.en = en;
            this.langs = langs;
            this.url = url;
            this.bytes = bytes;
            this.gz = gz;
            this.persian = persian;
            this.noteFa = noteFa;
            this.noteEn = noteEn;
            this.custom = custom;
        }

        public String title() {
            return Lang.en() ? en : fa;
        }

        public String note() {
            return Lang.en() ? noteEn : noteFa;
        }

        public String[] langList() {
            return langs.split(",");
        }
    }

    /** Helper files (id, url, size). */
    static final String[][] SUPPORT = {
            {"vad", TINYASR + "silero_vad.onnx.gz", "1936861"},
            {"lid", TINYASR + "tinylid.bin.gz", "3878012"},
            {"par", TINYASR + "tinypar.tpar.gz", "714848"}};

    private static final List<Model> BUILTIN = new ArrayList<Model>();

    private static void off(String file, String fa, String en, String langs, long bytes) {
        BUILTIN.add(new Model(file, fa, en, langs, TINYASR + file + ".tzf.gz", bytes, true, false, "", "", false));
    }

    static {
        // Persian first: the official model and the community fine-tunes in the same format
        BUILTIN.add(new Model("fa", "فارسی", "Persian", "fa", TINYASR + "fa.tzf.gz", 35815700, true, true,
                "مدل اصلی (همونی که تلگرام استفاده می‌کنه) – پیشنهاد ما",
                "The main model (the one Telegram uses) – recommended", false));
        BUILTIN.add(new Model("en-fa", "فارسی + انگلیسی", "Persian + English", "en,fa", TINYASR + "en-fa.tzf.gz", 30111631, true, true,
                "برای وقتی که وسط فارسی انگلیسی هم می‌گی",
                "For speech that mixes Persian and English", false));
        BUILTIN.add(new Model("fa-shenava", "فارسی – شنوا ریزه ۱.۶", "Persian – Shenava Rizeh 1.6", "fa,en",
                "https://huggingface.co/Reza2kn/Shenava-Rizeh-v1.6/resolve/ba40e475ebb59484ef5ffbfdd7cb030848525e34/shenava-rizeh-v1.6.tzf",
                34619127, false, true, "آموزش‌دیده روی شعر و متن ادبی (Reza2kn)",
                "Fine-tuned on poetry and literary speech (Reza2kn)", false));
        BUILTIN.add(new Model("fa-lombalo", "فارسی – لمبالو", "Persian – Lombalo", "fa,en",
                "https://huggingface.co/lombalo/persian-lombalo/resolve/9c1657431fe71192a6e04d017cd11fd3cd75a010/en-fa.tzf",
                34619127, false, true, "آموزش‌دیده روی گفتار روزمره (lombalo)",
                "Fine-tuned on everyday speech (lombalo)", false));
        off("en-ru-uk", "انگلیسی، روسی، اوکراینی", "English, Russian, Ukrainian", "en,ru,uk", 33400935);
        off("en-es-it-pt", "انگلیسی، اسپانیایی، ایتالیایی، پرتغالی", "English, Spanish, Italian, Portuguese", "en,es,it,pt", 32201841);
        off("ar", "عربی", "Arabic", "ar,ar-EG,ar-Levantine,ar-Gulf,ar-IQ,ar-MA,ar-DZ,ar-TN,ar-LY,ar-SD,ar-YE,ar-MR", 31288207);
        off("tr-az", "ترکی استانبولی، آذربایجانی", "Turkish, Azerbaijani", "tr,az", 31313514);
        off("fr-de", "فرانسوی، آلمانی", "French, German", "fr,de", 32274593);
        off("ku", "کردی (کرمانجی، سورانی)", "Kurdish (Kurmanji, Sorani)", "ku-Kurmanji,ku-Sorani", 36787172);
        off("tg", "تاجیکی", "Tajik", "tg", 36742404);
        off("hi-mr-ur", "هندی، مراتی، اردو", "Hindi, Marathi, Urdu", "hi,hi-Deva,mr,mr-Deva,ur", 31845599);
        off("zh", "چینی", "Chinese", "zh-Hans,zh-Hant", 37248441);
        off("yue", "کانتونی", "Cantonese", "yue", 39728127);
        off("ja", "ژاپنی", "Japanese", "ja,ja-Hira,ja-Kana", 38764152);
        off("ko", "کره‌ای", "Korean", "ko", 37771646);
        off("he", "عبری", "Hebrew", "he", 37799563);
        off("el", "یونانی", "Greek", "el", 35845004);
        off("ka-hy", "گرجی، ارمنی", "Georgian, Armenian", "ka,hy", 36813389);
        off("kk-ky", "قزاقی، قرقیزی", "Kazakh, Kyrgyz", "kk,ky", 37766871);
        off("uz", "ازبکی", "Uzbek", "en,uz-Latn,uz-Latin-Russian,uz-Cyrl", 34192850);
        off("tk", "ترکمنی", "Turkmen", "tk", 36778359);
        off("tt-ba", "تاتاری، باشقیری", "Tatar, Bashkir", "tt,ba", 37754690);
        off("pl-cs-sk", "لهستانی، چکی، اسلواکی", "Polish, Czech, Slovak", "pl,cs,sk", 31813790);
        off("nl-sv-no-da-is-af", "هلندی، سوئدی، نروژی، دانمارکی، ایسلندی، آفریکانس", "Dutch, Swedish, Norwegian, Danish, Icelandic, Afrikaans", "nl,sv,no-Bokmål,no-Nynorsk,da,is,af", 38278216);
        off("hu-fi-et", "مجاری، فنلاندی، استونیایی", "Hungarian, Finnish, Estonian", "hu,fi,et", 37774766);
        off("lt-lv", "لیتوانیایی، لتونیایی", "Lithuanian, Latvian", "lt,lv", 36807639);
        off("ro-sq", "رومانیایی، آلبانیایی", "Romanian, Albanian", "ro,sq", 36809390);
        off("bg-sr-hr-bs-sl-mk", "بلغاری، صربی، کرواتی، بوسنیایی، اسلوونیایی، مقدونی", "Bulgarian, Serbian, Croatian, Bosnian, Slovenian, Macedonian", "bg,sr,sr_latn,hr,bs,sl,mk", 36792926);
        off("be", "بلاروسی", "Belarusian", "be", 36771925);
        off("id-ms", "اندونزیایی، مالایی", "Indonesian, Malay", "id,ms", 31307751);
        off("vi", "ویتنامی", "Vietnamese", "vi", 36794081);
        off("th-lo", "تایلندی، لائوسی", "Thai, Lao", "th,lo", 36804890);
        off("my", "برمه‌ای", "Burmese", "my", 35838550);
        off("en-km", "انگلیسی، خمری", "English, Khmer", "en,km", 30127841);
        off("mn", "مغولی", "Mongolian", "mn", 36715471);
        off("bn", "بنگالی", "Bengali", "bn", 35834382);
        off("gu-bn-pa-si-or-as", "گجراتی، بنگالی، پنجابی، سینهالی، اوریا، آسامی", "Gujarati, Bengali, Punjabi, Sinhala, Odia, Assamese", "gu,bn,pa,si,or,as", 38290793);
        off("ta-te-kn-ml", "تامیلی، تلوگو، کانارا، مالایالم", "Tamil, Telugu, Kannada, Malayalam", "ta,te,kn,ml", 38749394);
        off("am", "امهری", "Amharic", "am", 36730123);
    }


    // ------------------------------------------------------------------ languages (3.20, Telegram-style list)

    /** One spoken language: which model hears it, and its script / dialect variants (codes the model knows). */
    public static final class Language {
        public final String base, fa, en, model;
        public final String[][] variants; // {code, fa, en}

        Language(String base, String fa, String en, String model, String[][] variants) {
            this.base = base;
            this.fa = fa;
            this.en = en;
            this.model = model;
            this.variants = variants;
        }

        public String title() {
            return Lang.en() ? en : fa;
        }
    }

    public static final List<Language> LANGUAGES = new ArrayList<Language>();

    private static void lang(String base, String fa, String en, String model, String... v) {
        String[][] vs = new String[v.length / 3][];
        for (int i = 0; i + 2 < v.length; i += 3) vs[i / 3] = new String[]{v[i], v[i + 1], v[i + 2]};
        LANGUAGES.add(new Language(base, fa, en, model, vs));
    }

    static {
        lang("en", "انگلیسی", "English", "en-ru-uk");
        lang("ru", "روسی", "Russian", "en-ru-uk");
        lang("uk", "اوکراینی", "Ukrainian", "en-ru-uk");
        lang("ar", "عربی", "Arabic", "ar", "ar", "فصیح", "Standard", "ar-EG", "مصری", "Egyptian", "ar-Levantine", "شامی", "Levantine",
                "ar-Gulf", "خلیجی", "Gulf", "ar-IQ", "عراقی", "Iraqi", "ar-MA", "مغربی", "Moroccan", "ar-DZ", "الجزایری", "Algerian",
                "ar-TN", "تونسی", "Tunisian", "ar-LY", "لیبیایی", "Libyan", "ar-SD", "سودانی", "Sudanese", "ar-YE", "یمنی", "Yemeni",
                "ar-MR", "موریتانیایی", "Mauritanian");
        lang("tr", "ترکی استانبولی", "Turkish", "tr-az");
        lang("az", "ترکی آذربایجانی", "Azerbaijani", "tr-az");
        lang("ku", "کردی", "Kurdish", "ku", "ku-Sorani", "سورانی", "Sorani", "ku-Kurmanji", "کرمانجی", "Kurmanji");
        lang("tg", "تاجیکی", "Tajik", "tg");
        lang("ur", "اردو", "Urdu", "hi-mr-ur");
        lang("es", "اسپانیایی", "Spanish", "en-es-it-pt");
        lang("pt", "پرتغالی", "Portuguese", "en-es-it-pt");
        lang("it", "ایتالیایی", "Italian", "en-es-it-pt");
        lang("fr", "فرانسوی", "French", "fr-de");
        lang("de", "آلمانی", "German", "fr-de");
        lang("zh", "چینی", "Chinese", "zh", "zh-Hans", "ساده‌شده", "Simplified", "zh-Hant", "سنتی", "Traditional");
        lang("yue", "کانتونی", "Cantonese", "yue");
        lang("ja", "ژاپنی", "Japanese", "ja", "ja", "کانجی و کانا", "Kanji + Kana", "ja-Hira", "هیراگانا", "Hiragana", "ja-Kana", "کاتاکانا", "Katakana");
        lang("ko", "کره‌ای", "Korean", "ko");
        lang("hi", "هندی", "Hindi", "hi-mr-ur");
        lang("mr", "مراتی", "Marathi", "hi-mr-ur");
        lang("bn", "بنگالی", "Bengali", "bn");
        lang("id", "اندونزیایی", "Indonesian", "id-ms");
        lang("ms", "مالایی", "Malay", "id-ms");
        lang("vi", "ویتنامی", "Vietnamese", "vi");
        lang("th", "تایلندی", "Thai", "th-lo");
        lang("lo", "لائوسی", "Lao", "th-lo");
        lang("km", "خمری", "Khmer", "en-km");
        lang("my", "برمه‌ای", "Burmese", "my");
        lang("te", "تلوگو", "Telugu", "ta-te-kn-ml");
        lang("ta", "تامیلی", "Tamil", "ta-te-kn-ml");
        lang("kn", "کانارا", "Kannada", "ta-te-kn-ml");
        lang("ml", "مالایالم", "Malayalam", "ta-te-kn-ml");
        lang("pa", "پنجابی", "Punjabi", "gu-bn-pa-si-or-as");
        lang("si", "سینهالی", "Sinhala", "gu-bn-pa-si-or-as");
        lang("gu", "گجراتی", "Gujarati", "gu-bn-pa-si-or-as");
        lang("or", "اوریا", "Odia", "gu-bn-pa-si-or-as");
        lang("as", "آسامی", "Assamese", "gu-bn-pa-si-or-as");
        lang("am", "امهری", "Amharic", "am");
        lang("he", "عبری", "Hebrew", "he");
        lang("el", "یونانی", "Greek", "el");
        lang("hy", "ارمنی", "Armenian", "ka-hy");
        lang("ka", "گرجی", "Georgian", "ka-hy");
        lang("uz", "ازبکی", "Uzbek", "uz", "uz-Latn", "لاتین", "Latin", "uz-Latin-Russian", "مخلوط", "Mixed", "uz-Cyrl", "سیریلیک", "Cyrillic");
        lang("kk", "قزاقی", "Kazakh", "kk-ky");
        lang("ky", "قرقیزی", "Kyrgyz", "kk-ky");
        lang("tk", "ترکمنی", "Turkmen", "tk");
        lang("tt", "تاتاری", "Tatar", "tt-ba");
        lang("ba", "باشقیری", "Bashkir", "tt-ba");
        lang("mn", "مغولی", "Mongolian", "mn");
        lang("pl", "لهستانی", "Polish", "pl-cs-sk");
        lang("cs", "چکی", "Czech", "pl-cs-sk");
        lang("sk", "اسلواکی", "Slovak", "pl-cs-sk");
        lang("ro", "رومانیایی", "Romanian", "ro-sq");
        lang("sq", "آلبانیایی", "Albanian", "ro-sq");
        lang("hu", "مجاری", "Hungarian", "hu-fi-et");
        lang("fi", "فنلاندی", "Finnish", "hu-fi-et");
        lang("et", "استونیایی", "Estonian", "hu-fi-et");
        lang("nl", "هلندی", "Dutch", "nl-sv-no-da-is-af");
        lang("sv", "سوئدی", "Swedish", "nl-sv-no-da-is-af");
        lang("no", "نروژی", "Norwegian", "nl-sv-no-da-is-af", "no-Bokmål", "بوکمول", "Bokmål", "no-Nynorsk", "نینورسک", "Nynorsk");
        lang("da", "دانمارکی", "Danish", "nl-sv-no-da-is-af");
        lang("is", "ایسلندی", "Icelandic", "nl-sv-no-da-is-af");
        lang("af", "آفریکانس", "Afrikaans", "nl-sv-no-da-is-af");
        lang("sr", "صربی", "Serbian", "bg-sr-hr-bs-sl-mk", "sr", "سیریلیک", "Cyrillic", "sr_latn", "لاتین", "Latin");
        lang("bg", "بلغاری", "Bulgarian", "bg-sr-hr-bs-sl-mk");
        lang("hr", "کرواتی", "Croatian", "bg-sr-hr-bs-sl-mk");
        lang("bs", "بوسنیایی", "Bosnian", "bg-sr-hr-bs-sl-mk");
        lang("sl", "اسلوونیایی", "Slovenian", "bg-sr-hr-bs-sl-mk");
        lang("mk", "مقدونی", "Macedonian", "bg-sr-hr-bs-sl-mk");
        lang("be", "بلاروسی", "Belarusian", "be");
        lang("lt", "لیتوانیایی", "Lithuanian", "lt-lv");
        lang("lv", "لتونیایی", "Latvian", "lt-lv");
    }

    static String base(String code) {
        return code == null ? "" : code.split("[-_]")[0].toLowerCase(java.util.Locale.US);
    }

    public static Language language(String code) {
        String b = base(code);
        if (b.equals("fa")) return new Language("fa", "فارسی", "Persian", "fa", new String[0][]);
        for (Language l : LANGUAGES) if (l.base.equals(b)) return l;
        return null;
    }

    /** The chosen script / dialect for a language with variants (its first variant until one is picked). */
    public static String variant(Context c, Language l) {
        if (l == null || l.variants.length == 0) return l == null ? null : l.base;
        String v = PreferenceManager.getDefaultSharedPreferences(c).getString("km_asr_v_" + l.base, l.variants[0][0]);
        for (String[] x : l.variants) if (x[0].equals(v)) return v;
        return l.variants[0][0];
    }

    public static void setVariant(Context c, Language l, String code) {
        PreferenceManager.getDefaultSharedPreferences(c).edit().putString("km_asr_v_" + l.base, code).apply();
    }

    public static String variantName(String code) {
        Language l = language(code);
        if (l != null) for (String[] x : l.variants) if (x[0].equals(code)) return Lang.en() ? x[2] : x[1];
        return "";
    }

    /** The code {@code lang} (a base like "ku" or an exact code) has inside model {@code m}, or null when m can't hear it. */
    public static String resolve(Context c, Model m, String lang) {
        if (m == null || lang == null) return null;
        List<String> ls = java.util.Arrays.asList(m.langList());
        if (ls.contains(lang)) return lang;
        String b = base(lang);
        String v = variant(c, language(b));
        if (v != null && ls.contains(v)) return v;
        for (String x : ls) if (base(x).equals(b)) return x;
        return null;
    }

    private static final Map<String, String[]> NAMES = new HashMap<String, String[]>();

    static {
        String[][] n = {{"fa", "فارسی", "Persian"}, {"en", "انگلیسی", "English"}, {"ar", "عربی", "Arabic"}, {"tr", "ترکی", "Turkish"},
                {"az", "آذری", "Azerbaijani"}, {"ru", "روسی", "Russian"}, {"uk", "اوکراینی", "Ukrainian"}, {"de", "آلمانی", "German"},
                {"fr", "فرانسوی", "French"}, {"es", "اسپانیایی", "Spanish"}, {"it", "ایتالیایی", "Italian"}, {"pt", "پرتغالی", "Portuguese"},
                {"ku", "کردی", "Kurdish"}, {"tg", "تاجیکی", "Tajik"}, {"ur", "اردو", "Urdu"}, {"hi", "هندی", "Hindi"}, {"zh", "چینی", "Chinese"},
                {"ja", "ژاپنی", "Japanese"}, {"ko", "کره‌ای", "Korean"}, {"he", "عبری", "Hebrew"}, {"hy", "ارمنی", "Armenian"},
                {"ka", "گرجی", "Georgian"}, {"uz", "ازبکی", "Uzbek"}, {"tk", "ترکمنی", "Turkmen"}, {"kk", "قزاقی", "Kazakh"}, {"el", "یونانی", "Greek"},
                {"nl", "هلندی", "Dutch"}, {"sv", "سوئدی", "Swedish"}, {"pl", "لهستانی", "Polish"}, {"id", "اندونزیایی", "Indonesian"},
                {"vi", "ویتنامی", "Vietnamese"}, {"th", "تایلندی", "Thai"}, {"ro", "رومانیایی", "Romanian"}, {"bg", "بلغاری", "Bulgarian"},
                {"hu", "مجاری", "Hungarian"}, {"fi", "فنلاندی", "Finnish"}, {"bn", "بنگالی", "Bengali"}, {"be", "بلاروسی", "Belarusian"}};
        for (String[] r : n) NAMES.put(r[0], new String[]{r[1], r[2]});
    }

    /** "fa" -> «فارسی» / "Persian"; unknown codes stay as they are. */
    public static String langName(String code) {
        if (code == null) return "";
        String base = base(code);
        Language l = language(base);
        if (l != null) return l.title();
        String[] n = NAMES.get(base);
        return n == null ? code : (Lang.en() ? n[1] : n[0]);
    }

    // ------------------------------------------------------------------ files

    static File dir(Context c) {
        File d = new File(c.getFilesDir(), "asr");
        if (!d.isDirectory()) d.mkdirs();
        return d;
    }

    static File modelFile(Context c, String id) {
        return new File(dir(c), id + ".tzf");
    }

    static File supportFile(Context c, String id) {
        String name = "vad".equals(id) ? "silero_vad.onnx" : "lid".equals(id) ? "tinylid.bin" : "tinypar.tpar";
        return new File(dir(c), name);
    }

    public static List<Model> all(Context c) {
        List<Model> out = new ArrayList<Model>(BUILTIN);
        out.addAll(customs(c));
        return out;
    }

    static List<Model> customs(Context c) {
        List<Model> out = new ArrayList<Model>();
        String s = PreferenceManager.getDefaultSharedPreferences(c).getString(PREF_CUSTOM, "");
        for (String e : s.split(";")) {
            String[] p = e.split("\\|");
            if (p.length < 3 || p[0].isEmpty()) continue;
            out.add(new Model(p[0], p[1], p[1], p[2], "", modelFile(c, p[0]).length(), false, p[2].contains("fa"),
                    "از فایل اضافه شده", "Added from a file", true));
        }
        return out;
    }

    static void addCustom(Context c, String id, String title, String langs) {
        SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(c);
        StringBuilder b = new StringBuilder();
        for (Model m : customs(c)) if (!m.id.equals(id)) b.append(m.id).append('|').append(m.fa).append('|').append(m.langs).append(';');
        b.append(id).append('|').append(title.replace("|", " ").replace(";", " ")).append('|').append(langs).append(';');
        sp.edit().putString(PREF_CUSTOM, b.toString()).apply();
    }

    public static Model find(Context c, String id) {
        if (id == null) return null;
        for (Model m : all(c)) if (m.id.equals(id)) return m;
        return null;
    }

    public static boolean installed(Context c, String id) {
        return modelFile(c, id).length() > 1000000;
    }

    public static boolean supportReady(Context c) {
        for (String[] s : SUPPORT) if (supportFile(c, s[0]).length() < 1000) return false;
        return true;
    }

    public static List<Model> installedModels(Context c) {
        List<Model> out = new ArrayList<Model>();
        for (Model m : all(c)) if (installed(c, m.id)) out.add(m);
        return out;
    }

    /** The model to use when nothing else decides: the chosen one, else the first installed Persian one, else any. */
    public static Model defaultModel(Context c) {
        Model m = find(c, PreferenceManager.getDefaultSharedPreferences(c).getString(PREF_DEFAULT, "fa"));
        if (m != null && installed(c, m.id)) return m;
        List<Model> in = installedModels(c);
        for (Model x : in) if (x.persian) return x;
        return in.isEmpty() ? null : in.get(0);
    }

    /** Languages the installed models cover (base codes), in model order. */
    public static List<String> installedLangs(Context c) {
        // one entry per language, in the chosen script / dialect ("ku-Sorani", not both Kurdish models' codes)
        LinkedHashSet<String> bases = new LinkedHashSet<String>();
        for (Model m : installedModels(c)) for (String l : m.langList()) bases.add(base(l));
        List<String> out = new ArrayList<String>();
        for (String b : bases) {
            String v = null;
            for (Model m : installedModels(c)) {
                v = resolve(c, m, b);
                if (v != null) break;
            }
            out.add(v == null ? b : v);
        }
        return out;
    }

    /** Base codes of the installed languages (for language identification). */
    public static List<String> installedBases(Context c) {
        LinkedHashSet<String> bases = new LinkedHashSet<String>();
        for (Model m : installedModels(c)) for (String l : m.langList()) bases.add(base(l));
        return new ArrayList<String>(bases);
    }

    /** The installed model that should hear {@code lang}: the default one when it knows it, else the first that does. */
    public static Model modelFor(Context c, String lang) {
        Model d = defaultModel(c);
        if (d != null && resolve(c, d, lang) != null) return d;
        Language l = language(lang);
        if (l != null) {
            Model own = find(c, l.model);
            if (own != null && installed(c, own.id)) return own;
        }
        for (Model m : installedModels(c)) if (resolve(c, m, lang) != null) return m;
        return d;
    }

    public static long usedBytes(Context c) {
        long n = 0;
        File[] fs = dir(c).listFiles();
        if (fs != null) for (File f : fs) n += f.length();
        return n;
    }

    public static void delete(Context c, String id) {
        modelFile(c, id).delete();
        new File(dir(c), id + ".part").delete();
        AsrEngine.get(c).unloadIf(id);
    }

    public static String mb(long bytes) {
        return Lang.digits(String.format(java.util.Locale.US, "%.1f", bytes / 1048576.0)) + (Lang.en() ? " MB" : " مگ");
    }

    // ------------------------------------------------------------------ downloads

    public interface Listener {
        /** main thread; done=true with error==null: finished; error!=null: failed. */
        void onProgress(String id, long done, long total, boolean finished, String error);
    }

    private static final Map<String, Thread> RUNNING = new HashMap<String, Thread>();
    private static final Map<String, long[]> PROGRESS = new HashMap<String, long[]>();
    private static final List<Listener> LISTENERS = new ArrayList<Listener>();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    public static synchronized void addListener(Listener l) {
        if (!LISTENERS.contains(l)) LISTENERS.add(l);
    }

    public static synchronized void removeListener(Listener l) {
        LISTENERS.remove(l);
    }

    public static synchronized boolean downloading(String id) {
        return RUNNING.containsKey(id);
    }

    /** {done, total} of a running download, or null. */
    public static synchronized long[] progress(String id) {
        return PROGRESS.get(id);
    }

    private static void post(final String id, final long done, final long total, final boolean fin, final String err) {
        synchronized (AsrModels.class) {
            if (fin) {
                RUNNING.remove(id);
                PROGRESS.remove(id);
            } else PROGRESS.put(id, new long[]{done, total});
        }
        MAIN.post(new Runnable() {
            @Override public void run() {
                List<Listener> ls;
                synchronized (AsrModels.class) {
                    ls = new ArrayList<Listener>(LISTENERS);
                }
                for (Listener l : ls) {
                    try {
                        l.onProgress(id, done, total, fin, err);
                    } catch (Throwable ignored) {
                    }
                }
            }
        });
    }

    public static synchronized void cancel(String id) {
        Thread t = RUNNING.remove(id);
        PROGRESS.remove(id);
        if (t != null) t.interrupt();
    }

    /** Starts downloading a model (and the helper files when missing). */
    public static synchronized void download(final Context ctx, final String id) {
        final Model m = find(ctx, id);
        if (m == null || m.custom || RUNNING.containsKey(id)) return;
        final Context c = ctx.getApplicationContext();
        Thread t = new Thread(new Runnable() {
            @Override public void run() {
                try {
                    for (String[] s : SUPPORT) {
                        File f = supportFile(c, s[0]);
                        if (f.length() < 1000) fetch(c, s[1], true, f, null, 0, 0);
                        if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
                    }
                    boolean first = installedModels(c).isEmpty();
                    fetch(c, m.url, m.gz, modelFile(c, m.id), m.id, m.bytes, 0);
                    // a model that the engine can't read is no model
                    String err = AsrEngine.get(c).probe(m.id);
                    if (err != null) {
                        modelFile(c, m.id).delete();
                        post(id, 0, m.bytes, true, err);
                        return;
                    }
                    SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(c);
                    if (first || !installed(c, sp.getString(PREF_DEFAULT, "fa"))) sp.edit().putString(PREF_DEFAULT, m.id).apply();
                    post(id, m.bytes, m.bytes, true, null);
                } catch (InterruptedException e) {
                    post(id, 0, m.bytes, true, "cancel");
                } catch (Throwable e) {
                    post(id, 0, m.bytes, true, String.valueOf(e.getMessage() == null ? e.getClass().getSimpleName() : e.getMessage()));
                }
            }
        }, "asr-dl-" + id);
        RUNNING.put(id, t);
        PROGRESS.put(id, new long[]{0, m.bytes});
        t.start();
    }

    /** Downloads url into dest (gunzipped when gz), resuming a .part file; reports progress for {@code id}. */
    static void fetch(Context c, String url, boolean gz, File dest, String id, long expect, int redirects) throws Exception {
        File part = new File(dest.getParentFile(), dest.getName() + ".part");
        long have = part.length();
        HttpURLConnection con = (HttpURLConnection) new URL(url).openConnection();
        con.setConnectTimeout(20000);
        con.setReadTimeout(30000);
        con.setInstanceFollowRedirects(true);
        con.setRequestProperty("User-Agent", "KlidBoard");
        con.setRequestProperty("Accept-Encoding", "identity");
        if (have > 0) con.setRequestProperty("Range", "bytes=" + have + "-");
        int code = con.getResponseCode();
        if ((code == 301 || code == 302 || code == 303 || code == 307 || code == 308) && redirects < 5) {
            String loc = con.getHeaderField("Location");
            con.disconnect();
            if (loc == null) throw new Exception("HTTP " + code);
            fetch(c, new URL(new URL(url), loc).toString(), gz, dest, id, expect, redirects + 1);
            return;
        }
        boolean append = code == 206;
        if (code == 416) {
            append = true; // already complete
        } else if (code != 200 && code != 206) {
            con.disconnect();
            throw new Exception("HTTP " + code);
        }
        if (!append) have = 0;
        long len = con.getContentLength() > 0 ? con.getContentLengthLong() + have : expect;
        if (code != 416) {
            InputStream in = new BufferedInputStream(con.getInputStream(), 1 << 16);
            OutputStream out = new FileOutputStream(part, append);
            try {
                byte[] buf = new byte[1 << 16];
                long done = have, last = 0;
                int n;
                while ((n = in.read(buf)) > 0) {
                    if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
                    out.write(buf, 0, n);
                    done += n;
                    if (id != null && done - last > 256 * 1024) {
                        last = done;
                        post(id, done, len, false, null);
                    }
                }
            } finally {
                try {
                    out.close();
                } catch (Throwable ignored) {
                }
                try {
                    in.close();
                } catch (Throwable ignored) {
                }
                con.disconnect();
            }
        }
        File tmp = new File(dest.getParentFile(), dest.getName() + ".tmp");
        if (gz || looksGz(part)) {
            InputStream in = new GZIPInputStream(new BufferedInputStream(new FileInputStream(part), 1 << 16), 1 << 16);
            OutputStream out = new FileOutputStream(tmp);
            try {
                byte[] buf = new byte[1 << 16];
                int n;
                while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            } finally {
                out.close();
                in.close();
            }
            part.delete();
        } else if (!part.renameTo(tmp)) throw new Exception("rename");
        dest.delete();
        if (!tmp.renameTo(dest)) throw new Exception("rename");
    }

    static boolean looksGz(File f) {
        try {
            FileInputStream in = new FileInputStream(f);
            int a = in.read(), b = in.read();
            in.close();
            return a == 0x1f && b == 0x8b;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Copies a model the user picked (.tzf or .tzf.gz) into the app; returns null or an error. */
    static String importFrom(Context c, android.net.Uri uri, String name) {
        String id = "custom-" + Long.toString(System.currentTimeMillis() % 100000000L, 36);
        File dest = modelFile(c, id);
        File part = new File(dir(c), id + ".tzf.part");
        try {
            InputStream in = c.getContentResolver().openInputStream(uri);
            if (in == null) return "open";
            OutputStream out = new FileOutputStream(part);
            byte[] buf = new byte[1 << 16];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            out.close();
            in.close();
            File tmp = new File(dir(c), id + ".tzf.tmp");
            if (looksGz(part)) {
                InputStream g = new GZIPInputStream(new FileInputStream(part), 1 << 16);
                OutputStream o = new FileOutputStream(tmp);
                while ((n = g.read(buf)) > 0) o.write(buf, 0, n);
                o.close();
                g.close();
                part.delete();
            } else part.renameTo(tmp);
            tmp.renameTo(dest);
            String langs = AsrEngine.get(c).probeLangs(dest);
            if (langs == null) {
                dest.delete();
                return Lang.t("این فایل مدل گفتار نیست");
            }
            String title = name == null ? id : name.replaceAll("\\.(tzf|gz)$", "").replaceAll("\\.tzf$", "");
            addCustom(c, id, title, langs);
            return null;
        } catch (Throwable t) {
            part.delete();
            dest.delete();
            return String.valueOf(t.getMessage());
        }
    }
}
