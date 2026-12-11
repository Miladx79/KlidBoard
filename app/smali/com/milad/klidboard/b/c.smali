.class public final enum Lcom/milad/klidboard/b/c;
.super Ljava/lang/Enum;
.source "ThemeItem.java"


# static fields
.field public static final enum a:Lcom/milad/klidboard/b/c;

.field public static final enum b:Lcom/milad/klidboard/b/c;

.field public static final enum c:Lcom/milad/klidboard/b/c;

.field public static final enum d:Lcom/milad/klidboard/b/c;

.field public static final enum e:Lcom/milad/klidboard/b/c;

.field public static final enum f:Lcom/milad/klidboard/b/c;

.field private static final synthetic g:[Lcom/milad/klidboard/b/c;


# direct methods
.method static constructor <clinit>()V
    .locals 8

    const/4 v7, 0x4

    const/4 v6, 0x3

    const/4 v5, 0x2

    const/4 v4, 0x1

    const/4 v3, 0x0

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "DARK"

    invoke-direct {v0, v1, v3}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->a:Lcom/milad/klidboard/b/c;

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "BACKGROUND"

    invoke-direct {v0, v1, v4}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "KEY_BACKGROUND1"

    invoke-direct {v0, v1, v5}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->c:Lcom/milad/klidboard/b/c;

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "KEY_BACKGROUND2"

    invoke-direct {v0, v1, v6}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->d:Lcom/milad/klidboard/b/c;

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "KEY_PREVIEW_LAYOUT"

    invoke-direct {v0, v1, v7}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->e:Lcom/milad/klidboard/b/c;

    new-instance v0, Lcom/milad/klidboard/b/c;

    const-string v1, "KEY_TEXT_COLOR"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/milad/klidboard/b/c;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/milad/klidboard/b/c;->f:Lcom/milad/klidboard/b/c;

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/milad/klidboard/b/c;

    sget-object v1, Lcom/milad/klidboard/b/c;->a:Lcom/milad/klidboard/b/c;

    aput-object v1, v0, v3

    sget-object v1, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    aput-object v1, v0, v4

    sget-object v1, Lcom/milad/klidboard/b/c;->c:Lcom/milad/klidboard/b/c;

    aput-object v1, v0, v5

    sget-object v1, Lcom/milad/klidboard/b/c;->d:Lcom/milad/klidboard/b/c;

    aput-object v1, v0, v6

    sget-object v1, Lcom/milad/klidboard/b/c;->e:Lcom/milad/klidboard/b/c;

    aput-object v1, v0, v7

    const/4 v1, 0x5

    sget-object v2, Lcom/milad/klidboard/b/c;->f:Lcom/milad/klidboard/b/c;

    aput-object v2, v0, v1

    sput-object v0, Lcom/milad/klidboard/b/c;->g:[Lcom/milad/klidboard/b/c;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/milad/klidboard/b/c;
    .locals 1

    const-class v0, Lcom/milad/klidboard/b/c;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/b/c;

    return-object v0
.end method

.method public static values()[Lcom/milad/klidboard/b/c;
    .locals 4

    const/4 v3, 0x0

    sget-object v0, Lcom/milad/klidboard/b/c;->g:[Lcom/milad/klidboard/b/c;

    array-length v1, v0

    new-array v2, v1, [Lcom/milad/klidboard/b/c;

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method
