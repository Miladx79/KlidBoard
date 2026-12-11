.class final La/b/d/c/c;
.super La/b/d/c/a;
.source "TextFormat.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/c/a;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(La/b/d/c/b;)V
    .locals 0

    invoke-direct {p0}, La/b/d/c/c;-><init>()V

    return-void
.end method


# virtual methods
.method public a(La/b/d/af;Ljava/lang/Object;La/b/d/c/d;)V
    .locals 1

    const-string v0, "spanContext"

    invoke-static {p1, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "carrier"

    invoke-static {p2, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "setter"

    invoke-static {p3, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
