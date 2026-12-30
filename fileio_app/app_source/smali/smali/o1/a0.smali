.class public final Lo1/a0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:J


# direct methods
.method public constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lo1/a0;->d:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 37

    .line 1
    const v3, 0x4112b852    # 9.17f

    .line 2
    .line 3
    .line 4
    const/high16 v4, 0x41980000    # 19.0f

    .line 5
    .line 6
    const/4 v5, 0x1

    .line 7
    const v7, -0x404b851f    # -1.41f

    .line 8
    .line 9
    .line 10
    const/high16 v8, 0x41400000    # 12.0f

    .line 11
    .line 12
    const v9, 0x414970a4    # 12.59f

    .line 13
    .line 14
    .line 15
    const/high16 v10, 0x40c00000    # 6.0f

    .line 16
    .line 17
    const v11, 0x3fb47ae1    # 1.41f

    .line 18
    .line 19
    .line 20
    move-object/from16 v15, p1

    .line 21
    .line 22
    check-cast v15, LG/p;

    .line 23
    .line 24
    move-object/from16 v12, p2

    .line 25
    .line 26
    check-cast v12, Ljava/lang/Number;

    .line 27
    .line 28
    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    .line 29
    .line 30
    .line 31
    move-result v12

    .line 32
    and-int/lit8 v12, v12, 0x3

    .line 33
    .line 34
    const/4 v13, 0x2

    .line 35
    if-ne v12, v13, :cond_1

    .line 36
    .line 37
    invoke-virtual {v15}, LG/p;->B()Z

    .line 38
    .line 39
    .line 40
    move-result v12

    .line 41
    if-nez v12, :cond_0

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-virtual {v15}, LG/p;->P()V

    .line 45
    .line 46
    .line 47
    move-object/from16 v1, p0

    .line 48
    .line 49
    goto/16 :goto_3

    .line 50
    .line 51
    :cond_1
    :goto_0
    sget-object v12, LS/n;->a:LS/n;

    .line 52
    .line 53
    const/16 v13, 0xe

    .line 54
    .line 55
    int-to-float v13, v13

    .line 56
    sget-object v14, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 57
    .line 58
    const/4 v0, 0x0

    .line 59
    invoke-static {v14, v0, v13, v5}, Landroidx/compose/foundation/layout/b;->k(LS/q;FFI)LS/q;

    .line 60
    .line 61
    .line 62
    move-result-object v13

    .line 63
    sget-object v14, Lr/j;->d:Lr/e;

    .line 64
    .line 65
    sget-object v6, LS/b;->n:LS/h;

    .line 66
    .line 67
    const/16 v1, 0x36

    .line 68
    .line 69
    invoke-static {v14, v6, v15, v1}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    iget v6, v15, LG/p;->P:I

    .line 74
    .line 75
    invoke-virtual {v15}, LG/p;->m()LG/n0;

    .line 76
    .line 77
    .line 78
    move-result-object v14

    .line 79
    invoke-static {v15, v13}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 80
    .line 81
    .line 82
    move-result-object v13

    .line 83
    sget-object v19, Lq0/j;->c:Lq0/i;

    .line 84
    .line 85
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 86
    .line 87
    .line 88
    sget-object v0, Lq0/i;->b:Lq0/n;

    .line 89
    .line 90
    invoke-virtual {v15}, LG/p;->Y()V

    .line 91
    .line 92
    .line 93
    iget-boolean v2, v15, LG/p;->O:Z

    .line 94
    .line 95
    if-eqz v2, :cond_2

    .line 96
    .line 97
    invoke-virtual {v15, v0}, LG/p;->l(Lq0/n;)V

    .line 98
    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_2
    invoke-virtual {v15}, LG/p;->h0()V

    .line 102
    .line 103
    .line 104
    :goto_1
    sget-object v0, Lq0/i;->e:Lq0/h;

    .line 105
    .line 106
    invoke-static {v15, v1, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 107
    .line 108
    .line 109
    sget-object v0, Lq0/i;->d:Lq0/h;

    .line 110
    .line 111
    invoke-static {v15, v14, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 112
    .line 113
    .line 114
    sget-object v0, Lq0/i;->f:Lq0/h;

    .line 115
    .line 116
    iget-boolean v1, v15, LG/p;->O:Z

    .line 117
    .line 118
    if-nez v1, :cond_3

    .line 119
    .line 120
    invoke-virtual {v15}, LG/p;->K()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v1

    .line 124
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 125
    .line 126
    .line 127
    move-result-object v2

    .line 128
    invoke-static {v1, v2}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    if-nez v1, :cond_4

    .line 133
    .line 134
    :cond_3
    invoke-static {v6, v15, v6, v0}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 135
    .line 136
    .line 137
    :cond_4
    sget-object v0, Lq0/i;->c:Lq0/h;

    .line 138
    .line 139
    invoke-static {v15, v13, v0}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 140
    .line 141
    .line 142
    sget-object v0, Li0/c;->c:Lf0/e;

    .line 143
    .line 144
    if-eqz v0, :cond_5

    .line 145
    .line 146
    goto/16 :goto_2

    .line 147
    .line 148
    :cond_5
    new-instance v0, Lf0/d;

    .line 149
    .line 150
    const-string v1, "Rounded.DeleteForever"

    .line 151
    .line 152
    invoke-direct {v0, v1}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    sget v1, Lf0/y;->a:I

    .line 156
    .line 157
    new-instance v1, LZ/Q;

    .line 158
    .line 159
    sget-wide v13, LZ/t;->b:J

    .line 160
    .line 161
    invoke-direct {v1, v13, v14}, LZ/Q;-><init>(J)V

    .line 162
    .line 163
    .line 164
    new-instance v2, LG/R0;

    .line 165
    .line 166
    invoke-direct {v2, v5}, LG/R0;-><init>(I)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v2, v10, v4}, LG/R0;->h(FF)V

    .line 170
    .line 171
    .line 172
    const/high16 v25, 0x40000000    # 2.0f

    .line 173
    .line 174
    const/high16 v26, 0x40000000    # 2.0f

    .line 175
    .line 176
    const/16 v21, 0x0

    .line 177
    .line 178
    const v22, 0x3f8ccccd    # 1.1f

    .line 179
    .line 180
    .line 181
    const v23, 0x3f666666    # 0.9f

    .line 182
    .line 183
    .line 184
    const/high16 v24, 0x40000000    # 2.0f

    .line 185
    .line 186
    move-object/from16 v20, v2

    .line 187
    .line 188
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 189
    .line 190
    .line 191
    const/high16 v6, 0x41000000    # 8.0f

    .line 192
    .line 193
    invoke-virtual {v2, v6}, LG/R0;->e(F)V

    .line 194
    .line 195
    .line 196
    const/high16 v26, -0x40000000    # -2.0f

    .line 197
    .line 198
    const v21, 0x3f8ccccd    # 1.1f

    .line 199
    .line 200
    .line 201
    const/16 v22, 0x0

    .line 202
    .line 203
    const/high16 v23, 0x40000000    # 2.0f

    .line 204
    .line 205
    const v24, -0x4099999a    # -0.9f

    .line 206
    .line 207
    .line 208
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 209
    .line 210
    .line 211
    const/high16 v6, 0x40e00000    # 7.0f

    .line 212
    .line 213
    invoke-virtual {v2, v6}, LG/R0;->j(F)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {v2, v10}, LG/R0;->d(F)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v2, v4}, LG/R0;->j(F)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v2}, LG/R0;->a()V

    .line 223
    .line 224
    .line 225
    invoke-virtual {v2, v3, v9}, LG/R0;->h(FF)V

    .line 226
    .line 227
    .line 228
    const/16 v25, 0x0

    .line 229
    .line 230
    const v26, -0x404b851f    # -1.41f

    .line 231
    .line 232
    .line 233
    const v21, -0x413851ec    # -0.39f

    .line 234
    .line 235
    .line 236
    const v22, -0x413851ec    # -0.39f

    .line 237
    .line 238
    .line 239
    const v23, -0x413851ec    # -0.39f

    .line 240
    .line 241
    .line 242
    const v24, -0x407d70a4    # -1.02f

    .line 243
    .line 244
    .line 245
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 246
    .line 247
    .line 248
    const v25, 0x3fb47ae1    # 1.41f

    .line 249
    .line 250
    .line 251
    const/16 v26, 0x0

    .line 252
    .line 253
    const v21, 0x3ec7ae14    # 0.39f

    .line 254
    .line 255
    .line 256
    const v23, 0x3f828f5c    # 1.02f

    .line 257
    .line 258
    .line 259
    const v24, -0x413851ec    # -0.39f

    .line 260
    .line 261
    .line 262
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v2, v8, v9}, LG/R0;->f(FF)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v2, v11, v7}, LG/R0;->g(FF)V

    .line 269
    .line 270
    .line 271
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 272
    .line 273
    .line 274
    const v4, 0x3f828f5c    # 1.02f

    .line 275
    .line 276
    .line 277
    const/4 v6, 0x0

    .line 278
    const v13, 0x3ec7ae14    # 0.39f

    .line 279
    .line 280
    .line 281
    invoke-virtual {v2, v13, v4, v6, v11}, LG/R0;->i(FFFF)V

    .line 282
    .line 283
    .line 284
    const v4, 0x41568f5c    # 13.41f

    .line 285
    .line 286
    .line 287
    const/high16 v6, 0x41600000    # 14.0f

    .line 288
    .line 289
    invoke-virtual {v2, v4, v6}, LG/R0;->f(FF)V

    .line 290
    .line 291
    .line 292
    invoke-virtual {v2, v11, v11}, LG/R0;->g(FF)V

    .line 293
    .line 294
    .line 295
    const/16 v25, 0x0

    .line 296
    .line 297
    const v26, 0x3fb47ae1    # 1.41f

    .line 298
    .line 299
    .line 300
    const v22, 0x3ec7ae14    # 0.39f

    .line 301
    .line 302
    .line 303
    const v23, 0x3ec7ae14    # 0.39f

    .line 304
    .line 305
    .line 306
    const v24, 0x3f828f5c    # 1.02f

    .line 307
    .line 308
    .line 309
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 310
    .line 311
    .line 312
    const v4, -0x407d70a4    # -1.02f

    .line 313
    .line 314
    .line 315
    const/4 v6, 0x0

    .line 316
    const v13, 0x3ec7ae14    # 0.39f

    .line 317
    .line 318
    .line 319
    invoke-virtual {v2, v4, v13, v7, v6}, LG/R0;->i(FFFF)V

    .line 320
    .line 321
    .line 322
    const v4, 0x41768f5c    # 15.41f

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2, v8, v4}, LG/R0;->f(FF)V

    .line 326
    .line 327
    .line 328
    invoke-virtual {v2, v7, v11}, LG/R0;->g(FF)V

    .line 329
    .line 330
    .line 331
    const v25, -0x404b851f    # -1.41f

    .line 332
    .line 333
    .line 334
    const/16 v26, 0x0

    .line 335
    .line 336
    const v21, -0x413851ec    # -0.39f

    .line 337
    .line 338
    .line 339
    const v23, -0x407d70a4    # -1.02f

    .line 340
    .line 341
    .line 342
    const v24, 0x3ec7ae14    # 0.39f

    .line 343
    .line 344
    .line 345
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 346
    .line 347
    .line 348
    const/16 v25, 0x0

    .line 349
    .line 350
    const v26, -0x404b851f    # -1.41f

    .line 351
    .line 352
    .line 353
    const v22, -0x413851ec    # -0.39f

    .line 354
    .line 355
    .line 356
    const v23, -0x413851ec    # -0.39f

    .line 357
    .line 358
    .line 359
    const v24, -0x407d70a4    # -1.02f

    .line 360
    .line 361
    .line 362
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 363
    .line 364
    .line 365
    const v4, 0x412970a4    # 10.59f

    .line 366
    .line 367
    .line 368
    const/high16 v6, 0x41600000    # 14.0f

    .line 369
    .line 370
    invoke-virtual {v2, v4, v6}, LG/R0;->f(FF)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {v2, v3, v9}, LG/R0;->f(FF)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {v2}, LG/R0;->a()V

    .line 377
    .line 378
    .line 379
    const/high16 v3, 0x40800000    # 4.0f

    .line 380
    .line 381
    const/high16 v4, 0x41900000    # 18.0f

    .line 382
    .line 383
    invoke-virtual {v2, v4, v3}, LG/R0;->h(FF)V

    .line 384
    .line 385
    .line 386
    const/high16 v3, -0x3fe00000    # -2.5f

    .line 387
    .line 388
    invoke-virtual {v2, v3}, LG/R0;->e(F)V

    .line 389
    .line 390
    .line 391
    const v3, -0x40ca3d71    # -0.71f

    .line 392
    .line 393
    .line 394
    invoke-virtual {v2, v3, v3}, LG/R0;->g(FF)V

    .line 395
    .line 396
    .line 397
    const v25, 0x416170a4    # 14.09f

    .line 398
    .line 399
    .line 400
    const/high16 v26, 0x40400000    # 3.0f

    .line 401
    .line 402
    const v21, 0x4169c28f    # 14.61f

    .line 403
    .line 404
    .line 405
    const v22, 0x40470a3d    # 3.11f

    .line 406
    .line 407
    .line 408
    const v23, 0x4165999a    # 14.35f

    .line 409
    .line 410
    .line 411
    const/high16 v24, 0x40400000    # 3.0f

    .line 412
    .line 413
    invoke-virtual/range {v20 .. v26}, LG/R0;->b(FFFFFF)V

    .line 414
    .line 415
    .line 416
    const v3, 0x411e8f5c    # 9.91f

    .line 417
    .line 418
    .line 419
    invoke-virtual {v2, v3}, LG/R0;->d(F)V

    .line 420
    .line 421
    .line 422
    const v25, -0x40cccccd    # -0.7f

    .line 423
    .line 424
    .line 425
    const v26, 0x3e947ae1    # 0.29f

    .line 426
    .line 427
    .line 428
    const v21, -0x417ae148    # -0.26f

    .line 429
    .line 430
    .line 431
    const/16 v22, 0x0

    .line 432
    .line 433
    const v23, -0x40fae148    # -0.52f

    .line 434
    .line 435
    .line 436
    const v24, 0x3de147ae    # 0.11f

    .line 437
    .line 438
    .line 439
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 440
    .line 441
    .line 442
    const/high16 v3, 0x41080000    # 8.5f

    .line 443
    .line 444
    const/high16 v4, 0x40800000    # 4.0f

    .line 445
    .line 446
    invoke-virtual {v2, v3, v4}, LG/R0;->f(FF)V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v2, v10}, LG/R0;->d(F)V

    .line 450
    .line 451
    .line 452
    const/high16 v25, 0x40a00000    # 5.0f

    .line 453
    .line 454
    const/high16 v26, 0x40a00000    # 5.0f

    .line 455
    .line 456
    const v21, 0x40ae6666    # 5.45f

    .line 457
    .line 458
    .line 459
    const/high16 v22, 0x40800000    # 4.0f

    .line 460
    .line 461
    const/high16 v23, 0x40a00000    # 5.0f

    .line 462
    .line 463
    const v24, 0x408e6666    # 4.45f

    .line 464
    .line 465
    .line 466
    invoke-virtual/range {v20 .. v26}, LG/R0;->b(FFFFFF)V

    .line 467
    .line 468
    .line 469
    const v3, 0x3ee66666    # 0.45f

    .line 470
    .line 471
    .line 472
    const/high16 v4, 0x3f800000    # 1.0f

    .line 473
    .line 474
    invoke-virtual {v2, v3, v4, v4, v4}, LG/R0;->i(FFFF)V

    .line 475
    .line 476
    .line 477
    invoke-virtual {v2, v8}, LG/R0;->e(F)V

    .line 478
    .line 479
    .line 480
    const/high16 v25, 0x3f800000    # 1.0f

    .line 481
    .line 482
    const/high16 v26, -0x40800000    # -1.0f

    .line 483
    .line 484
    const v21, 0x3f0ccccd    # 0.55f

    .line 485
    .line 486
    .line 487
    const/16 v22, 0x0

    .line 488
    .line 489
    const/high16 v23, 0x3f800000    # 1.0f

    .line 490
    .line 491
    const v24, -0x4119999a    # -0.45f

    .line 492
    .line 493
    .line 494
    invoke-virtual/range {v20 .. v26}, LG/R0;->c(FFFFFF)V

    .line 495
    .line 496
    .line 497
    iget-object v3, v2, LG/R0;->d:Ljava/util/ArrayList;

    .line 498
    .line 499
    new-instance v4, Lf0/m;

    .line 500
    .line 501
    const v6, 0x41946666    # 18.55f

    .line 502
    .line 503
    .line 504
    const/high16 v7, 0x40800000    # 4.0f

    .line 505
    .line 506
    const/high16 v8, 0x41900000    # 18.0f

    .line 507
    .line 508
    invoke-direct {v4, v6, v7, v8, v7}, Lf0/m;-><init>(FFFF)V

    .line 509
    .line 510
    .line 511
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    invoke-virtual {v2}, LG/R0;->a()V

    .line 515
    .line 516
    .line 517
    invoke-static {v0, v3, v1}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v0}, Lf0/d;->b()Lf0/e;

    .line 521
    .line 522
    .line 523
    move-result-object v0

    .line 524
    sput-object v0, Li0/c;->c:Lf0/e;

    .line 525
    .line 526
    :goto_2
    const/16 v1, 0x14

    .line 527
    .line 528
    int-to-float v1, v1

    .line 529
    invoke-static {v12, v1}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 530
    .line 531
    .line 532
    move-result-object v14

    .line 533
    const/16 v18, 0x1b0

    .line 534
    .line 535
    const/4 v13, 0x0

    .line 536
    move-object/from16 v1, p0

    .line 537
    .line 538
    iget-wide v2, v1, Lo1/a0;->d:J

    .line 539
    .line 540
    move-object v12, v0

    .line 541
    move-object v0, v15

    .line 542
    move-wide v15, v2

    .line 543
    move-object/from16 v17, v0

    .line 544
    .line 545
    invoke-static/range {v12 .. v18}, LD/P;->a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 546
    .line 547
    .line 548
    const/4 v4, 0x7

    .line 549
    int-to-float v4, v4

    .line 550
    invoke-static {v4}, Landroidx/compose/foundation/layout/b;->t(F)LS/q;

    .line 551
    .line 552
    .line 553
    move-result-object v4

    .line 554
    invoke-static {v0, v4}, Lr/c;->a(LG/p;LS/q;)V

    .line 555
    .line 556
    .line 557
    const-wide/high16 v6, 0x402d000000000000L    # 14.5

    .line 558
    .line 559
    invoke-static {v6, v7}, LF1/a;->N(D)J

    .line 560
    .line 561
    .line 562
    move-result-wide v16

    .line 563
    sget-object v19, LE0/l;->h:LE0/l;

    .line 564
    .line 565
    const/16 v35, 0x0

    .line 566
    .line 567
    const v36, 0x1ffd2

    .line 568
    .line 569
    .line 570
    const-string v12, "Delete all bots"

    .line 571
    .line 572
    const/4 v13, 0x0

    .line 573
    const/16 v18, 0x0

    .line 574
    .line 575
    const/16 v20, 0x0

    .line 576
    .line 577
    const-wide/16 v21, 0x0

    .line 578
    .line 579
    const/16 v23, 0x0

    .line 580
    .line 581
    const/16 v24, 0x0

    .line 582
    .line 583
    const-wide/16 v25, 0x0

    .line 584
    .line 585
    const/16 v27, 0x0

    .line 586
    .line 587
    const/16 v28, 0x0

    .line 588
    .line 589
    const/16 v29, 0x0

    .line 590
    .line 591
    const/16 v30, 0x0

    .line 592
    .line 593
    const/16 v31, 0x0

    .line 594
    .line 595
    const/16 v32, 0x0

    .line 596
    .line 597
    const v34, 0x30c06

    .line 598
    .line 599
    .line 600
    move-wide v14, v2

    .line 601
    move-object/from16 v33, v0

    .line 602
    .line 603
    invoke-static/range {v12 .. v36}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v0, v5}, LG/p;->p(Z)V

    .line 607
    .line 608
    .line 609
    :goto_3
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 610
    .line 611
    return-object v0
.end method
