.class Lcom/milad/klidboard/customize/i;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 2

    packed-switch p2, :pswitch_data_0

    :cond_0
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0027

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->h:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0025

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->h:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0026

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->h:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/i;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x7f0d0025
        :pswitch_1
        :pswitch_2
        :pswitch_0
    .end packed-switch
.end method
