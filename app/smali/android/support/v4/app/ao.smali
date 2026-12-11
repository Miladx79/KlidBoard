.class Landroid/support/v4/app/ao;
.super Ljava/lang/Object;
.source "FragmentManager.java"

# interfaces
.implements Landroid/support/v4/app/an;


# instance fields
.field final a:Ljava/lang/String;

.field final b:I

.field final c:I

.field final synthetic d:Landroid/support/v4/app/ac;


# direct methods
.method constructor <init>(Landroid/support/v4/app/ac;Ljava/lang/String;II)V
    .locals 0

    iput-object p1, p0, Landroid/support/v4/app/ao;->d:Landroid/support/v4/app/ac;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Landroid/support/v4/app/ao;->a:Ljava/lang/String;

    iput p3, p0, Landroid/support/v4/app/ao;->b:I

    iput p4, p0, Landroid/support/v4/app/ao;->c:I

    return-void
.end method


# virtual methods
.method public a(Ljava/util/ArrayList;Ljava/util/ArrayList;)Z
    .locals 6

    iget-object v0, p0, Landroid/support/v4/app/ao;->d:Landroid/support/v4/app/ac;

    iget-object v0, v0, Landroid/support/v4/app/ac;->p:Landroid/support/v4/app/Fragment;

    if-eqz v0, :cond_0

    iget v0, p0, Landroid/support/v4/app/ao;->b:I

    if-gez v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/ao;->a:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Landroid/support/v4/app/ao;->d:Landroid/support/v4/app/ac;

    iget-object v0, v0, Landroid/support/v4/app/ac;->p:Landroid/support/v4/app/Fragment;

    invoke-virtual {v0}, Landroid/support/v4/app/Fragment;->q()Landroid/support/v4/app/z;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/support/v4/app/z;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    return v0

    :cond_0
    iget-object v0, p0, Landroid/support/v4/app/ao;->d:Landroid/support/v4/app/ac;

    iget-object v3, p0, Landroid/support/v4/app/ao;->a:Ljava/lang/String;

    iget v4, p0, Landroid/support/v4/app/ao;->b:I

    iget v5, p0, Landroid/support/v4/app/ao;->c:I

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v5}, Landroid/support/v4/app/ac;->a(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/lang/String;II)Z

    move-result v0

    goto :goto_0
.end method
