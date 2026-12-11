.class public Lorg/a/a/c/b;
.super Ljava/lang/Object;
.source "BasicHeader.java"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Cloneable;
.implements Lorg/a/a/b;


# static fields
.field private static final a:[Lorg/a/a/c;


# instance fields
.field private final b:Ljava/lang/String;

.field private final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    new-array v0, v0, [Lorg/a/a/c;

    sput-object v0, Lorg/a/a/c/b;->a:[Lorg/a/a/c;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "Name"

    invoke-static {p1, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lorg/a/a/c/b;->b:Ljava/lang/String;

    iput-object p2, p0, Lorg/a/a/c/b;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/b;->b:Ljava/lang/String;

    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lorg/a/a/c/b;->c:Ljava/lang/String;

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

    invoke-virtual {v0, v1, p0}, Lorg/a/a/c/d;->a(Lorg/a/a/e/c;Lorg/a/a/b;)Lorg/a/a/e/c;

    move-result-object v0

    invoke-virtual {v0}, Lorg/a/a/e/c;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
