.class public final enum La/b/d/aa;
.super Ljava/lang/Enum;
.source "NetworkEvent.java"


# static fields
.field public static final enum a:La/b/d/aa;

.field public static final enum b:La/b/d/aa;

.field private static final synthetic c:[La/b/d/aa;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v3, 0x1

    const/4 v2, 0x0

    new-instance v0, La/b/d/aa;

    const-string v1, "SENT"

    invoke-direct {v0, v1, v2}, La/b/d/aa;-><init>(Ljava/lang/String;I)V

    sput-object v0, La/b/d/aa;->a:La/b/d/aa;

    new-instance v0, La/b/d/aa;

    const-string v1, "RECV"

    invoke-direct {v0, v1, v3}, La/b/d/aa;-><init>(Ljava/lang/String;I)V

    sput-object v0, La/b/d/aa;->b:La/b/d/aa;

    const/4 v0, 0x2

    new-array v0, v0, [La/b/d/aa;

    sget-object v1, La/b/d/aa;->a:La/b/d/aa;

    aput-object v1, v0, v2

    sget-object v1, La/b/d/aa;->b:La/b/d/aa;

    aput-object v1, v0, v3

    sput-object v0, La/b/d/aa;->c:[La/b/d/aa;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La/b/d/aa;
    .locals 1

    const-class v0, La/b/d/aa;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, La/b/d/aa;

    return-object v0
.end method

.method public static values()[La/b/d/aa;
    .locals 1

    sget-object v0, La/b/d/aa;->c:[La/b/d/aa;

    invoke-virtual {v0}, [La/b/d/aa;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [La/b/d/aa;

    return-object v0
.end method
