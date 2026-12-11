.class public Lcom/milad/klidboard/customize/m;
.super Landroid/widget/BaseAdapter;
.source "CustomKeys.java"


# instance fields
.field a:Lcom/milad/klidboard/database/a;

.field final synthetic b:Lcom/milad/klidboard/customize/CustomKeys;

.field private c:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/customize/CustomKeys;)V
    .locals 2

    iput-object p1, p0, Lcom/milad/klidboard/customize/m;->b:Lcom/milad/klidboard/customize/CustomKeys;

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    new-instance v0, Lcom/milad/klidboard/database/a;

    invoke-virtual {p1}, Lcom/milad/klidboard/customize/CustomKeys;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/milad/klidboard/database/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/customize/m;->a:Lcom/milad/klidboard/database/a;

    iget-object v0, p0, Lcom/milad/klidboard/customize/m;->a:Lcom/milad/klidboard/database/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/database/a;->a()Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/customize/m;->c:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/customize/m;)Lcom/milad/klidboard/customize/CustomKeys;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/m;->b:Lcom/milad/klidboard/customize/CustomKeys;

    return-object v0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/m;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public getItem(I)Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getItemId(I)J
    .locals 2

    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View;
    .locals 7

    const/4 v5, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/customize/m;->b:Lcom/milad/klidboard/customize/CustomKeys;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/customize/CustomKeys;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    const v1, 0x7f030012

    invoke-virtual {v0, v1, p3, v5}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v3

    const v0, 0x7f0d0085

    invoke-virtual {v3, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const v1, 0x7f0d0086

    invoke-virtual {v3, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iget-object v2, p0, Lcom/milad/klidboard/customize/m;->b:Lcom/milad/klidboard/customize/CustomKeys;

    const-string v4, "CustomKeys"

    invoke-virtual {v2, v4, v5}, Lcom/milad/klidboard/customize/CustomKeys;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    iget-object v2, p0, Lcom/milad/klidboard/customize/m;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/milad/klidboard/database/b;

    iget-object v4, v2, Lcom/milad/klidboard/database/b;->c:Ljava/lang/String;

    iget-object v2, p0, Lcom/milad/klidboard/customize/m;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/milad/klidboard/database/b;

    iget-object v2, v2, Lcom/milad/klidboard/database/b;->b:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    add-int/lit8 v6, p1, 0x1

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v6, " - "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v0, Lcom/milad/klidboard/customize/n;

    invoke-direct {v0, p0, p1, v4, v2}, Lcom/milad/klidboard/customize/n;-><init>(Lcom/milad/klidboard/customize/m;ILjava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object v3
.end method
