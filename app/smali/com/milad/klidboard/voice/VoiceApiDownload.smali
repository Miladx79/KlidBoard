.class public Lcom/milad/klidboard/voice/VoiceApiDownload;
.super Landroid/app/Activity;
.source "VoiceApiDownload.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const-string v1, "\u062e\u0637\u0627 \u062f\u0631 \u0631\u0627\u0647 \u0627\u0646\u062f\u0627\u0632\u06cc"

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u0646\u06cc\u0627\u0632 \u0628\u0647 \u0646\u0631\u0645 \u0627\u0641\u0632\u0627\u0631 \u062c\u0627\u0646\u0628\u06cc \u06af\u0648\u06af\u0644 \u062f\u0627\u0631\u062f \u0648 \u0627\u06cc\u0646 \u0646\u0631\u0645 \u0627\u0641\u0632\u0627\u0631 \u0628\u0631 \u0631\u0648\u06cc \u062f\u0633\u062a\u06af\u0627\u0647 \u0634\u0645\u0627 \u0646\u0635\u0628 \u0646\u06cc\u0633\u062a.\n\u0627\u06af\u0631 \u0627\u0646\u062f\u0631\u0648\u06cc\u062f 4.1 \u0628\u0647 \u0628\u0627\u0644\u0627 \u062f\u0627\u0631\u06cc\u062f \u0628\u0631\u0627\u06cc \u062f\u0627\u0646\u0644\u0648\u062f \u0627\u0632 \u06af\u0632\u06cc\u0646\u0647 \u0646\u0633\u062e\u0647 4.1 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f.\n\u0627\u06af\u0631 \u0628\u0639\u062f \u0627\u0632 \u0646\u0635\u0628 \u0646\u0633\u062e\u0647 4.1 \u0628\u0627\u0632 \u0647\u0645 \u0627\u06cc\u0646 \u067e\u06cc\u0627\u0645 \u0631\u0648 \u062f\u0631\u06cc\u0627\u0641\u062a \u06a9\u0631\u062f\u06cc\u062f \u0628\u0627\u06cc\u0633\u062a\u06cc \u0627\u0632 \u0628\u0631\u0646\u0627\u0645\u0647 \u0642\u062f\u06cc\u0645\u06cc \u062a\u0634\u062e\u06cc\u0635 \u0635\u062f\u0627\u06cc \u06af\u0648\u06af\u0644 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f.\u0628\u0631\u0627\u06cc \u0627\u06cc\u0646 \u0645\u0646\u0638\u0648\u0631 \u0634\u0645\u0627 \u0628\u0627\u06cc\u062f \u0627\u067e Voice Search \u0631\u0627 \u0646\u0635\u0628 \u06a9\u0646\u06cc\u062f.\n\u0628\u0647 \u062f\u0644\u06cc\u0644 \u0642\u062f\u06cc\u0645\u06cc \u062a\u0631 \u0628\u0648\u062f\u0646 Voice Search \u0645\u0645\u06a9\u0646 \u0627\u0633\u062a \u062f\u0631 \u0645\u0627\u0631\u06a9\u062a \u0647\u0627 \u067e\u06cc\u062f\u0627 \u0646\u06a9\u0646\u06cc\u062f.\u062f\u0631 \u0627\u06cc\u0646\u062a\u0631\u0646\u062a \u062c\u0633\u062a\u062c\u0648 \u06a9\u0646\u06cc\u062f.\n\n\u0627\u06af\u0631 \u0628\u0627\u0632 \u0647\u0645 \u0645\u0648\u0641\u0642 \u0646\u0634\u062f\u06cc\u062f \u0628\u0647 \u0645\u0627 \u0627\u06cc\u0645\u06cc\u0644 \u0628\u0632\u0646\u06cc\u062f."

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u062f\u0627\u0646\u0644\u0648\u062f \u0646\u0633\u062e\u0647 4.1"

    new-instance v2, Lcom/milad/klidboard/voice/a;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/voice/a;-><init>(Lcom/milad/klidboard/voice/VoiceApiDownload;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const-string v1, "\u062f\u0627\u0646\u0644\u0648\u062f Voice Search"

    new-instance v2, Lcom/milad/klidboard/voice/b;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/voice/b;-><init>(Lcom/milad/klidboard/voice/VoiceApiDownload;)V

    invoke-virtual {v0, v1, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    new-instance v1, Lcom/milad/klidboard/voice/c;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/voice/c;-><init>(Lcom/milad/klidboard/voice/VoiceApiDownload;)V

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setOnCancelListener(Landroid/content/DialogInterface$OnCancelListener;)Landroid/app/AlertDialog$Builder;

    invoke-static {v0}, Lcom/milad/klidboard/modern/Lang;->bShow(Landroid/app/AlertDialog$Builder;)Landroid/app/AlertDialog;

    return-void
.end method
