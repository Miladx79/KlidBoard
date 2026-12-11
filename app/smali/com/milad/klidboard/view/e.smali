.class Lcom/milad/klidboard/view/e;
.super Landroid/os/Handler;
.source "kkk.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/view/d;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/view/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/e;->a:Lcom/milad/klidboard/view/d;

    invoke-direct {p0}, Landroid/os/Handler;-><init>()V

    return-void
.end method


# virtual methods
.method public handleMessage(Landroid/os/Message;)V
    .locals 4

    iget v0, p1, Landroid/os/Message;->what:I

    packed-switch v0, :pswitch_data_0

    :cond_0
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/view/e;->a:Lcom/milad/klidboard/view/d;

    iget v1, p1, Landroid/os/Message;->arg1:I

    invoke-static {v0, v1}, Lcom/milad/klidboard/view/d;->a(Lcom/milad/klidboard/view/d;I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/view/e;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->a(Lcom/milad/klidboard/view/d;)Landroid/widget/TextView;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lcom/milad/klidboard/view/e;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->b(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x3

    invoke-static {p0, v0}, Landroid/os/Message;->obtain(Landroid/os/Handler;I)Landroid/os/Message;

    move-result-object v0

    const-wide/16 v2, 0x32

    invoke-virtual {p0, v0, v2, v3}, Lcom/milad/klidboard/view/e;->sendMessageDelayed(Landroid/os/Message;J)Z

    goto :goto_0

    :pswitch_3
    iget-object v1, p0, Lcom/milad/klidboard/view/e;->a:Lcom/milad/klidboard/view/d;

    iget-object v0, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast v0, Landroid/view/MotionEvent;

    invoke-static {v1, v0}, Lcom/milad/klidboard/view/d;->a(Lcom/milad/klidboard/view/d;Landroid/view/MotionEvent;)Z

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
    .end packed-switch
.end method
