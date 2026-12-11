.class public final Lcom/google/a/a/a/e;
.super Ljava/lang/Object;
.source "HttpEncodingStreamingContent.java"

# interfaces
.implements Lcom/google/a/a/b/aj;


# instance fields
.field private final a:Lcom/google/a/a/b/aj;

.field private final b:Lcom/google/a/a/a/d;


# direct methods
.method public constructor <init>(Lcom/google/a/a/b/aj;Lcom/google/a/a/a/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/aj;

    iput-object v0, p0, Lcom/google/a/a/a/e;->a:Lcom/google/a/a/b/aj;

    invoke-static {p2}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/a/d;

    iput-object v0, p0, Lcom/google/a/a/a/e;->b:Lcom/google/a/a/a/d;

    return-void
.end method


# virtual methods
.method public a(Ljava/io/OutputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/a/e;->b:Lcom/google/a/a/a/d;

    iget-object v1, p0, Lcom/google/a/a/a/e;->a:Lcom/google/a/a/b/aj;

    invoke-interface {v0, v1, p1}, Lcom/google/a/a/a/d;->a(Lcom/google/a/a/b/aj;Ljava/io/OutputStream;)V

    return-void
.end method
