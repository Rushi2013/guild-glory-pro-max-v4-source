.class public final Lp/R0;
.super Lx1/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;

.field public h:LD1/t;

.field public i:J

.field public j:I

.field public synthetic k:Ljava/lang/Object;

.field public final synthetic l:LM1/w;

.field public final synthetic m:Lkotlin/jvm/functions/Function3;

.field public final synthetic n:Lkotlin/jvm/functions/Function1;

.field public final synthetic o:Lkotlin/jvm/functions/Function1;

.field public final synthetic p:Lkotlin/jvm/functions/Function1;

.field public final synthetic q:Lp/Q;


# direct methods
.method public constructor <init>(LM1/w;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/R0;->l:LM1/w;

    .line 2
    .line 3
    iput-object p2, p0, Lp/R0;->m:Lkotlin/jvm/functions/Function3;

    .line 4
    .line 5
    iput-object p3, p0, Lp/R0;->n:Lkotlin/jvm/functions/Function1;

    .line 6
    .line 7
    iput-object p4, p0, Lp/R0;->o:Lkotlin/jvm/functions/Function1;

    .line 8
    .line 9
    iput-object p5, p0, Lp/R0;->p:Lkotlin/jvm/functions/Function1;

    .line 10
    .line 11
    iput-object p6, p0, Lp/R0;->q:Lp/Q;

    .line 12
    .line 13
    invoke-direct {p0, p7}, Lx1/h;-><init>(Lv1/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 9

    .line 1
    new-instance v8, Lp/R0;

    .line 2
    .line 3
    iget-object v5, p0, Lp/R0;->p:Lkotlin/jvm/functions/Function1;

    .line 4
    .line 5
    iget-object v6, p0, Lp/R0;->q:Lp/Q;

    .line 6
    .line 7
    iget-object v1, p0, Lp/R0;->l:LM1/w;

    .line 8
    .line 9
    iget-object v2, p0, Lp/R0;->m:Lkotlin/jvm/functions/Function3;

    .line 10
    .line 11
    iget-object v3, p0, Lp/R0;->n:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    iget-object v4, p0, Lp/R0;->o:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    move-object v0, v8

    .line 16
    move-object v7, p2

    .line 17
    invoke-direct/range {v0 .. v7}, Lp/R0;-><init>(LM1/w;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V

    .line 18
    .line 19
    .line 20
    iput-object p1, v8, Lp/R0;->k:Ljava/lang/Object;

    .line 21
    .line 22
    return-object v8
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v2, v0, Lp/R0;->j:I

    .line 6
    .line 7
    iget-object v10, v0, Lp/R0;->q:Lp/Q;

    .line 8
    .line 9
    const/4 v11, 0x0

    .line 10
    iget-object v12, v0, Lp/R0;->l:LM1/w;

    .line 11
    .line 12
    const/4 v13, 0x0

    .line 13
    const/4 v14, 0x3

    .line 14
    iget-object v3, v0, Lp/R0;->m:Lkotlin/jvm/functions/Function3;

    .line 15
    .line 16
    iget-object v15, v0, Lp/R0;->p:Lkotlin/jvm/functions/Function1;

    .line 17
    .line 18
    iget-object v9, v0, Lp/R0;->n:Lkotlin/jvm/functions/Function1;

    .line 19
    .line 20
    packed-switch v2, :pswitch_data_0

    .line 21
    .line 22
    .line 23
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 24
    .line 25
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    .line 27
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    throw v1

    .line 31
    :pswitch_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    move-object/from16 v17, v12

    .line 35
    .line 36
    move-object v2, v13

    .line 37
    goto/16 :goto_9

    .line 38
    .line 39
    :pswitch_1
    iget-object v2, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast v2, Lk0/s;

    .line 42
    .line 43
    iget-object v3, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v3, LD1/t;

    .line 46
    .line 47
    iget-object v4, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast v4, Lk0/A;

    .line 50
    .line 51
    :try_start_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Lk0/k; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    .line 53
    .line 54
    goto/16 :goto_a

    .line 55
    .line 56
    :catch_0
    move-object/from16 v17, v12

    .line 57
    .line 58
    move-object v12, v9

    .line 59
    goto/16 :goto_8

    .line 60
    .line 61
    :pswitch_2
    iget-wide v4, v0, Lp/R0;->i:J

    .line 62
    .line 63
    iget-object v2, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v2, LD1/t;

    .line 66
    .line 67
    iget-object v6, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v6, Lk0/A;

    .line 70
    .line 71
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    move-object v11, v2

    .line 75
    move-wide v7, v4

    .line 76
    move-object v14, v6

    .line 77
    move-object/from16 v16, v15

    .line 78
    .line 79
    move-object/from16 v2, p1

    .line 80
    .line 81
    goto/16 :goto_6

    .line 82
    .line 83
    :pswitch_3
    iget-wide v4, v0, Lp/R0;->i:J

    .line 84
    .line 85
    iget-object v2, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v2, LD1/t;

    .line 88
    .line 89
    iget-object v6, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 90
    .line 91
    check-cast v6, Lk0/A;

    .line 92
    .line 93
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    goto/16 :goto_4

    .line 97
    .line 98
    :pswitch_4
    iget-wide v4, v0, Lp/R0;->i:J

    .line 99
    .line 100
    iget-object v2, v0, Lp/R0;->h:LD1/t;

    .line 101
    .line 102
    iget-object v6, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 103
    .line 104
    check-cast v6, LD1/t;

    .line 105
    .line 106
    iget-object v7, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 107
    .line 108
    check-cast v7, Lk0/s;

    .line 109
    .line 110
    iget-object v8, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast v8, Lk0/A;

    .line 113
    .line 114
    :try_start_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catch Lk0/k; {:try_start_1 .. :try_end_1} :catch_1

    .line 115
    .line 116
    .line 117
    move-object v11, v8

    .line 118
    move-object v8, v7

    .line 119
    move-object v7, v6

    .line 120
    move-object/from16 v6, p1

    .line 121
    .line 122
    goto/16 :goto_2

    .line 123
    .line 124
    :catch_1
    move-object v2, v6

    .line 125
    :catch_2
    move-object v6, v8

    .line 126
    goto/16 :goto_3

    .line 127
    .line 128
    :pswitch_5
    iget-object v2, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v2, Lk0/A;

    .line 131
    .line 132
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    move-object/from16 v4, p1

    .line 136
    .line 137
    :cond_0
    move-object v8, v2

    .line 138
    goto :goto_0

    .line 139
    :pswitch_6
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v2, Lk0/A;

    .line 145
    .line 146
    iput-object v2, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 147
    .line 148
    const/4 v4, 0x1

    .line 149
    iput v4, v0, Lp/R0;->j:I

    .line 150
    .line 151
    invoke-static {v2, v0, v14}, Lp/U0;->c(Lk0/A;Lx1/h;I)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v4

    .line 155
    if-ne v4, v1, :cond_0

    .line 156
    .line 157
    return-object v1

    .line 158
    :goto_0
    move-object v7, v4

    .line 159
    check-cast v7, Lk0/s;

    .line 160
    .line 161
    invoke-virtual {v7}, Lk0/s;->a()V

    .line 162
    .line 163
    .line 164
    new-instance v2, Lp/G0;

    .line 165
    .line 166
    invoke-direct {v2, v10, v13}, Lp/G0;-><init>(Lp/Q;Lv1/d;)V

    .line 167
    .line 168
    .line 169
    invoke-static {v12, v13, v11, v2, v14}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 170
    .line 171
    .line 172
    sget-object v2, Lp/U0;->a:Lp/v0;

    .line 173
    .line 174
    if-eq v3, v2, :cond_1

    .line 175
    .line 176
    new-instance v2, Lp/H0;

    .line 177
    .line 178
    invoke-direct {v2, v3, v10, v7, v13}, Lp/H0;-><init>(Lkotlin/jvm/functions/Function3;Lp/Q;Lk0/s;Lv1/d;)V

    .line 179
    .line 180
    .line 181
    invoke-static {v12, v13, v11, v2, v14}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 182
    .line 183
    .line 184
    :cond_1
    if-eqz v9, :cond_2

    .line 185
    .line 186
    invoke-virtual {v8}, Lk0/A;->d()Lr0/W0;

    .line 187
    .line 188
    .line 189
    move-result-object v2

    .line 190
    invoke-interface {v2}, Lr0/W0;->f()J

    .line 191
    .line 192
    .line 193
    move-result-wide v4

    .line 194
    goto :goto_1

    .line 195
    :cond_2
    const-wide v4, 0x3fffffffffffffffL    # 1.9999999999999998

    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    :goto_1
    new-instance v2, LD1/t;

    .line 201
    .line 202
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 203
    .line 204
    .line 205
    :try_start_2
    new-instance v6, Lp/I0;

    .line 206
    .line 207
    invoke-direct {v6, v13}, Lx1/h;-><init>(Lv1/d;)V

    .line 208
    .line 209
    .line 210
    iput-object v8, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 211
    .line 212
    iput-object v7, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 213
    .line 214
    iput-object v2, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 215
    .line 216
    iput-object v2, v0, Lp/R0;->h:LD1/t;

    .line 217
    .line 218
    iput-wide v4, v0, Lp/R0;->i:J

    .line 219
    .line 220
    const/4 v11, 0x2

    .line 221
    iput v11, v0, Lp/R0;->j:I

    .line 222
    .line 223
    invoke-virtual {v8, v4, v5, v6, v0}, Lk0/A;->e(JLkotlin/jvm/functions/Function2;Lx1/a;)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v6
    :try_end_2
    .catch Lk0/k; {:try_start_2 .. :try_end_2} :catch_2

    .line 227
    if-ne v6, v1, :cond_3

    .line 228
    .line 229
    return-object v1

    .line 230
    :cond_3
    move-object v11, v8

    .line 231
    move-object v8, v7

    .line 232
    move-object v7, v2

    .line 233
    :goto_2
    :try_start_3
    iput-object v6, v2, LD1/t;->d:Ljava/lang/Object;

    .line 234
    .line 235
    iget-object v2, v7, LD1/t;->d:Ljava/lang/Object;

    .line 236
    .line 237
    if-nez v2, :cond_4

    .line 238
    .line 239
    new-instance v2, Lp/J0;

    .line 240
    .line 241
    invoke-direct {v2, v10, v13}, Lp/J0;-><init>(Lp/Q;Lv1/d;)V

    .line 242
    .line 243
    .line 244
    const/4 v6, 0x0

    .line 245
    invoke-static {v12, v13, v6, v2, v14}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 246
    .line 247
    .line 248
    goto :goto_5

    .line 249
    :catch_3
    move-object v2, v7

    .line 250
    move-object v7, v8

    .line 251
    move-object v6, v11

    .line 252
    goto :goto_3

    .line 253
    :cond_4
    check-cast v2, Lk0/s;

    .line 254
    .line 255
    invoke-virtual {v2}, Lk0/s;->a()V

    .line 256
    .line 257
    .line 258
    new-instance v2, Lp/K0;

    .line 259
    .line 260
    invoke-direct {v2, v10, v13}, Lp/K0;-><init>(Lp/Q;Lv1/d;)V

    .line 261
    .line 262
    .line 263
    const/4 v6, 0x0

    .line 264
    invoke-static {v12, v13, v6, v2, v14}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;
    :try_end_3
    .catch Lk0/k; {:try_start_3 .. :try_end_3} :catch_3

    .line 265
    .line 266
    .line 267
    goto :goto_5

    .line 268
    :goto_3
    if-eqz v9, :cond_5

    .line 269
    .line 270
    iget-wide v7, v7, Lk0/s;->c:J

    .line 271
    .line 272
    new-instance v11, LY/c;

    .line 273
    .line 274
    invoke-direct {v11, v7, v8}, LY/c;-><init>(J)V

    .line 275
    .line 276
    .line 277
    invoke-interface {v9, v11}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    :cond_5
    iput-object v6, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 281
    .line 282
    iput-object v2, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 283
    .line 284
    iput-object v13, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 285
    .line 286
    iput-object v13, v0, Lp/R0;->h:LD1/t;

    .line 287
    .line 288
    iput-wide v4, v0, Lp/R0;->i:J

    .line 289
    .line 290
    iput v14, v0, Lp/R0;->j:I

    .line 291
    .line 292
    invoke-static {v6, v0}, Lp/U0;->a(Lk0/A;Lx1/a;)Ljava/lang/Object;

    .line 293
    .line 294
    .line 295
    move-result-object v7

    .line 296
    if-ne v7, v1, :cond_6

    .line 297
    .line 298
    return-object v1

    .line 299
    :cond_6
    :goto_4
    new-instance v7, Lp/L0;

    .line 300
    .line 301
    invoke-direct {v7, v10, v13}, Lp/L0;-><init>(Lp/Q;Lv1/d;)V

    .line 302
    .line 303
    .line 304
    const/4 v8, 0x0

    .line 305
    invoke-static {v12, v13, v8, v7, v14}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 306
    .line 307
    .line 308
    move-object v7, v2

    .line 309
    move-object v11, v6

    .line 310
    :goto_5
    iget-object v2, v7, LD1/t;->d:Ljava/lang/Object;

    .line 311
    .line 312
    if-eqz v2, :cond_e

    .line 313
    .line 314
    iget-object v6, v0, Lp/R0;->o:Lkotlin/jvm/functions/Function1;

    .line 315
    .line 316
    if-nez v6, :cond_7

    .line 317
    .line 318
    if-eqz v15, :cond_e

    .line 319
    .line 320
    check-cast v2, Lk0/s;

    .line 321
    .line 322
    new-instance v1, LY/c;

    .line 323
    .line 324
    iget-wide v2, v2, Lk0/s;->c:J

    .line 325
    .line 326
    invoke-direct {v1, v2, v3}, LY/c;-><init>(J)V

    .line 327
    .line 328
    .line 329
    invoke-interface {v15, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    goto/16 :goto_a

    .line 333
    .line 334
    :cond_7
    check-cast v2, Lk0/s;

    .line 335
    .line 336
    iput-object v11, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 337
    .line 338
    iput-object v7, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 339
    .line 340
    iput-object v13, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 341
    .line 342
    iput-object v13, v0, Lp/R0;->h:LD1/t;

    .line 343
    .line 344
    iput-wide v4, v0, Lp/R0;->i:J

    .line 345
    .line 346
    const/4 v6, 0x4

    .line 347
    iput v6, v0, Lp/R0;->j:I

    .line 348
    .line 349
    sget-object v6, Lp/U0;->a:Lp/v0;

    .line 350
    .line 351
    invoke-virtual {v11}, Lk0/A;->d()Lr0/W0;

    .line 352
    .line 353
    .line 354
    move-result-object v6

    .line 355
    move-object/from16 v16, v15

    .line 356
    .line 357
    invoke-interface {v6}, Lr0/W0;->e()J

    .line 358
    .line 359
    .line 360
    move-result-wide v14

    .line 361
    new-instance v6, Lp/x0;

    .line 362
    .line 363
    invoke-direct {v6, v2, v13}, Lp/x0;-><init>(Lk0/s;Lv1/d;)V

    .line 364
    .line 365
    .line 366
    invoke-virtual {v11, v14, v15, v6, v0}, Lk0/A;->f(JLp/x0;Lx1/a;)Ljava/lang/Object;

    .line 367
    .line 368
    .line 369
    move-result-object v2

    .line 370
    if-ne v2, v1, :cond_8

    .line 371
    .line 372
    return-object v1

    .line 373
    :cond_8
    move-object v14, v11

    .line 374
    move-object v11, v7

    .line 375
    move-wide v7, v4

    .line 376
    :goto_6
    check-cast v2, Lk0/s;

    .line 377
    .line 378
    if-nez v2, :cond_9

    .line 379
    .line 380
    if-eqz v16, :cond_e

    .line 381
    .line 382
    iget-object v1, v11, LD1/t;->d:Ljava/lang/Object;

    .line 383
    .line 384
    check-cast v1, Lk0/s;

    .line 385
    .line 386
    iget-wide v1, v1, Lk0/s;->c:J

    .line 387
    .line 388
    new-instance v3, LY/c;

    .line 389
    .line 390
    invoke-direct {v3, v1, v2}, LY/c;-><init>(J)V

    .line 391
    .line 392
    .line 393
    move-object/from16 v15, v16

    .line 394
    .line 395
    invoke-interface {v15, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 396
    .line 397
    .line 398
    goto/16 :goto_a

    .line 399
    .line 400
    :cond_9
    move-object/from16 v15, v16

    .line 401
    .line 402
    new-instance v4, Lp/M0;

    .line 403
    .line 404
    invoke-direct {v4, v10, v13}, Lp/M0;-><init>(Lp/Q;Lv1/d;)V

    .line 405
    .line 406
    .line 407
    const/4 v5, 0x0

    .line 408
    const/4 v6, 0x3

    .line 409
    invoke-static {v12, v13, v5, v4, v6}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 410
    .line 411
    .line 412
    sget-object v4, Lp/U0;->a:Lp/v0;

    .line 413
    .line 414
    if-eq v3, v4, :cond_a

    .line 415
    .line 416
    new-instance v4, Lp/N0;

    .line 417
    .line 418
    invoke-direct {v4, v3, v10, v2, v13}, Lp/N0;-><init>(Lkotlin/jvm/functions/Function3;Lp/Q;Lk0/s;Lv1/d;)V

    .line 419
    .line 420
    .line 421
    invoke-static {v12, v13, v5, v4, v6}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 422
    .line 423
    .line 424
    :cond_a
    :try_start_4
    new-instance v6, Lp/Q0;

    .line 425
    .line 426
    iget-object v4, v0, Lp/R0;->l:LM1/w;

    .line 427
    .line 428
    iget-object v5, v0, Lp/R0;->o:Lkotlin/jvm/functions/Function1;

    .line 429
    .line 430
    iget-object v3, v0, Lp/R0;->p:Lkotlin/jvm/functions/Function1;
    :try_end_4
    .catch Lk0/k; {:try_start_4 .. :try_end_4} :catch_5

    .line 431
    .line 432
    const/16 v16, 0x0

    .line 433
    .line 434
    move-object/from16 v17, v3

    .line 435
    .line 436
    move-object v3, v6

    .line 437
    move-object v13, v6

    .line 438
    move-object/from16 v6, v17

    .line 439
    .line 440
    move-wide/from16 v18, v7

    .line 441
    .line 442
    move-object v7, v11

    .line 443
    move-object v8, v10

    .line 444
    move-object/from16 v17, v12

    .line 445
    .line 446
    move-object v12, v9

    .line 447
    move-object/from16 v9, v16

    .line 448
    .line 449
    :try_start_5
    invoke-direct/range {v3 .. v9}, Lp/Q0;-><init>(LM1/w;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LD1/t;Lp/Q;Lv1/d;)V

    .line 450
    .line 451
    .line 452
    iput-object v14, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 453
    .line 454
    iput-object v11, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 455
    .line 456
    iput-object v2, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 457
    .line 458
    const/4 v3, 0x5

    .line 459
    iput v3, v0, Lp/R0;->j:I

    .line 460
    .line 461
    move-wide/from16 v4, v18

    .line 462
    .line 463
    invoke-virtual {v14, v4, v5, v13, v0}, Lk0/A;->e(JLkotlin/jvm/functions/Function2;Lx1/a;)Ljava/lang/Object;

    .line 464
    .line 465
    .line 466
    move-result-object v2
    :try_end_5
    .catch Lk0/k; {:try_start_5 .. :try_end_5} :catch_4

    .line 467
    if-ne v2, v1, :cond_e

    .line 468
    .line 469
    return-object v1

    .line 470
    :catch_4
    :goto_7
    move-object v3, v11

    .line 471
    move-object v4, v14

    .line 472
    goto :goto_8

    .line 473
    :catch_5
    move-object/from16 v17, v12

    .line 474
    .line 475
    move-object v12, v9

    .line 476
    goto :goto_7

    .line 477
    :goto_8
    if-eqz v15, :cond_b

    .line 478
    .line 479
    iget-object v3, v3, LD1/t;->d:Ljava/lang/Object;

    .line 480
    .line 481
    check-cast v3, Lk0/s;

    .line 482
    .line 483
    iget-wide v5, v3, Lk0/s;->c:J

    .line 484
    .line 485
    new-instance v3, LY/c;

    .line 486
    .line 487
    invoke-direct {v3, v5, v6}, LY/c;-><init>(J)V

    .line 488
    .line 489
    .line 490
    invoke-interface {v15, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 491
    .line 492
    .line 493
    :cond_b
    if-eqz v12, :cond_c

    .line 494
    .line 495
    iget-wide v2, v2, Lk0/s;->c:J

    .line 496
    .line 497
    new-instance v5, LY/c;

    .line 498
    .line 499
    invoke-direct {v5, v2, v3}, LY/c;-><init>(J)V

    .line 500
    .line 501
    .line 502
    invoke-interface {v12, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 503
    .line 504
    .line 505
    :cond_c
    const/4 v2, 0x0

    .line 506
    iput-object v2, v0, Lp/R0;->k:Ljava/lang/Object;

    .line 507
    .line 508
    iput-object v2, v0, Lp/R0;->f:Ljava/lang/Object;

    .line 509
    .line 510
    iput-object v2, v0, Lp/R0;->g:Ljava/lang/Object;

    .line 511
    .line 512
    const/4 v3, 0x6

    .line 513
    iput v3, v0, Lp/R0;->j:I

    .line 514
    .line 515
    invoke-static {v4, v0}, Lp/U0;->a(Lk0/A;Lx1/a;)Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v3

    .line 519
    if-ne v3, v1, :cond_d

    .line 520
    .line 521
    return-object v1

    .line 522
    :cond_d
    :goto_9
    new-instance v1, Lp/F0;

    .line 523
    .line 524
    invoke-direct {v1, v10, v2}, Lp/F0;-><init>(Lp/Q;Lv1/d;)V

    .line 525
    .line 526
    .line 527
    move-object/from16 v4, v17

    .line 528
    .line 529
    const/4 v3, 0x0

    .line 530
    const/4 v5, 0x3

    .line 531
    invoke-static {v4, v2, v3, v1, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 532
    .line 533
    .line 534
    :cond_e
    :goto_a
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 535
    .line 536
    return-object v1

    .line 537
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk0/A;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/R0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/R0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/R0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
