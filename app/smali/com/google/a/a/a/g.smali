.class public Lcom/google/a/a/a/g;
.super Lcom/google/a/a/b/u;
.source "HttpHeaders.java"


# instance fields
.field private c:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "Accept-Encoding"
    .end annotation
.end field

.field private d:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "Authorization"
    .end annotation
.end field

.field private e:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "Content-Type"
    .end annotation
.end field

.field private f:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "If-Modified-Since"
    .end annotation
.end field

.field private g:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "If-Match"
    .end annotation
.end field

.field private h:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "If-None-Match"
    .end annotation
.end field

.field private i:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "If-Unmodified-Since"
    .end annotation
.end field

.field private j:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "If-Range"
    .end annotation
.end field

.field private k:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "Location"
    .end annotation
.end field

.field private l:Ljava/util/List;
    .annotation runtime Lcom/google/a/a/b/z;
        a = "User-Agent"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    sget-object v0, Lcom/google/a/a/b/x;->a:Lcom/google/a/a/b/x;

    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/google/a/a/b/u;-><init>(Ljava/util/EnumSet;)V

    new-instance v0, Ljava/util/ArrayList;

    const-string v1, "gzip"

    invoke-static {v1}, Ljava/util/Collections;->singleton(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/google/a/a/a/g;->c:Ljava/util/List;

    return-void
.end method

.method private static a(Ljava/lang/reflect/Type;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1, p0}, Lcom/google/a/a/b/l;->a(Ljava/util/List;Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v0, p2}, Lcom/google/a/a/b/l;->a(Ljava/lang/reflect/Type;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method private static a(Ljava/lang/Object;)Ljava/lang/String;
    .locals 1

    instance-of v0, p0, Ljava/lang/Enum;

    if-eqz v0, :cond_0

    check-cast p0, Ljava/lang/Enum;

    invoke-static {p0}, Lcom/google/a/a/b/t;->a(Ljava/lang/Enum;)Lcom/google/a/a/b/t;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/a/a/b/t;->b()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_0
.end method

.method static a(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/util/logging/Logger;Lcom/google/a/a/a/u;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-static/range {v0 .. v5}, Lcom/google/a/a/a/g;->a(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/util/logging/Logger;Lcom/google/a/a/a/u;Ljava/io/Writer;)V

    return-void
.end method

.method static a(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Ljava/util/logging/Logger;Lcom/google/a/a/a/u;Ljava/io/Writer;)V
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    new-instance v7, Ljava/util/HashSet;

    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {p0}, Lcom/google/a/a/a/g;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_0
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v7, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v2

    const-string v3, "multiple headers of the same name (headers are case insensitive): %s"

    const/4 v4, 0x1

    new-array v4, v4, [Ljava/lang/Object;

    const/4 v5, 0x0

    aput-object v1, v4, v5

    invoke-static {v2, v3, v4}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/String;[Ljava/lang/Object;)V

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {p0}, Lcom/google/a/a/a/g;->i()Lcom/google/a/a/b/j;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/google/a/a/b/t;->b()Ljava/lang/String;

    move-result-object v4

    :goto_1
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    instance-of v1, v5, Ljava/lang/Iterable;

    if-nez v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    invoke-static {v5}, Lcom/google/a/a/b/am;->a(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_2
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, p3

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move-object v6, p5

    invoke-static/range {v0 .. v6}, Lcom/google/a/a/a/g;->a(Ljava/util/logging/Logger;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Lcom/google/a/a/a/u;Ljava/lang/String;Ljava/lang/Object;Ljava/io/Writer;)V

    goto :goto_2

    :cond_2
    move-object v0, p3

    move-object v1, p1

    move-object v2, p2

    move-object v3, p4

    move-object v6, p5

    invoke-static/range {v0 .. v6}, Lcom/google/a/a/a/g;->a(Ljava/util/logging/Logger;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Lcom/google/a/a/a/u;Ljava/lang/String;Ljava/lang/Object;Ljava/io/Writer;)V

    goto :goto_0

    :cond_3
    if-eqz p5, :cond_4

    invoke-virtual {p5}, Ljava/io/Writer;->flush()V

    :cond_4
    return-void

    :cond_5
    move-object v4, v1

    goto :goto_1
.end method

.method private static a(Ljava/util/logging/Logger;Ljava/lang/StringBuilder;Ljava/lang/StringBuilder;Lcom/google/a/a/a/u;Ljava/lang/String;Ljava/lang/Object;Ljava/io/Writer;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    if-eqz p5, :cond_0

    invoke-static {p5}, Lcom/google/a/a/b/l;->a(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    :goto_0
    return-void

    :cond_1
    invoke-static {p5}, Lcom/google/a/a/a/g;->a(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v0, "Authorization"

    invoke-virtual {v0, p4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "Cookie"

    invoke-virtual {v0, p4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_2
    if-eqz p0, :cond_3

    sget-object v0, Ljava/util/logging/Level;->ALL:Ljava/util/logging/Level;

    invoke-virtual {p0, v0}, Ljava/util/logging/Logger;->isLoggable(Ljava/util/logging/Level;)Z

    move-result v0

    if-nez v0, :cond_7

    :cond_3
    const-string v0, "<Not Logged>"

    :goto_1
    if-eqz p1, :cond_4

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v2, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_4
    if-eqz p2, :cond_5

    const-string v2, " -H \'"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ": "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "\'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_5
    if-eqz p3, :cond_6

    invoke-virtual {p3, p4, v1}, Lcom/google/a/a/a/u;->a(Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    if-eqz p6, :cond_0

    invoke-virtual {p6, p4}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    const-string v0, ": "

    invoke-virtual {p6, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    invoke-virtual {p6, v1}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    const-string v0, "\r\n"

    invoke-virtual {p6, v0}, Ljava/io/Writer;->write(Ljava/lang/String;)V

    goto :goto_0

    :cond_7
    move-object v0, v1

    goto :goto_1
.end method

.method private b(Ljava/util/List;)Ljava/lang/Object;
    .locals 1

    if-nez p1, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    const/4 v0, 0x0

    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    goto :goto_0
.end method

.method private b(Ljava/lang/Object;)Ljava/util/List;
    .locals 1

    if-nez p1, :cond_0

    const/4 v0, 0x0

    :goto_0
    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0
.end method


# virtual methods
.method public a()Lcom/google/a/a/a/g;
    .locals 1

    invoke-super {p0}, Lcom/google/a/a/b/u;->h()Lcom/google/a/a/b/u;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/a/g;

    return-object v0
.end method

.method public a(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/google/a/a/a/g;->a(Ljava/util/List;)Lcom/google/a/a/a/g;

    move-result-object v0

    return-object v0
.end method

.method public a(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-super {p0, p1, p2}, Lcom/google/a/a/b/u;->b(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/a/a/b/u;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/a/g;

    return-object v0
.end method

.method public a(Ljava/util/List;)Lcom/google/a/a/a/g;
    .locals 0

    iput-object p1, p0, Lcom/google/a/a/a/g;->d:Ljava/util/List;

    return-object p0
.end method

.method public final a(Lcom/google/a/a/a/v;Ljava/lang/StringBuilder;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/g;->clear()V

    new-instance v1, Lcom/google/a/a/a/h;

    invoke-direct {v1, p0, p2}, Lcom/google/a/a/a/h;-><init>(Lcom/google/a/a/a/g;Ljava/lang/StringBuilder;)V

    invoke-virtual {p1}, Lcom/google/a/a/a/v;->h()I

    move-result v2

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v2, :cond_0

    invoke-virtual {p1, v0}, Lcom/google/a/a/a/v;->a(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v0}, Lcom/google/a/a/a/v;->b(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v3, v4, v1}, Lcom/google/a/a/a/g;->a(Ljava/lang/String;Ljava/lang/String;Lcom/google/a/a/a/h;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lcom/google/a/a/a/h;->a()V

    return-void
.end method

.method a(Ljava/lang/String;Ljava/lang/String;Lcom/google/a/a/a/h;)V
    .locals 6

    iget-object v2, p3, Lcom/google/a/a/a/h;->d:Ljava/util/List;

    iget-object v0, p3, Lcom/google/a/a/a/h;->c:Lcom/google/a/a/b/j;

    iget-object v1, p3, Lcom/google/a/a/a/h;->a:Lcom/google/a/a/b/e;

    iget-object v3, p3, Lcom/google/a/a/a/h;->b:Ljava/lang/StringBuilder;

    if-eqz v3, :cond_0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ": "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    sget-object v4, Lcom/google/a/a/b/ak;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-virtual {v0, p1}, Lcom/google/a/a/b/j;->a(Ljava/lang/String;)Lcom/google/a/a/b/t;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lcom/google/a/a/b/t;->d()Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/google/a/a/b/l;->a(Ljava/util/List;Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    move-result-object v4

    invoke-static {v4}, Lcom/google/a/a/b/am;->a(Ljava/lang/reflect/Type;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {v4}, Lcom/google/a/a/b/am;->b(Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    move-result-object v0

    invoke-static {v2, v0}, Lcom/google/a/a/b/am;->a(Ljava/util/List;Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v3}, Lcom/google/a/a/b/t;->a()Ljava/lang/reflect/Field;

    move-result-object v3

    invoke-static {v0, v2, p2}, Lcom/google/a/a/a/g;->a(Ljava/lang/reflect/Type;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v3, v0, v2}, Lcom/google/a/a/b/e;->a(Ljava/lang/reflect/Field;Ljava/lang/Class;Ljava/lang/Object;)V

    :goto_0
    return-void

    :cond_1
    invoke-static {v2, v4}, Lcom/google/a/a/b/am;->a(Ljava/util/List;Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, Ljava/lang/Iterable;

    invoke-static {v0, v1}, Lcom/google/a/a/b/am;->a(Ljava/lang/Class;Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v3, p0}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    if-nez v0, :cond_2

    invoke-static {v4}, Lcom/google/a/a/b/l;->b(Ljava/lang/reflect/Type;)Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v3, p0, v0}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_2
    const-class v1, Ljava/lang/Object;

    if-ne v4, v1, :cond_3

    const/4 v1, 0x0

    :goto_1
    invoke-static {v1, v2, p2}, Lcom/google/a/a/a/g;->a(Ljava/lang/reflect/Type;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v4}, Lcom/google/a/a/b/am;->c(Ljava/lang/reflect/Type;)Ljava/lang/reflect/Type;

    move-result-object v1

    goto :goto_1

    :cond_4
    invoke-static {v4, v2, p2}, Lcom/google/a/a/a/g;->a(Ljava/lang/reflect/Type;Ljava/util/List;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, p0, v0}, Lcom/google/a/a/b/t;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_5
    invoke-virtual {p0, p1}, Lcom/google/a/a/a/g;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    if-nez v0, :cond_6

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0, p1, v0}, Lcom/google/a/a/a/g;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/a/a/a/g;

    :cond_6
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0
.end method

.method public b(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->f:Ljava/util/List;

    return-object p0
.end method

.method public synthetic b(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/a/a/b/u;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lcom/google/a/a/a/g;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/google/a/a/a/g;

    move-result-object v0

    return-object v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/g;->e:Ljava/util/List;

    invoke-direct {p0, v0}, Lcom/google/a/a/a/g;->b(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public c(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->g:Ljava/util/List;

    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/g;->k:Ljava/util/List;

    invoke-direct {p0, v0}, Lcom/google/a/a/a/g;->b(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    invoke-virtual {p0}, Lcom/google/a/a/a/g;->a()Lcom/google/a/a/a/g;

    move-result-object v0

    return-object v0
.end method

.method public d(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->h:Ljava/util/List;

    return-object p0
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/google/a/a/a/g;->l:Ljava/util/List;

    invoke-direct {p0, v0}, Lcom/google/a/a/a/g;->b(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public e(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->i:Ljava/util/List;

    return-object p0
.end method

.method public f(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->j:Ljava/util/List;

    return-object p0
.end method

.method public g(Ljava/lang/String;)Lcom/google/a/a/a/g;
    .locals 1

    invoke-direct {p0, p1}, Lcom/google/a/a/a/g;->b(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, Lcom/google/a/a/a/g;->l:Ljava/util/List;

    return-object p0
.end method

.method public synthetic h()Lcom/google/a/a/b/u;
    .locals 1

    invoke-virtual {p0}, Lcom/google/a/a/a/g;->a()Lcom/google/a/a/a/g;

    move-result-object v0

    return-object v0
.end method
