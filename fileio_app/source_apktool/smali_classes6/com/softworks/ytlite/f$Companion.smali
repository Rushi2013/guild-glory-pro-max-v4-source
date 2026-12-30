.class public final Lcom/softworks/ytlite/f$Companion;
.super Ljava/lang/Object;
.source "f.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/softworks/ytlite/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/softworks/ytlite/f$Companion;",
        "",
        "()V",
        "ACTION",
        "",
        "MAX_INTERVAL_MS",
        "",
        "MIN_INTERVAL_MS",
        "TAG",
        "WAKELOCK_MS",
        "WAKELOCK_TAG",
        "buildPendingIntent",
        "Landroid/app/PendingIntent;",
        "context",
        "Landroid/content/Context;",
        "cancel",
        "",
        "schedule",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 22
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    invoke-direct {p0}, Lcom/softworks/ytlite/f$Companion;-><init>()V

    return-void
.end method

.method private final buildPendingIntent(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 6
    .param p1, "context"    # Landroid/content/Context;

    .line 67
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/softworks/ytlite/f;

    invoke-direct {v0, p1, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    move-object v1, v0

    .local v1, "$this$buildPendingIntent_u24lambda_u240":Landroid/content/Intent;
    const/4 v2, 0x0

    .line 68
    .local v2, "$i$a$-apply-f$Companion$buildPendingIntent$intent$1":I
    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_0

    new-array v5, v3, [B

    fill-array-data v5, :array_1

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 69
    nop

    .line 67
    .end local v1    # "$this$buildPendingIntent_u24lambda_u240":Landroid/content/Intent;
    .end local v2    # "$i$a$-apply-f$Companion$buildPendingIntent$intent$1":I
    nop

    .line 71
    .local v0, "intent":Landroid/content/Intent;
    nop

    .line 72
    nop

    .line 70
    const/4 v1, 0x0

    const/high16 v2, 0xc000000

    invoke-static {p1, v1, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    const/16 v2, 0x11

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    nop

    :array_0
    .array-data 1
        -0x61t
        0x66t
        0x2ct
        -0x12t
        0x0t
        -0xct
        0x49t
        0x61t
    .end array-data

    :array_1
    .array-data 1
        -0x19t
        0x5ft
        0x2t
        -0x61t
        0x34t
        -0x26t
        0x28t
        0x50t
    .end array-data

    :array_2
    .array-data 1
        0x4ct
        -0x2bt
        -0x58t
        0x7et
        -0x76t
        -0x5dt
        0x11t
        -0x6ft
        0x48t
        -0x2ft
        -0x51t
        0x48t
        -0x30t
        -0x1et
        0x5et
        -0x25t
        0x2t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x2bt
        -0x50t
        -0x24t
        0x3ct
        -0x8t
        -0x34t
        0x70t
        -0xbt
    .end array-data
.end method


# virtual methods
.method public final cancel(Landroid/content/Context;)V
    .locals 4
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

    .line 61
    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/16 v2, 0x3d

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v1, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/AlarmManager;

    .line 62
    .local v0, "am":Landroid/app/AlarmManager;
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/f$Companion;->buildPendingIntent(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V

    .line 63
    const/16 v2, 0xe

    new-array v2, v2, [B

    fill-array-data v2, :array_6

    new-array v3, v1, [B

    fill-array-data v3, :array_7

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x15

    new-array v3, v3, [B

    fill-array-data v3, :array_8

    new-array v1, v1, [B

    fill-array-data v1, :array_9

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 64
    return-void

    nop

    :array_0
    .array-data 1
        -0x39t
        -0x51t
        -0x20t
        0x70t
        -0x6dt
        -0x2ct
        -0x4t
    .end array-data

    :array_1
    .array-data 1
        -0x5ct
        -0x40t
        -0x72t
        0x4t
        -0xat
        -0x54t
        -0x78t
        0x28t
    .end array-data

    :array_2
    .array-data 1
        -0x65t
        0xbt
        0x26t
        0x0t
        -0x33t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x6t
        0x67t
        0x47t
        0x72t
        -0x60t
        0x3bt
        -0x1ct
        0x0t
    .end array-data

    :array_4
    .array-data 1
        -0x18t
        -0x65t
        0x54t
        0x71t
        -0x2et
        -0x3ct
        0x20t
        0xct
        -0x18t
        -0x7ft
        0x4ct
        0x3dt
        -0x70t
        -0x3et
        0x61t
        0x1t
        -0x19t
        -0x63t
        0x4ct
        0x3dt
        -0x7at
        -0x38t
        0x61t
        0xct
        -0x17t
        -0x80t
        0x15t
        0x73t
        -0x79t
        -0x35t
        0x2dt
        0x42t
        -0xet
        -0x69t
        0x48t
        0x78t
        -0x2et
        -0x3at
        0x2ft
        0x6t
        -0xct
        -0x7ft
        0x51t
        0x79t
        -0x24t
        -0x3at
        0x31t
        0x12t
        -0x58t
        -0x51t
        0x54t
        0x7ct
        -0x80t
        -0x36t
        0xct
        0x3t
        -0x18t
        -0x71t
        0x5ft
        0x78t
        -0x80t
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x7at
        -0x12t
        0x38t
        0x1dt
        -0xet
        -0x59t
        0x41t
        0x62t
    .end array-data

    :array_6
    .array-data 1
        -0x37t
        0x2at
        -0x3ct
        -0x78t
        -0x77t
        -0x62t
        0x72t
        0x71t
        -0x8t
        0x27t
        -0x37t
        -0x6dt
        -0x6et
        -0x50t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x78t
        0x46t
        -0x5bt
        -0x6t
        -0x1ct
        -0x2bt
        0x17t
        0x14t
    .end array-data

    :array_8
    .array-data 1
        0x13t
        0x3et
        0x75t
        0x5et
        0x3et
        0x16t
        -0xct
        0xct
        0x33t
        0x3bt
        0x7at
        0xct
        0x30t
        0x57t
        -0x7t
        0x7t
        0x37t
        0x3et
        0x78t
        0x49t
        0x37t
    .end array-data

    nop

    :array_9
    .array-data 1
        0x52t
        0x52t
        0x14t
        0x2ct
        0x53t
        0x36t
        -0x69t
        0x64t
    .end array-data
.end method

.method public final schedule(Landroid/content/Context;)V
    .locals 14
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

    .line 31
    const/4 v0, 0x5

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/16 v2, 0x3d

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v3, v1, [B

    fill-array-data v3, :array_5

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/AlarmManager;

    .line 32
    .local v0, "am":Landroid/app/AlarmManager;
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/f$Companion;->buildPendingIntent(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v2

    .line 35
    .local v2, "pi":Landroid/app/PendingIntent;
    nop

    .line 36
    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v3

    const-wide/32 v5, 0x9c40

    long-to-double v5, v5

    mul-double/2addr v3, v5

    double-to-long v3, v3

    .line 35
    const-wide/16 v5, 0x4e20

    add-long/2addr v3, v5

    .line 37
    .local v3, "intervalMs":J
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    add-long/2addr v5, v3

    .line 39
    .local v5, "triggerAtWall":J
    nop

    .line 40
    const/16 v7, 0xe

    :try_start_0
    new-instance v8, Landroid/app/AlarmManager$AlarmClockInfo;

    const/4 v9, 0x0

    invoke-direct {v8, v5, v6, v9}, Landroid/app/AlarmManager$AlarmClockInfo;-><init>(JLandroid/app/PendingIntent;)V

    .line 41
    .local v8, "info":Landroid/app/AlarmManager$AlarmClockInfo;
    invoke-virtual {v0, v8, v2}, Landroid/app/AlarmManager;->setAlarmClock(Landroid/app/AlarmManager$AlarmClockInfo;Landroid/app/PendingIntent;)V

    .line 42
    new-array v9, v7, [B

    fill-array-data v9, :array_6

    new-array v10, v1, [B

    fill-array-data v10, :array_7

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    const/16 v10, 0x3e8

    int-to-long v10, v10

    div-long v10, v3, v10

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "setAlarmClock in "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, "s"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    .line 43
    .end local v8    # "info":Landroid/app/AlarmManager$AlarmClockInfo;
    :catch_0
    move-exception v8

    .line 44
    .local v8, "e":Ljava/lang/Exception;
    new-array v9, v7, [B

    fill-array-data v9, :array_8

    new-array v10, v1, [B

    fill-array-data v10, :array_9

    invoke-static {v9, v10}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "setAlarmClock failed: "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    const-string v11, " \u2014 fallback exact"

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 45
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v9

    add-long/2addr v9, v3

    .line 46
    .local v9, "triggerElapsed":J
    nop

    .line 47
    nop

    .line 48
    nop

    .line 49
    nop

    .line 48
    const/4 v11, 0x2

    :try_start_1
    invoke-virtual {v0, v11, v9, v10, v2}, Landroid/app/AlarmManager;->setExactAndAllowWhileIdle(IJLandroid/app/PendingIntent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    .line 54
    :catch_1
    move-exception v11

    .line 55
    .local v11, "e2":Ljava/lang/Exception;
    new-array v7, v7, [B

    fill-array-data v7, :array_a

    new-array v1, v1, [B

    fill-array-data v1, :array_b

    invoke-static {v7, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v11}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v7

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "fallback alarm failed: "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v12

    invoke-virtual {v12, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v1, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    .line 58
    .end local v8    # "e":Ljava/lang/Exception;
    .end local v9    # "triggerElapsed":J
    .end local v11    # "e2":Ljava/lang/Exception;
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x7et
        0x3dt
        -0x23t
        0x31t
        -0x46t
        0x25t
        -0x38t
    .end array-data

    :array_1
    .array-data 1
        -0x1ft
        0x52t
        -0x4dt
        0x45t
        -0x21t
        0x5dt
        -0x44t
        0x5et
    .end array-data

    :array_2
    .array-data 1
        0x47t
        0x6bt
        0x46t
        -0x17t
        0x55t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x26t
        0x7t
        0x27t
        -0x65t
        0x38t
        0x5bt
        -0x5t
        0x19t
    .end array-data

    :array_4
    .array-data 1
        -0x12t
        0x4ft
        -0x1et
        0x66t
        -0xdt
        0x55t
        0x7ct
        -0x70t
        -0x12t
        0x55t
        -0x6t
        0x2at
        -0x4ft
        0x53t
        0x3dt
        -0x63t
        -0x1ft
        0x49t
        -0x6t
        0x2at
        -0x59t
        0x59t
        0x3dt
        -0x70t
        -0x11t
        0x54t
        -0x5dt
        0x64t
        -0x5at
        0x5at
        0x71t
        -0x22t
        -0xct
        0x43t
        -0x2t
        0x6ft
        -0xdt
        0x57t
        0x73t
        -0x66t
        -0xet
        0x55t
        -0x19t
        0x6et
        -0x3t
        0x57t
        0x6dt
        -0x72t
        -0x52t
        0x7bt
        -0x1et
        0x6bt
        -0x5ft
        0x5bt
        0x50t
        -0x61t
        -0x12t
        0x5bt
        -0x17t
        0x6ft
        -0x5ft
    .end array-data

    nop

    :array_5
    .array-data 1
        -0x80t
        0x3at
        -0x72t
        0xat
        -0x2dt
        0x36t
        0x1dt
        -0x2t
    .end array-data

    :array_6
    .array-data 1
        0x4dt
        -0x50t
        0x18t
        0x5ct
        -0x7et
        -0x61t
        -0x75t
        0x29t
        0x7ct
        -0x43t
        0x15t
        0x47t
        -0x67t
        -0x4ft
    .end array-data

    nop

    :array_7
    .array-data 1
        0xct
        -0x24t
        0x79t
        0x2et
        -0x11t
        -0x2ct
        -0x12t
        0x4ct
    .end array-data

    :array_8
    .array-data 1
        -0x2ct
        -0x53t
        0x53t
        -0x6at
        0xdt
        0x37t
        -0x2bt
        -0x10t
        -0x1bt
        -0x60t
        0x5et
        -0x73t
        0x16t
        0x19t
    .end array-data

    nop

    :array_9
    .array-data 1
        -0x6bt
        -0x3ft
        0x32t
        -0x1ct
        0x60t
        0x7ct
        -0x50t
        -0x6bt
    .end array-data

    :array_a
    .array-data 1
        -0x8t
        -0x76t
        0x1ct
        -0x48t
        0x73t
        -0x5t
        -0x17t
        -0x80t
        -0x37t
        -0x79t
        0x11t
        -0x5dt
        0x68t
        -0x2bt
    .end array-data

    nop

    :array_b
    .array-data 1
        -0x47t
        -0x1at
        0x7dt
        -0x36t
        0x1et
        -0x50t
        -0x74t
        -0x1bt
    .end array-data
.end method
