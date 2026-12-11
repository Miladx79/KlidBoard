.class Lcom/milad/klidboard/smartbar/d;
.super Ljava/lang/Object;
.source "SmartBarView.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/c;

.field private final synthetic b:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/d;->a:Lcom/milad/klidboard/smartbar/c;

    iput-object p2, p0, Lcom/milad/klidboard/smartbar/d;->b:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/d;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/smartbar/c;->a(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/d;->b:Lcom/milad/klidboard/KlidBoardMain;

    new-instance v2, Ljava/lang/StringBuilder;

    iget-object v3, p0, Lcom/milad/klidboard/smartbar/d;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-static {v3}, Lcom/milad/klidboard/smartbar/c;->a(Lcom/milad/klidboard/smartbar/c;)I

    move-result v3

    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v0, " "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/d;->a:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->f()V

    :cond_0
    return-void
.end method
