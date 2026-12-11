.class public Lcom/milad/klidboard/view/PopupKeyView;
.super Lcom/milad/klidboard/view/d;
.source "PopupKeyView.java"


# instance fields
.field private a:I

.field private b:Landroid/os/Vibrator;

.field private c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V

    iput-object p1, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-direct {p0}, Lcom/milad/klidboard/view/PopupKeyView;->a()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, p1, p2, v0, v1}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V

    iput-object p1, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-direct {p0}, Lcom/milad/klidboard/view/PopupKeyView;->a()V

    return-void
.end method

.method private a()V
    .locals 3

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/PopupKeyView;->setPreviewEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "vibval"

    const/16 v2, 0xa

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->a:I

    iget-object v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    const-string v1, "vibrator"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Vibrator;

    iput-object v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->b:Landroid/os/Vibrator;

    return-void
.end method


# virtual methods
.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-nez v0, :cond_0

    iget v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->a:I

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->b:Landroid/os/Vibrator;

    iget v1, p0, Lcom/milad/klidboard/view/PopupKeyView;->a:I

    int-to-long v2, v1

    invoke-virtual {v0, v2, v3}, Landroid/os/Vibrator;->vibrate(J)V

    :cond_0
    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public setKeyboard(Landroid/inputmethodservice/Keyboard;)V
    .locals 12

    const/4 v11, 0x4

    const/4 v10, 0x3

    const/4 v9, 0x2

    const/4 v8, 0x1

    const/4 v7, 0x0

    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->setKeyboard(Landroid/inputmethodservice/Keyboard;)V

    new-instance v2, Lcom/milad/klidboard/i;

    iget-object v0, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-direct {v2, v0}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    new-instance v0, Lcom/milad/klidboard/b/a;

    iget-object v1, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/milad/klidboard/b/a;->c()Ljava/util/HashMap;

    move-result-object v3

    const/16 v0, 0xc

    new-array v4, v0, [I

    new-instance v0, Lcom/milad/klidboard/b/a;

    iget-object v1, p0, Lcom/milad/klidboard/view/PopupKeyView;->c:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    iget-boolean v0, v0, Lcom/milad/klidboard/b/a;->b:Z

    if-nez v0, :cond_1

    const v0, 0x7f020034

    aput v0, v4, v7

    const v0, 0x7f020046

    aput v0, v4, v8

    const v0, 0x7f02003a

    aput v0, v4, v9

    const v0, 0x7f02003e

    aput v0, v4, v10

    const v0, 0x7f020038

    aput v0, v4, v11

    const/4 v0, 0x5

    const v1, 0x7f020032

    aput v1, v4, v0

    const/4 v0, 0x6

    const v1, 0x7f02003c

    aput v1, v4, v0

    const/4 v0, 0x7

    const v1, 0x7f020042

    aput v1, v4, v0

    const/16 v0, 0x8

    const v1, 0x7f020044

    aput v1, v4, v0

    const/16 v0, 0x9

    const v1, 0x7f020040

    aput v1, v4, v0

    const/16 v0, 0xa

    const v1, 0x7f020036

    aput v1, v4, v0

    const/16 v0, 0xb

    const v1, 0x7f020030

    aput v1, v4, v0

    :goto_0
    invoke-virtual {p1}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_2

    return-void

    :cond_1
    const v0, 0x7f020033

    aput v0, v4, v7

    const v0, 0x7f020045

    aput v0, v4, v8

    const v0, 0x7f020039

    aput v0, v4, v9

    const v0, 0x7f02003d

    aput v0, v4, v10

    const v0, 0x7f020037

    aput v0, v4, v11

    const/4 v0, 0x5

    const v1, 0x7f020031

    aput v1, v4, v0

    const/4 v0, 0x6

    const v1, 0x7f02003b

    aput v1, v4, v0

    const/4 v0, 0x7

    const v1, 0x7f020041

    aput v1, v4, v0

    const/16 v0, 0x8

    const v1, 0x7f020043

    aput v1, v4, v0

    const/16 v0, 0x9

    const v1, 0x7f02003f

    aput v1, v4, v0

    const/16 v0, 0xa

    const v1, 0x7f020035

    aput v1, v4, v0

    const/16 v0, 0xb

    const v1, 0x7f02002f

    aput v1, v4, v0

    goto :goto_0

    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    if-eqz v1, :cond_0

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f08001e

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_3

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget v6, v4, v7

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto :goto_1

    :cond_3
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f08001f

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_4

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget v6, v4, v8

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_4
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080020

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_5

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget v6, v4, v9

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_5
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080021

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_6

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget v6, v4, v10

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_6
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080022

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_7

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    aget v6, v4, v11

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_7
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080023

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_8

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/4 v6, 0x5

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_8
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080024

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_9

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/4 v6, 0x6

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_9
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080025

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_a

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/4 v6, 0x7

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_a
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080026

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_b

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/16 v6, 0x8

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_b
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080027

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_c

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/16 v6, 0x9

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_c
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080028

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_d

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/16 v6, 0xa

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_d
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080029

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_e

    invoke-virtual {p0}, Lcom/milad/klidboard/view/PopupKeyView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const/16 v6, 0xb

    aget v6, v4, v6

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_e
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f08002f

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_f

    sget-object v1, Lcom/milad/klidboard/b/e;->p:Lcom/milad/klidboard/b/e;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_f
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080030

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_10

    sget-object v1, Lcom/milad/klidboard/b/e;->q:Lcom/milad/klidboard/b/e;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_10
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080031

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_11

    sget-object v1, Lcom/milad/klidboard/b/e;->k:Lcom/milad/klidboard/b/e;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_11
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080032

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_12

    sget-object v1, Lcom/milad/klidboard/b/e;->r:Lcom/milad/klidboard/b/e;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_12
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v7

    const v6, 0x7f080033

    invoke-virtual {v2, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-ne v1, v6, :cond_0

    sget-object v1, Lcom/milad/klidboard/b/e;->f:Lcom/milad/klidboard/b/e;

    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1
.end method
