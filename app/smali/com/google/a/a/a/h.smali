.class final Lcom/google/a/a/a/h;
.super Ljava/lang/Object;
.source "HttpHeaders.java"


# instance fields
.field final a:Lcom/google/a/a/b/e;

.field final b:Ljava/lang/StringBuilder;

.field final c:Lcom/google/a/a/b/j;

.field final d:Ljava/util/List;


# direct methods
.method public constructor <init>(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;)V
    .locals 4

    const/4 v3, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/reflect/Type;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lcom/google/a/a/a/h;->d:Ljava/util/List;

    invoke-static {v0, v3}, Lcom/google/a/a/b/j;->a(Ljava/lang/Class;Z)Lcom/google/a/a/b/j;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/h;->c:Lcom/google/a/a/b/j;

    iput-object p2, p0, Lcom/google/a/a/a/h;->b:Ljava/lang/StringBuilder;

    new-instance v0, Lcom/google/a/a/b/e;

    invoke-direct {v0, p1}, Lcom/google/a/a/b/e;-><init>(Ljava/lang/Object;)V

    iput-object v0, p0, Lcom/google/a/a/a/h;->a:Lcom/google/a/a/b/e;

    return-void
.end method


# virtual methods
.method a()V
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/h;->a:Lcom/google/a/a/b/e;

    invoke-virtual {v0}, Lcom/google/a/a/b/e;->a()V

    return-void
.end method
