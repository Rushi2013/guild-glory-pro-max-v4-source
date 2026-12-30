.class public final Lo1/X;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput p2, p0, Lo1/X;->d:I

    iput-object p1, p0, Lo1/X;->e:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 57

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    iget v4, v0, Lo1/X;->d:I

    .line 8
    .line 9
    packed-switch v4, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    move-object/from16 v4, p1

    .line 13
    .line 14
    check-cast v4, LG/p;

    .line 15
    .line 16
    move-object/from16 v5, p2

    .line 17
    .line 18
    check-cast v5, Ljava/lang/Number;

    .line 19
    .line 20
    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v5

    .line 24
    and-int/lit8 v5, v5, 0x3

    .line 25
    .line 26
    if-ne v5, v3, :cond_1

    .line 27
    .line 28
    invoke-virtual {v4}, LG/p;->B()Z

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-nez v3, :cond_0

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    invoke-virtual {v4}, LG/p;->P()V

    .line 36
    .line 37
    .line 38
    goto/16 :goto_3

    .line 39
    .line 40
    :cond_1
    :goto_0
    sget-object v3, LS/n;->a:LS/n;

    .line 41
    .line 42
    const/16 v5, 0xe

    .line 43
    .line 44
    int-to-float v5, v5

    .line 45
    sget-object v6, Landroidx/compose/foundation/layout/b;->a:Landroidx/compose/foundation/layout/FillElement;

    .line 46
    .line 47
    invoke-static {v6, v5}, Landroidx/compose/foundation/layout/b;->i(LS/q;F)LS/q;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    sget-object v6, LS/b;->n:LS/h;

    .line 52
    .line 53
    sget-object v7, Lr/j;->a:Lr/b;

    .line 54
    .line 55
    const/16 v8, 0x30

    .line 56
    .line 57
    invoke-static {v7, v6, v4, v8}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    iget v7, v4, LG/p;->P:I

    .line 62
    .line 63
    invoke-virtual {v4}, LG/p;->m()LG/n0;

    .line 64
    .line 65
    .line 66
    move-result-object v8

    .line 67
    invoke-static {v4, v5}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 68
    .line 69
    .line 70
    move-result-object v5

    .line 71
    sget-object v9, Lq0/j;->c:Lq0/i;

    .line 72
    .line 73
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    sget-object v9, Lq0/i;->b:Lq0/n;

    .line 77
    .line 78
    invoke-virtual {v4}, LG/p;->Y()V

    .line 79
    .line 80
    .line 81
    iget-boolean v10, v4, LG/p;->O:Z

    .line 82
    .line 83
    if-eqz v10, :cond_2

    .line 84
    .line 85
    invoke-virtual {v4, v9}, LG/p;->l(Lq0/n;)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    invoke-virtual {v4}, LG/p;->h0()V

    .line 90
    .line 91
    .line 92
    :goto_1
    sget-object v9, Lq0/i;->e:Lq0/h;

    .line 93
    .line 94
    invoke-static {v4, v6, v9}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 95
    .line 96
    .line 97
    sget-object v6, Lq0/i;->d:Lq0/h;

    .line 98
    .line 99
    invoke-static {v4, v8, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 100
    .line 101
    .line 102
    sget-object v6, Lq0/i;->f:Lq0/h;

    .line 103
    .line 104
    iget-boolean v8, v4, LG/p;->O:Z

    .line 105
    .line 106
    if-nez v8, :cond_3

    .line 107
    .line 108
    invoke-virtual {v4}, LG/p;->K()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v8

    .line 112
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 113
    .line 114
    .line 115
    move-result-object v9

    .line 116
    invoke-static {v8, v9}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-nez v8, :cond_4

    .line 121
    .line 122
    :cond_3
    invoke-static {v7, v4, v7, v6}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 123
    .line 124
    .line 125
    :cond_4
    sget-object v6, Lq0/i;->c:Lq0/h;

    .line 126
    .line 127
    invoke-static {v4, v5, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 128
    .line 129
    .line 130
    sget-object v5, Li0/c;->f:Lf0/e;

    .line 131
    .line 132
    const/high16 v12, 0x3f800000    # 1.0f

    .line 133
    .line 134
    if-eqz v5, :cond_5

    .line 135
    .line 136
    goto/16 :goto_2

    .line 137
    .line 138
    :cond_5
    new-instance v5, Lf0/d;

    .line 139
    .line 140
    const-string v6, "Rounded.Warning"

    .line 141
    .line 142
    invoke-direct {v5, v6}, Lf0/d;-><init>(Ljava/lang/String;)V

    .line 143
    .line 144
    .line 145
    sget v6, Lf0/y;->a:I

    .line 146
    .line 147
    new-instance v6, LZ/Q;

    .line 148
    .line 149
    sget-wide v7, LZ/t;->b:J

    .line 150
    .line 151
    invoke-direct {v6, v7, v8}, LZ/Q;-><init>(J)V

    .line 152
    .line 153
    .line 154
    new-instance v7, LG/R0;

    .line 155
    .line 156
    invoke-direct {v7, v2}, LG/R0;-><init>(I)V

    .line 157
    .line 158
    .line 159
    const v8, 0x408f0a3d    # 4.47f

    .line 160
    .line 161
    .line 162
    const/high16 v9, 0x41a80000    # 21.0f

    .line 163
    .line 164
    invoke-virtual {v7, v8, v9}, LG/R0;->h(FF)V

    .line 165
    .line 166
    .line 167
    const v8, 0x4170f5c3    # 15.06f

    .line 168
    .line 169
    .line 170
    invoke-virtual {v7, v8}, LG/R0;->e(F)V

    .line 171
    .line 172
    .line 173
    const/high16 v16, 0x40200000    # 2.5f

    .line 174
    .line 175
    const v17, -0x402a3d71    # -1.67f

    .line 176
    .line 177
    .line 178
    const v14, 0x3fc51eb8    # 1.54f

    .line 179
    .line 180
    .line 181
    const/4 v15, 0x0

    .line 182
    const v18, 0x3fdd70a4    # 1.73f

    .line 183
    .line 184
    .line 185
    const/high16 v19, -0x3fc00000    # -3.0f

    .line 186
    .line 187
    move-object v13, v7

    .line 188
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 189
    .line 190
    .line 191
    const v8, 0x415bae14    # 13.73f

    .line 192
    .line 193
    .line 194
    const v9, 0x409fae14    # 4.99f

    .line 195
    .line 196
    .line 197
    invoke-virtual {v7, v8, v9}, LG/R0;->f(FF)V

    .line 198
    .line 199
    .line 200
    const v16, -0x3fd3d70a    # -2.69f

    .line 201
    .line 202
    .line 203
    const v17, -0x4055c28f    # -1.33f

    .line 204
    .line 205
    .line 206
    const v14, -0x40bae148    # -0.77f

    .line 207
    .line 208
    .line 209
    const v15, -0x4055c28f    # -1.33f

    .line 210
    .line 211
    .line 212
    const v18, -0x3fa28f5c    # -3.46f

    .line 213
    .line 214
    .line 215
    const/16 v19, 0x0

    .line 216
    .line 217
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 218
    .line 219
    .line 220
    const v8, 0x402f5c29    # 2.74f

    .line 221
    .line 222
    .line 223
    const/high16 v9, 0x41900000    # 18.0f

    .line 224
    .line 225
    invoke-virtual {v7, v8, v9}, LG/R0;->f(FF)V

    .line 226
    .line 227
    .line 228
    const v16, 0x3e428f5c    # 0.19f

    .line 229
    .line 230
    .line 231
    const/high16 v17, 0x40400000    # 3.0f

    .line 232
    .line 233
    const v15, 0x3faa3d71    # 1.33f

    .line 234
    .line 235
    .line 236
    const v18, 0x3fdd70a4    # 1.73f

    .line 237
    .line 238
    .line 239
    const/high16 v19, 0x40400000    # 3.0f

    .line 240
    .line 241
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v7}, LG/R0;->a()V

    .line 245
    .line 246
    .line 247
    const/high16 v8, 0x41400000    # 12.0f

    .line 248
    .line 249
    const/high16 v10, 0x41600000    # 14.0f

    .line 250
    .line 251
    invoke-virtual {v7, v8, v10}, LG/R0;->h(FF)V

    .line 252
    .line 253
    .line 254
    const/high16 v16, -0x40800000    # -1.0f

    .line 255
    .line 256
    const v17, -0x4119999a    # -0.45f

    .line 257
    .line 258
    .line 259
    const v14, -0x40f33333    # -0.55f

    .line 260
    .line 261
    .line 262
    const/4 v15, 0x0

    .line 263
    const/high16 v18, -0x40800000    # -1.0f

    .line 264
    .line 265
    const/high16 v19, -0x40800000    # -1.0f

    .line 266
    .line 267
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 268
    .line 269
    .line 270
    const/high16 v8, -0x40000000    # -2.0f

    .line 271
    .line 272
    invoke-virtual {v7, v8}, LG/R0;->k(F)V

    .line 273
    .line 274
    .line 275
    const v16, 0x3ee66666    # 0.45f

    .line 276
    .line 277
    .line 278
    const/high16 v17, -0x40800000    # -1.0f

    .line 279
    .line 280
    const/4 v14, 0x0

    .line 281
    const v15, -0x40f33333    # -0.55f

    .line 282
    .line 283
    .line 284
    const/high16 v18, 0x3f800000    # 1.0f

    .line 285
    .line 286
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 287
    .line 288
    .line 289
    const v10, 0x3ee66666    # 0.45f

    .line 290
    .line 291
    .line 292
    invoke-virtual {v7, v12, v10, v12, v12}, LG/R0;->i(FFFF)V

    .line 293
    .line 294
    .line 295
    const/high16 v10, 0x40000000    # 2.0f

    .line 296
    .line 297
    invoke-virtual {v7, v10}, LG/R0;->k(F)V

    .line 298
    .line 299
    .line 300
    const v16, -0x4119999a    # -0.45f

    .line 301
    .line 302
    .line 303
    const/high16 v17, 0x3f800000    # 1.0f

    .line 304
    .line 305
    const v15, 0x3f0ccccd    # 0.55f

    .line 306
    .line 307
    .line 308
    const/high16 v18, -0x40800000    # -1.0f

    .line 309
    .line 310
    const/high16 v19, 0x3f800000    # 1.0f

    .line 311
    .line 312
    invoke-virtual/range {v13 .. v19}, LG/R0;->c(FFFFFF)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v7}, LG/R0;->a()V

    .line 316
    .line 317
    .line 318
    const/high16 v11, 0x41500000    # 13.0f

    .line 319
    .line 320
    invoke-virtual {v7, v11, v9}, LG/R0;->h(FF)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {v7, v8}, LG/R0;->e(F)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v7, v8}, LG/R0;->k(F)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {v7, v10}, LG/R0;->e(F)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v7, v10}, LG/R0;->k(F)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v7}, LG/R0;->a()V

    .line 336
    .line 337
    .line 338
    iget-object v7, v7, LG/R0;->d:Ljava/util/ArrayList;

    .line 339
    .line 340
    invoke-static {v5, v7, v6}, Lf0/d;->a(Lf0/d;Ljava/util/ArrayList;LZ/Q;)V

    .line 341
    .line 342
    .line 343
    invoke-virtual {v5}, Lf0/d;->b()Lf0/e;

    .line 344
    .line 345
    .line 346
    move-result-object v5

    .line 347
    sput-object v5, Li0/c;->f:Lf0/e;

    .line 348
    .line 349
    :goto_2
    sget-wide v30, Lq1/h;->m:J

    .line 350
    .line 351
    const/16 v6, 0x14

    .line 352
    .line 353
    int-to-float v6, v6

    .line 354
    invoke-static {v3, v6}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    const/4 v6, 0x0

    .line 359
    const/16 v11, 0xdb0

    .line 360
    .line 361
    move-wide/from16 v8, v30

    .line 362
    .line 363
    move-object v10, v4

    .line 364
    invoke-static/range {v5 .. v11}, LD/P;->a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 365
    .line 366
    .line 367
    const/16 v3, 0xa

    .line 368
    .line 369
    int-to-float v3, v3

    .line 370
    invoke-static {v3}, Landroidx/compose/foundation/layout/b;->t(F)LS/q;

    .line 371
    .line 372
    .line 373
    move-result-object v3

    .line 374
    invoke-static {v4, v3}, Lr/c;->a(LG/p;LS/q;)V

    .line 375
    .line 376
    .line 377
    const-wide/high16 v5, 0x4029000000000000L    # 12.5

    .line 378
    .line 379
    invoke-static {v5, v6}, LF1/a;->N(D)J

    .line 380
    .line 381
    .line 382
    move-result-wide v9

    .line 383
    const/16 v3, 0x11

    .line 384
    .line 385
    invoke-static {v3}, LF1/a;->O(I)J

    .line 386
    .line 387
    .line 388
    move-result-wide v18

    .line 389
    invoke-static {v12}, Lr/N;->a(F)LS/q;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    const/16 v28, 0x6

    .line 394
    .line 395
    const v29, 0x1fbf0

    .line 396
    .line 397
    .line 398
    iget-object v5, v0, Lo1/X;->e:Ljava/lang/String;

    .line 399
    .line 400
    const/4 v11, 0x0

    .line 401
    const/4 v12, 0x0

    .line 402
    const/4 v13, 0x0

    .line 403
    const-wide/16 v14, 0x0

    .line 404
    .line 405
    const/16 v16, 0x0

    .line 406
    .line 407
    const/16 v17, 0x0

    .line 408
    .line 409
    const/16 v20, 0x0

    .line 410
    .line 411
    const/16 v21, 0x0

    .line 412
    .line 413
    const/16 v22, 0x0

    .line 414
    .line 415
    const/16 v23, 0x0

    .line 416
    .line 417
    const/16 v24, 0x0

    .line 418
    .line 419
    const/16 v25, 0x0

    .line 420
    .line 421
    const/16 v27, 0xd80

    .line 422
    .line 423
    move-wide/from16 v7, v30

    .line 424
    .line 425
    move-object/from16 v26, v4

    .line 426
    .line 427
    invoke-static/range {v5 .. v29}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v4, v2}, LG/p;->p(Z)V

    .line 431
    .line 432
    .line 433
    :goto_3
    return-object v1

    .line 434
    :pswitch_0
    move-object/from16 v53, p1

    .line 435
    .line 436
    check-cast v53, LG/p;

    .line 437
    .line 438
    move-object/from16 v2, p2

    .line 439
    .line 440
    check-cast v2, Ljava/lang/Number;

    .line 441
    .line 442
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    and-int/lit8 v2, v2, 0x3

    .line 447
    .line 448
    if-ne v2, v3, :cond_7

    .line 449
    .line 450
    invoke-virtual/range {v53 .. v53}, LG/p;->B()Z

    .line 451
    .line 452
    .line 453
    move-result v2

    .line 454
    if-nez v2, :cond_6

    .line 455
    .line 456
    goto :goto_4

    .line 457
    :cond_6
    invoke-virtual/range {v53 .. v53}, LG/p;->P()V

    .line 458
    .line 459
    .line 460
    goto :goto_5

    .line 461
    :cond_7
    :goto_4
    sget-wide v34, Lq1/h;->e:J

    .line 462
    .line 463
    const-wide/high16 v2, 0x402b000000000000L    # 13.5

    .line 464
    .line 465
    invoke-static {v2, v3}, LF1/a;->N(D)J

    .line 466
    .line 467
    .line 468
    move-result-wide v36

    .line 469
    const/16 v2, 0x13

    .line 470
    .line 471
    invoke-static {v2}, LF1/a;->O(I)J

    .line 472
    .line 473
    .line 474
    move-result-wide v45

    .line 475
    const/16 v52, 0x0

    .line 476
    .line 477
    const/16 v54, 0xd80

    .line 478
    .line 479
    iget-object v2, v0, Lo1/X;->e:Ljava/lang/String;

    .line 480
    .line 481
    move-object/from16 v32, v2

    .line 482
    .line 483
    const/16 v33, 0x0

    .line 484
    .line 485
    const/16 v38, 0x0

    .line 486
    .line 487
    const/16 v39, 0x0

    .line 488
    .line 489
    const/16 v40, 0x0

    .line 490
    .line 491
    const-wide/16 v41, 0x0

    .line 492
    .line 493
    const/16 v43, 0x0

    .line 494
    .line 495
    const/16 v44, 0x0

    .line 496
    .line 497
    const/16 v47, 0x0

    .line 498
    .line 499
    const/16 v48, 0x0

    .line 500
    .line 501
    const/16 v49, 0x0

    .line 502
    .line 503
    const/16 v50, 0x0

    .line 504
    .line 505
    const/16 v51, 0x0

    .line 506
    .line 507
    const/16 v55, 0x6

    .line 508
    .line 509
    const v56, 0x1fbf2

    .line 510
    .line 511
    .line 512
    invoke-static/range {v32 .. v56}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 513
    .line 514
    .line 515
    :goto_5
    return-object v1

    .line 516
    nop

    .line 517
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
