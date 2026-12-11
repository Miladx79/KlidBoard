.class Lcom/milad/klidboard/customize/aa;
.super Ljava/lang/Object;
.source "SizeChanger.java"

# interfaces
.implements Landroid/widget/CompoundButton$OnCheckedChangeListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/customize/SizeChanger;

.field private final synthetic b:Landroid/widget/SeekBar;

.field private final synthetic c:Landroid/widget/SeekBar;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/customize/SizeChanger;Landroid/widget/SeekBar;Landroid/widget/SeekBar;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/customize/aa;->a:Lcom/milad/klidboard/customize/SizeChanger;

    iput-object p2, p0, Lcom/milad/klidboard/customize/aa;->b:Landroid/widget/SeekBar;

    iput-object p3, p0, Lcom/milad/klidboard/customize/aa;->c:Landroid/widget/SeekBar;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCheckedChanged(Landroid/widget/CompoundButton;Z)V
    .locals 1

    iget-object v0, p0, Lcom/milad/klidboard/customize/aa;->b:Landroid/widget/SeekBar;

    invoke-virtual {v0, p2}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/aa;->c:Landroid/widget/SeekBar;

    invoke-virtual {v0, p2}, Landroid/widget/SeekBar;->setEnabled(Z)V

    iget-object v0, p0, Lcom/milad/klidboard/customize/aa;->a:Lcom/milad/klidboard/customize/SizeChanger;

    invoke-static {v0, p2}, Lcom/milad/klidboard/customize/SizeChanger;->a(Lcom/milad/klidboard/customize/SizeChanger;Z)V

    return-void
.end method
