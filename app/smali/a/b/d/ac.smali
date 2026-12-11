.class public final enum La/b/d/ac;
.super Ljava/lang/Enum;
.source "Span.java"


# static fields
.field public static final enum a:La/b/d/ac;

.field private static final synthetic b:[La/b/d/ac;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v2, 0x0

    new-instance v0, La/b/d/ac;

    const-string v1, "RECORD_EVENTS"

    invoke-direct {v0, v1, v2}, La/b/d/ac;-><init>(Ljava/lang/String;I)V

    sput-object v0, La/b/d/ac;->a:La/b/d/ac;

    const/4 v0, 0x1

    new-array v0, v0, [La/b/d/ac;

    sget-object v1, La/b/d/ac;->a:La/b/d/ac;

    aput-object v1, v0, v2

    sput-object v0, La/b/d/ac;->b:[La/b/d/ac;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)La/b/d/ac;
    .locals 1

    const-class v0, La/b/d/ac;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object v0

    check-cast v0, La/b/d/ac;

    return-object v0
.end method

.method public static values()[La/b/d/ac;
    .locals 1

    sget-object v0, La/b/d/ac;->b:[La/b/d/ac;

    invoke-virtual {v0}, [La/b/d/ac;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [La/b/d/ac;

    return-object v0
.end method
