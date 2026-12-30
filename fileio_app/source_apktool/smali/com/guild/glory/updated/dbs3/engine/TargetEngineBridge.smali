.class public final Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final $stable:I = 0x8

.field public static final Companion:Lp1/F;

.field private static final DATA_DIR:Ljava/lang/String; = "oppy_core"

.field private static final DEAD_SQUAD_GRACE_MS:J = 0x4e20L

.field private static final DEFAULT_SETTINGS_JSON:Ljava/lang/String; = "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"

.field private static final ENGINE_DOWN_GRACE_MS:J = 0x3a98L

.field private static final HEALTHY_RESET_MS:J = 0x1d4c0L

.field private static final HONOR_REFRESH_INTERVAL_MS:J = 0xea60L

.field private static final HONOR_REFRESH_TIMEOUT_MS:J = 0x7530L

.field private static final HONOR_RETRY_MS:J = 0x3a98L

.field public static final MODE_BR_CLASSIC:Ljava/lang/String; = "BR_CLASSIC"

.field public static final MODE_BR_RANK:Ljava/lang/String; = "BR_RANK"

.field private static final RECOVERY_BACKOFF_MS:[J

.field private static final RECOVERY_FORCE_STOP_MS:J = 0x16e360L

.field private static final TAG:Ljava/lang/String; = "TargetEngineBridge"

.field private static volatile instance:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;


# instance fields
.field private final accountsFile:Ljava/io/File;

.field private activeMode:Ljava/lang/String;

.field private final appContext:Landroid/content/Context;

.field private final deadSquadSince:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private final executor:Ljava/util/concurrent/ExecutorService;

.field private healthySince:J

.field private final honorCache:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final honorCacheFile:Ljava/io/File;

.field private honorNextRefreshAt:J

.field private honorRefreshActive:Z

.field private honorRefreshDeadline:J

.field private initAttempted:Z

.field private volatile lastError:Ljava/lang/String;

.field private lastV9Accounts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lp1/G;",
            ">;"
        }
    .end annotation
.end field

.field private lastV9Signature:Ljava/lang/String;

.field private nativeAccountsSynced:Z

.field private volatile ready:Z

.field private recoveryAttempts:I

.field private final recoveryLogs:Ls1/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ls1/j;"
        }
    .end annotation
.end field

.field private recoveryNextAllowedAt:J

.field private recoveryStopStartedAt:J

.field private recoveryStopping:Z

.field private sessionStartedAt:J

.field private targetFields:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lp1/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lp1/F;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    new-array v0, v0, [J

    .line 10
    .line 11
    fill-array-data v0, :array_0

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->RECOVERY_BACKOFF_MS:[J

    .line 15
    .line 16
    return-void

    .line 17
    :array_0
    .array-data 8
        0x3a98
        0x7530
        0xea60
        0x1d4c0
    .end array-data
.end method

.method private constructor <init>(Landroid/content/Context;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->appContext:Landroid/content/Context;

    .line 5
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v2

    const-string v3, "accounts.json"

    invoke-direct {v1, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountsFile:Ljava/io/File;

    .line 6
    new-instance v1, Ljava/io/File;

    invoke-virtual {p1}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object p1

    const-string v2, "honor_cache.json"

    invoke-direct {v1, p1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCacheFile:Ljava/io/File;

    .line 7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 8
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 9
    sget-object p1, Ls1/t;->d:Ls1/t;

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 10
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 11
    new-instance p1, Ls1/j;

    invoke-direct {p1}, Ls1/j;-><init>()V

    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 12
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->loadHonorCacheLocked()V

    .line 13
    new-instance p1, Lp1/C;

    const/4 v1, 0x1

    invoke-direct {p1, p0, v1}, Lp1/C;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;I)V

    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;LD1/f;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method private static final _init_$lambda$0(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ensureInitializedLocked()Z

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->requestHonorRefresh$lambda$18(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void
.end method

.method public static final synthetic access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;
    .locals 1

    .line 1
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->instance:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final synthetic access$setInstance$cp(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 0

    .line 1
    sput-object p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->instance:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 2
    .line 3
    return-void
.end method

.method private final accountSignature(Ljava/util/List;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp1/G;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v4, Lo1/S;

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    invoke-direct {v4, v0}, Lo1/S;-><init>(I)V

    .line 5
    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const-string v1, "\u0001"

    .line 10
    .line 11
    const/16 v5, 0x1e

    .line 12
    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v5}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method private static final accountSignature$lambda$16(Lp1/G;)Ljava/lang/CharSequence;
    .locals 3

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Lp1/G;->a:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string v1, "\u0002"

    .line 17
    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    iget-object v2, p0, Lp1/G;->b:Ljava/lang/String;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    iget-object v2, p0, Lp1/G;->c:Ljava/lang/String;

    .line 30
    .line 31
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    iget-object p0, p0, Lp1/G;->d:Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0
.end method

.method private final accountsJson(Ljava/util/List;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp1/G;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    new-instance v0, Lorg/json/JSONArray;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_9

    .line 15
    .line 16
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lp1/G;

    .line 21
    .line 22
    iget-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 23
    .line 24
    iget-object v3, v1, Lp1/G;->a:Ljava/lang/String;

    .line 25
    .line 26
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    check-cast v2, Lp1/a;

    .line 31
    .line 32
    new-instance v3, Lorg/json/JSONObject;

    .line 33
    .line 34
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 35
    .line 36
    .line 37
    const-string v4, "uid"

    .line 38
    .line 39
    iget-object v5, v1, Lp1/G;->a:Ljava/lang/String;

    .line 40
    .line 41
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 42
    .line 43
    .line 44
    const-string v4, "pass"

    .line 45
    .line 46
    iget-object v5, v1, Lp1/G;->b:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 49
    .line 50
    .line 51
    const-string v4, "name"

    .line 52
    .line 53
    iget-object v5, v1, Lp1/G;->c:Ljava/lang/String;

    .line 54
    .line 55
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    .line 57
    .line 58
    const-string v4, "region"

    .line 59
    .line 60
    iget-object v1, v1, Lp1/G;->d:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 63
    .line 64
    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    iget-object v1, v2, Lp1/a;->g:Ljava/lang/Long;

    .line 68
    .line 69
    if-nez v1, :cond_1

    .line 70
    .line 71
    :cond_0
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 72
    .line 73
    :cond_1
    const-string v4, "ingame_id"

    .line 74
    .line 75
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 76
    .line 77
    .line 78
    if-eqz v2, :cond_2

    .line 79
    .line 80
    iget-boolean v1, v2, Lp1/a;->h:Z

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const/4 v1, 0x1

    .line 84
    :goto_1
    const-string v4, "enabled"

    .line 85
    .line 86
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 87
    .line 88
    .line 89
    if-eqz v2, :cond_3

    .line 90
    .line 91
    iget-object v1, v2, Lp1/a;->d:Ljava/lang/Integer;

    .line 92
    .line 93
    if-nez v1, :cond_4

    .line 94
    .line 95
    :cond_3
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 96
    .line 97
    :cond_4
    const-string v4, "honor_score"

    .line 98
    .line 99
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 100
    .line 101
    .line 102
    if-eqz v2, :cond_5

    .line 103
    .line 104
    iget-object v1, v2, Lp1/a;->e:Ljava/lang/Integer;

    .line 105
    .line 106
    if-nez v1, :cond_6

    .line 107
    .line 108
    :cond_5
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 109
    .line 110
    :cond_6
    const-string v4, "br_rank"

    .line 111
    .line 112
    invoke-virtual {v3, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 113
    .line 114
    .line 115
    if-eqz v2, :cond_7

    .line 116
    .line 117
    iget-object v1, v2, Lp1/a;->f:Ljava/lang/Integer;

    .line 118
    .line 119
    if-nez v1, :cond_8

    .line 120
    .line 121
    :cond_7
    sget-object v1, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 122
    .line 123
    :cond_8
    const-string v2, "level"

    .line 124
    .line 125
    invoke-virtual {v3, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_9
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const-string v0, "toString(...)"

    .line 137
    .line 138
    invoke-static {p1, v0}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    return-object p1
.end method

.method private final addRecoveryLogLocked(Ljava/lang/String;)V
    .locals 4

    .line 1
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "HH:mm:ss"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Ljava/util/Date;

    .line 11
    .line 12
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 20
    .line 21
    new-instance v2, Ljava/lang/StringBuilder;

    .line 22
    .line 23
    const-string v3, "["

    .line 24
    .line 25
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    const-string v0, "] "

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    invoke-virtual {v1, p1}, Ls1/j;->addLast(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :goto_0
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 47
    .line 48
    invoke-virtual {p1}, Ls1/j;->a()I

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/16 v0, 0x8

    .line 53
    .line 54
    if-le p1, v0, :cond_0

    .line 55
    .line 56
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 57
    .line 58
    invoke-virtual {p1}, Ls1/j;->removeFirst()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_0
    return-void
.end method

.method public static synthetic b(Lp1/G;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountSignature$lambda$16(Lp1/G;)Ljava/lang/CharSequence;

    move-result-object p0

    return-object p0
.end method

.method private final beginRecoveryLocked(Ljava/lang/String;JZ)Z
    .locals 4

    .line 1
    iget v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 2
    .line 3
    add-int/lit8 v1, v0, 0x1

    .line 4
    .line 5
    iput v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 6
    .line 7
    sget-object v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->RECOVERY_BACKOFF_MS:[J

    .line 8
    .line 9
    array-length v2, v1

    .line 10
    const/4 v3, 0x1

    .line 11
    sub-int/2addr v2, v3

    .line 12
    if-le v0, v2, :cond_0

    .line 13
    .line 14
    move v0, v2

    .line 15
    :cond_0
    aget-wide v0, v1, v0

    .line 16
    .line 17
    add-long/2addr v0, p2

    .line 18
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 19
    .line 20
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 21
    .line 22
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 23
    .line 24
    .line 25
    const-wide/16 v0, 0x0

    .line 26
    .line 27
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 28
    .line 29
    const/4 v0, 0x0

    .line 30
    if-eqz p4, :cond_1

    .line 31
    .line 32
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 33
    .line 34
    invoke-direct {p0, p1, p2, p3}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->restartRecoveredLocked(Ljava/lang/String;J)Z

    .line 35
    .line 36
    .line 37
    move-result p1

    .line 38
    return p1

    .line 39
    :cond_1
    iput-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 40
    .line 41
    iput-wide p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 42
    .line 43
    :try_start_0
    invoke-static {v0, v0}, Lcom/mroppy/guildglory/core/NativeCore;->stopMatches(IZ)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception p1

    .line 48
    const-string p2, "TargetEngineBridge"

    .line 49
    .line 50
    const-string p3, "auto-reconnect stop failed"

    .line 51
    .line 52
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 53
    .line 54
    .line 55
    :try_start_1
    invoke-static {v0, v3}, Lcom/mroppy/guildglory/core/NativeCore;->stopMatches(IZ)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 56
    .line 57
    .line 58
    :catchall_1
    :goto_0
    return v0
.end method

.method public static synthetic c(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)Lp1/H;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->poll$lambda$29(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)Lp1/H;

    move-result-object p0

    return-object p0
.end method

.method private final cancelHonorRefreshLocked()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 3
    .line 4
    const-wide/16 v0, 0x0

    .line 5
    .line 6
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 7
    .line 8
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 9
    .line 10
    return-void
.end method

.method private final cancelRecoveryLocked()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 6
    .line 7
    const-wide/16 v1, 0x0

    .line 8
    .line 9
    iput-wide v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 10
    .line 11
    iput v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 12
    .line 13
    iput-wide v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 14
    .line 15
    iput-wide v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 16
    .line 17
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method private static final clearLogs$lambda$40(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    :try_start_0
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->clearConsole()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :catchall_0
    move-exception v0

    .line 11
    const-string v1, "TargetEngineBridge"

    .line 12
    .line 13
    const-string v2, "clearConsole failed"

    .line 14
    .line 15
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 16
    .line 17
    .line 18
    :goto_0
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 19
    .line 20
    invoke-virtual {p0}, Ls1/j;->clear()V

    .line 21
    .line 22
    .line 23
    return-void
.end method

.method private final copyBundledLicenseLocked(Ljava/io/File;)V
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    const-string v1, ".oppy_lic.dat"

    .line 4
    .line 5
    invoke-direct {v0, p1, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->appContext:Landroid/content/Context;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    const-string v1, "oppy_lic.dat"

    .line 15
    .line 16
    invoke-virtual {p1, v1}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 17
    .line 18
    .line 19
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    :try_start_1
    new-instance v1, Ljava/io/FileOutputStream;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 23
    .line 24
    .line 25
    :try_start_2
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    const/16 v2, 0x2000

    .line 29
    .line 30
    invoke-static {p1, v1, v2}, Li0/c;->l(Ljava/io/InputStream;Ljava/io/OutputStream;I)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 31
    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    :try_start_3
    invoke-static {v1, v2}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 35
    .line 36
    .line 37
    :try_start_4
    invoke-static {p1, v2}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 38
    .line 39
    .line 40
    const/4 p1, 0x1

    .line 41
    invoke-virtual {v0, p1, p1}, Ljava/io/File;->setReadable(ZZ)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 42
    .line 43
    .line 44
    goto :goto_2

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    goto :goto_1

    .line 47
    :catchall_1
    move-exception v0

    .line 48
    goto :goto_0

    .line 49
    :catchall_2
    move-exception v0

    .line 50
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 51
    :catchall_3
    move-exception v2

    .line 52
    :try_start_6
    invoke-static {v1, v0}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 53
    .line 54
    .line 55
    throw v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 56
    :goto_0
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 57
    :catchall_4
    move-exception v1

    .line 58
    :try_start_8
    invoke-static {p1, v0}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 59
    .line 60
    .line 61
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 62
    :goto_1
    const-string v0, "TargetEngineBridge"

    .line 63
    .line 64
    const-string v1, "license asset copy failed"

    .line 65
    .line 66
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 67
    .line 68
    .line 69
    :goto_2
    return-void
.end method

.method public static synthetic d(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->clearLogs$lambda$40(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void
.end method

.method public static synthetic e(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/util/List;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->importAccounts$lambda$57(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/util/List;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private final ensureInitializedLocked()Z
    .locals 11

    .line 1
    const-string v0, "OK"

    .line 2
    .line 3
    const-string v1, "TargetEngineBridge"

    .line 4
    .line 5
    const-string v2, "Target engine init failed: "

    .line 6
    .line 7
    iget-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->initAttempted:Z

    .line 8
    .line 9
    if-eqz v3, :cond_0

    .line 10
    .line 11
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 12
    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v3, 0x1

    .line 15
    iput-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->initAttempted:Z

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    :try_start_0
    new-instance v5, Ljava/io/File;

    .line 19
    .line 20
    iget-object v6, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->appContext:Landroid/content/Context;

    .line 21
    .line 22
    invoke-virtual {v6}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 23
    .line 24
    .line 25
    move-result-object v6

    .line 26
    const-string v7, "oppy_core"

    .line 27
    .line 28
    invoke-direct {v5, v6, v7}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v5}, Ljava/io/File;->mkdirs()Z

    .line 32
    .line 33
    .line 34
    invoke-direct {p0, v5}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->copyBundledLicenseLocked(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 35
    .line 36
    .line 37
    const/4 v6, 0x0

    .line 38
    :try_start_1
    iget-object v7, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->appContext:Landroid/content/Context;

    .line 39
    .line 40
    invoke-virtual {v7}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    .line 41
    .line 42
    .line 43
    move-result-object v7

    .line 44
    const-string v8, "target_cert.der"

    .line 45
    .line 46
    invoke-virtual {v7, v8}, Landroid/content/res/AssetManager;->open(Ljava/lang/String;)Ljava/io/InputStream;

    .line 47
    .line 48
    .line 49
    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    :try_start_2
    invoke-static {v7}, LD1/i;->b(Ljava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v7}, Li0/c;->D(Ljava/io/InputStream;)[B

    .line 54
    .line 55
    .line 56
    move-result-object v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 57
    :try_start_3
    invoke-static {v7, v6}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 58
    .line 59
    .line 60
    goto :goto_1

    .line 61
    :catchall_0
    move-exception v7

    .line 62
    goto :goto_0

    .line 63
    :catchall_1
    move-exception v8

    .line 64
    :try_start_4
    throw v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 65
    :catchall_2
    move-exception v9

    .line 66
    :try_start_5
    invoke-static {v7, v8}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 67
    .line 68
    .line 69
    throw v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 70
    :goto_0
    :try_start_6
    const-string v8, "target cert asset missing"

    .line 71
    .line 72
    invoke-static {v1, v8, v7}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 73
    .line 74
    .line 75
    new-array v8, v4, [B

    .line 76
    .line 77
    :goto_1
    new-instance v7, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;

    .line 78
    .line 79
    iget-object v9, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->appContext:Landroid/content/Context;

    .line 80
    .line 81
    const-string v10, "appContext"

    .line 82
    .line 83
    invoke-static {v9, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-direct {v7, v9, v8}, Lcom/guild/glory/updated/dbs3/engine/EngineSpoofContext;-><init>(Landroid/content/Context;[B)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v5

    .line 93
    invoke-static {v7, v5}, Lcom/mroppy/guildglory/core/NativeCore;->init(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    invoke-static {v5, v0}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 98
    .line 99
    .line 100
    move-result v7

    .line 101
    if-nez v7, :cond_2

    .line 102
    .line 103
    invoke-static {v5}, LD1/i;->b(Ljava/lang/Object;)V

    .line 104
    .line 105
    .line 106
    invoke-static {v5, v0, v4}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-eqz v0, :cond_1

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_1
    iput-boolean v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 114
    .line 115
    invoke-virtual {v2, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 120
    .line 121
    move v3, v4

    .line 122
    goto :goto_6

    .line 123
    :catchall_3
    move-exception v0

    .line 124
    goto :goto_7

    .line 125
    :cond_2
    :goto_2
    iput-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 126
    .line 127
    iput-object v6, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 128
    .line 129
    :try_start_7
    const-string v0, "MR. OPPY"

    .line 130
    .line 131
    invoke-static {v0}, Lcom/mroppy/guildglory/core/NativeCore;->verifyCredit(Ljava/lang/String;)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 132
    .line 133
    .line 134
    goto :goto_3

    .line 135
    :catchall_4
    move-exception v0

    .line 136
    :try_start_8
    const-string v2, "verifyCredit failed"

    .line 137
    .line 138
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 139
    .line 140
    .line 141
    :goto_3
    :try_start_9
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->checkSavedLicense()Ljava/lang/String;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 142
    .line 143
    .line 144
    goto :goto_4

    .line 145
    :catchall_5
    move-exception v0

    .line 146
    :try_start_a
    const-string v2, "checkSavedLicense failed"

    .line 147
    .line 148
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 149
    .line 150
    .line 151
    :goto_4
    :try_start_b
    const-string v0, "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"

    .line 152
    .line 153
    invoke-static {v0}, Lcom/mroppy/guildglory/core/NativeCore;->updateSettingsJson(Ljava/lang/String;)Z
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    .line 154
    .line 155
    .line 156
    goto :goto_5

    .line 157
    :catchall_6
    move-exception v0

    .line 158
    :try_start_c
    const-string v2, "updateSettingsJson failed"

    .line 159
    .line 160
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    .line 161
    .line 162
    .line 163
    :goto_5
    :try_start_d
    new-instance v0, Lorg/json/JSONObject;

    .line 164
    .line 165
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->getSnapshot()Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v2

    .line 169
    invoke-direct {v0, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->parseNativeAccounts(Lorg/json/JSONObject;)Ljava/util/List;

    .line 173
    .line 174
    .line 175
    move-result-object v0

    .line 176
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recordTargetFields(Ljava/util/List;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    .line 177
    .line 178
    .line 179
    goto :goto_6

    .line 180
    :catchall_7
    move-exception v0

    .line 181
    :try_start_e
    const-string v2, "initial snapshot parse failed"

    .line 182
    .line 183
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_3

    .line 184
    .line 185
    .line 186
    :goto_6
    move v4, v3

    .line 187
    goto :goto_8

    .line 188
    :goto_7
    iput-boolean v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 189
    .line 190
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-nez v2, :cond_3

    .line 195
    .line 196
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object v2

    .line 204
    :cond_3
    const-string v3, "Target engine unavailable: "

    .line 205
    .line 206
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    iput-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 211
    .line 212
    const-string v2, "Native init failed"

    .line 213
    .line 214
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 215
    .line 216
    .line 217
    :goto_8
    return v4
.end method

.method private static final exportAccounts$lambda$46(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/io/File;)Ljava/lang/String;
    .locals 9

    .line 1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ensureInitializedLocked()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 8
    .line 9
    if-nez p0, :cond_0

    .line 10
    .line 11
    const-string p0, "Engine not ready"

    .line 12
    .line 13
    :cond_0
    return-object p0

    .line 14
    :cond_1
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_3

    .line 20
    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_2

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_2
    move-object v0, v1

    .line 29
    :goto_0
    if-nez v0, :cond_4

    .line 30
    .line 31
    :cond_3
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 32
    .line 33
    :cond_4
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_5

    .line 38
    .line 39
    const-string p0, "No accounts to export"

    .line 40
    .line 41
    return-object p0

    .line 42
    :cond_5
    new-instance v2, Lorg/json/JSONArray;

    .line 43
    .line 44
    invoke-direct {v2}, Lorg/json/JSONArray;-><init>()V

    .line 45
    .line 46
    .line 47
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    const/4 v4, 0x1

    .line 56
    if-eqz v3, :cond_14

    .line 57
    .line 58
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    check-cast v3, Lp1/G;

    .line 63
    .line 64
    iget-object v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 65
    .line 66
    iget-object v6, v3, Lp1/G;->a:Ljava/lang/String;

    .line 67
    .line 68
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    check-cast v5, Lp1/a;

    .line 73
    .line 74
    new-instance v6, Lorg/json/JSONObject;

    .line 75
    .line 76
    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    .line 77
    .line 78
    .line 79
    iget-object v7, v3, Lp1/G;->a:Ljava/lang/String;

    .line 80
    .line 81
    const-string v8, "uid"

    .line 82
    .line 83
    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 84
    .line 85
    .line 86
    iget-object v7, v3, Lp1/G;->b:Ljava/lang/String;

    .line 87
    .line 88
    const-string v8, "password"

    .line 89
    .line 90
    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 91
    .line 92
    .line 93
    iget-object v7, v3, Lp1/G;->c:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v7}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    if-eqz v8, :cond_7

    .line 100
    .line 101
    if-eqz v5, :cond_6

    .line 102
    .line 103
    iget-object v7, v5, Lp1/a;->b:Ljava/lang/String;

    .line 104
    .line 105
    if-nez v7, :cond_7

    .line 106
    .line 107
    :cond_6
    const-string v7, "Guest"

    .line 108
    .line 109
    :cond_7
    const-string v8, "name"

    .line 110
    .line 111
    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 112
    .line 113
    .line 114
    iget-object v7, v3, Lp1/G;->d:Ljava/lang/String;

    .line 115
    .line 116
    invoke-static {v7}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_9

    .line 121
    .line 122
    if-eqz v5, :cond_8

    .line 123
    .line 124
    iget-object v7, v5, Lp1/a;->c:Ljava/lang/String;

    .line 125
    .line 126
    if-nez v7, :cond_9

    .line 127
    .line 128
    :cond_8
    const-string v7, "IND"

    .line 129
    .line 130
    :cond_9
    const-string v8, "region"

    .line 131
    .line 132
    invoke-virtual {v6, v8, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 133
    .line 134
    .line 135
    if-eqz v5, :cond_a

    .line 136
    .line 137
    iget-object v7, v5, Lp1/a;->d:Ljava/lang/Integer;

    .line 138
    .line 139
    if-nez v7, :cond_b

    .line 140
    .line 141
    :cond_a
    iget-object v7, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 142
    .line 143
    iget-object v3, v3, Lp1/G;->a:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    move-object v7, v3

    .line 150
    check-cast v7, Ljava/lang/Integer;

    .line 151
    .line 152
    :cond_b
    if-nez v7, :cond_c

    .line 153
    .line 154
    sget-object v7, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 155
    .line 156
    :cond_c
    const-string v3, "honor_score"

    .line 157
    .line 158
    invoke-virtual {v6, v3, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 159
    .line 160
    .line 161
    if-eqz v5, :cond_d

    .line 162
    .line 163
    iget-object v3, v5, Lp1/a;->e:Ljava/lang/Integer;

    .line 164
    .line 165
    if-nez v3, :cond_e

    .line 166
    .line 167
    :cond_d
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 168
    .line 169
    :cond_e
    const-string v7, "br_rank"

    .line 170
    .line 171
    invoke-virtual {v6, v7, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 172
    .line 173
    .line 174
    if-eqz v5, :cond_f

    .line 175
    .line 176
    iget-object v3, v5, Lp1/a;->f:Ljava/lang/Integer;

    .line 177
    .line 178
    if-nez v3, :cond_10

    .line 179
    .line 180
    :cond_f
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 181
    .line 182
    :cond_10
    const-string v7, "level"

    .line 183
    .line 184
    invoke-virtual {v6, v7, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 185
    .line 186
    .line 187
    if-eqz v5, :cond_11

    .line 188
    .line 189
    iget-object v3, v5, Lp1/a;->g:Ljava/lang/Long;

    .line 190
    .line 191
    if-nez v3, :cond_12

    .line 192
    .line 193
    :cond_11
    sget-object v3, Lorg/json/JSONObject;->NULL:Ljava/lang/Object;

    .line 194
    .line 195
    :cond_12
    const-string v7, "ingame_id"

    .line 196
    .line 197
    invoke-virtual {v6, v7, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 198
    .line 199
    .line 200
    if-eqz v5, :cond_13

    .line 201
    .line 202
    iget-boolean v4, v5, Lp1/a;->h:Z

    .line 203
    .line 204
    :cond_13
    const-string v3, "enabled"

    .line 205
    .line 206
    invoke-virtual {v6, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 207
    .line 208
    .line 209
    invoke-virtual {v2, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 210
    .line 211
    .line 212
    goto/16 :goto_1

    .line 213
    .line 214
    :cond_14
    new-instance v0, Lorg/json/JSONObject;

    .line 215
    .line 216
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 217
    .line 218
    .line 219
    const-string v3, "format"

    .line 220
    .line 221
    const-string v5, "dbs_accounts"

    .line 222
    .line 223
    invoke-virtual {v0, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 224
    .line 225
    .line 226
    const-string v3, "version"

    .line 227
    .line 228
    invoke-virtual {v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 229
    .line 230
    .line 231
    new-instance v3, Ljava/text/SimpleDateFormat;

    .line 232
    .line 233
    const-string v4, "yyyy-MM-dd\'T\'HH:mm:ssZ"

    .line 234
    .line 235
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 236
    .line 237
    invoke-direct {v3, v4, v5}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 238
    .line 239
    .line 240
    new-instance v4, Ljava/util/Date;

    .line 241
    .line 242
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v3, v4}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    const-string v4, "exported_at"

    .line 250
    .line 251
    invoke-virtual {v0, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 252
    .line 253
    .line 254
    const-string v3, "accounts"

    .line 255
    .line 256
    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 257
    .line 258
    .line 259
    :try_start_0
    invoke-virtual {p1}, Ljava/io/File;->getParentFile()Ljava/io/File;

    .line 260
    .line 261
    .line 262
    move-result-object v2

    .line 263
    if-eqz v2, :cond_15

    .line 264
    .line 265
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 266
    .line 267
    .line 268
    move-result v3

    .line 269
    if-nez v3, :cond_15

    .line 270
    .line 271
    invoke-virtual {v2}, Ljava/io/File;->mkdirs()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 272
    .line 273
    .line 274
    goto :goto_2

    .line 275
    :catchall_0
    move-exception p1

    .line 276
    goto :goto_4

    .line 277
    :cond_15
    :goto_2
    const-string v3, ".tmp"

    .line 278
    .line 279
    if-eqz v2, :cond_16

    .line 280
    .line 281
    :try_start_1
    new-instance v4, Ljava/io/File;

    .line 282
    .line 283
    invoke-virtual {p1}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 284
    .line 285
    .line 286
    move-result-object v5

    .line 287
    new-instance v6, Ljava/lang/StringBuilder;

    .line 288
    .line 289
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 293
    .line 294
    .line 295
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v3

    .line 302
    invoke-direct {v4, v2, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 303
    .line 304
    .line 305
    goto :goto_3

    .line 306
    :cond_16
    new-instance v4, Ljava/io/File;

    .line 307
    .line 308
    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    move-result-object v2

    .line 312
    new-instance v5, Ljava/lang/StringBuilder;

    .line 313
    .line 314
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 315
    .line 316
    .line 317
    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    .line 319
    .line 320
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 321
    .line 322
    .line 323
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v2

    .line 327
    invoke-direct {v4, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    :goto_3
    new-instance v2, Ljava/io/FileOutputStream;

    .line 331
    .line 332
    invoke-direct {v2, v4}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 333
    .line 334
    .line 335
    const/4 v3, 0x2

    .line 336
    :try_start_2
    invoke-virtual {v0, v3}, Lorg/json/JSONObject;->toString(I)Ljava/lang/String;

    .line 337
    .line 338
    .line 339
    move-result-object v0

    .line 340
    const-string v3, "toString(...)"

    .line 341
    .line 342
    invoke-static {v0, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 343
    .line 344
    .line 345
    sget-object v3, LL1/a;->a:Ljava/nio/charset/Charset;

    .line 346
    .line 347
    invoke-virtual {v0, v3}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    const-string v3, "getBytes(...)"

    .line 352
    .line 353
    invoke-static {v0, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {v2, v0}, Ljava/io/FileOutputStream;->write([B)V

    .line 357
    .line 358
    .line 359
    invoke-virtual {v2}, Ljava/io/OutputStream;->flush()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 360
    .line 361
    .line 362
    :try_start_3
    invoke-virtual {v2}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    .line 363
    .line 364
    .line 365
    move-result-object v0

    .line 366
    invoke-virtual {v0}, Ljava/io/FileDescriptor;->sync()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 367
    .line 368
    .line 369
    :catchall_1
    :try_start_4
    invoke-static {v2, v1}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 370
    .line 371
    .line 372
    invoke-virtual {v4, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    if-nez v0, :cond_18

    .line 377
    .line 378
    invoke-static {v4, p1}, LB1/k;->P(Ljava/io/File;Ljava/io/File;)V

    .line 379
    .line 380
    .line 381
    invoke-virtual {v4}, Ljava/io/File;->delete()Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 382
    .line 383
    .line 384
    goto :goto_5

    .line 385
    :catchall_2
    move-exception p1

    .line 386
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 387
    :catchall_3
    move-exception v0

    .line 388
    :try_start_6
    invoke-static {v2, p1}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 389
    .line 390
    .line 391
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 392
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 393
    .line 394
    .line 395
    move-result-object v0

    .line 396
    if-nez v0, :cond_17

    .line 397
    .line 398
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 399
    .line 400
    .line 401
    move-result-object p1

    .line 402
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    :cond_17
    const-string p1, "Export failed: "

    .line 407
    .line 408
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 409
    .line 410
    .line 411
    move-result-object p1

    .line 412
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 413
    .line 414
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 415
    .line 416
    :cond_18
    :goto_5
    return-object v1
.end method

.method public static synthetic f(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->start$lambda$38(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic g(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->_init_$lambda$0(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V

    return-void
.end method

.method public static synthetic h(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->submitStop$lambda$39(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V

    return-void
.end method

.method private final handleAutoRecoveryLocked(Lp1/H;J)Z
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-boolean v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    const-wide/16 v4, 0x3a98

    .line 11
    .line 12
    if-eqz v2, :cond_5

    .line 13
    .line 14
    iget-boolean v2, p1, Lp1/H;->b:Z

    .line 15
    .line 16
    if-nez v2, :cond_1

    .line 17
    .line 18
    invoke-direct {p0, v0, p2, p3}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->restartRecoveredLocked(Ljava/lang/String;J)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_1
    iget-boolean p1, p1, Lp1/H;->c:Z

    .line 24
    .line 25
    if-nez p1, :cond_2

    .line 26
    .line 27
    iget-wide v6, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 28
    .line 29
    sub-long v6, p2, v6

    .line 30
    .line 31
    cmp-long p1, v6, v4

    .line 32
    .line 33
    if-gez p1, :cond_3

    .line 34
    .line 35
    :cond_2
    iget-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 36
    .line 37
    sub-long/2addr p2, v4

    .line 38
    const-wide/32 v4, 0x16e360

    .line 39
    .line 40
    .line 41
    cmp-long p1, p2, v4

    .line 42
    .line 43
    if-ltz p1, :cond_4

    .line 44
    .line 45
    :cond_3
    :try_start_0
    invoke-static {v1, v3}, Lcom/mroppy/guildglory/core/NativeCore;->stopMatches(IZ)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception p1

    .line 50
    const-string p2, "TargetEngineBridge"

    .line 51
    .line 52
    const-string p3, "auto-reconnect force stop failed"

    .line 53
    .line 54
    invoke-static {p2, p3, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 55
    .line 56
    .line 57
    :cond_4
    :goto_0
    return v1

    .line 58
    :cond_5
    iget-boolean v2, p1, Lp1/H;->b:Z

    .line 59
    .line 60
    iget-object v6, p1, Lp1/H;->k:Ljava/util/List;

    .line 61
    .line 62
    iget-boolean p1, p1, Lp1/H;->c:Z

    .line 63
    .line 64
    if-nez v2, :cond_d

    .line 65
    .line 66
    if-eqz p1, :cond_6

    .line 67
    .line 68
    return v1

    .line 69
    :cond_6
    iget-wide v7, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->sessionStartedAt:J

    .line 70
    .line 71
    sub-long v7, p2, v7

    .line 72
    .line 73
    cmp-long p1, v7, v4

    .line 74
    .line 75
    if-gez p1, :cond_7

    .line 76
    .line 77
    return v1

    .line 78
    :cond_7
    iget-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 79
    .line 80
    cmp-long p1, p2, v4

    .line 81
    .line 82
    if-gez p1, :cond_8

    .line 83
    .line 84
    return v1

    .line 85
    :cond_8
    new-instance p1, Ljava/util/ArrayList;

    .line 86
    .line 87
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 88
    .line 89
    .line 90
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    :cond_9
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    if-eqz v2, :cond_a

    .line 99
    .line 100
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v2

    .line 104
    move-object v4, v2

    .line 105
    check-cast v4, Lp1/I;

    .line 106
    .line 107
    iget-boolean v5, v4, Lp1/I;->c:Z

    .line 108
    .line 109
    if-eqz v5, :cond_9

    .line 110
    .line 111
    iget-boolean v5, v4, Lp1/I;->d:Z

    .line 112
    .line 113
    if-nez v5, :cond_9

    .line 114
    .line 115
    iget-boolean v4, v4, Lp1/I;->e:Z

    .line 116
    .line 117
    if-nez v4, :cond_9

    .line 118
    .line 119
    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_a
    new-instance v1, Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-static {p1}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 137
    .line 138
    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_b

    .line 141
    .line 142
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    check-cast v2, Lp1/I;

    .line 147
    .line 148
    iget v2, v2, Lp1/I;->a:I

    .line 149
    .line 150
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 151
    .line 152
    .line 153
    move-result-object v2

    .line 154
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    goto :goto_2

    .line 158
    :cond_b
    invoke-static {v1}, Ls1/l;->a0(Ljava/util/ArrayList;)Ljava/util/List;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    if-nez p1, :cond_c

    .line 167
    .line 168
    const/4 v7, 0x0

    .line 169
    const/4 v8, 0x0

    .line 170
    const-string v5, ", "

    .line 171
    .line 172
    const/4 v6, 0x0

    .line 173
    const/16 v9, 0x3e

    .line 174
    .line 175
    invoke-static/range {v4 .. v9}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    new-instance v1, Ljava/lang/StringBuilder;

    .line 180
    .line 181
    const-string v2, "Group "

    .line 182
    .line 183
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    const-string p1, " offline"

    .line 190
    .line 191
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object p1

    .line 198
    goto :goto_3

    .line 199
    :cond_c
    const-string p1, "Engine stopped"

    .line 200
    .line 201
    :goto_3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 202
    .line 203
    const-string v2, "Auto-reconnect: "

    .line 204
    .line 205
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 206
    .line 207
    .line 208
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 209
    .line 210
    .line 211
    const-string p1, " \u00b7 relaunching"

    .line 212
    .line 213
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object p1

    .line 220
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->addRecoveryLogLocked(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    invoke-direct {p0, v0, p2, p3, v3}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->beginRecoveryLocked(Ljava/lang/String;JZ)Z

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    return p1

    .line 228
    :cond_d
    if-eqz p1, :cond_e

    .line 229
    .line 230
    return v1

    .line 231
    :cond_e
    new-instance p1, Ljava/util/ArrayList;

    .line 232
    .line 233
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 234
    .line 235
    .line 236
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    :cond_f
    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    if-eqz v3, :cond_10

    .line 245
    .line 246
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v3

    .line 250
    move-object v4, v3

    .line 251
    check-cast v4, Lp1/I;

    .line 252
    .line 253
    iget-boolean v5, v4, Lp1/I;->c:Z

    .line 254
    .line 255
    if-eqz v5, :cond_f

    .line 256
    .line 257
    iget-object v4, v4, Lp1/I;->i:Ljava/util/ArrayList;

    .line 258
    .line 259
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 260
    .line 261
    .line 262
    move-result v4

    .line 263
    if-nez v4, :cond_f

    .line 264
    .line 265
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_10
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    if-eqz v2, :cond_11

    .line 274
    .line 275
    return v1

    .line 276
    :cond_11
    new-instance v2, Ljava/util/ArrayList;

    .line 277
    .line 278
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    :cond_12
    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 286
    .line 287
    .line 288
    move-result v3

    .line 289
    if-eqz v3, :cond_13

    .line 290
    .line 291
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    move-result-object v3

    .line 295
    move-object v4, v3

    .line 296
    check-cast v4, Lp1/I;

    .line 297
    .line 298
    iget-boolean v5, v4, Lp1/I;->d:Z

    .line 299
    .line 300
    if-nez v5, :cond_12

    .line 301
    .line 302
    iget-boolean v4, v4, Lp1/I;->e:Z

    .line 303
    .line 304
    if-nez v4, :cond_12

    .line 305
    .line 306
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    goto :goto_5

    .line 310
    :cond_13
    new-instance p1, Ljava/util/ArrayList;

    .line 311
    .line 312
    invoke-static {v2}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 313
    .line 314
    .line 315
    move-result v3

    .line 316
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 320
    .line 321
    .line 322
    move-result-object v3

    .line 323
    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_14

    .line 328
    .line 329
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v4

    .line 333
    check-cast v4, Lp1/I;

    .line 334
    .line 335
    iget v4, v4, Lp1/I;->a:I

    .line 336
    .line 337
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 338
    .line 339
    .line 340
    move-result-object v4

    .line 341
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 342
    .line 343
    .line 344
    goto :goto_6

    .line 345
    :cond_14
    invoke-static {p1}, Ls1/l;->f0(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 346
    .line 347
    .line 348
    move-result-object p1

    .line 349
    iget-object v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 350
    .line 351
    invoke-virtual {v3}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 352
    .line 353
    .line 354
    move-result-object v3

    .line 355
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 356
    .line 357
    .line 358
    move-result-object v3

    .line 359
    :cond_15
    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 360
    .line 361
    .line 362
    move-result v4

    .line 363
    if-eqz v4, :cond_16

    .line 364
    .line 365
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v4

    .line 369
    invoke-interface {p1, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v4

    .line 373
    if-nez v4, :cond_15

    .line 374
    .line 375
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 376
    .line 377
    .line 378
    goto :goto_7

    .line 379
    :cond_16
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 380
    .line 381
    .line 382
    move-result p1

    .line 383
    const-wide/16 v3, 0x0

    .line 384
    .line 385
    if-eqz p1, :cond_19

    .line 386
    .line 387
    iget-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 388
    .line 389
    cmp-long p1, v5, v3

    .line 390
    .line 391
    if-nez p1, :cond_17

    .line 392
    .line 393
    iput-wide p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 394
    .line 395
    :cond_17
    iget-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 396
    .line 397
    sub-long/2addr p2, v5

    .line 398
    const-wide/32 v5, 0x1d4c0

    .line 399
    .line 400
    .line 401
    cmp-long p1, p2, v5

    .line 402
    .line 403
    if-ltz p1, :cond_18

    .line 404
    .line 405
    iput v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 406
    .line 407
    iput-wide v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 408
    .line 409
    :cond_18
    return v1

    .line 410
    :cond_19
    iput-wide v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 411
    .line 412
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 413
    .line 414
    .line 415
    move-result-object p1

    .line 416
    :cond_1a
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 417
    .line 418
    .line 419
    move-result v3

    .line 420
    if-eqz v3, :cond_1b

    .line 421
    .line 422
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v3

    .line 426
    check-cast v3, Lp1/I;

    .line 427
    .line 428
    iget-object v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 429
    .line 430
    iget v5, v3, Lp1/I;->a:I

    .line 431
    .line 432
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v5

    .line 436
    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 437
    .line 438
    .line 439
    move-result v4

    .line 440
    if-nez v4, :cond_1a

    .line 441
    .line 442
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 443
    .line 444
    .line 445
    move-result-object v4

    .line 446
    iget-object v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 447
    .line 448
    iget v3, v3, Lp1/I;->a:I

    .line 449
    .line 450
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    invoke-interface {v5, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 455
    .line 456
    .line 457
    goto :goto_8

    .line 458
    :cond_1b
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 459
    .line 460
    invoke-virtual {p1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 461
    .line 462
    .line 463
    move-result-object p1

    .line 464
    const-string v3, "<get-values>(...)"

    .line 465
    .line 466
    invoke-static {p1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 467
    .line 468
    .line 469
    check-cast p1, Ljava/lang/Iterable;

    .line 470
    .line 471
    invoke-static {p1}, Ls1/l;->X(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    .line 472
    .line 473
    .line 474
    move-result-object p1

    .line 475
    check-cast p1, Ljava/lang/Long;

    .line 476
    .line 477
    if-eqz p1, :cond_1c

    .line 478
    .line 479
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 480
    .line 481
    .line 482
    move-result-wide v3

    .line 483
    goto :goto_9

    .line 484
    :cond_1c
    move-wide v3, p2

    .line 485
    :goto_9
    sub-long v3, p2, v3

    .line 486
    .line 487
    const-wide/16 v5, 0x4e20

    .line 488
    .line 489
    cmp-long p1, v3, v5

    .line 490
    .line 491
    if-gez p1, :cond_1d

    .line 492
    .line 493
    return v1

    .line 494
    :cond_1d
    iget-wide v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 495
    .line 496
    cmp-long p1, p2, v3

    .line 497
    .line 498
    if-gez p1, :cond_1e

    .line 499
    .line 500
    return v1

    .line 501
    :cond_1e
    new-instance p1, Ljava/util/ArrayList;

    .line 502
    .line 503
    invoke-static {v2}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 504
    .line 505
    .line 506
    move-result v3

    .line 507
    invoke-direct {p1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 511
    .line 512
    .line 513
    move-result-object v2

    .line 514
    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-eqz v3, :cond_1f

    .line 519
    .line 520
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 521
    .line 522
    .line 523
    move-result-object v3

    .line 524
    check-cast v3, Lp1/I;

    .line 525
    .line 526
    iget v3, v3, Lp1/I;->a:I

    .line 527
    .line 528
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 529
    .line 530
    .line 531
    move-result-object v3

    .line 532
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 533
    .line 534
    .line 535
    goto :goto_a

    .line 536
    :cond_1f
    invoke-static {p1}, Ls1/l;->a0(Ljava/util/ArrayList;)Ljava/util/List;

    .line 537
    .line 538
    .line 539
    move-result-object v4

    .line 540
    const/4 v7, 0x0

    .line 541
    const/4 v8, 0x0

    .line 542
    const-string v5, ", "

    .line 543
    .line 544
    const/4 v6, 0x0

    .line 545
    const/16 v9, 0x3e

    .line 546
    .line 547
    invoke-static/range {v4 .. v9}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 548
    .line 549
    .line 550
    move-result-object p1

    .line 551
    new-instance v2, Ljava/lang/StringBuilder;

    .line 552
    .line 553
    const-string v3, "Auto-reconnect: Group "

    .line 554
    .line 555
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 559
    .line 560
    .line 561
    const-string p1, " offline \u00b7 reconnecting"

    .line 562
    .line 563
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 564
    .line 565
    .line 566
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object p1

    .line 570
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->addRecoveryLogLocked(Ljava/lang/String;)V

    .line 571
    .line 572
    .line 573
    invoke-direct {p0, v0, p2, p3, v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->beginRecoveryLocked(Ljava/lang/String;JZ)Z

    .line 574
    .line 575
    .line 576
    move-result p1

    .line 577
    return p1
.end method

.method public static synthetic i(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/io/File;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->exportAccounts$lambda$46(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/io/File;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final importAccounts$lambda$57(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/util/List;)Ljava/lang/String;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ensureInitializedLocked()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_1

    .line 8
    .line 9
    iget-object v0, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const-string v0, "Engine not ready"

    .line 14
    .line 15
    :cond_0
    return-object v0

    .line 16
    :cond_1
    iget-object v1, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 17
    .line 18
    if-eqz v1, :cond_2

    .line 19
    .line 20
    const-string v0, "Stop the engine before importing accounts"

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_2
    const/4 v1, 0x0

    .line 24
    iput-boolean v1, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 25
    .line 26
    const-wide/16 v2, 0x0

    .line 27
    .line 28
    iput-wide v2, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 29
    .line 30
    iput-wide v2, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 31
    .line 32
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->cancelRecoveryLocked()V

    .line 33
    .line 34
    .line 35
    iget-object v4, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 36
    .line 37
    new-instance v5, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {v4}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 44
    .line 45
    .line 46
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 47
    .line 48
    .line 49
    move-result-object v4

    .line 50
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_3

    .line 55
    .line 56
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v6

    .line 60
    check-cast v6, Lp1/G;

    .line 61
    .line 62
    iget-object v6, v6, Lp1/G;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    goto :goto_0

    .line 68
    :cond_3
    invoke-static {v5}, Ls1/l;->f0(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    new-instance v5, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-static/range {p1 .. p1}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 75
    .line 76
    .line 77
    move-result v6

    .line 78
    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-interface/range {p1 .. p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    const-string v8, "Guest"

    .line 90
    .line 91
    if-eqz v7, :cond_5

    .line 92
    .line 93
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v7

    .line 97
    check-cast v7, Lp1/J;

    .line 98
    .line 99
    iget-object v9, v7, Lp1/J;->a:Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 102
    .line 103
    .line 104
    move-result-object v9

    .line 105
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v11

    .line 109
    iget-object v9, v7, Lp1/J;->b:Ljava/lang/String;

    .line 110
    .line 111
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 112
    .line 113
    .line 114
    move-result-object v9

    .line 115
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v12

    .line 119
    iget-object v9, v7, Lp1/J;->c:Ljava/lang/String;

    .line 120
    .line 121
    invoke-static {v9}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 122
    .line 123
    .line 124
    move-result-object v9

    .line 125
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v9

    .line 129
    invoke-static {v9}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    .line 132
    move-result v10

    .line 133
    if-eqz v10, :cond_4

    .line 134
    .line 135
    move-object v13, v8

    .line 136
    goto :goto_2

    .line 137
    :cond_4
    move-object v13, v9

    .line 138
    :goto_2
    sget-object v8, Lp1/b;->a:Ljava/util/Set;

    .line 139
    .line 140
    iget-object v8, v7, Lp1/J;->d:Ljava/lang/String;

    .line 141
    .line 142
    invoke-static {v8}, Lp1/b;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v14

    .line 146
    iget-object v15, v7, Lp1/J;->e:Ljava/lang/Integer;

    .line 147
    .line 148
    iget-object v8, v7, Lp1/J;->f:Ljava/lang/Integer;

    .line 149
    .line 150
    iget-object v9, v7, Lp1/J;->g:Ljava/lang/Integer;

    .line 151
    .line 152
    iget-object v10, v7, Lp1/J;->h:Ljava/lang/Long;

    .line 153
    .line 154
    iget-boolean v7, v7, Lp1/J;->i:Z

    .line 155
    .line 156
    const-string v2, "uid"

    .line 157
    .line 158
    invoke-static {v11, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    const-string v2, "password"

    .line 162
    .line 163
    invoke-static {v12, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    new-instance v2, Lp1/J;

    .line 167
    .line 168
    move-object v3, v10

    .line 169
    move-object v10, v2

    .line 170
    move-object/from16 v16, v8

    .line 171
    .line 172
    move-object/from16 v17, v9

    .line 173
    .line 174
    move-object/from16 v18, v3

    .line 175
    .line 176
    move/from16 v19, v7

    .line 177
    .line 178
    invoke-direct/range {v10 .. v19}, Lp1/J;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    const-wide/16 v2, 0x0

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :cond_5
    new-instance v2, Ljava/util/ArrayList;

    .line 188
    .line 189
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    :cond_6
    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 197
    .line 198
    .line 199
    move-result v5

    .line 200
    if-eqz v5, :cond_7

    .line 201
    .line 202
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v5

    .line 206
    move-object v6, v5

    .line 207
    check-cast v6, Lp1/J;

    .line 208
    .line 209
    iget-object v7, v6, Lp1/J;->a:Ljava/lang/String;

    .line 210
    .line 211
    invoke-static {v7}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 212
    .line 213
    .line 214
    move-result v7

    .line 215
    if-nez v7, :cond_6

    .line 216
    .line 217
    iget-object v6, v6, Lp1/J;->b:Ljava/lang/String;

    .line 218
    .line 219
    invoke-static {v6}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 220
    .line 221
    .line 222
    move-result v6

    .line 223
    if-nez v6, :cond_6

    .line 224
    .line 225
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 226
    .line 227
    .line 228
    goto :goto_3

    .line 229
    :cond_7
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 230
    .line 231
    .line 232
    move-result v3

    .line 233
    if-eqz v3, :cond_8

    .line 234
    .line 235
    const-string v0, "No valid accounts to import"

    .line 236
    .line 237
    return-object v0

    .line 238
    :cond_8
    new-instance v3, Ljava/util/HashMap;

    .line 239
    .line 240
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    :cond_9
    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 248
    .line 249
    .line 250
    move-result v6

    .line 251
    if-eqz v6, :cond_b

    .line 252
    .line 253
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v6

    .line 257
    check-cast v6, Lp1/J;

    .line 258
    .line 259
    iget-object v7, v6, Lp1/J;->e:Ljava/lang/Integer;

    .line 260
    .line 261
    if-nez v7, :cond_a

    .line 262
    .line 263
    iget-object v7, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 264
    .line 265
    iget-object v9, v6, Lp1/J;->a:Ljava/lang/String;

    .line 266
    .line 267
    invoke-virtual {v7, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    check-cast v7, Ljava/lang/Integer;

    .line 272
    .line 273
    :cond_a
    if-eqz v7, :cond_9

    .line 274
    .line 275
    iget-object v6, v6, Lp1/J;->a:Ljava/lang/String;

    .line 276
    .line 277
    invoke-virtual {v3, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    goto :goto_4

    .line 281
    :cond_b
    iget-object v5, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 282
    .line 283
    invoke-virtual {v5}, Ljava/util/HashMap;->clear()V

    .line 284
    .line 285
    .line 286
    iget-object v5, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 287
    .line 288
    invoke-virtual {v5, v3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 289
    .line 290
    .line 291
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->persistHonorCacheLocked()V

    .line 292
    .line 293
    .line 294
    iget-object v3, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 295
    .line 296
    invoke-interface {v3}, Ljava/util/Map;->clear()V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 300
    .line 301
    .line 302
    move-result-object v3

    .line 303
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    if-eqz v5, :cond_e

    .line 308
    .line 309
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v5

    .line 313
    check-cast v5, Lp1/J;

    .line 314
    .line 315
    iget-object v6, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 316
    .line 317
    iget-object v7, v5, Lp1/J;->a:Ljava/lang/String;

    .line 318
    .line 319
    iget-object v9, v5, Lp1/J;->c:Ljava/lang/String;

    .line 320
    .line 321
    invoke-static {v9}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 322
    .line 323
    .line 324
    move-result v10

    .line 325
    if-eqz v10, :cond_c

    .line 326
    .line 327
    move-object v11, v8

    .line 328
    goto :goto_6

    .line 329
    :cond_c
    move-object v11, v9

    .line 330
    :goto_6
    iget-object v12, v5, Lp1/J;->d:Ljava/lang/String;

    .line 331
    .line 332
    iget-object v9, v5, Lp1/J;->e:Ljava/lang/Integer;

    .line 333
    .line 334
    if-nez v9, :cond_d

    .line 335
    .line 336
    iget-object v9, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 337
    .line 338
    iget-object v10, v5, Lp1/J;->a:Ljava/lang/String;

    .line 339
    .line 340
    invoke-virtual {v9, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 341
    .line 342
    .line 343
    move-result-object v9

    .line 344
    check-cast v9, Ljava/lang/Integer;

    .line 345
    .line 346
    :cond_d
    move-object v13, v9

    .line 347
    iget-object v14, v5, Lp1/J;->f:Ljava/lang/Integer;

    .line 348
    .line 349
    iget-object v15, v5, Lp1/J;->g:Ljava/lang/Integer;

    .line 350
    .line 351
    iget-object v10, v5, Lp1/J;->h:Ljava/lang/Long;

    .line 352
    .line 353
    iget-boolean v5, v5, Lp1/J;->i:Z

    .line 354
    .line 355
    new-instance v9, Lp1/a;

    .line 356
    .line 357
    move-object/from16 p1, v9

    .line 358
    .line 359
    move-object/from16 v16, v10

    .line 360
    .line 361
    move-object v10, v7

    .line 362
    move/from16 v17, v5

    .line 363
    .line 364
    invoke-direct/range {v9 .. v17}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 365
    .line 366
    .line 367
    move-object/from16 v5, p1

    .line 368
    .line 369
    invoke-interface {v6, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 370
    .line 371
    .line 372
    goto :goto_5

    .line 373
    :cond_e
    new-instance v3, Ljava/util/ArrayList;

    .line 374
    .line 375
    invoke-static {v2}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 376
    .line 377
    .line 378
    move-result v5

    .line 379
    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 383
    .line 384
    .line 385
    move-result-object v5

    .line 386
    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 387
    .line 388
    .line 389
    move-result v6

    .line 390
    if-eqz v6, :cond_f

    .line 391
    .line 392
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object v6

    .line 396
    check-cast v6, Lp1/J;

    .line 397
    .line 398
    iget-object v6, v6, Lp1/J;->a:Ljava/lang/String;

    .line 399
    .line 400
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    goto :goto_7

    .line 404
    :cond_f
    invoke-static {v3}, Ls1/l;->f0(Ljava/util/ArrayList;)Ljava/util/Set;

    .line 405
    .line 406
    .line 407
    move-result-object v3

    .line 408
    check-cast v3, Ljava/lang/Iterable;

    .line 409
    .line 410
    instance-of v5, v3, Ljava/util/Collection;

    .line 411
    .line 412
    const/4 v6, 0x0

    .line 413
    if-eqz v5, :cond_10

    .line 414
    .line 415
    move-object v5, v3

    .line 416
    check-cast v5, Ljava/util/Collection;

    .line 417
    .line 418
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 419
    .line 420
    .line 421
    move-result v5

    .line 422
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 423
    .line 424
    .line 425
    move-result-object v5

    .line 426
    goto :goto_8

    .line 427
    :cond_10
    move-object v5, v6

    .line 428
    :goto_8
    if-eqz v5, :cond_11

    .line 429
    .line 430
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 431
    .line 432
    .line 433
    move-result v5

    .line 434
    invoke-interface {v4}, Ljava/util/Set;->size()I

    .line 435
    .line 436
    .line 437
    move-result v7

    .line 438
    add-int/2addr v7, v5

    .line 439
    goto :goto_9

    .line 440
    :cond_11
    invoke-interface {v4}, Ljava/util/Set;->size()I

    .line 441
    .line 442
    .line 443
    move-result v5

    .line 444
    mul-int/lit8 v7, v5, 0x2

    .line 445
    .line 446
    :goto_9
    invoke-static {v7}, Ls1/w;->L(I)I

    .line 447
    .line 448
    .line 449
    move-result v5

    .line 450
    new-instance v7, Ljava/util/LinkedHashSet;

    .line 451
    .line 452
    invoke-direct {v7, v5}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 453
    .line 454
    .line 455
    check-cast v4, Ljava/util/Collection;

    .line 456
    .line 457
    invoke-virtual {v7, v4}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    .line 458
    .line 459
    .line 460
    invoke-static {v3, v7}, Ls1/r;->M(Ljava/lang/Iterable;Ljava/util/AbstractCollection;)V

    .line 461
    .line 462
    .line 463
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 464
    .line 465
    invoke-direct {v3, v7}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 466
    .line 467
    .line 468
    invoke-static {v3}, Ls1/l;->d0(Ljava/lang/Iterable;)Ljava/util/List;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    :catchall_0
    :goto_a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 477
    .line 478
    .line 479
    move-result v4

    .line 480
    if-eqz v4, :cond_12

    .line 481
    .line 482
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 483
    .line 484
    .line 485
    move-result-object v4

    .line 486
    check-cast v4, Ljava/lang/String;

    .line 487
    .line 488
    :try_start_0
    invoke-static {v4}, Lcom/mroppy/guildglory/core/NativeCore;->clearTokenCache(Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 489
    .line 490
    .line 491
    goto :goto_a

    .line 492
    :cond_12
    new-instance v3, Ljava/util/ArrayList;

    .line 493
    .line 494
    invoke-static {v2}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 495
    .line 496
    .line 497
    move-result v4

    .line 498
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 502
    .line 503
    .line 504
    move-result-object v2

    .line 505
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 506
    .line 507
    .line 508
    move-result v4

    .line 509
    if-eqz v4, :cond_13

    .line 510
    .line 511
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 512
    .line 513
    .line 514
    move-result-object v4

    .line 515
    check-cast v4, Lp1/J;

    .line 516
    .line 517
    new-instance v5, Lp1/G;

    .line 518
    .line 519
    iget-object v7, v4, Lp1/J;->a:Ljava/lang/String;

    .line 520
    .line 521
    iget-object v8, v4, Lp1/J;->b:Ljava/lang/String;

    .line 522
    .line 523
    iget-object v9, v4, Lp1/J;->c:Ljava/lang/String;

    .line 524
    .line 525
    iget-object v4, v4, Lp1/J;->d:Ljava/lang/String;

    .line 526
    .line 527
    invoke-direct {v5, v7, v8, v9, v4}, Lp1/G;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    goto :goto_b

    .line 534
    :cond_13
    iput-object v3, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 535
    .line 536
    iput-object v6, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Signature:Ljava/lang/String;

    .line 537
    .line 538
    iput-boolean v1, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->nativeAccountsSynced:Z

    .line 539
    .line 540
    const/4 v2, 0x1

    .line 541
    invoke-direct {v0, v3, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked(Ljava/util/List;Z)Z

    .line 542
    .line 543
    .line 544
    move-result v2

    .line 545
    if-nez v2, :cond_15

    .line 546
    .line 547
    iget-object v0, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 548
    .line 549
    if-nez v0, :cond_14

    .line 550
    .line 551
    const-string v0, "Could not sync imported accounts"

    .line 552
    .line 553
    :cond_14
    return-object v0

    .line 554
    :cond_15
    const-wide/16 v2, 0x0

    .line 555
    .line 556
    iput-wide v2, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 557
    .line 558
    iput v1, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 559
    .line 560
    iput-wide v2, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 561
    .line 562
    return-object v6
.end method

.method private final loadHonorCacheLocked()V
    .locals 5

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCacheFile:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance v0, Lorg/json/JSONObject;

    .line 11
    .line 12
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCacheFile:Ljava/io/File;

    .line 13
    .line 14
    sget-object v2, LL1/a;->a:Ljava/nio/charset/Charset;

    .line 15
    .line 16
    invoke-static {v1, v2}, LB1/k;->R(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    check-cast v2, Ljava/lang/String;

    .line 38
    .line 39
    invoke-virtual {v0, v2}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 40
    .line 41
    .line 42
    move-result v3

    .line 43
    if-nez v3, :cond_1

    .line 44
    .line 45
    const/4 v3, -0x1

    .line 46
    invoke-virtual {v0, v2, v3}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-ltz v3, :cond_1

    .line 51
    .line 52
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    iget-object v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception v0

    .line 63
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v1, Ljava/lang/StringBuilder;

    .line 68
    .line 69
    const-string v2, "honor cache read skipped: "

    .line 70
    .line 71
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    const-string v1, "TargetEngineBridge"

    .line 82
    .line 83
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 84
    .line 85
    .line 86
    :cond_2
    return-void
.end method

.method private final parseNativeAccounts(Lorg/json/JSONObject;)Ljava/util/List;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/json/JSONObject;",
            ")",
            "Ljava/util/List<",
            "Lp1/a;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "accounts"

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    sget-object p1, Ls1/t;->d:Ls1/t;

    .line 10
    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p1}, Lorg/json/JSONArray;->length()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    const/4 v2, 0x0

    .line 26
    :goto_0
    if-ge v2, v1, :cond_d

    .line 27
    .line 28
    invoke-virtual {p1, v2}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    if-nez v3, :cond_1

    .line 33
    .line 34
    goto/16 :goto_a

    .line 35
    .line 36
    :cond_1
    const-string v4, "uid"

    .line 37
    .line 38
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    const-string v5, "optString(...)"

    .line 43
    .line 44
    invoke-static {v4, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    invoke-static {v4}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v6

    .line 55
    invoke-static {v6}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    if-nez v4, :cond_c

    .line 60
    .line 61
    const-string v4, "honor_score"

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    const/4 v7, 0x0

    .line 68
    if-eqz v5, :cond_3

    .line 69
    .line 70
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 71
    .line 72
    .line 73
    move-result v5

    .line 74
    if-eqz v5, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 78
    .line 79
    .line 80
    move-result v4

    .line 81
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    move-object v9, v4

    .line 86
    goto :goto_2

    .line 87
    :cond_3
    :goto_1
    move-object v9, v7

    .line 88
    :goto_2
    const-string v4, "br_rank"

    .line 89
    .line 90
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    if-eqz v5, :cond_5

    .line 95
    .line 96
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    if-eqz v5, :cond_4

    .line 101
    .line 102
    goto :goto_3

    .line 103
    :cond_4
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 104
    .line 105
    .line 106
    move-result v4

    .line 107
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 108
    .line 109
    .line 110
    move-result-object v4

    .line 111
    move-object v10, v4

    .line 112
    goto :goto_4

    .line 113
    :cond_5
    :goto_3
    move-object v10, v7

    .line 114
    :goto_4
    const-string v4, "level"

    .line 115
    .line 116
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    if-eqz v5, :cond_7

    .line 121
    .line 122
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v5

    .line 126
    if-eqz v5, :cond_6

    .line 127
    .line 128
    goto :goto_5

    .line 129
    :cond_6
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 130
    .line 131
    .line 132
    move-result v4

    .line 133
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    move-object v11, v4

    .line 138
    goto :goto_6

    .line 139
    :cond_7
    :goto_5
    move-object v11, v7

    .line 140
    :goto_6
    const-string v4, "ingame_id"

    .line 141
    .line 142
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-eqz v5, :cond_9

    .line 147
    .line 148
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-eqz v5, :cond_8

    .line 153
    .line 154
    goto :goto_7

    .line 155
    :cond_8
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;)J

    .line 156
    .line 157
    .line 158
    move-result-wide v4

    .line 159
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 160
    .line 161
    .line 162
    move-result-object v8

    .line 163
    const-wide/16 v12, 0x0

    .line 164
    .line 165
    cmp-long v4, v4, v12

    .line 166
    .line 167
    if-lez v4, :cond_9

    .line 168
    .line 169
    move-object v12, v8

    .line 170
    goto :goto_8

    .line 171
    :cond_9
    :goto_7
    move-object v12, v7

    .line 172
    :goto_8
    const-string v4, "name"

    .line 173
    .line 174
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 175
    .line 176
    .line 177
    move-result-object v4

    .line 178
    invoke-static {v4}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_a

    .line 183
    .line 184
    const-string v4, "Guest"

    .line 185
    .line 186
    :cond_a
    move-object v7, v4

    .line 187
    const-string v4, "region"

    .line 188
    .line 189
    const-string v5, "IND"

    .line 190
    .line 191
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-static {v4}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 196
    .line 197
    .line 198
    move-result v8

    .line 199
    if-eqz v8, :cond_b

    .line 200
    .line 201
    goto :goto_9

    .line 202
    :cond_b
    move-object v5, v4

    .line 203
    :goto_9
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 204
    .line 205
    invoke-virtual {v5, v4}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v8

    .line 209
    const-string v4, "toUpperCase(...)"

    .line 210
    .line 211
    invoke-static {v8, v4}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 212
    .line 213
    .line 214
    const-string v4, "enabled"

    .line 215
    .line 216
    const/4 v5, 0x1

    .line 217
    invoke-virtual {v3, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 218
    .line 219
    .line 220
    move-result v13

    .line 221
    new-instance v3, Lp1/a;

    .line 222
    .line 223
    move-object v5, v3

    .line 224
    invoke-direct/range {v5 .. v13}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    :cond_c
    :goto_a
    add-int/lit8 v2, v2, 0x1

    .line 231
    .line 232
    goto/16 :goto_0

    .line 233
    .line 234
    :cond_d
    return-object v0
.end method

.method private final parseSnapshot(Ljava/lang/String;Ljava/util/List;)Lp1/H;
    .locals 31
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lp1/G;",
            ">;)",
            "Lp1/H;"
        }
    .end annotation

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Ls1/t;->d:Ls1/t;

    .line 4
    .line 5
    :try_start_0
    new-instance v3, Lorg/json/JSONObject;

    .line 6
    .line 7
    move-object/from16 v4, p1

    .line 8
    .line 9
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    invoke-direct {v0, v3}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->parseNativeAccounts(Lorg/json/JSONObject;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v4

    .line 16
    invoke-direct {v0, v4}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recordTargetFields(Ljava/util/List;)V

    .line 17
    .line 18
    .line 19
    if-eqz p2, :cond_b

    .line 20
    .line 21
    invoke-interface/range {p2 .. p2}, Ljava/util/Collection;->isEmpty()Z

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-eqz v6, :cond_0

    .line 26
    .line 27
    goto/16 :goto_7

    .line 28
    .line 29
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-static/range {p2 .. p2}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-direct {v1, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 36
    .line 37
    .line 38
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_a

    .line 47
    .line 48
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, Lp1/G;

    .line 53
    .line 54
    iget-object v7, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 55
    .line 56
    iget-object v8, v6, Lp1/G;->a:Ljava/lang/String;

    .line 57
    .line 58
    invoke-interface {v7, v8}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object v7

    .line 62
    check-cast v7, Lp1/a;

    .line 63
    .line 64
    iget-object v9, v6, Lp1/G;->a:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v8, v6, Lp1/G;->c:Ljava/lang/String;

    .line 67
    .line 68
    invoke-static {v8}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result v10

    .line 72
    if-eqz v10, :cond_2

    .line 73
    .line 74
    if-eqz v7, :cond_1

    .line 75
    .line 76
    iget-object v8, v7, Lp1/a;->b:Ljava/lang/String;

    .line 77
    .line 78
    if-nez v8, :cond_2

    .line 79
    .line 80
    :cond_1
    const-string v8, "Guest"

    .line 81
    .line 82
    :cond_2
    move-object v10, v8

    .line 83
    iget-object v6, v6, Lp1/G;->d:Ljava/lang/String;

    .line 84
    .line 85
    invoke-static {v6}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v8, :cond_4

    .line 90
    .line 91
    if-eqz v7, :cond_3

    .line 92
    .line 93
    iget-object v6, v7, Lp1/a;->c:Ljava/lang/String;

    .line 94
    .line 95
    if-nez v6, :cond_4

    .line 96
    .line 97
    :cond_3
    const-string v6, "IND"

    .line 98
    .line 99
    :cond_4
    move-object v11, v6

    .line 100
    if-eqz v7, :cond_5

    .line 101
    .line 102
    iget-object v6, v7, Lp1/a;->d:Ljava/lang/Integer;

    .line 103
    .line 104
    move-object v12, v6

    .line 105
    goto :goto_1

    .line 106
    :cond_5
    const/4 v12, 0x0

    .line 107
    :goto_1
    if-eqz v7, :cond_6

    .line 108
    .line 109
    iget-object v6, v7, Lp1/a;->e:Ljava/lang/Integer;

    .line 110
    .line 111
    move-object v13, v6

    .line 112
    goto :goto_2

    .line 113
    :cond_6
    const/4 v13, 0x0

    .line 114
    :goto_2
    if-eqz v7, :cond_7

    .line 115
    .line 116
    iget-object v6, v7, Lp1/a;->f:Ljava/lang/Integer;

    .line 117
    .line 118
    move-object v14, v6

    .line 119
    goto :goto_3

    .line 120
    :cond_7
    const/4 v14, 0x0

    .line 121
    :goto_3
    if-eqz v7, :cond_8

    .line 122
    .line 123
    iget-object v6, v7, Lp1/a;->g:Ljava/lang/Long;

    .line 124
    .line 125
    move-object v15, v6

    .line 126
    goto :goto_4

    .line 127
    :cond_8
    const/4 v15, 0x0

    .line 128
    :goto_4
    if-eqz v7, :cond_9

    .line 129
    .line 130
    iget-boolean v6, v7, Lp1/a;->h:Z

    .line 131
    .line 132
    move/from16 v16, v6

    .line 133
    .line 134
    goto :goto_5

    .line 135
    :cond_9
    const/16 v16, 0x1

    .line 136
    .line 137
    :goto_5
    new-instance v6, Lp1/a;

    .line 138
    .line 139
    move-object v8, v6

    .line 140
    invoke-direct/range {v8 .. v16}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    .line 145
    .line 146
    goto :goto_0

    .line 147
    :cond_a
    :goto_6
    move-object/from16 v29, v1

    .line 148
    .line 149
    goto :goto_8

    .line 150
    :cond_b
    :goto_7
    if-eqz p2, :cond_c

    .line 151
    .line 152
    goto :goto_6

    .line 153
    :cond_c
    move-object/from16 v29, v4

    .line 154
    .line 155
    :goto_8
    new-instance v1, Ljava/util/ArrayList;

    .line 156
    .line 157
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 158
    .line 159
    .line 160
    const-string v4, "squads"

    .line 161
    .line 162
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    const-string v6, "live_matches"

    .line 167
    .line 168
    const-string v7, "stopping"

    .line 169
    .line 170
    const-string v8, "running"

    .line 171
    .line 172
    const-string v9, ""

    .line 173
    .line 174
    const-string v10, "optString(...)"

    .line 175
    .line 176
    if-eqz v4, :cond_10

    .line 177
    .line 178
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 179
    .line 180
    .line 181
    move-result v12

    .line 182
    const/4 v13, 0x0

    .line 183
    :goto_9
    if-ge v13, v12, :cond_10

    .line 184
    .line 185
    invoke-virtual {v4, v13}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 186
    .line 187
    .line 188
    move-result-object v14

    .line 189
    if-nez v14, :cond_d

    .line 190
    .line 191
    move-object/from16 p2, v4

    .line 192
    .line 193
    move/from16 v27, v12

    .line 194
    .line 195
    goto/16 :goto_b

    .line 196
    .line 197
    :cond_d
    new-instance v15, Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 200
    .line 201
    .line 202
    const-string v2, "member_uids"

    .line 203
    .line 204
    invoke-virtual {v14, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 205
    .line 206
    .line 207
    move-result-object v2

    .line 208
    if-eqz v2, :cond_f

    .line 209
    .line 210
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 211
    .line 212
    .line 213
    move-result v11

    .line 214
    const/4 v5, 0x0

    .line 215
    :goto_a
    if-ge v5, v11, :cond_f

    .line 216
    .line 217
    move-object/from16 p2, v4

    .line 218
    .line 219
    invoke-virtual {v2, v5}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v4

    .line 223
    invoke-static {v4}, LD1/i;->b(Ljava/lang/Object;)V

    .line 224
    .line 225
    .line 226
    invoke-static {v4}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 227
    .line 228
    .line 229
    move-result v16

    .line 230
    if-nez v16, :cond_e

    .line 231
    .line 232
    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 233
    .line 234
    .line 235
    :cond_e
    add-int/lit8 v5, v5, 0x1

    .line 236
    .line 237
    move-object/from16 v4, p2

    .line 238
    .line 239
    goto :goto_a

    .line 240
    :cond_f
    move-object/from16 p2, v4

    .line 241
    .line 242
    new-instance v2, Lp1/I;

    .line 243
    .line 244
    const-string v4, "squad_no"

    .line 245
    .line 246
    invoke-virtual {v14, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;)I

    .line 247
    .line 248
    .line 249
    move-result v16

    .line 250
    const-string v4, "region"

    .line 251
    .line 252
    invoke-virtual {v14, v4, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v4

    .line 256
    invoke-static {v4, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    const-string v5, "eligible"

    .line 260
    .line 261
    const/4 v11, 0x1

    .line 262
    invoke-virtual {v14, v5, v11}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 263
    .line 264
    .line 265
    move-result v18

    .line 266
    const/4 v5, 0x0

    .line 267
    invoke-virtual {v14, v8, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 268
    .line 269
    .line 270
    move-result v19

    .line 271
    invoke-virtual {v14, v7, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 272
    .line 273
    .line 274
    move-result v20

    .line 275
    const-string v11, "phase"

    .line 276
    .line 277
    invoke-virtual {v14, v11, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v11

    .line 281
    invoke-static {v11, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    const-string v5, "status_text"

    .line 285
    .line 286
    invoke-virtual {v14, v5, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 287
    .line 288
    .line 289
    move-result-object v5

    .line 290
    invoke-static {v5, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    .line 292
    .line 293
    move/from16 v27, v12

    .line 294
    .line 295
    const/4 v12, 0x0

    .line 296
    invoke-virtual {v14, v6, v12}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 297
    .line 298
    .line 299
    move-result v23

    .line 300
    move-object v12, v15

    .line 301
    move-object v15, v2

    .line 302
    move-object/from16 v17, v4

    .line 303
    .line 304
    move-object/from16 v21, v11

    .line 305
    .line 306
    move-object/from16 v22, v5

    .line 307
    .line 308
    move-object/from16 v24, v12

    .line 309
    .line 310
    invoke-direct/range {v15 .. v24}, Lp1/I;-><init>(ILjava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;ILjava/util/ArrayList;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 314
    .line 315
    .line 316
    :goto_b
    add-int/lit8 v13, v13, 0x1

    .line 317
    .line 318
    move-object/from16 v4, p2

    .line 319
    .line 320
    move/from16 v12, v27

    .line 321
    .line 322
    goto/16 :goto_9

    .line 323
    .line 324
    :cond_10
    new-instance v2, Ljava/util/ArrayList;

    .line 325
    .line 326
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 327
    .line 328
    .line 329
    const-string v4, "console_logs"

    .line 330
    .line 331
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 332
    .line 333
    .line 334
    move-result-object v4

    .line 335
    if-eqz v4, :cond_12

    .line 336
    .line 337
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 338
    .line 339
    .line 340
    move-result v5

    .line 341
    const/4 v11, 0x0

    .line 342
    :goto_c
    if-ge v11, v5, :cond_12

    .line 343
    .line 344
    invoke-virtual {v4, v11}, Lorg/json/JSONArray;->optString(I)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v12

    .line 348
    invoke-static {v12}, LD1/i;->b(Ljava/lang/Object;)V

    .line 349
    .line 350
    .line 351
    invoke-static {v12}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 352
    .line 353
    .line 354
    move-result v13

    .line 355
    if-nez v13, :cond_11

    .line 356
    .line 357
    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 361
    .line 362
    goto :goto_c

    .line 363
    :cond_12
    const-string v4, "avg_honor"

    .line 364
    .line 365
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    .line 366
    .line 367
    .line 368
    move-result v5

    .line 369
    if-eqz v5, :cond_14

    .line 370
    .line 371
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->isNull(Ljava/lang/String;)Z

    .line 372
    .line 373
    .line 374
    move-result v5

    .line 375
    if-eqz v5, :cond_13

    .line 376
    .line 377
    goto :goto_d

    .line 378
    :cond_13
    invoke-virtual {v3, v4}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;)D

    .line 379
    .line 380
    .line 381
    move-result-wide v4

    .line 382
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 383
    .line 384
    .line 385
    move-result-object v11

    .line 386
    invoke-static {v4, v5}, Ljava/lang/Double;->isNaN(D)Z

    .line 387
    .line 388
    .line 389
    move-result v4

    .line 390
    if-nez v4, :cond_14

    .line 391
    .line 392
    move-object/from16 v25, v11

    .line 393
    .line 394
    goto :goto_e

    .line 395
    :cond_14
    :goto_d
    const/16 v25, 0x0

    .line 396
    .line 397
    :goto_e
    new-instance v4, Ljava/util/ArrayList;

    .line 398
    .line 399
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 400
    .line 401
    .line 402
    invoke-interface/range {v29 .. v29}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 403
    .line 404
    .line 405
    move-result-object v5

    .line 406
    :cond_15
    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 407
    .line 408
    .line 409
    move-result v11

    .line 410
    if-eqz v11, :cond_16

    .line 411
    .line 412
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v11

    .line 416
    check-cast v11, Lp1/a;

    .line 417
    .line 418
    iget-object v11, v11, Lp1/a;->d:Ljava/lang/Integer;

    .line 419
    .line 420
    if-eqz v11, :cond_15

    .line 421
    .line 422
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    goto :goto_f

    .line 426
    :cond_16
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    .line 427
    .line 428
    .line 429
    move-result v5

    .line 430
    if-nez v5, :cond_17

    .line 431
    .line 432
    invoke-static {v4}, Ls1/l;->N(Ljava/util/ArrayList;)D

    .line 433
    .line 434
    .line 435
    move-result-wide v4

    .line 436
    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 437
    .line 438
    .line 439
    move-result-object v4

    .line 440
    move-object/from16 v26, v4

    .line 441
    .line 442
    goto :goto_10

    .line 443
    :cond_17
    move-object/from16 v26, v25

    .line 444
    .line 445
    :goto_10
    new-instance v4, Lp1/H;

    .line 446
    .line 447
    const/4 v5, 0x0

    .line 448
    invoke-virtual {v3, v8, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 449
    .line 450
    .line 451
    move-result v19

    .line 452
    invoke-virtual {v3, v7, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    .line 453
    .line 454
    .line 455
    move-result v20

    .line 456
    const-string v7, "mode"

    .line 457
    .line 458
    const-string v8, "BR_RANK"

    .line 459
    .line 460
    invoke-virtual {v3, v7, v8}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    invoke-static {v7, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 465
    .line 466
    .line 467
    const-string v8, "rounds"

    .line 468
    .line 469
    invoke-virtual {v3, v8, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 470
    .line 471
    .line 472
    move-result v22

    .line 473
    invoke-virtual {v3, v6, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 474
    .line 475
    .line 476
    move-result v23

    .line 477
    const-string v6, "done_matches"

    .line 478
    .line 479
    invoke-virtual {v3, v6, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 480
    .line 481
    .line 482
    move-result v24

    .line 483
    const-string v6, "failed_matches"

    .line 484
    .line 485
    invoke-virtual {v3, v6, v5}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 486
    .line 487
    .line 488
    move-result v25

    .line 489
    const-string v5, "status_label"

    .line 490
    .line 491
    invoke-virtual {v3, v5, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    invoke-static {v3, v10}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 496
    .line 497
    .line 498
    const/16 v5, 0xfa

    .line 499
    .line 500
    invoke-static {v5, v2}, Ls1/l;->b0(ILjava/util/List;)Ljava/util/List;

    .line 501
    .line 502
    .line 503
    move-result-object v30

    .line 504
    const/16 v18, 0x1

    .line 505
    .line 506
    move-object/from16 v17, v4

    .line 507
    .line 508
    move-object/from16 v21, v7

    .line 509
    .line 510
    move-object/from16 v27, v3

    .line 511
    .line 512
    move-object/from16 v28, v1

    .line 513
    .line 514
    invoke-direct/range {v17 .. v30}, Lp1/H;-><init>(ZZZLjava/lang/String;IIIILjava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 515
    .line 516
    .line 517
    return-object v4

    .line 518
    :catchall_0
    new-instance v2, Lp1/H;

    .line 519
    .line 520
    iget-boolean v3, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 521
    .line 522
    iget-object v4, v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 523
    .line 524
    if-eqz v4, :cond_18

    .line 525
    .line 526
    invoke-static {v4}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 527
    .line 528
    .line 529
    move-result-object v1

    .line 530
    :cond_18
    const/16 v4, 0xffe

    .line 531
    .line 532
    const/4 v5, 0x0

    .line 533
    invoke-direct {v2, v3, v5, v1, v4}, Lp1/H;-><init>(ZLjava/util/ArrayList;Ljava/util/List;I)V

    .line 534
    .line 535
    .line 536
    return-object v2
.end method

.method private final persistHonorCacheLocked()V
    .locals 4

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 2
    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 17
    .line 18
    .line 19
    move-result v2

    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Ljava/util/Map$Entry;

    .line 27
    .line 28
    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Ljava/lang/String;

    .line 33
    .line 34
    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Ljava/lang/Number;

    .line 39
    .line 40
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCacheFile:Ljava/io/File;

    .line 51
    .line 52
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    const-string v2, "toString(...)"

    .line 57
    .line 58
    invoke-static {v0, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    sget-object v2, LL1/a;->a:Ljava/nio/charset/Charset;

    .line 62
    .line 63
    invoke-static {v1, v0, v2}, LB1/k;->S(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 64
    .line 65
    .line 66
    goto :goto_2

    .line 67
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    new-instance v1, Ljava/lang/StringBuilder;

    .line 72
    .line 73
    const-string v2, "honor cache write skipped: "

    .line 74
    .line 75
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    const-string v1, "TargetEngineBridge"

    .line 86
    .line 87
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 88
    .line 89
    .line 90
    :goto_2
    return-void
.end method

.method public static synthetic poll$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZILjava/lang/Object;)Lp1/H;
    .locals 1

    .line 1
    and-int/lit8 p4, p3, 0x1

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-eqz p4, :cond_0

    .line 5
    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 8
    .line 9
    if-eqz p3, :cond_1

    .line 10
    .line 11
    move p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->poll(ZZ)Lp1/H;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final poll$lambda$29(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)Lp1/H;
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ensureInitializedLocked()Z

    .line 4
    .line 5
    .line 6
    iget-boolean v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->initAttempted:Z

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    return-object v2

    .line 12
    :cond_0
    iget-boolean v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 13
    .line 14
    const/16 v3, 0x7fe

    .line 15
    .line 16
    const/4 v4, 0x0

    .line 17
    sget-object v5, Ls1/t;->d:Ls1/t;

    .line 18
    .line 19
    if-nez v0, :cond_7

    .line 20
    .line 21
    if-eqz p1, :cond_1

    .line 22
    .line 23
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked()Ljava/util/List;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    move-object v0, v2

    .line 29
    :goto_0
    if-nez v0, :cond_2

    .line 30
    .line 31
    iget-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 32
    .line 33
    :cond_2
    new-instance v6, Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-static {v0}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 36
    .line 37
    .line 38
    move-result v7

    .line 39
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 40
    .line 41
    .line 42
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v7

    .line 50
    if-eqz v7, :cond_5

    .line 51
    .line 52
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    check-cast v7, Lp1/G;

    .line 57
    .line 58
    new-instance v8, Lp1/a;

    .line 59
    .line 60
    iget-object v9, v7, Lp1/G;->a:Ljava/lang/String;

    .line 61
    .line 62
    iget-object v10, v7, Lp1/G;->c:Ljava/lang/String;

    .line 63
    .line 64
    iget-object v11, v7, Lp1/G;->d:Ljava/lang/String;

    .line 65
    .line 66
    iget-object v12, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 67
    .line 68
    invoke-virtual {v12, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v12

    .line 72
    check-cast v12, Ljava/lang/Integer;

    .line 73
    .line 74
    if-nez v12, :cond_4

    .line 75
    .line 76
    iget-object v12, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 77
    .line 78
    iget-object v7, v7, Lp1/G;->a:Ljava/lang/String;

    .line 79
    .line 80
    invoke-interface {v12, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v7

    .line 84
    check-cast v7, Lp1/a;

    .line 85
    .line 86
    if-eqz v7, :cond_3

    .line 87
    .line 88
    iget-object v12, v7, Lp1/a;->d:Ljava/lang/Integer;

    .line 89
    .line 90
    goto :goto_2

    .line 91
    :cond_3
    move-object v12, v2

    .line 92
    :cond_4
    :goto_2
    invoke-direct {v8, v9, v10, v11, v12}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_5
    iget-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 100
    .line 101
    if-eqz v0, :cond_6

    .line 102
    .line 103
    invoke-static {v0}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    :cond_6
    new-instance v0, Lp1/H;

    .line 108
    .line 109
    invoke-direct {v0, v4, v6, v5, v3}, Lp1/H;-><init>(ZLjava/util/ArrayList;Ljava/util/List;I)V

    .line 110
    .line 111
    .line 112
    return-object v0

    .line 113
    :cond_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 114
    .line 115
    .line 116
    move-result-wide v6

    .line 117
    iget-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 118
    .line 119
    const/4 v8, 0x1

    .line 120
    if-eqz p1, :cond_9

    .line 121
    .line 122
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked()Ljava/util/List;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    if-eqz v9, :cond_9

    .line 127
    .line 128
    invoke-direct {v1, v9}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountSignature(Ljava/util/List;)Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v0

    .line 132
    iget-object v10, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Signature:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {v0, v10}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-nez v0, :cond_8

    .line 139
    .line 140
    iput-boolean v4, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 141
    .line 142
    const-wide/16 v10, 0x0

    .line 143
    .line 144
    iput-wide v10, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 145
    .line 146
    iput-wide v10, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 147
    .line 148
    invoke-direct {v1, v9, v8}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked(Ljava/util/List;Z)Z

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_8
    const/4 v0, 0x2

    .line 153
    invoke-static {v1, v9, v4, v0, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/util/List;ZILjava/lang/Object;)Z

    .line 154
    .line 155
    .line 156
    goto :goto_3

    .line 157
    :cond_9
    move-object v9, v0

    .line 158
    :goto_3
    :try_start_0
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->getSnapshot()Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 162
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 163
    .line 164
    .line 165
    if-nez v9, :cond_a

    .line 166
    .line 167
    iget-object v2, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_a
    move-object v2, v9

    .line 171
    :goto_4
    invoke-direct {v1, v0, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->parseSnapshot(Ljava/lang/String;Ljava/util/List;)Lp1/H;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    invoke-direct {v1, v0, v6, v7}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->handleAutoRecoveryLocked(Lp1/H;J)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-eqz v2, :cond_c

    .line 180
    .line 181
    :try_start_1
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->getSnapshot()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    const-string v3, "getSnapshot(...)"

    .line 186
    .line 187
    invoke-static {v2, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 188
    .line 189
    .line 190
    if-nez v9, :cond_b

    .line 191
    .line 192
    iget-object v9, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 193
    .line 194
    :cond_b
    invoke-direct {v1, v2, v9}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->parseSnapshot(Ljava/lang/String;Ljava/util/List;)Lp1/H;

    .line 195
    .line 196
    .line 197
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 198
    :catchall_0
    :cond_c
    iget-object v2, v0, Lp1/H;->m:Ljava/util/List;

    .line 199
    .line 200
    iget-object v3, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 201
    .line 202
    invoke-static {v2, v3}, Ls1/l;->Y(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 203
    .line 204
    .line 205
    move-result-object v2

    .line 206
    const/16 v3, 0xfa

    .line 207
    .line 208
    invoke-static {v3, v2}, Ls1/l;->b0(ILjava/util/List;)Ljava/util/List;

    .line 209
    .line 210
    .line 211
    move-result-object v21

    .line 212
    iget-boolean v9, v0, Lp1/H;->a:Z

    .line 213
    .line 214
    iget-boolean v2, v0, Lp1/H;->b:Z

    .line 215
    .line 216
    iget-boolean v3, v0, Lp1/H;->c:Z

    .line 217
    .line 218
    iget-object v12, v0, Lp1/H;->d:Ljava/lang/String;

    .line 219
    .line 220
    iget v13, v0, Lp1/H;->e:I

    .line 221
    .line 222
    iget v14, v0, Lp1/H;->f:I

    .line 223
    .line 224
    iget v15, v0, Lp1/H;->g:I

    .line 225
    .line 226
    iget v5, v0, Lp1/H;->h:I

    .line 227
    .line 228
    iget-object v11, v0, Lp1/H;->i:Ljava/lang/Double;

    .line 229
    .line 230
    iget-object v10, v0, Lp1/H;->j:Ljava/lang/String;

    .line 231
    .line 232
    iget-object v8, v0, Lp1/H;->k:Ljava/util/List;

    .line 233
    .line 234
    iget-object v0, v0, Lp1/H;->l:Ljava/util/List;

    .line 235
    .line 236
    const-string v4, "mode"

    .line 237
    .line 238
    invoke-static {v12, v4}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    const-string v4, "statusLabel"

    .line 242
    .line 243
    invoke-static {v10, v4}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 244
    .line 245
    .line 246
    const-string v4, "squads"

    .line 247
    .line 248
    invoke-static {v8, v4}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 249
    .line 250
    .line 251
    const-string v4, "accounts"

    .line 252
    .line 253
    invoke-static {v0, v4}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 254
    .line 255
    .line 256
    new-instance v4, Lp1/H;

    .line 257
    .line 258
    move-object/from16 v19, v8

    .line 259
    .line 260
    move-object v8, v4

    .line 261
    move-object/from16 v18, v10

    .line 262
    .line 263
    move v10, v2

    .line 264
    move-object/from16 v17, v11

    .line 265
    .line 266
    move v11, v3

    .line 267
    move/from16 v16, v5

    .line 268
    .line 269
    move-object/from16 v20, v0

    .line 270
    .line 271
    invoke-direct/range {v8 .. v21}, Lp1/H;-><init>(ZZZLjava/lang/String;IIIILjava/lang/Double;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V

    .line 272
    .line 273
    .line 274
    iget-boolean v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 275
    .line 276
    if-eqz v0, :cond_f

    .line 277
    .line 278
    if-nez v2, :cond_e

    .line 279
    .line 280
    if-nez v3, :cond_e

    .line 281
    .line 282
    iget-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 283
    .line 284
    if-nez v0, :cond_e

    .line 285
    .line 286
    if-nez p2, :cond_d

    .line 287
    .line 288
    goto :goto_5

    .line 289
    :cond_d
    iget-wide v8, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 290
    .line 291
    cmp-long v0, v6, v8

    .line 292
    .line 293
    if-ltz v0, :cond_f

    .line 294
    .line 295
    const/4 v0, 0x0

    .line 296
    iput-boolean v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 297
    .line 298
    goto :goto_6

    .line 299
    :cond_e
    :goto_5
    invoke-direct/range {p0 .. p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->cancelHonorRefreshLocked()V

    .line 300
    .line 301
    .line 302
    :cond_f
    :goto_6
    if-eqz p2, :cond_10

    .line 303
    .line 304
    if-nez v2, :cond_10

    .line 305
    .line 306
    if-nez v3, :cond_10

    .line 307
    .line 308
    iget-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 309
    .line 310
    if-nez v0, :cond_10

    .line 311
    .line 312
    iget-boolean v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 313
    .line 314
    if-nez v0, :cond_10

    .line 315
    .line 316
    iget-wide v2, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 317
    .line 318
    cmp-long v0, v6, v2

    .line 319
    .line 320
    if-ltz v0, :cond_10

    .line 321
    .line 322
    invoke-direct {v1, v6, v7}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->startHonorRefreshLocked(J)V

    .line 323
    .line 324
    .line 325
    :cond_10
    return-object v4

    .line 326
    :catchall_1
    move-exception v0

    .line 327
    move-object v4, v0

    .line 328
    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    if-nez v0, :cond_11

    .line 333
    .line 334
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 335
    .line 336
    .line 337
    move-result-object v0

    .line 338
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 339
    .line 340
    .line 341
    move-result-object v0

    .line 342
    :cond_11
    const-string v4, "Snapshot failed: "

    .line 343
    .line 344
    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 345
    .line 346
    .line 347
    move-result-object v0

    .line 348
    iput-object v0, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 349
    .line 350
    if-nez v9, :cond_12

    .line 351
    .line 352
    move-object v9, v5

    .line 353
    :cond_12
    new-instance v0, Ljava/util/ArrayList;

    .line 354
    .line 355
    invoke-static {v9}, Ls1/n;->K(Ljava/lang/Iterable;)I

    .line 356
    .line 357
    .line 358
    move-result v4

    .line 359
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 360
    .line 361
    .line 362
    invoke-interface {v9}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 363
    .line 364
    .line 365
    move-result-object v4

    .line 366
    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 367
    .line 368
    .line 369
    move-result v6

    .line 370
    if-eqz v6, :cond_15

    .line 371
    .line 372
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object v6

    .line 376
    check-cast v6, Lp1/G;

    .line 377
    .line 378
    new-instance v7, Lp1/a;

    .line 379
    .line 380
    iget-object v9, v6, Lp1/G;->a:Ljava/lang/String;

    .line 381
    .line 382
    iget-object v10, v6, Lp1/G;->c:Ljava/lang/String;

    .line 383
    .line 384
    iget-object v11, v6, Lp1/G;->d:Ljava/lang/String;

    .line 385
    .line 386
    iget-object v12, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 387
    .line 388
    invoke-virtual {v12, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v12

    .line 392
    check-cast v12, Ljava/lang/Integer;

    .line 393
    .line 394
    if-nez v12, :cond_14

    .line 395
    .line 396
    iget-object v12, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 397
    .line 398
    iget-object v6, v6, Lp1/G;->a:Ljava/lang/String;

    .line 399
    .line 400
    invoke-interface {v12, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v6

    .line 404
    check-cast v6, Lp1/a;

    .line 405
    .line 406
    if-eqz v6, :cond_13

    .line 407
    .line 408
    iget-object v12, v6, Lp1/a;->d:Ljava/lang/Integer;

    .line 409
    .line 410
    goto :goto_8

    .line 411
    :cond_13
    move-object v12, v2

    .line 412
    :cond_14
    :goto_8
    invoke-direct {v7, v9, v10, v11, v12}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V

    .line 413
    .line 414
    .line 415
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    goto :goto_7

    .line 419
    :cond_15
    iget-object v1, v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 420
    .line 421
    if-eqz v1, :cond_16

    .line 422
    .line 423
    invoke-static {v1}, LY/f;->v(Ljava/lang/Object;)Ljava/util/List;

    .line 424
    .line 425
    .line 426
    move-result-object v5

    .line 427
    :cond_16
    new-instance v1, Lp1/H;

    .line 428
    .line 429
    invoke-direct {v1, v8, v0, v5, v3}, Lp1/H;-><init>(ZLjava/util/ArrayList;Ljava/util/List;I)V

    .line 430
    .line 431
    .line 432
    return-object v1
.end method

.method private final readV9AccountsLocked()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lp1/G;",
            ">;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountsFile:Ljava/io/File;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 4
    .line 5
    .line 6
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    sget-object v1, Ls1/t;->d:Ls1/t;

    .line 8
    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    :try_start_1
    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 12
    .line 13
    return-object v1

    .line 14
    :catchall_0
    move-exception v0

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountsFile:Ljava/io/File;

    .line 17
    .line 18
    sget-object v2, LL1/a;->a:Ljava/nio/charset/Charset;

    .line 19
    .line 20
    invoke-static {v0, v2}, LB1/k;->R(Ljava/io/File;Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    if-nez v2, :cond_1

    .line 37
    .line 38
    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 39
    .line 40
    return-object v1

    .line 41
    :cond_1
    new-instance v1, Ljava/util/ArrayList;

    .line 42
    .line 43
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 44
    .line 45
    .line 46
    const-string v2, "["

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    invoke-static {v0, v2, v3}, LL1/n;->o0(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 50
    .line 51
    .line 52
    move-result v2

    .line 53
    if-eqz v2, :cond_3

    .line 54
    .line 55
    new-instance v2, Lorg/json/JSONArray;

    .line 56
    .line 57
    invoke-direct {v2, v0}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    :goto_0
    if-ge v3, v0, :cond_6

    .line 65
    .line 66
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v4, :cond_2

    .line 71
    .line 72
    invoke-static {v1, v4}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked$lambda$9(Ljava/util/List;Lorg/json/JSONObject;)Lr1/m;

    .line 73
    .line 74
    .line 75
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_3
    new-instance v2, Lorg/json/JSONObject;

    .line 79
    .line 80
    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 81
    .line 82
    .line 83
    const-string v0, "accounts"

    .line 84
    .line 85
    invoke-virtual {v2, v0}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    if-eqz v0, :cond_5

    .line 90
    .line 91
    invoke-virtual {v0}, Lorg/json/JSONArray;->length()I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    :goto_1
    if-ge v3, v2, :cond_6

    .line 96
    .line 97
    invoke-virtual {v0, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    if-eqz v4, :cond_4

    .line 102
    .line 103
    invoke-static {v1, v4}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked$lambda$9(Ljava/util/List;Lorg/json/JSONObject;)Lr1/m;

    .line 104
    .line 105
    .line 106
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 107
    .line 108
    goto :goto_1

    .line 109
    :cond_5
    invoke-static {v1, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked$lambda$9(Ljava/util/List;Lorg/json/JSONObject;)Lr1/m;

    .line 110
    .line 111
    .line 112
    :cond_6
    iput-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 113
    .line 114
    goto :goto_3

    .line 115
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    const-string v2, "accounts.json read skipped: "

    .line 122
    .line 123
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    .line 128
    .line 129
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v0

    .line 133
    const-string v1, "TargetEngineBridge"

    .line 134
    .line 135
    invoke-static {v1, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    .line 136
    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    :goto_3
    return-object v1
.end method

.method private static final readV9AccountsLocked$lambda$9(Ljava/util/List;Lorg/json/JSONObject;)Lr1/m;
    .locals 5

    .line 1
    const-string v0, "row"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "uid"

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    const-string v0, "account_id"

    .line 19
    .line 20
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    :cond_0
    const-string v1, "ifBlank(...)"

    .line 25
    .line 26
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-static {v0}, LL1/g;->D0(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-string v1, "password"

    .line 38
    .line 39
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-static {v1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_1

    .line 48
    .line 49
    const-string v1, "pass"

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    :cond_1
    const-string v2, "name"

    .line 56
    .line 57
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    invoke-static {v2}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v3

    .line 65
    if-eqz v3, :cond_2

    .line 66
    .line 67
    const-string v2, "nickname"

    .line 68
    .line 69
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    :cond_2
    const-string v3, "region"

    .line 74
    .line 75
    const-string v4, "IND"

    .line 76
    .line 77
    invoke-virtual {p1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    invoke-static {p1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-eqz v3, :cond_3

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    move-object v4, p1

    .line 89
    :goto_0
    sget-object p1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 90
    .line 91
    invoke-virtual {v4, p1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    const-string v3, "toUpperCase(...)"

    .line 96
    .line 97
    invoke-static {p1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    if-nez v3, :cond_4

    .line 105
    .line 106
    new-instance v3, Lp1/G;

    .line 107
    .line 108
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 112
    .line 113
    .line 114
    invoke-direct {v3, v0, v1, v2, p1}, Lp1/G;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    invoke-interface {p0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    :cond_4
    sget-object p0, Lr1/m;->a:Lr1/m;

    .line 121
    .line 122
    return-object p0
.end method

.method private final recordTargetFields(Ljava/util/List;)V
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp1/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_d

    .line 11
    .line 12
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    check-cast v1, Lp1/a;

    .line 17
    .line 18
    iget-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 19
    .line 20
    iget-object v3, v1, Lp1/a;->a:Ljava/lang/String;

    .line 21
    .line 22
    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lp1/a;

    .line 27
    .line 28
    iget-object v12, v1, Lp1/a;->a:Ljava/lang/String;

    .line 29
    .line 30
    iget-object v3, v1, Lp1/a;->d:Ljava/lang/Integer;

    .line 31
    .line 32
    if-eqz v3, :cond_0

    .line 33
    .line 34
    iget-object v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 35
    .line 36
    invoke-virtual {v4, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    invoke-static {v4, v3}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v4

    .line 44
    if-nez v4, :cond_0

    .line 45
    .line 46
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-interface {v0, v12, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x1

    .line 52
    :cond_0
    iget-object v13, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->targetFields:Ljava/util/Map;

    .line 53
    .line 54
    iget-object v4, v1, Lp1/a;->b:Ljava/lang/String;

    .line 55
    .line 56
    invoke-static {v4}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 57
    .line 58
    .line 59
    move-result v5

    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    if-eqz v2, :cond_1

    .line 63
    .line 64
    iget-object v4, v2, Lp1/a;->b:Ljava/lang/String;

    .line 65
    .line 66
    if-nez v4, :cond_2

    .line 67
    .line 68
    :cond_1
    const-string v4, "Guest"

    .line 69
    .line 70
    :cond_2
    move-object v5, v4

    .line 71
    iget-object v4, v1, Lp1/a;->c:Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v4}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 74
    .line 75
    .line 76
    move-result v6

    .line 77
    if-eqz v6, :cond_4

    .line 78
    .line 79
    if-eqz v2, :cond_3

    .line 80
    .line 81
    iget-object v4, v2, Lp1/a;->c:Ljava/lang/String;

    .line 82
    .line 83
    if-nez v4, :cond_4

    .line 84
    .line 85
    :cond_3
    const-string v4, "IND"

    .line 86
    .line 87
    :cond_4
    move-object v6, v4

    .line 88
    const/4 v4, 0x0

    .line 89
    if-nez v3, :cond_5

    .line 90
    .line 91
    iget-object v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorCache:Ljava/util/HashMap;

    .line 92
    .line 93
    invoke-virtual {v3, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    check-cast v3, Ljava/lang/Integer;

    .line 98
    .line 99
    if-nez v3, :cond_5

    .line 100
    .line 101
    if-eqz v2, :cond_6

    .line 102
    .line 103
    iget-object v3, v2, Lp1/a;->d:Ljava/lang/Integer;

    .line 104
    .line 105
    :cond_5
    move-object v7, v3

    .line 106
    goto :goto_1

    .line 107
    :cond_6
    move-object v7, v4

    .line 108
    :goto_1
    iget-object v3, v1, Lp1/a;->e:Ljava/lang/Integer;

    .line 109
    .line 110
    if-nez v3, :cond_7

    .line 111
    .line 112
    if-eqz v2, :cond_8

    .line 113
    .line 114
    iget-object v3, v2, Lp1/a;->e:Ljava/lang/Integer;

    .line 115
    .line 116
    :cond_7
    move-object v8, v3

    .line 117
    goto :goto_2

    .line 118
    :cond_8
    move-object v8, v4

    .line 119
    :goto_2
    iget-object v3, v1, Lp1/a;->f:Ljava/lang/Integer;

    .line 120
    .line 121
    if-nez v3, :cond_9

    .line 122
    .line 123
    if-eqz v2, :cond_a

    .line 124
    .line 125
    iget-object v3, v2, Lp1/a;->f:Ljava/lang/Integer;

    .line 126
    .line 127
    :cond_9
    move-object v9, v3

    .line 128
    goto :goto_3

    .line 129
    :cond_a
    move-object v9, v4

    .line 130
    :goto_3
    iget-object v3, v1, Lp1/a;->g:Ljava/lang/Long;

    .line 131
    .line 132
    if-nez v3, :cond_c

    .line 133
    .line 134
    if-eqz v2, :cond_b

    .line 135
    .line 136
    iget-object v2, v2, Lp1/a;->g:Ljava/lang/Long;

    .line 137
    .line 138
    move-object v10, v2

    .line 139
    goto :goto_4

    .line 140
    :cond_b
    move-object v10, v4

    .line 141
    goto :goto_4

    .line 142
    :cond_c
    move-object v10, v3

    .line 143
    :goto_4
    const-string v2, "uid"

    .line 144
    .line 145
    invoke-static {v12, v2}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 146
    .line 147
    .line 148
    new-instance v2, Lp1/a;

    .line 149
    .line 150
    iget-boolean v11, v1, Lp1/a;->h:Z

    .line 151
    .line 152
    move-object v3, v2

    .line 153
    move-object v4, v12

    .line 154
    invoke-direct/range {v3 .. v11}, Lp1/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Long;Z)V

    .line 155
    .line 156
    .line 157
    invoke-interface {v13, v12, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    goto/16 :goto_0

    .line 161
    .line 162
    :cond_d
    if-eqz v0, :cond_e

    .line 163
    .line 164
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->persistHonorCacheLocked()V

    .line 165
    .line 166
    .line 167
    :cond_e
    return-void
.end method

.method private static final requestHonorRefresh$lambda$18(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 7
    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    const-wide/16 v0, 0x0

    .line 11
    .line 12
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 13
    .line 14
    :cond_1
    return-void
.end method

.method private final restartRecoveredLocked(Ljava/lang/String;J)Z
    .locals 11

    .line 1
    const-string v0, "TargetEngineBridge"

    .line 2
    .line 3
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked()Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    if-nez v3, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    move-object v1, v2

    .line 18
    :goto_0
    if-nez v1, :cond_2

    .line 19
    .line 20
    :cond_1
    iget-object v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 21
    .line 22
    :cond_2
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    const/4 v4, 0x0

    .line 27
    if-eqz v3, :cond_3

    .line 28
    .line 29
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->cancelRecoveryLocked()V

    .line 30
    .line 31
    .line 32
    const-string p1, "Auto-reconnect failed: no accounts available"

    .line 33
    .line 34
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 35
    .line 36
    return v4

    .line 37
    :cond_3
    iput-boolean v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 38
    .line 39
    const-wide/16 v5, 0x0

    .line 40
    .line 41
    iput-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 42
    .line 43
    iget-object v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 44
    .line 45
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 46
    .line 47
    .line 48
    iput-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 49
    .line 50
    iput-boolean v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 51
    .line 52
    iput-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 53
    .line 54
    iput-wide v5, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 55
    .line 56
    :try_start_0
    const-string v3, "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"

    .line 57
    .line 58
    invoke-static {v3}, Lcom/mroppy/guildglory/core/NativeCore;->updateSettingsJson(Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception v3

    .line 63
    const-string v5, "updateSettingsJson failed"

    .line 64
    .line 65
    invoke-static {v0, v5, v3}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 66
    .line 67
    .line 68
    :goto_1
    const/4 v3, 0x1

    .line 69
    invoke-direct {p0, v1, v3}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked(Ljava/util/List;Z)Z

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    if-eqz v5, :cond_4

    .line 74
    .line 75
    :try_start_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 76
    .line 77
    .line 78
    move-result v1

    .line 79
    invoke-static {v4, v1}, La/a;->O(II)LI1/d;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    const-string v7, "["

    .line 84
    .line 85
    const-string v8, "]"

    .line 86
    .line 87
    const/16 v10, 0x39

    .line 88
    .line 89
    const/4 v6, 0x0

    .line 90
    const/4 v9, 0x0

    .line 91
    invoke-static/range {v5 .. v10}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v1

    .line 95
    invoke-static {p1, v4, v1}, Lcom/mroppy/guildglory/core/NativeCore;->startMatches(Ljava/lang/String;ILjava/lang/String;)Z

    .line 96
    .line 97
    .line 98
    move-result p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 99
    goto :goto_2

    .line 100
    :catchall_1
    move-exception p1

    .line 101
    const-string v1, "auto-reconnect start failed"

    .line 102
    .line 103
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 104
    .line 105
    .line 106
    move p1, v4

    .line 107
    :goto_2
    if-eqz p1, :cond_4

    .line 108
    .line 109
    move p1, v3

    .line 110
    goto :goto_3

    .line 111
    :cond_4
    move p1, v4

    .line 112
    :goto_3
    iput-wide p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->sessionStartedAt:J

    .line 113
    .line 114
    if-eqz p1, :cond_5

    .line 115
    .line 116
    iput-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 117
    .line 118
    const-string p1, "Auto-reconnect OK: all groups relaunched"

    .line 119
    .line 120
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->addRecoveryLogLocked(Ljava/lang/String;)V

    .line 121
    .line 122
    .line 123
    return v3

    .line 124
    :cond_5
    const-string p1, "Auto-reconnect: relaunch failed \u00b7 retry scheduled"

    .line 125
    .line 126
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->addRecoveryLogLocked(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    return v4
.end method

.method public static synthetic start$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/String;ILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p2, p2, 0x1

    .line 2
    .line 3
    if-eqz p2, :cond_0

    .line 4
    .line 5
    const-string p1, "BR_RANK"

    .line 6
    .line 7
    :cond_0
    invoke-virtual {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->start(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final start$lambda$38(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/String;)Ljava/lang/Boolean;
    .locals 12

    .line 1
    const-string v0, ""

    .line 2
    .line 3
    const-string v1, "TargetEngineBridge"

    .line 4
    .line 5
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ensureInitializedLocked()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->readV9AccountsLocked()Ljava/util/List;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    if-nez v2, :cond_1

    .line 19
    .line 20
    iget-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 21
    .line 22
    :cond_1
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    if-eqz v3, :cond_2

    .line 27
    .line 28
    const-string p1, "No accounts available. Generate accounts first."

    .line 29
    .line 30
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 31
    .line 32
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 33
    .line 34
    return-object p0

    .line 35
    :cond_2
    const/4 v3, 0x0

    .line 36
    iput-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 37
    .line 38
    const-wide/16 v4, 0x0

    .line 39
    .line 40
    iput-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 41
    .line 42
    iput-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 43
    .line 44
    :try_start_0
    const-string v6, "{\"requeue_delay_seconds\":3.0,\"match_timeout_seconds\":1380,\"auto_accept_friends\":true,\"early_requeue_on_death\":true,\"cs_zone_follow\":true,\"cs_homer_skill\":true,\"cs_passthrough\":true,\"cs_enemy_orbit\":false,\"cs_enable_jump\":false,\"br_plane_unfollow\":true,\"br_passthrough\":true,\"br_zone_follow\":false,\"br_homer_skill\":true,\"br_enemy_orbit\":true,\"br_enable_jump\":false}"

    .line 45
    .line 46
    invoke-static {v6}, Lcom/mroppy/guildglory/core/NativeCore;->updateSettingsJson(Ljava/lang/String;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    goto :goto_0

    .line 50
    :catchall_0
    move-exception v6

    .line 51
    const-string v7, "updateSettingsJson failed"

    .line 52
    .line 53
    invoke-static {v1, v7, v6}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 54
    .line 55
    .line 56
    :goto_0
    const/4 v6, 0x1

    .line 57
    invoke-direct {p0, v2, v6}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked(Ljava/util/List;Z)Z

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    if-nez v6, :cond_3

    .line 62
    .line 63
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    invoke-static {v3, v2}, La/a;->O(II)LI1/d;

    .line 71
    .line 72
    .line 73
    move-result-object v6

    .line 74
    const-string v9, "]"

    .line 75
    .line 76
    const/4 v10, 0x0

    .line 77
    const/4 v7, 0x0

    .line 78
    const-string v8, "["

    .line 79
    .line 80
    const/16 v11, 0x39

    .line 81
    .line 82
    invoke-static/range {v6 .. v11}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    :try_start_1
    invoke-static {p1, v3, v2}, Lcom/mroppy/guildglory/core/NativeCore;->startMatches(Ljava/lang/String;ILjava/lang/String;)Z

    .line 87
    .line 88
    .line 89
    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 90
    goto :goto_1

    .line 91
    :catchall_1
    move-exception v2

    .line 92
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    move-result-object v6

    .line 96
    if-nez v6, :cond_4

    .line 97
    .line 98
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 99
    .line 100
    .line 101
    move-result-object v6

    .line 102
    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 103
    .line 104
    .line 105
    move-result-object v6

    .line 106
    :cond_4
    const-string v7, "Target start failed: "

    .line 107
    .line 108
    invoke-virtual {v7, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v6

    .line 112
    iput-object v6, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 113
    .line 114
    const-string v6, "startMatches failed"

    .line 115
    .line 116
    invoke-static {v1, v6, v2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 117
    .line 118
    .line 119
    move v1, v3

    .line 120
    :goto_1
    const/4 v2, 0x0

    .line 121
    if-eqz v1, :cond_5

    .line 122
    .line 123
    iput-object v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 124
    .line 125
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->activeMode:Ljava/lang/String;

    .line 126
    .line 127
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 128
    .line 129
    .line 130
    move-result-wide v6

    .line 131
    iput-wide v6, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->sessionStartedAt:J

    .line 132
    .line 133
    iput-boolean v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopping:Z

    .line 134
    .line 135
    iput-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryStopStartedAt:J

    .line 136
    .line 137
    iput v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryAttempts:I

    .line 138
    .line 139
    iput-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryNextAllowedAt:J

    .line 140
    .line 141
    iput-wide v4, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->healthySince:J

    .line 142
    .line 143
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->deadSquadSince:Ljava/util/HashMap;

    .line 144
    .line 145
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 146
    .line 147
    .line 148
    iget-object p0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->recoveryLogs:Ls1/j;

    .line 149
    .line 150
    invoke-virtual {p0}, Ls1/j;->clear()V

    .line 151
    .line 152
    .line 153
    goto :goto_4

    .line 154
    :cond_5
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 155
    .line 156
    if-eqz p1, :cond_6

    .line 157
    .line 158
    invoke-static {p1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    if-eqz p1, :cond_9

    .line 163
    .line 164
    :cond_6
    :try_start_2
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->getSnapshot()Ljava/lang/String;

    .line 165
    .line 166
    .line 167
    move-result-object p1

    .line 168
    const-string v3, "getSnapshot(...)"

    .line 169
    .line 170
    invoke-static {p1, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 171
    .line 172
    .line 173
    invoke-direct {p0, p1, v2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->parseSnapshot(Ljava/lang/String;Ljava/util/List;)Lp1/H;

    .line 174
    .line 175
    .line 176
    move-result-object p1

    .line 177
    iget-object p1, p1, Lp1/H;->m:Ljava/util/List;

    .line 178
    .line 179
    invoke-static {p1}, Ls1/l;->W(Ljava/util/List;)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object p1

    .line 183
    check-cast p1, Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 184
    .line 185
    if-nez p1, :cond_7

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_7
    move-object v0, p1

    .line 189
    :catchall_2
    :goto_2
    invoke-static {v0}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result p1

    .line 193
    if-eqz p1, :cond_8

    .line 194
    .line 195
    const-string p1, "Target engine could not start matches"

    .line 196
    .line 197
    goto :goto_3

    .line 198
    :cond_8
    const-string p1, "Target engine: "

    .line 199
    .line 200
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 201
    .line 202
    .line 203
    move-result-object p1

    .line 204
    :goto_3
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 205
    .line 206
    :cond_9
    :goto_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 207
    .line 208
    .line 209
    move-result-object p0

    .line 210
    return-object p0
.end method

.method private final startHonorRefreshLocked(J)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Accounts:Ljava/util/List;

    .line 6
    .line 7
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_2

    .line 12
    .line 13
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->nativeAccountsSynced:Z

    .line 14
    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :try_start_0
    invoke-static {}, Lcom/mroppy/guildglory/core/NativeCore;->checkHonorScores()Z

    .line 20
    .line 21
    .line 22
    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v1

    .line 25
    const-string v2, "TargetEngineBridge"

    .line 26
    .line 27
    const-string v3, "checkHonorScores failed"

    .line 28
    .line 29
    invoke-static {v2, v3, v1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 30
    .line 31
    .line 32
    move v1, v0

    .line 33
    :goto_0
    if-eqz v1, :cond_1

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 37
    .line 38
    const-wide/16 v0, 0x7530

    .line 39
    .line 40
    add-long/2addr v0, p1

    .line 41
    iput-wide v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 42
    .line 43
    const-wide/32 v0, 0xea60

    .line 44
    .line 45
    .line 46
    add-long/2addr p1, v0

    .line 47
    iput-wide p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    iput-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 51
    .line 52
    const-wide/16 v0, 0x3a98

    .line 53
    .line 54
    add-long/2addr p1, v0

    .line 55
    iput-wide p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 56
    .line 57
    :cond_2
    :goto_1
    return-void
.end method

.method private final submitStop(Z)V
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lp1/E;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lp1/E;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catchall_0
    move-exception p1

    .line 13
    const-string v0, "TargetEngineBridge"

    .line 14
    .line 15
    const-string v1, "stop submit failed"

    .line 16
    .line 17
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 18
    .line 19
    .line 20
    :goto_0
    return-void
.end method

.method private static final submitStop$lambda$39(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->cancelHonorRefreshLocked()V

    .line 7
    .line 8
    .line 9
    invoke-direct {p0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->cancelRecoveryLocked()V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    :try_start_0
    invoke-static {p0, p1}, Lcom/mroppy/guildglory/core/NativeCore;->stopMatches(IZ)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catchall_0
    move-exception p0

    .line 18
    const-string p1, "TargetEngineBridge"

    .line 19
    .line 20
    const-string v0, "stopMatches failed"

    .line 21
    .line 22
    invoke-static {p1, v0, p0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 23
    .line 24
    .line 25
    :goto_0
    return-void
.end method

.method private final syncAccountsLocked(Ljava/util/List;Z)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp1/G;",
            ">;Z)Z"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountSignature(Ljava/util/List;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez p2, :cond_0

    .line 7
    .line 8
    iget-boolean p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->nativeAccountsSynced:Z

    .line 9
    .line 10
    if-eqz p2, :cond_0

    .line 11
    .line 12
    iget-object p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Signature:Ljava/lang/String;

    .line 13
    .line 14
    invoke-static {v0, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_0

    .line 19
    .line 20
    return v1

    .line 21
    :cond_0
    iget-object p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Signature:Ljava/lang/String;

    .line 22
    .line 23
    invoke-static {v0, p2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p2

    .line 27
    const/4 v2, 0x0

    .line 28
    if-nez p2, :cond_1

    .line 29
    .line 30
    iput-boolean v2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshActive:Z

    .line 31
    .line 32
    const-wide/16 v3, 0x0

    .line 33
    .line 34
    iput-wide v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorRefreshDeadline:J

    .line 35
    .line 36
    iput-wide v3, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->honorNextRefreshAt:J

    .line 37
    .line 38
    :cond_1
    :try_start_0
    invoke-direct {p0, p1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->accountsJson(Ljava/util/List;)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-static {p1}, Lcom/mroppy/guildglory/core/NativeCore;->setAccountsJson(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_2

    .line 47
    .line 48
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastV9Signature:Ljava/lang/String;

    .line 49
    .line 50
    iput-boolean v1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->nativeAccountsSynced:Z

    .line 51
    .line 52
    const/4 p2, 0x0

    .line 53
    iput-object p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 54
    .line 55
    goto :goto_0

    .line 56
    :catchall_0
    move-exception p1

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    const-string p2, "Could not sync accounts to target engine"

    .line 59
    .line 60
    iput-object p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    .line 62
    :goto_0
    move v2, p1

    .line 63
    goto :goto_2

    .line 64
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    if-nez p2, :cond_3

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-virtual {p2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    :cond_3
    const-string v0, "Account sync failed: "

    .line 79
    .line 80
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object p2

    .line 84
    iput-object p2, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 85
    .line 86
    const-string p2, "TargetEngineBridge"

    .line 87
    .line 88
    const-string v0, "setAccountsJson failed"

    .line 89
    .line 90
    invoke-static {p2, v0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 91
    .line 92
    .line 93
    :goto_2
    return v2
.end method

.method public static synthetic syncAccountsLocked$default(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/util/List;ZILjava/lang/Object;)Z
    .locals 0

    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 2
    .line 3
    if-eqz p3, :cond_0

    .line 4
    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->syncAccountsLocked(Ljava/util/List;Z)Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    return p0
.end method


# virtual methods
.method public final clearLogs()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lp1/C;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, v2}, Lp1/C;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    const-string v1, "TargetEngineBridge"

    .line 15
    .line 16
    const-string v2, "clearLogs submit failed"

    .line 17
    .line 18
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final exportAccounts(Ljava/io/File;)Ljava/lang/String;
    .locals 3

    .line 1
    const-string v0, "dest"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 7
    .line 8
    new-instance v1, Lp1/B;

    .line 9
    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-direct {v1, p0, p1, v2}, Lp1/B;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 19
    .line 20
    const-wide/16 v1, 0x2ee0

    .line 21
    .line 22
    invoke-interface {p1, v1, v2, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    const-string v0, "TargetEngineBridge"

    .line 31
    .line 32
    const-string v1, "export failed"

    .line 33
    .line 34
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 35
    .line 36
    .line 37
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-nez v0, :cond_0

    .line 42
    .line 43
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    :cond_0
    const-string p1, "Export failed: "

    .line 52
    .line 53
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object p1

    .line 57
    :goto_0
    return-object p1
.end method

.method public final forceStop()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->submitStop(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final getLastError()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public final getReady()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->ready:Z

    .line 2
    .line 3
    return v0
.end method

.method public final gracefulStop()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->submitStop(Z)V

    .line 3
    .line 4
    .line 5
    return-void
.end method

.method public final importAccounts(Ljava/util/List;)Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lp1/J;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .line 1
    const-string v0, "rows"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const-string p1, "No accounts to import"

    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 16
    .line 17
    new-instance v1, Lp1/B;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    invoke-direct {v1, p0, p1, v2}, Lp1/B;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/Object;I)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 28
    .line 29
    const-wide/16 v1, 0x2ee0

    .line 30
    .line 31
    invoke-interface {p1, v1, v2, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception p1

    .line 39
    const-string v0, "TargetEngineBridge"

    .line 40
    .line 41
    const-string v1, "import failed"

    .line 42
    .line 43
    invoke-static {v0, v1, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    :cond_1
    const-string p1, "Import failed: "

    .line 61
    .line 62
    invoke-virtual {p1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    :goto_0
    return-object p1
.end method

.method public final poll(ZZ)Lp1/H;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lp1/D;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lp1/D;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;ZZ)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    sget-object p2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    const-wide/16 v0, 0x9c4

    .line 15
    .line 16
    invoke-interface {p1, v0, v1, p2}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lp1/H;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    const-string p2, "TargetEngineBridge"

    .line 25
    .line 26
    const-string v0, "poll failed"

    .line 27
    .line 28
    invoke-static {p2, v0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 29
    .line 30
    .line 31
    const/4 p1, 0x0

    .line 32
    :goto_0
    return-object p1
.end method

.method public final requestHonorRefresh()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lp1/C;

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    invoke-direct {v1, p0, v2}, Lp1/C;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;I)V

    .line 7
    .line 8
    .line 9
    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    const-string v1, "TargetEngineBridge"

    .line 15
    .line 16
    const-string v2, "honor refresh request failed"

    .line 17
    .line 18
    invoke-static {v1, v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 19
    .line 20
    .line 21
    :goto_0
    return-void
.end method

.method public final start(Ljava/lang/String;)Z
    .locals 4

    .line 1
    const-string v0, "mode"

    .line 2
    .line 3
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object v0, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const-string v1, "toUpperCase(...)"

    .line 13
    .line 14
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    const-string v1, "BR_RANK"

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    const/4 v3, 0x0

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    const-string v1, "BR_CLASSIC"

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    :goto_0
    :try_start_0
    iget-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->executor:Ljava/util/concurrent/ExecutorService;

    .line 36
    .line 37
    new-instance v0, Lp1/B;

    .line 38
    .line 39
    const/4 v2, 0x0

    .line 40
    invoke-direct {v0, p0, v1, v2}, Lp1/B;-><init>(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;Ljava/lang/Object;I)V

    .line 41
    .line 42
    .line 43
    invoke-interface {p1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    sget-object v0, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 48
    .line 49
    const-wide/16 v1, 0x2328

    .line 50
    .line 51
    invoke-interface {p1, v1, v2, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    check-cast p1, Ljava/lang/Boolean;

    .line 56
    .line 57
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    .line 59
    .line 60
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 61
    goto :goto_1

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_1

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    :cond_1
    const-string v1, "Target start failed: "

    .line 78
    .line 79
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v0

    .line 83
    iput-object v0, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 84
    .line 85
    const-string v0, "TargetEngineBridge"

    .line 86
    .line 87
    const-string v1, "start failed"

    .line 88
    .line 89
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 90
    .line 91
    .line 92
    :goto_1
    return v3

    .line 93
    :cond_2
    const-string v0, "Unsupported mode: "

    .line 94
    .line 95
    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iput-object p1, p0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->lastError:Ljava/lang/String;

    .line 100
    .line 101
    return v3
.end method
