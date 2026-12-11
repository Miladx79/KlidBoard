.class Lcom/milad/klidboard/cb/c;
.super Ljava/lang/Object;
.source "CPControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/b;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/c;->a:Lcom/milad/klidboard/cb/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0xf

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/cb/c;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->a(Lcom/milad/klidboard/cb/b;)Lcom/milad/klidboard/PopUpControl;

    move-result-object v0

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->callOnClick()Z

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/cb/c;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->b(Lcom/milad/klidboard/cb/b;)Landroid/content/Context;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "com.milad.klidboard.voice"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v2, "end"

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    goto :goto_0
.end method
