.class Lcom/milad/klidboard/voice/s;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/d;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/voice/s;)Lcom/milad/klidboard/voice/d;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    return-object v0
.end method


# virtual methods
.method public run()V
    .locals 6

    const-wide/16 v4, 0x1f4

    iget-object v0, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->g(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->h(Lcom/milad/klidboard/voice/d;)Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f020114

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    new-instance v0, Landroid/view/animation/AlphaAnimation;

    const/high16 v1, 0x3f800000    # 1.0f

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroid/view/animation/AlphaAnimation;-><init>(FF)V

    invoke-virtual {v0, v4, v5}, Landroid/view/animation/AlphaAnimation;->setStartOffset(J)V

    invoke-virtual {v0, v4, v5}, Landroid/view/animation/AlphaAnimation;->setDuration(J)V

    iget-object v1, p0, Lcom/milad/klidboard/voice/s;->a:Lcom/milad/klidboard/voice/d;

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->startAnimation(Landroid/view/animation/Animation;)V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/milad/klidboard/voice/t;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/voice/t;-><init>(Lcom/milad/klidboard/voice/s;)V

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
