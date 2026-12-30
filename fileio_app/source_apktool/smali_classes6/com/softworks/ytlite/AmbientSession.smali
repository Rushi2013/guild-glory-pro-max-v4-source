.class public final Lcom/softworks/ytlite/AmbientSession;
.super Ljava/lang/Object;
.source "AmbientSession.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/softworks/ytlite/AmbientSession$AmbientJs;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t\u00a2\u0006\u0002\u0010\u000bJ\u0008\u0010\u0011\u001a\u00020\nH\u0002J\u0008\u0010\u0012\u001a\u00020\u0006H\u0002J\u0008\u0010\u0013\u001a\u00020\nH\u0002J\u0008\u0010\u0014\u001a\u00020\u0006H\u0002J\u0008\u0010\u0015\u001a\u00020\u0006H\u0007R\u000e\u0010\u000c\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0008\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/softworks/ytlite/AmbientSession;",
        "",
        "context",
        "Landroid/content/Context;",
        "onDone",
        "Lkotlin/Function0;",
        "",
        "onFail",
        "log",
        "Lkotlin/Function1;",
        "",
        "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V",
        "bridgeName",
        "mainHandler",
        "Landroid/os/Handler;",
        "webView",
        "Landroid/webkit/WebView;",
        "ambientQuery",
        "destroy",
        "entryUrl",
        "injectBrowse",
        "start",
        "AmbientJs",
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
.field private final bridgeName:Ljava/lang/String;

.field private final context:Landroid/content/Context;

.field private final log:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final mainHandler:Landroid/os/Handler;

.field private final onDone:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private final onFail:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field private webView:Landroid/webkit/WebView;


# direct methods
.method public static synthetic $r8$lambda$OqF_dA4PCCbTKeRm8y0gw8S3Ri8(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession;->start$lambda$1$lambda$0(Lcom/softworks/ytlite/AmbientSession;)V

    return-void
.end method

.method public static synthetic $r8$lambda$t6Xv_qi70y5Ed7VwQIAnXfSIkVc(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0

    invoke-static {p0}, Lcom/softworks/ytlite/AmbientSession;->start$lambda$1(Lcom/softworks/ytlite/AmbientSession;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "onDone"    # Lkotlin/jvm/functions/Function0;
    .param p3, "onFail"    # Lkotlin/jvm/functions/Function0;
    .param p4, "log"    # Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/String;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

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

    new-array v2, v0, [B

    fill-array-data v2, :array_2

    new-array v3, v1, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {p2, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 24
    iput-object p1, p0, Lcom/softworks/ytlite/AmbientSession;->context:Landroid/content/Context;

    .line 25
    iput-object p2, p0, Lcom/softworks/ytlite/AmbientSession;->onDone:Lkotlin/jvm/functions/Function0;

    .line 26
    iput-object p3, p0, Lcom/softworks/ytlite/AmbientSession;->onFail:Lkotlin/jvm/functions/Function0;

    .line 27
    iput-object p4, p0, Lcom/softworks/ytlite/AmbientSession;->log:Lkotlin/jvm/functions/Function1;

    .line 31
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->mainHandler:Landroid/os/Handler;

    .line 34
    sget-object v0, Lcom/softworks/ytlite/BridgeNames;->INSTANCE:Lcom/softworks/ytlite/BridgeNames;

    iget-object v1, p0, Lcom/softworks/ytlite/AmbientSession;->context:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lcom/softworks/ytlite/BridgeNames;->ambient(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    .line 23
    return-void

    :array_0
    .array-data 1
        0x59t
        0x61t
        0x5ct
        -0x29t
        -0x64t
        0x27t
        0x5ct
    .end array-data

    :array_1
    .array-data 1
        0x3at
        0xet
        0x32t
        -0x5dt
        -0x7t
        0x5ft
        0x28t
        -0x75t
    .end array-data

    :array_2
    .array-data 1
        0x59t
        0x7bt
        -0xft
        0x4bt
        0xct
        0x6ft
    .end array-data

    nop

    :array_3
    .array-data 1
        0x36t
        0x15t
        -0x4bt
        0x24t
        0x62t
        0xat
        0x6ct
        -0x5t
    .end array-data

    :array_4
    .array-data 1
        0x45t
        0x39t
        0x9t
        -0x42t
        -0x28t
        0x30t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x2at
        0x57t
        0x4ft
        -0x21t
        -0x4ft
        0x5ct
        -0x57t
        0x63t
    .end array-data

    :array_6
    .array-data 1
        0x57t
        0x68t
        0x11t
    .end array-data

    :array_7
    .array-data 1
        0x3bt
        0x7t
        0x76t
        -0x48t
        0xdt
        -0x25t
        0x1ct
        -0x1dt
    .end array-data
.end method

.method public static final synthetic access$destroy(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/AmbientSession;

    .line 23
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->destroy()V

    return-void
.end method

.method public static final synthetic access$getLog$p(Lcom/softworks/ytlite/AmbientSession;)Lkotlin/jvm/functions/Function1;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/AmbientSession;

    .line 23
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->log:Lkotlin/jvm/functions/Function1;

    return-object v0
.end method

.method public static final synthetic access$getMainHandler$p(Lcom/softworks/ytlite/AmbientSession;)Landroid/os/Handler;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/AmbientSession;

    .line 23
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->mainHandler:Landroid/os/Handler;

    return-object v0
.end method

.method public static final synthetic access$getOnDone$p(Lcom/softworks/ytlite/AmbientSession;)Lkotlin/jvm/functions/Function0;
    .locals 1
    .param p0, "$this"    # Lcom/softworks/ytlite/AmbientSession;

    .line 23
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->onDone:Lkotlin/jvm/functions/Function0;

    return-object v0
.end method

.method public static final synthetic access$injectBrowse(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/AmbientSession;

    .line 23
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->injectBrowse()V

    return-void
.end method

.method private final ambientQuery()Ljava/lang/String;
    .locals 12

    .line 148
    const/16 v0, 0xc

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v3, v2, [B

    fill-array-data v3, :array_1

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v4

    new-array v1, v0, [B

    fill-array-data v1, :array_2

    new-array v3, v2, [B

    fill-array-data v3, :array_3

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    new-array v1, v0, [B

    fill-array-data v1, :array_4

    new-array v3, v2, [B

    fill-array-data v3, :array_5

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v6

    const/16 v1, 0x9

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v3, v2, [B

    fill-array-data v3, :array_7

    invoke-static {v1, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    .line 149
    const/16 v1, 0xb

    new-array v3, v1, [B

    fill-array-data v3, :array_8

    new-array v8, v2, [B

    fill-array-data v8, :array_9

    invoke-static {v3, v8}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v8

    .line 148
    nop

    .line 149
    const/16 v3, 0xa

    new-array v3, v3, [B

    fill-array-data v3, :array_a

    new-array v9, v2, [B

    fill-array-data v9, :array_b

    invoke-static {v3, v9}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v9

    .line 148
    nop

    .line 149
    new-array v0, v0, [B

    fill-array-data v0, :array_c

    new-array v3, v2, [B

    fill-array-data v3, :array_d

    invoke-static {v0, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v10

    .line 148
    nop

    .line 149
    new-array v0, v1, [B

    fill-array-data v0, :array_e

    new-array v1, v2, [B

    fill-array-data v1, :array_f

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v11

    filled-new-array/range {v4 .. v11}, [Ljava/lang/String;

    move-result-object v0

    .line 148
    nop

    .line 147
    nop

    .line 151
    .local v0, "phrases":[Ljava/lang/String;
    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    invoke-virtual {v1}, Ljava/util/Random;->nextInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    array-length v2, v0

    rem-int/2addr v1, v2

    aget-object v1, v0, v1

    return-object v1

    nop

    :array_0
    .array-data 1
        0x25t
        -0x5dt
        -0x2t
        -0x1et
        0x7at
        -0x39t
        0x3at
        -0x19t
        0x27t
        -0x4dt
        -0x1t
        -0x1t
    .end array-data

    :array_1
    .array-data 1
        0x43t
        -0x2at
        -0x70t
        -0x74t
        0x3t
        -0x19t
        0x4ct
        -0x72t
    .end array-data

    :array_2
    .array-data 1
        -0x64t
        -0x42t
        -0x20t
        0x19t
        0x11t
        0x3ct
        -0x78t
        -0xft
        -0x7bt
        -0x54t
        -0x3t
        0x1ft
    .end array-data

    :array_3
    .array-data 1
        -0x10t
        -0x21t
        -0x6ct
        0x7ct
        0x62t
        0x48t
        -0x58t
        -0x64t
    .end array-data

    :array_4
    .array-data 1
        0x75t
        -0x6et
        -0x51t
        0x6et
        0x67t
        0x3bt
        -0x4bt
        0x30t
        0x21t
        -0x72t
        -0x5bt
        0x77t
    .end array-data

    :array_5
    .array-data 1
        0x1t
        -0x20t
        -0x36t
        0x0t
        0x3t
        0x52t
        -0x25t
        0x57t
    .end array-data

    :array_6
    .array-data 1
        -0x59t
        -0x1et
        0xat
        -0x63t
        0x5et
        0x37t
        0x57t
        0x55t
        -0x60t
    .end array-data

    nop

    :array_7
    .array-data 1
        -0x2dt
        -0x73t
        0x7at
        -0x43t
        0x2dt
        0x58t
        0x39t
        0x32t
    .end array-data

    :array_8
    .array-data 1
        -0xbt
        -0x5dt
        0x5at
        -0x24t
        0x72t
        -0x50t
        -0xdt
        -0x32t
        -0x19t
        -0x51t
        0x47t
    .end array-data

    :array_9
    .array-data 1
        -0x7dt
        -0x36t
        0x28t
        -0x43t
        0x1et
        -0x70t
        -0x7bt
        -0x59t
    .end array-data

    :array_a
    .array-data 1
        0x2et
        -0x7ct
        0x74t
        0x23t
        0xct
        0x7at
        0x20t
        0x77t
        0x21t
        -0x68t
    .end array-data

    nop

    :array_b
    .array-data 1
        0x40t
        -0x1ft
        0x3t
        0x50t
        0x2ct
        0xet
        0x4ft
        0x13t
    .end array-data

    :array_c
    .array-data 1
        -0x39t
        0x3ft
        0x7et
        -0x75t
        0x11t
        -0x4ct
        -0x72t
        -0x72t
        -0x38t
        0x39t
        0x63t
        -0x63t
    .end array-data

    :array_d
    .array-data 1
        -0x5ct
        0x50t
        0x13t
        -0x12t
        0x75t
        -0x33t
        -0x52t
        -0x13t
    .end array-data

    :array_e
    .array-data 1
        -0x3at
        -0x1at
        0x11t
        0x8t
        -0x3ct
        -0x54t
        0x6t
        -0x49t
        -0x31t
        -0x12t
        0xat
    .end array-data

    :array_f
    .array-data 1
        -0x56t
        -0x71t
        0x67t
        0x6dt
        -0x1ct
        -0x21t
        0x72t
        -0x3bt
    .end array-data
.end method

.method private final destroy()V
    .locals 5

    .line 166
    nop

    .line 167
    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/softworks/ytlite/AmbientSession;->webView:Landroid/webkit/WebView;

    if-eqz v1, :cond_2

    .local v1, "wv":Landroid/webkit/WebView;
    const/4 v2, 0x0

    .line 168
    .local v2, "$i$a$-let-AmbientSession$destroy$1":I
    invoke-virtual {v1}, Landroid/webkit/WebView;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    instance-of v4, v3, Landroid/view/ViewGroup;

    if-eqz v4, :cond_0

    check-cast v3, Landroid/view/ViewGroup;

    goto :goto_0

    :cond_0
    move-object v3, v0

    :goto_0
    if-eqz v3, :cond_1

    move-object v4, v1

    check-cast v4, Landroid/view/View;

    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 169
    :cond_1
    invoke-virtual {v1}, Landroid/webkit/WebView;->stopLoading()V

    .line 170
    const/16 v3, 0xb

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    const/16 v4, 0x8

    new-array v4, v4, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 171
    invoke-virtual {v1}, Landroid/webkit/WebView;->destroy()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 172
    nop

    .line 167
    .end local v1    # "wv":Landroid/webkit/WebView;
    .end local v2    # "$i$a$-let-AmbientSession$destroy$1":I
    :cond_2
    goto :goto_1

    .line 173
    :catchall_0
    move-exception v1

    .line 175
    :goto_1
    iput-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->webView:Landroid/webkit/WebView;

    .line 176
    return-void

    :array_0
    .array-data 1
        0x15t
        -0x2dt
        0x6et
        0x6ct
        0x14t
        -0x80t
        -0xat
        0x30t
        0x15t
        -0x21t
        0x6at
    .end array-data

    :array_1
    .array-data 1
        0x74t
        -0x4ft
        0x1t
        0x19t
        0x60t
        -0x46t
        -0x6ct
        0x5ct
    .end array-data
.end method

.method private final entryUrl()Ljava/lang/String;
    .locals 4

    .line 136
    new-instance v0, Ljava/util/Random;

    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    const/16 v1, 0x64

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    .line 137
    .local v0, "roll":I
    const/16 v1, 0x32

    const/16 v2, 0x8

    if-ge v0, v1, :cond_0

    const/16 v1, 0x16

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    return-object v1

    .line 138
    :cond_0
    rem-int/lit8 v1, v0, 0x3

    packed-switch v1, :pswitch_data_0

    .line 141
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->ambientQuery()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x5

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v2, v2, [B

    fill-array-data v2, :array_3

    invoke-static {v3, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/net/URLEncoder;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "https://m.youtube.com/results?search_query="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 140
    :pswitch_0
    const/16 v1, 0x28

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    new-array v2, v2, [B

    fill-array-data v2, :array_5

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    .line 139
    :pswitch_1
    const/16 v1, 0x23

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    .line 138
    :goto_0
    return-object v1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :array_0
    .array-data 1
        0x6t
        -0x6dt
        0x74t
        0x4bt
        -0x67t
        -0xbt
        0x5et
        0x4bt
        0x3t
        -0x37t
        0x79t
        0x54t
        -0x61t
        -0x45t
        0x4t
        0x6t
        0xbt
        -0x37t
        0x63t
        0x54t
        -0x79t
        -0x20t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x6et
        -0x19t
        0x0t
        0x3bt
        -0x16t
        -0x31t
        0x71t
        0x64t
    .end array-data

    :array_2
    .array-data 1
        -0x15t
        -0x29t
        0x21t
        -0x48t
        -0x56t
    .end array-data

    nop

    :array_3
    .array-data 1
        -0x42t
        -0x7dt
        0x67t
        -0x6bt
        -0x6et
        0x3dt
        -0x13t
        -0x49t
    .end array-data

    :array_4
    .array-data 1
        0x1dt
        0x73t
        0x75t
        -0xat
        -0x63t
        -0x4t
        0x3ft
        -0xet
        0x18t
        0x29t
        0x78t
        -0x17t
        -0x65t
        -0x4et
        0x65t
        -0x41t
        0x10t
        0x29t
        0x62t
        -0x17t
        -0x7dt
        -0x17t
        0x76t
        -0x48t
        0x10t
        0x63t
        0x2et
        -0xbt
        -0x65t
        -0x5ct
        0x63t
        -0x42t
        0x7t
        0x6et
        0x71t
        -0xet
        -0x79t
        -0x57t
        0x7et
        -0x52t
    .end array-data

    :array_5
    .array-data 1
        0x75t
        0x7t
        0x1t
        -0x7at
        -0x12t
        -0x3at
        0x10t
        -0x23t
    .end array-data

    :array_6
    .array-data 1
        -0x72t
        0x4ct
        -0x1bt
        -0x5t
        -0x3ct
        0x2ct
        0x46t
        -0x2bt
        -0x75t
        0x16t
        -0x18t
        -0x1ct
        -0x3et
        0x62t
        0x1ct
        -0x68t
        -0x7dt
        0x16t
        -0xet
        -0x1ct
        -0x26t
        0x39t
        0xft
        -0x61t
        -0x7dt
        0x5ct
        -0x42t
        -0x1t
        -0x3bt
        0x73t
        0x7t
        -0x62t
        -0x71t
        0x56t
        -0xat
    .end array-data

    :array_7
    .array-data 1
        -0x1at
        0x38t
        -0x6ft
        -0x75t
        -0x49t
        0x16t
        0x69t
        -0x6t
    .end array-data
.end method

.method private final injectBrowse()V
    .locals 13

    .line 95
    const-wide v0, 0x3fc999999999999aL    # 0.2

    .line 96
    .local v0, "noScrollPct":D
    const-wide v2, 0x3fc999999999999aL    # 0.2

    .line 101
    .local v2, "tinyScrollPct":D
    iget-object v4, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    .line 109
    iget-object v5, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    .line 110
    add-double v6, v0, v2

    .line 112
    iget-object v8, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    .line 121
    iget-object v9, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    .line 124
    iget-object v10, p0, Lcom/softworks/ytlite/AmbientSession;->bridgeName:Ljava/lang/String;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    const-string v12, "\n            (function(){\n                try {\n                    var links = document.querySelectorAll(\'a[href*=\"watch\"]\');\n                    if (!links.length) { "

    invoke-virtual {v11, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v11, ".done(); return; }\n                    // \u2500\u2500 Tip 26 (2026-12-13): scroll-shape humanization \u2500\u2500\u2500\u2500\u2500\u2500\n                    // The old script ALWAYS ran 2\u20134 passes of 350\u2013800 px with\n                    // 500\u20131400 ms dwells \u2014 a fleet-wide uniform scroll histogram.\n                    // Now ~20% of sessions do NO scroll (a user who just\n                    // glances), ~20% a tiny nudge, the rest 1\u20136 passes with wide\n                    // dwell variance. Rolled once per session.\n                    var roll = Math.random();\n                    if (roll < "

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v11, ") { "

    invoke-virtual {v4, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ".done(); return; }\n                    if (roll < "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ") {\n                        window.scrollBy(0, 120);\n                        setTimeout(function(){ "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ".done(); }, 250);\n                        return;\n                    }\n                    var steps = 1 + Math.floor(Math.random()*6);\n                    var i = 0;\n                    function stepScroll(){\n                        window.scrollBy(0, 220 + Math.floor(Math.random()*681));\n                        i++;\n                        if (i < steps) { setTimeout(stepScroll, 400 + Math.floor(Math.random()*1801)); }\n                        else { "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ".done(); }\n                    }\n                    setTimeout(stepScroll, 250 + Math.floor(Math.random()*300));\n                } catch(e) { "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, ".done(); }\n            })();\n        "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 126
    invoke-static {v4}, Lkotlin/text/StringsKt;->trimIndent(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 97
    nop

    .line 127
    .local v4, "js":Ljava/lang/String;
    iget-object v5, p0, Lcom/softworks/ytlite/AmbientSession;->webView:Landroid/webkit/WebView;

    if-eqz v5, :cond_0

    const/4 v6, 0x0

    invoke-virtual {v5, v4, v6}, Landroid/webkit/WebView;->evaluateJavascript(Ljava/lang/String;Landroid/webkit/ValueCallback;)V

    .line 128
    :cond_0
    return-void
.end method

.method private static final start$lambda$1(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 7
    .param p0, "this$0"    # Lcom/softworks/ytlite/AmbientSession;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    nop

    .line 41
    :try_start_0
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->destroy()V

    .line 43
    new-instance v0, Landroid/webkit/WebView;

    iget-object v2, p0, Lcom/softworks/ytlite/AmbientSession;->context:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V

    .line 44
    .local v0, "wv":Landroid/webkit/WebView;
    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->setBackgroundColor(I)V

    .line 45
    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Landroid/webkit/WebView;->setAlpha(F)V

    .line 46
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 47
    nop

    .line 46
    const/16 v4, 0x168

    const/16 v5, 0x280

    invoke-direct {v3, v4, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    check-cast v3, Landroid/view/ViewGroup$LayoutParams;

    invoke-virtual {v0, v3}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 52
    iget-object v3, p0, Lcom/softworks/ytlite/AmbientSession;->context:Landroid/content/Context;

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v3

    .line 53
    .local v3, "dm":Landroid/util/DisplayMetrics;
    iget v4, v3, Landroid/util/DisplayMetrics;->widthPixels:I

    const/4 v5, 0x1

    sub-int/2addr v4, v5

    int-to-float v4, v4

    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->setTranslationX(F)V

    .line 54
    iget v4, v3, Landroid/util/DisplayMetrics;->heightPixels:I

    sub-int/2addr v4, v5

    int-to-float v4, v4

    invoke-virtual {v0, v4}, Landroid/webkit/WebView;->setTranslationY(F)V

    .line 56
    invoke-virtual {v0}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v4

    const/16 v6, 0x10

    new-array v6, v6, [B

    fill-array-data v6, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v6, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v4, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v4

    .line 57
    .local v1, "s":Landroid/webkit/WebSettings;
    invoke-virtual {v1, v5}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    .line 58
    invoke-virtual {v1, v5}, Landroid/webkit/WebSettings;->setDomStorageEnabled(Z)V

    .line 59
    invoke-virtual {v1, v2}, Landroid/webkit/WebSettings;->setMediaPlaybackRequiresUserGesture(Z)V

    .line 61
    new-instance v2, Lcom/softworks/ytlite/AmbientSession$start$1$1;

    invoke-direct {v2, p0}, Lcom/softworks/ytlite/AmbientSession$start$1$1;-><init>(Lcom/softworks/ytlite/AmbientSession;)V

    check-cast v2, Landroid/webkit/WebViewClient;

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    .line 70
    new-instance v2, Lcom/softworks/ytlite/AmbientSession$AmbientJs;

    invoke-direct {v2, p0}, Lcom/softworks/ytlite/AmbientSession$AmbientJs;-><init>(Lcom/softworks/ytlite/AmbientSession;)V

    sget-object v4, Lcom/softworks/ytlite/BridgeNames;->INSTANCE:Lcom/softworks/ytlite/BridgeNames;

    iget-object v5, p0, Lcom/softworks/ytlite/AmbientSession;->context:Landroid/content/Context;

    invoke-virtual {v4, v5}, Lcom/softworks/ytlite/BridgeNames;->ambient(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v2, v4}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 71
    iput-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->webView:Landroid/webkit/WebView;

    .line 78
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->entryUrl()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    .line 81
    iget-object v2, p0, Lcom/softworks/ytlite/AmbientSession;->mainHandler:Landroid/os/Handler;

    new-instance v4, Lcom/softworks/ytlite/AmbientSession$$ExternalSyntheticLambda0;

    invoke-direct {v4, p0}, Lcom/softworks/ytlite/AmbientSession$$ExternalSyntheticLambda0;-><init>(Lcom/softworks/ytlite/AmbientSession;)V

    .line 85
    nop

    .line 81
    const-wide/16 v5, 0xbb8

    invoke-virtual {v2, v4, v5, v6}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 86
    .end local v0    # "wv":Landroid/webkit/WebView;
    .end local v1    # "s":Landroid/webkit/WebSettings;
    .end local v3    # "dm":Landroid/util/DisplayMetrics;
    :catchall_0
    move-exception v0

    .line 87
    .local v0, "t":Ljava/lang/Throwable;
    iget-object v1, p0, Lcom/softworks/ytlite/AmbientSession;->log:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "ambient: start error "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->destroy()V

    .line 89
    iget-object v1, p0, Lcom/softworks/ytlite/AmbientSession;->onFail:Lkotlin/jvm/functions/Function0;

    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 91
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x41t
        0x60t
        0x1t
        0x3dt
        -0x3ft
        0x2bt
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x35t
        0x8t
        0x68t
        0x4et
        -0x1bt
        0x1bt
        -0x7et
        0x66t
    .end array-data

    :array_2
    .array-data 1
        0x6dt
        -0x3ct
        -0x44t
        0x36t
        -0x22t
        -0x5ct
        -0x20t
        -0x18t
        0x64t
        -0x3at
        -0x45t
        0x4dt
        -0x6bt
        -0x2t
        -0x46t
        -0x58t
    .end array-data

    :array_3
    .array-data 1
        0xat
        -0x5ft
        -0x38t
        0x65t
        -0x45t
        -0x30t
        -0x6ct
        -0x7ft
    .end array-data
.end method

.method private static final start$lambda$1$lambda$0(Lcom/softworks/ytlite/AmbientSession;)V
    .locals 3
    .param p0, "this$0"    # Lcom/softworks/ytlite/AmbientSession;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 82
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->log:Lkotlin/jvm/functions/Function1;

    const/16 v2, 0x1c

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v2, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 83
    invoke-direct {p0}, Lcom/softworks/ytlite/AmbientSession;->destroy()V

    .line 84
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->onDone:Lkotlin/jvm/functions/Function0;

    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 85
    return-void

    :array_0
    .array-data 1
        0x21t
        0x66t
        0x5t
        0xdt
        -0x66t
        0x5bt
    .end array-data

    nop

    :array_1
    .array-data 1
        0x55t
        0xet
        0x6ct
        0x7et
        -0x42t
        0x6bt
        -0x7ct
        0x46t
    .end array-data

    :array_2
    .array-data 1
        0x74t
        -0x3dt
        0x7at
        0xct
        -0x2at
        -0x4dt
        0xat
        -0x54t
        0x35t
        -0x26t
        0x71t
        0x8t
        -0x2at
        -0x4et
        0xbt
        -0x1et
        0x35t
        -0x33t
        0x79t
        0x15t
        -0x6dt
        -0x51t
        0x1bt
        -0x9t
        0x76t
        -0x3at
        0x7dt
        0x1t
    .end array-data

    :array_3
    .array-data 1
        0x15t
        -0x52t
        0x18t
        0x65t
        -0x4dt
        -0x23t
        0x7et
        -0x6at
    .end array-data
.end method


# virtual methods
.method public final start()V
    .locals 3

    .line 38
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->log:Lkotlin/jvm/functions/Function1;

    const/16 v1, 0x19

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    iget-object v0, p0, Lcom/softworks/ytlite/AmbientSession;->mainHandler:Landroid/os/Handler;

    new-instance v1, Lcom/softworks/ytlite/AmbientSession$$ExternalSyntheticLambda1;

    invoke-direct {v1, p0}, Lcom/softworks/ytlite/AmbientSession$$ExternalSyntheticLambda1;-><init>(Lcom/softworks/ytlite/AmbientSession;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 92
    return-void

    :array_0
    .array-data 1
        0x21t
        -0x70t
        0x49t
        0x1ft
        0x4et
        0x1et
        0x26t
        -0x1ct
        0x60t
        -0x62t
        0x59t
        0x13t
        0x4at
        0x4t
        0x3bt
        -0x50t
        0x27t
        -0x23t
        0x5ct
        0x13t
        0x49t
        0x6t
        0x3bt
        -0x45t
        0x37t
    .end array-data

    nop

    :array_1
    .array-data 1
        0x40t
        -0x3t
        0x2bt
        0x76t
        0x2bt
        0x70t
        0x52t
        -0x22t
    .end array-data
.end method
