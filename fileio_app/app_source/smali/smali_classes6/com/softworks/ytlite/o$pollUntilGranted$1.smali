.class public final Lcom/softworks/ytlite/o$pollUntilGranted$1;
.super Ljava/lang/Object;
.source "o.kt"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/softworks/ytlite/o;->pollUntilGranted(Landroid/content/Context;Ljava/lang/Runnable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0008\u0010\u0002\u001a\u00020\u0003H\u0016\u00a8\u0006\u0004"
    }
    d2 = {
        "com/softworks/ytlite/o$pollUntilGranted$1",
        "Ljava/lang/Runnable;",
        "run",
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


# instance fields
.field final synthetic $c:Landroid/content/Context;

.field final synthetic $h:Landroid/os/Handler;

.field final synthetic $onReady:Ljava/lang/Runnable;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/Runnable;Landroid/os/Handler;)V
    .locals 0
    .param p1, "$c"    # Landroid/content/Context;
    .param p2, "$onReady"    # Ljava/lang/Runnable;
    .param p3, "$h"    # Landroid/os/Handler;

    iput-object p1, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$c:Landroid/content/Context;

    iput-object p2, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$onReady:Ljava/lang/Runnable;

    iput-object p3, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$h:Landroid/os/Handler;

    .line 66
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    .line 68
    iget-object v0, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$c:Landroid/content/Context;

    invoke-static {v0}, Lcom/softworks/ytlite/o;->isGranted(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 69
    sget-object v0, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    iget-object v1, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$c:Landroid/content/Context;

    const/16 v2, 0x2a

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    const/16 v3, 0x8

    new-array v3, v3, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lcom/softworks/ytlite/o;->access$toast(Lcom/softworks/ytlite/o;Landroid/content/Context;Ljava/lang/String;)V

    .line 70
    sget-object v0, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    iget-object v1, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$c:Landroid/content/Context;

    invoke-static {v0, v1}, Lcom/softworks/ytlite/o;->access$launchApp(Lcom/softworks/ytlite/o;Landroid/content/Context;)V

    .line 71
    iget-object v0, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$onReady:Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    goto :goto_0

    .line 73
    :cond_0
    iget-object v0, p0, Lcom/softworks/ytlite/o$pollUntilGranted$1;->$h:Landroid/os/Handler;

    move-object v1, p0

    check-cast v1, Ljava/lang/Runnable;

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 75
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x18t
        0x4ft
        -0x29t
        0x35t
        -0x3bt
        -0x5ct
        0x69t
        0x5dt
        -0x29t
        0x5ct
        -0x40t
        0x2at
        -0x40t
        -0x4at
        0x63t
        0x14t
        -0x38t
        0x57t
        -0x6et
        0x20t
        -0x25t
        -0x5ct
        0x7et
        0x9t
        -0x3et
        0x5dt
        -0x6et
        -0x5bt
        0x29t
        0x51t
        0x30t
        0x12t
        -0x29t
        0x5ct
        -0x24t
        0x2et
        -0x39t
        -0x5et
        0x30t
        0x1ct
        -0x29t
        0x49t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x59t
        0x39t
        -0x4et
        0x47t
        -0x57t
        -0x3bt
        0x10t
        0x7dt
    .end array-data
.end method
