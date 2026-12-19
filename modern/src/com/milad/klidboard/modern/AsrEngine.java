package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioFormat;
import android.media.AudioRecord;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 3.19 (asr): Klid Board's own offline speech recognition – tinyasr models on one worker thread.
 * <ul>
 * <li>Live dictation ({@link #dictate}): our own 16 kHz microphone capture → streaming text (greedy) with a
 * full-context second pass per sentence, punctuation and end-of-turn from the model itself.</li>
 * <li>Auto language: with models for several languages installed, tinylid hears the speech as it grows (1.5 / 3 / 6 s);
 * a sure verdict for another model's language replays the whole capture in it. Until a verdict, sentences are held
 * back as live text so nothing is typed in the wrong language.</li>
 * <li>Whole recordings ({@link #transcribe}): the full-context pass piece by piece, with paragraphs and timings.</li>
 * </ul>
 * Nothing leaves the phone. Models stay loaded a while after use (pref km_asr_keep) and then free their ~50 MB.
 */
public final class AsrEngine {
    static final String TAG = "KMASR";
    private static AsrEngine sInstance;

    private final Context app;
    private final SharedPreferences sp;
    private final Handler worker;
    private final Map<String, Long> loaded = new LinkedHashMap<String, Long>(4, 0.75f, true);
    private long lid;
    private boolean pinned;
    private int threads = 1;

    public static synchronized AsrEngine get(Context c) {
        if (sInstance == null) sInstance = new AsrEngine(c.getApplicationContext());
        return sInstance;
    }

    private AsrEngine(Context c) {
        app = c;
        sp = PreferenceManager.getDefaultSharedPreferences(c);
        HandlerThread t = new HandlerThread("kelk-asr", Process.THREAD_PRIORITY_URGENT_DISPLAY);
        t.start();
        worker = new Handler(t.getLooper());
    }

    public static boolean available() {
        return AsrNative.available();
    }

    // ------------------------------------------------------------------ models (worker thread)

    private void pin() {
        if (pinned) return;
        pinned = true;
        int big = 0;
        try {
            big = AsrNative.pinBigCores();
        } catch (Throwable ignored) {
        }
        String pref = sp.getString("km_asr_threads", "auto");
        int cores = Runtime.getRuntime().availableProcessors();
        if ("auto".equals(pref)) threads = big > 0 ? Math.min(big, 4) : Math.max(1, Math.min(2, cores / 2));
        else {
            try {
                threads = Math.max(1, Integer.parseInt(pref));
            } catch (Throwable t) {
                threads = 2;
            }
        }
        Log.i(TAG, "pinned big=" + big + " threads=" + threads);
    }

    /** Loads (or reuses) a model; worker thread. 0 and an error in {@code err[0]} on failure. */
    private long model(String id, String[] err) {
        pin();
        Long h = loaded.get(id);
        if (h != null) return h;
        int max = sp.getBoolean(AsrModels.PREF_AUTO, true) ? 2 : 1;
        while (loaded.size() >= max) {
            Iterator<Map.Entry<String, Long>> it = loaded.entrySet().iterator();
            Map.Entry<String, Long> e = it.next();
            AsrNative.free(e.getValue());
            it.remove();
        }
        File f = AsrModels.modelFile(app, id);
        File vad = AsrModels.supportFile(app, "vad");
        File par = AsrModels.supportFile(app, "par");
        if (f.length() < 1000 || vad.length() < 1000) {
            if (err != null) err[0] = "missing";
            return 0;
        }
        long t0 = SystemClock.elapsedRealtime();
        long m = AsrNative.load(f.getPath(), vad.getPath(), par.length() > 1000 && sp.getBoolean("km_asr_para", true) ? par.getPath() : null, threads);
        if (m == 0) {
            if (err != null) err[0] = AsrNative.lastError();
            return 0;
        }
        Log.i(TAG, "loaded " + id + " langs=" + AsrNative.langs(m) + " in " + (SystemClock.elapsedRealtime() - t0) + " ms");
        loaded.put(id, m);
        return m;
    }

    private long lidModel() {
        if (lid != 0) return lid;
        File l = AsrModels.supportFile(app, "lid"), vad = AsrModels.supportFile(app, "vad");
        if (l.length() < 1000) return 0;
        lid = AsrNative.lidLoad(l.getPath(), vad.getPath());
        return lid;
    }

    private final Runnable idle = new Runnable() {
        @Override public void run() {
            if (dictation != null || busy > 0) return;
            for (Long h : loaded.values()) AsrNative.free(h);
            loaded.clear();
            if (lid != 0) AsrNative.lidFree(lid);
            lid = 0;
            Log.i(TAG, "models freed (idle)");
        }
    };
    private int busy;

    private void touch() {
        worker.removeCallbacks(idle);
        String keep = sp.getString("km_asr_keep", "60");
        if ("always".equals(keep)) return;
        long sec = 60;
        try {
            sec = Long.parseLong(keep);
        } catch (Throwable ignored) {
        }
        worker.postDelayed(idle, sec * 1000);
    }

    void unloadIf(final String id) {
        worker.post(new Runnable() {
            @Override public void run() {
                Long h = loaded.remove(id);
                if (h != null) AsrNative.free(h);
            }
        });
    }

    /** Warms the default model up (the keyboard's voice page calls this as it opens). */
    public void preload() {
        if (!available()) return;
        worker.post(new Runnable() {
            @Override public void run() {
                AsrModels.Model m = AsrModels.defaultModel(app);
                if (m != null) model(m.id, null);
                touch();
            }
        });
    }

    /** Checks a downloaded model loads; null = fine, else the reason. Runs on the calling (download) thread. */
    String probe(String id) {
        if (!available()) return "native";
        File f = AsrModels.modelFile(app, id), vad = AsrModels.supportFile(app, "vad");
        long m = AsrNative.load(f.getPath(), vad.getPath(), null, 1);
        if (m == 0) return AsrNative.lastError();
        AsrNative.free(m);
        return null;
    }

    /** The languages a model file knows ("en,fa"), or null when it is not a model. */
    String probeLangs(File f) {
        if (!available()) return null;
        File vad = AsrModels.supportFile(app, "vad");
        if (vad.length() < 1000) {
            try {
                AsrModels.fetch(app, AsrModels.SUPPORT[0][1], true, vad, null, 0, 0);
            } catch (Throwable t) {
                return null;
            }
        }
        long m = AsrNative.load(f.getPath(), vad.getPath(), null, 1);
        if (m == 0) return null;
        String l = AsrNative.langs(m);
        AsrNative.free(m);
        return l == null || l.isEmpty() ? null : l;
    }

    // ------------------------------------------------------------------ live dictation

    public interface Listener {
        /** "loading", "listening", "nomodel", "permission", "mic", "error:<why>" (main thread). */
        void onState(String state, String detail);

        /** The open (not final yet) text; empty when nothing is open (main thread). */
        void onPartial(String text);

        /** A finished sentence to type (main thread). */
        void onCommit(String text, String lang);

        /** 0..1 microphone level (main thread, ~10 per second). */
        void onLevel(float level);

        /** The language heard / switched to (main thread). */
        void onLanguage(String lang, boolean sure);

        /** The dictation ended: by stop(), silence or an error (main thread). */
        void onEnd(String reason);
    }

    private Dictation dictation;
    private final Handler main = new Handler(Looper.getMainLooper());

    /**
     * Starts listening. {@code lang}: a language code to force (its model), or null for auto / the default model.
     */
    public Dictation dictate(String lang, Listener l) {
        if (dictation != null) dictation.cancel();
        dictation = new Dictation(lang, l);
        dictation.begin();
        return dictation;
    }

    public final class Dictation {
        private final String forced;
        private final Listener l;
        private volatile boolean stopping, cancelled, ended;
        private AudioRecord rec;
        private Thread recThread;
        private short[] capture = new short[16000 * 30];
        private int captured;
        private long session;
        private String modelId, sessionLangs;
        private boolean multi;           // several installed models: tinylid picks between them
        private boolean confirmed;       // the language is settled: sentences are typed as they finish
        private final List<String> held = new ArrayList<String>();
        private int lidStep;
        private float speechSec;
        private long lastVoice;
        private String lastPartial = "";
        private int replayFrom;          // samples already pushed into the current session

        Dictation(String forced, Listener l) {
            this.forced = forced;
            this.l = l;
        }

        private void ui(Runnable r) {
            main.post(r);
        }

        private void state(final String s, final String d) {
            ui(new Runnable() {
                @Override public void run() {
                    if (!cancelled) l.onState(s, d);
                }
            });
        }

        void begin() {
            if (!available()) {
                state("error:native", AsrNative.loadError);
                end("native");
                return;
            }
            List<AsrModels.Model> in = AsrModels.installedModels(app);
            if (in.isEmpty() || !AsrModels.supportReady(app)) {
                state("nomodel", null);
                end("nomodel");
                return;
            }
            AsrModels.Model m = forced != null ? AsrModels.modelFor(app, forced) : AsrModels.defaultModel(app);
            modelId = m.id;
            multi = forced == null && sp.getBoolean(AsrModels.PREF_AUTO, true) && distinctModels(in) > 1;
            confirmed = !multi;
            sessionLangs = forced != null && m.langs.contains(",") ? AsrModels.resolve(app, m, forced) : null;
            state("loading", m.title());
            lastVoice = SystemClock.elapsedRealtime();
            worker.post(new Runnable() {
                @Override public void run() {
                    worker.removeCallbacks(idle);
                    String[] err = new String[1];
                    long h = AsrEngine.this.model(modelId, err);
                    if (cancelled) return;
                    if (h == 0) {
                        state("error:load", err[0]);
                        end("load");
                        return;
                    }
                    session = AsrNative.sessionNew(h, sessionLangs, sessionLangs, beam(), sp.getBoolean("km_asr_lowcpu", false));
                    replayFrom = 0;
                    if (multi) lidModel();
                    startMic();
                }
            });
        }

        private int distinctModels(List<AsrModels.Model> in) {
            return in.size();
        }

        private int beam() {
            String b = sp.getString("km_asr_beam", "4");
            try {
                return Integer.parseInt(b);
            } catch (Throwable t) {
                return 4;
            }
        }

        private void startMic() {
            try {
                int min = AudioRecord.getMinBufferSize(16000, AudioFormat.CHANNEL_IN_MONO, AudioFormat.ENCODING_PCM_16BIT);
                rec = new AudioRecord(MediaRecorder.AudioSource.VOICE_RECOGNITION, 16000, AudioFormat.CHANNEL_IN_MONO,
                        AudioFormat.ENCODING_PCM_16BIT, Math.max(min, 16000));
                if (rec.getState() != AudioRecord.STATE_INITIALIZED) throw new IllegalStateException("mic");
                if (sp.getBoolean("km_asr_ns", true)) {
                    try {
                        if (android.media.audiofx.NoiseSuppressor.isAvailable())
                            android.media.audiofx.NoiseSuppressor.create(rec.getAudioSessionId()).setEnabled(true);
                    } catch (Throwable ignored) {
                    }
                }
                rec.startRecording();
            } catch (Throwable t) {
                state("mic", String.valueOf(t.getMessage()));
                releaseMic();
                end("mic");
                return;
            }
            state("listening", modelId);
            recThread = new Thread(new Runnable() {
                @Override public void run() {
                    Process.setThreadPriority(Process.THREAD_PRIORITY_URGENT_AUDIO);
                    short[] buf = new short[1600];
                    while (!stopping && !cancelled) {
                        int n = rec.read(buf, 0, buf.length);
                        if (n <= 0) {
                            if (n < 0) break;
                            continue;
                        }
                        final short[] chunk = new short[n];
                        System.arraycopy(buf, 0, chunk, 0, n);
                        level(chunk);
                        worker.post(new Runnable() {
                            @Override public void run() {
                                feed(chunk);
                            }
                        });
                    }
                    releaseMic();
                    worker.post(new Runnable() {
                        @Override public void run() {
                            finish();
                        }
                    });
                }
            }, "kelk-mic");
            recThread.start();
        }

        private void releaseMic() {
            try {
                if (rec != null) {
                    rec.stop();
                    rec.release();
                }
            } catch (Throwable ignored) {
            }
            rec = null;
        }

        private void level(short[] s) {
            double sum = 0;
            for (short v : s) sum += (double) v * v;
            double rms = Math.sqrt(sum / Math.max(1, s.length)) / 32768.0;
            double db = 20 * Math.log10(Math.max(rms, 1e-5));
            final float lv = (float) Math.max(0, Math.min(1, (db + 55) / 40));
            ui(new Runnable() {
                @Override public void run() {
                    if (!cancelled) l.onLevel(lv);
                }
            });
        }

        // worker thread ------------------------------------------------
        private void feed(short[] chunk) {
            if (cancelled || session == 0) return;
            if (captured + chunk.length > capture.length) {
                short[] n = new short[Math.max(capture.length * 2, captured + chunk.length)];
                System.arraycopy(capture, 0, n, 0, captured);
                capture = n;
            }
            System.arraycopy(chunk, 0, capture, captured, chunk.length);
            captured += chunk.length;
            push(chunk, chunk.length);
            replayFrom = captured;
            if (multi && !confirmed) checkLanguage();
            long silence = SystemClock.elapsedRealtime() - lastVoice;
            int stopAfter = silenceLimit();
            if (stopAfter > 0 && silence > stopAfter * 1000L && lastPartial.isEmpty() && !stopping) {
                Log.i(TAG, "auto stop after " + silence + " ms silence");
                stopping = true;
            }
        }

        private int silenceLimit() {
            try {
                return Integer.parseInt(sp.getString("km_asr_silence", "8"));
            } catch (Throwable t) {
                return 8;
            }
        }

        private void push(short[] a, int n) {
            String j = AsrNative.sessionPush(session, a, n);
            events(j);
        }

        private void events(String json) {
            if (json == null || json.length() < 3) return;
            try {
                JSONArray arr = new JSONArray(json);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject e = arr.getJSONObject(i);
                    String type = e.optString("type");
                    if ("commit".equals(type)) {
                        String t = words(e.optJSONArray("words"));
                        if (t.length() > 0) {
                            lastVoice = SystemClock.elapsedRealtime();
                            commit(t);
                        }
                    } else if ("partial".equals(type)) {
                        String t = (words(e.optJSONArray("open")) + " " + words(e.optJSONArray("tail"))).trim();
                        if (!t.equals(lastPartial)) {
                            if (t.length() > 0) lastVoice = SystemClock.elapsedRealtime();
                            lastPartial = t;
                            partial();
                        }
                    } else if ("language".equals(type)) {
                        final String lg = e.optString("lang");
                        ui(new Runnable() {
                            @Override public void run() {
                                if (!cancelled) l.onLanguage(lg, true);
                            }
                        });
                    }
                }
            } catch (Throwable t) {
                Log.w(TAG, "events " + t);
            }
        }

        private String words(JSONArray w) {
            if (w == null) return "";
            StringBuilder b = new StringBuilder();
            boolean paraLive = sp.getBoolean("km_asr_para_live", false);
            for (int i = 0; i < w.length(); i++) {
                String t = w.optJSONObject(i) == null ? "" : w.optJSONObject(i).optString("text");
                if (t.startsWith("\n")) {
                    if (paraLive) b.append(t);
                    else if (b.length() > 0 && b.charAt(b.length() - 1) != ' ') b.append(' ');
                    continue;
                }
                if (b.length() > 0 && b.charAt(b.length() - 1) != ' ' && b.charAt(b.length() - 1) != '\n') b.append(' ');
                b.append(t);
            }
            return b.toString().trim();
        }

        private void commit(String raw) {
            final String text = AsrText.clean(app, raw);
            if (!confirmed) {
                held.add(text);
                partial();
                return;
            }
            final String lg = currentLang();
            ui(new Runnable() {
                @Override public void run() {
                    if (!cancelled) l.onCommit(text, lg);
                }
            });
            if (lastPartial.length() > 0) partial();
        }

        private void partial() {
            StringBuilder b = new StringBuilder();
            for (String h : held) b.append(h).append(' ');
            b.append(AsrText.cleanLive(app, lastPartial));
            final String t = b.toString().trim();
            ui(new Runnable() {
                @Override public void run() {
                    if (!cancelled) l.onPartial(t);
                }
            });
        }

        private String currentLang() {
            String lg = session == 0 ? "" : AsrNative.sessionLang(session);
            return lg == null ? "" : lg;
        }

        /** tinylid at 1.5, 3 and 6 s of audio: a sure language of another model replays everything in that model. */
        private void checkLanguage() {
            float sec = captured / 16000f;
            float[] at = {1.5f, 3f, 6f};
            if (lidStep >= at.length || sec < at[lidStep]) return;
            lidStep++;
            long lm = lidModel();
            if (lm == 0) {
                confirm();
                return;
            }
            List<String> langs = AsrModels.installedBases(app);
            StringBuilder allowed = new StringBuilder();
            for (String s : langs) allowed.append(allowed.length() > 0 ? "," : "").append(s);
            String r = AsrNative.lidPredict(lm, capture, captured, allowed.toString());
            Log.i(TAG, "lid@" + sec + " " + r);
            if (r == null || r.isEmpty()) {
                if (lidStep >= at.length) confirm();
                return;
            }
            String body = r.contains(";") ? r.substring(r.indexOf(';') + 1) : r;
            try {
                speechSec = Float.parseFloat(r.substring(r.indexOf('=') + 1, r.indexOf(';')));
            } catch (Throwable ignored) {
            }
            String best = null;
            float bp = 0, total = 0;
            for (String p : body.split(",")) {
                int k = p.lastIndexOf(':');
                if (k <= 0) continue;
                String code = p.substring(0, k).split("[-_]")[0];
                float v = Float.parseFloat(p.substring(k + 1));
                if ("other".equals(code) || "nospeech".equals(code)) continue;
                total += v;
                if (v > bp) {
                    bp = v;
                    best = code;
                }
            }
            if (best == null || total <= 0) {
                if (lidStep >= at.length) confirm();
                return;
            }
            float p = bp / total; // among the languages we can write
            float need = speechSec < 2 ? 0.85f : speechSec < 4 ? 0.75f : 0.6f;
            if (p < need) {
                if (lidStep >= at.length) confirm();
                return;
            }
            AsrModels.Model target = AsrModels.modelFor(app, best);
            final String lang = best;
            if (target != null && !target.id.equals(modelId)) switchTo(target, lang);
            ui(new Runnable() {
                @Override public void run() {
                    if (!cancelled) l.onLanguage(lang, true);
                }
            });
            confirm();
        }

        private void switchTo(AsrModels.Model m, String lang) {
            String[] err = new String[1];
            long h = AsrEngine.this.model(m.id, err);
            if (h == 0) return;
            Log.i(TAG, "switch " + modelId + " -> " + m.id + " (" + lang + "), replay " + captured);
            AsrNative.sessionFree(session);
            held.clear();
            lastPartial = "";
            modelId = m.id;
            sessionLangs = m.langs.contains(",") ? AsrModels.resolve(app, m, lang) : null;
            session = AsrNative.sessionNew(h, sessionLangs, sessionLangs, beam(), sp.getBoolean("km_asr_lowcpu", false));
            int step = 16000;
            short[] buf = new short[step];
            for (int o = 0; o < captured; o += step) {
                int n = Math.min(step, captured - o);
                System.arraycopy(capture, o, buf, 0, n);
                push(buf, n);
            }
        }

        private void confirm() {
            if (confirmed) return;
            confirmed = true;
            List<String> h = new ArrayList<String>(held);
            held.clear();
            final String lg = currentLang();
            for (final String t : h) {
                ui(new Runnable() {
                    @Override public void run() {
                        if (!cancelled) l.onCommit(t, lg);
                    }
                });
            }
            partial();
        }

        private void finish() {
            if (session != 0 && !cancelled) {
                confirm();
                events(AsrNative.sessionFinish(session));
                lastPartial = "";
                partial();
            }
            if (session != 0) AsrNative.sessionFree(session);
            session = 0;
            end(cancelled ? "cancel" : "stop");
        }

        private void end(final String why) {
            if (ended) return;
            ended = true;
            ui(new Runnable() {
                @Override public void run() {
                    if (dictation == Dictation.this) dictation = null;
                    l.onEnd(why);
                }
            });
            touch();
        }

        /** Stop listening; the last words are recognised and typed, then onEnd. */
        public void stop() {
            stopping = true;
            if (rec == null && recThread == null) {
                worker.post(new Runnable() {
                    @Override public void run() {
                        finish();
                    }
                });
            }
        }

        /** Drop everything (the page closed). */
        public void cancel() {
            cancelled = true;
            stopping = true;
            if (recThread == null) {
                worker.post(new Runnable() {
                    @Override public void run() {
                        if (session != 0) AsrNative.sessionFree(session);
                        session = 0;
                        end("cancel");
                    }
                });
            }
        }

        public boolean active() {
            return !ended;
        }

        public String model() {
            return modelId;
        }
    }

    // ------------------------------------------------------------------ whole recordings

    public interface FileListener {
        void onProgress(float p, String text);

        void onDone(String text, String lang, String timed);

        void onError(String why);
    }

    private volatile boolean fileCancel;

    public void cancelFile() {
        fileCancel = true;
    }

    /** Recognises 16 kHz mono PCM16 audio (lang: null = auto between the installed models). */
    public void transcribe(final short[] pcm, final int n, final String lang, final FileListener fl) {
        fileCancel = false;
        worker.post(new Runnable() {
            @Override public void run() {
                busy++;
                worker.removeCallbacks(idle);
                try {
                    run2();
                } finally {
                    busy--;
                    touch();
                }
            }

            private void run2() {
                if (!available()) {
                    err("native");
                    return;
                }
                if (AsrModels.installedModels(app).isEmpty()) {
                    err("nomodel");
                    return;
                }
                String want = lang;
                AsrModels.Model m = want != null ? AsrModels.modelFor(app, want) : AsrModels.defaultModel(app);
                if (want == null && AsrModels.installedModels(app).size() > 1 && lidModel() != 0) {
                    String r = AsrNative.lidPredict(lid, pcm, Math.min(n, 16000 * 60), joined(AsrModels.installedBases(app)));
                    Log.i(TAG, "file lid " + r);
                    String best = bestOf(r);
                    if (best != null) {
                        want = best;
                        m = AsrModels.modelFor(app, best);
                    }
                }
                String[] e = new String[1];
                long h = model(m.id, e);
                if (h == 0) {
                    err("load: " + e[0]);
                    return;
                }
                String langs = want != null && m.langs.contains(",") ? AsrModels.resolve(app, m, want) : null;
                long f = AsrNative.fileNew(h, pcm, n, langs, Math.max(beamPref(), 1));
                StringBuilder all = new StringBuilder(), timed = new StringBuilder();
                String j;
                while (!fileCancel && (j = AsrNative.fileNext(f)) != null) {
                    piece(j, all, timed);
                    final float p = AsrNative.fileProgress(f);
                    final String sofar = AsrText.clean(app, all.toString());
                    main.post(new Runnable() {
                        @Override public void run() {
                            fl.onProgress(p, sofar);
                        }
                    });
                }
                final String lg = AsrNative.fileLang(f);
                AsrNative.fileFree(f);
                if (fileCancel) {
                    err("cancel");
                    return;
                }
                final String text = AsrText.clean(app, all.toString());
                final String tm = timed.toString().trim();
                main.post(new Runnable() {
                    @Override public void run() {
                        fl.onDone(text, lg, tm);
                    }
                });
            }

            private void err(final String w) {
                main.post(new Runnable() {
                    @Override public void run() {
                        fl.onError(w);
                    }
                });
            }
        });
    }

    private int beamPref() {
        try {
            return Integer.parseInt(sp.getString("km_asr_beam", "4"));
        } catch (Throwable t) {
            return 4;
        }
    }

    private static String joined(List<String> l) {
        StringBuilder b = new StringBuilder();
        for (String s : l) b.append(b.length() > 0 ? "," : "").append(s);
        return b.toString();
    }

    /** The surest writable language of a lidPredict answer, or null. */
    static String bestOf(String r) {
        if (r == null || r.isEmpty()) return null;
        String body = r.contains(";") ? r.substring(r.indexOf(';') + 1) : r;
        String best = null;
        float bp = 0;
        for (String p : body.split(",")) {
            int k = p.lastIndexOf(':');
            if (k <= 0) continue;
            String code = p.substring(0, k).split("[-_]")[0];
            if ("other".equals(code) || "nospeech".equals(code)) continue;
            try {
                float v = Float.parseFloat(p.substring(k + 1));
                if (v > bp) {
                    bp = v;
                    best = code;
                }
            } catch (Throwable ignored) {
            }
        }
        return best;
    }

    /** Appends one piece's words: plain text (with paragraphs) and a timed line per piece. */
    private static void piece(String json, StringBuilder all, StringBuilder timed) {
        try {
            JSONArray w = new JSONArray(json);
            StringBuilder line = new StringBuilder();
            double start = -1;
            for (int i = 0; i < w.length(); i++) {
                JSONObject o = w.getJSONObject(i);
                String t = o.optString("text");
                if (start < 0) start = o.optDouble("start", 0);
                if (t.startsWith("\n")) {
                    trimEnd(all);
                    all.append(t);
                    continue;
                }
                if (all.length() > 0 && !Character.isWhitespace(all.charAt(all.length() - 1))) all.append(' ');
                all.append(t);
                if (line.length() > 0) line.append(' ');
                line.append(t);
            }
            if (line.length() > 0) {
                int s = (int) Math.max(0, start);
                timed.append(String.format(java.util.Locale.US, "[%02d:%02d] ", s / 60, s % 60)).append(line).append('\n');
            }
        } catch (Throwable ignored) {
        }
    }

    private static void trimEnd(StringBuilder b) {
        while (b.length() > 0 && b.charAt(b.length() - 1) == ' ') b.setLength(b.length() - 1);
    }

    // ------------------------------------------------------------------ CI hook
    /** Debug builds: recognises a raw 16 kHz s16le file and logs the text (KMASR). */
    void testFile(String path, final String lang) {
        try {
            java.io.FileInputStream in = new java.io.FileInputStream(path);
            byte[] b = new byte[(int) new File(path).length()];
            int off = 0, r;
            while (off < b.length && (r = in.read(b, off, b.length - off)) > 0) off += r;
            in.close();
            short[] s = new short[b.length / 2];
            for (int i = 0; i < s.length; i++) s[i] = (short) ((b[2 * i] & 0xff) | (b[2 * i + 1] << 8));
            final long t0 = SystemClock.elapsedRealtime();
            transcribe(s, s.length, lang, new FileListener() {
                @Override public void onProgress(float p, String text) {}

                @Override public void onDone(String text, String lg, String timed) {
                    Log.i(TAG, "testfile done lang=" + lg + " ms=" + (SystemClock.elapsedRealtime() - t0) + " text=" + text.replace('\n', '⏎'));
                }

                @Override public void onError(String why) {
                    Log.w(TAG, "testfile error " + why);
                }
            });
        } catch (Throwable t) {
            Log.w(TAG, "testfile " + t);
        }
    }
}
