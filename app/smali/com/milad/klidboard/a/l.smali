.class public Lcom/milad/klidboard/a/l;
.super Ljava/lang/Object;
.source "EmojiLast.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 8

    const/16 v7, 0x31

    const/4 v3, 0x1

    const/4 v2, 0x0

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v1, "Emojis"

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    move v0, v3

    :goto_0
    if-le v0, v7, :cond_0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move v1, v2

    :goto_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lt v1, v0, :cond_1

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v1, "Emojis"

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    move v1, v3

    :goto_2
    if-le v1, v7, :cond_2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :cond_0
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "emoji_"

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-string v6, ""

    invoke-interface {v1, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "emoji_"

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    add-int/lit8 v0, v1, -0x1

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_2
.end method

.method public a()[Lcom/milad/klidboard/a/n;
    .locals 9

    const/4 v1, 0x1

    const/4 v2, 0x0

    sget-object v0, Lcom/milad/klidboard/ApplicationLoader;->a:Landroid/content/Context;

    const-string v3, "Emojis"

    invoke-virtual {v0, v3, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v3

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move v0, v1

    :goto_0
    const/16 v4, 0x31

    if-le v0, v4, :cond_0

    const/4 v0, 0x5

    new-array v6, v0, [[Lcom/milad/klidboard/a/n;

    sget-object v0, Lcom/milad/klidboard/a/b;->a:[Lcom/milad/klidboard/a/n;

    aput-object v0, v6, v2

    sget-object v0, Lcom/milad/klidboard/a/c;->a:[Lcom/milad/klidboard/a/n;

    aput-object v0, v6, v1

    const/4 v0, 0x2

    sget-object v1, Lcom/milad/klidboard/a/d;->a:[Lcom/milad/klidboard/a/n;

    aput-object v1, v6, v0

    const/4 v0, 0x3

    sget-object v1, Lcom/milad/klidboard/a/e;->a:[Lcom/milad/klidboard/a/n;

    aput-object v1, v6, v0

    const/4 v0, 0x4

    sget-object v1, Lcom/milad/klidboard/a/f;->a:[Lcom/milad/klidboard/a/n;

    aput-object v1, v6, v0

    move v1, v2

    :goto_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lt v1, v0, :cond_2

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v1, v0, [Lcom/milad/klidboard/a/n;

    :goto_2
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-lt v2, v0, :cond_6

    return-object v1

    :cond_0
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "emoji_"

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v6, ""

    invoke-interface {v3, v4, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    if-lez v6, :cond_1

    new-instance v6, Lcom/milad/klidboard/a/m;

    invoke-direct {v6, p0}, Lcom/milad/klidboard/a/m;-><init>(Lcom/milad/klidboard/a/l;)V

    iput-object v4, v6, Lcom/milad/klidboard/a/m;->a:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    move v3, v2

    :goto_3
    array-length v0, v6

    if-lt v3, v0, :cond_3

    add-int/lit8 v0, v1, 0x1

    move v1, v0

    goto :goto_1

    :cond_3
    move v4, v2

    :goto_4
    aget-object v0, v6, v3

    array-length v0, v0

    if-lt v4, v0, :cond_4

    add-int/lit8 v0, v3, 0x1

    move v3, v0

    goto :goto_3

    :cond_4
    aget-object v0, v6, v3

    aget-object v7, v0, v4

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-object v0, v0, Lcom/milad/klidboard/a/m;->a:Ljava/lang/String;

    invoke-virtual {v7}, Lcom/milad/klidboard/a/n;->a()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-byte v8, v7, Lcom/milad/klidboard/a/n;->d:B

    iput v8, v0, Lcom/milad/klidboard/a/m;->b:I

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-byte v8, v7, Lcom/milad/klidboard/a/n;->a:B

    iput v8, v0, Lcom/milad/klidboard/a/m;->c:I

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-byte v8, v7, Lcom/milad/klidboard/a/n;->b:B

    iput v8, v0, Lcom/milad/klidboard/a/m;->e:I

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-byte v7, v7, Lcom/milad/klidboard/a/n;->c:B

    iput v7, v0, Lcom/milad/klidboard/a/m;->d:I

    :cond_5
    add-int/lit8 v0, v4, 0x1

    move v4, v0

    goto :goto_4

    :cond_6
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget-object v3, v0, Lcom/milad/klidboard/a/m;->a:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget v4, v0, Lcom/milad/klidboard/a/m;->c:I

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget v6, v0, Lcom/milad/klidboard/a/m;->e:I

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget v7, v0, Lcom/milad/klidboard/a/m;->d:I

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/milad/klidboard/a/m;

    iget v0, v0, Lcom/milad/klidboard/a/m;->b:I

    add-int/lit8 v0, v0, -0x1

    invoke-static {v3, v4, v6, v7, v0}, Lcom/milad/klidboard/a/n;->a(Ljava/lang/String;IIII)Lcom/milad/klidboard/a/n;

    move-result-object v0

    aput-object v0, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_2
.end method
