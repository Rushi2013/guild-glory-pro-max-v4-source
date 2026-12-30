.class public final Lcom/softworks/ytlite/DeviceProfile;
.super Ljava/lang/Object;
.source "DeviceProfile.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDeviceProfile.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceProfile.kt\ncom/softworks/ytlite/DeviceProfile\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,107:1\n1#2:108\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010 \n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u000c\u0018\u00010\u000b2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0012\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0013\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0010\u0010\u0014\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u0015\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0018\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u000b2\u0006\u0010\r\u001a\u00020\u000eR\u0016\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0008\u001a\u0004\u0018\u00010\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/softworks/ytlite/DeviceProfile;",
        "",
        "()V",
        "DEFAULT_PREFIXES",
        "",
        "",
        "[Ljava/lang/String;",
        "PREFS_DEVICE",
        "profile",
        "Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;",
        "activeWindow",
        "Lkotlin/Pair;",
        "",
        "context",
        "Landroid/content/Context;",
        "bandOffsetMs",
        "",
        "filterLongPercent",
        "filterVideoPercent",
        "hbOffset",
        "load",
        "prefixPercent",
        "prefixes",
        "",
        "tailOffset",
        "typingGap",
        "DeviceProfileData",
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
.field private static final DEFAULT_PREFIXES:[Ljava/lang/String;

.field public static final INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

.field private static final PREFS_DEVICE:Ljava/lang/String;

.field private static profile:Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;


# direct methods
.method static constructor <clinit>()V
    .locals 14

    const/16 v0, 0x15

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/DeviceProfile;->PREFS_DEVICE:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/DeviceProfile;

    invoke-direct {v0}, Lcom/softworks/ytlite/DeviceProfile;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/DeviceProfile;->INSTANCE:Lcom/softworks/ytlite/DeviceProfile;

    .line 36
    nop

    .line 37
    const/4 v0, 0x7

    new-array v2, v0, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v2, 0x5

    new-array v3, v2, [B

    fill-array-data v3, :array_4

    new-array v5, v1, [B

    fill-array-data v5, :array_5

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    const/4 v3, 0x4

    new-array v6, v3, [B

    fill-array-data v6, :array_6

    new-array v7, v1, [B

    fill-array-data v7, :array_7

    invoke-static {v6, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    new-array v7, v1, [B

    fill-array-data v7, :array_8

    new-array v8, v1, [B

    fill-array-data v8, :array_9

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    .line 38
    new-array v8, v3, [B

    fill-array-data v8, :array_a

    new-array v9, v1, [B

    fill-array-data v9, :array_b

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    .line 37
    nop

    .line 38
    new-array v2, v2, [B

    fill-array-data v2, :array_c

    new-array v9, v1, [B

    fill-array-data v9, :array_d

    invoke-static {v2, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    .line 37
    nop

    .line 38
    new-array v2, v3, [B

    fill-array-data v2, :array_e

    new-array v3, v1, [B

    fill-array-data v3, :array_f

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    .line 37
    nop

    .line 38
    new-array v2, v0, [B

    fill-array-data v2, :array_10

    new-array v3, v1, [B

    fill-array-data v3, :array_11

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    .line 37
    nop

    .line 39
    new-array v2, v0, [B

    fill-array-data v2, :array_12

    new-array v3, v1, [B

    fill-array-data v3, :array_13

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    .line 37
    nop

    .line 39
    new-array v0, v0, [B

    fill-array-data v0, :array_14

    new-array v1, v1, [B

    fill-array-data v1, :array_15

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    filled-new-array/range {v4 .. v13}, [Ljava/lang/String;

    move-result-object v0

    .line 37
    nop

    .line 36
    sput-object v0, Lcom/softworks/ytlite/DeviceProfile;->DEFAULT_PREFIXES:[Ljava/lang/String;

    return-void

    :array_0
    .array-data 1
        0x75t
        -0x28t
        0x19t
        -0x43t
        -0x62t
        0x66t
        0x16t
        0x24t
        0x69t
        -0x26t
        0x1ct
        -0x49t
        -0x71t
        0x5ct
        0x39t
        0x32t
        0x63t
        -0x36t
        0x1ct
        -0x48t
        -0x71t
    .end array-data

    nop

    :array_1
    .array-data 1
        0xct
        -0x54t
        0x75t
        -0x2ct
        -0x16t
        0x3t
        0x49t
        0x40t
    .end array-data

    :array_2
    .array-data 1
        0x32t
        -0x6at
        0x10t
        -0x36t
        0x4ft
        -0x3at
        0x4at
    .end array-data

    :array_3
    .array-data 1
        0x5at
        -0x7t
        0x67t
        -0x16t
        0x3bt
        -0x57t
        0x6at
        -0x6et
    .end array-data

    :array_4
    .array-data 1
        0x5bt
        0x13t
        -0x2at
        0x4ct
        -0x73t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x39t
        0x76t
        -0x5bt
        0x38t
        -0x53t
        -0x71t
        0x60t
        0x3et
    .end array-data

    :array_6
    .array-data 1
        0x47t
        -0x6at
        -0x67t
        0x3ct
    .end array-data

    :array_7
    .array-data 1
        0x29t
        -0xdt
        -0x12t
        0x1ct
        0x5bt
        -0x4ct
        -0x6t
        0x25t
    .end array-data

    :array_8
    .array-data 1
        -0x2dt
        -0x28t
        0x55t
        0x32t
        -0x6ft
        0x18t
        -0x6ft
        0x51t
    .end array-data

    :array_9
    .array-data 1
        -0x5ct
        -0x49t
        0x27t
        0x59t
        -0x8t
        0x76t
        -0xat
        0x71t
    .end array-data

    :array_a
    .array-data 1
        0x16t
        0x77t
        -0x62t
        -0x43t
    .end array-data

    :array_b
    .array-data 1
        0x62t
        0x5t
        -0x19t
        -0x63t
        0xet
        0x9t
        -0x15t
        -0x39t
    .end array-data

    :array_c
    .array-data 1
        -0x75t
        0x3et
        -0x47t
        -0x73t
        -0x38t
    .end array-data

    nop

    :array_d
    .array-data 1
        -0x12t
        0x5ft
        -0x36t
        -0xct
        -0x18t
        -0x2at
        0x38t
        -0x60t
    .end array-data

    :array_e
    .array-data 1
        -0x3at
        0x57t
        0x2t
        0x1dt
    .end array-data

    :array_f
    .array-data 1
        -0x4et
        0x38t
        0x72t
        0x3dt
        -0x76t
        -0x78t
        0x5t
        -0x76t
    .end array-data

    :array_10
    .array-data 1
        0x2t
        -0x5ft
        -0x4et
        0x1ft
        0x26t
        0x25t
        0x3t
    .end array-data

    :array_11
    .array-data 1
        0x63t
        -0x3et
        -0x3at
        0x6at
        0x47t
        0x49t
        0x23t
        0x10t
    .end array-data

    :array_12
    .array-data 1
        -0x4bt
        -0x34t
        0x16t
        -0x3ct
        -0x73t
        -0x44t
        -0x3ct
    .end array-data

    :array_13
    .array-data 1
        -0x27t
        -0x53t
        0x62t
        -0x5ft
        -0x2t
        -0x38t
        -0x1ct
        -0x49t
    .end array-data

    :array_14
    .array-data 1
        -0x46t
        -0x7et
        0x2at
        -0x10t
        0x43t
        0x45t
        0x22t
    .end array-data

    :array_15
    .array-data 1
        -0x37t
        -0x15t
        0x47t
        -0x80t
        0x2ft
        0x20t
        0x2t
        0x50t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    .locals 36
    .param p1, "context"    # Landroid/content/Context;

    .line 43
    sget-object v0, Lcom/softworks/ytlite/DeviceProfile;->profile:Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    if-eqz v0, :cond_0

    .line 108
    .local v0, "it":Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    const/4 v1, 0x0

    .line 43
    .local v1, "$i$a$-let-DeviceProfile$load$1":I
    return-object v0

    .line 44
    .end local v0    # "it":Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    .end local v1    # "$i$a$-let-DeviceProfile$load$1":I
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/DeviceProfile;->PREFS_DEVICE:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 45
    .local v0, "p":Landroid/content/SharedPreferences;
    new-instance v1, Ljava/util/Random;

    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    .line 46
    const/16 v4, 0xc

    new-array v4, v4, [B

    fill-array-data v4, :array_0

    const/16 v5, 0x8

    new-array v6, v5, [B

    fill-array-data v6, :array_1

    invoke-static {v4, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 47
    const/16 v3, 0xb

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v4, v5, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const-wide/16 v4, 0x0

    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 45
    xor-long/2addr v2, v4

    invoke-direct {v1, v2, v3}, Ljava/util/Random;-><init>(J)V

    .line 49
    .local v1, "r":Ljava/util/Random;
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v2

    const-wide/16 v4, 0xa1

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v2

    const-wide/16 v6, 0x50

    add-long/2addr v2, v6

    .line 50
    .local v2, "tMin":J
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v6

    invoke-static {v6, v7, v4, v5}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v4

    const-wide/16 v6, 0x154

    add-long/2addr v4, v6

    .line 52
    .local v4, "tMax":J
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v6

    const-wide/16 v8, 0x5dd

    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v6

    .line 54
    .local v6, "hb":J
    sget-object v8, Lcom/softworks/ytlite/DeviceProfile;->DEFAULT_PREFIXES:[Ljava/lang/String;

    invoke-static {v8}, Lkotlin/collections/ArraysKt;->toMutableList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v13

    .line 55
    .local v13, "pool":Ljava/util/List;
    invoke-interface {v13}, Ljava/util/List;->size()I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    if-ltz v8, :cond_2

    :cond_1
    move v9, v8

    .local v9, "i":I
    add-int/lit8 v8, v8, -0x1

    .line 56
    invoke-virtual {v1}, Ljava/util/Random;->nextInt()I

    move-result v10

    add-int/lit8 v11, v9, 0x1

    invoke-static {v10, v11}, Ljava/lang/Math;->floorMod(II)I

    move-result v10

    .line 57
    .local v10, "j":I
    invoke-interface {v13, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    .local v11, "tmp":Ljava/lang/String;
    invoke-interface {v13, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    invoke-interface {v13, v9, v12}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v13, v10, v11}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 55
    .end local v10    # "j":I
    .end local v11    # "tmp":Ljava/lang/String;
    if-gez v8, :cond_1

    .line 59
    .end local v9    # "i":I
    :cond_2
    move-object v8, v13

    check-cast v8, Ljava/lang/Iterable;

    const/4 v9, 0x5

    invoke-static {v8, v9}, Lkotlin/collections/CollectionsKt;->take(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v25

    .local v25, "prefixes":Ljava/util/List;
    move-object/from16 v15, v25

    .line 61
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v8

    const-wide/16 v10, 0x9

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v8

    long-to-int v8, v8

    add-int/lit8 v8, v8, 0x9

    const/4 v9, 0x4

    sub-int/2addr v8, v9

    const/4 v12, 0x3

    const/16 v14, 0xf

    invoke-static {v8, v12, v14}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v26

    .local v26, "fv":I
    move/from16 v17, v26

    .line 62
    move-object/from16 v27, v13

    .end local v13    # "pool":Ljava/util/List;
    .local v27, "pool":Ljava/util/List;
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v12

    invoke-static {v12, v13, v10, v11}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v10

    long-to-int v10, v10

    add-int/lit8 v10, v10, 0x9

    sub-int/2addr v10, v9

    const/4 v8, 0x3

    invoke-static {v10, v8, v14}, Lkotlin/ranges/RangesKt;->coerceIn(III)I

    move-result v28

    .local v28, "fl":I
    move/from16 v18, v28

    .line 64
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v10

    const-wide/16 v12, 0xfa1

    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v10

    const-wide/16 v12, 0x7d0

    sub-long v29, v10, v12

    .local v29, "bandMs":J
    move-wide/from16 v19, v29

    .line 65
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v10

    const-wide/16 v12, 0x3

    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v10

    const-wide/16 v12, 0x1

    sub-long/2addr v10, v12

    long-to-int v13, v10

    .local v13, "tailOff":I
    move/from16 v21, v13

    .line 67
    const/16 v31, 0x0

    .local v31, "we":Z
    move/from16 v22, v31

    .line 68
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v10

    .line 69
    nop

    .line 68
    invoke-static {v10, v11, v9}, Lcom/softworks/ytlite/DeviceProfile$$ExternalSyntheticBackport0;->m(JI)I

    move-result v8

    .line 69
    nop

    .line 68
    add-int/lit8 v32, v8, 0x6

    .local v32, "wLen":I
    move/from16 v24, v32

    .line 70
    invoke-virtual {v1}, Ljava/util/Random;->nextLong()J

    move-result-wide v8

    const-wide/16 v10, 0x18

    invoke-static {v8, v9, v10, v11}, Ljava/lang/Math;->floorMod(JJ)J

    move-result-wide v8

    long-to-int v14, v8

    .local v14, "wStart":I
    move/from16 v23, v14

    .line 72
    new-instance v33, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-object/from16 v8, v33

    .line 73
    const/16 v16, 0xc

    .line 74
    nop

    .line 72
    move-wide v9, v2

    move-wide v11, v4

    move/from16 v34, v13

    move/from16 v35, v14

    .end local v13    # "tailOff":I
    .end local v14    # "wStart":I
    .local v34, "tailOff":I
    .local v35, "wStart":I
    move-wide v13, v6

    invoke-direct/range {v8 .. v24}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;-><init>(JJJLjava/util/List;IIIJIZII)V

    .line 76
    .local v8, "data":Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    sput-object v8, Lcom/softworks/ytlite/DeviceProfile;->profile:Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    .line 77
    return-object v8

    :array_0
    .array-data 1
        0x59t
        0x21t
        0x15t
        0x5ct
        0x5t
        0x3ft
        0x78t
        0x35t
        0x52t
        0x30t
        0x1ft
        0x46t
    .end array-data

    :array_1
    .array-data 1
        0x20t
        0x55t
        0x79t
        0x35t
        0x71t
        0x5at
        0x27t
        0x45t
    .end array-data

    :array_2
    .array-data 1
        0x57t
        0x79t
        -0x5t
        -0x61t
        -0xat
        -0x4dt
        -0x36t
        -0x69t
        0x56t
        0x79t
        -0x17t
    .end array-data

    :array_3
    .array-data 1
        0x33t
        0x1ct
        -0x73t
        -0xat
        -0x6bt
        -0x2at
        -0x6bt
        -0x1ct
    .end array-data
.end method


# virtual methods
.method public final activeWindow(Landroid/content/Context;)Lkotlin/Pair;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 103
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    .line 104
    .local v0, "d":Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getWindowEnabled()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getWindowStartHour()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getWindowStartHour()I

    move-result v2

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getWindowLenHours()I

    move-result v3

    add-int/2addr v2, v3

    rem-int/lit8 v2, v2, 0x18

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    return-object v1

    :array_0
    .array-data 1
        0x5at
        -0x4at
        -0x61t
        0x2at
        0x2bt
        0x2et
        0x6t
    .end array-data

    :array_1
    .array-data 1
        0x39t
        -0x27t
        -0xft
        0x5et
        0x4et
        0x56t
        0x72t
        0x3ft
    .end array-data
.end method

.method public final bandOffsetMs(Landroid/content/Context;)J
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getBandOffsetMs()J

    move-result-wide v0

    return-wide v0

    nop

    :array_0
    .array-data 1
        -0xat
        0x2t
        0x59t
        0x62t
        -0x73t
        0x6at
        0xft
    .end array-data

    :array_1
    .array-data 1
        -0x6bt
        0x6dt
        0x37t
        0x16t
        -0x18t
        0x12t
        0x7bt
        0x1at
    .end array-data
.end method

.method public final filterLongPercent(Landroid/content/Context;)I
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 95
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getFilterLongPercent()I

    move-result v0

    return v0

    nop

    :array_0
    .array-data 1
        0x31t
        -0xbt
        -0x4et
        0x74t
        -0x29t
        0x11t
        -0x3ct
    .end array-data

    :array_1
    .array-data 1
        0x52t
        -0x66t
        -0x24t
        0x0t
        -0x4et
        0x69t
        -0x50t
        -0xct
    .end array-data
.end method

.method public final filterVideoPercent(Landroid/content/Context;)I
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getFilterVideoPercent()I

    move-result v0

    return v0

    nop

    :array_0
    .array-data 1
        0x41t
        0x26t
        -0xet
        0x43t
        -0x29t
        -0x1ct
        -0x6t
    .end array-data

    :array_1
    .array-data 1
        0x22t
        0x49t
        -0x64t
        0x37t
        -0x4et
        -0x64t
        -0x72t
        0x43t
    .end array-data
.end method

.method public final hbOffset(Landroid/content/Context;)J
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 87
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getHbOffset()J

    move-result-wide v0

    return-wide v0

    nop

    :array_0
    .array-data 1
        -0x74t
        -0x76t
        -0x31t
        0x41t
        0x0t
        0x0t
        0x21t
    .end array-data

    :array_1
    .array-data 1
        -0x11t
        -0x1bt
        -0x5ft
        0x35t
        0x65t
        0x78t
        0x55t
        0x5dt
    .end array-data
.end method

.method public final prefixPercent(Landroid/content/Context;)I
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getPrefixPercent()I

    move-result v0

    return v0

    nop

    :array_0
    .array-data 1
        0x4ct
        0xdt
        0xat
        -0x73t
        -0x7bt
        0x9t
        0x1ct
    .end array-data

    :array_1
    .array-data 1
        0x2ft
        0x62t
        0x64t
        -0x7t
        -0x20t
        0x71t
        0x68t
        -0x63t
    .end array-data
.end method

.method public final prefixes(Landroid/content/Context;)Ljava/util/List;
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 90
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getPrefixes()Ljava/util/List;

    move-result-object v0

    return-object v0

    nop

    :array_0
    .array-data 1
        0x9t
        -0x19t
        -0x61t
        0x3et
        -0x42t
        0x7dt
        -0x18t
    .end array-data

    :array_1
    .array-data 1
        0x6at
        -0x78t
        -0xft
        0x4at
        -0x25t
        0x5t
        -0x64t
        -0x37t
    .end array-data
.end method

.method public final tailOffset(Landroid/content/Context;)I
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 99
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getTailOffset()I

    move-result v0

    return v0

    nop

    :array_0
    .array-data 1
        0x3ft
        -0x22t
        0x6t
        -0x33t
        -0x46t
        0xet
        -0x1dt
    .end array-data

    :array_1
    .array-data 1
        0x5ct
        -0x4ft
        0x68t
        -0x47t
        -0x21t
        0x76t
        -0x69t
        -0x7t
    .end array-data
.end method

.method public final typingGap(Landroid/content/Context;)Lkotlin/Pair;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Lkotlin/Pair<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/DeviceProfile;->load(Landroid/content/Context;)Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;

    move-result-object v0

    .line 83
    .local v0, "d":Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;
    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getTypingBaseMin()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0}, Lcom/softworks/ytlite/DeviceProfile$DeviceProfileData;->getTypingBaseMax()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/TuplesKt;->to(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    return-object v1

    nop

    :array_0
    .array-data 1
        0x7ct
        -0x49t
        0x49t
        0x65t
        -0x62t
        -0x3ct
        0x7ft
    .end array-data

    :array_1
    .array-data 1
        0x1ft
        -0x28t
        0x27t
        0x11t
        -0x5t
        -0x44t
        0xbt
        -0x4t
    .end array-data
.end method
