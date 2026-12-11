.class public final Lir/indoria/colorpicker/R$styleable;
.super Ljava/lang/Object;
.source "R.java"


# static fields
.field public static final ColorPicker:[I

.field public static final ColorPicker_colorpicker_defaultColor:I = 0x2

.field public static final ColorPicker_colorpicker_noneSelectedSummaryText:I = 0x1

.field public static final ColorPicker_colorpicker_selectNoneButtonText:I = 0x0

.field public static final ColorPicker_colorpicker_showAlpha:I = 0x3

.field public static final ColorPicker_colorpicker_showHex:I = 0x4

.field public static final SwatchView:[I

.field public static final SwatchView_radialMargin:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x5

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lir/indoria/colorpicker/R$styleable;->ColorPicker:[I

    const/4 v0, 0x1

    new-array v0, v0, [I

    const/4 v1, 0x0

    const v2, 0x7f010009

    aput v2, v0, v1

    sput-object v0, Lir/indoria/colorpicker/R$styleable;->SwatchView:[I

    return-void

    :array_0
    .array-data 4
        0x7f01000a
        0x7f01000b
        0x7f01000c
        0x7f01000d
        0x7f01000e
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
