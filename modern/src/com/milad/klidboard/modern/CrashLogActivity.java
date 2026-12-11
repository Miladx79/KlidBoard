package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;

/** Shows the last crash report so the user can send it for fixing. */
public class CrashLogActivity extends Activity {
    private String text;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setTitle("گزارش آخرین خطا");
        final File f = new File(getFilesDir(), "last_crash.txt");
        text = read(f);
        int pad = (int) (16 * getResources().getDisplayMetrics().density);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(pad, pad, pad, pad);
        LinearLayout buttons = new LinearLayout(this);
        buttons.setGravity(Gravity.CENTER);
        Button copy = new Button(this);
        copy.setText("کپی");
        Button share = new Button(this);
        share.setText("ارسال");
        Button clear = new Button(this);
        clear.setText("پاک کردن");
        buttons.addView(copy);
        buttons.addView(share);
        buttons.addView(clear);
        final TextView tv = new TextView(this);
        tv.setTextIsSelectable(true);
        tv.setTextColor(Ios.fg(this));
        tv.setTypeface(Typeface.MONOSPACE);
        tv.setTextSize(11f);
        tv.setText(text == null ? "هیچ خطایی ثبت نشده 👌" : text);
        ScrollView sv = new ScrollView(this);
        sv.addView(tv);
        root.addView(buttons);
        root.addView(sv, new LinearLayout.LayoutParams(-1, -1));
        setContentView(root);
        copy.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (text == null) return;
                ((ClipboardManager) getSystemService(CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("Klid Board crash", text));
                Lang.toast(CrashLogActivity.this, "کپی شد", Toast.LENGTH_SHORT).show();
            }
        });
        share.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (text == null) return;
                Intent i = new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text);
                startActivity(Intent.createChooser(i, "ارسال گزارش خطا"));
            }
        });
        clear.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                f.delete();
                text = null;
                tv.setText("هیچ خطایی ثبت نشده 👌");
            }
        });
    }

    private static String read(File f) {
        if (!f.exists()) return null;
        try {
            FileInputStream in = new FileInputStream(f);
            byte[] b = new byte[(int) Math.min(f.length(), 200000)];
            int n = in.read(b);
            in.close();
            return new String(b, 0, Math.max(n, 0), "UTF-8");
        } catch (Throwable t) {
            return null;
        }
    }
}
