.class public final La/b/d/d/a;
.super Ljava/lang/Object;
.source "ContextUtils.java"


# static fields
.field public static final a:La/a/f;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "opencensus-trace-span-key"

    invoke-static {v0}, La/a/a;->a(Ljava/lang/String;)La/a/f;

    move-result-object v0

    sput-object v0, La/b/d/d/a;->a:La/a/f;

    return-void
.end method

.method public static a(La/a/a;La/b/d/ab;)La/a/a;
    .locals 2

    const-string v0, "context"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/a;

    sget-object v1, La/b/d/d/a;->a:La/a/f;

    invoke-virtual {v0, v1, p1}, La/a/a;->a(La/a/f;Ljava/lang/Object;)La/a/a;

    move-result-object v0

    return-object v0
.end method

.method public static a(La/a/a;)La/b/d/ab;
    .locals 2

    sget-object v1, La/b/d/d/a;->a:La/a/f;

    const-string v0, "context"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/a;

    invoke-virtual {v1, v0}, La/a/f;->a(La/a/a;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/ab;

    if-nez v0, :cond_0

    sget-object v0, La/b/d/p;->a:La/b/d/p;

    :cond_0
    return-object v0
.end method
