.class final Landroid/support/v4/d/j;
.super Ljava/lang/Object;
.source "MapCollections.java"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field final a:I

.field b:I

.field c:I

.field d:Z

.field final synthetic e:Landroid/support/v4/d/i;


# direct methods
.method constructor <init>(Landroid/support/v4/d/i;I)V
    .locals 1

    iput-object p1, p0, Landroid/support/v4/d/j;->e:Landroid/support/v4/d/i;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroid/support/v4/d/j;->d:Z

    iput p2, p0, Landroid/support/v4/d/j;->a:I

    invoke-virtual {p1}, Landroid/support/v4/d/i;->a()I

    move-result v0

    iput v0, p0, Landroid/support/v4/d/j;->b:I

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    iget v0, p0, Landroid/support/v4/d/j;->c:I

    iget v1, p0, Landroid/support/v4/d/j;->b:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public next()Ljava/lang/Object;
    .locals 3

    invoke-virtual {p0}, Landroid/support/v4/d/j;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_0
    iget-object v0, p0, Landroid/support/v4/d/j;->e:Landroid/support/v4/d/i;

    iget v1, p0, Landroid/support/v4/d/j;->c:I

    iget v2, p0, Landroid/support/v4/d/j;->a:I

    invoke-virtual {v0, v1, v2}, Landroid/support/v4/d/i;->a(II)Ljava/lang/Object;

    move-result-object v0

    iget v1, p0, Landroid/support/v4/d/j;->c:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Landroid/support/v4/d/j;->c:I

    const/4 v1, 0x1

    iput-boolean v1, p0, Landroid/support/v4/d/j;->d:Z

    return-object v0
.end method

.method public remove()V
    .locals 2

    iget-boolean v0, p0, Landroid/support/v4/d/j;->d:Z

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_0
    iget v0, p0, Landroid/support/v4/d/j;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroid/support/v4/d/j;->c:I

    iget v0, p0, Landroid/support/v4/d/j;->b:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Landroid/support/v4/d/j;->b:I

    const/4 v0, 0x0

    iput-boolean v0, p0, Landroid/support/v4/d/j;->d:Z

    iget-object v0, p0, Landroid/support/v4/d/j;->e:Landroid/support/v4/d/i;

    iget v1, p0, Landroid/support/v4/d/j;->c:I

    invoke-virtual {v0, v1}, Landroid/support/v4/d/i;->a(I)V

    return-void
.end method
