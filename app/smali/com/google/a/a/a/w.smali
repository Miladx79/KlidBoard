.class public Lcom/google/a/a/a/w;
.super Ljava/lang/Object;
.source "OpenCensusUtils.java"


# static fields
.field public static final a:Ljava/lang/String;

.field static volatile b:La/b/d/c/a;

.field static volatile c:La/b/d/c/d;

.field private static final d:Ljava/util/logging/Logger;

.field private static final e:La/b/d/aq;

.field private static final f:Ljava/util/concurrent/atomic/AtomicLong;

.field private static volatile g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v2, 0x0

    const-class v0, Lcom/google/a/a/a/w;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, Lcom/google/a/a/a/w;->d:Ljava/util/logging/Logger;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Sent."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-class v1, Lcom/google/a/a/a/k;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".execute"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/google/a/a/a/w;->a:Ljava/lang/String;

    invoke-static {}, La/b/d/aw;->a()La/b/d/aq;

    move-result-object v0

    sput-object v0, Lcom/google/a/a/a/w;->e:La/b/d/aq;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    sput-object v0, Lcom/google/a/a/a/w;->f:Ljava/util/concurrent/atomic/AtomicLong;

    const/4 v0, 0x1

    sput-boolean v0, Lcom/google/a/a/a/w;->g:Z

    sput-object v2, Lcom/google/a/a/a/w;->b:La/b/d/c/a;

    sput-object v2, Lcom/google/a/a/a/w;->c:La/b/d/c/d;

    :try_start_0
    invoke-static {}, La/b/b/a/a/b;->a()La/b/d/c/a;

    move-result-object v0

    sput-object v0, Lcom/google/a/a/a/w;->b:La/b/d/c/a;

    new-instance v0, Lcom/google/a/a/a/x;

    invoke-direct {v0}, Lcom/google/a/a/a/x;-><init>()V

    sput-object v0, Lcom/google/a/a/a/w;->c:La/b/d/c/d;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    :try_start_1
    invoke-static {}, La/b/d/aw;->b()La/b/d/a/b;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/a/b;->b()La/b/d/a/e;

    move-result-object v0

    sget-object v1, Lcom/google/a/a/a/w;->a:Ljava/lang/String;

    invoke-static {v1}, Lcom/google/b/b/c;->a(Ljava/lang/Object;)Lcom/google/b/b/c;

    move-result-object v1

    invoke-virtual {v0, v1}, La/b/d/a/e;->a(Ljava/util/Collection;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :goto_1
    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lcom/google/a/a/a/w;->d:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v3, "Cannot initialize default OpenCensus HTTP propagation text format."

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_1
    move-exception v0

    sget-object v1, Lcom/google/a/a/a/w;->d:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v3, "Cannot register default OpenCensus span names for collection."

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a()La/b/d/aq;
    .locals 1

    sget-object v0, Lcom/google/a/a/a/w;->e:La/b/d/aq;

    return-object v0
.end method

.method public static a(Ljava/lang/Integer;)La/b/d/t;
    .locals 2

    invoke-static {}, La/b/d/t;->c()La/b/d/u;

    move-result-object v0

    if-nez p0, :cond_0

    sget-object v1, La/b/d/ah;->c:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    :goto_0
    invoke-virtual {v0}, La/b/d/u;->a()La/b/d/t;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-static {v1}, Lcom/google/a/a/a/r;->a(I)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sparse-switch v1, :sswitch_data_0

    sget-object v1, La/b/d/ah;->c:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_0
    sget-object v1, La/b/d/ah;->d:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_1
    sget-object v1, La/b/d/ah;->i:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_2
    sget-object v1, La/b/d/ah;->h:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_3
    sget-object v1, La/b/d/ah;->f:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_4
    sget-object v1, La/b/d/ah;->k:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :sswitch_5
    sget-object v1, La/b/d/ah;->p:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    :cond_1
    sget-object v1, La/b/d/ah;->a:La/b/d/ah;

    invoke-virtual {v0, v1}, La/b/d/u;->a(La/b/d/ah;)La/b/d/u;

    goto :goto_0

    nop

    :sswitch_data_0
    .sparse-switch
        0x190 -> :sswitch_0
        0x191 -> :sswitch_1
        0x193 -> :sswitch_2
        0x194 -> :sswitch_3
        0x19c -> :sswitch_4
        0x1f4 -> :sswitch_5
    .end sparse-switch
.end method

.method public static a(La/b/d/ab;J)V
    .locals 1

    sget-object v0, La/b/d/x;->a:La/b/d/x;

    invoke-static {p0, p1, p2, v0}, Lcom/google/a/a/a/w;->a(La/b/d/ab;JLa/b/d/x;)V

    return-void
.end method

.method static a(La/b/d/ab;JLa/b/d/x;)V
    .locals 5

    const-wide/16 v2, 0x0

    if-eqz p0, :cond_1

    const/4 v0, 0x1

    :goto_0
    const-string v1, "span should not be null."

    invoke-static {v0, v1}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/Object;)V

    cmp-long v0, p1, v2

    if-gez v0, :cond_0

    move-wide p1, v2

    :cond_0
    sget-object v0, Lcom/google/a/a/a/w;->f:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v0

    invoke-static {p3, v0, v1}, La/b/d/v;->a(La/b/d/x;J)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, La/b/d/w;->b(J)La/b/d/w;

    move-result-object v0

    invoke-virtual {v0}, La/b/d/w;->a()La/b/d/v;

    move-result-object v0

    invoke-virtual {p0, v0}, La/b/d/ab;->a(La/b/d/v;)V

    return-void

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public static a(La/b/d/ab;Lcom/google/a/a/a/g;)V
    .locals 4

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p0, :cond_1

    move v0, v1

    :goto_0
    const-string v3, "span should not be null."

    invoke-static {v0, v3}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/Object;)V

    if-eqz p1, :cond_2

    :goto_1
    const-string v0, "headers should not be null."

    invoke-static {v1, v0}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/Object;)V

    sget-object v0, Lcom/google/a/a/a/w;->b:La/b/d/c/a;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/google/a/a/a/w;->c:La/b/d/c/d;

    if-eqz v0, :cond_0

    sget-object v0, La/b/d/p;->a:La/b/d/p;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/google/a/a/a/w;->b:La/b/d/c/a;

    invoke-virtual {p0}, La/b/d/ab;->b()La/b/d/af;

    move-result-object v1

    sget-object v2, Lcom/google/a/a/a/w;->c:La/b/d/c/d;

    invoke-virtual {v0, v1, p1, v2}, La/b/d/c/a;->a(La/b/d/af;Ljava/lang/Object;La/b/d/c/d;)V

    :cond_0
    return-void

    :cond_1
    move v0, v2

    goto :goto_0

    :cond_2
    move v1, v2

    goto :goto_1
.end method

.method public static b(La/b/d/ab;J)V
    .locals 1

    sget-object v0, La/b/d/x;->b:La/b/d/x;

    invoke-static {p0, p1, p2, v0}, Lcom/google/a/a/a/w;->a(La/b/d/ab;JLa/b/d/x;)V

    return-void
.end method

.method public static b()Z
    .locals 1

    sget-boolean v0, Lcom/google/a/a/a/w;->g:Z

    return v0
.end method
