.class public final Lcom/softworks/ytlite/SyncApplication;
.super Landroid/app/Application;
.source "SyncApplication.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0008\u0010\u0003\u001a\u00020\u0004H\u0002J\u0008\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\u0006"
    }
    d2 = {
        "Lcom/softworks/ytlite/SyncApplication;",
        "Landroid/app/Application;",
        "()V",
        "createNotificationChannel",
        "",
        "onCreate",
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
.method public constructor <init>()V
    .locals 0

    .line 17
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method

.method private final createNotificationChannel()V
    .locals 7

    .line 29
    nop

    .line 30
    new-instance v0, Landroid/app/NotificationChannel;

    .line 31
    const/16 v1, 0xc

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v4, v3, [B

    fill-array-data v4, :array_1

    invoke-static {v2, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    .line 32
    const/4 v4, 0x4

    new-array v4, v4, [B

    fill-array-data v4, :array_2

    new-array v5, v3, [B

    fill-array-data v5, :array_3

    invoke-static {v4, v5}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    .line 33
    nop

    .line 30
    const/4 v5, 0x3

    invoke-direct {v0, v2, v4, v5}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 34
    move-object v2, v0

    .local v2, "$this$createNotificationChannel_u24lambda_u240":Landroid/app/NotificationChannel;
    const/4 v4, 0x0

    .line 35
    .local v4, "$i$a$-apply-SyncApplication$createNotificationChannel$channel$1":I
    const/16 v5, 0xf

    new-array v5, v5, [B

    fill-array-data v5, :array_4

    new-array v6, v3, [B

    fill-array-data v6, :array_5

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/app/NotificationChannel;->setDescription(Ljava/lang/String;)V

    .line 36
    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Landroid/app/NotificationChannel;->setShowBadge(Z)V

    .line 37
    const/4 v5, 0x0

    invoke-virtual {v2, v5, v5}, Landroid/app/NotificationChannel;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)V

    .line 38
    nop

    .line 34
    .end local v2    # "$this$createNotificationChannel_u24lambda_u240":Landroid/app/NotificationChannel;
    .end local v4    # "$i$a$-apply-SyncApplication$createNotificationChannel$channel$1":I
    nop

    .line 30
    nop

    .line 39
    .local v0, "channel":Landroid/app/NotificationChannel;
    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v2, v3, [B

    fill-array-data v2, :array_7

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Lcom/softworks/ytlite/SyncApplication;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const/16 v2, 0x44

    new-array v2, v2, [B

    fill-array-data v2, :array_8

    new-array v3, v3, [B

    fill-array-data v3, :array_9

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Landroid/app/NotificationManager;

    .line 40
    invoke-virtual {v1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    .line 42
    .end local v0    # "channel":Landroid/app/NotificationChannel;
    return-void

    :array_0
    .array-data 1
        0x56t
        -0x69t
        0x7et
        -0x54t
        0x19t
        -0x3ft
        -0x5dt
        0x75t
        0x4bt
        -0x80t
        0x75t
        -0x5dt
    .end array-data

    :array_1
    .array-data 1
        0x25t
        -0x12t
        0x10t
        -0x31t
        0x46t
        -0x5et
        -0x35t
        0x14t
    .end array-data

    :array_2
    .array-data 1
        0x27t
        -0x16t
        -0xat
        0x13t
    .end array-data

    :array_3
    .array-data 1
        0x74t
        -0x6dt
        -0x68t
        0x70t
        -0x2at
        0x5bt
        0x51t
        -0x31t
    .end array-data

    :array_4
    .array-data 1
        0x71t
        -0x7bt
        0x4ct
        0x7dt
        -0x5bt
        -0x5et
        -0x3t
        -0x7dt
        0x5dt
        -0x80t
        0xft
        0x65t
        -0x45t
        -0x42t
        -0xft
    .end array-data

    :array_5
    .array-data 1
        0x33t
        -0x1ct
        0x2ft
        0x16t
        -0x3et
        -0x30t
        -0x6et
        -0xat
    .end array-data

    :array_6
    .array-data 1
        -0x67t
        -0x15t
        -0xbt
        -0x5at
        -0x60t
        0x55t
        -0x74t
        -0x5bt
        -0x7dt
        -0x13t
        -0x12t
        -0x5ft
    .end array-data

    :array_7
    .array-data 1
        -0x9t
        -0x7ct
        -0x7ft
        -0x31t
        -0x3at
        0x3ct
        -0x11t
        -0x3ct
    .end array-data

    :array_8
    .array-data 1
        -0x5ft
        -0x22t
        0x0t
        -0x7bt
        0x10t
        0x59t
        0xet
        -0x64t
        -0x5ft
        -0x3ct
        0x18t
        -0x37t
        0x52t
        0x5ft
        0x4ft
        -0x6ft
        -0x52t
        -0x28t
        0x18t
        -0x37t
        0x44t
        0x55t
        0x4ft
        -0x64t
        -0x60t
        -0x3bt
        0x41t
        -0x79t
        0x45t
        0x56t
        0x3t
        -0x2et
        -0x45t
        -0x2et
        0x1ct
        -0x74t
        0x10t
        0x5bt
        0x1t
        -0x6at
        -0x43t
        -0x3ct
        0x5t
        -0x73t
        0x1et
        0x5bt
        0x1ft
        -0x7et
        -0x1ft
        -0x1bt
        0x3t
        -0x63t
        0x59t
        0x5ct
        0x6t
        -0x6ft
        -0x52t
        -0x21t
        0x5t
        -0x7at
        0x5et
        0x77t
        0xet
        -0x64t
        -0x52t
        -0x34t
        0x9t
        -0x65t
    .end array-data

    :array_9
    .array-data 1
        -0x31t
        -0x55t
        0x6ct
        -0x17t
        0x30t
        0x3at
        0x6ft
        -0xet
    .end array-data
.end method


# virtual methods
.method public onCreate()V
    .locals 1

    .line 20
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 21
    :try_start_0
    invoke-direct {p0}, Lcom/softworks/ytlite/SyncApplication;->createNotificationChannel()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 22
    :goto_0
    return-void
.end method
