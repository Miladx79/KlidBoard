.class Lcom/milad/klidboard/customize/e;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/c;

.field private final synthetic b:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/c;Landroid/app/Dialog;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/e;->a:Lcom/milad/klidboard/customize/c;

    iput-object p2, p0, Lcom/milad/klidboard/customize/e;->b:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/customize/e;->a:Lcom/milad/klidboard/customize/c;

    invoke-static {v0}, Lcom/milad/klidboard/customize/c;->a(Lcom/milad/klidboard/customize/c;)Lcom/milad/klidboard/customize/BackgroundChanger;

    move-result-object v0

    const-string v1, "\u062a\u063a\u06cc\u06cc\u0631\u06cc \u0627\u0646\u062c\u0627\u0645 \u0646\u06af\u0631\u0641\u062a!"

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    iget-object v0, p0, Lcom/milad/klidboard/customize/e;->b:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    return-void
.end method
