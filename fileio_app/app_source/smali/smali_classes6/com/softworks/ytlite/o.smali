.class public final Lcom/softworks/ytlite/o;
.super Ljava/lang/Object;
.source "o.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rH\u0007J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0010\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0018\u0010\u0012\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\rH\u0002J\u0018\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"
    }
    d2 = {
        "Lcom/softworks/ytlite/o;",
        "",
        "()V",
        "POLL_MS",
        "",
        "TAG",
        "",
        "TOAST_REQUIRED",
        "a",
        "",
        "c",
        "Landroid/content/Context;",
        "onReady",
        "Ljava/lang/Runnable;",
        "isGranted",
        "",
        "launchApp",
        "openOverlaySettings",
        "pollUntilGranted",
        "toast",
        "msg",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/o;

.field private static final POLL_MS:J = 0x3e8L

.field private static final TAG:Ljava/lang/String;

.field private static final TOAST_REQUIRED:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0xc

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v0, 0x38

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v1, v1, [B

    fill-array-data v1, :array_2

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/o;->TOAST_REQUIRED:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/o;

    invoke-direct {v0}, Lcom/softworks/ytlite/o;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    return-void

    nop

    :array_0
    .array-data 1
        -0x65t
        0x5dt
        -0x5dt
        0x25t
        0x7ct
        -0x76t
        -0x6t
        0x58t
    .end array-data

    :array_1
    .array-data 1
        0x76t
        0x2at
        -0x78t
        0x72t
        -0x41t
        0x5bt
        0x59t
        0x74t
        0x49t
        0x39t
        -0x61t
        0x6dt
        -0x46t
        0x49t
        0x53t
        0x3dt
        0x56t
        0x32t
        -0x33t
        0x72t
        -0x4at
        0x4bt
        0x55t
        0x3dt
        0x4bt
        0x39t
        -0x77t
        0x20t
        0x31t
        -0x46t
        -0x4ct
        0x74t
        0x49t
        0x30t
        -0x78t
        0x61t
        -0x60t
        0x5ft
        0x0t
        0x35t
        0x55t
        0x30t
        -0x7et
        0x77t
        -0xdt
        0x4et
        0x4ft
        0x74t
        0x5at
        0x33t
        -0x7dt
        0x74t
        -0x46t
        0x54t
        0x55t
        0x31t
    .end array-data

    :array_2
    .array-data 1
        0x39t
        0x5ct
        -0x13t
        0x0t
        -0x2dt
        0x3at
        0x20t
        0x54t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 25
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Landroid/content/Context;Ljava/lang/Runnable;)V
    .locals 4
    .param p0, "c"    # Landroid/content/Context;
    .param p1, "onReady"    # Ljava/lang/Runnable;
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, -0x32

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    .line 40
    .local v0, "app":Landroid/content/Context;
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNull(Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/softworks/ytlite/o;->isGranted(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 41
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v3, 0x30

    new-array v3, v3, [B

    fill-array-data v3, :array_3

    new-array v1, v1, [B

    fill-array-data v1, :array_4

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 42
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    .line 43
    return-void

    .line 45
    :cond_0
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v3, 0x37

    new-array v3, v3, [B

    fill-array-data v3, :array_5

    new-array v1, v1, [B

    fill-array-data v1, :array_6

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 46
    sget-object v1, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    sget-object v2, Lcom/softworks/ytlite/o;->TOAST_REQUIRED:Ljava/lang/String;

    invoke-direct {v1, v0, v2}, Lcom/softworks/ytlite/o;->toast(Landroid/content/Context;Ljava/lang/String;)V

    .line 47
    sget-object v1, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    invoke-direct {v1, v0}, Lcom/softworks/ytlite/o;->openOverlaySettings(Landroid/content/Context;)V

    .line 48
    sget-object v1, Lcom/softworks/ytlite/o;->INSTANCE:Lcom/softworks/ytlite/o;

    invoke-direct {v1, v0, p1}, Lcom/softworks/ytlite/o;->pollUntilGranted(Landroid/content/Context;Ljava/lang/Runnable;)V

    .line 49
    return-void

    nop

    :array_0
    .array-data 1
        -0x53t
        0x9t
        0x7t
        -0x18t
        -0x73t
        -0x3ft
        0x64t
        0x65t
    .end array-data

    :array_1
    .array-data 1
        0x69t
        -0x6dt
        -0x24t
        0x48t
        0x55t
        -0x43t
        -0x50t
    .end array-data

    :array_2
    .array-data 1
        0x6t
        -0x3t
        -0x72t
        0x2dt
        0x34t
        -0x27t
        -0x37t
        0x2ft
    .end array-data

    :array_3
    .array-data 1
        -0x4bt
        -0x1ct
        0x79t
        0x77t
        0x4dt
        0x2bt
        0x13t
        0x7bt
        -0x45t
        -0x2t
        0x6et
        0x60t
        0x40t
        0x2et
        0x13t
        0x7bt
        -0x43t
        -0x20t
        0x7dt
        0x6bt
        0x55t
        0x2ft
        0xet
        0x7bt
        0x38t
        0x12t
        -0x71t
        0x25t
        0x53t
        0x3ft
        0x4t
        0x35t
        -0x4dt
        -0x4t
        0x7bt
        0x25t
        0x42t
        0x25t
        0x4t
        0x2ft
        -0x4dt
        -0x4t
        0x69t
        0x64t
        0x55t
        0x23t
        0x5t
        0x35t
    .end array-data

    :array_4
    .array-data 1
        -0x26t
        -0x6et
        0x1ct
        0x5t
        0x21t
        0x4at
        0x6at
        0x5bt
    .end array-data

    :array_5
    .array-data 1
        -0x1ft
        -0x64t
        -0x4at
        0x26t
        0x15t
        -0x2ct
        0x78t
        0x71t
        -0x40t
        -0x5bt
        -0x79t
        0x74t
        0x1et
        -0x39t
        0x60t
        0x3ft
        -0x6t
        -0x71t
        -0x49t
        0x74t
        -0x65t
        0x35t
        -0x6et
        0x71t
        -0x6t
        -0x7bt
        -0x4et
        0x27t
        0xdt
        -0x6bt
        0x2at
        0x71t
        -0x1ft
        -0x64t
        -0x4at
        0x26t
        0x15t
        -0x2ct
        0x78t
        0x71t
        -0x3t
        -0x71t
        -0x59t
        0x20t
        0x10t
        -0x25t
        0x66t
        0x22t
        -0x52t
        -0x3ft
        -0xdt
        0x24t
        0x16t
        -0x27t
        0x6dt
    .end array-data

    :array_6
    .array-data 1
        -0x72t
        -0x16t
        -0x2dt
        0x54t
        0x79t
        -0x4bt
        0x1t
        0x51t
    .end array-data
.end method

.method public static final synthetic access$launchApp(Lcom/softworks/ytlite/o;Landroid/content/Context;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/o;
    .param p1, "c"    # Landroid/content/Context;

    .line 25
    invoke-direct {p0, p1}, Lcom/softworks/ytlite/o;->launchApp(Landroid/content/Context;)V

    return-void
.end method

.method public static final synthetic access$toast(Lcom/softworks/ytlite/o;Landroid/content/Context;Ljava/lang/String;)V
    .locals 0
    .param p0, "$this"    # Lcom/softworks/ytlite/o;
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "msg"    # Ljava/lang/String;

    .line 25
    invoke-direct {p0, p1, p2}, Lcom/softworks/ytlite/o;->toast(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public static final isGranted(Landroid/content/Context;)Z
    .locals 4
    .param p0, "c"    # Landroid/content/Context;
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    const/4 v0, 0x1

    new-array v1, v0, [B

    const/16 v2, -0x80

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    nop

    .line 34
    invoke-static {p0}, Landroid/provider/Settings;->canDrawOverlays(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    .line 33
    :goto_0
    return v0

    :array_0
    .array-data 1
        -0x1dt
        0x16t
        -0x39t
        0x30t
        -0x75t
        0x6bt
        0x11t
        -0x7at
    .end array-data
.end method

.method private final launchApp(Landroid/content/Context;)V
    .locals 5
    .param p1, "c"    # Landroid/content/Context;

    .line 81
    nop

    .line 82
    const/16 v0, 0x8

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v1

    if-nez v1, :cond_0

    return-void

    .line 83
    .local v1, "pi":Landroid/content/Intent;
    :cond_0
    const/high16 v2, 0x14000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 84
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 85
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v3, 0x14

    new-array v3, v3, [B

    fill-array-data v3, :array_0

    new-array v4, v0, [B

    fill-array-data v4, :array_1

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 86
    .end local v1    # "pi":Landroid/content/Intent;
    :catchall_0
    move-exception v1

    .line 87
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v3, 0x10

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v0, v0, [B

    fill-array-data v0, :array_3

    invoke-static {v3, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 89
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    nop

    :array_0
    .array-data 1
        -0x7t
        -0x78t
        0x6dt
        0x71t
        -0xct
        -0xft
        -0x20t
        -0x19t
        -0x4bt
        -0x78t
        0x6dt
        0x6bt
        -0x8t
        -0x4ct
        -0x16t
        -0x1bt
        -0x10t
        -0x79t
        0x7dt
        0x7bt
    .end array-data

    :array_1
    .array-data 1
        -0x6bt
        -0x17t
        0x18t
        0x1ft
        -0x69t
        -0x67t
        -0x7bt
        -0x6bt
    .end array-data

    :array_2
    .array-data 1
        -0x5dt
        -0x3et
        0x3at
        -0x5et
        0x7ct
        0x48t
        0x7at
        0x2ft
        -0x54t
        -0x69t
        0x28t
        -0x54t
        0x38t
        0x4bt
        0x6ft
        0x2et
    .end array-data

    :array_3
    .array-data 1
        -0x3et
        -0x49t
        0x4et
        -0x33t
        0x51t
        0x27t
        0xat
        0x4at
    .end array-data
.end method

.method private final openOverlaySettings(Landroid/content/Context;)V
    .locals 6
    .param p1, "c"    # Landroid/content/Context;

    .line 52
    nop

    .line 53
    const/16 v0, 0x8

    :try_start_0
    new-instance v1, Landroid/content/Intent;

    .line 54
    const/16 v2, 0x31

    new-array v2, v2, [B

    fill-array-data v2, :array_0

    new-array v3, v0, [B

    fill-array-data v3, :array_1

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    .line 55
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "package:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    .line 53
    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 56
    const/high16 v2, 0x10000000

    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v1

    const/16 v2, 0xd

    new-array v2, v2, [B

    fill-array-data v2, :array_2

    new-array v3, v0, [B

    fill-array-data v3, :array_3

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    nop

    .line 57
    .local v1, "i":Landroid/content/Intent;
    invoke-virtual {p1, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 58
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "overlay settings opened ("

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, ")"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 59
    .end local v1    # "i":Landroid/content/Intent;
    :catchall_0
    move-exception v1

    .line 60
    .local v1, "t":Ljava/lang/Throwable;
    sget-object v2, Lcom/softworks/ytlite/o;->TAG:Ljava/lang/String;

    const/16 v3, 0x1e

    new-array v3, v3, [B

    fill-array-data v3, :array_4

    new-array v0, v0, [B

    fill-array-data v0, :array_5

    invoke-static {v3, v0}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 62
    .end local v1    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x79t
        -0x67t
        -0x50t
        0x5dt
        0x17t
        0x28t
        -0x1ct
        0x69t
        -0x6bt
        -0x6et
        -0x60t
        0x5bt
        0x11t
        0x2ft
        -0x19t
        0x34t
        -0x38t
        -0x6at
        -0x49t
        0x5bt
        0x11t
        0x2et
        -0x12t
        0x69t
        -0x55t
        -0x4at
        -0x66t
        0x6et
        0x3ft
        0x4t
        -0x21t
        0x8t
        -0x50t
        -0x4et
        -0x7at
        0x63t
        0x39t
        0x18t
        -0x21t
        0x17t
        -0x5dt
        -0x5bt
        -0x67t
        0x66t
        0x2bt
        0x12t
        -0x37t
        0x8t
        -0x58t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x1at
        -0x9t
        -0x2ct
        0x2ft
        0x78t
        0x41t
        -0x80t
        0x47t
    .end array-data

    :array_2
    .array-data 1
        0x75t
        0x19t
        -0x66t
        0x55t
        -0xft
        0x41t
        -0x4et
        0x52t
        0x3ct
        0x53t
        -0x30t
        0x3dt
        -0x4ct
    .end array-data

    nop

    :array_3
    .array-data 1
        0x14t
        0x7dt
        -0x2t
        0x13t
        -0x63t
        0x20t
        -0x2bt
        0x21t
    .end array-data

    :array_4
    .array-data 1
        0x3et
        0x14t
        0x7t
        -0x45t
        -0x5ft
        0x37t
        -0x54t
        -0x38t
        0x22t
        0x7t
        0x16t
        -0x43t
        -0x5ct
        0x38t
        -0x4et
        -0x65t
        0x71t
        0xbt
        0xct
        -0x43t
        -0x58t
        0x38t
        -0x5ft
        -0x38t
        0x37t
        0x3t
        0xbt
        -0x5bt
        -0x58t
        0x32t
    .end array-data

    nop

    :array_5
    .array-data 1
        0x51t
        0x62t
        0x62t
        -0x37t
        -0x33t
        0x56t
        -0x2bt
        -0x18t
    .end array-data
.end method

.method private final pollUntilGranted(Landroid/content/Context;Ljava/lang/Runnable;)V
    .locals 2
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "onReady"    # Ljava/lang/Runnable;

    .line 65
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 66
    .local v0, "h":Landroid/os/Handler;
    new-instance v1, Lcom/softworks/ytlite/o$pollUntilGranted$1;

    invoke-direct {v1, p1, p2, v0}, Lcom/softworks/ytlite/o$pollUntilGranted$1;-><init>(Landroid/content/Context;Ljava/lang/Runnable;Landroid/os/Handler;)V

    check-cast v1, Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 77
    return-void
.end method

.method private final toast(Landroid/content/Context;Ljava/lang/String;)V
    .locals 2
    .param p1, "c"    # Landroid/content/Context;
    .param p2, "msg"    # Ljava/lang/String;

    .line 92
    nop

    .line 93
    :try_start_0
    move-object v0, p2

    check-cast v0, Ljava/lang/CharSequence;

    const/4 v1, 0x1

    invoke-static {p1, v0, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 94
    :catchall_0
    move-exception v0

    .line 96
    :goto_0
    return-void
.end method
