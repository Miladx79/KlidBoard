package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;

/**
 * 3.19 (asr): «صدا به متن» – any voice note, recording or video shared to Klid Board (or picked) becomes text,
 * offline: decoded with the phone's own codecs, resampled to 16 kHz and read by the tinyasr full-context pass.
 */
public class TranscribeActivity extends Activity {
    private Uri uri;
    private TextView name, status, result;
    private ProgressBar bar;
    private short[] pcm;
    private int pcmLen;
    private String text = "", timed = "", lang;
    private boolean showTimed, running;
    private volatile boolean decodeCancel;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        build();
        Intent i = getIntent();
        Uri u = null;
        if (Intent.ACTION_SEND.equals(i.getAction())) u = i.getParcelableExtra(Intent.EXTRA_STREAM);
        else if (Intent.ACTION_VIEW.equals(i.getAction())) u = i.getData();
        if (u != null) start(u);
        else if (i.getBooleanExtra("pick", false)) pick();
        else if (i.getStringExtra("testpath") != null) startRaw(i.getStringExtra("testpath"));
    }

    @Override protected void onDestroy() {
        super.onDestroy();
        decodeCancel = true;
        if (running) AsrEngine.get(this).cancelFile();
    }

    private void build() {
        LinearLayout col = Ios.page(this, Lang.t("صدا به متن"), true, "km_s_upload", Ios.ORANGE);
        LinearLayout g = Ios.section(col, null, null);
        int p = Ui.dp(this, 18);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(p, Ui.dp(this, 12), p, Ui.dp(this, 14));
        name = Ui.text(this, Lang.t("فایلی انتخاب نشده"), 15.5f, Ios.fg(this), true);
        name.setGravity(Lang.en() ? Gravity.LEFT : Gravity.RIGHT);
        box.addView(name);
        status = Ui.text(this, "", 13, Ios.fg2(this), false);
        status.setTag("tr:status");
        status.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 8));
        status.setGravity(Lang.en() ? Gravity.LEFT : Gravity.RIGHT);
        box.addView(status);
        bar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        bar.setMax(1000);
        bar.setVisibility(View.GONE);
        box.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Ui.dp(this, 8)));
        g.addView(box);

        LinearLayout btns = new LinearLayout(this);
        btns.setPadding(Ui.dp(this, 12), 0, Ui.dp(this, 12), Ui.dp(this, 12));
        btns.addView(btn(Lang.t("فایل دیگه"), false, new View.OnClickListener() {
            @Override public void onClick(View v) {
                pick();
            }
        }), weight());
        btns.addView(btn(Lang.t("زبان"), false, new View.OnClickListener() {
            @Override public void onClick(View v) {
                chooseLang();
            }
        }), weight());
        g.addView(btns);

        g = Ios.section(col, Lang.t("متن"), null);
        result = Ui.text(this, "", 16.5f, Ios.fg(this), false);
        result.setTag("tr:result");
        result.setTextIsSelectable(true);
        result.setLineSpacing(Ui.dp(this, 4), 1f);
        result.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        result.setPadding(p, Ui.dp(this, 8), p, Ui.dp(this, 14));
        result.setMinHeight(Ui.dp(this, 120));
        g.addView(result);
        LinearLayout acts = new LinearLayout(this);
        acts.setPadding(Ui.dp(this, 12), 0, Ui.dp(this, 12), Ui.dp(this, 12));
        acts.addView(btn(Lang.t("کپی"), true, new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s = showTimed ? timed : text;
                if (s.isEmpty()) return;
                android.content.ClipboardManager cm = (android.content.ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                cm.setPrimaryClip(android.content.ClipData.newPlainText("text", s));
                Toast.makeText(TranscribeActivity.this, Lang.t("کپی شد"), Toast.LENGTH_SHORT).show();
            }
        }), weight());
        acts.addView(btn(Lang.t("اشتراک"), false, new View.OnClickListener() {
            @Override public void onClick(View v) {
                String s = showTimed ? timed : text;
                if (s.isEmpty()) return;
                startActivity(Intent.createChooser(new Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, s), null));
            }
        }), weight());
        acts.addView(btn(Lang.t("زمان‌بندی"), false, new View.OnClickListener() {
            @Override public void onClick(View v) {
                showTimed = !showTimed;
                result.setText(showTimed ? timed : text);
            }
        }), weight());
        g.addView(acts);
    }

    private LinearLayout.LayoutParams weight() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, Ui.dp(this, 44), 1f);
        lp.setMargins(Ui.dp(this, 4), 0, Ui.dp(this, 4), 0);
        return lp;
    }

    private TextView btn(String s, boolean main, View.OnClickListener l) {
        int accent = Ios.accent(this);
        TextView t = Ui.text(this, s, 14, main ? 0xFFFFFFFF : accent, true);
        t.setGravity(Gravity.CENTER);
        t.setBackground(Ui.ripple(Ui.round(main ? accent : Ui.alpha(accent, 0x22), Ui.dp(this, 22)), 0x33FFFFFF));
        t.setOnClickListener(l);
        return t;
    }

    private void pick() {
        Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT).addCategory(Intent.CATEGORY_OPENABLE).setType("*/*")
                .putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"audio/*", "video/*"});
        try {
            AppLock.keepOpenForPicker();
        } catch (Throwable ignored) {
        }
        try {
            startActivityForResult(i, 51);
        } catch (Throwable t) {
            Toast.makeText(this, String.valueOf(t.getMessage()), Toast.LENGTH_SHORT).show();
        }
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == 51 && res == RESULT_OK && data != null && data.getData() != null) start(data.getData());
    }

    private void chooseLang() {
        final List<String> in = AsrModels.installedLangs(this);
        final String[] items = new String[in.size() + 1];
        items[0] = Lang.t("خودکار");
        for (int i = 0; i < in.size(); i++) items[i + 1] = AsrModels.langName(in.get(i));
        Ui.show(new AlertDialog.Builder(this).setTitle(Lang.t("زبان")).setItems(items, new DialogInterface.OnClickListener() {
            @Override public void onClick(DialogInterface d, int w) {
                lang = w == 0 ? null : in.get(w - 1);
                if (pcm != null) recognise();
            }
        }));
    }

    // ------------------------------------------------------------------ decode
    private void start(final Uri u) {
        uri = u;
        String n = null;
        try {
            android.database.Cursor c = getContentResolver().query(u, new String[]{android.provider.OpenableColumns.DISPLAY_NAME}, null, null, null);
            if (c != null) {
                if (c.moveToFirst()) n = c.getString(0);
                c.close();
            }
        } catch (Throwable ignored) {
        }
        name.setText(n == null ? u.getLastPathSegment() : n);
        if (AsrModels.installedModels(this).isEmpty()) {
            status.setText(Lang.t("اول یه مدل زبان دانلود کن"));
            startActivity(new Intent(this, AsrActivity.class));
            return;
        }
        status.setText(Lang.t("در حال خواندن فایل…"));
        bar.setVisibility(View.VISIBLE);
        bar.setProgress(0);
        result.setText("");
        decodeCancel = false;
        new Thread(new Runnable() {
            @Override public void run() {
                final String err = decode(u);
                runOnUiThread(new Runnable() {
                    @Override public void run() {
                        if (isFinishing()) return;
                        if (err != null) {
                            bar.setVisibility(View.GONE);
                            status.setText(Lang.t("این فایل خونده نشد") + ": " + err);
                            return;
                        }
                        recognise();
                    }
                });
            }
        }, "kelk-decode").start();
    }

    /** Debug builds (CI): a raw 16 kHz s16le file. */
    private void startRaw(String path) {
        try {
            java.io.File f = new java.io.File(path);
            byte[] b = new byte[(int) f.length()];
            java.io.FileInputStream in = new java.io.FileInputStream(f);
            int off = 0, r;
            while (off < b.length && (r = in.read(b, off, b.length - off)) > 0) off += r;
            in.close();
            pcm = new short[b.length / 2];
            ByteBuffer.wrap(b).order(ByteOrder.LITTLE_ENDIAN).asShortBuffer().get(pcm);
            pcmLen = pcm.length;
            name.setText(f.getName());
            recognise();
        } catch (Throwable t) {
            status.setText(String.valueOf(t));
        }
    }

    private void add(short v) {
        if (pcm == null) pcm = new short[16000 * 60];
        if (pcmLen == pcm.length) {
            short[] n = new short[pcm.length * 2];
            System.arraycopy(pcm, 0, n, 0, pcmLen);
            pcm = n;
        }
        pcm[pcmLen++] = v;
    }

    /** Decodes the first audio track to 16 kHz mono PCM16; null = fine, else why not. */
    private String decode(Uri u) {
        MediaExtractor ex = new MediaExtractor();
        MediaCodec dec = null;
        pcm = null;
        pcmLen = 0;
        try {
            ex.setDataSource(this, u, null);
            int track = -1;
            MediaFormat fmt = null;
            for (int i = 0; i < ex.getTrackCount(); i++) {
                MediaFormat f = ex.getTrackFormat(i);
                String mime = f.getString(MediaFormat.KEY_MIME);
                if (mime != null && mime.startsWith("audio/")) {
                    track = i;
                    fmt = f;
                    break;
                }
            }
            if (track < 0) return Lang.t("صدایی توی این فایل نیست");
            ex.selectTrack(track);
            final long dur = fmt.containsKey(MediaFormat.KEY_DURATION) ? fmt.getLong(MediaFormat.KEY_DURATION) : 0;
            dec = MediaCodec.createDecoderByType(fmt.getString(MediaFormat.KEY_MIME));
            dec.configure(fmt, null, null, 0);
            dec.start();
            int rate = fmt.getInteger(MediaFormat.KEY_SAMPLE_RATE);
            int ch = fmt.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
            boolean floatPcm = false;
            double pos = 0;       // position in the source, in source samples (frames)
            double step = rate / 16000.0;
            float prev = 0;
            long frame = 0;
            MediaCodec.BufferInfo info = new MediaCodec.BufferInfo();
            boolean inDone = false, outDone = false;
            long lastUi = 0;
            while (!outDone && !decodeCancel) {
                if (!inDone) {
                    int ii = dec.dequeueInputBuffer(10000);
                    if (ii >= 0) {
                        ByteBuffer ib = dec.getInputBuffer(ii);
                        int n = ex.readSampleData(ib, 0);
                        if (n < 0) {
                            dec.queueInputBuffer(ii, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
                            inDone = true;
                        } else {
                            dec.queueInputBuffer(ii, 0, n, ex.getSampleTime(), 0);
                            ex.advance();
                        }
                    }
                }
                int oi = dec.dequeueOutputBuffer(info, 10000);
                if (oi == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    MediaFormat of = dec.getOutputFormat();
                    rate = of.getInteger(MediaFormat.KEY_SAMPLE_RATE);
                    ch = of.getInteger(MediaFormat.KEY_CHANNEL_COUNT);
                    step = rate / 16000.0;
                    if (Build.VERSION.SDK_INT >= 24 && of.containsKey(MediaFormat.KEY_PCM_ENCODING))
                        floatPcm = of.getInteger(MediaFormat.KEY_PCM_ENCODING) == android.media.AudioFormat.ENCODING_PCM_FLOAT;
                } else if (oi >= 0) {
                    ByteBuffer ob = dec.getOutputBuffer(oi);
                    if (ob != null && info.size > 0) {
                        ob.position(info.offset);
                        ob.limit(info.offset + info.size);
                        ByteBuffer bb = ob.slice().order(ByteOrder.nativeOrder());
                        int bytesPer = floatPcm ? 4 : 2;
                        int frames = info.size / (bytesPer * ch);
                        for (int f = 0; f < frames; f++) {
                            float sum = 0;
                            for (int c = 0; c < ch; c++) {
                                int at = (f * ch + c) * bytesPer;
                                sum += floatPcm ? bb.getFloat(at) : bb.getShort(at) / 32768f;
                            }
                            float v = sum / ch;
                            // linear resampling to 16 kHz
                            while (pos <= frame) {
                                float t = (float) (pos - (frame - 1));
                                float s = prev + (v - prev) * Math.max(0f, Math.min(1f, t));
                                add((short) Math.max(-32768, Math.min(32767, s * 32767f)));
                                pos += step;
                            }
                            prev = v;
                            frame++;
                        }
                    }
                    dec.releaseOutputBuffer(oi, false);
                    if ((info.flags & MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) outDone = true;
                    long now = System.currentTimeMillis();
                    if (dur > 0 && now - lastUi > 200) {
                        lastUi = now;
                        final int pr = (int) Math.min(1000, info.presentationTimeUs * 300 / dur);
                        runOnUiThread(new Runnable() {
                            @Override public void run() {
                                bar.setProgress(pr);
                            }
                        });
                    }
                }
            }
            if (pcmLen < 1600) return Lang.t("صدایی توی این فایل نیست");
            return null;
        } catch (Throwable t) {
            return t.getClass().getSimpleName() + (t.getMessage() == null ? "" : ": " + t.getMessage());
        } finally {
            try {
                if (dec != null) {
                    dec.stop();
                    dec.release();
                }
            } catch (Throwable ignored) {
            }
            ex.release();
        }
    }

    // ------------------------------------------------------------------ recognise
    private void recognise() {
        if (pcm == null || pcmLen == 0) return;
        running = true;
        bar.setVisibility(View.VISIBLE);
        final int secs = pcmLen / 16000;
        status.setText(Lang.digits(Lang.t("در حال تبدیل به متن…") + " (" + secs / 60 + ":" + String.format(java.util.Locale.US, "%02d", secs % 60) + ")"));
        final long t0 = System.currentTimeMillis();
        AsrEngine.get(this).transcribe(pcm, pcmLen, lang, new AsrEngine.FileListener() {
            @Override public void onProgress(float p, String sofar) {
                if (isFinishing()) return;
                bar.setProgress(300 + (int) (700 * Math.max(0, p)));
                result.setText(sofar);
            }

            @Override public void onDone(String t, String lg, String tm) {
                running = false;
                if (isFinishing()) return;
                text = t;
                timed = tm;
                bar.setVisibility(View.GONE);
                long ms = System.currentTimeMillis() - t0;
                status.setText(Lang.digits(AsrModels.langName(lg) + " · " + secs + Lang.t(" ثانیه صدا") + " · " + (ms / 100) / 10.0 + Lang.t(" ثانیه طول کشید")));
                result.setText(showTimed ? timed : text);
                android.util.Log.i(AsrEngine.TAG, "transcribe done lang=" + lg + " sec=" + secs + " ms=" + ms + " text=" + t.replace('\n', '⏎'));
            }

            @Override public void onError(String why) {
                running = false;
                if (isFinishing()) return;
                bar.setVisibility(View.GONE);
                status.setText("nomodel".equals(why) ? Lang.t("اول یه مدل زبان دانلود کن") : Lang.t("خطا") + ": " + why);
            }
        });
    }
}
