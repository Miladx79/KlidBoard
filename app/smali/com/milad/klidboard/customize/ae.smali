.class Lcom/milad/klidboard/customize/ae;
.super Ljava/lang/Object;
.source "Vibrator.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/Vibrator;

.field private final synthetic b:Landroid/content/SharedPreferences;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/Vibrator;Landroid/content/SharedPreferences;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    iput-object p2, p0, Lcom/milad/klidboard/customize/ae;->b:Landroid/content/SharedPreferences;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 3

    const v1, 0x7f0d0071

    iget-object v0, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    invoke-static {v0, p2}, Lcom/milad/klidboard/customize/Vibrator;->a(Lcom/milad/klidboard/customize/Vibrator;I)V

    if-nez p2, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/Vibrator;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const-string v1, "\u063a\u06cc\u0631 \u0641\u0639\u0627\u0644"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/Vibrator;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/customize/ae;->b:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "vibval"

    invoke-virtual {p1}, Landroid/widget/SeekBar;->getProgress()I

    move-result v2

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    const-string v1, "vibrator"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/Vibrator;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Vibrator;

    iget-object v1, p0, Lcom/milad/klidboard/customize/ae;->a:Lcom/milad/klidboard/customize/Vibrator;

    invoke-static {v1}, Lcom/milad/klidboard/customize/Vibrator;->a(Lcom/milad/klidboard/customize/Vibrator;)I

    move-result v1

    int-to-long v2, v1

    invoke-virtual {v0, v2, v3}, Landroid/os/Vibrator;->vibrate(J)V

    return-void
.end method
