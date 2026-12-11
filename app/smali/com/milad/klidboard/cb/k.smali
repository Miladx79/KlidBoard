.class Lcom/milad/klidboard/cb/k;
.super Ljava/lang/Object;
.source "CPListView.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/j;

.field private final synthetic b:I


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/j;I)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/k;->a:Lcom/milad/klidboard/cb/j;

    iput p2, p0, Lcom/milad/klidboard/cb/k;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    iget-object v0, p0, Lcom/milad/klidboard/cb/k;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v0}, Lcom/milad/klidboard/cb/j;->a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    const-string v0, "com.milad.klidboard.voice"

    invoke-direct {v2, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v3, "text"

    iget-object v0, p0, Lcom/milad/klidboard/cb/k;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v0}, Lcom/milad/klidboard/cb/j;->b(Lcom/milad/klidboard/cb/j;)Ljava/util/ArrayList;

    move-result-object v0

    iget v4, p0, Lcom/milad/klidboard/cb/k;->b:I

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    return-void
.end method
