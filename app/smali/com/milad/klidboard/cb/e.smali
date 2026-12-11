.class Lcom/milad/klidboard/cb/e;
.super Ljava/lang/Object;
.source "CPControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/b;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/e;->a:Lcom/milad/klidboard/cb/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/cb/e;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->b(Lcom/milad/klidboard/cb/b;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u0628\u0631\u0627\u06cc \u067e\u0627\u06a9 \u0634\u062f\u0646 \u06a9\u0644\u06cc\u062f \u0631\u0627 \u0646\u06af\u0647 \u062f\u0627\u0631\u06cc\u062f"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method
