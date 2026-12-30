.class public final Lcom/softworks/ytlite/e;
.super Landroid/app/Service;
.source "e.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/e$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\ne.kt\nKotlin\n*S Kotlin\n*F\n+ 1 e.kt\ncom/softworks/ytlite/e\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,627:1\n2624#2,3:628\n1747#2,3:631\n1747#2,3:634\n1747#2,3:637\n1#3:640\n*S KotlinDebug\n*F\n+ 1 e.kt\ncom/softworks/ytlite/e\n*L\n390#1:628,3\n453#1:631,3\n458#1:634,3\n462#1:637,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\t\u0018\u0000 /2\u00020\u0001:\u0001/B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0008\u0010\u0013\u001a\u00020\u0014H\u0002J\u0008\u0010\u0015\u001a\u00020\nH\u0002J\u0008\u0010\u0016\u001a\u00020\u0017H\u0002J\u0008\u0010\u0018\u001a\u00020\u0014H\u0002J\u0008\u0010\u0019\u001a\u00020\u0014H\u0002J\u0008\u0010\u001a\u001a\u00020\nH\u0002J\u0014\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\u0008\u0010\u001f\u001a\u00020\u0014H\u0016J\u0008\u0010 \u001a\u00020\u0014H\u0016J\"\u0010!\u001a\u00020\u00042\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\u0004H\u0016J\u0012\u0010$\u001a\u00020\u00142\u0008\u0010%\u001a\u0004\u0018\u00010\u001eH\u0016J\u0010\u0010&\u001a\n (*\u0004\u0018\u00010\'0\'H\u0002J\u0008\u0010)\u001a\u00020\u0014H\u0002J\u0010\u0010*\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0008\u0010,\u001a\u00020\nH\u0002J\u0010\u0010-\u001a\u00020\u00142\u0006\u0010+\u001a\u00020\u0006H\u0002J\u0008\u0010.\u001a\u00020\u0014H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0008X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n8B@BX\u0082\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u0008\u0018\u00010\u0011R\u00020\u0012X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u00060"
    }
    d2 = {
        "Lcom/softworks/ytlite/e;",
        "Landroid/app/Service;",
        "()V",
        "cycleCount",
        "",
        "engine",
        "Lcom/softworks/ytlite/VideoEngine;",
        "mainHandler",
        "Landroid/os/Handler;",
        "value",
        "",
        "playedThisOpen",
        "getPlayedThisOpen",
        "()Z",
        "setPlayedThisOpen",
        "(Z)V",
        "wakeLock",
        "Landroid/os/PowerManager$WakeLock;",
        "Landroid/os/PowerManager;",
        "acquireWakeLock",
        "",
        "allTargetsDoneForDay",
        "buildNotification",
        "Landroid/app/Notification;",
        "createEngine",
        "createNotificationChannel",
        "isDeviceAllowed",
        "onBind",
        "Landroid/os/IBinder;",
        "intent",
        "Landroid/content/Intent;",
        "onCreate",
        "onDestroy",
        "onStartCommand",
        "flags",
        "startId",
        "onTaskRemoved",
        "rootIntent",
        "prefs",
        "Landroid/content/SharedPreferences;",
        "kotlin.jvm.PlatformType",
        "releaseWakeLock",
        "scheduleNextCycle",
        "eng",
        "shouldRunAmbient",
        "startAmbientThen",
        "startForegroundWithNotification",
        "Companion",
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
.field public static final ACTION_ALARM_NUDGE:Ljava/lang/String;

.field public static final ACTION_START_PLAYBACK:Ljava/lang/String;

.field private static final CHANNEL_ID:Ljava/lang/String;

.field public static final Companion:Lcom/softworks/ytlite/e$Companion;

.field private static final KEY_PLAYED_THIS_OPEN:Ljava/lang/String;

.field private static final NOOP_ACTION:Ljava/lang/String;

.field private static final NOTIF_ID:I = 0x2329

.field private static final TAG:Ljava/lang/String;

.field private static volatile isRunning:Z


# instance fields
.field private cycleCount:I

.field private engine:Lcom/softworks/ytlite/VideoEngine;

.field private final mainHandler:Landroid/os/Handler;

.field private wakeLock:Landroid/os/PowerManager$WakeLock;


# direct methods
.method public static synthetic $r8$lambda$0SuxDuxQkxzjeWPTq8rJSRwWcqk(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/e;->scheduleNextCycle$lambda$4(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->CHANNEL_ID:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->NOOP_ACTION:Ljava/lang/String;

    const/16 v0, 0x10

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v2, v1, [B

    fill-array-data v2, :array_7

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->KEY_PLAYED_THIS_OPEN:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_8

    new-array v2, v1, [B

    fill-array-data v2, :array_9

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->ACTION_ALARM_NUDGE:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/e;->ACTION_START_PLAYBACK:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/e$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/e$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/e;->Companion:Lcom/softworks/ytlite/e$Companion;

    return-void

    :array_0
    .array-data 1
        -0x19t
        -0x51t
        0x65t
        0x59t
        0x6ft
        0x3et
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x42t
        -0x25t
        0x29t
        0x30t
        0x1bt
        0x5bt
        -0x73t
        0x5at
    .end array-data

    :array_2
    .array-data 1
        -0x3dt
        0x2t
        0x45t
        0x3t
        0xdt
        0x45t
        0x69t
        -0x52t
        -0x22t
        0x15t
        0x4et
        0xct
    .end array-data

    :array_3
    .array-data 1
        -0x50t
        0x7bt
        0x2bt
        0x60t
        0x52t
        0x26t
        0x1t
        -0x31t
    .end array-data

    :array_4
    .array-data 1
        -0x3ct
        -0x1bt
        0x4ft
        0x70t
        -0x3ct
        -0x24t
        -0x3et
        -0x55t
    .end array-data

    :array_5
    .array-data 1
        -0x44t
        -0x24t
        0x61t
        0x1t
        -0x10t
        -0xet
        -0x5dt
        -0x67t
    .end array-data

    :array_6
    .array-data 1
        -0x42t
        0x68t
        0x70t
        -0x40t
        -0x73t
        -0x69t
        0x79t
        -0x6et
        -0x5at
        0x6dt
        0x62t
        -0x1at
        -0x79t
        -0x7dt
        0x43t
        -0x78t
    .end array-data

    :array_7
    .array-data 1
        -0x32t
        0x4t
        0x11t
        -0x47t
        -0x18t
        -0xdt
        0x26t
        -0x1at
    .end array-data

    :array_8
    .array-data 1
        -0xdt
        0x1t
        -0x3dt
        -0x5ct
        -0x4et
        0x2ft
        -0x27t
        0xct
    .end array-data

    :array_9
    .array-data 1
        -0x75t
        0x38t
        -0x13t
        -0x2bt
        -0x7at
        0x1t
        -0x48t
        0x3ft
    .end array-data

    :array_a
    .array-data 1
        0x51t
        -0x32t
        -0x14t
        0xbt
        0x7et
        -0x52t
        -0x22t
        -0x4at
    .end array-data

    :array_b
    .array-data 1
        0x29t
        -0x9t
        -0x3et
        0x7at
        0x4at
        -0x80t
        -0x41t
        -0x7et
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 30
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 73
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/softworks/ytlite/e;->mainHandler:Landroid/os/Handler;

    .line 30
    return-void
.end method

.method public static final synthetic access$getCycleCount$p(Lcom/softworks/ytlite/e;)I
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/e;

    .line 30
    iget v0, p0, Lcom/softworks/ytlite/e;->cycleCount:I

    return v0
.end method

.method public static final synthetic access$getPlayedThisOpen(Lcom/softworks/ytlite/e;)Z
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/e;

    .line 30
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->getPlayedThisOpen()Z

    move-result v0

    return v0
.end method

.method public static final synthetic access$isRunning$cp()Z
    .locals 1

    .line 30
    sget-boolean v0, Lcom/softworks/ytlite/e;->isRunning:Z

    return v0
.end method

.method public static final synthetic access$scheduleNextCycle(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/e;
    .param p1, "eng"    # Lcom/softworks/ytlite/VideoEngine;

    .line 30
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/e;->scheduleNextCycle(Lcom/softworks/ytlite/VideoEngine;)V

    return-void
.end method

.method public static final synthetic access$setCycleCount$p(Lcom/softworks/ytlite/e;I)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/e;
    .param p1, "<set-?>"    # I

    .line 30
    iput p1, p0, Lcom/softworks/ytlite/e;->cycleCount:I

    return-void
.end method

.method public static final synthetic access$setPlayedThisOpen(Lcom/softworks/ytlite/e;Z)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/e;
    .param p1, "value"    # Z

    .line 30
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/e;->setPlayedThisOpen(Z)V

    return-void
.end method

.method private final acquireWakeLock()V
    .locals 6

    .line 531
    nop

    .line 532
    const/4 v0, 0x5

    :try_start_0
    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/softworks/ytlite/e;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/16 v2, 0x3c

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/os/PowerManager;

    .line 533
    .local v0, "pm":Landroid/os/PowerManager;
    nop

    .line 534
    nop

    .line 535
    const/16 v2, 0x10

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    .line 533
    const/4 v2, 0x1

    invoke-virtual {v0, v2, v1}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v1

    .line 536
    move-object v2, v1

    .local v2, "$this$acquireWakeLock_u24lambda_u248":Landroid/os/PowerManager$WakeLock;
    const/4 v3, 0x0

    .line 537
    .local v3, "$i$a$-apply-e$acquireWakeLock$1":I
    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Landroid/os/PowerManager$WakeLock;->setReferenceCounted(Z)V

    .line 538
    const-wide/32 v4, 0x927c0

    invoke-virtual {v2, v4, v5}, Landroid/os/PowerManager$WakeLock;->acquire(J)V

    .line 539
    nop

    .line 536
    .end local v2    # "$this$acquireWakeLock_u24lambda_u248":Landroid/os/PowerManager$WakeLock;
    .end local v3    # "$i$a$-apply-e$acquireWakeLock$1":I
    nop

    .line 533
    iput-object v1, p0, Lcom/softworks/ytlite/e;->wakeLock:Landroid/os/PowerManager$WakeLock;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .end local v0    # "pm":Landroid/os/PowerManager;
    goto :goto_0

    .line 540
    :catchall_0
    move-exception v0

    .line 541
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "wake lock fail: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 543
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0xat
        -0x17t
        -0x6ft
        0x70t
        0x76t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x7at
        -0x7at
        -0x1at
        0x15t
        0x4t
        0x41t
        0x61t
        -0x6bt
    .end array-data

    :array_2
    .array-data 1
        0x43t
        -0x34t
        -0x6ft
        0x68t
        0x2et
        -0x44t
        0x65t
        -0x34t
        0x43t
        -0x2at
        -0x77t
        0x24t
        0x6ct
        -0x46t
        0x24t
        -0x3ft
        0x4ct
        -0x36t
        -0x77t
        0x24t
        0x7at
        -0x50t
        0x24t
        -0x34t
        0x42t
        -0x29t
        -0x30t
        0x6at
        0x7bt
        -0x4dt
        0x68t
        -0x7et
        0x59t
        -0x40t
        -0x73t
        0x61t
        0x2et
        -0x42t
        0x6at
        -0x3at
        0x5ft
        -0x2at
        -0x6ct
        0x60t
        0x20t
        -0x50t
        0x77t
        -0x74t
        0x7dt
        -0x2at
        -0x76t
        0x61t
        0x7ct
        -0x6et
        0x65t
        -0x34t
        0x4ct
        -0x22t
        -0x68t
        0x76t
    .end array-data

    :array_3
    .array-data 1
        0x2dt
        -0x47t
        -0x3t
        0x4t
        0xet
        -0x21t
        0x4t
        -0x5et
    .end array-data

    :array_4
    .array-data 1
        -0x27t
        -0x22t
        -0x72t
        0x6et
        -0x58t
        -0x33t
        -0x38t
        -0x51t
        -0x2dt
        -0x2dt
        -0x54t
        0x64t
        -0x75t
        -0x37t
        -0x67t
        -0x10t
    .end array-data

    :array_5
    .array-data 1
        -0x80t
        -0x56t
        -0x3et
        0x7t
        -0x24t
        -0x58t
        -0xet
        -0x6bt
    .end array-data
.end method

.method private final allTargetsDoneForDay()Z
    .locals 12

    .line 383
    nop

    .line 384
    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/TargetStore;->INSTANCE:Lcom/softworks/ytlite/TargetStore;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/TargetStore;->enabledTargets(Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    .line 385
    .local v1, "list":Ljava/util/List;
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 388
    return v0

    .line 390
    :cond_0
    move-object v2, v1

    check-cast v2, Ljava/lang/Iterable;

    .local v2, "$this$none$iv":Ljava/lang/Iterable;
    const/4 v3, 0x0

    .line 628
    .local v3, "$i$f$none":I
    instance-of v4, v2, Ljava/util/Collection;

    const/4 v5, 0x1

    if-eqz v4, :cond_1

    move-object v4, v2

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    move v0, v5

    goto :goto_0

    .line 629
    :cond_1
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    .local v6, "element$iv":Ljava/lang/Object;
    move-object v7, v6

    check-cast v7, Lcom/softworks/ytlite/TargetStore$Target;

    .local v7, "it":Lcom/softworks/ytlite/TargetStore$Target;
    const/4 v8, 0x0

    .line 390
    .local v8, "$i$a$-none-e$allTargetsDoneForDay$1":I
    sget-object v9, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    move-object v10, p0

    check-cast v10, Landroid/content/Context;

    invoke-virtual {v7}, Lcom/softworks/ytlite/TargetStore$Target;->getId()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v10, v11}, Lcom/softworks/ytlite/Heartbeat;->isVidFresh(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 629
    .end local v7    # "it":Lcom/softworks/ytlite/TargetStore$Target;
    .end local v8    # "$i$a$-none-e$allTargetsDoneForDay$1":I
    if-eqz v9, :cond_2

    goto :goto_0

    .line 630
    .end local v6    # "element$iv":Ljava/lang/Object;
    :cond_3
    move v0, v5

    .end local v1    # "list":Ljava/util/List;
    .end local v2    # "$this$none$iv":Ljava/lang/Iterable;
    .end local v3    # "$i$f$none":I
    :goto_0
    goto :goto_1

    .line 391
    :catchall_0
    move-exception v1

    .line 392
    .local v1, "_":Ljava/lang/Throwable;
    nop

    .line 383
    .end local v1    # "_":Ljava/lang/Throwable;
    :goto_1
    return v0
.end method

.method private final buildNotification()Landroid/app/Notification;
    .locals 5

    .line 577
    move-object v0, p0

    check-cast v0, Landroid/content/Context;

    .line 578
    new-instance v1, Landroid/content/Intent;

    sget-object v2, Lcom/softworks/ytlite/e;->NOOP_ACTION:Ljava/lang/String;

    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 579
    nop

    .line 576
    const/4 v2, 0x0

    const/high16 v3, 0xc000000

    invoke-static {v0, v2, v1, v3}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    .line 581
    .local v0, "noopPi":Landroid/app/PendingIntent;
    new-instance v1, Landroid/app/Notification$Builder;

    move-object v2, p0

    check-cast v2, Landroid/content/Context;

    sget-object v3, Lcom/softworks/ytlite/e;->CHANNEL_ID:Ljava/lang/String;

    invoke-direct {v1, v2, v3}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 582
    const/16 v2, 0x1a

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 583
    const v2, 0x108005f

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 584
    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 585
    const/4 v2, -0x1

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 586
    const/4 v2, 0x7

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v4, v3, [B

    fill-array-data v4, :array_3

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 587
    invoke-virtual {v1, v0}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v1

    .line 588
    invoke-virtual {v1}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v1

    const/16 v2, 0xa

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v3, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 581
    return-object v1

    :array_0
    .array-data 1
        0x43t
        -0xbt
        0x17t
        0x3t
        0x7dt
        -0x9t
        0x40t
        -0x3t
        0x64t
        -0x8t
        0x1ft
        0x1et
        0x7dt
        -0x12t
        0x52t
        -0x57t
        0x70t
        -0x1t
        0x8t
        0x7t
        0x34t
        -0x17t
        0x46t
        0x6bt
        -0x79t
        0x36t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x7t
        -0x70t
        0x7at
        0x6ct
        0x5dt
        -0x79t
        0x21t
        -0x77t
    .end array-data

    :array_2
    .array-data 1
        -0x1ct
        0x64t
        0x47t
        0x59t
        -0x25t
        0x43t
        -0x41t
    .end array-data

    :array_3
    .array-data 1
        -0x69t
        0x1t
        0x35t
        0x2ft
        -0x4et
        0x20t
        -0x26t
        0x1dt
    .end array-data

    :array_4
    .array-data 1
        0x4dt
        -0x63t
        -0x78t
        0x17t
        -0xbt
        -0x2ct
        -0x26t
        0x3t
        0x1t
        -0x3ft
    .end array-data

    nop

    :array_5
    .array-data 1
        0x2ft
        -0x18t
        -0x1ft
        0x7bt
        -0x6ft
        -0x4t
        -0xct
        0x2dt
    .end array-data
.end method

.method private final createEngine()V
    .locals 4

    .line 285
    new-instance v0, Lcom/softworks/ytlite/VideoEngine;

    invoke-virtual {p0}, Lcom/softworks/ytlite/e;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const/16 v2, 0x1a

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/VideoEngine;-><init>(Landroid/content/Context;)V

    move-object v1, v0

    .local v1, "eng":Lcom/softworks/ytlite/VideoEngine;
    const/4 v2, 0x0

    .line 286
    .local v2, "$i$a$-also-e$createEngine$1":I
    new-instance v3, Lcom/softworks/ytlite/e$createEngine$1$1;

    invoke-direct {v3, p0, v1}, Lcom/softworks/ytlite/e$createEngine$1$1;-><init>(Lcom/softworks/ytlite/e;Lcom/softworks/ytlite/VideoEngine;)V

    check-cast v3, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v3}, Lcom/softworks/ytlite/VideoEngine;->setOnCycleComplete(Lkotlin/jvm/functions/Function1;)V

    .line 374
    nop

    .line 285
    .end local v1    # "eng":Lcom/softworks/ytlite/VideoEngine;
    .end local v2    # "$i$a$-also-e$createEngine$1":I
    iput-object v0, p0, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    .line 375
    return-void

    :array_0
    .array-data 1
        -0x54t
        0xft
        0x5bt
        -0x5bt
        -0x25t
        0x38t
        0x6ft
        0x14t
        -0x58t
        0xbt
        0x5bt
        -0x73t
        -0x3ct
        0x26t
        0x40t
        0x12t
        -0x5bt
        0x1et
        0x4at
        -0x64t
        -0x21t
        0x60t
        0x2dt
        0x53t
        -0x1bt
        0x43t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x35t
        0x6at
        0x2ft
        -0x1ct
        -0x55t
        0x48t
        0x3t
        0x7dt
    .end array-data
.end method

.method private final createNotificationChannel()V
    .locals 5

    .line 555
    nop

    .line 560
    new-instance v0, Landroid/app/NotificationChannel;

    .line 561
    sget-object v1, Lcom/softworks/ytlite/e;->CHANNEL_ID:Ljava/lang/String;

    .line 562
    const/4 v2, 0x4

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    check-cast v2, Ljava/lang/CharSequence;

    .line 563
    nop

    .line 560
    const/4 v4, 0x3

    invoke-direct {v0, v1, v2, v4}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 564
    move-object v1, v0

    .local v1, "$this$createNotificationChannel_u24lambda_u2410":Landroid/app/NotificationChannel;
    const/4 v2, 0x0

    .line 565
    .local v2, "$i$a$-apply-e$createNotificationChannel$channel$1":I
    const/16 v4, 0xf

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v4, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    .line 566
    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 567
    const/4 v3, 0x0

    invoke-virtual {v1, v3, v3}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 568
    nop

    .line 564
    .end local v1    # "$this$createNotificationChannel_u24lambda_u2410":Landroid/app/NotificationChannel;
    .end local v2    # "$i$a$-apply-e$createNotificationChannel$channel$1":I
    nop

    .line 560
    nop

    .line 569
    .local v0, "channel":Landroid/app/NotificationChannel;
    const-class v1, Landroid/app/NotificationManager;

    invoke-virtual {p0, v1}, Lcom/softworks/ytlite/e;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    invoke-virtual {v1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 571
    .end local v0    # "channel":Landroid/app/NotificationChannel;
    return-void

    nop

    :array_0
    .array-data 1
        0x12t
        0x16t
        0x16t
        0x25t
    .end array-data

    :array_1
    .array-data 1
        0x41t
        0x6ft
        0x78t
        0x46t
        -0x35t
        -0x25t
        -0x7ct
        0x19t
    .end array-data

    :array_2
    .array-data 1
        -0x4at
        -0x53t
        0x79t
        -0x25t
        0x59t
        -0x67t
        -0x65t
        0x66t
        -0x66t
        -0x58t
        0x3at
        -0x3dt
        0x47t
        -0x7bt
        -0x69t
    .end array-data

    :array_3
    .array-data 1
        -0xct
        -0x34t
        0x1at
        -0x50t
        0x3et
        -0x15t
        -0xct
        0x13t
    .end array-data
.end method

.method private final getPlayedThisOpen()Z
    .locals 3

    .line 70
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/e;->KEY_PLAYED_THIS_OPEN:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method

.method private final isDeviceAllowed()Z
    .locals 1

    .line 450
    const/4 v0, 0x1

    return v0
.end method

.method private final prefs()Landroid/content/SharedPreferences;
    .locals 2

    .line 76
    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/softworks/ytlite/e;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0

    :array_0
    .array-data 1
        0x1bt
        0x0t
        0x2et
        -0x70t
        0x36t
        0x12t
        -0xct
        -0x7ft
        0x10t
        0x11t
        0x24t
        -0x76t
    .end array-data

    :array_1
    .array-data 1
        0x62t
        0x74t
        0x42t
        -0x7t
        0x42t
        0x77t
        -0x55t
        -0xft
    .end array-data
.end method

.method private final releaseWakeLock()V
    .locals 3

    .line 546
    :try_start_0
    iget-object v0, p0, Lcom/softworks/ytlite/e;->wakeLock:Landroid/os/PowerManager$WakeLock;

    if-eqz v0, :cond_0

    .line 640
    .local v0, "it":Landroid/os/PowerManager$WakeLock;
    const/4 v1, 0x0

    .line 546
    .local v1, "$i$a$-let-e$releaseWakeLock$1":I
    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .end local v0    # "it":Landroid/os/PowerManager$WakeLock;
    .end local v1    # "$i$a$-let-e$releaseWakeLock$1":I
    :catch_0
    move-exception v0

    .line 547
    :cond_0
    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/softworks/ytlite/e;->wakeLock:Landroid/os/PowerManager$WakeLock;

    .line 548
    return-void
.end method

.method private final scheduleNextCycle(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 5
    .param p1, "eng"    # Lcom/softworks/ytlite/VideoEngine;

    .line 401
    nop

    .line 402
    invoke-static {}, Ljava/util/concurrent/ThreadLocalRandom;->current()Ljava/util/concurrent/ThreadLocalRandom;

    move-result-object v0

    .line 403
    const-wide/16 v1, 0x1771

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/ThreadLocalRandom;->nextLong(J)J

    move-result-wide v0

    .line 401
    const-wide/16 v2, 0x1388

    add-long/2addr v0, v2

    .line 404
    .local v0, "delay":J
    sget-object v2, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "scheduling next cycle in "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "ms"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 405
    iget-object v2, p0, Lcom/softworks/ytlite/e;->mainHandler:Landroid/os/Handler;

    new-instance v3, Lcom/softworks/ytlite/e$$ExternalSyntheticLambda0;

    invoke-direct {v3, p1}, Lcom/softworks/ytlite/e$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    .line 407
    nop

    .line 405
    invoke-virtual {v2, v3, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 408
    return-void
.end method

.method private static final scheduleNextCycle$lambda$4(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 2
    .param p0, "$eng"    # Lcom/softworks/ytlite/VideoEngine;

    const/4 v0, 0x4

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 406
    invoke-virtual {p0}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/softworks/ytlite/VideoEngine;->start()V

    .line 407
    :cond_0
    return-void

    :array_0
    .array-data 1
        -0x5t
        -0x28t
        0x67t
        -0x78t
    .end array-data

    :array_1
    .array-data 1
        -0x21t
        -0x43t
        0x9t
        -0x11t
        0x54t
        -0x75t
        -0x50t
        0x1t
    .end array-data
.end method

.method private final setPlayedThisOpen(Z)V
    .locals 2
    .param p1, "value"    # Z

    .line 71
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->prefs()Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    sget-object v1, Lcom/softworks/ytlite/e;->KEY_PLAYED_THIS_OPEN:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-void
.end method

.method private final shouldRunAmbient()Z
    .locals 13

    .line 495
    nop

    .line 496
    const/16 v0, 0xc

    const/4 v1, 0x0

    :try_start_0
    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, v1}, Lcom/softworks/ytlite/e;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 497
    .local v0, "sp":Landroid/content/SharedPreferences;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v3

    .line 504
    .local v3, "ed":Landroid/content/SharedPreferences$Editor;
    new-instance v4, Ljava/text/SimpleDateFormat;

    new-array v5, v2, [B

    fill-array-data v5, :array_2

    new-array v6, v2, [B

    fill-array-data v6, :array_3

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v4, v5, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v5, Ljava/util/Date;

    invoke-direct {v5}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4, v5}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    .line 505
    .local v4, "day":Ljava/lang/String;
    const/16 v5, 0x13

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v6, v2, [B

    fill-array-data v6, :array_5

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    .line 506
    .local v5, "cadKey":Ljava/lang/String;
    const/16 v6, 0xf

    new-array v7, v6, [B

    fill-array-data v7, :array_6

    new-array v8, v2, [B

    fill-array-data v8, :array_7

    invoke-static {v7, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    .line 507
    .local v7, "cntKey":Ljava/lang/String;
    const/4 v8, 0x0

    invoke-interface {v0, v5, v8}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v4}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    const/4 v9, 0x4

    const/4 v10, 0x2

    if-nez v8, :cond_0

    .line 508
    nop

    .line 509
    new-instance v8, Ljava/util/Random;

    invoke-direct {v8}, Ljava/util/Random;-><init>()V

    invoke-virtual {v8}, Ljava/util/Random;->nextInt()I

    move-result v8

    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    move-result v8

    .line 510
    nop

    .line 509
    rem-int/2addr v8, v9

    .line 508
    add-int/2addr v8, v10

    .line 511
    .local v8, "c":I
    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v10

    new-array v6, v6, [B

    fill-array-data v6, :array_8

    new-array v11, v2, [B

    fill-array-data v11, :array_9

    invoke-static {v6, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v10, v6, v8}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 512
    nop

    .end local v8    # "c":I
    goto :goto_0

    .line 514
    :cond_0
    new-array v6, v6, [B

    fill-array-data v6, :array_a

    new-array v8, v2, [B

    fill-array-data v8, :array_b

    invoke-static {v6, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v0, v6, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    .line 507
    :goto_0
    move v6, v8

    .line 516
    .local v6, "cadence":I
    invoke-interface {v0, v7, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v8

    const/4 v10, 0x1

    add-int/2addr v8, v10

    .line 517
    .local v8, "count":I
    invoke-interface {v3, v7, v8}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 518
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 519
    if-lt v8, v6, :cond_1

    goto :goto_1

    :cond_1
    move v10, v1

    .line 520
    .local v10, "runNow":Z
    :goto_1
    if-eqz v10, :cond_2

    invoke-interface {v3, v7, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object v11

    invoke-interface {v11}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 521
    :cond_2
    sget-object v11, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    if-eqz v10, :cond_3

    const/16 v9, 0xb

    new-array v9, v9, [B

    fill-array-data v9, :array_c

    new-array v2, v2, [B

    fill-array-data v2, :array_d

    invoke-static {v9, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_3
    new-array v9, v9, [B

    fill-array-data v9, :array_e

    new-array v2, v2, [B

    fill-array-data v2, :array_f

    invoke-static {v9, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    :goto_2
    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "ambient counter: "

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v9

    const-string v12, "/"

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v9

    const-string v12, " \u2192 "

    invoke-virtual {v9, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v9

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v11, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 522
    move v1, v10

    .end local v0    # "sp":Landroid/content/SharedPreferences;
    .end local v3    # "ed":Landroid/content/SharedPreferences$Editor;
    .end local v4    # "day":Ljava/lang/String;
    .end local v5    # "cadKey":Ljava/lang/String;
    .end local v6    # "cadence":I
    .end local v7    # "cntKey":Ljava/lang/String;
    .end local v8    # "count":I
    .end local v10    # "runNow":Z
    goto :goto_3

    .line 523
    :catch_0
    move-exception v0

    .line 495
    :goto_3
    return v1

    :array_0
    .array-data 1
        -0x42t
        0x7bt
        0x59t
        0xft
        0x36t
        0x4at
        0x1et
        -0x75t
        -0x4bt
        0x6at
        0x53t
        0x15t
    .end array-data

    :array_1
    .array-data 1
        -0x39t
        0xft
        0x35t
        0x66t
        0x42t
        0x2ft
        0x41t
        -0x5t
    .end array-data

    :array_2
    .array-data 1
        -0x13t
        0x5ft
        0x7t
        -0x78t
        -0x7ft
        -0xct
        -0x4at
        -0x74t
    .end array-data

    :array_3
    .array-data 1
        -0x6ct
        0x26t
        0x7et
        -0xft
        -0x34t
        -0x47t
        -0x2et
        -0x18t
    .end array-data

    :array_4
    .array-data 1
        -0x4at
        0x3t
        -0x45t
        -0x65t
        -0x79t
        0x46t
        -0x16t
        -0x21t
        -0x4ct
        0xft
        -0x43t
        -0x69t
        -0x74t
        0x4bt
        -0x5t
        -0x21t
        -0x4dt
        0xft
        -0x60t
    .end array-data

    :array_5
    .array-data 1
        -0x29t
        0x6et
        -0x27t
        -0xet
        -0x1et
        0x28t
        -0x62t
        -0x80t
    .end array-data

    :array_6
    .array-data 1
        -0x35t
        -0x6ct
        -0x30t
        -0x12t
        -0x64t
        0x63t
        0x63t
        -0x47t
        -0x27t
        -0x64t
        -0x3ft
        -0xct
        -0x70t
        0x62t
        0x79t
    .end array-data

    :array_7
    .array-data 1
        -0x56t
        -0x7t
        -0x4et
        -0x79t
        -0x7t
        0xdt
        0x17t
        -0x1at
    .end array-data

    :array_8
    .array-data 1
        -0x3bt
        0x3bt
        0x12t
        -0x53t
        0x4ft
        0x16t
        0x18t
        0x50t
        -0x39t
        0x37t
        0x14t
        -0x5ft
        0x44t
        0x1bt
        0x9t
    .end array-data

    :array_9
    .array-data 1
        -0x5ct
        0x56t
        0x70t
        -0x3ct
        0x2at
        0x78t
        0x6ct
        0xft
    .end array-data

    :array_a
    .array-data 1
        0x46t
        0x24t
        -0x76t
        -0x30t
        -0x7at
        -0x24t
        0x71t
        -0x2et
        0x44t
        0x28t
        -0x74t
        -0x24t
        -0x73t
        -0x2ft
        0x60t
    .end array-data

    :array_b
    .array-data 1
        0x27t
        0x49t
        -0x18t
        -0x47t
        -0x1dt
        -0x4et
        0x5t
        -0x73t
    .end array-data

    :array_c
    .array-data 1
        0x57t
        -0x1ct
        0x7ct
        -0x16t
        0x44t
        -0x1bt
        -0x67t
        0x4dt
        0x28t
        -0x3ct
        0x42t
    .end array-data

    :array_d
    .array-data 1
        0x5t
        -0x4ft
        0x32t
        -0x36t
        0x33t
        -0x7ct
        -0x15t
        0x20t
    .end array-data

    :array_e
    .array-data 1
        -0x48t
        0x6et
        0x1et
        0x11t
    .end array-data

    :array_f
    .array-data 1
        -0x35t
        0x5t
        0x77t
        0x61t
        -0x23t
        -0x75t
        -0x77t
        0x44t
    .end array-data
.end method

.method private final startAmbientThen(Lcom/softworks/ytlite/VideoEngine;)V
    .locals 5
    .param p1, "eng"    # Lcom/softworks/ytlite/VideoEngine;

    .line 472
    nop

    .line 473
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->shouldRunAmbient()Z

    move-result v0

    const/16 v1, 0x8

    if-nez v0, :cond_0

    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v2, 0x34

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Lcom/softworks/ytlite/VideoEngine;->start()V

    return-void

    .line 485
    :cond_0
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v2, 0x31

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 486
    new-instance v0, Lcom/softworks/ytlite/AmbientSession;

    .line 487
    invoke-virtual {p0}, Lcom/softworks/ytlite/e;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const/16 v3, 0x1a

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 491
    new-instance v1, Lcom/softworks/ytlite/e$startAmbientThen$1;

    invoke-direct {v1, p1}, Lcom/softworks/ytlite/e$startAmbientThen$1;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    check-cast v1, Lkotlin/jvm/functions/Function0;

    new-instance v3, Lcom/softworks/ytlite/e$startAmbientThen$2;

    invoke-direct {v3, p1}, Lcom/softworks/ytlite/e$startAmbientThen$2;-><init>(Lcom/softworks/ytlite/VideoEngine;)V

    check-cast v3, Lkotlin/jvm/functions/Function0;

    sget-object v4, Lcom/softworks/ytlite/e$startAmbientThen$3;->INSTANCE:Lcom/softworks/ytlite/e$startAmbientThen$3;

    check-cast v4, Lkotlin/jvm/functions/Function1;

    .line 486
    invoke-direct {v0, v2, v1, v3, v4}, Lcom/softworks/ytlite/AmbientSession;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V

    .line 491
    invoke-virtual {v0}, Lcom/softworks/ytlite/AmbientSession;->start()V

    .line 492
    return-void

    nop

    :array_0
    .array-data 1
        -0x6ct
        0x3dt
        -0x17t
        -0x59t
        -0x4dt
        -0x28t
        -0x77t
        -0x76t
        -0x7at
        0x3bt
        -0x1et
        -0x42t
        -0xat
        -0x62t
        -0x72t
        -0x31t
        -0x7at
        0x23t
        -0x1et
        -0x5ft
        -0x48t
        -0x6at
        -0x62t
        -0x3bt
        -0x80t
        0x3et
        -0x1t
        -0x55t
        -0x5ct
        -0x6at
        0x1ft
        0x2at
        0x66t
        0x70t
        -0x1bt
        -0x5ft
        -0x5et
        -0x6at
        -0x64t
        -0x76t
        -0x3at
        0x22t
        -0x11t
        -0x1ft
        -0x1et
        -0x3et
        -0x6bt
        -0x76t
        -0x79t
        0x25t
        -0x1bt
        -0x19t
    .end array-data

    :array_1
    .array-data 1
        -0xbt
        0x50t
        -0x75t
        -0x32t
        -0x2at
        -0x4at
        -0x3t
        -0x56t
    .end array-data

    :array_2
    .array-data 1
        -0x63t
        -0x72t
        -0x20t
        0x16t
        0x7bt
        0x71t
        0x78t
        -0x6at
        -0x75t
        -0x7et
        -0x10t
        0x12t
        0x33t
        0x6at
        0x7ct
        -0x6at
        -0x71t
        -0x7at
        -0xft
        0xct
        0x77t
        0x70t
        0x62t
        -0x6at
        -0x71t
        -0x69t
        -0x1dt
        0xdt
        0x6at
        0x3ft
        0x24t
        -0x2bt
        -0x63t
        -0x6dt
        -0xet
        0x1at
        0x7at
        0x33t
        0x2ct
        -0x21t
        -0x6et
        -0x6bt
        -0x15t
        0xct
        0x77t
        0x7dt
        0x60t
        -0x2dt
        -0x2bt
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x4t
        -0x1dt
        -0x7et
        0x7ft
        0x1et
        0x1ft
        0xct
        -0x4at
    .end array-data

    :array_4
    .array-data 1
        0x1et
        -0x54t
        0x18t
        0x32t
        0x65t
        0x6ft
        -0x22t
        0x2et
        0x1at
        -0x58t
        0x18t
        0x1at
        0x7at
        0x71t
        -0xft
        0x28t
        0x17t
        -0x43t
        0x9t
        0xbt
        0x61t
        0x37t
        -0x64t
        0x69t
        0x57t
        -0x20t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x79t
        -0x37t
        0x6ct
        0x73t
        0x15t
        0x1ft
        -0x4et
        0x47t
    .end array-data
.end method

.method private final startForegroundWithNotification()V
    .locals 7

    .line 606
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->createNotificationChannel()V

    .line 607
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->buildNotification()Landroid/app/Notification;

    move-result-object v0

    .line 608
    .local v0, "notification":Landroid/app/Notification;
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    const/16 v3, 0x2329

    if-lt v1, v2, :cond_0

    .line 609
    nop

    .line 610
    nop

    .line 611
    nop

    .line 612
    nop

    .line 610
    const/4 v1, 0x1

    :try_start_0
    invoke-virtual {p0, v3, v0, v1}, Lcom/softworks/ytlite/e;->startForeground(ILandroid/app/Notification;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 614
    return-void

    .line 615
    :catchall_0
    move-exception v1

    .line 616
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "startForeground(type=dataSync) failed: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 620
    .end local v1    # "t":Ljava/lang/Throwable;
    :cond_0
    nop

    .line 621
    :try_start_1
    invoke-virtual {p0, v3, v0}, Lcom/softworks/ytlite/e;->startForeground(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    .line 622
    :catchall_1
    move-exception v1

    .line 623
    .restart local v1    # "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "startForeground(2-arg) failed: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 625
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void
.end method


# virtual methods
.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1
    .param p1, "intent"    # Landroid/content/Intent;

    .line 431
    const/4 v0, 0x0

    return-object v0
.end method

.method public onCreate()V
    .locals 3

    .line 83
    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    .line 86
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->createNotificationChannel()V

    .line 87
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->startForegroundWithNotification()V

    .line 88
    const/4 v0, 0x1

    sput-boolean v0, Lcom/softworks/ytlite/e;->isRunning:Z

    .line 89
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->acquireWakeLock()V

    .line 92
    sget-object v0, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/f$Companion;->schedule(Landroid/content/Context;)V

    .line 94
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v1, 0x1e

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 95
    return-void

    nop

    :array_0
    .array-data 1
        -0x17t
        0x72t
        -0x5dt
        0x1t
        -0x30t
        -0x6t
        0x5dt
        -0x1t
        -0x8t
        0x37t
        -0x14t
        -0x73t
        0x13t
        0x1ct
        0x18t
        -0x1t
        -0x20t
        0x33t
        -0x42t
        0x2t
        -0x4dt
        -0x5t
        0x5bt
        -0xat
        -0x17t
        0x36t
        -0x47t
        0x3t
        -0xat
        -0x14t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x74t
        0x52t
        -0x34t
        0x6ft
        -0x6dt
        -0x78t
        0x38t
        -0x62t
    .end array-data
.end method

.method public onDestroy()V
    .locals 3

    .line 434
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v1, 0xb

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 435
    const/4 v0, 0x0

    sput-boolean v0, Lcom/softworks/ytlite/e;->isRunning:Z

    .line 436
    iget-object v0, p0, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->stop()V

    .line 437
    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    .line 438
    invoke-direct {p0}, Lcom/softworks/ytlite/e;->releaseWakeLock()V

    .line 442
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    .line 443
    return-void

    nop

    :array_0
    .array-data 1
        -0x27t
        0x7et
        -0x3dt
        -0x5et
        0x51t
        0xdt
        0x3at
        -0x46t
        -0x32t
        0x31t
        -0x2bt
    .end array-data

    :array_1
    .array-data 1
        -0x44t
        0x5et
        -0x54t
        -0x34t
        0x15t
        0x68t
        0x49t
        -0x32t
    .end array-data
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 20
    .param p1, "intent"    # Landroid/content/Intent;
    .param p2, "flags"    # I
    .param p3, "startId"    # I

    .line 99
    move-object/from16 v1, p0

    :try_start_0
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->startForegroundWithNotification()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 101
    :goto_0
    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_0
    move-object v2, v0

    :goto_1
    sget-object v3, Lcom/softworks/ytlite/e;->ACTION_ALARM_NUDGE:Ljava/lang/String;

    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .line 102
    .local v2, "fromAlarm":Z
    if-eqz p1, :cond_1

    invoke-virtual/range {p1 .. p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_1
    sget-object v3, Lcom/softworks/ytlite/e;->ACTION_START_PLAYBACK:Ljava/lang/String;

    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    .line 105
    .local v3, "fromAppOpen":Z
    const/4 v4, 0x0

    if-eqz v3, :cond_2

    .line 106
    iput v4, v1, Lcom/softworks/ytlite/e;->cycleCount:I

    .line 107
    invoke-direct {v1, v4}, Lcom/softworks/ytlite/e;->setPlayedThisOpen(Z)V

    .line 111
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->onNewAppOpen()V

    .line 113
    :cond_2
    nop

    .line 114
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    .line 115
    sget-boolean v5, Lcom/softworks/ytlite/e;->isRunning:Z

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "onStartCommand startId="

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    move/from16 v7, p3

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " fromAlarm="

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " fromAppOpen="

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v6

    const-string v8, " isRunning="

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    .line 114
    invoke-static {v0, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 119
    iget-object v0, v1, Lcom/softworks/ytlite/e;->wakeLock:Landroid/os/PowerManager$WakeLock;

    const/4 v5, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v0

    if-nez v0, :cond_3

    move v0, v5

    goto :goto_2

    :cond_3
    move v0, v4

    :goto_2
    const/16 v6, 0x8

    if-eqz v0, :cond_5

    .line 120
    nop

    .line 121
    :try_start_1
    iget-object v0, v1, Lcom/softworks/ytlite/e;->wakeLock:Landroid/os/PowerManager$WakeLock;

    if-eqz v0, :cond_4

    const-wide/32 v8, 0x927c0

    invoke-virtual {v0, v8, v9}, Landroid/os/PowerManager$WakeLock;->acquire(J)V

    .line 122
    :cond_4
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v8, 0x26

    new-array v8, v8, [B

    fill-array-data v8, :array_0

    new-array v9, v6, [B

    fill-array-data v9, :array_1

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    invoke-static {v0, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    .line 123
    :catch_1
    move-exception v0

    .line 129
    :cond_5
    :goto_3
    nop

    .line 130
    :try_start_2
    sget-object v0, Lcom/softworks/ytlite/SessionState;->INSTANCE:Lcom/softworks/ytlite/SessionState;

    move-object v8, v1

    check-cast v8, Landroid/content/Context;

    invoke-virtual {v0, v8}, Lcom/softworks/ytlite/SessionState;->ensureActive(Landroid/content/Context;)Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_4

    .line 131
    :catchall_0
    move-exception v0

    move v0, v4

    .line 129
    :goto_4
    nop

    .line 132
    .local v0, "gateOk":Z
    const/4 v8, 0x2

    if-nez v0, :cond_6

    .line 133
    sget-object v4, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v5, 0x23

    new-array v5, v5, [B

    fill-array-data v5, :array_2

    new-array v6, v6, [B

    fill-array-data v6, :array_3

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 134
    invoke-virtual/range {p0 .. p0}, Lcom/softworks/ytlite/e;->stopSelf()V

    .line 135
    return v8

    .line 138
    :cond_6
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->isDeviceAllowed()Z

    move-result v9

    const/16 v10, 0x33

    if-nez v9, :cond_7

    .line 139
    sget-object v4, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    new-array v5, v10, [B

    fill-array-data v5, :array_4

    new-array v6, v6, [B

    fill-array-data v6, :array_5

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 140
    invoke-virtual/range {p0 .. p0}, Lcom/softworks/ytlite/e;->stopSelf()V

    .line 141
    return v8

    .line 171
    :cond_7
    iget-object v8, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v8, :cond_8

    invoke-virtual {v8}, Lcom/softworks/ytlite/VideoEngine;->getTargetPlayedFull()Z

    move-result v8

    if-ne v8, v5, :cond_8

    move v8, v5

    goto :goto_5

    :cond_8
    move v8, v4

    :goto_5
    if-nez v8, :cond_b

    .line 172
    iget-object v8, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v8, :cond_9

    invoke-virtual {v8}, Lcom/softworks/ytlite/VideoEngine;->getMissionExhausted()Z

    move-result v8

    if-ne v8, v5, :cond_9

    move v8, v5

    goto :goto_6

    :cond_9
    move v8, v4

    :goto_6
    if-nez v8, :cond_b

    .line 173
    iget-object v8, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v8, :cond_a

    invoke-virtual {v8}, Lcom/softworks/ytlite/VideoEngine;->getAllTargetsDone()Z

    move-result v8

    if-ne v8, v5, :cond_a

    move v8, v5

    goto :goto_7

    :cond_a
    move v8, v4

    :goto_7
    if-nez v8, :cond_b

    move v8, v5

    goto :goto_8

    :cond_b
    move v8, v4

    .line 171
    :goto_8
    nop

    .line 174
    .local v8, "engineMissionUnfinished":Z
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->getPlayedThisOpen()Z

    move-result v9

    if-nez v9, :cond_c

    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->allTargetsDoneForDay()Z

    move-result v9

    if-nez v9, :cond_c

    move v9, v5

    goto :goto_9

    :cond_c
    move v9, v4

    .line 175
    .local v9, "deviceHasUnfinishedMission":Z
    :goto_9
    const-wide/16 v11, 0x0

    if-nez v3, :cond_16

    .line 183
    iget-object v10, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v10, :cond_e

    .line 184
    if-eqz v8, :cond_e

    iget-object v10, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v10, :cond_d

    invoke-virtual {v10}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v10

    if-ne v10, v5, :cond_d

    move v10, v5

    goto :goto_a

    :cond_d
    move v10, v4

    :goto_a
    if-eqz v10, :cond_e

    .line 185
    sget-object v10, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    move-object v13, v1

    check-cast v13, Landroid/content/Context;

    invoke-virtual {v10, v13}, Lcom/softworks/ytlite/Heartbeat;->isAlive(Landroid/content/Context;)Z

    move-result v10

    if-nez v10, :cond_e

    move v10, v5

    goto :goto_b

    :cond_e
    move v10, v4

    .line 183
    :goto_b
    nop

    .line 186
    .local v10, "stalled":Z
    if-nez v10, :cond_11

    iget-object v13, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-nez v13, :cond_f

    if-eqz v9, :cond_f

    goto :goto_d

    .line 218
    :cond_f
    nop

    .line 219
    sget-object v4, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    .line 220
    sget-object v11, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    move-object v12, v1

    check-cast v12, Landroid/content/Context;

    invoke-virtual {v11, v12}, Lcom/softworks/ytlite/Heartbeat;->isAlive(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_10

    const/16 v11, 0x12

    new-array v11, v11, [B

    fill-array-data v11, :array_6

    new-array v6, v6, [B

    fill-array-data v6, :array_7

    invoke-static {v11, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    goto :goto_c

    :cond_10
    const-string v6, ""

    :goto_c
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "background start \u2013 keepalive only, no playback"

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 219
    invoke-static {v4, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    move/from16 v16, v0

    goto/16 :goto_e

    .line 192
    :cond_11
    :goto_d
    const/16 v13, 0xc

    new-array v13, v13, [B

    fill-array-data v13, :array_8

    new-array v14, v6, [B

    fill-array-data v14, :array_9

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v1, v13, v4}, Lcom/softworks/ytlite/e;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v4

    .line 193
    .local v4, "sp":Landroid/content/SharedPreferences;
    const/16 v13, 0x11

    new-array v14, v13, [B

    fill-array-data v14, :array_a

    new-array v15, v6, [B

    fill-array-data v15, :array_b

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    invoke-interface {v4, v14, v11, v12}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v11

    .line 194
    .local v11, "lastResume":J
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    .line 195
    .local v14, "nowMs":J
    sub-long v16, v14, v11

    const-wide/32 v18, 0x3a980

    cmp-long v16, v16, v18

    if-gez v16, :cond_12

    .line 196
    sget-object v6, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    sub-long v16, v14, v11

    const/16 v13, 0x3e8

    move-object/from16 v19, v6

    int-to-long v5, v13

    div-long v5, v16, v5

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v16, v0

    .end local v0    # "gateOk":Z
    .local v16, "gateOk":Z
    const-string v0, "stall resume throttled (last resume "

    invoke-virtual {v13, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v5, "s ago)"

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v5, v19

    invoke-static {v5, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 197
    const/4 v5, 0x1

    return v5

    .line 199
    .end local v16    # "gateOk":Z
    .restart local v0    # "gateOk":Z
    :cond_12
    move/from16 v16, v0

    .end local v0    # "gateOk":Z
    .restart local v16    # "gateOk":Z
    invoke-interface {v4}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    new-array v5, v13, [B

    fill-array-data v5, :array_c

    new-array v13, v6, [B

    fill-array-data v13, :array_d

    invoke-static {v5, v13}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v0, v5, v14, v15}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 200
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-nez v0, :cond_14

    .line 204
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v5, 0x4b

    new-array v5, v5, [B

    fill-array-data v5, :array_e

    new-array v6, v6, [B

    fill-array-data v6, :array_f

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 205
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->createEngine()V

    .line 206
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_15

    .local v0, "eng":Lcom/softworks/ytlite/VideoEngine;
    const/4 v5, 0x0

    .line 207
    .local v5, "$i$a$-let-e$onStartCommand$1":I
    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v6

    if-nez v6, :cond_13

    .line 211
    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->start()V

    .line 213
    :cond_13
    nop

    .line 206
    .end local v0    # "eng":Lcom/softworks/ytlite/VideoEngine;
    .end local v5    # "$i$a$-let-e$onStartCommand$1":I
    goto :goto_e

    .line 215
    :cond_14
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v5, 0x4f

    new-array v5, v5, [B

    fill-array-data v5, :array_10

    new-array v6, v6, [B

    fill-array-data v6, :array_11

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 216
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->resumeAfterStall()V

    .line 222
    .end local v4    # "sp":Landroid/content/SharedPreferences;
    .end local v11    # "lastResume":J
    .end local v14    # "nowMs":J
    :cond_15
    :goto_e
    const/4 v5, 0x1

    return v5

    .line 232
    .end local v10    # "stalled":Z
    .end local v16    # "gateOk":Z
    .local v0, "gateOk":Z
    :cond_16
    move/from16 v16, v0

    .end local v0    # "gateOk":Z
    .restart local v16    # "gateOk":Z
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_17

    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v0

    if-ne v0, v5, :cond_17

    const/4 v4, 0x1

    :cond_17
    if-eqz v4, :cond_18

    .line 233
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    new-array v4, v10, [B

    fill-array-data v4, :array_12

    new-array v5, v6, [B

    fill-array-data v5, :array_13

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 234
    const/4 v4, 0x1

    return v4

    .line 247
    :cond_18
    sget-object v0, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    move-object v4, v1

    check-cast v4, Landroid/content/Context;

    invoke-virtual {v0, v4}, Lcom/softworks/ytlite/q;->requiresLogin(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1a

    .line 248
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v4, 0x36

    new-array v4, v4, [B

    fill-array-data v4, :array_14

    new-array v5, v6, [B

    fill-array-data v5, :array_15

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 249
    if-eqz v3, :cond_19

    .line 250
    sget-object v0, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    move-object v4, v1

    check-cast v4, Landroid/content/Context;

    invoke-virtual {v0, v4}, Lcom/softworks/ytlite/q;->showLogin(Landroid/content/Context;)V

    .line 252
    :cond_19
    const/4 v4, 0x1

    return v4

    .line 261
    :cond_1a
    sget-object v0, Lcom/softworks/ytlite/Heartbeat;->INSTANCE:Lcom/softworks/ytlite/Heartbeat;

    move-object v4, v1

    check-cast v4, Landroid/content/Context;

    invoke-virtual {v0, v4}, Lcom/softworks/ytlite/Heartbeat;->botWallRemainingMs(Landroid/content/Context;)J

    move-result-wide v4

    cmp-long v0, v4, v11

    if-lez v0, :cond_1b

    .line 262
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v4, 0x3b

    new-array v4, v4, [B

    fill-array-data v4, :array_16

    new-array v5, v6, [B

    fill-array-data v5, :array_17

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 263
    const/4 v4, 0x1

    return v4

    .line 266
    :cond_1b
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-nez v0, :cond_1c

    .line 267
    invoke-direct/range {p0 .. p0}, Lcom/softworks/ytlite/e;->createEngine()V

    .line 270
    :cond_1c
    iget-object v0, v1, Lcom/softworks/ytlite/e;->engine:Lcom/softworks/ytlite/VideoEngine;

    if-eqz v0, :cond_1e

    .local v0, "eng":Lcom/softworks/ytlite/VideoEngine;
    const/4 v4, 0x0

    .line 271
    .local v4, "$i$a$-let-e$onStartCommand$2":I
    invoke-virtual {v0}, Lcom/softworks/ytlite/VideoEngine;->isPlaying()Z

    move-result v5

    if-nez v5, :cond_1d

    .line 272
    sget-object v5, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v10, 0x28

    new-array v10, v10, [B

    fill-array-data v10, :array_18

    new-array v6, v6, [B

    fill-array-data v6, :array_19

    invoke-static {v10, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 273
    invoke-direct {v1, v0}, Lcom/softworks/ytlite/e;->startAmbientThen(Lcom/softworks/ytlite/VideoEngine;)V

    .line 275
    :cond_1d
    nop

    .line 270
    .end local v0    # "eng":Lcom/softworks/ytlite/VideoEngine;
    .end local v4    # "$i$a$-let-e$onStartCommand$2":I
    nop

    .line 277
    :cond_1e
    const/4 v4, 0x1

    return v4

    :array_0
    .array-data 1
        -0x73t
        0x5at
        0x4bt
        -0x2dt
        -0x6t
        -0x17t
        0x14t
        -0xet
        -0x6t
        0x49t
        0x45t
        -0x65t
        -0x29t
        -0x1bt
        0x6t
        -0x14t
        -0x4dt
        0x49t
        0x45t
        -0x2et
        -0x6at
        -0x11t
        0x19t
        -0x47t
        -0x4bt
        0x55t
        0x73t
        -0x3et
        -0x29t
        -0xct
        0x3t
        -0x26t
        -0x4bt
        0x56t
        0x4dt
        -0x29t
        -0x28t
        -0x1et
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x26t
        0x3bt
        0x20t
        -0x4at
        -0x4at
        -0x7at
        0x77t
        -0x67t
    .end array-data

    :array_2
    .array-data 1
        0x4ct
        -0x56t
        -0x26t
        0x15t
        -0x3dt
        0x14t
        0x1bt
        -0x75t
        0x48t
        -0x60t
        -0x35t
        0x14t
        -0x3dt
        -0x6ct
        -0x9t
        0x77t
        0xbt
        -0x52t
        -0x40t
        0x17t
        -0x76t
        0x18t
        0x12t
        -0x3ct
        0x45t
        -0x5ct
        -0x26t
        0x50t
        -0x70t
        0x2t
        0x16t
        -0x6at
        0x5ft
        -0x52t
        -0x36t
    .end array-data

    :array_3
    .array-data 1
        0x2bt
        -0x35t
        -0x52t
        0x70t
        -0x1dt
        0x76t
        0x77t
        -0x1ct
    .end array-data

    :array_4
    .array-data 1
        0x67t
        0x32t
        0xbt
        -0x18t
        0x61t
        -0x6ct
        0x3ft
        0x17t
        0x6ct
        0x23t
        0x5dt
        -0x20t
        0x6et
        -0x63t
        0x70t
        0xet
        0x66t
        0x33t
        0x5dt
        -0x57t
        0x67t
        -0x64t
        0x6at
        0x15t
        0x62t
        0x23t
        0x12t
        -0xdt
        0x2dt
        -0x7dt
        0x70t
        0x16t
        0x77t
        0x78t
        0x1ct
        -0x1dt
        0x6bt
        -0x28t
        0x3ft
        -0x65t
        -0x7dt
        -0x3ct
        0x5dt
        -0xdt
        0x67t
        -0x69t
        0x6at
        0xat
        0x6at
        0x39t
        0x1at
    .end array-data

    :array_5
    .array-data 1
        0x3t
        0x57t
        0x7dt
        -0x7ft
        0x2t
        -0xft
        0x1ft
        0x79t
    .end array-data

    :array_6
    .array-data 1
        0x3et
        0x35t
        0x15t
        -0xct
        0x33t
        -0x58t
        0x7t
        0x1et
        0x7bt
        0x7ct
        0x9t
        -0x4ft
        0x33t
        -0x4at
        0x1at
        0xat
        0x7bt
        0x34t
    .end array-data

    nop

    :array_7
    .array-data 1
        0x1et
        0x1dt
        0x7dt
        -0x6ft
        0x52t
        -0x26t
        0x73t
        0x7ct
    .end array-data

    :array_8
    .array-data 1
        0x2dt
        0x29t
        -0x6ft
        0x2ft
        0x74t
        -0x6t
        0x47t
        -0x21t
        0x26t
        0x38t
        -0x65t
        0x35t
    .end array-data

    :array_9
    .array-data 1
        0x54t
        0x5dt
        -0x3t
        0x46t
        0x0t
        -0x61t
        0x18t
        -0x51t
    .end array-data

    :array_a
    .array-data 1
        0x7ct
        0x61t
        -0x11t
        0x3bt
        -0x7bt
        -0x51t
        0xft
        0x33t
        0x7ct
        0x6ct
        -0x3dt
        0x3dt
        -0x41t
        -0x51t
        0xet
        0x3ft
        0x75t
    .end array-data

    nop

    :array_b
    .array-data 1
        0x10t
        0x0t
        -0x64t
        0x4ft
        -0x26t
        -0x24t
        0x7bt
        0x52t
    .end array-data

    :array_c
    .array-data 1
        0x10t
        -0x6bt
        0xet
        0x45t
        0x20t
        0x1t
        0x6at
        -0x1ft
        0x10t
        -0x68t
        0x22t
        0x43t
        0x1at
        0x1t
        0x6bt
        -0x13t
        0x19t
    .end array-data

    nop

    :array_d
    .array-data 1
        0x7ct
        -0xct
        0x7dt
        0x31t
        0x7ft
        0x72t
        0x1et
        -0x80t
    .end array-data

    :array_e
    .array-data 1
        -0x56t
        0x5dt
        -0x3at
        0x6at
        -0x39t
        -0x6dt
        0x7bt
        0x11t
        -0x5at
        0x58t
        -0x7bt
        0x6ft
        -0x2bt
        -0x7bt
        0x73t
        0x1t
        -0xet
        0x1ct
        -0x40t
        0x6ft
        -0x39t
        -0x78t
        0x7at
        0x1t
        -0x18t
        0x51t
        -0x34t
        0x72t
        -0x2dt
        -0x78t
        0x7at
        0x3t
        -0x18t
        0x5dt
        -0x3dt
        0x75t
        -0x3bt
        -0x6dt
        0x34t
        0x14t
        -0x46t
        0x53t
        -0x3at
        0x64t
        -0x2dt
        -0x6et
        0x34t
        0xft
        -0x5ft
        0x50t
        -0x37t
        0x21t
        0x42t
        0x61t
        -0x79t
        0x44t
        -0x46t
        0x59t
        -0x39t
        0x74t
        -0x37t
        -0x73t
        0x70t
        0xdt
        -0x5at
        0x5bt
        -0x7bt
        0x2at
        -0x80t
        -0x6dt
        0x71t
        0x17t
        -0x43t
        0x51t
        -0x40t
    .end array-data

    :array_f
    .array-data 1
        -0x38t
        0x3ct
        -0x5bt
        0x1t
        -0x60t
        -0x1ft
        0x14t
        0x64t
    .end array-data

    :array_10
    .array-data 1
        0x2bt
        0x21t
        -0x1bt
        0x76t
        -0x40t
        -0x25t
        -0x3et
        -0x10t
        0x27t
        0x24t
        -0x5at
        0x73t
        -0x2et
        -0x33t
        -0x36t
        -0x20t
        0x73t
        0x60t
        -0x1dt
        0x73t
        -0x40t
        -0x40t
        -0x3dt
        -0x20t
        0x69t
        0x2dt
        -0x11t
        0x6et
        -0x2ct
        -0x40t
        -0x3et
        -0x15t
        0x69t
        0x35t
        -0x18t
        0x7bt
        -0x32t
        -0x39t
        -0x3ct
        -0xat
        0x21t
        0x25t
        -0x1et
        0x3dt
        -0x74t
        -0x77t
        -0x3bt
        -0x20t
        0x28t
        0x32t
        -0xet
        0x7ft
        -0x3et
        -0x38t
        -0x27t
        -0x5bt
        0x3at
        0x34t
        -0x19t
        0x71t
        -0x3et
        -0x77t
        0x4ft
        0x5t
        -0x26t
        0x60t
        -0x2ct
        0x58t
        -0xct
        -0x4t
        -0x20t
        -0x40t
        0x69t
        0x25t
        -0x18t
        0x7at
        -0x32t
        -0x39t
        -0x38t
    .end array-data

    :array_11
    .array-data 1
        0x49t
        0x40t
        -0x7at
        0x1dt
        -0x59t
        -0x57t
        -0x53t
        -0x7bt
    .end array-data

    :array_12
    .array-data 1
        -0x22t
        -0x32t
        -0x44t
        0x34t
        -0x65t
        0x61t
        -0x51t
        0x17t
        -0x72t
        -0x3dt
        -0x4ft
        0x3ft
        -0x64t
        0x61t
        -0x58t
        0x5t
        -0x72t
        -0x2et
        -0x4ft
        0x2ct
        -0x80t
        0x69t
        -0x5et
        0x1bt
        -0x72t
        0x40t
        0x5dt
        -0x22t
        -0x27t
        0x6bt
        -0x57t
        0x19t
        -0x22t
        -0x7et
        -0x44t
        0x21t
        -0x70t
        0x76t
        -0x57t
        0x50t
        -0x72t
        -0x34t
        -0x4et
        0x6dt
        -0x75t
        0x65t
        -0x41t
        0x8t
        -0x31t
        -0x30t
        -0x57t
    .end array-data

    :array_13
    .array-data 1
        -0x52t
        -0x5et
        -0x23t
        0x4dt
        -0x7t
        0x0t
        -0x34t
        0x7ct
    .end array-data

    :array_14
    .array-data 1
        0x25t
        0x6at
        -0x6ct
        0x59t
        -0x2et
        0x35t
        0x58t
        0x46t
        0x38t
        0x70t
        -0x66t
        0x42t
        -0x27t
        0x71t
        0xat
        -0x3ft
        -0x37t
        -0x6at
        -0x2dt
        0x42t
        -0x27t
        0x73t
        0x5ft
        0x50t
        0x20t
        0x6bt
        -0x6ct
        0x10t
        -0x31t
        0x61t
        0x4bt
        0x51t
        0x3dt
        0x25t
        -0x25t
        0x5et
        -0x2dt
        0x35t
        0x4bt
        0x4dt
        0x26t
        0x6bt
        -0x76t
        0x5dt
        -0x2dt
        0x60t
        0x59t
        0x3t
        0x3ft
        0x6ct
        -0x6at
        0x47t
        -0x31t
        0x3ct
    .end array-data

    nop

    :array_15
    .array-data 1
        0x49t
        0x5t
        -0xdt
        0x30t
        -0x44t
        0x15t
        0x2at
        0x23t
    .end array-data

    :array_16
    .array-data 1
        -0x2t
        -0xct
        -0xat
        0x68t
        0x52t
        0xet
        -0x72t
        -0x4t
        -0x44t
        -0x8t
        -0x13t
        0x2at
        0x49t
        0xbt
        -0x73t
        -0x19t
        -0xet
        -0x45t
        -0x1dt
        0x26t
        0x51t
        0x6t
        -0x6ct
        -0xbt
        -0x44t
        0x79t
        0x2t
        -0x2at
        0x5t
        0x1dt
        -0x79t
        -0xat
        -0x17t
        -0x18t
        -0x15t
        0x2bt
        0x42t
        0x4ft
        -0x6ft
        -0x1ct
        -0x3t
        -0x17t
        -0xat
        0x65t
        0xdt
        0xat
        -0x74t
        -0x9t
        -0xbt
        -0xbt
        -0x19t
        0x65t
        0x56t
        0x6t
        -0x72t
        -0xbt
        -0xet
        -0x11t
        -0x55t
    .end array-data

    :array_17
    .array-data 1
        -0x64t
        -0x65t
        -0x7et
        0x45t
        0x25t
        0x6ft
        -0x1et
        -0x70t
    .end array-data

    :array_18
    .array-data 1
        0x2ft
        -0x6at
        0x1at
        0x7t
        -0x54t
        0x58t
        0x7t
        0x7dt
        0x20t
        -0x66t
        0x51t
        0x57t
        0x22t
        -0x47t
        -0x13t
        0x3ft
        0x32t
        -0x73t
        0x5bt
        0x5t
        -0x4ct
        0x50t
        0x10t
        0x78t
        0x61t
        -0x68t
        0x57t
        0x15t
        -0x57t
        0x5ct
        0x10t
        0x6bt
        0x61t
        -0x2et
        0x1at
        0x14t
        -0x47t
        0x5at
        0x12t
        0x7at
    .end array-data

    :array_19
    .array-data 1
        0x41t
        -0x7t
        0x3at
        0x77t
        -0x40t
        0x39t
        0x7et
        0x1ft
    .end array-data
.end method

.method public onTaskRemoved(Landroid/content/Intent;)V
    .locals 7
    .param p1, "rootIntent"    # Landroid/content/Intent;

    .line 411
    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    .line 412
    sget-object v0, Lcom/softworks/ytlite/e;->TAG:Ljava/lang/String;

    const/16 v1, 0x2f

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 415
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/softworks/ytlite/e;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-class v3, Lcom/softworks/ytlite/e;

    invoke-direct {v0, v1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 417
    .local v0, "restartIntent":Landroid/content/Intent;
    invoke-virtual {p0}, Lcom/softworks/ytlite/e;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    .line 418
    nop

    .line 416
    const/4 v3, 0x1

    const/high16 v4, 0x44000000    # 512.0f

    invoke-static {v1, v3, v0, v4}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    .line 420
    .local v1, "pi":Landroid/app/PendingIntent;
    const/4 v3, 0x5

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v4, v2, [B

    fill-array-data v4, :array_3

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0, v3}, Lcom/softworks/ytlite/e;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    const/16 v4, 0x3d

    new-array v4, v4, [B

    fill-array-data v4, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v4, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v2, v3

    check-cast v2, Landroid/app/AlarmManager;

    .line 421
    .local v2, "am":Landroid/app/AlarmManager;
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v3

    const-wide/16 v5, 0x3e8

    add-long/2addr v3, v5

    .line 422
    .local v3, "triggerAt":J
    nop

    .line 423
    nop

    .line 424
    nop

    .line 423
    const/4 v5, 0x2

    invoke-virtual {v2, v5, v3, v4, v1}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V

    .line 429
    return-void

    nop

    :array_0
    .array-data 1
        -0x27t
        0x18t
        -0x6t
        0x4ct
        -0x36t
        -0x1at
        0x21t
        0x4t
        -0x1et
        0xft
        -0x14t
        0x43t
        -0x36t
        0x76t
        -0x3ct
        -0x3t
        -0x53t
        0xat
        -0x16t
        0x4ft
        -0x71t
        -0x10t
        0x31t
        0x5t
        -0x1ct
        0x17t
        -0x12t
        0x7t
        -0x67t
        -0xft
        0x28t
        0xft
        -0x60t
        0xbt
        -0x14t
        0x54t
        -0x62t
        -0xbt
        0x36t
        0x1dt
        -0x53t
        0x10t
        -0x19t
        0x7t
        -0x25t
        -0x4ct
        0x37t
    .end array-data

    :array_1
    .array-data 1
        -0x73t
        0x79t
        -0x77t
        0x27t
        -0x16t
        -0x6ct
        0x44t
        0x69t
    .end array-data

    :array_2
    .array-data 1
        0x10t
        -0x1t
        -0x49t
        -0x41t
        -0x1dt
    .end array-data

    nop

    :array_3
    .array-data 1
        0x71t
        -0x6dt
        -0x2at
        -0x33t
        -0x72t
        -0x3dt
        0x17t
        -0x64t
    .end array-data

    :array_4
    .array-data 1
        0x1ct
        0x4et
        -0x7bt
        0x1at
        0x3dt
        0x7dt
        -0x5bt
        -0x46t
        0x1ct
        0x54t
        -0x63t
        0x56t
        0x7ft
        0x7bt
        -0x1ct
        -0x49t
        0x13t
        0x48t
        -0x63t
        0x56t
        0x69t
        0x71t
        -0x1ct
        -0x46t
        0x1dt
        0x55t
        -0x3ct
        0x18t
        0x68t
        0x72t
        -0x58t
        -0xct
        0x6t
        0x42t
        -0x67t
        0x13t
        0x3dt
        0x7ft
        -0x56t
        -0x50t
        0x0t
        0x54t
        -0x80t
        0x12t
        0x33t
        0x7ft
        -0x4ct
        -0x5ct
        0x5ct
        0x7at
        -0x7bt
        0x17t
        0x6ft
        0x73t
        -0x77t
        -0x4bt
        0x1ct
        0x5at
        -0x72t
        0x13t
        0x6ft
    .end array-data

    nop

    :array_5
    .array-data 1
        0x72t
        0x3bt
        -0x17t
        0x76t
        0x1dt
        0x1et
        -0x3ct
        -0x2ct
    .end array-data
.end method
