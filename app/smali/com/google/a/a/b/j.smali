.class public final Lcom/google/a/a/b/j;
.super Ljava/lang/Object;
.source "ClassInfo.java"


# static fields
.field private static final b:Ljava/util/concurrent/ConcurrentMap;

.field private static final c:Ljava/util/concurrent/ConcurrentMap;


# instance fields
.field final a:Ljava/util/List;

.field private final d:Ljava/lang/Class;

.field private final e:Z

.field private final f:Ljava/util/IdentityHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lcom/google/a/a/b/j;->b:Ljava/util/concurrent/ConcurrentMap;

    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lcom/google/a/a/b/j;->c:Ljava/util/concurrent/ConcurrentMap;

    return-void
.end method

.method private constructor <init>(Ljava/lang/Class;Z)V
    .locals 13

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/IdentityHashMap;

    invoke-direct {v0}, Ljava/util/IdentityHashMap;-><init>()V

    iput-object v0, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    iput-object p1, p0, Lcom/google/a/a/b/j;->d:Ljava/lang/Class;

    iput-boolean p2, p0, Lcom/google/a/a/b/j;->e:Z

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Ljava/lang/Class;->isEnum()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "cannot ignore case on an enum: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/Object;)V

    new-instance v5, Ljava/util/TreeSet;

    new-instance v0, Lcom/google/a/a/b/k;

    invoke-direct {v0, p0}, Lcom/google/a/a/b/k;-><init>(Lcom/google/a/a/b/j;)V

    invoke-direct {v5, v0}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    invoke-virtual {p1}, Ljava/lang/Class;->getDeclaredFields()[Ljava/lang/reflect/Field;

    move-result-object v6

    array-length v7, v6

    const/4 v0, 0x0

    move v4, v0

    :goto_1
    if-ge v4, v7, :cond_6

    aget-object v8, v6, v4

    invoke-static {v8}, Lcom/google/a/a/b/t;->a(Ljava/lang/reflect/Field;)Lcom/google/a/a/b/t;

    move-result-object v9

    if-nez v9, :cond_2

    :goto_2
    add-int/lit8 v0, v4, 0x1

    move v4, v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    goto :goto_0

    :cond_2
    invoke-virtual {v9}, Lcom/google/a/a/b/t;->b()Ljava/lang/String;

    move-result-object v0

    if-eqz p2, :cond_a

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    move-object v1, v0

    :goto_3
    iget-object v0, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, v1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/t;

    if-nez v0, :cond_3

    const/4 v2, 0x1

    :goto_4
    const-string v10, "two fields have the same %sname <%s>: %s and %s"

    const/4 v3, 0x4

    new-array v11, v3, [Ljava/lang/Object;

    const/4 v12, 0x0

    if-eqz p2, :cond_4

    const-string v3, "case-insensitive "

    :goto_5
    aput-object v3, v11, v12

    const/4 v3, 0x1

    aput-object v1, v11, v3

    const/4 v3, 0x2

    aput-object v8, v11, v3

    const/4 v3, 0x3

    if-nez v0, :cond_5

    const/4 v0, 0x0

    :goto_6
    aput-object v0, v11, v3

    invoke-static {v2, v10, v11}, Lcom/google/a/a/b/ag;->a(ZLjava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, v1, v9}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v5, v1}, Ljava/util/TreeSet;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    goto :goto_4

    :cond_4
    const-string v3, ""

    goto :goto_5

    :cond_5
    invoke-virtual {v0}, Lcom/google/a/a/b/t;->a()Ljava/lang/reflect/Field;

    move-result-object v0

    goto :goto_6

    :cond_6
    invoke-virtual {p1}, Ljava/lang/Class;->getSuperclass()Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-static {v0, p2}, Lcom/google/a/a/b/j;->a(Ljava/lang/Class;Z)Lcom/google/a/a/b/j;

    move-result-object v0

    iget-object v1, v0, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    invoke-virtual {v5, v1}, Ljava/util/TreeSet;->addAll(Ljava/util/Collection;)Z

    iget-object v0, v0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-virtual {v0}, Ljava/util/IdentityHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v3, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-virtual {v3, v1}, Ljava/util/IdentityHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    iget-object v3, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v3, v1, v0}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_8
    invoke-virtual {v5}, Ljava/util/TreeSet;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v0

    :goto_8
    iput-object v0, p0, Lcom/google/a/a/b/j;->a:Ljava/util/List;

    return-void

    :cond_9
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    goto :goto_8

    :cond_a
    move-object v1, v0

    goto/16 :goto_3
.end method

.method public static a(Ljava/lang/Class;)Lcom/google/a/a/b/j;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p0, v0}, Lcom/google/a/a/b/j;->a(Ljava/lang/Class;Z)Lcom/google/a/a/b/j;

    move-result-object v0

    return-object v0
.end method

.method public static a(Ljava/lang/Class;Z)Lcom/google/a/a/b/j;
    .locals 3

    if-nez p0, :cond_1

    const/4 v0, 0x0

    :cond_0
    :goto_0
    return-object v0

    :cond_1
    if-eqz p1, :cond_2

    sget-object v0, Lcom/google/a/a/b/j;->c:Ljava/util/concurrent/ConcurrentMap;

    move-object v1, v0

    :goto_1
    invoke-interface {v1, p0}, Ljava/util/concurrent/ConcurrentMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/j;

    if-nez v0, :cond_0

    new-instance v2, Lcom/google/a/a/b/j;

    invoke-direct {v2, p0, p1}, Lcom/google/a/a/b/j;-><init>(Ljava/lang/Class;Z)V

    if-eqz v2, :cond_0

    invoke-interface {v1, p0, v2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/j;

    if-nez v0, :cond_0

    move-object v0, v2

    goto :goto_0

    :cond_2
    sget-object v0, Lcom/google/a/a/b/j;->b:Ljava/util/concurrent/ConcurrentMap;

    move-object v1, v0

    goto :goto_1
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lcom/google/a/a/b/t;
    .locals 1

    if-eqz p1, :cond_1

    iget-boolean v0, p0, Lcom/google/a/a/b/j;->e:Z

    if-eqz v0, :cond_0

    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-virtual {p1, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p1

    :cond_1
    iget-object v0, p0, Lcom/google/a/a/b/j;->f:Ljava/util/IdentityHashMap;

    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/a/a/b/t;

    return-object v0
.end method

.method public final a()Z
    .locals 1

    iget-boolean v0, p0, Lcom/google/a/a/b/j;->e:Z

    return v0
.end method
