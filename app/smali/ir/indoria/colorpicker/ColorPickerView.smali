.class public Lir/indoria/colorpicker/ColorPickerView;
.super Landroid/widget/FrameLayout;
.source "ColorPickerView.java"


# instance fields
.field private final a:Lir/indoria/colorpicker/AlphaView;

.field private final b:Landroid/widget/EditText;

.field private final c:Lir/indoria/colorpicker/c;

.field private final d:Lir/indoria/colorpicker/SwatchView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lir/indoria/colorpicker/ColorPickerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    new-instance v0, Lir/indoria/colorpicker/c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lir/indoria/colorpicker/c;-><init>(I)V

    iput-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    sget v1, Lir/indoria/colorpicker/R$layout;->picker:I

    invoke-virtual {v0, v1, p0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    sget v0, Lir/indoria/colorpicker/R$id;->swatchView:I

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lir/indoria/colorpicker/SwatchView;

    iput-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->d:Lir/indoria/colorpicker/SwatchView;

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->d:Lir/indoria/colorpicker/SwatchView;

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/SwatchView;->a(Lir/indoria/colorpicker/c;)V

    sget v0, Lir/indoria/colorpicker/R$id;->hueSatView:I

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lir/indoria/colorpicker/HueSatView;

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/HueSatView;->a(Lir/indoria/colorpicker/c;)V

    sget v0, Lir/indoria/colorpicker/R$id;->valueView:I

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lir/indoria/colorpicker/ValueView;

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/ValueView;->a(Lir/indoria/colorpicker/c;)V

    sget v0, Lir/indoria/colorpicker/R$id;->alphaView:I

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lir/indoria/colorpicker/AlphaView;

    iput-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->a:Lir/indoria/colorpicker/AlphaView;

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->a:Lir/indoria/colorpicker/AlphaView;

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/AlphaView;->a(Lir/indoria/colorpicker/c;)V

    sget v0, Lir/indoria/colorpicker/R$id;->hexEdit:I

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->b:Landroid/widget/EditText;

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->b:Landroid/widget/EditText;

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-static {v0, v1}, Lir/indoria/colorpicker/a;->a(Landroid/widget/EditText;Lir/indoria/colorpicker/c;)V

    invoke-virtual {p0, p2}, Lir/indoria/colorpicker/ColorPickerView;->a(Landroid/util/AttributeSet;)V

    return-void
.end method


# virtual methods
.method a(Landroid/util/AttributeSet;)V
    .locals 4

    const/4 v3, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lir/indoria/colorpicker/ColorPickerView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    sget-object v1, Lir/indoria/colorpicker/R$styleable;->ColorPicker:[I

    invoke-virtual {v0, p1, v1, v2, v2}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object v0

    sget v1, Lir/indoria/colorpicker/R$styleable;->ColorPicker_colorpicker_showAlpha:I

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v1

    invoke-virtual {p0, v1}, Lir/indoria/colorpicker/ColorPickerView;->a(Z)V

    sget v1, Lir/indoria/colorpicker/R$styleable;->ColorPicker_colorpicker_showHex:I

    invoke-virtual {v0, v1, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v0

    invoke-virtual {p0, v0}, Lir/indoria/colorpicker/ColorPickerView;->b(Z)V

    :cond_0
    return-void
.end method

.method public a(Z)V
    .locals 2

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->a:Lir/indoria/colorpicker/AlphaView;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {v1, v0}, Lir/indoria/colorpicker/AlphaView;->setVisibility(I)V

    return-void

    :cond_0
    const/16 v0, 0x8

    goto :goto_0
.end method

.method public b(Z)V
    .locals 2

    iget-object v1, p0, Lir/indoria/colorpicker/ColorPickerView;->b:Landroid/widget/EditText;

    if-eqz p1, :cond_0

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setVisibility(I)V

    return-void

    :cond_0
    const/16 v0, 0x8

    goto :goto_0
.end method

.method public getColor()I
    .locals 1

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    invoke-virtual {v0}, Lir/indoria/colorpicker/c;->a()I

    move-result v0

    return v0
.end method

.method public setColor(I)V
    .locals 0

    invoke-virtual {p0, p1}, Lir/indoria/colorpicker/ColorPickerView;->setOriginalColor(I)V

    invoke-virtual {p0, p1}, Lir/indoria/colorpicker/ColorPickerView;->setCurrentColor(I)V

    return-void
.end method

.method public setCurrentColor(I)V
    .locals 2

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->c:Lir/indoria/colorpicker/c;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lir/indoria/colorpicker/c;->b(ILir/indoria/colorpicker/d;)V

    return-void
.end method

.method public setOriginalColor(I)V
    .locals 1

    iget-object v0, p0, Lir/indoria/colorpicker/ColorPickerView;->d:Lir/indoria/colorpicker/SwatchView;

    invoke-virtual {v0, p1}, Lir/indoria/colorpicker/SwatchView;->setOriginalColor(I)V

    return-void
.end method
