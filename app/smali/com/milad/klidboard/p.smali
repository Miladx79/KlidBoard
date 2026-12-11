.class Lcom/milad/klidboard/p;
.super Ljava/util/TimerTask;
.source "KlidBoardMain.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/p;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/p;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->g()V

    return-void
.end method
