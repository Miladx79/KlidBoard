.class final La/b/d/a/g;
.super La/b/d/a/e;
.source "SampledSpanStore.java"


# static fields
.field private static final a:La/b/d/a/h;


# instance fields
.field private final b:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v0

    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v1}, La/b/d/a/h;->a(Ljava/util/Map;Ljava/util/Map;)La/b/d/a/h;

    move-result-object v0

    sput-object v0, La/b/d/a/g;->a:La/b/d/a/h;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, La/b/d/a/e;-><init>()V

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, La/b/d/a/g;->b:Ljava/util/Set;

    return-void
.end method

.method synthetic constructor <init>(La/b/d/a/f;)V
    .locals 0

    invoke-direct {p0}, La/b/d/a/g;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/util/Collection;)V
    .locals 2

    const-string v0, "spanNames"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, La/b/d/a/g;->b:Ljava/util/Set;

    monitor-enter v1

    :try_start_0
    iget-object v0, p0, La/b/d/a/g;->b:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method
