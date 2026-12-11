package com.milad.klidboard.backup;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/**
 * KlidBoard-modern backup/restore using the system file picker (Storage Access Framework).
 * Works on every Android version without storage permissions, and the file survives uninstalling the app.
 * Restores also accept the old backups the original app wrote to /sdcard/KlidBoard (setting.xml, savedtext.db).
 */
public abstract class BackupFlow extends Activity {
    private static final int REQ = 4242;

    /** true = settings (shared prefs xml), false = saved texts database. */
    protected abstract boolean settings();

    /** true = make a backup, false = restore. */
    protected abstract boolean backup();

    private File target() {
        File data = new File(getApplicationInfo().dataDir);
        return settings()
                ? new File(data, "shared_prefs/" + getPackageName() + "_preferences.xml")
                : new File(data, "databases/savedtext.db");
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        if (b != null) return;
        Intent i;
        if (backup()) {
            if (!target().exists()) {
                toast(settings() ? "هنوز تنظیماتی برای پشتیبان‌گیری ذخیره نشده" : "هنوز متنی ذخیره نشده");
                finish();
                return;
            }
            i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType(settings() ? "text/xml" : "application/octet-stream");
            i.putExtra(Intent.EXTRA_TITLE, settings() ? "KlidBoard-settings.xml" : "KlidBoard-savedtext.db");
        } else {
            i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
            i.addCategory(Intent.CATEGORY_OPENABLE);
            i.setType("*/*");
            toast(settings() ? "فایل پشتیبان تنظیمات را انتخاب کنید (KlidBoard-settings.xml یا setting.xml قدیمی)"
                             : "فایل پشتیبان متن‌ها را انتخاب کنید (KlidBoard-savedtext.db یا savedtext.db قدیمی)");
        }
        try {
            startActivityForResult(i, REQ);
        } catch (Throwable t) {
            toast("انتخابگر فایل در این گوشی پیدا نشد");
            finish();
        }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        Uri uri = (req == REQ && res == RESULT_OK && data != null) ? data.getData() : null;
        if (uri == null) { finish(); return; }
        boolean restarted = false;
        try {
            if (backup()) {
                OutputStream os = getContentResolver().openOutputStream(uri, "w");
                InputStream is = new FileInputStream(target());
                copy(is, os);
                toast("پشتیبان با موفقیت ذخیره شد ✅");
            } else {
                byte[] bytes = readAll(getContentResolver().openInputStream(uri));
                String head = new String(bytes, 0, Math.min(bytes.length, 400), "UTF-8");
                boolean ok = settings() ? head.contains("<map") : head.startsWith("SQLite format 3");
                if (!ok) {
                    toast("این فایل، پشتیبان کلید برد نیست");
                } else {
                    File t = target();
                    t.getParentFile().mkdirs();
                    if (!settings()) {
                        new File(t.getPath() + "-journal").delete();
                        new File(t.getPath() + "-wal").delete();
                        new File(t.getPath() + "-shm").delete();
                    }
                    FileOutputStream fos = new FileOutputStream(t);
                    fos.write(bytes);
                    fos.close();
                    toast("با موفقیت بازگردانی شد ✅");
                    restarted = true;
                }
            }
        } catch (Throwable t) {
            toast(com.milad.klidboard.modern.Lang.f("خطا: %s", String.valueOf(t.getMessage())));
        }
        finish();
        if (restarted) {
            // reload everything from the restored files (same as the original app did)
            Process.killProcess(Process.myPid());
        }
    }

    private void toast(String s) {
        com.milad.klidboard.modern.Lang.toast(getApplicationContext(), s, Toast.LENGTH_LONG).show();
    }

    private static void copy(InputStream is, OutputStream os) throws java.io.IOException {
        byte[] buf = new byte[16384];
        int n;
        while ((n = is.read(buf)) > 0) os.write(buf, 0, n);
        os.flush();
        os.close();
        is.close();
    }

    private static byte[] readAll(InputStream is) throws java.io.IOException {
        java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
        copy(is, bos);
        return bos.toByteArray();
    }
}
