.class Lcom/milad/klidboard/f;
.super Ljava/lang/Object;
.source "KeyController.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/e;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/e;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    # KlidBoard-milad 3.8.0: the number / phone pads have no emoji (CHMode / -2) key, so the smart bar's
    # emoji button did nothing there. Modern.emojiFallback opens the panel with a stand-in key.
    iget-object v0, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;
    invoke-static {v0}, Lcom/milad/klidboard/e;->a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;
    move-result-object v0
    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;
    invoke-static {v0}, Lcom/milad/klidboard/modern/Modern;->emojiFallback(Landroid/view/View;)Z
    move-result v0
    if-eqz v0, :km_emoji_normal
    return-void
    :km_emoji_normal

    const/4 v5, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;

    invoke-static {v0}, Lcom/milad/klidboard/e;->a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v2, v2, v5

    const/4 v3, -0x2

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;

    invoke-static {v2}, Lcom/milad/klidboard/e;->a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v2

    iget-object v2, v2, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_0

    :cond_2
    iget-object v2, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v2, v2, v5

    iget-object v3, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;

    iget-object v3, v3, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080010

    invoke-virtual {v3, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v2, v3, :cond_0

    iget-object v2, p0, Lcom/milad/klidboard/f;->a:Lcom/milad/klidboard/e;

    invoke-static {v2}, Lcom/milad/klidboard/e;->a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;

    move-result-object v2

    iget-object v2, v2, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_0
.end method
