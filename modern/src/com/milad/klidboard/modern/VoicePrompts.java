package com.milad.klidboard.modern;

/**
 * 3.26: Offline Voice & Text Post-Process Prompts (inspired by DictateKeyboard).
 * Instant 100% offline text transforms: remove Persian/English fillers, bulletize, half-space polish, and punctuate.
 */
public final class VoicePrompts {
    private VoicePrompts() {}

    public static String cleanFillers(String s) {
        if (s == null) return "";
        String t = s.replaceAll("\\b(um+|uh+|er+|ah+|like,)\\b", " ");
        t = t.replaceAll("(^|\\s)(اممم+|اِ+مم+|عه+|خب\\s+ببینید|یعنی\\s+عرض\\s+کنم|مثلاً\\s+اینکه)(?=\\s|$)", " ");
        return t.replaceAll("\\s{2,}", " ").trim();
    }

    public static String bulletize(String s) {
        if (s == null || s.trim().isEmpty()) return "";
        String[] parts = s.split("[\\n،,;.؛]+");
        StringBuilder sb = new StringBuilder();
        for (String p : parts) {
            String t = p.trim();
            if (t.isEmpty()) continue;
            if (sb.length() > 0) sb.append('\n');
            sb.append("• ").append(t);
        }
        return sb.toString();
    }

    public static String polishPersian(String s) {
        if (s == null) return "";
        String t = cleanFillers(s);
        t = t.replace('ي', 'ی').replace('ك', 'ک');
        t = t.replaceAll("(?<=\\s)(ن?می)\\s+(?=\\S)", "$1\u200C");
        t = t.replaceAll("(?<=\\S)\\s+(ها|های|هایی|تر|ترین)(?=[\\s،.؟!]|$)", "\u200C$1");
        if (!t.isEmpty() && !t.endsWith(".") && !t.endsWith("؟") && !t.endsWith("!") && !t.endsWith("?")) {
            t = t + ".";
        }
        return t;
    }

    public static String formalTone(String s) {
        if (s == null) return "";
        String t = polishPersian(s);
        t = t.replace("ممنون", "سپاسگزارم")
                .replace("برام", "برای من")
                .replace("بهم", "به من")
                .replace("میخوام", "مایلم")
                .replace("می‌خوام", "مایلم")
                .replace("نمیدونم", "اطلاع ندارم")
                .replace("نمی‌دونم", "اطلاع ندارم")
                .replace("یه", "یک")
                .replace("دیگه", "دیگر")
                .replace("میشه", "می‌شود")
                .replace("بشه", "شود");
        return t;
    }
}
