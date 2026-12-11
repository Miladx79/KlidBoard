.class final Landroid/support/v4/app/ba;
.super Ljava/lang/Object;
.source "FragmentTransition.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Landroid/support/v4/d/a;

.field final synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroid/support/v4/app/bb;

.field final synthetic d:Ljava/util/ArrayList;

.field final synthetic e:Landroid/view/View;

.field final synthetic f:Landroid/support/v4/app/Fragment;

.field final synthetic g:Landroid/support/v4/app/Fragment;

.field final synthetic h:Z

.field final synthetic i:Ljava/util/ArrayList;

.field final synthetic j:Ljava/lang/Object;

.field final synthetic k:Landroid/graphics/Rect;


# direct methods
.method constructor <init>(Landroid/support/v4/d/a;Ljava/lang/Object;Landroid/support/v4/app/bb;Ljava/util/ArrayList;Landroid/view/View;Landroid/support/v4/app/Fragment;Landroid/support/v4/app/Fragment;ZLjava/util/ArrayList;Ljava/lang/Object;Landroid/graphics/Rect;)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/ba;->a:Landroid/support/v4/d/a;

    iput-object p2, p0, Landroid/support/v4/app/ba;->b:Ljava/lang/Object;

    iput-object p3, p0, Landroid/support/v4/app/ba;->c:Landroid/support/v4/app/bb;

    iput-object p4, p0, Landroid/support/v4/app/ba;->d:Ljava/util/ArrayList;

    iput-object p5, p0, Landroid/support/v4/app/ba;->e:Landroid/view/View;

    iput-object p6, p0, Landroid/support/v4/app/ba;->f:Landroid/support/v4/app/Fragment;

    iput-object p7, p0, Landroid/support/v4/app/ba;->g:Landroid/support/v4/app/Fragment;

    iput-boolean p8, p0, Landroid/support/v4/app/ba;->h:Z

    iput-object p9, p0, Landroid/support/v4/app/ba;->i:Ljava/util/ArrayList;

    iput-object p10, p0, Landroid/support/v4/app/ba;->j:Ljava/lang/Object;

    iput-object p11, p0, Landroid/support/v4/app/ba;->k:Landroid/graphics/Rect;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget-object v0, p0, Landroid/support/v4/app/ba;->a:Landroid/support/v4/d/a;

    iget-object v1, p0, Landroid/support/v4/app/ba;->b:Ljava/lang/Object;

    iget-object v2, p0, Landroid/support/v4/app/ba;->c:Landroid/support/v4/app/bb;

    invoke-static {v0, v1, v2}, Landroid/support/v4/app/aw;->a(Landroid/support/v4/d/a;Ljava/lang/Object;Landroid/support/v4/app/bb;)Landroid/support/v4/d/a;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Landroid/support/v4/app/ba;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Landroid/support/v4/d/a;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object v1, p0, Landroid/support/v4/app/ba;->d:Ljava/util/ArrayList;

    iget-object v2, p0, Landroid/support/v4/app/ba;->e:Landroid/view/View;

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v1, p0, Landroid/support/v4/app/ba;->f:Landroid/support/v4/app/Fragment;

    iget-object v2, p0, Landroid/support/v4/app/ba;->g:Landroid/support/v4/app/Fragment;

    iget-boolean v3, p0, Landroid/support/v4/app/ba;->h:Z

    const/4 v4, 0x0

    invoke-static {v1, v2, v3, v0, v4}, Landroid/support/v4/app/aw;->a(Landroid/support/v4/app/Fragment;Landroid/support/v4/app/Fragment;ZLandroid/support/v4/d/a;Z)V

    iget-object v1, p0, Landroid/support/v4/app/ba;->b:Ljava/lang/Object;

    if-eqz v1, :cond_1

    iget-object v1, p0, Landroid/support/v4/app/ba;->b:Ljava/lang/Object;

    iget-object v2, p0, Landroid/support/v4/app/ba;->i:Ljava/util/ArrayList;

    iget-object v3, p0, Landroid/support/v4/app/ba;->d:Ljava/util/ArrayList;

    invoke-static {v1, v2, v3}, Landroid/support/v4/app/bc;->a(Ljava/lang/Object;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    iget-object v1, p0, Landroid/support/v4/app/ba;->c:Landroid/support/v4/app/bb;

    iget-object v2, p0, Landroid/support/v4/app/ba;->j:Ljava/lang/Object;

    iget-boolean v3, p0, Landroid/support/v4/app/ba;->h:Z

    invoke-static {v0, v1, v2, v3}, Landroid/support/v4/app/aw;->a(Landroid/support/v4/d/a;Landroid/support/v4/app/bb;Ljava/lang/Object;Z)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, p0, Landroid/support/v4/app/ba;->k:Landroid/graphics/Rect;

    invoke-static {v0, v1}, Landroid/support/v4/app/bc;->a(Landroid/view/View;Landroid/graphics/Rect;)V

    :cond_1
    return-void
.end method
