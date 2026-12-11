.class public Lcom/milad/klidboard/voice/d;
.super Ljava/lang/Object;
.source "VoiceControl.java"


# instance fields
.field private a:Landroid/content/Context;

.field private b:Lcom/milad/klidboard/PopUpControl;

.field private c:Landroid/speech/SpeechRecognizer;

.field private d:Landroid/content/Intent;

.field private e:Ljava/util/ArrayList;

.field private f:Z

.field private g:Z

.field private h:I

.field private i:I

.field private j:Landroid/widget/ImageView;

.field private k:Landroid/widget/ScrollView;

.field private l:Landroid/widget/ImageView;

.field private m:Landroid/widget/TextView;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/milad/klidboard/PopUpControl;)V
    .locals 2

    const/4 v1, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean v1, p0, Lcom/milad/klidboard/voice/d;->f:Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/voice/d;->g:Z

    const/16 v0, 0x8

    iput v0, p0, Lcom/milad/klidboard/voice/d;->h:I

    iput v1, p0, Lcom/milad/klidboard/voice/d;->i:I

    iput-object p1, p0, Lcom/milad/klidboard/voice/d;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/d;)Landroid/widget/ScrollView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->k:Landroid/widget/ScrollView;

    return-object v0
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/d;Landroid/speech/SpeechRecognizer;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/d;Ljava/util/ArrayList;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/d;->e:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/d;Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/voice/d;->f:Z

    return-void
.end method

.method static synthetic a(Landroid/content/Context;)Z
    .locals 1

    invoke-static {p0}, Lcom/milad/klidboard/voice/d;->b(Landroid/content/Context;)Z

    move-result v0

    return v0
.end method

.method static synthetic b(Lcom/milad/klidboard/voice/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/voice/d;->h:I

    return v0
.end method

.method static synthetic b(Lcom/milad/klidboard/voice/d;Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/voice/d;->g:Z

    return-void
.end method

.method private static b(Landroid/content/Context;)Z
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    new-instance v2, Landroid/content/Intent;

    const-string v3, "android.speech.action.RECOGNIZE_SPEECH"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    :goto_0
    return v0

    :catch_0
    move-exception v1

    goto :goto_0
.end method

.method static synthetic c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->m:Landroid/widget/TextView;

    return-object v0
.end method

.method private c()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    if-nez v0, :cond_0

    :goto_0
    return-void

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    invoke-virtual {v0}, Landroid/speech/SpeechRecognizer;->stopListening()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    :goto_1
    :try_start_1
    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    invoke-virtual {v0}, Landroid/speech/SpeechRecognizer;->cancel()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :goto_2
    :try_start_2
    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    invoke-virtual {v0}, Landroid/speech/SpeechRecognizer;->destroy()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :goto_3
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_3

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    goto :goto_1
.end method

.method static synthetic d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->j:Landroid/widget/ImageView;

    return-object v0
.end method

.method static synthetic e(Lcom/milad/klidboard/voice/d;)Landroid/speech/SpeechRecognizer;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->c:Landroid/speech/SpeechRecognizer;

    return-object v0
.end method

.method static synthetic f(Lcom/milad/klidboard/voice/d;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/voice/d;->c()V

    return-void
.end method

.method static synthetic g(Lcom/milad/klidboard/voice/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/voice/d;->i:I

    return v0
.end method

.method static synthetic h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->a:Landroid/content/Context;

    return-object v0
.end method

.method static synthetic i(Lcom/milad/klidboard/voice/d;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/voice/d;->g:Z

    return v0
.end method

.method static synthetic j(Lcom/milad/klidboard/voice/d;)Ljava/util/ArrayList;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->e:Ljava/util/ArrayList;

    return-object v0
.end method

.method static synthetic k(Lcom/milad/klidboard/voice/d;)Landroid/content/Intent;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    return-object v0
.end method

.method static synthetic l(Lcom/milad/klidboard/voice/d;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/voice/d;->f:Z

    return v0
.end method

.method static synthetic m(Lcom/milad/klidboard/voice/d;)Lcom/milad/klidboard/PopUpControl;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    return-object v0
.end method


# virtual methods
.method public a()Lcom/milad/klidboard/voice/d;
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00ac

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/voice/d;->j:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00ae

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ScrollView;

    iput-object v0, p0, Lcom/milad/klidboard/voice/d;->k:Landroid/widget/ScrollView;

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00ab

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, Lcom/milad/klidboard/voice/d;->l:Landroid/widget/ImageView;

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00ad

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, Lcom/milad/klidboard/voice/d;->m:Landroid/widget/TextView;

    new-instance v0, Lcom/milad/klidboard/voice/e;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/voice/e;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v1, Landroid/content/IntentFilter;

    invoke-direct {v1}, Landroid/content/IntentFilter;-><init>()V

    const-string v2, "com.milad.klidboard.stopvoice"

    invoke-virtual {v1, v2}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/milad/klidboard/voice/d;->a:Landroid/content/Context;

    invoke-virtual {v2, v0, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-object p0
.end method

.method public b()V
    .locals 11

    const/4 v10, 0x5

    const/4 v3, 0x2

    const/4 v2, 0x1

    const/4 v7, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    invoke-virtual {v0, v7}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/voice/d;->h:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/voice/d;->h:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    iget v1, p0, Lcom/milad/klidboard/voice/d;->i:I

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->j:Landroid/widget/ImageView;

    iget v1, p0, Lcom/milad/klidboard/voice/d;->h:I

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->k:Landroid/widget/ScrollView;

    iget v1, p0, Lcom/milad/klidboard/voice/d;->h:I

    invoke-virtual {v0, v1}, Landroid/widget/ScrollView;->setVisibility(I)V

    new-array v8, v10, [Landroid/widget/Button;

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00af

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v8, v7

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00b0

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v8, v2

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00b1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v8, v3

    const/4 v1, 0x3

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00b2

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v8, v1

    const/4 v1, 0x4

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00b3

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    aput-object v0, v8, v1

    new-instance v2, Lcom/milad/klidboard/voice/o;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/voice/o;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v3, Lcom/milad/klidboard/voice/p;

    invoke-direct {v3, p0}, Lcom/milad/klidboard/voice/p;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v4, Lcom/milad/klidboard/voice/q;

    invoke-direct {v4, p0}, Lcom/milad/klidboard/voice/q;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v6, Lcom/milad/klidboard/voice/s;

    invoke-direct {v6, p0}, Lcom/milad/klidboard/voice/s;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v9, Lcom/milad/klidboard/voice/u;

    invoke-direct {v9, p0}, Lcom/milad/klidboard/voice/u;-><init>(Lcom/milad/klidboard/voice/d;)V

    new-instance v5, Lcom/milad/klidboard/voice/v;

    invoke-direct {v5, p0, v8}, Lcom/milad/klidboard/voice/v;-><init>(Lcom/milad/klidboard/voice/d;[Landroid/widget/Button;)V

    new-instance v0, Lcom/milad/klidboard/voice/w;

    move-object v1, p0

    invoke-direct/range {v0 .. v6}, Lcom/milad/klidboard/voice/w;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    new-instance v1, Landroid/content/Intent;

    const-string v2, "android.speech.action.RECOGNIZE_SPEECH"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    iput-object v1, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    iget-object v2, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v3, "android.speech.extra.LANGUAGE"

    iget-boolean v1, p0, Lcom/milad/klidboard/voice/d;->g:Z

    if-eqz v1, :cond_0

    const-string v1, "fa"

    :goto_0
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v2, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v3, "android.speech.extra.LANGUAGE_MODEL"

    iget-boolean v1, p0, Lcom/milad/klidboard/voice/d;->g:Z

    if-eqz v1, :cond_1

    const-string v1, "fa"

    :goto_1
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v2, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v3, "android.speech.extra.LANGUAGE_PREFERENCE"

    iget-boolean v1, p0, Lcom/milad/klidboard/voice/d;->g:Z

    if-eqz v1, :cond_2

    const-string v1, "fa"

    :goto_2
    invoke-virtual {v2, v3, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v2, "calling_package"

    iget-object v3, p0, Lcom/milad/klidboard/voice/d;->a:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v2, "android.speech.extra.LANGUAGE_MODEL"

    const-string v3, "free_form"

    invoke-virtual {v1, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/voice/d;->d:Landroid/content/Intent;

    const-string v2, "android.speech.extra.MAX_RESULTS"

    invoke-virtual {v1, v2, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    new-instance v1, Lcom/milad/klidboard/voice/x;

    invoke-direct {v1, p0, v0}, Lcom/milad/klidboard/voice/x;-><init>(Lcom/milad/klidboard/voice/d;Landroid/speech/RecognitionListener;)V

    new-instance v2, Lcom/milad/klidboard/voice/f;

    invoke-direct {v2, p0, v1}, Lcom/milad/klidboard/voice/f;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    move v0, v7

    :goto_3
    array-length v3, v8

    if-lt v0, v3, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v3, 0x7f0d00b4

    invoke-virtual {v0, v3}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->l:Landroid/widget/ImageView;

    new-instance v2, Lcom/milad/klidboard/voice/g;

    invoke-direct {v2, p0, v1, v9}, Lcom/milad/klidboard/voice/g;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00bb

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    new-instance v2, Lcom/milad/klidboard/ab;

    const/16 v3, 0x190

    const/16 v4, 0x64

    new-instance v5, Lcom/milad/klidboard/voice/h;

    invoke-direct {v5, p0, v9}, Lcom/milad/klidboard/voice/h;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-direct {v2, v3, v4, v5}, Lcom/milad/klidboard/ab;-><init>(IILandroid/view/View$OnClickListener;)V

    invoke-virtual {v0, v2}, Landroid/widget/ImageButton;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00bc

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v2, Lcom/milad/klidboard/voice/i;

    invoke-direct {v2, p0, v9}, Lcom/milad/klidboard/voice/i;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00b8

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v2, Lcom/milad/klidboard/voice/j;

    invoke-direct {v2, p0, v9}, Lcom/milad/klidboard/voice/j;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00b9

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v2, Lcom/milad/klidboard/voice/k;

    invoke-direct {v2, p0, v9}, Lcom/milad/klidboard/voice/k;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00ba

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v2, Lcom/milad/klidboard/voice/l;

    invoke-direct {v2, p0, v9}, Lcom/milad/klidboard/voice/l;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v2, 0x7f0d00b7

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v2, Lcom/milad/klidboard/voice/m;

    invoke-direct {v2, p0, v9, v1}, Lcom/milad/klidboard/voice/m;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/d;->b:Lcom/milad/klidboard/PopUpControl;

    const v1, 0x7f0d00b6

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/PopUpControl;->findViewById(I)Landroid/view/View;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/voice/n;

    invoke-direct {v1, p0, v9}, Lcom/milad/klidboard/voice/n;-><init>(Lcom/milad/klidboard/voice/d;Ljava/lang/Runnable;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void

    :cond_0
    const-string v1, "en"

    goto/16 :goto_0

    :cond_1
    const-string v1, "en"

    goto/16 :goto_1

    :cond_2
    const-string v1, "en"

    goto/16 :goto_2

    :cond_3
    aget-object v3, v8, v0

    invoke-virtual {v3, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_3
.end method
