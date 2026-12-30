.class public final Lcom/softworks/ytlite/q;
.super Ljava/lang/Object;
.source "q.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0017\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0008\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u000bX\u0082\u0004\u00a2\u0006\u0004\n\u0002\u0010\u000c\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/softworks/ytlite/q;",
        "",
        "()V",
        "KEY_EMAIL",
        "",
        "KEY_SIGNED_IN",
        "PREFS",
        "TAG",
        "checkInFlight",
        "",
        "probeDomains",
        "",
        "[Ljava/lang/String;",
        "clearSignedIn",
        "",
        "context",
        "Landroid/content/Context;",
        "hasSessionCookie",
        "markSignedIn",
        "email",
        "requiresLogin",
        "showLogin",
        "signedEmail",
        "wasSignedIn",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/q;

.field private static final KEY_EMAIL:Ljava/lang/String;

.field private static final KEY_SIGNED_IN:Ljava/lang/String;

.field private static final PREFS:Ljava/lang/String;

.field private static final TAG:Ljava/lang/String;

.field private static volatile checkInFlight:Z

.field private static final probeDomains:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    const/16 v2, 0x5d

    aput-byte v2, v0, v1

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_0

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/q;->TAG:Ljava/lang/String;

    const/16 v0, 0xa

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    new-array v2, v1, [B

    fill-array-data v2, :array_2

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/q;->PREFS:Ljava/lang/String;

    const/16 v0, 0x9

    new-array v0, v0, [B

    fill-array-data v0, :array_3

    new-array v2, v1, [B

    fill-array-data v2, :array_4

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/q;->KEY_SIGNED_IN:Ljava/lang/String;

    const/16 v0, 0xc

    new-array v2, v0, [B

    fill-array-data v2, :array_5

    new-array v3, v1, [B

    fill-array-data v3, :array_6

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    sput-object v2, Lcom/softworks/ytlite/q;->KEY_EMAIL:Ljava/lang/String;

    new-instance v2, Lcom/softworks/ytlite/q;

    invoke-direct {v2}, Lcom/softworks/ytlite/q;-><init>()V

    sput-object v2, Lcom/softworks/ytlite/q;->INSTANCE:Lcom/softworks/ytlite/q;

    .line 37
    nop

    .line 38
    const/16 v2, 0xd

    new-array v2, v2, [B

    fill-array-data v2, :array_7

    new-array v3, v1, [B

    fill-array-data v3, :array_8

    invoke-static {v2, v3}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v2

    .line 39
    const/16 v3, 0xb

    new-array v3, v3, [B

    fill-array-data v3, :array_9

    new-array v4, v1, [B

    fill-array-data v4, :array_a

    invoke-static {v3, v4}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v3

    .line 38
    nop

    .line 40
    new-array v0, v0, [B

    fill-array-data v0, :array_b

    new-array v1, v1, [B

    fill-array-data v1, :array_c

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v2, v3, v0}, [Ljava/lang/String;

    move-result-object v0

    .line 38
    nop

    .line 37
    sput-object v0, Lcom/softworks/ytlite/q;->probeDomains:[Ljava/lang/String;

    return-void

    :array_0
    .array-data 1
        0x2ct
        0x3et
        0x60t
        0x71t
        0x61t
        -0x14t
        -0xat
        -0x72t
    .end array-data

    :array_1
    .array-data 1
        0x1t
        -0x2bt
        0x35t
        -0x37t
        0x9t
        -0x2dt
        -0x22t
        0x24t
        0x19t
        -0x21t
    .end array-data

    nop

    :array_2
    .array-data 1
        0x6dt
        -0x46t
        0x52t
        -0x60t
        0x67t
        -0x74t
        -0x47t
        0x45t
    .end array-data

    :array_3
    .array-data 1
        0x0t
        -0x7t
        -0x34t
        -0x17t
        -0x2at
        0x78t
        0x1ft
        -0x63t
        0x1dt
    .end array-data

    nop

    :array_4
    .array-data 1
        0x73t
        -0x70t
        -0x55t
        -0x79t
        -0x4dt
        0x1ct
        0x40t
        -0xct
    .end array-data

    :array_5
    .array-data 1
        -0x4et
        0x21t
        0x55t
        0x6et
        -0x62t
        0x69t
        -0x4dt
        0x5et
        -0x54t
        0x29t
        0x5bt
        0x6ct
    .end array-data

    :array_6
    .array-data 1
        -0x3ft
        0x48t
        0x32t
        0x0t
        -0x5t
        0xdt
        -0x14t
        0x3bt
    .end array-data

    :array_7
    .array-data 1
        0x30t
        -0x73t
        0x30t
        -0x13t
        0x5et
        -0x27t
        0x19t
        0x19t
        0x38t
        -0x73t
        0x2at
        -0x13t
        0x46t
    .end array-data

    nop

    :array_8
    .array-data 1
        0x5dt
        -0x5dt
        0x49t
        -0x7et
        0x2bt
        -0x53t
        0x6ct
        0x7bt
    .end array-data

    :array_9
    .array-data 1
        -0x6at
        0x1et
        0x51t
        0x69t
        0xdt
        -0x7bt
        -0x56t
        -0x4et
        -0x74t
        0x1et
        0x49t
    .end array-data

    :array_a
    .array-data 1
        -0x11t
        0x71t
        0x24t
        0x1dt
        0x78t
        -0x19t
        -0x31t
        -0x64t
    .end array-data

    :array_b
    .array-data 1
        0x21t
        0xdt
        -0xct
        0x1t
        -0x3ct
        -0x7ft
        -0x3bt
        0x46t
        0x21t
        0x17t
        -0xct
        0x19t
    .end array-data

    :array_c
    .array-data 1
        0xft
        0x74t
        -0x65t
        0x74t
        -0x50t
        -0xct
        -0x59t
        0x23t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final clearSignedIn(Landroid/content/Context;)V
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 128
    nop

    .line 129
    :try_start_0
    sget-object v0, Lcom/softworks/ytlite/q;->PREFS:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 130
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 131
    sget-object v2, Lcom/softworks/ytlite/q;->KEY_SIGNED_IN:Ljava/lang/String;

    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 132
    sget-object v1, Lcom/softworks/ytlite/q;->KEY_EMAIL:Ljava/lang/String;

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 133
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 134
    :catchall_0
    move-exception v0

    .line 135
    :goto_0
    return-void

    :array_0
    .array-data 1
        0x1et
        -0x7bt
        0x35t
        0x3ft
        0x3bt
        -0x73t
        -0x3ct
    .end array-data

    :array_1
    .array-data 1
        0x7dt
        -0x16t
        0x5bt
        0x4bt
        0x5et
        -0xbt
        -0x50t
        0x3et
    .end array-data
.end method

.method public final hasSessionCookie(Landroid/content/Context;)Z
    .locals 16
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    nop

    .line 56
    const/4 v3, 0x0

    :try_start_0
    invoke-static {}, Landroid/webkit/CookieManager;->getInstance()Landroid/webkit/CookieManager;

    move-result-object v0

    .line 57
    .local v0, "cm":Landroid/webkit/CookieManager;
    sget-object v4, Lcom/softworks/ytlite/q;->probeDomains:[Ljava/lang/String;

    array-length v5, v4

    move v6, v3

    :goto_0
    const/4 v7, 0x3

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-ge v6, v5, :cond_3

    aget-object v11, v4, v6

    .line 58
    .local v11, "d":Ljava/lang/String;
    invoke-virtual {v0, v11}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 59
    .local v12, "cookie":Ljava/lang/String;
    if-eqz v12, :cond_0

    move-object v13, v12

    check-cast v13, Ljava/lang/CharSequence;

    const/16 v14, 0xa

    new-array v14, v14, [B

    fill-array-data v14, :array_2

    new-array v15, v1, [B

    fill-array-data v15, :array_3

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    check-cast v14, Ljava/lang/CharSequence;

    invoke-static {v13, v14, v3, v9, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_0

    return v10

    .line 60
    :cond_0
    if-eqz v12, :cond_1

    move-object v13, v12

    check-cast v13, Ljava/lang/CharSequence;

    new-array v7, v7, [B

    fill-array-data v7, :array_4

    new-array v14, v1, [B

    fill-array-data v14, :array_5

    invoke-static {v7, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v7

    check-cast v7, Ljava/lang/CharSequence;

    invoke-static {v13, v7, v3, v9, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    return v10

    .line 61
    :cond_1
    if-eqz v12, :cond_2

    move-object v7, v12

    check-cast v7, Ljava/lang/CharSequence;

    const/4 v13, 0x5

    new-array v13, v13, [B

    fill-array-data v13, :array_6

    new-array v14, v1, [B

    fill-array-data v14, :array_7

    invoke-static {v13, v14}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v13

    check-cast v13, Ljava/lang/CharSequence;

    invoke-static {v7, v13, v3, v9, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_2

    return v10

    .line 57
    .end local v11    # "d":Ljava/lang/String;
    .end local v12    # "cookie":Ljava/lang/String;
    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 66
    :cond_3
    new-array v4, v9, [Ljava/lang/String;

    const/16 v5, 0xb

    new-array v5, v5, [B

    fill-array-data v5, :array_8

    new-array v6, v1, [B

    fill-array-data v6, :array_9

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v3

    const/16 v5, 0xf

    new-array v5, v5, [B

    fill-array-data v5, :array_a

    new-array v6, v1, [B

    fill-array-data v6, :array_b

    invoke-static {v5, v6}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v10

    .line 67
    .local v4, "extra":[Ljava/lang/String;
    array-length v5, v4

    move v6, v3

    :goto_1
    if-ge v6, v5, :cond_5

    aget-object v11, v4, v6

    .line 68
    .restart local v11    # "d":Ljava/lang/String;
    invoke-virtual {v0, v11}, Landroid/webkit/CookieManager;->getCookie(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    .line 69
    .restart local v12    # "cookie":Ljava/lang/String;
    if-eqz v12, :cond_4

    move-object v13, v12

    check-cast v13, Ljava/lang/CharSequence;

    new-array v14, v7, [B

    fill-array-data v14, :array_c

    new-array v15, v1, [B

    fill-array-data v15, :array_d

    invoke-static {v14, v15}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v14

    check-cast v14, Ljava/lang/CharSequence;

    invoke-static {v13, v14, v3, v9, v8}, Lkotlin/text/StringsKt;->contains$default(Ljava/lang/CharSequence;Ljava/lang/CharSequence;ZILjava/lang/Object;)Z

    move-result v13
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v13, :cond_4

    return v10

    .line 67
    .end local v11    # "d":Ljava/lang/String;
    .end local v12    # "cookie":Ljava/lang/String;
    :cond_4
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 71
    :cond_5
    nop

    .end local v0    # "cm":Landroid/webkit/CookieManager;
    .end local v4    # "extra":[Ljava/lang/String;
    goto :goto_2

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/softworks/ytlite/q;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "cookie probe failed: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 74
    nop

    .line 55
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_2
    return v3

    :array_0
    .array-data 1
        0x1ct
        0x4t
        -0x6dt
        -0x25t
        -0x2bt
        0x4t
        0xct
    .end array-data

    :array_1
    .array-data 1
        0x7ft
        0x6bt
        -0x3t
        -0x51t
        -0x50t
        0x7ct
        0x78t
        -0x3dt
    .end array-data

    :array_2
    .array-data 1
        0x43t
        0x25t
        -0x19t
        0x72t
        0x58t
        -0x4t
        -0x70t
        -0x74t
        0x49t
        0x25t
    .end array-data

    nop

    :array_3
    .array-data 1
        0xft
        0x6at
        -0x60t
        0x3bt
        0x16t
        -0x5dt
        -0x27t
        -0x3et
    .end array-data

    :array_4
    .array-data 1
        0x33t
        -0x4ct
        -0x14t
    .end array-data

    :array_5
    .array-data 1
        0x60t
        -0x3t
        -0x58t
        0x76t
        0x6dt
        -0x76t
        -0x3at
        0x3ft
    .end array-data

    :array_6
    .array-data 1
        0x20t
        0xdt
        0x72t
        -0x16t
        -0x3at
    .end array-data

    nop

    :array_7
    .array-data 1
        0x73t
        0x44t
        0x36t
        -0x57t
        -0x7bt
        0x0t
        -0x6dt
        0x1et
    .end array-data

    :array_8
    .array-data 1
        0x1bt
        -0x21t
        0x56t
        -0x54t
        -0x65t
        0x11t
        -0x37t
        0x48t
        0x1t
        -0x21t
        0x4et
    .end array-data

    :array_9
    .array-data 1
        0x62t
        -0x50t
        0x23t
        -0x28t
        -0x12t
        0x73t
        -0x54t
        0x66t
    .end array-data

    :array_a
    .array-data 1
        0x6et
        -0x6ct
        -0x24t
        0x64t
        0x67t
        0x1ct
        0xft
        0x3t
        0x6ct
        -0x7ft
        -0x32t
        0x64t
        0x7dt
        0x1ct
        0x17t
    .end array-data

    :array_b
    .array-data 1
        0x19t
        -0x1dt
        -0x55t
        0x4at
        0x1et
        0x73t
        0x7at
        0x77t
    .end array-data

    :array_c
    .array-data 1
        0x6ct
        0x78t
        0x42t
    .end array-data

    :array_d
    .array-data 1
        0x3ft
        0x31t
        0x6t
        -0x72t
        -0x2t
        -0x42t
        -0x7t
        -0x20t
    .end array-data
.end method

.method public final markSignedIn(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "email"    # Ljava/lang/String;

    const-string v0, ""

    const/4 v1, 0x7

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 114
    nop

    .line 115
    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/q;->PREFS:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 116
    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 117
    sget-object v2, Lcom/softworks/ytlite/q;->KEY_SIGNED_IN:Ljava/lang/String;

    const/4 v3, 0x1

    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 118
    sget-object v2, Lcom/softworks/ytlite/q;->KEY_EMAIL:Ljava/lang/String;

    if-nez p2, :cond_0

    move-object v3, v0

    goto :goto_0

    :cond_0
    move-object v3, p2

    :goto_0
    invoke-interface {v1, v2, v3}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 119
    invoke-interface {v1}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 121
    sget-object v1, Lcom/softworks/ytlite/UsageSync;->INSTANCE:Lcom/softworks/ytlite/UsageSync;

    invoke-virtual {v1, p1, p2}, Lcom/softworks/ytlite/UsageSync;->reportLogin(Landroid/content/Context;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 122
    :catchall_0
    move-exception v1

    .line 123
    :goto_1
    sget-object v1, Lcom/softworks/ytlite/q;->TAG:Ljava/lang/String;

    if-nez p2, :cond_1

    goto :goto_2

    :cond_1
    move-object v0, p2

    :goto_2
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "signed-in marked (email="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v2, ")"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 124
    return-void

    nop

    :array_0
    .array-data 1
        0xet
        -0x31t
        0xft
        0x2ct
        -0x44t
        0x26t
        -0x29t
    .end array-data

    :array_1
    .array-data 1
        0x6dt
        -0x60t
        0x61t
        0x58t
        -0x27t
        0x5et
        -0x5dt
        -0x26t
    .end array-data
.end method

.method public final requiresLogin(Landroid/content/Context;)Z
    .locals 2
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 88
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/q;->wasSignedIn(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    .line 89
    :cond_0
    invoke-virtual {p0, p1}, Lcom/softworks/ytlite/q;->hasSessionCookie(Landroid/content/Context;)Z

    move-result v0

    xor-int/2addr v0, v1

    return v0

    :array_0
    .array-data 1
        -0x5dt
        -0x4bt
        -0x22t
        -0x1et
        0x66t
        0x3ct
        -0x68t
    .end array-data

    :array_1
    .array-data 1
        -0x40t
        -0x26t
        -0x50t
        -0x6at
        0x3t
        0x44t
        -0x14t
        -0x19t
    .end array-data
.end method

.method public final showLogin(Landroid/content/Context;)V
    .locals 5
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

    .line 142
    nop

    .line 143
    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-class v2, Lx9/q4/c;

    invoke-direct {v0, p1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    move-object v2, v0

    .local v2, "$this$showLogin_u24lambda_u240":Landroid/content/Intent;
    const/4 v3, 0x0

    .line 144
    .local v3, "$i$a$-apply-q$showLogin$i$1":I
    const/high16 v4, 0x14000000

    invoke-virtual {v2, v4}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 145
    nop

    .line 143
    .end local v2    # "$this$showLogin_u24lambda_u240":Landroid/content/Intent;
    .end local v3    # "$i$a$-apply-q$showLogin$i$1":I
    nop

    .line 146
    .local v0, "i":Landroid/content/Intent;
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 147
    sget-object v2, Lcom/softworks/ytlite/q;->TAG:Ljava/lang/String;

    const/16 v3, 0x1b

    new-array v3, v3, [B

    fill-array-data v3, :array_2

    new-array v1, v1, [B

    fill-array-data v1, :array_3

    invoke-static {v3, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 148
    .end local v0    # "i":Landroid/content/Intent;
    :catchall_0
    move-exception v0

    .line 149
    .local v0, "t":Ljava/lang/Throwable;
    sget-object v1, Lcom/softworks/ytlite/q;->TAG:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "could not open login screen: "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 151
    .end local v0    # "t":Ljava/lang/Throwable;
    :goto_0
    return-void

    :array_0
    .array-data 1
        -0x6t
        -0x6ct
        -0x60t
        -0x3ct
        -0x6et
        0x24t
        0x37t
    .end array-data

    :array_1
    .array-data 1
        -0x67t
        -0x5t
        -0x32t
        -0x50t
        -0x9t
        0x5ct
        0x43t
        0x4dt
    .end array-data

    :array_2
    .array-data 1
        0x14t
        -0x19t
        0x76t
        0x41t
        -0x1ct
        -0x12t
        0x49t
        -0x19t
        0xct
        -0x13t
        0x31t
        0x5bt
        -0x17t
        -0x44t
        0x4bt
        -0x1dt
        0x16t
        -0x58t
        0x63t
        0x4dt
        -0x5t
        -0x45t
        0x4bt
        -0xbt
        0xct
        -0x13t
        0x75t
    .end array-data

    :array_3
    .array-data 1
        0x78t
        -0x78t
        0x11t
        0x28t
        -0x76t
        -0x32t
        0x2et
        -0x7at
    .end array-data
.end method

.method public final signedEmail(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const-string v0, ""

    const/4 v1, 0x7

    new-array v1, v1, [B

    fill-array-data v1, :array_0

    const/16 v2, 0x8

    new-array v2, v2, [B

    fill-array-data v2, :array_1

    invoke-static {v1, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 104
    nop

    .line 105
    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/q;->PREFS:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 106
    sget-object v2, Lcom/softworks/ytlite/q;->KEY_EMAIL:Ljava/lang/String;

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    if-nez v1, :cond_0

    .line 106
    goto :goto_0

    .line 105
    :cond_0
    move-object v0, v1

    .line 104
    :goto_0
    goto :goto_1

    .line 107
    :catchall_0
    move-exception v1

    .line 108
    .local v1, "_":Ljava/lang/Throwable;
    nop

    .line 104
    .end local v1    # "_":Ljava/lang/Throwable;
    :goto_1
    return-object v0

    :array_0
    .array-data 1
        0x76t
        0x1dt
        0x3et
        0x52t
        -0x4dt
        0x23t
        0x36t
    .end array-data

    :array_1
    .array-data 1
        0x15t
        0x72t
        0x50t
        0x26t
        -0x2at
        0x5bt
        0x42t
        -0xdt
    .end array-data
.end method

.method public final wasSignedIn(Landroid/content/Context;)Z
    .locals 3
    .param p1, "context"    # Landroid/content/Context;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 94
    nop

    .line 95
    const/4 v0, 0x0

    :try_start_0
    sget-object v1, Lcom/softworks/ytlite/q;->PREFS:Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 96
    sget-object v2, Lcom/softworks/ytlite/q;->KEY_SIGNED_IN:Ljava/lang/String;

    invoke-interface {v1, v2, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    .line 97
    :catchall_0
    move-exception v1

    .line 98
    .local v1, "_":Ljava/lang/Throwable;
    nop

    .line 94
    .end local v1    # "_":Ljava/lang/Throwable;
    :goto_0
    return v0

    :array_0
    .array-data 1
        0x6ft
        -0x7et
        -0x34t
        -0x39t
        -0x15t
        -0x35t
        0x41t
    .end array-data

    :array_1
    .array-data 1
        0xct
        -0x13t
        -0x5et
        -0x4dt
        -0x72t
        -0x4dt
        0x35t
        -0x80t
    .end array-data
.end method
