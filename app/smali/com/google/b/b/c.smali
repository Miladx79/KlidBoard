.class public abstract Lcom/google/b/b/c;
.super Lcom/google/b/b/b;
.source "ImmutableList.java"

# interfaces
.implements Ljava/util/List;
.implements Ljava/util/RandomAccess;


# static fields
.field private static final a:Lcom/google/b/b/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/google/b/b/d;

    sget-object v1, Lcom/google/b/b/j;->a:Lcom/google/b/b/c;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/google/b/b/d;-><init>(Lcom/google/b/b/c;I)V

    sput-object v0, Lcom/google/b/b/c;->a:Lcom/google/b/b/l;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/google/b/b/b;-><init>()V

    return-void
.end method

.method public static a(Ljava/lang/Object;)Lcom/google/b/b/c;
    .locals 2

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p0, v0, v1

    invoke-static {v0}, Lcom/google/b/b/c;->b([Ljava/lang/Object;)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method

.method static a([Ljava/lang/Object;)Lcom/google/b/b/c;
    .locals 1

    array-length v0, p0

    invoke-static {p0, v0}, Lcom/google/b/b/c;->b([Ljava/lang/Object;I)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method

.method public static b()Lcom/google/b/b/c;
    .locals 1

    sget-object v0, Lcom/google/b/b/j;->a:Lcom/google/b/b/c;

    return-object v0
.end method

.method private static varargs b([Ljava/lang/Object;)Lcom/google/b/b/c;
    .locals 1

    invoke-static {p0}, Lcom/google/b/b/h;->a([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lcom/google/b/b/c;->a([Ljava/lang/Object;)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method

.method static b([Ljava/lang/Object;I)Lcom/google/b/b/c;
    .locals 1

    if-nez p1, :cond_0

    invoke-static {}, Lcom/google/b/b/c;->b()Lcom/google/b/b/c;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    new-instance v0, Lcom/google/b/b/j;

    invoke-direct {v0, p0, p1}, Lcom/google/b/b/j;-><init>([Ljava/lang/Object;I)V

    goto :goto_0
.end method


# virtual methods
.method a([Ljava/lang/Object;I)I
    .locals 4

    invoke-virtual {p0}, Lcom/google/b/b/c;->size()I

    move-result v1

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v1, :cond_0

    add-int v2, p2, v0

    invoke-virtual {p0, v0}, Lcom/google/b/b/c;->get(I)Ljava/lang/Object;

    move-result-object v3

    aput-object v3, p1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    add-int v0, p2, v1

    return v0
.end method

.method public a(II)Lcom/google/b/b/c;
    .locals 2

    invoke-virtual {p0}, Lcom/google/b/b/c;->size()I

    move-result v0

    invoke-static {p1, p2, v0}, Lcom/google/b/a/d;->a(III)V

    sub-int v0, p2, p1

    invoke-virtual {p0}, Lcom/google/b/b/c;->size()I

    move-result v1

    if-ne v0, v1, :cond_0

    :goto_0
    return-object p0

    :cond_0
    if-nez v0, :cond_1

    invoke-static {}, Lcom/google/b/b/c;->b()Lcom/google/b/b/c;

    move-result-object p0

    goto :goto_0

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/google/b/b/c;->b(II)Lcom/google/b/b/c;

    move-result-object p0

    goto :goto_0
.end method

.method public a()Lcom/google/b/b/k;
    .locals 1

    invoke-virtual {p0}, Lcom/google/b/b/c;->c()Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public a(I)Lcom/google/b/b/l;
    .locals 1

    invoke-virtual {p0}, Lcom/google/b/b/c;->size()I

    move-result v0

    invoke-static {p1, v0}, Lcom/google/b/a/d;->b(II)I

    invoke-virtual {p0}, Lcom/google/b/b/c;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/google/b/b/c;->a:Lcom/google/b/b/l;

    :goto_0
    return-object v0

    :cond_0
    new-instance v0, Lcom/google/b/b/d;

    invoke-direct {v0, p0, p1}, Lcom/google/b/b/d;-><init>(Lcom/google/b/b/c;I)V

    goto :goto_0
.end method

.method public final add(ILjava/lang/Object;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public final addAll(ILjava/util/Collection;)Z
    .locals 1
    .annotation build Lcom/google/errorprone/annotations/CanIgnoreReturnValue;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method b(II)Lcom/google/b/b/c;
    .locals 2

    new-instance v0, Lcom/google/b/b/e;

    sub-int v1, p2, p1

    invoke-direct {v0, p0, p1, v1}, Lcom/google/b/b/e;-><init>(Lcom/google/b/b/c;II)V

    return-object v0
.end method

.method public c()Lcom/google/b/b/l;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/b/b/c;->a(I)Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public contains(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    invoke-virtual {p0, p1}, Lcom/google/b/b/c;->indexOf(Ljava/lang/Object;)I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    invoke-static {p0, p1}, Lcom/google/b/b/g;->a(Ljava/util/List;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public hashCode()I
    .locals 4

    const/4 v1, 0x1

    invoke-virtual {p0}, Lcom/google/b/b/c;->size()I

    move-result v2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v2, :cond_0

    mul-int/lit8 v1, v1, 0x1f

    invoke-virtual {p0, v0}, Lcom/google/b/b/c;->get(I)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v3

    add-int/2addr v1, v3

    xor-int/lit8 v1, v1, -0x1

    xor-int/lit8 v1, v1, -0x1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return v1
.end method

.method public indexOf(Ljava/lang/Object;)I
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    if-nez p1, :cond_0

    const/4 v0, -0x1

    :goto_0
    return v0

    :cond_0
    invoke-static {p0, p1}, Lcom/google/b/b/g;->b(Ljava/util/List;Ljava/lang/Object;)I

    move-result v0

    goto :goto_0
.end method

.method public synthetic iterator()Ljava/util/Iterator;
    .locals 1

    invoke-virtual {p0}, Lcom/google/b/b/c;->a()Lcom/google/b/b/k;

    move-result-object v0

    return-object v0
.end method

.method public lastIndexOf(Ljava/lang/Object;)I
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation runtime Lorg/checkerframework/checker/nullness/compatqual/NullableDecl;
        .end annotation
    .end param

    if-nez p1, :cond_0

    const/4 v0, -0x1

    :goto_0
    return v0

    :cond_0
    invoke-static {p0, p1}, Lcom/google/b/b/g;->c(Ljava/util/List;Ljava/lang/Object;)I

    move-result v0

    goto :goto_0
.end method

.method public synthetic listIterator()Ljava/util/ListIterator;
    .locals 1

    invoke-virtual {p0}, Lcom/google/b/b/c;->c()Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 1

    invoke-virtual {p0, p1}, Lcom/google/b/b/c;->a(I)Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public final remove(I)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/google/errorprone/annotations/CanIgnoreReturnValue;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public final set(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/google/errorprone/annotations/CanIgnoreReturnValue;
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public synthetic subList(II)Ljava/util/List;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lcom/google/b/b/c;->a(II)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method
