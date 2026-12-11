.class Lcom/milad/klidboard/view/f;
.super Landroid/view/GestureDetector$SimpleOnGestureListener;
.source "kkk.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/view/d;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/view/d;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-direct {p0}, Landroid/view/GestureDetector$SimpleOnGestureListener;-><init>()V

    return-void
.end method


# virtual methods
.method public onFling(Landroid/view/MotionEvent;Landroid/view/MotionEvent;FF)Z
    .locals 10

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->c(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_0
    invoke-static {p3}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    move-result v2

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v3

    sub-float v3, v0, v3

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v4

    sub-float v4, v0, v4

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v0

    div-int/lit8 v5, v0, 0x2

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v0

    div-int/lit8 v6, v0, 0x2

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->d(Lcom/milad/klidboard/view/d;)Lcom/milad/klidboard/view/i;

    move-result-object v0

    const/16 v7, 0x3e8

    invoke-virtual {v0, v7}, Lcom/milad/klidboard/view/i;->a(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->d(Lcom/milad/klidboard/view/d;)Lcom/milad/klidboard/view/i;

    move-result-object v0

    invoke-virtual {v0}, Lcom/milad/klidboard/view/i;->b()F

    move-result v7

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->d(Lcom/milad/klidboard/view/d;)Lcom/milad/klidboard/view/i;

    move-result-object v0

    invoke-virtual {v0}, Lcom/milad/klidboard/view/i;->c()F

    move-result v8

    const/4 v0, 0x0

    iget-object v9, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v9}, Lcom/milad/klidboard/view/d;->e(Lcom/milad/klidboard/view/d;)I

    move-result v9

    int-to-float v9, v9

    cmpl-float v9, p3, v9

    if-lez v9, :cond_4

    cmpg-float v9, v2, v1

    if-gez v9, :cond_4

    int-to-float v9, v5

    cmpl-float v9, v3, v9

    if-lez v9, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->f(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_3

    const/high16 v0, 0x40800000    # 4.0f

    div-float v0, p3, v0

    cmpg-float v0, v7, v0

    if-gez v0, :cond_3

    const/4 v0, 0x1

    :cond_1
    :goto_1
    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    iget-object v1, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v1}, Lcom/milad/klidboard/view/d;->g(Lcom/milad/klidboard/view/d;)I

    move-result v1

    iget-object v2, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v2}, Lcom/milad/klidboard/view/d;->h(Lcom/milad/klidboard/view/d;)I

    move-result v2

    iget-object v3, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v3}, Lcom/milad/klidboard/view/d;->i(Lcom/milad/klidboard/view/d;)I

    move-result v3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v4

    invoke-static/range {v0 .. v5}, Lcom/milad/klidboard/view/d;->a(Lcom/milad/klidboard/view/d;IIIJ)V

    :cond_2
    const/4 v0, 0x0

    goto/16 :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->j()V

    const/4 v0, 0x1

    goto/16 :goto_0

    :cond_4
    iget-object v9, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v9}, Lcom/milad/klidboard/view/d;->e(Lcom/milad/klidboard/view/d;)I

    move-result v9

    neg-int v9, v9

    int-to-float v9, v9

    cmpg-float v9, p3, v9

    if-gez v9, :cond_6

    cmpg-float v9, v2, v1

    if-gez v9, :cond_6

    neg-int v5, v5

    int-to-float v5, v5

    cmpg-float v3, v3, v5

    if-gez v3, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->f(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/high16 v0, 0x40800000    # 4.0f

    div-float v0, p3, v0

    cmpl-float v0, v7, v0

    if-lez v0, :cond_5

    const/4 v0, 0x1

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->k()V

    const/4 v0, 0x1

    goto/16 :goto_0

    :cond_6
    iget-object v3, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v3}, Lcom/milad/klidboard/view/d;->e(Lcom/milad/klidboard/view/d;)I

    move-result v3

    neg-int v3, v3

    int-to-float v3, v3

    cmpg-float v3, p4, v3

    if-gez v3, :cond_8

    cmpg-float v3, v1, v2

    if-gez v3, :cond_8

    neg-int v3, v6

    int-to-float v3, v3

    cmpg-float v3, v4, v3

    if-gez v3, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->f(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_7

    const/high16 v0, 0x40800000    # 4.0f

    div-float v0, p4, v0

    cmpl-float v0, v8, v0

    if-lez v0, :cond_7

    const/4 v0, 0x1

    goto :goto_1

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->l()V

    const/4 v0, 0x1

    goto/16 :goto_0

    :cond_8
    iget-object v3, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v3}, Lcom/milad/klidboard/view/d;->e(Lcom/milad/klidboard/view/d;)I

    move-result v3

    int-to-float v3, v3

    cmpl-float v3, p4, v3

    if-lez v3, :cond_1

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v2, v3

    cmpg-float v1, v1, v2

    if-gez v1, :cond_1

    int-to-float v1, v6

    cmpl-float v1, v4, v1

    if-lez v1, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-static {v0}, Lcom/milad/klidboard/view/d;->f(Lcom/milad/klidboard/view/d;)Z

    move-result v0

    if-eqz v0, :cond_9

    const/high16 v0, 0x40800000    # 4.0f

    div-float v0, p4, v0

    cmpg-float v0, v8, v0

    if-gez v0, :cond_9

    const/4 v0, 0x1

    goto/16 :goto_1

    :cond_9
    iget-object v0, p0, Lcom/milad/klidboard/view/f;->a:Lcom/milad/klidboard/view/d;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/d;->m()V

    const/4 v0, 0x1

    goto/16 :goto_0
.end method
