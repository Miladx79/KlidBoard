package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * 3.24: «یادداشت سریع» – a scratch pad above the keys. While it is open the keys type into the note (the keyboard's
 * input connection points at it), so you can draft, then insert it into any app with one tap. The note is kept.
 */
public final class NxScratch extends LinearLayout {
    static final String TAG = "nx_scratch", PREF = "nx_scratch_text";
    private static NxScratch sOpen;

    private final NxIme ims;
    private final SpannableStringBuilder text = new SpannableStringBuilder();
    private final TextView view;
    private final ScrollView sv;
    final InputConnection ic;

    static boolean active() {
        return sOpen != null && sOpen.getParent() != null;
    }

    static InputConnection connection() {
        return active() ? sOpen.ic : null;
    }

    static void toggle(NxIme ims, LinearLayout col) {
        if (active()) {
            close();
            return;
        }
        NxScratch s = new NxScratch(ims);
        s.setTag(TAG);
        col.addView(s, 0, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(ims, 132)));
        sOpen = s;
    }

    static void close() {
        if (sOpen != null && sOpen.getParent() instanceof ViewGroup) ((ViewGroup) sOpen.getParent()).removeView(sOpen);
        sOpen = null;
    }

    private NxScratch(final NxIme ims) {
        super(ims);
        this.ims = ims;
        setOrientation(VERTICAL);
        Palette pal = Palette.ofNx(ims.theme());
        setBackgroundColor(pal.surface | 0xFF000000);
        setPadding(dp(8), dp(6), dp(8), dp(4));
        final SharedPreferences sp = NxLook.sp(ims);
        text.append(sp.getString(PREF, ""));
        Selection.setSelection(text, text.length());

        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        head.setBackground(Ui.round(pal.surfaceVariant, dp(18)));
        head.setPadding(dp(4), 0, dp(4), 0);
        head.addView(btn(pal, "km_ic_close", "close", new Runnable() {
            @Override public void run() {
                close();
            }
        }));
        TextView title = Ui.text(ims, Lang.t("یادداشت سریع"), 13.5f, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        head.addView(btn(pal, "km_s_delete_forever", "clear", new Runnable() {
            @Override public void run() {
                text.clear();
                changed();
            }
        }));
        head.addView(btn(pal, "km_nx_copy", "copy", new Runnable() {
            @Override public void run() {
                try {
                    ClipboardManager cm = (ClipboardManager) ims.getSystemService(Context.CLIPBOARD_SERVICE);
                    cm.setPrimaryClip(ClipData.newPlainText("note", text.toString()));
                    Lang.toast(ims, "کپی شد", android.widget.Toast.LENGTH_SHORT).show();
                } catch (Throwable ignored) {
                }
            }
        }));
        TextView ins = Ui.text(ims, Lang.t("درج در متن"), 12.5f, pal.onPrimary, true);
        ins.setGravity(Gravity.CENTER);
        ins.setPadding(dp(12), 0, dp(12), 0);
        ins.setBackground(Ui.ripple(Ui.round(pal.primary, dp(15)), 0x33FFFFFF));
        ins.setTag("nx_scratch:insert");
        ins.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                String s = text.toString();
                close();
                InputConnection real = ims.realConnection();
                if (real != null && !s.isEmpty()) real.commitText(s, 1);
            }
        });
        LayoutParams il = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(30));
        il.setMargins(dp(4), 0, dp(2), 0);
        head.addView(ins, il);
        addView(head, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));

        sv = new ScrollView(ims);
        view = Ui.text(ims, "", 15f, pal.onSurface, false);
        view.setPadding(dp(10), dp(6), dp(10), dp(6));
        view.setTextIsSelectable(false);
        sv.addView(view);
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        final int caret = pal.primary;
        ic = new BaseInputConnection(view, true) {
            @Override public Editable getEditable() {
                return text;
            }

            @Override public boolean commitText(CharSequence t, int pos) {
                boolean r = super.commitText(t, pos);
                changed();
                return r;
            }

            @Override public boolean deleteSurroundingText(int a, int b) {
                boolean r = super.deleteSurroundingText(a, b);
                changed();
                return r;
            }

            @Override public boolean performEditorAction(int action) {
                commitText("\n", 1);
                return true;
            }

            @Override public boolean sendKeyEvent(KeyEvent e) {
                if (e.getAction() != KeyEvent.ACTION_DOWN) return true;
                int st = Selection.getSelectionStart(text);
                if (e.getKeyCode() == KeyEvent.KEYCODE_DEL) {
                    if (st > 0) {
                        text.delete(st - 1, st);
                        changed();
                    }
                } else if (e.getKeyCode() == KeyEvent.KEYCODE_ENTER) {
                    commitText("\n", 1);
                } else if (e.getKeyCode() == KeyEvent.KEYCODE_DPAD_LEFT && st > 0) {
                    Selection.setSelection(text, st - 1);
                    changed();
                } else if (e.getKeyCode() == KeyEvent.KEYCODE_DPAD_RIGHT && st < text.length()) {
                    Selection.setSelection(text, st + 1);
                    changed();
                }
                return true;
            }

            @Override public CharSequence getSelectedText(int flags) {
                return null;
            }
        };
        changed();
        Lang.apply(this);
    }

    private void changed() {
        NxLook.sp(ims).edit().putString(PREF, text.toString()).apply();
        int st = Math.max(0, Math.min(text.length(), Selection.getSelectionStart(text)));
        String s = text.toString();
        if (s.isEmpty()) {
            view.setText(Lang.t("هر چی تایپ کنی اینجا می‌مونه؛ بعد با «درج در متن» بفرستش هر جا خواستی."));
            view.setAlpha(0.55f);
        } else {
            view.setText(s.substring(0, st) + "│" + s.substring(st));
            view.setAlpha(1f);
        }
        sv.post(new Runnable() {
            @Override public void run() {
                sv.fullScroll(View.FOCUS_DOWN);
            }
        });
    }

    private ImageView btn(Palette pal, String icon, String tag, final Runnable r) {
        ImageView iv = new ImageView(getContext());
        iv.setImageDrawable(Ui.tinted(getContext(), icon, pal.onSurface));
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setBackground(pal.clear(getContext(), 16));
        iv.setTag("nx_scratch:" + tag);
        iv.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                r.run();
            }
        });
        iv.setLayoutParams(new LayoutParams(dp(36), dp(34)));
        return iv;
    }

    int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    static EditorInfo dummy() {
        return new EditorInfo();
    }
}
