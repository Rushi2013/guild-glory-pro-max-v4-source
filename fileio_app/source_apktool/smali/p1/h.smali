.class public final synthetic Lp1/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lcom/guild/glory/updated/dbs3/engine/BotService;


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/BotService;I)V
    .locals 0

    .line 1
    iput p2, p0, Lp1/h;->d:I

    iput-object p1, p0, Lp1/h;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    .line 1
    const/4 v0, 0x0

    .line 2
    const-string v1, "getApplicationContext(...)"

    .line 3
    .line 4
    iget v2, p0, Lp1/h;->d:I

    .line 5
    .line 6
    packed-switch v2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    sget-object v2, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 10
    .line 11
    iget-object v3, p0, Lp1/h;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-static {v4, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v2, v4}, Lp1/F;->a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v1, v0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->poll(ZZ)Lp1/H;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-static {v3}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    new-instance v2, LU/a;

    .line 33
    .line 34
    const/4 v4, 0x3

    .line 35
    invoke-direct {v2, v3, v4, v0}, LU/a;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    return-void

    .line 42
    :pswitch_0
    sget-object v2, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 43
    .line 44
    iget-object v4, p0, Lp1/h;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 45
    .line 46
    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 47
    .line 48
    .line 49
    move-result-object v3

    .line 50
    invoke-static {v3, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v2, v3}, Lp1/F;->a(Landroid/content/Context;)Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 54
    .line 55
    .line 56
    move-result-object v1

    .line 57
    invoke-virtual {v1, v0, v0}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->poll(ZZ)Lp1/H;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    if-eqz v1, :cond_0

    .line 62
    .line 63
    iget-object v2, v1, Lp1/H;->m:Ljava/util/List;

    .line 64
    .line 65
    if-eqz v2, :cond_0

    .line 66
    .line 67
    invoke-static {v2}, Ls1/l;->W(Ljava/util/List;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v2

    .line 71
    check-cast v2, Ljava/lang/String;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_0
    const/4 v2, 0x0

    .line 75
    :goto_0
    if-nez v2, :cond_1

    .line 76
    .line 77
    const-string v2, ""

    .line 78
    .line 79
    :cond_1
    move-object v9, v2

    .line 80
    if-eqz v1, :cond_2

    .line 81
    .line 82
    iget v2, v1, Lp1/H;->g:I

    .line 83
    .line 84
    move v5, v2

    .line 85
    goto :goto_1

    .line 86
    :cond_2
    move v5, v0

    .line 87
    :goto_1
    if-eqz v1, :cond_3

    .line 88
    .line 89
    iget v2, v1, Lp1/H;->f:I

    .line 90
    .line 91
    move v11, v2

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    move v11, v0

    .line 94
    :goto_2
    if-eqz v1, :cond_4

    .line 95
    .line 96
    iget-object v2, v1, Lp1/H;->l:Ljava/util/List;

    .line 97
    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 101
    .line 102
    .line 103
    move-result v2

    .line 104
    move v7, v2

    .line 105
    goto :goto_3

    .line 106
    :cond_4
    move v7, v0

    .line 107
    :goto_3
    if-eqz v1, :cond_6

    .line 108
    .line 109
    invoke-virtual {v1}, Lp1/H;->a()I

    .line 110
    .line 111
    .line 112
    move-result v2

    .line 113
    if-le v2, v7, :cond_5

    .line 114
    .line 115
    move v2, v7

    .line 116
    :cond_5
    move v6, v2

    .line 117
    goto :goto_4

    .line 118
    :cond_6
    move v6, v0

    .line 119
    :goto_4
    invoke-static {v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getStopRequested$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Z

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/4 v3, 0x1

    .line 124
    if-nez v2, :cond_8

    .line 125
    .line 126
    if-eqz v1, :cond_7

    .line 127
    .line 128
    iget-boolean v2, v1, Lp1/H;->c:Z

    .line 129
    .line 130
    if-ne v2, v3, :cond_7

    .line 131
    .line 132
    goto :goto_5

    .line 133
    :cond_7
    move v10, v0

    .line 134
    goto :goto_6

    .line 135
    :cond_8
    :goto_5
    move v10, v3

    .line 136
    :goto_6
    if-eqz v1, :cond_9

    .line 137
    .line 138
    iget-boolean v1, v1, Lp1/H;->b:Z

    .line 139
    .line 140
    if-ne v1, v3, :cond_9

    .line 141
    .line 142
    move v12, v3

    .line 143
    goto :goto_7

    .line 144
    :cond_9
    move v12, v0

    .line 145
    :goto_7
    invoke-static {v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayStartedAt$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)J

    .line 146
    .line 147
    .line 148
    move-result-wide v1

    .line 149
    const-wide/16 v13, 0x0

    .line 150
    .line 151
    cmp-long v1, v1, v13

    .line 152
    .line 153
    if-nez v1, :cond_a

    .line 154
    .line 155
    goto :goto_8

    .line 156
    :cond_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 157
    .line 158
    .line 159
    move-result-wide v0

    .line 160
    invoke-static {v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayStartedAt$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)J

    .line 161
    .line 162
    .line 163
    move-result-wide v2

    .line 164
    sub-long/2addr v0, v2

    .line 165
    const/16 v2, 0x3e8

    .line 166
    .line 167
    int-to-long v2, v2

    .line 168
    div-long/2addr v0, v2

    .line 169
    long-to-int v0, v0

    .line 170
    :goto_8
    div-int/lit8 v1, v0, 0x3c

    .line 171
    .line 172
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 173
    .line 174
    .line 175
    move-result-object v1

    .line 176
    rem-int/lit8 v0, v0, 0x3c

    .line 177
    .line 178
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 179
    .line 180
    .line 181
    move-result-object v0

    .line 182
    filled-new-array {v1, v0}, [Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const/4 v1, 0x2

    .line 187
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 188
    .line 189
    .line 190
    move-result-object v0

    .line 191
    const-string v1, "%02d:%02d"

    .line 192
    .line 193
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    move-result-object v8

    .line 197
    invoke-static {v4}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    new-instance v1, Lp1/j;

    .line 202
    .line 203
    move-object v3, v1

    .line 204
    invoke-direct/range {v3 .. v12}, Lp1/j;-><init>(Lcom/guild/glory/updated/dbs3/engine/BotService;IIILjava/lang/String;Ljava/lang/String;ZIZ)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 208
    .line 209
    .line 210
    return-void

    .line 211
    :pswitch_1
    iget-object v0, p0, Lp1/h;->e:Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 212
    .line 213
    sget-object v2, Lp1/r;->a:Ljava/io/File;

    .line 214
    .line 215
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 216
    .line 217
    .line 218
    move-result-object v2

    .line 219
    invoke-static {v2, v1}, LD1/i;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    invoke-static {v2}, Lp1/r;->a(Landroid/content/Context;)Lp1/A;

    .line 223
    .line 224
    .line 225
    move-result-object v1

    .line 226
    instance-of v1, v1, Lp1/z;

    .line 227
    .line 228
    if-eqz v1, :cond_c

    .line 229
    .line 230
    invoke-static {}, Lp1/r;->g()Z

    .line 231
    .line 232
    .line 233
    move-result v1

    .line 234
    if-nez v1, :cond_b

    .line 235
    .line 236
    goto :goto_9

    .line 237
    :cond_b
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$scheduleAccessCheck(Lcom/guild/glory/updated/dbs3/engine/BotService;)V

    .line 238
    .line 239
    .line 240
    goto :goto_a

    .line 241
    :cond_c
    :goto_9
    sget-object v1, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->Companion:Lp1/F;

    .line 242
    .line 243
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    .line 245
    .line 246
    invoke-static {}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->access$getInstance$cp()Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    if-eqz v1, :cond_d

    .line 251
    .line 252
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->forceStop()V

    .line 253
    .line 254
    .line 255
    :cond_d
    sget-object v1, Lp1/u;->f:Lp1/u;

    .line 256
    .line 257
    if-eqz v1, :cond_e

    .line 258
    .line 259
    invoke-virtual {v1}, Lp1/u;->d()V

    .line 260
    .line 261
    .line 262
    :cond_e
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$removeOverlay(Lcom/guild/glory/updated/dbs3/engine/BotService;)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0}, Landroid/app/Service;->stopSelf()V

    .line 266
    .line 267
    .line 268
    :goto_a
    return-void

    .line 269
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
