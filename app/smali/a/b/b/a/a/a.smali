.class final La/b/b/a/a/a;
.super La/b/d/c/a;
.source "CloudTraceFormat.java"


# static fields
.field static final a:Ljava/util/List;

.field static final b:La/b/d/an;

.field static final c:La/b/d/an;

.field static final d:I

.field private static final e:La/b/d/at;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "X-Cloud-Trace-Context"

    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, La/b/b/a/a/a;->a:Ljava/util/List;

    invoke-static {}, La/b/d/an;->a()La/b/d/ap;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, La/b/d/ap;->a(Z)La/b/d/ap;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/ap;->a()La/b/d/an;

    move-result-object v0

    sput-object v0, La/b/b/a/a/a;->b:La/b/d/an;

    sget-object v0, La/b/d/an;->a:La/b/d/an;

    sput-object v0, La/b/b/a/a/a;->c:La/b/d/an;

    const-string v0, ";o="

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    sput v0, La/b/b/a/a/a;->d:I

    invoke-static {}, La/b/d/at;->b()La/b/d/av;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/av;->a()La/b/d/at;

    move-result-object v0

    sput-object v0, La/b/b/a/a/a;->e:La/b/d/at;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/c/a;-><init>()V

    return-void
.end method

.method private static a(La/b/d/ag;)J
    .locals 2

    const/16 v0, 0x8

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {p0}, La/b/d/ag;->a()[B

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->getLong(I)J

    move-result-wide v0

    return-wide v0
.end method


# virtual methods
.method public a(La/b/d/af;Ljava/lang/Object;La/b/d/c/d;)V
    .locals 4

    const-string v0, "spanContext"

    invoke-static {p1, v0}, Lcom/google/b/a/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "setter"

    invoke-static {p3, v0}, Lcom/google/b/a/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "carrier"

    invoke-static {p2, v0}, Lcom/google/b/a/d;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, La/b/d/af;->a()La/b/d/am;

    move-result-object v1

    invoke-virtual {v1}, La/b/d/am;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const/16 v1, 0x2f

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p1}, La/b/d/af;->b()La/b/d/ag;

    move-result-object v1

    invoke-static {v1}, La/b/b/a/a/a;->a(La/b/d/ag;)J

    move-result-wide v2

    invoke-static {v2, v3}, Lcom/google/b/c/b;->a(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ";o="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p1}, La/b/d/af;->c()La/b/d/an;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/an;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "1"

    :goto_0
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "X-Cloud-Trace-Context"

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3, p2, v1, v0}, La/b/d/c/d;->a(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v0, "0"

    goto :goto_0
.end method
