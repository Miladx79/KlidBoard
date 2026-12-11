.class Lcom/milad/klidboard/activities/c;
.super Landroid/content/BroadcastReceiver;
.source "LMain.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/activities/LMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/activities/LMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/activities/c;->a:Lcom/milad/klidboard/activities/LMain;

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/activities/c;->a:Lcom/milad/klidboard/activities/LMain;

    invoke-virtual {v1}, Lcom/milad/klidboard/activities/LMain;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const-string v2, "default_input_method"

    invoke-static {v1, v2}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.intent.action.INPUT_METHOD_CHANGED"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "com.milad.klidboard/.KlidBoardMain"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/activities/c;->a:Lcom/milad/klidboard/activities/LMain;

    invoke-static {v0}, Lcom/milad/klidboard/activities/LMain;->a(Lcom/milad/klidboard/activities/LMain;)V

    :cond_0
    return-void
.end method
