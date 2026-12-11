.class Lorg/acra/l;
.super Ljava/lang/Thread;
.source "ErrorReporter.java"


# instance fields
.field final synthetic a:Lorg/acra/ErrorReporter;

.field private final synthetic b:Lorg/acra/p;


# direct methods
.method constructor <init>(Lorg/acra/ErrorReporter;Lorg/acra/p;)V
    .locals 0

    iput-object p1, p0, Lorg/acra/l;->a:Lorg/acra/ErrorReporter;

    iput-object p2, p0, Lorg/acra/l;->b:Lorg/acra/p;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Lorg/acra/l;->a:Lorg/acra/ErrorReporter;

    invoke-static {v0}, Lorg/acra/ErrorReporter;->a(Lorg/acra/ErrorReporter;)Landroid/app/Application;

    move-result-object v0

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v1

    invoke-virtual {v1}, Lorg/acra/b;->D()I

    move-result v1

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lorg/acra/e/h;->a(Landroid/content/Context;II)V

    iget-object v0, p0, Lorg/acra/l;->b:Lorg/acra/p;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lorg/acra/p;->a(J)V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void
.end method
