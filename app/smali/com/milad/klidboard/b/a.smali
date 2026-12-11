.class public Lcom/milad/klidboard/b/a;
.super Ljava/lang/Object;
.source "ThemeConfig.java"


# instance fields
.field public a:I

.field public b:Z

.field private c:Landroid/content/Context;

.field private d:Landroid/content/SharedPreferences;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/milad/klidboard/b/a;->d:Landroid/content/SharedPreferences;

    iget-object v0, p0, Lcom/milad/klidboard/b/a;->d:Landroid/content/SharedPreferences;

    const-string v1, "theme"

    const-string v2, "8"

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/b/a;->a:I

    invoke-virtual {p0}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v0

    sget-object v1, Lcom/milad/klidboard/b/c;->a:Lcom/milad/klidboard/b/c;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/milad/klidboard/b/a;->b:Z

    return-void

    :cond_0
    const/4 v0, 0x1

    goto :goto_0
.end method


# virtual methods
.method public a()Ljava/util/HashMap;
    .locals 2

    # KlidBoard-modern: new themes 15..20
    iget v0, p0, Lcom/milad/klidboard/b/a;->a:I

    iget-object v1, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v1, v0}, Lcom/milad/klidboard/modern/ModernThemes;->map(Landroid/content/Context;I)Ljava/util/HashMap;

    move-result-object v1

    if-eqz v1, :km_orig

    return-object v1

    :km_orig
    iget v0, p0, Lcom/milad/klidboard/b/a;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/milad/klidboard/b/b;->a()Ljava/util/HashMap;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/milad/klidboard/b/b;->c()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_1
    invoke-static {}, Lcom/milad/klidboard/b/b;->d()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_2
    invoke-static {}, Lcom/milad/klidboard/b/b;->e()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_3
    invoke-static {}, Lcom/milad/klidboard/b/b;->f()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_4
    invoke-static {}, Lcom/milad/klidboard/b/b;->g()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_5
    invoke-static {}, Lcom/milad/klidboard/b/b;->h()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_6
    invoke-static {}, Lcom/milad/klidboard/b/b;->i()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_7
    invoke-static {}, Lcom/milad/klidboard/b/b;->j()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_8
    invoke-static {}, Lcom/milad/klidboard/b/b;->k()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_9
    invoke-static {}, Lcom/milad/klidboard/b/b;->l()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_a
    invoke-static {}, Lcom/milad/klidboard/b/b;->m()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_b
    invoke-static {}, Lcom/milad/klidboard/b/b;->n()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_c
    invoke-static {}, Lcom/milad/klidboard/b/b;->o()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_d
    invoke-static {}, Lcom/milad/klidboard/b/b;->p()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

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
        :pswitch_8
        :pswitch_9
        :pswitch_a
        :pswitch_b
        :pswitch_c
        :pswitch_d
    .end packed-switch
.end method

.method public b()Ljava/util/HashMap;
    .locals 2

    invoke-virtual {p0}, Lcom/milad/klidboard/b/a;->a()Ljava/util/HashMap;

    move-result-object v0

    sget-object v1, Lcom/milad/klidboard/b/c;->a:Lcom/milad/klidboard/b/c;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    invoke-static {}, Lcom/milad/klidboard/b/b;->q()Ljava/util/HashMap;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/milad/klidboard/b/b;->q()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_1
    invoke-static {}, Lcom/milad/klidboard/b/b;->r()Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public c()Ljava/util/HashMap;
    .locals 2

    iget v0, p0, Lcom/milad/klidboard/b/a;->a:I

    const/16 v1, 0xa

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/milad/klidboard/b/d;->c(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    iget v0, p0, Lcom/milad/klidboard/b/a;->a:I

    const/16 v1, 0xb

    if-ne v0, v1, :cond_1

    iget-object v0, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/milad/klidboard/b/d;->d(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :cond_1
    iget v0, p0, Lcom/milad/klidboard/b/a;->a:I

    const/16 v1, 0xc

    if-ne v0, v1, :cond_2

    iget-object v0, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/milad/klidboard/b/d;->e(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :cond_2
    iget-boolean v0, p0, Lcom/milad/klidboard/b/a;->b:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/milad/klidboard/b/d;->a(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lcom/milad/klidboard/b/a;->c:Landroid/content/Context;

    invoke-static {v0}, Lcom/milad/klidboard/b/d;->b(Landroid/content/Context;)Ljava/util/HashMap;

    move-result-object v0

    goto :goto_0
.end method
