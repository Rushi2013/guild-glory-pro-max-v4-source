.class public final Lw/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo0/E;


# instance fields
.field public final synthetic a:Lw/Q;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:LF0/y;

.field public final synthetic d:LD/N;

.field public final synthetic e:LL0/b;

.field public final synthetic f:I


# direct methods
.method public constructor <init>(Lw/Q;Lkotlin/jvm/functions/Function1;LF0/y;LD/N;LL0/b;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lw/n;->a:Lw/Q;

    .line 5
    .line 6
    iput-object p2, p0, Lw/n;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    .line 8
    iput-object p3, p0, Lw/n;->c:LF0/y;

    .line 9
    .line 10
    iput-object p4, p0, Lw/n;->d:LD/N;

    .line 11
    .line 12
    iput-object p5, p0, Lw/n;->e:LL0/b;

    .line 13
    .line 14
    iput p6, p0, Lw/n;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final c(Lo0/G;Ljava/util/List;J)Lo0/F;
    .locals 31

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-wide/from16 v14, p3

    .line 4
    .line 5
    iget-object v0, v1, Lw/n;->a:Lw/Q;

    .line 6
    .line 7
    invoke-static {}, LQ/t;->c()LQ/i;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    const/16 v16, 0x0

    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    invoke-virtual {v2}, LQ/i;->f()Lkotlin/jvm/functions/Function1;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-object/from16 v3, v16

    .line 21
    .line 22
    :goto_0
    invoke-static {v2}, LQ/t;->d(LQ/i;)LQ/i;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    :try_start_0
    invoke-virtual {v0}, Lw/Q;->d()Lw/p0;

    .line 27
    .line 28
    .line 29
    move-result-object v12
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-static {v2, v4, v3}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 31
    .line 32
    .line 33
    if-eqz v12, :cond_1

    .line 34
    .line 35
    iget-object v2, v12, Lw/p0;->a:Lz0/D;

    .line 36
    .line 37
    move-object v13, v2

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    move-object/from16 v13, v16

    .line 40
    .line 41
    :goto_1
    iget-object v2, v0, Lw/Q;->a:Lw/Y;

    .line 42
    .line 43
    invoke-interface/range {p1 .. p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 44
    .line 45
    .line 46
    move-result-object v10

    .line 47
    iget v3, v2, Lw/Y;->f:I

    .line 48
    .line 49
    iget-boolean v4, v2, Lw/Y;->e:Z

    .line 50
    .line 51
    iget v5, v2, Lw/Y;->c:I

    .line 52
    .line 53
    if-eqz v13, :cond_7

    .line 54
    .line 55
    iget-object v7, v13, Lz0/D;->b:Lz0/m;

    .line 56
    .line 57
    iget-object v6, v7, Lz0/m;->a:LA0/t;

    .line 58
    .line 59
    invoke-virtual {v6}, LA0/t;->b()Z

    .line 60
    .line 61
    .line 62
    move-result v6

    .line 63
    if-eqz v6, :cond_2

    .line 64
    .line 65
    goto/16 :goto_4

    .line 66
    .line 67
    :cond_2
    iget-object v6, v13, Lz0/D;->a:Lz0/C;

    .line 68
    .line 69
    iget-object v8, v6, Lz0/C;->a:Lz0/f;

    .line 70
    .line 71
    iget-object v9, v2, Lw/Y;->a:Lz0/f;

    .line 72
    .line 73
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v8

    .line 77
    if-eqz v8, :cond_7

    .line 78
    .line 79
    iget-object v8, v6, Lz0/C;->b:Lz0/G;

    .line 80
    .line 81
    iget-object v9, v2, Lw/Y;->b:Lz0/G;

    .line 82
    .line 83
    invoke-virtual {v8, v9}, Lz0/G;->c(Lz0/G;)Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_7

    .line 88
    .line 89
    iget-object v8, v6, Lz0/C;->c:Ljava/util/List;

    .line 90
    .line 91
    iget-object v9, v2, Lw/Y;->i:Ljava/util/List;

    .line 92
    .line 93
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 94
    .line 95
    .line 96
    move-result v8

    .line 97
    if-eqz v8, :cond_7

    .line 98
    .line 99
    iget v8, v6, Lz0/C;->d:I

    .line 100
    .line 101
    if-ne v8, v5, :cond_7

    .line 102
    .line 103
    iget-boolean v8, v6, Lz0/C;->e:Z

    .line 104
    .line 105
    if-ne v8, v4, :cond_7

    .line 106
    .line 107
    iget v8, v6, Lz0/C;->f:I

    .line 108
    .line 109
    invoke-static {v8, v3}, Li0/c;->p(II)Z

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-eqz v8, :cond_7

    .line 114
    .line 115
    iget-object v8, v6, Lz0/C;->g:LL0/b;

    .line 116
    .line 117
    iget-object v9, v2, Lw/Y;->g:LL0/b;

    .line 118
    .line 119
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v8

    .line 123
    if-eqz v8, :cond_7

    .line 124
    .line 125
    iget-object v8, v6, Lz0/C;->h:LL0/k;

    .line 126
    .line 127
    if-ne v8, v10, :cond_7

    .line 128
    .line 129
    iget-object v8, v6, Lz0/C;->i:LE0/e;

    .line 130
    .line 131
    iget-object v9, v2, Lw/Y;->h:LE0/e;

    .line 132
    .line 133
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-nez v8, :cond_3

    .line 138
    .line 139
    goto/16 :goto_4

    .line 140
    .line 141
    :cond_3
    invoke-static/range {p3 .. p4}, LL0/a;->j(J)I

    .line 142
    .line 143
    .line 144
    move-result v8

    .line 145
    move-object/from16 v18, v12

    .line 146
    .line 147
    iget-wide v11, v6, Lz0/C;->j:J

    .line 148
    .line 149
    invoke-static {v11, v12}, LL0/a;->j(J)I

    .line 150
    .line 151
    .line 152
    move-result v9

    .line 153
    if-eq v8, v9, :cond_4

    .line 154
    .line 155
    goto/16 :goto_3

    .line 156
    .line 157
    :cond_4
    const/4 v9, 0x2

    .line 158
    if-nez v4, :cond_5

    .line 159
    .line 160
    invoke-static {v3, v9}, Li0/c;->p(II)Z

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    if-nez v8, :cond_5

    .line 165
    .line 166
    goto :goto_2

    .line 167
    :cond_5
    invoke-static/range {p3 .. p4}, LL0/a;->h(J)I

    .line 168
    .line 169
    .line 170
    move-result v8

    .line 171
    invoke-static {v11, v12}, LL0/a;->h(J)I

    .line 172
    .line 173
    .line 174
    move-result v9

    .line 175
    if-ne v8, v9, :cond_6

    .line 176
    .line 177
    invoke-static/range {p3 .. p4}, LL0/a;->g(J)I

    .line 178
    .line 179
    .line 180
    move-result v8

    .line 181
    invoke-static {v11, v12}, LL0/a;->g(J)I

    .line 182
    .line 183
    .line 184
    move-result v9

    .line 185
    if-ne v8, v9, :cond_6

    .line 186
    .line 187
    :goto_2
    new-instance v12, Lz0/C;

    .line 188
    .line 189
    iget v8, v6, Lz0/C;->f:I

    .line 190
    .line 191
    iget-object v9, v6, Lz0/C;->g:LL0/b;

    .line 192
    .line 193
    iget-object v3, v6, Lz0/C;->a:Lz0/f;

    .line 194
    .line 195
    iget-object v4, v2, Lw/Y;->b:Lz0/G;

    .line 196
    .line 197
    iget-object v5, v6, Lz0/C;->c:Ljava/util/List;

    .line 198
    .line 199
    iget v10, v6, Lz0/C;->d:I

    .line 200
    .line 201
    iget-boolean v11, v6, Lz0/C;->e:Z

    .line 202
    .line 203
    iget-object v2, v6, Lz0/C;->h:LL0/k;

    .line 204
    .line 205
    iget-object v6, v6, Lz0/C;->i:LE0/e;

    .line 206
    .line 207
    move-object/from16 v20, v2

    .line 208
    .line 209
    move-object v2, v12

    .line 210
    move-object/from16 v21, v6

    .line 211
    .line 212
    move v6, v10

    .line 213
    move-object v10, v7

    .line 214
    move v7, v11

    .line 215
    const/4 v11, 0x0

    .line 216
    const/16 v17, 0x2

    .line 217
    .line 218
    move-object v1, v10

    .line 219
    move-object/from16 v10, v20

    .line 220
    .line 221
    move-object/from16 v19, v0

    .line 222
    .line 223
    move/from16 v0, v17

    .line 224
    .line 225
    move-object/from16 v11, v21

    .line 226
    .line 227
    move-object v0, v12

    .line 228
    move-object/from16 v23, v13

    .line 229
    .line 230
    move-object/from16 v22, v18

    .line 231
    .line 232
    move-wide/from16 v12, p3

    .line 233
    .line 234
    invoke-direct/range {v2 .. v13}, Lz0/C;-><init>(Lz0/f;Lz0/G;Ljava/util/List;IZILL0/b;LL0/k;LE0/e;J)V

    .line 235
    .line 236
    .line 237
    iget v2, v1, Lz0/m;->d:F

    .line 238
    .line 239
    invoke-static {v2}, Lw/N;->k(F)I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    iget v3, v1, Lz0/m;->e:F

    .line 244
    .line 245
    invoke-static {v3}, Lw/N;->k(F)I

    .line 246
    .line 247
    .line 248
    move-result v3

    .line 249
    invoke-static {v2, v3}, Li0/c;->c(II)J

    .line 250
    .line 251
    .line 252
    move-result-wide v2

    .line 253
    invoke-static {v14, v15, v2, v3}, LF1/a;->v(JJ)J

    .line 254
    .line 255
    .line 256
    move-result-wide v2

    .line 257
    new-instance v4, Lz0/D;

    .line 258
    .line 259
    invoke-direct {v4, v0, v1, v2, v3}, Lz0/D;-><init>(Lz0/C;Lz0/m;J)V

    .line 260
    .line 261
    .line 262
    goto/16 :goto_c

    .line 263
    .line 264
    :cond_6
    :goto_3
    move-object/from16 v19, v0

    .line 265
    .line 266
    move-object/from16 v23, v13

    .line 267
    .line 268
    move-object/from16 v22, v18

    .line 269
    .line 270
    goto :goto_5

    .line 271
    :cond_7
    :goto_4
    move-object/from16 v19, v0

    .line 272
    .line 273
    move-object/from16 v22, v12

    .line 274
    .line 275
    move-object/from16 v23, v13

    .line 276
    .line 277
    :goto_5
    invoke-virtual {v2, v10}, Lw/Y;->a(LL0/k;)V

    .line 278
    .line 279
    .line 280
    invoke-static/range {p3 .. p4}, LL0/a;->j(J)I

    .line 281
    .line 282
    .line 283
    move-result v0

    .line 284
    const v1, 0x7fffffff

    .line 285
    .line 286
    .line 287
    if-nez v4, :cond_8

    .line 288
    .line 289
    const/4 v6, 0x2

    .line 290
    invoke-static {v3, v6}, Li0/c;->p(II)Z

    .line 291
    .line 292
    .line 293
    move-result v7

    .line 294
    if-eqz v7, :cond_9

    .line 295
    .line 296
    :cond_8
    invoke-static/range {p3 .. p4}, LL0/a;->d(J)Z

    .line 297
    .line 298
    .line 299
    move-result v6

    .line 300
    if-eqz v6, :cond_9

    .line 301
    .line 302
    invoke-static/range {p3 .. p4}, LL0/a;->h(J)I

    .line 303
    .line 304
    .line 305
    move-result v6

    .line 306
    goto :goto_6

    .line 307
    :cond_9
    move v6, v1

    .line 308
    :goto_6
    if-nez v4, :cond_a

    .line 309
    .line 310
    const/4 v4, 0x2

    .line 311
    invoke-static {v3, v4}, Li0/c;->p(II)Z

    .line 312
    .line 313
    .line 314
    move-result v7

    .line 315
    if-eqz v7, :cond_a

    .line 316
    .line 317
    const/16 v28, 0x1

    .line 318
    .line 319
    goto :goto_7

    .line 320
    :cond_a
    move/from16 v28, v5

    .line 321
    .line 322
    :goto_7
    const-string v4, "layoutIntrinsics must be called first"

    .line 323
    .line 324
    if-ne v0, v6, :cond_b

    .line 325
    .line 326
    goto :goto_8

    .line 327
    :cond_b
    iget-object v5, v2, Lw/Y;->j:LA0/t;

    .line 328
    .line 329
    if-eqz v5, :cond_13

    .line 330
    .line 331
    invoke-virtual {v5}, LA0/t;->c()F

    .line 332
    .line 333
    .line 334
    move-result v5

    .line 335
    invoke-static {v5}, Lw/N;->k(F)I

    .line 336
    .line 337
    .line 338
    move-result v5

    .line 339
    invoke-static {v5, v0, v6}, La/a;->u(III)I

    .line 340
    .line 341
    .line 342
    move-result v6

    .line 343
    :goto_8
    new-instance v0, Lz0/m;

    .line 344
    .line 345
    iget-object v5, v2, Lw/Y;->j:LA0/t;

    .line 346
    .line 347
    if-eqz v5, :cond_12

    .line 348
    .line 349
    invoke-static/range {p3 .. p4}, LL0/a;->g(J)I

    .line 350
    .line 351
    .line 352
    move-result v4

    .line 353
    const v7, 0x3fffe

    .line 354
    .line 355
    .line 356
    const/4 v12, 0x0

    .line 357
    invoke-static {v12, v7}, Ljava/lang/Math;->min(II)I

    .line 358
    .line 359
    .line 360
    move-result v8

    .line 361
    if-ne v6, v1, :cond_c

    .line 362
    .line 363
    move v6, v1

    .line 364
    goto :goto_9

    .line 365
    :cond_c
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 366
    .line 367
    .line 368
    move-result v6

    .line 369
    :goto_9
    if-ne v6, v1, :cond_d

    .line 370
    .line 371
    move v7, v8

    .line 372
    goto :goto_a

    .line 373
    :cond_d
    move v7, v6

    .line 374
    :goto_a
    invoke-static {v7}, LF1/a;->i(I)I

    .line 375
    .line 376
    .line 377
    move-result v7

    .line 378
    if-ne v4, v1, :cond_e

    .line 379
    .line 380
    goto :goto_b

    .line 381
    :cond_e
    invoke-static {v7, v4}, Ljava/lang/Math;->min(II)I

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    :goto_b
    invoke-static {v7, v12}, Ljava/lang/Math;->min(II)I

    .line 386
    .line 387
    .line 388
    move-result v4

    .line 389
    invoke-static {v8, v6, v4, v1}, LF1/a;->a(IIII)J

    .line 390
    .line 391
    .line 392
    move-result-wide v26

    .line 393
    const/4 v1, 0x2

    .line 394
    invoke-static {v3, v1}, Li0/c;->p(II)Z

    .line 395
    .line 396
    .line 397
    move-result v29

    .line 398
    move-object/from16 v24, v0

    .line 399
    .line 400
    move-object/from16 v25, v5

    .line 401
    .line 402
    invoke-direct/range {v24 .. v29}, Lz0/m;-><init>(LA0/t;JIZ)V

    .line 403
    .line 404
    .line 405
    iget v1, v0, Lz0/m;->d:F

    .line 406
    .line 407
    invoke-static {v1}, Lw/N;->k(F)I

    .line 408
    .line 409
    .line 410
    move-result v1

    .line 411
    iget v3, v0, Lz0/m;->e:F

    .line 412
    .line 413
    invoke-static {v3}, Lw/N;->k(F)I

    .line 414
    .line 415
    .line 416
    move-result v3

    .line 417
    invoke-static {v1, v3}, Li0/c;->c(II)J

    .line 418
    .line 419
    .line 420
    move-result-wide v3

    .line 421
    invoke-static {v14, v15, v3, v4}, LF1/a;->v(JJ)J

    .line 422
    .line 423
    .line 424
    move-result-wide v8

    .line 425
    new-instance v1, Lz0/D;

    .line 426
    .line 427
    new-instance v13, Lz0/C;

    .line 428
    .line 429
    iget v11, v2, Lw/Y;->f:I

    .line 430
    .line 431
    iget-object v7, v2, Lw/Y;->g:LL0/b;

    .line 432
    .line 433
    iget-object v3, v2, Lw/Y;->a:Lz0/f;

    .line 434
    .line 435
    iget-object v4, v2, Lw/Y;->b:Lz0/G;

    .line 436
    .line 437
    iget-object v5, v2, Lw/Y;->i:Ljava/util/List;

    .line 438
    .line 439
    iget v6, v2, Lw/Y;->c:I

    .line 440
    .line 441
    iget-boolean v12, v2, Lw/Y;->e:Z

    .line 442
    .line 443
    iget-object v2, v2, Lw/Y;->h:LE0/e;

    .line 444
    .line 445
    move-object/from16 v18, v2

    .line 446
    .line 447
    move-object v2, v13

    .line 448
    move-object/from16 v20, v7

    .line 449
    .line 450
    move v7, v12

    .line 451
    move-wide v14, v8

    .line 452
    move v8, v11

    .line 453
    move-object/from16 v9, v20

    .line 454
    .line 455
    move-object/from16 v11, v18

    .line 456
    .line 457
    move-object/from16 v30, v13

    .line 458
    .line 459
    move-wide/from16 v12, p3

    .line 460
    .line 461
    invoke-direct/range {v2 .. v13}, Lz0/C;-><init>(Lz0/f;Lz0/G;Ljava/util/List;IZILL0/b;LL0/k;LE0/e;J)V

    .line 462
    .line 463
    .line 464
    move-object/from16 v2, v30

    .line 465
    .line 466
    invoke-direct {v1, v2, v0, v14, v15}, Lz0/D;-><init>(Lz0/C;Lz0/m;J)V

    .line 467
    .line 468
    .line 469
    move-object v4, v1

    .line 470
    :goto_c
    const/16 v0, 0x20

    .line 471
    .line 472
    iget-wide v1, v4, Lz0/D;->c:J

    .line 473
    .line 474
    shr-long v5, v1, v0

    .line 475
    .line 476
    long-to-int v0, v5

    .line 477
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 478
    .line 479
    .line 480
    move-result-object v0

    .line 481
    const-wide v5, 0xffffffffL

    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    and-long/2addr v1, v5

    .line 487
    long-to-int v1, v1

    .line 488
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 489
    .line 490
    .line 491
    move-result-object v1

    .line 492
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 493
    .line 494
    .line 495
    move-result v0

    .line 496
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 497
    .line 498
    .line 499
    move-result v1

    .line 500
    move-object/from16 v2, v23

    .line 501
    .line 502
    invoke-static {v2, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 503
    .line 504
    .line 505
    move-result v2

    .line 506
    if-nez v2, :cond_10

    .line 507
    .line 508
    new-instance v2, Lw/p0;

    .line 509
    .line 510
    move-object/from16 v3, v22

    .line 511
    .line 512
    if-eqz v3, :cond_f

    .line 513
    .line 514
    iget-object v3, v3, Lw/p0;->c:Lo0/p;

    .line 515
    .line 516
    goto :goto_d

    .line 517
    :cond_f
    move-object/from16 v3, v16

    .line 518
    .line 519
    :goto_d
    invoke-direct {v2, v4, v3}, Lw/p0;-><init>(Lz0/D;Lo0/p;)V

    .line 520
    .line 521
    .line 522
    move-object/from16 v3, v19

    .line 523
    .line 524
    iget-object v5, v3, Lw/Q;->i:LG/j0;

    .line 525
    .line 526
    invoke-virtual {v5, v2}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    const/4 v2, 0x0

    .line 530
    iput-boolean v2, v3, Lw/Q;->p:Z

    .line 531
    .line 532
    move-object/from16 v5, p0

    .line 533
    .line 534
    iget-object v6, v5, Lw/n;->b:Lkotlin/jvm/functions/Function1;

    .line 535
    .line 536
    invoke-interface {v6, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 537
    .line 538
    .line 539
    iget-object v6, v5, Lw/n;->c:LF0/y;

    .line 540
    .line 541
    iget-object v7, v5, Lw/n;->d:LD/N;

    .line 542
    .line 543
    invoke-static {v3, v6, v7}, Lw/N;->q(Lw/Q;LF0/y;LD/N;)V

    .line 544
    .line 545
    .line 546
    goto :goto_e

    .line 547
    :cond_10
    move-object/from16 v5, p0

    .line 548
    .line 549
    move-object/from16 v3, v19

    .line 550
    .line 551
    const/4 v2, 0x0

    .line 552
    :goto_e
    iget v6, v5, Lw/n;->f:I

    .line 553
    .line 554
    const/4 v7, 0x1

    .line 555
    if-ne v6, v7, :cond_11

    .line 556
    .line 557
    iget-object v6, v4, Lz0/D;->b:Lz0/m;

    .line 558
    .line 559
    invoke-virtual {v6, v2}, Lz0/m;->b(I)F

    .line 560
    .line 561
    .line 562
    move-result v2

    .line 563
    invoke-static {v2}, Lw/N;->k(F)I

    .line 564
    .line 565
    .line 566
    move-result v8

    .line 567
    goto :goto_f

    .line 568
    :cond_11
    move v8, v2

    .line 569
    :goto_f
    iget-object v2, v5, Lw/n;->e:LL0/b;

    .line 570
    .line 571
    invoke-interface {v2, v8}, LL0/b;->d0(I)F

    .line 572
    .line 573
    .line 574
    move-result v2

    .line 575
    new-instance v6, LL0/e;

    .line 576
    .line 577
    invoke-direct {v6, v2}, LL0/e;-><init>(F)V

    .line 578
    .line 579
    .line 580
    iget-object v2, v3, Lw/Q;->g:LG/j0;

    .line 581
    .line 582
    invoke-virtual {v2, v6}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 583
    .line 584
    .line 585
    sget-object v2, Lo0/c;->a:Lo0/l;

    .line 586
    .line 587
    iget v3, v4, Lz0/D;->d:F

    .line 588
    .line 589
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 590
    .line 591
    .line 592
    move-result v3

    .line 593
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    new-instance v6, Lr1/g;

    .line 598
    .line 599
    invoke-direct {v6, v2, v3}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 600
    .line 601
    .line 602
    sget-object v2, Lo0/c;->b:Lo0/l;

    .line 603
    .line 604
    iget v3, v4, Lz0/D;->e:F

    .line 605
    .line 606
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 607
    .line 608
    .line 609
    move-result v3

    .line 610
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    new-instance v4, Lr1/g;

    .line 615
    .line 616
    invoke-direct {v4, v2, v3}, Lr1/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 617
    .line 618
    .line 619
    filled-new-array {v6, v4}, [Lr1/g;

    .line 620
    .line 621
    .line 622
    move-result-object v2

    .line 623
    new-instance v3, Ljava/util/LinkedHashMap;

    .line 624
    .line 625
    const/4 v4, 0x2

    .line 626
    invoke-static {v4}, Ls1/w;->L(I)I

    .line 627
    .line 628
    .line 629
    move-result v4

    .line 630
    invoke-direct {v3, v4}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 631
    .line 632
    .line 633
    invoke-static {v3, v2}, Ls1/w;->M(Ljava/util/HashMap;[Lr1/g;)V

    .line 634
    .line 635
    .line 636
    sget-object v2, Lw/e;->g:Lw/e;

    .line 637
    .line 638
    move-object/from16 v4, p1

    .line 639
    .line 640
    invoke-interface {v4, v0, v1, v3, v2}, Lo0/G;->s(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Lo0/F;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    return-object v0

    .line 645
    :cond_12
    move-object/from16 v5, p0

    .line 646
    .line 647
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 648
    .line 649
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 650
    .line 651
    .line 652
    throw v0

    .line 653
    :cond_13
    move-object/from16 v5, p0

    .line 654
    .line 655
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 656
    .line 657
    invoke-direct {v0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 658
    .line 659
    .line 660
    throw v0

    .line 661
    :catchall_0
    move-exception v0

    .line 662
    move-object v5, v1

    .line 663
    move-object v1, v0

    .line 664
    invoke-static {v2, v4, v3}, LQ/t;->f(LQ/i;LQ/i;Lkotlin/jvm/functions/Function1;)V

    .line 665
    .line 666
    .line 667
    throw v1
.end method

.method public final h(Lo0/m;Ljava/util/List;I)I
    .locals 0

    .line 1
    iget-object p2, p0, Lw/n;->a:Lw/Q;

    .line 2
    .line 3
    iget-object p3, p2, Lw/Q;->a:Lw/Y;

    .line 4
    .line 5
    invoke-interface {p1}, Lo0/m;->getLayoutDirection()LL0/k;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p3, p1}, Lw/Y;->a(LL0/k;)V

    .line 10
    .line 11
    .line 12
    iget-object p1, p2, Lw/Q;->a:Lw/Y;

    .line 13
    .line 14
    iget-object p1, p1, Lw/Y;->j:LA0/t;

    .line 15
    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, LA0/t;->c()F

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Lw/N;->k(F)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    .line 29
    const-string p2, "layoutIntrinsics must be called first"

    .line 30
    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    throw p1
.end method
