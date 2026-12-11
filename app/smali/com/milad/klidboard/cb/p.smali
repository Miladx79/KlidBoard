.class Lcom/milad/klidboard/cb/p;
.super Ljava/lang/Object;
.source "EditDialog.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/EditDialog;

.field private final synthetic b:I

.field private final synthetic c:Landroid/widget/EditText;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/EditDialog;ILandroid/widget/EditText;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/p;->a:Lcom/milad/klidboard/cb/EditDialog;

    iput p2, p0, Lcom/milad/klidboard/cb/p;->b:I

    iput-object p3, p0, Lcom/milad/klidboard/cb/p;->c:Landroid/widget/EditText;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v1, "ClipBoard"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "cp_"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, Lcom/milad/klidboard/cb/p;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/milad/klidboard/cb/p;->c:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-interface {v2}, Landroid/text/Editable;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/cb/p;->a:Lcom/milad/klidboard/cb/EditDialog;

    invoke-virtual {v0}, Lcom/milad/klidboard/cb/EditDialog;->finish()V

    return-void
.end method
