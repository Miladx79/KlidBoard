.class final La/a/i;
.super Ljava/lang/Object;
.source "PersistentHashArrayMappedTrie.java"


# instance fields
.field private final a:La/a/m;


# direct methods
.method constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, La/a/i;-><init>(La/a/m;)V

    return-void
.end method

.method private constructor <init>(La/a/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La/a/i;->a:La/a/m;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)La/a/i;
    .locals 4

    iget-object v0, p0, La/a/i;->a:La/a/m;

    if-nez v0, :cond_0

    new-instance v0, La/a/i;

    new-instance v1, La/a/l;

    invoke-direct {v1, p1, p2}, La/a/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v0, v1}, La/a/i;-><init>(La/a/m;)V

    :goto_0
    return-object v0

    :cond_0
    new-instance v0, La/a/i;

    iget-object v1, p0, La/a/i;->a:La/a/m;

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    const/4 v3, 0x0

    invoke-interface {v1, p1, p2, v2, v3}, La/a/m;->a(Ljava/lang/Object;Ljava/lang/Object;II)La/a/m;

    move-result-object v1

    invoke-direct {v0, v1}, La/a/i;-><init>(La/a/m;)V

    goto :goto_0
.end method

.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, La/a/i;->a:La/a/m;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, La/a/i;->a:La/a/m;

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    invoke-interface {v0, p1, v1, v2}, La/a/m;->a(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0
.end method
