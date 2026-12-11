.class public Landroid/support/v4/app/x;
.super Ljava/lang/Object;
.source "FragmentController.java"


# instance fields
.field private final a:Landroid/support/v4/app/y;


# direct methods
.method private constructor <init>(Landroid/support/v4/app/y;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    return-void
.end method

.method public static final a(Landroid/support/v4/app/y;)Landroid/support/v4/app/x;
    .locals 1

    new-instance v0, Landroid/support/v4/app/x;

    invoke-direct {v0, p0}, Landroid/support/v4/app/x;-><init>(Landroid/support/v4/app/y;)V

    return-object v0
.end method


# virtual methods
.method public a(Ljava/lang/String;)Landroid/support/v4/app/Fragment;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->b(Ljava/lang/String;)Landroid/support/v4/app/Fragment;

    move-result-object v0

    return-object v0
.end method

.method public a()Landroid/support/v4/app/z;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0}, Landroid/support/v4/app/y;->i()Landroid/support/v4/app/ac;

    move-result-object v0

    return-object v0
.end method

.method public a(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/support/v4/app/ac;->onCreateView(Landroid/view/View;Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public a(Landroid/content/res/Configuration;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->a(Landroid/content/res/Configuration;)V

    return-void
.end method

.method public a(Landroid/os/Parcelable;Landroid/support/v4/app/aq;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1, p2}, Landroid/support/v4/app/ac;->a(Landroid/os/Parcelable;Landroid/support/v4/app/aq;)V

    return-void
.end method

.method public a(Landroid/support/v4/app/Fragment;)V
    .locals 3

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    iget-object v1, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v2, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0, v1, v2, p1}, Landroid/support/v4/app/ac;->a(Landroid/support/v4/app/y;Landroid/support/v4/app/w;Landroid/support/v4/app/Fragment;)V

    return-void
.end method

.method public a(Landroid/support/v4/d/p;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/y;->a(Landroid/support/v4/d/p;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/support/v4/app/y;->b(Ljava/lang/String;Ljava/io/FileDescriptor;Ljava/io/PrintWriter;[Ljava/lang/String;)V

    return-void
.end method

.method public a(Z)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->a(Z)V

    return-void
.end method

.method public a(Landroid/view/Menu;)Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->a(Landroid/view/Menu;)Z

    move-result v0

    return v0
.end method

.method public a(Landroid/view/Menu;Landroid/view/MenuInflater;)Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1, p2}, Landroid/support/v4/app/ac;->a(Landroid/view/Menu;Landroid/view/MenuInflater;)Z

    move-result v0

    return v0
.end method

.method public a(Landroid/view/MenuItem;)Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->a(Landroid/view/MenuItem;)Z

    move-result v0

    return v0
.end method

.method public b()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->l()V

    return-void
.end method

.method public b(Landroid/view/Menu;)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->b(Landroid/view/Menu;)V

    return-void
.end method

.method public b(Z)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->b(Z)V

    return-void
.end method

.method public b(Landroid/view/MenuItem;)Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/ac;->b(Landroid/view/MenuItem;)Z

    move-result v0

    return v0
.end method

.method public c()Landroid/os/Parcelable;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->k()Landroid/os/Parcelable;

    move-result-object v0

    return-object v0
.end method

.method public c(Z)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0, p1}, Landroid/support/v4/app/y;->a(Z)V

    return-void
.end method

.method public d()Landroid/support/v4/app/aq;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->i()Landroid/support/v4/app/aq;

    move-result-object v0

    return-object v0
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->m()V

    return-void
.end method

.method public f()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->n()V

    return-void
.end method

.method public g()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->o()V

    return-void
.end method

.method public h()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->p()V

    return-void
.end method

.method public i()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->q()V

    return-void
.end method

.method public j()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->r()V

    return-void
.end method

.method public k()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->s()V

    return-void
.end method

.method public l()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->u()V

    return-void
.end method

.method public m()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->v()V

    return-void
.end method

.method public n()Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    iget-object v0, v0, Landroid/support/v4/app/y;->d:Landroid/support/v4/app/ac;

    invoke-virtual {v0}, Landroid/support/v4/app/ac;->f()Z

    move-result v0

    return v0
.end method

.method public o()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0}, Landroid/support/v4/app/y;->k()V

    return-void
.end method

.method public p()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0}, Landroid/support/v4/app/y;->l()V

    return-void
.end method

.method public q()V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0}, Landroid/support/v4/app/y;->m()V

    return-void
.end method

.method public r()Landroid/support/v4/d/p;
    .locals 1

    iget-object v0, p0, Landroid/support/v4/app/x;->a:Landroid/support/v4/app/y;

    invoke-virtual {v0}, Landroid/support/v4/app/y;->n()Landroid/support/v4/d/p;

    move-result-object v0

    return-object v0
.end method
