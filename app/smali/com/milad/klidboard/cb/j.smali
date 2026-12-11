.class public Lcom/milad/klidboard/cb/j;
.super Landroid/widget/BaseAdapter;
.source "CPListView.java"


# instance fields
.field public a:Ljava/util/ArrayList;

.field private b:Ljava/util/ArrayList;

.field private c:Landroid/content/Context;

.field private d:Landroid/widget/ListView;

.field private e:Lcom/milad/klidboard/cb/b;


# direct methods
.method public constructor <init>(Ljava/util/ArrayList;Landroid/content/Context;Landroid/widget/ListView;Lcom/milad/klidboard/cb/b;)V
    .locals 1

    invoke-direct {p0}, Landroid/widget/BaseAdapter;-><init>()V

    iput-object p1, p0, Lcom/milad/klidboard/cb/j;->b:Ljava/util/ArrayList;

    iput-object p2, p0, Lcom/milad/klidboard/cb/j;->c:Landroid/content/Context;

    iput-object p3, p0, Lcom/milad/klidboard/cb/j;->d:Landroid/widget/ListView;

    iput-object p4, p0, Lcom/milad/klidboard/cb/j;->e:Lcom/milad/klidboard/cb/b;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/cb/j;)Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->c:Landroid/content/Context;

    return-object v0
.end method

.method private a()Ljava/util/ArrayList;
    .locals 5

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v1, "ClipBoard"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const/4 v0, 0x1

    :goto_0
    const/16 v3, 0x64

    if-le v0, v3, :cond_0

    return-object v2

    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "cp_"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, ""

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method static synthetic b(Lcom/milad/klidboard/cb/j;)Ljava/util/ArrayList;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->b:Ljava/util/ArrayList;

    return-object v0
.end method

.method static synthetic c(Lcom/milad/klidboard/cb/j;)Landroid/widget/ListView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->d:Landroid/widget/ListView;

    return-object v0
.end method

.method static synthetic d(Lcom/milad/klidboard/cb/j;)Ljava/util/ArrayList;
    .locals 1

    invoke-direct {p0}, Lcom/milad/klidboard/cb/j;->a()Ljava/util/ArrayList;

    move-result-object v0

    return-object v0
.end method

.method static synthetic e(Lcom/milad/klidboard/cb/j;)Lcom/milad/klidboard/cb/b;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->e:Lcom/milad/klidboard/cb/b;

    return-object v0
.end method


# virtual methods
.method public getCount()I
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->b:Ljava/util/ArrayList;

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
    .locals 8

    iget-object v0, p0, Lcom/milad/klidboard/cb/j;->c:Landroid/content/Context;

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    const v1, 0x7f030013

    const/4 v2, 0x0

    invoke-virtual {v0, v1, p3, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    move-result-object v5

    const v0, 0x7f0d0088

    invoke-virtual {v5, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    const v1, 0x7f0d0089

    invoke-virtual {v5, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    const v2, 0x7f0d008b

    invoke-virtual {v5, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/ImageButton;

    const v3, 0x7f0d008a

    invoke-virtual {v5, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/ImageButton;

    const v4, 0x7f0d0087

    invoke-virtual {v5, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/CheckBox;

    iget-object v6, p0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    add-int/lit8 v7, p1, 0x1

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v6

    invoke-virtual {v4, v6}, Landroid/widget/CheckBox;->setChecked(Z)V

    new-instance v6, Ljava/lang/StringBuilder;

    add-int/lit8 v7, p1, 0x1

    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lcom/milad/klidboard/cb/j;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Lcom/milad/klidboard/cb/k;

    invoke-direct {v1, p0, p1}, Lcom/milad/klidboard/cb/k;-><init>(Lcom/milad/klidboard/cb/j;I)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/cb/l;

    invoke-direct {v0, p0, p1}, Lcom/milad/klidboard/cb/l;-><init>(Lcom/milad/klidboard/cb/j;I)V

    invoke-virtual {v2, v0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/cb/m;

    invoke-direct {v0, p0, p1}, Lcom/milad/klidboard/cb/m;-><init>(Lcom/milad/klidboard/cb/j;I)V

    invoke-virtual {v3, v0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/cb/n;

    invoke-direct {v0, p0, p1}, Lcom/milad/klidboard/cb/n;-><init>(Lcom/milad/klidboard/cb/j;I)V

    invoke-virtual {v4, v0}, Landroid/widget/CheckBox;->setOnCheckedChangeListener(Landroid/widget/CompoundButton$OnCheckedChangeListener;)V

    return-object v5
.end method
