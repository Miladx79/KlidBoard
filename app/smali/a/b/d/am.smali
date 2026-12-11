.class public final La/b/d/am;
.super Ljava/lang/Object;
.source "TraceId.java"

# interfaces
.implements Ljava/lang/Comparable;


# static fields
.field public static final a:La/b/d/am;


# instance fields
.field private final b:J

.field private final c:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-wide/16 v2, 0x0

    new-instance v0, La/b/d/am;

    invoke-direct {v0, v2, v3, v2, v3}, La/b/d/am;-><init>(JJ)V

    sput-object v0, La/b/d/am;->a:La/b/d/am;

    return-void
.end method

.method private constructor <init>(JJ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, La/b/d/am;->b:J

    iput-wide p3, p0, La/b/d/am;->c:J

    return-void
.end method


# virtual methods
.method public a(La/b/d/am;)I
    .locals 6

    const/4 v1, 0x1

    const/4 v0, -0x1

    iget-wide v2, p0, La/b/d/am;->b:J

    iget-wide v4, p1, La/b/d/am;->b:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_2

    iget-wide v2, p0, La/b/d/am;->c:J

    iget-wide v4, p1, La/b/d/am;->c:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_1

    const/4 v0, 0x0

    :cond_0
    :goto_0
    return v0

    :cond_1
    iget-wide v2, p0, La/b/d/am;->c:J

    iget-wide v4, p1, La/b/d/am;->c:J

    cmp-long v2, v2, v4

    if-ltz v2, :cond_0

    move v0, v1

    goto :goto_0

    :cond_2
    iget-wide v2, p0, La/b/d/am;->b:J

    iget-wide v4, p1, La/b/d/am;->b:J

    cmp-long v2, v2, v4

    if-ltz v2, :cond_0

    move v0, v1

    goto :goto_0
.end method

.method public a()Ljava/lang/String;
    .locals 2

    const/16 v0, 0x20

    new-array v0, v0, [C

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, La/b/d/am;->a([CI)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v0}, Ljava/lang/String;-><init>([C)V

    return-object v1
.end method

.method public a([CI)V
    .locals 3

    iget-wide v0, p0, La/b/d/am;->b:J

    invoke-static {v0, v1, p1, p2}, La/b/d/o;->a(J[CI)V

    iget-wide v0, p0, La/b/d/am;->c:J

    add-int/lit8 v2, p2, 0x10

    invoke-static {v0, v1, p1, v2}, La/b/d/o;->a(J[CI)V

    return-void
.end method

.method public synthetic compareTo(Ljava/lang/Object;)I
    .locals 1

    check-cast p1, La/b/d/am;

    invoke-virtual {p0, p1}, La/b/d/am;->a(La/b/d/am;)I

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
    instance-of v2, p1, La/b/d/am;

    if-nez v2, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    check-cast p1, La/b/d/am;

    iget-wide v2, p0, La/b/d/am;->b:J

    iget-wide v4, p1, La/b/d/am;->b:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_3

    iget-wide v2, p0, La/b/d/am;->c:J

    iget-wide v4, p1, La/b/d/am;->c:J

    cmp-long v2, v2, v4

    if-eqz v2, :cond_0

    :cond_3
    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 7

    const/16 v6, 0x20

    iget-wide v0, p0, La/b/d/am;->b:J

    iget-wide v2, p0, La/b/d/am;->b:J

    ushr-long/2addr v2, v6

    xor-long/2addr v0, v2

    long-to-int v0, v0

    add-int/lit8 v0, v0, 0x1f

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v2, p0, La/b/d/am;->c:J

    iget-wide v4, p0, La/b/d/am;->c:J

    ushr-long/2addr v4, v6

    xor-long/2addr v2, v4

    long-to-int v1, v2

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "TraceId{traceId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/am;->a()Ljava/lang/String;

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
