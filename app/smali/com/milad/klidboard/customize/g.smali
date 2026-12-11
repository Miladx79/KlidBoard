.class Lcom/milad/klidboard/customize/g;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/widget/RadioGroup$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;

.field private final synthetic b:Landroid/widget/ScrollView;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;Landroid/widget/ScrollView;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iput-object p2, p0, Lcom/milad/klidboard/customize/g;->b:Landroid/widget/ScrollView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/RadioGroup;I)V
    .locals 8

    const/4 v7, 0x1

    const/16 v6, 0x8

    const/4 v5, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d001b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v2, 0x7f0d001e

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout;

    packed-switch p2, :pswitch_data_0

    :cond_0
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->b:Landroid/widget/ScrollView;

    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0018

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->b:Landroid/widget/ScrollView;

    invoke-virtual {v0, v6}, Landroid/widget/ScrollView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0017

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    :pswitch_2
    iget-object v2, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const-string v3, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-static {v2, v3}, Landroid/support/v4/a/a;->b(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    new-array v3, v7, [Ljava/lang/String;

    const-string v4, "android.permission.WRITE_EXTERNAL_STORAGE"

    aput-object v4, v3, v5

    invoke-static {v2, v3, v7}, Landroid/support/v4/app/a;->a(Landroid/app/Activity;[Ljava/lang/String;I)V

    :cond_1
    iget-object v2, p0, Lcom/milad/klidboard/customize/g;->b:Landroid/widget/ScrollView;

    invoke-virtual {v2, v5}, Landroid/widget/ScrollView;->setVisibility(I)V

    invoke-virtual {v0, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v6}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0016

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto :goto_0

    :pswitch_3
    iget-object v2, p0, Lcom/milad/klidboard/customize/g;->b:Landroid/widget/ScrollView;

    invoke-virtual {v2, v5}, Landroid/widget/ScrollView;->setVisibility(I)V

    invoke-virtual {v0, v6}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    const v1, 0x7f0d0015

    iput v1, v0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/g;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x7f0d0015
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
