.class Lcom/milad/klidboard/voice/g;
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

    iput-object p1, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/g;->b:Ljava/lang/Runnable;

    iput-object p3, p0, Lcom/milad/klidboard/voice/g;->c:Ljava/lang/Runnable;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->a(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->l(Lcom/milad/klidboard/voice/d;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->f(Lcom/milad/klidboard/voice/d;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->b:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->c:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x8

    if-lt v0, v1, :cond_2

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/milad/klidboard/voice/VoiceApiDownload;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/voice/g;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062a\u0634\u062e\u06cc\u0635 \u0635\u062f\u0627\u06cc \u06af\u0648\u06af\u0644 \u0641\u0642\u0637 \u062f\u0631 \u0627\u0646\u062f\u0631\u0648\u06cc\u062f 2.2 \u0628\u0647 \u0628\u0627\u0644\u0627 \u0645\u06cc\u0633\u0631 \u0627\u0633\u062a"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_0
.end method
