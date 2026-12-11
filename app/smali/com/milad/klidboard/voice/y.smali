.class Lcom/milad/klidboard/voice/y;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/x;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/x;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/y;->a:Lcom/milad/klidboard/voice/x;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/y;->a:Lcom/milad/klidboard/voice/x;

    invoke-static {v0}, Lcom/milad/klidboard/voice/x;->a(Lcom/milad/klidboard/voice/x;)Lcom/milad/klidboard/voice/d;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/y;->a:Lcom/milad/klidboard/voice/x;

    invoke-static {v1}, Lcom/milad/klidboard/voice/x;->a(Lcom/milad/klidboard/voice/x;)Lcom/milad/klidboard/voice/d;

    move-result-object v1

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->k(Lcom/milad/klidboard/voice/d;)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/speech/SpeechRecognizer;->startListening(Landroid/content/Intent;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/y;->a:Lcom/milad/klidboard/voice/x;

    invoke-static {v0}, Lcom/milad/klidboard/voice/x;->a(Lcom/milad/klidboard/voice/x;)Lcom/milad/klidboard/voice/d;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;)Landroid/widget/ScrollView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/y;->a:Lcom/milad/klidboard/voice/x;

    invoke-static {v1}, Lcom/milad/klidboard/voice/x;->a(Lcom/milad/klidboard/voice/x;)Lcom/milad/klidboard/voice/d;

    move-result-object v1

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVisibility(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method
