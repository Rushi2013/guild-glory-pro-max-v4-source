.class final Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;
.super Lkotlin/jvm/internal/Lambda;
.source "PatcherEngine.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/patcher/PatcherEngine;->computeDexDigest(Ljava/io/File;Ljava/util/List;)[B
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/util/Map$Entry<",
        "Ljava/lang/String;",
        "[B>;",
        "Ljava/lang/Comparable<",
        "*>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0000\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\'\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0000\u0010\u0000\u001a\u0008\u0012\u0002\u0008\u0003\u0018\u00010\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\n\u00a2\u0006\u0002\u0008\u0006"
    }
    d2 = {
        "<anonymous>",
        "",
        "it",
        "",
        "",
        "",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;

    return-void
.end method

.method constructor <init>()V
    .locals 1

    const/4 v0, 0x1

    invoke-direct {p0, v0}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/util/Map$Entry;)Ljava/lang/Comparable;
    .locals 2
    .param p1, "it"    # Ljava/util/Map$Entry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/String;",
            "[B>;)",
            "Ljava/lang/Comparable<",
            "*>;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0

    nop

    :array_0
    .array-data 1
        -0x22t
        0x3at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x49t
        0x4et
        -0x7ft
        0x70t
        -0x75t
        -0x4t
        0x31t
        0x78t
    .end array-data
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 129
    move-object v0, p1

    check-cast v0, Ljava/util/Map$Entry;

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;->invoke(Ljava/util/Map$Entry;)Ljava/lang/Comparable;

    move-result-object v0

    return-object v0
.end method
