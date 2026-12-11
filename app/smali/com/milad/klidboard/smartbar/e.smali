.class Lcom/milad/klidboard/smartbar/e;
.super Ljava/lang/Object;
.source "SmartBarView.java"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/c;

.field private final synthetic b:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/e;->a:Lcom/milad/klidboard/smartbar/c;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/e;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 5

    const/4 v4, 0x0

    new-instance v0, Ljava/lang/StringBuilder;

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-interface {v1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/e;->a:Lcom/milad/klidboard/smartbar/c;

    iget-object v1, v1, Lcom/milad/klidboard/smartbar/c;->d:Lcom/milad/klidboard/database/c;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/database/c;->b(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/e;->b:Lcom/milad/klidboard/KlidBoardMain;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\'"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "\' \u062d\u0630\u0641 \u0634\u062f"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v4}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    :try_start_0
    iget-object v1, p0, Lcom/milad/klidboard/smartbar/e;->a:Lcom/milad/klidboard/smartbar/c;

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/e;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-static {v3}, Lcom/milad/klidboard/smartbar/c;->a(Lcom/milad/klidboard/smartbar/c;)I

    move-result v3

    invoke-virtual {v0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/smartbar/c;->setGuessWithChars(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    const/4 v0, 0x1

    return v0

    :catch_0
    move-exception v0

    goto :goto_0
.end method
