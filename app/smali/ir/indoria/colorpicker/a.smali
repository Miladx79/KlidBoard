.class Lir/indoria/colorpicker/a;
.super Ljava/lang/Object;
.source "HexEdit.java"


# direct methods
.method public static a(Landroid/widget/EditText;Lir/indoria/colorpicker/c;)V
    .locals 1

    new-instance v0, Lir/indoria/colorpicker/b;

    invoke-direct {v0, p0, p1}, Lir/indoria/colorpicker/b;-><init>(Landroid/widget/EditText;Lir/indoria/colorpicker/c;)V

    invoke-virtual {p0, v0}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    invoke-virtual {p1, v0}, Lir/indoria/colorpicker/c;->a(Lir/indoria/colorpicker/d;)V

    return-void
.end method
