.class Lcom/milad/klidboard/m;
.super Ljava/lang/Object;
.source "KlidBoardMain.java"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/KlidBoardMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/m;->a:Lcom/milad/klidboard/KlidBoardMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, Lcom/milad/klidboard/m;->a:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->q:[Ljava/lang/String;

    array-length v1, v1

    if-lt v0, v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/milad/klidboard/m;->a:Lcom/milad/klidboard/KlidBoardMain;

    iget-object v1, v1, Lcom/milad/klidboard/KlidBoardMain;->q:[Ljava/lang/String;

    aget-object v1, v1, v0

    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/m;->a:Lcom/milad/klidboard/KlidBoardMain;

    const/4 v2, 0x1

    iput-boolean v2, v1, Lcom/milad/klidboard/KlidBoardMain;->r:Z

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method
