.class public final Lcom/softworks/ytlite/Heartbeat;
.super Ljava/lang/Object;
.source "Heartbeat.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0010\u0006\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\"\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u0013J\u001e\u0010 \u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010%\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0004J\u000e\u0010\'\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010(\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\u0004J\u0016\u0010)\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0018\u0010*\u001a\n ,*\u0004\u0018\u00010+0+2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u000e\u0010-\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010.\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0008\u0010/\u001a\u00020\u0004H\u0002J\u0014\u00100\u001a\u0008\u0012\u0004\u0012\u00020\u0004012\u0006\u0010\u0012\u001a\u00020\u0013J\u0014\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u0004012\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u00103\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0016\u00104\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004J\u0016\u00105\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000c\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u00066"
    }
    d2 = {
        "Lcom/softworks/ytlite/Heartbeat;",
        "",
        "()V",
        "KEY_BOT_WALL_TS",
        "",
        "KEY_COUNT",
        "KEY_CURRENT",
        "KEY_DAY",
        "KEY_DAY_TARGET",
        "KEY_KW_INDEX",
        "KEY_LAST_FULL_WATCH",
        "KEY_PAUSED",
        "KEY_TS",
        "KEY_USED_BROWSE_KWS",
        "KEY_USED_KWS",
        "KEY_VID_PREFIX",
        "advanceKeywordIndex",
        "",
        "c",
        "Landroid/content/Context;",
        "botWallRemainingMs",
        "",
        "clear",
        "countToday",
        "",
        "dayTarget",
        "isAlive",
        "",
        "isFreshView",
        "isVidFresh",
        "vid",
        "keywordIndex",
        "mark",
        "paused",
        "currentSec",
        "",
        "markBotWall",
        "markBrowseKeywordUsed",
        "kw",
        "markFullWatchFinished",
        "markKeywordUsed",
        "markVidPlayed",
        "prefs",
        "Landroid/content/SharedPreferences;",
        "kotlin.jvm.PlatformType",
        "registerSession",
        "resetUsedKeywords",
        "today",
        "usedBrowseKeywords",
        "",
        "usedKeywords",
        "vidCountToday",
        "vidDayTarget",
        "vidLastPlay",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/Heartbeat;

.field private static final KEY_BOT_WALL_TS:Ljava/lang/String;

.field private static final KEY_COUNT:Ljava/lang/String;

.field private static final KEY_CURRENT:Ljava/lang/String;

.field private static final KEY_DAY:Ljava/lang/String;

.field private static final KEY_DAY_TARGET:Ljava/lang/String;

.field private static final KEY_KW_INDEX:Ljava/lang/String;

.field private static final KEY_LAST_FULL_WATCH:Ljava/lang/String;

.field private static final KEY_PAUSED:Ljava/lang/String;

.field private static final KEY_TS:Ljava/lang/String;

.field private static final KEY_USED_BROWSE_KWS:Ljava/lang/String;

.field private static final KEY_USED_KWS:Ljava/lang/String;

.field private static final KEY_VID_PREFIX:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x5

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_TS:Ljava/lang/String;

    const/16 v1, 0x9

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_PAUSED:Ljava/lang/String;

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v2, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_CURRENT:Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v2, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    new-array v0, v2, [B

    fill-array-data v0, :array_8

    new-array v1, v2, [B

    fill-array-data v1, :array_9

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    const/16 v0, 0xd

    new-array v0, v0, [B

    fill-array-data v0, :array_a

    new-array v1, v2, [B

    fill-array-data v1, :array_b

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY_TARGET:Ljava/lang/String;

    const/16 v0, 0xb

    new-array v1, v0, [B

    fill-array-data v1, :array_c

    new-array v3, v2, [B

    fill-array-data v3, :array_d

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_KW_INDEX:Ljava/lang/String;

    new-array v0, v0, [B

    fill-array-data v0, :array_e

    new-array v1, v2, [B

    fill-array-data v1, :array_f

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    const/16 v0, 0x12

    new-array v1, v0, [B

    fill-array-data v1, :array_10

    new-array v3, v2, [B

    fill-array-data v3, :array_11

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sput-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    new-array v0, v0, [B

    fill-array-data v0, :array_12

    new-array v1, v2, [B

    fill-array-data v1, :array_13

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_LAST_FULL_WATCH:Ljava/lang/String;

    const/16 v0, 0xe

    new-array v0, v0, [B

    fill-array-data v0, :array_14

    new-array v1, v2, [B

    fill-array-data v1, :array_15

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_BOT_WALL_TS:Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_16

    new-array v1, v2, [B

    fill-array-data v1, :array_17

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->KEY_VID_PREFIX:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/Heartbeat;

    invoke-direct {v0}, Lcom/softworks/ytlite/Heartbeat;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    return-void

    nop

    :array_0
    .array-data 1
        -0x52t
        -0x78t
        -0x5ct
        -0x4bt
        0x28t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x3at
        -0x16t
        -0x5t
        -0x3ft
        0x5bt
        -0x5ft
        0x9t
        0x26t
    .end array-data

    :array_2
    .array-data 1
        -0x3et
        0x70t
        -0x4ft
        -0x57t
        0x51t
        0x7et
        -0x14t
        -0x4et
        -0x32t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x56t
        0x12t
        -0x12t
        -0x27t
        0x30t
        0xbt
        -0x61t
        -0x29t
    .end array-data

    :array_4
    .array-data 1
        0x64t
        -0x1bt
        -0x3et
        -0x60t
        -0x34t
    .end array-data

    nop

    :array_5
    .array-data 1
        0xct
        -0x79t
        -0x63t
        -0x3dt
        -0x48t
        0x20t
        0x46t
        -0x57t
    .end array-data

    :array_6
    .array-data 1
        -0x30t
        -0x1at
        -0x67t
        0x2t
        0x3ft
        0x6et
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x48t
        -0x7ct
        -0x3at
        0x66t
        0x5et
        0x17t
        0x40t
        0x43t
    .end array-data

    :array_8
    .array-data 1
        0x72t
        0x69t
        0x16t
        0x29t
        0x74t
        -0x48t
        0x48t
        -0x1ct
    .end array-data

    :array_9
    .array-data 1
        0x1at
        0xbt
        0x49t
        0x4at
        0x1bt
        -0x33t
        0x26t
        -0x70t
    .end array-data

    :array_a
    .array-data 1
        0x26t
        0x5et
        -0x7at
        -0x74t
        -0x44t
        -0x6at
        0x48t
        -0x7t
        0x2ft
        0x4et
        -0x42t
        -0x73t
        -0x57t
    .end array-data

    nop

    :array_b
    .array-data 1
        0x4et
        0x3ct
        -0x27t
        -0x18t
        -0x23t
        -0x11t
        0x17t
        -0x73t
    .end array-data

    :array_c
    .array-data 1
        -0x4ct
        -0x4t
        -0x34t
        0x1t
        0x42t
        -0x63t
        0x79t
        -0x2t
        -0x48t
        -0x5t
        -0x15t
    .end array-data

    :array_d
    .array-data 1
        -0x24t
        -0x62t
        -0x6dt
        0x6at
        0x35t
        -0x3et
        0x10t
        -0x70t
    .end array-data

    :array_e
    .array-data 1
        0x1ct
        -0x17t
        0x43t
        0x4dt
        -0x1ct
        0x64t
        -0x80t
        0x2ft
        0x1ft
        -0x4t
        0x6ft
    .end array-data

    :array_f
    .array-data 1
        0x74t
        -0x75t
        0x1ct
        0x38t
        -0x69t
        0x1t
        -0x1ct
        0x70t
    .end array-data

    :array_10
    .array-data 1
        0x38t
        0x7bt
        0x35t
        0x11t
        0x74t
        -0xat
        -0x2at
        0x0t
        0x32t
        0x6bt
        0x5t
        0x13t
        0x74t
        -0xat
        -0x13t
        0x34t
        0x27t
        0x6at
    .end array-data

    nop

    :array_11
    .array-data 1
        0x50t
        0x19t
        0x6at
        0x64t
        0x7t
        -0x6dt
        -0x4et
        0x5ft
    .end array-data

    :array_12
    .array-data 1
        0x77t
        -0x39t
        -0x1bt
        -0x1ft
        0x2t
        -0x16t
        -0x3t
        -0x33t
        0x79t
        -0x30t
        -0x2at
        -0x1ft
        0x3ct
        -0x12t
        -0x18t
        -0x1at
        0x7ct
        -0x33t
    .end array-data

    nop

    :array_13
    .array-data 1
        0x1ft
        -0x5bt
        -0x46t
        -0x73t
        0x63t
        -0x67t
        -0x77t
        -0x6et
    .end array-data

    :array_14
    .array-data 1
        0x43t
        0x26t
        -0x7t
        0x5t
        0x74t
        0x11t
        -0x70t
        0x72t
        0x4at
        0x28t
        -0x36t
        0x38t
        0x6ft
        0x16t
    .end array-data

    nop

    :array_15
    .array-data 1
        0x2bt
        0x44t
        -0x5at
        0x67t
        0x1bt
        0x65t
        -0x31t
        0x5t
    .end array-data

    :array_16
    .array-data 1
        -0x64t
        0x51t
        0x1ft
        -0x5ct
        0x6ct
        -0x7t
        -0x6et
    .end array-data

    :array_17
    .array-data 1
        -0xct
        0x33t
        0x40t
        -0x2et
        0x5t
        -0x63t
        -0x33t
        -0x39t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 2
    .param p1, "c"    # Landroid/content/Context;

    .line 39
    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0

    :array_0
    .array-data 1
        -0x9t
        0x40t
        -0x57t
        0x25t
        0x5ct
        -0x30t
        0x78t
        -0x70t
        -0x4t
        0x51t
        -0x5dt
        0x3ft
    .end array-data

    :array_1
    .array-data 1
        -0x72t
        0x34t
        -0x3bt
        0x4ct
        0x28t
        -0x4bt
        0x27t
        -0x20t
    .end array-data
.end method

.method private final today()Ljava/lang/String;
    .locals 4

    .line 326
    new-instance v0, Ljava/text/SimpleDateFormat;

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    new-array v3, v1, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v0, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v2, Ljava/util/Date;

    invoke-direct {v2}, Ljava/util/Date;-><init>()V

    invoke-virtual {v0, v2}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0xb

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :array_0
    .array-data 1
        0x35t
        -0x54t
        -0x22t
        0x2dt
        0x43t
        -0x7dt
        0x66t
        0x5ft
    .end array-data

    :array_1
    .array-data 1
        0x4ct
        -0x2bt
        -0x59t
        0x54t
        0xet
        -0x32t
        0x2t
        0x3bt
    .end array-data

    :array_2
    .array-data 1
        -0x21t
        0x72t
        0x4ft
        -0x1dt
        -0x6bt
        0x37t
        0x43t
        0x34t
        -0x69t
        0x33t
        0x14t
    .end array-data

    :array_3
    .array-data 1
        -0x47t
        0x1dt
        0x3dt
        -0x72t
        -0xct
        0x43t
        0x6bt
        0x1at
    .end array-data
.end method


# virtual methods
.method public final advanceKeywordIndex(Landroid/content/Context;)V
    .locals 4
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/4 v2, 0x0

    const/16 v3, 0x3e

    aput-byte v3, v1, v2

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 153
    nop

    .line 154
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->KEY_KW_INDEX:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->keywordIndex(Landroid/content/Context;)I

    move-result v3

    add-int/2addr v3, v0

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 155
    :catchall_0
    move-exception v0

    .line 157
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x5dt
        0xft
        -0x15t
        -0x13t
        -0x9t
        0x5t
        -0x28t
        -0x59t
    .end array-data
.end method

.method public final botWallRemainingMs(Landroid/content/Context;)J
    .locals 8
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x6e

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 316
    nop

    .line 317
    const-wide/16 v0, 0x0

    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->KEY_BOT_WALL_TS:Ljava/lang/String;

    invoke-interface {v2, v3, v0, v1}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    .line 318
    .local v2, "ts":J
    cmp-long v4, v2, v0

    if-gtz v4, :cond_0

    goto :goto_0

    .line 320
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v2

    .line 321
    .local v4, "elapsed":J
    const-wide/32 v6, 0x1499700

    sub-long/2addr v6, v4

    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v2    # "ts":J
    .end local v4    # "elapsed":J
    :goto_0
    goto :goto_1

    .line 323
    :catchall_0
    move-exception v2

    .line 316
    :goto_1
    return-wide v0

    :array_0
    .array-data 1
        0xdt
        -0x5bt
        -0xet
        -0x70t
        0x20t
        -0x3et
        0x6at
        -0x4at
    .end array-data
.end method

.method public final clear(Landroid/content/Context;)V
    .locals 3
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x77

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 67
    nop

    .line 68
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_TS:Ljava/lang/String;

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_PAUSED:Ljava/lang/String;

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 69
    :catchall_0
    move-exception v0

    .line 71
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x14t
        -0x35t
        0x2dt
        0xat
        0x46t
        -0x5dt
        0x6dt
        0x2et
    .end array-data
.end method

.method public final countToday(Landroid/content/Context;)I
    .locals 4
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/16 v1, -0x17

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 130
    nop

    .line 131
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 132
    .local v0, "p":Landroid/content/SharedPreferences;
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v2, v1

    goto :goto_0

    .line 133
    .end local v0    # "p":Landroid/content/SharedPreferences;
    :catchall_0
    move-exception v0

    .line 130
    :goto_0
    return v2

    nop

    :array_0
    .array-data 1
        -0x76t
        -0x1t
        0xbt
        0x2bt
        0x55t
        0x63t
        -0x4et
        -0x36t
    .end array-data
.end method

.method public final dayTarget(Landroid/content/Context;)I
    .locals 5
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x1f

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    nop

    .line 139
    const/4 v0, 0x2

    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 140
    .local v1, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 141
    .local v2, "day":Ljava/lang/String;
    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 142
    :cond_0
    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY_TARGET:Ljava/lang/String;

    invoke-interface {v1, v3, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v1    # "p":Landroid/content/SharedPreferences;
    .end local v2    # "day":Ljava/lang/String;
    :goto_0
    goto :goto_1

    .line 143
    :catchall_0
    move-exception v1

    .line 138
    :goto_1
    return v0

    nop

    :array_0
    .array-data 1
        -0x7et
        0x5dt
        -0x2at
        0xft
        -0x18t
        0x5at
        0x66t
        -0x61t
    .end array-data
.end method

.method public final isAlive(Landroid/content/Context;)Z
    .locals 10
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/16 v2, 0x52

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    nop

    .line 56
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 57
    .local v1, "p":Landroid/content/SharedPreferences;
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->KEY_TS:Ljava/lang/String;

    const-wide/16 v4, 0x0

    invoke-interface {v1, v2, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v6

    .line 58
    .local v6, "ts":J
    cmp-long v2, v6, v4

    if-lez v2, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v6

    const-wide/32 v8, 0x1b7740

    cmp-long v2, v4, v8

    if-gez v2, :cond_0

    .line 59
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->KEY_PAUSED:Ljava/lang/String;

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    .end local v1    # "p":Landroid/content/SharedPreferences;
    .end local v6    # "ts":J
    :goto_0
    move v3, v0

    goto :goto_1

    .line 60
    :catchall_0
    move-exception v0

    .line 61
    .local v0, "_":Ljava/lang/Throwable;
    nop

    .line 55
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_1
    return v3

    :array_0
    .array-data 1
        0x31t
        -0x66t
        -0xdt
        -0x4et
        -0x6dt
        -0x58t
        0x15t
        -0x3t
    .end array-data
.end method

.method public final isFreshView(Landroid/content/Context;)Z
    .locals 17
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/4 v2, 0x5

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 78
    nop

    .line 79
    :try_start_0
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 80
    .local v1, "p":Landroid/content/SharedPreferences;
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v4

    .line 83
    .local v4, "day":Ljava/lang/String;
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY_TARGET:Ljava/lang/String;

    invoke-interface {v1, v5, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    .line 84
    .local v5, "dayTarget":I
    if-gtz v5, :cond_0

    const/4 v5, 0x2

    .line 86
    :cond_0
    sget-object v6, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    const/4 v7, 0x0

    invoke-interface {v1, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1

    move v6, v3

    goto :goto_0

    :cond_1
    sget-object v6, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    invoke-interface {v1, v6, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v6

    .line 87
    .local v6, "count":I
    :goto_0
    if-ge v6, v5, :cond_2

    move v7, v0

    goto :goto_1

    :cond_2
    move v7, v3

    .line 88
    .local v7, "freshCapOk":Z
    :goto_1
    sget-object v8, Lcom/softworks/ytlite/Heartbeat;->KEY_LAST_FULL_WATCH:Ljava/lang/String;

    const-wide/16 v9, 0x0

    invoke-interface {v1, v8, v9, v10}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v11

    .line 89
    .local v11, "lastFull":J
    nop

    .line 90
    new-instance v8, Ljava/util/Random;

    invoke-direct {v8}, Ljava/util/Random;-><init>()V

    invoke-virtual {v8}, Ljava/util/Random;->nextLong()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Math;->abs(J)J

    move-result-wide v13

    .line 91
    nop

    .line 90
    const-wide/32 v15, 0xdbba00

    rem-long/2addr v13, v15

    .line 89
    const-wide/32 v15, 0x1b77400

    add-long/2addr v13, v15

    .line 92
    .local v13, "window":J
    if-eqz v7, :cond_4

    cmp-long v8, v11, v9

    if-eqz v8, :cond_3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-long/2addr v8, v11

    cmp-long v8, v8, v13

    if-ltz v8, :cond_4

    :cond_3
    goto :goto_2

    :cond_4
    move v0, v3

    .end local v1    # "p":Landroid/content/SharedPreferences;
    .end local v4    # "day":Ljava/lang/String;
    .end local v5    # "dayTarget":I
    .end local v6    # "count":I
    .end local v7    # "freshCapOk":Z
    .end local v11    # "lastFull":J
    .end local v13    # "window":J
    :goto_2
    move v3, v0

    goto :goto_3

    .line 93
    :catchall_0
    move-exception v0

    .line 94
    .local v0, "_":Ljava/lang/Throwable;
    nop

    .line 78
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_3
    return v3

    :array_0
    .array-data 1
        0x66t
        0x1ct
        -0x2t
        -0x3t
        0x6ct
        0x38t
        -0xft
        -0x6ct
    .end array-data
.end method

.method public final isVidFresh(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 10
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "vid"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/16 v2, 0xd

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v4, v2, [B

    fill-array-data v4, :array_0

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x3

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 292
    nop

    .line 293
    :try_start_0
    invoke-virtual {p0, p1, p2}, Lcom/softworks/ytlite/Heartbeat;->vidDayTarget(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    .line 294
    .local v1, "cap":I
    invoke-virtual {p0, p1, p2}, Lcom/softworks/ytlite/Heartbeat;->vidCountToday(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    .line 295
    .local v2, "count":I
    invoke-virtual {p0, p1, p2}, Lcom/softworks/ytlite/Heartbeat;->vidLastPlay(Landroid/content/Context;Ljava/lang/String;)J

    move-result-wide v4

    .line 296
    .local v4, "last":J
    nop

    .line 297
    new-instance v6, Ljava/util/Random;

    invoke-direct {v6}, Ljava/util/Random;-><init>()V

    invoke-virtual {v6}, Ljava/util/Random;->nextLong()J

    move-result-wide v6

    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    move-result-wide v6

    .line 298
    nop

    .line 297
    const-wide/32 v8, 0xdbba00

    rem-long/2addr v6, v8

    .line 296
    const-wide/32 v8, 0x1b77400

    add-long/2addr v6, v8

    .line 299
    .local v6, "window":J
    if-ge v2, v1, :cond_1

    const-wide/16 v8, 0x0

    cmp-long v8, v4, v8

    if-eqz v8, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-long/2addr v8, v4

    cmp-long v8, v8, v6

    if-ltz v8, :cond_1

    :cond_0
    goto :goto_0

    :cond_1
    move v0, v3

    .end local v1    # "cap":I
    .end local v2    # "count":I
    .end local v4    # "last":J
    .end local v6    # "window":J
    :goto_0
    move v3, v0

    goto :goto_1

    .line 300
    :catchall_0
    move-exception v0

    .line 292
    :goto_1
    return v3

    nop

    :array_0
    .array-data 1
        0x6et
        0x19t
        -0x64t
        0x6dt
        -0x2ft
        -0x5t
        -0x58t
        -0x29t
    .end array-data

    :array_1
    .array-data 1
        -0x2t
        -0x3et
        0x12t
    .end array-data

    :array_2
    .array-data 1
        -0x78t
        -0x55t
        0x76t
        -0x9t
        -0x20t
        -0x28t
        -0x6t
        -0x40t
    .end array-data
.end method

.method public final keywordIndex(Landroid/content/Context;)I
    .locals 3
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/16 v1, 0x76

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 149
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_KW_INDEX:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    :goto_0
    return v2

    nop

    :array_0
    .array-data 1
        0x15t
        -0x4at
        -0x52t
        -0x6et
        0x33t
        -0xct
        -0x31t
        -0x3at
    .end array-data
.end method

.method public final mark(Landroid/content/Context;ZD)V
    .locals 4
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "paused"    # Z
    .param p3, "currentSec"    # D

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x20

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 43
    nop

    .line 44
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 45
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_TS:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 46
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_PAUSED:Ljava/lang/String;

    invoke-interface {v0, v1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 47
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_CURRENT:Ljava/lang/String;

    double-to-long v2, p3

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 48
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 51
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x43t
        0x22t
        0x3et
        0x5ct
        0x60t
        0x28t
        0x29t
        -0xft
    .end array-data
.end method

.method public final markBotWall(Landroid/content/Context;)V
    .locals 4
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x56

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 308
    nop

    .line 309
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_BOT_WALL_TS:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 310
    :catchall_0
    move-exception v0

    .line 312
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x35t
        -0x53t
        -0x73t
        -0x6t
        0x5t
        0x3t
        -0x12t
        -0x45t
    .end array-data
.end method

.method public final markBrowseKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V
    .locals 6
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "kw"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x23

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 206
    nop

    .line 207
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 208
    .local v0, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 209
    .local v2, "day":Ljava/lang/String;
    const/16 v3, 0x16

    new-array v4, v3, [B

    fill-array-data v4, :array_3

    new-array v5, v1, [B

    fill-array-data v5, :array_4

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    .line 210
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    new-array v3, v3, [B

    fill-array-data v3, :array_5

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 211
    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    invoke-static {p2}, Lkotlin/collections/SetsKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v4

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto :goto_0

    .line 213
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    :cond_1
    invoke-static {v1, p2}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    .line 214
    .local v1, "merged":Ljava/util/Set;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    invoke-interface {v3, v4, v1}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "p":Landroid/content/SharedPreferences;
    .end local v1    # "merged":Ljava/util/Set;
    .end local v2    # "day":Ljava/lang/String;
    goto :goto_0

    .line 216
    :catchall_0
    move-exception v0

    .line 218
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x42t
        -0x1ct
        -0x6bt
        -0x21t
        -0x38t
        0x6ct
        -0x3at
        0x79t
    .end array-data

    :array_1
    .array-data 1
        0x2bt
        0x6ft
    .end array-data

    nop

    :array_2
    .array-data 1
        0x40t
        0x18t
        -0x20t
        -0x8t
        -0x1ft
        -0x62t
        0x1ft
        0x2bt
    .end array-data

    :array_3
    .array-data 1
        -0x27t
        -0x20t
        0x43t
        -0x6t
        -0x17t
        -0x54t
        -0x3ft
        -0x51t
        -0x2dt
        -0x10t
        0x73t
        -0x8t
        -0x17t
        -0x54t
        -0x6t
        -0x65t
        -0x3at
        -0xft
        0x43t
        -0x15t
        -0x5t
        -0x50t
    .end array-data

    nop

    :array_4
    .array-data 1
        -0x4ft
        -0x7et
        0x1ct
        -0x71t
        -0x66t
        -0x37t
        -0x5bt
        -0x10t
    .end array-data

    :array_5
    .array-data 1
        0x63t
        -0x78t
        -0x8t
        -0x3et
        0x25t
        -0x51t
        -0x1ft
        -0x7et
        0x69t
        -0x68t
        -0x38t
        -0x40t
        0x25t
        -0x51t
        -0x26t
        -0x4at
        0x7ct
        -0x67t
        -0x8t
        -0x2dt
        0x37t
        -0x4dt
    .end array-data

    nop

    :array_6
    .array-data 1
        0xbt
        -0x16t
        -0x59t
        -0x49t
        0x56t
        -0x36t
        -0x7bt
        -0x23t
    .end array-data
.end method

.method public final markFullWatchFinished(Landroid/content/Context;)V
    .locals 4
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x41

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 101
    nop

    .line 102
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_LAST_FULL_WATCH:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 103
    :catchall_0
    move-exception v0

    .line 105
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x22t
        0x63t
        -0x7at
        0x77t
        -0x4at
        0x6at
        0x70t
        -0x21t
    .end array-data
.end method

.method public final markKeywordUsed(Landroid/content/Context;Ljava/lang/String;)V
    .locals 6
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "kw"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x49

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 173
    nop

    .line 174
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 175
    .local v0, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 176
    .local v2, "day":Ljava/lang/String;
    const/16 v3, 0xf

    new-array v4, v3, [B

    fill-array-data v4, :array_3

    new-array v5, v1, [B

    fill-array-data v5, :array_4

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    invoke-interface {v0, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    .line 178
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    new-array v3, v3, [B

    fill-array-data v3, :array_5

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 179
    sget-object v3, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    invoke-static {p2}, Lkotlin/collections/SetsKt;->setOf(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v4

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto :goto_0

    .line 181
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    :cond_1
    invoke-static {v1, p2}, Lkotlin/collections/SetsKt;->plus(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    .line 182
    .local v1, "merged":Ljava/util/Set;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    invoke-interface {v3, v4, v1}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "p":Landroid/content/SharedPreferences;
    .end local v1    # "merged":Ljava/util/Set;
    .end local v2    # "day":Ljava/lang/String;
    goto :goto_0

    .line 184
    :catchall_0
    move-exception v0

    .line 186
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x2ct
        0x38t
        -0x4ft
        0x44t
        -0x6bt
        -0x2dt
        -0x58t
        0x5bt
    .end array-data

    :array_1
    .array-data 1
        0x19t
        -0x3at
    .end array-data

    nop

    :array_2
    .array-data 1
        0x72t
        -0x4ft
        0x7ct
        -0x61t
        0x22t
        0x79t
        0x10t
        -0x12t
    .end array-data

    :array_3
    .array-data 1
        -0x1bt
        0x44t
        -0x51t
        -0x7dt
        -0x40t
        -0x19t
        0xbt
        0xbt
        -0x1at
        0x51t
        -0x7dt
        -0x57t
        -0x29t
        -0x1dt
        0x16t
    .end array-data

    :array_4
    .array-data 1
        -0x73t
        0x26t
        -0x10t
        -0xat
        -0x4dt
        -0x7et
        0x6ft
        0x54t
    .end array-data

    :array_5
    .array-data 1
        -0x6bt
        -0x3ft
        0x53t
        -0xdt
        0x1at
        -0x1ft
        -0x72t
        -0x5bt
        -0x6at
        -0x2ct
        0x7ft
        -0x27t
        0xdt
        -0x1bt
        -0x6dt
    .end array-data

    :array_6
    .array-data 1
        -0x3t
        -0x5dt
        0xct
        -0x7at
        0x69t
        -0x7ct
        -0x16t
        -0x6t
    .end array-data
.end method

.method public final markVidPlayed(Landroid/content/Context;Ljava/lang/String;)V
    .locals 10
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "vid"    # Ljava/lang/String;

    const-string v0, "_day"

    const-string v1, "hb_vid_"

    const/4 v2, 0x1

    new-array v3, v2, [B

    const/16 v4, 0x56

    const/4 v5, 0x0

    aput-byte v4, v3, v5

    const/16 v4, 0x8

    new-array v6, v4, [B

    fill-array-data v6, :array_0

    invoke-static {v3, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x3

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 268
    nop

    .line 269
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    .line 270
    .local v3, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v4

    .line 271
    .local v4, "day":Ljava/lang/String;
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    invoke-interface {v3, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v7, "_last"

    const-string v8, "_count"

    if-nez v6, :cond_0

    .line 272
    :try_start_1
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 273
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5, v2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 274
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-interface {v0, v1, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 275
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto :goto_0

    .line 277
    :cond_0
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v3, v8, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    add-int/2addr v5, v2

    invoke-interface {v0, v6, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 278
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-interface {v0, v1, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 279
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v3    # "p":Landroid/content/SharedPreferences;
    .end local v4    # "day":Ljava/lang/String;
    goto :goto_0

    .line 281
    :catchall_0
    move-exception v0

    .line 282
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x35t
        0x76t
        -0x70t
        -0x2ft
        -0x3at
        -0x47t
        -0x52t
        0x39t
    .end array-data

    :array_1
    .array-data 1
        0x47t
        0x2ct
        -0x37t
    .end array-data

    :array_2
    .array-data 1
        0x31t
        0x45t
        -0x53t
        -0x72t
        -0x37t
        -0x3at
        0x4at
        0x57t
    .end array-data
.end method

.method public final registerSession(Landroid/content/Context;)V
    .locals 7
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/16 v2, -0x80

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 109
    nop

    .line 110
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 111
    .local v1, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 112
    .local v2, "day":Ljava/lang/String;
    sget-object v4, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    const/4 v5, 0x0

    invoke-interface {v1, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    .line 114
    nop

    .line 115
    new-instance v3, Ljava/util/Random;

    invoke-direct {v3}, Ljava/util/Random;-><init>()V

    invoke-virtual {v3}, Ljava/util/Random;->nextInt()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    .line 116
    nop

    .line 115
    rem-int/lit8 v3, v3, 0x3

    .line 114
    add-int/lit8 v3, v3, 0x2

    .line 117
    .local v3, "target":I
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY:Ljava/lang/String;

    invoke-interface {v4, v5, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 118
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->KEY_DAY_TARGET:Ljava/lang/String;

    invoke-interface {v4, v5, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    .line 119
    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    invoke-interface {v4, v5, v0}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 120
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .end local v3    # "target":I
    goto :goto_0

    .line 122
    :cond_0
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v4

    sget-object v5, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    sget-object v6, Lcom/softworks/ytlite/Heartbeat;->KEY_COUNT:Ljava/lang/String;

    invoke-interface {v1, v6, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v3

    add-int/2addr v3, v0

    invoke-interface {v4, v5, v3}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v1    # "p":Landroid/content/SharedPreferences;
    .end local v2    # "day":Ljava/lang/String;
    goto :goto_0

    .line 124
    :catchall_0
    move-exception v0

    .line 126
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x1dt
        0x63t
        -0x30t
        0x5dt
        0x60t
        0x2et
        0x28t
        -0x67t
    .end array-data
.end method

.method public final resetUsedKeywords(Landroid/content/Context;)V
    .locals 4
    .param p1, "c"    # Landroid/content/Context;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x16

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 226
    nop

    .line 227
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 228
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/16 v2, 0xf

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    new-array v3, v1, [B

    fill-array-data v3, :array_2

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 229
    sget-object v2, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    invoke-interface {v0, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const/16 v2, 0x16

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 230
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 231
    :catchall_0
    move-exception v0

    .line 233
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x77t
        -0x7ct
        0x78t
        -0x32t
        -0x4et
        -0x69t
        0x22t
        -0x4ct
    .end array-data

    :array_1
    .array-data 1
        0x10t
        -0x69t
        -0x4et
        0x5et
        0x5ct
        -0xft
        -0x79t
        0x1bt
        0x13t
        -0x7et
        -0x62t
        0x74t
        0x4bt
        -0xbt
        -0x66t
    .end array-data

    :array_2
    .array-data 1
        0x78t
        -0xbt
        -0x13t
        0x2bt
        0x2ft
        -0x6ct
        -0x1dt
        0x44t
    .end array-data

    :array_3
    .array-data 1
        0x51t
        0x29t
        0x5dt
        -0x2dt
        0x61t
        -0x2bt
        -0x26t
        0x52t
        0x5bt
        0x39t
        0x6dt
        -0x2ft
        0x61t
        -0x2bt
        -0x1ft
        0x66t
        0x4et
        0x38t
        0x5dt
        -0x3et
        0x73t
        -0x37t
    .end array-data

    nop

    :array_4
    .array-data 1
        0x39t
        0x4bt
        0x2t
        -0x5at
        0x12t
        -0x50t
        -0x42t
        0xdt
    .end array-data
.end method

.method public final usedBrowseKeywords(Landroid/content/Context;)Ljava/util/Set;
    .locals 4
    .param p1, "c"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x38

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 194
    nop

    .line 195
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 196
    .local v0, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 197
    .local v2, "day":Ljava/lang/String;
    const/16 v3, 0x16

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    goto :goto_0

    .line 198
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_BROWSE_KWS:Ljava/lang/String;

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "p":Landroid/content/SharedPreferences;
    .end local v2    # "day":Ljava/lang/String;
    :cond_1
    :goto_0
    goto :goto_1

    .line 199
    :catchall_0
    move-exception v0

    .line 200
    .local v0, "_":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    .line 194
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_1
    return-object v1

    :array_0
    .array-data 1
        0x5bt
        0x74t
        0x29t
        0x6t
        -0x4t
        0x4et
        0x48t
        0x6ct
    .end array-data

    :array_1
    .array-data 1
        0x0t
        -0x23t
        0x13t
        0x4dt
        -0x2t
        -0x4at
        0x20t
        -0x37t
        0xat
        -0x33t
        0x23t
        0x4ft
        -0x2t
        -0x4at
        0x1bt
        -0x3t
        0x1ft
        -0x34t
        0x13t
        0x5ct
        -0x14t
        -0x56t
    .end array-data

    nop

    :array_2
    .array-data 1
        0x68t
        -0x41t
        0x4ct
        0x38t
        -0x73t
        -0x2dt
        0x44t
        -0x6at
    .end array-data
.end method

.method public final usedKeywords(Landroid/content/Context;)Ljava/util/Set;
    .locals 4
    .param p1, "c"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x25

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 161
    nop

    .line 162
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 163
    .local v0, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v2

    .line 164
    .local v2, "day":Ljava/lang/String;
    const/16 v3, 0xf

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    goto :goto_0

    .line 165
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/Heartbeat;->KEY_USED_KWS:Ljava/lang/String;

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v0, v1, v3}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "p":Landroid/content/SharedPreferences;
    .end local v2    # "day":Ljava/lang/String;
    :cond_1
    :goto_0
    goto :goto_1

    .line 166
    :catchall_0
    move-exception v0

    .line 167
    .local v0, "_":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/SetsKt;->emptySet()Ljava/util/Set;

    move-result-object v1

    .line 161
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_1
    return-object v1

    :array_0
    .array-data 1
        0x46t
        -0x2ct
        0xat
        -0x14t
        -0x7dt
        -0x20t
        -0xdt
        0x61t
    .end array-data

    :array_1
    .array-data 1
        -0x1ct
        -0x64t
        -0x5at
        0x58t
        -0x2bt
        -0x10t
        -0x74t
        0x21t
        -0x19t
        -0x77t
        -0x76t
        0x72t
        -0x3et
        -0xct
        -0x6ft
    .end array-data

    :array_2
    .array-data 1
        -0x74t
        -0x2t
        -0x7t
        0x2dt
        -0x5at
        -0x6bt
        -0x18t
        0x7et
    .end array-data
.end method

.method public final vidCountToday(Landroid/content/Context;Ljava/lang/String;)I
    .locals 5
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "vid"    # Ljava/lang/String;

    const-string v0, "hb_vid_"

    const/4 v1, 0x1

    new-array v1, v1, [B

    const/4 v2, -0x1

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v4, v2, [B

    fill-array-data v4, :array_0

    invoke-static {v1, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x3

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 243
    nop

    .line 244
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 245
    .local v1, "p":Landroid/content/SharedPreferences;
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v4, "_day"

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x0

    invoke-interface {v1, v2, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    .line 246
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, "_count"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0, v3}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move v3, v0

    .end local v1    # "p":Landroid/content/SharedPreferences;
    :goto_0
    goto :goto_1

    .line 247
    :catchall_0
    move-exception v0

    .line 243
    :goto_1
    return v3

    :array_0
    .array-data 1
        -0x64t
        -0x72t
        0x26t
        0x2t
        -0x7ct
        -0x66t
        -0xet
        0x75t
    .end array-data

    :array_1
    .array-data 1
        0x4t
        -0x3ft
        -0x6et
    .end array-data

    :array_2
    .array-data 1
        0x72t
        -0x58t
        -0xat
        0x8t
        -0x4ft
        -0x24t
        0x5et
        -0x32t
    .end array-data
.end method

.method public final vidDayTarget(Landroid/content/Context;Ljava/lang/String;)I
    .locals 9
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "vid"    # Ljava/lang/String;

    const-string v0, "_day"

    const-string v1, "hb_vid_"

    const/4 v2, 0x1

    new-array v3, v2, [B

    const/4 v4, 0x0

    const/16 v5, -0x1f

    aput-byte v5, v3, v4

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_0

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {p1, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v3, 0x3

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {p2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 252
    nop

    .line 253
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    .line 254
    .local v3, "p":Landroid/content/SharedPreferences;
    invoke-direct {p0}, Lcom/softworks/ytlite/Heartbeat;->today()Ljava/lang/String;

    move-result-object v4

    .line 255
    .local v4, "day":Ljava/lang/String;
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    invoke-interface {v3, v5, v6}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v6, "_target"

    if-nez v5, :cond_0

    .line 256
    nop

    .line 257
    :try_start_1
    new-instance v5, Ljava/util/Random;

    invoke-direct {v5}, Ljava/util/Random;-><init>()V

    invoke-virtual {v5}, Ljava/util/Random;->nextInt()I

    move-result v5

    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    move-result v5

    .line 258
    nop

    .line 257
    rem-int/lit8 v5, v5, 0x2

    .line 256
    add-int/2addr v5, v2

    .line 259
    .local v5, "target":I
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v7, v0, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 260
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 261
    move v2, v5

    .end local v5    # "target":I
    goto :goto_0

    .line 262
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v3, v0, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move v2, v0

    .end local v3    # "p":Landroid/content/SharedPreferences;
    .end local v4    # "day":Ljava/lang/String;
    :goto_0
    goto :goto_1

    .line 263
    :catchall_0
    move-exception v0

    .line 252
    :goto_1
    return v2

    nop

    :array_0
    .array-data 1
        -0x7et
        0x4ct
        -0x74t
        -0x4et
        0xet
        0x17t
        -0x5ct
        -0x39t
    .end array-data

    :array_1
    .array-data 1
        0x1et
        -0x4bt
        0x78t
    .end array-data

    :array_2
    .array-data 1
        0x68t
        -0x24t
        0x1ct
        0x33t
        0x2dt
        0x24t
        0x58t
        -0x3t
    .end array-data
.end method

.method public final vidLastPlay(Landroid/content/Context;Ljava/lang/String;)J
    .locals 5
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "vid"    # Ljava/lang/String;

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0xb

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 286
    const-wide/16 v0, 0x0

    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/Heartbeat;->prefs(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "hb_vid_"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "_last"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3, v0, v1}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    :goto_0
    return-wide v0

    :array_0
    .array-data 1
        0x68t
        -0x3dt
        0xct
        0x56t
        -0x3at
        -0x63t
        0x16t
        0x63t
    .end array-data

    :array_1
    .array-data 1
        0x14t
        -0x2et
        0x24t
    .end array-data

    :array_2
    .array-data 1
        0x62t
        -0x45t
        0x40t
        0x42t
        0x72t
        0x2et
        0x40t
        0x7ct
    .end array-data
.end method
