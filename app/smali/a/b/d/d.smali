.class final La/b/d/d;
.super La/b/d/t;
.source "AutoValue_EndSpanOptions.java"


# instance fields
.field private final b:Z

.field private final c:La/b/d/ah;


# direct methods
.method private constructor <init>(ZLa/b/d/ah;)V
    .locals 0

    invoke-direct {p0}, La/b/d/t;-><init>()V

    iput-boolean p1, p0, La/b/d/d;->b:Z

    iput-object p2, p0, La/b/d/d;->c:La/b/d/ah;

    return-void
.end method

.method synthetic constructor <init>(ZLa/b/d/ah;La/b/d/e;)V
    .locals 0

    invoke-direct {p0, p1, p2}, La/b/d/d;-><init>(ZLa/b/d/ah;)V

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-boolean v0, p0, La/b/d/d;->b:Z

    return v0
.end method

.method public b()La/b/d/ah;
    .locals 1

    iget-object v0, p0, La/b/d/d;->c:La/b/d/ah;

    return-object v0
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
    instance-of v2, p1, La/b/d/t;

    if-eqz v2, :cond_4

    check-cast p1, La/b/d/t;

    iget-boolean v2, p0, La/b/d/d;->b:Z

    invoke-virtual {p1}, La/b/d/t;->a()Z

    move-result v3

    if-ne v2, v3, :cond_2

    iget-object v2, p0, La/b/d/d;->c:La/b/d/ah;

    if-nez v2, :cond_3

    invoke-virtual {p1}, La/b/d/t;->b()La/b/d/ah;

    move-result-object v2

    if-eqz v2, :cond_0

    :cond_2
    move v0, v1

    goto :goto_0

    :cond_3
    iget-object v2, p0, La/b/d/d;->c:La/b/d/ah;

    invoke-virtual {p1}, La/b/d/t;->b()La/b/d/ah;

    move-result-object v3

    invoke-virtual {v2, v3}, La/b/d/ah;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_4
    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 2

    const v1, 0xf4243

    iget-boolean v0, p0, La/b/d/d;->b:Z

    if-eqz v0, :cond_0

    const/16 v0, 0x4cf

    :goto_0
    xor-int/2addr v0, v1

    mul-int/2addr v1, v0

    iget-object v0, p0, La/b/d/d;->c:La/b/d/ah;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    :goto_1
    xor-int/2addr v0, v1

    return v0

    :cond_0
    const/16 v0, 0x4d5

    goto :goto_0

    :cond_1
    iget-object v0, p0, La/b/d/d;->c:La/b/d/ah;

    invoke-virtual {v0}, La/b/d/ah;->hashCode()I

    move-result v0

    goto :goto_1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "EndSpanOptions{sampleToLocalSpanStore="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-boolean v1, p0, La/b/d/d;->b:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", status="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/d;->c:La/b/d/ah;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
