.class Lcom/milad/klidboard/voice/m;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;

.field private final synthetic b:Ljava/lang/Runnable;

.field private final synthetic c:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;Ljava/lang/Runnable;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/m;->b:Ljava/lang/Runnable;

    iput-object p3, p0, Lcom/milad/klidboard/voice/m;->c:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v1, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    invoke-static {v1, v0}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;Z)V

    check-cast p1, Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "En"

    :goto_1
    invoke-virtual {p1, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->m(Lcom/milad/klidboard/voice/d;)Lcom/milad/klidboard/PopUpControl;

    move-result-object v0

    const v1, 0x7f0d00b8

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iget-object v1, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v1, "\u061f"

    :goto_2
    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->k(Lcom/milad/klidboard/voice/d;)Landroid/content/Intent;

    move-result-object v1

    const-string v2, "android.speech.extra.LANGUAGE"

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "fa"

    :goto_3
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->k(Lcom/milad/klidboard/voice/d;)Landroid/content/Intent;

    move-result-object v1

    const-string v2, "android.speech.extra.LANGUAGE_MODEL"

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-eqz v0, :cond_4

    const-string v0, "fa"

    :goto_4
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->k(Lcom/milad/klidboard/voice/d;)Landroid/content/Intent;

    move-result-object v1

    const-string v2, "android.speech.extra.LANGUAGE_PREFERENCE"

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->i(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "fa"

    :goto_5
    invoke-virtual {v1, v2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    iget-object v0, p0, Lcom/milad/klidboard/voice/m;->c:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const-string v0, "\u0627\u0628"

    goto :goto_1

    :cond_2
    const-string v1, "?"

    goto :goto_2

    :cond_3
    const-string v0, "en"

    goto :goto_3

    :cond_4
    const-string v0, "en"

    goto :goto_4

    :cond_5
    const-string v0, "en"

    goto :goto_5
.end method
