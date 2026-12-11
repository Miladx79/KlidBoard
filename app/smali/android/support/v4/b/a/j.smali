.class Landroid/support/v4/b/a/j;
.super Landroid/support/v4/b/a/g;
.source "DrawableWrapperApi19.java"


# direct methods
.method constructor <init>(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    invoke-direct {p0, p1}, Landroid/support/v4/b/a/g;-><init>(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method constructor <init>(Landroid/support/v4/b/a/h;Landroid/content/res/Resources;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Landroid/support/v4/b/a/g;-><init>(Landroid/support/v4/b/a/h;Landroid/content/res/Resources;)V

    return-void
.end method


# virtual methods
.method a()Landroid/support/v4/b/a/h;
    .locals 3

    new-instance v0, Landroid/support/v4/b/a/k;

    iget-object v1, p0, Landroid/support/v4/b/a/j;->b:Landroid/support/v4/b/a/h;

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroid/support/v4/b/a/k;-><init>(Landroid/support/v4/b/a/h;Landroid/content/res/Resources;)V

    return-object v0
.end method

.method public isAutoMirrored()Z
    .locals 1

    iget-object v0, p0, Landroid/support/v4/b/a/j;->c:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->isAutoMirrored()Z

    move-result v0

    return v0
.end method

.method public setAutoMirrored(Z)V
    .locals 1

    iget-object v0, p0, Landroid/support/v4/b/a/j;->c:Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAutoMirrored(Z)V

    return-void
.end method
