.class public Lcom/milad/klidboard/smartbar/c;
.super Landroid/widget/LinearLayout;
.source "SmartBarView.java"


# instance fields
.field a:Landroid/widget/TextView;

.field b:Landroid/widget/TextView;

.field c:Landroid/widget/TextView;

.field d:Lcom/milad/klidboard/database/c;

.field e:Z

.field private f:Lcom/milad/klidboard/KlidBoardMain;

.field private g:I

.field private h:Z

.field private i:I


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 3

    invoke-direct {p0, p1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->e:Z

    iput-object p1, p0, Lcom/milad/klidboard/smartbar/c;->f:Lcom/milad/klidboard/KlidBoardMain;

    const-string v0, "layout_inflater"

    invoke-virtual {p1, v0}, Lcom/milad/klidboard/KlidBoardMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    const v1, 0x7f03001b

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/smartbar/c;->addView(Landroid/view/View;)V

    const v1, 0x7f0d00da

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    const v1, 0x7f0d00db

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    const v1, 0x7f0d00dc

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    new-instance v1, Lcom/milad/klidboard/smartbar/h;

    invoke-direct {v1, p1}, Lcom/milad/klidboard/smartbar/h;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, v0, p0, p1}, Lcom/milad/klidboard/smartbar/h;->a(Landroid/widget/LinearLayout;Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V

    new-instance v0, Lcom/milad/klidboard/database/c;

    invoke-direct {v0, p1}, Lcom/milad/klidboard/database/c;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/smartbar/c;->d:Lcom/milad/klidboard/database/c;

    new-instance v0, Lcom/milad/klidboard/smartbar/d;

    invoke-direct {v0, p0, p1}, Lcom/milad/klidboard/smartbar/d;-><init>(Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V

    new-instance v1, Lcom/milad/klidboard/smartbar/e;

    invoke-direct {v1, p0, p1}, Lcom/milad/klidboard/smartbar/e;-><init>(Lcom/milad/klidboard/smartbar/c;Lcom/milad/klidboard/KlidBoardMain;)V

    iget-object v2, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v2, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v2, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/smartbar/c;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/smartbar/c;->g:I

    return v0
.end method

.method static synthetic b(Lcom/milad/klidboard/smartbar/c;)Lcom/milad/klidboard/KlidBoardMain;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->f:Lcom/milad/klidboard/KlidBoardMain;

    return-object v0
.end method


# virtual methods
.method public declared-synchronized a()V
    .locals 2

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->h:Z

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/c;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized a(Ljava/lang/String;)V
    .locals 2

    # KlidBoard-modern: incognito – don't learn words in password / private fields
    invoke-static {}, Lcom/milad/klidboard/modern/Modern;->learningAllowed()Z

    move-result v0

    if-nez v0, :km_learn_ok

    return-void

    :km_learn_ok
    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->h:Z

    if-nez v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->d:Lcom/milad/klidboard/database/c;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/database/c;->a(Ljava/lang/String;)V

    :cond_0
    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/c;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized b()Z
    .locals 2

    const/4 v0, 0x0

    monitor-enter p0

    const/4 v1, 0x0

    :try_start_0
    iput-boolean v1, p0, Lcom/milad/klidboard/smartbar/c;->h:Z

    iget-boolean v1, p0, Lcom/milad/klidboard/smartbar/c;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_0

    :goto_0
    monitor-exit p0

    return v0

    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v0, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized c()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x1

    :try_start_0
    iput-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->e:Z

    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/c;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized d()V
    .locals 1

    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    iput-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->e:Z

    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/c;->b()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized e()V
    .locals 6

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v2, 0x1

    if-le v1, v2, :cond_0

    iget v1, p0, Lcom/milad/klidboard/smartbar/c;->i:I

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    iget v1, p0, Lcom/milad/klidboard/smartbar/c;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lcom/milad/klidboard/smartbar/f;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/smartbar/f;-><init>(Lcom/milad/klidboard/smartbar/c;)V

    const-wide/16 v4, 0x1

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lcom/milad/klidboard/smartbar/g;

    invoke-direct {v2, p0, v0}, Lcom/milad/klidboard/smartbar/g;-><init>(Lcom/milad/klidboard/smartbar/c;Ljava/lang/String;)V

    const-wide/16 v4, 0x32

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    invoke-virtual {p0}, Lcom/milad/klidboard/smartbar/c;->f()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized f()V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized setGuessWithChars(Ljava/lang/String;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/milad/klidboard/smartbar/c;->h:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->d:Lcom/milad/klidboard/database/c;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/database/c;->c(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/smartbar/c;->g:I

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/c;->b:Landroid/widget/TextView;

    const/4 v2, 0x0

    aget-object v2, v0, v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, Lcom/milad/klidboard/smartbar/c;->c:Landroid/widget/TextView;

    const/4 v2, 0x1

    aget-object v2, v0, v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v1, 0x0

    aget-object v0, v0, v1

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/smartbar/c;->a:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method
