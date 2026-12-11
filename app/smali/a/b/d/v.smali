.class public abstract La/b/d/v;
.super La/b/d/n;
.source "MessageEvent.java"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/n;-><init>()V

    return-void
.end method

.method public static a(La/b/d/x;J)La/b/d/w;
    .locals 5

    const-wide/16 v2, 0x0

    new-instance v1, La/b/d/i;

    invoke-direct {v1}, La/b/d/i;-><init>()V

    const-string v0, "type"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/x;

    invoke-virtual {v1, v0}, La/b/d/i;->a(La/b/d/x;)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, La/b/d/w;->a(J)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, La/b/d/w;->b(J)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, La/b/d/w;->c(J)La/b/d/w;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public abstract a()La/b/d/x;
.end method

.method public abstract b()J
.end method

.method public abstract c()J
.end method

.method public abstract d()J
.end method
