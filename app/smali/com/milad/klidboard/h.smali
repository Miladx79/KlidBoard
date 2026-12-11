.class Lcom/milad/klidboard/h;
.super Ljava/lang/Object;
.source "KeyController.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/e;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/e;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/h;->a:Lcom/milad/klidboard/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/h;->a:Lcom/milad/klidboard/e;

    invoke-static {v0}, Lcom/milad/klidboard/e;->a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/h;->a:Lcom/milad/klidboard/e;

    iget-object v1, v1, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v2, 0x7f080009

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    return-void
.end method
