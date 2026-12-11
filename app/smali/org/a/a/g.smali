.class public final Lorg/a/a/g;
.super Lorg/a/a/i;
.source "HttpVersion.java"


# static fields
.field public static final a:Lorg/a/a/g;

.field public static final b:Lorg/a/a/g;

.field public static final c:Lorg/a/a/g;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v3, 0x0

    const/4 v2, 0x1

    new-instance v0, Lorg/a/a/g;

    const/16 v1, 0x9

    invoke-direct {v0, v3, v1}, Lorg/a/a/g;-><init>(II)V

    sput-object v0, Lorg/a/a/g;->a:Lorg/a/a/g;

    new-instance v0, Lorg/a/a/g;

    invoke-direct {v0, v2, v3}, Lorg/a/a/g;-><init>(II)V

    sput-object v0, Lorg/a/a/g;->b:Lorg/a/a/g;

    new-instance v0, Lorg/a/a/g;

    invoke-direct {v0, v2, v2}, Lorg/a/a/g;-><init>(II)V

    sput-object v0, Lorg/a/a/g;->c:Lorg/a/a/g;

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    const-string v0, "HTTP"

    invoke-direct {p0, v0, p1, p2}, Lorg/a/a/i;-><init>(Ljava/lang/String;II)V

    return-void
.end method
