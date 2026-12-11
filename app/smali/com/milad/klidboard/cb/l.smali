.class Lcom/milad/klidboard/cb/l;
.super Ljava/lang/Object;
.source "CPListView.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/j;

.field private final synthetic b:I


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/j;I)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    iput p2, p0, Lcom/milad/klidboard/cb/l;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 7

    const/4 v0, 0x1

    const/4 v6, 0x0

    sget-object v1, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v2, "ClipBoard"

    invoke-virtual {v1, v2, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    move v1, v0

    :goto_0
    const/16 v4, 0x64

    if-le v1, v4, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v1}, Lcom/milad/klidboard/cb/j;->b(Lcom/milad/klidboard/cb/j;)Ljava/util/ArrayList;

    move-result-object v1

    iget v4, p0, Lcom/milad/klidboard/cb/l;->b:I

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move v1, v0

    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v0}, Lcom/milad/klidboard/cb/j;->a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062d\u0630\u0641 \u0634\u062f!"

    invoke-static {v0, v1, v6}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v0}, Lcom/milad/klidboard/cb/j;->c(Lcom/milad/klidboard/cb/j;)Landroid/widget/ListView;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/cb/j;

    iget-object v2, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v2}, Lcom/milad/klidboard/cb/j;->d(Lcom/milad/klidboard/cb/j;)Ljava/util/ArrayList;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v3}, Lcom/milad/klidboard/cb/j;->a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;

    move-result-object v3

    iget-object v4, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v4}, Lcom/milad/klidboard/cb/j;->c(Lcom/milad/klidboard/cb/j;)Landroid/widget/ListView;

    move-result-object v4

    iget-object v5, p0, Lcom/milad/klidboard/cb/l;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v5}, Lcom/milad/klidboard/cb/j;->e(Lcom/milad/klidboard/cb/j;)Lcom/milad/klidboard/cb/b;

    move-result-object v5

    invoke-direct {v1, v2, v3, v4, v5}, Lcom/milad/klidboard/cb/j;-><init>(Ljava/util/ArrayList;Landroid/content/Context;Landroid/widget/ListView;Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void

    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "cp_"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, ""

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v5, "cp_"

    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    add-int/lit8 v0, v1, -0x1

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {v4, v5, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1
.end method
