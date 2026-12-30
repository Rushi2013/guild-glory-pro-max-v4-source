.class public final Lp1/u;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final e:LE0/a;

.field public static volatile f:Lp1/u;


# instance fields
.field public final a:Ljava/util/concurrent/ExecutorService;

.field public final b:Landroid/content/Context;

.field public volatile c:Z

.field public volatile d:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LE0/a;

    .line 2
    .line 3
    const/16 v1, 0x1a

    .line 4
    .line 5
    invoke-direct {v0, v1}, LE0/a;-><init>(I)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lp1/u;->e:LE0/a;

    .line 9
    .line 10
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Lp1/u;->b:Landroid/content/Context;

    .line 15
    .line 16
    new-instance p1, LC/t;

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    invoke-direct {p1, v1, p0}, LC/t;-><init>(ILjava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;[Ljava/lang/Object;J)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    iget-object v0, p0, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 2
    .line 3
    new-instance v1, Lp1/s;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1, p2}, Lp1/s;-><init>(Lp1/u;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    .line 9
    .line 10
    .line 11
    move-result-object p2

    .line 12
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 13
    .line 14
    invoke-interface {p2, p3, p4, v0}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    check-cast p2, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catchall_0
    move-exception p2

    .line 22
    const-string p3, " failed"

    .line 23
    .line 24
    invoke-virtual {p1, p3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    const-string p3, "DevelopBySureshEngine"

    .line 29
    .line 30
    invoke-static {p3, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 31
    .line 32
    .line 33
    const/4 p2, 0x0

    .line 34
    :goto_0
    return-object p2
.end method

.method public final b()V
    .locals 26

    .line 1
    new-instance v0, Ljava/io/File;

    .line 2
    .line 3
    move-object/from16 v1, p0

    .line 4
    .line 5
    iget-object v2, v1, Lp1/u;->b:Landroid/content/Context;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    const-string v4, "guild_glory_engine"

    .line 12
    .line 13
    invoke-direct {v0, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {v0}, LB1/k;->Q(Ljava/io/File;)V

    .line 17
    .line 18
    .line 19
    new-instance v0, Ljava/io/File;

    .line 20
    .line 21
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    const-string v4, ".v9_dbs_engine"

    .line 26
    .line 27
    invoke-direct {v0, v3, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 31
    .line 32
    .line 33
    move-result v3

    .line 34
    if-eqz v3, :cond_0

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    const-string v22, "ob56_session.json"

    .line 38
    .line 39
    const-string v23, "ob56_tcp_debug.log"

    .line 40
    .line 41
    const-string v4, "accounts.json"

    .line 42
    .line 43
    const-string v5, "accounts.txt"

    .line 44
    .line 45
    const-string v6, "accs.txt"

    .line 46
    .line 47
    const-string v7, "teams.json"

    .line 48
    .line 49
    const-string v8, "guilds.json"

    .line 50
    .line 51
    const-string v9, "team_stats.json"

    .line 52
    .line 53
    const-string v10, "token_cache.json"

    .line 54
    .line 55
    const-string v11, "devices.json"

    .line 56
    .line 57
    const-string v12, "glory.json"

    .line 58
    .line 59
    const-string v13, "clan_state.json"

    .line 60
    .line 61
    const-string v14, "clan_tracker.json"

    .line 62
    .line 63
    const-string v15, "match_resume.json"

    .line 64
    .line 65
    const-string v16, "equip_state.json"

    .line 66
    .line 67
    const-string v17, "orphans.json"

    .line 68
    .line 69
    const-string v18, "proxies.txt"

    .line 70
    .line 71
    const-string v19, "manual_br_debug.log"

    .line 72
    .line 73
    const-string v20, "ob56_diag.log"

    .line 74
    .line 75
    const-string v21, "ob56_trace.log"

    .line 76
    .line 77
    const-string v24, "udp_logs.txt"

    .line 78
    .line 79
    const-string v25, "udp_movement_profiles.json"

    .line 80
    .line 81
    filled-new-array/range {v4 .. v25}, [Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    const/4 v4, 0x0

    .line 86
    :goto_0
    const/16 v5, 0x16

    .line 87
    .line 88
    if-ge v4, v5, :cond_1

    .line 89
    .line 90
    aget-object v5, v3, v4

    .line 91
    .line 92
    new-instance v6, Ljava/io/File;

    .line 93
    .line 94
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    invoke-direct {v6, v7, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    .line 102
    .line 103
    .line 104
    add-int/lit8 v4, v4, 0x1

    .line 105
    .line 106
    goto :goto_0

    .line 107
    :cond_1
    new-instance v3, Ljava/io/File;

    .line 108
    .line 109
    invoke-virtual {v2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 110
    .line 111
    .line 112
    move-result-object v2

    .line 113
    const-string v4, "teams"

    .line 114
    .line 115
    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v3}, LB1/k;->Q(Ljava/io/File;)V

    .line 119
    .line 120
    .line 121
    :try_start_0
    const-string v2, "1"

    .line 122
    .line 123
    sget-object v3, LL1/a;->a:Ljava/nio/charset/Charset;

    .line 124
    .line 125
    invoke-static {v0, v2, v3}, LB1/k;->S(Ljava/io/File;Ljava/lang/String;Ljava/nio/charset/Charset;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 126
    .line 127
    .line 128
    :catchall_0
    return-void
.end method

.method public final declared-synchronized c()V
    .locals 7

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, Lp1/u;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    monitor-exit p0

    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_1
    invoke-virtual {p0}, Lp1/u;->b()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lp1/u;->b:Landroid/content/Context;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    const-string v1, "getAbsolutePath(...)"

    .line 22
    .line 23
    invoke-static {v0, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-static {}, Lcom/chaquo/python/Python;->isStarted()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_1

    .line 31
    .line 32
    new-instance v1, Lcom/chaquo/python/android/AndroidPlatform;

    .line 33
    .line 34
    iget-object v2, p0, Lp1/u;->b:Landroid/content/Context;

    .line 35
    .line 36
    invoke-direct {v1, v2}, Lcom/chaquo/python/android/AndroidPlatform;-><init>(Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v1}, Lcom/chaquo/python/Python;->start(Lcom/chaquo/python/Python$Platform;)V

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    move-exception v0

    .line 44
    goto/16 :goto_1

    .line 45
    .line 46
    :cond_1
    :goto_0
    invoke-static {}, Lcom/chaquo/python/Python;->getInstance()Lcom/chaquo/python/Python;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    const-string v2, "getInstance(...)"

    .line 51
    .line 52
    invoke-static {v1, v2}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    const-string v2, "os"

    .line 56
    .line 57
    invoke-virtual {v1, v2}, Lcom/chaquo/python/Python;->getModule(Ljava/lang/String;)Lcom/chaquo/python/PyObject;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    const-string v3, "getModule(...)"

    .line 62
    .line 63
    invoke-static {v2, v3}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 64
    .line 65
    .line 66
    const-string v3, "environ"

    .line 67
    .line 68
    invoke-virtual {v2, v3}, Lcom/chaquo/python/PyObject;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lcom/chaquo/python/PyObject;

    .line 73
    .line 74
    if-eqz v3, :cond_2

    .line 75
    .line 76
    const-string v4, "__setitem__"

    .line 77
    .line 78
    const-string v5, "LUCKYHUB_ROOT"

    .line 79
    .line 80
    filled-new-array {v5, v0}, [Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    invoke-virtual {v3, v4, v5}, Lcom/chaquo/python/PyObject;->callAttr(Ljava/lang/String;[Ljava/lang/Object;)Lcom/chaquo/python/PyObject;

    .line 85
    .line 86
    .line 87
    :cond_2
    const-string v3, "putenv"

    .line 88
    .line 89
    const-string v4, "LUCKYHUB_ROOT"

    .line 90
    .line 91
    filled-new-array {v4, v0}, [Ljava/lang/Object;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v2, v3, v4}, Lcom/chaquo/python/PyObject;->callAttr(Ljava/lang/String;[Ljava/lang/Object;)Lcom/chaquo/python/PyObject;

    .line 96
    .line 97
    .line 98
    const-string v3, "environ"

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Lcom/chaquo/python/PyObject;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v3

    .line 104
    check-cast v3, Lcom/chaquo/python/PyObject;

    .line 105
    .line 106
    if-eqz v3, :cond_3

    .line 107
    .line 108
    const-string v4, "__setitem__"

    .line 109
    .line 110
    const-string v5, "SURESH_ENGINE_DIR"

    .line 111
    .line 112
    const-string v6, ""

    .line 113
    .line 114
    filled-new-array {v5, v6}, [Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    invoke-virtual {v3, v4, v5}, Lcom/chaquo/python/PyObject;->callAttr(Ljava/lang/String;[Ljava/lang/Object;)Lcom/chaquo/python/PyObject;

    .line 119
    .line 120
    .line 121
    :cond_3
    const-string v3, "putenv"

    .line 122
    .line 123
    const-string v4, "SURESH_ENGINE_DIR"

    .line 124
    .line 125
    const-string v5, ""

    .line 126
    .line 127
    filled-new-array {v4, v5}, [Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    move-result-object v4

    .line 131
    invoke-virtual {v2, v3, v4}, Lcom/chaquo/python/PyObject;->callAttr(Ljava/lang/String;[Ljava/lang/Object;)Lcom/chaquo/python/PyObject;

    .line 132
    .line 133
    .line 134
    iget-object v2, p0, Lp1/u;->b:Landroid/content/Context;

    .line 135
    .line 136
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 137
    .line 138
    .line 139
    move-result-object v2

    .line 140
    sget v3, Lcom/guild/glory/updated/dbs3/R$raw;->dbsvault:I

    .line 141
    .line 142
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    .line 143
    .line 144
    .line 145
    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 146
    :try_start_2
    invoke-static {v2}, LD1/i;->b(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    invoke-static {v2}, Li0/c;->D(Ljava/io/InputStream;)[B

    .line 150
    .line 151
    .line 152
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 153
    const/4 v4, 0x0

    .line 154
    :try_start_3
    invoke-static {v2, v4}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 155
    .line 156
    .line 157
    iget-object v2, p0, Lp1/u;->b:Landroid/content/Context;

    .line 158
    .line 159
    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v2

    .line 163
    const-string v5, "getPackageName(...)"

    .line 164
    .line 165
    invoke-static {v2, v5}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 166
    .line 167
    .line 168
    invoke-static {v3, v2}, Lcom/guild/glory/updated/dbs3/engine/NativeVault;->decrypt([BLjava/lang/String;)[B

    .line 169
    .line 170
    .line 171
    move-result-object v2

    .line 172
    if-eqz v2, :cond_4

    .line 173
    .line 174
    const/4 v3, 0x2

    .line 175
    invoke-static {v2, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    const/4 v5, 0x0

    .line 180
    invoke-static {v2, v5}, Ljava/util/Arrays;->fill([BB)V

    .line 181
    .line 182
    .line 183
    const-string v2, "dbs_boot"

    .line 184
    .line 185
    invoke-virtual {v1, v2}, Lcom/chaquo/python/Python;->getModule(Ljava/lang/String;)Lcom/chaquo/python/PyObject;

    .line 186
    .line 187
    .line 188
    move-result-object v2

    .line 189
    const-string v5, "install"

    .line 190
    .line 191
    filled-new-array {v3, v0}, [Ljava/lang/Object;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v2, v5, v0}, Lcom/chaquo/python/PyObject;->callAttr(Ljava/lang/String;[Ljava/lang/Object;)Lcom/chaquo/python/PyObject;

    .line 196
    .line 197
    .line 198
    const-string v0, "android_engine"

    .line 199
    .line 200
    invoke-virtual {v1, v0}, Lcom/chaquo/python/Python;->getModule(Ljava/lang/String;)Lcom/chaquo/python/PyObject;

    .line 201
    .line 202
    .line 203
    const/4 v0, 0x1

    .line 204
    iput-boolean v0, p0, Lp1/u;->c:Z

    .line 205
    .line 206
    iput-object v4, p0, Lp1/u;->d:Ljava/lang/String;

    .line 207
    .line 208
    const-string v0, "DevelopBySureshEngine"

    .line 209
    .line 210
    const-string v1, "Android engine imported from memory vault"

    .line 211
    .line 212
    invoke-static {v0, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    .line 213
    .line 214
    .line 215
    goto :goto_2

    .line 216
    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 217
    .line 218
    const-string v1, "Engine vault verification failed"

    .line 219
    .line 220
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 224
    :catchall_1
    move-exception v0

    .line 225
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 226
    :catchall_2
    move-exception v1

    .line 227
    :try_start_5
    invoke-static {v2, v0}, LF1/a;->t(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    .line 228
    .line 229
    .line 230
    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 231
    :goto_1
    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    move-result-object v1

    .line 235
    iput-object v1, p0, Lp1/u;->d:Ljava/lang/String;

    .line 236
    .line 237
    const-string v1, "DevelopBySureshEngine"

    .line 238
    .line 239
    const-string v2, "Python init failed"

    .line 240
    .line 241
    invoke-static {v1, v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 242
    .line 243
    .line 244
    :goto_2
    monitor-exit p0

    .line 245
    return-void

    .line 246
    :catchall_3
    move-exception v0

    .line 247
    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 248
    throw v0
.end method

.method public final d()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Ljava/lang/Object;

    .line 3
    .line 4
    new-instance v2, Lp1/t;

    .line 5
    .line 6
    const-string v3, "stop"

    .line 7
    .line 8
    invoke-direct {v2, v0, p0, v3, v1}, Lp1/t;-><init>(ZLp1/u;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 12
    .line 13
    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
