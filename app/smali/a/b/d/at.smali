.class public abstract La/b/d/at;
.super Ljava/lang/Object;
.source "Tracestate.java"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Ljava/util/List;)La/b/d/at;
    .locals 1

    invoke-static {p0}, La/b/d/at;->b(Ljava/util/List;)La/b/d/at;

    move-result-object v0

    return-object v0
.end method

.method private static b(Ljava/util/List;)La/b/d/at;
    .locals 2

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0x20

    if-gt v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    const-string v1, "Invalid size"

    invoke-static {v0, v1}, La/b/c/b;->b(ZLjava/lang/Object;)V

    new-instance v0, La/b/d/m;

    invoke-static {p0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, La/b/d/m;-><init>(Ljava/util/List;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static b()La/b/d/av;
    .locals 3

    new-instance v0, La/b/d/av;

    invoke-static {}, La/b/d/av;->b()La/b/d/at;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, La/b/d/av;-><init>(La/b/d/at;La/b/d/au;)V

    return-object v0
.end method


# virtual methods
.method public abstract a()Ljava/util/List;
.end method
