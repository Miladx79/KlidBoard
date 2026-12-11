.class final Lcom/google/a/a/b/ai;
.super Ljava/lang/Object;
.source "Sleeper.java"

# interfaces
.implements Lcom/google/a/a/b/ah;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(J)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    invoke-static {p1, p2}, Ljava/lang/Thread;->sleep(J)V

    return-void
.end method
