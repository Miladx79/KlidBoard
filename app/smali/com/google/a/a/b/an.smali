.class final Lcom/google/a/a/b/an;
.super Ljava/lang/Object;
.source "Types.java"

# interfaces
.implements Ljava/lang/Iterable;


# instance fields
.field final synthetic a:Ljava/lang/Object;


# direct methods
.method constructor <init>(Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/b/an;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, Lcom/google/a/a/b/ao;

    invoke-direct {v0, p0}, Lcom/google/a/a/b/ao;-><init>(Lcom/google/a/a/b/an;)V

    return-object v0
.end method
