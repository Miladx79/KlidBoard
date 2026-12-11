.class public Lorg/a/a/c/e;
.super Ljava/lang/Object;
.source "BasicStatusLine.java"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Cloneable;
.implements Lorg/a/a/k;


# instance fields
.field private final a:Lorg/a/a/i;

.field private final b:I

.field private final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lorg/a/a/i;ILjava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Version"

    invoke-static {p1, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/a/a/i;

    iput-object v0, p0, Lorg/a/a/c/e;->a:Lorg/a/a/i;

    const-string v0, "Status code"

    invoke-static {p2, v0}, Lorg/a/a/e/a;->a(ILjava/lang/String;)I

    move-result v0

    iput v0, p0, Lorg/a/a/c/e;->b:I

    iput-object p3, p0, Lorg/a/a/c/e;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Lorg/a/a/i;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/e;->a:Lorg/a/a/i;

    return-object v0
.end method

.method public b()I
    .locals 1

    iget v0, p0, Lorg/a/a/c/e;->b:I

    return v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/e;->c:Ljava/lang/String;

    return-object v0
.end method

.method public clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    invoke-super {p0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    sget-object v0, Lorg/a/a/c/d;->b:Lorg/a/a/c/d;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p0}, Lorg/a/a/c/d;->a(Lorg/a/a/e/c;Lorg/a/a/k;)Lorg/a/a/e/c;

    move-result-object v0

    invoke-virtual {v0}, Lorg/a/a/e/c;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
