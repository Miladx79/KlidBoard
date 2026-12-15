.class Lcom/milad/klidboard/u;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    # KlidBoard 3.15: modern clipboard page instead of the old full-height list
    invoke-static {}, Lcom/milad/klidboard/modern/Modern;->legacyClip()Z

    move-result v0

    if-eqz v0, :km_legacy_clip

    return-void

    :km_legacy_clip

    iget-object v0, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    iget-object v0, v0, Lcom/milad/klidboard/PopUpControl;->a:Lcom/milad/klidboard/cb/b;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    new-instance v1, Lcom/milad/klidboard/cb/b;

    iget-object v2, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v2}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;)Landroid/content/Context;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {v1, v2, v3}, Lcom/milad/klidboard/cb/b;-><init>(Landroid/content/Context;Lcom/milad/klidboard/PopUpControl;)V

    invoke-virtual {v1}, Lcom/milad/klidboard/cb/b;->b()Lcom/milad/klidboard/cb/b;

    move-result-object v1

    iput-object v1, v0, Lcom/milad/klidboard/PopUpControl;->a:Lcom/milad/klidboard/cb/b;

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/u;->a:Lcom/milad/klidboard/PopUpControl;

    iget-object v0, v0, Lcom/milad/klidboard/PopUpControl;->a:Lcom/milad/klidboard/cb/b;

    invoke-virtual {v0}, Lcom/milad/klidboard/cb/b;->a()V

    return-void
.end method
