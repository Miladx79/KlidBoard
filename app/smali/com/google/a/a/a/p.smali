.class public Lcom/google/a/a/a/p;
.super Ljava/lang/Object;
.source "HttpResponseException.java"


# instance fields
.field a:I

.field b:Ljava/lang/String;

.field c:Lcom/google/a/a/a/g;

.field d:Ljava/lang/String;

.field e:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Lcom/google/a/a/a/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p1}, Lcom/google/a/a/a/p;->a(I)Lcom/google/a/a/a/p;

    invoke-virtual {p0, p2}, Lcom/google/a/a/a/p;->a(Ljava/lang/String;)Lcom/google/a/a/a/p;

    invoke-virtual {p0, p3}, Lcom/google/a/a/a/p;->a(Lcom/google/a/a/a/g;)Lcom/google/a/a/a/p;

    return-void
.end method

.method public constructor <init>(Lcom/google/a/a/a/n;)V
    .locals 3

    invoke-virtual {p1}, Lcom/google/a/a/a/n;->c()I

    move-result v0

    invoke-virtual {p1}, Lcom/google/a/a/a/n;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/google/a/a/a/n;->a()Lcom/google/a/a/a/g;

    move-result-object v2

    invoke-direct {p0, v0, v1, v2}, Lcom/google/a/a/a/p;-><init>(ILjava/lang/String;Lcom/google/a/a/a/g;)V

    :try_start_0
    invoke-virtual {p1}, Lcom/google/a/a/a/n;->h()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/p;->d:Ljava/lang/String;

    iget-object v0, p0, Lcom/google/a/a/a/p;->d:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/google/a/a/a/p;->d:Ljava/lang/String;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_1

    :cond_0
    :goto_0
    invoke-static {p1}, Lcom/google/a/a/a/o;->a(Lcom/google/a/a/a/n;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, Lcom/google/a/a/a/p;->d:Ljava/lang/String;

    if-eqz v1, :cond_1

    sget-object v1, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, Lcom/google/a/a/a/p;->d:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/p;->e:Ljava/lang/String;

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/io/IOException;->printStackTrace()V

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/IllegalArgumentException;->printStackTrace()V

    goto :goto_0
.end method


# virtual methods
.method public a(I)Lcom/google/a/a/a/p;
    .locals 1

    if-ltz p1, :cond_0

    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Lcom/google/a/a/b/ag;->a(Z)V

    iput p1, p0, Lcom/google/a/a/a/p;->a:I

    return-object p0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public a(Lcom/google/a/a/a/g;)Lcom/google/a/a/a/p;
    .locals 1

    invoke-static {p1}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/a/g;

    iput-object v0, p0, Lcom/google/a/a/a/p;->c:Lcom/google/a/a/a/g;

    return-object p0
.end method

.method public a(Ljava/lang/String;)Lcom/google/a/a/a/p;
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/a/p;->b:Ljava/lang/String;

    return-object p0
.end method
