.class Lcom/milad/klidboard/customize/r;
.super Landroid/widget/ArrayAdapter;
.source "KeyOptim.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/KeyOptim;

.field private final synthetic b:Lcom/milad/klidboard/customize/q;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/Context;I[Ljava/lang/String;Lcom/milad/klidboard/customize/q;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/r;->a:Lcom/milad/klidboard/customize/KeyOptim;

    iput-object p5, p0, Lcom/milad/klidboard/customize/r;->b:Lcom/milad/klidboard/customize/q;

    invoke-direct {p0, p2, p3, p4}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;I[Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    invoke-super {p0, p1, p2, p3}, Landroid/widget/ArrayAdapter;->getDropDownView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/customize/r;->b:Lcom/milad/klidboard/customize/q;

    invoke-virtual {v1, v0, p1}, Lcom/milad/klidboard/customize/q;->a(Landroid/view/View;I)V

    return-object v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 2

    invoke-super {p0, p1, p2, p3}, Landroid/widget/ArrayAdapter;->getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/customize/r;->b:Lcom/milad/klidboard/customize/q;

    invoke-virtual {v1, v0, p1}, Lcom/milad/klidboard/customize/q;->a(Landroid/view/View;I)V

    return-object v0
.end method
