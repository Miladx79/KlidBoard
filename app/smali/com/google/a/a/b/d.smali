.class final Lcom/google/a/a/b/d;
.super Ljava/util/AbstractSet;
.source "ArrayMap.java"


# instance fields
.field final synthetic a:Lcom/google/a/a/b/a;


# direct methods
.method constructor <init>(Lcom/google/a/a/b/a;)V
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/b/d;->a:Lcom/google/a/a/b/a;

    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 2

    new-instance v0, Lcom/google/a/a/b/c;

    iget-object v1, p0, Lcom/google/a/a/b/d;->a:Lcom/google/a/a/b/a;

    invoke-direct {v0, v1}, Lcom/google/a/a/b/c;-><init>(Lcom/google/a/a/b/a;)V

    return-object v0
.end method

.method public size()I
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/b/d;->a:Lcom/google/a/a/b/a;

    iget v0, v0, Lcom/google/a/a/b/a;->a:I

    return v0
.end method
