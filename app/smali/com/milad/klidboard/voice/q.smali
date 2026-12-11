.class Lcom/milad/klidboard/voice/q;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/q;)Lcom/milad/klidboard/voice/d;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 10

    const/4 v3, 0x1

    const/4 v7, -0x1

    const/high16 v4, 0x3f000000    # 0.5f

    const/4 v1, 0x0

    const-wide/16 v8, 0x1f4

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v2, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v2}, Lcom/milad/klidboard/voice/d;->g(Lcom/milad/klidboard/voice/d;)I

    move-result v2

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v2, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v2}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v5, 0x7f020115

    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, Landroid/view/animation/RotateAnimation;

    const/high16 v2, 0x43340000    # 180.0f

    move v5, v3

    move v6, v4

    invoke-direct/range {v0 .. v6}, Landroid/view/animation/RotateAnimation;-><init>(FFIFIF)V

    invoke-virtual {v0, v8, v9}, Landroid/view/animation/RotateAnimation;->setDuration(J)V

    new-instance v2, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v2}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v0, v2}, Landroid/view/animation/RotateAnimation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    invoke-virtual {v0, v7}, Landroid/view/animation/RotateAnimation;->setRepeatCount(I)V

    new-instance v2, Landroid/view/animation/AnimationSet;

    const/4 v3, 0x0

    invoke-direct {v2, v3}, Landroid/view/animation/AnimationSet;-><init>(Z)V

    new-instance v3, Landroid/view/animation/AlphaAnimation;

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v3, v4, v1}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    invoke-virtual {v3, v8, v9}, Landroid/view/animation/AlphaAnimation;->setDuration(J)V

    invoke-virtual {v2, v0}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    invoke-virtual {v2, v3}, Landroid/view/animation/AnimationSet;->addAnimation(Landroid/view/animation/Animation;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->startAnimation(Landroid/view/animation/Animation;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/voice/r;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/voice/r;-><init>(Lcom/milad/klidboard/voice/q;)V

    invoke-virtual {v0, v1, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v0

    const-string v1, "\u0627\u0646\u062a\u062e\u0627\u0628 \u06a9\u0646\u06cc\u062f"

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/q;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->c(Lcom/milad/klidboard/voice/d;)Landroid/widget/TextView;

    move-result-object v0

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method
