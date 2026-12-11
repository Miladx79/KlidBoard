.class public Lcom/google/a/a/b/ac;
.super Ljava/io/FilterOutputStream;
.source "LoggingOutputStream.java"


# instance fields
.field private final a:Lcom/google/a/a/b/aa;


# direct methods
.method public constructor <init>(Ljava/io/OutputStream;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V
    .locals 1

    invoke-direct {p0, p1}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    new-instance v0, Lcom/google/a/a/b/aa;

    invoke-direct {v0, p2, p3, p4}, Lcom/google/a/a/b/aa;-><init>(Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V

    iput-object v0, p0, Lcom/google/a/a/b/ac;->a:Lcom/google/a/a/b/aa;

    return-void
.end method


# virtual methods
.method public final a()Lcom/google/a/a/b/aa;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/b/ac;->a:Lcom/google/a/a/b/aa;

    return-object v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/b/ac;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v0}, Lcom/google/a/a/b/aa;->close()V

    invoke-super {p0}, Ljava/io/FilterOutputStream;->close()V

    return-void
.end method

.method public write(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/b/ac;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    iget-object v0, p0, Lcom/google/a/a/b/ac;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v0, p1}, Lcom/google/a/a/b/aa;->write(I)V

    return-void
.end method

.method public write([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-object v0, p0, Lcom/google/a/a/b/ac;->out:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    iget-object v0, p0, Lcom/google/a/a/b/ac;->a:Lcom/google/a/a/b/aa;

    invoke-virtual {v0, p1, p2, p3}, Lcom/google/a/a/b/aa;->write([BII)V

    return-void
.end method
