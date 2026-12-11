.class Lcom/milad/klidboard/customize/ac;
.super Ljava/lang/Object;
.source "SizeChanger.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/SizeChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/SizeChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/ac;->a:Lcom/milad/klidboard/customize/SizeChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/customize/ac;->a:Lcom/milad/klidboard/customize/SizeChanger;

    invoke-virtual {v0}, Lcom/milad/klidboard/customize/SizeChanger;->a()V

    new-instance v0, Lcom/milad/klidboard/customize/ad;

    iget-object v1, p0, Lcom/milad/klidboard/customize/ac;->a:Lcom/milad/klidboard/customize/SizeChanger;

    invoke-direct {v0, v1}, Lcom/milad/klidboard/customize/ad;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/milad/klidboard/customize/ad;->show()V

    return-void
.end method
