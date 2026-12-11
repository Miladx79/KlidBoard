.class public Lcom/milad/klidboard/database/WordDBDelete;
.super Landroid/app/Activity;
.source "WordDBDelete.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v0, 0x7f03000c

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/database/WordDBDelete;->setContentView(I)V

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    const v0, 0x7f0d0080

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/database/WordDBDelete;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/database/f;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/database/f;-><init>(Lcom/milad/klidboard/database/WordDBDelete;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f0d007f

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/database/WordDBDelete;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/database/g;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/database/g;-><init>(Lcom/milad/klidboard/database/WordDBDelete;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
