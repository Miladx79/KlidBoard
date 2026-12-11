package com.milad.klidboard.modern;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageInstaller;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.provider.Settings;
import android.text.format.Formatter;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Self-update from GitHub releases (same model as Mi Cloner). One GET to the releases API, and the APK download
 * only when the user taps «دانلود». A download is installed only if it is Klid Board, newer, and signed with the
 * same certificate as the installed app.
 */
public final class Updater {
    private Updater() {}

    public static final String API_LATEST = "https://api.github.com/repos/Miladx79/KlidBoard/releases/latest";
    public static final String RELEASES_PAGE = "https://github.com/Miladx79/KlidBoard/releases";
    public static final String P_AUTO = "km_upd_auto", P_LAST = "km_upd_last", P_SKIP = "km_upd_skip", P_LATER = "km_upd_later";
    static final long THROTTLE = 12L * 60 * 60 * 1000;
    private static final Handler UI = new Handler(Looper.getMainLooper());

    public static class Release {
        public String tag, version, name, notes, apkUrl, htmlUrl;
        public long size;
    }

    public interface Result {
        /** rel != null → newer release available; error != null → check failed; both null → up to date. */
        void done(Release rel, String error);
    }

    // ---------- version helpers ----------
    static int[] parts(String v) {
        if (v == null) return null;
        String t = v.trim();
        if (t.startsWith("v") || t.startsWith("V")) t = t.substring(1);
        int cut = t.indexOf('-');
        if (cut >= 0) t = t.substring(0, cut);
        if (t.length() == 0) return null;
        String[] s = t.split("\\.");
        int[] o = new int[s.length];
        try {
            for (int i = 0; i < s.length; i++) o[i] = Integer.parseInt(s[i]);
        } catch (NumberFormatException e) {
            return null;
        }
        return o;
    }

    public static boolean isNewer(String remote, String local) {
        int[] a = parts(remote), b = parts(local);
        if (a == null || b == null) return false;
        for (int i = 0; i < Math.max(a.length, b.length); i++) {
            int x = i < a.length ? a[i] : 0, y = i < b.length ? b[i] : 0;
            if (x != y) return x > y;
        }
        return false;
    }

    public static String myVersion(Context c) {
        try {
            return c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionName;
        } catch (Throwable t) {
            return "0";
        }
    }

    @SuppressWarnings("deprecation")
    static long myCode(Context c) {
        try {
            PackageInfo p = c.getPackageManager().getPackageInfo(c.getPackageName(), 0);
            return Build.VERSION.SDK_INT >= 28 ? p.getLongVersionCode() : p.versionCode;
        } catch (Throwable t) {
            return 0;
        }
    }

    static boolean allowed(String url) {
        try {
            Uri u = Uri.parse(url);
            String h = u.getHost();
            return "https".equals(u.getScheme()) && h != null && (h.equals("github.com") || h.equals("api.github.com") || h.endsWith(".githubusercontent.com"));
        } catch (Throwable t) {
            return false;
        }
    }

    static HttpURLConnection open(Context c, String url) throws Exception {
        if (!allowed(url)) throw new SecurityException("blocked host");
        HttpURLConnection h = (HttpURLConnection) new URL(url).openConnection();
        h.setConnectTimeout(15000);
        h.setReadTimeout(30000);
        h.setInstanceFollowRedirects(true);
        h.setRequestProperty("Accept", "application/vnd.github+json");
        h.setRequestProperty("User-Agent", "KlidBoard/" + myVersion(c));
        return h;
    }

    static Release parse(String json) throws Exception {
        JSONObject o = new JSONObject(json);
        if (o.optBoolean("draft") || o.optBoolean("prerelease")) return null;
        Release r = new Release();
        r.tag = o.optString("tag_name", "");
        if (r.tag.length() == 0) return null;
        r.version = r.tag.replaceFirst("^[vV]", "").replaceFirst("-.*$", "");
        r.name = o.optString("name", r.tag);
        r.notes = o.optString("body", "");
        r.htmlUrl = o.optString("html_url", RELEASES_PAGE);
        JSONArray as = o.optJSONArray("assets");
        if (as != null) for (int i = 0; i < as.length(); i++) {
            JSONObject a = as.getJSONObject(i);
            String n = a.optString("name", "");
            String u = a.optString("browser_download_url", "");
            if (n.toLowerCase().endsWith(".apk") && allowed(u) && (r.apkUrl == null || n.contains("KlidBoard"))) {
                r.apkUrl = u;
                r.size = a.optLong("size", 0);
            }
        }
        return r;
    }

    // ---------- check ----------
    public static void check(final Context ctx, final Result cb) {
        final Context c = ctx.getApplicationContext();
        new Thread(new Runnable() {
            @Override public void run() {
                Release rel = null;
                String err = null;
                try {
                    HttpURLConnection h = open(c, API_LATEST);
                    try {
                        int code = h.getResponseCode();
                        if (code == 200) {
                            String body = read(h.getInputStream());
                            Release r = parse(body);
                            if (r != null && isNewer(r.version, myVersion(c))) rel = r;
                        } else if (code == 403 || code == 429) err = "محدودیت گیت‌هاب؛ کمی بعد دوباره امتحان کن";
                        else if (code != 404) err = "HTTP " + code;
                    } finally {
                        h.disconnect();
                    }
                } catch (Throwable t) {
                    err = "اینترنت در دسترس نیست";
                }
                PreferenceManager.getDefaultSharedPreferences(c).edit().putLong(P_LAST, System.currentTimeMillis()).apply();
                final Release fr = rel;
                final String fe = err;
                UI.post(new Runnable() {
                    @Override public void run() {
                        cb.done(fr, fe);
                    }
                });
            }
        }).start();
    }

    static String read(InputStream in) throws Exception {
        java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream();
        byte[] b = new byte[16384];
        int n;
        while ((n = in.read(b)) > 0) bo.write(b, 0, n);
        in.close();
        return new String(bo.toByteArray(), "UTF-8");
    }

    /** Called when settings open: at most every 12 h, only when automatic checks are on. */
    public static void maybeCheckOnLaunch(final Activity a) {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(a);
        if (!sp.getBoolean(P_AUTO, true)) return;
        if (System.currentTimeMillis() - sp.getLong(P_LAST, 0) < THROTTLE) return;
        check(a, new Result() {
            @Override public void done(Release rel, String error) {
                if (rel == null || a.isFinishing()) return;
                if (rel.tag.equals(sp.getString(P_SKIP, ""))) return;
                if (System.currentTimeMillis() < sp.getLong(P_LATER, 0)) return;
                show(a, rel);
            }
        });
    }

    // ---------- dialog ----------
    static String plain(String md) {
        if (md == null || md.trim().length() == 0) return "یادداشتی برای این نسخه نیست.";
        StringBuilder sb = new StringBuilder();
        for (String l : md.replace("\r", "").split("\n")) {
            String t = l.replaceAll("\\*\\*", "").replaceAll("`", "");
            if (t.startsWith("- ") || t.startsWith("* ")) t = "• " + t.substring(2);
            t = t.replaceFirst("^#+\\s*", "");
            sb.append(t).append('\n');
        }
        return sb.toString().trim();
    }

    public static void show(final Activity a, final Release r) {
        final SharedPreferences sp = PreferenceManager.getDefaultSharedPreferences(a);
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(Ui.dp(a, 22), Ui.dp(a, 6), Ui.dp(a, 22), 0);
        TextView meta = Ui.text(a, Lang.f("نسخه‌ی فعلی تو: %s", myVersion(a)) + (r.size > 0 ? "  ·  " + Formatter.formatShortFileSize(a, r.size) : ""), 12.5f, Ios.fg2(a), false);
        box.addView(meta);
        ScrollView sv = new ScrollView(a);
        TextView notes = Ui.text(a, plain(r.notes), 14, Ios.fg(a), false);
        notes.setLineSpacing(Ui.dp(a, 3), 1f);
        notes.setPadding(0, Ui.dp(a, 10), 0, Ui.dp(a, 6));
        sv.addView(notes);
        box.addView(sv, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, Ui.dp(a, 260)));
        final ProgressBar pb = new ProgressBar(a, null, android.R.attr.progressBarStyleHorizontal);
        pb.setMax(100);
        pb.setVisibility(View.GONE);
        box.addView(pb);
        final TextView status = Ui.text(a, "", 12.5f, Ios.fg2(a), false);
        status.setVisibility(View.GONE);
        box.addView(status);

        final AlertDialog d = new AlertDialog.Builder(a)
                .setIcon(Ui.tinted(a, "km_s_system_update", Ios.accent(a)))
                .setTitle(Lang.f("نسخه‌ی %s کلید برد آماده‌ست", r.version))
                .setView(box)
                .setPositiveButton("دانلود", null)
                .setNegativeButton("بعداً", new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface di, int w) {
                        sp.edit().putLong(P_LATER, System.currentTimeMillis() + 24L * 60 * 60 * 1000).apply();
                    }
                })
                .setNeutralButton("رد کردن این نسخه", new android.content.DialogInterface.OnClickListener() {
                    @Override public void onClick(android.content.DialogInterface di, int w) {
                        sp.edit().putString(P_SKIP, r.tag).apply();
                    }
                })
                .create();
        d.show();
        Ui.style(d);
        final Button dl = d.getButton(AlertDialog.BUTTON_POSITIVE);
        if (r.apkUrl == null) {
            dl.setText("صفحه‌ی نسخه");
            dl.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    openUrl(a, r.htmlUrl);
                }
            });
            return;
        }
        dl.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (Build.VERSION.SDK_INT >= 26 && !a.getPackageManager().canRequestPackageInstalls()) {
                    Lang.toast(a, "اجازه‌ی نصب از این برنامه رو روشن کن و برگرد", Toast.LENGTH_LONG).show();
                    try {
                        a.startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES, Uri.parse("package:" + a.getPackageName())));
                    } catch (Throwable ignored) {
                    }
                    return;
                }
                dl.setEnabled(false);
                d.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(false);
                d.getButton(AlertDialog.BUTTON_NEUTRAL).setEnabled(false);
                d.setCancelable(false);
                pb.setVisibility(View.VISIBLE);
                status.setVisibility(View.VISIBLE);
                status.setText("در حال دانلود… ۰٪");
                download(a, r, new Progress() {
                    @Override public void progress(int pct) {
                        pb.setProgress(pct);
                        status.setText(Lang.f("در حال دانلود… %s٪", String.valueOf(pct)));
                    }

                    @Override public void finished(String error) {
                        if (error == null) {
                            status.setText("در حال نصب…");
                            pb.setIndeterminate(true);
                            UI.postDelayed(new Runnable() {
                                @Override public void run() {
                                    try {
                                        d.dismiss();
                                    } catch (Throwable ignored) {
                                    }
                                }
                            }, 1500);
                        } else {
                            status.setText(Lang.f("به‌روزرسانی انجام نشد: %s", String.valueOf(error)));
                            status.setTextColor(0xFFE5484D);
                            pb.setVisibility(View.GONE);
                            dl.setEnabled(true);
                            d.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(true);
                            d.getButton(AlertDialog.BUTTON_NEUTRAL).setEnabled(true);
                            d.setCancelable(true);
                        }
                    }
                });
            }
        });
    }

    static void openUrl(Context c, String url) {
        try {
            c.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
        } catch (Throwable ignored) {
        }
    }

    // ---------- download + verify + install ----------
    interface Progress {
        void progress(int pct);

        void finished(String error);
    }

    static void download(final Activity a, final Release r, final Progress p) {
        final Context c = a.getApplicationContext();
        new Thread(new Runnable() {
            @Override public void run() {
                String err = null;
                File dir = new File(c.getCacheDir(), "update");
                deleteDir(dir);
                dir.mkdirs();
                File out = new File(dir, "KlidBoard-" + r.tag + ".apk");
                try {
                    HttpURLConnection h = open(c, r.apkUrl);
                    h.setRequestProperty("Accept", "application/octet-stream");
                    try {
                        if (h.getResponseCode() != 200) throw new Exception("HTTP " + h.getResponseCode());
                        long total = h.getContentLength() > 0 ? h.getContentLength() : r.size;
                        InputStream in = h.getInputStream();
                        OutputStream o = new FileOutputStream(out);
                        byte[] buf = new byte[65536];
                        long done = 0;
                        int lastPct = -1, n;
                        while ((n = in.read(buf)) > 0) {
                            o.write(buf, 0, n);
                            done += n;
                            if (total > 0) {
                                final int pct = (int) Math.min(100, done * 100 / total);
                                if (pct != lastPct) {
                                    lastPct = pct;
                                    UI.post(new Runnable() {
                                        @Override public void run() {
                                            p.progress(pct);
                                        }
                                    });
                                }
                            }
                        }
                        o.close();
                        in.close();
                    } finally {
                        h.disconnect();
                    }
                    String problem = verify(c, out);
                    if (problem != null) throw new Exception(problem);
                    install(c, out);
                } catch (Throwable t) {
                    err = t.getMessage() != null ? t.getMessage() : "دانلود انجام نشد";
                    out.delete();
                }
                final String fe = err;
                UI.post(new Runnable() {
                    @Override public void run() {
                        p.finished(fe);
                    }
                });
            }
        }).start();
    }

    static void deleteDir(File f) {
        File[] k = f.listFiles();
        if (k != null) for (File x : k) x.delete();
    }

    @SuppressWarnings("deprecation")
    static String verify(Context c, File apk) {
        PackageManager pm = c.getPackageManager();
        PackageInfo info = pm.getPackageArchiveInfo(apk.getPath(), PackageManager.GET_SIGNATURES);
        if (info == null) return "فایل دانلودی سالم نیست";
        if (!c.getPackageName().equals(info.packageName)) return "این فایل کلید برد نیست";
        long code = Build.VERSION.SDK_INT >= 28 ? info.getLongVersionCode() : info.versionCode;
        if (code <= myCode(c)) return "این نسخه جدیدتر نیست";
        try {
            Signature[] mine = pm.getPackageInfo(c.getPackageName(), PackageManager.GET_SIGNATURES).signatures;
            Signature[] theirs = info.signatures;
            if (mine == null || theirs == null || mine.length == 0 || theirs.length == 0 || !mine[0].equals(theirs[0]))
                return "امضای فایل با نسخه‌ی رسمی کلید برد یکی نیست";
        } catch (Throwable t) {
            return "بررسی امضا انجام نشد";
        }
        return null;
    }

    static void install(Context c, File apk) throws Exception {
        PackageInstaller pi = c.getPackageManager().getPackageInstaller();
        PackageInstaller.SessionParams sp = new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        sp.setAppPackageName(c.getPackageName());
        if (Build.VERSION.SDK_INT >= 31) sp.setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_NOT_REQUIRED);
        int id = pi.createSession(sp);
        PackageInstaller.Session s = pi.openSession(id);
        try {
            OutputStream o = s.openWrite("base.apk", 0, apk.length());
            InputStream in = new FileInputStream(apk);
            byte[] b = new byte[65536];
            int n;
            while ((n = in.read(b)) > 0) o.write(b, 0, n);
            s.fsync(o);
            in.close();
            o.close();
            Intent i = new Intent(c, Done.class);
            int flags = PendingIntent.FLAG_UPDATE_CURRENT | (Build.VERSION.SDK_INT >= 31 ? 0x02000000 /* FLAG_MUTABLE */ : 0);
            PendingIntent pend = PendingIntent.getBroadcast(c, id, i, flags);
            s.commit(pend.getIntentSender());
        } finally {
            s.close();
        }
    }

    /** Receives the installer's status; shows the system confirmation when it is needed. */
    public static class Done extends BroadcastReceiver {
        @Override
        public void onReceive(Context c, Intent i) {
            int st = i.getIntExtra(PackageInstaller.EXTRA_STATUS, -999);
            if (st == PackageInstaller.STATUS_PENDING_USER_ACTION) {
                Intent confirm = i.getParcelableExtra(Intent.EXTRA_INTENT);
                if (confirm != null) {
                    confirm.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    try {
                        c.startActivity(confirm);
                    } catch (Throwable ignored) {
                    }
                }
            } else if (st != PackageInstaller.STATUS_SUCCESS) {
                String m = i.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
                Lang.toast(c, (m != null ? Lang.f("نصب انجام نشد: %s", m) : Lang.t("نصب انجام نشد")), Toast.LENGTH_LONG).show();
            }
        }
    }
}
