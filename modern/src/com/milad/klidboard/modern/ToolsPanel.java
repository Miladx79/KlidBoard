package com.milad.klidboard.modern;

import android.content.Intent;
import android.inputmethodservice.InputMethodService;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.HapticFeedbackConstants;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * «امکانات بیشتر» – the only tools menu. It is drawn inside the keyboard frame and hosts every tool
 * itself (writing styles, fancy text, diacritics, translate, separators, edit panel). The original
 * toolbox popup (3x3 grid with «اطلاعات من») was removed in 3.6.0, so no path can bring it back.
 * All colours come from {@link Palette}.
 */
public final class ToolsPanel extends LinearLayout {
    static final String TAG = "km_tools_panel";

    /** Smart bar tools button, KlidBoardView.e() and the old kmTool entry all land here. Toggles the menu. */
    public static void open(View kbView) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        InputMethodService ims = Modern.ims();
        if (ims == null || frame == null || frame.getChildCount() == 0) return;
        InfoPanel.closeIfOpen();
        SavedPanel.closeIfOpen();
        TranslateBar.close();
        View old = frame.findViewWithTag(TAG);
        if (old != null) {
            frame.removeView(old);
            return;
        }
        show(ims, frame, null);
    }

    /** Opens the menu (never toggles) on a given page: null = grid, or style/fantezi/erab/translate/sep/edit. */
    static ToolsPanel openPage(String page) {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        InputMethodService ims = Modern.ims();
        if (ims == null || frame == null || frame.getChildCount() == 0) return null;
        InfoPanel.closeIfOpen();
        SavedPanel.closeIfOpen();
        TranslateBar.close();
        View old = frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
        if ("translate".equals(page)) {
            TranslateBar.open(ims);
            return null;
        }
        return show(ims, frame, page);
    }

    private static ToolsPanel show(InputMethodService ims, FrameLayout frame, String page) {
        Modern.closePanels("tools");
        ToolsPanel p = new ToolsPanel(ims, frame, Palette.get(ims));
        p.setTag(TAG);
        frame.addView(p, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        if (page != null) p.run(page);
        return p;
    }

    static void closeIfOpen() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        if (frame == null) return;
        View old = frame.findViewWithTag(TAG);
        if (old != null) frame.removeView(old);
    }

    static ToolsPanel current() {
        FrameLayout frame = Modern.sKbFrame == null ? null : Modern.sKbFrame.get();
        View v = frame == null ? null : frame.findViewWithTag(TAG);
        return v instanceof ToolsPanel ? (ToolsPanel) v : null;
    }

    private final InputMethodService ims;
    private final FrameLayout frame;
    final Palette pal;
    private final LinearLayout body;
    private final TextView title;
    private final ImageView left, right;
    String page = "grid";

    private int dp(float v) {
        return Ui.dp(getContext(), v);
    }

    private ToolsPanel(InputMethodService ims, FrameLayout frame, Palette pal) {
        super(ims);
        this.ims = ims;
        this.frame = frame;
        this.pal = pal;
        setOrientation(VERTICAL);
        setBackgroundColor(pal.surface);
        setClickable(true);
        setPadding(dp(8), dp(4), dp(8), dp(8));

        LinearLayout header = new LinearLayout(ims);
        header.setGravity(Gravity.CENTER_VERTICAL);
        right = iconButton();
        left = iconButton();
        title = Ui.text(ims, "", 16, pal.onSurface, true);
        title.setGravity(Gravity.CENTER);
        title.setSingleLine(true);
        title.setEllipsize(TextUtils.TruncateAt.END);
        header.addView(right, new LayoutParams(dp(44), dp(44)));
        header.addView(title, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        header.addView(left, new LayoutParams(dp(44), dp(44)));
        addView(header, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));

        body = new LinearLayout(ims);
        body.setOrientation(VERTICAL);
        addView(body, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        showGrid();
    }

    private ImageView iconButton() {
        ImageView iv = new ImageView(getContext());
        iv.setScaleType(ImageView.ScaleType.CENTER);
        iv.setBackground(pal.clear(getContext(), 22));
        return iv;
    }

    private void header(String t, String rightIcon, OnClickListener r, String leftIcon, OnClickListener l) {
        title.setText(Lang.t(t));
        right.setImageDrawable(Ui.tinted(getContext(), rightIcon, pal.onSurface));
        right.setOnClickListener(r);
        if (Lang.en() && "km_ic_back".equals(rightIcon)) right.setRotation(180);
        else right.setRotation(0);
        left.setImageDrawable(Ui.tinted(getContext(), leftIcon, pal.onSurface));
        left.setOnClickListener(l);
    }

    private final OnClickListener closeL = new OnClickListener() {
        @Override public void onClick(View v) { close(); }
    };
    private final OnClickListener gridL = new OnClickListener() {
        @Override public void onClick(View v) { showGrid(); }
    };

    void close() {
        frame.removeView(this);
    }

    private static final class Tool {
        final String key, label, icon;
        final int color;
        Tool(String key, String label, String icon, int color) {
            this.key = key; this.label = label; this.icon = icon; this.color = color;
        }
    }

    private static final Tool[] TOOLS = {
            new Tool("style", "سبک نوشتن", "km_s_text_fields", 0xFF7C4DFF),
            new Tool("fantezi", "زیباساز متن", "km_s_auto_awesome", 0xFFF0A43A),
            new Tool("erab", "اعراب‌گذار", "km_s_superscript", 0xFF14A39A),
            new Tool("translate", "ترجمه", "km_s_translate", 0xFF2E7DF6),
            new Tool("sep", "جداکننده", "km_s_arrow_range", 0xFFE5487D),
            new Tool("date", "تاریخ امروز", "km_s_history", 0xFF2E4AA8),
            new Tool("onehand", "یک‌دستی", "km_s_swipe_left", 0xFF5C6BC0),
            new Tool("quick", "اطلاعات سریع", "km_s_badge", 0xFF34A853),
            new Tool("emoji", "جستجوی ایموجی", "km_ic_search", 0xFFF4B400),
            new Tool("incognito", "حالت ناشناس", "km_s_visibility_off", 0xFF455A64),
            new Tool("qr", "کد QR از متن", "km_s_qr_code_2", 0xFF00897B),
            new Tool("auth", "احراز هویت", "km_s_shield_person", 0xFF14A39A),
            new Tool("voice", "تایپ صوتی", "km_s_mic", 0xFFE5484D),
            new Tool("finglish", "فینگلیش", "km_s_g_translate", 0xFF0EA5E9),
    };

    private int gPage;

    static boolean gboardMenu(android.content.Context c) {
        try {
            return "gboard".equals(android.preference.PreferenceManager.getDefaultSharedPreferences(c).getString("km_tools_style", "grid"));
        } catch (Throwable t) {
            return false;
        }
    }

    /** Tools that open a page of their own get Gboard's chevron. */
    private static boolean hasPage(String key) {
        return "style".equals(key) || "fantezi".equals(key) || "erab".equals(key) || "translate".equals(key) || "sep".equals(key) || "date".equals(key) || "quick".equals(key);
    }

    /** Gboard-like menu: two columns of pill buttons (icon + name + chevron), six per page, dots below. */
    private void showPills() {
        page = "grid";
        body.removeAllViews();
        header("امکانات بیشتر", "km_ic_close", closeL, "km_ic_settings", new OnClickListener() {
            @Override public void onClick(View v) { run("settings"); }
        });
        final int per = 6;
        final int pages = (TOOLS.length + per - 1) / per;
        if (gPage >= pages) gPage = 0;
        int style = FancyText.style(getContext());
        LinearLayout grid = new LinearLayout(getContext());
        grid.setOrientation(VERTICAL);
        LinearLayout row = null;
        for (int j = 0; j < per; j++) {
            int i = gPage * per + j;
            if (j % 2 == 0) {
                row = new LinearLayout(getContext());
                grid.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
            }
            if (i >= TOOLS.length) {
                row.addView(new View(getContext()), new LayoutParams(0, 1, 1f));
                continue;
            }
            final Tool t = TOOLS[i];
            boolean on = "style".equals(t.key) && style > 0 || "onehand".equals(t.key) && OneHand.mode(getContext()) != 0 || "incognito".equals(t.key) && Modern.manualIncognito(getContext());
            LinearLayout pill = new LinearLayout(getContext());
            pill.setGravity(Gravity.CENTER_VERTICAL);
            pill.setPadding(dp(14), 0, dp(10), 0);
            android.graphics.drawable.GradientDrawable g = new android.graphics.drawable.GradientDrawable();
            g.setColor(on ? pal.primaryContainer : pal.surfaceVariant);
            g.setCornerRadius(dp(26));
            pill.setBackground(Ui.ripple(g, pal.ripple));
            int fg = on ? pal.onPrimaryContainer : pal.onSurface;
            ImageView ic = new ImageView(getContext());
            ic.setImageDrawable(Ui.tinted(getContext(), t.icon, fg));
            ic.setScaleType(ImageView.ScaleType.FIT_CENTER);
            pill.addView(ic, new LayoutParams(dp(22), dp(22)));
            String label = "style".equals(t.key) && style > 0 ? FancyText.NAMES[style] : t.label;
            if (Lang.en() && !("style".equals(t.key) && style > 0)) label = shortEn(t.key, label);
            TextView l = Ui.text(getContext(), label, 14, fg, on);
            l.setSingleLine(true);
            l.setEllipsize(TextUtils.TruncateAt.END);
            l.setPadding(dp(10), 0, dp(4), 0);
            pill.addView(l, new LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (hasPage(t.key)) {
                ImageView ch = new ImageView(getContext());
                ch.setImageDrawable(Ui.tinted(getContext(), "km_s_chevron_left", fg));
                ch.setRotation(180); // points to the end of the pill in both directions (the icon is auto-mirrored)
                pill.addView(ch, new LayoutParams(dp(18), dp(18)));
            }
            pill.setTag("tool:" + t.key);
            pill.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    run(t.key);
                }
            });
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(5), dp(5), dp(5), dp(5));
            row.addView(pill, lp);
        }
        body.addView(grid, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        if (pages > 1) {
            LinearLayout dots = new LinearLayout(getContext());
            dots.setGravity(Gravity.CENTER);
            for (int p = 0; p < pages; p++) {
                final int fp = p;
                View d = new View(getContext());
                d.setBackground(Ui.round(p == gPage ? pal.onSurface : Contrast.alpha(pal.onSurface, 0x60), dp(4)));
                LayoutParams dl = new LayoutParams(dp(p == gPage ? 8 : 7), dp(p == gPage ? 8 : 7));
                dl.setMargins(dp(4), 0, dp(4), 0);
                FrameLayout hit = new FrameLayout(getContext());
                hit.addView(d, new FrameLayout.LayoutParams(dl.width, dl.height, Gravity.CENTER));
                hit.setTag("tools_page:" + p);
                hit.setOnClickListener(new OnClickListener() {
                    @Override public void onClick(View v) { gPage = fp; showPills(); }
                });
                dots.addView(hit, new LayoutParams(dp(26), dp(22)));
            }
            body.addView(dots, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(22)));
            // swipe between pages like Gboard
            final android.view.GestureDetector gd = new android.view.GestureDetector(getContext(), new android.view.GestureDetector.SimpleOnGestureListener() {
                @Override public boolean onFling(android.view.MotionEvent a, android.view.MotionEvent b, float vx, float vy) {
                    if (a == null || b == null || Math.abs(vx) < Math.abs(vy) * 1.5f || Math.abs(b.getX() - a.getX()) < dp(40)) return false;
                    boolean next = (b.getX() < a.getX()) != !Lang.en(); // RTL in Persian
                    gPage = (gPage + (next ? 1 : pages - 1)) % pages;
                    showPills();
                    return true;
                }
            });
            grid.setOnTouchListener(new OnTouchListener() {
                @Override public boolean onTouch(View v, android.view.MotionEvent e) { return gd.onTouchEvent(e) || true; }
            });
            for (int r = 0; r < grid.getChildCount(); r++) {
                ViewGroup rr = (ViewGroup) grid.getChildAt(r);
                for (int k = 0; k < rr.getChildCount(); k++) {
                    final View pv = rr.getChildAt(k);
                    pv.setOnTouchListener(new OnTouchListener() {
                        @Override public boolean onTouch(View v, android.view.MotionEvent e) {
                            return gd.onTouchEvent(e);
                        }
                    });
                }
            }
        }
        Lang.apply(this);
    }

    void showGrid() {
        if (gboardMenu(getContext())) {
            showPills();
            return;
        }
        page = "grid";
        body.removeAllViews();
        header("امکانات بیشتر", "km_ic_close", closeL, "km_ic_settings", new OnClickListener() {
            @Override public void onClick(View v) { run("settings"); }
        });
        int style = FancyText.style(getContext());
        java.util.List<View> tiles = new java.util.ArrayList<View>();
        for (int i = 0; i < TOOLS.length; i++) {
            final Tool t = TOOLS[i];
            boolean on = "style".equals(t.key) && style > 0 || "onehand".equals(t.key) && OneHand.mode(getContext()) != 0 || "incognito".equals(t.key) && Modern.manualIncognito(getContext());
            String label = "style".equals(t.key) && style > 0 ? FancyText.NAMES[style] : t.label;
            if (Lang.en() && !("style".equals(t.key) && style > 0)) label = shortEn(t.key, label);
            String ms = Ui.menuStyle(getContext());
            View tile = Ui.menuTile(getContext(), pal, ms, Ui.squircleIcon(getContext(), t.icon, t.color, 44), t.icon, t.color, label, on, true);
            tile.setTag("tool:" + t.key);
            tile.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    run(t.key);
                }
            });
            tiles.add(tile);
        }
        String ms0 = Ui.menuStyle(getContext());
        body.addView(Ui.fixedGrid(getContext(), tiles, Ui.menuCols(ms0), Ui.menuRowDp(ms0)), new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        Lang.apply(this);
    }

    /** Tile labels are tiny: short English names. */
    private static String shortEn(String key, String fa) {
        if ("style".equals(key)) return "Style";
        if ("fantezi".equals(key)) return "Beautify";
        if ("erab".equals(key)) return "Diacritics";
        if ("translate".equals(key)) return "Translate";
        if ("voice".equals(key)) return "Voice";
        if ("finglish".equals(key)) return "Finglish";
        if ("sep".equals(key)) return "Split";
        if ("date".equals(key)) return "Date";
        if ("onehand".equals(key)) return "One hand";
        if ("quick".equals(key)) return "Quick info";
        if ("emoji".equals(key)) return "Emoji search";
        if ("incognito".equals(key)) return "Incognito";
        if ("qr".equals(key)) return "QR code";
        if ("auth".equals(key)) return "Authenticator";
        return Lang.t(fa);
    }

    void run(String key) {
        try {
            InputConnection ic = ims.getCurrentInputConnection();
            if ("style".equals(key)) {
                showStyles();
            } else if ("fantezi".equals(key)) {
                showFancy();
            } else if ("erab".equals(key)) {
                showErab();
            } else if ("voice".equals(key)) {
                close();
                VoicePanel.open(ims);
            } else if ("finglish".equals(key)) {
                close();
                TranslateBar tb = TranslateBar.open(ims);
                if (tb != null) tb.useFinglish();
            } else if ("translate".equals(key)) {
                // 3.6.2: translate is a bar above the visible keyboard with its own text box (TranslateBar)
                close();
                TranslateBar.open(ims);
            } else if ("sep".equals(key)) {
                showSep();
            } else if ("date".equals(key)) {
                showDate();
            } else if ("onehand".equals(key)) {
                close();
                OneHand.toggle(frame);
            } else if ("quick".equals(key)) {
                close();
                InfoPanel.toggle(ims);
            } else if ("emoji".equals(key)) {
                close();
                EmojiSearch.open(ims);
            } else if ("incognito".equals(key)) {
                boolean on = !Modern.manualIncognito(ims);
                Modern.setManualIncognito(ims, on);
                Lang.toast(ims, on ? "حالت ناشناس روشن شد: کلمه‌ها، ایموجی‌های اخیر و کلیپ‌بورد ذخیره نمی‌شن" : "حالت ناشناس خاموش شد", Toast.LENGTH_SHORT).show();
                showGrid();
            } else if ("qr".equals(key)) {
                showQr();
            } else if ("auth".equals(key)) {
                // 3.17: the authenticator lives in Quick Info (same lock); open it straight on its page
                close();
                InfoPanel.test(ims, AuthStore.CAT);
            } else if ("settings".equals(key)) {
                close();
                Intent i = new Intent().setClassName(ims, "com.milad.klidboard.customize.Perf").addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                ims.startActivity(i);
                ims.requestHideSelf(0);
            }
        } catch (Throwable t) {
            Lang.toast(ims, "انجام نشد", Toast.LENGTH_SHORT).show();
        }
    }

    // ------------------------------------------------------------------ shared page parts
    private TextView hint(String s) {
        TextView hint = Ui.text(getContext(), Lang.t(s), 11.5f, pal.onSurfaceVariant, false);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(dp(8), 0, dp(8), dp(4));
        return hint;
    }

    /** A chip: card background, onSurface label; selected chips use the accent. */
    private TextView chip(String label, boolean on, float sp) {
        TextView t = Ui.text(getContext(), label, sp, on ? pal.onPrimary : pal.onSurface, on);
        t.setSingleLine(true);
        t.setEllipsize(TextUtils.TruncateAt.END);
        t.setGravity(Gravity.CENTER);
        t.setPadding(dp(6), 0, dp(6), 0);
        t.setBackground(on ? pal.filled(getContext(), 16) : pal.card(getContext(), 16));
        return t;
    }

    interface Pick {
        void pick(int i);
    }

    /** Scrollable grid of chips. */
    private void chips(String[] labels, int cols, int rowDp, float sp, int selected, final Pick pick) {
        ScrollView sv = new ScrollView(getContext());
        sv.setVerticalScrollBarEnabled(false);
        LinearLayout list = new LinearLayout(getContext());
        list.setOrientation(VERTICAL);
        sv.addView(list);
        LinearLayout row = null;
        for (int i = 0; i < labels.length; i++) {
            if (i % cols == 0) {
                row = new LinearLayout(getContext());
                list.addView(row, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(rowDp)));
            }
            final int idx = i;
            TextView t = chip(labels[i], i == selected, sp);
            t.setTag("chip:" + i);
            t.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    v.performHapticFeedback(HapticFeedbackConstants.KEYBOARD_TAP);
                    pick.pick(idx);
                }
            });
            LayoutParams lp = new LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            lp.setMargins(dp(3), dp(3), dp(3), dp(3));
            row.addView(t, lp);
        }
        if (row != null) {
            for (int k = labels.length % cols; k > 0 && k < cols; k++) row.addView(new View(getContext()), new LayoutParams(0, 1, 1f));
        }
        body.addView(sv, new LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
    }

    private interface Transform {
        String apply(String in);
    }

    private void applyText(Transform tr) {
        String[] src = ClassicTools.source(ims);
        if (src == null) {
            Lang.toast(ims, "متنی وجود ندارد", Toast.LENGTH_SHORT).show();
            return;
        }
        ClassicTools.replace(ims, "1".equals(src[1]), tr.apply(src[0]));
    }

    // ------------------------------------------------------------------ pages
    void showStyles() {
        page = "style";
        body.removeAllViews();
        header("سبک نوشتن", "km_ic_back", gridL, "km_ic_close", closeL);
        body.addView(hint("هر چی تایپ کنی با این سبک نوشته می‌شه. انگلیسی و عدد همه‌ی سبک‌ها رو دارن؛ فارسی فقط سبک‌های علامت‌دار ✦"));
        String[] samples = new String[FancyText.NAMES.length];
        for (int i = 0; i < samples.length; i++) {
            if (i == 0) samples[i] = Lang.t("معمولی");
            else if (FancyText.PERSIAN[i]) samples[i] = FancyText.apply(i, i == 16 || i == 17 || i == 28 ? "سلام" : "Klid سلام") + " ✦";
            else samples[i] = FancyText.apply(i, "Klid 123");
        }
        chips(samples, 3, 54, 15, FancyText.style(getContext()), new Pick() {
            @Override public void pick(int st) {
                FancyText.set(getContext(), st);
                Lang.toast(getContext(), st == 0 ? "سبک نوشتن خاموش شد" : Lang.f("سبک «%s» روشن شد", FancyText.NAMES[st]), Toast.LENGTH_SHORT).show();
                close();
            }
        });
        Lang.apply(this);
    }

    void showFancy() {
        page = "fantezi";
        body.removeAllViews();
        header("زیبا ساز متن", "km_ic_back", gridL, "km_ic_close", closeL);
        body.addView(hint("یکی از حالتهای زیر را انتخاب کنید تا حروف مشابه در متن شما به حالت انتخاب شده تغییر یابند."));
        // 3.8.1: the classic styles plus every «سبک نوشتن» style, applied to the selected / whole text
        final int nc = ClassicTools.FANCY.length;
        String[] labels = new String[nc + FancyText.NAMES.length - 1];
        for (int i = 0; i < nc; i++) labels[i] = ClassicTools.FANCY[i][0];
        for (int st = 1; st < FancyText.NAMES.length; st++) {
            labels[nc + st - 1] = FancyText.PERSIAN[st] ? FancyText.apply(st, st == 16 || st == 17 || st == 28 ? "سلام" : "Klid سلام")
                    : FancyText.apply(st, "Klid 123");
        }
        chips(labels, 2, 48, 16, -1, new Pick() {
            @Override public void pick(final int i) {
                applyText(new Transform() {
                    @Override public String apply(String in) {
                        return i < nc ? ClassicTools.fancy(i, in) : FancyText.apply(i - nc + 1, in);
                    }
                });
            }
        });
    }

    void showErab() {
        page = "erab";
        body.removeAllViews();
        header("اعراب گذار متن", "km_ic_back", gridL, "km_ic_close", closeL);
        body.addView(hint("یکی از حالتهای زیر را انتخاب کنید تا اعراب مورد نظر بر روی حروف بنشیند"));
        String[] labels = new String[ClassicTools.ERAB_LABELS.length];
        for (int i = 0; i < labels.length; i++) labels[i] = Lang.t(ClassicTools.ERAB_LABELS[i]);
        chips(labels, 3, 52, 14, -1, new Pick() {
            @Override public void pick(final int i) {
                applyText(new Transform() {
                    @Override public String apply(String in) { return ClassicTools.erab(i, in); }
                });
            }
        });
        Lang.apply(this);
    }

    void showSep() {
        page = "sep";
        body.removeAllViews();
        header("جدا کننده متون", "km_ic_back", gridL, "km_ic_close", closeL);
        body.addView(hint("اعداد یا کلمات خود را سلکت کنید"));
        String[] labels = new String[ClassicTools.SEP_LABELS.length];
        for (int i = 0; i < labels.length; i++) labels[i] = Lang.t(ClassicTools.SEP_LABELS[i]);
        chips(labels, 3, 52, 14, -1, new Pick() {
            @Override public void pick(final int i) {
                applyText(new Transform() {
                    @Override public String apply(String in) { return ClassicTools.separate(i, in); }
                });
            }
        });
        Lang.apply(this);
    }

    /** 3.8.1: «تاریخ امروز» asks which calendar and shape: each chip shows exactly what it will type. */
    void showDate() {
        page = "date";
        body.removeAllViews();
        header("تاریخ امروز", "km_ic_back", gridL, "km_ic_close", closeL);
        body.addView(hint("شمسی، میلادی یا قمری؛ هر کدوم رو بزنی همون نوشته می‌شه"));
        final String[] f = Tools.dateFormats();
        int last = android.preference.PreferenceManager.getDefaultSharedPreferences(getContext()).getInt("km_date_fmt", -1);
        chips(f, 2, 50, 13f, last, new Pick() {
            @Override public void pick(int i) {
                InputConnection ic = ims.getCurrentInputConnection();
                if (ic != null) ic.commitText(f[i], 1);
                android.preference.PreferenceManager.getDefaultSharedPreferences(getContext()).edit().putInt("km_date_fmt", i).apply();
                close();
            }
        });
        Lang.apply(this);
    }

    /** 3.11: QR code of the selected text (or the whole text box) for someone to scan off the screen. */
    void showQr() {
        page = "qr";
        body.removeAllViews();
        header("کد QR از متن", "km_ic_back", gridL, "km_ic_close", closeL);
        InputConnection ic = ims.getCurrentInputConnection();
        String text = null;
        if (ic != null) {
            CharSequence sel = ic.getSelectedText(0);
            if (sel != null && sel.length() > 0) text = sel.toString();
            else {
                CharSequence a = ic.getTextBeforeCursor(1500, 0), b = ic.getTextAfterCursor(1500, 0);
                text = (a == null ? "" : a.toString()) + (b == null ? "" : b.toString());
            }
        }
        if (text == null || text.trim().length() == 0) {
            body.addView(hint("اول یه متن یا لینک بنویس (یا انتخابش کن)، بعد اینجا رو بزن."));
            Lang.apply(this);
            return;
        }
        text = text.trim();
        body.addView(hint(text.length() > 60 ? text.substring(0, 60) + "…" : text));
        try {
            io.nayuki.qrcodegen.QrCode q = io.nayuki.qrcodegen.QrCode.encodeText(text, io.nayuki.qrcodegen.QrCode.Ecc.MEDIUM);
            int n = q.size, border = 2, sz = n + border * 2;
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888);
            for (int y = 0; y < sz; y++)
                for (int x = 0; x < sz; x++)
                    bm.setPixel(x, y, q.getModule(x - border, y - border) ? 0xFF000000 : 0xFFFFFFFF);
            android.widget.ImageView iv = new android.widget.ImageView(getContext());
            android.graphics.drawable.BitmapDrawable bd = new android.graphics.drawable.BitmapDrawable(getResources(), bm);
            bd.setFilterBitmap(false);
            iv.setImageDrawable(bd);
            iv.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
            iv.setBackground(Ui.round(0xFFFFFFFF, dp(14)));
            iv.setPadding(dp(6), dp(6), dp(6), dp(6));
            iv.setTag("km_qr");
            LinearLayout box = new LinearLayout(getContext());
            box.setGravity(Gravity.CENTER);
            box.addView(iv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.MATCH_PARENT));
            iv.setAdjustViewBounds(true);
            body.addView(box, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
            // 3.12: save the code to the gallery or send it
            final io.nayuki.qrcodegen.QrCode fq = q;
            final String label = text;
            LinearLayout acts = new LinearLayout(getContext());
            acts.setGravity(Gravity.CENTER);
            acts.setPadding(dp(8), dp(6), dp(8), dp(4));
            acts.addView(qrButton("km_s_download", "ذخیره در گالری", "qr_save", new OnClickListener() {
                @Override public void onClick(View v) {
                    android.net.Uri u = saveQr(getContext(), fq, label);
                    android.widget.Toast.makeText(getContext(), Lang.t(u != null ? "تو گالری ذخیره شد (Pictures/KlidBoard)" : "ذخیره نشد"), android.widget.Toast.LENGTH_SHORT).show();
                }
            }), new LinearLayout.LayoutParams(0, dp(42), 1f));
            View gap = new View(getContext());
            acts.addView(gap, new LinearLayout.LayoutParams(dp(10), 1));
            acts.addView(qrButton("km_s_share", "ارسال", "qr_share", new OnClickListener() {
                @Override public void onClick(View v) {
                    if (sendQr(getContext(), fq)) close();
                    else android.widget.Toast.makeText(getContext(), Lang.t("ارسال نشد"), android.widget.Toast.LENGTH_SHORT).show();
                }
            }), new LinearLayout.LayoutParams(0, dp(42), 1f));
            body.addView(acts, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        } catch (Throwable t) {
            body.addView(hint("این متن برای کد QR خیلی بلنده."));
        }
        Lang.apply(this);
    }

    private View qrButton(String icon, String label, String tag, OnClickListener l) {
        LinearLayout b = new LinearLayout(getContext());
        b.setGravity(Gravity.CENTER);
        b.setTag(tag);
        b.setBackground(Ui.ripple(Ui.round(pal.primaryContainer, dp(21)), pal.ripple));
        android.widget.ImageView ic = new android.widget.ImageView(getContext());
        ic.setImageDrawable(Ui.tinted(getContext(), icon, pal.onPrimaryContainer));
        b.addView(ic, new LinearLayout.LayoutParams(dp(20), dp(20)));
        TextView t = Ui.text(getContext(), Lang.t(label), 13.5f, pal.onPrimaryContainer, true);
        t.setPadding(dp(8), 0, 0, 0);
        b.addView(t);
        b.setOnClickListener(l);
        return b;
    }

    /**
     * 3.15: share a private copy through our own provider with a read grant (ClipData carries it through the
     * chooser); the gallery copy needed storage access the other app often didn't have.
     */
    static boolean sendQr(android.content.Context c, io.nayuki.qrcodegen.QrCode q) {
        android.net.Uri u = shareQr(c, q);
        if (u == null) return false;
        android.content.Intent send = new android.content.Intent(android.content.Intent.ACTION_SEND).setType("image/png")
                .putExtra(android.content.Intent.EXTRA_STREAM, u)
                .addFlags(android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);
        send.setClipData(android.content.ClipData.newRawUri("QR", u));
        android.content.Intent ch = android.content.Intent.createChooser(send, Lang.t("ارسال کد QR"));
        ch.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            sLastShare = u.toString();
            c.startActivity(ch);
            return true;
        } catch (Throwable t) {
            android.util.Log.w("KBQR", "share: " + t);
            return false;
        }
    }

    /** Debug/CI: the last shared uri. */
    static volatile String sLastShare;

    static android.graphics.Bitmap qrBitmap(io.nayuki.qrcodegen.QrCode q) {
        int scale = 12, border = 4, n = q.size, sz = (n + border * 2) * scale;
        android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888);
        android.graphics.Canvas cv = new android.graphics.Canvas(bm);
        cv.drawColor(0xFFFFFFFF);
        android.graphics.Paint p = new android.graphics.Paint();
        p.setColor(0xFF000000);
        for (int y = 0; y < n; y++)
            for (int x = 0; x < n; x++)
                if (q.getModule(x, y)) cv.drawRect((x + border) * scale, (y + border) * scale, (x + border + 1) * scale, (y + border + 1) * scale, p);
        return bm;
    }

    /** 3.15: the code as cache/share/QR_….png behind ShareProvider (older shares are cleaned up). */
    static android.net.Uri shareQr(android.content.Context c, io.nayuki.qrcodegen.QrCode q) {
        try {
            java.io.File dir = ShareProvider.dir(c);
            java.io.File[] old = dir.listFiles();
            if (old != null) for (java.io.File f : old) if (System.currentTimeMillis() - f.lastModified() > 3600000L) f.delete();
            java.io.File f = new java.io.File(dir, "QR_" + new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.US).format(new java.util.Date()) + ".png");
            android.graphics.Bitmap bm = qrBitmap(q);
            java.io.FileOutputStream os = new java.io.FileOutputStream(f);
            bm.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, os);
            os.close();
            bm.recycle();
            return ShareProvider.uri(c, f);
        } catch (Throwable t) {
            android.util.Log.w("KBQR", "shareQr: " + t);
            return null;
        }
    }

    /** A sharp PNG of the code (12 px a module, white border) in Pictures/KlidBoard. Null when it can't be saved. */
    static android.net.Uri saveQr(android.content.Context c, io.nayuki.qrcodegen.QrCode q, String label) {
        try {
            int scale = 12, border = 4, n = q.size, sz = (n + border * 2) * scale;
            android.graphics.Bitmap bm = android.graphics.Bitmap.createBitmap(sz, sz, android.graphics.Bitmap.Config.ARGB_8888);
            android.graphics.Canvas cv = new android.graphics.Canvas(bm);
            cv.drawColor(0xFFFFFFFF);
            android.graphics.Paint p = new android.graphics.Paint();
            p.setColor(0xFF000000);
            for (int y = 0; y < n; y++)
                for (int x = 0; x < n; x++)
                    if (q.getModule(x, y)) cv.drawRect((x + border) * scale, (y + border) * scale, (x + border + 1) * scale, (y + border + 1) * scale, p);
            String name = "QR_" + new java.text.SimpleDateFormat("yyyyMMdd_HHmmss", java.util.Locale.US).format(new java.util.Date()) + ".png";
            android.content.ContentValues v = new android.content.ContentValues();
            v.put(android.provider.MediaStore.Images.Media.DISPLAY_NAME, name);
            v.put(android.provider.MediaStore.Images.Media.MIME_TYPE, "image/png");
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                v.put("relative_path", "Pictures/KlidBoard");
                v.put("is_pending", 1);
            }
            android.content.ContentResolver cr = c.getContentResolver();
            android.net.Uri u = cr.insert(android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI, v);
            if (u == null) return null;
            java.io.OutputStream os = cr.openOutputStream(u);
            bm.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, os);
            os.close();
            bm.recycle();
            if (android.os.Build.VERSION.SDK_INT >= 29) {
                android.content.ContentValues done = new android.content.ContentValues();
                done.put("is_pending", 0);
                cr.update(u, done, null, null);
            }
            return u;
        } catch (Throwable t) {
            return null;
        }
    }

    // ------------------------------------------------------------------ CI hook
    /** Debuggable builds only (see TestHook): open the menu or one of its pages. */
    static void test(String what) {
        if ("tools".equals(what)) {
            openPage(null);
        } else if (what.startsWith("tools:")) {
            openPage(what.substring(6));
        } else if ("close".equals(what)) {
            closeIfOpen();
            TranslateBar.close();
            EmojiSearch.close();
            InfoPanel.closeIfOpen();
        }
    }
}
