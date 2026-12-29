package com.milad.klidboard.modern;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.inputmethodservice.InputMethodService;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/**
 * 3.26: In-keyboard E2EE overlay panel (inspired by KryptEY).
 * Works in any messenger without a server — encrypt/decrypt via clipboard or send directly into the chat field.
 */
public final class E2eePanel extends LinearLayout {
    static final String TAG = "nx_e2ee_panel";

    private final InputMethodService ims;
    private final Palette pal;
    private int selectedIdx;
    private boolean fairytale;
    private final LinearLayout body;

    static void toggle(InputMethodService ims, FrameLayout frame, NxLook.Theme t) {
        if (ims == null || frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) { frame.removeView(old); return; }
        Modern.closePanels("e2ee");
        E2eePanel p = new E2eePanel(ims, t);
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Lang.apply(p);
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View old = frame == null ? null : frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    int dp(float v) { return Ui.dp(getContext(), v); }

    private E2eePanel(InputMethodService ims, NxLook.Theme t) {
        super(ims);
        this.ims = ims;
        this.pal = Palette.ofNx(t == null ? NxLook.theme(ims) : t);
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface | 0xFF000000);
        setClickable(true);
        setPadding(dp(10), dp(6), dp(10), dp(8));

        LinearLayout head = new LinearLayout(ims);
        head.setGravity(Gravity.CENTER_VERTICAL);
        ImageView x = new ImageView(ims);
        x.setImageDrawable(Ui.tinted(ims, "km_ic_close", pal.onSurface));
        x.setPadding(dp(6), dp(6), dp(6), dp(6));
        x.setBackground(pal.clear(ims, 16));
        x.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) { closeIfOpen(); }
        });
        TextView title = Ui.text(ims, "🔐 " + Lang.t("پیام رمزنگاری‌شده (E2EE)"), 13.5f, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        TextView myKey = Ui.text(ims, Lang.t("کلید من"), 11.5f, pal.primaryText, true);
        myKey.setPadding(dp(8), dp(5), dp(8), dp(5));
        myKey.setBackground(Ui.ripple(Ui.round(Ui.alpha(pal.primary, 0x22), dp(9)), pal.ripple));
        myKey.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                String k = E2eeStore.myPublicKey(getContext());
                ClipboardManager cm = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                if (cm != null) cm.setPrimaryClip(ClipData.newPlainText("KlidBoard Key", k));
                Toast.makeText(getContext(), Lang.f("کلید عمومی کپی شد (%s)", E2eeStore.fingerprint(k)), Toast.LENGTH_LONG).show();
            }
        });
        head.addView(x, new LayoutParams(dp(34), dp(34)));
        head.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        head.addView(myKey);
        addView(head);

        ScrollView sv = new ScrollView(ims);
        body = new LinearLayout(ims);
        body.setOrientation(VERTICAL);
        sv.addView(body, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        render();
    }

    private void render() {
        body.removeAllViews();
        final List<E2eeStore.Contact> contacts = E2eeStore.contacts(getContext());
        if (contacts.isEmpty()) {
            addContactForm();
            return;
        }
        if (selectedIdx >= contacts.size()) selectedIdx = 0;

        // Contact selector row
        LinearLayout crow = new LinearLayout(getContext());
        crow.setPadding(0, dp(4), 0, dp(4));
        for (int i = 0; i < contacts.size(); i++) {
            final int fi = i;
            boolean act = i == selectedIdx;
            TextView tv = Ui.text(getContext(), contacts.get(i).name, 12, act ? pal.onPrimary : pal.onSurface, true);
            tv.setPadding(dp(10), dp(5), dp(10), dp(5));
            tv.setBackground(Ui.ripple(Ui.round(act ? pal.primary : pal.surfaceVariant, dp(10)), pal.ripple));
            tv.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) { selectedIdx = fi; render(); }
            });
            LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = dp(4);
            crow.addView(tv, lp);
        }
        TextView addBtn = Ui.text(getContext(), "+", 14, pal.primaryText, true);
        addBtn.setPadding(dp(10), dp(4), dp(10), dp(4));
        addBtn.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(10)), pal.ripple));
        addBtn.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) { body.removeAllViews(); addContactForm(); }
        });
        crow.addView(addBtn);
        body.addView(crow);

        final E2eeStore.Contact peer = contacts.get(selectedIdx);
        body.addView(Ui.text(getContext(), "FP: " + E2eeStore.fingerprint(peer.pubB64), 10.5f, pal.onSurfaceVariant, false));

        final EditText msg = new EditText(getContext());
        msg.setHint(Lang.t("متن محرمانه برای رمزنگاری…"));
        msg.setTextSize(13);
        msg.setMinLines(2);
        msg.setTextColor(pal.onSurface);
        msg.setHintTextColor(pal.onSurfaceVariant);
        msg.setBackground(Ui.round(pal.surfaceVariant, dp(12)));
        msg.setPadding(dp(10), dp(7), dp(10), dp(7));
        LayoutParams mlp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        mlp.setMargins(0, dp(6), 0, dp(6));
        body.addView(msg, mlp);

        LinearLayout acts = new LinearLayout(getContext());
        final TextView mode = Ui.text(getContext(), Lang.t(fairytale ? "حالت مخفی ✓" : "حالت مخفی"), 11.5f, fairytale ? pal.onPrimary : pal.onSurface, true);
        mode.setPadding(dp(9), dp(7), dp(9), dp(7));
        mode.setBackground(Ui.ripple(Ui.round(fairytale ? Ios.PURPLE : pal.surfaceVariant, dp(10)), pal.ripple));
        mode.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) { fairytale = !fairytale; render(); }
        });

        TextView enc = Ui.text(getContext(), Lang.t("رمزنگاری و ارسال"), 12.5f, pal.onPrimary, true);
        enc.setGravity(Gravity.CENTER);
        enc.setPadding(dp(10), dp(8), dp(10), dp(8));
        enc.setBackground(Ui.ripple(Ui.round(pal.primary, dp(10)), pal.ripple));
        enc.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                String plain = msg.getText().toString();
                if (plain.isEmpty()) return;
                try {
                    String raw = E2eeStore.encryptRaw(getContext(), peer.pubB64, plain);
                    String out = fairytale ? E2eeStore.encodeFairytale(Lang.t("سلام، امروز هوا خیلی خوبه!"), raw) : raw;
                    InputConnection ic = ims.getCurrentInputConnection();
                    if (ic != null) ic.commitText(out, 1);
                    closeIfOpen();
                } catch (Throwable t) {
                    Toast.makeText(getContext(), Lang.t("خطا در رمزنگاری"), Toast.LENGTH_SHORT).show();
                }
            }
        });

        TextView dec = Ui.text(getContext(), Lang.t("رمزگشایی کلیپ‌بورد"), 12, pal.onSurface, true);
        dec.setGravity(Gravity.CENTER);
        dec.setPadding(dp(9), dp(8), dp(9), dp(8));
        dec.setBackground(Ui.ripple(Ui.round(pal.surfaceVariant, dp(10)), pal.ripple));
        dec.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                try {
                    ClipboardManager cm = (ClipboardManager) getContext().getSystemService(Context.CLIPBOARD_SERVICE);
                    CharSequence t = cm != null && cm.hasPrimaryClip() && cm.getPrimaryClip().getItemCount() > 0
                            ? cm.getPrimaryClip().getItemAt(0).coerceToText(getContext()) : null;
                    if (t == null) return;
                    String plain = E2eeStore.decrypt(getContext(), peer.pubB64, t.toString());
                    msg.setText(plain);
                    Toast.makeText(getContext(), Lang.t("رمزگشایی شد ✓"), Toast.LENGTH_SHORT).show();
                } catch (Throwable e) {
                    Toast.makeText(getContext(), Lang.t("پیام رمزنگاری‌شده معتبری پیدا نشد"), Toast.LENGTH_SHORT).show();
                }
            }
        });

        LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(2), 0, dp(2), 0);
        acts.addView(mode);
        acts.addView(enc, lp);
        acts.addView(dec, lp);
        body.addView(acts);
    }

    private void addContactForm() {
        body.addView(Ui.text(getContext(), Lang.t("برای شروع، کلید عمومی خودت را بفرست و کلید عمومی مخاطب را اضافه کن."), 12, pal.onSurfaceVariant, false));
        final EditText nameEd = new EditText(getContext());
        nameEd.setHint(Lang.t("نام مخاطب…"));
        nameEd.setTextSize(13);
        nameEd.setTextColor(pal.onSurface);
        nameEd.setHintTextColor(pal.onSurfaceVariant);
        nameEd.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
        nameEd.setPadding(dp(10), dp(6), dp(10), dp(6));
        final EditText keyEd = new EditText(getContext());
        keyEd.setHint(Lang.t("کلید عمومی Base64…"));
        keyEd.setTextSize(11.5f);
        keyEd.setTextColor(pal.onSurface);
        keyEd.setHintTextColor(pal.onSurfaceVariant);
        keyEd.setBackground(Ui.round(pal.surfaceVariant, dp(10)));
        keyEd.setPadding(dp(10), dp(6), dp(10), dp(6));
        LayoutParams lp = new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(5), 0, dp(5));
        body.addView(nameEd, lp);
        body.addView(keyEd, lp);
        TextView save = Ui.text(getContext(), Lang.t("افزودن مخاطب"), 13, pal.onPrimary, true);
        save.setGravity(Gravity.CENTER);
        save.setPadding(dp(12), dp(8), dp(12), dp(8));
        save.setBackground(Ui.ripple(Ui.round(pal.primary, dp(10)), pal.ripple));
        save.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (E2eeStore.addContact(getContext(), nameEd.getText().toString(), keyEd.getText().toString())) {
                    Toast.makeText(getContext(), Lang.t("مخاطب اضافه شد"), Toast.LENGTH_SHORT).show();
                    render();
                } else {
                    Toast.makeText(getContext(), Lang.t("کلید نامعتبر است"), Toast.LENGTH_SHORT).show();
                }
            }
        });
        body.addView(save, lp);
    }
}
