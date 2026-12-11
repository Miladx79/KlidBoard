.class Lcom/milad/klidboard/activities/i;
.super Ljava/lang/Object;
.source "Quick.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/activities/Quick;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/activities/Quick;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public declared-synchronized onClick(Landroid/view/View;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v0, v0, Lcom/milad/klidboard/activities/Quick;->a:I

    iget-object v1, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v1, v1, Lcom/milad/klidboard/activities/Quick;->b:I

    if-ge v0, v1, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v1, v0, Lcom/milad/klidboard/activities/Quick;->a:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Lcom/milad/klidboard/activities/Quick;->a:I

    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    invoke-virtual {v0}, Lcom/milad/klidboard/activities/Quick;->a()V

    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget-object v1, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v1, v1, Lcom/milad/klidboard/activities/Quick;->a:I

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/activities/Quick;->a(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v0, v0, Lcom/milad/klidboard/activities/Quick;->a:I

    iget-object v1, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    iget v1, v1, Lcom/milad/klidboard/activities/Quick;->b:I

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/activities/i;->a:Lcom/milad/klidboard/activities/Quick;

    invoke-virtual {v0}, Lcom/milad/klidboard/activities/Quick;->finish()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
