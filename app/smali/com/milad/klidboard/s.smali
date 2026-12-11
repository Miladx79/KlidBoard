.class public Lcom/milad/klidboard/s;
.super Ljava/lang/Object;
.source "KlidBoardStart.java"


# instance fields
.field public a:Lcom/a/a/a;

.field public b:Ljava/lang/Object;

.field private c:Lcom/milad/klidboard/KlidBoardMain;

.field private d:Landroid/content/Context;

.field private e:I

.field private f:Landroid/content/SharedPreferences;

.field private g:Lcom/milad/klidboard/t;


# direct methods
.method public constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 3

    const/4 v0, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/milad/klidboard/s;->c:Lcom/milad/klidboard/KlidBoardMain;

    iput-object p1, p0, Lcom/milad/klidboard/s;->d:Landroid/content/Context;

    iput v0, p0, Lcom/milad/klidboard/s;->e:I

    :try_start_0
    invoke-virtual {p1}, Lcom/milad/klidboard/KlidBoardMain;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p1}, Lcom/milad/klidboard/KlidBoardMain;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    iput v0, p0, Lcom/milad/klidboard/s;->e:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/s;->f:Landroid/content/SharedPreferences;

    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method static synthetic a(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/KlidBoardMain;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/s;->c:Lcom/milad/klidboard/KlidBoardMain;

    return-object v0
.end method

.method static synthetic a(Lcom/milad/klidboard/s;Lcom/milad/klidboard/t;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/s;->g:Lcom/milad/klidboard/t;

    return-void
.end method

.method static synthetic b(Lcom/milad/klidboard/s;)Lcom/milad/klidboard/t;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/s;->g:Lcom/milad/klidboard/t;

    return-object v0
.end method


# virtual methods
.method a()V
    .locals 4

    new-instance v0, Lcom/milad/klidboard/t;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/t;-><init>(Lcom/milad/klidboard/s;)V

    iput-object v0, p0, Lcom/milad/klidboard/s;->g:Lcom/milad/klidboard/t;

    new-instance v0, Landroid/content/Intent;

    const-string v1, ""

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, ""

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/s;->c:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v2, p0, Lcom/milad/klidboard/s;->g:Lcom/milad/klidboard/t;

    const/4 v3, 0x1

    invoke-virtual {v1, v0, v2, v3}, Lcom/milad/klidboard/KlidBoardMain;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    return-void
.end method

.method b()Z
    .locals 4

    const/4 v0, 0x1

    iget-object v1, p0, Lcom/milad/klidboard/s;->c:Lcom/milad/klidboard/KlidBoardMain;

    invoke-virtual {v1}, Lcom/milad/klidboard/KlidBoardMain;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    :try_start_0
    const-string v2, ""

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    const/4 v0, 0x1

    return v0

    :catch_0
    move-exception v0

    const/4 v0, 0x0

    goto :goto_0
.end method
