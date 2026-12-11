.class Landroid/support/v4/app/ah;
.super Landroid/support/v4/app/aj;
.source "FragmentManager.java"


# instance fields
.field a:Landroid/view/View;


# direct methods
.method constructor <init>(Landroid/view/View;Landroid/view/animation/Animation$AnimationListener;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p2, v0}, Landroid/support/v4/app/aj;-><init>(Landroid/view/animation/Animation$AnimationListener;Landroid/support/v4/app/ad;)V

    iput-object p1, p0, Landroid/support/v4/app/ah;->a:Landroid/view/View;

    return-void
.end method


# virtual methods
.method public onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/ah;->a:Landroid/view/View;

    invoke-static {v0}, Landroid/support/v4/view/r;->i(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x18

    if-lt v0, v1, :cond_1

    :cond_0
    iget-object v0, p0, Landroid/support/v4/app/ah;->a:Landroid/view/View;

    new-instance v1, Landroid/support/v4/app/ai;

    invoke-direct {v1, p0}, Landroid/support/v4/app/ai;-><init>(Landroid/support/v4/app/ah;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    :goto_0
    invoke-super {p0, p1}, Landroid/support/v4/app/aj;->onAnimationEnd(Landroid/view/animation/Animation;)V

    return-void

    :cond_1
    iget-object v0, p0, Landroid/support/v4/app/ah;->a:Landroid/view/View;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    goto :goto_0
.end method
