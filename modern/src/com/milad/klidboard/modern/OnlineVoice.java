package com.milad.klidboard.modern;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaPlayer;

/**
 * 3.17: when the phone has no text-to-speech voice for a language (Persian on most phones), read it with
 * Google Translate's voice instead. Only from the translate tools, which already go online.
 */
final class OnlineVoice {
    private OnlineVoice() {}

    private static MediaPlayer sPlayer;

    static boolean speak(final Context c, String say, String lang) {
        try {
            if (say == null || say.trim().length() == 0) return false;
            if (say.length() > 190) say = say.substring(0, 190);
            stop();
            final Context app = c.getApplicationContext();
            MediaPlayer p = new MediaPlayer();
            sPlayer = p;
            p.setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_MEDIA).setContentType(AudioAttributes.CONTENT_TYPE_SPEECH).build());
            java.util.Map<String, String> h = new java.util.HashMap<String, String>();
            h.put("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 Chrome/120 Mobile Safari/537.36");
            String url = "https://translate.google.com/translate_tts?ie=UTF-8&client=tw-ob&tl=" + lang + "&q=" + java.net.URLEncoder.encode(say, "UTF-8");
            p.setDataSource(app, android.net.Uri.parse(url), h);
            p.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override public void onPrepared(MediaPlayer mp) { mp.start(); }
            });
            p.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                @Override public void onCompletion(MediaPlayer mp) { stop(); }
            });
            p.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override public boolean onError(MediaPlayer mp, int a, int b) {
                    android.widget.Toast.makeText(app, Lang.t("خواندن آنلاین نشد؛ اینترنت رو چک کن"), android.widget.Toast.LENGTH_SHORT).show();
                    stop();
                    return true;
                }
            });
            p.prepareAsync();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    static void stop() {
        try {
            if (sPlayer != null) sPlayer.release();
        } catch (Throwable ignored) {
        }
        sPlayer = null;
    }
}
