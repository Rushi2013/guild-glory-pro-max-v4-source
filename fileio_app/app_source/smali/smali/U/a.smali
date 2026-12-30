.class public final synthetic LU/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LU/a;->d:I

    iput-object p1, p0, LU/a;->e:Ljava/lang/Object;

    iput-object p3, p0, LU/a;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget v0, p0, LU/a;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LU/a;->e:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object v1, p0, LU/a;->f:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v1, Lp1/H;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    iget-boolean v1, v1, Lp1/H;->b:Z

    .line 24
    .line 25
    if-nez v1, :cond_1

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    invoke-static {v0, v1}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$setStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;Z)V

    .line 29
    .line 30
    .line 31
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$removeOverlay(Lcom/guild/glory/updated/dbs3/engine/BotService;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getStopWatch$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/lang/Runnable;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-wide/16 v2, 0x2bc

    .line 47
    .line 48
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 49
    .line 50
    .line 51
    :goto_0
    return-void

    .line 52
    :pswitch_0
    iget-object v0, p0, LU/a;->e:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v0, Landroidx/profileinstaller/ProfileInstallerInitializer;

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 60
    .line 61
    const/16 v1, 0x1c

    .line 62
    .line 63
    if-lt v0, v1, :cond_2

    .line 64
    .line 65
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, Lj1/h;->a(Landroid/os/Looper;)Landroid/os/Handler;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    new-instance v0, Landroid/os/Handler;

    .line 75
    .line 76
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 81
    .line 82
    .line 83
    :goto_1
    new-instance v1, Ljava/util/Random;

    .line 84
    .line 85
    invoke-direct {v1}, Ljava/util/Random;-><init>()V

    .line 86
    .line 87
    .line 88
    const/16 v2, 0x3e8

    .line 89
    .line 90
    const/4 v3, 0x1

    .line 91
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 92
    .line 93
    .line 94
    move-result v2

    .line 95
    invoke-virtual {v1, v2}, Ljava/util/Random;->nextInt(I)I

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    new-instance v2, Lj1/f;

    .line 100
    .line 101
    iget-object v3, p0, LU/a;->f:Ljava/lang/Object;

    .line 102
    .line 103
    check-cast v3, Landroid/content/Context;

    .line 104
    .line 105
    const/4 v4, 0x0

    .line 106
    invoke-direct {v2, v3, v4}, Lj1/f;-><init>(Landroid/content/Context;I)V

    .line 107
    .line 108
    .line 109
    add-int/lit16 v1, v1, 0x1388

    .line 110
    .line 111
    int-to-long v3, v1

    .line 112
    invoke-virtual {v0, v2, v3, v4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 113
    .line 114
    .line 115
    return-void

    .line 116
    :pswitch_1
    iget-object v0, p0, LU/a;->e:Ljava/lang/Object;

    .line 117
    .line 118
    check-cast v0, Lcom/guild/glory/updated/dbs3/MainActivity;

    .line 119
    .line 120
    iget-object v1, p0, LU/a;->f:Ljava/lang/Object;

    .line 121
    .line 122
    check-cast v1, Lb/F;

    .line 123
    .line 124
    invoke-static {v0, v1}, Lb/p;->access$addObserverForBackInvoker(Lb/p;Lb/F;)V

    .line 125
    .line 126
    .line 127
    return-void

    .line 128
    :pswitch_2
    iget-object v0, p0, LU/a;->e:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v0, LU/d;

    .line 131
    .line 132
    iget-object v1, p0, LU/a;->f:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v1, Landroid/util/LongSparseArray;

    .line 135
    .line 136
    invoke-static {v0, v1}, LU/b;->a(LU/d;Landroid/util/LongSparseArray;)V

    .line 137
    .line 138
    .line 139
    return-void

    .line 140
    nop

    .line 141
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
