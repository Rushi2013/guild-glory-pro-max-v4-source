.class public final Lcom/softworks/ytlite/g;
.super Landroid/content/BroadcastReceiver;
.source "g.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/g$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0005\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0008H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u00a8\u0006\u000b"
    }
    d2 = {
        "Lcom/softworks/ytlite/g;",
        "Landroid/content/BroadcastReceiver;",
        "()V",
        "onReceive",
        "",
        "context",
        "Landroid/content/Context;",
        "intent",
        "Landroid/content/Intent;",
        "startServiceAndScheduleAlarm",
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
.field public static final Companion:Lcom/softworks/ytlite/g$Companion;

.field private static final TAG:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/4 v2, 0x4

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/g$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/g$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/g;->Companion:Lcom/softworks/ytlite/g$Companion;

    return-void

    nop

    :array_0
    .array-data 1
        0x63t
        -0x27t
        -0x10t
        0x47t
        -0x3t
        -0x4et
        0x9t
        0x11t
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 24
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method

.method private final startServiceAndScheduleAlarm(Landroid/content/Context;)V
    .locals 8
    .param p1, "context"    # Landroid/content/Context;

    .line 55
    nop

    .line 56
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/SessionState;->INSTANCE:Lcom/softworks/ytlite/SessionState;

    invoke-virtual {v0, p1}, Lcom/softworks/ytlite/SessionState;->ensureActive(Landroid/content/Context;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 57
    :catchall_0
    move-exception v0

    .local v0, "_":Ljava/lang/Throwable;
    const/4 v1, 0x0

    move v0, v1

    .line 55
    .end local v0    # "_":Ljava/lang/Throwable;
    :goto_0
    nop

    .line 58
    .local v0, "gateOk":Z
    const/16 v1, 0x8

    if-eqz v0, :cond_0

    .line 59
    new-instance v2, Landroid/content/Intent;

    const-class v3, Lcom/softworks/ytlite/e;

    invoke-direct {v2, p1, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 60
    .local v2, "serviceIntent":Landroid/content/Intent;
    nop

    .line 61
    nop

    .line 62
    :try_start_1
    invoke-virtual {p1, v2}, Landroid/content/Context;->startForegroundService(Landroid/content/Intent;)Landroid/content/ComponentName;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    .line 66
    :catch_0
    move-exception v3

    .line 70
    .local v3, "e":Ljava/lang/Exception;
    sget-object v4, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "startForegroundService failed: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 73
    .end local v2    # "serviceIntent":Landroid/content/Intent;
    .end local v3    # "e":Ljava/lang/Exception;
    :cond_0
    sget-object v2, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    const/16 v3, 0x32

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    new-array v4, v1, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 75
    :goto_1
    :try_start_2
    sget-object v2, Lcom/softworks/ytlite/f;->Companion:Lcom/softworks/ytlite/f$Companion;

    invoke-virtual {v2, p1}, Lcom/softworks/ytlite/f$Companion;->schedule(Landroid/content/Context;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_2

    :catch_1
    move-exception v2

    .line 76
    :goto_2
    sget-object v2, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    const/16 v3, 0x21

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 77
    return-void

    nop

    :array_0
    .array-data 1
        0x7dt
        0x15t
        -0x6ct
        0x59t
        -0x77t
        0x4ft
        0x5dt
        0x5dt
        0x79t
        0x1ft
        -0x7bt
        0x58t
        -0x77t
        -0x31t
        -0x4ft
        -0x5ft
        0x3at
        0x16t
        -0x71t
        0x53t
        -0x23t
        0x2t
        0x44t
        0x5ct
        0x76t
        0x1bt
        -0x7dt
        0x57t
        -0x77t
        0x5et
        0x54t
        0x40t
        0x6ct
        0x1dt
        -0x7dt
        0x59t
        -0x77t
        0x5et
        0x45t
        0x53t
        0x68t
        0x0t
        -0x40t
        0x4ft
        -0x3et
        0x44t
        0x41t
        0x42t
        0x7ft
        0x10t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x1at
        0x74t
        -0x20t
        0x3ct
        -0x57t
        0x2dt
        0x31t
        0x32t
    .end array-data

    :array_2
    .array-data 1
        0x70t
        -0x57t
        -0x80t
        0x2dt
        0x15t
        0x13t
        -0xbt
        -0x5at
        0x75t
        -0x4ct
        -0x7et
        0x3at
        0x20t
        0x2et
        -0xct
        -0x79t
        0x60t
        -0x4bt
        -0x7ct
        0x3bt
        0x14t
        0x2ct
        -0xbt
        -0x6bt
        0x6ft
        -0x44t
        -0x6dt
        0x32t
        0x41t
        0x24t
        -0x1t
        -0x46t
        0x66t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x3t
        -0x23t
        -0x1ft
        0x5ft
        0x61t
        0x40t
        -0x70t
        -0x2ct
    .end array-data
.end method


# virtual methods
.method public onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 4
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

    .line 31
    invoke-virtual {p2}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 33
    .local v0, "action":Ljava/lang/String;
    :cond_0
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v2

    sparse-switch v2, :sswitch_data_0

    :cond_1
    :goto_0
    goto/16 :goto_1

    :sswitch_0
    const/16 v2, 0x22

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v1, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    .line 41
    :cond_2
    sget-object v2, Lcom/softworks/ytlite/e;->Companion:Lcom/softworks/ytlite/e$Companion;

    invoke-virtual {v2}, Lcom/softworks/ytlite/e$Companion;->isRunning()Z

    move-result v2

    const/16 v3, 0x2e

    if-nez v2, :cond_3

    .line 42
    sget-object v2, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    new-array v3, v3, [B

    fill-array-data v3, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 43
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/g;->startServiceAndScheduleAlarm(Landroid/content/Context;)V

    goto :goto_1

    .line 45
    :cond_3
    sget-object v2, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    new-array v3, v3, [B

    fill-array-data v3, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    .line 33
    :sswitch_1
    const/16 v2, 0x24

    new-array v2, v2, [B

    fill-array-data v2, :array_a

    new-array v3, v1, [B

    fill-array-data v3, :array_b

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_0

    :sswitch_2
    const/16 v2, 0x27

    new-array v2, v2, [B

    fill-array-data v2, :array_c

    new-array v3, v1, [B

    fill-array-data v3, :array_d

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 36
    :cond_4
    sget-object v2, Lcom/softworks/ytlite/g;->TAG:Ljava/lang/String;

    const/16 v3, 0x1d

    new-array v3, v3, [B

    fill-array-data v3, :array_e

    new-array v1, v1, [B

    fill-array-data v1, :array_f

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 37
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/g;->startServiceAndScheduleAlarm(Landroid/content/Context;)V

    .line 49
    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        -0x6a8ae6a1 -> :sswitch_2
        0x2f94f923 -> :sswitch_1
        0x311a1d6c -> :sswitch_0
    .end sparse-switch

    :array_0
    .array-data 1
        -0x64t
        0x10t
        0x44t
        0x76t
        0x4ct
        -0x2ft
        -0x30t
    .end array-data

    :array_1
    .array-data 1
        -0x1t
        0x7ft
        0x2at
        0x2t
        0x29t
        -0x57t
        -0x5ct
        0x5ct
    .end array-data

    :array_2
    .array-data 1
        0x58t
        -0x4ft
        -0x39t
        0x7bt
        -0x48t
        0x69t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x31t
        -0x21t
        -0x4dt
        0x1et
        -0x2at
        0x1dt
        0x56t
        0x14t
    .end array-data

    :array_4
    .array-data 1
        -0x40t
        -0x23t
        -0x11t
        0x14t
        0x3et
        0xat
        0x1dt
        0x1dt
        -0x38t
        -0x23t
        -0x1t
        0x3t
        0x3ft
        0x17t
        0x57t
        0x52t
        -0x3et
        -0x39t
        -0x1et
        0x9t
        0x3ft
        0x4dt
        0x2ct
        0x60t
        -0x1ct
        -0x1ft
        -0x2ct
        0x36t
        0x3t
        0x26t
        0x2at
        0x76t
        -0x11t
        -0x19t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x5ft
        -0x4dt
        -0x75t
        0x66t
        0x51t
        0x63t
        0x79t
        0x33t
    .end array-data

    :array_6
    .array-data 1
        -0x49t
        0x1bt
        -0x78t
        -0xat
        0x22t
        0x69t
        0x1bt
        0x31t
        -0x4ft
        0xdt
        -0x7dt
        -0x10t
        0x5dt
        -0x25t
        -0x37t
        -0x19t
        -0x3et
        0x3bt
        -0x58t
        -0x2at
        0xbt
        0x50t
        0x2at
        0x11t
        -0x3et
        0x26t
        -0x5et
        -0x30t
        0x5dt
        0x4bt
        0x3ct
        0x1at
        -0x74t
        0x21t
        -0x5dt
        -0x3dt
        0x51t
        0x19t
        0x3at
        0x0t
        -0x7dt
        0x3at
        -0x47t
        -0x33t
        0x13t
        0x5et
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x1et
        0x48t
        -0x33t
        -0x5ct
        0x7dt
        0x39t
        0x49t
        0x74t
    .end array-data

    :array_8
    .array-data 1
        -0x6t
        0x42t
        -0x78t
        -0x2ft
        -0xft
        0x41t
        0x7at
        0x18t
        -0x4t
        0x54t
        -0x7dt
        -0x29t
        -0x72t
        -0xdt
        -0x58t
        -0x32t
        -0x71t
        0x62t
        -0x58t
        -0xft
        -0x28t
        0x78t
        0x4bt
        0x38t
        -0x71t
        0x70t
        -0x5ft
        -0xft
        -0x35t
        0x70t
        0x4ct
        0x24t
        -0x71t
        0x63t
        -0x48t
        -0x13t
        -0x40t
        0x78t
        0x46t
        0x3at
        -0x7dt
        0x31t
        -0x42t
        -0x18t
        -0x39t
        0x61t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x51t
        0x11t
        -0x33t
        -0x7dt
        -0x52t
        0x11t
        0x28t
        0x5dt
    .end array-data

    :array_a
    .array-data 1
        0x43t
        0x74t
        -0x4dt
        -0x3dt
        0x12t
        -0x19t
        -0x79t
        -0x14t
        0x4bt
        0x74t
        -0x5dt
        -0x2ct
        0x13t
        -0x6t
        -0x33t
        -0x5dt
        0x41t
        0x6et
        -0x42t
        -0x22t
        0x13t
        -0x60t
        -0x5ft
        -0x73t
        0x6dt
        0x4et
        -0x78t
        -0xet
        0x32t
        -0x3dt
        -0x4dt
        -0x72t
        0x67t
        0x4et
        -0x6et
        -0xbt
    .end array-data

    :array_b
    .array-data 1
        0x22t
        0x1at
        -0x29t
        -0x4ft
        0x7dt
        -0x72t
        -0x1dt
        -0x3et
    .end array-data

    :array_c
    .array-data 1
        -0x15t
        -0x6ft
        -0x18t
        0x2t
        0x5ct
        0x6ft
        0x6ct
        0x76t
        -0x1dt
        -0x6ft
        -0x8t
        0x15t
        0x5dt
        0x72t
        0x26t
        0x39t
        -0x17t
        -0x75t
        -0x1bt
        0x1ft
        0x5dt
        0x28t
        0x59t
        0xdt
        -0x3dt
        -0x44t
        -0x39t
        0x32t
        0x7ct
        0x49t
        0x5ct
        0x7t
        -0x26t
        -0x50t
        -0x25t
        0x35t
        0x61t
        0x49t
        0x46t
    .end array-data

    :array_d
    .array-data 1
        -0x76t
        -0x1t
        -0x74t
        0x70t
        0x33t
        0x6t
        0x8t
        0x58t
    .end array-data

    :array_e
    .array-data 1
        -0x18t
        0x1ct
        -0x47t
        0x9t
        -0x44t
        -0x1ft
        -0x1at
        -0x1ft
        -0x26t
        0x1ft
        -0x4dt
        0x9t
        -0x7t
        -0x1at
        -0x57t
        0x6et
        0x2at
        -0x20t
        -0xat
        0xet
        -0x18t
        -0x1dt
        -0x5t
        -0x8t
        -0x3dt
        0x1dt
        -0x4ft
        0x5dt
        -0x7t
    .end array-data

    nop

    :array_f
    .array-data 1
        -0x56t
        0x73t
        -0x2at
        0x7dt
        -0x64t
        -0x7et
        -0x77t
        -0x74t
    .end array-data
.end method
