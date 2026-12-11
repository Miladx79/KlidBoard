.class Lcom/milad/klidboard/w;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/w;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    const/16 v2, 0x8

    iget-object v0, p0, Lcom/milad/klidboard/w;->a:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/w;->a:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/w;->a:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    return-void
.end method
