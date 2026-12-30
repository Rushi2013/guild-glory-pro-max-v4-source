.class public final Lp1/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lp1/i;->d:I

    iput-object p2, p0, Lp1/i;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget v0, p0, Lp1/i;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lr0/w;

    .line 9
    .line 10
    invoke-virtual {v0, p0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 11
    .line 12
    .line 13
    iget-object v2, v0, Lr0/w;->p0:Landroid/view/MotionEvent;

    .line 14
    .line 15
    if-eqz v2, :cond_3

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {v2, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    const/4 v3, 0x3

    .line 23
    const/4 v4, 0x1

    .line 24
    if-ne v1, v3, :cond_0

    .line 25
    .line 26
    move v0, v4

    .line 27
    :cond_0
    invoke-virtual {v2}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    const/16 v0, 0xa

    .line 34
    .line 35
    if-eq v1, v0, :cond_3

    .line 36
    .line 37
    if-eq v1, v4, :cond_3

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    if-eq v1, v4, :cond_3

    .line 41
    .line 42
    :goto_0
    const/4 v0, 0x7

    .line 43
    if-eq v1, v0, :cond_2

    .line 44
    .line 45
    const/16 v3, 0x9

    .line 46
    .line 47
    if-eq v1, v3, :cond_2

    .line 48
    .line 49
    const/4 v0, 0x2

    .line 50
    :cond_2
    move v3, v0

    .line 51
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 52
    .line 53
    move-object v1, v0

    .line 54
    check-cast v1, Lr0/w;

    .line 55
    .line 56
    iget-wide v4, v1, Lr0/w;->q0:J

    .line 57
    .line 58
    const/4 v6, 0x0

    .line 59
    invoke-virtual/range {v1 .. v6}, Lr0/w;->H(Landroid/view/MotionEvent;IJZ)V

    .line 60
    .line 61
    .line 62
    :cond_3
    return-void

    .line 63
    :pswitch_0
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 66
    .line 67
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Z

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    if-nez v1, :cond_4

    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_4
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayExecutor$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/util/concurrent/ExecutorService;

    .line 75
    .line 76
    .line 77
    move-result-object v1

    .line 78
    new-instance v2, Lp1/h;

    .line 79
    .line 80
    const/4 v3, 0x2

    .line 81
    invoke-direct {v2, v0, v3}, Lp1/h;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 82
    .line 83
    .line 84
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 85
    .line 86
    .line 87
    :goto_1
    return-void

    .line 88
    :pswitch_1
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 91
    .line 92
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayRoot$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v1

    .line 96
    if-nez v1, :cond_5

    .line 97
    .line 98
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getBubbleRoot$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-nez v1, :cond_5

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_5
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayExecutor$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/util/concurrent/ExecutorService;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    new-instance v2, Lp1/h;

    .line 110
    .line 111
    const/4 v3, 0x1

    .line 112
    invoke-direct {v2, v0, v3}, Lp1/h;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 113
    .line 114
    .line 115
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 116
    .line 117
    .line 118
    :goto_2
    return-void

    .line 119
    :pswitch_2
    invoke-static {}, Lp1/r;->g()Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_7

    .line 124
    .line 125
    invoke-static {}, Lp1/r;->j()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-nez v0, :cond_6

    .line 130
    .line 131
    goto :goto_3

    .line 132
    :cond_6
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 135
    .line 136
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getGuardHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    const-wide/16 v1, 0x3e8

    .line 141
    .line 142
    invoke-virtual {v0, p0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 143
    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_7
    :goto_3
    sget-object v0, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 147
    .line 148
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    .line 150
    .line 151
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_8

    .line 156
    .line 157
    invoke-virtual {v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 158
    .line 159
    .line 160
    :cond_8
    sget-object v0, Lp1/u;->f:Lp1/u;

    .line 161
    .line 162
    if-eqz v0, :cond_9

    .line 163
    .line 164
    invoke-virtual {v0}, Lp1/u;->d()V

    .line 165
    .line 166
    .line 167
    :cond_9
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 168
    .line 169
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 170
    .line 171
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$removeOverlay(Lcom/guild/glory/updated/dbs3/engine/BotService;)V

    .line 172
    .line 173
    .line 174
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 175
    .line 176
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 177
    .line 178
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    .line 179
    .line 180
    .line 181
    :goto_4
    return-void

    .line 182
    :pswitch_3
    iget-object v0, p0, Lp1/i;->e:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v0, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 185
    .line 186
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getAccessExecutor$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/util/concurrent/ExecutorService;

    .line 187
    .line 188
    .line 189
    move-result-object v1

    .line 190
    new-instance v2, Lp1/h;

    .line 191
    .line 192
    const/4 v3, 0x0

    .line 193
    invoke-direct {v2, v0, v3}, Lp1/h;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V

    .line 194
    .line 195
    .line 196
    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 197
    .line 198
    .line 199
    return-void

    .line 200
    nop

    .line 201
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
