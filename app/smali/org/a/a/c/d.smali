.class public Lorg/a/a/c/d;
.super Ljava/lang/Object;
.source "BasicLineFormatter.java"


# static fields
.field public static final a:Lorg/a/a/c/d;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final b:Lorg/a/a/c/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lorg/a/a/c/d;

    invoke-direct {v0}, Lorg/a/a/c/d;-><init>()V

    sput-object v0, Lorg/a/a/c/d;->a:Lorg/a/a/c/d;

    new-instance v0, Lorg/a/a/c/d;

    invoke-direct {v0}, Lorg/a/a/c/d;-><init>()V

    sput-object v0, Lorg/a/a/c/d;->b:Lorg/a/a/c/d;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method protected a(Lorg/a/a/i;)I
    .locals 1

    invoke-virtual {p1}, Lorg/a/a/i;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, 0x4

    return v0
.end method

.method protected a(Lorg/a/a/e/c;)Lorg/a/a/e/c;
    .locals 1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lorg/a/a/e/c;->a()V

    :goto_0
    return-object p1

    :cond_0
    new-instance p1, Lorg/a/a/e/c;

    const/16 v0, 0x40

    invoke-direct {p1, v0}, Lorg/a/a/e/c;-><init>(I)V

    goto :goto_0
.end method

.method public a(Lorg/a/a/e/c;Lorg/a/a/b;)Lorg/a/a/e/c;
    .locals 1

    const-string v0, "Header"

    invoke-static {p2, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    instance-of v0, p2, Lorg/a/a/a;

    if-eqz v0, :cond_0

    check-cast p2, Lorg/a/a/a;

    invoke-interface {p2}, Lorg/a/a/a;->a()Lorg/a/a/e/c;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    invoke-virtual {p0, p1}, Lorg/a/a/c/d;->a(Lorg/a/a/e/c;)Lorg/a/a/e/c;

    move-result-object v0

    invoke-virtual {p0, v0, p2}, Lorg/a/a/c/d;->b(Lorg/a/a/e/c;Lorg/a/a/b;)V

    goto :goto_0
.end method

.method public a(Lorg/a/a/e/c;Lorg/a/a/i;)Lorg/a/a/e/c;
    .locals 1

    const-string v0, "Protocol version"

    invoke-static {p2, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {p0, p2}, Lorg/a/a/c/d;->a(Lorg/a/a/i;)I

    move-result v0

    if-nez p1, :cond_0

    new-instance p1, Lorg/a/a/e/c;

    invoke-direct {p1, v0}, Lorg/a/a/e/c;-><init>(I)V

    :goto_0
    invoke-virtual {p2}, Lorg/a/a/i;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    const/16 v0, 0x2f

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(C)V

    invoke-virtual {p2}, Lorg/a/a/i;->b()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    const/16 v0, 0x2e

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(C)V

    invoke-virtual {p2}, Lorg/a/a/i;->c()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    return-object p1

    :cond_0
    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(I)V

    goto :goto_0
.end method

.method public a(Lorg/a/a/e/c;Lorg/a/a/k;)Lorg/a/a/e/c;
    .locals 1

    const-string v0, "Status line"

    invoke-static {p2, v0}, Lorg/a/a/e/a;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-virtual {p0, p1}, Lorg/a/a/c/d;->a(Lorg/a/a/e/c;)Lorg/a/a/e/c;

    move-result-object v0

    invoke-virtual {p0, v0, p2}, Lorg/a/a/c/d;->b(Lorg/a/a/e/c;Lorg/a/a/k;)V

    return-object v0
.end method

.method protected b(Lorg/a/a/e/c;Lorg/a/a/b;)V
    .locals 4

    invoke-interface {p2}, Lorg/a/a/b;->b()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p2}, Lorg/a/a/b;->c()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, 0x2

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    add-int/2addr v0, v3

    :cond_0
    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(I)V

    invoke-virtual {p1, v1}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    const-string v0, ": "

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    if-eqz v2, :cond_3

    invoke-virtual {p1}, Lorg/a/a/e/c;->length()I

    move-result v0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(I)V

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v1

    if-ge v0, v1, :cond_3

    invoke-virtual {v2, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v3, 0xd

    if-eq v1, v3, :cond_1

    const/16 v3, 0xa

    if-eq v1, v3, :cond_1

    const/16 v3, 0xc

    if-eq v1, v3, :cond_1

    const/16 v3, 0xb

    if-ne v1, v3, :cond_2

    :cond_1
    const/16 v1, 0x20

    :cond_2
    invoke-virtual {p1, v1}, Lorg/a/a/e/c;->a(C)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return-void
.end method

.method protected b(Lorg/a/a/e/c;Lorg/a/a/k;)V
    .locals 4

    const/16 v3, 0x20

    invoke-interface {p2}, Lorg/a/a/k;->a()Lorg/a/a/i;

    move-result-object v0

    invoke-virtual {p0, v0}, Lorg/a/a/c/d;->a(Lorg/a/a/i;)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    add-int/lit8 v0, v0, 0x3

    add-int/lit8 v0, v0, 0x1

    invoke-interface {p2}, Lorg/a/a/k;->c()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    add-int/2addr v0, v2

    :cond_0
    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(I)V

    invoke-interface {p2}, Lorg/a/a/k;->a()Lorg/a/a/i;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lorg/a/a/c/d;->a(Lorg/a/a/e/c;Lorg/a/a/i;)Lorg/a/a/e/c;

    invoke-virtual {p1, v3}, Lorg/a/a/e/c;->a(C)V

    invoke-interface {p2}, Lorg/a/a/k;->b()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Lorg/a/a/e/c;->a(C)V

    if-eqz v1, :cond_1

    invoke-virtual {p1, v1}, Lorg/a/a/e/c;->a(Ljava/lang/String;)V

    :cond_1
    return-void
.end method
