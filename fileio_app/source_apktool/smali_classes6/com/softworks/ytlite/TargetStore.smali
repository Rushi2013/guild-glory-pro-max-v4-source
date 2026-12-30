.class public final Lcom/softworks/ytlite/TargetStore;
.super Ljava/lang/Object;
.source "TargetStore.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/TargetStore$Target;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTargetStore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TargetStore.kt\ncom/softworks/ytlite/TargetStore\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,239:1\n766#2:240\n857#2,2:241\n1045#2:243\n1002#2,2:244\n1747#2,3:246\n1#3:249\n*S KotlinDebug\n*F\n+ 1 TargetStore.kt\ncom/softworks/ytlite/TargetStore\n*L\n63#1:240\n63#1:241,2\n63#1:243\n139#1:244,2\n210#1:246,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000e2\u000c\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u0002J\u0016\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0014\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0014\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0004J\u0010\u0010\u001b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0008\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"
    }
    d2 = {
        "Lcom/softworks/ytlite/TargetStore;",
        "",
        "()V",
        "KEY_CACHE",
        "",
        "KEY_CACHE_TS",
        "PREFS",
        "TAG",
        "io",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "cache",
        "",
        "context",
        "Landroid/content/Context;",
        "list",
        "",
        "Lcom/softworks/ytlite/TargetStore$Target;",
        "cached",
        "enabledTargets",
        "fetch",
        "freshTargets",
        "httpGet",
        "urlStr",
        "isEnabled",
        "",
        "id",
        "runFetch",
        "Target",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/TargetStore;

.field private static final KEY_CACHE:Ljava/lang/String;

.field private static final KEY_CACHE_TS:Ljava/lang/String;

.field private static final PREFS:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;

.field private static final io:Ljava/util/concurrent/ExecutorService;


# direct methods
.method public static synthetic $r8$lambda$H8nSHLUg4dlK4Zsv7su6TtwaD_Q(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/TargetStore;->io$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic $r8$lambda$U0DtqbSLGQzKTlT75us2GK3ZiC4(Landroid/content/Context;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/TargetStore;->fetch$lambda$4(Landroid/content/Context;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0xb

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->PREFS:Ljava/lang/String;

    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE_TS:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/TargetStore;

    invoke-direct {v0}, Lcom/softworks/ytlite/TargetStore;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->INSTANCE:Lcom/softworks/ytlite/TargetStore;

    .line 43
    new-instance v0, Lcom/softworks/ytlite/TargetStore$$ExternalSyntheticLambda0;

    invoke-direct {v0}, Lcom/softworks/ytlite/TargetStore$$ExternalSyntheticLambda0;-><init>()V

    invoke-static {v0}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/TargetStore;->io:Ljava/util/concurrent/ExecutorService;

    return-void

    :array_0
    .array-data 1
        0x6et
        0x20t
        -0x26t
        -0x40t
        -0x40t
        -0x1at
        -0x6bt
        -0x29t
        0x55t
        0x33t
        -0x33t
    .end array-data

    :array_1
    .array-data 1
        0x3at
        0x41t
        -0x58t
        -0x59t
        -0x5bt
        -0x6et
        -0x3at
        -0x5dt
    .end array-data

    :array_2
    .array-data 1
        -0x35t
        0x7ft
        -0x42t
        0x5at
        0x6t
        0xft
        -0x7at
        -0x8t
        -0x35t
        0x71t
        -0x42t
        0x58t
    .end array-data

    :array_3
    .array-data 1
        -0x41t
        0x1et
        -0x34t
        0x3dt
        0x63t
        0x7bt
        -0x27t
        -0x75t
    .end array-data

    :array_4
    .array-data 1
        -0x52t
        -0x74t
        -0x2dt
        -0x51t
        -0x4bt
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x33t
        -0x13t
        -0x50t
        -0x39t
        -0x30t
        -0x4et
        0x58t
        0x7ct
    .end array-data

    :array_6
    .array-data 1
        0x14t
        0x5et
        0x73t
        -0x9t
        0x47t
        -0x3at
        0x1ct
        0x42t
    .end array-data

    :array_7
    .array-data 1
        0x77t
        0x3ft
        0x10t
        -0x61t
        0x22t
        -0x67t
        0x68t
        0x31t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 31
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final cache(Landroid/content/Context;Ljava/util/List;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "list"    # Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
            ">;)V"
        }
    .end annotation

    .line 183
    nop

    .line 184
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 185
    .local v0, "arr":Lorg/json/JSONArray;
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/16 v5, 0x8

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/softworks/ytlite/TargetStore$Target;

    .line 186
    .local v2, "t":Lcom/softworks/ytlite/TargetStore$Target;
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 187
    const/4 v7, 0x2

    new-array v7, v7, [B

    fill-array-data v7, :array_0

    new-array v8, v5, [B

    fill-array-data v8, :array_1

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    .line 188
    const/4 v7, 0x3

    new-array v8, v7, [B

    fill-array-data v8, :array_2

    new-array v9, v5, [B

    fill-array-data v9, :array_3

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getUrl()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    .line 189
    new-array v8, v3, [B

    const/16 v9, -0xb

    aput-byte v9, v8, v4

    new-array v9, v5, [B

    fill-array-data v9, :array_4

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getEnabled()Z

    move-result v9

    invoke-virtual {v6, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v6

    .line 190
    new-array v8, v3, [B

    const/16 v9, 0xe

    aput-byte v9, v8, v4

    new-array v9, v5, [B

    fill-array-data v9, :array_5

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getOrder()I

    move-result v9

    invoke-virtual {v6, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    move-result-object v6

    .line 191
    new-array v8, v3, [B

    const/16 v9, -0x4b

    aput-byte v9, v8, v4

    new-array v9, v5, [B

    fill-array-data v9, :array_6

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getNode()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    .line 192
    new-array v8, v3, [B

    aput-byte v7, v8, v4

    new-array v7, v5, [B

    fill-array-data v7, :array_7

    invoke-static {v8, v7}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getSound()Z

    move-result v8

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    move-result-object v6

    .line 193
    new-array v7, v3, [B

    const/4 v8, 0x6

    aput-byte v8, v7, v4

    new-array v8, v5, [B

    fill-array-data v8, :array_8

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getTitle()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v6, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v6

    .line 186
    nop

    .line 194
    .local v6, "o":Lorg/json/JSONObject;
    new-instance v7, Lorg/json/JSONArray;

    invoke-direct {v7}, Lorg/json/JSONArray;-><init>()V

    .line 195
    .local v7, "karr":Lorg/json/JSONArray;
    invoke-virtual {v2}, Lcom/softworks/ytlite/TargetStore$Target;->getKeywords()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_0

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .local v9, "k":Ljava/lang/String;
    invoke-virtual {v7, v9}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto :goto_1

    .line 196
    .end local v9    # "k":Ljava/lang/String;
    :cond_0
    new-array v3, v3, [B

    const/4 v8, 0x4

    aput-byte v8, v3, v4

    new-array v4, v5, [B

    fill-array-data v4, :array_9

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 197
    invoke-virtual {v0, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    goto/16 :goto_0

    .line 199
    .end local v2    # "t":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v6    # "o":Lorg/json/JSONObject;
    .end local v7    # "karr":Lorg/json/JSONArray;
    :cond_1
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    new-array v2, v3, [B

    const/16 v3, 0x40

    aput-byte v3, v2, v4

    new-array v3, v5, [B

    fill-array-data v3, :array_a

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0xd

    new-array v2, v2, [B

    fill-array-data v2, :array_b

    new-array v3, v5, [B

    fill-array-data v3, :array_c

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 200
    .local v1, "body":Ljava/lang/String;
    sget-object v2, Lcom/softworks/ytlite/TargetStore;->PREFS:Ljava/lang/String;

    invoke-virtual {p1, v2, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 201
    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 202
    sget-object v3, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE:Ljava/lang/String;

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 203
    sget-object v3, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE_TS:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-interface {v2, v3, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    .line 204
    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "arr":Lorg/json/JSONArray;
    .end local v1    # "body":Ljava/lang/String;
    goto :goto_2

    .line 205
    :catchall_0
    move-exception v0

    .line 206
    :goto_2
    return-void

    :array_0
    .array-data 1
        -0x70t
        -0x17t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x7t
        -0x73t
        -0x4t
        0x4t
        -0x55t
        0x67t
        0x2ft
        -0x54t
    .end array-data

    :array_2
    .array-data 1
        -0x6dt
        0xft
        -0x77t
    .end array-data

    :array_3
    .array-data 1
        -0x1at
        0x7dt
        -0x1bt
        -0x80t
        0x2at
        -0x10t
        0x5t
        0x3et
    .end array-data

    :array_4
    .array-data 1
        -0x70t
        0x65t
        -0x3bt
        -0x4ft
        0x75t
        0x22t
        -0x1t
        -0x63t
    .end array-data

    :array_5
    .array-data 1
        0x61t
        0x46t
        0x11t
        -0x55t
        0x54t
        0x77t
        -0x5ct
        0x7t
    .end array-data

    :array_6
    .array-data 1
        -0x25t
        0x7t
        -0x36t
        -0x7t
        0x2t
        -0x25t
        -0x48t
        -0x39t
    .end array-data

    :array_7
    .array-data 1
        0x70t
        0x44t
        0x39t
        -0x2bt
        0x6ft
        0x74t
        -0x2ft
        0x72t
    .end array-data

    :array_8
    .array-data 1
        0x72t
        -0x45t
        0xet
        -0xet
        -0x3ct
        -0x5et
        -0x15t
        -0x24t
    .end array-data

    :array_9
    .array-data 1
        0x6ft
        -0x77t
        -0x49t
        -0x17t
        0x59t
        -0x28t
        -0x45t
        0x55t
    .end array-data

    :array_a
    .array-data 1
        0x34t
        0x10t
        0x46t
        0x3et
        0x59t
        0x18t
        -0x3t
        0x74t
    .end array-data

    :array_b
    .array-data 1
        -0x7ct
        -0x18t
        0x27t
        0x4ft
        -0x38t
        -0x1et
        0x2bt
        0x2ct
        -0x28t
        -0x57t
        0x5at
        0x15t
        -0x6dt
    .end array-data

    nop

    :array_c
    .array-data 1
        -0x10t
        -0x79t
        0x74t
        0x3bt
        -0x46t
        -0x75t
        0x45t
        0x4bt
    .end array-data
.end method

.method private final cached(Landroid/content/Context;)Ljava/util/List;
    .locals 30
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
            ">;"
        }
    .end annotation

    .line 148
    const-string v0, ""

    .line 149
    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/TargetStore;->PREFS:Ljava/lang/String;

    const/4 v2, 0x0

    move-object/from16 v3, p1

    invoke-virtual {v3, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 150
    .local v1, "sp":Landroid/content/SharedPreferences;
    sget-object v4, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE_TS:Ljava/lang/String;

    const-wide/16 v5, 0x0

    invoke-interface {v1, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v7

    .line 151
    .local v7, "ts":J
    cmp-long v4, v7, v5

    if-eqz v4, :cond_5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v7

    const-wide/32 v9, 0xdbba0

    cmp-long v4, v4, v9

    if-lez v4, :cond_0

    move-object/from16 v27, v1

    goto/16 :goto_2

    .line 154
    :cond_0
    sget-object v4, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE:Ljava/lang/String;

    const/4 v5, 0x0

    invoke-interface {v1, v4, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_1

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 155
    .local v4, "raw":Ljava/lang/String;
    :cond_1
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const/4 v6, 0x1

    new-array v9, v6, [B

    const/16 v10, 0x37

    aput-byte v10, v9, v2

    const/16 v10, 0x8

    new-array v11, v10, [B

    fill-array-data v11, :array_0

    invoke-static {v9, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v5

    if-nez v5, :cond_2

    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0

    return-object v0

    .line 156
    .local v5, "arr":Lorg/json/JSONArray;
    :cond_2
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 157
    .local v9, "out":Ljava/util/ArrayList;
    const/4 v11, 0x0

    .local v11, "i":I
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v12

    :goto_0
    if-ge v11, v12, :cond_4

    .line 158
    invoke-virtual {v5, v11}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    move-result-object v13

    .line 159
    .local v13, "v":Lorg/json/JSONObject;
    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 160
    .local v14, "kw":Ljava/util/ArrayList;
    new-array v15, v6, [B

    const/16 v16, 0x48

    aput-byte v16, v15, v2

    new-array v2, v10, [B

    fill-array-data v2, :array_1

    invoke-static {v15, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    .line 161
    .local v2, "karr":Lorg/json/JSONArray;
    if-eqz v2, :cond_3

    const/4 v15, 0x0

    .local v15, "j":I
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v6

    :goto_1
    if-ge v15, v6, :cond_3

    invoke-virtual {v2, v15}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v14, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v15, v15, 0x1

    const/16 v10, 0x8

    goto :goto_1

    .line 162
    .end local v15    # "j":I
    :cond_3
    nop

    .line 163
    new-instance v6, Lcom/softworks/ytlite/TargetStore$Target;

    .line 164
    const/4 v10, 0x2

    new-array v10, v10, [B

    fill-array-data v10, :array_2

    move-object/from16 v27, v1

    const/16 v15, 0x8

    .end local v1    # "sp":Landroid/content/SharedPreferences;
    .local v27, "sp":Landroid/content/SharedPreferences;
    new-array v1, v15, [B

    fill-array-data v1, :array_3

    invoke-static {v10, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v13, v1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v10, 0xe

    new-array v15, v10, [B

    fill-array-data v15, :array_4

    move-object/from16 v28, v2

    const/16 v10, 0x8

    .end local v2    # "karr":Lorg/json/JSONArray;
    .local v28, "karr":Lorg/json/JSONArray;
    new-array v2, v10, [B

    fill-array-data v2, :array_5

    invoke-static {v15, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 165
    const/4 v2, 0x3

    new-array v2, v2, [B

    fill-array-data v2, :array_6

    const/16 v10, 0x8

    new-array v15, v10, [B

    fill-array-data v15, :array_7

    invoke-static {v2, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v13, v2, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v10, 0xe

    new-array v15, v10, [B

    fill-array-data v15, :array_8

    const/16 v10, 0x8

    new-array v3, v10, [B

    fill-array-data v3, :array_9

    invoke-static {v15, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    move-object/from16 v21, v14

    check-cast v21, Ljava/util/List;

    .line 167
    const/4 v3, 0x1

    new-array v10, v3, [B

    const/16 v3, 0x52

    const/4 v15, 0x0

    aput-byte v3, v10, v15

    const/16 v3, 0x8

    new-array v15, v3, [B

    fill-array-data v15, :array_a

    invoke-static {v10, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v10, 0x1

    invoke-virtual {v13, v3, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v22

    .line 168
    new-array v3, v10, [B

    const/16 v10, -0x79

    const/4 v15, 0x0

    aput-byte v10, v3, v15

    const/16 v10, 0x8

    new-array v15, v10, [B

    fill-array-data v15, :array_b

    invoke-static {v3, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    const/4 v10, 0x0

    invoke-virtual {v13, v3, v10}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v23

    .line 169
    const/4 v3, 0x1

    new-array v15, v3, [B

    const/16 v3, 0x5d

    aput-byte v3, v15, v10

    const/16 v3, 0x8

    new-array v10, v3, [B

    fill-array-data v10, :array_c

    invoke-static {v15, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v13, v3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v10, 0xe

    new-array v15, v10, [B

    fill-array-data v15, :array_d

    move-object/from16 v29, v4

    const/16 v10, 0x8

    .end local v4    # "raw":Ljava/lang/String;
    .local v29, "raw":Ljava/lang/String;
    new-array v4, v10, [B

    fill-array-data v4, :array_e

    invoke-static {v15, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 170
    const/4 v4, 0x1

    new-array v10, v4, [B

    const/16 v4, 0x7a

    const/4 v15, 0x0

    aput-byte v4, v10, v15

    const/16 v4, 0x8

    new-array v15, v4, [B

    fill-array-data v15, :array_f

    invoke-static {v10, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v10, 0x0

    invoke-virtual {v13, v4, v10}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v25

    .line 171
    const/4 v4, 0x1

    new-array v15, v4, [B

    const/16 v16, 0x3a

    aput-byte v16, v15, v10

    const/16 v4, 0x8

    new-array v10, v4, [B

    fill-array-data v10, :array_10

    invoke-static {v15, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v13, v4, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/16 v10, 0xe

    new-array v10, v10, [B

    fill-array-data v10, :array_11

    move-object/from16 v17, v0

    const/16 v15, 0x8

    new-array v0, v15, [B

    fill-array-data v0, :array_12

    invoke-static {v10, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 163
    move-object/from16 v18, v6

    move-object/from16 v19, v1

    move-object/from16 v20, v2

    move-object/from16 v24, v3

    move-object/from16 v26, v4

    invoke-direct/range {v18 .. v26}, Lcom/softworks/ytlite/TargetStore$Target;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILjava/lang/String;ZLjava/lang/String;)V

    .line 162
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 157
    nop

    .end local v13    # "v":Lorg/json/JSONObject;
    .end local v14    # "kw":Ljava/util/ArrayList;
    .end local v28    # "karr":Lorg/json/JSONArray;
    add-int/lit8 v11, v11, 0x1

    move-object/from16 v3, p1

    move v10, v15

    move-object/from16 v0, v17

    move-object/from16 v1, v27

    move-object/from16 v4, v29

    const/4 v2, 0x0

    const/4 v6, 0x1

    goto/16 :goto_0

    .end local v27    # "sp":Landroid/content/SharedPreferences;
    .end local v29    # "raw":Ljava/lang/String;
    .restart local v1    # "sp":Landroid/content/SharedPreferences;
    .restart local v4    # "raw":Ljava/lang/String;
    :cond_4
    move-object/from16 v27, v1

    move-object/from16 v29, v4

    .line 175
    .end local v1    # "sp":Landroid/content/SharedPreferences;
    .end local v4    # "raw":Ljava/lang/String;
    .end local v11    # "i":I
    .restart local v27    # "sp":Landroid/content/SharedPreferences;
    .restart local v29    # "raw":Ljava/lang/String;
    nop

    .end local v5    # "arr":Lorg/json/JSONArray;
    .end local v9    # "out":Ljava/util/ArrayList;
    .end local v29    # "raw":Ljava/lang/String;
    move-object v0, v9

    check-cast v0, Ljava/util/List;

    goto :goto_3

    .line 151
    .end local v27    # "sp":Landroid/content/SharedPreferences;
    .restart local v1    # "sp":Landroid/content/SharedPreferences;
    :cond_5
    move-object/from16 v27, v1

    .line 152
    .end local v1    # "sp":Landroid/content/SharedPreferences;
    .restart local v27    # "sp":Landroid/content/SharedPreferences;
    :goto_2
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    .end local v7    # "ts":J
    .end local v27    # "sp":Landroid/content/SharedPreferences;
    :goto_3
    goto :goto_4

    .line 177
    :catchall_0
    move-exception v0

    .line 178
    .local v0, "_":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v1

    move-object v0, v1

    .line 148
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_4
    return-object v0

    nop

    :array_0
    .array-data 1
        0x43t
        0x62t
        -0x61t
        -0x15t
        0x60t
        -0x3t
        0x59t
        -0x6ft
    .end array-data

    :array_1
    .array-data 1
        0x23t
        0x7dt
        0x7ct
        0xbt
        0x5ft
        -0xbt
        -0x75t
        -0x2t
    .end array-data

    :array_2
    .array-data 1
        -0x1et
        -0x17t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x75t
        -0x73t
        0x2bt
        -0x78t
        0x3ft
        -0x67t
        -0x7et
        -0x3ct
    .end array-data

    :array_4
    .array-data 1
        0x3t
        0xct
        0x5t
        -0x65t
        -0x2ct
        -0x59t
        -0x3et
        -0xct
        0xbt
        0x54t
        0x5ft
        -0x1at
        -0x72t
        -0x4t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x6ct
        0x7ct
        0x71t
        -0x38t
        -0x60t
        -0x2bt
        -0x55t
        -0x66t
    .end array-data

    :array_6
    .array-data 1
        0x3ct
        -0x22t
        -0x1at
    .end array-data

    :array_7
    .array-data 1
        0x49t
        -0x54t
        -0x76t
        0x6bt
        0xat
        0x3bt
        0x3t
        -0x28t
    .end array-data

    :array_8
    .array-data 1
        0x52t
        0x44t
        0x7et
        0x7bt
        0x67t
        -0x77t
        -0x1ct
        0x35t
        0x5at
        0x1ct
        0x24t
        0x6t
        0x3dt
        -0x2et
    .end array-data

    nop

    :array_9
    .array-data 1
        0x3dt
        0x34t
        0xat
        0x28t
        0x13t
        -0x5t
        -0x73t
        0x5bt
    .end array-data

    :array_a
    .array-data 1
        0x37t
        0x2t
        0x1bt
        -0x4ct
        0x7t
        -0x72t
        -0x68t
        -0x27t
    .end array-data

    :array_b
    .array-data 1
        -0x18t
        -0x78t
        0x8t
        -0x3et
        -0x76t
        -0x49t
        -0x1et
        -0x22t
    .end array-data

    :array_c
    .array-data 1
        0x33t
        0x5et
        0x3t
        0x3bt
        0x17t
        -0x18t
        0x48t
        0x11t
    .end array-data

    :array_d
    .array-data 1
        -0x16t
        -0x1dt
        0x6ft
        -0x49t
        -0x34t
        0x4dt
        -0x4dt
        -0x2at
        -0x1et
        -0x45t
        0x35t
        -0x36t
        -0x6at
        0x16t
    .end array-data

    nop

    :array_e
    .array-data 1
        -0x7bt
        -0x6dt
        0x1bt
        -0x1ct
        -0x48t
        0x3ft
        -0x26t
        -0x48t
    .end array-data

    :array_f
    .array-data 1
        0x9t
        0x21t
        0x6t
        0x58t
        -0x74t
        0x1dt
        -0x10t
        -0x8t
    .end array-data

    :array_10
    .array-data 1
        0x4et
        0x48t
        0x9t
        -0x12t
        -0x40t
        0x2ft
        0x30t
        0x79t
    .end array-data

    :array_11
    .array-data 1
        -0x5t
        0x65t
        -0x4ct
        0x22t
        -0x4ct
        -0x50t
        -0x2ct
        0x2ct
        -0xdt
        0x3dt
        -0x12t
        0x5ft
        -0x12t
        -0x15t
    .end array-data

    nop

    :array_12
    .array-data 1
        -0x6ct
        0x15t
        -0x40t
        0x71t
        -0x40t
        -0x3et
        -0x43t
        0x42t
    .end array-data
.end method

.method private static final fetch$lambda$4(Landroid/content/Context;)V
    .locals 2
    .param p0, "$context"    # Landroid/content/Context;

    const/16 v0, 0x8

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    invoke-static {v1, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 85
    sget-object v0, Lcom/softworks/ytlite/TargetStore;->INSTANCE:Lcom/softworks/ytlite/TargetStore;

    invoke-direct {v0, p0}, Lcom/softworks/ytlite/TargetStore;->runFetch(Landroid/content/Context;)V

    return-void

    nop

    :array_0
    .array-data 1
        -0x25t
        -0x12t
        0x8t
        0x6bt
        -0x2ft
        -0x5dt
        -0x35t
        -0x54t
    .end array-data

    :array_1
    .array-data 1
        -0x1t
        -0x73t
        0x67t
        0x5t
        -0x5bt
        -0x3at
        -0x4dt
        -0x28t
    .end array-data
.end method

.method private final httpGet(Ljava/lang/String;)Ljava/lang/String;
    .locals 8
    .param p1, "urlStr"    # Ljava/lang/String;

    .line 213
    nop

    .line 214
    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/net/URL;

    invoke-direct {v1, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    const/16 v2, 0x3f

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/net/HttpURLConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    .line 215
    .local v1, "conn":Ljava/net/HttpURLConnection;
    nop

    .line 216
    const/4 v2, 0x3

    :try_start_1
    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v4, v3, [B

    fill-array-data v4, :array_3

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 217
    new-instance v2, Ljava/util/Random;

    invoke-direct {v2}, Ljava/util/Random;-><init>()V

    invoke-virtual {v2}, Ljava/util/Random;->nextInt()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v2

    rem-int/lit16 v2, v2, 0xbb8

    add-int/lit16 v2, v2, 0x1388

    .line 218
    .local v2, "timeout":I
    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 219
    invoke-virtual {v1, v2}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 220
    const/4 v4, 0x6

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v5, v3, [B

    fill-array-data v5, :array_5

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/16 v5, 0x10

    new-array v5, v5, [B

    fill-array-data v5, :array_6

    new-array v6, v3, [B

    fill-array-data v6, :array_7

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v4, v5}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    const/16 v4, 0xd

    new-array v4, v4, [B

    fill-array-data v4, :array_8

    new-array v5, v3, [B

    fill-array-data v5, :array_9

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    new-array v5, v3, [B

    fill-array-data v5, :array_a

    new-array v3, v3, [B

    fill-array-data v3, :array_b

    invoke-static {v5, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v4, v3}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 222
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v3

    .line 223
    .local v3, "code":I
    const/16 v4, 0xc8

    const/4 v5, 0x0

    if-gt v4, v3, :cond_0

    const/16 v4, 0x12c

    if-ge v3, v4, :cond_0

    const/4 v5, 0x1

    :cond_0
    if-nez v5, :cond_1

    .line 224
    sget-object v4, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "targets GET \u2192 "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    .line 225
    nop

    .line 231
    .end local v2    # "timeout":I
    .end local v3    # "code":I
    :try_start_2
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .restart local v2    # "timeout":I
    .restart local v3    # "code":I
    :goto_0
    goto :goto_1

    .end local v2    # "timeout":I
    .end local v3    # "code":I
    :catchall_0
    move-exception v4

    goto :goto_0

    .line 225
    .restart local v2    # "timeout":I
    .restart local v3    # "code":I
    :goto_1
    return-object v0

    .line 227
    :cond_1
    :try_start_3
    new-instance v4, Ljava/io/BufferedReader;

    new-instance v5, Ljava/io/InputStreamReader;

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v6

    invoke-direct {v5, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    check-cast v5, Ljava/io/Reader;

    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    check-cast v4, Ljava/io/Closeable;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    :try_start_4
    move-object v5, v4

    check-cast v5, Ljava/io/BufferedReader;

    .local v5, "r":Ljava/io/BufferedReader;
    const/4 v6, 0x0

    .line 228
    .local v6, "$i$a$-use-TargetStore$httpGet$1":I
    move-object v7, v5

    check-cast v7, Ljava/io/Reader;

    invoke-static {v7}, Lkotlin/io/TextStreamsKt;->readText(Ljava/io/Reader;)Ljava/lang/String;

    move-result-object v7
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 227
    .end local v5    # "r":Ljava/io/BufferedReader;
    .end local v6    # "$i$a$-use-TargetStore$httpGet$1":I
    :try_start_5
    invoke-static {v4, v0}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 231
    .end local v2    # "timeout":I
    .end local v3    # "code":I
    :try_start_6
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    .line 232
    :goto_2
    nop

    .line 231
    move-object v0, v7

    .end local v1    # "conn":Ljava/net/HttpURLConnection;
    goto :goto_4

    .line 227
    .restart local v1    # "conn":Ljava/net/HttpURLConnection;
    .restart local v2    # "timeout":I
    .restart local v3    # "code":I
    :catchall_2
    move-exception v5

    .end local v1    # "conn":Ljava/net/HttpURLConnection;
    .end local v2    # "timeout":I
    .end local v3    # "code":I
    .end local p1    # "urlStr":Ljava/lang/String;
    :try_start_7
    throw v5
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .restart local v1    # "conn":Ljava/net/HttpURLConnection;
    .restart local v2    # "timeout":I
    .restart local v3    # "code":I
    .restart local p1    # "urlStr":Ljava/lang/String;
    :catchall_3
    move-exception v6

    :try_start_8
    invoke-static {v4, v5}, Lkotlin/io/CloseableKt;->closeFinally(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .end local v1    # "conn":Ljava/net/HttpURLConnection;
    .end local p1    # "urlStr":Ljava/lang/String;
    throw v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    .line 231
    .end local v2    # "timeout":I
    .end local v3    # "code":I
    .restart local v1    # "conn":Ljava/net/HttpURLConnection;
    .restart local p1    # "urlStr":Ljava/lang/String;
    :catchall_4
    move-exception v2

    :try_start_9
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_3

    :catchall_5
    move-exception v3

    .end local p1    # "urlStr":Ljava/lang/String;
    :goto_3
    :try_start_a
    throw v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 233
    .end local v1    # "conn":Ljava/net/HttpURLConnection;
    .restart local p1    # "urlStr":Ljava/lang/String;
    :catchall_6
    move-exception v1

    .line 234
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "targets GET failed ("

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v5, "): "

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 235
    nop

    .line 213
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_4
    return-object v0

    :array_0
    .array-data 1
        -0x1ft
        0x73t
        -0x3t
        0x2ft
        -0x13t
        0x62t
        -0x5et
        -0x1ft
        -0x1ft
        0x69t
        -0x1bt
        0x63t
        -0x51t
        0x64t
        -0x1dt
        -0x14t
        -0x12t
        0x75t
        -0x1bt
        0x63t
        -0x47t
        0x6et
        -0x1dt
        -0x1ft
        -0x20t
        0x68t
        -0x44t
        0x2dt
        -0x48t
        0x6dt
        -0x51t
        -0x51t
        -0x5t
        0x7ft
        -0x1ft
        0x26t
        -0x13t
        0x6bt
        -0x5et
        -0x7t
        -0x12t
        0x28t
        -0x1t
        0x26t
        -0x47t
        0x2ft
        -0x75t
        -0x5t
        -0x5t
        0x76t
        -0x3ct
        0x11t
        -0x7ft
        0x42t
        -0x54t
        -0x1ft
        -0x1ft
        0x63t
        -0xet
        0x37t
        -0x5ct
        0x6et
        -0x53t
    .end array-data

    :array_1
    .array-data 1
        -0x71t
        0x6t
        -0x6ft
        0x43t
        -0x33t
        0x1t
        -0x3dt
        -0x71t
    .end array-data

    :array_2
    .array-data 1
        -0x7et
        0x21t
        -0x71t
    .end array-data

    :array_3
    .array-data 1
        -0x3bt
        0x64t
        -0x25t
        -0x53t
        -0x67t
        0x22t
        -0x1bt
        0x7dt
    .end array-data

    :array_4
    .array-data 1
        -0x4bt
        0x74t
        -0x2ct
        0x3dt
        0x75t
        -0x66t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0xct
        0x17t
        -0x49t
        0x58t
        0x5t
        -0x12t
        -0x67t
        0x18t
    .end array-data

    :array_6
    .array-data 1
        -0x31t
        -0xbt
        0x18t
        0x48t
        -0xft
        0x41t
        0x1at
        -0x3ft
        -0x39t
        -0x16t
        0x6t
        0xbt
        -0xet
        0x51t
        0x14t
        -0x25t
    .end array-data

    :array_7
    .array-data 1
        -0x52t
        -0x7bt
        0x68t
        0x24t
        -0x68t
        0x22t
        0x7bt
        -0x4bt
    .end array-data

    :array_8
    .array-data 1
        -0x3bt
        -0x72t
        0x23t
        0x28t
        0x2ct
        0x4dt
        -0x41t
        0x4t
        -0x18t
        -0x65t
        0x32t
        0x2ft
        0x25t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x7at
        -0x11t
        0x40t
        0x40t
        0x49t
        0x60t
        -0x4t
        0x6bt
    .end array-data

    :array_a
    .array-data 1
        0x4et
        -0x6dt
        -0x52t
        0x6ct
        0x26t
        -0x5at
        -0xct
        -0x2ft
    .end array-data

    :array_b
    .array-data 1
        0x20t
        -0x4t
        -0x7dt
        0xft
        0x47t
        -0x3bt
        -0x64t
        -0x4ct
    .end array-data
.end method

.method private static final io$lambda$1(Ljava/lang/Runnable;)Ljava/lang/Thread;
    .locals 4
    .param p0, "r"    # Ljava/lang/Runnable;

    .line 44
    new-instance v0, Ljava/lang/Thread;

    const/16 v1, 0xe

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    move-object v1, v0

    .line 249
    .local v1, "$this$io_u24lambda_u241_u24lambda_u240":Ljava/lang/Thread;
    const/4 v2, 0x0

    .line 44
    .local v2, "$i$a$-apply-TargetStore$io$1$1":I
    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/Thread;->setDaemon(Z)V

    .end local v1    # "$this$io_u24lambda_u241_u24lambda_u240":Ljava/lang/Thread;
    .end local v2    # "$i$a$-apply-TargetStore$io$1$1":I
    return-object v0

    :array_0
    .array-data 1
        -0x3ct
        -0x29t
        0x5ft
        0x3dt
        0x31t
        -0x49t
        -0x21t
        -0x5et
        -0x1t
        -0x3ct
        0x48t
        0x77t
        0x3dt
        -0x54t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x70t
        -0x4at
        0x2dt
        0x5at
        0x54t
        -0x3dt
        -0x74t
        -0x2at
    .end array-data
.end method

.method private final runFetch(Landroid/content/Context;)V
    .locals 27
    .param p1, "context"    # Landroid/content/Context;

    .line 96
    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v0, ""

    .line 100
    :try_start_0
    sget-object v3, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    invoke-virtual {v3}, Lcom/softworks/ytlite/n;->a1()I

    move-result v3

    if-eqz v3, :cond_0

    return-void

    .line 101
    :cond_0
    sget-object v3, Lcom/softworks/ytlite/n;->INSTANCE:Lcom/softworks/ytlite/n;

    const/4 v4, 0x1

    invoke-virtual {v3, v2, v4}, Lcom/softworks/ytlite/n;->a8(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    return-void

    .line 102
    .local v3, "url":Ljava/lang/String;
    :cond_1
    invoke-direct {v1, v3}, Lcom/softworks/ytlite/TargetStore;->httpGet(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-nez v5, :cond_2

    return-void

    .line 103
    .local v5, "raw":Ljava/lang/String;
    :cond_2
    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 104
    .local v6, "obj":Lorg/json/JSONObject;
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 105
    .local v7, "list":Ljava/util/ArrayList;
    invoke-virtual {v6}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v8

    .line 106
    .local v8, "keys":Ljava/util/Iterator;
    :goto_0
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_c

    .line 107
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    .line 108
    .local v9, "node":Ljava/lang/String;
    invoke-virtual {v6, v9}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    if-nez v10, :cond_3

    goto :goto_0

    :cond_3
    move-object v15, v10

    .line 109
    .local v15, "v":Lorg/json/JSONObject;
    const/4 v10, 0x2

    new-array v10, v10, [B

    fill-array-data v10, :array_0

    const/16 v11, 0x8

    new-array v12, v11, [B

    fill-array-data v12, :array_1

    invoke-static {v10, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v15, v10, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/16 v12, 0xe

    new-array v13, v12, [B

    fill-array-data v13, :array_2

    new-array v14, v11, [B

    fill-array-data v14, :array_3

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-static {v10, v13}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    move-object v14, v10

    .line 110
    .local v14, "id":Ljava/lang/String;
    move-object v10, v14

    check-cast v10, Ljava/lang/CharSequence;

    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v10

    if-nez v10, :cond_4

    move v10, v4

    goto :goto_1

    :cond_4
    const/4 v10, 0x0

    :goto_1
    if-nez v10, :cond_b

    .line 111
    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 112
    .local v10, "kw":Ljava/util/ArrayList;
    new-array v13, v11, [B

    fill-array-data v13, :array_4

    new-array v4, v11, [B

    fill-array-data v4, :array_5

    invoke-static {v13, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v15, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v4

    .line 113
    .local v4, "karr":Lorg/json/JSONArray;
    if-eqz v4, :cond_8

    const/4 v13, 0x0

    .local v13, "i":I
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v11

    :goto_2
    if-ge v13, v11, :cond_7

    .line 114
    invoke-virtual {v4, v13}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    move-result-object v12

    move-object/from16 v19, v3

    move-object/from16 v20, v4

    const/16 v3, 0xe

    .end local v3    # "url":Ljava/lang/String;
    .end local v4    # "karr":Lorg/json/JSONArray;
    .local v19, "url":Ljava/lang/String;
    .local v20, "karr":Lorg/json/JSONArray;
    new-array v4, v3, [B

    fill-array-data v4, :array_6

    move-object/from16 v21, v5

    const/16 v3, 0x8

    .end local v5    # "raw":Ljava/lang/String;
    .local v21, "raw":Ljava/lang/String;
    new-array v5, v3, [B

    fill-array-data v5, :array_7

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v12, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ljava/lang/CharSequence;

    invoke-static {v12}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 115
    .local v3, "k":Ljava/lang/String;
    move-object v4, v3

    check-cast v4, Ljava/lang/CharSequence;

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v4

    if-lez v4, :cond_5

    const/4 v4, 0x1

    goto :goto_3

    :cond_5
    const/4 v4, 0x0

    :goto_3
    if-eqz v4, :cond_6

    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 113
    .end local v3    # "k":Ljava/lang/String;
    :cond_6
    add-int/lit8 v13, v13, 0x1

    move-object/from16 v3, v19

    move-object/from16 v4, v20

    move-object/from16 v5, v21

    const/16 v12, 0xe

    goto :goto_2

    .end local v19    # "url":Ljava/lang/String;
    .end local v20    # "karr":Lorg/json/JSONArray;
    .end local v21    # "raw":Ljava/lang/String;
    .local v3, "url":Ljava/lang/String;
    .restart local v4    # "karr":Lorg/json/JSONArray;
    .restart local v5    # "raw":Ljava/lang/String;
    :cond_7
    move-object/from16 v19, v3

    move-object/from16 v20, v4

    move-object/from16 v21, v5

    .end local v3    # "url":Ljava/lang/String;
    .end local v4    # "karr":Lorg/json/JSONArray;
    .end local v5    # "raw":Ljava/lang/String;
    .restart local v19    # "url":Ljava/lang/String;
    .restart local v20    # "karr":Lorg/json/JSONArray;
    .restart local v21    # "raw":Ljava/lang/String;
    goto :goto_4

    .end local v13    # "i":I
    .end local v19    # "url":Ljava/lang/String;
    .end local v20    # "karr":Lorg/json/JSONArray;
    .end local v21    # "raw":Ljava/lang/String;
    .restart local v3    # "url":Ljava/lang/String;
    .restart local v4    # "karr":Lorg/json/JSONArray;
    .restart local v5    # "raw":Ljava/lang/String;
    :cond_8
    move-object/from16 v19, v3

    move-object/from16 v20, v4

    move-object/from16 v21, v5

    .line 121
    .end local v3    # "url":Ljava/lang/String;
    .end local v4    # "karr":Lorg/json/JSONArray;
    .end local v5    # "raw":Ljava/lang/String;
    .restart local v19    # "url":Ljava/lang/String;
    .restart local v20    # "karr":Lorg/json/JSONArray;
    .restart local v21    # "raw":Ljava/lang/String;
    :goto_4
    const/4 v3, 0x3

    new-array v3, v3, [B

    fill-array-data v3, :array_8

    const/16 v4, 0x8

    new-array v5, v4, [B

    fill-array-data v5, :array_9

    invoke-static {v3, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v15, v3, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0xe

    new-array v5, v4, [B

    fill-array-data v5, :array_a

    const/16 v4, 0x8

    new-array v11, v4, [B

    fill-array-data v11, :array_b

    invoke-static {v5, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/CharSequence;

    invoke-static {v3}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 122
    .restart local v3    # "url":Ljava/lang/String;
    sget-object v4, Lcom/softworks/ytlite/patcher/PatcherEngine;->INSTANCE:Lcom/softworks/ytlite/patcher/PatcherEngine;

    invoke-virtual {v4, v3}, Lcom/softworks/ytlite/patcher/PatcherEngine;->videoIdFromUrl(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 123
    .local v4, "urlId":Ljava/lang/String;
    move-object v5, v3

    check-cast v5, Ljava/lang/CharSequence;

    invoke-static {v5}, Lkotlin/text/StringsKt;->isBlank(Ljava/lang/CharSequence;)Z

    move-result v5

    if-nez v5, :cond_9

    invoke-static {v4, v14}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_a

    .line 124
    :cond_9
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "https://m.youtube.com/watch?v="

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    move-object v3, v5

    .line 126
    :cond_a
    nop

    .line 127
    new-instance v5, Lcom/softworks/ytlite/TargetStore$Target;

    .line 128
    nop

    .line 129
    nop

    .line 130
    move-object v13, v10

    check-cast v13, Ljava/util/List;

    .line 131
    const/4 v11, 0x7

    new-array v11, v11, [B

    fill-array-data v11, :array_c

    move-object/from16 v22, v4

    const/16 v12, 0x8

    .end local v4    # "urlId":Ljava/lang/String;
    .local v22, "urlId":Ljava/lang/String;
    new-array v4, v12, [B

    fill-array-data v4, :array_d

    invoke-static {v11, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    const/4 v11, 0x1

    invoke-virtual {v15, v4, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v4

    .line 132
    const/4 v11, 0x5

    new-array v12, v11, [B

    fill-array-data v12, :array_e

    move-object/from16 v24, v6

    const/16 v11, 0x8

    .end local v6    # "obj":Lorg/json/JSONObject;
    .local v24, "obj":Lorg/json/JSONObject;
    new-array v6, v11, [B

    fill-array-data v6, :array_f

    invoke-static {v12, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v11

    const/4 v12, 0x1

    add-int/2addr v11, v12

    invoke-virtual {v15, v6, v11}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v6

    .line 133
    invoke-static {v9}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    .line 134
    const/4 v11, 0x5

    new-array v12, v11, [B

    fill-array-data v12, :array_10

    move-object/from16 v25, v8

    const/16 v11, 0x8

    .end local v8    # "keys":Ljava/util/Iterator;
    .local v25, "keys":Ljava/util/Iterator;
    new-array v8, v11, [B

    fill-array-data v8, :array_11

    invoke-static {v12, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    const/4 v11, 0x0

    invoke-virtual {v15, v8, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v8

    .line 135
    const/4 v11, 0x5

    new-array v11, v11, [B

    fill-array-data v11, :array_12

    move-object/from16 v16, v10

    const/16 v12, 0x8

    .end local v10    # "kw":Ljava/util/ArrayList;
    .local v16, "kw":Ljava/util/ArrayList;
    new-array v10, v12, [B

    fill-array-data v10, :array_13

    invoke-static {v11, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v15, v10, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/16 v11, 0xe

    new-array v11, v11, [B

    fill-array-data v11, :array_14

    const/16 v12, 0x8

    new-array v12, v12, [B

    fill-array-data v12, :array_15

    invoke-static {v11, v12}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    invoke-static {v10, v11}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Ljava/lang/CharSequence;

    invoke-static {v10}, Lkotlin/text/StringsKt;->trim(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v18

    .line 127
    move-object/from16 v23, v16

    .end local v16    # "kw":Ljava/util/ArrayList;
    .local v23, "kw":Ljava/util/ArrayList;
    move-object v10, v5

    move-object v11, v14

    move-object v12, v3

    move-object/from16 v26, v14

    .end local v14    # "id":Ljava/lang/String;
    .local v26, "id":Ljava/lang/String;
    move v14, v4

    move-object v4, v15

    .end local v15    # "v":Lorg/json/JSONObject;
    .local v4, "v":Lorg/json/JSONObject;
    move v15, v6

    move-object/from16 v16, v9

    move/from16 v17, v8

    invoke-direct/range {v10 .. v18}, Lcom/softworks/ytlite/TargetStore$Target;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ZILjava/lang/String;ZLjava/lang/String;)V

    .line 126
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v3, v19

    move-object/from16 v5, v21

    move-object/from16 v6, v24

    move-object/from16 v8, v25

    const/4 v4, 0x1

    goto/16 :goto_0

    .line 110
    .end local v4    # "v":Lorg/json/JSONObject;
    .end local v19    # "url":Ljava/lang/String;
    .end local v20    # "karr":Lorg/json/JSONArray;
    .end local v21    # "raw":Ljava/lang/String;
    .end local v22    # "urlId":Ljava/lang/String;
    .end local v23    # "kw":Ljava/util/ArrayList;
    .end local v24    # "obj":Lorg/json/JSONObject;
    .end local v25    # "keys":Ljava/util/Iterator;
    .end local v26    # "id":Ljava/lang/String;
    .restart local v5    # "raw":Ljava/lang/String;
    .restart local v6    # "obj":Lorg/json/JSONObject;
    .restart local v8    # "keys":Ljava/util/Iterator;
    .restart local v14    # "id":Ljava/lang/String;
    .restart local v15    # "v":Lorg/json/JSONObject;
    :cond_b
    move-object/from16 v19, v3

    move-object/from16 v21, v5

    move-object/from16 v24, v6

    move-object/from16 v25, v8

    move-object/from16 v26, v14

    move-object v4, v15

    .end local v3    # "url":Ljava/lang/String;
    .end local v5    # "raw":Ljava/lang/String;
    .end local v6    # "obj":Lorg/json/JSONObject;
    .end local v8    # "keys":Ljava/util/Iterator;
    .end local v14    # "id":Ljava/lang/String;
    .end local v15    # "v":Lorg/json/JSONObject;
    .restart local v4    # "v":Lorg/json/JSONObject;
    .restart local v19    # "url":Ljava/lang/String;
    .restart local v21    # "raw":Ljava/lang/String;
    .restart local v24    # "obj":Lorg/json/JSONObject;
    .restart local v25    # "keys":Ljava/util/Iterator;
    .restart local v26    # "id":Ljava/lang/String;
    const/4 v4, 0x1

    goto/16 :goto_0

    .line 139
    .end local v4    # "v":Lorg/json/JSONObject;
    .end local v9    # "node":Ljava/lang/String;
    .end local v19    # "url":Ljava/lang/String;
    .end local v21    # "raw":Ljava/lang/String;
    .end local v24    # "obj":Lorg/json/JSONObject;
    .end local v25    # "keys":Ljava/util/Iterator;
    .end local v26    # "id":Ljava/lang/String;
    .restart local v3    # "url":Ljava/lang/String;
    .restart local v5    # "raw":Ljava/lang/String;
    .restart local v6    # "obj":Lorg/json/JSONObject;
    .restart local v8    # "keys":Ljava/util/Iterator;
    :cond_c
    move-object/from16 v19, v3

    move-object/from16 v21, v5

    move-object/from16 v24, v6

    move-object/from16 v25, v8

    .end local v3    # "url":Ljava/lang/String;
    .end local v5    # "raw":Ljava/lang/String;
    .end local v6    # "obj":Lorg/json/JSONObject;
    .end local v8    # "keys":Ljava/util/Iterator;
    .restart local v19    # "url":Ljava/lang/String;
    .restart local v21    # "raw":Ljava/lang/String;
    .restart local v24    # "obj":Lorg/json/JSONObject;
    .restart local v25    # "keys":Ljava/util/Iterator;
    move-object v0, v7

    check-cast v0, Ljava/util/List;

    .local v0, "$this$sortBy$iv":Ljava/util/List;
    const/4 v3, 0x0

    .line 244
    .local v3, "$i$f$sortBy":I
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x1

    if-le v4, v5, :cond_d

    new-instance v4, Lcom/softworks/ytlite/TargetStore$runFetch$$inlined$sortBy$1;

    invoke-direct {v4}, Lcom/softworks/ytlite/TargetStore$runFetch$$inlined$sortBy$1;-><init>()V

    check-cast v4, Ljava/util/Comparator;

    invoke-static {v0, v4}, Lkotlin/collections/CollectionsKt;->sortWith(Ljava/util/List;Ljava/util/Comparator;)V

    .line 245
    :cond_d
    nop

    .line 140
    .end local v0    # "$this$sortBy$iv":Ljava/util/List;
    .end local v3    # "$i$f$sortBy":I
    move-object v0, v7

    check-cast v0, Ljava/util/List;

    invoke-direct {v1, v2, v0}, Lcom/softworks/ytlite/TargetStore;->cache(Landroid/content/Context;Ljava/util/List;)V

    .line 141
    sget-object v0, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "fetched "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, " targets from Firebase"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_5

    .line 142
    .end local v7    # "list":Ljava/util/ArrayList;
    .end local v19    # "url":Ljava/lang/String;
    .end local v21    # "raw":Ljava/lang/String;
    .end local v24    # "obj":Lorg/json/JSONObject;
    .end local v25    # "keys":Ljava/util/Iterator;
    :catchall_0
    move-exception v0

    .line 143
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v3, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "target fetch failed: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 145
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_5
    return-void

    :array_0
    .array-data 1
        0x37t
        0x1at
    .end array-data

    nop

    :array_1
    .array-data 1
        0x5et
        0x7et
        -0x23t
        -0x3at
        -0x74t
        -0x45t
        0x22t
        0x54t
    .end array-data

    :array_2
    .array-data 1
        -0x68t
        -0x29t
        -0x20t
        0x21t
        -0x68t
        -0x16t
        -0x19t
        -0x7et
        -0x70t
        -0x71t
        -0x46t
        0x5ct
        -0x3et
        -0x4ft
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x9t
        -0x59t
        -0x6ct
        0x72t
        -0x14t
        -0x68t
        -0x72t
        -0x14t
    .end array-data

    :array_4
    .array-data 1
        -0x46t
        0x35t
        -0x4ct
        -0x19t
        -0x57t
        -0x3et
        0x5ct
        0x19t
    .end array-data

    :array_5
    .array-data 1
        -0x2ft
        0x50t
        -0x33t
        -0x70t
        -0x3at
        -0x50t
        0x38t
        0x6at
    .end array-data

    :array_6
    .array-data 1
        -0x18t
        -0x53t
        0x6bt
        -0x35t
        0x52t
        0x2ct
        -0x5at
        -0x71t
        -0x20t
        -0xbt
        0x31t
        -0x4at
        0x8t
        0x77t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x79t
        -0x23t
        0x1ft
        -0x68t
        0x26t
        0x5et
        -0x31t
        -0x1ft
    .end array-data

    :array_8
    .array-data 1
        0x7ct
        -0x67t
        0x41t
    .end array-data

    :array_9
    .array-data 1
        0x9t
        -0x15t
        0x2dt
        -0x7ct
        -0x1ft
        0x2t
        -0x80t
        -0x69t
    .end array-data

    :array_a
    .array-data 1
        -0x16t
        0xft
        -0x4ft
        0x5ft
        -0x33t
        0x4t
        -0x6bt
        0x64t
        -0x1et
        0x57t
        -0x15t
        0x22t
        -0x69t
        0x5ft
    .end array-data

    nop

    :array_b
    .array-data 1
        -0x7bt
        0x7ft
        -0x3bt
        0xct
        -0x47t
        0x76t
        -0x4t
        0xat
    .end array-data

    :array_c
    .array-data 1
        -0x32t
        -0xat
        0x11t
        0x24t
        -0x2ft
        -0x7dt
        0x69t
    .end array-data

    :array_d
    .array-data 1
        -0x55t
        -0x68t
        0x70t
        0x46t
        -0x43t
        -0x1at
        0xdt
        0x60t
    .end array-data

    :array_e
    .array-data 1
        0xct
        -0xet
        0x32t
        -0x5et
        -0x24t
    .end array-data

    nop

    :array_f
    .array-data 1
        0x63t
        -0x80t
        0x56t
        -0x39t
        -0x52t
        0x2dt
        -0x5dt
        0x6ct
    .end array-data

    :array_10
    .array-data 1
        -0x19t
        -0x69t
        -0x55t
        -0x2bt
        -0x9t
    .end array-data

    nop

    :array_11
    .array-data 1
        -0x6ct
        -0x8t
        -0x22t
        -0x45t
        -0x6dt
        0x29t
        -0x20t
        0x70t
    .end array-data

    :array_12
    .array-data 1
        0x2t
        -0x36t
        0x4at
        0x31t
        0x31t
    .end array-data

    nop

    :array_13
    .array-data 1
        0x76t
        -0x5dt
        0x3et
        0x5dt
        0x54t
        -0x7et
        0x7at
        -0x2t
    .end array-data

    :array_14
    .array-data 1
        -0x6ct
        0x9t
        -0x12t
        0x2ct
        0x78t
        -0x34t
        -0x6ft
        0x4ct
        -0x64t
        0x51t
        -0x4ct
        0x51t
        0x22t
        -0x69t
    .end array-data

    nop

    :array_15
    .array-data 1
        -0x5t
        0x79t
        -0x66t
        0x7ft
        0xct
        -0x42t
        -0x8t
        0x22t
    .end array-data
.end method


# virtual methods
.method public final enabledTargets(Landroid/content/Context;)Ljava/util/List;
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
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

    .line 62
    nop

    .line 63
    :try_start_0
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/TargetStore;->cached(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$filter$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 240
    .local v1, "$i$f$filter":I
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v2, Ljava/util/Collection;

    .local v2, "destination$iv$iv":Ljava/util/Collection;
    move-object v3, v0

    .local v3, "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    const/4 v4, 0x0

    .line 241
    .local v4, "$i$f$filterTo":I
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .local v6, "element$iv$iv":Ljava/lang/Object;
    move-object v7, v6

    check-cast v7, Lcom/softworks/ytlite/TargetStore$Target;

    .local v7, "it":Lcom/softworks/ytlite/TargetStore$Target;
    const/4 v8, 0x0

    .line 63
    .local v8, "$i$a$-filter-TargetStore$enabledTargets$1":I
    invoke-virtual {v7}, Lcom/softworks/ytlite/TargetStore$Target;->getEnabled()Z

    move-result v9

    .line 241
    .end local v7    # "it":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v8    # "$i$a$-filter-TargetStore$enabledTargets$1":I
    if-eqz v9, :cond_0

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 242
    .end local v6    # "element$iv$iv":Ljava/lang/Object;
    :cond_1
    nop

    .end local v2    # "destination$iv$iv":Ljava/util/Collection;
    .end local v3    # "$this$filterTo$iv$iv":Ljava/lang/Iterable;
    .end local v4    # "$i$f$filterTo":I
    check-cast v2, Ljava/util/List;

    .line 240
    nop

    .end local v0    # "$this$filter$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$filter":I
    check-cast v2, Ljava/lang/Iterable;

    .line 63
    move-object v0, v2

    .local v0, "$this$sortedBy$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 243
    .local v1, "$i$f$sortedBy":I
    new-instance v2, Lcom/softworks/ytlite/TargetStore$enabledTargets$$inlined$sortedBy$1;

    invoke-direct {v2}, Lcom/softworks/ytlite/TargetStore$enabledTargets$$inlined$sortedBy$1;-><init>()V

    check-cast v2, Ljava/util/Comparator;

    invoke-static {v0, v2}, Lkotlin/collections/CollectionsKt;->sortedWith(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "$this$sortedBy$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$sortedBy":I
    goto :goto_1

    .line 64
    :catchall_0
    move-exception v0

    .line 65
    .local v0, "_":Ljava/lang/Throwable;
    invoke-static {}, Lkotlin/collections/CollectionsKt;->emptyList()Ljava/util/List;

    move-result-object v2

    .line 62
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_1
    return-object v2

    nop

    :array_0
    .array-data 1
        -0x6dt
        -0x9t
        0x25t
        -0x34t
        0xct
        0x6t
        0x26t
    .end array-data

    :array_1
    .array-data 1
        -0x10t
        -0x68t
        0x4bt
        -0x48t
        0x69t
        0x7et
        0x52t
        0x22t
    .end array-data
.end method

.method public final fetch(Landroid/content/Context;)V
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

    .line 81
    nop

    .line 82
    const/4 v0, 0x1

    :try_start_0
    sget-object v2, Lcom/softworks/ytlite/TargetStore;->PREFS:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 83
    .local v2, "sp":Landroid/content/SharedPreferences;
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sget-object v6, Lcom/softworks/ytlite/TargetStore;->KEY_CACHE_TS:Ljava/lang/String;

    const-wide/16 v7, 0x0

    invoke-interface {v2, v6, v7, v8}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sub-long/2addr v4, v6

    const-wide/32 v6, 0xdbba0

    cmp-long v4, v4, v6

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    goto :goto_0

    .line 84
    .end local v2    # "sp":Landroid/content/SharedPreferences;
    :catchall_0
    move-exception v2

    .line 81
    :goto_0
    nop

    .line 85
    .local v0, "stale":Z
    sget-object v2, Lcom/softworks/ytlite/TargetStore;->io:Ljava/util/concurrent/ExecutorService;

    new-instance v3, Lcom/softworks/ytlite/TargetStore$$ExternalSyntheticLambda1;

    invoke-direct {v3, p1}, Lcom/softworks/ytlite/TargetStore$$ExternalSyntheticLambda1;-><init>(Landroid/content/Context;)V

    invoke-interface {v2, v3}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v2

    .line 86
    .local v2, "job":Ljava/util/concurrent/Future;
    if-eqz v0, :cond_1

    .line 87
    nop

    .line 88
    :try_start_1
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x7d0

    invoke-interface {v2, v4, v5, v3}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    .line 89
    :catchall_1
    move-exception v3

    .line 90
    .local v3, "t":Ljava/lang/Throwable;
    sget-object v4, Lcom/softworks/ytlite/TargetStore;->TAG:Ljava/lang/String;

    const/16 v5, 0x3b

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v5, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 93
    .end local v3    # "t":Ljava/lang/Throwable;
    :cond_1
    :goto_1
    return-void

    nop

    :array_0
    .array-data 1
        0x52t
        -0x58t
        0x35t
        0x12t
        -0xdt
        0x13t
        -0x60t
    .end array-data

    :array_1
    .array-data 1
        0x31t
        -0x39t
        0x5bt
        0x66t
        -0x6at
        0x6bt
        -0x2ct
        0x17t
    .end array-data

    :array_2
    .array-data 1
        0x33t
        0x37t
        0x58t
        -0x79t
        -0x7et
        0x42t
        -0x74t
        0x18t
        0x3at
        0x25t
        0xct
        0x6t
        0x6at
        -0xft
        -0x21t
        0x17t
        0x3at
        0x3ct
        0x58t
        -0x73t
        -0x7ct
        0x17t
        -0x6at
        0x1at
        0x32t
        0x72t
        0x5bt
        -0x73t
        -0x62t
        0xat
        -0x21t
        0x17t
        0x34t
        0x31t
        0x44t
        -0x7ft
        -0x36t
        0x4at
        -0x6ft
        0x11t
        0x2dt
        0x26t
        0xct
        -0x79t
        -0x6dt
        0x1t
        -0x6dt
        0x11t
        0x75t
        0x20t
        0x49t
        -0x7et
        -0x68t
        0x7t
        -0x74t
        0x1ct
        0x30t
        0x21t
        0x5t
    .end array-data

    :array_3
    .array-data 1
        0x55t
        0x52t
        0x2ct
        -0x1ct
        -0x16t
        0x62t
        -0x1t
        0x74t
    .end array-data
.end method

.method public final freshTargets(Landroid/content/Context;)Ljava/util/List;
    .locals 2
    .param p1, "context"    # Landroid/content/Context;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/softworks/ytlite/TargetStore$Target;",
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

    .line 71
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/TargetStore;->fetch(Landroid/content/Context;)V

    .line 72
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/TargetStore;->enabledTargets(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :array_0
    .array-data 1
        -0x20t
        0x1bt
        0xat
        0x33t
        0x3t
        0x33t
        0x32t
    .end array-data

    :array_1
    .array-data 1
        -0x7dt
        0x74t
        0x64t
        0x47t
        0x66t
        0x4bt
        0x46t
        -0x53t
    .end array-data
.end method

.method public final isEnabled(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 8
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "id"    # Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x2

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 210
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/TargetStore;->enabledTargets(Landroid/content/Context;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    .local v0, "$this$any$iv":Ljava/lang/Iterable;
    const/4 v1, 0x0

    .line 246
    .local v1, "$i$f$any":I
    instance-of v2, v0, Ljava/util/Collection;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 247
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .local v4, "element$iv":Ljava/lang/Object;
    move-object v5, v4

    check-cast v5, Lcom/softworks/ytlite/TargetStore$Target;

    .local v5, "it":Lcom/softworks/ytlite/TargetStore$Target;
    const/4 v6, 0x0

    .line 210
    .local v6, "$i$a$-any-TargetStore$isEnabled$1":I
    invoke-virtual {v5}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, p2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    .line 247
    .end local v5    # "it":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v6    # "$i$a$-any-TargetStore$isEnabled$1":I
    if-eqz v5, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    .line 248
    .end local v4    # "element$iv":Ljava/lang/Object;
    :cond_2
    nop

    .line 210
    .end local v0    # "$this$any$iv":Ljava/lang/Iterable;
    .end local v1    # "$i$f$any":I
    :goto_0
    return v3

    :array_0
    .array-data 1
        -0x42t
        -0x33t
        0x5at
        0x44t
        0xct
        -0x1ct
        0x5at
    .end array-data

    :array_1
    .array-data 1
        -0x23t
        -0x5et
        0x34t
        0x30t
        0x69t
        -0x64t
        0x2et
        0x4dt
    .end array-data

    :array_2
    .array-data 1
        0x73t
        0x6ct
    .end array-data

    nop

    :array_3
    .array-data 1
        0x1at
        0x8t
        -0x63t
        0x5bt
        0x2at
        0x6et
        0x1et
        0x15t
    .end array-data
.end method
