.class Lcom/milad/klidboard/voice/a;
.super Ljava/lang/Object;
.source "VoiceApiDownload.java"

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/VoiceApiDownload;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/VoiceApiDownload;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/a;->a:Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    const-string v2, "market://details?id=com.google.android.googlequicksearchbox"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    iget-object v1, p0, Lcom/milad/klidboard/voice/a;->a:Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/voice/VoiceApiDownload;->startActivity(Landroid/content/Intent;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/a;->a:Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-virtual {v0}, Lcom/milad/klidboard/voice/VoiceApiDownload;->finish()V

    return-void
.end method
