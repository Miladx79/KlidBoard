.class Lcom/milad/klidboard/smartbar/l;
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

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/l;->a:Lcom/milad/klidboard/smartbar/h;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/l;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    # KlidBoard-milad: Gboard-style Google search (selection, else field text, else open Google)
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/l;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {v0}, Lcom/milad/klidboard/modern/Modern;->googleSearch(Landroid/inputmethodservice/InputMethodService;)V

    return-void
.end method
