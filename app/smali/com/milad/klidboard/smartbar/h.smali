.class public Lcom/milad/klidboard/smartbar/h;
.super Ljava/lang/Object;
.source "SmartBarViewConfig.java"


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lcom/milad/klidboard/b/a;

.field private c:Landroid/widget/ImageView;

.field private d:Landroid/widget/ImageView;

.field private e:Landroid/widget/ImageView;

.field private f:Landroid/widget/ImageView;

.field private g:Landroid/widget/ImageView;

.field private h:Landroid/widget/ImageView;

.field private i:Landroid/widget/ImageView;

.field private j:Landroid/widget/ImageView;

.field private k:Landroid/widget/LinearLayout;

.field private l:Landroid/widget/ImageView;

.field private m:Landroid/content/SharedPreferences;

.field private n:Landroid/widget/LinearLayout;

.field private o:Landroid/widget/ImageView;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/h;->a:Landroid/content/Context;

    return-void
.end method

.method private a()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->a:Landroid/content/Context;

    return-object v0
.end method

.method private a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    .locals 6

    const/high16 v5, 0x40000000    # 2.0f

    :try_start_0
    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v2, 0x42380000    # 46.0f

    mul-float/2addr v1, v2

    float-to-int v1, v1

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

    const/4 v0, 0x0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v3

    int-to-float v3, v3

    int-to-float v4, v1

    div-float/2addr v4, v2

    sub-float/2addr v3, v4

    div-float/2addr v3, v5

    float-to-int v3, v3

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    int-to-float v1, v1

    div-float/2addr v1, v2

    float-to-int v1, v1

    invoke-static {p1, v0, v3, v4, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v0

    move-object v1, v0

    :goto_0
    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v0, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    :goto_1
    return-object v0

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

    const/4 v3, 0x0

    int-to-float v0, v0

    div-float/2addr v0, v1

    float-to-int v0, v0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v1

    invoke-static {p1, v2, v3, v0, v1}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v0

    move-object v1, v0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v0, Landroid/graphics/drawable/ColorDrawable;

    const v1, -0x777778

    invoke-direct {v0, v1}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    goto :goto_1
.end method

.method private a(Lcom/milad/klidboard/smartbar/c;ZZ)V
    .locals 7

    const/4 v6, 0x3

    const/4 v5, 0x1

    const/4 v4, 0x0

    const/high16 v3, -0x1000000

    const/4 v2, -0x1

    if-eqz p2, :cond_0

    if-eqz p3, :cond_1

    :cond_0
    if-nez p2, :cond_3

    if-eqz p3, :cond_3

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->c:Landroid/widget/ImageView;

    const v1, 0x7f020120

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->d:Landroid/widget/ImageView;

    const v1, 0x7f020108

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->o:Landroid/widget/ImageView;

    const v1, 0x7f02011e

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->e:Landroid/widget/ImageView;

    const v1, 0x7f0200c6

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->f:Landroid/widget/ImageView;

    const v1, 0x7f0200c8

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->g:Landroid/widget/ImageView;

    const v1, 0x7f0200fd

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->j:Landroid/widget/ImageView;

    const v1, 0x7f0200ca

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->h:Landroid/widget/ImageView;

    const v1, 0x7f0200c2

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->i:Landroid/widget/ImageView;

    const v1, 0x7f0200f0

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->l:Landroid/widget/ImageView;

    const v1, 0x7f0200c4

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    if-nez p3, :cond_2

    invoke-virtual {p1, v2}, Lcom/milad/klidboard/smartbar/c;->setBackgroundColor(I)V

    :cond_2
    new-array v0, v6, [I

    const/high16 v1, 0x44000000    # 512.0f

    aput v1, v0, v5

    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    invoke-direct {v1, v2, v0}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    invoke-virtual {v1, v4}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->k:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_0
    return-void

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->c:Landroid/widget/ImageView;

    const v1, 0x7f02011f

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->d:Landroid/widget/ImageView;

    const v1, 0x7f020107

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->o:Landroid/widget/ImageView;

    const v1, 0x7f02011d

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->e:Landroid/widget/ImageView;

    const v1, 0x7f0200c5

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->f:Landroid/widget/ImageView;

    const v1, 0x7f0200c7

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->g:Landroid/widget/ImageView;

    const v1, 0x7f0200fc

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->j:Landroid/widget/ImageView;

    const v1, 0x7f0200c9

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->h:Landroid/widget/ImageView;

    const v1, 0x7f0200c1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->i:Landroid/widget/ImageView;

    const v1, 0x7f0200ef

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->l:Landroid/widget/ImageView;

    const v1, 0x7f0200c3

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p1, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setTextColor(I)V

    if-nez p3, :cond_4

    invoke-virtual {p1, v3}, Lcom/milad/klidboard/smartbar/c;->setBackgroundColor(I)V

    :cond_4
    new-array v0, v6, [I

    aput v2, v0, v5

    new-instance v1, Landroid/graphics/drawable/GradientDrawable;

    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    invoke-direct {v1, v2, v0}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    invoke-virtual {v1, v4}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->k:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0
.end method

.method private b(Lcom/milad/klidboard/smartbar/c;)V
    .locals 6

    const/4 v5, 0x1

    const/16 v2, 0x8

    const/4 v1, 0x0

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->d:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_emoji"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    :goto_0
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->c:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_tool"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    move v0, v1

    :goto_1
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->o:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_google"

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    move v0, v1

    :goto_2
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->e:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_ctl"

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_3

    move v0, v1

    :goto_3
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->f:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_ctr"

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_4

    move v0, v1

    :goto_4
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->g:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_alls"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    move v0, v1

    :goto_5
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->n:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_guesslay"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    move v0, v1

    :goto_6
    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->j:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_cut"

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_7

    move v0, v1

    :goto_7
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->h:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_copy"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    move v0, v1

    :goto_8
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->i:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_paste"

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_9

    move v0, v1

    :goto_9
    invoke-virtual {v3, v0}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->l:Landroid/widget/ImageView;

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v4, "sbar_ch_cp"

    invoke-interface {v3, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_a

    :goto_a
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void

    :cond_0
    move v0, v2

    goto/16 :goto_0

    :cond_1
    move v0, v2

    goto/16 :goto_1

    :cond_2
    move v0, v2

    goto/16 :goto_2

    :cond_3
    move v0, v2

    goto :goto_3

    :cond_4
    move v0, v2

    goto :goto_4

    :cond_5
    move v0, v2

    goto :goto_5

    :cond_6
    const/4 v0, 0x4

    goto :goto_6

    :cond_7
    move v0, v2

    goto :goto_7

    :cond_8
    move v0, v2

    goto :goto_8

    :cond_9
    move v0, v2

    goto :goto_9

    :cond_a
    move v1, v2

    goto :goto_a
.end method


# virtual methods
.method public a(Landroid/widget/LinearLayout;Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 4

    const v0, 0x7f0d00d4

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->c:Landroid/widget/ImageView;

    const v0, 0x7f0d00d3

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->d:Landroid/widget/ImageView;

    const v0, 0x7f0d00d5

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->o:Landroid/widget/ImageView;

    const v0, 0x7f0d00d6

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->e:Landroid/widget/ImageView;

    const v0, 0x7f0d00d7

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->f:Landroid/widget/ImageView;

    const v0, 0x7f0d00d8

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->g:Landroid/widget/ImageView;

    const v0, 0x7f0d00dd

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->j:Landroid/widget/ImageView;

    const v0, 0x7f0d00de

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->h:Landroid/widget/ImageView;

    const v0, 0x7f0d00df

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->i:Landroid/widget/ImageView;

    const v0, 0x7f0d00e0

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->l:Landroid/widget/ImageView;

    const v0, 0x7f0d00e1

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->k:Landroid/widget/LinearLayout;

    const v0, 0x7f0d00d9

    invoke-virtual {p1, v0}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->n:Landroid/widget/LinearLayout;

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    new-instance v0, Lcom/milad/klidboard/b/a;

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/h;->b:Lcom/milad/klidboard/b/a;

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->b:Lcom/milad/klidboard/b/a;

    iget-boolean v0, v0, Lcom/milad/klidboard/b/a;->b:Z

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/h;->m:Landroid/content/SharedPreferences;

    const-string v2, "sbarkbtheme"

    const/4 v3, 0x1

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    invoke-direct {p0, p2, v0, v1}, Lcom/milad/klidboard/smartbar/h;->a(Lcom/milad/klidboard/smartbar/c;ZZ)V

    invoke-direct {p0, p2}, Lcom/milad/klidboard/smartbar/h;->b(Lcom/milad/klidboard/smartbar/c;)V

    if-eqz v1, :cond_0

    invoke-virtual {p0, p2}, Lcom/milad/klidboard/smartbar/h;->a(Lcom/milad/klidboard/smartbar/c;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->d:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/i;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/i;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->c:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/k;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/k;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->o:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/l;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/l;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->e:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/m;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/m;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->f:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/n;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/n;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->g:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/o;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/o;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->j:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/p;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/p;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->h:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/q;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/q;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->i:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/r;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/r;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->l:Landroid/widget/ImageView;

    new-instance v1, Lcom/milad/klidboard/smartbar/j;

    invoke-direct {v1, p0, p3}, Lcom/milad/klidboard/smartbar/j;-><init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p2}, Lcom/milad/klidboard/smartbar/c;->f()V

    return-void
.end method

.method public a(Lcom/milad/klidboard/smartbar/c;)V
    .locals 13

    const/4 v2, 0x2

    const/high16 v12, 0x3f000000    # 0.5f

    const/4 v1, 0x0

    const/4 v11, 0x1

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->a:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const/16 v0, 0xb

    new-array v4, v0, [I

    move v0, v1

    :goto_0
    const/16 v5, 0xa

    if-lt v0, v5, :cond_2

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

    if-nez v6, :cond_4

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->b:Lcom/milad/klidboard/b/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v0

    sget-object v3, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v2, v0}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v2, v0, Landroid/graphics/drawable/NinePatchDrawable;

    if-eqz v2, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/h;->b:Lcom/milad/klidboard/b/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v0

    sget-object v3, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {v2, v0}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getNinePatchChunk()[B

    move-result-object v2

    new-instance v3, Landroid/graphics/drawable/NinePatchDrawable;

    new-instance v4, Landroid/graphics/Rect;

    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    const/4 v5, 0x0

    invoke-direct {v3, v0, v2, v4, v5}, Landroid/graphics/drawable/NinePatchDrawable;-><init>(Landroid/graphics/Bitmap;[BLandroid/graphics/Rect;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    const/high16 v4, 0x42380000    # 46.0f

    mul-float/2addr v2, v4

    float-to-int v2, v2

    invoke-virtual {v3, v1, v1, v0, v2}, Landroid/graphics/drawable/NinePatchDrawable;->setBounds(IIII)V

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v2, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    new-instance v0, Landroid/graphics/Canvas;

    invoke-direct {v0, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {v3, v0}, Landroid/graphics/drawable/NinePatchDrawable;->draw(Landroid/graphics/Canvas;)V

    new-instance v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-direct {v0, v1}, Landroid/graphics/drawable/BitmapDrawable;-><init>(Landroid/graphics/Bitmap;)V

    :cond_0
    :goto_1
    invoke-virtual {p1, v0}, Lcom/milad/klidboard/smartbar/c;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    return-void

    :cond_2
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

    goto/16 :goto_0

    :cond_3
    instance-of v1, v0, Landroid/graphics/drawable/ColorDrawable;

    if-nez v1, :cond_0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/smartbar/h;->a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;

    move-result-object v0

    goto :goto_1

    :cond_4
    if-ne v6, v11, :cond_5

    :try_start_0
    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/WallpaperManager;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/smartbar/h;->a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result-object v0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062f\u0633\u062a\u06af\u0627\u0647 \u0634\u0645\u0627 \u0627\u0632 \u062d\u0627\u0644\u062a \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u0627\u0632 \u0648\u0627\u0644\u067e\u06cc\u067e\u0631 \u067e\u06cc\u0634\u062a\u06cc\u0628\u0627\u0646\u06cc \u0646\u0645\u06cc\u06a9\u0646\u062f.\u0627\u0632 \u062d\u0627\u0644\u062a \u062f\u06cc\u06af\u0631\u06cc \u0627\u0633\u062a\u0641\u0627\u062f\u0647 \u06a9\u0646\u06cc\u062f"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto :goto_1

    :cond_5
    if-ne v6, v2, :cond_7

    if-eqz v0, :cond_1

    :try_start_1
    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_6

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto :goto_1

    :cond_6
    invoke-direct {p0, v0}, Lcom/milad/klidboard/smartbar/h;->a(Landroid/graphics/Bitmap;)Landroid/graphics/drawable/Drawable;
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    move-result-object v0

    goto :goto_1

    :catch_1
    move-exception v0

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0639\u06a9\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0633\u0628\u06a9\u062a\u0631\u06cc \u062a\u0646\u0638\u06cc\u0645 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto/16 :goto_1

    :catch_2
    move-exception v0

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto/16 :goto_1

    :catch_3
    move-exception v0

    invoke-direct {p0}, Lcom/milad/klidboard/smartbar/h;->a()Landroid/content/Context;

    move-result-object v0

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    invoke-static {v0, v1, v11}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    move-object v0, v3

    goto/16 :goto_1

    :cond_7
    const/4 v0, 0x3

    if-ne v6, v0, :cond_11

    if-ne v7, v11, :cond_b

    if-eq v5, v11, :cond_b

    new-array v3, v5, [I

    move v0, v1

    :goto_2
    array-length v5, v3

    if-lt v0, v5, :cond_a

    move-object v4, v3

    :goto_3
    if-nez v8, :cond_d

    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    :goto_4
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v3, v0, v4}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    if-ne v7, v2, :cond_8

    move v1, v2

    :cond_8
    invoke-virtual {v3, v1}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    if-ne v7, v2, :cond_9

    if-nez v9, :cond_f

    const v0, -0x42333333    # -0.1f

    invoke-virtual {v3, v12, v0}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    :cond_9
    :goto_5
    move-object v0, v3

    goto/16 :goto_1

    :cond_a
    aget v5, v4, v0

    aput v5, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_b
    add-int/lit8 v0, v5, 0x1

    new-array v3, v0, [I

    move v0, v1

    :goto_6
    array-length v6, v3

    add-int/lit8 v6, v6, -0x1

    if-lt v0, v6, :cond_c

    aget v0, v3, v1

    aput v0, v3, v5

    move-object v4, v3

    goto :goto_3

    :cond_c
    aget v6, v4, v0

    aput v6, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_6

    :cond_d
    if-ne v8, v11, :cond_e

    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_e
    sget-object v0, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_f
    if-ne v9, v11, :cond_10

    invoke-virtual {v3, v12, v12}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    goto :goto_5

    :cond_10
    const v0, 0x3f8ccccd    # 1.1f

    invoke-virtual {v3, v12, v0}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    goto :goto_5

    :cond_11
    move-object v0, v3

    goto/16 :goto_1
.end method
