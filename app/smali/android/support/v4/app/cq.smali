.class public abstract Landroid/support/v4/app/cq;
.super Ljava/lang/Object;
.source "NotificationCompat.java"


# instance fields
.field protected a:Landroid/support/v4/app/cf;

.field b:Ljava/lang/CharSequence;

.field c:Ljava/lang/CharSequence;

.field d:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroid/support/v4/app/cq;->d:Z

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public a(Landroid/support/v4/app/bz;)V
    .locals 0

    return-void
.end method

.method public a(Landroid/support/v4/app/cf;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cq;->a:Landroid/support/v4/app/cf;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Landroid/support/v4/app/cq;->a:Landroid/support/v4/app/cf;

    iget-object v0, p0, Landroid/support/v4/app/cq;->a:Landroid/support/v4/app/cf;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/cq;->a:Landroid/support/v4/app/cf;

    invoke-virtual {v0, p0}, Landroid/support/v4/app/cf;->a(Landroid/support/v4/app/cq;)Landroid/support/v4/app/cf;

    :cond_0
    return-void
.end method

.method public b(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public c(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public d(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
