.class public Lcom/milad/klidboard/customize/ad;
.super Landroid/app/Dialog;
.source "TesterDialog.java"


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const v0, 0x7f03000d

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/ad;->setContentView(I)V

    const-string v0, "\u067e\u0646\u062c\u0631\u0647 \u062a\u0633\u062a"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/ad;->setTitle(Ljava/lang/CharSequence;)V

    return-void
.end method
