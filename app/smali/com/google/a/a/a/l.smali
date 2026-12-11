.class public final Lcom/google/a/a/a/l;
.super Ljava/lang/Object;
.source "HttpRequestFactory.java"


# instance fields
.field private final a:Lcom/google/a/a/a/s;

.field private final b:Lcom/google/a/a/a/m;


# direct methods
.method constructor <init>(Lcom/google/a/a/a/s;Lcom/google/a/a/a/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/a/a/a/l;->a:Lcom/google/a/a/a/s;

    iput-object p2, p0, Lcom/google/a/a/a/l;->b:Lcom/google/a/a/a/m;

    return-void
.end method


# virtual methods
.method public a(Lcom/google/a/a/a/b;)Lcom/google/a/a/a/k;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const-string v0, "GET"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, p1, v1}, Lcom/google/a/a/a/l;->a(Ljava/lang/String;Lcom/google/a/a/a/b;Lcom/google/a/a/a/c;)Lcom/google/a/a/a/k;

    move-result-object v0

    return-object v0
.end method

.method public a(Ljava/lang/String;Lcom/google/a/a/a/b;Lcom/google/a/a/a/c;)Lcom/google/a/a/a/k;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/a/l;->a:Lcom/google/a/a/a/s;

    invoke-virtual {v0}, Lcom/google/a/a/a/s;->b()Lcom/google/a/a/a/k;

    move-result-object v0

    iget-object v1, p0, Lcom/google/a/a/a/l;->b:Lcom/google/a/a/a/m;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/google/a/a/a/l;->b:Lcom/google/a/a/a/m;

    invoke-interface {v1, v0}, Lcom/google/a/a/a/m;->a(Lcom/google/a/a/a/k;)V

    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/a/a/a/k;->a(Ljava/lang/String;)Lcom/google/a/a/a/k;

    if-eqz p2, :cond_1

    invoke-virtual {v0, p2}, Lcom/google/a/a/a/k;->a(Lcom/google/a/a/a/b;)Lcom/google/a/a/a/k;

    :cond_1
    if-eqz p3, :cond_2

    invoke-virtual {v0, p3}, Lcom/google/a/a/a/k;->a(Lcom/google/a/a/a/c;)Lcom/google/a/a/a/k;

    :cond_2
    return-object v0
.end method
