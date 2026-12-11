.class Lcom/milad/klidboard/voice/f;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;

.field private final synthetic b:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/f;->b:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    const/4 v4, 0x1

    const-string v0, ""

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v1

    packed-switch v1, :pswitch_data_0

    :goto_0
    iget-object v1, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    const-string v3, "com.milad.klidboard.voice"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "gbt"

    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v2

    const-string v3, "text"

    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, Lcom/milad/klidboard/voice/f;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x7f0d00af
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
    .end packed-switch
.end method
