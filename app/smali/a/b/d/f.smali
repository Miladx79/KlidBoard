.class final La/b/d/f;
.super La/b/d/u;
.source "AutoValue_EndSpanOptions.java"


# instance fields
.field private a:Ljava/lang/Boolean;

.field private b:La/b/d/ah;


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/u;-><init>()V

    return-void
.end method


# virtual methods
.method public a()La/b/d/t;
    .locals 4

    const-string v0, ""

    iget-object v1, p0, La/b/d/f;->a:Ljava/lang/Boolean;

    if-nez v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " sampleToLocalSpanStore"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Missing required properties:"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    new-instance v0, La/b/d/d;

    iget-object v1, p0, La/b/d/f;->a:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iget-object v2, p0, La/b/d/f;->b:La/b/d/ah;

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, La/b/d/d;-><init>(ZLa/b/d/ah;La/b/d/e;)V

    return-object v0
.end method

.method public a(La/b/d/ah;)La/b/d/u;
    .locals 0

    iput-object p1, p0, La/b/d/f;->b:La/b/d/ah;

    return-object p0
.end method

.method public a(Z)La/b/d/u;
    .locals 1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, p0, La/b/d/f;->a:Ljava/lang/Boolean;

    return-object p0
.end method
