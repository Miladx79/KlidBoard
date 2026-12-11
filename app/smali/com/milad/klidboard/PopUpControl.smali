.class public Lcom/milad/klidboard/PopUpControl;
.super Landroid/widget/LinearLayout;
.source "PopUpControl.java"


# instance fields
.field protected a:Lcom/milad/klidboard/cb/b;

.field private b:Landroid/content/Context;

.field private c:Lcom/milad/klidboard/voice/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/PopUpControl;->c:Lcom/milad/klidboard/voice/d;

    iput-object p1, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/milad/klidboard/PopUpControl;->isInEditMode()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->a()V

    :cond_0
    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/PopUpControl;)Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    return-object v0
.end method

.method private a()V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/i;

    iget-object v2, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    const-string v2, "LongPressCon"

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    const/4 v2, -0x2

    if-eq v0, v2, :cond_0

    const v2, 0x7f080010

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v0, v2, :cond_1

    :cond_0
    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->e()V

    :goto_0
    return-void

    :cond_1
    const v2, 0x7f080009

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v0, v2, :cond_2

    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->c()V

    goto :goto_0

    :cond_2
    const v2, 0x7f08003f

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-eq v0, v2, :cond_3

    const v2, 0x7f080049

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-eq v0, v2, :cond_3

    const v2, 0x7f080086

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v0, v1, :cond_4

    :cond_3
    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->b()V

    goto :goto_0

    :cond_4
    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->d()V

    goto :goto_0
.end method

.method static synthetic a(Lcom/milad/klidboard/PopUpControl;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/milad/klidboard/PopUpControl;->setbackground(I)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/PopUpControl;Lcom/milad/klidboard/voice/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/PopUpControl;->c:Lcom/milad/klidboard/voice/d;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/milad/klidboard/PopUpControl;->a([Lcom/milad/klidboard/a/n;I)V

    return-void
.end method

.method private a([Lcom/milad/klidboard/a/n;I)V
    .locals 8

    const/4 v6, 0x1

    const/4 v3, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "defEmoji"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_1

    const-string v1, "defatten"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    const/4 v2, 0x3

    if-ge v1, v2, :cond_1

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "defatten"

    const-string v5, "defatten"

    invoke-interface {v0, v5, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    const-string v1, "\u0627\u06af\u0631 \u0634Klid Board \u0647\u0627 \u0633\u06cc\u0627\u0647 \u0633\u0641\u06cc\u062f \u0647\u0633\u062a\u0646\u062f \u0648 \u06cc\u0627 \u0646\u0645\u0627\u06cc\u0634 \u062f\u0627\u062f\u0647 \u0646\u0645\u06cc \u0634\u0648\u0646\u062f"

    invoke-static {v0, v1, v6}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    const-string v1, "\u0627\u0632 \u0628\u062e\u0634 \u0638\u0627\u0647\u0631\u06cc \u062a\u0646\u0638\u06cc\u0645\u0627\u062a Klid Board \u06af\u0632\u06cc\u0646\u0647 \u0634Klid Board \u0647\u0627\u06cc \u067e\u06cc\u0634\u0641\u0631\u0636 \u0631\u0627 \u063a\u06cc\u0631 \u0641\u0639\u0627\u0644 \u06a9\u0646\u06cc\u062f"

    invoke-static {v0, v1, v6}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :cond_0
    :goto_0
    const v0, 0x7f0d009e

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Landroid/widget/GridView;

    const/16 v0, 0x8

    invoke-virtual {v7, v0}, Landroid/widget/GridView;->setNumColumns(I)V

    new-instance v0, Lcom/milad/klidboard/a/g;

    iget-object v1, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    move-object v2, p1

    move v5, v3

    move v6, p2

    invoke-direct/range {v0 .. v6}, Lcom/milad/klidboard/a/g;-><init>(Landroid/content/Context;[Lcom/milad/klidboard/a/n;ZZII)V

    invoke-virtual {v7, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void

    :cond_1
    if-nez v4, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "defatten"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    goto :goto_0
.end method

.method static synthetic b(Lcom/milad/klidboard/PopUpControl;)Lcom/milad/klidboard/voice/d;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->c:Lcom/milad/klidboard/voice/d;

    return-object v0
.end method

.method private b()V
    .locals 4

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/u;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/u;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    const-wide/16 v2, 0x1

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method private c()V
    .locals 4

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/v;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/v;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    const-wide/16 v2, 0x1

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method static synthetic c(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->h()V

    return-void
.end method

.method private d()V
    .locals 4

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/w;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/w;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    const-wide/16 v2, 0x1

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method static synthetic d(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->f()V

    return-void
.end method

.method private e()V
    .locals 4

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/x;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/x;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    const-wide/16 v2, 0x1

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method static synthetic e(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/PopUpControl;->g()V

    return-void
.end method

.method private f()V
    .locals 8

    const/4 v3, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "defEmoji"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    const v0, 0x7f0d009e

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Landroid/widget/GridView;

    const/4 v0, 0x5

    invoke-virtual {v7, v0}, Landroid/widget/GridView;->setNumColumns(I)V

    new-instance v0, Lcom/milad/klidboard/a/g;

    iget-object v1, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    sget-object v2, Lcom/milad/klidboard/a/a;->a:[Lcom/milad/klidboard/a/n;

    const/4 v5, 0x1

    const/4 v6, -0x1

    invoke-direct/range {v0 .. v6}, Lcom/milad/klidboard/a/g;-><init>(Landroid/content/Context;[Lcom/milad/klidboard/a/n;ZZII)V

    invoke-virtual {v7, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method private g()V
    .locals 8

    const/4 v5, 0x2

    const/4 v3, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "defEmoji"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    const v0, 0x7f0d009e

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Landroid/widget/GridView;

    invoke-virtual {v7, v5}, Landroid/widget/GridView;->setNumColumns(I)V

    new-instance v0, Lcom/milad/klidboard/a/g;

    iget-object v1, p0, Lcom/milad/klidboard/PopUpControl;->b:Landroid/content/Context;

    sget-object v2, Lcom/milad/klidboard/a/o;->a:[Lcom/milad/klidboard/a/n;

    const/4 v6, -0x1

    invoke-direct/range {v0 .. v6}, Lcom/milad/klidboard/a/g;-><init>(Landroid/content/Context;[Lcom/milad/klidboard/a/n;ZZII)V

    invoke-virtual {v7, v0}, Landroid/widget/GridView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method private h()V
    .locals 5

    const/4 v1, 0x0

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v2, 0x7f0d009f

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    :goto_0
    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getChildCount()I

    move-result v2

    if-lt v1, v2, :cond_0

    const v1, 0x7f0d00a9

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    new-instance v1, Lcom/milad/klidboard/ab;

    const/16 v2, 0x190

    const/16 v3, 0x64

    new-instance v4, Lcom/milad/klidboard/z;

    invoke-direct {v4, p0}, Lcom/milad/klidboard/z;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    invoke-direct {v1, v2, v3, v4}, Lcom/milad/klidboard/ab;-><init>(IILandroid/view/View$OnClickListener;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    return-void

    :cond_0
    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    new-instance v3, Lcom/milad/klidboard/y;

    invoke-direct {v3, p0}, Lcom/milad/klidboard/y;-><init>(Lcom/milad/klidboard/PopUpControl;)V

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method private setbackground(I)V
    .locals 4

    const/4 v1, 0x0

    const/16 v0, 0x8

    new-array v2, v0, [Landroid/view/View;

    const v0, 0x7f0d00a2

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v1

    const/4 v3, 0x1

    const v0, 0x7f0d00a3

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v3

    const/4 v3, 0x2

    const v0, 0x7f0d00a4

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v3

    const/4 v3, 0x3

    const v0, 0x7f0d00a5

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v3

    const/4 v3, 0x4

    const v0, 0x7f0d00a6

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v3

    const/4 v3, 0x5

    const v0, 0x7f0d00a1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    aput-object v0, v2, v3

    const/4 v3, 0x6

    const v0, 0x7f0d00a7

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v2, v3

    const/4 v3, 0x7

    const v0, 0x7f0d00a8

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v2, v3

    move v0, v1

    :goto_0
    array-length v3, v2

    if-lt v0, v3, :cond_0

    add-int/lit8 v0, p1, -0x1

    aget-object v0, v2, v0

    const-string v1, "#ffcccccc"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    return-void

    :cond_0
    aget-object v3, v2, v0

    invoke-virtual {v3, v1}, Landroid/view/View;->setBackgroundColor(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method
