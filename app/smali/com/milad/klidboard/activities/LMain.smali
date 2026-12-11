.class public Lcom/milad/klidboard/activities/LMain;
.super Landroid/app/Activity;
.source "LMain.java"


# instance fields
.field private a:Landroid/widget/LinearLayout;

.field private b:Landroid/widget/LinearLayout;

.field private c:Landroid/widget/LinearLayout;

.field private d:Landroid/content/BroadcastReceiver;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    new-instance v0, Lcom/milad/klidboard/activities/c;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/c;-><init>(Lcom/milad/klidboard/activities/LMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/activities/LMain;->d:Landroid/content/BroadcastReceiver;

    return-void
.end method

.method private a()V
    .locals 2

    const/16 v1, 0x8

    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->a:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->b:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->c:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/activities/LMain;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/activities/LMain;->a()V

    return-void
.end method

.method static synthetic b(Lcom/milad/klidboard/activities/LMain;)V
    .locals 0

    invoke-virtual {p0}, Lcom/milad/klidboard/activities/LMain;->onStop()V

    return-void
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const v0, 0x7f030003

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/LMain;->setContentView(I)V

    new-instance v1, Lcom/milad/klidboard/customize/a;

    invoke-direct {v1}, Lcom/milad/klidboard/customize/a;-><init>()V

    const v0, 0x7f0d0058

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v1, v0, p0}, Lcom/milad/klidboard/customize/a;->a(Landroid/view/ViewGroup;Landroid/content/Context;)V

    const v0, 0x7f0d005a

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    const v1, 0x7f0d0059

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout;

    iput-object v1, p0, Lcom/milad/klidboard/activities/LMain;->a:Landroid/widget/LinearLayout;

    const v1, 0x7f0d005d

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/LinearLayout;

    const v2, 0x7f0d005c

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    iput-object v2, p0, Lcom/milad/klidboard/activities/LMain;->b:Landroid/widget/LinearLayout;

    const v2, 0x7f0d0060

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v2

    check-cast v2, Landroid/widget/LinearLayout;

    const v3, 0x7f0d005f

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v3

    check-cast v3, Landroid/widget/LinearLayout;

    const v4, 0x7f0d005e

    invoke-virtual {p0, v4}, Lcom/milad/klidboard/activities/LMain;->findViewById(I)Landroid/view/View;

    move-result-object v4

    check-cast v4, Landroid/widget/LinearLayout;

    iput-object v4, p0, Lcom/milad/klidboard/activities/LMain;->c:Landroid/widget/LinearLayout;

    new-instance v4, Lcom/milad/klidboard/activities/d;

    invoke-direct {v4, p0}, Lcom/milad/klidboard/activities/d;-><init>(Lcom/milad/klidboard/activities/LMain;)V

    invoke-virtual {v0, v4}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/activities/e;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/e;-><init>(Lcom/milad/klidboard/activities/LMain;)V

    invoke-virtual {v1, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/activities/f;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/f;-><init>(Lcom/milad/klidboard/activities/LMain;)V

    invoke-virtual {v2, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/activities/g;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/g;-><init>(Lcom/milad/klidboard/activities/LMain;)V

    invoke-virtual {v3, v0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, Lcom/milad/klidboard/activities/LMain;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "default_input_method"

    invoke-static {v0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.milad.klidboard/.KlidBoardMain"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/milad/klidboard/activities/LMain;->a()V

    :cond_0
    return-void
.end method

.method protected onResume()V
    .locals 7

    const/16 v6, 0x8

    const/4 v2, 0x0

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    const-string v0, "input_method"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/LMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v0}, Landroid/view/inputmethod/InputMethodManager;->getEnabledInputMethodList()Ljava/util/List;

    move-result-object v3

    invoke-virtual {p0}, Lcom/milad/klidboard/activities/LMain;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "default_input_method"

    invoke-static {v0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move v1, v2

    :goto_0
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v0

    if-lt v1, v0, :cond_0

    move v0, v2

    :goto_1
    const-string v1, "com.milad.klidboard/.KlidBoardMain"

    invoke-virtual {v4, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v0, :cond_3

    if-eqz v1, :cond_2

    invoke-direct {p0}, Lcom/milad/klidboard/activities/LMain;->a()V

    :goto_2
    return-void

    :cond_0
    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/inputmethod/InputMethodInfo;

    invoke-virtual {v0}, Landroid/view/inputmethod/InputMethodInfo;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/milad/klidboard/activities/LMain;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->b:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->a:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v6}, Landroid/widget/LinearLayout;->setVisibility(I)V

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.INPUT_METHOD_CHANGED"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    :try_start_0
    iget-object v1, p0, Lcom/milad/klidboard/activities/LMain;->d:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v1, v0}, Lcom/milad/klidboard/activities/LMain;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->a:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/activities/LMain;->b:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v6}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_2
.end method
