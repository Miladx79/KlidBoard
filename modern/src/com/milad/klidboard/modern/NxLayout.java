package com.milad.klidboard.modern;

import android.content.Context;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.20 – the key layouts of Klid Board's own keyboard. A page is rows of keys; each key has a label, what it types,
 * a width in units (a row is 10 units for English, 12 for Persian, etc. – widths are normalised per row), a small
 * hint drawn in its corner and a list of alternatives for long-press.
 */
public final class NxLayout {
    // special codes
    public static final int SHIFT = -1, DEL = -2, ENTER = -3, SPACE = -4, SYM = -5, ABC = -6, LANG = -7, MORE_SYM = -8,
            ZWNJ = -9, EMOJI = -10, NUM_PAD = -11, LEFT = -12, RIGHT = -13, COMMA = -14, CLIP = -15;

    public static final class Key {
        public String label;
        /** what a tap types (null: a special key, see code). */
        public String text;
        public int code;
        public float w = 1f;
        public String hint;
        public String[] more;
        /** func keys get the darker key colour. */
        public boolean func;
        /** 3.23: Nokia-style multi-tap key: repeated taps cycle through these letters. */
        public String multi;
        /** 3.23: a key of the digit row above the letters («رنگ دوگانه‌ی کلیدها» can colour it like the side keys). */
        public boolean digitRow;
        /** Persistent popup panel opened on long-press (see {@link NxPopup}): 0 none, 1 multi (comma), 2 erab (period). */
        public int popupType;
        /** Special action triggered on long-press (e.g. {@link #NUM_PAD} on digit 3/۳). */
        public int longCode;
        // computed
        public float x, y, kw, kh;

        Key(String label, String text, int code) {
            this.label = label;
            this.text = text;
            this.code = code;
        }

        public boolean contains(float px, float py) {
            return px >= x && px < x + kw && py >= y && py < y + kh;
        }
    }

    public static final class Page {
        public final String id;
        public final List<List<Key>> rows = new ArrayList<List<Key>>();
        public boolean rtl;
        /** rows drawn at the width of a full row's key (centred, like the middle row of QWERTY) instead of stretched. */
        public final java.util.Set<Integer> centered = new java.util.HashSet<Integer>();

        Page(String id) {
            this.id = id;
        }

        public List<Key> all() {
            List<Key> out = new ArrayList<Key>();
            for (List<Key> r : rows) out.addAll(r);
            return out;
        }
    }

    // ------------------------------------------------------------------ builders

    static Key ch(String s) {
        return new Key(s, s, 0);
    }

    static Key sp(String label, int code, float w) {
        Key k = new Key(label, null, code);
        k.w = w;
        k.func = code != SPACE && code != COMMA;
        return k;
    }

    static List<Key> row(String chars) {
        List<Key> r = new ArrayList<Key>();
        for (String s : chars.split(" ")) if (!s.isEmpty()) r.add(ch(s));
        return r;
    }

    /** v3.19.0 parity: digit 3 / ۳ shows hint "12" and long-pressing it opens the number pad. */
    static void attachNumPadOn3(List<Key> numRow) {
        if (numRow == null) return;
        for (Key k : numRow) {
            if ("3".equals(k.label) || "۳".equals(k.label)) {
                k.hint = "12";
                k.longCode = NUM_PAD;
                break;
            }
        }
    }

    static void alt(List<Key> row, String label, String... more) {
        for (Key k : row) if (label.equals(k.label)) k.more = more;
    }

    static void hints(List<Key> row, String hints) {
        String[] h = hints.split(" ");
        for (int i = 0; i < row.size() && i < h.length; i++) {
            if (h[i].isEmpty() || h[i].equals("_")) continue;
            Key k = row.get(i);
            k.hint = h[i];
            String[] m = k.more;
            if (m == null) k.more = new String[]{h[i]};
            else {
                String[] n = new String[m.length + 1];
                n[0] = h[i];
                System.arraycopy(m, 0, n, 1, m.length);
                k.more = n;
            }
        }
    }

    static void setHint(List<Key> row, String label, String hint) {
        for (Key k : row) {
            if (!label.equals(k.label)) continue;
            k.hint = hint;
            if (k.more == null) k.more = new String[]{hint};
            else if (k.more.length == 0 || !hint.equals(k.more[0])) {
                String[] n = new String[k.more.length + 1];
                n[0] = hint;
                System.arraycopy(k.more, 0, n, 1, k.more.length);
                k.more = n;
            }
            return;
        }
    }

    /** The emoji face on the comma key: picking it opens the emoji panel instead of typing it. */
    public static final String EMOJI_MARK = "😊";

    static final String FA_DIG = "۱ ۲ ۳ ۴ ۵ ۶ ۷ ۸ ۹ ۰";

    public static final int SYM_PAGES = 6;

    /** Symbol page n (1..6): four rows, the 4th without its n/6 and ⌫ keys. From v3.19.0's six pages. */
    static String[] symRows(int n, boolean fa, boolean faDig) {
        switch (n) {
            case 1:
                return fa ? new String[]{faDig ? FA_DIG : EN_DIG, "+ × ÷ = ' ٪ £ € ﷼ ^", "! @ # $ / \\ & * ( )", "- _ \" : ؛ ، ؟"}
                        : new String[]{EN_DIG, "+ × ÷ = ' % £ € ¥ ^", "! @ # $ / \\ & * ( )", "- _ \" : ; , ?"};
            case 2:
                return new String[]{fa && faDig ? FA_DIG : EN_DIG, "` ~ \\ | < > { } [ ]", "¡ ° • ○ ● □ ■ © ® ™", "№ … ¤ 《 》 √ ¿"};
            case 3:
                return new String[]{fa && faDig ? FA_DIG : EN_DIG, "♥ ❤ ♡ ★ ☆ ✓ ✔ ✗ ✘ ☑", "✿ ❀ ☀ ☁ ☂ ☾ ✦ ✧ ♪ ♫", "☎ ✈ ⚡ ☕ ✂ ✎ ⚠"};
            case 4:
                return new String[]{fa && faDig ? FA_DIG : EN_DIG, "← → ↑ ↓ ↔ ⇐ ⇒ ➜ ➤ ↩", "「 」 『 』 【 】 « » ‹ ›", "❝ ❞ ‖ † ‡ § ∴"};
            case 5:
                return new String[]{"¹ ² ³ ⁴ ⁵ ⁶ ⁷ ⁸ ⁹ ⁰", "ⁿ ½ ⅓ ¼ ⅛ ⅔ ¾ ⅜ ⅝ ⅞", "‾ ≤ ≥ ≈ ≠ Ω ∆ ∑ ¶ ‴", "α β η ρ π θ µ"};
            default:
                return new String[]{FA_DIG, "ﷺ ﷴ ﷲ ﷻ ﷽ ۩ ۞ ۝ ﴾ ﴿", "ؖ ؗ ؕ ۘ ۙ ۜ ۡ ۢ ۚ ۗ", "؎ ؏ ࢪ ۖ ؋ ؍ ؞"};
        }
    }
    static final String EN_DIG = "1 2 3 4 5 6 7 8 9 0";

    static String toFa(String s) {
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) b.append(ch >= '0' && ch <= '9' ? (char) ('۰' + (ch - '0')) : ch);
        return b.toString();
    }

    /** 3.23 / 3.24.1: Persian layouts («چیدمان حروف فارسی»), with long-press letters. */
    public static final String[][] FA_LAYOUTS = {
            {"gboard", "گوگل (جی‌بورد، ۱۱/۱۱/۱۰)", "Gboard (11/11/10)"},
            {"isiri", "استاندارد ملی (ISIRI 9147 / کامپیوتر)", "Standard PC (ISIRI 9147)"},
            {"google", "گوگل (کلاسیک کلید بورد)", "Google (classic)"},
            {"samsung", "سامسونگ / قدیمی کلیدبورد (۱۰/۱۰/۷)", "Samsung / Old KlidBoard (10/10/7)"},
            {"sony", "سونی (۱۱/۱۱/۱۰)", "Sony (11/11/10)"},
            {"huawei", "هواوی (۱۰/۱۰/۹)", "Huawei (10/10/9)"},
            {"htc", "اچ‌تی‌سی (۱۰/۱۰/۸)", "HTC (10/10/8)"},
            {"phonetic", "آوایی (بر اساس QWERTY)", "Phonetic (QWERTY)"},
            {"t9", "گوشی‌های قدیمی نوکیا (چندضربه‌ای)", "Old Nokia (multi-tap)"}};

    /** 3.24.1: English layouts («چیدمان حروف انگلیسی»). */
    public static final String[][] EN_LAYOUTS = {
            {"qwerty", "QWERTY (استاندارد)", "QWERTY (standard)"},
            {"azerty", "AZERTY (فرانسوی / اروپا)", "AZERTY"},
            {"qwertz", "QWERTZ (آلمانی)", "QWERTZ"},
            {"dvorak", "Dvorak", "Dvorak"},
            {"colemak", "Colemak", "Colemak"},
            {"t9", "گوشی‌های قدیمی نوکیا (چندضربه‌ای)", "Old Nokia (multi-tap)"}};

    public static String faLayout(Context c) {
        return NxLook.sp(c).getString("nx_fa_layout", "gboard");
    }

    public static String enLayout(Context c) {
        return NxLook.sp(c).getString("nx_en_layout", "qwerty");
    }

    /** rows (letters) and per-letter extras "x:abc" for a layout; "+" = half-space key, "-" = ⌫. */
    static String[][] oldRows(String id) {
        switch (id) {
            case "isiri":
                return new String[][]{{"ض ص ث ق ف غ ع ه خ ح ج چ", "ش س ی ب ل ا ت ن م ک گ", "ظ ط ژ ز ر ذ د پ و -"},
                        {"ض:ڝ", "ص:ڞۻ", "ث:ݑٿٽ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼڠ", "ه:ةھہۀ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "چ:ڇڅڿݘ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ےئێيۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:إأءٵآ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:ݢݣݤڬڭڪك", "گ:ڱڲڳڴ", "ظ:ڟ", "ژ:ڙ", "ز:ڗݫ",
                                "ر:ڕࢪڔږ", "ذ:ڊڋڌڍڎڐ", "پ:ݐݒڀ", "و:ࢱۆؤۅۊۋۏ"}};
            case "phonetic":
                return new String[][]{{"ق و ع ر ت ی ژ ش ط پ", "ا س د ف گ ه ج ک ل", "ز خ چ غ ب ن م -"},
                        {"س:شص", "ش:صض", "ز:ذژظض", "ت:طث", "ط:ظث", "د:ذض", "ه:حةۀ", "ح:خ", "ق:غڧڨ", "ع:غ", "ک:كݢ",
                                "ا:آأإء", "و:ؤۆ", "ی:ئييى", "ب:پ", "پ:ث", "ج:چ", "چ:ح", "غ:ض"}};
            case "google":
                return new String[][]{{"ض ص ث ق ف غ ع ه خ ح ج", "ش س ی ب ل ا ت ن م ک گ", "ظ ط ژ ز ر ذ د پ و چ -"},
                        {"ض:ڝ", "ص:ڞۻ", "ث:ݑٿٽ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼ؏", "ه:ةھہۀ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ےئێيۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:إأءٵآ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:ݢݣݤڬڭڪك", "گ:ڱڲڳڴ", "ظ:ڟ", "ژ:ڙ", "ز:ڗݫ",
                                "ر:ڕࢪڔږ", "ذ:ڊڋڌڍڎڐ", "پ:ݐݒڀ", "و:ࢱۆؤۅۊۋۏ", "چ:ڇڅڿݘ"}};
            case "samsung":
                return new String[][]{{"ص ث ق ف ع ه خ ح ج چ", "ش س ی ب ل ا ت ن م پ", "+ ط ز ر د و ک گ -"},
                        {"ص:ضڝڞۻ", "ث:ݑٿٽ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "ع:غ؏ݟݞݝۼڠ", "ه:ةۀھہ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "چ:ڇڅڿݘ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ےئێيۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:آإأءٵ", "ت:ـٺټݓ", "ن:ݧݩڹںڽ", "م:ݥݦ", "پ:ݐݒڀ", "ط:ظڟ", "ز:ژڗڙݫ", "ر:ڕڔږࢪ",
                                "د:ذڊڋڌڍڎڐ", "و:ؤۆۅۊۋۏࢱ", "ک:ئكݢݣݤڬڭڪ", "گ:ءڱڲڳڴ"}};
            case "sony":
                return new String[][]{{"ض ص ق ف غ ع ه خ ح ج چ", "ش س ی ب ل ا ت ن م ک گ", "ژ ظ ط ز ر ذ د ث پ و -"},
                        {"ض:ڝ", "ص:ڞۻ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼڠ؏", "ه:ۀةھہ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "چ:ڇڅڿݘ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ئيےێۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:آإأءٵ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:كݢݣݤڬڭڪ", "گ:ڱڲڳڴ", "ژ:ڙ", "ظ:ڟ", "ز:ڗݫ",
                                "ر:ڔږࢪڕ", "ذ:ڊڋڌڍڎڐ", "ث:ݑٿٽ", "پ:ݐݒڀ", "و:ؤۆۅۊۋۏࢱ"}};
            case "huawei":
                return new String[][]{{"ض ص ق ف غ ع ه خ ح ج", "ش س ی ب ل ا ت ن م ک", "ظ ط د ز ر و چ پ گ -"},
                        {"ض:ڝ", "ص:ڞۻ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼڠ؏", "ه:ةھہۀ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "ش:ݜۺ", "س:ښڛݭ", "ی:ئيےێۍى",
                                "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:آإأءٵ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:كݢݣݤڬڭڪ", "ظ:ڟ", "د:ذڊڋڌڍڎڐ", "ز:ژڗڙݫ", "ر:ڕࢪڔږ",
                                "و:ؤࢱۆۅۊۋۏ", "چ:ڇڅڿݘ", "پ:ثݐݒڀݑٿٽ", "گ:ڱڲڳڴ"}};
            case "htc":
                return new String[][]{{"ص ق ف غ ع ه خ ح ج چ", "ش س ی ب ل ا ت ن م ک", "ط ز ر ذ د پ و گ -"},
                        {"ص:ضڝڞۻ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼ؏", "ه:ةھہۀ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "چ:ڇڅڿݘ", "ش:ݜۺ", "س:ښڛݭ", "ی:ئيےێۍى",
                                "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:آإأءٵ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:كئݢݣݤڬڭڪ", "ط:ظڟ", "ز:ژڗڙݫ", "ر:ڕࢪڔږ", "ذ:ڊڋڌڍڎڐ",
                                "پ:ثݐݒڀ", "و:ؤۅۊۋۏۆࢱ", "گ:ءڱڲڳڴ"}};
        }
        return null;
    }

    private static List<Key> oldRow(String chars, String[] extras) {
        List<Key> r = new ArrayList<Key>();
        for (String s : chars.split(" ")) {
            if (s.isEmpty()) continue;
            if (s.equals("-")) {
                r.add(sp("⌫", DEL, 1.5f));
                continue;
            }
            if (s.equals("+")) {
                Key z = sp("نیم", ZWNJ, 1.5f);
                z.func = true;
                z.more = new String[]{"‌", "َ", "ُ", "ِ", "ّ", "ً", "ٌ", "ٍ", "ْ", "ٔ", "ء"};
                r.add(z);
                continue;
            }
            Key k = ch(s);
            for (String e : extras) {
                if (e.startsWith(s + ":")) {
                    int[] cps = e.substring(s.length() + 1).codePoints().toArray();
                    String[] m = new String[cps.length];
                    for (int i = 0; i < cps.length; i++) m[i] = new String(Character.toChars(cps[i]));
                    k.more = m;
                }
            }
            r.add(k);
        }
        return r;
    }

    /** The Nokia Persian keypad: three letter groups a row, half-space / clipboard / ⌫ on the side. */
    private static void t9(Page p) {
        String[][] g = {{".،؟!", "بپتث", "اآأإؤئء"}, {"سشصض", "دذرزژ", "جچحخ"}, {"نوهی", "فقکگلم", "طظعغ"}};
        String[] labels = {".،؟!", "ب پ ت ث", "ا آ أ ئ", "س ش ص ض", "د ذ ر ز ژ", "ج چ ح خ", "ن و ه ی", "ف ق ک گ ل م", "ط ظ ع غ"};
        String[] dig = {"۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹"};
        for (int r = 0; r < 3; r++) {
            List<Key> row = new ArrayList<Key>();
            for (int c = 0; c < 3; c++) {
                String m = g[r][c];
                int[] cps = m.codePoints().toArray();
                Key k = new Key(labels[r * 3 + c], new String(Character.toChars(cps[0])), 0);
                k.multi = m;
                k.hint = dig[r * 3 + c];
                k.more = new String[]{dig[r * 3 + c], String.valueOf(r * 3 + c + 1)};
                k.w = 1.15f;
                row.add(k);
            }
            if (r == 0) {
                Key z = sp("نیم", ZWNJ, 0.8f);
                z.func = true;
                z.more = new String[]{"‌", "َ", "ُ", "ِ", "ّ", "ً", "ٌ", "ٍ", "ْ", "ٔ", "ء"};
                row.add(z);
            } else if (r == 1) row.add(sp("📋", CLIP, 0.8f));
            else row.add(sp("⌫", DEL, 0.8f));
            p.rows.add(row);
        }
    }

    /** The Nokia English keypad (matching original t9_en.xml). */
    private static void t9En(Page p, boolean up) {
        String[][] g = {{".,?!", "abc", "def"}, {"ghi", "jkl", "mno"}, {"pqrs", "tuv", "wxyz"}};
        String[] dig = {"1", "2", "3", "4", "5", "6", "7", "8", "9"};
        for (int r = 0; r < 3; r++) {
            List<Key> row = new ArrayList<Key>();
            for (int c = 0; c < 3; c++) {
                String m = up ? g[r][c].toUpperCase(java.util.Locale.US) : g[r][c];
                String lab = m.equals(".,?!") ? ".,?!" : m.toUpperCase(java.util.Locale.US);
                if (!up && !m.equals(".,?!")) lab = m;
                Key k = new Key(lab, m.substring(0, 1), 0);
                k.multi = m;
                k.hint = dig[r * 3 + c];
                k.more = new String[]{dig[r * 3 + c]};
                k.w = 1.15f;
                row.add(k);
            }
            if (r == 0) row.add(sp("⇧", SHIFT, 0.8f));
            else if (r == 1) row.add(sp("📋", CLIP, 0.8f));
            else row.add(sp("⌫", DEL, 0.8f));
            p.rows.add(row);
        }
    }

    /** Builds a page. kind: fa, fa_shift, en, en_shift, sym..sym6, fasym..fasym6, num, phone. */
    public static Page build(Context c, String kind, NxIme.Field field) {
        boolean numRow = NxLook.numberRow(c);
        boolean hints = NxLook.hints(c);
        boolean faDig = NxLook.persianDigits(c);
        Page p = new Page(kind);
        if (kind.equals("fa") || kind.equals("fa_shift")) {
            p.rtl = true;
            String lay = faLayout(c);
            boolean isT9 = kind.equals("fa") && lay.equals("t9");
            if (numRow && !isT9) {
                List<Key> n = row(faDig ? FA_DIG : EN_DIG);
                String[] other = (faDig ? EN_DIG : FA_DIG).split(" ");
                for (int i = 0; i < n.size(); i++) {
                    n.get(i).more = new String[]{other[i]};
                    n.get(i).digitRow = true;
                }
                attachNumPadOn3(n);
                p.rows.add(n);
            }
            if (isT9) {
                t9(p);
                List<Key> b = bottom(c, "fa", field);
                for (Key k : b) if (k.code == SPACE) k.more = faDig ? new String[]{"۰", "0"} : new String[]{"0", "۰"};
                p.rows.add(b);
                return p;
            }
            String[][] old = kind.equals("fa") ? oldRows(lay) : null;
            if (old != null) {
                // one of the selectable Persian layouts – the last row already carries ⌫ (and Samsung's half-space)
                String[] rr = old[0];
                List<Key> a = oldRow(rr[0], old[1]), b = oldRow(rr[1], old[1]), d = oldRow(rr[2], old[1]);
                if (!numRow && hints) {
                    String dh = faDig ? FA_DIG : EN_DIG;
                    if (a.size() >= 12) dh += " _ _";
                    else if (a.size() >= 11) dh += " _";
                    hints(a, dh);
                }
                if ("samsung".equals(lay) && hints) {
                    if (numRow) {
                        setHint(a, "ص", "ض");
                        setHint(a, "ع", "غ");
                        setHint(a, "ه", "ة");
                    }
                    setHint(b, "ی", "ے");
                    setHint(b, "ا", "آ");
                    setHint(b, "ت", "ـ");
                    setHint(d, "ط", "ظ");
                    setHint(d, "ز", "ژ");
                    setHint(d, "د", "ذ");
                    setHint(d, "و", "ؤ");
                    setHint(d, "ک", "ئ");
                    setHint(d, "گ", "ء");
                }
                p.rows.add(a);
                p.rows.add(b);
                if ("phonetic".equals(lay)) p.centered.add(p.rows.size() - 1);
                p.rows.add(d);
                p.rows.add(bottom(c, "fa", field));
                return p;
            }
            List<Key> r1, r2, r3;
            if (kind.equals("fa")) {
                // Gboard's Persian rows – 11 / 11 / 10 + ⌫, no shift (harakat: hold the half-space key)
                r1 = row("ض ص ث ق ف غ ع ه خ ح ج");
                r2 = row("ش س ی ب ل ا ت ن م ک گ");
                r3 = row("ظ ط ژ ز ر ذ د پ و چ");
                if (!numRow && hints) hints(r1, (faDig ? FA_DIG : EN_DIG) + " _");
                alt(r1, "ض", "ڝ");
                alt(r1, "ص", "ڞ", "ۻ");
                alt(r1, "ث", "ٽ");
                alt(r1, "ق", "ڧ", "ڨ");
                alt(r1, "غ", "ڠ", "ۼ");
                alt(r1, "ه", "ۀ", "ة", "هٔ", "ھ");
                alt(r1, "ح", "ځ");
                alt(r1, "خ", "ڂ");
                alt(r1, "ج", "ڃ", "ڄ");
                alt(r2, "ی", "ئ", "ي", "ى", "ے");
                alt(r2, "ا", "آ", "أ", "إ", "ء", "ٱ");
                alt(r2, "ک", "ك", "ڭ", "ڬ");
                alt(r2, "گ", "ڳ", "ڱ");
                alt(r2, "س", "ص", "ث", "ښ");
                alt(r2, "ل", "ڵ");
                alt(r2, "ب", "ٻ");
                alt(r3, "و", "ؤ", "ۆ", "ۊ");
                alt(r3, "ز", "ژ", "ذ", "ظ");
                alt(r3, "ر", "ڕ");
                alt(r3, "پ", "ڀ");
                alt(r3, "چ", "ڇ", "څ");
            } else {
                r1 = row("ْ ٌ ٍ ً ُ ِ َ ّ { } [ ]");
                r2 = row("ؤ ئ ي إ أ آ ة « » : ؛");
                r3 = row("ك ٓ ٰ ٔ ء < > ٬ ٫");
            }
            p.rows.add(r1);
            p.rows.add(r2);
            List<Key> r3f = new ArrayList<Key>();
            if (kind.equals("fa_shift")) {
                p.centered.add(p.rows.size() - 1);
                r3f.add(sp("⇧", SHIFT, 1.5f));
                r3f.addAll(r3);
                r3f.add(sp("⌫", DEL, 1.5f));
            } else {
                r3f.addAll(r3);
                r3f.add(sp("⌫", DEL, 1f));
            }
            p.rows.add(r3f);
            p.rows.add(bottom(c, "fa", field));
            return p;
        }
        if (kind.equals("en") || kind.equals("en_shift")) {
            boolean up = kind.equals("en_shift");
            String lay = enLayout(c);
            boolean isT9 = lay.equals("t9");
            if (numRow && !isT9) {
                List<Key> n = row(EN_DIG);
                String[] sup = "¹ ² ³ ⁴ ⁵ ⁶ ⁷ ⁸ ⁹ ⁰".split(" ");
                String[] fa = FA_DIG.split(" ");
                for (int i = 0; i < n.size(); i++) {
                    n.get(i).more = new String[]{fa[i], sup[i]};
                    n.get(i).digitRow = true;
                }
                attachNumPadOn3(n);
                p.rows.add(n);
            }
            if (isT9) {
                t9En(p, up);
                List<Key> b = bottom(c, "en", field);
                for (Key k : b) if (k.code == SPACE) k.more = new String[]{"0", "۰"};
                p.rows.add(b);
                return p;
            }
            List<Key> r1, r2, r3;
            boolean centerR2 = true;
            if ("azerty".equals(lay)) {
                r1 = row("a z e r t y u i o p");
                r2 = row("q s d f g h j k l m");
                r3 = row("w x c v b n");
                centerR2 = false;
            } else if ("qwertz".equals(lay)) {
                r1 = row("q w e r t z u i o p");
                r2 = row("a s d f g h j k l");
                r3 = row("y x c v b n m");
            } else if ("dvorak".equals(lay)) {
                r1 = row("' , . p y f g c r l");
                r2 = row("a o e u i d h t n s");
                r3 = row("q j k x b m w v z");
                centerR2 = false;
            } else if ("colemak".equals(lay)) {
                r1 = row("q w f p g j l u y ;");
                r2 = row("a r s t d h n e i o");
                r3 = row("z x c v b k m");
                centerR2 = false;
            } else {
                r1 = row("q w e r t y u i o p");
                r2 = row("a s d f g h j k l");
                r3 = row("z x c v b n m");
            }
            for (List<Key> r : new List[]{r1, r2, r3}) {
                alt(r, "e", "é", "è", "ê", "ë", "ē", "€");
                alt(r, "u", "ú", "ù", "û", "ü", "ū");
                alt(r, "i", "í", "ì", "î", "ï", "ī");
                alt(r, "o", "ó", "ò", "ô", "ö", "õ", "ø", "œ");
                alt(r, "y", "ý", "ÿ");
                alt(r, "t", "þ");
                alt(r, "r", "®");
                alt(r, "a", "á", "à", "â", "ä", "ã", "å", "æ");
                alt(r, "s", "ß", "ś", "š", "$");
                alt(r, "d", "ð");
                alt(r, "g", "ğ");
                alt(r, "l", "ł");
                alt(r, "c", "ç", "ć", "č", "©");
                alt(r, "n", "ñ", "ń");
                alt(r, "z", "ž", "ź", "ż");
                alt(r, "'", "\"", "`");
                alt(r, ";", ":", "!");
                alt(r, ",", ";", "?");
                alt(r, ".", ":", "!");
            }
            if (hints) {
                if (!numRow) hints(r1, EN_DIG);
                if (!"dvorak".equals(lay) && !"colemak".equals(lay)) {
                    hints(r2, "@ # $ % & - + ( ) _");
                    hints(r3, "* \" ' : ; ! ?");
                }
            }
            if (up) for (List<Key> r : new List[]{r1, r2, r3}) for (Key k : r) {
                if (k.label.length() == 1 && Character.isLetter(k.label.charAt(0))) {
                    k.label = k.label.toUpperCase(java.util.Locale.US);
                    k.text = k.text.toUpperCase(java.util.Locale.US);
                }
                if (k.more != null) for (int i = 0; i < k.more.length; i++) k.more[i] = k.more[i].toUpperCase(java.util.Locale.US);
            }
            p.rows.add(r1);
            p.rows.add(r2);
            if (centerR2) p.centered.add(p.rows.size() - 1);
            List<Key> r3f = new ArrayList<Key>();
            r3f.add(sp("⇧", SHIFT, 1.5f));
            r3f.addAll(r3);
            r3f.add(sp("⌫", DEL, 1.5f));
            p.rows.add(r3f);
            p.rows.add(bottom(c, "en", field));
            return p;
        }
        if (kind.startsWith("sym") || kind.startsWith("fasym")) {
            // 3.22.1: the six symbol pages of the old keyboard (shapes, arrows, maths, Arabic signs…), each as tall as
            // the letters, so the keyboard no longer shrinks by a row on the symbol pages. n/6 key = next page.
            boolean fa = kind.startsWith("fa");
            String tail = kind.substring(fa ? 5 : 3);
            int n = tail.isEmpty() ? 1 : Math.max(1, Math.min(SYM_PAGES, Integer.parseInt(tail)));
            String[] rows = symRows(n, fa, faDig);
            List<Key> r1 = row(rows[0]), r2 = row(rows[1]), r3 = row(rows[2]);
            if (n == 1 || n == 6) {
                String[] other = ((n == 6 || (fa && faDig)) ? EN_DIG : FA_DIG).split(" ");
                for (int i = 0; i < r1.size() && i < other.length; i++) r1.get(i).more = new String[]{other[i]};
            }
            if (n <= 4 || n == 6) attachNumPadOn3(r1);
            List<List<Key>> all = new ArrayList<List<Key>>();
            all.add(r1);
            all.add(r2);
            all.add(r3);
            for (List<Key> r : all) {
                alt(r, "$", "€", "£", "¥", "﷼", "₿", "¢");
                alt(r, "﷼", "$", "€", "£", "¥", "₿");
                alt(r, "×", "÷", "±");
                alt(r, "!", "¡");
                alt(r, "(", "()", "[", "{", "<");
                alt(r, ")", "()", "]", "}", ">");
                alt(r, "[", "[]", "{", "(");
                alt(r, "{", "{}", "[", "(");
                alt(r, "<", "<>", "«", "《");
                alt(r, "«", "«»", "‹", "《");
                alt(r, "%", "‰", "٪");
                alt(r, "٪", "%", "‰");
                alt(r, "&", "§");
                alt(r, "♥", "❤️", "💕", "💖");
                alt(r, "★", "⭐", "✨", "🌟");
            }
            List<Key> r4 = new ArrayList<Key>();
            String pg = n + "/" + SYM_PAGES;
            if (fa && faDig) pg = toFa(pg);
            Key more = sp(pg, MORE_SYM, 1.5f);
            more.more = null;
            r4.add(more);
            r4.addAll(row(rows[3]));
            alt(r4, "\"", "“", "”", "„", "«", "»");
            alt(r4, "?", "¿", "؟");
            alt(r4, "؟", "?", "¿");
            alt(r4, "-", "–", "—", "·");
            r4.add(sp("⌫", DEL, 1.5f));
            boolean digitsFirst = n <= 4 || n == 6;
            // without the number row, keep digits + operators on page 1 so + × ÷ = % are never lost
            if (numRow || !digitsFirst || n == 1) p.rows.add(r1);
            p.rows.add(r2);
            p.rows.add(r3);
            p.rows.add(r4);
            p.rows.add(bottom(c, kind, field));
            return p;
        }
        // number pad (number / phone / date fields): 4 spacious rows with exact v3.19.0 right column (ABC/اب, Sym, ⌫, ↵)
        boolean phone = kind.equals("phone");
        String[] dig = (faDig && field != null && field.persian ? FA_DIG : EN_DIG).split(" ");
        String[] other = (dig[0].equals("1") ? FA_DIG : EN_DIG).split(" ");
        String abcLabel = "ABC/اب";
        if (phone) {
            String[] leftOps = {"+", "*", "#"};
            String[][] digs = {{dig[0], dig[1], dig[2]}, {dig[3], dig[4], dig[5]}, {dig[6], dig[7], dig[8]}};
            String[][] oths = {{other[0], other[1], other[2]}, {other[3], other[4], other[5]}, {other[6], other[7], other[8]}};
            int[] rightCodes = {ABC, SYM, DEL};
            String[] rightLabels = {abcLabel, "Sym", "⌫"};
            for (int rIdx = 0; rIdx < 3; rIdx++) {
                List<Key> rw = new ArrayList<Key>();
                Key op = ch(leftOps[rIdx]);
                op.func = true;
                op.w = 0.78f;
                rw.add(op);
                for (int cIdx = 0; cIdx < 3; cIdx++) {
                    Key dk = ch(digs[rIdx][cIdx]);
                    dk.w = 1.12f;
                    dk.more = new String[]{oths[rIdx][cIdx]};
                    rw.add(dk);
                }
                rw.add(sp(rightLabels[rIdx], rightCodes[rIdx], 0.86f));
                p.rows.add(rw);
            }
            List<Key> last = new ArrayList<Key>();
            Key spk = sp("␣", SPACE, 0.78f);
            spk.func = true;
            last.add(spk);
            Key dash = ch("-");
            dash.func = true;
            dash.w = 1.12f;
            dash.more = new String[]{"(", ")", ",", ";", "N", "W"};
            last.add(dash);
            Key z = ch(dig[9]);
            z.w = 1.12f;
            z.more = new String[]{other[9], "+", " "};
            last.add(z);
            Key dot = ch(".");
            dot.func = true;
            dot.w = 1.12f;
            dot.more = new String[]{",", "/"};
            last.add(dot);
            last.add(sp("↵", ENTER, 0.86f));
            p.rows.add(last);
            return p;
        }
        // exact v3.19.0 4x4 number pad (qwerty_x_number.xml)
        List<Key> nr1 = new ArrayList<Key>(), nr2 = new ArrayList<Key>(), nr3 = new ArrayList<Key>();
        for (int i = 0; i < 3; i++) {
            Key k1 = ch(dig[i]); k1.w = 1.15f; k1.more = new String[]{other[i]}; nr1.add(k1);
            Key k2 = ch(dig[i + 3]); k2.w = 1.15f; k2.more = new String[]{other[i + 3]}; nr2.add(k2);
            Key k3 = ch(dig[i + 6]); k3.w = 1.15f; k3.more = new String[]{other[i + 6]}; nr3.add(k3);
        }
        nr1.add(sp(abcLabel, ABC, 0.85f));
        nr2.add(sp("Sym", SYM, 0.85f));
        nr3.add(sp("⌫", DEL, 0.85f));
        p.rows.add(nr1);
        p.rows.add(nr2);
        p.rows.add(nr3);
        List<Key> last = new ArrayList<Key>();
        Key dot = ch(".");
        dot.func = true;
        dot.w = 1.15f;
        dot.more = new String[]{",", "/", ":"};
        last.add(dot);
        Key z = ch(dig[9]);
        z.w = 1.15f;
        z.more = new String[]{other[9], "+", " "};
        last.add(z);
        Key dash = ch("-");
        dash.func = true;
        dash.w = 1.15f;
        dash.more = new String[]{"+", "%", "(", ")"};
        last.add(dash);
        last.add(sp("↵", ENTER, 0.85f));
        p.rows.add(last);
        return p;
    }

    static List<Key> numRow(String a, String b, String c, String d) {
        List<Key> r = new ArrayList<Key>();
        r.add(ch(a));
        r.add(ch(b));
        r.add(ch(c));
        Key k = ch(d);
        k.func = true;
        r.add(k);
        return r;
    }

    /** The bottom row: ?123 · globe · comma · space · half-space (Persian) · period · enter. */
    static List<Key> bottom(Context c, String kind, NxIme.Field field) {
        boolean fa = kind.startsWith("fa");
        boolean sym = kind.contains("sym");
        List<Key> r = new ArrayList<Key>();
        r.add(sym ? sp(fa ? "الفبا" : "ABC", ABC, 1.5f) : sp(fa ? "؟۱۲۳" : "?123", SYM, 1.5f));
        boolean dom = NxLook.sp(c).getBoolean("mdomain", true);
        boolean email = dom && field != null && field.email, url = dom && field != null && field.url;
        Key comma;
        if (email && !fa) comma = ch("@");
        else if (url && !fa) comma = ch("/");
        else {
            comma = ch(fa ? "،" : ",");
            // like Gboard: hold (or slide up on) the comma for emoji; long-press opens persistent popup (v3.19.0)
            comma.more = fa ? new String[]{EMOJI_MARK, ",", "؛", ";"} : new String[]{EMOJI_MARK, "،", ";"};
            comma.hint = EMOJI_MARK;
            comma.popupType = NxPopup.TYPE_MULTI;
        }
        comma.func = true;
        android.content.SharedPreferences pr = NxLook.sp(c);
        // 3.23: the old «ردیف پایین» modes: 1 🌐 on the left, 2 🌐 by ↵, 3/4 the same with a wide space bar (the comma
        // moves into the period's long-press), 5 no 🌐 – swipe the space bar to switch language, 0 no 🌐 at all
        String mode = downRow(c);
        boolean globe = !mode.equals("5") && !mode.equals("0"), zw = pr.getBoolean("nx_zwnj_key", true);
        boolean globeRight = mode.equals("2") || mode.equals("4"), wide = mode.equals("3") || mode.equals("4");
        if (fa && !sym && "samsung".equals(faLayout(c)) && !"t9".equals(faLayout(c))) zw = false; // Samsung has it by the letters
        if (!pr.getBoolean("nx_comma_emoji", true) && comma.more != null && comma.more.length > 0 && EMOJI_MARK.equals(comma.more[0])) {
            comma.more = java.util.Arrays.copyOfRange(comma.more, 1, comma.more.length);
            comma.hint = null;
        }
        if (globe && !globeRight) r.add(sp("🌐", LANG, 1f));
        if (!wide) r.add(comma);
        // the space bar takes the room of any key the user switched off
        float spaceW = (fa && !sym ? 3.6f : 4.6f) + (globe ? 0 : 1f) + (fa && !sym && !zw ? 1f : 0) + (wide ? 1f : 0);
        Key space = sp(fa ? "فارسی" : "English", SPACE, spaceW);
        r.add(space);
        if (fa && !sym && zw) {
            Key z = sp("‌", ZWNJ, 1f);
            z.label = "نیم";
            z.func = true;
            z.more = new String[]{"‌", "َ", "ُ", "ِ", "ّ", "ً", "ٌ", "ٍ", "ْ", "ٔ", "ء"};
            r.add(z);
        }
        Key dot;
        if (url && !fa) {
            dot = ch(".com");
            dot.more = new String[]{".ir", ".org", ".net", ".io", "www."};
        } else {
            dot = ch(".");
            dot.more = fa ? new String[]{"؟", "!", "…", ":", "-", "_"} : new String[]{"?", "!", "…", ":", "-", "_", "/"};
            dot.popupType = NxPopup.TYPE_ERAB;
        }
        dot.func = true;
        if (wide && comma.text != null) {
            String[] m = dot.more == null ? new String[0] : dot.more;
            String[] n = new String[m.length + 1];
            n[0] = comma.text;
            System.arraycopy(m, 0, n, 1, m.length);
            dot.more = n;
        }
        r.add(dot);
        if (globe && globeRight) r.add(sp("🌐", LANG, 1f));
        r.add(sp("↵", ENTER, 1.5f));
        return r;
    }

    /** «ردیف پایین» mode (see bottom); before 3.23 only the 🌐 switch existed. */
    public static String downRow(Context c) {
        android.content.SharedPreferences pr = NxLook.sp(c);
        String m = pr.getString("nx_downrow", null);
        if (m == null) m = pr.getBoolean("nx_globe", true) ? "1" : "0";
        return m;
    }
}
