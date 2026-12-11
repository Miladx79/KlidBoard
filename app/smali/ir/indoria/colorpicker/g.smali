.class Lir/indoria/colorpicker/g;
.super Landroid/view/View;
.source "SquareView.java"


# instance fields
.field private final a:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/high16 v0, 0x43480000    # 200.0f

    invoke-static {p1, v0}, Lir/indoria/colorpicker/e;->a(Landroid/content/Context;F)F

    move-result v0

    float-to-int v0, v0

    iput v0, p0, Lir/indoria/colorpicker/g;->a:I

    return-void
.end method


# virtual methods
.method protected onMeasure(II)V
    .locals 7

    const/high16 v6, 0x40000000    # 2.0f

    const/high16 v5, -0x80000000

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v3

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    move-result v4

    iget v2, p0, Lir/indoria/colorpicker/g;->a:I

    if-ne v3, v6, :cond_0

    :goto_0
    invoke-virtual {p0, v0, v0}, Lir/indoria/colorpicker/g;->setMeasuredDimension(II)V

    return-void

    :cond_0
    if-ne v4, v6, :cond_1

    move v0, v1

    goto :goto_0

    :cond_1
    if-ne v3, v5, :cond_2

    if-ne v4, v5, :cond_2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    goto :goto_0

    :cond_2
    move v0, v2

    goto :goto_0
.end method
