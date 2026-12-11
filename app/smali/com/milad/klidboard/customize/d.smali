.class Lcom/milad/klidboard/customize/d;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field a:I

.field final synthetic b:Lcom/milad/klidboard/customize/c;

.field private final synthetic c:Lir/indoria/colorpicker/ColorPickerView;

.field private final synthetic d:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/c;Lir/indoria/colorpicker/ColorPickerView;Landroid/app/Dialog;)V
    .locals 1

    iput-object p1, p0, Lcom/milad/klidboard/customize/d;->b:Lcom/milad/klidboard/customize/c;

    iput-object p2, p0, Lcom/milad/klidboard/customize/d;->c:Lir/indoria/colorpicker/ColorPickerView;

    iput-object p3, p0, Lcom/milad/klidboard/customize/d;->d:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/milad/klidboard/customize/c;->a(Lcom/milad/klidboard/customize/c;)Lcom/milad/klidboard/customize/BackgroundChanger;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Lcom/milad/klidboard/customize/BackgroundChanger;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/customize/d;->a:I

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/customize/d;->b:Lcom/milad/klidboard/customize/c;

    invoke-static {v0}, Lcom/milad/klidboard/customize/c;->a(Lcom/milad/klidboard/customize/c;)Lcom/milad/klidboard/customize/BackgroundChanger;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    iget v1, p0, Lcom/milad/klidboard/customize/d;->a:I

    iget-object v2, p0, Lcom/milad/klidboard/customize/d;->c:Lir/indoria/colorpicker/ColorPickerView;

    invoke-virtual {v2}, Lir/indoria/colorpicker/ColorPickerView;->getColor()I

    move-result v2

    aput v2, v0, v1

    iget-object v0, p0, Lcom/milad/klidboard/customize/d;->d:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    iget-object v0, p0, Lcom/milad/klidboard/customize/d;->b:Lcom/milad/klidboard/customize/c;

    invoke-static {v0}, Lcom/milad/klidboard/customize/c;->a(Lcom/milad/klidboard/customize/c;)Lcom/milad/klidboard/customize/BackgroundChanger;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    return-void
.end method
