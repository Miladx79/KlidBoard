.class public Lcom/milad/klidboard/cb/b;
.super Ljava/lang/Object;
.source "CPControl.java"


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lcom/milad/klidboard/PopUpControl;

.field private c:I

.field private d:I

.field private e:Landroid/widget/Button;

.field private f:Landroid/widget/Button;

.field private g:Landroid/widget/Button;

.field private h:Landroid/widget/ListView;

.field private i:Landroid/widget/LinearLayout;

.field private j:Landroid/widget/LinearLayout;

.field private k:Z

.field private l:Landroid/widget/Button;

.field private m:Landroid/widget/Button;

.field private n:Landroid/widget/Button;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/milad/klidboard/PopUpControl;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x8

    iput v0, p0, Lcom/milad/klidboard/cb/b;->c:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/milad/klidboard/cb/b;->d:I

    iput-object p1, p0, Lcom/milad/klidboard/cb/b;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/cb/b;)Lcom/milad/klidboard/PopUpControl;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    return-object v0
.end method

.method static synthetic b(Lcom/milad/klidboard/cb/b;)Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->a:Landroid/content/Context;

    return-object v0
.end method

.method private c()V
    .locals 5

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->h:Landroid/widget/ListView;

    new-instance v1, Lcom/milad/klidboard/cb/j;

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->f()Ljava/util/ArrayList;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/cb/b;->a:Landroid/content/Context;

    iget-object v4, p0, Lcom/milad/klidboard/cb/b;->h:Landroid/widget/ListView;

    invoke-direct {v1, v2, v3, v4, p0}, Lcom/milad/klidboard/cb/j;-><init>(Ljava/util/ArrayList;Landroid/content/Context;Landroid/widget/ListView;Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/ListView;->setAdapter(Landroid/widget/ListAdapter;)V

    return-void
.end method

.method static synthetic c(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->c()V

    return-void
.end method

.method private d()V
    .locals 2

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/cb/b;->k:Z

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->j:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->i:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    return-void
.end method

.method static synthetic d(Lcom/milad/klidboard/cb/b;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->e()V

    return-void
.end method

.method static synthetic e(Lcom/milad/klidboard/cb/b;)Landroid/widget/ListView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->h:Landroid/widget/ListView;

    return-object v0
.end method

.method private e()V
    .locals 2

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/milad/klidboard/cb/b;->k:Z

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->j:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->i:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->c()V

    return-void
.end method

.method private f()Ljava/util/ArrayList;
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


# virtual methods
.method public a()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/cb/b;->c:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/cb/b;->c:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/cb/b;->d:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->c()V

    return-void
.end method

.method public a(I)V
    .locals 3

    if-lez p1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->l:Landroid/widget/Button;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\u062d\u0630\u0641 "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, " \u0645\u0648\u0631\u062f \u0627\u0646\u062a\u062e\u0627\u0628 \u0634\u062f\u0647"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->d()V

    :goto_0
    return-void

    :cond_0
    invoke-direct {p0}, Lcom/milad/klidboard/cb/b;->e()V

    goto :goto_0
.end method

.method public b()Lcom/milad/klidboard/cb/b;
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->e:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c2

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->f:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->g:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00be

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ListView;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->h:Landroid/widget/ListView;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c3

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->i:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00bf

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->j:Landroid/widget/LinearLayout;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c6

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->l:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c4

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->m:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00c5

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    iput-object v0, p0, Lcom/milad/klidboard/cb/b;->n:Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->e:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/c;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/c;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->f:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/d;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/d;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->g:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/e;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/e;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->g:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/f;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/f;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->m:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/g;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/g;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->l:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/h;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/h;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/cb/b;->n:Landroid/widget/Button;

    new-instance v1, Lcom/milad/klidboard/cb/i;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/cb/i;-><init>(Lcom/milad/klidboard/cb/b;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-object p0
.end method
