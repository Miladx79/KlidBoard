.class public Lcom/milad/klidboard/smartbar/SavedTextView;
.super Landroid/widget/LinearLayout;
.source "SavedTextView.java"


# instance fields
.field private a:Lcom/milad/klidboard/view/d;

.field private b:Landroid/widget/ListView;

.field private c:Lcom/milad/klidboard/database/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/smartbar/SavedTextView;)Lcom/milad/klidboard/view/d;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->a:Lcom/milad/klidboard/view/d;

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 6

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->c:Lcom/milad/klidboard/database/a;

    invoke-virtual {v0}, Lcom/milad/klidboard/database/a;->a()Ljava/util/ArrayList;

    move-result-object v2

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->c:Lcom/milad/klidboard/database/a;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v0, 0x32

    new-array v3, v0, [Ljava/lang/String;

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lt v1, v0, :cond_0

    new-instance v0, Landroid/widget/ArrayAdapter;

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->a:Lcom/milad/klidboard/view/d;

    iget-object v1, v1, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    invoke-static {v1}, Lcom/milad/klidboard/modern/Modern;->savedItemLayout(Landroid/content/Context;)I

    move-result v4

    const v5, 0x1020014

    invoke-direct {v0, v1, v4, v5, v3}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;II[Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->b:Landroid/widget/ListView;

    invoke-virtual {v1, v0}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->b:Landroid/widget/ListView;

    new-instance v1, Lcom/milad/klidboard/smartbar/b;

    invoke-direct {v1, p0, v2}, Lcom/milad/klidboard/smartbar/b;-><init>(Lcom/milad/klidboard/smartbar/SavedTextView;Ljava/util/ArrayList;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setOnItemClickListener(Landroid/widget/AdapterView$OnItemClickListener;)V

    return-void

    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/database/b;

    iget-object v0, v0, Lcom/milad/klidboard/database/b;->c:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1

    new-instance v4, Ljava/lang/StringBuilder;

    add-int/lit8 v5, v1, 0x1

    invoke-static {v5}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v5, " - "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    aput-object v0, v3, v1

    :goto_1
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    add-int/lit8 v4, v1, 0x1

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v4, " - "

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v4, "\u062e\u0627\u0644\u06cc!"

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    aput-object v0, v3, v1

    goto :goto_1
.end method

.method public a(Lcom/milad/klidboard/view/d;)V
    .locals 2

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->a:Lcom/milad/klidboard/view/d;

    new-instance v0, Lcom/milad/klidboard/database/a;

    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/SavedTextView;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/milad/klidboard/database/a;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->c:Lcom/milad/klidboard/database/a;

    new-instance v0, Lcom/milad/klidboard/smartbar/a;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/smartbar/a;-><init>(Lcom/milad/klidboard/smartbar/SavedTextView;)V

    const v1, 0x7f0d008d

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d008e

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0090

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d008f

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0091

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0092

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0093

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v1, 0x7f0d0094

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    const v0, 0x7f0d008c

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/smartbar/SavedTextView;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/SavedTextView;->b:Landroid/widget/ListView;

    return-void
.end method
