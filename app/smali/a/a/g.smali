.class La/a/g;
.super Ljava/lang/Object;
.source "Context.java"

# interfaces
.implements La/a/d;


# instance fields
.field final synthetic a:La/a/a;


# direct methods
.method private constructor <init>(La/a/a;)V
    .locals 0

    iput-object p1, p0, La/a/g;->a:La/a/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(La/a/a;La/a/b;)V
    .locals 0

    invoke-direct {p0, p1}, La/a/g;-><init>(La/a/a;)V

    return-void
.end method


# virtual methods
.method public a(La/a/a;)V
    .locals 2

    iget-object v0, p0, La/a/g;->a:La/a/a;

    instance-of v0, v0, La/a/c;

    if-eqz v0, :cond_0

    iget-object v0, p0, La/a/g;->a:La/a/a;

    check-cast v0, La/a/c;

    invoke-virtual {p1}, La/a/a;->f()Ljava/lang/Throwable;

    move-result-object v1

    invoke-virtual {v0, v1}, La/a/c;->a(Ljava/lang/Throwable;)Z

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, La/a/g;->a:La/a/a;

    invoke-virtual {v0}, La/a/a;->g()V

    goto :goto_0
.end method
