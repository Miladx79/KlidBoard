.class public Lcom/milad/klidboard/customize/ThemeRe;
.super Landroid/app/Activity;
.source "ThemeRe.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    const/4 v2, 0x1

    const/4 v1, 0x0

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/customize/ThemeRe;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    packed-switch v0, :pswitch_data_0

    :goto_0
    invoke-virtual {p0}, Lcom/milad/klidboard/customize/ThemeRe;->finish()V

    return-void

    :pswitch_0
    invoke-virtual {p0, v2}, Lcom/milad/klidboard/customize/ThemeRe;->setRequestedOrientation(I)V

    goto :goto_0

    :pswitch_1
    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/ThemeRe;->setRequestedOrientation(I)V

    goto :goto_0

    :pswitch_2
    invoke-virtual {p0, v1}, Lcom/milad/klidboard/customize/ThemeRe;->setRequestedOrientation(I)V

    goto :goto_0

    :pswitch_3
    invoke-virtual {p0, v2}, Lcom/milad/klidboard/customize/ThemeRe;->setRequestedOrientation(I)V

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_1
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method
