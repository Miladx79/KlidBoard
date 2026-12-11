.class public Lcom/milad/klidboard/customize/q;
.super Ljava/lang/Object;
.source "FontRes.java"


# instance fields
.field public a:[Ljava/lang/String;

.field public b:[Ljava/lang/String;

.field private c:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 8

    const/4 v7, 0x4

    const/4 v6, 0x3

    const/4 v5, 0x2

    const/4 v4, 0x1

    const/4 v3, 0x0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0xa

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "\u0641\u0648\u0646\u062a \u0627\u0633\u062a\u0627\u0646\u062f\u0627\u0631\u062f \u062f\u0633\u062a\u06af\u0627\u0647 \u0634\u0645\u0627"

    aput-object v1, v0, v3

    const-string v1, "\u0641\u0648\u0646\u062a \u0646\u0633\u062e (\u067e\u06cc\u0634\u0641\u0631\u0636 \u0627\u0646\u062f\u0631\u0648\u06cc\u062f)"

    aput-object v1, v0, v4

    const-string v1, "\u0641\u0648\u0646\u062a \u06cc\u06a9\u0627\u0646"

    aput-object v1, v0, v5

    const-string v1, "\u0641\u0648\u0646\u062a \u0631\u0648\u06cc\u0627"

    aput-object v1, v0, v6

    const-string v1, "\u0641\u0648\u0646\u062a \u0646\u0627\u0632\u0646\u06cc\u0646"

    aput-object v1, v0, v7

    const/4 v1, 0x5

    const-string v2, "\u0641\u0648\u0646\u062a \u062a\u0628\u0633\u0645"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "\u0641\u0648\u0646\u062a \u06a9\u0648\u062f\u06a9"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "\u0641\u0648\u0646\u062a \u062a\u06cc\u062a\u0631"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "\u0641\u0648\u0646\u062a \u062f\u0633\u062a \u0646\u0648\u06cc\u0633"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "\u0641\u0648\u0646\u062a \u0645\u0647\u0631"

    aput-object v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/customize/q;->a:[Ljava/lang/String;

    const/16 v0, 0xa

    new-array v0, v0, [Ljava/lang/String;

    const-string v1, "0"

    aput-object v1, v0, v3

    const-string v1, "naskh"

    aput-object v1, v0, v4

    const-string v1, "yekan"

    aput-object v1, v0, v5

    const-string v1, "roya"

    aput-object v1, v0, v6

    const-string v1, "nazanin"

    aput-object v1, v0, v7

    const/4 v1, 0x5

    const-string v2, "tabssom"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "koodak"

    aput-object v2, v0, v1

    const/4 v1, 0x7

    const-string v2, "titr"

    aput-object v2, v0, v1

    const/16 v1, 0x8

    const-string v2, "danstevis"

    aput-object v2, v0, v1

    const/16 v1, 0x9

    const-string v2, "mehr"

    aput-object v2, v0, v1

    iput-object v0, p0, Lcom/milad/klidboard/customize/q;->b:[Ljava/lang/String;

    iput-object p1, p0, Lcom/milad/klidboard/customize/q;->c:Landroid/content/Context;

    invoke-static {p0}, Lcom/milad/klidboard/modern/ModernFonts;->extend(Lcom/milad/klidboard/customize/q;)V

    return-void
.end method


# virtual methods
.method public a(I)Landroid/graphics/Typeface;
    .locals 3

    if-nez p1, :cond_0

    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    :goto_0
    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/q;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "fonts/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/milad/klidboard/customize/q;->b:[Ljava/lang/String;

    aget-object v2, v2, p1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".ttf"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v0

    goto :goto_0
.end method

.method public a(Landroid/view/View;I)V
    .locals 3

    if-nez p2, :cond_0

    check-cast p1, Landroid/widget/TextView;

    sget-object v0, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/q;->c:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "fonts/"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/milad/klidboard/customize/q;->b:[Ljava/lang/String;

    aget-object v2, v2, p2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, ".ttf"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/graphics/Typeface;->createFromAsset(Landroid/content/res/AssetManager;Ljava/lang/String;)Landroid/graphics/Typeface;

    move-result-object v0

    check-cast p1, Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    goto :goto_0
.end method
