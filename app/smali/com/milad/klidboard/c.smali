.class Lcom/milad/klidboard/c;
.super Ljava/lang/Object;
.source "AppDialog.java"

# interfaces
.implements Landroid/content/DialogInterface$OnCancelListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/AppDialog;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/AppDialog;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/c;->a:Lcom/milad/klidboard/AppDialog;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCancel(Landroid/content/DialogInterface;)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/c;->a:Lcom/milad/klidboard/AppDialog;

    invoke-virtual {v0}, Lcom/milad/klidboard/AppDialog;->finish()V

    return-void
.end method
