.class Lcom/milad/klidboard/activities/b;
.super Ljava/lang/Object;
.source "About.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/activities/About;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/activities/About;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/activities/b;->a:Lcom/milad/klidboard/activities/About;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "android.intent.action.VIEW"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "https://github.com/Miladx79/KlidBoard"

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    iget-object v1, p0, Lcom/milad/klidboard/activities/b;->a:Lcom/milad/klidboard/activities/About;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/activities/About;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
