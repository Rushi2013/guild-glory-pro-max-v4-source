.class public final LG/P0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:Lj/C;

.field public i:Lkotlin/jvm/functions/Function1;

.field public j:LO1/f;

.field public k:LQ/h;

.field public l:Ljava/lang/Object;

.field public m:I

.field public synthetic n:Ljava/lang/Object;

.field public final synthetic o:LD1/j;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;Lv1/d;)V
    .locals 0

    .line 1
    check-cast p1, LD1/j;

    .line 2
    .line 3
    iput-object p1, p0, LG/P0;->o:LD1/j;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p2}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    new-instance v0, LG/P0;

    .line 2
    .line 3
    iget-object v1, p0, LG/P0;->o:LD1/j;

    .line 4
    .line 5
    invoke-direct {v0, v1, p2}, LG/P0;-><init>(Lkotlin/jvm/functions/Function0;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    iput-object p1, v0, LG/P0;->n:Ljava/lang/Object;

    .line 9
    .line 10
    return-object v0
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 23

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    const/4 v2, 0x3

    .line 5
    sget-object v3, Lw1/a;->d:Lw1/a;

    .line 6
    .line 7
    iget v4, v1, LG/P0;->m:I

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, 0x2

    .line 11
    if-eqz v4, :cond_3

    .line 12
    .line 13
    if-eq v4, v0, :cond_2

    .line 14
    .line 15
    if-eq v4, v6, :cond_1

    .line 16
    .line 17
    if-ne v4, v2, :cond_0

    .line 18
    .line 19
    iget-object v4, v1, LG/P0;->l:Ljava/lang/Object;

    .line 20
    .line 21
    iget-object v7, v1, LG/P0;->k:LQ/h;

    .line 22
    .line 23
    iget-object v8, v1, LG/P0;->j:LO1/f;

    .line 24
    .line 25
    iget-object v9, v1, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 26
    .line 27
    iget-object v10, v1, LG/P0;->h:Lj/C;

    .line 28
    .line 29
    iget-object v11, v1, LG/P0;->n:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v11, LP1/f;

    .line 32
    .line 33
    :try_start_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    .line 35
    .line 36
    move/from16 v16, v0

    .line 37
    .line 38
    move/from16 v22, v2

    .line 39
    .line 40
    move-object v2, v1

    .line 41
    move/from16 v1, v22

    .line 42
    .line 43
    goto/16 :goto_b

    .line 44
    .line 45
    :catchall_0
    move-exception v0

    .line 46
    move-object v2, v1

    .line 47
    goto/16 :goto_e

    .line 48
    .line 49
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 50
    .line 51
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    .line 53
    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 54
    .line 55
    .line 56
    throw v0

    .line 57
    :cond_1
    iget-object v4, v1, LG/P0;->l:Ljava/lang/Object;

    .line 58
    .line 59
    iget-object v7, v1, LG/P0;->k:LQ/h;

    .line 60
    .line 61
    iget-object v8, v1, LG/P0;->j:LO1/f;

    .line 62
    .line 63
    iget-object v9, v1, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 64
    .line 65
    iget-object v10, v1, LG/P0;->h:Lj/C;

    .line 66
    .line 67
    iget-object v11, v1, LG/P0;->n:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v11, LP1/f;

    .line 70
    .line 71
    :try_start_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 72
    .line 73
    .line 74
    move-object/from16 v12, p1

    .line 75
    .line 76
    goto/16 :goto_1

    .line 77
    .line 78
    :cond_2
    iget-object v4, v1, LG/P0;->l:Ljava/lang/Object;

    .line 79
    .line 80
    iget-object v7, v1, LG/P0;->k:LQ/h;

    .line 81
    .line 82
    iget-object v8, v1, LG/P0;->j:LO1/f;

    .line 83
    .line 84
    iget-object v9, v1, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 85
    .line 86
    iget-object v10, v1, LG/P0;->h:Lj/C;

    .line 87
    .line 88
    iget-object v11, v1, LG/P0;->n:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v11, LP1/f;

    .line 91
    .line 92
    :try_start_2
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 93
    .line 94
    .line 95
    goto :goto_0

    .line 96
    :cond_3
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 97
    .line 98
    .line 99
    iget-object v4, v1, LG/P0;->n:Ljava/lang/Object;

    .line 100
    .line 101
    move-object v11, v4

    .line 102
    check-cast v11, LP1/f;

    .line 103
    .line 104
    new-instance v10, Lj/C;

    .line 105
    .line 106
    invoke-direct {v10}, Lj/C;-><init>()V

    .line 107
    .line 108
    .line 109
    new-instance v9, LA/h0;

    .line 110
    .line 111
    const/4 v4, 0x5

    .line 112
    invoke-direct {v9, v4, v10}, LA/h0;-><init>(ILjava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    const v4, 0x7fffffff

    .line 116
    .line 117
    .line 118
    const/4 v7, 0x6

    .line 119
    invoke-static {v4, v5, v7}, LO1/i;->a(III)LO1/b;

    .line 120
    .line 121
    .line 122
    move-result-object v8

    .line 123
    new-instance v4, LD/z;

    .line 124
    .line 125
    invoke-direct {v4, v2, v8}, LD/z;-><init>(ILjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    sget-object v7, LQ/p;->a:LF0/n;

    .line 129
    .line 130
    sget-object v7, LQ/o;->g:LQ/o;

    .line 131
    .line 132
    invoke-static {v7}, LQ/p;->f(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    sget-object v7, LQ/p;->b:Ljava/lang/Object;

    .line 136
    .line 137
    monitor-enter v7

    .line 138
    :try_start_3
    sget-object v12, LQ/p;->g:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v12, Ljava/util/List;

    .line 141
    .line 142
    invoke-static {v12, v4}, Ls1/l;->Z(Ljava/util/List;Ljava/io/Serializable;)Ljava/util/ArrayList;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    sput-object v12, LQ/p;->g:Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_b

    .line 147
    .line 148
    monitor-exit v7

    .line 149
    new-instance v7, LQ/h;

    .line 150
    .line 151
    invoke-direct {v7, v4}, LQ/h;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 152
    .line 153
    .line 154
    :try_start_4
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 155
    .line 156
    .line 157
    move-result-object v4

    .line 158
    invoke-virtual {v4, v9}, LQ/i;->t(Lkotlin/jvm/functions/Function1;)LQ/i;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    iget-object v12, v1, LG/P0;->o:LD1/j;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 163
    .line 164
    :try_start_5
    invoke-virtual {v4}, LQ/i;->j()LQ/i;

    .line 165
    .line 166
    .line 167
    move-result-object v13
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_a

    .line 168
    :try_start_6
    invoke-interface {v12}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v12
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_8

    .line 172
    :try_start_7
    invoke-static {v13}, LQ/i;->p(LQ/i;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_a

    .line 173
    .line 174
    .line 175
    :try_start_8
    invoke-virtual {v4}, LQ/i;->c()V

    .line 176
    .line 177
    .line 178
    iput-object v11, v1, LG/P0;->n:Ljava/lang/Object;

    .line 179
    .line 180
    iput-object v10, v1, LG/P0;->h:Lj/C;

    .line 181
    .line 182
    iput-object v9, v1, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 183
    .line 184
    iput-object v8, v1, LG/P0;->j:LO1/f;

    .line 185
    .line 186
    iput-object v7, v1, LG/P0;->k:LQ/h;

    .line 187
    .line 188
    iput-object v12, v1, LG/P0;->l:Ljava/lang/Object;

    .line 189
    .line 190
    iput v0, v1, LG/P0;->m:I

    .line 191
    .line 192
    invoke-interface {v11, v12, v1}, LP1/f;->a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    if-ne v4, v3, :cond_4

    .line 197
    .line 198
    return-object v3

    .line 199
    :cond_4
    move-object v4, v12

    .line 200
    :goto_0
    iput-object v11, v1, LG/P0;->n:Ljava/lang/Object;

    .line 201
    .line 202
    iput-object v10, v1, LG/P0;->h:Lj/C;

    .line 203
    .line 204
    iput-object v9, v1, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 205
    .line 206
    iput-object v8, v1, LG/P0;->j:LO1/f;

    .line 207
    .line 208
    iput-object v7, v1, LG/P0;->k:LQ/h;

    .line 209
    .line 210
    iput-object v4, v1, LG/P0;->l:Ljava/lang/Object;

    .line 211
    .line 212
    iput v6, v1, LG/P0;->m:I

    .line 213
    .line 214
    invoke-interface {v8, v1}, LO1/p;->k(Lx1/i;)Ljava/lang/Object;

    .line 215
    .line 216
    .line 217
    move-result-object v12

    .line 218
    if-ne v12, v3, :cond_5

    .line 219
    .line 220
    return-object v3

    .line 221
    :cond_5
    :goto_1
    check-cast v12, Ljava/util/Set;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 222
    .line 223
    move v13, v5

    .line 224
    :goto_2
    if-nez v13, :cond_b

    .line 225
    .line 226
    :try_start_9
    iget-object v13, v10, Lj/C;->b:[Ljava/lang/Object;

    .line 227
    .line 228
    iget-object v14, v10, Lj/C;->a:[J

    .line 229
    .line 230
    array-length v15, v14
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 231
    sub-int/2addr v15, v6

    .line 232
    if-ltz v15, :cond_9

    .line 233
    .line 234
    move-object/from16 p1, v7

    .line 235
    .line 236
    :goto_3
    :try_start_a
    aget-wide v6, v14, v5

    .line 237
    .line 238
    not-long v0, v6

    .line 239
    const/16 v17, 0x7

    .line 240
    .line 241
    shl-long v0, v0, v17

    .line 242
    .line 243
    and-long/2addr v0, v6

    .line 244
    const-wide v17, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    and-long v0, v0, v17

    .line 250
    .line 251
    cmp-long v0, v0, v17

    .line 252
    .line 253
    if-eqz v0, :cond_8

    .line 254
    .line 255
    sub-int v0, v5, v15

    .line 256
    .line 257
    not-int v0, v0

    .line 258
    ushr-int/lit8 v0, v0, 0x1f

    .line 259
    .line 260
    const/16 v1, 0x8

    .line 261
    .line 262
    rsub-int/lit8 v0, v0, 0x8

    .line 263
    .line 264
    const/4 v1, 0x0

    .line 265
    :goto_4
    if-ge v1, v0, :cond_7

    .line 266
    .line 267
    const-wide/16 v18, 0xff

    .line 268
    .line 269
    and-long v18, v6, v18

    .line 270
    .line 271
    const-wide/16 v20, 0x80

    .line 272
    .line 273
    cmp-long v18, v18, v20

    .line 274
    .line 275
    if-gez v18, :cond_6

    .line 276
    .line 277
    shl-int/lit8 v18, v5, 0x3

    .line 278
    .line 279
    add-int v18, v18, v1

    .line 280
    .line 281
    aget-object v2, v13, v18

    .line 282
    .line 283
    invoke-interface {v12, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v2

    .line 287
    if-eqz v2, :cond_6

    .line 288
    .line 289
    const/16 v16, 0x1

    .line 290
    .line 291
    goto :goto_8

    .line 292
    :cond_6
    const/16 v2, 0x8

    .line 293
    .line 294
    shr-long/2addr v6, v2

    .line 295
    const/16 v16, 0x1

    .line 296
    .line 297
    add-int/lit8 v1, v1, 0x1

    .line 298
    .line 299
    const/4 v2, 0x3

    .line 300
    goto :goto_4

    .line 301
    :cond_7
    const/16 v2, 0x8

    .line 302
    .line 303
    const/16 v16, 0x1

    .line 304
    .line 305
    if-ne v0, v2, :cond_a

    .line 306
    .line 307
    goto :goto_5

    .line 308
    :cond_8
    const/16 v16, 0x1

    .line 309
    .line 310
    :goto_5
    if-eq v5, v15, :cond_a

    .line 311
    .line 312
    add-int/lit8 v5, v5, 0x1

    .line 313
    .line 314
    const/4 v2, 0x3

    .line 315
    move-object/from16 v1, p0

    .line 316
    .line 317
    move/from16 v0, v16

    .line 318
    .line 319
    goto :goto_3

    .line 320
    :cond_9
    move/from16 v16, v0

    .line 321
    .line 322
    move-object/from16 p1, v7

    .line 323
    .line 324
    :cond_a
    const/4 v13, 0x0

    .line 325
    goto :goto_9

    .line 326
    :catchall_1
    move-exception v0

    .line 327
    move-object/from16 p1, v7

    .line 328
    .line 329
    :goto_6
    move-object/from16 v2, p0

    .line 330
    .line 331
    :goto_7
    move-object/from16 v7, p1

    .line 332
    .line 333
    goto/16 :goto_e

    .line 334
    .line 335
    :cond_b
    move/from16 v16, v0

    .line 336
    .line 337
    move-object/from16 p1, v7

    .line 338
    .line 339
    :goto_8
    move/from16 v13, v16

    .line 340
    .line 341
    :goto_9
    invoke-interface {v8}, LO1/p;->i()Ljava/lang/Object;

    .line 342
    .line 343
    .line 344
    move-result-object v0

    .line 345
    instance-of v1, v0, LO1/h;

    .line 346
    .line 347
    if-nez v1, :cond_c

    .line 348
    .line 349
    goto :goto_a

    .line 350
    :cond_c
    const/4 v0, 0x0

    .line 351
    :goto_a
    move-object v12, v0

    .line 352
    check-cast v12, Ljava/util/Set;

    .line 353
    .line 354
    if-nez v12, :cond_10

    .line 355
    .line 356
    if-eqz v13, :cond_f

    .line 357
    .line 358
    invoke-virtual {v10}, Lj/C;->b()V

    .line 359
    .line 360
    .line 361
    invoke-static {}, LQ/p;->k()LQ/i;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-virtual {v0, v9}, LQ/i;->t(Lkotlin/jvm/functions/Function1;)LQ/i;

    .line 366
    .line 367
    .line 368
    move-result-object v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 369
    move-object/from16 v2, p0

    .line 370
    .line 371
    :try_start_b
    iget-object v0, v2, LG/P0;->o:LD1/j;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 372
    .line 373
    :try_start_c
    invoke-virtual {v1}, LQ/i;->j()LQ/i;

    .line 374
    .line 375
    .line 376
    move-result-object v5
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_6

    .line 377
    :try_start_d
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_4

    .line 381
    :try_start_e
    invoke-static {v5}, LQ/i;->p(LQ/i;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 382
    .line 383
    .line 384
    :try_start_f
    invoke-virtual {v1}, LQ/i;->c()V

    .line 385
    .line 386
    .line 387
    invoke-static {v0, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v1

    .line 391
    if-nez v1, :cond_e

    .line 392
    .line 393
    iput-object v11, v2, LG/P0;->n:Ljava/lang/Object;

    .line 394
    .line 395
    iput-object v10, v2, LG/P0;->h:Lj/C;

    .line 396
    .line 397
    iput-object v9, v2, LG/P0;->i:Lkotlin/jvm/functions/Function1;

    .line 398
    .line 399
    iput-object v8, v2, LG/P0;->j:LO1/f;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    .line 400
    .line 401
    move-object/from16 v7, p1

    .line 402
    .line 403
    :try_start_10
    iput-object v7, v2, LG/P0;->k:LQ/h;

    .line 404
    .line 405
    iput-object v0, v2, LG/P0;->l:Ljava/lang/Object;

    .line 406
    .line 407
    const/4 v1, 0x3

    .line 408
    iput v1, v2, LG/P0;->m:I

    .line 409
    .line 410
    invoke-interface {v11, v0, v2}, LP1/f;->a(Ljava/lang/Object;Lv1/d;)Ljava/lang/Object;

    .line 411
    .line 412
    .line 413
    move-result-object v4
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    .line 414
    if-ne v4, v3, :cond_d

    .line 415
    .line 416
    return-object v3

    .line 417
    :cond_d
    move-object v4, v0

    .line 418
    :goto_b
    move/from16 v0, v16

    .line 419
    .line 420
    const/4 v5, 0x0

    .line 421
    const/4 v6, 0x2

    .line 422
    move-object/from16 v22, v2

    .line 423
    .line 424
    move v2, v1

    .line 425
    move-object/from16 v1, v22

    .line 426
    .line 427
    goto/16 :goto_0

    .line 428
    .line 429
    :catchall_2
    move-exception v0

    .line 430
    goto :goto_e

    .line 431
    :catchall_3
    move-exception v0

    .line 432
    goto :goto_7

    .line 433
    :cond_e
    move-object/from16 v7, p1

    .line 434
    .line 435
    const/4 v1, 0x3

    .line 436
    goto :goto_b

    .line 437
    :catchall_4
    move-exception v0

    .line 438
    move-object/from16 v7, p1

    .line 439
    .line 440
    move-object v3, v0

    .line 441
    :try_start_11
    invoke-static {v5}, LQ/i;->p(LQ/i;)V

    .line 442
    .line 443
    .line 444
    throw v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    .line 445
    :catchall_5
    move-exception v0

    .line 446
    goto :goto_c

    .line 447
    :catchall_6
    move-exception v0

    .line 448
    move-object/from16 v7, p1

    .line 449
    .line 450
    :goto_c
    :try_start_12
    invoke-virtual {v1}, LQ/i;->c()V

    .line 451
    .line 452
    .line 453
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_2

    .line 454
    :catchall_7
    move-exception v0

    .line 455
    goto :goto_6

    .line 456
    :cond_f
    const/4 v1, 0x3

    .line 457
    move-object/from16 v2, p0

    .line 458
    .line 459
    move-object/from16 v7, p1

    .line 460
    .line 461
    goto :goto_b

    .line 462
    :cond_10
    move-object/from16 v1, p0

    .line 463
    .line 464
    move-object/from16 v7, p1

    .line 465
    .line 466
    move/from16 v0, v16

    .line 467
    .line 468
    const/4 v2, 0x3

    .line 469
    const/4 v5, 0x0

    .line 470
    const/4 v6, 0x2

    .line 471
    goto/16 :goto_2

    .line 472
    .line 473
    :catchall_8
    move-exception v0

    .line 474
    move-object v2, v1

    .line 475
    move-object v1, v0

    .line 476
    :try_start_13
    invoke-static {v13}, LQ/i;->p(LQ/i;)V

    .line 477
    .line 478
    .line 479
    throw v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    .line 480
    :catchall_9
    move-exception v0

    .line 481
    goto :goto_d

    .line 482
    :catchall_a
    move-exception v0

    .line 483
    move-object v2, v1

    .line 484
    :goto_d
    :try_start_14
    invoke-virtual {v4}, LQ/i;->c()V

    .line 485
    .line 486
    .line 487
    throw v0
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_2

    .line 488
    :goto_e
    invoke-virtual {v7}, LQ/h;->a()V

    .line 489
    .line 490
    .line 491
    throw v0

    .line 492
    :catchall_b
    move-exception v0

    .line 493
    move-object v2, v1

    .line 494
    monitor-exit v7

    .line 495
    throw v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LP1/f;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LG/P0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LG/P0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LG/P0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    sget-object p1, Lw1/a;->d:Lw1/a;

    .line 17
    .line 18
    return-object p1
.end method
