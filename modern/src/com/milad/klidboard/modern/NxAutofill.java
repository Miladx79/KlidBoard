package com.milad.klidboard.modern;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.util.Size;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InlineSuggestion;
import android.view.inputmethod.InlineSuggestionsRequest;
import android.view.inputmethod.InlineSuggestionsResponse;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.inline.InlineContentView;
import android.widget.inline.InlinePresentationSpec;

import java.util.ArrayList;
import java.util.List;

/**
 * 3.26: Android 11+ (API 30) password manager inline autofill bridge (Bitwarden, KeePassDX, Google Password Manager, etc.).
 * Guarded behind SDK checks so minSdk 21 devices never touch API 30 classes.
 */
public final class NxAutofill {
    private NxAutofill() {}

    public static InlineSuggestionsRequest createRequest(Context c, NxLook.Theme t) {
        if (Build.VERSION.SDK_INT < 30 || c == null) return null;
        try {
            return Api30.build(c, t);
        } catch (Throwable ignored) {
            return null;
        }
    }

    public static boolean showResponse(Context c, InlineSuggestionsResponse resp, LinearLayout target, Runnable onClear) {
        if (Build.VERSION.SDK_INT < 30 || resp == null || target == null) return false;
        try {
            return Api30.render(c, resp, target, onClear);
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static final class Api30 {
        static InlineSuggestionsRequest build(Context c, NxLook.Theme t) {
            int minW = Ui.dp(c, 72);
            int maxW = Ui.dp(c, 220);
            int h = Ui.dp(c, 34);
            Bundle styles = new Bundle();
            // Pure-Android platform-safe InlinePresentationSpec (no androidx.autofill dependency needed!)
            InlinePresentationSpec spec = new InlinePresentationSpec.Builder(new Size(minW, h), new Size(maxW, h))
                    .setStyle(styles)
                    .build();
            List<InlinePresentationSpec> specs = new ArrayList<InlinePresentationSpec>();
            for (int i = 0; i < 6; i++) specs.add(spec);
            return new InlineSuggestionsRequest.Builder(specs)
                    .setMaxSuggestionCount(6)
                    .build();
        }

        static boolean render(final Context c, InlineSuggestionsResponse resp, final LinearLayout container, final Runnable onEmpty) {
            List<InlineSuggestion> items = resp.getInlineSuggestions();
            container.removeAllViews();
            if (items == null || items.isEmpty()) {
                if (onEmpty != null) onEmpty.run();
                return false;
            }
            final HorizontalScrollView hs = new HorizontalScrollView(c);
            hs.setHorizontalScrollBarEnabled(false);
            final LinearLayout row = new LinearLayout(c);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(Ui.dp(c, 6), Ui.dp(c, 2), Ui.dp(c, 6), Ui.dp(c, 2));
            hs.addView(row, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
            container.addView(hs, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

            int h = Ui.dp(c, 34);
            int w = Ui.dp(c, 160);
            final int[] inflated = {0};
            for (InlineSuggestion s : items) {
                s.inflate(c, new Size(w, h), c.getMainExecutor(), new java.util.function.Consumer<InlineContentView>() {
                    @Override public void accept(InlineContentView v) {
                        if (v == null) return;
                        try {
                            v.setZOrderedOnTop(true);
                            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                            lp.setMargins(Ui.dp(c, 4), 0, Ui.dp(c, 4), 0);
                            row.addView(v, lp);
                            inflated[0]++;
                        } catch (Throwable ignored) {
                        }
                    }
                });
            }
            return true;
        }
    }
}
