.class public abstract La/b/d/y;
.super La/b/d/n;
.source "NetworkEvent.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/n;-><init>()V

    return-void
.end method

.method public static a(La/b/d/aa;J)La/b/d/z;
    .locals 5

    const-wide/16 v2, 0x0

    new-instance v1, La/b/d/l;

    invoke-direct {v1}, La/b/d/l;-><init>()V

    const-string v0, "type"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/aa;

    invoke-virtual {v1, v0}, La/b/d/l;->a(La/b/d/aa;)La/b/d/z;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, La/b/d/z;->a(J)La/b/d/z;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, La/b/d/z;->b(J)La/b/d/z;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, La/b/d/z;->c(J)La/b/d/z;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public abstract a()La/b/a/d;
.end method

.method public abstract b()La/b/d/aa;
.end method

.method public abstract c()J
.end method

.method public abstract d()J
.end method

.method public abstract e()J
.end method
