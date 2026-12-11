.class public final Lcom/google/a/a/a/n;
.super Ljava/lang/Object;
.source "HttpResponse.java"


# instance fields
.field a:Lcom/google/a/a/a/v;

.field private b:Ljava/io/InputStream;

.field private final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private final e:Lcom/google/a/a/a/j;

.field private final f:I

.field private final g:Ljava/lang/String;

.field private final h:Lcom/google/a/a/a/k;

.field private final i:Z

.field private j:I

.field private k:Z

.field private l:Z


# direct methods
.method constructor <init>(Lcom/google/a/a/a/k;Lcom/google/a/a/a/v;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/a/a/a/n;->h:Lcom/google/a/a/a/k;

    invoke-virtual {p1}, Lcom/google/a/a/a/k;->f()Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/a/a/a/n;->i:Z

    invoke-virtual {p1}, Lcom/google/a/a/a/k;->a()I

    move-result v0

    iput v0, p0, Lcom/google/a/a/a/n;->j:I

    invoke-virtual {p1}, Lcom/google/a/a/a/k;->b()Z

    move-result v0

    iput-boolean v0, p0, Lcom/google/a/a/a/n;->k:Z

    iput-object p2, p0, Lcom/google/a/a/a/n;->a:Lcom/google/a/a/a/v;

    invoke-virtual {p2}, Lcom/google/a/a/a/v;->b()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/n;->c:Ljava/lang/String;

    invoke-virtual {p2}, Lcom/google/a/a/a/v;->f()I

    move-result v0

    if-gez v0, :cond_0

    move v0, v1

    :cond_0
    iput v0, p0, Lcom/google/a/a/a/n;->f:I

    invoke-virtual {p2}, Lcom/google/a/a/a/v;->g()Ljava/lang/String;

    move-result-object v4

    iput-object v4, p0, Lcom/google/a/a/a/n;->g:Ljava/lang/String;

    sget-object v5, Lcom/google/a/a/a/s;->a:Ljava/util/logging/Logger;

    iget-boolean v0, p0, Lcom/google/a/a/a/n;->k:Z

    if-eqz v0, :cond_4

    sget-object v0, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    move v3, v1

    :goto_0
    if-eqz v3, :cond_8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "-------------- RESPONSE --------------"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    sget-object v6, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lcom/google/a/a/a/v;->e()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    :goto_1
    sget-object v1, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_2
    invoke-virtual {p1}, Lcom/google/a/a/a/k;->d()Lcom/google/a/a/a/g;

    move-result-object v4

    if-eqz v3, :cond_6

    move-object v1, v0

    :goto_3
    invoke-virtual {v4, p2, v1}, Lcom/google/a/a/a/g;->a(Lcom/google/a/a/a/v;Ljava/lang/StringBuilder;)V

    invoke-virtual {p2}, Lcom/google/a/a/a/v;->d()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-virtual {p1}, Lcom/google/a/a/a/k;->d()Lcom/google/a/a/a/g;

    move-result-object v1

    invoke-virtual {v1}, Lcom/google/a/a/a/g;->b()Ljava/lang/String;

    move-result-object v1

    :cond_2
    iput-object v1, p0, Lcom/google/a/a/a/n;->d:Ljava/lang/String;

    if-nez v1, :cond_7

    :goto_4
    iput-object v2, p0, Lcom/google/a/a/a/n;->e:Lcom/google/a/a/a/j;

    if-eqz v3, :cond_3

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/logging/Logger;->config(Ljava/lang/String;)V

    :cond_3
    return-void

    :cond_4
    move v3, v1

    goto :goto_0

    :cond_5
    iget v1, p0, Lcom/google/a/a/a/n;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-eqz v4, :cond_1

    const/16 v1, 0x20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_6
    move-object v1, v2

    goto :goto_3

    :cond_7
    new-instance v2, Lcom/google/a/a/a/j;

    invoke-direct {v2, v1}, Lcom/google/a/a/a/j;-><init>(Ljava/lang/String;)V

    goto :goto_4

    :cond_8
    move-object v0, v2

    goto :goto_2
.end method


# virtual methods
.method public a()Lcom/google/a/a/a/g;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/n;->h:Lcom/google/a/a/a/k;

    invoke-virtual {v0}, Lcom/google/a/a/a/k;->d()Lcom/google/a/a/a/g;

    move-result-object v0

    return-object v0
.end method

.method public b()Z
    .locals 1

    iget v0, p0, Lcom/google/a/a/a/n;->f:I

    invoke-static {v0}, Lcom/google/a/a/a/r;->a(I)Z

    move-result v0

    return v0
.end method

.method public c()I
    .locals 1

    iget v0, p0, Lcom/google/a/a/a/n;->f:I

    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/n;->g:Ljava/lang/String;

    return-object v0
.end method

.method public e()Ljava/io/InputStream;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    iget-boolean v0, p0, Lcom/google/a/a/a/n;->l:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/google/a/a/a/n;->a:Lcom/google/a/a/a/v;

    invoke-virtual {v0}, Lcom/google/a/a/a/v;->a()Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_2

    :try_start_0
    iget-object v1, p0, Lcom/google/a/a/a/n;->c:Ljava/lang/String;

    iget-boolean v2, p0, Lcom/google/a/a/a/n;->i:Z

    if-nez v2, :cond_0

    if-eqz v1, :cond_0

    const-string v2, "gzip"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Ljava/util/zip/GZIPInputStream;

    invoke-direct {v1, v0}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v1

    :cond_0
    :try_start_1
    sget-object v2, Lcom/google/a/a/a/s;->a:Ljava/util/logging/Logger;

    iget-boolean v1, p0, Lcom/google/a/a/a/n;->k:Z

    if-eqz v1, :cond_1

    sget-object v1, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    invoke-virtual {v2, v1}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v1, Lcom/google/a/a/b/ab;

    sget-object v3, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    iget v4, p0, Lcom/google/a/a/a/n;->j:I

    invoke-direct {v1, v0, v2, v3, v4}, Lcom/google/a/a/b/ab;-><init>(Ljava/io/InputStream;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V

    move-object v0, v1

    :cond_1
    iput-object v0, p0, Lcom/google/a/a/a/n;->b:Ljava/io/InputStream;
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/google/a/a/a/n;->l:Z

    :cond_3
    iget-object v0, p0, Lcom/google/a/a/a/n;->b:Ljava/io/InputStream;

    return-object v0

    :catch_0
    move-exception v1

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    goto :goto_0

    :catchall_0
    move-exception v1

    move-object v5, v1

    move-object v1, v0

    move-object v0, v5

    :goto_1
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    throw v0

    :catchall_1
    move-exception v1

    move-object v5, v1

    move-object v1, v0

    move-object v0, v5

    goto :goto_1
.end method

.method public f()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/n;->e()Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    :cond_0
    return-void
.end method

.method public g()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/n;->f()V

    iget-object v0, p0, Lcom/google/a/a/a/n;->a:Lcom/google/a/a/a/v;

    invoke-virtual {v0}, Lcom/google/a/a/a/v;->i()V

    return-void
.end method

.method public h()Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/n;->e()Ljava/io/InputStream;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    :goto_0
    return-object v0

    :cond_0
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    invoke-static {v0, v1}, Lcom/google/a/a/b/y;->a(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    invoke-virtual {p0}, Lcom/google/a/a/a/n;->i()Ljava/nio/charset/Charset;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0
.end method

.method public i()Ljava/nio/charset/Charset;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/n;->e:Lcom/google/a/a/a/j;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/google/a/a/a/n;->e:Lcom/google/a/a/a/j;

    invoke-virtual {v0}, Lcom/google/a/a/a/j;->d()Ljava/nio/charset/Charset;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, Lcom/google/a/a/b/i;->b:Ljava/nio/charset/Charset;

    :goto_0
    return-object v0

    :cond_1
    iget-object v0, p0, Lcom/google/a/a/a/n;->e:Lcom/google/a/a/a/j;

    invoke-virtual {v0}, Lcom/google/a/a/a/j;->d()Ljava/nio/charset/Charset;

    move-result-object v0

    goto :goto_0
.end method
