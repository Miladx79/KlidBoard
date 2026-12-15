package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.SoundPool;
import android.preference.PreferenceManager;

import java.util.HashMap;

/** Key click sounds: the system click or one of Klid Board's own packs. Off by default. */
public final class KeySound {
    private KeySound() {}

    public static final String PREF = "km_sound_pack", VOL = "km_sound_vol", SILENT = "km_sound_silent";
    public static final String[] PACKS = {"system", "marimba", "kalimba", "bell", "piano", "drop", "velvet", "popsoft", "soft", "click", "typewriter", "bubble", "wood", "mech"};
    public static final String[] NAMES = {"صدای گوشی", "ماریمبا (آروم)", "کالیمبا", "زنگوله‌ی ملایم", "پیانو", "قطره‌ی آب", "مخملی (خفه و نرم)", "پاپ نرم", "نرم", "کلیک", "ماشین‌تحریر", "حباب", "چوبی", "مکانیکی"};

    private static SoundPool sPool;
    private static final HashMap<String, Integer> sIds = new HashMap<String, Integer>();
    private static final java.util.HashSet<Integer> sLoaded = new java.util.HashSet<Integer>();
    private static volatile int sPending;
    private static volatile float sPendingVol;

    /** 3.16: the IME's "phone is silent → no key sound" flag; kept only when the user turned that off. */
    public static boolean mute(Context c, boolean silentPhone) {
        try {
            if (!silentPhone) return false;
            if ("system".equals(pack(c))) return true;
            return !PreferenceManager.getDefaultSharedPreferences(c).getBoolean(SILENT, true);
        } catch (Throwable t) {
            return silentPhone;
        }
    }

    /** Used by the IME in place of prefs.getBoolean("sound", true). */
    public static boolean enabled(SharedPreferences sp) {
        return sp.getBoolean("sound", false);
    }

    public static String pack(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c).getString(PREF, "soft");
    }

    public static float volume(Context c) {
        return PreferenceManager.getDefaultSharedPreferences(c).getInt(VOL, 60) / 100f;
    }

    private static synchronized SoundPool pool() {
        if (sPool == null) {
            sPool = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(new AudioAttributes.Builder()
                    // 3.16: the media stream – the "sonification" stream is muted on silent/vibrate (and on many
                    // phones follows the system volume, often 0), so every pack sounded dead
                    .setUsage(AudioAttributes.USAGE_GAME)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION).build()).build();
            sPool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                @Override public void onLoadComplete(SoundPool p, int sid, int status) {
                    if (status == 0) sLoaded.add(sid);
                    if (sid == sPending) {
                        sPending = 0;
                        p.play(sid, sPendingVol, sPendingVol, 1, 0, 1f);
                    }
                }
            });
        }
        return sPool;
    }

    private static int load(Context c, String name) {
        Integer id = sIds.get(name);
        if (id != null) return id;
        int res = c.getResources().getIdentifier(name, "raw", c.getPackageName());
        if (res == 0) return 0;
        int sid = pool().load(c.getApplicationContext(), res, 1);
        sIds.put(name, sid);
        return sid;
    }

    /** Preloads a pack so the first key press is not silent. */
    public static void preload(Context c, String pack) {
        if ("system".equals(pack)) return;
        for (String t : new String[]{"key", "del", "ret", "space"}) load(c, "km_snd_" + pack + "_" + t);
    }

    /** effect: AudioManager FX code chosen by the keyboard (5 standard, 6 space, 7 delete, 8 return). */
    public static void play(Context c, int effect) {
        try {
            String pack = pack(c);
            float vol = volume(c);
            // phone on silent / vibrate: only when "sound even on silent" is on (default)
            AudioManager amr = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            if (amr != null && amr.getRingerMode() != AudioManager.RINGER_MODE_NORMAL
                    && !PreferenceManager.getDefaultSharedPreferences(c).getBoolean(SILENT, true)) return;
            if ("system".equals(pack)) {
                AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
                am.playSoundEffect(effect, Math.max(0.05f, vol));
                return;
            }
            String t = effect == 7 ? "del" : effect == 8 ? "ret" : effect == 6 ? "space" : "key";
            preload(c, pack);
            int id = load(c, "km_snd_" + pack + "_" + t);
            if (id == 0) return;
            if (sLoaded.contains(id)) pool().play(id, vol, vol, 1, 0, 1f);
            else {
                sPendingVol = vol;
                sPending = id;
            }
        } catch (Throwable ignored) {
        }
    }
}
