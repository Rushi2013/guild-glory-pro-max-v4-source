.class public final Lcom/softworks/ytlite/patcher/ManifestEditor;
.super Ljava/lang/Object;
.source "ManifestEditor.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;,
        Lcom/softworks/ytlite/patcher/ManifestEditor$Node;,
        Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nManifestEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ManifestEditor.kt\ncom/softworks/ytlite/patcher/ManifestEditor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,681:1\n766#2:682\n857#2,2:683\n1603#2,9:685\n1855#2:694\n1856#2:696\n1612#2:697\n766#2:698\n857#2,2:699\n766#2:701\n857#2,2:702\n766#2:704\n857#2,2:705\n1603#2,9:707\n1855#2:716\n1856#2:718\n1612#2:719\n766#2:720\n857#2,2:721\n1603#2,9:723\n1855#2:732\n1856#2:734\n1612#2:735\n766#2:736\n857#2,2:737\n766#2:739\n857#2,2:740\n766#2:742\n857#2,2:743\n1603#2,9:745\n1855#2:754\n1856#2:756\n1612#2:757\n766#2:758\n857#2,2:759\n1603#2,9:761\n1855#2:770\n1856#2:772\n1612#2:773\n1179#2,2:776\n1253#2,4:778\n1864#2,2:784\n1866#2:787\n1855#2,2:788\n1855#2,2:790\n1#3:695\n1#3:717\n1#3:733\n1#3:755\n1#3:771\n1#3:786\n215#4,2:774\n215#4,2:782\n*S KotlinDebug\n*F\n+ 1 ManifestEditor.kt\ncom/softworks/ytlite/patcher/ManifestEditor\n*L\n290#1:682\n290#1:683,2\n291#1:685,9\n291#1:694\n291#1:696\n291#1:697\n342#1:698\n342#1:699,2\n343#1:701\n343#1:702,2\n345#1:704\n345#1:705,2\n346#1:707,9\n346#1:716\n346#1:718\n346#1:719\n347#1:720\n347#1:721,2\n348#1:723,9\n348#1:732\n348#1:734\n348#1:735\n363#1:736\n363#1:737,2\n364#1:739\n364#1:740,2\n366#1:742\n366#1:743,2\n367#1:745,9\n367#1:754\n367#1:756\n367#1:757\n368#1:758\n368#1:759,2\n369#1:761,9\n369#1:770\n369#1:772\n369#1:773\n496#1:776,2\n496#1:778,4\n527#1:784,2\n527#1:787\n486#1:788,2\n571#1:790,2\n291#1:695\n346#1:717\n348#1:733\n367#1:755\n369#1:771\n490#1:774,2\n521#1:782,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u000e\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0008\u0007\n\u0002\u0010\u0011\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010$\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0003:;<B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0016\u0010\u0017\u001a\u00020\u00182\u000c\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\r0\u001aH\u0002J\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001d\u001a\u00020\u0018J\u0010\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J)\u0010 \u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\r2\u0012\u0010!\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\r0\"\"\u00020\rH\u0002\u00a2\u0006\u0002\u0010#J\'\u0010$\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010%\u001a\u00020\u0004H\u0002\u00a2\u0006\u0002\u0010&J\u000e\u0010\'\u001a\u00020(2\u0006\u0010\u001d\u001a\u00020\u0018J\u0018\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0004H\u0002J\u001d\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010+\u001a\u00020,H\u0002\u00a2\u0006\u0002\u0010/J\u0010\u00100\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00101\u001a\u00020\u00042\u0006\u0010+\u001a\u00020,H\u0002J\u0010\u00102\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\rH\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\'\u00104\u001a\u0004\u0018\u00010\r2\u000e\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\"2\u0006\u0010%\u001a\u00020\u0004H\u0002\u00a2\u0006\u0002\u0010&J:\u00105\u001a\u00020\u00182\u0006\u00106\u001a\u00020\u00142\u0014\u0008\u0002\u00107\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r082\u0014\u0008\u0002\u00109\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000408R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\rX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006="
    }
    d2 = {
        "Lcom/softworks/ytlite/patcher/ManifestEditor;",
        "",
        "()V",
        "RES_STRING_POOL_TYPE",
        "",
        "RES_XML_CDATA_TYPE",
        "RES_XML_END_ELEMENT_TYPE",
        "RES_XML_END_NAMESPACE_TYPE",
        "RES_XML_RESOURCE_MAP_TYPE",
        "RES_XML_START_ELEMENT_TYPE",
        "RES_XML_START_NAMESPACE_TYPE",
        "RES_XML_TYPE",
        "TAG",
        "",
        "TYPE_FIRST_INT",
        "TYPE_INT_BOOLEAN",
        "TYPE_INT_HEX",
        "TYPE_REFERENCE",
        "TYPE_STRING",
        "actionNode",
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
        "androidNs",
        "name",
        "buildStringPool",
        "",
        "strings",
        "",
        "categoryNode",
        "edit",
        "data",
        "intLE",
        "v",
        "intentFilter",
        "actions",
        "",
        "(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
        "nsStr",
        "idx",
        "([Ljava/lang/String;I)Ljava/lang/String;",
        "parse",
        "Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;",
        "parseResourceMap",
        "",
        "buf",
        "Ljava/nio/ByteBuffer;",
        "fileSize",
        "parseStringPool",
        "(Ljava/nio/ByteBuffer;)[Ljava/lang/String;",
        "readU16Len",
        "readU8Len",
        "resourceId",
        "shortLE",
        "str",
        "write",
        "root",
        "namespaces",
        "",
        "originalIds",
        "Attr",
        "Node",
        "Parsed",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

.field private static final RES_STRING_POOL_TYPE:I = 0x1

.field private static final RES_XML_CDATA_TYPE:I = 0x104

.field private static final RES_XML_END_ELEMENT_TYPE:I = 0x103

.field private static final RES_XML_END_NAMESPACE_TYPE:I = 0x101

.field private static final RES_XML_RESOURCE_MAP_TYPE:I = 0x180

.field private static final RES_XML_START_ELEMENT_TYPE:I = 0x102

.field private static final RES_XML_START_NAMESPACE_TYPE:I = 0x100

.field private static final RES_XML_TYPE:I = 0x3

.field private static final TAG:Ljava/lang/String;

.field private static final TYPE_FIRST_INT:I = 0x10

.field private static final TYPE_INT_BOOLEAN:I = 0x12

.field private static final TYPE_INT_HEX:I = 0x11

.field private static final TYPE_REFERENCE:I = 0x1

.field private static final TYPE_STRING:I = 0x3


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

    sput-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    return-void

    :array_0
    .array-data 1
        -0x6t
        0x25t
        0x7t
        0x56t
        -0x43t
        -0x13t
        0x18t
        0x33t
        -0x2ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5dt
        0x51t
        0x57t
        0x37t
        -0x37t
        -0x72t
        0x70t
        0x56t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final actionNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 10
    .param p1, "androidNs"    # Ljava/lang/String;
    .param p2, "name"    # Ljava/lang/String;

    .line 464
    new-instance v7, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    const/4 v1, 0x0

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v8, 0x8

    new-array v2, v8, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 465
    .local v0, "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v1

    new-instance v9, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    const/4 v2, 0x4

    new-array v3, v2, [B

    fill-array-data v3, :array_2

    new-array v4, v8, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v8, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v5

    const/4 v6, 0x3

    move-object v2, v9

    move-object v3, p1

    move-object v7, p2

    invoke-direct/range {v2 .. v7}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 466
    return-object v0

    nop

    :array_0
    .array-data 1
        0x3at
        0x28t
        -0x7at
        -0x5dt
        0x1at
        -0xbt
    .end array-data

    nop

    :array_1
    .array-data 1
        0x5bt
        0x4bt
        -0xet
        -0x36t
        0x75t
        -0x65t
        -0x1bt
        0x6et
    .end array-data

    :array_2
    .array-data 1
        0xft
        -0x30t
        0x2ft
        -0x35t
    .end array-data

    :array_3
    .array-data 1
        0x61t
        -0x4ft
        0x42t
        -0x52t
        -0x8t
        -0x1at
        0x49t
        0x32t
    .end array-data

    :array_4
    .array-data 1
        -0x2et
        -0x21t
        0x39t
        0x6at
    .end array-data

    :array_5
    .array-data 1
        -0x44t
        -0x42t
        0x54t
        0xft
        -0x8t
        -0x23t
        0x1at
        0x3at
    .end array-data
.end method

.method private final buildStringPool(Ljava/util/List;)[B
    .locals 16
    .param p1, "strings"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)[B"
        }
    .end annotation

    .line 616
    sget-object v0, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 617
    .local v0, "utf8":Ljava/nio/charset/Charset;
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 618
    .local v1, "data":Ljava/io/ByteArrayOutputStream;
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v2

    new-array v2, v2, [I

    .line 619
    .local v2, "offsets":[I
    const/4 v3, 0x0

    .line 620
    .local v3, "offset":I
    const/4 v4, 0x0

    .local v4, "i":I
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v5

    :goto_0
    const/16 v6, 0x8

    const/4 v7, 0x0

    if-ge v4, v5, :cond_4

    .line 621
    aput v3, v2, v4

    .line 622
    move-object/from16 v8, p1

    invoke-interface {v8, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 623
    .local v9, "s":Ljava/lang/String;
    invoke-virtual {v9, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v10

    const/16 v11, 0xd

    new-array v11, v11, [B

    fill-array-data v11, :array_0

    new-array v6, v6, [B

    fill-array-data v6, :array_1

    invoke-static {v11, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v10, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v6, v10

    .line 624
    .local v6, "bytes":[B
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    .line 625
    .local v10, "charLen":I
    array-length v11, v6

    .line 627
    .local v11, "byteLen":I
    const/16 v12, 0x7f

    if-le v10, v12, :cond_0

    .line 628
    ushr-int/lit8 v13, v10, 0x8

    or-int/lit16 v13, v13, 0x80

    and-int/lit16 v13, v13, 0xff

    invoke-virtual {v1, v13}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 629
    and-int/lit16 v13, v10, 0xff

    invoke-virtual {v1, v13}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_1

    .line 631
    :cond_0
    invoke-virtual {v1, v10}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 633
    :goto_1
    if-le v11, v12, :cond_1

    .line 634
    ushr-int/lit8 v13, v11, 0x8

    or-int/lit16 v13, v13, 0x80

    and-int/lit16 v13, v13, 0xff

    invoke-virtual {v1, v13}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 635
    and-int/lit16 v13, v11, 0xff

    invoke-virtual {v1, v13}, Ljava/io/ByteArrayOutputStream;->write(I)V

    goto :goto_2

    .line 637
    :cond_1
    invoke-virtual {v1, v11}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 639
    :goto_2
    invoke-virtual {v1, v6}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 640
    invoke-virtual {v1, v7}, Ljava/io/ByteArrayOutputStream;->write(I)V

    .line 641
    add-int/lit8 v13, v11, 0x3

    const/4 v14, 0x1

    if-le v10, v12, :cond_2

    move v15, v14

    goto :goto_3

    :cond_2
    move v15, v7

    :goto_3
    add-int/2addr v13, v15

    if-le v11, v12, :cond_3

    move v7, v14

    :cond_3
    add-int/2addr v13, v7

    add-int/2addr v3, v13

    .line 620
    .end local v6    # "bytes":[B
    .end local v9    # "s":Ljava/lang/String;
    .end local v10    # "charLen":I
    .end local v11    # "byteLen":I
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    move-object/from16 v8, p1

    .line 643
    .end local v4    # "i":I
    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v4

    .line 644
    .local v4, "payload":[B
    array-length v5, v4

    rem-int/lit8 v5, v5, 0x4

    rsub-int/lit8 v5, v5, 0x4

    rem-int/lit8 v5, v5, 0x4

    .line 645
    .local v5, "padding":I
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v9

    mul-int/lit8 v9, v9, 0x4

    add-int/lit8 v9, v9, 0x1c

    array-length v10, v4

    add-int/2addr v9, v10

    add-int/2addr v9, v5

    .line 646
    .local v9, "chunkSize":I
    invoke-static {v9}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v10

    sget-object v11, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v10

    .line 647
    .local v10, "out":Ljava/nio/ByteBuffer;
    const v11, 0x1c0001

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 648
    invoke-virtual {v10, v9}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 649
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 650
    invoke-virtual {v10, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 651
    const/16 v11, 0x100

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 652
    invoke-interface/range {p1 .. p1}, Ljava/util/List;->size()I

    move-result v11

    mul-int/lit8 v11, v11, 0x4

    add-int/lit8 v11, v11, 0x1c

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 653
    invoke-virtual {v10, v7}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 654
    array-length v11, v2

    move v12, v7

    :goto_4
    if-ge v12, v11, :cond_5

    aget v13, v2, v12

    .local v13, "o":I
    invoke-virtual {v10, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .end local v13    # "o":I
    add-int/lit8 v12, v12, 0x1

    goto :goto_4

    .line 655
    :cond_5
    invoke-virtual {v10, v4}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 656
    move v11, v7

    :goto_5
    if-ge v11, v5, :cond_6

    move v12, v11

    .line 786
    .local v12, "it":I
    const/4 v13, 0x0

    .line 656
    .local v13, "$i$a$-repeat-ManifestEditor$buildStringPool$1":I
    invoke-virtual {v10, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    .end local v12    # "it":I
    .end local v13    # "$i$a$-repeat-ManifestEditor$buildStringPool$1":I
    add-int/lit8 v11, v11, 0x1

    goto :goto_5

    .line 657
    :cond_6
    invoke-virtual {v10}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v7

    const/16 v11, 0xa

    new-array v11, v11, [B

    fill-array-data v11, :array_2

    new-array v6, v6, [B

    fill-array-data v6, :array_3

    invoke-static {v11, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v7

    :array_0
    .array-data 1
        -0x5ft
        -0x2bt
        -0x3t
        -0x6ct
        0x17t
        -0x5et
        0x47t
        -0x67t
        -0x12t
        -0x62t
        -0x59t
        -0x8t
        0x47t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3at
        -0x50t
        -0x77t
        -0x2at
        0x6et
        -0x2at
        0x22t
        -0x16t
    .end array-data

    :array_2
    .array-data 1
        -0x4t
        -0x53t
        0x76t
        -0x72t
        0xdt
        -0x5dt
        0x15t
        -0x5et
        -0x4dt
        -0xat
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x63t
        -0x21t
        0x4t
        -0x11t
        0x74t
        -0x75t
        0x3bt
        -0x74t
    .end array-data
.end method

.method private final categoryNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 10
    .param p1, "androidNs"    # Ljava/lang/String;
    .param p2, "name"    # Ljava/lang/String;

    .line 470
    new-instance v7, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    const/4 v1, 0x0

    const/16 v8, 0x8

    new-array v0, v8, [B

    fill-array-data v0, :array_0

    new-array v2, v8, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 471
    .local v0, "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v1

    new-instance v9, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    const/4 v2, 0x4

    new-array v3, v2, [B

    fill-array-data v3, :array_2

    new-array v4, v8, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v8, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v5

    const/4 v6, 0x3

    move-object v2, v9

    move-object v3, p1

    move-object v7, p2

    invoke-direct/range {v2 .. v7}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v1, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 472
    return-object v0

    :array_0
    .array-data 1
        0x17t
        0x4dt
        -0x7t
        -0x58t
        -0x30t
        0x11t
        0x2et
        -0x6et
    .end array-data

    :array_1
    .array-data 1
        0x74t
        0x2ct
        -0x73t
        -0x33t
        -0x49t
        0x7et
        0x5ct
        -0x15t
    .end array-data

    :array_2
    .array-data 1
        0x1dt
        0x0t
        -0x57t
        -0x62t
    .end array-data

    :array_3
    .array-data 1
        0x73t
        0x61t
        -0x3ct
        -0x5t
        -0x58t
        0x46t
        -0x68t
        0x6dt
    .end array-data

    :array_4
    .array-data 1
        -0x72t
        -0x56t
        0x2dt
        -0x18t
    .end array-data

    :array_5
    .array-data 1
        -0x20t
        -0x35t
        0x40t
        -0x73t
        0x6ft
        0x6t
        -0x1ct
        0x63t
    .end array-data
.end method

.method private final intLE(I)[B
    .locals 3
    .param p1, "v"    # I

    .line 675
    const/4 v0, 0x4

    new-array v0, v0, [B

    and-int/lit16 v1, p1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    ushr-int/lit8 v1, p1, 0x8

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x1

    aput-byte v1, v0, v2

    .line 676
    ushr-int/lit8 v1, p1, 0x10

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x2

    aput-byte v1, v0, v2

    .line 675
    nop

    .line 676
    ushr-int/lit8 v1, p1, 0x18

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x3

    aput-byte v1, v0, v2

    .line 675
    nop

    .line 676
    return-object v0
.end method

.method private final varargs intentFilter(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .locals 8
    .param p1, "androidNs"    # Ljava/lang/String;
    .param p2, "actions"    # [Ljava/lang/String;

    .line 458
    new-instance v7, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    const/4 v1, 0x0

    const/16 v0, 0xd

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 459
    .local v0, "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    array-length v1, p2

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, p2, v2

    .local v3, "a":Ljava/lang/String;
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v4

    invoke-direct {p0, p1, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->actionNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .end local v3    # "a":Ljava/lang/String;
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 460
    :cond_0
    return-object v0

    nop

    :array_0
    .array-data 1
        -0x24t
        0x7t
        0x55t
        0x24t
        0x55t
        0x3t
        -0x69t
        0x5t
        -0x24t
        0x5t
        0x55t
        0x24t
        0x49t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x4bt
        0x69t
        0x21t
        0x41t
        0x3bt
        0x77t
        -0x46t
        0x63t
    .end array-data
.end method

.method private final nsStr([Ljava/lang/String;I)Ljava/lang/String;
    .locals 1
    .param p1, "strings"    # [Ljava/lang/String;
    .param p2, "idx"    # I

    .line 257
    if-ltz p2, :cond_0

    array-length v0, p1

    if-ge p2, v0, :cond_0

    aget-object v0, p1, p2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method private final parseResourceMap(Ljava/nio/ByteBuffer;I)[I
    .locals 7
    .param p1, "buf"    # Ljava/nio/ByteBuffer;
    .param p2, "fileSize"    # I

    .line 238
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->position()I

    move-result v0

    const/4 v1, 0x0

    if-lt v0, p2, :cond_0

    new-array v0, v1, [I

    return-object v0

    .line 239
    :cond_0
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v0

    .line 240
    .local v0, "first":I
    const v2, 0xffff

    and-int/2addr v2, v0

    .line 241
    .local v2, "chunkType":I
    const/16 v3, 0x180

    if-eq v2, v3, :cond_1

    .line 242
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->position()I

    move-result v3

    add-int/lit8 v3, v3, -0x4

    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 243
    new-array v1, v1, [I

    return-object v1

    .line 245
    :cond_1
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v1

    .line 246
    .local v1, "chunkSize":I
    div-int/lit8 v3, v1, 0x4

    add-int/lit8 v3, v3, -0x2

    .line 247
    .local v3, "count":I
    new-array v4, v3, [I

    .line 248
    .local v4, "ids":[I
    const/4 v5, 0x0

    .local v5, "i":I
    :goto_0
    if-ge v5, v3, :cond_2

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v6

    aput v6, v4, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    .line 250
    .end local v5    # "i":I
    :cond_2
    return-object v4
.end method

.method private final parseStringPool(Ljava/nio/ByteBuffer;)[Ljava/lang/String;
    .locals 18
    .param p1, "buf"    # Ljava/nio/ByteBuffer;

    .line 186
    move-object/from16 v0, p1

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->position()I

    move-result v1

    .line 187
    .local v1, "start":I
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v2

    ushr-int/lit8 v2, v2, 0x10

    const v3, 0xffff

    and-int/2addr v2, v3

    .line 188
    .local v2, "headerSize":I
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    .line 189
    .local v3, "chunkSize":I
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 190
    .local v4, "stringCount":I
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 191
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v5

    .line 192
    .local v5, "flags":I
    and-int/lit16 v6, v5, 0x100

    const/4 v7, 0x0

    if-eqz v6, :cond_0

    const/4 v6, 0x1

    goto :goto_0

    :cond_0
    move v6, v7

    .line 193
    .local v6, "utf8":Z
    :goto_0
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v8

    .line 194
    .local v8, "dataOff":I
    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 195
    new-array v9, v4, [I

    :goto_1
    if-ge v7, v4, :cond_1

    invoke-virtual/range {p1 .. p1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v10

    aput v10, v9, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_1
    move-object v7, v9

    .line 196
    .local v7, "offsets":[I
    add-int v9, v1, v8

    .line 197
    .local v9, "base":I
    new-array v10, v4, [Ljava/lang/String;

    .line 198
    .local v10, "arr":[Ljava/lang/String;
    const/4 v11, 0x0

    .local v11, "i":I
    array-length v12, v7

    :goto_2
    if-ge v11, v12, :cond_3

    .line 199
    aget v13, v7, v11

    add-int/2addr v13, v9

    invoke-virtual {v0, v13}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 200
    if-eqz v6, :cond_2

    .line 203
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->readU8Len(Ljava/nio/ByteBuffer;)I

    move-result v13

    .line 204
    .local v13, "charLen":I
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->readU8Len(Ljava/nio/ByteBuffer;)I

    move-result v14

    .line 205
    .local v14, "byteLen":I
    new-array v15, v14, [B

    .line 206
    .local v15, "bytes":[B
    invoke-virtual {v0, v15}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 207
    move/from16 v16, v2

    .end local v2    # "headerSize":I
    .local v16, "headerSize":I
    new-instance v2, Ljava/lang/String;

    move/from16 v17, v4

    .end local v4    # "stringCount":I
    .local v17, "stringCount":I
    sget-object v4, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v2, v15, v4}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    aput-object v2, v10, v11

    .end local v13    # "charLen":I
    .end local v14    # "byteLen":I
    .end local v15    # "bytes":[B
    goto :goto_3

    .line 209
    .end local v16    # "headerSize":I
    .end local v17    # "stringCount":I
    .restart local v2    # "headerSize":I
    .restart local v4    # "stringCount":I
    :cond_2
    move/from16 v16, v2

    move/from16 v17, v4

    .end local v2    # "headerSize":I
    .end local v4    # "stringCount":I
    .restart local v16    # "headerSize":I
    .restart local v17    # "stringCount":I
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->readU16Len(Ljava/nio/ByteBuffer;)I

    move-result v2

    .line 210
    .local v2, "len":I
    mul-int/lit8 v4, v2, 0x2

    new-array v4, v4, [B

    .line 211
    .local v4, "bytes":[B
    invoke-virtual {v0, v4}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 212
    new-instance v13, Ljava/lang/String;

    sget-object v14, Lkotlin/text/Charsets;->UTF_16LE:Ljava/nio/charset/Charset;

    invoke-direct {v13, v4, v14}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    aput-object v13, v10, v11

    .line 198
    .end local v2    # "len":I
    .end local v4    # "bytes":[B
    :goto_3
    add-int/lit8 v11, v11, 0x1

    move/from16 v2, v16

    move/from16 v4, v17

    goto :goto_2

    .end local v16    # "headerSize":I
    .end local v17    # "stringCount":I
    .local v2, "headerSize":I
    .local v4, "stringCount":I
    :cond_3
    move/from16 v16, v2

    .line 215
    .end local v2    # "headerSize":I
    .end local v11    # "i":I
    .restart local v16    # "headerSize":I
    add-int v2, v1, v3

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 216
    return-object v10
.end method

.method private final readU16Len(Ljava/nio/ByteBuffer;)I
    .locals 4
    .param p1, "buf"    # Ljava/nio/ByteBuffer;

    .line 228
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v0

    const v1, 0xffff

    and-int/2addr v0, v1

    .line 229
    .local v0, "lo":I
    const v2, 0x8000

    and-int/2addr v2, v0

    if-eqz v2, :cond_0

    .line 231
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v2

    and-int/2addr v1, v2

    .line 232
    .local v1, "hi":I
    and-int/lit16 v2, v0, 0x7fff

    shl-int/lit8 v3, v1, 0xf

    or-int/2addr v2, v3

    return v2

    .line 234
    .end local v1    # "hi":I
    :cond_0
    return v0
.end method

.method private final readU8Len(Ljava/nio/ByteBuffer;)I
    .locals 3
    .param p1, "buf"    # Ljava/nio/ByteBuffer;

    .line 220
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v0

    and-int/lit16 v0, v0, 0xff

    .line 221
    .local v0, "len":I
    and-int/lit16 v1, v0, 0x80

    if-eqz v1, :cond_0

    .line 222
    and-int/lit8 v1, v0, 0x7f

    shl-int/lit8 v1, v1, 0x8

    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->get()B

    move-result v2

    and-int/lit16 v2, v2, 0xff

    or-int v0, v1, v2

    .line 224
    :cond_0
    return v0
.end method

.method private final resourceId(Ljava/lang/String;)I
    .locals 2
    .param p1, "name"    # Ljava/lang/String;

    .line 661
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x8

    sparse-switch v0, :sswitch_data_0

    :goto_0
    goto/16 :goto_1

    :sswitch_0
    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 668
    :cond_0
    const v0, 0x101001d

    goto/16 :goto_2

    .line 661
    :sswitch_1
    const/16 v0, 0x15

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 666
    :cond_1
    const v0, 0x1010599

    goto/16 :goto_2

    .line 661
    :sswitch_2
    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    .line 669
    :cond_2
    const v0, 0x1010024

    goto :goto_2

    .line 661
    :sswitch_3
    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    .line 662
    :cond_3
    const v0, 0x1010003

    goto :goto_2

    .line 661
    :sswitch_4
    new-array v0, v1, [B

    fill-array-data v0, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto/16 :goto_0

    .line 663
    :cond_4
    const v0, 0x1010010

    goto :goto_2

    .line 661
    :sswitch_5
    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    goto/16 :goto_0

    .line 667
    :cond_5
    const v0, 0x101036a

    goto :goto_2

    .line 670
    :goto_1
    const/4 v0, -0x1

    .line 661
    :goto_2
    return v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x7e012e73 -> :sswitch_5
        -0x72ccfcad -> :sswitch_4
        0x337a8b -> :sswitch_3
        0x6ac9171 -> :sswitch_2
        0x1d834e4c -> :sswitch_1
        0x208ebff6 -> :sswitch_0
    .end sparse-switch

    :array_0
    .array-data 1
        -0x14t
        -0x76t
        0x4at
        -0x50t
        0x18t
        -0x61t
        0x16t
        -0x3dt
        -0x1ct
        -0x72t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x80t
        -0x15t
        0x3ft
        -0x22t
        0x7bt
        -0x9t
        0x5bt
        -0x54t
    .end array-data

    :array_2
    .array-data 1
        -0x37t
        -0x34t
        0x37t
        -0x50t
        0x4at
        0x3t
        0x34t
        0x44t
        -0x3ft
        -0x39t
        0x16t
        -0x50t
        0x5ft
        0x7t
        0x32t
        0x52t
        -0x36t
        -0x9t
        0x3ct
        -0x5bt
        0x48t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x51t
        -0x5dt
        0x45t
        -0x2bt
        0x2dt
        0x71t
        0x5bt
        0x31t
    .end array-data

    :array_4
    .array-data 1
        0x28t
        0x63t
        -0x5at
        0x2ft
        0x16t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x5et
        0x2t
        -0x36t
        0x5at
        0x73t
        0x8t
        0x62t
        -0x7t
    .end array-data

    :array_6
    .array-data 1
        -0x50t
        0x2t
        -0x79t
        0x36t
    .end array-data

    :array_7
    .array-data 1
        -0x22t
        0x63t
        -0x16t
        0x53t
        0x65t
        -0xet
        -0xbt
        0x52t
    .end array-data

    :array_8
    .array-data 1
        -0x3et
        0x79t
        -0x48t
        0x4ct
        -0x73t
        -0x12t
        -0x72t
        0x4dt
    .end array-data

    :array_9
    .array-data 1
        -0x59t
        0x1t
        -0x38t
        0x23t
        -0x1t
        -0x66t
        -0x15t
        0x29t
    .end array-data

    :array_a
    .array-data 1
        0x77t
        -0x2at
        -0x20t
        0xdt
        0x6bt
        0x12t
        0x59t
        0x5at
        0x50t
        -0x3dt
        -0x4t
        0x16t
    .end array-data

    :array_b
    .array-data 1
        0x4t
        -0x5et
        -0x71t
        0x7dt
        0x3ct
        0x7bt
        0x2dt
        0x32t
    .end array-data
.end method

.method private final shortLE(I)[B
    .locals 3
    .param p1, "v"    # I

    .line 679
    const/4 v0, 0x2

    new-array v0, v0, [B

    and-int/lit16 v1, p1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    ushr-int/lit8 v1, p1, 0x8

    and-int/lit16 v1, v1, 0xff

    int-to-byte v1, v1

    const/4 v2, 0x1

    aput-byte v1, v0, v2

    return-object v0
.end method

.method private final str([Ljava/lang/String;I)Ljava/lang/String;
    .locals 1
    .param p1, "strings"    # [Ljava/lang/String;
    .param p2, "idx"    # I

    .line 254
    if-ltz p2, :cond_0

    array-length v0, p1

    if-ge p2, v0, :cond_0

    aget-object v0, p1, p2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method

.method public static synthetic write$default(Lcom/softworks/ytlite/patcher/ManifestEditor;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/util/Map;Ljava/util/Map;ILjava/lang/Object;)[B
    .locals 0

    .line 475
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object p2

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    invoke-static {}, Lkotlin/collections/MapsKt;->emptyMap()Ljava/util/Map;

    move-result-object p3

    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/util/Map;Ljava/util/Map;)[B

    move-result-object p0

    return-object p0
.end method

.method private static final write$walk(Ljava/util/LinkedHashSet;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V
    .locals 6
    .param p0, "stringPool"    # Ljava/util/LinkedHashSet;
    .param p1, "n"    # Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedHashSet<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            ")V"
        }
    .end annotation

    .line 479
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 480
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getNs()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 786
    .local v0, "it":Ljava/lang/String;
    const/4 v1, 0x0

    .line 480
    .local v1, "$i$a$-let-ManifestEditor$write$walk$1":I
    invoke-virtual {p0, v0}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 481
    .end local v0    # "it":Ljava/lang/String;
    .end local v1    # "$i$a$-let-ManifestEditor$write$walk$1":I
    :cond_0
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    .line 482
    .local v1, "a":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    invoke-virtual {v1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getName()Ljava/lang/String;

    move-result-object v2

    .line 786
    .local v2, "it":Ljava/lang/String;
    const/4 v3, 0x0

    .line 482
    .local v3, "$i$a$-let-ManifestEditor$write$walk$2":I
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 483
    .end local v2    # "it":Ljava/lang/String;
    .end local v3    # "$i$a$-let-ManifestEditor$write$walk$2":I
    invoke-virtual {v1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getNs()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    .line 786
    .restart local v2    # "it":Ljava/lang/String;
    const/4 v3, 0x0

    .line 483
    .local v3, "$i$a$-let-ManifestEditor$write$walk$3":I
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 484
    .end local v2    # "it":Ljava/lang/String;
    .end local v3    # "$i$a$-let-ManifestEditor$write$walk$3":I
    :cond_1
    invoke-virtual {v1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/lang/String;

    if-eqz v3, :cond_2

    check-cast v2, Ljava/lang/String;

    goto :goto_1

    :cond_2
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_3

    .line 786
    .restart local v2    # "it":Ljava/lang/String;
    const/4 v3, 0x0

    .line 484
    .local v3, "$i$a$-let-ManifestEditor$write$walk$4":I
    invoke-virtual {p0, v2}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .end local v2    # "it":Ljava/lang/String;
    .end local v3    # "$i$a$-let-ManifestEditor$write$walk$4":I
    goto :goto_0

    .end local v1    # "a":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :cond_3
    goto :goto_0

    .line 486
    :cond_4
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 788
    .local v1, "$i$f$forEach":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .local v3, "element$iv":Ljava/lang/Object;
    move-object v4, v3

    check-cast v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v4, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/4 v5, 0x0

    .line 486
    .local v5, "$i$a$-forEach-ManifestEditor$write$walk$5":I
    invoke-static {p0, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write$walk(Ljava/util/LinkedHashSet;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V

    .line 788
    .end local v4    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v5    # "$i$a$-forEach-ManifestEditor$write$walk$5":I
    nop

    .end local v3    # "element$iv":Ljava/lang/Object;
    goto :goto_2

    .line 789
    :cond_5
    nop

    .line 487
    .end local v0    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$forEach":I
    return-void
.end method

.method private static final write$writeNode(Ljava/util/Map;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/io/ByteArrayOutputStream;)V
    .locals 11
    .param p0, "strIdx"    # Ljava/util/Map;
    .param p1, "n"    # Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .param p2, "out"    # Ljava/io/ByteArrayOutputStream;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            "Ljava/io/ByteArrayOutputStream;",
            ")V"
        }
    .end annotation

    .line 547
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    const v1, 0x100102

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 548
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    mul-int/lit8 v1, v1, 0x14

    add-int/lit8 v1, v1, 0x24

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 549
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 550
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    const/4 v2, -0x1

    invoke-direct {v0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 551
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getNs()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    .line 786
    nop

    .local v3, "it":Ljava/lang/String;
    const/4 v4, 0x0

    .line 551
    .local v4, "$i$a$-let-ManifestEditor$write$writeNode$1":I
    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .end local v3    # "it":Ljava/lang/String;
    .end local v4    # "$i$a$-let-ManifestEditor$write$writeNode$1":I
    if-eqz v5, :cond_0

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_0

    :cond_0
    move v3, v2

    :goto_0
    invoke-direct {v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 552
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {p0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    invoke-direct {v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 553
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    const v3, 0x140014

    invoke-direct {v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 554
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    invoke-direct {v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->shortLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 555
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->shortLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 556
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->shortLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 557
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->shortLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 558
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/16 v5, 0x18

    if-eqz v3, :cond_9

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    .line 559
    .local v3, "a":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    sget-object v6, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getNs()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_2

    .line 786
    nop

    .local v7, "it":Ljava/lang/String;
    const/4 v8, 0x0

    .line 559
    .local v8, "$i$a$-let-ManifestEditor$write$writeNode$2":I
    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    .end local v7    # "it":Ljava/lang/String;
    .end local v8    # "$i$a$-let-ManifestEditor$write$writeNode$2":I
    if-eqz v9, :cond_2

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_3

    :cond_2
    move v7, v2

    :goto_3
    invoke-direct {v6, v7}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 560
    sget-object v6, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    if-eqz v7, :cond_3

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_4

    :cond_3
    move v7, v4

    :goto_4
    invoke-direct {v6, v7}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v6

    invoke-virtual {p2, v6}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 562
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getType()I

    move-result v6

    const/4 v7, 0x3

    const/16 v8, 0x32

    const/16 v9, 0x8

    if-ne v6, v7, :cond_4

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v6

    new-array v7, v8, [B

    fill-array-data v7, :array_0

    new-array v10, v9, [B

    fill-array-data v10, :array_1

    invoke-static {v7, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/String;

    invoke-interface {p0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    goto :goto_5

    :cond_4
    move v6, v2

    .line 563
    .local v6, "rawIdx":I
    :goto_5
    sget-object v7, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v7, v6}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v7

    invoke-virtual {p2, v7}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 564
    sget-object v7, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getType()I

    move-result v10

    shl-int/lit8 v5, v10, 0x18

    or-int/2addr v5, v9

    invoke-direct {v7, v5}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 565
    sget-object v5, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getType()I

    move-result v7

    sparse-switch v7, :sswitch_data_0

    .line 568
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v7

    instance-of v8, v7, Ljava/lang/Integer;

    if-eqz v8, :cond_7

    check-cast v7, Ljava/lang/Integer;

    goto :goto_6

    .line 567
    :sswitch_0
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_5

    move v7, v2

    goto :goto_7

    :cond_5
    move v7, v4

    goto :goto_7

    .line 566
    :sswitch_1
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v7

    new-array v8, v8, [B

    fill-array-data v8, :array_2

    new-array v9, v9, [B

    fill-array-data v9, :array_3

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/String;

    invoke-interface {p0, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    if-eqz v7, :cond_6

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_7

    :cond_6
    move v7, v4

    goto :goto_7

    .line 568
    :cond_7
    const/4 v7, 0x0

    :goto_6
    if-eqz v7, :cond_8

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_7

    :cond_8
    move v7, v4

    .line 565
    :goto_7
    invoke-direct {v5, v7}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v5

    invoke-virtual {p2, v5}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .end local v3    # "a":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .end local v6    # "rawIdx":I
    goto/16 :goto_2

    .line 571
    :cond_9
    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$forEach$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 790
    .local v3, "$i$f$forEach":I
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_8
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    .local v7, "element$iv":Ljava/lang/Object;
    move-object v8, v7

    check-cast v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v8, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/4 v9, 0x0

    .line 571
    .local v9, "$i$a$-forEach-ManifestEditor$write$writeNode$3":I
    invoke-static {p0, v8, p2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write$writeNode(Ljava/util/Map;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/io/ByteArrayOutputStream;)V

    .line 790
    .end local v8    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v9    # "$i$a$-forEach-ManifestEditor$write$writeNode$3":I
    nop

    .end local v7    # "element$iv":Ljava/lang/Object;
    goto :goto_8

    .line 791
    :cond_a
    nop

    .line 573
    .end local v0    # "$this$forEach$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$forEach":I
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    const v3, 0x100103

    invoke-direct {v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 574
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v5}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 575
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 576
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-direct {v0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 577
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getNs()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_b

    .line 786
    nop

    .local v1, "it":Ljava/lang/String;
    const/4 v3, 0x0

    .line 577
    .local v3, "$i$a$-let-ManifestEditor$write$writeNode$4":I
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    .end local v1    # "it":Ljava/lang/String;
    .end local v3    # "$i$a$-let-ManifestEditor$write$writeNode$4":I
    if-eqz v5, :cond_b

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v2

    :cond_b
    invoke-direct {v0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 578
    sget-object v0, Lcom/softworks/ytlite/patcher/ManifestEditor;->INSTANCE:Lcom/softworks/ytlite/patcher/ManifestEditor;

    invoke-virtual {p1}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :cond_c
    invoke-direct {v0, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intLE(I)[B

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/io/ByteArrayOutputStream;->write([B)V

    .line 579
    return-void

    :sswitch_data_0
    .sparse-switch
        0x3 -> :sswitch_1
        0x12 -> :sswitch_0
    .end sparse-switch

    :array_0
    .array-data 1
        -0x61t
        0x49t
        0x25t
        0x5ft
        0x3at
        -0xct
        0x1dt
        -0x1at
        -0x61t
        0x53t
        0x3dt
        0x13t
        0x78t
        -0xet
        0x5ct
        -0x15t
        -0x70t
        0x4ft
        0x3dt
        0x13t
        0x6et
        -0x8t
        0x5ct
        -0x1at
        -0x62t
        0x52t
        0x64t
        0x5dt
        0x6ft
        -0x5t
        0x10t
        -0x58t
        -0x7bt
        0x45t
        0x39t
        0x56t
        0x3at
        -0x4t
        0x13t
        -0x4t
        -0x63t
        0x55t
        0x27t
        0x1dt
        0x49t
        -0x1dt
        0xet
        -0x1ft
        -0x61t
        0x5bt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0xft
        0x3ct
        0x49t
        0x33t
        0x1at
        -0x69t
        0x7ct
        -0x78t
    .end array-data

    :array_2
    .array-data 1
        0x1ct
        0x3ft
        0x4et
        0x5bt
        0x78t
        -0x4dt
        -0x43t
        -0x1bt
        0x1ct
        0x25t
        0x56t
        0x17t
        0x3at
        -0x4bt
        -0x4t
        -0x18t
        0x13t
        0x39t
        0x56t
        0x17t
        0x2ct
        -0x41t
        -0x4t
        -0x1bt
        0x1dt
        0x24t
        0xft
        0x59t
        0x2dt
        -0x44t
        -0x50t
        -0x55t
        0x6t
        0x33t
        0x52t
        0x52t
        0x78t
        -0x45t
        -0x4dt
        -0x1t
        0x1et
        0x23t
        0x4ct
        0x19t
        0xbt
        -0x5ct
        -0x52t
        -0x1et
        0x1ct
        0x2dt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x72t
        0x4at
        0x22t
        0x37t
        0x58t
        -0x30t
        -0x24t
        -0x75t
    .end array-data
.end method


# virtual methods
.method public final edit([B)[B
    .locals 47
    .param p1, "data"    # [B

    move-object/from16 v1, p0

    const/4 v2, 0x4

    new-array v3, v2, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_1

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v5, p1

    invoke-static {v5, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 266
    nop

    .line 267
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->parse([B)Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;

    move-result-object v6

    .line 268
    .local v6, "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getRoot()Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    const/16 v8, 0xa

    if-eqz v7, :cond_3d

    .line 271
    .local v7, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v9, 0x2a

    :try_start_1
    new-array v9, v9, [B

    fill-array-data v9, :array_2

    new-array v10, v4, [B

    fill-array-data v10, :array_3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    .line 272
    .local v9, "androidNs":Ljava/lang/String;
    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getNamespaces()Ljava/util/LinkedHashMap;

    move-result-object v10

    invoke-virtual {v10, v9}, Ljava/util/LinkedHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    const/4 v15, 0x7

    if-nez v10, :cond_0

    .line 273
    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getNamespaces()Ljava/util/LinkedHashMap;

    move-result-object v10

    check-cast v10, Ljava/util/Map;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    new-array v11, v15, [B

    fill-array-data v11, :array_4

    new-array v12, v4, [B

    fill-array-data v12, :array_5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v10, v9, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 277
    :cond_0
    const/16 v14, 0xb

    new-array v10, v14, [Ljava/lang/String;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    const/16 v11, 0x26

    :try_start_5
    new-array v11, v11, [B

    fill-array-data v11, :array_6

    new-array v12, v4, [B

    fill-array-data v12, :array_7
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    const/4 v13, 0x0

    aput-object v11, v10, v13
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 278
    const/16 v11, 0x25

    :try_start_7
    new-array v12, v11, [B

    fill-array-data v12, :array_8

    new-array v13, v4, [B

    fill-array-data v13, :array_9
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x1

    aput-object v12, v10, v13
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 277
    nop

    .line 279
    const/16 v12, 0x2f

    :try_start_9
    new-array v12, v12, [B

    fill-array-data v12, :array_a

    new-array v13, v4, [B

    fill-array-data v13, :array_b
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x2

    aput-object v12, v10, v13
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 277
    nop

    .line 280
    const/16 v12, 0x1c

    :try_start_b
    new-array v12, v12, [B

    fill-array-data v12, :array_c

    new-array v13, v4, [B

    fill-array-data v13, :array_d
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    :try_start_c
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x3

    aput-object v12, v10, v13
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 277
    nop

    .line 281
    const/16 v12, 0x1b

    :try_start_d
    new-array v12, v12, [B

    fill-array-data v12, :array_e

    new-array v13, v4, [B

    fill-array-data v13, :array_f
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    :try_start_e
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v10, v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 277
    nop

    .line 282
    const/16 v13, 0x27

    :try_start_f
    new-array v12, v13, [B

    fill-array-data v12, :array_10

    new-array v14, v4, [B

    fill-array-data v14, :array_11
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    :try_start_10
    invoke-static {v12, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x5

    aput-object v12, v10, v14
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    .line 277
    nop

    .line 283
    const/16 v12, 0x29

    :try_start_11
    new-array v12, v12, [B

    fill-array-data v12, :array_12

    new-array v14, v4, [B

    fill-array-data v14, :array_13
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    :try_start_12
    invoke-static {v12, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/4 v14, 0x6

    aput-object v12, v10, v14
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    .line 277
    nop

    .line 284
    :try_start_13
    new-array v12, v13, [B

    fill-array-data v12, :array_14

    new-array v13, v4, [B

    fill-array-data v13, :array_15
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_1

    :try_start_14
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v10, v15
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    .line 277
    nop

    .line 285
    const/16 v13, 0x22

    :try_start_15
    new-array v12, v13, [B

    fill-array-data v12, :array_16

    new-array v13, v4, [B

    fill-array-data v13, :array_17
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_1

    :try_start_16
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v10, v4
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_0

    .line 277
    nop

    .line 286
    :try_start_17
    new-array v11, v11, [B

    fill-array-data v11, :array_18

    new-array v12, v4, [B

    fill-array-data v12, :array_19
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_1

    :try_start_18
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    const/16 v13, 0x9

    aput-object v11, v10, v13
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_0

    .line 277
    nop

    .line 287
    const/16 v11, 0x37

    :try_start_19
    new-array v11, v11, [B

    fill-array-data v11, :array_1a

    new-array v12, v4, [B

    fill-array-data v12, :array_1b
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_1

    :try_start_1a
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    aput-object v11, v10, v8

    .line 277
    nop

    .line 276
    invoke-static {v10}, Lkotlin/collections/CollectionsKt;->listOf([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    .line 290
    .local v8, "permissions":Ljava/util/List;
    invoke-virtual {v7}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    .local v10, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 682
    .local v11, "$i$f$filter":I
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .local v12, "destination$iv$iv":Ljava/util/Collection;
    move-object/from16 v24, v10

    .local v24, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/16 v25, 0x0

    .line 683
    .local v25, "$i$f$filterTo":I
    invoke-interface/range {v24 .. v24}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v26

    :goto_0
    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->hasNext()Z

    move-result v27

    const/16 v3, 0xf

    if-eqz v27, :cond_2

    invoke-interface/range {v26 .. v26}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v27

    move-object/from16 v28, v27

    move-object/from16 v13, v28

    .local v13, "element$iv$iv":Ljava/lang/Object;
    move-object/from16 v28, v13

    check-cast v28, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v28, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v29, 0x0

    .line 290
    .local v29, "$i$a$-filter-ManifestEditor$edit$existing$1":I
    invoke-virtual/range {v28 .. v28}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v14
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_0

    :try_start_1b
    new-array v3, v3, [B

    fill-array-data v3, :array_1c

    new-array v15, v4, [B

    fill-array-data v15, :array_1d
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_1

    :try_start_1c
    invoke-static {v3, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v14, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 683
    .end local v28    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v29    # "$i$a$-filter-ManifestEditor$edit$existing$1":I
    if-eqz v3, :cond_1

    invoke-interface {v12, v13}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_1
    const/16 v13, 0x9

    const/4 v14, 0x6

    const/4 v15, 0x7

    goto :goto_0

    .line 684
    .end local v13    # "element$iv$iv":Ljava/lang/Object;
    :cond_2
    nop

    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v24    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v25    # "$i$f$filterTo":I
    check-cast v12, Ljava/util/List;

    .line 682
    nop

    .end local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filter":I
    check-cast v12, Ljava/lang/Iterable;

    .line 291
    move-object v10, v12

    .local v10, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 685
    .local v11, "$i$f$mapNotNull":I
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .restart local v12    # "destination$iv$iv":Ljava/util/Collection;
    move-object v13, v10

    .local v13, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 693
    .local v14, "$i$f$mapNotNullTo":I
    move-object v15, v13

    .local v15, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/16 v24, 0x0

    .line 694
    .local v24, "$i$f$forEach":I
    invoke-interface {v15}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v25

    :goto_1
    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->hasNext()Z

    move-result v26

    if-eqz v26, :cond_6

    invoke-interface/range {v25 .. v25}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v26

    .local v26, "element$iv$iv$iv":Ljava/lang/Object;
    move-object/from16 v28, v26

    .local v28, "element$iv$iv":Ljava/lang/Object;
    const/16 v29, 0x0

    .line 693
    .local v29, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v32, v28

    check-cast v32, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_0

    move-object/from16 v33, v32

    .local v33, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v32, 0x0

    .line 291
    .local v32, "$i$a$-mapNotNull-ManifestEditor$edit$existing$2":I
    :try_start_1d
    new-array v3, v2, [B

    fill-array-data v3, :array_1e

    new-array v2, v4, [B

    fill-array-data v2, :array_1f
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    :try_start_1e
    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, v33

    .end local v33    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v3, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3, v2, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v2

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :goto_2
    instance-of v4, v2, Ljava/lang/String;

    if-eqz v4, :cond_4

    check-cast v2, Ljava/lang/String;

    goto :goto_3

    :cond_4
    const/4 v2, 0x0

    .line 693
    .end local v3    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v32    # "$i$a$-mapNotNull-ManifestEditor$edit$existing$2":I
    :goto_3
    if-eqz v2, :cond_5

    .line 695
    .local v2, "it$iv$iv":Ljava/lang/Object;
    const/4 v3, 0x0

    .line 693
    .local v3, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    invoke-interface {v12, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 694
    .end local v2    # "it$iv$iv":Ljava/lang/Object;
    .end local v3    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    .end local v28    # "element$iv$iv":Ljava/lang/Object;
    .end local v29    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    :cond_5
    const/4 v2, 0x4

    const/16 v3, 0xf

    const/16 v4, 0x8

    .end local v26    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_1

    .line 696
    :cond_6
    nop

    .line 697
    .end local v15    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v24    # "$i$f$forEach":I
    nop

    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$mapNotNullTo":I
    move-object v2, v12

    check-cast v2, Ljava/util/List;

    .line 685
    nop

    .end local v10    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$mapNotNull":I
    check-cast v2, Ljava/lang/Iterable;

    .line 292
    invoke-static {v2}, Lkotlin/collections/CollectionsKt;->toHashSet(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v2

    .line 290
    nop

    .line 293
    .local v2, "existing":Ljava/util/HashSet;
    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 294
    .local v4, "p":Ljava/lang/String;
    invoke-virtual {v2, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_7

    .line 295
    new-instance v10, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_0

    const/16 v36, 0x0

    const/16 v15, 0xf

    :try_start_1f
    new-array v11, v15, [B

    fill-array-data v11, :array_20

    const/16 v12, 0x8

    new-array v13, v12, [B

    fill-array-data v13, :array_21
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_1

    :try_start_20
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v37

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0xc

    const/16 v41, 0x0

    move-object/from16 v35, v10

    invoke-direct/range {v35 .. v41}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v14, v10

    .line 296
    .local v14, "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v14}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v13

    new-instance v12, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_0

    .line 297
    const/4 v10, 0x4

    :try_start_21
    new-array v11, v10, [B

    fill-array-data v11, :array_22

    const/16 v10, 0x8

    new-array v15, v10, [B

    fill-array-data v15, :array_23
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_1

    :try_start_22
    invoke-static {v11, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v15
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_0

    .line 298
    const/4 v10, 0x4

    :try_start_23
    new-array v11, v10, [B

    fill-array-data v11, :array_24

    move-object/from16 v24, v2

    const/16 v10, 0x8

    .end local v2    # "existing":Ljava/util/HashSet;
    .local v24, "existing":Ljava/util/HashSet;
    new-array v2, v10, [B

    fill-array-data v2, :array_25
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_1

    :try_start_24
    invoke-static {v11, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v2

    const/16 v25, 0x3

    .line 296
    move-object v10, v12

    move-object v11, v9

    move-object/from16 v42, v12

    move-object v12, v15

    move-object/from16 v16, v3

    move-object v15, v13

    const/4 v3, 0x1

    move v13, v2

    move-object v2, v14

    .end local v14    # "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v2, "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move/from16 v14, v25

    move-object v3, v15

    const/4 v5, 0x7

    const/16 v17, 0xf

    move-object v15, v4

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    move-object/from16 v10, v42

    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 300
    invoke-virtual {v7}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v3

    const/4 v10, 0x1

    invoke-interface {v3, v10, v2}, Ljava/util/List;->add(ILjava/lang/Object;)V
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_0

    move-object/from16 v5, p1

    move-object/from16 v3, v16

    move-object/from16 v2, v24

    .end local v2    # "n":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v4    # "p":Ljava/lang/String;
    goto/16 :goto_4

    .line 294
    .end local v24    # "existing":Ljava/util/HashSet;
    .local v2, "existing":Ljava/util/HashSet;
    .restart local v4    # "p":Ljava/lang/String;
    :cond_7
    move-object/from16 v24, v2

    move-object/from16 v16, v3

    const/4 v5, 0x7

    const/16 v17, 0xf

    .end local v2    # "existing":Ljava/util/HashSet;
    .restart local v24    # "existing":Ljava/util/HashSet;
    move-object/from16 v5, p1

    goto/16 :goto_4

    .line 304
    .end local v4    # "p":Ljava/lang/String;
    .end local v24    # "existing":Ljava/util/HashSet;
    .restart local v2    # "existing":Ljava/util/HashSet;
    :cond_8
    move-object/from16 v24, v2

    const/4 v5, 0x7

    .end local v2    # "existing":Ljava/util/HashSet;
    .restart local v24    # "existing":Ljava/util/HashSet;
    const/16 v2, 0xb

    :try_start_25
    new-array v2, v2, [B

    fill-array-data v2, :array_26

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_27
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_1

    :try_start_26
    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v7, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->child(Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v2
    :try_end_26
    .catchall {:try_start_26 .. :try_end_26} :catchall_0

    if-eqz v2, :cond_3c

    .line 311
    .local v2, "app":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/4 v3, 0x4

    :try_start_27
    new-array v4, v3, [B

    fill-array-data v4, :array_28

    const/16 v3, 0x8

    new-array v10, v3, [B

    fill-array-data v10, :array_29
    :try_end_27
    .catchall {:try_start_27 .. :try_end_27} :catchall_1

    :try_start_28
    invoke-static {v4, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v3

    if-eqz v3, :cond_9

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v3

    goto :goto_5

    :cond_9
    const/4 v3, 0x0

    :goto_5
    instance-of v4, v3, Ljava/lang/String;

    if-eqz v4, :cond_a

    check-cast v3, Ljava/lang/String;
    :try_end_28
    .catchall {:try_start_28 .. :try_end_28} :catchall_0

    goto :goto_6

    :cond_a
    const/4 v3, 0x0

    :goto_6
    const-string v4, ""

    if-nez v3, :cond_b

    move-object v3, v4

    .line 312
    .local v3, "originalAppName":Ljava/lang/String;
    :cond_b
    :try_start_29
    new-array v10, v5, [B

    fill-array-data v10, :array_2a

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_2b
    :try_end_29
    .catchall {:try_start_29 .. :try_end_29} :catchall_1

    :try_start_2a
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x2

    const/4 v12, 0x0

    invoke-static {v7, v10, v12, v11, v12}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr$default(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v10

    if-eqz v10, :cond_c

    invoke-virtual {v10}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v10

    goto :goto_7

    :cond_c
    const/4 v10, 0x0

    :goto_7
    instance-of v11, v10, Ljava/lang/String;

    if-eqz v11, :cond_d

    check-cast v10, Ljava/lang/String;

    goto :goto_8

    :cond_d
    const/4 v10, 0x0

    :goto_8
    if-nez v10, :cond_e

    move-object v10, v4

    :cond_e
    move-object v15, v10

    .line 313
    .local v15, "pkgName":Ljava/lang/String;
    const/4 v10, 0x1

    new-array v11, v10, [B

    const/16 v10, 0x3f

    const/4 v14, 0x0

    aput-byte v10, v11, v14
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_0

    const/16 v10, 0x8

    :try_start_2b
    new-array v12, v10, [B

    fill-array-data v12, :array_2c
    :try_end_2b
    .catchall {:try_start_2b .. :try_end_2b} :catchall_1

    :try_start_2c
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x2

    const/4 v12, 0x0

    invoke-static {v3, v10, v14, v11, v12}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_f

    .line 314
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10
    :try_end_2c
    .catchall {:try_start_2c .. :try_end_2c} :catchall_0

    move-object/from16 v21, v10

    goto :goto_9

    .line 315
    :cond_f
    move-object/from16 v21, v3

    .line 313
    :goto_9
    nop

    .line 318
    .local v21, "fullOrig":Ljava/lang/String;
    const/4 v10, 0x4

    :try_start_2d
    new-array v11, v10, [B

    fill-array-data v11, :array_2d

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_2e
    :try_end_2d
    .catchall {:try_start_2d .. :try_end_2d} :catchall_1

    :try_start_2e
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v2, v10, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v10
    :try_end_2e
    .catchall {:try_start_2e .. :try_end_2e} :catchall_0

    move-object v13, v10

    .line 319
    .local v13, "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    if-eqz v13, :cond_10

    .line 320
    :try_start_2f
    new-array v10, v5, [B

    fill-array-data v10, :array_2f

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_30
    :try_end_2f
    .catchall {:try_start_2f .. :try_end_2f} :catchall_1

    :try_start_30
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->setValue(Ljava/lang/Object;)V

    move-object/from16 v28, v3

    move-object/from16 v29, v8

    move-object/from16 v30, v13

    move v5, v14

    move-object/from16 v32, v15

    goto :goto_a

    .line 322
    :cond_10
    invoke-virtual {v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v12

    new-instance v11, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_30
    .catchall {:try_start_30 .. :try_end_30} :catchall_0

    const/4 v10, 0x4

    :try_start_31
    new-array v14, v10, [B

    fill-array-data v14, :array_31

    const/16 v10, 0x8

    new-array v5, v10, [B

    fill-array-data v5, :array_32
    :try_end_31
    .catchall {:try_start_31 .. :try_end_31} :catchall_1

    :try_start_32
    invoke-static {v14, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5
    :try_end_32
    .catchall {:try_start_32 .. :try_end_32} :catchall_0

    const/4 v10, 0x4

    :try_start_33
    new-array v14, v10, [B

    fill-array-data v14, :array_33

    move-object/from16 v28, v3

    const/16 v10, 0x8

    .end local v3    # "originalAppName":Ljava/lang/String;
    .local v28, "originalAppName":Ljava/lang/String;
    new-array v3, v10, [B

    fill-array-data v3, :array_34
    :try_end_33
    .catchall {:try_start_33 .. :try_end_33} :catchall_1

    :try_start_34
    invoke-static {v14, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v3
    :try_end_34
    .catchall {:try_start_34 .. :try_end_34} :catchall_0

    .line 323
    const/4 v10, 0x7

    :try_start_35
    new-array v14, v10, [B

    fill-array-data v14, :array_35

    move-object/from16 v29, v8

    const/16 v10, 0x8

    .end local v8    # "permissions":Ljava/util/List;
    .local v29, "permissions":Ljava/util/List;
    new-array v8, v10, [B

    fill-array-data v8, :array_36
    :try_end_35
    .catchall {:try_start_35 .. :try_end_35} :catchall_1

    :try_start_36
    invoke-static {v14, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    .line 322
    move-object v10, v11

    move-object v14, v11

    move-object v11, v9

    move-object/from16 v44, v12

    move-object v12, v5

    move-object v5, v13

    .end local v13    # "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .local v5, "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    move v13, v3

    move-object/from16 v30, v5

    move-object v3, v14

    const/4 v5, 0x0

    const/4 v14, 0x3

    .end local v5    # "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .local v30, "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    move-object/from16 v32, v15

    .end local v15    # "pkgName":Ljava/lang/String;
    .local v32, "pkgName":Ljava/lang/String;
    move-object v15, v8

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    move-object/from16 v8, v44

    invoke-interface {v8, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_36
    .catchall {:try_start_36 .. :try_end_36} :catchall_0

    .line 327
    :goto_a
    const/16 v3, 0x9

    :try_start_37
    new-array v8, v3, [B

    fill-array-data v8, :array_37

    const/16 v3, 0x8

    new-array v10, v3, [B

    fill-array-data v10, :array_38
    :try_end_37
    .catchall {:try_start_37 .. :try_end_37} :catchall_1

    :try_start_38
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 328
    .local v3, "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_38
    .catchall {:try_start_38 .. :try_end_38} :catchall_0

    const/4 v10, 0x4

    :try_start_39
    new-array v11, v10, [B

    fill-array-data v11, :array_39

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_3a
    :try_end_39
    .catchall {:try_start_39 .. :try_end_39} :catchall_1

    :try_start_3a
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_3a
    .catchall {:try_start_3a .. :try_end_3a} :catchall_0

    const/4 v10, 0x4

    :try_start_3b
    new-array v11, v10, [B

    fill-array-data v11, :array_3b

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_3c
    :try_end_3b
    .catchall {:try_start_3b .. :try_end_3b} :catchall_1

    :try_start_3c
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_3c
    .catchall {:try_start_3c .. :try_end_3c} :catchall_0

    const/4 v14, 0x3

    .line 329
    const/16 v10, 0x8

    :try_start_3d
    new-array v11, v10, [B

    fill-array-data v11, :array_3d

    const/16 v10, 0x8

    new-array v5, v10, [B

    fill-array-data v5, :array_3e
    :try_end_3d
    .catchall {:try_start_3d .. :try_end_3d} :catchall_1

    :try_start_3e
    invoke-static {v11, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    .line 328
    move-object v10, v15

    move-object v11, v9

    move-object/from16 v34, v7

    move-object v7, v15

    .end local v7    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v34, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object v15, v5

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 330
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v5

    new-instance v7, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_3e
    .catchall {:try_start_3e .. :try_end_3e} :catchall_0

    const/4 v8, 0x5

    :try_start_3f
    new-array v10, v8, [B

    fill-array-data v10, :array_3f

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_40
    :try_end_3f
    .catchall {:try_start_3f .. :try_end_3f} :catchall_1

    :try_start_40
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v18
    :try_end_40
    .catchall {:try_start_40 .. :try_end_40} :catchall_0

    :try_start_41
    new-array v10, v8, [B

    fill-array-data v10, :array_41

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_42
    :try_end_41
    .catchall {:try_start_41 .. :try_end_41} :catchall_1

    :try_start_42
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v19

    const/16 v20, 0x3

    move-object/from16 v16, v7

    move-object/from16 v17, v9

    invoke-direct/range {v16 .. v21}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v5, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_42
    .catchall {:try_start_42 .. :try_end_42} :catchall_0

    .line 337
    const/16 v5, 0x1a

    :try_start_43
    new-array v5, v5, [B

    fill-array-data v5, :array_43

    const/16 v7, 0x8

    new-array v10, v7, [B

    fill-array-data v10, :array_44
    :try_end_43
    .catchall {:try_start_43 .. :try_end_43} :catchall_1

    :try_start_44
    invoke-static {v5, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5
    :try_end_44
    .catchall {:try_start_44 .. :try_end_44} :catchall_0

    .line 338
    .local v5, "launcherMain":Ljava/lang/String;
    const/16 v7, 0x20

    :try_start_45
    new-array v7, v7, [B

    fill-array-data v7, :array_45

    const/16 v10, 0x8

    new-array v11, v10, [B

    fill-array-data v11, :array_46
    :try_end_45
    .catchall {:try_start_45 .. :try_end_45} :catchall_1

    :try_start_46
    invoke-static {v7, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    .line 341
    .local v7, "launcherCat":Ljava/lang/String;
    move-object v10, v4

    .line 342
    .local v10, "originalLauncher":Ljava/lang/String;
    invoke-virtual {v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v11

    check-cast v11, Ljava/lang/Iterable;

    .local v11, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 698
    .local v12, "$i$f$filter":I
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    check-cast v13, Ljava/util/Collection;

    .local v13, "destination$iv$iv":Ljava/util/Collection;
    move-object v14, v11

    .local v14, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 699
    .local v15, "$i$f$filterTo":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_b
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_12

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v18, v17

    move-object/from16 v8, v18

    .local v8, "element$iv$iv":Ljava/lang/Object;
    move-object/from16 v17, v8

    check-cast v17, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v17, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v18, 0x0

    .line 342
    .local v18, "$i$a$-filter-ManifestEditor$edit$1":I
    move-object/from16 v19, v3

    .end local v3    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v19, "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual/range {v17 .. v17}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v3
    :try_end_46
    .catchall {:try_start_46 .. :try_end_46} :catchall_0

    move-object/from16 v20, v4

    move-object/from16 v35, v10

    const/16 v4, 0x8

    .end local v10    # "originalLauncher":Ljava/lang/String;
    .local v35, "originalLauncher":Ljava/lang/String;
    :try_start_47
    new-array v10, v4, [B

    fill-array-data v10, :array_47

    move-object/from16 v36, v11

    const/16 v4, 0x8

    .end local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    .local v36, "$this$filter$iv":Ljava/lang/Iterable;
    new-array v11, v4, [B

    fill-array-data v11, :array_48
    :try_end_47
    .catchall {:try_start_47 .. :try_end_47} :catchall_1

    :try_start_48
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 699
    .end local v17    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "$i$a$-filter-ManifestEditor$edit$1":I
    if-eqz v3, :cond_11

    invoke-interface {v13, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_11
    move-object/from16 v3, v19

    move-object/from16 v4, v20

    move-object/from16 v10, v35

    move-object/from16 v11, v36

    const/4 v8, 0x5

    goto :goto_b

    .line 700
    .end local v8    # "element$iv$iv":Ljava/lang/Object;
    .end local v19    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v35    # "originalLauncher":Ljava/lang/String;
    .end local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v3    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v10    # "originalLauncher":Ljava/lang/String;
    .restart local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    :cond_12
    move-object/from16 v19, v3

    move-object/from16 v20, v4

    move-object/from16 v35, v10

    move-object/from16 v36, v11

    .end local v3    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v10    # "originalLauncher":Ljava/lang/String;
    .end local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v13    # "destination$iv$iv":Ljava/util/Collection;
    .end local v14    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$filterTo":I
    .restart local v19    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v35    # "originalLauncher":Ljava/lang/String;
    .restart local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    move-object v3, v13

    check-cast v3, Ljava/util/List;

    .line 698
    nop

    .line 342
    .end local v12    # "$i$f$filter":I
    .end local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_28

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 343
    .local v4, "act":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    .local v10, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 701
    .local v11, "$i$f$filter":I
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .local v12, "destination$iv$iv":Ljava/util/Collection;
    move-object v13, v10

    .local v13, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 702
    .local v14, "$i$f$filterTo":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_d
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_14

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v17, v16

    move-object/from16 v8, v17

    .restart local v8    # "element$iv$iv":Ljava/lang/Object;
    move-object/from16 v17, v8

    check-cast v17, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .restart local v17    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v18, 0x0

    .line 343
    .local v18, "$i$a$-filter-ManifestEditor$edit$filters$1":I
    move-object/from16 v36, v3

    invoke-virtual/range {v17 .. v17}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v3
    :try_end_48
    .catchall {:try_start_48 .. :try_end_48} :catchall_0

    move-object/from16 v37, v10

    move/from16 v38, v11

    const/16 v10, 0xd

    .end local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filter":I
    .local v37, "$this$filter$iv":Ljava/lang/Iterable;
    .local v38, "$i$f$filter":I
    :try_start_49
    new-array v11, v10, [B

    fill-array-data v11, :array_49

    move-object/from16 v39, v13

    const/16 v10, 0x8

    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v39, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    new-array v13, v10, [B

    fill-array-data v13, :array_4a
    :try_end_49
    .catchall {:try_start_49 .. :try_end_49} :catchall_1

    :try_start_4a
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v3, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 702
    .end local v17    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "$i$a$-filter-ManifestEditor$edit$filters$1":I
    if-eqz v3, :cond_13

    invoke-interface {v12, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_13
    move-object/from16 v3, v36

    move-object/from16 v10, v37

    move/from16 v11, v38

    move-object/from16 v13, v39

    goto :goto_d

    .line 703
    .end local v8    # "element$iv$iv":Ljava/lang/Object;
    .end local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v38    # "$i$f$filter":I
    .end local v39    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .restart local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v11    # "$i$f$filter":I
    .restart local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :cond_14
    move-object/from16 v36, v3

    move-object/from16 v37, v10

    move/from16 v38, v11

    move-object/from16 v39, v13

    .end local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filter":I
    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$filterTo":I
    .restart local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v38    # "$i$f$filter":I
    move-object v3, v12

    check-cast v3, Ljava/util/List;

    .line 701
    nop

    .line 343
    .end local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v38    # "$i$f$filter":I
    nop

    .line 344
    .local v3, "filters":Ljava/util/List;
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_e
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_27

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 345
    .local v10, "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v10}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v11

    check-cast v11, Ljava/lang/Iterable;

    .local v11, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 704
    .local v12, "$i$f$filter":I
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    check-cast v13, Ljava/util/Collection;

    .local v13, "destination$iv$iv":Ljava/util/Collection;
    move-object v14, v11

    .local v14, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 705
    .restart local v15    # "$i$f$filterTo":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_16

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v18, v17

    move-object/from16 v17, v3

    move-object/from16 v3, v18

    .local v3, "element$iv$iv":Ljava/lang/Object;
    .local v17, "filters":Ljava/util/List;
    move-object/from16 v18, v3

    check-cast v18, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v18, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v37, 0x0

    .line 345
    .local v37, "$i$a$-filter-ManifestEditor$edit$acts$1":I
    move-object/from16 v38, v8

    invoke-virtual/range {v18 .. v18}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v8
    :try_end_4a
    .catchall {:try_start_4a .. :try_end_4a} :catchall_0

    move-object/from16 v40, v11

    move-object/from16 v39, v14

    const/4 v14, 0x6

    .end local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v14    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .restart local v39    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v40, "$this$filter$iv":Ljava/lang/Iterable;
    :try_start_4b
    new-array v11, v14, [B

    fill-array-data v11, :array_4b

    move/from16 v41, v12

    const/16 v14, 0x8

    .end local v12    # "$i$f$filter":I
    .local v41, "$i$f$filter":I
    new-array v12, v14, [B

    fill-array-data v12, :array_4c
    :try_end_4b
    .catchall {:try_start_4b .. :try_end_4b} :catchall_1

    :try_start_4c
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    .line 705
    .end local v18    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v37    # "$i$a$-filter-ManifestEditor$edit$acts$1":I
    if-eqz v8, :cond_15

    invoke-interface {v13, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_15
    move-object/from16 v3, v17

    move-object/from16 v8, v38

    move-object/from16 v14, v39

    move-object/from16 v11, v40

    move/from16 v12, v41

    goto :goto_f

    .line 706
    .end local v17    # "filters":Ljava/util/List;
    .end local v39    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    .local v3, "filters":Ljava/util/List;
    .restart local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v12    # "$i$f$filter":I
    .restart local v14    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :cond_16
    move-object/from16 v17, v3

    move-object/from16 v38, v8

    move-object/from16 v40, v11

    move/from16 v41, v12

    move-object/from16 v39, v14

    .end local v3    # "filters":Ljava/util/List;
    .end local v11    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v12    # "$i$f$filter":I
    .end local v13    # "destination$iv$iv":Ljava/util/Collection;
    .end local v14    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$filterTo":I
    .restart local v17    # "filters":Ljava/util/List;
    .restart local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v41    # "$i$f$filter":I
    move-object v3, v13

    check-cast v3, Ljava/util/List;

    .line 704
    nop

    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    check-cast v3, Ljava/lang/Iterable;

    .line 346
    nop

    .local v3, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 707
    .local v8, "$i$f$mapNotNull":I
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    check-cast v11, Ljava/util/Collection;

    .local v11, "destination$iv$iv":Ljava/util/Collection;
    move-object v12, v3

    .local v12, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 715
    .local v13, "$i$f$mapNotNullTo":I
    move-object v14, v12

    .local v14, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 716
    .local v15, "$i$f$forEach":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_10
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_1a

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    .local v18, "element$iv$iv$iv":Ljava/lang/Object;
    move-object/from16 v37, v18

    .local v37, "element$iv$iv":Ljava/lang/Object;
    const/16 v39, 0x0

    .line 715
    .local v39, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v40, v37

    check-cast v40, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_4c
    .catchall {:try_start_4c .. :try_end_4c} :catchall_0

    move-object/from16 v41, v40

    .local v41, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v40, 0x0

    .line 346
    .local v40, "$i$a$-mapNotNull-ManifestEditor$edit$acts$2":I
    move-object/from16 v42, v3

    move/from16 v43, v8

    const/4 v3, 0x4

    .end local v3    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$mapNotNull":I
    .local v42, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v43, "$i$f$mapNotNull":I
    :try_start_4d
    new-array v8, v3, [B

    fill-array-data v8, :array_4d

    move-object/from16 v44, v12

    const/16 v3, 0x8

    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v44, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    new-array v12, v3, [B

    fill-array-data v12, :array_4e
    :try_end_4d
    .catchall {:try_start_4d .. :try_end_4d} :catchall_1

    :try_start_4e
    invoke-static {v8, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v8, v41

    .end local v41    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v8, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v8, v3, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v3

    if-eqz v3, :cond_17

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v3

    goto :goto_11

    :cond_17
    const/4 v3, 0x0

    :goto_11
    instance-of v12, v3, Ljava/lang/String;

    if-eqz v12, :cond_18

    check-cast v3, Ljava/lang/String;

    goto :goto_12

    :cond_18
    const/4 v3, 0x0

    .line 715
    .end local v8    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v40    # "$i$a$-mapNotNull-ManifestEditor$edit$acts$2":I
    :goto_12
    if-eqz v3, :cond_19

    .line 717
    .local v3, "it$iv$iv":Ljava/lang/Object;
    const/4 v8, 0x0

    .line 715
    .local v8, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    invoke-interface {v11, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 716
    .end local v3    # "it$iv$iv":Ljava/lang/Object;
    .end local v8    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    .end local v37    # "element$iv$iv":Ljava/lang/Object;
    .end local v39    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    :cond_19
    move-object/from16 v3, v42

    move/from16 v8, v43

    move-object/from16 v12, v44

    .end local v18    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_10

    .line 718
    .end local v42    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v43    # "$i$f$mapNotNull":I
    .end local v44    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v3, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v8, "$i$f$mapNotNull":I
    .restart local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    :cond_1a
    move-object/from16 v42, v3

    move/from16 v43, v8

    move-object/from16 v44, v12

    .line 719
    .end local v3    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$mapNotNull":I
    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$forEach":I
    .restart local v42    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .restart local v43    # "$i$f$mapNotNull":I
    .restart local v44    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    nop

    .end local v11    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$i$f$mapNotNullTo":I
    .end local v44    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    move-object v3, v11

    check-cast v3, Ljava/util/List;

    .line 707
    nop

    .line 346
    .end local v42    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v43    # "$i$f$mapNotNull":I
    nop

    .line 345
    nop

    .line 347
    .local v3, "acts":Ljava/util/List;
    invoke-virtual {v10}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/lang/Iterable;

    .local v8, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 720
    .local v11, "$i$f$filter":I
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .local v12, "destination$iv$iv":Ljava/util/Collection;
    move-object v13, v8

    .local v13, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 721
    .local v14, "$i$f$filterTo":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_13
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    if-eqz v16, :cond_1c

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v18, v16

    move-object/from16 v16, v8

    move-object/from16 v8, v18

    .local v8, "element$iv$iv":Ljava/lang/Object;
    .local v16, "$this$filter$iv":Ljava/lang/Iterable;
    move-object/from16 v18, v8

    check-cast v18, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v18, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v37, 0x0

    .line 347
    .local v37, "$i$a$-filter-ManifestEditor$edit$cats$1":I
    move-object/from16 v39, v10

    .end local v10    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v39, "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual/range {v18 .. v18}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v10
    :try_end_4e
    .catchall {:try_start_4e .. :try_end_4e} :catchall_0

    move/from16 v40, v11

    move-object/from16 v41, v13

    const/16 v11, 0x8

    .end local v11    # "$i$f$filter":I
    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v40, "$i$f$filter":I
    .local v41, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :try_start_4f
    new-array v13, v11, [B

    fill-array-data v13, :array_4f

    move/from16 v42, v14

    const/16 v11, 0x8

    .end local v14    # "$i$f$filterTo":I
    .local v42, "$i$f$filterTo":I
    new-array v14, v11, [B

    fill-array-data v14, :array_50
    :try_end_4f
    .catchall {:try_start_4f .. :try_end_4f} :catchall_1

    :try_start_50
    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    .line 721
    .end local v18    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v37    # "$i$a$-filter-ManifestEditor$edit$cats$1":I
    if-eqz v10, :cond_1b

    invoke-interface {v12, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_1b
    move-object/from16 v8, v16

    move-object/from16 v10, v39

    move/from16 v11, v40

    move-object/from16 v13, v41

    move/from16 v14, v42

    goto :goto_13

    .line 722
    .end local v16    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v39    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v40    # "$i$f$filter":I
    .end local v41    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v42    # "$i$f$filterTo":I
    .local v8, "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v10    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v11    # "$i$f$filter":I
    .restart local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .restart local v14    # "$i$f$filterTo":I
    :cond_1c
    move-object/from16 v16, v8

    move-object/from16 v39, v10

    move/from16 v40, v11

    move-object/from16 v41, v13

    move/from16 v42, v14

    .end local v8    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v10    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v11    # "$i$f$filter":I
    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$filterTo":I
    .restart local v16    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v39    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v40    # "$i$f$filter":I
    move-object v8, v12

    check-cast v8, Ljava/util/List;

    .line 720
    nop

    .end local v16    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v40    # "$i$f$filter":I
    check-cast v8, Ljava/lang/Iterable;

    .line 348
    nop

    .local v8, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 723
    .local v10, "$i$f$mapNotNull":I
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    check-cast v11, Ljava/util/Collection;

    .local v11, "destination$iv$iv":Ljava/util/Collection;
    move-object v12, v8

    .local v12, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 731
    .local v13, "$i$f$mapNotNullTo":I
    move-object v14, v12

    .local v14, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 732
    .restart local v15    # "$i$f$forEach":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_14
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_20

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    .local v18, "element$iv$iv$iv":Ljava/lang/Object;
    move-object/from16 v37, v18

    .local v37, "element$iv$iv":Ljava/lang/Object;
    const/16 v40, 0x0

    .line 731
    .local v40, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v41, v37

    check-cast v41, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_50
    .catchall {:try_start_50 .. :try_end_50} :catchall_0

    move-object/from16 v42, v41

    .local v42, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v41, 0x0

    .line 348
    .local v41, "$i$a$-mapNotNull-ManifestEditor$edit$cats$2":I
    move-object/from16 v43, v8

    move/from16 v44, v10

    const/4 v8, 0x4

    .end local v8    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapNotNull":I
    .local v43, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v44, "$i$f$mapNotNull":I
    :try_start_51
    new-array v10, v8, [B

    fill-array-data v10, :array_51

    move-object/from16 v45, v12

    const/16 v8, 0x8

    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v45, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    new-array v12, v8, [B

    fill-array-data v12, :array_52
    :try_end_51
    .catchall {:try_start_51 .. :try_end_51} :catchall_1

    :try_start_52
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    move-object/from16 v10, v42

    .end local v42    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v10, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v10, v8, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v8

    if-eqz v8, :cond_1d

    invoke-virtual {v8}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v8

    goto :goto_15

    :cond_1d
    const/4 v8, 0x0

    :goto_15
    instance-of v12, v8, Ljava/lang/String;

    if-eqz v12, :cond_1e

    check-cast v8, Ljava/lang/String;

    goto :goto_16

    :cond_1e
    const/4 v8, 0x0

    .line 731
    .end local v10    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v41    # "$i$a$-mapNotNull-ManifestEditor$edit$cats$2":I
    :goto_16
    if-eqz v8, :cond_1f

    .line 733
    .local v8, "it$iv$iv":Ljava/lang/Object;
    const/4 v10, 0x0

    .line 731
    .local v10, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    invoke-interface {v11, v8}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 732
    .end local v8    # "it$iv$iv":Ljava/lang/Object;
    .end local v10    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    .end local v37    # "element$iv$iv":Ljava/lang/Object;
    .end local v40    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    :cond_1f
    move-object/from16 v8, v43

    move/from16 v10, v44

    move-object/from16 v12, v45

    .end local v18    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_14

    .line 734
    .end local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v44    # "$i$f$mapNotNull":I
    .end local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v8, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v10, "$i$f$mapNotNull":I
    .restart local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    :cond_20
    move-object/from16 v43, v8

    move/from16 v44, v10

    move-object/from16 v45, v12

    .line 735
    .end local v8    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapNotNull":I
    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$forEach":I
    .restart local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .restart local v44    # "$i$f$mapNotNull":I
    .restart local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    nop

    .end local v11    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$i$f$mapNotNullTo":I
    .end local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    move-object v8, v11

    check-cast v8, Ljava/util/List;

    .line 723
    nop

    .line 348
    .end local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v44    # "$i$f$mapNotNull":I
    nop

    .line 347
    nop

    .line 349
    .local v8, "cats":Ljava/util/List;
    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_26

    invoke-interface {v8, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10
    :try_end_52
    .catchall {:try_start_52 .. :try_end_52} :catchall_0

    if-eqz v10, :cond_26

    .line 350
    const/4 v10, 0x4

    :try_start_53
    new-array v11, v10, [B

    fill-array-data v11, :array_53

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_54
    :try_end_53
    .catchall {:try_start_53 .. :try_end_53} :catchall_1

    :try_start_54
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v4, v10, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v10

    if-eqz v10, :cond_21

    invoke-virtual {v10}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v10

    goto :goto_17

    :cond_21
    const/4 v10, 0x0

    :goto_17
    instance-of v11, v10, Ljava/lang/String;

    if-eqz v11, :cond_22

    check-cast v10, Ljava/lang/String;

    goto :goto_18

    :cond_22
    const/4 v10, 0x0

    :goto_18
    if-nez v10, :cond_23

    move-object/from16 v10, v20

    .line 351
    .local v10, "cls":Ljava/lang/String;
    :cond_23
    const/4 v11, 0x1

    new-array v12, v11, [B

    const/16 v11, 0x1e

    const/4 v13, 0x0

    aput-byte v11, v12, v13
    :try_end_54
    .catchall {:try_start_54 .. :try_end_54} :catchall_0

    const/16 v11, 0x8

    :try_start_55
    new-array v13, v11, [B

    fill-array-data v13, :array_55
    :try_end_55
    .catchall {:try_start_55 .. :try_end_55} :catchall_1

    :try_start_56
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x2

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static {v10, v11, v13, v12, v14}, Lkotlin/text/StringsKt;->startsWith$default(Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_25

    if-nez v32, :cond_24

    move-object/from16 v15, v20

    goto :goto_19

    :cond_24
    move-object/from16 v15, v32

    :goto_19
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11
    :try_end_56
    .catchall {:try_start_56 .. :try_end_56} :catchall_0

    goto :goto_1a

    :cond_25
    move-object v11, v10

    :goto_1a
    move-object/from16 v35, v11

    move-object/from16 v3, v17

    move-object/from16 v8, v38

    .end local v3    # "acts":Ljava/util/List;
    .end local v8    # "cats":Ljava/util/List;
    .end local v10    # "cls":Ljava/lang/String;
    .end local v39    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    goto/16 :goto_e

    .line 344
    :cond_26
    move-object/from16 v3, v17

    move-object/from16 v8, v38

    goto/16 :goto_e

    .end local v17    # "filters":Ljava/util/List;
    .local v3, "filters":Ljava/util/List;
    :cond_27
    move-object/from16 v17, v3

    .end local v3    # "filters":Ljava/util/List;
    .restart local v17    # "filters":Ljava/util/List;
    move-object/from16 v3, v36

    goto/16 :goto_c

    .line 357
    .end local v4    # "act":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v17    # "filters":Ljava/util/List;
    :cond_28
    const/16 v3, 0x9

    :try_start_57
    new-array v4, v3, [B

    fill-array-data v4, :array_56

    const/16 v3, 0x8

    new-array v8, v3, [B

    fill-array-data v8, :array_57
    :try_end_57
    .catchall {:try_start_57 .. :try_end_57} :catchall_1

    :try_start_58
    invoke-static {v4, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 358
    .local v3, "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_58
    .catchall {:try_start_58 .. :try_end_58} :catchall_0

    const/4 v10, 0x4

    :try_start_59
    new-array v11, v10, [B

    fill-array-data v11, :array_58

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_59
    :try_end_59
    .catchall {:try_start_59 .. :try_end_59} :catchall_1

    :try_start_5a
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_5a
    .catchall {:try_start_5a .. :try_end_5a} :catchall_0

    const/4 v10, 0x4

    :try_start_5b
    new-array v11, v10, [B

    fill-array-data v11, :array_5a

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_5b
    :try_end_5b
    .catchall {:try_start_5b .. :try_end_5b} :catchall_1

    :try_start_5c
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_5c
    .catchall {:try_start_5c .. :try_end_5c} :catchall_0

    const/4 v14, 0x3

    .line 359
    const/16 v10, 0x8

    :try_start_5d
    new-array v11, v10, [B

    fill-array-data v11, :array_5c

    const/16 v10, 0x8

    new-array v15, v10, [B

    fill-array-data v15, :array_5d
    :try_end_5d
    .catchall {:try_start_5d .. :try_end_5d} :catchall_1

    :try_start_5e
    invoke-static {v11, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v15

    .line 358
    move-object v10, v8

    move-object v11, v9

    move-object/from16 v17, v6

    const/4 v6, 0x6

    .end local v6    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .local v17, "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 360
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_5e
    .catchall {:try_start_5e .. :try_end_5e} :catchall_0

    const/4 v10, 0x5

    :try_start_5f
    new-array v11, v10, [B

    fill-array-data v11, :array_5e

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_5f
    :try_end_5f
    .catchall {:try_start_5f .. :try_end_5f} :catchall_1

    :try_start_60
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_60
    .catchall {:try_start_60 .. :try_end_60} :catchall_0

    const/4 v10, 0x5

    :try_start_61
    new-array v11, v10, [B

    fill-array-data v11, :array_60

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_61
    :try_end_61
    .catchall {:try_start_61 .. :try_end_61} :catchall_1

    :try_start_62
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/4 v14, 0x3

    move-object v10, v8

    move-object v11, v9

    move-object/from16 v15, v35

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 363
    invoke-virtual {v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    .local v4, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 736
    .local v8, "$i$f$filter":I
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    check-cast v10, Ljava/util/Collection;

    .local v10, "destination$iv$iv":Ljava/util/Collection;
    move-object v11, v4

    .local v11, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 737
    .local v12, "$i$f$filterTo":I
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_1b
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_2a

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .local v14, "element$iv$iv":Ljava/lang/Object;
    move-object v15, v14

    check-cast v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v15, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v18, 0x0

    .line 363
    .local v18, "$i$a$-filter-ManifestEditor$edit$2":I
    invoke-virtual {v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v6
    :try_end_62
    .catchall {:try_start_62 .. :try_end_62} :catchall_0

    move-object/from16 v20, v3

    move-object/from16 v36, v4

    const/16 v3, 0x8

    .end local v3    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v4    # "$this$filter$iv":Ljava/lang/Iterable;
    .local v20, "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    :try_start_63
    new-array v4, v3, [B

    fill-array-data v4, :array_62

    move/from16 v37, v8

    const/16 v3, 0x8

    .end local v8    # "$i$f$filter":I
    .local v37, "$i$f$filter":I
    new-array v8, v3, [B

    fill-array-data v8, :array_63
    :try_end_63
    .catchall {:try_start_63 .. :try_end_63} :catchall_1

    :try_start_64
    invoke-static {v4, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v6, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 737
    .end local v15    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "$i$a$-filter-ManifestEditor$edit$2":I
    if-eqz v3, :cond_29

    invoke-interface {v10, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_29
    move-object/from16 v3, v20

    move-object/from16 v4, v36

    move/from16 v8, v37

    const/4 v6, 0x6

    goto :goto_1b

    .line 738
    .end local v14    # "element$iv$iv":Ljava/lang/Object;
    .end local v20    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v37    # "$i$f$filter":I
    .restart local v3    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v4    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v8    # "$i$f$filter":I
    :cond_2a
    move-object/from16 v20, v3

    move-object/from16 v36, v4

    move/from16 v37, v8

    .end local v3    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v4    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filter":I
    .end local v10    # "destination$iv$iv":Ljava/util/Collection;
    .end local v11    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v12    # "$i$f$filterTo":I
    .restart local v20    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v37    # "$i$f$filter":I
    move-object v3, v10

    check-cast v3, Ljava/util/List;

    .line 736
    nop

    .line 363
    .end local v36    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v37    # "$i$f$filter":I
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3b

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 364
    .local v4, "act":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v8, 0x0

    .line 739
    .restart local v8    # "$i$f$filter":I
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    check-cast v10, Ljava/util/Collection;

    .restart local v10    # "destination$iv$iv":Ljava/util/Collection;
    move-object v11, v6

    .restart local v11    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 740
    .restart local v12    # "$i$f$filterTo":I
    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_1d
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_2c

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .restart local v14    # "element$iv$iv":Ljava/lang/Object;
    move-object v15, v14

    check-cast v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .restart local v15    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v18, 0x0

    .line 364
    .local v18, "$i$a$-filter-ManifestEditor$edit$filters$2":I
    move-object/from16 v36, v3

    invoke-virtual {v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v3
    :try_end_64
    .catchall {:try_start_64 .. :try_end_64} :catchall_0

    move-object/from16 v37, v6

    move/from16 v38, v8

    const/16 v6, 0xd

    .end local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filter":I
    .local v37, "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v38    # "$i$f$filter":I
    :try_start_65
    new-array v8, v6, [B

    fill-array-data v8, :array_64

    move-object/from16 v39, v11

    const/16 v6, 0x8

    .end local v11    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v39, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    new-array v11, v6, [B

    fill-array-data v11, :array_65
    :try_end_65
    .catchall {:try_start_65 .. :try_end_65} :catchall_1

    :try_start_66
    invoke-static {v8, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v3, v6}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 740
    .end local v15    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "$i$a$-filter-ManifestEditor$edit$filters$2":I
    if-eqz v3, :cond_2b

    invoke-interface {v10, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2b
    move-object/from16 v3, v36

    move-object/from16 v6, v37

    move/from16 v8, v38

    move-object/from16 v11, v39

    goto :goto_1d

    .line 741
    .end local v14    # "element$iv$iv":Ljava/lang/Object;
    .end local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v38    # "$i$f$filter":I
    .end local v39    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .restart local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v8    # "$i$f$filter":I
    .restart local v11    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :cond_2c
    move-object/from16 v36, v3

    move-object/from16 v37, v6

    move/from16 v38, v8

    move-object/from16 v39, v11

    .end local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v8    # "$i$f$filter":I
    .end local v10    # "destination$iv$iv":Ljava/util/Collection;
    .end local v11    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v12    # "$i$f$filterTo":I
    .restart local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v38    # "$i$f$filter":I
    move-object v3, v10

    check-cast v3, Ljava/util/List;

    .line 739
    nop

    .line 364
    .end local v37    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v38    # "$i$f$filter":I
    nop

    .line 365
    .local v3, "filters":Ljava/util/List;
    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_1e
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .line 366
    .local v8, "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v8}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v10

    check-cast v10, Ljava/lang/Iterable;

    .local v10, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v11, 0x0

    .line 742
    .local v11, "$i$f$filter":I
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    check-cast v12, Ljava/util/Collection;

    .local v12, "destination$iv$iv":Ljava/util/Collection;
    move-object v13, v10

    .local v13, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 743
    .local v14, "$i$f$filterTo":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_1f
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_2e

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v37, v18

    move-object/from16 v18, v3

    move-object/from16 v3, v37

    .local v3, "element$iv$iv":Ljava/lang/Object;
    .local v18, "filters":Ljava/util/List;
    move-object/from16 v37, v3

    check-cast v37, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v37, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v38, 0x0

    .line 366
    .local v38, "$i$a$-filter-ManifestEditor$edit$acts$3":I
    move-object/from16 v39, v6

    invoke-virtual/range {v37 .. v37}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v6
    :try_end_66
    .catchall {:try_start_66 .. :try_end_66} :catchall_0

    move-object/from16 v40, v10

    move/from16 v41, v11

    const/4 v10, 0x6

    .end local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filter":I
    .local v40, "$this$filter$iv":Ljava/lang/Iterable;
    .local v41, "$i$f$filter":I
    :try_start_67
    new-array v11, v10, [B

    fill-array-data v11, :array_66

    move-object/from16 v42, v13

    const/16 v10, 0x8

    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v42, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    new-array v13, v10, [B

    fill-array-data v13, :array_67
    :try_end_67
    .catchall {:try_start_67 .. :try_end_67} :catchall_1

    :try_start_68
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    .line 743
    .end local v37    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v38    # "$i$a$-filter-ManifestEditor$edit$acts$3":I
    if-eqz v6, :cond_2d

    invoke-interface {v12, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2d
    move-object/from16 v3, v18

    move-object/from16 v6, v39

    move-object/from16 v10, v40

    move/from16 v11, v41

    move-object/from16 v13, v42

    goto :goto_1f

    .line 744
    .end local v18    # "filters":Ljava/util/List;
    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    .end local v42    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v3, "filters":Ljava/util/List;
    .restart local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v11    # "$i$f$filter":I
    .restart local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :cond_2e
    move-object/from16 v18, v3

    move-object/from16 v39, v6

    move-object/from16 v40, v10

    move/from16 v41, v11

    move-object/from16 v42, v13

    .end local v3    # "filters":Ljava/util/List;
    .end local v10    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v11    # "$i$f$filter":I
    .end local v12    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$filterTo":I
    .restart local v18    # "filters":Ljava/util/List;
    .restart local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v41    # "$i$f$filter":I
    move-object v3, v12

    check-cast v3, Ljava/util/List;

    .line 742
    nop

    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    check-cast v3, Ljava/lang/Iterable;

    .line 367
    nop

    .local v3, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v6, 0x0

    .line 745
    .local v6, "$i$f$mapNotNull":I
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    check-cast v10, Ljava/util/Collection;

    .local v10, "destination$iv$iv":Ljava/util/Collection;
    move-object v11, v3

    .local v11, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v12, 0x0

    .line 753
    .local v12, "$i$f$mapNotNullTo":I
    move-object v13, v11

    .local v13, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v14, 0x0

    .line 754
    .local v14, "$i$f$forEach":I
    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_20
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v37

    if-eqz v37, :cond_32

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v37

    .local v37, "element$iv$iv$iv":Ljava/lang/Object;
    move-object/from16 v38, v37

    .local v38, "element$iv$iv":Ljava/lang/Object;
    const/16 v40, 0x0

    .line 753
    .local v40, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v41, v38

    check-cast v41, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_68
    .catchall {:try_start_68 .. :try_end_68} :catchall_0

    move-object/from16 v42, v41

    .local v42, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v41, 0x0

    .line 367
    .local v41, "$i$a$-mapNotNull-ManifestEditor$edit$acts$4":I
    move-object/from16 v43, v3

    move/from16 v44, v6

    const/4 v3, 0x4

    .end local v3    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$mapNotNull":I
    .restart local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .restart local v44    # "$i$f$mapNotNull":I
    :try_start_69
    new-array v6, v3, [B

    fill-array-data v6, :array_68

    move-object/from16 v45, v11

    const/16 v3, 0x8

    .end local v11    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .restart local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    new-array v11, v3, [B

    fill-array-data v11, :array_69
    :try_end_69
    .catchall {:try_start_69 .. :try_end_69} :catchall_1

    :try_start_6a
    invoke-static {v6, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    move-object/from16 v6, v42

    .end local v42    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v6, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v6, v3, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v3

    if-eqz v3, :cond_2f

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v3

    goto :goto_21

    :cond_2f
    const/4 v3, 0x0

    :goto_21
    instance-of v11, v3, Ljava/lang/String;

    if-eqz v11, :cond_30

    check-cast v3, Ljava/lang/String;

    goto :goto_22

    :cond_30
    const/4 v3, 0x0

    .line 753
    .end local v6    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v41    # "$i$a$-mapNotNull-ManifestEditor$edit$acts$4":I
    :goto_22
    if-eqz v3, :cond_31

    .line 755
    .local v3, "it$iv$iv":Ljava/lang/Object;
    const/4 v6, 0x0

    .line 753
    .local v6, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    invoke-interface {v10, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 754
    .end local v3    # "it$iv$iv":Ljava/lang/Object;
    .end local v6    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    .end local v38    # "element$iv$iv":Ljava/lang/Object;
    .end local v40    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    :cond_31
    move-object/from16 v3, v43

    move/from16 v6, v44

    move-object/from16 v11, v45

    .end local v37    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_20

    .line 756
    .end local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v44    # "$i$f$mapNotNull":I
    .end local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v3, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v6, "$i$f$mapNotNull":I
    .restart local v11    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    :cond_32
    move-object/from16 v43, v3

    move/from16 v44, v6

    move-object/from16 v45, v11

    .line 757
    .end local v3    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v6    # "$i$f$mapNotNull":I
    .end local v11    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v13    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$i$f$forEach":I
    .restart local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .restart local v44    # "$i$f$mapNotNull":I
    .restart local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    nop

    .end local v10    # "destination$iv$iv":Ljava/util/Collection;
    .end local v12    # "$i$f$mapNotNullTo":I
    .end local v45    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    move-object v3, v10

    check-cast v3, Ljava/util/List;

    .line 745
    nop

    .line 367
    .end local v43    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v44    # "$i$f$mapNotNull":I
    nop

    .line 366
    nop

    .line 368
    .local v3, "acts":Ljava/util/List;
    invoke-virtual {v8}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    .local v6, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 758
    .local v10, "$i$f$filter":I
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    check-cast v11, Ljava/util/Collection;

    .local v11, "destination$iv$iv":Ljava/util/Collection;
    move-object v12, v6

    .local v12, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 759
    .local v13, "$i$f$filterTo":I
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_23
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_34

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    .local v15, "element$iv$iv":Ljava/lang/Object;
    move-object/from16 v37, v15

    check-cast v37, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    .local v37, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v38, 0x0

    .line 368
    .local v38, "$i$a$-filter-ManifestEditor$edit$cats$3":I
    move-object/from16 v40, v6

    .end local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .local v40, "$this$filter$iv":Ljava/lang/Iterable;
    invoke-virtual/range {v37 .. v37}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getName()Ljava/lang/String;

    move-result-object v6
    :try_end_6a
    .catchall {:try_start_6a .. :try_end_6a} :catchall_0

    move/from16 v41, v10

    move-object/from16 v42, v12

    const/16 v10, 0x8

    .end local v10    # "$i$f$filter":I
    .end local v12    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .local v41, "$i$f$filter":I
    .local v42, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    :try_start_6b
    new-array v12, v10, [B

    fill-array-data v12, :array_6a

    move/from16 v43, v13

    const/16 v10, 0x8

    .end local v13    # "$i$f$filterTo":I
    .local v43, "$i$f$filterTo":I
    new-array v13, v10, [B

    fill-array-data v13, :array_6b
    :try_end_6b
    .catchall {:try_start_6b .. :try_end_6b} :catchall_1

    :try_start_6c
    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v6, v10}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    .line 759
    .end local v37    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v38    # "$i$a$-filter-ManifestEditor$edit$cats$3":I
    if-eqz v6, :cond_33

    invoke-interface {v11, v15}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_33
    move-object/from16 v6, v40

    move/from16 v10, v41

    move-object/from16 v12, v42

    move/from16 v13, v43

    goto :goto_23

    .line 760
    .end local v15    # "element$iv$iv":Ljava/lang/Object;
    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    .end local v42    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v43    # "$i$f$filterTo":I
    .restart local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v10    # "$i$f$filter":I
    .restart local v12    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .restart local v13    # "$i$f$filterTo":I
    :cond_34
    move-object/from16 v40, v6

    move/from16 v41, v10

    move-object/from16 v42, v12

    move/from16 v43, v13

    .end local v6    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$filter":I
    .end local v11    # "destination$iv$iv":Ljava/util/Collection;
    .end local v12    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v13    # "$i$f$filterTo":I
    .restart local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .restart local v41    # "$i$f$filter":I
    move-object v6, v11

    check-cast v6, Ljava/util/List;

    .line 758
    nop

    .end local v40    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v41    # "$i$f$filter":I
    check-cast v6, Ljava/lang/Iterable;

    .line 369
    nop

    .local v6, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 761
    .local v10, "$i$f$mapNotNull":I
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    check-cast v11, Ljava/util/Collection;

    .restart local v11    # "destination$iv$iv":Ljava/util/Collection;
    move-object v12, v6

    .local v12, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    const/4 v13, 0x0

    .line 769
    .local v13, "$i$f$mapNotNullTo":I
    move-object v14, v12

    .local v14, "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 770
    .local v15, "$i$f$forEach":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v37

    :goto_24
    invoke-interface/range {v37 .. v37}, Ljava/util/Iterator;->hasNext()Z

    move-result v38

    if-eqz v38, :cond_38

    invoke-interface/range {v37 .. v37}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v38

    .local v38, "element$iv$iv$iv":Ljava/lang/Object;
    move-object/from16 v40, v38

    .local v40, "element$iv$iv":Ljava/lang/Object;
    const/16 v41, 0x0

    .line 769
    .local v41, "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    move-object/from16 v42, v40

    check-cast v42, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    :try_end_6c
    .catchall {:try_start_6c .. :try_end_6c} :catchall_0

    move-object/from16 v43, v42

    .local v43, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v42, 0x0

    .line 369
    .local v42, "$i$a$-mapNotNull-ManifestEditor$edit$cats$4":I
    move-object/from16 v44, v6

    move/from16 v45, v10

    const/4 v6, 0x4

    .end local v6    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapNotNull":I
    .local v44, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v45, "$i$f$mapNotNull":I
    :try_start_6d
    new-array v10, v6, [B

    fill-array-data v10, :array_6c

    move-object/from16 v46, v12

    const/16 v6, 0x8

    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v46, "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    new-array v12, v6, [B

    fill-array-data v12, :array_6d
    :try_end_6d
    .catchall {:try_start_6d .. :try_end_6d} :catchall_1

    :try_start_6e
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v10, v43

    .end local v43    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v10, "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v10, v6, v9}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->attr(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-result-object v6

    if-eqz v6, :cond_35

    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;->getValue()Ljava/lang/Object;

    move-result-object v6

    goto :goto_25

    :cond_35
    const/4 v6, 0x0

    :goto_25
    instance-of v12, v6, Ljava/lang/String;

    if-eqz v12, :cond_36

    check-cast v6, Ljava/lang/String;

    goto :goto_26

    :cond_36
    const/4 v6, 0x0

    .line 769
    .end local v10    # "it":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v42    # "$i$a$-mapNotNull-ManifestEditor$edit$cats$4":I
    :goto_26
    if-eqz v6, :cond_37

    .line 771
    .local v6, "it$iv$iv":Ljava/lang/Object;
    const/4 v10, 0x0

    .line 769
    .local v10, "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    invoke-interface {v11, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 770
    .end local v6    # "it$iv$iv":Ljava/lang/Object;
    .end local v10    # "$i$a$-let-CollectionsKt___CollectionsKt$mapNotNullTo$1$1$iv$iv":I
    .end local v40    # "element$iv$iv":Ljava/lang/Object;
    .end local v41    # "$i$a$-forEach-CollectionsKt___CollectionsKt$mapNotNullTo$1$iv$iv":I
    :cond_37
    move-object/from16 v6, v44

    move/from16 v10, v45

    move-object/from16 v12, v46

    .end local v38    # "element$iv$iv$iv":Ljava/lang/Object;
    goto :goto_24

    .line 772
    .end local v44    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v45    # "$i$f$mapNotNull":I
    .end local v46    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .local v6, "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .local v10, "$i$f$mapNotNull":I
    .restart local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    :cond_38
    move-object/from16 v44, v6

    move/from16 v45, v10

    move-object/from16 v46, v12

    .line 773
    .end local v6    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$mapNotNull":I
    .end local v12    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    .end local v14    # "$this$forEach$iv$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$forEach":I
    .restart local v44    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .restart local v45    # "$i$f$mapNotNull":I
    .restart local v46    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    nop

    .end local v11    # "destination$iv$iv":Ljava/util/Collection;
    .end local v13    # "$i$f$mapNotNullTo":I
    .end local v46    # "$this$mapNotNullTo$iv$iv":Ljava/lang/Iterable;
    move-object v6, v11

    check-cast v6, Ljava/util/List;

    .line 761
    nop

    .line 369
    .end local v44    # "$this$mapNotNull$iv":Ljava/lang/Iterable;
    .end local v45    # "$i$f$mapNotNull":I
    nop

    .line 368
    nop

    .line 370
    .local v6, "cats":Ljava/util/List;
    invoke-interface {v3, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_39

    invoke-interface {v6, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_39

    .line 371
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10, v8}, Ljava/util/List;->remove(Ljava/lang/Object;)Z
    :try_end_6e
    .catchall {:try_start_6e .. :try_end_6e} :catchall_0

    move-object/from16 v3, v18

    move-object/from16 v6, v39

    goto/16 :goto_1e

    .line 370
    :cond_39
    move-object/from16 v3, v18

    move-object/from16 v6, v39

    goto/16 :goto_1e

    .line 365
    .end local v6    # "cats":Ljava/util/List;
    .end local v8    # "f":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "filters":Ljava/util/List;
    .local v3, "filters":Ljava/util/List;
    :cond_3a
    move-object/from16 v18, v3

    .end local v3    # "filters":Ljava/util/List;
    .restart local v18    # "filters":Ljava/util/List;
    move-object/from16 v3, v36

    goto/16 :goto_1c

    .line 380
    .end local v4    # "act":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v18    # "filters":Ljava/util/List;
    :cond_3b
    const/16 v3, 0x8

    :try_start_6f
    new-array v4, v3, [B

    fill-array-data v4, :array_6e

    const/16 v3, 0x8

    new-array v6, v3, [B

    fill-array-data v6, :array_6f
    :try_end_6f
    .catchall {:try_start_6f .. :try_end_6f} :catchall_1

    :try_start_70
    invoke-static {v4, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-virtual {v2, v4, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 381
    .local v3, "gate":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v6, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_70
    .catchall {:try_start_70 .. :try_end_70} :catchall_0

    const/4 v8, 0x4

    :try_start_71
    new-array v10, v8, [B

    fill-array-data v10, :array_70

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_71
    :try_end_71
    .catchall {:try_start_71 .. :try_end_71} :catchall_1

    :try_start_72
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_72
    .catchall {:try_start_72 .. :try_end_72} :catchall_0

    const/4 v8, 0x4

    :try_start_73
    new-array v10, v8, [B

    fill-array-data v10, :array_72

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_73
    :try_end_73
    .catchall {:try_start_73 .. :try_end_73} :catchall_1

    :try_start_74
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_74
    .catchall {:try_start_74 .. :try_end_74} :catchall_0

    const/4 v14, 0x3

    .line 382
    const/4 v8, 0x7

    :try_start_75
    new-array v10, v8, [B

    fill-array-data v10, :array_74

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_75
    :try_end_75
    .catchall {:try_start_75 .. :try_end_75} :catchall_1

    :try_start_76
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v15

    .line 381
    move-object v10, v6

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 383
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v6, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_76
    .catchall {:try_start_76 .. :try_end_76} :catchall_0

    const/16 v8, 0x8

    :try_start_77
    new-array v10, v8, [B

    fill-array-data v10, :array_76

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_77
    :try_end_77
    .catchall {:try_start_77 .. :try_end_77} :catchall_1

    :try_start_78
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_78
    .catchall {:try_start_78 .. :try_end_78} :catchall_0

    const/16 v8, 0x8

    :try_start_79
    new-array v10, v8, [B

    fill-array-data v10, :array_78

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_79
    :try_end_79
    .catchall {:try_start_79 .. :try_end_79} :catchall_1

    :try_start_7a
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v8, 0x1

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v6

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_7a
    .catchall {:try_start_7a .. :try_end_7a} :catchall_0

    .line 384
    const/16 v4, 0xd

    :try_start_7b
    new-array v4, v4, [B

    fill-array-data v4, :array_7a

    const/16 v6, 0x8

    new-array v8, v6, [B

    fill-array-data v8, :array_7b
    :try_end_7b
    .catchall {:try_start_7b .. :try_end_7b} :catchall_1

    :try_start_7c
    invoke-static {v4, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v6, 0x0

    invoke-virtual {v3, v6, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v4

    .line 385
    .local v4, "gf":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v6

    invoke-direct {v1, v9, v5}, Lcom/softworks/ytlite/patcher/ManifestEditor;->actionNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v8

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 386
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v6

    invoke-direct {v1, v9, v7}, Lcom/softworks/ytlite/patcher/ManifestEditor;->categoryNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v8

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 387
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v6
    :try_end_7c
    .catchall {:try_start_7c .. :try_end_7c} :catchall_0

    const/16 v8, 0x1f

    :try_start_7d
    new-array v8, v8, [B

    fill-array-data v8, :array_7c

    const/16 v10, 0x8

    new-array v11, v10, [B

    fill-array-data v11, :array_7d
    :try_end_7d
    .catchall {:try_start_7d .. :try_end_7d} :catchall_1

    :try_start_7e
    invoke-static {v8, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v9, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->categoryNode(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v8

    invoke-interface {v6, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_7e
    .catchall {:try_start_7e .. :try_end_7e} :catchall_0

    .line 392
    const/16 v6, 0x8

    :try_start_7f
    new-array v8, v6, [B

    fill-array-data v8, :array_7e

    const/16 v6, 0x8

    new-array v10, v6, [B

    fill-array-data v10, :array_7f
    :try_end_7f
    .catchall {:try_start_7f .. :try_end_7f} :catchall_1

    :try_start_80
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v6

    .line 393
    .local v6, "perm":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_80
    .catchall {:try_start_80 .. :try_end_80} :catchall_0

    const/4 v10, 0x4

    :try_start_81
    new-array v11, v10, [B

    fill-array-data v11, :array_80

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_81
    :try_end_81
    .catchall {:try_start_81 .. :try_end_81} :catchall_1

    :try_start_82
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_82
    .catchall {:try_start_82 .. :try_end_82} :catchall_0

    const/4 v10, 0x4

    :try_start_83
    new-array v11, v10, [B

    fill-array-data v11, :array_82

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_83
    :try_end_83
    .catchall {:try_start_83 .. :try_end_83} :catchall_1

    :try_start_84
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_84
    .catchall {:try_start_84 .. :try_end_84} :catchall_0

    .line 394
    const/4 v10, 0x7

    :try_start_85
    new-array v11, v10, [B

    fill-array-data v11, :array_84

    const/16 v10, 0x8

    new-array v14, v10, [B

    fill-array-data v14, :array_85
    :try_end_85
    .catchall {:try_start_85 .. :try_end_85} :catchall_1

    :try_start_86
    invoke-static {v11, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v18

    .line 393
    move-object v10, v15

    move-object v11, v9

    const/4 v14, 0x3

    move-object/from16 v16, v3

    move-object v3, v15

    .end local v3    # "gate":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v16, "gate":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object/from16 v15, v18

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 395
    invoke-virtual {v6}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v3

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_86
    .catchall {:try_start_86 .. :try_end_86} :catchall_0

    const/16 v10, 0x8

    :try_start_87
    new-array v11, v10, [B

    fill-array-data v11, :array_86

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_87
    :try_end_87
    .catchall {:try_start_87 .. :try_end_87} :catchall_1

    :try_start_88
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_88
    .catchall {:try_start_88 .. :try_end_88} :catchall_0

    const/16 v10, 0x8

    :try_start_89
    new-array v11, v10, [B

    fill-array-data v11, :array_88

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_89
    :try_end_89
    .catchall {:try_start_89 .. :try_end_89} :catchall_1

    :try_start_8a
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_8a
    .catchall {:try_start_8a .. :try_end_8a} :catchall_0

    .line 396
    const/16 v3, 0x9

    :try_start_8b
    new-array v3, v3, [B

    fill-array-data v3, :array_8a

    const/16 v8, 0x8

    new-array v10, v8, [B

    fill-array-data v10, :array_8b
    :try_end_8b
    .catchall {:try_start_8b .. :try_end_8b} :catchall_1

    :try_start_8c
    invoke-static {v3, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x0

    invoke-virtual {v6, v8, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 397
    .local v3, "pmeta":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_8c
    .catchall {:try_start_8c .. :try_end_8c} :catchall_0

    const/4 v10, 0x4

    :try_start_8d
    new-array v11, v10, [B

    fill-array-data v11, :array_8c

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_8d
    :try_end_8d
    .catchall {:try_start_8d .. :try_end_8d} :catchall_1

    :try_start_8e
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_8e
    .catchall {:try_start_8e .. :try_end_8e} :catchall_0

    const/4 v10, 0x4

    :try_start_8f
    new-array v11, v10, [B

    fill-array-data v11, :array_8e

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_8f
    :try_end_8f
    .catchall {:try_start_8f .. :try_end_8f} :catchall_1

    :try_start_90
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_90
    .catchall {:try_start_90 .. :try_end_90} :catchall_0

    .line 398
    const/16 v10, 0x8

    :try_start_91
    new-array v11, v10, [B

    fill-array-data v11, :array_90

    const/16 v10, 0x8

    new-array v14, v10, [B

    fill-array-data v14, :array_91
    :try_end_91
    .catchall {:try_start_91 .. :try_end_91} :catchall_1

    :try_start_92
    invoke-static {v11, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v27

    .line 397
    move-object v10, v15

    move-object v11, v9

    const/4 v14, 0x3

    move-object/from16 v18, v4

    move-object v4, v15

    .end local v4    # "gf":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v18, "gf":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object/from16 v15, v27

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 399
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_92
    .catchall {:try_start_92 .. :try_end_92} :catchall_0

    const/4 v10, 0x5

    :try_start_93
    new-array v11, v10, [B

    fill-array-data v11, :array_92

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_93
    :try_end_93
    .catchall {:try_start_93 .. :try_end_93} :catchall_1

    :try_start_94
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_94
    .catchall {:try_start_94 .. :try_end_94} :catchall_0

    const/4 v10, 0x5

    :try_start_95
    new-array v10, v10, [B

    fill-array-data v10, :array_94

    const/16 v11, 0x8

    new-array v13, v11, [B

    fill-array-data v13, :array_95
    :try_end_95
    .catchall {:try_start_95 .. :try_end_95} :catchall_1

    :try_start_96
    invoke-static {v10, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/4 v14, 0x3

    .line 400
    nop

    .line 399
    move-object v10, v8

    move-object v11, v9

    move-object/from16 v15, v35

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_96
    .catchall {:try_start_96 .. :try_end_96} :catchall_0

    .line 406
    const/16 v4, 0x8

    :try_start_97
    new-array v8, v4, [B

    fill-array-data v8, :array_96

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_97
    :try_end_97
    .catchall {:try_start_97 .. :try_end_97} :catchall_1

    :try_start_98
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v4

    .line 407
    .local v4, "signIn":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_98
    .catchall {:try_start_98 .. :try_end_98} :catchall_0

    const/4 v10, 0x4

    :try_start_99
    new-array v11, v10, [B

    fill-array-data v11, :array_98

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_99
    :try_end_99
    .catchall {:try_start_99 .. :try_end_99} :catchall_1

    :try_start_9a
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_9a
    .catchall {:try_start_9a .. :try_end_9a} :catchall_0

    const/4 v10, 0x4

    :try_start_9b
    new-array v11, v10, [B

    fill-array-data v11, :array_9a

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_9b
    :try_end_9b
    .catchall {:try_start_9b .. :try_end_9b} :catchall_1

    :try_start_9c
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_9c
    .catchall {:try_start_9c .. :try_end_9c} :catchall_0

    .line 408
    const/4 v10, 0x7

    :try_start_9d
    new-array v11, v10, [B

    fill-array-data v11, :array_9c

    const/16 v10, 0x8

    new-array v14, v10, [B

    fill-array-data v14, :array_9d
    :try_end_9d
    .catchall {:try_start_9d .. :try_end_9d} :catchall_1

    :try_start_9e
    invoke-static {v11, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v36

    .line 407
    move-object v10, v15

    move-object v11, v9

    const/4 v14, 0x3

    move-object/from16 v27, v3

    move-object v3, v15

    .end local v3    # "pmeta":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v27, "pmeta":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object/from16 v15, v36

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 409
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v3

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_9e
    .catchall {:try_start_9e .. :try_end_9e} :catchall_0

    const/16 v10, 0x8

    :try_start_9f
    new-array v11, v10, [B

    fill-array-data v11, :array_9e

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_9f
    :try_end_9f
    .catchall {:try_start_9f .. :try_end_9f} :catchall_1

    :try_start_a0
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_a0
    .catchall {:try_start_a0 .. :try_end_a0} :catchall_0

    const/16 v10, 0x8

    :try_start_a1
    new-array v11, v10, [B

    fill-array-data v11, :array_a0

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_a1
    :try_end_a1
    .catchall {:try_start_a1 .. :try_end_a1} :catchall_1

    :try_start_a2
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_a2
    .catchall {:try_start_a2 .. :try_end_a2} :catchall_0

    .line 412
    const/4 v3, 0x7

    :try_start_a3
    new-array v3, v3, [B

    fill-array-data v3, :array_a2

    const/16 v8, 0x8

    new-array v10, v8, [B

    fill-array-data v10, :array_a3
    :try_end_a3
    .catchall {:try_start_a3 .. :try_end_a3} :catchall_1

    :try_start_a4
    invoke-static {v3, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 413
    .local v3, "service":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_a4
    .catchall {:try_start_a4 .. :try_end_a4} :catchall_0

    const/4 v10, 0x4

    :try_start_a5
    new-array v11, v10, [B

    fill-array-data v11, :array_a4

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_a5
    :try_end_a5
    .catchall {:try_start_a5 .. :try_end_a5} :catchall_1

    :try_start_a6
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_a6
    .catchall {:try_start_a6 .. :try_end_a6} :catchall_0

    const/4 v10, 0x4

    :try_start_a7
    new-array v11, v10, [B

    fill-array-data v11, :array_a6

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_a7
    :try_end_a7
    .catchall {:try_start_a7 .. :try_end_a7} :catchall_1

    :try_start_a8
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_a8
    .catchall {:try_start_a8 .. :try_end_a8} :catchall_0

    .line 414
    const/16 v11, 0x16

    :try_start_a9
    new-array v10, v11, [B

    fill-array-data v10, :array_a8

    const/16 v11, 0x8

    new-array v14, v11, [B

    fill-array-data v14, :array_a9
    :try_end_a9
    .catchall {:try_start_a9 .. :try_end_a9} :catchall_1

    :try_start_aa
    invoke-static {v10, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v37

    .line 413
    move-object v10, v15

    const/16 v14, 0x16

    move-object v11, v9

    move-object/from16 v31, v4

    move v4, v14

    const/4 v14, 0x3

    .end local v4    # "signIn":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v31, "signIn":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object v4, v15

    move-object/from16 v15, v37

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 415
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_aa
    .catchall {:try_start_aa .. :try_end_aa} :catchall_0

    const/16 v10, 0x8

    :try_start_ab
    new-array v11, v10, [B

    fill-array-data v11, :array_aa

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_ab
    :try_end_ab
    .catchall {:try_start_ab .. :try_end_ab} :catchall_1

    :try_start_ac
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_ac
    .catchall {:try_start_ac .. :try_end_ac} :catchall_0

    const/16 v10, 0x8

    :try_start_ad
    new-array v11, v10, [B

    fill-array-data v11, :array_ac

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_ad
    :try_end_ad
    .catchall {:try_start_ad .. :try_end_ad} :catchall_1

    :try_start_ae
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 422
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_ae
    .catchall {:try_start_ae .. :try_end_ae} :catchall_0

    const/16 v10, 0x15

    :try_start_af
    new-array v11, v10, [B

    fill-array-data v11, :array_ae

    const/16 v12, 0x8

    new-array v13, v12, [B

    fill-array-data v13, :array_af
    :try_end_af
    .catchall {:try_start_af .. :try_end_af} :catchall_1

    :try_start_b0
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_b0
    .catchall {:try_start_b0 .. :try_end_b0} :catchall_0

    :try_start_b1
    new-array v10, v10, [B

    fill-array-data v10, :array_b0

    const/16 v11, 0x8

    new-array v13, v11, [B

    fill-array-data v13, :array_b1
    :try_end_b1
    .catchall {:try_start_b1 .. :try_end_b1} :catchall_1

    :try_start_b2
    invoke-static {v10, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x11

    .line 423
    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    .line 422
    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 424
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_b2
    .catchall {:try_start_b2 .. :try_end_b2} :catchall_0

    const/16 v10, 0xc

    :try_start_b3
    new-array v11, v10, [B

    fill-array-data v11, :array_b2

    const/16 v12, 0x8

    new-array v13, v12, [B

    fill-array-data v13, :array_b3
    :try_end_b3
    .catchall {:try_start_b3 .. :try_end_b3} :catchall_1

    :try_start_b4
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_b4
    .catchall {:try_start_b4 .. :try_end_b4} :catchall_0

    :try_start_b5
    new-array v10, v10, [B

    fill-array-data v10, :array_b4

    const/16 v11, 0x8

    new-array v13, v11, [B

    fill-array-data v13, :array_b5
    :try_end_b5
    .catchall {:try_start_b5 .. :try_end_b5} :catchall_1

    :try_start_b6
    invoke-static {v10, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_b6
    .catchall {:try_start_b6 .. :try_end_b6} :catchall_0

    .line 426
    const/16 v4, 0x8

    :try_start_b7
    new-array v8, v4, [B

    fill-array-data v8, :array_b6

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_b7
    :try_end_b7
    .catchall {:try_start_b7 .. :try_end_b7} :catchall_1

    :try_start_b8
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v4

    .line 427
    .local v4, "receiver1":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_b8
    .catchall {:try_start_b8 .. :try_end_b8} :catchall_0

    const/4 v10, 0x4

    :try_start_b9
    new-array v11, v10, [B

    fill-array-data v11, :array_b8

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_b9
    :try_end_b9
    .catchall {:try_start_b9 .. :try_end_b9} :catchall_1

    :try_start_ba
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_ba
    .catchall {:try_start_ba .. :try_end_ba} :catchall_0

    const/4 v10, 0x4

    :try_start_bb
    new-array v11, v10, [B

    fill-array-data v11, :array_ba

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_bb
    :try_end_bb
    .catchall {:try_start_bb .. :try_end_bb} :catchall_1

    :try_start_bc
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_bc
    .catchall {:try_start_bc .. :try_end_bc} :catchall_0

    .line 428
    const/16 v10, 0x16

    :try_start_bd
    new-array v11, v10, [B

    fill-array-data v11, :array_bc

    const/16 v10, 0x8

    new-array v14, v10, [B

    fill-array-data v14, :array_bd
    :try_end_bd
    .catchall {:try_start_bd .. :try_end_bd} :catchall_1

    :try_start_be
    invoke-static {v11, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v38

    .line 427
    move-object v10, v15

    move-object v11, v9

    const/4 v14, 0x3

    move-object/from16 v37, v3

    move-object v3, v15

    .end local v3    # "service":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v37, "service":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object/from16 v15, v38

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 429
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v3

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_be
    .catchall {:try_start_be .. :try_end_be} :catchall_0

    const/16 v10, 0x8

    :try_start_bf
    new-array v11, v10, [B

    fill-array-data v11, :array_be

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_bf
    :try_end_bf
    .catchall {:try_start_bf .. :try_end_bf} :catchall_1

    :try_start_c0
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_c0
    .catchall {:try_start_c0 .. :try_end_c0} :catchall_0

    const/16 v10, 0x8

    :try_start_c1
    new-array v11, v10, [B

    fill-array-data v11, :array_c0

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_c1
    :try_end_c1
    .catchall {:try_start_c1 .. :try_end_c1} :catchall_1

    :try_start_c2
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x0

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 430
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v3

    const/4 v8, 0x1

    new-array v10, v8, [Ljava/lang/String;
    :try_end_c2
    .catchall {:try_start_c2 .. :try_end_c2} :catchall_0

    const/16 v8, 0x8

    :try_start_c3
    new-array v11, v8, [B

    fill-array-data v11, :array_c2

    const/16 v8, 0x8

    new-array v12, v8, [B

    fill-array-data v12, :array_c3
    :try_end_c3
    .catchall {:try_start_c3 .. :try_end_c3} :catchall_1

    :try_start_c4
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    const/4 v11, 0x0

    aput-object v8, v10, v11

    invoke-direct {v1, v9, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intentFilter(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v8

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_c4
    .catchall {:try_start_c4 .. :try_end_c4} :catchall_0

    .line 432
    const/16 v3, 0x8

    :try_start_c5
    new-array v8, v3, [B

    fill-array-data v8, :array_c4

    const/16 v3, 0x8

    new-array v10, v3, [B

    fill-array-data v10, :array_c5
    :try_end_c5
    .catchall {:try_start_c5 .. :try_end_c5} :catchall_1

    :try_start_c6
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    .line 433
    .local v3, "receiver2":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v8

    new-instance v15, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_c6
    .catchall {:try_start_c6 .. :try_end_c6} :catchall_0

    const/4 v10, 0x4

    :try_start_c7
    new-array v11, v10, [B

    fill-array-data v11, :array_c6

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_c7
    :try_end_c7
    .catchall {:try_start_c7 .. :try_end_c7} :catchall_1

    :try_start_c8
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_c8
    .catchall {:try_start_c8 .. :try_end_c8} :catchall_0

    const/4 v10, 0x4

    :try_start_c9
    new-array v11, v10, [B

    fill-array-data v11, :array_c8

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_c9
    :try_end_c9
    .catchall {:try_start_c9 .. :try_end_c9} :catchall_1

    :try_start_ca
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_ca
    .catchall {:try_start_ca .. :try_end_ca} :catchall_0

    .line 434
    const/16 v10, 0x16

    :try_start_cb
    new-array v11, v10, [B

    fill-array-data v11, :array_ca

    const/16 v10, 0x8

    new-array v14, v10, [B

    fill-array-data v14, :array_cb
    :try_end_cb
    .catchall {:try_start_cb .. :try_end_cb} :catchall_1

    :try_start_cc
    invoke-static {v11, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v39

    .line 433
    move-object v10, v15

    move-object v11, v9

    const/4 v14, 0x3

    move-object/from16 v38, v4

    move-object v4, v15

    .end local v4    # "receiver1":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v38, "receiver1":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object/from16 v15, v39

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v8, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 435
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    new-instance v8, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_cc
    .catchall {:try_start_cc .. :try_end_cc} :catchall_0

    const/16 v10, 0x8

    :try_start_cd
    new-array v11, v10, [B

    fill-array-data v11, :array_cc

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_cd
    :try_end_cd
    .catchall {:try_start_cd .. :try_end_cd} :catchall_1

    :try_start_ce
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_ce
    .catchall {:try_start_ce .. :try_end_ce} :catchall_0

    const/16 v10, 0x8

    :try_start_cf
    new-array v11, v10, [B

    fill-array-data v11, :array_ce

    const/16 v10, 0x8

    new-array v13, v10, [B

    fill-array-data v13, :array_cf
    :try_end_cf
    .catchall {:try_start_cf .. :try_end_cf} :catchall_1

    :try_start_d0
    invoke-static {v11, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v10, 0x1

    invoke-static {v10}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v8

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 436
    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v4

    .line 437
    const/4 v8, 0x3

    new-array v8, v8, [Ljava/lang/String;
    :try_end_d0
    .catchall {:try_start_d0 .. :try_end_d0} :catchall_0

    const/16 v10, 0x24

    :try_start_d1
    new-array v10, v10, [B

    fill-array-data v10, :array_d0

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_d1
    :try_end_d1
    .catchall {:try_start_d1 .. :try_end_d1} :catchall_1

    :try_start_d2
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    aput-object v10, v8, v11
    :try_end_d2
    .catchall {:try_start_d2 .. :try_end_d2} :catchall_0

    .line 438
    const/16 v10, 0x27

    :try_start_d3
    new-array v10, v10, [B

    fill-array-data v10, :array_d2

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_d3
    :try_end_d3
    .catchall {:try_start_d3 .. :try_end_d3} :catchall_1

    :try_start_d4
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x1

    aput-object v10, v8, v11
    :try_end_d4
    .catchall {:try_start_d4 .. :try_end_d4} :catchall_0

    .line 437
    nop

    .line 439
    const/16 v10, 0x22

    :try_start_d5
    new-array v10, v10, [B

    fill-array-data v10, :array_d4

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_d5
    :try_end_d5
    .catchall {:try_start_d5 .. :try_end_d5} :catchall_1

    :try_start_d6
    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x2

    aput-object v10, v8, v11

    .line 437
    nop

    .line 436
    invoke-direct {v1, v9, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intentFilter(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v8

    invoke-interface {v4, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_d6
    .catchall {:try_start_d6 .. :try_end_d6} :catchall_0

    .line 441
    const/16 v4, 0x8

    :try_start_d7
    new-array v8, v4, [B

    fill-array-data v8, :array_d6

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_d7
    :try_end_d7
    .catchall {:try_start_d7 .. :try_end_d7} :catchall_1

    :try_start_d8
    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {v2, v8, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->addChild(Ljava/lang/String;Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v4

    .line 442
    .local v4, "receiver3":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v15

    new-instance v14, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_d8
    .catchall {:try_start_d8 .. :try_end_d8} :catchall_0

    const/4 v10, 0x4

    :try_start_d9
    new-array v11, v10, [B

    fill-array-data v11, :array_d8

    const/16 v10, 0x8

    new-array v12, v10, [B

    fill-array-data v12, :array_d9
    :try_end_d9
    .catchall {:try_start_d9 .. :try_end_d9} :catchall_1

    :try_start_da
    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_da
    .catchall {:try_start_da .. :try_end_da} :catchall_0

    const/4 v10, 0x4

    :try_start_db
    new-array v10, v10, [B

    fill-array-data v10, :array_da

    const/16 v11, 0x8

    new-array v13, v11, [B

    fill-array-data v13, :array_db
    :try_end_db
    .catchall {:try_start_db .. :try_end_db} :catchall_1

    :try_start_dc
    invoke-static {v10, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v1, v10}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13
    :try_end_dc
    .catchall {:try_start_dc .. :try_end_dc} :catchall_0

    const/16 v22, 0x3

    .line 443
    const/16 v10, 0x16

    :try_start_dd
    new-array v10, v10, [B

    fill-array-data v10, :array_dc

    const/16 v11, 0x8

    new-array v8, v11, [B

    fill-array-data v8, :array_dd
    :try_end_dd
    .catchall {:try_start_dd .. :try_end_dd} :catchall_1

    :try_start_de
    invoke-static {v10, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    .line 442
    move-object v10, v14

    move-object v11, v9

    move-object/from16 v23, v2

    move-object v2, v14

    .end local v2    # "app":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v23, "app":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move/from16 v14, v22

    move-object/from16 v22, v3

    move-object v3, v15

    .end local v3    # "receiver2":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v22, "receiver2":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    move-object v15, v8

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 444
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v2

    new-instance v3, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    :try_end_de
    .catchall {:try_start_de .. :try_end_de} :catchall_0

    const/16 v8, 0x8

    :try_start_df
    new-array v10, v8, [B

    fill-array-data v10, :array_de

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_df
    :try_end_df
    .catchall {:try_start_df .. :try_end_df} :catchall_1

    :try_start_e0
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12
    :try_end_e0
    .catchall {:try_start_e0 .. :try_end_e0} :catchall_0

    const/16 v8, 0x8

    :try_start_e1
    new-array v10, v8, [B

    fill-array-data v10, :array_e0

    const/16 v8, 0x8

    new-array v11, v8, [B

    fill-array-data v11, :array_e1
    :try_end_e1
    .catchall {:try_start_e1 .. :try_end_e1} :catchall_1

    :try_start_e2
    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->resourceId(Ljava/lang/String;)I

    move-result v13

    const/16 v14, 0x12

    const/4 v8, 0x0

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v15

    move-object v10, v3

    move-object v11, v9

    invoke-direct/range {v10 .. v15}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 445
    invoke-virtual {v4}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v2

    const/4 v3, 0x1

    new-array v3, v3, [Ljava/lang/String;
    :try_end_e2
    .catchall {:try_start_e2 .. :try_end_e2} :catchall_0

    const/16 v8, 0x8

    :try_start_e3
    new-array v10, v8, [B

    fill-array-data v10, :array_e2

    const/16 v8, 0x8

    new-array v8, v8, [B

    fill-array-data v8, :array_e3
    :try_end_e3
    .catchall {:try_start_e3 .. :try_end_e3} :catchall_1

    :try_start_e4
    invoke-static {v10, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    const/4 v10, 0x0

    aput-object v8, v3, v10

    invoke-direct {v1, v9, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->intentFilter(Ljava/lang/String;[Ljava/lang/String;)Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 447
    invoke-virtual/range {v17 .. v17}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getNamespaces()Ljava/util/LinkedHashMap;

    move-result-object v2

    check-cast v2, Ljava/util/Map;

    invoke-virtual/range {v17 .. v17}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getResIdsByName()Ljava/util/HashMap;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    move-object/from16 v8, v34

    .end local v34    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v8, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-virtual {v1, v8, v2, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/util/Map;Ljava/util/Map;)[B

    move-result-object v3

    .end local v4    # "receiver3":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v5    # "launcherMain":Ljava/lang/String;
    .end local v6    # "perm":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v7    # "launcherCat":Ljava/lang/String;
    .end local v8    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v9    # "androidNs":Ljava/lang/String;
    .end local v16    # "gate":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v17    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .end local v18    # "gf":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v19    # "metaOrig":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v20    # "metaLauncher":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v21    # "fullOrig":Ljava/lang/String;
    .end local v22    # "receiver2":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v23    # "app":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v24    # "existing":Ljava/util/HashSet;
    .end local v27    # "pmeta":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v28    # "originalAppName":Ljava/lang/String;
    .end local v29    # "permissions":Ljava/util/List;
    .end local v30    # "appNameAttr":Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;
    .end local v31    # "signIn":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v32    # "pkgName":Ljava/lang/String;
    .end local v35    # "originalLauncher":Ljava/lang/String;
    .end local v37    # "service":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v38    # "receiver1":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    goto :goto_2a

    .line 304
    .local v6, "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .local v7, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v8, "permissions":Ljava/util/List;
    .restart local v9    # "androidNs":Ljava/lang/String;
    .restart local v24    # "existing":Ljava/util/HashSet;
    :cond_3c
    move-object/from16 v17, v6

    move-object/from16 v29, v8

    move-object v8, v7

    .end local v6    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .end local v7    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v8, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .restart local v17    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .restart local v29    # "permissions":Ljava/util/List;
    new-instance v2, Ljava/lang/IllegalArgumentException;
    :try_end_e4
    .catchall {:try_start_e4 .. :try_end_e4} :catchall_0

    const/16 v3, 0x10

    :try_start_e5
    new-array v3, v3, [B

    fill-array-data v3, :array_e4

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_e5
    :try_end_e5
    .catchall {:try_start_e5 .. :try_end_e5} :catchall_1

    :try_start_e6
    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .end local p1    # "data":[B
    throw v2
    :try_end_e6
    .catchall {:try_start_e6 .. :try_end_e6} :catchall_0

    .line 448
    .end local v8    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v9    # "androidNs":Ljava/lang/String;
    .end local v17    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .end local v24    # "existing":Ljava/util/HashSet;
    .end local v29    # "permissions":Ljava/util/List;
    .restart local p1    # "data":[B
    :catchall_0
    move-exception v0

    move-object v3, v0

    goto :goto_27

    :catchall_1
    move-exception v0

    move-object v2, v0

    move-object v3, v2

    :goto_27
    const/4 v2, 0x0

    goto :goto_29

    .line 268
    .restart local v6    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    :cond_3d
    move-object/from16 v17, v6

    const/4 v2, 0x0

    .end local v6    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .restart local v17    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    :try_start_e7
    new-instance v3, Ljava/lang/IllegalArgumentException;

    new-array v4, v8, [B

    fill-array-data v4, :array_e6

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_e7

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .end local p1    # "data":[B
    throw v3
    :try_end_e7
    .catchall {:try_start_e7 .. :try_end_e7} :catchall_2

    .line 448
    .end local v17    # "parsed":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .restart local p1    # "data":[B
    :catchall_2
    move-exception v0

    goto :goto_28

    :catchall_3
    move-exception v0

    const/4 v2, 0x0

    :goto_28
    move-object v3, v0

    .line 449
    .local v3, "t":Ljava/lang/Throwable;
    :goto_29
    sget-object v4, Lcom/softworks/ytlite/patcher/ManifestEditor;->TAG:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "manifest edit failed: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 450
    move-object v3, v2

    .line 266
    .end local v3    # "t":Ljava/lang/Throwable;
    :goto_2a
    return-object v3

    nop

    :array_0
    .array-data 1
        -0x8t
        -0x35t
        -0x50t
        -0x69t
    .end array-data

    :array_1
    .array-data 1
        -0x64t
        -0x56t
        -0x3ct
        -0xat
        0x22t
        -0x1at
        0x3ct
        0x6bt
    .end array-data

    :array_2
    .array-data 1
        -0x5ft
        0x6ct
        -0x24t
        0x19t
        -0x5at
        0x4ct
        0x51t
        0x37t
        -0x56t
        0x70t
        -0x33t
        0x4t
        -0x3t
        0x10t
        0x50t
        0x25t
        -0x59t
        0x7ct
        -0x26t
        0x6t
        -0xbt
        0x7t
        0x50t
        0x27t
        -0x5at
        0x75t
        -0x79t
        0x8t
        -0x14t
        0x8t
        0x51t
        0x36t
        -0x54t
        0x6bt
        -0x79t
        0x8t
        -0xet
        0x7t
        0xct
        0x2bt
        -0x60t
        0x7ct
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x37t
        0x18t
        -0x58t
        0x69t
        -0x64t
        0x63t
        0x7et
        0x44t
    .end array-data

    :array_4
    .array-data 1
        0x35t
        0x21t
        0x75t
        0xft
        0x6et
        -0x63t
        -0xdt
    .end array-data

    :array_5
    .array-data 1
        0x54t
        0x4ft
        0x11t
        0x7dt
        0x1t
        -0xct
        -0x69t
        0xft
    .end array-data

    :array_6
    .array-data 1
        -0x29t
        -0x54t
        0x20t
        -0x7at
        -0x21t
        -0x66t
        0x5bt
        0x38t
        -0x3at
        -0x59t
        0x36t
        -0x67t
        -0x27t
        -0x80t
        0x4ct
        0x7ft
        -0x27t
        -0x54t
        0x6at
        -0x59t
        -0x17t
        -0x60t
        0x6bt
        0x53t
        -0x5t
        -0x63t
        0x5t
        -0x48t
        -0xbt
        -0x5ft
        0x6bt
        0x49t
        -0x1ft
        -0x75t
        0xat
        -0x50t
        -0x1t
        -0x5ct
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x4at
        -0x3et
        0x44t
        -0xct
        -0x50t
        -0xdt
        0x3ft
        0x16t
    .end array-data

    :array_8
    .array-data 1
        0x10t
        -0xct
        -0x39t
        0x65t
        0x7dt
        -0x6et
        -0x6ft
        -0x6et
        0x1t
        -0x1t
        -0x2ft
        0x7at
        0x7bt
        -0x78t
        -0x7at
        -0x2bt
        0x1et
        -0xct
        -0x73t
        0x51t
        0x5dt
        -0x57t
        -0x50t
        -0x5t
        0x23t
        -0x2bt
        -0xat
        0x59t
        0x56t
        -0x5ct
        -0x5at
        -0x7t
        0x23t
        -0x34t
        -0x16t
        0x54t
        0x57t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x71t
        -0x66t
        -0x5dt
        0x17t
        0x12t
        -0x5t
        -0xbt
        -0x44t
    .end array-data

    :array_a
    .array-data 1
        0x7ft
        0x6at
        0x4dt
        0x17t
        -0x6ct
        0x6bt
        -0x75t
        0x5at
        0x6et
        0x61t
        0x5bt
        0x8t
        -0x6et
        0x71t
        -0x64t
        0x1dt
        0x71t
        0x6at
        0x7t
        0x23t
        -0x4ct
        0x50t
        -0x56t
        0x33t
        0x4ct
        0x4bt
        0x7ct
        0x2bt
        -0x41t
        0x5dt
        -0x44t
        0x31t
        0x4ct
        0x52t
        0x60t
        0x26t
        -0x42t
        0x5dt
        -0x55t
        0x35t
        0x4at
        0x45t
        0x76t
        0x36t
        -0x5et
        0x4ct
        -0x54t
    .end array-data

    :array_b
    .array-data 1
        0x1et
        0x4t
        0x29t
        0x65t
        -0x5t
        0x2t
        -0x11t
        0x74t
    .end array-data

    :array_c
    .array-data 1
        0x5bt
        0x30t
        0x39t
        -0x7et
        0x69t
        0x70t
        0x19t
        -0x7at
        0x4at
        0x3bt
        0x2ft
        -0x63t
        0x6ft
        0x6at
        0xet
        -0x3ft
        0x55t
        0x30t
        0x73t
        -0x59t
        0x47t
        0x52t
        0x38t
        -0x9t
        0x76t
        0x11t
        0x1et
        -0x45t
    .end array-data

    :array_d
    .array-data 1
        0x3at
        0x5et
        0x5dt
        -0x10t
        0x6t
        0x19t
        0x7dt
        -0x58t
    .end array-data

    :array_e
    .array-data 1
        -0x64t
        -0x41t
        0x7bt
        -0x33t
        0x70t
        -0x27t
        0x46t
        -0x9t
        -0x73t
        -0x4ct
        0x6dt
        -0x2et
        0x76t
        -0x3dt
        0x51t
        -0x50t
        -0x6et
        -0x41t
        0x31t
        -0xat
        0x51t
        -0x1ct
        0x67t
        -0x75t
        -0x4dt
        -0x6ct
        0x4bt
    .end array-data

    :array_f
    .array-data 1
        -0x3t
        -0x2ft
        0x1ft
        -0x41t
        0x1ft
        -0x50t
        0x22t
        -0x27t
    .end array-data

    :array_10
    .array-data 1
        -0x27t
        -0x67t
        -0x4ft
        0x23t
        0x26t
        0x23t
        0x6et
        -0x7ct
        -0x38t
        -0x6et
        -0x59t
        0x3ct
        0x20t
        0x39t
        0x79t
        -0x3dt
        -0x29t
        -0x67t
        -0x5t
        0x10t
        0xat
        0x9t
        0x4ft
        -0x7t
        -0x15t
        -0x58t
        -0x65t
        0x14t
        0x1dt
        0x1dt
        0x45t
        -0x8t
        -0xdt
        -0x58t
        -0x7at
        0x5t
        0x8t
        0x1et
        0x4ft
    .end array-data

    :array_11
    .array-data 1
        -0x48t
        -0x9t
        -0x2bt
        0x51t
        0x49t
        0x4at
        0xat
        -0x56t
    .end array-data

    :array_12
    .array-data 1
        0x27t
        -0x3t
        -0x1t
        0x31t
        -0x22t
        -0x35t
        -0x58t
        -0x69t
        0x36t
        -0xat
        -0x17t
        0x2et
        -0x28t
        -0x2ft
        -0x41t
        -0x30t
        0x29t
        -0x3t
        -0x4bt
        0x11t
        -0xct
        -0x1ft
        -0x77t
        -0x10t
        0x10t
        -0x2at
        -0x3ct
        0x1t
        -0x2t
        -0x13t
        -0x68t
        -0x1at
        0x5t
        -0x24t
        -0x2at
        0x13t
        -0x3t
        -0x19t
        -0x68t
        -0x4t
        0x2t
    .end array-data

    nop

    :array_13
    .array-data 1
        0x46t
        -0x6dt
        -0x65t
        0x43t
        -0x4ft
        -0x5et
        -0x34t
        -0x47t
    .end array-data

    :array_14
    .array-data 1
        0x71t
        0x38t
        0x66t
        -0x1bt
        -0x79t
        0x52t
        0x48t
        -0x78t
        0x60t
        0x33t
        0x70t
        -0x6t
        -0x7ft
        0x48t
        0x5ft
        -0x31t
        0x7ft
        0x38t
        0x2ct
        -0x3ct
        -0x55t
        0x73t
        0x69t
        -0x1et
        0x45t
        0x1at
        0x47t
        -0x38t
        -0x53t
        0x63t
        0x6dt
        -0x1bt
        0x44t
        0x9t
        0x43t
        -0x25t
        -0x57t
        0x69t
        0x61t
    .end array-data

    :array_15
    .array-data 1
        0x10t
        0x56t
        0x2t
        -0x69t
        -0x18t
        0x3bt
        0x2ct
        -0x5at
    .end array-data

    :array_16
    .array-data 1
        0x78t
        -0x5at
        -0x22t
        0x66t
        -0x3dt
        0x5bt
        -0x6dt
        -0x47t
        0x69t
        -0x53t
        -0x38t
        0x79t
        -0x3bt
        0x41t
        -0x7ct
        -0x2t
        0x76t
        -0x5at
        -0x6ct
        0x41t
        -0x1t
        0x77t
        -0x58t
        -0x2et
        0x41t
        -0x77t
        -0x7t
        0x40t
        -0xdt
        0x73t
        -0x45t
        -0x2at
        0x4bt
        -0x7bt
    .end array-data

    nop

    :array_17
    .array-data 1
        0x19t
        -0x38t
        -0x46t
        0x14t
        -0x54t
        0x32t
        -0x9t
        -0x69t
    .end array-data

    :array_18
    .array-data 1
        -0x6dt
        0x2ft
        -0x53t
        0x79t
        0x62t
        0x31t
        -0x1dt
        0x23t
        -0x7et
        0x24t
        -0x45t
        0x66t
        0x64t
        0x2bt
        -0xct
        0x64t
        -0x63t
        0x2ft
        -0x19t
        0x5bt
        0x42t
        0xbt
        -0x2dt
        0x52t
        -0x44t
        0xet
        -0x63t
        0x42t
        0x4bt
        0x11t
        -0x3ct
        0x4ct
        -0x5at
        0x8t
        -0x7at
        0x45t
        0x5et
    .end array-data

    nop

    :array_19
    .array-data 1
        -0xet
        0x41t
        -0x37t
        0xbt
        0xdt
        0x58t
        -0x79t
        0xdt
    .end array-data

    :array_1a
    .array-data 1
        0x5at
        0x24t
        0x2et
        0x34t
        -0x60t
        -0x34t
        0x30t
        0x43t
        0x4bt
        0x2ft
        0x38t
        0x2bt
        -0x5at
        -0x2at
        0x27t
        0x4t
        0x54t
        0x24t
        0x64t
        0x14t
        -0x76t
        -0xct
        0x1t
        0x28t
        0x68t
        0x1et
        0x15t
        0xft
        -0x78t
        -0x15t
        0x1bt
        0x3ft
        0x7et
        0x15t
        0x8t
        0x7t
        -0x65t
        -0xft
        0x11t
        0x3ft
        0x62t
        0x15t
        0x5t
        0x16t
        -0x65t
        -0x14t
        0x19t
        0x24t
        0x61t
        0xbt
        0x1et
        0xft
        -0x80t
        -0x15t
        0x7t
    .end array-data

    :array_1b
    .array-data 1
        0x3bt
        0x4at
        0x4at
        0x46t
        -0x31t
        -0x5bt
        0x54t
        0x6dt
    .end array-data

    :array_1c
    .array-data 1
        -0x1at
        0x70t
        0xdt
        -0x31t
        0x6at
        0x6bt
        0xat
        -0x5et
        -0x2t
        0x6at
        0x1bt
        -0x31t
        0x2et
        0x74t
        0x1t
    .end array-data

    :array_1d
    .array-data 1
        -0x6dt
        0x3t
        0x68t
        -0x44t
        0x47t
        0x1bt
        0x6ft
        -0x30t
    .end array-data

    :array_1e
    .array-data 1
        -0x3at
        0x40t
        -0x19t
        -0x3ft
    .end array-data

    :array_1f
    .array-data 1
        -0x58t
        0x21t
        -0x76t
        -0x5ct
        0x5at
        -0xdt
        0x37t
        0x73t
    .end array-data

    :array_20
    .array-data 1
        0x40t
        0x32t
        0x43t
        -0xat
        0x7ct
        -0x38t
        -0x17t
        0x1dt
        0x58t
        0x28t
        0x55t
        -0xat
        0x38t
        -0x29t
        -0x1et
    .end array-data

    :array_21
    .array-data 1
        0x35t
        0x41t
        0x26t
        -0x7bt
        0x51t
        -0x48t
        -0x74t
        0x6ft
    .end array-data

    :array_22
    .array-data 1
        -0x47t
        -0x7ct
        -0x5ct
        0x1dt
    .end array-data

    :array_23
    .array-data 1
        -0x29t
        -0x1bt
        -0x37t
        0x78t
        0x52t
        -0x6bt
        0x25t
        -0x10t
    .end array-data

    :array_24
    .array-data 1
        -0x3et
        -0x5ct
        0x4t
        0x52t
    .end array-data

    :array_25
    .array-data 1
        -0x54t
        -0x3bt
        0x69t
        0x37t
        -0x76t
        -0x60t
        0x9t
        0x4ct
    .end array-data

    :array_26
    .array-data 1
        -0x7dt
        0x12t
        0x75t
        0x7ct
        -0x32t
        -0x50t
        0x33t
        -0x2ft
        -0x75t
        0xdt
        0x6bt
    .end array-data

    :array_27
    .array-data 1
        -0x1et
        0x62t
        0x5t
        0x10t
        -0x59t
        -0x2dt
        0x52t
        -0x5bt
    .end array-data

    :array_28
    .array-data 1
        -0x6t
        0x70t
        0x3et
        -0x25t
    .end array-data

    :array_29
    .array-data 1
        -0x6ct
        0x11t
        0x53t
        -0x42t
        0x6ft
        -0x29t
        -0x47t
        0x16t
    .end array-data

    :array_2a
    .array-data 1
        -0x73t
        0x4ct
        0x7dt
        -0x6t
        0x5t
        0x6bt
        0x56t
    .end array-data

    :array_2b
    .array-data 1
        -0x3t
        0x2dt
        0x1et
        -0x6ft
        0x64t
        0xct
        0x33t
        0x16t
    .end array-data

    :array_2c
    .array-data 1
        0x11t
        -0x62t
        0xdt
        -0x40t
        -0x22t
        0x20t
        0x69t
        0x6ct
    .end array-data

    :array_2d
    .array-data 1
        -0x24t
        -0x66t
        -0x42t
        0xft
    .end array-data

    :array_2e
    .array-data 1
        -0x4et
        -0x5t
        -0x2dt
        0x6at
        -0x74t
        0x61t
        -0x66t
        0x57t
    .end array-data

    :array_2f
    .array-data 1
        0x6ct
        -0x39t
        0x19t
        -0x1t
        -0x1at
        -0x67t
        -0x18t
    .end array-data

    :array_30
    .array-data 1
        0x14t
        -0x2t
        0x37t
        -0x72t
        -0x2et
        -0x49t
        -0x74t
        0x29t
    .end array-data

    :array_31
    .array-data 1
        0x50t
        -0x17t
        -0x64t
        -0x3ft
    .end array-data

    :array_32
    .array-data 1
        0x3et
        -0x78t
        -0xft
        -0x5ct
        0x32t
        0x74t
        0x48t
        -0x59t
    .end array-data

    :array_33
    .array-data 1
        0x5at
        -0x2et
        -0x63t
        0x33t
    .end array-data

    :array_34
    .array-data 1
        0x34t
        -0x4dt
        -0x10t
        0x56t
        -0x5et
        -0x7t
        0x37t
        0x36t
    .end array-data

    :array_35
    .array-data 1
        -0x7et
        -0x1at
        -0x11t
        -0x43t
        0x51t
        -0x6ft
        -0x39t
    .end array-data

    :array_36
    .array-data 1
        -0x6t
        -0x21t
        -0x3ft
        -0x34t
        0x65t
        -0x41t
        -0x5dt
        -0x4et
    .end array-data

    :array_37
    .array-data 1
        -0x4dt
        0x58t
        -0x6at
        0x58t
        -0x2ct
        -0xdt
        -0x1dt
        0x27t
        -0x41t
    .end array-data

    nop

    :array_38
    .array-data 1
        -0x22t
        0x3dt
        -0x1et
        0x39t
        -0x7t
        -0x69t
        -0x7et
        0x53t
    .end array-data

    :array_39
    .array-data 1
        0x27t
        0x1at
        0x55t
        -0x3at
    .end array-data

    :array_3a
    .array-data 1
        0x49t
        0x7bt
        0x38t
        -0x5dt
        -0x12t
        -0x57t
        0x9t
        0x53t
    .end array-data

    :array_3b
    .array-data 1
        -0x55t
        0x19t
        0x48t
        -0x1dt
    .end array-data

    :array_3c
    .array-data 1
        -0x3bt
        0x78t
        0x25t
        -0x7at
        -0x28t
        -0x44t
        0x53t
        -0x5bt
    .end array-data

    :array_3d
    .array-data 1
        0x7et
        0x6ft
        -0xbt
        -0x71t
        0x17t
        -0xdt
        0x2at
        -0x57t
    .end array-data

    :array_3e
    .array-data 1
        0x6t
        0x56t
        -0x25t
        -0x2t
        0x23t
        -0x23t
        0x47t
        -0x67t
    .end array-data

    :array_3f
    .array-data 1
        0xat
        0x5dt
        -0xct
        0x28t
        0x4ft
    .end array-data

    nop

    :array_40
    .array-data 1
        0x7ct
        0x3ct
        -0x68t
        0x5dt
        0x2at
        0x3et
        0x2ct
        0x68t
    .end array-data

    :array_41
    .array-data 1
        0x14t
        0x6ft
        0x51t
        0x4ft
        0x73t
    .end array-data

    nop

    :array_42
    .array-data 1
        0x62t
        0xet
        0x3dt
        0x3at
        0x16t
        0x68t
        0x70t
        -0x50t
    .end array-data

    :array_43
    .array-data 1
        0x38t
        0x12t
        0x47t
        -0x1et
        0x6ft
        0x23t
        -0x43t
        0x3t
        0x30t
        0x12t
        0x57t
        -0xbt
        0x6et
        0x3et
        -0x9t
        0x4ct
        0x3at
        0x8t
        0x4at
        -0x1t
        0x6et
        0x64t
        -0x6ct
        0x6ct
        0x10t
        0x32t
    .end array-data

    nop

    :array_44
    .array-data 1
        0x59t
        0x7ct
        0x23t
        -0x70t
        0x0t
        0x4at
        -0x27t
        0x2dt
    .end array-data

    :array_45
    .array-data 1
        0x3at
        -0x4ct
        0x2bt
        -0x4bt
        0x15t
        -0x7et
        -0x43t
        -0x78t
        0x32t
        -0x4ct
        0x3bt
        -0x5et
        0x14t
        -0x61t
        -0x9t
        -0x3bt
        0x3at
        -0x52t
        0x2at
        -0x60t
        0x15t
        -0x67t
        -0x60t
        -0x78t
        0x17t
        -0x65t
        0x1at
        -0x77t
        0x39t
        -0x5dt
        -0x64t
        -0xct
    .end array-data

    :array_46
    .array-data 1
        0x5bt
        -0x26t
        0x4ft
        -0x39t
        0x7at
        -0x15t
        -0x27t
        -0x5at
    .end array-data

    :array_47
    .array-data 1
        -0x66t
        0x75t
        0x34t
        -0x4ft
        0x52t
        0x5et
        -0x77t
        -0x3ft
    .end array-data

    :array_48
    .array-data 1
        -0x5t
        0x16t
        0x40t
        -0x28t
        0x24t
        0x37t
        -0x3t
        -0x48t
    .end array-data

    :array_49
    .array-data 1
        -0x4t
        -0x13t
        0x43t
        0x62t
        0x46t
        0xet
        0x28t
        0x23t
        -0x4t
        -0x11t
        0x43t
        0x62t
        0x5at
    .end array-data

    nop

    :array_4a
    .array-data 1
        -0x6bt
        -0x7dt
        0x37t
        0x7t
        0x28t
        0x7at
        0x5t
        0x45t
    .end array-data

    :array_4b
    .array-data 1
        0x12t
        0x1dt
        0x72t
        0x29t
        0x4dt
        -0x69t
    .end array-data

    nop

    :array_4c
    .array-data 1
        0x73t
        0x7et
        0x6t
        0x40t
        0x22t
        -0x7t
        -0x57t
        -0x7bt
    .end array-data

    :array_4d
    .array-data 1
        -0x3at
        0x78t
        -0x40t
        -0x5dt
    .end array-data

    :array_4e
    .array-data 1
        -0x58t
        0x19t
        -0x53t
        -0x3at
        0x76t
        0x40t
        0x39t
        0x6t
    .end array-data

    :array_4f
    .array-data 1
        -0x18t
        -0x7at
        -0x4at
        0x79t
        -0x23t
        0x6bt
        0x16t
        -0x44t
    .end array-data

    :array_50
    .array-data 1
        -0x75t
        -0x19t
        -0x3et
        0x1ct
        -0x46t
        0x4t
        0x64t
        -0x3bt
    .end array-data

    :array_51
    .array-data 1
        -0x5dt
        -0x2at
        -0x51t
        0x47t
    .end array-data

    :array_52
    .array-data 1
        -0x33t
        -0x49t
        -0x3et
        0x22t
        0x5t
        0x50t
        -0x33t
        -0x2dt
    .end array-data

    :array_53
    .array-data 1
        -0xdt
        0x78t
        -0x12t
        0x2dt
    .end array-data

    :array_54
    .array-data 1
        -0x63t
        0x19t
        -0x7dt
        0x48t
        0x3et
        -0x5t
        -0x6ft
        0x66t
    .end array-data

    :array_55
    .array-data 1
        0x30t
        -0x53t
        0xet
        0x37t
        -0x6t
        -0x6t
        -0x41t
        0x34t
    .end array-data

    :array_56
    .array-data 1
        -0x16t
        0x77t
        -0x64t
        -0x29t
        0x59t
        -0xbt
        -0x58t
        0x5dt
        -0x1at
    .end array-data

    nop

    :array_57
    .array-data 1
        -0x79t
        0x12t
        -0x18t
        -0x4at
        0x74t
        -0x6ft
        -0x37t
        0x29t
    .end array-data

    :array_58
    .array-data 1
        0x58t
        -0x6bt
        -0xat
        -0xft
    .end array-data

    :array_59
    .array-data 1
        0x36t
        -0xct
        -0x65t
        -0x6ct
        -0x52t
        -0x42t
        0x7ft
        0x3t
    .end array-data

    :array_5a
    .array-data 1
        0x45t
        -0x59t
        0x3dt
        0x7at
    .end array-data

    :array_5b
    .array-data 1
        0x2bt
        -0x3at
        0x50t
        0x1ft
        -0x49t
        -0x80t
        0x60t
        0x45t
    .end array-data

    :array_5c
    .array-data 1
        -0x3ct
        -0x6dt
        0x37t
        -0x3at
        0xft
        -0x2ct
        -0x7ft
        -0xdt
    .end array-data

    :array_5d
    .array-data 1
        -0x44t
        -0x56t
        0x19t
        -0x49t
        0x3bt
        -0x6t
        -0x14t
        -0x3et
    .end array-data

    :array_5e
    .array-data 1
        -0x2bt
        0xdt
        0x59t
        -0x4dt
        -0xat
    .end array-data

    nop

    :array_5f
    .array-data 1
        -0x5dt
        0x6ct
        0x35t
        -0x3at
        -0x6dt
        0x2et
        0x79t
        0x2ct
    .end array-data

    :array_60
    .array-data 1
        0x39t
        0x12t
        -0x19t
        -0x5ct
        -0x3at
    .end array-data

    nop

    :array_61
    .array-data 1
        0x4ft
        0x73t
        -0x75t
        -0x2ft
        -0x5dt
        -0x3t
        0x53t
        -0x75t
    .end array-data

    :array_62
    .array-data 1
        0x57t
        0x4ct
        -0x4et
        0x4t
        -0x74t
        0x72t
        0x6dt
        -0x67t
    .end array-data

    :array_63
    .array-data 1
        0x36t
        0x2ft
        -0x3at
        0x6dt
        -0x6t
        0x1bt
        0x19t
        -0x20t
    .end array-data

    :array_64
    .array-data 1
        0x4dt
        -0x74t
        0x4bt
        0x7t
        -0xft
        -0x41t
        0x5bt
        0x52t
        0x4dt
        -0x72t
        0x4bt
        0x7t
        -0x13t
    .end array-data

    nop

    :array_65
    .array-data 1
        0x24t
        -0x1et
        0x3ft
        0x62t
        -0x61t
        -0x35t
        0x76t
        0x34t
    .end array-data

    :array_66
    .array-data 1
        -0x11t
        -0x2ct
        -0xat
        -0x3ct
        0x2t
        0x57t
    .end array-data

    nop

    :array_67
    .array-data 1
        -0x72t
        -0x49t
        -0x7et
        -0x53t
        0x6dt
        0x39t
        0x27t
        0x36t
    .end array-data

    :array_68
    .array-data 1
        -0x29t
        0x30t
        0x6ft
        0x3ft
    .end array-data

    :array_69
    .array-data 1
        -0x47t
        0x51t
        0x2t
        0x5at
        0x60t
        -0x5at
        -0x56t
        0x75t
    .end array-data

    :array_6a
    .array-data 1
        0x54t
        -0x79t
        0x7at
        -0xct
        0x40t
        0x45t
        0x23t
        0x46t
    .end array-data

    :array_6b
    .array-data 1
        0x37t
        -0x1at
        0xet
        -0x6ft
        0x27t
        0x2at
        0x51t
        0x3ft
    .end array-data

    :array_6c
    .array-data 1
        -0x44t
        0xct
        0x51t
        -0x3ft
    .end array-data

    :array_6d
    .array-data 1
        -0x2et
        0x6dt
        0x3ct
        -0x5ct
        -0x12t
        0x47t
        -0x36t
        0x69t
    .end array-data

    :array_6e
    .array-data 1
        0x3bt
        0xct
        -0xat
        -0x48t
        0x3ct
        -0x71t
        0x61t
        0x42t
    .end array-data

    :array_6f
    .array-data 1
        0x5at
        0x6ft
        -0x7et
        -0x2ft
        0x4at
        -0x1at
        0x15t
        0x3bt
    .end array-data

    :array_70
    .array-data 1
        -0x15t
        0x74t
        0x5ct
        0x72t
    .end array-data

    :array_71
    .array-data 1
        -0x7bt
        0x15t
        0x31t
        0x17t
        -0x2dt
        0x5bt
        0x67t
        0x39t
    .end array-data

    :array_72
    .array-data 1
        -0x3ct
        -0x58t
        0x6at
        0x37t
    .end array-data

    :array_73
    .array-data 1
        -0x56t
        -0x37t
        0x7t
        0x52t
        0x3ft
        0x22t
        -0x7ft
        0x72t
    .end array-data

    :array_74
    .array-data 1
        -0x51t
        0x56t
        0x46t
        0x10t
        0x42t
        -0x7t
        -0x6bt
    .end array-data

    :array_75
    .array-data 1
        -0x29t
        0x6ft
        0x68t
        0x61t
        0x76t
        -0x29t
        -0xct
        0x1at
    .end array-data

    :array_76
    .array-data 1
        -0x34t
        0x18t
        -0x7at
        -0x78t
        -0x15t
        -0x3t
        0x34t
        0x76t
    .end array-data

    :array_77
    .array-data 1
        -0x57t
        0x60t
        -0xat
        -0x19t
        -0x67t
        -0x77t
        0x51t
        0x12t
    .end array-data

    :array_78
    .array-data 1
        -0x61t
        -0x2ft
        0x66t
        0x44t
        -0x34t
        0x12t
        -0x3t
        0xct
    .end array-data

    :array_79
    .array-data 1
        -0x6t
        -0x57t
        0x16t
        0x2bt
        -0x42t
        0x66t
        -0x68t
        0x68t
    .end array-data

    :array_7a
    .array-data 1
        -0x17t
        0x69t
        -0x39t
        -0x31t
        -0x3et
        -0x1t
        0x4et
        -0x2dt
        -0x17t
        0x6bt
        -0x39t
        -0x31t
        -0x22t
    .end array-data

    nop

    :array_7b
    .array-data 1
        -0x80t
        0x7t
        -0x4dt
        -0x56t
        -0x54t
        -0x75t
        0x63t
        -0x4bt
    .end array-data

    :array_7c
    .array-data 1
        0x21t
        0x48t
        0x11t
        -0x2et
        0x4bt
        0xbt
        -0x58t
        0x41t
        0x29t
        0x48t
        0x1t
        -0x3bt
        0x4at
        0x16t
        -0x1et
        0xct
        0x21t
        0x52t
        0x10t
        -0x39t
        0x4bt
        0x10t
        -0x4bt
        0x41t
        0x4t
        0x63t
        0x33t
        -0x1ft
        0x71t
        0x2et
        -0x68t
    .end array-data

    :array_7d
    .array-data 1
        0x40t
        0x26t
        0x75t
        -0x60t
        0x24t
        0x62t
        -0x34t
        0x6ft
    .end array-data

    :array_7e
    .array-data 1
        0x19t
        0x36t
        0x42t
        0x1dt
        0x44t
        -0x3bt
        0x43t
        -0x1t
    .end array-data

    :array_7f
    .array-data 1
        0x78t
        0x55t
        0x36t
        0x74t
        0x32t
        -0x54t
        0x37t
        -0x7at
    .end array-data

    :array_80
    .array-data 1
        -0x1ct
        -0x5bt
        -0x51t
        0x6ft
    .end array-data

    :array_81
    .array-data 1
        -0x76t
        -0x3ct
        -0x3et
        0xat
        0x5et
        0x39t
        0x50t
        -0xet
    .end array-data

    :array_82
    .array-data 1
        -0x1ft
        0xdt
        0x7t
        -0x66t
    .end array-data

    :array_83
    .array-data 1
        -0x71t
        0x6ct
        0x6at
        -0x1t
        -0x7bt
        -0x67t
        0x55t
        -0x2ct
    .end array-data

    :array_84
    .array-data 1
        -0x3et
        0x41t
        -0x17t
        -0x62t
        0x77t
        0x5bt
        -0x66t
    .end array-data

    :array_85
    .array-data 1
        -0x46t
        0x78t
        -0x39t
        -0x11t
        0x43t
        0x75t
        -0x8t
        -0x6t
    .end array-data

    :array_86
    .array-data 1
        -0x75t
        -0x42t
        0x55t
        -0x5t
        0x35t
        0x64t
        -0x7et
        -0x68t
    .end array-data

    :array_87
    .array-data 1
        -0x12t
        -0x3at
        0x25t
        -0x6ct
        0x47t
        0x10t
        -0x19t
        -0x4t
    .end array-data

    :array_88
    .array-data 1
        -0x5ct
        -0x53t
        0x6bt
        0x54t
        0x1bt
        -0x7t
        0x66t
        0x1bt
    .end array-data

    :array_89
    .array-data 1
        -0x3ft
        -0x2bt
        0x1bt
        0x3bt
        0x69t
        -0x73t
        0x3t
        0x7ft
    .end array-data

    :array_8a
    .array-data 1
        0x2bt
        0x67t
        0x64t
        0x11t
        0x79t
        0x45t
        -0xct
        0x16t
        0x27t
    .end array-data

    nop

    :array_8b
    .array-data 1
        0x46t
        0x2t
        0x10t
        0x70t
        0x54t
        0x21t
        -0x6bt
        0x62t
    .end array-data

    :array_8c
    .array-data 1
        -0x6ct
        0x15t
        0x38t
        0x7ct
    .end array-data

    :array_8d
    .array-data 1
        -0x6t
        0x74t
        0x55t
        0x19t
        -0x5t
        0x7ft
        -0x21t
        -0x12t
    .end array-data

    :array_8e
    .array-data 1
        0x19t
        0x40t
        0x47t
        -0x34t
    .end array-data

    :array_8f
    .array-data 1
        0x77t
        0x21t
        0x2at
        -0x57t
        -0x76t
        -0x49t
        0x4bt
        0x4t
    .end array-data

    :array_90
    .array-data 1
        0x58t
        0x36t
        0x7at
        0x2bt
        -0x60t
        0x75t
        -0x32t
        -0x31t
    .end array-data

    :array_91
    .array-data 1
        0x20t
        0xft
        0x54t
        0x5at
        -0x6ct
        0x5bt
        -0x5dt
        -0x3t
    .end array-data

    :array_92
    .array-data 1
        -0x15t
        -0x2ft
        0x28t
        0x18t
        -0x4dt
    .end array-data

    nop

    :array_93
    .array-data 1
        -0x63t
        -0x50t
        0x44t
        0x6dt
        -0x2at
        -0x32t
        0x79t
        -0x3ct
    .end array-data

    :array_94
    .array-data 1
        -0x4t
        -0x11t
        0x0t
        0x5et
        0x19t
    .end array-data

    nop

    :array_95
    .array-data 1
        -0x76t
        -0x72t
        0x6ct
        0x2bt
        0x7ct
        0x64t
        0x1ft
        0x4ct
    .end array-data

    :array_96
    .array-data 1
        -0x63t
        0x32t
        -0xat
        -0x4at
        -0x1dt
        0x71t
        0x7ct
        -0x6et
    .end array-data

    :array_97
    .array-data 1
        -0x4t
        0x51t
        -0x7et
        -0x21t
        -0x6bt
        0x18t
        0x8t
        -0x15t
    .end array-data

    :array_98
    .array-data 1
        -0x79t
        0xat
        -0x35t
        0x3et
    .end array-data

    :array_99
    .array-data 1
        -0x17t
        0x6bt
        -0x5at
        0x5bt
        0x4at
        -0x32t
        -0xet
        -0x3t
    .end array-data

    :array_9a
    .array-data 1
        0x40t
        0x48t
        0x52t
        -0x25t
    .end array-data

    :array_9b
    .array-data 1
        0x2et
        0x29t
        0x3ft
        -0x42t
        -0x30t
        0x70t
        -0x42t
        0x37t
    .end array-data

    :array_9c
    .array-data 1
        0x6dt
        -0x11t
        -0x45t
        -0x59t
        -0x30t
        0x12t
        0xct
    .end array-data

    :array_9d
    .array-data 1
        0x15t
        -0x2at
        -0x6bt
        -0x2at
        -0x1ct
        0x3ct
        0x6ft
        -0x58t
    .end array-data

    :array_9e
    .array-data 1
        0x17t
        0x2t
        -0x74t
        0x28t
        0x9t
        -0x4ft
        -0x4et
        -0xdt
    .end array-data

    :array_9f
    .array-data 1
        0x72t
        0x7at
        -0x4t
        0x47t
        0x7bt
        -0x3bt
        -0x29t
        -0x69t
    .end array-data

    :array_a0
    .array-data 1
        0x6ft
        0x1ft
        0x4bt
        0x2et
        -0x4ft
        -0x10t
        0x44t
        0x17t
    .end array-data

    :array_a1
    .array-data 1
        0xat
        0x67t
        0x3bt
        0x41t
        -0x3dt
        -0x7ct
        0x21t
        0x73t
    .end array-data

    :array_a2
    .array-data 1
        0x3at
        -0x32t
        0x2dt
        -0x4t
        -0x22t
        0x60t
        0x7ct
    .end array-data

    :array_a3
    .array-data 1
        0x49t
        -0x55t
        0x5ft
        -0x76t
        -0x49t
        0x3t
        0x19t
        0x1bt
    .end array-data

    :array_a4
    .array-data 1
        0x56t
        0x4at
        -0x72t
        -0x79t
    .end array-data

    :array_a5
    .array-data 1
        0x38t
        0x2bt
        -0x1dt
        -0x1et
        -0x30t
        -0xat
        0x5t
        0x2bt
    .end array-data

    :array_a6
    .array-data 1
        0x6ct
        0x7et
        -0x11t
        -0x35t
    .end array-data

    :array_a7
    .array-data 1
        0x2t
        0x1ft
        -0x7et
        -0x52t
        0x6at
        -0x7ct
        -0x36t
        0x75t
    .end array-data

    :array_a8
    .array-data 1
        0x35t
        0x25t
        -0x71t
        0x7ft
        -0x61t
        0x43t
        -0x73t
        0x7ct
        0x21t
        0x25t
        -0x70t
        0x3at
        -0x61t
        0x2t
        -0x6et
        0x7ct
        0x3at
        0x23t
        -0x6at
        0x34t
        -0x3et
        0x49t
    .end array-data

    nop

    :array_a9
    .array-data 1
        0x56t
        0x4at
        -0x1et
        0x51t
        -0x14t
        0x2ct
        -0x15t
        0x8t
    .end array-data

    :array_aa
    .array-data 1
        0x60t
        0x3ct
        0x24t
        0x15t
        -0x2ct
        -0x44t
        -0x4at
        -0x73t
    .end array-data

    :array_ab
    .array-data 1
        0x5t
        0x44t
        0x54t
        0x7at
        -0x5at
        -0x38t
        -0x2dt
        -0x17t
    .end array-data

    :array_ac
    .array-data 1
        0x5ft
        -0x16t
        0x5dt
        0x51t
        0x4bt
        0x5ft
        -0x68t
        -0x1t
    .end array-data

    :array_ad
    .array-data 1
        0x3at
        -0x6et
        0x2dt
        0x3et
        0x39t
        0x2bt
        -0x3t
        -0x65t
    .end array-data

    :array_ae
    .array-data 1
        -0x7ct
        0x69t
        -0x10t
        -0x67t
        -0x42t
        -0x1dt
        -0x12t
        -0x38t
        -0x74t
        0x62t
        -0x2ft
        -0x67t
        -0x55t
        -0x19t
        -0x18t
        -0x22t
        -0x79t
        0x52t
        -0x5t
        -0x74t
        -0x44t
    .end array-data

    nop

    :array_af
    .array-data 1
        -0x1et
        0x6t
        -0x7et
        -0x4t
        -0x27t
        -0x6ft
        -0x7ft
        -0x43t
    .end array-data

    :array_b0
    .array-data 1
        -0x41t
        0xdt
        -0x7t
        -0x39t
        -0x45t
        -0x44t
        0x2bt
        0x1bt
        -0x49t
        0x6t
        -0x28t
        -0x39t
        -0x52t
        -0x48t
        0x2dt
        0xdt
        -0x44t
        0x36t
        -0xet
        -0x2et
        -0x47t
    .end array-data

    nop

    :array_b1
    .array-data 1
        -0x27t
        0x62t
        -0x75t
        -0x5et
        -0x24t
        -0x32t
        0x44t
        0x6et
    .end array-data

    :array_b2
    .array-data 1
        0x48t
        0x41t
        0x26t
        0x1t
        -0x54t
        0x3bt
        -0x3ft
        -0x1t
        0x6ft
        0x54t
        0x3at
        0x1at
    .end array-data

    :array_b3
    .array-data 1
        0x3bt
        0x35t
        0x49t
        0x71t
        -0x5t
        0x52t
        -0x4bt
        -0x69t
    .end array-data

    :array_b4
    .array-data 1
        -0x7t
        0x12t
        -0x29t
        -0x66t
        -0x52t
        -0x60t
        -0x30t
        0x19t
        -0x22t
        0x7t
        -0x35t
        -0x7ft
    .end array-data

    :array_b5
    .array-data 1
        -0x76t
        0x66t
        -0x48t
        -0x16t
        -0x7t
        -0x37t
        -0x5ct
        0x71t
    .end array-data

    :array_b6
    .array-data 1
        0x26t
        -0x79t
        0x11t
        0xct
        -0x16t
        0x38t
        -0x25t
        -0x12t
    .end array-data

    :array_b7
    .array-data 1
        0x54t
        -0x1et
        0x72t
        0x69t
        -0x7dt
        0x4et
        -0x42t
        -0x64t
    .end array-data

    :array_b8
    .array-data 1
        0xat
        0x63t
        -0x3ct
        0x52t
    .end array-data

    :array_b9
    .array-data 1
        0x64t
        0x2t
        -0x57t
        0x37t
        -0x11t
        0x64t
        -0x4dt
        -0x66t
    .end array-data

    :array_ba
    .array-data 1
        -0x7ct
        0x60t
        0x5dt
        0x65t
    .end array-data

    :array_bb
    .array-data 1
        -0x16t
        0x1t
        0x30t
        0x0t
        0x73t
        0x1t
        0x35t
        0x68t
    .end array-data

    :array_bc
    .array-data 1
        -0x59t
        0x1t
        0x6at
        0x13t
        0x77t
        -0x32t
        -0x76t
        0x4ft
        -0x4dt
        0x1t
        0x75t
        0x56t
        0x77t
        -0x71t
        -0x6bt
        0x4ft
        -0x58t
        0x7t
        0x73t
        0x58t
        0x2at
        -0x39t
    .end array-data

    nop

    :array_bd
    .array-data 1
        -0x3ct
        0x6et
        0x7t
        0x3dt
        0x4t
        -0x5ft
        -0x14t
        0x3bt
    .end array-data

    :array_be
    .array-data 1
        -0x6t
        0x51t
        -0x7bt
        0xct
        0x58t
        0x79t
        0x62t
        -0x12t
    .end array-data

    :array_bf
    .array-data 1
        -0x61t
        0x29t
        -0xbt
        0x63t
        0x2at
        0xdt
        0x7t
        -0x76t
    .end array-data

    :array_c0
    .array-data 1
        -0x32t
        0x3ct
        0x2bt
        0x44t
        0x6dt
        -0x44t
        0x54t
        0x2ft
    .end array-data

    :array_c1
    .array-data 1
        -0x55t
        0x44t
        0x5bt
        0x2bt
        0x1ft
        -0x38t
        0x31t
        0x4bt
    .end array-data

    :array_c2
    .array-data 1
        -0x69t
        -0x57t
        -0x44t
        0x34t
        0x64t
        0x6ct
        -0x5ct
        0x4ft
    .end array-data

    :array_c3
    .array-data 1
        -0x11t
        -0x70t
        -0x6et
        0x45t
        0x50t
        0x42t
        -0x3bt
        0x7et
    .end array-data

    :array_c4
    .array-data 1
        -0x2dt
        0x52t
        -0x53t
        -0x6at
        0x6t
        -0x1at
        0x68t
        0x3dt
    .end array-data

    :array_c5
    .array-data 1
        -0x5ft
        0x37t
        -0x32t
        -0xdt
        0x6ft
        -0x70t
        0xdt
        0x4ft
    .end array-data

    :array_c6
    .array-data 1
        -0x59t
        0x79t
        -0x43t
        0x74t
    .end array-data

    :array_c7
    .array-data 1
        -0x37t
        0x18t
        -0x30t
        0x11t
        0x26t
        0x3ft
        0x7ct
        -0x68t
    .end array-data

    :array_c8
    .array-data 1
        0x1at
        0x42t
        0x6at
        0x4t
    .end array-data

    :array_c9
    .array-data 1
        0x74t
        0x23t
        0x7t
        0x61t
        -0x3t
        -0x30t
        -0x22t
        -0x13t
    .end array-data

    :array_ca
    .array-data 1
        0x36t
        0x6ft
        -0x42t
        -0x56t
        -0x72t
        0x1et
        0x6et
        -0x21t
        0x22t
        0x6ft
        -0x5ft
        -0x11t
        -0x72t
        0x5ft
        0x71t
        -0x21t
        0x39t
        0x69t
        -0x59t
        -0x1ft
        -0x2dt
        0x16t
    .end array-data

    nop

    :array_cb
    .array-data 1
        0x55t
        0x0t
        -0x2dt
        -0x7ct
        -0x3t
        0x71t
        0x8t
        -0x55t
    .end array-data

    :array_cc
    .array-data 1
        0x11t
        -0x30t
        0x75t
        0x48t
        -0x20t
        -0x19t
        -0x3bt
        0x4at
    .end array-data

    :array_cd
    .array-data 1
        0x74t
        -0x58t
        0x5t
        0x27t
        -0x6et
        -0x6dt
        -0x60t
        0x2et
    .end array-data

    :array_ce
    .array-data 1
        -0x3t
        -0x7bt
        -0x45t
        -0x7bt
        -0x75t
        0x13t
        -0x42t
        0x19t
    .end array-data

    :array_cf
    .array-data 1
        -0x68t
        -0x3t
        -0x35t
        -0x16t
        -0x7t
        0x67t
        -0x25t
        0x7dt
    .end array-data

    :array_d0
    .array-data 1
        -0x1dt
        0x5dt
        -0x11t
        0x27t
        0x8t
        -0x22t
        0x37t
        0x51t
        -0x15t
        0x5dt
        -0x1t
        0x30t
        0x9t
        -0x3dt
        0x7dt
        0x1et
        -0x1ft
        0x47t
        -0x1et
        0x3at
        0x9t
        -0x67t
        0x11t
        0x30t
        -0x33t
        0x67t
        -0x2ct
        0x16t
        0x28t
        -0x6t
        0x3t
        0x33t
        -0x39t
        0x67t
        -0x32t
        0x11t
    .end array-data

    :array_d1
    .array-data 1
        -0x7et
        0x33t
        -0x75t
        0x55t
        0x67t
        -0x49t
        0x53t
        0x7ft
    .end array-data

    :array_d2
    .array-data 1
        0x75t
        -0x66t
        0x62t
        -0x67t
        -0x16t
        0x7ct
        -0x4t
        0x18t
        0x7dt
        -0x66t
        0x72t
        -0x72t
        -0x15t
        0x61t
        -0x4at
        0x57t
        0x77t
        -0x80t
        0x6ft
        -0x7ct
        -0x15t
        0x3bt
        -0x37t
        0x63t
        0x5dt
        -0x49t
        0x4dt
        -0x57t
        -0x36t
        0x5at
        -0x34t
        0x69t
        0x44t
        -0x45t
        0x51t
        -0x52t
        -0x29t
        0x5at
        -0x2at
    .end array-data

    :array_d3
    .array-data 1
        0x14t
        -0xct
        0x6t
        -0x15t
        -0x7bt
        0x15t
        -0x68t
        0x36t
    .end array-data

    :array_d4
    .array-data 1
        -0xbt
        0x79t
        -0x60t
        0x5bt
        -0x28t
        0x31t
        0x5dt
        -0x74t
        -0x3t
        0x79t
        -0x50t
        0x4ct
        -0x27t
        0x2ct
        0x17t
        -0x3dt
        -0x9t
        0x63t
        -0x53t
        0x46t
        -0x27t
        0x76t
        0x6ct
        -0xft
        -0x2ft
        0x45t
        -0x65t
        0x79t
        -0x1bt
        0x1dt
        0x6at
        -0x19t
        -0x26t
        0x43t
    .end array-data

    nop

    :array_d5
    .array-data 1
        -0x6ct
        0x17t
        -0x3ct
        0x29t
        -0x49t
        0x58t
        0x39t
        -0x5et
    .end array-data

    :array_d6
    .array-data 1
        0x43t
        -0x26t
        0x65t
        -0x70t
        0x1at
        -0x35t
        -0x4t
        0x30t
    .end array-data

    :array_d7
    .array-data 1
        0x31t
        -0x41t
        0x6t
        -0xbt
        0x73t
        -0x43t
        -0x67t
        0x42t
    .end array-data

    :array_d8
    .array-data 1
        0x39t
        -0x31t
        0x63t
        0x71t
    .end array-data

    :array_d9
    .array-data 1
        0x57t
        -0x52t
        0xet
        0x14t
        -0x54t
        -0x66t
        0x10t
        -0x48t
    .end array-data

    :array_da
    .array-data 1
        -0x2bt
        0x6t
        -0x57t
        0x1ct
    .end array-data

    :array_db
    .array-data 1
        -0x45t
        0x67t
        -0x3ct
        0x79t
        0x2et
        0x4at
        0x20t
        0x1ct
    .end array-data

    :array_dc
    .array-data 1
        0x52t
        -0x79t
        0x1t
        0x58t
        -0x25t
        -0x67t
        -0x42t
        -0xet
        0x46t
        -0x79t
        0x1et
        0x1dt
        -0x25t
        -0x28t
        -0x5ft
        -0xet
        0x5dt
        -0x7ft
        0x18t
        0x13t
        -0x7at
        -0x62t
    .end array-data

    nop

    :array_dd
    .array-data 1
        0x31t
        -0x18t
        0x6ct
        0x76t
        -0x58t
        -0xat
        -0x28t
        -0x7at
    .end array-data

    :array_de
    .array-data 1
        0x53t
        -0x60t
        0x76t
        0x48t
        -0x62t
        0x6et
        -0x16t
        0x6ft
    .end array-data

    :array_df
    .array-data 1
        0x36t
        -0x28t
        0x6t
        0x27t
        -0x14t
        0x1at
        -0x71t
        0xbt
    .end array-data

    :array_e0
    .array-data 1
        -0x3t
        -0x62t
        -0x3ft
        -0x7et
        0x2ct
        0x7et
        -0x25t
        -0x59t
    .end array-data

    :array_e1
    .array-data 1
        -0x68t
        -0x1at
        -0x4ft
        -0x13t
        0x5et
        0xat
        -0x42t
        -0x3dt
    .end array-data

    :array_e2
    .array-data 1
        -0x23t
        0x68t
        0x5at
        0x6at
        0x16t
        0x6ft
        0x48t
        -0x6t
    .end array-data

    :array_e3
    .array-data 1
        -0x5bt
        0x51t
        0x74t
        0x1bt
        0x22t
        0x41t
        0x29t
        -0x38t
    .end array-data

    :array_e4
    .array-data 1
        0x2et
        -0x6ft
        0x79t
        0x1t
        -0x34t
        0x13t
        0x4et
        -0x31t
        0x29t
        -0x63t
        0x38t
        0x49t
        -0x3ct
        0xct
        0x50t
        -0x63t
    .end array-data

    :array_e5
    .array-data 1
        0x40t
        -0x2t
        0x59t
        0x3dt
        -0x53t
        0x63t
        0x3et
        -0x5dt
    .end array-data

    :array_e6
    .array-data 1
        -0x1et
        0xct
        0x45t
        -0x4bt
        0x25t
        -0x34t
        0x4ct
        -0x3ct
        -0x36t
        0x2dt
    .end array-data

    nop

    :array_e7
    .array-data 1
        -0x79t
        0x61t
        0x35t
        -0x3ft
        0x5ct
        -0x14t
        0xdt
        -0x64t
    .end array-data
.end method

.method public final parse([B)Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .locals 37
    .param p1, "data"    # [B

    move-object/from16 v0, p0

    const/4 v1, 0x4

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v3, p1

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 79
    invoke-static/range {p1 .. p1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    .line 81
    .local v1, "buf":Ljava/nio/ByteBuffer;
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 82
    .local v4, "first":I
    const v5, 0xffff

    and-int v6, v4, v5

    .line 83
    .local v6, "type":I
    const/4 v7, 0x3

    if-ne v6, v7, :cond_f

    .line 84
    ushr-int/lit8 v7, v4, 0x10

    and-int/2addr v7, v5

    .line 85
    .local v7, "headerSize":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v8

    .line 86
    .local v8, "fileSize":I
    if-le v7, v2, :cond_0

    invoke-virtual {v1, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 89
    :cond_0
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/patcher/ManifestEditor;->parseStringPool(Ljava/nio/ByteBuffer;)[Ljava/lang/String;

    move-result-object v9

    .line 90
    .local v9, "strings":[Ljava/lang/String;
    invoke-direct {v0, v1, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->parseResourceMap(Ljava/nio/ByteBuffer;I)[I

    move-result-object v10

    .line 94
    .local v10, "resourceIds":[I
    new-instance v11, Ljava/util/HashMap;

    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 95
    .local v11, "nameToId":Ljava/util/HashMap;
    const/4 v12, 0x0

    .local v12, "i":I
    array-length v13, v10

    :goto_0
    if-ge v12, v13, :cond_3

    .line 96
    invoke-static {v9, v12}, Lkotlin/collections/ArraysKt;->getOrNull([Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-nez v14, :cond_1

    goto :goto_1

    .line 97
    .local v14, "s":Ljava/lang/String;
    :cond_1
    aget v15, v10, v12

    if-eqz v15, :cond_2

    move-object v15, v11

    check-cast v15, Ljava/util/Map;

    aget v16, v10, v12

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v15, v14, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    .end local v14    # "s":Ljava/lang/String;
    :cond_2
    :goto_1
    add-int/lit8 v12, v12, 0x1

    const/16 v2, 0x8

    goto :goto_0

    .line 101
    .end local v12    # "i":I
    :cond_3
    const/4 v2, 0x0

    .line 102
    .local v2, "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    new-instance v12, Lkotlin/collections/ArrayDeque;

    invoke-direct {v12}, Lkotlin/collections/ArrayDeque;-><init>()V

    .line 103
    .local v12, "stack":Lkotlin/collections/ArrayDeque;
    new-instance v13, Ljava/util/LinkedHashMap;

    invoke-direct {v13}, Ljava/util/LinkedHashMap;-><init>()V

    .line 104
    .local v13, "namespaces":Ljava/util/LinkedHashMap;
    :goto_2
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->position()I

    move-result v14

    if-ge v14, v8, :cond_e

    .line 105
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v14

    and-int/2addr v14, v5

    .line 106
    .local v14, "chunkType":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v15

    .line 107
    .local v15, "chunkSize":I
    const-string v16, ""

    const/16 v18, 0x1

    sparse-switch v14, :sswitch_data_0

    .line 174
    move/from16 v21, v4

    move/from16 v19, v5

    move/from16 v27, v7

    move/from16 v26, v8

    .end local v4    # "first":I
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .local v21, "first":I
    .local v26, "fileSize":I
    .local v27, "headerSize":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->position()I

    move-result v0

    const/16 v3, 0x8

    sub-int/2addr v0, v3

    add-int/2addr v0, v15

    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto/16 :goto_b

    .line 166
    .end local v21    # "first":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .restart local v4    # "first":I
    .restart local v7    # "headerSize":I
    .restart local v8    # "fileSize":I
    :sswitch_0
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->position()I

    move-result v16

    const/16 v17, 0x8

    add-int/lit8 v16, v16, -0x8

    add-int v5, v16, v15

    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    move/from16 v21, v4

    move/from16 v27, v7

    move/from16 v26, v8

    const/16 v3, 0x8

    const v19, 0xffff

    goto/16 :goto_b

    .line 146
    :sswitch_1
    move-object v5, v12

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    xor-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_4

    invoke-virtual {v12}, Lkotlin/collections/ArrayDeque;->removeLast()Ljava/lang/Object;

    .line 151
    :cond_4
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 152
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 153
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 154
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move/from16 v21, v4

    move/from16 v27, v7

    move/from16 v26, v8

    const/16 v3, 0x8

    const v19, 0xffff

    goto/16 :goto_b

    .line 109
    :sswitch_2
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 110
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 111
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v5

    .line 112
    .local v5, "nsIdx":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    .line 113
    .local v3, "nameIdx":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 114
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    move-result v20

    move/from16 v21, v4

    const v19, 0xffff

    .end local v4    # "first":I
    .restart local v21    # "first":I
    and-int v4, v20, v19

    .line 115
    .local v4, "attrCount":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getShort()S

    .line 116
    new-instance v20, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    invoke-direct {v0, v9, v5}, Lcom/softworks/ytlite/patcher/ManifestEditor;->nsStr([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v23

    invoke-direct {v0, v9, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->str([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v22

    if-nez v22, :cond_5

    move-object/from16 v24, v16

    goto :goto_3

    :cond_5
    move-object/from16 v24, v22

    :goto_3
    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0xc

    const/16 v28, 0x0

    move-object/from16 v22, v20

    invoke-direct/range {v22 .. v28}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 117
    .local v22, "node":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    const/16 v20, 0x0

    move/from16 v23, v3

    move/from16 v3, v20

    .local v3, "i":I
    .local v23, "nameIdx":I
    :goto_4
    if-ge v3, v4, :cond_a

    .line 118
    move/from16 v20, v4

    .end local v4    # "attrCount":I
    .local v20, "attrCount":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 119
    .local v4, "ans":I
    move/from16 v24, v5

    .end local v5    # "nsIdx":I
    .local v24, "nsIdx":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v5

    .line 120
    .local v5, "aname":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v25

    .line 121
    .local v25, "araw":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v26

    move/from16 v27, v7

    .end local v7    # "headerSize":I
    .restart local v27    # "headerSize":I
    ushr-int/lit8 v7, v26, 0x18

    and-int/lit16 v7, v7, 0xff

    .line 122
    .local v7, "aType":I
    move/from16 v26, v8

    .end local v8    # "fileSize":I
    .restart local v26    # "fileSize":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v8

    .line 123
    .local v8, "aValue":I
    invoke-direct {v0, v9, v5}, Lcom/softworks/ytlite/patcher/ManifestEditor;->str([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v28

    if-nez v28, :cond_6

    move-object/from16 v30, v16

    goto :goto_5

    :cond_6
    move-object/from16 v30, v28

    .line 124
    .local v30, "name":Ljava/lang/String;
    :goto_5
    invoke-direct {v0, v9, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->nsStr([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v34

    .line 125
    .local v34, "ns":Ljava/lang/String;
    sparse-switch v7, :sswitch_data_1

    .line 128
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v28

    move-object/from16 v33, v28

    goto :goto_7

    .line 127
    :sswitch_3
    if-eqz v8, :cond_7

    move/from16 v28, v18

    goto :goto_6

    :cond_7
    const/16 v28, 0x0

    :goto_6
    invoke-static/range {v28 .. v28}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v28

    move-object/from16 v33, v28

    goto :goto_7

    .line 126
    :sswitch_4
    invoke-direct {v0, v9, v8}, Lcom/softworks/ytlite/patcher/ManifestEditor;->str([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v28

    move-object/from16 v33, v28

    .line 125
    :goto_7
    nop

    .line 130
    .local v33, "value":Ljava/lang/Object;
    if-ltz v5, :cond_8

    move/from16 v35, v4

    .end local v4    # "ans":I
    .local v35, "ans":I
    array-length v4, v10

    if-ge v5, v4, :cond_9

    aget v4, v10, v5

    goto :goto_8

    .end local v35    # "ans":I
    .restart local v4    # "ans":I
    :cond_8
    move/from16 v35, v4

    .end local v4    # "ans":I
    .restart local v35    # "ans":I
    :cond_9
    const/4 v4, -0x1

    :goto_8
    move/from16 v31, v4

    .line 131
    .local v31, "resId":I
    invoke-virtual/range {v22 .. v22}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getAttrs()Ljava/util/List;

    move-result-object v4

    move/from16 v36, v5

    .end local v5    # "aname":I
    .local v36, "aname":I
    new-instance v5, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;

    move-object/from16 v28, v5

    move-object/from16 v29, v34

    move/from16 v32, v7

    invoke-direct/range {v28 .. v33}, Lcom/softworks/ytlite/patcher/ManifestEditor$Attr;-><init>(Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)V

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 117
    .end local v7    # "aType":I
    .end local v8    # "aValue":I
    .end local v25    # "araw":I
    .end local v30    # "name":Ljava/lang/String;
    .end local v31    # "resId":I
    .end local v33    # "value":Ljava/lang/Object;
    .end local v34    # "ns":Ljava/lang/String;
    .end local v35    # "ans":I
    .end local v36    # "aname":I
    add-int/lit8 v3, v3, 0x1

    move/from16 v4, v20

    move/from16 v5, v24

    move/from16 v8, v26

    move/from16 v7, v27

    goto :goto_4

    .end local v20    # "attrCount":I
    .end local v24    # "nsIdx":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .local v4, "attrCount":I
    .local v5, "nsIdx":I
    .local v7, "headerSize":I
    .local v8, "fileSize":I
    :cond_a
    move/from16 v20, v4

    move/from16 v24, v5

    move/from16 v27, v7

    move/from16 v26, v8

    .line 133
    .end local v3    # "i":I
    .end local v4    # "attrCount":I
    .end local v5    # "nsIdx":I
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .restart local v20    # "attrCount":I
    .restart local v24    # "nsIdx":I
    .restart local v26    # "fileSize":I
    .restart local v27    # "headerSize":I
    invoke-virtual {v12}, Lkotlin/collections/ArrayDeque;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_b

    move-object/from16 v2, v22

    move-object/from16 v4, v22

    goto :goto_9

    :cond_b
    invoke-virtual {v12}, Lkotlin/collections/ArrayDeque;->last()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;

    invoke-virtual {v3}, Lcom/softworks/ytlite/patcher/ManifestEditor$Node;->getChildren()Ljava/util/List;

    move-result-object v3

    move-object/from16 v4, v22

    .end local v22    # "node":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .local v4, "node":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 134
    :goto_9
    invoke-virtual {v12, v4}, Lkotlin/collections/ArrayDeque;->addLast(Ljava/lang/Object;)V

    move-object/from16 v3, p1

    move/from16 v5, v19

    move/from16 v4, v21

    move/from16 v8, v26

    move/from16 v7, v27

    .end local v4    # "node":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v20    # "attrCount":I
    .end local v23    # "nameIdx":I
    .end local v24    # "nsIdx":I
    goto/16 :goto_2

    .line 159
    .end local v21    # "first":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .local v4, "first":I
    .restart local v7    # "headerSize":I
    .restart local v8    # "fileSize":I
    :sswitch_5
    move/from16 v21, v4

    move/from16 v19, v5

    move/from16 v27, v7

    move/from16 v26, v8

    .end local v4    # "first":I
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .restart local v21    # "first":I
    .restart local v26    # "fileSize":I
    .restart local v27    # "headerSize":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 160
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 161
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 162
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    const/16 v3, 0x8

    goto :goto_b

    .line 137
    .end local v21    # "first":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .restart local v4    # "first":I
    .restart local v7    # "headerSize":I
    .restart local v8    # "fileSize":I
    :sswitch_6
    move/from16 v21, v4

    move/from16 v19, v5

    move/from16 v27, v7

    move/from16 v26, v8

    .end local v4    # "first":I
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .restart local v21    # "first":I
    .restart local v26    # "fileSize":I
    .restart local v27    # "headerSize":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 138
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    .line 139
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v3

    .line 140
    .local v3, "prefixIdx":I
    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->getInt()I

    move-result v4

    .line 141
    .local v4, "uriIdx":I
    invoke-direct {v0, v9, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->str([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v5

    .line 142
    .local v5, "prefix":Ljava/lang/String;
    invoke-direct {v0, v9, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->str([Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v7

    .line 143
    .local v7, "uri":Ljava/lang/String;
    if-eqz v7, :cond_d

    move-object v8, v13

    check-cast v8, Ljava/util/Map;

    if-nez v5, :cond_c

    move-object/from16 v0, v16

    goto :goto_a

    :cond_c
    move-object v0, v5

    :goto_a
    invoke-interface {v8, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    const/16 v3, 0x8

    goto :goto_b

    .line 166
    .end local v3    # "prefixIdx":I
    .end local v5    # "prefix":Ljava/lang/String;
    .end local v21    # "first":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .local v4, "first":I
    .local v7, "headerSize":I
    .restart local v8    # "fileSize":I
    :sswitch_7
    move/from16 v21, v4

    move/from16 v19, v5

    move/from16 v27, v7

    move/from16 v26, v8

    .end local v4    # "first":I
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .restart local v21    # "first":I
    .restart local v26    # "fileSize":I
    .restart local v27    # "headerSize":I
    const/16 v3, 0x8

    .line 104
    .end local v14    # "chunkType":I
    .end local v15    # "chunkSize":I
    :goto_b
    move-object/from16 v0, p0

    move-object/from16 v3, p1

    move/from16 v5, v19

    move/from16 v4, v21

    move/from16 v8, v26

    move/from16 v7, v27

    goto/16 :goto_2

    .line 178
    .end local v21    # "first":I
    .end local v26    # "fileSize":I
    .end local v27    # "headerSize":I
    .restart local v4    # "first":I
    .restart local v7    # "headerSize":I
    .restart local v8    # "fileSize":I
    :cond_e
    move/from16 v21, v4

    .end local v4    # "first":I
    .restart local v21    # "first":I
    new-instance v0, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;

    invoke-direct {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;-><init>()V

    .line 179
    .local v0, "out":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    invoke-virtual {v0, v2}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->setRoot(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V

    .line 180
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getNamespaces()Ljava/util/LinkedHashMap;

    move-result-object v3

    move-object v4, v13

    check-cast v4, Ljava/util/Map;

    invoke-virtual {v3, v4}, Ljava/util/LinkedHashMap;->putAll(Ljava/util/Map;)V

    .line 181
    invoke-virtual {v0}, Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;->getResIdsByName()Ljava/util/HashMap;

    move-result-object v3

    move-object v4, v11

    check-cast v4, Ljava/util/Map;

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 182
    return-object v0

    .line 83
    .end local v0    # "out":Lcom/softworks/ytlite/patcher/ManifestEditor$Parsed;
    .end local v2    # "root":Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .end local v7    # "headerSize":I
    .end local v8    # "fileSize":I
    .end local v9    # "strings":[Ljava/lang/String;
    .end local v10    # "resourceIds":[I
    .end local v11    # "nameToId":Ljava/util/HashMap;
    .end local v12    # "stack":Lkotlin/collections/ArrayDeque;
    .end local v13    # "namespaces":Ljava/util/LinkedHashMap;
    .end local v21    # "first":I
    .restart local v4    # "first":I
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "not an AXML file (type="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, ")"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    nop

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_7
        0x100 -> :sswitch_6
        0x101 -> :sswitch_5
        0x102 -> :sswitch_2
        0x103 -> :sswitch_1
        0x104 -> :sswitch_0
        0x180 -> :sswitch_7
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        0x3 -> :sswitch_4
        0x12 -> :sswitch_3
    .end sparse-switch

    :array_0
    .array-data 1
        0x1et
        0x60t
        -0x38t
        -0x58t
    .end array-data

    :array_1
    .array-data 1
        0x7at
        0x1t
        -0x44t
        -0x37t
        0x62t
        0x59t
        -0x38t
        -0x57t
    .end array-data
.end method

.method public final write(Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/util/Map;Ljava/util/Map;)[B
    .locals 22
    .param p1, "root"    # Lcom/softworks/ytlite/patcher/ManifestEditor$Node;
    .param p2, "namespaces"    # Ljava/util/Map;
    .param p3, "originalIds"    # Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/softworks/ytlite/patcher/ManifestEditor$Node;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;)[B"
        }
    .end annotation

    move-object/from16 v0, p1

    const/4 v1, 0x4

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v2, 0xa

    new-array v4, v2, [B

    fill-array-data v4, :array_2

    new-array v5, v3, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v5, p2

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v4, 0xb

    new-array v6, v4, [B

    fill-array-data v6, :array_4

    new-array v7, v3, [B

    fill-array-data v7, :array_5

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v7, p3

    invoke-static {v7, v6}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 477
    new-instance v6, Ljava/util/LinkedHashSet;

    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    .line 488
    .local v6, "stringPool":Ljava/util/LinkedHashSet;
    invoke-static {v6, v0}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write$walk(Ljava/util/LinkedHashSet;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;)V

    .line 490
    move-object/from16 v8, p2

    .local v8, "$this$forEach$iv":Ljava/util/Map;
    const/4 v9, 0x0

    .line 774
    .local v9, "$i$f$forEach":I
    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_0
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    const/4 v12, 0x0

    if-eqz v11, :cond_2

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Map$Entry;

    .local v11, "element$iv":Ljava/util/Map$Entry;
    const/4 v14, 0x0

    .line 490
    .local v14, "$i$a$-forEach-ManifestEditor$write$1":I
    invoke-interface {v11}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    .local v15, "uri":Ljava/lang/String;
    invoke-interface {v11}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v4, v16

    check-cast v4, Ljava/lang/String;

    .line 491
    .local v4, "prefix":Ljava/lang/String;
    invoke-virtual {v6, v15}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 492
    move-object/from16 v16, v4

    check-cast v16, Ljava/lang/CharSequence;

    invoke-interface/range {v16 .. v16}, Ljava/lang/CharSequence;->length()I

    move-result v16

    if-lez v16, :cond_0

    const/4 v12, 0x1

    :cond_0
    if-eqz v12, :cond_1

    invoke-virtual {v6, v4}, Ljava/util/LinkedHashSet;->add(Ljava/lang/Object;)Z

    .line 493
    :cond_1
    nop

    .line 774
    .end local v4    # "prefix":Ljava/lang/String;
    .end local v14    # "$i$a$-forEach-ManifestEditor$write$1":I
    .end local v15    # "uri":Ljava/lang/String;
    const/16 v4, 0xb

    .end local v11    # "element$iv":Ljava/util/Map$Entry;
    goto :goto_0

    .line 775
    :cond_2
    nop

    .line 495
    .end local v8    # "$this$forEach$iv":Ljava/util/Map;
    .end local v9    # "$i$f$forEach":I
    move-object v4, v6

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4}, Lkotlin/collections/CollectionsKt;->toList(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    .line 496
    .local v4, "list":Ljava/util/List;
    move-object v8, v4

    check-cast v8, Ljava/lang/Iterable;

    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->withIndex(Ljava/lang/Iterable;)Ljava/lang/Iterable;

    move-result-object v8

    .local v8, "$this$associate$iv":Ljava/lang/Iterable;
    const/4 v9, 0x0

    .line 776
    .local v9, "$i$f$associate":I
    invoke-static {v8, v2}, Lkotlin/collections/CollectionsKt;->collectionSizeOrDefault(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-static {v10}, Lkotlin/collections/MapsKt;->mapCapacity(I)I

    move-result v10

    const/16 v11, 0x10

    invoke-static {v10, v11}, Lkotlin/ranges/RangesKt;->coerceAtLeast(II)I

    move-result v10

    .line 777
    .local v10, "capacity$iv":I
    new-instance v11, Ljava/util/LinkedHashMap;

    invoke-direct {v11, v10}, Ljava/util/LinkedHashMap;-><init>(I)V

    check-cast v11, Ljava/util/Map;

    .local v11, "destination$iv$iv":Ljava/util/Map;
    move-object v14, v8

    .local v14, "$this$associateTo$iv$iv":Ljava/lang/Iterable;
    const/4 v15, 0x0

    .line 778
    .local v15, "$i$f$associateTo":I
    invoke-interface {v14}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v18

    if-eqz v18, :cond_3

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    .line 779
    .local v18, "element$iv$iv":Ljava/lang/Object;
    move-object/from16 v19, v18

    check-cast v19, Lkotlin/collections/IndexedValue;

    .local v19, "it":Lkotlin/collections/IndexedValue;
    const/16 v20, 0x0

    .line 496
    .local v20, "$i$a$-associate-ManifestEditor$write$strIdx$1":I
    invoke-virtual/range {v19 .. v19}, Lkotlin/collections/IndexedValue;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual/range {v19 .. v19}, Lkotlin/collections/IndexedValue;->getIndex()I

    move-result v21

    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v2, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v2

    .line 779
    .end local v19    # "it":Lkotlin/collections/IndexedValue;
    .end local v20    # "$i$a$-associate-ManifestEditor$write$strIdx$1":I
    invoke-virtual {v2}, Lkotlin/Pair;->getFirst()Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v2}, Lkotlin/Pair;->getSecond()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v11, v13, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v2, 0xa

    goto :goto_1

    .line 781
    .end local v18    # "element$iv$iv":Ljava/lang/Object;
    :cond_3
    nop

    .line 777
    .end local v11    # "destination$iv$iv":Ljava/util/Map;
    .end local v14    # "$this$associateTo$iv$iv":Ljava/lang/Iterable;
    .end local v15    # "$i$f$associateTo":I
    nop

    .line 496
    .end local v8    # "$this$associate$iv":Ljava/lang/Iterable;
    .end local v9    # "$i$f$associate":I
    .end local v10    # "capacity$iv":I
    move-object v2, v11

    .line 500
    .local v2, "strIdx":Ljava/util/Map;
    const/16 v8, 0xd

    new-array v9, v8, [Lkotlin/Pair;

    new-array v10, v1, [B

    fill-array-data v10, :array_6

    new-array v11, v3, [B

    fill-array-data v11, :array_7

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const v11, 0x1010003

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v10

    aput-object v10, v9, v12

    .line 501
    new-array v10, v3, [B

    fill-array-data v10, :array_8

    new-array v11, v3, [B

    fill-array-data v11, :array_9

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const v11, 0x1010010

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v10

    const/4 v11, 0x1

    aput-object v10, v9, v11

    .line 500
    nop

    .line 507
    const/16 v10, 0x15

    new-array v10, v10, [B

    fill-array-data v10, :array_a

    new-array v11, v3, [B

    fill-array-data v11, :array_b

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const v11, 0x1010599

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v10

    const/4 v11, 0x2

    aput-object v10, v9, v11

    .line 500
    nop

    .line 508
    const/16 v10, 0xc

    new-array v13, v10, [B

    fill-array-data v13, :array_c

    new-array v14, v3, [B

    fill-array-data v14, :array_d

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    const v14, 0x101036a

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v13

    const/4 v14, 0x3

    aput-object v13, v9, v14

    .line 500
    nop

    .line 509
    const/4 v13, 0x5

    new-array v14, v13, [B

    fill-array-data v14, :array_e

    new-array v15, v3, [B

    fill-array-data v15, :array_f

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    const v15, 0x1010001

    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v15

    invoke-static {v14, v15}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v14

    aput-object v14, v9, v1

    .line 500
    nop

    .line 510
    new-array v1, v1, [B

    fill-array-data v1, :array_10

    new-array v14, v3, [B

    fill-array-data v14, :array_11

    invoke-static {v1, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v14, 0x1010002

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    aput-object v1, v9, v13

    .line 500
    nop

    .line 511
    new-array v1, v13, [B

    fill-array-data v1, :array_12

    new-array v14, v3, [B

    fill-array-data v14, :array_13

    invoke-static {v1, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/high16 v14, 0x1010000

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v1, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v14, 0x6

    aput-object v1, v9, v14

    .line 500
    nop

    .line 512
    new-array v1, v13, [B

    fill-array-data v1, :array_14

    new-array v13, v3, [B

    fill-array-data v13, :array_15

    invoke-static {v1, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v13, 0x1010024

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/4 v13, 0x7

    aput-object v1, v9, v13

    .line 500
    nop

    .line 513
    const/16 v1, 0xb

    new-array v13, v1, [B

    fill-array-data v13, :array_16

    new-array v14, v3, [B

    fill-array-data v14, :array_17

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    const v14, 0x1010280

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v13, v14}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v13

    aput-object v13, v9, v3

    .line 500
    nop

    .line 514
    new-array v13, v1, [B

    fill-array-data v13, :array_18

    new-array v1, v3, [B

    fill-array-data v1, :array_19

    invoke-static {v13, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v13, 0x10103af

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0x9

    aput-object v1, v9, v13

    .line 500
    nop

    .line 515
    const/16 v1, 0x14

    new-array v1, v1, [B

    fill-array-data v1, :array_1a

    new-array v13, v3, [B

    fill-array-data v13, :array_1b

    invoke-static {v1, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v13, 0x10104ec

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v1, v13}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v13, 0xa

    aput-object v1, v9, v13

    .line 500
    nop

    .line 516
    new-array v1, v8, [B

    fill-array-data v1, :array_1c

    new-array v8, v3, [B

    fill-array-data v8, :array_1d

    invoke-static {v1, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v8, 0x101001f

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    const/16 v8, 0xb

    aput-object v1, v9, v8

    .line 500
    nop

    .line 517
    const/16 v1, 0xa

    new-array v8, v1, [B

    fill-array-data v8, :array_1e

    new-array v1, v3, [B

    fill-array-data v1, :array_1f

    invoke-static {v8, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const v8, 0x101001d

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-static {v1, v8}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    aput-object v1, v9, v10

    .line 500
    nop

    .line 499
    invoke-static {v9}, Lkotlin/collections/MapsKt;->linkedMapOf([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    .line 518
    invoke-static {v1}, Lkotlin/collections/MapsKt;->toMutableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v1

    .line 499
    nop

    .line 521
    .local v1, "resNames":Ljava/util/Map;
    move-object/from16 v8, p3

    .local v8, "$this$forEach$iv":Ljava/util/Map;
    const/4 v9, 0x0

    .line 782
    .local v9, "$i$f$forEach":I
    invoke-interface {v8}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_2
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/util/Map$Entry;

    .local v13, "element$iv":Ljava/util/Map$Entry;
    const/4 v14, 0x0

    .line 521
    .local v14, "$i$a$-forEach-ManifestEditor$write$2":I
    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    .local v15, "k":Ljava/lang/String;
    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/lang/Number;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Number;->intValue()I

    move-result v16

    .local v16, "v":I
    if-eqz v16, :cond_4

    invoke-interface {v1, v15}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v17

    if-nez v17, :cond_4

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v1, v15, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 782
    .end local v14    # "$i$a$-forEach-ManifestEditor$write$2":I
    .end local v15    # "k":Ljava/lang/String;
    .end local v16    # "v":I
    :cond_4
    const/4 v12, 0x0

    .end local v13    # "element$iv":Ljava/util/Map$Entry;
    goto :goto_2

    .line 783
    :cond_5
    nop

    .line 526
    .end local v8    # "$this$forEach$iv":Ljava/util/Map;
    .end local v9    # "$i$f$forEach":I
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v8

    new-array v8, v8, [I

    .line 527
    .local v8, "resMapIds":[I
    move-object v9, v4

    check-cast v9, Ljava/lang/Iterable;

    .local v9, "$this$forEachIndexed$iv":Ljava/lang/Iterable;
    const/4 v10, 0x0

    .line 784
    .local v10, "$i$f$forEachIndexed":I
    const/4 v12, 0x0

    .line 785
    .local v12, "index$iv":I
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_3
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_8

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    .local v14, "item$iv":Ljava/lang/Object;
    add-int/lit8 v15, v12, 0x1

    .end local v12    # "index$iv":I
    .local v15, "index$iv":I
    if-gez v12, :cond_6

    invoke-static {}, Lkotlin/collections/CollectionsKt;->throwIndexOverflow()V

    :cond_6
    move-object v11, v14

    check-cast v11, Ljava/lang/String;

    .local v11, "s":Ljava/lang/String;
    .local v12, "idx":I
    const/16 v18, 0x0

    .line 527
    .local v18, "$i$a$-forEachIndexed-ManifestEditor$write$3":I
    invoke-interface {v1, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Ljava/lang/Integer;

    if-eqz v19, :cond_7

    check-cast v19, Ljava/lang/Number;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Number;->intValue()I

    move-result v19

    .line 786
    .local v19, "it":I
    const/16 v20, 0x0

    .line 527
    .local v20, "$i$a$-let-ManifestEditor$write$3$1":I
    aput v19, v8, v12

    .line 785
    .end local v11    # "s":Ljava/lang/String;
    .end local v12    # "idx":I
    .end local v18    # "$i$a$-forEachIndexed-ManifestEditor$write$3":I
    .end local v19    # "it":I
    .end local v20    # "$i$a$-let-ManifestEditor$write$3$1":I
    :cond_7
    move v12, v15

    const/4 v11, 0x2

    .end local v14    # "item$iv":Ljava/lang/Object;
    goto :goto_3

    .line 787
    .end local v15    # "index$iv":I
    .local v12, "index$iv":I
    :cond_8
    nop

    .line 529
    .end local v9    # "$this$forEachIndexed$iv":Ljava/lang/Iterable;
    .end local v10    # "$i$f$forEachIndexed":I
    .end local v12    # "index$iv":I
    array-length v9, v8

    .line 530
    .local v9, "resCount":I
    const/16 v10, 0x8

    .line 531
    .local v10, "headerSize":I
    invoke-interface/range {p2 .. p2}, Ljava/util/Map;->size()I

    move-result v11

    .line 534
    .local v11, "nsEntries":I
    move v12, v10

    .line 536
    .local v12, "size":I
    move-object/from16 v13, p0

    invoke-direct {v13, v4}, Lcom/softworks/ytlite/patcher/ManifestEditor;->buildStringPool(Ljava/util/List;)[B

    move-result-object v14

    .line 537
    .local v14, "poolChunk":[B
    array-length v15, v14

    add-int/2addr v12, v15

    .line 539
    mul-int/lit8 v15, v9, 0x4

    add-int/2addr v15, v3

    .line 540
    .local v15, "resChunkSize":I
    add-int/2addr v12, v15

    .line 542
    mul-int/lit8 v18, v11, 0x18

    const/16 v16, 0x2

    mul-int/lit8 v18, v18, 0x2

    add-int v12, v12, v18

    .line 544
    new-instance v16, Ljava/io/ByteArrayOutputStream;

    invoke-direct/range {v16 .. v16}, Ljava/io/ByteArrayOutputStream;-><init>()V

    move-object/from16 v18, v16

    .line 580
    .local v18, "body":Ljava/io/ByteArrayOutputStream;
    move-object/from16 v3, v18

    .end local v18    # "body":Ljava/io/ByteArrayOutputStream;
    .local v3, "body":Ljava/io/ByteArrayOutputStream;
    invoke-static {v2, v0, v3}, Lcom/softworks/ytlite/patcher/ManifestEditor;->write$writeNode(Ljava/util/Map;Lcom/softworks/ytlite/patcher/ManifestEditor$Node;Ljava/io/ByteArrayOutputStream;)V

    .line 581
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->size()I

    move-result v18

    add-int v12, v12, v18

    .line 584
    invoke-static {v12}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    move-object/from16 v18, v1

    .end local v1    # "resNames":Ljava/util/Map;
    .local v18, "resNames":Ljava/util/Map;
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    .line 585
    .local v0, "out":Ljava/nio/ByteBuffer;
    const v1, 0x80003

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 586
    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 587
    invoke-virtual {v0, v14}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 589
    const v1, 0x80180

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 590
    invoke-virtual {v0, v15}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 591
    array-length v1, v8

    move-object/from16 v19, v4

    const/4 v4, 0x0

    .end local v4    # "list":Ljava/util/List;
    .local v19, "list":Ljava/util/List;
    :goto_4
    if-ge v4, v1, :cond_9

    move/from16 v17, v1

    aget v1, v8, v4

    .local v1, "id":I
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .end local v1    # "id":I
    add-int/lit8 v4, v4, 0x1

    move/from16 v1, v17

    goto :goto_4

    .line 593
    :cond_9
    invoke-interface/range {p2 .. p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v5, v20

    check-cast v5, Ljava/lang/String;

    .local v5, "uri":Ljava/lang/String;
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 594
    .local v4, "prefix":Ljava/lang/String;
    move-object/from16 v20, v1

    const v1, 0x100100

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 595
    const/16 v1, 0x18

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 596
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 597
    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 598
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_6

    :cond_a
    const/4 v1, -0x1

    :goto_6
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 599
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_7

    :cond_b
    const/4 v1, -0x1

    :goto_7
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-object/from16 v5, p2

    move-object/from16 v1, v20

    goto :goto_5

    .line 601
    .end local v4    # "prefix":Ljava/lang/String;
    .end local v5    # "uri":Ljava/lang/String;
    :cond_c
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    .line 603
    invoke-interface/range {p2 .. p2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .restart local v5    # "uri":Ljava/lang/String;
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 604
    .restart local v4    # "prefix":Ljava/lang/String;
    move-object/from16 v20, v1

    const v1, 0x100101

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 605
    const/16 v1, 0x18

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 606
    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 607
    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 608
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Ljava/lang/Integer;

    if-eqz v21, :cond_d

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v21

    move/from16 v1, v21

    :cond_d
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    .line 609
    invoke-interface {v2, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    goto :goto_9

    :cond_e
    const/4 v1, -0x1

    :goto_9
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-object/from16 v1, v20

    goto :goto_8

    .line 611
    .end local v4    # "prefix":Ljava/lang/String;
    .end local v5    # "uri":Ljava/lang/String;
    :cond_f
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    const/16 v4, 0xa

    new-array v4, v4, [B

    fill-array-data v4, :array_20

    const/16 v5, 0x8

    new-array v5, v5, [B

    fill-array-data v5, :array_21

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :array_0
    .array-data 1
        -0x32t
        -0x43t
        -0x48t
        0x0t
    .end array-data

    :array_1
    .array-data 1
        -0x44t
        -0x2et
        -0x29t
        0x74t
        0x16t
        -0x74t
        0x54t
        0x6dt
    .end array-data

    :array_2
    .array-data 1
        -0x76t
        -0x6t
        0x44t
        0x66t
        0x31t
        0x7t
        0xft
        -0x3ft
        -0x7ft
        -0x18t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x1ct
        -0x65t
        0x29t
        0x3t
        0x42t
        0x77t
        0x6et
        -0x5et
    .end array-data

    :array_4
    .array-data 1
        0x33t
        0x1dt
        -0x1dt
        0x30t
        0x4at
        -0x5ct
        0x51t
        -0x23t
        0x15t
        0xbt
        -0x7t
    .end array-data

    :array_5
    .array-data 1
        0x5ct
        0x6ft
        -0x76t
        0x57t
        0x23t
        -0x36t
        0x30t
        -0x4ft
    .end array-data

    :array_6
    .array-data 1
        0x37t
        -0x56t
        -0x29t
        0x1et
    .end array-data

    :array_7
    .array-data 1
        0x59t
        -0x35t
        -0x46t
        0x7bt
        -0x3ft
        -0x6ct
        0x3ft
        -0x4et
    .end array-data

    :array_8
    .array-data 1
        0x17t
        0x9t
        0x18t
        -0x4ct
        -0x5dt
        -0x21t
        -0x58t
        0x7bt
    .end array-data

    :array_9
    .array-data 1
        0x72t
        0x71t
        0x68t
        -0x25t
        -0x2ft
        -0x55t
        -0x33t
        0x1ft
    .end array-data

    :array_a
    .array-data 1
        -0x79t
        0x6ct
        -0x23t
        -0x55t
        0x18t
        -0x1et
        -0x5bt
        -0x2ft
        -0x71t
        0x67t
        -0x4t
        -0x55t
        0xdt
        -0x1at
        -0x5dt
        -0x39t
        -0x7ct
        0x57t
        -0x2at
        -0x42t
        0x1at
    .end array-data

    nop

    :array_b
    .array-data 1
        -0x1ft
        0x3t
        -0x51t
        -0x32t
        0x7ft
        -0x70t
        -0x36t
        -0x5ct
    .end array-data

    :array_c
    .array-data 1
        0x3at
        -0x23t
        -0x69t
        -0x2at
        0x10t
        0x1ct
        0x1et
        0x16t
        0x1dt
        -0x38t
        -0x75t
        -0x33t
    .end array-data

    :array_d
    .array-data 1
        0x49t
        -0x57t
        -0x8t
        -0x5at
        0x47t
        0x75t
        0x6at
        0x7et
    .end array-data

    :array_e
    .array-data 1
        -0x57t
        -0x49t
        -0x66t
        -0x58t
        0x1dt
    .end array-data

    nop

    :array_f
    .array-data 1
        -0x3bt
        -0x2at
        -0x8t
        -0x33t
        0x71t
        -0x16t
        0x11t
        0x54t
    .end array-data

    :array_10
    .array-data 1
        -0x6ft
        -0x15t
        -0x35t
        0x3ct
    .end array-data

    :array_11
    .array-data 1
        -0x8t
        -0x78t
        -0x5ct
        0x52t
        0x55t
        -0x43t
        -0x66t
        0x34t
    .end array-data

    :array_12
    .array-data 1
        -0x71t
        0x66t
        -0x73t
        -0x22t
        -0x2bt
    .end array-data

    nop

    :array_13
    .array-data 1
        -0x5t
        0xet
        -0x18t
        -0x4dt
        -0x50t
        0xbt
        0x6et
        -0x6t
    .end array-data

    :array_14
    .array-data 1
        -0x52t
        -0x23t
        0x3ft
        -0x47t
        -0x12t
    .end array-data

    nop

    :array_15
    .array-data 1
        -0x28t
        -0x44t
        0x53t
        -0x34t
        -0x75t
        -0x9t
        -0x12t
        0x16t
    .end array-data

    :array_16
    .array-data 1
        0x13t
        -0x23t
        -0x21t
        -0xdt
        -0x4t
        0x74t
        -0x6ft
        0x43t
        0x19t
        -0x3ct
        -0x3dt
    .end array-data

    :array_17
    .array-data 1
        0x72t
        -0x4ft
        -0x4dt
        -0x64t
        -0x75t
        0x36t
        -0x10t
        0x20t
    .end array-data

    :array_18
    .array-data 1
        0x5ft
        0x49t
        -0x25t
        -0x25t
        -0x69t
        0x65t
        0x2t
        0x1ft
        0x7et
        0x48t
        -0x39t
    .end array-data

    :array_19
    .array-data 1
        0x2ct
        0x3ct
        -0x55t
        -0x55t
        -0x8t
        0x17t
        0x76t
        0x6ct
    .end array-data

    :array_1a
    .array-data 1
        -0x37t
        -0x4ct
        -0x45t
        -0x21t
        -0x8t
        0x20t
        0x11t
        -0x13t
        -0x32t
        -0x4dt
        -0x45t
        -0x2ct
        -0x31t
        0x18t
        0x6t
        -0x13t
        -0x26t
        -0x5ft
        -0x49t
        -0x31t
    .end array-data

    :array_1b
    .array-data 1
        -0x44t
        -0x39t
        -0x22t
        -0x54t
        -0x45t
        0x4ct
        0x74t
        -0x74t
    .end array-data

    :array_1c
    .array-data 1
        0x40t
        0x6t
        -0x12t
        -0x7ft
        0x7et
        0x1et
        0x3t
        0x50t
        0x42t
        0x7t
        -0x19t
        -0x7et
        0x64t
    .end array-data

    nop

    :array_1d
    .array-data 1
        0x23t
        0x69t
        -0x80t
        -0x19t
        0x17t
        0x79t
        0x40t
        0x38t
    .end array-data

    :array_1e
    .array-data 1
        0x7ft
        -0x13t
        0x7at
        -0x6ft
        0x6bt
        0x4t
        -0x3bt
        -0x73t
        0x77t
        -0x17t
    .end array-data

    nop

    :array_1f
    .array-data 1
        0x13t
        -0x74t
        0xft
        -0x1t
        0x8t
        0x6ct
        -0x78t
        -0x1et
    .end array-data

    :array_20
    .array-data 1
        -0x28t
        -0x7ct
        0x40t
        0x5ft
        -0x1dt
        0x75t
        0xbt
        -0x2dt
        -0x69t
        -0x21t
    .end array-data

    nop

    :array_21
    .array-data 1
        -0x47t
        -0xat
        0x32t
        0x3et
        -0x66t
        0x5dt
        0x25t
        -0x3t
    .end array-data
.end method
