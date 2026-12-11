.class public Lcom/milad/klidboard/AppDialog;
.super Landroid/app/Activity;
.source "AppDialog.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method private a()V
    .locals 3

    const-string v0, "\u0644\u0637\u0641\u0627 \u0645\u0627\u0631\u06a9\u062a \u0628\u0627\u0632\u0627\u0631 \u0631\u0627 \u0646\u0635\u0628 \u06a9\u0646\u06cc\u062f."

    const/4 v1, 0x1

    invoke-static {p0, v0, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    const-string v2, "http://cafebazaar.ir/"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/AppDialog;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/AppDialog;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/AppDialog;->a()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/AppDialog;->getIntent()Landroid/content/Intent;

    move-result-object v1

    const-string v2, "er"

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\u062e\u0637\u0627\u06cc \u0631\u0627\u0647 \u0627\u0646\u062f\u0627\u0632\u06cc (\u06a9\u062f "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ")"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u0628\u0647 \u0646\u0638\u0631 \u0645\u06cc\u0631\u0633\u062f \u0628\u0631\u0646\u0627\u0645\u0647 \u0627\u0632 \u0645\u0646\u0628\u0639\u06cc \u0628\u0647 \u062c\u0632 \u06a9\u0627\u0641\u0647 \u0628\u0627\u0632\u0627\u0631 \u062f\u0631\u06cc\u0627\u0641\u062a \u0648 \u0646\u0635\u0628 \u0634\u062f\u0647 \u0627\u0633\u062a.\n\u0628\u0627 \u062a\u0646\u0647\u0627 \u06cc\u06a9 \u0628\u0627\u0631 \u062a\u0647\u06cc\u0647 \u0627\u0632 \u0628\u0627\u0632\u0627\u0631 \u0645\u06cc\u062a\u0648\u0627\u0646\u06cc\u062f \u062a\u0645\u0627\u0645\u06cc \u0627\u067e\u062f\u06cc\u062a \u0647\u0627 \u0631\u0627 \u0628\u0647 \u0631\u0627\u06cc\u06af\u0627\u0646 \u0648 \u0628\u0631\u0627\u06cc \u0647\u0645\u06cc\u0634\u0647 \u062f\u0631\u06cc\u0627\u0641\u062a \u06a9\u0646\u06cc\u062f.\n\n\n\u0628\u0631\u0627\u06cc \u062d\u0644 \u0645\u0634\u06a9\u0644 \u0644\u0637\u0641\u0627 \u0645\u0631\u0627\u062d\u0644 \u0632\u06cc\u0631 \u0631\u0627 \u062f\u0646\u0628\u0627\u0644 \u06a9\u0646\u06cc\u062f:\n1-\u06a9\u0644\u06cc\u062f \u062f\u0627\u0646\u0644\u0648\u062f \u0646\u0633\u062e\u0647 \u0627\u0635\u0644\u06cc \u0631\u0627 \u0644\u0645\u0633 \u06a9\u0646\u06cc\u062f.\n2-\u067e\u0646\u062c\u0631\u0647 \u0627\u06cc \u0628\u0627 \u0639\u0646\u0648\u0627\u0646 \u0644\u063a\u0648 \u0646\u0635\u0628 \u0646\u0645\u0627\u06cc\u0634 \u062f\u0627\u062f\u0647 \u0645\u06cc\u0634\u0648\u062f.Klid Board \u0631\u0627 \u062d\u0630\u0641 \u06a9\u0646\u06cc\u062f.\n3-\u062f\u0631 \u0635\u0641\u062d\u0647 \u0628\u0627\u0632\u0634\u062f\u0647 \u0627\u0632 \u06a9\u0627\u0641\u0647 \u0628\u0627\u0632\u0627\u0631 \u06a9\u0644\u06cc\u062f \u0646\u0635\u0628 \u0631\u0627 \u0644\u0645\u0633 \u06a9\u0646\u06cc\u062f \u0648 \u0645\u0631\u0627\u062d\u0644 \u0646\u0635\u0628 \u0631\u0627 \u0637\u06cc \u06a9\u0646\u06cc\u062f.\n"

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u062f\u0627\u0646\u0644\u0648\u062f \u0646\u0633\u062e\u0647 \u0627\u0635\u0644\u06cc"

    new-instance v2, Lcom/milad/klidboard/a;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/a;-><init>(Lcom/milad/klidboard/AppDialog;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNeutralButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u062a\u0639\u0648\u06cc\u0636 \u06a9\u06cc\u0628\u0648\u0631\u062f"

    new-instance v2, Lcom/milad/klidboard/b;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/b;-><init>(Lcom/milad/klidboard/AppDialog;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    new-instance v1, Lcom/milad/klidboard/c;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/c;-><init>(Lcom/milad/klidboard/AppDialog;)V

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    invoke-static {v0}, Lcom/milad/klidboard/modern/Lang;->bShow(Landroid/app/AlertDialog$Builder;)Landroid/app/AlertDialog;

    return-void
.end method
