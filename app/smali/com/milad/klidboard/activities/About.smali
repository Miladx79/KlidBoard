.class public Lcom/milad/klidboard/activities/About;
.super Landroid/app/Activity;
.source "About.java"


# static fields
.field private static final a:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, ""

    aput-object v2, v0, v1

    sput-object v0, Lcom/milad/klidboard/activities/About;->a:[Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method

.method static synthetic a()[Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/milad/klidboard/activities/About;->a:[Ljava/lang/String;

    return-object v0
.end method


# virtual methods
.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    const/high16 v0, 0x7f030000

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/About;->setContentView(I)V

    const v0, 0x7f0d000d

    invoke-virtual {p0, v0}, Lcom/milad/klidboard/activities/About;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/Button;

    const v1, 0x7f0d000c

    invoke-virtual {p0, v1}, Lcom/milad/klidboard/activities/About;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/Button;

    new-instance v2, Lcom/milad/klidboard/activities/a;

    invoke-direct {v2, p0}, Lcom/milad/klidboard/activities/a;-><init>(Lcom/milad/klidboard/activities/About;)V

    invoke-virtual {v0, v2}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    new-instance v0, Lcom/milad/klidboard/activities/b;

    invoke-direct {v0, p0}, Lcom/milad/klidboard/activities/b;-><init>(Lcom/milad/klidboard/activities/About;)V

    invoke-virtual {v1, v0}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method
