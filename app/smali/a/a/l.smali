.class final La/a/l;
.super Ljava/lang/Object;
.source "PersistentHashArrayMappedTrie.java"

# interfaces
.implements La/a/m;


# instance fields
.field private final a:Ljava/lang/Object;

.field private final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La/a/l;->a:Ljava/lang/Object;

    iput-object p2, p0, La/a/l;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public a(Ljava/lang/Object;Ljava/lang/Object;II)La/a/m;
    .locals 3

    iget-object v0, p0, La/a/l;->a:Ljava/lang/Object;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    if-eq v0, p3, :cond_0

    new-instance v1, La/a/l;

    invoke-direct {v1, p1, p2}, La/a/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1, p3, p0, v0, p4}, La/a/k;->a(La/a/m;ILa/a/m;II)La/a/m;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, La/a/l;->a:Ljava/lang/Object;

    if-ne v0, p1, :cond_1

    new-instance v0, La/a/l;

    invoke-direct {v0, p1, p2}, La/a/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance v0, La/a/j;

    iget-object v1, p0, La/a/l;->a:Ljava/lang/Object;

    iget-object v2, p0, La/a/l;->b:Ljava/lang/Object;

    invoke-direct {v0, v1, v2, p1, p2}, La/a/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0
.end method

.method public a(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, La/a/l;->a:Ljava/lang/Object;

    if-ne v0, p1, :cond_0

    iget-object v0, p0, La/a/l;->b:Ljava/lang/Object;

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    const-string v0, "Leaf(key=%s value=%s)"

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    iget-object v3, p0, La/a/l;->a:Ljava/lang/Object;

    aput-object v3, v1, v2

    const/4 v2, 0x1

    iget-object v3, p0, La/a/l;->b:Ljava/lang/Object;

    aput-object v3, v1, v2

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
