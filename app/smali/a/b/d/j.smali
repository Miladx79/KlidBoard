.class final La/b/d/j;
.super La/b/d/y;
.source "AutoValue_NetworkEvent.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# instance fields
.field private final a:La/b/a/d;

.field private final b:La/b/d/aa;

.field private final c:J

.field private final d:J

.field private final e:J


# direct methods
.method private constructor <init>(La/b/a/d;La/b/d/aa;JJJ)V
    .locals 1

    invoke-direct {p0}, La/b/d/y;-><init>()V

    iput-object p1, p0, La/b/d/j;->a:La/b/a/d;

    iput-object p2, p0, La/b/d/j;->b:La/b/d/aa;

    iput-wide p3, p0, La/b/d/j;->c:J

    iput-wide p5, p0, La/b/d/j;->d:J

    iput-wide p7, p0, La/b/d/j;->e:J

    return-void
.end method

.method synthetic constructor <init>(La/b/a/d;La/b/d/aa;JJJLa/b/d/k;)V
    .locals 1

    invoke-direct/range {p0 .. p8}, La/b/d/j;-><init>(La/b/a/d;La/b/d/aa;JJJ)V

    return-void
.end method


# virtual methods
.method public a()La/b/a/d;
    .locals 1

    iget-object v0, p0, La/b/d/j;->a:La/b/a/d;

    return-object v0
.end method

.method public b()La/b/d/aa;
    .locals 1

    iget-object v0, p0, La/b/d/j;->b:La/b/d/aa;

    return-object v0
.end method

.method public c()J
    .locals 2

    iget-wide v0, p0, La/b/d/j;->c:J

    return-wide v0
.end method

.method public d()J
    .locals 2

    iget-wide v0, p0, La/b/d/j;->d:J

    return-wide v0
.end method

.method public e()J
    .locals 2

    iget-wide v0, p0, La/b/d/j;->e:J

    return-wide v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 6

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p1, p0, :cond_1

    :cond_0
    :goto_0
    return v0

    :cond_1
    instance-of v2, p1, La/b/d/y;

    if-eqz v2, :cond_4

    check-cast p1, La/b/d/y;

    iget-object v2, p0, La/b/d/j;->a:La/b/a/d;

    if-nez v2, :cond_3

    invoke-virtual {p1}, La/b/d/y;->a()La/b/a/d;

    move-result-object v2

    if-nez v2, :cond_2

    :goto_1
    iget-object v2, p0, La/b/d/j;->b:La/b/d/aa;

    invoke-virtual {p1}, La/b/d/y;->b()La/b/d/aa;

    move-result-object v3

    invoke-virtual {v2, v3}, La/b/d/aa;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-wide v2, p0, La/b/d/j;->c:J

    invoke-virtual {p1}, La/b/d/y;->c()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    iget-wide v2, p0, La/b/d/j;->d:J

    invoke-virtual {p1}, La/b/d/y;->d()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    iget-wide v2, p0, La/b/d/j;->e:J

    invoke-virtual {p1}, La/b/d/y;->e()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-eqz v2, :cond_0

    :cond_2
    move v0, v1

    goto :goto_0

    :cond_3
    iget-object v2, p0, La/b/d/j;->a:La/b/a/d;

    invoke-virtual {p1}, La/b/d/y;->a()La/b/a/d;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_4
    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 8

    const/16 v7, 0x20

    const v6, 0xf4243

    iget-object v0, p0, La/b/d/j;->a:La/b/a/d;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    xor-int/2addr v0, v6

    mul-int/2addr v0, v6

    iget-object v1, p0, La/b/d/j;->b:La/b/d/aa;

    invoke-virtual {v1}, La/b/d/aa;->hashCode()I

    move-result v1

    xor-int/2addr v0, v1

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/j;->c:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/j;->c:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/j;->d:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/j;->d:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/j;->e:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/j;->e:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    return v0

    :cond_0
    iget-object v0, p0, La/b/d/j;->a:La/b/a/d;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    goto :goto_0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "NetworkEvent{kernelTimestamp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/j;->a:La/b/a/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", type="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/j;->b:La/b/d/aa;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", messageId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/j;->c:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", uncompressedMessageSize="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/j;->d:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", compressedMessageSize="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/j;->e:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
