.class public abstract Lorg/a/a/c/a;
.super Ljava/lang/Object;
.source "AbstractHttpMessage.java"

# interfaces
.implements Lorg/a/a/e;


# instance fields
.field protected a:Lorg/a/a/c/f;

.field protected b:Lorg/a/a/d/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method protected constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lorg/a/a/c/a;-><init>(Lorg/a/a/d/a;)V

    return-void
.end method

.method protected constructor <init>(Lorg/a/a/d/a;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lorg/a/a/c/f;

    invoke-direct {v0}, Lorg/a/a/c/f;-><init>()V

    iput-object v0, p0, Lorg/a/a/c/a;->a:Lorg/a/a/c/f;

    iput-object p1, p0, Lorg/a/a/c/a;->b:Lorg/a/a/d/a;

    return-void
.end method


# virtual methods
.method public a([Lorg/a/a/b;)V
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/a;->a:Lorg/a/a/c/f;

    invoke-virtual {v0, p1}, Lorg/a/a/c/f;->a([Lorg/a/a/b;)V

    return-void
.end method

.method public a()[Lorg/a/a/b;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/a;->a:Lorg/a/a/c/f;

    invoke-virtual {v0}, Lorg/a/a/c/f;->b()[Lorg/a/a/b;

    move-result-object v0

    return-object v0
.end method
