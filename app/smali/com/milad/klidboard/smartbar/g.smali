.class Lcom/milad/klidboard/smartbar/g;
.super Ljava/lang/Object;
.source "SmartBarView.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/c;

.field private final synthetic b:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/c;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/g;->a:Lcom/milad/klidboard/smartbar/c;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/g;->b:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/g;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/c;->b(Lcom/milad/klidboard/smartbar/c;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/milad/klidboard/smartbar/g;->b:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v2, " "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    return-void
.end method
