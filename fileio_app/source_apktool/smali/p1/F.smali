.class public final Lp1/F;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;
    .locals 2

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    const-string v0, "context"

    .line 3
    .line 4
    invoke-static {p1, v0}, LD1/i;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    new-instance v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    const-string v1, "getApplicationContext(...)"

    .line 20
    .line 21
    invoke-static {p1, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-direct {v0, p1, v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;-><init>(Landroid/content/Context;LD1/f;)V

    .line 26
    .line 27
    .line 28
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$setInstance$cp(Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 29
    .line 30
    .line 31
    goto :goto_0

    .line 32
    :catchall_0
    move-exception p1

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    :goto_0
    monitor-exit p0

    .line 35
    return-object v0

    .line 36
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 37
    throw p1
.end method
