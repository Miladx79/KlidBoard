.class Lcom/milad/klidboard/smartbar/p;
.super Ljava/lang/Object;
.source "SmartBarViewConfig.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/h;

.field private final synthetic b:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/h;Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/p;->a:Lcom/milad/klidboard/smartbar/h;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/p;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/p;->b:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/p;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1}, Lcom/milad/klidboard/KlidBoardMain;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f080007

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/p;->b:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x43

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    return-void
.end method
