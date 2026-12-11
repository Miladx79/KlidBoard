.class final Lcom/google/a/a/b/c;
.super Ljava/lang/Object;
.source "ArrayMap.java"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field final synthetic a:Lcom/google/a/a/b/a;

.field private b:Z

.field private c:I


# direct methods
.method constructor <init>(Lcom/google/a/a/b/a;)V
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/b/c;->a:Lcom/google/a/a/b/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/util/Map$Entry;
    .locals 3

    iget v0, p0, Lcom/google/a/a/b/c;->c:I

    iget-object v1, p0, Lcom/google/a/a/b/c;->a:Lcom/google/a/a/b/a;

    iget v1, v1, Lcom/google/a/a/b/a;->a:I

    if-ne v0, v1, :cond_0

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0

    :cond_0
    iget v1, p0, Lcom/google/a/a/b/c;->c:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/google/a/a/b/c;->c:I

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/google/a/a/b/c;->b:Z

    new-instance v1, Lcom/google/a/a/b/b;

    iget-object v2, p0, Lcom/google/a/a/b/c;->a:Lcom/google/a/a/b/a;

    invoke-direct {v1, v2, v0}, Lcom/google/a/a/b/b;-><init>(Lcom/google/a/a/b/a;I)V

    return-object v1
.end method

.method public hasNext()Z
    .locals 2

    iget v0, p0, Lcom/google/a/a/b/c;->c:I

    iget-object v1, p0, Lcom/google/a/a/b/c;->a:Lcom/google/a/a/b/a;

    iget v1, v1, Lcom/google/a/a/b/a;->a:I

    if-ge v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public synthetic next()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/a/a/b/c;->a()Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method public remove()V
    .locals 2

    iget v0, p0, Lcom/google/a/a/b/c;->c:I

    add-int/lit8 v0, v0, -0x1

    iget-boolean v1, p0, Lcom/google/a/a/b/c;->b:Z

    if-nez v1, :cond_0

    if-gez v0, :cond_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1
    iget-object v1, p0, Lcom/google/a/a/b/c;->a:Lcom/google/a/a/b/a;

    invoke-virtual {v1, v0}, Lcom/google/a/a/b/a;->c(I)Ljava/lang/Object;

    iget v0, p0, Lcom/google/a/a/b/c;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/google/a/a/b/c;->c:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/a/a/b/c;->b:Z

    return-void
.end method
