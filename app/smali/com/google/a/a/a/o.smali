.class public Lcom/google/a/a/a/o;
.super Ljava/io/IOException;
.source "HttpResponseException.java"


# instance fields
.field private final a:I

.field private final b:Ljava/lang/String;

.field private final transient c:Lcom/google/a/a/a/g;

.field private final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/google/a/a/a/n;)V
    .locals 1

    new-instance v0, Lcom/google/a/a/a/p;

    invoke-direct {v0, p1}, Lcom/google/a/a/a/p;-><init>(Lcom/google/a/a/a/n;)V

    invoke-direct {p0, v0}, Lcom/google/a/a/a/o;-><init>(Lcom/google/a/a/a/p;)V

    return-void
.end method

.method protected constructor <init>(Lcom/google/a/a/a/p;)V
    .locals 1

    iget-object v0, p1, Lcom/google/a/a/a/p;->e:Ljava/lang/String;

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iget v0, p1, Lcom/google/a/a/a/p;->a:I

    iput v0, p0, Lcom/google/a/a/a/o;->a:I

    iget-object v0, p1, Lcom/google/a/a/a/p;->b:Ljava/lang/String;

    iput-object v0, p0, Lcom/google/a/a/a/o;->b:Ljava/lang/String;

    iget-object v0, p1, Lcom/google/a/a/a/p;->c:Lcom/google/a/a/a/g;

    iput-object v0, p0, Lcom/google/a/a/a/o;->c:Lcom/google/a/a/a/g;

    iget-object v0, p1, Lcom/google/a/a/a/p;->d:Ljava/lang/String;

    iput-object v0, p0, Lcom/google/a/a/a/o;->d:Ljava/lang/String;

    return-void
.end method

.method public static a(Lcom/google/a/a/a/n;)Ljava/lang/StringBuilder;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/google/a/a/a/n;->c()I

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {p0}, Lcom/google/a/a/a/n;->d()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    return-object v0
.end method
