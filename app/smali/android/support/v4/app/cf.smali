.class public Landroid/support/v4/app/cf;
.super Ljava/lang/Object;
.source "NotificationCompat.java"


# instance fields
.field A:Landroid/os/Bundle;

.field B:I

.field C:I

.field D:Landroid/app/Notification;

.field E:Landroid/widget/RemoteViews;

.field F:Landroid/widget/RemoteViews;

.field G:Landroid/widget/RemoteViews;

.field H:Ljava/lang/String;

.field I:I

.field J:Ljava/lang/String;

.field K:J

.field public L:Landroid/app/Notification;

.field public M:Ljava/util/ArrayList;

.field private N:I

.field public a:Landroid/content/Context;

.field public b:Ljava/lang/CharSequence;

.field public c:Ljava/lang/CharSequence;

.field d:Landroid/app/PendingIntent;

.field e:Landroid/app/PendingIntent;

.field f:Landroid/widget/RemoteViews;

.field public g:Landroid/graphics/Bitmap;

.field public h:Ljava/lang/CharSequence;

.field public i:I

.field j:I

.field k:Z

.field public l:Z

.field public m:Landroid/support/v4/app/cq;

.field public n:Ljava/lang/CharSequence;

.field public o:[Ljava/lang/CharSequence;

.field p:I

.field q:I

.field r:Z

.field s:Ljava/lang/String;

.field t:Z

.field u:Ljava/lang/String;

.field public v:Ljava/util/ArrayList;

.field w:Z

.field x:Z

.field y:Z

.field z:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Landroid/support/v4/app/cf;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    const/4 v4, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroid/support/v4/app/cf;->k:Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroid/support/v4/app/cf;->v:Ljava/util/ArrayList;

    iput-boolean v4, p0, Landroid/support/v4/app/cf;->w:Z

    iput v4, p0, Landroid/support/v4/app/cf;->B:I

    iput v4, p0, Landroid/support/v4/app/cf;->C:I

    iput v4, p0, Landroid/support/v4/app/cf;->I:I

    iput v4, p0, Landroid/support/v4/app/cf;->N:I

    new-instance v0, Landroid/app/Notification;

    invoke-direct {v0}, Landroid/app/Notification;-><init>()V

    iput-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput-object p1, p0, Landroid/support/v4/app/cf;->a:Landroid/content/Context;

    iput-object p2, p0, Landroid/support/v4/app/cf;->H:Ljava/lang/String;

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Landroid/app/Notification;->when:J

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    const/4 v1, -0x1

    iput v1, v0, Landroid/app/Notification;->audioStreamType:I

    iput v4, p0, Landroid/support/v4/app/cf;->j:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroid/support/v4/app/cf;->M:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic a(Landroid/support/v4/app/cf;)I
    .locals 1

    iget v0, p0, Landroid/support/v4/app/cf;->N:I

    return v0
.end method

.method private a(IZ)V
    .locals 3

    if-eqz p2, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget v1, v0, Landroid/app/Notification;->flags:I

    or-int/2addr v1, p1

    iput v1, v0, Landroid/app/Notification;->flags:I

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget v1, v0, Landroid/app/Notification;->flags:I

    xor-int/lit8 v2, p1, -0x1

    and-int/2addr v1, v2

    iput v1, v0, Landroid/app/Notification;->flags:I

    goto :goto_0
.end method

.method protected static d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    const/16 v1, 0x1400

    if-nez p0, :cond_1

    :cond_0
    :goto_0
    return-object p0

    :cond_1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-le v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p0, v0, v1}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object p0

    goto :goto_0
.end method


# virtual methods
.method public a()Landroid/app/Notification;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/support/v4/app/cf;->b()Landroid/app/Notification;

    move-result-object v0

    return-object v0
.end method

.method public a(I)Landroid/support/v4/app/cf;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput p1, v0, Landroid/app/Notification;->icon:I

    return-object p0
.end method

.method public a(III)Landroid/support/v4/app/cf;
    .locals 5

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput p1, v0, Landroid/app/Notification;->ledARGB:I

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput p2, v0, Landroid/app/Notification;->ledOnMS:I

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput p3, v0, Landroid/app/Notification;->ledOffMS:I

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget v0, v0, Landroid/app/Notification;->ledOnMS:I

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget v0, v0, Landroid/app/Notification;->ledOffMS:I

    if-eqz v0, :cond_0

    move v0, v1

    :goto_0
    iget-object v3, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget-object v4, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iget v4, v4, Landroid/app/Notification;->flags:I

    and-int/lit8 v4, v4, -0x2

    if-eqz v0, :cond_1

    :goto_1
    or-int v0, v4, v1

    iput v0, v3, Landroid/app/Notification;->flags:I

    return-object p0

    :cond_0
    move v0, v2

    goto :goto_0

    :cond_1
    move v1, v2

    goto :goto_1
.end method

.method public a(IIZ)Landroid/support/v4/app/cf;
    .locals 0

    iput p1, p0, Landroid/support/v4/app/cf;->p:I

    iput p2, p0, Landroid/support/v4/app/cf;->q:I

    iput-boolean p3, p0, Landroid/support/v4/app/cf;->r:Z

    return-object p0
.end method

.method public a(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)Landroid/support/v4/app/cf;
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/cf;->v:Ljava/util/ArrayList;

    new-instance v1, Landroid/support/v4/app/cb;

    invoke-direct {v1, p1, p2, p3}, Landroid/support/v4/app/cb;-><init>(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public a(J)Landroid/support/v4/app/cf;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput-wide p1, v0, Landroid/app/Notification;->when:J

    return-object p0
.end method

.method public a(Landroid/app/PendingIntent;)Landroid/support/v4/app/cf;
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/cf;->d:Landroid/app/PendingIntent;

    return-object p0
.end method

.method public a(Landroid/graphics/Bitmap;)Landroid/support/v4/app/cf;
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/cf;->g:Landroid/graphics/Bitmap;

    return-object p0
.end method

.method public a(Landroid/net/Uri;)Landroid/support/v4/app/cf;
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput-object p1, v0, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    const/4 v1, -0x1

    iput v1, v0, Landroid/app/Notification;->audioStreamType:I

    return-object p0
.end method

.method public a(Landroid/support/v4/app/cq;)Landroid/support/v4/app/cf;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    if-eq v0, p1, :cond_0

    iput-object p1, p0, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    iget-object v0, p0, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/cf;->m:Landroid/support/v4/app/cq;

    invoke-virtual {v0, p0}, Landroid/support/v4/app/cq;->a(Landroid/support/v4/app/cf;)V

    :cond_0
    return-object p0
.end method

.method public a(Landroid/widget/RemoteViews;)Landroid/support/v4/app/cf;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput-object p1, v0, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    return-object p0
.end method

.method public a(Ljava/lang/CharSequence;)Landroid/support/v4/app/cf;
    .locals 1

    invoke-static {p1}, Landroid/support/v4/app/cf;->d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroid/support/v4/app/cf;->b:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public a(Ljava/lang/String;)Landroid/support/v4/app/cf;
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/cf;->H:Ljava/lang/String;

    return-object p0
.end method

.method public a(Z)Landroid/support/v4/app/cf;
    .locals 1

    const/4 v0, 0x2

    invoke-direct {p0, v0, p1}, Landroid/support/v4/app/cf;->a(IZ)V

    return-object p0
.end method

.method public b()Landroid/app/Notification;
    .locals 2

    sget-object v0, Landroid/support/v4/app/ca;->a:Landroid/support/v4/app/cp;

    invoke-virtual {p0}, Landroid/support/v4/app/cf;->c()Landroid/support/v4/app/cg;

    move-result-object v1

    invoke-interface {v0, p0, v1}, Landroid/support/v4/app/cp;->a(Landroid/support/v4/app/cf;Landroid/support/v4/app/cg;)Landroid/app/Notification;

    move-result-object v0

    return-object v0
.end method

.method public b(I)Landroid/support/v4/app/cf;
    .locals 0

    iput p1, p0, Landroid/support/v4/app/cf;->j:I

    return-object p0
.end method

.method public b(Landroid/app/PendingIntent;)Landroid/support/v4/app/cf;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    iput-object p1, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    return-object p0
.end method

.method public b(Ljava/lang/CharSequence;)Landroid/support/v4/app/cf;
    .locals 1

    invoke-static {p1}, Landroid/support/v4/app/cf;->d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroid/support/v4/app/cf;->c:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public b(Z)Landroid/support/v4/app/cf;
    .locals 1

    const/16 v0, 0x10

    invoke-direct {p0, v0, p1}, Landroid/support/v4/app/cf;->a(IZ)V

    return-object p0
.end method

.method public c(I)Landroid/support/v4/app/cf;
    .locals 0

    iput p1, p0, Landroid/support/v4/app/cf;->B:I

    return-object p0
.end method

.method public c(Ljava/lang/CharSequence;)Landroid/support/v4/app/cf;
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/cf;->L:Landroid/app/Notification;

    invoke-static {p1}, Landroid/support/v4/app/cf;->d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    iput-object v1, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public c(Z)Landroid/support/v4/app/cf;
    .locals 0

    iput-boolean p1, p0, Landroid/support/v4/app/cf;->w:Z

    return-object p0
.end method

.method protected c()Landroid/support/v4/app/cg;
    .locals 1

    new-instance v0, Landroid/support/v4/app/cg;

    invoke-direct {v0}, Landroid/support/v4/app/cg;-><init>()V

    return-object v0
.end method
