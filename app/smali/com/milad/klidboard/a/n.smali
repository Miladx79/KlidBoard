.class public Lcom/milad/klidboard/a/n;
.super Ljava/lang/Object;
.source "Emojicon.java"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field a:B

.field b:B

.field c:B

.field d:B

.field private e:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    return-void
.end method

.method public static a(Ljava/lang/String;IIII)Lcom/milad/klidboard/a/n;
    .locals 2

    new-instance v0, Lcom/milad/klidboard/a/n;

    invoke-direct {v0}, Lcom/milad/klidboard/a/n;-><init>()V

    iput-object p0, v0, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    int-to-byte v1, p1

    iput-byte v1, v0, Lcom/milad/klidboard/a/n;->a:B

    int-to-byte v1, p2

    iput-byte v1, v0, Lcom/milad/klidboard/a/n;->b:B

    int-to-byte v1, p3

    iput-byte v1, v0, Lcom/milad/klidboard/a/n;->c:B

    int-to-byte v1, p4

    iput-byte v1, v0, Lcom/milad/klidboard/a/n;->d:B

    return-object v0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    instance-of v0, p1, Lcom/milad/klidboard/a/n;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    check-cast p1, Lcom/milad/klidboard/a/n;

    iget-object v1, p1, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/a/n;->e:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method
