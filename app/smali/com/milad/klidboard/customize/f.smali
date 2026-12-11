.class Lcom/milad/klidboard/customize/f;
.super Ljava/lang/Object;
.source "BackgroundChanger.java"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/BackgroundChanger;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/BackgroundChanger;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 3

    const/4 v0, 0x2

    :goto_0
    const/16 v1, 0xa

    if-lt v0, v1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Landroid/widget/CompoundButton;->getId()I

    move-result v1

    iget-object v2, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iget-object v2, v2, Lcom/milad/klidboard/customize/BackgroundChanger;->a:[I

    aget v2, v2, v0

    if-ne v1, v2, :cond_1

    if-eqz p2, :cond_2

    iget-object v1, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    add-int/lit8 v2, v0, 0x1

    iput v2, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iget-object v1, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    add-int/lit8 v2, v0, 0x1

    invoke-static {v1, v2}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    iput v0, v1, Lcom/milad/klidboard/customize/BackgroundChanger;->j:I

    iget-object v1, p0, Lcom/milad/klidboard/customize/f;->a:Lcom/milad/klidboard/customize/BackgroundChanger;

    invoke-static {v1, v0}, Lcom/milad/klidboard/customize/BackgroundChanger;->b(Lcom/milad/klidboard/customize/BackgroundChanger;I)V

    goto :goto_1
.end method
