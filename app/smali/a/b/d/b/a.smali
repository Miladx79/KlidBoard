.class public final La/b/d/b/a;
.super Ljava/lang/Object;
.source "BaseMessageEventUtils.java"


# direct methods
.method public static a(La/b/d/n;)La/b/d/v;
    .locals 4

    const-string v0, "event"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v0, p0, La/b/d/v;

    if-eqz v0, :cond_0

    check-cast p0, La/b/d/v;

    :goto_0
    return-object p0

    :cond_0
    check-cast p0, La/b/d/y;

    invoke-virtual {p0}, La/b/d/y;->b()La/b/d/aa;

    move-result-object v0

    sget-object v1, La/b/d/aa;->b:La/b/d/aa;

    if-ne v0, v1, :cond_1

    sget-object v0, La/b/d/x;->b:La/b/d/x;

    :goto_1
    invoke-virtual {p0}, La/b/d/y;->c()J

    move-result-wide v2

    invoke-static {v0, v2, v3}, La/b/d/v;->a(La/b/d/x;J)La/b/d/w;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/y;->d()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, La/b/d/w;->b(J)La/b/d/w;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/y;->e()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, La/b/d/w;->c(J)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/w;->a()La/b/d/v;

    move-result-object p0

    goto :goto_0

    :cond_1
    sget-object v0, La/b/d/x;->a:La/b/d/x;

    goto :goto_1
.end method

.method public static b(La/b/d/n;)La/b/d/y;
    .locals 4

    const-string v0, "event"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v0, p0, La/b/d/y;

    if-eqz v0, :cond_0

    check-cast p0, La/b/d/y;

    :goto_0
    return-object p0

    :cond_0
    check-cast p0, La/b/d/v;

    invoke-virtual {p0}, La/b/d/v;->a()La/b/d/x;

    move-result-object v0

    sget-object v1, La/b/d/x;->b:La/b/d/x;

    if-ne v0, v1, :cond_1

    sget-object v0, La/b/d/aa;->b:La/b/d/aa;

    :goto_1
    invoke-virtual {p0}, La/b/d/v;->b()J

    move-result-wide v2

    invoke-static {v0, v2, v3}, La/b/d/y;->a(La/b/d/aa;J)La/b/d/z;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/v;->c()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, La/b/d/z;->b(J)La/b/d/z;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/v;->d()J

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, La/b/d/z;->c(J)La/b/d/z;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/z;->a()La/b/d/y;

    move-result-object p0

    goto :goto_0

    :cond_1
    sget-object v0, La/b/d/aa;->a:La/b/d/aa;

    goto :goto_1
.end method
