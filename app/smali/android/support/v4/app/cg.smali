.class public Landroid/support/v4/app/cg;
.super Ljava/lang/Object;
.source "NotificationCompat.java"


# direct methods
.method protected constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/support/v4/app/cf;Landroid/support/v4/app/bz;)Landroid/app/Notification;
    .locals 3

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    if-eqz v0, :cond_3

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    invoke-virtual {v0, p2}, Landroid/support/v4/app/cq;->b(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;

    move-result-object v0

    :goto_0
    invoke-interface {p2}, Landroid/support/v4/app/bz;->b()Landroid/app/Notification;

    move-result-object v1

    if-eqz v0, :cond_4

    iput-object v0, v1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    :cond_0
    :goto_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x10

    if-lt v0, v2, :cond_1

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    if-eqz v0, :cond_1

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    invoke-virtual {v0, p2}, Landroid/support/v4/app/cq;->c(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-object v0, v1, Landroid/app/Notification;->bigContentView:Landroid/widget/RemoteViews;

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x15

    if-lt v0, v2, :cond_2

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    if-eqz v0, :cond_2

    iget-object v0, p1, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    invoke-virtual {v0, p2}, Landroid/support/v4/app/cq;->d(Landroid/support/v4/app/bz;)Landroid/widget/RemoteViews;

    move-result-object v0

    if-eqz v0, :cond_2

    iput-object v0, v1, Landroid/app/Notification;->headsUpContentView:Landroid/widget/RemoteViews;

    :cond_2
    return-object v1

    :cond_3
    const/4 v0, 0x0

    goto :goto_0

    :cond_4
    iget-object v0, p1, Landroid/support/v4/app/cf;->E:Landroid/widget/RemoteViews;

    if-eqz v0, :cond_0

    iget-object v0, p1, Landroid/support/v4/app/cf;->E:Landroid/widget/RemoteViews;

    iput-object v0, v1, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    goto :goto_1
.end method
