.class Lcom/milad/klidboard/voice/c;
.super Ljava/lang/Object;
.source "VoiceApiDownload.java"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/VoiceApiDownload;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/VoiceApiDownload;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/c;->a:Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/c;->a:Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-virtual {v0}, Lcom/milad/klidboard/voice/VoiceApiDownload;->finish()V

    return-void
.end method
