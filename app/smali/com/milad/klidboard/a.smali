.class Lcom/milad/klidboard/a;
.super Ljava/lang/Object;
.source "AppDialog.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/AppDialog;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/AppDialog;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "bazaar://details?id="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v2}, Lcom/milad/klidboard/AppDialog;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/AppDialog;->startActivity(Landroid/content/Intent;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0xe

    if-lt v0, v1, :cond_0

    const-string v0, "package:com.milad.klidboard"

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.intent.action.UNINSTALL_PACKAGE"

    invoke-direct {v1, v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/AppDialog;->startActivity(Landroid/content/Intent;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    const-string v1, "\u0644\u0637\u0641\u0627 \u0628\u0631\u0646\u0627\u0645\u0647 \u0631\u0627 \u0644\u063a\u0648 \u0646\u0635\u0628 \u06a9\u0646\u06cc\u062f."

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    const-string v1, "\u0633\u067e\u0633 \u0686\u0646\u062f \u0644\u062d\u0638\u0647 \u0635\u0628\u0631 \u06a9\u0646\u06cc\u062f \u062a\u0627 \u06a9\u0644\u06cc\u062f \u0646\u0635\u0628 \u062f\u0631 \u0627\u067e\u0644\u06cc\u06a9\u06cc\u0634\u0646 \u0628\u0627\u0632\u0627\u0631 \u0638\u0627\u0647\u0631 \u06af\u0631\u062f\u062f."

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v0}, Lcom/milad/klidboard/AppDialog;->finish()V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-static {v0}, Lcom/milad/klidboard/AppDialog;->a(Lcom/milad/klidboard/AppDialog;)V

    iget-object v0, p0, Lcom/milad/klidboard/a;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v0}, Lcom/milad/klidboard/AppDialog;->finish()V

    goto :goto_0
.end method
