.class public abstract Landroid/support/v4/app/bk;
.super Landroid/app/Service;
.source "JobIntentService.java"


# static fields
.field static final h:Ljava/lang/Object;

.field static final i:Ljava/util/HashMap;


# instance fields
.field a:Landroid/support/v4/app/bm;

.field b:Landroid/support/v4/app/bt;

.field c:Landroid/support/v4/app/bl;

.field d:Z

.field e:Z

.field f:Z

.field final g:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Landroid/support/v4/app/bk;->h:Ljava/lang/Object;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Landroid/support/v4/app/bk;->i:Ljava/util/HashMap;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    iput-boolean v0, p0, Landroid/support/v4/app/bk;->d:Z

    iput-boolean v0, p0, Landroid/support/v4/app/bk;->e:Z

    iput-boolean v0, p0, Landroid/support/v4/app/bk;->f:Z

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    :goto_0
    return-void

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    goto :goto_0
.end method

.method static a(Landroid/content/Context;Landroid/content/ComponentName;ZI)Landroid/support/v4/app/bt;
    .locals 2

    sget-object v0, Landroid/support/v4/app/bk;->i:Ljava/util/HashMap;

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/support/v4/app/bt;

    if-nez v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_2

    if-nez p2, :cond_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Can\'t be here without a job id"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    new-instance v0, Landroid/support/v4/app/bs;

    invoke-direct {v0, p0, p1, p3}, Landroid/support/v4/app/bs;-><init>(Landroid/content/Context;Landroid/content/ComponentName;I)V

    :goto_0
    sget-object v1, Landroid/support/v4/app/bk;->i:Ljava/util/HashMap;

    invoke-virtual {v1, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v0

    :cond_2
    new-instance v0, Landroid/support/v4/app/bn;

    invoke-direct {v0, p0, p1}, Landroid/support/v4/app/bn;-><init>(Landroid/content/Context;Landroid/content/ComponentName;)V

    goto :goto_0
.end method

.method public static a(Landroid/content/Context;Landroid/content/ComponentName;ILandroid/content/Intent;)V
    .locals 2

    if-nez p3, :cond_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "work must not be null"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    sget-object v1, Landroid/support/v4/app/bk;->h:Ljava/lang/Object;

    monitor-enter v1

    const/4 v0, 0x1

    :try_start_0
    invoke-static {p0, p1, v0, p2}, Landroid/support/v4/app/bk;->a(Landroid/content/Context;Landroid/content/ComponentName;ZI)Landroid/support/v4/app/bt;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/support/v4/app/bt;->a(I)V

    invoke-virtual {v0, p3}, Landroid/support/v4/app/bt;->a(Landroid/content/Intent;)V

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public static a(Landroid/content/Context;Ljava/lang/Class;ILandroid/content/Intent;)V
    .locals 1

    new-instance v0, Landroid/content/ComponentName;

    invoke-direct {v0, p0, p1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {p0, v0, p2, p3}, Landroid/support/v4/app/bk;->a(Landroid/content/Context;Landroid/content/ComponentName;ILandroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method protected abstract a(Landroid/content/Intent;)V
.end method

.method a(Z)V
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    if-nez v0, :cond_1

    new-instance v0, Landroid/support/v4/app/bl;

    invoke-direct {v0, p0}, Landroid/support/v4/app/bl;-><init>(Landroid/support/v4/app/bk;)V

    iput-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    iget-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    invoke-virtual {v0}, Landroid/support/v4/app/bt;->b()V

    :cond_0
    iget-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    sget-object v1, Landroid/os/AsyncTask;->THREAD_POOL_EXECUTOR:Ljava/util/concurrent/Executor;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Void;

    invoke-virtual {v0, v1, v2}, Landroid/support/v4/app/bl;->executeOnExecutor(Ljava/util/concurrent/Executor;[Ljava/lang/Object;)Landroid/os/AsyncTask;

    :cond_1
    return-void
.end method

.method public a()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method b()Z
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    iget-boolean v1, p0, Landroid/support/v4/app/bk;->d:Z

    invoke-virtual {v0, v1}, Landroid/support/v4/app/bl;->cancel(Z)Z

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Landroid/support/v4/app/bk;->e:Z

    invoke-virtual {p0}, Landroid/support/v4/app/bk;->a()Z

    move-result v0

    return v0
.end method

.method c()V
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    monitor-enter v1

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Landroid/support/v4/app/bk;->c:Landroid/support/v4/app/bl;

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_2

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_2

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/support/v4/app/bk;->a(Z)V

    :cond_0
    :goto_0
    monitor-exit v1

    :cond_1
    return-void

    :cond_2
    iget-boolean v0, p0, Landroid/support/v4/app/bk;->f:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    invoke-virtual {v0}, Landroid/support/v4/app/bt;->c()V

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method d()Landroid/support/v4/app/bp;
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    invoke-interface {v0}, Landroid/support/v4/app/bm;->b()Landroid/support/v4/app/bp;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    iget-object v1, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/support/v4/app/bp;

    monitor-exit v1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    const/4 v0, 0x0

    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    invoke-interface {v0}, Landroid/support/v4/app/bm;->a()Landroid/os/IBinder;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public onCreate()V
    .locals 4

    const/4 v3, 0x0

    const/4 v2, 0x0

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1a

    if-lt v0, v1, :cond_0

    new-instance v0, Landroid/support/v4/app/bq;

    invoke-direct {v0, p0}, Landroid/support/v4/app/bq;-><init>(Landroid/support/v4/app/bk;)V

    iput-object v0, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    iput-object v3, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    :goto_0
    return-void

    :cond_0
    iput-object v3, p0, Landroid/support/v4/app/bk;->a:Landroid/support/v4/app/bm;

    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {p0, v0, v2, v2}, Landroid/support/v4/app/bk;->a(Landroid/content/Context;Landroid/content/ComponentName;ZI)Landroid/support/v4/app/bt;

    move-result-object v0

    iput-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    goto :goto_0
.end method

.method public onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_0

    iget-object v1, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    monitor-enter v1

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Landroid/support/v4/app/bk;->f:Z

    iget-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    invoke-virtual {v0}, Landroid/support/v4/app/bt;->c()V

    monitor-exit v1

    :cond_0
    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    iget-object v0, p0, Landroid/support/v4/app/bk;->b:Landroid/support/v4/app/bt;

    invoke-virtual {v0}, Landroid/support/v4/app/bt;->a()V

    iget-object v1, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, Landroid/support/v4/app/bk;->g:Ljava/util/ArrayList;

    new-instance v2, Landroid/support/v4/app/bo;

    if-eqz p1, :cond_0

    :goto_0
    invoke-direct {v2, p0, p1, p3}, Landroid/support/v4/app/bo;-><init>(Landroid/support/v4/app/bk;Landroid/content/Intent;I)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/support/v4/app/bk;->a(Z)V

    monitor-exit v1

    const/4 v0, 0x3

    :goto_1
    return v0

    :cond_0
    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    const/4 v0, 0x2

    goto :goto_1
.end method
