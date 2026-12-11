.class Lcom/milad/klidboard/voice/t;
.super Ljava/lang/Object;
.source "VoiceControl.java"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/voice/s;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/voice/s;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/voice/t;->a:Lcom/milad/klidboard/voice/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    iget-object v0, p0, Lcom/milad/klidboard/voice/t;->a:Lcom/milad/klidboard/voice/s;

    invoke-static {v0}, Lcom/milad/klidboard/voice/s;->a(Lcom/milad/klidboard/voice/s;)Lcom/milad/klidboard/voice/d;

    move-result-object v0

    invoke-static {v0}, Lcom/milad/klidboard/voice/d;->d(Lcom/milad/klidboard/voice/d;)Landroid/widget/ImageView;

    move-result-object v0

    iget-object v1, p0, Lcom/milad/klidboard/voice/t;->a:Lcom/milad/klidboard/voice/s;

    invoke-static {v1}, Lcom/milad/klidboard/voice/s;->a(Lcom/milad/klidboard/voice/s;)Lcom/milad/klidboard/voice/d;

    move-result-object v1

    invoke-static {v1}, Lcom/milad/klidboard/voice/d;->b(Lcom/milad/klidboard/voice/d;)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    return-void
.end method
