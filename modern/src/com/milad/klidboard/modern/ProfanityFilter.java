package com.milad.klidboard.modern;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/**
 * 3.26: Offline offensive-word filter + user-editable blocked word list for suggestions and predictions.
 */
public final class ProfanityFilter {
    private ProfanityFilter() {}

    static final String PREF_ON = "nx_profanity_filter";
    static final String PREF_BLOCK = "nx_blocked_words";

    private static final Set<String> BUILTIN_EN = new HashSet<String>(Arrays.asList(
            "fuck", "fucking", "fucker", "shit", "shitty", "bitch", "asshole", "bastard",
            "dick", "pussy", "cunt", "whore", "slut", "motherfucker", "bullshit", "nigger", "faggot"
    ));

    private static final Set<String> BUILTIN_FA = new HashSet<String>(Arrays.asList(
            "کیر", "کسکش", "کصکش", "جنده", "حرومزاده", "حرامزاده", "مادرجنده",
            "کونی", "گاییدم", "گوه", "قرمساق", "بیناموس", "بی‌ناموس", "دیوث", "لاشی", "خارکسه"
    ));

    public static boolean enabled(Context c) {
        return NxLook.sp(c).getBoolean(PREF_ON, true);
    }

    public static Set<String> userBlocked(Context c) {
        String raw = NxLook.sp(c).getString(PREF_BLOCK, "");
        Set<String> out = new HashSet<String>();
        if (raw == null || raw.trim().isEmpty()) return out;
        for (String p : raw.split("[,\\n]+")) {
            String t = p.trim().toLowerCase(Locale.ROOT);
            if (!t.isEmpty()) out.add(t);
        }
        return out;
    }

    public static void setUserBlocked(Context c, String raw) {
        SharedPreferences.Editor ed = NxLook.sp(c).edit();
        ed.putString(PREF_BLOCK, raw == null ? "" : raw.trim()).apply();
    }

    public static boolean isBlocked(Context c, String word) {
        if (word == null || word.isEmpty()) return false;
        String lo = word.toLowerCase(Locale.ROOT).replace("\u200C", "");
        String rawLo = word.toLowerCase(Locale.ROOT);
        if (userBlocked(c).contains(rawLo) || userBlocked(c).contains(lo)) return true;
        if (!enabled(c)) return false;
        return BUILTIN_EN.contains(lo) || BUILTIN_FA.contains(rawLo) || BUILTIN_FA.contains(lo);
    }
}
