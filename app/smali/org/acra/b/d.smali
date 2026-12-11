.class public final Lorg/acra/b/d;
.super Ljava/util/EnumMap;
.source "CrashReportData.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-class v0, Lorg/acra/ReportField;

    invoke-direct {p0, v0}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    return-void
.end method


# virtual methods
.method public a(Lorg/acra/ReportField;)Ljava/lang/String;
    .locals 1

    invoke-super {p0, p1}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public a()Lorg/json/JSONObject;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/acra/e/e;
        }
    .end annotation

    invoke-static {p0}, Lorg/acra/e/d;->a(Lorg/acra/b/d;)Lorg/json/JSONObject;

    move-result-object v0

    return-object v0
.end method
