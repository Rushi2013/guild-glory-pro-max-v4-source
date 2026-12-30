.class public final Lcom/softworks/ytlite/patcher/ZipUtil;
.super Ljava/lang/Object;
.source "ZipUtil.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nZipUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ZipUtil.kt\ncom/softworks/ytlite/patcher/ZipUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,146:1\n766#2:147\n857#2,2:148\n*S KotlinDebug\n*F\n+ 1 ZipUtil.kt\ncom/softworks/ytlite/patcher/ZipUtil\n*L\n64#1:147\n64#1:148,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0000\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0008J\u0014\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000c2\u0006\u0010\r\u001a\u00020\u0008J\u0014\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000c2\u0006\u0010\u0007\u001a\u00020\u0008J\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u0004J*\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u00082\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00080\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/ZipUtil;",
        "",
        "()V",
        "TAG",
        "",
        "extractApk",
        "",
        "container",
        "Ljava/io/File;",
        "entryName",
        "dst",
        "listEntries",
        "",
        "apk",
        "listInnerApks",
        "readEntry",
        "",
        "repackContainer",
        "replaceFiles",
        "",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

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

    sput-object v0, Lcom/softworks/ytlite/patcher/ZipUtil;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/patcher/ZipUtil;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/ZipUtil;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/ZipUtil;->INSTANCE:Lcom/softworks/ytlite/patcher/ZipUtil;

    return-void

    :array_0
    .array-data 1
        0x57t
        -0x3ft
        0x26t
        -0x5dt
        0x47t
        -0x21t
        -0x50t
        0x7ft
        0x7ct
    .end array-data

    nop

    :array_1
    .array-data 1
        0xet
        -0x4bt
        0x76t
        -0x3et
        0x33t
        -0x44t
        -0x28t
        0x1at
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final extractApk(Ljava/io/File;Ljava/lang/String;Ljava/io/File;)Z
    .locals 7
    .param p1, "container"    # Ljava/io/File;
    .param p2, "entryName"    # Ljava/lang/String;
    .param p3, "dst"    # Ljava/io/File;

    const/16 v0, 0x9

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

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    nop

    .line 69
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/util/zip/ZipInputStream;

    new-instance v2, Ljava/io/FileInputStream;

    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v2, Ljava/io/InputStream;

    invoke-direct {v1, v2}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 70
    .local v1, "inApk":Ljava/util/zip/ZipInputStream;
    nop

    .line 71
    :try_start_1
    invoke-virtual {v1}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v2

    .line 72
    .local v2, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    if-eqz v2, :cond_3

    .line 73
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    .line 74
    new-instance v3, Ljava/io/FileOutputStream;

    invoke-direct {v3, p3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 75
    .local v3, "out":Ljava/io/FileOutputStream;
    nop

    .line 76
    const/high16 v4, 0x10000

    :try_start_2
    new-array v4, v4, [B

    .line 77
    .local v4, "buf":[B
    invoke-virtual {v1, v4}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v5

    .line 78
    .local v5, "n":I
    :goto_1
    if-ltz v5, :cond_1

    .line 79
    if-lez v5, :cond_0

    invoke-virtual {v3, v4, v0, v5}, Ljava/io/FileOutputStream;->write([BII)V

    .line 80
    :cond_0
    invoke-virtual {v1, v4}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move v5, v6

    goto :goto_1

    .line 82
    .end local v4    # "buf":[B
    .end local v5    # "n":I
    :cond_1
    :try_start_3
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 83
    nop

    .line 87
    .end local v2    # "e":Ljava/util/zip/ZipEntry;
    .end local v3    # "out":Ljava/io/FileOutputStream;
    :try_start_4
    invoke-virtual {v1}, Ljava/util/zip/ZipInputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    move-object v0, v3

    .line 83
    .local v0, "out":Ljava/io/FileOutputStream;
    .restart local v2    # "e":Ljava/util/zip/ZipEntry;
    const/4 v3, 0x1

    return v3

    .line 82
    .end local v0    # "out":Ljava/io/FileOutputStream;
    .restart local v3    # "out":Ljava/io/FileOutputStream;
    :catchall_0
    move-exception v4

    :try_start_5
    invoke-virtual {v3}, Ljava/io/FileOutputStream;->close()V

    .end local v1    # "inApk":Ljava/util/zip/ZipInputStream;
    .end local p1    # "container":Ljava/io/File;
    .end local p2    # "entryName":Ljava/lang/String;
    .end local p3    # "dst":Ljava/io/File;
    throw v4

    .line 85
    .end local v3    # "out":Ljava/io/FileOutputStream;
    .restart local v1    # "inApk":Ljava/util/zip/ZipInputStream;
    .restart local p1    # "container":Ljava/io/File;
    .restart local p2    # "entryName":Ljava/lang/String;
    .restart local p3    # "dst":Ljava/io/File;
    :cond_2
    invoke-virtual {v1}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    move-object v2, v3

    goto :goto_0

    .line 87
    .end local v2    # "e":Ljava/util/zip/ZipEntry;
    :cond_3
    :try_start_6
    invoke-virtual {v1}, Ljava/util/zip/ZipInputStream;->close()V

    .line 88
    nop

    .end local v1    # "inApk":Ljava/util/zip/ZipInputStream;
    goto :goto_2

    .line 87
    .restart local v1    # "inApk":Ljava/util/zip/ZipInputStream;
    :catchall_1
    move-exception v2

    invoke-virtual {v1}, Ljava/util/zip/ZipInputStream;->close()V

    .end local p1    # "container":Ljava/io/File;
    .end local p2    # "entryName":Ljava/lang/String;
    .end local p3    # "dst":Ljava/io/File;
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 89
    .end local v1    # "inApk":Ljava/util/zip/ZipInputStream;
    .restart local p1    # "container":Ljava/io/File;
    .restart local p2    # "entryName":Ljava/lang/String;
    .restart local p3    # "dst":Ljava/io/File;
    :catchall_2
    move-exception v1

    .line 90
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/patcher/ZipUtil;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "extractApk("

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ") failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 91
    nop

    .line 68
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return v0

    :array_0
    .array-data 1
        -0x80t
        -0x56t
        0x71t
        -0x6ct
        -0x11t
        -0x71t
        -0x63t
        0x2ct
        -0x6ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1dt
        -0x3bt
        0x1ft
        -0x20t
        -0x72t
        -0x1at
        -0xdt
        0x49t
    .end array-data

    :array_2
    .array-data 1
        0x50t
        -0x9t
        0x9t
        0x3dt
        0x62t
        0x46t
        -0x60t
        0x42t
        0x50t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x35t
        -0x67t
        0x7dt
        0x4ft
        0x1bt
        0x8t
        -0x3ft
        0x2ft
    .end array-data

    :array_4
    .array-data 1
        -0x1et
        0x3t
        0x69t
    .end array-data

    :array_5
    .array-data 1
        -0x7at
        0x70t
        0x1dt
        -0x73t
        0x54t
        -0x46t
        -0x80t
        -0x68t
    .end array-data
.end method

.method public final listEntries(Ljava/io/File;)Ljava/util/List;
    .locals 6
    .param p1, "apk"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 47
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 48
    .local v0, "names":Ljava/util/ArrayList;
    nop

    .line 49
    :try_start_0
    new-instance v1, Ljava/util/zip/ZipInputStream;

    new-instance v2, Ljava/io/FileInputStream;

    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v2, Ljava/io/InputStream;

    invoke-direct {v1, v2}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/util/zip/ZipInputStream;

    .local v2, "zin":Ljava/util/zip/ZipInputStream;
    const/4 v3, 0x0

    .line 50
    .local v3, "$i$a$-use-ZipUtil$listEntries$1":I
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v4

    .line 51
    .local v4, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    if-eqz v4, :cond_0

    .line 52
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 53
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v5

    move-object v4, v5

    goto :goto_0

    .line 55
    :cond_0
    nop

    .end local v2    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v3    # "$i$a$-use-ZipUtil$listEntries$1":I
    .end local v4    # "e":Ljava/util/zip/ZipEntry;
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 49
    const/4 v2, 0x0

    :try_start_2
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catchall_0
    move-exception v2

    .end local v0    # "names":Ljava/util/ArrayList;
    .end local p1    # "apk":Ljava/io/File;
    :try_start_3
    throw v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .restart local v0    # "names":Ljava/util/ArrayList;
    .restart local p1    # "apk":Ljava/io/File;
    :catchall_1
    move-exception v3

    :try_start_4
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v0    # "names":Ljava/util/ArrayList;
    .end local p1    # "apk":Ljava/io/File;
    throw v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 56
    .restart local v0    # "names":Ljava/util/ArrayList;
    .restart local p1    # "apk":Ljava/io/File;
    :catchall_2
    move-exception v1

    .line 57
    :goto_1
    move-object v1, v0

    check-cast v1, Ljava/util/List;

    return-object v1

    nop

    :array_0
    .array-data 1
        -0x25t
        0x23t
        0x78t
    .end array-data

    :array_1
    .array-data 1
        -0x46t
        0x53t
        0x13t
        -0x55t
        -0x10t
        0x44t
        0x75t
        -0x5at
    .end array-data
.end method

.method public final listInnerApks(Ljava/io/File;)Ljava/util/List;
    .locals 12
    .param p1, "container"    # Ljava/io/File;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/patcher/ZipUtil;->listEntries(Ljava/io/File;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v2, 0x0

    .line 147
    .local v2, "$i$f$filter":I
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    check-cast v3, Ljava/util/Collection;

    .local v3, "destination$iv$iv":Ljava/util/Collection;
    move-object v4, v0

    .local v4, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v5, 0x0

    .line 148
    .local v5, "$i$f$filterTo":I
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .local v7, "element$iv$iv":Ljava/lang/Object;
    move-object v8, v7

    check-cast v8, Ljava/lang/String;

    .local v8, "it":Ljava/lang/String;
    const/4 v9, 0x0

    .line 64
    .local v9, "$i$a$-filter-ZipUtil$listInnerApks$1":I
    const/4 v10, 0x4

    new-array v10, v10, [B

    fill-array-data v10, :array_2

    new-array v11, v1, [B

    fill-array-data v11, :array_3

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x1

    invoke-static {v8, v10, v11}, Lkotlin/text/StringsKt;->endsWith(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v8

    .line 148
    .end local v8    # "it":Ljava/lang/String;
    .end local v9    # "$i$a$-filter-ZipUtil$listInnerApks$1":I
    if-eqz v8, :cond_0

    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 149
    .end local v7    # "element$iv$iv":Ljava/lang/Object;
    :cond_1
    nop

    .end local v3    # "destination$iv$iv":Ljava/util/Collection;
    .end local v4    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v5    # "$i$f$filterTo":I
    move-object v1, v3

    check-cast v1, Ljava/util/List;

    .line 147
    nop

    .line 64
    .end local v0    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v2    # "$i$f$filter":I
    return-object v1

    nop

    :array_0
    .array-data 1
        -0x15t
        -0x3t
        0x66t
        -0x23t
        0x38t
        0x75t
        -0x12t
        0x58t
        -0x6t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x78t
        -0x6et
        0x8t
        -0x57t
        0x59t
        0x1ct
        -0x80t
        0x3dt
    .end array-data

    :array_2
    .array-data 1
        -0x49t
        -0x7ct
        -0x13t
        0x1dt
    .end array-data

    :array_3
    .array-data 1
        -0x67t
        -0x1bt
        -0x63t
        0x76t
        0x42t
        -0x80t
        0xat
        -0x64t
    .end array-data
.end method

.method public final readEntry(Ljava/io/File;Ljava/lang/String;)[B
    .locals 10
    .param p1, "apk"    # Ljava/io/File;
    .param p2, "entryName"    # Ljava/lang/String;

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    nop

    .line 22
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/util/zip/ZipInputStream;

    new-instance v2, Ljava/io/FileInputStream;

    invoke-direct {v2, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v2, Ljava/io/InputStream;

    invoke-direct {v1, v2}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    check-cast v1, Ljava/io/Closeable;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    move-object v2, v1

    check-cast v2, Ljava/util/zip/ZipInputStream;

    .local v2, "zin":Ljava/util/zip/ZipInputStream;
    const/4 v3, 0x0

    .line 23
    .local v3, "$i$a$-use-ZipUtil$readEntry$1":I
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v4

    .line 24
    .local v4, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    if-eqz v4, :cond_3

    .line 25
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 26
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v6

    long-to-int v6, v6

    const/4 v7, 0x0

    invoke-static {v6, v7}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    .line 27
    .local v5, "bos":Ljava/io/ByteArrayOutputStream;
    const/high16 v6, 0x10000

    new-array v6, v6, [B

    .line 28
    .local v6, "buf":[B
    invoke-virtual {v2, v6}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v8

    .line 29
    .local v8, "n":I
    :goto_1
    if-ltz v8, :cond_1

    .line 30
    if-lez v8, :cond_0

    invoke-virtual {v5, v6, v7, v8}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 31
    :cond_0
    invoke-virtual {v2, v6}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v9

    move v8, v9

    goto :goto_1

    .line 33
    :cond_1
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v2    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v3    # "$i$a$-use-ZipUtil$readEntry$1":I
    .end local v4    # "e":Ljava/util/zip/ZipEntry;
    .end local v5    # "bos":Ljava/io/ByteArrayOutputStream;
    .end local v6    # "buf":[B
    .end local v8    # "n":I
    :try_start_2
    invoke-static {v1, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    return-object v7

    .line 35
    .restart local v2    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v3    # "$i$a$-use-ZipUtil$readEntry$1":I
    .restart local v4    # "e":Ljava/util/zip/ZipEntry;
    :cond_2
    :try_start_3
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v5

    move-object v4, v5

    goto :goto_0

    .line 37
    :cond_3
    nop

    .end local v2    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v3    # "$i$a$-use-ZipUtil$readEntry$1":I
    .end local v4    # "e":Ljava/util/zip/ZipEntry;
    sget-object v2, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 22
    :try_start_4
    invoke-static {v1, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 38
    goto :goto_2

    .line 22
    :catchall_0
    move-exception v2

    .end local p1    # "apk":Ljava/io/File;
    .end local p2    # "entryName":Ljava/lang/String;
    :try_start_5
    throw v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .restart local p1    # "apk":Ljava/io/File;
    .restart local p2    # "entryName":Ljava/lang/String;
    :catchall_1
    move-exception v3

    :try_start_6
    invoke-static {v1, v2}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local p1    # "apk":Ljava/io/File;
    .end local p2    # "entryName":Ljava/lang/String;
    throw v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 39
    .restart local p1    # "apk":Ljava/io/File;
    .restart local p2    # "entryName":Ljava/lang/String;
    :catchall_2
    move-exception v1

    .line 40
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/patcher/ZipUtil;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "readEntry("

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ") failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 41
    nop

    .line 21
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return-object v0

    :array_0
    .array-data 1
        -0x30t
        -0x3at
        -0x22t
    .end array-data

    :array_1
    .array-data 1
        -0x4ft
        -0x4at
        -0x4bt
        0x3dt
        0x33t
        -0x46t
        0x2dt
        -0xdt
    .end array-data

    :array_2
    .array-data 1
        0x73t
        -0x4at
        -0x7dt
        0x41t
        0x2ct
        -0x60t
        -0x72t
        0xct
        0x73t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x16t
        -0x28t
        -0x9t
        0x33t
        0x55t
        -0x12t
        -0x11t
        0x61t
    .end array-data
.end method

.method public final repackContainer(Ljava/io/File;Ljava/io/File;Ljava/util/Map;)Z
    .locals 10
    .param p1, "container"    # Ljava/io/File;
    .param p2, "dst"    # Ljava/io/File;
    .param p3, "replaceFiles"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/io/File;",
            ">;)Z"
        }
    .end annotation

    const/16 v0, 0x9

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

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    nop

    .line 107
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/util/zip/ZipOutputStream;

    new-instance v2, Ljava/io/FileOutputStream;

    invoke-direct {v2, p2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    check-cast v2, Ljava/io/OutputStream;

    invoke-direct {v1, v2}, Ljava/util/zip/ZipOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 108
    .local v1, "out":Ljava/util/zip/ZipOutputStream;
    nop

    .line 109
    :try_start_1
    new-instance v2, Ljava/util/zip/ZipInputStream;

    new-instance v3, Ljava/io/FileInputStream;

    invoke-direct {v3, p1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v3, Ljava/io/InputStream;

    invoke-direct {v2, v3}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 110
    .local v2, "inApk":Ljava/util/zip/ZipInputStream;
    nop

    .line 111
    const/high16 v3, 0x10000

    :try_start_2
    new-array v3, v3, [B

    .line 112
    .local v3, "buf":[B
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v4

    .line 113
    .local v4, "e":Ljava/util/zip/ZipEntry;
    :goto_0
    if-eqz v4, :cond_5

    .line 114
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v5

    .line 115
    .local v5, "name":Ljava/lang/String;
    invoke-interface {p3, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    .line 116
    .local v6, "rep":Ljava/io/File;
    new-instance v7, Ljava/util/zip/ZipEntry;

    invoke-direct {v7, v5}, Ljava/util/zip/ZipEntry;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/util/zip/ZipOutputStream;->putNextEntry(Ljava/util/zip/ZipEntry;)V

    .line 117
    if-eqz v6, :cond_2

    .line 118
    new-instance v7, Ljava/io/FileInputStream;

    invoke-direct {v7, v6}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 119
    .local v7, "fin":Ljava/io/FileInputStream;
    nop

    .line 120
    :try_start_3
    invoke-virtual {v7, v3}, Ljava/io/FileInputStream;->read([B)I

    move-result v8

    .line 121
    .local v8, "n":I
    :goto_1
    if-ltz v8, :cond_1

    .line 122
    if-lez v8, :cond_0

    invoke-virtual {v1, v3, v0, v8}, Ljava/util/zip/ZipOutputStream;->write([BII)V

    .line 123
    :cond_0
    invoke-virtual {v7, v3}, Ljava/io/FileInputStream;->read([B)I

    move-result v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    move v8, v9

    goto :goto_1

    .line 125
    .end local v8    # "n":I
    :cond_1
    :try_start_4
    invoke-virtual {v7}, Ljava/io/FileInputStream;->close()V

    goto :goto_3

    :catchall_0
    move-exception v8

    invoke-virtual {v7}, Ljava/io/FileInputStream;->close()V

    .end local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .end local v2    # "inApk":Ljava/util/zip/ZipInputStream;
    .end local p1    # "container":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replaceFiles":Ljava/util/Map;
    throw v8

    .line 127
    .end local v7    # "fin":Ljava/io/FileInputStream;
    .restart local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .restart local v2    # "inApk":Ljava/util/zip/ZipInputStream;
    .restart local p1    # "container":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replaceFiles":Ljava/util/Map;
    :cond_2
    invoke-virtual {v2, v3}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v7

    .line 128
    .local v7, "n":I
    :goto_2
    if-ltz v7, :cond_4

    .line 129
    if-lez v7, :cond_3

    invoke-virtual {v1, v3, v0, v7}, Ljava/util/zip/ZipOutputStream;->write([BII)V

    .line 130
    :cond_3
    invoke-virtual {v2, v3}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v8

    move v7, v8

    goto :goto_2

    .line 133
    .end local v7    # "n":I
    :cond_4
    :goto_3
    invoke-virtual {v1}, Ljava/util/zip/ZipOutputStream;->closeEntry()V

    .line 134
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v4, v7

    .end local v5    # "name":Ljava/lang/String;
    .end local v6    # "rep":Ljava/io/File;
    goto :goto_0

    .line 136
    .end local v3    # "buf":[B
    .end local v4    # "e":Ljava/util/zip/ZipEntry;
    :cond_5
    :try_start_5
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 137
    .end local v2    # "inApk":Ljava/util/zip/ZipInputStream;
    :try_start_6
    invoke-virtual {v1}, Ljava/util/zip/ZipOutputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 138
    nop

    .end local v1    # "out":Ljava/util/zip/ZipOutputStream;
    const/4 v0, 0x1

    goto :goto_4

    .line 136
    .restart local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .restart local v2    # "inApk":Ljava/util/zip/ZipInputStream;
    :catchall_1
    move-exception v3

    :try_start_7
    invoke-virtual {v2}, Ljava/util/zip/ZipInputStream;->close()V

    .end local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .end local p1    # "container":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replaceFiles":Ljava/util/Map;
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    .line 137
    .end local v2    # "inApk":Ljava/util/zip/ZipInputStream;
    .restart local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .restart local p1    # "container":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replaceFiles":Ljava/util/Map;
    :catchall_2
    move-exception v2

    :try_start_8
    invoke-virtual {v1}, Ljava/util/zip/ZipOutputStream;->close()V

    .end local p1    # "container":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replaceFiles":Ljava/util/Map;
    throw v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 139
    .end local v1    # "out":Ljava/util/zip/ZipOutputStream;
    .restart local p1    # "container":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replaceFiles":Ljava/util/Map;
    :catchall_3
    move-exception v1

    .line 140
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/patcher/ZipUtil;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "repackContainer failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 141
    invoke-virtual {p2}, Ljava/io/File;->delete()Z

    .line 142
    nop

    .line 106
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_4
    return v0

    nop

    :array_0
    .array-data 1
        -0x7bt
        -0x40t
        0x56t
        0x4ct
        0x26t
        -0x8t
        0x7et
        0x5bt
        -0x6ct
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1at
        -0x51t
        0x38t
        0x38t
        0x47t
        -0x6ft
        0x10t
        0x3et
    .end array-data

    :array_2
    .array-data 1
        -0x35t
        -0x7ft
        0x73t
    .end array-data

    :array_3
    .array-data 1
        -0x51t
        -0xet
        0x7t
        -0x66t
        0x4bt
        0x2et
        -0x15t
        -0x1ct
    .end array-data

    :array_4
    .array-data 1
        -0x5at
        -0x53t
        -0x22t
        0x60t
        -0x59t
        -0x63t
        -0x44t
        0x4ft
        -0x43t
        -0x5ct
        -0x35t
        0x7ft
    .end array-data

    :array_5
    .array-data 1
        -0x2ct
        -0x38t
        -0x52t
        0xct
        -0x3at
        -0x2t
        -0x27t
        0x9t
    .end array-data
.end method
