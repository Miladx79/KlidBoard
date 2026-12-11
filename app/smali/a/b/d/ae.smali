.class final La/b/d/ae;
.super La/b/d/ad;
.source "SpanBuilder.java"


# direct methods
.method private constructor <init>(Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, La/b/d/ad;-><init>()V

    const-string v0, "name"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method static a(Ljava/lang/String;La/b/d/ab;)La/b/d/ae;
    .locals 1

    new-instance v0, La/b/d/ae;

    invoke-direct {v0, p0}, La/b/d/ae;-><init>(Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public a()La/b/d/ab;
    .locals 1

    sget-object v0, La/b/d/p;->a:La/b/d/p;

    return-object v0
.end method

.method public a(Z)La/b/d/ad;
    .locals 0

    return-object p0
.end method
