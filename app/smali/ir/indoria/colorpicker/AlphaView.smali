.class public Lir/indoria/colorpicker/AlphaView;
.super Lir/indoria/colorpicker/f;
.source "AlphaView.java"

# interfaces
.implements Lir/indoria/colorpicker/d;


# instance fields
.field private a:Lir/indoria/colorpicker/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lir/indoria/colorpicker/AlphaView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Lir/indoria/colorpicker/f;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Lir/indoria/colorpicker/c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lir/indoria/colorpicker/c;-><init>(I)V

    iput-object v0, p0, Lir/indoria/colorpicker/AlphaView;->a:Lir/indoria/colorpicker/c;

    return-void
.end method


# virtual methods
.method protected a(II)Landroid/graphics/Bitmap;
    .locals 9

    const/4 v2, 0x0

    const/4 v1, 0x1

    if-le p1, p2, :cond_0

    move v0, v1

    :goto_0
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget-object v3, p0, Lir/indoria/colorpicker/AlphaView;->a:Lir/indoria/colorpicker/c;

    invoke-virtual {v3}, Lir/indoria/colorpicker/c;->a()I

    move-result v5

    new-array v6, v4, [I

    move v3, v2

    :goto_1
    if-lt v3, v4, :cond_1

    if-eqz v0, :cond_3

    :goto_2
    if-eqz v0, :cond_4

    :goto_3
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v6, p1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    return-object v0

    :cond_0
    move v0, v2

    goto :goto_0

    :cond_1
    if-eqz v0, :cond_2

    int-to-float v2, v3

    int-to-float v7, v4

    div-float/2addr v2, v7

    :goto_4
    const v7, 0xffffff

    and-int/2addr v7, v5

    const/high16 v8, 0x437f0000    # 255.0f

    mul-float/2addr v2, v8

    float-to-int v2, v2

    shl-int/lit8 v2, v2, 0x18

    or-int/2addr v2, v7

    aput v2, v6, v3

    add-int/lit8 v2, v3, 0x1

    move v3, v2

    goto :goto_1

    :cond_2
    const/high16 v2, 0x3f800000    # 1.0f

    int-to-float v7, v3

    int-to-float v8, v4

    div-float/2addr v7, v8

    sub-float/2addr v2, v7

    goto :goto_4

    :cond_3
    move p1, v1

    goto :goto_2

    :cond_4
    move v1, p2

    goto :goto_3
.end method

.method protected a(F)V
    .locals 2

    iget-object v0, p0, Lir/indoria/colorpicker/AlphaView;->a:Lir/indoria/colorpicker/c;

    const/high16 v1, 0x437f0000    # 255.0f

    mul-float/2addr v1, p1

    float-to-int v1, v1

    invoke-virtual {v0, v1, p0}, Lir/indoria/colorpicker/c;->a(ILir/indoria/colorpicker/d;)V

    return-void
.end method

.method public a(Lir/indoria/colorpicker/c;)V
    .locals 0

    iput-object p1, p0, Lir/indoria/colorpicker/AlphaView;->a:Lir/indoria/colorpicker/c;

    invoke-virtual {p1, p0}, Lir/indoria/colorpicker/c;->a(Lir/indoria/colorpicker/d;)V

    return-void
.end method

.method protected b(F)I
    .locals 2

    const/high16 v1, 0x3f800000    # 1.0f

    iget-object v0, p0, Lir/indoria/colorpicker/AlphaView;->a:Lir/indoria/colorpicker/c;

    invoke-virtual {v0}, Lir/indoria/colorpicker/c;->f()F

    move-result v0

    sub-float/2addr v0, v1

    mul-float/2addr v0, p1

    add-float/2addr v0, v1

    const/high16 v1, 0x3f000000    # 0.5f

    cmpl-float v0, v0, v1

    if-lez v0, :cond_0

    const/high16 v0, -0x1000000

    :goto_0
    return v0

    :cond_0
    const/4 v0, -0x1

    goto :goto_0
.end method

.method public b(Lir/indoria/colorpicker/c;)V
    .locals 2

    invoke-virtual {p1}, Lir/indoria/colorpicker/c;->e()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x437f0000    # 255.0f

    div-float/2addr v0, v1

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/AlphaView;->setPos(F)V

    invoke-virtual {p0}, Lir/indoria/colorpicker/AlphaView;->a()V

    invoke-virtual {p0}, Lir/indoria/colorpicker/AlphaView;->invalidate()V

    return-void
.end method
