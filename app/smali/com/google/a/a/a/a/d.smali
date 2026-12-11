.class Lcom/google/a/a/a/a/d;
.super Ljava/lang/Object;
.source "NetHttpRequest.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field final synthetic a:Lcom/google/a/a/a/a/f;

.field final synthetic b:Ljava/io/OutputStream;

.field final synthetic c:Lcom/google/a/a/b/aj;

.field final synthetic d:Lcom/google/a/a/a/a/c;


# direct methods
.method constructor <init>(Lcom/google/a/a/a/a/c;Lcom/google/a/a/a/a/f;Ljava/io/OutputStream;Lcom/google/a/a/b/aj;)V
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/a/a/d;->d:Lcom/google/a/a/a/a/c;

    iput-object p2, p0, Lcom/google/a/a/a/a/d;->a:Lcom/google/a/a/a/a/f;

    iput-object p3, p0, Lcom/google/a/a/a/a/d;->b:Ljava/io/OutputStream;

    iput-object p4, p0, Lcom/google/a/a/a/a/d;->c:Lcom/google/a/a/b/aj;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Boolean;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/a/a/d;->a:Lcom/google/a/a/a/a/f;

    iget-object v1, p0, Lcom/google/a/a/a/a/d;->b:Ljava/io/OutputStream;

    iget-object v2, p0, Lcom/google/a/a/a/a/d;->c:Lcom/google/a/a/b/aj;

    invoke-interface {v0, v1, v2}, Lcom/google/a/a/a/a/f;->a(Ljava/io/OutputStream;Lcom/google/a/a/b/aj;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/a/d;->a()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
