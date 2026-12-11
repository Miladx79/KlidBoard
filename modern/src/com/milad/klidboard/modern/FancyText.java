package com.milad.klidboard.modern;

import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.preference.PreferenceManager;
import android.text.InputType;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;

/**
 * Live "writing style": every typed character is turned into its styled Unicode twin before it is
 * committed (𝐁𝐨𝐥𝐝, 𝘐𝘵𝘢𝘭𝘪𝘤, 𝓢𝓬𝓻𝓲𝓹𝓽 …). Unicode only has these letters for Latin and digits, so
 * Persian gets the styles that really exist for it: کشیده (kashida), strike-through and dots.
 */
public final class FancyText {
    private FancyText() {}

    public static final String PREF = "km_fancy_style";
    public static final String[] NAMES = {"خاموش", "Bold", "Italic", "Bold Italic", "Sans Bold", "Sans Italic", "Script", "Gothic",
            "Double", "Mono", "Circled", "Squared", "Wide", "Small Caps", "خط‌خورده", "زیرخط", "کشیده", "ن.ق.ط.ه",
            "Fraktur", "Script", "Neg Circled", "Neg Squared", "Parenthesized", "Superscript", "Sans", "Sans Bold Italic",
            "اسلش‌خورده", "دو خط زیر", "ف ا ص ل ه"};
    /** true when the style also works on Persian letters */
    public static final boolean[] PERSIAN = {true, false, false, false, false, false, false, false,
            false, false, false, false, false, false, true, true, true, true,
            false, false, false, false, false, false, false, false,
            true, true, true};

    private static int sStyle = -1;

    public static int style(Context c) {
        if (sStyle < 0) sStyle = PreferenceManager.getDefaultSharedPreferences(c).getInt(PREF, 0);
        return sStyle;
    }

    public static void set(Context c, int s) {
        sStyle = s;
        PreferenceManager.getDefaultSharedPreferences(c).edit().putInt(PREF, s).apply();
    }

    /** Called by the keyboard for every typed character (KlidBoardMain commit paths). */
    public static String map(InputMethodService ims, String s) {
        try {
            int st = style(ims);
            if (st <= 0 || s == null || s.length() == 0) return s;
            EditorInfo ei = ims.getCurrentInputEditorInfo();
            if (ei != null) {
                int cls = ei.inputType & InputType.TYPE_MASK_CLASS;
                int var = ei.inputType & InputType.TYPE_MASK_VARIATION;
                if (cls == InputType.TYPE_CLASS_NUMBER || cls == InputType.TYPE_CLASS_PHONE || cls == InputType.TYPE_CLASS_DATETIME) return s;
                if (cls == InputType.TYPE_CLASS_TEXT && (var == InputType.TYPE_TEXT_VARIATION_PASSWORD
                        || var == InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD || var == InputType.TYPE_TEXT_VARIATION_WEB_PASSWORD
                        || var == InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS || var == InputType.TYPE_TEXT_VARIATION_URI
                        || var == InputType.TYPE_TEXT_VARIATION_WEB_EMAIL_ADDRESS)) return s;
            }
            if (st == 16 || st == 17 || st == 28) {
                InputConnection ic = ims.getCurrentInputConnection();
                CharSequence before = ic == null ? null : ic.getTextBeforeCursor(1, 0);
                char prev = before == null || before.length() == 0 ? 0 : before.charAt(before.length() - 1);
                return persian(st, prev, s);
            }
            return apply(st, s);
        } catch (Throwable t) {
            return s;
        }
    }

    // ------------------------------------------------------------------ Persian styles
    private static final String NON_JOIN_AFTER = "اآأإدذرزژوؤةٱ";

    static boolean isArabicLetter(char c) {
        return (c >= 0x0620 && c <= 0x064A) || (c >= 0x066E && c <= 0x06D3) || c == 0x06FF;
    }

    static boolean joinsForward(char c) {
        return isArabicLetter(c) && NON_JOIN_AFTER.indexOf(c) < 0 && c != 'ء';
    }

    static String persian(int st, char prev, String s) {
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (st == 16) {
                if (isArabicLetter(c) && joinsForward(prev) && c != 'ء') b.append("ـــ");
            } else if (st == 17) {
                if (isArabicLetter(c) && isArabicLetter(prev)) b.append('.');
            } else if (st == 28) {
                if (!Character.isWhitespace(c) && prev != 0 && !Character.isWhitespace(prev)) b.append(' ');
            }
            b.append(c);
            prev = c;
        }
        return b.toString();
    }

    // ------------------------------------------------------------------ Latin styles
    private static final String SMALL_CAPS = "ᴀʙᴄᴅᴇꜰɢʜɪᴊᴋʟᴍɴᴏᴘǫʀsᴛᴜᴠᴡxʏᴢ";
    private static final String SUPER_LO = "ᵃᵇᶜᵈᵉᶠᵍʰⁱʲᵏˡᵐⁿᵒᵖᑫʳˢᵗᵘᵛʷˣʸᶻ";
    private static final String SUPER_UP = "ᴬᴮᶜᴰᴱᶠᴳᴴᴵᴶᴷᴸᴹᴺᴼᴾᑫᴿˢᵀᵁⱽᵂˣʸᶻ";
    private static final String SUPER_DG = "⁰¹²³⁴⁵⁶⁷⁸⁹";

    /** Applies a style to a whole string (also used for the previews and "convert selection"). */
    public static String apply(int st, String s) {
        if (st == 16 || st == 17 || st == 28) return persian(st, (char) 0, s);
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); ) {
            int cp = s.codePointAt(i);
            i += Character.charCount(cp);
            b.append(one(st, cp));
        }
        return b.toString();
    }

    private static String cp(int c) {
        return new String(Character.toChars(c));
    }

    private static String one(int st, int c) {
        boolean up = c >= 'A' && c <= 'Z', lo = c >= 'a' && c <= 'z', dg = c >= '0' && c <= '9';
        int u = c - 'A', l = c - 'a', d = c - '0';
        switch (st) {
            case 1: return up ? cp(0x1D400 + u) : lo ? cp(0x1D41A + l) : dg ? cp(0x1D7CE + d) : cp(c);
            case 2: return up ? cp(0x1D434 + u) : lo ? (c == 'h' ? "ℎ" : cp(0x1D44E + l)) : cp(c);
            case 3: return up ? cp(0x1D468 + u) : lo ? cp(0x1D482 + l) : dg ? cp(0x1D7CE + d) : cp(c);
            case 4: return up ? cp(0x1D5D4 + u) : lo ? cp(0x1D5EE + l) : dg ? cp(0x1D7EC + d) : cp(c);
            case 5: return up ? cp(0x1D608 + u) : lo ? cp(0x1D622 + l) : cp(c);
            case 6: return up ? cp(0x1D4D0 + u) : lo ? cp(0x1D4EA + l) : cp(c);
            case 7: return up ? cp(0x1D56C + u) : lo ? cp(0x1D586 + l) : cp(c);
            case 8: {
                if (up) {
                    int k = "CHNPQRZ".indexOf(c);
                    if (k >= 0) return String.valueOf("ℂℍℕℙℚℝℤ".charAt(k));
                    return cp(0x1D538 + u);
                }
                return lo ? cp(0x1D552 + l) : dg ? cp(0x1D7D8 + d) : cp(c);
            }
            case 9: return up ? cp(0x1D670 + u) : lo ? cp(0x1D68A + l) : dg ? cp(0x1D7F6 + d) : cp(c);
            case 10: return up ? cp(0x24B6 + u) : lo ? cp(0x24D0 + l) : dg ? (d == 0 ? "⓪" : cp(0x2460 + d - 1)) : cp(c);
            case 11: return up ? cp(0x1F130 + u) : lo ? cp(0x1F130 + l) : cp(c);
            case 12: return c >= 0x21 && c <= 0x7E ? cp(0xFF01 + c - 0x21) : c == ' ' ? "\u3000" : cp(c);
            case 13: return lo ? String.valueOf(SMALL_CAPS.charAt(l)) : cp(c);
            case 14: return Character.isWhitespace(c) ? cp(c) : cp(c) + "\u0336";
            case 15: return Character.isWhitespace(c) ? cp(c) : cp(c) + "\u0332";
            case 18: {
                if (up) {
                    int k = "CHIRZ".indexOf(c);
                    if (k >= 0) return String.valueOf("ℭℌℑℜℨ".charAt(k));
                    return cp(0x1D504 + u);
                }
                return lo ? cp(0x1D51E + l) : cp(c);
            }
            case 19: {
                if (up) {
                    int k = "BEFHILMR".indexOf(c);
                    if (k >= 0) return String.valueOf("ℬℰℱℋℐℒℳℛ".charAt(k));
                    return cp(0x1D49C + u);
                }
                if (lo) {
                    int k = "ego".indexOf(c);
                    if (k >= 0) return String.valueOf("ℯℊℴ".charAt(k));
                    return cp(0x1D4B6 + l);
                }
                return cp(c);
            }
            case 20: return up ? cp(0x1F150 + u) : lo ? cp(0x1F150 + l) : dg ? (d == 0 ? "⓿" : cp(0x2776 + d - 1)) : cp(c);
            case 21: return up ? cp(0x1F170 + u) : lo ? cp(0x1F170 + l) : cp(c);
            case 22: return up ? cp(0x249C + u) : lo ? cp(0x249C + l) : dg && d > 0 ? cp(0x2474 + d - 1) : cp(c);
            case 23: return up ? String.valueOf(SUPER_UP.charAt(u)) : lo ? String.valueOf(SUPER_LO.charAt(l)) : dg ? String.valueOf(SUPER_DG.charAt(d)) : cp(c);
            case 24: return up ? cp(0x1D5A0 + u) : lo ? cp(0x1D5BA + l) : dg ? cp(0x1D7E2 + d) : cp(c);
            case 25: return up ? cp(0x1D63C + u) : lo ? cp(0x1D656 + l) : cp(c);
            case 26: return Character.isWhitespace(c) ? cp(c) : cp(c) + "\u0338";
            case 27: return Character.isWhitespace(c) ? cp(c) : cp(c) + "\u0333";
            default: return cp(c);
        }
    }
}
