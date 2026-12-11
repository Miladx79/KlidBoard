.class public final La/b/d/ap;
.super Ljava/lang/Object;
.source "TraceOptions.java"


# instance fields
.field private a:B


# direct methods
.method private constructor <init>(B)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-byte p1, p0, La/b/d/ap;->a:B

    return-void
.end method

.method synthetic constructor <init>(BLa/b/d/ao;)V
    .locals 0

    invoke-direct {p0, p1}, La/b/d/ap;-><init>(B)V

    return-void
.end method


# virtual methods
.method public a()La/b/d/an;
    .locals 1

    iget-byte v0, p0, La/b/d/ap;->a:B

    invoke-static {v0}, La/b/d/an;->a(B)La/b/d/an;

    move-result-object v0

    return-object v0
.end method

.method public a(Z)La/b/d/ap;
    .locals 1

    if-eqz p1, :cond_0

    iget-byte v0, p0, La/b/d/ap;->a:B

    or-int/lit8 v0, v0, 0x1

    int-to-byte v0, v0

    iput-byte v0, p0, La/b/d/ap;->a:B

    :goto_0
    return-object p0

    :cond_0
    iget-byte v0, p0, La/b/d/ap;->a:B

    and-int/lit8 v0, v0, -0x2

    int-to-byte v0, v0

    iput-byte v0, p0, La/b/d/ap;->a:B

    goto :goto_0
.end method
