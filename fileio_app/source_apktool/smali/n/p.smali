.class public final Ln/p;
.super LS/p;
.source "SourceFile"

# interfaces
.implements Lq0/o;
.implements Lq0/b0;


# instance fields
.field public q:J

.field public r:LZ/J;

.field public s:F

.field public t:LZ/O;

.field public u:J

.field public v:LL0/k;

.field public w:LZ/H;

.field public x:LZ/O;


# virtual methods
.method public final e(Lq0/F;)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v12, p1

    .line 4
    .line 5
    iget-object v1, v0, Ln/p;->t:LZ/O;

    .line 6
    .line 7
    sget-object v2, LZ/J;->a:LE0/a;

    .line 8
    .line 9
    if-ne v1, v2, :cond_4

    .line 10
    .line 11
    iget-wide v1, v0, Ln/p;->q:J

    .line 12
    .line 13
    sget-wide v3, LZ/t;->g:J

    .line 14
    .line 15
    invoke-static {v1, v2, v3, v4}, LZ/t;->c(JJ)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-nez v1, :cond_0

    .line 20
    .line 21
    iget-wide v2, v0, Ln/p;->q:J

    .line 22
    .line 23
    const-wide/16 v4, 0x0

    .line 24
    .line 25
    const/16 v6, 0x7e

    .line 26
    .line 27
    move-object/from16 v1, p1

    .line 28
    .line 29
    invoke-static/range {v1 .. v6}, Lb0/d;->K(Lb0/d;JJI)V

    .line 30
    .line 31
    .line 32
    :cond_0
    iget-object v2, v0, Ln/p;->r:LZ/J;

    .line 33
    .line 34
    if-eqz v2, :cond_f

    .line 35
    .line 36
    iget v1, v0, Ln/p;->s:F

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    const/16 v4, 0x76

    .line 40
    .line 41
    const-wide/16 v5, 0x0

    .line 42
    .line 43
    const-wide/16 v7, 0x0

    .line 44
    .line 45
    and-int/lit8 v9, v4, 0x4

    .line 46
    .line 47
    if-eqz v9, :cond_1

    .line 48
    .line 49
    iget-object v5, v12, Lq0/F;->d:Lb0/b;

    .line 50
    .line 51
    invoke-interface {v5}, Lb0/d;->g()J

    .line 52
    .line 53
    .line 54
    move-result-wide v5

    .line 55
    invoke-static {v5, v6, v7, v8}, Lb0/d;->i0(JJ)J

    .line 56
    .line 57
    .line 58
    move-result-wide v5

    .line 59
    :cond_1
    and-int/lit8 v9, v4, 0x8

    .line 60
    .line 61
    if-eqz v9, :cond_2

    .line 62
    .line 63
    const/high16 v1, 0x3f800000    # 1.0f

    .line 64
    .line 65
    :cond_2
    move v9, v1

    .line 66
    and-int/lit8 v1, v4, 0x10

    .line 67
    .line 68
    if-eqz v1, :cond_3

    .line 69
    .line 70
    sget-object v1, Lb0/f;->b:Lb0/f;

    .line 71
    .line 72
    move-object v10, v1

    .line 73
    goto :goto_0

    .line 74
    :cond_3
    move-object v10, v3

    .line 75
    :goto_0
    const/4 v11, 0x3

    .line 76
    const/4 v13, 0x0

    .line 77
    move-object/from16 v1, p1

    .line 78
    .line 79
    move-wide v3, v7

    .line 80
    move v7, v9

    .line 81
    move-object v8, v10

    .line 82
    move-object v9, v13

    .line 83
    move v10, v11

    .line 84
    invoke-virtual/range {v1 .. v10}, Lq0/F;->e(LZ/J;JJFLb0/c;LZ/l;I)V

    .line 85
    .line 86
    .line 87
    goto/16 :goto_5

    .line 88
    .line 89
    :cond_4
    new-instance v1, LD1/t;

    .line 90
    .line 91
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 92
    .line 93
    .line 94
    iget-object v2, v12, Lq0/F;->d:Lb0/b;

    .line 95
    .line 96
    invoke-interface {v2}, Lb0/d;->g()J

    .line 97
    .line 98
    .line 99
    move-result-wide v3

    .line 100
    iget-wide v5, v0, Ln/p;->u:J

    .line 101
    .line 102
    invoke-static {v3, v4, v5, v6}, LY/i;->a(JJ)Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    if-eqz v3, :cond_5

    .line 107
    .line 108
    invoke-virtual/range {p1 .. p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 109
    .line 110
    .line 111
    move-result-object v3

    .line 112
    iget-object v4, v0, Ln/p;->v:LL0/k;

    .line 113
    .line 114
    if-ne v3, v4, :cond_5

    .line 115
    .line 116
    iget-object v3, v0, Ln/p;->x:LZ/O;

    .line 117
    .line 118
    iget-object v4, v0, Ln/p;->t:LZ/O;

    .line 119
    .line 120
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    if-eqz v3, :cond_5

    .line 125
    .line 126
    iget-object v3, v0, Ln/p;->w:LZ/H;

    .line 127
    .line 128
    invoke-static {v3}, LD1/i;->b(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    iput-object v3, v1, LD1/t;->d:Ljava/lang/Object;

    .line 132
    .line 133
    goto :goto_1

    .line 134
    :cond_5
    new-instance v3, Ln/o;

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    invoke-direct {v3, v1, v0, v12, v4}, Ln/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 138
    .line 139
    .line 140
    invoke-static {v0, v3}, Lq0/f;->q(LS/p;Lkotlin/jvm/functions/Function0;)V

    .line 141
    .line 142
    .line 143
    :goto_1
    iget-object v3, v1, LD1/t;->d:Ljava/lang/Object;

    .line 144
    .line 145
    check-cast v3, LZ/H;

    .line 146
    .line 147
    iput-object v3, v0, Ln/p;->w:LZ/H;

    .line 148
    .line 149
    invoke-interface {v2}, Lb0/d;->g()J

    .line 150
    .line 151
    .line 152
    move-result-wide v3

    .line 153
    iput-wide v3, v0, Ln/p;->u:J

    .line 154
    .line 155
    invoke-virtual/range {p1 .. p1}, Lq0/F;->getLayoutDirection()LL0/k;

    .line 156
    .line 157
    .line 158
    move-result-object v3

    .line 159
    iput-object v3, v0, Ln/p;->v:LL0/k;

    .line 160
    .line 161
    iget-object v3, v0, Ln/p;->t:LZ/O;

    .line 162
    .line 163
    iput-object v3, v0, Ln/p;->x:LZ/O;

    .line 164
    .line 165
    iget-object v1, v1, LD1/t;->d:Ljava/lang/Object;

    .line 166
    .line 167
    invoke-static {v1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    move-object v13, v1

    .line 171
    check-cast v13, LZ/H;

    .line 172
    .line 173
    iget-wide v3, v0, Ln/p;->q:J

    .line 174
    .line 175
    sget-wide v5, LZ/t;->g:J

    .line 176
    .line 177
    invoke-static {v3, v4, v5, v6}, LZ/t;->c(JJ)Z

    .line 178
    .line 179
    .line 180
    move-result v1

    .line 181
    sget-object v14, Lb0/f;->b:Lb0/f;

    .line 182
    .line 183
    if-nez v1, :cond_a

    .line 184
    .line 185
    iget-wide v3, v0, Ln/p;->q:J

    .line 186
    .line 187
    instance-of v1, v13, LZ/F;

    .line 188
    .line 189
    const/4 v10, 0x0

    .line 190
    const/high16 v8, 0x3f800000    # 1.0f

    .line 191
    .line 192
    const/4 v11, 0x3

    .line 193
    if-eqz v1, :cond_6

    .line 194
    .line 195
    move-object v1, v13

    .line 196
    check-cast v1, LZ/F;

    .line 197
    .line 198
    iget-object v1, v1, LZ/F;->a:LY/e;

    .line 199
    .line 200
    iget v2, v1, LY/e;->b:F

    .line 201
    .line 202
    iget v5, v1, LY/e;->a:F

    .line 203
    .line 204
    invoke-static {v5, v2}, LY/d;->z(FF)J

    .line 205
    .line 206
    .line 207
    move-result-wide v5

    .line 208
    invoke-virtual {v1}, LY/e;->c()F

    .line 209
    .line 210
    .line 211
    move-result v2

    .line 212
    invoke-virtual {v1}, LY/e;->b()F

    .line 213
    .line 214
    .line 215
    move-result v1

    .line 216
    invoke-static {v2, v1}, LY/d;->E(FF)J

    .line 217
    .line 218
    .line 219
    move-result-wide v15

    .line 220
    move-object/from16 v1, p1

    .line 221
    .line 222
    move-wide v2, v3

    .line 223
    move-wide v4, v5

    .line 224
    move-wide v6, v15

    .line 225
    move-object v9, v14

    .line 226
    invoke-virtual/range {v1 .. v11}, Lq0/F;->X(JJJFLb0/c;LZ/l;I)V

    .line 227
    .line 228
    .line 229
    goto/16 :goto_3

    .line 230
    .line 231
    :cond_6
    instance-of v1, v13, LZ/G;

    .line 232
    .line 233
    if-eqz v1, :cond_8

    .line 234
    .line 235
    move-object v1, v13

    .line 236
    check-cast v1, LZ/G;

    .line 237
    .line 238
    iget-object v5, v1, LZ/G;->b:LZ/i;

    .line 239
    .line 240
    if-eqz v5, :cond_7

    .line 241
    .line 242
    move-object/from16 v1, p1

    .line 243
    .line 244
    move-object v2, v5

    .line 245
    :goto_2
    move v5, v8

    .line 246
    move-object v6, v14

    .line 247
    move-object v7, v10

    .line 248
    move v8, v11

    .line 249
    invoke-virtual/range {v1 .. v8}, Lq0/F;->d(LZ/i;JFLb0/c;LZ/l;I)V

    .line 250
    .line 251
    .line 252
    goto :goto_3

    .line 253
    :cond_7
    iget-object v1, v1, LZ/G;->a:LY/g;

    .line 254
    .line 255
    iget-wide v5, v1, LY/g;->h:J

    .line 256
    .line 257
    invoke-static {v5, v6}, LY/a;->b(J)F

    .line 258
    .line 259
    .line 260
    move-result v5

    .line 261
    iget v6, v1, LY/g;->b:F

    .line 262
    .line 263
    iget v7, v1, LY/g;->a:F

    .line 264
    .line 265
    invoke-static {v7, v6}, LY/d;->z(FF)J

    .line 266
    .line 267
    .line 268
    move-result-wide v6

    .line 269
    invoke-virtual {v1}, LY/g;->b()F

    .line 270
    .line 271
    .line 272
    move-result v9

    .line 273
    invoke-virtual {v1}, LY/g;->a()F

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    invoke-static {v9, v1}, LY/d;->E(FF)J

    .line 278
    .line 279
    .line 280
    move-result-wide v15

    .line 281
    invoke-static {v5, v5}, La/a;->a(FF)J

    .line 282
    .line 283
    .line 284
    move-result-wide v17

    .line 285
    iget-object v1, v2, Lb0/b;->d:Lb0/a;

    .line 286
    .line 287
    iget-object v1, v1, Lb0/a;->c:LZ/p;

    .line 288
    .line 289
    invoke-static {v6, v7}, LY/c;->d(J)F

    .line 290
    .line 291
    .line 292
    move-result v20

    .line 293
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 294
    .line 295
    .line 296
    move-result v21

    .line 297
    invoke-static {v6, v7}, LY/c;->d(J)F

    .line 298
    .line 299
    .line 300
    move-result v5

    .line 301
    invoke-static/range {v15 .. v16}, LY/i;->d(J)F

    .line 302
    .line 303
    .line 304
    move-result v9

    .line 305
    add-float v22, v9, v5

    .line 306
    .line 307
    invoke-static {v6, v7}, LY/c;->e(J)F

    .line 308
    .line 309
    .line 310
    move-result v5

    .line 311
    invoke-static/range {v15 .. v16}, LY/i;->b(J)F

    .line 312
    .line 313
    .line 314
    move-result v6

    .line 315
    add-float v23, v6, v5

    .line 316
    .line 317
    invoke-static/range {v17 .. v18}, LY/a;->b(J)F

    .line 318
    .line 319
    .line 320
    move-result v24

    .line 321
    invoke-static/range {v17 .. v18}, LY/a;->c(J)F

    .line 322
    .line 323
    .line 324
    move-result v25

    .line 325
    move-object v5, v14

    .line 326
    move v6, v8

    .line 327
    move-object v7, v10

    .line 328
    move v8, v11

    .line 329
    invoke-static/range {v2 .. v8}, Lb0/b;->a(Lb0/b;JLb0/c;FLZ/l;I)LZ/g;

    .line 330
    .line 331
    .line 332
    move-result-object v26

    .line 333
    move-object/from16 v19, v1

    .line 334
    .line 335
    invoke-interface/range {v19 .. v26}, LZ/p;->a(FFFFFFLZ/g;)V

    .line 336
    .line 337
    .line 338
    goto :goto_3

    .line 339
    :cond_8
    instance-of v1, v13, LZ/E;

    .line 340
    .line 341
    if-eqz v1, :cond_9

    .line 342
    .line 343
    move-object v1, v13

    .line 344
    check-cast v1, LZ/E;

    .line 345
    .line 346
    iget-object v2, v1, LZ/E;->a:LZ/i;

    .line 347
    .line 348
    move-object/from16 v1, p1

    .line 349
    .line 350
    goto :goto_2

    .line 351
    :cond_9
    new-instance v1, LM1/o;

    .line 352
    .line 353
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 354
    .line 355
    .line 356
    throw v1

    .line 357
    :cond_a
    :goto_3
    iget-object v4, v0, Ln/p;->r:LZ/J;

    .line 358
    .line 359
    if-eqz v4, :cond_f

    .line 360
    .line 361
    iget v7, v0, Ln/p;->s:F

    .line 362
    .line 363
    instance-of v1, v13, LZ/F;

    .line 364
    .line 365
    const/4 v9, 0x0

    .line 366
    const/4 v10, 0x3

    .line 367
    if-eqz v1, :cond_b

    .line 368
    .line 369
    check-cast v13, LZ/F;

    .line 370
    .line 371
    iget-object v1, v13, LZ/F;->a:LY/e;

    .line 372
    .line 373
    iget v2, v1, LY/e;->b:F

    .line 374
    .line 375
    iget v3, v1, LY/e;->a:F

    .line 376
    .line 377
    invoke-static {v3, v2}, LY/d;->z(FF)J

    .line 378
    .line 379
    .line 380
    move-result-wide v5

    .line 381
    invoke-virtual {v1}, LY/e;->c()F

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    invoke-virtual {v1}, LY/e;->b()F

    .line 386
    .line 387
    .line 388
    move-result v1

    .line 389
    invoke-static {v2, v1}, LY/d;->E(FF)J

    .line 390
    .line 391
    .line 392
    move-result-wide v15

    .line 393
    move-object/from16 v1, p1

    .line 394
    .line 395
    move-object v2, v4

    .line 396
    move-wide v3, v5

    .line 397
    move-wide v5, v15

    .line 398
    move-object v8, v14

    .line 399
    invoke-virtual/range {v1 .. v10}, Lq0/F;->e(LZ/J;JJFLb0/c;LZ/l;I)V

    .line 400
    .line 401
    .line 402
    goto/16 :goto_5

    .line 403
    .line 404
    :cond_b
    instance-of v1, v13, LZ/G;

    .line 405
    .line 406
    if-eqz v1, :cond_d

    .line 407
    .line 408
    check-cast v13, LZ/G;

    .line 409
    .line 410
    iget-object v2, v13, LZ/G;->b:LZ/i;

    .line 411
    .line 412
    if-eqz v2, :cond_c

    .line 413
    .line 414
    :goto_4
    move-object/from16 v1, p1

    .line 415
    .line 416
    move-object v3, v4

    .line 417
    move v4, v7

    .line 418
    move-object v5, v14

    .line 419
    move-object v6, v9

    .line 420
    move v7, v10

    .line 421
    invoke-virtual/range {v1 .. v7}, Lq0/F;->j(LZ/I;LZ/J;FLb0/c;LZ/l;I)V

    .line 422
    .line 423
    .line 424
    goto :goto_5

    .line 425
    :cond_c
    iget-object v1, v13, LZ/G;->a:LY/g;

    .line 426
    .line 427
    iget-wide v2, v1, LY/g;->h:J

    .line 428
    .line 429
    invoke-static {v2, v3}, LY/a;->b(J)F

    .line 430
    .line 431
    .line 432
    move-result v2

    .line 433
    iget v3, v1, LY/g;->b:F

    .line 434
    .line 435
    iget v5, v1, LY/g;->a:F

    .line 436
    .line 437
    invoke-static {v5, v3}, LY/d;->z(FF)J

    .line 438
    .line 439
    .line 440
    move-result-wide v5

    .line 441
    invoke-virtual {v1}, LY/g;->b()F

    .line 442
    .line 443
    .line 444
    move-result v3

    .line 445
    invoke-virtual {v1}, LY/g;->a()F

    .line 446
    .line 447
    .line 448
    move-result v1

    .line 449
    invoke-static {v3, v1}, LY/d;->E(FF)J

    .line 450
    .line 451
    .line 452
    move-result-wide v15

    .line 453
    invoke-static {v2, v2}, La/a;->a(FF)J

    .line 454
    .line 455
    .line 456
    move-result-wide v1

    .line 457
    iget-object v3, v12, Lq0/F;->d:Lb0/b;

    .line 458
    .line 459
    iget-object v8, v3, Lb0/b;->d:Lb0/a;

    .line 460
    .line 461
    iget-object v11, v8, Lb0/a;->c:LZ/p;

    .line 462
    .line 463
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 464
    .line 465
    .line 466
    move-result v18

    .line 467
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 468
    .line 469
    .line 470
    move-result v19

    .line 471
    invoke-static {v5, v6}, LY/c;->d(J)F

    .line 472
    .line 473
    .line 474
    move-result v8

    .line 475
    invoke-static/range {v15 .. v16}, LY/i;->d(J)F

    .line 476
    .line 477
    .line 478
    move-result v13

    .line 479
    add-float v20, v13, v8

    .line 480
    .line 481
    invoke-static {v5, v6}, LY/c;->e(J)F

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    invoke-static/range {v15 .. v16}, LY/i;->b(J)F

    .line 486
    .line 487
    .line 488
    move-result v6

    .line 489
    add-float v21, v6, v5

    .line 490
    .line 491
    invoke-static {v1, v2}, LY/a;->b(J)F

    .line 492
    .line 493
    .line 494
    move-result v22

    .line 495
    invoke-static {v1, v2}, LY/a;->c(J)F

    .line 496
    .line 497
    .line 498
    move-result v23

    .line 499
    const/4 v1, 0x1

    .line 500
    move-object v5, v14

    .line 501
    move v6, v7

    .line 502
    move-object v7, v9

    .line 503
    move v8, v10

    .line 504
    move v9, v1

    .line 505
    invoke-virtual/range {v3 .. v9}, Lb0/b;->c(LZ/J;Lb0/c;FLZ/l;II)LZ/g;

    .line 506
    .line 507
    .line 508
    move-result-object v24

    .line 509
    move-object/from16 v17, v11

    .line 510
    .line 511
    invoke-interface/range {v17 .. v24}, LZ/p;->a(FFFFFFLZ/g;)V

    .line 512
    .line 513
    .line 514
    goto :goto_5

    .line 515
    :cond_d
    instance-of v1, v13, LZ/E;

    .line 516
    .line 517
    if-eqz v1, :cond_e

    .line 518
    .line 519
    check-cast v13, LZ/E;

    .line 520
    .line 521
    iget-object v2, v13, LZ/E;->a:LZ/i;

    .line 522
    .line 523
    goto :goto_4

    .line 524
    :cond_e
    new-instance v1, LM1/o;

    .line 525
    .line 526
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 527
    .line 528
    .line 529
    throw v1

    .line 530
    :cond_f
    :goto_5
    invoke-virtual/range {p1 .. p1}, Lq0/F;->a()V

    .line 531
    .line 532
    .line 533
    return-void
.end method

.method public final g0()V
    .locals 2

    .line 1
    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
    iput-wide v0, p0, Ln/p;->u:J

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Ln/p;->v:LL0/k;

    .line 10
    .line 11
    iput-object v0, p0, Ln/p;->w:LZ/H;

    .line 12
    .line 13
    iput-object v0, p0, Ln/p;->x:LZ/O;

    .line 14
    .line 15
    invoke-static {p0}, Lq0/f;->m(Lq0/o;)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
