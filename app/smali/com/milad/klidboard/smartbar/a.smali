.class Lcom/milad/klidboard/smartbar/a;
.super Ljava/lang/Object;
.source "SavedTextView.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/smartbar/SavedTextView;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/smartbar/SavedTextView;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x13

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x14

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :pswitch_2
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->c()V

    goto :goto_0

    :pswitch_3
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/KlidBoardMain;->d()V

    goto :goto_0

    :pswitch_4
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x5c

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :pswitch_5
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :pswitch_6
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v1

    iget-object v1, v1, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    const-class v2, Lcom/milad/klidboard/customize/CustomKeys;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "android.intent.action.MAIN"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v1

    iget-object v1, v1, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    :pswitch_7
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/a;->a:Lcom/milad/klidboard/smartbar/SavedTextView;

    invoke-static {v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->f()Z

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x7f0d008d
        :pswitch_0
        :pswitch_1
        :pswitch_3
        :pswitch_2
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
    .end packed-switch
.end method
