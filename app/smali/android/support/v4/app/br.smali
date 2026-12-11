.class final Landroid/support/v4/app/br;
.super Ljava/lang/Object;
.source "JobIntentService.java"

# interfaces
.implements Landroid/support/v4/app/bp;


# instance fields
.field final a:Landroid/app/job/JobWorkItem;

.field final synthetic b:Landroid/support/v4/app/bq;


# direct methods
.method constructor <init>(Landroid/support/v4/app/bq;Landroid/app/job/JobWorkItem;)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/br;->b:Landroid/support/v4/app/bq;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroid/support/v4/app/br;->a:Landroid/app/job/JobWorkItem;

    return-void
.end method


# virtual methods
.method public a()Landroid/content/Intent;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/br;->a:Landroid/app/job/JobWorkItem;

    invoke-virtual {v0}, Landroid/app/job/JobWorkItem;->getIntent()Landroid/content/Intent;

    move-result-object v0

    return-object v0
.end method

.method public b()V
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/br;->b:Landroid/support/v4/app/bq;

    iget-object v1, v0, Landroid/support/v4/app/bq;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, Landroid/support/v4/app/br;->b:Landroid/support/v4/app/bq;

    iget-object v0, v0, Landroid/support/v4/app/bq;->c:Landroid/app/job/JobParameters;

    if-eqz v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/br;->b:Landroid/support/v4/app/bq;

    iget-object v0, v0, Landroid/support/v4/app/bq;->c:Landroid/app/job/JobParameters;

    iget-object v2, p0, Landroid/support/v4/app/br;->a:Landroid/app/job/JobWorkItem;

    invoke-virtual {v0, v2}, Landroid/app/job/JobParameters;->completeWork(Landroid/app/job/JobWorkItem;)V

    :cond_0
    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
