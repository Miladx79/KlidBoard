.class public Lcom/milad/klidboard/ApplicationLoader;
.super Landroid/app/Application;
.source "ApplicationLoader.java"


# annotations
.annotation runtime Lorg/acra/a/a;
    D = 0x7f070034
    p = "klidboardreport@gmail.com"
    q = .enum Lorg/acra/ReportingInteractionMode;->DIALOG:Lorg/acra/ReportingInteractionMode;
    t = 0x7f070037
    w = 0x7f070038
    x = 0x7f070036
    y = 0x7f070035
.end annotation


# static fields
.field public static volatile a:Landroid/content/Context;


# direct methods

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method


# virtual methods

.method public onCreate()V
    .locals 1

    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    invoke-virtual {p0}, Lcom/milad/klidboard/ApplicationLoader;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    sput-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    invoke-static {p0}, Lcom/milad/klidboard/modern/Modern;->onAppCreate(Landroid/app/Application;)V

    return-void
.end method
