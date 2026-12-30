.class public final Lcom/softworks/ytlite/patcher/SelfApkExtractor;
.super Ljava/lang/Object;
.source "SelfApkExtractor.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSelfApkExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelfApkExtractor.kt\ncom/softworks/ytlite/patcher/SelfApkExtractor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,93:1\n1045#2:94\n1064#3,2:95\n*S KotlinDebug\n*F\n+ 1 SelfApkExtractor.kt\ncom/softworks/ytlite/patcher/SelfApkExtractor\n*L\n48#1:94\n57#1:95,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J \u0010\u0008\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\u000c\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/SelfApkExtractor;",
        "",
        "()V",
        "TAG",
        "",
        "dexOrdinal",
        "",
        "name",
        "listDex",
        "",
        "Lkotlin/Pair;",
        "",
        "context",
        "Landroid/content/Context;",
        "loadLib",
        "abi",
        "readAll",
        "zin",
        "Ljava/util/zip/ZipInputStream;",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    return-void

    :array_0
    .array-data 1
        0x4bt
        -0x2at
        0x9t
        -0x7ct
        -0x60t
        0x1bt
        0x79t
        0x25t
        0x60t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x12t
        -0x5et
        0x59t
        -0x1bt
        -0x2ct
        0x78t
        0x11t
        0x40t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic access$dexOrdinal(Lcom/softworks/ytlite/patcher/SelfApkExtractor;Ljava/lang/String;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/patcher/SelfApkExtractor;
    .param p1, "name"    # Ljava/lang/String;

    .line 23
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->dexOrdinal(Ljava/lang/String;)I

    move-result v0

    return v0
.end method

.method private final dexOrdinal(Ljava/lang/String;)I
    .locals 11
    .param p1, "name"    # Ljava/lang/String;

    .line 54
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

    .line 55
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

    const v8, 0x7fffffff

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

    .line 56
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

    .line 57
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

    .line 95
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

    .line 57
    .local v9, "$i$a$-all-SelfApkExtractor$dexOrdinal$1":I
    const/16 v10, 0x30

    if-gt v10, v7, :cond_2

    const/16 v10, 0x3a

    if-ge v7, v10, :cond_2

    move v7, v3

    goto :goto_2

    :cond_2
    move v7, v5

    .line 95
    .end local v7    # "it":C
    .end local v9    # "$i$a$-all-SelfApkExtractor$dexOrdinal$1":I
    :goto_2
    if-nez v7, :cond_3

    move v3, v5

    goto :goto_3

    .end local v6    # "element$iv":C
    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    .line 96
    :cond_4
    nop

    .line 57
    .end local v1    # "$this$all$iv":Ljava/lang/CharSequence;
    .end local v2    # "$i$f$all":I
    :goto_3
    if-eqz v3, :cond_6

    .line 58
    invoke-static {v0}, Lkotlin/text/StringsKt;->toIntOrNull(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v8

    :cond_5
    return v8

    .line 61
    .end local v0    # "num":Ljava/lang/String;
    :cond_6
    return v8

    :array_0
    .array-data 1
        0x31t
        -0x3at
        0x16t
        -0x43t
        0x5at
        0x37t
        0x6t
        -0x57t
        0x36t
        -0x31t
        0xft
    .end array-data

    :array_1
    .array-data 1
        0x52t
        -0x56t
        0x77t
        -0x32t
        0x29t
        0x52t
        0x75t
        -0x79t
    .end array-data

    :array_2
    .array-data 1
        -0x60t
        0x39t
        0x35t
        0x3at
        -0x7t
        -0x5ft
        -0x38t
    .end array-data

    :array_3
    .array-data 1
        -0x3dt
        0x55t
        0x54t
        0x49t
        -0x76t
        -0x3ct
        -0x45t
        -0x6ct
    .end array-data

    :array_4
    .array-data 1
        -0x50t
        0x6ct
        0x5ct
        0x31t
    .end array-data

    :array_5
    .array-data 1
        -0x62t
        0x8t
        0x39t
        0x49t
        -0x18t
        -0x16t
        0x15t
        -0x46t
    .end array-data

    :array_6
    .array-data 1
        0x4bt
        0x14t
        0x27t
        0x20t
        -0x3et
        -0x2at
        -0x7at
        0x28t
        0x5ft
        0x49t
        0x6bt
        0x7dt
        -0x68t
        -0x73t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x38t
        0x61t
        0x45t
        0x53t
        -0x4at
        -0x5ct
        -0x11t
        0x46t
    .end array-data
.end method

.method private final readAll(Ljava/util/zip/ZipInputStream;)[B
    .locals 6
    .param p1, "zin"    # Ljava/util/zip/ZipInputStream;

    .line 83
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 84
    .local v0, "bos":Ljava/io/ByteArrayOutputStream;
    const/high16 v1, 0x10000

    new-array v1, v1, [B

    .line 85
    .local v1, "buf":[B
    invoke-virtual {p1, v1}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v2

    .line 86
    .local v2, "n":I
    :goto_0
    if-ltz v2, :cond_1

    .line 87
    if-lez v2, :cond_0

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 88
    :cond_0
    invoke-virtual {p1, v1}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v2

    goto :goto_0

    .line 90
    :cond_1
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v3

    const/16 v4, 0x10

    new-array v4, v4, [B

    fill-array-data v4, :array_0

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_1

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v3

    :array_0
    .array-data 1
        -0x75t
        0x7ct
        0x54t
        -0x1ct
        0x65t
        -0x47t
        -0x23t
        0x26t
        -0x73t
        0x72t
        0x6ft
        -0x4bt
        0x3ft
        -0xet
        -0x4et
        0x7dt
    .end array-data

    :array_1
    .array-data 1
        -0x1t
        0x13t
        0x16t
        -0x63t
        0x11t
        -0x24t
        -0x64t
        0x54t
    .end array-data
.end method


# virtual methods
.method public final listDex(Landroid/content/Context;)Ljava/util/List;
    .locals 14
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v3

    iget-object v3, v3, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-direct {v1, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 29
    .local v1, "apk":Ljava/io/File;
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v3

    if-nez v3, :cond_0

    .line 30
    sget-object v0, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->TAG:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "source apk missing: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 31
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 33
    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 34
    .local v3, "out":Ljava/util/ArrayList;
    nop

    .line 35
    :try_start_0
    new-instance v4, Ljava/util/zip/ZipInputStream;

    new-instance v5, Ljava/io/FileInputStream;

    invoke-direct {v5, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v5, Ljava/io/InputStream;

    invoke-direct {v4, v5}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    check-cast v4, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v5, v4

    check-cast v5, Ljava/util/zip/ZipInputStream;

    .local v5, "zin":Ljava/util/zip/ZipInputStream;
    const/4 v6, 0x0

    .line 36
    .local v6, "$i$a$-use-SelfApkExtractor$listDex$1":I
    invoke-virtual {v5}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v7

    .line 37
    .local v7, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    const/4 v8, 0x0

    if-eqz v7, :cond_2

    .line 38
    invoke-virtual {v7}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v9

    .line 39
    .local v9, "name":Ljava/lang/String;
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    new-array v10, v0, [B

    fill-array-data v10, :array_2

    new-array v11, v2, [B

    fill-array-data v11, :array_3

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x2

    const/4 v12, 0x0

    invoke-static {v9, v10, v12, v11, v8}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1

    const/4 v10, 0x4

    new-array v10, v10, [B

    fill-array-data v10, :array_4

    new-array v13, v2, [B

    fill-array-data v13, :array_5

    invoke-static {v10, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v12, v11, v8}, Lkotlin/text/StringsKt;->endsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    .line 40
    sget-object v8, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    invoke-direct {v8, v5}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->readAll(Ljava/util/zip/ZipInputStream;)[B

    move-result-object v8

    invoke-static {v9, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v8

    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_1
    invoke-virtual {v5}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v8

    move-object v7, v8

    .end local v9    # "name":Ljava/lang/String;
    goto :goto_0

    .line 44
    :cond_2
    nop

    .end local v5    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v6    # "$i$a$-use-SelfApkExtractor$listDex$1":I
    .end local v7    # "e":Ljava/util/zip/ZipEntry;
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    :try_start_2
    invoke-static {v4, v8}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catchall_0
    move-exception v0

    .end local v1    # "apk":Ljava/io/File;
    .end local v3    # "out":Ljava/util/ArrayList;
    .end local p1    # "context":Landroid/content/Context;
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local v1    # "apk":Ljava/io/File;
    .restart local v3    # "out":Ljava/util/ArrayList;
    .restart local p1    # "context":Landroid/content/Context;
    :catchall_1
    move-exception v2

    :try_start_4
    invoke-static {v4, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v1    # "apk":Ljava/io/File;
    .end local v3    # "out":Ljava/util/ArrayList;
    .end local p1    # "context":Landroid/content/Context;
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 45
    .restart local v1    # "apk":Ljava/io/File;
    .restart local v3    # "out":Ljava/util/ArrayList;
    .restart local p1    # "context":Landroid/content/Context;
    :catchall_2
    move-exception v0

    .line 46
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "dex extraction failed: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 48
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_1
    move-object v0, v3

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 94
    .local v2, "$i$f$sortedBy":I
    new-instance v4, Lcom/softworks/ytlite/patcher/SelfApkExtractor$listDex$$inlined$sortedBy$1;

    invoke-direct {v4}, Lcom/softworks/ytlite/patcher/SelfApkExtractor$listDex$$inlined$sortedBy$1;-><init>()V

    check-cast v4, Ljava/util/Comparator;

    invoke-static {v0, v4}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    .line 48
    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$sortedBy":I
    return-object v0

    nop

    :array_0
    .array-data 1
        -0x2t
        -0x48t
        -0x42t
        0x5t
        -0x2at
        -0x1t
        0x39t
    .end array-data

    :array_1
    .array-data 1
        -0x63t
        -0x29t
        -0x30t
        0x71t
        -0x4dt
        -0x79t
        0x4dt
        0x28t
    .end array-data

    :array_2
    .array-data 1
        -0x5bt
        -0x79t
        -0x66t
        -0x4et
        -0x50t
        -0x3et
        -0x17t
    .end array-data

    :array_3
    .array-data 1
        -0x3at
        -0x15t
        -0x5t
        -0x3ft
        -0x3dt
        -0x59t
        -0x66t
        0x27t
    .end array-data

    :array_4
    .array-data 1
        0x51t
        0xft
        0x1dt
        0x22t
    .end array-data

    :array_5
    .array-data 1
        0x7ft
        0x6bt
        0x78t
        0x5at
        0x4et
        0x2ct
        -0x7at
        -0x72t
    .end array-data
.end method

.method public final loadLib(Landroid/content/Context;Ljava/lang/String;)[B
    .locals 9
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "abi"    # Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 65
    new-instance v0, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->sourceDir:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 66
    .local v0, "apk":Ljava/io/File;
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    return-object v2

    .line 67
    :cond_0
    nop

    .line 68
    :try_start_0
    new-instance v1, Ljava/util/zip/ZipInputStream;

    new-instance v3, Ljava/io/FileInputStream;

    invoke-direct {v3, v0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v3, Ljava/io/InputStream;

    invoke-direct {v1, v3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v3, v1

    check-cast v3, Ljava/util/zip/ZipInputStream;

    .local v3, "zin":Ljava/util/zip/ZipInputStream;
    const/4 v4, 0x0

    .line 69
    .local v4, "$i$a$-use-SelfApkExtractor$loadLib$1":I
    invoke-virtual {v3}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v5

    .line 70
    .local v5, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    if-eqz v5, :cond_2

    .line 71
    invoke-virtual {v5}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "lib/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, "/libsync.so"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    sget-object v6, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->INSTANCE:Lcom/softworks/ytlite/patcher/SelfApkExtractor;

    invoke-direct {v6, v3}, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->readAll(Ljava/util/zip/ZipInputStream;)[B

    move-result-object v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v3    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v4    # "$i$a$-use-SelfApkExtractor$loadLib$1":I
    .end local v5    # "e":Ljava/util/zip/ZipEntry;
    :try_start_2
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    return-object v6

    .line 72
    .restart local v3    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v4    # "$i$a$-use-SelfApkExtractor$loadLib$1":I
    .restart local v5    # "e":Ljava/util/zip/ZipEntry;
    :cond_1
    :try_start_3
    invoke-virtual {v3}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v6

    move-object v5, v6

    goto :goto_0

    .line 74
    :cond_2
    nop

    .end local v3    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v4    # "$i$a$-use-SelfApkExtractor$loadLib$1":I
    .end local v5    # "e":Ljava/util/zip/ZipEntry;
    sget-object v3, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 68
    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 75
    goto :goto_1

    .line 68
    :catchall_0
    move-exception v3

    .end local v0    # "apk":Ljava/io/File;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "abi":Ljava/lang/String;
    :try_start_5
    throw v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .restart local v0    # "apk":Ljava/io/File;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "abi":Ljava/lang/String;
    :catchall_1
    move-exception v4

    :try_start_6
    invoke-static {v1, v3}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v0    # "apk":Ljava/io/File;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "abi":Ljava/lang/String;
    throw v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 76
    .restart local v0    # "apk":Ljava/io/File;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "abi":Ljava/lang/String;
    :catchall_2
    move-exception v1

    .line 77
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v3, Lcom/softworks/ytlite/patcher/SelfApkExtractor;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "lib("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ") extract failed: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 78
    nop

    .line 67
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_1
    return-object v2

    :array_0
    .array-data 1
        -0x20t
        -0x20t
        0x9t
        0x52t
        0x47t
        -0x6ft
        0x56t
    .end array-data

    :array_1
    .array-data 1
        -0x7dt
        -0x71t
        0x67t
        0x26t
        0x22t
        -0x17t
        0x22t
        -0x74t
    .end array-data

    :array_2
    .array-data 1
        0x16t
        0x2at
        0x5at
    .end array-data

    :array_3
    .array-data 1
        0x77t
        0x48t
        0x33t
        0x7ft
        0x65t
        -0x5et
        0x3ft
        0x5ft
    .end array-data
.end method
