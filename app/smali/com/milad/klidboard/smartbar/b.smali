.class Lcom/milad/klidboard/smartbar/b;
.super Ljava/lang/Object;
.source "SavedTextView.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/SavedTextView;

.field private final synthetic b:Ljava/util/ArrayList;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/SavedTextView;Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/b;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/b;->b:Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/b;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/database/b;

    iget-object v0, v0, Lcom/milad/klidboard/database/b;->b:Ljava/lang/String;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/b;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v1

    iget-object v1, v1, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/b;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0627\u0644\u06cc!"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_0
.end method
