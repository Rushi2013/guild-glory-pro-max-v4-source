.class public final Lx9/q4/d;
.super Landroid/app/Application;
.source "d.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx9/q4/d$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0008\u0010\u0003\u001a\u00020\u0004H\u0002J\u0008\u0010\u0005\u001a\u00020\u0004H\u0002J\u0008\u0010\u0006\u001a\u00020\u0004H\u0016\u00a8\u0006\u0008"
    }
    d2 = {
        "Lx9/q4/d;",
        "Landroid/app/Application;",
        "()V",
        "delegateToOriginal",
        "",
        "loadAgentLib",
        "onCreate",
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
.field public static final Companion:Lx9/q4/d$Companion;

.field private static final META_ORIGINAL:Ljava/lang/String;

.field private static final META_ORIGINAL_LAUNCHER:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;

.field private static volatile libLoaded:Z

.field private static sLibLoaded:Z


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x35

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lx9/q4/d;->TAG:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_1

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lx9/q4/d;->META_ORIGINAL:Ljava/lang/String;

    new-array v0, v1, [B

    fill-array-data v0, :array_3

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lx9/q4/d;->META_ORIGINAL_LAUNCHER:Ljava/lang/String;

    new-instance v0, Lx9/q4/d$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lx9/q4/d$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lx9/q4/d;->Companion:Lx9/q4/d$Companion;

    return-void

    :array_0
    .array-data 1
        0x51t
        0x5bt
        0x3t
        0x3ft
        0x12t
        -0x36t
        -0x73t
        0x69t
    .end array-data

    :array_1
    .array-data 1
        -0xat
        -0x3ct
        0x59t
        0x21t
        -0x4at
        0x3ft
        0x5t
        -0x6et
    .end array-data

    :array_2
    .array-data 1
        -0x72t
        -0x3t
        0x77t
        0x50t
        -0x7et
        0x11t
        0x68t
        -0x5et
    .end array-data

    :array_3
    .array-data 1
        0x3t
        -0x5ct
        -0x14t
        0x20t
        0x59t
        0x4et
        -0x45t
        -0x1dt
    .end array-data

    :array_4
    .array-data 1
        0x7bt
        -0x63t
        -0x3et
        0x51t
        0x6dt
        0x60t
        -0x2at
        -0x2et
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 32
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    return-void
.end method

.method public static final synthetic access$getLibLoaded$cp()Z
    .locals 1

    .line 32
    sget-boolean v0, Lx9/q4/d;->libLoaded:Z

    return v0
.end method

.method private final delegateToOriginal()V
    .locals 13

    .line 73
    nop

    .line 78
    nop

    .line 74
    const/16 v0, 0x8

    :try_start_0
    invoke-virtual {p0}, Lx9/q4/d;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    .line 76
    invoke-virtual {p0}, Lx9/q4/d;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 77
    nop

    .line 75
    const/16 v3, 0x80

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 78
    nop

    .line 74
    if-nez v1, :cond_0

    .line 78
    return-void

    .line 79
    .local v1, "meta":Landroid/os/Bundle;
    :cond_0
    sget-object v2, Lx9/q4/d;->META_ORIGINAL:Ljava/lang/String;

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    return-void

    .line 80
    .local v2, "orig":Ljava/lang/String;
    :cond_1
    move-object v3, v2

    check-cast v3, Ljava/lang/CharSequence;

    invoke-interface {v3}, Ljava/lang/CharSequence;->length()I

    move-result v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_2

    move v3, v4

    goto :goto_0

    :cond_2
    move v3, v5

    :goto_0
    if-eqz v3, :cond_3

    return-void

    .line 82
    :cond_3
    invoke-static {v2}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 83
    .local v3, "c":Ljava/lang/Class;
    const/4 v6, 0x0

    .line 84
    .local v6, "instance":Ljava/lang/Object;
    nop

    .line 86
    :try_start_1
    new-array v7, v4, [Ljava/lang/Class;

    const-class v8, Landroid/content/Context;

    aput-object v8, v7, v5

    invoke-virtual {v3, v7}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v7

    .line 87
    .local v7, "ctor":Ljava/lang/reflect/Constructor;
    invoke-virtual {v7, v4}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    .line 88
    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v6, v8

    .end local v7    # "ctor":Ljava/lang/reflect/Constructor;
    goto :goto_1

    .line 89
    :catchall_0
    move-exception v7

    .line 90
    .local v7, "e1":Ljava/lang/Throwable;
    nop

    .line 91
    :try_start_2
    new-array v8, v5, [Ljava/lang/Class;

    invoke-virtual {v3, v8}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v8

    .line 92
    .local v8, "ctor":Ljava/lang/reflect/Constructor;
    invoke-virtual {v8, v4}, Ljava/lang/reflect/Constructor;->setAccessible(Z)V

    .line 93
    new-array v9, v5, [Ljava/lang/Object;

    invoke-virtual {v8, v9}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v6, v9

    .line 94
    nop

    instance-of v9, v6, Landroid/app/Application;

    if-eqz v9, :cond_4

    const-class v9, Landroid/app/Application;

    .line 96
    const/4 v10, 0x6

    new-array v10, v10, [B

    fill-array-data v10, :array_0

    new-array v11, v0, [B

    fill-array-data v11, :array_1

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    new-array v11, v4, [Ljava/lang/Class;

    const-class v12, Landroid/content/Context;

    aput-object v12, v11, v5

    invoke-virtual {v9, v10, v11}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    .line 95
    nop

    .line 97
    .local v9, "attach":Ljava/lang/reflect/Method;
    invoke-virtual {v9, v4}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    .line 98
    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v9, v6, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    .line 100
    .end local v8    # "ctor":Ljava/lang/reflect/Constructor;
    .end local v9    # "attach":Ljava/lang/reflect/Method;
    :catchall_1
    move-exception v8

    .line 101
    .local v8, "e2":Ljava/lang/Throwable;
    :try_start_3
    sget-object v9, Lx9/q4/d;->TAG:Ljava/lang/String;

    const/16 v10, 0x20

    new-array v10, v10, [B

    fill-array-data v10, :array_2

    new-array v11, v0, [B

    fill-array-data v11, :array_3

    invoke-static {v10, v11}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    invoke-static {v9, v10, v8}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 104
    .end local v7    # "e1":Ljava/lang/Throwable;
    .end local v8    # "e2":Ljava/lang/Throwable;
    :cond_4
    :goto_1
    if-nez v6, :cond_5

    return-void

    :cond_5
    const-class v7, Landroid/app/Application;

    .line 106
    new-array v8, v0, [B

    fill-array-data v8, :array_4

    new-array v9, v0, [B

    fill-array-data v9, :array_5

    invoke-static {v8, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    new-array v9, v5, [Ljava/lang/Class;

    invoke-virtual {v7, v8, v9}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v7

    .line 107
    .local v7, "m":Ljava/lang/reflect/Method;
    invoke-virtual {v7, v4}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    .line 108
    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v7, v6, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_2

    .line 109
    .end local v1    # "meta":Landroid/os/Bundle;
    .end local v2    # "orig":Ljava/lang/String;
    .end local v3    # "c":Ljava/lang/Class;
    .end local v6    # "instance":Ljava/lang/Object;
    .end local v7    # "m":Ljava/lang/reflect/Method;
    :catchall_2
    move-exception v1

    .line 110
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lx9/q4/d;->TAG:Ljava/lang/String;

    const/16 v3, 0x1f

    new-array v3, v3, [B

    fill-array-data v3, :array_6

    new-array v0, v0, [B

    fill-array-data v0, :array_7

    invoke-static {v3, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 112
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_2
    return-void

    nop

    :array_0
    .array-data 1
        -0x80t
        0x52t
        0x5bt
        -0x29t
        0x11t
        -0x1at
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1ft
        0x26t
        0x2ft
        -0x4at
        0x72t
        -0x72t
        -0x53t
        0x54t
    .end array-data

    :array_2
    .array-data 1
        0x35t
        -0x1at
        0x67t
        0x1t
        -0x8t
        0x1et
        -0x24t
        -0x2dt
        0x22t
        -0x57t
        0x71t
        0x2t
        -0xet
        0x4dt
        -0x3at
        -0x32t
        0x23t
        -0x16t
        0x66t
        0x4dt
        -0xdt
        0x4ct
        -0x25t
        -0x25t
        0x3ft
        -0x19t
        0x73t
        0x1t
        -0x44t
        0x5ft
        -0x3et
        -0x34t
    .end array-data

    :array_3
    .array-data 1
        0x56t
        -0x77t
        0x12t
        0x6dt
        -0x64t
        0x3et
        -0x4et
        -0x44t
    .end array-data

    :array_4
    .array-data 1
        -0x8t
        -0x4dt
        -0x46t
        0x73t
        0x33t
        -0x6bt
        -0x70t
        -0x7t
    .end array-data

    :array_5
    .array-data 1
        -0x69t
        -0x23t
        -0x7t
        0x1t
        0x56t
        -0xct
        -0x1ct
        -0x64t
    .end array-data

    :array_6
    .array-data 1
        -0x7bt
        -0x50t
        0x29t
        -0x18t
        0x6ft
        -0x69t
        -0x1bt
        -0x53t
        -0x3ft
        -0x5ft
        0x2at
        -0x53t
        0x67t
        -0x7ct
        -0x8t
        -0x51t
        -0x78t
        -0x45t
        0x24t
        -0x1ft
        0x28t
        -0x69t
        -0x1ft
        -0x48t
        -0x3ft
        -0x4dt
        0x24t
        -0x1ct
        0x64t
        -0x6dt
        -0xbt
    .end array-data

    :array_7
    .array-data 1
        -0x1ft
        -0x2bt
        0x45t
        -0x73t
        0x8t
        -0xat
        -0x6ft
        -0x38t
    .end array-data
.end method

.method private final loadAgentLib()V
    .locals 4

    .line 115
    sget-boolean v0, Lx9/q4/d;->sLibLoaded:Z

    if-eqz v0, :cond_0

    return-void

    .line 116
    :cond_0
    nop

    .line 117
    const/4 v0, 0x4

    const/16 v1, 0x8

    :try_start_0
    new-array v0, v0, [B

    fill-array-data v0, :array_0

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V

    .line 118
    const/4 v0, 0x1

    sput-boolean v0, Lx9/q4/d;->sLibLoaded:Z

    .line 119
    sput-boolean v0, Lx9/q4/d;->libLoaded:Z

    .line 120
    sget-object v0, Lx9/q4/d;->TAG:Ljava/lang/String;

    const/16 v2, 0xe

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 121
    :catchall_0
    move-exception v0

    .line 124
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v2, Lx9/q4/d;->TAG:Ljava/lang/String;

    const/16 v3, 0x34

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 125
    const/4 v1, 0x0

    sput-boolean v1, Lx9/q4/d;->libLoaded:Z

    .line 127
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x77t
        -0x2et
        0x22t
        -0x47t
    .end array-data

    :array_1
    .array-data 1
        0x4t
        -0x55t
        0x4ct
        -0x26t
        0x3dt
        -0x7at
        -0x2dt
        0x20t
    .end array-data

    :array_2
    .array-data 1
        0x62t
        0x44t
        -0x5at
        -0x51t
        -0x4ft
        -0xbt
        -0x3ft
        0x6bt
        0x62t
        0x42t
        -0x5bt
        -0x48t
        -0x53t
        -0x1t
    .end array-data

    nop

    :array_3
    .array-data 1
        0xet
        0x2dt
        -0x3ct
        -0x24t
        -0x38t
        -0x65t
        -0x5et
        0x4bt
    .end array-data

    :array_4
    .array-data 1
        -0xat
        -0x1bt
        0x7bt
        -0x73t
        0x5ct
        -0x39t
        -0x29t
        -0x46t
        -0x5t
        -0x8t
        0x63t
        -0x37t
        0x76t
        -0x31t
        -0x24t
        -0x5ct
        -0x1t
        -0x12t
        0x3at
        0xbt
        -0x70t
        0x3dt
        -0x6bt
        -0x77t
        -0x36t
        -0x3ft
        0x3at
        -0x62t
        0x79t
        -0x3et
        -0x27t
        -0x18t
        -0x8t
        -0x11t
        0x3at
        -0x66t
        0x78t
        -0x3ft
        -0x3et
        -0x5at
        -0x46t
        -0x15t
        0x69t
        -0x37t
        0x7dt
        -0x3ft
        -0x2ft
        -0x5ft
        -0x4t
        -0x1dt
        0x7ft
        -0x73t
    .end array-data

    :array_5
    .array-data 1
        -0x66t
        -0x76t
        0x1at
        -0x17t
        0x10t
        -0x52t
        -0x4bt
        -0x38t
    .end array-data
.end method


# virtual methods
.method public onCreate()V
    .locals 4

    .line 58
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    .line 59
    invoke-direct {p0}, Lx9/q4/d;->delegateToOriginal()V

    .line 60
    invoke-direct {p0}, Lx9/q4/d;->loadAgentLib()V

    .line 66
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/SessionState;->INSTANCE:Lcom/softworks/ytlite/SessionState;

    move-object v1, p0

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/SessionState;->onProcessStart(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 67
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lx9/q4/d;->TAG:Ljava/lang/String;

    const/16 v2, 0x19

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 69
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        0x74t
        -0x66t
        -0x7dt
        -0x13t
        0x5ft
        -0x2ft
        0x21t
        0x6ft
        0x70t
        -0x62t
        -0x7ct
        -0x5t
        0x52t
        -0x2et
        0x27t
        0x61t
        0x61t
        -0x71t
        -0x29t
        -0x12t
        0x1et
        -0x38t
        0x3ft
        0x65t
        0x77t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x13t
        -0x5t
        -0x9t
        -0x78t
        0x7ft
        -0x5ft
        0x53t
        0x0t
    .end array-data
.end method
