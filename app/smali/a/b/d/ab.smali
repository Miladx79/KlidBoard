.class public abstract La/b/d/ab;
.super Ljava/lang/Object;
.source "Span.java"


# static fields
.field private static final a:Ljava/util/Map;

.field private static final d:Ljava/util/Set;


# instance fields
.field private final b:La/b/d/af;

.field private final c:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v0

    sput-object v0, La/b/d/ab;->a:Ljava/util/Map;

    const-class v0, La/b/d/ac;

    invoke-static {v0}, Ljava/util/EnumSet;->noneOf(Ljava/lang/Class;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, La/b/d/ab;->d:Ljava/util/Set;

    return-void
.end method

.method protected constructor <init>(La/b/d/af;Ljava/util/EnumSet;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "context"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/af;

    iput-object v0, p0, La/b/d/ab;->b:La/b/d/af;

    if-nez p2, :cond_1

    sget-object v0, La/b/d/ab;->d:Ljava/util/Set;

    :goto_0
    iput-object v0, p0, La/b/d/ab;->c:Ljava/util/Set;

    invoke-virtual {p1}, La/b/d/af;->c()La/b/d/an;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/an;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, La/b/d/ab;->c:Ljava/util/Set;

    sget-object v1, La/b/d/ac;->a:La/b/d/ac;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_0
    const/4 v0, 0x1

    :goto_1
    const-string v1, "Span is sampled, but does not have RECORD_EVENTS set."

    invoke-static {v0, v1}, La/b/c/b;->a(ZLjava/lang/Object;)V

    return-void

    :cond_1
    invoke-static {p2}, Ljava/util/EnumSet;->copyOf(Ljava/util/EnumSet;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    goto :goto_1
.end method


# virtual methods
.method public final a()V
    .locals 1

    sget-object v0, La/b/d/t;->a:La/b/d/t;

    invoke-virtual {p0, v0}, La/b/d/ab;->a(La/b/d/t;)V

    return-void
.end method

.method public abstract a(La/b/d/t;)V
.end method

.method public a(La/b/d/v;)V
    .locals 1

    const-string v0, "messageEvent"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1}, La/b/d/b/a;->b(La/b/d/n;)La/b/d/y;

    move-result-object v0

    invoke-virtual {p0, v0}, La/b/d/ab;->a(La/b/d/y;)V

    return-void
.end method

.method public a(La/b/d/y;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-static {p1}, La/b/d/b/a;->a(La/b/d/n;)La/b/d/v;

    move-result-object v0

    invoke-virtual {p0, v0}, La/b/d/ab;->a(La/b/d/v;)V

    return-void
.end method

.method public final a(Ljava/lang/String;)V
    .locals 1

    const-string v0, "description"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, La/b/d/ab;->a:Ljava/util/Map;

    invoke-virtual {p0, p1, v0}, La/b/d/ab;->a(Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;La/b/d/a;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "value"

    invoke-static {p2, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1, p2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0, v0}, La/b/d/ab;->a(Ljava/util/Map;)V

    return-void
.end method

.method public abstract a(Ljava/lang/String;Ljava/util/Map;)V
.end method

.method public a(Ljava/util/Map;)V
    .locals 1

    const-string v0, "attributes"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0, p1}, La/b/d/ab;->b(Ljava/util/Map;)V

    return-void
.end method

.method public final b()La/b/d/af;
    .locals 1

    iget-object v0, p0, La/b/d/ab;->b:La/b/d/af;

    return-object v0
.end method

.method public b(Ljava/util/Map;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0, p1}, La/b/d/ab;->a(Ljava/util/Map;)V

    return-void
.end method
