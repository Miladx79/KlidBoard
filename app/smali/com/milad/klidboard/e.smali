.class public Lcom/milad/klidboard/e;
.super Ljava/lang/Object;
.source "KeyController.java"


# instance fields
.field public a:Lcom/milad/klidboard/i;

.field public b:Ljava/lang/Runnable;

.field private c:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/milad/klidboard/f;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/f;-><init>(Lcom/milad/klidboard/e;)V

    iput-object v0, p0, Lcom/milad/klidboard/e;->b:Ljava/lang/Runnable;

    iput-object p1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    new-instance v0, Lcom/milad/klidboard/i;

    invoke-direct {v0, p1}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/e;)Lcom/milad/klidboard/KlidBoardMain;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    return-object v0
.end method


# virtual methods
.method public a(I)Z
    .locals 8

    const v6, 0x7f080009

    const/16 v5, 0x2710

    const/16 v4, 0xb

    const/4 v2, 0x1

    const/4 v1, 0x0

    const/4 v0, -0x5

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->h()V

    :cond_0
    :goto_0
    move v1, v2

    :cond_1
    return v1

    :cond_2
    const/4 v0, -0x1

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-wide v4, v0, Lcom/milad/klidboard/KlidBoardMain;->d:J

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget v0, v0, Lcom/milad/klidboard/KlidBoardMain;->m:I

    int-to-long v6, v0

    add-long/2addr v4, v6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    cmp-long v0, v4, v6

    if-lez v0, :cond_4

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    if-eqz v0, :cond_3

    move v0, v1

    :goto_1
    iput-boolean v0, v3, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v1, v1, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v1, v1, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->setCapsLock(Z)V

    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, v0, Lcom/milad/klidboard/KlidBoardMain;->d:J

    goto :goto_0

    :cond_3
    move v0, v2

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->j()V

    goto :goto_2

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0647\u0646\u06af\u0627\u0645\u06cc \u06a9\u0647 \u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637 \u0641\u0639\u0627\u0644 \u0627\u0633\u062a,\u06a9\u0644\u06cc\u062f \u0634\u06cc\u0641\u062a \u0628\u06cc \u0627\u062b\u0631 \u0627\u0633\u062a.\n\u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637 \u0631\u0627 \u062e\u0627\u0645\u0648\u0634 \u06a9\u0646\u06cc\u062f."

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_0

    :cond_6
    if-eqz p1, :cond_0

    const/4 v0, -0x2

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "123abc"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080001

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "LangChange"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto :goto_0

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080011

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "LangChange"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080010

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_a

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "123abc"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f08000e

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "EnToFant"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080002

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_c

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "NumToSym"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_c
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080003

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_d

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "NumToLang"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_d
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f08000b

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_e

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "LangToNum"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_e
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080004

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "SymPage"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_f
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f08000f

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_10

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "FantPage"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_10
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    invoke-virtual {v0, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_12

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_11
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v4, v4, v1

    iget-object v5, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    invoke-virtual {v5, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v4, v5, :cond_11

    iget-object v4, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v4, v4, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v4, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_3

    :cond_12
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f08000a

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_14

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v3, v3, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-eqz v3, :cond_13

    const-string v3, "mcapsr"

    invoke-interface {v0, v3, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637 \u063a\u06cc\u0631 \u0641\u0639\u0627\u0644 \u06af\u0631\u062f\u06cc\u062f."

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    :goto_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->o()V

    goto/16 :goto_0

    :cond_13
    const-string v3, "mcapsr"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u062a\u0627\u06cc\u067e \u0645\u062e\u062a\u0644\u0637 \u0641\u0639\u0627\u0644 \u06af\u0631\u062f\u06cc\u062f."

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_4

    :cond_14
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080005

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_15

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-class v3, Lcom/milad/klidboard/customize/Perf;

    invoke-direct {v0, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "android.intent.action.MAIN"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_0

    :cond_15
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080006

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_17

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v3, v3, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    if-eqz v3, :cond_16

    :goto_5
    iput-boolean v1, v0, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v1, v1, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v1, v1, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->setCapsLock(Z)V

    goto/16 :goto_0

    :cond_16
    move v1, v2

    goto :goto_5

    :cond_17
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080007

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1a

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->g()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v4, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "clipboard"

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/KlidBoardMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v3}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v3

    invoke-interface {v3, v1}, Landroid/view/inputmethod/InputConnection;->getSelectedText(I)Ljava/lang/CharSequence;

    move-result-object v3

    if-eqz v3, :cond_18

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-lez v3, :cond_18

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v3}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v3

    invoke-interface {v3, v1}, Landroid/view/inputmethod/InputConnection;->getSelectedText(I)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u0628\u0647 \u06a9\u0644\u06cc\u067e \u0628\u0631\u062f \u0627\u0636\u0627\u0641\u0647 \u0634\u062f"

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_0

    :cond_18
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v4}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v4

    invoke-interface {v4, v5, v1}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v3

    iget-object v4, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v4}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v4

    invoke-interface {v4, v5, v1}, Landroid/view/inputmethod/InputConnection;->getTextAfterCursor(II)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_19

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-lez v4, :cond_19

    invoke-virtual {v0, v3}, Landroid/content/ClipboardManager;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u0628\u0647 \u06a9\u0644\u06cc\u067e \u0628\u0631\u062f \u0627\u0636\u0627\u0641\u0647 \u0634\u062f"

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_0

    :cond_19
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u0645\u062a\u0646\u06cc \u0628\u0631\u0627\u06cc \u06a9\u067e\u06cc \u0648\u062c\u0648\u062f \u0646\u062f\u0627\u0631\u062f!"

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_0

    :cond_1a
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080008

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1b

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->g()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v4, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "clipboard"

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/KlidBoardMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/ClipboardManager;

    invoke-virtual {v0}, Landroid/content/ClipboardManager;->hasText()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Landroid/content/ClipboardManager;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u062c\u0627\u06cc\u06af\u0630\u0627\u0631\u06cc \u0634\u062f"

    invoke-static {v0, v3, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto/16 :goto_0

    :cond_1b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v3, 0x7f080013

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->r()V

    goto/16 :goto_0
.end method

.method public b(I)Z
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001e

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0656"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001f

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0670"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080020

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0654"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080021

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u064c"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080022

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u064d"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080023

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u064b"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080024

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0653"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_6
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080025

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0652"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080026

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0651"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080027

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u064f"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080028

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_a

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0650"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080029

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u064e"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_b
    const/4 v0, 0x0

    goto/16 :goto_1
.end method

.method public c(I)Z
    .locals 8

    const/4 v3, 0x1

    const/4 v6, 0x0

    const/4 v2, 0x0

    const-string v1, ""

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f08000c

    invoke-virtual {v0, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f08000d

    invoke-virtual {v0, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v4, "last_multi"

    invoke-interface {v0, v4, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    iget-object v5, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v5, v5, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    if-eq v0, v5, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    iget-object v5, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v5, v5, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    if-eq v0, v5, :cond_2

    move v0, v2

    :goto_0
    packed-switch v4, :pswitch_data_0

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080009

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2, v6}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    move-object v0, v1

    :goto_1
    const-string v1, ""

    if-eq v0, v1, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1}, Lcom/milad/klidboard/KlidBoardMain;->g()V

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :cond_1
    move v0, v3

    :goto_2
    return v0

    :cond_2
    move v0, v3

    goto :goto_0

    :pswitch_1
    if-eqz v0, :cond_3

    const-string v0, "\u060c"

    goto :goto_1

    :cond_3
    const-string v0, ","

    goto :goto_1

    :pswitch_2
    if-eqz v0, :cond_4

    const-string v0, "\u061f"

    goto :goto_1

    :cond_4
    const-string v0, "?"

    goto :goto_1

    :pswitch_3
    const-string v0, "!"

    goto :goto_1

    :pswitch_4
    const-string v0, "`"

    goto :goto_1

    :pswitch_5
    const-string v0, "@"

    goto :goto_1

    :pswitch_6
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_6

    move-object v0, v1

    goto :goto_1

    :cond_6
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v5, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v5, v5, v2

    iget-object v6, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v7, 0x7f08003f

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-eq v5, v6, :cond_7

    iget-object v5, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v5, v5, v2

    iget-object v6, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v7, 0x7f080049

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v5, v6, :cond_5

    :cond_7
    iget-object v5, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v5, v5, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v5, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_3

    :pswitch_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080008

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2, v6}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    move-object v0, v1

    goto/16 :goto_1

    :pswitch_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_8
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_9

    move-object v0, v1

    goto/16 :goto_1

    :cond_9
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v5, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v5, v5, v2

    const/4 v6, -0x2

    if-ne v5, v6, :cond_a

    iget-object v5, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v5, v5, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v5, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_4

    :cond_a
    iget-object v5, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v5, v5, v2

    iget-object v6, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v7, 0x7f080010

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v5, v6, :cond_8

    iget-object v5, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v5, v5, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v5, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    goto :goto_4

    :pswitch_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080005

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v0, v2, v6}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    move-object v0, v1

    goto/16 :goto_1

    :pswitch_a
    const-string v0, "<"

    goto/16 :goto_1

    :pswitch_b
    const-string v0, ">"

    goto/16 :goto_1

    :pswitch_c
    const-string v0, "|"

    goto/16 :goto_1

    :pswitch_d
    const-string v0, "/"

    goto/16 :goto_1

    :pswitch_e
    const-string v0, "\\"

    goto/16 :goto_1

    :pswitch_f
    const-string v0, "("

    goto/16 :goto_1

    :pswitch_10
    const-string v0, ")"

    goto/16 :goto_1

    :pswitch_11
    const-string v0, "\u0640\u0640"

    goto/16 :goto_1

    :pswitch_12
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v2, "LangToNum"

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    move-object v0, v1

    goto/16 :goto_1

    :cond_b
    move v0, v2

    goto/16 :goto_2

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
        :pswitch_0
        :pswitch_8
        :pswitch_9
        :pswitch_a
        :pswitch_b
        :pswitch_c
        :pswitch_d
        :pswitch_e
        :pswitch_f
        :pswitch_10
        :pswitch_11
        :pswitch_12
    .end packed-switch
.end method

.method public d(I)Z
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080040

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "1"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080041

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "2"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080042

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "3"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080043

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "4"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080044

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "5"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080045

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "6"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080046

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "7"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_6
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080047

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "8"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080048

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "9"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08003f

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_a

    const-string v0, "1"

    :goto_2
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    const-string v0, "\u06f1"

    goto :goto_2

    :cond_b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_d

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_c

    const-string v0, "2"

    :goto_3
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_c
    const-string v0, "\u06f2"

    goto :goto_3

    :cond_d
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_f

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_e

    const-string v0, "3"

    :goto_4
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_e
    const-string v0, "\u06f3"

    goto :goto_4

    :cond_f
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004d

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_11

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_10

    const-string v0, "4"

    :goto_5
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_10
    const-string v0, "\u06f4"

    goto :goto_5

    :cond_11
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004e

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_13

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_12

    const-string v0, "5"

    :goto_6
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_12
    const-string v0, "\u06f5"

    goto :goto_6

    :cond_13
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08004f

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_15

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_14

    const-string v0, "6"

    :goto_7
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_14
    const-string v0, "\u06f6"

    goto :goto_7

    :cond_15
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080050

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_17

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_16

    const-string v0, "7"

    :goto_8
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_16
    const-string v0, "\u06f7"

    goto :goto_8

    :cond_17
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080051

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_19

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_18

    const-string v0, "8"

    :goto_9
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_18
    const-string v0, "\u06f8"

    goto :goto_9

    :cond_19
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080052

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1b

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_1a

    const-string v0, "9"

    :goto_a
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_1a
    const-string v0, "\u06f9"

    goto :goto_a

    :cond_1b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080049

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1d

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    if-eqz v0, :cond_1c

    const-string v0, "0"

    :goto_b
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_1c
    const-string v0, "\u06f0"

    goto :goto_b

    :cond_1d
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080053

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1e

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0664"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_1e
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080054

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1f

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0665"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_1f
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080055

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_20

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0666"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_20
    const/4 v0, 0x0

    goto/16 :goto_1
.end method

.method public e(I)Z
    .locals 8

    const-wide/16 v6, 0x32

    const/4 v5, 0x0

    const/4 v0, 0x0

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, v2, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v3, v3, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    if-eq v2, v3, :cond_0

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, v2, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v3, v3, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    if-eq v2, v3, :cond_0

    move v3, v0

    :goto_0
    packed-switch p1, :pswitch_data_0

    move v1, v0

    :goto_1
    return v1

    :cond_0
    move v3, v1

    goto :goto_0

    :pswitch_0
    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    if-eqz v3, :cond_1

    const-string v0, "\u060c"

    :goto_2
    invoke-virtual {v2, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    move v0, v1

    :goto_3
    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "last_multi"

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->c()V

    goto :goto_1

    :cond_1
    const-string v0, ","

    goto :goto_2

    :pswitch_1
    const/4 v2, 0x2

    iget-object v4, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    if-eqz v3, :cond_2

    const-string v0, "\u061f"

    :goto_4
    invoke-virtual {v4, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    move v0, v2

    goto :goto_3

    :cond_2
    const-string v0, "?"

    goto :goto_4

    :pswitch_2
    const/4 v0, 0x3

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "!"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_3

    :pswitch_3
    const/4 v0, 0x4

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "`"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_3

    :pswitch_4
    const/4 v0, 0x5

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "@"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_3

    :pswitch_5
    const/4 v0, 0x6

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    new-instance v3, Lcom/milad/klidboard/g;

    invoke-direct {v3, p0}, Lcom/milad/klidboard/g;-><init>(Lcom/milad/klidboard/e;)V

    invoke-virtual {v2, v3, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_3

    :pswitch_6
    const/4 v0, 0x7

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v3, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080008

    invoke-virtual {v3, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v2, v3, v5}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    goto :goto_3

    :pswitch_7
    const/16 v0, 0x8

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    new-instance v3, Lcom/milad/klidboard/h;

    invoke-direct {v3, p0}, Lcom/milad/klidboard/h;-><init>(Lcom/milad/klidboard/e;)V

    const-wide/16 v4, 0x64

    invoke-virtual {v2, v3, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_3

    :pswitch_8
    const/16 v0, 0x9

    new-instance v2, Landroid/os/Handler;

    invoke-direct {v2}, Landroid/os/Handler;-><init>()V

    iget-object v3, p0, Lcom/milad/klidboard/e;->b:Ljava/lang/Runnable;

    invoke-virtual {v2, v3, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto/16 :goto_3

    :pswitch_9
    const/16 v0, 0xa

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v3, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v4, 0x7f080005

    invoke-virtual {v3, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-virtual {v2, v3, v5}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    goto/16 :goto_3

    :pswitch_a
    const/16 v0, 0xb

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "<"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_b
    const/16 v0, 0xc

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, ">"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_c
    const/16 v0, 0xd

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "|"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_d
    const/16 v0, 0xe

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "/"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_e
    const/16 v0, 0xf

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\\"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_f
    const/16 v0, 0x10

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "("

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_10
    const/16 v0, 0x11

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, ")"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_11
    const/16 v0, 0x12

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "\u0640\u0640"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_12
    const/16 v0, 0x13

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v3, "LangToNum"

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_3

    :pswitch_13
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v2, "EnToFant"

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto/16 :goto_1

    :pswitch_14
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v2, 0x7f08000a

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/e;->a(I)Z

    goto/16 :goto_1

    nop

    :pswitch_data_0
    .packed-switch -0xb4
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public f(I)Z
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080056

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\udde6\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080057

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\udde7\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080058

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\udde8\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080059

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\udde9\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddea\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddeb\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddec\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_6
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005d

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\udded\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005e

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddee\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08005f

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddef\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080060

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_a

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf0\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080061

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf1\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080062

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_c

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf2\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_c
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080063

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_d

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf3\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_d
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080064

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_e

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf4\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_e
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080065

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf5\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_f
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080066

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_10

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf6\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_10
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080067

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_11

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf7\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_11
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080068

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_12

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf8\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_12
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080069

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_13

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddf9\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_13
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_14

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddfa\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_14
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_15

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddfb\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_15
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_16

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddfc\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_16
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006d

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_17

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddfd\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_17
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006e

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_18

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddfe\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_18
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08006f

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_19

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\ud83c\uddff\u00a0"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_19
    const/4 v0, 0x0

    goto/16 :goto_1
.end method

.method public g(I)Z
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080087

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v0, v0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080088

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->f:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080089

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->g:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08008a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->h:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08008b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->i:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08008c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->j:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-boolean v2, v2, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_0

    :cond_6
    const/4 v0, 0x0

    goto/16 :goto_1
.end method

.method public h(I)Z
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080017

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u200c"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080018

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0640 "

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080014

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0640"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080015

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0640\u0640\u0640\u0640\u0640"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080016

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001d

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640\u0640"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080019

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\n"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_6
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "."

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "\u0631\u06cc\u0627\u0644 "

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080074

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08001c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_a

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".com"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_a
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080075

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".ir"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_b
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080073

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_c

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".me"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_c
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080072

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_d

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".net"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_d
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080071

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_e

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".org"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_e
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080070

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "www."

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_f
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080076

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_10

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "https://"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_10
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080077

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_11

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "http://"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_11
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080078

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_12

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "@gmail.com"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_12
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f080079

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_13

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "@yahoo.com"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_13
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08007a

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_14

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "@ymail.com"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_14
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08007b

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_15

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, "@hotmail.com"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_15
    iget-object v0, p0, Lcom/milad/klidboard/e;->a:Lcom/milad/klidboard/i;

    const v1, 0x7f08007c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_16

    iget-object v0, p0, Lcom/milad/klidboard/e;->c:Lcom/milad/klidboard/KlidBoardMain;

    const-string v1, ".ac.ir"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto/16 :goto_0

    :cond_16
    const/4 v0, 0x0

    goto/16 :goto_1
.end method
