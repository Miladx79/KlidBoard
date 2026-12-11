.class public abstract La/b/d/t;
.super Ljava/lang/Object;
.source "EndSpanOptions.java"


# static fields
.field public static final a:La/b/d/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, La/b/d/t;->c()La/b/d/u;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/u;->a()La/b/d/t;

    move-result-object v0

    sput-object v0, La/b/d/t;->a:La/b/d/t;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static c()La/b/d/u;
    .locals 2

    new-instance v0, La/b/d/f;

    invoke-direct {v0}, La/b/d/f;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, La/b/d/f;->a(Z)La/b/d/u;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public abstract a()Z
.end method

.method public abstract b()La/b/d/ah;
.end method
