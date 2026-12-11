.class Lcom/milad/klidboard/voice/v;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;

.field private final synthetic b:[Landroid/widget/Button;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;[Landroid/widget/Button;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    iput-object p2, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    const/4 v2, 0x1

    const/4 v1, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v0

    const-string v2, "\u062f\u0633\u062a\u06af\u0627\u0647 \u0634\u0645\u0627 \u0628\u0627 \u0627\u06cc\u0646 \u0642\u0627\u0628\u0644\u06cc\u062a \u0633\u0627\u0632\u06af\u0627\u0631\u06cc \u0646\u062f\u0627\u0631\u062f."

    invoke-static {v0, v2, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v3

    new-instance v0, Landroid/content/Intent;

    const-string v4, "com.milad.klidboard.voice"

    invoke-direct {v0, v4}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v4, "tempo"

    invoke-virtual {v0, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v4

    const-string v5, "text"

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v4, v5, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->a(Lcom/milad/klidboard/voice/d;)Landroid/widget/ScrollView;

    move-result-object v0

    iget-object v3, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v3}, Lcom/milad/klidboard/voice/d;->g(Lcom/milad/klidboard/voice/d;)I

    move-result v3

    invoke-virtual {v0, v3}, Landroid/widget/ScrollView;->setVisibility(I)V

    move v0, v1

    :goto_0
    iget-object v3, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    array-length v3, v3

    if-lt v0, v3, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v0, v0, v1

    const-string v3, "\u062f\u0631\u0633\u062a\u0647.\u0628\u0631\u0648 \u0628\u0631\u0627\u06cc \u0645\u062a\u0646 \u0628\u0639\u062f"

    invoke-virtual {v0, v3}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v0, v0, v1

    const v3, -0xff0100

    invoke-virtual {v0, v3}, Landroid/widget/Button;->setTextColor(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v0, v0, v1

    iget-object v1, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->g(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setVisibility(I)V

    move v1, v2

    :goto_1
    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v0, v0, v1

    iget-object v2, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v2}, Lcom/milad/klidboard/voice/d;->g(Lcom/milad/klidboard/voice/d;)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v2, v0, v1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "\u062d\u062f\u0633"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/lit8 v3, v1, 0x1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, ":"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v0, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1

    :cond_2
    iget-object v3, p0, Lcom/milad/klidboard/voice/v;->b:[Landroid/widget/Button;

    aget-object v3, v3, v0

    iget-object v4, p0, Lcom/milad/klidboard/voice/v;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v4}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;)I

    move-result v4

    invoke-virtual {v3, v4}, Landroid/widget/Button;->setVisibility(I)V

    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0
.end method
