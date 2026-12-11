.class Lcom/milad/klidboard/smartbar/k;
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

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/k;->a:Lcom/milad/klidboard/smartbar/h;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/k;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/k;->b:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v0, v0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {v0}, Lcom/milad/klidboard/modern/ToolsPanel;->open(Landroid/view/View;)V

    return-void
.end method
