.class Lorg/acra/c/a/a/a/b;
.super Ljava/lang/Object;
.source "ActivityLifecycleCallbacksWrapper.java"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field private final a:Lorg/acra/c/a/a/a/a;


# direct methods
.method public constructor <init>(Lorg/acra/c/a/a/a/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    const/4 v0, 0x0

    instance-of v1, p1, Lorg/acra/c/a/a/a/b;

    if-nez v1, :cond_1

    :cond_0
    :goto_0
    return v0

    :cond_1
    check-cast p1, Lorg/acra/c/a/a/a/b;

    iget-object v1, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    if-nez v1, :cond_2

    iget-object v1, p1, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    if-nez v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    iget-object v1, p1, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1, p2}, Lorg/acra/c/a/a/a/a;->a(Landroid/app/Activity;Landroid/os/Bundle;)V

    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1}, Lorg/acra/c/a/a/a/a;->e(Landroid/app/Activity;)V

    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1}, Lorg/acra/c/a/a/a/a;->c(Landroid/app/Activity;)V

    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1}, Lorg/acra/c/a/a/a/a;->b(Landroid/app/Activity;)V

    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1, p2}, Lorg/acra/c/a/a/a/a;->b(Landroid/app/Activity;Landroid/os/Bundle;)V

    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1}, Lorg/acra/c/a/a/a/a;->a(Landroid/app/Activity;)V

    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/c/a/a/a/b;->a:Lorg/acra/c/a/a/a/a;

    invoke-interface {v0, p1}, Lorg/acra/c/a/a/a/a;->d(Landroid/app/Activity;)V

    return-void
.end method
