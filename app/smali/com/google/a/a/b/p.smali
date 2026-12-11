.class final Lcom/google/a/a/b/p;
.super Ljava/util/AbstractSet;
.source "DataMap.java"


# instance fields
.field final synthetic a:Lcom/google/a/a/b/m;


# direct methods
.method constructor <init>(Lcom/google/a/a/b/m;)V
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/google/a/a/b/o;
    .locals 2

    new-instance v0, Lcom/google/a/a/b/o;

    iget-object v1, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    invoke-direct {v0, v1}, Lcom/google/a/a/b/o;-><init>(Lcom/google/a/a/b/m;)V

    return-object v0
.end method

.method public clear()V
    .locals 4

    iget-object v0, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v0, v0, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v0, v0, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v2, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    invoke-virtual {v2, v0}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v0

    iget-object v2, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    const/4 v3, 0x0

    invoke-virtual {v0, v2, v3}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public isEmpty()Z
    .locals 3

    iget-object v0, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v0, v0, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v0, v0, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v2, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    invoke-virtual {v2, v0}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v0

    iget-object v2, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    invoke-virtual {v0, v2}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public synthetic iterator()Ljava/util/Iterator;
    .locals 1

    invoke-virtual {p0}, Lcom/google/a/a/b/p;->a()Lcom/google/a/a/b/o;

    move-result-object v0

    return-object v0
.end method

.method public size()I
    .locals 4

    const/4 v0, 0x0

    iget-object v1, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v1, v1, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    iget-object v1, v1, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    move v1, v0

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v3, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v3, v3, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    invoke-virtual {v3, v0}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v0

    iget-object v3, p0, Lcom/google/a/a/b/p;->a:Lcom/google/a/a/b/m;

    iget-object v3, v3, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    invoke-virtual {v0, v3}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_1

    add-int/lit8 v0, v1, 0x1

    :goto_1
    move v1, v0

    goto :goto_0

    :cond_0
    return v1

    :cond_1
    move v0, v1

    goto :goto_1
.end method
