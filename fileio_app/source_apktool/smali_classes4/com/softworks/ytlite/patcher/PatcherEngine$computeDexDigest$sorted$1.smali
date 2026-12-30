.class final Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;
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
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;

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
    .locals 4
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

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 129
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    const/16 v3, 0xe

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/String;

    invoke-static {v0, v2}, Lcom/softworks/ytlite/patcher/PatcherEngine;->access$dexIndex(Lcom/softworks/ytlite/patcher/PatcherEngine;Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    check-cast v0, Ljava/lang/Comparable;

    return-object v0

    :array_0
    .array-data 1
        0x7ct
        -0x28t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x15t
        -0x54t
        -0xat
        0x1ct
        -0x5t
        0x7et
        0x5dt
        0x75t
    .end array-data

    :array_2
    .array-data 1
        -0x69t
        0x24t
        0x50t
        -0x2at
        0x38t
        -0x58t
        -0x4dt
        -0x5dt
        -0x6bt
        0x6bt
        0x1bt
        -0x74t
        0x3bt
        -0x16t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x55t
        0x43t
        0x35t
        -0x5et
        0x15t
        -0x3dt
        -0x2at
        -0x26t
    .end array-data
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1, "p1"    # Ljava/lang/Object;

    .line 129
    move-object v0, p1

    check-cast v0, Ljava/util/Map$Entry;

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;->invoke(Ljava/util/Map$Entry;)Ljava/lang/Comparable;

    move-result-object v0

    return-object v0
.end method
