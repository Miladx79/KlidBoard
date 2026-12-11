.class Lcom/milad/klidboard/cb/m;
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

    iput-object p1, p0, Lcom/milad/klidboard/cb/m;->a:Lcom/milad/klidboard/cb/j;

    iput p2, p0, Lcom/milad/klidboard/cb/m;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/cb/m;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v1}, Lcom/milad/klidboard/cb/j;->a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/milad/klidboard/cb/EditDialog;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "number"

    iget v2, p0, Lcom/milad/klidboard/cb/m;->b:I

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/cb/m;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v1}, Lcom/milad/klidboard/cb/j;->a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
