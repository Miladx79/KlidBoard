.class public final La/a/f;
.super Ljava/lang/Object;
.source "Context.java"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/Object;


# direct methods
.method constructor <init>(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, La/a/f;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "name"

    invoke-static {p1, v0}, La/a/a;->a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, La/a/f;->a:Ljava/lang/String;

    iput-object p2, p0, La/a/f;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public a(La/a/a;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1, p0}, La/a/a;->a(La/a/a;La/a/f;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, La/a/f;->b:Ljava/lang/Object;

    :cond_0
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, La/a/f;->a:Ljava/lang/String;

    return-object v0
.end method
