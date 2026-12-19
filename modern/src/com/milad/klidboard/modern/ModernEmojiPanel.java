package com.milad.klidboard.modern;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.preference.PreferenceManager;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * KlidBoard emoji panel: Telegram-style continuous list with category tabs, Telegram (Apple-style) artwork
 * from Telegram's emoji.pack, recents, skin tones, text smileys and kaomoji.
 * Emoji are always typed as standard fully-qualified Unicode, so they work in every app.
 */
public final class ModernEmojiPanel {
    private ModernEmojiPanel() {}

    private static final String ACTION = "com.milad.klidboard.emoji";
    private static final String TAG = "km_emoji_panel";
    private static final int COLS = 8;
    private static final int MAX_RECENT = 32;

    // ---------------------------------------------------------------- emoji data
    private static HashMap<String, int[]> sTgIndex;          // normalized -> {page, index}
    private static HashMap<String, String> sQualified;       // normalized -> fully-qualified unicode
    private static HashMap<String, String[]> sTones;         // any member -> [base, tones...]
    private static final LruCache<String, Bitmap> CACHE = new LruCache<String, Bitmap>(12 * 1024 * 1024) {
        @Override protected int sizeOf(String k, Bitmap b) { return b.getByteCount(); }
    };
    private static final ExecutorService DECODER = Executors.newSingleThreadExecutor();
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    static String norm(String s) {
        if (s == null) return "";
        return s.replace("\uFE0F", "");
    }

    private static synchronized void ensureData() {
        if (sTgIndex != null) return;
        HashMap<String, int[]> idx = new HashMap<String, int[]>(4096);
        for (int p = 0; p < TgEmojiData.data.length; p++) {
            String[] page = TgEmojiData.data[p];
            for (int i = 0; i < page.length; i++) idx.put(norm(page[i]), new int[]{p, i});
        }
        HashMap<String, String> q = new HashMap<String, String>(4096);
        String[] all = {EmojiTable.PEOPLE(), EmojiTable.NATURE(), EmojiTable.OBJECTS(), EmojiTable.PLACES(), EmojiTable.SYMBOLS()};
        for (String cat : all) for (String e : cat.split(" ")) if (e.length() > 0) q.put(norm(e), e);
        HashMap<String, String[]> tones = new HashMap<String, String[]>();
        for (String group : EmojiTable.TONES().split(" ")) {
            if (group.length() == 0) continue;
            String[] v = group.split(",");
            for (String e : v) q.put(norm(e), e);
            if (v.length < 2) continue;
            tones.put(norm(v[0]), v);
        }
        sQualified = q;
        sTones = tones;
        sTgIndex = idx;
    }

    static String qualified(String e) {
        String n = norm(e);
        String q = sQualified == null ? null : sQualified.get(n);
        if (q != null) return q;
        // keycaps etc.: Telegram stores "1⃣" – standard form is "1️⃣"
        if (e.length() == 2 && e.charAt(1) == '\u20E3') return e.charAt(0) + "\uFE0F\u20E3";
        return e;
    }

    static boolean hasArt(String e) {
        ensureData();
        return sTgIndex.containsKey(norm(e));
    }

    // ---------------------------------------------------------------- styling
    private static final class Style {
        int bg, bar, pill, icon, iconActive, text, header, divider, cell;
        boolean dark;
    }

    /** Emoji panel colours come from the keyboard {@link Palette} (every pair is contrast-checked there). */
    private static Style style(Context c) {
        Palette p = Palette.get(c);
        Style s = new Style();
        s.dark = p.dark;
        s.bg = p.surface;
        s.bar = p.surfaceHigh;
        s.pill = p.primaryContainer;
        s.icon = Palette.all(p.onSurfaceVariant, Contrast.ICON, p.surface, p.surfaceHigh, p.surfaceVariant);
        s.iconActive = p.onPrimaryContainer;
        s.text = p.onSurface;
        s.header = p.onSurfaceVariant;
        s.divider = Contrast.alpha(p.outline, 0x55);
        s.cell = p.surfaceVariant;
        return s;
    }

    private static int dp(Context c, float v) {
        return (int) (v * c.getResources().getDisplayMetrics().density + 0.5f);
    }

    private static int selectable(Context c) {
        TypedValue tv = new TypedValue();
        int attr = Build.VERSION.SDK_INT >= 21 ? android.R.attr.selectableItemBackgroundBorderless : android.R.attr.selectableItemBackground;
        if (c.getTheme().resolveAttribute(attr, tv, true)) return tv.resourceId;
        return 0;
    }

    private static int res(Context c, String name) {
        return c.getResources().getIdentifier(name, "drawable", c.getPackageName());
    }

    // ---------------------------------------------------------------- actions
    static void commit(Context c, String text) {
        if (text == null) return;
        // straight into the field: the broadcast round-trip through the system made emoji feel laggy
        try {
            android.inputmethodservice.InputMethodService ims = Modern.ims();
            android.view.inputmethod.InputConnection ic = ims == null ? null : ims.getCurrentInputConnection();
            if (ic != null) {
                ic.commitText(text, 1);
                return;
            }
        } catch (Throwable ignored) {
        }
        Intent i = new Intent(ACTION).putExtra("char", text);
        i.setPackage(c.getPackageName());
        c.sendBroadcast(i);
    }

    static void delete(Context c) {
        try {
            android.inputmethodservice.InputMethodService ims = Modern.ims();
            if (ims != null && ims.getCurrentInputConnection() != null) {
                ims.sendDownUpKeyEvents(android.view.KeyEvent.KEYCODE_DEL);
                return;
            }
        } catch (Throwable ignored) {
        }
        Intent i = new Intent(ACTION).putExtra("delete", true);
        i.setPackage(c.getPackageName());
        c.sendBroadcast(i);
    }

    static ArrayList<String> recents(Context c) {
        ArrayList<String> out = new ArrayList<String>();
        String s = PreferenceManager.getDefaultSharedPreferences(c).getString("km_recent_emoji", "");
        for (String e : s.split("\u0001")) if (e.length() > 0) out.add(e);
        return out;
    }

    static void pushRecent(Context c, String base) {
        ArrayList<String> r = recents(c);
        r.remove(base);
        r.add(0, base);
        while (r.size() > MAX_RECENT) r.remove(r.size() - 1);
        StringBuilder b = new StringBuilder();
        for (String e : r) { if (b.length() > 0) b.append('\u0001'); b.append(e); }
        PreferenceManager.getDefaultSharedPreferences(c).edit().putString("km_recent_emoji", b.toString()).apply();
    }

    /** 3.20: the emoji panel inside Klid Board's own keyboard frame (no legacy popup); onClose runs on «ABC» / close. */
    static View openInFrame(android.widget.FrameLayout frame, final Runnable onClose) {
        Context c = frame.getContext();
        android.widget.FrameLayout fake = new android.widget.FrameLayout(c);
        for (int i = 0; i < 4; i++) fake.addView(new View(c));
        View closer = new View(c);
        closer.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (onClose != null) onClose.run();
            }
        });
        fake.addView(closer);
        Panel p = new Panel(c, fake);
        p.setTag(TAG);
        frame.addView(p, new android.widget.FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        sShown = new java.lang.ref.WeakReference<View>(p);
        return p;
    }

    // ---------------------------------------------------------------- entry point (called from PopUpControl runnable)
    public static void show(final View popUpControl) {
        try {
            ViewGroup pc = (ViewGroup) popUpControl;
            pc.getChildAt(0).setVisibility(View.VISIBLE);
            pc.getChildAt(1).setVisibility(View.GONE);
            pc.getChildAt(2).setVisibility(View.GONE);
            ViewGroup lay = (ViewGroup) pc.getChildAt(0);
            View existing = lay.findViewWithTag(TAG);
            if (existing instanceof Panel && ((Panel) existing).st.bg == style(lay.getContext()).bg) {
                ((Panel) existing).refresh();
                fill(pc, existing);
                sShown = new java.lang.ref.WeakReference<View>(existing);
                return;
            }
            if (existing != null) lay.removeView(existing); // theme changed: rebuild with the new palette
            for (int i = 0; i < lay.getChildCount(); i++) lay.getChildAt(i).setVisibility(View.GONE);
            Panel p = new Panel(lay.getContext(), pc);
            p.setTag(TAG);
            lay.addView(p, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            fill(pc, p);
            sShown = new java.lang.ref.WeakReference<View>(p);
        } catch (Throwable t) {
            android.util.Log.e("KlidBoard", "emoji panel", t);
        }
    }

    /**
     * 3.8.1: the popup window is sized by the original code (keys + 46sp); on some phones the panel came out
     * shorter than the window and the keyboard's bottom row showed dimmed under it. Stretch the panel to the
     * whole input area every time it is shown.
     */
    private static void fill(final View pc, final View panel) {
        Runnable r = new Runnable() {
            @Override public void run() {
                try {
                    int want = KbFrame.inputAreaHeight();
                    int win = pc.getRootView().getHeight();
                    int h = Math.max(want, win);
                    if (h <= 0) return;
                    ViewGroup.LayoutParams lp = panel.getLayoutParams();
                    if (lp != null && lp.height != h) {
                        lp.height = h;
                        panel.setLayoutParams(lp);
                    }
                    ViewGroup.LayoutParams plp = pc.getLayoutParams();
                    if (plp != null && plp.height != h) {
                        plp.height = h;
                        pc.setLayoutParams(plp);
                    }
                } catch (Throwable ignored) {
                }
            }
        };
        r.run();
        pc.post(r);
    }

    private static java.lang.ref.WeakReference<View> sShown = new java.lang.ref.WeakReference<View>(null);

    /** Debuggable builds only (TestHook): press the panel's 🔍 button. */
    static boolean testSearchButton() {
        View p = sShown.get();
        View b = p == null ? null : p.findViewWithTag("emoji_search_btn");
        if (b != null) b.performClick();
        return b != null;
    }

    /** Debuggable builds only (TestHook): switch the open emoji panel to tab i. */
    static void testTab(View anyInWindow, int i) {
        View p = anyInWindow == null ? null : anyInWindow.getRootView().findViewWithTag(TAG);
        if (p instanceof Panel) ((Panel) p).onTab(i);
    }

    // ---------------------------------------------------------------- the panel
    static final class Panel extends LinearLayout {
        private final Context ctx;
        private final ViewGroup popup;
        private final Style st;
        private final boolean tgArt;
        private final SharedPreferences tonePrefs;
        private final ListView list;
        private final LinearLayout tabs;
        private final ArrayList<View> tabViews = new ArrayList<View>();
        private final Adapter adapter = new Adapter();
        private int[] sectionStart = new int[0];
        private int activeTab = -1;
        private int textMode = 0; // 0 emoji, 1 smileys, 2 kaomoji

        static final String[] TAB_ICONS = {"km_tab_recent", "km_tab_smileys", "km_tab_animals", "km_tab_food", "km_tab_activity",
                "km_tab_travel", "km_tab_objects", "km_tab_symbols", "km_tab_flags"};
        static final String[] TITLES = {"اخیر", "شکلک‌ها و آدم‌ها", "حیوانات و طبیعت", "خوراکی‌ها", "فعالیت‌ها",
                "سفر و مکان‌ها", "اشیا", "نمادها", "پرچم‌ها"};

        Panel(Context c, ViewGroup popup) {
            super(c);
            this.ctx = c;
            this.popup = popup;
            this.st = style(c);
            this.tgArt = PreferenceManager.getDefaultSharedPreferences(c).getBoolean("km_tg_emoji", true) && TgEmojiPack.get(c) != null;
            this.tonePrefs = c.getSharedPreferences("EmojiTones", 0);
            ensureData();
            setOrientation(VERTICAL);
            setBackgroundColor(st.bg);

            // category tabs
            tabs = new LinearLayout(c);
            tabs.setOrientation(HORIZONTAL);
            tabs.setGravity(Gravity.CENTER_VERTICAL);
            tabs.setBackgroundColor(st.bar);
            tabs.setPadding(dp(c, 4), 0, dp(c, 4), 0);
            for (int i = 0; i < TAB_ICONS.length; i++) addTab(i, TAB_ICONS[i], null);
            addTab(9, null, ":-)");
            addTab(10, null, "ツ");
            addView(tabs, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 44)));

            list = new ListView(c);
            list.setDivider(null);
            list.setDividerHeight(0);
            list.setSelector(new ColorDrawable(Color.TRANSPARENT));
            list.setVerticalScrollBarEnabled(false);
            list.setOverScrollMode(View.OVER_SCROLL_NEVER);
            list.setCacheColorHint(Color.TRANSPARENT);
            list.setAdapter(adapter);
            list.setOnScrollListener(new AbsListView.OnScrollListener() {
                @Override public void onScrollStateChanged(AbsListView v, int s) {}
                @Override public void onScroll(AbsListView v, int first, int count, int total) {
                    if (textMode != 0) return;
                    int sec = 0;
                    for (int i = 0; i < sectionStart.length; i++) if (sectionStart[i] >= 0 && sectionStart[i] <= first) sec = i;
                    setActive(sec);
                }
            });
            addView(list, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

            // bottom bar: ABC | space | backspace
            LinearLayout bottom = new LinearLayout(c);
            bottom.setOrientation(HORIZONTAL);
            bottom.setGravity(Gravity.CENTER_VERTICAL);
            bottom.setBackgroundColor(st.bar);
            bottom.setPadding(dp(c, 6), dp(c, 4), dp(c, 6), dp(c, 4));
            ImageView abc = iconButton("km_ic_keyboard");
            abc.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) { closePanel(); }
            });
            bottom.addView(abc, new LayoutParams(dp(c, 52), ViewGroup.LayoutParams.MATCH_PARENT));
            // 3.8.0: emoji search (Gboard style) – a bar above the keyboard that takes the keys
            ImageView find = iconButton("km_ic_search");
            find.setTag("emoji_search_btn");
            find.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    tap(v);
                    // 3.8.1: open the search bar first, then drop the panel at once. Posting on the panel's own
                    // window (3.8.0) ran late or never once the popup was gone – the bar "didn't open" or lagged.
                    android.inputmethodservice.InputMethodService ims = Modern.ims();
                    EmojiSearch.open(ims);
                    closePanel();
                }
            });
            bottom.addView(find, new LayoutParams(dp(c, 46), ViewGroup.LayoutParams.MATCH_PARENT));
            TextView space = new TextView(c);
            space.setText(Lang.t("فاصله"));
            space.setGravity(Gravity.CENTER);
            space.setTextColor(Palette.all(st.icon, Contrast.TEXT, st.cell));
            space.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
            GradientDrawable sp = new GradientDrawable();
            sp.setColor(st.cell);
            sp.setCornerRadius(dp(c, 10));
            space.setBackground(sp);
            space.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) { tap(v); commit(ctx, " "); }
            });
            LayoutParams slp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            slp.leftMargin = dp(c, 10);
            slp.rightMargin = dp(c, 10);
            bottom.addView(space, slp);
            ImageView back = iconButton("km_ic_backspace");
            back.setOnTouchListener(new Repeater());
            bottom.addView(back, new LayoutParams(dp(c, 52), ViewGroup.LayoutParams.MATCH_PARENT));
            addView(bottom, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 46)));

            refresh();
        }

        private ImageView iconButton(String icon) {
            ImageView iv = new ImageView(ctx);
            int r = res(ctx, icon);
            if (r != 0) iv.setImageResource(r);
            iv.setColorFilter(st.icon, PorterDuff.Mode.SRC_IN);
            iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            iv.setPadding(dp(ctx, 10), dp(ctx, 6), dp(ctx, 10), dp(ctx, 6));
            iv.setBackgroundResource(selectable(ctx));
            return iv;
        }

        private void addTab(final int index, String icon, String text) {
            View v;
            if (icon != null) {
                ImageView iv = new ImageView(ctx);
                int r = res(ctx, icon);
                if (r != 0) iv.setImageResource(r);
                iv.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                iv.setPadding(dp(ctx, 4), dp(ctx, 7), dp(ctx, 4), dp(ctx, 7));
                v = iv;
            } else {
                TextView tv = new TextView(ctx);
                tv.setText(text);
                tv.setGravity(Gravity.CENTER);
                tv.setTypeface(Typeface.DEFAULT_BOLD);
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
                v = tv;
            }
            v.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View view) {
                    tap(view);
                    onTab(index);
                }
            });
            LayoutParams lp = new LayoutParams(0, dp(ctx, 34), 1f);
            lp.leftMargin = dp(ctx, 1);
            lp.rightMargin = dp(ctx, 1);
            tabs.addView(v, lp);
            tabViews.add(v);
        }

        private void setActive(int i) {
            if (i == activeTab) return;
            activeTab = i;
            for (int k = 0; k < tabViews.size(); k++) {
                View v = tabViews.get(k);
                boolean on = k == i;
                if (on) {
                    GradientDrawable g = new GradientDrawable();
                    g.setColor(st.pill);
                    g.setCornerRadius(dp(ctx, 17));
                    v.setBackground(g);
                } else {
                    v.setBackground(null);
                }
                int col = on ? st.iconActive : st.icon;
                if (v instanceof ImageView) ((ImageView) v).setColorFilter(col, PorterDuff.Mode.SRC_IN);
                else if (v instanceof TextView) ((TextView) v).setTextColor(col);
            }
        }

        private void onTab(int index) {
            android.util.Log.i("KBTEST", "emoji tab " + index);
            if (index >= 9) {
                textMode = index == 9 ? 1 : 2;
                adapter.buildText(textMode);
                jump(0);
                setActive(index);
                return;
            }
            if (textMode != 0 || index == 0) {
                // recents change while the panel is open: rebuild so the tab always shows the latest ones
                textMode = 0;
                adapter.buildEmoji();
            }
            if (index == 0 && (sectionStart.length == 0 || sectionStart[0] < 0)) {
                Lang.toast(ctx, "هنوز ایموجی‌ای نفرستادی؛ بعد از اولین ایموجی اینجا نشون داده می‌شه", android.widget.Toast.LENGTH_SHORT).show();
                jump(0);
                setActive(1);
                return;
            }
            int pos = index < sectionStart.length ? sectionStart[index] : -1;
            if (pos < 0) pos = 0;
            jump(pos);
            setActive(index);
        }

        void refresh() {
            textMode = 0;
            adapter.buildEmoji();
            activeTab = -1;
            boolean hasRecent = sectionStart.length > 0 && sectionStart[0] >= 0;
            jump(0);
            setActive(hasRecent ? 0 : 1);
        }

        /**
         * ListView re-syncs its old scroll position on the layout pass after notifyDataSetChanged, which
         * silently undid setSelection (the recents tab "did nothing"). Select now and again after layout.
         */
        private void jump(final int pos) {
            // a fling still running (tap right after a swipe) kept moving the list and undid the jump on phones:
            // stop it first with a cancelled touch, then select
            try {
                long t = android.os.SystemClock.uptimeMillis();
                android.view.MotionEvent down = android.view.MotionEvent.obtain(t, t, android.view.MotionEvent.ACTION_DOWN, 1, 1, 0);
                list.onTouchEvent(down);
                down.setAction(android.view.MotionEvent.ACTION_CANCEL);
                list.onTouchEvent(down);
                down.recycle();
            } catch (Throwable ignored) {
            }
            list.smoothScrollBy(0, 0);
            list.setSelectionFromTop(pos, 0);
            list.post(new Runnable() {
                @Override public void run() {
                    list.setSelectionFromTop(pos, 0);
                }
            });
        }

        private void closePanel() {
            try {
                if (popup.getChildCount() > 4) popup.getChildAt(4).callOnClick();
            } catch (Throwable ignored) {
            }
        }

        void tap(View v) {
            v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
        }

        String displayFor(String base) {
            String pref = tonePrefs.getString(norm(base), null);
            return pref != null ? pref : base;
        }

        void type(String shown, String base) {
            commit(ctx, qualified(shown));
            if (Modern.learningAllowed()) pushRecent(ctx, base);
        }

        // ------------------------------------------------ rows
        final class Adapter extends BaseAdapter {
            // each row: String title (header) or String[] emoji or String[] text items
            final ArrayList<Object> rows = new ArrayList<Object>();
            int perRow = COLS;

            void buildEmoji() {
                rows.clear();
                perRow = COLS;
                int[] starts = new int[9];
                ArrayList<String> rec = recents(ctx);
                if (rec.isEmpty()) starts[0] = -1;
                else addSection(0, rec.toArray(new String[0]), starts);
                for (int p = 0; p < 8; p++) {
                    String[] src = TgEmojiData.dataColored[p];
                    ArrayList<String> ok = new ArrayList<String>(src.length);
                    for (String e : src) {
                        if (e == null || e.length() == 0) continue;
                        if (!tgArt && !EmojiData.canShow(qualified(e))) continue;
                        ok.add(e);
                    }
                    addSection(p + 1, ok.toArray(new String[0]), starts);
                }
                sectionStart = starts;
                notifyDataSetChanged();
            }

            private void addSection(int sec, String[] items, int[] starts) {
                starts[sec] = rows.size();
                rows.add(TITLES[sec]);
                for (int i = 0; i < items.length; i += COLS) {
                    String[] r = new String[Math.min(COLS, items.length - i)];
                    System.arraycopy(items, i, r, 0, r.length);
                    rows.add(r);
                }
            }

            void buildText(int mode) {
                rows.clear();
                com.milad.klidboard.a.n[] src = mode == 1 ? com.milad.klidboard.a.a.a : com.milad.klidboard.a.o.a;
                perRow = mode == 1 ? 4 : 2;
                ArrayList<String> all = new ArrayList<String>();
                if (src != null) for (com.milad.klidboard.a.n n : src) if (n != null && n.a() != null) all.add(n.a());
                for (int i = 0; i < all.size(); i += perRow) {
                    String[] r = new String[Math.min(perRow, all.size() - i)];
                    for (int k = 0; k < r.length; k++) r[k] = all.get(i + k);
                    rows.add(new TextRow(r));
                }
                notifyDataSetChanged();
            }

            @Override public int getCount() { return rows.size(); }
            @Override public Object getItem(int i) { return rows.get(i); }
            @Override public long getItemId(int i) { return i; }
            @Override public int getViewTypeCount() { return 3; }
            @Override public int getItemViewType(int i) {
                Object o = rows.get(i);
                return o instanceof String ? 0 : o instanceof TextRow ? 2 : 1;
            }
            @Override public boolean isEnabled(int position) { return false; }

            @Override
            public View getView(int pos, View convert, ViewGroup parent) {
                Object o = rows.get(pos);
                if (o instanceof String) {
                    TextView h = convert instanceof TextView ? (TextView) convert : new TextView(ctx);
                    h.setText(Lang.t((String) o));
                    h.setTextColor(st.header);
                    h.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
                    h.setTypeface(Typeface.DEFAULT_BOLD);
                    h.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
                    h.setPadding(dp(ctx, 14), dp(ctx, 10), dp(ctx, 14), dp(ctx, 4));
                    return h;
                }
                if (o instanceof TextRow) return textRow((TextRow) o, convert);
                return emojiRow((String[]) o, convert, parent);
            }

            private View emojiRow(String[] items, View convert, ViewGroup parent) {
                LinearLayout row;
                int width = parent.getWidth() > 0 ? parent.getWidth() : ctx.getResources().getDisplayMetrics().widthPixels;
                int cell = Math.min(width / COLS, dp(ctx, 56));
                if (convert instanceof LinearLayout && ((LinearLayout) convert).getChildCount() == COLS) {
                    row = (LinearLayout) convert;
                } else {
                    row = new LinearLayout(ctx);
                    row.setOrientation(HORIZONTAL);
                    row.setPadding(dp(ctx, 4), 0, dp(ctx, 4), 0);
                    for (int i = 0; i < COLS; i++) {
                        FrameLayout f = new FrameLayout(ctx);
                        f.setBackgroundResource(selectable(ctx));
                        ImageView iv = new ImageView(ctx);
                        iv.setScaleType(ImageView.ScaleType.FIT_CENTER);
                        TextView tv = new TextView(ctx);
                        tv.setGravity(Gravity.CENTER);
                        tv.setIncludeFontPadding(false);
                        f.addView(iv, new FrameLayout.LayoutParams(-1, -1));
                        f.addView(tv, new FrameLayout.LayoutParams(-1, -1));
                        row.addView(f, new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));
                    }
                }
                row.setLayoutParams(new AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, cell));
                int pad = Math.max(dp(ctx, 5), cell / 7);
                for (int i = 0; i < COLS; i++) {
                    FrameLayout f = (FrameLayout) row.getChildAt(i);
                    ImageView iv = (ImageView) f.getChildAt(0);
                    TextView tv = (TextView) f.getChildAt(1);
                    if (i >= items.length) {
                        f.setVisibility(INVISIBLE);
                        f.setOnClickListener(null);
                        f.setOnLongClickListener(null);
                        f.setOnTouchListener(null);
                        continue;
                    }
                    f.setVisibility(VISIBLE);
                    final String base = items[i];
                    final String shown = displayFor(base);
                    bindEmoji(iv, tv, shown, pad);
                    final String[] tones = sTones.get(norm(base));
                    f.setOnClickListener(null);
                    f.setOnLongClickListener(null);
                    f.setLongClickable(false);
                    // own touch handling: a ListView click can be lost when rows are re-bound mid-tap
                    f.setOnTouchListener(new CellTouch(shown, base, tones));
                }
                return row;
            }

            private View textRow(TextRow r, View convert) {
                LinearLayout row = new LinearLayout(ctx);
                row.setOrientation(HORIZONTAL);
                row.setPadding(dp(ctx, 6), dp(ctx, 3), dp(ctx, 6), dp(ctx, 3));
                row.setLayoutParams(new AbsListView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(ctx, r.items.length > 2 ? 52 : 56)));
                for (final String s : r.items) {
                    TextView tv = new TextView(ctx);
                    tv.setText(s);
                    tv.setTextColor(st.text);
                    tv.setGravity(Gravity.CENTER);
                    tv.setSingleLine(true);
                    tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, perRow > 2 ? 18f : 16f);
                    GradientDrawable g = new GradientDrawable();
                    g.setColor(st.cell);
                    g.setCornerRadius(dp(ctx, 12));
                    tv.setBackground(g);
                    tv.setOnClickListener(new OnClickListener() {
                        @Override public void onClick(View v) { tap(v); commit(ctx, s); }
                    });
                    LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
                    lp.leftMargin = dp(ctx, 3);
                    lp.rightMargin = dp(ctx, 3);
                    row.addView(tv, lp);
                }
                for (int k = r.items.length; k < perRow; k++) row.addView(new View(ctx), new LayoutParams(0, 1, 1f));
                return row;
            }
        }

        /** Types on finger-up inside the cell, long-press opens skin tones; a scroll cancels both. */
        final class CellTouch implements OnTouchListener {
            final String shown, base;
            final String[] tones;
            boolean longDone;
            Runnable longRun;
            CellTouch(String shown, String base, String[] tones) { this.shown = shown; this.base = base; this.tones = tones; }

            @Override public boolean onTouch(final View v, MotionEvent e) {
                switch (e.getActionMasked()) {
                    case MotionEvent.ACTION_DOWN:
                        longDone = false;
                        v.setPressed(true);
                        if (tones != null) {
                            longRun = new Runnable() {
                                @Override public void run() {
                                    longDone = true;
                                    v.setPressed(false);
                                    v.performHapticFeedback(HapticFeedbackConstants.LONG_PRESS);
                                    showTones(v, base, tones);
                                }
                            };
                            v.postDelayed(longRun, android.view.ViewConfiguration.getLongPressTimeout());
                        }
                        return true;
                    case MotionEvent.ACTION_MOVE:
                        if (e.getX() < -20 || e.getY() < -20 || e.getX() > v.getWidth() + 20 || e.getY() > v.getHeight() + 20) cancel(v);
                        return true;
                    case MotionEvent.ACTION_UP:
                        boolean fire = v.isPressed() && !longDone;
                        cancel(v);
                        if (fire) {
                            type(shown, base);
                            tap(v);
                        }
                        return true;
                    case MotionEvent.ACTION_CANCEL:
                        cancel(v);
                        return true;
                }
                return false;
            }

            private void cancel(View v) {
                v.setPressed(false);
                if (longRun != null) v.removeCallbacks(longRun);
                longRun = null;
            }
        }

        void bindEmoji(final ImageView iv, TextView tv, final String e, int pad) {
            final int[] at = tgArt ? sTgIndex.get(norm(e)) : null;
            if (at == null) {
                iv.setImageDrawable(null);
                iv.setTag(null);
                tv.setVisibility(VISIBLE);
                tv.setText(qualified(e));
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26f);
                return;
            }
            tv.setVisibility(GONE);
            iv.setPadding(pad, pad, pad, pad);
            final String key = at[0] + ":" + at[1];
            iv.setTag(key);
            Bitmap b = CACHE.get(key);
            if (b != null) {
                iv.setImageBitmap(b);
                return;
            }
            iv.setImageDrawable(null);
            DECODER.execute(new Runnable() {
                @Override public void run() {
                    Bitmap bmp = null;
                    try {
                        TgEmojiPack pack = TgEmojiPack.get(ctx);
                        if (pack != null) bmp = pack.getEmoji(at[0], at[1]);
                    } catch (Throwable ignored) {
                    }
                    if (bmp == null) return;
                    CACHE.put(key, bmp);
                    final Bitmap fb = bmp;
                    MAIN.post(new Runnable() {
                        @Override public void run() {
                            if (key.equals(iv.getTag())) iv.setImageBitmap(fb);
                        }
                    });
                }
            });
        }

        void showTones(View anchor, final String base, String[] tones) {
            LinearLayout row = new LinearLayout(ctx);
            row.setOrientation(HORIZONTAL);
            int pad = dp(ctx, 6);
            row.setPadding(pad, pad, pad, pad);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(st.bar);
            bg.setCornerRadius(dp(ctx, 16));
            bg.setStroke(dp(ctx, 1), st.divider);
            row.setBackground(bg);
            if (Build.VERSION.SDK_INT >= 21) row.setElevation(dp(ctx, 8));
            final PopupWindow pw = new PopupWindow(row, ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT, true);
            pw.setOutsideTouchable(true);
            pw.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            int size = dp(ctx, 44);
            for (final String t : tones) {
                if (tgArt && !hasArt(t)) continue;
                if (!tgArt && !EmojiData.canShow(t)) continue;
                FrameLayout f = new FrameLayout(ctx);
                f.setBackgroundResource(selectable(ctx));
                ImageView iv = new ImageView(ctx);
                TextView tv = new TextView(ctx);
                tv.setGravity(Gravity.CENTER);
                f.addView(iv, new FrameLayout.LayoutParams(-1, -1));
                f.addView(tv, new FrameLayout.LayoutParams(-1, -1));
                bindEmoji(iv, tv, t, dp(ctx, 6));
                f.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) {
                        tap(v);
                        if (norm(t).equals(norm(base))) tonePrefs.edit().remove(norm(base)).apply();
                        else tonePrefs.edit().putString(norm(base), t).apply();
                        type(t, base);
                        pw.dismiss();
                        adapter.notifyDataSetChanged();
                    }
                });
                row.addView(f, new LayoutParams(size, size));
            }
            row.measure(View.MeasureSpec.UNSPECIFIED, View.MeasureSpec.UNSPECIFIED);
            int xoff = (anchor.getWidth() - row.getMeasuredWidth()) / 2;
            int yoff = -(anchor.getHeight() + row.getMeasuredHeight());
            try {
                pw.showAsDropDown(anchor, xoff, yoff);
            } catch (Throwable ignored) {
            }
        }

        /** Backspace with key-repeat. */
        final class Repeater implements OnTouchListener, Runnable {
            private View v;
            private int count;

            @Override public boolean onTouch(View view, MotionEvent ev) {
                switch (ev.getAction()) {
                    case MotionEvent.ACTION_DOWN:
                        v = view;
                        count = 0;
                        view.setPressed(true);
                        tap(view);
                        delete(ctx);
                        MAIN.postDelayed(this, 400);
                        return true;
                    case MotionEvent.ACTION_UP:
                    case MotionEvent.ACTION_CANCEL:
                        view.setPressed(false);
                        MAIN.removeCallbacks(this);
                        return true;
                }
                return false;
            }

            @Override public void run() {
                delete(ctx);
                count++;
                MAIN.postDelayed(this, count > 15 ? 40 : 80);
            }
        }
    }

    static final class TextRow {
        final String[] items;
        TextRow(String[] i) { items = i; }
    }
}
