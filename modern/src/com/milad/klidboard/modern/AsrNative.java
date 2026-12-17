package com.milad.klidboard.modern;

/**
 * 3.19 (asr): the native speech recognizer (libkelkasr.so = tinyasr + a small JNI bridge, native/kelkasr).
 * Every handle is a pointer; 0 = none. Not thread-safe per handle: AsrEngine calls it from its own worker thread.
 */
public final class AsrNative {
    private static int state; // 0 unknown, 1 loaded, -1 failed
    static String loadError = "";

    private AsrNative() {}

    /** Loads libkelkasr once; false when the phone's CPU has no build of it. */
    public static synchronized boolean available() {
        if (state == 0) {
            try {
                System.loadLibrary("kelkasr");
                state = 1;
            } catch (Throwable t) {
                loadError = String.valueOf(t);
                state = -1;
            }
        }
        return state == 1;
    }

    /** Test harness only: load the library from a file. */
    public static synchronized void loadFrom(String path) {
        System.load(path);
        state = 1;
    }

    public static native int version();
    public static native String lastError();
    public static native int pinBigCores();

    public static native long load(String asrPath, String vadPath, String paraPath, int threads);
    public static native void free(long m);
    public static native int chunkMs(long m);
    public static native String langs(long m);

    public static native long sessionNew(long m, String langs, String startLang, int beam, boolean lowCpu);
    public static native String sessionPush(long s, short[] pcm, int n);
    public static native String sessionFinish(long s);
    public static native String sessionLang(long s);
    public static native void sessionFree(long s);

    public static native long fileNew(long m, short[] pcm, int n, String langs, int beam);
    public static native String fileNext(long f);
    public static native float fileProgress(long f);
    public static native String fileLang(long f);
    public static native void fileFree(long f);

    public static native long lidLoad(String lidPath, String vadPath);
    public static native void lidFree(long l);
    public static native String lidPredict(long l, short[] pcm, int n, String allowed);
}
