.class Lir/indoria/colorpicker/b;
.super Ljava/lang/Object;
.source "HexEdit.java"

# interfaces
.implements Landroid/text/TextWatcher;
.implements Lir/indoria/colorpicker/d;


# instance fields
.field private final synthetic a:Landroid/widget/EditText;

.field private final synthetic b:Lir/indoria/colorpicker/c;


# direct methods
.method constructor <init>(Landroid/widget/EditText;Lir/indoria/colorpicker/c;)V
    .locals 0

    iput-object p1, p0, Lir/indoria/colorpicker/b;->a:Landroid/widget/EditText;

    iput-object p2, p0, Lir/indoria/colorpicker/b;->b:Lir/indoria/colorpicker/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public afterTextChanged(Landroid/text/Editable;)V
    .locals 0

    return-void
.end method

.method public b(Lir/indoria/colorpicker/c;)V
    .locals 4

    iget-object v0, p0, Lir/indoria/colorpicker/b;->a:Landroid/widget/EditText;

    invoke-virtual {v0, p0}, Landroid/widget/EditText;->removeTextChangedListener(Landroid/text/TextWatcher;)V

    const-string v0, "%08x"

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/Object;

    const/4 v2, 0x0

    invoke-virtual {p1}, Lir/indoria/colorpicker/c;->a()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v1, v2

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lir/indoria/colorpicker/b;->a:Landroid/widget/EditText;

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, Lir/indoria/colorpicker/b;->a:Landroid/widget/EditText;

    invoke-virtual {v0, p0}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method public beforeTextChanged(Ljava/lang/CharSequence;III)V
    .locals 0

    return-void
.end method

.method public onTextChanged(Ljava/lang/CharSequence;III)V
    .locals 4

    :try_start_0
    invoke-interface {p1}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x10

    invoke-static {v0, v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;I)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    and-long/2addr v0, v2

    long-to-int v0, v0

    iget-object v1, p0, Lir/indoria/colorpicker/b;->b:Lir/indoria/colorpicker/c;

    invoke-virtual {v1, v0, p0}, Lir/indoria/colorpicker/c;->b(ILir/indoria/colorpicker/d;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-void

    :catch_0
    move-exception v0

    iget-object v0, p0, Lir/indoria/colorpicker/b;->b:Lir/indoria/colorpicker/c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p0}, Lir/indoria/colorpicker/c;->b(ILir/indoria/colorpicker/d;)V

    goto :goto_0
.end method
