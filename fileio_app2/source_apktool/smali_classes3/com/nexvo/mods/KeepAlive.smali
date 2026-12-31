.class public final Lcom/nexvo/mods/KeepAlive;
.super Ljava/lang/Object;
.source "KeepAlive.java"


# static fields
.field private static final PERIOD_MS:J = 0x927c0L

.field private static final REQ:I = 0x12d43


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static pending(Landroid/content/Context;)Landroid/app/PendingIntent;
    .locals 3

    .line 17
    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/nexvo/mods/KeepAliveReceiver;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const v1, 0x12d43

    const/high16 v2, 0xc000000

    .line 20
    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0
.end method

.method public static start(Landroid/content/Context;)V
    .locals 8

    .line 25
    :try_start_0
    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/app/AlarmManager;

    if-nez v1, :cond_0

    return-void

    .line 27
    :cond_0
    invoke-static {p0}, Lcom/nexvo/mods/KeepAlive;->pending(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object v7

    .line 30
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    const-wide/32 v4, 0x927c0

    add-long v3, v2, v4

    const-wide/32 v5, 0x927c0

    const/4 v2, 0x2

    .line 29
    invoke-virtual/range {v1 .. v7}, Landroid/app/AlarmManager;->setInexactRepeating(IJJLandroid/app/PendingIntent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method

.method public static stop(Landroid/content/Context;)V
    .locals 1

    .line 41
    :try_start_0
    const-string v0, "alarm"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/AlarmManager;

    if-nez v0, :cond_0

    return-void

    .line 43
    :cond_0
    invoke-static {p0}, Lcom/nexvo/mods/KeepAlive;->pending(Landroid/content/Context;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {v0, p0}, Landroid/app/AlarmManager;->cancel(Landroid/app/PendingIntent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-void
.end method
