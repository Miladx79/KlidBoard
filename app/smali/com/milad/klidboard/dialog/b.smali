.class Lcom/milad/klidboard/dialog/b;
.super Ljava/lang/Object;
.source "VolumeMove.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field final synthetic a:Lcom/milad/klidboard/dialog/VolumeMove;

.field private final synthetic b:Landroid/content/SharedPreferences$Editor;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/dialog/VolumeMove;Landroid/content/SharedPreferences$Editor;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/dialog/b;->a:Lcom/milad/klidboard/dialog/VolumeMove;

    iput-object p2, p0, Lcom/milad/klidboard/dialog/b;->b:Landroid/content/SharedPreferences$Editor;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 3

    iget-object v0, p0, Lcom/milad/klidboard/dialog/b;->b:Landroid/content/SharedPreferences$Editor;

    const-string v1, "volumecontrol"

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    iget-object v0, p0, Lcom/milad/klidboard/dialog/b;->b:Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    iget-object v0, p0, Lcom/milad/klidboard/dialog/b;->a:Lcom/milad/klidboard/dialog/VolumeMove;

    invoke-virtual {v0}, Lcom/milad/klidboard/dialog/VolumeMove;->finish()V

    return-void
.end method
