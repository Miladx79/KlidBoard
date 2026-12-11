.class public Lcom/google/a/a/b/ab;
.super Ljava/io/FilterInputStream;
.source "LoggingInputStream.java"


# instance fields
.field private final a:Lcom/google/a/a/b/aa;


# direct methods
.method public constructor <init>(Ljava/io/InputStream;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V
    .locals 1

    invoke-direct {p0, p1}, Ljava/io/FilterInputStream;-><init>(Ljava/io/InputStream;)V

    new-instance v0, Lcom/google/a/a/b/aa;

    invoke-direct {v0, p2, p3, p4}, Lcom/google/a/a/b/aa;-><init>(Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V

    iput-object v0, p0, Lcom/google/a/a/b/ab;->a:Lcom/google/a/a/b/aa;

    return-void
.end method


# virtual methods
.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/b/ab;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v0}, Lcom/google/a/a/b/aa;->close()V

    invoke-super {p0}, Ljava/io/FilterInputStream;->close()V

    return-void
.end method

.method public read()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-super {p0}, Ljava/io/FilterInputStream;->read()I

    move-result v0

    iget-object v1, p0, Lcom/google/a/a/b/ab;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v1, v0}, Lcom/google/a/a/b/aa;->write(I)V

    return v0
.end method

.method public read([BII)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-super {p0, p1, p2, p3}, Ljava/io/FilterInputStream;->read([BII)I

    move-result v0

    if-lez v0, :cond_0

    iget-object v1, p0, Lcom/google/a/a/b/ab;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v1, p1, p2, v0}, Lcom/google/a/a/b/aa;->write([BII)V

    :cond_0
    return v0
.end method
