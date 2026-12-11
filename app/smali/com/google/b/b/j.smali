.class Lcom/google/b/b/j;
.super Lcom/google/b/b/c;
.source "RegularImmutableList.java"


# static fields
.field static final a:Lcom/google/b/b/c;


# instance fields
.field final transient b:[Ljava/lang/Object;

.field private final transient c:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v2, 0x0

    new-instance v0, Lcom/google/b/b/j;

    new-array v1, v2, [Ljava/lang/Object;

    invoke-direct {v0, v1, v2}, Lcom/google/b/b/j;-><init>([Ljava/lang/Object;I)V

    sput-object v0, Lcom/google/b/b/j;->a:Lcom/google/b/b/c;

    return-void
.end method

.method constructor <init>([Ljava/lang/Object;I)V
    .locals 0

    invoke-direct {p0}, Lcom/google/b/b/c;-><init>()V

    iput-object p1, p0, Lcom/google/b/b/j;->b:[Ljava/lang/Object;

    iput p2, p0, Lcom/google/b/b/j;->c:I

    return-void
.end method


# virtual methods
.method a([Ljava/lang/Object;I)I
    .locals 3

    iget-object v0, p0, Lcom/google/b/b/j;->b:[Ljava/lang/Object;

    const/4 v1, 0x0

    iget v2, p0, Lcom/google/b/b/j;->c:I

    invoke-static {v0, v1, p1, p2, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v0, p0, Lcom/google/b/b/j;->c:I

    add-int/2addr v0, p2

    return v0
.end method

.method public get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lcom/google/b/b/j;->c:I

    invoke-static {p1, v0}, Lcom/google/b/a/d;->a(II)I

    iget-object v0, p0, Lcom/google/b/b/j;->b:[Ljava/lang/Object;

    aget-object v0, v0, p1

    return-object v0
.end method

.method public size()I
    .locals 1

    iget v0, p0, Lcom/google/b/b/j;->c:I

    return v0
.end method
