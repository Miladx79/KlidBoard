.class public Lcom/milad/klidboard/view/c;
.super Ljava/lang/Object;
.source "eOnDraw.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/milad/klidboard/view/KlidBoardView;Landroid/graphics/Canvas;ZLjava/util/HashMap;)V
    .locals 15

    move-object/from16 v0, p1

    iget v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->k:I

    if-eqz v1, :cond_0

    move-object/from16 v0, p1

    iget v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->k:I

    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Canvas;->getWidth()I

    move-result v2

    if-eq v1, v2, :cond_2

    :cond_0
    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Canvas;->getWidth()I

    move-result v1

    move-object/from16 v0, p1

    iput v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->k:I

    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Canvas;->getWidth()I

    move-result v1

    invoke-virtual/range {p2 .. p2}, Landroid/graphics/Canvas;->getHeight()I

    move-result v2

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    move-object/from16 v0, p1

    iput-object v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->j:Landroid/graphics/Bitmap;

    new-instance v3, Landroid/graphics/Canvas;

    move-object/from16 v0, p1

    iget-object v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->j:Landroid/graphics/Bitmap;

    invoke-direct {v3, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    new-instance v11, Lcom/milad/klidboard/i;

    move-object/from16 v0, p1

    iget-object v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v11, v1}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    new-instance v4, Landroid/graphics/Paint;

    invoke-direct {v4}, Landroid/graphics/Paint;-><init>()V

    sget-object v1, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    new-instance v1, Lcom/milad/klidboard/customize/q;

    move-object/from16 v0, p1

    iget-object v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/customize/q;-><init>(Landroid/content/Context;)V

    move-object/from16 v0, p1

    iget v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->e:I

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/customize/q;->a(I)Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    const/4 v1, 0x0

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    if-eqz p3, :cond_4

    const-string v1, "#77ffffff"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    :goto_0
    move-object/from16 v0, p1

    iget-object v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    float-to-int v12, v1

    invoke-virtual/range {p1 .. p1}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v1

    invoke-virtual {v1}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v2

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v5, 0xb

    if-lt v1, v5, :cond_5

    const/4 v1, 0x1

    move v7, v1

    :goto_1
    move-object/from16 v0, p1

    iget v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    const/4 v5, 0x1

    if-ne v1, v5, :cond_6

    const/4 v1, 0x1

    move v8, v1

    :goto_2
    move-object/from16 v0, p1

    iget v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    const/4 v5, 0x4

    if-ne v1, v5, :cond_7

    const/4 v1, 0x1

    move v9, v1

    :goto_3
    move-object/from16 v0, p1

    iget v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    const/4 v5, 0x6

    if-ne v1, v5, :cond_8

    const/4 v1, 0x1

    move v10, v1

    :goto_4
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :cond_1
    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_9

    :cond_2
    move-object/from16 v0, p1

    iget-boolean v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->c:Z

    if-eqz v1, :cond_3

    move-object/from16 v0, p1

    iget-boolean v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->g:Z

    if-nez v1, :cond_3

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    const/high16 v2, -0x1000000

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    move-object/from16 v0, p1

    iget-object v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->j:Landroid/graphics/Bitmap;

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object/from16 v0, p2

    invoke-virtual {v0, v2, v3, v4, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    :cond_3
    const/4 v1, 0x0

    move-object/from16 v0, p1

    iput-boolean v1, v0, Lcom/milad/klidboard/view/KlidBoardView;->g:Z

    return-void

    :cond_4
    const-string v1, "#77000000"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_0

    :cond_5
    const/4 v1, 0x0

    move v7, v1

    goto :goto_1

    :cond_6
    const/4 v1, 0x0

    move v8, v1

    goto :goto_2

    :cond_7
    const/4 v1, 0x0

    move v9, v1

    goto :goto_3

    :cond_8
    const/4 v1, 0x0

    move v10, v1

    goto :goto_4

    :cond_9
    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/inputmethodservice/Keyboard$Key;

    iget v2, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v5, v5, 0x7

    mul-int/lit8 v5, v5, 0x2

    add-int/2addr v5, v2

    iget v2, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v6, v6, 0x3

    add-int/2addr v2, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v6, v6, 0x10

    add-int/2addr v6, v2

    invoke-virtual/range {p1 .. p1}, Lcom/milad/klidboard/view/KlidBoardView;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v14, 0x7f0b0007

    invoke-virtual {v2, v14}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08000c

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-eq v2, v14, :cond_a

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08000d

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_b

    :cond_a
    const-string v2, "\u2022\u2022\u2022"

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x3

    sub-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x4

    add-int/2addr v6, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_b
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f080011

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_c

    const-string v2, "*"

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x3

    sub-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x3

    add-int/2addr v6, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_c
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x2e

    if-ne v2, v14, :cond_d

    invoke-virtual/range {p1 .. p1}, Lcom/milad/klidboard/view/KlidBoardView;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v14, 0x7f0b0007

    invoke-virtual {v2, v14}, Landroid/content/res/Resources;->getDimension(I)F

    move-result v2

    const/high16 v14, 0x40000000    # 2.0f

    mul-float/2addr v2, v14

    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    const-string v2, "\u0651"

    iget v14, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v6, v14

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x3

    sub-int/2addr v6, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_d
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f080040

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_e

    const-string v2, "\u24d0\u249d"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_e
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f080041

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_f

    const-string v2, "aA"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_f
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f080042

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-eq v2, v14, :cond_10

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08004c

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_11

    :cond_10
    const-string v2, "12"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_11
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08004d

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_12

    move-object/from16 v0, p1

    iget-boolean v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v2, :cond_12

    const-string v2, "\u0664"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_12
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08004e

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_13

    move-object/from16 v0, p1

    iget-boolean v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v2, :cond_13

    const-string v2, "\u0665"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_13
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const v14, 0x7f08004f

    invoke-virtual {v11, v14}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v14

    if-ne v2, v14, :cond_14

    move-object/from16 v0, p1

    iget-boolean v2, v0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v2, :cond_14

    const-string v2, "\u0666"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_14
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0xa

    if-ne v2, v14, :cond_15

    const-string v2, "+"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_15
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x635

    if-ne v2, v14, :cond_17

    if-nez v8, :cond_16

    if-eqz v10, :cond_17

    :cond_16
    const-string v2, "\u0636"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_17
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x639

    if-ne v2, v14, :cond_18

    if-eqz v8, :cond_18

    const-string v2, "\u063a"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_18
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x647

    if-ne v2, v14, :cond_19

    if-eqz v8, :cond_19

    const-string v2, "\u0629"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_19
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x62a

    if-ne v2, v14, :cond_1a

    if-eqz v8, :cond_1a

    const-string v2, "\u0640\u0640\u0640"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_1a
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x6cc

    if-ne v2, v14, :cond_1b

    if-eqz v8, :cond_1b

    const-string v2, "\u06d2"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_1b
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x627

    if-ne v2, v14, :cond_1d

    if-nez v8, :cond_1c

    if-nez v9, :cond_1c

    if-eqz v10, :cond_1d

    :cond_1c
    const-string v2, "\u0622"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_1d
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x648

    if-ne v2, v14, :cond_1f

    if-nez v8, :cond_1e

    if-nez v9, :cond_1e

    if-eqz v10, :cond_1f

    :cond_1e
    const-string v2, "\u0624"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_1f
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x6a9

    if-ne v2, v14, :cond_20

    if-eqz v8, :cond_20

    const-string v2, "\u0626"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_20
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x6af

    if-ne v2, v14, :cond_21

    if-eqz v8, :cond_21

    const-string v2, "\u0621"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_21
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x62f

    if-ne v2, v14, :cond_23

    if-nez v8, :cond_22

    if-eqz v9, :cond_23

    :cond_22
    const-string v2, "\u0630"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_23
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x632

    if-ne v2, v14, :cond_25

    if-nez v8, :cond_24

    if-nez v9, :cond_24

    if-eqz v10, :cond_25

    :cond_24
    const-string v2, "\u0698"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_25
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x637

    if-ne v2, v14, :cond_27

    if-nez v8, :cond_26

    if-eqz v10, :cond_27

    :cond_26
    const-string v2, "\u0638"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_27
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x67e

    if-ne v2, v14, :cond_28

    if-eqz v9, :cond_28

    const-string v2, "\u062b"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_28
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v14, 0x0

    aget v2, v2, v14

    const/16 v14, 0x62a

    if-ne v2, v14, :cond_29

    if-eqz v10, :cond_29

    const-string v2, "\u062b"

    move-object/from16 v1, p1

    invoke-virtual/range {v1 .. v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V

    goto/16 :goto_5

    :cond_29
    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const/4 v5, -0x2

    if-eq v2, v5, :cond_2a

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080010

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v2, v5, :cond_2b

    :cond_2a
    sget-object v2, Lcom/milad/klidboard/b/e;->r:Lcom/milad/klidboard/b/e;

    move-object/from16 v0, p4

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    mul-int/lit8 v5, v12, 0xc

    mul-int/lit8 v6, v12, 0xc

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v5, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    move-result-object v2

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x2

    add-int/2addr v5, v6

    mul-int/lit8 v6, v12, 0x6

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x7

    add-int/2addr v1, v6

    int-to-float v1, v1

    invoke-virtual {v3, v2, v5, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_2b
    if-eqz v7, :cond_2d

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080046

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v2, v5, :cond_2c

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080050

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v2, v5, :cond_2d

    :cond_2c
    sget-object v2, Lcom/milad/klidboard/b/e;->t:Lcom/milad/klidboard/b/e;

    move-object/from16 v0, p4

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    mul-int/lit8 v5, v12, 0x12

    mul-int/lit8 v6, v12, 0x12

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v5, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    move-result-object v2

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x2

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v14, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v6, v14

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x2

    sub-int v1, v6, v1

    int-to-float v1, v1

    invoke-virtual {v3, v2, v5, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_2d
    if-eqz v7, :cond_2f

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080047

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v2, v5, :cond_2e

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080051

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v2, v5, :cond_2f

    :cond_2e
    sget-object v2, Lcom/milad/klidboard/b/e;->s:Lcom/milad/klidboard/b/e;

    move-object/from16 v0, p4

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    mul-int/lit8 v5, v12, 0x12

    mul-int/lit8 v6, v12, 0x12

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v5, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    move-result-object v2

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x2

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v14, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v6, v14

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x2

    sub-int v1, v6, v1

    int-to-float v1, v1

    invoke-virtual {v3, v2, v5, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_2f
    if-eqz v7, :cond_31

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080048

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v2, v5, :cond_30

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080052

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v2, v5, :cond_31

    :cond_30
    sget-object v2, Lcom/milad/klidboard/b/e;->q:Lcom/milad/klidboard/b/e;

    move-object/from16 v0, p4

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    mul-int/lit8 v5, v12, 0x12

    mul-int/lit8 v6, v12, 0x12

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v5, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    move-result-object v2

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x2

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v14, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v6, v14

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x2

    sub-int v1, v6, v1

    int-to-float v1, v1

    invoke-virtual {v3, v2, v5, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_31
    if-eqz v7, :cond_1

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f08003f

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v2, v5, :cond_32

    iget-object v2, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v5, 0x0

    aget v2, v2, v5

    const v5, 0x7f080049

    invoke-virtual {v11, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v2, v5, :cond_1

    :cond_32
    sget-object v2, Lcom/milad/klidboard/b/e;->p:Lcom/milad/klidboard/b/e;

    move-object/from16 v0, p4

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/drawable/Drawable;

    mul-int/lit8 v5, v12, 0x12

    mul-int/lit8 v6, v12, 0x12

    move-object/from16 v0, p1

    invoke-virtual {v0, v2, v5, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;

    move-result-object v2

    iget v5, v1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v5, v6

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    div-int/lit8 v6, v6, 0x2

    sub-int/2addr v5, v6

    int-to-float v5, v5

    iget v6, v1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v14, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v6, v14

    iget v1, v1, Landroid/inputmethodservice/Keyboard$Key;->height:I

    div-int/lit8 v1, v1, 0x2

    sub-int v1, v6, v1

    int-to-float v1, v1

    invoke-virtual {v3, v2, v5, v1, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    goto/16 :goto_5
.end method
