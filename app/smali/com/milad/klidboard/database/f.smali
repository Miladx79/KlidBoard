.class Lcom/milad/klidboard/database/f;
.super Ljava/lang/Object;
.source "WordDBDelete.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/database/WordDBDelete;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/database/WordDBDelete;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/database/f;->a:Lcom/milad/klidboard/database/WordDBDelete;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/database/f;->a:Lcom/milad/klidboard/database/WordDBDelete;

    const-string v1, "worddb.db"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/database/WordDBDelete;->deleteDatabase(Ljava/lang/String;)Z

    iget-object v0, p0, Lcom/milad/klidboard/database/f;->a:Lcom/milad/klidboard/database/WordDBDelete;

    const-string v1, "\u062d\u0630\u0641 \u0634\u062f"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/database/f;->a:Lcom/milad/klidboard/database/WordDBDelete;

    invoke-virtual {v0}, Lcom/milad/klidboard/database/WordDBDelete;->finish()V

    return-void
.end method
