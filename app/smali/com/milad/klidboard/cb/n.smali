.class Lcom/milad/klidboard/cb/n;
.super Ljava/lang/Object;
.source "CPListView.java"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/cb/j;

.field private final synthetic b:I


# direct methods
.method constructor <init>(Lcom/milad/klidboard/cb/j;I)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iput p2, p0, Lcom/milad/klidboard/cb/n;->b:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 2

    if-eqz p2, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    iget v1, p0, Lcom/milad/klidboard/cb/n;->b:I

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    iget v1, p0, Lcom/milad/klidboard/cb/n;->b:I

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    invoke-static {v0}, Lcom/milad/klidboard/cb/j;->e(Lcom/milad/klidboard/cb/j;)Lcom/milad/klidboard/cb/b;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iget-object v1, v1, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/cb/b;->a(I)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    iget v1, p0, Lcom/milad/klidboard/cb/n;->b:I

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/cb/n;->a:Lcom/milad/klidboard/cb/j;

    iget-object v0, v0, Lcom/milad/klidboard/cb/j;->a:Ljava/util/ArrayList;

    iget v1, p0, Lcom/milad/klidboard/cb/n;->b:I

    add-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    goto :goto_0
.end method
