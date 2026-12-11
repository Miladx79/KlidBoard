.class public interface abstract Lcom/google/a/a/b/ah;
.super Ljava/lang/Object;
.source "Sleeper.java"


# static fields
.field public static final a:Lcom/google/a/a/b/ah;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/google/a/a/b/ai;

    invoke-direct {v0}, Lcom/google/a/a/b/ai;-><init>()V

    sput-object v0, Lcom/google/a/a/b/ah;->a:Lcom/google/a/a/b/ah;

    return-void
.end method


# virtual methods
.method public abstract a(J)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation
.end method
