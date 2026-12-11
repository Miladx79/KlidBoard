.class Lcom/milad/klidboard/z;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/z;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-string v1, "com.milad.klidboard.emoji"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "delete"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/z;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v1}, Lcom/milad/klidboard/PopUpControl;->a(Lcom/milad/klidboard/PopUpControl;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    return-void
.end method
