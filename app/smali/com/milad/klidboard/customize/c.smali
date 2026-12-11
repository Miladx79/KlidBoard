.class Lcom/milad/klidboard/customize/c;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/c;)Lcom/milad/klidboard/customize/BackgroundChanger;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    return-object v0
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 6

    const/4 v2, 0x0

    new-instance v3, Landroid/app/Dialog;

    iget-object v0, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {v3, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const v0, 0x7f03000b

    invoke-virtual {v3, v0}, Landroid/app/Dialog;->setContentView(I)V

    const v0, 0x7f0d007d

    invoke-virtual {v3, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lir/indoria/colorpicker/ColorPickerView;

    move v1, v2

    :goto_0
    const/16 v4, 0xa

    if-lt v2, v4, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "\u0631\u0646\u06af"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    const v1, 0x7f0d007e

    invoke-virtual {v3, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    new-instance v2, Lcom/milad/klidboard/customize/d;

    invoke-direct {v2, p0, v0, v3}, Lcom/milad/klidboard/customize/d;-><init>(Lcom/milad/klidboard/customize/c;Lir/indoria/colorpicker/ColorPickerView;Landroid/app/Dialog;)V

    invoke-virtual {v1, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f0d007b

    invoke-virtual {v3, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/customize/e;

    invoke-direct {v1, p0, v3}, Lcom/milad/klidboard/customize/e;-><init>(Lcom/milad/klidboard/customize/c;Landroid/app/Dialog;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-static {v3}, Lcom/milad/klidboard/modern/Lang;->show(Landroid/app/Dialog;)V

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v4

    iget-object v5, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v5, v5, Lcom/milad/klidboard/customize/BackgroundChanger;->b:[I

    aget v5, v5, v2

    if-ne v4, v5, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v1, v2}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    iget-object v1, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v1, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    aget v1, v1, v2

    if-nez v1, :cond_2

    const-string v1, "#ff000000"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/ColorPickerView;->setColor(I)V

    move v1, v2

    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lcom/milad/klidboard/customize/c;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v1, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    aget v1, v1, v2

    invoke-virtual {v0, v1}, Lir/indoria/colorpicker/ColorPickerView;->setColor(I)V

    move v1, v2

    goto :goto_1
.end method
