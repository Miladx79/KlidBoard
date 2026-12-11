.class public Landroid/support/v4/app/cd;
.super Landroid/support/v4/app/cq;
.source "NotificationCompat.java"


# instance fields
.field private e:Landroid/graphics/Bitmap;

.field private f:Landroid/graphics/Bitmap;

.field private g:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/support/v4/app/cq;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/graphics/Bitmap;)Landroid/support/v4/app/cd;
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/cd;->e:Landroid/graphics/Bitmap;

    return-object p0
.end method

.method public a(Ljava/lang/CharSequence;)Landroid/support/v4/app/cd;
    .locals 1

    invoke-static {p1}, Landroid/support/v4/app/cf;->d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroid/support/v4/app/cd;->b:Ljava/lang/CharSequence;

    return-object p0
.end method

.method public a(Landroid/support/v4/app/bz;)V
    .locals 7

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x10

    if-lt v0, v1, :cond_0

    iget-object v1, p0, Landroid/support/v4/app/cd;->b:Ljava/lang/CharSequence;

    iget-boolean v2, p0, Landroid/support/v4/app/cd;->d:Z

    iget-object v3, p0, Landroid/support/v4/app/cd;->c:Ljava/lang/CharSequence;

    iget-object v4, p0, Landroid/support/v4/app/cd;->e:Landroid/graphics/Bitmap;

    iget-object v5, p0, Landroid/support/v4/app/cd;->f:Landroid/graphics/Bitmap;

    iget-boolean v6, p0, Landroid/support/v4/app/cd;->g:Z

    move-object v0, p1

    invoke-static/range {v0 .. v6}, Landroid/support/v4/app/dc;->a(Landroid/support/v4/app/bz;Ljava/lang/CharSequence;ZLjava/lang/CharSequence;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V

    :cond_0
    return-void
.end method

.method public b(Landroid/graphics/Bitmap;)Landroid/support/v4/app/cd;
    .locals 1

    iput-object p1, p0, Landroid/support/v4/app/cd;->f:Landroid/graphics/Bitmap;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroid/support/v4/app/cd;->g:Z

    return-object p0
.end method

.method public b(Ljava/lang/CharSequence;)Landroid/support/v4/app/cd;
    .locals 1

    invoke-static {p1}, Landroid/support/v4/app/cf;->d(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, p0, Landroid/support/v4/app/cd;->c:Ljava/lang/CharSequence;

    const/4 v0, 0x1

    iput-boolean v0, p0, Landroid/support/v4/app/cd;->d:Z

    return-object p0
.end method
