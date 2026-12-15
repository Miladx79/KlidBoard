.class public Lcom/milad/klidboard/cb/EditDialog;
.super Landroid/app/Activity;
.source "EditDialog.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/cb/EditDialog;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 7

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    # KlidBoard 3.15: modern dialog
    invoke-static {p0}, Lcom/milad/klidboard/modern/ModernDialogs;->clipEdit(Landroid/app/Activity;)V

    return-void

    # KlidBoard-modern: opened without data -> just close instead of crashing
    invoke-virtual {p0}, Lcom/milad/klidboard/cb/EditDialog;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :km_has_extras

    invoke-virtual {p0}, Lcom/milad/klidboard/cb/EditDialog;->finish()V

    return-void

    :km_has_extras
    const v0, 0x7f030009

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/cb/EditDialog;->setContentView(I)V

    const v0, 0x7f0d0075

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/cb/EditDialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    const v1, 0x7f0d0076

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/cb/EditDialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    const v2, 0x7f0d0077

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/cb/EditDialog;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/Button;

    invoke-virtual {p0}, Lcom/milad/klidboard/cb/EditDialog;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v3

    const-string v4, "number"

    invoke-virtual {v3, v4}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v3

    const/4 v4, -0x1

    if-eq v3, v4, :cond_0

    sget-object v4, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v5, "ClipBoard"

    const/4 v6, 0x0

    invoke-virtual {v4, v5, v6}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v4

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "cp_"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, ""

    invoke-interface {v4, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    new-instance v4, Lcom/milad/klidboard/cb/o;

    invoke-direct {v4, p0}, Lcom/milad/klidboard/cb/o;-><init>(Lcom/milad/klidboard/cb/EditDialog;)V

    invoke-virtual {v1, v4}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v1, Lcom/milad/klidboard/cb/p;

    invoke-direct {v1, p0, v3, v0}, Lcom/milad/klidboard/cb/p;-><init>(Lcom/milad/klidboard/cb/EditDialog;ILandroid/widget/EditText;)V

    invoke-virtual {v2, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :goto_0
    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/milad/klidboard/cb/EditDialog;->finish()V

    goto :goto_0
.end method
