.class public final synthetic Lo1/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Lq1/f;


# direct methods
.method public synthetic constructor <init>(Lq1/f;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo1/e;->d:I

    iput-object p1, p0, Lo1/e;->e:Lq1/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lo1/e;->d:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lo1/e;->e:Lq1/f;

    .line 9
    .line 10
    invoke-virtual {v1}, Lq1/f;->e()V

    .line 11
    .line 12
    .line 13
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 14
    .line 15
    return-object v1

    .line 16
    :pswitch_0
    invoke-static {}, Lp1/r;->g()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iget-object v2, v0, Lo1/e;->e:Lq1/f;

    .line 21
    .line 22
    if-eqz v1, :cond_2

    .line 23
    .line 24
    invoke-static {}, Lp1/r;->j()Z

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-static {}, Lp1/k;->v()Z

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_2

    .line 35
    .line 36
    invoke-static {}, Lp1/r;->j()Z

    .line 37
    .line 38
    .line 39
    move-result v1

    .line 40
    if-nez v1, :cond_0

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_0
    iget-object v1, v2, Lq1/f;->c:Lp1/u;

    .line 44
    .line 45
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    .line 47
    .line 48
    invoke-static {}, Lp1/r;->j()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-nez v3, :cond_1

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_1
    const/4 v3, 0x0

    .line 56
    new-array v3, v3, [Ljava/lang/Object;

    .line 57
    .line 58
    new-instance v4, Lp1/t;

    .line 59
    .line 60
    const/4 v5, 0x1

    .line 61
    const-string v6, "clear_logs"

    .line 62
    .line 63
    invoke-direct {v4, v5, v1, v6, v3}, Lp1/t;-><init>(ZLp1/u;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 64
    .line 65
    .line 66
    iget-object v1, v1, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 67
    .line 68
    invoke-interface {v1, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 69
    .line 70
    .line 71
    :goto_0
    iget-object v1, v2, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 72
    .line 73
    invoke-virtual {v1}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->clearLogs()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    const/16 v22, 0x0

    .line 81
    .line 82
    const v25, 0x1ff7ff

    .line 83
    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    const/4 v5, 0x0

    .line 87
    const/4 v6, 0x0

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v8, 0x0

    .line 90
    const/4 v9, 0x0

    .line 91
    const/4 v10, 0x0

    .line 92
    const/4 v11, 0x0

    .line 93
    const/4 v12, 0x0

    .line 94
    const/4 v13, 0x0

    .line 95
    const/4 v14, 0x0

    .line 96
    const-string v15, ""

    .line 97
    .line 98
    const/16 v16, 0x0

    .line 99
    .line 100
    const/16 v17, 0x0

    .line 101
    .line 102
    const/16 v18, 0x0

    .line 103
    .line 104
    const/16 v19, 0x0

    .line 105
    .line 106
    const/16 v20, 0x0

    .line 107
    .line 108
    const/16 v21, 0x0

    .line 109
    .line 110
    const/16 v23, 0x0

    .line 111
    .line 112
    const/16 v24, 0x0

    .line 113
    .line 114
    invoke-static/range {v3 .. v25}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 115
    .line 116
    .line 117
    move-result-object v1

    .line 118
    invoke-virtual {v2, v1}, Lq1/f;->l(Lq1/i;)V

    .line 119
    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_2
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 123
    .line 124
    .line 125
    :goto_1
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 126
    .line 127
    return-object v1

    .line 128
    :pswitch_1
    invoke-static {}, Lp1/r;->j()Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    iget-object v2, v0, Lo1/e;->e:Lq1/f;

    .line 133
    .line 134
    if-eqz v1, :cond_7

    .line 135
    .line 136
    invoke-static {}, Lp1/r;->g()Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_7

    .line 141
    .line 142
    invoke-static {}, Lp1/r;->g()Z

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    if-eqz v1, :cond_8

    .line 147
    .line 148
    invoke-static {}, Lp1/r;->j()Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-nez v1, :cond_3

    .line 153
    .line 154
    goto :goto_2

    .line 155
    :cond_3
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iget-boolean v1, v1, Lq1/i;->a:Z

    .line 160
    .line 161
    if-nez v1, :cond_8

    .line 162
    .line 163
    invoke-virtual {v2}, Lq1/f;->h()Lq1/i;

    .line 164
    .line 165
    .line 166
    move-result-object v1

    .line 167
    iget-boolean v1, v1, Lq1/i;->b:Z

    .line 168
    .line 169
    if-eqz v1, :cond_4

    .line 170
    .line 171
    goto :goto_2

    .line 172
    :cond_4
    invoke-static {}, Lp1/k;->v()Z

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    if-eqz v1, :cond_8

    .line 177
    .line 178
    invoke-static {}, Lp1/r;->i()I

    .line 179
    .line 180
    .line 181
    move-result v1

    .line 182
    if-eqz v1, :cond_5

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_5
    iget-object v1, v2, Lq1/f;->c:Lp1/u;

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 188
    .line 189
    .line 190
    invoke-static {}, Lp1/r;->g()Z

    .line 191
    .line 192
    .line 193
    move-result v2

    .line 194
    if-eqz v2, :cond_8

    .line 195
    .line 196
    invoke-static {}, Lp1/r;->i()I

    .line 197
    .line 198
    .line 199
    move-result v2

    .line 200
    if-eqz v2, :cond_6

    .line 201
    .line 202
    goto :goto_2

    .line 203
    :cond_6
    const/4 v2, 0x0

    .line 204
    new-array v2, v2, [Ljava/lang/Object;

    .line 205
    .line 206
    new-instance v3, Lp1/t;

    .line 207
    .line 208
    const/4 v4, 0x1

    .line 209
    const-string v5, "delete_all_bots"

    .line 210
    .line 211
    invoke-direct {v3, v4, v1, v5, v2}, Lp1/t;-><init>(ZLp1/u;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 212
    .line 213
    .line 214
    iget-object v1, v1, Lp1/u;->a:Ljava/util/concurrent/ExecutorService;

    .line 215
    .line 216
    invoke-interface {v1, v3}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 217
    .line 218
    .line 219
    goto :goto_2

    .line 220
    :cond_7
    invoke-virtual {v2}, Lq1/f;->g()V

    .line 221
    .line 222
    .line 223
    :cond_8
    :goto_2
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 224
    .line 225
    return-object v1

    .line 226
    :pswitch_2
    iget-object v1, v0, Lo1/e;->e:Lq1/f;

    .line 227
    .line 228
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 229
    .line 230
    .line 231
    move-result-object v2

    .line 232
    iget-boolean v2, v2, Lq1/i;->b:Z

    .line 233
    .line 234
    iget-object v3, v1, Lq1/f;->c:Lp1/u;

    .line 235
    .line 236
    iget-object v4, v1, Lq1/f;->d:Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;

    .line 237
    .line 238
    if-eqz v2, :cond_9

    .line 239
    .line 240
    const/4 v2, 0x1

    .line 241
    iput-boolean v2, v1, Lq1/f;->g:Z

    .line 242
    .line 243
    invoke-virtual {v1}, Lq1/f;->h()Lq1/i;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    const/16 v24, 0x0

    .line 248
    .line 249
    const v27, 0x1ffffb

    .line 250
    .line 251
    .line 252
    const/4 v6, 0x0

    .line 253
    const/4 v7, 0x0

    .line 254
    const/4 v8, 0x1

    .line 255
    const/4 v9, 0x0

    .line 256
    const/4 v10, 0x0

    .line 257
    const/4 v11, 0x0

    .line 258
    const/4 v12, 0x0

    .line 259
    const/4 v13, 0x0

    .line 260
    const/4 v14, 0x0

    .line 261
    const/4 v15, 0x0

    .line 262
    const/16 v16, 0x0

    .line 263
    .line 264
    const/16 v17, 0x0

    .line 265
    .line 266
    const/16 v18, 0x0

    .line 267
    .line 268
    const/16 v19, 0x0

    .line 269
    .line 270
    const/16 v20, 0x0

    .line 271
    .line 272
    const/16 v21, 0x0

    .line 273
    .line 274
    const/16 v22, 0x0

    .line 275
    .line 276
    const/16 v23, 0x0

    .line 277
    .line 278
    const/16 v25, 0x0

    .line 279
    .line 280
    const/16 v26, 0x0

    .line 281
    .line 282
    invoke-static/range {v5 .. v27}, Lq1/i;->a(Lq1/i;ZZZZIIILjava/lang/Double;IILjava/lang/String;Ljava/lang/String;IIILjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lq1/i;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    invoke-virtual {v1, v2}, Lq1/f;->l(Lq1/i;)V

    .line 287
    .line 288
    .line 289
    invoke-virtual {v4}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->gracefulStop()V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v3}, Lp1/u;->d()V

    .line 293
    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_9
    const/4 v2, 0x0

    .line 297
    iput-boolean v2, v1, Lq1/f;->g:Z

    .line 298
    .line 299
    invoke-virtual {v4}, Lcom/guild/glory/updated/dbs3/engine/TargetEngineBridge;->gracefulStop()V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v3}, Lp1/u;->d()V

    .line 303
    .line 304
    .line 305
    invoke-virtual {v1}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 306
    .line 307
    .line 308
    move-result-object v2

    .line 309
    new-instance v3, Landroid/content/Intent;

    .line 310
    .line 311
    invoke-virtual {v1}, Landroidx/lifecycle/a;->d()Landroid/app/Application;

    .line 312
    .line 313
    .line 314
    move-result-object v1

    .line 315
    const-class v4, Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 316
    .line 317
    invoke-direct {v3, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2, v3}, Landroid/content/Context;->stopService(Landroid/content/Intent;)Z

    .line 321
    .line 322
    .line 323
    :goto_3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 324
    .line 325
    return-object v1

    .line 326
    :pswitch_3
    iget-object v1, v0, Lo1/e;->e:Lq1/f;

    .line 327
    .line 328
    invoke-virtual {v1}, Lq1/f;->e()V

    .line 329
    .line 330
    .line 331
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 332
    .line 333
    return-object v1

    .line 334
    nop

    .line 335
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
