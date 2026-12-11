.class final Lcom/google/a/a/b/n;
.super Ljava/lang/Object;
.source "DataMap.java"

# interfaces
.implements Ljava/util/Map$Entry;


# instance fields
.field final synthetic a:Lcom/google/a/a/b/m;

.field private b:Ljava/lang/Object;

.field private final c:Lcom/google/a/a/b/t;


# direct methods
.method constructor <init>(Lcom/google/a/a/b/m;Lcom/google/a/a/b/t;Ljava/lang/Object;)V
    .locals 1

    iput-object p1, p0, Lcom/google/a/a/b/n;->a:Lcom/google/a/a/b/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/google/a/a/b/n;->c:Lcom/google/a/a/b/t;

    invoke-static {p3}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/b/n;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lcom/google/a/a/b/n;->c:Lcom/google/a/a/b/t;

    invoke-virtual {v0}, Lcom/google/a/a/b/t;->b()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/google/a/a/b/n;->a:Lcom/google/a/a/b/m;

    iget-object v1, v1, Lcom/google/a/a/b/m;->b:Lcom/google/a/a/b/j;

    invoke-virtual {v1}, Lcom/google/a/a/b/j;->a()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-ne p0, p1, :cond_1

    :cond_0
    :goto_0
    return v0

    :cond_1
    instance-of v2, p1, Ljava/util/Map$Entry;

    if-nez v2, :cond_2

    move v0, v1

    goto :goto_0

    :cond_2
    check-cast p1, Ljava/util/Map$Entry;

    invoke-virtual {p0}, Lcom/google/a/a/b/n;->a()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Lcom/google/a/a/b/n;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_3
    move v0, v1

    goto :goto_0
.end method

.method public synthetic getKey()Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, Lcom/google/a/a/b/n;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/b/n;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    invoke-virtual {p0}, Lcom/google/a/a/b/n;->a()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    invoke-virtual {p0}, Lcom/google/a/a/b/n;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    xor-int/2addr v0, v1

    return v0
.end method

.method public setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/google/a/a/b/n;->b:Ljava/lang/Object;

    invoke-static {p1}, Lcom/google/a/a/b/ag;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, p0, Lcom/google/a/a/b/n;->b:Ljava/lang/Object;

    iget-object v1, p0, Lcom/google/a/a/b/n;->c:Lcom/google/a/a/b/t;

    iget-object v2, p0, Lcom/google/a/a/b/n;->a:Lcom/google/a/a/b/m;

    iget-object v2, v2, Lcom/google/a/a/b/m;->a:Ljava/lang/Object;

    invoke-virtual {v1, v2, p1}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method
