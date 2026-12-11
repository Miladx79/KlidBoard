.class public final La/b/d/aw;
.super Ljava/lang/Object;
.source "Tracing.java"


# static fields
.field private static final a:Ljava/util/logging/Logger;

.field private static final b:La/b/d/aj;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, La/b/d/aw;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, La/b/d/aw;->a:Ljava/util/logging/Logger;

    const-class v0, La/b/d/aj;

    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    invoke-static {v0}, La/b/d/aw;->a(Ljava/lang/ClassLoader;)La/b/d/aj;

    move-result-object v0

    sput-object v0, La/b/d/aw;->b:La/b/d/aj;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static a(Ljava/lang/ClassLoader;)La/b/d/aj;
    .locals 4

    :try_start_0
    const-string v0, "io.opencensus.impl.trace.TraceComponentImpl"

    const/4 v1, 0x1

    invoke-static {v0, v1, p0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, La/b/d/aj;

    invoke-static {v0, v1}, La/b/c/a;->a(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/aj;
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    return-object v0

    :catch_0
    move-exception v0

    sget-object v1, La/b/d/aw;->a:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    const-string v3, "Couldn\'t load full implementation for TraceComponent, now trying to load lite implementation."

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    :try_start_1
    const-string v0, "io.opencensus.impllite.trace.TraceComponentImplLite"

    const/4 v1, 0x1

    invoke-static {v0, v1, p0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v0

    const-class v1, La/b/d/aj;

    invoke-static {v0, v1}, La/b/c/a;->a(Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, La/b/d/aj;
    :try_end_1
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    sget-object v1, La/b/d/aw;->a:Ljava/util/logging/Logger;

    sget-object v2, Ljava/util/logging/Level;->FINE:Ljava/util/logging/Level;

    const-string v3, "Couldn\'t load lite implementation for TraceComponent, now using default implementation for TraceComponent."

    invoke-virtual {v1, v2, v3, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {}, La/b/d/aj;->c()La/b/d/aj;

    move-result-object v0

    goto :goto_0
.end method

.method public static a()La/b/d/aq;
    .locals 1

    sget-object v0, La/b/d/aw;->b:La/b/d/aj;

    invoke-virtual {v0}, La/b/d/aj;->a()La/b/d/aq;

    move-result-object v0

    return-object v0
.end method

.method public static b()La/b/d/a/b;
    .locals 1

    sget-object v0, La/b/d/aw;->b:La/b/d/aj;

    invoke-virtual {v0}, La/b/d/aj;->b()La/b/d/a/b;

    move-result-object v0

    return-object v0
.end method
