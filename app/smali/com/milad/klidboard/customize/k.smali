.class Lcom/milad/klidboard/customize/k;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/k;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    const/16 v3, 0x3e9

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x13

    if-ge v0, v1, :cond_0

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "android.intent.action.GET_CONTENT"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "image/*"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/customize/k;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-virtual {v1, v0, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->startActivityForResult(Landroid/content/Intent;I)V

    :goto_0
    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v1, "\u0644\u0637\u0641\u0627 \u0627\u0632 \u0639\u06a9\u0633 \u0647\u0627\u06cc \u0633\u0628\u06a9 \u0648 \u0632\u06cc\u0631 2 \u0645\u06af\u0627\u0628\u0627\u06cc\u062a \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f \u062a\u0627 \u0645\u0634\u06a9\u0644\u06cc \u0627\u06cc\u062c\u0627\u062f \u0646\u0634\u0648\u062f."

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void

    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.PICK"

    sget-object v2, Landroid/provider/MediaStore$Images$Media;->EXTERNAL_CONTENT_URI:Landroid/net/Uri;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    iget-object v1, p0, Lcom/milad/klidboard/customize/k;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-virtual {v1, v0, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->startActivityForResult(Landroid/content/Intent;I)V

    goto :goto_0
.end method
