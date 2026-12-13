package com.milad.klidboard.modern;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.inputmethodservice.InputMethodService;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import android.widget.Toast;

/** 3.11: the extra smart bar buttons (ideas from Samsung, SwiftKey, iOS, HeliBoard, FlorisBoard and Iranian keyboards). */
public final class BarActions {
    private BarActions() {}

    static void run(InputMethodService ims, View v, String key) {
        InputConnection ic = ims.getCurrentInputConnection();
        try {
            v.performHapticFeedback(android.view.HapticFeedbackConstants.KEYBOARD_TAP);
        } catch (Throwable ignored) {
        }
        if ("undo".equals(key)) Tools.ctrl(ims, KeyEvent.KEYCODE_Z, false);
        else if ("redo".equals(key)) Tools.ctrl(ims, KeyEvent.KEYCODE_Z, true);
        else if ("wleft".equals(key)) key(ic, KeyEvent.KEYCODE_DPAD_LEFT, KeyEvent.META_CTRL_ON);
        else if ("wright".equals(key)) key(ic, KeyEvent.KEYCODE_DPAD_RIGHT, KeyEvent.META_CTRL_ON);
        else if ("home".equals(key)) moveTo(ic, true);
        else if ("end".equals(key)) moveTo(ic, false);
        else if ("selword".equals(key)) selectWord(ic);
        else if ("delword".equals(key)) deleteWord(ic);
        else if ("pasteplain".equals(key)) pastePlain(ims, ic);
        else if ("calc".equals(key)) calc(ims, ic);
        else if ("digits".equals(key)) digits(ims, ic);
        else if ("qr".equals(key)) ToolsPanel.openPage("qr");
        else if ("zwnj".equals(key)) {
            if (ic != null) ic.commitText("\u200C", 1);
        } else if ("date".equals(key)) {
            if (ic != null) ic.commitText(Tools.todayJalali(), 1);
        } else if ("translate".equals(key)) TranslateBar.open(ims);
        else if ("esearch".equals(key)) EmojiSearch.open(ims);
        else if ("onehand".equals(key)) OneHand.toggle(v);
        else if ("incognito".equals(key)) {
            boolean on = !Modern.manualIncognito(ims);
            Modern.setManualIncognito(ims, on);
            v.setAlpha(on ? 1f : 0.85f);
            Lang.toast(ims, on ? "حالت ناشناس روشن شد" : "حالت ناشناس خاموش شد", Toast.LENGTH_SHORT).show();
        } else if ("theme".equals(key)) open(ims, "com.milad.klidboard.modern.ThemePicker");
        else if ("settings".equals(key)) open(ims, "com.milad.klidboard.customize.Perf");
        else if ("share".equals(key)) share(ims, ic);
        else if ("hide".equals(key)) ims.requestHideSelf(0);
        else if ("lockqi".equals(key)) {
            AppLock.lockAll();
            try {
                InfoPanel.closeIfSecret();
            } catch (Throwable ignored) {
            }
            Lang.toast(ims, AppLock.configured(ims) ? "قفل شد 🔒" : "اول از تنظیمات ← قفل و امنیت یه قفل بذار", Toast.LENGTH_SHORT).show();
        }
    }

    static void key(InputConnection ic, int code, int meta) {
        if (ic == null) return;
        long t = android.os.SystemClock.uptimeMillis();
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_DOWN, code, 0, meta));
        ic.sendKeyEvent(new KeyEvent(t, t, KeyEvent.ACTION_UP, code, 0, meta));
    }

    private static ExtractedText ext(InputConnection ic) {
        try {
            ExtractedTextRequest r = new ExtractedTextRequest();
            r.hintMaxChars = 100000;
            return ic.getExtractedText(r, 0);
        } catch (Throwable t) {
            return null;
        }
    }

    static void moveTo(InputConnection ic, boolean start) {
        if (ic == null) return;
        ExtractedText e = ext(ic);
        if (e != null && e.text != null) {
            int pos = start ? 0 : e.text.length();
            ic.setSelection(e.startOffset + pos, e.startOffset + pos);
        } else key(ic, start ? KeyEvent.KEYCODE_MOVE_HOME : KeyEvent.KEYCODE_MOVE_END, KeyEvent.META_CTRL_ON);
    }

    static boolean wordChar(char ch) {
        return Character.isLetterOrDigit(ch) || ch == '\u200C' || ch == '_' || Character.getType(ch) == Character.NON_SPACING_MARK;
    }

    static void selectWord(InputConnection ic) {
        if (ic == null) return;
        ExtractedText e = ext(ic);
        if (e == null || e.text == null) return;
        String s = e.text.toString();
        int cur = Math.max(0, Math.min(s.length(), e.selectionStart));
        int a = cur, b = cur;
        while (a > 0 && wordChar(s.charAt(a - 1))) a--;
        while (b < s.length() && wordChar(s.charAt(b))) b++;
        if (a == b && a > 0) { // just after a space: take the word before
            int x = a;
            while (x > 0 && !wordChar(s.charAt(x - 1))) x--;
            b = x;
            a = x;
            while (a > 0 && wordChar(s.charAt(a - 1))) a--;
        }
        ic.setSelection(e.startOffset + a, e.startOffset + b);
    }

    static void deleteWord(InputConnection ic) {
        if (ic == null) return;
        CharSequence sel = ic.getSelectedText(0);
        if (sel != null && sel.length() > 0) {
            ic.commitText("", 1);
            return;
        }
        CharSequence before = ic.getTextBeforeCursor(200, 0);
        if (before == null || before.length() == 0) return;
        String s = before.toString();
        int i = s.length();
        while (i > 0 && Character.isWhitespace(s.charAt(i - 1))) i--;
        if (i > 0 && !wordChar(s.charAt(i - 1))) i--;
        else while (i > 0 && wordChar(s.charAt(i - 1))) i--;
        ic.deleteSurroundingText(s.length() - i, 0);
    }

    static void pastePlain(Context c, InputConnection ic) {
        if (ic == null) return;
        try {
            ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0) {
                CharSequence t = cm.getPrimaryClip().getItemAt(0).coerceToText(c);
                if (t != null) ic.commitText(t.toString(), 1);
            }
        } catch (Throwable ignored) {
        }
    }

    static void share(InputMethodService ims, InputConnection ic) {
        if (ic == null) return;
        CharSequence t = ic.getSelectedText(0);
        if (t == null || t.length() == 0) {
            ExtractedText e = ext(ic);
            t = e == null ? null : e.text;
        }
        if (t == null || t.toString().trim().length() == 0) {
            Lang.toast(ims, "متنی برای اشتراک نیست", Toast.LENGTH_SHORT).show();
            return;
        }
        try {
            Intent s = new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, t.toString());
            ims.startActivity(Intent.createChooser(s, Lang.t("اشتراک‌گذاری")).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            ims.requestHideSelf(0);
        } catch (Throwable ignored) {
        }
    }

    static void open(InputMethodService ims, String cls) {
        try {
            ims.startActivity(new Intent().setClassName(ims, cls).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
            ims.requestHideSelf(0);
        } catch (Throwable ignored) {
        }
    }

    // ------------------------------------------------------------------ calculator
    /** Works on the selection, or on the expression just before the cursor: «۱۲×۳+۵» → «۱۲×۳+۵ = ۴۱». */
    static void calc(InputMethodService ims, InputConnection ic) {
        if (ic == null) return;
        CharSequence sel = ic.getSelectedText(0);
        String expr;
        boolean fromSel = sel != null && sel.length() > 0;
        if (fromSel) expr = sel.toString();
        else {
            CharSequence b = ic.getTextBeforeCursor(120, 0);
            String s = b == null ? "" : b.toString();
            int i = s.length();
            while (i > 0 && "0123456789۰۱۲۳۴۵۶۷۸۹٠١٢٣٤٥٦٧٨٩+-−*/×÷().,٫%^ =".indexOf(s.charAt(i - 1)) >= 0) i--;
            expr = s.substring(i);
        }
        String clean = expr.trim();
        if (clean.endsWith("=")) clean = clean.substring(0, clean.length() - 1).trim();
        if (clean.length() == 0) {
            Lang.toast(ims, "یه عبارت مثل ۱۲×۳+۵ بنویس بعد بزن", Toast.LENGTH_SHORT).show();
            return;
        }
        boolean fa = false;
        StringBuilder n = new StringBuilder();
        for (char ch : clean.toCharArray()) {
            if (ch >= '۰' && ch <= '۹') { n.append((char) ('0' + ch - '۰')); fa = true; }
            else if (ch >= '٠' && ch <= '٩') { n.append((char) ('0' + ch - '٠')); fa = true; }
            else if (ch == '×') n.append('*');
            else if (ch == '÷') n.append('/');
            else if (ch == '−') n.append('-');
            else if (ch == '٫') n.append('.');
            else if (ch != ',' && ch != ' ') n.append(ch);
        }
        double r;
        try {
            r = new Parser(n.toString()).parse();
        } catch (Throwable t) {
            Lang.toast(ims, "این عبارت حساب نشد", Toast.LENGTH_SHORT).show();
            return;
        }
        String out;
        if (Double.isNaN(r) || Double.isInfinite(r)) out = "∞";
        else if (r == Math.rint(r) && Math.abs(r) < 1e15) out = String.valueOf((long) r);
        else out = new java.math.BigDecimal(r).round(new java.math.MathContext(10)).stripTrailingZeros().toPlainString();
        if (fa) out = Tools.faDigits(out).replace('.', '٫');
        if (fromSel) ic.commitText(out, 1);
        else ic.commitText((expr.trim().endsWith("=") ? " " : " = ") + out, 1);
    }

    static final class Parser {
        private final String s;
        private int p;

        Parser(String s) {
            this.s = s;
        }

        double parse() {
            double v = expr();
            if (p != s.length()) throw new IllegalArgumentException();
            return v;
        }

        private double expr() {
            double v = term();
            while (p < s.length()) {
                char c = s.charAt(p);
                if (c == '+') { p++; v += term(); }
                else if (c == '-') { p++; v -= term(); }
                else break;
            }
            return v;
        }

        private double term() {
            double v = factor();
            while (p < s.length()) {
                char c = s.charAt(p);
                if (c == '*') { p++; v *= factor(); }
                else if (c == '/') { p++; v /= factor(); }
                else break;
            }
            return v;
        }

        private double factor() {
            double v = unary();
            if (p < s.length() && s.charAt(p) == '^') {
                p++;
                v = Math.pow(v, factor());
            }
            return v;
        }

        private double unary() {
            if (p < s.length() && s.charAt(p) == '-') { p++; return -unary(); }
            if (p < s.length() && s.charAt(p) == '+') { p++; return unary(); }
            double v;
            if (p < s.length() && s.charAt(p) == '(') {
                p++;
                v = expr();
                if (p >= s.length() || s.charAt(p) != ')') throw new IllegalArgumentException();
                p++;
            } else {
                int st = p;
                while (p < s.length() && (Character.isDigit(s.charAt(p)) || s.charAt(p) == '.')) p++;
                if (st == p) throw new IllegalArgumentException();
                v = Double.parseDouble(s.substring(st, p));
            }
            if (p < s.length() && s.charAt(p) == '%') { p++; v /= 100; }
            return v;
        }
    }

    /** 3.11: Persian ↔ Latin digits in the selection, or in the number just before the cursor. */
    static void digits(android.inputmethodservice.InputMethodService ims, android.view.inputmethod.InputConnection ic) {
        if (ic == null) return;
        CharSequence sel = ic.getSelectedText(0);
        boolean hasSel = sel != null && sel.length() > 0;
        String t;
        if (hasSel) t = sel.toString();
        else {
            // no selection: only the number just before the cursor (digits and / . , : - between them)
            CharSequence before = ic.getTextBeforeCursor(60, 0);
            String b0 = before == null ? "" : before.toString();
            int i = b0.length();
            while (i > 0) {
                char ch = b0.charAt(i - 1);
                boolean dig = (ch >= '0' && ch <= '9') || (ch >= '\u06F0' && ch <= '\u06F9') || (ch >= '\u0660' && ch <= '\u0669');
                boolean sep = "/.,:-\u066B\u066C".indexOf(ch) >= 0;
                if (!dig && !sep) break;
                i--;
            }
            t = b0.substring(i);
        }
        if (t == null || t.length() == 0) return;
        boolean toLatin = false;
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i);
            if ((ch >= '\u06F0' && ch <= '\u06F9') || (ch >= '\u0660' && ch <= '\u0669')) { toLatin = true; break; }
            if (ch >= '0' && ch <= '9') break;
        }
        StringBuilder b = new StringBuilder(t.length());
        boolean changed = false;
        for (int i = 0; i < t.length(); i++) {
            char ch = t.charAt(i), o = ch;
            if (toLatin) {
                if (ch >= '\u06F0' && ch <= '\u06F9') o = (char) ('0' + ch - '\u06F0');
                else if (ch >= '\u0660' && ch <= '\u0669') o = (char) ('0' + ch - '\u0660');
            } else if (ch >= '0' && ch <= '9') o = (char) ('\u06F0' + ch - '0');
            if (o != ch) changed = true;
            b.append(o);
        }
        if (!changed) return;
        ic.beginBatchEdit();
        if (hasSel) ic.commitText(b.toString(), 1);
        else {
            ic.deleteSurroundingText(t.length(), 0);
            ic.commitText(b.toString(), 1);
        }
        ic.endBatchEdit();
    }
}
