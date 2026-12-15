.class public Lcom/milad/klidboard/KlidBoardMain;
.super Landroid/inputmethodservice/InputMethodService;
.source "KlidBoardMain.java"

# interfaces
.implements Lcom/milad/klidboard/view/h;


# instance fields
.field A:[Ljava/lang/String;

.field B:[I

.field C:Ljava/lang/StringBuilder;

.field D:Z

.field private E:Landroid/os/Vibrator;

.field private F:Lcom/milad/klidboard/j;

.field private G:Lcom/milad/klidboard/j;

.field private H:Lcom/milad/klidboard/j;

.field private I:Lcom/milad/klidboard/j;

.field private J:Lcom/milad/klidboard/j;

.field private K:Lcom/milad/klidboard/j;

.field private L:Lcom/milad/klidboard/j;

.field private M:Lcom/milad/klidboard/j;

.field private N:Lcom/milad/klidboard/j;

.field private O:Lcom/milad/klidboard/j;

.field private P:I

.field private Q:I

.field private R:I

.field private S:I

.field private T:I

.field private U:I

.field private V:I

.field private W:Landroid/media/AudioManager;

.field private X:Lcom/milad/klidboard/i;

.field private Y:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

.field private Z:Z

.field a:[Ljava/lang/String;

.field private aa:Z

.field private ab:Z

.field private ac:Z

.field private ad:Z

.field private ae:Z

.field private af:Z

.field private ag:Z

.field private ah:Z

.field private ai:Z

.field private aj:Landroid/content/BroadcastReceiver;

.field private ak:Landroid/content/BroadcastReceiver;

.field private al:Lcom/milad/klidboard/s;

.field private am:Lcom/milad/klidboard/smartbar/c;

.field private an:Ljava/lang/String;

.field private ao:Ljava/lang/String;

.field private ap:Ljava/util/Timer;

.field private aq:Z

.field private ar:I

.field private as:I

.field private at:I

.field private au:Z

.field private av:Z

.field private aw:Z

.field private ax:Z

.field private ay:Z

.field private az:Z

.field public b:Lcom/milad/klidboard/view/KlidBoardView;

.field c:J

.field d:J

.field e:Lcom/milad/klidboard/j;

.field f:Lcom/milad/klidboard/j;

.field g:Lcom/milad/klidboard/j;

.field h:Lcom/milad/klidboard/j;

.field i:Lcom/milad/klidboard/j;

.field j:Lcom/milad/klidboard/j;

.field k:Lcom/milad/klidboard/j;

.field l:Lcom/milad/klidboard/j;

.field m:I

.field n:Z

.field o:Z

.field p:Z

.field q:[Ljava/lang/String;

.field protected r:Z

.field public s:Lcom/milad/klidboard/e;

.field t:[Ljava/lang/String;

.field u:[Ljava/lang/String;

.field v:[I

.field w:[Ljava/lang/String;

.field x:[Ljava/lang/String;

.field y:[I

.field z:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    return-void
.end method

.method public constructor <init>()V
    .locals 8

    const/4 v7, 0x4

    const/4 v6, 0x3

    const/4 v5, 0x2

    const/4 v4, 0x0

    const/4 v3, 0x1

    invoke-direct {p0}, Landroid/inputmethodservice/InputMethodService;-><init>()V

    new-array v0, v7, [Ljava/lang/String;

    const-string v1, "YW5kcm9pZC5wZXJtaXNzaW9uLldSSVRFX0VYVEVSTkFMX1NUT1JBR0U="

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v4

    const-string v1, "YW5kcm9pZC5wZXJtaXNzaW9uLk1BTkFHRV9ET0NVTUVOVFM="

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v3

    const-string v1, "YW5kcm9pZC5wZXJtaXNzaW9uLklOVEVSTkVU"

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v5

    const-string v1, "YW5kcm9pZC5wZXJtaXNzaW9uLkFDQ0VTU19ORVRXT1JLX1NUQVRF"

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v6

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->a:[Ljava/lang/String;

    iput v3, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    const/16 v0, 0x14

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "theme"

    aput-object v1, v0, v4

    const-string v1, "mshows"

    aput-object v1, v0, v3

    const-string v1, "multitouch"

    aput-object v1, v0, v5

    const-string v1, "mbgcnum"

    aput-object v1, v0, v6

    const-string v1, "mbgcaction"

    aput-object v1, v0, v7

    const/4 v1, 0x5

    const-string v2, "mkeyfont"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "mkeyfontsize"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "order"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "downrow"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "change12"

    aput-object v2, v0, v1

    const/16 v1, 0xa

    const-string v2, "man_size"

    aput-object v2, v0, v1

    const/16 v1, 0xb

    const-string v2, "man_gap"

    aput-object v2, v0, v1

    const/16 v1, 0xc

    const-string v2, "size_p"

    aput-object v2, v0, v1

    const/16 v1, 0xd

    const-string v2, "size_l"

    aput-object v2, v0, v1

    const/16 v1, 0xe

    const-string v2, "size_g"

    aput-object v2, v0, v1

    const/16 v1, 0xf

    const-string v2, "size_hg"

    aput-object v2, v0, v1

    const/16 v1, 0x10

    const-string v2, "hidenumber"

    aput-object v2, v0, v1

    const/16 v1, 0x11

    const-string v2, "bg_change"

    aput-object v2, v0, v1

    const/16 v1, 0x12

    const-string v2, "latinnum"

    aput-object v2, v0, v1

    const/16 v1, 0x13

    const-string v2, "sbarenable"

    aput-object v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->q:[Ljava/lang/String;

    const-string v0, ""

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->an:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    const/16 v0, 0x8

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "\u0635"

    aput-object v1, v0, v4

    const-string v1, "\u0639"

    aput-object v1, v0, v3

    const-string v1, "\u0627"

    aput-object v1, v0, v5

    const-string v1, "\u0637"

    aput-object v1, v0, v6

    const-string v1, "\u0632"

    aput-object v1, v0, v7

    const/4 v1, 0x5

    const-string v2, "\u062f"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "\u06a9"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "\u06af"

    aput-object v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->t:[Ljava/lang/String;

    const/16 v0, 0x8

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "\u0636"

    aput-object v1, v0, v4

    const-string v1, "\u063a"

    aput-object v1, v0, v3

    const-string v1, "\u0622"

    aput-object v1, v0, v5

    const-string v1, "\u0638"

    aput-object v1, v0, v6

    const-string v1, "\u0698"

    aput-object v1, v0, v7

    const/4 v1, 0x5

    const-string v2, "\u0630"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "\u0626"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "\u0621"

    aput-object v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->u:[Ljava/lang/String;

    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->v:[I

    new-array v0, v3, [Ljava/lang/String;

    const-string v1, "\u0627"

    aput-object v1, v0, v4

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->w:[Ljava/lang/String;

    new-array v0, v3, [Ljava/lang/String;

    const-string v1, "\u0622"

    aput-object v1, v0, v4

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->x:[Ljava/lang/String;

    new-array v0, v3, [I

    const/16 v1, 0x627

    aput v1, v0, v4

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->y:[I

    const/4 v0, 0x5

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "\u0635"

    aput-object v1, v0, v4

    const-string v1, "\u0627"

    aput-object v1, v0, v3

    const-string v1, "\u0637"

    aput-object v1, v0, v5

    const-string v1, "\u0632"

    aput-object v1, v0, v6

    const-string v1, "\u062a"

    aput-object v1, v0, v7

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->z:[Ljava/lang/String;

    const/4 v0, 0x5

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "\u0636"

    aput-object v1, v0, v4

    const-string v1, "\u0622"

    aput-object v1, v0, v3

    const-string v1, "\u0638"

    aput-object v1, v0, v5

    const-string v1, "\u0698"

    aput-object v1, v0, v6

    const-string v1, "\u062b"

    aput-object v1, v0, v7

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->A:[Ljava/lang/String;

    const/4 v0, 0x5

    new-array v0, v0, [I

    fill-array-data v0, :array_1

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->B:[I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    return-void

    :array_0
    .array-data 4
        0x635
        0x639
        0x627
        0x637
        0x632
        0x62f
        0x6a9
        0x6af
    .end array-data

    :array_1
    .array-data 4
        0x635
        0x627
        0x637
        0x632
        0x62a
    .end array-data
.end method

.method private a(Landroid/view/inputmethod/EditorInfo;)V
    .locals 4

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v2

    if-eq v0, v2, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->G:Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v2

    if-ne v0, v2, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    if-eqz v0, :cond_3

    iget v0, v0, Landroid/view/inputmethod/EditorInfo;->inputType:I

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget v2, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    invoke-interface {v0, v2}, Landroid/view/inputmethod/InputConnection;->getCursorCapsMode(I)I

    move-result v0

    :goto_0
    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    if-nez v3, :cond_2

    if-nez v0, :cond_2

    :goto_1
    invoke-virtual {v2, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_1
    return-void

    :cond_2
    const/4 v1, 0x1

    goto :goto_1

    :cond_3
    move v0, v1

    goto :goto_0
.end method

.method private a(Landroid/view/inputmethod/InputConnection;)V
    .locals 0

    return-void
.end method

.method static synthetic a(Lcom/milad/klidboard/KlidBoardMain;Landroid/view/inputmethod/EditorInfo;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    return-void
.end method

.method private a(ILandroid/view/KeyEvent;)Z
    .locals 4

    iget-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    invoke-static {v0, v1, p1, p2}, Landroid/text/method/MetaKeyKeyListener;->handleKeyDown(JILandroid/view/KeyEvent;)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    iget-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    invoke-static {v0, v1}, Landroid/text/method/MetaKeyKeyListener;->getMetaState(J)I

    move-result v0

    invoke-virtual {p2, v0}, Landroid/view/KeyEvent;->getUnicodeChar(I)I

    move-result v0

    iget-wide v2, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    invoke-static {v2, v3}, Landroid/text/method/MetaKeyKeyListener;->adjustMetaAfterKeypress(J)J

    move-result-wide v2

    iput-wide v2, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    if-eqz v0, :cond_0

    if-nez v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    const/4 v0, 0x1

    goto :goto_0
.end method

.method private a(I[I[Ljava/lang/String;[Ljava/lang/String;Ljava/util/TimerTask;)Z
    .locals 6

    const/4 v2, 0x1

    const/4 v1, 0x0

    move v0, v1

    :goto_0
    array-length v3, p2

    if-lt v0, v3, :cond_0

    :goto_1
    return v1

    :cond_0
    aget v3, p2, v0

    if-ne p1, v3, :cond_4

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    aget-object v4, p3, v0

    if-ne v3, v4, :cond_2

    aget-object v3, p4, v0

    iput-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    aget-object v0, p4, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->setComposingText(Ljava/lang/CharSequence;I)Z

    :cond_1
    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->m:I

    int-to-long v4, v1

    invoke-virtual {v0, p5, v4, v5}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    move v1, v2

    goto :goto_1

    :cond_2
    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    aget-object v4, p4, v0

    if-ne v3, v4, :cond_3

    aget-object v3, p3, v0

    iput-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    aget-object v0, p3, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->setComposingText(Ljava/lang/CharSequence;I)Z

    goto :goto_2

    :cond_3
    invoke-virtual {p5}, Ljava/util/TimerTask;->run()V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    invoke-virtual {v1}, Ljava/util/Timer;->cancel()V

    new-instance v1, Ljava/util/Timer;

    invoke-direct {v1}, Ljava/util/Timer;-><init>()V

    iput-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    aget-object v1, p3, v0

    iput-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    aget-object v0, p3, v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->setComposingText(Ljava/lang/CharSequence;I)Z

    goto :goto_2

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_0
.end method

.method private b(I[I)V
    .locals 9

    const/16 v8, 0x20

    const/4 v7, 0x5

    const/4 v6, 0x1

    new-instance v5, Lcom/milad/klidboard/o;

    invoke-direct {v5, p0}, Lcom/milad/klidboard/o;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    const/4 v0, 0x0

    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->aa:Z

    if-eqz v1, :cond_0

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    if-ne v1, v6, :cond_4

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->v:[I

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->t:[Ljava/lang/String;

    iget-object v4, p0, Lcom/milad/klidboard/KlidBoardMain;->u:[Ljava/lang/String;

    move-object v0, p0

    move v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I[Ljava/lang/String;[Ljava/lang/String;Ljava/util/TimerTask;)Z

    move-result v0

    :cond_0
    :goto_0
    if-nez v0, :cond_3

    invoke-virtual {v5}, Ljava/util/TimerTask;->run()V

    invoke-virtual {p0, p1}, Lcom/milad/klidboard/KlidBoardMain;->b(I)Z

    move-result v0

    if-eqz v0, :cond_7

    if-ne p1, v8, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->p()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ac:Z

    if-eqz v0, :cond_1

    const-string v0, "123abc"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    :cond_1
    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_2

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    if-eq v0, v7, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_2
    invoke-direct {p0, p1}, Lcom/milad/klidboard/KlidBoardMain;->f(I)V

    :cond_3
    :goto_1
    return-void

    :cond_4
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x2

    if-eq v1, v2, :cond_5

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_6

    :cond_5
    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->y:[I

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->w:[Ljava/lang/String;

    iget-object v4, p0, Lcom/milad/klidboard/KlidBoardMain;->x:[Ljava/lang/String;

    move-object v0, p0

    move v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I[Ljava/lang/String;[Ljava/lang/String;Ljava/util/TimerTask;)Z

    move-result v0

    goto :goto_0

    :cond_6
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->B:[I

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->z:[Ljava/lang/String;

    iget-object v4, p0, Lcom/milad/klidboard/KlidBoardMain;->A:[Ljava/lang/String;

    move-object v0, p0

    move v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I[Ljava/lang/String;[Ljava/lang/String;Ljava/util/TimerTask;)Z

    move-result v0

    goto :goto_0

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v1, 0x7f080012

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne p1, v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->d()Z

    move-result v0

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v0, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_8

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    if-eq v0, v7, :cond_8

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v6}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_8
    invoke-direct {p0, v8}, Lcom/milad/klidboard/KlidBoardMain;->f(I)V

    goto :goto_1

    :cond_9
    invoke-direct {p0, p1, p2}, Lcom/milad/klidboard/KlidBoardMain;->c(I[I)V

    goto :goto_1
.end method

.method private c(I[I)V
    .locals 3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->isInputViewShown()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Ljava/lang/Character;->toUpperCase(I)I

    move-result p1

    :cond_0
    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ai:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    int-to-char v1, p1

    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/milad/klidboard/modern/FancyText;->map(Landroid/inputmethodservice/InputMethodService;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->commitText(Ljava/lang/CharSequence;I)Z

    :cond_2
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    goto :goto_0
.end method

.method private f(I)V
    .locals 3

    const/4 v2, 0x1

    packed-switch p1, :pswitch_data_0

    const/16 v0, 0x30

    if-lt p1, v0, :cond_1

    const/16 v0, 0x39

    if-gt p1, v0, :cond_1

    add-int/lit8 v0, p1, -0x30

    add-int/lit8 v0, v0, 0x7

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    :cond_0
    :goto_0
    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    int-to-char v0, p1

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->sendKeyChar(C)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    int-to-char v1, p1

    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/milad/klidboard/modern/FancyText;->map(Landroid/inputmethodservice/InputMethodService;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->commitText(Ljava/lang/CharSequence;I)Z

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method

.method private g(I)Z
    .locals 12

    const/4 v11, 0x4

    const/4 v10, 0x3

    const/4 v9, 0x2

    const/4 v4, 0x1

    const/4 v2, 0x0

    new-instance v5, Lcom/milad/klidboard/p;

    invoke-direct {v5, p0}, Lcom/milad/klidboard/p;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    const/16 v0, 0x9

    new-array v0, v0, [[Ljava/lang/String;

    new-array v1, v11, [Ljava/lang/String;

    const-string v3, "."

    aput-object v3, v1, v2

    const-string v3, "\u060c"

    aput-object v3, v1, v4

    const-string v3, "\u061f"

    aput-object v3, v1, v9

    const-string v3, "!"

    aput-object v3, v1, v10

    aput-object v1, v0, v2

    new-array v1, v11, [Ljava/lang/String;

    const-string v3, "\u0628"

    aput-object v3, v1, v2

    const-string v3, "\u067e"

    aput-object v3, v1, v4

    const-string v3, "\u062a"

    aput-object v3, v1, v9

    const-string v3, "\u062b"

    aput-object v3, v1, v10

    aput-object v1, v0, v4

    const/4 v1, 0x7

    new-array v1, v1, [Ljava/lang/String;

    const-string v3, "\u0627"

    aput-object v3, v1, v2

    const-string v3, "\u0622"

    aput-object v3, v1, v4

    const-string v3, "\u0623"

    aput-object v3, v1, v9

    const-string v3, "\u0625"

    aput-object v3, v1, v10

    const-string v3, "\u0624"

    aput-object v3, v1, v11

    const/4 v3, 0x5

    const-string v6, "\u064a"

    aput-object v6, v1, v3

    const/4 v3, 0x6

    const-string v6, "\u0621"

    aput-object v6, v1, v3

    aput-object v1, v0, v9

    new-array v1, v11, [Ljava/lang/String;

    const-string v3, "\u0633"

    aput-object v3, v1, v2

    const-string v3, "\u0634"

    aput-object v3, v1, v4

    const-string v3, "\u0635"

    aput-object v3, v1, v9

    const-string v3, "\u0636"

    aput-object v3, v1, v10

    aput-object v1, v0, v10

    const/4 v1, 0x5

    new-array v1, v1, [Ljava/lang/String;

    const-string v3, "\u062f"

    aput-object v3, v1, v2

    const-string v3, "\u0630"

    aput-object v3, v1, v4

    const-string v3, "\u0631"

    aput-object v3, v1, v9

    const-string v3, "\u0632"

    aput-object v3, v1, v10

    const-string v3, "\u0698"

    aput-object v3, v1, v11

    aput-object v1, v0, v11

    const/4 v1, 0x5

    new-array v3, v11, [Ljava/lang/String;

    const-string v6, "\u062c"

    aput-object v6, v3, v2

    const-string v6, "\u0686"

    aput-object v6, v3, v4

    const-string v6, "\u062d"

    aput-object v6, v3, v9

    const-string v6, "\u062e"

    aput-object v6, v3, v10

    aput-object v3, v0, v1

    const/4 v1, 0x6

    new-array v3, v11, [Ljava/lang/String;

    const-string v6, "\u0646"

    aput-object v6, v3, v2

    const-string v6, "\u0648"

    aput-object v6, v3, v4

    const-string v6, "\u0647"

    aput-object v6, v3, v9

    const-string v6, "\u06cc"

    aput-object v6, v3, v10

    aput-object v3, v0, v1

    const/4 v1, 0x7

    const/4 v3, 0x6

    new-array v3, v3, [Ljava/lang/String;

    const-string v6, "\u0641"

    aput-object v6, v3, v2

    const-string v6, "\u0642"

    aput-object v6, v3, v4

    const-string v6, "\u06a9"

    aput-object v6, v3, v9

    const-string v6, "\u06af"

    aput-object v6, v3, v10

    const-string v6, "\u0644"

    aput-object v6, v3, v11

    const/4 v6, 0x5

    const-string v7, "\u0645"

    aput-object v7, v3, v6

    aput-object v3, v0, v1

    const/16 v1, 0x8

    new-array v3, v11, [Ljava/lang/String;

    const-string v6, "\u0637"

    aput-object v6, v3, v2

    const-string v6, "\u0638"

    aput-object v6, v3, v4

    const-string v6, "\u0639"

    aput-object v6, v3, v9

    const-string v6, "\u063a"

    aput-object v6, v3, v10

    aput-object v3, v0, v1

    const/16 v1, 0x9

    new-array v3, v1, [I

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v6, 0x7f08007d

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, v3, v2

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v6, 0x7f08007e

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, v3, v4

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v6, 0x7f08007f

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, v3, v9

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v6, 0x7f080080

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, v3, v10

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v6, 0x7f080081

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, v3, v11

    const/4 v1, 0x5

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v7, 0x7f080082

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    aput v6, v3, v1

    const/4 v1, 0x6

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v7, 0x7f080083

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    aput v6, v3, v1

    const/4 v1, 0x7

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v7, 0x7f080084

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    aput v6, v3, v1

    const/16 v1, 0x8

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v7, 0x7f080085

    invoke-virtual {v6, v7}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    aput v6, v3, v1

    const/16 v1, 0x9

    new-array v1, v1, [[Ljava/lang/String;

    new-array v6, v11, [Ljava/lang/String;

    const-string v7, "."

    aput-object v7, v6, v2

    const-string v7, ","

    aput-object v7, v6, v4

    const-string v7, "?"

    aput-object v7, v6, v9

    const-string v7, "!"

    aput-object v7, v6, v10

    aput-object v6, v1, v2

    new-array v6, v10, [Ljava/lang/String;

    const-string v7, "a"

    aput-object v7, v6, v2

    const-string v7, "b"

    aput-object v7, v6, v4

    const-string v7, "c"

    aput-object v7, v6, v9

    aput-object v6, v1, v4

    new-array v6, v10, [Ljava/lang/String;

    const-string v7, "d"

    aput-object v7, v6, v2

    const-string v7, "e"

    aput-object v7, v6, v4

    const-string v7, "f"

    aput-object v7, v6, v9

    aput-object v6, v1, v9

    new-array v6, v10, [Ljava/lang/String;

    const-string v7, "g"

    aput-object v7, v6, v2

    const-string v7, "h"

    aput-object v7, v6, v4

    const-string v7, "i"

    aput-object v7, v6, v9

    aput-object v6, v1, v10

    new-array v6, v10, [Ljava/lang/String;

    const-string v7, "j"

    aput-object v7, v6, v2

    const-string v7, "k"

    aput-object v7, v6, v4

    const-string v7, "l"

    aput-object v7, v6, v9

    aput-object v6, v1, v11

    const/4 v6, 0x5

    new-array v7, v10, [Ljava/lang/String;

    const-string v8, "m"

    aput-object v8, v7, v2

    const-string v8, "n"

    aput-object v8, v7, v4

    const-string v8, "o"

    aput-object v8, v7, v9

    aput-object v7, v1, v6

    const/4 v6, 0x6

    new-array v7, v11, [Ljava/lang/String;

    const-string v8, "p"

    aput-object v8, v7, v2

    const-string v8, "q"

    aput-object v8, v7, v4

    const-string v8, "r"

    aput-object v8, v7, v9

    const-string v8, "s"

    aput-object v8, v7, v10

    aput-object v7, v1, v6

    const/4 v6, 0x7

    new-array v7, v10, [Ljava/lang/String;

    const-string v8, "t"

    aput-object v8, v7, v2

    const-string v8, "u"

    aput-object v8, v7, v4

    const-string v8, "v"

    aput-object v8, v7, v9

    aput-object v7, v1, v6

    const/16 v6, 0x8

    new-array v7, v11, [Ljava/lang/String;

    const-string v8, "w"

    aput-object v8, v7, v2

    const-string v8, "x"

    aput-object v8, v7, v4

    const-string v8, "y"

    aput-object v8, v7, v9

    const-string v8, "z"

    aput-object v8, v7, v10

    aput-object v7, v1, v6

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v6}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v6

    iget-object v7, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    if-ne v6, v7, :cond_0

    :goto_0
    move v1, v2

    :goto_1
    array-length v6, v3

    if-lt v1, v6, :cond_1

    :goto_2
    return v2

    :cond_0
    move-object v0, v1

    goto :goto_0

    :cond_1
    aget v6, v3, v1

    if-ne p1, v6, :cond_a

    move v3, v2

    :goto_3
    aget-object v6, v0, v1

    array-length v6, v6

    if-lt v3, v6, :cond_5

    move v3, v2

    :goto_4
    if-nez v3, :cond_4

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v3}, Lcom/milad/klidboard/view/KlidBoardView;->h()Z

    move-result v3

    if-eqz v3, :cond_2

    iput p1, p0, Lcom/milad/klidboard/KlidBoardMain;->at:I

    :cond_2
    invoke-virtual {v5}, Ljava/util/TimerTask;->run()V

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    invoke-virtual {v3}, Ljava/util/Timer;->cancel()V

    new-instance v3, Ljava/util/Timer;

    invoke-direct {v3}, Ljava/util/Timer;-><init>()V

    iput-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    aget-object v3, v0, v1

    aget-object v3, v3, v2

    iput-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v6}, Lcom/milad/klidboard/view/KlidBoardView;->h()Z

    move-result v6

    if-eqz v6, :cond_9

    aget-object v0, v0, v1

    aget-object v0, v0, v2

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    :goto_5
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-interface {v0, v1, v4}, Landroid/view/inputmethod/InputConnection;->setComposingText(Ljava/lang/CharSequence;I)Z

    :cond_3
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    invoke-virtual {v0}, Ljava/util/Timer;->cancel()V

    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ap:Ljava/util/Timer;

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->m:I

    int-to-long v2, v1

    invoke-virtual {v0, v5, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

    move v2, v4

    goto :goto_2

    :cond_5
    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    aget-object v7, v0, v1

    aget-object v7, v7, v3

    if-ne v6, v7, :cond_8

    add-int/lit8 v3, v3, 0x1

    aget-object v6, v0, v1

    array-length v6, v6

    if-ne v3, v6, :cond_6

    move v3, v2

    :cond_6
    aget-object v6, v0, v1

    aget-object v6, v6, v3

    iput-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->setLength(I)V

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    iget v7, p0, Lcom/milad/klidboard/KlidBoardMain;->at:I

    if-ne v7, p1, :cond_7

    aget-object v7, v0, v1

    aget-object v3, v7, v3

    invoke-virtual {v3}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v3

    :goto_6
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v3

    if-eqz v3, :cond_b

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v3

    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    invoke-interface {v3, v6, v4}, Landroid/view/inputmethod/InputConnection;->setComposingText(Ljava/lang/CharSequence;I)Z

    move v3, v4

    goto/16 :goto_4

    :cond_7
    aget-object v7, v0, v1

    aget-object v3, v7, v3

    goto :goto_6

    :cond_8
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_3

    :cond_9
    aget-object v0, v0, v1

    aget-object v0, v0, v2

    goto :goto_5

    :cond_a
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_1

    :cond_b
    move v3, v4

    goto/16 :goto_4
.end method

.method private s()V
    .locals 2

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    new-instance v1, Lcom/milad/klidboard/m;

    invoke-direct {v1, p0}, Lcom/milad/klidboard/m;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->Y:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->Y:Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->registerOnSharedPreferenceChangeListener(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    return-void
.end method

.method private t()V
    .locals 5

    const v4, 0x7f050022

    const v0, 0x7f050011

    const/4 v3, 0x5

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->o()V

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    :cond_0
    :goto_0
    new-instance v1, Lcom/milad/klidboard/j;

    invoke-direct {v1, p0, v0}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    if-ne v0, v3, :cond_6

    new-instance v0, Lcom/milad/klidboard/j;

    invoke-direct {v0, p0, v4}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    invoke-direct {v0, p0, v4}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->G:Lcom/milad/klidboard/j;

    :goto_1
    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001a

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001b

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001c

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->f:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001d

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->g:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001e

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->h:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05001f

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->i:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050020

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->j:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050021

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->H:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050014

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->I:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050015

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->J:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050016

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->K:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050013

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->L:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050017

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->M:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050018

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->N:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f050019

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->O:Lcom/milad/klidboard/j;

    return-void

    :cond_1
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_2

    const v0, 0x7f05000e

    goto/16 :goto_0

    :cond_2
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_3

    const v0, 0x7f050012

    goto/16 :goto_0

    :cond_3
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_4

    const v0, 0x7f050010

    goto/16 :goto_0

    :cond_4
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    if-ne v1, v3, :cond_5

    const v0, 0x7f050023

    goto/16 :goto_0

    :cond_5
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const/4 v2, 0x6

    if-ne v1, v2, :cond_0

    const v0, 0x7f05000f

    goto/16 :goto_0

    :cond_6
    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05000c

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    new-instance v0, Lcom/milad/klidboard/j;

    const v1, 0x7f05000d

    invoke-direct {v0, p0, v1}, Lcom/milad/klidboard/j;-><init>(Landroid/content/Context;I)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->G:Lcom/milad/klidboard/j;

    goto/16 :goto_1
.end method

.method private u()V
    .locals 8

    # KlidBoard-modern: anti-tamper permission/package check disabled
    return-void

    const/4 v1, 0x0

    const-string v0, "Y29tLm1vaGFtbWFkanYua3BsdXM="

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "Y29tLm1vaGFtbWFkanYua3BsdXMuTVNBY3Rpdml0eQ=="

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/16 v5, 0x1000

    invoke-virtual {v0, v2, v5}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget-object v5, v0, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    move v2, v1

    move v0, v1

    :goto_0
    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->a:[Ljava/lang/String;

    array-length v6, v6

    if-lt v2, v6, :cond_4

    :cond_0
    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->i()V
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    :goto_1
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->manageSpaceActivityName:Ljava/lang/String;

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->i()V

    :cond_3
    return-void

    :cond_4
    move v0, v1

    :goto_2
    :try_start_1
    array-length v6, v5

    if-lt v0, v6, :cond_5

    move v0, v1

    :goto_3
    if-eqz v0, :cond_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_5
    iget-object v6, p0, Lcom/milad/klidboard/KlidBoardMain;->a:[Ljava/lang/String;

    aget-object v6, v6, v2

    aget-object v7, v5, v0

    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    move-result v6

    if-eqz v6, :cond_6

    const/4 v0, 0x1

    goto :goto_3

    :cond_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Landroid/content/pm/PackageManager$NameNotFoundException;->printStackTrace()V

    goto :goto_1
.end method

.method private v()Ljava/lang/String;
    .locals 1

    const-string v0, " .\u060c,;\u061b:!?\u061f\n()[]&@{}/<>_+=|\"^`\'%\u066a*"

    return-object v0
.end method


# virtual methods
.method a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v1

    :try_start_0
    new-instance v0, Ljava/lang/String;

    const-string v2, "UTF-8"

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-object v0

    :catch_0
    move-exception v0

    const-string v0, ""

    goto :goto_0
.end method

.method public a(I)V
    .locals 3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    new-instance v1, Landroid/view/KeyEvent;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p1}, Landroid/view/KeyEvent;-><init>(II)V

    invoke-interface {v0, v1}, Landroid/view/inputmethod/InputConnection;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    new-instance v1, Landroid/view/KeyEvent;

    const/4 v2, 0x1

    invoke-direct {v1, v2, p1}, Landroid/view/KeyEvent;-><init>(II)V

    invoke-interface {v0, v1}, Landroid/view/inputmethod/InputConnection;->sendKeyEvent(Landroid/view/KeyEvent;)Z

    :cond_0
    return-void
.end method

.method public a(I[I)V
    .locals 2

    # KlidBoard-milad: extra key handling (ZWNJ on Shift+Space)
    invoke-static {p0, p1}, Lcom/milad/klidboard/modern/Tools;->onKey(Landroid/inputmethodservice/InputMethodService;I)Z

    move-result v0

    if-eqz v0, :km_key_go

    return-void

    :km_key_go

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-eqz v0, :cond_0

    if-eqz p1, :cond_0

    const/4 v0, -0x1

    if-eq p1, v0, :cond_0

    const/4 v0, -0x5

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v1, 0x7f080011

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v1, 0x7f080010

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v1, 0x7f080001

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_0

    const/4 v0, -0x2

    if-eq p1, v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->q()V

    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_1
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->onCreateInputView()Landroid/view/View;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    :goto_0
    if-gez p1, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v1, 0x7f080012

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq p1, v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->a(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->b(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->c(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->d(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->e(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->f(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->h(I)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    invoke-virtual {v0, p1}, Lcom/milad/klidboard/e;->g(I)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-direct {p0, p1}, Lcom/milad/klidboard/KlidBoardMain;->g(I)Z

    :cond_3
    :goto_1
    return-void

    :cond_4
    invoke-direct {p0, p1, p2}, Lcom/milad/klidboard/KlidBoardMain;->b(I[I)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method public a(Ljava/lang/CharSequence;)V
    .locals 2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    if-nez v0, :cond_0

    :goto_0
    return-void

    :cond_0
    invoke-interface {v0}, Landroid/view/inputmethod/InputConnection;->beginBatchEdit()Z

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Landroid/view/inputmethod/InputConnection;->commitText(Ljava/lang/CharSequence;I)Z

    invoke-interface {v0}, Landroid/view/inputmethod/InputConnection;->endBatchEdit()Z

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    goto :goto_0
.end method

.method a()Z
    .locals 1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method b()Landroid/view/inputmethod/InputConnection;
    .locals 1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    return-object v0
.end method

.method public b(Ljava/lang/String;)V
    .locals 5

    const/4 v1, 0x1

    const/4 v2, 0x0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/j;

    const-string v3, "LangChange"

    if-ne p1, v3, :cond_6

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v0, v3, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v2, v0, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    :goto_0
    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_0
    :goto_1
    return-void

    :cond_1
    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    if-ne v0, v3, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v2, :cond_2

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v2, :cond_2

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_2
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v2, v0, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_3
    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v2, v0, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_4
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v2, :cond_5

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v2, :cond_5

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_5
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v2, v0, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_6
    const-string v3, "SymPage"

    if-ne p1, v3, :cond_e

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    if-eq v0, v1, :cond_7

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_8

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->f:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_1

    :cond_8
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->f:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->g:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_1

    :cond_9
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->g:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_a

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->h:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_1

    :cond_a
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->h:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_b

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->i:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_b
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->i:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_c

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->j:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_c
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->j:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_d

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_d
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_e
    const-string v3, "FantPage"

    if-ne p1, v3, :cond_16

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->I:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_10

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->J:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    :cond_f
    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    goto/16 :goto_1

    :cond_10
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->J:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_11

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->K:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_11
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->K:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_12

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->L:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_12
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->L:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_13

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->M:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_13
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->M:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_14

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->N:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_14
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->N:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_15

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->O:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_15
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->O:Lcom/milad/klidboard/j;

    if-ne v0, v1, :cond_f

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->I:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_2

    :cond_16
    const-string v3, "NumToLang"

    if-ne p1, v3, :cond_18

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_17

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    :goto_3
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v1, v0, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_17
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    goto :goto_3

    :cond_18
    const-string v3, "LangToNum"

    if-ne p1, v3, :cond_1a

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v0, v3, :cond_19

    move v0, v1

    :goto_4
    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->H:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_19
    move v0, v2

    goto :goto_4

    :cond_1a
    const-string v3, "123abc"

    if-ne p1, v3, :cond_1e

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    if-eqz v3, :cond_1c

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_1b

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    :goto_5
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v1, v0, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_1b
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    goto :goto_5

    :cond_1c
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    if-ne v0, v3, :cond_1d

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    goto :goto_5

    :cond_1d
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    goto :goto_5

    :cond_1e
    const-string v3, "LangNewSet"

    if-ne p1, v3, :cond_23

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->U:I

    if-ne v0, v1, :cond_1f

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_1f
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->U:I

    const/4 v3, 0x2

    if-ne v0, v3, :cond_20

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v2, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    goto/16 :goto_1

    :cond_20
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->U:I

    const/4 v3, 0x3

    if-ne v0, v3, :cond_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_22

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    iget-boolean v4, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v3, v4}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    if-eqz v0, :cond_21

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    if-nez v0, :cond_21

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_21
    :goto_6
    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    goto/16 :goto_1

    :cond_22
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->l:Lcom/milad/klidboard/j;

    iget-boolean v3, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v3}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_6

    :cond_23
    const-string v3, "NumToSym"

    if-ne p1, v3, :cond_25

    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_24

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    :goto_7
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v1, v0, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_24
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    goto :goto_7

    :cond_25
    const-string v3, "EnToFant"

    if-ne p1, v3, :cond_0

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v0, v3, :cond_26

    :goto_8
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->I:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto/16 :goto_1

    :cond_26
    move v1, v2

    goto :goto_8
.end method

.method public b(I)Z
    .locals 2

    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->v()Ljava/lang/String;

    move-result-object v0

    int-to-char v1, p1

    invoke-static {v1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    return v0
.end method

.method public c()V
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    const/16 v1, 0x2710

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    add-int/lit8 v2, v0, -0x1

    add-int/lit8 v0, v0, -0x1

    invoke-interface {v1, v2, v0}, Landroid/view/inputmethod/InputConnection;->setSelection(II)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method public c(I)V
    .locals 7

    const v6, 0x7f080012

    const/4 v0, 0x6

    if-eqz p1, :cond_2

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->T:I

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f080011

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f080010

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    const/16 v1, 0xa

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f080017

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    const/4 v1, -0x5

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f080001

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    const/4 v1, -0x2

    if-eq p1, v1, :cond_0

    const/4 v1, -0x1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f080004

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f08000f

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f08000c

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-eq p1, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    const v2, 0x7f08000d

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne p1, v1, :cond_4

    :cond_0
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->E:Landroid/os/Vibrator;

    iget v2, p0, Lcom/milad/klidboard/KlidBoardMain;->T:I

    int-to-double v2, v2

    const-wide v4, 0x3ff6666666666666L    # 1.4

    mul-double/2addr v2, v4

    double-to-int v2, v2

    int-to-long v2, v2

    invoke-virtual {v1, v2, v3}, Landroid/os/Vibrator;->vibrate(J)V

    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    invoke-virtual {v1, v6}, Lcom/milad/klidboard/i;->a(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne p1, v1, :cond_2

    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->as:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_2

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->setTouchSpace(Z)V

    :cond_2
    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->af:Z

    if-eqz v1, :cond_3

    if-eqz p1, :cond_3

    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ae:Z

    if-nez v1, :cond_3

    sparse-switch p1, :sswitch_data_0

    const/4 v0, 0x5

    :goto_1
    :sswitch_0
    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/KeySound;->play(Landroid/content/Context;I)V

    :cond_3
    return-void

    :cond_4
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->E:Landroid/os/Vibrator;

    iget v2, p0, Lcom/milad/klidboard/KlidBoardMain;->T:I

    int-to-long v2, v2

    invoke-virtual {v1, v2, v3}, Landroid/os/Vibrator;->vibrate(J)V

    goto :goto_0

    :sswitch_1
    const/16 v0, 0x8

    goto :goto_1

    :sswitch_2
    const/4 v0, 0x7

    goto :goto_1

    :sswitch_data_0
    .sparse-switch
        -0x75 -> :sswitch_0
        -0x5 -> :sswitch_2
        0xa -> :sswitch_1
        0x20 -> :sswitch_0
    .end sparse-switch
.end method

.method public c(Ljava/lang/String;)V
    .locals 2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, p1, v1}, Landroid/view/inputmethod/InputConnection;->commitText(Ljava/lang/CharSequence;I)Z

    :cond_0
    return-void
.end method

.method public d()V
    .locals 3

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    const/16 v1, 0x2710

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    add-int/lit8 v2, v0, 0x1

    add-int/lit8 v0, v0, 0x1

    invoke-interface {v1, v2, v0}, Landroid/view/inputmethod/InputConnection;->setSelection(II)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method public d(I)V
    .locals 1

    const/16 v0, 0x20

    if-eq p1, v0, :cond_0

    const/16 v0, -0x75

    if-ne p1, v0, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ay:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->e()V

    :cond_1
    return-void
.end method

.method public e()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Landroid/view/inputmethod/InputConnection;->getSelectedText(I)Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public e(I)V
    .locals 4

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eq p1, v0, :cond_0

    const/4 v2, 0x2

    if-ne p1, v2, :cond_1

    const-string v0, "."

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    :cond_0
    :goto_0
    return-void

    :cond_1
    const/4 v2, 0x3

    if-ne p1, v2, :cond_2

    const/16 v0, 0x42

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :cond_2
    const/4 v2, 0x4

    if-ne p1, v2, :cond_3

    const/16 v0, 0x3e

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :cond_3
    const/4 v2, 0x5

    if-ne p1, v2, :cond_4

    const/16 v0, 0x43

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    goto :goto_0

    :cond_4
    const/4 v2, 0x6

    if-ne p1, v2, :cond_5

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->i()V

    goto :goto_0

    :cond_5
    const/4 v2, 0x7

    if-ne p1, v2, :cond_6

    const-string v0, "LangChange"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    goto :goto_0

    :cond_6
    const/16 v2, 0x8

    if-ne p1, v2, :cond_8

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    if-eqz v0, :cond_7

    const-string v0, "?"

    :goto_1
    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->c(Ljava/lang/String;)V

    goto :goto_0

    :cond_7
    const-string v0, "\u061f"

    goto :goto_1

    :cond_8
    const/16 v2, 0x9

    if-ne p1, v2, :cond_0

    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v2}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v2

    iget-object v3, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v2, v3, :cond_9

    :goto_2
    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->H:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_0

    :cond_9
    move v0, v1

    goto :goto_2
.end method

.method public f()Ljava/lang/String;
    .locals 4

    const/16 v3, 0x2710

    const/4 v2, 0x0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    invoke-interface {v1, v3, v2}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    invoke-interface {v1, v3, v2}, Landroid/view/inputmethod/InputConnection;->getTextAfterCursor(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_0

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public g()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->C:Ljava/lang/StringBuilder;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->setLength(I)V

    :try_start_0
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/inputmethod/InputConnection;->finishComposingText()Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ao:Ljava/lang/String;

    return-void

    :catch_0
    move-exception v0

    goto :goto_0
.end method

.method h()V
    .locals 1

    const/16 v0, 0x43

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(I)V

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputEditorInfo()Landroid/view/inputmethod/EditorInfo;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/EditorInfo;)V

    return-void
.end method

.method i()V
    .locals 1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->a()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->b()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->a(Landroid/view/inputmethod/InputConnection;)V

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->requestHideSelf(I)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->n()V

    return-void
.end method

.method j()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-nez v0, :cond_0

    :goto_0
    return-void

    :cond_0
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->o:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->h()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :goto_1
    invoke-virtual {v1, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    goto :goto_1
.end method

.method public k()V
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->S:I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->e(I)V

    return-void
.end method

.method public l()V
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->R:I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->e(I)V

    return-void
.end method

.method public m()V
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->Q:I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->e(I)V

    return-void
.end method

.method public n()V
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->P:I

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->e(I)V

    return-void
.end method

.method public o()V
    .locals 5

    const/4 v2, 0x0

    const/4 v1, 0x1

    new-instance v0, Lcom/milad/klidboard/i;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/i;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->X:Lcom/milad/klidboard/i;

    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->W:Landroid/media/AudioManager;

    invoke-virtual {v0}, Landroid/media/AudioManager;->getRingerMode()I

    move-result v0

    const/4 v4, 0x2

    if-eq v0, v4, :cond_0

    move v0, v1

    :goto_0
    # KlidBoard 3.16: phone on silent no longer mutes the chosen key sound (pref km_sound_silent)
    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/KeySound;->mute(Landroid/content/Context;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ae:Z

    invoke-static {v3}, Lcom/milad/klidboard/modern/KeySound;->enabled(Landroid/content/SharedPreferences;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->af:Z

    const-string v0, "quick_edu2"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ag:Z

    const-string v0, "swipup"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->P:I

    const-string v0, "swipdown"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->Q:I

    const-string v0, "swipleft"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->R:I

    const-string v0, "swipright"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->S:I

    const-string v0, "vibval"

    const/16 v4, 0xa

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->T:I

    const-string v0, "langset"

    const-string v4, "3"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->U:I

    const-string v0, "time"

    const-string v4, "300"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->m:I

    const-string v0, "mcapsr"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->p:Z

    const-string v0, "mcapsing"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ad:Z

    const-string v0, "mssym"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ac:Z

    const-string v0, "preview"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ab:Z

    const-string v0, "mdomain"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aq:Z

    const-string v0, "latinnum"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->D:Z

    const-string v0, "order"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ar:I

    const-string v0, "volumecontrol"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->Z:Z

    const-string v0, "volumecdialog"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->au:Z

    const-string v0, "twotap"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aa:Z

    const-string v0, "downrow"

    const-string v4, "1"

    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->as:I

    const-string v0, "change12"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->av:Z

    const-string v0, "bg_change"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aw:Z

    const-string v0, "sbarenable"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ax:Z

    const-string v0, "sbarautocomp"

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ay:Z

    const-string v0, "sbar_ch_guesslay"

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->az:Z

    return-void

    :cond_0
    move v0, v2

    goto/16 :goto_0
.end method

.method public onComputeInsets(Landroid/inputmethodservice/InputMethodService$Insets;)V
    .locals 0

    return-void
.end method

.method public onCreate()V
    .locals 2

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->onCreate()V

    const-string v0, "vibrator"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Vibrator;

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->E:Landroid/os/Vibrator;

    const-string v0, "audio"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/media/AudioManager;

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->W:Landroid/media/AudioManager;

    new-instance v0, Lcom/milad/klidboard/k;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/k;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aj:Landroid/content/BroadcastReceiver;

    new-instance v0, Landroid/content/IntentFilter;

    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    const-string v1, "com.milad.klidboard.emoji"

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->aj:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    new-instance v0, Lcom/milad/klidboard/l;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/l;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ak:Landroid/content/BroadcastReceiver;

    new-instance v0, Landroid/content/IntentFilter;

    invoke-direct {v0}, Landroid/content/IntentFilter;-><init>()V

    const-string v1, "com.milad.klidboard.voice"

    invoke-virtual {v0, v1}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ak:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v1, v0}, Lcom/milad/klidboard/KlidBoardMain;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->s()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x8

    if-le v0, v1, :cond_0

    new-instance v0, Landroid/os/StrictMode$ThreadPolicy$Builder;

    invoke-direct {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->permitAll()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v0

    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    :cond_0
    return-void
.end method

.method public onCreateInputView()Landroid/view/View;
    .locals 3

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->o()V

    :try_start_0
    new-instance v0, Lcom/milad/klidboard/view/KlidBoardView;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/view/KlidBoardView;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, p0}, Lcom/milad/klidboard/view/KlidBoardView;->setKBM(Lcom/milad/klidboard/KlidBoardMain;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    :try_start_1
    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->t()V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, p0}, Lcom/milad/klidboard/view/KlidBoardView;->setOnKeyboardActionListener(Lcom/milad/klidboard/view/h;)V

    const-string v0, "LangNewSet"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->b()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4

    :goto_1
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;

    :try_start_2
    new-instance v0, Lcom/milad/klidboard/e;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/e;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    :goto_2
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    # KlidBoard-modern: smart bar lives inside the input view (candidates view is unreliable on new Android)
    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/Modern;->wrapInputView(Landroid/inputmethodservice/InputMethodService;Landroid/view/View;)Landroid/view/View;

    move-result-object v0

    return-object v0

    :catch_0
    move-exception v0

    :try_start_3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    check-cast v0, Lcom/milad/klidboard/view/KlidBoardView;

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    :try_start_4
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    check-cast v0, Lcom/milad/klidboard/e;

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->s:Lcom/milad/klidboard/e;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_2

    :catch_3
    move-exception v0

    goto :goto_2

    :catch_4
    move-exception v0

    goto :goto_1
.end method

.method public onDestroy()V
    .locals 1

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->onDestroy()V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aj:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ak:Landroid/content/BroadcastReceiver;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    return-void
.end method

.method public onFinishInput()V
    .locals 2

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->onFinishInput()V

    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/Modern;->setBarShown(Landroid/inputmethodservice/InputMethodService;Z)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->n()V

    :cond_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "com.milad.klidboard.stopvoice"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->sendBroadcast(Landroid/content/Intent;)V

    return-void
.end method

.method public onInitializeInterface()V
    .locals 0

    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->t()V

    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    const/high16 v2, 0x10000000

    const/4 v0, 0x1

    sparse-switch p1, :sswitch_data_0

    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ai:Z

    if-eqz v1, :cond_0

    invoke-direct {p0, p1, p2}, Lcom/milad/klidboard/KlidBoardMain;->a(ILandroid/view/KeyEvent;)Z

    move-result v1

    if-eqz v1, :cond_0

    :goto_0
    return v0

    :sswitch_0
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v1}, Lcom/milad/klidboard/view/KlidBoardView;->o()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Landroid/content/Intent;

    const-string v2, "com.milad.klidboard.stopvoice"

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/KlidBoardMain;->sendBroadcast(Landroid/content/Intent;)V

    goto :goto_0

    :sswitch_1
    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->au:Z

    if-nez v1, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->isShowInputRequested()Z

    move-result v1

    if-eqz v1, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/milad/klidboard/dialog/VolumeMove;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    :cond_0
    :goto_1
    invoke-super {p0, p1, p2}, Landroid/inputmethodservice/InputMethodService;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result v0

    goto :goto_0

    :cond_1
    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->Z:Z

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->isShowInputRequested()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->c()V

    goto :goto_0

    :sswitch_2
    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->au:Z

    if-nez v1, :cond_2

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->isShowInputRequested()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/milad/klidboard/dialog/VolumeMove;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_2
    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->Z:Z

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->isShowInputRequested()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->d()V

    goto :goto_0

    :sswitch_3
    const/4 v1, -0x5

    const/4 v2, 0x0

    invoke-virtual {p0, v1, v2}, Lcom/milad/klidboard/KlidBoardMain;->a(I[I)V

    goto :goto_0

    :sswitch_data_0
    .sparse-switch
        0x4 -> :sswitch_0
        0x18 -> :sswitch_1
        0x19 -> :sswitch_2
        0x43 -> :sswitch_3
    .end sparse-switch
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 2

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ai:Z

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    invoke-static {v0, v1, p1, p2}, Landroid/text/method/MetaKeyKeyListener;->handleKeyUp(JILandroid/view/KeyEvent;)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/inputmethodservice/InputMethodService;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result v0

    return v0
.end method

.method public onStartInput(Landroid/view/inputmethod/EditorInfo;Z)V
    .locals 3

    invoke-super {p0, p1, p2}, Landroid/inputmethodservice/InputMethodService;->onStartInput(Landroid/view/inputmethod/EditorInfo;Z)V

    if-nez p2, :cond_0

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/milad/klidboard/KlidBoardMain;->c:J

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ai:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const v2, 0x400000ff    # 2.0000608f

    and-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->setEnterMode(I)V

    :cond_1
    return-void
.end method

.method public onStartInputView(Landroid/view/inputmethod/EditorInfo;Z)V
    .locals 8

    invoke-static {p0, p1}, Lcom/milad/klidboard/modern/Modern;->onStartInput(Landroid/inputmethodservice/InputMethodService;Landroid/view/inputmethod/EditorInfo;)V

    const/high16 v7, 0x10000000

    const/4 v2, 0x1

    const/4 v1, 0x0

    invoke-super {p0, p1, p2}, Landroid/inputmethodservice/InputMethodService;->onStartInputView(Landroid/view/inputmethod/EditorInfo;Z)V

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->o()V

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-class v3, Lcom/milad/klidboard/cb/CPActionListener;

    invoke-direct {v0, p0, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->startService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->ax:Z

    if-eqz v0, :cond_0

    new-instance v0, Lcom/milad/klidboard/smartbar/c;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/smartbar/c;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/Modern;->setBar(Landroid/inputmethodservice/InputMethodService;Landroid/view/View;)V

    invoke-static {p0, v2}, Lcom/milad/klidboard/modern/Modern;->setBarShown(Landroid/inputmethodservice/InputMethodService;Z)V

    :goto_1
    invoke-static {p0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    new-instance v0, Lcom/milad/klidboard/s;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/s;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->al:Lcom/milad/klidboard/s;

    :try_start_1
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    invoke-virtual {v0, v5, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    iget v0, v0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    :goto_2
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v0, "runfftrue"

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v0, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->i()V

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/milad/klidboard/AppDialog;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "er"

    sget v2, Lcom/milad/klidboard/d;->c:I

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, v7}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    :goto_3
    return-void

    :catch_0
    move-exception v0

    const-string v0, "\u0633\u0631\u0648\u06cc\u0633 \u0622\u0645\u0627\u062f\u0647 \u0628\u0627\u0634 \u06a9\u0644\u06cc\u067e \u0628\u0631\u062f \u0641\u0639\u0627\u0644 \u0646\u0634\u062f!"

    invoke-static {p0, v0, v1}, Lcom/milad/klidboard/modern/Lang;->toast(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    new-instance v0, Landroid/widget/LinearLayout;

    invoke-direct {v0, p0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    new-instance v3, Landroid/widget/RadioGroup$LayoutParams;

    const/4 v4, -0x1

    invoke-direct {v3, v4, v1}, Landroid/widget/RadioGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/Modern;->setBar(Landroid/inputmethodservice/InputMethodService;Landroid/view/View;)V

    invoke-static {p0, v1}, Lcom/milad/klidboard/modern/Modern;->setBarShown(Landroid/inputmethodservice/InputMethodService;Z)V

    goto :goto_1

    :catch_1
    move-exception v0

    move v0, v1

    goto :goto_2

    :cond_1
    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->u()V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->al:Lcom/milad/klidboard/s;

    invoke-virtual {v0}, Lcom/milad/klidboard/s;->b()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->al:Lcom/milad/klidboard/s;

    invoke-virtual {v0}, Lcom/milad/klidboard/s;->a()V

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->r:Z

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->av:Z

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aw:Z

    if-eqz v0, :cond_3

    :cond_2
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->r:Z

    const-string v0, "change12"

    invoke-interface {v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    const-string v0, "bg_change"

    invoke-interface {v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v4}, Landroid/content/SharedPreferences$Editor;->commit()Z

    new-instance v0, Lcom/milad/klidboard/n;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/n;-><init>(Lcom/milad/klidboard/KlidBoardMain;)V

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->t()V

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->d()V

    :cond_4
    iget v0, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit8 v0, v0, 0xf

    packed-switch v0, :pswitch_data_0

    iget-boolean v0, p0, Lcom/milad/klidboard/KlidBoardMain;->aq:Z

    if-nez v0, :cond_8

    const-string v0, "LangNewSet"

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    :cond_5
    :goto_4
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ab:Z

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->setPreviewEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget v1, p1, Landroid/view/inputmethod/EditorInfo;->imeOptions:I

    const v2, 0x400000ff    # 2.0000608f

    and-int/2addr v1, v2

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->setEnterMode(I)V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, p0}, Lcom/milad/klidboard/view/KlidBoardView;->setKBM(Lcom/milad/klidboard/KlidBoardMain;)V

    goto/16 :goto_3

    :cond_6
    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->i()V

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/milad/klidboard/AppDialog;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "er"

    sget v2, Lcom/milad/klidboard/d;->a:I

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {v0, v7}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/KlidBoardMain;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_3

    :pswitch_0
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->c()V

    :cond_7
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->H:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_4

    :cond_8
    iget v0, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit16 v0, v0, 0xff0

    sparse-switch v0, :sswitch_data_0

    iget v0, p1, Landroid/view/inputmethod/EditorInfo;->inputType:I

    and-int/lit16 v0, v0, 0xff0

    packed-switch v0, :pswitch_data_1

    move v0, v1

    :goto_5
    const-string v2, "LangNewSet"

    invoke-virtual {p0, v2}, Lcom/milad/klidboard/KlidBoardMain;->b(Ljava/lang/String;)V

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    goto :goto_4

    :sswitch_0
    iput-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->ah:Z

    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->G:Lcom/milad/klidboard/j;

    iget-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    invoke-virtual {v0, v1, v2}, Lcom/milad/klidboard/view/KlidBoardView;->a(Landroid/inputmethodservice/Keyboard;Z)V

    goto :goto_4

    :pswitch_1
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    if-eqz v0, :cond_9

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->c()V

    :cond_9
    iput-boolean v2, p0, Lcom/milad/klidboard/KlidBoardMain;->n:Z

    move v0, v2

    goto :goto_5

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_0
        0x20 -> :sswitch_0
        0xd0 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x80
        :pswitch_1
    .end packed-switch
.end method

.method public onUpdateExtractingVisibility(Landroid/view/inputmethod/EditorInfo;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/inputmethodservice/InputMethodService;->onUpdateExtractingVisibility(Landroid/view/inputmethod/EditorInfo;)V

    return-void
.end method

.method public onUpdateSelection(IIIIII)V
    .locals 7

    const/4 v0, 0x0

    invoke-super/range {p0 .. p6}, Landroid/inputmethodservice/InputMethodService;->onUpdateSelection(IIIIII)V

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    if-eqz v1, :cond_1

    iget-boolean v1, p0, Lcom/milad/klidboard/KlidBoardMain;->az:Z

    if-eqz v1, :cond_1

    if-ne p4, p3, :cond_0

    if-ge p4, p2, :cond_2

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v0}, Lcom/milad/klidboard/smartbar/c;->a()V

    const-string v0, ""

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->an:Ljava/lang/String;

    :cond_1
    :goto_0
    return-void

    :cond_2
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v1}, Lcom/milad/klidboard/smartbar/c;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    const/16 v2, 0x2710

    invoke-interface {v1, v2, v0}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v3

    const/4 v2, -0x1

    invoke-direct {p0}, Lcom/milad/klidboard/KlidBoardMain;->v()Ljava/lang/String;

    move-result-object v4

    if-eqz v3, :cond_1

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    :goto_1
    if-gez v1, :cond_3

    move v1, v0

    move v0, v2

    :goto_2
    add-int/lit8 v0, v0, 0x1

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v2

    invoke-interface {v3, v0, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_5

    if-nez v1, :cond_5

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->an:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/milad/klidboard/smartbar/c;->a(Ljava/lang/String;)V

    const-string v0, ""

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->an:Ljava/lang/String;

    goto :goto_0

    :cond_3
    invoke-interface {v3, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_4

    if-lez v1, :cond_6

    add-int/lit8 v2, v1, -0x1

    invoke-interface {v3, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/4 v0, 0x1

    move v6, v0

    move v0, v1

    move v1, v6

    goto :goto_2

    :cond_4
    add-int/lit8 v1, v1, -0x1

    goto :goto_1

    :cond_5
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->am:Lcom/milad/klidboard/smartbar/c;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/smartbar/c;->setGuessWithChars(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->an:Ljava/lang/String;

    goto :goto_0

    :cond_6
    move v6, v0

    move v0, v1

    move v1, v6

    goto :goto_2
.end method

.method public p()Z
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/j;

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->e:Lcom/milad/klidboard/j;

    if-eq v0, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->f:Lcom/milad/klidboard/j;

    if-eq v0, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->g:Lcom/milad/klidboard/j;

    if-eq v0, v1, :cond_0

    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->k:Lcom/milad/klidboard/j;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x1

    goto :goto_0
.end method

.method public q()V
    .locals 3

    const/4 v1, 0x1

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v0}, Lcom/milad/klidboard/view/KlidBoardView;->getKeyboard()Landroid/inputmethodservice/Keyboard;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/j;

    iget-object v2, p0, Lcom/milad/klidboard/KlidBoardMain;->F:Lcom/milad/klidboard/j;

    if-ne v2, v0, :cond_0

    const/4 v0, 0x0

    iget v2, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    packed-switch v2, :pswitch_data_0

    :goto_0
    iget-object v1, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-virtual {v1, v0}, Lcom/milad/klidboard/view/KlidBoardView;->a(Z)Z

    :cond_0
    return-void

    :pswitch_0
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    move v0, v1

    goto :goto_0

    :pswitch_1
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    move v0, v1

    goto :goto_0

    :pswitch_2
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    goto :goto_0

    :pswitch_3
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    move v0, v1

    goto :goto_0

    :pswitch_4
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    goto :goto_0

    :pswitch_5
    iget v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    goto :goto_0

    :pswitch_6
    iget v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    move v0, v1

    goto :goto_0

    :pswitch_7
    iput v1, p0, Lcom/milad/klidboard/KlidBoardMain;->V:I

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
        :pswitch_1
        :pswitch_2
        :pswitch_3
        :pswitch_4
        :pswitch_5
        :pswitch_6
        :pswitch_7
    .end packed-switch
.end method

.method public r()V
    .locals 6

    const/16 v3, 0x2710

    const/4 v2, 0x0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    invoke-interface {v1, v3, v2}, Landroid/view/inputmethod/InputConnection;->getTextBeforeCursor(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    invoke-interface {v1, v3, v2}, Landroid/view/inputmethod/InputConnection;->getTextAfterCursor(II)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p0}, Lcom/milad/klidboard/KlidBoardMain;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v1

    invoke-interface {v1, v0, v0}, Landroid/view/inputmethod/InputConnection;->setSelection(II)Z

    new-instance v1, Landroid/os/Handler;

    invoke-direct {v1}, Landroid/os/Handler;-><init>()V

    new-instance v2, Lcom/milad/klidboard/q;

    invoke-direct {v2, p0, v0}, Lcom/milad/klidboard/q;-><init>(Lcom/milad/klidboard/KlidBoardMain;I)V

    const-wide/16 v4, 0x32

    invoke-virtual {v1, v2, v4, v5}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public onWindowShown()V
    .locals 1

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->onWindowShown()V

    iget-object v0, p0, Lcom/milad/klidboard/KlidBoardMain;->b:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/Modern;->onKeyboardShown(Landroid/inputmethodservice/InputMethodService;Landroid/view/View;)V

    return-void
.end method

.method public kmTool(Landroid/view/View;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/milad/klidboard/modern/Tools;->onTool(Landroid/inputmethodservice/InputMethodService;Landroid/view/View;)V

    return-void
.end method

# 3.6.2: while the translate bar is open every edit of the keyboard goes to the bar's own text box
# (TranslateBar.route returns the box connection; otherwise the app's connection unchanged).
.method public getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;
    .locals 1

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->getCurrentInputConnection()Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/milad/klidboard/modern/TranslateBar;->route(Landroid/inputmethodservice/InputMethodService;Landroid/view/inputmethod/InputConnection;)Landroid/view/inputmethod/InputConnection;

    move-result-object v0

    return-object v0
.end method

.method public onWindowHidden()V
    .locals 0

    invoke-super {p0}, Landroid/inputmethodservice/InputMethodService;->onWindowHidden()V

    invoke-static {p0}, Lcom/milad/klidboard/modern/Modern;->onWindowHidden(Landroid/inputmethodservice/InputMethodService;)V

    return-void
.end method
