.class final La/a/k;
.super Ljava/lang/Object;
.source "PersistentHashArrayMappedTrie.java"

# interfaces
.implements La/a/m;


# static fields
.field static final synthetic c:Z


# instance fields
.field final a:I

.field final b:[La/a/m;

.field private final d:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, La/a/i;

    invoke-virtual {v0}, Ljava/lang/Class;->desiredAssertionStatus()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    sput-boolean v0, La/a/k;->c:Z

    return-void

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method private constructor <init>(I[La/a/m;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, La/a/k;->a:I

    iput-object p2, p0, La/a/k;->b:[La/a/m;

    iput p3, p0, La/a/k;->d:I

    return-void
.end method

.method private a(I)I
    .locals 2

    iget v0, p0, La/a/k;->a:I

    add-int/lit8 v1, p1, -0x1

    and-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->bitCount(I)I

    move-result v0

    return v0
.end method

.method private static a(II)I
    .locals 1

    ushr-int v0, p0, p1

    and-int/lit8 v0, v0, 0x1f

    return v0
.end method

.method static a(La/a/m;ILa/a/m;II)La/a/m;
    .locals 7

    const/4 v5, 0x1

    const/4 v4, 0x0

    sget-boolean v0, La/a/k;->c:Z

    if-nez v0, :cond_0

    if-ne p1, p3, :cond_0

    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    throw v0

    :cond_0
    invoke-static {p1, p4}, La/a/k;->b(II)I

    move-result v1

    invoke-static {p3, p4}, La/a/k;->b(II)I

    move-result v2

    if-ne v1, v2, :cond_1

    add-int/lit8 v0, p4, 0x5

    invoke-static {p0, p1, p2, p3, v0}, La/a/k;->a(La/a/m;ILa/a/m;II)La/a/m;

    move-result-object v2

    new-array v3, v5, [La/a/m;

    aput-object v2, v3, v4

    new-instance v0, La/a/k;

    invoke-interface {v2}, La/a/m;->a()I

    move-result v2

    invoke-direct {v0, v1, v3, v2}, La/a/k;-><init>(I[La/a/m;I)V

    :goto_0
    return-object v0

    :cond_1
    invoke-static {p1, p4}, La/a/k;->a(II)I

    move-result v0

    invoke-static {p3, p4}, La/a/k;->a(II)I

    move-result v3

    if-le v0, v3, :cond_2

    :goto_1
    const/4 v0, 0x2

    new-array v3, v0, [La/a/m;

    aput-object p2, v3, v4

    aput-object p0, v3, v5

    new-instance v0, La/a/k;

    or-int/2addr v1, v2

    invoke-interface {p2}, La/a/m;->a()I

    move-result v2

    invoke-interface {p0}, La/a/m;->a()I

    move-result v4

    add-int/2addr v2, v4

    invoke-direct {v0, v1, v3, v2}, La/a/k;-><init>(I[La/a/m;I)V

    goto :goto_0

    :cond_2
    move-object v6, p2

    move-object p2, p0

    move-object p0, v6

    goto :goto_1
.end method

.method private static b(II)I
    .locals 2

    invoke-static {p0, p1}, La/a/k;->a(II)I

    move-result v0

    const/4 v1, 0x1

    shl-int v0, v1, v0

    return v0
.end method


# virtual methods
.method public a()I
    .locals 1

    iget v0, p0, La/a/k;->d:I

    return v0
.end method

.method public a(Ljava/lang/Object;Ljava/lang/Object;II)La/a/m;
    .locals 6

    const/4 v4, 0x0

    invoke-static {p3, p4}, La/a/k;->b(II)I

    move-result v0

    invoke-direct {p0, v0}, La/a/k;->a(I)I

    move-result v1

    iget v2, p0, La/a/k;->a:I

    and-int/2addr v2, v0

    if-nez v2, :cond_0

    iget v2, p0, La/a/k;->a:I

    or-int/2addr v2, v0

    iget-object v0, p0, La/a/k;->b:[La/a/m;

    array-length v0, v0

    add-int/lit8 v0, v0, 0x1

    new-array v3, v0, [La/a/m;

    iget-object v0, p0, La/a/k;->b:[La/a/m;

    invoke-static {v0, v4, v3, v4, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v0, La/a/l;

    invoke-direct {v0, p1, p2}, La/a/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v0, v3, v1

    iget-object v0, p0, La/a/k;->b:[La/a/m;

    add-int/lit8 v4, v1, 0x1

    iget-object v5, p0, La/a/k;->b:[La/a/m;

    array-length v5, v5

    sub-int/2addr v5, v1

    invoke-static {v0, v1, v3, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v0, La/a/k;

    invoke-virtual {p0}, La/a/k;->a()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-direct {v0, v2, v3, v1}, La/a/k;-><init>(I[La/a/m;I)V

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, La/a/k;->b:[La/a/m;

    iget-object v2, p0, La/a/k;->b:[La/a/m;

    array-length v2, v2

    invoke-static {v0, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [La/a/m;

    iget-object v2, p0, La/a/k;->b:[La/a/m;

    aget-object v2, v2, v1

    add-int/lit8 v3, p4, 0x5

    invoke-interface {v2, p1, p2, p3, v3}, La/a/m;->a(Ljava/lang/Object;Ljava/lang/Object;II)La/a/m;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-virtual {p0}, La/a/k;->a()I

    move-result v2

    aget-object v3, v0, v1

    invoke-interface {v3}, La/a/m;->a()I

    move-result v3

    add-int/2addr v2, v3

    iget-object v3, p0, La/a/k;->b:[La/a/m;

    aget-object v1, v3, v1

    invoke-interface {v1}, La/a/m;->a()I

    move-result v1

    sub-int/2addr v2, v1

    new-instance v1, La/a/k;

    iget v3, p0, La/a/k;->a:I

    invoke-direct {v1, v3, v0, v2}, La/a/k;-><init>(I[La/a/m;I)V

    move-object v0, v1

    goto :goto_0
.end method

.method public a(Ljava/lang/Object;II)Ljava/lang/Object;
    .locals 2

    invoke-static {p2, p3}, La/a/k;->b(II)I

    move-result v0

    iget v1, p0, La/a/k;->a:I

    and-int/2addr v1, v0

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    invoke-direct {p0, v0}, La/a/k;->a(I)I

    move-result v0

    iget-object v1, p0, La/a/k;->b:[La/a/m;

    aget-object v0, v1, v0

    add-int/lit8 v1, p3, 0x5

    invoke-interface {v0, p1, p2, v1}, La/a/m;->a(Ljava/lang/Object;II)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0
.end method

.method public toString()Ljava/lang/String;
    .locals 6

    const/4 v0, 0x0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "CompressedIndex("

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "bitmap=%s "

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    iget v5, p0, La/a/k;->a:I

    invoke-static {v5}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v0

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, La/a/k;->b:[La/a/m;

    array-length v3, v2

    :goto_0
    if-ge v0, v3, :cond_0

    aget-object v4, v2, v0

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, " "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
