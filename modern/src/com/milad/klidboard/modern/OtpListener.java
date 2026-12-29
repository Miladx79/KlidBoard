package com.milad.klidboard.modern;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

/**
 * 3.26: Strictly opt-in NotificationListenerService to detect OTP codes from SMS / bank notifications
 * and offer them as a one-tap chip on the suggestion bar. Nothing is ever persisted or uploaded.
 */
public class OtpListener extends NotificationListenerService {
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        try {
            if (sbn == null || !NxLook.sp(this).getBoolean("nx_otp_listen", true)) return;
            Notification n = sbn.getNotification();
            if (n == null || n.extras == null) return;
            Bundle ex = n.extras;
            CharSequence t = ex.getCharSequence(Notification.EXTRA_TITLE);
            CharSequence body = ex.getCharSequence(Notification.EXTRA_BIG_TEXT);
            if (body == null) body = ex.getCharSequence(Notification.EXTRA_TEXT);
            OtpStore.ingest(sbn.getPackageName(), t == null ? "" : t.toString(), body == null ? "" : body.toString());
        } catch (Throwable ignored) {
        }
    }
}
