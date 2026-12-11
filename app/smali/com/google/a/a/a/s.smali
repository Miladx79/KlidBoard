.class public abstract Lcom/google/a/a/a/s;
.super Ljava/lang/Object;
.source "HttpTransport.java"


# static fields
.field static final a:Ljava/util/logging/Logger;

.field private static final b:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-class v0, Lcom/google/a/a/a/s;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, Lcom/google/a/a/a/s;->a:Ljava/util/logging/Logger;

    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "DELETE"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "GET"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "POST"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "PUT"

    aput-object v2, v0, v1

    sput-object v0, Lcom/google/a/a/a/s;->b:[Ljava/lang/String;

    sget-object v0, Lcom/google/a/a/a/s;->b:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lcom/google/a/a/a/l;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/google/a/a/a/s;->a(Lcom/google/a/a/a/m;)Lcom/google/a/a/a/l;

    move-result-object v0

    return-object v0
.end method

.method public final a(Lcom/google/a/a/a/m;)Lcom/google/a/a/a/l;
    .locals 1

    new-instance v0, Lcom/google/a/a/a/l;

    invoke-direct {v0, p0, p1}, Lcom/google/a/a/a/l;-><init>(Lcom/google/a/a/a/s;Lcom/google/a/a/a/m;)V

    return-object v0
.end method

.method protected abstract a(Ljava/lang/String;Ljava/lang/String;)Lcom/google/a/a/a/u;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public a(Ljava/lang/String;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    sget-object v0, Lcom/google/a/a/a/s;->b:[Ljava/lang/String;

    invoke-static {v0, p1}, Ljava/util/Arrays;->binarySearch([Ljava/lang/Object;Ljava/lang/Object;)I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    :goto_0
    return v0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0
.end method

.method b()Lcom/google/a/a/a/k;
    .locals 2

    new-instance v0, Lcom/google/a/a/a/k;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/a/a/a/k;-><init>(Lcom/google/a/a/a/s;Ljava/lang/String;)V

    return-object v0
.end method
