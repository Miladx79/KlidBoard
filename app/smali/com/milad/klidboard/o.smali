.class Lcom/milad/klidboard/o;
.super Ljava/util/TimerTask;
.source "KlidBoardMain.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardOld;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardOld;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/o;->a:Lcom/milad/klidboard/KlidBoardOld;

    invoke-direct {p0}, Ljava/util/TimerTask;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/o;->a:Lcom/milad/klidboard/KlidBoardOld;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardOld;->g()V

    return-void
.end method
