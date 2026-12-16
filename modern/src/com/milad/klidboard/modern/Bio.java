package com.milad.klidboard.modern;

import android.app.Activity;
import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.hardware.fingerprint.FingerprintManager;
import android.os.Build;
import android.os.CancellationSignal;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyPermanentlyInvalidatedException;
import android.security.keystore.KeyProperties;

import java.security.KeyStore;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;

/**
 * Fingerprint / face unlock for AppLock, bound to a Keystore key that needs a biometric to be used and that
 * Android destroys when a new fingerprint is enrolled. A pass only counts when the key really worked.
 */
final class Bio {
    private Bio() {}

    private static final String ALIAS = "km_lock_bio";

    interface Result {
        void ok();

        /** gone = fingerprints changed / key lost: biometric was switched off. */
        void fail(String msg, boolean gone);
    }

    @SuppressWarnings("deprecation")
    static boolean available(Context c) {
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                BiometricManager m = c.getSystemService(BiometricManager.class);
                return m != null && m.canAuthenticate() == BiometricManager.BIOMETRIC_SUCCESS;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                FingerprintManager f = c.getSystemService(FingerprintManager.class);
                return f != null && f.isHardwareDetected() && f.hasEnrolledFingerprints();
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** New key for a freshly enabled biometric unlock. */
    static boolean createKey() {
        if (Build.VERSION.SDK_INT < 23) return false;
        try {
            deleteKey();
            KeyGenerator g = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
            KeyGenParameterSpec.Builder b = new KeyGenParameterSpec.Builder(ALIAS, KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                    .setBlockModes(KeyProperties.BLOCK_MODE_CBC)
                    .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_PKCS7)
                    .setUserAuthenticationRequired(true);
            if (Build.VERSION.SDK_INT >= 24) b.setInvalidatedByBiometricEnrollment(true);
            g.init(b.build());
            g.generateKey();
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    static void deleteKey() {
        try {
            KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
            ks.load(null);
            if (ks.containsAlias(ALIAS)) ks.deleteEntry(ALIAS);
        } catch (Throwable ignored) {
        }
    }

    /** Cipher ready for one biometric-authorised use, or null (then {@code gone} tells why via the callback). */
    private static Cipher cipher(Context c, Result r) {
        try {
            KeyStore ks = KeyStore.getInstance("AndroidKeyStore");
            ks.load(null);
            SecretKey k = (SecretKey) ks.getKey(ALIAS, null);
            if (k == null) throw new KeyPermanentlyInvalidatedException();
            Cipher ci = Cipher.getInstance(KeyProperties.KEY_ALGORITHM_AES + "/" + KeyProperties.BLOCK_MODE_CBC + "/" + KeyProperties.ENCRYPTION_PADDING_PKCS7);
            ci.init(Cipher.ENCRYPT_MODE, k);
            return ci;
        } catch (KeyPermanentlyInvalidatedException e) {
            off(c);
            r.fail("اثر انگشت‌های گوشی عوض شده؛ برای امنیت، باز کردن با اثر انگشت خاموش شد. رمزت رو وارد کن و دوباره روشنش کن.", true);
        } catch (Throwable t) {
            off(c);
            r.fail("اثر انگشت در دسترس نیست؛ رمزت رو وارد کن.", true);
        }
        return null;
    }

    private static void off(Context c) {
        AppLock.setBool(c, "bio", false);
        deleteKey();
    }

    private static boolean verify(Cipher ci) {
        try {
            ci.doFinal(new byte[16]);
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    /** Shows the system prompt (Android 9+) or listens on the sensor (Android 6–8, our own UI shows the hint). */
    @SuppressWarnings("deprecation")
    static CancellationSignal start(final Activity a, final Result r) {
        final CancellationSignal cancel = new CancellationSignal();
        final Cipher ci = cipher(a, r);
        if (ci == null) return null;
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                BiometricPrompt bp = new BiometricPrompt.Builder(a)
                        .setTitle(Lang.en(a) ? "Klid Board" : "کلیدبورد")
                        .setSubtitle(Lang.t("برای باز کردن قفل، اثر انگشتت رو بزن"))
                        .setNegativeButton(Lang.t("استفاده از رمز"), a.getMainExecutor(), new android.content.DialogInterface.OnClickListener() {
                            @Override public void onClick(android.content.DialogInterface d, int w) {
                            }
                        })
                        .build();
                bp.authenticate(new BiometricPrompt.CryptoObject(ci), cancel, a.getMainExecutor(), new BiometricPrompt.AuthenticationCallback() {
                    @Override public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult res) {
                        Cipher c2 = res.getCryptoObject() == null ? null : res.getCryptoObject().getCipher();
                        if (c2 != null && verify(c2)) r.ok();
                        else r.fail("", false);
                    }

                    @Override public void onAuthenticationError(int code, CharSequence msg) {
                        r.fail(code == BiometricPrompt.BIOMETRIC_ERROR_LOCKOUT || code == BiometricPrompt.BIOMETRIC_ERROR_LOCKOUT_PERMANENT
                                ? String.valueOf(msg) : "", false);
                    }
                });
                return cancel;
            }
            if (Build.VERSION.SDK_INT >= 23) {
                FingerprintManager fm = a.getSystemService(FingerprintManager.class);
                fm.authenticate(new FingerprintManager.CryptoObject(ci), cancel, 0, new FingerprintManager.AuthenticationCallback() {
                    @Override public void onAuthenticationSucceeded(FingerprintManager.AuthenticationResult res) {
                        Cipher c2 = res.getCryptoObject() == null ? null : res.getCryptoObject().getCipher();
                        if (c2 != null && verify(c2)) r.ok();
                        else r.fail("", false);
                    }

                    @Override public void onAuthenticationFailed() {
                        r.fail(Lang.t("اثر انگشت شناخته نشد"), false);
                    }

                    @Override public void onAuthenticationError(int code, CharSequence msg) {
                        if (code != FingerprintManager.FINGERPRINT_ERROR_CANCELED) r.fail(String.valueOf(msg), false);
                    }
                }, null);
                return cancel;
            }
        } catch (Throwable t) {
            r.fail("", false);
        }
        return null;
    }
}
