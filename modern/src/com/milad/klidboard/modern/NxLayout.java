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
        k.func = code != SPACE && code != COMMA && code != ZWNJ;
        return k;
    }

    static List<Key> row(String chars) {
        List<Key> r = new ArrayList<Key>();
        if (chars.contains("|")) {
            // 3.24: kaomoji rows – whole faces per key (they contain spaces)
            for (String s : chars.split("\\|")) if (!s.isEmpty()) r.add(ch(s.replace("\\\\", "\\")));
            return r;
        }
        for (String s : chars.split(" ")) if (!s.isEmpty()) r.add(ch(s));
        return r;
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

    /** The emoji face on the comma key: picking it opens the emoji panel instead of typing it. */
    public static final String EMOJI_MARK = "😊";

    static final String FA_DIG = "۱ ۲ ۳ ۴ ۵ ۶ ۷ ۸ ۹ ۰";

    public static final int SYM_PAGES = 14;

    /** Symbol page n (1..6): four rows, the 4th without its n/6 and ⌫ keys. From the old keyboard's six pages. */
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
            case 6:
                return new String[]{FA_DIG, "ﷺ ﷴ ﷲ ﷻ ﷽ ۩ ۞ ۝ ﴾ ﴿", "ؖ ؗ ؕ ۘ ۙ ۜ ۡ ۢ ۚ ۗ", "؎ ؏ ࢪ ۖ ؋ ؍ ؞"};
            // 3.24: eight more pages
            case 7: // money and maths
                return new String[]{"₿ ¢ ₽ ₹ ₩ ₺ ₴ ₦ ฿ ₱", "∞ ∫ ∂ ∇ ∏ ∈ ∉ ⊂ ⊃ ∩", "∪ ∧ ∨ ¬ ⊕ ⊗ ∝ ∠ ⊥ ≡", "‰ ′ ″ ∓ ∛ ℃ ℉"};
            case 8: // stars, flowers, chess, cards
                return new String[]{"✦ ✧ ✩ ✪ ✫ ✬ ✭ ✮ ✯ ✰", "❀ ❁ ❂ ❃ ❄ ❅ ❆ ❇ ❈ ❉", "♔ ♕ ♖ ♗ ♘ ♙ ♚ ♛ ♜ ♝", "♠ ♣ ♦ ♤ ♧ ♢ ♡"};
            case 9: // brackets and box lines
                return new String[]{"⟨ ⟩ ⌈ ⌉ ⌊ ⌋ 〔 〕 〖 〗", "〘 〙 〚 〛 ︵ ︶ ︷ ︸ ︹ ︺", "┌ ┐ └ ┘ ├ ┤ ┬ ┴ ┼ ─", "│ ═ ║ ╔ ╗ ╚ ╝"};
            case 10: // more arrows
                return new String[]{"⇦ ⇧ ⇨ ⇩ ⇄ ⇅ ⇆ ⇵ ↺ ↻", "➔ ➙ ➛ ➝ ➞ ➟ ➠ ➡ ➢ ➣", "⬅ ⬆ ⬇ ↖ ↗ ↘ ↙ ⤴ ⤵ ↪", "↫ ↬ ⇪ ⏎ ↯ ⇝ ⇜"};
            case 11: // signs and objects
                return new String[]{"☺ ☻ ☹ ♀ ♂ ⚤ ☮ ☯ ☪ ✡", "☘ ⚘ ⚜ ☠ ☢ ☣ ⚛ ⚕ ⚖ ⚔", "⌚ ⌛ ☏ ✉ ✍ ✏ ✒ ⌨ ✆ ✄", "♨ ⚓ ⚑ ⚐ ☄ ☃ ☼"};
            case 12: // shapes and shades
                return new String[]{"▲ △ ▼ ▽ ◀ ◁ ▶ ▷ ◆ ◇", "◈ ◉ ◎ ◐ ◑ ◒ ◓ ▣ ▤ ▥", "▦ ▧ ▨ ▩ ▪ ▫ ▬ ▭ ▮ ▯", "░ ▒ ▓ █ ▀ ▄ ▌"};
            case 13: // small letters and digits
                return new String[]{"ᵃ ᵇ ᶜ ᵈ ᵉ ᶠ ᵍ ʰ ⁱ ʲ", "ᵏ ˡ ᵐ ⁿ ᵒ ᵖ ʳ ˢ ᵗ ᵘ", "₀ ₁ ₂ ₃ ₄ ₅ ₆ ₇ ₈ ₉", "ᵛ ʷ ˣ ʸ ᶻ ₊ ₋"};
            default: // kaomoji (| separates), three a row so each face fits
                return new String[]{"(◕‿◕)|(^_^)|(╥_╥)", "(ಠ_ಠ)|ʕ•ᴥ•ʔ|¯\\_(ツ)_/¯", "( ͡° ͜ʖ ͡°)|(≧◡≦)|♡(ˊᵕˋ)", "(T_T)|(•‿•)|(っ˘ω˘ς)"};
        }
    }
    static final String EN_DIG = "1 2 3 4 5 6 7 8 9 0";

    static String toFa(String s) {
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) b.append(ch >= '0' && ch <= '9' ? (char) ('۰' + (ch - '0')) : ch);
        return b.toString();
    }

    /** 3.23: the Persian layouts of the old keyboard («چیدمان حروف»), with its long-press letters. */
    public static final String[][] FA_LAYOUTS = {
            {"gboard", "گوگل (جی‌بورد، جدید)", "Gboard (new)"},
            {"google", "گوگل (کلاسیک کلید بورد)", "Google (classic)"},
            {"samsung", "سامسونگ", "Samsung"},
            {"sony", "سونی", "Sony"},
            {"huawei", "هواوی", "Huawei"},
            {"htc", "اچ‌تی‌سی", "HTC"},
            {"t9", "گوشی‌های قدیمی نوکیا (چندضربه‌ای)", "Old Nokia (multi-tap)"}};

    public static String faLayout(Context c) {
        return NxLook.sp(c).getString("nx_fa_layout", "gboard");
    }

    /** rows (letters) and per-letter extras "x:abc" for an old layout; "+" = half-space key, "-" = ⌫. */
    static String[][] oldRows(String id) {
        switch (id) {
            case "google":
                return new String[][]{{"ض ص ث ق ف غ ع ه خ ح ج", "ش س ی ب ل ا ت ن م ک گ", "ظ ط ژ ز ر ذ د پ و چ -"},
                        {"ض:ڝ", "ص:ڞۻ", "ث:ݑٿٽ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "غ:ݟݞݝۼ؏", "ه:ةھہۀ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ےئێيۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:إأءٵآ", "ن:ݧݩڹںڽ", "م:ݥݦ", "ک:ݢݣݤڬڭڪك", "گ:ڱڲڳڴ", "ظ:ڟ", "ژ:ڙ", "ز:ڗݫ",
                                "ر:ڕࢪڔږ", "ذ:ڊڋڌڍڎڐ", "پ:ݐݒڀ", "و:ࢱۆؤۅۊۋۏ", "چ:ڇڅڿݘ"}};
            case "samsung":
                return new String[][]{{"ص ث ق ف ع ه خ ح ج چ", "ش س ی ب ل ا ت ن م پ", "+ ط ز ر د و ک گ -"},
                        {"ص:ضڝڞۻ", "ث:ݑٿٽ", "ق:ڧڨ", "ف:ڢڣڤڥڦ", "ع:غ؏ݟݞݝۼڠ", "ه:ۀةھہ", "خ:ڂݗ", "ح:ځ", "ج:ڃڄ", "چ:ڇڅڿݘ", "ش:ݜۺ", "س:ښڛݭ",
                                "ی:ئيےێۍى", "ب:ݔٮٻݕٹ", "ل:ڵݪڷڸڶ", "ا:آإأءٵ", "ن:ݧݩڹںڽ", "م:ݥݦ", "پ:ݐݒڀ", "ط:ظڟ", "ز:ژڗڙݫ", "ر:ڕڔږࢪ",
                                "د:ذڊڋڌڍڎڐ", "و:ؤۆۅۊۋۏࢱ", "ک:كئݢݣݤڬڭڪ", "گ:ءڱڲڳڴ"}};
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

    /** The Nokia keypad: three letter groups a row, half-space / clipboard / ⌫ on the side. */
    private static void t9(Page p) {
        String[][] g = {{".،؟!", "بپتث", "اآأإؤيء"}, {"سشصض", "دذرزژ", "جچحخ"}, {"نوهی", "فقکگلم", "طظعغ"}};
        String[] dig = {"۱", "۲", "۳", "۴", "۵", "۶", "۷", "۸", "۹"};
        for (int r = 0; r < 3; r++) {
            List<Key> row = new ArrayList<Key>();
            for (int c = 0; c < 3; c++) {
                String m = g[r][c];
                StringBuilder lab = new StringBuilder();
                int[] cps = m.codePoints().toArray();
                for (int i = 0; i < cps.length && i < 4; i++) lab.append(i > 0 ? " " : "").append(Character.toChars(cps[i]));
                Key k = new Key(lab.toString(), new String(Character.toChars(cps[0])), 0);
                k.multi = m;
                k.hint = dig[r * 3 + c];
                k.more = new String[]{dig[r * 3 + c], String.valueOf(r * 3 + c + 1)};
                k.w = 1.15f;
                row.add(k);
            }
            if (r == 0) {
                Key z = sp("نیم", ZWNJ, 0.8f);
                z.more = new String[]{"‌", "َ", "ُ", "ِ", "ّ", "ً", "ٌ", "ٍ", "ْ"};
                row.add(z);
            } else if (r == 1) row.add(sp("📋", CLIP, 0.8f));
            else row.add(sp("⌫", DEL, 0.8f));
            p.rows.add(row);
        }
    }

    /** Builds a page. kind: fa, fa_shift, en, en_shift, sym, sym2, fasym, fasym2, num, phone. */
    public static Page build(Context c, String kind, NxIme.Field field) {
        boolean numRow = NxLook.numberRow(c);
        boolean hints = NxLook.hints(c);
        boolean faDig = NxLook.persianDigits(c);
        Page p = new Page(kind);
        if (kind.equals("fa") || kind.equals("fa_shift")) {
            p.rtl = true;
            if (numRow) {
                List<Key> n = row(faDig ? FA_DIG : EN_DIG);
                String[] other = (faDig ? EN_DIG : FA_DIG).split(" ");
                for (int i = 0; i < n.size(); i++) {
                    n.get(i).more = new String[]{other[i]};
                    n.get(i).digitRow = true;
                }
                p.rows.add(n);
            }
            List<Key> r1, r2, r3;
            String lay = faLayout(c);
            if (kind.equals("fa") && lay.equals("t9")) {
                t9(p);
                p.rows.add(bottom(c, "fa", field));
                return p;
            }
            String[][] old = kind.equals("fa") ? oldRows(lay) : null;
            if (old != null) {
                // 3.23: one of the old keyboard's layouts – the last row already carries ⌫ (and Samsung's half-space)
                String[] rr = old[0];
                List<Key> a = oldRow(rr[0], old[1]), b = oldRow(rr[1], old[1]), d = oldRow(rr[2], old[1]);
                if (!numRow && hints) hints(a, (faDig ? FA_DIG : EN_DIG) + " _");
                p.rows.add(a);
                p.rows.add(b);
                p.rows.add(d);
                p.rows.add(bottom(c, "fa", field));
                return p;
            }
            if (kind.equals("fa")) {
                // 3.21: Gboard's Persian rows – 11 / 11 / 10 + ⌫, bigger keys, no shift (harakat: hold the half-space key)
                r1 = row("ض ص ث ق ف غ ع ه خ ح ج");
                r2 = row("ش س ی ب ل ا ت ن م ک گ");
                r3 = row("ظ ط ژ ز ر ذ د پ و چ");
                if (!numRow && hints) hints(r1, (faDig ? FA_DIG : EN_DIG) + " _");
                alt(r1, "ه", "ۀ", "ة", "هٔ");
                alt(r1, "ح", "ح");
                alt(r2, "ی", "ئ", "ي", "ى");
                alt(r2, "ا", "آ", "أ", "إ", "ء");
                alt(r2, "ک", "ك");
                alt(r2, "س", "ص", "ث");
                alt(r3, "و", "ؤ");
                alt(r3, "ز", "ژ", "ذ", "ظ");
                alt(r3, "ر", "ڕ");
                alt(r1, "ق", "ﻕ");
                alt(r1, "غ", "ﻍ");
            } else {
                r1 = row("ْ ٌ ٍ ً ُ ِ َ ّ ] [ } {");
                r2 = row("ؤ ئ ي إ أ آ ة » « : ؛");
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
            if (numRow) {
                List<Key> n = row(EN_DIG);
                String[] sup = "¹ ² ³ ⁴ ⁵ ⁶ ⁷ ⁸ ⁹ ⁰".split(" ");
                String[] fa = FA_DIG.split(" ");
                for (int i = 0; i < n.size(); i++) {
                    n.get(i).more = new String[]{fa[i], sup[i]};
                    n.get(i).digitRow = true;
                }
                p.rows.add(n);
            }
            List<Key> r1 = row("q w e r t y u i o p");
            List<Key> r2 = row("a s d f g h j k l");
            List<Key> r3 = row("z x c v b n m");
            alt(r1, "e", "é", "è", "ê", "ë", "ē", "€");
            alt(r1, "u", "ú", "ù", "û", "ü", "ū");
            alt(r1, "i", "í", "ì", "î", "ï", "ī");
            alt(r1, "o", "ó", "ò", "ô", "ö", "õ", "ø", "œ");
            alt(r1, "y", "ý", "ÿ");
            alt(r1, "t", "þ");
            alt(r1, "r", "®");
            alt(r2, "a", "á", "à", "â", "ä", "ã", "å", "æ");
            alt(r2, "s", "ß", "ś", "š", "$");
            alt(r2, "d", "ð");
            alt(r2, "g", "ğ");
            alt(r2, "l", "ł");
            alt(r3, "c", "ç", "ć", "č", "©");
            alt(r3, "n", "ñ", "ń");
            alt(r3, "z", "ž", "ź", "ż");
            if (hints) {
                if (!numRow) hints(r1, EN_DIG);
                hints(r2, "@ # $ % & - + ( )");
                hints(r3, "* \" ' : ; ! ?");
            }
            if (up) for (List<Key> r : new List[]{r1, r2, r3}) for (Key k : r) {
                k.label = k.label.toUpperCase(java.util.Locale.US);
                k.text = k.text.toUpperCase(java.util.Locale.US);
                if (k.more != null) for (int i = 0; i < k.more.length; i++) k.more[i] = k.more[i].toUpperCase(java.util.Locale.US);
            }
            p.rows.add(r1);
            p.rows.add(r2);
            p.centered.add(p.rows.size() - 1);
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
            List<List<Key>> all = new ArrayList<List<Key>>();
            all.add(r1);
            all.add(r2);
            all.add(r3);
            for (List<Key> r : all) {
                alt(r, "$", "€", "£", "¥", "﷼", "₿", "¢");
                alt(r, "﷼", "$", "€", "£", "¥", "₿");
                alt(r, "×", "÷", "±");
                alt(r, "!", "¡");
                alt(r, "(", "[", "{", "<");
                alt(r, ")", "]", "}", ">");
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
            // without the number row the letters have one row less – so do the symbols (the digits row stays on page 1)
            if (numRow || !digitsFirst) p.rows.add(r1);
            else if (n == 1) p.rows.add(r1);
            if (numRow || !digitsFirst || n != 1) p.rows.add(r2);
            p.rows.add(r3);
            p.rows.add(r4);
            p.rows.add(bottom(c, kind, field));
            return p;
        }
        // number pad (number / phone / date fields)
        boolean phone = kind.equals("phone");
        String[] dig = (faDig && field != null && field.persian ? FA_DIG : EN_DIG).split(" ");
        p.rows.add(numRow(dig[0], dig[1], dig[2], phone ? "+" : "-"));
        p.rows.add(numRow(dig[3], dig[4], dig[5], phone ? "*" : "."));
        p.rows.add(numRow(dig[6], dig[7], dig[8], phone ? "#" : ","));
        List<Key> last = new ArrayList<Key>();
        last.add(sp("ABC", ABC, 1f));
        Key z = ch(dig[9]);
        z.more = new String[]{dig[9].equals("0") ? "۰" : "0"};
        last.add(z);
        last.add(sp("␣", SPACE, 1f));
        last.add(sp("⌫", DEL, 1f));
        p.rows.add(last);
        List<Key> b = new ArrayList<Key>();
        b.add(sp("◀", LEFT, 1f));
        b.add(sp("▶", RIGHT, 1f));
        b.add(ch(phone ? "(" : "/"));
        b.add(sp("↵", ENTER, 1f));
        p.rows.add(b);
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
        r.add(sym ? sp(fa ? "الفبا" : "ABC", ABC, 1.5f) : sp(fa ? "۱۲۳؟" : "?123", SYM, 1.5f));
        boolean dom = NxLook.sp(c).getBoolean("mdomain", true);
        boolean email = dom && field != null && field.email, url = dom && field != null && field.url;
        Key comma;
        if (email && !fa) comma = ch("@");
        else if (url && !fa) comma = ch("/");
        else {
            comma = ch(fa ? "،" : ",");
            // like Gboard: hold (or slide up on) the comma for emoji
            comma.more = fa ? new String[]{EMOJI_MARK, ",", "؛", ";"} : new String[]{EMOJI_MARK, "،", ";"};
            comma.hint = EMOJI_MARK;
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
