.class public final Lcom/google/a/a/a/k;
.super Ljava/lang/Object;
.source "HttpRequest.java"


# instance fields
.field private a:Lcom/google/a/a/a/f;

.field private b:Lcom/google/a/a/a/g;

.field private c:Lcom/google/a/a/a/g;

.field private d:I

.field private e:I

.field private f:Z

.field private g:Z

.field private h:Lcom/google/a/a/a/c;

.field private final i:Lcom/google/a/a/a/s;

.field private j:Ljava/lang/String;

.field private k:Lcom/google/a/a/a/b;

.field private l:I

.field private m:I

.field private n:I

.field private o:Lcom/google/a/a/a/t;

.field private p:Lcom/google/a/a/a/i;

.field private q:Lcom/google/a/a/a/q;

.field private r:Lcom/google/a/a/a/d;

.field private s:Lcom/google/a/a/a/a;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private t:Z

.field private u:Z

.field private v:Z
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private w:Z

.field private x:Lcom/google/a/a/b/ah;

.field private final y:La/b/d/aq;

.field private z:Z


# direct methods
.method constructor <init>(Lcom/google/a/a/a/s;Ljava/lang/String;)V
    .locals 4

    const/16 v3, 0x4e20

    const/4 v2, 0x0

    const/4 v1, 0x1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/google/a/a/a/g;

    invoke-direct {v0}, Lcom/google/a/a/a/g;-><init>()V

    iput-object v0, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    new-instance v0, Lcom/google/a/a/a/g;

    invoke-direct {v0}, Lcom/google/a/a/a/g;-><init>()V

    iput-object v0, p0, Lcom/google/a/a/a/k;->c:Lcom/google/a/a/a/g;

    const/16 v0, 0xa

    iput v0, p0, Lcom/google/a/a/a/k;->d:I

    const/16 v0, 0x4000

    iput v0, p0, Lcom/google/a/a/a/k;->e:I

    iput-boolean v1, p0, Lcom/google/a/a/a/k;->f:Z

    iput-boolean v1, p0, Lcom/google/a/a/a/k;->g:Z

    iput v3, p0, Lcom/google/a/a/a/k;->l:I

    iput v3, p0, Lcom/google/a/a/a/k;->m:I

    iput v2, p0, Lcom/google/a/a/a/k;->n:I

    iput-boolean v1, p0, Lcom/google/a/a/a/k;->t:Z

    iput-boolean v1, p0, Lcom/google/a/a/a/k;->u:Z

    iput-boolean v2, p0, Lcom/google/a/a/a/k;->v:Z

    sget-object v0, Lcom/google/a/a/b/ah;->a:Lcom/google/a/a/b/ah;

    iput-object v0, p0, Lcom/google/a/a/a/k;->x:Lcom/google/a/a/b/ah;

    invoke-static {}, Lcom/google/a/a/a/w;->a()La/b/d/aq;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/k;->y:La/b/d/aq;

    iput-boolean v2, p0, Lcom/google/a/a/a/k;->z:Z

    iput-object p1, p0, Lcom/google/a/a/a/k;->i:Lcom/google/a/a/a/s;

    invoke-virtual {p0, p2}, Lcom/google/a/a/a/k;->a(Ljava/lang/String;)Lcom/google/a/a/a/k;

    return-void
.end method

.method private static a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    if-eqz p2, :cond_0

    invoke-static {p2}, La/b/d/a;->a(Ljava/lang/String;)La/b/d/a;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, La/b/d/ab;->a(Ljava/lang/String;La/b/d/a;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    iget v0, p0, Lcom/google/a/a/a/k;->e:I

    return v0
.end method

.method public a(Lcom/google/a/a/a/b;)Lcom/google/a/a/a/k;
    .locals 1

    invoke-static {p1}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/a/b;

    iput-object v0, p0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    return-object p0
.end method

.method public a(Lcom/google/a/a/a/c;)Lcom/google/a/a/a/k;
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/a/k;->h:Lcom/google/a/a/a/c;

    return-object p0
.end method

.method public a(Ljava/lang/String;)Lcom/google/a/a/a/k;
    .locals 1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lcom/google/a/a/a/j;->e(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Lcom/google/a/a/b/ag;->a(Z)V

    iput-object p1, p0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    return-object p0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public a(ILcom/google/a/a/a/g;)Z
    .locals 4

    const/4 v1, 0x0

    invoke-virtual {p2}, Lcom/google/a/a/a/g;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/google/a/a/a/k;->e()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {p1}, Lcom/google/a/a/a/r;->b(I)Z

    move-result v2

    if-eqz v2, :cond_1

    if-eqz v0, :cond_1

    new-instance v2, Lcom/google/a/a/a/b;

    iget-object v3, p0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    invoke-virtual {v3, v0}, Lcom/google/a/a/a/b;->a(Ljava/lang/String;)Ljava/net/URL;

    move-result-object v0

    invoke-direct {v2, v0}, Lcom/google/a/a/a/b;-><init>(Ljava/net/URL;)V

    invoke-virtual {p0, v2}, Lcom/google/a/a/a/k;->a(Lcom/google/a/a/a/b;)Lcom/google/a/a/a/k;

    const/16 v0, 0x12f

    if-ne p1, v0, :cond_0

    const-string v0, "GET"

    invoke-virtual {p0, v0}, Lcom/google/a/a/a/k;->a(Ljava/lang/String;)Lcom/google/a/a/a/k;

    invoke-virtual {p0, v1}, Lcom/google/a/a/a/k;->a(Lcom/google/a/a/a/c;)Lcom/google/a/a/a/k;

    :cond_0
    iget-object v2, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/a/g;->a(Ljava/lang/String;)Lcom/google/a/a/a/g;

    iget-object v2, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/a/g;->c(Ljava/lang/String;)Lcom/google/a/a/a/g;

    iget-object v2, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/a/g;->d(Ljava/lang/String;)Lcom/google/a/a/a/g;

    iget-object v2, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/a/g;->b(Ljava/lang/String;)Lcom/google/a/a/a/g;

    iget-object v2, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object v0, v1

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v0}, Lcom/google/a/a/a/g;->e(Ljava/lang/String;)Lcom/google/a/a/a/g;

    iget-object v0, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/google/a/a/a/g;->f(Ljava/lang/String;)Lcom/google/a/a/a/g;

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public b()Z
    .locals 1

    iget-boolean v0, p0, Lcom/google/a/a/a/k;->f:Z

    return v0
.end method

.method public c()Lcom/google/a/a/a/g;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    return-object v0
.end method

.method public d()Lcom/google/a/a/a/g;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/k;->c:Lcom/google/a/a/a/g;

    return-object v0
.end method

.method public e()Z
    .locals 1

    iget-boolean v0, p0, Lcom/google/a/a/a/k;->t:Z

    return v0
.end method

.method public f()Z
    .locals 1

    iget-boolean v0, p0, Lcom/google/a/a/a/k;->z:Z

    return v0
.end method

.method public g()Lcom/google/a/a/a/n;
    .locals 24
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v0, p0

    iget v2, v0, Lcom/google/a/a/a/k;->d:I

    if-ltz v2, :cond_13

    const/4 v2, 0x1

    :goto_0
    invoke-static {v2}, Lcom/google/a/a/b/ag;->a(Z)V

    move-object/from16 v0, p0

    iget v2, v0, Lcom/google/a/a/a/k;->d:I

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->s:Lcom/google/a/a/a/a;

    if-eqz v3, :cond_0

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->s:Lcom/google/a/a/a/a;

    invoke-interface {v3}, Lcom/google/a/a/a/a;->a()V

    :cond_0
    const/4 v4, 0x0

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    invoke-static {v3}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    invoke-static {v3}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->y:La/b/d/aq;

    sget-object v5, Lcom/google/a/a/a/w;->a:Ljava/lang/String;

    invoke-virtual {v3, v5}, La/b/d/aq;->a(Ljava/lang/String;)La/b/d/ad;

    move-result-object v3

    invoke-static {}, Lcom/google/a/a/a/w;->b()Z

    move-result v5

    invoke-virtual {v3, v5}, La/b/d/ad;->a(Z)La/b/d/ad;

    move-result-object v3

    invoke-virtual {v3}, La/b/d/ad;->a()La/b/d/ab;

    move-result-object v14

    move v7, v2

    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "retry #"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    move-object/from16 v0, p0

    iget v3, v0, Lcom/google/a/a/a/k;->d:I

    sub-int/2addr v3, v7

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v14, v2}, La/b/d/ab;->a(Ljava/lang/String;)V

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->f()V

    :cond_1
    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->a:Lcom/google/a/a/a/f;

    if-eqz v2, :cond_2

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->a:Lcom/google/a/a/a/f;

    move-object/from16 v0, p0

    invoke-interface {v2, v0}, Lcom/google/a/a/a/f;->a(Lcom/google/a/a/a/k;)V

    :cond_2
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    invoke-virtual {v2}, Lcom/google/a/a/a/b;->c()Ljava/lang/String;

    move-result-object v15

    const-string v2, "http.method"

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    invoke-static {v14, v2, v3}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "http.host"

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    invoke-virtual {v3}, Lcom/google/a/a/a/b;->b()Ljava/lang/String;

    move-result-object v3

    invoke-static {v14, v2, v3}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "http.path"

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->k:Lcom/google/a/a/a/b;

    invoke-virtual {v3}, Lcom/google/a/a/a/b;->g()Ljava/lang/String;

    move-result-object v3

    invoke-static {v14, v2, v3}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "http.url"

    invoke-static {v14, v2, v15}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->i:Lcom/google/a/a/a/s;

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    invoke-virtual {v2, v3, v15}, Lcom/google/a/a/a/s;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/google/a/a/a/u;

    move-result-object v16

    sget-object v17, Lcom/google/a/a/a/s;->a:Ljava/util/logging/Logger;

    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/google/a/a/a/k;->f:Z

    if-eqz v2, :cond_14

    sget-object v2, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    move-object/from16 v0, v17

    invoke-virtual {v0, v2}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v2

    if-eqz v2, :cond_14

    const/4 v2, 0x1

    move v13, v2

    :goto_2
    const/4 v3, 0x0

    const/4 v2, 0x0

    if-eqz v13, :cond_3

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "-------------- REQUEST  --------------"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-object v5, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const/16 v5, 0x20

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    sget-object v5, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v0, p0

    iget-boolean v4, v0, Lcom/google/a/a/a/k;->g:Z

    if-eqz v4, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "curl -v --compressed"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    const-string v5, "GET"

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_3

    const-string v4, " -X "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->j:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_3
    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    invoke-virtual {v4}, Lcom/google/a/a/a/g;->d()Ljava/lang/String;

    move-result-object v4

    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/google/a/a/a/k;->w:Z

    if-nez v5, :cond_4

    if-nez v4, :cond_15

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    const-string v9, "Google-HTTP-Java-Client/1.30.0 (gzip)"

    invoke-virtual {v5, v9}, Lcom/google/a/a/a/g;->g(Ljava/lang/String;)Lcom/google/a/a/a/g;

    const-string v5, "http.user_agent"

    const-string v9, "Google-HTTP-Java-Client/1.30.0 (gzip)"

    invoke-static {v14, v5, v9}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_3
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    invoke-static {v14, v5}, Lcom/google/a/a/a/w;->a(La/b/d/ab;Lcom/google/a/a/a/g;)V

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    move-object/from16 v0, v17

    move-object/from16 v1, v16

    invoke-static {v5, v3, v2, v0, v1}, Lcom/google/a/a/a/g;->a(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/util/logging/Logger;Lcom/google/a/a/a/u;)V

    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/google/a/a/a/k;->w:Z

    if-nez v5, :cond_5

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    invoke-virtual {v5, v4}, Lcom/google/a/a/a/g;->g(Ljava/lang/String;)Lcom/google/a/a/a/g;

    :cond_5
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->h:Lcom/google/a/a/a/c;

    if-eqz v5, :cond_6

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/google/a/a/a/k;->h:Lcom/google/a/a/a/c;

    invoke-interface {v4}, Lcom/google/a/a/a/c;->c()Z

    move-result v4

    if-eqz v4, :cond_16

    :cond_6
    const/4 v4, 0x1

    move v12, v4

    :goto_4
    if-eqz v5, :cond_b

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/google/a/a/a/k;->h:Lcom/google/a/a/a/c;

    invoke-interface {v4}, Lcom/google/a/a/a/c;->b()Ljava/lang/String;

    move-result-object v18

    if-eqz v13, :cond_27

    new-instance v4, Lcom/google/a/a/b/ad;

    sget-object v9, Lcom/google/a/a/a/s;->a:Ljava/util/logging/Logger;

    sget-object v10, Ljava/util/logging/Level;->CONFIG:Ljava/util/logging/Level;

    move-object/from16 v0, p0

    iget v11, v0, Lcom/google/a/a/a/k;->e:I

    invoke-direct {v4, v5, v9, v10, v11}, Lcom/google/a/a/b/ad;-><init>(Lcom/google/a/a/b/aj;Ljava/util/logging/Logger;Ljava/util/logging/Level;I)V

    :goto_5
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->r:Lcom/google/a/a/a/d;

    if-nez v5, :cond_17

    const/4 v5, 0x0

    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/google/a/a/a/k;->h:Lcom/google/a/a/a/c;

    invoke-interface {v9}, Lcom/google/a/a/a/c;->a()J

    move-result-wide v10

    move-object/from16 v22, v5

    move-object v5, v4

    move-object/from16 v4, v22

    :goto_6
    if-eqz v13, :cond_9

    if-eqz v18, :cond_7

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v19, "Content-Type: "

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    move-object/from16 v0, v18

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    sget-object v20, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v2, :cond_7

    new-instance v19, Ljava/lang/StringBuilder;

    invoke-direct/range {v19 .. v19}, Ljava/lang/StringBuilder;-><init>()V

    const-string v20, " -H \'"

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    move-object/from16 v0, v19

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    const-string v19, "\'"

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_7
    if-eqz v4, :cond_8

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v19, "Content-Encoding: "

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    sget-object v20, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v2, :cond_8

    new-instance v19, Ljava/lang/StringBuilder;

    invoke-direct/range {v19 .. v19}, Ljava/lang/StringBuilder;-><init>()V

    const-string v20, " -H \'"

    invoke-virtual/range {v19 .. v20}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v19

    move-object/from16 v0, v19

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    const-string v19, "\'"

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_8
    const-wide/16 v20, 0x0

    cmp-long v9, v10, v20

    if-ltz v9, :cond_9

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v19, "Content-Length: "

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v3, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    sget-object v19, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    move-object/from16 v0, v19

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_9
    if-eqz v2, :cond_a

    const-string v9, " -d \'@-\'"

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_a
    move-object/from16 v0, v16

    move-object/from16 v1, v18

    invoke-virtual {v0, v1}, Lcom/google/a/a/a/u;->b(Ljava/lang/String;)V

    move-object/from16 v0, v16

    invoke-virtual {v0, v4}, Lcom/google/a/a/a/u;->a(Ljava/lang/String;)V

    move-object/from16 v0, v16

    invoke-virtual {v0, v10, v11}, Lcom/google/a/a/a/u;->a(J)V

    move-object/from16 v0, v16

    invoke-virtual {v0, v5}, Lcom/google/a/a/a/u;->a(Lcom/google/a/a/b/aj;)V

    :cond_b
    if-eqz v13, :cond_d

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    move-object/from16 v0, v17

    invoke-virtual {v0, v3}, Ljava/util/logging/Logger;->config(Ljava/lang/String;)V

    if-eqz v2, :cond_d

    const-string v3, " -- \'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'"

    const-string v4, "\'\"\'\"\'"

    invoke-virtual {v15, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\'"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    if-eqz v5, :cond_c

    const-string v3, " << $$$"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_c
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    move-object/from16 v0, v17

    invoke-virtual {v0, v2}, Ljava/util/logging/Logger;->config(Ljava/lang/String;)V

    :cond_d
    if-eqz v12, :cond_19

    if-lez v7, :cond_19

    const/4 v2, 0x1

    :goto_7
    move-object/from16 v0, p0

    iget v3, v0, Lcom/google/a/a/a/k;->l:I

    move-object/from16 v0, p0

    iget v4, v0, Lcom/google/a/a/a/k;->m:I

    move-object/from16 v0, v16

    invoke-virtual {v0, v3, v4}, Lcom/google/a/a/a/u;->a(II)V

    move-object/from16 v0, p0

    iget v3, v0, Lcom/google/a/a/a/k;->n:I

    move-object/from16 v0, v16

    invoke-virtual {v0, v3}, Lcom/google/a/a/a/u;->a(I)V

    move-object/from16 v0, p0

    iget-object v3, v0, Lcom/google/a/a/a/k;->y:La/b/d/aq;

    invoke-virtual {v3, v14}, La/b/d/aq;->a(La/b/d/ab;)La/b/a/b;

    move-result-object v5

    invoke-virtual/range {v16 .. v16}, Lcom/google/a/a/a/u;->a()J

    move-result-wide v10

    invoke-static {v14, v10, v11}, Lcom/google/a/a/a/w;->a(La/b/d/ab;J)V

    :try_start_0
    invoke-virtual/range {v16 .. v16}, Lcom/google/a/a/a/u;->e()Lcom/google/a/a/a/v;

    move-result-object v4

    if-eqz v4, :cond_e

    invoke-virtual {v4}, Lcom/google/a/a/a/v;->c()J

    move-result-wide v10

    invoke-static {v14, v10, v11}, Lcom/google/a/a/a/w;->b(La/b/d/ab;J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :cond_e
    :try_start_1
    new-instance v3, Lcom/google/a/a/a/n;

    move-object/from16 v0, p0

    invoke-direct {v3, v0, v4}, Lcom/google/a/a/a/n;-><init>(Lcom/google/a/a/a/k;Lcom/google/a/a/a/v;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-interface {v5}, La/b/a/b;->close()V

    move-object v4, v3

    move-object v3, v6

    :goto_8
    if-eqz v4, :cond_1f

    :try_start_2
    invoke-virtual {v4}, Lcom/google/a/a/a/n;->b()Z

    move-result v5

    if-nez v5, :cond_1f

    const/4 v5, 0x0

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->o:Lcom/google/a/a/a/t;

    if-eqz v6, :cond_f

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->o:Lcom/google/a/a/a/t;

    move-object/from16 v0, p0

    invoke-interface {v5, v0, v4, v2}, Lcom/google/a/a/a/t;->a(Lcom/google/a/a/a/k;Lcom/google/a/a/a/n;Z)Z

    move-result v5

    :cond_f
    if-nez v5, :cond_10

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->c()I

    move-result v6

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->a()Lcom/google/a/a/a/g;

    move-result-object v8

    move-object/from16 v0, p0

    invoke-virtual {v0, v6, v8}, Lcom/google/a/a/a/k;->a(ILcom/google/a/a/a/g;)Z

    move-result v6

    if-eqz v6, :cond_1e

    const/4 v5, 0x1

    :cond_10
    :goto_9
    and-int/2addr v2, v5

    if-eqz v2, :cond_11

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->f()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :cond_11
    :goto_a
    add-int/lit8 v5, v7, -0x1

    if-eqz v4, :cond_12

    :cond_12
    if-nez v2, :cond_26

    if-nez v4, :cond_22

    const/4 v2, 0x0

    :goto_b
    invoke-static {v2}, Lcom/google/a/a/a/w;->a(Ljava/lang/Integer;)La/b/d/t;

    move-result-object v2

    invoke-virtual {v14, v2}, La/b/d/ab;->a(La/b/d/t;)V

    if-nez v4, :cond_23

    throw v3

    :cond_13
    const/4 v2, 0x0

    goto/16 :goto_0

    :cond_14
    const/4 v2, 0x0

    move v13, v2

    goto/16 :goto_2

    :cond_15
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v9, " "

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v9, "Google-HTTP-Java-Client/1.30.0 (gzip)"

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/google/a/a/a/k;->b:Lcom/google/a/a/a/g;

    invoke-virtual {v9, v5}, Lcom/google/a/a/a/g;->g(Ljava/lang/String;)Lcom/google/a/a/a/g;

    const-string v9, "http.user_agent"

    invoke-static {v14, v9, v5}, Lcom/google/a/a/a/k;->a(La/b/d/ab;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_3

    :cond_16
    const/4 v4, 0x0

    move v12, v4

    goto/16 :goto_4

    :cond_17
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->r:Lcom/google/a/a/a/d;

    invoke-interface {v5}, Lcom/google/a/a/a/d;->a()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Lcom/google/a/a/a/e;

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->r:Lcom/google/a/a/a/d;

    invoke-direct {v10, v4, v5}, Lcom/google/a/a/a/e;-><init>(Lcom/google/a/a/b/aj;Lcom/google/a/a/a/d;)V

    if-eqz v12, :cond_18

    invoke-static {v10}, Lcom/google/a/a/b/y;->a(Lcom/google/a/a/b/aj;)J

    move-result-wide v4

    :goto_c
    move-wide/from16 v22, v4

    move-object v4, v9

    move-object v5, v10

    move-wide/from16 v10, v22

    goto/16 :goto_6

    :cond_18
    const-wide/16 v4, -0x1

    goto :goto_c

    :cond_19
    const/4 v2, 0x0

    goto/16 :goto_7

    :catchall_0
    move-exception v3

    :try_start_3
    invoke-virtual {v4}, Lcom/google/a/a/a/v;->a()Ljava/io/InputStream;

    move-result-object v4

    if-eqz v4, :cond_1a

    invoke-virtual {v4}, Ljava/io/InputStream;->close()V

    :cond_1a
    throw v3
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catch_0
    move-exception v3

    move-object v4, v8

    :try_start_4
    move-object/from16 v0, p0

    iget-boolean v6, v0, Lcom/google/a/a/a/k;->v:Z

    if-nez v6, :cond_1c

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->p:Lcom/google/a/a/a/i;

    if-eqz v6, :cond_1b

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->p:Lcom/google/a/a/a/i;

    move-object/from16 v0, p0

    invoke-interface {v6, v0, v2}, Lcom/google/a/a/a/i;->a(Lcom/google/a/a/a/k;Z)Z

    move-result v6

    if-nez v6, :cond_1c

    :cond_1b
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception v2

    invoke-interface {v5}, La/b/a/b;->close()V

    throw v2

    :cond_1c
    if-eqz v13, :cond_1d

    :try_start_5
    sget-object v6, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v8, "exception thrown while executing request"

    move-object/from16 v0, v17

    invoke-virtual {v0, v6, v8, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :cond_1d
    invoke-interface {v5}, La/b/a/b;->close()V

    goto/16 :goto_8

    :cond_1e
    if-eqz v2, :cond_10

    :try_start_6
    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->s:Lcom/google/a/a/a/a;

    if-eqz v6, :cond_10

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->s:Lcom/google/a/a/a/a;

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->c()I

    move-result v8

    invoke-interface {v6, v8}, Lcom/google/a/a/a/a;->a(I)Z

    move-result v6

    if-eqz v6, :cond_10

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/google/a/a/a/k;->s:Lcom/google/a/a/a/a;

    invoke-interface {v6}, Lcom/google/a/a/a/a;->b()J
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    move-result-wide v8

    const-wide/16 v10, -0x1

    cmp-long v6, v8, v10

    if-eqz v6, :cond_10

    :try_start_7
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/google/a/a/a/k;->x:Lcom/google/a/a/b/ah;

    invoke-interface {v5, v8, v9}, Lcom/google/a/a/b/ah;->a(J)V
    :try_end_7
    .catch Ljava/lang/InterruptedException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_d
    const/4 v5, 0x1

    goto/16 :goto_9

    :cond_1f
    if-nez v4, :cond_20

    const/4 v5, 0x1

    :goto_e
    and-int/2addr v2, v5

    goto/16 :goto_a

    :cond_20
    const/4 v5, 0x0

    goto :goto_e

    :catchall_2
    move-exception v2

    if-eqz v4, :cond_21

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->g()V

    :cond_21
    throw v2

    :cond_22
    invoke-virtual {v4}, Lcom/google/a/a/a/n;->c()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto/16 :goto_b

    :cond_23
    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->q:Lcom/google/a/a/a/q;

    if-eqz v2, :cond_24

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/google/a/a/a/k;->q:Lcom/google/a/a/a/q;

    invoke-interface {v2, v4}, Lcom/google/a/a/a/q;->a(Lcom/google/a/a/a/n;)V

    :cond_24
    move-object/from16 v0, p0

    iget-boolean v2, v0, Lcom/google/a/a/a/k;->u:Z

    if-eqz v2, :cond_25

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->b()Z

    move-result v2

    if-nez v2, :cond_25

    :try_start_8
    new-instance v2, Lcom/google/a/a/a/o;

    invoke-direct {v2, v4}, Lcom/google/a/a/a/o;-><init>(Lcom/google/a/a/a/n;)V

    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :catchall_3
    move-exception v2

    invoke-virtual {v4}, Lcom/google/a/a/a/n;->g()V

    throw v2

    :cond_25
    return-object v4

    :catch_1
    move-exception v5

    goto :goto_d

    :cond_26
    move v7, v5

    goto/16 :goto_1

    :cond_27
    move-object v4, v5

    goto/16 :goto_5
.end method
