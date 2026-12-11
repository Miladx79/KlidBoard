.class final La/b/d/a/d;
.super La/b/d/a/b;
.source "ExportComponent.java"


# instance fields
.field private final a:La/b/d/a/e;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, La/b/d/a/b;-><init>()V

    invoke-static {}, La/b/d/a/e;->a()La/b/d/a/e;

    move-result-object v0

    iput-object v0, p0, La/b/d/a/d;->a:La/b/d/a/e;

    return-void
.end method

.method synthetic constructor <init>(La/b/d/a/c;)V
    .locals 0

    invoke-direct {p0}, La/b/d/a/d;-><init>()V

    return-void
.end method


# virtual methods
.method public b()La/b/d/a/e;
    .locals 1

    iget-object v0, p0, La/b/d/a/d;->a:La/b/d/a/e;

    return-object v0
.end method
