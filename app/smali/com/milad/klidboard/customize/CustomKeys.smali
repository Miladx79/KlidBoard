.class public Lcom/milad/klidboard/customize/CustomKeys;
.super Landroid/app/Activity;
.source "CustomKeys.java"


# instance fields
.field private a:Landroid/widget/ListView;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/CustomKeys;)Landroid/widget/ListView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/CustomKeys;->a:Landroid/widget/ListView;

    return-object v0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    const/4 v2, -0x1

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Landroid/widget/ListView;

    invoke-direct {v0, p0}, Landroid/widget/ListView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/customize/CustomKeys;->a:Landroid/widget/ListView;

    iget-object v0, p0, Lcom/milad/klidboard/customize/CustomKeys;->a:Landroid/widget/ListView;

    new-instance v1, Lcom/milad/klidboard/customize/m;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/customize/m;-><init>(Lcom/milad/klidboard/customize/CustomKeys;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/CustomKeys;->a:Landroid/widget/ListView;

    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/CustomKeys;->a:Landroid/widget/ListView;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/customize/CustomKeys;->setContentView(Landroid/view/View;)V

    return-void
.end method
