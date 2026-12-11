.class Lcom/milad/klidboard/customize/p;
.super Ljava/lang/Object;
.source "CustomKeys.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/n;

.field private final synthetic b:I

.field private final synthetic c:Landroid/widget/EditText;

.field private final synthetic d:Landroid/widget/EditText;

.field private final synthetic e:Landroid/app/Dialog;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/n;ILandroid/widget/EditText;Landroid/widget/EditText;Landroid/app/Dialog;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/p;->a:Lcom/milad/klidboard/customize/n;

    iput p2, p0, Lcom/milad/klidboard/customize/p;->b:I

    iput-object p3, p0, Lcom/milad/klidboard/customize/p;->c:Landroid/widget/EditText;

    iput-object p4, p0, Lcom/milad/klidboard/customize/p;->d:Landroid/widget/EditText;

    iput-object p5, p0, Lcom/milad/klidboard/customize/p;->e:Landroid/app/Dialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/customize/p;->a:Lcom/milad/klidboard/customize/n;

    invoke-static {v0}, Lcom/milad/klidboard/customize/n;->a(Lcom/milad/klidboard/customize/n;)Lcom/milad/klidboard/customize/m;

    move-result-object v0

    iget-object v0, v0, Lcom/milad/klidboard/customize/m;->a:Lcom/milad/klidboard/database/a;

    iget v1, p0, Lcom/milad/klidboard/customize/p;->b:I

    add-int/lit8 v1, v1, 0x1

    iget-object v2, p0, Lcom/milad/klidboard/customize/p;->c:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-interface {v2}, Landroid/text/Editable;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/customize/p;->d:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-interface {v3}, Landroid/text/Editable;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, Lcom/milad/klidboard/database/a;->a(ILjava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/p;->e:Landroid/app/Dialog;

    invoke-virtual {v0}, Landroid/app/Dialog;->dismiss()V

    iget-object v0, p0, Lcom/milad/klidboard/customize/p;->a:Lcom/milad/klidboard/customize/n;

    invoke-static {v0}, Lcom/milad/klidboard/customize/n;->a(Lcom/milad/klidboard/customize/n;)Lcom/milad/klidboard/customize/m;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/customize/m;->a(Lcom/milad/klidboard/customize/m;)Lcom/milad/klidboard/customize/CustomKeys;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/customize/CustomKeys;->a(Lcom/milad/klidboard/customize/CustomKeys;)Landroid/widget/ListView;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/customize/m;

    iget-object v2, p0, Lcom/milad/klidboard/customize/p;->a:Lcom/milad/klidboard/customize/n;

    invoke-static {v2}, Lcom/milad/klidboard/customize/n;->a(Lcom/milad/klidboard/customize/n;)Lcom/milad/klidboard/customize/m;

    move-result-object v2

    invoke-static {v2}, Lcom/milad/klidboard/customize/m;->a(Lcom/milad/klidboard/customize/m;)Lcom/milad/klidboard/customize/CustomKeys;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/milad/klidboard/customize/m;-><init>(Lcom/milad/klidboard/customize/CustomKeys;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method
