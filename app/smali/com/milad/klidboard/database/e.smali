.class Lcom/milad/klidboard/database/e;
.super Ljava/lang/Object;
.source "WordDB.java"

# interfaces
.implements Ljava/util/Comparator;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/database/c;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/database/c;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/database/e;->a:Lcom/milad/klidboard/database/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/milad/klidboard/database/d;Lcom/milad/klidboard/database/d;)I
    .locals 2

    invoke-virtual {p2}, Lcom/milad/klidboard/database/d;->a()I

    move-result v0

    invoke-virtual {p1}, Lcom/milad/klidboard/database/d;->a()I

    move-result v1

    sub-int/2addr v0, v1

    return v0
.end method

.method public synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 1

    check-cast p1, Lcom/milad/klidboard/database/d;

    check-cast p2, Lcom/milad/klidboard/database/d;

    invoke-virtual {p0, p1, p2}, Lcom/milad/klidboard/database/e;->a(Lcom/milad/klidboard/database/d;Lcom/milad/klidboard/database/d;)I

    move-result v0

    return v0
.end method
