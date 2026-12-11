.class public abstract La/b/d/aq;
.super Ljava/lang/Object;
.source "Tracer.java"


# static fields
.field private static final a:La/b/d/as;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, La/b/d/as;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, La/b/d/as;-><init>(La/b/d/ar;)V

    sput-object v0, La/b/d/aq;->a:La/b/d/as;

    return-void
.end method

.method protected constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static a()La/b/d/aq;
    .locals 1

    sget-object v0, La/b/d/aq;->a:La/b/d/as;

    return-object v0
.end method


# virtual methods
.method public final a(La/b/d/ab;)La/b/a/b;
    .locals 2
    .annotation build Lcom/google/errorprone/annotations/MustBeClosed;
    .end annotation

    const-string v0, "span"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/ab;

    const/4 v1, 0x0

    invoke-static {v0, v1}, La/b/d/q;->a(La/b/d/ab;Z)La/b/a/b;

    move-result-object v0

    return-object v0
.end method

.method public final a(Ljava/lang/String;)La/b/d/ad;
    .locals 1

    invoke-static {}, La/b/d/q;->a()La/b/d/ab;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, La/b/d/aq;->a(Ljava/lang/String;La/b/d/ab;)La/b/d/ad;

    move-result-object v0

    return-object v0
.end method

.method public abstract a(Ljava/lang/String;La/b/d/ab;)La/b/d/ad;
.end method
