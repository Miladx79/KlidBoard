.class Lcom/milad/klidboard/customize/s;
.super Ljava/lang/Object;
.source "KeyOptim.java"

# interfaces
.implements Landroid/widget/AdapterView$OnItemSelectedListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/KeyOptim;

.field private final synthetic b:Landroid/content/SharedPreferences;

.field private final synthetic c:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/KeyOptim;Landroid/content/SharedPreferences;Landroid/widget/TextView;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/s;->a:Lcom/milad/klidboard/customize/KeyOptim;

    iput-object p2, p0, Lcom/milad/klidboard/customize/s;->b:Landroid/content/SharedPreferences;

    iput-object p3, p0, Lcom/milad/klidboard/customize/s;->c:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onItemSelected(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/customize/s;->b:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "mkeyfont"

    invoke-interface {v0, v1, p3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/customize/s;->c:Landroid/widget/TextView;

    new-instance v1, Lcom/milad/klidboard/customize/q;

    iget-object v2, p0, Lcom/milad/klidboard/customize/s;->a:Lcom/milad/klidboard/customize/KeyOptim;

    invoke-direct {v1, v2}, Lcom/milad/klidboard/customize/q;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1, p3}, Lcom/milad/klidboard/customize/q;->a(I)Landroid/graphics/Typeface;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    return-void
.end method

.method public onNothingSelected(Landroid/widget/AdapterView;)V
    .locals 0

    return-void
.end method
