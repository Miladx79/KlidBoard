.class Lcom/milad/klidboard/view/a;
.super Ljava/lang/Object;
.source "KlidBoardView.java"


# instance fields
.field final synthetic a:Lcom/milad/klidboard/view/KlidBoardView;


# direct methods
.method constructor <init>(Lcom/milad/klidboard/view/KlidBoardView;)V
    .locals 0

    iput-object p1, p0, Lcom/milad/klidboard/view/a;->a:Lcom/milad/klidboard/view/KlidBoardView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method a(Landroid/inputmethodservice/Keyboard$Key;Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->iconPreview:Landroid/graphics/drawable/Drawable;

    iput-object v0, p1, Landroid/inputmethodservice/Keyboard$Key;->icon:Landroid/graphics/drawable/Drawable;

    iput-object p2, p1, Landroid/inputmethodservice/Keyboard$Key;->label:Ljava/lang/CharSequence;

    return-void
.end method
