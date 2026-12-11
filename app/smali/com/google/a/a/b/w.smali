.class final Lcom/google/a/a/b/w;
.super Ljava/util/AbstractSet;
.source "GenericData.java"


# instance fields
.field final synthetic a:Lcom/google/a/a/b/u;

.field private final b:Lcom/google/a/a/b/p;


# direct methods
.method constructor <init>(Lcom/google/a/a/b/u;)V
    .locals 2

    iput-object p1, p0, Lcom/google/a/a/b/w;->a:Lcom/google/a/a/b/u;

    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    new-instance v0, Lcom/google/a/a/b/m;

    iget-object v1, p1, Lcom/google/a/a/b/u;->b:Lcom/google/a/a/b/j;

    invoke-virtual {v1}, Lcom/google/a/a/b/j;->a()Z

    move-result v1

    invoke-direct {v0, p1, v1}, Lcom/google/a/a/b/m;-><init>(Ljava/lang/Object;Z)V

    invoke-virtual {v0}, Lcom/google/a/a/b/m;->a()Lcom/google/a/a/b/p;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/b/w;->b:Lcom/google/a/a/b/p;

    return-void
.end method


# virtual methods
.method public clear()V
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/b/w;->a:Lcom/google/a/a/b/u;

    iget-object v0, v0, Lcom/google/a/a/b/u;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iget-object v0, p0, Lcom/google/a/a/b/w;->b:Lcom/google/a/a/b/p;

    invoke-virtual {v0}, Lcom/google/a/a/b/p;->clear()V

    return-void
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 3

    new-instance v0, Lcom/google/a/a/b/v;

    iget-object v1, p0, Lcom/google/a/a/b/w;->a:Lcom/google/a/a/b/u;

    iget-object v2, p0, Lcom/google/a/a/b/w;->b:Lcom/google/a/a/b/p;

    invoke-direct {v0, v1, v2}, Lcom/google/a/a/b/v;-><init>(Lcom/google/a/a/b/u;Lcom/google/a/a/b/p;)V

    return-object v0
.end method

.method public size()I
    .locals 2

    iget-object v0, p0, Lcom/google/a/a/b/w;->a:Lcom/google/a/a/b/u;

    iget-object v0, v0, Lcom/google/a/a/b/u;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    iget-object v1, p0, Lcom/google/a/a/b/w;->b:Lcom/google/a/a/b/p;

    invoke-virtual {v1}, Lcom/google/a/a/b/p;->size()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method
