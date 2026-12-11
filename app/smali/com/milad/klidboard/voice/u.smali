.class Lcom/milad/klidboard/voice/u;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;)Landroid/widget/ScrollView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v0

    const-string v1, "\u0631\u0648\u06cc \u0645\u06cc\u06a9\u0631\u0648\u0641\u0646 \u0636\u0631\u0628\u0647 \u0628\u0632\u0646\u06cc\u062f"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/ImageView;->clearAnimation()V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;Z)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/u;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->f(Lcom/milad/klidboard/voice/d;)V

    :cond_0
    return-void
.end method
