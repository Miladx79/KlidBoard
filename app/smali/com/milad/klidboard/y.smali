.class Lcom/milad/klidboard/y;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    const/4 v6, 0x5

    const/4 v5, 0x3

    const/4 v4, 0x2

    const/4 v3, 0x4

    const/4 v2, 0x1

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    :goto_0
    return-void

    :pswitch_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0xf

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->callOnClick()Z

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "com.milad.klidboard.emoji"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "close"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x6

    invoke-static {v0, v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    new-instance v1, Lcom/milad/klidboard/a/l;

    invoke-direct {v1}, Lcom/milad/klidboard/a/l;-><init>()V

    invoke-virtual {v1}, Lcom/milad/klidboard/a/l;->a()[Lcom/milad/klidboard/a/n;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0, v2}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    sget-object v1, Lcom/milad/klidboard/a/b;->a:[Lcom/milad/klidboard/a/n;

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0, v4}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    sget-object v1, Lcom/milad/klidboard/a/c;->a:[Lcom/milad/klidboard/a/n;

    invoke-static {v0, v1, v4}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0, v5}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    sget-object v1, Lcom/milad/klidboard/a/d;->a:[Lcom/milad/klidboard/a/n;

    invoke-static {v0, v1, v5}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_5
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0, v3}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    sget-object v1, Lcom/milad/klidboard/a/e;->a:[Lcom/milad/klidboard/a/n;

    invoke-static {v0, v1, v3}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_6
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0, v6}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    sget-object v1, Lcom/milad/klidboard/a/f;->a:[Lcom/milad/klidboard/a/n;

    invoke-static {v0, v1, v6}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;[Lcom/milad/klidboard/a/n;I)V

    goto :goto_0

    :pswitch_7
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x7

    invoke-static {v0, v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0}, Lcom/milad/klidboard/PopUpControl;->d(Lcom/milad/klidboard/PopUpControl;)V

    goto/16 :goto_0

    :pswitch_8
    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    const/16 v1, 0x8

    invoke-static {v0, v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;I)V

    iget-object v0, p0, Lcom/milad/klidboard/y;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0}, Lcom/milad/klidboard/PopUpControl;->e(Lcom/milad/klidboard/PopUpControl;)V

    goto/16 :goto_0

    :pswitch_data_0
    .packed-switch 0x7f0d00a0
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_8
    .end packed-switch
.end method
