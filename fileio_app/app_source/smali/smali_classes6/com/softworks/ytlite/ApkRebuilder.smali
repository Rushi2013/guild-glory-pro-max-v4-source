.class public final Lcom/softworks/ytlite/ApkRebuilder;
.super Ljava/lang/Object;
.source "ApkRebuilder.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002Jb\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0014\u0008\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00102\u001a\u0008\u0002\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00140\u00132\u000e\u0008\u0002\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\t0\u00162\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/softworks/ytlite/ApkRebuilder;",
        "",
        "()V",
        "CENTRAL_SIG",
        "",
        "EOCD_SIG",
        "LOCAL_SIG",
        "STREAM_THRESHOLD",
        "TAG",
        "",
        "rebuild",
        "",
        "src",
        "Ljava/io/File;",
        "dst",
        "replace",
        "",
        "",
        "add",
        "",
        "Lkotlin/Pair;",
        "delete",
        "",
        "keepCompression",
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
.field private static final CENTRAL_SIG:I = 0x2014b50

.field private static final EOCD_SIG:I = 0x6054b50

.field public static final INSTANCE:Lcom/softworks/ytlite/ApkRebuilder;

.field private static final LOCAL_SIG:I = 0x4034b50

.field private static final STREAM_THRESHOLD:I = 0x1000000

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

    sput-object v0, Lcom/softworks/ytlite/ApkRebuilder;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/ApkRebuilder;

    invoke-direct {v0}, Lcom/softworks/ytlite/ApkRebuilder;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/ApkRebuilder;->INSTANCE:Lcom/softworks/ytlite/ApkRebuilder;

    return-void

    :array_0
    .array-data 1
        0x19t
        -0x25t
        -0x74t
        0x4at
        -0x16t
        -0x51t
        0x17t
        -0x41t
        0x32t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x40t
        -0x51t
        -0x24t
        0x2bt
        -0x62t
        -0x34t
        0x7ft
        -0x26t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final rebuild$alignExtra(Lkotlin/jvm/internal/Ref$LongRef;Ljava/lang/String;)[B
    .locals 13
    .param p0, "offset"    # Lkotlin/jvm/internal/Ref$LongRef;
    .param p1, "name"    # Ljava/lang/String;

    .line 71
    nop

    .line 72
    const/4 v0, 0x4

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    invoke-static {p1, v1, v3, v4, v5}, Lkotlin/text/StringsKt;->endsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v1

    const/4 v6, 0x3

    const-wide/16 v7, 0x4

    if-eqz v1, :cond_0

    move-wide v0, v7

    goto :goto_0

    .line 73
    :cond_0
    const/16 v1, 0xe

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v9, v2, [B

    fill-array-data v9, :array_3

    invoke-static {v1, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    move-wide v0, v7

    goto :goto_0

    .line 74
    :cond_1
    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v3, v4, v5}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-array v0, v6, [B

    fill-array-data v0, :array_6

    new-array v1, v2, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, v3, v4, v5}, Lkotlin/text/StringsKt;->endsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-wide/16 v0, 0x4000

    .line 71
    :goto_0
    nop

    .line 77
    .local v0, "alignment":J
    sget-object v5, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v5}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v5

    const/16 v9, 0xd

    new-array v9, v9, [B

    fill-array-data v9, :array_8

    new-array v2, v2, [B

    fill-array-data v2, :array_9

    invoke-static {v9, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v5, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v2, v5

    .line 79
    .local v2, "nameLen":I
    const-wide/16 v9, 0x1e

    int-to-long v11, v2

    add-long/2addr v11, v9

    add-long/2addr v11, v7

    .line 80
    .local v11, "base":J
    iget-wide v7, p0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    add-long/2addr v7, v11

    rem-long/2addr v7, v0

    sub-long v7, v0, v7

    rem-long/2addr v7, v0

    long-to-int v5, v7

    .line 81
    .local v5, "pad":I
    add-int/lit8 v7, v5, 0x4

    new-array v7, v7, [B

    .line 82
    .local v7, "extra":[B
    aput-byte v3, v7, v3

    const/4 v8, 0x1

    aput-byte v3, v7, v8

    .line 83
    and-int/lit16 v3, v5, 0xff

    int-to-byte v3, v3

    aput-byte v3, v7, v4

    .line 84
    ushr-int/lit8 v3, v5, 0x8

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v7, v6

    .line 85
    return-object v7

    .line 75
    .end local v0    # "alignment":J
    .end local v2    # "nameLen":I
    .end local v5    # "pad":I
    .end local v7    # "extra":[B
    .end local v11    # "base":J
    :cond_2
    return-object v5

    nop

    :array_0
    .array-data 1
        -0x1bt
        -0x45t
        -0xet
        0x35t
    .end array-data

    :array_1
    .array-data 1
        -0x35t
        -0x21t
        -0x69t
        0x4dt
        -0x29t
        0x59t
        0x79t
        0x5ft
    .end array-data

    :array_2
    .array-data 1
        0x21t
        0x3at
        -0x1dt
        0x50t
        0x48t
        0x27t
        -0x25t
        -0x29t
        0x20t
        0x71t
        -0xft
        0x4dt
        0x4et
        0x36t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x53t
        0x5ft
        -0x70t
        0x3ft
        0x3dt
        0x55t
        -0x48t
        -0x4et
    .end array-data

    :array_4
    .array-data 1
        -0x74t
        0x31t
        -0x2at
        0x62t
    .end array-data

    :array_5
    .array-data 1
        -0x20t
        0x58t
        -0x4ct
        0x4dt
        0x6ft
        0x44t
        -0x39t
        0x48t
    .end array-data

    :array_6
    .array-data 1
        -0x12t
        -0x69t
        -0x7bt
    .end array-data

    :array_7
    .array-data 1
        -0x40t
        -0x1ct
        -0x16t
        0x7dt
        0x10t
        0x32t
        -0x63t
        -0x72t
    .end array-data

    :array_8
    .array-data 1
        -0xct
        -0x2t
        0x1t
        -0x22t
        -0x7dt
        0x2at
        0x48t
        -0x52t
        -0x45t
        -0x4bt
        0x5bt
        -0x4et
        -0x2dt
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x6dt
        -0x65t
        0x75t
        -0x64t
        -0x6t
        0x5et
        0x2dt
        -0x23t
    .end array-data
.end method

.method private static final rebuild$crcOf([B)J
    .locals 3
    .param p0, "bytes"    # [B

    .line 191
    new-instance v0, Ljava/util/zip/CRC32;

    invoke-direct {v0}, Ljava/util/zip/CRC32;-><init>()V

    .line 192
    .local v0, "c":Ljava/util/zip/CRC32;
    invoke-virtual {v0, p0}, Ljava/util/zip/CRC32;->update([B)V

    .line 193
    invoke-virtual {v0}, Ljava/util/zip/CRC32;->getValue()J

    move-result-wide v1

    return-wide v1
.end method

.method public static synthetic rebuild$default(Lcom/softworks/ytlite/ApkRebuilder;Ljava/io/File;Ljava/io/File;Ljava/util/Map;Ljava/util/List;Ljava/util/Set;ZILjava/lang/Object;)Z
    .locals 7

    .line 41
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_0

    .line 44
    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object p3

    move-object v3, p3

    goto :goto_0

    .line 41
    :cond_0
    move-object v3, p3

    :goto_0
    and-int/lit8 p3, p7, 0x8

    if-eqz p3, :cond_1

    .line 45
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object p4

    move-object v4, p4

    goto :goto_1

    .line 41
    :cond_1
    move-object v4, p4

    :goto_1
    and-int/lit8 p3, p7, 0x10

    if-eqz p3, :cond_2

    .line 46
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object p5

    move-object v5, p5

    goto :goto_2

    .line 41
    :cond_2
    move-object v5, p5

    :goto_2
    and-int/lit8 p3, p7, 0x20

    if-eqz p3, :cond_3

    .line 47
    const/4 p6, 0x1

    move v6, p6

    goto :goto_3

    .line 41
    :cond_3
    move v6, p6

    :goto_3
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-virtual/range {v0 .. v6}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild(Ljava/io/File;Ljava/io/File;Ljava/util/Map;Ljava/util/List;Ljava/util/Set;Z)Z

    move-result p0

    return p0
.end method

.method private static final rebuild$putInt(Ljava/io/OutputStream;I)V
    .locals 1
    .param p0, "os"    # Ljava/io/OutputStream;
    .param p1, "v"    # I

    .line 58
    and-int/lit16 v0, p1, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 59
    ushr-int/lit8 v0, p1, 0x8

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 60
    ushr-int/lit8 v0, p1, 0x10

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 61
    ushr-int/lit8 v0, p1, 0x18

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 62
    return-void
.end method

.method private static final rebuild$putShort(Ljava/io/OutputStream;I)V
    .locals 1
    .param p0, "os"    # Ljava/io/OutputStream;
    .param p1, "v"    # I

    .line 64
    and-int/lit16 v0, p1, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 65
    ushr-int/lit8 v0, p1, 0x8

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write(I)V

    .line 66
    return-void
.end method

.method private static final rebuild$writeEntry(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;[BJ)V
    .locals 18
    .param p0, "offset"    # Lkotlin/jvm/internal/Ref$LongRef;
    .param p1, "out"    # Ljava/io/BufferedOutputStream;
    .param p2, "central"    # Ljava/io/ByteArrayOutputStream;
    .param p3, "entryCount"    # Lkotlin/jvm/internal/Ref$IntRef;
    .param p4, "name"    # Ljava/lang/String;
    .param p5, "data"    # [B
    .param p6, "crc"    # J

    .line 90
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-wide/from16 v6, p6

    sget-object v8, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v4, v8}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v8

    const/16 v9, 0xd

    new-array v9, v9, [B

    fill-array-data v9, :array_0

    const/16 v10, 0x8

    new-array v10, v10, [B

    fill-array-data v10, :array_1

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-static {v8, v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .local v8, "nameBytes":[B
    invoke-static {v0, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$alignExtra(Lkotlin/jvm/internal/Ref$LongRef;Ljava/lang/String;)[B

    move-result-object v9

    .line 92
    .local v9, "extra":[B
    const/4 v10, 0x0

    if-eqz v9, :cond_0

    array-length v11, v9

    goto :goto_0

    :cond_0
    move v11, v10

    .line 93
    .local v11, "extraLen":I
    :goto_0
    iget-wide v12, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 96
    .local v12, "localOffset":J
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    const v15, 0x4034b50

    invoke-static {v14, v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 97
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    const/16 v15, 0x14

    invoke-static {v14, v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 98
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    invoke-static {v14, v10}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 99
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    invoke-static {v14, v10}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 100
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    invoke-static {v14, v10}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 101
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    const/16 v10, 0x21

    invoke-static {v14, v10}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 102
    move-object v14, v1

    check-cast v14, Ljava/io/OutputStream;

    long-to-int v10, v6

    invoke-static {v14, v10}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 103
    move-object v10, v1

    check-cast v10, Ljava/io/OutputStream;

    array-length v14, v5

    invoke-static {v10, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 104
    move-object v10, v1

    check-cast v10, Ljava/io/OutputStream;

    array-length v14, v5

    invoke-static {v10, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 105
    move-object v10, v1

    check-cast v10, Ljava/io/OutputStream;

    array-length v14, v8

    invoke-static {v10, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 106
    move-object v10, v1

    check-cast v10, Ljava/io/OutputStream;

    invoke-static {v10, v11}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 107
    invoke-virtual {v1, v8}, Ljava/io/BufferedOutputStream;->write([B)V

    .line 108
    if-eqz v9, :cond_1

    invoke-virtual {v1, v9}, Ljava/io/BufferedOutputStream;->write([B)V

    .line 109
    :cond_1
    invoke-virtual {v1, v5}, Ljava/io/BufferedOutputStream;->write([B)V

    .line 110
    iget-wide v3, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    array-length v10, v8

    move-object v14, v9

    .end local v9    # "extra":[B
    .local v14, "extra":[B
    int-to-long v9, v10

    const-wide/16 v16, 0x1e

    add-long v9, v9, v16

    move-wide/from16 v16, v12

    .end local v12    # "localOffset":J
    .local v16, "localOffset":J
    int-to-long v12, v11

    add-long/2addr v9, v12

    array-length v12, v5

    int-to-long v12, v12

    add-long/2addr v9, v12

    add-long/2addr v3, v9

    iput-wide v3, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 113
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const v4, 0x2014b50

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 114
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/16 v4, 0x31e

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 115
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 116
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 117
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 118
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 119
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/16 v4, 0x21

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 120
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    long-to-int v4, v6

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 121
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    array-length v4, v5

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 122
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    array-length v4, v5

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 123
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    array-length v4, v8

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 124
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v11}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 125
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 126
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 127
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 128
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 129
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    move-wide/from16 v9, v16

    .end local v16    # "localOffset":J
    .local v9, "localOffset":J
    long-to-int v4, v9

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 130
    invoke-virtual {v2, v8}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 131
    if-eqz v14, :cond_2

    move-object v3, v14

    .end local v14    # "extra":[B
    .local v3, "extra":[B
    invoke-virtual {v2, v3}, Ljava/io/ByteArrayOutputStream;->write([B)V

    goto :goto_1

    .end local v3    # "extra":[B
    .restart local v14    # "extra":[B
    :cond_2
    move-object v3, v14

    .line 132
    .end local v14    # "extra":[B
    .restart local v3    # "extra":[B
    :goto_1
    move-object/from16 v4, p3

    iget v12, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    add-int/lit8 v12, v12, 0x1

    iput v12, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 133
    return-void

    :array_0
    .array-data 1
        0x16t
        -0x17t
        0x58t
        -0x7dt
        -0x76t
        0x5dt
        -0x2at
        0x3t
        0x59t
        -0x5et
        0x2t
        -0x11t
        -0x26t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x71t
        -0x74t
        0x2ct
        -0x3ft
        -0xdt
        0x29t
        -0x4dt
        0x70t
    .end array-data
.end method

.method private static final rebuild$writeEntryStreamed(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Ljava/util/zip/ZipInputStream;JJ)V
    .locals 23
    .param p0, "offset"    # Lkotlin/jvm/internal/Ref$LongRef;
    .param p1, "out"    # Ljava/io/BufferedOutputStream;
    .param p2, "central"    # Ljava/io/ByteArrayOutputStream;
    .param p3, "entryCount"    # Lkotlin/jvm/internal/Ref$IntRef;
    .param p4, "name"    # Ljava/lang/String;
    .param p5, "zin"    # Ljava/util/zip/ZipInputStream;
    .param p6, "size"    # J
    .param p8, "crc"    # J

    .line 140
    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-wide/from16 v6, p6

    move-wide/from16 v8, p8

    sget-object v10, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-virtual {v4, v10}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v10

    const/16 v11, 0xd

    new-array v11, v11, [B

    fill-array-data v11, :array_0

    const/16 v12, 0x8

    new-array v12, v12, [B

    fill-array-data v12, :array_1

    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 141
    .local v10, "nameBytes":[B
    invoke-static {v0, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$alignExtra(Lkotlin/jvm/internal/Ref$LongRef;Ljava/lang/String;)[B

    move-result-object v11

    .line 142
    .local v11, "extra":[B
    if-eqz v11, :cond_0

    array-length v13, v11

    goto :goto_0

    :cond_0
    const/4 v13, 0x0

    .line 143
    .local v13, "extraLen":I
    :goto_0
    iget-wide v14, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 145
    .local v14, "localOffset":J
    move-object v12, v1

    check-cast v12, Ljava/io/OutputStream;

    const v4, 0x4034b50

    invoke-static {v12, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 146
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    const/16 v12, 0x14

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 147
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    const/4 v12, 0x0

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 148
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 149
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 150
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    const/16 v12, 0x21

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 151
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    long-to-int v12, v8

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 152
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    long-to-int v12, v6

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 153
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    long-to-int v12, v6

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 154
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    array-length v12, v10

    invoke-static {v4, v12}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 155
    move-object v4, v1

    check-cast v4, Ljava/io/OutputStream;

    invoke-static {v4, v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 156
    invoke-virtual {v1, v10}, Ljava/io/BufferedOutputStream;->write([B)V

    .line 157
    if-eqz v11, :cond_1

    invoke-virtual {v1, v11}, Ljava/io/BufferedOutputStream;->write([B)V

    .line 159
    :cond_1
    const/high16 v4, 0x10000

    new-array v4, v4, [B

    .line 160
    .local v4, "buf":[B
    const-wide/16 v16, 0x0

    .line 161
    .local v16, "total":J
    invoke-virtual {v5, v4}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v12

    .line 162
    .local v12, "n":I
    :goto_1
    if-ltz v12, :cond_3

    .line 163
    if-lez v12, :cond_2

    const/4 v3, 0x0

    invoke-virtual {v1, v4, v3, v12}, Ljava/io/BufferedOutputStream;->write([BII)V

    move-wide/from16 v18, v14

    .end local v14    # "localOffset":J
    .local v18, "localOffset":J
    int-to-long v14, v12

    add-long v16, v16, v14

    goto :goto_2

    .end local v18    # "localOffset":J
    .restart local v14    # "localOffset":J
    :cond_2
    move-wide/from16 v18, v14

    .line 164
    .end local v14    # "localOffset":J
    .restart local v18    # "localOffset":J
    :goto_2
    invoke-virtual {v5, v4}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v12

    move-object/from16 v3, p3

    move-wide/from16 v14, v18

    goto :goto_1

    .line 166
    .end local v18    # "localOffset":J
    .restart local v14    # "localOffset":J
    :cond_3
    move-wide/from16 v18, v14

    .end local v14    # "localOffset":J
    .restart local v18    # "localOffset":J
    iget-wide v14, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    array-length v3, v10

    move-object/from16 v20, v4

    .end local v4    # "buf":[B
    .local v20, "buf":[B
    int-to-long v3, v3

    const-wide/16 v21, 0x1e

    add-long v3, v3, v21

    move-object/from16 v21, v11

    move/from16 v22, v12

    .end local v11    # "extra":[B
    .end local v12    # "n":I
    .local v21, "extra":[B
    .local v22, "n":I
    int-to-long v11, v13

    add-long/2addr v3, v11

    add-long v3, v3, v16

    add-long/2addr v14, v3

    iput-wide v14, v0, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 168
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const v4, 0x2014b50

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 169
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/16 v4, 0x31e

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 170
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/16 v4, 0x14

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 171
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 172
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 173
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 174
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/16 v4, 0x21

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 175
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    long-to-int v4, v8

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 176
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    long-to-int v4, v6

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 177
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    long-to-int v4, v6

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 178
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    array-length v4, v10

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 179
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 180
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    const/4 v4, 0x0

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 181
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 182
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 183
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 184
    move-object v3, v2

    check-cast v3, Ljava/io/OutputStream;

    move-wide/from16 v11, v18

    .end local v18    # "localOffset":J
    .local v11, "localOffset":J
    long-to-int v4, v11

    invoke-static {v3, v4}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 185
    invoke-virtual {v2, v10}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 186
    if-eqz v21, :cond_4

    move-object/from16 v3, v21

    .end local v21    # "extra":[B
    .local v3, "extra":[B
    invoke-virtual {v2, v3}, Ljava/io/ByteArrayOutputStream;->write([B)V

    goto :goto_3

    .end local v3    # "extra":[B
    .restart local v21    # "extra":[B
    :cond_4
    move-object/from16 v3, v21

    .line 187
    .end local v21    # "extra":[B
    .restart local v3    # "extra":[B
    :goto_3
    move-object/from16 v4, p3

    iget v14, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    add-int/lit8 v14, v14, 0x1

    iput v14, v4, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    .line 188
    return-void

    :array_0
    .array-data 1
        -0x4ct
        -0x1ft
        -0x6ft
        0x44t
        -0x1ft
        -0x51t
        -0x57t
        -0x54t
        -0x5t
        -0x56t
        -0x35t
        0x28t
        -0x4ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x2dt
        -0x7ct
        -0x1bt
        0x6t
        -0x68t
        -0x25t
        -0x34t
        -0x21t
    .end array-data
.end method


# virtual methods
.method public final rebuild(Ljava/io/File;Ljava/io/File;Ljava/util/Map;Ljava/util/List;Ljava/util/Set;Z)Z
    .locals 30
    .param p1, "src"    # Ljava/io/File;
    .param p2, "dst"    # Ljava/io/File;
    .param p3, "replace"    # Ljava/util/Map;
    .param p4, "add"    # Ljava/util/List;
    .param p5, "delete"    # Ljava/util/Set;
    .param p6, "keepCompression"    # Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/File;",
            "Ljava/io/File;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[B>;",
            "Ljava/util/List<",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "[B>;>;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;Z)Z"
        }
    .end annotation

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    const/4 v0, 0x3

    new-array v5, v0, [B

    fill-array-data v5, :array_0

    const/16 v6, 0x8

    new-array v7, v6, [B

    fill-array-data v7, :array_1

    invoke-static {v5, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v5, v0, [B

    fill-array-data v5, :array_2

    new-array v7, v6, [B

    fill-array-data v7, :array_3

    invoke-static {v5, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v5, 0x7

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v7, v6, [B

    fill-array-data v7, :array_5

    invoke-static {v5, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v5, v6, [B

    fill-array-data v5, :array_7

    invoke-static {v0, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v5, p4

    invoke-static {v5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_8

    new-array v6, v6, [B

    fill-array-data v6, :array_9

    invoke-static {v0, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    nop

    .line 50
    const/4 v6, 0x0

    :try_start_0
    new-instance v0, Ljava/io/BufferedOutputStream;

    new-instance v7, Ljava/io/FileOutputStream;

    invoke-direct {v7, v2}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    check-cast v7, Ljava/io/OutputStream;

    invoke-direct {v0, v7}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_b

    move-object v7, v0

    .line 51
    .local v7, "out":Ljava/io/BufferedOutputStream;
    nop

    .line 53
    :try_start_1
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    move-object v14, v0

    .line 54
    .local v14, "central":Ljava/io/ByteArrayOutputStream;
    new-instance v0, Lkotlin/jvm/internal/Ref$LongRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    move-object v15, v0

    .line 55
    .local v15, "offset":Lkotlin/jvm/internal/Ref$LongRef;
    new-instance v0, Lkotlin/jvm/internal/Ref$IntRef;

    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    move-object v12, v0

    .line 196
    .local v12, "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    move-object v11, v0

    .line 200
    .local v11, "written":Ljava/util/HashSet;
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    move-object v10, v0

    .line 201
    .local v10, "addMap":Ljava/util/LinkedHashMap;
    invoke-interface/range {p4 .. p4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lkotlin/Pair;

    invoke-virtual {v8}, Lkotlin/Pair;->component1()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .local v9, "path":Ljava/lang/String;
    invoke-virtual {v8}, Lkotlin/Pair;->component2()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [B

    .line 202
    .local v8, "bytes":[B
    invoke-virtual {v10, v9}, Ljava/util/LinkedHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_0

    move-object v13, v10

    check-cast v13, Ljava/util/Map;

    invoke-interface {v13, v9, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 205
    .end local v8    # "bytes":[B
    .end local v9    # "path":Ljava/lang/String;
    :cond_1
    new-instance v0, Ljava/util/zip/ZipInputStream;

    new-instance v8, Ljava/io/BufferedInputStream;

    new-instance v9, Ljava/io/FileInputStream;

    invoke-direct {v9, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    check-cast v9, Ljava/io/InputStream;

    invoke-direct {v8, v9}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V

    check-cast v8, Ljava/io/InputStream;

    invoke-direct {v0, v8}, Ljava/util/zip/ZipInputStream;-><init>(Ljava/io/InputStream;)V

    move-object v9, v0

    check-cast v9, Ljava/io/Closeable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_9

    :try_start_2
    move-object v0, v9

    check-cast v0, Ljava/util/zip/ZipInputStream;

    .local v0, "zin":Ljava/util/zip/ZipInputStream;
    const/16 v18, 0x0

    .line 206
    .local v18, "$i$a$-use-ApkRebuilder$rebuild$1":I
    invoke-virtual {v0}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_6

    move-object/from16 v19, v8

    .line 207
    .local v19, "entry":Ljava/util/zip/ZipEntry;
    :goto_1
    if-eqz v19, :cond_9

    .line 208
    :try_start_3
    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getName()Ljava/lang/String;

    move-result-object v8

    .line 209
    .local v8, "name":Ljava/lang/String;
    invoke-interface {v4, v8}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_8

    move-object v13, v10

    check-cast v13, Ljava/util/Map;

    invoke-interface {v13, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2

    move-object/from16 v20, v8

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    goto/16 :goto_4

    .line 219
    :cond_2
    invoke-virtual {v11, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-nez v13, :cond_3

    .line 220
    :try_start_4
    invoke-virtual {v0}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    move-object/from16 v19, v13

    .line 221
    goto :goto_1

    .line 205
    .end local v0    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v8    # "name":Ljava/lang/String;
    .end local v18    # "$i$a$-use-ApkRebuilder$rebuild$1":I
    .end local v19    # "entry":Ljava/util/zip/ZipEntry;
    :catchall_0
    move-exception v0

    move-object v8, v9

    move-object/from16 v22, v10

    move-object v13, v12

    move-object v12, v14

    move-object v9, v15

    move-object v10, v0

    move v14, v6

    move-object v6, v11

    goto/16 :goto_6

    .line 223
    .restart local v0    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v18    # "$i$a$-use-ApkRebuilder$rebuild$1":I
    .restart local v19    # "entry":Ljava/util/zip/ZipEntry;
    :cond_3
    :try_start_5
    invoke-interface {v3, v8}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_4

    .line 224
    invoke-static {v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v3, v8}, Lkotlin/collections/MapsKt;->getValue(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, [B

    .line 225
    .local v13, "bytes":[B
    invoke-static {v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$crcOf([B)J

    move-result-wide v16
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object/from16 v20, v8

    .end local v8    # "name":Ljava/lang/String;
    .local v20, "name":Ljava/lang/String;
    move-object v8, v15

    move-object/from16 v21, v9

    move-object v9, v7

    move-object/from16 v22, v10

    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .local v22, "addMap":Ljava/util/LinkedHashMap;
    move-object v10, v14

    move-object/from16 v23, v11

    .end local v11    # "written":Ljava/util/HashSet;
    .local v23, "written":Ljava/util/HashSet;
    move-object v11, v12

    move-object/from16 v24, v12

    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .local v24, "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    move-object/from16 v12, v20

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .local v25, "central":Ljava/io/ByteArrayOutputStream;
    .local v26, "offset":Lkotlin/jvm/internal/Ref$LongRef;
    move-wide/from16 v14, v16

    :try_start_6
    invoke-static/range {v8 .. v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$writeEntry(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;[BJ)V

    .end local v13    # "bytes":[B
    goto/16 :goto_3

    .line 226
    .end local v20    # "name":Ljava/lang/String;
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .end local v23    # "written":Ljava/util/HashSet;
    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v10    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v11    # "written":Ljava/util/HashSet;
    .restart local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :cond_4
    move-object/from16 v20, v8

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    .end local v8    # "name":Ljava/lang/String;
    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .end local v11    # "written":Ljava/util/HashSet;
    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v20    # "name":Ljava/lang/String;
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v23    # "written":Ljava/util/HashSet;
    .restart local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v8

    const-wide/32 v10, 0x1000000

    cmp-long v8, v8, v10

    if-lez v8, :cond_5

    .line 230
    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v14

    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getCrc()J

    move-result-wide v16

    move-object/from16 v8, v26

    move-object v9, v7

    move-object/from16 v10, v25

    move-object/from16 v11, v24

    move-object/from16 v12, v20

    move-object v13, v0

    invoke-static/range {v8 .. v17}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$writeEntryStreamed(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;Ljava/util/zip/ZipInputStream;JJ)V

    goto :goto_3

    .line 232
    :cond_5
    new-instance v8, Ljava/io/ByteArrayOutputStream;

    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getSize()J

    move-result-wide v9

    long-to-int v9, v9

    invoke-static {v9, v6}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v9

    invoke-direct {v8, v9}, Ljava/io/ByteArrayOutputStream;-><init>(I)V

    move-object v14, v8

    .line 233
    .local v14, "bos":Ljava/io/ByteArrayOutputStream;
    const/16 v8, 0x2000

    new-array v8, v8, [B

    move-object v15, v8

    .line 234
    .local v15, "buf":[B
    invoke-virtual {v0, v15}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v8

    move v12, v8

    .line 235
    .local v12, "n":I
    :goto_2
    if-ltz v12, :cond_7

    .line 236
    if-lez v12, :cond_6

    invoke-virtual {v14, v15, v6, v12}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 237
    :cond_6
    invoke-virtual {v0, v15}, Ljava/util/zip/ZipInputStream;->read([B)I

    move-result v8

    move v12, v8

    goto :goto_2

    .line 239
    :cond_7
    invoke-virtual {v14}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v13

    .line 240
    .local v13, "data":[B
    invoke-static/range {v20 .. v20}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual/range {v19 .. v19}, Ljava/util/zip/ZipEntry;->getCrc()J

    move-result-wide v16

    move-object/from16 v8, v26

    move-object v9, v7

    move-object/from16 v10, v25

    move-object/from16 v11, v24

    move/from16 v27, v12

    .end local v12    # "n":I
    .local v27, "n":I
    move-object/from16 v12, v20

    move-object/from16 v28, v14

    move-object/from16 v29, v15

    .end local v14    # "bos":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "buf":[B
    .local v28, "bos":Ljava/io/ByteArrayOutputStream;
    .local v29, "buf":[B
    move-wide/from16 v14, v16

    invoke-static/range {v8 .. v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$writeEntry(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;[BJ)V

    .line 242
    .end local v13    # "data":[B
    .end local v27    # "n":I
    .end local v28    # "bos":Ljava/io/ByteArrayOutputStream;
    .end local v29    # "buf":[B
    :goto_3
    invoke-virtual {v0}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v8

    move-object/from16 v19, v8

    move-object/from16 v9, v21

    move-object/from16 v10, v22

    move-object/from16 v11, v23

    move-object/from16 v12, v24

    move-object/from16 v14, v25

    move-object/from16 v15, v26

    .end local v20    # "name":Ljava/lang/String;
    goto/16 :goto_1

    .line 209
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .end local v23    # "written":Ljava/util/HashSet;
    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v8    # "name":Ljava/lang/String;
    .restart local v10    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v11    # "written":Ljava/util/HashSet;
    .local v12, "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .local v14, "central":Ljava/io/ByteArrayOutputStream;
    .local v15, "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :cond_8
    move-object/from16 v20, v8

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    .line 210
    .end local v8    # "name":Ljava/lang/String;
    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .end local v11    # "written":Ljava/util/HashSet;
    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v20    # "name":Ljava/lang/String;
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v23    # "written":Ljava/util/HashSet;
    .restart local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :goto_4
    invoke-virtual {v0}, Ljava/util/zip/ZipInputStream;->getNextEntry()Ljava/util/zip/ZipEntry;

    move-result-object v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    move-object/from16 v19, v8

    .line 211
    move-object/from16 v9, v21

    move-object/from16 v10, v22

    move-object/from16 v11, v23

    move-object/from16 v12, v24

    move-object/from16 v14, v25

    move-object/from16 v15, v26

    goto/16 :goto_1

    .line 205
    .end local v0    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v18    # "$i$a$-use-ApkRebuilder$rebuild$1":I
    .end local v19    # "entry":Ljava/util/zip/ZipEntry;
    .end local v20    # "name":Ljava/lang/String;
    :catchall_1
    move-exception v0

    move-object v10, v0

    move v14, v6

    move-object/from16 v8, v21

    move-object/from16 v6, v23

    move-object/from16 v13, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    goto/16 :goto_6

    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .end local v23    # "written":Ljava/util/HashSet;
    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v10    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v11    # "written":Ljava/util/HashSet;
    .restart local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :catchall_2
    move-exception v0

    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    move-object v10, v0

    move v14, v6

    move-object/from16 v8, v21

    move-object/from16 v6, v23

    move-object/from16 v13, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .end local v11    # "written":Ljava/util/HashSet;
    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v23    # "written":Ljava/util/HashSet;
    .restart local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    goto/16 :goto_6

    .line 244
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .end local v23    # "written":Ljava/util/HashSet;
    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v0    # "zin":Ljava/util/zip/ZipInputStream;
    .restart local v10    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v11    # "written":Ljava/util/HashSet;
    .restart local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v18    # "$i$a$-use-ApkRebuilder$rebuild$1":I
    .restart local v19    # "entry":Ljava/util/zip/ZipEntry;
    :cond_9
    move-object/from16 v21, v9

    move-object/from16 v22, v10

    move-object/from16 v23, v11

    move-object/from16 v24, v12

    move-object/from16 v25, v14

    move-object/from16 v26, v15

    .end local v0    # "zin":Ljava/util/zip/ZipInputStream;
    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .end local v11    # "written":Ljava/util/HashSet;
    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .end local v18    # "$i$a$-use-ApkRebuilder$rebuild$1":I
    .end local v19    # "entry":Ljava/util/zip/ZipEntry;
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v23    # "written":Ljava/util/HashSet;
    .restart local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :try_start_7
    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 205
    const/4 v0, 0x0

    move-object/from16 v8, v21

    :try_start_8
    invoke-static {v8, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 248
    move-object/from16 v0, v22

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v8
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_9

    if-eqz v8, :cond_b

    :try_start_9
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/Map$Entry;

    invoke-interface {v8}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    move-object v14, v9

    .local v14, "path":Ljava/lang/String;
    invoke-interface {v8}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    move-object v13, v8

    check-cast v13, [B

    .line 249
    .local v13, "bytes":[B
    move-object/from16 v15, v23

    .end local v23    # "written":Ljava/util/HashSet;
    .local v15, "written":Ljava/util/HashSet;
    invoke-virtual {v15, v14}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a

    .line 250
    invoke-static {v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$crcOf([B)J

    move-result-wide v16

    move-object/from16 v8, v26

    move-object v9, v7

    move-object/from16 v10, v25

    move-object/from16 v11, v24

    move-object v12, v14

    move-object/from16 v19, v0

    move-object v0, v14

    move-object v6, v15

    .end local v14    # "path":Ljava/lang/String;
    .end local v15    # "written":Ljava/util/HashSet;
    .local v0, "path":Ljava/lang/String;
    .local v6, "written":Ljava/util/HashSet;
    move-wide/from16 v14, v16

    invoke-static/range {v8 .. v15}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$writeEntry(Lkotlin/jvm/internal/Ref$LongRef;Ljava/io/BufferedOutputStream;Ljava/io/ByteArrayOutputStream;Lkotlin/jvm/internal/Ref$IntRef;Ljava/lang/String;[BJ)V

    .line 251
    invoke-virtual {v6, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-object/from16 v23, v6

    move-object/from16 v0, v19

    const/4 v6, 0x0

    goto :goto_5

    .line 249
    .end local v0    # "path":Ljava/lang/String;
    .end local v6    # "written":Ljava/util/HashSet;
    .restart local v14    # "path":Ljava/lang/String;
    .restart local v15    # "written":Ljava/util/HashSet;
    :cond_a
    move-object/from16 v19, v0

    move-object v0, v14

    move-object v6, v15

    .end local v14    # "path":Ljava/lang/String;
    .end local v15    # "written":Ljava/util/HashSet;
    .restart local v0    # "path":Ljava/lang/String;
    .restart local v6    # "written":Ljava/util/HashSet;
    move-object/from16 v23, v6

    move-object/from16 v0, v19

    const/4 v6, 0x0

    goto :goto_5

    .line 255
    .end local v0    # "path":Ljava/lang/String;
    .end local v6    # "written":Ljava/util/HashSet;
    .end local v13    # "bytes":[B
    .restart local v23    # "written":Ljava/util/HashSet;
    :cond_b
    move-object/from16 v6, v23

    .end local v23    # "written":Ljava/util/HashSet;
    .restart local v6    # "written":Ljava/util/HashSet;
    invoke-virtual/range {v25 .. v25}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v0

    .line 256
    .local v0, "cdSize":I
    move-object/from16 v9, v26

    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .local v9, "offset":Lkotlin/jvm/internal/Ref$LongRef;
    iget-wide v10, v9, Lkotlin/jvm/internal/Ref$LongRef;->element:J

    .line 257
    .local v10, "cdOffset":J
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->flush()V

    .line 258
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    move-object/from16 v12, v25

    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .local v12, "central":Ljava/io/ByteArrayOutputStream;
    invoke-virtual {v12, v8}, Ljava/io/ByteArrayOutputStream;->writeTo(Ljava/io/OutputStream;)V

    .line 259
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    const v13, 0x6054b50

    invoke-static {v8, v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 260
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    const/4 v13, 0x0

    :try_start_a
    invoke-static {v8, v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 261
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    invoke-static {v8, v13}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 262
    :try_start_b
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    move-object/from16 v13, v24

    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .local v13, "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    iget v14, v13, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    invoke-static {v8, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 263
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    iget v14, v13, Lkotlin/jvm/internal/Ref$IntRef;->element:I

    invoke-static {v8, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V

    .line 264
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    invoke-static {v8, v0}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 265
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;

    long-to-int v14, v10

    invoke-static {v8, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putInt(Ljava/io/OutputStream;I)V

    .line 266
    move-object v8, v7

    check-cast v8, Ljava/io/OutputStream;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    const/4 v14, 0x0

    :try_start_c
    invoke-static {v8, v14}, Lcom/softworks/ytlite/ApkRebuilder;->rebuild$putShort(Ljava/io/OutputStream;I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 268
    .end local v0    # "cdSize":I
    .end local v6    # "written":Ljava/util/HashSet;
    .end local v9    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .end local v10    # "cdOffset":J
    .end local v12    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v13    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    :try_start_d
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->flush()V

    .line 269
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 270
    nop

    .line 271
    nop

    .end local v7    # "out":Ljava/io/BufferedOutputStream;
    const/4 v6, 0x1

    goto/16 :goto_9

    .line 268
    .restart local v7    # "out":Ljava/io/BufferedOutputStream;
    :catchall_3
    move-exception v0

    move v14, v13

    goto :goto_7

    :catchall_4
    move-exception v0

    const/4 v14, 0x0

    goto :goto_7

    .line 205
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v23    # "written":Ljava/util/HashSet;
    .restart local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :catchall_5
    move-exception v0

    move v14, v6

    move-object/from16 v8, v21

    move-object/from16 v6, v23

    move-object/from16 v13, v24

    move-object/from16 v12, v25

    move-object/from16 v9, v26

    move-object v10, v0

    .end local v23    # "written":Ljava/util/HashSet;
    .end local v24    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v25    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v26    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v6    # "written":Ljava/util/HashSet;
    .restart local v9    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .restart local v12    # "central":Ljava/io/ByteArrayOutputStream;
    .restart local v13    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    goto :goto_6

    .end local v6    # "written":Ljava/util/HashSet;
    .end local v9    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .end local v13    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .local v10, "addMap":Ljava/util/LinkedHashMap;
    .restart local v11    # "written":Ljava/util/HashSet;
    .local v12, "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .local v14, "central":Ljava/io/ByteArrayOutputStream;
    .local v15, "offset":Lkotlin/jvm/internal/Ref$LongRef;
    :catchall_6
    move-exception v0

    move-object v8, v9

    move-object/from16 v22, v10

    move-object v13, v12

    move-object v12, v14

    move-object v9, v15

    move v14, v6

    move-object v6, v11

    move-object v10, v0

    .end local v7    # "out":Ljava/io/BufferedOutputStream;
    .end local v10    # "addMap":Ljava/util/LinkedHashMap;
    .end local v11    # "written":Ljava/util/HashSet;
    .end local v12    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v14    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v15    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .end local p1    # "src":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replace":Ljava/util/Map;
    .end local p4    # "add":Ljava/util/List;
    .end local p5    # "delete":Ljava/util/Set;
    .end local p6    # "keepCompression":Z
    :goto_6
    :try_start_e
    throw v10
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    .restart local v6    # "written":Ljava/util/HashSet;
    .restart local v7    # "out":Ljava/io/BufferedOutputStream;
    .restart local v9    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .local v12, "central":Ljava/io/ByteArrayOutputStream;
    .restart local v13    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .restart local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local p1    # "src":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replace":Ljava/util/Map;
    .restart local p4    # "add":Ljava/util/List;
    .restart local p5    # "delete":Ljava/util/Set;
    .restart local p6    # "keepCompression":Z
    :catchall_7
    move-exception v0

    move-object v11, v0

    :try_start_f
    invoke-static {v8, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v7    # "out":Ljava/io/BufferedOutputStream;
    .end local p1    # "src":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replace":Ljava/util/Map;
    .end local p4    # "add":Ljava/util/List;
    .end local p5    # "delete":Ljava/util/Set;
    .end local p6    # "keepCompression":Z
    throw v11
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    .line 268
    .end local v6    # "written":Ljava/util/HashSet;
    .end local v9    # "offset":Lkotlin/jvm/internal/Ref$LongRef;
    .end local v12    # "central":Ljava/io/ByteArrayOutputStream;
    .end local v13    # "entryCount":Lkotlin/jvm/internal/Ref$IntRef;
    .end local v22    # "addMap":Ljava/util/LinkedHashMap;
    .restart local v7    # "out":Ljava/io/BufferedOutputStream;
    .restart local p1    # "src":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replace":Ljava/util/Map;
    .restart local p4    # "add":Ljava/util/List;
    .restart local p5    # "delete":Ljava/util/Set;
    .restart local p6    # "keepCompression":Z
    :catchall_8
    move-exception v0

    goto :goto_7

    :catchall_9
    move-exception v0

    move v14, v6

    :goto_7
    :try_start_10
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->flush()V

    .line 269
    invoke-virtual {v7}, Ljava/io/BufferedOutputStream;->close()V

    .end local p1    # "src":Ljava/io/File;
    .end local p2    # "dst":Ljava/io/File;
    .end local p3    # "replace":Ljava/util/Map;
    .end local p4    # "add":Ljava/util/List;
    .end local p5    # "delete":Ljava/util/Set;
    .end local p6    # "keepCompression":Z
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    .line 272
    .end local v7    # "out":Ljava/io/BufferedOutputStream;
    .restart local p1    # "src":Ljava/io/File;
    .restart local p2    # "dst":Ljava/io/File;
    .restart local p3    # "replace":Ljava/util/Map;
    .restart local p4    # "add":Ljava/util/List;
    .restart local p5    # "delete":Ljava/util/Set;
    .restart local p6    # "keepCompression":Z
    :catchall_a
    move-exception v0

    goto :goto_8

    :catchall_b
    move-exception v0

    move v14, v6

    .line 273
    .local v0, "t":Ljava/lang/Throwable;
    :goto_8
    sget-object v6, Lcom/softworks/ytlite/ApkRebuilder;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "APK rebuild failed: "

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 274
    invoke-virtual/range {p2 .. p2}, Ljava/io/File;->delete()Z

    .line 275
    move v6, v14

    .line 49
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_9
    return v6

    nop

    :array_0
    .array-data 1
        -0x3et
        0x56t
        0x7t
    .end array-data

    :array_1
    .array-data 1
        -0x4ft
        0x24t
        0x64t
        -0x5ft
        -0x3at
        -0x40t
        -0x32t
        -0x42t
    .end array-data

    :array_2
    .array-data 1
        -0x4at
        0x3ft
        0xft
    .end array-data

    :array_3
    .array-data 1
        -0x2et
        0x4ct
        0x7bt
        -0x3dt
        -0x5dt
        0x68t
        0x6at
        -0x38t
    .end array-data

    :array_4
    .array-data 1
        -0x3ft
        0x7at
        0x34t
        -0x7t
        -0x26t
        -0x2bt
        -0x34t
    .end array-data

    :array_5
    .array-data 1
        -0x4dt
        0x1ft
        0x44t
        -0x6bt
        -0x45t
        -0x4at
        -0x57t
        -0xct
    .end array-data

    :array_6
    .array-data 1
        -0x2bt
        -0x51t
        -0x3t
    .end array-data

    :array_7
    .array-data 1
        -0x4ct
        -0x35t
        -0x67t
        0x5bt
        0x7t
        0x6ct
        -0x8t
        0x4at
    .end array-data

    :array_8
    .array-data 1
        0x49t
        0x49t
        0x34t
        -0xet
        0x55t
        0x24t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x2dt
        0x2ct
        0x58t
        -0x69t
        0x21t
        0x41t
        0x33t
        -0x54t
    .end array-data
.end method
