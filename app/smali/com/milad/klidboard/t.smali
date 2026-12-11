.class Lcom/milad/klidboard/t;
.super Ljava/lang/Object;
.source "KlidBoardStart.java"

# interfaces
.implements Landroid/content/ServiceConnection;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/s;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/s;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {p2}, Lcom/a/a/b;->a(Landroid/os/IBinder;)Lcom/a/a/a;

    move-result-object v1

    iput-object v1, v0, Lcom/milad/klidboard/s;->a:Lcom/a/a/a;

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    iget-object v0, v0, Lcom/milad/klidboard/s;->a:Lcom/a/a/a;

    invoke-interface {v0}, Lcom/a/a/a;->a()Z

    move-result v0

    const/4 v0, 0x1

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {v0}, Lcom/milad/klidboard/s;->a(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->i()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {v1}, Lcom/milad/klidboard/s;->a(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v1

    const-class v2, Lcom/milad/klidboard/AppDialog;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "er"

    sget v2, Lcom/milad/klidboard/d;->b:I

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {v1}, Lcom/milad/klidboard/s;->a(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {v0}, Lcom/milad/klidboard/s;->a(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    invoke-static {v1}, Lcom/milad/klidboard/s;->b(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/t;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->unbindService(Landroid/content/ServiceConnection;)V

    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/milad/klidboard/s;->a(Lcom/milad/klidboard/s;Lcom/milad/klidboard/t;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :goto_1
    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/t;->a:Lcom/milad/klidboard/s;

    const/4 v1, 0x0

    iput-object v1, v0, Lcom/milad/klidboard/s;->b:Ljava/lang/Object;

    return-void
.end method
