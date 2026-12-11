.class public final enum Lcom/google/a/a/b/x;
.super Ljava/lang/Enum;
.source "GenericData.java"


# static fields
.field public static final enum a:Lcom/google/a/a/b/x;

.field private static final synthetic b:[Lcom/google/a/a/b/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v2, 0x0

    new-instance v0, Lcom/google/a/a/b/x;

    const-string v1, "IGNORE_CASE"

    invoke-direct {v0, v1, v2}, Lcom/google/a/a/b/x;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/google/a/a/b/x;->a:Lcom/google/a/a/b/x;

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/google/a/a/b/x;

    sget-object v1, Lcom/google/a/a/b/x;->a:Lcom/google/a/a/b/x;

    aput-object v1, v0, v2

    sput-object v0, Lcom/google/a/a/b/x;->b:[Lcom/google/a/a/b/x;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/google/a/a/b/x;
    .locals 1

    const-class v0, Lcom/google/a/a/b/x;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/x;

    return-object v0
.end method

.method public static values()[Lcom/google/a/a/b/x;
    .locals 1

    sget-object v0, Lcom/google/a/a/b/x;->b:[Lcom/google/a/a/b/x;

    invoke-virtual {v0}, [Lcom/google/a/a/b/x;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/google/a/a/b/x;

    return-object v0
.end method
