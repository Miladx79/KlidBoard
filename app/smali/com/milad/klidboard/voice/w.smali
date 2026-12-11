.class Lcom/milad/klidboard/voice/w;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Landroid/speech/RecognitionListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;

.field private final synthetic b:Ljava/lang/Runnable;

.field private final synthetic c:Ljava/lang/Runnable;

.field private final synthetic d:Ljava/lang/Runnable;

.field private final synthetic e:Ljava/lang/Runnable;

.field private final synthetic f:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/w;->b:Ljava/lang/Runnable;

    iput-object p3, p0, Lcom/milad/klidboard/voice/w;->c:Ljava/lang/Runnable;

    iput-object p4, p0, Lcom/milad/klidboard/voice/w;->d:Ljava/lang/Runnable;

    iput-object p5, p0, Lcom/milad/klidboard/voice/w;->e:Ljava/lang/Runnable;

    iput-object p6, p0, Lcom/milad/klidboard/voice/w;->f:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBeginningOfSpeech()V
    .locals 0

    return-void
.end method

.method public onBufferReceived([B)V
    .locals 0

    return-void
.end method

.method public onEndOfSpeech()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->c:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public onError(I)V
    .locals 5

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Z)V

    packed-switch p1, :pswitch_data_0

    const-string v0, "\u062e\u0637\u0627:\u0645\u062c\u062f\u062f\u0627 \u0633\u0639\u06cc \u06a9\u0646\u06cc\u062f"

    :goto_0
    iget-object v1, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v0

    const/high16 v1, -0x10000

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->f(Lcom/milad/klidboard/voice/d;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->f:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_0
    const-string v0, "\u062e\u0637\u0627:\u0636\u0628\u0638 \u0635\u062f\u0627 \u0628\u0627 \u0645\u0634\u06a9\u0644 \u0645\u0648\u0627\u062c\u0647 \u0634\u062f"

    goto :goto_0

    :pswitch_1
    const-string v0, "\u062e\u0637\u0627:\u06a9\u0644\u0627\u06cc\u0646\u062a \u0628\u0627 \u0645\u0634\u06a9\u0644 \u0645\u0648\u0627\u062c\u0647 \u0634\u062f"

    goto :goto_0

    :pswitch_2
    const-string v0, "\u062e\u0637\u0627:\u062f\u0633\u062a\u0631\u0633\u06cc \u0645\u06cc\u06a9\u0631\u0648\u0641\u0648\u0646 \u0641\u0639\u0627\u0644 \u0646\u06cc\u0633\u062a"

    iget-object v1, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    const-string v3, "com.milad.klidboard.voice"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "reqperm"

    const/4 v4, 0x1

    invoke-virtual {v2, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    goto :goto_0

    :pswitch_3
    const-string v0, "\u062e\u0637\u0627:\u0627\u062a\u0635\u0627\u0644 \u0627\u06cc\u0646\u062a\u0631\u0646\u062a\u06cc \u0628\u0631\u0642\u0631\u0627\u0631 \u0646\u0634\u062f"

    goto :goto_0

    :pswitch_4
    const-string v0, "\u062e\u0637\u0627:\u0637\u0648\u0644\u0627\u0646\u06cc \u0634\u062f\u0646 \u0627\u062a\u0635\u0627\u0644 \u0628\u0647 \u0633\u0631\u0648\u0631 (\u062a\u0627\u06cc\u0645 \u0627\u0648\u062a)"

    goto :goto_0

    :pswitch_5
    const-string v0, "\u0644\u0637\u0641\u0627 \u0634\u0645\u0631\u062f\u0647 \u062a\u0631 \u0635\u062d\u0628\u062a \u06a9\u0646\u06cc\u062f"

    goto :goto_0

    :pswitch_6
    const-string v0, "\u062e\u0637\u0627:\u0633\u0631\u0648\u06cc\u0633 \u062f\u0631 \u062d\u0627\u0644 \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0633\u062a"

    goto :goto_0

    :pswitch_7
    const-string v0, "\u062e\u0637\u0627:\u0633\u0631\u0648\u0631 \u062f\u0686\u0627\u0631 \u062e\u0637\u0627 \u0634\u062f"

    goto :goto_0

    :pswitch_8
    const-string v0, "\u0635\u062d\u0628\u062a\u06cc \u0634\u0646\u06cc\u062f\u0647 \u0646\u0634\u062f!"

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_0
        :pswitch_7
        :pswitch_1
        :pswitch_8
        :pswitch_5
        :pswitch_6
        :pswitch_2
    .end packed-switch
.end method

.method public onEvent(ILandroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onPartialResults(Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public onReadyForSpeech(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public onResults(Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->d:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Z)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    const-string v1, "results_recognition"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Ljava/util/ArrayList;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->e:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/w;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->f(Lcom/milad/klidboard/voice/d;)V

    :cond_0
    return-void
.end method

.method public onRmsChanged(F)V
    .locals 0

    return-void
.end method
