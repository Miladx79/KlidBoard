.class Lcom/milad/klidboard/q;
.super Ljava/lang/Object;
.source "KlidBoardMain.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardMain;

.field private final synthetic b:I


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardMain;I)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/q;->a:Lcom/milad/klidboard/KlidBoardMain;

    iput p2, p0, Lcom/milad/klidboard/q;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/q;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/q;->b:I

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->setSelection(II)Z

    return-void
.end method
