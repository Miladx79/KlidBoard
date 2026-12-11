.class public abstract La/b/a/d;
.super Ljava/lang/Object;
.source "Timestamp.java"

# interfaces
.implements Ljava/lang/Comparable;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(La/b/a/d;)I
    .locals 4

    invoke-virtual {p0}, La/b/a/d;->a()J

    move-result-wide v0

    invoke-virtual {p1}, La/b/a/d;->a()J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, La/b/a/c;->a(JJ)I

    move-result v0

    if-eqz v0, :cond_0

    :goto_0
    return v0

    :cond_0
    invoke-virtual {p0}, La/b/a/d;->b()I

    move-result v0

    int-to-long v0, v0

    invoke-virtual {p1}, La/b/a/d;->b()I

    move-result v2

    int-to-long v2, v2

    invoke-static {v0, v1, v2, v3}, La/b/a/c;->a(JJ)I

    move-result v0

    goto :goto_0
.end method

.method public abstract a()J
.end method

.method public abstract b()I
.end method

.method public synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, La/b/a/d;

    invoke-virtual {p0, p1}, La/b/a/d;->a(La/b/a/d;)I

    move-result v0

    return v0
.end method
