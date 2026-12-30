.class public final Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;
.super Landroid/content/ContextWrapper;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final packageManager:Lcom/guild/glory/updated/dbs3/engine/EnginePackageManager;

.field private final spoofResources$delegate:Lr1/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;[B)V
    .locals 2

    .line 1
    const-string v0, "base"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "certDer"

    .line 7
    .line 8
    invoke-static {p2, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0, p1}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    .line 12
    .line 13
    .line 14
    new-instance v0, Lo1/T;

    .line 15
    .line 16
    const/4 v1, 0x2

    .line 17
    invoke-direct {v0, v1, p1}, Lo1/T;-><init>(ILjava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0}, LY/h;->z(Lkotlin/jvm/functions/Function0;)Lr1/k;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->spoofResources$delegate:Lr1/d;

    .line 25
    .line 26
    new-instance p1, Lcom/guild/glory/updated/dbs3/engine/EnginePackageManager;

    .line 27
    .line 28
    invoke-direct {p1, p2}, Lcom/guild/glory/updated/dbs3/engine/EnginePackageManager;-><init>([B)V

    .line 29
    .line 30
    .line 31
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->packageManager:Lcom/guild/glory/updated/dbs3/engine/EnginePackageManager;

    .line 32
    .line 33
    return-void
.end method

.method public static synthetic a(Landroid/content/Context;)Lp1/v;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->spoofResources_delegate$lambda$0(Landroid/content/Context;)Lp1/v;

    move-result-object p0

    return-object p0
.end method

.method private final getSpoofResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->spoofResources$delegate:Lr1/d;

    .line 2
    .line 3
    invoke-interface {v0}, Lr1/d;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/content/res/Resources;

    .line 8
    .line 9
    return-object v0
.end method

.method private static final spoofResources_delegate$lambda$0(Landroid/content/Context;)Lp1/v;
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lp1/v;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const-string v2, "getAssets(...)"

    .line 12
    .line 13
    invoke-static {p0, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "getDisplayMetrics(...)"

    .line 21
    .line 22
    invoke-static {v2, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v3, "getConfiguration(...)"

    .line 30
    .line 31
    invoke-static {v0, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    invoke-direct {v1, p0, v2, v0}, Landroid/content/res/Resources;-><init>(Landroid/content/res/AssetManager;Landroid/util/DisplayMetrics;Landroid/content/res/Configuration;)V

    .line 35
    .line 36
    .line 37
    return-object v1
.end method


# virtual methods
.method public getPackageManager()Landroid/content/pm/PackageManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->packageManager:Lcom/guild/glory/updated/dbs3/engine/EnginePackageManager;

    .line 2
    .line 3
    return-object v0
.end method

.method public getPackageName()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "com.mroppy.guildglory"

    .line 2
    .line 3
    return-object v0
.end method

.method public getResources()Landroid/content/res/Resources;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;->getSpoofResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
