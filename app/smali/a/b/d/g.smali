.class final La/b/d/g;
.super La/b/d/v;
.source "AutoValue_MessageEvent.java"


# instance fields
.field private final a:La/b/d/x;

.field private final b:J

.field private final c:J

.field private final d:J


# direct methods
.method private constructor <init>(La/b/d/x;JJJ)V
    .locals 0

    invoke-direct {p0}, La/b/d/v;-><init>()V

    iput-object p1, p0, La/b/d/g;->a:La/b/d/x;

    iput-wide p2, p0, La/b/d/g;->b:J

    iput-wide p4, p0, La/b/d/g;->c:J

    iput-wide p6, p0, La/b/d/g;->d:J

    return-void
.end method

.method synthetic constructor <init>(La/b/d/x;JJJLa/b/d/h;)V
    .locals 0

    invoke-direct/range {p0 .. p7}, La/b/d/g;-><init>(La/b/d/x;JJJ)V

    return-void
.end method


# virtual methods
.method public a()La/b/d/x;
    .locals 1

    iget-object v0, p0, La/b/d/g;->a:La/b/d/x;

    return-object v0
.end method

.method public b()J
    .locals 2

    iget-wide v0, p0, La/b/d/g;->b:J

    return-wide v0
.end method

.method public c()J
    .locals 2

    iget-wide v0, p0, La/b/d/g;->c:J

    return-wide v0
.end method

.method public d()J
    .locals 2

    iget-wide v0, p0, La/b/d/g;->d:J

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
    instance-of v2, p1, La/b/d/v;

    if-eqz v2, :cond_3

    check-cast p1, La/b/d/v;

    iget-object v2, p0, La/b/d/g;->a:La/b/d/x;

    invoke-virtual {p1}, La/b/d/v;->a()La/b/d/x;

    move-result-object v3

    invoke-virtual {v2, v3}, La/b/d/x;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-wide v2, p0, La/b/d/g;->b:J

    invoke-virtual {p1}, La/b/d/v;->b()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    iget-wide v2, p0, La/b/d/g;->c:J

    invoke-virtual {p1}, La/b/d/v;->c()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    iget-wide v2, p0, La/b/d/g;->d:J

    invoke-virtual {p1}, La/b/d/v;->d()J

    move-result-wide v4

    cmp-long v2, v2, v4

    if-eqz v2, :cond_0

    :cond_2
    move v0, v1

    goto :goto_0

    :cond_3
    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 8

    const/16 v7, 0x20

    const v6, 0xf4243

    iget-object v0, p0, La/b/d/g;->a:La/b/d/x;

    invoke-virtual {v0}, La/b/d/x;->hashCode()I

    move-result v0

    xor-int/2addr v0, v6

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/g;->b:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/g;->b:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/g;->c:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/g;->c:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    mul-int/2addr v0, v6

    int-to-long v0, v0

    iget-wide v2, p0, La/b/d/g;->d:J

    ushr-long/2addr v2, v7

    iget-wide v4, p0, La/b/d/g;->d:J

    xor-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "MessageEvent{type="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/g;->a:La/b/d/x;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", messageId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/g;->b:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", uncompressedMessageSize="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/g;->c:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", compressedMessageSize="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-wide v2, p0, La/b/d/g;->d:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
