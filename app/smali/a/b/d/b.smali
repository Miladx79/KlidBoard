.class abstract La/b/d/b;
.super La/b/d/a;
.source "AttributeValue.java"


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, La/b/d/a;-><init>()V

    return-void
.end method

.method static b(Ljava/lang/String;)La/b/d/a;
    .locals 2

    new-instance v1, La/b/d/c;

    const-string v0, "stringValue"

    invoke-static {p0, v0}, La/b/c/b;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-direct {v1, v0}, La/b/d/c;-><init>(Ljava/lang/String;)V

    return-object v1
.end method


# virtual methods
.method abstract a()Ljava/lang/String;
.end method
