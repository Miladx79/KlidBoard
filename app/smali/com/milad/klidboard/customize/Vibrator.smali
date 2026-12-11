.class public Lcom/milad/klidboard/customize/Vibrator;
.super Landroid/app/Activity;
.source "Vibrator.java"


# instance fields
.field private a:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/Vibrator;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/customize/Vibrator;->a:I

    return v0
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/Vibrator;I)V
    .locals 0

    iput p1, p0, Lcom/milad/klidboard/customize/Vibrator;->a:I

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    const v3, 0x7f0d0072

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v0, 0x7f030006

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/Vibrator;->setContentView(I)V

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    const-string v0, "vibval"

    const/16 v2, 0xa

    invoke-interface {v1, v0, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/customize/Vibrator;->a:I

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/customize/Vibrator;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/SeekBar;

    new-instance v2, Lcom/milad/klidboard/customize/ae;

    invoke-direct {v2, p0, v1}, Lcom/milad/klidboard/customize/ae;-><init>(Lcom/milad/klidboard/customize/Vibrator;Landroid/content/SharedPreferences;)V

    invoke-virtual {v0, v2}, Landroid/widget/SeekBar;->setOnSeekBarChangeListener(Landroid/widget/SeekBar$OnSeekBarChangeListener;)V

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/customize/Vibrator;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/SeekBar;

    iget v1, p0, Lcom/milad/klidboard/customize/Vibrator;->a:I

    invoke-virtual {v0, v1}, Landroid/widget/SeekBar;->setProgress(I)V

    return-void
.end method
