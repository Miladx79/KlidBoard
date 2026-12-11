.class final Landroid/support/v4/app/bo;
.super Ljava/lang/Object;
.source "JobIntentService.java"

# interfaces
.implements Landroid/support/v4/app/bp;


# instance fields
.field final a:Landroid/content/Intent;

.field final b:I

.field final synthetic c:Landroid/support/v4/app/bk;


# direct methods
.method constructor <init>(Landroid/support/v4/app/bk;Landroid/content/Intent;I)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/bo;->c:Landroid/support/v4/app/bk;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroid/support/v4/app/bo;->a:Landroid/content/Intent;

    iput p3, p0, Landroid/support/v4/app/bo;->b:I

    return-void
.end method


# virtual methods
.method public a()Landroid/content/Intent;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/bo;->a:Landroid/content/Intent;

    return-object v0
.end method

.method public b()V
    .locals 2

    iget-object v0, p0, Landroid/support/v4/app/bo;->c:Landroid/support/v4/app/bk;

    iget v1, p0, Landroid/support/v4/app/bo;->b:I

    invoke-virtual {v0, v1}, Landroid/support/v4/app/bk;->stopSelf(I)V

    return-void
.end method
