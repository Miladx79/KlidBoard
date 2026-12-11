.class public final La/b/d/an;
.super Ljava/lang/Object;
.source "TraceOptions.java"


# static fields
.field public static final a:La/b/d/an;


# instance fields
.field private final b:B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, La/b/d/an;->a(B)La/b/d/an;

    move-result-object v0

    sput-object v0, La/b/d/an;->a:La/b/d/an;

    return-void
.end method

.method private constructor <init>(B)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-byte p1, p0, La/b/d/an;->b:B

    return-void
.end method

.method public static a(B)La/b/d/an;
    .locals 1

    new-instance v0, La/b/d/an;

    invoke-direct {v0, p0}, La/b/d/an;-><init>(B)V

    return-object v0
.end method

.method public static a()La/b/d/ap;
    .locals 3

    new-instance v0, La/b/d/ap;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, La/b/d/ap;-><init>(BLa/b/d/ao;)V

    return-object v0
.end method

.method private a(I)Z
    .locals 1

    iget-byte v0, p0, La/b/d/an;->b:B

    and-int/2addr v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method


# virtual methods
.method public b()Z
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, La/b/d/an;->a(I)Z

    move-result v0

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p1, p0, :cond_1

    :cond_0
    :goto_0
    return v0

    :cond_1
    instance-of v2, p1, La/b/d/an;

    if-nez v2, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    check-cast p1, La/b/d/an;

    iget-byte v2, p0, La/b/d/an;->b:B

    iget-byte v3, p1, La/b/d/an;->b:B

    if-eq v2, v3, :cond_0

    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    iget-byte v2, p0, La/b/d/an;->b:B

    aput-byte v2, v0, v1

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "TraceOptions{sampled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/an;->b()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
