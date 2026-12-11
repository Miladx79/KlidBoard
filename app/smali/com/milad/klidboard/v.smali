.class Lcom/milad/klidboard/v;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0}, Lcom/milad/klidboard/PopUpControl;->b(Lcom/milad/klidboard/PopUpControl;)Lcom/milad/klidboard/voice/d;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    new-instance v1, Lcom/milad/klidboard/voice/d;

    iget-object v2, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v2}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {v1, v2, v3}, Lcom/milad/klidboard/voice/d;-><init>(Landroid/content/Context;Lcom/milad/klidboard/PopUpControl;)V

    invoke-virtual {v1}, Lcom/milad/klidboard/voice/d;->a()Lcom/milad/klidboard/voice/d;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;Lcom/milad/klidboard/voice/d;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/v;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0}, Lcom/milad/klidboard/PopUpControl;->b(Lcom/milad/klidboard/PopUpControl;)Lcom/milad/klidboard/voice/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/milad/klidboard/voice/d;->b()V

    return-void
.end method
