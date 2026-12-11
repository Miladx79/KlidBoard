.class Lcom/milad/klidboard/x;
.super Ljava/lang/Object;
.source "PopUpControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/PopUpControl;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/PopUpControl;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/x;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    # KlidBoard-milad: modern Telegram-style emoji panel
    iget-object v0, p0, Lcom/milad/klidboard/x;->a:Lcom/milad/klidboard/PopUpControl;

    invoke-static {v0}, Lcom/milad/klidboard/modern/ModernEmojiPanel;->show(Landroid/view/View;)V

    return-void
.end method
