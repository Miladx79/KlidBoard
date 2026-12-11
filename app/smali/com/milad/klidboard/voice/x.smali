.class Lcom/milad/klidboard/voice/x;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;

.field private final synthetic b:Landroid/speech/RecognitionListener;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;Landroid/speech/RecognitionListener;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/x;->b:Landroid/speech/RecognitionListener;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/x;)Lcom/milad/klidboard/voice/d;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Z)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->f(Lcom/milad/klidboard/voice/d;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    iget-object v1, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/speech/SpeechRecognizer;->createSpeechRecognizer(Landroid/content/Context;)Landroid/speech/SpeechRecognizer;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Landroid/speech/SpeechRecognizer;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/x;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/x;->b:Landroid/speech/RecognitionListener;

    invoke-virtual {v0, v1}, Landroid/speech/SpeechRecognizer;->setRecognitionListener(Landroid/speech/RecognitionListener;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/voice/y;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/voice/y;-><init>(Lcom/milad/klidboard/voice/x;)V

    const-wide/16 v2, 0xa

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
