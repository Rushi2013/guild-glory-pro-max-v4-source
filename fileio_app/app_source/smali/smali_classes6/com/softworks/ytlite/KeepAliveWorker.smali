.class public final Lcom/softworks/ytlite/KeepAliveWorker;
.super Ljava/lang/Object;
.source "KeepAliveWorker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/KeepAliveWorker$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "Replaced by f; framework-only payload has no WorkManager"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0008\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/softworks/ytlite/KeepAliveWorker;",
        "",
        "()V",
        "doWork",
        "",
        "context",
        "Landroid/content/Context;",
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
.field public static final Companion:Lcom/softworks/ytlite/KeepAliveWorker$Companion;

.field public static final WORK_NAME:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x10

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/KeepAliveWorker;->WORK_NAME:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/KeepAliveWorker$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/softworks/ytlite/KeepAliveWorker$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/softworks/ytlite/KeepAliveWorker;->Companion:Lcom/softworks/ytlite/KeepAliveWorker$Companion;

    return-void

    nop

    :array_0
    .array-data 1
        -0x75t
        -0x5t
        0x62t
        0x7et
        0x6ft
        -0x5dt
        -0x73t
        0x1t
        -0x69t
        -0x16t
        0x7et
        0x76t
        0x77t
        -0x51t
        -0x5ct
        0xft
    .end array-data

    :array_1
    .array-data 1
        -0xet
        -0x71t
        0xet
        0x17t
        0x1bt
        -0x3at
        -0x2et
        0x6at
    .end array-data
.end method

.method public constructor <init>()V
    .locals 0

    .line 14
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 15
    return-void
.end method


# virtual methods
.method public final doWork(Landroid/content/Context;)V
    .locals 3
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

    .line 22
    const/16 v0, 0xf

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x32

    new-array v2, v2, [B

    fill-array-data v2, :array_4

    new-array v1, v1, [B

    fill-array-data v1, :array_5

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 23
    return-void

    :array_0
    .array-data 1
        -0x22t
        0x44t
        -0x5bt
        -0x6ct
        -0x48t
        0x5at
        -0x2ft
    .end array-data

    :array_1
    .array-data 1
        -0x43t
        0x2bt
        -0x35t
        -0x20t
        -0x23t
        0x22t
        -0x5bt
        0x33t
    .end array-data

    :array_2
    .array-data 1
        0x2dt
        -0x50t
        0x39t
        -0x45t
        0x58t
        0x1at
        -0x2at
        0x34t
        0x3t
        -0x7et
        0x33t
        -0x47t
        0x72t
        0x13t
        -0x33t
    .end array-data

    :array_3
    .array-data 1
        0x66t
        -0x2bt
        0x5ct
        -0x35t
        0x19t
        0x76t
        -0x41t
        0x42t
    .end array-data

    :array_4
    .array-data 1
        0x7dt
        -0x66t
        0x28t
        -0x7ct
        0x24t
        0x66t
        -0x70t
        0x0t
        0x61t
        -0x6ct
        0x68t
        -0x72t
        0x23t
        0x29t
        -0x36t
        0xdt
        0x3et
        -0x66t
        0x6bt
        -0x79t
        0x2dt
        0x66t
        -0x38t
        0x7t
        0x6at
        -0x67t
        0x6at
        -0x76t
        0x30t
        0x6at
        -0x68t
        0x7t
        0x7ft
        -0x6ct
        0x77t
        -0x7at
        0x74t
        0x25t
        -0x30t
        0x7t
        0x7at
        -0x65t
        0x25t
        -0x76t
        0x37t
        0x32t
        -0x2ft
        0x10t
        0x76t
        -0x24t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x13t
        -0xbt
        0x5t
        -0x15t
        0x54t
        0x46t
        -0x48t
        0x66t
    .end array-data
.end method
