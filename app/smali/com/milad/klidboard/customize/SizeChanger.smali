.class public Lcom/milad/klidboard/customize/SizeChanger;
.super Landroid/app/Activity;
.source "SizeChanger.java"


# instance fields
.field protected a:I

.field private b:I

.field private c:I

.field private d:Z

.field private e:Z

.field private f:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/SizeChanger;I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/customize/SizeChanger;->b:I

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/SizeChanger;Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    return-void
.end method

.method static synthetic b(Lcom/milad/klidboard/customize/SizeChanger;I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/customize/SizeChanger;->c:I

    return-void
.end method

.method static synthetic b(Lcom/milad/klidboard/customize/SizeChanger;Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    return-void
.end method

.method static synthetic c(Lcom/milad/klidboard/customize/SizeChanger;I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/customize/SizeChanger;->f:I

    return-void
.end method


# virtual methods
.method a()V
    .locals 3

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "man_size"

    iget-boolean v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    const-string v1, "man_gap"

    iget-boolean v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    const-string v1, "size_p"

    iget v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->b:I

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v1, "size_l"

    iget v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->c:I

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v1, "size_g"

    iget v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->f:I

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v1, "size_hg"

    iget v2, p0, Lcom/milad/klidboard/customize/SizeChanger;->a:I

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    const-string v1, "size_change"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 13

    const/16 v12, 0x32

    const/4 v11, 0x0

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v0, 0x7f030005

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/SizeChanger;->setContentView(I)V

    const v0, 0x7f0d0068

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/SeekBar;

    const v1, 0x7f0d006a

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/SeekBar;

    const v2, 0x7f0d006d

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/SeekBar;

    const v3, 0x7f0d006f

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/SeekBar;

    const v4, 0x7f0d0069

    invoke-virtual {p0, v4}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/TextView;

    const v5, 0x7f0d006b

    invoke-virtual {p0, v5}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v5

    check-cast v5, Landroid/widget/TextView;

    const v6, 0x7f0d006e

    invoke-virtual {p0, v6}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v6

    check-cast v6, Landroid/widget/TextView;

    const v7, 0x7f0d0070

    invoke-virtual {p0, v7}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v7

    check-cast v7, Landroid/widget/TextView;

    const v8, 0x7f0d0067

    invoke-virtual {p0, v8}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v8

    check-cast v8, Landroid/widget/CheckBox;

    const v9, 0x7f0d006c

    invoke-virtual {p0, v9}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v9

    check-cast v9, Landroid/widget/CheckBox;

    new-instance v10, Lcom/milad/klidboard/customize/x;

    invoke-direct {v10, p0, v0, v4, v5}, Lcom/milad/klidboard/customize/x;-><init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/SeekBar;Landroid/widget/TextView;Landroid/widget/TextView;)V

    invoke-virtual {v0, v10}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {v1, v10}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    new-instance v4, Lcom/milad/klidboard/customize/y;

    invoke-direct {v4, p0, v6}, Lcom/milad/klidboard/customize/y;-><init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/TextView;)V

    invoke-virtual {v2, v4}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    new-instance v4, Lcom/milad/klidboard/customize/z;

    invoke-direct {v4, p0, v7}, Lcom/milad/klidboard/customize/z;-><init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/TextView;)V

    invoke-virtual {v3, v4}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    new-instance v4, Lcom/milad/klidboard/customize/aa;

    invoke-direct {v4, p0, v0, v1}, Lcom/milad/klidboard/customize/aa;-><init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V

    invoke-virtual {v8, v4}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    new-instance v4, Lcom/milad/klidboard/customize/ab;

    invoke-direct {v4, p0, v2, v3}, Lcom/milad/klidboard/customize/ab;-><init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V

    invoke-virtual {v9, v4}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    const v4, 0x7f0d0012

    invoke-virtual {p0, v4}, Lcom/milad/klidboard/customize/SizeChanger;->findViewById(I)Landroid/view/View;

    move-result-object v4

    new-instance v5, Lcom/milad/klidboard/customize/ac;

    invoke-direct {v5, p0}, Lcom/milad/klidboard/customize/ac;-><init>(Lcom/milad/klidboard/customize/SizeChanger;)V

    invoke-virtual {v4, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v4

    const-string v5, "man_size"

    invoke-interface {v4, v5, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    iput-boolean v5, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    const-string v5, "man_gap"

    invoke-interface {v4, v5, v11}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    iput-boolean v5, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    const-string v5, "size_p"

    invoke-interface {v4, v5, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, p0, Lcom/milad/klidboard/customize/SizeChanger;->b:I

    const-string v5, "size_l"

    invoke-interface {v4, v5, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, p0, Lcom/milad/klidboard/customize/SizeChanger;->c:I

    const-string v5, "size_g"

    invoke-interface {v4, v5, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    iput v5, p0, Lcom/milad/klidboard/customize/SizeChanger;->f:I

    const-string v5, "size_hg"

    invoke-interface {v4, v5, v11}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v4

    iput v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->a:I

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    invoke-virtual {v8, v4}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    invoke-virtual {v9, v4}, Landroid/widget/CheckBox;->setChecked(Z)V

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    invoke-virtual {v0, v4}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->d:Z

    invoke-virtual {v1, v4}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    invoke-virtual {v2, v4}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget-boolean v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->e:Z

    invoke-virtual {v3, v4}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget v4, p0, Lcom/milad/klidboard/customize/SizeChanger;->b:I

    add-int/lit8 v4, v4, -0x14

    invoke-virtual {v0, v4}, Landroid/widget/SeekBar;->setProgress(I)V

    iget v0, p0, Lcom/milad/klidboard/customize/SizeChanger;->c:I

    add-int/lit8 v0, v0, -0x14

    invoke-virtual {v1, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    iget v0, p0, Lcom/milad/klidboard/customize/SizeChanger;->f:I

    invoke-virtual {v2, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    iget v0, p0, Lcom/milad/klidboard/customize/SizeChanger;->a:I

    invoke-virtual {v3, v0}, Landroid/widget/SeekBar;->setProgress(I)V

    return-void
.end method

.method protected onDestroy()V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/SizeChanger;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method protected onPause()V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/SizeChanger;->a()V

    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    return-void
.end method
