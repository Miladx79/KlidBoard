.class La/a/e;
.super Ljava/lang/Object;
.source "Context.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:La/a/a;

.field private final b:Ljava/util/concurrent/Executor;

.field private final c:La/a/d;


# direct methods
.method private a()V
    .locals 4

    :try_start_0
    iget-object v0, p0, La/a/e;->b:Ljava/util/concurrent/Executor;

    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    invoke-static {}, La/a/a;->h()Ljava/util/logging/Logger;

    move-result-object v1

    sget-object v2, Ljava/util/logging/Level;->INFO:Ljava/util/logging/Level;

    const-string v3, "Exception notifying context listener"

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0
.end method

.method static synthetic a(La/a/e;)V
    .locals 0

    invoke-direct {p0}, La/a/e;->a()V

    return-void
.end method

.method static synthetic b(La/a/e;)La/a/d;
    .locals 1

    iget-object v0, p0, La/a/e;->c:La/a/d;

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, La/a/e;->c:La/a/d;

    iget-object v1, p0, La/a/e;->a:La/a/a;

    invoke-interface {v0, v1}, La/a/d;->a(La/a/a;)V

    return-void
.end method
