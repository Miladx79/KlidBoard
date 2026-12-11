.class public abstract La/b/d/a/h;
.super Ljava/lang/Object;
.source "SampledSpanStore.java"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Ljava/util/Map;Ljava/util/Map;)La/b/d/a/h;
    .locals 4

    new-instance v1, La/b/d/a/a;

    new-instance v2, Ljava/util/HashMap;

    const-string v0, "numbersOfLatencySampledSpans"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-direct {v2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v2

    new-instance v3, Ljava/util/HashMap;

    const-string v0, "numbersOfErrorSampledSpans"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-direct {v3, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    invoke-direct {v1, v2, v0}, La/b/d/a/a;-><init>(Ljava/util/Map;Ljava/util/Map;)V

    return-object v1
.end method


# virtual methods
.method public abstract a()Ljava/util/Map;
.end method

.method public abstract b()Ljava/util/Map;
.end method
