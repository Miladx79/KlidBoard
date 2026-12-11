.class public Lcom/milad/klidboard/view/d;
.super Landroid/view/View;
.source "kkk.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field private static final a:[I

.field private static aA:I

.field private static final b:[I


# instance fields
.field private A:Landroid/view/View;

.field private B:Lcom/milad/klidboard/view/PopupKeyView;

.field private C:Z

.field private D:Landroid/view/View;

.field private E:I

.field private F:I

.field private G:Ljava/util/Map;

.field private H:[Landroid/inputmethodservice/Keyboard$Key;

.field private I:Lcom/milad/klidboard/view/h;

.field private J:I

.field private K:I

.field private L:Z

.field private M:Z

.field private N:Z

.field private O:I

.field private P:I

.field private Q:I

.field private R:I

.field private S:I

.field private T:I

.field private U:Z

.field private V:Landroid/graphics/Paint;

.field private W:Landroid/graphics/Rect;

.field private aB:[I

.field private aC:I

.field private aD:I

.field private aE:J

.field private aF:Z

.field private aG:Ljava/lang/StringBuilder;

.field private aH:Z

.field private aI:Landroid/graphics/Rect;

.field private aJ:Landroid/graphics/Bitmap;

.field private aK:Z

.field private aL:Landroid/graphics/Canvas;

.field private aM:Landroid/media/AudioManager;

.field private aN:Landroid/graphics/drawable/Drawable;

.field private aO:Landroid/graphics/Typeface;

.field private aP:F

.field private aQ:I

.field private aR:Z

.field private aS:Z

.field private aT:Z

.field private aU:I

.field private aV:Ljava/lang/Integer;

.field private aW:Landroid/content/SharedPreferences;

.field private aX:I


.field private aZ:Landroid/widget/PopupWindow;

.field private aa:J

.field private ab:J

.field private ac:I

.field private ad:I

.field private ae:I

.field private af:I

.field private ag:I

.field private ah:J

.field private ai:J

.field private aj:[I

.field private ak:Landroid/view/GestureDetector;

.field private al:I

.field private am:I

.field private an:I

.field private ao:I

.field private ap:Z

.field private aq:Landroid/inputmethodservice/Keyboard$Key;

.field private ar:Landroid/graphics/Rect;

.field private as:Z

.field private at:Lcom/milad/klidboard/view/i;

.field private au:I

.field private av:Z

.field private aw:I

.field private ax:F

.field private ay:F

.field private az:Landroid/graphics/drawable/Drawable;

.field private ba:Lcom/milad/klidboard/smartbar/SavedTextView;

.field private c:Landroid/inputmethodservice/Keyboard;

.field private d:I

.field private e:I

.field private f:I

.field private g:I

.field private h:F

.field private i:I

.field private j:F

.field private k:Landroid/widget/TextView;

.field l:I

.field m:I

.field n:I

.field o:I

.field p:Landroid/os/Handler;

.field public q:Lcom/milad/klidboard/KlidBoardMain;

.field r:I

.field s:I

.field private t:Landroid/widget/PopupWindow;

.field private u:Landroid/widget/PopupWindow;

.field private v:I

.field private w:I

.field private x:I

.field private final y:[I

.field private z:Landroid/widget/PopupWindow;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v3, 0x1

    const/4 v2, 0x0

    new-array v0, v3, [I

    const/4 v1, -0x5

    aput v1, v0, v2

    sput-object v0, Lcom/milad/klidboard/view/d;->a:[I

    new-array v0, v3, [I

    const v1, 0x101023c

    aput v1, v0, v2

    sput-object v0, Lcom/milad/klidboard/view/d;->b:[I

    const/16 v0, 0xc

    sput v0, Lcom/milad/klidboard/view/d;->aA:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const v0, 0x7f01000f

    invoke-direct {p0, p1, p2, v0}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, p3, v0}, Lcom/milad/klidboard/view/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;IZ)V
    .locals 10

    const/4 v9, 0x0

    const/4 v7, 0x0

    const/4 v6, -0x1

    const/4 v8, 0x1

    const/4 v3, 0x0

    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    iput v6, p0, Lcom/milad/klidboard/view/d;->d:I

    iput v6, p0, Lcom/milad/klidboard/view/d;->g:I

    const/4 v0, 0x2

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    iput-boolean v3, p0, Lcom/milad/klidboard/view/d;->L:Z

    iput-boolean v8, p0, Lcom/milad/klidboard/view/d;->M:Z

    iput-boolean v8, p0, Lcom/milad/klidboard/view/d;->N:Z

    iput v6, p0, Lcom/milad/klidboard/view/d;->af:I

    iput v6, p0, Lcom/milad/klidboard/view/d;->ag:I

    const/16 v0, 0xc

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aj:[I

    iput v6, p0, Lcom/milad/klidboard/view/d;->an:I

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0, v3, v3, v3, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->ar:Landroid/graphics/Rect;

    new-instance v0, Lcom/milad/klidboard/view/i;

    invoke-direct {v0, v7}, Lcom/milad/klidboard/view/i;-><init>(Lcom/milad/klidboard/view/i;)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->at:Lcom/milad/klidboard/view/i;

    iput v8, p0, Lcom/milad/klidboard/view/d;->aw:I

    sget v0, Lcom/milad/klidboard/view/d;->aA:I

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aB:[I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(I)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aG:Ljava/lang/StringBuilder;

    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aI:Landroid/graphics/Rect;

    iput v3, p0, Lcom/milad/klidboard/view/d;->l:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->m:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->n:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->o:I

    new-instance v0, Lcom/milad/klidboard/view/e;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/view/e;-><init>(Lcom/milad/klidboard/view/d;)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    iput v3, p0, Lcom/milad/klidboard/view/d;->aX:I

    const-string v0, "layout_inflater"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v4, v1, Landroid/util/DisplayMetrics;->density:F

    const/high16 v1, 0x42a00000    # 80.0f

    mul-float/2addr v1, v4

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->x:I

    const/high16 v1, 0x41900000    # 18.0f

    mul-float/2addr v1, v4

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->f:I

    const/high16 v1, 0x41600000    # 14.0f

    mul-float/2addr v1, v4

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->e:I

    if-nez p4, :cond_2

    new-instance v1, Lcom/milad/klidboard/b/a;

    invoke-direct {v1, p1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v5

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    sget-object v1, Lcom/milad/klidboard/b/c;->c:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    sget-object v1, Lcom/milad/klidboard/b/c;->d:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v6, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    :goto_0
    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aN:Landroid/graphics/drawable/Drawable;

    iput v3, p0, Lcom/milad/klidboard/view/d;->J:I

    sget-object v1, Lcom/milad/klidboard/b/c;->e:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v3, p0, Lcom/milad/klidboard/view/d;->w:I

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    sget-object v1, Lcom/milad/klidboard/b/c;->f:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->g:I

    const v1, 0x7f030017

    iput v1, p0, Lcom/milad/klidboard/view/d;->ao:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->i:I

    iput v9, p0, Lcom/milad/klidboard/view/d;->h:F

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    sget-object v1, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v6, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/view/d;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    sget-object v1, Lcom/milad/klidboard/b/c;->a:Lcom/milad/klidboard/b/c;

    invoke-virtual {v5, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aV:Ljava/lang/Integer;

    move v1, v2

    :goto_1
    const/high16 v2, 0x3f000000    # 0.5f

    iput v2, p0, Lcom/milad/klidboard/view/d;->j:F

    new-instance v2, Landroid/widget/PopupWindow;

    invoke-direct {v2, p1}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;)V

    iput-object v2, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    if-eqz v1, :cond_3

    invoke-virtual {v0, v1, v7}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v1}, Landroid/widget/TextView;->getTextSize()F

    move-result v1

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->v:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v1, v2}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v1, v7}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_2
    iget-object v1, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setTouchable(Z)V

    new-instance v1, Landroid/widget/PopupWindow;

    invoke-direct {v1, p1}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;)V

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-virtual {v1, v7}, Landroid/widget/PopupWindow;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    iput-object p0, p0, Lcom/milad/klidboard/view/d;->D:Landroid/view/View;

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    invoke-virtual {v1, v8}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    int-to-float v2, v3

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    const/16 v2, 0xff

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1, v3, v3, v3, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->W:Landroid/graphics/Rect;

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->G:Ljava/util/Map;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->W:Landroid/graphics/Rect;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aN:Landroid/graphics/drawable/Drawable;

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->W:Landroid/graphics/Rect;

    invoke-virtual {v1, v2}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "mbgcnum"

    invoke-interface {v1, v2, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lcom/milad/klidboard/view/d;->aS:Z

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "mbgcaction"

    invoke-interface {v1, v2, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, Lcom/milad/klidboard/view/d;->aR:Z

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "mkeyfont"

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->aQ:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "mkeyfontsize"

    const/16 v5, 0x12

    invoke-interface {v1, v2, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    int-to-float v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->aP:F

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "man_gap"

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    iget v1, p0, Lcom/milad/klidboard/view/d;->aP:F

    mul-float/2addr v1, v4

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->f:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->aP:F

    mul-float/2addr v1, v4

    float-to-double v4, v1

    const-wide v6, 0x3fe6666666666666L    # 0.7

    mul-double/2addr v4, v6

    double-to-int v1, v4

    iput v1, p0, Lcom/milad/klidboard/view/d;->e:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v2, "theme"

    const-string v4, "8"

    invoke-interface {v1, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->aU:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->aU:I

    const/16 v2, 0xa

    if-ne v1, v2, :cond_0

    iput-boolean v3, p0, Lcom/milad/klidboard/view/d;->aS:Z

    :cond_0
    new-instance v1, Lcom/milad/klidboard/customize/q;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/milad/klidboard/customize/q;-><init>(Landroid/content/Context;)V

    iget v2, p0, Lcom/milad/klidboard/view/d;->aQ:I

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/customize/q;->a(I)Landroid/graphics/Typeface;

    move-result-object v1

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aO:Landroid/graphics/Typeface;

    const/high16 v1, 0x43fa0000    # 500.0f

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v2

    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    mul-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->au:I

    iput-boolean v8, p0, Lcom/milad/klidboard/view/d;->av:Z

    const-string v1, "audio"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/AudioManager;

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aM:Landroid/media/AudioManager;

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->r()V

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->a()V

    invoke-direct {p0, p1, v0}, Lcom/milad/klidboard/view/d;->a(Landroid/content/Context;Landroid/view/LayoutInflater;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    goto/16 :goto_0

    :cond_2
    new-instance v1, Lcom/milad/klidboard/b/a;

    invoke-direct {v1, p1}, Lcom/milad/klidboard/b/a;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lcom/milad/klidboard/b/a;->b()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    sget-object v1, Lcom/milad/klidboard/b/c;->c:Lcom/milad/klidboard/b/c;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aN:Landroid/graphics/drawable/Drawable;

    iput v3, p0, Lcom/milad/klidboard/view/d;->J:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->w:I

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    sget-object v1, Lcom/milad/klidboard/b/c;->f:Lcom/milad/klidboard/b/c;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->g:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->ao:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->i:I

    iput v9, p0, Lcom/milad/klidboard/view/d;->h:F

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    sget-object v1, Lcom/milad/klidboard/b/c;->b:Lcom/milad/klidboard/b/c;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v5, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/view/d;->setBackgroundColor(I)V

    move v1, v3

    goto/16 :goto_1

    :cond_3
    iput-boolean v3, p0, Lcom/milad/klidboard/view/d;->M:Z

    goto/16 :goto_2
.end method

.method private a(II[I)I
    .locals 17

    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    const/4 v3, -0x1

    const/4 v5, -0x1

    move-object/from16 v0, p0

    iget v2, v0, Lcom/milad/klidboard/view/d;->K:I

    add-int/lit8 v4, v2, 0x1

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/milad/klidboard/view/d;->aB:[I

    const v6, 0x7fffffff

    invoke-static {v2, v6}, Ljava/util/Arrays;->fill([II)V

    move-object/from16 v0, p0

    iget-object v2, v0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    move/from16 v0, p1

    move/from16 v1, p2

    invoke-virtual {v2, v0, v1}, Landroid/inputmethodservice/Keyboard;->getNearestKeys(II)[I

    move-result-object v10

    array-length v11, v10

    const/4 v2, 0x0

    move v8, v2

    move v2, v3

    :goto_0
    if-lt v8, v11, :cond_0

    const/4 v3, -0x1

    if-ne v2, v3, :cond_8

    :goto_1
    return v5

    :cond_0
    aget v3, v10, v8

    aget-object v12, v9, v3

    const/4 v3, 0x0

    move/from16 v0, p1

    move/from16 v1, p2

    invoke-virtual {v12, v0, v1}, Landroid/inputmethodservice/Keyboard$Key;->isInside(II)Z

    move-result v6

    if-eqz v6, :cond_1

    aget v2, v10, v8

    :cond_1
    move-object/from16 v0, p0

    iget-boolean v7, v0, Lcom/milad/klidboard/view/d;->U:Z

    if-eqz v7, :cond_2

    move/from16 v0, p1

    move/from16 v1, p2

    invoke-virtual {v12, v0, v1}, Landroid/inputmethodservice/Keyboard$Key;->squaredDistanceFrom(II)I

    move-result v3

    move-object/from16 v0, p0

    iget v7, v0, Lcom/milad/klidboard/view/d;->K:I

    if-lt v3, v7, :cond_3

    :cond_2
    if-eqz v6, :cond_a

    :cond_3
    iget-object v6, v12, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v7, 0x0

    aget v6, v6, v7

    const/16 v7, 0x20

    if-le v6, v7, :cond_a

    iget-object v6, v12, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    array-length v13, v6

    if-ge v3, v4, :cond_9

    aget v6, v10, v8

    move v5, v3

    :goto_2
    if-nez p3, :cond_4

    move v3, v5

    move v4, v6

    :goto_3
    add-int/lit8 v5, v8, 0x1

    move v8, v5

    move v5, v4

    move v4, v3

    goto :goto_0

    :cond_4
    const/4 v4, 0x0

    :goto_4
    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/milad/klidboard/view/d;->aB:[I

    array-length v7, v7

    if-lt v4, v7, :cond_5

    move v3, v5

    move v4, v6

    goto :goto_3

    :cond_5
    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/milad/klidboard/view/d;->aB:[I

    aget v7, v7, v4

    if-le v7, v3, :cond_7

    move-object/from16 v0, p0

    iget-object v7, v0, Lcom/milad/klidboard/view/d;->aB:[I

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/milad/klidboard/view/d;->aB:[I

    add-int v15, v4, v13

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->aB:[I

    move-object/from16 v16, v0

    move-object/from16 v0, v16

    array-length v0, v0

    move/from16 v16, v0

    sub-int v16, v16, v4

    sub-int v16, v16, v13

    move/from16 v0, v16

    invoke-static {v7, v4, v14, v15, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int v7, v4, v13

    move-object/from16 v0, p3

    array-length v14, v0

    sub-int/2addr v14, v4

    sub-int/2addr v14, v13

    move-object/from16 v0, p3

    move-object/from16 v1, p3

    invoke-static {v0, v4, v1, v7, v14}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/4 v7, 0x0

    :goto_5
    if-lt v7, v13, :cond_6

    move v3, v5

    move v4, v6

    goto :goto_3

    :cond_6
    add-int v14, v4, v7

    iget-object v15, v12, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v15, v15, v7

    aput v15, p3, v14

    move-object/from16 v0, p0

    iget-object v14, v0, Lcom/milad/klidboard/view/d;->aB:[I

    add-int v15, v4, v7

    aput v3, v14, v15

    add-int/lit8 v7, v7, 0x1

    goto :goto_5

    :cond_7
    add-int/lit8 v4, v4, 0x1

    goto :goto_4

    :cond_8
    move v5, v2

    goto/16 :goto_1

    :cond_9
    move v6, v5

    move v5, v4

    goto :goto_2

    :cond_a
    move v3, v4

    move v4, v5

    goto :goto_3
.end method

.method static synthetic a(Lcom/milad/klidboard/view/d;)Landroid/widget/TextView;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    return-object v0
.end method

.method private a(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->isShifted()Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const/4 v1, 0x3

    if-ge v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isLowerCase(C)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method private a()V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->ak:Landroid/view/GestureDetector;

    if-nez v0, :cond_0

    new-instance v0, Landroid/view/GestureDetector;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    new-instance v2, Lcom/milad/klidboard/view/f;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/view/f;-><init>(Lcom/milad/klidboard/view/d;)V

    invoke-direct {v0, v1, v2}, Landroid/view/GestureDetector;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->ak:Landroid/view/GestureDetector;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->ak:Landroid/view/GestureDetector;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/GestureDetector;->setIsLongpressEnabled(Z)V

    :cond_0
    return-void
.end method

.method private a(IIIJ)V
    .locals 6

    const/4 v5, 0x0

    const/4 v4, -0x1

    if-eq p1, v4, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    array-length v0, v0

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    aget-object v1, v0, p1

    iget-object v0, v1, Landroid/inputmethodservice/Keyboard$Key;->text:Ljava/lang/CharSequence;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    iget-object v1, v1, Landroid/inputmethodservice/Keyboard$Key;->text:Ljava/lang/CharSequence;

    invoke-interface {v0, v1}, Lcom/milad/klidboard/view/h;->a(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v0, v4}, Lcom/milad/klidboard/view/h;->d(I)V

    :goto_0
    iput p1, p0, Lcom/milad/klidboard/view/d;->aC:I

    iput-wide p4, p0, Lcom/milad/klidboard/view/d;->aE:J

    :cond_0
    return-void

    :cond_1
    iget-object v0, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v5

    sget v2, Lcom/milad/klidboard/view/d;->aA:I

    new-array v2, v2, [I

    invoke-static {v2, v4}, Ljava/util/Arrays;->fill([II)V

    invoke-direct {p0, p2, p3, v2}, Lcom/milad/klidboard/view/d;->a(II[I)I

    iget-boolean v3, p0, Lcom/milad/klidboard/view/d;->aF:Z

    if-eqz v3, :cond_2

    iget v0, p0, Lcom/milad/klidboard/view/d;->aD:I

    if-eq v0, v4, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    const/4 v3, -0x5

    sget-object v4, Lcom/milad/klidboard/view/d;->a:[I

    invoke-interface {v0, v3, v4}, Lcom/milad/klidboard/view/h;->a(I[I)V

    :goto_1
    iget-object v0, v1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    iget v1, p0, Lcom/milad/klidboard/view/d;->aD:I

    aget v0, v0, v1

    :cond_2
    iget-object v1, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v1, v0, v2}, Lcom/milad/klidboard/view/h;->a(I[I)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v1, v0}, Lcom/milad/klidboard/view/h;->d(I)V

    goto :goto_0

    :cond_3
    iput v5, p0, Lcom/milad/klidboard/view/d;->aD:I

    goto :goto_1
.end method

.method private a(JI)V
    .locals 9

    const-wide/16 v6, 0x320

    const/4 v2, 0x1

    const/4 v4, -0x1

    if-ne p3, v4, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    aget-object v0, v0, p3

    iget-object v1, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    array-length v1, v1

    if-le v1, v2, :cond_3

    iput-boolean v2, p0, Lcom/milad/klidboard/view/d;->aF:Z

    iget-wide v2, p0, Lcom/milad/klidboard/view/d;->aE:J

    add-long/2addr v2, v6

    cmp-long v1, p1, v2

    if-gez v1, :cond_2

    iget v1, p0, Lcom/milad/klidboard/view/d;->aC:I

    if-ne p3, v1, :cond_2

    iget v1, p0, Lcom/milad/klidboard/view/d;->aD:I

    add-int/lit8 v1, v1, 0x1

    iget-object v0, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    array-length v0, v0

    rem-int v0, v1, v0

    iput v0, p0, Lcom/milad/klidboard/view/d;->aD:I

    goto :goto_0

    :cond_2
    iput v4, p0, Lcom/milad/klidboard/view/d;->aD:I

    goto :goto_0

    :cond_3
    iget-wide v0, p0, Lcom/milad/klidboard/view/d;->aE:J

    add-long/2addr v0, v6

    cmp-long v0, p1, v0

    if-gtz v0, :cond_4

    iget v0, p0, Lcom/milad/klidboard/view/d;->aC:I

    if-eq p3, v0, :cond_0

    :cond_4
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->r()V

    goto :goto_0
.end method

.method private a(Landroid/content/Context;Landroid/view/LayoutInflater;)V
    .locals 1

    # 3.6.0: the original toolbox popup (layout toolbox_panel / smartbar.ToolBox) was removed.
    # Only the PopupWindow object stays, because f() still dismisses it if it is ever showing.
    new-instance v0, Landroid/widget/PopupWindow;

    invoke-direct {v0, p1}, Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->u:Landroid/widget/PopupWindow;

    return-void
.end method

.method private a(Landroid/inputmethodservice/Keyboard;)V
    .locals 7

    const/4 v0, 0x0

    if-nez p1, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    iget-object v2, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    if-eqz v2, :cond_0

    array-length v3, v2

    move v1, v0

    :goto_1
    if-lt v0, v3, :cond_2

    if-ltz v1, :cond_0

    if-eqz v3, :cond_0

    int-to-float v0, v1

    const v1, 0x3fb33333    # 1.4f

    mul-float/2addr v0, v1

    int-to-float v1, v3

    div-float/2addr v0, v1

    float-to-int v0, v0

    iput v0, p0, Lcom/milad/klidboard/view/d;->K:I

    iget v0, p0, Lcom/milad/klidboard/view/d;->K:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->K:I

    mul-int/2addr v0, v1

    iput v0, p0, Lcom/milad/klidboard/view/d;->K:I

    goto :goto_0

    :cond_2
    aget-object v4, v2, v0

    iget v5, v4, Landroid/inputmethodservice/Keyboard$Key;->width:I

    iget v6, v4, Landroid/inputmethodservice/Keyboard$Key;->height:I

    invoke-static {v5, v6}, Ljava/lang/Math;->min(II)I

    move-result v5

    iget v4, v4, Landroid/inputmethodservice/Keyboard$Key;->gap:I

    add-int/2addr v4, v5

    add-int/2addr v1, v4

    add-int/lit8 v0, v0, 0x1

    goto :goto_1
.end method

.method static synthetic a(Lcom/milad/klidboard/view/d;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/milad/klidboard/view/d;->c(I)V

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/view/d;IIIJ)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/milad/klidboard/view/d;->a(IIIJ)V

    return-void
.end method

.method private a(Landroid/view/MotionEvent;)Z
    .locals 3

    const/4 v0, 0x0

    iget v1, p0, Lcom/milad/klidboard/view/d;->ao:I

    if-nez v1, :cond_1

    :cond_0
    :goto_0
    return v0

    :cond_1
    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    if-ltz v1, :cond_0

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    array-length v2, v2

    if-ge v1, v2, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    aget-object v0, v0, v1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/d;->a(Landroid/inputmethodservice/Keyboard$Key;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/milad/klidboard/view/d;->ap:Z

    const/4 v1, -0x1

    invoke-direct {p0, v1}, Lcom/milad/klidboard/view/d;->b(I)V

    goto :goto_0
.end method

.method private a(Landroid/view/MotionEvent;Z)Z
    .locals 12

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    float-to-int v0, v0

    iget v1, p0, Lcom/milad/klidboard/view/d;->o:I

    sub-int v1, v0, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v0

    float-to-int v0, v0

    iget v2, p0, Lcom/milad/klidboard/view/d;->l:I

    sub-int/2addr v0, v2

    iget v2, p0, Lcom/milad/klidboard/view/d;->J:I

    neg-int v2, v2

    if-lt v0, v2, :cond_0

    iget v2, p0, Lcom/milad/klidboard/view/d;->J:I

    add-int/2addr v0, v2

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v4

    if-nez v6, :cond_1

    const/4 v2, 0x0

    iput v2, p0, Lcom/milad/klidboard/view/d;->s:I

    iput v2, p0, Lcom/milad/klidboard/view/d;->r:I

    :cond_1
    iget-object v2, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v3, "movedelay"

    const/4 v7, 0x1

    invoke-interface {v2, v3, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_6

    iget v2, p0, Lcom/milad/klidboard/view/d;->r:I

    if-nez v2, :cond_4

    iput v1, p0, Lcom/milad/klidboard/view/d;->r:I

    :goto_0
    iget v2, p0, Lcom/milad/klidboard/view/d;->s:I

    if-nez v2, :cond_5

    iput v0, p0, Lcom/milad/klidboard/view/d;->s:I

    move v3, v0

    move v2, v1

    :goto_1
    const/4 v0, 0x0

    invoke-direct {p0, v2, v3, v0}, Lcom/milad/klidboard/view/d;->a(II[I)I

    move-result v7

    iput-boolean p2, p0, Lcom/milad/klidboard/view/d;->as:Z

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    if-ne v6, v0, :cond_2

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->aT:Z

    if-eqz v0, :cond_7

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    :cond_2
    :goto_2
    if-nez v6, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->at:Lcom/milad/klidboard/view/i;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/i;->a()V

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->at:Lcom/milad/klidboard/view/i;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/view/i;->a(Landroid/view/MotionEvent;)V

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->ap:Z

    if-eqz v0, :cond_8

    if-eqz v6, :cond_8

    const/4 v0, 0x3

    if-eq v6, v0, :cond_8

    const/4 v0, 0x1

    :goto_3
    return v0

    :cond_4
    iget v2, p0, Lcom/milad/klidboard/view/d;->r:I

    int-to-float v2, v2

    const v3, 0x3e99999a    # 0.3f

    iget v7, p0, Lcom/milad/klidboard/view/d;->r:I

    sub-int/2addr v1, v7

    int-to-float v1, v1

    mul-float/2addr v1, v3

    add-float/2addr v1, v2

    float-to-int v1, v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->r:I

    goto :goto_0

    :cond_5
    iget v2, p0, Lcom/milad/klidboard/view/d;->s:I

    int-to-float v2, v2

    const v3, 0x3e99999a    # 0.3f

    iget v7, p0, Lcom/milad/klidboard/view/d;->s:I

    sub-int/2addr v0, v7

    int-to-float v0, v0

    mul-float/2addr v0, v3

    add-float/2addr v0, v2

    float-to-int v0, v0

    iput v0, p0, Lcom/milad/klidboard/view/d;->s:I

    :cond_6
    move v3, v0

    move v2, v1

    goto :goto_1

    :cond_7
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/view/d;->aT:Z

    goto :goto_2

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->ak:Landroid/view/GestureDetector;

    invoke-virtual {v0, p1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    if-eqz v0, :cond_9

    const/4 v0, -0x1

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->b(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    const/4 v0, 0x1

    goto :goto_3

    :cond_9
    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->C:Z

    if-eqz v0, :cond_a

    const/4 v0, 0x3

    if-eq v6, v0, :cond_a

    const/4 v0, 0x1

    goto :goto_3

    :cond_a
    packed-switch v6, :pswitch_data_0

    :goto_4
    iput v2, p0, Lcom/milad/klidboard/view/d;->Q:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->R:I

    const/4 v0, 0x1

    goto :goto_3

    :pswitch_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/d;->ap:Z

    iput v2, p0, Lcom/milad/klidboard/view/d;->S:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->T:I

    iput v2, p0, Lcom/milad/klidboard/view/d;->ad:I

    iput v3, p0, Lcom/milad/klidboard/view/d;->ae:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ah:J

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    const/4 v0, -0x1

    iput v0, p0, Lcom/milad/klidboard/view/d;->ac:I

    iput v7, p0, Lcom/milad/klidboard/view/d;->af:I

    iput v7, p0, Lcom/milad/klidboard/view/d;->ag:I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->aa:J

    iget-wide v0, p0, Lcom/milad/klidboard/view/d;->aa:J

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ab:J

    invoke-direct {p0, v4, v5, v7}, Lcom/milad/klidboard/view/d;->a(JI)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    const/4 v0, -0x1

    if-eq v7, v0, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    aget-object v0, v0, v7

    iget-object v0, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    const/4 v4, 0x0

    aget v0, v0, v4

    :goto_5
    invoke-interface {v1, v0}, Lcom/milad/klidboard/view/h;->c(I)V

    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    if-ltz v0, :cond_c

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    aget-object v0, v0, v1

    iget-boolean v0, v0, Landroid/inputmethodservice/Keyboard$Key;->repeatable:Z

    if-eqz v0, :cond_c

    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    iput v0, p0, Lcom/milad/klidboard/view/d;->an:I

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const-wide/16 v4, 0x190

    invoke-virtual {v1, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->d()Z

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->ap:Z

    if-eqz v0, :cond_c

    const/4 v0, -0x1

    iput v0, p0, Lcom/milad/klidboard/view/d;->an:I

    goto :goto_4

    :cond_b
    const/4 v0, 0x0

    goto :goto_5

    :cond_c
    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_d

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x4

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const-wide/16 v4, 0x15e

    invoke-virtual {v1, v0, v4, v5}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    :cond_d
    invoke-direct {p0, v7}, Lcom/milad/klidboard/view/d;->b(I)V

    goto/16 :goto_4

    :pswitch_1
    const/4 v0, 0x0

    const/4 v1, -0x1

    if-eq v7, v1, :cond_e

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    const/4 v6, -0x1

    if-ne v1, v6, :cond_10

    iput v7, p0, Lcom/milad/klidboard/view/d;->af:I

    iget-wide v8, p0, Lcom/milad/klidboard/view/d;->aa:J

    sub-long v8, v4, v8

    iput-wide v8, p0, Lcom/milad/klidboard/view/d;->ai:J

    :cond_e
    :goto_6
    if-nez v0, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    const/4 v0, -0x1

    if-eq v7, v0, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x4

    invoke-virtual {v0, v1, p1}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const-wide/16 v6, 0x15e

    invoke-virtual {v1, v0, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    :cond_f
    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->b(I)V

    iput-wide v4, p0, Lcom/milad/klidboard/view/d;->ab:J

    goto/16 :goto_4

    :cond_10
    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    if-ne v7, v1, :cond_11

    iget-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    iget-wide v8, p0, Lcom/milad/klidboard/view/d;->ab:J

    sub-long v8, v4, v8

    add-long/2addr v0, v8

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    const/4 v0, 0x1

    goto :goto_6

    :cond_11
    iget v1, p0, Lcom/milad/klidboard/view/d;->an:I

    const/4 v6, -0x1

    if-ne v1, v6, :cond_e

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->r()V

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    iput v1, p0, Lcom/milad/klidboard/view/d;->ac:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->Q:I

    iput v1, p0, Lcom/milad/klidboard/view/d;->ad:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->R:I

    iput v1, p0, Lcom/milad/klidboard/view/d;->ae:I

    iget-wide v8, p0, Lcom/milad/klidboard/view/d;->ai:J

    add-long/2addr v8, v4

    iget-wide v10, p0, Lcom/milad/klidboard/view/d;->ab:J

    sub-long/2addr v8, v10

    iput-wide v8, p0, Lcom/milad/klidboard/view/d;->ah:J

    iput v7, p0, Lcom/milad/klidboard/view/d;->af:I

    const-wide/16 v8, 0x0

    iput-wide v8, p0, Lcom/milad/klidboard/view/d;->ai:J

    goto :goto_6

    :pswitch_2
    const/4 v0, 0x0

    iput v0, p0, Lcom/milad/klidboard/view/d;->s:I

    iput v0, p0, Lcom/milad/klidboard/view/d;->r:I

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->p()V

    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    if-ne v7, v0, :cond_13

    iget-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    iget-wide v8, p0, Lcom/milad/klidboard/view/d;->ab:J

    sub-long v8, v4, v8

    add-long/2addr v0, v8

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    :goto_7
    const/4 v0, -0x1

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->b(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aj:[I

    const/4 v1, -0x1

    invoke-static {v0, v1}, Ljava/util/Arrays;->fill([II)V

    iget v0, p0, Lcom/milad/klidboard/view/d;->an:I

    const/4 v1, -0x1

    if-ne v0, v1, :cond_12

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->C:Z

    if-nez v0, :cond_12

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->ap:Z

    if-nez v0, :cond_12

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/view/d;->a(IIIJ)V

    :cond_12
    invoke-virtual {p0, v7}, Lcom/milad/klidboard/view/d;->a(I)V

    const/4 v0, -0x1

    iput v0, p0, Lcom/milad/klidboard/view/d;->an:I

    goto/16 :goto_4

    :cond_13
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->r()V

    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    iput v0, p0, Lcom/milad/klidboard/view/d;->ac:I

    iget-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    add-long/2addr v0, v4

    iget-wide v8, p0, Lcom/milad/klidboard/view/d;->ab:J

    sub-long/2addr v0, v8

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ah:J

    iput v7, p0, Lcom/milad/klidboard/view/d;->af:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->ai:J

    goto :goto_7

    :pswitch_3
    const/4 v0, 0x0

    iput v0, p0, Lcom/milad/klidboard/view/d;->s:I

    iput v0, p0, Lcom/milad/klidboard/view/d;->r:I

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->p()V

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->f()Z

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/view/d;->ap:Z

    const/4 v0, -0x1

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->b(I)V

    iget v0, p0, Lcom/milad/klidboard/view/d;->af:I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/d;->a(I)V

    goto/16 :goto_4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_2
        :pswitch_1
        :pswitch_3
    .end packed-switch
.end method

.method static synthetic a(Lcom/milad/klidboard/view/d;Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-direct {p0, p1}, Lcom/milad/klidboard/view/d;->a(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method private b(Landroid/inputmethodservice/Keyboard$Key;)Ljava/lang/CharSequence;
    .locals 4

    const/4 v0, 0x0

    iget-boolean v1, p0, Lcom/milad/klidboard/view/d;->aF:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aG:Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aG:Ljava/lang/StringBuilder;

    iget-object v2, p1, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    iget v3, p0, Lcom/milad/klidboard/view/d;->aD:I

    if-gez v3, :cond_0

    :goto_0
    aget v0, v2, v0

    int-to-char v0, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aG:Ljava/lang/StringBuilder;

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->a(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    :goto_1
    return-object v0

    :cond_0
    iget v0, p0, Lcom/milad/klidboard/view/d;->aD:I

    goto :goto_0

    :cond_1
    iget-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->a(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    goto :goto_1
.end method

.method private b()V
    .locals 26

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_0

    move-object/from16 v0, p0

    iget-boolean v4, v0, Lcom/milad/klidboard/view/d;->aK:Z

    if-eqz v4, :cond_3

    :cond_0
    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    if-eqz v4, :cond_1

    move-object/from16 v0, p0

    iget-boolean v4, v0, Lcom/milad/klidboard/view/d;->aK:Z

    if-eqz v4, :cond_2

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v4

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v5

    if-ne v4, v5, :cond_1

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v5

    if-eq v4, v5, :cond_2

    :cond_1
    const/4 v4, 0x1

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    const/4 v5, 0x1

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v6

    invoke-static {v5, v6}, Ljava/lang/Math;->max(II)I

    move-result v5

    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v4, v5, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v4

    move-object/from16 v0, p0

    iput-object v4, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    new-instance v4, Landroid/graphics/Canvas;

    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    invoke-direct {v4, v5}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    move-object/from16 v0, p0

    iput-object v4, v0, Lcom/milad/klidboard/view/d;->aL:Landroid/graphics/Canvas;

    :cond_2
    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->i()V

    const/4 v4, 0x0

    move-object/from16 v0, p0

    iput-boolean v4, v0, Lcom/milad/klidboard/view/d;->aK:Z

    :cond_3
    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aL:Landroid/graphics/Canvas;

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1a

    if-lt v5, v6, :cond_4

    invoke-virtual {v4}, Landroid/graphics/Canvas;->save()I

    :goto_0
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    if-nez v5, :cond_5

    :goto_1
    return-void

    :cond_4
    move-object/from16 v0, p0

    iget-object v5, v0, Lcom/milad/klidboard/view/d;->aI:Landroid/graphics/Rect;

    sget-object v6, Landroid/graphics/Region$Op;->REPLACE:Landroid/graphics/Region$Op;

    invoke-virtual {v4, v5, v6}, Landroid/graphics/Canvas;->clipRect(Landroid/graphics/Rect;Landroid/graphics/Region$Op;)Z

    goto :goto_0

    :cond_5
    move-object/from16 v0, p0

    iget-object v9, v0, Lcom/milad/klidboard/view/d;->V:Landroid/graphics/Paint;

    move-object/from16 v0, p0

    iget-object v10, v0, Lcom/milad/klidboard/view/d;->az:Landroid/graphics/drawable/Drawable;

    move-object/from16 v0, p0

    iget-object v11, v0, Lcom/milad/klidboard/view/d;->aN:Landroid/graphics/drawable/Drawable;

    move-object/from16 v0, p0

    iget-object v6, v0, Lcom/milad/klidboard/view/d;->ar:Landroid/graphics/Rect;

    move-object/from16 v0, p0

    iget-object v12, v0, Lcom/milad/klidboard/view/d;->W:Landroid/graphics/Rect;

    move-object/from16 v0, p0

    iget v13, v0, Lcom/milad/klidboard/view/d;->o:I

    move-object/from16 v0, p0

    iget v14, v0, Lcom/milad/klidboard/view/d;->l:I

    move-object/from16 v0, p0

    iget-object v15, v0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->aq:Landroid/inputmethodservice/Keyboard$Key;

    move-object/from16 v16, v0

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/milad/klidboard/view/d;->aO:Landroid/graphics/Typeface;

    move-object/from16 v17, v0

    move-object/from16 v0, p0

    iget v0, v0, Lcom/milad/klidboard/view/d;->aX:I

    move/from16 v18, v0

    move-object/from16 v0, p0

    iget v5, v0, Lcom/milad/klidboard/view/d;->g:I

    invoke-virtual {v9, v5}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v5, 0x0

    if-eqz v16, :cond_16

    invoke-virtual {v4, v6}, Landroid/graphics/Canvas;->getClipBounds(Landroid/graphics/Rect;)Z

    move-result v7

    if-eqz v7, :cond_16

    move-object/from16 v0, v16

    iget v7, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    add-int/2addr v7, v13

    add-int/lit8 v7, v7, -0x1

    iget v8, v6, Landroid/graphics/Rect;->left:I

    if-gt v7, v8, :cond_16

    move-object/from16 v0, v16

    iget v7, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    add-int/2addr v7, v14

    add-int/lit8 v7, v7, -0x1

    iget v8, v6, Landroid/graphics/Rect;->top:I

    if-gt v7, v8, :cond_16

    move-object/from16 v0, v16

    iget v7, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    move-object/from16 v0, v16

    iget v8, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v7, v8

    add-int/2addr v7, v13

    add-int/lit8 v7, v7, 0x1

    iget v8, v6, Landroid/graphics/Rect;->right:I

    if-lt v7, v8, :cond_16

    move-object/from16 v0, v16

    iget v7, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    move-object/from16 v0, v16

    iget v8, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v7, v8

    add-int/2addr v7, v14

    add-int/lit8 v7, v7, 0x1

    iget v6, v6, Landroid/graphics/Rect;->bottom:I

    if-lt v7, v6, :cond_16

    const/4 v5, 0x1

    move v7, v5

    :goto_2
    const/4 v5, 0x0

    sget-object v6, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    invoke-virtual {v4, v5, v6}, Landroid/graphics/Canvas;->drawColor(ILandroid/graphics/PorterDuff$Mode;)V

    array-length v0, v15

    move/from16 v19, v0

    const/4 v5, 0x0

    move v8, v5

    :goto_3
    move/from16 v0, v19

    if-lt v8, v0, :cond_7

    const/4 v5, 0x0

    move-object/from16 v0, p0

    iput-object v5, v0, Lcom/milad/klidboard/view/d;->aq:Landroid/inputmethodservice/Keyboard$Key;

    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/milad/klidboard/view/d;->C:Z

    if-eqz v5, :cond_6

    move-object/from16 v0, p0

    iget v5, v0, Lcom/milad/klidboard/view/d;->j:F

    const/high16 v6, 0x437f0000    # 255.0f

    mul-float/2addr v5, v6

    float-to-int v5, v5

    shl-int/lit8 v5, v5, 0x18

    invoke-virtual {v9, v5}, Landroid/graphics/Paint;->setColor(I)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v7

    int-to-float v7, v7

    invoke-virtual/range {p0 .. p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v8

    int-to-float v8, v8

    invoke-virtual/range {v4 .. v9}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_6
    const/4 v4, 0x0

    move-object/from16 v0, p0

    iput-boolean v4, v0, Lcom/milad/klidboard/view/d;->aH:Z

    move-object/from16 v0, p0

    iget-object v4, v0, Lcom/milad/klidboard/view/d;->aI:Landroid/graphics/Rect;

    invoke-virtual {v4}, Landroid/graphics/Rect;->setEmpty()V

    goto/16 :goto_1

    :cond_7
    aget-object v6, v15, v8

    if-eqz v7, :cond_8

    move-object/from16 v0, v16

    if-eq v0, v6, :cond_8

    :goto_4
    add-int/lit8 v5, v8, 0x1

    move v8, v5

    goto :goto_3

    :cond_8
    invoke-virtual {v6}, Landroid/inputmethodservice/Keyboard$Key;->getCurrentDrawableState()[I

    move-result-object v20

    instance-of v5, v6, Lcom/milad/klidboard/aa;

    if-eqz v5, :cond_e

    move-object v5, v6

    check-cast v5, Lcom/milad/klidboard/aa;

    invoke-virtual {v5}, Lcom/milad/klidboard/aa;->a()Z

    move-result v5

    if-eqz v5, :cond_9

    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/milad/klidboard/view/d;->aR:Z

    if-nez v5, :cond_a

    :cond_9
    move-object v5, v6

    check-cast v5, Lcom/milad/klidboard/aa;

    invoke-virtual {v5}, Lcom/milad/klidboard/aa;->b()Z

    move-result v5

    if-eqz v5, :cond_e

    move-object/from16 v0, p0

    iget-boolean v5, v0, Lcom/milad/klidboard/view/d;->aS:Z

    if-eqz v5, :cond_e

    :cond_a
    move-object/from16 v0, v20

    invoke-virtual {v11, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    invoke-virtual {v11}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    move/from16 v20, v0

    iget v0, v5, Landroid/graphics/Rect;->right:I

    move/from16 v21, v0

    move/from16 v0, v20

    move/from16 v1, v21

    if-ne v0, v1, :cond_b

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v20, v0

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    move/from16 v0, v20

    if-eq v0, v5, :cond_c

    :cond_b
    const/4 v5, 0x0

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    move/from16 v20, v0

    sub-int v20, v20, v18

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v21, v0

    move/from16 v0, v18

    move/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v11, v0, v5, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :cond_c
    iget v5, v6, Landroid/inputmethodservice/Keyboard$Key;->x:I

    add-int/2addr v5, v13

    int-to-float v5, v5

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->y:I

    move/from16 v20, v0

    add-int v20, v20, v14

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    invoke-virtual {v4, v5, v0}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-static {v11, v4, v6}, Lcom/milad/klidboard/modern/KeyStyle;->drawKey(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;Landroid/inputmethodservice/Keyboard$Key;)V

    :goto_5
    iget-object v5, v6, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    if-nez v5, :cond_11

    const/4 v5, 0x0

    :goto_6
    if-eqz v5, :cond_15

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v20

    const/16 v21, 0x1

    move/from16 v0, v20

    move/from16 v1, v21

    if-le v0, v1, :cond_13

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    move-object/from16 v20, v0

    move-object/from16 v0, v20

    array-length v0, v0

    move/from16 v20, v0

    const/16 v21, 0x2

    move/from16 v0, v20

    move/from16 v1, v21

    if-ge v0, v1, :cond_13

    move-object/from16 v0, p0

    iget v0, v0, Lcom/milad/klidboard/view/d;->e:I

    move/from16 v20, v0

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v5, v0}, Ljava/lang/String;->charAt(I)C

    move-result v20

    const/16 v21, 0x600

    move/from16 v0, v20

    move/from16 v1, v21

    if-ge v0, v1, :cond_12

    sget-object v20, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    move-object/from16 v0, v20

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    :goto_7
    move-object/from16 v0, p0

    iget v0, v0, Lcom/milad/klidboard/view/d;->h:F

    move/from16 v20, v0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v0, p0

    iget v0, v0, Lcom/milad/klidboard/view/d;->i:I

    move/from16 v23, v0

    move/from16 v0, v20

    move/from16 v1, v21

    move/from16 v2, v22

    move/from16 v3, v23

    invoke-virtual {v9, v0, v1, v2, v3}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    move/from16 v20, v0

    iget v0, v12, Landroid/graphics/Rect;->left:I

    move/from16 v21, v0

    sub-int v20, v20, v21

    iget v0, v12, Landroid/graphics/Rect;->right:I

    move/from16 v21, v0

    sub-int v20, v20, v21

    div-int/lit8 v20, v20, 0x2

    iget v0, v12, Landroid/graphics/Rect;->left:I

    move/from16 v21, v0

    add-int v20, v20, v21

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v21, v0

    iget v0, v12, Landroid/graphics/Rect;->top:I

    move/from16 v22, v0

    sub-int v21, v21, v22

    iget v0, v12, Landroid/graphics/Rect;->bottom:I

    move/from16 v22, v0

    sub-int v21, v21, v22

    div-int/lit8 v21, v21, 0x2

    move/from16 v0, v21

    int-to-float v0, v0

    move/from16 v21, v0

    invoke-virtual {v9}, Landroid/graphics/Paint;->getTextSize()F

    move-result v22

    invoke-virtual {v9}, Landroid/graphics/Paint;->descent()F

    move-result v23

    sub-float v22, v22, v23

    const/high16 v23, 0x40000000    # 2.0f

    div-float v22, v22, v23

    add-float v21, v21, v22

    iget v0, v12, Landroid/graphics/Rect;->top:I

    move/from16 v22, v0

    move/from16 v0, v22

    int-to-float v0, v0

    move/from16 v22, v0

    add-float v21, v21, v22

    move/from16 v0, v20

    move/from16 v1, v21

    invoke-virtual {v4, v5, v0, v1, v9}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    const/4 v5, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move/from16 v0, v20

    move/from16 v1, v21

    move/from16 v2, v22

    invoke-virtual {v9, v5, v0, v1, v2}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    :cond_d
    :goto_8
    iget v5, v6, Landroid/inputmethodservice/Keyboard$Key;->x:I

    neg-int v5, v5

    sub-int/2addr v5, v13

    int-to-float v5, v5

    iget v6, v6, Landroid/inputmethodservice/Keyboard$Key;->y:I

    neg-int v6, v6

    sub-int/2addr v6, v14

    int-to-float v6, v6

    invoke-virtual {v4, v5, v6}, Landroid/graphics/Canvas;->translate(FF)V

    goto/16 :goto_4

    :cond_e
    move-object/from16 v0, v20

    invoke-virtual {v10, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    invoke-virtual {v10}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    move/from16 v20, v0

    iget v0, v5, Landroid/graphics/Rect;->right:I

    move/from16 v21, v0

    move/from16 v0, v20

    move/from16 v1, v21

    if-ne v0, v1, :cond_f

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v20, v0

    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    move/from16 v0, v20

    if-eq v0, v5, :cond_10

    :cond_f
    const/4 v5, 0x0

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    move/from16 v20, v0

    sub-int v20, v20, v18

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v21, v0

    move/from16 v0, v18

    move/from16 v1, v20

    move/from16 v2, v21

    invoke-virtual {v10, v0, v5, v1, v2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :cond_10
    iget v5, v6, Landroid/inputmethodservice/Keyboard$Key;->x:I

    add-int/2addr v5, v13

    int-to-float v5, v5

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->y:I

    move/from16 v20, v0

    add-int v20, v20, v14

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    invoke-virtual {v4, v5, v0}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-static {v10, v4, v6}, Lcom/milad/klidboard/modern/KeyStyle;->drawKey(Landroid/graphics/drawable/Drawable;Landroid/graphics/Canvas;Landroid/inputmethodservice/Keyboard$Key;)V

    goto/16 :goto_5

    :cond_11
    iget-object v5, v6, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    move-object/from16 v0, p0

    invoke-direct {v0, v5}, Lcom/milad/klidboard/view/d;->a(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v5

    goto/16 :goto_6

    :cond_12
    move-object/from16 v0, v17

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    goto/16 :goto_7

    :cond_13
    move-object/from16 v0, p0

    iget v0, v0, Lcom/milad/klidboard/view/d;->f:I

    move/from16 v20, v0

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    const/16 v20, 0x0

    move/from16 v0, v20

    invoke-virtual {v5, v0}, Ljava/lang/String;->charAt(I)C

    move-result v20

    const/16 v21, 0x600

    move/from16 v0, v20

    move/from16 v1, v21

    if-ge v0, v1, :cond_14

    sget-object v20, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    move-object/from16 v0, v20

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    goto/16 :goto_7

    :cond_14
    move-object/from16 v0, v17

    invoke-virtual {v9, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    goto/16 :goto_7

    :cond_15
    iget-object v5, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    if-eqz v5, :cond_d

    iget v5, v6, Landroid/inputmethodservice/Keyboard$Key;->width:I

    iget v0, v12, Landroid/graphics/Rect;->left:I

    move/from16 v20, v0

    sub-int v5, v5, v20

    iget v0, v12, Landroid/graphics/Rect;->right:I

    move/from16 v20, v0

    sub-int v5, v5, v20

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v20, v0

    invoke-virtual/range {v20 .. v20}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v20

    sub-int v5, v5, v20

    div-int/lit8 v5, v5, 0x2

    iget v0, v12, Landroid/graphics/Rect;->left:I

    move/from16 v20, v0

    add-int v5, v5, v20

    iget v0, v6, Landroid/inputmethodservice/Keyboard$Key;->height:I

    move/from16 v20, v0

    iget v0, v12, Landroid/graphics/Rect;->top:I

    move/from16 v21, v0

    sub-int v20, v20, v21

    iget v0, v12, Landroid/graphics/Rect;->bottom:I

    move/from16 v21, v0

    sub-int v20, v20, v21

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v21, v0

    invoke-virtual/range {v21 .. v21}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v21

    sub-int v20, v20, v21

    div-int/lit8 v20, v20, 0x2

    iget v0, v12, Landroid/graphics/Rect;->top:I

    move/from16 v21, v0

    add-int v20, v20, v21

    int-to-float v0, v5

    move/from16 v21, v0

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v22, v0

    move/from16 v0, v21

    move/from16 v1, v22

    invoke-virtual {v4, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v21, v0

    const/16 v22, 0x0

    const/16 v23, 0x0

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v24, v0

    invoke-virtual/range {v24 .. v24}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v24

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v25, v0

    invoke-virtual/range {v25 .. v25}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v25

    invoke-virtual/range {v21 .. v25}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    move-object/from16 v21, v0

    move-object/from16 v0, v21

    invoke-virtual {v0, v4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    neg-int v5, v5

    int-to-float v5, v5

    move/from16 v0, v20

    neg-int v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    int-to-float v0, v0

    move/from16 v20, v0

    move/from16 v0, v20

    invoke-virtual {v4, v5, v0}, Landroid/graphics/Canvas;->translate(FF)V

    goto/16 :goto_8

    :cond_16
    move v7, v5

    goto/16 :goto_2
.end method

.method private b(I)V
    .locals 9

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v8, -0x1

    iget v3, p0, Lcom/milad/klidboard/view/d;->d:I

    iget-object v4, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    iput p1, p0, Lcom/milad/klidboard/view/d;->d:I

    iget-object v5, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    iget v0, p0, Lcom/milad/klidboard/view/d;->d:I

    if-eq v3, v0, :cond_1

    if-eq v3, v8, :cond_0

    array-length v0, v5

    if-le v0, v3, :cond_0

    aget-object v6, v5, v3

    iget v0, p0, Lcom/milad/klidboard/view/d;->d:I

    if-ne v0, v8, :cond_4

    move v0, v1

    :goto_0
    invoke-virtual {v6, v0}, Landroid/inputmethodservice/Keyboard$Key;->onReleased(Z)V

    invoke-virtual {p0, v3}, Lcom/milad/klidboard/view/d;->a(I)V

    iget-object v0, v6, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v2

    :cond_0
    iget v0, p0, Lcom/milad/klidboard/view/d;->d:I

    if-eq v0, v8, :cond_1

    array-length v0, v5

    iget v6, p0, Lcom/milad/klidboard/view/d;->d:I

    if-le v0, v6, :cond_1

    iget v0, p0, Lcom/milad/klidboard/view/d;->d:I

    aget-object v0, v5, v0

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard$Key;->onPressed()V

    iget v5, p0, Lcom/milad/klidboard/view/d;->d:I

    invoke-virtual {p0, v5}, Lcom/milad/klidboard/view/d;->a(I)V

    iget-object v0, v0, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    aget v0, v0, v2

    :cond_1
    iget v0, p0, Lcom/milad/klidboard/view/d;->d:I

    if-eq v3, v0, :cond_3

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->M:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    invoke-virtual {v4}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_2

    if-ne p1, v8, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v5, 0x2

    invoke-virtual {v3, v5}, Landroid/os/Handler;->obtainMessage(I)Landroid/os/Message;

    move-result-object v3

    const-wide/16 v6, 0x46

    invoke-virtual {v0, v3, v6, v7}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    :cond_2
    if-eq p1, v8, :cond_3

    invoke-virtual {v4}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getVisibility()I

    move-result v0

    if-nez v0, :cond_5

    invoke-direct {p0, p1}, Lcom/milad/klidboard/view/d;->c(I)V

    :cond_3
    :goto_1
    return-void

    :cond_4
    move v0, v2

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    invoke-virtual {v3, v1, p1, v2}, Landroid/os/Handler;->obtainMessage(III)Landroid/os/Message;

    move-result-object v1

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->sendMessageDelayed(Landroid/os/Message;J)Z

    goto :goto_1
.end method

.method static synthetic b(Lcom/milad/klidboard/view/d;)Z
    .locals 1

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->d()Z

    move-result v0

    return v0
.end method

.method private c(I)V
    .locals 12

    const/4 v6, 0x2

    const-wide/high16 v10, 0x4004000000000000L    # 2.5

    const/4 v7, 0x1

    const/4 v4, 0x0

    const/4 v8, 0x0

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aO:Landroid/graphics/Typeface;

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    if-ltz p1, :cond_0

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    array-length v3, v3

    if-lt p1, v3, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    aget-object v2, v2, p1

    iget-object v3, v2, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    if-nez v3, :cond_0

    if-eqz v3, :cond_6

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    iget-object v0, v2, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    if-eqz v0, :cond_5

    iget-object v0, v2, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    :goto_1
    invoke-virtual {v3, v4, v4, v4, v0}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-static {v8, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v3

    invoke-static {v8, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v4

    invoke-virtual {v0, v3, v4}, Landroid/widget/TextView;->measure(II)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getMeasuredWidth()I

    move-result v0

    iget v3, v2, Landroid/inputmethodservice/Keyboard$Key;->width:I

    iget-object v4, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getPaddingLeft()I

    move-result v4

    add-int/2addr v3, v4

    iget-object v4, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v4}, Landroid/widget/TextView;->getPaddingRight()I

    move-result v4

    add-int/2addr v3, v4

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v3

    iget v4, p0, Lcom/milad/klidboard/view/d;->x:I

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    if-eqz v0, :cond_2

    iput v3, v0, Landroid/view/ViewGroup$LayoutParams;->width:I

    iput v4, v0, Landroid/view/ViewGroup$LayoutParams;->height:I

    :cond_2
    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->L:Z

    if-nez v0, :cond_a

    iget v0, v2, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget-object v5, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v5}, Landroid/widget/TextView;->getPaddingLeft()I

    move-result v5

    sub-int/2addr v0, v5

    iget v5, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v0, v5

    iput v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v0, v2, Landroid/inputmethodservice/Keyboard$Key;->y:I

    sub-int/2addr v0, v4

    iget v5, p0, Lcom/milad/klidboard/view/d;->w:I

    add-int/2addr v0, v5

    iput v0, p0, Lcom/milad/klidboard/view/d;->P:I

    :goto_3
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    invoke-virtual {v0, v6}, Landroid/os/Handler;->removeMessages(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/d;->getLocationInWindow([I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v5, v0, v8

    iget v6, p0, Lcom/milad/klidboard/view/d;->E:I

    add-int/2addr v5, v6

    aput v5, v0, v8

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v5, v0, v7

    iget v6, p0, Lcom/milad/klidboard/view/d;->F:I

    add-int/2addr v5, v6

    aput v5, v0, v7

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v5

    iget v0, v2, Landroid/inputmethodservice/Keyboard$Key;->popupResId:I

    if-eqz v0, :cond_b

    sget-object v0, Lcom/milad/klidboard/view/d;->b:[I

    :goto_4
    invoke-virtual {v5, v0}, Landroid/graphics/drawable/Drawable;->setState([I)Z

    iget v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget-object v5, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v5, v5, v8

    add-int/2addr v0, v5

    iput v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v0, p0, Lcom/milad/klidboard/view/d;->P:I

    iget-object v5, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v5, v5, v7

    add-int/2addr v0, v5

    iput v0, p0, Lcom/milad/klidboard/view/d;->P:I

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/d;->getLocationOnScreen([I)V

    iget v0, p0, Lcom/milad/klidboard/view/d;->P:I

    iget-object v5, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v5, v5, v7

    add-int/2addr v0, v5

    if-gez v0, :cond_3

    iget v0, v2, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v5, v2, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v0, v5

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v5

    div-int/lit8 v5, v5, 0x2

    if-gt v0, v5, :cond_c

    iget v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v2, v2, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v6, v2

    mul-double/2addr v6, v10

    double-to-int v2, v6

    add-int/2addr v0, v2

    iput v0, p0, Lcom/milad/klidboard/view/d;->O:I

    :goto_5
    iget v0, p0, Lcom/milad/klidboard/view/d;->P:I

    add-int/2addr v0, v4

    iput v0, p0, Lcom/milad/klidboard/view/d;->P:I

    :cond_3
    iget v0, p0, Lcom/milad/klidboard/view/d;->P:I

    if-gez v0, :cond_4

    iput v8, p0, Lcom/milad/klidboard/view/d;->P:I

    :cond_4
    invoke-virtual {v1}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_d

    iget v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v2, p0, Lcom/milad/klidboard/view/d;->P:I

    invoke-virtual {v1, v0, v2, v3, v4}, Landroid/widget/PopupWindow;->update(IIII)V

    :goto_6
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0, v8}, Landroid/widget/TextView;->setVisibility(I)V

    goto/16 :goto_0

    :cond_5
    iget-object v0, v2, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    goto/16 :goto_1

    :cond_6
    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v3, v4, v4, v4, v4}, Landroid/widget/TextView;->setCompoundDrawables(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-direct {p0, v2}, Lcom/milad/klidboard/view/d;->b(Landroid/inputmethodservice/Keyboard$Key;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v3, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v3, v2, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-le v3, v7, :cond_8

    iget-object v3, v2, Landroid/inputmethodservice/Keyboard$Key;->codes:[I

    array-length v3, v3

    if-ge v3, v6, :cond_8

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    iget v4, p0, Lcom/milad/klidboard/view/d;->f:I

    int-to-float v4, v4

    invoke-virtual {v3, v8, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-object v3, v2, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    invoke-interface {v3, v8}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    const/16 v4, 0x600

    if-ge v3, v4, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    sget-object v3, Landroid/graphics/Typeface;->DEFAULT_BOLD:Landroid/graphics/Typeface;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    goto/16 :goto_2

    :cond_7
    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    goto/16 :goto_2

    :cond_8
    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    iget v4, p0, Lcom/milad/klidboard/view/d;->v:I

    int-to-float v4, v4

    invoke-virtual {v3, v8, v4}, Landroid/widget/TextView;->setTextSize(IF)V

    iget-object v3, v2, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    invoke-interface {v3, v8}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v3

    const/16 v4, 0x600

    if-ge v3, v4, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    sget-object v3, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    goto/16 :goto_2

    :cond_9
    iget-object v3, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    goto/16 :goto_2

    :cond_a
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getMeasuredWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    rsub-int v0, v0, 0xa0

    iput v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->k:Landroid/widget/TextView;

    invoke-virtual {v0}, Landroid/widget/TextView;->getMeasuredHeight()I

    move-result v0

    neg-int v0, v0

    iput v0, p0, Lcom/milad/klidboard/view/d;->P:I

    goto/16 :goto_3

    :cond_b
    sget-object v0, Lcom/milad/klidboard/view/d;->EMPTY_STATE_SET:[I

    goto/16 :goto_4

    :cond_c
    iget v0, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v2, v2, Landroid/inputmethodservice/Keyboard$Key;->width:I

    int-to-double v6, v2

    mul-double/2addr v6, v10

    double-to-int v2, v6

    sub-int/2addr v0, v2

    iput v0, p0, Lcom/milad/klidboard/view/d;->O:I

    goto/16 :goto_5

    :cond_d
    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setWidth(I)V

    invoke-virtual {v1, v4}, Landroid/widget/PopupWindow;->setHeight(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->D:Landroid/view/View;

    iget v2, p0, Lcom/milad/klidboard/view/d;->O:I

    iget v3, p0, Lcom/milad/klidboard/view/d;->P:I

    invoke-static {v1, v0, v8, v2, v3}, Lcom/milad/klidboard/modern/Lang;->popAt(Landroid/widget/PopupWindow;Landroid/view/View;III)V

    goto/16 :goto_6
.end method

.method private c()Z
    .locals 4

    const/4 v0, 0x0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    new-instance v2, Lcom/milad/klidboard/i;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    const-string v3, "LongPressCon"

    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    const/4 v3, -0x2

    if-eq v1, v3, :cond_0

    const v3, 0x7f080010

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v1, v3, :cond_0

    const v3, 0x7f080009

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v1, v3, :cond_0

    const v3, 0x7f08003f

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v1, v3, :cond_0

    const v3, 0x7f080049

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v1, v3, :cond_0

    const v3, 0x7f080086

    invoke-virtual {v2, v3}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-ne v1, v2, :cond_1

    :cond_0
    const/4 v0, 0x1

    :cond_1
    return v0
.end method

.method static synthetic c(Lcom/milad/klidboard/view/d;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->as:Z

    return v0
.end method

.method static synthetic d(Lcom/milad/klidboard/view/d;)Lcom/milad/klidboard/view/i;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->at:Lcom/milad/klidboard/view/i;

    return-object v0
.end method

.method private d()Z
    .locals 6

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    iget v1, p0, Lcom/milad/klidboard/view/d;->an:I

    aget-object v0, v0, v1

    iget v1, p0, Lcom/milad/klidboard/view/d;->af:I

    iget v2, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v3, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget-wide v4, p0, Lcom/milad/klidboard/view/d;->aE:J

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/view/d;->a(IIIJ)V

    const/4 v0, 0x1

    return v0
.end method

.method static synthetic e(Lcom/milad/klidboard/view/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/d;->au:I

    return v0
.end method

.method static synthetic f(Lcom/milad/klidboard/view/d;)Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->av:Z

    return v0
.end method

.method static synthetic g(Lcom/milad/klidboard/view/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/d;->ag:I

    return v0
.end method

.method static synthetic h(Lcom/milad/klidboard/view/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/d;->S:I

    return v0
.end method

.method static synthetic i(Lcom/milad/klidboard/view/d;)I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/view/d;->T:I

    return v0
.end method

.method static synthetic j(Lcom/milad/klidboard/view/d;)Lcom/milad/klidboard/view/h;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    return-object v0
.end method

.method static synthetic k(Lcom/milad/klidboard/view/d;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    return-void
.end method

.method private p()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x3

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->p:Landroid/os/Handler;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeMessages(I)V

    :cond_0
    return-void
.end method

.method private q()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/view/d;->C:Z

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    :cond_0
    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method private r()V
    .locals 3

    const/4 v2, 0x0

    const/4 v0, -0x1

    iput v0, p0, Lcom/milad/klidboard/view/d;->aC:I

    iput v2, p0, Lcom/milad/klidboard/view/d;->aD:I

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lcom/milad/klidboard/view/d;->aE:J

    iput-boolean v2, p0, Lcom/milad/klidboard/view/d;->aF:Z

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 7

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    if-nez v0, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    if-ltz p1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    array-length v0, v0

    if-ge p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    aget-object v0, v0, p1

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aq:Landroid/inputmethodservice/Keyboard$Key;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aI:Landroid/graphics/Rect;

    iget v2, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v3, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v2, v3

    iget v3, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v4, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v3, v4

    iget v4, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v5, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v4, v5

    iget v5, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v4, v5

    iget v5, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v6, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v5, v6

    iget v6, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v5, v6

    invoke-virtual {v1, v2, v3, v4, v5}, Landroid/graphics/Rect;->union(IIII)V

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->b()V

    iget v1, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v2, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v1, v2

    iget v2, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v3, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v2, v3

    iget v3, v0, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v4, v0, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v3, v4

    iget v4, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v3, v4

    iget v4, v0, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v0, v0, Landroid/inputmethodservice/Keyboard$Key;->height:I

    add-int/2addr v0, v4

    iget v4, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v0, v4

    invoke-virtual {p0, v1, v2, v3, v0}, Lcom/milad/klidboard/view/d;->invalidate(IIII)V

    goto :goto_0
.end method

.method public a(II)V
    .locals 1

    iput p1, p0, Lcom/milad/klidboard/view/d;->E:I

    iput p2, p0, Lcom/milad/klidboard/view/d;->F:I

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    :cond_0
    return-void
.end method

.method protected a(Landroid/inputmethodservice/Keyboard$Key;)Z
    .locals 10

    const v4, 0x1020026

    const/high16 v9, -0x80000000

    const/4 v7, 0x1

    const/4 v6, 0x0

    iget v2, p1, Landroid/inputmethodservice/Keyboard$Key;->popupResId:I

    if-eqz v2, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->G:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/View;

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    if-nez v0, :cond_8

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "layout_inflater"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/LayoutInflater;

    iget v1, p0, Lcom/milad/klidboard/view/d;->ao:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/view/PopupKeyView;

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    const v1, 0x1020027

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageButton;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aV:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v7, :cond_5

    const v1, 0x7f0200bf

    :goto_0
    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setImageResource(I)V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aV:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v7, :cond_6

    const v1, 0x7f09000a

    :goto_1
    invoke-virtual {v3, v1}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageButton;->setBackgroundColor(I)V

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroid/widget/ImageButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    new-instance v1, Lcom/milad/klidboard/view/g;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/view/g;-><init>(Lcom/milad/klidboard/view/d;)V

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/PopupKeyView;->setOnKeyboardActionListener(Lcom/milad/klidboard/view/h;)V

    iget-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->popupCharacters:Ljava/lang/CharSequence;

    if-eqz v0, :cond_7

    new-instance v0, Landroid/inputmethodservice/Keyboard;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    iget-object v3, p1, Landroid/inputmethodservice/Keyboard$Key;->popupCharacters:Ljava/lang/CharSequence;

    const/4 v4, -0x1

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getPaddingLeft()I

    move-result v5

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getPaddingRight()I

    move-result v8

    add-int/2addr v5, v8

    invoke-direct/range {v0 .. v5}, Landroid/inputmethodservice/Keyboard;-><init>(Landroid/content/Context;ILjava/lang/CharSequence;II)V

    :goto_2
    iget-object v1, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/view/PopupKeyView;->setKeyboard(Landroid/inputmethodservice/Keyboard;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    invoke-virtual {v0, p0}, Lcom/milad/klidboard/view/PopupKeyView;->setPopupParent(Landroid/view/View;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v1

    invoke-static {v1, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v2

    invoke-static {v2, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->measure(II)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->G:Ljava/util/Map;

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->y:[I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/view/d;->getLocationInWindow([I)V

    iget v0, p1, Landroid/inputmethodservice/Keyboard$Key;->x:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v0, v1

    iput v0, p0, Lcom/milad/klidboard/view/d;->al:I

    iget v0, p1, Landroid/inputmethodservice/Keyboard$Key;->y:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v0, v1

    iput v0, p0, Lcom/milad/klidboard/view/d;->am:I

    iget v0, p0, Lcom/milad/klidboard/view/d;->al:I

    iget v1, p1, Landroid/inputmethodservice/Keyboard$Key;->width:I

    add-int/2addr v0, v1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredWidth()I

    move-result v1

    sub-int/2addr v0, v1

    iput v0, p0, Lcom/milad/klidboard/view/d;->al:I

    iget v0, p0, Lcom/milad/klidboard/view/d;->am:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    sub-int/2addr v0, v1

    iput v0, p0, Lcom/milad/klidboard/view/d;->am:I

    iget v0, p0, Lcom/milad/klidboard/view/d;->al:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    move-result v1

    add-int/2addr v0, v1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v1, v1, v6

    add-int v2, v0, v1

    iget v0, p0, Lcom/milad/klidboard/view/d;->am:I

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    move-result v1

    add-int/2addr v0, v1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->y:[I

    aget v1, v1, v7

    add-int/2addr v0, v1

    if-gez v0, :cond_1

    move v0, v6

    :cond_1
    iget-object v3, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    if-gez v2, :cond_9

    move v1, v6

    :goto_4
    invoke-virtual {v3, v1, v0}, Lcom/milad/klidboard/view/PopupKeyView;->a(II)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->h()Z

    move-result v3

    invoke-virtual {v1, v3}, Lcom/milad/klidboard/view/PopupKeyView;->a(Z)Z

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setContentView(Landroid/view/View;)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v3}, Landroid/view/View;->getMeasuredWidth()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/widget/PopupWindow;->setWidth(I)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->aW:Landroid/content/SharedPreferences;

    const-string v3, "sbarenable"

    invoke-interface {v1, v3, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    iget v1, v1, Landroid/util/DisplayMetrics;->scaledDensity:F

    const/high16 v3, 0x42380000    # 46.0f

    mul-float/2addr v1, v3

    :goto_5
    float-to-int v1, v1

    iget-object v3, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->c()Z

    move-result v4

    if-eqz v4, :cond_b

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v4

    add-int/2addr v1, v4

    :goto_6
    invoke-virtual {v3, v1}, Landroid/widget/PopupWindow;->setHeight(I)V

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->c()Z

    move-result v3

    if-eqz v3, :cond_2

    move v2, v6

    :cond_2
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->c()Z

    move-result v3

    if-eqz v3, :cond_3

    move v0, v6

    :cond_3
    invoke-static {v1, p0, v6, v2, v0}, Lcom/milad/klidboard/modern/Lang;->popAt(Landroid/widget/PopupWindow;Landroid/view/View;III)V

    iput-boolean v7, p0, Lcom/milad/klidboard/view/d;->C:Z

    iput-boolean v6, p0, Lcom/milad/klidboard/view/d;->aT:Z

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    move v6, v7

    :cond_4
    return v6

    :cond_5
    const v1, 0x7f0200c0

    goto/16 :goto_0

    :cond_6
    const v1, 0x7f090010

    goto/16 :goto_1

    :cond_7
    new-instance v0, Landroid/inputmethodservice/Keyboard;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1, v2}, Landroid/inputmethodservice/Keyboard;-><init>(Landroid/content/Context;I)V

    goto/16 :goto_2

    :cond_8
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v0, v4}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/view/PopupKeyView;

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->B:Lcom/milad/klidboard/view/PopupKeyView;

    goto/16 :goto_3

    :cond_9
    move v1, v2

    goto/16 :goto_4

    :cond_a
    const/4 v1, 0x0

    goto :goto_5

    :cond_b
    iget-object v1, p0, Lcom/milad/klidboard/view/d;->A:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getMeasuredHeight()I

    move-result v1

    goto :goto_6
.end method

.method public a(Z)Z
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v0, p1}, Landroid/inputmethodservice/Keyboard;->setShifted(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public e()V
    .locals 0

    # 3.6.0: every path to the old toolbox lands on the new tools menu.
    invoke-static {p0}, Lcom/milad/klidboard/modern/ToolsPanel;->open(Landroid/view/View;)V

    return-void
.end method

.method public f()Z
    .locals 3

    const/4 v1, 0x1

    const/4 v0, 0x0

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->u:Landroid/widget/PopupWindow;

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->u:Landroid/widget/PopupWindow;

    invoke-virtual {v2}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->u:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    move v0, v1

    :cond_0
    iget-object v2, p0, Lcom/milad/klidboard/view/d;->aZ:Landroid/widget/PopupWindow;

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/milad/klidboard/view/d;->aZ:Landroid/widget/PopupWindow;

    invoke-virtual {v2}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aZ:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    move v0, v1

    :cond_1
    return v0
.end method

.method public g()V
    .locals 0

    # 3.6.1: long-press on Enter opens the modern saved-texts panel inside the keyboard frame
    # (modern/SavedPanel) instead of the original white popup (overlaypop_saved_text / SavedTextView).
    invoke-static {p0}, Lcom/milad/klidboard/modern/SavedPanel;->open(Landroid/view/View;)V

    return-void
.end method

.method public getKeyboard()Landroid/inputmethodservice/Keyboard;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    return-object v0
.end method

.method protected getOnKeyboardActionListener()Lcom/milad/klidboard/view/h;
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    return-object v0
.end method

.method public h()Z
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->isShifted()Z

    move-result v0

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public i()V
    .locals 4

    const/4 v3, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aI:Landroid/graphics/Rect;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->getHeight()I

    move-result v2

    invoke-virtual {v0, v3, v3, v1, v2}, Landroid/graphics/Rect;->union(IIII)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/milad/klidboard/view/d;->aH:Z

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->invalidate()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method protected j()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v0}, Lcom/milad/klidboard/view/h;->k()V

    return-void
.end method

.method protected k()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v0}, Lcom/milad/klidboard/view/h;->l()V

    return-void
.end method

.method protected l()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v0}, Lcom/milad/klidboard/view/h;->n()V

    return-void
.end method

.method protected m()V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    invoke-interface {v0}, Lcom/milad/klidboard/view/h;->m()V

    return-void
.end method

.method public n()V
    .locals 2

    const/4 v1, 0x0

    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->t:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/widget/PopupWindow;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    :goto_0
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->p()V

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->f()Z

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    iput-object v1, p0, Lcom/milad/klidboard/view/d;->aL:Landroid/graphics/Canvas;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->G:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method public o()Z
    .locals 2

    const/4 v0, 0x1

    iget-object v1, p0, Lcom/milad/klidboard/view/d;->z:Landroid/widget/PopupWindow;

    invoke-virtual {v1}, Landroid/widget/PopupWindow;->isShowing()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    :cond_0
    :goto_0
    return v0

    :cond_1
    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->f()Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    goto :goto_0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->q()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->f()Z

    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 0

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->n()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 3

    const/4 v2, 0x0

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->aH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/view/d;->aK:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->b()V

    :cond_1
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    return-void
.end method

.method public onMeasure(II)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    if-nez v0, :cond_0

    iget v0, p0, Lcom/milad/klidboard/view/d;->o:I

    iget v1, p0, Lcom/milad/klidboard/view/d;->n:I

    add-int/2addr v0, v1

    iget v1, p0, Lcom/milad/klidboard/view/d;->l:I

    iget v2, p0, Lcom/milad/klidboard/view/d;->m:I

    add-int/2addr v1, v2

    invoke-virtual {p0, v0, v1}, Lcom/milad/klidboard/view/d;->setMeasuredDimension(II)V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getMinWidth()I

    move-result v0

    iget v1, p0, Lcom/milad/klidboard/view/d;->o:I

    add-int/2addr v0, v1

    iget v1, p0, Lcom/milad/klidboard/view/d;->n:I

    add-int/2addr v0, v1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v1

    add-int/lit8 v2, v0, 0xa

    if-ge v1, v2, :cond_1

    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    :cond_1
    iget-object v1, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v1}, Landroid/inputmethodservice/Keyboard;->getHeight()I

    move-result v1

    iget v2, p0, Lcom/milad/klidboard/view/d;->l:I

    add-int/2addr v1, v2

    iget v2, p0, Lcom/milad/klidboard/view/d;->m:I

    add-int/2addr v1, v2

    invoke-virtual {p0, v0, v1}, Lcom/milad/klidboard/view/d;->setMeasuredDimension(II)V

    goto :goto_0
.end method

.method public onSizeChanged(IIII)V
    .locals 1

    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->aJ:Landroid/graphics/Bitmap;

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 11

    const/4 v4, 0x0

    const/4 v8, 0x1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v9

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    move-result v10

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    iget v2, p0, Lcom/milad/klidboard/view/d;->aw:I

    if-eq v9, v2, :cond_2

    if-ne v9, v8, :cond_1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v6

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v7

    move-wide v2, v0

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v1

    invoke-direct {p0, v1, v4}, Lcom/milad/klidboard/view/d;->a(Landroid/view/MotionEvent;Z)Z

    move-result v0

    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    if-ne v10, v8, :cond_0

    invoke-direct {p0, p1, v8}, Lcom/milad/klidboard/view/d;->a(Landroid/view/MotionEvent;Z)Z

    move-result v0

    :cond_0
    :goto_0
    iput v9, p0, Lcom/milad/klidboard/view/d;->aw:I

    return v0

    :cond_1
    iget v5, p0, Lcom/milad/klidboard/view/d;->ax:F

    iget v6, p0, Lcom/milad/klidboard/view/d;->ay:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getMetaState()I

    move-result v7

    move-wide v2, v0

    move v4, v8

    invoke-static/range {v0 .. v7}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v1

    invoke-direct {p0, v1, v8}, Lcom/milad/klidboard/view/d;->a(Landroid/view/MotionEvent;Z)Z

    move-result v0

    invoke-virtual {v1}, Landroid/view/MotionEvent;->recycle()V

    goto :goto_0

    :cond_2
    if-ne v9, v8, :cond_3

    invoke-direct {p0, p1, v4}, Lcom/milad/klidboard/view/d;->a(Landroid/view/MotionEvent;Z)Z

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->ax:F

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    iput v1, p0, Lcom/milad/klidboard/view/d;->ay:F

    goto :goto_0

    :cond_3
    move v0, v8

    goto :goto_0
.end method

.method public setKBM(Lcom/milad/klidboard/KlidBoardMain;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/d;->q:Lcom/milad/klidboard/KlidBoardMain;

    return-void
.end method

.method public setKeyboard(Landroid/inputmethodservice/Keyboard;)V
    .locals 3

    const/4 v2, 0x1

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    if-eqz v0, :cond_0

    const/4 v0, -0x1

    invoke-direct {p0, v0}, Lcom/milad/klidboard/view/d;->b(I)V

    :cond_0
    invoke-direct {p0}, Lcom/milad/klidboard/view/d;->p()V

    iput-object p1, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->c:Landroid/inputmethodservice/Keyboard;

    invoke-virtual {v0}, Landroid/inputmethodservice/Keyboard;->getKeys()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    new-array v1, v1, [Landroid/inputmethodservice/Keyboard$Key;

    invoke-interface {v0, v1}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/inputmethodservice/Keyboard$Key;

    iput-object v0, p0, Lcom/milad/klidboard/view/d;->H:[Landroid/inputmethodservice/Keyboard$Key;

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->requestLayout()V

    iput-boolean v2, p0, Lcom/milad/klidboard/view/d;->aK:Z

    invoke-virtual {p0}, Lcom/milad/klidboard/view/d;->i()V

    invoke-direct {p0, p1}, Lcom/milad/klidboard/view/d;->a(Landroid/inputmethodservice/Keyboard;)V

    iget-object v0, p0, Lcom/milad/klidboard/view/d;->G:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    iput-boolean v2, p0, Lcom/milad/klidboard/view/d;->ap:Z

    return-void
.end method

.method public setOnKeyboardActionListener(Lcom/milad/klidboard/view/h;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/d;->I:Lcom/milad/klidboard/view/h;

    return-void
.end method

.method public setPopupParent(Landroid/view/View;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/d;->D:Landroid/view/View;

    return-void
.end method

.method public setPreviewEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/view/d;->M:Z

    return-void
.end method

.method public setProximityCorrectionEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/milad/klidboard/view/d;->U:Z

    return-void
.end method

.method public setVerticalCorrection(I)V
    .locals 0

    return-void
.end method
