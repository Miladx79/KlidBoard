.class public final La/b/d/af;
.super Ljava/lang/Object;
.source "SpanContext.java"


# static fields
.field public static final a:La/b/d/af;

.field private static final b:La/b/d/at;


# instance fields
.field private final c:La/b/d/am;

.field private final d:La/b/d/ag;

.field private final e:La/b/d/an;

.field private final f:La/b/d/at;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    invoke-static {}, La/b/d/at;->b()La/b/d/av;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/av;->a()La/b/d/at;

    move-result-object v0

    sput-object v0, La/b/d/af;->b:La/b/d/at;

    new-instance v0, La/b/d/af;

    sget-object v1, La/b/d/am;->a:La/b/d/am;

    sget-object v2, La/b/d/ag;->a:La/b/d/ag;

    sget-object v3, La/b/d/an;->a:La/b/d/an;

    sget-object v4, La/b/d/af;->b:La/b/d/at;

    invoke-direct {v0, v1, v2, v3, v4}, La/b/d/af;-><init>(La/b/d/am;La/b/d/ag;La/b/d/an;La/b/d/at;)V

    sput-object v0, La/b/d/af;->a:La/b/d/af;

    return-void
.end method

.method private constructor <init>(La/b/d/am;La/b/d/ag;La/b/d/an;La/b/d/at;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La/b/d/af;->c:La/b/d/am;

    iput-object p2, p0, La/b/d/af;->d:La/b/d/ag;

    iput-object p3, p0, La/b/d/af;->e:La/b/d/an;

    iput-object p4, p0, La/b/d/af;->f:La/b/d/at;

    return-void
.end method


# virtual methods
.method public a()La/b/d/am;
    .locals 1

    iget-object v0, p0, La/b/d/af;->c:La/b/d/am;

    return-object v0
.end method

.method public b()La/b/d/ag;
    .locals 1

    iget-object v0, p0, La/b/d/af;->d:La/b/d/ag;

    return-object v0
.end method

.method public c()La/b/d/an;
    .locals 1

    iget-object v0, p0, La/b/d/af;->e:La/b/d/an;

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
    instance-of v2, p1, La/b/d/af;

    if-nez v2, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    check-cast p1, La/b/d/af;

    iget-object v2, p0, La/b/d/af;->c:La/b/d/am;

    iget-object v3, p1, La/b/d/af;->c:La/b/d/am;

    invoke-virtual {v2, v3}, La/b/d/am;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, La/b/d/af;->d:La/b/d/ag;

    iget-object v3, p1, La/b/d/af;->d:La/b/d/ag;

    invoke-virtual {v2, v3}, La/b/d/ag;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, La/b/d/af;->e:La/b/d/an;

    iget-object v3, p1, La/b/d/af;->e:La/b/d/an;

    invoke-virtual {v2, v3}, La/b/d/an;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_3
    move v0, v1

    goto :goto_0
.end method

.method public hashCode()I
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    iget-object v2, p0, La/b/d/af;->c:La/b/d/am;

    aput-object v2, v0, v1

    const/4 v1, 0x1

    iget-object v2, p0, La/b/d/af;->d:La/b/d/ag;

    aput-object v2, v0, v1

    const/4 v1, 0x2

    iget-object v2, p0, La/b/d/af;->e:La/b/d/an;

    aput-object v2, v0, v1

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "SpanContext{traceId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/af;->c:La/b/d/am;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", spanId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/af;->d:La/b/d/ag;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", traceOptions="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, La/b/d/af;->e:La/b/d/an;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
