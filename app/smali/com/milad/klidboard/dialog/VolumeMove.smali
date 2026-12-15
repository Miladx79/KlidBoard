.class public Lcom/milad/klidboard/dialog/VolumeMove;
.super Landroid/app/Activity;
.source "VolumeMove.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    # KlidBoard 3.15: modern dialog
    invoke-static {p0}, Lcom/milad/klidboard/modern/ModernDialogs;->volume(Landroid/app/Activity;)V

    return-void

    const v0, 0x7f03000e

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/dialog/VolumeMove;->setContentView(I)V

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const v1, 0x7f0d0083

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/dialog/VolumeMove;->findViewById(I)Landroid/view/View;

    move-result-object v1

    new-instance v2, Lcom/milad/klidboard/dialog/a;

    invoke-direct {v2, p0, v0}, Lcom/milad/klidboard/dialog/a;-><init>(Lcom/milad/klidboard/dialog/VolumeMove;Landroid/content/SharedPreferences$Editor;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0082

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/dialog/VolumeMove;->findViewById(I)Landroid/view/View;

    move-result-object v1

    new-instance v2, Lcom/milad/klidboard/dialog/b;

    invoke-direct {v2, p0, v0}, Lcom/milad/klidboard/dialog/b;-><init>(Lcom/milad/klidboard/dialog/VolumeMove;Landroid/content/SharedPreferences$Editor;)V

    invoke-virtual {v1, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const-string v1, "volumecdialog"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void
.end method
