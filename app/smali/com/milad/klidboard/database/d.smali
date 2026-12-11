.class Lcom/milad/klidboard/database/d;
.super Ljava/lang/Object;
.source "WordDB.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/database/c;

.field private b:Ljava/lang/String;

.field private c:I


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/database/c;Ljava/lang/String;I)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/database/d;->a:Lcom/milad/klidboard/database/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/milad/klidboard/database/d;->b:Ljava/lang/String;

    iput p3, p0, Lcom/milad/klidboard/database/d;->c:I

    return-void
.end method


# virtual methods
.method a()I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/database/d;->c:I

    return v0
.end method

.method b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/database/d;->b:Ljava/lang/String;

    return-object v0
.end method
