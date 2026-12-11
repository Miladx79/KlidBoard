.class public Lcom/milad/klidboard/j;
.super Landroid/inputmethodservice/Keyboard;
.source "KlidBoard.java"


# instance fields
.field private a:Landroid/inputmethodservice/Keyboard$Key;

.field private b:I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroid/inputmethodservice/Keyboard;-><init>(Landroid/content/Context;I)V

    return-void
.end method

.method private a()V
    .locals 3

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "downrow"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/j;->b:I

    return-void
.end method


# virtual methods
.method public createKeyFromXml(Landroid/content/res/Resources;Landroid/inputmethodservice/Keyboard$Row;IILandroid/content/res/XmlResourceParser;)Landroid/inputmethodservice/Keyboard$Key;
    .locals 10

    invoke-direct {p0}, Lcom/milad/klidboard/j;->a()V

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v6

    new-instance v0, Lcom/milad/klidboard/aa;

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/aa;-><init>(Landroid/content/res/Resources;Landroid/inputmethodservice/Keyboard$Row;IILandroid/content/res/XmlResourceParser;)V

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v2, 0x0

    aget v1, v1, v2

    const/16 v2, 0xa

    if-ne v1, v2, :cond_0

    iput-object v0, p0, Lcom/milad/klidboard/j;->a:Landroid/inputmethodservice/Keyboard$Key;

    :cond_0
    const-string v1, "man_gap"

    const/4 v2, 0x0

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "size_g"

    const/4 v2, 0x0

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->verticalGap:I

    const-string v1, "size_hg"

    const/4 v2, 0x0

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHorizontalGap:I

    :cond_1
    if-eqz v6, :cond_3

    const-string v1, "man_size"

    const/4 v2, 0x0

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v3, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v4, v1, Landroid/util/DisplayMetrics;->heightPixels:I

    const-string v1, "size_p"

    const/16 v2, 0x32

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    int-to-float v1, v1

    const/high16 v2, 0x42c80000    # 100.0f

    div-float/2addr v1, v2

    int-to-float v2, v4

    mul-float/2addr v1, v2

    const/high16 v2, 0x40a00000    # 5.0f

    div-float/2addr v1, v2

    float-to-int v2, v1

    const-string v1, "size_l"

    const/16 v5, 0x32

    invoke-interface {v6, v1, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    int-to-float v1, v1

    const/high16 v5, 0x42c80000    # 100.0f

    div-float/2addr v1, v5

    int-to-float v5, v4

    mul-float/2addr v1, v5

    const/high16 v5, 0x40a00000    # 5.0f

    div-float/2addr v1, v5

    float-to-int v1, v1

    const-string v5, "man_gap"

    const/4 v7, 0x0

    invoke-interface {v6, v5, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_2

    const-string v5, "size_g"

    const/4 v7, 0x0

    invoke-interface {v6, v5, v7}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    sub-int/2addr v2, v5

    sub-int/2addr v1, v5

    :cond_2
    if-le v4, v3, :cond_8

    iput v2, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHeight:I

    iput v2, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    :cond_3
    :goto_0
    new-instance v1, Lcom/milad/klidboard/i;

    sget-object v2, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    iget v2, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHeight:I

    if-nez v2, :cond_4

    const/4 v2, 0x0

    iput v2, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    const/4 v2, 0x0

    iput v2, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    const/4 v4, 0x0

    aput v4, v2, v3

    const/16 v2, -0x3e8

    iput v2, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    const/16 v2, -0x3e8

    iput v2, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    :cond_4
    iget v2, p0, Lcom/milad/klidboard/j;->b:I

    const/4 v3, 0x1

    if-ne v2, v3, :cond_d

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080010

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_9

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    :cond_5
    :goto_1
    const-string v1, "man_gap"

    const/4 v2, 0x0

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_6

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-string v1, "size_hg"

    const/4 v4, 0x0

    invoke-interface {v6, v1, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    int-to-double v4, v1

    const-wide v8, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr v4, v8

    sub-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    :cond_6
    const-string v1, "hidenumber"

    const/4 v2, 0x1

    invoke-interface {v6, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_7

    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->c()Z

    move-result v1

    if-eqz v1, :cond_7

    const/4 v1, 0x0

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHeight:I

    const/4 v1, 0x0

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHorizontalGap:I

    const/4 v1, 0x0

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->verticalGap:I

    const/4 v1, 0x0

    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->verticalGap:I

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->gap:I

    :cond_7
    return-object v0

    :cond_8
    iput v1, p2, Landroid/inputmethodservice/Keyboard$Row;->defaultHeight:I

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    goto/16 :goto_0

    :cond_9
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080011

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_a

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto :goto_1

    :cond_a
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080012

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_b

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x400c000000000000L    # 3.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_b
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_c

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_c
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_5

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_d
    iget v2, p0, Lcom/milad/klidboard/j;->b:I

    const/4 v3, 0x2

    if-ne v2, v3, :cond_12

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080010

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_e

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_e
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080011

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_f

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_f
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080012

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_10

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x4

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_10
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_11

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_11
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_5

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_12
    iget v2, p0, Lcom/milad/klidboard/j;->b:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_17

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080010

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_13

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_13
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080011

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_14

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_14
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080012

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_15

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x4

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_15
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_16

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_16
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_5

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_17
    iget v2, p0, Lcom/milad/klidboard/j;->b:I

    const/4 v3, 0x4

    if-ne v2, v3, :cond_1d

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080010

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_19

    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_18

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_18
    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_19
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080011

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_1a

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_1a
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080012

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_1b

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x400c000000000000L    # 3.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_1b
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1c

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_1c
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_5

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_1d
    iget v2, p0, Lcom/milad/klidboard/j;->b:I

    const/4 v3, 0x5

    if-ne v2, v3, :cond_5

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080010

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_1f

    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x4

    if-ne v1, v2, :cond_1e

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v2, v1

    const-wide/high16 v4, 0x3ff8000000000000L    # 1.5

    mul-double/2addr v2, v4

    double-to-int v1, v2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_1e
    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x2

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_1f
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080011

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_20

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_20
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v2, v2, v3

    const v3, 0x7f080012

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v2, v1, :cond_21

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x4

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1

    :cond_21
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_22

    const/4 v1, 0x0

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    const/16 v1, -0x2710

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    goto/16 :goto_1

    :cond_22
    move-object v1, v0

    check-cast v1, Lcom/milad/klidboard/aa;

    invoke-virtual {v1}, Lcom/milad/klidboard/aa;->d()I

    move-result v1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_5

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    mul-int/lit8 v1, v1, 0x1

    iput v1, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    goto/16 :goto_1
.end method
