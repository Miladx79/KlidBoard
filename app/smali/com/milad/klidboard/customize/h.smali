.class Lcom/milad/klidboard/customize/h;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 7

    const/4 v2, 0x2

    const/4 v6, 0x1

    const/4 v5, 0x0

    const/16 v4, 0x8

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0023

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v3, 0x7f0d0028

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout;

    packed-switch p2, :pswitch_data_0

    :goto_0
    return-void

    :pswitch_0
    invoke-virtual {v0, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iput v6, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0020

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0, v5}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    goto :goto_0

    :pswitch_1
    invoke-virtual {v0, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0021

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v0, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    if-ne v0, v6, :cond_0

    move v0, v2

    :goto_1
    iput v0, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v1, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    invoke-static {v0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v0, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    goto :goto_1

    :pswitch_2
    invoke-virtual {v0, v4}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0022

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v1, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    if-ne v1, v6, :cond_1

    :goto_2
    iput v2, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v1, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    invoke-static {v0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/milad/klidboard/customize/h;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget v2, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    goto :goto_2

    nop

    :pswitch_data_0
    .packed-switch 0x7f0d0020
        :pswitch_0
        :pswitch_1
        :pswitch_2
    .end packed-switch
.end method
