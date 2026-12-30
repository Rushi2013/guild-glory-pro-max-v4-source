.class public final Lcom/softworks/ytlite/SearchKeywords;
.super Ljava/lang/Object;
.source "SearchKeywords.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J8\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JF\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011JH\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n0\t2\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\n2\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0018\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u0017\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0008\n\u0000\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/softworks/ytlite/SearchKeywords;",
        "",
        "()V",
        "POOL",
        "",
        "",
        "getPOOL",
        "()Ljava/util/List;",
        "nextKeyword",
        "Lkotlin/Pair;",
        "",
        "b0",
        "",
        "usedIndex",
        "used",
        "",
        "context",
        "Landroid/content/Context;",
        "nextTargetKeyword",
        "pool",
        "pickFrom",
        "vary",
        "kw",
        "app_debug"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

.field private static final POOL:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/softworks/ytlite/SearchKeywords;

    invoke-direct {v0}, Lcom/softworks/ytlite/SearchKeywords;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/SearchKeywords;->INSTANCE:Lcom/softworks/ytlite/SearchKeywords;

    .line 17
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/SearchKeywords;->POOL:Ljava/util/List;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final pickFrom(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;
    .locals 6
    .param p1, "pool"    # Ljava/util/List;
    .param p2, "b0"    # J
    .param p4, "usedIndex"    # I
    .param p5, "used"    # Ljava/util/Set;
    .param p6, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JI",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 49
    long-to-int v0, p2

    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    move-result v1

    xor-int/2addr v0, v1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->floorMod(II)I

    move-result v0

    .line 50
    .local v0, "start":I
    move v1, v0

    .line 51
    .local v1, "idx":I
    const/4 v2, 0x0

    .line 52
    .local v2, "scanned":I
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v3

    if-ge v2, v3, :cond_1

    .line 53
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 54
    .local v3, "kw":Ljava/lang/String;
    invoke-interface {p5, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-direct {p0, v3, p6}, Lcom/softworks/ytlite/SearchKeywords;->vary(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v5, p4, 0x1

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v4

    return-object v4

    .line 55
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 56
    add-int/lit8 v4, v1, 0x1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v5

    rem-int v1, v4, v5

    .end local v3    # "kw":Ljava/lang/String;
    goto :goto_0

    .line 58
    :cond_1
    const-string v3, ""

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v3

    return-object v3
.end method

.method private final vary(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .param p1, "kw"    # Ljava/lang/String;
    .param p2, "context"    # Landroid/content/Context;

    .line 71
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x5

    if-ge v0, v1, :cond_0

    goto :goto_0

    .line 72
    :cond_0
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    rem-int/lit8 v0, v0, 0x64

    sget-object v1, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    invoke-virtual {v1, p2}, Lcom/softworks/ytlite/DeviceProfile;->prefixPercent(Landroid/content/Context;)I

    move-result v1

    if-ge v0, v1, :cond_1

    .line 73
    sget-object v0, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    invoke-virtual {v0, p2}, Lcom/softworks/ytlite/DeviceProfile;->prefixes(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    .line 74
    .local v0, "prefixes":Ljava/util/List;
    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    rem-int/2addr v1, v2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1

    .line 76
    .end local v0    # "prefixes":Ljava/util/List;
    :cond_1
    return-object p1

    .line 71
    :cond_2
    :goto_0
    return-object p1
.end method


# virtual methods
.method public final getPOOL()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 17
    sget-object v0, Lcom/softworks/ytlite/SearchKeywords;->POOL:Ljava/util/List;

    return-object v0
.end method

.method public final nextKeyword(JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;
    .locals 8
    .param p1, "b0"    # J
    .param p3, "usedIndex"    # I
    .param p4, "used"    # Ljava/util/Set;
    .param p5, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b3()Ljava/util/List;

    move-result-object v0

    .line 27
    .local v0, "pool":Ljava/util/List;
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, ""

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    return-object v1

    .line 28
    :cond_0
    move-object v1, p0

    move-object v2, v0

    move-wide v3, p1

    move v5, p3

    move-object v6, p4

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lcom/softworks/ytlite/SearchKeywords;->pickFrom(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v1

    return-object v1

    :array_0
    .array-data 1
        0x30t
        -0x66t
        -0xct
        -0x15t
    .end array-data

    :array_1
    .array-data 1
        0x45t
        -0x17t
        -0x6ft
        -0x71t
        0x60t
        -0x2t
        0x29t
        0x71t
    .end array-data

    :array_2
    .array-data 1
        0x39t
        0x4t
        -0x1at
        -0x58t
        -0x63t
        -0x6at
        -0x1et
    .end array-data

    :array_3
    .array-data 1
        0x5at
        0x6bt
        -0x78t
        -0x24t
        -0x8t
        -0x12t
        -0x6at
        -0x70t
    .end array-data
.end method

.method public final nextTargetKeyword(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;
    .locals 8
    .param p1, "pool"    # Ljava/util/List;
    .param p2, "b0"    # J
    .param p4, "usedIndex"    # I
    .param p5, "used"    # Ljava/util/Set;
    .param p6, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;JI",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x4

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v2, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    if-eqz v0, :cond_0

    move-object v2, p1

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v0}, Lcom/softworks/ytlite/n;->b3()Ljava/util/List;

    move-result-object v0

    move-object v2, v0

    .line 36
    .local v2, "p":Ljava/util/List;
    :goto_0
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, ""

    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    .line 37
    :cond_1
    move-object v1, p0

    move-wide v3, p2

    move v5, p4

    move-object v6, p5

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lcom/softworks/ytlite/SearchKeywords;->pickFrom(Ljava/util/List;JILjava/util/Set;Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :array_0
    .array-data 1
        0x40t
        -0x31t
        -0x78t
        0x6bt
    .end array-data

    :array_1
    .array-data 1
        0x30t
        -0x60t
        -0x19t
        0x7t
        0x5et
        -0x1dt
        0x4dt
        -0x3et
    .end array-data

    :array_2
    .array-data 1
        -0x23t
        0x1t
        0x70t
        -0x44t
    .end array-data

    :array_3
    .array-data 1
        -0x58t
        0x72t
        0x15t
        -0x28t
        -0x2ft
        0x74t
        0x3dt
        -0x25t
    .end array-data

    :array_4
    .array-data 1
        0x2ct
        0x5ct
        -0x63t
        -0x77t
        0x48t
        0x64t
        -0x18t
    .end array-data

    :array_5
    .array-data 1
        0x4ft
        0x33t
        -0xdt
        -0x3t
        0x2dt
        0x1ct
        -0x64t
        -0x5t
    .end array-data
.end method
