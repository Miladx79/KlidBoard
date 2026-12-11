.class final Lcom/google/a/a/b/o;
.super Ljava/lang/Object;
.source "DataMap.java"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field final synthetic a:Lcom/google/a/a/b/m;

.field private b:I

.field private c:Lcom/google/a/a/b/t;

.field private d:Ljava/lang/Object;

.field private e:Z

.field private f:Z

.field private g:Lcom/google/a/a/b/t;


# direct methods
.method constructor <init>(Lcom/google/a/a/b/m;)V
    .locals 1

    iput-object p1, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, -0x1

    iput v0, p0, Lcom/google/a/a/b/o;->b:I

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map$Entry;
    .locals 4

    const/4 v2, 0x0

    const/4 v1, 0x0

    invoke-virtual {p0}, Lcom/google/a/a/b/o;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_0
    iget-object v0, p0, Lcom/google/a/a/b/o;->c:Lcom/google/a/a/b/t;

    iput-object v0, p0, Lcom/google/a/a/b/o;->g:Lcom/google/a/a/b/t;

    iget-object v0, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    iput-boolean v1, p0, Lcom/google/a/a/b/o;->f:Z

    iput-boolean v1, p0, Lcom/google/a/a/b/o;->e:Z

    iput-object v2, p0, Lcom/google/a/a/b/o;->c:Lcom/google/a/a/b/t;

    iput-object v2, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    new-instance v1, Lcom/google/a/a/b/n;

    iget-object v2, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v3, p0, Lcom/google/a/a/b/o;->g:Lcom/google/a/a/b/t;

    invoke-direct {v1, v2, v3, v0}, Lcom/google/a/a/b/n;-><init>(Lcom/google/a/a/b/m;Lcom/google/a/a/b/t;Ljava/lang/Object;)V

    return-object v1
.end method

.method public hasNext()Z
    .locals 4

    const/4 v1, 0x1

    iget-boolean v0, p0, Lcom/google/a/a/b/o;->f:Z

    if-nez v0, :cond_0

    iput-boolean v1, p0, Lcom/google/a/a/b/o;->f:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    :goto_0
    iget-object v0, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    if-nez v0, :cond_0

    iget v0, p0, Lcom/google/a/a/b/o;->b:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/google/a/a/b/o;->b:I

    iget-object v2, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v2, v2, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v0, v2, :cond_0

    iget-object v0, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v2, v0, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v0, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v0, v0, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v0, v0, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    iget v3, p0, Lcom/google/a/a/b/o;->b:I

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/b/o;->c:Lcom/google/a/a/b/t;

    iget-object v0, p0, Lcom/google/a/a/b/o;->c:Lcom/google/a/a/b/t;

    iget-object v2, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/google/a/a/b/o;->d:Ljava/lang/Object;

    if-eqz v0, :cond_1

    move v0, v1

    :goto_1
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1
.end method

.method public synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/a/a/b/o;->a()Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 3

    const/4 v1, 0x1

    iget-object v0, p0, Lcom/google/a/a/b/o;->g:Lcom/google/a/a/b/t;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/google/a/a/b/o;->e:Z

    if-nez v0, :cond_0

    move v0, v1

    :goto_0
    invoke-static {v0}, Lcom/google/a/a/b/ag;->b(Z)V

    iput-boolean v1, p0, Lcom/google/a/a/b/o;->e:Z

    iget-object v0, p0, Lcom/google/a/a/b/o;->g:Lcom/google/a/a/b/t;

    iget-object v1, p0, Lcom/google/a/a/b/o;->a:Lcom/google/a/a/b/m;

    iget-object v1, v1, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
