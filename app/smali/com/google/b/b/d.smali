.class Lcom/google/b/b/d;
.super Lcom/google/b/b/a;
.source "ImmutableList.java"


# instance fields
.field private final a:Lcom/google/b/b/c;


# direct methods
.method constructor <init>(Lcom/google/b/b/c;I)V
    .locals 1

    invoke-virtual {p1}, Lcom/google/b/b/c;->size()I

    move-result v0

    invoke-direct {p0, v0, p2}, Lcom/google/b/b/a;-><init>(II)V

    iput-object p1, p0, Lcom/google/b/b/d;->a:Lcom/google/b/b/c;

    return-void
.end method


# virtual methods
.method protected a(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/google/b/b/d;->a:Lcom/google/b/b/c;

    invoke-virtual {v0, p1}, Lcom/google/b/b/c;->get(I)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
