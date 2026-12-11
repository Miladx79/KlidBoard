.class Landroid/support/v4/d/d;
.super Landroid/support/v4/d/i;
.source "ArraySet.java"


# instance fields
.field final synthetic a:Landroid/support/v4/d/c;


# direct methods
.method constructor <init>(Landroid/support/v4/d/c;)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-direct {p0}, Landroid/support/v4/d/i;-><init>()V

    return-void
.end method


# virtual methods
.method protected a()I
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    iget v0, v0, Landroid/support/v4/d/c;->h:I

    return v0
.end method

.method protected a(Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-virtual {v0, p1}, Landroid/support/v4/d/c;->a(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method protected a(II)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    iget-object v0, v0, Landroid/support/v4/d/c;->g:[Ljava/lang/Object;

    aget-object v0, v0, p1

    return-object v0
.end method

.method protected a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not a map"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method protected a(I)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-virtual {v0, p1}, Landroid/support/v4/d/c;->c(I)Ljava/lang/Object;

    return-void
.end method

.method protected a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-virtual {v0, p1}, Landroid/support/v4/d/c;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method protected b(Ljava/lang/Object;)I
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-virtual {v0, p1}, Landroid/support/v4/d/c;->a(Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method protected b()Ljava/util/Map;
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "not a map"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method protected c()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/d/d;->a:Landroid/support/v4/d/c;

    invoke-virtual {v0}, Landroid/support/v4/d/c;->clear()V

    return-void
.end method
