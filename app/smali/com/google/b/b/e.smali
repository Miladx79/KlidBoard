.class Lcom/google/b/b/e;
.super Lcom/google/b/b/c;
.source "ImmutableList.java"


# instance fields
.field final transient a:I

.field final transient b:I

.field final synthetic c:Lcom/google/b/b/c;


# direct methods
.method constructor <init>(Lcom/google/b/b/c;II)V
    .locals 0

    iput-object p1, p0, Lcom/google/b/b/e;->c:Lcom/google/b/b/c;

    invoke-direct {p0}, Lcom/google/b/b/c;-><init>()V

    iput p2, p0, Lcom/google/b/b/e;->a:I

    iput p3, p0, Lcom/google/b/b/e;->b:I

    return-void
.end method


# virtual methods
.method public a(II)Lcom/google/b/b/c;
    .locals 3

    iget v0, p0, Lcom/google/b/b/e;->b:I

    invoke-static {p1, p2, v0}, Lcom/google/b/a/d;->a(III)V

    iget-object v0, p0, Lcom/google/b/b/e;->c:Lcom/google/b/b/c;

    iget v1, p0, Lcom/google/b/b/e;->a:I

    add-int/2addr v1, p1

    iget v2, p0, Lcom/google/b/b/e;->a:I

    add-int/2addr v2, p2

    invoke-virtual {v0, v1, v2}, Lcom/google/b/b/c;->a(II)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lcom/google/b/b/e;->b:I

    invoke-static {p1, v0}, Lcom/google/b/a/d;->a(II)I

    iget-object v0, p0, Lcom/google/b/b/e;->c:Lcom/google/b/b/c;

    iget v1, p0, Lcom/google/b/b/e;->a:I

    add-int/2addr v1, p1

    invoke-virtual {v0, v1}, Lcom/google/b/b/c;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public synthetic iterator()Ljava/util/Iterator;
    .locals 1

    invoke-super {p0}, Lcom/google/b/b/c;->a()Lcom/google/b/b/k;

    move-result-object v0

    return-object v0
.end method

.method public synthetic listIterator()Ljava/util/ListIterator;
    .locals 1

    invoke-super {p0}, Lcom/google/b/b/c;->c()Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public synthetic listIterator(I)Ljava/util/ListIterator;
    .locals 1

    invoke-super {p0, p1}, Lcom/google/b/b/c;->a(I)Lcom/google/b/b/l;

    move-result-object v0

    return-object v0
.end method

.method public size()I
    .locals 1

    iget v0, p0, Lcom/google/b/b/e;->b:I

    return v0
.end method

.method public synthetic subList(II)Ljava/util/List;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lcom/google/b/b/e;->a(II)Lcom/google/b/b/c;

    move-result-object v0

    return-object v0
.end method
