.class public final Lcom/google/a/a/a/a/i;
.super Lcom/google/a/a/a/s;
.source "NetHttpTransport.java"


# static fields
.field private static final b:[Ljava/lang/String;


# instance fields
.field private final c:Lcom/google/a/a/a/a/a;

.field private final d:Ljavax/net/ssl/SSLSocketFactory;

.field private final e:Ljavax/net/ssl/HostnameVerifier;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x7

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "DELETE"

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "GET"

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "HEAD"

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "OPTIONS"

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "POST"

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "PUT"

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "TRACE"

    aput-object v2, v0, v1

    sput-object v0, Lcom/google/a/a/a/a/i;->b:[Ljava/lang/String;

    sget-object v0, Lcom/google/a/a/a/a/i;->b:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->sort([Ljava/lang/Object;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v1, 0x0

    move-object v0, v1

    check-cast v0, Lcom/google/a/a/a/a/a;

    invoke-direct {p0, v0, v1, v1}, Lcom/google/a/a/a/a/i;-><init>(Lcom/google/a/a/a/a/a;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;)V

    return-void
.end method

.method constructor <init>(Lcom/google/a/a/a/a/a;Ljavax/net/ssl/SSLSocketFactory;Ljavax/net/ssl/HostnameVerifier;)V
    .locals 1

    invoke-direct {p0}, Lcom/google/a/a/a/s;-><init>()V

    invoke-direct {p0, p1}, Lcom/google/a/a/a/a/i;->a(Lcom/google/a/a/a/a/a;)Lcom/google/a/a/a/a/a;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/a/i;->c:Lcom/google/a/a/a/a/a;

    iput-object p2, p0, Lcom/google/a/a/a/a/i;->d:Ljavax/net/ssl/SSLSocketFactory;

    iput-object p3, p0, Lcom/google/a/a/a/a/i;->e:Ljavax/net/ssl/HostnameVerifier;

    return-void
.end method

.method private a(Lcom/google/a/a/a/a/a;)Lcom/google/a/a/a/a/a;
    .locals 1

    if-nez p1, :cond_0

    const-string v0, "com.google.api.client.should_use_proxy"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance p1, Lcom/google/a/a/a/a/b;

    invoke-static {}, Lcom/google/a/a/a/a/i;->c()Ljava/net/Proxy;

    move-result-object v0

    invoke-direct {p1, v0}, Lcom/google/a/a/a/a/b;-><init>(Ljava/net/Proxy;)V

    :cond_0
    :goto_0
    return-object p1

    :cond_1
    new-instance p1, Lcom/google/a/a/a/a/b;

    invoke-direct {p1}, Lcom/google/a/a/a/a/b;-><init>()V

    goto :goto_0
.end method

.method private static c()Ljava/net/Proxy;
    .locals 5

    new-instance v0, Ljava/net/Proxy;

    sget-object v1, Ljava/net/Proxy$Type;->HTTP:Ljava/net/Proxy$Type;

    new-instance v2, Ljava/net/InetSocketAddress;

    const-string v3, "https.proxyHost"

    invoke-static {v3}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "https.proxyPort"

    invoke-static {v4}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v4

    invoke-direct {v2, v3, v4}, Ljava/net/InetSocketAddress;-><init>(Ljava/lang/String;I)V

    invoke-direct {v0, v1, v2}, Ljava/net/Proxy;-><init>(Ljava/net/Proxy$Type;Ljava/net/SocketAddress;)V

    return-object v0
.end method


# virtual methods
.method protected synthetic a(Ljava/lang/String;Ljava/lang/String;)Lcom/google/a/a/a/u;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Lcom/google/a/a/a/a/i;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/a/a/a/a/c;

    move-result-object v0

    return-object v0
.end method

.method public a(Ljava/lang/String;)Z
    .locals 1

    sget-object v0, Lcom/google/a/a/a/a/i;->b:[Ljava/lang/String;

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

.method protected b(Ljava/lang/String;Ljava/lang/String;)Lcom/google/a/a/a/a/c;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0, p1}, Lcom/google/a/a/a/a/i;->a(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "HTTP method %s not supported"

    const/4 v2, 0x1

    new-array v2, v2, [Ljava/lang/Object;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    invoke-static {v0, v1, v2}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/google/a/a/a/a/i;->c:Lcom/google/a/a/a/a/a;

    invoke-interface {v1, v0}, Lcom/google/a/a/a/a/a;->a(Ljava/net/URL;)Ljava/net/HttpURLConnection;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    instance-of v0, v1, Ljavax/net/ssl/HttpsURLConnection;

    if-eqz v0, :cond_1

    move-object v0, v1

    check-cast v0, Ljavax/net/ssl/HttpsURLConnection;

    iget-object v2, p0, Lcom/google/a/a/a/a/i;->e:Ljavax/net/ssl/HostnameVerifier;

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/google/a/a/a/a/i;->e:Ljavax/net/ssl/HostnameVerifier;

    invoke-virtual {v0, v2}, Ljavax/net/ssl/HttpsURLConnection;->setHostnameVerifier(Ljavax/net/ssl/HostnameVerifier;)V

    :cond_0
    iget-object v2, p0, Lcom/google/a/a/a/a/i;->d:Ljavax/net/ssl/SSLSocketFactory;

    if-eqz v2, :cond_1

    iget-object v2, p0, Lcom/google/a/a/a/a/i;->d:Ljavax/net/ssl/SSLSocketFactory;

    invoke-virtual {v0, v2}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    :cond_1
    new-instance v0, Lcom/google/a/a/a/a/c;

    invoke-direct {v0, v1}, Lcom/google/a/a/a/a/c;-><init>(Ljava/net/HttpURLConnection;)V

    return-object v0
.end method
