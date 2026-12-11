.class public Lir/indoria/colorpicker/SwatchView;
.super Lir/indoria/colorpicker/g;
.source "SwatchView.java"

# interfaces
.implements Lir/indoria/colorpicker/d;


# instance fields
.field private final a:Landroid/graphics/Paint;

.field private final b:Landroid/graphics/Path;

.field private final c:Landroid/graphics/Paint;

.field private final d:Landroid/graphics/Path;

.field private final e:Landroid/graphics/Path;

.field private final f:Landroid/graphics/Paint;

.field private final g:Landroid/graphics/Paint;

.field private final h:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lir/indoria/colorpicker/SwatchView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    const/4 v3, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, p1, p2}, Lir/indoria/colorpicker/g;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    sget-object v1, Lir/indoria/colorpicker/R$styleable;->SwatchView:[I

    invoke-virtual {v0, p2, v1, v3, v3}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    sget v1, Lir/indoria/colorpicker/R$styleable;->SwatchView_radialMargin:I

    invoke-virtual {v0, v1, v2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result v0

    iput v0, p0, Lir/indoria/colorpicker/SwatchView;->h:F

    :goto_0
    invoke-static {p1}, Lir/indoria/colorpicker/e;->a(Landroid/content/Context;)Landroid/graphics/Paint;

    move-result-object v0

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->a:Landroid/graphics/Paint;

    invoke-static {p1}, Lir/indoria/colorpicker/e;->b(Landroid/content/Context;)Landroid/graphics/Paint;

    move-result-object v0

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->c:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->f:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->g:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    return-void

    :cond_0
    iput v2, p0, Lir/indoria/colorpicker/SwatchView;->h:F

    goto :goto_0
.end method

.method private static a(Landroid/graphics/Path;FFFF)V
    .locals 0

    invoke-virtual {p0}, Landroid/graphics/Path;->reset()V

    invoke-virtual {p0, p1, p1}, Landroid/graphics/Path;->moveTo(FF)V

    invoke-virtual {p0, p2, p1}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {p0, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    return-void
.end method

.method private static b(Landroid/graphics/Path;FFFF)V
    .locals 0

    invoke-virtual {p0, p4, p3}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {p0, p1, p2}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {p0, p1, p1}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {p0}, Landroid/graphics/Path;->close()V

    return-void
.end method

.method private static c(Landroid/graphics/Path;FFFF)V
    .locals 5

    const/high16 v4, 0x40000000    # 2.0f

    new-instance v0, Landroid/graphics/RectF;

    neg-float v1, p2

    neg-float v2, p2

    mul-float v3, v4, p1

    add-float/2addr v3, p2

    mul-float/2addr v4, p1

    add-float/2addr v4, p2

    invoke-direct {v0, v1, v2, v3, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    invoke-virtual {p0, v0, p3, p4}, Landroid/graphics/Path;->arcTo(Landroid/graphics/RectF;FF)V

    return-void
.end method


# virtual methods
.method a(Lir/indoria/colorpicker/c;)V
    .locals 0

    invoke-virtual {p1, p0}, Lir/indoria/colorpicker/c;->a(Lir/indoria/colorpicker/d;)V

    return-void
.end method

.method public b(Lir/indoria/colorpicker/c;)V
    .locals 2

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->g:Landroid/graphics/Paint;

    invoke-virtual {p1}, Lir/indoria/colorpicker/c;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, Lir/indoria/colorpicker/SwatchView;->invalidate()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    invoke-super {p0, p1}, Lir/indoria/colorpicker/g;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    iget-object v1, p0, Lir/indoria/colorpicker/SwatchView;->c:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    iget-object v1, p0, Lir/indoria/colorpicker/SwatchView;->f:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    iget-object v1, p0, Lir/indoria/colorpicker/SwatchView;->g:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    iget-object v1, p0, Lir/indoria/colorpicker/SwatchView;->a:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method protected onSizeChanged(IIII)V
    .locals 12

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->a:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v0

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr v0, v1

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result v1

    int-to-float v1, v1

    iget v2, p0, Lir/indoria/colorpicker/SwatchView;->h:F

    const/high16 v3, 0x40000000    # 2.0f

    mul-float/2addr v3, v2

    add-float/2addr v3, v1

    mul-float v4, v3, v3

    mul-float v5, v1, v1

    sub-float/2addr v4, v5

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v4

    double-to-float v4, v4

    sub-float v5, v1, v4

    mul-float v6, v2, v4

    div-float/2addr v6, v3

    add-float/2addr v6, v5

    mul-float v7, v2, v1

    div-float v3, v7, v3

    float-to-double v8, v4

    float-to-double v10, v1

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v8

    invoke-static {v8, v9}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v8

    double-to-float v4, v8

    const/high16 v7, 0x43870000    # 270.0f

    sub-float/2addr v7, v4

    const/high16 v8, -0x3d4c0000    # -90.0f

    const/high16 v9, 0x40000000    # 2.0f

    mul-float/2addr v4, v9

    add-float/2addr v4, v8

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    invoke-static {v8, v0, v5, v6, v3}, Lir/indoria/colorpicker/SwatchView;->a(Landroid/graphics/Path;FFFF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    invoke-static {v8, v1, v2, v7, v4}, Lir/indoria/colorpicker/SwatchView;->c(Landroid/graphics/Path;FFFF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->b:Landroid/graphics/Path;

    invoke-static {v8, v0, v5, v6, v3}, Lir/indoria/colorpicker/SwatchView;->b(Landroid/graphics/Path;FFFF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    invoke-virtual {v8}, Landroid/graphics/Path;->reset()V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    invoke-virtual {v8, v0, v0}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    const/high16 v9, 0x43610000    # 225.0f

    const/high16 v10, 0x40000000    # 2.0f

    div-float v10, v4, v10

    invoke-static {v8, v1, v2, v9, v10}, Lir/indoria/colorpicker/SwatchView;->c(Landroid/graphics/Path;FFFF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->d:Landroid/graphics/Path;

    invoke-static {v8, v0, v5, v6, v3}, Lir/indoria/colorpicker/SwatchView;->b(Landroid/graphics/Path;FFFF)V

    iget-object v8, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    invoke-static {v8, v0, v5, v6, v3}, Lir/indoria/colorpicker/SwatchView;->a(Landroid/graphics/Path;FFFF)V

    iget-object v3, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v4, v5

    invoke-static {v3, v1, v2, v7, v4}, Lir/indoria/colorpicker/SwatchView;->c(Landroid/graphics/Path;FFFF)V

    iget-object v1, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    invoke-virtual {v1, v0, v0}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->e:Landroid/graphics/Path;

    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    return-void
.end method

.method setOriginalColor(I)V
    .locals 1

    iget-object v0, p0, Lir/indoria/colorpicker/SwatchView;->f:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, Lir/indoria/colorpicker/SwatchView;->invalidate()V

    return-void
.end method
