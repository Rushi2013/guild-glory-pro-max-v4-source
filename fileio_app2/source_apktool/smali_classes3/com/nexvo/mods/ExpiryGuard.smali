.class public final Lcom/nexvo/mods/ExpiryGuard;
.super Ljava/lang/Object;
.source "ExpiryGuard.java"


# static fields
.field private static final HOSTS:[Ljava/lang/String;

.field private static final POLL_MS:J = 0x2710L

.field private static volatile started:Z

.field private static volatile verLocked:Z

.field private static volatile verName:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 25
    const-string v0, "https://nexvopanel-8k2d.web.zaka1.live"

    const-string v1, "https://nexvopanel-8k2d.web.zaka.live"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/nexvo/mods/ExpiryGuard;->HOSTS:[Ljava/lang/String;

    const/4 v0, 0x0

    .line 31
    sput-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->started:Z

    .line 32
    sput-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    .line 33
    const-string v0, ""

    sput-object v0, Lcom/nexvo/mods/ExpiryGuard;->verName:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 23
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(Landroid/content/Context;)V
    .locals 0

    .line 23
    invoke-static {p0}, Lcom/nexvo/mods/ExpiryGuard;->check(Landroid/content/Context;)V

    return-void
.end method

.method private static check(Landroid/content/Context;)V
    .locals 12

    .line 67
    sget-object p0, Lcom/nexvo/mods/ExpiryGuard;->verName:Ljava/lang/String;

    if-eqz p0, :cond_9

    .line 68
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_3

    :cond_0
    const/4 v0, 0x1

    .line 70
    new-array v1, v0, [Lorg/json/JSONObject;

    .line 71
    invoke-static {p0, v1}, Lcom/nexvo/mods/ExpiryGuard;->fetchRecord(Ljava/lang/String;[Lorg/json/JSONObject;)I

    move-result p0

    if-gez p0, :cond_2

    .line 74
    sget-boolean p0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    if-eqz p0, :cond_1

    invoke-static {v0}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    :cond_1
    return-void

    :cond_2
    const/4 v2, 0x0

    .line 77
    aget-object v1, v1, v2

    if-eqz p0, :cond_8

    if-nez v1, :cond_3

    goto :goto_2

    .line 87
    :cond_3
    const-string p0, "locked"

    invoke-virtual {v1, p0, v2}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result p0

    .line 88
    const-string v3, "expire_at"

    const-wide/16 v4, 0x0

    invoke-virtual {v1, v3, v4, v5}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v6

    .line 89
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    const-wide/16 v10, 0x3e8

    div-long/2addr v8, v10

    if-nez p0, :cond_5

    cmp-long p0, v6, v4

    if-lez p0, :cond_4

    cmp-long p0, v8, v6

    if-ltz p0, :cond_4

    goto :goto_0

    .line 100
    :cond_4
    sget-boolean p0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    if-eqz p0, :cond_7

    .line 101
    sput-boolean v2, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    .line 102
    invoke-static {v2}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    goto :goto_1

    .line 93
    :cond_5
    :goto_0
    sget-boolean p0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    if-nez p0, :cond_6

    .line 94
    sput-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    .line 95
    invoke-static {v0}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    .line 96
    invoke-static {}, Lcom/nexvo/mods/ExpiryGuard;->stopEngine()V

    goto :goto_1

    .line 98
    :cond_6
    invoke-static {v0}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    :cond_7
    :goto_1
    return-void

    .line 80
    :cond_8
    :goto_2
    sget-boolean p0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    if-eqz p0, :cond_9

    .line 81
    sput-boolean v2, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    .line 82
    invoke-static {v2}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    :cond_9
    :goto_3
    return-void
.end method

.method public static clearExpired()V
    .locals 1

    .line 62
    sget-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    .line 63
    invoke-static {v0}, Lcom/nexvo/mods/ExpiryGuard;->setExpired(Z)V

    return-void
.end method

.method private static fetchRecord(Ljava/lang/String;[Lorg/json/JSONObject;)I
    .locals 7

    const/4 v0, 0x0

    move v1, v0

    .line 108
    :goto_0
    sget-object v2, Lcom/nexvo/mods/ExpiryGuard;->HOSTS:[Ljava/lang/String;

    array-length v3, v2

    if-ge v1, v3, :cond_4

    .line 110
    :try_start_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    aget-object v2, v2, v1

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "/api/collections/apks/records?perPage=200"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/nexvo/mods/ExpiryGuard;->httpGet(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 111
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 112
    const-string v2, "items"

    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_3

    :cond_0
    move v3, v0

    .line 114
    :goto_1
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v4

    if-ge v3, v4, :cond_3

    .line 115
    invoke-virtual {v2, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_2

    .line 117
    :cond_1
    const-string v5, "version"

    const-string v6, ""

    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_2

    .line 118
    invoke-virtual {v5}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    .line 119
    aput-object v4, p1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p0, 0x1

    return p0

    :cond_2
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    return v0

    :catchall_0
    :goto_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_4
    const/4 p0, -0x1

    return p0
.end method

.method private static httpGet(Ljava/lang/String;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 146
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;

    .line 147
    const-string v0, "GET"

    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/16 v0, 0x1770

    .line 148
    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setConnectTimeout(I)V

    .line 149
    invoke-virtual {p0, v0}, Ljava/net/HttpURLConnection;->setReadTimeout(I)V

    .line 150
    const-string v0, "Accept"

    const-string v1, "application/json"

    invoke-virtual {p0, v0, v1}, Ljava/net/HttpURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0

    const/16 v1, 0x190

    if-lt v0, v1, :cond_0

    .line 152
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v2

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    .line 153
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    if-eqz v2, :cond_2

    .line 155
    new-instance v4, Ljava/io/BufferedReader;

    new-instance v5, Ljava/io/InputStreamReader;

    const-string v6, "UTF-8"

    invoke-direct {v5, v2, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 157
    :goto_1
    invoke-virtual {v4}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    .line 158
    :cond_1
    invoke-virtual {v4}, Ljava/io/BufferedReader;->close()V

    .line 160
    :cond_2
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    if-ge v0, v1, :cond_3

    .line 162
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 161
    :cond_3
    new-instance p0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "HTTP "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static isVerLocked()Z
    .locals 1

    .line 55
    sget-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->verLocked:Z

    return v0
.end method

.method private static setExpired(Z)V
    .locals 4

    .line 131
    :try_start_0
    const-string v0, "com.nexvo.mods.AppState"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 132
    const-string v1, "INSTANCE"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 133
    const-string v2, "setExpired"

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    filled-new-array {v3}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    filled-new-array {p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-virtual {v0, v1, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method public static start(Landroid/content/Context;)V
    .locals 4

    .line 36
    sget-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->started:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 37
    sput-boolean v0, Lcom/nexvo/mods/ExpiryGuard;->started:Z

    .line 39
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 40
    iget-object v2, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    if-eqz v2, :cond_1

    iget-object v1, v1, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    sput-object v1, Lcom/nexvo/mods/ExpiryGuard;->verName:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    :catchall_0
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    .line 43
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lcom/nexvo/mods/ExpiryGuard$1;

    invoke-direct {v2, p0}, Lcom/nexvo/mods/ExpiryGuard$1;-><init>(Landroid/content/Context;)V

    const-string p0, "nexvo-expiry"

    invoke-direct {v1, v2, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 51
    invoke-virtual {v1, v0}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 52
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method private static stopEngine()V
    .locals 4

    .line 139
    :try_start_0
    const-string v0, "com.nexvo.mods.NexvoBridge"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    .line 140
    const-string v1, "INSTANCE"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    .line 141
    const-string v3, "stop"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method
