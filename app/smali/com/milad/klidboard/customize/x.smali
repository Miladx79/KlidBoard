.class Lcom/milad/klidboard/customize/x;
.super Ljava/lang/Object;
.source "SizeChanger.java"

# interfaces
.implements Landroid/widget/SeekBar$OnSeekBarChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/SizeChanger;

.field private final synthetic b:Landroid/widget/SeekBar;

.field private final synthetic c:Landroid/widget/TextView;

.field private final synthetic d:Landroid/widget/TextView;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/SeekBar;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/x;->a:Lcom/milad/klidboard/customize/SizeChanger;

    iput-object p2, p0, Lcom/milad/klidboard/customize/x;->b:Landroid/widget/SeekBar;

    iput-object p3, p0, Lcom/milad/klidboard/customize/x;->c:Landroid/widget/TextView;

    iput-object p4, p0, Lcom/milad/klidboard/customize/x;->d:Landroid/widget/TextView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onProgressChanged(Landroid/widget/SeekBar;IZ)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/customize/x;->b:Landroid/widget/SeekBar;

    if-ne p1, v0, :cond_0

    iget-object v0, p0, Lcom/milad/klidboard/customize/x;->a:Lcom/milad/klidboard/customize/SizeChanger;

    add-int/lit8 v1, p2, 0x14

    invoke-static {v0, v1}, Lcom/milad/klidboard/customize/SizeChanger;->a(Lcom/milad/klidboard/customize/SizeChanger;I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/x;->c:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    add-int/lit8 v2, p2, 0x14

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v2, "%"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_0
    return-void

    :cond_0
    iget-object v0, p0, Lcom/milad/klidboard/customize/x;->a:Lcom/milad/klidboard/customize/SizeChanger;

    add-int/lit8 v1, p2, 0x14

    invoke-static {v0, v1}, Lcom/milad/klidboard/customize/SizeChanger;->b(Lcom/milad/klidboard/customize/SizeChanger;I)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/x;->d:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    add-int/lit8 v2, p2, 0x14

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v2, "%"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_0
.end method

.method public onStartTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method

.method public onStopTrackingTouch(Landroid/widget/SeekBar;)V
    .locals 0

    return-void
.end method
