.class public La/a/a;
.super Ljava/lang/Object;
.source "Context.java"


# static fields
.field public static final a:La/a/a;

.field private static final e:Ljava/util/logging/Logger;

.field private static final f:La/a/i;

.field private static final g:Ljava/util/concurrent/atomic/AtomicReference;


# instance fields
.field final b:La/a/c;

.field final c:La/a/i;

.field final d:I

.field private h:Ljava/util/ArrayList;

.field private i:La/a/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, La/a/a;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, La/a/a;->e:Ljava/util/logging/Logger;

    new-instance v0, La/a/i;

    invoke-direct {v0}, La/a/i;-><init>()V

    sput-object v0, La/a/a;->f:La/a/i;

    new-instance v0, La/a/a;

    const/4 v1, 0x0

    sget-object v2, La/a/a;->f:La/a/i;

    invoke-direct {v0, v1, v2}, La/a/a;-><init>(La/a/a;La/a/i;)V

    sput-object v0, La/a/a;->a:La/a/a;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    sput-object v0, La/a/a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method private constructor <init>(La/a/a;La/a/i;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, La/a/g;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, La/a/g;-><init>(La/a/a;La/a/b;)V

    iput-object v0, p0, La/a/a;->i:La/a/d;

    invoke-static {p1}, La/a/a;->b(La/a/a;)La/a/c;

    move-result-object v0

    iput-object v0, p0, La/a/a;->b:La/a/c;

    iput-object p2, p0, La/a/a;->c:La/a/i;

    if-nez p1, :cond_0

    const/4 v0, 0x0

    :goto_0
    iput v0, p0, La/a/a;->d:I

    iget v0, p0, La/a/a;->d:I

    invoke-static {v0}, La/a/a;->a(I)V

    return-void

    :cond_0
    iget v0, p1, La/a/a;->d:I

    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method public static a(Ljava/lang/String;)La/a/f;
    .locals 1

    new-instance v0, La/a/f;

    invoke-direct {v0, p0}, La/a/f;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method static a()La/a/h;
    .locals 1

    sget-object v0, La/a/a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/h;

    if-nez v0, :cond_0

    invoke-static {}, La/a/a;->i()La/a/h;

    move-result-object v0

    :cond_0
    return-object v0
.end method

.method static synthetic a(La/a/a;La/a/f;)Ljava/lang/Object;
    .locals 1

    invoke-direct {p0, p1}, La/a/a;->a(La/a/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private a(La/a/f;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, La/a/a;->c:La/a/i;

    invoke-virtual {v0, p1}, La/a/i;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method static synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p0, p1}, La/a/a;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static a(I)V
    .locals 4

    const/16 v0, 0x3e8

    if-ne p0, v0, :cond_0

    sget-object v0, La/a/a;->e:Ljava/util/logging/Logger;

    sget-object v1, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    const-string v2, "Context ancestry chain length is abnormally long. This suggests an error in application code. Length exceeded: 1000"

    new-instance v3, Ljava/lang/Exception;

    invoke-direct {v3}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public static b()La/a/a;
    .locals 1

    invoke-static {}, La/a/a;->a()La/a/h;

    move-result-object v0

    invoke-virtual {v0}, La/a/h;->a()La/a/a;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, La/a/a;->a:La/a/a;

    :cond_0
    return-object v0
.end method

.method static b(La/a/a;)La/a/c;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    :goto_0
    return-object p0

    :cond_0
    instance-of v0, p0, La/a/c;

    if-eqz v0, :cond_1

    check-cast p0, La/a/c;

    goto :goto_0

    :cond_1
    iget-object p0, p0, La/a/a;->b:La/a/c;

    goto :goto_0
.end method

.method private static b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    if-nez p0, :cond_0

    new-instance v0, Ljava/lang/NullPointerException;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    return-object p0
.end method

.method static synthetic h()Ljava/util/logging/Logger;
    .locals 1

    sget-object v0, La/a/a;->e:Ljava/util/logging/Logger;

    return-object v0
.end method

.method private static i()La/a/h;
    .locals 4

    const/4 v3, 0x0

    :try_start_0
    const-string v0, "io.grpc.override.ContextStorageOverride"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Class;

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/h;

    sget-object v1, La/a/a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    :cond_0
    :goto_0
    sget-object v0, La/a/a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/h;

    return-object v0

    :catch_0
    move-exception v0

    new-instance v1, La/a/n;

    invoke-direct {v1}, La/a/n;-><init>()V

    sget-object v2, La/a/a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2, v3, v1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, La/a/a;->e:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    const-string v3, "Storage override doesn\'t exist. Using default"

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :catch_1
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "Storage override failed to initialize"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method


# virtual methods
.method public a(La/a/f;Ljava/lang/Object;)La/a/a;
    .locals 2

    iget-object v0, p0, La/a/a;->c:La/a/i;

    invoke-virtual {v0, p1, p2}, La/a/i;->a(Ljava/lang/Object;Ljava/lang/Object;)La/a/i;

    move-result-object v0

    new-instance v1, La/a/a;

    invoke-direct {v1, p0, v0}, La/a/a;-><init>(La/a/a;La/a/i;)V

    return-object v1
.end method

.method public a(La/a/a;)V
    .locals 1

    const-string v0, "toAttach"

    invoke-static {p1, v0}, La/a/a;->b(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, La/a/a;->a()La/a/h;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, La/a/h;->a(La/a/a;La/a/a;)V

    return-void
.end method

.method public a(La/a/d;)V
    .locals 2

    invoke-virtual {p0}, La/a/a;->c()Z

    move-result v0

    if-nez v0, :cond_0

    :goto_0
    return-void

    :cond_0
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    if-eqz v0, :cond_3

    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    move v1, v0

    :goto_1
    if-ltz v1, :cond_1

    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/e;

    invoke-static {v0}, La/a/e;->b(La/a/e;)La/a/d;

    move-result-object v0

    if-ne v0, p1, :cond_4

    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    :cond_1
    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, La/a/a;->b:La/a/c;

    if-eqz v0, :cond_2

    iget-object v0, p0, La/a/a;->b:La/a/c;

    iget-object v1, p0, La/a/a;->i:La/a/d;

    invoke-virtual {v0, v1}, La/a/c;->a(La/a/d;)V

    :cond_2
    const/4 v0, 0x0

    iput-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    :cond_3
    monitor-exit p0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_4
    add-int/lit8 v0, v1, -0x1

    move v1, v0

    goto :goto_1
.end method

.method c()Z
    .locals 1

    iget-object v0, p0, La/a/a;->b:La/a/c;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method public d()La/a/a;
    .locals 1

    invoke-static {}, La/a/a;->a()La/a/h;

    move-result-object v0

    invoke-virtual {v0, p0}, La/a/h;->b(La/a/a;)La/a/a;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, La/a/a;->a:La/a/a;

    :cond_0
    return-object v0
.end method

.method public e()Z
    .locals 1

    iget-object v0, p0, La/a/a;->b:La/a/c;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_0
    iget-object v0, p0, La/a/a;->b:La/a/c;

    invoke-virtual {v0}, La/a/c;->e()Z

    move-result v0

    goto :goto_0
.end method

.method public f()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, La/a/a;->b:La/a/c;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, La/a/a;->b:La/a/c;

    invoke-virtual {v0}, La/a/c;->f()Ljava/lang/Throwable;

    move-result-object v0

    goto :goto_0
.end method

.method g()V
    .locals 4

    const/4 v2, 0x0

    invoke-virtual {p0}, La/a/a;->c()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    monitor-enter p0

    :try_start_0
    iget-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    if-nez v0, :cond_2

    monitor-exit p0

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_2
    :try_start_1
    iget-object v3, p0, La/a/a;->h:Ljava/util/ArrayList;

    const/4 v0, 0x0

    iput-object v0, p0, La/a/a;->h:Ljava/util/ArrayList;

    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move v1, v2

    :goto_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v1, v0, :cond_4

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/e;

    invoke-static {v0}, La/a/e;->b(La/a/e;)La/a/d;

    move-result-object v0

    instance-of v0, v0, La/a/g;

    if-nez v0, :cond_3

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/e;

    invoke-static {v0}, La/a/e;->a(La/a/e;)V

    :cond_3
    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1

    :cond_4
    :goto_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v2, v0, :cond_6

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/e;

    invoke-static {v0}, La/a/e;->b(La/a/e;)La/a/d;

    move-result-object v0

    instance-of v0, v0, La/a/g;

    if-eqz v0, :cond_5

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/a/e;

    invoke-static {v0}, La/a/e;->a(La/a/e;)V

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_6
    iget-object v0, p0, La/a/a;->b:La/a/c;

    if-eqz v0, :cond_0

    iget-object v0, p0, La/a/a;->b:La/a/c;

    iget-object v1, p0, La/a/a;->i:La/a/d;

    invoke-virtual {v0, v1}, La/a/c;->a(La/a/d;)V

    goto :goto_0
.end method
