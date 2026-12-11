.class public final La/a/c;
.super La/a/a;
.source "Context.java"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field private final e:La/a/a;

.field private f:Z

.field private g:Ljava/lang/Throwable;

.field private h:Ljava/util/concurrent/ScheduledFuture;


# virtual methods
.method public a(La/a/a;)V
    .locals 1

    iget-object v0, p0, La/a/c;->e:La/a/a;

    invoke-virtual {v0, p1}, La/a/a;->a(La/a/a;)V

    return-void
.end method

.method public a(Ljava/lang/Throwable;)Z
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    monitor-enter p0

    :try_start_0
    iget-boolean v2, p0, La/a/c;->f:Z

    if-nez v2, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, p0, La/a/c;->f:Z

    iget-object v1, p0, La/a/c;->h:Ljava/util/concurrent/ScheduledFuture;

    if-eqz v1, :cond_0

    iget-object v1, p0, La/a/c;->h:Ljava/util/concurrent/ScheduledFuture;

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/concurrent/ScheduledFuture;->cancel(Z)Z

    const/4 v1, 0x0

    iput-object v1, p0, La/a/c;->h:Ljava/util/concurrent/ScheduledFuture;

    :cond_0
    iput-object p1, p0, La/a/c;->g:Ljava/lang/Throwable;

    :goto_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, La/a/c;->g()V

    :cond_1
    return v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_2
    move v0, v1

    goto :goto_0
.end method

.method c()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public close()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, La/a/c;->a(Ljava/lang/Throwable;)Z

    return-void
.end method

.method public d()La/a/a;
    .locals 1

    iget-object v0, p0, La/a/c;->e:La/a/a;

    invoke-virtual {v0}, La/a/a;->d()La/a/a;

    move-result-object v0

    return-object v0
.end method

.method public e()Z
    .locals 2

    const/4 v0, 0x1

    monitor-enter p0

    :try_start_0
    iget-boolean v1, p0, La/a/c;->f:Z

    if-eqz v1, :cond_0

    monitor-exit p0

    :goto_0
    return v0

    :cond_0
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-super {p0}, La/a/a;->e()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-super {p0}, La/a/a;->f()Ljava/lang/Throwable;

    move-result-object v1

    invoke-virtual {p0, v1}, La/a/c;->a(Ljava/lang/Throwable;)Z

    goto :goto_0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public f()Ljava/lang/Throwable;
    .locals 1

    invoke-virtual {p0}, La/a/c;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, La/a/c;->g:Ljava/lang/Throwable;

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method
