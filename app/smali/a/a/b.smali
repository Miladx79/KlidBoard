.class La/a/b;
.super Ljava/lang/Object;
.source "Context.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Ljava/lang/Runnable;

.field final synthetic b:La/a/a;


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, La/a/b;->b:La/a/a;

    invoke-virtual {v0}, La/a/a;->d()La/a/a;

    move-result-object v1

    :try_start_0
    iget-object v0, p0, La/a/b;->a:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, La/a/b;->b:La/a/a;

    invoke-virtual {v0, v1}, La/a/a;->a(La/a/a;)V

    return-void

    :catchall_0
    move-exception v0

    iget-object v2, p0, La/a/b;->b:La/a/a;

    invoke-virtual {v2, v1}, La/a/a;->a(La/a/a;)V

    throw v0
.end method
