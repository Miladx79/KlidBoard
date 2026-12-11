.class public Lorg/acra/ErrorReporter;
.super Ljava/lang/Object;
.source "ErrorReporter.java"

# interfaces
.implements Ljava/lang/Thread$UncaughtExceptionHandler;


# static fields
.field private static final k:Lorg/acra/q;

.field private static m:I


# instance fields
.field private final a:Z

.field private b:Z

.field private final c:Landroid/app/Application;

.field private final d:Landroid/content/SharedPreferences;

.field private final e:Ljava/util/List;

.field private final f:Lorg/acra/b/e;

.field private final g:Lorg/acra/f;

.field private final h:Ljava/lang/Thread$UncaughtExceptionHandler;

.field private i:Ljava/lang/ref/WeakReference;

.field private j:Z

.field private volatile l:Lorg/acra/q;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lorg/acra/j;

    invoke-direct {v0}, Lorg/acra/j;-><init>()V

    sput-object v0, Lorg/acra/ErrorReporter;->k:Lorg/acra/q;

    const/4 v0, 0x0

    sput v0, Lorg/acra/ErrorReporter;->m:I

    return-void
.end method

.method constructor <init>(Landroid/app/Application;Landroid/content/SharedPreferences;ZZ)V
    .locals 4

    const/4 v0, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    iput-boolean v1, p0, Lorg/acra/ErrorReporter;->b:Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lorg/acra/ErrorReporter;->e:Ljava/util/List;

    new-instance v1, Lorg/acra/f;

    invoke-direct {v1}, Lorg/acra/f;-><init>()V

    iput-object v1, p0, Lorg/acra/ErrorReporter;->g:Lorg/acra/f;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lorg/acra/ErrorReporter;->i:Ljava/lang/ref/WeakReference;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lorg/acra/ErrorReporter;->j:Z

    sget-object v1, Lorg/acra/ErrorReporter;->k:Lorg/acra/q;

    iput-object v1, p0, Lorg/acra/ErrorReporter;->l:Lorg/acra/q;

    iput-object p1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    iput-object p2, p0, Lorg/acra/ErrorReporter;->d:Landroid/content/SharedPreferences;

    iput-boolean p3, p0, Lorg/acra/ErrorReporter;->b:Z

    iput-boolean p4, p0, Lorg/acra/ErrorReporter;->a:Z

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v1

    invoke-virtual {v1}, Lorg/acra/b;->b()Ljava/util/List;

    move-result-object v1

    sget-object v2, Lorg/acra/ReportField;->INITIAL_CONFIGURATION:Lorg/acra/ReportField;

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-static {v0}, Lorg/acra/b/c;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    new-instance v1, Ljava/util/GregorianCalendar;

    invoke-direct {v1}, Ljava/util/GregorianCalendar;-><init>()V

    invoke-static {}, Lorg/acra/b/b;->a()I

    move-result v2

    const/16 v3, 0xe

    if-lt v2, v3, :cond_1

    new-instance v2, Lorg/acra/k;

    invoke-direct {v2, p0}, Lorg/acra/k;-><init>(Lorg/acra/ErrorReporter;)V

    invoke-static {p1, v2}, Lorg/acra/c/a/a/a/c;->a(Landroid/app/Application;Lorg/acra/c/a/a/a/a;)V

    :cond_1
    new-instance v2, Lorg/acra/b/e;

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-direct {v2, v3, p2, v1, v0}, Lorg/acra/b/e;-><init>(Landroid/content/Context;Landroid/content/SharedPreferences;Ljava/util/Calendar;Ljava/lang/String;)V

    iput-object v2, p0, Lorg/acra/ErrorReporter;->f:Lorg/acra/b/e;

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    iput-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-static {p0}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    return-void
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;)Landroid/app/Application;
    .locals 1

    iget-object v0, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    return-object v0
.end method

.method private a(Ljava/lang/String;Lorg/acra/o;)Landroid/content/Intent;
    .locals 4

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Creating DialogIntent for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " exception="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-static {p2}, Lorg/acra/o;->c(Lorg/acra/o;)Ljava/lang/Throwable;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v2

    invoke-virtual {v2}, Lorg/acra/b;->P()Ljava/lang/Class;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "REPORT_FILE_NAME"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "REPORT_EXCEPTION"

    invoke-static {p2}, Lorg/acra/o;->c(Lorg/acra/o;)Ljava/lang/Throwable;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    return-object v0
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;Ljava/lang/String;Lorg/acra/o;)Landroid/content/Intent;
    .locals 1

    invoke-direct {p0, p1, p2}, Lorg/acra/ErrorReporter;->a(Ljava/lang/String;Lorg/acra/o;)Landroid/content/Intent;

    move-result-object v0

    return-object v0
.end method

.method private a(Lorg/acra/b/d;)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/util/GregorianCalendar;

    invoke-direct {v0}, Ljava/util/GregorianCalendar;-><init>()V

    invoke-virtual {v0}, Ljava/util/Calendar;->getTimeInMillis()J

    move-result-wide v0

    sget-object v2, Lorg/acra/ReportField;->IS_SILENT:Lorg/acra/ReportField;

    invoke-virtual {p1, v2}, Lorg/acra/b/d;->a(Lorg/acra/ReportField;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v1

    if-eqz v2, :cond_0

    sget-object v0, Lorg/acra/d;->a:Ljava/lang/String;

    :goto_0
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ".stacktrace"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, ""

    goto :goto_0
.end method

.method private a(Ljava/lang/String;Lorg/acra/b/d;)V
    .locals 4

    :try_start_0
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Writing crash report file "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lorg/acra/i;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-direct {v0, v1}, Lorg/acra/i;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p2, p1}, Lorg/acra/i;->a(Lorg/acra/b/d;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v3, "An error occurred while writing the report file..."

    invoke-interface {v1, v2, v3, v0}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_0
.end method

.method private a(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 5

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v2

    invoke-virtual {v2}, Lorg/acra/b;->q()Lorg/acra/ReportingInteractionMode;

    move-result-object v2

    sget-object v3, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    if-eq v2, v3, :cond_1

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v2

    invoke-virtual {v2}, Lorg/acra/b;->q()Lorg/acra/ReportingInteractionMode;

    move-result-object v2

    sget-object v3, Lorg/acra/ReportingInteractionMode;->TOAST:Lorg/acra/ReportingInteractionMode;

    if-ne v2, v3, :cond_0

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v2

    invoke-virtual {v2}, Lorg/acra/b;->j()Z

    move-result v2

    if-nez v2, :cond_1

    :cond_0
    move v2, v1

    :goto_0
    if-eqz p1, :cond_2

    :goto_1
    if-eqz v0, :cond_3

    if-eqz v2, :cond_3

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    if-eqz v0, :cond_3

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Handing Exception on to default ExceptionHandler"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :goto_2
    return-void

    :cond_1
    move v2, v0

    goto :goto_0

    :cond_2
    move v0, v1

    goto :goto_1

    :cond_3
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v3, " fatal error : "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2, p2}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v0, p0, Lorg/acra/ErrorReporter;->i:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    if-eqz v0, :cond_4

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v3, "Finishing the last Activity prior to killing the Process"

    invoke-interface {v1, v2, v3}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, Landroid/app/Activity;->finish()V

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Finished "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/ErrorReporter;->i:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/WeakReference;->clear()V

    :cond_4
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    const/16 v0, 0xa

    invoke-static {v0}, Ljava/lang/System;->exit(I)V

    goto :goto_2
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lorg/acra/ErrorReporter;->a(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    return-void
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;Ljava/lang/ref/WeakReference;)V
    .locals 0

    iput-object p1, p0, Lorg/acra/ErrorReporter;->i:Ljava/lang/ref/WeakReference;

    return-void
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;Lorg/acra/o;)V
    .locals 0

    invoke-direct {p0, p1}, Lorg/acra/ErrorReporter;->a(Lorg/acra/o;)V

    return-void
.end method

.method static synthetic a(Lorg/acra/ErrorReporter;Z)V
    .locals 0

    iput-boolean p1, p0, Lorg/acra/ErrorReporter;->j:Z

    return-void
.end method

.method private a(Lorg/acra/o;)V
    .locals 13

    const/4 v11, 0x0

    const/4 v9, 0x1

    const/4 v8, 0x0

    iget-boolean v0, p0, Lorg/acra/ErrorReporter;->b:Z

    if-nez v0, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    :try_start_0
    iget-object v0, p0, Lorg/acra/ErrorReporter;->l:Lorg/acra/q;

    invoke-interface {v0, p0}, Lorg/acra/q;->a(Lorg/acra/ErrorReporter;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_1
    invoke-static {p1}, Lorg/acra/o;->a(Lorg/acra/o;)Z

    move-result v0

    if-nez v0, :cond_8

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/b;->q()Lorg/acra/ReportingInteractionMode;

    move-result-object v0

    move-object v6, v0

    move v7, v8

    :goto_2
    sget-object v0, Lorg/acra/ReportingInteractionMode;->TOAST:Lorg/acra/ReportingInteractionMode;

    if-eq v6, v0, :cond_9

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/b;->D()I

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lorg/acra/ReportingInteractionMode;->NOTIFICATION:Lorg/acra/ReportingInteractionMode;

    if-eq v6, v0, :cond_9

    sget-object v0, Lorg/acra/ReportingInteractionMode;->DIALOG:Lorg/acra/ReportingInteractionMode;

    if-eq v6, v0, :cond_9

    :cond_2
    move v10, v8

    :goto_3
    new-instance v12, Lorg/acra/p;

    invoke-direct {v12, v11}, Lorg/acra/p;-><init>(Lorg/acra/p;)V

    if-eqz v10, :cond_3

    new-instance v0, Lorg/acra/l;

    invoke-direct {v0, p0, v12}, Lorg/acra/l;-><init>(Lorg/acra/ErrorReporter;Lorg/acra/p;)V

    invoke-virtual {v0}, Lorg/acra/l;->start()V

    :cond_3
    iget-object v0, p0, Lorg/acra/ErrorReporter;->f:Lorg/acra/b/e;

    invoke-static {p1}, Lorg/acra/o;->b(Lorg/acra/o;)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, Lorg/acra/o;->c(Lorg/acra/o;)Ljava/lang/Throwable;

    move-result-object v2

    invoke-static {p1}, Lorg/acra/o;->d(Lorg/acra/o;)Ljava/util/Map;

    move-result-object v3

    invoke-static {p1}, Lorg/acra/o;->a(Lorg/acra/o;)Z

    move-result v4

    invoke-static {p1}, Lorg/acra/o;->e(Lorg/acra/o;)Ljava/lang/Thread;

    move-result-object v5

    invoke-virtual/range {v0 .. v5}, Lorg/acra/b/e;->a(Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;ZLjava/lang/Thread;)Lorg/acra/b/d;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/acra/ErrorReporter;->a(Lorg/acra/b/d;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v4, v0}, Lorg/acra/ErrorReporter;->a(Ljava/lang/String;Lorg/acra/b/d;)V

    invoke-static {p1}, Lorg/acra/o;->f(Lorg/acra/o;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/b;->J()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {p1}, Lorg/acra/o;->e(Lorg/acra/o;)Ljava/lang/Thread;

    move-result-object v0

    invoke-static {p1}, Lorg/acra/o;->c(Lorg/acra/o;)Ljava/lang/Throwable;

    move-result-object v1

    invoke-direct {p0, v0, v1}, Lorg/acra/ErrorReporter;->a(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :cond_4
    sget-object v0, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    if-eq v6, v0, :cond_5

    sget-object v0, Lorg/acra/ReportingInteractionMode;->TOAST:Lorg/acra/ReportingInteractionMode;

    if-eq v6, v0, :cond_5

    iget-object v0, p0, Lorg/acra/ErrorReporter;->d:Landroid/content/SharedPreferences;

    const-string v1, "acra.alwaysaccept"

    invoke-interface {v0, v1, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_5
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "About to start ReportSenderWorker from #handleException"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0, v7, v9}, Lorg/acra/ErrorReporter;->a(ZZ)Lorg/acra/ad;

    move-result-object v2

    sget-object v0, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    if-ne v6, v0, :cond_6

    invoke-static {p1}, Lorg/acra/o;->f(Lorg/acra/o;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_6
    :goto_4
    iput-boolean v9, p0, Lorg/acra/ErrorReporter;->j:Z

    if-eqz v10, :cond_7

    iput-boolean v8, p0, Lorg/acra/ErrorReporter;->j:Z

    new-instance v0, Lorg/acra/m;

    invoke-direct {v0, p0, v12}, Lorg/acra/m;-><init>(Lorg/acra/ErrorReporter;Lorg/acra/p;)V

    invoke-virtual {v0}, Lorg/acra/m;->start()V

    :cond_7
    sget-object v0, Lorg/acra/ReportingInteractionMode;->DIALOG:Lorg/acra/ReportingInteractionMode;

    if-ne v6, v0, :cond_c

    iget-object v0, p0, Lorg/acra/ErrorReporter;->d:Landroid/content/SharedPreferences;

    const-string v1, "acra.alwaysaccept"

    invoke-interface {v0, v1, v8}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_c

    move v3, v9

    :goto_5
    new-instance v0, Lorg/acra/n;

    move-object v1, p0

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lorg/acra/n;-><init>(Lorg/acra/ErrorReporter;Lorg/acra/ad;ZLjava/lang/String;Lorg/acra/o;)V

    invoke-virtual {v0}, Lorg/acra/n;->start()V

    goto/16 :goto_0

    :catch_0
    move-exception v0

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to initlize "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lorg/acra/ErrorReporter;->l:Lorg/acra/q;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " from #handleException"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    :cond_8
    sget-object v0, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v1

    invoke-virtual {v1}, Lorg/acra/b;->q()Lorg/acra/ReportingInteractionMode;

    move-result-object v1

    sget-object v2, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    if-eq v1, v2, :cond_d

    move-object v6, v0

    move v7, v9

    goto/16 :goto_2

    :cond_9
    move v10, v9

    goto/16 :goto_3

    :cond_a
    sget-object v0, Lorg/acra/ReportingInteractionMode;->NOTIFICATION:Lorg/acra/ReportingInteractionMode;

    if-ne v6, v0, :cond_b

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Creating Notification."

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0, v4, p1}, Lorg/acra/ErrorReporter;->b(Ljava/lang/String;Lorg/acra/o;)V

    :cond_b
    move-object v2, v11

    goto :goto_4

    :cond_c
    move v3, v8

    goto :goto_5

    :cond_d
    move-object v6, v0

    move v7, v8

    goto/16 :goto_2
.end method

.method private a(ZZI)V
    .locals 8

    new-instance v0, Lorg/acra/g;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-direct {v0, v1}, Lorg/acra/g;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lorg/acra/g;->a()[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    const/4 v0, 0x0

    :goto_0
    array-length v2, v1

    sub-int/2addr v2, p3

    if-lt v0, v2, :cond_0

    return-void

    :cond_0
    aget-object v2, v1, v0

    iget-object v3, p0, Lorg/acra/ErrorReporter;->g:Lorg/acra/f;

    invoke-virtual {v3, v2}, Lorg/acra/f;->b(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    if-nez p1, :cond_2

    :cond_1
    if-nez v3, :cond_3

    if-eqz p2, :cond_3

    :cond_2
    new-instance v3, Ljava/io/File;

    iget-object v4, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v4}, Landroid/app/Application;->getFilesDir()Ljava/io/File;

    move-result-object v4

    invoke-direct {v3, v4, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    sget-object v4, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v5, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Deleting file "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v4, v5, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    move-result v2

    if-nez v2, :cond_3

    sget-object v2, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v4, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Could not delete report : "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v4, v3}, Lorg/acra/d/a;->e(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method

.method private a([Ljava/lang/String;)Z
    .locals 5

    const/4 v0, 0x0

    array-length v2, p1

    move v1, v0

    :goto_0
    if-lt v1, v2, :cond_1

    const/4 v0, 0x1

    :cond_0
    return v0

    :cond_1
    aget-object v3, p1, v1

    iget-object v4, p0, Lorg/acra/ErrorReporter;->g:Lorg/acra/f;

    invoke-virtual {v4, v3}, Lorg/acra/f;->b(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0
.end method

.method private b(Ljava/lang/String;Lorg/acra/o;)V
    .locals 5

    iget-object v0, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    const-string v1, "notification"

    invoke-virtual {v0, v1}, Landroid/app/Application;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-interface {v0}, Lorg/acra/a/a;->z()I

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-interface {v0}, Lorg/acra/a/a;->B()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/app/Application;->getText(I)Ljava/lang/CharSequence;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Creating Notification for "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0, p1, p2}, Lorg/acra/ErrorReporter;->a(Ljava/lang/String;Lorg/acra/o;)Landroid/content/Intent;

    move-result-object v1

    iget-object v2, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    sget v3, Lorg/acra/ErrorReporter;->m:I

    add-int/lit8 v4, v3, 0x1

    sput v4, Lorg/acra/ErrorReporter;->m:I

    const/high16 v4, 0x8000000

    invoke-static {v2, v3, v1, v4}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-interface {v0}, Lorg/acra/a/a;->C()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/app/Application;->getText(I)Ljava/lang/CharSequence;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-interface {v0}, Lorg/acra/a/a;->A()I

    move-result v0

    invoke-virtual {v1, v0}, Landroid/app/Application;->getText(I)Ljava/lang/CharSequence;

    return-void
.end method

.method static synthetic b(Lorg/acra/ErrorReporter;)Z
    .locals 1

    iget-boolean v0, p0, Lorg/acra/ErrorReporter;->j:Z

    return v0
.end method


# virtual methods
.method a(ZZ)Lorg/acra/ad;
    .locals 3

    new-instance v0, Lorg/acra/ad;

    iget-object v1, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    iget-object v2, p0, Lorg/acra/ErrorReporter;->e:Ljava/util/List;

    invoke-direct {v0, v1, v2, p1, p2}, Lorg/acra/ad;-><init>(Landroid/content/Context;Ljava/util/List;ZZ)V

    invoke-virtual {v0}, Lorg/acra/ad;->start()V

    return-object v0
.end method

.method public a()V
    .locals 1

    iget-object v0, p0, Lorg/acra/ErrorReporter;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    return-void
.end method

.method public a(Lorg/acra/sender/b;)V
    .locals 1

    iget-object v0, p0, Lorg/acra/ErrorReporter;->e:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public a(Z)V
    .locals 4

    iget-boolean v0, p0, Lorg/acra/ErrorReporter;->a:Z

    if-nez v0, :cond_0

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "ACRA 4.7.0+ requires Froyo or greater. ACRA is disabled and will NOT catch crashes or send messages."

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void

    :cond_0
    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v0, "ACRA is "

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-eqz p1, :cond_1

    const-string v0, "enabled"

    :goto_1
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v3, " for "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;)I

    iput-boolean p1, p0, Lorg/acra/ErrorReporter;->b:Z

    goto :goto_0

    :cond_1
    const-string v0, "disabled"

    goto :goto_1
.end method

.method public addCustomData(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lorg/acra/ErrorReporter;->f:Lorg/acra/b/e;

    invoke-virtual {v0, p1, p2}, Lorg/acra/b/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    return-void
.end method

.method b()V
    .locals 2

    const/4 v1, 0x1

    const/4 v0, 0x0

    invoke-direct {p0, v1, v1, v0}, Lorg/acra/ErrorReporter;->a(ZZI)V

    return-void
.end method

.method public b(Lorg/acra/sender/b;)V
    .locals 0

    invoke-virtual {p0}, Lorg/acra/ErrorReporter;->a()V

    invoke-virtual {p0, p1}, Lorg/acra/ErrorReporter;->a(Lorg/acra/sender/b;)V

    return-void
.end method

.method b(Z)V
    .locals 3

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    move v0, v1

    :goto_0
    invoke-direct {p0, v2, v1, v0}, Lorg/acra/ErrorReporter;->a(ZZI)V

    return-void

    :cond_0
    move v0, v2

    goto :goto_0
.end method

.method public c()V
    .locals 8

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/b;->h()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lorg/acra/ErrorReporter;->d:Landroid/content/SharedPreferences;

    const-string v3, "acra.lastVersionNr"

    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    int-to-long v4, v0

    new-instance v0, Lorg/acra/e/f;

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-direct {v0, v3}, Lorg/acra/e/f;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lorg/acra/e/f;->a()Landroid/content/pm/PackageInfo;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v0, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v6, v0

    cmp-long v0, v6, v4

    if-lez v0, :cond_7

    move v0, v1

    :goto_0
    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lorg/acra/ErrorReporter;->b()V

    :cond_0
    iget-object v0, p0, Lorg/acra/ErrorReporter;->d:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v4, "acra.lastVersionNr"

    iget v3, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-interface {v0, v4, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_1
    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/b;->q()Lorg/acra/ReportingInteractionMode;

    move-result-object v0

    sget-object v3, Lorg/acra/ReportingInteractionMode;->NOTIFICATION:Lorg/acra/ReportingInteractionMode;

    if-eq v0, v3, :cond_2

    sget-object v3, Lorg/acra/ReportingInteractionMode;->DIALOG:Lorg/acra/ReportingInteractionMode;

    if-ne v0, v3, :cond_3

    :cond_2
    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v3

    invoke-virtual {v3}, Lorg/acra/b;->g()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {p0, v1}, Lorg/acra/ErrorReporter;->b(Z)V

    :cond_3
    new-instance v3, Lorg/acra/g;

    iget-object v4, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-direct {v3, v4}, Lorg/acra/g;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3}, Lorg/acra/g;->a()[Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_6

    array-length v4, v3

    if-lez v4, :cond_6

    invoke-direct {p0, v3}, Lorg/acra/ErrorReporter;->a([Ljava/lang/String;)Z

    move-result v3

    sget-object v4, Lorg/acra/ReportingInteractionMode;->SILENT:Lorg/acra/ReportingInteractionMode;

    if-eq v0, v4, :cond_4

    sget-object v4, Lorg/acra/ReportingInteractionMode;->TOAST:Lorg/acra/ReportingInteractionMode;

    if-eq v0, v4, :cond_4

    if-eqz v3, :cond_6

    sget-object v4, Lorg/acra/ReportingInteractionMode;->NOTIFICATION:Lorg/acra/ReportingInteractionMode;

    if-eq v0, v4, :cond_4

    sget-object v4, Lorg/acra/ReportingInteractionMode;->DIALOG:Lorg/acra/ReportingInteractionMode;

    if-ne v0, v4, :cond_6

    :cond_4
    sget-object v4, Lorg/acra/ReportingInteractionMode;->TOAST:Lorg/acra/ReportingInteractionMode;

    if-ne v0, v4, :cond_5

    if-nez v3, :cond_5

    iget-object v0, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v3

    invoke-virtual {v3}, Lorg/acra/b;->D()I

    move-result v3

    invoke-static {v0, v3, v1}, Lorg/acra/e/h;->a(Landroid/content/Context;II)V

    :cond_5
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v3, "About to start ReportSenderWorker from #checkReportOnApplicationStart"

    invoke-interface {v0, v1, v3}, Lorg/acra/d/a;->a(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0, v2, v2}, Lorg/acra/ErrorReporter;->a(ZZ)Lorg/acra/ad;

    :cond_6
    return-void

    :cond_7
    move v0, v2

    goto :goto_0
.end method

.method public d()Lorg/acra/o;
    .locals 1

    new-instance v0, Lorg/acra/o;

    invoke-direct {v0, p0}, Lorg/acra/o;-><init>(Lorg/acra/ErrorReporter;)V

    return-object v0
.end method

.method public e()V
    .locals 5

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v0

    invoke-static {}, Lorg/acra/ACRA;->getApplication()Landroid/app/Application;

    move-result-object v1

    invoke-virtual {p0}, Lorg/acra/ErrorReporter;->a()V

    const-string v2, ""

    invoke-interface {v0}, Lorg/acra/a/a;->p()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v4, " reports will be sent by email (if accepted by user)."

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v0, v2, v3}, Lorg/acra/d/a;->d(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lorg/acra/sender/a;

    invoke-direct {v0, v1}, Lorg/acra/sender/a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0, v0}, Lorg/acra/ErrorReporter;->b(Lorg/acra/sender/b;)V

    :cond_0
    :goto_0
    return-void

    :cond_1
    new-instance v2, Lorg/acra/e/f;

    invoke-direct {v2, v1}, Lorg/acra/e/f;-><init>(Landroid/content/Context;)V

    const-string v3, "android.permission.INTERNET"

    invoke-virtual {v2, v3}, Lorg/acra/e/f;->a(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v1, " should be granted permission "

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "android.permission.INTERNET"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, " if you want your crash reports to be sent. If you don\'t want to add this permission to your application you can also enable sending reports by email. If this is your will then provide your email address in @ReportsCrashes(mailTo=\"your.account@domain.com\""

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v2, v1}, Lorg/acra/d/a;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_2
    invoke-interface {v0}, Lorg/acra/a/a;->k()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v1, ""

    invoke-interface {v0}, Lorg/acra/a/a;->k()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lorg/acra/sender/HttpSender;

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v1

    invoke-virtual {v1}, Lorg/acra/b;->Q()Lorg/acra/sender/HttpSender$Method;

    move-result-object v1

    invoke-static {}, Lorg/acra/ACRA;->getConfig()Lorg/acra/b;

    move-result-object v2

    invoke-virtual {v2}, Lorg/acra/b;->R()Lorg/acra/sender/HttpSender$Type;

    move-result-object v2

    const/4 v3, 0x0

    invoke-direct {v0, v1, v2, v3}, Lorg/acra/sender/HttpSender;-><init>(Lorg/acra/sender/HttpSender$Method;Lorg/acra/sender/HttpSender$Type;Ljava/util/Map;)V

    invoke-virtual {p0, v0}, Lorg/acra/ErrorReporter;->b(Lorg/acra/sender/b;)V

    goto :goto_0
.end method

.method public handleSilentException(Ljava/lang/Throwable;)V
    .locals 3

    iget-boolean v0, p0, Lorg/acra/ErrorReporter;->b:Z

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lorg/acra/ErrorReporter;->d()Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/acra/o;->a(Ljava/lang/Throwable;)Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/o;->a()Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/o;->c()V

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "ACRA sent Silent report."

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void

    :cond_0
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "ACRA is disabled. Silent report not sent."

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0
.end method

.method public uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V
    .locals 4

    :try_start_0
    iget-boolean v0, p0, Lorg/acra/ErrorReporter;->b:Z

    if-nez v0, :cond_2

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    if-eqz v0, :cond_1

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ACRA is disabled for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " - forwarding uncaught Exception on to default ExceptionHandler"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    return-void

    :cond_1
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ACRA is disabled for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " - no default ExceptionHandler"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->e(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ACRA caught a "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " for "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2, p2}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_0
    .catch Ljava/lang/Throwable; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lorg/acra/ErrorReporter;->h:Ljava/lang/Thread$UncaughtExceptionHandler;

    invoke-interface {v0, p1, p2}, Ljava/lang/Thread$UncaughtExceptionHandler;->uncaughtException(Ljava/lang/Thread;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_2
    :try_start_1
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ACRA caught a "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, " for "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, Lorg/acra/ErrorReporter;->c:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2, p2}, Lorg/acra/d/a;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Building report"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lorg/acra/ErrorReporter;->d()Lorg/acra/o;

    move-result-object v0

    invoke-static {v0, p1}, Lorg/acra/o;->a(Lorg/acra/o;Ljava/lang/Thread;)Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0, p2}, Lorg/acra/o;->a(Ljava/lang/Throwable;)Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/o;->b()Lorg/acra/o;

    move-result-object v0

    invoke-virtual {v0}, Lorg/acra/o;->c()V
    :try_end_1
    .catch Ljava/lang/Throwable; {:try_start_1 .. :try_end_1} :catch_0

    goto/16 :goto_0
.end method
