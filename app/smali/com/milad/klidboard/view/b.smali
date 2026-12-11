.class public Lcom/milad/klidboard/view/b;
.super Landroid/widget/PopupWindow;
.source "KlidBoardView.java"


# instance fields
.field a:Landroid/widget/LinearLayout;

.field final synthetic b:Lcom/milad/klidboard/view/KlidBoardView;


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/view/KlidBoardView;Landroid/widget/LinearLayout;IIZ)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-direct {p0, p2, p3, p4, p5}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;IIZ)V

    iput-object p2, p0, Lcom/milad/klidboard/view/b;->a:Landroid/widget/LinearLayout;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/view/b;)V
    .locals 0

    invoke-super {p0}, Landroid/widget/PopupWindow;->dismiss()V

    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 5

    const/4 v4, 0x0

    const v3, 0x7f080001

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Lcom/milad/klidboard/view/KlidBoardView;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p0}, Lcom/milad/klidboard/view/b;->a(Lcom/milad/klidboard/view/b;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/view/KlidBoardView;->b(Lcom/milad/klidboard/view/KlidBoardView;)Landroid/widget/LinearLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/LinearLayout;->getRotation()F

    move-result v0

    if-eqz p1, :cond_0

    const/high16 v1, 0x43340000    # 180.0f

    sub-float/2addr v0, v1

    :cond_0
    const/high16 v1, 0x43200000    # 160.0f

    cmpl-float v1, v0, v1

    if-gtz v1, :cond_1

    const/high16 v1, -0x3ce00000    # -160.0f

    cmpg-float v0, v0, v1

    if-gez v0, :cond_2

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/view/KlidBoardView;->c(Lcom/milad/klidboard/view/KlidBoardView;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/i;

    iget-object v2, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v2, v2, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-interface {v0, v1, v4}, Lcom/milad/klidboard/view/h;->a(I[I)V

    :cond_2
    :goto_0
    return-void

    :cond_3
    invoke-static {p0}, Lcom/milad/klidboard/view/b;->a(Lcom/milad/klidboard/view/b;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/view/KlidBoardView;->d(Lcom/milad/klidboard/view/KlidBoardView;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/view/KlidBoardView;->c(Lcom/milad/klidboard/view/KlidBoardView;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/i;

    iget-object v2, p0, Lcom/milad/klidboard/view/b;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v2, v2, Lcom/milad/klidboard/view/KlidBoardView;->f:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-interface {v0, v1, v4}, Lcom/milad/klidboard/view/h;->a(I[I)V

    goto :goto_0
.end method
