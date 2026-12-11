.class final enum Lorg/acra/b/n;
.super Ljava/lang/Enum;
.source "MediaCodecListCollector.java"


# static fields
.field public static final enum a:Lorg/acra/b/n;

.field public static final enum b:Lorg/acra/b/n;

.field public static final enum c:Lorg/acra/b/n;

.field public static final enum d:Lorg/acra/b/n;

.field private static final synthetic e:[Lorg/acra/b/n;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const/4 v5, 0x3

    const/4 v4, 0x2

    const/4 v3, 0x1

    const/4 v2, 0x0

    new-instance v0, Lorg/acra/b/n;

    const-string v1, "AVC"

    invoke-direct {v0, v1, v2}, Lorg/acra/b/n;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lorg/acra/b/n;->a:Lorg/acra/b/n;

    new-instance v0, Lorg/acra/b/n;

    const-string v1, "H263"

    invoke-direct {v0, v1, v3}, Lorg/acra/b/n;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lorg/acra/b/n;->b:Lorg/acra/b/n;

    new-instance v0, Lorg/acra/b/n;

    const-string v1, "MPEG4"

    invoke-direct {v0, v1, v4}, Lorg/acra/b/n;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lorg/acra/b/n;->c:Lorg/acra/b/n;

    new-instance v0, Lorg/acra/b/n;

    const-string v1, "AAC"

    invoke-direct {v0, v1, v5}, Lorg/acra/b/n;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lorg/acra/b/n;->d:Lorg/acra/b/n;

    const/4 v0, 0x4

    new-array v0, v0, [Lorg/acra/b/n;

    sget-object v1, Lorg/acra/b/n;->a:Lorg/acra/b/n;

    aput-object v1, v0, v2

    sget-object v1, Lorg/acra/b/n;->b:Lorg/acra/b/n;

    aput-object v1, v0, v3

    sget-object v1, Lorg/acra/b/n;->c:Lorg/acra/b/n;

    aput-object v1, v0, v4

    sget-object v1, Lorg/acra/b/n;->d:Lorg/acra/b/n;

    aput-object v1, v0, v5

    sput-object v0, Lorg/acra/b/n;->e:[Lorg/acra/b/n;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lorg/acra/b/n;
    .locals 1

    const-class v0, Lorg/acra/b/n;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lorg/acra/b/n;

    return-object v0
.end method

.method public static values()[Lorg/acra/b/n;
    .locals 4

    const/4 v3, 0x0

    sget-object v0, Lorg/acra/b/n;->e:[Lorg/acra/b/n;

    array-length v1, v0

    new-array v2, v1, [Lorg/acra/b/n;

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method
