.class public final Lorg/acra/o;
.super Ljava/lang/Object;
.source "ErrorReporter.java"


# instance fields
.field final synthetic a:Lorg/acra/ErrorReporter;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/Thread;

.field private d:Ljava/lang/Throwable;

.field private e:Ljava/util/Map;

.field private f:Z

.field private g:Z


# direct methods
.method public constructor <init>(Lorg/acra/ErrorReporter;)V
    .locals 1

    const/4 v0, 0x0

    iput-object p1, p0, Lorg/acra/o;->a:Lorg/acra/ErrorReporter;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean v0, p0, Lorg/acra/o;->f:Z

    iput-boolean v0, p0, Lorg/acra/o;->g:Z

    return-void
.end method

.method private a(Ljava/lang/Thread;)Lorg/acra/o;
    .locals 0

    iput-object p1, p0, Lorg/acra/o;->c:Ljava/lang/Thread;

    return-object p0
.end method

.method static synthetic a(Lorg/acra/o;Ljava/lang/Thread;)Lorg/acra/o;
    .locals 1

    invoke-direct {p0, p1}, Lorg/acra/o;->a(Ljava/lang/Thread;)Lorg/acra/o;

    move-result-object v0

    return-object v0
.end method

.method static synthetic a(Lorg/acra/o;)Z
    .locals 1

    iget-boolean v0, p0, Lorg/acra/o;->f:Z

    return v0
.end method

.method static synthetic b(Lorg/acra/o;)Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lorg/acra/o;->b:Ljava/lang/String;

    return-object v0
.end method

.method static synthetic c(Lorg/acra/o;)Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lorg/acra/o;->d:Ljava/lang/Throwable;

    return-object v0
.end method

.method static synthetic d(Lorg/acra/o;)Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lorg/acra/o;->e:Ljava/util/Map;

    return-object v0
.end method

.method static synthetic e(Lorg/acra/o;)Ljava/lang/Thread;
    .locals 1

    iget-object v0, p0, Lorg/acra/o;->c:Ljava/lang/Thread;

    return-object v0
.end method

.method static synthetic f(Lorg/acra/o;)Z
    .locals 1

    iget-boolean v0, p0, Lorg/acra/o;->g:Z

    return v0
.end method


# virtual methods
.method public a()Lorg/acra/o;
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lorg/acra/o;->f:Z

    return-object p0
.end method

.method public a(Ljava/lang/Throwable;)Lorg/acra/o;
    .locals 0

    iput-object p1, p0, Lorg/acra/o;->d:Ljava/lang/Throwable;

    return-object p0
.end method

.method public b()Lorg/acra/o;
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lorg/acra/o;->g:Z

    return-object p0
.end method

.method public c()V
    .locals 1

    iget-object v0, p0, Lorg/acra/o;->b:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lorg/acra/o;->d:Ljava/lang/Throwable;

    if-nez v0, :cond_0

    const-string v0, "Report requested by developer"

    iput-object v0, p0, Lorg/acra/o;->b:Ljava/lang/String;

    :cond_0
    iget-object v0, p0, Lorg/acra/o;->a:Lorg/acra/ErrorReporter;

    invoke-static {v0, p0}, Lorg/acra/ErrorReporter;->a(Lorg/acra/ErrorReporter;Lorg/acra/o;)V

    return-void
.end method
