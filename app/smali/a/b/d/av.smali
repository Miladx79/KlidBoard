.class public final La/b/d/av;
.super Ljava/lang/Object;
.source "Tracestate.java"


# static fields
.field private static final c:La/b/d/at;


# instance fields
.field private final a:La/b/d/at;

.field private b:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, La/b/d/at;->a(Ljava/util/List;)La/b/d/at;

    move-result-object v0

    sput-object v0, La/b/d/av;->c:La/b/d/at;

    return-void
.end method

.method private constructor <init>(La/b/d/at;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "parent"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, La/b/d/av;->a:La/b/d/at;

    const/4 v0, 0x0

    iput-object v0, p0, La/b/d/av;->b:Ljava/util/ArrayList;

    return-void
.end method

.method synthetic constructor <init>(La/b/d/at;La/b/d/au;)V
    .locals 0

    invoke-direct {p0, p1}, La/b/d/av;-><init>(La/b/d/at;)V

    return-void
.end method

.method static synthetic b()La/b/d/at;
    .locals 1

    sget-object v0, La/b/d/av;->c:La/b/d/at;

    return-object v0
.end method


# virtual methods
.method public a()La/b/d/at;
    .locals 1

    iget-object v0, p0, La/b/d/av;->b:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    iget-object v0, p0, La/b/d/av;->a:La/b/d/at;

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, La/b/d/av;->b:Ljava/util/ArrayList;

    invoke-static {v0}, La/b/d/at;->a(Ljava/util/List;)La/b/d/at;

    move-result-object v0

    goto :goto_0
.end method
