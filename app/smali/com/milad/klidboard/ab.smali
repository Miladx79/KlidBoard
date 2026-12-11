.class public Lcom/milad/klidboard/ab;
.super Ljava/lang/Object;
.source "RepeatListener.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# instance fields
.field private a:Landroid/os/Handler;

.field private b:I

.field private final c:I

.field private final d:Landroid/view/View$OnClickListener;

.field private e:Ljava/lang/Runnable;

.field private f:Landroid/view/View;


# direct methods
.method public constructor <init>(IILandroid/view/View$OnClickListener;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/ab;->a:Landroid/os/Handler;

    new-instance v0, Lcom/milad/klidboard/ac;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/ac;-><init>(Lcom/milad/klidboard/ab;)V

    iput-object v0, p0, Lcom/milad/klidboard/ab;->e:Ljava/lang/Runnable;

    if-nez p3, :cond_0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "null runnable"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    if-ltz p1, :cond_1

    if-gez p2, :cond_2

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "negative interval"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iput p1, p0, Lcom/milad/klidboard/ab;->b:I

    iput p2, p0, Lcom/milad/klidboard/ab;->c:I

    iput-object p3, p0, Lcom/milad/klidboard/ab;->d:Landroid/view/View$OnClickListener;

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/ab;)Landroid/os/Handler;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/ab;->a:Landroid/os/Handler;

    return-object v0
.end method

.method static synthetic b(Lcom/milad/klidboard/ab;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/ab;->c:I

    return v0
.end method

.method static synthetic c(Lcom/milad/klidboard/ab;)Landroid/view/View$OnClickListener;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/ab;->d:Landroid/view/View$OnClickListener;

    return-object v0
.end method

.method static synthetic d(Lcom/milad/klidboard/ab;)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/ab;->f:Landroid/view/View;

    return-object v0
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 6

    const/4 v1, 0x0

    const/4 v0, 0x1

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getAction()I

    move-result v2

    packed-switch v2, :pswitch_data_0

    :pswitch_0
    move v0, v1

    :goto_0
    return v0

    :pswitch_1
    iget-object v1, p0, Lcom/milad/klidboard/ab;->a:Landroid/os/Handler;

    iget-object v2, p0, Lcom/milad/klidboard/ab;->e:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v1, p0, Lcom/milad/klidboard/ab;->a:Landroid/os/Handler;

    iget-object v2, p0, Lcom/milad/klidboard/ab;->e:Ljava/lang/Runnable;

    iget v3, p0, Lcom/milad/klidboard/ab;->b:I

    int-to-long v4, v3

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    iput-object p1, p0, Lcom/milad/klidboard/ab;->f:Landroid/view/View;

    iget-object v1, p0, Lcom/milad/klidboard/ab;->f:Landroid/view/View;

    invoke-virtual {v1, v0}, Landroid/view/View;->setPressed(Z)V

    iget-object v1, p0, Lcom/milad/klidboard/ab;->d:Landroid/view/View$OnClickListener;

    invoke-interface {v1, p1}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    goto :goto_0

    :pswitch_2
    iget-object v2, p0, Lcom/milad/klidboard/ab;->a:Landroid/os/Handler;

    iget-object v3, p0, Lcom/milad/klidboard/ab;->e:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    iget-object v2, p0, Lcom/milad/klidboard/ab;->f:Landroid/view/View;

    invoke-virtual {v2, v1}, Landroid/view/View;->setPressed(Z)V

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/milad/klidboard/ab;->f:Landroid/view/View;

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_2
        :pswitch_0
        :pswitch_2
    .end packed-switch
.end method
