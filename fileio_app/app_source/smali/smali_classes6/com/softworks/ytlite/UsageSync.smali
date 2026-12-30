.class public final Lcom/softworks/ytlite/UsageSync;
.super Ljava/lang/Object;
.source "UsageSync.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nUsageSync.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UsageSync.kt\ncom/softworks/ytlite/UsageSync\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\n\u0002\u0010\t\n\u0000\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0010\u0010\u0010\u001a\u00020\u00112\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0014\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J \u0010\u0018\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u001c\u001a\u0004\u0018\u00010\u0004J\u0016\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \u000c*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006 "
    }
    d2 = {
        "Lcom/softworks/ytlite/UsageSync;",
        "",
        "()V",
        "KEY_DEV_DAY",
        "",
        "PREFS",
        "SKIP_PLAY_PERCENT",
        "",
        "TAG",
        "baseUrl",
        "io",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "appId",
        "context",
        "Landroid/content/Context;",
        "configure",
        "",
        "base",
        "deviceId",
        "doPut",
        "path",
        "body",
        "ensureBase",
        "put",
        "reportActivity",
        "reportDevice",
        "reportLogin",
        "email",
        "reportPlay",
        "watchSeconds",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/UsageSync;

.field private static final KEY_DEV_DAY:Ljava/lang/String;

.field private static final PREFS:Ljava/lang/String;

.field private static final SKIP_PLAY_PERCENT:I = 0x19

.field private static final TAG:Ljava/lang/String;

.field private static baseUrl:Ljava/lang/String;

.field private static final io:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public static synthetic $r8$lambda$QxJGagDRoAV9UVTuVCsIErelsm8(JLandroid/content/Context;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/softworks/ytlite/UsageSync;->reportActivity$lambda$2(JLandroid/content/Context;)V

    return-void
.end method

.method public static synthetic $r8$lambda$URgq2BYRbTE9QI1HF0LwXxGuuvI(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/UsageSync;->io$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$mv9oCvshKE8TsnCCBhnz83UVLHo(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/softworks/ytlite/UsageSync;->put$lambda$3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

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

    sput-object v0, Lcom/softworks/ytlite/UsageSync;->TAG:Ljava/lang/String;

    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/UsageSync;->PREFS:Ljava/lang/String;

    const/16 v0, 0xe

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/UsageSync;->KEY_DEV_DAY:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/UsageSync;

    invoke-direct {v0}, Lcom/softworks/ytlite/UsageSync;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    .line 46
    new-instance v0, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda1;

    invoke-direct {v0}, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda1;-><init>()V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/UsageSync;->io:Ljava/util/concurrent/ExecutorService;

    return-void

    nop

    :array_0
    .array-data 1
        -0x46t
        0x10t
        0x2dt
        0x76t
        -0x21t
        0x6t
        -0x9t
        -0xdt
        -0x74t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x11t
        0x63t
        0x4ct
        0x11t
        -0x46t
        0x55t
        -0x72t
        -0x63t
    .end array-data

    :array_2
    .array-data 1
        0x60t
        0x21t
        0x1et
        0x16t
        -0x45t
        0xct
        0x4et
        0x2t
        0x7bt
        0x31t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x15t
        0x52t
        0x7ft
        0x71t
        -0x22t
        0x53t
        0x3dt
        0x7bt
    .end array-data

    :array_4
    .array-data 1
        -0x37t
        0x45t
        -0x66t
        -0x37t
        0x25t
        -0x7t
        0xbt
        -0x55t
        -0x21t
        0x54t
        -0x4dt
        -0xet
        0x36t
        -0x1bt
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x53t
        0x20t
        -0x14t
        -0x6at
        0x57t
        -0x64t
        0x7bt
        -0x3ct
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final appId(Landroid/content/Context;)Ljava/lang/String;
    .locals 5
    .param p1, "context"    # Landroid/content/Context;

    .line 76
    const/16 v0, 0x8

    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x13

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    new-array v4, v0, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/n;->b6(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    .local v1, "t":Ljava/lang/Throwable;
    const/4 v2, 0x7

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v0, v0, [B

    fill-array-data v0, :array_3

    invoke-static {v2, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_0
    return-object v0

    nop

    :array_0
    .array-data 1
        0xet
        0x37t
        0x5et
        -0x6ft
        -0x2ft
        -0x6bt
        -0x6bt
        -0x3bt
        0xet
        0x37t
        0x64t
        -0x60t
        -0x23t
        -0x6dt
        -0x2at
        -0x76t
        0x47t
        0x7ct
        0x3t
    .end array-data

    :array_1
    .array-data 1
        0x69t
        0x52t
        0x2at
        -0x3ft
        -0x50t
        -0xat
        -0x2t
        -0x5ct
    .end array-data

    :array_2
    .array-data 1
        -0x4dt
        0x6dt
        0x28t
        0x43t
        -0x2t
        0x32t
        0x25t
    .end array-data

    :array_3
    .array-data 1
        -0x3at
        0x3t
        0x43t
        0x2dt
        -0x6ft
        0x45t
        0x4bt
        -0x3bt
    .end array-data
.end method

.method private final deviceId(Landroid/content/Context;)Ljava/lang/String;
    .locals 6
    .param p1, "context"    # Landroid/content/Context;

    .line 80
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x1a

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/n;->b0(Landroid/content/Context;)J

    move-result-wide v0

    .line 81
    .local v0, "seed":J
    invoke-static {v0, v1}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x10

    new-array v5, v4, [B

    fill-array-data v5, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v5, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v3, 0x30

    invoke-static {v2, v4, v3}, Lkotlin/text/StringsKt;->padStart(Ljava/lang/String;IC)Ljava/lang/String;

    move-result-object v2

    return-object v2

    nop

    :array_0
    .array-data 1
        -0x24t
        0x53t
        -0x51t
        -0xdt
        0x57t
        -0x47t
        -0x52t
        -0x9t
        -0x28t
        0x57t
        -0x51t
        -0x25t
        0x48t
        -0x59t
        -0x7ft
        -0xft
        -0x2bt
        0x42t
        -0x42t
        -0x36t
        0x53t
        -0x1ft
        -0x14t
        -0x50t
        -0x6bt
        0x1ft
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x45t
        0x36t
        -0x25t
        -0x4et
        0x27t
        -0x37t
        -0x3et
        -0x62t
    .end array-data

    :array_2
    .array-data 1
        0x4dt
        -0x19t
        -0x4ct
        0x4t
        -0x5at
        0xft
        0x6ct
        0x15t
        0x50t
        -0x1at
        -0x65t
        0x49t
        -0x10t
        0x72t
        0x36t
        0x4et
    .end array-data

    :array_3
    .array-data 1
        0x39t
        -0x78t
        -0x4t
        0x61t
        -0x22t
        0x5ct
        0x18t
        0x67t
    .end array-data
.end method

.method private final doPut(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 16
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "path"    # Ljava/lang/String;
    .param p3, "body"    # Ljava/lang/String;

    .line 186
    move-object/from16 v1, p2

    const-string v2, "report "

    const/4 v0, 0x1

    new-array v3, v0, [C

    const/4 v4, 0x0

    const/16 v5, 0x2f

    aput-char v5, v3, v4

    invoke-static {v1, v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Ljava/lang/CharSequence;

    new-array v7, v0, [C

    aput-char v5, v7, v4

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x6

    const/4 v11, 0x0

    invoke-static/range {v6 .. v11}, Lkotlin/text/StringsKt;->split$default(Ljava/lang/CharSequence;[CZIILjava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 187
    .local v3, "parts":Ljava/util/List;
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v6

    const/4 v7, 0x3

    if-ge v6, v7, :cond_0

    return-void

    .line 188
    :cond_0
    invoke-interface {v3, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 189
    .local v6, "kind":Ljava/lang/String;
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->ensureBase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v8

    if-nez v8, :cond_1

    return-void

    .line 190
    .local v8, "base":Ljava/lang/String;
    :cond_1
    new-array v9, v0, [C

    aput-char v5, v9, v4

    invoke-static {v8, v9}, Lkotlin/text/StringsKt;->trimEnd(Ljava/lang/String;[C)Ljava/lang/String;

    move-result-object v5

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v9, ".json"

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 191
    .local v5, "urlStr":Ljava/lang/String;
    nop

    .line 192
    :try_start_0
    new-instance v9, Ljava/net/URL;

    invoke-direct {v9, v5}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v9

    const/16 v10, 0x3f

    new-array v10, v10, [B

    fill-array-data v10, :array_0

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_1

    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Ljava/net/HttpURLConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 193
    .local v9, "conn":Ljava/net/HttpURLConnection;
    nop

    .line 194
    :try_start_1
    new-array v7, v7, [B

    fill-array-data v7, :array_2

    new-array v10, v11, [B

    fill-array-data v10, :array_3

    invoke-static {v7, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 195
    new-instance v7, Ljava/util/Random;

    invoke-direct {v7}, Ljava/util/Random;-><init>()V

    invoke-virtual {v7}, Ljava/util/Random;->nextInt()I

    move-result v7

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v7

    rem-int/lit16 v7, v7, 0xfa0

    add-int/lit16 v7, v7, 0x1770

    .line 196
    .local v7, "timeout":I
    invoke-virtual {v9, v7}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 197
    invoke-virtual {v9, v7}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 198
    const/4 v10, 0x6

    new-array v10, v10, [B

    fill-array-data v10, :array_4

    new-array v12, v11, [B

    fill-array-data v12, :array_5

    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/16 v12, 0x10

    new-array v12, v12, [B

    fill-array-data v12, :array_6

    new-array v13, v11, [B

    fill-array-data v13, :array_7

    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v10, v12}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 199
    const/16 v10, 0xd

    new-array v12, v10, [B

    fill-array-data v12, :array_8

    new-array v13, v11, [B

    fill-array-data v13, :array_9

    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    new-array v13, v11, [B

    fill-array-data v13, :array_a

    new-array v14, v11, [B

    fill-array-data v14, :array_b

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v12, v13}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    invoke-virtual {v9, v0}, Ljava/net/HttpURLConnection;->setDoOutput(Z)V

    .line 201
    const/16 v12, 0xc

    new-array v12, v12, [B

    fill-array-data v12, :array_c

    new-array v13, v11, [B

    fill-array-data v13, :array_d

    invoke-static {v12, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v12

    const/16 v13, 0x1f

    new-array v13, v13, [B

    fill-array-data v13, :array_e

    new-array v14, v11, [B

    fill-array-data v14, :array_f

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v9, v12, v13}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 202
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v12

    check-cast v12, Ljava/io/Closeable;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_5

    :try_start_2
    move-object v13, v12

    check-cast v13, Ljava/io/OutputStream;

    .local v13, "os":Ljava/io/OutputStream;
    const/4 v14, 0x0

    .line 203
    .local v14, "$i$a$-use-UsageSync$doPut$1":I
    sget-object v15, Lkotlin/text/Charsets;->UTF_8:Ljava/nio/charset/Charset;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    move-object/from16 v4, p3

    :try_start_3
    invoke-virtual {v4, v15}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v15

    new-array v10, v10, [B

    fill-array-data v10, :array_10

    new-array v11, v11, [B

    fill-array-data v11, :array_11

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v15, v10}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v13, v15}, Ljava/io/OutputStream;->write([B)V

    .line 204
    nop

    .end local v13    # "os":Ljava/io/OutputStream;
    .end local v14    # "$i$a$-use-UsageSync$doPut$1":I
    sget-object v10, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 202
    const/4 v10, 0x0

    :try_start_4
    invoke-static {v12, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 205
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v10

    .line 206
    .local v10, "code":I
    const/16 v11, 0xc8

    if-gt v11, v10, :cond_2

    const/16 v11, 0x12c

    if-ge v10, v11, :cond_2

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_3

    .line 207
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->TAG:Ljava/lang/String;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    const-string v12, " \u2192 "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-static {v0, v11}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    .line 210
    .end local v7    # "timeout":I
    .end local v10    # "code":I
    :cond_3
    :try_start_5
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 211
    :goto_1
    goto :goto_6

    .line 202
    .restart local v7    # "timeout":I
    :catchall_1
    move-exception v0

    goto :goto_2

    :catchall_2
    move-exception v0

    move-object/from16 v4, p3

    :goto_2
    move-object v10, v0

    .end local v3    # "parts":Ljava/util/List;
    .end local v5    # "urlStr":Ljava/lang/String;
    .end local v6    # "kind":Ljava/lang/String;
    .end local v7    # "timeout":I
    .end local v8    # "base":Ljava/lang/String;
    .end local v9    # "conn":Ljava/net/HttpURLConnection;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "path":Ljava/lang/String;
    .end local p3    # "body":Ljava/lang/String;
    :try_start_6
    throw v10
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .restart local v3    # "parts":Ljava/util/List;
    .restart local v5    # "urlStr":Ljava/lang/String;
    .restart local v6    # "kind":Ljava/lang/String;
    .restart local v7    # "timeout":I
    .restart local v8    # "base":Ljava/lang/String;
    .restart local v9    # "conn":Ljava/net/HttpURLConnection;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "path":Ljava/lang/String;
    .restart local p3    # "body":Ljava/lang/String;
    :catchall_3
    move-exception v0

    move-object v11, v0

    :try_start_7
    invoke-static {v12, v10}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v3    # "parts":Ljava/util/List;
    .end local v5    # "urlStr":Ljava/lang/String;
    .end local v6    # "kind":Ljava/lang/String;
    .end local v8    # "base":Ljava/lang/String;
    .end local v9    # "conn":Ljava/net/HttpURLConnection;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "path":Ljava/lang/String;
    .end local p3    # "body":Ljava/lang/String;
    throw v11
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 210
    .end local v7    # "timeout":I
    .restart local v3    # "parts":Ljava/util/List;
    .restart local v5    # "urlStr":Ljava/lang/String;
    .restart local v6    # "kind":Ljava/lang/String;
    .restart local v8    # "base":Ljava/lang/String;
    .restart local v9    # "conn":Ljava/net/HttpURLConnection;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "path":Ljava/lang/String;
    .restart local p3    # "body":Ljava/lang/String;
    :catchall_4
    move-exception v0

    goto :goto_3

    :catchall_5
    move-exception v0

    move-object/from16 v4, p3

    :goto_3
    move-object v7, v0

    :try_start_8
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    goto :goto_4

    :catchall_6
    move-exception v0

    .end local v3    # "parts":Ljava/util/List;
    .end local v5    # "urlStr":Ljava/lang/String;
    .end local v6    # "kind":Ljava/lang/String;
    .end local v8    # "base":Ljava/lang/String;
    .end local p1    # "context":Landroid/content/Context;
    .end local p2    # "path":Ljava/lang/String;
    .end local p3    # "body":Ljava/lang/String;
    :goto_4
    :try_start_9
    throw v7
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    .line 212
    .end local v9    # "conn":Ljava/net/HttpURLConnection;
    .restart local v3    # "parts":Ljava/util/List;
    .restart local v5    # "urlStr":Ljava/lang/String;
    .restart local v6    # "kind":Ljava/lang/String;
    .restart local v8    # "base":Ljava/lang/String;
    .restart local p1    # "context":Landroid/content/Context;
    .restart local p2    # "path":Ljava/lang/String;
    .restart local p3    # "body":Ljava/lang/String;
    :catchall_7
    move-exception v0

    goto :goto_5

    :catchall_8
    move-exception v0

    move-object/from16 v4, p3

    :goto_5
    move-object v7, v0

    .line 213
    .local v7, "t":Ljava/lang/Throwable;
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->TAG:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v9

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v10, " failed: "

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 215
    :try_start_a
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    rem-int/lit16 v0, v0, 0x9c4

    int-to-long v9, v0

    const-wide/16 v11, 0x5dc

    add-long/2addr v9, v11

    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_9

    goto :goto_6

    :catchall_9
    move-exception v0

    .line 217
    .end local v7    # "t":Ljava/lang/Throwable;
    :goto_6
    return-void

    nop

    :array_0
    .array-data 1
        0x4et
        0x5t
        -0x28t
        0x0t
        0x2t
        -0x50t
        0x24t
        0x4at
        0x4et
        0x1ft
        -0x40t
        0x4ct
        0x40t
        -0x4at
        0x65t
        0x47t
        0x41t
        0x3t
        -0x40t
        0x4ct
        0x56t
        -0x44t
        0x65t
        0x4at
        0x4ft
        0x1et
        -0x67t
        0x2t
        0x57t
        -0x41t
        0x29t
        0x4t
        0x54t
        0x9t
        -0x3ct
        0x9t
        0x2t
        -0x47t
        0x24t
        0x52t
        0x41t
        0x5et
        -0x26t
        0x9t
        0x56t
        -0x3t
        0xdt
        0x50t
        0x54t
        0x0t
        -0x1ft
        0x3et
        0x6et
        -0x70t
        0x2at
        0x4at
        0x4et
        0x15t
        -0x29t
        0x18t
        0x4bt
        -0x44t
        0x2bt
    .end array-data

    :array_1
    .array-data 1
        0x20t
        0x70t
        -0x4ct
        0x6ct
        0x22t
        -0x2dt
        0x45t
        0x24t
    .end array-data

    :array_2
    .array-data 1
        0x3dt
        -0x3bt
        -0x37t
    .end array-data

    :array_3
    .array-data 1
        0x6dt
        -0x70t
        -0x63t
        -0x3bt
        0x15t
        -0x5ct
        0x63t
        -0x41t
    .end array-data

    :array_4
    .array-data 1
        -0xdt
        0x5et
        -0x62t
        -0x5bt
        -0x26t
        0x2dt
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x4et
        0x3dt
        -0x3t
        -0x40t
        -0x56t
        0x59t
        0x63t
        -0x64t
    .end array-data

    :array_6
    .array-data 1
        0x4et
        0x1bt
        0x7et
        0x1bt
        0x65t
        0x7bt
        0x5at
        -0x32t
        0x46t
        0x4t
        0x60t
        0x58t
        0x66t
        0x6bt
        0x54t
        -0x2ct
    .end array-data

    :array_7
    .array-data 1
        0x2ft
        0x6bt
        0xet
        0x77t
        0xct
        0x18t
        0x3bt
        -0x46t
    .end array-data

    :array_8
    .array-data 1
        0x73t
        0x4ct
        0x74t
        0xat
        0x55t
        -0x4ft
        -0x43t
        0xft
        0x5et
        0x59t
        0x65t
        0xdt
        0x5ct
    .end array-data

    nop

    :array_9
    .array-data 1
        0x30t
        0x2dt
        0x17t
        0x62t
        0x30t
        -0x64t
        -0x2t
        0x60t
    .end array-data

    :array_a
    .array-data 1
        -0x20t
        0x31t
        0x7et
        0x76t
        -0x19t
        0x36t
        0x68t
        0x3ft
    .end array-data

    :array_b
    .array-data 1
        -0x72t
        0x5et
        0x53t
        0x15t
        -0x7at
        0x55t
        0x0t
        0x5at
    .end array-data

    :array_c
    .array-data 1
        -0xat
        0xft
        0x6bt
        -0x4et
        0x1ct
        -0xct
        -0x61t
        0x28t
        -0x1ft
        0x19t
        0x75t
        -0x5dt
    .end array-data

    :array_d
    .array-data 1
        -0x4bt
        0x60t
        0x5t
        -0x3at
        0x79t
        -0x66t
        -0x15t
        0x5t
    .end array-data

    :array_e
    .array-data 1
        -0x20t
        -0x47t
        -0x3t
        0x7dt
        0x62t
        -0x2et
        -0x18t
        0x60t
        -0x18t
        -0x5at
        -0x1dt
        0x3et
        0x61t
        -0x3et
        -0x1at
        0x7at
        -0x46t
        -0x17t
        -0x12t
        0x79t
        0x6at
        -0x3dt
        -0x6t
        0x71t
        -0xbt
        -0xct
        -0x8t
        0x65t
        0x6dt
        -0x64t
        -0x4ft
    .end array-data

    :array_f
    .array-data 1
        -0x7ft
        -0x37t
        -0x73t
        0x11t
        0xbt
        -0x4ft
        -0x77t
        0x14t
    .end array-data

    :array_10
    .array-data 1
        -0x6et
        -0x4t
        -0x60t
        -0x1ft
        -0x19t
        -0x46t
        0x66t
        0x6et
        -0x23t
        -0x49t
        -0x6t
        -0x73t
        -0x49t
    .end array-data

    nop

    :array_11
    .array-data 1
        -0xbt
        -0x67t
        -0x2ct
        -0x5dt
        -0x62t
        -0x32t
        0x3t
        0x1dt
    .end array-data
.end method

.method private final ensureBase(Landroid/content/Context;)Ljava/lang/String;
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    .line 72
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    const/4 v1, 0x2

    invoke-virtual {v0, p1, v1}, Lcom/softworks/ytlite/n;->a8(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .local v0, "_":Ljava/lang/Throwable;
    const/4 v1, 0x0

    move-object v0, v1

    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_0
    return-object v0
.end method

.method private static final io$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 4
    .param p0, "r"    # Ljava/lang/Runnable;

    .line 47
    new-instance v0, Ljava/lang/Thread;

    const/16 v1, 0xc

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    move-object v1, v0

    .line 220
    .local v1, "$this$io_u24lambda_u241_u24lambda_u240":Ljava/lang/Thread;
    const/4 v2, 0x0

    .line 47
    .local v2, "$i$a$-apply-UsageSync$io$1$1":I
    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .end local v1    # "$this$io_u24lambda_u241_u24lambda_u240":Ljava/lang/Thread;
    .end local v2    # "$i$a$-apply-UsageSync$io$1$1":I
    return-object v0

    :array_0
    .array-data 1
        0x4dt
        0x66t
        0x24t
        0x15t
        -0x27t
        0x44t
        0x61t
        -0x51t
        0x7bt
        0x38t
        0x2ct
        0x1dt
    .end array-data

    :array_1
    .array-data 1
        0x18t
        0x15t
        0x45t
        0x72t
        -0x44t
        0x17t
        0x18t
        -0x3ft
    .end array-data
.end method

.method private final put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "path"    # Ljava/lang/String;
    .param p3, "body"    # Ljava/lang/String;

    .line 180
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    move-object v0, p1

    .line 181
    .local v0, "appCtx":Landroid/content/Context;
    :cond_0
    sget-object v1, Lcom/softworks/ytlite/UsageSync;->io:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda2;

    invoke-direct {v2, v0, p2, p3}, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda2;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    .line 182
    return-void
.end method

.method private static final put$lambda$3(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4
    .param p0, "$appCtx"    # Landroid/content/Context;
    .param p1, "$path"    # Ljava/lang/String;
    .param p2, "$body"    # Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x5

    new-array v2, v0, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 181
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-direct {v0, p0, p1, p2}, Lcom/softworks/ytlite/UsageSync;->doPut(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    nop

    :array_0
    .array-data 1
        0x13t
        0x3ft
        0x5at
        0x52t
        0x2bt
        0x3ct
        -0x37t
    .end array-data

    :array_1
    .array-data 1
        0x37t
        0x5et
        0x2at
        0x22t
        0x68t
        0x48t
        -0x4ft
        0x7ct
    .end array-data

    :array_2
    .array-data 1
        0x57t
        0x40t
        -0x50t
        -0x1t
        -0x6dt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x73t
        0x30t
        -0x2ft
        -0x75t
        -0x5t
        -0x6ct
        -0x12t
        -0x3et
    .end array-data

    :array_4
    .array-data 1
        -0x5dt
        0x63t
        0x1bt
        -0x42t
        -0x3t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x79t
        0x1t
        0x74t
        -0x26t
        -0x7ct
        0x37t
        -0x55t
        0x23t
    .end array-data
.end method

.method private static final reportActivity$lambda$2(JLandroid/content/Context;)V
    .locals 9
    .param p0, "$delayMs"    # J
    .param p2, "$context"    # Landroid/content/Context;

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    :try_start_0
    invoke-static {p0, p1}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 147
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-direct {v0, p2}, Lcom/softworks/ytlite/UsageSync;->ensureBase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_2

    return-void

    .line 148
    :cond_2
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-direct {v0, p2}, Lcom/softworks/ytlite/UsageSync;->appId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 149
    .local v0, "app":Ljava/lang/String;
    sget-object v1, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-direct {v1, p2}, Lcom/softworks/ytlite/UsageSync;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    .line 150
    .local v1, "dev":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    .line 151
    .local v2, "ts":J
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "-"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 152
    .local v4, "node":Ljava/lang/String;
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "{\"ts\":"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, ",\"dev\":\""

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "\",\"app\":\""

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    const-string v6, "\"}"

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 153
    .local v5, "body":Ljava/lang/String;
    sget-object v6, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "/activity/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, "/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, p2, v7, v5}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    return-void

    .line 146
    .end local v0    # "app":Ljava/lang/String;
    .end local v1    # "dev":Ljava/lang/String;
    .end local v2    # "ts":J
    .end local v4    # "node":Ljava/lang/String;
    .end local v5    # "body":Ljava/lang/String;
    :catch_0
    move-exception v0

    .local v0, "_":Ljava/lang/InterruptedException;
    return-void

    :array_0
    .array-data 1
        0x18t
        0x28t
        -0x21t
        -0x15t
        0x19t
        0x2t
        0x3at
        -0x2t
    .end array-data

    :array_1
    .array-data 1
        0x3ct
        0x4bt
        -0x50t
        -0x7bt
        0x6dt
        0x67t
        0x42t
        -0x76t
    .end array-data
.end method


# virtual methods
.method public final configure(Ljava/lang/String;)V
    .locals 0
    .param p1, "base"    # Ljava/lang/String;

    .line 65
    return-void
.end method

.method public final reportActivity(Landroid/content/Context;)V
    .locals 4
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

    .line 143
    nop

    .line 144
    :try_start_0
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    invoke-virtual {v0}, Ljava/util/Random;->nextInt()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    rem-int/lit8 v0, v0, 0xc

    int-to-long v0, v0

    const-wide/32 v2, 0xea60

    mul-long/2addr v0, v2

    const-wide/32 v2, 0x2bf20

    add-long/2addr v0, v2

    .line 145
    .local v0, "delayMs":J
    sget-object v2, Lcom/softworks/ytlite/UsageSync;->io:Ljava/util/concurrent/ExecutorService;

    new-instance v3, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;

    invoke-direct {v3, v0, v1, p1}, Lcom/softworks/ytlite/UsageSync$$ExternalSyntheticLambda0;-><init>(JLandroid/content/Context;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "delayMs":J
    goto :goto_0

    .line 155
    :catchall_0
    move-exception v0

    .line 156
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x3et
        -0x47t
        -0x4bt
        0x3at
        -0x6ct
        0x44t
        0x51t
    .end array-data

    :array_1
    .array-data 1
        0x5dt
        -0x2at
        -0x25t
        0x4et
        -0xft
        0x3ct
        0x25t
        0x6ct
    .end array-data
.end method

.method public final reportDevice(Landroid/content/Context;)V
    .locals 9
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 89
    nop

    .line 90
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/UsageSync;->PREFS:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 91
    .local v0, "sp":Landroid/content/SharedPreferences;
    new-instance v2, Ljava/text/SimpleDateFormat;

    new-array v3, v1, [B

    fill-array-data v3, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v2, v1, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 92
    new-instance v1, Ljava/util/Date;

    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    invoke-virtual {v2, v1}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    .line 91
    nop

    .line 93
    .local v1, "day":Ljava/lang/String;
    sget-object v2, Lcom/softworks/ytlite/UsageSync;->KEY_DEV_DAY:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-void

    .line 94
    :cond_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/UsageSync;->appId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    .line 95
    .local v2, "app":Ljava/lang/String;
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/UsageSync;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 96
    .local v3, "dev":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    .line 97
    .local v4, "ts":J
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "{\"firstSeen\":"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, ",\"dev\":\""

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "\",\"app\":\""

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v7, "\"}"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 98
    .local v6, "body":Ljava/lang/String;
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "/users/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, "/"

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {p0, p1, v7, v6}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 99
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    sget-object v8, Lcom/softworks/ytlite/UsageSync;->KEY_DEV_DAY:Ljava/lang/String;

    invoke-interface {v7, v8, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "sp":Landroid/content/SharedPreferences;
    .end local v1    # "day":Ljava/lang/String;
    .end local v2    # "app":Ljava/lang/String;
    .end local v3    # "dev":Ljava/lang/String;
    .end local v4    # "ts":J
    .end local v6    # "body":Ljava/lang/String;
    goto :goto_0

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x9t
        -0x76t
        -0x62t
        0x65t
        0x38t
        0x62t
        0x18t
    .end array-data

    :array_1
    .array-data 1
        0x6at
        -0x1bt
        -0x10t
        0x11t
        0x5dt
        0x1at
        0x6ct
        0x56t
    .end array-data

    :array_2
    .array-data 1
        0x60t
        0x7et
        -0x46t
        -0x76t
        0x2ct
        0x56t
        0x50t
        -0x13t
    .end array-data

    :array_3
    .array-data 1
        0x19t
        0x7t
        -0x3dt
        -0xdt
        0x61t
        0x1bt
        0x34t
        -0x77t
    .end array-data
.end method

.method public final reportLogin(Landroid/content/Context;Ljava/lang/String;)V
    .locals 21
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "email"    # Ljava/lang/String;

    move-object/from16 v1, p1

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    nop

    .line 164
    :try_start_0
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->ensureBase(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    check-cast v0, Ljava/lang/CharSequence;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    invoke-static {v0}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v4

    :goto_1
    if-eqz v0, :cond_2

    return-void

    .line 165
    :cond_2
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->appId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    .line 166
    .local v0, "app":Ljava/lang/String;
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 167
    .local v5, "dev":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 168
    .local v6, "ts":J
    if-nez p2, :cond_3

    const-string v8, ""

    move-object v9, v8

    goto :goto_2

    :cond_3
    move-object/from16 v9, p2

    :goto_2
    new-array v8, v4, [B

    const/16 v10, 0x26

    aput-byte v10, v8, v3

    new-array v10, v2, [B

    fill-array-data v10, :array_2

    invoke-static {v8, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    const/4 v8, 0x2

    new-array v11, v8, [B

    fill-array-data v11, :array_3

    new-array v12, v2, [B

    fill-array-data v12, :array_4

    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    const/4 v12, 0x0

    const/4 v13, 0x4

    const/4 v14, 0x0

    invoke-static/range {v9 .. v14}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v15

    new-array v4, v4, [B

    const/16 v9, -0x52

    aput-byte v9, v4, v3

    new-array v3, v2, [B

    fill-array-data v3, :array_5

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v16

    new-array v3, v8, [B

    fill-array-data v3, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v17

    const/16 v18, 0x0

    const/16 v19, 0x4

    const/16 v20, 0x0

    invoke-static/range {v15 .. v20}, Lkotlin/text/StringsKt;->replace$default(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 169
    .local v2, "safeEmail":Ljava/lang/String;
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "{\"ts\":"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ",\"dev\":\""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\",\"app\":\""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\",\"email\":\""

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "\"}"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 170
    .local v3, "body":Ljava/lang/String;
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "/logins/"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v8, "/"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v8, "-"

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object/from16 v8, p0

    :try_start_1
    invoke-direct {v8, v1, v4, v3}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v0    # "app":Ljava/lang/String;
    .end local v2    # "safeEmail":Ljava/lang/String;
    .end local v3    # "body":Ljava/lang/String;
    .end local v5    # "dev":Ljava/lang/String;
    .end local v6    # "ts":J
    goto :goto_3

    .line 171
    :catchall_0
    move-exception v0

    goto :goto_3

    :catchall_1
    move-exception v0

    move-object/from16 v8, p0

    .line 172
    :goto_3
    return-void

    :array_0
    .array-data 1
        -0x17t
        -0x28t
        0x77t
        -0x72t
        -0x21t
        0x61t
        -0x4ct
    .end array-data

    :array_1
    .array-data 1
        -0x76t
        -0x49t
        0x19t
        -0x6t
        -0x46t
        0x19t
        -0x40t
        -0x36t
    .end array-data

    :array_2
    .array-data 1
        0x7at
        0x29t
        -0x14t
        -0x45t
        -0x2ft
        0x69t
        0x1at
        0x6bt
    .end array-data

    :array_3
    .array-data 1
        -0x2ct
        -0x34t
    .end array-data

    nop

    :array_4
    .array-data 1
        -0x78t
        -0x70t
        -0x77t
        0x79t
        -0x6dt
        0x1et
        -0x70t
        0x43t
    .end array-data

    :array_5
    .array-data 1
        -0x74t
        -0x21t
        0x43t
        0x69t
        -0x59t
        0x59t
        -0x39t
        0x62t
    .end array-data

    :array_6
    .array-data 1
        -0x30t
        -0x33t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x74t
        -0x11t
        -0x47t
        -0xdt
        0x1ct
        -0x6ft
        0x40t
        -0x51t
    .end array-data
.end method

.method public final reportPlay(Landroid/content/Context;J)V
    .locals 21
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "watchSeconds"    # J

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v0, "-"

    const/4 v3, 0x7

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_1

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 107
    nop

    .line 108
    :try_start_0
    new-instance v3, Ljava/util/Random;

    invoke-direct {v3}, Ljava/util/Random;-><init>()V

    invoke-virtual {v3}, Ljava/util/Random;->nextInt()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v3

    rem-int/lit8 v3, v3, 0x64

    const/16 v5, 0x19

    if-ge v3, v5, :cond_0

    return-void

    .line 109
    :cond_0
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->appId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    .line 110
    .local v3, "app":Ljava/lang/String;
    invoke-direct/range {p0 .. p1}, Lcom/softworks/ytlite/UsageSync;->deviceId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    .line 111
    .local v5, "dev":Ljava/lang/String;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 113
    .local v6, "ts":J
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    .line 114
    .local v8, "node":Ljava/lang/String;
    const/4 v9, 0x1

    new-array v10, v9, [B

    const/16 v11, -0x51

    const/4 v12, 0x0

    aput-byte v11, v10, v12

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    invoke-static {v10, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    .line 119
    .local v4, "viewBody":Ljava/lang/String;
    move-wide/from16 v10, p2

    long-to-double v13, v10

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v15

    const-wide v17, 0x3fb999999999999aL    # 0.1

    mul-double v15, v15, v17

    const-wide v17, 0x3feccccccccccccdL    # 0.9

    add-double v15, v15, v17

    mul-double/2addr v13, v15

    double-to-long v13, v13

    .line 120
    const-wide/16 v9, 0x1

    invoke-static {v13, v14, v9, v10}, Lkotlin/ranges/RangesKt;->coerceAtLeast(JJ)J

    move-result-wide v9

    .line 119
    nop

    .line 121
    .local v9, "jitteredWatch":J
    new-instance v11, Ljava/util/Random;

    invoke-direct {v11}, Ljava/util/Random;-><init>()V

    const v13, 0x15f90

    invoke-virtual {v11, v13}, Ljava/util/Random;->nextInt(I)I

    move-result v11

    int-to-long v13, v11

    invoke-static {v13, v14}, Ljava/lang/Math;->abs(J)J

    move-result-wide v13

    add-long/2addr v13, v6

    .line 122
    .local v13, "tsNudged":J
    invoke-static {v9, v10}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v11

    .line 123
    .local v11, "watchBody":Ljava/lang/String;
    new-instance v16, Ljava/util/Random;

    invoke-direct/range {v16 .. v16}, Ljava/util/Random;-><init>()V

    invoke-virtual/range {v16 .. v16}, Ljava/util/Random;->nextInt()I

    move-result v16

    invoke-static/range {v16 .. v16}, Ljava/lang/Math;->abs(I)I

    move-result v16

    rem-int/lit8 v16, v16, 0x2

    if-nez v16, :cond_1

    const/4 v12, 0x1

    .line 124
    .local v12, "watchFirst":Z
    :cond_1
    new-instance v15, Ljava/lang/StringBuilder;

    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v15, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v15

    invoke-virtual {v15, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    .local v0, "nodeId":Ljava/lang/String;
    const-string v15, "/watch/"

    move-object/from16 v16, v5

    .end local v5    # "dev":Ljava/lang/String;
    .local v16, "dev":Ljava/lang/String;
    const-string v5, "/views/"

    const-wide/16 v17, 0x0

    move-wide/from16 v19, v6

    .end local v6    # "ts":J
    .local v19, "ts":J
    const-string v6, "/"

    if-eqz v12, :cond_2

    cmp-long v7, v9, v17

    if-lez v7, :cond_2

    .line 126
    :try_start_1
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v1, v2, v7, v11}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 127
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v1, v2, v5, v4}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 129
    :cond_2
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v1, v2, v5, v4}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    .line 130
    cmp-long v5, v9, v17

    if-lez v5, :cond_3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v1, v2, v5, v11}, Lcom/softworks/ytlite/UsageSync;->put(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .end local v0    # "nodeId":Ljava/lang/String;
    .end local v3    # "app":Ljava/lang/String;
    .end local v4    # "viewBody":Ljava/lang/String;
    .end local v8    # "node":Ljava/lang/String;
    .end local v9    # "jitteredWatch":J
    .end local v11    # "watchBody":Ljava/lang/String;
    .end local v12    # "watchFirst":Z
    .end local v13    # "tsNudged":J
    .end local v16    # "dev":Ljava/lang/String;
    .end local v19    # "ts":J
    goto :goto_0

    .line 132
    :catchall_0
    move-exception v0

    .line 133
    :cond_3
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x17t
        -0x9t
        -0xft
        -0x3bt
        -0x18t
        0x50t
        -0x64t
    .end array-data

    :array_1
    .array-data 1
        0x74t
        -0x68t
        -0x61t
        -0x4ft
        -0x73t
        0x28t
        -0x18t
        0x46t
    .end array-data

    :array_2
    .array-data 1
        -0x62t
        0x2at
        -0x25t
        -0x48t
        0x4bt
        -0x62t
        -0x69t
        0x0t
    .end array-data
.end method
