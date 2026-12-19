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
            ZWNJ = -9, EMOJI = -10, NUM_PAD = -11, LEFT = -12, RIGHT = -13, COMMA = -14;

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
    static final String EN_DIG = "1 2 3 4 5 6 7 8 9 0";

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
                for (int i = 0; i < n.size(); i++) n.get(i).more = new String[]{other[i]};
                p.rows.add(n);
            }
            List<Key> r1, r2, r3;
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
                for (int i = 0; i < n.size(); i++) n.get(i).more = new String[]{fa[i], sup[i]};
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
        if (kind.equals("sym") || kind.equals("fasym")) {
            boolean fa = kind.equals("fasym");
            p.rtl = fa;
            List<Key> d = row(fa && faDig ? FA_DIG : EN_DIG);
            String[] other = (fa && faDig ? EN_DIG : FA_DIG).split(" ");
            for (int i = 0; i < d.size(); i++) d.get(i).more = new String[]{other[i]};
            p.rows.add(d);
            List<Key> r2 = fa ? row("! ٬ ٫ ﷼ ٪ × ، * ) (") : row("@ # $ _ & - + ( ) /");
            if (fa) {
                alt(r2, "﷼", "$", "€", "£", "¥", "₿");
                alt(r2, "×", "÷", "±");
                alt(r2, "!", "¡");
            } else {
                alt(r2, "$", "€", "£", "¥", "﷼", "₿", "¢");
                alt(r2, "-", "–", "—", "_", "·");
                alt(r2, "+", "±");
                alt(r2, "(", "[", "{", "<");
                alt(r2, ")", "]", "}", ">");
                alt(r2, "&", "§");
            }
            p.rows.add(r2);
            List<Key> r3 = new ArrayList<Key>();
            r3.add(sp("=\\<", MORE_SYM, 1.5f));
            r3.addAll(fa ? row("؟ : ؛ « » - \" '") : row("* \" ' : ; ! ?"));
            alt(r3, "\"", "“", "”", "„", "«", "»");
            alt(r3, "'", "‘", "’", "‚");
            alt(r3, "?", "¿", "؟");
            alt(r3, "!", "¡");
            alt(r3, "*", "★", "†", "‡");
            r3.add(sp("⌫", DEL, 1.5f));
            p.rows.add(r3);
            p.rows.add(bottom(c, kind, field));
            return p;
        }
        if (kind.equals("sym2") || kind.equals("fasym2")) {
            p.rtl = kind.equals("fasym2");
            p.rows.add(row("~ ` | • √ π ÷ × ¶ ∆"));
            p.rows.add(row("£ ¢ € ¥ ^ ° = { } \\"));
            List<Key> r3 = new ArrayList<Key>();
            r3.add(sp("?123", SYM, 1.5f));
            r3.addAll(row("% © ® ™ ✓ [ ] <"));
            alt(r3, "%", "‰", "٪");
            alt(r3, "✓", "✔", "✗", "✘");
            r3.add(sp("⌫", DEL, 1.5f));
            p.rows.add(r3);
            p.rows.add(row("… → ← ↑ ↓ ♥ ★ ☺ ° ±"));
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
        boolean email = field != null && field.email, url = field != null && field.url;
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
        r.add(sp("🌐", LANG, 1f));
        r.add(comma);
        Key space = sp(fa ? "فارسی" : "English", SPACE, fa && !sym ? 3.6f : 4.6f);
        r.add(space);
        if (fa && !sym) {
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
        r.add(dot);
        r.add(sp("↵", ENTER, 1.5f));
        return r;
    }
}
