package com.milad.klidboard.modern;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.graphics.Bitmap;
import android.inputmethodservice.InputMethodService;
import android.inputmethodservice.Keyboard;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;

import java.io.File;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 * CI-only hook (debuggable builds only): lets the emulator test open every in-keyboard surface
 * deterministically and run the contrast audit (see {@link ContrastProbe}) on every window of the app.
 * adb shell am broadcast -a com.milad.klidboard.TEST -p com.milad.klidboard --es do "tools:translate"
 */
final class TestHook {
    static final String ACTION = "com.milad.klidboard.TEST";
    private static boolean sReg;
    private static WeakReference<View> sKb = new WeakReference<View>(null);
    private static final Handler H = new Handler(Looper.getMainLooper());
    private static WeakReference<android.app.Activity> sAct = new WeakReference<android.app.Activity>(null);

    static boolean debuggable(Context c) {
        return (c.getApplicationInfo().flags & ApplicationInfo.FLAG_DEBUGGABLE) != 0;
    }

    static void attach(InputMethodService ims, View kb) {
        try {
            if (!debuggable(ims)) return;
            if (kb != null) sKb = new WeakReference<View>(kb);
            register(ims.getApplicationContext());
        } catch (Throwable ignored) {
        }
    }

    /** Also registered from Application.onCreate so settings screens can be audited without the keyboard. */
    static synchronized void register(Context app) {
        try {
            if (sReg || !debuggable(app)) return;
            sReg = true;
            if (app instanceof android.app.Application) {
                ((android.app.Application) app).registerActivityLifecycleCallbacks(new android.app.Application.ActivityLifecycleCallbacks() {
                    @Override public void onActivityCreated(android.app.Activity a, android.os.Bundle b) {}
                    @Override public void onActivityStarted(android.app.Activity a) {}
                    @Override public void onActivityResumed(android.app.Activity a) { sAct = new WeakReference<android.app.Activity>(a); }
                    @Override public void onActivityPaused(android.app.Activity a) {}
                    @Override public void onActivityStopped(android.app.Activity a) {}
                    @Override public void onActivitySaveInstanceState(android.app.Activity a, android.os.Bundle b) {}
                    @Override public void onActivityDestroyed(android.app.Activity a) {}
                });
            }
            BroadcastReceiver r = new BroadcastReceiver() {
                @Override public void onReceive(Context c, Intent i) {
                    String w = i.getStringExtra("do");
                    if (w == null) return;
                    try {
                        run(c, w);
                    } catch (Throwable t) {
                        android.util.Log.e("KBTEST", "command " + w, t);
                    }
                }
            };
            if (android.os.Build.VERSION.SDK_INT >= 33) app.registerReceiver(r, new IntentFilter(ACTION), Context.RECEIVER_EXPORTED);
            else app.registerReceiver(r, new IntentFilter(ACTION));
        } catch (Throwable ignored) {
        }
    }

    private static View kb() {
        View k = sKb.get();
        if (k == null) {
            FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            if (f != null && f.getChildCount() > 0) k = f.getChildAt(0);
        }
        return k;
    }

    private static View bar() {
        View k = kb();
        if (k == null) return null;
        View root = k.getRootView();
        int id = Ui.res(k.getContext(), "smartbar_bt_emoji", "id");
        View e = id == 0 ? null : root.findViewById(id);
        return e;
    }

    private static View findTag(String tag) {
        View r = QuickFillActivity.sPicker == null ? null : QuickFillActivity.sPicker.get();
        return r == null ? null : r.findViewWithTag(tag);
    }

    static void run(Context c, String w) throws Exception {
        android.util.Log.i("KBTEST", "do " + w);
        InputMethodService ims = Modern.ims();
        View kb = kb();
        if ("tools".equals(w) || w.startsWith("tools:") || "close".equals(w)) {
            ToolsPanel.test(w);
        } else if (w.startsWith("tr:")) {
            translateCmd(ims, w.substring(3));
        } else if (w.startsWith("clipchip:")) {
            if (ims != null) ClipChip.show(ims, w.substring(9));
            android.util.Log.i("KBTEST", "clipchip parts " + ClipChip.parts(w.substring(9)));
        } else if ("clip".equals(w)) {
            if (ims != null) ClipPanel.open(ims);
        } else if ("onehandoff".equals(w)) {
            OneHand.set(c, 0);
            FrameLayout fr = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            if (fr != null) OneHand.apply(fr);
        } else if ("nxpat".equals(w)) {
            if (NxActivity.sLast != null) NxActivity.sLast.pickPattern();
        } else if ("nxpatclose".equals(w)) {
            if (NxActivity.sPatternDlg != null) NxActivity.sPatternDlg.dismiss();
        } else if ("clipcount".equals(w)) {
            android.util.Log.i("KBTEST", "clipcount " + ClipPanel.history(c).size() + " first=" + (ClipPanel.history(c).isEmpty() ? "" : ClipPanel.history(c).get(0)));
        } else if ("clipseed".equals(w)) {
            android.content.ClipboardManager cm = (android.content.ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            String[] seed = {"https://github.com/Miladx79/KlidBoard", "6037991234567890", "سلام! فردا ساعت ۱۰ جلسه داریم، یادت نره 🙏", "Meeting moved to Thursday", "09121234567"};
            for (String t : seed) {
                cm.setPrimaryClip(android.content.ClipData.newPlainText("t", t));
                try { Thread.sleep(150); } catch (Throwable ignored) {}
            }
            java.util.List<String> p = ClipPanel.pins(c);
            if (!p.contains(seed[2])) p.add(seed[2]);
            ClipPanel.savePins(c, p);
        } else if (w.startsWith("clipf:")) {
            ClipPanel cp = ClipPanel.current();
            View t = cp == null ? null : cp.findViewWithTag("clip:f:" + w.substring(6));
            if (t != null) t.performClick();
        } else if ("cliplong".equals(w)) {
            ClipPanel cp = ClipPanel.current();
            View t = cp == null ? null : cp.findViewWithTag("clip:item");
            if (t != null) t.performLongClick();
            android.util.Log.i("KBTEST", "cliplong " + (t != null));
        } else if ("legacyclip".equals(w)) {
            android.util.Log.i("KBTEST", "legacyclip " + Modern.legacyClip() + " open=" + (ClipPanel.current() != null) + " popupFlag=" + Modern.popupFlag(kb));
        } else if ("popup0".equals(w)) {
            // the long-press popup of the 0 key (where the old clipboard list lives), shown the keyboard's own way
            try {
                android.inputmethodservice.Keyboard kbd = Gestures.keyboard(kb);
                android.inputmethodservice.Keyboard.Key k = new android.inputmethodservice.Keyboard.Key(new android.inputmethodservice.Keyboard.Row(kbd));
                android.content.res.Resources r = kb.getResources();
                k.codes = new int[] {r.getInteger(r.getIdentifier("Keys_Key_0", "integer", kb.getContext().getPackageName()))};
                k.popupResId = r.getIdentifier("popup_fill", "xml", kb.getContext().getPackageName());
                android.inputmethodservice.Keyboard.Key last = kbd.getKeys().get(0);
                k.x = last.x; k.y = last.y; k.width = last.width; k.height = last.height;
                kb.getClass().getMethod("a", android.inputmethodservice.Keyboard.Key.class).invoke(kb, k);
            } catch (Throwable t) {
                android.util.Log.w("KBTEST", "popup0 " + t);
            }
            android.util.Log.i("KBTEST", "popup0 popupFlag=" + Modern.popupFlag(kb));
        } else if ("tapfirst".equals(w)) {
            // a real touch on the first letter key (goes through the keyboard's onTouchEvent)
            try {
                android.inputmethodservice.Keyboard kbd = Gestures.keyboard(kb);
                android.inputmethodservice.Keyboard.Key k = null;
                for (android.inputmethodservice.Keyboard.Key x : kbd.getKeys()) if (x.codes != null && x.codes.length > 0 && Character.isLetter(x.codes[0])) { k = x; break; }
                final float x = k.x + k.width / 2f, y = k.y + k.height / 2f;
                long t0 = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent d = android.view.MotionEvent.obtain(t0, t0, android.view.MotionEvent.ACTION_DOWN, x, y, 0);
                kb.dispatchTouchEvent(d);
                d.recycle();
                final View fkb = kb;
                final long ft0 = t0;
                kb.postDelayed(new Runnable() {
                    @Override public void run() {
                        android.view.MotionEvent u = android.view.MotionEvent.obtain(ft0, android.os.SystemClock.uptimeMillis(), android.view.MotionEvent.ACTION_UP, x, y, 0);
                        fkb.dispatchTouchEvent(u);
                        u.recycle();
                    }
                }, 60);
                android.util.Log.i("KBTEST", "tapfirst code=" + k.codes[0]);
            } catch (Throwable t) {
                android.util.Log.w("KBTEST", "tapfirst " + t);
            }
        } else if ("popupflag".equals(w)) {
            android.util.Log.i("KBTEST", "popupflag " + Modern.popupFlag(kb));
        } else if (w.startsWith("fngwords:")) {
            StringBuilder sb = new StringBuilder();
            for (String x : w.substring(9).split("_")) sb.append(x).append('=').append(Finglish.isEnglish(x) ? "en" : "fng").append(' ');
            android.util.Log.i("KBTEST", "fngwords " + sb + "mostly=" + Finglish.mostlyEnglish(w.substring(9).replace('_', ' ')));
        } else if (w.startsWith("qrshare:")) {
            boolean ok = false;
            long size = -1;
            try {
                io.nayuki.qrcodegen.QrCode q = io.nayuki.qrcodegen.QrCode.encodeText(w.substring(8), io.nayuki.qrcodegen.QrCode.Ecc.MEDIUM);
                ok = ToolsPanel.sendQr(c, q);
                java.io.InputStream in = c.getContentResolver().openInputStream(android.net.Uri.parse(ToolsPanel.sLastShare));
                size = 0;
                byte[] b = new byte[8192];
                int n;
                while ((n = in.read(b)) > 0) size += n;
                in.close();
            } catch (Throwable t) {
                android.util.Log.w("KBQR", "qrshare test: " + t);
            }
            android.util.Log.i("KBTEST", "qrstate share=" + ok + " bytes=" + size + " type=" + (ToolsPanel.sLastShare == null ? null : c.getContentResolver().getType(android.net.Uri.parse(ToolsPanel.sLastShare))));
        } else if ("qrstate".equals(w)) {
            android.util.Log.i("KBTEST", "qrstate last=" + ToolsPanel.sLastShare);
        } else if ("clipstate".equals(w)) {
            ClipPanel cp = ClipPanel.current();
            android.util.Log.i("KBTEST", "clipstate " + (cp == null ? "closed" : cp.state()));
        } else if ("voice".equals(w)) {
            VoicePanel vp0 = ims == null ? null : VoicePanel.open(ims);
            android.util.Log.i("KBTEST", "voice open ims=" + (ims != null) + " frame=" + (Modern.sKbFrame != null && Modern.sKbFrame.get() != null) + " panel=" + (vp0 != null));
        } else if (w.startsWith("voicefinal:")) {
            VoicePanel vp = VoicePanel.current();
            if (vp != null) vp.handleFinal(w.substring(11).replace('_', ' '));
            android.util.Log.i("KBTEST", "voicefinal " + (vp != null));
        } else if (w.startsWith("asrfile:")) {
            // asrfile:<raw s16le 16 kHz path>[|lang]
            String[] a = w.substring(8).split("\\|");
            AsrEngine.get(c).testFile(a[0], a.length > 1 ? a[1] : null);
        } else if (w.startsWith("nx:")) {
            if (NxIme.sInst != null) NxIme.sInst.test(w.substring(3));
            android.util.Log.i("KBTEST", "nx " + w.substring(3) + " ime=" + (NxIme.sInst != null));
        } else if (w.startsWith("nxthemes:")) {
            c.startActivity(new Intent(c, NxThemes.class).putExtra("cat", w.substring(9)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP));
            android.util.Log.i("KBTEST", "nxthemes " + w.substring(9));
        } else if ("nxstate".equals(w)) {
            android.util.Log.i("KBTEST", "nxstate " + (NxIme.sInst == null ? "no-ime" : NxIme.sInst.state()));
        } else if (w.startsWith("nxlook:")) {
            String[] a = w.substring(7).split("[|,]", -1);
            android.content.SharedPreferences.Editor e = PreferenceManager.getDefaultSharedPreferences(c).edit();
            if (a.length > 0 && !a[0].isEmpty()) e.putString("nx_theme", a[0]);
            if (a.length > 1 && !a[1].isEmpty()) e.putString("nx_style", a[1]);
            e.commit();
            if (NxIme.sInst != null) NxIme.sInst.applyLook();
            android.util.Log.i("KBTEST", "nxlook " + w.substring(7));
        } else if (w.startsWith("nxpref:")) {
            String[] kv = w.substring(7).split("=", 2);
            android.content.SharedPreferences.Editor e = PreferenceManager.getDefaultSharedPreferences(c).edit();
            if (kv[1].equals("true") || kv[1].equals("false")) e.putBoolean(kv[0], Boolean.parseBoolean(kv[1]));
            else if (kv[1].startsWith("s:")) e.putString(kv[0], kv[1].substring(2));
            else e.putInt(kv[0], Integer.parseInt(kv[1]));
            e.commit();
            if (NxIme.sInst != null) NxIme.sInst.applyLook();
        } else if (w.startsWith("asrdl:")) {
            final String id = w.substring(6);
            AsrModels.addListener(new AsrModels.Listener() {
                @Override public void onProgress(String mid, long done, long total, boolean fin, String err) {
                    if (mid.equals(id) && fin) android.util.Log.i("KBTEST", "asrdl " + id + " done err=" + err + " installed=" + AsrModels.installed(c, id));
                }
            });
            AsrModels.download(c, id);
        } else if (w.startsWith("asrpref:")) {
            String[] kv = w.substring(8).split("=", 2);
            PreferenceManager.getDefaultSharedPreferences(c).edit().putString(kv[0], kv[1]).apply();
        } else if ("asrstate".equals(w)) {
            android.util.Log.i("KBTEST", "asrstate native=" + AsrEngine.available() + " err=" + AsrNative.loadError + " models=" + AsrModels.installedLangs(c) + " support=" + AsrModels.supportReady(c) + " kelk=" + VoicePanel.useKelk(c));
        } else if (w.startsWith("asrclean:")) {
            android.util.Log.i("KBTEST", "asrclean [" + AsrText.clean(c, w.substring(9)) + "]");
        } else if ("voicestate".equals(w)) {
            VoicePanel vp = VoicePanel.current();
            android.util.Log.i("KBTEST", "voicestate " + (vp == null ? "closed" : vp.state()));
        } else if ("voiceclose".equals(w)) {
            VoicePanel.closeIfOpen();
        } else if ("voicecmd".equals(w)) {
            android.util.Log.i("KBTEST", "voicecmd [" + VoicePanel.commands("سلام خوبی علامت سوال شکلک خنده") + "] [" + VoicePanel.commands("I am here comma period") + "]");
        } else if ("esbtn".equals(w)) {
            android.util.Log.i("KBTEST", "esbtn " + ModernEmojiPanel.testSearchButton());
        } else if (w.startsWith("es:")) {
            if (!EmojiSearch.active() && ims != null) EmojiSearch.open(ims);
            EmojiSearch.test(w.substring(3));
        } else if (w.startsWith("tag:")) {
            View t = kb == null ? null : kb.getRootView().findViewWithTag(w.substring(4));
            android.util.Log.i("KBTEST", "tag " + w.substring(4) + " " + (t != null));
            if (t != null) t.performClick();
        } else if ("kbvis".equals(w)) {
            FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            View k0 = f == null || f.getChildCount() == 0 ? null : f.getChildAt(0);
            android.util.Log.i("KBTEST", "kbvis " + (k0 == null ? "-" : k0.getVisibility() == View.VISIBLE ? "visible" : "hidden") + " children=" + (f == null ? 0 : f.getChildCount()));
        } else if ("keystyle".equals(w)) {
            android.util.Log.i("KBTEST", "keystyle " + KeyStyle.debug());
        } else if ("keys".equals(w)) {
            keys(kb);
        } else if (w.startsWith("auth")) {
            auth(c, w);
        } else if ("quick".equals(w) || w.startsWith("quick:")) {
            if (ims != null) InfoPanel.test(ims, w.startsWith("quick:") ? w.substring(6) : null);
        } else if ("emoji".equals(w)) {
            click(kb, "smartbar_bt_emoji");
        } else if (w.startsWith("emojitab:")) {
            ModernEmojiPanel.testTab(kb, Integer.parseInt(w.substring(9)));
        } else if ("clip".equals(w)) {
            click(kb, "smartbar_bt_cp");
        } else if ("saved".equals(w)) {
            if (kb != null) kb.getClass().getMethod("g").invoke(kb);
        } else if ("longpress".equals(w)) {
            longPress(kb);
        } else if ("preview".equals(w)) {
            preview(kb);
        } else if (w.startsWith("kb:")) {
            keyboardPage(ims, kb, w.substring(3));
        } else if (w.startsWith("onehand:")) {
            OneHand.set(c, Integer.parseInt(w.substring(8)));
            OneHand.apply(Modern.sKbFrame == null ? null : Modern.sKbFrame.get());
        } else if (w.startsWith("qfadd:")) {
            android.app.Activity a = sAct.get();
            if (a instanceof QuickFillActivity) {
                String cat = w.substring(6);
                ((QuickFillActivity) a).edit(QuickFill.cat(cat), QuickFill.items(a, cat), -1);
            }
        } else if ("sheet".equals(w)) {
            android.app.Activity a = sAct.get();
            if (a != null) {
                String[] e = a.getResources().getStringArray(Ui.res(a, "theme", "array"));
                String[] v = a.getResources().getStringArray(Ui.res(a, "themeval", "array"));
                PrefPage.ListSheet.show(a, Lang.t("پوسته"), "km_audit_dummy", e, v, "8", null, null);
            }
        } else if (w.startsWith("lockset:")) {
            String[] q = w.substring(8).split(":", 2);
            AppLock.setSecret(c, q[0], q[1]);
            AppLock.lockAll();
            android.util.Log.i("KBTEST", "lock set " + q[0]);
        } else if (w.startsWith("lockopt:")) {
            String[] q = w.substring(8).split(":", 2);
            AppLock.setBool(c, q[0], Boolean.parseBoolean(q[1]));
        } else if (w.startsWith("lockcat:")) {
            String[] q = w.substring(8).split(":", 2);
            AppLock.setQiCat(c, q[0], Boolean.parseBoolean(q[1]));
        } else if ("lockshots".equals(w)) {
            AppLock.sNoShield = true;
        } else if ("lockoff".equals(w)) {
            AppLock.disable(c);
        } else if ("locknow".equals(w)) {
            AppLock.lockAll();
        } else if ("lockstate".equals(w)) {
            android.util.Log.i("KBTEST", "lockstate type=" + AppLock.type(c) + " app=" + AppLock.appLock(c) + " qiAll=" + AppLock.qiAll(c)
                    + " cats=" + AppLock.qiCats(c) + " appOpen=" + AppLock.appOpen() + " qiOpen=" + AppLock.qiOpen()
                    + " fails=" + AppLock.fails(c) + " wait=" + AppLock.waitLeft(c) + " showing=" + LockActivity.sShowing
                    + " top=" + (sAct.get() == null ? "-" : sAct.get().getClass().getSimpleName()));
        } else if ("qfseed".equals(w)) {
            Context a = c.getApplicationContext();
            java.util.List<QuickFill.Item> cards = new java.util.ArrayList<QuickFill.Item>();
            cards.add(new QuickFill.Item("کارت حقوق", "6104337812345678"));
            cards.add(new QuickFill.Item("ملی", "6037991234567890"));
            cards.add(new QuickFill.Item("پاسارگاد", "5022291234567890"));
            cards.add(new QuickFill.Item("Visa", "4111111111111111"));
            cards.add(new QuickFill.Item("Mastercard", "5500000000000004"));
            QuickFill.save(a, "card", cards);
            java.util.List<QuickFill.Item> sh = new java.util.ArrayList<QuickFill.Item>();
            sh.add(new QuickFill.Item("شبا ملت", "IR120120000000001234567890"));
            sh.add(new QuickFill.Item("شبا سامان", "IR480560000000001234567890"));
            QuickFill.save(a, "sheba", sh);
            java.util.List<QuickFill.Item> cr = new java.util.ArrayList<QuickFill.Item>();
            cr.add(new QuickFill.Item("تتر ترون", "TXYZabcdefghijkmnopqrstuvwxyz1234"));
            cr.add(new QuickFill.Item("Bitcoin", "bc1qxy2kgdygjrsqtzq2n0yrf2493p83kkfjhx0wlh"));
            cr.add(new QuickFill.Item("", "0x52908400098527886E0F7030069857D2E4169EE7"));
            cr.add(new QuickFill.Item("TON", "EQD4FPq-PRDieyQKkizFTRtSDyucUIqrj0v_zXJmqaDp6_0t"));
            cr.add(new QuickFill.Item("Binance UID", "123456789"));
            QuickFill.save(a, "crypto", cr);
            java.util.List<QuickFill.Item> em = new java.util.ArrayList<QuickFill.Item>();
            em.add(new QuickFill.Item("شخصی", "milad@gmail.com"));
            em.add(new QuickFill.Item("کار", "milad@outlook.com"));
            em.add(new QuickFill.Item("", "milad@proton.me"));
            em.add(new QuickFill.Item("یاهو قدیمی", "milad_old@yahoo.com"));
            QuickFill.save(a, "email", em);
            java.util.List<QuickFill.Item> pw = new java.util.ArrayList<QuickFill.Item>();
            pw.add(new QuickFill.Item("رمز اینستاگرام", "secret-1"));
            pw.add(new QuickFill.Item("Telegram 2FA", "secret-2"));
            pw.add(new QuickFill.Item("وای‌فای خونه", "secret-3", "sym:wifi"));
            QuickFill.save(a, "password", pw);
            java.util.List<QuickFill.Item> ad = new java.util.ArrayList<QuickFill.Item>();
            ad.add(new QuickFill.Item("خونه", "تهران، خیابان آزادی، پلاک ۱۲", "sym:home"));
            ad.add(new QuickFill.Item("محل کار", "تهران، ونک، برج ۲", "sym:work"));
            QuickFill.save(a, "address", ad);
            android.util.Log.i("KBTEST", "qfseed ok");
        } else if (w.startsWith("brset:")) {
            // brset:space=70,enter=140,shift=130;order=enter,sym,lang,left,space,right,dot   (brset:reset clears)
            String v = w.substring(6);
            if ("reset".equals(v)) BottomRow.reset(c);
            else {
                String[] parts = v.split(";");
                for (String kv : parts[0].split(",")) {
                    String[] q = kv.split("=");
                    if (q.length == 2) BottomRow.setWidth(c, q[0], Integer.parseInt(q[1]));
                }
                if (parts.length > 1 && parts[1].startsWith("order=")) BottomRow.setOrder(c, java.util.Arrays.asList(parts[1].substring(6).split(",")));
            }
        } else if ("brstate".equals(w)) {
            View kbv = Modern.sKbFrame == null || Modern.sKbFrame.get() == null ? null : findKbView(Modern.sKbFrame.get());
            if (kbv != null) {
                BottomRow.apply(kbv, Gestures.keyboard(kbv));
                android.util.Log.i("KBTEST", "brstate " + BottomRow.debug(Gestures.keyboard(kbv)));
            } else android.util.Log.i("KBTEST", "brstate no view");
        } else if (w.startsWith("uimode:")) {
            String m = w.substring(7);
            android.preference.PreferenceManager.getDefaultSharedPreferences(c).edit()
                    .putString("km_ui_mode", "light".equals(m) ? "light" : "system".equals(m) ? "system" : "dark").apply();
        } else if (w.startsWith("pref:")) {
            // pref:<key>=<string value>  (debug builds only, like every TestHook command)
            String kv = w.substring(5);
            int eq = kv.indexOf('=');
            if (eq > 0) android.preference.PreferenceManager.getDefaultSharedPreferences(c).edit().putString(kv.substring(0, eq), kv.substring(eq + 1)).commit();
        } else if ("qfotp".equals(w)) {
            java.util.List<QuickFill.Item> o = new java.util.ArrayList<QuickFill.Item>();
            o.add(new QuickFill.Item("GitHub", "JBSWY3DPEHPK3PXP"));
            o.add(new QuickFill.Item("", "otpauth://totp/Binance:milad@example.com?secret=GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ&issuer=Binance"));
            QuickFill.save(c.getApplicationContext(), "otp", o);
            android.util.Log.i("KBTEST", "qfotp code=" + Totp.code("JBSWY3DPEHPK3PXP") + " uri=" + Totp.code(o.get(1).value));
        } else if ("qfnat".equals(w)) {
            // 3.11: national ID with a birth date, and a couple of pins
            Context a = c.getApplicationContext();
            java.util.List<QuickFill.Item> nat = new java.util.ArrayList<QuickFill.Item>();
            QuickFill.Item n1 = new QuickFill.Item("کد ملی خودم", "0013542419");
            n1.extra = "1991-04-04";
            nat.add(n1);
            QuickFill.save(a, "national", nat);
            java.util.List<QuickFill.Item> em = QuickFill.items(a, "email");
            if (em.size() > 1) em.get(1).pin = true;
            QuickFill.pinFirst(em);
            QuickFill.save(a, "email", em);
            java.util.List<QuickFill.Item> ph = new java.util.ArrayList<QuickFill.Item>();
            ph.add(new QuickFill.Item("خودم", "09121234567"));
            ph.add(new QuickFill.Item("کار", "09351234567"));
            ph.add(new QuickFill.Item("", "09201234567"));
            ph.add(new QuickFill.Item("", "09991234567"));
            QuickFill.Item ph5 = new QuickFill.Item("اینترنت خونه", "02112345678", "op:mobinnet");
            ph5.pin = true;
            ph.add(ph5);
            QuickFill.pinFirst(ph);
            QuickFill.save(a, "phone", ph);
            android.util.Log.i("KBTEST", "qfnat ok nid=" + NationalId.valid("0013542419") + " formats=" + NationalId.formats("1991-04-04"));
        } else if (w.startsWith("barx:")) {
            android.content.SharedPreferences.Editor e = android.preference.PreferenceManager.getDefaultSharedPreferences(c).edit();
            for (String k : BarOrder.DEFAULT) if (k.startsWith("x_")) e.putBoolean("km_bar_" + k, false);
            for (String k : w.substring(5).split(",")) if (k.length() > 0) e.putBoolean("km_bar_x_" + k, true);
            e.apply();
        } else if (w.startsWith("barrun:")) {
            if (ims != null) {
                View b = Modern.sKbFrame == null || Modern.sKbFrame.get() == null ? null : Modern.sKbFrame.get().getRootView().findViewWithTag("x_" + w.substring(7));
                if (b != null) BarActions.run(ims, b, w.substring(7));
                android.util.Log.i("KBTEST", "barrun " + w.substring(7) + " view=" + (b != null));
            }
        } else if ("shortcut".equals(w)) {
            if (ims != null && ims.getCurrentInputConnection() != null) {
                ims.getCurrentInputConnection().commitText(" brb", 1);
                Shortcuts.check(ims);
                android.util.Log.i("KBTEST", "shortcut chip=" + (Modern.sKbFrame != null && Modern.sKbFrame.get() != null && Modern.sKbFrame.get().getRootView().findViewWithTag("shortcut_chip") != null));
            }
        } else if ("shortcutapply".equals(w)) {
            if (ims != null) {
                android.view.View ch = Modern.sKbFrame == null || Modern.sKbFrame.get() == null ? null : Modern.sKbFrame.get().getRootView().findViewWithTag("shortcut_chip");
                if (ch != null) ch.performClick();
                android.util.Log.i("KBTEST", "shortcut applied=" + (ch != null));
            }
        } else if ("fieldtext".equals(w)) {
            if (ims != null && ims.getCurrentInputConnection() != null) {
                CharSequence t = ims.getCurrentInputConnection().getTextBeforeCursor(200, 0);
                android.util.Log.i("KBTEST", "fieldtext [" + t + "]");
            }
        } else if (w.startsWith("typeu:")) {
            if (ims != null && ims.getCurrentInputConnection() != null) ims.getCurrentInputConnection().commitText(w.substring(6).replace('_', ' '), 1);
        } else if (w.startsWith("type:")) {
            if (ims != null && ims.getCurrentInputConnection() != null) ims.getCurrentInputConnection().commitText(w.substring(5), 1);
        } else if (w.startsWith("qfaddv:")) {
            android.app.Activity a = sAct.get();
            String[] q = w.substring(7).split(":", 2);
            if (a instanceof QuickFillActivity && q.length == 2) {
                java.util.List<QuickFill.Item> tmp = new java.util.ArrayList<QuickFill.Item>();
                tmp.add(new QuickFill.Item("", q[1]));
                ((QuickFillActivity) a).edit(QuickFill.cat(q[0]), tmp, 0);
            }
        } else if (w.startsWith("tstyle:")) {
            android.preference.PreferenceManager.getDefaultSharedPreferences(c).edit().putString("km_tools_style", w.substring(7)).apply();
        } else if ("cropdemo".equals(w)) {
            Context a = c.getApplicationContext();
            java.io.File f = new java.io.File(a.getCacheDir(), "cropdemo.png");
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(900, 1200, android.graphics.Bitmap.Config.ARGB_8888);
            android.graphics.Canvas cv = new android.graphics.Canvas(bm);
            cv.drawColor(0xFF2E4AA8);
            android.graphics.Paint pt = new android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG);
            pt.setColor(0xFFF0A43A); cv.drawCircle(300, 380, 220, pt);
            pt.setColor(0xFF14A39A); cv.drawCircle(640, 860, 260, pt);
            pt.setColor(0xFFFFFFFF); pt.setTextSize(120); cv.drawText("Klid", 220, 1100, pt);
            java.io.FileOutputStream o = new java.io.FileOutputStream(f);
            bm.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, o);
            o.close();
            a.startActivity(new Intent(a, IconCropActivity.class).setData(android.net.Uri.fromFile(f)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } else if ("iconfiles".equals(w)) {
            java.io.File[] fs = CustomIcons.dir(c).listFiles();
            android.util.Log.i("KBTEST", "iconfiles " + (fs == null ? 0 : fs.length));
        } else if (w.startsWith("qfsearch:")) {
            View sv = findTag("qf_icon_search");
            if (sv instanceof android.widget.EditText) ((android.widget.EditText) sv).setText(w.substring(9));
        } else if (w.startsWith("qfkind:")) {
            View k = findTag("qf_icon_kind:" + w.substring(7));
            if (k != null) k.performClick();
        } else if (w.startsWith("qfpick:")) {
            android.app.Activity a = sAct.get();
            if (a instanceof QuickFillActivity) {
                ((QuickFillActivity) a).pickIcon(QuickFill.cat(w.substring(7)), "", new Brands.Pick() {
                    @Override public void picked(String id) {}
                });
            }
        } else if (w.startsWith("qfstyle:")) {
            android.preference.PreferenceManager.getDefaultSharedPreferences(c).edit().putString("km_qi_icon_style", w.substring(8)).apply();
        } else if ("ovl".equals(w)) {
            android.widget.FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            int vis = 0;
            StringBuilder names = new StringBuilder();
            if (f != null) for (int i = 1; i < f.getChildCount(); i++) {
                View ch = f.getChildAt(i);
                if (ch.getVisibility() == View.VISIBLE && ch.getWidth() > 0 && ch.getHeight() > 0) {
                    vis++;
                    names.append(ch.getClass().getSimpleName()).append(',');
                }
            }
            boolean kbVis = f != null && f.getChildCount() > 0 && f.getChildAt(0).getVisibility() == View.VISIBLE;
            android.util.Log.i("KBTEST", "KBOVL overlays=" + vis + " kb=" + kbVis + " [" + names + "] keysBottom=" + KbFrame.keysBottomInWindow());
        } else if ("seed".equals(w)) {
            seed(c.getApplicationContext());
        } else if ("dismiss".equals(w)) {
            dismissAll(kb);
        } else if ("auditpages".equals(w)) {
            auditPages(c.getApplicationContext(), ims, kb, 0, new ArrayList<Object>());
        } else if (w.startsWith("audit:")) {
            final String name = w.substring(6);
            final Context app = c.getApplicationContext();
            H.postDelayed(new Runnable() {
                @Override public void run() {
                    audit(app, name);
                }
            }, 700);
        }
    }

    /** Translate bar (3.6.2): open / close / go / paste / pick:from|to / state / pos. Results go to logcat (KBTEST). */
    private static void translateCmd(InputMethodService ims, String cmd) {
        TranslateBar b = TranslateBar.current();
        if ("open".equals(cmd)) {
            ToolsPanel.closeIfOpen();
            TranslateBar.open(ims);
        } else if ("close".equals(cmd)) {
            TranslateBar.close();
        } else if ("go".equals(cmd)) {
            if (b != null) b.go.performClick();
        } else if ("paste".equals(cmd)) {
            if (b != null) b.paste.performClick();
        } else if (cmd.startsWith("pick:")) {
            if (b != null) b.picker("from".equals(cmd.substring(5)));
        } else if ("unpick".equals(cmd)) {
            TranslateBar.closePicker();
        } else if (cmd.startsWith("langs:")) {
            // tr:langs:fa:en
            String[] p = cmd.substring(6).split(":");
            if (b != null && p.length == 2) {
                b.from = p[0];
                b.to = p[1];
            }
        } else if ("state".equals(cmd)) {
            android.util.Log.i("KBTEST", "trstate " + (b == null ? "closed" : b.state().replace('\n', ' ')));
        } else if ("pos".equals(cmd)) {
            if (b != null) android.util.Log.i("KBTEST", "trpos go " + TranslateBar.posOf(b.go) + " paste " + TranslateBar.posOf(b.paste)
                    + " box " + TranslateBar.posOf(b.box) + " from " + TranslateBar.posOf(b.fromChip) + " close " + TranslateBar.posOf(b.closeBtn));
        }
    }

    /**
     * Screen centre of every key of the keyboard on screen: "key|code|label|x|y".
     * The Keyboard comes from view/d.getKeyboard(): KlidBoardView declares its own boolean field «c» that hides
     * d's Keyboard field «c», so a field lookup by name (ContrastProbe.keyboard) returns null for it.
     */
    private static void keys(View kb) {
        View v = kb;
        FrameLayout f = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        // the keyboard really shown: the KbFrame's child when the remembered view is stale/detached
        if ((v == null || !v.isAttachedToWindow()) && f != null && f.getChildCount() > 0) v = f.getChildAt(0);
        Keyboard k = v == null ? null : keyboardOf(v);
        if (k == null) {
            android.util.Log.i("KBTEST", "keys none (view " + (v == null ? "null" : v.getClass().getName() + " attached=" + v.isAttachedToWindow()) + ")");
            return;
        }
        int[] l = new int[2];
        v.getLocationOnScreen(l);
        int px = v.getPaddingLeft(), py = v.getPaddingTop();
        StringBuilder sb = new StringBuilder();
        for (Keyboard.Key key : k.getKeys()) {
            int code = key.codes == null || key.codes.length == 0 ? 0 : key.codes[0];
            String label = key.label == null ? "" : key.label.toString().replace('|', ' ').replace('\n', ' ');
            sb.append("key|").append(code).append('|').append(label).append('|').append(l[0] + px + key.x + key.width / 2)
                    .append('|').append(l[1] + py + key.y + key.height / 2).append('\n');
        }
        android.util.Log.i("KBTEST", "keys " + k.getKeys().size() + " view " + l[0] + "," + l[1] + " " + v.getWidth() + "x" + v.getHeight()
                + " shown=" + v.isShown());
        for (String line : sb.toString().split("\n")) android.util.Log.i("KBTEST", line);
    }

    static Keyboard keyboardOf(View kb) {
        Keyboard k = Gestures.keyboard(kb);
        return k != null ? k : ContrastProbe.keyboard(kb);
    }

    /** Many entries, so the height rule is tested with lists longer than the keyboard (quick info cards, saved texts). */
    private static void seed(Context c) {
        String[] banks = {"پاسارگاد", "بانک مهر ایران", "دیجی کارت", "پاسارگاد فاطمه", "پاسارگاد مامان", "بانک ملی", "بلوبانک",
                "ملت", "سامان", "تجارت", "صادرات", "رسالت", "آینده", "کشاورزی"};
        List<QuickFill.Item> items = new ArrayList<QuickFill.Item>();
        for (int i = 0; i < banks.length; i++) items.add(new QuickFill.Item(banks[i], "6037" + String.format(java.util.Locale.US, "%012d", 991234560000L + i * 1111)));
        QuickFill.save(c, "card", items);
        try {
            Class<?> db = Class.forName("com.milad.klidboard.database.a");
            Object o = db.getConstructor(Context.class).newInstance(c);
            Method put = db.getMethod("a", int.class, String.class, String.class);
            String[] names = {"Gmail", "Password", "Gmail.2", "بلوبانک", "بانک مهر ایران", "آدرس خونه", "شماره‌ی شبا", "امضا", "سلام کاری", "لینک سایت", "کد ملی", "تست"};
            // a(id, title, text): the list shows the title, a tap types the text
            for (int i = 0; i < names.length; i++) put.invoke(o, i + 1, names[i], "saved text number " + (i + 1) + " – متن ذخیره‌شده‌ی شماره‌ی " + (i + 1));
        } catch (Throwable t) {
            android.util.Log.e("KBTEST", "seed saved", t);
        }
 android.content.SharedPreferences cp = c.getSharedPreferences("ClipBoard", 0);
        if (cp.getString("cp_1", "").length() == 0) {
            cp.edit().putString("cp_1", "https://github.com/Miladx79/KlidBoard").putString("cp_2", "سلام! این یه متن کپی‌شده‌ی آزمایشیه.")
                    .putString("cp_3", "6037 9912 3456 0000").apply();
        }
        android.util.Log.i("KBTEST", "seeded " + SavedPanel.load(c).size() + " saved rows, " + QuickFill.items(c, "card").size() + " cards");
    }

    private static void click(View kb, String idName) {
        if (kb == null) return;
        int id = Ui.res(kb.getContext(), idName, "id");
        View v = id == 0 ? null : kb.getRootView().findViewById(id);
        if (v != null) v.performClick();
    }

    private static void longPress(View kb) throws Exception {
        Keyboard k = keyboardOf(kb);
        if (k == null) return;
        Keyboard.Key pick = null;
        for (Keyboard.Key key : k.getKeys()) {
            if (key.popupResId != 0 && key.label != null) {
                pick = key;
                break;
            }
        }
        if (pick == null) return;
        Method m = find(kb.getClass(), "a", Keyboard.Key.class);
        if (m != null) m.invoke(kb, pick);
    }

    private static void preview(View kb) throws Exception {
        Keyboard k = keyboardOf(kb);
        if (k == null) return;
        List<Keyboard.Key> keys = k.getKeys();
        for (int i = 0; i < keys.size(); i++) {
            if (keys.get(i).label != null && keys.get(i).icon == null) {
                Method m = find(kb.getClass(), "c", int.class);
                if (m != null) m.invoke(kb, i);
                return;
            }
        }
    }

    /** Switches the keyboard to one of KlidBoardMain's keyboards (fields of type Keyboard, in declaration order). */
    private static void keyboardPage(InputMethodService ims, View kb, String which) throws Exception {
        if (ims == null || kb == null) return;
        List<Field> fs = new ArrayList<Field>();
        for (Field f : ims.getClass().getDeclaredFields()) if (Keyboard.class.isAssignableFrom(f.getType())) fs.add(f);
        int idx = Integer.parseInt(which);
        if (idx < 0 || idx >= fs.size()) return;
        Field f = fs.get(idx);
        f.setAccessible(true);
        Object board = f.get(ims);
        if (board == null) return;
        Method m = find(kb.getClass(), "a", Keyboard.class, boolean.class);
        if (m != null) m.invoke(kb, board, Boolean.FALSE);
        ThemeGuard.onKeyboard(kb);
    }

    /** Audits every keyboard page KlidBoardMain holds (letters fa/en, symbols, numbers, fancy fonts), one after another. */
    private static void auditPages(final Context app, final InputMethodService ims, final View kb, final int i, final List<Object> seen) {
        try {
            List<Field> fs = new ArrayList<Field>();
            for (Field f : ims.getClass().getDeclaredFields()) if (Keyboard.class.isAssignableFrom(f.getType())) fs.add(f);
            if (i >= fs.size()) {
                audit(app, "kbpages_end");
                return;
            }
            Field f = fs.get(i);
            f.setAccessible(true);
            Object board = f.get(ims);
            if (board == null || seen.contains(board)) {
                auditPages(app, ims, kb, i + 1, seen);
                return;
            }
            seen.add(board);
            keyboardPage(ims, kb, String.valueOf(i));
            final String name = "kb_" + f.getName();
            H.postDelayed(new Runnable() {
                @Override public void run() {
                    audit(app, name);
                    auditPages(app, ims, kb, i + 1, seen);
                }
            }, 500);
        } catch (Throwable t) {
            audit(app, "kbpages_end");
        }
    }

    private static Method find(Class<?> c, String name, Class<?>... params) {
        while (c != null) {
            for (Method m : c.getDeclaredMethods()) {
                if (!m.getName().equals(name) || m.getParameterTypes().length != params.length) continue;
                boolean ok = true;
                for (int i = 0; i < params.length; i++) if (!m.getParameterTypes()[i].isAssignableFrom(params[i]) && m.getParameterTypes()[i] != params[i]) ok = false;
                if (ok) {
                    m.setAccessible(true);
                    return m;
                }
            }
            c = c.getSuperclass();
        }
        return null;
    }

    private static void dismissAll(View kb) {
        ToolsPanel.closeIfOpen();
        TranslateBar.close();
        InfoPanel.closeIfOpen();
        SavedPanel.closeIfOpen();
        ClipPanel.closeIfOpen();
        VoicePanel.closeIfOpen();
        if (kb == null) return;
        Class<?> c = kb.getClass();
        while (c != null) {
            for (Field f : c.getDeclaredFields()) {
                if (!PopupWindow.class.isAssignableFrom(f.getType())) continue;
                try {
                    f.setAccessible(true);
                    PopupWindow p = (PopupWindow) f.get(kb);
                    if (p != null && p.isShowing()) p.dismiss();
                } catch (Throwable ignored) {
                }
            }
            c = c.getSuperclass();
        }
        View e = kb.getRootView().findViewWithTag("km_emoji_panel");
        if (e != null) {
            try {
                Method m = find(e.getClass(), "closePanel");
                if (m != null) m.invoke(e);
            } catch (Throwable ignored) {
            }
        }
    }

    // ------------------------------------------------------------------ audit
    @SuppressWarnings("unchecked")
    static void audit(Context app, String name) {
        String theme = PreferenceManager.getDefaultSharedPreferences(app).getString("theme", "8");
        theme = PreferenceManager.getDefaultSharedPreferences(app).getString("km_audit_tag", theme);
        File dir = new File(app.getFilesDir(), "audit/" + theme);
        dir.mkdirs();
        int wi = 0;
        StringBuilder sum = new StringBuilder();
        try {
            Class<?> wmg = Class.forName("android.view.WindowManagerGlobal");
            Object inst = wmg.getMethod("getInstance").invoke(null);
            Field fv = wmg.getDeclaredField("mViews");
            fv.setAccessible(true);
            Field fp = wmg.getDeclaredField("mParams");
            fp.setAccessible(true);
            ArrayList<View> views = new ArrayList<View>((ArrayList<View>) fv.get(inst));
            // height rule (3.6.1): no panel may be taller than the keyboard (KbFrame)
            FrameLayout kf = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
            int kbH = KbFrame.keyboardHeight(), barH = Modern.barHeight(), frameH = kf == null ? 0 : kf.getHeight();
            int childH = 0;
            if (kf != null) for (int k = 1; k < kf.getChildCount(); k++) if (kf.getChildAt(k).isShown()) childH = Math.max(childH, kf.getChildAt(k).getHeight());
            int tol = Ui.dp(app, 4);
            ArrayList<WindowManager.LayoutParams> params = new ArrayList<WindowManager.LayoutParams>((ArrayList<WindowManager.LayoutParams>) fp.get(inst));
            for (int i = 0; i < views.size(); i++) {
                View root = views.get(i);
                if (root == null || !root.isShown() || root.getWidth() <= 0 || root.getHeight() <= 0) continue;
                String title = i < params.size() && params.get(i).getTitle() != null ? params.get(i).getTitle().toString() : "win";
                String win = title.replaceAll("[^A-Za-z0-9._]", "_");
                if (win.length() > 40) win = win.substring(win.length() - 40);
                Bitmap[] shot = new Bitmap[1];
                List<ContrastProbe.Item> items = ContrastProbe.measure(root, shot);
                String base = name + "__" + (wi++) + "_" + win;
                int panelH;
                boolean hOk;
                boolean kbSurface = !name.startsWith("act_");
                if (kbSurface && title.contains("InputMethod")) {
                    panelH = Math.max(frameH, childH);
                    hOk = kbH <= 0 || panelH <= kbH + tol;
                } else if (kbSurface && title.contains("PopupWindow") && kbH > 0 && root.getHeight() > kbH * 3 / 4) {
                    panelH = root.getHeight();
                    hOk = panelH <= kbH + barH + tol;
                } else {
                    panelH = 0;
                    hOk = true;
                }
                String hj = ",\"kb_h\":" + kbH + ",\"bar_h\":" + barH + ",\"panel_h\":" + panelH + ",\"height_ok\":" + hOk;
                writeJson(new File(dir, base + ".json"), name, theme, title, items, root, hj);
                if (!hOk) android.util.Log.w("KBTEST", "HEIGHT " + name + " " + title + " panel=" + panelH + " kb=" + kbH + " bar=" + barH);
                if (shot[0] != null) {
                    writeShot(new File(dir, base + ".jpg"), shot[0]);
                    shot[0].recycle();
                }
                int fails = 0;
                for (ContrastProbe.Item it : items) if (!it.pass) fails++;
                sum.append(base).append(' ').append(items.size()).append(' ').append(fails).append('\n');
            }
        } catch (Throwable t) {
            sum.append("ERROR ").append(android.util.Log.getStackTraceString(t));
        }
        try {
            Palette p = Palette.get(app);
            String pj = "{\"theme\":\"" + theme + "\",\"surface\":\"" + Contrast.hex(p.surface) + "\",\"surfaceVariant\":\"" + Contrast.hex(p.surfaceVariant)
                    + "\",\"onSurface\":\"" + Contrast.hex(p.onSurface) + "\",\"onSurfaceVariant\":\"" + Contrast.hex(p.onSurfaceVariant)
                    + "\",\"primary\":\"" + Contrast.hex(p.primary) + "\",\"onPrimary\":\"" + Contrast.hex(p.onPrimary) + "\",\"dark\":" + p.dark + ",\"image\":" + p.image + "}";
            write(new File(dir, "palette.json"), pj);
        } catch (Throwable ignored) {
        }
        write(new File(dir, name + ".done"), sum.toString());
        android.util.Log.i("KBTEST", "audit " + name + " done\n" + sum);
    }

    private static String esc(String s) {
        if (s == null) return "";
        StringBuilder b = new StringBuilder();
        for (char ch : s.toCharArray()) {
            if (ch == '"' || ch == '\\') b.append('\\').append(ch);
            else if (ch < 0x20) b.append(' ');
            else b.append(ch);
        }
        return b.toString();
    }

    private static void writeJson(File f, String surface, String theme, String title, List<ContrastProbe.Item> items, View root, String extra) {
        StringBuilder b = new StringBuilder();
        b.append("{\"surface\":\"").append(esc(surface)).append("\",\"theme\":\"").append(theme).append("\",\"window\":\"").append(esc(title))
                .append("\",\"w\":").append(root.getWidth()).append(",\"h\":").append(root.getHeight()).append(extra).append(",\"items\":[");
        for (int i = 0; i < items.size(); i++) {
            ContrastProbe.Item it = items.get(i);
            if (i > 0) b.append(',');
            b.append("{\"kind\":\"").append(it.kind).append("\",\"label\":\"").append(esc(it.label))
                    .append("\",\"view\":\"").append(esc(it.view == null ? "" : ContrastProbe.name(it.view)))
                    .append("\",\"ratio\":").append(String.format(java.util.Locale.US, "%.2f", it.ratio))
                    .append(",\"min\":").append(it.min)
                    .append(",\"fg\":\"").append(Contrast.hex(it.fg)).append("\",\"bg\":\"").append(Contrast.hex(it.bg))
                    .append("\",\"x\":").append(it.x).append(",\"y\":").append(it.y).append(",\"w\":").append(it.w).append(",\"h\":").append(it.h)
                    .append(",\"pass\":").append(it.pass).append(",\"note\":\"").append(esc(it.note)).append("\"}");
        }
        b.append("]}");
        write(f, b.toString());
    }

    private static void writeShot(File f, Bitmap b) {
        try {
            int top = 0, w = b.getWidth(), h = b.getHeight();
            int[] row = new int[w];
            outer:
            for (; top < h - 1; top++) {
                b.getPixels(row, 0, w, 0, top, w, 1);
                for (int x = 0; x < w; x += 4) if ((row[x] & 0xFFFFFF) != 0) break outer;
            }
            Bitmap crop = Bitmap.createBitmap(b, 0, top, w, h - top);
            Bitmap small = Bitmap.createScaledBitmap(crop, Math.max(1, w / 2), Math.max(1, (h - top) / 2), true);
            FileOutputStream o = new FileOutputStream(f);
            small.compress(Bitmap.CompressFormat.JPEG, 78, o);
            o.close();
            if (crop != b) crop.recycle();
            small.recycle();
        } catch (Throwable ignored) {
        }
    }

    private static void write(File f, String s) {
        try {
            FileOutputStream o = new FileOutputStream(f);
            o.write(s.getBytes("UTF-8"));
            o.close();
        } catch (Throwable ignored) {
        }
    }

    static View findKbView(View v) {
        if (v == null) return null;
        if (Gestures.keyboard(v) != null) return v;
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) {
                View r = findKbView(g.getChildAt(i));
                if (r != null) return r;
            }
        }
        return null;
    }

    // ------------------------------------------------------------------ 3.17 authenticator (CI)

    private static void auth(final Context c, String w) throws Exception {
        if ("authseed".equals(w)) {
            java.util.List<Totp.Spec> l = new java.util.ArrayList<Totp.Spec>();
            String[] uris = {
                    "otpauth://totp/Google:alice@gmail.com?secret=JBSWY3DPEHPK3PXP&issuer=Google",
                    "otpauth://totp/Binance:milad?secret=HXDMVJECJJWSRB3HWIZR4IFUGFTMXBOZ&issuer=Binance",
                    "otpauth://totp/GitHub:Miladx79?secret=GEZDGNBVGY3TQOJQGEZDGNBVGY3TQOJQ&issuer=GitHub&algorithm=SHA256&digits=8&period=60",
                    "otpauth://hotp/Bank%20Melli:card?secret=MFRGGZDFMZTWQ2LK&issuer=Bank%20Melli&counter=3",
                    "otpauth://totp/my%20vps?secret=ONSWG4TFOQYTEMY"};
            for (String u : uris) l.add(Totp.parse(u));
            android.util.Log.i("KBTEST", "authseed added=" + AuthStore.add(c, l) + " total=" + AuthStore.count(c));
        } else if ("authclear".equals(w)) {
            QuickFill.save(c, AuthStore.CAT, new java.util.ArrayList<QuickFill.Item>());
        } else if ("authcheck".equals(w)) {
            byte[] k1 = "12345678901234567890".getBytes("US-ASCII");
            boolean rfc = "94287082".equals(Totp.hotp(k1, "HmacSHA1", 8, 59 / 30)) && "755224".equals(Totp.hotp(k1, "HmacSHA1", 6, 0))
                    && "46119246".equals(Totp.hotp("12345678901234567890123456789012".getBytes("US-ASCII"), "HmacSHA256", 8, 59 / 30));
            java.util.List<AuthStore.Account> all = AuthStore.list(c);
            java.util.List<Totp.Spec> specs = new java.util.ArrayList<Totp.Spec>();
            for (AuthStore.Account a : all) specs.add(a.spec);
            java.util.List<String> qs = AuthMigration.encode(specs);
            int back = 0;
            boolean qr = true;
            for (String q : qs) {
                AuthMigration.Batch b = AuthMigration.decode(q);
                back += b == null ? 0 : b.accounts.size();
                android.graphics.Bitmap bm = ToolsPanel.qrBitmap(io.nayuki.qrcodegen.QrCode.encodeText(q, io.nayuki.qrcodegen.QrCode.Ecc.MEDIUM));
                qr &= q.equals(QrDecode.decode(bm));
            }
            String ga = "otpauth-migration://offline?data=CjMKCkhlbGxvId6tvu8SGEV4YW1wbGU6YWxpY2VAZ29vZ2xlLmNvbRoHRXhhbXBsZSABKAEwAhABGAEgACjtvMKOBg%3D%3D";
            AuthMigration.Batch gb = AuthMigration.decode(ga);
            boolean gaOk = gb != null && gb.accounts.size() == 1 && "JBSWY3DPEHPK3PXP".equals(Totp.base32(gb.accounts.get(0).key));
            android.util.Log.i("KBTEST", "authcheck rfc=" + rfc + " accounts=" + all.size() + " mig=" + (back == all.size()) + " codes=" + qs.size() + " qr=" + qr + " ga=" + gaOk);
        } else if ("authopen".equals(w)) {
            c.startActivity(new Intent(c, AuthActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } else if (w.startsWith("authdo:")) {
            final AuthActivity a = AuthActivity.sLast.get();
            if (a == null) return;
            String x = w.substring(7);
            if ("key".equals(x)) a.enterKey();
            else if ("settings".equals(x)) a.settings();
            else if ("transfer".equals(x)) a.transfer();
            else if ("export".equals(x)) {
                java.util.List<Totp.Spec> sp = new java.util.ArrayList<Totp.Spec>();
                for (AuthStore.Account ac : AuthStore.list(a)) sp.add(ac.spec);
                a.showQr(AuthMigration.encode(sp), Lang.t("صادر کردن حساب‌ها"), false);
            } else if ("import".equals(x)) {
                // what a scan of Google's transfer code hands back
                java.util.List<String> l = new java.util.ArrayList<String>();
                l.add("otpauth-migration://offline?data=CjMKCkhlbGxvId6tvu8SGEV4YW1wbGU6YWxpY2VAZ29vZ2xlLmNvbRoHRXhhbXBsZSABKAEwAhABGAEgACjtvMKOBg%3D%3D");
                a.importCodes(l);
            } else if ("hide".equals(x)) {
                AuthStore.sp(a).edit().putBoolean("km_auth_hide", !AuthStore.hideCodes(a)).apply();
                a.fill();
            }
        } else if ("authscan".equals(w)) {
            c.startActivity(new Intent(c, AuthScanActivity.class).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } else if ("authstate".equals(w)) {
            StringBuilder b = new StringBuilder();
            for (AuthStore.Account a : AuthStore.list(c)) b.append(a.title()).append('=').append(Totp.code(a.spec, System.currentTimeMillis())).append(a.spec.hotp() ? "(h" + a.spec.counter + ")" : "").append("; ");
            android.util.Log.i("KBTEST", "authstate " + b);
        }
    }
}
