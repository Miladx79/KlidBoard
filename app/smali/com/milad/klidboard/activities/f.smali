.class Lcom/milad/klidboard/activities/f;
.super Ljava/lang/Object;
.source "LMain.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/activities/LMain;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/activities/LMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/activities/f;->a:Lcom/milad/klidboard/activities/LMain;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/activities/f;->a:Lcom/milad/klidboard/activities/LMain;

    new-instance v1, Landroid/content/Intent;

    iget-object v2, p0, Lcom/milad/klidboard/activities/f;->a:Lcom/milad/klidboard/activities/LMain;

    const-class v3, Lcom/milad/klidboard/modern/HelpActivity;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/activities/LMain;->startActivity(Landroid/content/Intent;)V

    iget-object v0, p0, Lcom/milad/klidboard/activities/f;->a:Lcom/milad/klidboard/activities/LMain;

    invoke-virtual {v0}, Lcom/milad/klidboard/activities/LMain;->finish()V

    return-void
.end method
