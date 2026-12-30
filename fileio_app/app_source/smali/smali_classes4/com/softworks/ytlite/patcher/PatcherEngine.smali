.class public final Lcom/softworks/ytlite/patcher/PatcherEngine;
.super Ljava/lang/Object;
.source "PatcherEngine.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPatcherEngine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PatcherEngine.kt\ncom/softworks/ytlite/patcher/PatcherEngine\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,475:1\n1064#2,2:476\n1#3:478\n1864#4,3:479\n*S KotlinDebug\n*F\n+ 1 PatcherEngine.kt\ncom/softworks/ytlite/patcher/PatcherEngine\n*L\n111#1:476,2\n263#1:479,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u000f\n\u0002\u0010$\n\u0002\u0008\u0003\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00082\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0008J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00082\u0006\u0010\t\u001a\u00020\u00082\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u0004J,\u0010\r\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u00120\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J2\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u001f\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020\u00082\u0006\u0010\"\u001a\u00020\u0008H\u0002\u00a2\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J$\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ2\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\'\u001a\u00020\u000f2\u000c\u0010(\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00112\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J(\u0010)\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J$\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J&\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0.H\u0002J\u0010\u0010/\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00061"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/PatcherEngine;",
        "",
        "()V",
        "PIN_KEY",
        "",
        "PIN_MARKER",
        "TAG",
        "bakePinSlot",
        "",
        "libBytes",
        "pinPayload",
        "bakeRemoteSlot",
        "base",
        "computeDexDigest",
        "srcApk",
        "Ljava/io/File;",
        "addDex",
        "",
        "Lkotlin/Pair;",
        "containsInjectedLib",
        "",
        "apk",
        "deliver",
        "context",
        "Landroid/content/Context;",
        "signedCache",
        "outputDir",
        "Landroid/net/Uri;",
        "outName",
        "dexIndex",
        "",
        "name",
        "indexOf",
        "hay",
        "needle",
        "([B[B)Ljava/lang/Integer;",
        "manifestHasApp",
        "patch",
        "patchContainer",
        "container",
        "innerApks",
        "patchCore",
        "tmp",
        "patchSingle",
        "pickBaseEntry",
        "apkFiles",
        "",
        "videoIdFromUrl",
        "url",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

.field private static final PIN_KEY:Ljava/lang/String;

.field private static final PIN_MARKER:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->PIN_MARKER:Ljava/lang/String;

    const/16 v0, 0x11

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->PIN_KEY:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/patcher/PatcherEngine;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/PatcherEngine;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    return-void

    :array_0
    .array-data 1
        0x17t
        -0xet
        0x63t
        0x68t
        0x76t
        -0xat
        -0x4dt
        0x68t
        0x3ct
    .end array-data

    nop

    :array_1
    .array-data 1
        0x4et
        -0x7at
        0x33t
        0x9t
        0x2t
        -0x6bt
        -0x25t
        0xdt
    .end array-data

    :array_2
    .array-data 1
        0x7t
        -0x4dt
        0x63t
        0x4bt
        -0xat
        0x7at
        -0x78t
        -0x3ct
    .end array-data

    :array_3
    .array-data 1
        0x5et
        -0x19t
        0x20t
        0xdt
        -0x4ft
        0x4at
        -0x48t
        -0x9t
    .end array-data

    :array_4
    .array-data 1
        -0x70t
        -0x2at
        0x2ft
        0x39t
        0x3at
        0x37t
        0x46t
        0x13t
        -0x43t
        -0x3t
        0x4dt
        0x60t
        0x66t
        0x52t
        0x75t
        0xat
        -0x8t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x37t
        -0x5et
        0x7ft
        0x50t
        0x54t
        0x64t
        0x2at
        0x7ct
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 17
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$dexIndex(Lcom/softworks/ytlite/patcher/PatcherEngine;Ljava/lang/String;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/patcher/PatcherEngine;
    .param p1, "name"    # Ljava/lang/String;

    .line 17
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->dexIndex(Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method private final computeDexDigest(Ljava/io/File;Ljava/util/List;)[B
    .locals 11
    .param p1, "srcApk"    # Ljava/io/File;
    .param p2, "addDex"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;)[B"
        }
    .end annotation

    .line 121
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 122
    .local v0, "map":Ljava/util/LinkedHashMap;
    sget-object v1, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v1, p1}, Lcom/softworks/ytlite/patcher/ZipUtil;->listEntries(Ljava/io/File;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 123
    .local v2, "n":Ljava/lang/String;
    invoke-direct {p0, v2}, Lcom/softworks/ytlite/patcher/PatcherEngine;->dexIndex(Ljava/lang/String;)I

    move-result v5

    if-lt v5, v4, :cond_0

    .line 124
    sget-object v4, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v4, p1, v2}, Lcom/softworks/ytlite/patcher/ZipUtil;->readEntry(Ljava/io/File;Ljava/lang/String;)[B

    move-result-object v4

    if-nez v4, :cond_1

    return-object v3

    :cond_1
    move-object v3, v4

    .line 125
    .local v3, "b":[B
    move-object v4, v0

    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 127
    .end local v2    # "n":Ljava/lang/String;
    .end local v3    # "b":[B
    :cond_2
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .local v5, "n":Ljava/lang/String;
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .local v2, "b":[B
    move-object v6, v0

    check-cast v6, Ljava/util/Map;

    invoke-interface {v6, v5, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    .line 128
    .end local v2    # "b":[B
    .end local v5    # "n":Ljava/lang/String;
    :cond_3
    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    const/16 v2, 0x12

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_1

    invoke-static {v2, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    .line 129
    const/4 v2, 0x2

    new-array v2, v2, [Lkotlin/jvm/functions/Function1;

    sget-object v6, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$1;

    const/4 v7, 0x0

    aput-object v6, v2, v7

    sget-object v6, Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine$computeDexDigest$sorted$2;

    aput-object v6, v2, v4

    invoke-static {v2}, Lkotlin/comparisons/ComparisonsKt;->compareBy([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;

    move-result-object v2

    .line 128
    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v1

    .line 131
    .local v1, "sorted":Ljava/util/List;
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4

    return-object v3

    .line 132
    :cond_4
    const/4 v2, 0x7

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v5, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v2

    .line 133
    .local v2, "md":Ljava/security/MessageDigest;
    new-array v3, v4, [B

    const/16 v4, 0xa

    aput-byte v4, v3, v7

    .line 134
    .local v3, "nl":[B
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    .local v7, "name":Ljava/lang/String;
    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [B

    .line 135
    .local v6, "bytes":[B
    invoke-static {v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v7, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v8

    const/16 v9, 0xd

    new-array v9, v9, [B

    fill-array-data v9, :array_4

    new-array v10, v5, [B

    fill-array-data v10, :array_5

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v2, v8}, Ljava/security/MessageDigest;->update([B)V

    .line 136
    invoke-virtual {v2, v3}, Ljava/security/MessageDigest;->update([B)V

    .line 137
    invoke-virtual {v2, v6}, Ljava/security/MessageDigest;->update([B)V

    .end local v6    # "bytes":[B
    .end local v7    # "name":Ljava/lang/String;
    goto :goto_2

    .line 139
    :cond_5
    invoke-virtual {v2}, Ljava/security/MessageDigest;->digest()[B

    move-result-object v4

    return-object v4

    :array_0
    .array-data 1
        -0x50t
        -0x66t
        -0x38t
        0x3bt
        -0x74t
        0x6t
        0x68t
        0xdt
        -0x2t
        -0x6ct
        -0x38t
        0x3ct
        -0x61t
        0x4bt
        0x28t
        0x57t
        -0x5et
        -0x2ct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x74t
        -0x3t
        -0x53t
        0x4ft
        -0x5ft
        0x63t
        0x6t
        0x79t
    .end array-data

    :array_2
    .array-data 1
        -0x69t
        -0x5t
        0x3t
        0x3et
        0x36t
        0x48t
        -0xet
    .end array-data

    :array_3
    .array-data 1
        -0x3ct
        -0x4dt
        0x42t
        0x13t
        0x4t
        0x7dt
        -0x3ct
        0x10t
    .end array-data

    :array_4
    .array-data 1
        0x34t
        0x0t
        -0x32t
        0x26t
        0x27t
        -0x6t
        -0xct
        -0x80t
        0x7bt
        0x4bt
        -0x6ct
        0x4at
        0x77t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x53t
        0x65t
        -0x46t
        0x64t
        0x5et
        -0x72t
        -0x6ft
        -0xdt
    .end array-data
.end method

.method private final containsInjectedLib(Ljava/io/File;)Z
    .locals 9
    .param p1, "apk"    # Ljava/io/File;

    .line 199
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->PIN_MARKER:Ljava/lang/String;

    sget-object v1, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v0

    const/16 v1, 0xd

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .local v0, "marker":[B
    sget-object v1, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v1, p1}, Lcom/softworks/ytlite/patcher/ZipUtil;->listEntries(Ljava/io/File;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .line 201
    .local v3, "n":Ljava/lang/String;
    const/4 v5, 0x4

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v6, v2, [B

    fill-array-data v6, :array_3

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static {v3, v5, v4, v6, v7}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/16 v5, 0xb

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v8, v2, [B

    fill-array-data v8, :array_5

    invoke-static {v5, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5, v4, v6, v7}, Lkotlin/text/StringsKt;->endsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 202
    sget-object v4, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v4, p1, v3}, Lcom/softworks/ytlite/patcher/ZipUtil;->readEntry(Ljava/io/File;Ljava/lang/String;)[B

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 203
    .local v4, "b":[B
    :cond_1
    invoke-direct {p0, v4, v0}, Lcom/softworks/ytlite/patcher/PatcherEngine;->indexOf([B[B)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_0

    const/4 v1, 0x1

    return v1

    .line 206
    .end local v3    # "n":Ljava/lang/String;
    .end local v4    # "b":[B
    :cond_2
    return v4

    nop

    :array_0
    .array-data 1
        -0x2et
        -0x29t
        0xat
        -0x67t
        0x9t
        0x76t
        -0x7bt
        0x12t
        -0x63t
        -0x64t
        0x50t
        -0xbt
        0x59t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x4bt
        -0x4et
        0x7et
        -0x25t
        0x70t
        0x2t
        -0x20t
        0x61t
    .end array-data

    :array_2
    .array-data 1
        0x1et
        0x72t
        -0x67t
        0x2dt
    .end array-data

    :array_3
    .array-data 1
        0x72t
        0x1bt
        -0x5t
        0x2t
        0x24t
        0x7et
        0x69t
        -0x29t
    .end array-data

    :array_4
    .array-data 1
        -0x34t
        -0x7at
        -0x21t
        0x7bt
        -0x3et
        -0x8t
        -0x59t
        0x55t
        -0x33t
        -0x67t
        -0x27t
    .end array-data

    :array_5
    .array-data 1
        -0x1dt
        -0x16t
        -0x4at
        0x19t
        -0x4ft
        -0x7ft
        -0x37t
        0x36t
    .end array-data
.end method

.method private final deliver(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "srcApk"    # Ljava/io/File;
    .param p3, "signedCache"    # Ljava/io/File;
    .param p4, "outputDir"    # Landroid/net/Uri;
    .param p5, "outName"    # Ljava/lang/String;

    .line 456
    move-object/from16 v1, p4

    const/16 v0, 0x14

    const/16 v2, 0x8

    if-nez v1, :cond_0

    invoke-virtual/range {p3 .. p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v3

    .line 457
    :cond_0
    nop

    .line 458
    :try_start_0
    invoke-static/range {p4 .. p4}, Landroid/provider/DocumentsContract;->getTreeDocumentId(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    .line 459
    .local v3, "docId":Ljava/lang/String;
    invoke-static {v1, v3}, Landroid/provider/DocumentsContract;->buildDocumentUriUsingTree(Landroid/net/Uri;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 460
    .local v4, "dirUri":Landroid/net/Uri;
    nop

    .line 461
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v5

    .line 462
    const/16 v6, 0x27

    new-array v6, v6, [B

    fill-array-data v6, :array_2

    new-array v7, v2, [B

    fill-array-data v7, :array_3

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 460
    move-object/from16 v7, p5

    :try_start_1
    invoke-static {v5, v4, v6, v7}, Landroid/provider/DocumentsContract;->createDocument(Landroid/content/ContentResolver;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    if-nez v5, :cond_1

    .line 463
    invoke-virtual/range {p3 .. p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v5

    :cond_1
    nop

    .line 460
    move-object v2, v5

    .line 464
    .local v2, "outDoc":Landroid/net/Uri;
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/content/ContentResolver;->openOutputStream(Landroid/net/Uri;)Ljava/io/OutputStream;

    move-result-object v0

    if-eqz v0, :cond_2

    move-object v5, v0

    check-cast v5, Ljava/io/Closeable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    :try_start_2
    move-object v0, v5

    check-cast v0, Ljava/io/OutputStream;

    move-object v6, v0

    .local v6, "os":Ljava/io/OutputStream;
    const/4 v8, 0x0

    .line 465
    .local v8, "$i$a$-use-PatcherEngine$deliver$1":I
    new-instance v0, Ljava/io/FileInputStream;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    move-object/from16 v9, p3

    :try_start_3
    invoke-direct {v0, v9}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    move-object v10, v0

    check-cast v10, Ljava/io/Closeable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    move-object v0, v10

    check-cast v0, Ljava/io/FileInputStream;

    .line 478
    .local v0, "it":Ljava/io/FileInputStream;
    const/4 v11, 0x0

    .line 465
    .local v11, "$i$a$-use-PatcherEngine$deliver$1$1":I
    move-object v12, v0

    check-cast v12, Ljava/io/InputStream;

    const/4 v13, 0x0

    const/4 v14, 0x2

    const/4 v15, 0x0

    invoke-static {v12, v6, v13, v14, v15}, Lkotlin/io/ByteStreamsKt;->copyTo$default(Ljava/io/InputStream;Ljava/io/OutputStream;IILjava/lang/Object;)J

    move-result-wide v12
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .end local v0    # "it":Ljava/io/FileInputStream;
    .end local v11    # "$i$a$-use-PatcherEngine$deliver$1$1":I
    :try_start_5
    invoke-static {v10, v15}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v6    # "os":Ljava/io/OutputStream;
    .end local v8    # "$i$a$-use-PatcherEngine$deliver$1":I
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 464
    :try_start_6
    invoke-static {v5, v15}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto :goto_1

    .line 465
    .restart local v6    # "os":Ljava/io/OutputStream;
    .restart local v8    # "$i$a$-use-PatcherEngine$deliver$1":I
    :catchall_0
    move-exception v0

    move-object v11, v0

    .end local v2    # "outDoc":Landroid/net/Uri;
    .end local v3    # "docId":Ljava/lang/String;
    .end local v4    # "dirUri":Landroid/net/Uri;
    .end local v6    # "os":Ljava/io/OutputStream;
    .end local v8    # "$i$a$-use-PatcherEngine$deliver$1":I
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "srcApk":Ljava/io/File;
    .end local p3    # "signedCache":Ljava/io/File;
    .end local p4    # "outputDir":Landroid/net/Uri;
    .end local p5    # "outName":Ljava/lang/String;
    :try_start_7
    throw v11
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .restart local v2    # "outDoc":Landroid/net/Uri;
    .restart local v3    # "docId":Ljava/lang/String;
    .restart local v4    # "dirUri":Landroid/net/Uri;
    .restart local v6    # "os":Ljava/io/OutputStream;
    .restart local v8    # "$i$a$-use-PatcherEngine$deliver$1":I
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "srcApk":Ljava/io/File;
    .restart local p3    # "signedCache":Ljava/io/File;
    .restart local p4    # "outputDir":Landroid/net/Uri;
    .restart local p5    # "outName":Ljava/lang/String;
    :catchall_1
    move-exception v0

    move-object v12, v0

    :try_start_8
    invoke-static {v10, v11}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v2    # "outDoc":Landroid/net/Uri;
    .end local v3    # "docId":Ljava/lang/String;
    .end local v4    # "dirUri":Landroid/net/Uri;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "srcApk":Ljava/io/File;
    .end local p3    # "signedCache":Ljava/io/File;
    .end local p4    # "outputDir":Landroid/net/Uri;
    .end local p5    # "outName":Ljava/lang/String;
    throw v12
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 464
    .end local v6    # "os":Ljava/io/OutputStream;
    .end local v8    # "$i$a$-use-PatcherEngine$deliver$1":I
    .restart local v2    # "outDoc":Landroid/net/Uri;
    .restart local v3    # "docId":Ljava/lang/String;
    .restart local v4    # "dirUri":Landroid/net/Uri;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "srcApk":Ljava/io/File;
    .restart local p3    # "signedCache":Ljava/io/File;
    .restart local p4    # "outputDir":Landroid/net/Uri;
    .restart local p5    # "outName":Ljava/lang/String;
    :catchall_2
    move-exception v0

    goto :goto_0

    :catchall_3
    move-exception v0

    move-object/from16 v9, p3

    :goto_0
    move-object v6, v0

    .end local v2    # "outDoc":Landroid/net/Uri;
    .end local v3    # "docId":Ljava/lang/String;
    .end local v4    # "dirUri":Landroid/net/Uri;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "srcApk":Ljava/io/File;
    .end local p3    # "signedCache":Ljava/io/File;
    .end local p4    # "outputDir":Landroid/net/Uri;
    .end local p5    # "outName":Ljava/lang/String;
    :try_start_9
    throw v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .restart local v2    # "outDoc":Landroid/net/Uri;
    .restart local v3    # "docId":Ljava/lang/String;
    .restart local v4    # "dirUri":Landroid/net/Uri;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "srcApk":Ljava/io/File;
    .restart local p3    # "signedCache":Ljava/io/File;
    .restart local p4    # "outputDir":Landroid/net/Uri;
    .restart local p5    # "outName":Ljava/lang/String;
    :catchall_4
    move-exception v0

    move-object v8, v0

    :try_start_a
    invoke-static {v5, v6}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "srcApk":Ljava/io/File;
    .end local p3    # "signedCache":Ljava/io/File;
    .end local p4    # "outputDir":Landroid/net/Uri;
    .end local p5    # "outName":Ljava/lang/String;
    throw v8

    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "srcApk":Ljava/io/File;
    .restart local p3    # "signedCache":Ljava/io/File;
    .restart local p4    # "outputDir":Landroid/net/Uri;
    .restart local p5    # "outName":Ljava/lang/String;
    :cond_2
    move-object/from16 v9, p3

    .line 468
    :goto_1
    invoke-virtual {v2}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    .line 457
    .end local v2    # "outDoc":Landroid/net/Uri;
    .end local v3    # "docId":Ljava/lang/String;
    .end local v4    # "dirUri":Landroid/net/Uri;
    nop

    .line 464
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    goto :goto_3

    .line 469
    :catchall_5
    move-exception v0

    goto :goto_2

    :catchall_6
    move-exception v0

    move-object/from16 v9, p3

    goto :goto_2

    :catchall_7
    move-exception v0

    move-object/from16 v9, p3

    move-object/from16 v7, p5

    .line 470
    .local v0, "t":Ljava/lang/Throwable;
    :goto_2
    sget-object v2, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "deliver to SAF failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 471
    invoke-virtual/range {p3 .. p3}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    .line 469
    nop

    .line 470
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    move-object v0, v2

    .line 457
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_3
    return-object v0

    :array_0
    .array-data 1
        -0x49t
        0x77t
        -0x3bt
        0x52t
        -0x54t
        -0x6bt
        0x5dt
        0x11t
        -0x5bt
        0x66t
        -0x2ct
        0x43t
        -0x51t
        -0x6et
        0x5at
        0x55t
        -0x2t
        0x3ct
        -0x61t
        0x3at
    .end array-data

    :array_1
    .array-data 1
        -0x30t
        0x12t
        -0x4ft
        0x13t
        -0x32t
        -0x1at
        0x32t
        0x7dt
    .end array-data

    :array_2
    .array-data 1
        -0x52t
        -0x1ft
        0xat
        0x53t
        -0x25t
        -0x17t
        0x57t
        -0x1et
        -0x5at
        -0x2t
        0x14t
        0x10t
        -0x3ct
        -0x1ct
        0x52t
        -0x48t
        -0x52t
        -0x1t
        0x1et
        0x4dt
        -0x23t
        -0x1dt
        0x52t
        -0x48t
        -0x41t
        -0x10t
        0x19t
        0x54t
        -0x2dt
        -0x13t
        0x53t
        -0x45t
        -0x52t
        -0x1dt
        0x19t
        0x57t
        -0x25t
        -0x4t
        0x53t
    .end array-data

    :array_3
    .array-data 1
        -0x31t
        -0x6ft
        0x7at
        0x3ft
        -0x4et
        -0x76t
        0x36t
        -0x6at
    .end array-data

    :array_4
    .array-data 1
        -0x45t
        -0x65t
        0x56t
        0x4ft
        -0x28t
        0x70t
        0x4et
        -0x63t
        -0x57t
        -0x76t
        0x47t
        0x5et
        -0x25t
        0x77t
        0x49t
        -0x27t
        -0xet
        -0x30t
        0xct
        0x27t
    .end array-data

    :array_5
    .array-data 1
        -0x24t
        -0x2t
        0x22t
        0xet
        -0x46t
        0x3t
        0x21t
        -0xft
    .end array-data
.end method

.method private final dexIndex(Ljava/lang/String;)I
    .locals 11
    .param p1, "name"    # Ljava/lang/String;

    .line 108
    const/16 v0, 0xb

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v3, 0x1

    if-eqz v1, :cond_0

    return v3

    .line 109
    :cond_0
    const/4 v1, 0x7

    new-array v4, v1, [B

    fill-array-data v4, :array_2

    new-array v5, v2, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x0

    invoke-static {p1, v4, v5, v6, v7}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v4

    const/4 v8, -0x1

    if-eqz v4, :cond_6

    const/4 v4, 0x4

    new-array v9, v4, [B

    fill-array-data v9, :array_4

    new-array v10, v2, [B

    fill-array-data v10, :array_5

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {p1, v9, v5, v6, v7}, Lkotlin/text/StringsKt;->endsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v6

    if-le v6, v0, :cond_6

    .line 110
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v4

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0xe

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 111
    .local v0, "num":Ljava/lang/String;
    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    if-lez v1, :cond_1

    move v1, v3

    goto :goto_0

    :cond_1
    move v1, v5

    :goto_0
    if-eqz v1, :cond_6

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    .local v1, "$this$all$iv":Ljava/lang/CharSequence;
    const/4 v2, 0x0

    .line 476
    .local v2, "$i$f$all":I
    move v4, v5

    :goto_1
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v6

    if-ge v4, v6, :cond_4

    invoke-interface {v1, v4}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v6

    .local v6, "element$iv":C
    move v7, v6

    .local v7, "it":C
    const/4 v9, 0x0

    .line 111
    .local v9, "$i$a$-all-PatcherEngine$dexIndex$1":I
    const/16 v10, 0x30

    if-gt v10, v7, :cond_2

    const/16 v10, 0x3a

    if-ge v7, v10, :cond_2

    move v7, v3

    goto :goto_2

    :cond_2
    move v7, v5

    .line 476
    .end local v7    # "it":C
    .end local v9    # "$i$a$-all-PatcherEngine$dexIndex$1":I
    :goto_2
    if-nez v7, :cond_3

    move v3, v5

    goto :goto_3

    .end local v6    # "element$iv":C
    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 477
    :cond_4
    nop

    .line 111
    .end local v1    # "$this$all$iv":Ljava/lang/CharSequence;
    .end local v2    # "$i$f$all":I
    :goto_3
    if-eqz v3, :cond_6

    invoke-static {v0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v8

    :cond_5
    return v8

    .line 113
    .end local v0    # "num":Ljava/lang/String;
    :cond_6
    return v8

    :array_0
    .array-data 1
        -0x77t
        0x79t
        -0x2ct
        0x56t
        -0x34t
        -0x20t
        0x9t
        -0x7bt
        -0x72t
        0x70t
        -0x33t
    .end array-data

    :array_1
    .array-data 1
        -0x16t
        0x15t
        -0x4bt
        0x25t
        -0x41t
        -0x7bt
        0x7at
        -0x55t
    .end array-data

    :array_2
    .array-data 1
        0x1dt
        0x5et
        0x59t
        -0x3et
        0x7bt
        0x4t
        0x7bt
    .end array-data

    :array_3
    .array-data 1
        0x7et
        0x32t
        0x38t
        -0x4ft
        0x8t
        0x61t
        0x8t
        0x2ft
    .end array-data

    :array_4
    .array-data 1
        -0x51t
        0x2bt
        0x22t
        -0x30t
    .end array-data

    :array_5
    .array-data 1
        -0x7ft
        0x4ft
        0x47t
        -0x58t
        -0x34t
        0x13t
        -0x13t
        0x5ct
    .end array-data

    :array_6
    .array-data 1
        -0x38t
        -0xft
        0xct
        -0xdt
        -0x41t
        -0x30t
        -0x35t
        -0x5dt
        -0x24t
        -0x54t
        0x40t
        -0x52t
        -0x1bt
        -0x75t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x45t
        -0x7ct
        0x6et
        -0x80t
        -0x35t
        -0x5et
        -0x5et
        -0x33t
    .end array-data
.end method

.method private final indexOf([B[B)Ljava/lang/Integer;
    .locals 6
    .param p1, "hay"    # [B
    .param p2, "needle"    # [B

    .line 66
    array-length v0, p2

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    .line 67
    :cond_1
    const/4 v0, 0x0

    .local v0, "i":I
    array-length v1, p1

    array-length v2, p2

    sub-int/2addr v1, v2

    if-gt v0, v1, :cond_4

    .line 68
    :goto_1
    const/4 v2, 0x0

    .local v2, "j":I
    array-length v3, p2

    :goto_2
    if-ge v2, v3, :cond_3

    .line 69
    add-int v4, v0, v2

    aget-byte v4, p1, v4

    aget-byte v5, p2, v2

    if-ne v4, v5, :cond_2

    .line 68
    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    .line 67
    .end local v2    # "j":I
    :cond_2
    if-eq v0, v1, :cond_4

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    .line 71
    :cond_3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    return-object v1

    .line 73
    .end local v0    # "i":I
    :cond_4
    const/4 v0, 0x0

    return-object v0
.end method

.method private final manifestHasApp(Ljava/io/File;)Z
    .locals 5
    .param p1, "apk"    # Ljava/io/File;

    .line 442
    nop

    .line 443
    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    const/16 v2, 0x13

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, p1, v2}, Lcom/softworks/ytlite/patcher/ZipUtil;->readEntry(Ljava/io/File;Ljava/lang/String;)[B

    move-result-object v1

    if-nez v1, :cond_0

    return v0

    .line 444
    .local v1, "mb":[B
    :cond_0
    sget-object v2, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v2, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->parse([B)Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;

    move-result-object v2

    invoke-virtual {v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getRoot()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v2

    if-eqz v2, :cond_1

    const/16 v4, 0xb

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->child(Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    .line 445
    .end local v1    # "mb":[B
    :catchall_0
    move-exception v1

    .line 442
    :cond_2
    :goto_1
    return v0

    nop

    :array_0
    .array-data 1
        -0x46t
        0x72t
        0x17t
        0x6t
        -0x3at
        0x56t
        0x7at
        -0x20t
        -0x66t
        0x72t
        0x1at
        0x12t
        -0x34t
        0x4ct
        0x6at
        -0x7dt
        -0x7dt
        0x71t
        0x1ft
    .end array-data

    :array_1
    .array-data 1
        -0x5t
        0x1ct
        0x73t
        0x74t
        -0x57t
        0x3ft
        0x1et
        -0x53t
    .end array-data

    :array_2
    .array-data 1
        -0x3ft
        0x21t
        -0x79t
        -0x3t
        -0x5dt
        0x79t
        -0x76t
        -0x8t
        -0x37t
        0x3et
        -0x67t
    .end array-data

    :array_3
    .array-data 1
        -0x60t
        0x51t
        -0x9t
        -0x6ft
        -0x36t
        0x1at
        -0x15t
        -0x74t
    .end array-data
.end method

.method public static synthetic patch$default(Lcom/softworks/ytlite/patcher/PatcherEngine;Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    .line 144
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 147
    const/4 p3, 0x0

    .line 144
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patch(Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final patchContainer(Landroid/content/Context;Ljava/io/File;Ljava/util/List;Landroid/net/Uri;)Ljava/lang/String;
    .locals 22
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "container"    # Ljava/io/File;
    .param p3, "innerApks"    # Ljava/util/List;
    .param p4, "outputDir"    # Landroid/net/Uri;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/io/File;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/net/Uri;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 366
    move-object/from16 v7, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    const-string v0, "container patch done: "

    new-instance v1, Ljava/io/File;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const/16 v3, 0xa

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v10, 0x8

    new-array v4, v10, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v11, v1

    .line 367
    .local v11, "work":Ljava/io/File;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    .line 368
    invoke-virtual {v11}, Ljava/io/File;->mkdirs()Z

    .line 369
    nop

    .line 371
    const/4 v12, 0x0

    :try_start_0
    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    move-object v13, v1

    .line 372
    .local v13, "apkFiles":Ljava/util/LinkedHashMap;
    invoke-interface/range {p3 .. p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v3, ".apk"

    if-eqz v2, :cond_1

    :try_start_1
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 373
    .local v2, "name":Ljava/lang/String;
    new-instance v4, Ljava/io/File;

    invoke-virtual {v13}, Ljava/util/LinkedHashMap;->size()I

    move-result v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "inner_"

    invoke-virtual {v6, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v4, v11, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v3, v4

    .line 374
    .local v3, "f":Ljava/io/File;
    sget-object v4, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v4, v9, v2, v3}, Lcom/softworks/ytlite/patcher/ZipUtil;->extractApk(Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z

    move-result v4

    if-nez v4, :cond_0

    .line 375
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "extract failed: "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 421
    .end local v2    # "name":Ljava/lang/String;
    .end local v3    # "f":Ljava/io/File;
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .local v0, "apkFiles":Ljava/util/LinkedHashMap;
    move-object v1, v2

    .local v1, "name":Ljava/lang/String;
    move-object v2, v3

    .line 375
    .local v2, "f":Ljava/io/File;
    return-object v12

    .line 377
    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v1    # "name":Ljava/lang/String;
    .local v2, "name":Ljava/lang/String;
    .restart local v3    # "f":Ljava/io/File;
    .restart local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    :cond_0
    :try_start_2
    move-object v4, v13

    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 381
    .end local v2    # "name":Ljava/lang/String;
    .end local v3    # "f":Ljava/io/File;
    :cond_1
    move-object v1, v13

    check-cast v1, Ljava/util/Map;

    invoke-direct {v7, v8, v1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->pickBaseEntry(Landroid/content/Context;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v1, :cond_2

    .line 421
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .line 381
    .restart local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    return-object v12

    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .restart local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    :cond_2
    move-object v14, v1

    .line 384
    .local v14, "baseEntry":Ljava/lang/String;
    :try_start_3
    new-instance v1, Ljava/io/File;

    const/16 v2, 0xc

    new-array v4, v2, [B

    fill-array-data v4, :array_2

    new-array v5, v10, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v11, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v15, v1

    .line 385
    .local v15, "baseRaw":Ljava/io/File;
    new-instance v1, Ljava/io/File;

    const/16 v4, 0xf

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v5, v10, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v11, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v6, v1

    .line 386
    .local v6, "baseSigned":Ljava/io/File;
    invoke-virtual {v13, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    check-cast v1, Ljava/io/File;

    invoke-direct {v7, v8, v1, v15, v6}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Ljava/io/File;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 387
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v1, 0x11

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v2, v10, [B

    fill-array-data v2, :array_7

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 421
    .end local v6    # "baseSigned":Ljava/io/File;
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v14    # "baseEntry":Ljava/lang/String;
    .end local v15    # "baseRaw":Ljava/io/File;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .restart local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    move-object v1, v15

    .local v1, "baseRaw":Ljava/io/File;
    move-object v2, v6

    .local v2, "baseSigned":Ljava/io/File;
    move-object v3, v14

    .line 387
    .local v3, "baseEntry":Ljava/lang/String;
    return-object v12

    .line 391
    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v1    # "baseRaw":Ljava/io/File;
    .end local v2    # "baseSigned":Ljava/io/File;
    .end local v3    # "baseEntry":Ljava/lang/String;
    .restart local v6    # "baseSigned":Ljava/io/File;
    .restart local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .restart local v14    # "baseEntry":Ljava/lang/String;
    .restart local v15    # "baseRaw":Ljava/io/File;
    :cond_3
    :try_start_4
    move-object v1, v13

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .local v5, "name":Ljava/lang/String;
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/io/File;

    .line 392
    .local v4, "f":Ljava/io/File;
    invoke-static {v5, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v16

    if-nez v16, :cond_5

    .line 393
    new-instance v10, Ljava/io/File;

    const/16 v17, 0x2f

    const/16 v18, 0x5f

    const/16 v19, 0x0

    const/16 v20, 0x4

    const/16 v21, 0x0

    move-object/from16 v16, v5

    invoke-static/range {v16 .. v21}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;CCZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    move-object/from16 v17, v1

    const-string v1, "split_signed_"

    invoke-virtual {v12, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v10, v11, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v1, v10

    .line 394
    .local v1, "signed":Ljava/io/File;
    sget-object v2, Lcom/softworks/ytlite/patcher/ApkSigner;->INSTANCE:Lcom/softworks/ytlite/patcher/ApkSigner;

    invoke-virtual {v2, v8, v4, v1}, Lcom/softworks/ytlite/patcher/ApkSigner;->sign(Landroid/content/Context;Ljava/io/File;Ljava/io/File;)Z

    move-result v2

    if-nez v2, :cond_4

    .line 395
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "split re-sign failed: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v8, v2}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 421
    .end local v1    # "signed":Ljava/io/File;
    .end local v4    # "f":Ljava/io/File;
    .end local v5    # "name":Ljava/lang/String;
    .end local v6    # "baseSigned":Ljava/io/File;
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v14    # "baseEntry":Ljava/lang/String;
    .end local v15    # "baseRaw":Ljava/io/File;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .restart local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .restart local v1    # "signed":Ljava/io/File;
    move-object v2, v5

    .local v2, "name":Ljava/lang/String;
    move-object v3, v4

    .local v3, "f":Ljava/io/File;
    move-object v4, v15

    .local v4, "baseRaw":Ljava/io/File;
    move-object v5, v6

    .local v5, "baseSigned":Ljava/io/File;
    move-object v6, v14

    .line 395
    .local v6, "baseEntry":Ljava/lang/String;
    const/4 v10, 0x0

    return-object v10

    .line 397
    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v2    # "name":Ljava/lang/String;
    .end local v3    # "f":Ljava/io/File;
    .local v4, "f":Ljava/io/File;
    .local v5, "name":Ljava/lang/String;
    .local v6, "baseSigned":Ljava/io/File;
    .restart local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .restart local v14    # "baseEntry":Ljava/lang/String;
    .restart local v15    # "baseRaw":Ljava/io/File;
    :cond_4
    :try_start_5
    invoke-virtual {v4}, Ljava/io/File;->delete()Z

    .line 398
    invoke-virtual {v1, v4}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-object/from16 v1, v17

    const/16 v2, 0xc

    const/16 v10, 0x8

    const/4 v12, 0x0

    goto/16 :goto_1

    .line 392
    .end local v1    # "signed":Ljava/io/File;
    :cond_5
    move-object/from16 v17, v1

    const/16 v2, 0xc

    const/16 v10, 0x8

    const/4 v12, 0x0

    goto/16 :goto_1

    .line 402
    .end local v4    # "f":Ljava/io/File;
    .end local v5    # "name":Ljava/lang/String;
    :cond_6
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xc

    new-array v3, v2, [B

    fill-array-data v3, :array_8

    const/16 v2, 0x8

    new-array v4, v2, [B

    fill-array-data v4, :array_9

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x3

    new-array v2, v2, [B

    fill-array-data v2, :array_a

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_b

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x2e

    invoke-static {v1, v3, v2}, Lkotlin/text/StringsKt;->substringAfterLast(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object v10, v1

    .line 403
    .local v10, "ext":Ljava/lang/String;
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xc

    new-array v2, v2, [B

    fill-array-data v2, :array_c

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_d

    invoke-static {v2, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x2

    const/4 v4, 0x0

    invoke-static {v1, v3, v4, v2, v4}, Lkotlin/text/StringsKt;->substringBeforeLast$default(Ljava/lang/String;CLjava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "_patched."

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object v12, v1

    .line 404
    .local v12, "outName":Ljava/lang/String;
    new-instance v1, Ljava/io/File;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-direct {v1, v2, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v5, v1

    .line 405
    .local v5, "out":Ljava/io/File;
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    move-object/from16 v17, v1

    .line 406
    .local v17, "replaceFiles":Ljava/util/HashMap;
    move-object/from16 v1, v17

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v14, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 407
    move-object v1, v13

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .local v3, "name":Ljava/lang/String;
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/io/File;

    .local v2, "f":Ljava/io/File;
    invoke-static {v3, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    move-object/from16 v4, v17

    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 408
    .end local v2    # "f":Ljava/io/File;
    .end local v3    # "name":Ljava/lang/String;
    :cond_8
    sget-object v1, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    move-object/from16 v2, v17

    check-cast v2, Ljava/util/Map;

    invoke-virtual {v1, v9, v5, v2}, Lcom/softworks/ytlite/patcher/ZipUtil;->repackContainer(Ljava/io/File;Ljava/io/File;Ljava/util/Map;)Z

    move-result v1

    if-nez v1, :cond_9

    .line 409
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v1, 0x17

    new-array v1, v1, [B

    fill-array-data v1, :array_e

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_f

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v8, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 421
    .end local v5    # "out":Ljava/io/File;
    .end local v6    # "baseSigned":Ljava/io/File;
    .end local v10    # "ext":Ljava/lang/String;
    .end local v12    # "outName":Ljava/lang/String;
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v14    # "baseEntry":Ljava/lang/String;
    .end local v15    # "baseRaw":Ljava/io/File;
    .end local v17    # "replaceFiles":Ljava/util/HashMap;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .restart local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    move-object v1, v5

    .local v1, "out":Ljava/io/File;
    move-object/from16 v2, v17

    .local v2, "replaceFiles":Ljava/util/HashMap;
    move-object v3, v15

    .local v3, "baseRaw":Ljava/io/File;
    move-object v4, v6

    .local v4, "baseSigned":Ljava/io/File;
    move-object v5, v12

    .local v5, "outName":Ljava/lang/String;
    move-object v6, v10

    .local v6, "ext":Ljava/lang/String;
    move-object v10, v14

    .line 409
    .local v10, "baseEntry":Ljava/lang/String;
    const/4 v12, 0x0

    return-object v12

    .line 412
    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v1    # "out":Ljava/io/File;
    .end local v2    # "replaceFiles":Ljava/util/HashMap;
    .end local v3    # "baseRaw":Ljava/io/File;
    .end local v4    # "baseSigned":Ljava/io/File;
    .local v5, "out":Ljava/io/File;
    .local v6, "baseSigned":Ljava/io/File;
    .local v10, "ext":Ljava/lang/String;
    .restart local v12    # "outName":Ljava/lang/String;
    .restart local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .restart local v14    # "baseEntry":Ljava/lang/String;
    .restart local v15    # "baseRaw":Ljava/io/File;
    .restart local v17    # "replaceFiles":Ljava/util/HashMap;
    :cond_9
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object v4, v5

    move-object/from16 v18, v5

    .end local v5    # "out":Ljava/io/File;
    .local v18, "out":Ljava/io/File;
    move-object/from16 v5, p4

    move-object/from16 v19, v6

    .end local v6    # "baseSigned":Ljava/io/File;
    .local v19, "baseSigned":Ljava/io/File;
    move-object v6, v12

    :try_start_6
    invoke-direct/range {v1 .. v6}, Lcom/softworks/ytlite/patcher/PatcherEngine;->deliver(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 413
    .local v1, "finalPath":Ljava/lang/String;
    sget-object v2, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    invoke-virtual/range {v18 .. v18}, Ljava/io/File;->length()J

    move-result-wide v3

    const/16 v5, 0x400

    int-to-long v5, v5

    div-long/2addr v3, v5

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, " ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " KB)"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 414
    sget-object v2, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v8, v0}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 415
    nop

    .line 421
    .end local v1    # "finalPath":Ljava/lang/String;
    .end local v10    # "ext":Ljava/lang/String;
    .end local v12    # "outName":Ljava/lang/String;
    .end local v13    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v14    # "baseEntry":Ljava/lang/String;
    .end local v15    # "baseRaw":Ljava/io/File;
    .end local v17    # "replaceFiles":Ljava/util/HashMap;
    .end local v18    # "out":Ljava/io/File;
    .end local v19    # "baseSigned":Ljava/io/File;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    move-object v0, v13

    .restart local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    move-object v2, v1

    .local v2, "finalPath":Ljava/lang/String;
    move-object/from16 v3, v18

    .local v3, "out":Ljava/io/File;
    move-object/from16 v4, v17

    .local v4, "replaceFiles":Ljava/util/HashMap;
    move-object v5, v15

    .local v5, "baseRaw":Ljava/io/File;
    move-object/from16 v6, v19

    .restart local v6    # "baseSigned":Ljava/io/File;
    .restart local v10    # "ext":Ljava/lang/String;
    .restart local v12    # "outName":Ljava/lang/String;
    move-object v13, v14

    .line 415
    .local v13, "baseEntry":Ljava/lang/String;
    return-object v1

    .line 416
    .end local v0    # "apkFiles":Ljava/util/LinkedHashMap;
    .end local v2    # "finalPath":Ljava/lang/String;
    .end local v3    # "out":Ljava/io/File;
    .end local v4    # "replaceFiles":Ljava/util/HashMap;
    .end local v5    # "baseRaw":Ljava/io/File;
    .end local v6    # "baseSigned":Ljava/io/File;
    .end local v10    # "ext":Ljava/lang/String;
    .end local v12    # "outName":Ljava/lang/String;
    .end local v13    # "baseEntry":Ljava/lang/String;
    :catchall_0
    move-exception v0

    .line 417
    .local v0, "t":Ljava/lang/Throwable;
    :try_start_7
    sget-object v1, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "container patch failed: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v8, v2}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 418
    sget-object v1, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    const/16 v2, 0x16

    new-array v2, v2, [B

    fill-array-data v2, :array_10

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_11

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 419
    nop

    .line 421
    .end local v0    # "t":Ljava/lang/Throwable;
    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    .line 419
    .restart local v0    # "t":Ljava/lang/Throwable;
    const/4 v1, 0x0

    return-object v1

    .line 421
    .end local v0    # "t":Ljava/lang/Throwable;
    :catchall_1
    move-exception v0

    invoke-static {v11}, Lkotlin/io/FilesKt;->deleteRecursively(Ljava/io/File;)Z

    throw v0

    nop

    :array_0
    .array-data 1
        -0x4et
        0x18t
        -0x15t
        0x5bt
        -0xbt
        0x67t
        -0x4at
        -0x51t
        -0x4dt
        0x3t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3ft
        0x68t
        -0x79t
        0x32t
        -0x7ft
        0x38t
        -0x3ft
        -0x40t
    .end array-data

    :array_2
    .array-data 1
        0x34t
        -0x62t
        0x5bt
        -0x4ct
        -0x26t
        0x1ft
        -0x73t
        0x2dt
        0x78t
        -0x62t
        0x58t
        -0x46t
    .end array-data

    :array_3
    .array-data 1
        0x56t
        -0x1t
        0x28t
        -0x2ft
        -0x7bt
        0x6dt
        -0x14t
        0x5at
    .end array-data

    :array_4
    .array-data 1
        -0x24t
        -0x79t
        -0x53t
        0x1et
        -0x3bt
        -0xft
        -0x78t
        0x75t
        -0x30t
        -0x7dt
        -0x46t
        0x55t
        -0x5t
        -0xet
        -0x76t
    .end array-data

    :array_5
    .array-data 1
        -0x42t
        -0x1at
        -0x22t
        0x7bt
        -0x66t
        -0x7et
        -0x1ft
        0x12t
    .end array-data

    :array_6
    .array-data 1
        0x4et
        0x4t
        -0x13t
        0x20t
        0x4et
        0x39t
        0x1dt
        0x51t
        0x4ft
        0xdt
        -0x42t
        0x23t
        0xft
        0x20t
        0x10t
        0x40t
        0x48t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x2ct
        0x65t
        -0x62t
        0x45t
        0x6et
        0x49t
        0x7ct
        0x25t
    .end array-data

    :array_8
    .array-data 1
        0x38t
        -0x37t
        0x9t
        0x6bt
        0x2et
        -0x6bt
        -0x15t
        0x45t
        0x71t
        -0x7et
        0x53t
        0xct
    .end array-data

    :array_9
    .array-data 1
        0x5ft
        -0x54t
        0x7dt
        0x25t
        0x4ft
        -0x8t
        -0x72t
        0x6dt
    .end array-data

    :array_a
    .array-data 1
        0x13t
        0x3ft
        -0x6bt
    .end array-data

    :array_b
    .array-data 1
        0x72t
        0x4ft
        -0x2t
        -0x51t
        0x67t
        0x6bt
        -0x33t
        0x3t
    .end array-data

    :array_c
    .array-data 1
        0x72t
        0xet
        -0x4at
        0x30t
        -0x5bt
        0x34t
        -0x9t
        -0x11t
        0x3bt
        0x45t
        -0x14t
        0x57t
    .end array-data

    :array_d
    .array-data 1
        0x15t
        0x6bt
        -0x3et
        0x7et
        -0x3ct
        0x59t
        -0x6et
        -0x39t
    .end array-data

    :array_e
    .array-data 1
        0x69t
        0x7t
        -0x2ct
        0x42t
        -0x27t
        0x59t
        -0x4et
        -0x34t
        0x78t
        0x48t
        -0x38t
        0x53t
        -0x38t
        0x51t
        -0x41t
        -0x3et
        0x2at
        0xet
        -0x25t
        0x5ft
        -0x2ct
        0x55t
        -0x48t
    .end array-data

    :array_f
    .array-data 1
        0xat
        0x68t
        -0x46t
        0x36t
        -0x48t
        0x30t
        -0x24t
        -0x57t
    .end array-data

    :array_10
    .array-data 1
        -0x28t
        -0x69t
        0x7ft
        -0x51t
        -0x2t
        -0x5ct
        0x14t
        -0x54t
        -0x37t
        -0x28t
        0x61t
        -0x46t
        -0x15t
        -0x52t
        0x12t
        -0x17t
        -0x23t
        -0x67t
        0x78t
        -0x49t
        -0x6t
        -0x57t
    .end array-data

    nop

    :array_11
    .array-data 1
        -0x45t
        -0x8t
        0x11t
        -0x25t
        -0x61t
        -0x33t
        0x7at
        -0x37t
    .end array-data
.end method

.method private final patchCore(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Ljava/io/File;)Z
    .locals 32
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "srcApk"    # Ljava/io/File;
    .param p3, "tmp"    # Ljava/io/File;
    .param p4, "signedCache"    # Ljava/io/File;

    .line 218
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    invoke-direct {v1, v9}, Lcom/softworks/ytlite/patcher/PatcherEngine;->containsInjectedLib(Ljava/io/File;)Z

    move-result v0

    const/16 v11, 0x1c

    const/4 v12, 0x0

    const/16 v13, 0x8

    if-eqz v0, :cond_0

    .line 219
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v3, 0x5b

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    new-array v4, v13, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 220
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v3, v11, [B

    fill-array-data v3, :array_2

    new-array v4, v13, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 221
    return v12

    .line 225
    :cond_0
    sget-object v0, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    const/16 v3, 0x13

    new-array v4, v3, [B

    fill-array-data v4, :array_4

    new-array v5, v13, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v9, v4}, Lcom/softworks/ytlite/patcher/ZipUtil;->readEntry(Ljava/io/File;Ljava/lang/String;)[B

    move-result-object v0

    if-nez v0, :cond_1

    .line 226
    move-object v0, v1

    check-cast v0, Lcom/softworks/ytlite/patcher/PatcherEngine;

    .line 478
    .local v0, "$this$patchCore_u24lambda_u241":Lcom/softworks/ytlite/patcher/PatcherEngine;
    const/4 v3, 0x0

    .line 226
    .local v3, "$i$a$-run-PatcherEngine$patchCore$manifestBytes$1":I
    sget-object v4, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v5, 0x1d

    new-array v6, v5, [B

    fill-array-data v6, :array_6

    new-array v7, v13, [B

    fill-array-data v7, :array_7

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v2, v6}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    sget-object v4, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v5, v5, [B

    fill-array-data v5, :array_8

    new-array v6, v13, [B

    fill-array-data v6, :array_9

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return v12

    .line 225
    .end local v0    # "$this$patchCore_u24lambda_u241":Lcom/softworks/ytlite/patcher/PatcherEngine;
    .end local v3    # "$i$a$-run-PatcherEngine$patchCore$manifestBytes$1":I
    :cond_1
    move-object v14, v0

    .line 231
    .local v14, "manifestBytes":[B
    nop

    .line 232
    const/16 v4, 0xb

    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v0, v14}, Lcom/softworks/ytlite/patcher/ManifestEditor;->parse([B)Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;

    move-result-object v0

    .line 233
    .local v0, "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getRoot()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v5

    if-eqz v5, :cond_2

    new-array v6, v4, [B

    fill-array-data v6, :array_a

    new-array v7, v13, [B

    fill-array-data v7, :array_b

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->child(Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v5

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :goto_0
    if-nez v5, :cond_3

    .line 234
    sget-object v5, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v6, 0x59

    new-array v6, v6, [B

    fill-array-data v6, :array_c

    new-array v7, v13, [B

    fill-array-data v7, :array_d

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v2, v6}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 235
    return v12

    .line 237
    .end local v0    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    :catchall_0
    move-exception v0

    .line 240
    :cond_3
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v0, v14}, Lcom/softworks/ytlite/patcher/ManifestEditor;->edit([B)[B

    move-result-object v0

    const/16 v5, 0x14

    if-nez v0, :cond_4

    move-object v0, v1

    check-cast v0, Lcom/softworks/ytlite/patcher/PatcherEngine;

    .local v0, "$this$patchCore_u24lambda_u242":Lcom/softworks/ytlite/patcher/PatcherEngine;
    const/4 v3, 0x0

    .line 241
    .local v3, "$i$a$-run-PatcherEngine$patchCore$edited$1":I
    sget-object v4, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    new-array v6, v5, [B

    fill-array-data v6, :array_e

    new-array v7, v13, [B

    fill-array-data v7, :array_f

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v2, v6}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    sget-object v4, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v5, v5, [B

    fill-array-data v5, :array_10

    new-array v6, v13, [B

    fill-array-data v6, :array_11

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return v12

    .end local v0    # "$this$patchCore_u24lambda_u242":Lcom/softworks/ytlite/patcher/PatcherEngine;
    .end local v3    # "$i$a$-run-PatcherEngine$patchCore$edited$1":I
    :cond_4
    nop

    .line 243
    .local v0, "edited":[B
    sget-object v6, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    array-length v7, v14

    array-length v8, v0

    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "manifest edited OK ("

    invoke-virtual {v15, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v11, " -> "

    invoke-virtual {v7, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, " bytes)"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v2, v7}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V

    .line 246
    sget-object v6, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    invoke-virtual {v6, v2}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->listDex(Landroid/content/Context;)Ljava/util/List;

    move-result-object v11

    .line 247
    .local v11, "dexList":Ljava/util/List;
    invoke-interface {v11}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 248
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x1b

    new-array v5, v4, [B

    fill-array-data v5, :array_12

    new-array v6, v13, [B

    fill-array-data v6, :array_13

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v2, v5}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    sget-object v3, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v4, v4, [B

    fill-array-data v4, :array_14

    new-array v5, v13, [B

    fill-array-data v5, :array_15

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    return v12

    .line 257
    :cond_5
    const/4 v6, 0x0

    .line 258
    .local v6, "maxIdx":I
    sget-object v7, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v7, v9}, Lcom/softworks/ytlite/patcher/ZipUtil;->listEntries(Ljava/io/File;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move v15, v6

    .end local v6    # "maxIdx":I
    .local v15, "maxIdx":I
    :cond_6
    :goto_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 259
    .local v6, "dn":Ljava/lang/String;
    invoke-direct {v1, v6}, Lcom/softworks/ytlite/patcher/PatcherEngine;->dexIndex(Ljava/lang/String;)I

    move-result v8

    .line 260
    .local v8, "idx":I
    if-le v8, v15, :cond_6

    move v15, v8

    .end local v6    # "dn":Ljava/lang/String;
    .end local v8    # "idx":I
    goto :goto_1

    .line 262
    :cond_7
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    move-object v7, v6

    .line 263
    .local v7, "addDex":Ljava/util/ArrayList;
    move-object v6, v11

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$forEachIndexed$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 479
    .local v8, "$i$f$forEachIndexed":I
    const/16 v17, 0x0

    .line 480
    .local v17, "index$iv":I
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_2
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_a

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    .local v19, "item$iv":Ljava/lang/Object;
    add-int/lit8 v20, v17, 0x1

    .end local v17    # "index$iv":I
    .local v20, "index$iv":I
    if-gez v17, :cond_8

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwIndexOverflow()V

    :cond_8
    move-object/from16 v21, v19

    check-cast v21, Lkotlin/Pair;

    .local v17, "i":I
    const/16 v22, 0x0

    .line 263
    .local v22, "$i$a$-forEachIndexed-PatcherEngine$patchCore$1":I
    invoke-virtual/range {v21 .. v21}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v3, v21

    check-cast v3, [B

    .line 264
    .local v3, "bytes":[B
    if-nez v15, :cond_9

    if-nez v17, :cond_9

    new-array v5, v4, [B

    fill-array-data v5, :array_16

    new-array v12, v13, [B

    fill-array-data v12, :array_17

    invoke-static {v5, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    goto :goto_3

    :cond_9
    add-int/lit8 v5, v15, 0x1

    add-int v5, v5, v17

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "classes"

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v12, ".dex"

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 265
    .local v5, "name":Ljava/lang/String;
    :goto_3
    invoke-static {v5, v3}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v12

    invoke-virtual {v7, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 266
    nop

    .line 480
    .end local v3    # "bytes":[B
    .end local v5    # "name":Ljava/lang/String;
    .end local v17    # "i":I
    .end local v22    # "$i$a$-forEachIndexed-PatcherEngine$patchCore$1":I
    move/from16 v17, v20

    const/16 v3, 0x13

    const/16 v5, 0x14

    const/4 v12, 0x0

    const/16 v13, 0x8

    .end local v19    # "item$iv":Ljava/lang/Object;
    goto :goto_2

    .line 481
    .end local v20    # "index$iv":I
    .local v17, "index$iv":I
    :cond_a
    nop

    .line 269
    .end local v6    # "$this$forEachIndexed$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$forEachIndexed":I
    .end local v17    # "index$iv":I
    new-array v3, v4, [B

    fill-array-data v3, :array_18

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_19

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/16 v5, 0x9

    new-array v5, v5, [B

    fill-array-data v5, :array_1a

    new-array v6, v4, [B

    fill-array-data v6, :array_1b

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x3

    new-array v6, v6, [B

    fill-array-data v6, :array_1c

    new-array v8, v4, [B

    fill-array-data v8, :array_1d

    invoke-static {v6, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x6

    new-array v8, v8, [B

    fill-array-data v8, :array_1e

    new-array v12, v4, [B

    fill-array-data v12, :array_1f

    invoke-static {v8, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v3, v5, v6, v4}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 270
    .local v12, "abis":Ljava/util/List;
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    move-object v13, v3

    .line 271
    .local v13, "rawLibs":Ljava/util/ArrayList;
    invoke-interface {v12}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 272
    .local v4, "abi":Ljava/lang/String;
    sget-object v5, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    invoke-virtual {v5, v2, v4}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->loadLib(Landroid/content/Context;Ljava/lang/String;)[B

    move-result-object v5

    if-nez v5, :cond_b

    goto :goto_4

    .line 273
    .local v5, "lib":[B
    :cond_b
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "lib/"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, "/libsync.so"

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v6

    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    .line 275
    .end local v4    # "abi":Ljava/lang/String;
    .end local v5    # "lib":[B
    :cond_c
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_d

    .line 276
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x29

    new-array v5, v4, [B

    fill-array-data v5, :array_20

    const/16 v6, 0x8

    new-array v8, v6, [B

    fill-array-data v8, :array_21

    invoke-static {v5, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v2, v5}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 277
    sget-object v3, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    new-array v4, v4, [B

    fill-array-data v4, :array_22

    new-array v5, v6, [B

    fill-array-data v5, :array_23

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v3, 0x0

    return v3

    .line 280
    :cond_d
    sget-object v3, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v3}, Lcom/softworks/ytlite/n;->b5()Ljava/lang/String;

    move-result-object v6

    .line 293
    .local v6, "b5":Ljava/lang/String;
    move-object v3, v7

    check-cast v3, Ljava/util/List;

    invoke-direct {v1, v9, v3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->computeDexDigest(Ljava/io/File;Ljava/util/List;)[B

    move-result-object v17

    .line 294
    .local v17, "digest0":[B
    if-nez v17, :cond_e

    .line 295
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x21

    new-array v4, v4, [B

    fill-array-data v4, :array_24

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_25

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v3, 0x0

    return v3

    .line 297
    :cond_e
    move-object/from16 v5, v17

    .line 298
    .local v5, "dexDigest":[B
    sget-object v3, Lcom/softworks/ytlite/patcher/ApkSigner;->INSTANCE:Lcom/softworks/ytlite/patcher/ApkSigner;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ApkSigner;->certDigestSha256()[B

    move-result-object v3

    invoke-static {v5, v3}, Lkotlin/collections/ArraysKt;->plus([B[B)[B

    move-result-object v4

    .line 299
    .local v4, "pinPayload":[B
    invoke-static {v13, v6, v4}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore$bakeLibs(Ljava/util/ArrayList;Ljava/lang/String;[B)Ljava/util/List;

    move-result-object v8

    if-nez v8, :cond_f

    move-object v3, v1

    check-cast v3, Lcom/softworks/ytlite/patcher/PatcherEngine;

    .local v3, "$this$patchCore_u24lambda_u244":Lcom/softworks/ytlite/patcher/PatcherEngine;
    const/4 v8, 0x0

    .line 300
    .local v8, "$i$a$-run-PatcherEngine$patchCore$addLibs$1":I
    move-object/from16 v16, v3

    .end local v3    # "$this$patchCore_u24lambda_u244":Lcom/softworks/ytlite/patcher/PatcherEngine;
    .local v16, "$this$patchCore_u24lambda_u244":Lcom/softworks/ytlite/patcher/PatcherEngine;
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    move-object/from16 v18, v4

    .end local v4    # "pinPayload":[B
    .local v18, "pinPayload":[B
    const/16 v4, 0x19

    new-array v4, v4, [B

    fill-array-data v4, :array_26

    move-object/from16 v19, v5

    const/16 v5, 0x8

    .end local v5    # "dexDigest":[B
    .local v19, "dexDigest":[B
    new-array v5, v5, [B

    fill-array-data v5, :array_27

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v3, 0x0

    return v3

    .end local v8    # "$i$a$-run-PatcherEngine$patchCore$addLibs$1":I
    .end local v16    # "$this$patchCore_u24lambda_u244":Lcom/softworks/ytlite/patcher/PatcherEngine;
    .end local v18    # "pinPayload":[B
    .end local v19    # "dexDigest":[B
    .restart local v4    # "pinPayload":[B
    .restart local v5    # "dexDigest":[B
    :cond_f
    move-object/from16 v18, v4

    move-object/from16 v19, v5

    const/16 v5, 0x8

    .line 308
    .end local v4    # "pinPayload":[B
    .end local v5    # "dexDigest":[B
    .local v8, "addLibs":Ljava/util/List;
    .restart local v18    # "pinPayload":[B
    .restart local v19    # "dexDigest":[B
    const/16 v3, 0x14

    new-array v4, v3, [B

    fill-array-data v4, :array_28

    new-array v3, v5, [B

    fill-array-data v3, :array_29

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v25

    .line 309
    const/16 v3, 0x10

    new-array v3, v3, [B

    fill-array-data v3, :array_2a

    new-array v4, v5, [B

    fill-array-data v4, :array_2b

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v26

    .line 308
    nop

    .line 310
    const/16 v3, 0x11

    new-array v3, v3, [B

    fill-array-data v3, :array_2c

    new-array v4, v5, [B

    fill-array-data v4, :array_2d

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v27

    .line 308
    nop

    .line 311
    const/16 v3, 0x13

    new-array v3, v3, [B

    fill-array-data v3, :array_2e

    new-array v4, v5, [B

    fill-array-data v4, :array_2f

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v28

    .line 308
    nop

    .line 312
    const/16 v3, 0x14

    new-array v4, v3, [B

    fill-array-data v4, :array_30

    new-array v3, v5, [B

    fill-array-data v3, :array_31

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v29

    .line 308
    nop

    .line 313
    const/16 v3, 0x14

    new-array v3, v3, [B

    fill-array-data v3, :array_32

    new-array v4, v5, [B

    fill-array-data v4, :array_33

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v30

    .line 308
    nop

    .line 314
    const/16 v3, 0x15

    new-array v3, v3, [B

    fill-array-data v3, :array_34

    new-array v4, v5, [B

    fill-array-data v4, :array_35

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v31

    filled-new-array/range {v25 .. v31}, [Ljava/lang/String;

    move-result-object v3

    .line 308
    nop

    .line 307
    invoke-static {v3}, Lkotlin/collections/SetsKt;->setOf([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v20

    .line 324
    .local v20, "deleteEntries":Ljava/util/Set;
    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v9, v19

    .end local v19    # "dexDigest":[B
    .local v9, "dexDigest":[B
    move-object v5, v0

    move-object/from16 v19, v11

    move-object v11, v6

    .end local v6    # "b5":Ljava/lang/String;
    .local v11, "b5":Ljava/lang/String;
    .local v19, "dexList":Ljava/util/List;
    move-object v6, v7

    move-object/from16 v21, v7

    .end local v7    # "addDex":Ljava/util/ArrayList;
    .local v21, "addDex":Ljava/util/ArrayList;
    move-object/from16 v7, v20

    invoke-static/range {v3 .. v8}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore$rebuild(Ljava/io/File;Ljava/io/File;[BLjava/util/ArrayList;Ljava/util/Set;Ljava/util/List;)Z

    move-result v3

    if-nez v3, :cond_10

    .line 325
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x12

    new-array v4, v4, [B

    fill-array-data v4, :array_36

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_37

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v3, 0x0

    return v3

    .line 331
    :cond_10
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v3

    invoke-direct {v1, v10, v3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->computeDexDigest(Ljava/io/File;Ljava/util/List;)[B

    move-result-object v7

    .line 332
    .local v7, "actualDigest":[B
    if-eqz v7, :cond_13

    invoke-static {v7, v9}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v3

    if-nez v3, :cond_13

    .line 333
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x42

    new-array v4, v4, [B

    fill-array-data v4, :array_38

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_39

    invoke-static {v4, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V

    .line 334
    move-object v9, v7

    .line 335
    sget-object v3, Lcom/softworks/ytlite/patcher/ApkSigner;->INSTANCE:Lcom/softworks/ytlite/patcher/ApkSigner;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ApkSigner;->certDigestSha256()[B

    move-result-object v3

    invoke-static {v9, v3}, Lkotlin/collections/ArraysKt;->plus([B[B)[B

    move-result-object v6

    .line 336
    .end local v18    # "pinPayload":[B
    .local v6, "pinPayload":[B
    invoke-static {v13, v11, v6}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore$bakeLibs(Ljava/util/ArrayList;Ljava/lang/String;[B)Ljava/util/List;

    move-result-object v3

    if-nez v3, :cond_11

    move-object v3, v1

    check-cast v3, Lcom/softworks/ytlite/patcher/PatcherEngine;

    .local v3, "$this$patchCore_u24lambda_u245":Lcom/softworks/ytlite/patcher/PatcherEngine;
    const/4 v4, 0x0

    .line 337
    .local v4, "$i$a$-run-PatcherEngine$patchCore$2":I
    sget-object v5, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v1, 0x1c

    new-array v1, v1, [B

    fill-array-data v1, :array_3a

    move-object/from16 v16, v3

    const/16 v3, 0x8

    .end local v3    # "$this$patchCore_u24lambda_u245":Lcom/softworks/ytlite/patcher/PatcherEngine;
    .local v16, "$this$patchCore_u24lambda_u245":Lcom/softworks/ytlite/patcher/PatcherEngine;
    new-array v3, v3, [B

    fill-array-data v3, :array_3b

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v2, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v1, 0x0

    return v1

    .end local v4    # "$i$a$-run-PatcherEngine$patchCore$2":I
    .end local v16    # "$this$patchCore_u24lambda_u245":Lcom/softworks/ytlite/patcher/PatcherEngine;
    :cond_11
    move-object v8, v3

    .line 339
    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object v5, v0

    move-object v1, v6

    .end local v6    # "pinPayload":[B
    .local v1, "pinPayload":[B
    move-object/from16 v6, v21

    move-object/from16 v22, v7

    .end local v7    # "actualDigest":[B
    .local v22, "actualDigest":[B
    move-object/from16 v7, v20

    invoke-static/range {v3 .. v8}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore$rebuild(Ljava/io/File;Ljava/io/File;[BLjava/util/ArrayList;Ljava/util/Set;Ljava/util/List;)Z

    move-result v3

    if-nez v3, :cond_12

    .line 340
    sget-object v3, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v4, 0x1c

    new-array v4, v4, [B

    fill-array-data v4, :array_3c

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_3d

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    const/4 v3, 0x0

    return v3

    .line 339
    :cond_12
    move-object v4, v1

    move-object v5, v9

    goto :goto_5

    .line 332
    .end local v1    # "pinPayload":[B
    .end local v22    # "actualDigest":[B
    .restart local v7    # "actualDigest":[B
    .restart local v18    # "pinPayload":[B
    :cond_13
    move-object/from16 v22, v7

    .line 345
    .end local v7    # "actualDigest":[B
    .restart local v22    # "actualDigest":[B
    move-object v5, v9

    move-object/from16 v4, v18

    .end local v9    # "dexDigest":[B
    .end local v18    # "pinPayload":[B
    .local v4, "pinPayload":[B
    .restart local v5    # "dexDigest":[B
    :goto_5
    invoke-virtual/range {p4 .. p4}, Ljava/io/File;->delete()Z

    .line 346
    sget-object v1, Lcom/softworks/ytlite/patcher/ApkSigner;->INSTANCE:Lcom/softworks/ytlite/patcher/ApkSigner;

    move-object/from16 v3, p4

    invoke-virtual {v1, v2, v10, v3}, Lcom/softworks/ytlite/patcher/ApkSigner;->sign(Landroid/content/Context;Ljava/io/File;Ljava/io/File;)Z

    move-result v1

    .line 347
    .local v1, "signed":Z
    invoke-virtual/range {p3 .. p3}, Ljava/io/File;->delete()Z

    .line 348
    if-nez v1, :cond_14

    .line 349
    sget-object v6, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v7, 0x20

    new-array v7, v7, [B

    fill-array-data v7, :array_3e

    const/16 v9, 0x8

    new-array v9, v9, [B

    fill-array-data v9, :array_3f

    invoke-static {v7, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v2, v7}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 350
    invoke-virtual/range {p4 .. p4}, Ljava/io/File;->delete()Z

    const/4 v6, 0x0

    return v6

    .line 352
    :cond_14
    sget-object v6, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-virtual/range {p4 .. p4}, Ljava/io/File;->length()J

    move-result-wide v23

    const/16 v7, 0x400

    move-object v9, v0

    move/from16 v16, v1

    .end local v0    # "edited":[B
    .end local v1    # "signed":Z
    .local v9, "edited":[B
    .local v16, "signed":Z
    int-to-long v0, v7

    div-long v0, v23, v0

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "signed OK: "

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, " KB"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v2, v0}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V

    .line 353
    const/4 v0, 0x1

    return v0

    nop

    :array_0
    .array-data 1
        -0x36t
        -0x39t
        -0x12t
        0x42t
        -0x4bt
        -0x30t
        -0x54t
        0x14t
        -0x18t
        -0x77t
        -0x9t
        0x44t
        -0x1ft
        -0x6ft
        -0x7ft
        0x36t
        -0x3at
        -0x38t
        -0x6t
        0x4et
        -0x1ft
        -0x80t
        -0x74t
        0x30t
        -0x40t
        -0x3ft
        -0x5t
        0x53t
        -0x1ft
        -0x28t
        -0x7ft
        0x2dt
        -0x3ft
        -0x26t
        -0x19t
        0x59t
        -0x5et
        -0x22t
        -0x62t
        0x2bt
        -0x7dt
        -0x27t
        -0x9t
        0x59t
        -0x1ft
        -0x7dt
        -0x7ft
        0x2bt
        -0x29t
        -0x77t
        -0x8t
        0x58t
        -0x4ct
        -0x62t
        -0x77t
        0x6dt
        -0x7dt
        0x4bt
        0x1et
        -0x5dt
        -0x1ft
        -0x7bt
        -0x62t
        0x21t
        -0x7dt
        -0x23t
        -0xat
        0x52t
        -0x1ft
        -0x41t
        -0x41t
        0xdt
        -0x1ct
        -0x20t
        -0x30t
        0x76t
        -0x73t
        -0x30t
        -0x68t
        0x2at
        -0x29t
        -0x3at
        -0x15t
        0x54t
        -0x57t
        -0x6bt
        -0x77t
        0x64t
        -0x1et
        -0x7t
        -0x2bt
    .end array-data

    :array_1
    .array-data 1
        -0x5dt
        -0x57t
        -0x62t
        0x37t
        -0x3ft
        -0x10t
        -0x13t
        0x44t
    .end array-data

    :array_2
    .array-data 1
        -0x64t
        0x3t
        -0x3t
        0x25t
        -0x42t
        0x68t
        0x68t
        -0x61t
        -0x42t
        0x4dt
        -0x1ct
        0x23t
        -0x16t
        0x29t
        0x45t
        -0x43t
        -0x70t
        0xct
        -0x17t
        0x29t
        -0x16t
        0x38t
        0x48t
        -0x45t
        -0x6at
        0x5t
        -0x18t
        0x34t
    .end array-data

    :array_3
    .array-data 1
        -0xbt
        0x6dt
        -0x73t
        0x50t
        -0x36t
        0x48t
        0x29t
        -0x31t
    .end array-data

    :array_4
    .array-data 1
        0x3dt
        0x3t
        -0x19t
        -0x40t
        -0x12t
        -0x24t
        0x43t
        0x79t
        0x1dt
        0x3t
        -0x16t
        -0x2ct
        -0x1ct
        -0x3at
        0x53t
        0x1at
        0x4t
        0x0t
        -0x11t
    .end array-data

    :array_5
    .array-data 1
        0x7ct
        0x6dt
        -0x7dt
        -0x4et
        -0x7ft
        -0x4bt
        0x27t
        0x34t
    .end array-data

    :array_6
    .array-data 1
        -0x5t
        -0xet
        0x45t
        -0x25t
        0x5bt
        0xdt
        0x24t
        0x5dt
        -0x4t
        -0x7t
        0x28t
        -0x5t
        0x5bt
        0x0t
        0x30t
        0x57t
        -0x1at
        -0x17t
        0x4bt
        -0x1et
        0x58t
        0x5t
        0x76t
        0x5bt
        -0x5t
        -0x43t
        0x24t
        -0x36t
        0x7et
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x6bt
        -0x63t
        0x65t
        -0x66t
        0x35t
        0x69t
        0x56t
        0x32t
    .end array-data

    :array_8
    .array-data 1
        -0x6ft
        -0x4t
        -0x72t
        -0x7ct
        -0x54t
        0x7et
        0x2et
        0x4bt
        -0x6at
        -0x9t
        -0x1dt
        -0x5ct
        -0x54t
        0x73t
        0x3at
        0x41t
        -0x74t
        -0x19t
        -0x80t
        -0x43t
        -0x51t
        0x76t
        0x7ct
        0x4dt
        -0x6ft
        -0x4dt
        -0x11t
        -0x6bt
        -0x77t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x1t
        -0x6dt
        -0x52t
        -0x3bt
        -0x3et
        0x1at
        0x5ct
        0x24t
    .end array-data

    :array_a
    .array-data 1
        -0x67t
        -0x57t
        -0x77t
        0x7dt
        0xct
        -0x1t
        0x7at
        0x24t
        -0x6ft
        -0x4at
        -0x69t
    .end array-data

    :array_b
    .array-data 1
        -0x8t
        -0x27t
        -0x7t
        0x11t
        0x65t
        -0x64t
        0x1bt
        0x50t
    .end array-data

    :array_c
    .array-data 1
        0x2t
        -0x5t
        0x5ct
        0x32t
        0x4at
        -0x29t
        0x12t
        0xat
        0x4bt
        -0xct
        0xct
        0x24t
        0x51t
        -0x67t
        0x1dt
        0x10t
        0xct
        -0x4bt
        0x5ft
        0x37t
        0x52t
        -0x62t
        0xft
        0x59t
        0x43t
        -0x5t
        0x43t
        0x67t
        0x2t
        -0x6at
        0xbt
        0x9t
        0x7t
        -0x4t
        0x4ft
        0x26t
        0x4at
        -0x62t
        0x14t
        0x17t
        0x55t
        -0x44t
        0xct
        -0x5bt
        -0x42t
        0x63t
        0x5bt
        0x9t
        0xat
        -0x1ft
        0x4ft
        0x2ft
        0x1et
        -0x7dt
        0x13t
        0x1ct
        0x4bt
        -0xdt
        0x59t
        0x2bt
        0x52t
        -0x29t
        0x23t
        0x38t
        0x3bt
        -0x22t
        0x3t
        0x6t
        0x6et
        -0x44t
        0x28t
        0x59t
        0x8t
        -0x6t
        0x42t
        0x33t
        0x5ft
        -0x62t
        0x15t
        0x1ct
        0x19t
        -0x4bt
        0x45t
        0x29t
        0x4dt
        -0x7dt
        0x1et
        0x18t
        0xft
    .end array-data

    nop

    :array_d
    .array-data 1
        0x6bt
        -0x6bt
        0x2ct
        0x47t
        0x3et
        -0x9t
        0x7bt
        0x79t
    .end array-data

    :array_e
    .array-data 1
        -0x57t
        0x6et
        0x4ft
        0x16t
        -0x3t
        -0x66t
        -0x7t
        -0x69t
        -0x1ct
        0x6at
        0x45t
        0x16t
        -0x11t
        -0x21t
        -0x14t
        -0x7et
        -0x53t
        0x63t
        0x44t
        0x1bt
    .end array-data

    :array_f
    .array-data 1
        -0x3ct
        0xft
        0x21t
        0x7ft
        -0x65t
        -0x1t
        -0x76t
        -0x1dt
    .end array-data

    :array_10
    .array-data 1
        -0x7bt
        0xbt
        0x2bt
        0x3ct
        0x52t
        -0x54t
        0x35t
        0x77t
        -0x38t
        0xft
        0x21t
        0x3ct
        0x40t
        -0x17t
        0x20t
        0x62t
        -0x7ft
        0x6t
        0x20t
        0x31t
    .end array-data

    :array_11
    .array-data 1
        -0x18t
        0x6at
        0x45t
        0x55t
        0x34t
        -0x37t
        0x46t
        0x3t
    .end array-data

    :array_12
    .array-data 1
        0x72t
        0x43t
        -0x78t
        -0x79t
        0x45t
        -0x51t
        0x27t
        0x24t
        0x73t
        0x59t
        -0x3at
        -0x79t
        0x0t
        -0x42t
        0x69t
        0x62t
        0x6ct
        0x4dt
        -0x24t
        -0x80t
        0x48t
        -0x4et
        0x75t
        0x62t
        0x7dt
        0x5ct
        -0x3dt
    .end array-data

    :array_13
    .array-data 1
        0x1ct
        0x2ct
        -0x58t
        -0x1dt
        0x20t
        -0x29t
        0x7t
        0x42t
    .end array-data

    :array_14
    .array-data 1
        0x2dt
        0x63t
        -0x1ft
        0x73t
        0x23t
        0x6at
        0x72t
        -0x29t
        0x2ct
        0x79t
        -0x51t
        0x73t
        0x66t
        0x7bt
        0x3ct
        -0x6ft
        0x33t
        0x6dt
        -0x4bt
        0x74t
        0x2et
        0x77t
        0x20t
        -0x6ft
        0x22t
        0x7ct
        -0x56t
    .end array-data

    :array_15
    .array-data 1
        0x43t
        0xct
        -0x3ft
        0x17t
        0x46t
        0x12t
        0x52t
        -0x4ft
    .end array-data

    :array_16
    .array-data 1
        -0x4at
        -0x54t
        0x3ct
        -0xdt
        -0x1bt
        -0x28t
        0x51t
        -0x1ct
        -0x4ft
        -0x5bt
        0x25t
    .end array-data

    :array_17
    .array-data 1
        -0x2bt
        -0x40t
        0x5dt
        -0x80t
        -0x6at
        -0x43t
        0x22t
        -0x36t
    .end array-data

    :array_18
    .array-data 1
        -0x10t
        0x47t
        0x6dt
        -0x7bt
        -0x73t
        -0x4t
        0x27t
        0x24t
        -0x19t
        0x2t
        0x61t
    .end array-data

    :array_19
    .array-data 1
        -0x6ft
        0x35t
        0x0t
        -0x20t
        -0x14t
        -0x62t
        0x4et
        0x9t
    .end array-data

    :array_1a
    .array-data 1
        -0x2ft
        -0x45t
        -0x65t
        -0x4et
        0x34t
        -0x34t
        -0x1dt
        0x4t
        -0x2ft
    .end array-data

    nop

    :array_1b
    .array-data 1
        -0x50t
        -0x37t
        -0xat
        -0x7ct
        0x0t
        -0x1ft
        -0x6bt
        0x3ct
    .end array-data

    :array_1c
    .array-data 1
        -0x29t
        0x5ft
        0x5ct
    .end array-data

    :array_1d
    .array-data 1
        -0x51t
        0x67t
        0x6at
        0x19t
        0xdt
        0x78t
        0x68t
        -0x69t
    .end array-data

    :array_1e
    .array-data 1
        -0x43t
        -0x23t
        0x53t
        0x9t
        0x31t
        0x50t
    .end array-data

    nop

    :array_1f
    .array-data 1
        -0x3bt
        -0x1bt
        0x65t
        0x56t
        0x7t
        0x64t
        0x6ft
        0x4et
    .end array-data

    :array_20
    .array-data 1
        -0xat
        -0x75t
        -0x6t
        0x6at
        0x1et
        -0x3at
        -0x37t
        -0x1at
        -0x9t
        -0x75t
        -0x15t
        0x6at
        0xet
        -0x3at
        -0x33t
        -0x1at
        -0xdt
        -0x74t
        -0x48t
        0x69t
        0x6t
        -0x24t
        -0x37t
        -0x52t
        -0x1t
        -0x70t
        -0x48t
        0x78t
        0x17t
        -0x3dt
        -0x76t
        -0x12t
        -0x5t
        -0x72t
        -0xct
        0x39t
        0x6t
        -0x36t
        -0x3dt
        -0x4bt
        -0x4dt
    .end array-data

    nop

    :array_21
    .array-data 1
        -0x66t
        -0x1et
        -0x68t
        0x19t
        0x67t
        -0x58t
        -0x56t
        -0x3at
    .end array-data

    :array_22
    .array-data 1
        0x4at
        0x72t
        -0x8t
        -0x1at
        0x16t
        -0x7at
        -0x14t
        -0x6t
        0x4bt
        0x72t
        -0x17t
        -0x1at
        0x6t
        -0x7at
        -0x18t
        -0x6t
        0x4ft
        0x75t
        -0x46t
        -0x1bt
        0xet
        -0x64t
        -0x14t
        -0x4et
        0x43t
        0x69t
        -0x46t
        -0xct
        0x1ft
        -0x7dt
        -0x51t
        -0xet
        0x47t
        0x77t
        -0xat
        -0x4bt
        0xet
        -0x76t
        -0x1at
        -0x57t
        0xft
    .end array-data

    nop

    :array_23
    .array-data 1
        0x26t
        0x1bt
        -0x66t
        -0x6bt
        0x6ft
        -0x18t
        -0x71t
        -0x26t
    .end array-data

    :array_24
    .array-data 1
        0x66t
        0x43t
        0x1ft
        0x37t
        0x7at
        -0x20t
        0x3ft
        -0x1dt
        0x71t
        0xct
        0x2t
        0x3at
        0x6dt
        -0x58t
        0x71t
        -0x18t
        0x60t
        0x54t
        0x4at
        0x3dt
        0x71t
        -0x4et
        0x71t
        -0x1et
        0x64t
        0x58t
        0x3t
        0x2dt
        0x7bt
        -0x20t
        0x21t
        -0x1bt
        0x6bt
    .end array-data

    nop

    :array_25
    .array-data 1
        0x5t
        0x2ct
        0x6at
        0x5bt
        0x1et
        -0x40t
        0x51t
        -0x74t
    .end array-data

    :array_26
    .array-data 1
        -0x4t
        0x6bt
        0x72t
        -0x5bt
        0x59t
        -0x21t
        0x67t
        -0x13t
        -0x50t
        0x71t
        0x7ct
        -0x16t
        0x5et
        -0x7at
        0x6bt
        -0x11t
        -0x5t
        0x67t
        0x30t
        -0x1dt
        0x4bt
        -0x31t
        0x65t
        -0x15t
        -0xct
    .end array-data

    nop

    :array_27
    .array-data 1
        -0x70t
        0x2t
        0x10t
        -0x7bt
        0x2at
        -0x5at
        0x9t
        -0x72t
    .end array-data

    :array_28
    .array-data 1
        0x6t
        -0x38t
        -0x24t
        -0x39t
        -0x18t
        -0x1ct
        0x51t
        -0x5at
        0x64t
        -0x40t
        -0x37t
        -0x38t
        -0x74t
        -0x15t
        0x5at
        -0x4dt
        0x1ft
        -0x5dt
        -0x3bt
        -0x40t
    .end array-data

    :array_29
    .array-data 1
        0x4bt
        -0x73t
        -0x78t
        -0x7at
        -0x3bt
        -0x53t
        0x1ft
        -0x20t
    .end array-data

    :array_2a
    .array-data 1
        0x4ft
        0x22t
        -0x31t
        0x2bt
        0x50t
        0xdt
        0x7t
        -0x6at
        0x2dt
        0x24t
        -0x22t
        0x38t
        0x29t
        0x6at
        0x1at
        -0x6at
    .end array-data

    :array_2b
    .array-data 1
        0x2t
        0x67t
        -0x65t
        0x6at
        0x7dt
        0x44t
        0x49t
        -0x30t
    .end array-data

    :array_2c
    .array-data 1
        -0x25t
        -0x67t
        -0x71t
        0x49t
        0x13t
        -0x4ft
        -0x7ft
        0x3et
        -0x47t
        -0x61t
        -0x62t
        0x5at
        0x6at
        -0x2at
        -0x63t
        0x2bt
        -0x29t
    .end array-data

    nop

    :array_2d
    .array-data 1
        -0x6at
        -0x24t
        -0x25t
        0x8t
        0x3et
        -0x8t
        -0x31t
        0x78t
    .end array-data

    :array_2e
    .array-data 1
        -0x35t
        0x35t
        0x49t
        0x6ft
        -0x74t
        -0x3bt
        -0x61t
        0xct
        -0x57t
        0x31t
        0x53t
        0x6at
        -0xdt
        -0x3dt
        -0x68t
        0xet
        -0x58t
        0x23t
        0x5bt
    .end array-data

    :array_2f
    .array-data 1
        -0x7at
        0x70t
        0x1dt
        0x2et
        -0x5ft
        -0x74t
        -0x2ft
        0x4at
    .end array-data

    :array_30
    .array-data 1
        -0x4at
        -0x31t
        0x21t
        -0x69t
        0x4et
        -0x15t
        0x56t
        0xet
        -0x2ct
        -0x35t
        0x3bt
        -0x6et
        0x31t
        -0x13t
        0x51t
        0xct
        -0x2bt
        -0x28t
        0x26t
        -0x69t
    .end array-data

    :array_31
    .array-data 1
        -0x5t
        -0x76t
        0x75t
        -0x2at
        0x63t
        -0x5et
        0x18t
        0x48t
    .end array-data

    :array_32
    .array-data 1
        -0x69t
        0x19t
        -0x3dt
        -0x54t
        0x5et
        0x72t
        0x57t
        -0x69t
        -0xbt
        0x1dt
        -0x27t
        -0x57t
        0x21t
        0x74t
        0x50t
        -0x6bt
        -0x62t
        0x72t
        -0x3ct
        -0x55t
    .end array-data

    :array_33
    .array-data 1
        -0x26t
        0x5ct
        -0x69t
        -0x13t
        0x73t
        0x3bt
        0x19t
        -0x2ft
    .end array-data

    :array_34
    .array-data 1
        -0x24t
        -0x54t
        0x7t
        0x5et
        -0x33t
        0x71t
        0x19t
        0x6ft
        -0x42t
        -0x58t
        0x1dt
        0x5bt
        -0x4et
        0x77t
        0x1et
        0x6dt
        -0x2bt
        -0x39t
        0x1t
        0x4ct
        -0x5ft
    .end array-data

    nop

    :array_35
    .array-data 1
        -0x6ft
        -0x17t
        0x53t
        0x1ft
        -0x20t
        0x38t
        0x57t
        0x29t
    .end array-data

    :array_36
    .array-data 1
        -0x21t
        0x39t
        0x40t
        0x77t
        -0x6bt
        -0x3at
        -0x2dt
        -0x34t
        -0x9t
        0x5t
        0x6ft
        0x77t
        -0x7ft
        -0x3et
        -0x28t
        -0x2bt
        -0x5t
        0xdt
    .end array-data

    nop

    :array_37
    .array-data 1
        -0x62t
        0x69t
        0xbt
        0x57t
        -0x19t
        -0x5dt
        -0x4ft
        -0x47t
    .end array-data

    :array_38
    .array-data 1
        -0x73t
        -0x52t
        0x1at
        0x45t
        -0x75t
        0x75t
        -0xet
        -0x56t
        -0x66t
        -0x41t
        0x42t
        0x1t
        -0x63t
        0x75t
        -0xdt
        -0x45t
        -0x74t
        -0x51t
        0x42t
        0x4t
        -0x77t
        0x68t
        -0x10t
        -0x43t
        -0x37t
        -0x47t
        0x7t
        0x7t
        -0x66t
        0x75t
        -0x7t
        -0x55t
        -0x37t
        0x29t
        -0x1et
        -0xft
        -0x31t
        0x6et
        -0x10t
        -0x1et
        -0x75t
        -0x56t
        0x9t
        0xct
        -0x7ft
        0x7bt
        -0x4bt
        -0x41t
        -0x80t
        -0x5bt
        0x42t
        0x3t
        -0x63t
        0x73t
        -0x8t
        -0x11t
        -0x7at
        -0x42t
        0x16t
        0x15t
        -0x66t
        0x68t
        -0x4bt
        -0x72t
        -0x47t
        -0x80t
    .end array-data

    nop

    :array_39
    .array-data 1
        -0x17t
        -0x35t
        0x62t
        0x65t
        -0x11t
        0x1ct
        -0x6bt
        -0x31t
    .end array-data

    :array_3a
    .array-data 1
        -0x1t
        0x64t
        0x69t
        0x5et
        -0x5t
        0x18t
        0x62t
        -0x4dt
        -0x4dt
        0x7et
        0x67t
        0x11t
        -0x4t
        0x41t
        0x7et
        -0x4bt
        -0x42t
        0x6ft
        0x6at
        0x15t
        -0x13t
        0x41t
        0x6at
        -0x4ft
        -0x6t
        0x61t
        0x6et
        0x1at
    .end array-data

    :array_3b
    .array-data 1
        -0x6dt
        0xdt
        0xbt
        0x7et
        -0x78t
        0x61t
        0xct
        -0x30t
    .end array-data

    :array_3c
    .array-data 1
        -0x4bt
        -0x46t
        -0x57t
        0x75t
        0x40t
        0x18t
        0x6t
        -0x3ct
        -0x63t
        -0x7at
        -0x7at
        0x75t
        0x1at
        0xft
        0x1t
        -0x64t
        -0x6at
        -0x75t
        -0x77t
        0x30t
        0x1bt
        0x5dt
        0x2t
        -0x30t
        -0x63t
        -0x7at
        -0x79t
        0x31t
    .end array-data

    :array_3d
    .array-data 1
        -0xct
        -0x16t
        -0x1et
        0x55t
        0x32t
        0x7dt
        0x64t
        -0x4ft
    .end array-data

    :array_3e
    .array-data 1
        0x63t
        -0x63t
        -0xft
        -0x16t
        0x1ct
        -0x23t
        0xbt
        0x76t
        0x76t
        -0x6bt
        -0x1t
        -0x18t
        0x10t
        -0x29t
        0x4ct
        0x7et
        0x63t
        -0x6ft
        -0xdt
        -0x5ct
        0x6t
        -0x39t
        0xdt
        0x35t
        0x7bt
        -0x2ct
        -0x9t
        -0x1at
        0x1at
        -0x3bt
        0x9t
        0x7ft
    .end array-data

    :array_3f
    .array-data 1
        0x10t
        -0xct
        -0x6at
        -0x7ct
        0x75t
        -0x4dt
        0x6ct
        0x56t
    .end array-data
.end method

.method private static final patchCore$bakeLibs(Ljava/util/ArrayList;Ljava/lang/String;[B)Ljava/util/List;
    .locals 7
    .param p0, "rawLibs"    # Ljava/util/ArrayList;
    .param p1, "b5"    # Ljava/lang/String;
    .param p2, "pinPayload"    # [B
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;",
            "Ljava/lang/String;",
            "[B)",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;"
        }
    .end annotation

    .line 283
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 284
    .local v0, "out":Ljava/util/ArrayList;
    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lkotlin/Pair;

    invoke-virtual {v2}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    .local v3, "path":Ljava/lang/String;
    invoke-virtual {v2}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    .line 285
    .local v2, "raw":[B
    sget-object v4, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    invoke-virtual {v4, v2, p1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->bakeRemoteSlot([BLjava/lang/String;)[B

    move-result-object v4

    const/4 v5, 0x0

    if-nez v4, :cond_0

    return-object v5

    .line 286
    .local v4, "withRemote":[B
    :cond_0
    sget-object v6, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    invoke-virtual {v6, v4, p2}, Lcom/softworks/ytlite/patcher/PatcherEngine;->bakePinSlot([B[B)[B

    move-result-object v6

    if-nez v6, :cond_1

    return-object v5

    :cond_1
    move-object v5, v6

    .line 287
    .local v5, "baked":[B
    invoke-static {v3, v5}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 289
    .end local v2    # "raw":[B
    .end local v3    # "path":Ljava/lang/String;
    .end local v4    # "withRemote":[B
    .end local v5    # "baked":[B
    :cond_2
    move-object v1, v0

    check-cast v1, Ljava/util/List;

    return-object v1
.end method

.method private static final patchCore$rebuild(Ljava/io/File;Ljava/io/File;[BLjava/util/ArrayList;Ljava/util/Set;Ljava/util/List;)Z
    .locals 9
    .param p0, "$srcApk"    # Ljava/io/File;
    .param p1, "$tmp"    # Ljava/io/File;
    .param p2, "edited"    # [B
    .param p3, "addDex"    # Ljava/util/ArrayList;
    .param p4, "deleteEntries"    # Ljava/util/Set;
    .param p5, "libs"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "[B",
            "Ljava/util/ArrayList<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;)Z"
        }
    .end annotation

    .line 317
    sget-object v0, Lcom/softworks/ytlite/ApkRebuilder;->INSTANCE:Lcom/softworks/ytlite/ApkRebuilder;

    .line 318
    nop

    .line 319
    nop

    .line 320
    const/16 v1, 0x13

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v1}, Lkotlin/collections/MapsKt;->mapOf(Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v3

    .line 321
    move-object v1, p3

    check-cast v1, Ljava/util/Collection;

    move-object v2, p5

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v1, v2}, Lkotlin/collections/CollectionsKt;->plus(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    .line 322
    nop

    .line 317
    const/4 v6, 0x0

    const/16 v7, 0x20

    const/4 v8, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v5, p4

    invoke-static/range {v0 .. v8}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$default(Lcom/softworks/ytlite/ApkRebuilder;Ljava/io/File;Ljava/io/File;Ljava/util/Map;Ljava/util/List;Ljava/util/Set;ZILjava/lang/Object;)Z

    move-result v0

    .line 323
    return v0

    nop

    :array_0
    .array-data 1
        -0x71t
        -0x4at
        -0x2t
        0x78t
        -0x11t
        0x4ft
        -0x17t
        0x14t
        -0x51t
        -0x4at
        -0xdt
        0x6ct
        -0x1bt
        0x55t
        -0x7t
        0x77t
        -0x4at
        -0x4bt
        -0xat
    .end array-data

    :array_1
    .array-data 1
        -0x32t
        -0x28t
        -0x66t
        0xat
        -0x80t
        0x26t
        -0x73t
        0x59t
    .end array-data
.end method

.method private final patchSingle(Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;)Ljava/lang/String;
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "srcApk"    # Ljava/io/File;
    .param p3, "outputDir"    # Landroid/net/Uri;

    .line 173
    move-object/from16 v7, p1

    const-string v0, "patch done: "

    .line 174
    const/4 v8, 0x0

    const/16 v9, 0x8

    :try_start_0
    invoke-static/range {p2 .. p2}, Lkotlin/io/FilesKt;->getNameWithoutExtension(Ljava/io/File;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "_patched.apk"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object v10, v1

    .line 175
    .local v10, "outName":Ljava/lang/String;
    new-instance v1, Ljava/io/File;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    const/16 v3, 0xf

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    new-array v4, v9, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object v11, v1

    .line 176
    .local v11, "tmp":Ljava/io/File;
    new-instance v1, Ljava/io/File;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v2

    invoke-direct {v1, v2, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v12, v1

    .line 177
    .local v12, "signedCache":Ljava/io/File;
    move-object/from16 v13, p0

    move-object/from16 v14, p2

    :try_start_1
    invoke-direct {v13, v7, v14, v11, v12}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchCore(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Ljava/io/File;)Z

    move-result v1

    move v15, v1

    .line 178
    .local v15, "ok":Z
    if-nez v15, :cond_0

    .line 179
    invoke-virtual {v11}, Ljava/io/File;->delete()Z

    .line 180
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v1, 0x18

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v2, v9, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v7, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 181
    return-object v8

    .line 183
    :cond_0
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object v4, v12

    move-object/from16 v5, p3

    move-object v6, v10

    invoke-direct/range {v1 .. v6}, Lcom/softworks/ytlite/patcher/PatcherEngine;->deliver(Landroid/content/Context;Ljava/io/File;Ljava/io/File;Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 184
    .local v1, "finalPath":Ljava/lang/String;
    sget-object v2, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    invoke-virtual {v12}, Ljava/io/File;->length()J

    move-result-wide v3

    const/16 v5, 0x400

    int-to-long v5, v5

    div-long/2addr v3, v5

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, " ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " KB)"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 185
    sget-object v2, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v7, v0}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 186
    return-object v1

    .line 187
    .end local v1    # "finalPath":Ljava/lang/String;
    .end local v10    # "outName":Ljava/lang/String;
    .end local v11    # "tmp":Ljava/io/File;
    .end local v12    # "signedCache":Ljava/io/File;
    .end local v15    # "ok":Z
    :catchall_0
    move-exception v0

    goto :goto_0

    :catchall_1
    move-exception v0

    move-object/from16 v13, p0

    move-object/from16 v14, p2

    .line 188
    .local v0, "t":Ljava/lang/Throwable;
    :goto_0
    sget-object v1, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "patch failed: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v7, v2}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 189
    sget-object v1, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    const/16 v2, 0xc

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v9, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 190
    return-object v8

    nop

    :array_0
    .array-data 1
        0x64t
        -0x35t
        -0xat
        0x5dt
        -0x2t
        0x1t
        0x4ft
        0x2ct
        0x66t
        -0x35t
        -0xbt
        0x10t
        -0x9t
        0x14t
        0x40t
    .end array-data

    :array_1
    .array-data 1
        0x14t
        -0x56t
        -0x7et
        0x3et
        -0x6at
        0x64t
        0x2bt
        0x73t
    .end array-data

    :array_2
    .array-data 1
        0x2t
        0x7t
        -0x4ct
        0x71t
        -0x15t
        -0x20t
        -0x1et
        0x69t
        0x1bt
        0xat
        -0x5bt
        0x76t
        -0x5dt
        -0x18t
        -0x9t
        0x6dt
        0x17t
        0x46t
        -0x5ft
        0x70t
        -0x14t
        -0x4at
        -0x1ft
        0x21t
    .end array-data

    :array_3
    .array-data 1
        0x72t
        0x66t
        -0x40t
        0x12t
        -0x7dt
        -0x40t
        -0x7ct
        0x8t
    .end array-data

    :array_4
    .array-data 1
        -0x45t
        -0x2dt
        0x32t
        0x65t
        0xdt
        -0xct
        -0x42t
        -0x2et
        -0x5et
        -0x22t
        0x23t
        0x62t
    .end array-data

    :array_5
    .array-data 1
        -0x35t
        -0x4et
        0x46t
        0x6t
        0x65t
        -0x2ct
        -0x28t
        -0x4dt
    .end array-data
.end method

.method private final pickBaseEntry(Landroid/content/Context;Ljava/util/Map;)Ljava/lang/String;
    .locals 8
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "apkFiles"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/io/File;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 428
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x1

    const/16 v3, 0x8

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .local v4, "name":Ljava/lang/String;
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    .line 429
    .local v1, "f":Ljava/io/File;
    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    new-array v6, v3, [B

    fill-array-data v6, :array_0

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v6, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3, v2}, Lkotlin/text/StringsKt;->equals(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->manifestHasApp(Ljava/io/File;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v4

    .line 431
    .end local v1    # "f":Ljava/io/File;
    .end local v4    # "name":Ljava/lang/String;
    :cond_1
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .restart local v4    # "name":Ljava/lang/String;
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    .line 432
    .restart local v1    # "f":Ljava/io/File;
    invoke-direct {p0, v1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->manifestHasApp(Ljava/io/File;)Z

    move-result v5

    if-eqz v5, :cond_2

    return-object v4

    .line 434
    .end local v1    # "f":Ljava/io/File;
    .end local v4    # "name":Ljava/lang/String;
    :cond_3
    invoke-interface {p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .restart local v4    # "name":Ljava/lang/String;
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    .line 435
    .restart local v1    # "f":Ljava/io/File;
    new-instance v5, Ljava/io/File;

    invoke-direct {v5, v4}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    const/16 v6, 0xc

    new-array v6, v6, [B

    fill-array-data v6, :array_2

    new-array v7, v3, [B

    fill-array-data v7, :array_3

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v6, 0x4

    new-array v6, v6, [B

    fill-array-data v6, :array_4

    new-array v7, v3, [B

    fill-array-data v7, :array_5

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6, v2}, Lkotlin/text/StringsKt;->startsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_4

    return-object v4

    .line 437
    .end local v1    # "f":Ljava/io/File;
    .end local v4    # "name":Ljava/lang/String;
    :cond_5
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    const/16 v1, 0x33

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v2, v3, [B

    fill-array-data v2, :array_7

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 438
    const/4 v0, 0x0

    return-object v0

    nop

    :array_0
    .array-data 1
        -0x54t
        0x7ft
        0x76t
        -0x37t
        0x76t
        -0x28t
        0x1ct
        0x2at
    .end array-data

    :array_1
    .array-data 1
        -0x32t
        0x1et
        0x5t
        -0x54t
        0x58t
        -0x47t
        0x6ct
        0x41t
    .end array-data

    :array_2
    .array-data 1
        0x17t
        0x6et
        -0x75t
        0x5et
        -0x24t
        0x16t
        0x17t
        -0x3t
        0x5et
        0x25t
        -0x2ft
        0x39t
    .end array-data

    :array_3
    .array-data 1
        0x70t
        0xbt
        -0x1t
        0x10t
        -0x43t
        0x7bt
        0x72t
        -0x2bt
    .end array-data

    :array_4
    .array-data 1
        -0x58t
        -0x1t
        0x52t
        0xbt
    .end array-data

    :array_5
    .array-data 1
        -0x36t
        -0x62t
        0x21t
        0x6et
        0x79t
        -0x48t
        -0x2dt
        0x23t
    .end array-data

    :array_6
    .array-data 1
        -0x7at
        -0x7ct
        -0x3ft
        -0x65t
        -0x12t
        0x79t
        -0x62t
        -0xct
        -0x57t
        -0x45t
        -0x56t
        -0x27t
        -0x59t
        0x7dt
        -0x6et
        -0x60t
        -0x80t
        -0x35t
        -0x23t
        -0x68t
        -0x1t
        0x7at
        -0x69t
        -0x43t
        -0x75t
        -0x76t
        -0x6bt
        -0x70t
        -0x20t
        0x64t
        -0x3bt
        -0x3t
        -0x38t
        -0x73t
        -0x72t
        -0x74t
        -0x1ft
        0x6et
        -0x25t
        -0x43t
        -0x7at
        -0x35t
        -0x7et
        -0x6at
        -0x1ft
        0x7et
        -0x66t
        -0x43t
        -0x7at
        -0x72t
        -0x6dt
    .end array-data

    :array_7
    .array-data 1
        -0x18t
        -0x15t
        -0x1ft
        -0x7t
        -0x71t
        0xat
        -0x5t
        -0x2ct
    .end array-data
.end method


# virtual methods
.method public final bakePinSlot([B[B)[B
    .locals 9
    .param p1, "libBytes"    # [B
    .param p2, "pinPayload"    # [B

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v2, v0, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v1, 0xa

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v2, v0, [B

    fill-array-data v2, :array_3

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    array-length v1, p2

    const/16 v2, 0x40

    const/4 v3, 0x0

    if-eq v1, v2, :cond_0

    return-object v3

    .line 91
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/patcher/PatcherEngine;->PIN_MARKER:Ljava/lang/String;

    sget-object v2, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {v1, v2}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v1

    const/16 v2, 0xd

    new-array v4, v2, [B

    fill-array-data v4, :array_4

    new-array v5, v0, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 92
    .local v1, "marker":[B
    invoke-direct {p0, p1, v1}, Lcom/softworks/ytlite/patcher/PatcherEngine;->indexOf([B[B)Ljava/lang/Integer;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v3

    .line 93
    .local v3, "idx":I
    array-length v4, p1

    invoke-static {p1, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v4

    const/16 v5, 0xb

    new-array v5, v5, [B

    fill-array-data v5, :array_6

    new-array v6, v0, [B

    fill-array-data v6, :array_7

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    .local v4, "out":[B
    add-int/lit8 v5, v3, 0x8

    array-length v6, p2

    ushr-int/lit8 v6, v6, 0x18

    int-to-byte v6, v6

    aput-byte v6, v4, v5

    .line 95
    add-int/lit8 v5, v3, 0x9

    array-length v6, p2

    ushr-int/lit8 v6, v6, 0x10

    int-to-byte v6, v6

    aput-byte v6, v4, v5

    .line 96
    add-int/lit8 v5, v3, 0xa

    array-length v6, p2

    ushr-int/2addr v6, v0

    int-to-byte v6, v6

    aput-byte v6, v4, v5

    .line 97
    add-int/lit8 v5, v3, 0xb

    array-length v6, p2

    int-to-byte v6, v6

    aput-byte v6, v4, v5

    .line 98
    add-int/lit8 v5, v3, 0xc

    const/4 v6, 0x0

    aput-byte v6, v4, v5

    add-int/lit8 v5, v3, 0xd

    aput-byte v6, v4, v5

    add-int/lit8 v5, v3, 0xe

    aput-byte v6, v4, v5

    add-int/lit8 v5, v3, 0xf

    aput-byte v6, v4, v5

    .line 99
    sget-object v5, Lcom/softworks/ytlite/patcher/PatcherEngine;->PIN_KEY:Ljava/lang/String;

    sget-object v6, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {v5, v6}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v5

    new-array v2, v2, [B

    fill-array-data v2, :array_8

    new-array v0, v0, [B

    fill-array-data v0, :array_9

    invoke-static {v2, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, v5

    .line 100
    .local v0, "key":[B
    const/4 v2, 0x0

    .local v2, "i":I
    array-length v5, p2

    :goto_0
    if-ge v2, v5, :cond_1

    .line 101
    add-int/lit8 v6, v3, 0x10

    add-int/2addr v6, v2

    aget-byte v7, p2, v2

    array-length v8, v0

    rem-int v8, v2, v8

    aget-byte v8, v0, v8

    xor-int/2addr v7, v8

    int-to-byte v7, v7

    aput-byte v7, v4, v6

    .line 100
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 103
    .end local v2    # "i":I
    :cond_1
    return-object v4

    .line 92
    .end local v0    # "key":[B
    .end local v3    # "idx":I
    .end local v4    # "out":[B
    :cond_2
    return-object v3

    nop

    :array_0
    .array-data 1
        -0x42t
        0xdt
        0x5ct
        -0x49t
        0x3et
        -0x5bt
        -0x3ct
        0x68t
    .end array-data

    :array_1
    .array-data 1
        -0x2et
        0x64t
        0x3et
        -0xbt
        0x47t
        -0x2ft
        -0x5ft
        0x1bt
    .end array-data

    :array_2
    .array-data 1
        -0x3at
        0x5bt
        -0x5ct
        0x6t
        -0xft
        0xet
        0x79t
        -0x6t
        -0x29t
        0x56t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x4at
        0x32t
        -0x36t
        0x56t
        -0x70t
        0x77t
        0x15t
        -0x6bt
    .end array-data

    :array_4
    .array-data 1
        -0x38t
        -0x4ct
        0xet
        0x7at
        0x26t
        0xbt
        -0x33t
        0x79t
        -0x79t
        -0x1t
        0x54t
        0x16t
        0x76t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x51t
        -0x2ft
        0x7at
        0x38t
        0x5ft
        0x7ft
        -0x58t
        0xat
    .end array-data

    :array_6
    .array-data 1
        0x16t
        0x11t
        -0x4ct
        -0x1bt
        -0xbt
        -0x24t
        -0x34t
        0x1dt
        0x5bt
        0x50t
        -0x13t
    .end array-data

    :array_7
    .array-data 1
        0x75t
        0x7et
        -0x3ct
        -0x64t
        -0x46t
        -0x46t
        -0x1ct
        0x33t
    .end array-data

    :array_8
    .array-data 1
        -0x57t
        0x39t
        -0x75t
        0x3dt
        0x49t
        -0x4ct
        0x67t
        0x43t
        -0x1at
        0x72t
        -0x2ft
        0x51t
        0x19t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x32t
        0x5ct
        -0x1t
        0x7ft
        0x30t
        -0x40t
        0x2t
        0x30t
    .end array-data
.end method

.method public final bakeRemoteSlot([BLjava/lang/String;)[B
    .locals 13
    .param p1, "libBytes"    # [B
    .param p2, "base"    # Ljava/lang/String;

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v2, v0, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    const/4 v1, 0x0

    if-eqz p2, :cond_0

    move-object v2, p2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-static {v2}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-nez v2, :cond_1

    const-string v2, ""

    .line 43
    .local v2, "baseStr":Ljava/lang/String;
    :cond_1
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    if-nez v3, :cond_2

    const/4 v3, 0x1

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_3

    return-object p1

    .line 44
    :cond_3
    new-array v3, v0, [B

    fill-array-data v3, :array_2

    new-array v4, v0, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {v3, v4}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v3

    const/16 v4, 0xd

    new-array v5, v4, [B

    fill-array-data v5, :array_4

    new-array v6, v0, [B

    fill-array-data v6, :array_5

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .local v3, "marker":[B
    invoke-direct {p0, p1, v3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->indexOf([B[B)Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    .line 46
    .local v5, "idx":I
    move v6, v5

    .line 47
    .local v6, "slotStart":I
    const/16 v7, 0x400

    .line 48
    .local v7, "slotCap":I
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "BASE="

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v8, v9}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v8

    new-array v9, v4, [B

    fill-array-data v9, :array_6

    new-array v10, v0, [B

    fill-array-data v10, :array_7

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    .local v8, "data":[B
    array-length v9, v8

    add-int/lit8 v10, v7, -0x10

    if-le v9, v10, :cond_4

    .line 50
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    array-length v4, v8

    add-int/lit8 v9, v7, -0x10

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "remote config too large for slot ("

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v10, " > "

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v9, ")"

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 51
    return-object v1

    .line 53
    :cond_4
    array-length v1, p1

    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v1

    const/16 v9, 0xb

    new-array v9, v9, [B

    fill-array-data v9, :array_8

    new-array v10, v0, [B

    fill-array-data v10, :array_9

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v1, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 54
    .local v1, "out":[B
    add-int/lit8 v9, v6, 0x8

    array-length v10, v8

    ushr-int/lit8 v10, v10, 0x18

    int-to-byte v10, v10

    aput-byte v10, v1, v9

    .line 55
    add-int/lit8 v9, v6, 0x9

    array-length v10, v8

    ushr-int/lit8 v10, v10, 0x10

    int-to-byte v10, v10

    aput-byte v10, v1, v9

    .line 56
    add-int/lit8 v9, v6, 0xa

    array-length v10, v8

    ushr-int/2addr v10, v0

    int-to-byte v10, v10

    aput-byte v10, v1, v9

    .line 57
    add-int/lit8 v9, v6, 0xb

    array-length v10, v8

    int-to-byte v10, v10

    aput-byte v10, v1, v9

    .line 58
    const/16 v9, 0x14

    new-array v9, v9, [B

    fill-array-data v9, :array_a

    new-array v10, v0, [B

    fill-array-data v10, :array_b

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    sget-object v10, Lkotlin/text/Charsets;->US_ASCII:Ljava/nio/charset/Charset;

    invoke-virtual {v9, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v9

    new-array v4, v4, [B

    fill-array-data v4, :array_c

    new-array v0, v0, [B

    fill-array-data v0, :array_d

    invoke-static {v4, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, v9

    .line 59
    .local v0, "key":[B
    const/4 v4, 0x0

    .local v4, "i":I
    array-length v9, v8

    :goto_2
    if-ge v4, v9, :cond_5

    .line 60
    add-int/lit8 v10, v6, 0x10

    add-int/2addr v10, v4

    aget-byte v11, v8, v4

    array-length v12, v0

    rem-int v12, v4, v12

    aget-byte v12, v0, v12

    xor-int/2addr v11, v12

    int-to-byte v11, v11

    aput-byte v11, v1, v10

    .line 59
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    .line 62
    .end local v4    # "i":I
    :cond_5
    return-object v1

    .line 45
    .end local v0    # "key":[B
    .end local v1    # "out":[B
    .end local v5    # "idx":I
    .end local v6    # "slotStart":I
    .end local v7    # "slotCap":I
    .end local v8    # "data":[B
    :cond_6
    return-object v1

    nop

    :array_0
    .array-data 1
        0x52t
        -0x63t
        -0x6at
        0x2ft
        -0x54t
        -0x2ct
        -0x6ct
        -0x7dt
    .end array-data

    :array_1
    .array-data 1
        0x3et
        -0xct
        -0xct
        0x6dt
        -0x2bt
        -0x60t
        -0xft
        -0x10t
    .end array-data

    :array_2
    .array-data 1
        0x48t
        -0xet
        0x45t
        -0x6et
        -0xdt
        0x67t
        -0x6t
        -0x5dt
    .end array-data

    :array_3
    .array-data 1
        0x11t
        -0x5at
        0x6t
        -0x2ct
        -0x4ct
        0x57t
        -0x36t
        -0x6ft
    .end array-data

    :array_4
    .array-data 1
        0xbt
        -0x60t
        -0x11t
        0x62t
        -0x46t
        0x38t
        0x6at
        0x59t
        0x44t
        -0x15t
        -0x4bt
        0xet
        -0x16t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x6ct
        -0x3bt
        -0x65t
        0x20t
        -0x3dt
        0x4ct
        0xft
        0x2at
    .end array-data

    :array_6
    .array-data 1
        -0x49t
        0x18t
        -0x4bt
        -0x48t
        -0x2at
        0x5ft
        -0x11t
        0x7ft
        -0x8t
        0x53t
        -0x11t
        -0x2ct
        -0x7at
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x30t
        0x7dt
        -0x3ft
        -0x6t
        -0x51t
        0x2bt
        -0x76t
        0xct
    .end array-data

    :array_8
    .array-data 1
        0x75t
        0x43t
        -0x8t
        -0x57t
        -0x5at
        0x10t
        0x4dt
        0x27t
        0x38t
        0x2t
        -0x5ft
    .end array-data

    :array_9
    .array-data 1
        0x16t
        0x2ct
        -0x78t
        -0x30t
        -0x17t
        0x76t
        0x65t
        0x9t
    .end array-data

    :array_a
    .array-data 1
        0x25t
        -0x5bt
        -0x5at
        0x2t
        -0x7ct
        0x40t
        -0x43t
        0x55t
        0x3ft
        -0x5bt
        -0x7at
        0xbt
        -0x4at
        0x1dt
        -0x7t
        0x2t
        0x4at
        -0x72t
        -0x7et
        0x56t
    .end array-data

    :array_b
    .array-data 1
        0x7ct
        -0x2ft
        -0xct
        0x67t
        -0x17t
        0x2ft
        -0x37t
        0x30t
    .end array-data

    :array_c
    .array-data 1
        0x55t
        -0x6et
        -0x12t
        0x56t
        0x58t
        0x1ft
        -0x68t
        -0x41t
        0x1at
        -0x27t
        -0x4ct
        0x3at
        0x8t
    .end array-data

    nop

    :array_d
    .array-data 1
        0x32t
        -0x9t
        -0x66t
        0x14t
        0x21t
        0x6bt
        -0x3t
        -0x34t
    .end array-data
.end method

.method public final patch(Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;)Ljava/lang/String;
    .locals 6
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "srcApk"    # Ljava/io/File;
    .param p3, "outputDir"    # Landroid/net/Uri;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    sget-object v0, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "patch start: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 150
    sget-object v0, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-virtual {p2}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, p1, v2}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V

    .line 152
    nop

    .line 158
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-virtual {v0, p2}, Lcom/softworks/ytlite/patcher/ZipUtil;->listInnerApks(Ljava/io/File;)Ljava/util/List;

    move-result-object v0

    .line 159
    .local v0, "innerApks":Ljava/util/List;
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    xor-int/lit8 v2, v2, 0x1

    if-eqz v2, :cond_0

    .line 160
    sget-object v2, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "container detected ("

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " inner apks)"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, p1, v3}, Lcom/softworks/ytlite/patcher/LogFile;->i(Landroid/content/Context;Ljava/lang/String;)V

    .line 161
    invoke-direct {p0, p1, p2, v0, p3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchContainer(Landroid/content/Context;Ljava/io/File;Ljava/util/List;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v1

    return-object v1

    .line 163
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->patchSingle(Landroid/content/Context;Ljava/io/File;Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    .line 164
    .end local v0    # "innerApks":Ljava/util/List;
    :catchall_0
    move-exception v0

    .line 165
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/patcher/LogFile;->INSTANCE:Lcom/softworks/ytlite/patcher/LogFile;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "patch failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, p1, v3}, Lcom/softworks/ytlite/patcher/LogFile;->e(Landroid/content/Context;Ljava/lang/String;)V

    .line 166
    sget-object v2, Lcom/softworks/ytlite/patcher/PatcherEngine;->TAG:Ljava/lang/String;

    const/16 v3, 0xc

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 167
    const/4 v1, 0x0

    return-object v1

    :array_0
    .array-data 1
        0x62t
        -0x6bt
        0x75t
        0x6ft
        -0x5at
        -0x4at
        0x7at
    .end array-data

    :array_1
    .array-data 1
        0x1t
        -0x6t
        0x1bt
        0x1bt
        -0x3dt
        -0x32t
        0xet
        0x38t
    .end array-data

    :array_2
    .array-data 1
        0x5ft
        0x4dt
        0x74t
        0x43t
        -0x53t
        -0x46t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x2ct
        0x3ft
        0x17t
        0x2t
        -0x23t
        -0x2ft
        0x19t
        -0x1t
    .end array-data

    :array_4
    .array-data 1
        -0x3dt
        0xct
        0x7ct
        -0x3dt
        -0x48t
        -0x4at
        0x42t
        0x1et
        -0x26t
        0x1t
        0x6dt
        -0x3ct
    .end array-data

    :array_5
    .array-data 1
        -0x4dt
        0x6dt
        0x8t
        -0x60t
        -0x30t
        -0x6at
        0x24t
        0x7ft
    .end array-data
.end method

.method public final videoIdFromUrl(Ljava/lang/String;)Ljava/lang/String;
    .locals 9
    .param p1, "url"    # Ljava/lang/String;

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    move-object v0, p1

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    .line 27
    .local v0, "s":Ljava/lang/String;
    new-instance v2, Lkotlin/text/Regex;

    const/16 v3, 0x3b

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v4, v1, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    move-object v3, v0

    check-cast v3, Ljava/lang/CharSequence;

    const/4 v4, 0x0

    const/4 v5, 0x2

    const/4 v6, 0x0

    invoke-static {v2, v3, v4, v5, v6}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/text/MatchResult;

    move-result-object v2

    .line 28
    .local v2, "m":Lkotlin/text/MatchResult;
    const/4 v3, 0x1

    if-eqz v2, :cond_0

    invoke-interface {v2}, Lkotlin/text/MatchResult;->getGroupValues()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    return-object v1

    .line 30
    :cond_0
    new-instance v7, Lkotlin/text/Regex;

    const/16 v8, 0x15

    new-array v8, v8, [B

    fill-array-data v8, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v8, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v7, v1}, Lkotlin/text/Regex;-><init>(Ljava/lang/String;)V

    move-object v1, v0

    check-cast v1, Ljava/lang/CharSequence;

    invoke-static {v7, v1, v4, v5, v6}, Lkotlin/text/Regex;->find$default(Lkotlin/text/Regex;Ljava/lang/CharSequence;IILjava/lang/Object;)Lkotlin/text/MatchResult;

    move-result-object v1

    .line 31
    .local v1, "bare":Lkotlin/text/MatchResult;
    if-eqz v1, :cond_1

    invoke-interface {v1}, Lkotlin/text/MatchResult;->getGroupValues()Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Ljava/lang/String;

    :cond_1
    return-object v6

    :array_0
    .array-data 1
        0x71t
        -0x55t
        0xat
    .end array-data

    :array_1
    .array-data 1
        0x4t
        -0x27t
        0x66t
        -0x2ct
        -0x6t
        0x2dt
        0xbt
        0x10t
    .end array-data

    :array_2
    .array-data 1
        0x7ct
        -0x28t
        0x8t
        0x7dt
        -0x6ft
        0x6et
        -0x37t
        0x7ct
        0x69t
        -0x65t
        0x4bt
        0x49t
        -0x25t
        0x3ct
        -0x1ft
        0x56t
        0x7at
        -0x7bt
        0x57t
        0x9t
        -0x2et
        0x3bt
        -0x4t
        0x65t
        0x26t
        -0x6dt
        0x41t
        0x9t
        -0x2et
        0x2dt
        -0x7t
        0x68t
        0x31t
        -0x7dt
        0x1dt
        0x5at
        -0x7ft
        0x3et
        -0x45t
        0x23t
        0x7ct
        -0x44t
        0x73t
        0xbt
        -0xct
        0x29t
        -0x47t
        0x70t
        0x64t
        -0x36t
        0xbt
        0x79t
        -0x7dt
        0x15t
        -0x11t
        0x3bt
        0x65t
        -0x66t
        0x1bt
    .end array-data

    :array_3
    .array-data 1
        0x54t
        -0x19t
        0x32t
        0x26t
        -0x52t
        0x48t
        -0x6ct
        0xat
    .end array-data

    :array_4
    .array-data 1
        -0x72t
        -0x2at
        0x57t
        -0x13t
        -0x3at
        0x6et
        0x4at
        -0x10t
        -0x56t
        -0x32t
        0x21t
        -0x6bt
        -0x4ct
        0x19t
        0x76t
        -0x5at
        -0x1ft
        -0x31t
        0x71t
        -0x7bt
        -0x31t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x30t
        -0x2t
        0xct
        -0x54t
        -0x15t
        0x34t
        0x2bt
        -0x23t
    .end array-data
.end method
