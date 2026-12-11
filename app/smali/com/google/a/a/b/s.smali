.class Lcom/google/a/a/b/s;
.super Ljava/lang/Object;
.source "DateTime.java"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field private final a:J

.field private final b:I

.field private final c:Z

.field private final d:Ljava/lang/Integer;


# direct methods
.method private constructor <init>(JIZLjava/lang/Integer;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lcom/google/a/a/b/s;->a:J

    iput p3, p0, Lcom/google/a/a/b/s;->b:I

    iput-boolean p4, p0, Lcom/google/a/a/b/s;->c:Z

    iput-object p5, p0, Lcom/google/a/a/b/s;->d:Ljava/lang/Integer;

    return-void
.end method

.method synthetic constructor <init>(JIZLjava/lang/Integer;Lcom/google/a/a/b/r;)V
    .locals 1

    invoke-direct/range {p0 .. p5}, Lcom/google/a/a/b/s;-><init>(JIZLjava/lang/Integer;)V

    return-void
.end method

.method private a()Lcom/google/a/a/b/q;
    .locals 6

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v2, p0, Lcom/google/a/a/b/s;->a:J

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v2

    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    iget v1, p0, Lcom/google/a/a/b/s;->b:I

    int-to-long v4, v1

    invoke-virtual {v0, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    new-instance v1, Lcom/google/a/a/b/q;

    iget-boolean v0, p0, Lcom/google/a/a/b/s;->c:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    add-long/2addr v2, v4

    iget-object v4, p0, Lcom/google/a/a/b/s;->d:Ljava/lang/Integer;

    invoke-direct {v1, v0, v2, v3, v4}, Lcom/google/a/a/b/q;-><init>(ZJLjava/lang/Integer;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method static synthetic a(Lcom/google/a/a/b/s;)Lcom/google/a/a/b/q;
    .locals 1

    invoke-direct {p0}, Lcom/google/a/a/b/s;->a()Lcom/google/a/a/b/q;

    move-result-object v0

    return-object v0
.end method
