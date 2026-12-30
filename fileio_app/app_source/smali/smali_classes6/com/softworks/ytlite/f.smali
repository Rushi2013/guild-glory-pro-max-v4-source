.class public final Lcom/softworks/ytlite/f;
.super Landroid/content/BroadcastReceiver;
.source "f.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/f$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0008H\u0016\u00a8\u0006\n"
    }
    d2 = {
        "Lcom/softworks/ytlite/f;",
        "Landroid/content/BroadcastReceiver;",
        "()V",
        "onReceive",
        "",
        "context",
        "Landroid/content/Context;",
        "intent",
        "Landroid/content/Intent;",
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
.field public static final ACTION:Ljava/lang/String;

.field public static final Companion:Lcom/softworks/ytlite/f$Companion;

.field private static final MAX_INTERVAL_MS:J = 0xea60L

.field private static final MIN_INTERVAL_MS:J = 0x4e20L

.field private static final TAG:Ljava/lang/String;

.field private static final WAKELOCK_MS:J = 0x3a98L

.field private static final WAKELOCK_TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0xe

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/f;->TAG:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/f;->ACTION:Ljava/lang/String;

    const/16 v0, 0x10

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/f;->WAKELOCK_TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/f$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/f$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    return-void

    nop

    :array_0
    .array-data 1
        -0x1dt
        -0x3t
        -0x9t
        0xft
        0x71t
        -0xft
        0x21t
        0xat
        -0x2et
        -0x10t
        -0x6t
        0x14t
        0x6at
        -0x21t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x5et
        -0x6ft
        -0x6at
        0x7dt
        0x1ct
        -0x46t
        0x44t
        0x6ft
    .end array-data

    :array_2
    .array-data 1
        -0x62t
        -0x69t
        -0x62t
        -0x7t
        -0x55t
        0x59t
        0x24t
        -0x4ft
    .end array-data

    :array_3
    .array-data 1
        -0x1at
        -0x52t
        -0x50t
        -0x78t
        -0x61t
        0x77t
        0x45t
        -0x80t
    .end array-data

    :array_4
    .array-data 1
        0x46t
        -0x22t
        -0x4at
        0x20t
        -0x42t
        -0x6dt
        0x7t
        0x2ct
        0x77t
        -0x7bt
        -0x19t
        0x16t
        -0x7at
        -0x63t
        0x16t
        0x33t
    .end array-data

    :array_5
    .array-data 1
        0x20t
        -0x1ct
        -0x74t
        0x73t
        -0x36t
        -0xet
        0x75t
        0x58t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 20
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 10
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "intent"    # Landroid/content/Intent;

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

    .line 78
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Lcom/softworks/ytlite/f;->ACTION:Ljava/lang/String;

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 80
    :cond_0
    invoke-virtual {p0}, Lcom/softworks/ytlite/f;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v0

    .line 81
    .local v0, "pending":Landroid/content/BroadcastReceiver$PendingResult;
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    .line 83
    .local v2, "appCtx":Landroid/content/Context;
    const/4 v3, 0x5

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v4, v1, [B

    fill-array-data v4, :array_5

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    const/16 v4, 0x3c

    new-array v4, v4, [B

    fill-array-data v4, :array_6

    new-array v5, v1, [B

    fill-array-data v5, :array_7

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Landroid/os/PowerManager;

    .line 84
    .local v3, "pm":Landroid/os/PowerManager;
    const/4 v4, 0x1

    sget-object v5, Lcom/softworks/ytlite/f;->WAKELOCK_TAG:Ljava/lang/String;

    invoke-virtual {v3, v4, v5}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object v4

    .line 85
    .local v4, "wl":Landroid/os/PowerManager$WakeLock;
    const-wide/16 v5, 0x3a98

    :try_start_0
    invoke-virtual {v4, v5, v6}, Landroid/os/PowerManager$WakeLock;->acquire(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v5

    .line 87
    :goto_0
    nop

    .line 88
    :try_start_1
    sget-object v5, Lcom/softworks/ytlite/f;->TAG:Ljava/lang/String;

    sget-object v6, Lcom/softworks/ytlite/e;->Companion:Lcom/softworks/ytlite/e$Companion;

    invoke-virtual {v6}, Lcom/softworks/ytlite/e$Companion;->isRunning()Z

    move-result v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "AlarmClock fired isRunning="

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 92
    nop

    .line 93
    :try_start_2
    sget-object v5, Lcom/softworks/ytlite/SessionState;->INSTANCE:Lcom/softworks/ytlite/SessionState;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v5, v2}, Lcom/softworks/ytlite/SessionState;->ensureActive(Landroid/content/Context;)Z

    move-result v5
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    .line 94
    :catchall_0
    move-exception v5

    .local v5, "_":Ljava/lang/Throwable;
    const/4 v6, 0x0

    move v5, v6

    .line 92
    .end local v5    # "_":Ljava/lang/Throwable;
    :goto_1
    nop

    .line 95
    .local v5, "gateOk":Z
    if-eqz v5, :cond_1

    .line 96
    :try_start_3
    new-instance v6, Landroid/content/Intent;

    const-class v7, Lcom/softworks/ytlite/e;

    invoke-direct {v6, v2, v7}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    move-object v7, v6

    .local v7, "$this$onReceive_u24lambda_u240":Landroid/content/Intent;
    const/4 v8, 0x0

    .line 97
    .local v8, "$i$a$-apply-f$onReceive$svcIntent$1":I
    new-array v9, v1, [B

    fill-array-data v9, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v9, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 98
    nop

    .line 96
    .end local v7    # "$this$onReceive_u24lambda_u240":Landroid/content/Intent;
    .end local v8    # "$i$a$-apply-f$onReceive$svcIntent$1":I
    move-object v1, v6

    .line 99
    .local v1, "svcIntent":Landroid/content/Intent;
    nop

    .line 100
    invoke-virtual {v2, v1}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;

    goto :goto_2

    .line 105
    .end local v1    # "svcIntent":Landroid/content/Intent;
    :cond_1
    sget-object v6, Lcom/softworks/ytlite/f;->TAG:Ljava/lang/String;

    const/16 v7, 0x24

    new-array v7, v7, [B

    fill-array-data v7, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v7, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_4
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 110
    .end local v5    # "gateOk":Z
    :goto_2
    :try_start_4
    sget-object v1, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/f$Companion;->schedule(Landroid/content/Context;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_3

    :catch_1
    move-exception v1

    .line 111
    :goto_3
    :try_start_5
    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2

    goto :goto_4

    :catch_2
    move-exception v1

    .line 112
    :cond_2
    :goto_4
    :try_start_6
    invoke-virtual {v0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    goto :goto_7

    :catch_3
    move-exception v1

    goto :goto_7

    .line 110
    :catchall_1
    move-exception v1

    goto :goto_8

    .line 107
    :catch_4
    move-exception v1

    .line 108
    .local v1, "e":Ljava/lang/Exception;
    :try_start_7
    sget-object v5, Lcom/softworks/ytlite/f;->TAG:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Failed to start service: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 110
    .end local v1    # "e":Ljava/lang/Exception;
    :try_start_8
    sget-object v1, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Lcom/softworks/ytlite/f$Companion;->schedule(Landroid/content/Context;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    goto :goto_5

    :catch_5
    move-exception v1

    .line 111
    :goto_5
    :try_start_9
    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6

    goto :goto_6

    :catch_6
    move-exception v1

    .line 112
    :cond_3
    :goto_6
    :try_start_a
    invoke-virtual {v0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_7

    goto :goto_7

    :catch_7
    move-exception v1

    .line 113
    :goto_7
    nop

    .line 114
    return-void

    .line 110
    :goto_8
    :try_start_b
    sget-object v5, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-virtual {v5, v2}, Lcom/softworks/ytlite/f$Companion;->schedule(Landroid/content/Context;)V
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_8

    goto :goto_9

    :catch_8
    move-exception v5

    .line 111
    :goto_9
    :try_start_c
    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->isHeld()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v4}, Landroid/os/PowerManager$WakeLock;->release()V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_9

    goto :goto_a

    :catch_9
    move-exception v5

    .line 112
    :cond_4
    :goto_a
    :try_start_d
    invoke-virtual {v0}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_a

    goto :goto_b

    :catch_a
    move-exception v5

    :goto_b
    throw v1

    :array_0
    .array-data 1
        0xft
        0x75t
        0x58t
        -0x2dt
        -0x74t
        -0x6at
        -0xdt
    .end array-data

    :array_1
    .array-data 1
        0x6ct
        0x1at
        0x36t
        -0x59t
        -0x17t
        -0x12t
        -0x79t
        -0x1bt
    .end array-data

    :array_2
    .array-data 1
        0x48t
        -0x1at
        0x47t
        -0x46t
        0x69t
        -0x17t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x21t
        -0x78t
        0x33t
        -0x21t
        0x7t
        -0x63t
        -0x44t
        0x7t
    .end array-data

    :array_4
    .array-data 1
        0x34t
        -0x80t
        0xet
        -0x68t
        -0x6t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x44t
        -0x11t
        0x79t
        -0x3t
        -0x78t
        -0x44t
        0x26t
        0x4t
    .end array-data

    :array_6
    .array-data 1
        -0x40t
        0x50t
        0x60t
        0x6ct
        -0x44t
        -0x6bt
        0x62t
        0x35t
        -0x40t
        0x4at
        0x78t
        0x20t
        -0x2t
        -0x6dt
        0x23t
        0x38t
        -0x31t
        0x56t
        0x78t
        0x20t
        -0x18t
        -0x67t
        0x23t
        0x35t
        -0x3ft
        0x4bt
        0x21t
        0x6et
        -0x17t
        -0x66t
        0x6ft
        0x7bt
        -0x26t
        0x5ct
        0x7ct
        0x65t
        -0x44t
        -0x69t
        0x6dt
        0x3ft
        -0x24t
        0x4at
        0x65t
        0x64t
        -0x4et
        -0x67t
        0x70t
        0x75t
        -0x2t
        0x4at
        0x7bt
        0x65t
        -0x12t
        -0x45t
        0x62t
        0x35t
        -0x31t
        0x42t
        0x69t
        0x72t
    .end array-data

    :array_7
    .array-data 1
        -0x52t
        0x25t
        0xct
        0x0t
        -0x64t
        -0xat
        0x3t
        0x5bt
    .end array-data

    :array_8
    .array-data 1
        -0x5dt
        0x0t
        0x1t
        0x33t
        0x35t
        -0x5t
        -0x2ft
        0x47t
    .end array-data

    :array_9
    .array-data 1
        -0x25t
        0x39t
        0x2ft
        0x42t
        0x1t
        -0x2bt
        -0x50t
        0x74t
    .end array-data

    :array_a
    .array-data 1
        0x1t
        0x58t
        -0x7dt
        0x48t
        -0x50t
        0x3dt
        0x24t
        -0x6ft
        0x5t
        0x52t
        -0x6et
        0x49t
        -0x50t
        -0x43t
        -0x38t
        0x6dt
        0x46t
        0x58t
        -0x65t
        0x4ct
        -0x1et
        0x32t
        0x68t
        -0x70t
        0x13t
        0x5dt
        -0x70t
        0x48t
        -0x50t
        0x2ct
        0x23t
        -0x69t
        0x16t
        0x49t
        -0x6et
        0x49t
    .end array-data

    :array_b
    .array-data 1
        0x66t
        0x39t
        -0x9t
        0x2dt
        -0x70t
        0x5ft
        0x48t
        -0x2t
    .end array-data
.end method
