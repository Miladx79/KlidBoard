.class Lcom/milad/klidboard/database/g;
.super Ljava/lang/Object;
.source "WordDBDelete.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/database/WordDBDelete;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/database/WordDBDelete;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/database/g;->a:Lcom/milad/klidboard/database/WordDBDelete;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/database/g;->a:Lcom/milad/klidboard/database/WordDBDelete;

    invoke-virtual {v0}, Lcom/milad/klidboard/database/WordDBDelete;->finish()V

    return-void
.end method
