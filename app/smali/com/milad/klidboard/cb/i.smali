.class Lcom/milad/klidboard/cb/i;
.super Ljava/lang/Object;
.source "CPControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/b;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    const/4 v1, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, 0x1

    move v2, v1

    move v1, v0

    :goto_0
    iget-object v0, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/cb/j;

    invoke-virtual {v0}, Lcom/milad/klidboard/cb/j;->getCount()I

    move-result v0

    if-le v1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/cb/b;->a(I)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/cb/j;

    invoke-virtual {v0}, Lcom/milad/klidboard/cb/j;->notifyDataSetChanged()V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/cb/i;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v1, 0x1

    move v2, v1

    move v1, v0

    goto :goto_0
.end method
