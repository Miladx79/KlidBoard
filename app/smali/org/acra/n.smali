.class Lorg/acra/n;
.super Ljava/lang/Thread;
.source "ErrorReporter.java"


# instance fields
.field final synthetic a:Lorg/acra/ErrorReporter;

.field private final synthetic b:Lorg/acra/ad;

.field private final synthetic c:Z

.field private final synthetic d:Ljava/lang/String;

.field private final synthetic e:Lorg/acra/o;


# direct methods
.method constructor <init>(Lorg/acra/ErrorReporter;Lorg/acra/ad;ZLjava/lang/String;Lorg/acra/o;)V
    .locals 0

    iput-object p1, p0, Lorg/acra/n;->a:Lorg/acra/ErrorReporter;

    iput-object p2, p0, Lorg/acra/n;->b:Lorg/acra/ad;

    iput-boolean p3, p0, Lorg/acra/n;->c:Z

    iput-object p4, p0, Lorg/acra/n;->d:Ljava/lang/String;

    iput-object p5, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-direct {p0}, Ljava/lang/Thread;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Waiting for Toast"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    iget-object v0, p0, Lorg/acra/n;->a:Lorg/acra/ErrorReporter;

    invoke-static {v0}, Lorg/acra/ErrorReporter;->b(Lorg/acra/ErrorReporter;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Finished waiting for Toast"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/n;->b:Lorg/acra/ad;

    if-eqz v0, :cond_0

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Waiting for Worker"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    iget-object v0, p0, Lorg/acra/n;->b:Lorg/acra/ad;

    invoke-virtual {v0}, Lorg/acra/ad;->isAlive()Z

    move-result v0

    if-nez v0, :cond_4

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v2, "Finished waiting for Worker"

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    iget-boolean v0, p0, Lorg/acra/n;->c:Z

    if-eqz v0, :cond_1

    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Creating CrashReportDialog for "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lorg/acra/n;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/n;->a:Lorg/acra/ErrorReporter;

    iget-object v1, p0, Lorg/acra/n;->d:Ljava/lang/String;

    iget-object v2, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-static {v0, v1, v2}, Lorg/acra/ErrorReporter;->a(Lorg/acra/ErrorReporter;Ljava/lang/String;Lorg/acra/o;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v1, p0, Lorg/acra/n;->a:Lorg/acra/ErrorReporter;

    invoke-static {v1}, Lorg/acra/ErrorReporter;->a(Lorg/acra/ErrorReporter;)Landroid/app/Application;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/app/Application;->startActivity(Landroid/content/Intent;)V

    :cond_1
    sget-object v0, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v1, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Wait for Toast + worker ended. Kill Application ? "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-static {v3}, Lorg/acra/o;->f(Lorg/acra/o;)Z

    move-result v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lorg/acra/d/a;->b(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-static {v0}, Lorg/acra/o;->f(Lorg/acra/o;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lorg/acra/n;->a:Lorg/acra/ErrorReporter;

    iget-object v1, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-static {v1}, Lorg/acra/o;->e(Lorg/acra/o;)Ljava/lang/Thread;

    move-result-object v1

    iget-object v2, p0, Lorg/acra/n;->e:Lorg/acra/o;

    invoke-static {v2}, Lorg/acra/o;->c(Lorg/acra/o;)Ljava/lang/Throwable;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lorg/acra/ErrorReporter;->a(Lorg/acra/ErrorReporter;Ljava/lang/Thread;Ljava/lang/Throwable;)V

    :cond_2
    return-void

    :cond_3
    const-wide/16 v0, 0x64

    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    move-exception v0

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v3, "Error : "

    invoke-interface {v1, v2, v3, v0}, Lorg/acra/d/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto/16 :goto_0

    :cond_4
    const-wide/16 v0, 0x64

    :try_start_1
    invoke-static {v0, v1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_1

    :catch_1
    move-exception v0

    sget-object v1, Lorg/acra/ACRA;->log:Lorg/acra/d/a;

    sget-object v2, Lorg/acra/ACRA;->LOG_TAG:Ljava/lang/String;

    const-string v3, "Error : "

    invoke-interface {v1, v2, v3, v0}, Lorg/acra/d/a;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto/16 :goto_1
.end method
