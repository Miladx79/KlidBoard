package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * 3.26: Per-app keyboard profiles (inspired by wmkeyboard & SwiftFloris).
 * Override language, theme, incognito, clipboard capture, and layout mode (normal/onehand/split/float) per package.
 */
public final class AppProfiles {
    private AppProfiles() {}

    static final String PREF = "nx_app_profiles";
    private static volatile String sCurrentPkg = "";
    private static volatile Profile sCurrent;

    public static final class Profile {
        public String pkg;
        public String lang = "";       // "" | "fa" | "en"
        public String theme = "";      // "" | theme id
        public String mode = "";       // "" | "normal" | "onehand" | "split" | "float"
        public boolean incognito;
        public boolean noClip;

        JSONObject toJson() throws Exception {
            JSONObject o = new JSONObject();
            o.put("lang", lang);
            o.put("theme", theme);
            o.put("mode", mode);
            o.put("incognito", incognito);
            o.put("noClip", noClip);
            return o;
        }

        static Profile fromJson(String pkg, JSONObject o) {
            Profile p = new Profile();
            p.pkg = pkg;
            p.lang = o.optString("lang", "");
            p.theme = o.optString("theme", "");
            p.mode = o.optString("mode", "");
            p.incognito = o.optBoolean("incognito", false);
            p.noClip = o.optBoolean("noClip", false);
            return p;
        }
    }

    private static JSONObject loadAll(Context c) {
        try {
            return new JSONObject(NxLook.sp(c).getString(PREF, "{}"));
        } catch (Throwable t) {
            return new JSONObject();
        }
    }

    public static List<Profile> list(Context c) {
        List<Profile> out = new ArrayList<Profile>();
        JSONObject all = loadAll(c);
        Iterator<String> it = all.keys();
        while (it.hasNext()) {
            String pkg = it.next();
            JSONObject o = all.optJSONObject(pkg);
            if (o != null) out.add(Profile.fromJson(pkg, o));
        }
        return out;
    }

    public static Profile get(Context c, String pkg) {
        if (pkg == null || pkg.isEmpty()) return null;
        JSONObject o = loadAll(c).optJSONObject(pkg);
        return o == null ? null : Profile.fromJson(pkg, o);
    }

    public static void put(Context c, Profile p) {
        if (p == null || p.pkg == null || p.pkg.trim().isEmpty()) return;
        try {
            JSONObject all = loadAll(c);
            all.put(p.pkg.trim(), p.toJson());
            SharedPreferences.Editor ed = NxLook.sp(c).edit();
            ed.putString(PREF, all.toString()).apply();
            if (p.pkg.trim().equals(sCurrentPkg)) sCurrent = p;
        } catch (Throwable ignored) {}
    }

    public static void remove(Context c, String pkg) {
        if (pkg == null) return;
        JSONObject all = loadAll(c);
        all.remove(pkg);
        NxLook.sp(c).edit().putString(PREF, all.toString()).apply();
        if (pkg.equals(sCurrentPkg)) sCurrent = null;
    }

    public static Profile activate(Context c, String pkg) {
        sCurrentPkg = pkg == null ? "" : pkg;
        sCurrent = get(c, sCurrentPkg);
        return sCurrent;
    }

    public static Profile current() {
        return sCurrent;
    }

    public static boolean incognitoForCurrent() {
        return sCurrent != null && sCurrent.incognito;
    }

    public static boolean clipDisabledForCurrent() {
        return sCurrent != null && sCurrent.noClip;
    }
}
