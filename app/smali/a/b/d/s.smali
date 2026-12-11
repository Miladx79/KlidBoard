.class final La/b/d/s;
.super Ljava/lang/Object;
.source "CurrentSpanUtils.java"

# interfaces
.implements La/b/a/b;


# instance fields
.field private final a:La/a/a;

.field private final b:La/b/d/ab;

.field private final c:Z


# direct methods
.method private constructor <init>(La/b/d/ab;Z)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La/b/d/s;->b:La/b/d/ab;

    iput-boolean p2, p0, La/b/d/s;->c:Z

    invoke-static {}, La/a/a;->b()La/a/a;

    move-result-object v0

    invoke-static {v0, p1}, La/b/d/d/a;->a(La/a/a;La/b/d/ab;)La/a/a;

    move-result-object v0

    invoke-virtual {v0}, La/a/a;->d()La/a/a;

    move-result-object v0

    iput-object v0, p0, La/b/d/s;->a:La/a/a;

    return-void
.end method

.method synthetic constructor <init>(La/b/d/ab;ZLa/b/d/r;)V
    .locals 0

    invoke-direct {p0, p1, p2}, La/b/d/s;-><init>(La/b/d/ab;Z)V

    return-void
.end method


# virtual methods
.method public close()V
    .locals 2

    invoke-static {}, La/a/a;->b()La/a/a;

    move-result-object v0

    iget-object v1, p0, La/b/d/s;->a:La/a/a;

    invoke-virtual {v0, v1}, La/a/a;->a(La/a/a;)V

    iget-boolean v0, p0, La/b/d/s;->c:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, La/b/d/s;->b:La/b/d/ab;

    invoke-virtual {v0}, La/b/d/ab;->a()V

    :cond_0
    return-void
.end method
