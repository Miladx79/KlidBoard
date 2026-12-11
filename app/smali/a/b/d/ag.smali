.class public final La/b/d/ag;
.super Ljava/lang/Object;
.source "SpanId.java"

# interfaces
.implements Ljava/lang/Comparable;


# static fields
.field public static final a:La/b/d/ag;


# instance fields
.field private final b:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, La/b/d/ag;

    const-wide/16 v2, 0x0

    invoke-direct {v0, v2, v3}, La/b/d/ag;-><init>(J)V

    sput-object v0, La/b/d/ag;->a:La/b/d/ag;

    return-void
.end method

.method private constructor <init>(J)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, La/b/d/ag;->b:J

    return-void
.end method


# virtual methods
.method public a(La/b/d/ag;)I
    .locals 4

    iget-wide v0, p0, La/b/d/ag;->b:J

    iget-wide v2, p1, La/b/d/ag;->b:J

    cmp-long v0, v0, v2

    if-gez v0, :cond_0

    const/4 v0, -0x1

    :goto_0
    return v0

    :cond_0
    iget-wide v0, p0, La/b/d/ag;->b:J

    iget-wide v2, p1, La/b/d/ag;->b:J

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public a([CI)V
    .locals 2

    iget-wide v0, p0, La/b/d/ag;->b:J

    invoke-static {v0, v1, p1, p2}, La/b/d/o;->a(J[CI)V

    return-void
.end method

.method public a()[B
    .locals 4

    const/16 v0, 0x8

    new-array v0, v0, [B

    iget-wide v2, p0, La/b/d/ag;->b:J

    const/4 v1, 0x0

    invoke-static {v2, v3, v0, v1}, La/b/d/o;->a(J[BI)V

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 2

    const/16 v0, 0x10

    new-array v0, v0, [C

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, La/b/d/ag;->a([CI)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v0}, Ljava/lang/String;-><init>([C)V

    return-object v1
.end method

.method public synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, La/b/d/ag;

    invoke-virtual {p0, p1}, La/b/d/ag;->a(La/b/d/ag;)I

    move-result v0

    return v0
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
    instance-of v2, p1, La/b/d/ag;

    if-nez v2, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    check-cast p1, La/b/d/ag;

    iget-wide v2, p0, La/b/d/ag;->b:J

    iget-wide v4, p1, La/b/d/ag;->b:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_0

    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 5

    iget-wide v0, p0, La/b/d/ag;->b:J

    iget-wide v2, p0, La/b/d/ag;->b:J

    const/16 v4, 0x20

    ushr-long/2addr v2, v4

    xor-long/2addr v0, v2

    long-to-int v0, v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SpanId{spanId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/ag;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
