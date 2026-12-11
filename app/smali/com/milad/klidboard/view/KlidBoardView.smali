.class public Lcom/milad/klidboard/view/KlidBoardView;
.super Lcom/milad/klidboard/view/d;
.source "KlidBoardView.java"


# static fields
.field public static volatile h:I

.field public static volatile i:I


# instance fields
.field private A:Z

.field private B:I

.field private C:Landroid/widget/LinearLayout;

.field private D:Lcom/milad/klidboard/view/b;

.field private E:Z

.field private F:Z

.field private G:Landroid/widget/TextView;

.field private H:Lcom/milad/klidboard/b/a;

.field private I:Ljava/util/HashMap;

.field private J:F

.field private K:F

.field private L:Z

.field private M:Z

.field private N:J

.field a:Landroid/content/SharedPreferences;

.field b:I

.field final c:Z

.field final d:Z

.field final e:I

.field f:Landroid/content/Context;

.field g:Z

.field j:Landroid/graphics/Bitmap;

.field k:I

.field private t:I

.field private u:I

.field private final v:Z

.field private w:Ljava/util/List;

.field private x:I

.field private y:Z

.field private z:Landroid/inputmethodservice/Keyboard$Key;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    const/4 v3, 0x0

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "theme"

    const-string v2, "8"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->t:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "order"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "downrow"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->u:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mshows"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->c:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "multitouch"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->v:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "latinnum"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mkeyfont"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->e:I

    iput-object p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->a()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    const/4 v3, 0x0

    invoke-direct {p0, p1, p2}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "theme"

    const-string v2, "8"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->t:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "order"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "downrow"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->u:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mshows"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->c:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "multitouch"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->v:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "latinnum"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mkeyfont"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->e:I

    iput-object p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->a()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 4

    const/4 v3, 0x0

    invoke-direct {p0, p1, p2, p3}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "theme"

    const-string v2, "8"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->t:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "order"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->b:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "downrow"

    const-string v2, "1"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->u:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mshows"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->c:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "multitouch"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->v:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "latinnum"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->a:Landroid/content/SharedPreferences;

    const-string v1, "mkeyfont"

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->e:I

    iput-object p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->a()V

    return-void
.end method

.method private a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    .locals 7

    const/4 v6, 0x0

    const/high16 v5, 0x40000000    # 2.0f

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v1

    invoke-virtual {v1}, Landroid/inputmethodservice/Keyboard;->getHeight()I

    move-result v1

    int-to-float v2, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    int-to-float v3, v3

    div-float/2addr v2, v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v3, v2

    int-to-float v4, v1

    cmpl-float v3, v3, v4

    if-ltz v3, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v0

    int-to-float v0, v0

    int-to-float v3, v1

    div-float/2addr v3, v2

    sub-float/2addr v0, v3

    div-float/2addr v0, v5

    float-to-int v0, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    int-to-float v1, v1

    div-float/2addr v1, v2

    float-to-int v1, v1

    invoke-static {p1, v6, v0, v3, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v0

    :goto_0
    new-instance v1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v1, v0}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    return-object v1

    :cond_0
    int-to-float v1, v1

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v2

    int-to-float v2, v2

    int-to-float v3, v0

    div-float/2addr v3, v1

    sub-float/2addr v2, v3

    div-float/2addr v2, v5

    float-to-int v2, v2

    int-to-float v0, v0

    div-float/2addr v0, v1

    float-to-int v0, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-static {p1, v2, v6, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v0

    goto :goto_0
.end method

.method static synthetic a(Lcom/milad/klidboard/view/KlidBoardView;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->F:Z

    return v0
.end method

.method static synthetic b(Lcom/milad/klidboard/view/KlidBoardView;)Landroid/widget/LinearLayout;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    return-object v0
.end method

.method static synthetic c(Lcom/milad/klidboard/view/KlidBoardView;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    return v0
.end method

.method static synthetic d(Lcom/milad/klidboard/view/KlidBoardView;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    return v0
.end method

.method private p()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->z:Landroid/inputmethodservice/Keyboard$Key;

    if-nez v0, :cond_0

    :goto_0
    return-void

    :cond_0
    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->h()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v1, Lcom/milad/klidboard/b/e;->m:Lcom/milad/klidboard/b/e;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    :goto_1
    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->y:Z

    if-eqz v1, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v1, Lcom/milad/klidboard/b/e;->o:Lcom/milad/klidboard/b/e;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    :cond_1
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->z:Landroid/inputmethodservice/Keyboard$Key;

    iput-object v0, v1, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->z:Landroid/inputmethodservice/Keyboard$Key;

    const/4 v1, 0x0

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v1, Lcom/milad/klidboard/b/e;->n:Lcom/milad/klidboard/b/e;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/Drawable;

    goto :goto_1
.end method

.method private q()V
    .locals 6

    const/16 v5, 0xa

    const/4 v4, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    if-nez v0, :cond_1

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v3, 0x0

    aget v1, v1, v3

    if-ne v1, v5, :cond_2

    iget v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->x:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget v1, v1, Lcom/milad/klidboard/b/a;->a:I

    if-ne v1, v5, :cond_4

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "return"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :pswitch_0
    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "Go"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :pswitch_1
    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "Next"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :pswitch_2
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget v1, v1, Lcom/milad/klidboard/b/a;->a:I

    if-ne v1, v5, :cond_3

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "Search"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_3
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v3, Lcom/milad/klidboard/b/e;->l:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :pswitch_3
    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "Send"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_4
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v3, Lcom/milad/klidboard/b/e;->e:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v4, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
        :pswitch_2
        :pswitch_3
        :pswitch_1
    .end packed-switch
.end method


# virtual methods
.method public a(Landroid/graphics/drawable/Drawable;II)Landroid/graphics/Bitmap;
    .locals 4

    const/4 v3, 0x1

    const/4 v2, 0x0

    const/high16 v1, 0x41800000    # 16.0f

    if-ge p2, v3, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    float-to-int p2, v0

    :cond_0
    if-ge p3, v3, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v0, v1

    float-to-int p3, v0

    :cond_1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p2, p3, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    new-instance v1, Landroid/graphics/Canvas;

    invoke-direct {v1, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p1, v2, v2, p2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p1, v1}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    return-object v0
.end method

.method a()V
    .locals 2

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->p()V

    new-instance v0, Lcom/milad/klidboard/b/a;

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/b/a;->c()Ljava/util/HashMap;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->q()V

    return-void
.end method

.method public a(Landroid/inputmethodservice/Keyboard;Z)V
    .locals 10

    const/16 v9, 0x8

    const/high16 v8, 0x42dc0000    # 110.0f

    const/16 v7, 0xa

    const/4 v6, 0x0

    const/4 v5, 0x0

    iput v5, p0, Lcom/milad/klidboard/view/KlidBoardView;->k:I

    new-instance v2, Lcom/milad/klidboard/i;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v2, v0}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->setKeyboard(Landroid/inputmethodservice/Keyboard;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/inputmethodservice/Keyboard;->getMinWidth()I

    move-result v0

    sput v0, Lcom/milad/klidboard/view/KlidBoardView;->h:I

    invoke-virtual {p1}, Landroid/inputmethodservice/Keyboard;->getHeight()I

    move-result v0

    sput v0, Lcom/milad/klidboard/view/KlidBoardView;->i:I

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->q()V

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->p()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->c()V

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->B:I

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    const v1, 0x7f030016

    invoke-virtual {v0, v1, v6, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    const v1, 0x7f0d009a

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    const v2, 0x7f0d009b

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout;

    const v2, 0x7f0d009c

    invoke-virtual {v1, v2}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/TextView;

    iput-object v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->G:Landroid/widget/TextView;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0xb

    if-lt v2, v3, :cond_15

    const/4 v2, 0x1

    :goto_1
    iput-boolean v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->F:Z

    iget-boolean v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->F:Z

    if-eqz v2, :cond_16

    invoke-virtual {v0, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v9}, Landroid/widget/LinearLayout;->setVisibility(I)V

    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v1, v0, Landroid/util/DisplayMetrics;->scaledDensity:F

    new-instance v0, Lcom/milad/klidboard/view/b;

    iget-object v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    mul-float v3, v8, v1

    float-to-int v3, v3

    mul-float/2addr v1, v8

    float-to-int v4, v1

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/view/b;-><init>(Lcom/milad/klidboard/view/KlidBoardView;Landroid/widget/LinearLayout;IIZ)V

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->D:Lcom/milad/klidboard/view/b;

    iput-boolean p2, p0, Lcom/milad/klidboard/view/KlidBoardView;->E:Z

    iput-boolean v5, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    invoke-static {p0}, Lcom/milad/klidboard/modern/KeyStyle;->onKeyboard(Landroid/view/View;)V

    return-void

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080017

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_2

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->a:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_2
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const/4 v4, -0x5

    if-ne v1, v4, :cond_3

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->b:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_3
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080012

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_6

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget v1, v1, Lcom/milad/klidboard/b/a;->a:I

    if-ne v1, v7, :cond_4

    iput-object v6, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v6, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "space"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_4
    iget v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->u:I

    const/4 v4, 0x3

    if-ne v1, v4, :cond_5

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->c:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_5
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->d:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_6
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const/16 v4, 0x20

    if-ne v1, v4, :cond_8

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget v1, v1, Lcom/milad/klidboard/b/a;->a:I

    if-ne v1, v7, :cond_7

    iput-object v6, v0, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v6, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    const-string v1, "space"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_7
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->d:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_8
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const/4 v4, -0x1

    if-ne v1, v4, :cond_9

    iput-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->z:Landroid/inputmethodservice/Keyboard$Key;

    goto/16 :goto_0

    :cond_9
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080005

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_a

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v4, Lcom/milad/klidboard/b/e;->f:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_a
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080011

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_b

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget v1, v1, Lcom/milad/klidboard/b/a;->a:I

    if-ne v1, v7, :cond_b

    iput-object v6, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v4, 0x7f0200be

    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_0

    :cond_b
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004a

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_c

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_c

    const-string v1, "1"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_c
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004b

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_d

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_d

    const-string v1, "2"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_d
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004c

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_e

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_e

    const-string v1, "3"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_e
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004d

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_f

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_f

    const-string v1, "4"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_f
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004e

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_10

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_10

    const-string v1, "5"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_10
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f08004f

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_11

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_11

    const-string v1, "6"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_11
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080050

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_12

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_12

    const-string v1, "7"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_12
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080051

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_13

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_13

    const-string v1, "8"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_13
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080052

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_14

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_14

    const-string v1, "9"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_14
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v5

    const v4, 0x7f080049

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v1, v4, :cond_0

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-eqz v1, :cond_0

    const-string v1, "0"

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :cond_15
    move v2, v5

    goto/16 :goto_1

    :cond_16
    invoke-virtual {v0, v9}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {v1, v5}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto/16 :goto_2
.end method

.method a(Ljava/lang/String;Landroid/graphics/Canvas;Landroid/graphics/Paint;II)V
    .locals 2

    int-to-float v0, p4

    int-to-float v1, p5

    invoke-virtual {p2, p1, v0, v1, p3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method public a(Landroid/inputmethodservice/Keyboard$Key;)Z
    .locals 7

    const/16 v6, 0xb

    const/4 v5, 0x0

    const/4 v0, 0x1

    const/4 v1, 0x0

    iget-object v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-static {v2}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "LongPressCon"

    iget-object v4, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v4, v4, v1

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    new-instance v2, Lcom/milad/klidboard/i;

    iget-object v3, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v2, v3}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const/4 v4, -0x3

    if-ne v3, v4, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const/16 v2, 0x20

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    :goto_0
    return v0

    :cond_0
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const/4 v4, -0x1

    if-ne v3, v4, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080006

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto :goto_0

    :cond_1
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080017

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080018

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto :goto_0

    :cond_2
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f08004d

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_3

    iget-boolean v3, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v3, :cond_3

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080053

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto :goto_0

    :cond_3
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f08004e

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_4

    iget-boolean v3, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v3, :cond_4

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080054

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_4
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f08004f

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_5

    iget-boolean v3, p0, Lcom/milad/klidboard/view/KlidBoardView;->d:Z

    if-nez v3, :cond_5

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080055

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_5
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080050

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v3, v4, :cond_6

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080046

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_8

    :cond_6
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v6, :cond_7

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080013

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_7
    move v0, v1

    goto/16 :goto_0

    :cond_8
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080051

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v3, v4, :cond_9

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080047

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_b

    :cond_9
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v6, :cond_a

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080007

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_a
    move v0, v1

    goto/16 :goto_0

    :cond_b
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080052

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v3, v4, :cond_c

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080048

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_e

    :cond_c
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v6, :cond_d

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080008

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_d
    move v0, v1

    goto/16 :goto_0

    :cond_e
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080040

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_f

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f08000e

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_f
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080041

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_10

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f08000a

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_10
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080042

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v3, v4, :cond_11

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f08004c

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_12

    :cond_11
    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f08000b

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_12
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const/16 v4, 0xa

    if-ne v3, v4, :cond_13

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->g()V

    goto/16 :goto_0

    :cond_13
    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v3, v3, v1

    const v4, 0x7f080011

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-ne v3, v4, :cond_14

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v1

    const v3, 0x7f080005

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-interface {v1, v2, v5}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto/16 :goto_0

    :cond_14
    iget v3, p1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v1

    const/16 v4, -0x6c

    if-ne v0, v4, :cond_16

    const/16 v0, 0x2710

    iput v0, p1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    :cond_15
    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    move-result v0

    iput v3, p1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->g:Z

    goto/16 :goto_0

    :cond_16
    iget-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v1

    const v4, 0x7f080049

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    if-eq v0, v4, :cond_17

    iget-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v1

    const v4, 0x7f08003f

    invoke-virtual {v2, v4}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v0, v2, :cond_15

    :cond_17
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ge v0, v6, :cond_15

    move v0, v1

    goto/16 :goto_0
.end method

.method public a(Z)Z
    .locals 1

    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->a(Z)Z

    move-result v0

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->p()V

    return v0
.end method

.method public b()V
    .locals 13

    const/4 v2, 0x2

    const/high16 v12, 0x3f000000    # 0.5f

    const/4 v1, 0x0

    const/4 v11, 0x1

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const/16 v0, 0xb

    new-array v4, v0, [I

    move v0, v1

    :goto_0
    const/16 v5, 0xa

    if-lt v0, v5, :cond_1

    const-string v0, "bg_colorcount"

    invoke-interface {v3, v0, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    const-string v0, "bg_path"

    const-string v6, ""

    invoke-interface {v3, v0, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v6, "bg_type_e"

    invoke-interface {v3, v6, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6

    const-string v7, "bg_color_e"

    invoke-interface {v3, v7, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v7

    const-string v8, "bg_liner_e"

    invoke-interface {v3, v8, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    const-string v9, "bg_circle_e"

    invoke-interface {v3, v9, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v9

    new-instance v3, Landroid/graphics/drawable/ColorDrawable;

    const v10, -0x777778

    invoke-direct {v3, v10}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    if-nez v6, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v0

    sget-object v2, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    :goto_1
    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/KlidBoardView;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_0
    return-void

    :cond_1
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "bg_color_var_"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, "#ff000000"

    invoke-static {v6}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v6

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    aput v5, v4, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    if-ne v6, v11, :cond_3

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/WallpaperManager;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062f\u0633\u062a\u06af\u0627\u0647 \u0634\u0645\u0627 \u0627\u0632 \u062d\u0627\u0644\u062a \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0648\u0627\u0644\u067e\u06cc\u067e\u0631 \u067e\u06cc\u0634\u062a\u06cc\u0628\u0627\u0646\u06cc \u0646\u0645\u06cc\u06a9\u0646\u062f.\u0627\u0632 \u062d\u0627\u0644\u062a \u062f\u06cc\u06af\u0631\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto :goto_1

    :cond_3
    if-ne v6, v2, :cond_5

    if-eqz v0, :cond_0

    :try_start_1
    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto :goto_1

    :cond_4
    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    move-result-object v0

    goto :goto_1

    :catch_1
    move-exception v0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0639\u06a9\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0633\u0628\u06a9\u062a\u0631\u06cc \u062a\u0646\u0638\u06cc\u0645 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto :goto_1

    :catch_2
    move-exception v0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto/16 :goto_1

    :catch_3
    move-exception v0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/KlidBoardView;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto/16 :goto_1

    :cond_5
    const/4 v0, 0x3

    if-ne v6, v0, :cond_f

    if-ne v7, v11, :cond_9

    if-eq v5, v11, :cond_9

    new-array v3, v5, [I

    move v0, v1

    :goto_2
    array-length v5, v3

    if-lt v0, v5, :cond_8

    move-object v4, v3

    :goto_3
    if-nez v8, :cond_b

    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    :goto_4
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3, v0, v4}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    if-ne v7, v2, :cond_6

    move v1, v2

    :cond_6
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    if-ne v7, v2, :cond_7

    if-nez v9, :cond_d

    const v0, -0x42333333    # -0.1f

    invoke-virtual {v3, v12, v0}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    :cond_7
    :goto_5
    move-object v0, v3

    goto/16 :goto_1

    :cond_8
    aget v5, v4, v0

    aput v5, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_9
    add-int/lit8 v0, v5, 0x1

    new-array v3, v0, [I

    move v0, v1

    :goto_6
    array-length v6, v3

    add-int/lit8 v6, v6, -0x1

    if-lt v0, v6, :cond_a

    aget v0, v3, v1

    aput v0, v3, v5

    move-object v4, v3

    goto :goto_3

    :cond_a
    aget v6, v4, v0

    aput v6, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_b
    if-ne v8, v11, :cond_c

    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_c
    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_d
    if-ne v9, v11, :cond_e

    invoke-virtual {v3, v12, v12}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    goto :goto_5

    :cond_e
    const v0, 0x3f8ccccd    # 1.1f

    invoke-virtual {v3, v12, v0}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    goto :goto_5

    :cond_f
    move-object v0, v3

    goto/16 :goto_1
.end method

.method public c()V
    .locals 9

    const v8, 0x7f08000d

    const/4 v7, 0x0

    const/4 v2, 0x0

    new-instance v3, Lcom/milad/klidboard/i;

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v3, v0}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    if-nez v0, :cond_1

    :cond_0
    return-void

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/inputmethodservice/Keyboard$Key;

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v2

    const v5, 0x7f08000c

    invoke-virtual {v3, v5}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-eq v1, v5, :cond_3

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v2

    invoke-virtual {v3, v8}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v1, v5, :cond_2

    :cond_3
    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v1, v1, v2

    invoke-virtual {v3, v8}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ne v1, v5, :cond_4

    const/4 v1, 0x1

    :goto_1
    iget-object v5, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-static {v5}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v5

    const-string v6, "last_multi"

    invoke-interface {v5, v6, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    packed-switch v5, :pswitch_data_0

    :pswitch_0
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v5, Lcom/milad/klidboard/b/e;->k:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v7, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto :goto_0

    :cond_4
    move v1, v2

    goto :goto_1

    :pswitch_1
    new-instance v5, Lcom/milad/klidboard/view/a;

    invoke-direct {v5, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    if-eqz v1, :cond_5

    const-string v1, "\u060c"

    :goto_2
    invoke-virtual {v5, v0, v1}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    const-string v1, ","

    goto :goto_2

    :pswitch_2
    new-instance v5, Lcom/milad/klidboard/view/a;

    invoke-direct {v5, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    if-eqz v1, :cond_6

    const-string v1, "\u061f"

    :goto_3
    invoke-virtual {v5, v0, v1}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto :goto_0

    :cond_6
    const-string v1, "?"

    goto :goto_3

    :pswitch_3
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "!"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_4
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "`"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_5
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "@"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_6
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v5, Lcom/milad/klidboard/b/e;->p:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v7, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :pswitch_7
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v5, Lcom/milad/klidboard/b/e;->q:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v7, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :pswitch_8
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v5, Lcom/milad/klidboard/b/e;->r:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v7, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :pswitch_9
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    sget-object v5, Lcom/milad/klidboard/b/e;->f:Lcom/milad/klidboard/b/e;

    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/drawable/Drawable;

    iput-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object v7, v0, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    goto/16 :goto_0

    :pswitch_a
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "<"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_b
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, ">"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_c
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "|"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_d
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "/"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_e
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "\\"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_f
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "("

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_10
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, ")"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_11
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "\u0628\u0640\u0640\u0640"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

    :pswitch_12
    new-instance v1, Lcom/milad/klidboard/view/a;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/a;-><init>(Lcom/milad/klidboard/view/KlidBoardView;)V

    const-string v5, "123"

    invoke-virtual {v1, v0, v5}, Lcom/milad/klidboard/view/a;->a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V

    goto/16 :goto_0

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

.method public d()Z
    .locals 2

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    :cond_0
    return v0
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->onDraw(Landroid/graphics/Canvas;)V

    new-instance v0, Lcom/milad/klidboard/view/c;

    invoke-direct {v0}, Lcom/milad/klidboard/view/c;-><init>()V

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->H:Lcom/milad/klidboard/b/a;

    iget-boolean v1, v1, Lcom/milad/klidboard/b/a;->b:Z

    iget-object v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->I:Ljava/util/HashMap;

    invoke-virtual {v0, p0, p1, v1, v2}, Lcom/milad/klidboard/view/c;->a(Lcom/milad/klidboard/view/KlidBoardView;Landroid/graphics/Canvas;ZLjava/util/HashMap;)V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    # KlidBoard-milad gestures (swipe-delete, space cursor)
    invoke-static {p0, p1}, Lcom/milad/klidboard/modern/Gestures;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :km_no_gesture

    const/4 v0, 0x1

    return v0

    :km_no_gesture

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->A:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->D:Lcom/milad/klidboard/view/b;

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->E:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/b;->a(Z)V

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->A:Z

    const/4 v0, 0x0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->J:F

    const/4 v0, 0x0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->K:F

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->N:J

    :cond_1
    :goto_0
    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->v:Z

    if-nez v0, :cond_11

    invoke-super {p0, p1}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :goto_1
    return v0

    :cond_2
    if-nez v0, :cond_4

    iget v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->J:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_3

    iget v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->K:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    :cond_3
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->J:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->K:F

    goto :goto_0

    :cond_4
    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->A:Z

    if-eqz v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    iget v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->J:F

    sub-float v0, v1, v0

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_6

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    if-nez v1, :cond_6

    float-to-double v2, v0

    const-wide v4, 0x3f947ae147ae147bL    # 0.02

    cmpl-double v1, v2, v4

    if-gtz v1, :cond_5

    float-to-double v2, v0

    const-wide v4, -0x406b851eb851eb85L    # -0.02

    cmpg-double v1, v2, v4

    if-gez v1, :cond_6

    :cond_5
    iget-wide v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->N:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/16 v6, 0x12c

    sub-long/2addr v4, v6

    cmp-long v1, v2, v4

    if-gez v1, :cond_6

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    :cond_6
    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    if-eqz v1, :cond_7

    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->D:Lcom/milad/klidboard/view/b;

    const/16 v2, 0x30

    const/4 v3, 0x0

    const/4 v4, 0x0

    # 3.6.1: language indicator in the keyboard's palette (modern/LegacyStyle)
    invoke-static {v1, p0, v2, v3, v4}, Lcom/milad/klidboard/modern/LegacyStyle;->showLang(Landroid/widget/PopupWindow;Landroid/view/View;III)V

    :cond_7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_9

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->L:Z

    if-eqz v1, :cond_9

    const/4 v1, 0x0

    cmpl-float v1, v0, v1

    if-lez v1, :cond_a

    const/high16 v1, 0x44e10000    # 1800.0f

    mul-float/2addr v0, v1

    const/high16 v1, 0x43340000    # 180.0f

    cmpl-float v1, v0, v1

    if-ltz v1, :cond_8

    const/high16 v0, 0x43340000    # 180.0f

    :cond_8
    :goto_2
    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->F:Z

    if-eqz v1, :cond_c

    iget-object v2, p0, Lcom/milad/klidboard/view/KlidBoardView;->C:Landroid/widget/LinearLayout;

    iget-boolean v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->E:Z

    if-eqz v1, :cond_b

    const/16 v1, 0xb4

    :goto_3
    int-to-float v1, v1

    add-float/2addr v0, v1

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->setRotation(F)V

    :cond_9
    :goto_4
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x2

    iget v5, p0, Lcom/milad/klidboard/view/KlidBoardView;->J:F

    iget v6, p0, Lcom/milad/klidboard/view/KlidBoardView;->K:F

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    goto/16 :goto_1

    :cond_a
    const/high16 v1, 0x44e10000    # 1800.0f

    mul-float/2addr v0, v1

    const/high16 v1, -0x3ccc0000    # -180.0f

    cmpg-float v1, v0, v1

    if-gtz v1, :cond_8

    const/high16 v0, -0x3ccc0000    # -180.0f

    goto :goto_2

    :cond_b
    const/4 v1, 0x0

    goto :goto_3

    :cond_c
    const/high16 v1, 0x43200000    # 160.0f

    cmpl-float v1, v0, v1

    if-gtz v1, :cond_d

    const/high16 v1, -0x3ce00000    # -160.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_f

    :cond_d
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->G:Landroid/widget/TextView;

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->E:Z

    if-eqz v0, :cond_e

    const-string v0, "\u0641\u0627\u0631\u0633\u06cc"

    :goto_5
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    goto :goto_4

    :cond_e
    const-string v0, "English"

    goto :goto_5

    :cond_f
    iget-object v1, p0, Lcom/milad/klidboard/view/KlidBoardView;->G:Landroid/widget/TextView;

    iget-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->E:Z

    if-nez v0, :cond_10

    const-string v0, "\u0641\u0627\u0631\u0633\u06cc"

    :goto_6
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/KlidBoardView;->M:Z

    goto :goto_4

    :cond_10
    const-string v0, "English"

    goto :goto_6

    :cond_11
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v4

    and-int/lit16 v4, v4, 0xff

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_13

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/16 v1, 0x106

    if-ne v0, v1, :cond_12

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x4

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x1

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    const/4 v0, 0x1

    goto/16 :goto_1

    :cond_12
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    const/4 v1, 0x6

    if-ne v0, v1, :cond_13

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x4

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    const/4 v4, 0x2

    const/4 v5, 0x1

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v5

    const/4 v6, 0x1

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getY(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-super {p0, v0}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    :cond_13
    invoke-super {p0, v8}, Lcom/milad/klidboard/view/d;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    goto/16 :goto_1
.end method

.method public setCapsLock(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->y:Z

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->p()V

    return-void
.end method

.method public setEnterMode(I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->x:I

    invoke-direct {p0}, Lcom/milad/klidboard/view/KlidBoardView;->q()V

    return-void
.end method

.method public setKeyboard(Landroid/inputmethodservice/Keyboard;)V
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    return-void
.end method

.method public setTouchSpace(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/view/KlidBoardView;->A:Z

    return-void
.end method
