.class Lcom/milad/klidboard/view/i;
.super Ljava/lang/Object;
.source "kkk.java"


# instance fields
.field final a:[F

.field final b:[F

.field final c:[J

.field d:F

.field e:F


# direct methods
.method private constructor <init>()V
    .locals 2

    const/4 v1, 0x4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-array v0, v1, [F

    iput-object v0, p0, Lcom/milad/klidboard/view/i;->a:[F

    new-array v0, v1, [F

    iput-object v0, p0, Lcom/milad/klidboard/view/i;->b:[F

    new-array v0, v1, [J

    iput-object v0, p0, Lcom/milad/klidboard/view/i;->c:[J

    return-void
.end method

.method synthetic constructor <init>(Lcom/milad/klidboard/view/i;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/view/i;-><init>()V

    return-void
.end method

.method private a(FFJ)V
    .locals 9

    const/4 v0, -0x1

    iget-object v2, p0, Lcom/milad/klidboard/view/i;->c:[J

    const/4 v1, 0x0

    :goto_0
    const/4 v3, 0x4

    if-lt v1, v3, :cond_5

    :cond_0
    const/4 v3, 0x4

    if-ne v1, v3, :cond_1

    if-gez v0, :cond_1

    const/4 v0, 0x0

    :cond_1
    if-ne v0, v1, :cond_2

    add-int/lit8 v0, v0, -0x1

    :cond_2
    iget-object v3, p0, Lcom/milad/klidboard/view/i;->a:[F

    iget-object v4, p0, Lcom/milad/klidboard/view/i;->b:[F

    if-ltz v0, :cond_3

    add-int/lit8 v5, v0, 0x1

    rsub-int/lit8 v6, v0, 0x4

    add-int/lit8 v6, v6, -0x1

    const/4 v7, 0x0

    invoke-static {v3, v5, v3, v7, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v7, 0x0

    invoke-static {v4, v5, v4, v7, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v7, 0x0

    invoke-static {v2, v5, v2, v7, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 v0, v0, 0x1

    sub-int/2addr v1, v0

    :cond_3
    aput p1, v3, v1

    aput p2, v4, v1

    aput-wide p3, v2, v1

    add-int/lit8 v0, v1, 0x1

    const/4 v1, 0x4

    if-ge v0, v1, :cond_4

    const-wide/16 v4, 0x0

    aput-wide v4, v2, v0

    :cond_4
    return-void

    :cond_5
    aget-wide v4, v2, v1

    const-wide/16 v6, 0x0

    cmp-long v3, v4, v6

    if-eqz v3, :cond_0

    aget-wide v4, v2, v1

    const-wide/16 v6, 0xc8

    sub-long v6, p3, v6

    cmp-long v3, v4, v6

    if-gez v3, :cond_6

    move v0, v1

    :cond_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method


# virtual methods
.method public a()V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/view/i;->c:[J

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    aput-wide v2, v0, v1

    return-void
.end method

.method public a(I)V
    .locals 1

    const v0, 0x7f7fffff    # Float.MAX_VALUE

    invoke-virtual {p0, p1, v0}, Lcom/milad/klidboard/view/i;->a(IF)V

    return-void
.end method

.method public a(IF)V
    .locals 19

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/milad/klidboard/view/i;->a:[F

    move-object/from16 v0, p0

    iget-object v8, v0, Lcom/milad/klidboard/view/i;->b:[F

    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/milad/klidboard/view/i;->c:[J

    const/4 v2, 0x0

    aget v10, v7, v2

    const/4 v2, 0x0

    aget v11, v8, v2

    const/4 v2, 0x0

    aget-wide v12, v9, v2

    const/4 v4, 0x0

    const/4 v3, 0x0

    const/4 v2, 0x0

    move v6, v2

    :goto_0
    const/4 v2, 0x4

    if-lt v6, v2, :cond_1

    :cond_0
    const/4 v2, 0x1

    move v5, v2

    :goto_1
    if-lt v5, v6, :cond_2

    const/4 v2, 0x0

    cmpg-float v2, v4, v2

    if-gez v2, :cond_6

    move/from16 v0, p2

    neg-float v2, v0

    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    :goto_2
    move-object/from16 v0, p0

    iput v2, v0, Lcom/milad/klidboard/view/i;->e:F

    const/4 v2, 0x0

    cmpg-float v2, v3, v2

    if-gez v2, :cond_7

    move/from16 v0, p2

    neg-float v2, v0

    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    :goto_3
    move-object/from16 v0, p0

    iput v2, v0, Lcom/milad/klidboard/view/i;->d:F

    return-void

    :cond_1
    aget-wide v14, v9, v6

    const-wide/16 v16, 0x0

    cmp-long v2, v14, v16

    if-eqz v2, :cond_0

    add-int/lit8 v2, v6, 0x1

    move v6, v2

    goto :goto_0

    :cond_2
    aget-wide v14, v9, v5

    sub-long/2addr v14, v12

    long-to-int v14, v14

    if-nez v14, :cond_3

    move v2, v3

    move v3, v4

    :goto_4
    add-int/lit8 v4, v5, 0x1

    move v5, v4

    move v4, v3

    move v3, v2

    goto :goto_1

    :cond_3
    aget v2, v7, v5

    sub-float/2addr v2, v10

    int-to-float v15, v14

    div-float/2addr v2, v15

    move/from16 v0, p1

    int-to-float v15, v0

    mul-float/2addr v2, v15

    const/4 v15, 0x0

    cmpl-float v15, v4, v15

    if-nez v15, :cond_4

    :goto_5
    aget v4, v8, v5

    sub-float/2addr v4, v11

    int-to-float v14, v14

    div-float/2addr v4, v14

    move/from16 v0, p1

    int-to-float v14, v0

    mul-float/2addr v4, v14

    const/4 v14, 0x0

    cmpl-float v14, v3, v14

    if-nez v14, :cond_5

    move v3, v2

    move v2, v4

    goto :goto_4

    :cond_4
    add-float/2addr v2, v4

    const/high16 v4, 0x3f000000    # 0.5f

    mul-float/2addr v2, v4

    goto :goto_5

    :cond_5
    add-float/2addr v3, v4

    const/high16 v4, 0x3f000000    # 0.5f

    mul-float/2addr v3, v4

    move/from16 v18, v3

    move v3, v2

    move/from16 v2, v18

    goto :goto_4

    :cond_6
    move/from16 v0, p2

    invoke-static {v4, v0}, Ljava/lang/Math;->min(FF)F

    move-result v2

    goto :goto_2

    :cond_7
    move/from16 v0, p2

    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    move-result v2

    goto :goto_3
.end method

.method public a(Landroid/view/MotionEvent;)V
    .locals 8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v1

    const/4 v0, 0x0

    :goto_0
    if-lt v0, v1, :cond_0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-direct {p0, v0, v1, v2, v3}, Lcom/milad/klidboard/view/i;->a(FFJ)V

    return-void

    :cond_0
    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getHistoricalX(I)F

    move-result v4

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getHistoricalY(I)F

    move-result v5

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getHistoricalEventTime(I)J

    move-result-wide v6

    invoke-direct {p0, v4, v5, v6, v7}, Lcom/milad/klidboard/view/i;->a(FFJ)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method public b()F
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/i;->e:F

    return v0
.end method

.method public c()F
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/i;->d:F

    return v0
.end method
