.class Lcom/milad/klidboard/cb/h;
.super Ljava/lang/Object;
.source "CPControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/b;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/h;->a:Lcom/milad/klidboard/cb/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 8

    const/4 v1, 0x1

    const/4 v7, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/cb/h;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ListView;->getAdapter()Landroid/widget/ListAdapter;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/cb/j;

    iget-object v2, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v3, "ClipBoard"

    invoke-virtual {v0, v3, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move v0, v1

    :goto_0
    const/16 v5, 0x64

    if-le v0, v5, :cond_0

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    :goto_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v1, v0, :cond_2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/cb/h;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->b(Lcom/milad/klidboard/cb/b;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062d\u0630\u0641 \u0634\u062f\u0646\u062f!"

    invoke-static {v0, v1, v7}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/cb/h;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->d(Lcom/milad/klidboard/cb/b;)V

    return-void

    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "cp_"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, ""

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "cp_"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v0, v1, -0x1

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1
.end method
