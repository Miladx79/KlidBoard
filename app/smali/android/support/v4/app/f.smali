.class final Landroid/support/v4/app/f;
.super Ljava/lang/Object;
.source "BackStackRecord.java"


# instance fields
.field a:I

.field b:Landroid/support/v4/app/Fragment;

.field c:I

.field d:I

.field e:I

.field f:I


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(ILandroid/support/v4/app/Fragment;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroid/support/v4/app/f;->a:I

    iput-object p2, p0, Landroid/support/v4/app/f;->b:Landroid/support/v4/app/Fragment;

    return-void
.end method
