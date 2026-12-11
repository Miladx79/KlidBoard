.class final La/b/d/al;
.super La/b/d/aj;
.source "TraceComponent.java"


# instance fields
.field private final a:La/b/d/a/b;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, La/b/d/aj;-><init>()V

    invoke-static {}, La/b/d/a/b;->a()La/b/d/a/b;

    move-result-object v0

    iput-object v0, p0, La/b/d/al;->a:La/b/d/a/b;

    return-void
.end method

.method synthetic constructor <init>(La/b/d/ak;)V
    .locals 0

    invoke-direct {p0}, La/b/d/al;-><init>()V

    return-void
.end method


# virtual methods
.method public a()La/b/d/aq;
    .locals 1

    invoke-static {}, La/b/d/aq;->a()La/b/d/aq;

    move-result-object v0

    return-object v0
.end method

.method public b()La/b/d/a/b;
    .locals 1

    iget-object v0, p0, La/b/d/al;->a:La/b/d/a/b;

    return-object v0
.end method
