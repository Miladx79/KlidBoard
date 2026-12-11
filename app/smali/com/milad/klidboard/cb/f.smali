.class Lcom/milad/klidboard/cb/f;
.super Ljava/lang/Object;
.source "CPControl.java"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/b;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/f;->a:Lcom/milad/klidboard/cb/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLongClick(Landroid/view/View;)Z
    .locals 6

    const/4 v1, 0x1

    const/4 v5, 0x0

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v2, "ClipBoard"

    invoke-virtual {v0, v2, v5}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    move v0, v1

    :goto_0
    const/16 v3, 0x64

    if-le v0, v3, :cond_0

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/cb/f;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->c(Lcom/milad/klidboard/cb/b;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/f;->a:Lcom/milad/klidboard/cb/b;

    invoke-static {v0}, Lcom/milad/klidboard/cb/b;->b(Lcom/milad/klidboard/cb/b;)Landroid/content/Context;

    move-result-object v0

    const-string v2, "\u062d\u0630\u0641 \u0634\u062f\u0646\u062f!"

    invoke-static {v0, v2, v5}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return v1

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "cp_"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, ""

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method
