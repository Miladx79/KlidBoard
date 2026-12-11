.class final Landroid/support/v4/app/bl;
.super Landroid/os/AsyncTask;
.source "JobIntentService.java"


# instance fields
.field final synthetic a:Landroid/support/v4/app/bk;


# direct methods
.method constructor <init>(Landroid/support/v4/app/bk;)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/bl;->a:Landroid/support/v4/app/bk;

    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    return-void
.end method


# virtual methods
.method protected varargs a([Ljava/lang/Void;)Ljava/lang/Void;
    .locals 3

    :goto_0
    iget-object v0, p0, Landroid/support/v4/app/bl;->a:Landroid/support/v4/app/bk;

    invoke-virtual {v0}, Landroid/support/v4/app/bk;->d()Landroid/support/v4/app/bp;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Landroid/support/v4/app/bl;->a:Landroid/support/v4/app/bk;

    invoke-interface {v0}, Landroid/support/v4/app/bp;->a()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/support/v4/app/bk;->a(Landroid/content/Intent;)V

    invoke-interface {v0}, Landroid/support/v4/app/bp;->b()V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method protected a(Ljava/lang/Void;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/bl;->a:Landroid/support/v4/app/bk;

    invoke-virtual {v0}, Landroid/support/v4/app/bk;->c()V

    return-void
.end method

.method protected b(Ljava/lang/Void;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/bl;->a:Landroid/support/v4/app/bk;

    invoke-virtual {v0}, Landroid/support/v4/app/bk;->c()V

    return-void
.end method

.method protected synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, [Ljava/lang/Void;

    invoke-virtual {p0, p1}, Landroid/support/v4/app/bl;->a([Ljava/lang/Void;)Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

.method protected synthetic onCancelled(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Landroid/support/v4/app/bl;->a(Ljava/lang/Void;)V

    return-void
.end method

.method protected synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/lang/Void;

    invoke-virtual {p0, p1}, Landroid/support/v4/app/bl;->b(Ljava/lang/Void;)V

    return-void
.end method
