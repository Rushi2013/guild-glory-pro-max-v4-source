.class public final Lcom/softworks/ytlite/BridgeNames;
.super Ljava/lang/Object;
.source "BridgeNames.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBridgeNames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BridgeNames.kt\ncom/softworks/ytlite/BridgeNames\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0008\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ\u000e\u0010\u000c\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nJ \u0010\r\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/softworks/ytlite/BridgeNames;",
        "",
        "()V",
        "KEY_AMBIENT",
        "",
        "KEY_ENGINE",
        "KEY_FLAG_PREFIX",
        "PREFS",
        "ambient",
        "context",
        "Landroid/content/Context;",
        "engine",
        "flagPrefix",
        "name",
        "key",
        "len",
        "",
        "randomChars",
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
.field public static final INSTANCE:Lcom/softworks/ytlite/BridgeNames;

.field private static final KEY_AMBIENT:Ljava/lang/String;

.field private static final KEY_ENGINE:Ljava/lang/String;

.field private static final KEY_FLAG_PREFIX:Ljava/lang/String;

.field private static final PREFS:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const/16 v0, 0xc

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v2, v1, [B

    fill-array-data v2, :array_1

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/BridgeNames;->PREFS:Ljava/lang/String;

    const/4 v0, 0x6

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    new-array v2, v1, [B

    fill-array-data v2, :array_3

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/BridgeNames;->KEY_ENGINE:Ljava/lang/String;

    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_4

    new-array v2, v1, [B

    fill-array-data v2, :array_5

    invoke-static {v0, v2}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/BridgeNames;->KEY_AMBIENT:Ljava/lang/String;

    const/16 v0, 0xb

    new-array v0, v0, [B

    fill-array-data v0, :array_6

    new-array v1, v1, [B

    fill-array-data v1, :array_7

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/softworks/ytlite/BridgeNames;->KEY_FLAG_PREFIX:Ljava/lang/String;

    new-instance v0, Lcom/softworks/ytlite/BridgeNames;

    invoke-direct {v0}, Lcom/softworks/ytlite/BridgeNames;-><init>()V

    sput-object v0, Lcom/softworks/ytlite/BridgeNames;->INSTANCE:Lcom/softworks/ytlite/BridgeNames;

    return-void

    :array_0
    .array-data 1
        0x2ft
        -0x56t
        -0x13t
        -0x3ft
        0x6ft
        -0x75t
        -0x57t
        -0x29t
        0x2ct
        -0x4bt
        -0x1ft
        -0x2at
    .end array-data

    :array_1
    .array-data 1
        0x4dt
        -0x28t
        -0x7ct
        -0x5bt
        0x8t
        -0x12t
        -0xat
        -0x47t
    .end array-data

    :array_2
    .array-data 1
        0x70t
        0x36t
        0x1ct
        -0x32t
        -0x4bt
        0x79t
    .end array-data

    nop

    :array_3
    .array-data 1
        0x15t
        0x58t
        0x7bt
        -0x59t
        -0x25t
        0x1ct
        -0x70t
        -0x44t
    .end array-data

    :array_4
    .array-data 1
        0x2t
        -0x18t
        -0x75t
        0x39t
        0x2ct
        0x29t
        -0x4ft
    .end array-data

    :array_5
    .array-data 1
        0x63t
        -0x7bt
        -0x17t
        0x50t
        0x49t
        0x47t
        -0x3bt
        0xet
    .end array-data

    :array_6
    .array-data 1
        0x4et
        0x36t
        -0x4et
        0x62t
        -0x29t
        0x3et
        -0x7dt
        -0x31t
        0x4et
        0x33t
        -0x55t
    .end array-data

    :array_7
    .array-data 1
        0x28t
        0x5at
        -0x2dt
        0x5t
        -0x78t
        0x4et
        -0xft
        -0x56t
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final name(Landroid/content/Context;Ljava/lang/String;I)Ljava/lang/String;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;
    .param p2, "key"    # Ljava/lang/String;
    .param p3, "len"    # I

    .line 48
    nop

    .line 49
    sget-object v0, Lcom/softworks/ytlite/BridgeNames;->PREFS:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .local v0, "sp":Landroid/content/SharedPreferences;
    const/4 v1, 0x0

    invoke-interface {v0, p2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 62
    .local v1, "it":Ljava/lang/String;
    const/4 v2, 0x0

    .line 49
    .local v2, "$i$a$-let-BridgeNames$name$1":I
    return-object v1

    .line 50
    .end local v1    # "it":Ljava/lang/String;
    .end local v2    # "$i$a$-let-BridgeNames$name$1":I
    :cond_0
    invoke-direct {p0, p3}, Lcom/softworks/ytlite/BridgeNames;->randomChars(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "_"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 51
    .local v1, "n":Ljava/lang/String;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2, p2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 52
    return-object v1
.end method

.method private final randomChars(I)Ljava/lang/String;
    .locals 13
    .param p1, "len"    # I

    .line 56
    const/16 v0, 0x3e

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    .line 57
    .local v0, "chars":Ljava/lang/String;
    new-instance v1, Ljava/util/Random;

    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 58
    .local v1, "rnd":Ljava/util/Random;
    new-instance v2, Lkotlin/ranges/IntRange;

    const/4 v3, 0x1

    invoke-direct {v2, v3, p1}, Lkotlin/ranges/IntRange;-><init>(II)V

    move-object v4, v2

    check-cast v4, Ljava/lang/Iterable;

    const-string v2, ""

    move-object v5, v2

    check-cast v5, Ljava/lang/CharSequence;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    new-instance v2, Lcom/softworks/ytlite/BridgeNames$randomChars$1;

    invoke-direct {v2, v0, v1}, Lcom/softworks/ytlite/BridgeNames$randomChars$1;-><init>(Ljava/lang/String;Ljava/util/Random;)V

    move-object v10, v2

    check-cast v10, Lkotlin/jvm/functions/Function1;

    const/16 v11, 0x1e

    const/4 v12, 0x0

    invoke-static/range {v4 .. v12}, Lkotlin/collections/CollectionsKt;->joinToString$default(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    return-object v2

    nop

    :array_0
    .array-data 1
        -0x5ft
        -0x19t
        -0x80t
        0x53t
        0x57t
        0x38t
        0x61t
        -0x73t
        -0x57t
        -0x11t
        -0x78t
        0x5bt
        0x5ft
        0x30t
        0x69t
        -0x6bt
        -0x4ft
        -0x9t
        -0x70t
        0x43t
        0x47t
        0x28t
        0x71t
        -0x63t
        -0x47t
        -0x1t
        -0x5et
        0x75t
        0x71t
        0x1at
        0x43t
        -0x5dt
        -0x79t
        -0x33t
        -0x56t
        0x7dt
        0x79t
        0x12t
        0x4bt
        -0x55t
        -0x71t
        -0x2bt
        -0x4et
        0x65t
        0x61t
        0xat
        0x53t
        -0x4dt
        -0x69t
        -0x23t
        -0x46t
        0x6dt
        0x2t
        0x6ft
        0x34t
        -0x2at
        -0xct
        -0x50t
        -0x2bt
        0x0t
        0xat
        0x67t
    .end array-data

    nop

    :array_1
    .array-data 1
        -0x40t
        -0x7bt
        -0x1dt
        0x37t
        0x32t
        0x5et
        0x6t
        -0x1bt
    .end array-data
.end method


# virtual methods
.method public final ambient(Landroid/content/Context;)Ljava/lang/String;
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

    .line 35
    sget-object v0, Lcom/softworks/ytlite/BridgeNames;->KEY_AMBIENT:Ljava/lang/String;

    invoke-direct {p0, p1, v0, v1}, Lcom/softworks/ytlite/BridgeNames;->name(Landroid/content/Context;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :array_0
    .array-data 1
        -0x3at
        0x42t
        -0x7t
        0x78t
        -0x52t
        -0x4t
        0xdt
    .end array-data

    :array_1
    .array-data 1
        -0x5bt
        0x2dt
        -0x69t
        0xct
        -0x35t
        -0x7ct
        0x79t
        -0x6bt
    .end array-data
.end method

.method public final engine(Landroid/content/Context;)Ljava/lang/String;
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

    .line 32
    sget-object v0, Lcom/softworks/ytlite/BridgeNames;->KEY_ENGINE:Ljava/lang/String;

    invoke-direct {p0, p1, v0, v1}, Lcom/softworks/ytlite/BridgeNames;->name(Landroid/content/Context;Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    return-object v0

    nop

    :array_0
    .array-data 1
        0x41t
        -0x47t
        -0x18t
        0x51t
        0x9t
        0x1bt
        0x40t
    .end array-data

    :array_1
    .array-data 1
        0x22t
        -0x2at
        -0x7at
        0x25t
        0x6ct
        0x63t
        0x34t
        0x3ft
    .end array-data
.end method

.method public final flagPrefix(Landroid/content/Context;)Ljava/lang/String;
    .locals 4
    .param p1, "context"    # Landroid/content/Context;

    .line 41
    const/4 v0, 0x7

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    const/16 v1, 0x8

    new-array v1, v1, [B

    fill-array-data v1, :array_1

    invoke-static {v0, v1}, Lcom/softworks/ytlite/StringFog;->decrypt([B[B)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    sget-object v0, Lcom/softworks/ytlite/BridgeNames;->PREFS:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 41
    .local v0, "sp":Landroid/content/SharedPreferences;
    sget-object v1, Lcom/softworks/ytlite/BridgeNames;->KEY_FLAG_PREFIX:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 62
    .local v1, "it":Ljava/lang/String;
    const/4 v2, 0x0

    .line 41
    .local v2, "$i$a$-let-BridgeNames$flagPrefix$1":I
    return-object v1

    .line 42
    .end local v1    # "it":Ljava/lang/String;
    .end local v2    # "$i$a$-let-BridgeNames$flagPrefix$1":I
    :cond_0
    const/4 v1, 0x6

    invoke-direct {p0, v1}, Lcom/softworks/ytlite/BridgeNames;->randomChars(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "_"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 43
    .local v1, "p":Ljava/lang/String;
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    sget-object v3, Lcom/softworks/ytlite/BridgeNames;->KEY_FLAG_PREFIX:Ljava/lang/String;

    invoke-interface {v2, v3, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 44
    return-object v1

    :array_0
    .array-data 1
        0x27t
        0x60t
        -0x4ft
        0x71t
        -0x31t
        0x1et
        0x48t
    .end array-data

    :array_1
    .array-data 1
        0x44t
        0xft
        -0x21t
        0x5t
        -0x56t
        0x66t
        0x3ct
        0x4dt
    .end array-data
.end method
