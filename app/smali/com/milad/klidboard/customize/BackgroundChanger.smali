.class public Lcom/milad/klidboard/customize/BackgroundChanger;
.super Landroid/app/Activity;
.source "BackgroundChanger.java"


# instance fields
.field a:[I

.field b:[I

.field c:[I

.field d:[I

.field e:[I

.field protected f:I

.field protected g:I

.field protected h:I

.field protected i:I

.field protected j:I

.field private k:Landroid/widget/RadioGroup;

.field private l:Landroid/widget/RadioGroup;

.field private m:Landroid/widget/RadioGroup;

.field private n:Landroid/widget/RadioGroup;

.field private o:Ljava/lang/String;

.field private p:Z

.field private q:I

.field private r:Landroid/view/View$OnClickListener;

.field private s:Landroid/widget/CompoundButton$OnCheckedChangeListener;


# direct methods
.method public constructor <init>()V
    .locals 8

    const/4 v7, 0x3

    const/4 v6, 0x2

    const/4 v5, 0x1

    const/4 v4, 0x0

    const/16 v3, 0xa

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    new-array v0, v3, [I

    const v1, 0x7f0d0035

    aput v1, v0, v6

    const v1, 0x7f0d0039

    aput v1, v0, v7

    const/4 v1, 0x4

    const v2, 0x7f0d003d

    aput v2, v0, v1

    const/4 v1, 0x5

    const v2, 0x7f0d0041

    aput v2, v0, v1

    const/4 v1, 0x6

    const v2, 0x7f0d0045

    aput v2, v0, v1

    const/4 v1, 0x7

    const v2, 0x7f0d0049

    aput v2, v0, v1

    const/16 v1, 0x8

    const v2, 0x7f0d004d

    aput v2, v0, v1

    const/16 v1, 0x9

    const v2, 0x7f0d0051

    aput v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->a:[I

    new-array v0, v3, [I

    fill-array-data v0, :array_0

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->b:[I

    new-array v0, v3, [I

    fill-array-data v0, :array_1

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->c:[I

    new-array v0, v3, [I

    const v1, 0x7f0d002f

    aput v1, v0, v5

    const v1, 0x7f0d0032

    aput v1, v0, v6

    const v1, 0x7f0d0036

    aput v1, v0, v7

    const/4 v1, 0x4

    const v2, 0x7f0d003a

    aput v2, v0, v1

    const/4 v1, 0x5

    const v2, 0x7f0d003e

    aput v2, v0, v1

    const/4 v1, 0x6

    const v2, 0x7f0d0042

    aput v2, v0, v1

    const/4 v1, 0x7

    const v2, 0x7f0d0046

    aput v2, v0, v1

    const/16 v1, 0x8

    const v2, 0x7f0d004a

    aput v2, v0, v1

    const/16 v1, 0x9

    const v2, 0x7f0d004e

    aput v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->d:[I

    new-array v0, v3, [I

    const-string v1, "#ff000000"

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    aput v1, v0, v4

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    iput v5, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iput v4, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->q:I

    new-instance v0, Lcom/milad/klidboard/customize/c;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/customize/c;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->r:Landroid/view/View$OnClickListener;

    new-instance v0, Lcom/milad/klidboard/customize/f;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/customize/f;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->s:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    return-void

    nop

    :array_0
    .array-data 4
        0x7f0d002d
        0x7f0d0030
        0x7f0d0033
        0x7f0d0037
        0x7f0d003b
        0x7f0d003f
        0x7f0d0043
        0x7f0d0047
        0x7f0d004b
        0x7f0d004f
    .end array-data

    :array_1
    .array-data 4
        0x7f0d002e
        0x7f0d0031
        0x7f0d0034
        0x7f0d0038
        0x7f0d003c
        0x7f0d0040
        0x7f0d0044
        0x7f0d0048
        0x7f0d004c
        0x7f0d0050
    .end array-data
.end method

.method private a(Landroid/widget/RadioGroup;[I)I
    .locals 4

    const/4 v1, 0x0

    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result v2

    move v0, v1

    :goto_0
    array-length v3, p2

    if-lt v0, v3, :cond_1

    move v0, v1

    :cond_0
    return v0

    :cond_1
    aget v3, p2, v0

    if-eq v3, v2, :cond_0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/BackgroundChanger;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->q:I

    return v0
.end method

.method private a(I)V
    .locals 7

    const/16 v6, 0xa

    const/4 v5, 0x2

    const/4 v2, 0x1

    const/4 v4, 0x0

    iget-boolean v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->p:Z

    if-nez v0, :cond_0

    invoke-direct {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c()V

    :cond_0
    move v0, v2

    :goto_0
    if-lt v0, v6, :cond_2

    if-nez p1, :cond_3

    :cond_1
    :goto_1
    return-void

    :cond_2
    iget-object v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->d:[I

    aget v1, v1, v0

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    const/16 v3, 0x8

    invoke-virtual {v1, v3}, Landroid/view/View;->setVisibility(I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    move v1, v2

    :goto_2
    if-lt v1, p1, :cond_4

    if-eq p1, v6, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->d:[I

    aget v0, v0, p1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->b:[I

    aget v0, v0, p1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->c:[I

    aget v0, v0, p1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setEnabled(Z)V

    if-lt p1, v5, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->a:[I

    aget v0, v0, p1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/CheckBox;

    invoke-virtual {v0, v4}, Landroid/widget/CheckBox;->setChecked(Z)V

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->d:[I

    aget v0, v0, v1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->b:[I

    aget v0, v0, v1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->c:[I

    aget v0, v0, v1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setEnabled(Z)V

    if-lt v1, v5, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->a:[I

    aget v0, v0, v1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/CheckBox;

    invoke-virtual {v0, v2}, Landroid/widget/CheckBox;->setChecked(Z)V

    :cond_5
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_2
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/BackgroundChanger;I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->q:I

    return-void
.end method

.method private b()V
    .locals 7

    const/4 v6, 0x1

    const/4 v1, 0x0

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    move v0, v1

    :goto_0
    const/16 v3, 0xa

    if-lt v0, v3, :cond_0

    const-string v0, "bg_colorcount"

    invoke-interface {v2, v0, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    const-string v0, "bg_path"

    const-string v3, ""

    invoke-interface {v2, v0, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->o:Ljava/lang/String;

    iget v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    invoke-direct {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(I)V

    iput-boolean v6, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->p:Z

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->k:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->a:[I

    const-string v4, "bg_type_e"

    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    aget v3, v3, v4

    invoke-virtual {v0, v3}, Landroid/widget/RadioGroup;->check(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->m:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->b:[I

    const-string v4, "bg_color_e"

    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    aget v3, v3, v4

    invoke-virtual {v0, v3}, Landroid/widget/RadioGroup;->check(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->l:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->c:[I

    const-string v4, "bg_liner_e"

    invoke-interface {v2, v4, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    aget v3, v3, v4

    invoke-virtual {v0, v3}, Landroid/widget/RadioGroup;->check(I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->n:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->d:[I

    const-string v4, "bg_circle_e"

    invoke-interface {v2, v4, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2

    aget v2, v3, v2

    invoke-virtual {v0, v2}, Landroid/widget/RadioGroup;->check(I)V

    iput-boolean v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->p:Z

    invoke-direct {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c()V

    return-void

    :cond_0
    iget-object v3, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "bg_color_var_"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "#ff000000"

    invoke-static {v5}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v5

    invoke-interface {v2, v4, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    aput v4, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method static synthetic b(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c()V

    return-void
.end method

.method static synthetic b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(I)V

    return-void
.end method

.method private declared-synchronized c()V
    .locals 9

    const v5, 0x7f0d0022

    const/high16 v8, 0x40000000    # 2.0f

    const/4 v1, 0x0

    monitor-enter p0

    const v0, 0x7f0d001a

    :try_start_0
    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    const v3, 0x7f0d0016

    if-ne v2, v3, :cond_4

    const v1, 0x7f0d001c

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->o:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_1

    :cond_0
    :goto_0
    monitor-exit p0

    return-void

    :cond_1
    :try_start_1
    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->o:Ljava/lang/String;

    invoke-static {v2}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-result-object v2

    if-nez v2, :cond_2

    :try_start_2
    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, -0x1

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0

    :catch_0
    move-exception v1

    :try_start_3
    invoke-virtual {v1}, Ljava/lang/Exception;->printStackTrace()V

    const-string v1, "\u062e\u0637\u0627:\u0644\u0637\u0641\u0627 \u0645\u062c\u062f\u062f\u0627 \u0639\u06a9\u0633 \u067e\u0633 \u0632\u0645\u06cc\u0646\u0647 \u0631\u0627 \u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f!"

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/Toast;->show()V

    new-instance v1, Landroid/graphics/drawable/ColorDrawable;

    const/4 v2, -0x1

    invoke-direct {v1, v2}, Landroid/graphics/drawable/ColorDrawable;-><init>(I)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto :goto_0

    :cond_2
    const/high16 v3, 0x437a0000    # 250.0f

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->getResources()Landroid/content/res/Resources;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v4

    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v3, v4

    float-to-int v3, v3

    const/high16 v4, 0x43160000    # 150.0f

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v4, v5

    float-to-int v4, v4

    int-to-float v5, v3

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    int-to-float v6, v6

    div-float/2addr v5, v6

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    int-to-float v6, v6

    mul-float/2addr v6, v5

    int-to-float v7, v4

    cmpl-float v6, v6, v7

    if-ltz v6, :cond_3

    const/4 v3, 0x0

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    int-to-float v6, v6

    int-to-float v7, v4

    div-float/2addr v7, v5

    sub-float/2addr v6, v7

    div-float/2addr v6, v8

    float-to-int v6, v6

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v7

    int-to-float v4, v4

    div-float/2addr v4, v5

    float-to-int v4, v4

    invoke-static {v2, v3, v6, v7, v4}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v2

    :goto_1
    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    const-string v0, "\u0627\u0646\u062a\u062e\u0627\u0628 \u0634\u062f\u0647"

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto/16 :goto_0

    :cond_3
    int-to-float v4, v4

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v4, v5

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v5

    int-to-float v5, v5

    int-to-float v6, v3

    div-float/2addr v6, v4

    sub-float/2addr v5, v6

    div-float/2addr v5, v8

    float-to-int v5, v5

    const/4 v6, 0x0

    int-to-float v3, v3

    div-float/2addr v3, v4

    float-to-int v3, v3

    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    invoke-static {v2, v5, v6, v3, v4}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v2

    goto :goto_1

    :cond_4
    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->f:I

    const v3, 0x7f0d0015

    if-ne v2, v3, :cond_0

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    const v3, 0x7f0d0021

    if-ne v2, v3, :cond_8

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    const/4 v3, 0x1

    if-eq v2, v3, :cond_8

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    new-array v2, v2, [I

    move v3, v1

    :goto_2
    array-length v4, v2

    if-lt v3, v4, :cond_7

    move-object v3, v2

    :goto_3
    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->h:I

    const v4, 0x7f0d0027

    if-ne v2, v4, :cond_a

    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->LEFT_RIGHT:Landroid/graphics/drawable/GradientDrawable$Orientation;

    :goto_4
    new-instance v4, Landroid/graphics/drawable/GradientDrawable;

    invoke-direct {v4, v2, v3}, Landroid/graphics/drawable/GradientDrawable;-><init>(Landroid/graphics/drawable/GradientDrawable$Orientation;[I)V

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    if-ne v2, v5, :cond_5

    const/4 v1, 0x2

    :cond_5
    invoke-virtual {v4, v1}, Landroid/graphics/drawable/GradientDrawable;->setGradientType(I)V

    iget v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->g:I

    if-ne v1, v5, :cond_6

    iget v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->i:I

    const v2, 0x7f0d002c

    if-ne v1, v2, :cond_c

    const/high16 v1, 0x3f000000    # 0.5f

    const v2, -0x42333333    # -0.1f

    invoke-virtual {v4, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    :cond_6
    :goto_5
    invoke-virtual {v0, v4}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    goto/16 :goto_0

    :cond_7
    iget-object v4, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    aget v4, v4, v3

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_8
    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    add-int/lit8 v2, v2, 0x1

    new-array v2, v2, [I

    move v3, v1

    :goto_6
    array-length v4, v2

    add-int/lit8 v4, v4, -0x1

    if-lt v3, v4, :cond_9

    iget v3, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    const/4 v4, 0x0

    aget v4, v2, v4

    aput v4, v2, v3

    move-object v3, v2

    goto :goto_3

    :cond_9
    iget-object v4, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    aget v4, v4, v3

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    :cond_a
    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->h:I

    const v4, 0x7f0d0025

    if-ne v2, v4, :cond_b

    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->TOP_BOTTOM:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_b
    sget-object v2, Landroid/graphics/drawable/GradientDrawable$Orientation;->TL_BR:Landroid/graphics/drawable/GradientDrawable$Orientation;

    goto :goto_4

    :cond_c
    iget v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->i:I

    const v2, 0x7f0d002b

    if-ne v1, v2, :cond_d

    const/high16 v1, 0x3f000000    # 0.5f

    const/high16 v2, 0x3f000000    # 0.5f

    invoke-virtual {v4, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V

    goto :goto_5

    :cond_d
    const/high16 v1, 0x3f000000    # 0.5f

    const v2, 0x3f8ccccd    # 1.1f

    invoke-virtual {v4, v1, v2}, Landroid/graphics/drawable/GradientDrawable;->setGradientCenter(FF)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_5
.end method

.method static synthetic c(Lcom/milad/klidboard/customize/BackgroundChanger;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->p:Z

    return v0
.end method


# virtual methods
.method a()V
    .locals 4

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v0, "bg_type_e"

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->k:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->a:[I

    invoke-direct {p0, v2, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Landroid/widget/RadioGroup;[I)I

    move-result v2

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_color_e"

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->m:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->b:[I

    invoke-direct {p0, v2, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Landroid/widget/RadioGroup;[I)I

    move-result v2

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_liner_e"

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->l:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->c:[I

    invoke-direct {p0, v2, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Landroid/widget/RadioGroup;[I)I

    move-result v2

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_circle_e"

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->n:Landroid/widget/RadioGroup;

    sget-object v3, Lcom/milad/klidboard/customize/b;->d:[I

    invoke-direct {p0, v2, v3}, Lcom/milad/klidboard/customize/BackgroundChanger;->a(Landroid/widget/RadioGroup;[I)I

    move-result v2

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const/4 v0, 0x0

    :goto_0
    const/16 v2, 0xa

    if-lt v0, v2, :cond_0

    const-string v0, "bg_colorcount"

    iget v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_path"

    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->o:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_change"

    const/4 v2, 0x1

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "bg_color_var_"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->e:[I

    aget v3, v3, v0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onActivityResult(IILandroid/content/Intent;)V

    const/4 v0, -0x1

    if-ne p2, v0, :cond_done

    if-eqz p3, :cond_done

    # KlidBoard-modern: copy the picked image into private storage (works with the Android 13+ photo picker, no storage permission)
    invoke-static {p0, p3}, Lcom/milad/klidboard/modern/Modern;->importBackground(Landroid/app/Activity;Landroid/content/Intent;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_done

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->o:Ljava/lang/String;

    invoke-direct {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->c()V

    :cond_done
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5

    const/16 v4, 0xa

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v0, 0x7f030001

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->setContentView(I)V

    const v0, 0x7f0d0014

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->k:Landroid/widget/RadioGroup;

    const v0, 0x7f0d0024

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->l:Landroid/widget/RadioGroup;

    const v0, 0x7f0d001f

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->m:Landroid/widget/RadioGroup;

    const v0, 0x7f0d0029

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RadioGroup;

    iput-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->n:Landroid/widget/RadioGroup;

    const v0, 0x7f0d0019

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ScrollView;

    const/4 v1, 0x0

    :goto_0
    if-lt v1, v4, :cond_0

    const/4 v1, 0x2

    move v2, v1

    :goto_1
    if-lt v2, v4, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->k:Landroid/widget/RadioGroup;

    new-instance v2, Lcom/milad/klidboard/customize/g;

    invoke-direct {v2, p0, v0}, Lcom/milad/klidboard/customize/g;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;Landroid/widget/ScrollView;)V

    invoke-virtual {v1, v2}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->m:Landroid/widget/RadioGroup;

    new-instance v1, Lcom/milad/klidboard/customize/h;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/h;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->l:Landroid/widget/RadioGroup;

    new-instance v1, Lcom/milad/klidboard/customize/i;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/i;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->n:Landroid/widget/RadioGroup;

    new-instance v1, Lcom/milad/klidboard/customize/j;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/j;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    invoke-virtual {v0, v1}, Landroid/widget/RadioGroup;->setOnCheckedChangeListener(Landroid/widget/RadioGroup$OnCheckedChangeListener;)V

    const v0, 0x7f0d001d

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/customize/k;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/k;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f0d0012

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/customize/l;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/l;-><init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-direct {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b()V

    return-void

    :cond_0
    iget-object v2, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->b:[I

    aget v2, v2, v1

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->r:Landroid/view/View$OnClickListener;

    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iget-object v1, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->a:[I

    aget v1, v1, v2

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/BackgroundChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/CheckBox;

    iget-object v3, p0, Lcom/milad/klidboard/customize/BackgroundChanger;->s:Landroid/widget/CompoundButton$OnCheckedChangeListener;

    invoke-virtual {v1, v3}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    add-int/lit8 v1, v2, 0x1

    move v2, v1

    goto :goto_1
.end method

.method protected onDestroy()V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method protected onPause()V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/BackgroundChanger;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    return-void
.end method
