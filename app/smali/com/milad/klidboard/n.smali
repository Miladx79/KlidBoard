.class Lcom/milad/klidboard/n;
.super Ljava/lang/Object;
.source "KlidBoardMain.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/n;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    # KlidBoard-modern: onCreateInputView now returns a container (smart bar + keyboard); it sets field b itself
    iget-object v0, p0, Lcom/milad/klidboard/n;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->onInitializeInterface()V

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->onCreateInputView()Landroid/view/View;

    move-result-object v1

    iget-object v2, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v2, :km_no_kb

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->invalidate()V

    :km_no_kb
    if-eqz v1, :km_done

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->setInputView(Landroid/view/View;)V

    :km_done
    return-void
.end method
