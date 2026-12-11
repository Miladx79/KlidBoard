.class public final La/b/d/p;
.super La/b/d/ab;
.source "BlankSpan.java"


# static fields
.field public static final a:La/b/d/p;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, La/b/d/p;

    invoke-direct {v0}, La/b/d/p;-><init>()V

    sput-object v0, La/b/d/p;->a:La/b/d/p;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    sget-object v0, La/b/d/af;->a:La/b/d/af;

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, La/b/d/ab;-><init>(La/b/d/af;Ljava/util/EnumSet;)V

    return-void
.end method


# virtual methods
.method public a(La/b/d/t;)V
    .locals 1

    const-string v0, "options"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a(La/b/d/v;)V
    .locals 1

    const-string v0, "messageEvent"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a(La/b/d/y;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    return-void
.end method

.method public a(Ljava/lang/String;La/b/d/a;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "value"

    invoke-static {p2, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1

    const-string v0, "description"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "attributes"

    invoke-static {p2, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public a(Ljava/util/Map;)V
    .locals 1

    const-string v0, "attributes"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    const-string v0, "BlankSpan"

    return-object v0
.end method
