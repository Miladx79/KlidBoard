.class Lcom/milad/klidboard/k;
.super Landroid/content/BroadcastReceiver;
.source "KlidBoardMain.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    const/4 v2, 0x0

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "delete"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x43

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    iget-object v0, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(Lcom/milad/klidboard/KlidBoardMain;Landroid/view/inputmethod/EditorInfo;)V

    :goto_0
    return-void

    :cond_0
    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "close"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->o()Z

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/k;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {p2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v1

    const-string v2, "char"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0
.end method
