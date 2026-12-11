.class public Lorg/a/a/c/c;
.super Lorg/a/a/c/a;
.source "BasicHttpResponse.java"

# interfaces
.implements Lorg/a/a/f;


# instance fields
.field private c:Lorg/a/a/k;

.field private d:Lorg/a/a/i;

.field private e:I

.field private f:Ljava/lang/String;

.field private g:Lorg/a/a/d;

.field private final h:Lorg/a/a/j;

.field private i:Ljava/util/Locale;


# direct methods
.method public constructor <init>(Lorg/a/a/k;)V
    .locals 2

    const/4 v1, 0x0

    invoke-direct {p0}, Lorg/a/a/c/a;-><init>()V

    const-string v0, "Status line"

    invoke-static {p1, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/a/a/k;

    iput-object v0, p0, Lorg/a/a/c/c;->c:Lorg/a/a/k;

    invoke-interface {p1}, Lorg/a/a/k;->a()Lorg/a/a/i;

    move-result-object v0

    iput-object v0, p0, Lorg/a/a/c/c;->d:Lorg/a/a/i;

    invoke-interface {p1}, Lorg/a/a/k;->b()I

    move-result v0

    iput v0, p0, Lorg/a/a/c/c;->e:I

    invoke-interface {p1}, Lorg/a/a/k;->c()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lorg/a/a/c/c;->f:Ljava/lang/String;

    iput-object v1, p0, Lorg/a/a/c/c;->h:Lorg/a/a/j;

    iput-object v1, p0, Lorg/a/a/c/c;->i:Ljava/util/Locale;

    return-void
.end method


# virtual methods
.method protected a(I)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lorg/a/a/c/c;->h:Lorg/a/a/j;

    if-eqz v0, :cond_1

    iget-object v1, p0, Lorg/a/a/c/c;->h:Lorg/a/a/j;

    iget-object v0, p0, Lorg/a/a/c/c;->i:Ljava/util/Locale;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lorg/a/a/c/c;->i:Ljava/util/Locale;

    :goto_0
    invoke-interface {v1, p1, v0}, Lorg/a/a/j;->a(ILjava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    :goto_1
    return-object v0

    :cond_0
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1
.end method

.method public a(Lorg/a/a/d;)V
    .locals 0

    iput-object p1, p0, Lorg/a/a/c/c;->g:Lorg/a/a/d;

    return-void
.end method

.method public b()Lorg/a/a/k;
    .locals 4

    iget-object v0, p0, Lorg/a/a/c/c;->c:Lorg/a/a/k;

    if-nez v0, :cond_0

    new-instance v2, Lorg/a/a/c/e;

    iget-object v0, p0, Lorg/a/a/c/c;->d:Lorg/a/a/i;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lorg/a/a/c/c;->d:Lorg/a/a/i;

    :goto_0
    iget v3, p0, Lorg/a/a/c/c;->e:I

    iget-object v1, p0, Lorg/a/a/c/c;->f:Ljava/lang/String;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lorg/a/a/c/c;->f:Ljava/lang/String;

    :goto_1
    invoke-direct {v2, v0, v3, v1}, Lorg/a/a/c/e;-><init>(Lorg/a/a/i;ILjava/lang/String;)V

    iput-object v2, p0, Lorg/a/a/c/c;->c:Lorg/a/a/k;

    :cond_0
    iget-object v0, p0, Lorg/a/a/c/c;->c:Lorg/a/a/k;

    return-object v0

    :cond_1
    sget-object v0, Lorg/a/a/g;->c:Lorg/a/a/g;

    goto :goto_0

    :cond_2
    iget v1, p0, Lorg/a/a/c/c;->e:I

    invoke-virtual {p0, v1}, Lorg/a/a/c/c;->a(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_1
.end method

.method public c()Lorg/a/a/d;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/c;->g:Lorg/a/a/d;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    const/16 v2, 0x20

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lorg/a/a/c/c;->b()Lorg/a/a/k;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/a/a/c/c;->a:Lorg/a/a/c/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/a/a/c/c;->g:Lorg/a/a/d;

    if-eqz v1, :cond_0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/a/a/c/c;->g:Lorg/a/a/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
