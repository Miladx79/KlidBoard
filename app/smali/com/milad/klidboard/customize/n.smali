.class Lcom/milad/klidboard/customize/n;
.super Ljava/lang/Object;
.source "CustomKeys.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/m;

.field private final synthetic b:I

.field private final synthetic c:Ljava/lang/String;

.field private final synthetic d:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/m;ILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/n;->a:Lcom/milad/klidboard/customize/m;

    iput p2, p0, Lcom/milad/klidboard/customize/n;->b:I

    iput-object p3, p0, Lcom/milad/klidboard/customize/n;->c:Ljava/lang/String;

    iput-object p4, p0, Lcom/milad/klidboard/customize/n;->d:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/n;)Lcom/milad/klidboard/customize/m;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/n;->a:Lcom/milad/klidboard/customize/m;

    return-object v0
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 8

    new-instance v5, Landroid/app/Dialog;

    iget-object v0, p0, Lcom/milad/klidboard/customize/n;->a:Lcom/milad/klidboard/customize/m;

    invoke-static {v0}, Lcom/milad/klidboard/customize/m;->a(Lcom/milad/klidboard/customize/m;)Lcom/milad/klidboard/customize/CustomKeys;

    move-result-object v0

    invoke-direct {v5, v0}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    const v0, 0x7f03000a

    invoke-virtual {v5, v0}, Landroid/app/Dialog;->setContentView(I)V

    const v0, 0x7f0d0079

    invoke-virtual {v5, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/EditText;

    const v0, 0x7f0d007a

    invoke-virtual {v5, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/EditText;

    const v0, 0x7f0d007c

    invoke-virtual {v5, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Landroid/widget/Button;

    const v0, 0x7f0d007b

    invoke-virtual {v5, v0}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    const v1, 0x7f0d0078

    invoke-virtual {v5, v1}, Landroid/app/Dialog;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v7, "\u0634\u062e\u0635\u06cc \u0633\u0627\u0632\u06cc \u06a9\u0644\u06cc\u062f "

    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, p0, Lcom/milad/klidboard/customize/n;->b:I

    add-int/lit8 v7, v7, 0x1

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lcom/milad/klidboard/customize/n;->c:Ljava/lang/String;

    invoke-virtual {v3, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lcom/milad/klidboard/customize/n;->d:Ljava/lang/String;

    invoke-virtual {v4, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const/4 v1, 0x0

    invoke-virtual {v5, v1}, Landroid/app/Dialog;->setCancelable(Z)V

    new-instance v1, Lcom/milad/klidboard/customize/o;

    invoke-direct {v1, p0, v5}, Lcom/milad/klidboard/customize/o;-><init>(Lcom/milad/klidboard/customize/n;Landroid/app/Dialog;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/customize/p;

    iget v2, p0, Lcom/milad/klidboard/customize/n;->b:I

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/customize/p;-><init>(Lcom/milad/klidboard/customize/n;ILandroid/widget/EditText;Landroid/widget/EditText;Landroid/app/Dialog;)V

    invoke-virtual {v6, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-static {v5}, Lcom/milad/klidboard/modern/Lang;->show(Landroid/app/Dialog;)V

    return-void
.end method
