.class final La/b/d/o;
.super Ljava/lang/Object;
.source "BigendianEncoding.java"


# static fields
.field private static final a:[C

.field private static final b:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, La/b/d/o;->a()[C

    move-result-object v0

    sput-object v0, La/b/d/o;->a:[C

    invoke-static {}, La/b/d/o;->b()[B

    move-result-object v0

    sput-object v0, La/b/d/o;->b:[B

    return-void
.end method

.method private static a(B[CI)V
    .locals 3

    and-int/lit16 v0, p0, 0xff

    sget-object v1, La/b/d/o;->a:[C

    aget-char v1, v1, v0

    aput-char v1, p1, p2

    add-int/lit8 v1, p2, 0x1

    sget-object v2, La/b/d/o;->a:[C

    or-int/lit16 v0, v0, 0x100

    aget-char v0, v2, v0

    aput-char v0, p1, v1

    return-void
.end method

.method static a(J[BI)V
    .locals 6

    const-wide/16 v4, 0xff

    array-length v0, p2

    add-int/lit8 v1, p3, 0x8

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    :goto_0
    const-string v1, "array too small"

    invoke-static {v0, v1}, La/b/c/b;->a(ZLjava/lang/Object;)V

    add-int/lit8 v0, p3, 0x7

    and-long v2, p0, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x6

    const/16 v1, 0x8

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x5

    const/16 v1, 0x10

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x4

    const/16 v1, 0x18

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x3

    const/16 v1, 0x20

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x2

    const/16 v1, 0x28

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    add-int/lit8 v0, p3, 0x1

    const/16 v1, 0x30

    shr-long v2, p0, v1

    and-long/2addr v2, v4

    long-to-int v1, v2

    int-to-byte v1, v1

    aput-byte v1, p2, v0

    const/16 v0, 0x38

    shr-long v0, p0, v0

    and-long/2addr v0, v4

    long-to-int v0, v0

    int-to-byte v0, v0

    aput-byte v0, p2, p3

    return-void

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method static a(J[CI)V
    .locals 4

    const-wide/16 v2, 0xff

    const/16 v0, 0x38

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    invoke-static {v0, p2, p3}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x30

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0x2

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x28

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0x4

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x20

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0x6

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x18

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0x8

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x10

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0xa

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    const/16 v0, 0x8

    shr-long v0, p0, v0

    and-long/2addr v0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0xc

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    and-long v0, p0, v2

    long-to-int v0, v0

    int-to-byte v0, v0

    add-int/lit8 v1, p3, 0xe

    invoke-static {v0, p2, v1}, La/b/d/o;->a(B[CI)V

    return-void
.end method

.method private static a()[C
    .locals 5

    const/16 v0, 0x200

    new-array v1, v0, [C

    const/4 v0, 0x0

    :goto_0
    const/16 v2, 0x100

    if-ge v0, v2, :cond_0

    const-string v2, "0123456789abcdef"

    ushr-int/lit8 v3, v0, 0x4

    invoke-virtual {v2, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    aput-char v2, v1, v0

    or-int/lit16 v2, v0, 0x100

    const-string v3, "0123456789abcdef"

    and-int/lit8 v4, v0, 0xf

    invoke-virtual {v3, v4}, Ljava/lang/String;->charAt(I)C

    move-result v3

    aput-char v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method private static b()[B
    .locals 4

    const/16 v0, 0x80

    new-array v1, v0, [B

    const/4 v0, -0x1

    invoke-static {v1, v0}, Ljava/util/Arrays;->fill([BB)V

    const/4 v0, 0x0

    :goto_0
    const-string v2, "0123456789abcdef"

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v0, v2, :cond_0

    const-string v2, "0123456789abcdef"

    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v2

    int-to-byte v3, v0

    aput-byte v3, v1, v2

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method
