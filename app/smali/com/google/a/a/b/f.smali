.class Lcom/google/a/a/b/f;
.super Ljava/lang/Object;
.source "ArrayValueMap.java"


# instance fields
.field final a:Ljava/lang/Class;

.field final b:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(Ljava/lang/Class;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/google/a/a/b/f;->b:Ljava/util/ArrayList;

    iput-object p1, p0, Lcom/google/a/a/b/f;->a:Ljava/lang/Class;

    return-void
.end method


# virtual methods
.method a()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/a/a/b/f;->b:Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/google/a/a/b/f;->a:Ljava/lang/Class;

    invoke-static {v0, v1}, Lcom/google/a/a/b/am;->a(Ljava/util/Collection;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method a(Ljava/lang/Class;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/b/f;->a:Ljava/lang/Class;

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Lcom/google/a/a/b/ag;->a(Z)V

    iget-object v0, p0, Lcom/google/a/a/b/f;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
