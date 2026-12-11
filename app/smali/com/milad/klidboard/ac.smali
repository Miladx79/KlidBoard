.class Lcom/milad/klidboard/ac;
.super Ljava/lang/Object;
.source "RepeatListener.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/ab;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/ab;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/ac;->a:Lcom/milad/klidboard/ab;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Lcom/milad/klidboard/ac;->a:Lcom/milad/klidboard/ab;

    invoke-static {v0}, Lcom/milad/klidboard/ab;->a(Lcom/milad/klidboard/ab;)Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/ac;->a:Lcom/milad/klidboard/ab;

    invoke-static {v1}, Lcom/milad/klidboard/ab;->b(Lcom/milad/klidboard/ab;)I

    move-result v1

    int-to-long v2, v1

    invoke-virtual {v0, p0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object v0, p0, Lcom/milad/klidboard/ac;->a:Lcom/milad/klidboard/ab;

    invoke-static {v0}, Lcom/milad/klidboard/ab;->c(Lcom/milad/klidboard/ab;)Landroid/view/View$OnClickListener;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/ac;->a:Lcom/milad/klidboard/ab;

    invoke-static {v1}, Lcom/milad/klidboard/ab;->d(Lcom/milad/klidboard/ab;)Landroid/view/View;

    move-result-object v1

    invoke-interface {v0, v1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    return-void
.end method
