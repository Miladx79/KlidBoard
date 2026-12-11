.class public final Lcom/google/a/a/b/ad;
.super Ljava/lang/Object;
.source "LoggingStreamingContent.java"

# interfaces
.implements Lcom/google/a/a/b/aj;


# instance fields
.field private final a:Lcom/google/a/a/b/aj;

.field private final b:I

.field private final c:Ljava/util/logging/Level;

.field private final d:Ljava/util/logging/Logger;


# direct methods
.method public constructor <init>(Lcom/google/a/a/b/aj;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/a/a/b/ad;->a:Lcom/google/a/a/b/aj;

    iput-object p2, p0, Lcom/google/a/a/b/ad;->d:Ljava/util/logging/Logger;

    iput-object p3, p0, Lcom/google/a/a/b/ad;->c:Ljava/util/logging/Level;

    iput p4, p0, Lcom/google/a/a/b/ad;->b:I

    return-void
.end method


# virtual methods
.method public a(Ljava/io/OutputStream;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    new-instance v1, Lcom/google/a/a/b/ac;

    iget-object v0, p0, Lcom/google/a/a/b/ad;->d:Ljava/util/logging/Logger;

    iget-object v2, p0, Lcom/google/a/a/b/ad;->c:Ljava/util/logging/Level;

    iget v3, p0, Lcom/google/a/a/b/ad;->b:I

    invoke-direct {v1, p1, v0, v2, v3}, Lcom/google/a/a/b/ac;-><init>(Ljava/io/OutputStream;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V

    :try_start_0
    iget-object v0, p0, Lcom/google/a/a/b/ad;->a:Lcom/google/a/a/b/aj;

    invoke-interface {v0, v1}, Lcom/google/a/a/b/aj;->a(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Lcom/google/a/a/b/ac;->a()Lcom/google/a/a/b/aa;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/a/a/b/aa;->close()V

    invoke-virtual {p1}, Ljava/io/OutputStream;->flush()V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v1}, Lcom/google/a/a/b/ac;->a()Lcom/google/a/a/b/aa;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/a/a/b/aa;->close()V

    throw v0
.end method
