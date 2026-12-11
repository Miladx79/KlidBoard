.class public Lcom/milad/klidboard/aa;
.super Landroid/inputmethodservice/Keyboard$Key;
.source "RKey.java"


# instance fields
.field private a:Z

.field private b:Z

.field private c:Z

.field private d:I


# direct methods
.method public constructor <init>(Landroid/content/res/Resources;Landroid/inputmethodservice/Keyboard$Row;IILandroid/content/res/XmlResourceParser;)V
    .locals 3

    const/4 v2, 0x0

    invoke-direct/range {p0 .. p5}, Landroid/inputmethodservice/Keyboard$Key;-><init>(Landroid/content/res/Resources;Landroid/inputmethodservice/Keyboard$Row;IILandroid/content/res/XmlResourceParser;)V

    const-string v0, "http://schemas.android.com/apk/res-auto"

    const-string v1, "bgc"

    invoke-interface {p5, v0, v1, v2}, Landroid/content/res/XmlResourceParser;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/aa;->a:Z

    const-string v0, "http://schemas.android.com/apk/res-auto"

    const-string v1, "bgnum"

    invoke-interface {p5, v0, v1, v2}, Landroid/content/res/XmlResourceParser;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/aa;->b:Z

    const-string v0, "http://schemas.android.com/apk/res-auto"

    const-string v1, "nhideable"

    invoke-interface {p5, v0, v1, v2}, Landroid/content/res/XmlResourceParser;->getAttributeBooleanValue(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/milad/klidboard/aa;->c:Z

    const-string v0, "http://schemas.android.com/apk/res-auto"

    const-string v1, "pos"

    invoke-interface {p5, v0, v1, v2}, Landroid/content/res/XmlResourceParser;->getAttributeIntValue(Ljava/lang/String;Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lcom/milad/klidboard/aa;->d:I

    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/aa;->a:Z

    return v0
.end method

.method public b()Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/aa;->b:Z

    return v0
.end method

.method public c()Z
    .locals 1

    iget-boolean v0, p0, Lcom/milad/klidboard/aa;->c:Z

    return v0
.end method

.method public d()I
    .locals 1

    iget v0, p0, Lcom/milad/klidboard/aa;->d:I

    return v0
.end method
