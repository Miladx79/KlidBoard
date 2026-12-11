.class Lcom/milad/klidboard/smartbar/f;
.super Ljava/lang/Object;
.source "SmartBarView.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/c;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/c;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/f;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/f;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/c;->b(Lcom/milad/klidboard/smartbar/c;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    const/4 v1, -0x5

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    return-void
.end method
