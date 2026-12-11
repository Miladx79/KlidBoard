.class public abstract La/a/h;
.super Ljava/lang/Object;
.source "Context.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract a()La/a/a;
.end method

.method public a(La/a/a;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Deprecated. Do not call."

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public abstract a(La/a/a;La/a/a;)V
.end method

.method public b(La/a/a;)La/a/a;
    .locals 1

    invoke-virtual {p0}, La/a/h;->a()La/a/a;

    move-result-object v0

    invoke-virtual {p0, p1}, La/a/h;->a(La/a/a;)V

    return-object v0
.end method
