.class public final Lcom/google/b/c/b;
.super Ljava/lang/Object;
.source "UnsignedLongs.java"


# direct methods
.method public static a(JJ)I
    .locals 4

    invoke-static {p0, p1}, Lcom/google/b/c/b;->b(J)J

    move-result-wide v0

    invoke-static {p2, p3}, Lcom/google/b/c/b;->b(J)J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Lcom/google/b/c/a;->a(JJ)I

    move-result v0

    return v0
.end method

.method public static a(J)Ljava/lang/String;
    .locals 2

    const/16 v0, 0xa

    invoke-static {p0, p1, v0}, Lcom/google/b/c/b;->a(JI)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static a(JI)Ljava/lang/String;
    .locals 10

    const/4 v1, 0x1

    const-wide/16 v8, 0x0

    const/4 v0, 0x2

    if-lt p2, v0, :cond_0

    const/16 v0, 0x24

    if-gt p2, v0, :cond_0

    move v0, v1

    :goto_0
    const-string v2, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX"

    invoke-static {v0, v2, p2}, Lcom/google/b/a/d;->a(ZLjava/lang/String;I)V

    cmp-long v0, p0, v8

    if-nez v0, :cond_1

    const-string v0, "0"

    :goto_1
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    cmp-long v0, p0, v8

    if-lez v0, :cond_2

    invoke-static {p0, p1, p2}, Ljava/lang/Long;->toString(JI)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_2
    const/16 v0, 0x40

    new-array v4, v0, [C

    array-length v0, v4

    add-int/lit8 v2, p2, -0x1

    and-int/2addr v2, p2

    if-nez v2, :cond_5

    invoke-static {p2}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    move-result v1

    add-int/lit8 v2, p2, -0x1

    :cond_3
    add-int/lit8 v0, v0, -0x1

    long-to-int v3, p0

    and-int/2addr v3, v2

    invoke-static {v3, p2}, Ljava/lang/Character;->forDigit(II)C

    move-result v3

    aput-char v3, v4, v0

    ushr-long/2addr p0, v1

    cmp-long v3, p0, v8

    if-nez v3, :cond_3

    :cond_4
    new-instance v1, Ljava/lang/String;

    array-length v2, v4

    sub-int/2addr v2, v0

    invoke-direct {v1, v4, v0, v2}, Ljava/lang/String;-><init>([CII)V

    move-object v0, v1

    goto :goto_1

    :cond_5
    and-int/lit8 v2, p2, 0x1

    if-nez v2, :cond_6

    ushr-long v2, p0, v1

    ushr-int/lit8 v1, p2, 0x1

    int-to-long v6, v1

    div-long/2addr v2, v6

    :goto_2
    int-to-long v6, p2

    mul-long/2addr v6, v2

    sub-long v6, p0, v6

    add-int/lit8 v0, v0, -0x1

    long-to-int v1, v6

    invoke-static {v1, p2}, Ljava/lang/Character;->forDigit(II)C

    move-result v1

    aput-char v1, v4, v0

    :goto_3
    cmp-long v1, v2, v8

    if-lez v1, :cond_4

    add-int/lit8 v0, v0, -0x1

    int-to-long v6, p2

    rem-long v6, v2, v6

    long-to-int v1, v6

    invoke-static {v1, p2}, Ljava/lang/Character;->forDigit(II)C

    move-result v1

    aput-char v1, v4, v0

    int-to-long v6, p2

    div-long/2addr v2, v6

    goto :goto_3

    :cond_6
    int-to-long v2, p2

    invoke-static {p0, p1, v2, v3}, Lcom/google/b/c/b;->b(JJ)J

    move-result-wide v2

    goto :goto_2
.end method

.method private static b(J)J
    .locals 2

    const-wide/high16 v0, -0x8000000000000000L

    xor-long/2addr v0, p0

    return-wide v0
.end method

.method public static b(JJ)J
    .locals 6

    const-wide/16 v2, 0x0

    const/4 v0, 0x1

    cmp-long v1, p2, v2

    if-gez v1, :cond_1

    invoke-static {p0, p1, p2, p3}, Lcom/google/b/c/b;->a(JJ)I

    move-result v0

    if-gez v0, :cond_0

    move-wide v0, v2

    :goto_0
    return-wide v0

    :cond_0
    const-wide/16 v0, 0x1

    goto :goto_0

    :cond_1
    cmp-long v1, p0, v2

    if-ltz v1, :cond_2

    div-long v0, p0, p2

    goto :goto_0

    :cond_2
    ushr-long v2, p0, v0

    div-long/2addr v2, p2

    shl-long/2addr v2, v0

    mul-long v4, v2, p2

    sub-long v4, p0, v4

    invoke-static {v4, v5, p2, p3}, Lcom/google/b/c/b;->a(JJ)I

    move-result v1

    if-ltz v1, :cond_3

    :goto_1
    int-to-long v0, v0

    add-long/2addr v0, v2

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    goto :goto_1
.end method
