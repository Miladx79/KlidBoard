# Analysis of Klid Board 2 v2.8.7.2

* Package `com.mohammadjv.kplus`, versionCode 44, minSdk 8, targetSdk 28, ProGuard-obfuscated.
* Original app is no longer on Cafe Bazaar; no source code was ever published. The available APK was repacked by a
  third party ("SAEEDStarv", T.me/Glype) who added a toast, a link and a certificate-size check.
* `libklidboard.so` (armeabi-v7a only): `NativeCIN`, `NativeCKC`, `NativeAcra` check the APK signature hash and return
  BeanShell snippets (`return new com.mohammadjv.kplus.view.KlidBoardView(kbm);`, `return k`, `org.acra.ACRA.init(con);`).
  32-bit only ⇒ the original cannot even be installed on 64-bit-only devices/emulators (INSTALL_FAILED_NO_MATCHING_ABIS).
* `KlidBoardMain.u()` – anti-tamper: requires WRITE_EXTERNAL_STORAGE, MANAGE_DOCUMENTS, INTERNET, ACCESS_NETWORK_STATE
  in the manifest and a specific manageSpaceActivity, else hides the keyboard.
* Clipboard: `cb/CPActionListener` service + listener `cb/a` – `getText().toString()` NPE on Android 10+,
  `onDestroy` restarts itself via `startService` from background ⇒ IllegalStateException on Android 8+.
* Emoji: `PopUpControl` + `a/g` (EmojiGrid adapter) + categories `a/b`(people) `a/c` `a/d` `a/e` `a/f`, sprite sheets
  `assets/emoji/v11_emoji2.0x_*.png` (Emoji 4.0 / 2016). Adapter has a text-render path (pref `defEmoji`).
* Backup: copies `shared_prefs/com.mohammadjv.kplus_preferences.xml` ⇄ `/sdcard/KlidBoard/setting.xml`
  and clipboard db ⇄ `/sdcard/KlidBoard/savedtext.db`.
* Wallpaper background mode uses `WallpaperManager.getDrawable()` (blocked on Android 13+, already caught).
