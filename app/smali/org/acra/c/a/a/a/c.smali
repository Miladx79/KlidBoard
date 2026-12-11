.class public final Lorg/acra/c/a/a/a/c;
.super Ljava/lang/Object;
.source "ApplicationHelper.java"


# direct methods
.method public static a(Landroid/app/Application;Lorg/acra/c/a/a/a/a;)V
    .locals 1

    new-instance v0, Lorg/acra/c/a/a/a/b;

    invoke-direct {v0, p1}, Lorg/acra/c/a/a/a/b;-><init>(Lorg/acra/c/a/a/a/a;)V

    invoke-virtual {p0, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    return-void
.end method
